package F;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E<V> extends AbstractC1109q<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3480f;

    public E(int i10) {
        if (i10 >= 0) {
            e(W.e(i10));
        } else {
            E.a.l("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void c() {
        this.f3667e = 0;
        long[] jArr = this.f3663a;
        if (jArr != W.f3552a) {
            C5335f0.x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3663a;
            int i10 = this.f3666d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C5335f0.v(this.f3665c, null, 0, this.f3666d);
        this.f3480f = W.a(this.f3666d) - this.f3667e;
    }

    public final int d(int i10) {
        int i11 = this.f3666d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3663a;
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

    public final void e(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, W.d(i10)) : 0;
        this.f3666d = iMax;
        if (iMax == 0) {
            jArr = W.f3552a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C5335f0.x(jArr, -9187201950435737472L);
        }
        this.f3663a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3480f = W.a(this.f3666d) - this.f3667e;
        this.f3664b = new long[iMax];
        this.f3665c = new Object[iMax];
    }

    public final V f(long j10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j10) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f3666d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f3663a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = (((long) i11) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i13) & i12;
                if (this.f3664b[iNumberOfTrailingZeros] == j10) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.f3667e--;
        long[] jArr2 = this.f3663a;
        int i17 = this.f3666d;
        int i18 = iNumberOfTrailingZeros >> 3;
        int i19 = (iNumberOfTrailingZeros & 7) << 3;
        long j14 = (jArr2[i18] & (~(255 << i19))) | (254 << i19);
        jArr2[i18] = j14;
        jArr2[(((iNumberOfTrailingZeros - 7) & i17) + (i17 & 7)) >> 3] = j14;
        Object[] objArr = this.f3665c;
        V v9 = (V) objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return v9;
    }

    public final void g(long j10, V v9) {
        long j11;
        int i10;
        int i11;
        long j12;
        int iNumberOfTrailingZeros;
        long[] jArr;
        long j13;
        Object[] objArr;
        long[] jArr2;
        int i12 = -862048943;
        int iHashCode = Long.hashCode(j10) * (-862048943);
        int i13 = iHashCode ^ (iHashCode << 16);
        int i14 = i13 >>> 7;
        int i15 = i13 & 127;
        int i16 = this.f3666d;
        int i17 = i14 & i16;
        int i18 = 0;
        loop0: while (true) {
            long[] jArr3 = this.f3663a;
            int i19 = i17 >> 3;
            int i20 = (i17 & 7) << 3;
            int i21 = 1;
            long j14 = ((jArr3[i19 + 1] << (64 - i20)) & ((-i20) >> 63)) | (jArr3[i19] >>> i20);
            long j15 = i15;
            int i22 = i18;
            int i23 = 0;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            long j17 = (~j16) & (j16 - 72340172838076673L) & (-9187201950435737472L);
            while (j17 != 0) {
                iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j17) >> 3)) & i16;
                int i24 = i12;
                if (this.f3664b[iNumberOfTrailingZeros] == j10) {
                    break loop0;
                }
                j17 &= j17 - 1;
                i12 = i24;
            }
            int i25 = i12;
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iD = d(i14);
                if (this.f3480f != 0 || ((this.f3663a[iD >> 3] >> ((iD & 7) << 3)) & 255) == 254) {
                    j11 = j15;
                    i10 = 0;
                    i11 = 1;
                    j12 = 128;
                } else {
                    int i26 = this.f3666d;
                    if (i26 > 8) {
                        char c10 = 7;
                        if (Long.compareUnsigned(((long) this.f3667e) * 32, ((long) i26) * 25) <= 0) {
                            long[] jArr4 = this.f3663a;
                            int i27 = this.f3666d;
                            long[] jArr5 = this.f3664b;
                            Object[] objArr2 = this.f3665c;
                            int i28 = (i27 + 7) >> 3;
                            int i29 = 0;
                            j12 = 128;
                            while (i29 < i28) {
                                char c11 = c10;
                                long j18 = jArr4[i29] & (-9187201950435737472L);
                                jArr4[i29] = (-72340172838076674L) & ((~j18) + (j18 >>> c11));
                                i29++;
                                c10 = c11;
                                i21 = i21;
                                i23 = i23;
                                j15 = j15;
                            }
                            char c12 = c10;
                            j11 = j15;
                            i10 = i23;
                            int i30 = i21;
                            int iU = p042bi.n.U(jArr4);
                            int i31 = iU - 1;
                            long j19 = 72057594037927935L;
                            jArr4[i31] = (jArr4[i31] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iU] = jArr4[i10];
                            int i32 = i10;
                            while (i32 != i27) {
                                int i33 = i32 >> 3;
                                int i34 = (i32 & 7) << 3;
                                long j20 = (jArr4[i33] >> i34) & 255;
                                if (j20 != 128 && j20 == 254) {
                                    int iHashCode2 = Long.hashCode(jArr5[i32]) * i25;
                                    int i35 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i36 = i35 >>> 7;
                                    int iD2 = d(i36);
                                    int i37 = i36 & i27;
                                    c12 = c12;
                                    if (((iD2 - i37) & i27) / 8 == ((i32 - i37) & i27) / 8) {
                                        int i38 = i30;
                                        j13 = j19;
                                        jArr4[i33] = (((long) (i35 & 127)) << i34) | (jArr4[i33] & (~(255 << i34)));
                                        jArr4[jArr4.length - i38] = (jArr4[i10] & j13) | Long.MIN_VALUE;
                                        i32++;
                                        i30 = i38;
                                    } else {
                                        int i39 = i30;
                                        j13 = j19;
                                        int i40 = iD2 >> 3;
                                        long j21 = jArr4[i40];
                                        int i41 = (iD2 & 7) << 3;
                                        if (((j21 >> i41) & 255) == 128) {
                                            jArr2 = jArr5;
                                            objArr = objArr2;
                                            jArr4[i40] = (j21 & (~(255 << i41))) | (((long) (i35 & 127)) << i41);
                                            jArr4[i33] = (jArr4[i33] & (~(255 << i34))) | (128 << i34);
                                            jArr2[iD2] = jArr2[i32];
                                            jArr2[i32] = 0;
                                            objArr[iD2] = objArr[i32];
                                            objArr[i32] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr2 = jArr5;
                                            jArr4[i40] = (((long) (i35 & 127)) << i41) | (j21 & (~(255 << i41)));
                                            long j22 = jArr2[iD2];
                                            jArr2[iD2] = jArr2[i32];
                                            jArr2[i32] = j22;
                                            Object obj = objArr[iD2];
                                            objArr[iD2] = objArr[i32];
                                            objArr[i32] = obj;
                                            i32--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i10] & j13) | Long.MIN_VALUE;
                                        i32++;
                                        jArr5 = jArr2;
                                        i30 = i39;
                                        objArr2 = objArr;
                                    }
                                    j19 = j13;
                                } else {
                                    i32++;
                                }
                            }
                            i11 = i30;
                            this.f3480f = W.a(this.f3666d) - this.f3667e;
                        }
                        iD = d(i14);
                    }
                    j11 = j15;
                    i10 = 0;
                    i11 = 1;
                    j12 = 128;
                    int iC = W.c(this.f3666d);
                    long[] jArr6 = this.f3663a;
                    long[] jArr7 = this.f3664b;
                    Object[] objArr3 = this.f3665c;
                    int i42 = this.f3666d;
                    e(iC);
                    long[] jArr8 = this.f3663a;
                    long[] jArr9 = this.f3664b;
                    Object[] objArr4 = this.f3665c;
                    int i43 = this.f3666d;
                    int i44 = 0;
                    while (i44 < i42) {
                        if (((jArr6[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < 128) {
                            long j23 = jArr7[i44];
                            int iHashCode3 = Long.hashCode(j23) * i25;
                            int i45 = iHashCode3 ^ (iHashCode3 << 16);
                            int iD3 = d(i45 >>> 7);
                            jArr = jArr8;
                            long j24 = i45 & 127;
                            int i46 = iD3 >> 3;
                            int i47 = (iD3 & 7) << 3;
                            long j25 = (jArr[i46] & (~(255 << i47))) | (j24 << i47);
                            jArr[i46] = j25;
                            jArr[(((iD3 - 7) & i43) + (i43 & 7)) >> 3] = j25;
                            jArr9[iD3] = j23;
                            objArr4[iD3] = objArr3[i44];
                        } else {
                            jArr = jArr8;
                        }
                        i44++;
                        jArr6 = jArr6;
                        jArr8 = jArr;
                    }
                    iD = d(i14);
                }
                iNumberOfTrailingZeros = iD;
                this.f3667e++;
                int i48 = this.f3480f;
                long[] jArr10 = this.f3663a;
                int i49 = iNumberOfTrailingZeros >> 3;
                long j26 = jArr10[i49];
                int i50 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j26 >> i50) & 255) != j12) {
                    i11 = i10;
                }
                this.f3480f = i48 - i11;
                int i51 = this.f3666d;
                long j27 = (j26 & (~(255 << i50))) | (j11 << i50);
                jArr10[i49] = j27;
                jArr10[(((iNumberOfTrailingZeros - 7) & i51) + (i51 & 7)) >> 3] = j27;
                break;
            }
            i18 = i22 + 8;
            i17 = (i17 + i18) & i16;
            i12 = i25;
        }
        this.f3664b[iNumberOfTrailingZeros] = j10;
        this.f3665c[iNumberOfTrailingZeros] = v9;
    }
}
