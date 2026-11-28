package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2838k extends AbstractC2833f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f30715b = Logger.getLogger(AbstractC2838k.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f30716c = o0.f30744e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2839l f30717a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC2838k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f30718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30720f;

        public a(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f30718d = bArr;
            this.f30719e = bArr.length;
        }

        public final void H(int i10) {
            int i11 = this.f30720f;
            int i12 = i11 + 1;
            this.f30720f = i12;
            byte[] bArr = this.f30718d;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f30720f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f30720f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f30720f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        public final void I(long j10) {
            int i10 = this.f30720f;
            int i11 = i10 + 1;
            this.f30720f = i11;
            byte[] bArr = this.f30718d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f30720f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f30720f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f30720f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f30720f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f30720f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f30720f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f30720f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        public final void J(int i10, int i11) {
            K((i10 << 3) | i11);
        }

        public final void K(int i10) {
            boolean z10 = AbstractC2838k.f30716c;
            byte[] bArr = this.f30718d;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f30720f;
                    this.f30720f = i11 + 1;
                    o0.j(bArr, i11, (byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                }
                int i12 = this.f30720f;
                this.f30720f = i12 + 1;
                o0.j(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f30720f;
                this.f30720f = i13 + 1;
                bArr[i13] = (byte) ((i10 | 128) & 255);
                i10 >>>= 7;
            }
            int i14 = this.f30720f;
            this.f30720f = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        public final void L(long j10) {
            boolean z10 = AbstractC2838k.f30716c;
            byte[] bArr = this.f30718d;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f30720f;
                    this.f30720f = i10 + 1;
                    o0.j(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i11 = this.f30720f;
                this.f30720f = i11 + 1;
                o0.j(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f30720f;
                this.f30720f = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) | 128) & 255);
                j10 >>>= 7;
            }
            int i13 = this.f30720f;
            this.f30720f = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC2838k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f30721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30722e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30723f;

        public b(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f30721d = bArr;
            this.f30723f = 0;
            this.f30722e = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void A(int i10, String str) throws IOException {
            C(i10, 2);
            B(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void B(String str) throws IOException {
            int i10 = this.f30723f;
            try {
                int i11 = AbstractC2838k.i(str.length() * 3);
                int i12 = AbstractC2838k.i(str.length());
                int i13 = this.f30722e;
                byte[] bArr = this.f30721d;
                if (i12 != i11) {
                    E(p0.a(str));
                    int i14 = this.f30723f;
                    this.f30723f = p0.f30748a.b(str, bArr, i14, i13 - i14);
                    return;
                }
                int i15 = i10 + i12;
                this.f30723f = i15;
                int iB = p0.f30748a.b(str, bArr, i15, i13 - i15);
                this.f30723f = i10;
                E((iB - i10) - i12);
                this.f30723f = iB;
            } catch (p0.d e10) {
                this.f30723f = i10;
                k(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void C(int i10, int i11) throws IOException {
            E((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void D(int i10, int i11) throws IOException {
            C(i10, 0);
            E(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void E(int i10) throws IOException {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f30721d;
                if (i11 == 0) {
                    int i12 = this.f30723f;
                    this.f30723f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f30723f;
                        this.f30723f = i13 + 1;
                        bArr[i13] = (byte) ((i10 | 128) & 255);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(this.f30722e), 1), e10);
                    }
                }
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(this.f30722e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void F(int i10, long j10) throws IOException {
            C(i10, 0);
            G(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void G(long j10) throws IOException {
            boolean z10 = AbstractC2838k.f30716c;
            int i10 = this.f30722e;
            byte[] bArr = this.f30721d;
            if (z10 && i10 - this.f30723f >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i11 = this.f30723f;
                    this.f30723f = i11 + 1;
                    o0.j(bArr, i11, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i12 = this.f30723f;
                this.f30723f = i12 + 1;
                o0.j(bArr, i12, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = this.f30723f;
                    this.f30723f = i13 + 1;
                    bArr[i13] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(i10), 1), e10);
                }
            }
            int i14 = this.f30723f;
            this.f30723f = i14 + 1;
            bArr[i14] = (byte) j10;
        }

        public final void H(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f30721d, this.f30723f, i11);
                this.f30723f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(this.f30722e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2833f
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            H(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void l(byte b10) throws IOException {
            try {
                byte[] bArr = this.f30721d;
                int i10 = this.f30723f;
                this.f30723f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(this.f30722e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void m(int i10, boolean z10) throws IOException {
            C(i10, 0);
            l(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void n(int i10, byte[] bArr) throws IOException {
            E(i10);
            H(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void o(int i10, AbstractC2835h abstractC2835h) throws IOException {
            C(i10, 2);
            p(abstractC2835h);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void p(AbstractC2835h abstractC2835h) throws IOException {
            E(abstractC2835h.size());
            abstractC2835h.s(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void q(int i10, int i11) throws IOException {
            C(i10, 5);
            r(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void r(int i10) throws IOException {
            try {
                byte[] bArr = this.f30721d;
                int i11 = this.f30723f;
                int i12 = i11 + 1;
                this.f30723f = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f30723f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f30723f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f30723f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(this.f30722e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void s(int i10, long j10) throws IOException {
            C(i10, 1);
            t(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void t(long j10) throws IOException {
            try {
                byte[] bArr = this.f30721d;
                int i10 = this.f30723f;
                int i11 = i10 + 1;
                this.f30723f = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f30723f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f30723f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f30723f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f30723f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f30723f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f30723f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f30723f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f30723f), Integer.valueOf(this.f30722e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void u(int i10, int i11) throws IOException {
            C(i10, 0);
            v(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void v(int i10) throws IOException {
            if (i10 >= 0) {
                E(i10);
            } else {
                G(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void w(int i10, Q q2, f0 f0Var) throws IOException {
            C(i10, 2);
            E(((AbstractC2828a) q2).d(f0Var));
            f0Var.h(q2, this.f30717a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void x(Q q2) throws IOException {
            E(q2.getSerializedSize());
            q2.b(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void y(int i10, Q q2) throws IOException {
            C(1, 3);
            D(2, i10);
            C(3, 2);
            x(q2);
            C(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void z(int i10, AbstractC2835h abstractC2835h) throws IOException {
            C(1, 3);
            D(2, i10);
            o(3, abstractC2835h);
            C(1, 4);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$c */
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

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final K2.o0 f30724g;

        public d(K2.o0 o0Var, int i10) {
            super(i10);
            this.f30724g = o0Var;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void A(int i10, String str) throws IOException {
            C(i10, 2);
            B(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void B(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int i10 = AbstractC2838k.i(length);
                int i11 = i10 + length;
                int i12 = this.f30719e;
                if (i11 > i12) {
                    byte[] bArr = new byte[length];
                    int iB = p0.f30748a.b(str, bArr, 0, length);
                    E(iB);
                    O(bArr, 0, iB);
                    return;
                }
                if (i11 > i12 - this.f30720f) {
                    M();
                }
                int i13 = AbstractC2838k.i(str.length());
                int i14 = this.f30720f;
                byte[] bArr2 = this.f30718d;
                try {
                    if (i13 == i10) {
                        int i15 = i14 + i13;
                        this.f30720f = i15;
                        int iB2 = p0.f30748a.b(str, bArr2, i15, i12 - i15);
                        this.f30720f = i14;
                        K((iB2 - i14) - i13);
                        this.f30720f = iB2;
                    } else {
                        int iA = p0.a(str);
                        K(iA);
                        this.f30720f = p0.f30748a.b(str, bArr2, this.f30720f, iA);
                    }
                } catch (p0.d e10) {
                    this.f30720f = i14;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (p0.d e12) {
                k(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void C(int i10, int i11) throws IOException {
            E((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void D(int i10, int i11) throws IOException {
            N(20);
            J(i10, 0);
            K(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void E(int i10) throws IOException {
            N(5);
            K(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void F(int i10, long j10) throws IOException {
            N(20);
            J(i10, 0);
            L(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void G(long j10) throws IOException {
            N(10);
            L(j10);
        }

        public final void M() throws IOException {
            this.f30724g.write(this.f30718d, 0, this.f30720f);
            this.f30720f = 0;
        }

        public final void N(int i10) throws IOException {
            if (this.f30719e - this.f30720f < i10) {
                M();
            }
        }

        public final void O(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f30720f;
            int i13 = this.f30719e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f30718d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f30720f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f30720f = i13;
            M();
            if (i16 > i13) {
                this.f30724g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f30720f = i16;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2833f
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            O(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void l(byte b10) throws IOException {
            if (this.f30720f == this.f30719e) {
                M();
            }
            int i10 = this.f30720f;
            this.f30720f = i10 + 1;
            this.f30718d[i10] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void m(int i10, boolean z10) throws IOException {
            N(11);
            J(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f30720f;
            this.f30720f = i11 + 1;
            this.f30718d[i11] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void n(int i10, byte[] bArr) throws IOException {
            E(i10);
            O(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void o(int i10, AbstractC2835h abstractC2835h) throws IOException {
            C(i10, 2);
            p(abstractC2835h);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void p(AbstractC2835h abstractC2835h) throws IOException {
            E(abstractC2835h.size());
            abstractC2835h.s(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void q(int i10, int i11) throws IOException {
            N(14);
            J(i10, 5);
            H(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void r(int i10) throws IOException {
            N(4);
            H(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void s(int i10, long j10) throws IOException {
            N(18);
            J(i10, 1);
            I(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void t(long j10) throws IOException {
            N(8);
            I(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void u(int i10, int i11) throws IOException {
            N(20);
            J(i10, 0);
            if (i11 >= 0) {
                K(i11);
            } else {
                L(i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void v(int i10) throws IOException {
            if (i10 >= 0) {
                E(i10);
            } else {
                G(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void w(int i10, Q q2, f0 f0Var) throws IOException {
            C(i10, 2);
            E(((AbstractC2828a) q2).d(f0Var));
            f0Var.h(q2, this.f30717a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void x(Q q2) throws IOException {
            E(q2.getSerializedSize());
            q2.b(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void y(int i10, Q q2) throws IOException {
            C(1, 3);
            D(2, i10);
            C(3, 2);
            x(q2);
            C(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void z(int i10, AbstractC2835h abstractC2835h) throws IOException {
            C(1, 3);
            D(2, i10);
            o(3, abstractC2835h);
            C(1, 4);
        }
    }

    public static int b(int i10, AbstractC2835h abstractC2835h) {
        return c(abstractC2835h) + h(i10);
    }

    public static int c(AbstractC2835h abstractC2835h) {
        int size = abstractC2835h.size();
        return i(size) + size;
    }

    public static int d(C c10) {
        int serializedSize;
        if (c10.f30606b != null) {
            serializedSize = c10.f30606b.size();
        } else {
            serializedSize = c10.f30605a != null ? c10.f30605a.getSerializedSize() : 0;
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
            length = p0.a(str);
        } catch (p0.d unused) {
            length = str.getBytes(C2851y.f30768a).length;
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

    public abstract void A(int i10, String str) throws IOException;

    public abstract void B(String str) throws IOException;

    public abstract void C(int i10, int i11) throws IOException;

    public abstract void D(int i10, int i11) throws IOException;

    public abstract void E(int i10) throws IOException;

    public abstract void F(int i10, long j10) throws IOException;

    public abstract void G(long j10) throws IOException;

    public final void k(String str, p0.d dVar) throws IOException {
        f30715b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C2851y.f30768a);
        try {
            E(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    public abstract void l(byte b10) throws IOException;

    public abstract void m(int i10, boolean z10) throws IOException;

    public abstract void n(int i10, byte[] bArr) throws IOException;

    public abstract void o(int i10, AbstractC2835h abstractC2835h) throws IOException;

    public abstract void p(AbstractC2835h abstractC2835h) throws IOException;

    public abstract void q(int i10, int i11) throws IOException;

    public abstract void r(int i10) throws IOException;

    public abstract void s(int i10, long j10) throws IOException;

    public abstract void t(long j10) throws IOException;

    public abstract void u(int i10, int i11) throws IOException;

    public abstract void v(int i10) throws IOException;

    public abstract void w(int i10, Q q2, f0 f0Var) throws IOException;

    public abstract void x(Q q2) throws IOException;

    public abstract void y(int i10, Q q2) throws IOException;

    public abstract void z(int i10, AbstractC2835h abstractC2835h) throws IOException;
}
