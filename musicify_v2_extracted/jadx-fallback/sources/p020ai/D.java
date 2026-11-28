package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class D implements java.util.Collection<p020ai.C>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[] f29094a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<p020ai.C>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final short[] f29095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29096b;

        public a(short[] r1) {
                r0 = this;
                r0.<init>()
                r0.f29095a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f29096b
                short[] r1 = r1.f29095a
                int r1 = r1.length
                if (r0 >= r1) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final p020ai.C next() {
                r3 = this;
                int r0 = r3.f29096b
                short[] r1 = r3.f29095a
                int r2 = r1.length
                if (r0 >= r2) goto L13
                int r2 = r0 + 1
                r3.f29096b = r2
                short r3 = r1[r0]
                ai.C r0 = new ai.C
                r0.<init>(r3)
                return r0
            L13:
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                int r3 = r3.f29096b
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

    public /* synthetic */ D(short[] r1) {
            r0 = this;
            r0.<init>()
            r0.f29094a = r1
            return
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(p020ai.C r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection<? extends p020ai.C> r1) {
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
    public final boolean contains(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof p020ai.C
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ai.C r5 = (p020ai.C) r5
            short r5 = r5.f29093a
            short[] r4 = r4.f29094a
            int r0 = r4.length
            r2 = r1
        Le:
            if (r2 >= r0) goto L18
            short r3 = r4[r2]
            if (r5 != r3) goto L15
            goto L19
        L15:
            int r2 = r2 + 1
            goto Le
        L18:
            r2 = -1
        L19:
            if (r2 < 0) goto L1d
            r4 = 1
            return r4
        L1d:
            return r1
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r8) {
            r7 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L41
        L12:
            java.util.Iterator r8 = r8.iterator()
        L16:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r8.next()
            boolean r2 = r0 instanceof p020ai.C
            r3 = 0
            if (r2 == 0) goto L40
            ai.C r0 = (p020ai.C) r0
            short r0 = r0.f29093a
            short[] r2 = r7.f29094a
            int r4 = r2.length
            r5 = r3
        L2d:
            if (r5 >= r4) goto L37
            short r6 = r2[r5]
            if (r0 != r6) goto L34
            goto L38
        L34:
            int r5 = r5 + 1
            goto L2d
        L37:
            r5 = -1
        L38:
            if (r5 < 0) goto L3c
            r0 = r1
            goto L3d
        L3c:
            r0 = r3
        L3d:
            if (r0 == 0) goto L40
            goto L16
        L40:
            return r3
        L41:
            return r1
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.D
            if (r0 != 0) goto L5
            goto L11
        L5:
            ai.D r2 = (p020ai.D) r2
            short[] r2 = r2.f29094a
            short[] r1 = r1.f29094a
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
            short[] r0 = r0.f29094a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            short[] r0 = r0.f29094a
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<p020ai.C> iterator() {
            r1 = this;
            ai.D$a r0 = new ai.D$a
            short[] r1 = r1.f29094a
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
            short[] r0 = r0.f29094a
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
            java.lang.String r1 = "UShortArray(storage="
            r0.<init>(r1)
            short[] r2 = r2.f29094a
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
