package com.google.android.gms.internal.measurement;

import H.C1151a;
import J3.C1342i;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4591e3 extends AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f53722c = Logger.getLogger(AbstractC4591e3.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f53723d = C4676q4.f53864e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4605g3 f53724b;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC4591e3 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f53725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f53726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f53727g;

        public a(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException(J3.r.d(bArr.length, i10, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            }
            this.f53725e = bArr;
            this.f53727g = 0;
            this.f53726f = i10;
        }

        public final void A1(int i10) throws IOException {
            if (i10 >= 0) {
                E1(i10);
            } else {
                D1(i10);
            }
        }

        public final void B1(int i10, int i11) throws IOException {
            F1(i10, 0);
            A1(i11);
        }

        public final void C1(int i10, long j10) throws IOException {
            F1(i10, 0);
            D1(j10);
        }

        public final void D1(long j10) throws IOException {
            int i10;
            int i11 = this.f53727g;
            boolean z10 = AbstractC4591e3.f53723d;
            byte[] bArr = this.f53725e;
            if (!z10 || o1() < 10) {
                while ((j10 & (-128)) != 0) {
                    i10 = i11 + 1;
                    try {
                        bArr[i11] = (byte) (((int) j10) | 128);
                        j10 >>>= 7;
                        i11 = i10;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(i10, this.f53726f, 1, e10);
                    }
                }
                i10 = i11 + 1;
                bArr[i11] = (byte) j10;
            } else {
                while ((j10 & (-128)) != 0) {
                    C4676q4.f53862c.c(bArr, C4676q4.f53865f + ((long) i11), (byte) (((int) j10) | 128));
                    j10 >>>= 7;
                    i11++;
                }
                i10 = i11 + 1;
                C4676q4.f53862c.c(bArr, C4676q4.f53865f + ((long) i11), (byte) j10);
            }
            this.f53727g = i10;
        }

        public final void E1(int i10) throws IOException {
            int i11;
            int i12 = this.f53727g;
            while (true) {
                int i13 = i10 & (-128);
                byte[] bArr = this.f53725e;
                if (i13 == 0) {
                    i11 = i12 + 1;
                    bArr[i12] = (byte) i10;
                    this.f53727g = i11;
                    return;
                } else {
                    i11 = i12 + 1;
                    try {
                        bArr[i12] = (byte) (i10 | 128);
                        i10 >>>= 7;
                        i12 = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(i11, this.f53726f, 1, e10);
                    }
                }
                throw new b(i11, this.f53726f, 1, e10);
            }
        }

        public final void F1(int i10, int i11) throws IOException {
            E1((i10 << 3) | i11);
        }

        public final void G1(int i10, int i11) throws IOException {
            F1(i10, 0);
            E1(i11);
        }

        public final int o1() {
            return this.f53726f - this.f53727g;
        }

        public final void q1(byte b10) throws IOException {
            int i10 = this.f53727g;
            try {
                int i11 = i10 + 1;
                try {
                    this.f53725e[i10] = b10;
                    this.f53727g = i11;
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    i10 = i11;
                    throw new b(i10, this.f53726f, 1, e);
                }
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
            }
        }

        public final void r1(int i10) throws IOException {
            int i11 = this.f53727g;
            try {
                byte[] bArr = this.f53725e;
                bArr[i11] = (byte) i10;
                bArr[i11 + 1] = (byte) (i10 >> 8);
                bArr[i11 + 2] = (byte) (i10 >> 16);
                bArr[i11 + 3] = i10 >> 24;
                this.f53727g = i11 + 4;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(i11, this.f53726f, 4, e10);
            }
        }

        public final void t1(int i10, int i11) throws IOException {
            F1(i10, 5);
            r1(i11);
        }

        public final void u1(int i10, long j10) throws IOException {
            F1(i10, 1);
            y1(j10);
        }

        public final void v1(int i10, X2 x10) throws IOException {
            F1(i10, 2);
            E1(x10.r());
            x10.n(this);
        }

        public final void w1(int i10, String str) throws IOException {
            F1(i10, 2);
            int i11 = this.f53727g;
            try {
                int iM1 = AbstractC4591e3.m1(str.length() * 3);
                int iM2 = AbstractC4591e3.m1(str.length());
                byte[] bArr = this.f53725e;
                if (iM2 != iM1) {
                    E1(C4689s4.a(str));
                    this.f53727g = C4689s4.b(str, bArr, this.f53727g, o1());
                    return;
                }
                int i12 = i11 + iM2;
                this.f53727g = i12;
                int iB = C4689s4.b(str, bArr, i12, o1());
                this.f53727g = i11;
                E1((iB - i11) - iM2);
                this.f53727g = iB;
            } catch (C4717w4 e10) {
                this.f53727g = i11;
                AbstractC4591e3.f53722c.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
                byte[] bytes = str.getBytes(C4709v3.f53901a);
                try {
                    E1(bytes.length);
                    z1(bytes, 0, bytes.length);
                } catch (IndexOutOfBoundsException e11) {
                    throw new b(e11);
                }
            } catch (IndexOutOfBoundsException e12) {
                throw new b(e12);
            }
        }

        public final void x1(int i10, boolean z10) throws IOException {
            F1(i10, 0);
            q1(z10 ? (byte) 1 : (byte) 0);
        }

        public final void y1(long j10) throws IOException {
            int i10 = this.f53727g;
            try {
                byte[] bArr = this.f53725e;
                bArr[i10] = (byte) j10;
                bArr[i10 + 1] = (byte) (j10 >> 8);
                bArr[i10 + 2] = (byte) (j10 >> 16);
                bArr[i10 + 3] = (byte) (j10 >> 24);
                bArr[i10 + 4] = (byte) (j10 >> 32);
                bArr[i10 + 5] = (byte) (j10 >> 40);
                bArr[i10 + 6] = (byte) (j10 >> 48);
                bArr[i10 + 7] = (byte) (j10 >> 56);
                this.f53727g = i10 + 8;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(i10, this.f53726f, 8, e10);
            }
        }

        public final void z1(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f53725e, this.f53727g, i11);
                this.f53727g += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(this.f53727g, this.f53726f, i11, e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends IOException {
        public b(IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(int i10, int i11, int i12, IndexOutOfBoundsException indexOutOfBoundsException) {
            Locale locale = Locale.US;
            StringBuilder sbG = C1151a.g(i10, "Pos: ", ", limit: ");
            sbG.append(i11);
            sbG.append(", len: ");
            sbG.append(i12);
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbG.toString()), indexOutOfBoundsException);
        }
    }

    public AbstractC4591e3() {
        super(12);
    }

    @Deprecated
    public static int h1(int i10, T3 t9, InterfaceC4599f4 interfaceC4599f4) {
        return ((Q2) t9).d(interfaceC4599f4) + (m1(i10 << 3) << 1);
    }

    public static int i1(String str) {
        int length;
        try {
            length = C4689s4.a(str);
        } catch (C4717w4 unused) {
            length = str.getBytes(C4709v3.f53901a).length;
        }
        return m1(length) + length;
    }

    public static int j1(int i10, X2 x10) {
        int iM1 = m1(i10 << 3);
        int iR = x10.r();
        return C1342i.a(iR, iR, iM1);
    }

    public static int k1(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int l1(int i10) {
        return m1(i10 << 3);
    }

    public static int m1(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int n1(int i10, int i11) {
        return m1(i11) + m1(i10 << 3);
    }
}
