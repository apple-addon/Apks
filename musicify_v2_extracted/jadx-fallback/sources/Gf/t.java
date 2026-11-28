package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public android.content.res.ColorStateList f5449A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public android.graphics.Typeface f5450B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.animation.TimeInterpolator f5454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.animation.TimeInterpolator f5455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.animation.TimeInterpolator f5456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.content.Context f5457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.material.textfield.TextInputLayout f5458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.widget.LinearLayout f5459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.widget.FrameLayout f5461k;
    public android.animation.AnimatorSet l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f5462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5463n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5464o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.lang.CharSequence f5465p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5466q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p330q.A f5467r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.lang.CharSequence f5468s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5469t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5470u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public android.content.res.ColorStateList f5471v;
    public java.lang.CharSequence w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5472x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p330q.A f5473y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5474z;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f5475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f5476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f5478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Gf.t f5479e;

        public a(Gf.t r1, int r2, android.widget.TextView r3, int r4, android.widget.TextView r5) {
                r0 = this;
                r0.f5479e = r1
                r0.f5475a = r2
                r0.f5476b = r3
                r0.f5477c = r4
                r0.f5478d = r5
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r4) {
                r3 = this;
                int r4 = r3.f5475a
                Gf.t r0 = r3.f5479e
                r0.f5463n = r4
                r4 = 0
                r0.l = r4
                android.widget.TextView r1 = r3.f5476b
                if (r1 == 0) goto L1d
                r2 = 4
                r1.setVisibility(r2)
                int r1 = r3.f5477c
                r2 = 1
                if (r1 != r2) goto L1d
                q.A r0 = r0.f5467r
                if (r0 == 0) goto L1d
                r0.setText(r4)
            L1d:
                android.widget.TextView r3 = r3.f5478d
                if (r3 == 0) goto L2a
                r4 = 0
                r3.setTranslationY(r4)
                r4 = 1065353216(0x3f800000, float:1.0)
                r3.setAlpha(r4)
            L2a:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                android.widget.TextView r0 = r0.f5478d
                if (r0 == 0) goto Lc
                r1 = 0
                r0.setVisibility(r1)
                r1 = 0
                r0.setAlpha(r1)
            Lc:
                return
        }
    }

    public t(com.google.android.material.textfield.TextInputLayout r4) {
            r3 = this;
            r3.<init>()
            android.content.Context r0 = r4.getContext()
            r3.f5457g = r0
            r3.f5458h = r4
            android.content.res.Resources r4 = r0.getResources()
            r1 = 2131165464(0x7f070118, float:1.7945146E38)
            int r4 = r4.getDimensionPixelSize(r1)
            float r4 = (float) r4
            r3.f5462m = r4
            r4 = 2130969614(0x7f04040e, float:1.7547915E38)
            r1 = 217(0xd9, float:3.04E-43)
            int r1 = p404tf.k.c(r0, r4, r1)
            r3.f5451a = r1
            r1 = 2130969610(0x7f04040a, float:1.7547907E38)
            r2 = 167(0xa7, float:2.34E-43)
            int r1 = p404tf.k.c(r0, r1, r2)
            r3.f5452b = r1
            int r4 = p404tf.k.c(r0, r4, r2)
            r3.f5453c = r4
            o3.c r4 = Xe.b.f26358d
            r1 = 2130969619(0x7f040413, float:1.7547925E38)
            android.animation.TimeInterpolator r4 = p404tf.k.d(r0, r1, r4)
            r3.f5454d = r4
            android.view.animation.LinearInterpolator r4 = Xe.b.f26355a
            android.animation.TimeInterpolator r1 = p404tf.k.d(r0, r1, r4)
            r3.f5455e = r1
            r1 = 2130969622(0x7f040416, float:1.7547931E38)
            android.animation.TimeInterpolator r4 = p404tf.k.d(r0, r1, r4)
            r3.f5456f = r4
            return
    }

    public final void a(p330q.A r7, int r8) {
            r6 = this;
            android.widget.LinearLayout r0 = r6.f5459i
            r1 = -2
            r2 = 0
            if (r0 != 0) goto L3c
            android.widget.FrameLayout r0 = r6.f5461k
            if (r0 != 0) goto L3c
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            android.content.Context r3 = r6.f5457g
            r0.<init>(r3)
            r6.f5459i = r0
            r0.setOrientation(r2)
            android.widget.LinearLayout r0 = r6.f5459i
            com.google.android.material.textfield.TextInputLayout r4 = r6.f5458h
            r5 = -1
            r4.addView(r0, r5, r1)
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            r0.<init>(r3)
            r6.f5461k = r0
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r1, r3)
            android.widget.LinearLayout r3 = r6.f5459i
            android.widget.FrameLayout r5 = r6.f5461k
            r3.addView(r5, r0)
            android.widget.EditText r0 = r4.getEditText()
            if (r0 == 0) goto L3c
            r6.b()
        L3c:
            r0 = 1
            if (r8 == 0) goto L4d
            if (r8 != r0) goto L42
            goto L4d
        L42:
            android.widget.LinearLayout$LayoutParams r8 = new android.widget.LinearLayout$LayoutParams
            r8.<init>(r1, r1)
            android.widget.LinearLayout r1 = r6.f5459i
            r1.addView(r7, r8)
            goto L57
        L4d:
            android.widget.FrameLayout r8 = r6.f5461k
            r8.setVisibility(r2)
            android.widget.FrameLayout r8 = r6.f5461k
            r8.addView(r7)
        L57:
            android.widget.LinearLayout r7 = r6.f5459i
            r7.setVisibility(r2)
            int r7 = r6.f5460j
            int r7 = r7 + r0
            r6.f5460j = r7
            return
    }

    public final void b() {
            r7 = this;
            android.widget.LinearLayout r0 = r7.f5459i
            if (r0 == 0) goto L55
            com.google.android.material.textfield.TextInputLayout r0 = r7.f5458h
            android.widget.EditText r1 = r0.getEditText()
            if (r1 == 0) goto L55
            android.widget.EditText r0 = r0.getEditText()
            android.content.Context r1 = r7.f5457g
            boolean r2 = p480xf.c.e(r1)
            android.widget.LinearLayout r7 = r7.f5459i
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r0.getPaddingStart()
            r4 = 2131166181(0x7f0703e5, float:1.79466E38)
            if (r2 == 0) goto L2b
            android.content.res.Resources r3 = r1.getResources()
            int r3 = r3.getDimensionPixelSize(r4)
        L2b:
            android.content.res.Resources r5 = r1.getResources()
            r6 = 2131166180(0x7f0703e4, float:1.7946598E38)
            int r5 = r5.getDimensionPixelSize(r6)
            if (r2 == 0) goto L43
            android.content.res.Resources r5 = r1.getResources()
            r6 = 2131166182(0x7f0703e6, float:1.7946602E38)
            int r5 = r5.getDimensionPixelSize(r6)
        L43:
            int r0 = r0.getPaddingEnd()
            if (r2 == 0) goto L51
            android.content.res.Resources r0 = r1.getResources()
            int r0 = r0.getDimensionPixelSize(r4)
        L51:
            r1 = 0
            r7.setPaddingRelative(r3, r5, r0, r1)
        L55:
            return
    }

    public final void c() {
            r0 = this;
            android.animation.AnimatorSet r0 = r0.l
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            return
    }

    public final void d(java.util.ArrayList r8, boolean r9, p330q.A r10, int r11, int r12, int r13) {
            r7 = this;
            r0 = 0
            r1 = 1
            if (r10 == 0) goto L68
            if (r9 != 0) goto L7
            goto L68
        L7:
            if (r11 == r13) goto Lb
            if (r11 != r12) goto L68
        Lb:
            if (r13 != r11) goto Lf
            r9 = r1
            goto L10
        Lf:
            r9 = r0
        L10:
            r2 = 0
            if (r9 == 0) goto L16
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L17
        L16:
            r3 = r2
        L17:
            android.util.Property r4 = android.view.View.ALPHA
            float[] r5 = new float[r1]
            r5[r0] = r3
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r10, r4, r5)
            int r4 = r7.f5453c
            if (r9 == 0) goto L29
            int r5 = r7.f5452b
            long r5 = (long) r5
            goto L2a
        L29:
            long r5 = (long) r4
        L2a:
            r3.setDuration(r5)
            if (r9 == 0) goto L32
            android.animation.TimeInterpolator r9 = r7.f5455e
            goto L34
        L32:
            android.animation.TimeInterpolator r9 = r7.f5456f
        L34:
            r3.setInterpolator(r9)
            if (r11 != r13) goto L3f
            if (r12 == 0) goto L3f
            long r5 = (long) r4
            r3.setStartDelay(r5)
        L3f:
            r8.add(r3)
            if (r13 != r11) goto L68
            if (r12 == 0) goto L68
            android.util.Property r9 = android.view.View.TRANSLATION_Y
            float r11 = r7.f5462m
            float r11 = -r11
            r12 = 2
            float[] r12 = new float[r12]
            r12[r0] = r11
            r12[r1] = r2
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r10, r9, r12)
            int r10 = r7.f5451a
            long r10 = (long) r10
            r9.setDuration(r10)
            android.animation.TimeInterpolator r7 = r7.f5454d
            r9.setInterpolator(r7)
            long r10 = (long) r4
            r9.setStartDelay(r10)
            r8.add(r9)
        L68:
            return
    }

    public final android.widget.TextView e(int r2) {
            r1 = this;
            r0 = 1
            if (r2 == r0) goto Lb
            r0 = 2
            if (r2 == r0) goto L8
            r1 = 0
            return r1
        L8:
            q.A r1 = r1.f5473y
            return r1
        Lb:
            q.A r1 = r1.f5467r
            return r1
    }

    public final void f() {
            r4 = this;
            r0 = 0
            r4.f5465p = r0
            r4.c()
            int r0 = r4.f5463n
            r1 = 1
            if (r0 != r1) goto L1e
            boolean r0 = r4.f5472x
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r4.w
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            r0 = 2
            r4.f5464o = r0
            goto L1e
        L1b:
            r0 = 0
            r4.f5464o = r0
        L1e:
            int r0 = r4.f5463n
            int r1 = r4.f5464o
            q.A r2 = r4.f5467r
            java.lang.String r3 = ""
            boolean r2 = r4.h(r2, r3)
            r4.i(r0, r1, r2)
            return
    }

    public final void g(p330q.A r3, int r4) {
            r2 = this;
            android.widget.LinearLayout r0 = r2.f5459i
            if (r0 != 0) goto L5
            goto L23
        L5:
            r1 = 1
            if (r4 == 0) goto La
            if (r4 != r1) goto L12
        La:
            android.widget.FrameLayout r4 = r2.f5461k
            if (r4 == 0) goto L12
            r4.removeView(r3)
            goto L15
        L12:
            r0.removeView(r3)
        L15:
            int r3 = r2.f5460j
            int r3 = r3 - r1
            r2.f5460j = r3
            android.widget.LinearLayout r2 = r2.f5459i
            if (r3 != 0) goto L23
            r3 = 8
            r2.setVisibility(r3)
        L23:
            return
    }

    public final boolean h(p330q.A r3, java.lang.CharSequence r4) {
            r2 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            com.google.android.material.textfield.TextInputLayout r0 = r2.f5458h
            boolean r1 = r0.isLaidOut()
            if (r1 == 0) goto L24
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L24
            int r0 = r2.f5464o
            int r2 = r2.f5463n
            if (r0 != r2) goto L22
            if (r3 == 0) goto L22
            java.lang.CharSequence r2 = r3.getText()
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 != 0) goto L24
        L22:
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    public final void i(int r10, int r11, boolean r12) {
            r9 = this;
            if (r10 != r11) goto L3
            return
        L3:
            r7 = 0
            if (r12 == 0) goto L40
            android.animation.AnimatorSet r8 = new android.animation.AnimatorSet
            r8.<init>()
            r9.l = r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r9.f5472x
            q.A r3 = r9.f5473y
            r4 = 2
            r0 = r9
            r5 = r10
            r6 = r11
            r0.d(r1, r2, r3, r4, r5, r6)
            boolean r2 = r9.f5466q
            q.A r3 = r9.f5467r
            r4 = 1
            r0.d(r1, r2, r3, r4, r5, r6)
            N5.b0.i(r8, r1)
            android.widget.TextView r3 = r9.e(r10)
            android.widget.TextView r5 = r9.e(r11)
            Gf.t$a r0 = new Gf.t$a
            r1 = r9
            r4 = r10
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r0
            r8.addListener(r1)
            r8.start()
            goto L68
        L40:
            if (r10 != r11) goto L43
            goto L68
        L43:
            if (r11 == 0) goto L53
            android.widget.TextView r1 = r9.e(r11)
            if (r1 == 0) goto L53
            r1.setVisibility(r7)
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r2)
        L53:
            if (r10 == 0) goto L66
            android.widget.TextView r1 = r9.e(r10)
            if (r1 == 0) goto L66
            r2 = 4
            r1.setVisibility(r2)
            r2 = 1
            if (r10 != r2) goto L66
            r2 = 0
            r1.setText(r2)
        L66:
            r9.f5463n = r11
        L68:
            com.google.android.material.textfield.TextInputLayout r0 = r9.f5458h
            r0.r()
            r0.u(r12, r7)
            r0.x()
            return
    }
}
