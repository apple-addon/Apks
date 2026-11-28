package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Z<K, V> {
    java.util.Collection<java.util.Map.Entry<K, V>> a();

    java.util.Map<K, java.util.Collection<V>> b();

    void clear();

    java.util.Collection<V> get(K r1);

    java.util.Set<K> keySet();

    boolean remove(java.lang.Object r1, java.lang.Object r2);

    int size();
}
