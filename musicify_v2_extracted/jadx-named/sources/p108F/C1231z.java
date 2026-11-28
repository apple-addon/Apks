package p108F;

import bi.C10075n;
import la.C20236f0;
import p087E.C0911a;

/* JADX INFO: renamed from: F.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1231z extends AbstractC1209f {

    /* JADX INFO: renamed from: f */
    public int f3701f;

    public C1231z(int i10) {
        if (i10 >= 0) {
            m2144e(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2142c() {
        this.f3630e = 0;
        long[] jArr = this.f3626a;
        if (jArr != C1195W.f3562a) {
            C20236f0.m26742x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3626a;
            int i10 = this.f3629d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        this.f3701f = C1195W.m2075a(this.f3629d) - this.f3630e;
    }

    /* JADX INFO: renamed from: d */
    public final int m2143d(int i10) {
        int i11 = this.f3629d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3626a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2144e(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3629d = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
        }
        this.f3626a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3701f = C1195W.m2075a(this.f3629d) - this.f3630e;
        this.f3627b = new int[iMax];
        this.f3628c = new int[iMax];
    }

    /* JADX INFO: renamed from: f */
    public final void m2145f(int i10, int i11) {
        long j10;
        int i12;
        int i13;
        long j11;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        int i14 = i10;
        int i15 = -862048943;
        int iHashCode = Integer.hashCode(i14) * (-862048943);
        int i16 = iHashCode ^ (iHashCode << 16);
        int i17 = i16 >>> 7;
        int i18 = i16 & 127;
        int i19 = this.f3629d;
        int i20 = i17 & i19;
        int i21 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f3626a;
            int i22 = i20 >> 3;
            int i23 = (i20 & 7) << 3;
            int i24 = 1;
            int i25 = i21;
            int i26 = 0;
            long j12 = (((-i23) >> 63) & (jArr2[i22 + 1] << (64 - i23))) | (jArr2[i22] >>> i23);
            long j13 = i18;
            long j14 = j12 ^ (j13 * 72340172838076673L);
            long j15 = (j14 - 72340172838076673L) & (~j14) & (-9187201950435737472L);
            while (j15 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j15) >> 3) + i20) & i19;
                int i27 = i15;
                if (this.f3627b[iNumberOfTrailingZeros] == i14) {
                    break loop0;
                }
                j15 &= j15 - 1;
                i15 = i27;
            }
            int i28 = i15;
            if ((j12 & ((~j12) << 6) & (-9187201950435737472L)) != 0) {
                int iM2143d = m2143d(i17);
                if (this.f3701f != 0 || ((this.f3626a[iM2143d >> 3] >> ((iM2143d & 7) << 3)) & 255) == 254) {
                    j10 = j13;
                    i12 = 1;
                    i13 = 0;
                    j11 = 128;
                } else {
                    int i29 = this.f3629d;
                    if (i29 > 8) {
                        char c10 = 7;
                        if (Long.compareUnsigned(((long) this.f3630e) * 32, ((long) i29) * 25) <= 0) {
                            long[] jArr3 = this.f3626a;
                            int i30 = this.f3629d;
                            int[] iArr3 = this.f3627b;
                            int[] iArr4 = this.f3628c;
                            int i31 = (i30 + 7) >> 3;
                            int i32 = 0;
                            while (i32 < i31) {
                                char c11 = c10;
                                long j16 = jArr3[i32] & (-9187201950435737472L);
                                jArr3[i32] = (-72340172838076674L) & ((~j16) + (j16 >>> c11));
                                i32++;
                                c10 = c11;
                                j13 = j13;
                            }
                            char c12 = c10;
                            j10 = j13;
                            j11 = 128;
                            int iM14361U = C10075n.m14361U(jArr3);
                            int i33 = iM14361U - 1;
                            jArr3[i33] = (jArr3[i33] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM14361U] = jArr3[0];
                            int i34 = 0;
                            while (i34 != i30) {
                                int i35 = i34 >> 3;
                                int i36 = (i34 & 7) << 3;
                                long j17 = (jArr3[i35] >> i36) & 255;
                                if (j17 != 128 && j17 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr3[i34]) * i28;
                                    int i37 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i38 = i37 >>> 7;
                                    int iM2143d2 = m2143d(i38);
                                    int i39 = i38 & i30;
                                    char c13 = c12;
                                    if (((iM2143d2 - i39) & i30) / 8 == ((i34 - i39) & i30) / 8) {
                                        int i40 = i26;
                                        jArr3[i35] = (((long) (i37 & 127)) << i36) | (jArr3[i35] & (~(255 << i36)));
                                        jArr3[jArr3.length - 1] = (jArr3[i40] & 72057594037927935L) | Long.MIN_VALUE;
                                        i34++;
                                        i24 = i24;
                                        c12 = c13;
                                        i26 = i40;
                                    } else {
                                        int i41 = i24;
                                        int i42 = i26;
                                        int i43 = iM2143d2 >> 3;
                                        long j18 = jArr3[i43];
                                        int i44 = (iM2143d2 & 7) << 3;
                                        if (((j18 >> i44) & 255) == 128) {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i43] = ((~(255 << i44)) & j18) | (((long) (i37 & 127)) << i44);
                                            jArr3[i35] = (jArr3[i35] & (~(255 << i36))) | (128 << i36);
                                            iArr[iM2143d2] = iArr[i34];
                                            iArr[i34] = i42;
                                            iArr2[iM2143d2] = iArr2[i34];
                                            iArr2[i34] = i42;
                                        } else {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i43] = (((long) (i37 & 127)) << i44) | ((~(255 << i44)) & j18);
                                            int i45 = iArr[iM2143d2];
                                            iArr[iM2143d2] = iArr[i34];
                                            iArr[i34] = i45;
                                            int i46 = iArr2[iM2143d2];
                                            iArr2[iM2143d2] = iArr2[i34];
                                            iArr2[i34] = i46;
                                            i34--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i42] & 72057594037927935L) | Long.MIN_VALUE;
                                        i34++;
                                        i24 = i41;
                                        c12 = c13;
                                        i26 = i42;
                                        iArr3 = iArr;
                                        iArr4 = iArr2;
                                    }
                                } else {
                                    i34++;
                                }
                            }
                            i12 = i24;
                            i13 = i26;
                            this.f3701f = C1195W.m2075a(this.f3629d) - this.f3630e;
                        }
                        iM2143d = m2143d(i17);
                    }
                    j10 = j13;
                    i12 = 1;
                    i13 = 0;
                    j11 = 128;
                    int iM2077c = C1195W.m2077c(this.f3629d);
                    long[] jArr4 = this.f3626a;
                    int[] iArr5 = this.f3627b;
                    int[] iArr6 = this.f3628c;
                    int i47 = this.f3629d;
                    m2144e(iM2077c);
                    long[] jArr5 = this.f3626a;
                    int[] iArr7 = this.f3627b;
                    int[] iArr8 = this.f3628c;
                    int i48 = this.f3629d;
                    int i49 = 0;
                    while (i49 < i47) {
                        if (((jArr4[i49 >> 3] >> ((i49 & 7) << 3)) & 255) < 128) {
                            int i50 = iArr5[i49];
                            int iHashCode3 = Integer.hashCode(i50) * i28;
                            int i51 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM2143d3 = m2143d(i51 >>> 7);
                            jArr = jArr5;
                            long j19 = i51 & 127;
                            int i52 = iM2143d3 >> 3;
                            int i53 = (iM2143d3 & 7) << 3;
                            long j20 = (jArr[i52] & (~(255 << i53))) | (j19 << i53);
                            jArr[i52] = j20;
                            jArr[(((iM2143d3 - 7) & i48) + (i48 & 7)) >> 3] = j20;
                            iArr7[iM2143d3] = i50;
                            iArr8[iM2143d3] = iArr6[i49];
                        } else {
                            jArr = jArr5;
                        }
                        i49++;
                        jArr5 = jArr;
                    }
                    iM2143d = m2143d(i17);
                }
                this.f3630e++;
                int i54 = this.f3701f;
                long[] jArr6 = this.f3626a;
                int i55 = iM2143d >> 3;
                long j21 = jArr6[i55];
                int i56 = (iM2143d & 7) << 3;
                if (((j21 >> i56) & 255) == j11) {
                    i13 = i12;
                }
                this.f3701f = i54 - i13;
                int i57 = this.f3629d;
                long j22 = (j21 & (~(255 << i56))) | (j10 << i56);
                jArr6[i55] = j22;
                jArr6[(((iM2143d - 7) & i57) + (i57 & 7)) >> 3] = j22;
                iNumberOfTrailingZeros = ~iM2143d;
                break;
            }
            i21 = i25 + 8;
            i20 = (i20 + i21) & i19;
            i14 = i10;
            i15 = i28;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.f3627b[iNumberOfTrailingZeros] = i10;
        this.f3628c[iNumberOfTrailingZeros] = i11;
    }

    public /* synthetic */ C1231z() {
        this(6);
    }
}
