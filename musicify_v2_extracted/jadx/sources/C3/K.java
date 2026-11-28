package C3;

import J3.C1334e;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f1634d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f1635e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Uf.L<Charset> f1636f = Uf.L.u(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f1637g = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f1638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1640c;

    public K() {
        this.f1638a = d0.f1725f;
    }

    public static int b(int i10, int i11, int i12, int i13) {
        byte b10 = (byte) i12;
        return Yf.b.k1((byte) 0, W.K.c(((i10 & 7) << 2) | ((i11 & 48) >> 4)), W.K.c(((((byte) i11) & 15) << 4) | ((b10 & 60) >> 2)), W.K.c(((b10 & 3) << 6) | (((byte) i13) & 63)));
    }

    public static int d(Charset charset) {
        F3.m.q(f1636f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static boolean e(byte b10) {
        return (b10 & 192) == 128;
    }

    public final int A() {
        f(1);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        this.f1639b = i10 + 1;
        return bArr[i10] & 255;
    }

    public final int B() {
        f(4);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f1639b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f1639b = i10 + 4;
        return i13;
    }

    public final long C() {
        f(4);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f1639b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f1639b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f1639b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public final int D() {
        f(3);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f1639b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f1639b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public final int E() {
        int iM = m();
        if (iM >= 0) {
            return iM;
        }
        throw new IllegalStateException(F9.c.a(iM, "Top bit not zero: "));
    }

    public final int F() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f1639b == this.f1640c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jA = A();
            j10 |= (127 & jA) << (i10 * 7);
            if ((jA & 128) == 0) {
                break;
            }
        }
        return Yf.b.i1(j10);
    }

    public final long G() {
        long jU = u();
        if (jU >= 0) {
            return jU;
        }
        throw new IllegalStateException(J.b(jU, "Top bit not zero: "));
    }

    public final int H() {
        f(2);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f1639b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public final long I() {
        int i10;
        f(1);
        long j10 = this.f1638a[this.f1639b];
        int i11 = 7;
        while (true) {
            if (i11 >= 0) {
                int i12 = 1 << i11;
                if ((((long) i12) & j10) == 0) {
                    if (i11 < 6) {
                        j10 &= (long) (i12 - 1);
                        i10 = 7 - i11;
                        break;
                    }
                    if (i11 == 7) {
                        i10 = 1;
                        break;
                    }
                } else {
                    i11--;
                }
            }
            i10 = 0;
            break;
        }
        if (i10 == 0) {
            throw new NumberFormatException(J.b(j10, "Invalid UTF-8 sequence first byte: "));
        }
        f(i10);
        for (int i13 = 1; i13 < i10; i13++) {
            byte b10 = this.f1638a[this.f1639b + i13];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException(J.b(j10, "Invalid UTF-8 sequence continuation byte: "));
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f1639b += i10;
        return j10;
    }

    public final Charset J() {
        if (a() >= 3) {
            byte[] bArr = this.f1638a;
            int i10 = this.f1639b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f1639b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f1638a;
        int i11 = this.f1639b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f1639b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f1639b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void K(int i10) {
        byte[] bArr = this.f1638a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        L(bArr, i10);
    }

    public final void L(byte[] bArr, int i10) {
        this.f1638a = bArr;
        this.f1640c = i10;
        this.f1639b = 0;
    }

    public final void M(int i10) {
        F3.m.n(i10 >= 0 && i10 <= this.f1638a.length);
        this.f1640c = i10;
    }

    public final void N(int i10) {
        F3.m.n(i10 >= 0 && i10 <= this.f1640c);
        this.f1639b = i10;
    }

    public final void O(int i10) {
        N(this.f1639b + i10);
    }

    public final int a() {
        return Math.max(this.f1640c - this.f1639b, 0);
    }

    public final void c(int i10) {
        byte[] bArr = this.f1638a;
        if (i10 > bArr.length) {
            this.f1638a = Arrays.copyOf(bArr, i10);
        }
    }

    public final void f(int i10) {
        if (!f1637g.get() || a() >= i10) {
            return;
        }
        StringBuilder sbC = C1334e.c(i10, "bytesNeeded= ", ", bytesLeft=");
        sbC.append(a());
        throw new IndexOutOfBoundsException(sbC.toString());
    }

    public final char g(int i10, ByteOrder byteOrder) {
        byte b10;
        byte b11;
        f(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f1638a;
            int i11 = this.f1639b + i10;
            b10 = bArr[i11];
            b11 = bArr[i11 + 1];
        } else {
            byte[] bArr2 = this.f1638a;
            int i12 = this.f1639b + i10;
            b10 = bArr2[i12 + 1];
            b11 = bArr2[i12];
        }
        return (char) ((b11 & 255) | (b10 << 8));
    }

    public final int h(Charset charset) {
        int codePoint;
        int i10;
        F3.m.q(f1636f.contains(charset), "Unsupported charset: %s", charset);
        if (a() < d(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f1639b + ", limit=" + this.f1640c);
        }
        int i11 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b10 = this.f1638a[this.f1639b];
            if ((b10 & 128) == 0) {
                codePoint = b10 & 255;
                return (codePoint << 8) | i11;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b11 = this.f1638a[this.f1639b];
            if ((b11 & 128) == 0) {
                i10 = 1;
            } else if ((b11 & 224) == 192 && a() >= 2 && e(this.f1638a[this.f1639b + 1])) {
                i10 = 2;
            } else if ((this.f1638a[this.f1639b] & 240) == 224 && a() >= 3 && e(this.f1638a[this.f1639b + 1]) && e(this.f1638a[this.f1639b + 2])) {
                i10 = 3;
            } else {
                i10 = ((this.f1638a[this.f1639b] & 248) == 240 && a() >= 4 && e(this.f1638a[this.f1639b + 1]) && e(this.f1638a[this.f1639b + 2]) && e(this.f1638a[this.f1639b + 3])) ? 4 : 0;
            }
            if (i10 == 1) {
                codePoint = this.f1638a[this.f1639b] & 255;
            } else if (i10 == 2) {
                byte[] bArr = this.f1638a;
                int i12 = this.f1639b;
                codePoint = b(0, 0, bArr[i12], bArr[i12 + 1]);
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        byte[] bArr2 = this.f1638a;
                        int i13 = this.f1639b;
                        codePoint = b(bArr2[i13], bArr2[i13 + 1], bArr2[i13 + 2], bArr2[i13 + 3]);
                    }
                    return 0;
                }
                byte[] bArr3 = this.f1638a;
                int i14 = this.f1639b;
                codePoint = b(0, bArr3[i14] & 15, bArr3[i14 + 1], bArr3[i14 + 2]);
            }
            i11 = i10;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cG = g(0, byteOrder);
            if (!Character.isHighSurrogate(cG) || a() < 4) {
                codePoint = cG;
                i11 = 2;
            } else {
                codePoint = Character.toCodePoint(cG, g(2, byteOrder));
                i11 = 4;
            }
        }
        return (codePoint << 8) | i11;
    }

    public final int i() {
        if (a() >= 4) {
            int iM = m();
            this.f1639b -= 4;
            return iM;
        }
        throw new IndexOutOfBoundsException("position=" + this.f1639b + ", limit=" + this.f1640c);
    }

    public final int j() {
        f(1);
        return this.f1638a[this.f1639b] & 255;
    }

    public final void k(byte[] bArr, int i10, int i11) {
        f(i11);
        System.arraycopy(this.f1638a, this.f1639b, bArr, i10, i11);
        this.f1639b += i11;
    }

    public final char l(Charset charset, char[] cArr) {
        int iH;
        if (a() >= d(charset) && (iH = h(charset)) != 0) {
            long j10 = iH >>> 8;
            F3.m.o((j10 >> 32) == 0, "out of range: %s", j10);
            int i10 = (int) j10;
            if (!Character.isSupplementaryCodePoint(i10)) {
                long j11 = i10;
                char c10 = (char) j11;
                F3.m.o(((long) c10) == j11, "Out of range: %s", j11);
                for (char c11 : cArr) {
                    if (c11 == c10) {
                        this.f1639b = Yf.b.i1(iH & 255) + this.f1639b;
                        return c10;
                    }
                }
            }
        }
        return (char) 0;
    }

    public final int m() {
        f(4);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f1639b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f1639b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f1639b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc A[SYNTHETIC] */
    public final String n(Charset charset) {
        int i10;
        byte[] bArr;
        F3.m.q(f1636f.contains(charset), "Unsupported charset: %s", charset);
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            J();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f1639b;
        while (true) {
            int i12 = this.f1640c;
            if (i11 >= i12 - (i10 - 1)) {
                i11 = i12;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && d0.K(this.f1638a[i11])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.f1638a;
                if (bArr2[i11] == 0 && d0.K(bArr2[i11 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f1638a;
                    if (bArr[i11 + 1] == 0 && d0.K(bArr[i11])) {
                        break;
                    }
                }
                i11 += i10;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f1638a;
                    if (bArr[i11 + 1] == 0) {
                        continue;
                    }
                }
                i11 += i10;
            }
        }
        String strY = y(i11 - this.f1639b, charset);
        if (this.f1639b != this.f1640c && l(charset, f1634d) == '\r') {
            l(charset, f1635e);
        }
        return strY;
    }

    public final int o() {
        f(4);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f1639b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f1639b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f1639b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public final long p() {
        f(8);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f1639b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f1639b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f1639b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f1639b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f1639b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f1639b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f1639b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public final short q() {
        f(2);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = bArr[i10] & 255;
        this.f1639b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public final long r() {
        f(4);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f1639b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f1639b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f1639b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public final int s() {
        int iO = o();
        if (iO >= 0) {
            return iO;
        }
        throw new IllegalStateException(F9.c.a(iO, "Top bit not zero: "));
    }

    public final int t() {
        f(2);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = bArr[i10] & 255;
        this.f1639b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public final long u() {
        f(8);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f1639b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f1639b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f1639b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f1639b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f1639b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f1639b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f1639b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public final String v() {
        if (a() == 0) {
            return null;
        }
        int i10 = this.f1639b;
        while (i10 < this.f1640c && this.f1638a[i10] != 0) {
            i10++;
        }
        byte[] bArr = this.f1638a;
        int i11 = this.f1639b;
        int i12 = d0.f1720a;
        String str = new String(bArr, i11, i10 - i11, StandardCharsets.UTF_8);
        this.f1639b = i10;
        if (i10 < this.f1640c) {
            this.f1639b = i10 + 1;
        }
        return str;
    }

    public final String w(int i10) {
        f(i10);
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f1639b;
        int i12 = (i11 + i10) - 1;
        int i13 = (i12 >= this.f1640c || this.f1638a[i12] != 0) ? i10 : i10 - 1;
        byte[] bArr = this.f1638a;
        int i14 = d0.f1720a;
        String str = new String(bArr, i11, i13, StandardCharsets.UTF_8);
        this.f1639b += i10;
        return str;
    }

    public final short x() {
        f(2);
        byte[] bArr = this.f1638a;
        int i10 = this.f1639b;
        int i11 = i10 + 1;
        this.f1639b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f1639b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public final String y(int i10, Charset charset) {
        f(i10);
        String str = new String(this.f1638a, this.f1639b, i10, charset);
        this.f1639b += i10;
        return str;
    }

    public final int z() {
        return A() | (A() << 21) | (A() << 14) | (A() << 7);
    }

    public K(int i10) {
        this.f1638a = new byte[i10];
        this.f1640c = i10;
    }

    public K(byte[] bArr) {
        this.f1638a = bArr;
        this.f1640c = bArr.length;
    }

    public K(byte[] bArr, int i10) {
        this.f1638a = bArr;
        this.f1640c = i10;
    }
}
