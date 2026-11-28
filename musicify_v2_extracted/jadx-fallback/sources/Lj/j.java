package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<K, V> extends p042bi.AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.d<K, V> f11838a;

    public j(Lj.d<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11838a = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11838a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11838a
            boolean r0 = r0.containsValue(r1)
            return r0
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11838a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r1 = this;
            Lj.k r0 = new Lj.k
            Lj.d<K, V> r1 = r1.f11838a
            r0.<init>(r1)
            return r0
    }
}
