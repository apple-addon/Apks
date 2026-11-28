package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4860k extends AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f55484c = Logger.getLogger(AbstractC4860k.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f55485d = p0.f55513f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4861l f55486b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC4860k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f55487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55489g;

        public a(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f55487e = bArr;
            this.f55489g = 0;
            this.f55488f = i10;
        }

        public final void A1(int i10) throws IOException {
            try {
                byte[] bArr = this.f55487e;
                int i11 = this.f55489g;
                int i12 = i11 + 1;
                this.f55489g = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f55489g = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f55489g = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f55489g = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55489g), Integer.valueOf(this.f55488f), 1), e10);
            }
        }

        public final void B1(int i10, long j10) throws IOException {
            H1(i10, 1);
            C1(j10);
        }

        public final void C1(long j10) throws IOException {
            try {
                byte[] bArr = this.f55487e;
                int i10 = this.f55489g;
                int i11 = i10 + 1;
                this.f55489g = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f55489g = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f55489g = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f55489g = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f55489g = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f55489g = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f55489g = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f55489g = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55489g), Integer.valueOf(this.f55488f), 1), e10);
            }
        }

        public final void D1(int i10, int i11) throws IOException {
            H1(i10, 0);
            E1(i11);
        }

        public final void E1(int i10) throws IOException {
            if (i10 >= 0) {
                J1(i10);
            } else {
                L1(i10);
            }
        }

        public final void F1(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f55487e, this.f55489g, i11);
                this.f55489g += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55489g), Integer.valueOf(this.f55488f), Integer.valueOf(i11)), e10);
            }
        }

        public final void G1(int i10, String str) throws IOException {
            H1(i10, 2);
            int i11 = this.f55489g;
            try {
                int iT1 = AbstractC4860k.t1(str.length() * 3);
                int iT2 = AbstractC4860k.t1(str.length());
                byte[] bArr = this.f55487e;
                if (iT2 != iT1) {
                    J1(q0.b(str));
                    this.f55489g = q0.f55518a.b(str, bArr, this.f55489g, v1());
                    return;
                }
                int i12 = i11 + iT2;
                this.f55489g = i12;
                int iB = q0.f55518a.b(str, bArr, i12, v1());
                this.f55489g = i11;
                J1((iB - i11) - iT2);
                this.f55489g = iB;
            } catch (q0.d e10) {
                this.f55489g = i11;
                AbstractC4860k.f55484c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
                byte[] bytes = str.getBytes(C4873y.f55538a);
                try {
                    J1(bytes.length);
                    F1(bytes, 0, bytes.length);
                } catch (b e11) {
                    throw e11;
                } catch (IndexOutOfBoundsException e12) {
                    throw new b(e12);
                }
            } catch (IndexOutOfBoundsException e13) {
                throw new b(e13);
            }
        }

        public final void H1(int i10, int i11) throws IOException {
            J1((i10 << 3) | i11);
        }

        public final void I1(int i10, int i11) throws IOException {
            H1(i10, 0);
            J1(i11);
        }

        public final void J1(int i10) throws IOException {
            boolean z10 = AbstractC4860k.f55485d;
            byte[] bArr = this.f55487e;
            if (!z10 || C4853d.a() || v1() < 5) {
                while ((i10 & (-128)) != 0) {
                    try {
                        int i11 = this.f55489g;
                        this.f55489g = i11 + 1;
                        bArr[i11] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55489g), Integer.valueOf(this.f55488f), 1), e10);
                    }
                }
                int i12 = this.f55489g;
                this.f55489g = i12 + 1;
                bArr[i12] = (byte) i10;
                return;
            }
            if ((i10 & (-128)) == 0) {
                int i13 = this.f55489g;
                this.f55489g = i13 + 1;
                p0.j(bArr, i13, (byte) i10);
                return;
            }
            int i14 = this.f55489g;
            this.f55489g = i14 + 1;
            p0.j(bArr, i14, (byte) (i10 | 128));
            int i15 = i10 >>> 7;
            if ((i15 & (-128)) == 0) {
                int i16 = this.f55489g;
                this.f55489g = i16 + 1;
                p0.j(bArr, i16, (byte) i15);
                return;
            }
            int i17 = this.f55489g;
            this.f55489g = i17 + 1;
            p0.j(bArr, i17, (byte) (i15 | 128));
            int i18 = i10 >>> 14;
            if ((i18 & (-128)) == 0) {
                int i19 = this.f55489g;
                this.f55489g = i19 + 1;
                p0.j(bArr, i19, (byte) i18);
                return;
            }
            int i20 = this.f55489g;
            this.f55489g = i20 + 1;
            p0.j(bArr, i20, (byte) (i18 | 128));
            int i21 = i10 >>> 21;
            if ((i21 & (-128)) == 0) {
                int i22 = this.f55489g;
                this.f55489g = i22 + 1;
                p0.j(bArr, i22, (byte) i21);
            } else {
                int i23 = this.f55489g;
                this.f55489g = i23 + 1;
                p0.j(bArr, i23, (byte) (i21 | 128));
                int i24 = this.f55489g;
                this.f55489g = i24 + 1;
                p0.j(bArr, i24, (byte) (i10 >>> 28));
            }
        }

        public final void K1(int i10, long j10) throws IOException {
            H1(i10, 0);
            L1(j10);
        }

        public final void L1(long j10) throws IOException {
            boolean z10 = AbstractC4860k.f55485d;
            byte[] bArr = this.f55487e;
            if (z10 && v1() >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f55489g;
                    this.f55489g = i10 + 1;
                    p0.j(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f55489g;
                this.f55489g = i11 + 1;
                p0.j(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = this.f55489g;
                    this.f55489g = i12 + 1;
                    bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55489g), Integer.valueOf(this.f55488f), 1), e10);
                }
            }
            int i13 = this.f55489g;
            this.f55489g = i13 + 1;
            bArr[i13] = (byte) j10;
        }

        public final int v1() {
            return this.f55488f - this.f55489g;
        }

        public final void w1(byte b10) throws IOException {
            try {
                byte[] bArr = this.f55487e;
                int i10 = this.f55489g;
                this.f55489g = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55489g), Integer.valueOf(this.f55488f), 1), e10);
            }
        }

        public final void x1(int i10, boolean z10) throws IOException {
            H1(i10, 0);
            w1(z10 ? (byte) 1 : (byte) 0);
        }

        public final void y1(int i10, AbstractC4857h abstractC4857h) throws IOException {
            H1(i10, 2);
            J1(abstractC4857h.size());
            abstractC4857h.B(this);
        }

        public final void z1(int i10, int i11) throws IOException {
            H1(i10, 5);
            A1(i11);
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

    public AbstractC4860k() {
        super(13);
    }

    public static int h1(int i10, AbstractC4857h abstractC4857h) {
        return i1(abstractC4857h) + q1(i10);
    }

    public static int i1(AbstractC4857h abstractC4857h) {
        int size = abstractC4857h.size();
        return t1(size) + size;
    }

    public static int j1(int i10) {
        return q1(i10) + 4;
    }

    public static int k1(int i10) {
        return q1(i10) + 8;
    }

    @Deprecated
    public static int l1(int i10, P p8, f0 f0Var) {
        int iQ1 = q1(i10) * 2;
        AbstractC4850a abstractC4850a = (AbstractC4850a) p8;
        int iD = abstractC4850a.d();
        if (iD == -1) {
            iD = f0Var.i(abstractC4850a);
            abstractC4850a.g(iD);
        }
        return iD + iQ1;
    }

    public static int m1(int i10) {
        if (i10 >= 0) {
            return t1(i10);
        }
        return 10;
    }

    public static int n1(C c10) {
        int serializedSize;
        if (c10.f55379b != null) {
            serializedSize = c10.f55379b.size();
        } else {
            serializedSize = c10.f55378a != null ? c10.f55378a.getSerializedSize() : 0;
        }
        return t1(serializedSize) + serializedSize;
    }

    public static int o1(String str) {
        int length;
        try {
            length = q0.b(str);
        } catch (q0.d unused) {
            length = str.getBytes(C4873y.f55538a).length;
        }
        return t1(length) + length;
    }

    public static int q1(int i10) {
        return t1(i10 << 3);
    }

    public static int r1(int i10, int i11) {
        return t1(i11) + q1(i10);
    }

    public static int t1(int i10) {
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

    public static int u1(long j10) {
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
