package H;

import I.C1230b0;
import com.apple.android.music.playback.BR;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    /* JADX WARN: Code duplicated, block: B:100:0x016e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:129:0x022d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0236  */
    /* JADX WARN: Code duplicated, block: B:132:0x0238  */
    /* JADX WARN: Code duplicated, block: B:135:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x0241  */
    /* JADX WARN: Code duplicated, block: B:139:0x0278  */
    /* JADX WARN: Code duplicated, block: B:142:0x029e  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(I.C0 c10, p308oi.l lVar, O0.i iVar, M0 m10, O0 o10, p308oi.p pVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        O0 o11;
        int i12;
        boolean z10;
        Object objA;
        I.C0 c11;
        boolean zO;
        Object objA2;
        InterfaceC7000t0 interfaceC7000t0J;
        boolean zO2;
        Object objA3;
        T value;
        EnumC1176m0 enumC1176m0;
        boolean z11;
        Object objA4;
        V v9;
        Object objA5;
        o1.E.a aVar;
        boolean z12;
        C6994q c6994qI = interfaceC6988n.i(1912839215);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(lVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(m10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            o11 = o10;
            i11 |= c6994qI.O(o11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            o11 = o10;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(pVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i13 = i11 | 1572864;
        if ((12582912 & i10) == 0) {
            i13 |= c6994qI.C(hVar) ? 8388608 : 4194304;
        }
        if (c6994qI.s(i13 & 1, (4793491 & i13) != 4793490)) {
            boolean zBooleanValue = ((Boolean) lVar.invoke(c10.f6561d.getValue())).booleanValue();
            C1230b0 c1230b0 = c10.f6558a;
            if (zBooleanValue || ((Boolean) lVar.invoke(c1230b0.f6712b.getValue())).booleanValue() || c10.f() || c10.c()) {
                c6994qI.P(-232413539);
                int i14 = i13 & 14;
                int i15 = i14 | 48;
                int i16 = i15 & 14;
                boolean z13 = ((i16 ^ 6) > 4 && c6994qI.O(c10)) || (i15 & 6) == 4;
                Object objA6 = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (z13 || objA6 == c0912a) {
                    objA6 = c1230b0.f6712b.getValue();
                    c6994qI.t(objA6);
                }
                if (c10.f()) {
                    objA6 = c1230b0.f6712b.getValue();
                }
                c6994qI.P(1844425648);
                EnumC1176m0 enumC1176m0H = h(c10, lVar, objA6, c6994qI);
                c6994qI.Y(false);
                T value2 = c10.f6561d.getValue();
                c6994qI.P(1844425648);
                EnumC1176m0 enumC1176m0H2 = h(c10, lVar, value2, c6994qI);
                c6994qI.Y(false);
                int i17 = i16 | 3072;
                I.H0 h3 = I.P0.f6663a;
                int i18 = (i17 & 14) ^ 6;
                if (i18 <= 4 || !c6994qI.O(c10)) {
                    i12 = i17;
                    if ((i12 & 6) != 4) {
                        z10 = false;
                    }
                    objA = c6994qI.A();
                    if (z10 || objA == c0912a) {
                        objA = new I.C0(new C1230b0(enumC1176m0H), c10, J3.B.a(new StringBuilder(), c10.f6560c, " > EnterExitTransition"));
                        c6994qI.t(objA);
                    }
                    c11 = (I.C0) objA;
                    zO = ((i18 <= 4 && c6994qI.O(c10)) || (i12 & 6) == 4) | c6994qI.O(c11);
                    objA2 = c6994qI.A();
                    if (zO || objA2 == c0912a) {
                        objA2 = new I.F0(c10, 0, c11);
                        c6994qI.t(objA2);
                    }
                    p506z0.V.c(c11, (p308oi.l) objA2, c6994qI);
                    if (c10.f()) {
                        c11.i(enumC1176m0H, enumC1176m0H2);
                    } else {
                        c11.j(enumC1176m0H2);
                        c11.f6568k.setValue(Boolean.FALSE);
                    }
                    interfaceC7000t0J = C4.f.j(pVar, c6994qI);
                    T value3 = c11.f6558a.f6712b.getValue();
                    p506z0.C0 c12 = c11.f6561d;
                    Object objInvoke = pVar.invoke(value3, c12.getValue());
                    zO2 = c6994qI.O(c11) | c6994qI.O(interfaceC7000t0J);
                    objA3 = c6994qI.A();
                    if (zO2 || objA3 == c0912a) {
                        objA3 = new C(c11, interfaceC7000t0J, null);
                        c6994qI.t(objA3);
                    }
                    InterfaceC7000t0 interfaceC7000t0I = C4.f.i(objInvoke, (p308oi.p) objA3, c6994qI);
                    value = c11.f6558a.f6712b.getValue();
                    enumC1176m0 = EnumC1176m0.PostExit;
                    if (value != enumC1176m0 && c12.getValue() == enumC1176m0 && ((Boolean) interfaceC7000t0I.getValue()).booleanValue()) {
                        c6994qI.P(-272333293);
                        c6994qI.Y(false);
                        z12 = false;
                    } else {
                        c6994qI.P(-231383533);
                        if (i14 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA4 = c6994qI.A();
                        if (z11 || objA4 == c0912a) {
                            objA4 = new V(c11);
                            c6994qI.t(objA4);
                        }
                        v9 = (V) objA4;
                        int i19 = i13 >> 6;
                        O0.i iVarA = C1182p0.a(c11, m10, o11, "Built-in", c6994qI, (i19 & 112) | 24576 | (i19 & 896));
                        c6994qI.P(-7432681);
                        c6994qI.Y(false);
                        O0.i iVarD1 = iVar.d1(iVarA.d1(O0.i.a.f14365a));
                        objA5 = c6994qI.A();
                        if (objA5 == c0912a) {
                            objA5 = new A(v9);
                            c6994qI.t(objA5);
                        }
                        A a10 = (A) objA5;
                        int iHashCode = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T = c6994qI.T();
                        O0.i iVarC = O0.h.c(iVarD1, c6994qI);
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(a10, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                        hVar.invoke(v9, c6994qI, Integer.valueOf((i13 >> 18) & 112));
                        c6994qI.Y(true);
                        z12 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z12);
                } else {
                    i12 = i17;
                }
                z10 = true;
                objA = c6994qI.A();
                if (z10) {
                    objA = new I.C0(new C1230b0(enumC1176m0H), c10, J3.B.a(new StringBuilder(), c10.f6560c, " > EnterExitTransition"));
                    c6994qI.t(objA);
                } else {
                    objA = new I.C0(new C1230b0(enumC1176m0H), c10, J3.B.a(new StringBuilder(), c10.f6560c, " > EnterExitTransition"));
                    c6994qI.t(objA);
                }
                c11 = (I.C0) objA;
                zO = ((i18 <= 4 && c6994qI.O(c10)) || (i12 & 6) == 4) | c6994qI.O(c11);
                objA2 = c6994qI.A();
                if (zO) {
                    objA2 = new I.F0(c10, 0, c11);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new I.F0(c10, 0, c11);
                    c6994qI.t(objA2);
                }
                p506z0.V.c(c11, (p308oi.l) objA2, c6994qI);
                if (c10.f()) {
                    c11.i(enumC1176m0H, enumC1176m0H2);
                } else {
                    c11.j(enumC1176m0H2);
                    c11.f6568k.setValue(Boolean.FALSE);
                }
                interfaceC7000t0J = C4.f.j(pVar, c6994qI);
                T value4 = c11.f6558a.f6712b.getValue();
                p506z0.C0 c13 = c11.f6561d;
                Object objInvoke2 = pVar.invoke(value4, c13.getValue());
                zO2 = c6994qI.O(c11) | c6994qI.O(interfaceC7000t0J);
                objA3 = c6994qI.A();
                if (zO2) {
                    objA3 = new C(c11, interfaceC7000t0J, null);
                    c6994qI.t(objA3);
                } else {
                    objA3 = new C(c11, interfaceC7000t0J, null);
                    c6994qI.t(objA3);
                }
                InterfaceC7000t0 interfaceC7000t0I2 = C4.f.i(objInvoke2, (p308oi.p) objA3, c6994qI);
                value = c11.f6558a.f6712b.getValue();
                enumC1176m0 = EnumC1176m0.PostExit;
                if (value != enumC1176m0) {
                    c6994qI.P(-231383533);
                    if (i14 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA4 = c6994qI.A();
                    if (z11) {
                        objA4 = new V(c11);
                        c6994qI.t(objA4);
                    } else {
                        objA4 = new V(c11);
                        c6994qI.t(objA4);
                    }
                    v9 = (V) objA4;
                    int i110 = i13 >> 6;
                    O0.i iVarA2 = C1182p0.a(c11, m10, o11, "Built-in", c6994qI, (i110 & 112) | 24576 | (i110 & 896));
                    c6994qI.P(-7432681);
                    c6994qI.Y(false);
                    O0.i iVarD2 = iVar.d1(iVarA2.d1(O0.i.a.f14365a));
                    objA5 = c6994qI.A();
                    if (objA5 == c0912a) {
                        objA5 = new A(v9);
                        c6994qI.t(objA5);
                    }
                    A a11 = (A) objA5;
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T2 = c6994qI.T();
                    O0.i iVarC2 = O0.h.c(iVarD2, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(a11, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                    hVar.invoke(v9, c6994qI, Integer.valueOf((i13 >> 18) & 112));
                    c6994qI.Y(true);
                    z12 = false;
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-231383533);
                    if (i14 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA4 = c6994qI.A();
                    if (z11) {
                        objA4 = new V(c11);
                        c6994qI.t(objA4);
                    } else {
                        objA4 = new V(c11);
                        c6994qI.t(objA4);
                    }
                    v9 = (V) objA4;
                    int i111 = i13 >> 6;
                    O0.i iVarA3 = C1182p0.a(c11, m10, o11, "Built-in", c6994qI, (i111 & 112) | 24576 | (i111 & 896));
                    c6994qI.P(-7432681);
                    c6994qI.Y(false);
                    O0.i iVarD3 = iVar.d1(iVarA3.d1(O0.i.a.f14365a));
                    objA5 = c6994qI.A();
                    if (objA5 == c0912a) {
                        objA5 = new A(v9);
                        c6994qI.t(objA5);
                    }
                    A a12 = (A) objA5;
                    int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T3 = c6994qI.T();
                    O0.i iVarC3 = O0.h.c(iVarD3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(a12, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                    hVar.invoke(v9, c6994qI, Integer.valueOf((i13 >> 18) & 112));
                    c6994qI.Y(true);
                    z12 = false;
                    c6994qI.Y(false);
                }
                c6994qI.Y(z12);
            } else {
                c6994qI.P(-272333293);
                c6994qI.Y(false);
            }
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new B(c10, lVar, iVar, m10, o10, pVar, hVar, i10);
        }
    }

    public static final void b(C1230b0 c1230b0, O0.i.a aVar, N0 n10, P0 p8, String str, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        O0.i.a aVar2;
        String str2;
        C6994q c6994qI = interfaceC6988n.i(657024243);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(c1230b0) : c6994qI.C(c1230b0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(n10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(p8) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            i13 |= c6994qI.C(hVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c6994qI.s(i13 & 1, (74899 & i13) != 74898)) {
            O0.i.a aVar3 = O0.i.a.f14365a;
            I.C0 c0D = I.P0.d(c1230b0, "AnimatedVisibility", c6994qI, (i13 & 14) | ((i13 >> 9) & 112));
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = L.f5638a;
                c6994qI.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            int i14 = i13 << 3;
            g(c0D, lVar, aVar3, n10, p8, hVar, c6994qI, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i13 & 458752));
            str2 = "AnimatedVisibility";
            aVar2 = aVar3;
        } else {
            c6994qI.I();
            aVar2 = aVar;
            str2 = str;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new M(c1230b0, aVar2, n10, p8, str2, hVar, i10);
        }
    }

    public static final void c(boolean z10, O0.i.a aVar, N0 n10, P0 p8, String str, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        O0.i.a aVar2;
        String str2;
        C6994q c6994qI = interfaceC6988n.i(234057107);
        int i11 = i10 | (c6994qI.c(z10) ? 32 : 16) | 196992;
        if (c6994qI.s(i11 & 1, (599185 & i11) != 599184)) {
            O0.i.a aVar3 = O0.i.a.f14365a;
            I.C0 c0E = I.P0.e(Boolean.valueOf(z10), "AnimatedVisibility", c6994qI, ((i11 >> 3) & 14) | 48, 0);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = H.f5618a;
                c6994qI.t(objA);
            }
            g(c0E, (p308oi.l) objA, aVar3, n10, p8, hVar, c6994qI, 224688);
            str2 = "AnimatedVisibility";
            aVar2 = aVar3;
        } else {
            c6994qI.I();
            aVar2 = aVar;
            str2 = str;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new I(z10, aVar2, n10, p8, str2, hVar, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void d(boolean z10, O0.i iVar, N0 n10, P0 p8, String str, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        boolean z11;
        String str2;
        O0.i iVar3;
        p506z0.S0 s0A0;
        O0.i iVar4;
        Object objA;
        int i14;
        int i15;
        int i16;
        C6994q c6994qI = interfaceC6988n.i(-1448730565);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.O(n10)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i12 |= i16;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.O(p8)) {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            i13 = i12 | 24576;
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar)) {
                    i14 = 131072;
                } else {
                    i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i14;
            }
            if ((74899 & i13) != 74898) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i13 & 1, z11)) {
                if (i17 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                I.C0 c0E = I.P0.e(Boolean.valueOf(z10), "AnimatedVisibility", c6994qI, (i13 & 14) | ((i13 >> 9) & 112), 0);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = D.f5598a;
                    c6994qI.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                int i18 = i13 << 3;
                g(c0E, lVar, iVar4, n10, p8, hVar, c6994qI, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i13 & 458752));
                str2 = "AnimatedVisibility";
                iVar3 = iVar4;
            } else {
                c6994qI.I();
                str2 = str;
                iVar3 = iVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new G(z10, iVar3, n10, p8, str2, hVar, i10, i11);
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.O(n10)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i12 |= i16;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.O(p8)) {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i12 |= i15;
        }
        i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            if (c6994qI.C(hVar)) {
                i14 = 131072;
            } else {
                i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 |= i14;
        }
        if ((74899 & i13) != 74898) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c6994qI.s(i13 & 1, z11)) {
            if (i17 != 0) {
                iVar4 = O0.i.a.f14365a;
            } else {
                iVar4 = iVar2;
            }
            I.C0 c0E2 = I.P0.e(Boolean.valueOf(z10), "AnimatedVisibility", c6994qI, (i13 & 14) | ((i13 >> 9) & 112), 0);
            objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = D.f5598a;
                c6994qI.t(objA);
            }
            p308oi.l lVar2 = (p308oi.l) objA;
            int i19 = i13 << 3;
            g(c0E2, lVar2, iVar4, n10, p8, hVar, c6994qI, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i13 & 458752));
            str2 = "AnimatedVisibility";
            iVar3 = iVar4;
        } else {
            c6994qI.I();
            str2 = str;
            iVar3 = iVar2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new G(z10, iVar3, n10, p8, str2, hVar, i10, i11);
        }
    }

    public static final void e(C1230b0 c1230b0, O0.i.a aVar, N0 n10, P0 p8, String str, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        O0.i.a aVar2;
        String str2;
        C6994q c6994qI = interfaceC6988n.i(-1238803325);
        int i11 = i10 | (c6994qI.O(c1230b0) ? 32 : 16) | BR.showDescription | (c6994qI.O(n10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(p8) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if (c6994qI.s(i11 & 1, (599185 & i11) != 599184)) {
            O0.i.a aVar3 = O0.i.a.f14365a;
            I.C0 c0D = I.P0.d(c1230b0, "AnimatedVisibility", c6994qI, ((i11 >> 3) & 14) | 48);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = E.f5600a;
                c6994qI.t(objA);
            }
            g(c0D, (p308oi.l) objA, aVar3, n10, p8, hVar, c6994qI, (i11 & 57344) | (i11 & 7168) | BR.textColorOverride | 196608);
            aVar2 = aVar3;
            str2 = "AnimatedVisibility";
        } else {
            c6994qI.I();
            aVar2 = aVar;
            str2 = str;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new F(c1230b0, aVar2, n10, p8, str2, hVar, i10);
        }
    }

    public static final void f(boolean z10, O0.i iVar, N0 n10, P0 p8, String str, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        O0.i iVar2;
        int i12;
        String str2;
        O0.i iVar3;
        C6994q c6994qI = interfaceC6988n.i(1799879339);
        int i13 = (c6994qI.c(z10) ? 32 : 16) | i10;
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 = i13 | BR.showDescription;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = i13 | (c6994qI.O(iVar2) ? 256 : 128);
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(n10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.O(p8) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i15 = i12 | 196608;
        if (c6994qI.s(i15 & 1, (599185 & i15) != 599184)) {
            O0.i iVar4 = i14 != 0 ? O0.i.a.f14365a : iVar2;
            str2 = "AnimatedVisibility";
            I.C0 c0E = I.P0.e(Boolean.valueOf(z10), "AnimatedVisibility", c6994qI, ((i15 >> 3) & 14) | 48, 0);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = J.f5627a;
                c6994qI.t(objA);
            }
            g(c0E, (p308oi.l) objA, iVar4, n10, p8, hVar, c6994qI, (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | 196608);
            iVar3 = iVar4;
        } else {
            c6994qI.I();
            str2 = str;
            iVar3 = iVar2;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new K(z10, iVar3, n10, p8, str2, hVar, i10, i11);
        }
    }

    public static final void g(I.C0 c10, p308oi.l lVar, O0.i iVar, N0 n10, P0 p8, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        N0 n11;
        P0 p10;
        H0.h hVar2;
        C6994q c6994qI = interfaceC6988n.i(1706321816);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(lVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            n11 = n10;
            i11 |= c6994qI.O(n11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            n11 = n10;
        }
        if ((i10 & 24576) == 0) {
            p10 = p8;
            i11 |= c6994qI.O(p10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            p10 = p8;
        }
        if ((i10 & 196608) == 0) {
            hVar2 = hVar;
            i11 |= c6994qI.C(hVar2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            hVar2 = hVar;
        }
        if (c6994qI.s(i11 & 1, (74899 & i11) != 74898)) {
            int i12 = i11 & 112;
            int i13 = i11 & 14;
            boolean z10 = (i12 == 32) | (i13 == 4);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new O(lVar, c10);
                c6994qI.t(objA);
            }
            O0.i iVarA = p252m1.O.a(iVar, (p308oi.q) objA);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = P.f5681a;
                c6994qI.t(objA2);
            }
            a(c10, lVar, iVarA, n11, p10, (p308oi.p) objA2, hVar2, c6994qI, 196608 | i13 | i12 | (i11 & 7168) | (57344 & i11) | ((i11 << 6) & 29360128));
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Q(c10, lVar, iVar, n10, p8, hVar, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final EnumC1176m0 h(I.C0 c10, p308oi.l lVar, Object obj, InterfaceC6988n interfaceC6988n) {
        EnumC1176m0 enumC1176m0;
        interfaceC6988n.F(-422486745, c10);
        boolean zF = c10.f();
        C1230b0 c1230b0 = c10.f6558a;
        if (zF) {
            interfaceC6988n.P(-212166497);
            interfaceC6988n.J();
            if (((Boolean) lVar.invoke(obj)).booleanValue()) {
                enumC1176m0 = EnumC1176m0.Visible;
            } else {
                enumC1176m0 = ((Boolean) lVar.invoke(c1230b0.f6712b.getValue())).booleanValue() ? EnumC1176m0.PostExit : EnumC1176m0.PreEnter;
            }
        } else {
            interfaceC6988n.P(-211892364);
            Object objA = interfaceC6988n.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C4.f.h(Boolean.FALSE);
                interfaceC6988n.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            if (((Boolean) lVar.invoke(c1230b0.f6712b.getValue())).booleanValue()) {
                interfaceC7000t0.setValue(Boolean.TRUE);
            }
            if (((Boolean) lVar.invoke(obj)).booleanValue()) {
                enumC1176m0 = EnumC1176m0.Visible;
            } else {
                enumC1176m0 = ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? EnumC1176m0.PostExit : EnumC1176m0.PreEnter;
            }
            interfaceC6988n.J();
        }
        interfaceC6988n.M();
        return enumC1176m0;
    }
}
