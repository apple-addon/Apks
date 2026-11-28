package p108F;

import bi.C10075n;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p129G.C1476a;

/* JADX INFO: renamed from: F.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1184K<K, V> extends AbstractC1194V<K, V> {

    /* JADX INFO: renamed from: f */
    public int f3512f;

    public C1184K() {
        this((Object) null);
    }

    /* JADX INFO: renamed from: g */
    public final void m2040g() {
        this.f3561e = 0;
        long[] jArr = this.f3557a;
        if (jArr != C1195W.f3562a) {
            C20236f0.m26742x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3557a;
            int i10 = this.f3560d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C20236f0.m26740v(this.f3559c, null, 0, this.f3560d);
        C20236f0.m26740v(this.f3558b, null, 0, this.f3560d);
        this.f3512f = C1195W.m2075a(this.f3560d) - this.f3561e;
    }

    /* JADX INFO: renamed from: h */
    public final int m2041h(int i10) {
        int i11 = this.f3560d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3557a;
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

    /* JADX INFO: renamed from: i */
    public final int m2042i(K k10) {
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
        int i14 = this.f3560d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr2 = this.f3557a;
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
                if (C19981l.m26521c(this.f3558b[iNumberOfTrailingZeros], k10)) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i10 = i20;
            }
            int i21 = i10;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int iM2041h = m2041h(i12);
                long j17 = 255;
                if (this.f3512f != 0 || ((this.f3557a[iM2041h >> 3] >> ((iM2041h & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                } else {
                    int i22 = this.f3560d;
                    if (i22 > 8) {
                        int i23 = 8;
                        if (Long.compareUnsigned(((long) this.f3561e) * 32, ((long) i22) * 25) <= 0) {
                            long[] jArr3 = this.f3557a;
                            int i24 = this.f3560d;
                            Object[] objArr2 = this.f3558b;
                            Object[] objArr3 = this.f3559c;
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
                            jArr3[i28] = (jArr3[i28] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM14361U] = jArr3[0];
                            int i29 = 0;
                            while (i29 != i24) {
                                int i30 = i29 >> 3;
                                int i31 = (i29 & 7) << 3;
                                long j20 = (jArr3[i30] >> i31) & j10;
                                if (j20 != 128 && j20 == 254) {
                                    Object obj = objArr2[i29];
                                    int iHashCode2 = (obj != null ? obj.hashCode() : 0) * i21;
                                    int i32 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i33 = i32 >>> 7;
                                    int iM2041h2 = m2041h(i33);
                                    int i34 = i33 & i24;
                                    if (((iM2041h2 - i34) & i24) / i27 == ((i29 - i34) & i24) / i27) {
                                        jArr3[i30] = (((long) (i32 & 127)) << i31) | (jArr3[i30] & (~(j10 << i31)));
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i29++;
                                        i27 = i27;
                                    } else {
                                        int i35 = i27;
                                        int i36 = iM2041h2 >> 3;
                                        long j21 = jArr3[i36];
                                        int i37 = (iM2041h2 & 7) << 3;
                                        if (((j21 >> i37) & j10) == 128) {
                                            objArr = objArr2;
                                            jArr3[i36] = ((~(j10 << i37)) & j21) | (((long) (i32 & 127)) << i37);
                                            jArr3[i30] = (jArr3[i30] & (~(j10 << i31))) | (128 << i31);
                                            objArr[iM2041h2] = objArr[i29];
                                            objArr[i29] = null;
                                            objArr3[iM2041h2] = objArr3[i29];
                                            objArr3[i29] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i36] = (((long) (i32 & 127)) << i37) | ((~(j10 << i37)) & j21);
                                            Object obj2 = objArr[iM2041h2];
                                            objArr[iM2041h2] = objArr[i29];
                                            objArr[i29] = obj2;
                                            Object obj3 = objArr3[iM2041h2];
                                            objArr3[iM2041h2] = objArr3[i29];
                                            objArr3[i29] = obj3;
                                            i29--;
                                        }
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i29++;
                                        i27 = i35;
                                        i24 = i24;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i29++;
                                }
                            }
                            this.f3512f = C1195W.m2075a(this.f3560d) - this.f3561e;
                        }
                        iM2041h = m2041h(i12);
                    }
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                    int iM2077c = C1195W.m2077c(this.f3560d);
                    long[] jArr4 = this.f3557a;
                    Object[] objArr4 = this.f3558b;
                    Object[] objArr5 = this.f3559c;
                    int i38 = this.f3560d;
                    m2043j(iM2077c);
                    long[] jArr5 = this.f3557a;
                    Object[] objArr6 = this.f3558b;
                    Object[] objArr7 = this.f3559c;
                    int i39 = this.f3560d;
                    int i40 = 0;
                    while (i40 < i38) {
                        if (((jArr4[i40 >> 3] >> ((i40 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr4[i40];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i21;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM2041h3 = m2041h(i41 >>> 7);
                            jArr = jArr5;
                            long j22 = i41 & 127;
                            int i42 = iM2041h3 >> 3;
                            int i43 = (iM2041h3 & 7) << 3;
                            long j23 = (jArr[i42] & (~(255 << i43))) | (j22 << i43);
                            jArr[i42] = j23;
                            jArr[(((iM2041h3 - 7) & i39) + (i39 & 7)) >> 3] = j23;
                            objArr6[iM2041h3] = obj4;
                            objArr7[iM2041h3] = objArr5[i40];
                        } else {
                            jArr = jArr5;
                        }
                        i40++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM2041h = m2041h(i12);
                }
                this.f3561e++;
                int i44 = this.f3512f;
                long[] jArr6 = this.f3557a;
                int i45 = iM2041h >> 3;
                long j24 = jArr6[i45];
                int i46 = (iM2041h & 7) << 3;
                this.f3512f = i44 - (((j24 >> i46) & j10) == j12 ? 1 : 0);
                int i47 = this.f3560d;
                long j25 = (j24 & (~(j10 << i46))) | (j11 << i46);
                jArr6[i45] = j25;
                jArr6[(((iM2041h - 7) & i47) + (i47 & 7)) >> 3] = j25;
                return ~iM2041h;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
            i10 = i21;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2043j(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3560d = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
            int i11 = iMax >> 3;
            long j10 = 255 << ((iMax & 7) << 3);
            jArr[i11] = (jArr[i11] & (~j10)) | j10;
        }
        this.f3557a = jArr;
        this.f3512f = C1195W.m2075a(this.f3560d) - this.f3561e;
        Object[] objArr = C1476a.f4547c;
        this.f3558b = iMax == 0 ? objArr : new Object[iMax];
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        this.f3559c = objArr;
    }

    /* JADX INFO: renamed from: k */
    public final V m2044k(K k10) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (k10 != null ? k10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f3560d;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f3557a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (C19981l.m26521c(this.f3558b[iNumberOfTrailingZeros], k10)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i10 += 8;
            i14 = i15 + i10;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return m2045l(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final V m2045l(int i10) {
        this.f3561e--;
        long[] jArr = this.f3557a;
        int i11 = this.f3560d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f3558b[i10] = null;
        Object[] objArr = this.f3559c;
        V v9 = (V) objArr[i10];
        objArr[i10] = null;
        return v9;
    }

    /* JADX INFO: renamed from: m */
    public final void m2046m(K k10, V v9) {
        int iM2042i = m2042i(k10);
        if (iM2042i < 0) {
            iM2042i = ~iM2042i;
        }
        this.f3558b[iM2042i] = k10;
        this.f3559c[iM2042i] = v9;
    }

    public C1184K(int i10) {
        if (i10 >= 0) {
            m2043j(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    public /* synthetic */ C1184K(Object obj) {
        this(6);
    }
}
