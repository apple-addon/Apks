package G1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements java.util.Collection<G1.b>, p328pi.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G1.c f4537c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<G1.b> f4538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4539b;

    static {
            G1.c r0 = new G1.c
            bi.x r1 = p042bi.x.f36258a
            r0.<init>(r1)
            G1.c.f4537c = r0
            return
    }

    public c(java.util.List<G1.b> r1) {
            r0 = this;
            r0.<init>()
            r0.f4538a = r1
            int r1 = r1.size()
            r0.f4539b = r1
            return
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(G1.b r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection<? extends G1.b> r1) {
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
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G1.b
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            G1.b r2 = (G1.b) r2
            java.util.List<G1.b> r1 = r1.f4538a
            boolean r1 = r1.contains(r2)
            return r1
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r1) {
            r0 = this;
            java.util.List<G1.b> r0 = r0.f4538a
            boolean r0 = r0.containsAll(r1)
            return r0
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof G1.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G1.c r4 = (G1.c) r4
            java.util.List<G1.b> r4 = r4.f4538a
            java.util.List<G1.b> r3 = r3.f4538a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // java.util.Collection
    public final int hashCode() {
            r0 = this;
            java.util.List<G1.b> r0 = r0.f4538a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            java.util.List<G1.b> r0 = r0.f4538a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<G1.b> iterator() {
            r0 = this;
            java.util.List<G1.b> r0 = r0.f4538a
            java.util.Iterator r0 = r0.iterator()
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
    public final boolean removeIf(java.util.function.Predicate<? super G1.b> r1) {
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
            int r0 = r0.f4539b
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] r1) {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.b(r0, r1)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LocaleList(localeList="
            r0.<init>(r1)
            java.util.List<G1.b> r2 = r2.f4538a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
