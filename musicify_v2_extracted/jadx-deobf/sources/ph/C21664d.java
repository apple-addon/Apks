package ph;

import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p089E1.C0953M;

/* JADX INFO: renamed from: ph.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C21664d implements Map<String, Object> {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f70305a;

    public C21664d() {
        this.f70305a = new LinkedHashMap();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object put(Object obj, String str) {
        LinkedHashMap linkedHashMap = this.f70305a;
        return obj == null ? linkedHashMap.remove(str) : linkedHashMap.put(str, obj);
    }

    /* JADX INFO: renamed from: b */
    public final Object m28320b(String str, Date date) {
        LinkedHashMap linkedHashMap = this.f70305a;
        return date == null ? linkedHashMap.remove(str) : linkedHashMap.put(str, Long.valueOf(date.getTime() / 1000));
    }

    /* JADX INFO: renamed from: c */
    public final void m28321c(String str, String str2) {
        LinkedHashMap linkedHashMap = this.f70305a;
        if (str2 == null) {
            linkedHashMap.remove(str);
        } else {
            linkedHashMap.put(str, str2);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        this.f70305a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f70305a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f70305a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, Object>> entrySet() {
        return this.f70305a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return this.f70305a.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f70305a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f70305a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f70305a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f70305a.keySet();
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
        return this.f70305a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f70305a.size();
    }

    public final String toString() {
        return this.f70305a.toString();
    }

    @Override // java.util.Map
    public final Collection<Object> values() {
        return this.f70305a.values();
    }

    public C21664d(Map<String, ?> map) {
        this();
        C0953M.m1673n(map, "Map argument cannot be null.");
        putAll(map);
    }
}
