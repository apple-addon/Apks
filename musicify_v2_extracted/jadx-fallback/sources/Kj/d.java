package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<K, V> extends p042bi.AbstractC3141e<K, V> implements Jj.a<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Kj.d f11271c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kj.s<K, V> f11272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11273b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.d.a f11274a = null;

        static {
                Kj.d$a r0 = new Kj.d$a
                r1 = 2
                r0.<init>(r1)
                Kj.d.a.f11274a = r0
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
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.d.b f11275a = null;

        static {
                Kj.d$b r0 = new Kj.d$b
                r1 = 2
                r0.<init>(r1)
                Kj.d.b.f11275a = r0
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
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.d.c f11276a = null;

        static {
                Kj.d$c r0 = new Kj.d$c
                r1 = 2
                r0.<init>(r1)
                Kj.d.c.f11276a = r0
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

    /* JADX INFO: renamed from: Kj.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0099d extends kotlin.jvm.internal.n implements p308oi.p<V, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kj.d.C0099d f11277a = null;

        static {
                Kj.d$d r0 = new Kj.d$d
                r1 = 2
                r0.<init>(r1)
                Kj.d.C0099d.f11277a = r0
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

    static {
            Kj.d r0 = new Kj.d
            r1 = 0
            Kj.s r2 = Kj.s.f11299e
            r0.<init>(r2, r1)
            Kj.d.f11271c = r0
            return
    }

    public d(Kj.s<K, V> r2, int r3) {
            r1 = this;
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11272a = r2
            r1.f11273b = r3
            return
    }

    @Override // Jj.a
    public final /* bridge */ /* synthetic */ Jj.a S(java.lang.String r1, D7.u.a r2) {
            r0 = this;
            Kj.d r0 = r0.h(r1, r2)
            return r0
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Set<java.util.Map.Entry<K, V>> b() {
            r1 = this;
            Kj.m r0 = new Kj.m
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Set c() {
            r1 = this;
            Kj.o r0 = new Kj.o
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L8
            int r1 = r3.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            Kj.s<K, V> r2 = r2.f11272a
            boolean r2 = r2.d(r1, r0, r3)
            return r2
    }

    @Override // p042bi.AbstractC3141e
    public final int d() {
            r0 = this;
            int r0 = r0.f11273b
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
            Kj.s<K, V> r1 = r4.f11272a
            if (r0 == 0) goto L2b
            Lj.c r5 = (Lj.c) r5
            Kj.d<K, Lj.a<V>> r4 = r5.f11815c
            Kj.s<K, V> r4 = r4.f11272a
            Kj.d$a r5 = Kj.d.a.f11274a
            boolean r4 = r1.g(r4, r5)
            return r4
        L2b:
            boolean r0 = r2 instanceof Lj.d
            if (r0 == 0) goto L3c
            Lj.d r5 = (Lj.d) r5
            Kj.e<K, Lj.a<V>> r4 = r5.f11823d
            Kj.s<K, V> r4 = r4.f11280c
            Kj.d$b r5 = Kj.d.b.f11275a
            boolean r4 = r1.g(r4, r5)
            return r4
        L3c:
            boolean r0 = r2 instanceof Kj.d
            if (r0 == 0) goto L4b
            Kj.d r5 = (Kj.d) r5
            Kj.s<K, V> r4 = r5.f11272a
            Kj.d$c r5 = Kj.d.c.f11276a
            boolean r4 = r1.g(r4, r5)
            return r4
        L4b:
            boolean r0 = r2 instanceof Kj.e
            if (r0 == 0) goto L5a
            Kj.e r5 = (Kj.e) r5
            Kj.s<K, V> r4 = r5.f11280c
            Kj.d$d r5 = Kj.d.C0099d.f11277a
            boolean r4 = r1.g(r4, r5)
            return r4
        L5a:
            boolean r4 = super.equals(r5)
            return r4
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Collection f() {
            r1 = this;
            Kj.q r0 = new Kj.q
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Map
    public final V get(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L8
            int r1 = r3.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            Kj.s<K, V> r2 = r2.f11272a
            java.lang.Object r2 = r2.h(r1, r0, r3)
            return r2
    }

    public final Kj.d<K, V> h(K r4, V r5) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            Kj.s<K, V> r2 = r3.f11272a
            Kj.s$a r4 = r2.v(r1, r0, r4, r5)
            if (r4 != 0) goto L12
            return r3
        L12:
            Kj.d r5 = new Kj.d
            Kj.s<K, V> r0 = r4.f11304a
            int r4 = r4.f11305b
            int r3 = r3.f11273b
            int r3 = r3 + r4
            r5.<init>(r0, r3)
            return r5
    }

    @Override // Jj.a
    public final Jj.a.InterfaceC0080a r() {
            r1 = this;
            Kj.e r0 = new Kj.e
            r0.<init>(r1)
            return r0
    }
}
