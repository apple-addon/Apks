package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends android.widget.CompoundButton {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final androidx.appcompat.widget.SwitchCompat.a f29686w0 = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int[] f29687x0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f29688H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.CharSequence f29689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.CharSequence f29690M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.CharSequence f29691Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.CharSequence f29692T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f29693U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f29694V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f29695W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29696a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f29697a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.res.ColorStateList f29698b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f29699b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f29700c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.view.VelocityTracker f29701c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29702d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f29703d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29704e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f29705e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29706f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f29707f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.res.ColorStateList f29708g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f29709g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f29710h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f29711h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f29712i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29713j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f29714j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29715k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f29716k0;
    public int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f29717l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f29718m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final android.text.TextPaint f29719n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final android.content.res.ColorStateList f29720o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public android.text.StaticLayout f29721p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public android.text.StaticLayout f29722q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final p269n.a f29723r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.animation.ObjectAnimator f29724s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public p330q.C5733l f29725t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public androidx.appcompat.widget.SwitchCompat.b f29726u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final android.graphics.Rect f29727v0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29728x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29729y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<androidx.appcompat.widget.SwitchCompat, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(androidx.appcompat.widget.SwitchCompat r1) {
                r0 = this;
                androidx.appcompat.widget.SwitchCompat r1 = (androidx.appcompat.widget.SwitchCompat) r1
                float r0 = r1.f29705e0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(androidx.appcompat.widget.SwitchCompat r1, java.lang.Float r2) {
                r0 = this;
                androidx.appcompat.widget.SwitchCompat r1 = (androidx.appcompat.widget.SwitchCompat) r1
                java.lang.Float r2 = (java.lang.Float) r2
                float r0 = r2.floatValue()
                r1.setThumbPosition(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.emoji2.text.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference f29730a;

        public b(androidx.appcompat.widget.SwitchCompat r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f29730a = r0
                return
        }

        @Override // androidx.emoji2.text.c.e
        public final void a() {
                r0 = this;
                java.lang.ref.WeakReference r0 = r0.f29730a
                java.lang.Object r0 = r0.get()
                androidx.appcompat.widget.SwitchCompat r0 = (androidx.appcompat.widget.SwitchCompat) r0
                if (r0 == 0) goto Ld
                r0.c()
            Ld:
                return
        }

        @Override // androidx.emoji2.text.c.e
        public final void b() {
                r0 = this;
                java.lang.ref.WeakReference r0 = r0.f29730a
                java.lang.Object r0 = r0.get()
                androidx.appcompat.widget.SwitchCompat r0 = (androidx.appcompat.widget.SwitchCompat) r0
                if (r0 == 0) goto Ld
                r0.c()
            Ld:
                return
        }
    }

    static {
            androidx.appcompat.widget.SwitchCompat$a r0 = new androidx.appcompat.widget.SwitchCompat$a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "thumbPos"
            r0.<init>(r1, r2)
            androidx.appcompat.widget.SwitchCompat.f29686w0 = r0
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            androidx.appcompat.widget.SwitchCompat.f29687x0 = r0
            return
    }

    public SwitchCompat(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SwitchCompat(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969945(0x7f040559, float:1.7548586E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public SwitchCompat(android.content.Context r13, android.util.AttributeSet r14, int r15) {
            r12 = this;
            r12.<init>(r13, r14, r15)
            r0 = 0
            r12.f29698b = r0
            r12.f29700c = r0
            r1 = 0
            r12.f29702d = r1
            r12.f29704e = r1
            r12.f29708g = r0
            r12.f29710h = r0
            r12.f29713j = r1
            r12.f29715k = r1
            android.view.VelocityTracker r2 = android.view.VelocityTracker.obtain()
            r12.f29701c0 = r2
            r2 = 1
            r12.f29718m0 = r2
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r12.f29727v0 = r3
            android.content.Context r3 = r12.getContext()
            p330q.S.a(r12, r3)
            android.text.TextPaint r3 = new android.text.TextPaint
            r3.<init>(r2)
            r12.f29719n0 = r3
            android.content.res.Resources r4 = r12.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r3.density = r4
            int[] r7 = p191j.a.f59965x
            q.X r4 = p330q.X.f(r13, r14, r7, r15)
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            android.content.res.TypedArray r9 = r4.f68786b
            r11 = 0
            r5 = r12
            r6 = r13
            r8 = r14
            r10 = r15
            x2.E.i.b(r5, r6, r7, r8, r9, r10, r11)
            r12 = 2
            android.graphics.drawable.Drawable r13 = r4.b(r12)
            r5.f29696a = r13
            if (r13 == 0) goto L5d
            r13.setCallback(r5)
        L5d:
            r13 = 11
            android.graphics.drawable.Drawable r13 = r4.b(r13)
            r5.f29706f = r13
            if (r13 == 0) goto L6a
            r13.setCallback(r5)
        L6a:
            android.content.res.TypedArray r13 = r4.f68786b
            java.lang.CharSequence r14 = r13.getText(r1)
            r5.setTextOnInternal(r14)
            java.lang.CharSequence r14 = r13.getText(r2)
            r5.setTextOffInternal(r14)
            r14 = 3
            boolean r15 = r13.getBoolean(r14, r2)
            r5.f29693U = r15
            r15 = 8
            int r15 = r13.getDimensionPixelSize(r15, r1)
            r5.l = r15
            r15 = 5
            int r15 = r13.getDimensionPixelSize(r15, r1)
            r5.f29728x = r15
            r15 = 6
            int r15 = r13.getDimensionPixelSize(r15, r1)
            r5.f29729y = r15
            r15 = 4
            boolean r15 = r13.getBoolean(r15, r1)
            r5.f29688H = r15
            r15 = 9
            android.content.res.ColorStateList r15 = r4.a(r15)
            if (r15 == 0) goto Laa
            r5.f29698b = r15
            r5.f29702d = r2
        Laa:
            r15 = 10
            r7 = -1
            int r15 = r13.getInt(r15, r7)
            android.graphics.PorterDuff$Mode r15 = p330q.F.c(r15, r0)
            android.graphics.PorterDuff$Mode r9 = r5.f29700c
            if (r9 == r15) goto Lbd
            r5.f29700c = r15
            r5.f29704e = r2
        Lbd:
            boolean r15 = r5.f29702d
            if (r15 != 0) goto Lc5
            boolean r15 = r5.f29704e
            if (r15 == 0) goto Lc8
        Lc5:
            r5.a()
        Lc8:
            r15 = 12
            android.content.res.ColorStateList r15 = r4.a(r15)
            if (r15 == 0) goto Ld4
            r5.f29708g = r15
            r5.f29713j = r2
        Ld4:
            r15 = 13
            int r15 = r13.getInt(r15, r7)
            android.graphics.PorterDuff$Mode r15 = p330q.F.c(r15, r0)
            android.graphics.PorterDuff$Mode r9 = r5.f29710h
            if (r9 == r15) goto Le6
            r5.f29710h = r15
            r5.f29715k = r2
        Le6:
            boolean r15 = r5.f29713j
            if (r15 != 0) goto Lee
            boolean r15 = r5.f29715k
            if (r15 == 0) goto Lf1
        Lee:
            r5.b()
        Lf1:
            r15 = 7
            int r13 = r13.getResourceId(r15, r1)
            if (r13 == 0) goto L1b2
            int[] r15 = p191j.a.f59966y
            android.content.res.TypedArray r13 = r6.obtainStyledAttributes(r13, r15)
            boolean r15 = r13.hasValue(r14)
            if (r15 == 0) goto L111
            int r15 = r13.getResourceId(r14, r1)
            if (r15 == 0) goto L111
            android.content.res.ColorStateList r15 = p235l2.a.b(r6, r15)
            if (r15 == 0) goto L111
            goto L115
        L111:
            android.content.res.ColorStateList r15 = r13.getColorStateList(r14)
        L115:
            if (r15 == 0) goto L11a
            r5.f29720o0 = r15
            goto L120
        L11a:
            android.content.res.ColorStateList r15 = r5.getTextColors()
            r5.f29720o0 = r15
        L120:
            int r15 = r13.getDimensionPixelSize(r1, r1)
            if (r15 == 0) goto L135
            float r15 = (float) r15
            float r9 = r3.getTextSize()
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 == 0) goto L135
            r3.setTextSize(r15)
            r5.requestLayout()
        L135:
            int r15 = r13.getInt(r2, r7)
            int r7 = r13.getInt(r12, r7)
            if (r15 == r2) goto L14b
            if (r15 == r12) goto L148
            if (r15 == r14) goto L145
            r14 = r0
            goto L14d
        L145:
            android.graphics.Typeface r14 = android.graphics.Typeface.MONOSPACE
            goto L14d
        L148:
            android.graphics.Typeface r14 = android.graphics.Typeface.SERIF
            goto L14d
        L14b:
            android.graphics.Typeface r14 = android.graphics.Typeface.SANS_SERIF
        L14d:
            r15 = 0
            if (r7 <= 0) goto L17a
            if (r14 != 0) goto L157
            android.graphics.Typeface r14 = android.graphics.Typeface.defaultFromStyle(r7)
            goto L15b
        L157:
            android.graphics.Typeface r14 = android.graphics.Typeface.create(r14, r7)
        L15b:
            r5.setSwitchTypeface(r14)
            if (r14 == 0) goto L165
            int r14 = r14.getStyle()
            goto L166
        L165:
            r14 = r1
        L166:
            int r14 = ~r14
            r14 = r14 & r7
            r7 = r14 & 1
            if (r7 == 0) goto L16d
            goto L16e
        L16d:
            r2 = r1
        L16e:
            r3.setFakeBoldText(r2)
            r12 = r12 & r14
            if (r12 == 0) goto L176
            r15 = -1098907648(0xffffffffbe800000, float:-0.25)
        L176:
            r3.setTextSkewX(r15)
            goto L183
        L17a:
            r3.setFakeBoldText(r1)
            r3.setTextSkewX(r15)
            r5.setSwitchTypeface(r14)
        L183:
            r12 = 14
            boolean r12 = r13.getBoolean(r12, r1)
            if (r12 == 0) goto L1a3
            n.a r12 = new n.a
            android.content.Context r14 = r5.getContext()
            r12.<init>()
            android.content.res.Resources r14 = r14.getResources()
            android.content.res.Configuration r14 = r14.getConfiguration()
            java.util.Locale r14 = r14.locale
            r12.f65646a = r14
            r5.f29723r0 = r12
            goto L1a5
        L1a3:
            r5.f29723r0 = r0
        L1a5:
            java.lang.CharSequence r12 = r5.f29689L
            r5.setTextOnInternal(r12)
            java.lang.CharSequence r12 = r5.f29691Q
            r5.setTextOffInternal(r12)
            r13.recycle()
        L1b2:
            q.y r12 = new q.y
            r12.<init>(r5)
            r12.f(r8, r10)
            r4.g()
            android.view.ViewConfiguration r12 = android.view.ViewConfiguration.get(r6)
            int r13 = r12.getScaledTouchSlop()
            r5.f29695W = r13
            int r12 = r12.getScaledMinimumFlingVelocity()
            r5.f29703d0 = r12
            q.l r12 = r5.getEmojiTextViewHelper()
            r12.b(r8, r10)
            r5.refreshDrawableState()
            boolean r12 = r5.isChecked()
            r5.setChecked(r12)
            return
    }

    private p330q.C5733l getEmojiTextViewHelper() {
            r1 = this;
            q.l r0 = r1.f29725t0
            if (r0 != 0) goto Lb
            q.l r0 = new q.l
            r0.<init>(r1)
            r1.f29725t0 = r0
        Lb:
            q.l r1 = r1.f29725t0
            return r1
    }

    private boolean getTargetCheckedState() {
            r1 = this;
            float r1 = r1.f29705e0
            r0 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    private int getThumbOffset() {
            r2 = this;
            int r0 = r2.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto Ld
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r2.f29705e0
            float r0 = r0 - r1
            goto Lf
        Ld:
            float r0 = r2.f29705e0
        Lf:
            int r2 = r2.getThumbScrollRange()
            float r2 = (float) r2
            float r0 = r0 * r2
            r2 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r2
            int r2 = (int) r0
            return r2
    }

    private int getThumbScrollRange() {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f29706f
            if (r0 == 0) goto L26
            android.graphics.Rect r1 = r3.f29727v0
            r0.getPadding(r1)
            android.graphics.drawable.Drawable r0 = r3.f29696a
            if (r0 == 0) goto L12
            android.graphics.Rect r0 = p330q.F.b(r0)
            goto L14
        L12:
            android.graphics.Rect r0 = p330q.F.f68673c
        L14:
            int r2 = r3.f29707f0
            int r3 = r3.f29711h0
            int r2 = r2 - r3
            int r3 = r1.left
            int r2 = r2 - r3
            int r3 = r1.right
            int r2 = r2 - r3
            int r3 = r0.left
            int r2 = r2 - r3
            int r3 = r0.right
            int r2 = r2 - r3
            return r2
        L26:
            r3 = 0
            return r3
    }

    private void setTextOffInternal(java.lang.CharSequence r3) {
            r2 = this;
            r2.f29691Q = r3
            q.l r0 = r2.getEmojiTextViewHelper()
            n.a r1 = r2.f29723r0
            T2.f r0 = r0.f68854b
            T2.f$b r0 = r0.f20803a
            android.text.method.TransformationMethod r0 = r0.e(r1)
            if (r0 == 0) goto L16
            java.lang.CharSequence r3 = r0.getTransformation(r3, r2)
        L16:
            r2.f29692T = r3
            r3 = 0
            r2.f29722q0 = r3
            boolean r3 = r2.f29693U
            if (r3 == 0) goto L22
            r2.d()
        L22:
            return
    }

    private void setTextOnInternal(java.lang.CharSequence r3) {
            r2 = this;
            r2.f29689L = r3
            q.l r0 = r2.getEmojiTextViewHelper()
            n.a r1 = r2.f29723r0
            T2.f r0 = r0.f68854b
            T2.f$b r0 = r0.f20803a
            android.text.method.TransformationMethod r0 = r0.e(r1)
            if (r0 == 0) goto L16
            java.lang.CharSequence r3 = r0.getTransformation(r3, r2)
        L16:
            r2.f29690M = r3
            r3 = 0
            r2.f29721p0 = r3
            boolean r3 = r2.f29693U
            if (r3 == 0) goto L22
            r2.d()
        L22:
            return
    }

    public final void a() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f29696a
            if (r0 == 0) goto L37
            boolean r1 = r2.f29702d
            if (r1 != 0) goto Lc
            boolean r1 = r2.f29704e
            if (r1 == 0) goto L37
        Lc:
            android.graphics.drawable.Drawable r0 = r0.mutate()
            r2.f29696a = r0
            boolean r1 = r2.f29702d
            if (r1 == 0) goto L1b
            android.content.res.ColorStateList r1 = r2.f29698b
            r0.setTintList(r1)
        L1b:
            boolean r0 = r2.f29704e
            if (r0 == 0) goto L26
            android.graphics.drawable.Drawable r0 = r2.f29696a
            android.graphics.PorterDuff$Mode r1 = r2.f29700c
            r0.setTintMode(r1)
        L26:
            android.graphics.drawable.Drawable r0 = r2.f29696a
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L37
            android.graphics.drawable.Drawable r0 = r2.f29696a
            int[] r2 = r2.getDrawableState()
            r0.setState(r2)
        L37:
            return
    }

    public final void b() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f29706f
            if (r0 == 0) goto L37
            boolean r1 = r2.f29713j
            if (r1 != 0) goto Lc
            boolean r1 = r2.f29715k
            if (r1 == 0) goto L37
        Lc:
            android.graphics.drawable.Drawable r0 = r0.mutate()
            r2.f29706f = r0
            boolean r1 = r2.f29713j
            if (r1 == 0) goto L1b
            android.content.res.ColorStateList r1 = r2.f29708g
            r0.setTintList(r1)
        L1b:
            boolean r0 = r2.f29715k
            if (r0 == 0) goto L26
            android.graphics.drawable.Drawable r0 = r2.f29706f
            android.graphics.PorterDuff$Mode r1 = r2.f29710h
            r0.setTintMode(r1)
        L26:
            android.graphics.drawable.Drawable r0 = r2.f29706f
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L37
            android.graphics.drawable.Drawable r0 = r2.f29706f
            int[] r2 = r2.getDrawableState()
            r0.setState(r2)
        L37:
            return
    }

    public final void c() {
            r1 = this;
            java.lang.CharSequence r0 = r1.f29689L
            r1.setTextOnInternal(r0)
            java.lang.CharSequence r0 = r1.f29691Q
            r1.setTextOffInternal(r0)
            r1.requestLayout()
            return
    }

    public final void d() {
            r3 = this;
            androidx.appcompat.widget.SwitchCompat$b r0 = r3.f29726u0
            if (r0 != 0) goto L2e
            q.l r0 = r3.f29725t0
            T2.f r0 = r0.f68854b
            T2.f$b r0 = r0.f20803a
            boolean r0 = r0.b()
            if (r0 != 0) goto L11
            goto L2e
        L11:
            boolean r0 = androidx.emoji2.text.c.d()
            if (r0 == 0) goto L2e
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            int r1 = r0.c()
            r2 = 3
            if (r1 == r2) goto L24
            if (r1 != 0) goto L2e
        L24:
            androidx.appcompat.widget.SwitchCompat$b r1 = new androidx.appcompat.widget.SwitchCompat$b
            r1.<init>(r3)
            r3.f29726u0 = r1
            r0.h(r1)
        L2e:
            return
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r11) {
            r10 = this;
            int r0 = r10.f29712i0
            int r1 = r10.f29714j0
            int r2 = r10.f29716k0
            int r3 = r10.f29717l0
            int r4 = r10.getThumbOffset()
            int r4 = r4 + r0
            android.graphics.drawable.Drawable r5 = r10.f29696a
            if (r5 == 0) goto L16
            android.graphics.Rect r5 = p330q.F.b(r5)
            goto L18
        L16:
            android.graphics.Rect r5 = p330q.F.f68673c
        L18:
            android.graphics.drawable.Drawable r6 = r10.f29706f
            android.graphics.Rect r7 = r10.f29727v0
            if (r6 == 0) goto L51
            r6.getPadding(r7)
            int r6 = r7.left
            int r4 = r4 + r6
            if (r5 == 0) goto L4a
            int r8 = r5.left
            if (r8 <= r6) goto L2c
            int r8 = r8 - r6
            int r0 = r0 + r8
        L2c:
            int r6 = r5.top
            int r8 = r7.top
            if (r6 <= r8) goto L35
            int r6 = r6 - r8
            int r6 = r6 + r1
            goto L36
        L35:
            r6 = r1
        L36:
            int r8 = r5.right
            int r9 = r7.right
            if (r8 <= r9) goto L3e
            int r8 = r8 - r9
            int r2 = r2 - r8
        L3e:
            int r5 = r5.bottom
            int r8 = r7.bottom
            if (r5 <= r8) goto L48
            int r5 = r5 - r8
            int r5 = r3 - r5
            goto L4c
        L48:
            r5 = r3
            goto L4c
        L4a:
            r6 = r1
            goto L48
        L4c:
            android.graphics.drawable.Drawable r8 = r10.f29706f
            r8.setBounds(r0, r6, r2, r5)
        L51:
            android.graphics.drawable.Drawable r0 = r10.f29696a
            if (r0 == 0) goto L70
            r0.getPadding(r7)
            int r0 = r7.left
            int r0 = r4 - r0
            int r2 = r10.f29711h0
            int r4 = r4 + r2
            int r2 = r7.right
            int r4 = r4 + r2
            android.graphics.drawable.Drawable r2 = r10.f29696a
            r2.setBounds(r0, r1, r4, r3)
            android.graphics.drawable.Drawable r2 = r10.getBackground()
            if (r2 == 0) goto L70
            r2.setHotspotBounds(r0, r1, r4, r3)
        L70:
            super.draw(r11)
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float r2, float r3) {
            r1 = this;
            super.drawableHotspotChanged(r2, r3)
            android.graphics.drawable.Drawable r0 = r1.f29696a
            if (r0 == 0) goto La
            r0.setHotspot(r2, r3)
        La:
            android.graphics.drawable.Drawable r1 = r1.f29706f
            if (r1 == 0) goto L11
            r1.setHotspot(r2, r3)
        L11:
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r4 = this;
            super.drawableStateChanged()
            int[] r0 = r4.getDrawableState()
            android.graphics.drawable.Drawable r1 = r4.f29696a
            if (r1 == 0) goto L16
            boolean r2 = r1.isStateful()
            if (r2 == 0) goto L16
            boolean r1 = r1.setState(r0)
            goto L17
        L16:
            r1 = 0
        L17:
            android.graphics.drawable.Drawable r2 = r4.f29706f
            if (r2 == 0) goto L26
            boolean r3 = r2.isStateful()
            if (r3 == 0) goto L26
            boolean r0 = r2.setState(r0)
            r1 = r1 | r0
        L26:
            if (r1 == 0) goto L2b
            r4.invalidate()
        L2b:
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
            r2 = this;
            int r0 = r2.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto L1c
            int r0 = super.getCompoundPaddingLeft()
            int r1 = r2.f29707f0
            int r0 = r0 + r1
            java.lang.CharSequence r1 = r2.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L1b
            int r2 = r2.f29729y
            int r0 = r0 + r2
        L1b:
            return r0
        L1c:
            int r2 = super.getCompoundPaddingLeft()
            return r2
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
            r2 = this;
            int r0 = r2.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto Lc
            int r2 = super.getCompoundPaddingRight()
            return r2
        Lc:
            int r0 = super.getCompoundPaddingRight()
            int r1 = r2.f29707f0
            int r0 = r0 + r1
            java.lang.CharSequence r1 = r2.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L20
            int r2 = r2.f29729y
            int r0 = r0 + r2
        L20:
            return r0
    }

    @Override // android.widget.TextView
    public android.view.ActionMode.Callback getCustomSelectionActionModeCallback() {
            r0 = this;
            android.view.ActionMode$Callback r0 = super.getCustomSelectionActionModeCallback()
            android.view.ActionMode$Callback r0 = B2.f.c(r0)
            return r0
    }

    public boolean getShowText() {
            r0 = this;
            boolean r0 = r0.f29693U
            return r0
    }

    public boolean getSplitTrack() {
            r0 = this;
            boolean r0 = r0.f29688H
            return r0
    }

    public int getSwitchMinWidth() {
            r0 = this;
            int r0 = r0.f29728x
            return r0
    }

    public int getSwitchPadding() {
            r0 = this;
            int r0 = r0.f29729y
            return r0
    }

    public java.lang.CharSequence getTextOff() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29691Q
            return r0
    }

    public java.lang.CharSequence getTextOn() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29689L
            return r0
    }

    public android.graphics.drawable.Drawable getThumbDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f29696a
            return r0
    }

    public final float getThumbPosition() {
            r0 = this;
            float r0 = r0.f29705e0
            return r0
    }

    public int getThumbTextPadding() {
            r0 = this;
            int r0 = r0.l
            return r0
    }

    public android.content.res.ColorStateList getThumbTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f29698b
            return r0
    }

    public android.graphics.PorterDuff.Mode getThumbTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f29700c
            return r0
    }

    public android.graphics.drawable.Drawable getTrackDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f29706f
            return r0
    }

    public android.content.res.ColorStateList getTrackTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f29708g
            return r0
    }

    public android.graphics.PorterDuff.Mode getTrackTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f29710h
            return r0
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
            r1 = this;
            super.jumpDrawablesToCurrentState()
            android.graphics.drawable.Drawable r0 = r1.f29696a
            if (r0 == 0) goto La
            r0.jumpToCurrentState()
        La:
            android.graphics.drawable.Drawable r0 = r1.f29706f
            if (r0 == 0) goto L11
            r0.jumpToCurrentState()
        L11:
            android.animation.ObjectAnimator r0 = r1.f29724s0
            if (r0 == 0) goto L23
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L23
            android.animation.ObjectAnimator r0 = r1.f29724s0
            r0.end()
            r0 = 0
            r1.f29724s0 = r0
        L23:
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r1 = super.onCreateDrawableState(r1)
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L11
            int[] r0 = androidx.appcompat.widget.SwitchCompat.f29687x0
            android.view.View.mergeDrawableStates(r1, r0)
        L11:
            return r1
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(android.graphics.Canvas r10) {
            r9 = this;
            super.onDraw(r10)
            android.graphics.drawable.Drawable r0 = r9.f29706f
            android.graphics.Rect r1 = r9.f29727v0
            if (r0 == 0) goto Ld
            r0.getPadding(r1)
            goto L10
        Ld:
            r1.setEmpty()
        L10:
            int r2 = r9.f29714j0
            int r3 = r9.f29717l0
            int r4 = r1.top
            int r2 = r2 + r4
            int r4 = r1.bottom
            int r3 = r3 - r4
            android.graphics.drawable.Drawable r4 = r9.f29696a
            if (r0 == 0) goto L4c
            boolean r5 = r9.f29688H
            if (r5 == 0) goto L49
            if (r4 == 0) goto L49
            android.graphics.Rect r5 = p330q.F.b(r4)
            r4.copyBounds(r1)
            int r6 = r1.left
            int r7 = r5.left
            int r6 = r6 + r7
            r1.left = r6
            int r6 = r1.right
            int r5 = r5.right
            int r6 = r6 - r5
            r1.right = r6
            int r5 = r10.save()
            android.graphics.Region$Op r6 = android.graphics.Region.Op.DIFFERENCE
            r10.clipRect(r1, r6)
            r0.draw(r10)
            r10.restoreToCount(r5)
            goto L4c
        L49:
            r0.draw(r10)
        L4c:
            int r0 = r10.save()
            if (r4 == 0) goto L55
            r4.draw(r10)
        L55:
            boolean r1 = r9.getTargetCheckedState()
            if (r1 == 0) goto L5e
            android.text.StaticLayout r1 = r9.f29721p0
            goto L60
        L5e:
            android.text.StaticLayout r1 = r9.f29722q0
        L60:
            if (r1 == 0) goto La1
            int[] r5 = r9.getDrawableState()
            android.content.res.ColorStateList r6 = r9.f29720o0
            android.text.TextPaint r7 = r9.f29719n0
            if (r6 == 0) goto L74
            r8 = 0
            int r6 = r6.getColorForState(r5, r8)
            r7.setColor(r6)
        L74:
            r7.drawableState = r5
            if (r4 == 0) goto L82
            android.graphics.Rect r9 = r4.getBounds()
            int r4 = r9.left
            int r9 = r9.right
            int r4 = r4 + r9
            goto L86
        L82:
            int r4 = r9.getWidth()
        L86:
            int r4 = r4 / 2
            int r9 = r1.getWidth()
            int r9 = r9 / 2
            int r4 = r4 - r9
            int r2 = r2 + r3
            int r2 = r2 / 2
            int r9 = r1.getHeight()
            int r9 = r9 / 2
            int r2 = r2 - r9
            float r9 = (float) r4
            float r2 = (float) r2
            r10.translate(r9, r2)
            r1.draw(r10)
        La1:
            r10.restoreToCount(r0)
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r1) {
            r0 = this;
            super.onInitializeAccessibilityEvent(r1)
            java.lang.String r0 = "android.widget.Switch"
            r1.setClassName(r0)
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r1) {
            r0 = this;
            super.onInitializeAccessibilityNodeInfo(r1)
            java.lang.String r0 = "android.widget.Switch"
            r1.setClassName(r0)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            super.onLayout(r2, r3, r4, r5, r6)
            android.graphics.drawable.Drawable r2 = r1.f29696a
            r3 = 0
            if (r2 == 0) goto L2e
            android.graphics.drawable.Drawable r2 = r1.f29706f
            android.graphics.Rect r4 = r1.f29727v0
            if (r2 == 0) goto L12
            r2.getPadding(r4)
            goto L15
        L12:
            r4.setEmpty()
        L15:
            android.graphics.drawable.Drawable r2 = r1.f29696a
            android.graphics.Rect r2 = p330q.F.b(r2)
            int r5 = r2.left
            int r6 = r4.left
            int r5 = r5 - r6
            int r5 = java.lang.Math.max(r3, r5)
            int r2 = r2.right
            int r4 = r4.right
            int r2 = r2 - r4
            int r3 = java.lang.Math.max(r3, r2)
            goto L2f
        L2e:
            r5 = r3
        L2f:
            int r2 = r1.getLayoutDirection()
            r4 = 1
            if (r2 != r4) goto L41
            int r2 = r1.getPaddingLeft()
            int r2 = r2 + r5
            int r4 = r1.f29707f0
            int r4 = r4 + r2
            int r4 = r4 - r5
            int r4 = r4 - r3
            goto L52
        L41:
            int r2 = r1.getWidth()
            int r4 = r1.getPaddingRight()
            int r2 = r2 - r4
            int r4 = r2 - r3
            int r2 = r1.f29707f0
            int r2 = r4 - r2
            int r2 = r2 + r5
            int r2 = r2 + r3
        L52:
            int r3 = r1.getGravity()
            r3 = r3 & 112(0x70, float:1.57E-43)
            r5 = 16
            if (r3 == r5) goto L77
            r5 = 80
            if (r3 == r5) goto L68
            int r3 = r1.getPaddingTop()
            int r5 = r1.f29709g0
            int r5 = r5 + r3
            goto L90
        L68:
            int r3 = r1.getHeight()
            int r5 = r1.getPaddingBottom()
            int r5 = r3 - r5
            int r3 = r1.f29709g0
            int r3 = r5 - r3
            goto L90
        L77:
            int r3 = r1.getPaddingTop()
            int r5 = r1.getHeight()
            int r5 = r5 + r3
            int r3 = r1.getPaddingBottom()
            int r5 = r5 - r3
            int r5 = r5 / 2
            int r3 = r1.f29709g0
            int r6 = r3 / 2
            int r5 = r5 - r6
            int r3 = r3 + r5
            r0 = r5
            r5 = r3
            r3 = r0
        L90:
            r1.f29712i0 = r2
            r1.f29714j0 = r3
            r1.f29717l0 = r5
            r1.f29716k0 = r4
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int r11, int r12) {
            r10 = this;
            boolean r0 = r10.f29693U
            r1 = 0
            if (r0 == 0) goto L4b
            android.text.StaticLayout r0 = r10.f29721p0
            android.text.TextPaint r4 = r10.f29719n0
            if (r0 != 0) goto L29
            java.lang.CharSequence r3 = r10.f29690M
            android.text.StaticLayout r2 = new android.text.StaticLayout
            if (r3 == 0) goto L1d
            float r0 = android.text.Layout.getDesiredWidth(r3, r4)
            double r5 = (double) r0
            double r5 = java.lang.Math.ceil(r5)
            int r0 = (int) r5
            r5 = r0
            goto L1e
        L1d:
            r5 = r1
        L1e:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_NORMAL
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r9 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.f29721p0 = r2
        L29:
            android.text.StaticLayout r0 = r10.f29722q0
            if (r0 != 0) goto L4b
            java.lang.CharSequence r3 = r10.f29692T
            android.text.StaticLayout r2 = new android.text.StaticLayout
            if (r3 == 0) goto L3f
            float r0 = android.text.Layout.getDesiredWidth(r3, r4)
            double r5 = (double) r0
            double r5 = java.lang.Math.ceil(r5)
            int r0 = (int) r5
            r5 = r0
            goto L40
        L3f:
            r5 = r1
        L40:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_NORMAL
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r9 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.f29722q0 = r2
        L4b:
            android.graphics.drawable.Drawable r0 = r10.f29696a
            android.graphics.Rect r2 = r10.f29727v0
            if (r0 == 0) goto L67
            r0.getPadding(r2)
            android.graphics.drawable.Drawable r0 = r10.f29696a
            int r0 = r0.getIntrinsicWidth()
            int r3 = r2.left
            int r0 = r0 - r3
            int r3 = r2.right
            int r0 = r0 - r3
            android.graphics.drawable.Drawable r3 = r10.f29696a
            int r3 = r3.getIntrinsicHeight()
            goto L69
        L67:
            r0 = r1
            r3 = r0
        L69:
            boolean r4 = r10.f29693U
            if (r4 == 0) goto L83
            android.text.StaticLayout r4 = r10.f29721p0
            int r4 = r4.getWidth()
            android.text.StaticLayout r5 = r10.f29722q0
            int r5 = r5.getWidth()
            int r4 = java.lang.Math.max(r4, r5)
            int r5 = r10.l
            int r5 = r5 * 2
            int r5 = r5 + r4
            goto L84
        L83:
            r5 = r1
        L84:
            int r0 = java.lang.Math.max(r5, r0)
            r10.f29711h0 = r0
            android.graphics.drawable.Drawable r0 = r10.f29706f
            if (r0 == 0) goto L98
            r0.getPadding(r2)
            android.graphics.drawable.Drawable r0 = r10.f29706f
            int r1 = r0.getIntrinsicHeight()
            goto L9b
        L98:
            r2.setEmpty()
        L9b:
            int r0 = r2.left
            int r2 = r2.right
            android.graphics.drawable.Drawable r4 = r10.f29696a
            if (r4 == 0) goto Lb3
            android.graphics.Rect r4 = p330q.F.b(r4)
            int r5 = r4.left
            int r0 = java.lang.Math.max(r0, r5)
            int r4 = r4.right
            int r2 = java.lang.Math.max(r2, r4)
        Lb3:
            boolean r4 = r10.f29718m0
            if (r4 == 0) goto Lc4
            int r4 = r10.f29728x
            int r5 = r10.f29711h0
            int r5 = r5 * 2
            int r5 = r5 + r0
            int r5 = r5 + r2
            int r0 = java.lang.Math.max(r4, r5)
            goto Lc6
        Lc4:
            int r0 = r10.f29728x
        Lc6:
            int r1 = java.lang.Math.max(r1, r3)
            r10.f29707f0 = r0
            r10.f29709g0 = r1
            super.onMeasure(r11, r12)
            int r11 = r10.getMeasuredHeight()
            if (r11 >= r1) goto Lde
            int r11 = r10.getMeasuredWidthAndState()
            r10.setMeasuredDimension(r11, r1)
        Lde:
            return
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            super.onPopulateAccessibilityEvent(r2)
            boolean r0 = r1.isChecked()
            if (r0 == 0) goto Lc
            java.lang.CharSequence r1 = r1.f29689L
            goto Le
        Lc:
            java.lang.CharSequence r1 = r1.f29691Q
        Le:
            if (r1 == 0) goto L17
            java.util.List r2 = r2.getText()
            r2.add(r1)
        L17:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
            r9 = this;
            android.view.VelocityTracker r0 = r9.f29701c0
            r0.addMovement(r10)
            int r1 = r10.getActionMasked()
            int r2 = r9.f29695W
            r3 = 1
            if (r1 == 0) goto Lf4
            r4 = 3
            r5 = 0
            r6 = 2
            if (r1 == r3) goto L8c
            if (r1 == r6) goto L19
            if (r1 == r4) goto L8c
            goto L140
        L19:
            int r0 = r9.f29694V
            if (r0 == r3) goto L5d
            if (r0 == r6) goto L21
            goto L140
        L21:
            float r10 = r10.getX()
            int r0 = r9.getThumbScrollRange()
            float r1 = r9.f29697a0
            float r1 = r10 - r1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L34
            float r0 = (float) r0
            float r1 = r1 / r0
            goto L3d
        L34:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L3a
            r1 = r2
            goto L3d
        L3a:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = r0
        L3d:
            int r0 = r9.getLayoutDirection()
            if (r0 != r3) goto L44
            float r1 = -r1
        L44:
            float r0 = r9.f29705e0
            float r1 = r1 + r0
            int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r4 >= 0) goto L4c
            goto L53
        L4c:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 <= 0) goto L52
            r5 = r2
            goto L53
        L52:
            r5 = r1
        L53:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L5c
            r9.f29697a0 = r10
            r9.setThumbPosition(r5)
        L5c:
            return r3
        L5d:
            float r0 = r10.getX()
            float r1 = r10.getY()
            float r4 = r9.f29697a0
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            float r2 = (float) r2
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L7e
            float r4 = r9.f29699b0
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto L140
        L7e:
            r9.f29694V = r6
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r3)
            r9.f29697a0 = r0
            r9.f29699b0 = r1
            return r3
        L8c:
            int r1 = r9.f29694V
            r2 = 0
            if (r1 != r6) goto Lee
            r9.f29694V = r2
            int r1 = r10.getAction()
            if (r1 != r3) goto La1
            boolean r1 = r9.isEnabled()
            if (r1 == 0) goto La1
            r1 = r3
            goto La2
        La1:
            r1 = r2
        La2:
            boolean r6 = r9.isChecked()
            if (r1 == 0) goto Ld4
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r1)
            float r0 = r0.getXVelocity()
            float r1 = java.lang.Math.abs(r0)
            int r7 = r9.f29703d0
            float r7 = (float) r7
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto Lcf
            int r1 = r9.getLayoutDirection()
            if (r1 != r3) goto Lca
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto Lc8
        Lc6:
            r0 = r3
            goto Ld5
        Lc8:
            r0 = r2
            goto Ld5
        Lca:
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lc8
            goto Lc6
        Lcf:
            boolean r0 = r9.getTargetCheckedState()
            goto Ld5
        Ld4:
            r0 = r6
        Ld5:
            if (r0 == r6) goto Lda
            r9.playSoundEffect(r2)
        Lda:
            r9.setChecked(r0)
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r10)
            r0.setAction(r4)
            super.onTouchEvent(r0)
            r0.recycle()
            super.onTouchEvent(r10)
            return r3
        Lee:
            r9.f29694V = r2
            r0.clear()
            goto L140
        Lf4:
            float r0 = r10.getX()
            float r1 = r10.getY()
            boolean r4 = r9.isEnabled()
            if (r4 == 0) goto L140
            android.graphics.drawable.Drawable r4 = r9.f29696a
            if (r4 != 0) goto L107
            goto L140
        L107:
            int r4 = r9.getThumbOffset()
            android.graphics.drawable.Drawable r5 = r9.f29696a
            android.graphics.Rect r6 = r9.f29727v0
            r5.getPadding(r6)
            int r5 = r9.f29714j0
            int r5 = r5 - r2
            int r7 = r9.f29712i0
            int r7 = r7 + r4
            int r7 = r7 - r2
            int r4 = r9.f29711h0
            int r4 = r4 + r7
            int r8 = r6.left
            int r4 = r4 + r8
            int r6 = r6.right
            int r4 = r4 + r6
            int r4 = r4 + r2
            int r6 = r9.f29717l0
            int r6 = r6 + r2
            float r2 = (float) r7
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L140
            float r2 = (float) r4
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L140
            float r2 = (float) r5
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L140
            float r2 = (float) r6
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L140
            r9.f29694V = r3
            r9.f29697a0 = r0
            r9.f29699b0 = r1
        L140:
            boolean r9 = super.onTouchEvent(r10)
            return r9
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r1) {
            r0 = this;
            super.setAllCaps(r1)
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.c(r1)
            return
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean r8) {
            r7 = this;
            r0 = 1
            super.setChecked(r8)
            boolean r8 = r7.isChecked()
            java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
            r2 = 2131364519(0x7f0a0aa7, float:1.8348877E38)
            r3 = 30
            r4 = 64
            if (r8 == 0) goto L2d
            java.lang.CharSequence r5 = r7.f29689L
            if (r5 != 0) goto L22
            android.content.res.Resources r5 = r7.getResources()
            r6 = 2132017400(0x7f1400f8, float:1.9673077E38)
            java.lang.String r5 = r5.getString(r6)
        L22:
            java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
            x2.C r6 = new x2.C
            r6.<init>(r2, r1, r4, r3)
            r6.c(r7, r5)
            goto L46
        L2d:
            java.lang.CharSequence r5 = r7.f29691Q
            if (r5 != 0) goto L3c
            android.content.res.Resources r5 = r7.getResources()
            r6 = 2132017399(0x7f1400f7, float:1.9673075E38)
            java.lang.String r5 = r5.getString(r6)
        L3c:
            java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
            x2.C r6 = new x2.C
            r6.<init>(r2, r1, r4, r3)
            r6.c(r7, r5)
        L46:
            android.os.IBinder r1 = r7.getWindowToken()
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L75
            boolean r1 = r7.isLaidOut()
            if (r1 == 0) goto L75
            if (r8 == 0) goto L58
            r2 = r3
        L58:
            androidx.appcompat.widget.SwitchCompat$a r8 = androidx.appcompat.widget.SwitchCompat.f29686w0
            float[] r1 = new float[r0]
            r3 = 0
            r1[r3] = r2
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r7, r8, r1)
            r7.f29724s0 = r8
            r1 = 250(0xfa, double:1.235E-321)
            r8.setDuration(r1)
            android.animation.ObjectAnimator r8 = r7.f29724s0
            r8.setAutoCancel(r0)
            android.animation.ObjectAnimator r7 = r7.f29724s0
            r7.start()
            return
        L75:
            android.animation.ObjectAnimator r0 = r7.f29724s0
            if (r0 == 0) goto L7c
            r0.cancel()
        L7c:
            if (r8 == 0) goto L7f
            r2 = r3
        L7f:
            r7.setThumbPosition(r2)
            return
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(android.view.ActionMode.Callback r1) {
            r0 = this;
            super.setCustomSelectionActionModeCallback(r1)
            return
    }

    public void setEmojiCompatEnabled(boolean r2) {
            r1 = this;
            q.l r0 = r1.getEmojiTextViewHelper()
            r0.d(r2)
            java.lang.CharSequence r2 = r1.f29689L
            r1.setTextOnInternal(r2)
            java.lang.CharSequence r2 = r1.f29691Q
            r1.setTextOffInternal(r2)
            r1.requestLayout()
            return
    }

    public final void setEnforceSwitchWidth(boolean r1) {
            r0 = this;
            r0.f29718m0 = r1
            r0.invalidate()
            return
    }

    @Override // android.widget.TextView
    public void setFilters(android.text.InputFilter[] r2) {
            r1 = this;
            q.l r0 = r1.getEmojiTextViewHelper()
            android.text.InputFilter[] r2 = r0.a(r2)
            super.setFilters(r2)
            return
    }

    public void setShowText(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29693U
            if (r0 == r2) goto Le
            r1.f29693U = r2
            r1.requestLayout()
            if (r2 == 0) goto Le
            r1.d()
        Le:
            return
    }

    public void setSplitTrack(boolean r1) {
            r0 = this;
            r0.f29688H = r1
            r0.invalidate()
            return
    }

    public void setSwitchMinWidth(int r1) {
            r0 = this;
            r0.f29728x = r1
            r0.requestLayout()
            return
    }

    public void setSwitchPadding(int r1) {
            r0 = this;
            r0.f29729y = r1
            r0.requestLayout()
            return
    }

    public void setSwitchTypeface(android.graphics.Typeface r3) {
            r2 = this;
            android.text.TextPaint r0 = r2.f29719n0
            android.graphics.Typeface r1 = r0.getTypeface()
            if (r1 == 0) goto L12
            android.graphics.Typeface r1 = r0.getTypeface()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L1a
        L12:
            android.graphics.Typeface r1 = r0.getTypeface()
            if (r1 != 0) goto L23
            if (r3 == 0) goto L23
        L1a:
            r0.setTypeface(r3)
            r2.requestLayout()
            r2.invalidate()
        L23:
            return
    }

    public void setTextOff(java.lang.CharSequence r6) {
            r5 = this;
            r5.setTextOffInternal(r6)
            r5.requestLayout()
            boolean r6 = r5.isChecked()
            if (r6 != 0) goto L2e
            java.lang.CharSequence r6 = r5.f29691Q
            if (r6 != 0) goto L1b
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132017399(0x7f1400f7, float:1.9673075E38)
            java.lang.String r6 = r6.getString(r0)
        L1b:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.C r0 = new x2.C
            r1 = 2131364519(0x7f0a0aa7, float:1.8348877E38)
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            r3 = 64
            r4 = 30
            r0.<init>(r1, r2, r3, r4)
            r0.c(r5, r6)
        L2e:
            return
    }

    public void setTextOn(java.lang.CharSequence r6) {
            r5 = this;
            r5.setTextOnInternal(r6)
            r5.requestLayout()
            boolean r6 = r5.isChecked()
            if (r6 == 0) goto L2e
            java.lang.CharSequence r6 = r5.f29689L
            if (r6 != 0) goto L1b
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132017400(0x7f1400f8, float:1.9673077E38)
            java.lang.String r6 = r6.getString(r0)
        L1b:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.C r0 = new x2.C
            r1 = 2131364519(0x7f0a0aa7, float:1.8348877E38)
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            r3 = 64
            r4 = 30
            r0.<init>(r1, r2, r3, r4)
            r0.c(r5, r6)
        L2e:
            return
    }

    public void setThumbDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f29696a
            if (r0 == 0) goto L8
            r1 = 0
            r0.setCallback(r1)
        L8:
            r2.f29696a = r3
            if (r3 == 0) goto Lf
            r3.setCallback(r2)
        Lf:
            r2.requestLayout()
            return
    }

    public void setThumbPosition(float r1) {
            r0 = this;
            r0.f29705e0 = r1
            r0.invalidate()
            return
    }

    public void setThumbResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setThumbDrawable(r2)
            return
    }

    public void setThumbTextPadding(int r1) {
            r0 = this;
            r0.l = r1
            r0.requestLayout()
            return
    }

    public void setThumbTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f29698b = r1
            r1 = 1
            r0.f29702d = r1
            r0.a()
            return
    }

    public void setThumbTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            r0.f29700c = r1
            r1 = 1
            r0.f29704e = r1
            r0.a()
            return
    }

    public void setTrackDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f29706f
            if (r0 == 0) goto L8
            r1 = 0
            r0.setCallback(r1)
        L8:
            r2.f29706f = r3
            if (r3 == 0) goto Lf
            r3.setCallback(r2)
        Lf:
            r2.requestLayout()
            return
    }

    public void setTrackResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setTrackDrawable(r2)
            return
    }

    public void setTrackTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f29708g = r1
            r1 = 1
            r0.f29713j = r1
            r0.b()
            return
    }

    public void setTrackTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            r0.f29710h = r1
            r1 = 1
            r0.f29715k = r1
            r0.b()
            return
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
            r1 = this;
            boolean r0 = r1.isChecked()
            r0 = r0 ^ 1
            r1.setChecked(r0)
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto L11
            android.graphics.drawable.Drawable r0 = r1.f29696a
            if (r2 == r0) goto L11
            android.graphics.drawable.Drawable r1 = r1.f29706f
            if (r2 != r1) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }
}
