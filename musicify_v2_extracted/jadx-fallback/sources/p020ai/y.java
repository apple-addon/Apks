package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class y implements java.util.Collection<p020ai.x>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f29127a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<p020ai.x>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f29128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29129b;

        public a(int[] r1) {
                r0 = this;
                r0.<init>()
                r0.f29128a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f29129b
                int[] r1 = r1.f29128a
                int r1 = r1.length
                if (r0 >= r1) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final p020ai.x next() {
                r3 = this;
                int r0 = r3.f29129b
                int[] r1 = r3.f29128a
                int r2 = r1.length
                if (r0 >= r2) goto L13
                int r2 = r0 + 1
                r3.f29129b = r2
                r3 = r1[r0]
                ai.x r0 = new ai.x
                r0.<init>(r3)
                return r0
            L13:
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                int r3 = r3.f29129b
                java.lang.String r3 = java.lang.String.valueOf(r3)
                r0.<init>(r3)
                throw r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }
    }

    public /* synthetic */ y(int[] r1) {
            r0 = this;
            r0.<init>()
            r0.f29127a = r1
            return
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(p020ai.x r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection<? extends p020ai.x> r1) {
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
            boolean r0 = r2 instanceof p020ai.x
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            ai.x r2 = (p020ai.x) r2
            int r2 = r2.f29126a
            int[] r1 = r1.f29127a
            boolean r1 = p042bi.n.M(r2, r1)
            return r1
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L32
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r3.next()
            boolean r1 = r0 instanceof p020ai.x
            if (r1 == 0) goto L30
            ai.x r0 = (p020ai.x) r0
            int r0 = r0.f29126a
            int[] r1 = r2.f29127a
            boolean r0 = p042bi.n.M(r0, r1)
            if (r0 == 0) goto L30
            goto L15
        L30:
            r2 = 0
            return r2
        L32:
            r2 = 1
            return r2
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.y
            if (r0 != 0) goto L5
            goto L11
        L5:
            ai.y r2 = (p020ai.y) r2
            int[] r2 = r2.f29127a
            int[] r1 = r1.f29127a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // java.util.Collection
    public final int hashCode() {
            r0 = this;
            int[] r0 = r0.f29127a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            int[] r0 = r0.f29127a
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<p020ai.x> iterator() {
            r1 = this;
            ai.y$a r0 = new ai.y$a
            int[] r1 = r1.f29127a
            r0.<init>(r1)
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
            int[] r0 = r0.f29127a
            int r0 = r0.length
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UIntArray(storage="
            r0.<init>(r1)
            int[] r2 = r2.f29127a
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
