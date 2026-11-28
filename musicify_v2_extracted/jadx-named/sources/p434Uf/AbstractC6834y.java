package p434Uf;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p112F3.C1258p;

/* JADX INFO: renamed from: Uf.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6834y<K, V> extends AbstractC6836z implements Map<K, V> {
    @Override // java.util.Map
    public final void clear() {
        ((C1258p.b) this).f3817a.clear();
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return (Set<Map.Entry<K, V>>) ((C1258p.b) this).f3817a.entrySet();
    }

    public boolean isEmpty() {
        return ((C1258p.b) this).f3817a.isEmpty();
    }

    public Set<K> keySet() {
        return (Set<K>) ((C1258p.b) this).f3817a.keySet();
    }

    @Override // java.util.Map
    public final V put(K k10, V v9) {
        return (V) ((C1258p.b) this).f3817a.put(k10, v9);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        ((C1258p.b) this).f3817a.putAll(map);
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        return (V) ((C1258p.b) this).f3817a.remove(obj);
    }

    public int size() {
        return ((C1258p.b) this).f3817a.size();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return (Collection<V>) ((C1258p.b) this).f3817a.values();
    }
}
