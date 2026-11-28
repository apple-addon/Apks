package p375Ri;

import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1456e;
import p435Ui.InterfaceC6846g;
import p435Ui.InterfaceC6853n;
import p435Ui.InterfaceC6855p;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6861v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ri.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5459b implements InterfaceC5460c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6846g f18606a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<InterfaceC6855p, Boolean> f18607b;

    /* JADX INFO: renamed from: c */
    public final C5458a f18608c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f18609d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f18610e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f18611f;

    /* JADX WARN: Multi-variable type inference failed */
    public C5459b(InterfaceC6846g jClass, InterfaceC21233l<? super InterfaceC6855p, Boolean> interfaceC21233l) {
        C19981l.m26525g(jClass, "jClass");
        this.f18606a = jClass;
        this.f18607b = interfaceC21233l;
        C5458a c5458a = new C5458a(this);
        this.f18608c = c5458a;
        C1456e c1456e = new C1456e(C10083v.m14430Q(jClass.mo5255v()), true, c5458a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1456e.a aVar = new C1456e.a(c1456e);
        while (aVar.hasNext()) {
            Object next = aVar.next();
            C18167f name = ((InterfaceC6856q) next).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f18609d = linkedHashMap;
        C1456e c1456e2 = new C1456e(C10083v.m14430Q(this.f18606a.mo5252q()), true, this.f18607b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C1456e.a aVar2 = new C1456e.a(c1456e2);
        while (aVar2.hasNext()) {
            Object next2 = aVar2.next();
            linkedHashMap2.put(((InterfaceC6853n) next2).getName(), next2);
        }
        this.f18610e = linkedHashMap2;
        ArrayList arrayListMo5247h = this.f18606a.mo5247h();
        InterfaceC21233l<InterfaceC6855p, Boolean> interfaceC21233l2 = this.f18607b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListMo5247h) {
            if (interfaceC21233l2.invoke((InterfaceC6855p) obj).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM14317n < 16 ? 16 : iM14317n);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((InterfaceC6861v) obj2).getName(), obj2);
        }
        this.f18611f = linkedHashMap3;
    }

    @Override // p375Ri.InterfaceC5460c
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo8083a() {
        C1456e c1456e = new C1456e(C10083v.m14430Q(this.f18606a.mo5255v()), true, this.f18608c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1456e.a aVar = new C1456e.a(c1456e);
        while (aVar.hasNext()) {
            linkedHashSet.add(((InterfaceC6856q) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p375Ri.InterfaceC5460c
    /* JADX INFO: renamed from: b */
    public final Set<C18167f> mo8084b() {
        return this.f18611f.keySet();
    }

    @Override // p375Ri.InterfaceC5460c
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo8085c() {
        C1456e c1456e = new C1456e(C10083v.m14430Q(this.f18606a.mo5252q()), true, this.f18607b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1456e.a aVar = new C1456e.a(c1456e);
        while (aVar.hasNext()) {
            linkedHashSet.add(((InterfaceC6853n) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p375Ri.InterfaceC5460c
    /* JADX INFO: renamed from: d */
    public final InterfaceC6853n mo8086d(C18167f name) {
        C19981l.m26525g(name, "name");
        return (InterfaceC6853n) this.f18610e.get(name);
    }

    @Override // p375Ri.InterfaceC5460c
    /* JADX INFO: renamed from: e */
    public final Collection<InterfaceC6856q> mo8087e(C18167f name) {
        C19981l.m26525g(name, "name");
        List list = (List) this.f18609d.get(name);
        return list != null ? list : C10085x.f36819a;
    }

    @Override // p375Ri.InterfaceC5460c
    /* JADX INFO: renamed from: f */
    public final InterfaceC6861v mo8088f(C18167f name) {
        C19981l.m26525g(name, "name");
        return (InterfaceC6861v) this.f18611f.get(name);
    }
}
