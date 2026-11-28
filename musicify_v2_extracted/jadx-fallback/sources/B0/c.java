package B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B0.c.a f756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f757c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final B0.c<T> f758a;

        public a(B0.c<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f758a = r1
                return
        }

        @Override // java.util.List
        public final void add(int r1, T r2) {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                r0.d(r1, r2)
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T r1) {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                r0.e(r1)
                r0 = 1
                return r0
        }

        @Override // java.util.List
        public final boolean addAll(int r1, java.util.Collection<? extends T> r2) {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                boolean r0 = r0.h(r1, r2)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends T> r2) {
                r1 = this;
                B0.c<T> r1 = r1.f758a
                int r0 = r1.f757c
                boolean r1 = r1.h(r0, r2)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                r0.o()
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                boolean r0 = r0.q(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r2) {
                r1 = this;
                B0.c<T> r1 = r1.f758a
                r1.getClass()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            Lb:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1d
                java.lang.Object r0 = r2.next()
                boolean r0 = r1.q(r0)
                if (r0 != 0) goto Lb
                r1 = 0
                return r1
            L1d:
                r1 = 1
                return r1
        }

        @Override // java.util.List
        public final T get(int r1) {
                r0 = this;
                B0.d.a(r1, r0)
                B0.c<T> r0 = r0.f758a
                T[] r0 = r0.f755a
                r0 = r0[r1]
                return r0
        }

        @Override // java.util.List
        public final int indexOf(java.lang.Object r1) {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                int r0 = r0.r(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                int r0 = r0.f757c
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<T> iterator() {
                r2 = this;
                B0.c$c r0 = new B0.c$c
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final int lastIndexOf(java.lang.Object r3) {
                r2 = this;
                B0.c<T> r2 = r2.f758a
                int r0 = r2.f757c
                int r0 = r0 + (-1)
                T[] r2 = r2.f755a
            L8:
                if (r0 < 0) goto L16
                r1 = r2[r0]
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 == 0) goto L13
                return r0
            L13:
                int r0 = r0 + (-1)
                goto L8
            L16:
                r2 = -1
                return r2
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator() {
                r2 = this;
                B0.c$c r0 = new B0.c$c
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator(int r2) {
                r1 = this;
                B0.c$c r0 = new B0.c$c
                r0.<init>(r1, r2)
                return r0
        }

        @Override // java.util.List
        public final T remove(int r1) {
                r0 = this;
                B0.d.a(r1, r0)
                B0.c<T> r0 = r0.f758a
                java.lang.Object r0 = r0.t(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                boolean r0 = r0.s(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r3) {
                r2 = this;
                B0.c<T> r2 = r2.f758a
                r2.getClass()
                boolean r0 = r3.isEmpty()
                if (r0 == 0) goto Lc
                goto L28
            Lc:
                int r0 = r2.f757c
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L14:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L22
                java.lang.Object r1 = r3.next()
                r2.s(r1)
                goto L14
            L22:
                int r2 = r2.f757c
                if (r0 == r2) goto L28
                r2 = 1
                return r2
            L28:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r4) {
                r3 = this;
                B0.c<T> r3 = r3.f758a
                int r0 = r3.f757c
                int r1 = r0 + (-1)
            L6:
                r2 = -1
                if (r2 >= r1) goto L19
                T[] r2 = r3.f755a
                r2 = r2[r1]
                boolean r2 = r4.contains(r2)
                if (r2 != 0) goto L16
                r3.t(r1)
            L16:
                int r1 = r1 + (-1)
                goto L6
            L19:
                int r3 = r3.f757c
                if (r0 == r3) goto L1f
                r3 = 1
                return r3
            L1f:
                r3 = 0
                return r3
        }

        @Override // java.util.List
        public final T set(int r2, T r3) {
                r1 = this;
                B0.d.a(r2, r1)
                B0.c<T> r1 = r1.f758a
                T[] r1 = r1.f755a
                r0 = r1[r2]
                r1[r2] = r3
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
                r0 = this;
                B0.c<T> r0 = r0.f758a
                int r0 = r0.f757c
                return r0
        }

        @Override // java.util.List
        public final java.util.List<T> subList(int r2, int r3) {
                r1 = this;
                B0.d.b(r2, r3, r1)
                B0.c$b r0 = new B0.c$b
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements java.util.List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f761c;

        public b(java.util.List<T> r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f759a = r1
                r0.f760b = r2
                r0.f761c = r3
                return
        }

        @Override // java.util.List
        public final void add(int r2, T r3) {
                r1 = this;
                int r0 = r1.f760b
                int r2 = r2 + r0
                java.lang.Object r0 = r1.f759a
                r0.add(r2, r3)
                int r2 = r1.f761c
                int r2 = r2 + 1
                r1.f761c = r2
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T r3) {
                r2 = this;
                int r0 = r2.f761c
                int r1 = r0 + 1
                r2.f761c = r1
                java.lang.Object r2 = r2.f759a
                r2.add(r0, r3)
                r2 = 1
                return r2
        }

        @Override // java.util.List
        public final boolean addAll(int r2, java.util.Collection<? extends T> r3) {
                r1 = this;
                int r0 = r1.f760b
                int r2 = r2 + r0
                java.lang.Object r0 = r1.f759a
                r0.addAll(r2, r3)
                int r2 = r3.size()
                int r3 = r1.f761c
                int r3 = r3 + r2
                r1.f761c = r3
                if (r2 <= 0) goto L15
                r1 = 1
                return r1
            L15:
                r1 = 0
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends T> r3) {
                r2 = this;
                java.lang.Object r0 = r2.f759a
                int r1 = r2.f761c
                r0.addAll(r1, r3)
                int r3 = r3.size()
                int r0 = r2.f761c
                int r0 = r0 + r3
                r2.f761c = r0
                if (r3 <= 0) goto L14
                r2 = 1
                return r2
            L14:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
                r3 = this;
                int r0 = r3.f761c
                int r0 = r0 + (-1)
                int r1 = r3.f760b
                if (r1 > r0) goto L12
            L8:
                java.lang.Object r2 = r3.f759a
                r2.remove(r0)
                if (r0 == r1) goto L12
                int r0 = r0 + (-1)
                goto L8
            L12:
                r3.f761c = r1
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.f761c
                int r1 = r3.f760b
            L4:
                if (r1 >= r0) goto L17
                java.lang.Object r2 = r3.f759a
                java.lang.Object r2 = r2.get(r1)
                boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
                if (r2 == 0) goto L14
                r3 = 1
                return r3
            L14:
                int r1 = r1 + 1
                goto L4
            L17:
                r3 = 0
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r2) {
                r1 = this;
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L6:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r2.next()
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L18:
                r1 = 1
                return r1
        }

        @Override // java.util.List
        public final T get(int r2) {
                r1 = this;
                B0.d.a(r2, r1)
                int r0 = r1.f760b
                int r2 = r2 + r0
                java.lang.Object r1 = r1.f759a
                java.lang.Object r1 = r1.get(r2)
                return r1
        }

        @Override // java.util.List
        public final int indexOf(java.lang.Object r5) {
                r4 = this;
                int r0 = r4.f761c
                int r1 = r4.f760b
                r2 = r1
            L5:
                if (r2 >= r0) goto L18
                java.lang.Object r3 = r4.f759a
                java.lang.Object r3 = r3.get(r2)
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 == 0) goto L15
                int r2 = r2 - r1
                return r2
            L15:
                int r2 = r2 + 1
                goto L5
            L18:
                r4 = -1
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
                r1 = this;
                int r0 = r1.f761c
                int r1 = r1.f760b
                if (r0 != r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<T> iterator() {
                r2 = this;
                B0.c$c r0 = new B0.c$c
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final int lastIndexOf(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.f761c
                int r0 = r0 + (-1)
                int r1 = r3.f760b
                if (r1 > r0) goto L1b
            L8:
                java.lang.Object r2 = r3.f759a
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
                if (r2 == 0) goto L16
                int r0 = r0 - r1
                return r0
            L16:
                if (r0 == r1) goto L1b
                int r0 = r0 + (-1)
                goto L8
            L1b:
                r3 = -1
                return r3
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator() {
                r2 = this;
                B0.c$c r0 = new B0.c$c
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator(int r2) {
                r1 = this;
                B0.c$c r0 = new B0.c$c
                r0.<init>(r1, r2)
                return r0
        }

        @Override // java.util.List
        public final T remove(int r2) {
                r1 = this;
                B0.d.a(r2, r1)
                int r0 = r1.f760b
                int r2 = r2 + r0
                java.lang.Object r0 = r1.f759a
                java.lang.Object r2 = r0.remove(r2)
                int r0 = r1.f761c
                int r0 = r0 + (-1)
                r1.f761c = r0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(java.lang.Object r5) {
                r4 = this;
                int r0 = r4.f761c
                int r1 = r4.f760b
            L4:
                if (r1 >= r0) goto L20
                java.lang.Object r2 = r4.f759a
                java.lang.Object r3 = r2.get(r1)
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 == 0) goto L1d
                r2.remove(r1)
                int r5 = r4.f761c
                int r5 = r5 + (-1)
                r4.f761c = r5
                r4 = 1
                return r4
            L1d:
                int r1 = r1 + 1
                goto L4
            L20:
                r4 = 0
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r3) {
                r2 = this;
                int r0 = r2.f761c
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L8:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L16
                java.lang.Object r1 = r3.next()
                r2.remove(r1)
                goto L8
            L16:
                int r2 = r2.f761c
                if (r0 == r2) goto L1c
                r2 = 1
                return r2
            L1c:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r6) {
                r5 = this;
                int r0 = r5.f761c
                int r1 = r0 + (-1)
                int r2 = r5.f760b
                if (r2 > r1) goto L22
            L8:
                java.lang.Object r3 = r5.f759a
                java.lang.Object r4 = r3.get(r1)
                boolean r4 = r6.contains(r4)
                if (r4 != 0) goto L1d
                r3.remove(r1)
                int r3 = r5.f761c
                int r3 = r3 + (-1)
                r5.f761c = r3
            L1d:
                if (r1 == r2) goto L22
                int r1 = r1 + (-1)
                goto L8
            L22:
                int r5 = r5.f761c
                if (r0 == r5) goto L28
                r5 = 1
                return r5
            L28:
                r5 = 0
                return r5
        }

        @Override // java.util.List
        public final T set(int r2, T r3) {
                r1 = this;
                B0.d.a(r2, r1)
                int r0 = r1.f760b
                int r2 = r2 + r0
                java.lang.Object r1 = r1.f759a
                java.lang.Object r1 = r1.set(r2, r3)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
                r1 = this;
                int r0 = r1.f761c
                int r1 = r1.f760b
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.List
        public final java.util.List<T> subList(int r2, int r3) {
                r1 = this;
                B0.d.b(r2, r3, r1)
                B0.c$b r0 = new B0.c$b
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

    /* JADX INFO: renamed from: B0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0009c<T> implements java.util.ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f763b;

        public C0009c(java.util.List<T> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f762a = r1
                r0.f763b = r2
                return
        }

        @Override // java.util.ListIterator
        public final void add(T r3) {
                r2 = this;
                java.lang.Object r0 = r2.f762a
                int r1 = r2.f763b
                r0.add(r1, r3)
                int r3 = r2.f763b
                int r3 = r3 + 1
                r2.f763b = r3
                return
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f763b
                java.lang.Object r1 = r1.f762a
                int r1 = r1.size()
                if (r0 >= r1) goto Lc
                r1 = 1
                return r1
            Lc:
                r1 = 0
                return r1
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                int r0 = r0.f763b
                if (r0 <= 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
                r2 = this;
                int r0 = r2.f763b
                int r1 = r0 + 1
                r2.f763b = r1
                java.lang.Object r2 = r2.f762a
                java.lang.Object r2 = r2.get(r0)
                return r2
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                int r0 = r0.f763b
                return r0
        }

        @Override // java.util.ListIterator
        public final T previous() {
                r1 = this;
                int r0 = r1.f763b
                int r0 = r0 + (-1)
                r1.f763b = r0
                java.lang.Object r1 = r1.f762a
                java.lang.Object r1 = r1.get(r0)
                return r1
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                int r0 = r0.f763b
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r1 = this;
                int r0 = r1.f763b
                int r0 = r0 + (-1)
                r1.f763b = r0
                java.lang.Object r1 = r1.f762a
                r1.remove(r0)
                return
        }

        @Override // java.util.ListIterator
        public final void set(T r2) {
                r1 = this;
                java.lang.Object r0 = r1.f762a
                int r1 = r1.f763b
                r0.set(r1, r2)
                return
        }
    }

    public c(int r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f755a = r2
            r0.f757c = r1
            return
    }

    public final void d(int r4, T r5) {
            r3 = this;
            int r0 = r3.f757c
            int r0 = r0 + 1
            T[] r1 = r3.f755a
            int r1 = r1.length
            if (r1 >= r0) goto Lc
            r3.v(r0)
        Lc:
            T[] r0 = r3.f755a
            int r1 = r3.f757c
            if (r4 == r1) goto L18
            int r2 = r4 + 1
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r2, r1)
        L18:
            r0[r4] = r5
            int r4 = r3.f757c
            int r4 = r4 + 1
            r3.f757c = r4
            return
    }

    public final void e(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f757c
            int r0 = r0 + 1
            T[] r1 = r2.f755a
            int r1 = r1.length
            if (r1 >= r0) goto Lc
            r2.v(r0)
        Lc:
            T[] r0 = r2.f755a
            int r1 = r2.f757c
            r0[r1] = r3
            int r1 = r1 + 1
            r2.f757c = r1
            return
    }

    public final void f(int r5, B0.c r6) {
            r4 = this;
            int r0 = r6.f757c
            if (r0 != 0) goto L5
            return
        L5:
            int r1 = r4.f757c
            int r1 = r1 + r0
            T[] r2 = r4.f755a
            int r2 = r2.length
            if (r2 >= r1) goto L10
            r4.v(r1)
        L10:
            T[] r1 = r4.f755a
            int r2 = r4.f757c
            if (r5 == r2) goto L1c
            int r3 = r5 + r0
            int r2 = r2 - r5
            java.lang.System.arraycopy(r1, r5, r1, r3, r2)
        L1c:
            T[] r6 = r6.f755a
            r2 = 0
            java.lang.System.arraycopy(r6, r2, r1, r5, r0)
            int r5 = r4.f757c
            int r5 = r5 + r0
            r4.f757c = r5
            return
    }

    public final void g(int r7, java.util.List r8) {
            r6 = this;
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r8.size()
            int r1 = r6.f757c
            int r1 = r1 + r0
            T[] r2 = r6.f755a
            int r2 = r2.length
            if (r2 >= r1) goto L16
            r6.v(r1)
        L16:
            T[] r1 = r6.f755a
            int r2 = r6.f757c
            if (r7 == r2) goto L22
            int r3 = r7 + r0
            int r2 = r2 - r7
            java.lang.System.arraycopy(r1, r7, r1, r3, r2)
        L22:
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
        L2a:
            if (r3 >= r2) goto L37
            int r4 = r7 + r3
            java.lang.Object r5 = r8.get(r3)
            r1[r4] = r5
            int r3 = r3 + 1
            goto L2a
        L37:
            int r7 = r6.f757c
            int r7 = r7 + r0
            r6.f757c = r7
            return
    }

    public final boolean h(int r6, java.util.Collection<? extends T> r7) {
            r5 = this;
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r7.size()
            int r2 = r5.f757c
            int r2 = r2 + r0
            T[] r3 = r5.f755a
            int r3 = r3.length
            if (r3 >= r2) goto L17
            r5.v(r2)
        L17:
            T[] r2 = r5.f755a
            int r3 = r5.f757c
            if (r6 == r3) goto L23
            int r4 = r6 + r0
            int r3 = r3 - r6
            java.lang.System.arraycopy(r2, r6, r2, r4, r3)
        L23:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L29:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L41
            java.lang.Object r3 = r7.next()
            int r4 = r1 + 1
            if (r1 < 0) goto L3c
            int r1 = r1 + r6
            r2[r1] = r3
            r1 = r4
            goto L29
        L3c:
            p042bi.o.z()
            r5 = 0
            throw r5
        L41:
            int r6 = r5.f757c
            int r6 = r6 + r0
            r5.f757c = r6
            r5 = 1
            return r5
    }

    public final java.util.List<T> n() {
            r1 = this;
            B0.c$a r0 = r1.f756b
            if (r0 != 0) goto Lb
            B0.c$a r0 = new B0.c$a
            r0.<init>(r1)
            r1.f756b = r0
        Lb:
            return r0
    }

    public final void o() {
            r5 = this;
            T[] r0 = r5.f755a
            int r1 = r5.f757c
            r2 = 0
            r3 = r2
        L6:
            if (r3 >= r1) goto Le
            r4 = 0
            r0[r3] = r4
            int r3 = r3 + 1
            goto L6
        Le:
            r5.f757c = r2
            return
    }

    public final boolean q(T r6) {
            r5 = this;
            int r0 = r5.f757c
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            if (r0 < 0) goto L18
            r3 = r2
        L8:
            T[] r4 = r5.f755a
            r4 = r4[r3]
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L13
            return r1
        L13:
            if (r3 == r0) goto L18
            int r3 = r3 + 1
            goto L8
        L18:
            return r2
    }

    public final int r(T r4) {
            r3 = this;
            T[] r0 = r3.f755a
            int r3 = r3.f757c
            r1 = 0
        L5:
            if (r1 >= r3) goto L13
            r2 = r0[r1]
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L10
            return r1
        L10:
            int r1 = r1 + 1
            goto L5
        L13:
            r3 = -1
            return r3
    }

    public final boolean s(T r1) {
            r0 = this;
            int r1 = r0.r(r1)
            if (r1 < 0) goto Lb
            r0.t(r1)
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final T t(int r5) {
            r4 = this;
            T[] r0 = r4.f755a
            r1 = r0[r5]
            int r2 = r4.f757c
            int r3 = r2 + (-1)
            if (r5 == r3) goto L10
            int r3 = r5 + 1
            int r2 = r2 - r3
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L10:
            int r5 = r4.f757c
            int r5 = r5 + (-1)
            r4.f757c = r5
            r4 = 0
            r0[r5] = r4
            return r1
    }

    public final void u(int r4, int r5) {
            r3 = this;
            if (r5 <= r4) goto L22
            int r0 = r3.f757c
            if (r5 >= r0) goto Lc
            T[] r1 = r3.f755a
            int r0 = r0 - r5
            java.lang.System.arraycopy(r1, r5, r1, r4, r0)
        Lc:
            int r0 = r3.f757c
            int r5 = r5 - r4
            int r4 = r0 - r5
            int r0 = r0 + (-1)
            if (r4 > r0) goto L20
            r5 = r4
        L16:
            T[] r1 = r3.f755a
            r2 = 0
            r1[r5] = r2
            if (r5 == r0) goto L20
            int r5 = r5 + 1
            goto L16
        L20:
            r3.f757c = r4
        L22:
            return
    }

    public final void v(int r4) {
            r3 = this;
            T[] r0 = r3.f755a
            int r1 = r0.length
            int r2 = r1 * 2
            int r4 = java.lang.Math.max(r4, r2)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            r3.f755a = r4
            return
    }
}
