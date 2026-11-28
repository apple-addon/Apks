package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<K, V> extends p042bi.AbstractC3144h<K, V> implements Jj.a.InterfaceC0080a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Kj.d<K, V> f11278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H1.n f11279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Kj.s<K, V> f11280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f11281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11283f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.e.a f11284a = null;

        static {
                Kj.e$a r0 = new Kj.e$a
                r1 = 2
                r0.<init>(r1)
                Kj.e.a.f11284a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                boolean r0 = kotlin.jvm.internal.l.c(r1, r2)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.e.b f11285a = null;

        static {
                Kj.e$b r0 = new Kj.e$b
                r1 = 2
                r0.<init>(r1)
                Kj.e.b.f11285a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                boolean r0 = kotlin.jvm.internal.l.c(r1, r2)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.e.c f11286a = null;

        static {
                Kj.e$c r0 = new Kj.e$c
                r1 = 2
                r0.<init>(r1)
                Kj.e.c.f11286a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Lj.a r2 = (Lj.a) r2
                java.lang.String r0 = "b"
                kotlin.jvm.internal.l.g(r2, r0)
                V r0 = r2.f11808a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.e.d f11287a = null;

        static {
                Kj.e$d r0 = new Kj.e$d
                r1 = 2
                r0.<init>(r1)
                Kj.e.d.f11287a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Lj.a r2 = (Lj.a) r2
                java.lang.String r0 = "b"
                kotlin.jvm.internal.l.g(r2, r0)
                V r0 = r2.f11808a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    public e(Kj.d<K, V> r3) {
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f11278a = r3
            H1.n r0 = new H1.n
            r1 = 2
            r0.<init>(r1)
            r2.f11279b = r0
            Kj.s<K, V> r0 = r3.f11272a
            r2.f11280c = r0
            int r3 = r3.d()
            r2.f11283f = r3
            return
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Set<java.util.Map.Entry<K, V>> a() {
            r1 = this;
            Kj.g r0 = new Kj.g
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Set<K> b() {
            r1 = this;
            Kj.i r0 = new Kj.i
            r0.<init>(r1)
            return r0
    }

    @Override // Jj.a.InterfaceC0080a
    public final /* bridge */ /* synthetic */ Jj.a build() {
            r0 = this;
            Kj.d r0 = r0.f()
            return r0
    }

    @Override // p042bi.AbstractC3144h
    public final int c() {
            r0 = this;
            int r0 = r0.f11283f
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r2 = this;
            Kj.s r0 = Kj.s.f11299e
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"
            kotlin.jvm.internal.l.e(r0, r1)
            r2.h(r0)
            r0 = 0
            r2.i(r0)
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r3) {
            r2 = this;
            Kj.s<K, V> r2 = r2.f11280c
            r0 = 0
            if (r3 == 0) goto La
            int r1 = r3.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            boolean r2 = r2.d(r1, r0, r3)
            return r2
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Collection<V> d() {
            r1 = this;
            Kj.k r0 = new Kj.k
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != r3) goto L4
            goto L8c
        L4:
            boolean r0 = r4 instanceof java.util.Map
            if (r0 != 0) goto La
            goto L8a
        La:
            int r0 = r3.f11283f
            r1 = r4
            java.util.Map r1 = (java.util.Map) r1
            int r2 = r1.size()
            if (r0 == r2) goto L17
            goto L8a
        L17:
            boolean r0 = r1 instanceof Kj.d
            if (r0 == 0) goto L28
            Kj.s<K, V> r3 = r3.f11280c
            Kj.d r4 = (Kj.d) r4
            Kj.s<K, V> r4 = r4.f11272a
            Kj.e$a r0 = Kj.e.a.f11284a
            boolean r3 = r3.g(r4, r0)
            return r3
        L28:
            boolean r0 = r1 instanceof Kj.e
            if (r0 == 0) goto L39
            Kj.s<K, V> r3 = r3.f11280c
            Kj.e r4 = (Kj.e) r4
            Kj.s<K, V> r4 = r4.f11280c
            Kj.e$b r0 = Kj.e.b.f11285a
            boolean r3 = r3.g(r4, r0)
            return r3
        L39:
            boolean r0 = r1 instanceof Lj.c
            if (r0 == 0) goto L4c
            Kj.s<K, V> r3 = r3.f11280c
            Lj.c r4 = (Lj.c) r4
            Kj.d<K, Lj.a<V>> r4 = r4.f11815c
            Kj.e$c r0 = Kj.e.c.f11286a
            Kj.s<K, V> r4 = r4.f11272a
            boolean r3 = r3.g(r4, r0)
            return r3
        L4c:
            boolean r0 = r1 instanceof Lj.d
            if (r0 == 0) goto L5f
            Kj.s<K, V> r3 = r3.f11280c
            Lj.d r4 = (Lj.d) r4
            Kj.e<K, Lj.a<V>> r4 = r4.f11823d
            Kj.s<K, V> r4 = r4.f11280c
            Kj.e$d r0 = Kj.e.d.f11287a
            boolean r3 = r3.g(r4, r0)
            return r3
        L5f:
            int r4 = r3.c()
            int r0 = r1.size()
            if (r4 != r0) goto L8e
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L70
            goto L8c
        L70:
            java.util.Set r4 = r1.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L78:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            boolean r0 = Mj.c.a(r3, r0)
            if (r0 != 0) goto L78
        L8a:
            r3 = 0
            return r3
        L8c:
            r3 = 1
            return r3
        L8e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Failed requirement."
            r3.<init>(r4)
            throw r3
    }

    public final Kj.d<K, V> f() {
            r3 = this;
            Kj.d<K, V> r0 = r3.f11278a
            if (r0 != 0) goto L19
            Kj.d r0 = new Kj.d
            Kj.s<K, V> r1 = r3.f11280c
            int r2 = r3.c()
            r0.<init>(r1, r2)
            r3.f11278a = r0
            H1.n r1 = new H1.n
            r2 = 2
            r1.<init>(r2)
            r3.f11279b = r1
        L19:
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(java.lang.Object r3) {
            r2 = this;
            Kj.s<K, V> r2 = r2.f11280c
            r0 = 0
            if (r3 == 0) goto La
            int r1 = r3.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            java.lang.Object r2 = r2.h(r1, r0, r3)
            return r2
    }

    public final void h(Kj.s<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            Kj.s<K, V> r0 = r1.f11280c
            if (r2 == r0) goto Le
            r1.f11280c = r2
            r2 = 0
            r1.f11278a = r2
        Le:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r0 = this;
            java.util.Set r0 = r0.entrySet()
            int r0 = r0.hashCode()
            return r0
    }

    public final void i(int r1) {
            r0 = this;
            r0.f11283f = r1
            int r1 = r0.f11282e
            int r1 = r1 + 1
            r0.f11282e = r1
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K r8, V r9) {
            r7 = this;
            r0 = 0
            r7.f11281d = r0
            Kj.s<K, V> r1 = r7.f11280c
            if (r8 == 0) goto Ld
            int r0 = r8.hashCode()
        Lb:
            r2 = r0
            goto Lf
        Ld:
            r0 = 0
            goto Lb
        Lf:
            r5 = 0
            r6 = r7
            r3 = r8
            r4 = r9
            Kj.s r7 = r1.m(r2, r3, r4, r5, r6)
            r6.h(r7)
            V r7 = r6.f11281d
            return r7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r7) {
            r6 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lc
            goto L4e
        Lc:
            boolean r0 = r7 instanceof Kj.d
            r1 = 0
            if (r0 == 0) goto L15
            r0 = r7
            Kj.d r0 = (Kj.d) r0
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 != 0) goto L28
            boolean r0 = r7 instanceof Kj.e
            if (r0 == 0) goto L20
            r0 = r7
            Kj.e r0 = (Kj.e) r0
            goto L21
        L20:
            r0 = r1
        L21:
            if (r0 == 0) goto L29
            Kj.d r1 = r0.f()
            goto L29
        L28:
            r1 = r0
        L29:
            if (r1 == 0) goto L4f
            Mj.a r7 = new Mj.a
            r0 = 0
            r7.<init>(r0)
            int r2 = r6.f11283f
            Kj.s<K, V> r3 = r6.f11280c
            Kj.s<K, V> r4 = r1.f11272a
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"
            kotlin.jvm.internal.l.e(r4, r5)
            Kj.s r0 = r3.n(r4, r0, r7, r6)
            r6.h(r0)
            int r0 = r1.f11273b
            int r0 = r0 + r2
            int r7 = r7.f12591a
            int r0 = r0 - r7
            if (r2 == r0) goto L4e
            r6.i(r0)
        L4e:
            return
        L4f:
            super.putAll(r7)
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r5) {
            r4 = this;
            Kj.s r0 = Kj.s.f11299e
            r1 = 0
            r4.f11281d = r1
            Kj.s<K, V> r1 = r4.f11280c
            r2 = 0
            if (r5 == 0) goto Lf
            int r3 = r5.hashCode()
            goto L10
        Lf:
            r3 = r2
        L10:
            Kj.s r5 = r1.o(r3, r5, r2, r4)
            if (r5 != 0) goto L1c
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"
            kotlin.jvm.internal.l.e(r0, r5)
            goto L1d
        L1c:
            r0 = r5
        L1d:
            r4.h(r0)
            V r4 = r4.f11281d
            return r4
    }

    @Override // java.util.Map
    public final boolean remove(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            Kj.s r0 = Kj.s.f11299e
            int r1 = r9.c()
            Kj.s<K, V> r2 = r9.f11280c
            r8 = 0
            if (r10 == 0) goto L10
            int r3 = r10.hashCode()
            goto L11
        L10:
            r3 = r8
        L11:
            r6 = 0
            r7 = r9
            r4 = r10
            r5 = r11
            Kj.s r9 = r2.p(r3, r4, r5, r6, r7)
            if (r9 != 0) goto L21
            java.lang.String r9 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"
            kotlin.jvm.internal.l.e(r0, r9)
            goto L22
        L21:
            r0 = r9
        L22:
            r7.h(r0)
            int r9 = r7.c()
            if (r1 == r9) goto L2d
            r9 = 1
            return r9
        L2d:
            return r8
    }
}
