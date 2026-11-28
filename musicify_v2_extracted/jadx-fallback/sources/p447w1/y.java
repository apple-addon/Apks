package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.i.c f80186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f80187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p291o1.E f80188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p447w1.C6562q f80189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f80190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p447w1.y f80191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f80192g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends O0.i.c implements p291o1.G0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.n f80193L;

        public a(p308oi.l<? super p447w1.L, kotlin.Unit> r1) {
                r0 = this;
                kotlin.jvm.internal.n r1 = (kotlin.jvm.internal.n) r1
                r0.f80193L = r1
                r0.<init>()
                return
        }

        @Override // p291o1.G0
        public final void I0(p447w1.L r1) {
                r0 = this;
                kotlin.jvm.internal.n r0 = r0.f80193L
                r0.invoke(r1)
                return
        }
    }

    public y(O0.i.c r1, boolean r2, p291o1.E r3, p447w1.C6562q r4) {
            r0 = this;
            r0.<init>()
            r0.f80186a = r1
            r0.f80187b = r2
            r0.f80188c = r3
            r0.f80189d = r4
            int r1 = r3.f66480b
            r0.f80192g = r1
            return
    }

    public static /* synthetic */ java.util.List j(int r3, p447w1.y r4) {
            r0 = r3 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La
            boolean r0 = r4.f80187b
            r0 = r0 ^ r2
            goto Lb
        La:
            r0 = r1
        Lb:
            r3 = r3 & 2
            if (r3 == 0) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            java.util.List r3 = r4.i(r0, r1)
            return r3
    }

    public final U0.d a(p291o1.AbstractC5558d0 r11) {
            r10 = this;
            w1.y r10 = r10.l()
            if (r10 != 0) goto L9
            U0.d r10 = U0.d.f21744e
            return r10
        L9:
            o1.E r0 = r10.f80188c
            o1.b0 r0 = r0.f66494i0
            O0.i$c r0 = r0.f66680f
            int r1 = r0.f14370d
            r2 = 8
            r1 = r1 & r2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L75
        L18:
            if (r0 == 0) goto L75
            int r1 = r0.f14369c
            r1 = r1 & r2
            if (r1 == 0) goto L6d
            r1 = r0
            r5 = r4
        L21:
            if (r1 == 0) goto L6d
            boolean r6 = r1 instanceof p291o1.G0
            if (r6 == 0) goto L31
            r6 = r1
            o1.G0 r6 = (p291o1.G0) r6
            boolean r6 = r6.w()
            if (r6 == 0) goto L68
            goto L76
        L31:
            int r6 = r1.f14369c
            r6 = r6 & r2
            if (r6 == 0) goto L68
            boolean r6 = r1 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L68
            r6 = r1
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L41:
            if (r6 == 0) goto L65
            int r9 = r6.f14369c
            r9 = r9 & r2
            if (r9 == 0) goto L62
            int r8 = r8 + 1
            if (r8 != r3) goto L4e
            r1 = r6
            goto L62
        L4e:
            if (r5 != 0) goto L59
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L59:
            if (r1 == 0) goto L5f
            r5.e(r1)
            r1 = r4
        L5f:
            r5.e(r6)
        L62:
            O0.i$c r6 = r6.f14372f
            goto L41
        L65:
            if (r8 != r3) goto L68
            goto L21
        L68:
            O0.i$c r1 = p291o1.C5571k.b(r5)
            goto L21
        L6d:
            int r1 = r0.f14370d
            r1 = r1 & r2
            if (r1 == 0) goto L75
            O0.i$c r0 = r0.f14372f
            goto L18
        L75:
            r1 = r4
        L76:
            o1.G0 r1 = (p291o1.G0) r1
            if (r1 == 0) goto L7e
            o1.d0 r4 = p291o1.C5571k.e(r1, r2)
        L7e:
            if (r4 != 0) goto L85
            U0.d r10 = r10.a(r11)
            return r10
        L85:
            U0.d r10 = r4.N(r11, r3)
            return r10
    }

    public final p447w1.y b(p447w1.C6557l r6, p308oi.l<? super p447w1.L, kotlin.Unit> r7) {
            r5 = this;
            w1.q r0 = new w1.q
            r0.<init>()
            r1 = 0
            r0.f80180c = r1
            r0.f80181d = r1
            r7.invoke(r0)
            w1.y r2 = new w1.y
            w1.y$a r3 = new w1.y$a
            r3.<init>(r7)
            o1.E r7 = new o1.E
            int r4 = r5.f80192g
            if (r6 == 0) goto L1f
            r6 = 1000000000(0x3b9aca00, float:0.0047237873)
        L1d:
            int r4 = r4 + r6
            goto L23
        L1f:
            r6 = 2000000000(0x77359400, float:3.682842E33)
            goto L1d
        L23:
            r6 = 1
            r7.<init>(r6, r4)
            r2.<init>(r3, r1, r7, r0)
            r2.f80190e = r6
            r2.f80191f = r5
            return r2
    }

    public final void c(p291o1.E r6, java.util.ArrayList r7) {
            r5 = this;
            B0.c r6 = r6.J()
            T[] r0 = r6.f755a
            int r6 = r6.f757c
            r1 = 0
        L9:
            if (r1 >= r6) goto L33
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            boolean r3 = r2.b()
            if (r3 == 0) goto L30
            boolean r3 = r2.f66507t0
            if (r3 != 0) goto L30
            o1.b0 r3 = r2.f66494i0
            r4 = 8
            boolean r3 = r3.d(r4)
            if (r3 == 0) goto L2d
            boolean r3 = r5.f80187b
            w1.y r2 = p447w1.z.a(r2, r3)
            r7.add(r2)
            goto L30
        L2d:
            r5.c(r2, r7)
        L30:
            int r1 = r1 + 1
            goto L9
        L33:
            return
    }

    public final p291o1.AbstractC5558d0 d() {
            r1 = this;
            boolean r0 = r1.f80190e
            if (r0 == 0) goto L11
            w1.y r1 = r1.l()
            if (r1 == 0) goto Lf
            o1.d0 r1 = r1.d()
            return r1
        Lf:
            r1 = 0
            return r1
        L11:
            o1.G0 r0 = r1.f()
            if (r0 == 0) goto L1e
            r1 = 8
            o1.d0 r1 = p291o1.C5571k.e(r0, r1)
            return r1
        L1e:
            o1.E r1 = r1.f80188c
            o1.b0 r1 = r1.f66494i0
            o1.v r1 = r1.f66677c
            return r1
    }

    public final void e(java.util.ArrayList r4, java.util.ArrayList r5) {
            r3 = this;
            int r0 = r4.size()
            r1 = 0
            r3.q(r4, r1)
            int r3 = r4.size()
        Lc:
            if (r0 >= r3) goto L2a
            java.lang.Object r1 = r4.get(r0)
            w1.y r1 = (p447w1.y) r1
            boolean r2 = r1.n()
            if (r2 == 0) goto L1e
            r5.add(r1)
            goto L27
        L1e:
            w1.q r2 = r1.f80189d
            boolean r2 = r2.f80181d
            if (r2 != 0) goto L27
            r1.e(r4, r5)
        L27:
            int r0 = r0 + 1
            goto Lc
        L2a:
            return
    }

    public final p291o1.G0 f() {
            r10 = this;
            w1.q r0 = r10.f80189d
            boolean r0 = r0.f80180c
            r1 = 1
            r2 = 16
            o1.E r10 = r10.f80188c
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L82
            o1.b0 r10 = r10.f66494i0
            O0.i$c r10 = r10.f66680f
            int r0 = r10.f14370d
            r0 = r0 & 8
            if (r0 == 0) goto Lea
            r0 = r4
        L18:
            if (r10 == 0) goto L7f
            int r5 = r10.f14369c
            r5 = r5 & 8
            if (r5 == 0) goto L76
            r5 = r10
            r6 = r4
        L22:
            if (r5 == 0) goto L76
            boolean r7 = r5 instanceof p291o1.G0
            if (r7 == 0) goto L3b
            o1.G0 r5 = (p291o1.G0) r5
            boolean r7 = r5.w()
            if (r7 == 0) goto L71
            boolean r7 = r5.X1()
            if (r7 == 0) goto L37
            return r5
        L37:
            if (r0 != 0) goto L71
            r0 = r5
            goto L71
        L3b:
            int r7 = r5.f14369c
            r7 = r7 & 8
            if (r7 == 0) goto L71
            boolean r7 = r5 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L71
            r7 = r5
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = r3
        L4b:
            if (r7 == 0) goto L6e
            int r9 = r7.f14369c
            r9 = r9 & 8
            if (r9 == 0) goto L6b
            int r8 = r8 + 1
            if (r8 != r1) goto L59
            r5 = r7
            goto L6b
        L59:
            if (r6 != 0) goto L62
            B0.c r6 = new B0.c
            O0.i$c[] r9 = new O0.i.c[r2]
            r6.<init>(r3, r9)
        L62:
            if (r5 == 0) goto L68
            r6.e(r5)
            r5 = r4
        L68:
            r6.e(r7)
        L6b:
            O0.i$c r7 = r7.f14372f
            goto L4b
        L6e:
            if (r8 != r1) goto L71
            goto L22
        L71:
            O0.i$c r5 = p291o1.C5571k.b(r6)
            goto L22
        L76:
            int r5 = r10.f14370d
            r5 = r5 & 8
            if (r5 == 0) goto L7f
            O0.i$c r10 = r10.f14372f
            goto L18
        L7f:
            r4 = r0
            goto Lea
        L82:
            o1.b0 r10 = r10.f66494i0
            O0.i$c r10 = r10.f66680f
            int r0 = r10.f14370d
            r0 = r0 & 8
            if (r0 == 0) goto Lea
        L8c:
            if (r10 == 0) goto Lea
            int r0 = r10.f14369c
            r0 = r0 & 8
            if (r0 == 0) goto Le1
            r0 = r10
            r5 = r4
        L96:
            if (r0 == 0) goto Le1
            boolean r6 = r0 instanceof p291o1.G0
            if (r6 == 0) goto La6
            r6 = r0
            o1.G0 r6 = (p291o1.G0) r6
            boolean r6 = r6.w()
            if (r6 == 0) goto Ldc
            goto L7f
        La6:
            int r6 = r0.f14369c
            r6 = r6 & 8
            if (r6 == 0) goto Ldc
            boolean r6 = r0 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto Ldc
            r6 = r0
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = r3
        Lb6:
            if (r6 == 0) goto Ld9
            int r8 = r6.f14369c
            r8 = r8 & 8
            if (r8 == 0) goto Ld6
            int r7 = r7 + 1
            if (r7 != r1) goto Lc4
            r0 = r6
            goto Ld6
        Lc4:
            if (r5 != 0) goto Lcd
            B0.c r5 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r2]
            r5.<init>(r3, r8)
        Lcd:
            if (r0 == 0) goto Ld3
            r5.e(r0)
            r0 = r4
        Ld3:
            r5.e(r6)
        Ld6:
            O0.i$c r6 = r6.f14372f
            goto Lb6
        Ld9:
            if (r7 != r1) goto Ldc
            goto L96
        Ldc:
            O0.i$c r0 = p291o1.C5571k.b(r5)
            goto L96
        Le1:
            int r0 = r10.f14370d
            r0 = r0 & 8
            if (r0 == 0) goto Lea
            O0.i$c r10 = r10.f14372f
            goto L8c
        Lea:
            o1.G0 r4 = (p291o1.G0) r4
            return r4
    }

    public final U0.d g() {
            r2 = this;
            o1.d0 r2 = r2.d()
            if (r2 == 0) goto L1c
            O0.i$c r0 = r2.n1()
            boolean r0 = r0.f14366H
            if (r0 == 0) goto Lf
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L1c
            m1.A r0 = Gj.C1149a.m(r2)
            r1 = 1
            U0.d r2 = r0.N(r2, r1)
            return r2
        L1c:
            U0.d r2 = U0.d.f21744e
            return r2
    }

    public final U0.d h() {
            r1 = this;
            o1.d0 r1 = r1.d()
            if (r1 == 0) goto L18
            O0.i$c r0 = r1.n1()
            boolean r0 = r0.f14366H
            if (r0 == 0) goto Lf
            goto L10
        Lf:
            r1 = 0
        L10:
            if (r1 == 0) goto L18
            r0 = 1
            U0.d r1 = Gj.C1149a.g(r1, r0)
            return r1
        L18:
            U0.d r1 = U0.d.f21744e
            return r1
    }

    public final java.util.List i(boolean r2, boolean r3) {
            r1 = this;
            if (r2 != 0) goto Lb
            w1.q r2 = r1.f80189d
            boolean r2 = r2.f80181d
            if (r2 == 0) goto Lb
            bi.x r1 = p042bi.x.f36258a
            return r1
        Lb:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r0 = r1.n()
            if (r0 == 0) goto L1f
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.e(r2, r3)
            return r3
        L1f:
            java.util.List r1 = r1.q(r2, r3)
            return r1
    }

    public final p447w1.C6562q k() {
            r2 = this;
            boolean r0 = r2.n()
            w1.q r1 = r2.f80189d
            if (r0 == 0) goto L15
            w1.q r0 = r1.f()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.p(r1, r0)
            return r0
        L15:
            return r1
    }

    public final p447w1.y l() {
            r5 = this;
            w1.y r0 = r5.f80191f
            if (r0 == 0) goto L5
            return r0
        L5:
            o1.E r0 = r5.f80188c
            boolean r5 = r5.f80187b
            r1 = 0
            if (r5 == 0) goto L23
            o1.E r2 = r0.H()
        L10:
            if (r2 == 0) goto L23
            w1.q r3 = r2.u()
            if (r3 == 0) goto L1e
            boolean r3 = r3.f80180c
            r4 = 1
            if (r3 != r4) goto L1e
            goto L24
        L1e:
            o1.E r2 = r2.H()
            goto L10
        L23:
            r2 = r1
        L24:
            if (r2 != 0) goto L3e
            o1.E r0 = r0.H()
        L2a:
            if (r0 == 0) goto L3d
            o1.b0 r2 = r0.f66494i0
            r3 = 8
            boolean r2 = r2.d(r3)
            if (r2 == 0) goto L38
            r2 = r0
            goto L3e
        L38:
            o1.E r0 = r0.H()
            goto L2a
        L3d:
            r2 = r1
        L3e:
            if (r2 != 0) goto L41
            return r1
        L41:
            w1.y r5 = p447w1.z.a(r2, r5)
            return r5
    }

    public final p447w1.C6562q m() {
            r0 = this;
            w1.q r0 = r0.f80189d
            return r0
    }

    public final boolean n() {
            r1 = this;
            boolean r0 = r1.f80187b
            if (r0 == 0) goto Lc
            w1.q r1 = r1.f80189d
            boolean r1 = r1.f80180c
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final boolean o() {
            r2 = this;
            boolean r0 = r2.f80190e
            if (r0 != 0) goto L2c
            r0 = 4
            java.util.List r0 = j(r0, r2)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2c
            o1.E r2 = r2.f80188c
            o1.E r2 = r2.H()
        L15:
            r0 = 1
            if (r2 == 0) goto L28
            w1.q r1 = r2.u()
            if (r1 == 0) goto L23
            boolean r1 = r1.f80180c
            if (r1 != r0) goto L23
            goto L29
        L23:
            o1.E r2 = r2.H()
            goto L15
        L28:
            r2 = 0
        L29:
            if (r2 != 0) goto L2c
            return r0
        L2c:
            r2 = 0
            return r2
    }

    public final void p(java.util.ArrayList r4, p447w1.C6562q r5) {
            r3 = this;
            w1.q r0 = r3.f80189d
            boolean r0 = r0.f80181d
            if (r0 != 0) goto L2b
            int r0 = r4.size()
            r1 = 0
            r3.q(r4, r1)
            int r3 = r4.size()
        L12:
            if (r0 >= r3) goto L2b
            java.lang.Object r1 = r4.get(r0)
            w1.y r1 = (p447w1.y) r1
            boolean r2 = r1.n()
            if (r2 != 0) goto L28
            w1.q r2 = r1.f80189d
            r5.s(r2)
            r1.p(r4, r5)
        L28:
            int r0 = r0 + 1
            goto L12
        L2b:
            return
    }

    public final java.util.List q(java.util.ArrayList r3, boolean r4) {
            r2 = this;
            boolean r0 = r2.f80190e
            if (r0 == 0) goto L7
            bi.x r2 = p042bi.x.f36258a
            return r2
        L7:
            o1.E r0 = r2.f80188c
            r2.c(r0, r3)
            if (r4 == 0) goto L64
            w1.K<w1.l> r4 = p447w1.D.f80088y
            w1.q r0 = r2.f80189d
            java.lang.Object r4 = p447w1.r.a(r0, r4)
            w1.l r4 = (p447w1.C6557l) r4
            if (r4 == 0) goto L30
            boolean r1 = r0.f80180c
            if (r1 == 0) goto L30
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L30
            w1.w r1 = new w1.w
            r1.<init>(r4)
            w1.y r4 = r2.b(r4, r1)
            r3.add(r4)
        L30:
            w1.K<java.util.List<java.lang.String>> r4 = p447w1.D.f80066a
            F.K<w1.K<?>, java.lang.Object> r1 = r0.f80178a
            boolean r1 = r1.b(r4)
            if (r1 == 0) goto L64
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L64
            boolean r1 = r0.f80180c
            if (r1 == 0) goto L64
            java.lang.Object r4 = p447w1.r.a(r0, r4)
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            if (r4 == 0) goto L54
            java.lang.Object r4 = p042bi.v.d0(r4)
            java.lang.String r4 = (java.lang.String) r4
            goto L55
        L54:
            r4 = r0
        L55:
            if (r4 == 0) goto L64
            w1.x r1 = new w1.x
            r1.<init>(r4)
            w1.y r2 = r2.b(r0, r1)
            r4 = 0
            r3.add(r4, r2)
        L64:
            return r3
    }
}
