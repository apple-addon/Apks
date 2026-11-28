package Sb;

import J3.C1344j;
import S.C2062f1;
import S.C2076l;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C6522w3;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E1 {
    public static final void a(O0.i iVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(1506161616);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        }
        if ((i12 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            b(C2062f1.d(iVar, 1.0f), c6994qI, 0, 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new D1(i10, i11, iVar);
        }
    }

    public static final void b(O0.i iVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(832152149);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        }
        if ((i12 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.e eVar = O0.c.a.f14343e;
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            c6994qI.P(-982885922);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar = (Q.k) objA;
            Object objD = J3.C.d(-982882695, c6994qI, false);
            if (objD == c0912a) {
                objD = new B1(0);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            O0.i iVarB = K.U.b(iVarE, kVar, null, false, null, (p308oi.a) objD, 28);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C6522w3.a(null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0.0f, 0L, 0, 0.0f, c6994qI, 0, 61);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1(i10, i11, iVar);
        }
    }
}
