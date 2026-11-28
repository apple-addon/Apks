package p042bi;

/* JADX INFO: renamed from: bi.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3147k<T> implements java.util.Collection<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f36245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36246b;

    public C3147k(T[] r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f36245a = r2
            r1.f36246b = r3
            return
    }

    @Override // java.util.Collection
    public final boolean add(T r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection<? extends T> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            T[] r0 = r0.f36245a
            boolean r0 = p042bi.n.N(r0, r1)
            return r0
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            return r1
        L12:
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r4.next()
            T[] r2 = r3.f36245a
            boolean r0 = p042bi.n.N(r2, r0)
            if (r0 != 0) goto L16
            r3 = 0
            return r3
        L2a:
            return r1
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            T[] r0 = r0.f36245a
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<T> iterator() {
            r0 = this;
            T[] r0 = r0.f36245a
            kotlin.jvm.internal.b r0 = D1.c.s(r0)
            return r0
    }

    @Override // java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean removeAll(java.util.Collection<?> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final int size() {
            r0 = this;
            T[] r0 = r0.f36245a
            int r0 = r0.length
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
            r2 = this;
            T[] r0 = r2.f36245a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            boolean r2 = r2.f36246b
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            if (r2 == 0) goto L18
            java.lang.Class r2 = r0.getClass()
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L18
            return r0
        L18:
            int r2 = r0.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r0, r2, r1)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
            return r1
    }
}
