package p108F;

import bi.C10075n;
import la.C20236f0;
import p087E.C0911a;

/* JADX INFO: renamed from: F.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1179F extends AbstractC1224s {

    /* JADX INFO: renamed from: e */
    public int f3490e;

    public C1179F(int i10) {
        if (i10 >= 0) {
            m2015c(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m2014b(int i10) {
        int i11 = this.f3681c;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3679a;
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

    /* JADX INFO: renamed from: c */
    public final void m2015c(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3681c = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
        }
        this.f3679a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3490e = C1195W.m2075a(this.f3681c) - this.f3682d;
        this.f3680b = new long[iMax];
    }

    /* JADX INFO: renamed from: d */
    public final void m2016d(long j10) {
        long j11;
        int i10;
        int i11;
        long j12;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int i12;
        int i13 = -862048943;
        int iHashCode = Long.hashCode(j10) * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f3681c;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f3679a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            int i22 = 1;
            long j13 = ((jArr2[i20 + 1] << (64 - i21)) & ((-i21) >> 63)) | (jArr2[i20] >>> i21);
            long j14 = i16;
            int i23 = i19;
            int i24 = 0;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (~j15) & (j15 - 72340172838076673L) & (-9187201950435737472L);
            while (j16 != 0) {
                iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j16) >> 3)) & i17;
                int i25 = i13;
                if (this.f3680b[iNumberOfTrailingZeros] == j10) {
                    break loop0;
                }
                j16 &= j16 - 1;
                i13 = i25;
            }
            int i26 = i13;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int iM2014b = m2014b(i15);
                if (this.f3490e != 0 || ((this.f3679a[iM2014b >> 3] >> ((iM2014b & 7) << 3)) & 255) == 254) {
                    j11 = j14;
                    i10 = 0;
                    i11 = 1;
                    j12 = 128;
                } else {
                    int i27 = this.f3681c;
                    if (i27 > 8) {
                        char c10 = 7;
                        if (Long.compareUnsigned(((long) this.f3682d) * 32, ((long) i27) * 25) <= 0) {
                            long[] jArr3 = this.f3679a;
                            int i28 = this.f3681c;
                            long[] jArr4 = this.f3680b;
                            int i29 = (i28 + 7) >> 3;
                            int i30 = 0;
                            while (i30 < i29) {
                                long j17 = jArr3[i30] & (-9187201950435737472L);
                                char c11 = c10;
                                jArr3[i30] = (-72340172838076674L) & ((~j17) + (j17 >>> c11));
                                i30++;
                                c10 = c11;
                                j14 = j14;
                            }
                            j11 = j14;
                            j12 = 128;
                            char c12 = c10;
                            int iM14361U = C10075n.m14361U(jArr3);
                            int i31 = iM14361U - 1;
                            long j18 = 72057594037927935L;
                            jArr3[i31] = (jArr3[i31] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM14361U] = jArr3[0];
                            int i32 = 0;
                            while (i32 != i28) {
                                int i33 = i32 >> 3;
                                int i34 = (i32 & 7) << 3;
                                long j19 = (jArr3[i33] >> i34) & 255;
                                if (j19 != 128 && j19 == 254) {
                                    int iHashCode2 = Long.hashCode(jArr4[i32]) * i26;
                                    int i35 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i36 = i35 >>> 7;
                                    int iM2014b2 = m2014b(i36);
                                    int i37 = i36 & i28;
                                    long j20 = j18;
                                    if (((iM2014b2 - i37) & i28) / 8 == ((i32 - i37) & i28) / 8) {
                                        int i38 = i24;
                                        jArr3[i33] = (((long) (i35 & 127)) << i34) | (jArr3[i33] & (~(255 << i34)));
                                        jArr3[jArr3.length - i22] = (jArr3[i38] & j20) | Long.MIN_VALUE;
                                        i32++;
                                        c12 = c12;
                                        i24 = i38;
                                        j18 = j20;
                                    } else {
                                        char c13 = c12;
                                        int i39 = i24;
                                        int i40 = iM2014b2 >> 3;
                                        long j21 = jArr3[i40];
                                        int i41 = (iM2014b2 & 7) << 3;
                                        if (((j21 >> i41) & 255) == 128) {
                                            i12 = i22;
                                            jArr3[i40] = (j21 & (~(255 << i41))) | (((long) (i35 & 127)) << i41);
                                            jArr3[i33] = (jArr3[i33] & (~(255 << i34))) | (128 << i34);
                                            jArr4[iM2014b2] = jArr4[i32];
                                            jArr4[i32] = 0;
                                        } else {
                                            i12 = i22;
                                            jArr3[i40] = (((long) (i35 & 127)) << i41) | (j21 & (~(255 << i41)));
                                            long j22 = jArr4[iM2014b2];
                                            jArr4[iM2014b2] = jArr4[i32];
                                            jArr4[i32] = j22;
                                            i32--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i39] & j20) | Long.MIN_VALUE;
                                        i32++;
                                        c12 = c13;
                                        i24 = i39;
                                        j18 = j20;
                                        i22 = i12;
                                    }
                                } else {
                                    i32++;
                                }
                            }
                            i10 = i24;
                            i11 = i22;
                            this.f3490e = C1195W.m2075a(this.f3681c) - this.f3682d;
                        }
                        iM2014b = m2014b(i15);
                    }
                    j11 = j14;
                    i10 = 0;
                    i11 = 1;
                    j12 = 128;
                    int iM2077c = C1195W.m2077c(this.f3681c);
                    long[] jArr5 = this.f3679a;
                    long[] jArr6 = this.f3680b;
                    int i42 = this.f3681c;
                    m2015c(iM2077c);
                    long[] jArr7 = this.f3679a;
                    long[] jArr8 = this.f3680b;
                    int i43 = this.f3681c;
                    int i44 = 0;
                    while (i44 < i42) {
                        if (((jArr5[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < 128) {
                            long j23 = jArr6[i44];
                            int iHashCode3 = Long.hashCode(j23) * i26;
                            int i45 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM2014b3 = m2014b(i45 >>> 7);
                            long j24 = i45 & 127;
                            int i46 = iM2014b3 >> 3;
                            int i47 = (iM2014b3 & 7) << 3;
                            jArr = jArr7;
                            long j25 = (jArr7[i46] & (~(255 << i47))) | (j24 << i47);
                            jArr[i46] = j25;
                            jArr[(((iM2014b3 - 7) & i43) + (i43 & 7)) >> 3] = j25;
                            jArr8[iM2014b3] = j23;
                        } else {
                            jArr = jArr7;
                        }
                        i44++;
                        jArr5 = jArr5;
                        jArr7 = jArr;
                    }
                    iM2014b = m2014b(i15);
                }
                iNumberOfTrailingZeros = iM2014b;
                this.f3682d++;
                int i48 = this.f3490e;
                long[] jArr9 = this.f3679a;
                int i49 = iNumberOfTrailingZeros >> 3;
                long j26 = jArr9[i49];
                int i50 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j26 >> i50) & 255) != j12) {
                    i11 = i10;
                }
                this.f3490e = i48 - i11;
                int i51 = this.f3681c;
                long j27 = (j26 & (~(255 << i50))) | (j11 << i50);
                jArr9[i49] = j27;
                jArr9[(((iNumberOfTrailingZeros - 7) & i51) + (i51 & 7)) >> 3] = j27;
                break;
            }
            i19 = i23 + 8;
            i18 = (i18 + i19) & i17;
            i13 = i26;
        }
        this.f3680b[iNumberOfTrailingZeros] = j10;
    }

    /* JADX INFO: renamed from: e */
    public final void m2017e(long j10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j10) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f3681c;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f3679a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = (((long) i11) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i13) & i12;
                if (this.f3680b[iNumberOfTrailingZeros] == j10) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i14 += 8;
                i13 = (i13 + i14) & i12;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            this.f3682d--;
            long[] jArr2 = this.f3679a;
            int i17 = this.f3681c;
            int i18 = iNumberOfTrailingZeros >> 3;
            int i19 = (iNumberOfTrailingZeros & 7) << 3;
            long j14 = (jArr2[i18] & (~(255 << i19))) | (254 << i19);
            jArr2[i18] = j14;
            jArr2[(((iNumberOfTrailingZeros - 7) & i17) + (i17 & 7)) >> 3] = j14;
        }
    }
}
