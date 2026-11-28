package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2889l extends AbstractC2884g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f31335b = Logger.getLogger(AbstractC2889l.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f31336c = p0.f31364e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2890m f31337a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC2889l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f31338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31339e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31340f;

        public a(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f31338d = bArr;
            this.f31339e = bArr.length;
        }

        public final void D(int i10) {
            int i11 = this.f31340f;
            int i12 = i11 + 1;
            this.f31340f = i12;
            byte[] bArr = this.f31338d;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f31340f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f31340f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f31340f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        public final void E(long j10) {
            int i10 = this.f31340f;
            int i11 = i10 + 1;
            this.f31340f = i11;
            byte[] bArr = this.f31338d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f31340f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f31340f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f31340f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f31340f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f31340f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f31340f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f31340f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        public final void F(int i10, int i11) {
            G((i10 << 3) | i11);
        }

        public final void G(int i10) {
            boolean z10 = AbstractC2889l.f31336c;
            byte[] bArr = this.f31338d;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f31340f;
                    this.f31340f = i11 + 1;
                    p0.k(bArr, i11, (byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                }
                int i12 = this.f31340f;
                this.f31340f = i12 + 1;
                p0.k(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f31340f;
                this.f31340f = i13 + 1;
                bArr[i13] = (byte) ((i10 | 128) & 255);
                i10 >>>= 7;
            }
            int i14 = this.f31340f;
            this.f31340f = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        public final void H(long j10) {
            boolean z10 = AbstractC2889l.f31336c;
            byte[] bArr = this.f31338d;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f31340f;
                    this.f31340f = i10 + 1;
                    p0.k(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i11 = this.f31340f;
                this.f31340f = i11 + 1;
                p0.k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f31340f;
                this.f31340f = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) | 128) & 255);
                j10 >>>= 7;
            }
            int i13 = this.f31340f;
            this.f31340f = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC2889l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f31341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31343f;

        public b(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f31341d = bArr;
            this.f31343f = 0;
            this.f31342e = i10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void A(int i10) throws IOException {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f31341d;
                if (i11 == 0) {
                    int i12 = this.f31343f;
                    this.f31343f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f31343f;
                        this.f31343f = i13 + 1;
                        bArr[i13] = (byte) ((i10 | 128) & 255);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), 1), e10);
                    }
                }
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void B(int i10, long j10) throws IOException {
            y(i10, 0);
            C(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void C(long j10) throws IOException {
            boolean z10 = AbstractC2889l.f31336c;
            byte[] bArr = this.f31341d;
            if (z10 && D() >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f31343f;
                    this.f31343f = i10 + 1;
                    p0.k(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i11 = this.f31343f;
                this.f31343f = i11 + 1;
                p0.k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = this.f31343f;
                    this.f31343f = i12 + 1;
                    bArr[i12] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), 1), e10);
                }
            }
            int i13 = this.f31343f;
            this.f31343f = i13 + 1;
            bArr[i13] = (byte) j10;
        }

        public final int D() {
            return this.f31342e - this.f31343f;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2884g
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f31341d, this.f31343f, i11);
                this.f31343f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void l(byte b10) throws IOException {
            try {
                byte[] bArr = this.f31341d;
                int i10 = this.f31343f;
                this.f31343f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void m(int i10, boolean z10) throws IOException {
            y(i10, 0);
            l(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void n(int i10, AbstractC2886i abstractC2886i) throws IOException {
            y(i10, 2);
            A(abstractC2886i.size());
            abstractC2886i.s(this);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void o(int i10, int i11) throws IOException {
            y(i10, 5);
            p(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void p(int i10) throws IOException {
            try {
                byte[] bArr = this.f31341d;
                int i11 = this.f31343f;
                int i12 = i11 + 1;
                this.f31343f = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f31343f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f31343f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f31343f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void q(int i10, long j10) throws IOException {
            y(i10, 1);
            r(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void r(long j10) throws IOException {
            try {
                byte[] bArr = this.f31341d;
                int i10 = this.f31343f;
                int i11 = i10 + 1;
                this.f31343f = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f31343f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f31343f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f31343f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f31343f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f31343f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f31343f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f31343f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31343f), Integer.valueOf(this.f31342e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void s(int i10, int i11) throws IOException {
            y(i10, 0);
            t(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void t(int i10) throws IOException {
            if (i10 >= 0) {
                A(i10);
            } else {
                C(i10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void u(int i10, S s10, g0 g0Var) throws IOException {
            y(i10, 2);
            A(((AbstractC2878a) s10).e(g0Var));
            g0Var.f(s10, this.f31337a);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void v(int i10, S s10) throws IOException {
            y(1, 3);
            z(2, i10);
            y(3, 2);
            A(s10.getSerializedSize());
            s10.b(this);
            y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void w(int i10, AbstractC2886i abstractC2886i) throws IOException {
            y(1, 3);
            z(2, i10);
            n(3, abstractC2886i);
            y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void x(int i10, String str) throws IOException {
            y(i10, 2);
            int i11 = this.f31343f;
            try {
                int i12 = AbstractC2889l.i(str.length() * 3);
                int i13 = AbstractC2889l.i(str.length());
                byte[] bArr = this.f31341d;
                if (i13 != i12) {
                    A(q0.b(str));
                    this.f31343f = q0.f31368a.b(str, bArr, this.f31343f, D());
                    return;
                }
                int i14 = i11 + i13;
                this.f31343f = i14;
                int iB = q0.f31368a.b(str, bArr, i14, D());
                this.f31343f = i11;
                A((iB - i11) - i13);
                this.f31343f = iB;
            } catch (q0.d e10) {
                this.f31343f = i11;
                k(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void y(int i10, int i11) throws IOException {
            A((i10 << 3) | i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void z(int i10, int i11) throws IOException {
            y(i10, 0);
            A(i11);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public c(IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
        }

        public c(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final K2.o0 f31344g;

        public d(K2.o0 o0Var, int i10) {
            super(i10);
            this.f31344g = o0Var;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void A(int i10) throws IOException {
            J(5);
            G(i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void B(int i10, long j10) throws IOException {
            J(20);
            F(i10, 0);
            H(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void C(long j10) throws IOException {
            J(10);
            H(j10);
        }

        public final void I() throws IOException {
            this.f31344g.write(this.f31338d, 0, this.f31340f);
            this.f31340f = 0;
        }

        public final void J(int i10) throws IOException {
            if (this.f31339e - this.f31340f < i10) {
                I();
            }
        }

        public final void K(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f31340f;
            int i13 = this.f31339e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f31338d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f31340f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f31340f = i13;
            I();
            if (i16 > i13) {
                this.f31344g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f31340f = i16;
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2884g
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            K(bArr, i10, i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void l(byte b10) throws IOException {
            if (this.f31340f == this.f31339e) {
                I();
            }
            int i10 = this.f31340f;
            this.f31340f = i10 + 1;
            this.f31338d[i10] = b10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void m(int i10, boolean z10) throws IOException {
            J(11);
            F(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f31340f;
            this.f31340f = i11 + 1;
            this.f31338d[i11] = b10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void n(int i10, AbstractC2886i abstractC2886i) throws IOException {
            y(i10, 2);
            A(abstractC2886i.size());
            abstractC2886i.s(this);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void o(int i10, int i11) throws IOException {
            J(14);
            F(i10, 5);
            D(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void p(int i10) throws IOException {
            J(4);
            D(i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void q(int i10, long j10) throws IOException {
            J(18);
            F(i10, 1);
            E(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void r(long j10) throws IOException {
            J(8);
            E(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void s(int i10, int i11) throws IOException {
            J(20);
            F(i10, 0);
            if (i11 >= 0) {
                G(i11);
            } else {
                H(i11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void t(int i10) throws IOException {
            if (i10 >= 0) {
                A(i10);
            } else {
                C(i10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void u(int i10, S s10, g0 g0Var) throws IOException {
            y(i10, 2);
            A(((AbstractC2878a) s10).e(g0Var));
            g0Var.f(s10, this.f31337a);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void v(int i10, S s10) throws IOException {
            y(1, 3);
            z(2, i10);
            y(3, 2);
            A(s10.getSerializedSize());
            s10.b(this);
            y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void w(int i10, AbstractC2886i abstractC2886i) throws IOException {
            y(1, 3);
            z(2, i10);
            n(3, abstractC2886i);
            y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void x(int i10, String str) throws IOException {
            y(i10, 2);
            try {
                int length = str.length() * 3;
                int i11 = AbstractC2889l.i(length);
                int i12 = i11 + length;
                int i13 = this.f31339e;
                if (i12 > i13) {
                    byte[] bArr = new byte[length];
                    int iB = q0.f31368a.b(str, bArr, 0, length);
                    A(iB);
                    K(bArr, 0, iB);
                    return;
                }
                if (i12 > i13 - this.f31340f) {
                    I();
                }
                int i14 = AbstractC2889l.i(str.length());
                int i15 = this.f31340f;
                byte[] bArr2 = this.f31338d;
                try {
                    if (i14 != i11) {
                        int iB2 = q0.b(str);
                        G(iB2);
                        this.f31340f = q0.f31368a.b(str, bArr2, this.f31340f, iB2);
                        return;
                    }
                    int i16 = i15 + i14;
                    this.f31340f = i16;
                    int iB3 = q0.f31368a.b(str, bArr2, i16, i13 - i16);
                    this.f31340f = i15;
                    G((iB3 - i15) - i14);
                    this.f31340f = iB3;
                } catch (q0.d e10) {
                    this.f31340f = i15;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (q0.d e12) {
                k(str, e12);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void y(int i10, int i11) throws IOException {
            A((i10 << 3) | i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void z(int i10, int i11) throws IOException {
            J(20);
            F(i10, 0);
            G(i11);
        }
    }

    public static int b(int i10, AbstractC2886i abstractC2886i) {
        return c(abstractC2886i) + h(i10);
    }

    public static int c(AbstractC2886i abstractC2886i) {
        int size = abstractC2886i.size();
        return i(size) + size;
    }

    public static int d(D d10) {
        int serializedSize;
        if (d10.f31226b != null) {
            serializedSize = d10.f31226b.size();
        } else {
            serializedSize = d10.f31225a != null ? d10.f31225a.getSerializedSize() : 0;
        }
        return i(serializedSize) + serializedSize;
    }

    public static int e(int i10) {
        return i((i10 >> 31) ^ (i10 << 1));
    }

    public static int f(long j10) {
        return j((j10 >> 63) ^ (j10 << 1));
    }

    public static int g(String str) {
        int length;
        try {
            length = q0.b(str);
        } catch (q0.d unused) {
            length = str.getBytes(C2902z.f31389a).length;
        }
        return i(length) + length;
    }

    public static int h(int i10) {
        return i(i10 << 3);
    }

    public static int i(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int j(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public abstract void A(int i10) throws IOException;

    public abstract void B(int i10, long j10) throws IOException;

    public abstract void C(long j10) throws IOException;

    public final void k(String str, q0.d dVar) throws IOException {
        f31335b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C2902z.f31389a);
        try {
            A(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    public abstract void l(byte b10) throws IOException;

    public abstract void m(int i10, boolean z10) throws IOException;

    public abstract void n(int i10, AbstractC2886i abstractC2886i) throws IOException;

    public abstract void o(int i10, int i11) throws IOException;

    public abstract void p(int i10) throws IOException;

    public abstract void q(int i10, long j10) throws IOException;

    public abstract void r(long j10) throws IOException;

    public abstract void s(int i10, int i11) throws IOException;

    public abstract void t(int i10) throws IOException;

    public abstract void u(int i10, S s10, g0 g0Var) throws IOException;

    public abstract void v(int i10, S s10) throws IOException;

    public abstract void w(int i10, AbstractC2886i abstractC2886i) throws IOException;

    public abstract void x(int i10, String str) throws IOException;

    public abstract void y(int i10, int i11) throws IOException;

    public abstract void z(int i10, int i11) throws IOException;
}
