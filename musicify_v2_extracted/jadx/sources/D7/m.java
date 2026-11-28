package D7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p042bi.G;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f2709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f2710b = new ArrayList();

        public a(K k10) {
            this.f2709a = k10;
        }
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap, p308oi.p pVar) {
        ArrayList arrayList;
        ArrayList<a> arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            s sVar = (s) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                a aVar = (a) v.m0(arrayList2);
                if (!value.equals(aVar != null ? aVar.f2709a : null)) {
                    arrayList2.add(new a(value));
                }
            }
            a aVar2 = (a) v.m0(arrayList2);
            if (aVar2 != null && (arrayList = aVar2.f2710b) != null) {
                arrayList.add(sVar);
            }
        }
        int iN = G.n(p042bi.p.A(arrayList2, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iN);
        for (a aVar3 : arrayList2) {
            Pair pair = new Pair(v.b0(aVar3.f2710b), pVar.invoke(aVar3.f2709a, aVar3.f2710b));
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap2;
    }
}
