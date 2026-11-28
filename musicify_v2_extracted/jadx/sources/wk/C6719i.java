package wk;

import Gj.C1150b;
import J3.C1366x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: renamed from: wk.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6719i implements Serializable, Comparable<C6719i> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C6719i f82416d = new C6719i(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f82417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f82418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient String f82419c;

    /* JADX INFO: renamed from: wk.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:68:0x00e8 A[RETURN] */
        public static C6719i a(String str) {
            char c10;
            int i10;
            char cCharAt;
            char c11 = 'A';
            kotlin.jvm.internal.l.g(str, "<this>");
            byte[] bArr = C6711a.f82401a;
            int length = str.length();
            while (true) {
                c10 = '\t';
                if (length <= 0 || !((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
                    break;
                }
                length--;
            }
            int i11 = (int) ((((long) length) * 6) / 8);
            byte[] bArrCopyOf = new byte[i11];
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (i12 >= length) {
                    int i16 = i13 % 4;
                    if (i16 != 1) {
                        if (i16 == 2) {
                            bArrCopyOf[i15] = (byte) ((i14 << 12) >> 16);
                            i15 = 1 + i15;
                        } else if (i16 == 3) {
                            int i17 = i14 << 6;
                            int i18 = 1 + i15;
                            bArrCopyOf[i15] = (byte) (i17 >> 16);
                            i15 += 2;
                            bArrCopyOf[i18] = (byte) (i17 >> 8);
                        }
                        if (i15 != i11) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i15);
                            kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
                        }
                    }
                    if (bArrCopyOf != null) {
                        return new C6719i(bArrCopyOf);
                    }
                    return null;
                }
                char cCharAt2 = str.charAt(i12);
                char c12 = c11;
                if (c11 <= cCharAt2 && cCharAt2 < '[') {
                    i10 = cCharAt2 - 'A';
                } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                    i10 = cCharAt2 - 'G';
                } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                    i10 = cCharAt2 + 4;
                } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                    i10 = 62;
                } else {
                    if (cCharAt2 != '/' && cCharAt2 != '_') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != c10) {
                            break;
                        }
                    } else {
                        i10 = 63;
                    }
                    i12++;
                    c11 = c12;
                    c10 = '\t';
                }
                int i19 = i10 | (i14 << 6);
                i13++;
                if (i13 % 4 == 0) {
                    bArrCopyOf[i15] = (byte) (i19 >> 16);
                    int i20 = i15 + 2;
                    bArrCopyOf[i15 + 1] = (byte) (i19 >> 8);
                    i15 += 3;
                    bArrCopyOf[i20] = (byte) i19;
                }
                i14 = i19;
                i12++;
                c11 = c12;
                c10 = '\t';
            }
            bArrCopyOf = null;
            if (bArrCopyOf != null) {
                return new C6719i(bArrCopyOf);
            }
            return null;
        }

        public static C6719i b(String str) {
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) (xk.b.a(str.charAt(i11 + 1)) + (xk.b.a(str.charAt(i11)) << 4));
            }
            return new C6719i(bArr);
        }

        public static C6719i c(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            byte[] bytes = str.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            C6719i c6719i = new C6719i(bytes);
            c6719i.f82419c = str;
            return c6719i;
        }

        public static C6719i d(byte[] bArr) {
            C6719i c6719i = C6719i.f82416d;
            int length = bArr.length;
            E0.x.l(bArr.length, 0, length);
            return new C6719i(C5335f0.m(bArr, 0, length));
        }
    }

    public C6719i(byte[] data) {
        kotlin.jvm.internal.l.g(data, "data");
        this.f82417a = data;
    }

    public static int q(C6719i c6719i, C6719i other) {
        c6719i.getClass();
        kotlin.jvm.internal.l.g(other, "other");
        return c6719i.p(0, other.f82417a);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "byteCount < 0: ").toString());
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = objectInputStream.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
        C6719i c6719i = new C6719i(bArr);
        Field declaredField = C6719i.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID);
        declaredField.setAccessible(true);
        declaredField.set(this, c6719i.f82417a);
    }

    public static int u(C6719i c6719i, C6719i other) {
        c6719i.getClass();
        kotlin.jvm.internal.l.g(other, "other");
        return c6719i.t(other.f82417a);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f82417a.length);
        objectOutputStream.write(this.f82417a);
    }

    public static /* synthetic */ C6719i y(C6719i c6719i, int i10, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = -1234567890;
        }
        return c6719i.x(i10, i11);
    }

    public final String A() {
        String str = this.f82419c;
        if (str != null) {
            return str;
        }
        byte[] bArrR = r();
        kotlin.jvm.internal.l.g(bArrR, "<this>");
        String str2 = new String(bArrR, C1150b.f5517b);
        this.f82419c = str2;
        return str2;
    }

    public void B(C6716f buffer, int i10) {
        kotlin.jvm.internal.l.g(buffer, "buffer");
        buffer.c0(i10, this.f82417a);
    }

    public String a() {
        byte[] bArr = this.f82417a;
        byte[] map = C6711a.f82401a;
        kotlin.jvm.internal.l.g(bArr, "<this>");
        kotlin.jvm.internal.l.g(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            byte b10 = bArr[i10];
            int i12 = i10 + 2;
            byte b11 = bArr[i10 + 1];
            i10 += 3;
            byte b12 = bArr[i12];
            bArr2[i11] = map[(b10 & 255) >> 2];
            bArr2[i11 + 1] = map[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
            int i13 = i11 + 3;
            bArr2[i11 + 2] = map[((b11 & 15) << 2) | ((b12 & 255) >> 6)];
            i11 += 4;
            bArr2[i13] = map[b12 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b13 = bArr[i10];
            bArr2[i11] = map[(b13 & 255) >> 2];
            bArr2[i11 + 1] = map[(b13 & 3) << 4];
            bArr2[i11 + 2] = 61;
            bArr2[i11 + 3] = 61;
        } else if (length2 == 2) {
            int i14 = i10 + 1;
            byte b14 = bArr[i10];
            byte b15 = bArr[i14];
            bArr2[i11] = map[(b14 & 255) >> 2];
            bArr2[i11 + 1] = map[((b14 & 3) << 4) | ((b15 & 255) >> 4)];
            bArr2[i11 + 2] = map[(b15 & 15) << 2];
            bArr2[i11 + 3] = 61;
        }
        return new String(bArr2, C1150b.f5517b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C6719i other) {
        kotlin.jvm.internal.l.g(other, "other");
        int iN = n();
        int iN2 = other.n();
        int iMin = Math.min(iN, iN2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iS = s(i10) & 255;
            int iS2 = other.s(i10) & 255;
            if (iS != iS2) {
                return iS < iS2 ? -1 : 1;
            }
        }
        if (iN == iN2) {
            return 0;
        }
        return iN < iN2 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6719i) {
            C6719i c6719i = (C6719i) obj;
            int iN = c6719i.n();
            byte[] bArr = this.f82417a;
            if (iN == bArr.length && c6719i.v(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public C6719i g(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f82417a, 0, n());
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.l.d(bArrDigest);
        return new C6719i(bArrDigest);
    }

    public int hashCode() {
        int i10 = this.f82418b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f82417a);
        this.f82418b = iHashCode;
        return iHashCode;
    }

    public int n() {
        return this.f82417a.length;
    }

    public String o() {
        byte[] bArr = this.f82417a;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = xk.b.f84140a;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public int p(int i10, byte[] other) {
        kotlin.jvm.internal.l.g(other, "other");
        int length = this.f82417a.length - other.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!E0.x.k(iMax, this.f82417a, 0, other, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public byte[] r() {
        return this.f82417a;
    }

    public byte s(int i10) {
        return this.f82417a[i10];
    }

    public int t(byte[] other) {
        kotlin.jvm.internal.l.g(other, "other");
        for (int iMin = Math.min(n(), this.f82417a.length - other.length); -1 < iMin; iMin--) {
            if (E0.x.k(iMin, this.f82417a, 0, other, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x01c3 A[EDGE_INSN: B:182:0x01c3->B:183:0x01c4 BREAK  A[LOOP:0: B:7:0x000e->B:247:0x000e]] */
    public String toString() {
        byte b10;
        int i10;
        C6719i c6719i = this;
        byte[] bArr = c6719i.f82417a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        loop0: while (i11 < length) {
            byte b11 = bArr[i11];
            if (b11 < 0) {
                if ((b11 >> 5) != -2) {
                    if ((b11 >> 4) != -2) {
                        if ((b11 >> 3) != -2) {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                        int i14 = i11 + 3;
                        if (length > i14) {
                            byte b12 = bArr[i11 + 1];
                            if ((b12 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            byte b13 = bArr[i11 + 2];
                            if ((b13 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            byte b14 = bArr[i14];
                            if ((b14 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            int i15 = (((b14 ^ 3678080) ^ (b13 << 6)) ^ (b12 << 12)) ^ (b11 << 18);
                            if (i15 <= 1114111) {
                                if (55296 <= i15 && i15 < 57344) {
                                    if (i13 == 64) {
                                        break;
                                    }
                                    i12 = -1;
                                    break;
                                }
                                if (i15 >= 65536) {
                                    int i16 = i13 + 1;
                                    if (i13 == 64) {
                                        break;
                                    }
                                    if ((i15 != 10 && i15 != 13 && ((i15 >= 0 && i15 < 32) || (127 <= i15 && i15 < 160))) || i15 == 65533) {
                                        i12 = -1;
                                        break;
                                    }
                                    i12 += i15 < 65536 ? 1 : 2;
                                    Unit unit = Unit.f62964a;
                                    i11 += 4;
                                    i13 = i16;
                                } else {
                                    if (i13 == 64) {
                                        break;
                                    }
                                    i12 = -1;
                                    break;
                                }
                            } else {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                        } else {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                    } else {
                        int i17 = i11 + 2;
                        if (length > i17) {
                            byte b15 = bArr[i11 + 1];
                            if ((b15 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            byte b16 = bArr[i17];
                            if ((b16 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            int i18 = ((b16 ^ (-123008)) ^ (b15 << 6)) ^ (b11 << 12);
                            if (i18 >= 2048) {
                                if (55296 <= i18 && i18 < 57344) {
                                    if (i13 == 64) {
                                        break;
                                    }
                                    i12 = -1;
                                    break;
                                }
                                i10 = i13 + 1;
                                if (i13 == 64) {
                                    break;
                                }
                                if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                                    i12 = -1;
                                    break;
                                }
                                i12 += i18 < 65536 ? 1 : 2;
                                Unit unit2 = Unit.f62964a;
                                i11 += 3;
                                i13 = i10;
                            } else {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                        } else {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                    }
                } else {
                    int i19 = i11 + 1;
                    if (length > i19) {
                        byte b17 = bArr[i19];
                        if ((b17 & 192) != 128) {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                        int i20 = (b17 ^ 3968) ^ (b11 << 6);
                        if (i20 >= 128) {
                            i10 = i13 + 1;
                            if (i13 == 64) {
                                break;
                            }
                            if ((i20 != 10 && i20 != 13 && ((i20 >= 0 && i20 < 32) || (127 <= i20 && i20 < 160))) || i20 == 65533) {
                                i12 = -1;
                                break;
                            }
                            i12 += i20 < 65536 ? 1 : 2;
                            Unit unit3 = Unit.f62964a;
                            i11 += 2;
                            i13 = i10;
                        } else {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                    } else {
                        if (i13 == 64) {
                            break;
                        }
                        i12 = -1;
                        break;
                    }
                }
            } else {
                int i21 = i13 + 1;
                if (i13 == 64) {
                    break;
                }
                if ((b11 == 10 || b11 == 13 || ((b11 < 0 || b11 >= 32) && (127 > b11 || b11 >= 160))) && b11 != 65533) {
                    i12 += b11 < 65536 ? 1 : 2;
                    i11++;
                    while (true) {
                        i13 = i21;
                        if (i11 < length && (b10 = bArr[i11]) >= 0) {
                            i11++;
                            i21 = i13 + 1;
                            if (i13 == 64) {
                                break loop0;
                            }
                            if ((b10 == 10 || b10 == 13 || ((b10 < 0 || b10 >= 32) && (127 > b10 || b10 >= 160))) && b10 != 65533) {
                                i12 += b10 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i12 = -1;
                break;
            }
        }
        if (i12 != -1) {
            String strA = c6719i.A();
            String strSubstring = strA.substring(0, i12);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            String strB = Gj.w.B(Gj.w.B(Gj.w.B(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i12 >= strA.length()) {
                return J3.J.c(']', "[text=", strB);
            }
            return "[size=" + c6719i.f82417a.length + " text=" + strB + "…]";
        }
        if (c6719i.f82417a.length <= 64) {
            return "[hex=" + c6719i.o() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(c6719i.f82417a.length);
        sb2.append(" hex=");
        byte[] bArr2 = c6719i.f82417a;
        if (64 > bArr2.length) {
            throw new IllegalArgumentException(C1366x.d(new StringBuilder("endIndex > length("), c6719i.f82417a.length, ')').toString());
        }
        if (64 != bArr2.length) {
            c6719i = new C6719i(C5335f0.m(bArr2, 0, 64));
        }
        sb2.append(c6719i.o());
        sb2.append("…]");
        return sb2.toString();
    }

    public boolean v(int i10, int i11, int i12, byte[] other) {
        kotlin.jvm.internal.l.g(other, "other");
        if (i10 < 0) {
            return false;
        }
        byte[] bArr = this.f82417a;
        return i10 <= bArr.length - i12 && i11 >= 0 && i11 <= other.length - i12 && E0.x.k(i10, bArr, i11, other, i12);
    }

    public boolean w(int i10, C6719i other, int i11) {
        kotlin.jvm.internal.l.g(other, "other");
        return other.v(0, i10, i11, this.f82417a);
    }

    public C6719i x(int i10, int i11) {
        if (i11 == -1234567890) {
            i11 = n();
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f82417a;
        if (i11 > bArr.length) {
            throw new IllegalArgumentException(C1366x.d(new StringBuilder("endIndex > length("), this.f82417a.length, ')').toString());
        }
        if (i11 - i10 >= 0) {
            return (i10 == 0 && i11 == bArr.length) ? this : new C6719i(C5335f0.m(bArr, i10, i11));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    public C6719i z() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f82417a;
            if (i10 >= bArr.length) {
                return this;
            }
            byte b10 = bArr[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new C6719i(bArrCopyOf);
            }
            i10++;
        }
    }
}
