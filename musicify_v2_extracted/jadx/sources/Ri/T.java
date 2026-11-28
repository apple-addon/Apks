package Ri;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends U {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f18362p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ui.g f18363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2035n f18364o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Qi.i iVar, Ui.g jClass, C2035n c2035n) {
        super(iVar, null);
        kotlin.jvm.internal.l.g(jClass, "jClass");
        this.f18363n = jClass;
        this.f18364o = c2035n;
    }

    public static Ei.U v(Ei.U u9) {
        InterfaceC1069b.a kind = u9.getKind();
        kind.getClass();
        if (kind != InterfaceC1069b.a.FAKE_OVERRIDE) {
            return u9;
        }
        Collection<? extends InterfaceC1069b> collectionK = u9.k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1069b> collection = collectionK;
        ArrayList arrayList = new ArrayList(p042bi.p.A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Ei.U u10 = (Ei.U) it.next();
            kotlin.jvm.internal.l.d(u10);
            arrayList.add(v(u10));
        }
        return (Ei.U) p042bi.v.z0(p042bi.v.U(arrayList));
    }

    @Override // p288nj.m, p288nj.o
    public final InterfaceC1075h g(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return null;
    }

    @Override // Ri.L
    public final Set h(p288nj.d kindFilter, p288nj.k kVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        return p042bi.z.f36260a;
    }

    @Override // Ri.L
    public final Set i(p288nj.d kindFilter, p288nj.k kVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        Set setQ0 = p042bi.v.Q0(this.f18340e.invoke().a());
        C2035n c2035n = this.f18364o;
        T tG = C4609h0.g(c2035n);
        Set<p087dj.f> setA = tG != null ? tG.a() : null;
        if (setA == null) {
            setA = p042bi.z.f36260a;
        }
        setQ0.addAll(setA);
        if (this.f18363n.o()) {
            setQ0.addAll(p042bi.o.t(Bi.s.f1479c, Bi.s.f1477a));
        }
        Qi.i iVar = this.f18337b;
        setQ0.addAll(iVar.f15907a.f15895x.a(c2035n, iVar));
        return setQ0;
    }

    @Override // Ri.L
    public final void j(p087dj.f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(name, "name");
        Qi.i iVar = this.f18337b;
        Qi.c cVar = iVar.f15907a;
        cVar.f15895x.f(this.f18364o, name, arrayList, iVar);
    }

    @Override // Ri.L
    public final InterfaceC2024c k() {
        return new C2023b(this.f18363n, M.f18353a);
    }

    @Override // Ri.L
    public final void m(LinkedHashSet linkedHashSet, p087dj.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        C2035n c2035n = this.f18364o;
        T tG = C4609h0.g(c2035n);
        Collection collectionR0 = tG == null ? p042bi.z.f36260a : p042bi.v.R0(tG.f(name, Mi.c.WHEN_GET_SUPER_MEMBERS));
        Qi.c cVar = this.f18337b.f15907a;
        linkedHashSet.addAll(L0.a.u(name, collectionR0, linkedHashSet, this.f18364o, cVar.f15879f, cVar.f15893u.f77927e));
        if (this.f18363n.o()) {
            if (name.equals(Bi.s.f1479c)) {
                linkedHashSet.add(p151gj.g.f(c2035n));
            } else if (name.equals(Bi.s.f1477a)) {
                linkedHashSet.add(p151gj.g.g(c2035n));
            }
        }
    }

    @Override // Ri.U, Ri.L
    public final void n(p087dj.f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        O o10 = new O(name, 0);
        C2035n c2035n = this.f18364o;
        Dj.a.b(Bd.c.l(c2035n), P.f18357a, new S(c2035n, linkedHashSet, o10));
        boolean zIsEmpty = arrayList.isEmpty();
        Qi.i iVar = this.f18337b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                Ei.U uV = v((Ei.U) obj);
                Object arrayList2 = linkedHashMap.get(uV);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(uV, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                Qi.c cVar = iVar.f15907a;
                p042bi.s.D(L0.a.u(name, collection, arrayList, this.f18364o, cVar.f15879f, cVar.f15893u.f77927e), arrayList3);
            }
            arrayList.addAll(arrayList3);
        } else {
            Qi.c cVar2 = iVar.f15907a;
            arrayList.addAll(L0.a.u(name, linkedHashSet, arrayList, this.f18364o, cVar2.f15879f, cVar2.f15893u.f77927e));
        }
        if (this.f18363n.o() && name.equals(Bi.s.f1478b)) {
            B3.h.e(arrayList, p151gj.g.e(c2035n));
        }
    }

    @Override // Ri.L
    public final Set o(p288nj.d kindFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        Set setQ0 = p042bi.v.Q0(this.f18340e.invoke().c());
        N n10 = N.f18354a;
        C2035n c2035n = this.f18364o;
        Dj.a.b(Bd.c.l(c2035n), P.f18357a, new S(c2035n, setQ0, n10));
        if (this.f18363n.o()) {
            setQ0.add(Bi.s.f1478b);
        }
        return setQ0;
    }

    @Override // Ri.L
    public final InterfaceC1078k q() {
        return this.f18364o;
    }
}
