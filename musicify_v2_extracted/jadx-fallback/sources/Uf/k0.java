package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0<K, V> extends Uf.B<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Uf.k0<java.lang.Object, java.lang.Object> f22814j = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object f22815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.Object[] f22816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f22818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Uf.k0<V, K> f22819h;

    static {
            Uf.k0 r0 = new Uf.k0
            r0.<init>()
            Uf.k0.f22814j = r0
            return
    }

    public k0() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f22815d = r0
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2.f22816e = r1
            r2.f22817f = r0
            r2.f22818g = r0
            r2.f22819h = r2
            return
    }

    public k0(int r5, java.lang.Object[] r6) {
            r4 = this;
            r4.<init>()
            r4.f22816e = r6
            r4.f22818g = r5
            r0 = 0
            r4.f22817f = r0
            r1 = 2
            if (r5 < r1) goto L12
            int r2 = Uf.L.s(r5)
            goto L13
        L12:
            r2 = r0
        L13:
            java.lang.Object r0 = Uf.m0.k(r6, r5, r2, r0)
            boolean r3 = r0 instanceof java.lang.Object[]
            if (r3 != 0) goto L39
            r4.f22815d = r0
            r0 = 1
            java.lang.Object r0 = Uf.m0.k(r6, r5, r2, r0)
            boolean r2 = r0 instanceof java.lang.Object[]
            if (r2 != 0) goto L2e
            Uf.k0 r1 = new Uf.k0
            r1.<init>(r0, r6, r5, r4)
            r4.f22819h = r1
            return
        L2e:
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r4 = r0[r1]
            Uf.G$a$a r4 = (Uf.G.a.C0235a) r4
            java.lang.IllegalArgumentException r4 = r4.a()
            throw r4
        L39:
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r4 = r0[r1]
            Uf.G$a$a r4 = (Uf.G.a.C0235a) r4
            java.lang.IllegalArgumentException r4 = r4.a()
            throw r4
    }

    public k0(java.lang.Object r1, java.lang.Object[] r2, int r3, Uf.k0<V, K> r4) {
            r0 = this;
            r0.<init>()
            r0.f22815d = r1
            r0.f22816e = r2
            r1 = 1
            r0.f22817f = r1
            r0.f22818g = r3
            r0.f22819h = r4
            return
    }

    @Override // Uf.G
    public final Uf.m0.a c() {
            r4 = this;
            Uf.m0$a r0 = new Uf.m0$a
            int r1 = r4.f22818g
            java.lang.Object[] r2 = r4.f22816e
            int r3 = r4.f22817f
            r0.<init>(r4, r2, r3, r1)
            return r0
    }

    @Override // Uf.G
    public final Uf.m0.b d() {
            r4 = this;
            Uf.m0$c r0 = new Uf.m0$c
            int r1 = r4.f22818g
            java.lang.Object[] r2 = r4.f22816e
            int r3 = r4.f22817f
            r0.<init>(r2, r3, r1)
            Uf.m0$b r1 = new Uf.m0$b
            r1.<init>(r4, r0)
            return r1
    }

    @Override // Uf.G, java.util.Map
    public final V get(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f22815d
            java.lang.Object[] r1 = r3.f22816e
            int r2 = r3.f22818g
            int r3 = r3.f22817f
            java.lang.Object r3 = Uf.m0.l(r0, r1, r2, r3, r4)
            if (r3 != 0) goto Lf
            r3 = 0
        Lf:
            return r3
    }

    @Override // Uf.B
    public final Uf.k0 j() {
            r0 = this;
            Uf.k0<V, K> r0 = r0.f22819h
            return r0
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            int r0 = r0.f22818g
            return r0
    }
}
