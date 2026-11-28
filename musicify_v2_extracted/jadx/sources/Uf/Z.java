package Uf;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Z<K, V> {
    Collection<Map.Entry<K, V>> a();

    Map<K, Collection<V>> b();

    void clear();

    Collection<V> get(K k10);

    Set<K> keySet();

    boolean remove(Object obj, Object obj2);

    int size();
}
