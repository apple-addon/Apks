package gk;

/* JADX INFO: renamed from: gk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p044bk.h(with = gk.f.class)
public final class C5006d extends gk.l implements java.util.List<gk.l>, p328pi.a {
    public static final gk.C5006d.a Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<gk.l> f58903a;

    /* JADX INFO: renamed from: gk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<gk.C5006d> serializer() {
                r0 = this;
                gk.f r0 = gk.f.f58905a
                return r0
        }
    }

    static {
            gk.d$a r0 = new gk.d$a
            r0.<init>()
            gk.C5006d.Companion = r0
            return
    }

    public C5006d(java.util.List<? extends gk.l> r2) {
            r1 = this;
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f58903a = r2
            return
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r1, gk.l r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final boolean addAll(int r1, java.util.Collection<? extends gk.l> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends gk.l> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof gk.l
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            gk.l r2 = (gk.l) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<gk.l> r1 = r1.f58903a
            boolean r1 = r1.contains(r2)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<gk.l> r1 = r1.f58903a
            boolean r1 = r1.containsAll(r2)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    @Override // java.util.List
    public final gk.l get(int r1) {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            java.lang.Object r0 = r0.get(r1)
            gk.l r0 = (gk.l) r0
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof gk.l
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            gk.l r2 = (gk.l) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<gk.l> r1 = r1.f58903a
            int r1 = r1.indexOf(r2)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<gk.l> iterator() {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof gk.l
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            gk.l r2 = (gk.l) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<gk.l> r1 = r1.f58903a
            int r1 = r1.lastIndexOf(r2)
            return r1
    }

    @Override // java.util.List
    public final java.util.ListIterator<gk.l> listIterator() {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            java.util.ListIterator r0 = r0.listIterator()
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator<gk.l> listIterator(int r1) {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            java.util.ListIterator r0 = r0.listIterator(r1)
            return r0
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ gk.l remove(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final void replaceAll(java.util.function.UnaryOperator<gk.l> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ gk.l set(int r1, gk.l r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List
    public final void sort(java.util.Comparator<? super gk.l> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final java.util.List<gk.l> subList(int r1, int r2) {
            r0 = this;
            java.util.List<gk.l> r0 = r0.f58903a
            java.util.List r0 = r0.subList(r1, r2)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.List<gk.l> r6 = r6.f58903a
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r3 = "]"
            r4 = 0
            java.lang.String r1 = ","
            java.lang.String r2 = "["
            r5 = 56
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
