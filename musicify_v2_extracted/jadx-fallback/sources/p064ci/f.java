package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<V> extends p042bi.AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p064ci.c<?, V> f37340a;

    public f(p064ci.c<?, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f37340a = r1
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
    public final boolean addAll(java.util.Collection<? extends V> r1) {
            r0 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r0 = this;
            ci.c<?, V> r0 = r0.f37340a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            ci.c<?, V> r0 = r0.f37340a
            boolean r0 = r0.containsValue(r1)
            return r0
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
            r0 = this;
            ci.c<?, V> r0 = r0.f37340a
            int r0 = r0.f37327j
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            ci.c<?, V> r0 = r0.f37340a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r1 = this;
            ci.c<?, V> r1 = r1.f37340a
            r1.getClass()
            ci.c$f r0 = new ci.c$f
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            ci.c<?, V> r0 = r0.f37340a
            r0.c()
            int r1 = r0.k(r1)
            if (r1 >= 0) goto Ld
            r0 = 0
            return r0
        Ld:
            r0.o(r1)
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<?, V> r0 = r1.f37340a
            r0.c()
            boolean r1 = super.removeAll(r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<?, V> r0 = r1.f37340a
            r0.c()
            boolean r1 = super.retainAll(r2)
            return r1
    }
}
