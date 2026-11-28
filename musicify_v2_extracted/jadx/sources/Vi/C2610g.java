package Vi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.g0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.m0;
import p426uj.o0;
import p426uj.p0;

/* JADX INFO: renamed from: Vi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2610g {

    /* JADX INFO: renamed from: Vi.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o0 f24310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24311b;

        public a(o0 o0Var, int i10) {
            this.f24310a = o0Var;
            this.f24311b = i10;
        }
    }

    /* JADX INFO: renamed from: Vi.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p426uj.H f24312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f24314c;

        public b(p426uj.H h3, int i10, boolean z10) {
            this.f24312a = h3;
            this.f24313b = i10;
            this.f24314c = z10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v28 */
    public static b a(p426uj.H h3, C2605b c2605b, int i10, b0 b0Var, boolean z10, boolean z11) {
        InterfaceC1072e interfaceC1072eA;
        Boolean bool;
        p426uj.Y yN0;
        a aVar;
        p426uj.d0 d0VarJ;
        C2605b c2605b2 = c2605b;
        ?? r10 = 0;
        kotlin.jvm.internal.l.g(b0Var, "<this>");
        b0 b0Var2 = b0.INFLEXIBLE;
        boolean z12 = b0Var != b0Var2;
        boolean z13 = (z11 && z10) ? false : true;
        o0 o0Var = null;
        if (!z12 && h3.y().isEmpty()) {
            return new b(null, 1, false);
        }
        InterfaceC1075h interfaceC1075hD = h3.n0().d();
        if (interfaceC1075hD == null) {
            return new b(null, 1, false);
        }
        C2611h c2611h = (C2611h) c2605b2.invoke(Integer.valueOf(i10));
        C2609f c2609f = d0.f24305a;
        if (b0Var == b0Var2 || !(interfaceC1075hD instanceof InterfaceC1072e)) {
            interfaceC1072eA = null;
        } else if (c2611h.f24317b == EnumC2612i.READ_ONLY && b0Var == b0.FLEXIBLE_LOWER) {
            InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1075hD;
            String str = Di.c.f2901a;
            p087dj.d dVarG = p151gj.h.g(interfaceC1072e);
            HashMap<p087dj.d, p087dj.c> map = Di.c.f2910j;
            if (map.containsKey(dVarG)) {
                p087dj.c cVar = map.get(p151gj.h.g(interfaceC1072e));
                if (cVar == null) {
                    throw new IllegalArgumentException("Given class " + interfaceC1072e + " is not a mutable collection");
                }
                interfaceC1072eA = p232kj.d.e(interfaceC1072e).j(cVar);
            } else if (c2611h.f24317b == EnumC2612i.MUTABLE) {
                interfaceC1072eA = null;
            } else {
                interfaceC1072eA = null;
            }
        } else if (c2611h.f24317b == EnumC2612i.MUTABLE || b0Var != b0.FLEXIBLE_UPPER) {
            interfaceC1072eA = null;
        } else {
            InterfaceC1072e interfaceC1072e2 = (InterfaceC1072e) interfaceC1075hD;
            String str2 = Di.c.f2901a;
            if (Di.c.f2911k.containsKey(p151gj.h.g(interfaceC1072e2))) {
                interfaceC1072eA = Di.d.a(interfaceC1072e2);
            } else {
                interfaceC1072eA = null;
            }
        }
        if (b0Var == b0Var2) {
            bool = null;
        } else {
            EnumC2614k enumC2614k = c2611h.f24316a;
            int i11 = enumC2614k == null ? -1 : d0.a.f24307a[enumC2614k.ordinal()];
            if (i11 == 1) {
                bool = Boolean.TRUE;
            } else if (i11 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (interfaceC1072eA == null || (yN0 = interfaceC1072eA.i()) == null) {
            yN0 = h3.n0();
        }
        int i12 = i10 + 1;
        List<p426uj.d0> listY = h3.y();
        List<g0> parameters = yN0.getParameters();
        kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
        List<g0> list = parameters;
        Iterator<T> it = listY.iterator();
        Iterator<T> it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p042bi.p.A(listY, 10), p042bi.p.A(list, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            g0 g0Var = (g0) it2.next();
            p426uj.d0 d0Var = (p426uj.d0) next;
            if (!z13) {
                aVar = new a(o0Var, r10);
            } else if (!d0Var.b()) {
                aVar = b(d0Var.getType().K0(), c2605b2, i12, z11);
            } else if (((C2611h) c2605b2.invoke(Integer.valueOf(i12))).f24316a == EnumC2614k.FORCE_FLEXIBILITY) {
                o0 o0VarK0 = d0Var.getType().K0();
                aVar = new a(p426uj.C.a(L0.a.r(o0VarK0).L0(r10), L0.a.x(o0VarK0).L0(true)), 1);
            } else {
                aVar = new a(null, 1);
            }
            i12 += aVar.f24311b;
            o0 o0Var2 = aVar.f24310a;
            if (o0Var2 != null) {
                p0 p0VarC = d0Var.c();
                kotlin.jvm.internal.l.f(p0VarC, "getProjectionKind(...)");
                d0VarJ = D1.c.h(o0Var2, p0VarC, g0Var);
            } else if (interfaceC1072eA == null || d0Var.b()) {
                d0VarJ = interfaceC1072eA != null ? m0.j(g0Var) : null;
            } else {
                AbstractC6333z type = d0Var.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                p0 p0VarC2 = d0Var.c();
                kotlin.jvm.internal.l.f(p0VarC2, "getProjectionKind(...)");
                d0VarJ = D1.c.h(type, p0VarC2, g0Var);
            }
            arrayList.add(d0VarJ);
            c2605b2 = c2605b;
            r10 = 0;
            o0Var = null;
        }
        int i13 = i12 - i10;
        if (interfaceC1072eA == null && bool == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((p426uj.d0) it3.next()) == null);
            }
            return new b(null, i13, false);
        }
        Fi.g annotations = h3.getAnnotations();
        C2609f c2609f2 = d0.f24306b;
        if (interfaceC1072eA == null) {
            c2609f2 = null;
        }
        C2609f c2609f3 = d0.f24305a;
        if (bool == null) {
            c2609f3 = null;
        }
        List listP = p042bi.n.P(new Fi.g[]{annotations, c2609f2, c2609f3});
        int size = ((ArrayList) listP).size();
        if (size == 0) {
            throw new IllegalStateException("At least one Annotations object expected");
        }
        p426uj.W wI = Gj.p.i(size != 1 ? new Fi.n((List<? extends Fi.g>) p042bi.v.M0(listP)) : (Fi.g) p042bi.v.z0(listP));
        List<p426uj.d0> listY2 = h3.y();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listY2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(p042bi.p.A(arrayList, 10), p042bi.p.A(listY2, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            p426uj.d0 d0Var2 = (p426uj.d0) it5.next();
            p426uj.d0 d0Var3 = (p426uj.d0) next2;
            if (d0Var3 != null) {
                d0Var2 = d0Var3;
            }
            arrayList2.add(d0Var2);
        }
        p426uj.H hC = p426uj.C.c(wI, yN0, arrayList2, bool != null ? bool.booleanValue() : h3.I0(), null);
        if (c2611h.f24318c) {
            hC = new C2613j(hC);
        }
        return new b(hC, i13, bool != null && c2611h.f24319d);
    }

    public static a b(o0 o0Var, C2605b c2605b, int i10, boolean z10) {
        o0 o0VarA;
        o0 o0VarP = null;
        if (p133g1.c.l(o0Var)) {
            return new a(null, 1);
        }
        if (!(o0Var instanceof AbstractC6327t)) {
            if (!(o0Var instanceof p426uj.H)) {
                throw new p020ai.n();
            }
            b bVarA = a((p426uj.H) o0Var, c2605b, i10, b0.INFLEXIBLE, false, z10);
            boolean z11 = bVarA.f24314c;
            o0 o0VarP2 = bVarA.f24312a;
            if (z11) {
                o0VarP2 = P0.o.p(o0Var, o0VarP2);
            }
            return new a(o0VarP2, bVarA.f24313b);
        }
        boolean z12 = o0Var instanceof Si.i;
        AbstractC6327t abstractC6327t = (AbstractC6327t) o0Var;
        b bVarA2 = a(abstractC6327t.f77077b, c2605b, i10, b0.FLEXIBLE_LOWER, z12, z10);
        b bVarA3 = a(abstractC6327t.f77078c, c2605b, i10, b0.FLEXIBLE_UPPER, z12, z10);
        p426uj.H h3 = bVarA3.f24312a;
        p426uj.H h10 = bVarA2.f24312a;
        if (h10 != null || h3 != null) {
            if (bVarA2.f24314c || bVarA3.f24314c) {
                if (h3 != null) {
                    if (h10 == null) {
                        h10 = h3;
                    }
                    o0VarA = p426uj.C.a(h10, h3);
                } else {
                    kotlin.jvm.internal.l.d(h10);
                    o0VarA = h10;
                }
                o0VarP = P0.o.p(o0Var, o0VarA);
            } else {
                p426uj.H h11 = abstractC6327t.f77078c;
                p426uj.H h12 = abstractC6327t.f77077b;
                p426uj.H h13 = h10;
                if (z12) {
                    p426uj.H h14 = h10;
                    if (h10 == null) {
                        h14 = h12;
                    }
                    if (h3 == null) {
                        h3 = h11;
                    }
                    o0VarP = new Si.i(h14, h3);
                } else {
                    if (h10 == null) {
                        h13 = h12;
                    }
                    if (h3 == null) {
                        h3 = h11;
                    }
                    o0VarP = p426uj.C.a(h13, h3);
                }
            }
        }
        return new a(o0VarP, bVarA2.f24313b);
    }
}
