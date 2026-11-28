package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> implements java.util.Map<K, V>, java.io.Serializable, p328pi.d {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p064ci.c f37318H = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K[] f37319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f37320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f37321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f37322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37326h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p064ci.e<K> f37328k;
    public p064ci.f<V> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p064ci.d<K, V> f37329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37330y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<K, V> extends ci.c.d<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>>, p328pi.a {
        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r3 = this;
                r3.a()
                int r0 = r3.f37335b
                ci.c<K, V> r1 = r3.f37334a
                int r2 = r1.f37324f
                if (r0 >= r2) goto L1a
                int r2 = r0 + 1
                r3.f37335b = r2
                r3.f37336c = r0
                ci.c$c r2 = new ci.c$c
                r2.<init>(r1, r0)
                r3.b()
                return r2
            L1a:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }
    }

    /* JADX INFO: renamed from: ci.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0455c<K, V> implements java.util.Map.Entry<K, V>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p064ci.c<K, V> f37331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37333c;

        public C0455c(p064ci.c<K, V> r2, int r3) {
                r1 = this;
                java.lang.String r0 = "map"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f37331a = r2
                r1.f37332b = r3
                int r2 = r2.f37326h
                r1.f37333c = r2
                return
        }

        public final void a() {
                r1 = this;
                ci.c<K, V> r0 = r1.f37331a
                int r0 = r0.f37326h
                int r1 = r1.f37333c
                if (r0 != r1) goto L9
                return
            L9:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                java.lang.String r0 = "The backing map has been modified after this entry was obtained."
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.Map.Entry
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof java.util.Map.Entry
                if (r0 == 0) goto L24
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r0 = r3.getKey()
                java.lang.Object r1 = r2.getKey()
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L24
                java.lang.Object r3 = r3.getValue()
                java.lang.Object r2 = r2.getValue()
                boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
                if (r2 == 0) goto L24
                r2 = 1
                return r2
            L24:
                r2 = 0
                return r2
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
                r1 = this;
                r1.a()
                ci.c<K, V> r0 = r1.f37331a
                K[] r0 = r0.f37319a
                int r1 = r1.f37332b
                r1 = r0[r1]
                return r1
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
                r1 = this;
                r1.a()
                ci.c<K, V> r0 = r1.f37331a
                V[] r0 = r0.f37320b
                kotlin.jvm.internal.l.d(r0)
                int r1 = r1.f37332b
                r1 = r0[r1]
                return r1
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
                r2 = this;
                java.lang.Object r0 = r2.getKey()
                r1 = 0
                if (r0 == 0) goto Lc
                int r0 = r0.hashCode()
                goto Ld
            Lc:
                r0 = r1
            Ld:
                java.lang.Object r2 = r2.getValue()
                if (r2 == 0) goto L17
                int r1 = r2.hashCode()
            L17:
                r2 = r0 ^ r1
                return r2
        }

        @Override // java.util.Map.Entry
        public final V setValue(V r3) {
                r2 = this;
                r2.a()
                ci.c<K, V> r0 = r2.f37331a
                r0.c()
                V[] r1 = r0.f37320b
                if (r1 == 0) goto Ld
                goto L16
            Ld:
                K[] r1 = r0.f37319a
                int r1 = r1.length
                if (r1 < 0) goto L1d
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r0.f37320b = r1
            L16:
                int r2 = r2.f37332b
                r0 = r1[r2]
                r1[r2] = r3
                return r0
            L1d:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "capacity must be non-negative."
                r2.<init>(r3)
                throw r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Object r1 = r2.getKey()
                r0.append(r1)
                r1 = 61
                r0.append(r1)
                java.lang.Object r2 = r2.getValue()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p064ci.c<K, V> f37334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37337d;

        public d(p064ci.c<K, V> r2) {
                r1 = this;
                java.lang.String r0 = "map"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f37334a = r2
                r0 = -1
                r1.f37336c = r0
                int r2 = r2.f37326h
                r1.f37337d = r2
                r1.b()
                return
        }

        public final void a() {
                r1 = this;
                ci.c<K, V> r0 = r1.f37334a
                int r0 = r0.f37326h
                int r1 = r1.f37337d
                if (r0 != r1) goto L9
                return
            L9:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                r1.<init>()
                throw r1
        }

        public final void b() {
                r3 = this;
            L0:
                int r0 = r3.f37335b
                ci.c<K, V> r1 = r3.f37334a
                int r2 = r1.f37324f
                if (r0 >= r2) goto L13
                int[] r1 = r1.f37321c
                r1 = r1[r0]
                if (r1 >= 0) goto L13
                int r0 = r0 + 1
                r3.f37335b = r0
                goto L0
            L13:
                return
        }

        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f37335b
                ci.c<K, V> r1 = r1.f37334a
                int r1 = r1.f37324f
                if (r0 >= r1) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        public final void remove() {
                r3 = this;
                r3.a()
                int r0 = r3.f37336c
                r1 = -1
                if (r0 == r1) goto L19
                ci.c<K, V> r0 = r3.f37334a
                r0.c()
                int r2 = r3.f37336c
                r0.o(r2)
                r3.f37336c = r1
                int r0 = r0.f37326h
                r3.f37337d = r0
                return
            L19:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "Call next() before removing element from the iterator."
                r3.<init>(r0)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<K, V> extends ci.c.d<K, V> implements java.util.Iterator<K>, p328pi.a {
        @Override // java.util.Iterator
        public final K next() {
                r3 = this;
                r3.a()
                int r0 = r3.f37335b
                ci.c<K, V> r1 = r3.f37334a
                int r2 = r1.f37324f
                if (r0 >= r2) goto L19
                int r2 = r0 + 1
                r3.f37335b = r2
                r3.f37336c = r0
                K[] r1 = r1.f37319a
                r0 = r1[r0]
                r3.b()
                return r0
            L19:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<K, V> extends ci.c.d<K, V> implements java.util.Iterator<V>, p328pi.a {
        @Override // java.util.Iterator
        public final V next() {
                r3 = this;
                r3.a()
                int r0 = r3.f37335b
                ci.c<K, V> r1 = r3.f37334a
                int r2 = r1.f37324f
                if (r0 >= r2) goto L1e
                int r2 = r0 + 1
                r3.f37335b = r2
                r3.f37336c = r0
                V[] r0 = r1.f37320b
                kotlin.jvm.internal.l.d(r0)
                int r1 = r3.f37336c
                r0 = r0[r1]
                r3.b()
                return r0
            L1e:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }
    }

    static {
            ci.c r0 = new ci.c
            r1 = 0
            r0.<init>(r1)
            r1 = 1
            r0.f37330y = r1
            p064ci.c.f37318H = r0
            return
    }

    public c() {
            r1 = this;
            r0 = 8
            r1.<init>(r0)
            return
    }

    public c(int r5) {
            r4 = this;
            if (r5 < 0) goto L2c
            java.lang.Object[] r0 = new java.lang.Object[r5]
            int[] r1 = new int[r5]
            r2 = 1
            if (r5 >= r2) goto La
            r5 = r2
        La:
            int r5 = r5 * 3
            int r5 = java.lang.Integer.highestOneBit(r5)
            int[] r3 = new int[r5]
            r4.<init>()
            r4.f37319a = r0
            r0 = 0
            r4.f37320b = r0
            r4.f37321c = r1
            r4.f37322d = r3
            r0 = 2
            r4.f37323e = r0
            r0 = 0
            r4.f37324f = r0
            int r5 = java.lang.Integer.numberOfLeadingZeros(r5)
            int r5 = r5 + r2
            r4.f37325g = r5
            return
        L2c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "capacity must be non-negative."
            r4.<init>(r5)
            throw r4
    }

    private final java.lang.Object writeReplace() {
            r1 = this;
            boolean r0 = r1.f37330y
            if (r0 == 0) goto Lc
            ci.h r0 = new ci.h
            r0.<init>()
            r0.f37343a = r1
            return r0
        Lc:
            java.io.NotSerializableException r1 = new java.io.NotSerializableException
            java.lang.String r0 = "The map cannot be serialized while it is being built."
            r1.<init>(r0)
            throw r1
    }

    public final int a(K r8) {
            r7 = this;
            r7.c()
        L3:
            int r0 = r7.l(r8)
            int r1 = r7.f37323e
            int r1 = r1 * 2
            int[] r2 = r7.f37322d
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L13
            r1 = r2
        L13:
            r2 = 0
        L14:
            int[] r3 = r7.f37322d
            r4 = r3[r0]
            r5 = 1
            if (r4 > 0) goto L43
            int r1 = r7.f37324f
            K[] r4 = r7.f37319a
            int r6 = r4.length
            if (r1 < r6) goto L26
            r7.i(r5)
            goto L3
        L26:
            int r6 = r1 + 1
            r7.f37324f = r6
            r4[r1] = r8
            int[] r8 = r7.f37321c
            r8[r1] = r0
            r3[r0] = r6
            int r8 = r7.f37327j
            int r8 = r8 + r5
            r7.f37327j = r8
            int r8 = r7.f37326h
            int r8 = r8 + r5
            r7.f37326h = r8
            int r8 = r7.f37323e
            if (r2 <= r8) goto L42
            r7.f37323e = r2
        L42:
            return r1
        L43:
            K[] r3 = r7.f37319a
            int r6 = r4 + (-1)
            r3 = r3[r6]
            boolean r3 = kotlin.jvm.internal.l.c(r3, r8)
            if (r3 == 0) goto L51
            int r7 = -r4
            return r7
        L51:
            int r2 = r2 + 1
            if (r2 <= r1) goto L5e
            int[] r0 = r7.f37322d
            int r0 = r0.length
            int r0 = r0 * 2
            r7.m(r0)
            goto L3
        L5e:
            int r3 = r0 + (-1)
            if (r0 != 0) goto L67
            int[] r0 = r7.f37322d
            int r0 = r0.length
            int r0 = r0 - r5
            goto L14
        L67:
            r0 = r3
            goto L14
    }

    public final p064ci.c b() {
            r1 = this;
            r1.c()
            r0 = 1
            r1.f37330y = r0
            int r0 = r1.f37327j
            if (r0 <= 0) goto Lb
            return r1
        Lb:
            ci.c r1 = p064ci.c.f37318H
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>"
            kotlin.jvm.internal.l.e(r1, r0)
            return r1
    }

    public final void c() {
            r0 = this;
            boolean r0 = r0.f37330y
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    public final void clear() {
            r6 = this;
            r6.c()
            int r0 = r6.f37324f
            int r0 = r0 + (-1)
            r1 = 0
            if (r0 < 0) goto L1d
            r2 = r1
        Lb:
            int[] r3 = r6.f37321c
            r4 = r3[r2]
            if (r4 < 0) goto L18
            int[] r5 = r6.f37322d
            r5[r4] = r1
            r4 = -1
            r3[r2] = r4
        L18:
            if (r2 == r0) goto L1d
            int r2 = r2 + 1
            goto Lb
        L1d:
            K[] r0 = r6.f37319a
            int r2 = r6.f37324f
            Ji.e.g(r0, r1, r2)
            V[] r0 = r6.f37320b
            if (r0 == 0) goto L2d
            int r2 = r6.f37324f
            Ji.e.g(r0, r1, r2)
        L2d:
            r6.f37327j = r1
            r6.f37324f = r1
            int r0 = r6.f37326h
            int r0 = r0 + 1
            r6.f37326h = r0
            return
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.j(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.k(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final void d(boolean r8) {
            r7 = this;
            V[] r0 = r7.f37320b
            r1 = 0
            r2 = r1
        L4:
            int r3 = r7.f37324f
            if (r1 >= r3) goto L29
            int[] r3 = r7.f37321c
            r4 = r3[r1]
            if (r4 < 0) goto L26
            K[] r5 = r7.f37319a
            r6 = r5[r1]
            r5[r2] = r6
            if (r0 == 0) goto L1a
            r5 = r0[r1]
            r0[r2] = r5
        L1a:
            if (r8 == 0) goto L24
            r3[r2] = r4
            int[] r3 = r7.f37322d
            int r5 = r2 + 1
            r3[r4] = r5
        L24:
            int r2 = r2 + 1
        L26:
            int r1 = r1 + 1
            goto L4
        L29:
            K[] r8 = r7.f37319a
            Ji.e.g(r8, r2, r3)
            if (r0 == 0) goto L35
            int r8 = r7.f37324f
            Ji.e.g(r0, r2, r8)
        L35:
            r7.f37324f = r2
            return
    }

    @Override // java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            ci.d<K, V> r0 = r1.f37329x
            if (r0 != 0) goto Lb
            ci.d r0 = new ci.d
            r0.<init>(r1)
            r1.f37329x = r0
        Lb:
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 == r2) goto L1f
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L1d
            java.util.Map r3 = (java.util.Map) r3
            int r0 = r2.f37327j
            int r1 = r3.size()
            if (r0 != r1) goto L1d
            java.util.Set r3 = r3.entrySet()
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r2 = r2.f(r3)
            if (r2 == 0) goto L1d
            goto L1f
        L1d:
            r2 = 0
            return r2
        L1f:
            r2 = 1
            return r2
    }

    public final boolean f(java.util.Collection<?> r3) {
            r2 = this;
            java.lang.String r0 = "m"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r3.next()
            r1 = 0
            if (r0 == 0) goto L1f
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.ClassCastException -> L1f
            boolean r0 = r2.h(r0)     // Catch: java.lang.ClassCastException -> L1f
            if (r0 != 0) goto L9
        L1f:
            return r1
        L20:
            r2 = 1
            return r2
    }

    @Override // java.util.Map
    public final V get(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.j(r1)
            if (r1 >= 0) goto L8
            r0 = 0
            return r0
        L8:
            V[] r0 = r0.f37320b
            kotlin.jvm.internal.l.d(r0)
            r0 = r0[r1]
            return r0
    }

    public final boolean h(java.util.Map.Entry<? extends K, ? extends V> r2) {
            r1 = this;
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r2.getKey()
            int r0 = r1.j(r0)
            if (r0 >= 0) goto L11
            r1 = 0
            return r1
        L11:
            V[] r1 = r1.f37320b
            kotlin.jvm.internal.l.d(r1)
            r1 = r1[r0]
            java.lang.Object r2 = r2.getValue()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    @Override // java.util.Map
    public final int hashCode() {
            r5 = this;
            ci.c$b r0 = new ci.c$b
            r0.<init>(r5)
            r5 = 0
            r1 = r5
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L44
            int r2 = r0.f37335b
            ci.c<K, V> r3 = r0.f37334a
            int r4 = r3.f37324f
            if (r2 >= r4) goto L3e
            int r4 = r2 + 1
            r0.f37335b = r4
            r0.f37336c = r2
            K[] r4 = r3.f37319a
            r2 = r4[r2]
            if (r2 == 0) goto L26
            int r2 = r2.hashCode()
            goto L27
        L26:
            r2 = r5
        L27:
            V[] r3 = r3.f37320b
            kotlin.jvm.internal.l.d(r3)
            int r4 = r0.f37336c
            r3 = r3[r4]
            if (r3 == 0) goto L37
            int r3 = r3.hashCode()
            goto L38
        L37:
            r3 = r5
        L38:
            r2 = r2 ^ r3
            r0.b()
            int r1 = r1 + r2
            goto L7
        L3e:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
        L44:
            return r1
    }

    public final void i(int r6) {
            r5 = this;
            K[] r0 = r5.f37319a
            int r1 = r0.length
            int r2 = r5.f37324f
            int r1 = r1 - r2
            int r3 = r5.f37327j
            int r3 = r2 - r3
            r4 = 1
            if (r1 >= r6) goto L19
            int r1 = r1 + r3
            if (r1 < r6) goto L19
            int r1 = r0.length
            int r1 = r1 / 4
            if (r3 < r1) goto L19
            r5.d(r4)
            return
        L19:
            int r2 = r2 + r6
            if (r2 < 0) goto L6e
            int r6 = r0.length
            if (r2 <= r6) goto L6d
            int r6 = r0.length
            int r1 = r6 >> 1
            int r6 = r6 + r1
            int r1 = r6 - r2
            if (r1 >= 0) goto L28
            r6 = r2
        L28:
            r1 = 2147483639(0x7ffffff7, float:NaN)
            int r3 = r6 - r1
            if (r3 <= 0) goto L36
            if (r2 <= r1) goto L35
            r6 = 2147483647(0x7fffffff, float:NaN)
            goto L36
        L35:
            r6 = r1
        L36:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.f37319a = r0
            V[] r0 = r5.f37320b
            if (r0 == 0) goto L4d
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
            kotlin.jvm.internal.l.f(r0, r1)
            goto L4e
        L4d:
            r0 = 0
        L4e:
            r5.f37320b = r0
            int[] r0 = r5.f37321c
            int[] r0 = java.util.Arrays.copyOf(r0, r6)
            kotlin.jvm.internal.l.f(r0, r1)
            r5.f37321c = r0
            if (r6 >= r4) goto L5e
            goto L5f
        L5e:
            r4 = r6
        L5f:
            int r4 = r4 * 3
            int r6 = java.lang.Integer.highestOneBit(r4)
            int[] r0 = r5.f37322d
            int r0 = r0.length
            if (r6 <= r0) goto L6d
            r5.m(r6)
        L6d:
            return
        L6e:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.f37327j
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final int j(K r6) {
            r5 = this;
            int r0 = r5.l(r6)
            int r1 = r5.f37323e
        L6:
            int[] r2 = r5.f37322d
            r2 = r2[r0]
            r3 = -1
            if (r2 != 0) goto Le
            return r3
        Le:
            if (r2 <= 0) goto L1d
            K[] r4 = r5.f37319a
            int r2 = r2 + (-1)
            r4 = r4[r2]
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L1d
            return r2
        L1d:
            int r1 = r1 + r3
            if (r1 >= 0) goto L21
            return r3
        L21:
            int r2 = r0 + (-1)
            if (r0 != 0) goto L2b
            int[] r0 = r5.f37322d
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L6
        L2b:
            r0 = r2
            goto L6
    }

    public final int k(V r3) {
            r2 = this;
            int r0 = r2.f37324f
        L2:
            r1 = -1
            int r0 = r0 + r1
            if (r0 < 0) goto L1a
            int[] r1 = r2.f37321c
            r1 = r1[r0]
            if (r1 < 0) goto L2
            V[] r1 = r2.f37320b
            kotlin.jvm.internal.l.d(r1)
            r1 = r1[r0]
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L2
            return r0
        L1a:
            return r1
    }

    @Override // java.util.Map
    public final java.util.Set<K> keySet() {
            r1 = this;
            ci.e<K> r0 = r1.f37328k
            if (r0 != 0) goto Lb
            ci.e r0 = new ci.e
            r0.<init>(r1)
            r1.f37328k = r0
        Lb:
            return r0
    }

    public final int l(K r2) {
            r1 = this;
            if (r2 == 0) goto L7
            int r2 = r2.hashCode()
            goto L8
        L7:
            r2 = 0
        L8:
            r0 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r2 = r2 * r0
            int r1 = r1.f37325g
            int r1 = r2 >>> r1
            return r1
    }

    public final void m(int r6) {
            r5 = this;
            int r0 = r5.f37326h
            int r0 = r0 + 1
            r5.f37326h = r0
            int r0 = r5.f37324f
            int r1 = r5.f37327j
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f37322d = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f37325g = r6
        L1c:
            int r6 = r5.f37324f
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            K[] r0 = r5.f37319a
            r0 = r0[r2]
            int r0 = r5.l(r0)
            int r1 = r5.f37323e
        L2c:
            int[] r3 = r5.f37322d
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f37321c
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r5.<init>(r6)
            throw r5
        L50:
            return
    }

    public final void o(int r12) {
            r11 = this;
            K[] r0 = r11.f37319a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 0
            r0[r12] = r1
            V[] r0 = r11.f37320b
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f37321c
            r0 = r0[r12]
            int r1 = r11.f37323e
            int r1 = r1 * 2
            int[] r2 = r11.f37322d
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.f37322d
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f37323e
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.f37322d
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.f37322d
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            K[] r5 = r11.f37319a
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.l(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f37322d
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.f37321c
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f37322d
            r0[r1] = r6
        L6c:
            int[] r0 = r11.f37321c
            r0[r12] = r6
            int r12 = r11.f37327j
            int r12 = r12 + r6
            r11.f37327j = r12
            int r12 = r11.f37326h
            int r12 = r12 + 1
            r11.f37326h = r12
            return
    }

    @Override // java.util.Map
    public final V put(K r2, V r3) {
            r1 = this;
            r1.c()
            int r2 = r1.a(r2)
            V[] r0 = r1.f37320b
            if (r0 == 0) goto Lc
            goto L15
        Lc:
            K[] r0 = r1.f37319a
            int r0 = r0.length
            if (r0 < 0) goto L23
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1.f37320b = r0
        L15:
            if (r2 >= 0) goto L1f
            int r1 = -r2
            int r1 = r1 + (-1)
            r2 = r0[r1]
            r0[r1] = r3
            return r2
        L1f:
            r0[r2] = r3
            r1 = 0
            return r1
        L23:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "capacity must be non-negative."
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r6) {
            r5 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.c()
            java.util.Set r6 = r6.entrySet()
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L15
            goto L69
        L15:
            int r0 = r6.size()
            r5.i(r0)
            java.util.Iterator r6 = r6.iterator()
        L20:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            int r1 = r5.a(r1)
            V[] r2 = r5.f37320b
            if (r2 == 0) goto L39
            goto L42
        L39:
            K[] r2 = r5.f37319a
            int r2 = r2.length
            if (r2 < 0) goto L61
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r5.f37320b = r2
        L42:
            if (r1 < 0) goto L4b
            java.lang.Object r0 = r0.getValue()
            r2[r1] = r0
            goto L20
        L4b:
            int r1 = -r1
            int r1 = r1 + (-1)
            r3 = r2[r1]
            java.lang.Object r4 = r0.getValue()
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 != 0) goto L20
            java.lang.Object r0 = r0.getValue()
            r2[r1] = r0
            goto L20
        L61:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "capacity must be non-negative."
            r5.<init>(r6)
            throw r5
        L69:
            return
    }

    @Override // java.util.Map
    public final V remove(java.lang.Object r2) {
            r1 = this;
            r1.c()
            int r2 = r1.j(r2)
            if (r2 >= 0) goto Lb
            r1 = 0
            return r1
        Lb:
            V[] r0 = r1.f37320b
            kotlin.jvm.internal.l.d(r0)
            r0 = r0[r2]
            r1.o(r2)
            return r0
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            int r0 = r0.f37327j
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.f37327j
            int r1 = r1 * 3
            int r1 = r1 + 2
            r0.<init>(r1)
            java.lang.String r1 = "{"
            r0.append(r1)
            ci.c$b r1 = new ci.c$b
            r1.<init>(r6)
            r6 = 0
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L63
            if (r6 <= 0) goto L23
            java.lang.String r2 = ", "
            r0.append(r2)
        L23:
            int r2 = r1.f37335b
            ci.c<K, V> r3 = r1.f37334a
            int r4 = r3.f37324f
            if (r2 >= r4) goto L5d
            int r4 = r2 + 1
            r1.f37335b = r4
            r1.f37336c = r2
            K[] r4 = r3.f37319a
            r2 = r4[r2]
            java.lang.String r4 = "(this Map)"
            if (r2 != r3) goto L3d
            r0.append(r4)
            goto L40
        L3d:
            r0.append(r2)
        L40:
            r2 = 61
            r0.append(r2)
            V[] r2 = r3.f37320b
            kotlin.jvm.internal.l.d(r2)
            int r5 = r1.f37336c
            r2 = r2[r5]
            if (r2 != r3) goto L54
            r0.append(r4)
            goto L57
        L54:
            r0.append(r2)
        L57:
            r1.b()
            int r6 = r6 + 1
            goto L16
        L5d:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            r6.<init>()
            throw r6
        L63:
            java.lang.String r6 = "}"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }

    @Override // java.util.Map
    public final java.util.Collection<V> values() {
            r1 = this;
            ci.f<V> r0 = r1.l
            if (r0 != 0) goto Lb
            ci.f r0 = new ci.f
            r0.<init>(r1)
            r1.l = r0
        Lb:
            return r0
    }
}
