package bi;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10066e<K, V> implements Map<K, V>, InterfaceC21665a {
    /* JADX INFO: renamed from: b */
    public abstract Set<Map.Entry<K, V>> mo1591b();

    /* JADX INFO: renamed from: c */
    public abstract Set<K> mo1592c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set<Map.Entry<K, V>> setMo1591b = mo1591b();
        if (setMo1591b.isEmpty()) {
            return false;
        }
        Iterator<T> it = setMo1591b.iterator();
        while (it.hasNext()) {
            if (C19981l.m26521c(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo1593d();

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return mo1591b();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (mo1593d() != map.size()) {
            return false;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                V v9 = get(key);
                if (C19981l.m26521c(value, v9) && (v9 != null || containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract Collection<V> mo1594f();

    @Override // java.util.Map
    public int hashCode() {
        return mo1591b().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return mo1593d() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return mo1592c();
    }

    @Override // java.util.Map
    public final V put(K k10, V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return mo1593d();
    }

    public final String toString() {
        return C10083v.m14454j0(mo1591b(), ", ", "{", "}", new C10065d(this, 0), 24);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return mo1594f();
    }
}
