package p132g0;

import G4.C1135c;
import H0.h;
import Nj.K;
import O0.i;
import S.C2076l;
import S1.T;
import U5.G;
import kotlin.Unit;
import p057cb.b1;
import p172i0.c;
import p172i0.g;
import p172i0.j;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.C7004v0;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.P0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final void a(final i iVar, final h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(790527681);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                C0 c10 = new C0(null, C7004v0.f86196a);
                c6994qI.t(c10);
                objA = c10;
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new s(interfaceC7000t0, 0);
                c6994qI.t(objA2);
            }
            final a aVar = (a) objA2;
            T t9 = o.f58430a;
            final c cVarB = g.b(k.f58420b, c6994qI, 6);
            F.b(new P0[]{j.f59407b.b(h.c(aVar, c6994qI, 2)), j.f59406a.b(cVarB)}, H0.i.c(1070596993, true, new p() { // from class: g0.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objA3 = interfaceC6988n2.A();
                        if (objA3 == InterfaceC6988n.a.f86081a) {
                            objA3 = new G(interfaceC7000t0, 8);
                            interfaceC6988n2.t(objA3);
                        }
                        i iVarA = C5460n0.a(iVar, (l) objA3);
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, true);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        i iVarC = O0.h.c(iVarA, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        E.a aVar2 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
                            throw null;
                        }
                        interfaceC6988n2.G();
                        if (interfaceC6988n2.g()) {
                            interfaceC6988n2.H(aVar2);
                        } else {
                            interfaceC6988n2.r();
                        }
                        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                        H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                        hVar.invoke(interfaceC6988n2, 0);
                        cVarB.b(aVar, interfaceC6988n2, 6);
                        interfaceC6988n2.u();
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b1(iVar, hVar, i10);
        }
    }

    public static final void b(i iVar, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(155925518);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            boolean z10 = c6994qI.y(j.f59406a) != null;
            boolean z11 = c6994qI.y(j.f59407b) != null;
            if (z10 && z11) {
                c6994qI.P(-1977187922);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, true);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = O0.h.c(iVar, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                C1135c.e((i11 >> 3) & 14, hVar, c6994qI, true, false);
            } else if (z10) {
                c6994qI.P(-1976997706);
                h.a(iVar, hVar, c6994qI, i11 & 126);
                c6994qI.Y(false);
            } else if (z11) {
                c6994qI.P(-1976846922);
                o.d(iVar, hVar, c6994qI, i11 & 126);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1976716505);
                a(iVar, hVar, c6994qI, i11 & 126);
                c6994qI.Y(false);
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new r(iVar, hVar, i10, 0);
        }
    }
}
