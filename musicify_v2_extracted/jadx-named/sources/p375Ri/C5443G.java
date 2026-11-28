package p375Ri;

import bi.C10083v;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1131a0;
import p354Qi.C4819i;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p476Wi.C7511y;
import p659gj.C18797p;
import p803oi.InterfaceC21233l;
import tj.C23360c;

/* JADX INFO: renamed from: Ri.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5443G implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18566a;

    /* JADX INFO: renamed from: b */
    public final Object f18567b;

    public /* synthetic */ C5443G(Object obj, int i10) {
        this.f18566a = i10;
        this.f18567b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18566a) {
            case 0:
                C18167f name = (C18167f) obj;
                C19981l.m26525g(name, "name");
                AbstractC5448L abstractC5448L = (AbstractC5448L) this.f18567b;
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((C23360c.k) abstractC5448L.f18578f).invoke(name));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : linkedHashSet) {
                    String strM9961a = C7511y.m9961a((InterfaceC1131a0) obj2, 2);
                    Object arrayList = linkedHashMap.get(strM9961a);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(strM9961a, arrayList);
                    }
                    ((List) arrayList).add(obj2);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        List list2 = list;
                        Collection collectionM25046a = C18797p.m25046a(list2, C5447K.f18572a);
                        linkedHashSet.removeAll(list2);
                        linkedHashSet.addAll(collectionM25046a);
                    }
                }
                abstractC5448L.mo8069m(linkedHashSet, name);
                C4819i c4819i = abstractC5448L.f18574b;
                return C10083v.m14426M0(c4819i.f16106a.f16088r.m9705c(c4819i, linkedHashSet));
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                function.m9708b((String) this.f18567b, c7257h, c7257h);
                return Unit.f64582a;
        }
    }
}
