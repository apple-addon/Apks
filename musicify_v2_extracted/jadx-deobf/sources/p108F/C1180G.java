package p108F;

import bi.C10075n;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;

/* JADX INFO: renamed from: F.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1180G<K> extends AbstractC1187N<K> {

    /* JADX INFO: renamed from: f */
    public int f3491f;

    public C1180G() {
        this((Object) null);
    }

    /* JADX INFO: renamed from: c */
    public final void m2018c() {
        this.f3534e = 0;
        long[] jArr = this.f3530a;
        if (jArr != C1195W.f3562a) {
            C20236f0.m26742x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3530a;
            int i10 = this.f3533d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C20236f0.m26740v(this.f3531b, null, 0, this.f3533d);
        this.f3491f = C1195W.m2075a(this.f3533d) - this.f3534e;
    }

    /* JADX INFO: renamed from: d */
    public final int m2019d(int i10) {
        int i11 = this.f3533d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3530a;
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
    public final int m2020e(K k10) {
        long j10;
        long j11;
        long j12;
        long[] jArr;
        Object[] objArr;
        int i10 = -862048943;
        int iHashCode = (k10 != null ? k10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f3533d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr2 = this.f3530a;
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
                if (C19981l.m26521c(this.f3531b[iNumberOfTrailingZeros], k10)) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i10 = i20;
            }
            int i21 = i10;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int iM2019d = m2019d(i12);
                long j17 = 255;
                if (this.f3491f != 0 || ((this.f3530a[iM2019d >> 3] >> ((iM2019d & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                } else {
                    int i22 = this.f3533d;
                    if (i22 > 8) {
                        int i23 = 8;
                        if (Long.compareUnsigned(((long) this.f3534e) * 32, ((long) i22) * 25) <= 0) {
                            long[] jArr3 = this.f3530a;
                            int i24 = this.f3533d;
                            Object[] objArr2 = this.f3531b;
                            int[] iArr = this.f3532c;
                            j12 = 128;
                            int i25 = (i24 + 7) >> 3;
                            int i26 = 0;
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
                                    int iM2019d2 = m2019d(i33);
                                    int i34 = i33 & i24;
                                    long j22 = j20;
                                    if (((iM2019d2 - i34) & i24) / 8 == ((i29 - i34) & i24) / i27) {
                                        jArr3[i30] = (((long) (i32 & 127)) << i31) | (jArr3[i30] & (~(j10 << i31)));
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j22) | Long.MIN_VALUE;
                                        i29++;
                                        i27 = i27;
                                        j20 = j22;
                                    } else {
                                        int i35 = i27;
                                        int i36 = iM2019d2 >> 3;
                                        long j23 = jArr3[i36];
                                        int i37 = (iM2019d2 & 7) << 3;
                                        if (((j23 >> i37) & j10) == 128) {
                                            objArr = objArr2;
                                            jArr3[i36] = ((~(j10 << i37)) & j23) | (((long) (i32 & 127)) << i37);
                                            jArr3[i30] = (jArr3[i30] & (~(j10 << i31))) | (128 << i31);
                                            objArr[iM2019d2] = objArr[i29];
                                            objArr[i29] = null;
                                            iArr[iM2019d2] = iArr[i29];
                                            iArr[i29] = 0;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i36] = (((long) (i32 & 127)) << i37) | ((~(j10 << i37)) & j23);
                                            Object obj2 = objArr[iM2019d2];
                                            objArr[iM2019d2] = objArr[i29];
                                            objArr[i29] = obj2;
                                            int i38 = iArr[iM2019d2];
                                            iArr[iM2019d2] = iArr[i29];
                                            iArr[i29] = i38;
                                            i29--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j22) | Long.MIN_VALUE;
                                        i29++;
                                        i24 = i24;
                                        i27 = i35;
                                        j20 = j22;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i29++;
                                }
                            }
                            this.f3491f = C1195W.m2075a(this.f3533d) - this.f3534e;
                        }
                        iM2019d = m2019d(i12);
                    }
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                    int iM2077c = C1195W.m2077c(this.f3533d);
                    long[] jArr4 = this.f3530a;
                    Object[] objArr3 = this.f3531b;
                    int[] iArr2 = this.f3532c;
                    int i39 = this.f3533d;
                    m2021f(iM2077c);
                    long[] jArr5 = this.f3530a;
                    Object[] objArr4 = this.f3531b;
                    int[] iArr3 = this.f3532c;
                    int i40 = this.f3533d;
                    int i41 = 0;
                    while (i41 < i39) {
                        if (((jArr4[i41 >> 3] >> ((i41 & 7) << 3)) & 255) < 128) {
                            Object obj3 = objArr3[i41];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i21;
                            int i42 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM2019d3 = m2019d(i42 >>> 7);
                            jArr = jArr5;
                            long j24 = i42 & 127;
                            int i43 = iM2019d3 >> 3;
                            int i44 = (iM2019d3 & 7) << 3;
                            long j25 = (jArr[i43] & (~(255 << i44))) | (j24 << i44);
                            jArr[i43] = j25;
                            jArr[(((iM2019d3 - 7) & i40) + (i40 & 7)) >> 3] = j25;
                            objArr4[iM2019d3] = obj3;
                            iArr3[iM2019d3] = iArr2[i41];
                        } else {
                            jArr = jArr5;
                        }
                        i41++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM2019d = m2019d(i12);
                }
                this.f3534e++;
                int i45 = this.f3491f;
                long[] jArr6 = this.f3530a;
                int i46 = iM2019d >> 3;
                long j26 = jArr6[i46];
                int i47 = (iM2019d & 7) << 3;
                this.f3491f = i45 - (((j26 >> i47) & j10) == j12 ? 1 : 0);
                int i48 = this.f3533d;
                long j27 = (j26 & (~(j10 << i47))) | (j11 << i47);
                jArr6[i46] = j27;
                jArr6[(((iM2019d - 7) & i48) + (i48 & 7)) >> 3] = j27;
                return ~iM2019d;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
            i10 = i21;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2021f(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3533d = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
        }
        this.f3530a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3491f = C1195W.m2075a(this.f3533d) - this.f3534e;
        this.f3531b = new Object[iMax];
        this.f3532c = new int[iMax];
    }

    /* JADX INFO: renamed from: g */
    public final void m2022g(int i10) {
        this.f3534e--;
        long[] jArr = this.f3530a;
        int i11 = this.f3533d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f3531b[i10] = null;
    }

    /* JADX INFO: renamed from: h */
    public final void m2023h(int i10, Object obj) {
        int iM2020e = m2020e(obj);
        if (iM2020e < 0) {
            iM2020e = ~iM2020e;
        }
        this.f3531b[iM2020e] = obj;
        this.f3532c[iM2020e] = i10;
    }

    public C1180G(int i10) {
        if (i10 >= 0) {
            m2021f(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    public /* synthetic */ C1180G(Object obj) {
        this(6);
    }
}
