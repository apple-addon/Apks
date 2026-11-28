package p291o1;

/* JADX INFO: renamed from: o1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5585u implements java.util.List<O0.i.c>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.H<java.lang.Object> f66798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.D f66799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66800c;

    /* JADX INFO: renamed from: o1.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements java.util.ListIterator<O0.i.c>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f66803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5585u f66804d;

        public a(p291o1.C5585u r2, int r3, int r4) {
                r1 = this;
                r4 = r4 & 1
                r0 = 0
                if (r4 == 0) goto L6
                r3 = r0
            L6:
                F.H<java.lang.Object> r4 = r2.f66798a
                int r4 = r4.f3527b
                r1.<init>(r2, r3, r0, r4)
                return
        }

        public a(p291o1.C5585u r1, int r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f66804d = r1
                r0.f66801a = r2
                r0.f66802b = r3
                r0.f66803c = r4
                return
        }

        @Override // java.util.ListIterator
        public final /* bridge */ /* synthetic */ void add(O0.i.c r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f66801a
                int r1 = r1.f66803c
                if (r0 >= r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r1 = this;
                int r0 = r1.f66801a
                int r1 = r1.f66802b
                if (r0 <= r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final java.lang.Object next() {
                r3 = this;
                o1.u r0 = r3.f66804d
                F.H<java.lang.Object> r0 = r0.f66798a
                int r1 = r3.f66801a
                int r2 = r1 + 1
                r3.f66801a = r2
                java.lang.Object r3 = r0.b(r1)
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
                kotlin.jvm.internal.l.e(r3, r0)
                O0.i$c r3 = (O0.i.c) r3
                return r3
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r1 = this;
                int r0 = r1.f66801a
                int r1 = r1.f66802b
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.ListIterator
        public final O0.i.c previous() {
                r2 = this;
                o1.u r0 = r2.f66804d
                F.H<java.lang.Object> r0 = r0.f66798a
                int r1 = r2.f66801a
                int r1 = r1 + (-1)
                r2.f66801a = r1
                java.lang.Object r2 = r0.b(r1)
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
                kotlin.jvm.internal.l.e(r2, r0)
                O0.i$c r2 = (O0.i.c) r2
                return r2
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r1 = this;
                int r0 = r1.f66801a
                int r1 = r1.f66802b
                int r0 = r0 - r1
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.ListIterator
        public final /* bridge */ /* synthetic */ void set(O0.i.c r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: o1.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements java.util.List<O0.i.c>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f66805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5585u f66807c;

        public b(p291o1.C5585u r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f66807c = r1
                r0.f66805a = r2
                r0.f66806b = r3
                return
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ void add(int r1, O0.i.c r2) {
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
        public final boolean addAll(int r1, java.util.Collection<? extends O0.i.c> r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends O0.i.c> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        public final /* bridge */ /* synthetic */ void addFirst(java.lang.Object r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        public final /* bridge */ /* synthetic */ void addLast(java.lang.Object r1) {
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
        public final boolean contains(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof O0.i.c
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                O0.i$c r3 = (O0.i.c) r3
                int r2 = r2.indexOf(r3)
                r3 = -1
                if (r2 == r3) goto L11
                r2 = 1
                return r2
            L11:
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r2) {
                r1 = this;
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L6:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1a
                java.lang.Object r0 = r2.next()
                O0.i$c r0 = (O0.i.c) r0
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L1a:
                r1 = 1
                return r1
        }

        @Override // java.util.List
        public final O0.i.c get(int r2) {
                r1 = this;
                o1.u r0 = r1.f66807c
                F.H<java.lang.Object> r0 = r0.f66798a
                int r1 = r1.f66805a
                int r2 = r2 + r1
                java.lang.Object r1 = r0.b(r2)
                java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
                kotlin.jvm.internal.l.e(r1, r2)
                O0.i$c r1 = (O0.i.c) r1
                return r1
        }

        @Override // java.util.List
        public final int indexOf(java.lang.Object r6) {
                r5 = this;
                boolean r0 = r6 instanceof O0.i.c
                r1 = -1
                if (r0 != 0) goto L6
                return r1
            L6:
                O0.i$c r6 = (O0.i.c) r6
                int r0 = r5.f66805a
                int r2 = r5.f66806b
                if (r0 > r2) goto L24
                r3 = r0
            Lf:
                o1.u r4 = r5.f66807c
                F.H<java.lang.Object> r4 = r4.f66798a
                java.lang.Object r4 = r4.b(r3)
                boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
                if (r4 == 0) goto L1f
                int r3 = r3 - r0
                return r3
            L1f:
                if (r3 == r2) goto L24
                int r3 = r3 + 1
                goto Lf
            L24:
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                int r0 = r0.size()
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<O0.i.c> iterator() {
                r3 = this;
                o1.u$a r0 = new o1.u$a
                int r1 = r3.f66805a
                int r2 = r3.f66806b
                o1.u r3 = r3.f66807c
                r0.<init>(r3, r1, r1, r2)
                return r0
        }

        @Override // java.util.List
        public final int lastIndexOf(java.lang.Object r5) {
                r4 = this;
                boolean r0 = r5 instanceof O0.i.c
                r1 = -1
                if (r0 != 0) goto L6
                return r1
            L6:
                O0.i$c r5 = (O0.i.c) r5
                int r0 = r4.f66806b
                int r2 = r4.f66805a
                if (r2 > r0) goto L23
            Le:
                o1.u r3 = r4.f66807c
                F.H<java.lang.Object> r3 = r3.f66798a
                java.lang.Object r3 = r3.b(r0)
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 == 0) goto L1e
                int r0 = r0 - r2
                return r0
            L1e:
                if (r0 == r2) goto L23
                int r0 = r0 + (-1)
                goto Le
            L23:
                return r1
        }

        @Override // java.util.List
        public final java.util.ListIterator<O0.i.c> listIterator() {
                r3 = this;
                o1.u$a r0 = new o1.u$a
                int r1 = r3.f66805a
                int r2 = r3.f66806b
                o1.u r3 = r3.f66807c
                r0.<init>(r3, r1, r1, r2)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<O0.i.c> listIterator(int r4) {
                r3 = this;
                o1.u$a r0 = new o1.u$a
                int r1 = r3.f66805a
                int r4 = r4 + r1
                int r2 = r3.f66806b
                o1.u r3 = r3.f66807c
                r0.<init>(r3, r4, r1, r2)
                return r0
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ O0.i.c remove(int r1) {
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
        public final boolean removeAll(java.util.Collection<?> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        public final /* bridge */ /* synthetic */ java.lang.Object removeFirst() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }

        public final /* bridge */ /* synthetic */ java.lang.Object removeLast() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.List
        public final void replaceAll(java.util.function.UnaryOperator<O0.i.c> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ O0.i.c set(int r1, O0.i.c r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
                r1 = this;
                int r0 = r1.f66806b
                int r1 = r1.f66805a
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.List
        public final void sort(java.util.Comparator<? super O0.i.c> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.List
        public final java.util.List<O0.i.c> subList(int r3, int r4) {
                r2 = this;
                o1.u$b r0 = new o1.u$b
                int r1 = r2.f66805a
                int r3 = r3 + r1
                int r1 = r1 + r4
                o1.u r2 = r2.f66807c
                r0.<init>(r2, r3, r1)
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

    public C5585u() {
            r2 = this;
            r2.<init>()
            F.H r0 = new F.H
            r1 = 16
            r0.<init>(r1)
            r2.f66798a = r0
            F.D r0 = new F.D
            r0.<init>(r1)
            r2.f66799b = r0
            r0 = -1
            r2.f66800c = r0
            return
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r1, O0.i.c r2) {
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
    public final boolean addAll(int r1, java.util.Collection<? extends O0.i.c> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends O0.i.c> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final /* bridge */ /* synthetic */ void addFirst(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final /* bridge */ /* synthetic */ void addLast(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r1 = this;
            r0 = -1
            r1.f66800c = r0
            F.H<java.lang.Object> r0 = r1.f66798a
            r0.j()
            r0 = 0
            F.D r1 = r1.f66799b
            r1.f3662b = r0
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof O0.i.c
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            O0.i$c r3 = (O0.i.c) r3
            int r2 = r2.indexOf(r3)
            r3 = -1
            if (r2 == r3) goto L11
            r2 = 1
            return r2
        L11:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
            O0.i$c r0 = (O0.i.c) r0
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L1a:
            r1 = 1
            return r1
    }

    public final long d() {
            r7 = this;
            r0 = 2139095040(0x7f800000, float:Infinity)
            r1 = 0
            long r0 = Ij.b.b(r0, r1, r1)
            int r2 = r7.f66800c
            int r2 = r2 + 1
            int r3 = p042bi.o.s(r7)
            if (r2 > r3) goto L44
        L11:
            F.D r4 = r7.f66799b
            if (r2 < 0) goto L3a
            int r5 = r4.f3662b
            if (r2 >= r5) goto L3d
            long[] r4 = r4.f3661a
            r4 = r4[r2]
            int r6 = p291o1.C5581p.a(r4, r0)
            if (r6 >= 0) goto L24
            r0 = r4
        L24:
            float r4 = p291o1.C5581p.b(r0)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L34
            boolean r4 = p291o1.C5581p.d(r0)
            if (r4 == 0) goto L34
            goto L39
        L34:
            if (r2 == r3) goto L39
            int r2 = r2 + 1
            goto L11
        L39:
            return r0
        L3a:
            r4.getClass()
        L3d:
            java.lang.String r7 = "Index must be between 0 and size"
            E.a.m(r7)
            r7 = 0
            throw r7
        L44:
            return r0
    }

    public final void e(int r3, int r4) {
            r2 = this;
            if (r3 < r4) goto L3
            goto L26
        L3:
            F.H<java.lang.Object> r0 = r2.f66798a
            r0.m(r3, r4)
            F.D r2 = r2.f66799b
            r0 = 0
            if (r3 < 0) goto L2d
            int r1 = r2.f3662b
            if (r3 > r1) goto L30
            if (r4 < 0) goto L30
            if (r4 > r1) goto L30
            if (r4 < r3) goto L27
            if (r4 == r3) goto L26
            if (r4 >= r1) goto L20
            long[] r0 = r2.f3661a
            p242la.C5335f0.j(r0, r0, r3, r4, r1)
        L20:
            int r0 = r2.f3662b
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f3662b = r0
        L26:
            return
        L27:
            java.lang.String r2 = "The end index must be < start index"
            E.a.l(r2)
            throw r0
        L2d:
            r2.getClass()
        L30:
            java.lang.String r2 = "Index must be between 0 and size"
            E.a.m(r2)
            throw r0
    }

    @Override // java.util.List
    public final O0.i.c get(int r1) {
            r0 = this;
            F.H<java.lang.Object> r0 = r0.f66798a
            java.lang.Object r0 = r0.b(r1)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            kotlin.jvm.internal.l.e(r0, r1)
            O0.i$c r0 = (O0.i.c) r0
            return r0
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof O0.i.c
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            O0.i$c r5 = (O0.i.c) r5
            int r0 = p042bi.o.s(r4)
            if (r0 < 0) goto L21
            r2 = 0
        Lf:
            F.H<java.lang.Object> r3 = r4.f66798a
            java.lang.Object r3 = r3.b(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 == 0) goto L1c
            return r2
        L1c:
            if (r2 == r0) goto L21
            int r2 = r2 + 1
            goto Lf
        L21:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            F.H<java.lang.Object> r0 = r0.f66798a
            boolean r0 = r0.d()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<O0.i.c> iterator() {
            r3 = this;
            o1.u$a r0 = new o1.u$a
            r1 = 7
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof O0.i.c
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            O0.i$c r4 = (O0.i.c) r4
            int r0 = p042bi.o.s(r3)
        Lc:
            if (r1 >= r0) goto L1e
            F.H<java.lang.Object> r2 = r3.f66798a
            java.lang.Object r2 = r2.b(r0)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L1b
            return r0
        L1b:
            int r0 = r0 + (-1)
            goto Lc
        L1e:
            return r1
    }

    @Override // java.util.List
    public final java.util.ListIterator<O0.i.c> listIterator() {
            r3 = this;
            o1.u$a r0 = new o1.u$a
            r1 = 7
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator<O0.i.c> listIterator(int r3) {
            r2 = this;
            o1.u$a r0 = new o1.u$a
            r1 = 6
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ O0.i.c remove(int r1) {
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
    public final boolean removeAll(java.util.Collection<?> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final /* bridge */ /* synthetic */ java.lang.Object removeFirst() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    public final /* bridge */ /* synthetic */ java.lang.Object removeLast() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.List
    public final void replaceAll(java.util.function.UnaryOperator<O0.i.c> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ O0.i.c set(int r1, O0.i.c r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r0 = this;
            F.H<java.lang.Object> r0 = r0.f66798a
            int r0 = r0.f3527b
            return r0
    }

    @Override // java.util.List
    public final void sort(java.util.Comparator<? super O0.i.c> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final java.util.List<O0.i.c> subList(int r2, int r3) {
            r1 = this;
            o1.u$b r0 = new o1.u$b
            r0.<init>(r1, r2, r3)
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
