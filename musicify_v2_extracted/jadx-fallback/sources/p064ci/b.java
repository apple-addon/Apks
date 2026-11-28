package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<E> extends p042bi.AbstractC3143g<E> implements java.util.RandomAccess, java.io.Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p064ci.b f37301d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E[] f37302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37304c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends p042bi.AbstractC3143g<E> implements java.util.RandomAccess, java.io.Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E[] f37305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ci.b.a<E> f37308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p064ci.b<E> f37309e;

        /* JADX INFO: renamed from: ci.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0453a<E> implements java.util.ListIterator<E>, p328pi.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ci.b.a<E> f37310a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f37311b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f37312c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f37313d;

            public C0453a(ci.b.a<E> r1, int r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f37310a = r1
                    r0.f37311b = r2
                    r2 = -1
                    r0.f37312c = r2
                    int r1 = ci.b.a.f(r1)
                    r0.f37313d = r1
                    return
            }

            public final void a() {
                    r1 = this;
                    ci.b$a<E> r0 = r1.f37310a
                    ci.b<E> r0 = r0.f37309e
                    int r0 = p064ci.b.f(r0)
                    int r1 = r1.f37313d
                    if (r0 != r1) goto Ld
                    return
                Ld:
                    java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                    r1.<init>()
                    throw r1
            }

            @Override // java.util.ListIterator
            public final void add(E r3) {
                    r2 = this;
                    r2.a()
                    int r0 = r2.f37311b
                    int r1 = r0 + 1
                    r2.f37311b = r1
                    ci.b$a<E> r1 = r2.f37310a
                    r1.add(r0, r3)
                    r3 = -1
                    r2.f37312c = r3
                    int r3 = ci.b.a.f(r1)
                    r2.f37313d = r3
                    return
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                    r1 = this;
                    int r0 = r1.f37311b
                    ci.b$a<E> r1 = r1.f37310a
                    int r1 = r1.f37307c
                    if (r0 >= r1) goto La
                    r1 = 1
                    return r1
                La:
                    r1 = 0
                    return r1
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                    r0 = this;
                    int r0 = r0.f37311b
                    if (r0 <= 0) goto L6
                    r0 = 1
                    return r0
                L6:
                    r0 = 0
                    return r0
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final E next() {
                    r3 = this;
                    r3.a()
                    int r0 = r3.f37311b
                    ci.b$a<E> r1 = r3.f37310a
                    int r2 = r1.f37307c
                    if (r0 >= r2) goto L19
                    int r2 = r0 + 1
                    r3.f37311b = r2
                    r3.f37312c = r0
                    E[] r3 = r1.f37305a
                    int r1 = r1.f37306b
                    int r1 = r1 + r0
                    r3 = r3[r1]
                    return r3
                L19:
                    java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                    r3.<init>()
                    throw r3
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                    r0 = this;
                    int r0 = r0.f37311b
                    return r0
            }

            @Override // java.util.ListIterator
            public final E previous() {
                    r2 = this;
                    r2.a()
                    int r0 = r2.f37311b
                    if (r0 <= 0) goto L17
                    int r0 = r0 + (-1)
                    r2.f37311b = r0
                    r2.f37312c = r0
                    ci.b$a<E> r2 = r2.f37310a
                    E[] r1 = r2.f37305a
                    int r2 = r2.f37306b
                    int r2 = r2 + r0
                    r2 = r1[r2]
                    return r2
                L17:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    r2.<init>()
                    throw r2
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                    r0 = this;
                    int r0 = r0.f37311b
                    int r0 = r0 + (-1)
                    return r0
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                    r3 = this;
                    r3.a()
                    int r0 = r3.f37312c
                    r1 = -1
                    if (r0 == r1) goto L1a
                    ci.b$a<E> r2 = r3.f37310a
                    r2.e(r0)
                    int r0 = r3.f37312c
                    r3.f37311b = r0
                    r3.f37312c = r1
                    int r0 = ci.b.a.f(r2)
                    r3.f37313d = r0
                    return
                L1a:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r0 = "Call next() or previous() before removing element from the iterator."
                    r3.<init>(r0)
                    throw r3
            }

            @Override // java.util.ListIterator
            public final void set(E r3) {
                    r2 = this;
                    r2.a()
                    int r0 = r2.f37312c
                    r1 = -1
                    if (r0 == r1) goto Le
                    ci.b$a<E> r2 = r2.f37310a
                    r2.set(r0, r3)
                    return
                Le:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "Call next() or previous() before replacing element from the iterator."
                    r2.<init>(r3)
                    throw r2
            }
        }

        public a(E[] r2, int r3, int r4, ci.b.a<E> r5, p064ci.b<E> r6) {
                r1 = this;
                java.lang.String r0 = "backing"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "root"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.f37305a = r2
                r1.f37306b = r3
                r1.f37307c = r4
                r1.f37308d = r5
                r1.f37309e = r6
                int r2 = p064ci.b.f(r6)
                r1.modCount = r2
                return
        }

        public static final /* synthetic */ int f(ci.b.a r0) {
                int r0 = r0.modCount
                return r0
        }

        private final java.lang.Object writeReplace() {
                r2 = this;
                ci.b<E> r0 = r2.f37309e
                boolean r0 = r0.f37304c
                if (r0 == 0) goto Ld
                ci.g r0 = new ci.g
                r1 = 0
                r0.<init>(r1, r2)
                return r0
            Ld:
                java.io.NotSerializableException r2 = new java.io.NotSerializableException
                java.lang.String r0 = "The list cannot be serialized while it is being built."
                r2.<init>(r0)
                throw r2
        }

        public final void A(int r2, int r3) {
                r1 = this;
                if (r3 <= 0) goto L8
                int r0 = r1.modCount
                int r0 = r0 + 1
                r1.modCount = r0
            L8:
                ci.b$a<E> r0 = r1.f37308d
                if (r0 == 0) goto L10
                r0.A(r2, r3)
                goto L17
            L10:
                ci.b r0 = p064ci.b.f37301d
                ci.b<E> r0 = r1.f37309e
                r0.A(r2, r3)
            L17:
                int r2 = r1.f37307c
                int r2 = r2 - r3
                r1.f37307c = r2
                return
        }

        public final int B(int r2, int r3, java.util.Collection<? extends E> r4, boolean r5) {
                r1 = this;
                ci.b$a<E> r0 = r1.f37308d
                if (r0 == 0) goto L9
                int r2 = r0.B(r2, r3, r4, r5)
                goto L11
            L9:
                ci.b r0 = p064ci.b.f37301d
                ci.b<E> r0 = r1.f37309e
                int r2 = r0.B(r2, r3, r4, r5)
            L11:
                if (r2 <= 0) goto L19
                int r3 = r1.modCount
                int r3 = r3 + 1
                r1.modCount = r3
            L19:
                int r3 = r1.f37307c
                int r3 = r3 - r2
                r1.f37307c = r3
                return r2
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int r3, E r4) {
                r2 = this;
                r2.u()
                r2.s()
                int r0 = r2.f37307c
                if (r3 < 0) goto L13
                if (r3 > r0) goto L13
                int r0 = r2.f37306b
                int r0 = r0 + r3
                r2.q(r0, r4)
                return
            L13:
                java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
                java.lang.String r4 = "index: "
                java.lang.String r1 = ", size: "
                java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
                r2.<init>(r3)
                throw r2
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(E r3) {
                r2 = this;
                r2.u()
                r2.s()
                int r0 = r2.f37306b
                int r1 = r2.f37307c
                int r0 = r0 + r1
                r2.q(r0, r3)
                r2 = 1
                return r2
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int r3, java.util.Collection<? extends E> r4) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r4, r0)
                r2.u()
                r2.s()
                int r0 = r2.f37307c
                if (r3 < 0) goto L21
                if (r3 > r0) goto L21
                int r0 = r4.size()
                int r1 = r2.f37306b
                int r1 = r1 + r3
                r2.g(r1, r4, r0)
                if (r0 <= 0) goto L1f
                r2 = 1
                return r2
            L1f:
                r2 = 0
                return r2
            L21:
                java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
                java.lang.String r4 = "index: "
                java.lang.String r1 = ", size: "
                java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
                r2.<init>(r3)
                throw r2
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(java.util.Collection<? extends E> r4) {
                r3 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r4, r0)
                r3.u()
                r3.s()
                int r0 = r4.size()
                int r1 = r3.f37306b
                int r2 = r3.f37307c
                int r1 = r1 + r2
                r3.g(r1, r4, r0)
                if (r0 <= 0) goto L1b
                r3 = 1
                return r3
            L1b:
                r3 = 0
                return r3
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
                r2 = this;
                r2.u()
                r2.s()
                int r0 = r2.f37306b
                int r1 = r2.f37307c
                r2.A(r0, r1)
                return
        }

        @Override // p042bi.AbstractC3143g
        public final int d() {
                r0 = this;
                r0.s()
                int r0 = r0.f37307c
                return r0
        }

        @Override // p042bi.AbstractC3143g
        public final E e(int r4) {
                r3 = this;
                r3.u()
                r3.s()
                int r0 = r3.f37307c
                if (r4 < 0) goto L14
                if (r4 >= r0) goto L14
                int r0 = r3.f37306b
                int r0 = r0 + r4
                java.lang.Object r3 = r3.y(r0)
                return r3
            L14:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                java.lang.String r1 = "index: "
                java.lang.String r2 = ", size: "
                java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
                r3.<init>(r4)
                throw r3
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                r2.s()
                if (r3 == r2) goto L1a
                boolean r0 = r3 instanceof java.util.List
                if (r0 == 0) goto L18
                java.util.List r3 = (java.util.List) r3
                E[] r0 = r2.f37305a
                int r1 = r2.f37306b
                int r2 = r2.f37307c
                boolean r2 = Ji.e.c(r0, r1, r2, r3)
                if (r2 == 0) goto L18
                goto L1a
            L18:
                r2 = 0
                return r2
            L1a:
                r2 = 1
                return r2
        }

        public final void g(int r3, java.util.Collection<? extends E> r4, int r5) {
                r2 = this;
                int r0 = r2.modCount
                int r0 = r0 + 1
                r2.modCount = r0
                ci.b<E> r0 = r2.f37309e
                ci.b$a<E> r1 = r2.f37308d
                if (r1 == 0) goto L10
                r1.g(r3, r4, r5)
                goto L15
            L10:
                ci.b r1 = p064ci.b.f37301d
                r0.g(r3, r4, r5)
            L15:
                E[] r3 = r0.f37302a
                r2.f37305a = r3
                int r3 = r2.f37307c
                int r3 = r3 + r5
                r2.f37307c = r3
                return
        }

        @Override // java.util.AbstractList, java.util.List
        public final E get(int r4) {
                r3 = this;
                r3.s()
                int r0 = r3.f37307c
                if (r4 < 0) goto L11
                if (r4 >= r0) goto L11
                E[] r0 = r3.f37305a
                int r3 = r3.f37306b
                int r3 = r3 + r4
                r3 = r0[r3]
                return r3
            L11:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                java.lang.String r1 = "index: "
                java.lang.String r2 = ", size: "
                java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
                r3.<init>(r4)
                throw r3
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
                r6 = this;
                r6.s()
                E[] r0 = r6.f37305a
                int r1 = r6.f37307c
                r2 = 1
                r3 = 0
                r4 = r3
            La:
                if (r4 >= r1) goto L1f
                int r5 = r6.f37306b
                int r5 = r5 + r4
                r5 = r0[r5]
                int r2 = r2 * 31
                if (r5 == 0) goto L1a
                int r5 = r5.hashCode()
                goto L1b
            L1a:
                r5 = r3
            L1b:
                int r2 = r2 + r5
                int r4 = r4 + 1
                goto La
            L1f:
                return r2
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(java.lang.Object r4) {
                r3 = this;
                r3.s()
                r0 = 0
            L4:
                int r1 = r3.f37307c
                if (r0 >= r1) goto L19
                E[] r1 = r3.f37305a
                int r2 = r3.f37306b
                int r2 = r2 + r0
                r1 = r1[r2]
                boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
                if (r1 == 0) goto L16
                return r0
            L16:
                int r0 = r0 + 1
                goto L4
            L19:
                r3 = -1
                return r3
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
                r0 = this;
                r0.s()
                int r0 = r0.f37307c
                if (r0 != 0) goto L9
                r0 = 1
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final java.util.Iterator<E> iterator() {
                r1 = this;
                r0 = 0
                java.util.ListIterator r1 = r1.listIterator(r0)
                return r1
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(java.lang.Object r4) {
                r3 = this;
                r3.s()
                int r0 = r3.f37307c
                int r0 = r0 + (-1)
            L7:
                if (r0 < 0) goto L1a
                E[] r1 = r3.f37305a
                int r2 = r3.f37306b
                int r2 = r2 + r0
                r1 = r1[r2]
                boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
                if (r1 == 0) goto L17
                return r0
            L17:
                int r0 = r0 + (-1)
                goto L7
            L1a:
                r3 = -1
                return r3
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.util.ListIterator<E> listIterator() {
                r1 = this;
                r0 = 0
                java.util.ListIterator r1 = r1.listIterator(r0)
                return r1
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.util.ListIterator<E> listIterator(int r4) {
                r3 = this;
                r3.s()
                int r0 = r3.f37307c
                if (r4 < 0) goto Lf
                if (r4 > r0) goto Lf
                ci.b$a$a r0 = new ci.b$a$a
                r0.<init>(r3, r4)
                return r0
            Lf:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                java.lang.String r1 = "index: "
                java.lang.String r2 = ", size: "
                java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
                r3.<init>(r4)
                throw r3
        }

        public final void q(int r3, E r4) {
                r2 = this;
                int r0 = r2.modCount
                int r0 = r0 + 1
                r2.modCount = r0
                ci.b<E> r0 = r2.f37309e
                ci.b$a<E> r1 = r2.f37308d
                if (r1 == 0) goto L10
                r1.q(r3, r4)
                goto L15
            L10:
                ci.b r1 = p064ci.b.f37301d
                r0.q(r3, r4)
            L15:
                E[] r3 = r0.f37302a
                r2.f37305a = r3
                int r3 = r2.f37307c
                int r3 = r3 + 1
                r2.f37307c = r3
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                r0.u()
                r0.s()
                int r1 = r0.indexOf(r1)
                if (r1 < 0) goto Lf
                r0.e(r1)
            Lf:
                if (r1 < 0) goto L13
                r0 = 1
                return r0
            L13:
                r0 = 0
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(java.util.Collection<?> r4) {
                r3 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r4, r0)
                r3.u()
                r3.s()
                int r0 = r3.f37307c
                int r1 = r3.f37306b
                r2 = 0
                int r3 = r3.B(r1, r0, r4, r2)
                if (r3 <= 0) goto L18
                r3 = 1
                return r3
            L18:
                return r2
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(java.util.Collection<?> r4) {
                r3 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r4, r0)
                r3.u()
                r3.s()
                int r0 = r3.f37307c
                int r1 = r3.f37306b
                r2 = 1
                int r3 = r3.B(r1, r0, r4, r2)
                if (r3 <= 0) goto L17
                return r2
            L17:
                r3 = 0
                return r3
        }

        public final void s() {
                r1 = this;
                ci.b<E> r0 = r1.f37309e
                int r0 = p064ci.b.f(r0)
                int r1 = r1.modCount
                if (r0 != r1) goto Lb
                return
            Lb:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                r1.<init>()
                throw r1
        }

        @Override // java.util.AbstractList, java.util.List
        public final E set(int r3, E r4) {
                r2 = this;
                r2.u()
                r2.s()
                int r0 = r2.f37307c
                if (r3 < 0) goto L18
                if (r3 >= r0) goto L18
                E[] r0 = r2.f37305a
                int r2 = r2.f37306b
                int r1 = r2 + r3
                r1 = r0[r1]
                int r2 = r2 + r3
                r0[r2] = r4
                return r1
            L18:
                java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
                java.lang.String r4 = "index: "
                java.lang.String r1 = ", size: "
                java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
                r2.<init>(r3)
                throw r2
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.util.List<E> subList(int r8, int r9) {
                r7 = this;
                int r0 = r7.f37307c
                p042bi.AbstractC3139c.a.b(r8, r9, r0)
                ci.b$a r1 = new ci.b$a
                E[] r2 = r7.f37305a
                int r0 = r7.f37306b
                int r3 = r0 + r8
                int r4 = r9 - r8
                ci.b<E> r6 = r7.f37309e
                r5 = r7
                r1.<init>(r2, r3, r4, r5, r6)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final java.lang.Object[] toArray() {
                r2 = this;
                r2.s()
                E[] r0 = r2.f37305a
                int r1 = r2.f37307c
                int r2 = r2.f37306b
                int r1 = r1 + r2
                java.lang.Object[] r2 = p242la.C5335f0.n(r0, r2, r1)
                return r2
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final <T> T[] toArray(T[] r5) {
                r4 = this;
                java.lang.String r0 = "array"
                kotlin.jvm.internal.l.g(r5, r0)
                r4.s()
                int r0 = r5.length
                int r1 = r4.f37307c
                int r2 = r4.f37306b
                if (r0 >= r1) goto L20
                E[] r4 = r4.f37305a
                int r1 = r1 + r2
                java.lang.Class r5 = r5.getClass()
                java.lang.Object[] r4 = java.util.Arrays.copyOfRange(r4, r2, r1, r5)
                java.lang.String r5 = "copyOfRange(...)"
                kotlin.jvm.internal.l.f(r4, r5)
                return r4
            L20:
                E[] r0 = r4.f37305a
                r3 = 0
                int r1 = r1 + r2
                p242la.C5335f0.g(r3, r2, r1, r0, r5)
                int r4 = r4.f37307c
                int r0 = r5.length
                if (r4 >= r0) goto L2f
                r0 = 0
                r5[r4] = r0
            L2f:
                return r5
        }

        @Override // java.util.AbstractCollection
        public final java.lang.String toString() {
                r3 = this;
                r3.s()
                E[] r0 = r3.f37305a
                int r1 = r3.f37306b
                int r2 = r3.f37307c
                java.lang.String r3 = Ji.e.d(r0, r1, r2, r3)
                return r3
        }

        public final void u() {
                r0 = this;
                ci.b<E> r0 = r0.f37309e
                boolean r0 = r0.f37304c
                if (r0 != 0) goto L7
                return
            L7:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        public final E y(int r2) {
                r1 = this;
                int r0 = r1.modCount
                int r0 = r0 + 1
                r1.modCount = r0
                ci.b$a<E> r0 = r1.f37308d
                if (r0 == 0) goto Lf
                java.lang.Object r2 = r0.y(r2)
                goto L17
            Lf:
                ci.b r0 = p064ci.b.f37301d
                ci.b<E> r0 = r1.f37309e
                java.lang.Object r2 = r0.y(r2)
            L17:
                int r0 = r1.f37307c
                int r0 = r0 + (-1)
                r1.f37307c = r0
                return r2
        }
    }

    /* JADX INFO: renamed from: ci.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0454b<E> implements java.util.ListIterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p064ci.b<E> f37314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37317d;

        public C0454b(p064ci.b<E> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f37314a = r1
                r0.f37315b = r2
                r2 = -1
                r0.f37316c = r2
                int r1 = p064ci.b.f(r1)
                r0.f37317d = r1
                return
        }

        public final void a() {
                r1 = this;
                ci.b<E> r0 = r1.f37314a
                int r0 = p064ci.b.f(r0)
                int r1 = r1.f37317d
                if (r0 != r1) goto Lb
                return
            Lb:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                r1.<init>()
                throw r1
        }

        @Override // java.util.ListIterator
        public final void add(E r3) {
                r2 = this;
                r2.a()
                int r0 = r2.f37315b
                int r1 = r0 + 1
                r2.f37315b = r1
                ci.b<E> r1 = r2.f37314a
                r1.add(r0, r3)
                r3 = -1
                r2.f37316c = r3
                int r3 = p064ci.b.f(r1)
                r2.f37317d = r3
                return
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f37315b
                ci.b<E> r1 = r1.f37314a
                int r1 = r1.f37303b
                if (r0 >= r1) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                int r0 = r0.f37315b
                if (r0 <= 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
                r3 = this;
                r3.a()
                int r0 = r3.f37315b
                ci.b<E> r1 = r3.f37314a
                int r2 = r1.f37303b
                if (r0 >= r2) goto L16
                int r2 = r0 + 1
                r3.f37315b = r2
                r3.f37316c = r0
                E[] r3 = r1.f37302a
                r3 = r3[r0]
                return r3
            L16:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                int r0 = r0.f37315b
                return r0
        }

        @Override // java.util.ListIterator
        public final E previous() {
                r1 = this;
                r1.a()
                int r0 = r1.f37315b
                if (r0 <= 0) goto L14
                int r0 = r0 + (-1)
                r1.f37315b = r0
                r1.f37316c = r0
                ci.b<E> r1 = r1.f37314a
                E[] r1 = r1.f37302a
                r1 = r1[r0]
                return r1
            L14:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                int r0 = r0.f37315b
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r3 = this;
                r3.a()
                int r0 = r3.f37316c
                r1 = -1
                if (r0 == r1) goto L1a
                ci.b<E> r2 = r3.f37314a
                r2.e(r0)
                int r0 = r3.f37316c
                r3.f37315b = r0
                r3.f37316c = r1
                int r0 = p064ci.b.f(r2)
                r3.f37317d = r0
                return
            L1a:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "Call next() or previous() before removing element from the iterator."
                r3.<init>(r0)
                throw r3
        }

        @Override // java.util.ListIterator
        public final void set(E r3) {
                r2 = this;
                r2.a()
                int r0 = r2.f37316c
                r1 = -1
                if (r0 == r1) goto Le
                ci.b<E> r2 = r2.f37314a
                r2.set(r0, r3)
                return
            Le:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "Call next() or previous() before replacing element from the iterator."
                r2.<init>(r3)
                throw r2
        }
    }

    static {
            ci.b r0 = new ci.b
            r1 = 0
            r0.<init>(r1)
            r1 = 1
            r0.f37304c = r1
            p064ci.b.f37301d = r0
            return
    }

    public b(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 < 0) goto La
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.f37302a = r1
            return
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "capacity must be non-negative."
            r0.<init>(r1)
            throw r0
    }

    public static final /* synthetic */ int f(p064ci.b r0) {
            int r0 = r0.modCount
            return r0
    }

    private final java.lang.Object writeReplace() {
            r2 = this;
            boolean r0 = r2.f37304c
            if (r0 == 0) goto Lb
            ci.g r0 = new ci.g
            r1 = 0
            r0.<init>(r1, r2)
            return r0
        Lb:
            java.io.NotSerializableException r2 = new java.io.NotSerializableException
            java.lang.String r0 = "The list cannot be serialized while it is being built."
            r2.<init>(r0)
            throw r2
    }

    public final void A(int r4, int r5) {
            r3 = this;
            if (r5 <= 0) goto L8
            int r0 = r3.modCount
            int r0 = r0 + 1
            r3.modCount = r0
        L8:
            E[] r0 = r3.f37302a
            int r1 = r4 + r5
            int r2 = r3.f37303b
            p242la.C5335f0.g(r4, r1, r2, r0, r0)
            E[] r4 = r3.f37302a
            int r0 = r3.f37303b
            int r1 = r0 - r5
            Ji.e.g(r4, r1, r0)
            int r4 = r3.f37303b
            int r4 = r4 - r5
            r3.f37303b = r4
            return
    }

    public final int B(int r6, int r7, java.util.Collection<? extends E> r8, boolean r9) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            if (r0 >= r7) goto L20
            E[] r2 = r5.f37302a
            int r3 = r6 + r0
            r2 = r2[r3]
            boolean r2 = r8.contains(r2)
            if (r2 != r9) goto L1d
            E[] r2 = r5.f37302a
            int r4 = r1 + 1
            int r1 = r1 + r6
            int r0 = r0 + 1
            r3 = r2[r3]
            r2[r1] = r3
            r1 = r4
            goto L2
        L1d:
            int r0 = r0 + 1
            goto L2
        L20:
            int r8 = r7 - r1
            E[] r9 = r5.f37302a
            int r7 = r7 + r6
            int r0 = r5.f37303b
            int r6 = r6 + r1
            p242la.C5335f0.g(r6, r7, r0, r9, r9)
            E[] r6 = r5.f37302a
            int r7 = r5.f37303b
            int r9 = r7 - r8
            Ji.e.g(r6, r9, r7)
            if (r8 <= 0) goto L3c
            int r6 = r5.modCount
            int r6 = r6 + 1
            r5.modCount = r6
        L3c:
            int r6 = r5.f37303b
            int r6 = r6 - r8
            r5.f37303b = r6
            return r8
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r3, E r4) {
            r2 = this;
            r2.s()
            int r0 = r2.f37303b
            if (r3 < 0) goto L17
            if (r3 > r0) goto L17
            int r0 = r2.modCount
            r1 = 1
            int r0 = r0 + r1
            r2.modCount = r0
            r2.u(r3, r1)
            E[] r2 = r2.f37302a
            r2[r3] = r4
            return
        L17:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "index: "
            java.lang.String r1 = ", size: "
            java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
            r2.<init>(r3)
            throw r2
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r4) {
            r3 = this;
            r3.s()
            int r0 = r3.f37303b
            int r1 = r3.modCount
            r2 = 1
            int r1 = r1 + r2
            r3.modCount = r1
            r3.u(r0, r2)
            E[] r3 = r3.f37302a
            r3[r0] = r4
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r3, java.util.Collection<? extends E> r4) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.s()
            int r0 = r2.f37303b
            if (r3 < 0) goto L1b
            if (r3 > r0) goto L1b
            int r0 = r4.size()
            r2.g(r3, r4, r0)
            if (r0 <= 0) goto L19
            r2 = 1
            return r2
        L19:
            r2 = 0
            return r2
        L1b:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "index: "
            java.lang.String r1 = ", size: "
            java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
            r2.<init>(r3)
            throw r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.s()
            int r0 = r3.size()
            int r1 = r2.f37303b
            r2.g(r1, r3, r0)
            if (r0 <= 0) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r2 = this;
            r2.s()
            r0 = 0
            int r1 = r2.f37303b
            r2.A(r0, r1)
            return
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
            r0 = this;
            int r0 = r0.f37303b
            return r0
    }

    @Override // p042bi.AbstractC3143g
    public final E e(int r4) {
            r3 = this;
            r3.s()
            int r0 = r3.f37303b
            if (r4 < 0) goto Le
            if (r4 >= r0) goto Le
            java.lang.Object r3 = r3.y(r4)
            return r3
        Le:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
            r3.<init>(r4)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 == r2) goto L15
            boolean r0 = r3 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L14
            java.util.List r3 = (java.util.List) r3
            E[] r0 = r2.f37302a
            int r2 = r2.f37303b
            boolean r2 = Ji.e.c(r0, r1, r2, r3)
            if (r2 == 0) goto L14
            goto L15
        L14:
            return r1
        L15:
            r2 = 1
            return r2
    }

    public final void g(int r5, java.util.Collection<? extends E> r6, int r7) {
            r4 = this;
            int r0 = r4.modCount
            int r0 = r0 + 1
            r4.modCount = r0
            r4.u(r5, r7)
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
        Le:
            if (r0 >= r7) goto L1d
            E[] r1 = r4.f37302a
            int r2 = r5 + r0
            java.lang.Object r3 = r6.next()
            r1[r2] = r3
            int r0 = r0 + 1
            goto Le
        L1d:
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r4) {
            r3 = this;
            int r0 = r3.f37303b
            if (r4 < 0) goto Lb
            if (r4 >= r0) goto Lb
            E[] r3 = r3.f37302a
            r3 = r3[r4]
            return r3
        Lb:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
            r3.<init>(r4)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r5 = this;
            E[] r0 = r5.f37302a
            int r5 = r5.f37303b
            r1 = 1
            r2 = 0
            r3 = r2
        L7:
            if (r3 >= r5) goto L19
            r4 = r0[r3]
            int r1 = r1 * 31
            if (r4 == 0) goto L14
            int r4 = r4.hashCode()
            goto L15
        L14:
            r4 = r2
        L15:
            int r1 = r1 + r4
            int r3 = r3 + 1
            goto L7
        L19:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.f37303b
            if (r0 >= r1) goto L13
            E[] r1 = r2.f37302a
            r1 = r1[r0]
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L10
            return r0
        L10:
            int r0 = r0 + 1
            goto L1
        L13:
            r2 = -1
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.f37303b
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f37303b
            int r0 = r0 + (-1)
        L4:
            if (r0 < 0) goto L14
            E[] r1 = r2.f37302a
            r1 = r1[r0]
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L11
            return r0
        L11:
            int r0 = r0 + (-1)
            goto L4
        L14:
            r2 = -1
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<E> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<E> listIterator(int r4) {
            r3 = this;
            int r0 = r3.f37303b
            if (r4 < 0) goto Lc
            if (r4 > r0) goto Lc
            ci.b$b r0 = new ci.b$b
            r0.<init>(r3, r4)
            return r0
        Lc:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
            r3.<init>(r4)
            throw r3
    }

    public final void q(int r3, E r4) {
            r2 = this;
            int r0 = r2.modCount
            r1 = 1
            int r0 = r0 + r1
            r2.modCount = r0
            r2.u(r3, r1)
            E[] r2 = r2.f37302a
            r2[r3] = r4
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            r0.s()
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lc
            r0.e(r1)
        Lc:
            if (r1 < 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection<?> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.s()
            int r0 = r2.f37303b
            r1 = 0
            int r2 = r2.B(r1, r0, r3, r1)
            if (r2 <= 0) goto L13
            r2 = 1
            return r2
        L13:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection<?> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.s()
            int r0 = r3.f37303b
            r1 = 0
            r2 = 1
            int r3 = r3.B(r1, r0, r4, r2)
            if (r3 <= 0) goto L13
            return r2
        L13:
            return r1
    }

    public final void s() {
            r0 = this;
            boolean r0 = r0.f37304c
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int r3, E r4) {
            r2 = this;
            r2.s()
            int r0 = r2.f37303b
            if (r3 < 0) goto L10
            if (r3 >= r0) goto L10
            E[] r2 = r2.f37302a
            r0 = r2[r3]
            r2[r3] = r4
            return r0
        L10:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "index: "
            java.lang.String r1 = ", size: "
            java.lang.String r3 = J3.r.d(r3, r0, r4, r1)
            r2.<init>(r3)
            throw r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.List<E> subList(int r8, int r9) {
            r7 = this;
            int r0 = r7.f37303b
            p042bi.AbstractC3139c.a.b(r8, r9, r0)
            ci.b$a r1 = new ci.b$a
            E[] r2 = r7.f37302a
            int r4 = r9 - r8
            r5 = 0
            r6 = r7
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray() {
            r2 = this;
            E[] r0 = r2.f37302a
            r1 = 0
            int r2 = r2.f37303b
            java.lang.Object[] r2 = p242la.C5335f0.n(r0, r1, r2)
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] r4) {
            r3 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            int r1 = r3.f37303b
            r2 = 0
            if (r0 >= r1) goto L1b
            E[] r3 = r3.f37302a
            java.lang.Class r4 = r4.getClass()
            java.lang.Object[] r3 = java.util.Arrays.copyOfRange(r3, r2, r1, r4)
            java.lang.String r4 = "copyOfRange(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        L1b:
            E[] r0 = r3.f37302a
            p242la.C5335f0.g(r2, r2, r1, r0, r4)
            int r3 = r3.f37303b
            int r0 = r4.length
            if (r3 >= r0) goto L28
            r0 = 0
            r4[r3] = r0
        L28:
            return r4
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r3 = this;
            E[] r0 = r3.f37302a
            r1 = 0
            int r2 = r3.f37303b
            java.lang.String r3 = Ji.e.d(r0, r1, r2, r3)
            return r3
    }

    public final void u(int r6, int r7) {
            r5 = this;
            int r0 = r5.f37303b
            int r0 = r0 + r7
            if (r0 < 0) goto L3b
            E[] r1 = r5.f37302a
            int r2 = r1.length
            if (r0 <= r2) goto L2c
            int r2 = r1.length
            int r3 = r2 >> 1
            int r2 = r2 + r3
            int r3 = r2 - r0
            if (r3 >= 0) goto L13
            r2 = r0
        L13:
            r3 = 2147483639(0x7ffffff7, float:NaN)
            int r4 = r2 - r3
            if (r4 <= 0) goto L21
            if (r0 <= r3) goto L20
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L21
        L20:
            r2 = r3
        L21:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.f37302a = r0
        L2c:
            E[] r0 = r5.f37302a
            int r1 = r5.f37303b
            int r2 = r6 + r7
            p242la.C5335f0.g(r2, r6, r1, r0, r0)
            int r6 = r5.f37303b
            int r6 = r6 + r7
            r5.f37303b = r6
            return
        L3b:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
    }

    public final E y(int r5) {
            r4 = this;
            int r0 = r4.modCount
            int r0 = r0 + 1
            r4.modCount = r0
            E[] r0 = r4.f37302a
            r1 = r0[r5]
            int r2 = r5 + 1
            int r3 = r4.f37303b
            p242la.C5335f0.g(r5, r2, r3, r0, r0)
            E[] r5 = r4.f37302a
            int r0 = r4.f37303b
            int r0 = r0 + (-1)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r5, r2)
            r2 = 0
            r5[r0] = r2
            int r5 = r4.f37303b
            int r5 = r5 + (-1)
            r4.f37303b = r5
            return r1
    }
}
