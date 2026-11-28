package F;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L<E> extends X<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3504e;

    public L() {
        this((Object) null);
    }

    public final boolean d(E e10) {
        int i10 = this.f3557d;
        this.f3555b[f(e10)] = e10;
        return this.f3557d != i10;
    }

    public final void e() {
        this.f3557d = 0;
        long[] jArr = this.f3554a;
        if (jArr != W.f3552a) {
            C5335f0.x(jArr, -9187201950435737472L);
            long[] jArr2 = this.f3554a;
            int i10 = this.f3556c;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        C5335f0.v(this.f3555b, null, 0, this.f3556c);
        this.f3504e = W.a(this.f3556c) - this.f3557d;
    }

    public final int f(E e10) {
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
        int i14 = this.f3556c;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr2 = this.f3554a;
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
                if (kotlin.jvm.internal.l.c(this.f3555b[iNumberOfTrailingZeros], e10)) {
                    return iNumberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i10 = i20;
            }
            int i21 = i10;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int iG = g(i12);
                long j17 = 255;
                if (this.f3504e != 0 || ((this.f3554a[iG >> 3] >> ((iG & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                } else {
                    int i22 = this.f3556c;
                    if (i22 > 8) {
                        int i23 = 8;
                        if (Long.compareUnsigned(((long) this.f3557d) * 32, ((long) i22) * 25) <= 0) {
                            long[] jArr3 = this.f3554a;
                            int i24 = this.f3556c;
                            Object[] objArr2 = this.f3555b;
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
                            int iU = p042bi.n.U(jArr3);
                            int i28 = iU - 1;
                            long j20 = 72057594037927935L;
                            jArr3[i28] = (jArr3[i28] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iU] = jArr3[0];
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
                                    int iG2 = g(i33);
                                    int i34 = i33 & i24;
                                    if (((iG2 - i34) & i24) / i27 == ((i29 - i34) & i24) / i27) {
                                        long j22 = j20;
                                        jArr3[i30] = (((long) (i32 & 127)) << i31) | ((~(j10 << i31)) & jArr3[i30]);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j22) | Long.MIN_VALUE;
                                        i29++;
                                        j20 = j22;
                                    } else {
                                        long j23 = j20;
                                        int i35 = iG2 >> 3;
                                        long j24 = jArr3[i35];
                                        int i36 = (iG2 & 7) << 3;
                                        if (((j24 >> i36) & j10) == 128) {
                                            objArr = objArr2;
                                            jArr3[i35] = ((~(j10 << i36)) & j24) | (((long) (i32 & 127)) << i36);
                                            jArr3[i30] = (jArr3[i30] & (~(j10 << i31))) | (128 << i31);
                                            objArr[iG2] = objArr[i29];
                                            objArr[i29] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i35] = (((long) (i32 & 127)) << i36) | ((~(j10 << i36)) & j24);
                                            Object obj2 = objArr[iG2];
                                            objArr[iG2] = objArr[i29];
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
                            this.f3504e = W.a(this.f3556c) - this.f3557d;
                        }
                        iG = g(i12);
                    }
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                    int iC = W.c(this.f3556c);
                    long[] jArr4 = this.f3554a;
                    Object[] objArr3 = this.f3555b;
                    int i37 = this.f3556c;
                    h(iC);
                    long[] jArr5 = this.f3554a;
                    Object[] objArr4 = this.f3555b;
                    int i38 = this.f3556c;
                    int i39 = 0;
                    while (i39 < i37) {
                        if (((jArr4[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < 128) {
                            Object obj3 = objArr3[i39];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i21;
                            int i40 = iHashCode3 ^ (iHashCode3 << 16);
                            int iG3 = g(i40 >>> 7);
                            long j25 = i40 & 127;
                            int i41 = iG3 >> 3;
                            int i42 = (iG3 & 7) << 3;
                            jArr = jArr5;
                            long j26 = (jArr5[i41] & (~(255 << i42))) | (j25 << i42);
                            jArr[i41] = j26;
                            jArr[(((iG3 - 7) & i38) + (i38 & 7)) >> 3] = j26;
                            objArr4[iG3] = obj3;
                        } else {
                            jArr = jArr5;
                        }
                        i39++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iG = g(i12);
                }
                this.f3557d++;
                int i43 = this.f3504e;
                long[] jArr6 = this.f3554a;
                int i44 = iG >> 3;
                long j27 = jArr6[i44];
                int i45 = (iG & 7) << 3;
                this.f3504e = i43 - (((j27 >> i45) & j10) == j12 ? 1 : 0);
                int i46 = this.f3556c;
                long j28 = (j27 & (~(j10 << i45))) | (j11 << i45);
                jArr6[i44] = j28;
                jArr6[(((iG - 7) & i46) + (i46 & 7)) >> 3] = j28;
                return iG;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
            i10 = i21;
        }
    }

    public final int g(int i10) {
        int i11 = this.f3556c;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f3554a;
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

    public final void h(int i10) {
        long[] jArr;
        int iMax = i10 > 0 ? Math.max(7, W.d(i10)) : 0;
        this.f3556c = iMax;
        if (iMax == 0) {
            jArr = W.f3552a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            C5335f0.x(jArr, -9187201950435737472L);
        }
        this.f3554a = jArr;
        int i11 = iMax >> 3;
        long j10 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f3504e = W.a(this.f3556c) - this.f3557d;
        this.f3555b = iMax == 0 ? G.a.f4527c : new Object[iMax];
    }

    public final void i(E e10) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f3556c;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f3554a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (kotlin.jvm.internal.l.c(this.f3555b[iNumberOfTrailingZeros], e10)) {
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
            m(iNumberOfTrailingZeros);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(X<E> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        Object[] objArr = elements.f3555b;
        long[] jArr = elements.f3554a;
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
                        k(objArr[(i10 << 3) + i12]);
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

    public final void k(E e10) {
        this.f3555b[f(e10)] = e10;
    }

    public final boolean l(E e10) {
        int iNumberOfTrailingZeros;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f3556c;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f3554a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (kotlin.jvm.internal.l.c(this.f3555b[iNumberOfTrailingZeros], e10)) {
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
            m(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final void m(int i10) {
        this.f3557d--;
        long[] jArr = this.f3554a;
        int i11 = this.f3556c;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f3555b[i10] = null;
    }

    public L(int i10) {
        if (i10 >= 0) {
            h(W.e(i10));
        } else {
            E.a.l("Capacity must be a positive value.");
            throw null;
        }
    }

    public /* synthetic */ L(Object obj) {
        this(6);
    }
}
