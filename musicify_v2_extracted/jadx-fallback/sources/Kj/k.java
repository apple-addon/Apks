package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<K, V> extends p042bi.AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kj.e<K, V> f11295a;

    public k(Kj.e<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11295a = r2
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
            Kj.e<K, V> r0 = r0.f11295a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Kj.e<K, V> r0 = r0.f11295a
            boolean r0 = r0.containsValue(r1)
            return r0
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
            r0 = this;
            Kj.e<K, V> r0 = r0.f11295a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r6 = this;
            Kj.l r0 = new Kj.l
            java.lang.String r1 = "builder"
            Kj.e<K, V> r6 = r6.f11295a
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        Le:
            if (r3 >= r1) goto L1b
            Kj.w r4 = new Kj.w
            r5 = 1
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto Le
        L1b:
            r0.<init>(r6, r2)
            return r0
    }
}
