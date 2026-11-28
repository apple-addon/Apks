package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<K, V> extends E0.a<java.util.Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.f<K, V> f3029a;

    public h(E0.f<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f3029a = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            E0.f<K, V> r0 = r0.f3029a
            r0.clear()
            return
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            E0.f<K, V> r0 = r0.f3029a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r1 = this;
            E0.i r0 = new E0.i
            E0.f<K, V> r1 = r1.f3029a
            r0.<init>(r1)
            return r0
    }
}
