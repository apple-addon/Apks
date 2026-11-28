package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<K, V> extends p042bi.AbstractC3145i<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.d<K, V> f11830a;

    public g(Lj.d<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11830a = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11830a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11830a
            Kj.e<K, Lj.a<V>> r0 = r0.f11823d
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11830a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<K> iterator() {
            r1 = this;
            Lj.h r0 = new Lj.h
            Lj.d<K, V> r1 = r1.f11830a
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            Lj.d<K, V> r1 = r1.f11830a
            Kj.e<K, Lj.a<V>> r0 = r1.f11823d
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto Lf
            r1.remove(r2)
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }
}
