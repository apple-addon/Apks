package vj;

import Ei.B;
import Ei.C1089w;
import Ei.EnumC1073f;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.g0;
import J3.C1330c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.G;
import p426uj.AbstractC6312d;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.C6322n;
import p426uj.C6332y;
import p426uj.H;
import p426uj.K;
import p426uj.L;
import p426uj.Q;
import p426uj.W;
import p426uj.Y;
import p426uj.a0;
import p426uj.d0;
import p426uj.f0;
import p426uj.k0;
import p426uj.m0;
import p426uj.o0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface b extends p484xj.m {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean A(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                return p133g1.c.l((AbstractC6333z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean B(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                InterfaceC1075h interfaceC1075hD = ((Y) receiver).d();
                InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
                return (interfaceC1072e != null ? interfaceC1072e.T() : null) instanceof C1089w;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean C(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return receiver instanceof p190ij.q;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean D(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return receiver instanceof C6332y;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean E(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            return (receiver instanceof H) && ((H) receiver).I0();
        }

        public static boolean F(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return Bi.m.J((Y) receiver, Bi.s.a.f1521b);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean G(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                return m0.e((AbstractC6333z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean H(p484xj.h receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                return Bi.m.H((AbstractC6333z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean I(p484xj.c cVar) {
            if (cVar instanceof i) {
                return ((i) cVar).f77912g;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(cVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, cVar.getClass(), sb2).toString());
        }

        public static boolean J(p484xj.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof d0) {
                return ((d0) receiver).b();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean K(p484xj.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                AbstractC6333z abstractC6333z = (AbstractC6333z) receiver;
                if (abstractC6333z instanceof AbstractC6312d) {
                    return true;
                }
                return (abstractC6333z instanceof C6322n) && (((C6322n) abstractC6333z).f77070b instanceof AbstractC6312d);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean L(p484xj.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                AbstractC6333z abstractC6333z = (AbstractC6333z) receiver;
                if (abstractC6333z instanceof Q) {
                    return true;
                }
                return (abstractC6333z instanceof C6322n) && (((C6322n) abstractC6333z).f77070b instanceof Q);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static H M(p484xj.d dVar) {
            if (dVar instanceof AbstractC6327t) {
                return ((AbstractC6327t) dVar).f77077b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(dVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, dVar.getClass(), sb2).toString());
        }

        public static o0 N(p484xj.c cVar) {
            if (cVar instanceof i) {
                return ((i) cVar).f77909d;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(cVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, cVar.getClass(), sb2).toString());
        }

        public static o0 O(p484xj.f fVar) {
            if (fVar instanceof o0) {
                return L.a((o0) fVar, false);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(fVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, fVar.getClass(), sb2).toString());
        }

        public static int P(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return ((Y) receiver).getParameters().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static Collection<p484xj.f> Q(b bVar, p484xj.g gVar) {
            Y yZ = bVar.z(gVar);
            if (yZ instanceof p190ij.q) {
                return ((p190ij.q) yZ).f59912a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(gVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, gVar.getClass(), sb2).toString());
        }

        public static d0 R(p170hj.b receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof m) {
                return ((m) receiver).f77917a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static c S(b bVar, p484xj.g gVar) {
            if (gVar instanceof H) {
                AbstractC6333z abstractC6333z = (AbstractC6333z) gVar;
                return new c(bVar, k0.e(a0.f77035b.a(abstractC6333z.n0(), abstractC6333z.y())));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(gVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, gVar.getClass(), sb2).toString());
        }

        public static Collection T(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                Collection<AbstractC6333z> collectionB = ((Y) receiver).b();
                kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
                return collectionB;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static Y U(p484xj.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                return ((H) receiver).n0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static m V(p484xj.c receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f77908c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static H W(p484xj.d dVar) {
            if (dVar instanceof AbstractC6327t) {
                return ((AbstractC6327t) dVar).f77078c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(dVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, dVar.getClass(), sb2).toString());
        }

        public static H X(p484xj.g receiver, boolean z10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                return ((H) receiver).L0(z10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p484xj.f Y(b bVar, p484xj.f fVar) {
            if (fVar instanceof p484xj.g) {
                return bVar.o0((p484xj.g) fVar);
            }
            if (!(fVar instanceof p484xj.d)) {
                throw new IllegalStateException("sealed");
            }
            p484xj.d dVar = (p484xj.d) fVar;
            return bVar.c(bVar.o0(bVar.L(dVar)), bVar.o0(bVar.K(dVar)));
        }

        public static boolean a(p484xj.k c10, p484xj.k c11) {
            kotlin.jvm.internal.l.g(c10, "c1");
            kotlin.jvm.internal.l.g(c11, "c2");
            if (!(c10 instanceof Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(c10);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(G.f62970a, c10.getClass(), sb2).toString());
            }
            if (c11 instanceof Y) {
                return c10.equals(c11);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(c11);
            sb3.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, c11.getClass(), sb3).toString());
        }

        public static int b(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                return ((AbstractC6333z) receiver).y().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p484xj.i c(p484xj.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                return (p484xj.i) receiver;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p484xj.c d(b bVar, p484xj.h receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                if (receiver instanceof K) {
                    return bVar.T(((K) receiver).f77008b);
                }
                if (receiver instanceof i) {
                    return (i) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static C6322n e(p484xj.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof H) {
                if (receiver instanceof C6322n) {
                    return (C6322n) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p426uj.r f(AbstractC6327t abstractC6327t) {
            if (abstractC6327t instanceof p426uj.r) {
                return (p426uj.r) abstractC6327t;
            }
            return null;
        }

        public static AbstractC6327t g(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                o0 o0VarK0 = ((AbstractC6333z) receiver).K0();
                if (o0VarK0 instanceof AbstractC6327t) {
                    return (AbstractC6327t) o0VarK0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static H h(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                o0 o0VarK0 = ((AbstractC6333z) receiver).K0();
                if (o0VarK0 instanceof H) {
                    return (H) o0VarK0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static f0 i(p484xj.f receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                return D1.c.d((AbstractC6333z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0022  */
        public static H j(p484xj.g gVar, p484xj.b status) {
            ArrayList arrayList;
            p484xj.b bVar;
            kotlin.jvm.internal.l.g(status, "status");
            if (!(gVar instanceof H)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(gVar);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(G.f62970a, gVar.getClass(), sb2).toString());
            }
            H h3 = (H) gVar;
            k kVar = null;
            if (h3.y().size() != h3.n0().getParameters().size()) {
                arrayList = null;
            } else {
                List<d0> listY = h3.y();
                List<d0> list = listY;
                if ((list instanceof Collection) && list.isEmpty()) {
                    arrayList = null;
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((d0) it.next()).c() != p0.INVARIANT) {
                            List<g0> parameters = h3.n0().getParameters();
                            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                            ArrayList<Pair> arrayListU0 = p042bi.v.U0(list, parameters);
                            arrayList = new ArrayList(p042bi.p.A(arrayListU0, 10));
                            for (Pair pair : arrayListU0) {
                                d0 d0VarD = (d0) pair.component1();
                                g0 g0Var = (g0) pair.component2();
                                if (d0VarD.c() == p0.INVARIANT) {
                                    bVar = status;
                                } else {
                                    o0 o0VarK0 = (d0VarD.b() || d0VarD.c() != p0.IN_VARIANCE) ? null : d0VarD.getType().K0();
                                    kotlin.jvm.internal.l.d(g0Var);
                                    bVar = status;
                                    d0VarD = D1.c.d(new i(bVar, new m(d0VarD, kVar, g0Var, 6), o0VarK0, (W) null, false, 56));
                                }
                                arrayList.add(d0VarD);
                                status = bVar;
                            }
                            k0 k0VarE = k0.e(a0.f77035b.a(h3.n0(), arrayList));
                            int size = listY.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                d0 d0Var = listY.get(i10);
                                d0 d0Var2 = (d0) arrayList.get(i10);
                                if (d0Var.c() != p0.INVARIANT) {
                                    List<AbstractC6333z> upperBounds = h3.n0().getParameters().get(i10).getUpperBounds();
                                    kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<T> it2 = upperBounds.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(e.a.f77904b.h1(k0VarE.h((AbstractC6333z) it2.next(), p0.INVARIANT).K0()));
                                    }
                                    if (!d0Var.b() && d0Var.c() == p0.OUT_VARIANCE) {
                                        arrayList2.add(e.a.f77904b.h1(d0Var.getType().K0()));
                                    }
                                    AbstractC6333z type = d0Var2.getType();
                                    kotlin.jvm.internal.l.e(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                                    m mVar = ((i) type).f77908c;
                                    mVar.getClass();
                                    mVar.f77918b = new l(arrayList2);
                                }
                            }
                        }
                    }
                    arrayList = null;
                }
            }
            if (arrayList != null) {
                return C.c(h3.U(), h3.n0(), arrayList, h3.I0(), null);
            }
            return null;
        }

        public static p484xj.b k(p484xj.c receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f77907b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static o0 l(b bVar, p484xj.h lowerBound, p484xj.h upperBound) {
            kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
            kotlin.jvm.internal.l.g(upperBound, "upperBound");
            if (!(lowerBound instanceof H)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(bVar);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(G.f62970a, bVar.getClass(), sb2).toString());
            }
            if (upperBound instanceof H) {
                return C.a((H) lowerBound, (H) upperBound);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(bVar);
            sb3.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, bVar.getClass(), sb3).toString());
        }

        public static p484xj.j m(p484xj.f receiver, int i10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC6333z) {
                return ((AbstractC6333z) receiver).y().get(i10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p484xj.l n(p484xj.k receiver, int i10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                g0 g0Var = ((Y) receiver).getParameters().get(i10);
                kotlin.jvm.internal.l.f(g0Var, "get(...)");
                return g0Var;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static o0 o(b bVar, p484xj.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (bVar.p(receiver)) {
                return null;
            }
            if (receiver instanceof d0) {
                return ((d0) receiver).getType().K0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static g0 p(p484xj.p pVar) {
            if (pVar instanceof p) {
                return ((p) pVar).a();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(pVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, pVar.getClass(), sb2).toString());
        }

        public static g0 q(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                InterfaceC1075h interfaceC1075hD = ((Y) receiver).d();
                if (interfaceC1075hD instanceof g0) {
                    return (g0) interfaceC1075hD;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p484xj.q r(p484xj.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof d0) {
                p0 p0VarC = ((d0) receiver).c();
                kotlin.jvm.internal.l.f(p0VarC, "getProjectionKind(...)");
                return p484xj.n.a(p0VarC);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static p484xj.q s(p484xj.l receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof g0) {
                p0 p0VarB = ((g0) receiver).B();
                kotlin.jvm.internal.l.f(p0VarB, "getVariance(...)");
                return p484xj.n.a(p0VarB);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean t(AbstractC6333z receiver, p087dj.c fqName) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            kotlin.jvm.internal.l.g(fqName, "fqName");
            return receiver.getAnnotations().c0(fqName);
        }

        public static boolean u(p484xj.l lVar, p484xj.k kVar) {
            if (!(lVar instanceof g0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(lVar);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(G.f62970a, lVar.getClass(), sb2).toString());
            }
            g0 g0Var = (g0) lVar;
            if (kVar == null ? true : kVar instanceof Y) {
                return D1.c.q(g0Var, (Y) kVar, 4);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(g0Var);
            sb3.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, g0Var.getClass(), sb3).toString());
        }

        public static boolean v(p484xj.g a10, p484xj.g b10) {
            kotlin.jvm.internal.l.g(a10, "a");
            kotlin.jvm.internal.l.g(b10, "b");
            if (!(a10 instanceof H)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(a10);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(G.f62970a, a10.getClass(), sb2).toString());
            }
            if (b10 instanceof H) {
                return ((H) a10).y() == ((H) b10).y();
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(b10);
            sb3.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, b10.getClass(), sb3).toString());
        }

        public static boolean w(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return Bi.m.J((Y) receiver, Bi.s.a.f1519a);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean x(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return ((Y) receiver).d() instanceof InterfaceC1072e;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }

        public static boolean y(p484xj.k kVar) {
            if (kVar instanceof Y) {
                InterfaceC1075h interfaceC1075hD = ((Y) kVar).d();
                InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
                return (interfaceC1072e == null || interfaceC1072e.p() != B.FINAL || interfaceC1072e.getKind() == EnumC1073f.ENUM_CLASS || interfaceC1072e.getKind() == EnumC1073f.ENUM_ENTRY || interfaceC1072e.getKind() == EnumC1073f.ANNOTATION_CLASS) ? false : true;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(kVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, kVar.getClass(), sb2).toString());
        }

        public static boolean z(p484xj.k receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Y) {
                return ((Y) receiver).e();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
        }
    }

    H K(p484xj.d dVar);

    H L(p484xj.d dVar);

    H b(AbstractC6333z abstractC6333z);

    o0 c(p484xj.h hVar, p484xj.h hVar2);

    H o0(p484xj.g gVar);
}
