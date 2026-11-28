package p108F;

import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p129G.C1476a;

/* JADX INFO: renamed from: F.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1182I<E> extends AbstractC1191S<E> {

    /* JADX INFO: renamed from: h */
    public int f3499h;

    public C1182I(int i10) {
        if (i10 >= 0) {
            m2036f(C1195W.m2079e(i10));
        } else {
            C0911a.m1579l("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2032b(E e10) {
        int i10 = this.f3547g;
        int iM2034d = m2034d(e10);
        this.f3542b[iM2034d] = e10;
        long[] jArr = this.f3543c;
        int i11 = this.f3544d;
        jArr[iM2034d] = (((long) i11) & 2147483647L) | 4611686016279904256L;
        if (i11 != Integer.MAX_VALUE) {
            jArr[i11] = ((((long) iM2034d) & 2147483647L) << 31) | (jArr[i11] & (-4611686016279904257L));
        }
        this.f3544d = iM2034d;
        if (this.f3545e == Integer.MAX_VALUE) {
            this.f3545e = iM2034d;
        }
        return this.f3547g != i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m2033c() {
        this.f3547g = 0;
        long[] jArr = this.f3541a;
        if (jArr != C1195W.f3562a) {
            C20236f0.m26742x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3541a;
            int i10 = this.f3546f;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C20236f0.m26740v(this.f3542b, null, 0, this.f3546f);
        C20236f0.m26742x(this.f3543c, 4611686018427387903L);
        this.f3544d = Log.LOG_LEVEL_OFF;
        this.f3545e = Log.LOG_LEVEL_OFF;
        this.f3499h = C1195W.m2075a(this.f3546f) - this.f3547g;
    }

    /* JADX INFO: renamed from: d */
    public final int m2034d(E e10) {
        int i10;
        long j10;
        long j11;
        long j12;
        char c10;
        long[] jArr;
        int i11 = -862048943;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.f3546f;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr2 = this.f3541a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            long j13 = ((jArr2[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr2[i18] >>> i19);
            long j14 = i14;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (j15 - 72340172838076673L) & (~j15) & (-9187201950435737472L);
            while (j16 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j16) >> 3) + i16) & i15;
                int i20 = i11;
                if (C19981l.m26521c(this.f3542b[iNumberOfTrailingZeros], e10)) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i11 = i20;
            }
            int i21 = i11;
            if ((j13 & ((~j13) << 6) & (-9187201950435737472L)) != 0) {
                int iM2035e = m2035e(i13);
                long j17 = 255;
                if (this.f3499h != 0 || ((this.f3541a[iM2035e >> 3] >> ((iM2035e & 7) << 3)) & 255) == 254) {
                    i10 = 0;
                    j10 = j14;
                    j11 = 255;
                    j12 = 128;
                } else {
                    int i22 = this.f3546f;
                    if (i22 > 8) {
                        c10 = 31;
                        j12 = 128;
                        if (Long.compareUnsigned(((long) this.f3547g) * 32, ((long) i22) * 25) <= 0) {
                            long[] jArr3 = this.f3541a;
                            if (jArr3 == null) {
                                i10 = 0;
                                j10 = j14;
                                j11 = 255;
                            } else {
                                int i23 = this.f3546f;
                                Object[] objArr = this.f3542b;
                                long[] jArr4 = this.f3543c;
                                long[] jArr5 = new long[i23];
                                Arrays.fill(jArr5, 0, i23, 9223372034707292159L);
                                i10 = 0;
                                int i24 = (i23 + 7) >> 3;
                                int i25 = 0;
                                while (i25 < i24) {
                                    long j18 = j17;
                                    long j19 = jArr3[i25] & (-9187201950435737472L);
                                    int i26 = i25;
                                    jArr3[i26] = ((~j19) + (j19 >>> 7)) & (-72340172838076674L);
                                    i25 = i26 + 1;
                                    j17 = j18;
                                }
                                j11 = j17;
                                int length = jArr3.length;
                                int i27 = length - 1;
                                int i28 = length - 2;
                                jArr3[i28] = (jArr3[i28] & 72057594037927935L) | (-72057594037927936L);
                                jArr3[i27] = jArr3[0];
                                int i29 = 0;
                                while (i29 != i23) {
                                    int i30 = i29 >> 3;
                                    int i31 = (i29 & 7) << 3;
                                    long j20 = (jArr3[i30] >> i31) & j11;
                                    if (j20 != 128 && j20 == 254) {
                                        Object obj = objArr[i29];
                                        int iHashCode2 = (obj != null ? obj.hashCode() : 0) * i21;
                                        int i32 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i33 = i32 >>> 7;
                                        int iM2035e2 = m2035e(i33);
                                        int i34 = i33 & i23;
                                        if (((iM2035e2 - i34) & i23) / 8 == ((i29 - i34) & i23) / 8) {
                                            int i35 = i23;
                                            Object[] objArr2 = objArr;
                                            jArr3[i30] = (jArr3[i30] & (~(j11 << i31))) | (((long) (i32 & 127)) << i31);
                                            if (jArr5[i29] == 9223372034707292159L) {
                                                long j21 = i29;
                                                jArr5[i29] = j21 | (j21 << 32);
                                            }
                                            jArr3[jArr3.length - 1] = jArr3[0];
                                            i29++;
                                            i23 = i35;
                                            objArr = objArr2;
                                        } else {
                                            int i36 = i23;
                                            Object[] objArr3 = objArr;
                                            int i37 = iM2035e2 >> 3;
                                            long j22 = jArr3[i37];
                                            int i38 = (iM2035e2 & 7) << 3;
                                            if (((j22 >> i38) & j11) == 128) {
                                                jArr3[i37] = (j22 & (~(j11 << i38))) | (((long) (i32 & 127)) << i38);
                                                jArr3[i30] = (jArr3[i30] & (~(j11 << i31))) | (128 << i31);
                                                objArr3[iM2035e2] = objArr3[i29];
                                                objArr3[i29] = null;
                                                jArr4[iM2035e2] = jArr4[i29];
                                                jArr4[i29] = 4611686018427387903L;
                                                int i39 = (int) ((jArr5[i29] >> 32) & 4294967295L);
                                                int i40 = Log.LOG_LEVEL_OFF;
                                                if (i39 != Integer.MAX_VALUE) {
                                                    jArr5[i39] = ((long) iM2035e2) | (jArr5[i39] & (-4294967296L));
                                                    jArr5[i29] = (jArr5[i29] & 4294967295L) | (-4294967296L);
                                                    i40 = Log.LOG_LEVEL_OFF;
                                                } else {
                                                    jArr5[i29] = (((long) Log.LOG_LEVEL_OFF) << 32) | ((long) iM2035e2);
                                                }
                                                jArr5[iM2035e2] = (((long) i29) << 32) | ((long) i40);
                                            } else {
                                                j14 = j14;
                                                jArr3[i37] = (((long) (i32 & 127)) << i38) | (j22 & (~(j11 << i38)));
                                                Object obj2 = objArr3[iM2035e2];
                                                objArr3[iM2035e2] = objArr3[i29];
                                                objArr3[i29] = obj2;
                                                long j23 = jArr4[iM2035e2];
                                                jArr4[iM2035e2] = jArr4[i29];
                                                jArr4[i29] = j23;
                                                int i41 = (int) ((jArr5[i29] >> 32) & 4294967295L);
                                                if (i41 != Integer.MAX_VALUE) {
                                                    long j24 = iM2035e2;
                                                    jArr5[i41] = (jArr5[i41] & (-4294967296L)) | j24;
                                                    jArr5[i29] = (jArr5[i29] & 4294967295L) | (j24 << 32);
                                                } else {
                                                    long j25 = iM2035e2;
                                                    jArr5[i29] = j25 | (j25 << 32);
                                                    i41 = i29;
                                                }
                                                jArr5[iM2035e2] = (((long) i41) << 32) | ((long) i29);
                                                i29--;
                                            }
                                            jArr3[jArr3.length - 1] = jArr3[0];
                                            i29++;
                                            i23 = i36;
                                            objArr = objArr3;
                                            j14 = j14;
                                        }
                                    } else {
                                        i29++;
                                    }
                                }
                                j10 = j14;
                                this.f3499h = C1195W.m2075a(this.f3546f) - this.f3547g;
                                long[] jArr6 = this.f3543c;
                                int length2 = jArr6.length;
                                for (int i42 = 0; i42 < length2; i42++) {
                                    long j26 = jArr6[i42];
                                    int i43 = (int) ((j26 >> 31) & 2147483647L);
                                    int i44 = (int) (j26 & 2147483647L);
                                    jArr6[i42] = (((j26 & (-4611686018427387904L)) | ((long) (i43 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr5[i43] & 4294967295L)))) << 31) | ((long) (i44 == Integer.MAX_VALUE ? Log.LOG_LEVEL_OFF : (int) (jArr5[i44] & 4294967295L)));
                                }
                                int i45 = this.f3544d;
                                if (i45 != Integer.MAX_VALUE) {
                                    this.f3544d = (int) (jArr5[i45] & 4294967295L);
                                }
                                int i46 = this.f3545e;
                                if (i46 != Integer.MAX_VALUE) {
                                    this.f3545e = (int) (jArr5[i46] & 4294967295L);
                                }
                            }
                        }
                        iM2035e = m2035e(i13);
                    } else {
                        c10 = 31;
                        j12 = 128;
                    }
                    i10 = 0;
                    j10 = j14;
                    j11 = 255;
                    int iM2077c = C1195W.m2077c(this.f3546f);
                    long[] jArr7 = this.f3541a;
                    Object[] objArr4 = this.f3542b;
                    long[] jArr8 = this.f3543c;
                    int i47 = this.f3546f;
                    int[] iArr = new int[i47];
                    m2036f(iM2077c);
                    long[] jArr9 = this.f3541a;
                    Object[] objArr5 = this.f3542b;
                    long[] jArr10 = this.f3543c;
                    int i48 = this.f3546f;
                    int i49 = 0;
                    while (i49 < i47) {
                        if (((jArr7[i49 >> 3] >> ((i49 & 7) << 3)) & 255) < j12) {
                            Object obj3 = objArr4[i49];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i21;
                            int i50 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM2035e3 = m2035e(i50 >>> 7);
                            jArr = jArr9;
                            long j27 = i50 & 127;
                            int i51 = iM2035e3 >> 3;
                            int i52 = (iM2035e3 & 7) << 3;
                            long j28 = (jArr[i51] & (~(255 << i52))) | (j27 << i52);
                            jArr[i51] = j28;
                            jArr[(((iM2035e3 - 7) & i48) + (i48 & 7)) >> 3] = j28;
                            objArr5[iM2035e3] = obj3;
                            jArr10[iM2035e3] = jArr8[i49];
                            iArr[i49] = iM2035e3;
                        } else {
                            jArr = jArr9;
                        }
                        i49++;
                        jArr7 = jArr7;
                        jArr9 = jArr;
                    }
                    long[] jArr11 = this.f3543c;
                    int length3 = jArr11.length;
                    for (int i53 = 0; i53 < length3; i53++) {
                        long j29 = jArr11[i53];
                        int i54 = (int) ((j29 >> c10) & 2147483647L);
                        int i55 = (int) (j29 & 2147483647L);
                        jArr11[i53] = (((j29 & (-4611686018427387904L)) | ((long) (i54 == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[i54]))) << c10) | ((long) (i55 == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[i55]));
                    }
                    int i56 = this.f3544d;
                    if (i56 != Integer.MAX_VALUE) {
                        this.f3544d = iArr[i56];
                    }
                    int i57 = this.f3545e;
                    if (i57 != Integer.MAX_VALUE) {
                        this.f3545e = iArr[i57];
                    }
                    iM2035e = m2035e(i13);
                }
                this.f3547g++;
                int i58 = this.f3499h;
                long[] jArr12 = this.f3541a;
                int i59 = iM2035e >> 3;
                long j30 = jArr12[i59];
                int i60 = (iM2035e & 7) << 3;
                if (((j30 >> i60) & j11) == j12) {
                    i10 = 1;
                }
                this.f3499h = i58 - i10;
                int i61 = this.f3546f;
                long j31 = (j30 & (~(j11 << i60))) | (j10 << i60);
                jArr12[i59] = j31;
                jArr12[(((iM2035e - 7) & i61) + (i61 & 7)) >> 3] = j31;
                return iM2035e;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i11 = i21;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m2035e(int i10) {
        int i11 = this.f3546f;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3541a;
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
    public final void m2036f(int i10) {
        long[] jArr;
        long[] jArr2;
        int iMax = i10 > 0 ? Math.max(7, C1195W.m2078d(i10)) : 0;
        this.f3546f = iMax;
        if (iMax == 0) {
            jArr = C1195W.f3562a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C20236f0.m26742x(jArr, -9187201950435737472L);
        }
        this.f3541a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3499h = C1195W.m2075a(this.f3546f) - this.f3547g;
        this.f3542b = iMax == 0 ? C1476a.f4547c : new Object[iMax];
        if (iMax == 0) {
            jArr2 = C1200a0.f3593a;
        } else {
            jArr2 = new long[iMax];
            C20236f0.m26742x(jArr2, 4611686018427387903L);
        }
        this.f3543c = jArr2;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2037g(E e10) {
        int iNumberOfTrailingZeros;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f3546f;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f3541a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (C19981l.m26521c(this.f3542b[iNumberOfTrailingZeros], e10)) {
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
            m2038h(iNumberOfTrailingZeros);
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public final void m2038h(int i10) {
        this.f3547g--;
        long[] jArr = this.f3541a;
        int i11 = this.f3546f;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f3542b[i10] = null;
        long[] jArr2 = this.f3543c;
        long j11 = jArr2[i10];
        int i14 = (int) ((j11 >> 31) & 2147483647L);
        int i15 = (int) (j11 & 2147483647L);
        if (i14 != Integer.MAX_VALUE) {
            jArr2[i14] = (jArr2[i14] & (-2147483648L)) | (((long) i15) & 2147483647L);
        } else {
            this.f3544d = i15;
        }
        if (i15 != Integer.MAX_VALUE) {
            jArr2[i15] = ((((long) i14) & 2147483647L) << 31) | (jArr2[i15] & (-4611686016279904257L));
        } else {
            this.f3545e = i14;
        }
        jArr2[i10] = 4611686018427387903L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[LOOP:0: B:5:0x0016->B:17:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[EDGE_INSN: B:24:0x0057->B:18:0x0057 BREAK  A[LOOP:0: B:5:0x0016->B:17:0x0054], SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final boolean m2039i(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        Object[] objArr = this.f3542b;
        int i10 = this.f3547g;
        long[] jArr = this.f3541a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!C10083v.m14436T(elements, objArr[i14])) {
                                m2038h(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return i10 != this.f3547g;
    }
}
