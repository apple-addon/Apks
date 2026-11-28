package Wb;

import G4.C1135c;
import I.B0;
import J3.C1366x;
import K.C1565w;
import K.U;
import Nj.C1699g;
import Nj.G;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.D0;
import S.M0;
import Sb.C2223k0;
import V0.L;
import V0.a0;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p173i1.C5058o;
import p173i1.M;
import p252m1.C5467r0;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5440d0;
import p252m1.O;
import p252m1.Z;
import p252m1.y0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.A0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final void a(final C2667a c2667a, final boolean z10, final p308oi.a<Float> aVar, final p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1517820269);
        int i11 = i10 | (c6994qI.O(c2667a) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(aVar) ? 256 : 128) | (c6994qI.C(aVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarC = U.c(C1565w.b(C2062f1.d(aVar3, 1.0f), c2667a.f24859a, a0.f23213a), z10, null, null, aVar2, 14);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(-260718003);
            boolean z11 = (i11 & 896) == 256;
            Object objA = c6994qI.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new M0(aVar, 5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(aVar3, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c2667a.f24860b.invoke(c6994qI, 0);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, aVar, aVar2, i10) { // from class: Wb.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f24874b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f24875c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f24876d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar5 = this.f24875c;
                    p308oi.a aVar6 = this.f24876d;
                    r.a(this.f24873a, this.f24874b, aVar5, aVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(O0.i.a aVar, int i10, final s coordinator, final List startActions, final List endActions, final boolean z10, C2668b c2668b, H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11) {
        Boolean bool;
        int i12;
        boolean z11;
        final A a10;
        Object oVar;
        C c10;
        s sVar;
        final s sVar2;
        C2668b c2668b2;
        final G scope;
        final int i13;
        InterfaceC6988n.a.C0912a c0912a;
        C6994q c6994q;
        boolean z12;
        final O0.i.a aVar2;
        final C2668b c2668b3;
        final H0.h hVar2 = hVar;
        kotlin.jvm.internal.l.g(coordinator, "coordinator");
        kotlin.jvm.internal.l.g(startActions, "startActions");
        kotlin.jvm.internal.l.g(endActions, "endActions");
        C6994q c6994qI = interfaceC6988n.i(679673084);
        int i14 = i11 | 6;
        if ((i11 & 48) == 0) {
            i14 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i14 |= c6994qI.O(coordinator) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c6994qI.C(startActions) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= c6994qI.C(endActions) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i14 |= c6994qI.c(z10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i15 = i14 | 1572864;
        if ((12582912 & i11) == 0) {
            i15 |= c6994qI.C(hVar2) ? 8388608 : 4194304;
        }
        int i16 = i15;
        if ((4793491 & i16) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c2668b3 = c2668b;
            i13 = i10;
            c6994q = c6994qI;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            C2668b c2668b4 = new C2668b(0);
            final int size = startActions.size();
            final int size2 = endActions.size();
            c6994qI.P(884621913);
            c6994qI.P(1602715752);
            boolean z13 = (((i16 >> 12) & 896) ^ BR.showDescription) > 256 && c6994qI.O(c2668b4);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (z13 || objA == c0912a2) {
                objA = new A(size, size2, c2668b4);
                c6994qI.t(objA);
            }
            final A a11 = (A) objA;
            c6994qI.Y(false);
            c6994qI.P(1602718806);
            boolean zO = c6994qI.O(a11) | c6994qI.e(size) | c6994qI.e(size2);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a2) {
                objA2 = new p308oi.a() { // from class: Wb.B
                    @Override // p308oi.a
                    public final Object invoke() {
                        A a12 = a11;
                        A0 a13 = a12.f24845b;
                        int iP = a13.p();
                        int i17 = size;
                        if (i17 != iP) {
                            a13.f(i17);
                        }
                        A0 a14 = a12.f24846c;
                        int iP2 = a14.p();
                        int i18 = size2;
                        if (i18 != iP2) {
                            a14.f(i18);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            S s10 = V.f85954a;
            c6994qI.D((p308oi.a) objA2);
            c6994qI.Y(false);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a2) {
                objA3 = B0.f(c6994qI.p(), c6994qI);
            }
            G g10 = (G) objA3;
            Integer numValueOf = Integer.valueOf(i10);
            c6994qI.P(-1582227544);
            int i17 = i16 & 896;
            int i18 = i16 & 112;
            boolean zO2 = (i17 == 256) | (i18 == 32) | c6994qI.O(a11);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a2) {
                objA4 = new m(i10, coordinator, a11, null);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            int i19 = i16 >> 6;
            V.f(coordinator, numValueOf, (p308oi.p) objA4, c6994qI);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(-1582213915);
            boolean zO3 = ((i16 & 458752) == 131072) | c6994qI.O(a11) | (i17 == 256) | (i18 == 32);
            Object objA5 = c6994qI.A();
            if (zO3 || objA5 == c0912a2) {
                bool = boolValueOf;
                i12 = i17;
                z11 = false;
                n nVar = new n(z10, a11, coordinator, i10, null);
                a10 = a11;
                c6994qI.t(nVar);
                objA5 = nVar;
            } else {
                bool = boolValueOf;
                i12 = i17;
                a10 = a11;
                z11 = false;
            }
            c6994qI.Y(z11);
            V.g(bool, (p308oi.p) objA5, c6994qI);
            C c11 = (C) a10.f24854k.getValue();
            c6994qI.P(-1582203096);
            int i20 = i12;
            boolean zO4 = c6994qI.O(a10) | c6994qI.C(startActions) | c6994qI.C(endActions) | (i18 == 32 ? true : z11) | (i20 == 256 ? true : z11);
            Object objA6 = c6994qI.A();
            if (zO4 || objA6 == c0912a2) {
                c10 = c11;
                oVar = new o(a10, startActions, endActions, i10, coordinator, null);
                sVar = coordinator;
                c6994qI.t(oVar);
            } else {
                c10 = c11;
                oVar = objA6;
                sVar = coordinator;
            }
            c6994qI.Y(z11);
            V.g(c10, (p308oi.p) oVar, c6994qI);
            O0.i iVarE = C2062f1.e(aVar3, 1.0f);
            c6994qI.P(-1582177175);
            boolean zO5 = c6994qI.O(a10);
            Object objA7 = c6994qI.A();
            if (zO5 || objA7 == c0912a2) {
                objA7 = new Aa.a(a10, 5);
                c6994qI.t(objA7);
            }
            c6994qI.Y(z11);
            O0.i iVarA = C5467r0.a(iVarE, (p308oi.l) objA7);
            if (z10) {
                kotlin.jvm.internal.l.g(iVarA, "<this>");
                scope = g10;
                kotlin.jvm.internal.l.g(scope, "scope");
                Object[] objArr = {a10, sVar, Integer.valueOf(i10), c2668b4, scope};
                s sVar3 = sVar;
                u uVar = new u(a10, sVar3, i10, scope, c2668b4);
                sVar2 = sVar3;
                i13 = i10;
                c2668b2 = c2668b4;
                C5058o c5058o = M.f59444a;
                iVarA = iVarA.d1(new p173i1.L(null, null, objArr, uVar, 3));
            } else {
                sVar2 = sVar;
                c2668b2 = c2668b4;
                scope = r16;
                i13 = i10;
            }
            O0.e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, z11);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf2, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            c6994qI.P(-500133076);
            if (z10) {
                O0.i iVarB = c2086q.b();
                c6994qI.P(-500125413);
                boolean zC = (i18 == 32) | c6994qI.C(scope) | c6994qI.O(a10) | (i20 == 256);
                Object objA8 = c6994qI.A();
                c0912a = c0912a2;
                if (zC || objA8 == c0912a) {
                    objA8 = new p308oi.l() { // from class: Wb.f
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            int i21 = i13;
                            G g11 = scope;
                            s sVar4 = sVar2;
                            A a12 = a10;
                            C2667a action = (C2667a) obj;
                            kotlin.jvm.internal.l.g(action, "action");
                            action.toString();
                            try {
                                action.f24861c.invoke();
                                C1699g.c(g11, null, null, new p(a12, null), 3);
                                return Unit.f62964a;
                            } finally {
                                sVar4.a(i21);
                            }
                        }
                    };
                    c6994qI.t(objA8);
                }
                p308oi.l lVar = (p308oi.l) objA8;
                z12 = false;
                c6994qI.Y(false);
                c6994q = c6994qI;
                A a12 = a10;
                c(iVarB, startActions, endActions, a12, lVar, c6994q, i19 & 1008);
                a10 = a12;
            } else {
                c0912a = c0912a2;
                c6994q = c6994qI;
                z12 = false;
            }
            c6994q.Y(z12);
            c6994q.P(-500107169);
            boolean zO6 = c6994q.O(a10);
            Object objA9 = c6994q.A();
            if (zO6 || objA9 == c0912a) {
                objA9 = new C2223k0(a10, 2);
                c6994q.t(objA9);
            }
            c6994q.Y(false);
            O0.i iVarA2 = D0.a(aVar3, (p308oi.l) objA9);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(c6994q.f86140T);
            J0 j0T2 = c6994q.T();
            O0.i iVarC2 = O0.h.c(iVarA2, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar4);
            } else {
                c6994q.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994q);
            H1.c(j0T2, eVar2, c6994q);
            C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC2, dVar, c6994q);
            hVar2 = hVar;
            C1135c.e((i16 >> 21) & 14, hVar2, c6994q, true, true);
            aVar2 = aVar3;
            c2668b3 = c2668b2;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final int i21 = i13;
            s0A0.f85921d = new p308oi.p() { // from class: Wb.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    H0.h hVar3 = hVar2;
                    r.b(aVar2, i21, coordinator, startActions, endActions, z10, c2668b3, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v28 */
    public static final void c(final O0.i iVar, final List startActions, final List endActions, final A a10, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final A a11;
        p308oi.l lVar2;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1085817704);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(iVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(startActions) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(endActions) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(a10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(lVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            a11 = a10;
            lVar2 = lVar;
            c6994q = c6994qI;
        } else {
            final C c10 = (C) a10.f24852i.getValue();
            if (c10 == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Wb.h
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            A a12 = a10;
                            p308oi.l lVar3 = lVar;
                            r.c(iVar, startActions, endActions, a12, lVar3, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            kotlin.jvm.internal.l.g(startActions, "startActions");
            kotlin.jvm.internal.l.g(endActions, "endActions");
            List list = c10 == C.Start ? startActions : endActions;
            if (list.isEmpty()) {
                S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new i(iVar, startActions, endActions, a10, lVar, i10, 0);
                    return;
                }
                return;
            }
            a11 = a10;
            lVar2 = lVar;
            c6994qI.P(-88268621);
            int i12 = i11 & 7168;
            boolean z10 = false;
            boolean z11 = i12 == 2048;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11 || objA == c0912a) {
                objA = new R4.j(a11, 2);
                c6994qI.t(objA);
            }
            final p308oi.l lVar3 = (p308oi.l) objA;
            c6994qI.Y(false);
            O0.i iVarA = O.a(iVar, new p308oi.q() { // from class: Wb.d
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC5440d0 layout = (InterfaceC5440d0) obj;
                    Z measurable = (Z) obj2;
                    O1.a aVar = (O1.a) obj3;
                    kotlin.jvm.internal.l.g(layout, "$this$layout");
                    kotlin.jvm.internal.l.g(measurable, "measurable");
                    final int iH = O1.a.d(aVar.f14391a) ? O1.a.h(aVar.f14391a) : 0;
                    final int iIntValue = ((Number) lVar3.invoke(Integer.valueOf(iH))).intValue();
                    final y0 y0VarZ = measurable.z(O1.a.a(aVar.f14391a, iIntValue, iIntValue, 0, 0, 12));
                    int i13 = y0VarZ.f65020b;
                    final C c11 = c10;
                    return layout.G0(iH, i13, p042bi.y.f36259a, new p308oi.l() { // from class: Wb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj4) {
                            y0.a layout2 = (y0.a) obj4;
                            kotlin.jvm.internal.l.g(layout2, "$this$layout");
                            layout2.h(y0VarZ, c11 == C.Start ? 0 : iH - iIntValue, 0, 0.0f);
                            return Unit.f62964a;
                        }
                    });
                }
            });
            c6994qI.P(-88252737);
            boolean zO = (i12 == 2048) | c6994qI.O(c10);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new q(a11, c10);
                c6994qI.t(objA2);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA2;
            c6994qI.Y(false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(2105298091);
            final int i13 = 0;
            for (Object obj : list) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                C2667a c2667a = (C2667a) obj;
                int iA = a11.a(c10);
                C c11 = C.Start;
                boolean z12 = (a11.f(c10, i13) >= (c10 == c11 ? ((Number) a11.f24850g.getValue()).intValue() : ((Number) a11.f24851h.getValue()).intValue()) || (((Boolean) a11.f24853j.getValue()).booleanValue() && !(i13 == (c10 == c11 ? z10 : iA + (-1)) ? true : z10))) ? z10 : true;
                c6994qI.P(-1024131724);
                boolean zO2 = (i12 == 2048 ? true : z10) | c6994qI.O(c10) | c6994qI.e(i13);
                Object objA3 = c6994qI.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new p308oi.a() { // from class: Wb.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            A a12 = a11;
                            C c12 = c10;
                            float fE = a12.e();
                            float fG = 0.0f;
                            if (fE > 0.0f) {
                                int i15 = i13;
                                fG = p425ui.j.g((a12.d() - (a12.f(c12, i15) * fE)) / fE, 0.0f, 1.0f);
                                if (i15 != (c12 == C.Start ? 0 : a12.a(c12) - 1)) {
                                    fG *= 1.0f - a12.c(c12);
                                }
                            }
                            return Float.valueOf(fG);
                        }
                    };
                    c6994qI.t(objA3);
                }
                p308oi.a aVar2 = (p308oi.a) objA3;
                c6994qI.Y(z10);
                c6994qI.P(-1024129435);
                boolean zO3 = ((57344 & i11) == 16384 ? true : z10) | c6994qI.O(c2667a);
                Object objA4 = c6994qI.A();
                if (zO3 || objA4 == c0912a) {
                    objA4 = new k(lVar2, 0, c2667a);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(z10);
                InterfaceC6988n.a.C0912a c0912a2 = c0912a;
                C6994q c6994q2 = c6994qI;
                a(c2667a, z12, aVar2, (p308oi.a) objA4, c6994q2, 0);
                c6994qI = c6994q2;
                i13 = i14;
                z10 = z10;
                c0912a = c0912a2;
            }
            c6994q = c6994qI;
            c6994q.Y(z10);
            c6994q.Y(true);
        }
        S0 s0A2 = c6994q.a0();
        if (s0A2 != null) {
            final A a12 = a11;
            final p308oi.l lVar4 = lVar2;
            s0A2.f85921d = new p308oi.p() { // from class: Wb.l
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    A a13 = a12;
                    p308oi.l lVar5 = lVar4;
                    r.c(iVar, startActions, endActions, a13, lVar5, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
