package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> extends p042bi.AbstractC3141e<K, V> implements Jj.a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f11813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f11814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kj.d<K, Lj.a<V>> f11815c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.c.a f11816a = null;

        static {
                Lj.c$a r0 = new Lj.c$a
                r1 = 2
                r0.<init>(r1)
                Lj.c.a.f11816a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Lj.a r1 = (Lj.a) r1
                Lj.a r2 = (Lj.a) r2
                java.lang.String r0 = "a"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "b"
                kotlin.jvm.internal.l.g(r2, r0)
                V r0 = r1.f11808a
                V r1 = r2.f11808a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.c.b f11817a = null;

        static {
                Lj.c$b r0 = new Lj.c$b
                r1 = 2
                r0.<init>(r1)
                Lj.c.b.f11817a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Lj.a r1 = (Lj.a) r1
                Lj.a r2 = (Lj.a) r2
                java.lang.String r0 = "a"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "b"
                kotlin.jvm.internal.l.g(r2, r0)
                V r0 = r1.f11808a
                V r1 = r2.f11808a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: Lj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0107c extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.c.C0107c f11818a = null;

        static {
                Lj.c$c r0 = new Lj.c$c
                r1 = 2
                r0.<init>(r1)
                Lj.c.C0107c.f11818a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Lj.a r1 = (Lj.a) r1
                java.lang.String r0 = "a"
                kotlin.jvm.internal.l.g(r1, r0)
                V r0 = r1.f11808a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.c.d f11819a = null;

        static {
                Lj.c$d r0 = new Lj.c$d
                r1 = 2
                r0.<init>(r1)
                Lj.c.d.f11819a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                Lj.a r1 = (Lj.a) r1
                java.lang.String r0 = "a"
                kotlin.jvm.internal.l.g(r1, r0)
                V r0 = r1.f11808a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    static {
            Kj.d r0 = Kj.d.f11271c
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>"
            kotlin.jvm.internal.l.e(r0, r1)
            return
    }

    public c(java.lang.Object r1, java.lang.Object r2, Kj.d<K, Lj.a<V>> r3) {
            r0 = this;
            r0.<init>()
            r0.f11813a = r1
            r0.f11814b = r2
            r0.f11815c = r3
            return
    }

    @Override // Jj.a
    public final Jj.a S(java.lang.String r6, D7.u.a r7) {
            r5 = this;
            boolean r0 = r5.isEmpty()
            Kj.d<K, Lj.a<V>> r1 = r5.f11815c
            if (r0 == 0) goto L17
            Lj.a r5 = new Lj.a
            r5.<init>(r7)
            Kj.d r5 = r1.h(r6, r5)
            Lj.c r7 = new Lj.c
            r7.<init>(r6, r6, r5)
            return r7
        L17:
            java.lang.Object r0 = r1.get(r6)
            Lj.a r0 = (Lj.a) r0
            java.lang.Object r2 = r5.f11814b
            java.lang.Object r3 = r5.f11813a
            if (r0 == 0) goto L3b
            V r4 = r0.f11808a
            if (r4 != r7) goto L28
            return r5
        L28:
            Lj.a r5 = new Lj.a
            java.lang.Object r4 = r0.f11809b
            java.lang.Object r0 = r0.f11810c
            r5.<init>(r7, r4, r0)
            Kj.d r5 = r1.h(r6, r5)
            Lj.c r6 = new Lj.c
            r6.<init>(r3, r2, r5)
            return r6
        L3b:
            java.lang.Object r5 = r1.get(r2)
            kotlin.jvm.internal.l.d(r5)
            Lj.a r5 = (Lj.a) r5
            Lj.a r0 = new Lj.a
            V r4 = r5.f11808a
            java.lang.Object r5 = r5.f11809b
            r0.<init>(r4, r5, r6)
            Kj.d r5 = r1.h(r2, r0)
            Lj.a r0 = new Lj.a
            r0.<init>(r7, r2)
            Kj.d r5 = r5.h(r6, r0)
            Lj.c r7 = new Lj.c
            r7.<init>(r3, r6, r5)
            return r7
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Set<java.util.Map.Entry<K, V>> b() {
            r1 = this;
            Lj.l r0 = new Lj.l
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Set c() {
            r1 = this;
            Lj.n r0 = new Lj.n
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            Kj.d<K, Lj.a<V>> r0 = r0.f11815c
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3141e
    public final int d() {
            r0 = this;
            Kj.d<K, Lj.a<V>> r0 = r0.f11815c
            int r0 = r0.size()
            return r0
    }

    @Override // p042bi.AbstractC3141e, java.util.Map
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            r4 = 1
            return r4
        L4:
            boolean r0 = r5 instanceof java.util.Map
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            int r0 = r4.d()
            r2 = r5
            java.util.Map r2 = (java.util.Map) r2
            int r3 = r2.size()
            if (r0 == r3) goto L18
            return r1
        L18:
            boolean r0 = r2 instanceof Lj.c
            Kj.d<K, Lj.a<V>> r1 = r4.f11815c
            if (r0 == 0) goto L2d
            Kj.s<K, V> r4 = r1.f11272a
            Lj.c r5 = (Lj.c) r5
            Kj.d<K, Lj.a<V>> r5 = r5.f11815c
            Kj.s<K, V> r5 = r5.f11272a
            Lj.c$a r0 = Lj.c.a.f11816a
            boolean r4 = r4.g(r5, r0)
            return r4
        L2d:
            boolean r0 = r2 instanceof Lj.d
            if (r0 == 0) goto L40
            Kj.s<K, V> r4 = r1.f11272a
            Lj.d r5 = (Lj.d) r5
            Kj.e<K, Lj.a<V>> r5 = r5.f11823d
            Kj.s<K, V> r5 = r5.f11280c
            Lj.c$b r0 = Lj.c.b.f11817a
            boolean r4 = r4.g(r5, r0)
            return r4
        L40:
            boolean r0 = r2 instanceof Kj.d
            if (r0 == 0) goto L51
            Kj.s<K, V> r4 = r1.f11272a
            Kj.d r5 = (Kj.d) r5
            Kj.s<K, V> r5 = r5.f11272a
            Lj.c$c r0 = Lj.c.C0107c.f11818a
            boolean r4 = r4.g(r5, r0)
            return r4
        L51:
            boolean r0 = r2 instanceof Kj.e
            if (r0 == 0) goto L62
            Kj.s<K, V> r4 = r1.f11272a
            Kj.e r5 = (Kj.e) r5
            Kj.s<K, V> r5 = r5.f11280c
            Lj.c$d r0 = Lj.c.d.f11819a
            boolean r4 = r4.g(r5, r0)
            return r4
        L62:
            boolean r4 = super.equals(r5)
            return r4
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Collection f() {
            r1 = this;
            Lj.q r0 = new Lj.q
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Map
    public final V get(java.lang.Object r1) {
            r0 = this;
            Kj.d<K, Lj.a<V>> r0 = r0.f11815c
            java.lang.Object r0 = r0.get(r1)
            Lj.a r0 = (Lj.a) r0
            if (r0 == 0) goto Ld
            V r0 = r0.f11808a
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // Jj.a
    public final Jj.a.InterfaceC0080a<K, V> r() {
            r1 = this;
            Lj.d r0 = new Lj.d
            r0.<init>(r1)
            return r0
    }
}
