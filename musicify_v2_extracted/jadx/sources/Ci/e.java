package Ci;

import Aj.w;
import Bi.i;
import Ei.C1084q;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.b0;
import Ei.g0;
import Ei.n0;
import Hi.D;
import Hi.X;
import Hi.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.A;
import p042bi.B;
import p042bi.C;
import p042bi.p;
import p042bi.v;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.k0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends X {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static e a(b functionClass, boolean z10) {
            String lowerCase;
            l.g(functionClass, "functionClass");
            e eVar = new e(functionClass, null, InterfaceC1069b.a.DECLARATION, z10);
            Ei.X xH0 = functionClass.H0();
            x xVar = x.f36258a;
            List<g0> list = functionClass.l;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((g0) obj).B() != p0.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            B bT0 = v.T0(arrayList);
            ArrayList arrayList2 = new ArrayList(p.A(bT0, 10));
            Iterator it = bT0.iterator();
            while (true) {
                C c10 = (C) it;
                if (!c10.f36212a.hasNext()) {
                    eVar.Q0(null, xH0, xVar, xVar, arrayList2, ((g0) v.l0(list)).m(), Ei.B.ABSTRACT, C1084q.f3456e);
                    e eVar2 = eVar;
                    eVar2.f6345Z = true;
                    return eVar2;
                }
                A a10 = (A) c10.next();
                int i10 = a10.f36208a;
                g0 g0Var = (g0) a10.f36209b;
                String strE = g0Var.getName().e();
                l.f(strE, "asString(...)");
                if (strE.equals("T")) {
                    lowerCase = "instance";
                } else if (strE.equals("E")) {
                    lowerCase = "receiver";
                } else {
                    lowerCase = strE.toLowerCase(Locale.ROOT);
                    l.f(lowerCase, "toLowerCase(...)");
                }
                e eVar3 = eVar;
                Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
                p087dj.f fVarO = p087dj.f.o(lowerCase);
                H hM = g0Var.m();
                l.f(hM, "getDefaultType(...)");
                arrayList2.add(new e0(eVar3, null, i10, c0051a, fVarO, hM, false, false, false, null, b0.f3431a));
                eVar = eVar3;
            }
        }
    }

    public e(InterfaceC1078k interfaceC1078k, e eVar, InterfaceC1069b.a aVar, boolean z10) {
        super(interfaceC1078k, eVar, Fi.g.a.f4448a, w.f547g, aVar, b0.f3431a);
        this.f6359y = true;
        this.f6343X = z10;
        this.f6344Y = false;
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean D() {
        return false;
    }

    @Override // Hi.X, Hi.D
    public final D N0(InterfaceC1069b.a kind, InterfaceC1078k newOwner, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g annotations, p087dj.f fVar) {
        l.g(newOwner, "newOwner");
        l.g(kind, "kind");
        l.g(annotations, "annotations");
        return new e(newOwner, (e) interfaceC1088v, kind, this.f6343X);
    }

    @Override // Hi.D
    public final D O0(D.a configuration) {
        p087dj.f fVar;
        l.g(configuration, "configuration");
        e eVar = (e) super.O0(configuration);
        if (eVar == null) {
            return null;
        }
        List<n0> listG = eVar.g();
        l.f(listG, "getValueParameters(...)");
        List<n0> list = listG;
        if ((list instanceof Collection) && list.isEmpty()) {
            return eVar;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC6333z type = ((n0) it.next()).getType();
            l.f(type, "getType(...)");
            if (i.c(type) != null) {
                List<n0> listG2 = eVar.g();
                l.f(listG2, "getValueParameters(...)");
                List<n0> list2 = listG2;
                ArrayList arrayList = new ArrayList(p.A(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC6333z type2 = ((n0) it2.next()).getType();
                    l.f(type2, "getType(...)");
                    arrayList.add(i.c(type2));
                }
                int size = eVar.g().size() - arrayList.size();
                boolean z10 = true;
                if (size == 0) {
                    List<n0> listG3 = eVar.g();
                    l.f(listG3, "getValueParameters(...)");
                    ArrayList<Pair> arrayListU0 = v.U0(arrayList, listG3);
                    if (arrayListU0.isEmpty()) {
                        return eVar;
                    }
                    for (Pair pair : arrayListU0) {
                        if (!l.c((p087dj.f) pair.component1(), ((n0) pair.component2()).getName())) {
                        }
                    }
                    return eVar;
                }
                List<n0> listG4 = eVar.g();
                l.f(listG4, "getValueParameters(...)");
                List<n0> list3 = listG4;
                ArrayList arrayList2 = new ArrayList(p.A(list3, 10));
                for (n0 n0Var : list3) {
                    p087dj.f name = n0Var.getName();
                    l.f(name, "getName(...)");
                    int index = n0Var.getIndex();
                    int i10 = index - size;
                    if (i10 >= 0 && (fVar = (p087dj.f) arrayList.get(i10)) != null) {
                        name = fVar;
                    }
                    arrayList2.add(n0Var.r0(eVar, name, index));
                }
                D.a aVarR0 = eVar.R0(k0.f77061b);
                if (arrayList.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((p087dj.f) it3.next()) == null) {
                        }
                    }
                    z10 = false;
                }
                aVarR0.f6380v = Boolean.valueOf(z10);
                aVarR0.f6366g = arrayList2;
                aVarR0.f6364e = eVar.a();
                D dO0 = super.O0(aVarR0);
                l.d(dO0);
                return dO0;
            }
        }
        return eVar;
    }

    @Override // Hi.D, Ei.A
    public final boolean isExternal() {
        return false;
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean isInline() {
        return false;
    }
}
