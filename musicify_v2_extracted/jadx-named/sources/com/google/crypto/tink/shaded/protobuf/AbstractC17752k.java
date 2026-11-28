package com.google.crypto.tink.shaded.protobuf;

import de.AbstractC18125f;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17752k extends AbstractC18125f {

    /* JADX INFO: renamed from: c */
    public static final Logger f56958c = Logger.getLogger(AbstractC17752k.class.getName());

    /* JADX INFO: renamed from: d */
    public static final boolean f56959d = C17763p0.f56987f;

    /* JADX INFO: renamed from: b */
    public C17754l f56960b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC17752k {

        /* JADX INFO: renamed from: e */
        public final byte[] f56961e;

        /* JADX INFO: renamed from: f */
        public final int f56962f;

        /* JADX INFO: renamed from: g */
        public int f56963g;

        public a(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f56961e = bArr;
            this.f56963g = 0;
            this.f56962f = i10;
        }

        /* JADX INFO: renamed from: A1 */
        public final void m22869A1(int i10) throws IOException {
            try {
                byte[] bArr = this.f56961e;
                int i11 = this.f56963g;
                int i12 = i11 + 1;
                this.f56963g = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f56963g = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f56963g = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f56963g = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f56963g), Integer.valueOf(this.f56962f), 1), e10);
            }
        }

        /* JADX INFO: renamed from: B1 */
        public final void m22870B1(int i10, long j10) throws IOException {
            m22876H1(i10, 1);
            m22871C1(j10);
        }

        /* JADX INFO: renamed from: C1 */
        public final void m22871C1(long j10) throws IOException {
            try {
                byte[] bArr = this.f56961e;
                int i10 = this.f56963g;
                int i11 = i10 + 1;
                this.f56963g = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f56963g = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f56963g = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f56963g = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f56963g = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f56963g = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f56963g = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f56963g = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f56963g), Integer.valueOf(this.f56962f), 1), e10);
            }
        }

        /* JADX INFO: renamed from: D1 */
        public final void m22872D1(int i10, int i11) throws IOException {
            m22876H1(i10, 0);
            m22873E1(i11);
        }

        /* JADX INFO: renamed from: E1 */
        public final void m22873E1(int i10) throws IOException {
            if (i10 >= 0) {
                m22878J1(i10);
            } else {
                m22880L1(i10);
            }
        }

        /* JADX INFO: renamed from: F1 */
        public final void m22874F1(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f56961e, this.f56963g, i11);
                this.f56963g += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f56963g), Integer.valueOf(this.f56962f), Integer.valueOf(i11)), e10);
            }
        }

        /* JADX INFO: renamed from: G1 */
        public final void m22875G1(int i10, String str) throws IOException {
            m22876H1(i10, 2);
            int i11 = this.f56963g;
            try {
                int iM22867t1 = AbstractC17752k.m22867t1(str.length() * 3);
                int iM22867t2 = AbstractC17752k.m22867t1(str.length());
                byte[] bArr = this.f56961e;
                if (iM22867t2 != iM22867t1) {
                    m22878J1(C17765q0.m22972b(str));
                    this.f56963g = C17765q0.f56992a.mo22980b(str, bArr, this.f56963g, m22881v1());
                    return;
                }
                int i12 = i11 + iM22867t2;
                this.f56963g = i12;
                int iMo22980b = C17765q0.f56992a.mo22980b(str, bArr, i12, m22881v1());
                this.f56963g = i11;
                m22878J1((iMo22980b - i11) - iM22867t2);
                this.f56963g = iMo22980b;
            } catch (C17765q0.d e10) {
                this.f56963g = i11;
                AbstractC17752k.f56958c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
                byte[] bytes = str.getBytes(C17776y.f57012a);
                try {
                    m22878J1(bytes.length);
                    m22874F1(bytes, 0, bytes.length);
                } catch (b e11) {
                    throw e11;
                } catch (IndexOutOfBoundsException e12) {
                    throw new b(e12);
                }
            } catch (IndexOutOfBoundsException e13) {
                throw new b(e13);
            }
        }

        /* JADX INFO: renamed from: H1 */
        public final void m22876H1(int i10, int i11) throws IOException {
            m22878J1((i10 << 3) | i11);
        }

        /* JADX INFO: renamed from: I1 */
        public final void m22877I1(int i10, int i11) throws IOException {
            m22876H1(i10, 0);
            m22878J1(i11);
        }

        /* JADX INFO: renamed from: J1 */
        public final void m22878J1(int i10) throws IOException {
            boolean z10 = AbstractC17752k.f56959d;
            byte[] bArr = this.f56961e;
            if (!z10 || C17738d.m22692a() || m22881v1() < 5) {
                while ((i10 & (-128)) != 0) {
                    try {
                        int i11 = this.f56963g;
                        this.f56963g = i11 + 1;
                        bArr[i11] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f56963g), Integer.valueOf(this.f56962f), 1), e10);
                    }
                }
                int i12 = this.f56963g;
                this.f56963g = i12 + 1;
                bArr[i12] = (byte) i10;
                return;
            }
            if ((i10 & (-128)) == 0) {
                int i13 = this.f56963g;
                this.f56963g = i13 + 1;
                C17763p0.m22947j(bArr, i13, (byte) i10);
                return;
            }
            int i14 = this.f56963g;
            this.f56963g = i14 + 1;
            C17763p0.m22947j(bArr, i14, (byte) (i10 | 128));
            int i15 = i10 >>> 7;
            if ((i15 & (-128)) == 0) {
                int i16 = this.f56963g;
                this.f56963g = i16 + 1;
                C17763p0.m22947j(bArr, i16, (byte) i15);
                return;
            }
            int i17 = this.f56963g;
            this.f56963g = i17 + 1;
            C17763p0.m22947j(bArr, i17, (byte) (i15 | 128));
            int i18 = i10 >>> 14;
            if ((i18 & (-128)) == 0) {
                int i19 = this.f56963g;
                this.f56963g = i19 + 1;
                C17763p0.m22947j(bArr, i19, (byte) i18);
                return;
            }
            int i20 = this.f56963g;
            this.f56963g = i20 + 1;
            C17763p0.m22947j(bArr, i20, (byte) (i18 | 128));
            int i21 = i10 >>> 21;
            if ((i21 & (-128)) == 0) {
                int i22 = this.f56963g;
                this.f56963g = i22 + 1;
                C17763p0.m22947j(bArr, i22, (byte) i21);
            } else {
                int i23 = this.f56963g;
                this.f56963g = i23 + 1;
                C17763p0.m22947j(bArr, i23, (byte) (i21 | 128));
                int i24 = this.f56963g;
                this.f56963g = i24 + 1;
                C17763p0.m22947j(bArr, i24, (byte) (i10 >>> 28));
            }
        }

        /* JADX INFO: renamed from: K1 */
        public final void m22879K1(int i10, long j10) throws IOException {
            m22876H1(i10, 0);
            m22880L1(j10);
        }

        /* JADX INFO: renamed from: L1 */
        public final void m22880L1(long j10) throws IOException {
            boolean z10 = AbstractC17752k.f56959d;
            byte[] bArr = this.f56961e;
            if (z10 && m22881v1() >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f56963g;
                    this.f56963g = i10 + 1;
                    C17763p0.m22947j(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f56963g;
                this.f56963g = i11 + 1;
                C17763p0.m22947j(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = this.f56963g;
                    this.f56963g = i12 + 1;
                    bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f56963g), Integer.valueOf(this.f56962f), 1), e10);
                }
            }
            int i13 = this.f56963g;
            this.f56963g = i13 + 1;
            bArr[i13] = (byte) j10;
        }

        /* JADX INFO: renamed from: v1 */
        public final int m22881v1() {
            return this.f56962f - this.f56963g;
        }

        /* JADX INFO: renamed from: w1 */
        public final void m22882w1(byte b10) throws IOException {
            try {
                byte[] bArr = this.f56961e;
                int i10 = this.f56963g;
                this.f56963g = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f56963g), Integer.valueOf(this.f56962f), 1), e10);
            }
        }

        /* JADX INFO: renamed from: x1 */
        public final void m22883x1(int i10, boolean z10) throws IOException {
            m22876H1(i10, 0);
            m22882w1(z10 ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: y1 */
        public final void m22884y1(int i10, AbstractC17746h abstractC17746h) throws IOException {
            m22876H1(i10, 2);
            m22878J1(abstractC17746h.size());
            abstractC17746h.mo22796B(this);
        }

        /* JADX INFO: renamed from: z1 */
        public final void m22885z1(int i10, int i11) throws IOException {
            m22876H1(i10, 5);
            m22869A1(i11);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public b(IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
        }

        public b(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
        }
    }

    public AbstractC17752k() {
        super(13);
    }

    /* JADX INFO: renamed from: h1 */
    public static int m22857h1(int i10, AbstractC17746h abstractC17746h) {
        return m22858i1(abstractC17746h) + m22865q1(i10);
    }

    /* JADX INFO: renamed from: i1 */
    public static int m22858i1(AbstractC17746h abstractC17746h) {
        int size = abstractC17746h.size();
        return m22867t1(size) + size;
    }

    /* JADX INFO: renamed from: j1 */
    public static int m22859j1(int i10) {
        return m22865q1(i10) + 4;
    }

    /* JADX INFO: renamed from: k1 */
    public static int m22860k1(int i10) {
        return m22865q1(i10) + 8;
    }

    @Deprecated
    /* JADX INFO: renamed from: l1 */
    public static int m22861l1(int i10, InterfaceC17722P interfaceC17722P, InterfaceC17743f0 interfaceC17743f0) {
        int iM22865q1 = m22865q1(i10) * 2;
        AbstractC17732a abstractC17732a = (AbstractC17732a) interfaceC17722P;
        int iMo22684d = abstractC17732a.mo22684d();
        if (iMo22684d == -1) {
            iMo22684d = interfaceC17743f0.mo22667i(abstractC17732a);
            abstractC17732a.mo22686g(iMo22684d);
        }
        return iMo22684d + iM22865q1;
    }

    /* JADX INFO: renamed from: m1 */
    public static int m22862m1(int i10) {
        if (i10 >= 0) {
            return m22867t1(i10);
        }
        return 10;
    }

    /* JADX INFO: renamed from: n1 */
    public static int m22863n1(C17709C c17709c) {
        int serializedSize;
        if (c17709c.f56852b != null) {
            serializedSize = c17709c.f56852b.size();
        } else {
            serializedSize = c17709c.f56851a != null ? c17709c.f56851a.getSerializedSize() : 0;
        }
        return m22867t1(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: o1 */
    public static int m22864o1(String str) {
        int length;
        try {
            length = C17765q0.m22972b(str);
        } catch (C17765q0.d unused) {
            length = str.getBytes(C17776y.f57012a).length;
        }
        return m22867t1(length) + length;
    }

    /* JADX INFO: renamed from: q1 */
    public static int m22865q1(int i10) {
        return m22867t1(i10 << 3);
    }

    /* JADX INFO: renamed from: r1 */
    public static int m22866r1(int i10, int i11) {
        return m22867t1(i11) + m22865q1(i10);
    }

    /* JADX INFO: renamed from: t1 */
    public static int m22867t1(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: u1 */
    public static int m22868u1(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }
}
