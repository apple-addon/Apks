package Ri;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Ri.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2023b implements InterfaceC2024c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ui.g f18367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<Ui.p, Boolean> f18368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2022a f18369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f18370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f18371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f18372f;

    /* JADX WARN: Multi-variable type inference failed */
    public C2023b(Ui.g jClass, p308oi.l<? super Ui.p, Boolean> lVar) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        this.f18367a = jClass;
        this.f18368b = lVar;
        C2022a c2022a = new C2022a(this);
        this.f18369c = c2022a;
        Fj.e eVar = new Fj.e(p042bi.v.Q(jClass.v()), true, c2022a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Fj.e.a aVar = new Fj.e.a(eVar);
        while (aVar.hasNext()) {
            Object next = aVar.next();
            p087dj.f name = ((Ui.q) next).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f18370d = linkedHashMap;
        Fj.e eVar2 = new Fj.e(p042bi.v.Q(this.f18367a.q()), true, this.f18368b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Fj.e.a aVar2 = new Fj.e.a(eVar2);
        while (aVar2.hasNext()) {
            Object next2 = aVar2.next();
            linkedHashMap2.put(((Ui.n) next2).getName(), next2);
        }
        this.f18371e = linkedHashMap2;
        ArrayList arrayListH = this.f18367a.h();
        p308oi.l<Ui.p, Boolean> lVar2 = this.f18368b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListH) {
            if (lVar2.invoke((Ui.p) obj).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iN = p042bi.G.n(p042bi.p.A(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iN < 16 ? 16 : iN);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((Ui.v) obj2).getName(), obj2);
        }
        this.f18372f = linkedHashMap3;
    }

    @Override // Ri.InterfaceC2024c
    public final Set<p087dj.f> a() {
        Fj.e eVar = new Fj.e(p042bi.v.Q(this.f18367a.v()), true, this.f18369c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Fj.e.a aVar = new Fj.e.a(eVar);
        while (aVar.hasNext()) {
            linkedHashSet.add(((Ui.q) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Ri.InterfaceC2024c
    public final Set<p087dj.f> b() {
        return this.f18372f.keySet();
    }

    @Override // Ri.InterfaceC2024c
    public final Set<p087dj.f> c() {
        Fj.e eVar = new Fj.e(p042bi.v.Q(this.f18367a.q()), true, this.f18368b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Fj.e.a aVar = new Fj.e.a(eVar);
        while (aVar.hasNext()) {
            linkedHashSet.add(((Ui.n) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Ri.InterfaceC2024c
    public final Ui.n d(p087dj.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return (Ui.n) this.f18371e.get(name);
    }

    @Override // Ri.InterfaceC2024c
    public final Collection<Ui.q> e(p087dj.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        List list = (List) this.f18370d.get(name);
        return list != null ? list : p042bi.x.f36258a;
    }

    @Override // Ri.InterfaceC2024c
    public final Ui.v f(p087dj.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return (Ui.v) this.f18372f.get(name);
    }
}
