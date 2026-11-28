package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements U.InterfaceC2412l, W.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p252m1.y0> f21560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0.e.a f21562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O0.e.b f21563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O1.n f21564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Object f21569k;
    public final java.lang.Object l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final W.A<U.A> f21570m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f21571n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f21572o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f21573p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f21574q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f21575r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f21576s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f21577t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f21578u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21579v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f21580x;

    public A() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public A(int r4, java.util.List r5, boolean r6, O0.e.a r7, O0.e.b r8, O1.n r9, int r10, int r11, int r12, long r13, java.lang.Object r15, java.lang.Object r16, W.A r17, long r18) {
            r3 = this;
            r3.<init>()
            r3.f21559a = r4
            r3.f21560b = r5
            r3.f21561c = r6
            r3.f21562d = r7
            r3.f21563e = r8
            r3.f21564f = r9
            r3.f21565g = r10
            r3.f21566h = r11
            r3.f21567i = r12
            r3.f21568j = r13
            r3.f21569k = r15
            r4 = r16
            r3.l = r4
            r4 = r17
            r3.f21570m = r4
            r6 = r18
            r3.f21571n = r6
            r4 = 1
            r3.f21574q = r4
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.f21578u = r4
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r6 = 0
            r7 = r6
            r8 = r7
            r9 = r8
        L37:
            if (r7 >= r4) goto L57
            java.lang.Object r0 = r5.get(r7)
            m1.y0 r0 = (p252m1.y0) r0
            boolean r1 = r3.f21561c
            if (r1 == 0) goto L46
            int r2 = r0.f65020b
            goto L48
        L46:
            int r2 = r0.f65019a
        L48:
            int r8 = r8 + r2
            if (r1 != 0) goto L4e
            int r0 = r0.f65020b
            goto L50
        L4e:
            int r0 = r0.f65019a
        L50:
            int r9 = java.lang.Math.max(r9, r0)
            int r7 = r7 + 1
            goto L37
        L57:
            r3.f21573p = r8
            int r4 = r3.f21567i
            int r8 = r8 + r4
            if (r8 >= 0) goto L5f
            goto L60
        L5f:
            r6 = r8
        L60:
            r3.f21575r = r6
            r3.f21576s = r9
            java.util.List<m1.y0> r4 = r3.f21560b
            int r4 = r4.size()
            int r4 = r4 * 2
            int[] r4 = new int[r4]
            r3.f21580x = r4
            return
    }

    @Override // U.InterfaceC2412l
    public final int a() {
            r0 = this;
            int r0 = r0.f21572o
            return r0
    }

    @Override // W.Y
    public final int b() {
            r0 = this;
            java.util.List<m1.y0> r0 = r0.f21560b
            int r0 = r0.size()
            return r0
    }

    @Override // W.Y
    public final long c() {
            r2 = this;
            long r0 = r2.f21571n
            return r0
    }

    public final int d(long r3) {
            r2 = this;
            boolean r2 = r2.f21561c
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

    @Override // W.Y
    public final int e() {
            r0 = this;
            int r0 = r0.f21574q
            return r0
    }

    public final void f(m1.y0.a r18, boolean r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f21578u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r3) goto Lb
            goto L10
        Lb:
            java.lang.String r2 = "position() should be called first"
            R.d.a(r2)
        L10:
            java.util.List<m1.y0> r2 = r0.f21560b
            int r3 = r2.size()
            r4 = 0
        L17:
            if (r4 >= r3) goto Lce
            java.lang.Object r5 = r2.get(r4)
            m1.y0 r5 = (p252m1.y0) r5
            int r6 = r0.f21579v
            boolean r7 = r0.f21561c
            if (r7 == 0) goto L28
            int r8 = r5.f65020b
            goto L2a
        L28:
            int r8 = r5.f65019a
        L2a:
            int r6 = r6 - r8
            int r8 = r0.w
            long r9 = r0.m(r4)
            W.A<U.A> r11 = r0.f21570m
            java.lang.Object r12 = r0.f21569k
            W.s r11 = r11.a(r4, r12)
            r12 = 0
            if (r11 == 0) goto L96
            if (r19 == 0) goto L44
            r11.f24596r = r9
            r15 = r2
            r16 = r3
            goto L93
        L44:
            long r13 = r11.f24596r
            r15 = r2
            r16 = r3
            long r2 = W.C2659s.f24578s
            boolean r2 = O1.j.b(r13, r2)
            if (r2 != 0) goto L53
            long r9 = r11.f24596r
        L53:
            z0.C0 r2 = r11.f24595q
            java.lang.Object r2 = r2.getValue()
            O1.j r2 = (O1.j) r2
            long r2 = r2.f14400a
            long r2 = O1.j.d(r9, r2)
            int r13 = r0.d(r9)
            if (r13 > r6) goto L6d
            int r13 = r0.d(r2)
            if (r13 <= r6) goto L79
        L6d:
            int r6 = r0.d(r9)
            if (r6 < r8) goto L92
            int r6 = r0.d(r2)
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
            long r2 = r0.f21568j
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

    @Override // W.Y
    public final boolean g() {
            r0 = this;
            boolean r0 = r0.f21561c
            return r0
    }

    @Override // U.InterfaceC2412l, W.Y
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f21559a
            return r0
    }

    @Override // U.InterfaceC2412l, W.Y
    public final java.lang.Object getKey() {
            r0 = this;
            java.lang.Object r0 = r0.f21569k
            return r0
    }

    @Override // U.InterfaceC2412l
    public final int getSize() {
            r0 = this;
            int r0 = r0.f21573p
            return r0
    }

    public final void h(int r11, int r12, int r13) {
            r10 = this;
            r10.f21572o = r11
            boolean r0 = r10.f21561c
            if (r0 == 0) goto L8
            r1 = r13
            goto L9
        L8:
            r1 = r12
        L9:
            r10.f21578u = r1
            java.util.List<m1.y0> r1 = r10.f21560b
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
        L15:
            if (r3 >= r2) goto L65
            java.lang.Object r4 = r1.get(r3)
            m1.y0 r4 = (p252m1.y0) r4
            int r5 = r3 * 2
            int[] r6 = r10.f21580x
            if (r0 == 0) goto L44
            O0.e$a r7 = r10.f21562d
            if (r7 == 0) goto L39
            int r8 = r4.f65019a
            O1.n r9 = r10.f21564f
            int r7 = r7.a(r8, r12, r9)
            r6[r5] = r7
            int r5 = r5 + 1
            r6[r5] = r11
            int r4 = r4.f65020b
        L37:
            int r11 = r11 + r4
            goto L57
        L39:
            java.lang.String r10 = "null horizontalAlignment when isVertical == true"
            R.d.b(r10)
            ai.h r10 = new ai.h
            r10.<init>()
            throw r10
        L44:
            r6[r5] = r11
            int r5 = r5 + 1
            O0.e$b r7 = r10.f21563e
            if (r7 == 0) goto L5a
            int r8 = r4.f65020b
            int r7 = r7.a(r8, r13)
            r6[r5] = r7
            int r4 = r4.f65019a
            goto L37
        L57:
            int r3 = r3 + 1
            goto L15
        L5a:
            java.lang.String r10 = "null verticalAlignment when isVertical == false"
            R.d.b(r10)
            ai.h r10 = new ai.h
            r10.<init>()
            throw r10
        L65:
            int r11 = r10.f21565g
            int r11 = -r11
            r10.f21579v = r11
            int r11 = r10.f21578u
            int r12 = r10.f21566h
            int r11 = r11 + r12
            r10.w = r11
            return
    }

    @Override // W.Y
    public final void i(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.h(r1, r3, r4)
            return
    }

    @Override // W.Y
    public final int j() {
            r0 = this;
            int r0 = r0.f21575r
            return r0
    }

    @Override // W.Y
    public final java.lang.Object k(int r1) {
            r0 = this;
            java.util.List<m1.y0> r0 = r0.f21560b
            java.lang.Object r0 = r0.get(r1)
            m1.y0 r0 = (p252m1.y0) r0
            java.lang.Object r0 = r0.d()
            return r0
    }

    @Override // W.Y
    public final void l() {
            r1 = this;
            r0 = 1
            r1.f21577t = r0
            return
    }

    @Override // W.Y
    public final long m(int r6) {
            r5 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 32
            if (r6 != 0) goto L27
            java.util.List<m1.y0> r3 = r5.f21560b
            int r3 = r3.size()
            if (r3 != 0) goto L27
            boolean r6 = r5.f21561c
            r3 = 0
            if (r6 == 0) goto L1f
            int r5 = r5.f21572o
            long r3 = (long) r3
            long r2 = r3 << r2
            long r5 = (long) r5
            long r5 = r5 & r0
            long r5 = r5 | r2
            return r5
        L1f:
            int r5 = r5.f21572o
            long r5 = (long) r5
            long r5 = r5 << r2
            long r2 = (long) r3
            long r0 = r0 & r2
            long r5 = r5 | r0
            return r5
        L27:
            int r6 = r6 * 2
            int[] r5 = r5.f21580x
            r3 = r5[r6]
            int r6 = r6 + 1
            r5 = r5[r6]
            long r3 = (long) r3
            long r2 = r3 << r2
            long r5 = (long) r5
            long r5 = r5 & r0
            long r5 = r5 | r2
            return r5
    }

    @Override // W.Y
    public final int n() {
            r0 = this;
            r0 = 0
            return r0
    }
}
