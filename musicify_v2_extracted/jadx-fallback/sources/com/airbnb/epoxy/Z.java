package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Z extends java.util.ArrayList<com.airbnb.epoxy.AbstractC3245w<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.airbnb.epoxy.C3234k.a f37447b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Iterator<com.airbnb.epoxy.AbstractC3245w<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.Z f37451d;

        public a(com.airbnb.epoxy.Z r2) {
                r1 = this;
                r1.<init>()
                r1.f37451d = r2
                r0 = -1
                r1.f37449b = r0
                int r2 = com.airbnb.epoxy.Z.e(r2)
                r1.f37450c = r2
                return
        }

        public final void a() {
                r1 = this;
                com.airbnb.epoxy.Z r0 = r1.f37451d
                int r0 = com.airbnb.epoxy.Z.H(r0)
                int r1 = r1.f37450c
                if (r0 != r1) goto Lb
                return
            Lb:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                r1.<init>()
                throw r1
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f37448a
                com.airbnb.epoxy.Z r1 = r1.f37451d
                int r1 = r1.size()
                if (r0 == r1) goto Lc
                r1 = 1
                return r1
            Lc:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final com.airbnb.epoxy.AbstractC3245w<?> next() {
                r2 = this;
                r2.a()
                int r0 = r2.f37448a
                int r1 = r0 + 1
                r2.f37448a = r1
                r2.f37449b = r0
                com.airbnb.epoxy.Z r2 = r2.f37451d
                java.lang.Object r2 = r2.get(r0)
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                return r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r2 = this;
                com.airbnb.epoxy.Z r0 = r2.f37451d
                int r1 = r2.f37449b
                if (r1 < 0) goto L22
                r2.a()
                int r1 = r2.f37449b     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                r0.T(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                int r1 = r2.f37449b     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                r2.f37448a = r1     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                r1 = -1
                r2.f37449b = r1     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                int r0 = com.airbnb.epoxy.Z.E(r0)     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                r2.f37450c = r0     // Catch: java.lang.IndexOutOfBoundsException -> L1c
                return
            L1c:
                java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
                r2.<init>()
                throw r2
            L22:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                r2.<init>()
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends com.airbnb.epoxy.Z.a implements java.util.ListIterator<com.airbnb.epoxy.AbstractC3245w<?>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.Z f37452e;

        public b(com.airbnb.epoxy.Z r1, int r2) {
                r0 = this;
                r0.f37452e = r1
                r0.<init>(r1)
                r0.f37448a = r2
                return
        }

        @Override // java.util.ListIterator
        public final void add(com.airbnb.epoxy.AbstractC3245w<?> r3) {
                r2 = this;
                com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3
                com.airbnb.epoxy.Z r0 = r2.f37452e
                r2.a()
                int r1 = r2.f37448a     // Catch: java.lang.IndexOutOfBoundsException -> L1a
                r0.P(r1, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L1a
                int r1 = r1 + 1
                r2.f37448a = r1     // Catch: java.lang.IndexOutOfBoundsException -> L1a
                r3 = -1
                r2.f37449b = r3     // Catch: java.lang.IndexOutOfBoundsException -> L1a
                int r3 = com.airbnb.epoxy.Z.I(r0)     // Catch: java.lang.IndexOutOfBoundsException -> L1a
                r2.f37450c = r3     // Catch: java.lang.IndexOutOfBoundsException -> L1a
                return
            L1a:
                java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
                r2.<init>()
                throw r2
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                int r0 = r0.f37448a
                if (r0 == 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                int r0 = r0.f37448a
                return r0
        }

        @Override // java.util.ListIterator
        public final com.airbnb.epoxy.AbstractC3245w<?> previous() {
                r1 = this;
                r1.a()
                int r0 = r1.f37448a
                int r0 = r0 + (-1)
                if (r0 < 0) goto L16
                r1.f37448a = r0
                r1.f37449b = r0
                com.airbnb.epoxy.Z r1 = r1.f37452e
                java.lang.Object r1 = r1.get(r0)
                com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
                return r1
            L16:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                int r0 = r0.f37448a
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator
        public final void set(com.airbnb.epoxy.AbstractC3245w<?> r2) {
                r1 = this;
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                int r0 = r1.f37449b
                if (r0 < 0) goto L17
                r1.a()
                com.airbnb.epoxy.Z r0 = r1.f37452e     // Catch: java.lang.IndexOutOfBoundsException -> L11
                int r1 = r1.f37449b     // Catch: java.lang.IndexOutOfBoundsException -> L11
                r0.U(r1, r2)     // Catch: java.lang.IndexOutOfBoundsException -> L11
                return
            L11:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                r1.<init>()
                throw r1
            L17:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                r1.<init>()
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends java.util.AbstractList<com.airbnb.epoxy.AbstractC3245w<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.airbnb.epoxy.Z f37453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37455c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements java.util.ListIterator<com.airbnb.epoxy.AbstractC3245w<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.airbnb.epoxy.Z.c f37456a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final com.airbnb.epoxy.Z.b f37457b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f37458c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f37459d;

            public a(com.airbnb.epoxy.Z.b r1, com.airbnb.epoxy.Z.c r2, int r3, int r4) {
                    r0 = this;
                    r0.<init>()
                    r0.f37457b = r1
                    r0.f37456a = r2
                    r0.f37458c = r3
                    int r3 = r3 + r4
                    r0.f37459d = r3
                    return
            }

            @Override // java.util.ListIterator
            public final void add(com.airbnb.epoxy.AbstractC3245w<?> r2) {
                    r1 = this;
                    com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                    com.airbnb.epoxy.Z$b r0 = r1.f37457b
                    r0.add(r2)
                    com.airbnb.epoxy.Z$c r2 = r1.f37456a
                    r0 = 1
                    r2.d(r0)
                    int r2 = r1.f37459d
                    int r2 = r2 + r0
                    r1.f37459d = r2
                    return
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                    r1 = this;
                    com.airbnb.epoxy.Z$b r0 = r1.f37457b
                    int r0 = r0.f37448a
                    int r1 = r1.f37459d
                    if (r0 >= r1) goto La
                    r1 = 1
                    return r1
                La:
                    r1 = 0
                    return r1
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                    r2 = this;
                    com.airbnb.epoxy.Z$b r0 = r2.f37457b
                    int r0 = r0.f37448a
                    r1 = 1
                    int r0 = r0 - r1
                    int r2 = r2.f37458c
                    if (r0 < r2) goto Lb
                    return r1
                Lb:
                    r2 = 0
                    return r2
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final java.lang.Object next() {
                    r2 = this;
                    com.airbnb.epoxy.Z$b r0 = r2.f37457b
                    int r1 = r0.f37448a
                    int r2 = r2.f37459d
                    if (r1 >= r2) goto Lf
                    java.lang.Object r2 = r0.next()
                    com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                    return r2
                Lf:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    r2.<init>()
                    throw r2
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                    r1 = this;
                    com.airbnb.epoxy.Z$b r0 = r1.f37457b
                    int r0 = r0.f37448a
                    int r1 = r1.f37458c
                    int r0 = r0 - r1
                    return r0
            }

            @Override // java.util.ListIterator
            public final com.airbnb.epoxy.AbstractC3245w<?> previous() {
                    r2 = this;
                    com.airbnb.epoxy.Z$b r0 = r2.f37457b
                    int r1 = r0.f37448a
                    int r1 = r1 + (-1)
                    int r2 = r2.f37458c
                    if (r1 < r2) goto L11
                    java.lang.Object r2 = r0.previous()
                    com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                    return r2
                L11:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    r2.<init>()
                    throw r2
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                    r1 = this;
                    com.airbnb.epoxy.Z$b r0 = r1.f37457b
                    int r0 = r0.f37448a
                    int r0 = r0 + (-1)
                    int r1 = r1.f37458c
                    if (r0 < r1) goto Lc
                    int r0 = r0 - r1
                    return r0
                Lc:
                    r1 = -1
                    return r1
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                    r2 = this;
                    com.airbnb.epoxy.Z$b r0 = r2.f37457b
                    r0.remove()
                    com.airbnb.epoxy.Z$c r0 = r2.f37456a
                    r1 = 0
                    r0.d(r1)
                    int r0 = r2.f37459d
                    int r0 = r0 + (-1)
                    r2.f37459d = r0
                    return
            }

            @Override // java.util.ListIterator
            public final void set(com.airbnb.epoxy.AbstractC3245w<?> r1) {
                    r0 = this;
                    com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
                    com.airbnb.epoxy.Z$b r0 = r0.f37457b
                    r0.set(r1)
                    return
            }
        }

        public c(com.airbnb.epoxy.Z r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f37453a = r1
                int r1 = com.airbnb.epoxy.Z.J(r1)
                r0.modCount = r1
                r0.f37454b = r2
                int r3 = r3 - r2
                r0.f37455c = r3
                return
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int r4, java.lang.Object r5) {
                r3 = this;
                com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.K(r1)
                if (r0 != r2) goto L2b
                if (r4 < 0) goto L25
                int r0 = r3.f37455c
                if (r4 > r0) goto L25
                int r0 = r3.f37454b
                int r4 = r4 + r0
                r1.P(r4, r5)
                int r4 = r3.f37455c
                int r4 = r4 + 1
                r3.f37455c = r4
                int r4 = com.airbnb.epoxy.Z.M(r1)
                r3.modCount = r4
                return
            L25:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                r3.<init>()
                throw r3
            L2b:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int r4, java.util.Collection<? extends com.airbnb.epoxy.AbstractC3245w<?>> r5) {
                r3 = this;
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.N(r1)
                if (r0 != r2) goto L2f
                if (r4 < 0) goto L29
                int r0 = r3.f37455c
                if (r4 > r0) goto L29
                int r0 = r3.f37454b
                int r4 = r4 + r0
                boolean r4 = r1.addAll(r4, r5)
                if (r4 == 0) goto L28
                int r0 = r3.f37455c
                int r5 = r5.size()
                int r5 = r5 + r0
                r3.f37455c = r5
                int r5 = com.airbnb.epoxy.Z.O(r1)
                r3.modCount = r5
            L28:
                return r4
            L29:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                r3.<init>()
                throw r3
            L2f:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(java.util.Collection<? extends com.airbnb.epoxy.AbstractC3245w<?>> r4) {
                r3 = this;
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.f(r1)
                if (r0 != r2) goto L25
                int r0 = r3.f37454b
                int r2 = r3.f37455c
                int r0 = r0 + r2
                boolean r0 = r1.addAll(r0, r4)
                if (r0 == 0) goto L24
                int r2 = r3.f37455c
                int r4 = r4.size()
                int r4 = r4 + r2
                r3.f37455c = r4
                int r4 = com.airbnb.epoxy.Z.g(r1)
                r3.modCount = r4
            L24:
                return r0
            L25:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        public final void d(boolean r1) {
                r0 = this;
                if (r1 == 0) goto L9
                int r1 = r0.f37455c
                int r1 = r1 + 1
                r0.f37455c = r1
                goto Lf
            L9:
                int r1 = r0.f37455c
                int r1 = r1 + (-1)
                r0.f37455c = r1
            Lf:
                com.airbnb.epoxy.Z r1 = r0.f37453a
                int r1 = com.airbnb.epoxy.Z.F(r1)
                r0.modCount = r1
                return
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.lang.Object get(int r4) {
                r3 = this;
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.n(r1)
                if (r0 != r2) goto L20
                if (r4 < 0) goto L1a
                int r0 = r3.f37455c
                if (r4 >= r0) goto L1a
                int r3 = r3.f37454b
                int r4 = r4 + r3
                java.lang.Object r3 = r1.get(r4)
                com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3
                return r3
            L1a:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                r3.<init>()
                throw r3
            L20:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final java.util.Iterator<com.airbnb.epoxy.AbstractC3245w<?>> iterator() {
                r1 = this;
                r0 = 0
                java.util.ListIterator r1 = r1.listIterator(r0)
                return r1
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.util.ListIterator<com.airbnb.epoxy.AbstractC3245w<?>> listIterator(int r5) {
                r4 = this;
                int r0 = r4.modCount
                com.airbnb.epoxy.Z r1 = r4.f37453a
                int r2 = com.airbnb.epoxy.Z.q(r1)
                if (r0 != r2) goto L26
                if (r5 < 0) goto L20
                int r0 = r4.f37455c
                if (r5 > r0) goto L20
                com.airbnb.epoxy.Z$c$a r0 = new com.airbnb.epoxy.Z$c$a
                int r2 = r4.f37454b
                int r5 = r5 + r2
                com.airbnb.epoxy.Z$b r3 = new com.airbnb.epoxy.Z$b
                r3.<init>(r1, r5)
                int r5 = r4.f37455c
                r0.<init>(r3, r4, r2, r5)
                return r0
            L20:
                java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
                r4.<init>()
                throw r4
            L26:
                java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
                r4.<init>()
                throw r4
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.lang.Object remove(int r4) {
                r3 = this;
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.r(r1)
                if (r0 != r2) goto L2a
                if (r4 < 0) goto L24
                int r0 = r3.f37455c
                if (r4 >= r0) goto L24
                int r0 = r3.f37454b
                int r4 = r4 + r0
                com.airbnb.epoxy.w r4 = r1.T(r4)
                int r0 = r3.f37455c
                int r0 = r0 + (-1)
                r3.f37455c = r0
                int r0 = com.airbnb.epoxy.Z.s(r1)
                r3.modCount = r0
                return r4
            L24:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                r3.<init>()
                throw r3
            L2a:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.AbstractList
        public final void removeRange(int r4, int r5) {
                r3 = this;
                if (r4 == r5) goto L27
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.y(r1)
                if (r0 != r2) goto L21
                int r0 = r3.f37454b
                int r2 = r4 + r0
                int r0 = r0 + r5
                r1.removeRange(r2, r0)
                int r0 = r3.f37455c
                int r5 = r5 - r4
                int r0 = r0 - r5
                r3.f37455c = r0
                int r4 = com.airbnb.epoxy.Z.A(r1)
                r3.modCount = r4
                return
            L21:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
            L27:
                return
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.lang.Object set(int r4, java.lang.Object r5) {
                r3 = this;
                com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
                int r0 = r3.modCount
                com.airbnb.epoxy.Z r1 = r3.f37453a
                int r2 = com.airbnb.epoxy.Z.B(r1)
                if (r0 != r2) goto L20
                if (r4 < 0) goto L1a
                int r0 = r3.f37455c
                if (r4 >= r0) goto L1a
                int r3 = r3.f37454b
                int r4 = r4 + r3
                com.airbnb.epoxy.w r3 = r1.U(r4, r5)
                return r3
            L1a:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                r3.<init>()
                throw r3
            L20:
                java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
                r3.<init>()
                throw r3
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r2 = this;
                int r0 = r2.modCount
                com.airbnb.epoxy.Z r1 = r2.f37453a
                int r1 = com.airbnb.epoxy.Z.D(r1)
                if (r0 != r1) goto Ld
                int r2 = r2.f37455c
                return r2
            Ld:
                java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
                r2.<init>()
                throw r2
        }
    }

    public static /* synthetic */ int A(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int B(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int D(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int E(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int F(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int H(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int I(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int J(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int K(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int M(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int N(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int O(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int e(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int f(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int g(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int n(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int q(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int r(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int s(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public static /* synthetic */ int y(com.airbnb.epoxy.Z r0) {
            int r0 = r0.modCount
            return r0
    }

    public final void P(int r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r0 = this;
            r0.R()
            super.add(r1, r2)
            return
    }

    public final boolean Q(com.airbnb.epoxy.AbstractC3245w<?> r1) {
            r0 = this;
            r0.size()
            r0.R()
            boolean r0 = super.add(r1)
            return r0
    }

    public final void R() {
            r1 = this;
            boolean r0 = r1.f37446a
            if (r0 != 0) goto L11
            com.airbnb.epoxy.k$a r1 = r1.f37447b
            if (r1 != 0) goto L9
            goto L11
        L9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Models cannot be changed once they are added to the controller"
            r1.<init>(r0)
            throw r1
        L11:
            return
    }

    public final void S() {
            r1 = this;
            boolean r0 = r1.f37446a
            if (r0 != 0) goto L11
            com.airbnb.epoxy.k$a r1 = r1.f37447b
            if (r1 != 0) goto L9
            goto L11
        L9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Models cannot be changed once they are added to the controller"
            r1.<init>(r0)
            throw r1
        L11:
            return
    }

    public final com.airbnb.epoxy.AbstractC3245w<?> T(int r1) {
            r0 = this;
            r0.S()
            java.lang.Object r0 = super.remove(r1)
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            return r0
    }

    public final com.airbnb.epoxy.AbstractC3245w<?> U(int r5, com.airbnb.epoxy.AbstractC3245w<?> r6) {
            r4 = this;
            java.lang.Object r5 = super.set(r5, r6)
            com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
            long r0 = r5.f37592a
            long r2 = r6.f37592a
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L14
            r4.S()
            r4.R()
        L14:
            return r5
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
            r0.P(r1, r2)
            return
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            boolean r0 = r0.Q(r1)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final boolean addAll(int r1, java.util.Collection<? extends com.airbnb.epoxy.AbstractC3245w<?>> r2) {
            r0 = this;
            r2.size()
            r0.R()
            boolean r0 = super.addAll(r1, r2)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends com.airbnb.epoxy.AbstractC3245w<?>> r1) {
            r0 = this;
            r0.size()
            r1.size()
            r0.R()
            boolean r0 = super.addAll(r1)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lf
            r1.size()
            r1.S()
            super.clear()
        Lf:
            return
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<com.airbnb.epoxy.AbstractC3245w<?>> iterator() {
            r1 = this;
            com.airbnb.epoxy.Z$a r0 = new com.airbnb.epoxy.Z$a
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final java.util.ListIterator<com.airbnb.epoxy.AbstractC3245w<?>> listIterator() {
            r2 = this;
            com.airbnb.epoxy.Z$b r0 = new com.airbnb.epoxy.Z$b
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final java.util.ListIterator<com.airbnb.epoxy.AbstractC3245w<?>> listIterator(int r2) {
            r1 = this;
            com.airbnb.epoxy.Z$b r0 = new com.airbnb.epoxy.Z$b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int r1) {
            r0 = this;
            com.airbnb.epoxy.w r0 = r0.T(r1)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 != r0) goto L9
            r1 = 0
            return r1
        L9:
            r1.S()
            super.remove(r2)
            r1 = 1
            return r1
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection<?> r3) {
            r2 = this;
            com.airbnb.epoxy.Z$a r0 = new com.airbnb.epoxy.Z$a
            r0.<init>(r2)
            r2 = 0
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L6
            r0.remove()
            r2 = 1
            goto L6
        L1b:
            return r2
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public final void removeRange(int r1, int r2) {
            r0 = this;
            if (r1 != r2) goto L3
            return
        L3:
            r0.S()
            super.removeRange(r1, r2)
            return
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection<?> r3) {
            r2 = this;
            com.airbnb.epoxy.Z$a r0 = new com.airbnb.epoxy.Z$a
            r0.<init>(r2)
            r2 = 0
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            boolean r1 = r3.contains(r1)
            if (r1 != 0) goto L6
            r0.remove()
            r2 = 1
            goto L6
        L1b:
            return r2
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
            com.airbnb.epoxy.w r0 = r0.U(r1, r2)
            return r0
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final java.util.List<com.airbnb.epoxy.AbstractC3245w<?>> subList(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto L16
            int r0 = r1.size()
            if (r3 > r0) goto L16
            if (r2 > r3) goto L10
            com.airbnb.epoxy.Z$c r0 = new com.airbnb.epoxy.Z$c
            r0.<init>(r1, r2, r3)
            return r0
        L10:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L16:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            r1.<init>()
            throw r1
    }
}
