package bi;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: bi.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10056H extends C10055G {
    /* JADX INFO: renamed from: A */
    public static final void m14320A(Iterable iterable, LinkedHashMap linkedHashMap) {
        C19981l.m26525g(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
    }

    /* JADX INFO: renamed from: B */
    public static LinkedHashMap m14321B(Map map) {
        C19981l.m26525g(map, "<this>");
        return new LinkedHashMap(map);
    }

    /* JADX INFO: renamed from: q */
    public static Object m14322q(Object obj, Map map) {
        C19981l.m26525g(map, "<this>");
        if (map instanceof InterfaceC10054F) {
            return ((InterfaceC10054F) map).m14316f0();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* JADX INFO: renamed from: r */
    public static <K, V> HashMap<K, V> m14323r(Pair<? extends K, ? extends V>... pairArr) {
        HashMap<K, V> map = new HashMap<>(C10055G.m14317n(pairArr.length));
        m14329x(map, pairArr);
        return map;
    }

    /* JADX INFO: renamed from: s */
    public static <K, V> Map<K, V> m14324s(Pair<? extends K, ? extends V>... pairs) {
        C19981l.m26525g(pairs, "pairs");
        if (pairs.length <= 0) {
            return C10086y.f36820a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(pairs.length));
        m14329x(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: t */
    public static LinkedHashMap m14325t(Pair... pairs) {
        C19981l.m26525g(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(pairs.length));
        m14329x(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: u */
    public static final Map m14326u(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? linkedHashMap : C10055G.m14319p(linkedHashMap);
        }
        return C10086y.f36820a;
    }

    /* JADX INFO: renamed from: v */
    public static LinkedHashMap m14327v(Map map, Map map2) {
        C19981l.m26525g(map, "<this>");
        C19981l.m26525g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: w */
    public static <K, V> Map<K, V> m14328w(Map<? extends K, ? extends V> map, Pair<? extends K, ? extends V> pair) {
        C19981l.m26525g(map, "<this>");
        if (map.isEmpty()) {
            return C10055G.m14318o(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: x */
    public static final void m14329x(HashMap map, Pair[] pairs) {
        C19981l.m26525g(pairs, "pairs");
        for (Pair pair : pairs) {
            map.put(pair.component1(), pair.component2());
        }
    }

    /* JADX INFO: renamed from: y */
    public static <K, V> Map<K, V> m14330y(Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            m14320A(iterable, linkedHashMap);
            return m14326u(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C10086y.f36820a;
        }
        if (size == 1) {
            return C10055G.m14318o((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(collection.size()));
        m14320A(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    /* JADX INFO: renamed from: z */
    public static <K, V> Map<K, V> m14331z(Map<? extends K, ? extends V> map) {
        C19981l.m26525g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? m14321B(map) : C10055G.m14319p(map);
        }
        return C10086y.f36820a;
    }
}
