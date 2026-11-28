package p327ph;

import E1.M;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class d implements Map<String, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f68614a;

    public d() {
        this.f68614a = new LinkedHashMap();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object put(Object obj, String str) {
        LinkedHashMap linkedHashMap = this.f68614a;
        return obj == null ? linkedHashMap.remove(str) : linkedHashMap.put(str, obj);
    }

    public final Object b(String str, Date date) {
        LinkedHashMap linkedHashMap = this.f68614a;
        return date == null ? linkedHashMap.remove(str) : linkedHashMap.put(str, Long.valueOf(date.getTime() / 1000));
    }

    public final void c(String str, String str2) {
        LinkedHashMap linkedHashMap = this.f68614a;
        if (str2 == null) {
            linkedHashMap.remove(str);
        } else {
            linkedHashMap.put(str, str2);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        this.f68614a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f68614a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f68614a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, Object>> entrySet() {
        return this.f68614a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return this.f68614a.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f68614a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f68614a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f68614a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f68614a.keySet();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends Object> map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            put(map.get(str), str);
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f68614a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f68614a.size();
    }

    public final String toString() {
        return this.f68614a.toString();
    }

    @Override // java.util.Map
    public final Collection<Object> values() {
        return this.f68614a.values();
    }

    public d(Map<String, ?> map) {
        this();
        M.n(map, "Map argument cannot be null.");
        putAll(map);
    }
}
