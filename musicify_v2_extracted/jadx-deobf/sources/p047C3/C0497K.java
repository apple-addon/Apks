package p047C3;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p112F3.C1255m;
import p118F9.C1357c;
import p195J3.C2495e;
import p434Uf.AbstractC6772L;
import p457W.C7296K;
import p512Yf.C7992b;

/* JADX INFO: renamed from: C3.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0497K {

    /* JADX INFO: renamed from: d */
    public static final char[] f1627d = {'\r', '\n'};

    /* JADX INFO: renamed from: e */
    public static final char[] f1628e = {'\n'};

    /* JADX INFO: renamed from: f */
    public static final AbstractC6772L<Charset> f1629f = AbstractC6772L.m9152u(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: g */
    public static final AtomicBoolean f1630g = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public byte[] f1631a;

    /* JADX INFO: renamed from: b */
    public int f1632b;

    /* JADX INFO: renamed from: c */
    public int f1633c;

    public C0497K() {
        this.f1631a = C0519d0.f1718f;
    }

    /* JADX INFO: renamed from: b */
    public static int m867b(int i10, int i11, int i12, int i13) {
        byte b10 = (byte) i12;
        return C7992b.m10451k1((byte) 0, C7296K.m9760c(((i10 & 7) << 2) | ((i11 & 48) >> 4)), C7296K.m9760c(((((byte) i11) & 15) << 4) | ((b10 & 60) >> 2)), C7296K.m9760c(((b10 & 3) << 6) | (((byte) i13) & 63)));
    }

    /* JADX INFO: renamed from: d */
    public static int m868d(Charset charset) {
        C1255m.m2203q(f1629f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m869e(byte b10) {
        return (b10 & 192) == 128;
    }

    /* JADX INFO: renamed from: A */
    public final int m870A() {
        m887f(1);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        this.f1632b = i10 + 1;
        return bArr[i10] & 255;
    }

    /* JADX INFO: renamed from: B */
    public final int m871B() {
        m887f(4);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f1632b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f1632b = i10 + 4;
        return i13;
    }

    /* JADX INFO: renamed from: C */
    public final long m872C() {
        m887f(4);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f1632b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f1632b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f1632b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    /* JADX INFO: renamed from: D */
    public final int m873D() {
        m887f(3);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f1632b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f1632b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    /* JADX INFO: renamed from: E */
    public final int m874E() {
        int iM894m = m894m();
        if (iM894m >= 0) {
            return iM894m;
        }
        throw new IllegalStateException(C1357c.m2282a(iM894m, "Top bit not zero: "));
    }

    /* JADX INFO: renamed from: F */
    public final int m875F() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f1632b == this.f1633c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jM870A = m870A();
            j10 |= (127 & jM870A) << (i10 * 7);
            if ((jM870A & 128) == 0) {
                break;
            }
        }
        return C7992b.m10449i1(j10);
    }

    /* JADX INFO: renamed from: G */
    public final long m876G() {
        long jM902u = m902u();
        if (jM902u >= 0) {
            return jM902u;
        }
        throw new IllegalStateException(C0496J.m865b(jM902u, "Top bit not zero: "));
    }

    /* JADX INFO: renamed from: H */
    public final int m877H() {
        m887f(2);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f1632b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    /* JADX INFO: renamed from: I */
    public final long m878I() {
        int i10;
        m887f(1);
        long j10 = this.f1631a[this.f1632b];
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
            throw new NumberFormatException(C0496J.m865b(j10, "Invalid UTF-8 sequence first byte: "));
        }
        m887f(i10);
        for (int i13 = 1; i13 < i10; i13++) {
            byte b10 = this.f1631a[this.f1632b + i13];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException(C0496J.m865b(j10, "Invalid UTF-8 sequence continuation byte: "));
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f1632b += i10;
        return j10;
    }

    /* JADX INFO: renamed from: J */
    public final Charset m879J() {
        if (m885a() >= 3) {
            byte[] bArr = this.f1631a;
            int i10 = this.f1632b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f1632b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (m885a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f1631a;
        int i11 = this.f1632b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f1632b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f1632b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* JADX INFO: renamed from: K */
    public final void m880K(int i10) {
        byte[] bArr = this.f1631a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        m881L(bArr, i10);
    }

    /* JADX INFO: renamed from: L */
    public final void m881L(byte[] bArr, int i10) {
        this.f1631a = bArr;
        this.f1633c = i10;
        this.f1632b = 0;
    }

    /* JADX INFO: renamed from: M */
    public final void m882M(int i10) {
        C1255m.m2200n(i10 >= 0 && i10 <= this.f1631a.length);
        this.f1633c = i10;
    }

    /* JADX INFO: renamed from: N */
    public final void m883N(int i10) {
        C1255m.m2200n(i10 >= 0 && i10 <= this.f1633c);
        this.f1632b = i10;
    }

    /* JADX INFO: renamed from: O */
    public final void m884O(int i10) {
        m883N(this.f1632b + i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m885a() {
        return Math.max(this.f1633c - this.f1632b, 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m886c(int i10) {
        byte[] bArr = this.f1631a;
        if (i10 > bArr.length) {
            this.f1631a = Arrays.copyOf(bArr, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m887f(int i10) {
        if (!f1630g.get() || m885a() >= i10) {
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "bytesNeeded= ", ", bytesLeft=");
        sbM3981c.append(m885a());
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }

    /* JADX INFO: renamed from: g */
    public final char m888g(int i10, ByteOrder byteOrder) {
        byte b10;
        byte b11;
        m887f(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f1631a;
            int i11 = this.f1632b + i10;
            b10 = bArr[i11];
            b11 = bArr[i11 + 1];
        } else {
            byte[] bArr2 = this.f1631a;
            int i12 = this.f1632b + i10;
            b10 = bArr2[i12 + 1];
            b11 = bArr2[i12];
        }
        return (char) ((b11 & 255) | (b10 << 8));
    }

    /* JADX INFO: renamed from: h */
    public final int m889h(Charset charset) {
        int codePoint;
        int i10;
        C1255m.m2203q(f1629f.contains(charset), "Unsupported charset: %s", charset);
        if (m885a() < m868d(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f1632b + ", limit=" + this.f1633c);
        }
        int i11 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b10 = this.f1631a[this.f1632b];
            if ((b10 & 128) == 0) {
                codePoint = b10 & 255;
                return (codePoint << 8) | i11;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b11 = this.f1631a[this.f1632b];
            if ((b11 & 128) == 0) {
                i10 = 1;
            } else if ((b11 & 224) == 192 && m885a() >= 2 && m869e(this.f1631a[this.f1632b + 1])) {
                i10 = 2;
            } else if ((this.f1631a[this.f1632b] & 240) == 224 && m885a() >= 3 && m869e(this.f1631a[this.f1632b + 1]) && m869e(this.f1631a[this.f1632b + 2])) {
                i10 = 3;
            } else {
                i10 = ((this.f1631a[this.f1632b] & 248) == 240 && m885a() >= 4 && m869e(this.f1631a[this.f1632b + 1]) && m869e(this.f1631a[this.f1632b + 2]) && m869e(this.f1631a[this.f1632b + 3])) ? 4 : 0;
            }
            if (i10 == 1) {
                codePoint = this.f1631a[this.f1632b] & 255;
            } else if (i10 == 2) {
                byte[] bArr = this.f1631a;
                int i12 = this.f1632b;
                codePoint = m867b(0, 0, bArr[i12], bArr[i12 + 1]);
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        byte[] bArr2 = this.f1631a;
                        int i13 = this.f1632b;
                        codePoint = m867b(bArr2[i13], bArr2[i13 + 1], bArr2[i13 + 2], bArr2[i13 + 3]);
                    }
                    return 0;
                }
                byte[] bArr3 = this.f1631a;
                int i14 = this.f1632b;
                codePoint = m867b(0, bArr3[i14] & 15, bArr3[i14 + 1], bArr3[i14 + 2]);
            }
            i11 = i10;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM888g = m888g(0, byteOrder);
            if (!Character.isHighSurrogate(cM888g) || m885a() < 4) {
                codePoint = cM888g;
                i11 = 2;
            } else {
                codePoint = Character.toCodePoint(cM888g, m888g(2, byteOrder));
                i11 = 4;
            }
        }
        return (codePoint << 8) | i11;
    }

    /* JADX INFO: renamed from: i */
    public final int m890i() {
        if (m885a() >= 4) {
            int iM894m = m894m();
            this.f1632b -= 4;
            return iM894m;
        }
        throw new IndexOutOfBoundsException("position=" + this.f1632b + ", limit=" + this.f1633c);
    }

    /* JADX INFO: renamed from: j */
    public final int m891j() {
        m887f(1);
        return this.f1631a[this.f1632b] & 255;
    }

    /* JADX INFO: renamed from: k */
    public final void m892k(byte[] bArr, int i10, int i11) {
        m887f(i11);
        System.arraycopy(this.f1631a, this.f1632b, bArr, i10, i11);
        this.f1632b += i11;
    }

    /* JADX INFO: renamed from: l */
    public final char m893l(Charset charset, char[] cArr) {
        int iM889h;
        if (m885a() >= m868d(charset) && (iM889h = m889h(charset)) != 0) {
            long j10 = iM889h >>> 8;
            C1255m.m2201o((j10 >> 32) == 0, "out of range: %s", j10);
            int i10 = (int) j10;
            if (!Character.isSupplementaryCodePoint(i10)) {
                long j11 = i10;
                char c10 = (char) j11;
                C1255m.m2201o(((long) c10) == j11, "Out of range: %s", j11);
                for (char c11 : cArr) {
                    if (c11 == c10) {
                        this.f1632b = C7992b.m10449i1(iM889h & 255) + this.f1632b;
                        return c10;
                    }
                }
            }
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: m */
    public final int m894m() {
        m887f(4);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f1632b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f1632b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f1632b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc A[SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    public final String m895n(Charset charset) {
        int i10;
        byte[] bArr;
        C1255m.m2203q(f1629f.contains(charset), "Unsupported charset: %s", charset);
        if (m885a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            m879J();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f1632b;
        while (true) {
            int i12 = this.f1633c;
            if (i11 >= i12 - (i10 - 1)) {
                i11 = i12;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && C0519d0.m966K(this.f1631a[i11])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.f1631a;
                if (bArr2[i11] == 0 && C0519d0.m966K(bArr2[i11 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f1631a;
                    if (bArr[i11 + 1] == 0 && C0519d0.m966K(bArr[i11])) {
                        break;
                    }
                }
                i11 += i10;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f1631a;
                    if (bArr[i11 + 1] == 0) {
                        continue;
                    }
                }
                i11 += i10;
            }
        }
        String strM906y = m906y(i11 - this.f1632b, charset);
        if (this.f1632b != this.f1633c && m893l(charset, f1627d) == '\r') {
            m893l(charset, f1628e);
        }
        return strM906y;
    }

    /* JADX INFO: renamed from: o */
    public final int m896o() {
        m887f(4);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f1632b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f1632b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f1632b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    /* JADX INFO: renamed from: p */
    public final long m897p() {
        m887f(8);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f1632b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f1632b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f1632b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f1632b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f1632b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f1632b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f1632b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    /* JADX INFO: renamed from: q */
    public final short m898q() {
        m887f(2);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = bArr[i10] & 255;
        this.f1632b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    /* JADX INFO: renamed from: r */
    public final long m899r() {
        m887f(4);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f1632b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f1632b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f1632b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    /* JADX INFO: renamed from: s */
    public final int m900s() {
        int iM896o = m896o();
        if (iM896o >= 0) {
            return iM896o;
        }
        throw new IllegalStateException(C1357c.m2282a(iM896o, "Top bit not zero: "));
    }

    /* JADX INFO: renamed from: t */
    public final int m901t() {
        m887f(2);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = bArr[i10] & 255;
        this.f1632b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    /* JADX INFO: renamed from: u */
    public final long m902u() {
        m887f(8);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f1632b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f1632b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f1632b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f1632b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f1632b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f1632b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f1632b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    /* JADX INFO: renamed from: v */
    public final String m903v() {
        if (m885a() == 0) {
            return null;
        }
        int i10 = this.f1632b;
        while (i10 < this.f1633c && this.f1631a[i10] != 0) {
            i10++;
        }
        byte[] bArr = this.f1631a;
        int i11 = this.f1632b;
        int i12 = C0519d0.f1713a;
        String str = new String(bArr, i11, i10 - i11, StandardCharsets.UTF_8);
        this.f1632b = i10;
        if (i10 < this.f1633c) {
            this.f1632b = i10 + 1;
        }
        return str;
    }

    /* JADX INFO: renamed from: w */
    public final String m904w(int i10) {
        m887f(i10);
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f1632b;
        int i12 = (i11 + i10) - 1;
        int i13 = (i12 >= this.f1633c || this.f1631a[i12] != 0) ? i10 : i10 - 1;
        byte[] bArr = this.f1631a;
        int i14 = C0519d0.f1713a;
        String str = new String(bArr, i11, i13, StandardCharsets.UTF_8);
        this.f1632b += i10;
        return str;
    }

    /* JADX INFO: renamed from: x */
    public final short m905x() {
        m887f(2);
        byte[] bArr = this.f1631a;
        int i10 = this.f1632b;
        int i11 = i10 + 1;
        this.f1632b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f1632b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    /* JADX INFO: renamed from: y */
    public final String m906y(int i10, Charset charset) {
        m887f(i10);
        String str = new String(this.f1631a, this.f1632b, i10, charset);
        this.f1632b += i10;
        return str;
    }

    /* JADX INFO: renamed from: z */
    public final int m907z() {
        return m870A() | (m870A() << 21) | (m870A() << 14) | (m870A() << 7);
    }

    public C0497K(int i10) {
        this.f1631a = new byte[i10];
        this.f1633c = i10;
    }

    public C0497K(byte[] bArr) {
        this.f1631a = bArr;
        this.f1633c = bArr.length;
    }

    public C0497K(byte[] bArr, int i10) {
        this.f1631a = bArr;
        this.f1633c = i10;
    }
}
