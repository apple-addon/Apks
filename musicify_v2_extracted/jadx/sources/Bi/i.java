package Bi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p042bi.G;
import p042bi.H;
import p042bi.y;
import p190ij.x;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        Fi.b bVarX = abstractC6333z.getAnnotations().x(s.a.f1538q);
        if (bVarX == null) {
            return 0;
        }
        p190ij.g gVar = (p190ij.g) H.q(s.f1481e, bVarX.a());
        kotlin.jvm.internal.l.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((p190ij.m) gVar).f59905a).intValue();
    }

    public static final p426uj.H b(m mVar, Fi.g gVar, AbstractC6333z abstractC6333z, List list, ArrayList arrayList, AbstractC6333z abstractC6333z2, boolean z10) {
        InterfaceC1072e interfaceC1072eK;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (abstractC6333z != null ? 1 : 0) + 1);
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(D1.c.d((AbstractC6333z) it.next()));
        }
        arrayList2.addAll(arrayList3);
        B3.h.e(arrayList2, abstractC6333z != null ? D1.c.d(abstractC6333z) : null);
        Iterator it2 = arrayList.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            Fi.g hVar = Fi.g.a.f4448a;
            if (!zHasNext) {
                arrayList2.add(D1.c.d(abstractC6333z2));
                int size = list.size() + arrayList.size() + (abstractC6333z == null ? 0 : 1);
                if (z10) {
                    interfaceC1072eK = mVar.w(size);
                } else {
                    p087dj.f fVar = s.f1477a;
                    interfaceC1072eK = mVar.k("Function" + size);
                }
                if (abstractC6333z != null) {
                    p087dj.c cVar = s.a.f1537p;
                    if (!gVar.c0(cVar)) {
                        ArrayList arrayListT0 = p042bi.v.t0(gVar, new Fi.k(mVar, cVar, y.f36259a));
                        gVar = arrayListT0.isEmpty() ? hVar : new Fi.h(arrayListT0);
                    }
                }
                if (!list.isEmpty()) {
                    int size2 = list.size();
                    p087dj.c cVar2 = s.a.f1538q;
                    if (!gVar.c0(cVar2)) {
                        ArrayList arrayListT1 = p042bi.v.t0(gVar, new Fi.k(mVar, cVar2, G.o(new Pair(s.f1481e, new p190ij.m(size2)))));
                        if (!arrayListT1.isEmpty()) {
                            hVar = new Fi.h(arrayListT1);
                        }
                        gVar = hVar;
                    }
                }
                return C.b(Gj.p.i(gVar), interfaceC1072eK, arrayList2);
            }
            Object next = it2.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            arrayList2.add(D1.c.d((AbstractC6333z) next));
            i10 = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final p087dj.f c(AbstractC6333z abstractC6333z) {
        String str;
        Fi.b bVarX = abstractC6333z.getAnnotations().x(s.a.f1539r);
        if (bVarX != null) {
            Object objA0 = p042bi.v.A0(bVarX.a().values());
            x xVar = objA0 instanceof x ? (x) objA0 : null;
            if (xVar != null && (str = (String) xVar.f59905a) != null) {
                if (!p087dj.f.p(str)) {
                    str = null;
                }
                if (str != null) {
                    return p087dj.f.o(str);
                }
            }
        }
        return null;
    }

    public static final List<AbstractC6333z> d(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        h(abstractC6333z);
        int iA = a(abstractC6333z);
        if (iA == 0) {
            return p042bi.x.f36258a;
        }
        List<d0> listSubList = abstractC6333z.y().subList(0, iA);
        ArrayList arrayList = new ArrayList(p042bi.p.A(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((d0) it.next()).getType());
        }
        return arrayList;
    }

    public static final Ci.f e(InterfaceC1075h interfaceC1075h) {
        if (!(interfaceC1075h instanceof InterfaceC1072e) || !m.K(interfaceC1075h)) {
            return null;
        }
        p087dj.d dVarH = p232kj.d.h(interfaceC1075h);
        if (!dVarH.d() || dVarH.c()) {
            return null;
        }
        Ci.g gVar = Ci.g.f2190c;
        p087dj.c cVarB = dVarH.g().b();
        String strE = dVarH.f().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        gVar.getClass();
        Ci.g.a aVarA = gVar.a(cVarB, strE);
        if (aVarA != null) {
            return aVarA.f2193a;
        }
        return null;
    }

    public static final AbstractC6333z f(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        h(abstractC6333z);
        if (abstractC6333z.getAnnotations().x(s.a.f1537p) == null) {
            return null;
        }
        return abstractC6333z.y().get(a(abstractC6333z)).getType();
    }

    public static final List<d0> g(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        h(abstractC6333z);
        List<d0> listY = abstractC6333z.y();
        return listY.subList(((!h(abstractC6333z) || abstractC6333z.getAnnotations().x(s.a.f1537p) == null) ? 0 : 1) + a(abstractC6333z), listY.size() - 1);
    }

    public static final boolean h(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD == null) {
            return false;
        }
        Ci.f fVarE = e(interfaceC1075hD);
        return kotlin.jvm.internal.l.c(fVarE, Ci.f.a.f2186c) || kotlin.jvm.internal.l.c(fVarE, Ci.f.d.f2189c);
    }

    public static final boolean i(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        return kotlin.jvm.internal.l.c(interfaceC1075hD != null ? e(interfaceC1075hD) : null, Ci.f.d.f2189c);
    }
}
