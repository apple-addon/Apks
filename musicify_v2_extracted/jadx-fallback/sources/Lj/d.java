package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<K, V> extends p042bi.AbstractC3144h<K, V> implements Jj.a.InterfaceC0080a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Lj.c<K, V> f11820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f11821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f11822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kj.e<K, Lj.a<V>> f11823d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.d.a f11824a = null;

        static {
                Lj.d$a r0 = new Lj.d$a
                r1 = 2
                r0.<init>(r1)
                Lj.d.a.f11824a = r0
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
        public static final Lj.d.b f11825a = null;

        static {
                Lj.d$b r0 = new Lj.d$b
                r1 = 2
                r0.<init>(r1)
                Lj.d.b.f11825a = r0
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
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.d.c f11826a = null;

        static {
                Lj.d$c r0 = new Lj.d$c
                r1 = 2
                r0.<init>(r1)
                Lj.d.c.f11826a = r0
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

    /* JADX INFO: renamed from: Lj.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0108d extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Lj.d.C0108d f11827a = null;

        static {
                Lj.d$d r0 = new Lj.d$d
                r1 = 2
                r0.<init>(r1)
                Lj.d.C0108d.f11827a = r0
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

    public d(Lj.c<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11820a = r2
            java.lang.Object r0 = r2.f11813a
            r1.f11821b = r0
            java.lang.Object r0 = r2.f11814b
            r1.f11822c = r0
            Kj.d<K, Lj.a<V>> r2 = r2.f11815c
            r2.getClass()
            Kj.e r0 = new Kj.e
            r0.<init>(r2)
            r1.f11823d = r0
            return
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Set<java.util.Map.Entry<K, V>> a() {
            r1 = this;
            Lj.e r0 = new Lj.e
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Set<K> b() {
            r1 = this;
            Lj.g r0 = new Lj.g
            r0.<init>(r1)
            return r0
    }

    @Override // Jj.a.InterfaceC0080a
    public final Jj.a<K, V> build() {
            r4 = this;
            Lj.c<K, V> r0 = r4.f11820a
            Kj.e<K, Lj.a<V>> r1 = r4.f11823d
            if (r0 == 0) goto L9
            Kj.d<K, V> r4 = r1.f11278a
            return r0
        L9:
            Kj.d<K, V> r0 = r1.f11278a
            Kj.d r0 = r1.f()
            Lj.c r1 = new Lj.c
            java.lang.Object r2 = r4.f11821b
            java.lang.Object r3 = r4.f11822c
            r1.<init>(r2, r3, r0)
            r4.f11820a = r1
            return r1
    }

    @Override // p042bi.AbstractC3144h
    public final int c() {
            r0 = this;
            Kj.e<K, Lj.a<V>> r0 = r0.f11823d
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r2 = this;
            Kj.e<K, Lj.a<V>> r0 = r2.f11823d
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Lb
            r1 = 0
            r2.f11820a = r1
        Lb:
            r0.clear()
            Mj.b r0 = Mj.b.f12592a
            r2.f11821b = r0
            r2.f11822c = r0
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            Kj.e<K, Lj.a<V>> r0 = r0.f11823d
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Collection<V> d() {
            r1 = this;
            Lj.j r0 = new Lj.j
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto L90
        L4:
            boolean r0 = r5 instanceof java.util.Map
            if (r0 != 0) goto La
            goto L8e
        La:
            Kj.e<K, Lj.a<V>> r0 = r4.f11823d
            int r1 = r0.size()
            r2 = r5
            java.util.Map r2 = (java.util.Map) r2
            int r3 = r2.size()
            if (r1 == r3) goto L1b
            goto L8e
        L1b:
            boolean r1 = r2 instanceof Lj.c
            if (r1 == 0) goto L2e
            Kj.s<K, V> r4 = r0.f11280c
            Lj.c r5 = (Lj.c) r5
            Kj.d<K, Lj.a<V>> r5 = r5.f11815c
            Lj.d$a r0 = Lj.d.a.f11824a
            Kj.s<K, V> r5 = r5.f11272a
            boolean r4 = r4.g(r5, r0)
            return r4
        L2e:
            boolean r1 = r2 instanceof Lj.d
            if (r1 == 0) goto L41
            Kj.s<K, V> r4 = r0.f11280c
            Lj.d r5 = (Lj.d) r5
            Kj.e<K, Lj.a<V>> r5 = r5.f11823d
            Kj.s<K, V> r5 = r5.f11280c
            Lj.d$b r0 = Lj.d.b.f11825a
            boolean r4 = r4.g(r5, r0)
            return r4
        L41:
            boolean r1 = r2 instanceof Kj.d
            if (r1 == 0) goto L52
            Kj.s<K, V> r4 = r0.f11280c
            Kj.d r5 = (Kj.d) r5
            Kj.s<K, V> r5 = r5.f11272a
            Lj.d$c r0 = Lj.d.c.f11826a
            boolean r4 = r4.g(r5, r0)
            return r4
        L52:
            boolean r1 = r2 instanceof Kj.e
            if (r1 == 0) goto L63
            Kj.s<K, V> r4 = r0.f11280c
            Kj.e r5 = (Kj.e) r5
            Kj.s<K, V> r5 = r5.f11280c
            Lj.d$d r0 = Lj.d.C0108d.f11827a
            boolean r4 = r4.g(r5, r0)
            return r4
        L63:
            int r5 = r4.c()
            int r0 = r2.size()
            if (r5 != r0) goto L92
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L74
            goto L90
        L74:
            java.util.Set r5 = r2.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L7c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            boolean r0 = Mj.c.a(r4, r0)
            if (r0 != 0) goto L7c
        L8e:
            r4 = 0
            return r4
        L90:
            r4 = 1
            return r4
        L92:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Failed requirement."
            r4.<init>(r5)
            throw r4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(java.lang.Object r1) {
            r0 = this;
            Kj.e<K, Lj.a<V>> r0 = r0.f11823d
            java.lang.Object r0 = r0.get(r1)
            Lj.a r0 = (Lj.a) r0
            if (r0 == 0) goto Ld
            V r0 = r0.f11808a
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r0 = this;
            java.util.Set r0 = r0.entrySet()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K r7, V r8) {
            r6 = this;
            Kj.e<K, Lj.a<V>> r0 = r6.f11823d
            java.lang.Object r1 = r0.get(r7)
            Lj.a r1 = (Lj.a) r1
            r2 = 0
            if (r1 == 0) goto L1f
            V r3 = r1.f11808a
            if (r3 != r8) goto L10
            return r8
        L10:
            r6.f11820a = r2
            Lj.a r6 = new Lj.a
            java.lang.Object r2 = r1.f11809b
            java.lang.Object r1 = r1.f11810c
            r6.<init>(r8, r2, r1)
            r0.put(r7, r6)
            return r3
        L1f:
            r6.f11820a = r2
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L34
            r6.f11821b = r7
            r6.f11822c = r7
            Lj.a r6 = new Lj.a
            r6.<init>(r8)
            r0.put(r7, r6)
            return r2
        L34:
            java.lang.Object r1 = r6.f11822c
            java.lang.Object r3 = r0.get(r1)
            kotlin.jvm.internal.l.d(r3)
            Lj.a r3 = (Lj.a) r3
            Lj.a r4 = new Lj.a
            V r5 = r3.f11808a
            java.lang.Object r3 = r3.f11809b
            r4.<init>(r5, r3, r7)
            r0.put(r1, r4)
            Lj.a r3 = new Lj.a
            r3.<init>(r8, r1)
            r0.put(r7, r3)
            r6.f11822c = r7
            return r2
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r8) {
            r7 = this;
            Kj.e<K, Lj.a<V>> r0 = r7.f11823d
            java.lang.Object r8 = r0.remove(r8)
            Lj.a r8 = (Lj.a) r8
            r1 = 0
            if (r8 != 0) goto Lc
            return r1
        Lc:
            r7.f11820a = r1
            Mj.b r1 = Mj.b.f12592a
            java.lang.Object r2 = r8.f11810c
            java.lang.Object r3 = r8.f11809b
            if (r3 == r1) goto L2c
            java.lang.Object r4 = r0.get(r3)
            kotlin.jvm.internal.l.d(r4)
            Lj.a r4 = (Lj.a) r4
            Lj.a r5 = new Lj.a
            V r6 = r4.f11808a
            java.lang.Object r4 = r4.f11809b
            r5.<init>(r6, r4, r2)
            r0.put(r3, r5)
            goto L2e
        L2c:
            r7.f11821b = r2
        L2e:
            if (r2 == r1) goto L46
            java.lang.Object r7 = r0.get(r2)
            kotlin.jvm.internal.l.d(r7)
            Lj.a r7 = (Lj.a) r7
            Lj.a r1 = new Lj.a
            V r4 = r7.f11808a
            java.lang.Object r7 = r7.f11810c
            r1.<init>(r4, r3, r7)
            r0.put(r2, r1)
            goto L48
        L46:
            r7.f11822c = r3
        L48:
            V r7 = r8.f11808a
            return r7
    }

    @Override // java.util.Map
    public final boolean remove(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Kj.e<K, Lj.a<V>> r0 = r2.f11823d
            java.lang.Object r0 = r0.get(r3)
            Lj.a r0 = (Lj.a) r0
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            V r0 = r0.f11808a
            boolean r4 = kotlin.jvm.internal.l.c(r0, r4)
            if (r4 != 0) goto L15
            return r1
        L15:
            r2.remove(r3)
            r2 = 1
            return r2
    }
}
