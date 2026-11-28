package bi;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p819pi.InterfaceC21668d;

/* JADX INFO: renamed from: bi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10069h<K, V> extends AbstractMap<K, V> implements Map<K, V>, InterfaceC21668d {
    /* JADX INFO: renamed from: a */
    public abstract Set<Map.Entry<K, V>> mo1600a();

    /* JADX INFO: renamed from: b */
    public abstract /* bridge */ Set<Object> mo1601b();

    /* JADX INFO: renamed from: c */
    public abstract /* bridge */ int mo1602c();

    /* JADX INFO: renamed from: d */
    public abstract /* bridge */ Collection<Object> mo1603d();

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return mo1600a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return (Set<K>) mo1601b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return mo1602c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) mo1603d();
    }
}
