package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends Gf.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.animation.TimeInterpolator f5434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.widget.AutoCompleteTextView f5435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Gf.m f5436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Gf.n f5437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2.a f5438k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5440n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5441o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public android.view.accessibility.AccessibilityManager f5442p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public android.animation.ValueAnimator f5443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public android.animation.ValueAnimator f5444r;

    public q(com.google.android.material.textfield.a r4) {
            r3 = this;
            r3.<init>(r4)
            Gf.m r0 = new Gf.m
            r1 = 0
            r0.<init>(r3, r1)
            r3.f5436i = r0
            Gf.n r0 = new Gf.n
            r0.<init>(r3)
            r3.f5437j = r0
            C2.a r0 = new C2.a
            r1 = 2
            r0.<init>(r3, r1)
            r3.f5438k = r0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.f5441o = r0
            android.content.Context r0 = r4.getContext()
            r1 = 2130969613(0x7f04040d, float:1.7547913E38)
            r2 = 67
            int r0 = p404tf.k.c(r0, r1, r2)
            r3.f5433f = r0
            android.content.Context r0 = r4.getContext()
            r2 = 50
            int r0 = p404tf.k.c(r0, r1, r2)
            r3.f5432e = r0
            android.content.Context r4 = r4.getContext()
            android.view.animation.LinearInterpolator r0 = Xe.b.f26355a
            r1 = 2130969622(0x7f040416, float:1.7547931E38)
            android.animation.TimeInterpolator r4 = p404tf.k.d(r4, r1, r0)
            r3.f5434g = r4
            return
    }

    @Override // Gf.r
    public final void a() {
            r3 = this;
            android.view.accessibility.AccessibilityManager r0 = r3.f5442p
            boolean r0 = r0.isTouchExplorationEnabled()
            if (r0 == 0) goto L1d
            android.widget.AutoCompleteTextView r0 = r3.f5435h
            boolean r0 = com.apple.android.music.library3.X0.f(r0)
            if (r0 == 0) goto L1d
            com.google.android.material.internal.CheckableImageButton r0 = r3.f5448d
            boolean r0 = r0.hasFocus()
            if (r0 != 0) goto L1d
            android.widget.AutoCompleteTextView r0 = r3.f5435h
            r0.dismissDropDown()
        L1d:
            android.widget.AutoCompleteTextView r0 = r3.f5435h
            Gf.o r1 = new Gf.o
            r2 = 0
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    @Override // Gf.r
    public final int c() {
            r0 = this;
            r0 = 2132018474(0x7f14052a, float:1.9675256E38)
            return r0
    }

    @Override // Gf.r
    public final int d() {
            r0 = this;
            r0 = 2131232562(0x7f080732, float:1.8081237E38)
            return r0
    }

    @Override // Gf.r
    public final android.view.View.OnFocusChangeListener e() {
            r0 = this;
            Gf.n r0 = r0.f5437j
            return r0
    }

    @Override // Gf.r
    public final android.view.View.OnClickListener f() {
            r0 = this;
            Gf.m r0 = r0.f5436i
            return r0
    }

    @Override // Gf.r
    public final p488y2.d h() {
            r0 = this;
            C2.a r0 = r0.f5438k
            return r0
    }

    @Override // Gf.r
    public final boolean i(int r1) {
            r0 = this;
            if (r1 == 0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    @Override // Gf.r
    public final boolean j() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    @Override // Gf.r
    public final boolean l() {
            r0 = this;
            boolean r0 = r0.f5440n
            return r0
    }

    @Override // Gf.r
    public final void m(android.widget.EditText r3) {
            r2 = this;
            boolean r0 = r3 instanceof android.widget.AutoCompleteTextView
            if (r0 == 0) goto L42
            r0 = r3
            android.widget.AutoCompleteTextView r0 = (android.widget.AutoCompleteTextView) r0
            r2.f5435h = r0
            Gf.k r1 = new Gf.k
            r1.<init>(r2)
            r0.setOnTouchListener(r1)
            android.widget.AutoCompleteTextView r0 = r2.f5435h
            Gf.l r1 = new Gf.l
            r1.<init>(r2)
            r0.setOnDismissListener(r1)
            android.widget.AutoCompleteTextView r0 = r2.f5435h
            r1 = 0
            r0.setThreshold(r1)
            com.google.android.material.textfield.TextInputLayout r0 = r2.f5445a
            r1 = 0
            r0.setErrorIconDrawable(r1)
            boolean r3 = com.apple.android.music.library3.X0.f(r3)
            if (r3 != 0) goto L3d
            android.view.accessibility.AccessibilityManager r3 = r2.f5442p
            boolean r3 = r3.isTouchExplorationEnabled()
            if (r3 == 0) goto L3d
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f5448d
            r3 = 2
            r2.setImportantForAccessibility(r3)
        L3d:
            r2 = 1
            r0.setEndIconVisible(r2)
            return
        L42:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used."
            r2.<init>(r3)
            throw r2
    }

    @Override // Gf.r
    public final void n(p488y2.j r1) {
            r0 = this;
            android.widget.AutoCompleteTextView r0 = r0.f5435h
            boolean r0 = com.apple.android.music.library3.X0.f(r0)
            if (r0 != 0) goto L11
            java.lang.Class<android.widget.Spinner> r0 = android.widget.Spinner.class
            java.lang.String r0 = r0.getName()
            r1.h(r0)
        L11:
            android.view.accessibility.AccessibilityNodeInfo r0 = r1.f84798a
            boolean r1 = r0.isShowingHintText()
            if (r1 == 0) goto L1d
            r1 = 0
            r0.setHintText(r1)
        L1d:
            return
    }

    @Override // Gf.r
    @android.annotation.SuppressLint({"WrongConstant"})
    public final void o(android.view.accessibility.AccessibilityEvent r4) {
            r3 = this;
            android.view.accessibility.AccessibilityManager r0 = r3.f5442p
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L45
            android.widget.AutoCompleteTextView r0 = r3.f5435h
            boolean r0 = com.apple.android.music.library3.X0.f(r0)
            if (r0 == 0) goto L11
            goto L45
        L11:
            int r0 = r4.getEventType()
            r1 = 32768(0x8000, float:4.5918E-41)
            r2 = 1
            if (r0 == r1) goto L23
            int r0 = r4.getEventType()
            r1 = 8
            if (r0 != r1) goto L31
        L23:
            boolean r0 = r3.f5440n
            if (r0 == 0) goto L31
            android.widget.AutoCompleteTextView r0 = r3.f5435h
            boolean r0 = r0.isPopupShowing()
            if (r0 != 0) goto L31
            r0 = r2
            goto L32
        L31:
            r0 = 0
        L32:
            int r4 = r4.getEventType()
            if (r4 == r2) goto L3a
            if (r0 == 0) goto L45
        L3a:
            r3.u()
            r3.f5439m = r2
            long r0 = java.lang.System.currentTimeMillis()
            r3.f5441o = r0
        L45:
            return
    }

    @Override // Gf.r
    public final void r() {
            r5 = this;
            r0 = 2
            float[] r1 = new float[r0]
            r1 = {x0050: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r1)
            android.animation.TimeInterpolator r2 = r5.f5434g
            r1.setInterpolator(r2)
            int r3 = r5.f5433f
            long r3 = (long) r3
            r1.setDuration(r3)
            Gf.j r3 = new Gf.j
            r3.<init>(r5)
            r1.addUpdateListener(r3)
            r5.f5444r = r1
            float[] r0 = new float[r0]
            r0 = {x0058: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            r0.setInterpolator(r2)
            int r1 = r5.f5432e
            long r1 = (long) r1
            r0.setDuration(r1)
            Gf.j r1 = new Gf.j
            r1.<init>(r5)
            r0.addUpdateListener(r1)
            r5.f5443q = r0
            Gf.p r1 = new Gf.p
            r1.<init>(r5)
            r0.addListener(r1)
            android.content.Context r0 = r5.f5447c
            java.lang.String r1 = "accessibility"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            r5.f5442p = r0
            return
    }

    @Override // Gf.r
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public final void s() {
            r2 = this;
            android.widget.AutoCompleteTextView r0 = r2.f5435h
            if (r0 == 0) goto Ld
            r1 = 0
            r0.setOnTouchListener(r1)
            android.widget.AutoCompleteTextView r2 = r2.f5435h
            r2.setOnDismissListener(r1)
        Ld:
            return
    }

    public final void t(boolean r2) {
            r1 = this;
            boolean r0 = r1.f5440n
            if (r0 == r2) goto L10
            r1.f5440n = r2
            android.animation.ValueAnimator r2 = r1.f5444r
            r2.cancel()
            android.animation.ValueAnimator r1 = r1.f5443q
            r1.start()
        L10:
            return
    }

    public final void u() {
            r7 = this;
            android.widget.AutoCompleteTextView r0 = r7.f5435h
            if (r0 != 0) goto L5
            return
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.f5441o
            long r0 = r0 - r2
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r2 < 0) goto L1d
            r5 = 300(0x12c, double:1.48E-321)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L1b
            goto L1d
        L1b:
            r0 = r4
            goto L1e
        L1d:
            r0 = r3
        L1e:
            if (r0 == 0) goto L22
            r7.f5439m = r4
        L22:
            boolean r0 = r7.f5439m
            if (r0 != 0) goto L41
            boolean r0 = r7.f5440n
            r0 = r0 ^ r3
            r7.t(r0)
            boolean r0 = r7.f5440n
            if (r0 == 0) goto L3b
            android.widget.AutoCompleteTextView r0 = r7.f5435h
            r0.requestFocus()
            android.widget.AutoCompleteTextView r7 = r7.f5435h
            r7.showDropDown()
            return
        L3b:
            android.widget.AutoCompleteTextView r7 = r7.f5435h
            r7.dismissDropDown()
            return
        L41:
            r7.f5439m = r4
            return
    }
}
