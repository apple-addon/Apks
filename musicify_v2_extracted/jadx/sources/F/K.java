package F;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<K, V> extends V<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3503f;

    public K() {
        this((Object) null);
    }

    public final void g() {
        this.f3551e = 0;
        long[] jArr = this.f3547a;
        if (jArr != W.f3552a) {
            C5335f0.x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3547a;
            int i10 = this.f3550d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C5335f0.v(this.f3549c, null, 0, this.f3550d);
        C5335f0.v(this.f3548b, null, 0, this.f3550d);
        this.f3503f = W.a(this.f3550d) - this.f3551e;
    }

    public final int h(int i10) {
        int i11 = this.f3550d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3547a;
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

    public final int i(K k10) {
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
        int i14 = this.f3550d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr2 = this.f3547a;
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
                if (kotlin.jvm.internal.l.c(this.f3548b[iNumberOfTrailingZeros], k10)) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i10 = i20;
            }
            int i21 = i10;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int iH = h(i12);
                long j17 = 255;
                if (this.f3503f != 0 || ((this.f3547a[iH >> 3] >> ((iH & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                } else {
                    int i22 = this.f3550d;
                    if (i22 > 8) {
                        int i23 = 8;
                        if (Long.compareUnsigned(((long) this.f3551e) * 32, ((long) i22) * 25) <= 0) {
                            long[] jArr3 = this.f3547a;
                            int i24 = this.f3550d;
                            Object[] objArr2 = this.f3548b;
                            Object[] objArr3 = this.f3549c;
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
                            int iU = p042bi.n.U(jArr3);
                            int i28 = iU - 1;
                            jArr3[i28] = (jArr3[i28] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iU] = jArr3[0];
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
                                    int iH2 = h(i33);
                                    int i34 = i33 & i24;
                                    if (((iH2 - i34) & i24) / i27 == ((i29 - i34) & i24) / i27) {
                                        jArr3[i30] = (((long) (i32 & 127)) << i31) | (jArr3[i30] & (~(j10 << i31)));
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i29++;
                                        i27 = i27;
                                    } else {
                                        int i35 = i27;
                                        int i36 = iH2 >> 3;
                                        long j21 = jArr3[i36];
                                        int i37 = (iH2 & 7) << 3;
                                        if (((j21 >> i37) & j10) == 128) {
                                            objArr = objArr2;
                                            jArr3[i36] = ((~(j10 << i37)) & j21) | (((long) (i32 & 127)) << i37);
                                            jArr3[i30] = (jArr3[i30] & (~(j10 << i31))) | (128 << i31);
                                            objArr[iH2] = objArr[i29];
                                            objArr[i29] = null;
                                            objArr3[iH2] = objArr3[i29];
                                            objArr3[i29] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i36] = (((long) (i32 & 127)) << i37) | ((~(j10 << i37)) & j21);
                                            Object obj2 = objArr[iH2];
                                            objArr[iH2] = objArr[i29];
                                            objArr[i29] = obj2;
                                            Object obj3 = objArr3[iH2];
                                            objArr3[iH2] = objArr3[i29];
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
                            this.f3503f = W.a(this.f3550d) - this.f3551e;
                        }
                        iH = h(i12);
                    }
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                    int iC = W.c(this.f3550d);
                    long[] jArr4 = this.f3547a;
                    Object[] objArr4 = this.f3548b;
                    Object[] objArr5 = this.f3549c;
                    int i38 = this.f3550d;
                    j(iC);
                    long[] jArr5 = this.f3547a;
                    Object[] objArr6 = this.f3548b;
                    Object[] objArr7 = this.f3549c;
                    int i39 = this.f3550d;
                    int i40 = 0;
                    while (i40 < i38) {
                        if (((jArr4[i40 >> 3] >> ((i40 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr4[i40];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i21;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int iH3 = h(i41 >>> 7);
                            jArr = jArr5;
                            long j22 = i41 & 127;
                            int i42 = iH3 >> 3;
                            int i43 = (iH3 & 7) << 3;
                            long j23 = (jArr[i42] & (~(255 << i43))) | (j22 << i43);
                            jArr[i42] = j23;
                            jArr[(((iH3 - 7) & i39) + (i39 & 7)) >> 3] = j23;
                            objArr6[iH3] = obj4;
                            objArr7[iH3] = objArr5[i40];
                        } else {
                            jArr = jArr5;
                        }
                        i40++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iH = h(i12);
                }
                this.f3551e++;
                int i44 = this.f3503f;
                long[] jArr6 = this.f3547a;
                int i45 = iH >> 3;
                long j24 = jArr6[i45];
                int i46 = (iH & 7) << 3;
                this.f3503f = i44 - (((j24 >> i46) & j10) == j12 ? 1 : 0);
                int i47 = this.f3550d;
                long j25 = (j24 & (~(j10 << i46))) | (j11 << i46);
                jArr6[i45] = j25;
                jArr6[(((iH - 7) & i47) + (i47 & 7)) >> 3] = j25;
                return ~iH;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
            i10 = i21;
        }
    }

    public final void j(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, W.d(i10)) : 0;
        this.f3550d = iMax;
        if (iMax == 0) {
            jArr = W.f3552a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C5335f0.x(jArr, -9187201950435737472L);
            int i11 = iMax >> 3;
            long j10 = 255 << ((iMax & 7) << 3);
            jArr[i11] = (jArr[i11] & (~j10)) | j10;
        }
        this.f3547a = jArr;
        this.f3503f = W.a(this.f3550d) - this.f3551e;
        Object[] objArr = G.a.f4527c;
        this.f3548b = iMax == 0 ? objArr : new Object[iMax];
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        this.f3549c = objArr;
    }

    public final V k(K k10) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (k10 != null ? k10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f3550d;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f3547a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (kotlin.jvm.internal.l.c(this.f3548b[iNumberOfTrailingZeros], k10)) {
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
            return l(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final V l(int i10) {
        this.f3551e--;
        long[] jArr = this.f3547a;
        int i11 = this.f3550d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f3548b[i10] = null;
        Object[] objArr = this.f3549c;
        V v9 = (V) objArr[i10];
        objArr[i10] = null;
        return v9;
    }

    public final void m(K k10, V v9) {
        int i10 = i(k10);
        if (i10 < 0) {
            i10 = ~i10;
        }
        this.f3548b[i10] = k10;
        this.f3549c[i10] = v9;
    }

    public K(int i10) {
        if (i10 >= 0) {
            j(W.e(i10));
        } else {
            E.a.l("Capacity must be a positive value.");
            throw null;
        }
    }

    public /* synthetic */ K(Object obj) {
        this(6);
    }
}
