package p042bi;

/* JADX INFO: renamed from: bi.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3144h<K, V> extends java.util.AbstractMap<K, V> implements java.util.Map<K, V>, p328pi.d {
    public abstract java.util.Set<java.util.Map.Entry<K, V>> a();

    public abstract /* bridge */ java.util.Set<java.lang.Object> b();

    public abstract /* bridge */ int c();

    public abstract /* bridge */ java.util.Collection<java.lang.Object> d();

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r0 = this;
            java.util.Set r0 = r0.a()
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ java.util.Set<K> keySet() {
            r0 = this;
            java.util.Set r0 = r0.b()
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
            r0 = this;
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ java.util.Collection<V> values() {
            r0 = this;
            java.util.Collection r0 = r0.d()
            return r0
    }
}
