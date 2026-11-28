package X;

import K.X0;
import K.a1;
import O.D0;
import O.v1;
import S.T0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    /* JADX WARN: Code duplicated, block: B:101:0x015c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0162  */
    /* JADX WARN: Code duplicated, block: B:108:0x016e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0172  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:116:0x0205  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    /* JADX WARN: Code duplicated, block: B:89:0x012d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0131  */
    /* JADX WARN: Code duplicated, block: B:92:0x0134  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0148  */
    /* JADX WARN: Code duplicated, block: B:98:0x014e  */
    public static final void a(final C2677d c2677d, O0.i iVar, final T0 t9, final InterfaceC2687n interfaceC2687n, int i10, final float f10, O0.e.b bVar, v1 v1Var, boolean z10, p308oi.l lVar, C2674a c2674a, P.o.a aVar, X0 x10, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        O0.i iVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        O0.e.b bVar2;
        int i18;
        int i19;
        int i20;
        p308oi.l lVar2;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z11;
        final v1 v1Var2;
        final boolean z12;
        final P.o.a aVar2;
        final X0 x11;
        final p308oi.l lVar3;
        final O0.i iVar3;
        final int i25;
        final O0.e.b bVar3;
        final C2674a c2674a2;
        S0 s0A0;
        O0.i iVar4;
        O0.e.b bVar4;
        v1 v1VarC;
        int i26;
        D0 d10;
        boolean z13;
        Object objA;
        C2674a c2674a3;
        int i27;
        O0.i iVar5;
        O0.e.b bVar5;
        X0 x0A;
        P.o.a aVar3;
        int i28;
        v1 v1Var3;
        int i29;
        p308oi.l lVar4;
        boolean z14;
        C6994q c6994qI = interfaceC6988n.i(1860873769);
        int i30 = (c6994qI.O(c2677d) ? 4 : 2) | i11;
        int i31 = i12 & 2;
        if (i31 != 0) {
            i13 = i30 | 48;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i13 = i30 | (c6994qI.O(iVar2) ? 32 : 16);
        }
        int i32 = i13 | (c6994qI.O(t9) ? 256 : 128) | (c6994qI.O(interfaceC2687n) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        int i33 = i12 & 16;
        if (i33 == 0) {
            if ((i11 & 24576) == 0) {
                i14 = i10;
                i32 |= c6994qI.e(i14) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            if (c6994qI.d(f10)) {
                i15 = 131072;
            } else {
                i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i16 = i32 | i15;
            i17 = i12 & 64;
            if (i17 != 0) {
                if ((i11 & 1572864) == 0) {
                    bVar2 = bVar;
                    if (c6994qI.O(bVar2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i16 |= i18;
                }
                i19 = i16 | (((i12 & 128) == 0 || !c6994qI.O(v1Var)) ? 4194304 : 8388608) | 905969664;
                i20 = i12 & 1024;
                if (i20 != 0) {
                    i23 = 24582;
                    lVar2 = lVar;
                    i21 = 24576;
                } else {
                    lVar2 = lVar;
                    i21 = 24576;
                    if (c6994qI.C(lVar2)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i23 = 24576 | i22;
                }
                i24 = i23 | 1424;
                if ((i19 & 306783379) == 306783378 || (i24 & 9363) != 9362) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0 || c6994qI.g0()) {
                        if (i31 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i33 != 0) {
                            i14 = 0;
                        }
                        if (i17 != 0) {
                            bVar4 = O0.c.a.f14349k;
                        } else {
                            bVar4 = bVar2;
                        }
                        if ((i12 & 128) != 0) {
                            v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                            i26 = i19 & (-29360129);
                        } else {
                            v1VarC = v1Var;
                            i26 = i19;
                        }
                        if (i20 != 0) {
                            lVar2 = null;
                        }
                        d10 = D0.Horizontal;
                        int i34 = (i26 & 14) | BR.textColorOverride;
                        z13 = (((i34 & 14) ^ 6) <= 4 && c6994qI.O(c2677d)) || (i34 & 6) == 4;
                        objA = c6994qI.A();
                        if (z13 || objA == InterfaceC6988n.a.f86081a) {
                            objA = new C2674a(c2677d, d10);
                            c6994qI.t(objA);
                        }
                        c2674a3 = (C2674a) objA;
                        P.o.a aVar4 = P.o.a.f15244a;
                        O0.i iVar6 = iVar4;
                        i27 = i24 & (-7281);
                        iVar5 = iVar6;
                        bVar5 = bVar4;
                        x0A = a1.a(c6994qI);
                        aVar3 = aVar4;
                        i28 = i26;
                        v1Var3 = v1VarC;
                        i29 = i14;
                        lVar4 = lVar2;
                        z14 = true;
                    } else {
                        c6994qI.I();
                        v1Var3 = v1Var;
                        c2674a3 = c2674a;
                        aVar3 = aVar;
                        x0A = x10;
                        bVar5 = bVar2;
                        i28 = (i12 & 128) != 0 ? i19 & (-29360129) : i19;
                        i27 = i24 & (-7281);
                        iVar5 = iVar2;
                        i29 = i14;
                        lVar4 = lVar2;
                        z14 = z10;
                    }
                    c6994qI.Z();
                    O0.i iVar7 = iVar5;
                    int i35 = i28 >> 6;
                    int i36 = i28 << 12;
                    C2683j.a(iVar7, c2677d, t9, D0.Horizontal, v1Var3, z14, x0A, i29, f10, interfaceC2687n, c2674a3, lVar4, bVar5, aVar3, hVar, c6994qI, ((i28 >> 3) & 14) | i21 | ((i28 << 3) & 112) | (i28 & 896) | 3072 | (i35 & 458752) | 1572864 | (i36 & 234881024) | (i36 & 1879048192), ((i28 >> 9) & 14) | 3072 | ((i27 << 6) & 896) | (i35 & 57344) | 1769472);
                    p308oi.l lVar5 = lVar4;
                    c2674a2 = c2674a3;
                    lVar3 = lVar5;
                    iVar3 = iVar7;
                    v1Var2 = v1Var3;
                    z12 = z14;
                    i25 = i29;
                    bVar3 = bVar5;
                    aVar2 = aVar3;
                    x11 = x0A;
                } else {
                    c6994qI.I();
                    v1Var2 = v1Var;
                    z12 = z10;
                    aVar2 = aVar;
                    x11 = x10;
                    lVar3 = lVar2;
                    iVar3 = iVar2;
                    i25 = i14;
                    bVar3 = bVar2;
                    c2674a2 = c2674a;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: X.t
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            T0 t10 = t9;
                            H0.h hVar2 = hVar;
                            int i37 = i12;
                            A.a(c2677d, iVar3, t10, interfaceC2687n, i25, f10, bVar3, v1Var2, z12, lVar3, c2674a2, aVar2, x11, hVar2, (InterfaceC6988n) obj, iM, i37);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= 1572864;
            bVar2 = bVar;
            i19 = i16 | (((i12 & 128) == 0 || !c6994qI.O(v1Var)) ? 4194304 : 8388608) | 905969664;
            i20 = i12 & 1024;
            if (i20 != 0) {
                i23 = 24582;
                lVar2 = lVar;
                i21 = 24576;
            } else {
                lVar2 = lVar;
                i21 = 24576;
                if (c6994qI.C(lVar2)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i23 = 24576 | i22;
            }
            i24 = i23 | 1424;
            if ((i19 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i31 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i33 != 0) {
                        i14 = 0;
                    }
                    if (i17 != 0) {
                        bVar4 = O0.c.a.f14349k;
                    } else {
                        bVar4 = bVar2;
                    }
                    if ((i12 & 128) != 0) {
                        v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                        i26 = i19 & (-29360129);
                    } else {
                        v1VarC = v1Var;
                        i26 = i19;
                    }
                    if (i20 != 0) {
                        lVar2 = null;
                    }
                    d10 = D0.Horizontal;
                    int i37 = (i26 & 14) | BR.textColorOverride;
                    if (((i37 & 14) ^ 6) <= 4) {
                    }
                    objA = c6994qI.A();
                    if (z13) {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    } else {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    }
                    c2674a3 = (C2674a) objA;
                    P.o.a aVar5 = P.o.a.f15244a;
                    O0.i iVar8 = iVar4;
                    i27 = i24 & (-7281);
                    iVar5 = iVar8;
                    bVar5 = bVar4;
                    x0A = a1.a(c6994qI);
                    aVar3 = aVar5;
                    i28 = i26;
                    v1Var3 = v1VarC;
                    i29 = i14;
                    lVar4 = lVar2;
                    z14 = true;
                } else {
                    if (i31 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i33 != 0) {
                        i14 = 0;
                    }
                    if (i17 != 0) {
                        bVar4 = O0.c.a.f14349k;
                    } else {
                        bVar4 = bVar2;
                    }
                    if ((i12 & 128) != 0) {
                        v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                        i26 = i19 & (-29360129);
                    } else {
                        v1VarC = v1Var;
                        i26 = i19;
                    }
                    if (i20 != 0) {
                        lVar2 = null;
                    }
                    d10 = D0.Horizontal;
                    int i38 = (i26 & 14) | BR.textColorOverride;
                    if (((i38 & 14) ^ 6) <= 4) {
                    }
                    objA = c6994qI.A();
                    if (z13) {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    } else {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    }
                    c2674a3 = (C2674a) objA;
                    P.o.a aVar6 = P.o.a.f15244a;
                    O0.i iVar9 = iVar4;
                    i27 = i24 & (-7281);
                    iVar5 = iVar9;
                    bVar5 = bVar4;
                    x0A = a1.a(c6994qI);
                    aVar3 = aVar6;
                    i28 = i26;
                    v1Var3 = v1VarC;
                    i29 = i14;
                    lVar4 = lVar2;
                    z14 = true;
                }
                c6994qI.Z();
                O0.i iVar10 = iVar5;
                int i39 = i28 >> 6;
                int i310 = i28 << 12;
                C2683j.a(iVar10, c2677d, t9, D0.Horizontal, v1Var3, z14, x0A, i29, f10, interfaceC2687n, c2674a3, lVar4, bVar5, aVar3, hVar, c6994qI, ((i28 >> 3) & 14) | i21 | ((i28 << 3) & 112) | (i28 & 896) | 3072 | (i39 & 458752) | 1572864 | (i310 & 234881024) | (i310 & 1879048192), ((i28 >> 9) & 14) | 3072 | ((i27 << 6) & 896) | (i39 & 57344) | 1769472);
                p308oi.l lVar6 = lVar4;
                c2674a2 = c2674a3;
                lVar3 = lVar6;
                iVar3 = iVar10;
                v1Var2 = v1Var3;
                z12 = z14;
                i25 = i29;
                bVar3 = bVar5;
                aVar2 = aVar3;
                x11 = x0A;
            } else {
                c6994qI.I();
                v1Var2 = v1Var;
                z12 = z10;
                aVar2 = aVar;
                x11 = x10;
                lVar3 = lVar2;
                iVar3 = iVar2;
                i25 = i14;
                bVar3 = bVar2;
                c2674a2 = c2674a;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: X.t
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        T0 t10 = t9;
                        H0.h hVar2 = hVar;
                        int i311 = i12;
                        A.a(c2677d, iVar3, t10, interfaceC2687n, i25, f10, bVar3, v1Var2, z12, lVar3, c2674a2, aVar2, x11, hVar2, (InterfaceC6988n) obj, iM, i311);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i32 |= 24576;
        i14 = i10;
        if (c6994qI.d(f10)) {
            i15 = 131072;
        } else {
            i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        i16 = i32 | i15;
        i17 = i12 & 64;
        if (i17 != 0) {
            if ((i11 & 1572864) == 0) {
                bVar2 = bVar;
                if (c6994qI.O(bVar2)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i16 |= i18;
            }
            i19 = i16 | (((i12 & 128) == 0 || !c6994qI.O(v1Var)) ? 4194304 : 8388608) | 905969664;
            i20 = i12 & 1024;
            if (i20 != 0) {
                i23 = 24582;
                lVar2 = lVar;
                i21 = 24576;
            } else {
                lVar2 = lVar;
                i21 = 24576;
                if (c6994qI.C(lVar2)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i23 = 24576 | i22;
            }
            i24 = i23 | 1424;
            if ((i19 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i31 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i33 != 0) {
                        i14 = 0;
                    }
                    if (i17 != 0) {
                        bVar4 = O0.c.a.f14349k;
                    } else {
                        bVar4 = bVar2;
                    }
                    if ((i12 & 128) != 0) {
                        v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                        i26 = i19 & (-29360129);
                    } else {
                        v1VarC = v1Var;
                        i26 = i19;
                    }
                    if (i20 != 0) {
                        lVar2 = null;
                    }
                    d10 = D0.Horizontal;
                    int i311 = (i26 & 14) | BR.textColorOverride;
                    if (((i311 & 14) ^ 6) <= 4) {
                    }
                    objA = c6994qI.A();
                    if (z13) {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    } else {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    }
                    c2674a3 = (C2674a) objA;
                    P.o.a aVar7 = P.o.a.f15244a;
                    O0.i iVar11 = iVar4;
                    i27 = i24 & (-7281);
                    iVar5 = iVar11;
                    bVar5 = bVar4;
                    x0A = a1.a(c6994qI);
                    aVar3 = aVar7;
                    i28 = i26;
                    v1Var3 = v1VarC;
                    i29 = i14;
                    lVar4 = lVar2;
                    z14 = true;
                } else {
                    if (i31 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i33 != 0) {
                        i14 = 0;
                    }
                    if (i17 != 0) {
                        bVar4 = O0.c.a.f14349k;
                    } else {
                        bVar4 = bVar2;
                    }
                    if ((i12 & 128) != 0) {
                        v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                        i26 = i19 & (-29360129);
                    } else {
                        v1VarC = v1Var;
                        i26 = i19;
                    }
                    if (i20 != 0) {
                        lVar2 = null;
                    }
                    d10 = D0.Horizontal;
                    int i312 = (i26 & 14) | BR.textColorOverride;
                    if (((i312 & 14) ^ 6) <= 4) {
                    }
                    objA = c6994qI.A();
                    if (z13) {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    } else {
                        objA = new C2674a(c2677d, d10);
                        c6994qI.t(objA);
                    }
                    c2674a3 = (C2674a) objA;
                    P.o.a aVar8 = P.o.a.f15244a;
                    O0.i iVar12 = iVar4;
                    i27 = i24 & (-7281);
                    iVar5 = iVar12;
                    bVar5 = bVar4;
                    x0A = a1.a(c6994qI);
                    aVar3 = aVar8;
                    i28 = i26;
                    v1Var3 = v1VarC;
                    i29 = i14;
                    lVar4 = lVar2;
                    z14 = true;
                }
                c6994qI.Z();
                O0.i iVar13 = iVar5;
                int i313 = i28 >> 6;
                int i314 = i28 << 12;
                C2683j.a(iVar13, c2677d, t9, D0.Horizontal, v1Var3, z14, x0A, i29, f10, interfaceC2687n, c2674a3, lVar4, bVar5, aVar3, hVar, c6994qI, ((i28 >> 3) & 14) | i21 | ((i28 << 3) & 112) | (i28 & 896) | 3072 | (i313 & 458752) | 1572864 | (i314 & 234881024) | (i314 & 1879048192), ((i28 >> 9) & 14) | 3072 | ((i27 << 6) & 896) | (i313 & 57344) | 1769472);
                p308oi.l lVar7 = lVar4;
                c2674a2 = c2674a3;
                lVar3 = lVar7;
                iVar3 = iVar13;
                v1Var2 = v1Var3;
                z12 = z14;
                i25 = i29;
                bVar3 = bVar5;
                aVar2 = aVar3;
                x11 = x0A;
            } else {
                c6994qI.I();
                v1Var2 = v1Var;
                z12 = z10;
                aVar2 = aVar;
                x11 = x10;
                lVar3 = lVar2;
                iVar3 = iVar2;
                i25 = i14;
                bVar3 = bVar2;
                c2674a2 = c2674a;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: X.t
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        T0 t10 = t9;
                        H0.h hVar2 = hVar;
                        int i315 = i12;
                        A.a(c2677d, iVar3, t10, interfaceC2687n, i25, f10, bVar3, v1Var2, z12, lVar3, c2674a2, aVar2, x11, hVar2, (InterfaceC6988n) obj, iM, i315);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= 1572864;
        bVar2 = bVar;
        i19 = i16 | (((i12 & 128) == 0 || !c6994qI.O(v1Var)) ? 4194304 : 8388608) | 905969664;
        i20 = i12 & 1024;
        if (i20 != 0) {
            i23 = 24582;
            lVar2 = lVar;
            i21 = 24576;
        } else {
            lVar2 = lVar;
            i21 = 24576;
            if (c6994qI.C(lVar2)) {
                i22 = 4;
            } else {
                i22 = 2;
            }
            i23 = 24576 | i22;
        }
        i24 = i23 | 1424;
        if ((i19 & 306783379) == 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (c6994qI.s(i19 & 1, z11)) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i31 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i33 != 0) {
                    i14 = 0;
                }
                if (i17 != 0) {
                    bVar4 = O0.c.a.f14349k;
                } else {
                    bVar4 = bVar2;
                }
                if ((i12 & 128) != 0) {
                    v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                    i26 = i19 & (-29360129);
                } else {
                    v1VarC = v1Var;
                    i26 = i19;
                }
                if (i20 != 0) {
                    lVar2 = null;
                }
                d10 = D0.Horizontal;
                int i315 = (i26 & 14) | BR.textColorOverride;
                if (((i315 & 14) ^ 6) <= 4) {
                }
                objA = c6994qI.A();
                if (z13) {
                    objA = new C2674a(c2677d, d10);
                    c6994qI.t(objA);
                } else {
                    objA = new C2674a(c2677d, d10);
                    c6994qI.t(objA);
                }
                c2674a3 = (C2674a) objA;
                P.o.a aVar9 = P.o.a.f15244a;
                O0.i iVar14 = iVar4;
                i27 = i24 & (-7281);
                iVar5 = iVar14;
                bVar5 = bVar4;
                x0A = a1.a(c6994qI);
                aVar3 = aVar9;
                i28 = i26;
                v1Var3 = v1VarC;
                i29 = i14;
                lVar4 = lVar2;
                z14 = true;
            } else {
                if (i31 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i33 != 0) {
                    i14 = 0;
                }
                if (i17 != 0) {
                    bVar4 = O0.c.a.f14349k;
                } else {
                    bVar4 = bVar2;
                }
                if ((i12 & 128) != 0) {
                    v1VarC = Eg.b.c(c2677d, null, c6994qI, (i19 & 14) | 196608, 30);
                    i26 = i19 & (-29360129);
                } else {
                    v1VarC = v1Var;
                    i26 = i19;
                }
                if (i20 != 0) {
                    lVar2 = null;
                }
                d10 = D0.Horizontal;
                int i316 = (i26 & 14) | BR.textColorOverride;
                if (((i316 & 14) ^ 6) <= 4) {
                }
                objA = c6994qI.A();
                if (z13) {
                    objA = new C2674a(c2677d, d10);
                    c6994qI.t(objA);
                } else {
                    objA = new C2674a(c2677d, d10);
                    c6994qI.t(objA);
                }
                c2674a3 = (C2674a) objA;
                P.o.a aVar10 = P.o.a.f15244a;
                O0.i iVar15 = iVar4;
                i27 = i24 & (-7281);
                iVar5 = iVar15;
                bVar5 = bVar4;
                x0A = a1.a(c6994qI);
                aVar3 = aVar10;
                i28 = i26;
                v1Var3 = v1VarC;
                i29 = i14;
                lVar4 = lVar2;
                z14 = true;
            }
            c6994qI.Z();
            O0.i iVar16 = iVar5;
            int i317 = i28 >> 6;
            int i318 = i28 << 12;
            C2683j.a(iVar16, c2677d, t9, D0.Horizontal, v1Var3, z14, x0A, i29, f10, interfaceC2687n, c2674a3, lVar4, bVar5, aVar3, hVar, c6994qI, ((i28 >> 3) & 14) | i21 | ((i28 << 3) & 112) | (i28 & 896) | 3072 | (i317 & 458752) | 1572864 | (i318 & 234881024) | (i318 & 1879048192), ((i28 >> 9) & 14) | 3072 | ((i27 << 6) & 896) | (i317 & 57344) | 1769472);
            p308oi.l lVar8 = lVar4;
            c2674a2 = c2674a3;
            lVar3 = lVar8;
            iVar3 = iVar16;
            v1Var2 = v1Var3;
            z12 = z14;
            i25 = i29;
            bVar3 = bVar5;
            aVar2 = aVar3;
            x11 = x0A;
        } else {
            c6994qI.I();
            v1Var2 = v1Var;
            z12 = z10;
            aVar2 = aVar;
            x11 = x10;
            lVar3 = lVar2;
            iVar3 = iVar2;
            i25 = i14;
            bVar3 = bVar2;
            c2674a2 = c2674a;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: X.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    T0 t10 = t9;
                    H0.h hVar2 = hVar;
                    int i319 = i12;
                    A.a(c2677d, iVar3, t10, interfaceC2687n, i25, f10, bVar3, v1Var2, z12, lVar3, c2674a2, aVar2, x11, hVar2, (InterfaceC6988n) obj, iM, i319);
                    return Unit.f62964a;
                }
            };
        }
    }
}
