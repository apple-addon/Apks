package p042bi;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class H extends G {
    public static final void A(Iterable iterable, LinkedHashMap linkedHashMap) {
        l.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
    }

    public static LinkedHashMap B(Map map) {
        l.g(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static Object q(Object obj, Map map) {
        l.g(map, "<this>");
        if (map instanceof F) {
            return ((F) map).f0();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static <K, V> HashMap<K, V> r(Pair<? extends K, ? extends V>... pairArr) {
        HashMap<K, V> map = new HashMap<>(G.n(pairArr.length));
        x(map, pairArr);
        return map;
    }

    public static <K, V> Map<K, V> s(Pair<? extends K, ? extends V>... pairs) {
        l.g(pairs, "pairs");
        if (pairs.length <= 0) {
            return y.f36259a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G.n(pairs.length));
        x(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static LinkedHashMap t(Pair... pairs) {
        l.g(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(G.n(pairs.length));
        x(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map u(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? linkedHashMap : G.p(linkedHashMap);
        }
        return y.f36259a;
    }

    public static LinkedHashMap v(Map map, Map map2) {
        l.g(map, "<this>");
        l.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static <K, V> Map<K, V> w(Map<? extends K, ? extends V> map, Pair<? extends K, ? extends V> pair) {
        l.g(map, "<this>");
        if (map.isEmpty()) {
            return G.o(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    public static final void x(HashMap map, Pair[] pairs) {
        l.g(pairs, "pairs");
        for (Pair pair : pairs) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static <K, V> Map<K, V> y(Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            A(iterable, linkedHashMap);
            return u(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return y.f36259a;
        }
        if (size == 1) {
            return G.o((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(G.n(collection.size()));
        A(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static <K, V> Map<K, V> z(Map<? extends K, ? extends V> map) {
        l.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? B(map) : G.p(map);
        }
        return y.f36259a;
    }
}
