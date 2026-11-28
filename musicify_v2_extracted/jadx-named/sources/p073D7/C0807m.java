package p073D7;

import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: D7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0807m {

    /* JADX INFO: renamed from: D7.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K> {

        /* JADX INFO: renamed from: a */
        public final K f2711a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f2712b = new ArrayList();

        public a(K k10) {
            this.f2711a = k10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static LinkedHashMap m1459a(LinkedHashMap linkedHashMap, InterfaceC21237p interfaceC21237p) {
        ArrayList arrayList;
        ArrayList<a> arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C0813s c0813s = (C0813s) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                a aVar = (a) C10083v.m14457m0(arrayList2);
                if (!value.equals(aVar != null ? aVar.f2711a : null)) {
                    arrayList2.add(new a(value));
                }
            }
            a aVar2 = (a) C10083v.m14457m0(arrayList2);
            if (aVar2 != null && (arrayList = aVar2.f2712b) != null) {
                arrayList.add(c0813s);
            }
        }
        int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList2, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM14317n);
        for (a aVar3 : arrayList2) {
            Pair pair = new Pair(C10083v.m14446b0(aVar3.f2712b), interfaceC21237p.invoke(aVar3.f2711a, aVar3.f2712b));
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap2;
    }
}
