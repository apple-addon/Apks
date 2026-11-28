package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y0 f54048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f54049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54051d;

    public W0(byte[] bArr, int i10) {
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(J3.r.d(length, i10, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f54049b = bArr;
        this.f54051d = 0;
        this.f54050c = i10;
    }

    public static int v(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int w(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public final void a() {
        if (b() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (b() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public final int b() {
        return this.f54050c - this.f54051d;
    }

    public final void c(byte b10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f54051d;
        try {
            int i11 = i10 + 1;
            try {
                this.f54049b[i10] = b10;
                this.f54051d = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new X0(i10, this.f54050c, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    public final void d(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, i10, this.f54049b, this.f54051d, i11);
            this.f54051d += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new X0(this.f54051d, this.f54050c, i11, e10);
        }
    }

    public final void e(int i10, boolean z10) throws IOException {
        s(i10 << 3);
        c(z10 ? (byte) 1 : (byte) 0);
    }

    public final void f(int i10, U0 u9) throws IOException {
        s((i10 << 3) | 2);
        g(u9);
    }

    public final void g(U0 u9) throws IOException {
        s(u9.f());
        u9.q(this);
    }

    public final void h(int i10, int i11) throws IOException {
        s((i10 << 3) | 5);
        i(i11);
    }

    public final void i(int i10) throws IOException {
        int i11 = this.f54051d;
        try {
            byte[] bArr = this.f54049b;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f54051d = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new X0(i11, this.f54050c, 4, e10);
        }
    }

    public final void j(int i10, long j10) throws IOException {
        s((i10 << 3) | 1);
        k(j10);
    }

    public final void k(long j10) throws IOException {
        int i10 = this.f54051d;
        try {
            byte[] bArr = this.f54049b;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f54051d = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new X0(i10, this.f54050c, 8, e10);
        }
    }

    public final void l(int i10, int i11) throws IOException {
        s(i10 << 3);
        m(i11);
    }

    public final void m(int i10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i10 >= 0) {
            s(i10);
            return;
        }
        int i11 = this.f54051d;
        try {
            byte[] bArr = this.f54049b;
            long j10 = i10;
            int i12 = i11 + 1;
            try {
                bArr[i11] = (byte) (((int) j10) | 128);
                int i13 = i11 + 2;
                try {
                    bArr[i12] = (byte) (((int) (j10 >>> 7)) | 128);
                    int i14 = i11 + 3;
                    bArr[i13] = (byte) (((int) (j10 >>> 14)) | 128);
                    i13 = i11 + 4;
                    bArr[i14] = (byte) (((int) (j10 >>> 21)) | 128);
                    int i15 = i11 + 5;
                    bArr[i13] = (byte) (((int) (j10 >>> 28)) | 128);
                    int i16 = i11 + 6;
                    try {
                        bArr[i15] = -1;
                        int i17 = i11 + 7;
                        bArr[i16] = -1;
                        i16 = i11 + 8;
                        bArr[i17] = -1;
                        i12 = i11 + 9;
                        bArr[i16] = -1;
                        i11 += 10;
                        bArr[i12] = 1;
                        this.f54051d = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i16;
                        throw new X0(i11, this.f54050c, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i11 = i13;
                }
            } catch (IndexOutOfBoundsException e12) {
                i11 = i12;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    public final void n(L1 l10) throws IOException {
        s(l10.p());
        l10.a(this);
    }

    public final void o(int i10, String str) throws IOException {
        s((i10 << 3) | 2);
        p(str);
    }

    public final void p(String str) throws IOException {
        int i10 = this.f54051d;
        try {
            int iV = v(str.length() * 3);
            int iV2 = v(str.length());
            byte[] bArr = this.f54049b;
            if (iV2 != iV) {
                int i11 = C4799o2.f54154a;
                s(C4787l2.a(str));
                int i12 = this.f54051d;
                this.f54051d = C4799o2.a(str, bArr, i12, bArr.length - i12);
                return;
            }
            int i13 = i10 + iV2;
            this.f54051d = i13;
            int iA = C4799o2.a(str, bArr, i13, bArr.length - i13);
            this.f54051d = i10;
            s((iA - i10) - iV2);
            this.f54051d = iA;
        } catch (IndexOutOfBoundsException e10) {
            throw new X0("CodedOutputStream was writing to a flat byte array and ran out of space.", e10);
        }
    }

    public final void q(int i10, int i11) throws IOException {
        s((i10 << 3) | i11);
    }

    public final void r(int i10, int i11) throws IOException {
        s(i10 << 3);
        s(i11);
    }

    public final void s(int i10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f54051d;
        int i12 = i10 & (-128);
        byte[] bArr = this.f54049b;
        try {
            if (i12 == 0) {
                int i13 = i11 + 1;
                bArr[i11] = (byte) i10;
                this.f54051d = i13;
                return;
            }
            int i14 = i11 + 1;
            bArr[i11] = (byte) (i10 | 128);
            int i15 = i10 >>> 7;
            try {
                if ((i15 & (-128)) == 0) {
                    int i16 = i11 + 2;
                    bArr[i14] = (byte) i15;
                    this.f54051d = i16;
                    return;
                }
                int i17 = i11 + 2;
                try {
                    bArr[i14] = (byte) (i15 | 128);
                    int i18 = i10 >>> 14;
                    if ((i18 & (-128)) == 0) {
                        int i19 = i11 + 3;
                        bArr[i17] = (byte) i18;
                        this.f54051d = i19;
                        return;
                    }
                    int i20 = i11 + 3;
                    try {
                        bArr[i17] = (byte) (i18 | 128);
                        int i21 = i10 >>> 21;
                        if ((i21 & (-128)) == 0) {
                            int i22 = i11 + 4;
                            bArr[i20] = (byte) i21;
                            this.f54051d = i22;
                            return;
                        } else {
                            i17 = i11 + 4;
                            bArr[i20] = (byte) (i21 | 128);
                            int i23 = i11 + 5;
                            bArr[i17] = (byte) (i10 >>> 28);
                            this.f54051d = i23;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i20;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i12 = i17;
                }
                throw new X0(i12, this.f54050c, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e12) {
                i12 = i10;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    public final void t(int i10, long j10) throws IOException {
        s(i10 << 3);
        u(j10);
    }

    public final void u(long j10) throws IOException {
        long j11 = j10 & (-128);
        int i10 = this.f54051d;
        byte[] bArr = this.f54049b;
        try {
            if (j11 == 0) {
                bArr[i10] = (byte) j10;
                this.f54051d = i10 + 1;
                return;
            }
            bArr[i10] = (byte) (((int) j10) | 128);
            int i11 = i10 + 1;
            long j12 = j10 >>> 7;
            long j13 = j12 & (-128);
            int i12 = (int) j12;
            if (j13 == 0) {
                bArr[i11] = (byte) i12;
                this.f54051d = i10 + 2;
                return;
            }
            bArr[i11] = (byte) (i12 | 128);
            int i13 = i10 + 2;
            long j14 = j10 >>> 14;
            long j15 = j14 & (-128);
            int i14 = (int) j14;
            if (j15 == 0) {
                bArr[i13] = (byte) i14;
                this.f54051d = i10 + 3;
                return;
            }
            bArr[i13] = (byte) (i14 | 128);
            int i15 = i10 + 3;
            long j16 = j10 >>> 21;
            long j17 = j16 & (-128);
            int i16 = (int) j16;
            if (j17 == 0) {
                bArr[i15] = (byte) i16;
                this.f54051d = i10 + 4;
                return;
            }
            bArr[i15] = (byte) (i16 | 128);
            int i17 = i10 + 4;
            long j18 = j10 >>> 28;
            long j19 = j18 & (-128);
            int i18 = (int) j18;
            if (j19 == 0) {
                bArr[i17] = (byte) i18;
                this.f54051d = i10 + 5;
                return;
            }
            bArr[i17] = (byte) (i18 | 128);
            int i19 = i10 + 5;
            long j20 = j10 >>> 35;
            long j21 = j20 & (-128);
            int i20 = (int) j20;
            if (j21 == 0) {
                bArr[i19] = (byte) i20;
                this.f54051d = i10 + 6;
                return;
            }
            bArr[i19] = (byte) (i20 | 128);
            int i21 = i10 + 6;
            long j22 = j10 >>> 42;
            long j23 = j22 & (-128);
            int i22 = (int) j22;
            if (j23 == 0) {
                bArr[i21] = (byte) i22;
                this.f54051d = i10 + 7;
                return;
            }
            bArr[i21] = (byte) (i22 | 128);
            int i23 = i10 + 7;
            long j24 = j10 >>> 49;
            long j25 = j24 & (-128);
            int i24 = (int) j24;
            if (j25 == 0) {
                bArr[i23] = (byte) i24;
                this.f54051d = i10 + 8;
                return;
            }
            bArr[i23] = (byte) (i24 | 128);
            int i25 = i10 + 8;
            long j26 = j10 >>> 56;
            int i26 = (int) j26;
            if (((-128) & j26) == 0) {
                bArr[i25] = (byte) i26;
                this.f54051d = i10 + 9;
            } else {
                bArr[i25] = (byte) (i26 | 128);
                bArr[i10 + 9] = (byte) (j10 >>> 63);
                this.f54051d = i10 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new X0(i10, this.f54050c, 1, e10);
        }
    }
}
