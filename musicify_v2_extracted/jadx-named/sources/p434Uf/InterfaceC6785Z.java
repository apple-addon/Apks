package p434Uf;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Uf.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC6785Z<K, V> {
    /* JADX INFO: renamed from: a */
    Collection<Map.Entry<K, V>> mo9138a();

    /* JADX INFO: renamed from: b */
    Map<K, Collection<V>> mo9139b();

    void clear();

    Collection<V> get(K k10);

    Set<K> keySet();

    boolean remove(Object obj, Object obj2);

    int size();
}
