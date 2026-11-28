package Uf;

/* JADX INFO: renamed from: Uf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2479e<K, V> extends Uf.AbstractC2484j<K, V> implements java.io.Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient java.util.Map<K, java.util.Collection<V>> f22742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f22743f;

    /* JADX INFO: renamed from: Uf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.AbstractC2479e<K, V>.c<java.util.Map.Entry<K, V>> {
        @Override // Uf.AbstractC2479e.c
        public final java.lang.Object a(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Uf.D r0 = new Uf.D
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Uf.Y.g<K, java.util.Collection<V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient java.util.Map<K, java.util.Collection<V>> f22744c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2479e f22745d;

        /* JADX INFO: renamed from: Uf.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends Uf.Y.a<K, java.util.Collection<V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Uf.AbstractC2479e.b f22746a;

            public a(Uf.AbstractC2479e.b r1) {
                    r0 = this;
                    r0.f22746a = r1
                    r0.<init>()
                    return
            }

            @Override // Uf.Y.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(java.lang.Object r1) {
                    r0 = this;
                    Uf.e$b r0 = r0.f22746a
                    java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                    java.util.Set r0 = r0.entrySet()
                    java.util.Set r0 = (java.util.Set) r0
                    r0.getClass()
                    boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L12
                    return r0
                L12:
                    r0 = 0
                    return r0
            }

            @Override // Uf.Y.a
            public final java.util.Map<K, java.util.Collection<V>> d() {
                    r0 = this;
                    Uf.e$b r0 = r0.f22746a
                    return r0
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> iterator() {
                    r1 = this;
                    Uf.e$b$b r0 = new Uf.e$b$b
                    Uf.e$b r1 = r1.f22746a
                    r0.<init>(r1)
                    return r0
            }

            @Override // Uf.Y.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(java.lang.Object r2) {
                    r1 = this;
                    boolean r0 = r1.contains(r2)
                    if (r0 != 0) goto L8
                    r1 = 0
                    return r1
                L8:
                    java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                    java.util.Objects.requireNonNull(r2)
                    java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                    Uf.e$b r1 = r1.f22746a
                    Uf.e r1 = r1.f22745d
                    java.lang.Object r2 = r2.getKey()
                    java.util.Map<K, java.util.Collection<V>> r0 = r1.f22742e
                    r0.getClass()
                    java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L21
                    goto L22
                L21:
                    r2 = 0
                L22:
                    java.util.Collection r2 = (java.util.Collection) r2
                    if (r2 == 0) goto L32
                    int r0 = r2.size()
                    r2.clear()
                    int r2 = r1.f22743f
                    int r2 = r2 - r0
                    r1.f22743f = r2
                L32:
                    r1 = 1
                    return r1
            }
        }

        /* JADX INFO: renamed from: Uf.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0238b implements java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> f22747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.util.Collection<V> f22748b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uf.AbstractC2479e.b f22749c;

            public C0238b(Uf.AbstractC2479e.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f22749c = r1
                    java.util.Map<K, java.util.Collection<V>> r1 = r1.f22744c
                    java.util.Set r1 = r1.entrySet()
                    java.util.Iterator r1 = r1.iterator()
                    r0.f22747a = r1
                    return
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                    r0 = this;
                    java.util.Iterator<java.util.Map$Entry<K, java.util.Collection<V>>> r0 = r0.f22747a
                    boolean r0 = r0.hasNext()
                    return r0
            }

            @Override // java.util.Iterator
            public final java.lang.Object next() {
                    r2 = this;
                    java.util.Iterator<java.util.Map$Entry<K, java.util.Collection<V>>> r0 = r2.f22747a
                    java.lang.Object r0 = r0.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r1 = r0.getValue()
                    java.util.Collection r1 = (java.util.Collection) r1
                    r2.f22748b = r1
                    Uf.e$b r2 = r2.f22749c
                    Uf.D r2 = r2.a(r0)
                    return r2
            }

            @Override // java.util.Iterator
            public final void remove() {
                    r3 = this;
                    java.util.Collection<V> r0 = r3.f22748b
                    if (r0 == 0) goto L6
                    r0 = 1
                    goto L7
                L6:
                    r0 = 0
                L7:
                    java.lang.String r1 = "no calls to next() since the last call to remove()"
                    F3.m.x(r1, r0)
                    java.util.Iterator<java.util.Map$Entry<K, java.util.Collection<V>>> r0 = r3.f22747a
                    r0.remove()
                    Uf.e$b r0 = r3.f22749c
                    java.util.Collection<V> r1 = r3.f22748b
                    int r1 = r1.size()
                    Uf.e r0 = r0.f22745d
                    int r2 = r0.f22743f
                    int r2 = r2 - r1
                    r0.f22743f = r2
                    java.util.Collection<V> r0 = r3.f22748b
                    r0.clear()
                    r0 = 0
                    r3.f22748b = r0
                    return
            }
        }

        public b(Uf.AbstractC2479e r1, java.util.Map<K, java.util.Collection<V>> r2) {
                r0 = this;
                r0.f22745d = r1
                r0.<init>()
                r0.f22744c = r2
                return
        }

        public final Uf.D a(java.util.Map.Entry r2) {
                r1 = this;
                java.lang.Object r0 = r2.getKey()
                java.lang.Object r2 = r2.getValue()
                java.util.Collection r2 = (java.util.Collection) r2
                Uf.e r1 = r1.f22745d
                java.util.Collection r1 = r1.l(r0, r2)
                Uf.D r2 = new Uf.D
                r2.<init>(r0, r1)
                return r2
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
                r3 = this;
                Uf.e r0 = r3.f22745d
                java.util.Map<K, java.util.Collection<V>> r1 = r0.f22742e
                java.util.Map<K, java.util.Collection<V>> r2 = r3.f22744c
                if (r2 != r1) goto Lc
                r0.clear()
                return
            Lc:
                Uf.e$b$b r0 = new Uf.e$b$b
                r0.<init>(r3)
            L11:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L1e
                r0.next()
                r0.remove()
                goto L11
            L1e:
                return
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(java.lang.Object r1) {
                r0 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                r0.getClass()
                boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> La
                return r0
            La:
                r0 = 0
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 == r1) goto Ld
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto Lb
                goto Ld
            Lb:
                r0 = 0
                return r0
            Ld:
                r0 = 1
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final java.lang.Object get(java.lang.Object r3) {
                r2 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r2.f22744c
                r0.getClass()
                r1 = 0
                java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Lb
                goto Lc
            Lb:
                r0 = r1
            Lc:
                java.util.Collection r0 = (java.util.Collection) r0
                if (r0 != 0) goto L11
                return r1
            L11:
                Uf.e r2 = r2.f22745d
                java.util.Collection r2 = r2.l(r3, r0)
                return r2
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
                r0 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                int r0 = r0.hashCode()
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<K> keySet() {
                r0 = this;
                Uf.e r0 = r0.f22745d
                java.util.Set r0 = r0.keySet()
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final java.lang.Object remove(java.lang.Object r4) {
                r3 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r3.f22744c
                java.lang.Object r4 = r0.remove(r4)
                java.util.Collection r4 = (java.util.Collection) r4
                if (r4 != 0) goto Lc
                r3 = 0
                return r3
            Lc:
                Uf.e r3 = r3.f22745d
                java.util.Collection r0 = r3.i()
                r0.addAll(r4)
                int r1 = r4.size()
                int r2 = r3.f22743f
                int r2 = r2 - r1
                r3.f22743f = r2
                r4.clear()
                return r0
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
                r0 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                int r0 = r0.size()
                return r0
        }

        @Override // java.util.AbstractMap
        public final java.lang.String toString() {
                r0 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class c<T> implements java.util.Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> f22750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K f22751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.Collection<V> f22752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.Iterator<V> f22753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2479e f22754e;

        public c(Uf.AbstractC2479e r1) {
                r0 = this;
                r0.<init>()
                r0.f22754e = r1
                java.util.Map<K, java.util.Collection<V>> r1 = r1.f22742e
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
                r0.f22750a = r1
                r1 = 0
                r0.f22751b = r1
                r0.f22752c = r1
                Uf.Q$b r1 = Uf.Q.b.INSTANCE
                r0.f22753d = r1
                return
        }

        public abstract T a(K r1, V r2);

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.util.Collection<V>>> r0 = r1.f22750a
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L13
                java.util.Iterator<V> r1 = r1.f22753d
                boolean r1 = r1.hasNext()
                if (r1 == 0) goto L11
                goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }

        @Override // java.util.Iterator
        public final T next() {
                r2 = this;
                java.util.Iterator<V> r0 = r2.f22753d
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L24
                java.util.Iterator<java.util.Map$Entry<K, java.util.Collection<V>>> r0 = r2.f22750a
                java.lang.Object r0 = r0.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                r2.f22751b = r1
                java.lang.Object r0 = r0.getValue()
                java.util.Collection r0 = (java.util.Collection) r0
                r2.f22752c = r0
                java.util.Iterator r0 = r0.iterator()
                r2.f22753d = r0
            L24:
                K r0 = r2.f22751b
                java.util.Iterator<V> r1 = r2.f22753d
                java.lang.Object r1 = r1.next()
                java.lang.Object r2 = r2.a(r0, r1)
                return r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.util.Iterator<V> r0 = r1.f22753d
                r0.remove()
                java.util.Collection<V> r0 = r1.f22752c
                java.util.Objects.requireNonNull(r0)
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L17
                java.util.Iterator<java.util.Map$Entry<K, java.util.Collection<V>>> r0 = r1.f22750a
                r0.remove()
            L17:
                Uf.e r1 = r1.f22754e
                int r0 = r1.f22743f
                int r0 = r0 + (-1)
                r1.f22743f = r0
                return
        }
    }

    /* JADX INFO: renamed from: Uf.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends Uf.Y.d<K, java.util.Collection<V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2479e f22755b;

        /* JADX INFO: renamed from: Uf.e$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.util.Iterator<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.util.Map.Entry<K, java.util.Collection<V>> f22756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.util.Iterator f22757b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uf.AbstractC2479e.d f22758c;

            public a(Uf.AbstractC2479e.d r1, java.util.Iterator r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f22758c = r1
                    r0.f22757b = r2
                    return
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                    r0 = this;
                    java.util.Iterator r0 = r0.f22757b
                    boolean r0 = r0.hasNext()
                    return r0
            }

            @Override // java.util.Iterator
            public final K next() {
                    r1 = this;
                    java.util.Iterator r0 = r1.f22757b
                    java.lang.Object r0 = r0.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    r1.f22756a = r0
                    java.lang.Object r1 = r0.getKey()
                    return r1
            }

            @Override // java.util.Iterator
            public final void remove() {
                    r4 = this;
                    java.util.Map$Entry<K, java.util.Collection<V>> r0 = r4.f22756a
                    if (r0 == 0) goto L6
                    r0 = 1
                    goto L7
                L6:
                    r0 = 0
                L7:
                    java.lang.String r1 = "no calls to next() since the last call to remove()"
                    F3.m.x(r1, r0)
                    java.util.Map$Entry<K, java.util.Collection<V>> r0 = r4.f22756a
                    java.lang.Object r0 = r0.getValue()
                    java.util.Collection r0 = (java.util.Collection) r0
                    java.util.Iterator r1 = r4.f22757b
                    r1.remove()
                    Uf.e$d r1 = r4.f22758c
                    int r2 = r0.size()
                    Uf.e r1 = r1.f22755b
                    int r3 = r1.f22743f
                    int r3 = r3 - r2
                    r1.f22743f = r3
                    r0.clear()
                    r0 = 0
                    r4.f22756a = r0
                    return
            }
        }

        public d(Uf.AbstractC2479e r1, java.util.Map<K, java.util.Collection<V>> r2) {
                r0 = this;
                r0.f22755b = r1
                r0.<init>(r2)
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r2 = this;
                java.util.Iterator r2 = r2.iterator()
            L4:
                r0 = r2
                Uf.e$d$a r0 = (Uf.AbstractC2479e.d.a) r0
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L14
                r0.next()
                r0.remove()
                goto L4
            L14:
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(java.util.Collection<?> r1) {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                java.util.Set r0 = r0.keySet()
                boolean r0 = r0.containsAll(r1)
                return r0
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 == r1) goto L11
                java.util.Map<K, V> r0 = r0.f22729a
                java.util.Set r0 = r0.keySet()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto Lf
                goto L11
            Lf:
                r0 = 0
                return r0
            L11:
                r0 = 1
                return r0
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                java.util.Set r0 = r0.keySet()
                int r0 = r0.hashCode()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<K> iterator() {
                r2 = this;
                java.util.Map<K, V> r0 = r2.f22729a
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
                Uf.e$d$a r1 = new Uf.e$d$a
                r1.<init>(r2, r0)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r3) {
                r2 = this;
                java.util.Map<K, V> r0 = r2.f22729a
                java.lang.Object r3 = r0.remove(r3)
                java.util.Collection r3 = (java.util.Collection) r3
                r0 = 0
                if (r3 == 0) goto L1a
                int r1 = r3.size()
                r3.clear()
                Uf.e r2 = r2.f22755b
                int r3 = r2.f22743f
                int r3 = r3 - r1
                r2.f22743f = r3
                goto L1b
            L1a:
                r1 = r0
            L1b:
                if (r1 <= 0) goto L1f
                r2 = 1
                return r2
            L1f:
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0239e extends Uf.AbstractC2479e<K, V>.h implements java.util.NavigableMap<K, java.util.Collection<V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Uf.b0 f22759g;

        public C0239e(Uf.b0 r1, java.util.NavigableMap r2) {
                r0 = this;
                r0.f22759g = r1
                r0.<init>(r1, r2)
                return
        }

        @Override // Uf.AbstractC2479e.h
        public final java.util.SortedSet b() {
                r2 = this;
                Uf.e$f r0 = new Uf.e$f
                Uf.b0 r1 = r2.f22759g
                java.util.NavigableMap r2 = r2.h()
                r0.<init>(r1, r2)
                return r0
        }

        @Override // Uf.AbstractC2479e.h
        public final java.util.SortedSet c() {
                r0 = this;
                java.util.SortedSet r0 = super.c()
                java.util.NavigableSet r0 = (java.util.NavigableSet) r0
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> ceilingEntry(K r2) {
                r1 = this;
                java.util.NavigableMap r0 = r1.h()
                java.util.Map$Entry r2 = r0.ceilingEntry(r2)
                if (r2 != 0) goto Lc
                r1 = 0
                return r1
            Lc:
                Uf.D r1 = r1.a(r2)
                return r1
        }

        @Override // java.util.NavigableMap
        public final K ceilingKey(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.h()
                java.lang.Object r0 = r0.ceilingKey(r1)
                return r0
        }

        @Override // Uf.AbstractC2479e.h
        public final /* bridge */ /* synthetic */ java.util.SortedMap d() {
                r0 = this;
                java.util.NavigableMap r0 = r0.h()
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.NavigableSet<K> descendingKeySet() {
                r0 = this;
                java.util.NavigableMap r0 = r0.descendingMap()
                Uf.e$e r0 = (Uf.AbstractC2479e.C0239e) r0
                java.util.SortedSet r0 = super.c()
                java.util.NavigableSet r0 = (java.util.NavigableSet) r0
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.NavigableMap<K, java.util.Collection<V>> descendingMap() {
                r2 = this;
                Uf.e$e r0 = new Uf.e$e
                java.util.NavigableMap r1 = r2.h()
                java.util.NavigableMap r1 = r1.descendingMap()
                Uf.b0 r2 = r2.f22759g
                r0.<init>(r2, r1)
                return r0
        }

        public final Uf.D f(java.util.Iterator r3) {
                r2 = this;
                boolean r0 = r3.hasNext()
                if (r0 != 0) goto L8
                r2 = 0
                return r2
            L8:
                java.lang.Object r0 = r3.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                Uf.b0 r2 = r2.f22759g
                java.util.Collection r2 = r2.i()
                java.lang.Object r1 = r0.getValue()
                java.util.Collection r1 = (java.util.Collection) r1
                r2.addAll(r1)
                r3.remove()
                java.lang.Object r3 = r0.getKey()
                java.util.List r2 = (java.util.List) r2
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                Uf.D r0 = new Uf.D
                r0.<init>(r3, r2)
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> firstEntry() {
                r1 = this;
                java.util.NavigableMap r0 = r1.h()
                java.util.Map$Entry r0 = r0.firstEntry()
                if (r0 != 0) goto Lc
                r1 = 0
                return r1
            Lc:
                Uf.D r1 = r1.a(r0)
                return r1
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> floorEntry(K r2) {
                r1 = this;
                java.util.NavigableMap r0 = r1.h()
                java.util.Map$Entry r2 = r0.floorEntry(r2)
                if (r2 != 0) goto Lc
                r1 = 0
                return r1
            Lc:
                Uf.D r1 = r1.a(r2)
                return r1
        }

        @Override // java.util.NavigableMap
        public final K floorKey(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.h()
                java.lang.Object r0 = r0.floorKey(r1)
                return r0
        }

        public final java.util.NavigableMap<K, java.util.Collection<V>> h() {
                r0 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                java.util.SortedMap r0 = (java.util.SortedMap) r0
                java.util.NavigableMap r0 = (java.util.NavigableMap) r0
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.NavigableMap<K, java.util.Collection<V>> headMap(K r3, boolean r4) {
                r2 = this;
                Uf.e$e r0 = new Uf.e$e
                java.util.NavigableMap r1 = r2.h()
                java.util.NavigableMap r3 = r1.headMap(r3, r4)
                Uf.b0 r2 = r2.f22759g
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.h, java.util.SortedMap, java.util.NavigableMap
        public final java.util.SortedMap headMap(java.lang.Object r2) {
                r1 = this;
                r0 = 0
                java.util.NavigableMap r1 = r1.headMap(r2, r0)
                return r1
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> higherEntry(K r2) {
                r1 = this;
                java.util.NavigableMap r0 = r1.h()
                java.util.Map$Entry r2 = r0.higherEntry(r2)
                if (r2 != 0) goto Lc
                r1 = 0
                return r1
            Lc:
                Uf.D r1 = r1.a(r2)
                return r1
        }

        @Override // java.util.NavigableMap
        public final K higherKey(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.h()
                java.lang.Object r0 = r0.higherKey(r1)
                return r0
        }

        @Override // Uf.AbstractC2479e.h, Uf.AbstractC2479e.b, java.util.AbstractMap, java.util.Map
        public final java.util.Set keySet() {
                r0 = this;
                java.util.SortedSet r0 = super.c()
                java.util.NavigableSet r0 = (java.util.NavigableSet) r0
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> lastEntry() {
                r1 = this;
                java.util.NavigableMap r0 = r1.h()
                java.util.Map$Entry r0 = r0.lastEntry()
                if (r0 != 0) goto Lc
                r1 = 0
                return r1
            Lc:
                Uf.D r1 = r1.a(r0)
                return r1
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> lowerEntry(K r2) {
                r1 = this;
                java.util.NavigableMap r0 = r1.h()
                java.util.Map$Entry r2 = r0.lowerEntry(r2)
                if (r2 != 0) goto Lc
                r1 = 0
                return r1
            Lc:
                Uf.D r1 = r1.a(r2)
                return r1
        }

        @Override // java.util.NavigableMap
        public final K lowerKey(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.h()
                java.lang.Object r0 = r0.lowerKey(r1)
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.NavigableSet<K> navigableKeySet() {
                r0 = this;
                java.util.SortedSet r0 = super.c()
                java.util.NavigableSet r0 = (java.util.NavigableSet) r0
                return r0
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> pollFirstEntry() {
                r1 = this;
                java.util.Set r0 = r1.entrySet()
                Uf.e$b$a r0 = (Uf.AbstractC2479e.b.a) r0
                java.util.Iterator r0 = r0.iterator()
                Uf.D r1 = r1.f(r0)
                return r1
        }

        @Override // java.util.NavigableMap
        public final java.util.Map.Entry<K, java.util.Collection<V>> pollLastEntry() {
                r1 = this;
                java.util.NavigableMap r0 = r1.descendingMap()
                Uf.Y$g r0 = (Uf.Y.g) r0
                java.util.Set r0 = r0.entrySet()
                Uf.e$b$a r0 = (Uf.AbstractC2479e.b.a) r0
                java.util.Iterator r0 = r0.iterator()
                Uf.D r1 = r1.f(r0)
                return r1
        }

        @Override // java.util.NavigableMap
        public final java.util.NavigableMap<K, java.util.Collection<V>> subMap(K r3, boolean r4, K r5, boolean r6) {
                r2 = this;
                Uf.e$e r0 = new Uf.e$e
                java.util.NavigableMap r1 = r2.h()
                java.util.NavigableMap r3 = r1.subMap(r3, r4, r5, r6)
                Uf.b0 r2 = r2.f22759g
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.h, java.util.SortedMap, java.util.NavigableMap
        public final java.util.SortedMap subMap(java.lang.Object r3, java.lang.Object r4) {
                r2 = this;
                r0 = 1
                r1 = 0
                java.util.NavigableMap r2 = r2.subMap(r3, r0, r4, r1)
                return r2
        }

        @Override // java.util.NavigableMap
        public final java.util.NavigableMap<K, java.util.Collection<V>> tailMap(K r3, boolean r4) {
                r2 = this;
                Uf.e$e r0 = new Uf.e$e
                java.util.NavigableMap r1 = r2.h()
                java.util.NavigableMap r3 = r1.tailMap(r3, r4)
                Uf.b0 r2 = r2.f22759g
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.h, java.util.SortedMap, java.util.NavigableMap
        public final java.util.SortedMap tailMap(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                java.util.NavigableMap r1 = r1.tailMap(r2, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: Uf.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends Uf.AbstractC2479e<K, V>.i implements java.util.NavigableSet<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.b0 f22760d;

        public f(Uf.b0 r1, java.util.NavigableMap r2) {
                r0 = this;
                r0.f22760d = r1
                r0.<init>(r1, r2)
                return
        }

        @Override // java.util.NavigableSet
        public final K ceiling(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.e()
                java.lang.Object r0 = r0.ceilingKey(r1)
                return r0
        }

        @Override // Uf.AbstractC2479e.i
        public final /* bridge */ /* synthetic */ java.util.SortedMap d() {
                r0 = this;
                java.util.NavigableMap r0 = r0.e()
                return r0
        }

        @Override // java.util.NavigableSet
        public final java.util.Iterator<K> descendingIterator() {
                r0 = this;
                java.util.NavigableSet r0 = r0.descendingSet()
                Uf.e$d r0 = (Uf.AbstractC2479e.d) r0
                java.util.Iterator r0 = r0.iterator()
                return r0
        }

        @Override // java.util.NavigableSet
        public final java.util.NavigableSet<K> descendingSet() {
                r2 = this;
                Uf.e$f r0 = new Uf.e$f
                java.util.NavigableMap r1 = r2.e()
                java.util.NavigableMap r1 = r1.descendingMap()
                Uf.b0 r2 = r2.f22760d
                r0.<init>(r2, r1)
                return r0
        }

        public final java.util.NavigableMap<K, java.util.Collection<V>> e() {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                java.util.SortedMap r0 = (java.util.SortedMap) r0
                java.util.NavigableMap r0 = (java.util.NavigableMap) r0
                return r0
        }

        @Override // java.util.NavigableSet
        public final K floor(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.e()
                java.lang.Object r0 = r0.floorKey(r1)
                return r0
        }

        @Override // java.util.NavigableSet
        public final java.util.NavigableSet<K> headSet(K r3, boolean r4) {
                r2 = this;
                Uf.e$f r0 = new Uf.e$f
                java.util.NavigableMap r1 = r2.e()
                java.util.NavigableMap r3 = r1.headMap(r3, r4)
                Uf.b0 r2 = r2.f22760d
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.i, java.util.SortedSet, java.util.NavigableSet
        public final java.util.SortedSet headSet(java.lang.Object r2) {
                r1 = this;
                r0 = 0
                java.util.NavigableSet r1 = r1.headSet(r2, r0)
                return r1
        }

        @Override // java.util.NavigableSet
        public final K higher(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.e()
                java.lang.Object r0 = r0.higherKey(r1)
                return r0
        }

        @Override // java.util.NavigableSet
        public final K lower(K r1) {
                r0 = this;
                java.util.NavigableMap r0 = r0.e()
                java.lang.Object r0 = r0.lowerKey(r1)
                return r0
        }

        @Override // java.util.NavigableSet
        public final K pollFirst() {
                r1 = this;
                java.util.Iterator r1 = r1.iterator()
                Uf.e$d$a r1 = (Uf.AbstractC2479e.d.a) r1
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L14
                java.lang.Object r0 = r1.next()
                r1.remove()
                return r0
            L14:
                r1 = 0
                return r1
        }

        @Override // java.util.NavigableSet
        public final K pollLast() {
                r1 = this;
                java.util.Iterator r1 = r1.descendingIterator()
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L12
                java.lang.Object r0 = r1.next()
                r1.remove()
                return r0
            L12:
                r1 = 0
                return r1
        }

        @Override // java.util.NavigableSet
        public final java.util.NavigableSet<K> subSet(K r3, boolean r4, K r5, boolean r6) {
                r2 = this;
                Uf.e$f r0 = new Uf.e$f
                java.util.NavigableMap r1 = r2.e()
                java.util.NavigableMap r3 = r1.subMap(r3, r4, r5, r6)
                Uf.b0 r2 = r2.f22760d
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.i, java.util.SortedSet, java.util.NavigableSet
        public final java.util.SortedSet subSet(java.lang.Object r3, java.lang.Object r4) {
                r2 = this;
                r0 = 1
                r1 = 0
                java.util.NavigableSet r2 = r2.subSet(r3, r0, r4, r1)
                return r2
        }

        @Override // java.util.NavigableSet
        public final java.util.NavigableSet<K> tailSet(K r3, boolean r4) {
                r2 = this;
                Uf.e$f r0 = new Uf.e$f
                java.util.NavigableMap r1 = r2.e()
                java.util.NavigableMap r3 = r1.tailMap(r3, r4)
                Uf.b0 r2 = r2.f22760d
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.i, java.util.SortedSet, java.util.NavigableSet
        public final java.util.SortedSet tailSet(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                java.util.NavigableSet r1 = r1.tailSet(r2, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: Uf.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends Uf.AbstractC2479e<K, V>.k implements java.util.RandomAccess {
    }

    /* JADX INFO: renamed from: Uf.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h extends Uf.AbstractC2479e<K, V>.b implements java.util.SortedMap<K, java.util.Collection<V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.SortedSet<K> f22761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Uf.b0 f22762f;

        public h(Uf.b0 r1, java.util.SortedMap r2) {
                r0 = this;
                r0.f22762f = r1
                r0.<init>(r1, r2)
                return
        }

        public java.util.SortedSet<K> b() {
                r2 = this;
                Uf.e$i r0 = new Uf.e$i
                Uf.b0 r1 = r2.f22762f
                java.util.SortedMap r2 = r2.d()
                r0.<init>(r1, r2)
                return r0
        }

        public java.util.SortedSet<K> c() {
                r1 = this;
                java.util.SortedSet<K> r0 = r1.f22761e
                if (r0 != 0) goto La
                java.util.SortedSet r0 = r1.b()
                r1.f22761e = r0
            La:
                return r0
        }

        @Override // java.util.SortedMap
        public final java.util.Comparator<? super K> comparator() {
                r0 = this;
                java.util.SortedMap r0 = r0.d()
                java.util.Comparator r0 = r0.comparator()
                return r0
        }

        public java.util.SortedMap<K, java.util.Collection<V>> d() {
                r0 = this;
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22744c
                java.util.SortedMap r0 = (java.util.SortedMap) r0
                return r0
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
                r0 = this;
                java.util.SortedMap r0 = r0.d()
                java.lang.Object r0 = r0.firstKey()
                return r0
        }

        public java.util.SortedMap<K, java.util.Collection<V>> headMap(K r3) {
                r2 = this;
                Uf.e$h r0 = new Uf.e$h
                java.util.SortedMap r1 = r2.d()
                java.util.SortedMap r3 = r1.headMap(r3)
                Uf.b0 r2 = r2.f22762f
                r0.<init>(r2, r3)
                return r0
        }

        @Override // Uf.AbstractC2479e.b, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ java.util.Set keySet() {
                r0 = this;
                java.util.SortedSet r0 = r0.c()
                return r0
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
                r0 = this;
                java.util.SortedMap r0 = r0.d()
                java.lang.Object r0 = r0.lastKey()
                return r0
        }

        public java.util.SortedMap<K, java.util.Collection<V>> subMap(K r3, K r4) {
                r2 = this;
                Uf.e$h r0 = new Uf.e$h
                java.util.SortedMap r1 = r2.d()
                java.util.SortedMap r3 = r1.subMap(r3, r4)
                Uf.b0 r2 = r2.f22762f
                r0.<init>(r2, r3)
                return r0
        }

        public java.util.SortedMap<K, java.util.Collection<V>> tailMap(K r3) {
                r2 = this;
                Uf.e$h r0 = new Uf.e$h
                java.util.SortedMap r1 = r2.d()
                java.util.SortedMap r3 = r1.tailMap(r3)
                Uf.b0 r2 = r2.f22762f
                r0.<init>(r2, r3)
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i extends Uf.AbstractC2479e<K, V>.d implements java.util.SortedSet<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Uf.b0 f22763c;

        public i(Uf.b0 r1, java.util.SortedMap r2) {
                r0 = this;
                r0.f22763c = r1
                r0.<init>(r1, r2)
                return
        }

        @Override // java.util.SortedSet
        public final java.util.Comparator<? super K> comparator() {
                r0 = this;
                java.util.SortedMap r0 = r0.d()
                java.util.Comparator r0 = r0.comparator()
                return r0
        }

        public java.util.SortedMap<K, java.util.Collection<V>> d() {
                r0 = this;
                java.util.Map<K, V> r0 = r0.f22729a
                java.util.SortedMap r0 = (java.util.SortedMap) r0
                return r0
        }

        @Override // java.util.SortedSet
        public final K first() {
                r0 = this;
                java.util.SortedMap r0 = r0.d()
                java.lang.Object r0 = r0.firstKey()
                return r0
        }

        public java.util.SortedSet<K> headSet(K r3) {
                r2 = this;
                Uf.e$i r0 = new Uf.e$i
                java.util.SortedMap r1 = r2.d()
                java.util.SortedMap r3 = r1.headMap(r3)
                Uf.b0 r2 = r2.f22763c
                r0.<init>(r2, r3)
                return r0
        }

        @Override // java.util.SortedSet
        public final K last() {
                r0 = this;
                java.util.SortedMap r0 = r0.d()
                java.lang.Object r0 = r0.lastKey()
                return r0
        }

        public java.util.SortedSet<K> subSet(K r3, K r4) {
                r2 = this;
                Uf.e$i r0 = new Uf.e$i
                java.util.SortedMap r1 = r2.d()
                java.util.SortedMap r3 = r1.subMap(r3, r4)
                Uf.b0 r2 = r2.f22763c
                r0.<init>(r2, r3)
                return r0
        }

        public java.util.SortedSet<K> tailSet(K r3) {
                r2 = this;
                Uf.e$i r0 = new Uf.e$i
                java.util.SortedMap r1 = r2.d()
                java.util.SortedMap r3 = r1.tailMap(r3)
                Uf.b0 r2 = r2.f22763c
                r0.<init>(r2, r3)
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends java.util.AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Collection<V> f22765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uf.AbstractC2479e.k f22766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.Collection<V> f22767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2479e f22768e;

        /* JADX INFO: renamed from: Uf.e$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.util.Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.util.Iterator<V> f22769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.Collection<V> f22770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uf.AbstractC2479e.j f22771c;

            public a(Uf.AbstractC2479e.j r2) {
                    r1 = this;
                    r1.<init>()
                    r1.f22771c = r2
                    java.util.Collection<V> r2 = r2.f22765b
                    r1.f22770b = r2
                    boolean r0 = r2 instanceof java.util.List
                    if (r0 == 0) goto L14
                    java.util.List r2 = (java.util.List) r2
                    java.util.ListIterator r2 = r2.listIterator()
                    goto L18
                L14:
                    java.util.Iterator r2 = r2.iterator()
                L18:
                    r1.f22769a = r2
                    return
            }

            public a(Uf.AbstractC2479e.k r1, java.util.ListIterator r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f22771c = r1
                    java.util.Collection<V> r1 = r1.f22765b
                    r0.f22770b = r1
                    r0.f22769a = r2
                    return
            }

            public final void a() {
                    r1 = this;
                    Uf.e$j r0 = r1.f22771c
                    r0.e()
                    java.util.Collection<V> r0 = r0.f22765b
                    java.util.Collection<V> r1 = r1.f22770b
                    if (r0 != r1) goto Lc
                    return
                Lc:
                    java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                    r1.<init>()
                    throw r1
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                    r0 = this;
                    r0.a()
                    java.util.Iterator<V> r0 = r0.f22769a
                    boolean r0 = r0.hasNext()
                    return r0
            }

            @Override // java.util.Iterator
            public final V next() {
                    r0 = this;
                    r0.a()
                    java.util.Iterator<V> r0 = r0.f22769a
                    java.lang.Object r0 = r0.next()
                    return r0
            }

            @Override // java.util.Iterator
            public final void remove() {
                    r2 = this;
                    java.util.Iterator<V> r0 = r2.f22769a
                    r0.remove()
                    Uf.e$j r2 = r2.f22771c
                    Uf.e r0 = r2.f22768e
                    int r1 = r0.f22743f
                    int r1 = r1 + (-1)
                    r0.f22743f = r1
                    r2.f()
                    return
            }
        }

        public j(Uf.AbstractC2479e r1, java.lang.Object r2, java.util.Collection r3, Uf.AbstractC2479e.k r4) {
                r0 = this;
                r0.f22768e = r1
                r0.<init>()
                r0.f22764a = r2
                r0.f22765b = r3
                r0.f22766c = r4
                if (r4 != 0) goto Lf
                r1 = 0
                goto L11
            Lf:
                java.util.Collection<V> r1 = r4.f22765b
            L11:
                r0.f22767d = r1
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V r4) {
                r3 = this;
                r3.e()
                java.util.Collection<V> r0 = r3.f22765b
                boolean r0 = r0.isEmpty()
                java.util.Collection<V> r1 = r3.f22765b
                boolean r4 = r1.add(r4)
                if (r4 == 0) goto L1e
                Uf.e r1 = r3.f22768e
                int r2 = r1.f22743f
                int r2 = r2 + 1
                r1.f22743f = r2
                if (r0 == 0) goto L1e
                r3.d()
            L1e:
                return r4
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean addAll(java.util.Collection<? extends V> r5) {
                r4 = this;
                boolean r0 = r5.isEmpty()
                if (r0 == 0) goto L8
                r4 = 0
                return r4
            L8:
                int r0 = r4.size()
                java.util.Collection<V> r1 = r4.f22765b
                boolean r5 = r1.addAll(r5)
                if (r5 == 0) goto L27
                java.util.Collection<V> r1 = r4.f22765b
                int r1 = r1.size()
                int r1 = r1 - r0
                Uf.e r2 = r4.f22768e
                int r3 = r2.f22743f
                int r3 = r3 + r1
                r2.f22743f = r3
                if (r0 != 0) goto L27
                r4.d()
            L27:
                return r5
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
                r3 = this;
                int r0 = r3.size()
                if (r0 != 0) goto L7
                return
            L7:
                java.util.Collection<V> r1 = r3.f22765b
                r1.clear()
                Uf.e r1 = r3.f22768e
                int r2 = r1.f22743f
                int r2 = r2 - r0
                r1.f22743f = r2
                r3.f()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                boolean r0 = r0.contains(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r1) {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                boolean r0 = r0.containsAll(r1)
                return r0
        }

        public final void d() {
                r2 = this;
                Uf.e$k r0 = r2.f22766c
                if (r0 == 0) goto L8
                r0.d()
                return
            L8:
                Uf.e r0 = r2.f22768e
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22742e
                K r1 = r2.f22764a
                java.util.Collection<V> r2 = r2.f22765b
                r0.put(r1, r2)
                return
        }

        public final void e() {
                r2 = this;
                Uf.e$k r0 = r2.f22766c
                if (r0 == 0) goto L14
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                java.util.Collection<V> r2 = r2.f22767d
                if (r0 != r2) goto Le
                goto L2c
            Le:
                java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
                r2.<init>()
                throw r2
            L14:
                java.util.Collection<V> r0 = r2.f22765b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2c
                Uf.e r0 = r2.f22768e
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22742e
                K r1 = r2.f22764a
                java.lang.Object r0 = r0.get(r1)
                java.util.Collection r0 = (java.util.Collection) r0
                if (r0 == 0) goto L2c
                r2.f22765b = r0
            L2c:
                return
        }

        @Override // java.util.Collection
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r1 != r0) goto L4
                r0 = 1
                return r0
            L4:
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                boolean r0 = r0.equals(r1)
                return r0
        }

        public final void f() {
                r1 = this;
                Uf.e$k r0 = r1.f22766c
                if (r0 == 0) goto L8
                r0.f()
                return
            L8:
                java.util.Collection<V> r0 = r1.f22765b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L19
                Uf.e r0 = r1.f22768e
                java.util.Map<K, java.util.Collection<V>> r0 = r0.f22742e
                K r1 = r1.f22764a
                r0.remove(r1)
            L19:
                return
        }

        @Override // java.util.Collection
        public final int hashCode() {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                int r0 = r0.hashCode()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<V> iterator() {
                r1 = this;
                r1.e()
                Uf.e$j$a r0 = new Uf.e$j$a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(java.lang.Object r3) {
                r2 = this;
                r2.e()
                java.util.Collection<V> r0 = r2.f22765b
                boolean r3 = r0.remove(r3)
                if (r3 == 0) goto L16
                Uf.e r0 = r2.f22768e
                int r1 = r0.f22743f
                int r1 = r1 + (-1)
                r0.f22743f = r1
                r2.f()
            L16:
                return r3
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(java.util.Collection<?> r4) {
                r3 = this;
                boolean r0 = r4.isEmpty()
                if (r0 == 0) goto L8
                r3 = 0
                return r3
            L8:
                int r0 = r3.size()
                java.util.Collection<V> r1 = r3.f22765b
                boolean r4 = r1.removeAll(r4)
                if (r4 == 0) goto L25
                java.util.Collection<V> r1 = r3.f22765b
                int r1 = r1.size()
                int r1 = r1 - r0
                Uf.e r0 = r3.f22768e
                int r2 = r0.f22743f
                int r2 = r2 + r1
                r0.f22743f = r2
                r3.f()
            L25:
                return r4
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r4) {
                r3 = this;
                r4.getClass()
                int r0 = r3.size()
                java.util.Collection<V> r1 = r3.f22765b
                boolean r4 = r1.retainAll(r4)
                if (r4 == 0) goto L20
                java.util.Collection<V> r1 = r3.f22765b
                int r1 = r1.size()
                int r1 = r1 - r0
                Uf.e r0 = r3.f22768e
                int r2 = r0.f22743f
                int r2 = r2 + r1
                r0.f22743f = r2
                r3.f()
            L20:
                return r4
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                int r0 = r0.size()
                return r0
        }

        @Override // java.util.AbstractCollection
        public final java.lang.String toString() {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public class k extends Uf.AbstractC2479e<K, V>.j implements java.util.List<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2479e f22772f;

        /* JADX INFO: renamed from: Uf.e$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends Uf.AbstractC2479e<K, V>.j.a implements java.util.ListIterator<V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Uf.AbstractC2479e.k f22773d;

            public a(Uf.AbstractC2479e.k r1) {
                    r0 = this;
                    r0.f22773d = r1
                    r0.<init>(r1)
                    return
            }

            public a(Uf.AbstractC2479e.k r2, int r3) {
                    r1 = this;
                    r1.f22773d = r2
                    java.util.Collection<V> r0 = r2.f22765b
                    java.util.List r0 = (java.util.List) r0
                    java.util.ListIterator r3 = r0.listIterator(r3)
                    r1.<init>(r2, r3)
                    return
            }

            @Override // java.util.ListIterator
            public final void add(V r3) {
                    r2 = this;
                    Uf.e$k r0 = r2.f22773d
                    boolean r1 = r0.isEmpty()
                    java.util.ListIterator r2 = r2.b()
                    r2.add(r3)
                    Uf.e r2 = r0.f22772f
                    int r3 = r2.f22743f
                    int r3 = r3 + 1
                    r2.f22743f = r3
                    if (r1 == 0) goto L1a
                    r0.d()
                L1a:
                    return
            }

            public final java.util.ListIterator<V> b() {
                    r0 = this;
                    r0.a()
                    java.util.Iterator<V> r0 = r0.f22769a
                    java.util.ListIterator r0 = (java.util.ListIterator) r0
                    return r0
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                    r0 = this;
                    java.util.ListIterator r0 = r0.b()
                    boolean r0 = r0.hasPrevious()
                    return r0
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                    r0 = this;
                    java.util.ListIterator r0 = r0.b()
                    int r0 = r0.nextIndex()
                    return r0
            }

            @Override // java.util.ListIterator
            public final V previous() {
                    r0 = this;
                    java.util.ListIterator r0 = r0.b()
                    java.lang.Object r0 = r0.previous()
                    return r0
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                    r0 = this;
                    java.util.ListIterator r0 = r0.b()
                    int r0 = r0.previousIndex()
                    return r0
            }

            @Override // java.util.ListIterator
            public final void set(V r1) {
                    r0 = this;
                    java.util.ListIterator r0 = r0.b()
                    r0.set(r1)
                    return
            }
        }

        public k(Uf.AbstractC2479e r1, java.lang.Object r2, java.util.List r3, Uf.AbstractC2479e.k r4) {
                r0 = this;
                r0.f22772f = r1
                r0.<init>(r1, r2, r3, r4)
                return
        }

        @Override // java.util.List
        public final void add(int r3, V r4) {
                r2 = this;
                r2.e()
                java.util.Collection<V> r0 = r2.f22765b
                boolean r0 = r0.isEmpty()
                java.util.Collection<V> r1 = r2.f22765b
                java.util.List r1 = (java.util.List) r1
                r1.add(r3, r4)
                Uf.e r3 = r2.f22772f
                int r4 = r3.f22743f
                int r4 = r4 + 1
                r3.f22743f = r4
                if (r0 == 0) goto L1d
                r2.d()
            L1d:
                return
        }

        @Override // java.util.List
        public final boolean addAll(int r4, java.util.Collection<? extends V> r5) {
                r3 = this;
                boolean r0 = r5.isEmpty()
                if (r0 == 0) goto L8
                r3 = 0
                return r3
            L8:
                int r0 = r3.size()
                java.util.Collection<V> r1 = r3.f22765b
                java.util.List r1 = (java.util.List) r1
                boolean r4 = r1.addAll(r4, r5)
                if (r4 == 0) goto L29
                java.util.Collection<V> r5 = r3.f22765b
                int r5 = r5.size()
                int r5 = r5 - r0
                Uf.e r1 = r3.f22772f
                int r2 = r1.f22743f
                int r2 = r2 + r5
                r1.f22743f = r2
                if (r0 != 0) goto L29
                r3.d()
            L29:
                return r4
        }

        @Override // java.util.List
        public final V get(int r1) {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // java.util.List
        public final int indexOf(java.lang.Object r1) {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                java.util.List r0 = (java.util.List) r0
                int r0 = r0.indexOf(r1)
                return r0
        }

        @Override // java.util.List
        public final int lastIndexOf(java.lang.Object r1) {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                java.util.List r0 = (java.util.List) r0
                int r0 = r0.lastIndexOf(r1)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<V> listIterator() {
                r1 = this;
                r1.e()
                Uf.e$k$a r0 = new Uf.e$k$a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.List
        public final java.util.ListIterator<V> listIterator(int r2) {
                r1 = this;
                r1.e()
                Uf.e$k$a r0 = new Uf.e$k$a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // java.util.List
        public final V remove(int r3) {
                r2 = this;
                r2.e()
                java.util.Collection<V> r0 = r2.f22765b
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r3 = r0.remove(r3)
                Uf.e r0 = r2.f22772f
                int r1 = r0.f22743f
                int r1 = r1 + (-1)
                r0.f22743f = r1
                r2.f()
                return r3
        }

        @Override // java.util.List
        public final V set(int r1, V r2) {
                r0 = this;
                r0.e()
                java.util.Collection<V> r0 = r0.f22765b
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r0 = r0.set(r1, r2)
                return r0
        }

        @Override // java.util.List
        public final java.util.List<V> subList(int r3, int r4) {
                r2 = this;
                r2.e()
                java.util.Collection<V> r0 = r2.f22765b
                java.util.List r0 = (java.util.List) r0
                java.util.List r3 = r0.subList(r3, r4)
                Uf.e$k r4 = r2.f22766c
                if (r4 != 0) goto L10
                r4 = r2
            L10:
                Uf.e r0 = r2.f22772f
                r0.getClass()
                boolean r1 = r3 instanceof java.util.RandomAccess
                K r2 = r2.f22764a
                if (r1 == 0) goto L21
                Uf.e$g r1 = new Uf.e$g
                r1.<init>(r0, r2, r3, r4)
                return r1
            L21:
                Uf.e$k r1 = new Uf.e$k
                r1.<init>(r0, r2, r3, r4)
                return r1
        }
    }

    /* JADX INFO: renamed from: Uf.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public class l extends Uf.AbstractC2479e<K, V>.j implements java.util.Set<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Uf.AbstractC2486l f22774f;

        public l(Uf.AbstractC2486l r2, java.lang.Object r3, java.util.Set r4) {
                r1 = this;
                r1.f22774f = r2
                r0 = 0
                r1.<init>(r2, r3, r4, r0)
                return
        }

        @Override // Uf.AbstractC2479e.j, java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r4) {
                r3 = this;
                boolean r0 = r4.isEmpty()
                if (r0 == 0) goto L8
                r3 = 0
                return r3
            L8:
                int r0 = r3.size()
                java.util.Collection<V> r1 = r3.f22765b
                java.util.Set r1 = (java.util.Set) r1
                boolean r4 = Uf.v0.e(r1, r4)
                if (r4 == 0) goto L27
                java.util.Collection<V> r1 = r3.f22765b
                int r1 = r1.size()
                Uf.l r2 = r3.f22774f
                int r1 = r1 - r0
                int r0 = r2.f22743f
                int r0 = r0 + r1
                r2.f22743f = r0
                r3.f()
            L27:
                return r4
        }
    }

    public AbstractC2479e(java.util.Map<K, java.util.Collection<V>> r2) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2.isEmpty()
            F3.m.n(r0)
            r1.f22742e = r2
            return
    }

    @Override // Uf.Z
    public final void clear() {
            r2 = this;
            java.util.Map<K, java.util.Collection<V>> r0 = r2.f22742e
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            java.util.Collection r1 = (java.util.Collection) r1
            r1.clear()
            goto La
        L1a:
            java.util.Map<K, java.util.Collection<V>> r0 = r2.f22742e
            r0.clear()
            r0 = 0
            r2.f22743f = r0
            return
    }

    @Override // Uf.AbstractC2484j
    public java.util.Map<K, java.util.Collection<V>> e() {
            r2 = this;
            Uf.e$b r0 = new Uf.e$b
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Collection<java.util.Map.Entry<K, V>> f() {
            r1 = this;
            boolean r0 = r1 instanceof Uf.s0
            if (r0 == 0) goto La
            Uf.j$b r0 = new Uf.j$b
            r0.<init>(r1)
            return r0
        La:
            Uf.j$a r0 = new Uf.j$a
            r0.<init>(r1)
            return r0
    }

    @Override // Uf.AbstractC2484j
    public java.util.Set<K> g() {
            r2 = this;
            Uf.e$d r0 = new Uf.e$d
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Uf.Z
    public java.util.Collection<V> get(K r2) {
            r1 = this;
            java.util.Map<K, java.util.Collection<V>> r0 = r1.f22742e
            java.lang.Object r0 = r0.get(r2)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 != 0) goto Le
            java.util.Collection r0 = r1.i()
        Le:
            java.util.Collection r1 = r1.l(r2, r0)
            return r1
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Iterator<java.util.Map.Entry<K, V>> h() {
            r1 = this;
            Uf.e$a r0 = new Uf.e$a
            r0.<init>(r1)
            return r0
    }

    public abstract java.util.Collection<V> i();

    public boolean j(K r3, V r4) {
            r2 = this;
            java.util.Map<K, java.util.Collection<V>> r0 = r2.f22742e
            java.lang.Object r0 = r0.get(r3)
            java.util.Collection r0 = (java.util.Collection) r0
            r1 = 1
            if (r0 != 0) goto L28
            java.util.Collection r0 = r2.i()
            boolean r4 = r0.add(r4)
            if (r4 == 0) goto L20
            int r4 = r2.f22743f
            int r4 = r4 + r1
            r2.f22743f = r4
            java.util.Map<K, java.util.Collection<V>> r2 = r2.f22742e
            r2.put(r3, r0)
            return r1
        L20:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            java.lang.String r3 = "New Collection violated the Collection spec"
            r2.<init>(r3)
            throw r2
        L28:
            boolean r3 = r0.add(r4)
            if (r3 == 0) goto L34
            int r3 = r2.f22743f
            int r3 = r3 + r1
            r2.f22743f = r3
            return r1
        L34:
            r2 = 0
            return r2
    }

    public final void k(java.util.Map<K, java.util.Collection<V>> r3) {
            r2 = this;
            r2.f22742e = r3
            r0 = 0
            r2.f22743f = r0
            java.util.Collection r3 = r3.values()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.next()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r1 = r0.isEmpty()
            r1 = r1 ^ 1
            F3.m.n(r1)
            int r1 = r2.f22743f
            int r0 = r0.size()
            int r0 = r0 + r1
            r2.f22743f = r0
            goto Ld
        L2c:
            return
    }

    public abstract java.util.Collection<V> l(K r1, java.util.Collection<V> r2);

    @Override // Uf.Z
    public final int size() {
            r0 = this;
            int r0 = r0.f22743f
            return r0
    }
}
