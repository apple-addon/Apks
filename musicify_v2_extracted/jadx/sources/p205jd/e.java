package p205jd;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import p282nd.b;
import p282nd.c;
import p282nd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f61107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f61108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char[] f61109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient String f61110e;

    public e(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f61106a = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f61110e = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.f61106a);
    }

    public final int a(int i10, byte[] bArr) {
        byte[] bArrB = this.f61107b;
        if (bArrB == null) {
            bArrB = b.b(this.f61106a);
            this.f61107b = bArrB;
        }
        int length = bArrB.length;
        if (i10 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrB, 0, bArr, i10, length);
        return length;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    public final char[] b() {
        int length;
        int i10;
        int i11;
        char[] charArray = this.f61109d;
        if (charArray == null) {
            b bVarA = b.a();
            h hVar = bVarA.f61099a;
            if (hVar == null) {
                hVar = new h();
                bVarA.f61099a = hVar;
            }
            hVar.f65885a = -1;
            hVar.f65890f = 0;
            hVar.f65891g = null;
            hVar.f65892h = null;
            if (hVar.f65887c) {
                hVar.f65887c = false;
                hVar.f65886b.clear();
                hVar.f65888d = 0;
                hVar.f65890f = 0;
            }
            char[] cArrA = hVar.f65889e;
            if (cArrA == null) {
                cArrA = new char[Math.max(0, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)];
                hVar.f65889e = cArrA;
            }
            int[] iArr = a.f61095d;
            int length2 = iArr.length;
            String str = this.f61106a;
            int length3 = str.length();
            int i12 = 0;
            int i13 = 0;
            loop0: while (i12 < length3) {
                while (true) {
                    char cCharAt = str.charAt(i12);
                    if (cCharAt >= length2 || iArr[cCharAt] == 0) {
                        if (i13 >= cArrA.length) {
                            cArrA = hVar.a();
                            i13 = 0;
                        }
                        int i14 = i13 + 1;
                        cArrA[i13] = cCharAt;
                        i12++;
                        if (i12 >= length3) {
                            i13 = i14;
                            break loop0;
                        }
                        i13 = i14;
                    }
                }
                int i15 = i12 + 1;
                char cCharAt2 = str.charAt(i12);
                int i16 = iArr[cCharAt2];
                char[] cArr = bVarA.f61101c;
                if (i16 < 0) {
                    cArr[1] = 'u';
                    char[] cArr2 = b.f61097d;
                    cArr[4] = cArr2[cCharAt2 >> 4];
                    cArr[5] = cArr2[cCharAt2 & 15];
                    i11 = 6;
                } else {
                    cArr[1] = (char) i16;
                    i11 = 2;
                }
                int i17 = i13 + i11;
                if (i17 > cArrA.length) {
                    int length4 = cArrA.length - i13;
                    if (length4 > 0) {
                        System.arraycopy(cArr, 0, cArrA, i13, length4);
                    }
                    cArrA = hVar.a();
                    int i18 = i11 - length4;
                    System.arraycopy(cArr, length4, cArrA, 0, i18);
                    i13 = i18;
                } else {
                    System.arraycopy(cArr, 0, cArrA, i13, i11);
                    i13 = i17;
                }
                i12 = i15;
            }
            hVar.f65890f = i13;
            charArray = hVar.f65892h;
            if (charArray == null) {
                String str2 = hVar.f65891g;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                } else {
                    int i19 = hVar.f65885a;
                    char[] cArr3 = h.f65884i;
                    if (i19 < 0) {
                        if (i19 >= 0) {
                            length = 0;
                        } else if (charArray != null) {
                            length = charArray.length;
                        } else {
                            length = str2 != null ? str2.length() : hVar.f65888d + i13;
                        }
                        if (length < 1) {
                            charArray = cArr3;
                        } else {
                            charArray = new char[length];
                            ArrayList<char[]> arrayList = hVar.f65886b;
                            if (arrayList != null) {
                                int size = arrayList.size();
                                i10 = 0;
                                for (int i20 = 0; i20 < size; i20++) {
                                    char[] cArr4 = hVar.f65886b.get(i20);
                                    int length5 = cArr4.length;
                                    System.arraycopy(cArr4, 0, charArray, i10, length5);
                                    i10 += length5;
                                }
                            } else {
                                i10 = 0;
                            }
                            System.arraycopy(hVar.f65889e, 0, charArray, i10, hVar.f65890f);
                        }
                    } else {
                        charArray = cArr3;
                    }
                }
                hVar.f65892h = charArray;
            }
            this.f61109d = charArray;
        }
        return charArray;
    }

    public final byte[] c() {
        byte[] bArr = this.f61107b;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrB = b.b(this.f61106a);
        this.f61107b = bArrB;
        return bArrB;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1 A[SYNTHETIC] */
    public final byte[] d() {
        int i10;
        int i11;
        byte[] bArr = this.f61108c;
        if (bArr != null) {
            return bArr;
        }
        b bVarA = b.a();
        c cVar = bVarA.f61100b;
        if (cVar == null) {
            cVar = new c(null);
            bVarA.f61100b = cVar;
        }
        String str = this.f61106a;
        int length = str.length();
        cVar.reset();
        byte[] bArr2 = cVar.f65867d;
        int length2 = bArr2.length;
        int i12 = 0;
        int i13 = 0;
        loop0: while (i12 < length) {
            int i14 = i12 + 1;
            char cCharAt = str.charAt(i12);
            while (cCharAt <= 127) {
                if (i13 >= length2) {
                    cVar.a();
                    bArr2 = cVar.f65867d;
                    length2 = bArr2.length;
                    i13 = 0;
                }
                int i15 = i13 + 1;
                bArr2[i13] = (byte) cCharAt;
                if (i14 >= length) {
                    i13 = i15;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i14);
                i14++;
                cCharAt = cCharAt2;
                i13 = i15;
            }
            if (i13 >= length2) {
                cVar.a();
                bArr2 = cVar.f65867d;
                length2 = bArr2.length;
                i13 = 0;
            }
            if (cCharAt < 2048) {
                i10 = i13 + 1;
                bArr2[i13] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt < 55296 || cCharAt > 57343) {
                    int i16 = i13 + 1;
                    bArr2[i13] = (byte) ((cCharAt >> '\f') | 224);
                    if (i16 >= length2) {
                        cVar.a();
                        bArr2 = cVar.f65867d;
                        length2 = bArr2.length;
                        i16 = 0;
                    }
                    bArr2[i16] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i10 = i16 + 1;
                } else {
                    if (cCharAt > 56319) {
                        b.b(cCharAt);
                        throw null;
                    }
                    if (i14 >= length) {
                        b.b(cCharAt);
                        throw null;
                    }
                    int i17 = i14 + 1;
                    int iA = b.a(cCharAt, str.charAt(i14));
                    if (iA > 1114111) {
                        b.b(iA);
                        throw null;
                    }
                    int i18 = i13 + 1;
                    bArr2[i13] = (byte) ((iA >> 18) | 240);
                    if (i18 >= length2) {
                        cVar.a();
                        bArr2 = cVar.f65867d;
                        length2 = bArr2.length;
                        i18 = 0;
                    }
                    int i19 = i18 + 1;
                    bArr2[i18] = (byte) (((iA >> 12) & 63) | 128);
                    if (i19 >= length2) {
                        cVar.a();
                        bArr2 = cVar.f65867d;
                        length2 = bArr2.length;
                        i19 = 0;
                    }
                    int i20 = i19 + 1;
                    bArr2[i19] = (byte) (((iA >> 6) & 63) | 128);
                    i11 = iA;
                    i12 = i17;
                    i10 = i20;
                }
                if (i10 >= length2) {
                    cVar.a();
                    bArr2 = cVar.f65867d;
                    length2 = bArr2.length;
                    i10 = 0;
                }
                bArr2[i10] = (byte) ((i11 & 63) | 128);
                i13 = i10 + 1;
            }
            i11 = cCharAt;
            i12 = i14;
            if (i10 >= length2) {
                cVar.a();
                bArr2 = cVar.f65867d;
                length2 = bArr2.length;
                i10 = 0;
            }
            bArr2[i10] = (byte) ((i11 & 63) | 128);
            i13 = i10 + 1;
        }
        c cVar2 = bVarA.f61100b;
        cVar2.f65868e = i13;
        byte[] bArrC = cVar2.c();
        this.f61108c = bArrC;
        return bArrC;
    }

    public final String e() {
        return this.f61106a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != e.class) {
            return false;
        }
        return this.f61106a.equals(((e) obj).f61106a);
    }

    public final int hashCode() {
        return this.f61106a.hashCode();
    }

    public Object readResolve() {
        return new e(this.f61110e);
    }

    public final String toString() {
        return this.f61106a;
    }
}
