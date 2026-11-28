package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p468x2.V f82817b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2.V.k f82818a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends x2.V.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.WindowInsets.Builder f82819b;

        public a() {
                r1 = this;
                r1.<init>()
                android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
                r0.<init>()
                r1.f82819b = r0
                return
        }

        public a(p468x2.V r2) {
                r1 = this;
                r1.<init>(r2)
                android.view.WindowInsets r2 = r2.g()
                if (r2 == 0) goto Lf
                android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
                r0.<init>(r2)
                goto L14
            Lf:
                android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
                r0.<init>()
            L14:
                r1.f82819b = r0
                return
        }

        @Override // x2.V.d
        public p468x2.V b() {
                r2 = this;
                r2.a()
                android.view.WindowInsets$Builder r2 = r2.f82819b
                android.view.WindowInsets r2 = r2.build()
                r0 = 0
                x2.V r2 = p468x2.V.h(r0, r2)
                r0 = 0
                x2.V$k r1 = r2.f82818a
                r1.r(r0)
                return r2
        }

        @Override // x2.V.d
        public void c(p272n2.b r1) {
                r0 = this;
                android.view.WindowInsets$Builder r0 = r0.f82819b
                android.graphics.Insets r1 = r1.c()
                r0.setMandatorySystemGestureInsets(r1)
                return
        }

        @Override // x2.V.d
        public void d(p272n2.b r1) {
                r0 = this;
                android.view.WindowInsets$Builder r0 = r0.f82819b
                android.graphics.Insets r1 = r1.c()
                r0.setStableInsets(r1)
                return
        }

        @Override // x2.V.d
        public void e(p272n2.b r1) {
                r0 = this;
                android.view.WindowInsets$Builder r0 = r0.f82819b
                android.graphics.Insets r1 = r1.c()
                r0.setSystemGestureInsets(r1)
                return
        }

        @Override // x2.V.d
        public void f(p272n2.b r1) {
                r0 = this;
                android.view.WindowInsets$Builder r0 = r0.f82819b
                android.graphics.Insets r1 = r1.c()
                r0.setSystemWindowInsets(r1)
                return
        }

        @Override // x2.V.d
        public void g(p272n2.b r1) {
                r0 = this;
                android.view.WindowInsets$Builder r0 = r0.f82819b
                android.graphics.Insets r1 = r1.c()
                r0.setTappableElementInsets(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends x2.V.a {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public b(p468x2.V r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public void h(int r1, p272n2.b r2) {
                r0 = this;
                int r1 = x2.V.m.a(r1)
                android.graphics.Insets r2 = r2.c()
                android.view.WindowInsets$Builder r0 = r0.f82819b
                r0.setInsets(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends x2.V.b {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public c(p468x2.V r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // x2.V.b
        public void h(int r1, p272n2.b r2) {
                r0 = this;
                int r1 = x2.V.n.a(r1)
                android.graphics.Insets r2 = r2.c()
                android.view.WindowInsets$Builder r0 = r0.f82819b
                r0.setInsets(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p468x2.V f82820a;

        public d() {
                r2 = this;
                x2.V r0 = new x2.V
                r1 = 0
                r0.<init>(r1)
                r2.<init>(r0)
                return
        }

        public d(p468x2.V r1) {
                r0 = this;
                r0.<init>()
                r0.f82820a = r1
                return
        }

        public final void a() {
                r0 = this;
                return
        }

        public p468x2.V b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void c(p272n2.b r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void d(p272n2.b r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void e(p272n2.b r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void f(p272n2.b r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void g(p272n2.b r1) {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends x2.V.k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.view.WindowInsets f82821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p272n2.b[] f82822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p272n2.b f82823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p468x2.V f82824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p272n2.b f82825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f82826h;

        public e(p468x2.V r1, android.view.WindowInsets r2) {
                r0 = this;
                r0.<init>(r1)
                r1 = 0
                r0.f82823e = r1
                r0.f82821c = r2
                return
        }

        public e(p468x2.V r2, x2.V.e r3) {
                r1 = this;
                android.view.WindowInsets r0 = new android.view.WindowInsets
                android.view.WindowInsets r3 = r3.f82821c
                r0.<init>(r3)
                r1.<init>(r2, r0)
                return
        }

        public static boolean A(int r0, int r1) {
                r0 = r0 & 6
                r1 = r1 & 6
                if (r0 != r1) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @android.annotation.SuppressLint({"WrongConstant"})
        private p272n2.b v(int r8, boolean r9) {
                r7 = this;
                n2.b r0 = p272n2.b.f65669e
                r1 = 1
            L3:
                r2 = 512(0x200, float:7.17E-43)
                if (r1 > r2) goto L37
                r2 = r8 & r1
                if (r2 != 0) goto Lc
                goto L34
            Lc:
                n2.b r2 = r7.w(r1, r9)
                int r3 = r0.f65670a
                int r4 = r2.f65670a
                int r3 = java.lang.Math.max(r3, r4)
                int r4 = r0.f65671b
                int r5 = r2.f65671b
                int r4 = java.lang.Math.max(r4, r5)
                int r5 = r0.f65672c
                int r6 = r2.f65672c
                int r5 = java.lang.Math.max(r5, r6)
                int r0 = r0.f65673d
                int r2 = r2.f65673d
                int r0 = java.lang.Math.max(r0, r2)
                n2.b r0 = p272n2.b.a(r3, r4, r5, r0)
            L34:
                int r1 = r1 << 1
                goto L3
            L37:
                return r0
        }

        private p272n2.b x() {
                r0 = this;
                x2.V r0 = r0.f82824f
                if (r0 == 0) goto Lb
                x2.V$k r0 = r0.f82818a
                n2.b r0 = r0.j()
                return r0
            Lb:
                n2.b r0 = p272n2.b.f65669e
                return r0
        }

        private p272n2.b y(android.view.View r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead."
                r0.<init>(r1)
                throw r0
        }

        @Override // x2.V.k
        public void d(android.view.View r1) {
                r0 = this;
                n2.b r1 = r0.y(r1)
                if (r1 != 0) goto L8
                n2.b r1 = p272n2.b.f65669e
            L8:
                r0.s(r1)
                return
        }

        @Override // x2.V.k
        public void e(p468x2.V r3) {
                r2 = this;
                x2.V r0 = r2.f82824f
                x2.V$k r1 = r3.f82818a
                r1.t(r0)
                n2.b r0 = r2.f82825g
                x2.V$k r3 = r3.f82818a
                r3.s(r0)
                int r2 = r2.f82826h
                r3.u(r2)
                return
        }

        @Override // x2.V.k
        public boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = super.equals(r4)
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                x2.V$e r4 = (x2.V.e) r4
                n2.b r0 = r3.f82825g
                n2.b r2 = r4.f82825g
                boolean r0 = java.util.Objects.equals(r0, r2)
                if (r0 == 0) goto L20
                int r3 = r3.f82826h
                int r4 = r4.f82826h
                boolean r3 = A(r3, r4)
                if (r3 == 0) goto L20
                r3 = 1
                return r3
            L20:
                return r1
        }

        @Override // x2.V.k
        public p272n2.b g(int r2) {
                r1 = this;
                r0 = 0
                n2.b r1 = r1.v(r2, r0)
                return r1
        }

        @Override // x2.V.k
        public p272n2.b h(int r2) {
                r1 = this;
                r0 = 1
                n2.b r1 = r1.v(r2, r0)
                return r1
        }

        @Override // x2.V.k
        public final p272n2.b l() {
                r4 = this;
                n2.b r0 = r4.f82823e
                if (r0 != 0) goto L1c
                android.view.WindowInsets r0 = r4.f82821c
                int r1 = r0.getSystemWindowInsetLeft()
                int r2 = r0.getSystemWindowInsetTop()
                int r3 = r0.getSystemWindowInsetRight()
                int r0 = r0.getSystemWindowInsetBottom()
                n2.b r0 = p272n2.b.a(r1, r2, r3, r0)
                r4.f82823e = r0
            L1c:
                n2.b r4 = r4.f82823e
                return r4
        }

        @Override // x2.V.k
        public p468x2.V n(int r4, int r5, int r6, int r7) {
                r3 = this;
                r0 = 0
                android.view.WindowInsets r1 = r3.f82821c
                x2.V r0 = p468x2.V.h(r0, r1)
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 34
                if (r1 < r2) goto L13
                x2.V$c r1 = new x2.V$c
                r1.<init>(r0)
                goto L18
            L13:
                x2.V$b r1 = new x2.V$b
                r1.<init>(r0)
            L18:
                n2.b r0 = r3.l()
                n2.b r0 = p468x2.V.e(r0, r4, r5, r6, r7)
                r1.f(r0)
                n2.b r3 = r3.j()
                n2.b r3 = p468x2.V.e(r3, r4, r5, r6, r7)
                r1.d(r3)
                x2.V r3 = r1.b()
                return r3
        }

        @Override // x2.V.k
        public boolean p() {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                boolean r0 = r0.isRound()
                return r0
        }

        @Override // x2.V.k
        @android.annotation.SuppressLint({"WrongConstant"})
        public boolean q(int r4) {
                r3 = this;
                r0 = 1
                r1 = r0
            L2:
                r2 = 512(0x200, float:7.17E-43)
                if (r1 > r2) goto L16
                r2 = r4 & r1
                if (r2 != 0) goto Lb
                goto L13
            Lb:
                boolean r2 = r3.z(r1)
                if (r2 != 0) goto L13
                r3 = 0
                return r3
            L13:
                int r1 = r1 << 1
                goto L2
            L16:
                return r0
        }

        @Override // x2.V.k
        public void r(p272n2.b[] r1) {
                r0 = this;
                r0.f82822d = r1
                return
        }

        @Override // x2.V.k
        public void s(p272n2.b r1) {
                r0 = this;
                r0.f82825g = r1
                return
        }

        @Override // x2.V.k
        public void t(p468x2.V r1) {
                r0 = this;
                r0.f82824f = r1
                return
        }

        @Override // x2.V.k
        public void u(int r1) {
                r0 = this;
                r0.f82826h = r1
                return
        }

        public p272n2.b w(int r5, boolean r6) {
                r4 = this;
                r0 = 1
                n2.b r1 = p272n2.b.f65669e
                r2 = 0
                if (r5 == r0) goto Lda
                r0 = 0
                r3 = 2
                if (r5 == r3) goto L8c
                r6 = 8
                if (r5 == r6) goto L57
                r6 = 16
                if (r5 == r6) goto L52
                r6 = 32
                if (r5 == r6) goto L4d
                r6 = 64
                if (r5 == r6) goto L48
                r6 = 128(0x80, float:1.8E-43)
                if (r5 == r6) goto L1f
                return r1
            L1f:
                x2.V r5 = r4.f82824f
                if (r5 == 0) goto L2a
                x2.V$k r4 = r5.f82818a
                x2.e r4 = r4.f()
                goto L2e
            L2a:
                x2.e r4 = r4.f()
            L2e:
                if (r4 == 0) goto L47
                android.view.DisplayCutout r4 = r4.f82863a
                int r5 = r4.getSafeInsetLeft()
                int r6 = r4.getSafeInsetTop()
                int r0 = r4.getSafeInsetRight()
                int r4 = r4.getSafeInsetBottom()
                n2.b r4 = p272n2.b.a(r5, r6, r0, r4)
                return r4
            L47:
                return r1
            L48:
                n2.b r4 = r4.m()
                return r4
            L4d:
                n2.b r4 = r4.i()
                return r4
            L52:
                n2.b r4 = r4.k()
                return r4
            L57:
                n2.b[] r5 = r4.f82822d
                if (r5 == 0) goto L5e
                r6 = 3
                r0 = r5[r6]
            L5e:
                if (r0 == 0) goto L61
                return r0
            L61:
                n2.b r5 = r4.l()
                n2.b r6 = r4.x()
                int r5 = r5.f65673d
                int r0 = r6.f65673d
                if (r5 <= r0) goto L74
                n2.b r4 = p272n2.b.a(r2, r2, r2, r5)
                return r4
            L74:
                n2.b r5 = r4.f82825g
                if (r5 == 0) goto L8b
                boolean r5 = r5.equals(r1)
                if (r5 != 0) goto L8b
                n2.b r4 = r4.f82825g
                int r4 = r4.f65673d
                int r5 = r6.f65673d
                if (r4 <= r5) goto L8b
                n2.b r4 = p272n2.b.a(r2, r2, r2, r4)
                return r4
            L8b:
                return r1
            L8c:
                if (r6 == 0) goto Lb3
                n2.b r5 = r4.x()
                n2.b r4 = r4.j()
                int r6 = r5.f65670a
                int r0 = r4.f65670a
                int r6 = java.lang.Math.max(r6, r0)
                int r0 = r5.f65672c
                int r1 = r4.f65672c
                int r0 = java.lang.Math.max(r0, r1)
                int r5 = r5.f65673d
                int r4 = r4.f65673d
                int r4 = java.lang.Math.max(r5, r4)
                n2.b r4 = p272n2.b.a(r6, r2, r0, r4)
                return r4
            Lb3:
                int r5 = r4.f82826h
                r5 = r5 & r3
                if (r5 == 0) goto Lb9
                return r1
            Lb9:
                n2.b r5 = r4.l()
                x2.V r4 = r4.f82824f
                if (r4 == 0) goto Lc7
                x2.V$k r4 = r4.f82818a
                n2.b r0 = r4.j()
            Lc7:
                int r4 = r5.f65673d
                if (r0 == 0) goto Ld1
                int r6 = r0.f65673d
                int r4 = java.lang.Math.min(r4, r6)
            Ld1:
                int r6 = r5.f65670a
                int r5 = r5.f65672c
                n2.b r4 = p272n2.b.a(r6, r2, r5, r4)
                return r4
            Lda:
                if (r6 == 0) goto Lf1
                n2.b r5 = r4.x()
                int r5 = r5.f65671b
                n2.b r4 = r4.l()
                int r4 = r4.f65671b
                int r4 = java.lang.Math.max(r5, r4)
                n2.b r4 = p272n2.b.a(r2, r4, r2, r2)
                return r4
            Lf1:
                int r5 = r4.f82826h
                r5 = r5 & 4
                if (r5 == 0) goto Lf8
                return r1
            Lf8:
                n2.b r4 = r4.l()
                int r4 = r4.f65671b
                n2.b r4 = p272n2.b.a(r2, r4, r2, r2)
                return r4
        }

        public boolean z(int r4) {
                r3 = this;
                r0 = 0
                r1 = 1
                if (r4 == r1) goto L14
                r2 = 2
                if (r4 == r2) goto L14
                r2 = 4
                if (r4 == r2) goto L13
                r2 = 8
                if (r4 == r2) goto L14
                r2 = 128(0x80, float:1.8E-43)
                if (r4 == r2) goto L14
                return r1
            L13:
                return r0
            L14:
                n2.b r3 = r3.w(r4, r0)
                n2.b r4 = p272n2.b.f65669e
                boolean r3 = r3.equals(r4)
                r3 = r3 ^ r1
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends x2.V.e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public p272n2.b f82827i;

        public f(p468x2.V r1, android.view.WindowInsets r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                r0.f82827i = r1
                return
        }

        public f(p468x2.V r1, x2.V.f r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                r0.f82827i = r1
                n2.b r1 = r2.f82827i
                r0.f82827i = r1
                return
        }

        @Override // x2.V.k
        public p468x2.V b() {
                r1 = this;
                android.view.WindowInsets r1 = r1.f82821c
                android.view.WindowInsets r1 = r1.consumeStableInsets()
                r0 = 0
                x2.V r1 = p468x2.V.h(r0, r1)
                return r1
        }

        @Override // x2.V.k
        public p468x2.V c() {
                r1 = this;
                android.view.WindowInsets r1 = r1.f82821c
                android.view.WindowInsets r1 = r1.consumeSystemWindowInsets()
                r0 = 0
                x2.V r1 = p468x2.V.h(r0, r1)
                return r1
        }

        @Override // x2.V.k
        public final p272n2.b j() {
                r4 = this;
                n2.b r0 = r4.f82827i
                if (r0 != 0) goto L1c
                android.view.WindowInsets r0 = r4.f82821c
                int r1 = r0.getStableInsetLeft()
                int r2 = r0.getStableInsetTop()
                int r3 = r0.getStableInsetRight()
                int r0 = r0.getStableInsetBottom()
                n2.b r0 = p272n2.b.a(r1, r2, r3, r0)
                r4.f82827i = r0
            L1c:
                n2.b r4 = r4.f82827i
                return r4
        }

        @Override // x2.V.k
        public boolean o() {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                boolean r0 = r0.isConsumed()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends x2.V.f {
        public g(p468x2.V r1, android.view.WindowInsets r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public g(p468x2.V r1, x2.V.g r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // x2.V.k
        public p468x2.V a() {
                r1 = this;
                android.view.WindowInsets r1 = r1.f82821c
                android.view.WindowInsets r1 = r1.consumeDisplayCutout()
                r0 = 0
                x2.V r1 = p468x2.V.h(r0, r1)
                return r1
        }

        @Override // x2.V.e, x2.V.k
        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof x2.V.g
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                x2.V$g r5 = (x2.V.g) r5
                android.view.WindowInsets r1 = r5.f82821c
                android.view.WindowInsets r3 = r4.f82821c
                boolean r1 = java.util.Objects.equals(r3, r1)
                if (r1 == 0) goto L2b
                n2.b r1 = r4.f82825g
                n2.b r3 = r5.f82825g
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 == 0) goto L2b
                int r4 = r4.f82826h
                int r5 = r5.f82826h
                boolean r4 = x2.V.e.A(r4, r5)
                if (r4 == 0) goto L2b
                return r0
            L2b:
                return r2
        }

        @Override // x2.V.k
        public p468x2.C6761e f() {
                r1 = this;
                android.view.WindowInsets r1 = r1.f82821c
                android.view.DisplayCutout r1 = r1.getDisplayCutout()
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                x2.e r0 = new x2.e
                r0.<init>(r1)
                return r0
        }

        @Override // x2.V.k
        public int hashCode() {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends x2.V.g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public p272n2.b f82828j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public p272n2.b f82829k;
        public p272n2.b l;

        public h(p468x2.V r1, android.view.WindowInsets r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                r0.f82828j = r1
                r0.f82829k = r1
                r0.l = r1
                return
        }

        public h(p468x2.V r1, x2.V.h r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                r0.f82828j = r1
                r0.f82829k = r1
                r0.l = r1
                return
        }

        @Override // x2.V.k
        public p272n2.b i() {
                r1 = this;
                n2.b r0 = r1.f82829k
                if (r0 != 0) goto L10
                android.view.WindowInsets r0 = r1.f82821c
                android.graphics.Insets r0 = r0.getMandatorySystemGestureInsets()
                n2.b r0 = p272n2.b.b(r0)
                r1.f82829k = r0
            L10:
                n2.b r1 = r1.f82829k
                return r1
        }

        @Override // x2.V.k
        public p272n2.b k() {
                r1 = this;
                n2.b r0 = r1.f82828j
                if (r0 != 0) goto L10
                android.view.WindowInsets r0 = r1.f82821c
                android.graphics.Insets r0 = r0.getSystemGestureInsets()
                n2.b r0 = p272n2.b.b(r0)
                r1.f82828j = r0
            L10:
                n2.b r1 = r1.f82828j
                return r1
        }

        @Override // x2.V.k
        public p272n2.b m() {
                r1 = this;
                n2.b r0 = r1.l
                if (r0 != 0) goto L10
                android.view.WindowInsets r0 = r1.f82821c
                android.graphics.Insets r0 = r0.getTappableElementInsets()
                n2.b r0 = p272n2.b.b(r0)
                r1.l = r0
            L10:
                n2.b r1 = r1.l
                return r1
        }

        @Override // x2.V.e, x2.V.k
        public p468x2.V n(int r1, int r2, int r3, int r4) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                android.view.WindowInsets r0 = r0.inset(r1, r2, r3, r4)
                r1 = 0
                x2.V r0 = p468x2.V.h(r1, r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends x2.V.h {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final p468x2.V f82830m = null;

        static {
                android.view.WindowInsets r0 = android.view.WindowInsets.CONSUMED
                r1 = 0
                x2.V r0 = p468x2.V.h(r1, r0)
                x2.V.i.f82830m = r0
                return
        }

        public i(p468x2.V r1, android.view.WindowInsets r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public i(p468x2.V r1, x2.V.i r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // x2.V.e, x2.V.k
        public final void d(android.view.View r1) {
                r0 = this;
                return
        }

        @Override // x2.V.e, x2.V.k
        public p272n2.b g(int r1) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r1 = x2.V.m.a(r1)
                android.graphics.Insets r0 = r0.getInsets(r1)
                n2.b r0 = p272n2.b.b(r0)
                return r0
        }

        @Override // x2.V.e, x2.V.k
        public p272n2.b h(int r1) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r1 = x2.V.m.a(r1)
                android.graphics.Insets r0 = r0.getInsetsIgnoringVisibility(r1)
                n2.b r0 = p272n2.b.b(r0)
                return r0
        }

        @Override // x2.V.e, x2.V.k
        public boolean q(int r1) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r1 = x2.V.m.a(r1)
                boolean r0 = r0.isVisible(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends x2.V.i {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final p468x2.V f82831n = null;

        static {
                android.view.WindowInsets r0 = android.view.WindowInsets.CONSUMED
                r1 = 0
                x2.V r0 = p468x2.V.h(r1, r0)
                x2.V.j.f82831n = r0
                return
        }

        public j(p468x2.V r1, android.view.WindowInsets r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public j(p468x2.V r1, x2.V.j r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // x2.V.i, x2.V.e, x2.V.k
        public p272n2.b g(int r1) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r1 = x2.V.n.a(r1)
                android.graphics.Insets r0 = r0.getInsets(r1)
                n2.b r0 = p272n2.b.b(r0)
                return r0
        }

        @Override // x2.V.i, x2.V.e, x2.V.k
        public p272n2.b h(int r1) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r1 = x2.V.n.a(r1)
                android.graphics.Insets r0 = r0.getInsetsIgnoringVisibility(r1)
                n2.b r0 = p272n2.b.b(r0)
                return r0
        }

        @Override // x2.V.i, x2.V.e, x2.V.k
        public boolean q(int r1) {
                r0 = this;
                android.view.WindowInsets r0 = r0.f82821c
                int r1 = x2.V.n.a(r1)
                boolean r0 = r0.isVisible(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p468x2.V f82832b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p468x2.V f82833a;

        static {
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 34
                if (r0 < r1) goto Lc
                x2.V$c r0 = new x2.V$c
                r0.<init>()
                goto L11
            Lc:
                x2.V$b r0 = new x2.V$b
                r0.<init>()
            L11:
                x2.V r0 = r0.b()
                x2.V$k r0 = r0.f82818a
                x2.V r0 = r0.a()
                x2.V$k r0 = r0.f82818a
                x2.V r0 = r0.b()
                x2.V$k r0 = r0.f82818a
                x2.V r0 = r0.c()
                x2.V.k.f82832b = r0
                return
        }

        public k(p468x2.V r1) {
                r0 = this;
                r0.<init>()
                r0.f82833a = r1
                return
        }

        public p468x2.V a() {
                r0 = this;
                x2.V r0 = r0.f82833a
                return r0
        }

        public p468x2.V b() {
                r0 = this;
                x2.V r0 = r0.f82833a
                return r0
        }

        public p468x2.V c() {
                r0 = this;
                x2.V r0 = r0.f82833a
                return r0
        }

        public void d(android.view.View r1) {
                r0 = this;
                return
        }

        public void e(p468x2.V r1) {
                r0 = this;
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof x2.V.k
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                x2.V$k r5 = (x2.V.k) r5
                boolean r1 = r4.p()
                boolean r3 = r5.p()
                if (r1 != r3) goto L4b
                boolean r1 = r4.o()
                boolean r3 = r5.o()
                if (r1 != r3) goto L4b
                n2.b r1 = r4.l()
                n2.b r3 = r5.l()
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 == 0) goto L4b
                n2.b r1 = r4.j()
                n2.b r3 = r5.j()
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 == 0) goto L4b
                x2.e r4 = r4.f()
                x2.e r5 = r5.f()
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L4b
                return r0
            L4b:
                return r2
        }

        public p468x2.C6761e f() {
                r0 = this;
                r0 = 0
                return r0
        }

        public p272n2.b g(int r1) {
                r0 = this;
                n2.b r0 = p272n2.b.f65669e
                return r0
        }

        public p272n2.b h(int r1) {
                r0 = this;
                r0 = r1 & 8
                if (r0 != 0) goto L7
                n2.b r0 = p272n2.b.f65669e
                return r0
            L7:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Unable to query the maximum insets for IME"
                r0.<init>(r1)
                throw r0
        }

        public int hashCode() {
                r4 = this;
                boolean r0 = r4.p()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                boolean r1 = r4.o()
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                n2.b r2 = r4.l()
                n2.b r3 = r4.j()
                x2.e r4 = r4.f()
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
                int r4 = java.util.Objects.hash(r4)
                return r4
        }

        public p272n2.b i() {
                r0 = this;
                n2.b r0 = r0.l()
                return r0
        }

        public p272n2.b j() {
                r0 = this;
                n2.b r0 = p272n2.b.f65669e
                return r0
        }

        public p272n2.b k() {
                r0 = this;
                n2.b r0 = r0.l()
                return r0
        }

        public p272n2.b l() {
                r0 = this;
                n2.b r0 = p272n2.b.f65669e
                return r0
        }

        public p272n2.b m() {
                r0 = this;
                n2.b r0 = r0.l()
                return r0
        }

        public p468x2.V n(int r1, int r2, int r3, int r4) {
                r0 = this;
                x2.V r0 = x2.V.k.f82832b
                return r0
        }

        public boolean o() {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean p() {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean q(int r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        public void r(p272n2.b[] r1) {
                r0 = this;
                return
        }

        public void s(p272n2.b r1) {
                r0 = this;
                return
        }

        public void t(p468x2.V r1) {
                r0 = this;
                return
        }

        public void u(int r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m {
        public static int a(int r4) {
                r0 = 0
                r1 = 1
                r2 = r1
            L3:
                r3 = 512(0x200, float:7.17E-43)
                if (r2 > r3) goto L54
                r3 = r4 & r2
                if (r3 == 0) goto L51
                if (r2 == r1) goto L4c
                r3 = 2
                if (r2 == r3) goto L47
                r3 = 4
                if (r2 == r3) goto L42
                r3 = 8
                if (r2 == r3) goto L3d
                r3 = 16
                if (r2 == r3) goto L38
                r3 = 32
                if (r2 == r3) goto L33
                r3 = 64
                if (r2 == r3) goto L2e
                r3 = 128(0x80, float:1.8E-43)
                if (r2 == r3) goto L28
                goto L51
            L28:
                int r3 = android.view.WindowInsets.Type.displayCutout()
            L2c:
                r0 = r0 | r3
                goto L51
            L2e:
                int r3 = android.view.WindowInsets.Type.tappableElement()
                goto L2c
            L33:
                int r3 = android.view.WindowInsets.Type.mandatorySystemGestures()
                goto L2c
            L38:
                int r3 = android.view.WindowInsets.Type.systemGestures()
                goto L2c
            L3d:
                int r3 = android.view.WindowInsets.Type.ime()
                goto L2c
            L42:
                int r3 = android.view.WindowInsets.Type.captionBar()
                goto L2c
            L47:
                int r3 = android.view.WindowInsets.Type.navigationBars()
                goto L2c
            L4c:
                int r3 = android.view.WindowInsets.Type.statusBars()
                goto L2c
            L51:
                int r2 = r2 << 1
                goto L3
            L54:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n {
        public static int a(int r5) {
                r0 = 0
                r1 = 1
                r2 = r1
            L3:
                r3 = 512(0x200, float:7.17E-43)
                if (r2 > r3) goto L5b
                r4 = r5 & r2
                if (r4 == 0) goto L58
                if (r2 == r1) goto L53
                r4 = 2
                if (r2 == r4) goto L4e
                r4 = 4
                if (r2 == r4) goto L49
                r4 = 8
                if (r2 == r4) goto L44
                r4 = 16
                if (r2 == r4) goto L3f
                r4 = 32
                if (r2 == r4) goto L3a
                r4 = 64
                if (r2 == r4) goto L35
                r4 = 128(0x80, float:1.8E-43)
                if (r2 == r4) goto L30
                if (r2 == r3) goto L2a
                goto L58
            L2a:
                int r3 = A1.C0939c.a()
            L2e:
                r0 = r0 | r3
                goto L58
            L30:
                int r3 = android.view.WindowInsets.Type.displayCutout()
                goto L2e
            L35:
                int r3 = android.view.WindowInsets.Type.tappableElement()
                goto L2e
            L3a:
                int r3 = android.view.WindowInsets.Type.mandatorySystemGestures()
                goto L2e
            L3f:
                int r3 = android.view.WindowInsets.Type.systemGestures()
                goto L2e
            L44:
                int r3 = android.view.WindowInsets.Type.ime()
                goto L2e
            L49:
                int r3 = android.view.WindowInsets.Type.captionBar()
                goto L2e
            L4e:
                int r3 = android.view.WindowInsets.Type.navigationBars()
                goto L2e
            L53:
                int r3 = android.view.WindowInsets.Type.statusBars()
                goto L2e
            L58:
                int r2 = r2 << 1
                goto L3
            L5b:
                return r0
        }
    }

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lb
            x2.V r0 = x2.V.j.f82831n
            p468x2.V.f82817b = r0
            return
        Lb:
            x2.V r0 = x2.V.i.f82830m
            p468x2.V.f82817b = r0
            return
    }

    public V(android.view.WindowInsets r3) {
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L11
            x2.V$j r0 = new x2.V$j
            r0.<init>(r2, r3)
            r2.f82818a = r0
            return
        L11:
            x2.V$i r0 = new x2.V$i
            r0.<init>(r2, r3)
            r2.f82818a = r0
            return
    }

    public V(p468x2.V r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L72
            x2.V$k r3 = r3.f82818a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L1c
            boolean r0 = r3 instanceof x2.V.j
            if (r0 == 0) goto L1c
            x2.V$j r0 = new x2.V$j
            r1 = r3
            x2.V$j r1 = (x2.V.j) r1
            r0.<init>(r2, r1)
            r2.f82818a = r0
            goto L6e
        L1c:
            boolean r0 = r3 instanceof x2.V.i
            if (r0 == 0) goto L2b
            x2.V$i r0 = new x2.V$i
            r1 = r3
            x2.V$i r1 = (x2.V.i) r1
            r0.<init>(r2, r1)
            r2.f82818a = r0
            goto L6e
        L2b:
            boolean r0 = r3 instanceof x2.V.h
            if (r0 == 0) goto L3a
            x2.V$h r0 = new x2.V$h
            r1 = r3
            x2.V$h r1 = (x2.V.h) r1
            r0.<init>(r2, r1)
            r2.f82818a = r0
            goto L6e
        L3a:
            boolean r0 = r3 instanceof x2.V.g
            if (r0 == 0) goto L49
            x2.V$g r0 = new x2.V$g
            r1 = r3
            x2.V$g r1 = (x2.V.g) r1
            r0.<init>(r2, r1)
            r2.f82818a = r0
            goto L6e
        L49:
            boolean r0 = r3 instanceof x2.V.f
            if (r0 == 0) goto L58
            x2.V$f r0 = new x2.V$f
            r1 = r3
            x2.V$f r1 = (x2.V.f) r1
            r0.<init>(r2, r1)
            r2.f82818a = r0
            goto L6e
        L58:
            boolean r0 = r3 instanceof x2.V.e
            if (r0 == 0) goto L67
            x2.V$e r0 = new x2.V$e
            r1 = r3
            x2.V$e r1 = (x2.V.e) r1
            r0.<init>(r2, r1)
            r2.f82818a = r0
            goto L6e
        L67:
            x2.V$k r0 = new x2.V$k
            r0.<init>(r2)
            r2.f82818a = r0
        L6e:
            r3.e(r2)
            return
        L72:
            x2.V$k r3 = new x2.V$k
            r3.<init>(r2)
            r2.f82818a = r3
            return
    }

    public static p272n2.b e(p272n2.b r5, int r6, int r7, int r8, int r9) {
            int r0 = r5.f65670a
            int r0 = r0 - r6
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            int r2 = r5.f65671b
            int r2 = r2 - r7
            int r2 = java.lang.Math.max(r1, r2)
            int r3 = r5.f65672c
            int r3 = r3 - r8
            int r3 = java.lang.Math.max(r1, r3)
            int r4 = r5.f65673d
            int r4 = r4 - r9
            int r1 = java.lang.Math.max(r1, r4)
            if (r0 != r6) goto L26
            if (r2 != r7) goto L26
            if (r3 != r8) goto L26
            if (r1 != r9) goto L26
            return r5
        L26:
            n2.b r5 = p272n2.b.a(r0, r2, r3, r1)
            return r5
    }

    public static p468x2.V h(android.view.View r2, android.view.WindowInsets r3) {
            x2.V r0 = new x2.V
            r3.getClass()
            r0.<init>(r3)
            if (r2 == 0) goto L29
            boolean r3 = r2.isAttachedToWindow()
            if (r3 == 0) goto L29
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            x2.V r3 = x2.E.e.a(r2)
            x2.V$k r1 = r0.f82818a
            r1.t(r3)
            android.view.View r3 = r2.getRootView()
            r1.d(r3)
            int r2 = r2.getWindowSystemUiVisibility()
            r1.u(r2)
        L29:
            return r0
    }

    @java.lang.Deprecated
    public final int a() {
            r0 = this;
            x2.V$k r0 = r0.f82818a
            n2.b r0 = r0.l()
            int r0 = r0.f65673d
            return r0
    }

    @java.lang.Deprecated
    public final int b() {
            r0 = this;
            x2.V$k r0 = r0.f82818a
            n2.b r0 = r0.l()
            int r0 = r0.f65670a
            return r0
    }

    @java.lang.Deprecated
    public final int c() {
            r0 = this;
            x2.V$k r0 = r0.f82818a
            n2.b r0 = r0.l()
            int r0 = r0.f65672c
            return r0
    }

    @java.lang.Deprecated
    public final int d() {
            r0 = this;
            x2.V$k r0 = r0.f82818a
            n2.b r0 = r0.l()
            int r0 = r0.f65671b
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p468x2.V
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            x2.V r2 = (p468x2.V) r2
            x2.V$k r2 = r2.f82818a
            x2.V$k r1 = r1.f82818a
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    @java.lang.Deprecated
    public final p468x2.V f(int r3, int r4, int r5, int r6) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lc
            x2.V$c r0 = new x2.V$c
            r0.<init>(r2)
            goto L11
        Lc:
            x2.V$b r0 = new x2.V$b
            r0.<init>(r2)
        L11:
            n2.b r2 = p272n2.b.a(r3, r4, r5, r6)
            r0.f(r2)
            x2.V r2 = r0.b()
            return r2
    }

    public final android.view.WindowInsets g() {
            r1 = this;
            x2.V$k r1 = r1.f82818a
            boolean r0 = r1 instanceof x2.V.e
            if (r0 == 0) goto Lb
            x2.V$e r1 = (x2.V.e) r1
            android.view.WindowInsets r1 = r1.f82821c
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            x2.V$k r0 = r0.f82818a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }
}
