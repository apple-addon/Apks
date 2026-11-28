package F;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC1105m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3479e;

    public C(int i10) {
        if (i10 >= 0) {
            d(W.e(i10));
        } else {
            E.a.l("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final boolean b(int i10) {
        boolean z10;
        long j10;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int i11;
        int i12 = this.f3648d;
        int i13 = -862048943;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f3647c;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f3645a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            boolean z11 = true;
            int i22 = i19;
            long j11 = (((-i21) >> 63) & (jArr2[i20 + 1] << (64 - i21))) | (jArr2[i20] >>> i21);
            long j12 = i16;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            long j14 = (j13 - 72340172838076673L) & (~j13) & (-9187201950435737472L);
            while (j14 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i18) & i17;
                int i23 = i13;
                if (this.f3646b[iNumberOfTrailingZeros] == i10) {
                    z10 = true;
                    break loop0;
                }
                j14 &= j14 - 1;
                i13 = i23;
            }
            int i24 = i13;
            long j15 = j11 & ((~j11) << 6) & (-9187201950435737472L);
            char c10 = '\b';
            if (j15 != 0) {
                int iC = c(i15);
                if (this.f3479e != 0 || ((this.f3645a[iC >> 3] >> ((iC & 7) << 3)) & 255) == 254) {
                    z10 = true;
                    j10 = 128;
                } else {
                    int i25 = this.f3647c;
                    if (i25 > 8) {
                        char c11 = 7;
                        if (Long.compareUnsigned(((long) this.f3648d) * 32, ((long) i25) * 25) <= 0) {
                            long[] jArr3 = this.f3645a;
                            int i26 = this.f3647c;
                            int[] iArr2 = this.f3646b;
                            int i27 = (i26 + 7) >> 3;
                            int i28 = 0;
                            while (i28 < i27) {
                                char c12 = c10;
                                char c13 = c11;
                                long j16 = jArr3[i28] & (-9187201950435737472L);
                                jArr3[i28] = (-72340172838076674L) & ((~j16) + (j16 >>> c13));
                                i28++;
                                c11 = c13;
                                c10 = c12;
                            }
                            j10 = 128;
                            int iU = p042bi.n.U(jArr3);
                            int i29 = iU - 1;
                            jArr3[i29] = (jArr3[i29] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iU] = jArr3[0];
                            int i30 = 0;
                            while (i30 != i26) {
                                int i31 = i30 >> 3;
                                int i32 = (i30 & 7) << 3;
                                long j17 = (jArr3[i31] >> i32) & 255;
                                if (j17 != 128 && j17 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr2[i30]) * i24;
                                    int i33 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i34 = i33 >>> 7;
                                    int iC2 = c(i34);
                                    int i35 = i34 & i26;
                                    boolean z12 = z11;
                                    if (((iC2 - i35) & i26) / 8 == ((i30 - i35) & i26) / 8) {
                                        iArr = iArr2;
                                        jArr3[i31] = ((~(255 << i32)) & jArr3[i31]) | (((long) (i33 & 127)) << i32);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i30++;
                                    } else {
                                        iArr = iArr2;
                                        int i36 = i30;
                                        int i37 = iC2 >> 3;
                                        long j18 = jArr3[i37];
                                        int i38 = (iC2 & 7) << 3;
                                        if (((j18 >> i38) & 255) == 128) {
                                            jArr3[i37] = (j18 & (~(255 << i38))) | (((long) (i33 & 127)) << i38);
                                            jArr3[i31] = (jArr3[i31] & (~(255 << i32))) | (128 << i32);
                                            iArr[iC2] = iArr[i36];
                                            iArr[i36] = 0;
                                            i11 = i36;
                                        } else {
                                            jArr3[i37] = (((long) (i33 & 127)) << i38) | (j18 & (~(255 << i38)));
                                            int i39 = iArr[iC2];
                                            iArr[iC2] = iArr[i36];
                                            iArr[i36] = i39;
                                            i11 = i36 - 1;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i30 = i11 + 1;
                                    }
                                    iArr2 = iArr;
                                    z11 = z12;
                                } else {
                                    i30++;
                                }
                            }
                            z10 = z11;
                            this.f3479e = W.a(this.f3647c) - this.f3648d;
                        }
                        iC = c(i15);
                    }
                    z10 = true;
                    j10 = 128;
                    int iC3 = W.c(this.f3647c);
                    long[] jArr4 = this.f3645a;
                    int[] iArr3 = this.f3646b;
                    int i40 = this.f3647c;
                    d(iC3);
                    long[] jArr5 = this.f3645a;
                    int[] iArr4 = this.f3646b;
                    int i41 = this.f3647c;
                    int i42 = 0;
                    while (i42 < i40) {
                        if (((jArr4[i42 >> 3] >> ((i42 & 7) << 3)) & 255) < 128) {
                            int i43 = iArr3[i42];
                            int iHashCode3 = Integer.hashCode(i43) * i24;
                            int i44 = iHashCode3 ^ (iHashCode3 << 16);
                            int iC4 = c(i44 >>> 7);
                            jArr = jArr5;
                            long j19 = i44 & 127;
                            int i45 = iC4 >> 3;
                            int i46 = (iC4 & 7) << 3;
                            long j20 = (jArr[i45] & (~(255 << i46))) | (j19 << i46);
                            jArr[i45] = j20;
                            jArr[(((iC4 - 7) & i41) + (i41 & 7)) >> 3] = j20;
                            iArr4[iC4] = i43;
                        } else {
                            jArr = jArr5;
                        }
                        i42++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iC = c(i15);
                }
                iNumberOfTrailingZeros = iC;
                this.f3648d++;
                int i47 = this.f3479e;
                long[] jArr6 = this.f3645a;
                int i48 = iNumberOfTrailingZeros >> 3;
                long j21 = jArr6[i48];
                int i49 = (iNumberOfTrailingZeros & 7) << 3;
                this.f3479e = i47 - (((j21 >> i49) & 255) == j10 ? z10 : 0);
                int i50 = this.f3647c;
                long j22 = (j21 & (~(255 << i49))) | (j12 << i49);
                jArr6[i48] = j22;
                jArr6[(((iNumberOfTrailingZeros - 7) & i50) + (i50 & 7)) >> 3] = j22;
                break;
            }
            i19 = i22 + 8;
            i18 = (i18 + i19) & i17;
            i13 = i24;
        }
        this.f3646b[iNumberOfTrailingZeros] = i10;
        if (this.f3648d != i12) {
            return z10;
        }
        return false;
    }

    public final int c(int i10) {
        int i11 = this.f3647c;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3645a;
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

    public final void d(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, W.d(i10)) : 0;
        this.f3647c = iMax;
        if (iMax == 0) {
            jArr = W.f3552a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C5335f0.x(jArr, -9187201950435737472L);
        }
        this.f3645a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3479e = W.a(this.f3647c) - this.f3648d;
        this.f3646b = new int[iMax];
    }

    public final boolean e(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f3647c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f3645a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.f3646b[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            f(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final void f(int i10) {
        this.f3648d--;
        long[] jArr = this.f3645a;
        int i11 = this.f3647c;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
    }

    public /* synthetic */ C(Object obj) {
        this(6);
    }
}
