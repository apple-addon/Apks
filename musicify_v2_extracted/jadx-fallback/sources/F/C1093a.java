package F;

/* JADX INFO: renamed from: F.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1093a<K, V> extends F.b0<K, V> implements java.util.Map<K, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F.C1093a<K, V>.C0045a f3571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F.C1093a<K, V>.c f3572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.C1093a<K, V>.e f3573f;

    /* JADX INFO: renamed from: F.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0045a extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F.C1093a f3574a;

        public C0045a(F.C1093a r1) {
                r0 = this;
                r0.f3574a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                r1 = this;
                F.a$d r0 = new F.a$d
                F.a r1 = r1.f3574a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                F.a r0 = r0.f3574a
                int r0 = r0.f3590c
                return r0
        }
    }

    /* JADX INFO: renamed from: F.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends F.AbstractC1097e<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F.C1093a f3575d;

        public b(F.C1093a r1) {
                r0 = this;
                r0.f3575d = r1
                int r1 = r1.f3590c
                r0.<init>(r1)
                return
        }

        @Override // F.AbstractC1097e
        public final K a(int r1) {
                r0 = this;
                F.a r0 = r0.f3575d
                java.lang.Object r0 = r0.h(r1)
                return r0
        }

        @Override // F.AbstractC1097e
        public final void b(int r1) {
                r0 = this;
                F.a r0 = r0.f3575d
                r0.j(r1)
                return
        }
    }

    /* JADX INFO: renamed from: F.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements java.util.Set<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F.C1093a f3576a;

        public c(F.C1093a r1) {
                r0 = this;
                r0.<init>()
                r0.f3576a = r1
                return
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends K> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
                r0 = this;
                F.a r0 = r0.f3576a
                r0.clear()
                return
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                F.a r0 = r0.f3576a
                boolean r0 = r0.containsKey(r1)
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r1) {
                r0 = this;
                F.a r0 = r0.f3576a
                boolean r0 = r0.m(r1)
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L19
            L3:
                boolean r0 = r3 instanceof java.util.Set
                if (r0 == 0) goto L1b
                java.util.Set r3 = (java.util.Set) r3
                F.a r2 = r2.f3576a
                int r0 = r2.f3590c     // Catch: java.lang.Throwable -> L1b
                int r1 = r3.size()     // Catch: java.lang.Throwable -> L1b
                if (r0 != r1) goto L1b
                boolean r2 = r2.m(r3)     // Catch: java.lang.Throwable -> L1b
                if (r2 == 0) goto L1b
            L19:
                r2 = 1
                return r2
            L1b:
                r2 = 0
                return r2
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
                r4 = this;
                F.a r4 = r4.f3576a
                int r0 = r4.f3590c
                int r0 = r0 + (-1)
                r1 = 0
                r2 = r1
            L8:
                if (r0 < 0) goto L1a
                java.lang.Object r3 = r4.h(r0)
                if (r3 != 0) goto L12
                r3 = r1
                goto L16
            L12:
                int r3 = r3.hashCode()
            L16:
                int r2 = r2 + r3
                int r0 = r0 + (-1)
                goto L8
            L1a:
                return r2
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                F.a r0 = r0.f3576a
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<K> iterator() {
                r1 = this;
                F.a$b r0 = new F.a$b
                F.a r1 = r1.f3576a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                F.a r0 = r0.f3576a
                int r1 = r0.d(r1)
                if (r1 < 0) goto Ld
                r0.j(r1)
                r0 = 1
                return r0
            Ld:
                r0 = 0
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r1) {
                r0 = this;
                F.a r0 = r0.f3576a
                boolean r0 = r0.o(r1)
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r1) {
                r0 = this;
                F.a r0 = r0.f3576a
                boolean r0 = r0.p(r1)
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
                r0 = this;
                F.a r0 = r0.f3576a
                int r0 = r0.f3590c
                return r0
        }

        @Override // java.util.Set, java.util.Collection
        public final java.lang.Object[] toArray() {
                r4 = this;
                F.a r4 = r4.f3576a
                int r0 = r4.f3590c
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r2 = 0
            L7:
                if (r2 >= r0) goto L12
                java.lang.Object r3 = r4.h(r2)
                r1[r2] = r3
                int r2 = r2 + 1
                goto L7
            L12:
                return r1
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] r4) {
                r3 = this;
                F.a r3 = r3.f3576a
                int r0 = r3.f3590c
                int r1 = r4.length
                if (r1 >= r0) goto L15
                java.lang.Class r4 = r4.getClass()
                java.lang.Class r4 = r4.getComponentType()
                java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r0)
                java.lang.Object[] r4 = (java.lang.Object[]) r4
            L15:
                r1 = 0
            L16:
                if (r1 >= r0) goto L21
                java.lang.Object r2 = r3.h(r1)
                r4[r1] = r2
                int r1 = r1 + 1
                goto L16
            L21:
                int r3 = r4.length
                if (r3 <= r0) goto L27
                r3 = 0
                r4[r0] = r3
            L27:
                return r4
        }
    }

    /* JADX INFO: renamed from: F.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements java.util.Iterator<java.util.Map.Entry<K, V>>, java.util.Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F.C1093a f3580d;

        public d(F.C1093a r1) {
                r0 = this;
                r0.<init>()
                r0.f3580d = r1
                int r1 = r1.f3590c
                int r1 = r1 + (-1)
                r0.f3577a = r1
                r1 = -1
                r0.f3578b = r1
                return
        }

        @Override // java.util.Map.Entry
        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r3.f3579c
                if (r0 == 0) goto L31
                boolean r0 = r4 instanceof java.util.Map.Entry
                if (r0 != 0) goto L9
                goto L2f
            L9:
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r0 = r4.getKey()
                int r1 = r3.f3578b
                F.a r2 = r3.f3580d
                java.lang.Object r1 = r2.h(r1)
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L2f
                java.lang.Object r4 = r4.getValue()
                int r3 = r3.f3578b
                java.lang.Object r3 = r2.l(r3)
                boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
                if (r3 == 0) goto L2f
                r3 = 1
                return r3
            L2f:
                r3 = 0
                return r3
            L31:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "This container does not support retaining Map.Entry objects"
                r3.<init>(r4)
                throw r3
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
                r1 = this;
                boolean r0 = r1.f3579c
                if (r0 == 0) goto Ld
                F.a r0 = r1.f3580d
                int r1 = r1.f3578b
                java.lang.Object r1 = r0.h(r1)
                return r1
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "This container does not support retaining Map.Entry objects"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
                r1 = this;
                boolean r0 = r1.f3579c
                if (r0 == 0) goto Ld
                F.a r0 = r1.f3580d
                int r1 = r1.f3578b
                java.lang.Object r1 = r0.l(r1)
                return r1
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "This container does not support retaining Map.Entry objects"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f3578b
                int r1 = r1.f3577a
                if (r0 >= r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
                r2 = this;
                boolean r0 = r2.f3579c
                if (r0 == 0) goto L25
                int r0 = r2.f3578b
                F.a r1 = r2.f3580d
                java.lang.Object r0 = r1.h(r0)
                int r2 = r2.f3578b
                java.lang.Object r2 = r1.l(r2)
                r1 = 0
                if (r0 != 0) goto L17
                r0 = r1
                goto L1b
            L17:
                int r0 = r0.hashCode()
            L1b:
                if (r2 != 0) goto L1e
                goto L22
            L1e:
                int r1 = r2.hashCode()
            L22:
                r2 = r0 ^ r1
                return r2
            L25:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "This container does not support retaining Map.Entry objects"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r2 = this;
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lf
                int r0 = r2.f3578b
                r1 = 1
                int r0 = r0 + r1
                r2.f3578b = r0
                r2.f3579c = r1
                return r2
            Lf:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r2 = this;
                boolean r0 = r2.f3579c
                if (r0 == 0) goto L1b
                F.a r0 = r2.f3580d
                int r1 = r2.f3578b
                r0.j(r1)
                int r0 = r2.f3578b
                int r0 = r0 + (-1)
                r2.f3578b = r0
                int r0 = r2.f3577a
                int r0 = r0 + (-1)
                r2.f3577a = r0
                r0 = 0
                r2.f3579c = r0
                return
            L1b:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Map.Entry
        public final V setValue(V r2) {
                r1 = this;
                boolean r0 = r1.f3579c
                if (r0 == 0) goto Ld
                F.a r0 = r1.f3580d
                int r1 = r1.f3578b
                java.lang.Object r1 = r0.k(r1, r2)
                return r1
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "This container does not support retaining Map.Entry objects"
                r1.<init>(r2)
                throw r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Object r1 = r2.getKey()
                r0.append(r1)
                java.lang.String r1 = "="
                r0.append(r1)
                java.lang.Object r2 = r2.getValue()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: F.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e implements java.util.Collection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F.C1093a f3581a;

        public e(F.C1093a r1) {
                r0 = this;
                r0.<init>()
                r0.f3581a = r1
                return
        }

        @Override // java.util.Collection
        public final boolean add(V r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Collection
        public final boolean addAll(java.util.Collection<? extends V> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Collection
        public final void clear() {
                r0 = this;
                F.a r0 = r0.f3581a
                r0.clear()
                return
        }

        @Override // java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                F.a r0 = r0.f3581a
                int r0 = r0.a(r1)
                if (r0 < 0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }

        @Override // java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r2) {
                r1 = this;
                java.util.Iterator r2 = r2.iterator()
            L4:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L16
                java.lang.Object r0 = r2.next()
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto L4
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                F.a r0 = r0.f3581a
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<V> iterator() {
                r1 = this;
                F.a$f r0 = new F.a$f
                F.a r1 = r1.f3581a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.Collection
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                F.a r0 = r0.f3581a
                int r1 = r0.a(r1)
                if (r1 < 0) goto Ld
                r0.j(r1)
                r0 = 1
                return r0
            Ld:
                r0 = 0
                return r0
        }

        @Override // java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r6) {
                r5 = this;
                F.a r5 = r5.f3581a
                int r0 = r5.f3590c
                r1 = 0
                r2 = r1
            L6:
                if (r1 >= r0) goto L1d
                java.lang.Object r3 = r5.l(r1)
                boolean r3 = r6.contains(r3)
                r4 = 1
                if (r3 == 0) goto L1b
                r5.j(r1)
                int r1 = r1 + (-1)
                int r0 = r0 + (-1)
                r2 = r4
            L1b:
                int r1 = r1 + r4
                goto L6
            L1d:
                return r2
        }

        @Override // java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r6) {
                r5 = this;
                F.a r5 = r5.f3581a
                int r0 = r5.f3590c
                r1 = 0
                r2 = r1
            L6:
                if (r1 >= r0) goto L1d
                java.lang.Object r3 = r5.l(r1)
                boolean r3 = r6.contains(r3)
                r4 = 1
                if (r3 != 0) goto L1b
                r5.j(r1)
                int r1 = r1 + (-1)
                int r0 = r0 + (-1)
                r2 = r4
            L1b:
                int r1 = r1 + r4
                goto L6
            L1d:
                return r2
        }

        @Override // java.util.Collection
        public final int size() {
                r0 = this;
                F.a r0 = r0.f3581a
                int r0 = r0.f3590c
                return r0
        }

        @Override // java.util.Collection
        public final java.lang.Object[] toArray() {
                r4 = this;
                F.a r4 = r4.f3581a
                int r0 = r4.f3590c
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r2 = 0
            L7:
                if (r2 >= r0) goto L12
                java.lang.Object r3 = r4.l(r2)
                r1[r2] = r3
                int r2 = r2 + 1
                goto L7
            L12:
                return r1
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] r4) {
                r3 = this;
                F.a r3 = r3.f3581a
                int r0 = r3.f3590c
                int r1 = r4.length
                if (r1 >= r0) goto L15
                java.lang.Class r4 = r4.getClass()
                java.lang.Class r4 = r4.getComponentType()
                java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r0)
                java.lang.Object[] r4 = (java.lang.Object[]) r4
            L15:
                r1 = 0
            L16:
                if (r1 >= r0) goto L21
                java.lang.Object r2 = r3.l(r1)
                r4[r1] = r2
                int r1 = r1 + 1
                goto L16
            L21:
                int r3 = r4.length
                if (r3 <= r0) goto L27
                r3 = 0
                r4[r0] = r3
            L27:
                return r4
        }
    }

    /* JADX INFO: renamed from: F.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends F.AbstractC1097e<V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F.C1093a f3582d;

        public f(F.C1093a r1) {
                r0 = this;
                r0.f3582d = r1
                int r1 = r1.f3590c
                r0.<init>(r1)
                return
        }

        @Override // F.AbstractC1097e
        public final V a(int r1) {
                r0 = this;
                F.a r0 = r0.f3582d
                java.lang.Object r0 = r0.l(r1)
                return r0
        }

        @Override // F.AbstractC1097e
        public final void b(int r1) {
                r0 = this;
                F.a r0 = r0.f3582d
                r0.j(r1)
                return
        }
    }

    public C1093a() {
            r0 = this;
            r0.<init>()
            return
    }

    public C1093a(F.C1093a r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            if (r2 == 0) goto L9
            r1.i(r2)
        L9:
            return
    }

    @Override // java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            F.a<K, V>$a r0 = r1.f3571d
            if (r0 != 0) goto Lb
            F.a$a r0 = new F.a$a
            r0.<init>(r1)
            r1.f3571d = r0
        Lb:
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set<K> keySet() {
            r1 = this;
            F.a<K, V>$c r0 = r1.f3572e
            if (r0 != 0) goto Lb
            F.a$c r0 = new F.a$c
            r0.<init>(r1)
            r1.f3572e = r0
        Lb:
            return r0
    }

    public final boolean m(java.util.Collection<?> r2) {
            r1 = this;
            java.util.Iterator r2 = r2.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.next()
            boolean r0 = super.containsKey(r0)
            if (r0 != 0) goto L4
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public final boolean o(java.util.Collection<?> r3) {
            r2 = this;
            int r0 = r2.f3590c
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L14
            java.lang.Object r1 = r3.next()
            super.remove(r1)
            goto L6
        L14:
            int r2 = r2.f3590c
            if (r0 == r2) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final boolean p(java.util.Collection<?> r4) {
            r3 = this;
            int r0 = r3.f3590c
            int r1 = r0 + (-1)
        L4:
            if (r1 < 0) goto L16
            java.lang.Object r2 = r3.h(r1)
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L13
            r3.j(r1)
        L13:
            int r1 = r1 + (-1)
            goto L4
        L16:
            int r3 = r3.f3590c
            if (r0 == r3) goto L1c
            r3 = 1
            return r3
        L1c:
            r3 = 0
            return r3
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r3) {
            r2 = this;
            int r0 = r2.f3590c
            int r1 = r3.size()
            int r1 = r1 + r0
            r2.b(r1)
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L12:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r2.put(r1, r0)
            goto L12
        L2a:
            return
    }

    @Override // java.util.Map
    public final java.util.Collection<V> values() {
            r1 = this;
            F.a<K, V>$e r0 = r1.f3573f
            if (r0 != 0) goto Lb
            F.a$e r0 = new F.a$e
            r0.<init>(r1)
            r1.f3573f = r0
        Lb:
            return r0
    }
}
