package p378s7;

import E1.M;
import J3.C1366x;
import K.C1565w;
import K.U;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import Q9.k;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.D0;
import S.O0;
import S.Y0;
import S.r1;
import Sb.C2243n;
import U5.C2431e;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.ui.modal.L;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p252m1.C5467r0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p447w1.v;
import p453w7.i0;
import p506z0.A0;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {
    public static final void a(final List<z> actionList, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z11;
        l.g(actionList, "actionList");
        C6994q c6994qI = interfaceC6988n.i(-378323991);
        int i12 = (c6994qI.C(actionList) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16);
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (actionList.isEmpty()) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(i10, actionList, z10) { // from class: s7.A

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ List f75324a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ boolean f75325b;

                        {
                            this.f75324a = actionList;
                            this.f75325b = z10;
                        }

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            D.a(this.f75324a, this.f75325b, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994qI.P(978758716);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new A0(0);
                c6994qI.t(objA);
            }
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA;
            c6994qI.Y(false);
            i.a aVar = i.a.f14365a;
            i iVarH = O0.h(C2062f1.w(C2062f1.e(aVar, 1.0f), null, 3), 0.0f, E.f75330a, 1);
            C2057e.l lVar = C2057e.f18733c;
            boolean z12 = true;
            e.a aVar2 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar2, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarJ = O0.j(aVar, 0.0f, 0.0f, 0.0f, 10, 7);
            c6994qI.P(-820336633);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new k(8);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            i iVarB = v.b(iVarJ, false, (p308oi.l) objA2);
            String strS = q.s(c6994qI, R.string.quick_action_title);
            X xD = ((g) c6994qI.y(n.f17010e)).f35717u.d(c6994qI);
            E1 e10 = n.f17009d;
            InterfaceC6988n.a.C0912a c0912a2 = c0912a;
            S5.b(strS, iVarB, ((a) c6994qI.y(e10)).f35617D, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            c6994qI = c6994qI;
            float f10 = 1.0f;
            i iVarE = C2062f1.e(aVar, 1.0f);
            c6994qI.P(-820325371);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a2) {
                objA3 = new C2431e(interfaceC6996r0, 9);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            i iVarD1 = C1565w.b(C5467r0.a(iVarE, (p308oi.l) objA3), C2558y.b(((a) c6994qI.y(e10)).l, 0.05f), p003a0.h.a(15)).d1(new C2058e0(aVar2));
            C2103z c2103zA2 = C2099x.a(lVar, aVar2, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(-1565682580);
            Iterator it = actionList.iterator();
            int i13 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i14 = i13 + 1;
                if (i13 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                final z zVar = (z) next;
                int i15 = i0.f80492a;
                String str = zVar.f75451a;
                i iVarG = O0.g(C2062f1.f(C2062f1.e(aVar, f10), L.f50724n), L.f50723m, L.f50715d);
                c6994qI.P(-515583231);
                boolean zO = c6994qI.O(zVar) | ((i12 & 112) == 32 ? z12 : false);
                Object objA4 = c6994qI.A();
                if (zO || objA4 == c0912a2) {
                    objA4 = new p308oi.a() { // from class: s7.B
                        @Override // p308oi.a
                        public final Object invoke() {
                            z zVar2;
                            C2243n c2243n;
                            if (z10 && (c2243n = (zVar2 = zVar).f75454d) != null) {
                                c2243n.invoke(zVar2.f75453c, zVar2.f75451a);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                i iVarC3 = U.c(iVarG, false, null, null, (p308oi.a) objA4, 15);
                C2057e.k kVar = C2057e.f18731a;
                e.b bVar2 = c.a.f14348j;
                C2047a1 c2047a1A = Y0.a(kVar, bVar2, c6994qI, 0);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                i iVarC4 = h.c(iVarC3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
                H1.c(c2047a1A, cVar2, c6994qI);
                InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                H1.c(j0T3, eVar2, c6994qI);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf2, bVar3);
                InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a2);
                InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC4, dVar2, c6994qI);
                Z0.c cVarA = p411u1.c.a(zVar.f75452b, c6994qI, 0);
                Iterator it2 = it;
                int i16 = i13;
                i iVarA = S.J0.a(C2062f1.n(aVar, E.f75331b), 1.0f, false);
                e.b bVar4 = c.a.f14349k;
                i iVarD2 = iVarA.d1(new r1());
                E1 e11 = n.f17009d;
                InterfaceC6988n.a.C0912a c0912a3 = c0912a2;
                C6994q c6994q = c6994qI;
                R1.b(cVarA, null, iVarD2, ((a) c6994qI.y(e11)).l, c6994q, 56, 0);
                i iVarD3 = C2062f1.e(aVar, 1.0f).d1(new r1());
                C2103z c2103zA3 = C2099x.a(C2057e.f18733c, aVar2, c6994q, 0);
                int iHashCode4 = Long.hashCode(c6994q.f86140T);
                J0 j0T4 = c6994q.T();
                i iVarC5 = h.c(iVarD3, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar4);
                } else {
                    c6994q.r();
                }
                H1.c(c2103zA3, cVar2, c6994q);
                H1.c(j0T4, eVar2, c6994q);
                C1366x.f(iHashCode4, c6994q, bVar3, c6994q, c0784a2);
                H1.c(iVarC5, dVar2, c6994q);
                c6994q.P(1396161009);
                if (i16 > 0) {
                    i11 = 2;
                    z11 = false;
                    C1.a(O0.j(D0.c(C2062f1.v(C2062f1.e(aVar, 1.0f), bVar2, 2), 0.0f, (-L.f50721j) / 2, z12 ? 1 : 0), 12, 0.0f, 0.0f, 0.0f, 14), M.f(c6994q, R.dimen.line_divider_stroke), 0L, c6994q, 6, 4);
                } else {
                    i11 = 2;
                    z11 = false;
                }
                c6994q.Y(false);
                c6994q.P(1396178329);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                i iVarV = C2062f1.v(C2062f1.e(new C2100x0(1.0f, true), 1.0f), bVar4, i11);
                float f11 = 12;
                S5.b(zVar.f75451a, O0.j(iVarV, f11, 0.0f, f11, 0.0f, 10), ((a) c6994q.y(e11)).l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((g) c6994q.y(n.f17010e)).f35713q.d(c6994q), c6994q, 0, 24576, 114680);
                c6994qI = c6994q;
                F9.k.g(c6994qI, false, true, true);
                f10 = 1.0f;
                z12 = true;
                i13 = i14;
                it = it2;
                c0912a2 = c0912a3;
            }
            boolean z13 = z12;
            F9.k.g(c6994qI, false, z13, z13);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(i10, actionList, z10) { // from class: s7.C

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f75328a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f75329b;

                {
                    this.f75328a = actionList;
                    this.f75329b = z10;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    D.a(this.f75328a, this.f75329b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
