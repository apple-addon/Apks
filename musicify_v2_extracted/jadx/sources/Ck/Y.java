package Ck;

import I.C1251m;
import O.D0;
import S.O0;
import S.T0;
import V.InterfaceC2530v;
import com.apple.android.music.library3.X0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.C6967e1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2291a;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2291a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0151  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void a(final InterfaceC2530v interfaceC2530v, final c0 state, final String key, O0.i iVar, boolean z10, O0.i iVar2, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar3;
        int i13;
        H0.h hVar2;
        int i14;
        O0.i.a aVar;
        int i15;
        int i16;
        O0.i iVar4;
        O0.i iVar5;
        final boolean z11;
        boolean zBooleanValue;
        O0.i iVarA;
        boolean z12;
        Object objA;
        final O0.i iVar6;
        final O0.i iVar7;
        boolean z13;
        Object objA2;
        S0 s0A0;
        int i17;
        kotlin.jvm.internal.l.g(interfaceC2530v, "<this>");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(key, "key");
        C6994q c6994qI = interfaceC6988n.i(1321412952);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(interfaceC2530v) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(state) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(key) ? 256 : 128;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & 3072) == 0) {
                iVar3 = iVar;
                i12 |= c6994qI.O(iVar3) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i13 = i12 | 24576;
            if ((196608 & i10) == 0) {
                i13 = 90112 | i12;
            }
            if ((1572864 & i10) == 0) {
                hVar2 = hVar;
                if (c6994qI.C(hVar2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i13 |= i17;
            } else {
                hVar2 = hVar;
            }
            if ((599187 & i13) == 599186 || !c6994qI.j()) {
                c6994qI.z0();
                i14 = i10 & 1;
                aVar = O0.i.a.f14365a;
                if (i14 != 0 || c6994qI.g0()) {
                    if (i18 != 0) {
                        iVar3 = aVar;
                    }
                    i15 = 32;
                    long j10 = 1;
                    O0.i iVarA2 = interfaceC2530v.a(C1251m.e(0.0f, 400.0f, null, 5), C1251m.e(0.0f, 400.0f, new O1.j((j10 << 32) | (j10 & 4294967295L)), 1), C1251m.e(0.0f, 400.0f, null, 5));
                    i16 = i13 & (-458753);
                    iVar4 = iVar3;
                    iVar5 = iVarA2;
                    z11 = true;
                } else {
                    c6994qI.I();
                    iVar5 = iVar2;
                    i16 = i13 & (-458753);
                    iVar4 = iVar3;
                    i15 = 32;
                    z11 = z10;
                }
                c6994qI.Z();
                p506z0.M mF = C4.f.f(new E(key, 0, state));
                zBooleanValue = ((Boolean) mF.getValue()).booleanValue();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zBooleanValue) {
                    c6994qI.P(-16669332);
                    O0.i iVarJ = X0.j(aVar);
                    c6994qI.P(-1663103542);
                    if ((i16 & 112) == i15) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z13 || objA2 == c0912a) {
                        objA2 = new Ba.f0(state, 1);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    iVarA = V0.L.a(iVarJ, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else if (key.equals(state.f2235s.getValue())) {
                    c6994qI.P(-16414264);
                    O0.i iVarJ2 = X0.j(aVar);
                    c6994qI.P(-1663095314);
                    if ((i16 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    if (z12 || objA == c0912a) {
                        objA = new W(state, 0);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    iVarA = V0.L.a(iVarJ2, (p308oi.l) objA);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-16142952);
                    c6994qI.Y(false);
                    iVarA = iVar5;
                }
                C1040z.a(state, key, iVar4.d1(iVarA), z11, ((Boolean) mF.getValue()).booleanValue(), hVar2, c6994qI, (i16 >> 3) & 466046);
                iVar6 = iVar4;
                iVar7 = iVar5;
            } else {
                c6994qI.I();
                z11 = z10;
                iVar7 = iVar2;
                iVar6 = iVar3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ck.X
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar3 = hVar;
                        Y.a(interfaceC2530v, state, key, iVar6, z11, iVar7, hVar3, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        iVar3 = iVar;
        i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            i13 = 90112 | i12;
        }
        if ((1572864 & i10) == 0) {
            hVar2 = hVar;
            if (c6994qI.C(hVar2)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i13 |= i17;
        } else {
            hVar2 = hVar;
        }
        if ((599187 & i13) == 599186) {
            c6994qI.z0();
            i14 = i10 & 1;
            aVar = O0.i.a.f14365a;
            if (i14 != 0) {
                if (i18 != 0) {
                    iVar3 = aVar;
                }
                i15 = 32;
                long j11 = 1;
                O0.i iVarA3 = interfaceC2530v.a(C1251m.e(0.0f, 400.0f, null, 5), C1251m.e(0.0f, 400.0f, new O1.j((j11 << 32) | (j11 & 4294967295L)), 1), C1251m.e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                iVar4 = iVar3;
                iVar5 = iVarA3;
                z11 = true;
            } else {
                if (i18 != 0) {
                    iVar3 = aVar;
                }
                i15 = 32;
                long j12 = 1;
                O0.i iVarA4 = interfaceC2530v.a(C1251m.e(0.0f, 400.0f, null, 5), C1251m.e(0.0f, 400.0f, new O1.j((j12 << 32) | (j12 & 4294967295L)), 1), C1251m.e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                iVar4 = iVar3;
                iVar5 = iVarA4;
                z11 = true;
            }
            c6994qI.Z();
            p506z0.M mF2 = C4.f.f(new E(key, 0, state));
            zBooleanValue = ((Boolean) mF2.getValue()).booleanValue();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (zBooleanValue) {
                c6994qI.P(-16669332);
                O0.i iVarJ3 = X0.j(aVar);
                c6994qI.P(-1663103542);
                if ((i16 & 112) == i15) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA2 = c6994qI.A();
                if (z13) {
                    objA2 = new Ba.f0(state, 1);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new Ba.f0(state, 1);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                iVarA = V0.L.a(iVarJ3, (p308oi.l) objA2);
                c6994qI.Y(false);
            } else if (key.equals(state.f2235s.getValue())) {
                c6994qI.P(-16414264);
                O0.i iVarJ4 = X0.j(aVar);
                c6994qI.P(-1663095314);
                if ((i16 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                if (z12) {
                    objA = new W(state, 0);
                    c6994qI.t(objA);
                } else {
                    objA = new W(state, 0);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                iVarA = V0.L.a(iVarJ4, (p308oi.l) objA);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-16142952);
                c6994qI.Y(false);
                iVarA = iVar5;
            }
            C1040z.a(state, key, iVar4.d1(iVarA), z11, ((Boolean) mF2.getValue()).booleanValue(), hVar2, c6994qI, (i16 >> 3) & 466046);
            iVar6 = iVar4;
            iVar7 = iVar5;
        } else {
            c6994qI.z0();
            i14 = i10 & 1;
            aVar = O0.i.a.f14365a;
            if (i14 != 0) {
                if (i18 != 0) {
                    iVar3 = aVar;
                }
                i15 = 32;
                long j13 = 1;
                O0.i iVarA5 = interfaceC2530v.a(C1251m.e(0.0f, 400.0f, null, 5), C1251m.e(0.0f, 400.0f, new O1.j((j13 << 32) | (j13 & 4294967295L)), 1), C1251m.e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                iVar4 = iVar3;
                iVar5 = iVarA5;
                z11 = true;
            } else {
                if (i18 != 0) {
                    iVar3 = aVar;
                }
                i15 = 32;
                long j14 = 1;
                O0.i iVarA6 = interfaceC2530v.a(C1251m.e(0.0f, 400.0f, null, 5), C1251m.e(0.0f, 400.0f, new O1.j((j14 << 32) | (j14 & 4294967295L)), 1), C1251m.e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                iVar4 = iVar3;
                iVar5 = iVarA6;
                z11 = true;
            }
            c6994qI.Z();
            p506z0.M mF3 = C4.f.f(new E(key, 0, state));
            zBooleanValue = ((Boolean) mF3.getValue()).booleanValue();
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            if (zBooleanValue) {
                c6994qI.P(-16669332);
                O0.i iVarJ5 = X0.j(aVar);
                c6994qI.P(-1663103542);
                if ((i16 & 112) == i15) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA2 = c6994qI.A();
                if (z13) {
                    objA2 = new Ba.f0(state, 1);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new Ba.f0(state, 1);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                iVarA = V0.L.a(iVarJ5, (p308oi.l) objA2);
                c6994qI.Y(false);
            } else if (key.equals(state.f2235s.getValue())) {
                c6994qI.P(-16414264);
                O0.i iVarJ6 = X0.j(aVar);
                c6994qI.P(-1663095314);
                if ((i16 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                if (z12) {
                    objA = new W(state, 0);
                    c6994qI.t(objA);
                } else {
                    objA = new W(state, 0);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                iVarA = V0.L.a(iVarJ6, (p308oi.l) objA);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-16142952);
                c6994qI.Y(false);
                iVarA = iVar5;
            }
            C1040z.a(state, key, iVar4.d1(iVarA), z11, ((Boolean) mF3.getValue()).booleanValue(), hVar2, c6994qI, (i16 >> 3) & 466046);
            iVar6 = iVar4;
            iVar7 = iVar5;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ck.X
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar3 = hVar;
                    Y.a(interfaceC2530v, state, key, iVar6, z11, iVar7, hVar3, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final c0 b(V.Z lazyGridState, p308oi.r onMove, InterfaceC6988n interfaceC6988n) {
        int i10 = 0;
        kotlin.jvm.internal.l.g(lazyGridState, "lazyGridState");
        kotlin.jvm.internal.l.g(onMove, "onMove");
        interfaceC6988n.P(1209098259);
        float f10 = 0;
        T0 t9 = new T0(f10, f10, f10, f10);
        float f11 = C1035u.f2411a;
        Object obj = InterfaceC6988n.a.f86081a;
        interfaceC6988n.P(-1246997158);
        boolean zO = interfaceC6988n.O(lazyGridState);
        Object objA = interfaceC6988n.A();
        if (zO || objA == obj) {
            objA = new V(lazyGridState, i10);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        u0 scroller = com.apple.android.music.library3.W.d(lazyGridState, (p308oi.a) objA, interfaceC6988n);
        t0 scrollMoveMode = t0.SWAP;
        O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        float fA1 = cVar.A1(f11);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            p506z0.S s10 = p506z0.V.f85954a;
            Object c6967e1 = new C6967e1(interfaceC6988n.p());
            interfaceC6988n.t(c6967e1);
            objA2 = c6967e1;
        }
        Nj.G scope = (Nj.G) objA2;
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(onMove, interfaceC6988n);
        O1.n layoutDirection = (O1.n) interfaceC6988n.y(C5675o0.f67971n);
        C1015a c1015a = new C1015a(cVar.A1(O0.d(t9, layoutDirection)), cVar.A1(O0.c(t9, layoutDirection)), cVar.A1(f10), cVar.A1(f10));
        interfaceC6988n.P(-1246964004);
        boolean zO2 = interfaceC6988n.O(scope) | interfaceC6988n.O(lazyGridState) | interfaceC6988n.d(f11) | interfaceC6988n.O(t9) | interfaceC6988n.O(scroller);
        Object objA3 = interfaceC6988n.A();
        if (zO2 || objA3 == obj) {
            kotlin.jvm.internal.l.g(scope, "scope");
            kotlin.jvm.internal.l.g(scroller, "scroller");
            kotlin.jvm.internal.l.g(scrollMoveMode, "scrollMoveMode");
            kotlin.jvm.internal.l.g(layoutDirection, "layoutDirection");
            Object c0Var = new c0(new b0(lazyGridState), scope, interfaceC7000t0J, fA1, c1015a, scroller, scrollMoveMode, layoutDirection, null, 768);
            interfaceC6988n.t(c0Var);
            objA3 = c0Var;
        }
        c0 c0Var2 = (c0) objA3;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return c0Var2;
    }
}
