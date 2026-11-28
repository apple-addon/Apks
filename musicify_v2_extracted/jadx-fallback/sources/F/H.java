package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H<E> extends F.P<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F.H.b<E> f3483c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f3484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3485b;

        public a(java.util.List<T> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f3484a = r1
                int r2 = r2 + (-1)
                r0.f3485b = r2
                return
        }

        @Override // java.util.ListIterator
        public final void add(T r2) {
                r1 = this;
                int r0 = r1.f3485b
                int r0 = r0 + 1
                r1.f3485b = r0
                java.lang.Object r1 = r1.f3484a
                r1.add(r0, r2)
                return
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                int r0 = r2.f3485b
                java.lang.Object r2 = r2.f3484a
                int r2 = r2.size()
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
                int r0 = r0.f3485b
                if (r0 < 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
                r1 = this;
                int r0 = r1.f3485b
                int r0 = r0 + 1
                r1.f3485b = r0
                java.lang.Object r1 = r1.f3484a
                java.lang.Object r1 = r1.get(r0)
                return r1
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                int r0 = r0.f3485b
                int r0 = r0 + 1
                return r0
        }

        @Override // java.util.ListIterator
        public final T previous() {
                r2 = this;
                int r0 = r2.f3485b
                int r1 = r0 + (-1)
                r2.f3485b = r1
                java.lang.Object r2 = r2.f3484a
                java.lang.Object r2 = r2.get(r0)
                return r2
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                int r0 = r0.f3485b
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r2 = this;
                java.lang.Object r0 = r2.f3484a
                int r1 = r2.f3485b
                r0.remove(r1)
                int r0 = r2.f3485b
                int r0 = r0 + (-1)
                r2.f3485b = r0
                return
        }

        @Override // java.util.ListIterator
        public final void set(T r2) {
                r1 = this;
                java.lang.Object r0 = r1.f3484a
                int r1 = r1.f3485b
                r0.set(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements java.util.List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F.H<T> f3486a;

        public b(F.H<T> r2) {
                r1 = this;
                java.lang.String r0 = "objectList"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f3486a = r2
                return
        }

        @Override // java.util.List
        public final void add(int r4, T r5) {
                r3 = this;
                F.H<T> r3 = r3.f3486a
                if (r4 < 0) goto L26
                int r0 = r3.f3527b
                if (r4 > r0) goto L26
                int r0 = r0 + 1
                java.lang.Object[] r1 = r3.f3526a
                int r2 = r1.length
                if (r2 >= r0) goto L12
                r3.n(r0, r1)
            L12:
                java.lang.Object[] r0 = r3.f3526a
                int r1 = r3.f3527b
                if (r4 == r1) goto L1d
                int r2 = r4 + 1
                p242la.C5335f0.g(r2, r4, r1, r0, r0)
            L1d:
                r0[r4] = r5
                int r4 = r3.f3527b
                int r4 = r4 + 1
                r3.f3527b = r4
                return
            L26:
                r3.getClass()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "Index "
                r5.<init>(r0)
                r5.append(r4)
                java.lang.String r4 = " must be in 0.."
                r5.append(r4)
                int r3 = r3.f3527b
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                E.a.m(r3)
                r3 = 0
                throw r3
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T r1) {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                r0.g(r1)
                r0 = 1
                return r0
        }

        @Override // java.util.List
        public final boolean addAll(int r7, java.util.Collection<? extends T> r8) {
                r6 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r8, r0)
                F.H<T> r6 = r6.f3486a
                r6.getClass()
                r0 = 0
                if (r7 < 0) goto L61
                int r1 = r6.f3527b
                if (r7 > r1) goto L61
                boolean r1 = r8.isEmpty()
                r2 = 0
                if (r1 == 0) goto L19
                return r2
            L19:
                int r1 = r6.f3527b
                int r3 = r8.size()
                int r3 = r3 + r1
                java.lang.Object[] r1 = r6.f3526a
                int r4 = r1.length
                if (r4 >= r3) goto L28
                r6.n(r3, r1)
            L28:
                java.lang.Object[] r1 = r6.f3526a
                int r3 = r6.f3527b
                if (r7 == r3) goto L38
                int r3 = r8.size()
                int r3 = r3 + r7
                int r4 = r6.f3527b
                p242la.C5335f0.g(r3, r7, r4, r1, r1)
            L38:
                r3 = r8
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L3f:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L56
                java.lang.Object r4 = r3.next()
                int r5 = r2 + 1
                if (r2 < 0) goto L52
                int r2 = r2 + r7
                r1[r2] = r4
                r2 = r5
                goto L3f
            L52:
                p042bi.o.z()
                throw r0
            L56:
                int r7 = r6.f3527b
                int r8 = r8.size()
                int r8 = r8 + r7
                r6.f3527b = r8
                r6 = 1
                return r6
            L61:
                java.lang.String r8 = "Index "
                java.lang.String r1 = " must be in 0.."
                java.lang.StringBuilder r7 = J3.C1334e.c(r7, r8, r1)
                int r6 = r6.f3527b
                r7.append(r6)
                java.lang.String r6 = r7.toString()
                E.a.m(r6)
                throw r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends T> r3) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                F.H<T> r2 = r2.f3486a
                r2.getClass()
                int r0 = r2.f3527b
                java.util.Iterator r3 = r3.iterator()
            L12:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r3.next()
                r2.g(r1)
                goto L12
            L20:
                int r2 = r2.f3527b
                if (r0 == r2) goto L26
                r2 = 1
                return r2
            L26:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                r0.j()
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                int r0 = r0.c(r1)
                if (r0 < 0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                F.H<T> r1 = r1.f3486a
                r1.getClass()
                java.util.Iterator r2 = r2.iterator()
            L10:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L23
                java.lang.Object r0 = r2.next()
                int r0 = r1.c(r0)
                if (r0 < 0) goto L21
                goto L10
            L21:
                r1 = 0
                return r1
            L23:
                r1 = 1
                return r1
        }

        @Override // java.util.List
        public final T get(int r1) {
                r0 = this;
                F.Q.a(r1, r0)
                F.H<T> r0 = r0.f3486a
                java.lang.Object r0 = r0.b(r1)
                return r0
        }

        @Override // java.util.List
        public final int indexOf(java.lang.Object r1) {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                int r0 = r0.c(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                boolean r0 = r0.d()
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<T> iterator() {
                r2 = this;
                F.H$a r0 = new F.H$a
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final int lastIndexOf(java.lang.Object r4) {
                r3 = this;
                r0 = -1
                F.H<T> r3 = r3.f3486a
                if (r4 != 0) goto L15
                java.lang.Object[] r4 = r3.f3526a
                int r3 = r3.f3527b
                int r3 = r3 + (-1)
            Lb:
                if (r0 >= r3) goto L29
                r1 = r4[r3]
                if (r1 != 0) goto L12
                return r3
            L12:
                int r3 = r3 + (-1)
                goto Lb
            L15:
                java.lang.Object[] r1 = r3.f3526a
                int r3 = r3.f3527b
                int r3 = r3 + (-1)
            L1b:
                if (r0 >= r3) goto L29
                r2 = r1[r3]
                boolean r2 = r4.equals(r2)
                if (r2 == 0) goto L26
                return r3
            L26:
                int r3 = r3 + (-1)
                goto L1b
            L29:
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator() {
                r2 = this;
                F.H$a r0 = new F.H$a
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator(int r2) {
                r1 = this;
                F.H$a r0 = new F.H$a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // java.util.List
        public final T remove(int r1) {
                r0 = this;
                F.Q.a(r1, r0)
                F.H<T> r0 = r0.f3486a
                java.lang.Object r0 = r0.l(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                boolean r0 = r0.k(r1)
                return r0
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                F.H<T> r2 = r2.f3486a
                r2.getClass()
                int r0 = r2.f3527b
                java.util.Iterator r3 = r3.iterator()
            L12:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r3.next()
                r2.k(r1)
                goto L12
            L20:
                int r2 = r2.f3527b
                if (r0 == r2) goto L26
                r2 = 1
                return r2
            L26:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r5) {
                r4 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r5, r0)
                F.H<T> r4 = r4.f3486a
                r4.getClass()
                int r0 = r4.f3527b
                java.lang.Object[] r1 = r4.f3526a
                int r2 = r0 + (-1)
            L10:
                r3 = -1
                if (r3 >= r2) goto L21
                r3 = r1[r2]
                boolean r3 = r5.contains(r3)
                if (r3 != 0) goto L1e
                r4.l(r2)
            L1e:
                int r2 = r2 + (-1)
                goto L10
            L21:
                int r4 = r4.f3527b
                if (r0 == r4) goto L27
                r4 = 1
                return r4
            L27:
                r4 = 0
                return r4
        }

        @Override // java.util.List
        public final T set(int r2, T r3) {
                r1 = this;
                F.Q.a(r2, r1)
                F.H<T> r1 = r1.f3486a
                if (r2 < 0) goto L12
                int r0 = r1.f3527b
                if (r2 >= r0) goto L12
                java.lang.Object[] r1 = r1.f3526a
                r0 = r1[r2]
                r1[r2] = r3
                return r0
            L12:
                r1.f(r2)
                r1 = 0
                throw r1
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
                r0 = this;
                F.H<T> r0 = r0.f3486a
                int r0 = r0.f3527b
                return r0
        }

        @Override // java.util.List
        public final java.util.List<T> subList(int r2, int r3) {
                r1 = this;
                F.Q.b(r2, r3, r1)
                F.H$c r0 = new F.H$c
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
        public final <T> T[] toArray(T[] r2) {
                r1 = this;
                java.lang.String r0 = "array"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements java.util.List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f3487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3489c;

        public c(java.util.List<T> r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f3487a = r1
                r0.f3488b = r2
                r0.f3489c = r3
                return
        }

        @Override // java.util.List
        public final void add(int r2, T r3) {
                r1 = this;
                int r0 = r1.f3488b
                int r2 = r2 + r0
                java.lang.Object r0 = r1.f3487a
                r0.add(r2, r3)
                int r2 = r1.f3489c
                int r2 = r2 + 1
                r1.f3489c = r2
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T r3) {
                r2 = this;
                int r0 = r2.f3489c
                int r1 = r0 + 1
                r2.f3489c = r1
                java.lang.Object r2 = r2.f3487a
                r2.add(r0, r3)
                r2 = 1
                return r2
        }

        @Override // java.util.List
        public final boolean addAll(int r2, java.util.Collection<? extends T> r3) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = r1.f3488b
                int r2 = r2 + r0
                java.lang.Object r0 = r1.f3487a
                r0.addAll(r2, r3)
                int r2 = r1.f3489c
                int r0 = r3.size()
                int r0 = r0 + r2
                r1.f3489c = r0
                int r1 = r3.size()
                if (r1 <= 0) goto L1e
                r1 = 1
                return r1
            L1e:
                r1 = 0
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends T> r3) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Object r0 = r2.f3487a
                int r1 = r2.f3489c
                r0.addAll(r1, r3)
                int r0 = r2.f3489c
                int r1 = r3.size()
                int r1 = r1 + r0
                r2.f3489c = r1
                int r2 = r3.size()
                if (r2 <= 0) goto L1d
                r2 = 1
                return r2
            L1d:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
                r3 = this;
                int r0 = r3.f3489c
                int r0 = r0 + (-1)
                int r1 = r3.f3488b
                if (r1 > r0) goto L12
            L8:
                java.lang.Object r2 = r3.f3487a
                r2.remove(r0)
                if (r0 == r1) goto L12
                int r0 = r0 + (-1)
                goto L8
            L12:
                r3.f3489c = r1
                return
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.f3489c
                int r1 = r3.f3488b
            L4:
                if (r1 >= r0) goto L17
                java.lang.Object r2 = r3.f3487a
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
        public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            Lb:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1d
                java.lang.Object r0 = r2.next()
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto Lb
                r1 = 0
                return r1
            L1d:
                r1 = 1
                return r1
        }

        @Override // java.util.List
        public final T get(int r2) {
                r1 = this;
                F.Q.a(r2, r1)
                int r0 = r1.f3488b
                int r2 = r2 + r0
                java.lang.Object r1 = r1.f3487a
                java.lang.Object r1 = r1.get(r2)
                return r1
        }

        @Override // java.util.List
        public final int indexOf(java.lang.Object r5) {
                r4 = this;
                int r0 = r4.f3489c
                int r1 = r4.f3488b
                r2 = r1
            L5:
                if (r2 >= r0) goto L18
                java.lang.Object r3 = r4.f3487a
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
                int r0 = r1.f3489c
                int r1 = r1.f3488b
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
                F.H$a r0 = new F.H$a
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final int lastIndexOf(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.f3489c
                int r0 = r0 + (-1)
                int r1 = r3.f3488b
                if (r1 > r0) goto L1b
            L8:
                java.lang.Object r2 = r3.f3487a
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
                F.H$a r0 = new F.H$a
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<T> listIterator(int r2) {
                r1 = this;
                F.H$a r0 = new F.H$a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // java.util.List
        public final T remove(int r2) {
                r1 = this;
                F.Q.a(r2, r1)
                int r0 = r1.f3488b
                int r2 = r2 + r0
                java.lang.Object r0 = r1.f3487a
                java.lang.Object r2 = r0.remove(r2)
                int r0 = r1.f3489c
                int r0 = r0 + (-1)
                r1.f3489c = r0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(java.lang.Object r5) {
                r4 = this;
                int r0 = r4.f3489c
                int r1 = r4.f3488b
            L4:
                if (r1 >= r0) goto L20
                java.lang.Object r2 = r4.f3487a
                java.lang.Object r3 = r2.get(r1)
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 == 0) goto L1d
                r2.remove(r1)
                int r5 = r4.f3489c
                int r5 = r5 + (-1)
                r4.f3489c = r5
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
        public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = r2.f3489c
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L1b
                java.lang.Object r1 = r3.next()
                r2.remove(r1)
                goto Ld
            L1b:
                int r2 = r2.f3489c
                if (r0 == r2) goto L21
                r2 = 1
                return r2
            L21:
                r2 = 0
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r6) {
                r5 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.l.g(r6, r0)
                int r0 = r5.f3489c
                int r1 = r0 + (-1)
                int r2 = r5.f3488b
                if (r2 > r1) goto L27
            Ld:
                java.lang.Object r3 = r5.f3487a
                java.lang.Object r4 = r3.get(r1)
                boolean r4 = r6.contains(r4)
                if (r4 != 0) goto L22
                r3.remove(r1)
                int r3 = r5.f3489c
                int r3 = r3 + (-1)
                r5.f3489c = r3
            L22:
                if (r1 == r2) goto L27
                int r1 = r1 + (-1)
                goto Ld
            L27:
                int r5 = r5.f3489c
                if (r0 == r5) goto L2d
                r5 = 1
                return r5
            L2d:
                r5 = 0
                return r5
        }

        @Override // java.util.List
        public final T set(int r2, T r3) {
                r1 = this;
                F.Q.a(r2, r1)
                int r0 = r1.f3488b
                int r2 = r2 + r0
                java.lang.Object r1 = r1.f3487a
                java.lang.Object r1 = r1.set(r2, r3)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
                r1 = this;
                int r0 = r1.f3489c
                int r1 = r1.f3488b
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.List
        public final java.util.List<T> subList(int r2, int r3) {
                r1 = this;
                F.Q.b(r2, r3, r1)
                F.H$c r0 = new F.H$c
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
        public final <T> T[] toArray(T[] r2) {
                r1 = this;
                java.lang.String r0 = "array"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
                return r1
        }
    }

    public H() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public H(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L8
            java.lang.Object[] r1 = F.Q.f3529a
            goto La
        L8:
            java.lang.Object[] r1 = new java.lang.Object[r1]
        La:
            r0.f3526a = r1
            return
    }

    public /* synthetic */ H(java.lang.Object r1) {
            r0 = this;
            r1 = 16
            r0.<init>(r1)
            return
    }

    public final void g(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f3527b
            int r0 = r0 + 1
            java.lang.Object[] r1 = r3.f3526a
            int r2 = r1.length
            if (r2 >= r0) goto Lc
            r3.n(r0, r1)
        Lc:
            java.lang.Object[] r0 = r3.f3526a
            int r1 = r3.f3527b
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f3527b = r1
            return
    }

    public final void h(F.P r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6.d()
            if (r0 == 0) goto Lc
            goto L2c
        Lc:
            int r0 = r5.f3527b
            int r1 = r6.f3527b
            int r0 = r0 + r1
            java.lang.Object[] r1 = r5.f3526a
            int r2 = r1.length
            if (r2 >= r0) goto L19
            r5.n(r0, r1)
        L19:
            java.lang.Object[] r0 = r5.f3526a
            java.lang.Object[] r1 = r6.f3526a
            int r2 = r5.f3527b
            int r3 = r6.f3527b
            r4 = 0
            p242la.C5335f0.g(r2, r4, r3, r1, r0)
            int r0 = r5.f3527b
            int r6 = r6.f3527b
            int r0 = r0 + r6
            r5.f3527b = r0
        L2c:
            return
    }

    public final void i(java.util.List r7) {
            r6 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lc
            goto L3b
        Lc:
            int r0 = r6.f3527b
            int r1 = r7.size()
            int r1 = r1 + r0
            java.lang.Object[] r2 = r6.f3526a
            int r3 = r2.length
            if (r3 >= r1) goto L1b
            r6.n(r1, r2)
        L1b:
            java.lang.Object[] r1 = r6.f3526a
            r2 = r7
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
        L25:
            if (r3 >= r2) goto L32
            int r4 = r3 + r0
            java.lang.Object r5 = r7.get(r3)
            r1[r4] = r5
            int r3 = r3 + 1
            goto L25
        L32:
            int r0 = r6.f3527b
            int r7 = r7.size()
            int r7 = r7 + r0
            r6.f3527b = r7
        L3b:
            return
    }

    public final void j() {
            r4 = this;
            java.lang.Object[] r0 = r4.f3526a
            int r1 = r4.f3527b
            r2 = 0
            r3 = 0
            p242la.C5335f0.v(r0, r2, r3, r1)
            r4.f3527b = r3
            return
    }

    public final boolean k(E r1) {
            r0 = this;
            int r1 = r0.c(r1)
            if (r1 < 0) goto Lb
            r0.l(r1)
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final E l(int r6) {
            r5 = this;
            r0 = 0
            if (r6 < 0) goto L1d
            int r1 = r5.f3527b
            if (r6 >= r1) goto L1d
            java.lang.Object[] r2 = r5.f3526a
            r3 = r2[r6]
            int r4 = r1 + (-1)
            if (r6 == r4) goto L14
            int r4 = r6 + 1
            p242la.C5335f0.g(r6, r4, r1, r2, r2)
        L14:
            int r6 = r5.f3527b
            int r6 = r6 + (-1)
            r5.f3527b = r6
            r2[r6] = r0
            return r3
        L1d:
            r5.f(r6)
            throw r0
    }

    public final void m(int r5, int r6) {
            r4 = this;
            java.lang.String r0 = "Start ("
            r1 = 0
            if (r5 < 0) goto L42
            int r2 = r4.f3527b
            if (r5 > r2) goto L42
            if (r6 < 0) goto L42
            if (r6 > r2) goto L42
            if (r6 < r5) goto L25
            if (r6 == r5) goto L24
            if (r6 >= r2) goto L18
            java.lang.Object[] r0 = r4.f3526a
            p242la.C5335f0.g(r5, r6, r2, r0, r0)
        L18:
            int r0 = r4.f3527b
            int r6 = r6 - r5
            int r5 = r0 - r6
            java.lang.Object[] r6 = r4.f3526a
            p242la.C5335f0.v(r6, r1, r5, r0)
            r4.f3527b = r5
        L24:
            return
        L25:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r5)
            java.lang.String r5 = ") is more than end ("
            r4.append(r5)
            r4.append(r6)
            r5 = 41
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            E.a.l(r4)
            throw r1
        L42:
            java.lang.String r2 = ") and end ("
            java.lang.String r3 = ") must be in 0.."
            java.lang.StringBuilder r5 = A.e.d(r0, r5, r2, r6, r3)
            int r4 = r4.f3527b
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            E.a.m(r4)
            throw r1
    }

    public final void n(int r3, java.lang.Object[] r4) {
            r2 = this;
            java.lang.String r0 = "oldContent"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            int r1 = r0 * 3
            int r1 = r1 / 2
            int r3 = java.lang.Math.max(r3, r1)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r1 = 0
            p242la.C5335f0.g(r1, r1, r0, r4, r3)
            r2.f3526a = r3
            return
    }
}
