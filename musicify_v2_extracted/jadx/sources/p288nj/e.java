package p288nj;

import B3.h;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1088v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.s;
import p042bi.v;
import p042bi.x;
import p087dj.f;
import p308oi.a;
import p426uj.AbstractC6333z;
import p503yi.V;
import p503yi.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f66121b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f66120a = i10;
        this.f66121b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r6v6, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    @Override // p308oi.a
    public final Object invoke() {
        ?? arrayList;
        switch (this.f66120a) {
            case 0:
                g gVar = (g) this.f66121b;
                List<InterfaceC1088v> listH = gVar.h();
                List<InterfaceC1088v> list = listH;
                ArrayList arrayList2 = new ArrayList(3);
                Collection<AbstractC6333z> collectionB = gVar.f66125b.i().b();
                l.f(collectionB, "getSupertypes(...)");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = collectionB.iterator();
                while (it.hasNext()) {
                    s.D(o.a.a(((AbstractC6333z) it.next()).l(), null, 3), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (obj instanceof InterfaceC1069b) {
                        arrayList4.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList4) {
                    f name = ((InterfaceC1069b) obj2).getName();
                    Object arrayList5 = linkedHashMap.get(name);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(name, arrayList5);
                    }
                    ((List) arrayList5).add(obj2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    l.f(key, "component1(...)");
                    f fVar = (f) key;
                    List list2 = (List) entry.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj3 : list2) {
                        Boolean boolValueOf = Boolean.valueOf(((InterfaceC1069b) obj3) instanceof InterfaceC1088v);
                        Object arrayList6 = linkedHashMap2.get(boolValueOf);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList6);
                        }
                        ((List) arrayList6).add(obj3);
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                        List list3 = (List) entry2.getValue();
                        p151gj.l lVar = p151gj.l.f58877e;
                        List list4 = list3;
                        if (zBooleanValue) {
                            arrayList = new ArrayList();
                            for (Object obj4 : listH) {
                                if (l.c(((InterfaceC1088v) obj4).getName(), fVar)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            arrayList = x.f36258a;
                        }
                        lVar.h(fVar, list4, (Collection) arrayList, gVar.f66125b, new f(arrayList2, gVar));
                    }
                }
                return v.u0(h.h(arrayList2), list);
            default:
                return p0.d(((V) this.f66121b).g());
        }
    }
}
