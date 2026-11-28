package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p330q.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.Toolbar f29828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.View f29830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.CharSequence f29835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.CharSequence f29836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.CharSequence f29837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.view.Window.Callback f29838k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.appcompat.widget.a f29839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f29841o;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends P0.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f29843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.c f29844d;

        public a(androidx.appcompat.widget.c r2, int r3) {
                r1 = this;
                r0 = 11
                r1.<init>(r0)
                r1.f29844d = r2
                r1.f29843c = r3
                r2 = 0
                r1.f29842b = r2
                return
        }

        @Override // p468x2.S
        public final void b() {
                r1 = this;
                boolean r0 = r1.f29842b
                if (r0 != 0) goto Ld
                androidx.appcompat.widget.c r0 = r1.f29844d
                androidx.appcompat.widget.Toolbar r0 = r0.f29828a
                int r1 = r1.f29843c
                r0.setVisibility(r1)
            Ld:
                return
        }

        @Override // P0.o, p468x2.S
        public final void c() {
                r1 = this;
                r0 = 1
                r1.f29842b = r0
                return
        }

        @Override // P0.o, p468x2.S
        public final void d() {
                r1 = this;
                androidx.appcompat.widget.c r1 = r1.f29844d
                androidx.appcompat.widget.Toolbar r1 = r1.f29828a
                r0 = 0
                r1.setVisibility(r0)
                return
        }
    }

    public c(androidx.appcompat.widget.Toolbar r6, boolean r7) {
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.f29840n = r0
            r5.f29828a = r6
            java.lang.CharSequence r1 = r6.getTitle()
            r5.f29835h = r1
            java.lang.CharSequence r1 = r6.getSubtitle()
            r5.f29836i = r1
            java.lang.CharSequence r1 = r5.f29835h
            if (r1 == 0) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = r0
        L1b:
            r5.f29834g = r1
            android.graphics.drawable.Drawable r1 = r6.getNavigationIcon()
            r5.f29833f = r1
            android.content.Context r1 = r6.getContext()
            int[] r2 = p191j.a.f59944a
            r3 = 2130968586(0x7f04000a, float:1.754583E38)
            r4 = 0
            q.X r1 = p330q.X.f(r1, r4, r2, r3)
            r2 = 15
            android.graphics.drawable.Drawable r3 = r1.b(r2)
            r5.f29841o = r3
            if (r7 == 0) goto L12a
            android.content.res.TypedArray r7 = r1.f68786b
            r2 = 27
            java.lang.CharSequence r2 = r7.getText(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L4c
            r5.setTitle(r2)
        L4c:
            r2 = 25
            java.lang.CharSequence r2 = r7.getText(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L63
            r5.f29836i = r2
            int r3 = r5.f29829b
            r3 = r3 & 8
            if (r3 == 0) goto L63
            r6.setSubtitle(r2)
        L63:
            r2 = 20
            android.graphics.drawable.Drawable r2 = r1.b(r2)
            if (r2 == 0) goto L70
            r5.f29832e = r2
            r5.u()
        L70:
            r2 = 17
            android.graphics.drawable.Drawable r2 = r1.b(r2)
            if (r2 == 0) goto L7b
            r5.setIcon(r2)
        L7b:
            android.graphics.drawable.Drawable r2 = r5.f29833f
            if (r2 != 0) goto L86
            android.graphics.drawable.Drawable r2 = r5.f29841o
            if (r2 == 0) goto L86
            r5.s(r2)
        L86:
            r2 = 10
            int r2 = r7.getInt(r2, r0)
            r5.i(r2)
            r2 = 9
            int r2 = r7.getResourceId(r2, r0)
            if (r2 == 0) goto Lc4
            android.content.Context r3 = r6.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            android.view.View r2 = r3.inflate(r2, r6, r0)
            android.view.View r3 = r5.f29830c
            if (r3 == 0) goto Lb0
            int r4 = r5.f29829b
            r4 = r4 & 16
            if (r4 == 0) goto Lb0
            r6.removeView(r3)
        Lb0:
            r5.f29830c = r2
            if (r2 == 0) goto Lbd
            int r3 = r5.f29829b
            r3 = r3 & 16
            if (r3 == 0) goto Lbd
            r6.addView(r2)
        Lbd:
            int r2 = r5.f29829b
            r2 = r2 | 16
            r5.i(r2)
        Lc4:
            r2 = 13
            int r2 = r7.getLayoutDimension(r2, r0)
            if (r2 <= 0) goto Ld5
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            r3.height = r2
            r6.setLayoutParams(r3)
        Ld5:
            r2 = 7
            r3 = -1
            int r2 = r7.getDimensionPixelOffset(r2, r3)
            r4 = 3
            int r3 = r7.getDimensionPixelOffset(r4, r3)
            if (r2 >= 0) goto Le4
            if (r3 < 0) goto Lf4
        Le4:
            int r2 = java.lang.Math.max(r2, r0)
            int r3 = java.lang.Math.max(r3, r0)
            r6.d()
            q.P r4 = r6.f29737V
            r4.a(r2, r3)
        Lf4:
            r2 = 28
            int r2 = r7.getResourceId(r2, r0)
            if (r2 == 0) goto L109
            android.content.Context r3 = r6.getContext()
            r6.f29772x = r2
            q.A r4 = r6.f29741b
            if (r4 == 0) goto L109
            r4.setTextAppearance(r3, r2)
        L109:
            r2 = 26
            int r2 = r7.getResourceId(r2, r0)
            if (r2 == 0) goto L11e
            android.content.Context r3 = r6.getContext()
            r6.f29774y = r2
            q.A r4 = r6.f29743c
            if (r4 == 0) goto L11e
            r4.setTextAppearance(r3, r2)
        L11e:
            r2 = 22
            int r7 = r7.getResourceId(r2, r0)
            if (r7 == 0) goto L13b
            r6.setPopupTheme(r7)
            goto L13b
        L12a:
            android.graphics.drawable.Drawable r7 = r6.getNavigationIcon()
            if (r7 == 0) goto L137
            android.graphics.drawable.Drawable r7 = r6.getNavigationIcon()
            r5.f29841o = r7
            goto L139
        L137:
            r2 = 11
        L139:
            r5.f29829b = r2
        L13b:
            r1.g()
            int r7 = r5.f29840n
            r0 = 2132017394(0x7f1400f2, float:1.9673065E38)
            if (r0 != r7) goto L146
            goto L157
        L146:
            r5.f29840n = r0
            java.lang.CharSequence r7 = r6.getNavigationContentDescription()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L157
            int r7 = r5.f29840n
            r5.k(r7)
        L157:
            java.lang.CharSequence r7 = r6.getNavigationContentDescription()
            r5.f29837j = r7
            q.a0 r7 = new q.a0
            r7.<init>(r5)
            r6.setNavigationOnClickListener(r7)
            return
    }

    @Override // p330q.E
    public final boolean a() {
            r1 = this;
            androidx.appcompat.widget.Toolbar r1 = r1.f29828a
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L12
            androidx.appcompat.widget.ActionMenuView r1 = r1.f29739a
            if (r1 == 0) goto L12
            boolean r1 = r1.f29574U
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // p330q.E
    public final void b(androidx.appcompat.view.menu.f r4, androidx.appcompat.view.menu.j.a r5) {
            r3 = this;
            androidx.appcompat.widget.a r0 = r3.f29839m
            androidx.appcompat.widget.Toolbar r1 = r3.f29828a
            if (r0 != 0) goto L16
            androidx.appcompat.widget.a r0 = new androidx.appcompat.widget.a
            android.content.Context r2 = r1.getContext()
            r0.<init>(r2)
            r3.f29839m = r0
            r2 = 2131361909(0x7f0a0075, float:1.8343584E38)
            r0.f29379j = r2
        L16:
            androidx.appcompat.widget.a r3 = r3.f29839m
            r3.f29375e = r5
            if (r4 != 0) goto L21
            androidx.appcompat.widget.ActionMenuView r5 = r1.f29739a
            if (r5 != 0) goto L21
            goto L2a
        L21:
            r1.f()
            androidx.appcompat.widget.ActionMenuView r5 = r1.f29739a
            androidx.appcompat.view.menu.f r5 = r5.f29571M
            if (r5 != r4) goto L2b
        L2a:
            return
        L2b:
            if (r5 == 0) goto L37
            androidx.appcompat.widget.a r0 = r1.f29765q0
            r5.r(r0)
            androidx.appcompat.widget.Toolbar$f r0 = r1.f29766r0
            r5.r(r0)
        L37:
            androidx.appcompat.widget.Toolbar$f r5 = r1.f29766r0
            if (r5 != 0) goto L42
            androidx.appcompat.widget.Toolbar$f r5 = new androidx.appcompat.widget.Toolbar$f
            r5.<init>(r1)
            r1.f29766r0 = r5
        L42:
            r5 = 1
            r3.f29794T = r5
            if (r4 == 0) goto L54
            android.content.Context r5 = r1.f29758k
            r4.b(r3, r5)
            androidx.appcompat.widget.Toolbar$f r5 = r1.f29766r0
            android.content.Context r0 = r1.f29758k
            r4.b(r5, r0)
            goto L69
        L54:
            android.content.Context r4 = r1.f29758k
            r0 = 0
            r3.l(r4, r0)
            androidx.appcompat.widget.Toolbar$f r4 = r1.f29766r0
            android.content.Context r2 = r1.f29758k
            r4.l(r2, r0)
            r3.j(r5)
            androidx.appcompat.widget.Toolbar$f r4 = r1.f29766r0
            r4.j(r5)
        L69:
            androidx.appcompat.widget.ActionMenuView r4 = r1.f29739a
            int r5 = r1.l
            r4.setPopupTheme(r5)
            androidx.appcompat.widget.ActionMenuView r4 = r1.f29739a
            r4.setPresenter(r3)
            r1.f29765q0 = r3
            r1.w()
            return
    }

    @Override // p330q.E
    public final boolean c() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f29739a
            if (r0 == 0) goto L12
            androidx.appcompat.widget.a r0 = r0.f29575V
            if (r0 == 0) goto L12
            boolean r0 = r0.b()
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // p330q.E
    public final void collapseActionView() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            androidx.appcompat.widget.Toolbar$f r0 = r0.f29766r0
            if (r0 != 0) goto L8
            r0 = 0
            goto La
        L8:
            androidx.appcompat.view.menu.h r0 = r0.f29781b
        La:
            if (r0 == 0) goto Lf
            r0.collapseActionView()
        Lf:
            return
    }

    @Override // p330q.E
    public final boolean d() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            boolean r0 = r0.v()
            return r0
    }

    @Override // p330q.E
    public final boolean e() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f29739a
            if (r0 == 0) goto L12
            androidx.appcompat.widget.a r0 = r0.f29575V
            if (r0 == 0) goto L12
            boolean r0 = r0.m()
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // p330q.E
    public final void f() {
            r1 = this;
            r0 = 1
            r1.l = r0
            return
    }

    @Override // p330q.E
    public final boolean g() {
            r1 = this;
            androidx.appcompat.widget.Toolbar r1 = r1.f29828a
            androidx.appcompat.widget.ActionMenuView r1 = r1.f29739a
            if (r1 == 0) goto L16
            androidx.appcompat.widget.a r1 = r1.f29575V
            if (r1 == 0) goto L16
            androidx.appcompat.widget.a$c r0 = r1.f29798X
            if (r0 != 0) goto L14
            boolean r1 = r1.m()
            if (r1 == 0) goto L16
        L14:
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // p330q.E
    public final android.content.Context getContext() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            android.content.Context r0 = r0.getContext()
            return r0
    }

    @Override // p330q.E
    public final java.lang.CharSequence getTitle() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            java.lang.CharSequence r0 = r0.getTitle()
            return r0
    }

    @Override // p330q.E
    public final boolean h() {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            androidx.appcompat.widget.Toolbar$f r0 = r0.f29766r0
            if (r0 == 0) goto Lc
            androidx.appcompat.view.menu.h r0 = r0.f29781b
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // p330q.E
    public final void i(int r5) {
            r4 = this;
            int r0 = r4.f29829b
            r0 = r0 ^ r5
            r4.f29829b = r5
            if (r0 == 0) goto L5e
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L29
            r1 = r5 & 4
            if (r1 == 0) goto L13
            r4.t()
        L13:
            int r1 = r4.f29829b
            r1 = r1 & 4
            androidx.appcompat.widget.Toolbar r3 = r4.f29828a
            if (r1 == 0) goto L26
            android.graphics.drawable.Drawable r1 = r4.f29833f
            if (r1 == 0) goto L20
            goto L22
        L20:
            android.graphics.drawable.Drawable r1 = r4.f29841o
        L22:
            r3.setNavigationIcon(r1)
            goto L29
        L26:
            r3.setNavigationIcon(r2)
        L29:
            r1 = r0 & 3
            if (r1 == 0) goto L30
            r4.u()
        L30:
            r1 = r0 & 8
            androidx.appcompat.widget.Toolbar r3 = r4.f29828a
            if (r1 == 0) goto L4b
            r1 = r5 & 8
            if (r1 == 0) goto L45
            java.lang.CharSequence r1 = r4.f29835h
            r3.setTitle(r1)
            java.lang.CharSequence r1 = r4.f29836i
            r3.setSubtitle(r1)
            goto L4b
        L45:
            r3.setTitle(r2)
            r3.setSubtitle(r2)
        L4b:
            r0 = r0 & 16
            if (r0 == 0) goto L5e
            android.view.View r4 = r4.f29830c
            if (r4 == 0) goto L5e
            r5 = r5 & 16
            if (r5 == 0) goto L5b
            r3.addView(r4)
            return
        L5b:
            r3.removeView(r4)
        L5e:
            return
    }

    @Override // p330q.E
    public final p468x2.Q j(int r3, long r4) {
            r2 = this;
            androidx.appcompat.widget.Toolbar r0 = r2.f29828a
            x2.Q r0 = p468x2.E.b(r0)
            if (r3 != 0) goto Lb
            r1 = 1065353216(0x3f800000, float:1.0)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.a(r1)
            r0.c(r4)
            androidx.appcompat.widget.c$a r4 = new androidx.appcompat.widget.c$a
            r4.<init>(r2, r3)
            r0.d(r4)
            return r0
    }

    @Override // p330q.E
    public final void k(int r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto Le
        L4:
            androidx.appcompat.widget.Toolbar r0 = r1.f29828a
            android.content.Context r0 = r0.getContext()
            java.lang.String r2 = r0.getString(r2)
        Le:
            r1.r(r2)
            return
    }

    @Override // p330q.E
    public final void l(boolean r1) {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            r0.setCollapsible(r1)
            return
    }

    @Override // p330q.E
    public final void m() {
            r1 = this;
            androidx.appcompat.widget.Toolbar r1 = r1.f29828a
            androidx.appcompat.widget.ActionMenuView r1 = r1.f29739a
            if (r1 == 0) goto L1c
            androidx.appcompat.widget.a r1 = r1.f29575V
            if (r1 == 0) goto L1c
            r1.b()
            androidx.appcompat.widget.a$a r1 = r1.f29797W
            if (r1 == 0) goto L1c
            boolean r0 = r1.b()
            if (r0 == 0) goto L1c
            p.d r1 = r1.f29490i
            r1.dismiss()
        L1c:
            return
    }

    @Override // p330q.E
    public final void n() {
            r0 = this;
            return
    }

    @Override // p330q.E
    public final void o(int r2) {
            r1 = this;
            if (r2 == 0) goto Ld
            androidx.appcompat.widget.Toolbar r0 = r1.f29828a
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            r1.f29832e = r2
            r1.u()
            return
    }

    @Override // p330q.E
    public final void p(int r1) {
            r0 = this;
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            r0.setVisibility(r1)
            return
    }

    @Override // p330q.E
    public final int q() {
            r0 = this;
            int r0 = r0.f29829b
            return r0
    }

    @Override // p330q.E
    public final void r(java.lang.String r1) {
            r0 = this;
            r0.f29837j = r1
            r0.t()
            return
    }

    @Override // p330q.E
    public final void s(android.graphics.drawable.Drawable r3) {
            r2 = this;
            r2.f29833f = r3
            int r0 = r2.f29829b
            r0 = r0 & 4
            androidx.appcompat.widget.Toolbar r1 = r2.f29828a
            if (r0 == 0) goto L13
            if (r3 == 0) goto Ld
            goto Lf
        Ld:
            android.graphics.drawable.Drawable r3 = r2.f29841o
        Lf:
            r1.setNavigationIcon(r3)
            return
        L13:
            r2 = 0
            r1.setNavigationIcon(r2)
            return
    }

    @Override // p330q.E
    public final void setIcon(int r2) {
            r1 = this;
            if (r2 == 0) goto Ld
            androidx.appcompat.widget.Toolbar r0 = r1.f29828a
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            r1.setIcon(r2)
            return
    }

    @Override // p330q.E
    public final void setIcon(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f29831d = r1
            r0.u()
            return
    }

    @Override // p330q.E
    public final void setTitle(java.lang.CharSequence r2) {
            r1 = this;
            r0 = 1
            r1.f29834g = r0
            r1.f29835h = r2
            int r0 = r1.f29829b
            r0 = r0 & 8
            if (r0 == 0) goto L1b
            androidx.appcompat.widget.Toolbar r0 = r1.f29828a
            r0.setTitle(r2)
            boolean r1 = r1.f29834g
            if (r1 == 0) goto L1b
            android.view.View r1 = r0.getRootView()
            p468x2.E.l(r1, r2)
        L1b:
            return
    }

    @Override // p330q.E
    public final void setWindowCallback(android.view.Window.Callback r1) {
            r0 = this;
            r0.f29838k = r1
            return
    }

    @Override // p330q.E
    public final void setWindowTitle(java.lang.CharSequence r2) {
            r1 = this;
            boolean r0 = r1.f29834g
            if (r0 != 0) goto L1c
            r1.f29835h = r2
            int r0 = r1.f29829b
            r0 = r0 & 8
            if (r0 == 0) goto L1c
            androidx.appcompat.widget.Toolbar r0 = r1.f29828a
            r0.setTitle(r2)
            boolean r1 = r1.f29834g
            if (r1 == 0) goto L1c
            android.view.View r1 = r0.getRootView()
            p468x2.E.l(r1, r2)
        L1c:
            return
    }

    public final void t() {
            r2 = this;
            int r0 = r2.f29829b
            r0 = r0 & 4
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r2.f29837j
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            androidx.appcompat.widget.Toolbar r1 = r2.f29828a
            if (r0 == 0) goto L16
            int r2 = r2.f29840n
            r1.setNavigationContentDescription(r2)
            return
        L16:
            java.lang.CharSequence r2 = r2.f29837j
            r1.setNavigationContentDescription(r2)
        L1b:
            return
    }

    public final void u() {
            r2 = this;
            int r0 = r2.f29829b
            r1 = r0 & 2
            if (r1 == 0) goto L15
            r0 = r0 & 1
            if (r0 == 0) goto L12
            android.graphics.drawable.Drawable r0 = r2.f29832e
            if (r0 == 0) goto Lf
            goto L16
        Lf:
            android.graphics.drawable.Drawable r0 = r2.f29831d
            goto L16
        L12:
            android.graphics.drawable.Drawable r0 = r2.f29831d
            goto L16
        L15:
            r0 = 0
        L16:
            androidx.appcompat.widget.Toolbar r2 = r2.f29828a
            r2.setLogo(r0)
            return
    }
}
