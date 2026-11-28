package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p215K2.C3138o0;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9100l extends AbstractC9090g {

    /* JADX INFO: renamed from: b */
    public static final Logger f31800b = Logger.getLogger(AbstractC9100l.class.getName());

    /* JADX INFO: renamed from: c */
    public static final boolean f31801c = C9109p0.f31829e;

    /* JADX INFO: renamed from: a */
    public C9102m f31802a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC9100l {

        /* JADX INFO: renamed from: d */
        public final byte[] f31803d;

        /* JADX INFO: renamed from: e */
        public final int f31804e;

        /* JADX INFO: renamed from: f */
        public int f31805f;

        public a(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f31803d = bArr;
            this.f31804e = bArr.length;
        }

        /* JADX INFO: renamed from: D */
        public final void m12643D(int i10) {
            int i11 = this.f31805f;
            int i12 = i11 + 1;
            this.f31805f = i12;
            byte[] bArr = this.f31803d;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f31805f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f31805f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f31805f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        /* JADX INFO: renamed from: E */
        public final void m12644E(long j10) {
            int i10 = this.f31805f;
            int i11 = i10 + 1;
            this.f31805f = i11;
            byte[] bArr = this.f31803d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f31805f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f31805f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f31805f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f31805f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f31805f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f31805f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f31805f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        /* JADX INFO: renamed from: F */
        public final void m12645F(int i10, int i11) {
            m12646G((i10 << 3) | i11);
        }

        /* JADX INFO: renamed from: G */
        public final void m12646G(int i10) {
            boolean z10 = AbstractC9100l.f31801c;
            byte[] bArr = this.f31803d;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f31805f;
                    this.f31805f = i11 + 1;
                    C9109p0.m12690k(bArr, i11, (byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                }
                int i12 = this.f31805f;
                this.f31805f = i12 + 1;
                C9109p0.m12690k(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f31805f;
                this.f31805f = i13 + 1;
                bArr[i13] = (byte) ((i10 | 128) & 255);
                i10 >>>= 7;
            }
            int i14 = this.f31805f;
            this.f31805f = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        /* JADX INFO: renamed from: H */
        public final void m12647H(long j10) {
            boolean z10 = AbstractC9100l.f31801c;
            byte[] bArr = this.f31803d;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f31805f;
                    this.f31805f = i10 + 1;
                    C9109p0.m12690k(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i11 = this.f31805f;
                this.f31805f = i11 + 1;
                C9109p0.m12690k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f31805f;
                this.f31805f = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) | 128) & 255);
                j10 >>>= 7;
            }
            int i13 = this.f31805f;
            this.f31805f = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC9100l {

        /* JADX INFO: renamed from: d */
        public final byte[] f31806d;

        /* JADX INFO: renamed from: e */
        public final int f31807e;

        /* JADX INFO: renamed from: f */
        public int f31808f;

        public b(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f31806d = bArr;
            this.f31808f = 0;
            this.f31807e = i10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: A */
        public final void mo12624A(int i10) throws IOException {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f31806d;
                if (i11 == 0) {
                    int i12 = this.f31808f;
                    this.f31808f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f31808f;
                        this.f31808f = i13 + 1;
                        bArr[i13] = (byte) ((i10 | 128) & 255);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), 1), e10);
                    }
                }
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: B */
        public final void mo12625B(int i10, long j10) throws IOException {
            mo12641y(i10, 0);
            mo12626C(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: C */
        public final void mo12626C(long j10) throws IOException {
            boolean z10 = AbstractC9100l.f31801c;
            byte[] bArr = this.f31806d;
            if (z10 && m12648D() >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f31808f;
                    this.f31808f = i10 + 1;
                    C9109p0.m12690k(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                int i11 = this.f31808f;
                this.f31808f = i11 + 1;
                C9109p0.m12690k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = this.f31808f;
                    this.f31808f = i12 + 1;
                    bArr[i12] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), 1), e10);
                }
            }
            int i13 = this.f31808f;
            this.f31808f = i13 + 1;
            bArr[i13] = (byte) j10;
        }

        /* JADX INFO: renamed from: D */
        public final int m12648D() {
            return this.f31807e - this.f31808f;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9090g
        /* JADX INFO: renamed from: a */
        public final void mo12492a(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f31806d, this.f31808f, i11);
                this.f31808f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: l */
        public final void mo12628l(byte b10) throws IOException {
            try {
                byte[] bArr = this.f31806d;
                int i10 = this.f31808f;
                this.f31808f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: m */
        public final void mo12629m(int i10, boolean z10) throws IOException {
            mo12641y(i10, 0);
            mo12628l(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: n */
        public final void mo12630n(int i10, AbstractC9094i abstractC9094i) throws IOException {
            mo12641y(i10, 2);
            mo12624A(abstractC9094i.size());
            abstractC9094i.mo12531s(this);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: o */
        public final void mo12631o(int i10, int i11) throws IOException {
            mo12641y(i10, 5);
            mo12632p(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: p */
        public final void mo12632p(int i10) throws IOException {
            try {
                byte[] bArr = this.f31806d;
                int i11 = this.f31808f;
                int i12 = i11 + 1;
                this.f31808f = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f31808f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f31808f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f31808f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: q */
        public final void mo12633q(int i10, long j10) throws IOException {
            mo12641y(i10, 1);
            mo12634r(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: r */
        public final void mo12634r(long j10) throws IOException {
            try {
                byte[] bArr = this.f31806d;
                int i10 = this.f31808f;
                int i11 = i10 + 1;
                this.f31808f = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f31808f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f31808f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f31808f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f31808f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f31808f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f31808f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f31808f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f31808f), Integer.valueOf(this.f31807e), 1), e10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: s */
        public final void mo12635s(int i10, int i11) throws IOException {
            mo12641y(i10, 0);
            mo12636t(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: t */
        public final void mo12636t(int i10) throws IOException {
            if (i10 >= 0) {
                mo12624A(i10);
            } else {
                mo12626C(i10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: u */
        public final void mo12637u(int i10, InterfaceC9070S interfaceC9070S, InterfaceC9091g0 interfaceC9091g0) throws IOException {
            mo12641y(i10, 2);
            mo12624A(((AbstractC9078a) interfaceC9070S).mo12469e(interfaceC9091g0));
            interfaceC9091g0.mo12447f(interfaceC9070S, this.f31802a);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: v */
        public final void mo12638v(int i10, InterfaceC9070S interfaceC9070S) throws IOException {
            mo12641y(1, 3);
            mo12642z(2, i10);
            mo12641y(3, 2);
            mo12624A(interfaceC9070S.getSerializedSize());
            interfaceC9070S.mo12410b(this);
            mo12641y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: w */
        public final void mo12639w(int i10, AbstractC9094i abstractC9094i) throws IOException {
            mo12641y(1, 3);
            mo12642z(2, i10);
            mo12630n(3, abstractC9094i);
            mo12641y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: x */
        public final void mo12640x(int i10, String str) throws IOException {
            mo12641y(i10, 2);
            int i11 = this.f31808f;
            try {
                int iM12622i = AbstractC9100l.m12622i(str.length() * 3);
                int iM12622i2 = AbstractC9100l.m12622i(str.length());
                byte[] bArr = this.f31806d;
                if (iM12622i2 != iM12622i) {
                    mo12624A(C9111q0.m12727b(str));
                    this.f31808f = C9111q0.f31833a.mo12732b(str, bArr, this.f31808f, m12648D());
                    return;
                }
                int i12 = i11 + iM12622i2;
                this.f31808f = i12;
                int iMo12732b = C9111q0.f31833a.mo12732b(str, bArr, i12, m12648D());
                this.f31808f = i11;
                mo12624A((iMo12732b - i11) - iM12622i2);
                this.f31808f = iMo12732b;
            } catch (C9111q0.d e10) {
                this.f31808f = i11;
                m12627k(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: y */
        public final void mo12641y(int i10, int i11) throws IOException {
            mo12624A((i10 << 3) | i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: z */
        public final void mo12642z(int i10, int i11) throws IOException {
            mo12641y(i10, 0);
            mo12624A(i11);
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

        /* JADX INFO: renamed from: g */
        public final C3138o0 f31809g;

        public d(C3138o0 c3138o0, int i10) {
            super(i10);
            this.f31809g = c3138o0;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: A */
        public final void mo12624A(int i10) throws IOException {
            m12650J(5);
            m12646G(i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: B */
        public final void mo12625B(int i10, long j10) throws IOException {
            m12650J(20);
            m12645F(i10, 0);
            m12647H(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: C */
        public final void mo12626C(long j10) throws IOException {
            m12650J(10);
            m12647H(j10);
        }

        /* JADX INFO: renamed from: I */
        public final void m12649I() throws IOException {
            this.f31809g.write(this.f31803d, 0, this.f31805f);
            this.f31805f = 0;
        }

        /* JADX INFO: renamed from: J */
        public final void m12650J(int i10) throws IOException {
            if (this.f31804e - this.f31805f < i10) {
                m12649I();
            }
        }

        /* JADX INFO: renamed from: K */
        public final void m12651K(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f31805f;
            int i13 = this.f31804e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f31803d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f31805f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f31805f = i13;
            m12649I();
            if (i16 > i13) {
                this.f31809g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f31805f = i16;
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9090g
        /* JADX INFO: renamed from: a */
        public final void mo12492a(byte[] bArr, int i10, int i11) throws IOException {
            m12651K(bArr, i10, i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: l */
        public final void mo12628l(byte b10) throws IOException {
            if (this.f31805f == this.f31804e) {
                m12649I();
            }
            int i10 = this.f31805f;
            this.f31805f = i10 + 1;
            this.f31803d[i10] = b10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: m */
        public final void mo12629m(int i10, boolean z10) throws IOException {
            m12650J(11);
            m12645F(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f31805f;
            this.f31805f = i11 + 1;
            this.f31803d[i11] = b10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: n */
        public final void mo12630n(int i10, AbstractC9094i abstractC9094i) throws IOException {
            mo12641y(i10, 2);
            mo12624A(abstractC9094i.size());
            abstractC9094i.mo12531s(this);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: o */
        public final void mo12631o(int i10, int i11) throws IOException {
            m12650J(14);
            m12645F(i10, 5);
            m12643D(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: p */
        public final void mo12632p(int i10) throws IOException {
            m12650J(4);
            m12643D(i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: q */
        public final void mo12633q(int i10, long j10) throws IOException {
            m12650J(18);
            m12645F(i10, 1);
            m12644E(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: r */
        public final void mo12634r(long j10) throws IOException {
            m12650J(8);
            m12644E(j10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: s */
        public final void mo12635s(int i10, int i11) throws IOException {
            m12650J(20);
            m12645F(i10, 0);
            if (i11 >= 0) {
                m12646G(i11);
            } else {
                m12647H(i11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: t */
        public final void mo12636t(int i10) throws IOException {
            if (i10 >= 0) {
                mo12624A(i10);
            } else {
                mo12626C(i10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: u */
        public final void mo12637u(int i10, InterfaceC9070S interfaceC9070S, InterfaceC9091g0 interfaceC9091g0) throws IOException {
            mo12641y(i10, 2);
            mo12624A(((AbstractC9078a) interfaceC9070S).mo12469e(interfaceC9091g0));
            interfaceC9091g0.mo12447f(interfaceC9070S, this.f31802a);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: v */
        public final void mo12638v(int i10, InterfaceC9070S interfaceC9070S) throws IOException {
            mo12641y(1, 3);
            mo12642z(2, i10);
            mo12641y(3, 2);
            mo12624A(interfaceC9070S.getSerializedSize());
            interfaceC9070S.mo12410b(this);
            mo12641y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: w */
        public final void mo12639w(int i10, AbstractC9094i abstractC9094i) throws IOException {
            mo12641y(1, 3);
            mo12642z(2, i10);
            mo12630n(3, abstractC9094i);
            mo12641y(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: x */
        public final void mo12640x(int i10, String str) throws IOException {
            mo12641y(i10, 2);
            try {
                int length = str.length() * 3;
                int iM12622i = AbstractC9100l.m12622i(length);
                int i11 = iM12622i + length;
                int i12 = this.f31804e;
                if (i11 > i12) {
                    byte[] bArr = new byte[length];
                    int iMo12732b = C9111q0.f31833a.mo12732b(str, bArr, 0, length);
                    mo12624A(iMo12732b);
                    m12651K(bArr, 0, iMo12732b);
                    return;
                }
                if (i11 > i12 - this.f31805f) {
                    m12649I();
                }
                int iM12622i2 = AbstractC9100l.m12622i(str.length());
                int i13 = this.f31805f;
                byte[] bArr2 = this.f31803d;
                try {
                    if (iM12622i2 != iM12622i) {
                        int iM12727b = C9111q0.m12727b(str);
                        m12646G(iM12727b);
                        this.f31805f = C9111q0.f31833a.mo12732b(str, bArr2, this.f31805f, iM12727b);
                        return;
                    }
                    int i14 = i13 + iM12622i2;
                    this.f31805f = i14;
                    int iMo12732b2 = C9111q0.f31833a.mo12732b(str, bArr2, i14, i12 - i14);
                    this.f31805f = i13;
                    m12646G((iMo12732b2 - i13) - iM12622i2);
                    this.f31805f = iMo12732b2;
                } catch (C9111q0.d e10) {
                    this.f31805f = i13;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (C9111q0.d e12) {
                m12627k(str, e12);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: y */
        public final void mo12641y(int i10, int i11) throws IOException {
            mo12624A((i10 << 3) | i11);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9100l
        /* JADX INFO: renamed from: z */
        public final void mo12642z(int i10, int i11) throws IOException {
            m12650J(20);
            m12645F(i10, 0);
            m12646G(i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m12615b(int i10, AbstractC9094i abstractC9094i) {
        return m12616c(abstractC9094i) + m12621h(i10);
    }

    /* JADX INFO: renamed from: c */
    public static int m12616c(AbstractC9094i abstractC9094i) {
        int size = abstractC9094i.size();
        return m12622i(size) + size;
    }

    /* JADX INFO: renamed from: d */
    public static int m12617d(C9056D c9056d) {
        int serializedSize;
        if (c9056d.f31689b != null) {
            serializedSize = c9056d.f31689b.size();
        } else {
            serializedSize = c9056d.f31688a != null ? c9056d.f31688a.getSerializedSize() : 0;
        }
        return m12622i(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: e */
    public static int m12618e(int i10) {
        return m12622i((i10 >> 31) ^ (i10 << 1));
    }

    /* JADX INFO: renamed from: f */
    public static int m12619f(long j10) {
        return m12623j((j10 >> 63) ^ (j10 << 1));
    }

    /* JADX INFO: renamed from: g */
    public static int m12620g(String str) {
        int length;
        try {
            length = C9111q0.m12727b(str);
        } catch (C9111q0.d unused) {
            length = str.getBytes(C9123z.f31854a).length;
        }
        return m12622i(length) + length;
    }

    /* JADX INFO: renamed from: h */
    public static int m12621h(int i10) {
        return m12622i(i10 << 3);
    }

    /* JADX INFO: renamed from: i */
    public static int m12622i(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: j */
    public static int m12623j(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo12624A(int i10) throws IOException;

    /* JADX INFO: renamed from: B */
    public abstract void mo12625B(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: C */
    public abstract void mo12626C(long j10) throws IOException;

    /* JADX INFO: renamed from: k */
    public final void m12627k(String str, C9111q0.d dVar) throws IOException {
        f31800b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C9123z.f31854a);
        try {
            mo12624A(bytes.length);
            mo12492a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo12628l(byte b10) throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract void mo12629m(int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract void mo12630n(int i10, AbstractC9094i abstractC9094i) throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract void mo12631o(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract void mo12632p(int i10) throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract void mo12633q(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo12634r(long j10) throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract void mo12635s(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract void mo12636t(int i10) throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract void mo12637u(int i10, InterfaceC9070S interfaceC9070S, InterfaceC9091g0 interfaceC9091g0) throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract void mo12638v(int i10, InterfaceC9070S interfaceC9070S) throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract void mo12639w(int i10, AbstractC9094i abstractC9094i) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract void mo12640x(int i10, String str) throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract void mo12641y(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract void mo12642z(int i10, int i11) throws IOException;
}
