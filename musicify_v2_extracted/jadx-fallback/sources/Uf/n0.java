package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0<E> extends Uf.J<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Uf.n0<java.lang.Object> f22839h = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Uf.i0<E> f22840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Uf.n0.a f22842g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Uf.M<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Uf.n0 f22843d;

        public a(Uf.n0 r1) {
                r0 = this;
                r0.f22843d = r1
                r0.<init>()
                return
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                Uf.n0 r0 = r0.f22843d
                boolean r0 = r0.contains(r1)
                return r0
        }

        @Override // Uf.M
        public final E get(int r2) {
                r1 = this;
                Uf.n0 r1 = r1.f22843d
                Uf.i0<E> r1 = r1.f22840e
                int r0 = r1.f22795c
                F3.m.s(r2, r0)
                java.lang.Object[] r1 = r1.f22793a
                r1 = r1[r2]
                return r1
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
                r0 = this;
                Uf.n0 r0 = r0.f22843d
                Uf.i0<E> r0 = r0.f22840e
                int r0 = r0.f22795c
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object[] f22844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22845b;

        public b(Uf.n0 r5) {
                r4 = this;
                r4.<init>()
                Uf.L r0 = r5.u()
                int r0 = r0.size()
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r4.f22844a = r1
                int[] r0 = new int[r0]
                r4.f22845b = r0
                Uf.L r5 = r5.u()
                java.util.Iterator r5 = r5.iterator()
                r0 = 0
            L1c:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L3b
                java.lang.Object r1 = r5.next()
                Uf.f0$a r1 = (Uf.f0.a) r1
                java.lang.Object[] r2 = r4.f22844a
                java.lang.Object r3 = r1.a()
                r2[r0] = r3
                int[] r2 = r4.f22845b
                int r1 = r1.getCount()
                r2[r0] = r1
                int r0 = r0 + 1
                goto L1c
            L3b:
                return
        }

        public java.lang.Object readResolve() {
                r6 = this;
                java.lang.Object[] r0 = r6.f22844a
                int r1 = r0.length
                Uf.i0 r2 = new Uf.i0
                r2.<init>()
                r2.e(r1)
                r1 = 0
            Lc:
                int r3 = r0.length
                if (r1 >= r3) goto L26
                r3 = r0[r1]
                int[] r4 = r6.f22845b
                r4 = r4[r1]
                if (r4 != 0) goto L18
                goto L23
            L18:
                r3.getClass()
                int r5 = r2.b(r3)
                int r5 = r5 + r4
                r2.f(r5, r3)
            L23:
                int r1 = r1 + 1
                goto Lc
            L26:
                int r6 = r2.f22795c
                if (r6 != 0) goto L2f
                int r6 = Uf.J.f22695d
                Uf.n0<java.lang.Object> r6 = Uf.n0.f22839h
                return r6
            L2f:
                Uf.n0 r6 = new Uf.n0
                r6.<init>(r2)
                return r6
        }
    }

    static {
            Uf.n0 r0 = new Uf.n0
            Uf.i0 r1 = new Uf.i0
            r1.<init>()
            r2 = 3
            r1.e(r2)
            r0.<init>(r1)
            Uf.n0.f22839h = r0
            return
    }

    public n0(Uf.i0<E> r6) {
            r5 = this;
            r5.<init>()
            r5.f22840e = r6
            r0 = 0
            r2 = 0
        L8:
            int r3 = r6.f22795c
            if (r2 >= r3) goto L15
            int r3 = r6.c(r2)
            long r3 = (long) r3
            long r0 = r0 + r3
            int r2 = r2 + 1
            goto L8
        L15:
            int r6 = Yf.b.m1(r0)
            r5.f22841f = r6
            return
    }

    @Override // Uf.J, Uf.f0
    public final /* bridge */ /* synthetic */ java.util.Set e0() {
            r0 = this;
            Uf.L r0 = r0.s()
            return r0
    }

    @Override // Uf.C
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Uf.J
    public final Uf.L<E> s() {
            r1 = this;
            Uf.n0$a r0 = r1.f22842g
            if (r0 != 0) goto Lb
            Uf.n0$a r0 = new Uf.n0$a
            r0.<init>(r1)
            r1.f22842g = r0
        Lb:
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
            r0 = this;
            int r0 = r0.f22841f
            return r0
    }

    @Override // Uf.f0
    public final int v0(java.lang.Object r1) {
            r0 = this;
            Uf.i0<E> r0 = r0.f22840e
            int r0 = r0.b(r1)
            return r0
    }

    @Override // Uf.J, Uf.C
    public java.lang.Object writeReplace() {
            r1 = this;
            Uf.n0$b r0 = new Uf.n0$b
            r0.<init>(r1)
            return r0
    }

    @Override // Uf.J
    public final Uf.i0.a y(int r2) {
            r1 = this;
            Uf.i0<E> r1 = r1.f22840e
            int r0 = r1.f22795c
            F3.m.s(r2, r0)
            Uf.i0$a r0 = new Uf.i0$a
            r0.<init>(r1, r2)
            return r0
    }
}
