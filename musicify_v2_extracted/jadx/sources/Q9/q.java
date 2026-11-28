package Q9;

import E1.M;
import J3.C1366x;
import K.A0;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import com.apple.android.music.R;
import java.util.Iterator;
import java.util.List;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static final void a(n nVar, InterfaceC6988n interfaceC6988n, int i10) {
        n nVar2 = nVar;
        C6994q c6994qI = interfaceC6988n.i(549271825);
        if (((i10 | (c6994qI.O(nVar2) ? 4 : 2)) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarH = O0.h(C2062f1.e(aVar, 1.0f), 0.0f, r.f15777a, 1);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            Z0.c cVarA = p411u1.c.a(nVar2.f15769a, c6994qI, 0);
            InterfaceC5453k.a.f fVar = InterfaceC5453k.a.f64983e;
            E1 e10 = Rb.n.f17009d;
            A0.a(cVarA, null, O0.j(C2062f1.t(aVar, r.f15778b, 0.0f, 2), 0.0f, 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 11), null, fVar, 0.0f, new V0.r(((p036bc.a) c6994qI.y(e10)).f35667z, 5), c6994qI, 24632, 40);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            nVar2 = nVar;
            String strS = O1.q.s(c6994qI, nVar2.f15770b);
            E1 e11 = Rb.n.f17010e;
            S5.b(strS, null, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e11)).f35710n.d(c6994qI), c6994qI, 0, 0, 131066);
            S5.b(O1.q.s(c6994qI, nVar2.f15771c), null, ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e11)).l.d(c6994qI), c6994qI, 0, 0, 131066);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(nVar2, i10);
        }
    }

    public static final void b(int i10, O0.i iVar, List features, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(features, "features");
        C6994q c6994qI = interfaceC6988n.i(-1001787807);
        if ((((c6994qI.C(features) ? 4 : 2) | i10 | (c6994qI.O(iVar) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(1527888294);
            Iterator it = features.iterator();
            while (it.hasNext()) {
                a((n) it.next(), c6994qI, 0);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new o(i10, 0, features, iVar);
        }
    }
}
