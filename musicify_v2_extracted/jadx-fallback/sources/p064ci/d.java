package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<K, V> extends p064ci.a<java.util.Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p064ci.c<K, V> f37338a;

    public d(p064ci.c<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f37338a = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection<? extends java.util.Map.Entry<K, V>> r1) {
            r0 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            ci.c<K, V> r0 = r0.f37338a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<K, V> r1 = r1.f37338a
            boolean r1 = r1.f(r2)
            return r1
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            ci.c<K, V> r0 = r0.f37338a
            int r0 = r0.f37327j
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
            r0 = this;
            ci.c<K, V> r0 = r0.f37338a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r1 = this;
            ci.c<K, V> r1 = r1.f37338a
            r1.getClass()
            ci.c$b r0 = new ci.c$b
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<K, V> r0 = r1.f37338a
            r0.c()
            boolean r1 = super.removeAll(r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<K, V> r0 = r1.f37338a
            r0.c()
            boolean r1 = super.retainAll(r2)
            return r1
    }
}
