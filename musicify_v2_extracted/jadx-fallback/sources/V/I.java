package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements V.InterfaceC2523n, W.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f23009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O1.n f23012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.List<p252m1.y0> f23015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f23016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f23017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final W.A<V.I> f23018k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f23019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f23020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f23021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f23022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f23023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f23024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f23025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f23026t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f23027u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f23028v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23029x;

    public I() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public I(int r1, java.lang.Object r2, int r3, int r4, O1.n r5, int r6, int r7, java.util.List r8, long r9, java.lang.Object r11, W.A r12, long r13, int r15, int r16) {
            r0 = this;
            r0.<init>()
            r0.f23008a = r1
            r0.f23009b = r2
            r1 = 1
            r0.f23010c = r1
            r0.f23011d = r3
            r0.f23012e = r5
            r0.f23013f = r6
            r0.f23014g = r7
            r0.f23015h = r8
            r0.f23016i = r9
            r0.f23017j = r11
            r0.f23018k = r12
            r0.l = r13
            r0.f23019m = r15
            r1 = r16
            r0.f23020n = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f23023q = r1
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
            r5 = r3
        L30:
            if (r3 >= r1) goto L48
            java.lang.Object r6 = r8.get(r3)
            m1.y0 r6 = (p252m1.y0) r6
            boolean r7 = r0.f23010c
            if (r7 == 0) goto L3f
            int r6 = r6.f65020b
            goto L41
        L3f:
            int r6 = r6.f65019a
        L41:
            int r5 = java.lang.Math.max(r5, r6)
            int r3 = r3 + 1
            goto L30
        L48:
            r0.f23021o = r5
            int r4 = r4 + r5
            if (r4 >= 0) goto L4e
            goto L4f
        L4e:
            r2 = r4
        L4f:
            r0.f23022p = r2
            boolean r1 = r0.f23010c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r1 == 0) goto L65
            int r1 = r0.f23011d
            long r6 = (long) r1
            long r6 = r6 << r4
            long r4 = (long) r5
            long r1 = r4 & r2
            long r1 = r1 | r6
            goto L6e
        L65:
            int r1 = r0.f23011d
            long r5 = (long) r5
            long r4 = r5 << r4
            long r6 = (long) r1
            long r1 = r6 & r2
            long r1 = r1 | r4
        L6e:
            r0.f23026t = r1
            r1 = 0
            r0.f23027u = r1
            r1 = -1
            r0.f23028v = r1
            r0.w = r1
            return
    }

    @Override // V.InterfaceC2523n
    public final long a() {
            r2 = this;
            long r0 = r2.f23026t
            return r0
    }

    @Override // W.Y
    public final int b() {
            r0 = this;
            java.util.List<m1.y0> r0 = r0.f23015h
            int r0 = r0.size()
            return r0
    }

    @Override // W.Y
    public final long c() {
            r2 = this;
            long r0 = r2.l
            return r0
    }

    @Override // V.InterfaceC2523n
    public final long d() {
            r2 = this;
            long r0 = r2.f23027u
            return r0
    }

    @Override // W.Y
    public final int e() {
            r0 = this;
            int r0 = r0.f23020n
            return r0
    }

    @Override // V.InterfaceC2523n
    public final int f() {
            r0 = this;
            int r0 = r0.f23028v
            return r0
    }

    @Override // W.Y
    public final boolean g() {
            r0 = this;
            boolean r0 = r0.f23010c
            return r0
    }

    @Override // V.InterfaceC2523n, W.Y
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f23008a
            return r0
    }

    @Override // V.InterfaceC2523n, W.Y
    public final java.lang.Object getKey() {
            r0 = this;
            java.lang.Object r0 = r0.f23009b
            return r0
    }

    @Override // V.InterfaceC2523n
    public final int h() {
            r0 = this;
            int r0 = r0.w
            return r0
    }

    @Override // W.Y
    public final void i(int r8, int r9, int r10, int r11) {
            r7 = this;
            r5 = -1
            r6 = -1
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.q(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // W.Y
    public final int j() {
            r0 = this;
            int r0 = r0.f23022p
            return r0
    }

    @Override // W.Y
    public final java.lang.Object k(int r1) {
            r0 = this;
            java.util.List<m1.y0> r0 = r0.f23015h
            java.lang.Object r0 = r0.get(r1)
            m1.y0 r0 = (p252m1.y0) r0
            java.lang.Object r0 = r0.d()
            return r0
    }

    @Override // W.Y
    public final void l() {
            r1 = this;
            r0 = 1
            r1.f23029x = r0
            return
    }

    @Override // W.Y
    public final long m(int r1) {
            r0 = this;
            long r0 = r0.f23027u
            return r0
    }

    @Override // W.Y
    public final int n() {
            r0 = this;
            int r0 = r0.f23019m
            return r0
    }

    public final int o(long r3) {
            r2 = this;
            boolean r2 = r2.f23010c
            if (r2 == 0) goto Ld
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r3 & r0
        Lb:
            int r2 = (int) r2
            return r2
        Ld:
            r2 = 32
            long r2 = r3 >> r2
            goto Lb
    }

    public final void p(m1.y0.a r18, boolean r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f23023q
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r3) goto Lb
            goto L10
        Lb:
            java.lang.String r2 = "position() should be called first"
            R.d.a(r2)
        L10:
            java.util.List<m1.y0> r2 = r0.f23015h
            int r3 = r2.size()
            r4 = 0
        L17:
            if (r4 >= r3) goto Lce
            java.lang.Object r5 = r2.get(r4)
            m1.y0 r5 = (p252m1.y0) r5
            int r6 = r0.f23024r
            boolean r7 = r0.f23010c
            if (r7 == 0) goto L28
            int r8 = r5.f65020b
            goto L2a
        L28:
            int r8 = r5.f65019a
        L2a:
            int r6 = r6 - r8
            int r8 = r0.f23025s
            long r9 = r0.f23027u
            W.A<V.I> r11 = r0.f23018k
            java.lang.Object r12 = r0.f23009b
            W.s r11 = r11.a(r4, r12)
            r12 = 0
            if (r11 == 0) goto L96
            if (r19 == 0) goto L42
            r11.f24596r = r9
            r15 = r2
            r16 = r3
            goto L93
        L42:
            long r13 = r11.f24596r
            r15 = r2
            r16 = r3
            long r2 = W.C2659s.f24578s
            boolean r2 = O1.j.b(r13, r2)
            if (r2 != 0) goto L52
            long r2 = r11.f24596r
            goto L53
        L52:
            r2 = r9
        L53:
            z0.C0 r13 = r11.f24595q
            java.lang.Object r13 = r13.getValue()
            O1.j r13 = (O1.j) r13
            long r13 = r13.f14400a
            long r2 = O1.j.d(r2, r13)
            int r13 = r0.o(r9)
            if (r13 > r6) goto L6d
            int r13 = r0.o(r2)
            if (r13 <= r6) goto L79
        L6d:
            int r6 = r0.o(r9)
            if (r6 < r8) goto L92
            int r6 = r0.o(r2)
            if (r6 < r8) goto L92
        L79:
            z0.C0 r6 = r11.f24587h
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L92
            W.y r6 = new W.y
            r6.<init>(r11, r12)
            r8 = 3
            Nj.G r9 = r11.f24580a
            Nj.C1699g.c(r9, r12, r12, r6, r8)
        L92:
            r9 = r2
        L93:
            Y0.e r12 = r11.f24592n
            goto L99
        L96:
            r15 = r2
            r16 = r3
        L99:
            long r2 = r0.f23016i
            long r2 = O1.j.d(r9, r2)
            if (r19 != 0) goto La5
            if (r11 == 0) goto La5
            r11.f24591m = r2
        La5:
            if (r7 == 0) goto Lbe
            if (r12 == 0) goto Lba
            r1.getClass()
            m1.y0.a.b(r1, r5)
            long r6 = r5.f65023e
            long r2 = O1.j.d(r2, r6)
            r6 = 0
            r5.W(r2, r6, r12)
            goto Lc7
        Lba:
            m1.y0.a.q(r1, r5, r2)
            goto Lc7
        Lbe:
            if (r12 == 0) goto Lc4
            m1.y0.a.n(r1, r5, r2, r12)
            goto Lc7
        Lc4:
            m1.y0.a.m(r1, r5, r2)
        Lc7:
            int r4 = r4 + 1
            r2 = r15
            r3 = r16
            goto L17
        Lce:
            return
    }

    public final void q(int r6, int r7, int r8, int r9, int r10, int r11) {
            r5 = this;
            boolean r0 = r5.f23010c
            if (r0 == 0) goto L6
            r1 = r9
            goto L7
        L6:
            r1 = r8
        L7:
            r5.f23023q = r1
            if (r0 == 0) goto Lc
            goto Ld
        Lc:
            r8 = r9
        Ld:
            if (r0 == 0) goto L1a
            O1.n r9 = r5.f23012e
            O1.n r2 = O1.n.Rtl
            if (r9 != r2) goto L1a
            int r8 = r8 - r7
            int r7 = r5.f23011d
            int r7 = r8 - r7
        L1a:
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 32
            if (r0 == 0) goto L2a
            long r3 = (long) r7
            long r2 = r3 << r2
            long r6 = (long) r6
        L27:
            long r6 = r6 & r8
            long r6 = r6 | r2
            goto L2f
        L2a:
            long r3 = (long) r6
            long r2 = r3 << r2
            long r6 = (long) r7
            goto L27
        L2f:
            r5.f23027u = r6
            r5.f23028v = r10
            r5.w = r11
            int r6 = r5.f23013f
            int r6 = -r6
            r5.f23024r = r6
            int r6 = r5.f23014g
            int r1 = r1 + r6
            r5.f23025s = r1
            return
    }
}
