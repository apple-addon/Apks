package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p310p.d implements android.widget.PopupWindow.OnDismissListener, android.view.View.OnKeyListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public androidx.appcompat.view.menu.j.a f29494H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.ViewTreeObserver f29495L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f29496M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f29497Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f29498T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f29499U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f29500V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f29501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.view.menu.f f29502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.appcompat.view.menu.e f29503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p330q.M f29507h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.appcompat.view.menu.l.a f29508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.appcompat.view.menu.l.b f29509k;
    public androidx.appcompat.view.menu.i.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.view.View f29510x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.view.View f29511y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.l f29512a;

        public a(androidx.appcompat.view.menu.l r1) {
                r0 = this;
                r0.<init>()
                r0.f29512a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r2 = this;
                androidx.appcompat.view.menu.l r2 = r2.f29512a
                boolean r0 = r2.b()
                if (r0 == 0) goto L20
                q.M r0 = r2.f29507h
                boolean r1 = r0.f68716a0
                if (r1 != 0) goto L20
                android.view.View r1 = r2.f29511y
                if (r1 == 0) goto L1d
                boolean r1 = r1.isShown()
                if (r1 != 0) goto L19
                goto L1d
            L19:
                r0.a()
                return
            L1d:
                r2.dismiss()
            L20:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.l f29513a;

        public b(androidx.appcompat.view.menu.l r1) {
                r0 = this;
                r0.<init>()
                r0.f29513a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r1) {
                r0 = this;
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r3) {
                r2 = this;
                androidx.appcompat.view.menu.l r0 = r2.f29513a
                android.view.ViewTreeObserver r1 = r0.f29495L
                if (r1 == 0) goto L19
                boolean r1 = r1.isAlive()
                if (r1 != 0) goto L12
                android.view.ViewTreeObserver r1 = r3.getViewTreeObserver()
                r0.f29495L = r1
            L12:
                android.view.ViewTreeObserver r1 = r0.f29495L
                androidx.appcompat.view.menu.l$a r0 = r0.f29508j
                r1.removeGlobalOnLayoutListener(r0)
            L19:
                r3.removeOnAttachStateChangeListener(r2)
                return
        }
    }

    public l(int r4, android.content.Context r5, android.view.View r6, androidx.appcompat.view.menu.f r7, boolean r8) {
            r3 = this;
            r3.<init>()
            androidx.appcompat.view.menu.l$a r0 = new androidx.appcompat.view.menu.l$a
            r0.<init>(r3)
            r3.f29508j = r0
            androidx.appcompat.view.menu.l$b r0 = new androidx.appcompat.view.menu.l$b
            r0.<init>(r3)
            r3.f29509k = r0
            r0 = 0
            r3.f29499U = r0
            r3.f29501b = r5
            r3.f29502c = r7
            r3.f29504e = r8
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r5)
            androidx.appcompat.view.menu.e r1 = new androidx.appcompat.view.menu.e
            r2 = 2131558419(0x7f0d0013, float:1.8742153E38)
            r1.<init>(r7, r0, r8, r2)
            r3.f29503d = r1
            r3.f29506g = r4
            android.content.res.Resources r8 = r5.getResources()
            android.util.DisplayMetrics r0 = r8.getDisplayMetrics()
            int r0 = r0.widthPixels
            int r0 = r0 / 2
            r1 = 2131165207(0x7f070017, float:1.7944625E38)
            int r8 = r8.getDimensionPixelSize(r1)
            int r8 = java.lang.Math.max(r0, r8)
            r3.f29505f = r8
            r3.f29510x = r6
            q.M r6 = new q.M
            r8 = 0
            r6.<init>(r5, r8, r4)
            r3.f29507h = r6
            r7.b(r3, r5)
            return
    }

    @Override // p310p.f
    public final void a() {
            r7 = this;
            boolean r0 = r7.b()
            if (r0 == 0) goto L7
            return
        L7:
            boolean r0 = r7.f29496M
            if (r0 != 0) goto Lab
            android.view.View r0 = r7.f29510x
            if (r0 == 0) goto Lab
            r7.f29511y = r0
            q.M r0 = r7.f29507h
            q.q r1 = r0.f68718b0
            r1.setOnDismissListener(r7)
            r0.f68706M = r7
            r1 = 1
            r0.f68716a0 = r1
            q.q r2 = r0.f68718b0
            r2.setFocusable(r1)
            android.view.View r2 = r7.f29511y
            android.view.ViewTreeObserver r3 = r7.f29495L
            r4 = 0
            if (r3 != 0) goto L2b
            r3 = r1
            goto L2c
        L2b:
            r3 = r4
        L2c:
            android.view.ViewTreeObserver r5 = r2.getViewTreeObserver()
            r7.f29495L = r5
            if (r3 == 0) goto L39
            androidx.appcompat.view.menu.l$a r3 = r7.f29508j
            r5.addOnGlobalLayoutListener(r3)
        L39:
            androidx.appcompat.view.menu.l$b r3 = r7.f29509k
            r2.addOnAttachStateChangeListener(r3)
            r0.f68705L = r2
            int r2 = r7.f29499U
            r0.f68727x = r2
            boolean r2 = r7.f29497Q
            android.content.Context r3 = r7.f29501b
            androidx.appcompat.view.menu.e r5 = r7.f29503d
            if (r2 != 0) goto L56
            int r2 = r7.f29505f
            int r2 = p310p.d.n(r5, r3, r2)
            r7.f29498T = r2
            r7.f29497Q = r1
        L56:
            int r1 = r7.f29498T
            r0.r(r1)
            r1 = 2
            q.q r2 = r0.f68718b0
            r2.setInputMethodMode(r1)
            android.graphics.Rect r1 = r7.f67486a
            r2 = 0
            if (r1 == 0) goto L6c
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r1)
            goto L6d
        L6c:
            r6 = r2
        L6d:
            r0.f68714Z = r6
            r0.a()
            q.G r1 = r0.f68719c
            r1.setOnKeyListener(r7)
            boolean r6 = r7.f29500V
            if (r6 == 0) goto La4
            androidx.appcompat.view.menu.f r7 = r7.f29502c
            java.lang.CharSequence r6 = r7.f29440m
            if (r6 == 0) goto La4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            r6 = 2131558418(0x7f0d0012, float:1.8742151E38)
            android.view.View r3 = r3.inflate(r6, r1, r4)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r6 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r6 = r3.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L9e
            java.lang.CharSequence r7 = r7.f29440m
            r6.setText(r7)
        L9e:
            r3.setEnabled(r4)
            r1.addHeaderView(r3, r2, r4)
        La4:
            r0.n(r5)
            r0.a()
            return
        Lab:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "StandardMenuPopup cannot be used without an anchor"
            r7.<init>(r0)
            throw r7
    }

    @Override // p310p.f
    public final boolean b() {
            r1 = this;
            boolean r0 = r1.f29496M
            if (r0 != 0) goto L10
            q.M r1 = r1.f29507h
            q.q r1 = r1.f68718b0
            boolean r1 = r1.isShowing()
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f r2, boolean r3) {
            r1 = this;
            androidx.appcompat.view.menu.f r0 = r1.f29502c
            if (r2 == r0) goto L5
            goto Lf
        L5:
            r1.dismiss()
            androidx.appcompat.view.menu.j$a r1 = r1.f29494H
            if (r1 == 0) goto Lf
            r1.c(r2, r3)
        Lf:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void d(androidx.appcompat.view.menu.j.a r1) {
            r0 = this;
            r0.f29494H = r1
            return
    }

    @Override // p310p.f
    public final void dismiss() {
            r1 = this;
            boolean r0 = r1.b()
            if (r0 == 0) goto Lb
            q.M r1 = r1.f29507h
            r1.dismiss()
        Lb:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(android.os.Parcelable r1) {
            r0 = this;
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(androidx.appcompat.view.menu.m r9) {
            r8 = this;
            boolean r0 = r9.hasVisibleItems()
            r1 = 0
            if (r0 == 0) goto L71
            androidx.appcompat.view.menu.i r2 = new androidx.appcompat.view.menu.i
            android.view.View r5 = r8.f29511y
            android.content.Context r4 = r8.f29501b
            boolean r7 = r8.f29504e
            int r3 = r8.f29506g
            r6 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.appcompat.view.menu.j$a r9 = r8.f29494H
            r2.f29489h = r9
            p.d r0 = r2.f29490i
            if (r0 == 0) goto L20
            r0.d(r9)
        L20:
            boolean r9 = p310p.d.w(r6)
            r2.f29488g = r9
            p.d r0 = r2.f29490i
            if (r0 == 0) goto L2d
            r0.q(r9)
        L2d:
            androidx.appcompat.view.menu.i$a r9 = r8.l
            r2.f29491j = r9
            r9 = 0
            r8.l = r9
            androidx.appcompat.view.menu.f r9 = r8.f29502c
            r9.c(r1)
            q.M r9 = r8.f29507h
            int r0 = r9.f68722f
            int r9 = r9.l()
            int r3 = r8.f29499U
            android.view.View r4 = r8.f29510x
            int r4 = r4.getLayoutDirection()
            int r3 = android.view.Gravity.getAbsoluteGravity(r3, r4)
            r3 = r3 & 7
            r4 = 5
            if (r3 != r4) goto L59
            android.view.View r3 = r8.f29510x
            int r3 = r3.getWidth()
            int r0 = r0 + r3
        L59:
            boolean r3 = r2.b()
            r4 = 1
            if (r3 == 0) goto L61
            goto L69
        L61:
            android.view.View r3 = r2.f29486e
            if (r3 != 0) goto L66
            goto L71
        L66:
            r2.d(r0, r9, r4, r4)
        L69:
            androidx.appcompat.view.menu.j$a r8 = r8.f29494H
            if (r8 == 0) goto L70
            r8.d(r6)
        L70:
            return r4
        L71:
            return r1
    }

    @Override // androidx.appcompat.view.menu.j
    public final android.os.Parcelable h() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean r1) {
            r0 = this;
            r1 = 0
            r0.f29497Q = r1
            androidx.appcompat.view.menu.e r0 = r0.f29503d
            if (r0 == 0) goto La
            r0.notifyDataSetChanged()
        La:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p310p.d
    public final void m(androidx.appcompat.view.menu.f r1) {
            r0 = this;
            return
    }

    @Override // p310p.f
    public final p330q.G o() {
            r0 = this;
            q.M r0 = r0.f29507h
            q.G r0 = r0.f68719c
            return r0
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
            r2 = this;
            r0 = 1
            r2.f29496M = r0
            androidx.appcompat.view.menu.f r1 = r2.f29502c
            r1.c(r0)
            android.view.ViewTreeObserver r0 = r2.f29495L
            if (r0 == 0) goto L24
            boolean r0 = r0.isAlive()
            if (r0 != 0) goto L1a
            android.view.View r0 = r2.f29511y
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r2.f29495L = r0
        L1a:
            android.view.ViewTreeObserver r0 = r2.f29495L
            androidx.appcompat.view.menu.l$a r1 = r2.f29508j
            r0.removeGlobalOnLayoutListener(r1)
            r0 = 0
            r2.f29495L = r0
        L24:
            android.view.View r0 = r2.f29511y
            androidx.appcompat.view.menu.l$b r1 = r2.f29509k
            r0.removeOnAttachStateChangeListener(r1)
            androidx.appcompat.view.menu.i$a r2 = r2.l
            if (r2 == 0) goto L32
            r2.onDismiss()
        L32:
            return
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(android.view.View r1, int r2, android.view.KeyEvent r3) {
            r0 = this;
            int r1 = r3.getAction()
            r3 = 1
            if (r1 != r3) goto Lf
            r1 = 82
            if (r2 != r1) goto Lf
            r0.dismiss()
            return r3
        Lf:
            r0 = 0
            return r0
    }

    @Override // p310p.d
    public final void p(android.view.View r1) {
            r0 = this;
            r0.f29510x = r1
            return
    }

    @Override // p310p.d
    public final void q(boolean r1) {
            r0 = this;
            androidx.appcompat.view.menu.e r0 = r0.f29503d
            r0.f29424c = r1
            return
    }

    @Override // p310p.d
    public final void r(int r1) {
            r0 = this;
            r0.f29499U = r1
            return
    }

    @Override // p310p.d
    public final void s(int r1) {
            r0 = this;
            q.M r0 = r0.f29507h
            r0.f68722f = r1
            return
    }

    @Override // p310p.d
    public final void t(android.widget.PopupWindow.OnDismissListener r1) {
            r0 = this;
            androidx.appcompat.view.menu.i$a r1 = (androidx.appcompat.view.menu.i.a) r1
            r0.l = r1
            return
    }

    @Override // p310p.d
    public final void u(boolean r1) {
            r0 = this;
            r0.f29500V = r1
            return
    }

    @Override // p310p.d
    public final void v(int r1) {
            r0 = this;
            q.M r0 = r0.f29507h
            r0.i(r1)
            return
    }
}
