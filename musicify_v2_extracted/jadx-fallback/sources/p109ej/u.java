package p109ej;

import java.lang.Comparable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class u<K extends java.lang.Comparable<K>, V> extends java.util.AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f57420f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<p109ej.u<K, V>.b> f57422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Map<K, V> f57423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile p109ej.u<K, V>.d f57425e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ej.u.a.C0678a f57426a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ej.u.a.b f57427b = null;

        /* JADX INFO: renamed from: ej.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0678a implements java.util.Iterator<java.lang.Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            @Override // java.util.Iterator
            public final java.lang.Object next() {
                    r0 = this;
                    java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                    r0.<init>()
                    throw r0
            }

            @Override // java.util.Iterator
            public final void remove() {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    r0.<init>()
                    throw r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b implements java.lang.Iterable<java.lang.Object> {
            @Override // java.lang.Iterable
            public final java.util.Iterator<java.lang.Object> iterator() {
                    r0 = this;
                    ej.u$a$a r0 = ej.u.a.f57426a
                    return r0
            }
        }

        static {
                ej.u$a$a r0 = new ej.u$a$a
                r0.<init>()
                ej.u.a.f57426a = r0
                ej.u$a$b r0 = new ej.u$a$b
                r0.<init>()
                ej.u.a.f57427b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Comparable<p109ej.u<K, V>.b>, java.util.Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f57428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f57429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p109ej.u f57430c;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public b(p109ej.u r1, K r2, V r3) {
                r0 = this;
                r0.<init>()
                r0.f57430c = r1
                r0.f57428a = r2
                r0.f57429b = r3
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Object r1) {
                r0 = this;
                ej.u$b r1 = (ej.u.b) r1
                K extends java.lang.Comparable<K> r1 = r1.f57428a
                K extends java.lang.Comparable<K> r0 = r0.f57428a
                int r0 = r0.compareTo(r1)
                return r0
        }

        @Override // java.util.Map.Entry
        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                goto L34
            L4:
                boolean r1 = r5 instanceof java.util.Map.Entry
                r2 = 0
                if (r1 != 0) goto La
                goto L35
            La:
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r1 = r5.getKey()
                K extends java.lang.Comparable<K> r3 = r4.f57428a
                if (r3 != 0) goto L1a
                if (r1 != 0) goto L18
                r1 = r0
                goto L1e
            L18:
                r1 = r2
                goto L1e
            L1a:
                boolean r1 = r3.equals(r1)
            L1e:
                if (r1 == 0) goto L35
                V r4 = r4.f57429b
                java.lang.Object r5 = r5.getValue()
                if (r4 != 0) goto L2e
                if (r5 != 0) goto L2c
                r4 = r0
                goto L32
            L2c:
                r4 = r2
                goto L32
            L2e:
                boolean r4 = r4.equals(r5)
            L32:
                if (r4 == 0) goto L35
            L34:
                return r0
            L35:
                return r2
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object getKey() {
                r0 = this;
                K extends java.lang.Comparable<K> r0 = r0.f57428a
                return r0
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
                r0 = this;
                V r0 = r0.f57429b
                return r0
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
                r2 = this;
                r0 = 0
                K extends java.lang.Comparable<K> r1 = r2.f57428a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                V r2 = r2.f57429b
                if (r2 != 0) goto L10
                goto L14
            L10:
                int r0 = r2.hashCode()
            L14:
                r2 = r1 ^ r0
                return r2
        }

        @Override // java.util.Map.Entry
        public final V setValue(V r2) {
                r1 = this;
                int r0 = p109ej.u.f57420f
                ej.u r0 = r1.f57430c
                r0.b()
                V r0 = r1.f57429b
                r1.f57429b = r2
                return r0
        }

        public final java.lang.String toString() {
                r4 = this;
                K extends java.lang.Comparable<K> r0 = r4.f57428a
                java.lang.String r0 = java.lang.String.valueOf(r0)
                V r4 = r4.f57429b
                java.lang.String r4 = java.lang.String.valueOf(r4)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                int r2 = r0.length()
                int r2 = r2 + 1
                int r3 = r4.length()
                int r3 = r3 + r2
                r1.<init>(r3)
                java.lang.String r2 = "="
                java.lang.String r4 = F9.k.c(r1, r0, r2, r4)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.util.Iterator<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f57432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.Iterator<java.util.Map.Entry<K, V>> f57433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p109ej.u f57434d;

        public c(p109ej.u r1) {
                r0 = this;
                r0.<init>()
                r0.f57434d = r1
                r1 = -1
                r0.f57431a = r1
                return
        }

        public final java.util.Iterator<java.util.Map.Entry<K, V>> a() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> r0 = r1.f57433c
                if (r0 != 0) goto L12
                ej.u r0 = r1.f57434d
                java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r0.f57423c
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
                r1.f57433c = r0
            L12:
                java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> r1 = r1.f57433c
                return r1
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r3 = this;
                int r0 = r3.f57431a
                r1 = 1
                int r0 = r0 + r1
                ej.u r2 = r3.f57434d
                java.util.List<ej.u<K, V>$b> r2 = r2.f57422b
                int r2 = r2.size()
                if (r0 < r2) goto L1b
                java.util.Iterator r3 = r3.a()
                boolean r3 = r3.hasNext()
                if (r3 == 0) goto L19
                goto L1b
            L19:
                r3 = 0
                return r3
            L1b:
                return r1
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r3 = this;
                r0 = 1
                r3.f57432b = r0
                int r1 = r3.f57431a
                int r1 = r1 + r0
                r3.f57431a = r1
                ej.u r0 = r3.f57434d
                java.util.List<ej.u<K, V>$b> r2 = r0.f57422b
                int r2 = r2.size()
                if (r1 >= r2) goto L1d
                java.util.List<ej.u<K, V>$b> r0 = r0.f57422b
                int r3 = r3.f57431a
                java.lang.Object r3 = r0.get(r3)
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                return r3
            L1d:
                java.util.Iterator r3 = r3.a()
                java.lang.Object r3 = r3.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                return r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r3 = this;
                boolean r0 = r3.f57432b
                if (r0 == 0) goto L2a
                r0 = 0
                r3.f57432b = r0
                int r0 = p109ej.u.f57420f
                ej.u r0 = r3.f57434d
                r0.b()
                int r1 = r3.f57431a
                java.util.List<ej.u<K, V>$b> r2 = r0.f57422b
                int r2 = r2.size()
                if (r1 >= r2) goto L22
                int r1 = r3.f57431a
                int r2 = r1 + (-1)
                r3.f57431a = r2
                r0.h(r1)
                return
            L22:
                java.util.Iterator r3 = r3.a()
                r3.remove()
                return
            L2a:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "remove() was called before next()"
                r3.<init>(r0)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p109ej.u f57435a;

        public d(p109ej.u r1) {
                r0 = this;
                r0.f57435a = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(java.lang.Object r2) {
                r1 = this;
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                boolean r0 = r1.contains(r2)
                if (r0 != 0) goto L19
                java.lang.Object r0 = r2.getKey()
                java.lang.Comparable r0 = (java.lang.Comparable) r0
                java.lang.Object r2 = r2.getValue()
                ej.u r1 = r1.f57435a
                r1.f(r0, r2)
                r1 = 1
                return r1
            L19:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
                r0 = this;
                ej.u r0 = r0.f57435a
                r0.clear()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(java.lang.Object r2) {
                r1 = this;
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r0 = r2.getKey()
                ej.u r1 = r1.f57435a
                java.lang.Object r1 = r1.get(r0)
                java.lang.Object r2 = r2.getValue()
                if (r1 == r2) goto L1d
                if (r1 == 0) goto L1b
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L1b
                goto L1d
            L1b:
                r1 = 0
                return r1
            L1d:
                r1 = 1
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                r1 = this;
                ej.u$c r0 = new ej.u$c
                ej.u r1 = r1.f57435a
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object r2) {
                r1 = this;
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                boolean r0 = r1.contains(r2)
                if (r0 == 0) goto L13
                ej.u r1 = r1.f57435a
                java.lang.Object r2 = r2.getKey()
                r1.remove(r2)
                r1 = 1
                return r1
            L13:
                r1 = 0
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                ej.u r0 = r0.f57435a
                int r0 = r0.size()
                return r0
        }
    }

    public u(int r1) {
            r0 = this;
            r0.<init>()
            r0.f57421a = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f57422b = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f57423c = r1
            return
    }

    public final int a(K r5) {
            r4 = this;
            java.util.List<ej.u<K, V>$b> r0 = r4.f57422b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L21
            java.util.List<ej.u<K, V>$b> r2 = r4.f57422b
            java.lang.Object r2 = r2.get(r1)
            ej.u$b r2 = (ej.u.b) r2
            K extends java.lang.Comparable<K> r2 = r2.f57428a
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L1e
            int r0 = r0 + 1
        L1c:
            int r4 = -r0
            return r4
        L1e:
            if (r2 != 0) goto L21
            return r1
        L21:
            r0 = 0
        L22:
            if (r0 > r1) goto L43
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List<ej.u<K, V>$b> r3 = r4.f57422b
            java.lang.Object r3 = r3.get(r2)
            ej.u$b r3 = (ej.u.b) r3
            K extends java.lang.Comparable<K> r3 = r3.f57428a
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L3c
            int r2 = r2 + (-1)
            r1 = r2
            goto L22
        L3c:
            if (r3 <= 0) goto L42
            int r2 = r2 + 1
            r0 = r2
            goto L22
        L42:
            return r2
        L43:
            int r0 = r0 + 1
            goto L1c
    }

    public final void b() {
            r0 = this;
            boolean r0 = r0.f57424d
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.lang.Iterable<java.util.Map.Entry<K, V>> c() {
            r1 = this;
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f57423c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            ej.u$a$b r1 = ej.u.a.f57427b
            return r1
        Lb:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            java.util.Set r1 = r1.entrySet()
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r1 = this;
            r1.b()
            java.util.List<ej.u<K, V>$b> r0 = r1.f57422b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L10
            java.util.List<ej.u<K, V>$b> r0 = r1.f57422b
            r0.clear()
        L10:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f57423c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1d
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            r1.clear()
        L1d:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 >= 0) goto L13
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final java.util.SortedMap<K, V> d() {
            r1 = this;
            r1.b()
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f57423c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L18
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f57423c
            boolean r0 = r0 instanceof java.util.TreeMap
            if (r0 != 0) goto L18
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f57423c = r0
        L18:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            java.util.SortedMap r1 = (java.util.SortedMap) r1
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            ej.u<K, V>$d r0 = r1.f57425e
            if (r0 != 0) goto Lb
            ej.u$d r0 = new ej.u$d
            r0.<init>(r1)
            r1.f57425e = r0
        Lb:
            ej.u<K, V>$d r1 = r1.f57425e
            return r1
    }

    public final V f(K r5, V r6) {
            r4 = this;
            r4.b()
            int r0 = r4.a(r5)
            if (r0 < 0) goto L16
            java.util.List<ej.u<K, V>$b> r4 = r4.f57422b
            java.lang.Object r4 = r4.get(r0)
            ej.u$b r4 = (ej.u.b) r4
            java.lang.Object r4 = r4.setValue(r6)
            return r4
        L16:
            r4.b()
            java.util.List<ej.u<K, V>$b> r1 = r4.f57422b
            boolean r1 = r1.isEmpty()
            int r2 = r4.f57421a
            if (r1 == 0) goto L30
            java.util.List<ej.u<K, V>$b> r1 = r4.f57422b
            boolean r1 = r1 instanceof java.util.ArrayList
            if (r1 != 0) goto L30
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r2)
            r4.f57422b = r1
        L30:
            int r0 = r0 + 1
            int r0 = -r0
            if (r0 < r2) goto L3e
            java.util.SortedMap r4 = r4.d()
            java.lang.Object r4 = r4.put(r5, r6)
            return r4
        L3e:
            java.util.List<ej.u<K, V>$b> r1 = r4.f57422b
            int r1 = r1.size()
            if (r1 != r2) goto L5b
            java.util.List<ej.u<K, V>$b> r1 = r4.f57422b
            int r2 = r2 + (-1)
            java.lang.Object r1 = r1.remove(r2)
            ej.u$b r1 = (ej.u.b) r1
            java.util.SortedMap r2 = r4.d()
            K extends java.lang.Comparable<K> r3 = r1.f57428a
            V r1 = r1.f57429b
            r2.put(r3, r1)
        L5b:
            java.util.List<ej.u<K, V>$b> r1 = r4.f57422b
            ej.u$b r2 = new ej.u$b
            r2.<init>(r4, r5, r6)
            r1.add(r0, r2)
            r4 = 0
            return r4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 < 0) goto L13
            java.util.List<ej.u<K, V>$b> r1 = r1.f57422b
            java.lang.Object r1 = r1.get(r0)
            ej.u$b r1 = (ej.u.b) r1
            V r1 = r1.f57429b
            return r1
        L13:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    public final V h(int r6) {
            r5 = this;
            r5.b()
            java.util.List<ej.u<K, V>$b> r0 = r5.f57422b
            java.lang.Object r6 = r0.remove(r6)
            ej.u$b r6 = (ej.u.b) r6
            V r6 = r6.f57429b
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r5.f57423c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3e
            java.util.SortedMap r0 = r5.d()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            java.util.List<ej.u<K, V>$b> r1 = r5.f57422b
            ej.u$b r2 = new ej.u$b
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            java.lang.Object r3 = r3.getValue()
            r2.<init>(r5, r4, r3)
            r1.add(r2)
            r0.remove()
        L3e:
            return r6
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r2) {
            r1 = this;
            r1.b()
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 < 0) goto L10
            java.lang.Object r1 = r1.h(r0)
            return r1
        L10:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f57423c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            r1 = 0
            return r1
        L1a:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            java.lang.Object r1 = r1.remove(r2)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            java.util.List<ej.u<K, V>$b> r0 = r1.f57422b
            int r0 = r0.size()
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f57423c
            int r1 = r1.size()
            int r1 = r1 + r0
            return r1
    }
}
