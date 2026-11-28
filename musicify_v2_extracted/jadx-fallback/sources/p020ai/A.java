package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class A implements java.util.Collection<p020ai.z>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f29089a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<p020ai.z>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f29090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29091b;

        public a(long[] r1) {
                r0 = this;
                r0.<init>()
                r0.f29090a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f29091b
                long[] r1 = r1.f29090a
                int r1 = r1.length
                if (r0 >= r1) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final p020ai.z next() {
                r3 = this;
                int r0 = r3.f29091b
                long[] r1 = r3.f29090a
                int r2 = r1.length
                if (r0 >= r2) goto L13
                int r2 = r0 + 1
                r3.f29091b = r2
                r0 = r1[r0]
                ai.z r3 = new ai.z
                r3.<init>(r0)
                return r3
            L13:
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                int r3 = r3.f29091b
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

    public /* synthetic */ A(long[] r1) {
            r0 = this;
            r0.<init>()
            r0.f29089a = r1
            return
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(p020ai.z r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection<? extends p020ai.z> r1) {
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
    public final boolean contains(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof p020ai.z
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ai.z r7 = (p020ai.z) r7
            long r2 = r7.f29130a
            long[] r6 = r6.f29089a
            int r7 = r6.length
            r0 = r1
        Le:
            if (r0 >= r7) goto L1a
            r4 = r6[r0]
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L17
            goto L1b
        L17:
            int r0 = r0 + 1
            goto Le
        L1a:
            r0 = -1
        L1b:
            if (r0 < 0) goto L1f
            r6 = 1
            return r6
        L1f:
            return r1
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r10) {
            r9 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r0 = r10
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L43
        L12:
            java.util.Iterator r10 = r10.iterator()
        L16:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r10.next()
            boolean r2 = r0 instanceof p020ai.z
            r3 = 0
            if (r2 == 0) goto L42
            ai.z r0 = (p020ai.z) r0
            long r4 = r0.f29130a
            long[] r0 = r9.f29089a
            int r2 = r0.length
            r6 = r3
        L2d:
            if (r6 >= r2) goto L39
            r7 = r0[r6]
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 != 0) goto L36
            goto L3a
        L36:
            int r6 = r6 + 1
            goto L2d
        L39:
            r6 = -1
        L3a:
            if (r6 < 0) goto L3e
            r0 = r1
            goto L3f
        L3e:
            r0 = r3
        L3f:
            if (r0 == 0) goto L42
            goto L16
        L42:
            return r3
        L43:
            return r1
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.A
            if (r0 != 0) goto L5
            goto L11
        L5:
            ai.A r2 = (p020ai.A) r2
            long[] r2 = r2.f29089a
            long[] r1 = r1.f29089a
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
            long[] r0 = r0.f29089a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            long[] r0 = r0.f29089a
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<p020ai.z> iterator() {
            r1 = this;
            ai.A$a r0 = new ai.A$a
            long[] r1 = r1.f29089a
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
            long[] r0 = r0.f29089a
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
            java.lang.String r1 = "ULongArray(storage="
            r0.<init>(r1)
            long[] r2 = r2.f29089a
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
