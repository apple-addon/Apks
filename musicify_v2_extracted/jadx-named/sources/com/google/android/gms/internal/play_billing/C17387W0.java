package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17387W0 {

    /* JADX INFO: renamed from: a */
    public C17395Y0 f55493a;

    /* JADX INFO: renamed from: b */
    public final byte[] f55494b;

    /* JADX INFO: renamed from: c */
    public final int f55495c;

    /* JADX INFO: renamed from: d */
    public int f55496d;

    public C17387W0(byte[] bArr, int i10) {
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(C2521r.m4025d(length, i10, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f55494b = bArr;
        this.f55496d = 0;
        this.f55495c = i10;
    }

    /* JADX INFO: renamed from: v */
    public static int m21965v(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: w */
    public static int m21966w(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: a */
    public final void m21967a() {
        if (m21968b() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (m21968b() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m21968b() {
        return this.f55495c - this.f55496d;
    }

    /* JADX INFO: renamed from: c */
    public final void m21969c(byte b10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f55496d;
        try {
            int i11 = i10 + 1;
            try {
                this.f55494b[i10] = b10;
                this.f55496d = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new C17391X0(i10, this.f55495c, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m21970d(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, i10, this.f55494b, this.f55496d, i11);
            this.f55496d += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C17391X0(this.f55496d, this.f55495c, i11, e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m21971e(int i10, boolean z10) throws IOException {
        m21985s(i10 << 3);
        m21969c(z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: f */
    public final void m21972f(int i10, AbstractC17379U0 abstractC17379U0) throws IOException {
        m21985s((i10 << 3) | 2);
        m21973g(abstractC17379U0);
    }

    /* JADX INFO: renamed from: g */
    public final void m21973g(AbstractC17379U0 abstractC17379U0) throws IOException {
        m21985s(abstractC17379U0.mo21926f());
        abstractC17379U0.mo21929q(this);
    }

    /* JADX INFO: renamed from: h */
    public final void m21974h(int i10, int i11) throws IOException {
        m21985s((i10 << 3) | 5);
        m21975i(i11);
    }

    /* JADX INFO: renamed from: i */
    public final void m21975i(int i10) throws IOException {
        int i11 = this.f55496d;
        try {
            byte[] bArr = this.f55494b;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f55496d = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C17391X0(i11, this.f55495c, 4, e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m21976j(int i10, long j10) throws IOException {
        m21985s((i10 << 3) | 1);
        m21977k(j10);
    }

    /* JADX INFO: renamed from: k */
    public final void m21977k(long j10) throws IOException {
        int i10 = this.f55496d;
        try {
            byte[] bArr = this.f55494b;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f55496d = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C17391X0(i10, this.f55495c, 8, e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m21978l(int i10, int i11) throws IOException {
        m21985s(i10 << 3);
        m21979m(i11);
    }

    /* JADX INFO: renamed from: m */
    public final void m21979m(int i10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i10 >= 0) {
            m21985s(i10);
            return;
        }
        int i11 = this.f55496d;
        try {
            byte[] bArr = this.f55494b;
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
                        this.f55496d = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i16;
                        throw new C17391X0(i11, this.f55495c, 10, indexOutOfBoundsException);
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

    /* JADX INFO: renamed from: n */
    public final void m21980n(InterfaceC17345L1 interfaceC17345L1) throws IOException {
        m21985s(interfaceC17345L1.mo21849p());
        interfaceC17345L1.mo21847a(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m21981o(int i10, String str) throws IOException {
        m21985s((i10 << 3) | 2);
        m21982p(str);
    }

    /* JADX INFO: renamed from: p */
    public final void m21982p(String str) throws IOException {
        int i10 = this.f55496d;
        try {
            int iM21965v = m21965v(str.length() * 3);
            int iM21965v2 = m21965v(str.length());
            byte[] bArr = this.f55494b;
            if (iM21965v2 != iM21965v) {
                int i11 = C17475o2.f55599a;
                m21985s(C17460l2.m22114a(str));
                int i12 = this.f55496d;
                this.f55496d = C17475o2.m22125a(str, bArr, i12, bArr.length - i12);
                return;
            }
            int i13 = i10 + iM21965v2;
            this.f55496d = i13;
            int iM22125a = C17475o2.m22125a(str, bArr, i13, bArr.length - i13);
            this.f55496d = i10;
            m21985s((iM22125a - i10) - iM21965v2);
            this.f55496d = iM22125a;
        } catch (IndexOutOfBoundsException e10) {
            throw new C17391X0("CodedOutputStream was writing to a flat byte array and ran out of space.", e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m21983q(int i10, int i11) throws IOException {
        m21985s((i10 << 3) | i11);
    }

    /* JADX INFO: renamed from: r */
    public final void m21984r(int i10, int i11) throws IOException {
        m21985s(i10 << 3);
        m21985s(i11);
    }

    /* JADX INFO: renamed from: s */
    public final void m21985s(int i10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f55496d;
        int i12 = i10 & (-128);
        byte[] bArr = this.f55494b;
        try {
            if (i12 == 0) {
                int i13 = i11 + 1;
                bArr[i11] = (byte) i10;
                this.f55496d = i13;
                return;
            }
            int i14 = i11 + 1;
            bArr[i11] = (byte) (i10 | 128);
            int i15 = i10 >>> 7;
            try {
                if ((i15 & (-128)) == 0) {
                    int i16 = i11 + 2;
                    bArr[i14] = (byte) i15;
                    this.f55496d = i16;
                    return;
                }
                int i17 = i11 + 2;
                try {
                    bArr[i14] = (byte) (i15 | 128);
                    int i18 = i10 >>> 14;
                    if ((i18 & (-128)) == 0) {
                        int i19 = i11 + 3;
                        bArr[i17] = (byte) i18;
                        this.f55496d = i19;
                        return;
                    }
                    int i20 = i11 + 3;
                    try {
                        bArr[i17] = (byte) (i18 | 128);
                        int i21 = i10 >>> 21;
                        if ((i21 & (-128)) == 0) {
                            int i22 = i11 + 4;
                            bArr[i20] = (byte) i21;
                            this.f55496d = i22;
                            return;
                        } else {
                            i17 = i11 + 4;
                            bArr[i20] = (byte) (i21 | 128);
                            int i23 = i11 + 5;
                            bArr[i17] = (byte) (i10 >>> 28);
                            this.f55496d = i23;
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
                throw new C17391X0(i12, this.f55495c, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e12) {
                i12 = i10;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m21986t(int i10, long j10) throws IOException {
        m21985s(i10 << 3);
        m21987u(j10);
    }

    /* JADX INFO: renamed from: u */
    public final void m21987u(long j10) throws IOException {
        long j11 = j10 & (-128);
        int i10 = this.f55496d;
        byte[] bArr = this.f55494b;
        try {
            if (j11 == 0) {
                bArr[i10] = (byte) j10;
                this.f55496d = i10 + 1;
                return;
            }
            bArr[i10] = (byte) (((int) j10) | 128);
            int i11 = i10 + 1;
            long j12 = j10 >>> 7;
            long j13 = j12 & (-128);
            int i12 = (int) j12;
            if (j13 == 0) {
                bArr[i11] = (byte) i12;
                this.f55496d = i10 + 2;
                return;
            }
            bArr[i11] = (byte) (i12 | 128);
            int i13 = i10 + 2;
            long j14 = j10 >>> 14;
            long j15 = j14 & (-128);
            int i14 = (int) j14;
            if (j15 == 0) {
                bArr[i13] = (byte) i14;
                this.f55496d = i10 + 3;
                return;
            }
            bArr[i13] = (byte) (i14 | 128);
            int i15 = i10 + 3;
            long j16 = j10 >>> 21;
            long j17 = j16 & (-128);
            int i16 = (int) j16;
            if (j17 == 0) {
                bArr[i15] = (byte) i16;
                this.f55496d = i10 + 4;
                return;
            }
            bArr[i15] = (byte) (i16 | 128);
            int i17 = i10 + 4;
            long j18 = j10 >>> 28;
            long j19 = j18 & (-128);
            int i18 = (int) j18;
            if (j19 == 0) {
                bArr[i17] = (byte) i18;
                this.f55496d = i10 + 5;
                return;
            }
            bArr[i17] = (byte) (i18 | 128);
            int i19 = i10 + 5;
            long j20 = j10 >>> 35;
            long j21 = j20 & (-128);
            int i20 = (int) j20;
            if (j21 == 0) {
                bArr[i19] = (byte) i20;
                this.f55496d = i10 + 6;
                return;
            }
            bArr[i19] = (byte) (i20 | 128);
            int i21 = i10 + 6;
            long j22 = j10 >>> 42;
            long j23 = j22 & (-128);
            int i22 = (int) j22;
            if (j23 == 0) {
                bArr[i21] = (byte) i22;
                this.f55496d = i10 + 7;
                return;
            }
            bArr[i21] = (byte) (i22 | 128);
            int i23 = i10 + 7;
            long j24 = j10 >>> 49;
            long j25 = j24 & (-128);
            int i24 = (int) j24;
            if (j25 == 0) {
                bArr[i23] = (byte) i24;
                this.f55496d = i10 + 8;
                return;
            }
            bArr[i23] = (byte) (i24 | 128);
            int i25 = i10 + 8;
            long j26 = j10 >>> 56;
            int i26 = (int) j26;
            if (((-128) & j26) == 0) {
                bArr[i25] = (byte) i26;
                this.f55496d = i10 + 9;
            } else {
                bArr[i25] = (byte) (i26 | 128);
                bArr[i10 + 9] = (byte) (j10 >>> 63);
                this.f55496d = i10 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new C17391X0(i10, this.f55495c, 1, e10);
        }
    }
}
