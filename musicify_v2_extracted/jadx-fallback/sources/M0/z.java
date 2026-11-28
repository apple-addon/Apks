package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z<T> implements java.util.List<T>, p328pi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.q<T> f11957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11960d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.D f11961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M0.z<T> f11962b;

        public a(kotlin.jvm.internal.D r1, M0.z<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f11961a = r1
                r0.f11962b = r2
                return
        }

        @Override // java.util.ListIterator
        public final void add(java.lang.Object r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Cannot modify a state list through an iterator"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                kotlin.jvm.internal.D r0 = r2.f11961a
                int r0 = r0.f62967a
                M0.z<T> r2 = r2.f11962b
                int r2 = r2.f11960d
                r1 = 1
                int r2 = r2 - r1
                if (r0 >= r2) goto Ld
                return r1
            Ld:
                r2 = 0
                return r2
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                kotlin.jvm.internal.D r0 = r0.f11961a
                int r0 = r0.f62967a
                if (r0 < 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
                r3 = this;
                kotlin.jvm.internal.D r0 = r3.f11961a
                int r1 = r0.f62967a
                int r1 = r1 + 1
                M0.z<T> r3 = r3.f11962b
                int r2 = r3.f11960d
                M0.r.a(r1, r2)
                r0.f62967a = r1
                java.lang.Object r3 = r3.get(r1)
                return r3
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                kotlin.jvm.internal.D r0 = r0.f11961a
                int r0 = r0.f62967a
                int r0 = r0 + 1
                return r0
        }

        @Override // java.util.ListIterator
        public final T previous() {
                r3 = this;
                kotlin.jvm.internal.D r0 = r3.f11961a
                int r1 = r0.f62967a
                M0.z<T> r3 = r3.f11962b
                int r2 = r3.f11960d
                M0.r.a(r1, r2)
                int r2 = r1 + (-1)
                r0.f62967a = r2
                java.lang.Object r3 = r3.get(r1)
                return r3
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                kotlin.jvm.internal.D r0 = r0.f11961a
                int r0 = r0.f62967a
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Cannot modify a state list through an iterator"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.ListIterator
        public final void set(java.lang.Object r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Cannot modify a state list through an iterator"
                r0.<init>(r1)
                throw r0
        }
    }

    public z(M0.q<T> r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f11957a = r1
            r0.f11958b = r2
            int r1 = M0.r.d(r1)
            r0.f11959c = r1
            int r3 = r3 - r2
            r0.f11960d = r3
            return
    }

    @Override // java.util.List
    public final void add(int r2, T r3) {
            r1 = this;
            r1.d()
            int r0 = r1.f11958b
            int r0 = r0 + r2
            M0.q<T> r2 = r1.f11957a
            r2.add(r0, r3)
            int r3 = r1.f11960d
            int r3 = r3 + 1
            r1.f11960d = r3
            int r2 = M0.r.d(r2)
            r1.f11959c = r2
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T r3) {
            r2 = this;
            r2.d()
            int r0 = r2.f11960d
            int r1 = r2.f11958b
            int r1 = r1 + r0
            M0.q<T> r0 = r2.f11957a
            r0.add(r1, r3)
            int r3 = r2.f11960d
            r1 = 1
            int r3 = r3 + r1
            r2.f11960d = r3
            int r3 = M0.r.d(r0)
            r2.f11959c = r3
            return r1
    }

    @Override // java.util.List
    public final boolean addAll(int r3, java.util.Collection<? extends T> r4) {
            r2 = this;
            r2.d()
            int r0 = r2.f11958b
            int r3 = r3 + r0
            M0.q<T> r0 = r2.f11957a
            boolean r3 = r0.addAll(r3, r4)
            if (r3 == 0) goto L1d
            int r1 = r2.f11960d
            int r4 = r4.size()
            int r4 = r4 + r1
            r2.f11960d = r4
            int r4 = M0.r.d(r0)
            r2.f11959c = r4
        L1d:
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends T> r2) {
            r1 = this;
            int r0 = r1.f11960d
            boolean r1 = r1.addAll(r0, r2)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r3 = this;
            int r0 = r3.f11960d
            if (r0 <= 0) goto L1a
            r3.d()
            int r0 = r3.f11960d
            int r1 = r3.f11958b
            int r0 = r0 + r1
            M0.q<T> r2 = r3.f11957a
            r2.f(r1, r0)
            r0 = 0
            r3.f11960d = r0
            int r0 = M0.r.d(r2)
            r3.f11959c = r0
        L1a:
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.indexOf(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            return r1
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L15
            r2 = 0
            return r2
        L27:
            return r1
    }

    public final void d() {
            r1 = this;
            M0.q<T> r0 = r1.f11957a
            int r0 = M0.r.d(r0)
            int r1 = r1.f11959c
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
    }

    @Override // java.util.List
    public final T get(int r2) {
            r1 = this;
            r1.d()
            int r0 = r1.f11960d
            M0.r.a(r2, r0)
            int r0 = r1.f11958b
            int r0 = r0 + r2
            M0.q<T> r1 = r1.f11957a
            java.lang.Object r1 = r1.get(r0)
            return r1
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            r4.d()
            int r0 = r4.f11960d
            int r1 = r4.f11958b
            int r0 = r0 + r1
            ui.f r0 = p425ui.j.n(r1, r0)
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b
            r2 = r0
            bi.D r2 = (p042bi.D) r2
            int r2 = r2.a()
            M0.q<T> r3 = r4.f11957a
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
            if (r3 == 0) goto L10
            int r2 = r2 - r1
            return r2
        L2b:
            r4 = -1
            return r4
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.f11960d
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            r3.d()
            int r0 = r3.f11960d
            int r1 = r3.f11958b
            int r0 = r0 + r1
            int r0 = r0 + (-1)
        La:
            if (r0 < r1) goto L1d
            M0.q<T> r2 = r3.f11957a
            java.lang.Object r2 = r2.get(r0)
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L1a
            int r0 = r0 - r1
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto La
        L1d:
            r3 = -1
            return r3
    }

    @Override // java.util.List
    public final java.util.ListIterator<T> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // java.util.List
    public final java.util.ListIterator<T> listIterator(int r2) {
            r1 = this;
            r1.d()
            kotlin.jvm.internal.D r0 = new kotlin.jvm.internal.D
            r0.<init>()
            int r2 = r2 + (-1)
            r0.f62967a = r2
            M0.z$a r2 = new M0.z$a
            r2.<init>(r0, r1)
            return r2
    }

    @Override // java.util.List
    public final T remove(int r3) {
            r2 = this;
            r2.d()
            int r0 = r2.f11958b
            int r0 = r0 + r3
            M0.q<T> r3 = r2.f11957a
            java.lang.Object r0 = r3.remove(r0)
            int r1 = r2.f11960d
            int r1 = r1 + (-1)
            r2.f11960d = r1
            int r3 = M0.r.d(r3)
            r2.f11959c = r3
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.remove(r1)
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection<?> r4) {
            r3 = this;
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        L5:
            r1 = r0
        L6:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r4.next()
            boolean r2 = r3.remove(r2)
            if (r2 != 0) goto L18
            if (r1 == 0) goto L5
        L18:
            r1 = 1
            goto L6
        L1a:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r11) {
            r10 = this;
            r10.d()
            M0.q<T> r0 = r10.f11957a
            int r1 = r10.f11958b
            int r2 = r10.f11960d
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = M0.r.f11921a
            monitor-enter(r4)
            M0.v r5 = r0.f11920a     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r5, r6)     // Catch: java.lang.Throwable -> L79
            M0.y r5 = M0.n.h(r5)     // Catch: java.lang.Throwable -> L79
            M0.v r5 = (M0.v) r5     // Catch: java.lang.Throwable -> L79
            int r6 = r5.f11952d     // Catch: java.lang.Throwable -> L79
            D0.c r5 = r5.f11951c     // Catch: java.lang.Throwable -> L79
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L79
            monitor-exit(r4)
            kotlin.jvm.internal.l.d(r5)
            D0.h r4 = r5.q()
            java.util.List r7 = r4.subList(r1, r2)
            r7.retainAll(r11)
            D0.c r4 = r4.f()
            boolean r5 = kotlin.jvm.internal.l.c(r4, r5)
            r7 = 1
            if (r5 != 0) goto L60
            M0.v r5 = r0.f11920a
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r5, r8)
            java.lang.Object r8 = M0.n.f11908c
            monitor-enter(r8)
            M0.g r9 = M0.n.j()     // Catch: java.lang.Throwable -> L5d
            M0.y r5 = M0.n.w(r5, r0, r9)     // Catch: java.lang.Throwable -> L5d
            M0.v r5 = (M0.v) r5     // Catch: java.lang.Throwable -> L5d
            boolean r4 = M0.r.b(r5, r6, r4, r7)     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r8)
            M0.n.n(r9, r0)
            if (r4 == 0) goto Le
            goto L60
        L5d:
            r10 = move-exception
            monitor-exit(r8)
            throw r10
        L60:
            int r11 = r0.size()
            int r3 = r3 - r11
            if (r3 <= 0) goto L74
            M0.q<T> r11 = r10.f11957a
            int r11 = M0.r.d(r11)
            r10.f11959c = r11
            int r11 = r10.f11960d
            int r11 = r11 - r3
            r10.f11960d = r11
        L74:
            if (r3 <= 0) goto L77
            return r7
        L77:
            r10 = 0
            return r10
        L79:
            r10 = move-exception
            monitor-exit(r4)
            throw r10
    }

    @Override // java.util.List
    public final T set(int r2, T r3) {
            r1 = this;
            int r0 = r1.f11960d
            M0.r.a(r2, r0)
            r1.d()
            int r0 = r1.f11958b
            int r2 = r2 + r0
            M0.q<T> r0 = r1.f11957a
            java.lang.Object r2 = r0.set(r2, r3)
            int r3 = M0.r.d(r0)
            r1.f11959c = r3
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r0 = this;
            int r0 = r0.f11960d
            return r0
    }

    @Override // java.util.List
    public final java.util.List<T> subList(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto La
            if (r3 > r4) goto La
            int r0 = r2.f11960d
            if (r4 > r0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 != 0) goto L12
            java.lang.String r0 = "fromIndex or toIndex are out of bounds"
            p506z0.K0.a(r0)
        L12:
            r2.d()
            M0.z r0 = new M0.z
            int r1 = r2.f11958b
            int r3 = r3 + r1
            int r4 = r4 + r1
            M0.q<T> r2 = r2.f11957a
            r0.<init>(r2, r3, r4)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] r1) {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.b(r0, r1)
            return r0
    }
}
