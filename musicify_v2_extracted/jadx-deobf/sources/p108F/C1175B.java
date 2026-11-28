package p108F;

import bi.C10075n;
import la.C20236f0;
import p087E.C0911a;

/* JADX INFO: renamed from: F.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1175B<V> extends AbstractC1216k<V> {

    /* JADX INFO: renamed from: f */
    public int f3487f;

    public C1175B(int i10) {
        if (i10 >= 0) {
            m1999f(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1996c() {
        this.f3653e = 0;
        long[] jArr = this.f3649a;
        if (jArr != C1195W.f3562a) {
            C20236f0.m26742x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3649a;
            int i10 = this.f3652d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C20236f0.m26740v(this.f3651c, null, 0, this.f3652d);
        this.f3487f = C1195W.m2075a(this.f3652d) - this.f3653e;
    }

    /* JADX INFO: renamed from: d */
    public final int m1997d(int i10) {
        int i11;
        long j10;
        long[] jArr;
        long j11;
        int[] iArr;
        Object[] objArr;
        int i12 = -862048943;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i13 = iHashCode ^ (iHashCode << 16);
        int i14 = i13 >>> 7;
        int i15 = i13 & 127;
        int i16 = this.f3652d;
        int i17 = i14 & i16;
        int i18 = 0;
        while (true) {
            long[] jArr2 = this.f3649a;
            int i19 = i17 >> 3;
            int i20 = (i17 & 7) << 3;
            int i21 = 1;
            long j12 = ((jArr2[i19 + 1] << (64 - i20)) & ((-i20) >> 63)) | (jArr2[i19] >>> i20);
            long j13 = i15;
            int i22 = i18;
            int i23 = 0;
            long j14 = j12 ^ (j13 * 72340172838076673L);
            long j15 = -9187201950435737472L;
            long j16 = (~j14) & (j14 - 72340172838076673L) & (-9187201950435737472L);
            while (j16 != 0) {
                int iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j16) >> 3)) & i16;
                int i24 = i12;
                int i25 = i23;
                if (this.f3650b[iNumberOfTrailingZeros] == i10) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i12 = i24;
                i23 = i25;
            }
            int i26 = i12;
            int i27 = i23;
            char c10 = '\b';
            if ((((~j12) << 6) & j12 & (-9187201950435737472L)) != 0) {
                int iM1998e = m1998e(i14);
                if (this.f3487f != 0 || ((this.f3649a[iM1998e >> 3] >> ((iM1998e & 7) << 3)) & 255) == 254) {
                    i11 = 1;
                    j10 = 128;
                } else {
                    int i28 = this.f3652d;
                    if (i28 <= 8 || Long.compareUnsigned(((long) this.f3653e) * 32, ((long) i28) * 25) > 0) {
                        i11 = 1;
                        j10 = 128;
                        int iM2077c = C1195W.m2077c(this.f3652d);
                        long[] jArr3 = this.f3649a;
                        int[] iArr2 = this.f3650b;
                        Object[] objArr2 = this.f3651c;
                        int i29 = this.f3652d;
                        m1999f(iM2077c);
                        long[] jArr4 = this.f3649a;
                        int[] iArr3 = this.f3650b;
                        Object[] objArr3 = this.f3651c;
                        int i30 = this.f3652d;
                        int i31 = i27;
                        while (i31 < i29) {
                            if (((jArr3[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                                int i32 = iArr2[i31];
                                int iHashCode2 = Integer.hashCode(i32) * i26;
                                int i33 = iHashCode2 ^ (iHashCode2 << 16);
                                int iM1998e2 = m1998e(i33 >>> 7);
                                jArr = jArr4;
                                long j17 = i33 & 127;
                                int i34 = iM1998e2 >> 3;
                                int i35 = (iM1998e2 & 7) << 3;
                                long j18 = (jArr[i34] & (~(255 << i35))) | (j17 << i35);
                                jArr[i34] = j18;
                                jArr[(((iM1998e2 - 7) & i30) + (i30 & 7)) >> 3] = j18;
                                iArr3[iM1998e2] = i32;
                                objArr3[iM1998e2] = objArr2[i31];
                            } else {
                                jArr = jArr4;
                            }
                            i31++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                        }
                    } else {
                        long[] jArr5 = this.f3649a;
                        int i36 = this.f3652d;
                        int[] iArr4 = this.f3650b;
                        Object[] objArr4 = this.f3651c;
                        int i37 = (i36 + 7) >> 3;
                        int i38 = i27;
                        while (i38 < i37) {
                            char c11 = c10;
                            long j19 = jArr5[i38] & j15;
                            jArr5[i38] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                            i38++;
                            i21 = i21;
                            c10 = c11;
                            j15 = -9187201950435737472L;
                        }
                        int i39 = i21;
                        j10 = 128;
                        int iM14361U = C10075n.m14361U(jArr5);
                        int i40 = iM14361U - 1;
                        long j20 = 72057594037927935L;
                        jArr5[i40] = (jArr5[i40] & 72057594037927935L) | (-72057594037927936L);
                        jArr5[iM14361U] = jArr5[i27];
                        int i41 = i27;
                        while (i41 != i36) {
                            int i42 = i41 >> 3;
                            int i43 = (i41 & 7) << 3;
                            long j21 = (jArr5[i42] >> i43) & 255;
                            if (j21 != 128 && j21 == 254) {
                                int iHashCode3 = Integer.hashCode(iArr4[i41]) * i26;
                                int i44 = iHashCode3 ^ (iHashCode3 << 16);
                                int i45 = i44 >>> 7;
                                int iM1998e3 = m1998e(i45);
                                int i46 = i45 & i36;
                                i39 = i39;
                                if (((iM1998e3 - i46) & i36) / 8 == ((i41 - i46) & i36) / 8) {
                                    j11 = j20;
                                    jArr5[i42] = (((long) (i44 & 127)) << i43) | (jArr5[i42] & (~(255 << i43)));
                                    jArr5[jArr5.length - 1] = (jArr5[i27] & j11) | Long.MIN_VALUE;
                                    i41++;
                                } else {
                                    j11 = j20;
                                    int i47 = iM1998e3 >> 3;
                                    long j22 = jArr5[i47];
                                    int i48 = (iM1998e3 & 7) << 3;
                                    if (((j22 >> i48) & 255) == 128) {
                                        iArr = iArr4;
                                        objArr = objArr4;
                                        jArr5[i47] = ((~(255 << i48)) & j22) | (((long) (i44 & 127)) << i48);
                                        jArr5[i42] = (jArr5[i42] & (~(255 << i43))) | (128 << i43);
                                        iArr[iM1998e3] = iArr[i41];
                                        iArr[i41] = i27;
                                        objArr[iM1998e3] = objArr[i41];
                                        objArr[i41] = null;
                                    } else {
                                        iArr = iArr4;
                                        objArr = objArr4;
                                        jArr5[i47] = ((~(255 << i48)) & j22) | (((long) (i44 & 127)) << i48);
                                        int i49 = iArr[iM1998e3];
                                        iArr[iM1998e3] = iArr[i41];
                                        iArr[i41] = i49;
                                        Object obj = objArr[iM1998e3];
                                        objArr[iM1998e3] = objArr[i41];
                                        objArr[i41] = obj;
                                        i41--;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[i27] & j11) | Long.MIN_VALUE;
                                    i41++;
                                    iArr4 = iArr;
                                    objArr4 = objArr;
                                }
                                j20 = j11;
                            } else {
                                i41++;
                            }
                        }
                        i11 = i39;
                        this.f3487f = C1195W.m2075a(this.f3652d) - this.f3653e;
                    }
                    iM1998e = m1998e(i14);
                }
                this.f3653e++;
                int i50 = this.f3487f;
                long[] jArr6 = this.f3649a;
                int i51 = iM1998e >> 3;
                long j23 = jArr6[i51];
                int i52 = (iM1998e & 7) << 3;
                if (((j23 >> i52) & 255) == j10) {
                    i27 = i11;
                }
                this.f3487f = i50 - i27;
                int i53 = this.f3652d;
                long j24 = (j23 & (~(255 << i52))) | (j13 << i52);
                jArr6[i51] = j24;
                jArr6[(((iM1998e - 7) & i53) + (i53 & 7)) >> 3] = j24;
                return iM1998e;
            }
            i18 = i22 + 8;
            i17 = (i17 + i18) & i16;
            i12 = i26;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m1998e(int i10) {
        int i11 = this.f3652d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3649a;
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

    /* JADX INFO: renamed from: f */
    public final void m1999f(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3652d = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
        }
        this.f3649a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3487f = C1195W.m2075a(this.f3652d) - this.f3653e;
        this.f3650b = new int[iMax];
        this.f3651c = new Object[iMax];
    }

    /* JADX INFO: renamed from: g */
    public final V m2000g(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f3652d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f3649a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.f3650b[iNumberOfTrailingZeros] == i10) {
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
        if (iNumberOfTrailingZeros >= 0) {
            return m2001h(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final V m2001h(int i10) {
        this.f3653e--;
        long[] jArr = this.f3649a;
        int i11 = this.f3652d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        Object[] objArr = this.f3651c;
        V v9 = (V) objArr[i10];
        objArr[i10] = null;
        return v9;
    }

    /* JADX INFO: renamed from: i */
    public final void m2002i(int i10, V v9) {
        int iM1997d = m1997d(i10);
        this.f3650b[iM1997d] = i10;
        this.f3651c[iM1997d] = v9;
    }

    public /* synthetic */ C1175B() {
        this(6);
    }
}
