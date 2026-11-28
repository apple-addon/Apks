package U;

import H.e1;
import I.InterfaceC1274y;
import K.X0;
import K.a1;
import S.C2057e;
import S.T0;
import Sb.C2156a3;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: U.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2403c {
    /* JADX WARN: Code duplicated, block: B:101:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    public static final void a(O0.i iVar, L l, T0 t9, C2057e.m mVar, O0.e.a aVar, O.C c10, boolean z10, X0 x10, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        L lA;
        T0 t10;
        int i13;
        C2057e.m mVar2;
        int i14;
        O0.e.a aVar2;
        int i15;
        int i16;
        p308oi.l lVar2;
        boolean z11;
        C6994q c6994q;
        final X0 x11;
        final O0.i iVar3;
        final L l10;
        final T0 t11;
        final C2057e.m mVar3;
        final O0.e.a aVar3;
        final O.C c11;
        final boolean z12;
        S0 s0A0;
        O0.i iVar4;
        T0 t12;
        InterfaceC1274y interfaceC1274yA;
        boolean zO;
        Object objA;
        O0.i iVar5;
        O.C c12;
        X0 x0A;
        int i17;
        boolean z13;
        T0 t13;
        int i18;
        int i19;
        C6994q c6994qI = interfaceC6988n.i(53695811);
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                lA = l;
                int i21 = c6994qI.O(lA) ? 32 : 16;
                i12 |= i21;
            } else {
                lA = l;
            }
            i12 |= i21;
        } else {
            lA = l;
        }
        int i22 = i11 & 4;
        if (i22 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                t10 = t9;
                i12 |= c6994qI.O(t10) ? 256 : 128;
            }
            i13 = i12 | 3072;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    mVar2 = mVar;
                    if (c6994qI.O(mVar2)) {
                        i19 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i13 |= i19;
                } else {
                    mVar2 = mVar;
                }
                i19 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                i13 |= i19;
            } else {
                mVar2 = mVar;
            }
            i14 = i11 & 32;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    aVar2 = aVar;
                    if (c6994qI.O(aVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i15;
                }
                if ((1572864 & i10) == 0) {
                    i13 |= 524288;
                }
                i16 = 12582912 | i13;
                if ((100663296 & i10) == 0) {
                    i16 = 46137344 | i13;
                }
                if ((805306368 & i10) == 0) {
                    lVar2 = lVar;
                    if (c6994qI.C(lVar2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                } else {
                    lVar2 = lVar;
                }
                if ((306783379 & i16) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i20 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if ((i11 & 2) != 0) {
                            i16 &= -113;
                            lA = O.a(0, c6994qI, 3);
                        }
                        if (i22 != 0) {
                            float f10 = 0;
                            t12 = new T0(f10, f10, f10, f10);
                        } else {
                            t12 = t10;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            mVar2 = C2057e.f18733c;
                        }
                        if (i14 != 0) {
                            aVar2 = O0.c.a.f14350m;
                        }
                        interfaceC1274yA = e1.a(c6994qI);
                        zO = c6994qI.O(interfaceC1274yA);
                        objA = c6994qI.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            objA = new O.C(interfaceC1274yA);
                            c6994qI.t(objA);
                        }
                        O.C c13 = (O.C) objA;
                        int i23 = i16 & (-238551041);
                        iVar5 = iVar4;
                        c12 = c13;
                        x0A = a1.a(c6994qI);
                        i17 = i23;
                        z13 = true;
                        t13 = t12;
                    } else {
                        c6994qI.I();
                        if ((i11 & 2) != 0) {
                            i16 &= -113;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                        }
                        i17 = i16 & (-238551041);
                        c12 = c10;
                        z13 = z10;
                        x0A = x10;
                        iVar5 = iVar2;
                        t13 = t10;
                    }
                    L l11 = lA;
                    C2057e.m mVar4 = mVar2;
                    O0.e.a aVar4 = aVar2;
                    c6994qI.Z();
                    c6994q = c6994qI;
                    v.a(iVar5, l11, t13, true, c12, z13, x0A, aVar4, mVar4, null, null, lVar2, c6994q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
                    iVar3 = iVar5;
                    l10 = l11;
                    t11 = t13;
                    c11 = c12;
                    z12 = z13;
                    x11 = x0A;
                    aVar3 = aVar4;
                    mVar3 = mVar4;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    x11 = x10;
                    iVar3 = iVar2;
                    l10 = lA;
                    t11 = t10;
                    mVar3 = mVar2;
                    aVar3 = aVar2;
                    c11 = c10;
                    z12 = z10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: U.b
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            p308oi.l lVar3 = lVar;
                            C2403c.a(iVar3, l10, t11, mVar3, aVar3, c11, z12, x11, lVar3, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 |= 196608;
            aVar2 = aVar;
            if ((1572864 & i10) == 0) {
                i13 |= 524288;
            }
            i16 = 12582912 | i13;
            if ((100663296 & i10) == 0) {
                i16 = 46137344 | i13;
            }
            if ((805306368 & i10) == 0) {
                lVar2 = lVar;
                if (c6994qI.C(lVar2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            } else {
                lVar2 = lVar;
            }
            if ((306783379 & i16) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        lA = O.a(0, c6994qI, 3);
                    }
                    if (i22 != 0) {
                        float f11 = 0;
                        t12 = new T0(f11, f11, f11, f11);
                    } else {
                        t12 = t10;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C2057e.f18733c;
                    }
                    if (i14 != 0) {
                        aVar2 = O0.c.a.f14350m;
                    }
                    interfaceC1274yA = e1.a(c6994qI);
                    zO = c6994qI.O(interfaceC1274yA);
                    objA = c6994qI.A();
                    if (zO) {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    } else {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    }
                    O.C c14 = (O.C) objA;
                    int i24 = i16 & (-238551041);
                    iVar5 = iVar4;
                    c12 = c14;
                    x0A = a1.a(c6994qI);
                    i17 = i24;
                    z13 = true;
                    t13 = t12;
                } else {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        lA = O.a(0, c6994qI, 3);
                    }
                    if (i22 != 0) {
                        float f12 = 0;
                        t12 = new T0(f12, f12, f12, f12);
                    } else {
                        t12 = t10;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C2057e.f18733c;
                    }
                    if (i14 != 0) {
                        aVar2 = O0.c.a.f14350m;
                    }
                    interfaceC1274yA = e1.a(c6994qI);
                    zO = c6994qI.O(interfaceC1274yA);
                    objA = c6994qI.A();
                    if (zO) {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    } else {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    }
                    O.C c15 = (O.C) objA;
                    int i25 = i16 & (-238551041);
                    iVar5 = iVar4;
                    c12 = c15;
                    x0A = a1.a(c6994qI);
                    i17 = i25;
                    z13 = true;
                    t13 = t12;
                }
                L l12 = lA;
                C2057e.m mVar5 = mVar2;
                O0.e.a aVar5 = aVar2;
                c6994qI.Z();
                c6994q = c6994qI;
                v.a(iVar5, l12, t13, true, c12, z13, x0A, aVar5, mVar5, null, null, lVar2, c6994q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
                iVar3 = iVar5;
                l10 = l12;
                t11 = t13;
                c11 = c12;
                z12 = z13;
                x11 = x0A;
                aVar3 = aVar5;
                mVar3 = mVar5;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                x11 = x10;
                iVar3 = iVar2;
                l10 = lA;
                t11 = t10;
                mVar3 = mVar2;
                aVar3 = aVar2;
                c11 = c10;
                z12 = z10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: U.b
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.l lVar3 = lVar;
                        C2403c.a(iVar3, l10, t11, mVar3, aVar3, c11, z12, x11, lVar3, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        t10 = t9;
        i13 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                mVar2 = mVar;
                if (c6994qI.O(mVar2)) {
                    i19 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i13 |= i19;
            } else {
                mVar2 = mVar;
            }
            i19 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            i13 |= i19;
        } else {
            mVar2 = mVar;
        }
        i14 = i11 & 32;
        if (i14 != 0) {
            if ((196608 & i10) == 0) {
                aVar2 = aVar;
                if (c6994qI.O(aVar2)) {
                    i15 = 131072;
                } else {
                    i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((1572864 & i10) == 0) {
                i13 |= 524288;
            }
            i16 = 12582912 | i13;
            if ((100663296 & i10) == 0) {
                i16 = 46137344 | i13;
            }
            if ((805306368 & i10) == 0) {
                lVar2 = lVar;
                if (c6994qI.C(lVar2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            } else {
                lVar2 = lVar;
            }
            if ((306783379 & i16) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        lA = O.a(0, c6994qI, 3);
                    }
                    if (i22 != 0) {
                        float f13 = 0;
                        t12 = new T0(f13, f13, f13, f13);
                    } else {
                        t12 = t10;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C2057e.f18733c;
                    }
                    if (i14 != 0) {
                        aVar2 = O0.c.a.f14350m;
                    }
                    interfaceC1274yA = e1.a(c6994qI);
                    zO = c6994qI.O(interfaceC1274yA);
                    objA = c6994qI.A();
                    if (zO) {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    } else {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    }
                    O.C c16 = (O.C) objA;
                    int i26 = i16 & (-238551041);
                    iVar5 = iVar4;
                    c12 = c16;
                    x0A = a1.a(c6994qI);
                    i17 = i26;
                    z13 = true;
                    t13 = t12;
                } else {
                    if (i20 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        lA = O.a(0, c6994qI, 3);
                    }
                    if (i22 != 0) {
                        float f14 = 0;
                        t12 = new T0(f14, f14, f14, f14);
                    } else {
                        t12 = t10;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C2057e.f18733c;
                    }
                    if (i14 != 0) {
                        aVar2 = O0.c.a.f14350m;
                    }
                    interfaceC1274yA = e1.a(c6994qI);
                    zO = c6994qI.O(interfaceC1274yA);
                    objA = c6994qI.A();
                    if (zO) {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    } else {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    }
                    O.C c17 = (O.C) objA;
                    int i27 = i16 & (-238551041);
                    iVar5 = iVar4;
                    c12 = c17;
                    x0A = a1.a(c6994qI);
                    i17 = i27;
                    z13 = true;
                    t13 = t12;
                }
                L l13 = lA;
                C2057e.m mVar6 = mVar2;
                O0.e.a aVar6 = aVar2;
                c6994qI.Z();
                c6994q = c6994qI;
                v.a(iVar5, l13, t13, true, c12, z13, x0A, aVar6, mVar6, null, null, lVar2, c6994q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
                iVar3 = iVar5;
                l10 = l13;
                t11 = t13;
                c11 = c12;
                z12 = z13;
                x11 = x0A;
                aVar3 = aVar6;
                mVar3 = mVar6;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                x11 = x10;
                iVar3 = iVar2;
                l10 = lA;
                t11 = t10;
                mVar3 = mVar2;
                aVar3 = aVar2;
                c11 = c10;
                z12 = z10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: U.b
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.l lVar3 = lVar;
                        C2403c.a(iVar3, l10, t11, mVar3, aVar3, c11, z12, x11, lVar3, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 196608;
        aVar2 = aVar;
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        i16 = 12582912 | i13;
        if ((100663296 & i10) == 0) {
            i16 = 46137344 | i13;
        }
        if ((805306368 & i10) == 0) {
            lVar2 = lVar;
            if (c6994qI.C(lVar2)) {
                i18 = 536870912;
            } else {
                i18 = 268435456;
            }
            i16 |= i18;
        } else {
            lVar2 = lVar;
        }
        if ((306783379 & i16) != 306783378) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c6994qI.s(i16 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if ((i11 & 2) != 0) {
                    i16 &= -113;
                    lA = O.a(0, c6994qI, 3);
                }
                if (i22 != 0) {
                    float f15 = 0;
                    t12 = new T0(f15, f15, f15, f15);
                } else {
                    t12 = t10;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    mVar2 = C2057e.f18733c;
                }
                if (i14 != 0) {
                    aVar2 = O0.c.a.f14350m;
                }
                interfaceC1274yA = e1.a(c6994qI);
                zO = c6994qI.O(interfaceC1274yA);
                objA = c6994qI.A();
                if (zO) {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                } else {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                }
                O.C c18 = (O.C) objA;
                int i28 = i16 & (-238551041);
                iVar5 = iVar4;
                c12 = c18;
                x0A = a1.a(c6994qI);
                i17 = i28;
                z13 = true;
                t13 = t12;
            } else {
                if (i20 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if ((i11 & 2) != 0) {
                    i16 &= -113;
                    lA = O.a(0, c6994qI, 3);
                }
                if (i22 != 0) {
                    float f16 = 0;
                    t12 = new T0(f16, f16, f16, f16);
                } else {
                    t12 = t10;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    mVar2 = C2057e.f18733c;
                }
                if (i14 != 0) {
                    aVar2 = O0.c.a.f14350m;
                }
                interfaceC1274yA = e1.a(c6994qI);
                zO = c6994qI.O(interfaceC1274yA);
                objA = c6994qI.A();
                if (zO) {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                } else {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                }
                O.C c19 = (O.C) objA;
                int i29 = i16 & (-238551041);
                iVar5 = iVar4;
                c12 = c19;
                x0A = a1.a(c6994qI);
                i17 = i29;
                z13 = true;
                t13 = t12;
            }
            L l14 = lA;
            C2057e.m mVar7 = mVar2;
            O0.e.a aVar7 = aVar2;
            c6994qI.Z();
            c6994q = c6994qI;
            v.a(iVar5, l14, t13, true, c12, z13, x0A, aVar7, mVar7, null, null, lVar2, c6994q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
            iVar3 = iVar5;
            l10 = l14;
            t11 = t13;
            c11 = c12;
            z12 = z13;
            x11 = x0A;
            aVar3 = aVar7;
            mVar3 = mVar7;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            x11 = x10;
            iVar3 = iVar2;
            l10 = lA;
            t11 = t10;
            mVar3 = mVar2;
            aVar3 = aVar2;
            c11 = c10;
            z12 = z10;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: U.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.l lVar3 = lVar;
                    C2403c.a(iVar3, l10, t11, mVar3, aVar3, c11, z12, x11, lVar3, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void b(O0.i.a aVar, L l, T0 t9, C2057e.InterfaceC0196e interfaceC0196e, O0.e.b bVar, O.C c10, boolean z10, X0 x10, p308oi.l lVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        L lA;
        int i12;
        int i13;
        C2057e.InterfaceC0196e interfaceC0196e2;
        int i14;
        int i15;
        boolean z11;
        C6994q c6994q;
        O0.i.a aVar2;
        O0.e.b bVar2;
        O.C c11;
        boolean z12;
        X0 x11;
        C2057e.InterfaceC0196e interfaceC0196e3;
        S0 s0A0;
        InterfaceC1274y interfaceC1274yA;
        boolean zO;
        Object objA;
        int i16;
        boolean z13;
        O0.e.b bVar3;
        O.C c12;
        X0 x0A;
        O0.i.a aVar3;
        int i17;
        int i18;
        C6994q c6994qI = interfaceC6988n.i(-1884325601);
        int i19 = i10 | 6;
        if ((i11 & 2) == 0) {
            lA = l;
            int i20 = c6994qI.O(lA) ? 32 : 16;
            i12 = i19 | i20;
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.O(t9)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            i13 = i12 | 3072;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    interfaceC0196e2 = interfaceC0196e;
                    if (c6994qI.O(interfaceC0196e2)) {
                        i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i13 |= i17;
                } else {
                    interfaceC0196e2 = interfaceC0196e;
                }
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                i13 |= i17;
            } else {
                interfaceC0196e2 = interfaceC0196e;
            }
            int i21 = i13 | 46858240;
            if (c6994qI.C(lVar)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i15 = i21 | i14;
            if ((306783379 & i15) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i15 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    O0.i.a aVar4 = O0.i.a.f14365a;
                    if ((i11 & 2) != 0) {
                        lA = O.a(0, c6994qI, 3);
                        i15 &= -113;
                    }
                    if ((i11 & 16) != 0) {
                        interfaceC0196e2 = C2057e.f18731a;
                        i15 &= -57345;
                    }
                    O0.e.b bVar4 = O0.c.a.f14348j;
                    interfaceC1274yA = e1.a(c6994qI);
                    zO = c6994qI.O(interfaceC1274yA);
                    objA = c6994qI.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = new O.C(interfaceC1274yA);
                        c6994qI.t(objA);
                    }
                    i16 = i15 & (-238551041);
                    z13 = true;
                    bVar3 = bVar4;
                    c12 = (O.C) objA;
                    x0A = a1.a(c6994qI);
                    aVar3 = aVar4;
                } else {
                    c6994qI.I();
                    if ((i11 & 2) != 0) {
                        i15 &= -113;
                    }
                    if ((i11 & 16) != 0) {
                        i15 &= -57345;
                    }
                    i16 = i15 & (-238551041);
                    aVar3 = aVar;
                    bVar3 = bVar;
                    c12 = c10;
                    z13 = z10;
                    x0A = x10;
                }
                L l10 = lA;
                C2057e.InterfaceC0196e interfaceC0196e4 = interfaceC0196e2;
                c6994qI.Z();
                c6994q = c6994qI;
                v.a(aVar3, l10, t9, false, c12, z13, x0A, null, null, bVar3, interfaceC0196e4, lVar, c6994q, (i16 & 112) | 24582 | (i16 & 896) | 1575936, ((i16 >> 6) & 896) | 48 | ((i16 >> 18) & 7168), 1792);
                aVar2 = aVar3;
                lA = l10;
                c11 = c12;
                z12 = z13;
                x11 = x0A;
                bVar2 = bVar3;
                interfaceC0196e3 = interfaceC0196e4;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                aVar2 = aVar;
                bVar2 = bVar;
                c11 = c10;
                z12 = z10;
                x11 = x10;
                interfaceC0196e3 = interfaceC0196e2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C2156a3(aVar2, lA, t9, interfaceC0196e3, bVar2, c11, z12, x11, lVar, i10, i11);
            }
        }
        lA = l;
        i12 = i19 | i20;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.O(t9)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        i13 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                interfaceC0196e2 = interfaceC0196e;
                if (c6994qI.O(interfaceC0196e2)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i13 |= i17;
            } else {
                interfaceC0196e2 = interfaceC0196e;
            }
            i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            i13 |= i17;
        } else {
            interfaceC0196e2 = interfaceC0196e;
        }
        int i22 = i13 | 46858240;
        if (c6994qI.C(lVar)) {
            i14 = 536870912;
        } else {
            i14 = 268435456;
        }
        i15 = i22 | i14;
        if ((306783379 & i15) != 306783378) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c6994qI.s(i15 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                O0.i.a aVar5 = O0.i.a.f14365a;
                if ((i11 & 2) != 0) {
                    lA = O.a(0, c6994qI, 3);
                    i15 &= -113;
                }
                if ((i11 & 16) != 0) {
                    interfaceC0196e2 = C2057e.f18731a;
                    i15 &= -57345;
                }
                O0.e.b bVar5 = O0.c.a.f14348j;
                interfaceC1274yA = e1.a(c6994qI);
                zO = c6994qI.O(interfaceC1274yA);
                objA = c6994qI.A();
                if (zO) {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                } else {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                }
                i16 = i15 & (-238551041);
                z13 = true;
                bVar3 = bVar5;
                c12 = (O.C) objA;
                x0A = a1.a(c6994qI);
                aVar3 = aVar5;
            } else {
                O0.i.a aVar6 = O0.i.a.f14365a;
                if ((i11 & 2) != 0) {
                    lA = O.a(0, c6994qI, 3);
                    i15 &= -113;
                }
                if ((i11 & 16) != 0) {
                    interfaceC0196e2 = C2057e.f18731a;
                    i15 &= -57345;
                }
                O0.e.b bVar6 = O0.c.a.f14348j;
                interfaceC1274yA = e1.a(c6994qI);
                zO = c6994qI.O(interfaceC1274yA);
                objA = c6994qI.A();
                if (zO) {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                } else {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                }
                i16 = i15 & (-238551041);
                z13 = true;
                bVar3 = bVar6;
                c12 = (O.C) objA;
                x0A = a1.a(c6994qI);
                aVar3 = aVar6;
            }
            L l11 = lA;
            C2057e.InterfaceC0196e interfaceC0196e5 = interfaceC0196e2;
            c6994qI.Z();
            c6994q = c6994qI;
            v.a(aVar3, l11, t9, false, c12, z13, x0A, null, null, bVar3, interfaceC0196e5, lVar, c6994q, (i16 & 112) | 24582 | (i16 & 896) | 1575936, ((i16 >> 6) & 896) | 48 | ((i16 >> 18) & 7168), 1792);
            aVar2 = aVar3;
            lA = l11;
            c11 = c12;
            z12 = z13;
            x11 = x0A;
            bVar2 = bVar3;
            interfaceC0196e3 = interfaceC0196e5;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            aVar2 = aVar;
            bVar2 = bVar;
            c11 = c10;
            z12 = z10;
            x11 = x10;
            interfaceC0196e3 = interfaceC0196e2;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2156a3(aVar2, lA, t9, interfaceC0196e3, bVar2, c11, z12, x11, lVar, i10, i11);
        }
    }
}
