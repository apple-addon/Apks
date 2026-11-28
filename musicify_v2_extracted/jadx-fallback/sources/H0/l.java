package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends E0.d<p506z0.C<java.lang.Object>, p506z0.I1<java.lang.Object>> implements p506z0.J0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H0.l f5949d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E0.f<p506z0.C<java.lang.Object>, p506z0.I1<java.lang.Object>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public H0.l f5950g;

        public a(H0.l r3) {
                r2 = this;
                r2.<init>()
                r2.f3019a = r3
                Bh.b r0 = new Bh.b
                r1 = 1
                r0.<init>(r1)
                r2.f3020b = r0
                E0.t<K, V> r0 = r3.f3013a
                r2.f3021c = r0
                int r0 = r3.d()
                r2.f3024f = r0
                r2.f5950g = r3
                return
        }

        @Override // E0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p506z0.C
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                z0.C r2 = (p506z0.C) r2
                boolean r1 = super.containsKey(r2)
                return r1
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p506z0.I1
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                z0.I1 r2 = (p506z0.I1) r2
                boolean r1 = super.containsValue(r2)
                return r1
        }

        @Override // E0.f
        public final /* bridge */ /* synthetic */ E0.d<p506z0.C<java.lang.Object>, p506z0.I1<java.lang.Object>> f() {
                r0 = this;
                H0.l r0 = r0.i()
                return r0
        }

        @Override // E0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ java.lang.Object get(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p506z0.C
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                z0.C r2 = (p506z0.C) r2
                java.lang.Object r1 = super.get(r2)
                z0.I1 r1 = (p506z0.I1) r1
                return r1
        }

        @Override // java.util.Map
        public final /* bridge */ java.lang.Object getOrDefault(java.lang.Object r2, java.lang.Object r3) {
                r1 = this;
                boolean r0 = r2 instanceof p506z0.C
                if (r0 != 0) goto L5
                return r3
            L5:
                z0.C r2 = (p506z0.C) r2
                z0.I1 r3 = (p506z0.I1) r3
                java.lang.Object r1 = super.getOrDefault(r2, r3)
                z0.I1 r1 = (p506z0.I1) r1
                return r1
        }

        public final H0.l i() {
                r3 = this;
                E0.t<K, V> r0 = r3.f3021c
                H0.l r1 = r3.f5950g
                E0.t<K, V> r2 = r1.f3013a
                if (r0 != r2) goto L9
                goto L1c
            L9:
                Bh.b r0 = new Bh.b
                r1 = 1
                r0.<init>(r1)
                r3.f3020b = r0
                H0.l r1 = new H0.l
                E0.t<K, V> r0 = r3.f3021c
                int r2 = r3.c()
                r1.<init>(r0, r2)
            L1c:
                r3.f5950g = r1
                return r1
        }

        @Override // E0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ java.lang.Object remove(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p506z0.C
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                z0.C r2 = (p506z0.C) r2
                java.lang.Object r1 = super.remove(r2)
                z0.I1 r1 = (p506z0.I1) r1
                return r1
        }
    }

    static {
            H0.l r0 = new H0.l
            E0.t r1 = E0.t.f3036e
            r2 = 0
            r0.<init>(r1, r2)
            H0.l.f5949d = r0
            return
    }

    @Override // p506z0.J0
    public final H0.l L0(p506z0.O0 r4, p506z0.I1 r5) {
            r3 = this;
            int r0 = r4.hashCode()
            r1 = 0
            E0.t<K, V> r2 = r3.f3013a
            E0.t$a r4 = r2.u(r0, r1, r4, r5)
            if (r4 != 0) goto Le
            return r3
        Le:
            H0.l r5 = new H0.l
            E0.t<K, V> r0 = r4.f3041a
            int r4 = r4.f3042b
            int r3 = r3.f3014b
            int r3 = r3 + r4
            r5.<init>(r0, r3)
            return r5
    }

    @Override // p506z0.G
    public final <T> T a(p506z0.C<T> r1) {
            r0 = this;
            java.lang.Object r0 = p506z0.H.a(r0, r1)
            return r0
    }

    @Override // E0.d, java.util.Map
    public final /* bridge */ boolean containsKey(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.C
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            z0.C r2 = (p506z0.C) r2
            boolean r1 = super.containsKey(r2)
            return r1
    }

    @Override // p042bi.AbstractC3141e, java.util.Map
    public final /* bridge */ boolean containsValue(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.I1
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            z0.I1 r2 = (p506z0.I1) r2
            boolean r1 = super.containsValue(r2)
            return r1
    }

    @Override // E0.d, java.util.Map
    public final /* bridge */ java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.C
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            z0.C r2 = (p506z0.C) r2
            java.lang.Object r1 = super.get(r2)
            z0.I1 r1 = (p506z0.I1) r1
            return r1
    }

    @Override // java.util.Map
    public final /* bridge */ java.lang.Object getOrDefault(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.C
            if (r0 != 0) goto L5
            return r3
        L5:
            z0.C r2 = (p506z0.C) r2
            z0.I1 r3 = (p506z0.I1) r3
            java.lang.Object r1 = super.getOrDefault(r2, r3)
            z0.I1 r1 = (p506z0.I1) r1
            return r1
    }

    @Override // p506z0.J0
    public final H0.l.a r() {
            r1 = this;
            H0.l$a r0 = new H0.l$a
            r0.<init>(r1)
            return r0
    }
}
