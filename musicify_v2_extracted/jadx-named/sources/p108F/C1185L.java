package p108F;

import bi.C10075n;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p129G.C1476a;

/* JADX INFO: renamed from: F.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1185L<E> extends AbstractC1196X<E> {

    /* JADX INFO: renamed from: e */
    public int f3513e;

    public C1185L() {
        this((Object) null);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2047d(E e10) {
        int i10 = this.f3567d;
        this.f3565b[m2049f(e10)] = e10;
        return this.f3567d != i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m2048e() {
        this.f3567d = 0;
        long[] jArr = this.f3564a;
        if (jArr != C1195W.f3562a) {
            C20236f0.m26742x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3564a;
            int i10 = this.f3566c;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C20236f0.m26740v(this.f3565b, null, 0, this.f3566c);
        this.f3513e = C1195W.m2075a(this.f3566c) - this.f3567d;
    }

    /* JADX INFO: renamed from: f */
    public final int m2049f(E e10) {
        long j10;
        long j11;
        long j12;
        long[] jArr;
        Object[] objArr;
        int i10 = -862048943;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f3566c;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr2 = this.f3564a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j13 = ((jArr2[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr2[i17] >>> i18);
            long j14 = i13;
            int i19 = i13;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (~j15) & (j15 - 72340172838076673L) & (-9187201950435737472L);
            while (j16 != 0) {
                int iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j16) >> 3)) & i14;
                int i20 = i10;
                if (C19981l.m26521c(this.f3565b[iNumberOfTrailingZeros], e10)) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i10 = i20;
            }
            int i21 = i10;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int iM2050g = m2050g(i12);
                long j17 = 255;
                if (this.f3513e != 0 || ((this.f3564a[iM2050g >> 3] >> ((iM2050g & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                } else {
                    int i22 = this.f3566c;
                    if (i22 > 8) {
                        int i23 = 8;
                        if (Long.compareUnsigned(((long) this.f3567d) * 32, ((long) i22) * 25) <= 0) {
                            long[] jArr3 = this.f3564a;
                            int i24 = this.f3566c;
                            Object[] objArr2 = this.f3565b;
                            int i25 = (i24 + 7) >> 3;
                            int i26 = 0;
                            j12 = 128;
                            while (i26 < i25) {
                                long j18 = j17;
                                long j19 = jArr3[i26] & (-9187201950435737472L);
                                jArr3[i26] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i26++;
                                i23 = i23;
                                j14 = j14;
                                j17 = j18;
                            }
                            j10 = j17;
                            j11 = j14;
                            int i27 = i23;
                            int iM14361U = C10075n.m14361U(jArr3);
                            int i28 = iM14361U - 1;
                            long j20 = 72057594037927935L;
                            jArr3[i28] = (jArr3[i28] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM14361U] = jArr3[0];
                            int i29 = 0;
                            while (i29 != i24) {
                                int i30 = i29 >> 3;
                                int i31 = (i29 & 7) << 3;
                                long j21 = (jArr3[i30] >> i31) & j10;
                                if (j21 != 128 && j21 == 254) {
                                    Object obj = objArr2[i29];
                                    int iHashCode2 = (obj != null ? obj.hashCode() : 0) * i21;
                                    int i32 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i33 = i32 >>> 7;
                                    int iM2050g2 = m2050g(i33);
                                    int i34 = i33 & i24;
                                    if (((iM2050g2 - i34) & i24) / i27 == ((i29 - i34) & i24) / i27) {
                                        long j22 = j20;
                                        jArr3[i30] = (((long) (i32 & 127)) << i31) | ((~(j10 << i31)) & jArr3[i30]);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j22) | Long.MIN_VALUE;
                                        i29++;
                                        j20 = j22;
                                    } else {
                                        long j23 = j20;
                                        int i35 = iM2050g2 >> 3;
                                        long j24 = jArr3[i35];
                                        int i36 = (iM2050g2 & 7) << 3;
                                        if (((j24 >> i36) & j10) == 128) {
                                            objArr = objArr2;
                                            jArr3[i35] = ((~(j10 << i36)) & j24) | (((long) (i32 & 127)) << i36);
                                            jArr3[i30] = (jArr3[i30] & (~(j10 << i31))) | (128 << i31);
                                            objArr[iM2050g2] = objArr[i29];
                                            objArr[i29] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i35] = (((long) (i32 & 127)) << i36) | ((~(j10 << i36)) & j24);
                                            Object obj2 = objArr[iM2050g2];
                                            objArr[iM2050g2] = objArr[i29];
                                            objArr[i29] = obj2;
                                            i29--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j23) | Long.MIN_VALUE;
                                        i29++;
                                        j20 = j23;
                                        i27 = i27;
                                        i24 = i24;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i29++;
                                }
                            }
                            this.f3513e = C1195W.m2075a(this.f3566c) - this.f3567d;
                        }
                        iM2050g = m2050g(i12);
                    }
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                    int iM2077c = C1195W.m2077c(this.f3566c);
                    long[] jArr4 = this.f3564a;
                    Object[] objArr3 = this.f3565b;
                    int i37 = this.f3566c;
                    m2051h(iM2077c);
                    long[] jArr5 = this.f3564a;
                    Object[] objArr4 = this.f3565b;
                    int i38 = this.f3566c;
                    int i39 = 0;
                    while (i39 < i37) {
                        if (((jArr4[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < 128) {
                            Object obj3 = objArr3[i39];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i21;
                            int i40 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM2050g3 = m2050g(i40 >>> 7);
                            long j25 = i40 & 127;
                            int i41 = iM2050g3 >> 3;
                            int i42 = (iM2050g3 & 7) << 3;
                            jArr = jArr5;
                            long j26 = (jArr5[i41] & (~(255 << i42))) | (j25 << i42);
                            jArr[i41] = j26;
                            jArr[(((iM2050g3 - 7) & i38) + (i38 & 7)) >> 3] = j26;
                            objArr4[iM2050g3] = obj3;
                        } else {
                            jArr = jArr5;
                        }
                        i39++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM2050g = m2050g(i12);
                }
                this.f3567d++;
                int i43 = this.f3513e;
                long[] jArr6 = this.f3564a;
                int i44 = iM2050g >> 3;
                long j27 = jArr6[i44];
                int i45 = (iM2050g & 7) << 3;
                this.f3513e = i43 - (((j27 >> i45) & j10) == j12 ? 1 : 0);
                int i46 = this.f3566c;
                long j28 = (j27 & (~(j10 << i45))) | (j11 << i45);
                jArr6[i44] = j28;
                jArr6[(((iM2050g - 7) & i46) + (i46 & 7)) >> 3] = j28;
                return iM2050g;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
            i10 = i21;
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m2050g(int i10) {
        int i11 = this.f3566c;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3564a;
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

    /* JADX INFO: renamed from: h */
    public final void m2051h(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3566c = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
        }
        this.f3564a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3513e = C1195W.m2075a(this.f3566c) - this.f3567d;
        this.f3565b = iMax == 0 ? C1476a.f4547c : new Object[iMax];
    }

    /* JADX INFO: renamed from: i */
    public final void m2052i(E e10) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f3566c;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f3564a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (C19981l.m26521c(this.f3565b[iNumberOfTrailingZeros], e10)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i10 += 8;
                i14 = i15 + i10;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            m2056m(iNumberOfTrailingZeros);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m2053j(AbstractC1196X<E> elements) {
        C19981l.m26525g(elements, "elements");
        Object[] objArr = elements.f3565b;
        long[] jArr = elements.f3564a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        m2054k(objArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2054k(E e10) {
        this.f3565b[m2049f(e10)] = e10;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2055l(E e10) {
        int iNumberOfTrailingZeros;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f3566c;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f3564a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (C19981l.m26521c(this.f3565b[iNumberOfTrailingZeros], e10)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            m2056m(iNumberOfTrailingZeros);
        }
        return z10;
    }

    /* JADX INFO: renamed from: m */
    public final void m2056m(int i10) {
        this.f3567d--;
        long[] jArr = this.f3564a;
        int i11 = this.f3566c;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f3565b[i10] = null;
    }

    public C1185L(int i10) {
        if (i10 >= 0) {
            m2051h(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    public /* synthetic */ C1185L(Object obj) {
        this(6);
    }
}
