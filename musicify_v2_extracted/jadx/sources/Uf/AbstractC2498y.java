package Uf;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Uf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2498y<K, V> extends AbstractC2499z implements Map<K, V> {
    @Override // java.util.Map
    public final void clear() {
        ((F3.p.b) this).f3805a.clear();
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return (Set<Map.Entry<K, V>>) ((F3.p.b) this).f3805a.entrySet();
    }

    public boolean isEmpty() {
        return ((F3.p.b) this).f3805a.isEmpty();
    }

    public Set<K> keySet() {
        return (Set<K>) ((F3.p.b) this).f3805a.keySet();
    }

    @Override // java.util.Map
    public final V put(K k10, V v9) {
        return (V) ((F3.p.b) this).f3805a.put(k10, v9);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        ((F3.p.b) this).f3805a.putAll(map);
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        return (V) ((F3.p.b) this).f3805a.remove(obj);
    }

    public int size() {
        return ((F3.p.b) this).f3805a.size();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return (Collection<V>) ((F3.p.b) this).f3805a.values();
    }
}
