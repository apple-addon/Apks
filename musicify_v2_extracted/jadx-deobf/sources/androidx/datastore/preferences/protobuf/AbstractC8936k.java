package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p215K2.C3138o0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8936k extends AbstractC8926f {

    /* JADX INFO: renamed from: b */
    public static final Logger f31171b = Logger.getLogger(AbstractC8936k.class.getName());

    /* JADX INFO: renamed from: c */
    public static final boolean f31172c = C8945o0.f31200e;

    /* JADX INFO: renamed from: a */
    public C8938l f31173a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC8936k {

        /* JADX INFO: renamed from: d */
        public final byte[] f31174d;

        /* JADX INFO: renamed from: e */
        public final int f31175e;

        /* JADX INFO: renamed from: f */
        public int f31176f;

        public a(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f31174d = bArr;
            this.f31175e = bArr.length;
        }

        /* JADX INFO: renamed from: H */
        public final void m11967H(int i10) {
            int i11 = this.f31176f;
            int i12 = i11 + 1;
            this.f31176f = i12;
            byte[] bArr = this.f31174d;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f31176f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f31176f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f31176f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        /* JADX INFO: renamed from: I */
        public final void m11968I(long j10) {
            int i10 = this.f31176f;
            int i11 = i10 + 1;
            this.f31176f = i11;
            byte[] bArr = this.f31174d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f31176f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f31176f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f31176f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f31176f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f31176f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f31176f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f31176f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        /* JADX INFO: renamed from: J */
        public final void m11969J(int i10, int i11) {
            m11970K((i10 << 3) | i11);
        }

        /* JADX INFO: renamed from: K */
        public final void m11970K(int i10) {
            boolean z10 = AbstractC8936k.f31172c;
            byte[] bArr = this.f31174d;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f31176f;
                    this.f31176f = i11 + 1;
                    C8945o0.m12013j(bArr, i11, (byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                }
                int i12 = this.f31176f;
                this.f31176f = i12 + 1;
                C8945o0.m12013j(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f31176f;
                this.f31176f = i13 + 1;
                bArr[i13] = (byte) ((i10 | 128) & 255);
                i10 >>>= 7;
            }
            int i14 = this.f31176f;
            this.f31176f = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        /* JADX INFO: renamed from: L */
        public final void m11971L(long j10) {
            boolean z10 = AbstractC8936k.f31172c;
            byte[] bArr = this.f31174d;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f31176f;
                    this.f31176f = i10 + 1;
                    C8945o0.m12013j(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i11 = this.f31176f;
                this.f31176f = i11 + 1;
                C8945o0.m12013j(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f31176f;
                this.f31176f = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) | 128) & 255);
                j10 >>>= 7;
            }
            int i13 = this.f31176f;
            this.f31176f = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC8936k {

        /* JADX INFO: renamed from: d */
        public final byte[] f31177d;

        /* JADX INFO: renamed from: e */
        public final int f31178e;

        /* JADX INFO: renamed from: f */
        public int f31179f;

        public b(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f31177d = bArr;
            this.f31179f = 0;
            this.f31178e = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: A */
        public final void mo11944A(int i10, String str) throws IOException {
            mo11946C(i10, 2);
            mo11945B(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: B */
        public final void mo11945B(String str) throws IOException {
            int i10 = this.f31179f;
            try {
                int iM11942i = AbstractC8936k.m11942i(str.length() * 3);
                int iM11942i2 = AbstractC8936k.m11942i(str.length());
                int i11 = this.f31178e;
                byte[] bArr = this.f31177d;
                if (iM11942i2 != iM11942i) {
                    mo11948E(C8947p0.m12048a(str));
                    int i12 = this.f31179f;
                    this.f31179f = C8947p0.f31204a.mo12051b(str, bArr, i12, i11 - i12);
                    return;
                }
                int i13 = i10 + iM11942i2;
                this.f31179f = i13;
                int iMo12051b = C8947p0.f31204a.mo12051b(str, bArr, i13, i11 - i13);
                this.f31179f = i10;
                mo11948E((iMo12051b - i10) - iM11942i2);
                this.f31179f = iMo12051b;
            } catch (C8947p0.d e10) {
                this.f31179f = i10;
                m11951k(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: C */
        public final void mo11946C(int i10, int i11) throws IOException {
            mo11948E((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: D */
        public final void mo11947D(int i10, int i11) throws IOException {
            mo11946C(i10, 0);
            mo11948E(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: E */
        public final void mo11948E(int i10) throws IOException {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f31177d;
                if (i11 == 0) {
                    int i12 = this.f31179f;
                    this.f31179f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f31179f;
                        this.f31179f = i13 + 1;
                        bArr[i13] = (byte) ((i10 | 128) & 255);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(this.f31178e), 1), e10);
                    }
                }
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(this.f31178e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: F */
        public final void mo11949F(int i10, long j10) throws IOException {
            mo11946C(i10, 0);
            mo11950G(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: G */
        public final void mo11950G(long j10) throws IOException {
            boolean z10 = AbstractC8936k.f31172c;
            int i10 = this.f31178e;
            byte[] bArr = this.f31177d;
            if (z10 && i10 - this.f31179f >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i11 = this.f31179f;
                    this.f31179f = i11 + 1;
                    C8945o0.m12013j(bArr, i11, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i12 = this.f31179f;
                this.f31179f = i12 + 1;
                C8945o0.m12013j(bArr, i12, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = this.f31179f;
                    this.f31179f = i13 + 1;
                    bArr[i13] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(i10), 1), e10);
                }
            }
            int i14 = this.f31179f;
            this.f31179f = i14 + 1;
            bArr[i14] = (byte) j10;
        }

        /* JADX INFO: renamed from: H */
        public final void m11972H(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f31177d, this.f31179f, i11);
                this.f31179f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(this.f31178e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8926f
        /* JADX INFO: renamed from: a */
        public final void mo11813a(byte[] bArr, int i10, int i11) throws IOException {
            m11972H(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: l */
        public final void mo11952l(byte b10) throws IOException {
            try {
                byte[] bArr = this.f31177d;
                int i10 = this.f31179f;
                this.f31179f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(this.f31178e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: m */
        public final void mo11953m(int i10, boolean z10) throws IOException {
            mo11946C(i10, 0);
            mo11952l(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: n */
        public final void mo11954n(int i10, byte[] bArr) throws IOException {
            mo11948E(i10);
            m11972H(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: o */
        public final void mo11955o(int i10, AbstractC8930h abstractC8930h) throws IOException {
            mo11946C(i10, 2);
            mo11956p(abstractC8930h);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: p */
        public final void mo11956p(AbstractC8930h abstractC8930h) throws IOException {
            mo11948E(abstractC8930h.size());
            abstractC8930h.mo11852s(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: q */
        public final void mo11957q(int i10, int i11) throws IOException {
            mo11946C(i10, 5);
            mo11958r(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: r */
        public final void mo11958r(int i10) throws IOException {
            try {
                byte[] bArr = this.f31177d;
                int i11 = this.f31179f;
                int i12 = i11 + 1;
                this.f31179f = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f31179f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f31179f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f31179f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(this.f31178e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: s */
        public final void mo11959s(int i10, long j10) throws IOException {
            mo11946C(i10, 1);
            mo11960t(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: t */
        public final void mo11960t(long j10) throws IOException {
            try {
                byte[] bArr = this.f31177d;
                int i10 = this.f31179f;
                int i11 = i10 + 1;
                this.f31179f = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f31179f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f31179f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f31179f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f31179f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f31179f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f31179f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f31179f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31179f), Integer.valueOf(this.f31178e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: u */
        public final void mo11961u(int i10, int i11) throws IOException {
            mo11946C(i10, 0);
            mo11962v(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: v */
        public final void mo11962v(int i10) throws IOException {
            if (i10 >= 0) {
                mo11948E(i10);
            } else {
                mo11950G(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: w */
        public final void mo11963w(int i10, InterfaceC8907Q interfaceC8907Q, InterfaceC8927f0 interfaceC8927f0) throws IOException {
            mo11946C(i10, 2);
            mo11948E(((AbstractC8916a) interfaceC8907Q).mo11803d(interfaceC8927f0));
            interfaceC8927f0.mo11784h(interfaceC8907Q, this.f31173a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: x */
        public final void mo11964x(InterfaceC8907Q interfaceC8907Q) throws IOException {
            mo11948E(interfaceC8907Q.getSerializedSize());
            interfaceC8907Q.mo11752b(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: y */
        public final void mo11965y(int i10, InterfaceC8907Q interfaceC8907Q) throws IOException {
            mo11946C(1, 3);
            mo11947D(2, i10);
            mo11946C(3, 2);
            mo11964x(interfaceC8907Q);
            mo11946C(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: z */
        public final void mo11966z(int i10, AbstractC8930h abstractC8930h) throws IOException {
            mo11946C(1, 3);
            mo11947D(2, i10);
            mo11955o(3, abstractC8930h);
            mo11946C(1, 4);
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

        /* JADX INFO: renamed from: g */
        public final C3138o0 f31180g;

        public d(C3138o0 c3138o0, int i10) {
            super(i10);
            this.f31180g = c3138o0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: A */
        public final void mo11944A(int i10, String str) throws IOException {
            mo11946C(i10, 2);
            mo11945B(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: B */
        public final void mo11945B(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int iM11942i = AbstractC8936k.m11942i(length);
                int i10 = iM11942i + length;
                int i11 = this.f31175e;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iMo12051b = C8947p0.f31204a.mo12051b(str, bArr, 0, length);
                    mo11948E(iMo12051b);
                    m11975O(bArr, 0, iMo12051b);
                    return;
                }
                if (i10 > i11 - this.f31176f) {
                    m11973M();
                }
                int iM11942i2 = AbstractC8936k.m11942i(str.length());
                int i12 = this.f31176f;
                byte[] bArr2 = this.f31174d;
                try {
                    if (iM11942i2 == iM11942i) {
                        int i13 = i12 + iM11942i2;
                        this.f31176f = i13;
                        int iMo12051b2 = C8947p0.f31204a.mo12051b(str, bArr2, i13, i11 - i13);
                        this.f31176f = i12;
                        m11970K((iMo12051b2 - i12) - iM11942i2);
                        this.f31176f = iMo12051b2;
                    } else {
                        int iM12048a = C8947p0.m12048a(str);
                        m11970K(iM12048a);
                        this.f31176f = C8947p0.f31204a.mo12051b(str, bArr2, this.f31176f, iM12048a);
                    }
                } catch (C8947p0.d e10) {
                    this.f31176f = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (C8947p0.d e12) {
                m11951k(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: C */
        public final void mo11946C(int i10, int i11) throws IOException {
            mo11948E((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: D */
        public final void mo11947D(int i10, int i11) throws IOException {
            m11974N(20);
            m11969J(i10, 0);
            m11970K(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: E */
        public final void mo11948E(int i10) throws IOException {
            m11974N(5);
            m11970K(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: F */
        public final void mo11949F(int i10, long j10) throws IOException {
            m11974N(20);
            m11969J(i10, 0);
            m11971L(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: G */
        public final void mo11950G(long j10) throws IOException {
            m11974N(10);
            m11971L(j10);
        }

        /* JADX INFO: renamed from: M */
        public final void m11973M() throws IOException {
            this.f31180g.write(this.f31174d, 0, this.f31176f);
            this.f31176f = 0;
        }

        /* JADX INFO: renamed from: N */
        public final void m11974N(int i10) throws IOException {
            if (this.f31175e - this.f31176f < i10) {
                m11973M();
            }
        }

        /* JADX INFO: renamed from: O */
        public final void m11975O(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f31176f;
            int i13 = this.f31175e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f31174d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f31176f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f31176f = i13;
            m11973M();
            if (i16 > i13) {
                this.f31180g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f31176f = i16;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8926f
        /* JADX INFO: renamed from: a */
        public final void mo11813a(byte[] bArr, int i10, int i11) throws IOException {
            m11975O(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: l */
        public final void mo11952l(byte b10) throws IOException {
            if (this.f31176f == this.f31175e) {
                m11973M();
            }
            int i10 = this.f31176f;
            this.f31176f = i10 + 1;
            this.f31174d[i10] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: m */
        public final void mo11953m(int i10, boolean z10) throws IOException {
            m11974N(11);
            m11969J(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f31176f;
            this.f31176f = i11 + 1;
            this.f31174d[i11] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: n */
        public final void mo11954n(int i10, byte[] bArr) throws IOException {
            mo11948E(i10);
            m11975O(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: o */
        public final void mo11955o(int i10, AbstractC8930h abstractC8930h) throws IOException {
            mo11946C(i10, 2);
            mo11956p(abstractC8930h);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: p */
        public final void mo11956p(AbstractC8930h abstractC8930h) throws IOException {
            mo11948E(abstractC8930h.size());
            abstractC8930h.mo11852s(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: q */
        public final void mo11957q(int i10, int i11) throws IOException {
            m11974N(14);
            m11969J(i10, 5);
            m11967H(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: r */
        public final void mo11958r(int i10) throws IOException {
            m11974N(4);
            m11967H(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: s */
        public final void mo11959s(int i10, long j10) throws IOException {
            m11974N(18);
            m11969J(i10, 1);
            m11968I(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: t */
        public final void mo11960t(long j10) throws IOException {
            m11974N(8);
            m11968I(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: u */
        public final void mo11961u(int i10, int i11) throws IOException {
            m11974N(20);
            m11969J(i10, 0);
            if (i11 >= 0) {
                m11970K(i11);
            } else {
                m11971L(i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: v */
        public final void mo11962v(int i10) throws IOException {
            if (i10 >= 0) {
                mo11948E(i10);
            } else {
                mo11950G(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: w */
        public final void mo11963w(int i10, InterfaceC8907Q interfaceC8907Q, InterfaceC8927f0 interfaceC8927f0) throws IOException {
            mo11946C(i10, 2);
            mo11948E(((AbstractC8916a) interfaceC8907Q).mo11803d(interfaceC8927f0));
            interfaceC8927f0.mo11784h(interfaceC8907Q, this.f31173a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: x */
        public final void mo11964x(InterfaceC8907Q interfaceC8907Q) throws IOException {
            mo11948E(interfaceC8907Q.getSerializedSize());
            interfaceC8907Q.mo11752b(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: y */
        public final void mo11965y(int i10, InterfaceC8907Q interfaceC8907Q) throws IOException {
            mo11946C(1, 3);
            mo11947D(2, i10);
            mo11946C(3, 2);
            mo11964x(interfaceC8907Q);
            mo11946C(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8936k
        /* JADX INFO: renamed from: z */
        public final void mo11966z(int i10, AbstractC8930h abstractC8930h) throws IOException {
            mo11946C(1, 3);
            mo11947D(2, i10);
            mo11955o(3, abstractC8930h);
            mo11946C(1, 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m11935b(int i10, AbstractC8930h abstractC8930h) {
        return m11936c(abstractC8930h) + m11941h(i10);
    }

    /* JADX INFO: renamed from: c */
    public static int m11936c(AbstractC8930h abstractC8930h) {
        int size = abstractC8930h.size();
        return m11942i(size) + size;
    }

    /* JADX INFO: renamed from: d */
    public static int m11937d(C8893C c8893c) {
        int serializedSize;
        if (c8893c.f31060b != null) {
            serializedSize = c8893c.f31060b.size();
        } else {
            serializedSize = c8893c.f31059a != null ? c8893c.f31059a.getSerializedSize() : 0;
        }
        return m11942i(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: e */
    public static int m11938e(int i10) {
        return m11942i((i10 >> 31) ^ (i10 << 1));
    }

    /* JADX INFO: renamed from: f */
    public static int m11939f(long j10) {
        return m11943j((j10 >> 63) ^ (j10 << 1));
    }

    /* JADX INFO: renamed from: g */
    public static int m11940g(String str) {
        int length;
        try {
            length = C8947p0.m12048a(str);
        } catch (C8947p0.d unused) {
            length = str.getBytes(C8959y.f31224a).length;
        }
        return m11942i(length) + length;
    }

    /* JADX INFO: renamed from: h */
    public static int m11941h(int i10) {
        return m11942i(i10 << 3);
    }

    /* JADX INFO: renamed from: i */
    public static int m11942i(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: j */
    public static int m11943j(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo11944A(int i10, String str) throws IOException;

    /* JADX INFO: renamed from: B */
    public abstract void mo11945B(String str) throws IOException;

    /* JADX INFO: renamed from: C */
    public abstract void mo11946C(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: D */
    public abstract void mo11947D(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: E */
    public abstract void mo11948E(int i10) throws IOException;

    /* JADX INFO: renamed from: F */
    public abstract void mo11949F(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: G */
    public abstract void mo11950G(long j10) throws IOException;

    /* JADX INFO: renamed from: k */
    public final void m11951k(String str, C8947p0.d dVar) throws IOException {
        f31171b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C8959y.f31224a);
        try {
            mo11948E(bytes.length);
            mo11813a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo11952l(byte b10) throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract void mo11953m(int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract void mo11954n(int i10, byte[] bArr) throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract void mo11955o(int i10, AbstractC8930h abstractC8930h) throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract void mo11956p(AbstractC8930h abstractC8930h) throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract void mo11957q(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo11958r(int i10) throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract void mo11959s(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract void mo11960t(long j10) throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract void mo11961u(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract void mo11962v(int i10) throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract void mo11963w(int i10, InterfaceC8907Q interfaceC8907Q, InterfaceC8927f0 interfaceC8927f0) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract void mo11964x(InterfaceC8907Q interfaceC8907Q) throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract void mo11965y(int i10, InterfaceC8907Q interfaceC8907Q) throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract void mo11966z(int i10, AbstractC8930h abstractC8930h) throws IOException;
}
