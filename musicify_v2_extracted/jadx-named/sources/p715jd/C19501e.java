package p715jd;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import p780nd.C20798b;
import p780nd.C20799c;
import p780nd.C20804h;

/* JADX INFO: renamed from: jd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19501e implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final String f62695a;

    /* JADX INFO: renamed from: b */
    public byte[] f62696b;

    /* JADX INFO: renamed from: c */
    public byte[] f62697c;

    /* JADX INFO: renamed from: d */
    public char[] f62698d;

    /* JADX INFO: renamed from: e */
    public transient String f62699e;

    public C19501e(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f62695a = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f62699e = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.f62695a);
    }

    /* JADX INFO: renamed from: a */
    public final int m25869a(int i10, byte[] bArr) {
        byte[] bArrM27378b = this.f62696b;
        if (bArrM27378b == null) {
            bArrM27378b = C20798b.m27378b(this.f62695a);
            this.f62696b = bArrM27378b;
        }
        int length = bArrM27378b.length;
        if (i10 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrM27378b, 0, bArr, i10, length);
        return length;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    /* JADX INFO: renamed from: b */
    public final char[] m25870b() {
        int length;
        int i10;
        int i11;
        char[] charArray = this.f62698d;
        if (charArray == null) {
            C19498b c19498bM27377a = C20798b.m27377a();
            C20804h c20804h = c19498bM27377a.f62688a;
            if (c20804h == null) {
                c20804h = new C20804h();
                c19498bM27377a.f62688a = c20804h;
            }
            c20804h.f67541a = -1;
            c20804h.f67546f = 0;
            c20804h.f67547g = null;
            c20804h.f67548h = null;
            if (c20804h.f67543c) {
                c20804h.f67543c = false;
                c20804h.f67542b.clear();
                c20804h.f67544d = 0;
                c20804h.f67546f = 0;
            }
            char[] cArrM27384a = c20804h.f67545e;
            if (cArrM27384a == null) {
                cArrM27384a = new char[Math.max(0, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)];
                c20804h.f67545e = cArrM27384a;
            }
            int[] iArr = C19497a.f62684d;
            int length2 = iArr.length;
            String str = this.f62695a;
            int length3 = str.length();
            int i12 = 0;
            int i13 = 0;
            loop0: while (i12 < length3) {
                while (true) {
                    char cCharAt = str.charAt(i12);
                    if (cCharAt >= length2 || iArr[cCharAt] == 0) {
                        if (i13 >= cArrM27384a.length) {
                            cArrM27384a = c20804h.m27384a();
                            i13 = 0;
                        }
                        int i14 = i13 + 1;
                        cArrM27384a[i13] = cCharAt;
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
                char[] cArr = c19498bM27377a.f62690c;
                if (i16 < 0) {
                    cArr[1] = 'u';
                    char[] cArr2 = C19498b.f62686d;
                    cArr[4] = cArr2[cCharAt2 >> 4];
                    cArr[5] = cArr2[cCharAt2 & 15];
                    i11 = 6;
                } else {
                    cArr[1] = (char) i16;
                    i11 = 2;
                }
                int i17 = i13 + i11;
                if (i17 > cArrM27384a.length) {
                    int length4 = cArrM27384a.length - i13;
                    if (length4 > 0) {
                        System.arraycopy(cArr, 0, cArrM27384a, i13, length4);
                    }
                    cArrM27384a = c20804h.m27384a();
                    int i18 = i11 - length4;
                    System.arraycopy(cArr, length4, cArrM27384a, 0, i18);
                    i13 = i18;
                } else {
                    System.arraycopy(cArr, 0, cArrM27384a, i13, i11);
                    i13 = i17;
                }
                i12 = i15;
            }
            c20804h.f67546f = i13;
            charArray = c20804h.f67548h;
            if (charArray == null) {
                String str2 = c20804h.f67547g;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                } else {
                    int i19 = c20804h.f67541a;
                    char[] cArr3 = C20804h.f67540i;
                    if (i19 < 0) {
                        if (i19 >= 0) {
                            length = 0;
                        } else if (charArray != null) {
                            length = charArray.length;
                        } else {
                            length = str2 != null ? str2.length() : c20804h.f67544d + i13;
                        }
                        if (length < 1) {
                            charArray = cArr3;
                        } else {
                            charArray = new char[length];
                            ArrayList<char[]> arrayList = c20804h.f67542b;
                            if (arrayList != null) {
                                int size = arrayList.size();
                                i10 = 0;
                                for (int i20 = 0; i20 < size; i20++) {
                                    char[] cArr4 = c20804h.f67542b.get(i20);
                                    int length5 = cArr4.length;
                                    System.arraycopy(cArr4, 0, charArray, i10, length5);
                                    i10 += length5;
                                }
                            } else {
                                i10 = 0;
                            }
                            System.arraycopy(c20804h.f67545e, 0, charArray, i10, c20804h.f67546f);
                        }
                    } else {
                        charArray = cArr3;
                    }
                }
                c20804h.f67548h = charArray;
            }
            this.f62698d = charArray;
        }
        return charArray;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m25871c() {
        byte[] bArr = this.f62696b;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrM27378b = C20798b.m27378b(this.f62695a);
        this.f62696b = bArrM27378b;
        return bArrM27378b;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final byte[] m25872d() {
        int i10;
        int i11;
        byte[] bArr = this.f62697c;
        if (bArr != null) {
            return bArr;
        }
        C19498b c19498bM27377a = C20798b.m27377a();
        C20799c c20799c = c19498bM27377a.f62689b;
        if (c20799c == null) {
            c20799c = new C20799c(null);
            c19498bM27377a.f62689b = c20799c;
        }
        String str = this.f62695a;
        int length = str.length();
        c20799c.reset();
        byte[] bArr2 = c20799c.f67523d;
        int length2 = bArr2.length;
        int i12 = 0;
        int i13 = 0;
        loop0: while (i12 < length) {
            int i14 = i12 + 1;
            char cCharAt = str.charAt(i12);
            while (cCharAt <= 127) {
                if (i13 >= length2) {
                    c20799c.m27379a();
                    bArr2 = c20799c.f67523d;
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
                c20799c.m27379a();
                bArr2 = c20799c.f67523d;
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
                        c20799c.m27379a();
                        bArr2 = c20799c.f67523d;
                        length2 = bArr2.length;
                        i16 = 0;
                    }
                    bArr2[i16] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i10 = i16 + 1;
                } else {
                    if (cCharAt > 56319) {
                        C19498b.m25857b(cCharAt);
                        throw null;
                    }
                    if (i14 >= length) {
                        C19498b.m25857b(cCharAt);
                        throw null;
                    }
                    int i17 = i14 + 1;
                    int iM25856a = C19498b.m25856a(cCharAt, str.charAt(i14));
                    if (iM25856a > 1114111) {
                        C19498b.m25857b(iM25856a);
                        throw null;
                    }
                    int i18 = i13 + 1;
                    bArr2[i13] = (byte) ((iM25856a >> 18) | 240);
                    if (i18 >= length2) {
                        c20799c.m27379a();
                        bArr2 = c20799c.f67523d;
                        length2 = bArr2.length;
                        i18 = 0;
                    }
                    int i19 = i18 + 1;
                    bArr2[i18] = (byte) (((iM25856a >> 12) & 63) | 128);
                    if (i19 >= length2) {
                        c20799c.m27379a();
                        bArr2 = c20799c.f67523d;
                        length2 = bArr2.length;
                        i19 = 0;
                    }
                    int i20 = i19 + 1;
                    bArr2[i19] = (byte) (((iM25856a >> 6) & 63) | 128);
                    i11 = iM25856a;
                    i12 = i17;
                    i10 = i20;
                }
                if (i10 >= length2) {
                    c20799c.m27379a();
                    bArr2 = c20799c.f67523d;
                    length2 = bArr2.length;
                    i10 = 0;
                }
                bArr2[i10] = (byte) ((i11 & 63) | 128);
                i13 = i10 + 1;
            }
            i11 = cCharAt;
            i12 = i14;
            if (i10 >= length2) {
                c20799c.m27379a();
                bArr2 = c20799c.f67523d;
                length2 = bArr2.length;
                i10 = 0;
            }
            bArr2[i10] = (byte) ((i11 & 63) | 128);
            i13 = i10 + 1;
        }
        C20799c c20799c2 = c19498bM27377a.f62689b;
        c20799c2.f67524e = i13;
        byte[] bArrM27381c = c20799c2.m27381c();
        this.f62697c = bArrM27381c;
        return bArrM27381c;
    }

    /* JADX INFO: renamed from: e */
    public final String m25873e() {
        return this.f62695a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C19501e.class) {
            return false;
        }
        return this.f62695a.equals(((C19501e) obj).f62695a);
    }

    public final int hashCode() {
        return this.f62695a.hashCode();
    }

    public Object readResolve() {
        return new C19501e(this.f62699e);
    }

    public final String toString() {
        return this.f62695a;
    }
}
