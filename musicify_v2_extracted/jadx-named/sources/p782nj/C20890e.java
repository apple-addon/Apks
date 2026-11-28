package p782nj;

import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1168v;
import p659gj.C18793l;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p980yi.C25453V;
import p980yi.C25489p0;

/* JADX INFO: renamed from: nj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20890e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f67781a;

    /* JADX INFO: renamed from: b */
    public final Object f67782b;

    public /* synthetic */ C20890e(Object obj, int i10) {
        this.f67781a = i10;
        this.f67782b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r6v6, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        ?? arrayList;
        switch (this.f67781a) {
            case 0:
                AbstractC20892g abstractC20892g = (AbstractC20892g) this.f67782b;
                List<InterfaceC1168v> listMo1240h = abstractC20892g.mo1240h();
                List<InterfaceC1168v> list = listMo1240h;
                ArrayList arrayList2 = new ArrayList(3);
                Collection<AbstractC23607z> collectionMo3337b = abstractC20892g.f67786b.mo1227i().mo3337b();
                C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = collectionMo3337b.iterator();
                while (it.hasNext()) {
                    C10080s.m14400D(InterfaceC20900o.a.m27462a(((AbstractC23607z) it.next()).mo8499l(), null, 3), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (obj instanceof InterfaceC1132b) {
                        arrayList4.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList4) {
                    C18167f name = ((InterfaceC1132b) obj2).getName();
                    Object arrayList5 = linkedHashMap.get(name);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(name, arrayList5);
                    }
                    ((List) arrayList5).add(obj2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    C19981l.m26524f(key, "component1(...)");
                    C18167f c18167f = (C18167f) key;
                    List list2 = (List) entry.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj3 : list2) {
                        Boolean boolValueOf = Boolean.valueOf(((InterfaceC1132b) obj3) instanceof InterfaceC1168v);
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
                        C18793l c18793l = C18793l.f60437e;
                        List list4 = list3;
                        if (zBooleanValue) {
                            arrayList = new ArrayList();
                            for (Object obj4 : listMo1240h) {
                                if (C19981l.m26521c(((InterfaceC1168v) obj4).getName(), c18167f)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            arrayList = C10085x.f36819a;
                        }
                        c18793l.m24970h(c18167f, list4, (Collection) arrayList, abstractC20892g.f67786b, new C20891f(arrayList2, abstractC20892g));
                    }
                }
                return C10083v.m14465u0(C0236h.m487h(arrayList2), list);
            default:
                return C25489p0.m31625d(((C25453V) this.f67782b).m31594g());
        }
    }
}
