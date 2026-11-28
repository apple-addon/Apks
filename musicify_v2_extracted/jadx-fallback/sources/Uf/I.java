package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I<K, V> extends Uf.AbstractC2487m<K, V> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Uf.m0 f22690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22691f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends Uf.C<java.util.Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uf.I<K, V> f22692b;

        public a(Uf.I<K, V> r1) {
                r0 = this;
                r0.<init>()
                r0.f22692b = r1
                return
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.util.Map.Entry
                if (r0 == 0) goto L15
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r0 = r2.getKey()
                java.lang.Object r2 = r2.getValue()
                Uf.I<K, V> r1 = r1.f22692b
                boolean r1 = r1.c(r0, r2)
                return r1
            L15:
                r1 = 0
                return r1
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
                r0 = this;
                Uf.z0 r0 = r0.r()
                return r0
        }

        @Override // Uf.C
        public final Uf.z0<java.util.Map.Entry<K, V>> r() {
                r1 = this;
                Uf.I<K, V> r1 = r1.f22692b
                r1.getClass()
                Uf.H r0 = new Uf.H
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
                r0 = this;
                Uf.I<K, V> r0 = r0.f22692b
                int r0 = r0.f22691f
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Uf.r0.a<Uf.I> f22693a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Uf.r0.a<Uf.I> f22694b = null;

        static {
                java.lang.String r0 = "map"
                java.lang.Class<Uf.I> r1 = Uf.I.class
                Uf.r0$a r0 = Uf.r0.a(r1, r0)
                Uf.I.b.f22693a = r0
                java.lang.String r0 = "size"
                Uf.r0$a r0 = Uf.r0.a(r1, r0)
                Uf.I.b.f22694b = r0
                return
        }
    }

    public I(Uf.m0 r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f22690e = r1
            r0.f22691f = r2
            return
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    public java.util.Collection a() {
            r0 = this;
            java.util.Collection r0 = super.a()
            Uf.C r0 = (Uf.C) r0
            return r0
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    public final java.util.Map b() {
            r0 = this;
            Uf.m0 r0 = r0.f22690e
            return r0
    }

    @Override // Uf.Z
    @java.lang.Deprecated
    public final void clear() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Uf.AbstractC2484j
    public final boolean d(java.lang.Object r1) {
            r0 = this;
            if (r1 == 0) goto La
            boolean r0 = super.d(r1)
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Map<K, java.util.Collection<V>> e() {
            r1 = this;
            java.lang.AssertionError r1 = new java.lang.AssertionError
            java.lang.String r0 = "should never be called"
            r1.<init>(r0)
            throw r1
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Collection f() {
            r1 = this;
            Uf.I$a r0 = new Uf.I$a
            r0.<init>(r1)
            return r0
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Set<K> g() {
            r1 = this;
            java.lang.AssertionError r1 = new java.lang.AssertionError
            java.lang.String r0 = "unreachable"
            r1.<init>(r0)
            throw r1
    }

    @Override // Uf.Z
    public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object r1) {
            r0 = this;
            Uf.C r0 = r0.i(r1)
            return r0
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Iterator h() {
            r1 = this;
            Uf.H r0 = new Uf.H
            r0.<init>(r1)
            return r0
    }

    public abstract Uf.C<V> i(K r1);

    @Override // Uf.AbstractC2484j, Uf.Z
    public final java.util.Set keySet() {
            r0 = this;
            Uf.m0 r0 = r0.f22690e
            Uf.L r0 = r0.h()
            return r0
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    @java.lang.Deprecated
    public final boolean remove(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Uf.Z
    public final int size() {
            r0 = this;
            int r0 = r0.f22691f
            return r0
    }
}
