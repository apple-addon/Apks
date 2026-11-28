package p105ef;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.button.MaterialButton f57312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bf.j f57313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f57320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.content.res.ColorStateList f57321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.content.res.ColorStateList f57322k;
    public android.content.res.ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bf.g f57323m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57324n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f57325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f57326p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f57327q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f57328r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public android.graphics.drawable.RippleDrawable f57329s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f57330t;

    public a(com.google.android.material.button.MaterialButton r2, Bf.j r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f57324n = r0
            r1.f57325o = r0
            r1.f57326p = r0
            r0 = 1
            r1.f57328r = r0
            r1.f57312a = r2
            r1.f57313b = r3
            return
    }

    public final Bf.n a() {
            r3 = this;
            android.graphics.drawable.RippleDrawable r0 = r3.f57329s
            if (r0 == 0) goto L26
            int r0 = r0.getNumberOfLayers()
            r1 = 1
            if (r0 <= r1) goto L26
            android.graphics.drawable.RippleDrawable r0 = r3.f57329s
            int r0 = r0.getNumberOfLayers()
            r2 = 2
            if (r0 <= r2) goto L1d
            android.graphics.drawable.RippleDrawable r3 = r3.f57329s
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r2)
            Bf.n r3 = (Bf.n) r3
            return r3
        L1d:
            android.graphics.drawable.RippleDrawable r3 = r3.f57329s
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r1)
            Bf.n r3 = (Bf.n) r3
            return r3
        L26:
            r3 = 0
            return r3
    }

    public final Bf.g b(boolean r2) {
            r1 = this;
            android.graphics.drawable.RippleDrawable r0 = r1.f57329s
            if (r0 == 0) goto L22
            int r0 = r0.getNumberOfLayers()
            if (r0 <= 0) goto L22
            android.graphics.drawable.RippleDrawable r1 = r1.f57329s
            r0 = 0
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r0)
            android.graphics.drawable.InsetDrawable r1 = (android.graphics.drawable.InsetDrawable) r1
            android.graphics.drawable.Drawable r1 = r1.getDrawable()
            android.graphics.drawable.LayerDrawable r1 = (android.graphics.drawable.LayerDrawable) r1
            r2 = r2 ^ 1
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            Bf.g r1 = (Bf.g) r1
            return r1
        L22:
            r1 = 0
            return r1
    }

    public final void c(Bf.j r3) {
            r2 = this;
            r2.f57313b = r3
            r0 = 0
            Bf.g r1 = r2.b(r0)
            if (r1 == 0) goto L10
            Bf.g r0 = r2.b(r0)
            r0.setShapeAppearanceModel(r3)
        L10:
            r0 = 1
            Bf.g r1 = r2.b(r0)
            if (r1 == 0) goto L1e
            Bf.g r0 = r2.b(r0)
            r0.setShapeAppearanceModel(r3)
        L1e:
            Bf.n r0 = r2.a()
            if (r0 == 0) goto L2b
            Bf.n r2 = r2.a()
            r2.setShapeAppearanceModel(r3)
        L2b:
            return
    }

    public final void d(int r9, int r10) {
            r8 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            com.google.android.material.button.MaterialButton r0 = r8.f57312a
            int r1 = r0.getPaddingStart()
            int r2 = r0.getPaddingTop()
            int r3 = r0.getPaddingEnd()
            int r4 = r0.getPaddingBottom()
            int r5 = r8.f57316e
            int r6 = r8.f57317f
            r8.f57317f = r10
            r8.f57316e = r9
            boolean r7 = r8.f57325o
            if (r7 != 0) goto L23
            r8.e()
        L23:
            int r2 = r2 + r9
            int r2 = r2 - r5
            int r4 = r4 + r10
            int r4 = r4 - r6
            r0.setPaddingRelative(r1, r2, r3, r4)
            return
    }

    public final void e() {
            r12 = this;
            r0 = 0
            Bf.g r1 = new Bf.g
            Bf.j r2 = r12.f57313b
            r1.<init>(r2)
            com.google.android.material.button.MaterialButton r2 = r12.f57312a
            android.content.Context r3 = r2.getContext()
            r1.k(r3)
            android.content.res.ColorStateList r3 = r12.f57321j
            r1.setTintList(r3)
            android.graphics.PorterDuff$Mode r3 = r12.f57320i
            if (r3 == 0) goto L1d
            r1.setTintMode(r3)
        L1d:
            int r3 = r12.f57319h
            float r3 = (float) r3
            android.content.res.ColorStateList r4 = r12.f57322k
            Bf.g$b r5 = r1.f1316a
            r5.f1338j = r3
            r1.invalidateSelf()
            r1.r(r4)
            Bf.g r3 = new Bf.g
            Bf.j r4 = r12.f57313b
            r3.<init>(r4)
            r3.setTint(r0)
            int r4 = r12.f57319h
            float r4 = (float) r4
            boolean r5 = r12.f57324n
            if (r5 == 0) goto L45
            r5 = 2130968955(0x7f04017b, float:1.7546578E38)
            int r5 = F2.a.g(r2, r5)
            goto L46
        L45:
            r5 = r0
        L46:
            Bf.g$b r6 = r3.f1316a
            r6.f1338j = r4
            r3.invalidateSelf()
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r5)
            r3.r(r4)
            Bf.g r4 = new Bf.g
            Bf.j r5 = r12.f57313b
            r4.<init>(r5)
            r12.f57323m = r4
            r5 = -1
            r4.setTint(r5)
            android.graphics.drawable.RippleDrawable r4 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r5 = r12.l
            android.content.res.ColorStateList r5 = p500yf.a.c(r5)
            android.graphics.drawable.LayerDrawable r7 = new android.graphics.drawable.LayerDrawable
            r6 = 2
            android.graphics.drawable.Drawable[] r6 = new android.graphics.drawable.Drawable[r6]
            r6[r0] = r3
            r3 = 1
            r6[r3] = r1
            r7.<init>(r6)
            android.graphics.drawable.InsetDrawable r6 = new android.graphics.drawable.InsetDrawable
            int r8 = r12.f57314c
            int r9 = r12.f57316e
            int r10 = r12.f57315d
            int r11 = r12.f57317f
            r6.<init>(r7, r8, r9, r10, r11)
            Bf.g r1 = r12.f57323m
            r4.<init>(r5, r6, r1)
            r12.f57329s = r4
            r2.setInternalBackground(r4)
            Bf.g r0 = r12.b(r0)
            if (r0 == 0) goto La0
            int r12 = r12.f57330t
            float r12 = (float) r12
            r0.l(r12)
            int[] r12 = r2.getDrawableState()
            r0.setState(r12)
        La0:
            return
    }

    public final void f() {
            r6 = this;
            r0 = 0
            Bf.g r1 = r6.b(r0)
            r2 = 1
            Bf.g r2 = r6.b(r2)
            if (r1 == 0) goto L3b
            int r3 = r6.f57319h
            float r3 = (float) r3
            android.content.res.ColorStateList r4 = r6.f57322k
            Bf.g$b r5 = r1.f1316a
            r5.f1338j = r3
            r1.invalidateSelf()
            r1.r(r4)
            if (r2 == 0) goto L3b
            int r1 = r6.f57319h
            float r1 = (float) r1
            boolean r3 = r6.f57324n
            if (r3 == 0) goto L2d
            com.google.android.material.button.MaterialButton r6 = r6.f57312a
            r0 = 2130968955(0x7f04017b, float:1.7546578E38)
            int r0 = F2.a.g(r6, r0)
        L2d:
            Bf.g$b r6 = r2.f1316a
            r6.f1338j = r1
            r2.invalidateSelf()
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r0)
            r2.r(r6)
        L3b:
            return
    }
}
