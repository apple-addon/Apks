package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V0 extends com.apple.android.music.player.i1<com.apple.android.music.player.V0.j> {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f46246D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public android.animation.AnimatorSet f46247A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public android.animation.ValueAnimator f46248B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public android.animation.ValueAnimator f46249C;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.view.LayoutInflater f46250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.player.e1 f46251k;
    public com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.apple.android.music.ttml.j f46252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.TreeSet<java.lang.Integer> f46253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final java.util.TreeSet<java.lang.Integer> f46254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.apple.android.music.player.fragment.K f46255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.apple.android.music.player.W0 f46256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerLyricsViewFragment.s f46257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f46258s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f46259t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f46260u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f46261v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f46262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f46263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public java.lang.CharSequence f46264z;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.V0 f46265a;

        public a(com.apple.android.music.player.V0 r1) {
                r0 = this;
                r0.f46265a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.player.V0 r0 = r0.f46265a
                com.apple.android.music.player.fragment.K r0 = r0.f46255p
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46462a
                com.apple.android.music.player.i1 r1 = r0.f46570n0
                boolean r1 = r1.B()
                if (r1 != 0) goto L13
                r1 = -500(0xfffffffffffffe0c, float:NaN)
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment.d2(r0, r1)
            L13:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.player.V0 r0 = r0.f46265a
                com.apple.android.music.player.fragment.K r0 = r0.f46255p
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46462a
                r1 = -1300(0xfffffffffffffaec, float:NaN)
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment.d2(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.constraintlayout.widget.ConstraintLayout f46266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p338q8.AbstractC6011m9 f46267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.V0 f46268c;

        public b(com.apple.android.music.player.V0 r1, androidx.constraintlayout.widget.ConstraintLayout r2, p338q8.AbstractC6011m9 r3) {
                r0 = this;
                r0.f46268c = r1
                r0.f46266a = r2
                r0.f46267b = r3
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r5) {
                r4 = this;
                androidx.constraintlayout.widget.ConstraintLayout r5 = r4.f46266a
                r0 = 1065353216(0x3f800000, float:1.0)
                r5.setScaleX(r0)
                r5.setScaleY(r0)
                r5.setAlpha(r0)
                q8.m9 r5 = r4.f46267b
                android.widget.ImageView r1 = r5.f72959X
                android.widget.ImageView r2 = r5.f72960Y
                android.widget.ImageView r5 = r5.f72961Z
                android.widget.ImageView[] r5 = new android.widget.ImageView[]{r1, r2, r5}
                com.apple.android.music.player.V0 r4 = r4.f46268c
                int r4 = r4.W()
                r1 = 0
            L20:
                r2 = 3
                if (r1 >= r2) goto L32
                r2 = r5[r1]
                r2.setAlpha(r0)
                android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r4)
                r2.setImageTintList(r3)
                int r1 = r1 + 1
                goto L20
            L32:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.V0.j f46269a;

        public c(com.apple.android.music.player.V0.j r1) {
                r0 = this;
                r0.f46269a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                com.apple.android.music.player.V0$j r1 = r1.f46269a
                r2 = 0
                r1.f46283z = r2
                r0 = 0
                r1.f46281A = r0
                com.apple.android.music.player.X0 r0 = r1.f46282B
                if (r0 == 0) goto L11
                r0.run()
                r1.f46282B = r2
            L11:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.player.V0$j r0 = r0.f46269a
                r0.f46283z = r1
                r1 = 1
                r0.f46281A = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.V0.j f46270a;

        public d(com.apple.android.music.player.V0.j r1) {
                r0 = this;
                r0.f46270a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                com.apple.android.music.player.V0$j r1 = r1.f46270a
                r2 = 0
                r1.f46283z = r2
                com.apple.android.music.player.X0 r0 = r1.f46282B
                if (r0 == 0) goto Le
                r0.run()
                r1.f46282B = r2
            Le:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.player.V0$j r0 = r0.f46270a
                r0.f46283z = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.animation.ArgbEvaluator f46271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.widget.ImageView f46274d;

        public e(int r1, int r2, android.widget.ImageView r3) {
                r0 = this;
                r0.<init>()
                r0.f46272b = r1
                r0.f46273c = r2
                r0.f46274d = r3
                android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
                r1.<init>()
                r0.f46271a = r1
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r4) {
                r3 = this;
                java.lang.Object r4 = r4.getAnimatedValue()
                java.lang.Float r4 = (java.lang.Float) r4
                float r4 = r4.floatValue()
                android.animation.ArgbEvaluator r0 = r3.f46271a
                int r1 = r3.f46272b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r3.f46273c
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object r4 = r0.evaluate(r4, r1, r2)
                java.lang.Integer r4 = (java.lang.Integer) r4
                int r4 = r4.intValue()
                android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
                android.widget.ImageView r3 = r3.f46274d
                r3.setImageTintList(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.animation.ArgbEvaluator f46275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.widget.ImageView f46278d;

        public f(int r1, int r2, android.widget.ImageView r3) {
                r0 = this;
                r0.<init>()
                r0.f46276b = r1
                r0.f46277c = r2
                r0.f46278d = r3
                android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
                r1.<init>()
                r0.f46275a = r1
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r4) {
                r3 = this;
                java.lang.Object r4 = r4.getAnimatedValue()
                java.lang.Float r4 = (java.lang.Float) r4
                float r4 = r4.floatValue()
                android.animation.ArgbEvaluator r0 = r3.f46275a
                int r1 = r3.f46276b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r3.f46277c
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object r4 = r0.evaluate(r4, r1, r2)
                java.lang.Integer r4 = (java.lang.Integer) r4
                int r4 = r4.intValue()
                android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
                android.widget.ImageView r3 = r3.f46278d
                r3.setImageTintList(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.V0 f46279a;

        public g(com.apple.android.music.player.V0 r1) {
                r0 = this;
                r0.f46279a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.player.V0 r0 = r0.f46279a
                r1 = 0
                r0.f46248B = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements p308oi.l<android.view.View, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f46280a;

        public h(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f46280a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(android.view.View r4) {
                r3 = this;
                android.view.View r4 = (android.view.View) r4
                android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
                int r1 = r4.getHeight()
                int r2 = r0.topMargin
                int r1 = r1 - r2
                int r2 = r0.bottomMargin
                int r1 = r1 - r2
                int r2 = r4.getPaddingTop()
                int r1 = r1 - r2
                int r2 = r4.getPaddingBottom()
                int r1 = r1 - r2
                boolean r3 = r3.f46280a
                if (r3 != 0) goto L29
                int r3 = r0.leftMargin
                int r2 = r4.getPaddingLeft()
                int r2 = r2 + r3
                float r3 = (float) r2
                goto L36
            L29:
                int r3 = r4.getWidth()
                int r2 = r0.rightMargin
                int r3 = r3 - r2
                int r2 = r4.getPaddingRight()
                int r3 = r3 - r2
                float r3 = (float) r3
            L36:
                r4.setPivotX(r3)
                int r3 = r0.topMargin
                int r0 = r4.getPaddingTop()
                int r0 = r0 + r3
                float r3 = (float) r0
                float r0 = (float) r1
                r1 = 1073741824(0x40000000, float:2.0)
                float r0 = r0 / r1
                float r0 = r0 + r3
                r4.setPivotY(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends android.animation.AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r3) {
                r2 = this;
                android.animation.ObjectAnimator r3 = (android.animation.ObjectAnimator) r3
                android.util.Property r2 = android.view.View.SCALE_X
                r0 = 3
                float[] r1 = new float[r0]
                r1 = {x0022: FILL_ARRAY_DATA , data: [1065353216, 1067030938, 1065353216} // fill-array
                android.animation.PropertyValuesHolder r2 = android.animation.PropertyValuesHolder.ofFloat(r2, r1)
                android.util.Property r1 = android.view.View.SCALE_Y
                float[] r0 = new float[r0]
                r0 = {x002c: FILL_ARRAY_DATA , data: [1065353216, 1067030938, 1065353216} // fill-array
                android.animation.PropertyValuesHolder r0 = android.animation.PropertyValuesHolder.ofFloat(r1, r0)
                android.animation.PropertyValuesHolder[] r2 = new android.animation.PropertyValuesHolder[]{r2, r0}
                r3.setValues(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j extends com.apple.android.music.player.i1.b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public boolean f46281A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public com.apple.android.music.player.X0 f46282B;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public android.animation.Animator f46283z;
    }

    public V0(android.content.Context r2, com.apple.android.music.player.e1 r3, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.s r4) {
            r1 = this;
            r1.<init>()
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            r1.f46253n = r0
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            r1.f46254o = r0
            r0 = -1
            r1.w = r0
            r1.f46262x = r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r2)
            r1.f46250j = r0
            r1.f46251k = r3
            r1.f46257r = r4
            r3 = 1
            r1.u(r3)
            android.content.res.Resources r3 = r2.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r4 = p253m2.g.f65057a
            r4 = 2131165725(0x7f07021d, float:1.7945675E38)
            float r3 = r3.getFloat(r4)
            r1.f46260u = r3
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165726(0x7f07021e, float:1.7945677E38)
            float r2 = r2.getFloat(r3)
            r1.f46261v = r2
            com.apple.android.music.player.W0 r2 = new com.apple.android.music.player.W0
            r2.<init>(r1)
            r1.f46256q = r2
            return
    }

    public static boolean X() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "transition_animation_scale"
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = android.provider.Settings.Global.getFloat(r0, r1, r2)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r3 = "window_animation_scale"
            float r1 = android.provider.Settings.Global.getFloat(r1, r3, r2)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2b
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 != 0) goto L2b
            r0 = 1
            return r0
        L2b:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.player.i1
    public final boolean B() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.player.i1
    public final boolean D() {
            r0 = this;
            boolean r0 = r0.f46259t
            return r0
    }

    @Override // com.apple.android.music.player.i1
    public final int F(int r2, boolean r3) {
            r1 = this;
            int r1 = r1.f46262x
            r0 = -1
            if (r1 != r0) goto L6
            goto L8
        L6:
            if (r2 >= r1) goto L9
        L8:
            return r2
        L9:
            if (r3 == 0) goto Le
            int r2 = r2 + (-1)
            return r2
        Le:
            int r2 = r2 + 1
            return r2
    }

    @Override // com.apple.android.music.player.i1
    public final void G(androidx.recyclerview.widget.RecyclerView.D r7) {
            r6 = this;
            r0 = 1
            boolean r1 = r7 instanceof com.apple.android.music.player.V0.j
            if (r1 == 0) goto L7f
            r2 = r7
            com.apple.android.music.player.V0$j r2 = (com.apple.android.music.player.V0.j) r2
            androidx.databinding.ViewDataBinding r2 = r2.f46962u
            boolean r3 = r2 instanceof p338q8.AbstractC6011m9
            if (r3 == 0) goto L7f
            com.apple.android.music.ttml.j r3 = r6.f46252m
            if (r3 == 0) goto L7f
            q8.m9 r2 = (p338q8.AbstractC6011m9) r2
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            android.widget.ImageView r1 = r2.f72959X
            r7.add(r1)
            android.widget.ImageView r1 = r2.f72960Y
            r7.add(r1)
            android.widget.ImageView r1 = r2.f72961Z
            r7.add(r1)
            com.apple.android.music.ttml.j r1 = r6.f46252m
            r2 = 0
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r1 = r1.a(r2)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r1 = r1.get()
            java.lang.String r1 = r1.getHtmlLineText()
            boolean r1 = com.apple.android.music.utils.L0.a(r1)
            int r6 = r6.W()
            if (r1 == 0) goto L44
            java.util.Collections.reverse(r7)
        L44:
            int r1 = r7.size()
        L48:
            if (r2 >= r1) goto Lba
            java.lang.Object r3 = r7.get(r2)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r6)
            r3.setImageTintList(r4)
            r4 = 0
            r3.setAlpha(r4)
            android.util.Property r4 = android.view.View.ALPHA
            r5 = 2
            float[] r5 = new float[r5]
            r5 = {x00bc: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r3, r4, r5)
            android.view.animation.AccelerateInterpolator r4 = new android.view.animation.AccelerateInterpolator
            r4.<init>()
            r3.setInterpolator(r4)
            r4 = 750(0x2ee, double:3.705E-321)
            r3.setDuration(r4)
            int r4 = r2 * 50
            long r4 = (long) r4
            r3.setStartDelay(r4)
            r3.start()
            int r2 = r2 + r0
            goto L48
        L7f:
            if (r1 == 0) goto Lba
            r1 = r7
            com.apple.android.music.player.V0$j r1 = (com.apple.android.music.player.V0.j) r1
            androidx.databinding.ViewDataBinding r2 = r1.f46962u
            boolean r3 = r2 instanceof p338q8.AbstractC5977k9
            if (r3 == 0) goto Lba
            int r7 = r7.d()
            int r7 = r6.F(r7, r0)
            java.util.TreeSet<java.lang.Integer> r0 = r6.f46254o
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lb7
            java.util.TreeSet<java.lang.Integer> r0 = r6.f46253n
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto Lb7
            android.animation.Animator r6 = r1.f46283z
            if (r6 == 0) goto Laf
            return
        Laf:
            q8.k9 r2 = (p338q8.AbstractC5977k9) r2
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r2.p0(r6)
            return
        Lb7:
            r6.T(r1, r7)
        Lba:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void H(androidx.recyclerview.widget.RecyclerView.D r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.player.V0.j
            if (r0 == 0) goto L1a
            r1 = r4
            com.apple.android.music.player.V0$j r1 = (com.apple.android.music.player.V0.j) r1
            androidx.databinding.ViewDataBinding r2 = r1.f46962u
            boolean r2 = r2 instanceof p338q8.AbstractC5977k9
            if (r2 == 0) goto L1a
            int r4 = r4.d()
            r0 = 1
            int r4 = r3.F(r4, r0)
            r3.T(r1, r4)
            return
        L1a:
            if (r0 == 0) goto L3e
            com.apple.android.music.player.V0$j r4 = (com.apple.android.music.player.V0.j) r4
            androidx.databinding.ViewDataBinding r4 = r4.f46962u
            boolean r0 = r4 instanceof p338q8.AbstractC6011m9
            if (r0 == 0) goto L3e
            com.apple.android.music.ttml.j r0 = r3.f46252m
            if (r0 == 0) goto L3e
            q8.m9 r4 = (p338q8.AbstractC6011m9) r4
            r1 = 0
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r0 = r0.a(r1)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r0 = r0.get()
            java.lang.String r0 = r0.getHtmlLineText()
            boolean r0 = com.apple.android.music.utils.L0.a(r0)
            r3.U(r4, r0)
        L3e:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void I(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.player.V0.j
            if (r0 == 0) goto L19
            r0 = r3
            com.apple.android.music.player.V0$j r0 = (com.apple.android.music.player.V0.j) r0
            androidx.databinding.ViewDataBinding r1 = r0.f46962u
            boolean r1 = r1 instanceof p338q8.AbstractC5977k9
            if (r1 == 0) goto L19
            int r3 = r3.d()
            r1 = 1
            int r3 = r2.F(r3, r1)
            r2.T(r0, r3)
        L19:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void J() {
            r1 = this;
            android.animation.AnimatorSet r0 = r1.f46247A
            if (r0 == 0) goto L7
            r0.pause()
        L7:
            android.animation.ValueAnimator r1 = r1.f46249C
            if (r1 == 0) goto Le
            r1.pause()
        Le:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void K() {
            r1 = this;
            android.animation.AnimatorSet r0 = r1.f46247A
            if (r0 == 0) goto L7
            r0.pause()
        L7:
            android.animation.ValueAnimator r1 = r1.f46249C
            if (r1 == 0) goto Le
            r1.pause()
        Le:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void L() {
            r1 = this;
            android.animation.AnimatorSet r0 = r1.f46247A
            if (r0 == 0) goto L7
            r0.resume()
        L7:
            android.animation.ValueAnimator r1 = r1.f46249C
            if (r1 == 0) goto Le
            r1.resume()
        Le:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void M(androidx.recyclerview.widget.RecyclerView.D r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.player.V0.j
            if (r0 == 0) goto L2b
            r0 = r2
            com.apple.android.music.player.V0$j r0 = (com.apple.android.music.player.V0.j) r0
            androidx.databinding.ViewDataBinding r0 = r0.f46962u
            boolean r0 = r0 instanceof p338q8.AbstractC6011m9
            if (r0 == 0) goto L2b
            r1.w()
            com.apple.android.music.player.fragment.K r1 = r1.f46255p
            if (r1 == 0) goto L2b
            r2.getClass()
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46462a
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r2 = r1.f46574q0
            r0 = 1
            r2.f46625h0 = r0
            com.apple.android.music.player.i1 r2 = r1.f46570n0
            boolean r2 = r2.B()
            if (r2 != 0) goto L2b
            r2 = -500(0xfffffffffffffe0c, float:NaN)
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment.d2(r1, r2)
        L2b:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void N(androidx.recyclerview.widget.RecyclerView.D r13) {
            r12 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            boolean r3 = r13 instanceof com.apple.android.music.player.V0.j
            if (r3 == 0) goto L121
            com.apple.android.music.player.V0$j r13 = (com.apple.android.music.player.V0.j) r13
            androidx.databinding.ViewDataBinding r13 = r13.f46962u
            boolean r3 = r13 instanceof p338q8.AbstractC6011m9
            if (r3 == 0) goto L121
            com.apple.android.music.ttml.j r3 = r12.f46252m
            if (r3 == 0) goto L121
            com.apple.android.music.player.fragment.K r3 = r12.f46255p
            if (r3 == 0) goto L24
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r3 = r3.f46462a
            q8.X4 r4 = r3.f46566l0
            androidx.recyclerview.widget.RecyclerView r4 = r4.f71504d0
            r4.y0()
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r3 = r3.f46574q0
            r3.f46625h0 = r2
        L24:
            com.apple.android.music.ttml.j r3 = r12.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r3 = r3.a(r2)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r3 = r3.get()
            java.lang.String r3 = r3.getHtmlLineText()
            boolean r3 = com.apple.android.music.utils.L0.a(r3)
            q8.m9 r13 = (p338q8.AbstractC6011m9) r13
            androidx.constraintlayout.widget.ConstraintLayout r4 = r13.f72962a0
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r6 = r4.getHeight()
            int r7 = r5.topMargin
            int r6 = r6 - r7
            int r7 = r5.bottomMargin
            int r6 = r6 - r7
            int r7 = r4.getPaddingTop()
            int r6 = r6 - r7
            int r7 = r4.getPaddingBottom()
            int r6 = r6 - r7
            if (r3 != 0) goto L5f
            int r3 = r5.leftMargin
            int r7 = r4.getPaddingLeft()
            int r7 = r7 + r3
            float r3 = (float) r7
            goto L6c
        L5f:
            int r3 = r4.getWidth()
            int r7 = r5.rightMargin
            int r3 = r3 - r7
            int r7 = r4.getPaddingRight()
            int r3 = r3 - r7
            float r3 = (float) r3
        L6c:
            r4.setPivotX(r3)
            int r3 = r5.topMargin
            int r5 = r4.getPaddingTop()
            int r5 = r5 + r3
            float r3 = (float) r5
            float r5 = (float) r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r5 = r5 + r3
            r4.setPivotY(r5)
            android.util.Property r3 = android.view.View.SCALE_X
            float r5 = r4.getScaleX()
            r6 = 1067030938(0x3f99999a, float:1.2)
            float[] r7 = new float[r0]
            r7[r2] = r5
            r7[r1] = r6
            android.animation.PropertyValuesHolder r5 = android.animation.PropertyValuesHolder.ofFloat(r3, r7)
            android.util.Property r7 = android.view.View.SCALE_Y
            float r8 = r4.getScaleY()
            float[] r0 = new float[r0]
            r0[r2] = r8
            r0[r1] = r6
            android.animation.PropertyValuesHolder r0 = android.animation.PropertyValuesHolder.ofFloat(r7, r0)
            android.animation.PropertyValuesHolder[] r0 = new android.animation.PropertyValuesHolder[]{r5, r0}
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r4, r0)
            android.view.animation.PathInterpolator r5 = new android.view.animation.PathInterpolator
            r6 = 1048576000(0x3e800000, float:0.25)
            r8 = 1036831949(0x3dcccccd, float:0.1)
            r9 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r6, r8, r6, r9)
            r0.setInterpolator(r5)
            r10 = 750(0x2ee, double:3.705E-321)
            r0.setDuration(r10)
            r5 = 1056964608(0x3f000000, float:0.5)
            float[] r8 = new float[r1]
            r8[r2] = r5
            android.animation.PropertyValuesHolder r3 = android.animation.PropertyValuesHolder.ofFloat(r3, r8)
            float[] r8 = new float[r1]
            r8[r2] = r5
            android.animation.PropertyValuesHolder r5 = android.animation.PropertyValuesHolder.ofFloat(r7, r8)
            android.animation.PropertyValuesHolder[] r3 = new android.animation.PropertyValuesHolder[]{r3, r5}
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r4, r3)
            android.view.animation.PathInterpolator r5 = new android.view.animation.PathInterpolator
            r7 = 0
            r8 = 1045220557(0x3e4ccccd, float:0.2)
            r5.<init>(r6, r7, r9, r8)
            r3.setInterpolator(r5)
            r10 = 250(0xfa, double:1.235E-321)
            r3.setDuration(r10)
            android.util.Property r5 = android.view.View.ALPHA
            float[] r1 = new float[r1]
            r1[r2] = r7
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r4, r5, r1)
            android.view.animation.PathInterpolator r2 = new android.view.animation.PathInterpolator
            r2.<init>(r6, r7, r9, r8)
            r1.setInterpolator(r2)
            r1.setDuration(r10)
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            android.animation.AnimatorSet$Builder r3 = r2.play(r3)
            android.animation.AnimatorSet$Builder r1 = r3.with(r1)
            android.animation.AnimatorSet$Builder r0 = r1.after(r0)
            android.animation.ValueAnimator r1 = r12.f46248B
            if (r1 == 0) goto L116
            r0.after(r1)
        L116:
            com.apple.android.music.player.V0$b r0 = new com.apple.android.music.player.V0$b
            r0.<init>(r12, r4, r13)
            r2.addListener(r0)
            r2.start()
        L121:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void O() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void P(java.util.List r12, int r13, android.util.Pair... r14) {
            r11 = this;
            boolean r0 = r12.isEmpty()
            java.util.TreeSet<java.lang.Integer> r1 = r11.f46253n
            if (r0 != 0) goto L10
            boolean r0 = com.apple.android.music.player.i1.E(r1, r12)
            if (r0 == 0) goto L10
            goto L1c5
        L10:
            int r0 = r14.length
            r2 = 0
            r3 = 0
            if (r0 <= 0) goto L2e
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r4 = r14.length
            r5 = r2
        L1c:
            if (r5 >= r4) goto L2f
            r6 = r14[r5]
            if (r6 == 0) goto L2b
            java.lang.Object r7 = r6.first
            com.apple.android.music.player.i1$a r7 = (com.apple.android.music.player.i1.a) r7
            java.lang.Object r6 = r6.second
            r0.put(r7, r6)
        L2b:
            int r5 = r5 + 1
            goto L1c
        L2e:
            r0 = r3
        L2f:
            boolean r14 = r12.isEmpty()
            r4 = -1
            if (r14 == 0) goto Ld2
            r14 = 7000(0x1b58, float:9.809E-42)
            if (r13 < r14) goto Ld2
            int r13 = r13 + (-800)
            r11.w = r13
            int r13 = r11.f46262x
            r11.f46262x = r4
            if (r0 == 0) goto L87
            com.apple.android.music.player.i1$a r14 = com.apple.android.music.player.i1.a.PLAYBACK_POSITION
            boolean r5 = r0.containsKey(r14)
            if (r5 == 0) goto L87
            java.lang.Object r5 = r0.get(r14)
            boolean r5 = r5 instanceof java.lang.Long
            if (r5 == 0) goto L87
            com.apple.android.music.ttml.j r5 = r11.f46252m
            if (r5 == 0) goto L87
            java.lang.Object r14 = r0.get(r14)
            java.lang.Long r14 = (java.lang.Long) r14
            long r5 = r14.longValue()
            com.apple.android.music.ttml.j r14 = r11.f46252m
            int r14 = r14.b()
            r7 = r2
        L69:
            if (r7 >= r14) goto L87
            com.apple.android.music.ttml.j r8 = r11.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r8 = r8.a(r7)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r8 = r8.get()
            int r9 = r8.getBegin()
            long r9 = (long) r9
            int r9 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r9 >= 0) goto L84
            r11.f46262x = r7
            r8.getBegin()
            goto L87
        L84:
            int r7 = r7 + 1
            goto L69
        L87:
            int r14 = r11.f46262x
            if (r14 == r4) goto Lc7
            if (r14 == r13) goto Lac
            if (r13 == r4) goto L92
            r11.j(r13)
        L92:
            r11.f46249C = r3
            long r13 = java.lang.System.currentTimeMillis()
            r11.f46263y = r13
            int r13 = r11.f46262x
            androidx.recyclerview.widget.RecyclerView$g r14 = r11.f33237a
            r3 = 1
            r14.e(r13, r3)
            com.apple.android.music.player.fragment.K r13 = r11.f46255p
            if (r13 == 0) goto Led
            int r14 = r11.f46262x
            r13.b(r14, r14)
            goto Led
        Lac:
            long r12 = java.lang.System.currentTimeMillis()
            long r0 = r11.f46263y
            long r12 = r12 - r0
            r0 = 4000(0xfa0, double:1.9763E-320)
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r12 < 0) goto L1c5
            r11.f46249C = r3
            long r12 = java.lang.System.currentTimeMillis()
            r11.f46263y = r12
            int r12 = r11.f46262x
            r11.h(r12)
            return
        Lc7:
            if (r13 == r4) goto Led
            r11.f46249C = r3
            r11.h(r13)
            r11.j(r13)
            goto Led
        Ld2:
            int r13 = r11.f46262x
            if (r13 == r4) goto Led
            if (r0 == 0) goto Le1
            com.apple.android.music.player.i1$a r13 = com.apple.android.music.player.i1.a.PAUSE_REQUESTED
            boolean r13 = r0.containsKey(r13)
            if (r13 == 0) goto Le1
            goto Led
        Le1:
            r11.f46249C = r3
            int r13 = r11.f46262x
            r11.f46262x = r4
            r11.h(r13)
            r11.j(r13)
        Led:
            if (r0 == 0) goto Lf9
            com.apple.android.music.player.i1$a r13 = com.apple.android.music.player.i1.a.PAUSE_REQUESTED
            boolean r13 = r0.containsKey(r13)
            if (r13 == 0) goto Lf9
            goto L1c5
        Lf9:
            java.util.TreeSet<java.lang.Integer> r13 = r11.f46254o
            r13.clear()
            r13.addAll(r1)
            r1.clear()
            r1.addAll(r12)
            com.apple.android.music.player.fragment.K r12 = r11.f46255p
            if (r12 == 0) goto L1c5
            boolean r12 = r1.isEmpty()
            if (r12 != 0) goto L19e
            java.util.TreeSet r12 = new java.util.TreeSet
            r12.<init>(r13)
            r12.addAll(r1)
            java.util.HashSet r14 = new java.util.HashSet
            r14.<init>(r13)
            r14.retainAll(r1)
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto L160
            java.lang.Object r0 = r1.last()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r2 = r13.last()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r0 <= r2) goto L160
            boolean r0 = com.apple.android.music.player.i1.A(r1)
            if (r0 != 0) goto L160
            com.apple.android.music.player.fragment.K r13 = r11.f46255p
            java.lang.Object r0 = r1.last()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r1 = r1.last()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r13.b(r0, r1)
            r12.removeAll(r14)
            goto L186
        L160:
            boolean r13 = com.apple.android.music.player.i1.E(r13, r1)
            if (r13 != 0) goto L183
            com.apple.android.music.player.fragment.K r13 = r11.f46255p
            java.lang.Object r0 = r1.first()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r1 = r1.last()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r13.b(r0, r1)
            r12.removeAll(r14)
            goto L186
        L183:
            r12.removeAll(r1)
        L186:
            java.util.Iterator r12 = r12.iterator()
        L18a:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L1c5
            java.lang.Object r13 = r12.next()
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r11.h(r13)
            goto L18a
        L19e:
            boolean r12 = r13.isEmpty()
            if (r12 != 0) goto L1c0
            java.util.Iterator r12 = r13.iterator()
        L1a8:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L1c0
            java.lang.Object r13 = r12.next()
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            int r13 = r11.F(r13, r2)
            r11.h(r13)
            goto L1a8
        L1c0:
            com.apple.android.music.player.fragment.K r11 = r11.f46255p
            r11.b(r4, r4)
        L1c5:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void Q(boolean r1) {
            r0 = this;
            r0.f46258s = r1
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void R(boolean r2) {
            r1 = this;
            boolean r0 = r1.f46259t
            r1.f46259t = r2
            if (r0 == r2) goto L9
            r1.g()
        L9:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void S(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r5) {
            r4 = this;
            r0 = -1
            r4.f46262x = r0
            r1 = 0
            r4.f46249C = r1
            r4.w()
            java.util.TreeSet<java.lang.Integer> r2 = r4.f46254o
            java.util.TreeSet<java.lang.Integer> r3 = r4.f46253n
            if (r5 == 0) goto L30
            r4.l = r5
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r5.get()
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r0 = r0.getSections()
            com.apple.android.music.ttml.j r1 = new com.apple.android.music.ttml.j
            r1.<init>(r0)
            r4.f46252m = r1
            java.lang.CharSequence r5 = com.apple.android.music.player.L0.k(r5)
            r4.f46264z = r5
            r3.clear()
            r2.clear()
            r4.g()
            return
        L30:
            r4.f46249C = r1
            r4.w()
            r4.l = r1
            r4.f46252m = r1
            r3.clear()
            r2.clear()
            r4.f46262x = r0
            r4.g()
            return
    }

    public final void T(com.apple.android.music.player.V0.j r3, int r4) {
            r2 = this;
            java.util.LinkedHashSet r0 = r3.f46965y
            java.lang.String r1 = com.apple.android.music.player.i1.f46956h
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L22
            java.util.LinkedHashSet r0 = r3.f46965y
            java.lang.String r1 = com.apple.android.music.player.i1.f46957i
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L15
            goto L22
        L15:
            boolean r0 = r2.f46258s
            if (r0 == 0) goto L22
            boolean r0 = X()
            if (r0 != 0) goto L22
            r2.V(r3, r4)
        L22:
            return
    }

    public final void U(p338q8.AbstractC6011m9 r26, boolean r27) {
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r4 = 1
            r5 = 2
            android.animation.ValueAnimator r6 = r0.f46249C
            if (r6 == 0) goto L1d
            float r6 = r6.getAnimatedFraction()
            android.animation.ValueAnimator r8 = r0.f46249C
            long r8 = r8.getDuration()
            float r8 = (float) r8
            float r6 = r6 * r8
            int r6 = java.lang.Math.round(r6)
            goto L1e
        L1d:
            r6 = 0
        L1e:
            int r8 = r0.w
            int r8 = r8 - r6
            if (r8 >= 0) goto L25
            goto L220
        L25:
            r0.w()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            android.widget.ImageView r10 = r1.f72959X
            r9.add(r10)
            android.widget.ImageView r10 = r1.f72960Y
            r9.add(r10)
            android.widget.ImageView r10 = r1.f72961Z
            r9.add(r10)
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
            r11 = 2131100624(0x7f0603d0, float:1.7813635E38)
            int r10 = r10.getColor(r11)
            int r11 = r0.W()
            java.util.Iterator r12 = r9.iterator()
        L51:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L65
            java.lang.Object r13 = r12.next()
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            android.content.res.ColorStateList r14 = android.content.res.ColorStateList.valueOf(r11)
            r13.setImageTintList(r14)
            goto L51
        L65:
            if (r2 == 0) goto L6a
            java.util.Collections.reverse(r9)
        L6a:
            java.util.LinkedList r12 = new java.util.LinkedList
            r12.<init>()
            int r13 = r0.w
            int r13 = r13 + 750
            float r13 = (float) r13
            r14 = 1077936128(0x40400000, float:3.0)
            float r13 = r13 / r14
            int r13 = java.lang.Math.round(r13)
            int r14 = r9.size()
            r16 = r13
            r15 = 0
            r17 = 0
        L84:
            if (r15 >= r14) goto L157
            if (r15 == 0) goto L9c
            if (r15 == r4) goto L96
            int r16 = r13 * 2
            r18 = r4
            int r4 = r0.w
            int r4 = r4 - r16
            r3 = r4
            r4 = r16
            goto La2
        L96:
            r18 = r4
            r4 = r13
            r3 = r16
            goto La2
        L9c:
            r18 = r4
            r3 = r16
            r4 = r17
        La2:
            int r19 = r4 + r3
            java.lang.Object r20 = r9.get(r15)
            r7 = r20
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            int r19 = r19 - r6
            if (r19 <= 0) goto L139
            if (r4 >= r6) goto Lc1
            int r4 = r6 - r4
            float r4 = (float) r4
            float r5 = (float) r3
            float r4 = r4 / r5
            r5 = r19
            r19 = r4
            r4 = r5
            r5 = r17
        Lbe:
            r22 = r6
            goto Lc7
        Lc1:
            int r4 = r4 - r6
            r5 = r4
            r19 = 0
            r4 = r3
            goto Lbe
        Lc7:
            float r6 = (float) r3
            r23 = r3
            float r3 = (float) r13
            float r6 = r6 / r3
            r24 = r6
            r3 = 2
            float[] r6 = new float[r3]
            r6[r17] = r19
            r6[r18] = r24
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r6)
            long r5 = (long) r5
            r3.setStartDelay(r5)
            long r4 = (long) r4
            r3.setDuration(r4)
            android.view.animation.PathInterpolator r4 = new android.view.animation.PathInterpolator
            r5 = 1048576000(0x3e800000, float:0.25)
            r6 = 1058306785(0x3f147ae1, float:0.58)
            r19 = r9
            r21 = r13
            r9 = 0
            r13 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r9, r5, r13, r6)
            r3.setInterpolator(r4)
            com.apple.android.music.player.V0$e r4 = new com.apple.android.music.player.V0$e
            r4.<init>(r11, r10, r7)
            r3.addUpdateListener(r4)
            r12.add(r3)
            int r3 = r19.size()
            int r3 = r3 + (-1)
            if (r15 != r3) goto L148
            r3 = 2
            float[] r4 = new float[r3]
            r4[r17] = r24
            r4[r18] = r13
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r4)
            r0.f46248B = r3
            r4 = 750(0x2ee, double:3.705E-321)
            r3.setDuration(r4)
            android.animation.ValueAnimator r3 = r0.f46248B
            android.view.animation.LinearInterpolator r4 = new android.view.animation.LinearInterpolator
            r4.<init>()
            r3.setInterpolator(r4)
            android.animation.ValueAnimator r3 = r0.f46248B
            com.apple.android.music.player.V0$f r4 = new com.apple.android.music.player.V0$f
            r4.<init>(r11, r10, r7)
            r3.addUpdateListener(r4)
            android.animation.ValueAnimator r3 = r0.f46248B
            com.apple.android.music.player.V0$g r4 = new com.apple.android.music.player.V0$g
            r4.<init>(r0)
            r3.addListener(r4)
            goto L148
        L139:
            r23 = r3
            r22 = r6
            r19 = r9
            r21 = r13
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r10)
            r7.setImageTintList(r3)
        L148:
            int r15 = r15 + 1
            r4 = r18
            r9 = r19
            r13 = r21
            r6 = r22
            r16 = r23
            r5 = 2
            goto L84
        L157:
            r18 = r4
            android.animation.ValueAnimator r3 = r0.f46249C
            if (r3 != 0) goto L17e
            r3 = 2
            float[] r4 = new float[r3]
            r4 = {x0222: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r4)
            r0.f46249C = r3
            int r4 = r0.w
            long r4 = (long) r4
            r3.setDuration(r4)
            android.animation.ValueAnimator r3 = r0.f46249C
            android.view.animation.LinearInterpolator r4 = new android.view.animation.LinearInterpolator
            r4.<init>()
            r3.setInterpolator(r4)
            android.animation.ValueAnimator r3 = r0.f46249C
            r3.start()
        L17e:
            com.apple.android.music.player.V0$h r3 = new com.apple.android.music.player.V0$h
            r3.<init>(r2)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f72962a0
            p468x2.N.a(r1, r3)
            android.util.Property r2 = android.view.View.SCALE_X
            float r3 = r1.getScaleX()
            r4 = 1067030938(0x3f99999a, float:1.2)
            r5 = 3
            float[] r6 = new float[r5]
            r6[r17] = r3
            r6[r18] = r4
            r16 = 1065353216(0x3f800000, float:1.0)
            r20 = 2
            r6[r20] = r16
            android.animation.PropertyValuesHolder r2 = android.animation.PropertyValuesHolder.ofFloat(r2, r6)
            android.util.Property r3 = android.view.View.SCALE_Y
            float r6 = r1.getScaleY()
            float[] r5 = new float[r5]
            r5[r17] = r6
            r5[r18] = r4
            r5[r20] = r16
            android.animation.PropertyValuesHolder r3 = android.animation.PropertyValuesHolder.ofFloat(r3, r5)
            android.animation.PropertyValuesHolder[] r2 = new android.animation.PropertyValuesHolder[]{r2, r3}
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r1, r2)
            X9.a r2 = new X9.a
            r2.<init>()
            r1.setInterpolator(r2)
            r2 = 4000(0xfa0, double:1.9763E-320)
            r1.setDuration(r2)
            r2 = 0
            r1.setStartDelay(r2)
            r2 = r18
            r1.setRepeatMode(r2)
            com.apple.android.music.player.V0$i r2 = new com.apple.android.music.player.V0$i
            r2.<init>()
            r1.addListener(r2)
            long r2 = r1.getDuration()
            long r4 = r1.getStartDelay()
            long r4 = r4 + r2
            int r2 = (int) r4
            int r2 = r8 / r2
            if (r2 <= 0) goto L1f9
            float r3 = (float) r8
            float r4 = (float) r2
            float r3 = r3 / r4
            int r3 = (int) r3
            long r3 = (long) r3
            r1.setDuration(r3)
            int r2 = r2 + (-1)
            r1.setRepeatCount(r2)
            r12.add(r1)
        L1f9:
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            r0.f46247A = r1
            r1.playTogether(r12)
            android.animation.AnimatorSet r1 = r0.f46247A
            com.apple.android.music.player.V0$a r2 = new com.apple.android.music.player.V0$a
            r2.<init>(r0)
            r1.addListener(r2)
            android.animation.AnimatorSet r1 = r0.f46247A
            r1.start()
            com.apple.android.music.player.e1 r1 = r0.f46251k
            com.apple.android.music.player.Y0 r1 = r1.f46401V
            int r1 = r1.f46307d
            r3 = 2
            if (r1 != r3) goto L220
            android.animation.AnimatorSet r0 = r0.f46247A
            r0.pause()
        L220:
            return
    }

    public final void V(com.apple.android.music.player.V0.j r23, int r24) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r5 = 5
            r6 = 2
            r8 = 0
            androidx.databinding.ViewDataBinding r9 = r1.f46962u
            q8.k9 r9 = (p338q8.AbstractC5977k9) r9
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r10 = r10.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r11 = p253m2.g.f65057a
            r11 = 2131166500(0x7f070524, float:1.7947247E38)
            float r10 = r10.getFloat(r11)
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r11 = r11.getResources()
            r12 = 2131166497(0x7f070521, float:1.7947241E38)
            float r11 = r11.getFloat(r12)
            java.util.TreeSet<java.lang.Integer> r12 = r0.f46253n
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            boolean r13 = r12.contains(r13)
            java.util.TreeSet<java.lang.Integer> r14 = r0.f46254o
            if (r13 == 0) goto L4d
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            boolean r13 = r14.contains(r13)
            if (r13 != 0) goto L4d
            boolean r13 = r1.f46281A
            if (r13 != 0) goto L4d
            r13 = 1
            goto L4e
        L4d:
            r13 = r8
        L4e:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r2)
            boolean r15 = r12.contains(r15)
            r16 = 4
            float r3 = r0.f46260u
            if (r15 == 0) goto L6e
            boolean r15 = r1.f46281A
            if (r15 != 0) goto L6e
            com.apple.android.music.common.views.CustomTextView r15 = r9.f72799Z
            float r15 = r15.getScaleX()
            int r15 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r15 == 0) goto L6e
            r15 = 1
        L6b:
            r17 = 3
            goto L70
        L6e:
            r15 = r8
            goto L6b
        L70:
            r4 = 250(0xfa, float:3.5E-43)
            if (r13 != 0) goto L80
            if (r15 == 0) goto L77
            goto L80
        L77:
            r21 = r6
            r19 = r8
            r15 = r9
            r18 = 1
            goto L100
        L80:
            com.apple.android.music.common.views.CustomTextView r13 = r9.f72799Z
            android.util.Property r15 = android.view.View.ALPHA
            r18 = 1
            float[] r7 = new float[r6]
            r7[r8] = r10
            r7[r18] = r11
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r13, r15, r7)
            r13 = r8
            r15 = r9
            long r8 = (long) r4
            r7.setStartDelay(r8)
            r7.setDuration(r8)
            android.view.animation.PathInterpolator r8 = com.apple.android.music.utils.G.f51113j
            r7.setInterpolator(r8)
            android.util.Property r8 = android.view.View.ALPHA
            float[] r9 = new float[r6]
            r9[r13] = r10
            r9[r18] = r11
            r19 = r13
            com.apple.android.music.common.views.CustomTextView r13 = r15.f72797X
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r13, r8, r9)
            r9 = r6
            r20 = r7
            long r6 = (long) r4
            r8.setStartDelay(r6)
            r8.setDuration(r6)
            android.view.animation.PathInterpolator r6 = com.apple.android.music.utils.G.f51113j
            r8.setInterpolator(r6)
            bi.d r6 = new bi.d
            r6.<init>(r0, r2)
            com.apple.android.music.common.views.CustomTextView r7 = r15.f72799Z
            java.lang.Object r7 = r6.invoke(r7)
            android.animation.ObjectAnimator r7 = (android.animation.ObjectAnimator) r7
            r21 = r9
            com.apple.android.music.common.views.CustomTextView r9 = r15.f72798Y
            java.lang.Object r9 = r6.invoke(r9)
            android.animation.ObjectAnimator r9 = (android.animation.ObjectAnimator) r9
            java.lang.Object r6 = r6.invoke(r13)
            android.animation.ObjectAnimator r6 = (android.animation.ObjectAnimator) r6
            android.animation.AnimatorSet r13 = new android.animation.AnimatorSet
            r13.<init>()
            android.animation.Animator[] r4 = new android.animation.Animator[r5]
            r4[r19] = r20
            r4[r18] = r8
            r4[r21] = r7
            r4[r17] = r9
            r4[r16] = r6
            r13.playTogether(r4)
            com.apple.android.music.player.V0$c r4 = new com.apple.android.music.player.V0$c
            r4.<init>(r1)
            r13.addListener(r4)
            android.animation.Animator r4 = r1.f46283z
            if (r4 == 0) goto Lfd
            r4.end()
        Lfd:
            r13.start()
        L100:
            com.apple.android.music.common.views.CustomTextView r4 = r15.f72799Z
            float r4 = r4.getScaleX()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 == 0) goto L112
            boolean r3 = r1.f46281A
            if (r3 == 0) goto L10f
            goto L112
        L10f:
            r3 = r19
            goto L114
        L112:
            r3 = r18
        L114:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r4 = r14.contains(r4)
            if (r4 == 0) goto L1a9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r4 = r12.contains(r4)
            if (r4 != 0) goto L1a9
            if (r3 == 0) goto L1a9
            android.util.Property r3 = android.view.View.ALPHA
            r9 = r21
            float[] r4 = new float[r9]
            r4[r19] = r11
            r4[r18] = r10
            com.apple.android.music.common.views.CustomTextView r6 = r15.f72799Z
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r6, r3, r4)
            r4 = 250(0xfa, float:3.5E-43)
            long r7 = (long) r4
            r3.setStartDelay(r7)
            r4 = 350(0x15e, float:4.9E-43)
            long r7 = (long) r4
            r3.setDuration(r7)
            android.view.animation.PathInterpolator r7 = com.apple.android.music.utils.G.f51113j
            r3.setInterpolator(r7)
            android.util.Property r7 = android.view.View.ALPHA
            r9 = 2
            float[] r8 = new float[r9]
            r8[r19] = r11
            r8[r18] = r10
            com.apple.android.music.common.views.CustomTextView r10 = r15.f72797X
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r10, r7, r8)
            r8 = 250(0xfa, float:3.5E-43)
            long r11 = (long) r8
            r7.setStartDelay(r11)
            long r11 = (long) r4
            r7.setDuration(r11)
            android.view.animation.PathInterpolator r4 = com.apple.android.music.utils.G.f51113j
            r7.setInterpolator(r4)
            M0.s r4 = new M0.s
            r4.<init>(r0, r2)
            java.lang.Object r0 = r4.invoke(r6)
            android.animation.ObjectAnimator r0 = (android.animation.ObjectAnimator) r0
            com.apple.android.music.common.views.CustomTextView r2 = r15.f72798Y
            java.lang.Object r2 = r4.invoke(r2)
            android.animation.ObjectAnimator r2 = (android.animation.ObjectAnimator) r2
            java.lang.Object r4 = r4.invoke(r10)
            android.animation.ObjectAnimator r4 = (android.animation.ObjectAnimator) r4
            android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
            r6.<init>()
            android.animation.Animator[] r5 = new android.animation.Animator[r5]
            r5[r19] = r3
            r5[r18] = r7
            r9 = 2
            r5[r9] = r0
            r5[r17] = r2
            r5[r16] = r4
            r6.playTogether(r5)
            com.apple.android.music.player.V0$d r0 = new com.apple.android.music.player.V0$d
            r0.<init>(r1)
            r6.addListener(r0)
            android.animation.Animator r0 = r1.f46283z
            if (r0 == 0) goto L1a6
            r0.end()
        L1a6:
            r6.start()
        L1a9:
            return
    }

    public final int W() {
            r1 = this;
            boolean r1 = r1.f46259t
            if (r1 == 0) goto L12
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0 = 2131100626(0x7f0603d2, float:1.7813639E38)
            int r1 = r1.getColor(r0)
            return r1
        L12:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0 = 2131100627(0x7f0603d3, float:1.781364E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r4 = this;
            com.apple.android.music.ttml.j r0 = r4.f46252m
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r0.b()
            r2 = 1
            int r0 = r0 + r2
            int r4 = r4.f46262x
            r3 = -1
            if (r4 != r3) goto L12
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int r3) {
            r2 = this;
            com.apple.android.music.ttml.j r0 = r2.f46252m
            if (r0 != 0) goto L6
            long r2 = (long) r3
            return r2
        L6:
            int r0 = r2.f(r3)
            r1 = 1
            if (r0 != 0) goto L21
            int r3 = r2.F(r3, r1)
            com.apple.android.music.ttml.j r2 = r2.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r2 = r2.a(r3)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r2 = r2.get()
            int r2 = r2.getLineId()
            long r2 = (long) r2
            return r2
        L21:
            int r2 = r2.f(r3)
            if (r2 != r1) goto L2b
            r2 = 2131363495(0x7f0a06a7, double:1.0530334817E-314)
            return r2
        L2b:
            r2 = 2131363489(0x7f0a06a1, double:1.0530334787E-314)
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r5) {
            r4 = this;
            com.apple.android.music.ttml.j r0 = r4.f46252m
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            int r4 = r4.f46262x
            r2 = 1
            r3 = 0
            if (r4 != r1) goto L14
            int r4 = r0.b()
            if (r5 >= r4) goto L13
            return r3
        L13:
            return r2
        L14:
            if (r5 >= r4) goto L17
            return r3
        L17:
            if (r5 != r4) goto L1b
            r4 = 2
            return r4
        L1b:
            int r4 = r0.b()
            if (r5 > r4) goto L22
            return r3
        L22:
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r17, int r18) {
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r17
            com.apple.android.music.player.V0$j r2 = (com.apple.android.music.player.V0.j) r2
            int r3 = r0.f(r1)
            androidx.databinding.ViewDataBinding r4 = r2.f46962u
            r5 = 1
            r6 = 0
            if (r3 != 0) goto L181
            int r1 = r0.F(r1, r5)
            com.apple.android.music.ttml.j r3 = r0.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r1 = r3.a(r1)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r1 = r1.get()
            q8.k9 r4 = (p338q8.AbstractC5977k9) r4
            java.lang.String r3 = r1.getHtmlTranslationLineText()
            boolean r7 = r0.C()
            if (r7 == 0) goto L35
            java.lang.String r7 = r1.getHtmlLineText()
            java.lang.String r8 = r1.getHtmlPronunciationLineText()
            goto L3d
        L35:
            java.lang.String r7 = r1.getHtmlPronunciationLineText()
            java.lang.String r8 = r1.getHtmlLineText()
        L3d:
            java.lang.String r9 = r2.f46963v
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L58
            java.lang.String r9 = r2.w
            boolean r9 = r3.equalsIgnoreCase(r9)
            if (r9 == 0) goto L58
            java.lang.String r9 = r2.f46964x
            boolean r9 = r8.equalsIgnoreCase(r9)
            if (r9 != 0) goto L56
            goto L58
        L56:
            r9 = r6
            goto L59
        L58:
            r9 = r5
        L59:
            r2.f46963v = r7
            r2.w = r3
            r2.f46964x = r8
            int r1 = r1.getLineId()
            if (r9 == 0) goto L96
            boolean r10 = com.apple.android.music.utils.L0.a(r7)
            boolean r11 = com.apple.android.music.utils.L0.a(r3)
            boolean r12 = com.apple.android.music.utils.L0.a(r8)
            com.apple.android.music.player.U0 r13 = new com.apple.android.music.player.U0
            r13.<init>(r10)
            com.apple.android.music.common.views.CustomTextView r14 = r4.f72799Z
            p468x2.N.a(r14, r13)
            r15 = 2
            if (r10 != r11) goto L80
            r11 = r15
            goto L81
        L80:
            r11 = 3
        L81:
            com.apple.android.music.common.views.CustomTextView r14 = r4.f72798Y
            r14.setTextAlignment(r11)
            p468x2.N.a(r14, r13)
            if (r10 != r12) goto L8d
            r14 = r15
            goto L8e
        L8d:
            r14 = 3
        L8e:
            com.apple.android.music.common.views.CustomTextView r10 = r4.f72797X
            r10.setTextAlignment(r14)
            p468x2.N.a(r10, r13)
        L96:
            java.lang.Boolean r10 = r4.f72801b0
            if (r10 == 0) goto La2
            boolean r10 = r10.booleanValue()
            boolean r11 = r0.f46259t
            if (r10 == r11) goto Lab
        La2:
            boolean r10 = r0.f46259t
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r4.r0(r10)
        Lab:
            boolean r10 = X()
            com.apple.android.music.common.views.CustomTextView r11 = r4.f72799Z
            if (r10 != 0) goto Le6
            android.animation.Animator r10 = r2.f46283z
            if (r10 == 0) goto Lc1
            boolean r5 = r2.f46281A
            com.apple.android.music.player.X0 r10 = new com.apple.android.music.player.X0
            r10.<init>(r4, r5, r1)
            r2.f46282B = r10
            goto Lf7
        Lc1:
            java.util.TreeSet<java.lang.Integer> r10 = r0.f46254o
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            boolean r10 = r10.contains(r12)
            float r12 = r11.getScaleX()
            float r13 = r0.f46260u
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 != 0) goto Ld7
            r12 = r5
            goto Ld8
        Ld7:
            r12 = r6
        Ld8:
            if (r10 == 0) goto Ldd
            if (r12 == 0) goto Ldd
            goto Lde
        Ldd:
            r5 = r6
        Lde:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r4.p0(r5)
            goto Lf7
        Le6:
            java.util.TreeSet<java.lang.Integer> r5 = r0.f46253n
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            boolean r5 = r5.contains(r10)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r4.p0(r5)
        Lf7:
            if (r9 == 0) goto L172
            v2.b$a r5 = B2.f.a(r11)
            v2.b$b r5 = p430v2.b.a(r7, r5)
            r11.setTextFuture(r5)
            boolean r5 = r0.f46958d
            r9 = 8
            com.apple.android.music.common.views.CustomTextView r10 = r4.f72798Y
            if (r5 == 0) goto L12e
            int r5 = r3.length()
            r11 = r6
        L111:
            if (r11 >= r5) goto L12e
            int r12 = r3.codePointAt(r11)
            boolean r13 = java.lang.Character.isWhitespace(r12)
            if (r13 != 0) goto L128
            boolean r5 = r7.equals(r3)
            if (r5 == 0) goto L124
            goto L12e
        L124:
            r10.setVisibility(r6)
            goto L131
        L128:
            int r12 = java.lang.Character.charCount(r12)
            int r11 = r11 + r12
            goto L111
        L12e:
            r10.setVisibility(r9)
        L131:
            v2.b$a r5 = B2.f.a(r10)
            v2.b$b r3 = p430v2.b.a(r3, r5)
            r10.setTextFuture(r3)
            boolean r3 = r0.f46959e
            com.apple.android.music.common.views.CustomTextView r4 = r4.f72797X
            if (r3 == 0) goto L164
            int r3 = r8.length()
            r5 = r6
        L147:
            if (r5 >= r3) goto L164
            int r10 = r8.codePointAt(r5)
            boolean r11 = java.lang.Character.isWhitespace(r10)
            if (r11 != 0) goto L15e
            boolean r3 = r7.equals(r8)
            if (r3 == 0) goto L15a
            goto L164
        L15a:
            r4.setVisibility(r6)
            goto L167
        L15e:
            int r10 = java.lang.Character.charCount(r10)
            int r5 = r5 + r10
            goto L147
        L164:
            r4.setVisibility(r9)
        L167:
            v2.b$a r3 = B2.f.a(r4)
            v2.b$b r3 = p430v2.b.a(r8, r3)
            r4.setTextFuture(r3)
        L172:
            boolean r3 = r0.f46258s
            if (r3 == 0) goto L177
            goto L180
        L177:
            boolean r3 = X()
            if (r3 != 0) goto L180
            r0.V(r2, r1)
        L180:
            return
        L181:
            int r1 = r0.f(r1)
            r3 = 0
            if (r1 != r5) goto L19c
            q8.u9 r4 = (p338q8.AbstractC6146u9) r4
            java.lang.CharSequence r1 = r0.f46264z
            r4.o0(r1)
            java.lang.CharSequence r0 = r0.f46264z
            java.lang.String r0 = r0.toString()
            r2.f46963v = r0
            r2.w = r3
            r2.f46964x = r3
            return
        L19c:
            r2.f46963v = r3
            r2.w = r3
            r2.f46964x = r3
            com.apple.android.music.ttml.j r1 = r0.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r1 = r1.a(r6)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r1 = r1.get()
            java.lang.String r1 = r1.getHtmlLineText()
            boolean r1 = com.apple.android.music.utils.L0.a(r1)
            q8.m9 r4 = (p338q8.AbstractC6011m9) r4
            android.widget.ImageView r2 = r4.f72959X
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            if (r1 != 0) goto L1c5
            r6 = r5
            goto L1c6
        L1c5:
            r6 = r3
        L1c6:
            r2.f30200E = r6
            android.widget.ImageView r6 = r4.f72959X
            r6.setLayoutParams(r2)
            android.widget.ImageView r2 = r4.f72961Z
            android.view.ViewGroup$LayoutParams r6 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r6 = (androidx.constraintlayout.widget.ConstraintLayout.b) r6
            if (r1 != 0) goto L1d8
            r3 = r5
        L1d8:
            r6.f30200E = r3
            r2.setLayoutParams(r6)
            r0.U(r4, r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(androidx.recyclerview.widget.RecyclerView.D r13, int r14, java.util.List r15) {
            r12 = this;
            com.apple.android.music.player.V0$j r13 = (com.apple.android.music.player.V0.j) r13
            boolean r0 = r15.isEmpty()
            java.util.LinkedHashSet r1 = r13.f46965y
            if (r0 == 0) goto L11
            r1.clear()
            r12.l(r13, r14)
            return
        L11:
            java.lang.String r0 = com.apple.android.music.player.i1.f46956h
            boolean r2 = r15.contains(r0)
            androidx.databinding.ViewDataBinding r3 = r13.f46962u
            r4 = 8
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L6d
            r1.add(r0)
            int r0 = r12.f(r14)
            if (r0 != 0) goto L6d
            r0 = r3
            q8.k9 r0 = (p338q8.AbstractC5977k9) r0
            boolean r2 = r12.f46958d
            if (r2 == 0) goto L68
            int r2 = r12.F(r14, r5)
            com.apple.android.music.ttml.j r7 = r12.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r2 = r7.a(r2)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r2 = r2.get()
            java.lang.String r7 = r2.getHtmlLineText()
            java.lang.String r2 = r2.getHtmlTranslationLineText()
            int r8 = r2.length()
            r9 = r6
        L4a:
            if (r9 >= r8) goto L6d
            int r10 = r2.codePointAt(r9)
            boolean r11 = java.lang.Character.isWhitespace(r10)
            if (r11 != 0) goto L62
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L6d
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72798Y
            r0.setVisibility(r6)
            goto L6d
        L62:
            int r10 = java.lang.Character.charCount(r10)
            int r9 = r9 + r10
            goto L4a
        L68:
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72798Y
            r0.setVisibility(r4)
        L6d:
            java.lang.String r0 = com.apple.android.music.player.i1.f46957i
            boolean r2 = r15.contains(r0)
            if (r2 == 0) goto Lc2
            r1.add(r0)
            int r0 = r12.f(r14)
            if (r0 != 0) goto Lc2
            q8.k9 r3 = (p338q8.AbstractC5977k9) r3
            boolean r0 = r12.f46959e
            if (r0 == 0) goto Lbd
            int r0 = r12.F(r14, r5)
            com.apple.android.music.ttml.j r2 = r12.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r0 = r2.a(r0)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r0 = r0.get()
            java.lang.String r2 = r0.getHtmlLineText()
            java.lang.String r0 = r0.getHtmlPronunciationLineText()
            int r4 = r0.length()
            r5 = r6
        L9f:
            if (r5 >= r4) goto Lc2
            int r7 = r0.codePointAt(r5)
            boolean r8 = java.lang.Character.isWhitespace(r7)
            if (r8 != 0) goto Lb7
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lc2
            com.apple.android.music.common.views.CustomTextView r0 = r3.f72797X
            r0.setVisibility(r6)
            goto Lc2
        Lb7:
            int r7 = java.lang.Character.charCount(r7)
            int r5 = r5 + r7
            goto L9f
        Lbd:
            com.apple.android.music.common.views.CustomTextView r0 = r3.f72797X
            r0.setVisibility(r4)
        Lc2:
            com.apple.android.music.player.O r0 = com.apple.android.music.player.O.LYRICS
            boolean r2 = r15.contains(r0)
            if (r2 == 0) goto Lce
            r1.add(r0)
            goto Ld9
        Lce:
            com.apple.android.music.player.O r0 = com.apple.android.music.player.O.TRANSLITERATION
            boolean r15 = r15.contains(r0)
            if (r15 == 0) goto Ldf
            r1.add(r0)
        Ld9:
            r15 = 0
            r13.f46964x = r15
            r12.l(r13, r14)
        Ldf:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
            r3 = this;
            r0 = 0
            android.view.LayoutInflater r1 = r3.f46250j
            if (r5 != 0) goto L52
            int r5 = p338q8.AbstractC5977k9.f72796f0
            q8.W2 r5 = androidx.databinding.g.f30585b
            r2 = 2131559443(0x7f0d0413, float:1.874423E38)
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.ViewDataBinding.w(r1, r2, r4, r0, r5)
            q8.k9 r4 = (p338q8.AbstractC5977k9) r4
            float r5 = r3.f46260u
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r4.o0(r5)
            float r5 = r3.f46261v
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r4.q0(r5)
            com.apple.android.music.player.V0$j r5 = new com.apple.android.music.player.V0$j
            r5.<init>(r4)
            r0 = 2131363637(0x7f0a0735, float:1.8347088E38)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f72800a0
            r4.setTag(r0, r5)
            com.apple.android.music.player.W0 r0 = r3.f46256q
            r4.setOnClickListener(r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getLyricsShareSignaturePrefix()
            goto L4a
        L49:
            r0 = 0
        L4a:
            if (r0 == 0) goto L51
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$s r3 = r3.f46257r
            r4.setOnLongClickListener(r3)
        L51:
            return r5
        L52:
            r3 = 1
            if (r5 != r3) goto L66
            q8.W2 r3 = androidx.databinding.g.f30585b
            r5 = 2131559448(0x7f0d0418, float:1.874424E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r1, r5, r4, r0, r3)
            q8.u9 r3 = (p338q8.AbstractC6146u9) r3
            com.apple.android.music.player.V0$j r4 = new com.apple.android.music.player.V0$j
            r4.<init>(r3)
            return r4
        L66:
            q8.W2 r3 = androidx.databinding.g.f30585b
            r5 = 2131559444(0x7f0d0414, float:1.8744232E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r1, r5, r4, r0, r3)
            q8.m9 r3 = (p338q8.AbstractC6011m9) r3
            com.apple.android.music.player.V0$j r4 = new com.apple.android.music.player.V0$j
            r4.<init>(r3)
            return r4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            r0.w()
            r1 = 0
            r0.f46249C = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            com.apple.android.music.player.V0$j r3 = (com.apple.android.music.player.V0.j) r3
            androidx.databinding.ViewDataBinding r0 = r3.f46962u
            boolean r1 = r0 instanceof p338q8.AbstractC6011m9
            if (r1 == 0) goto Lc
            r2.w()
            return
        Lc:
            boolean r2 = r0 instanceof p338q8.AbstractC5977k9
            if (r2 == 0) goto L3b
            r2 = 0
            r3.f46963v = r2
            r3.w = r2
            r3.f46964x = r2
            android.animation.Animator r0 = r3.f46283z
            if (r0 == 0) goto L23
            r3.c()
            android.animation.Animator r0 = r3.f46283z
            r0.cancel()
        L23:
            r0 = 0
            r3.f46281A = r0
            r3.f46282B = r2
            androidx.databinding.ViewDataBinding r2 = r3.f46962u
            r3 = r2
            q8.k9 r3 = (p338q8.AbstractC5977k9) r3
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.p0(r0)
            boolean r3 = r2.v()
            if (r3 == 0) goto L3b
            r2.n()
        L3b:
            return
    }

    @Override // com.apple.android.music.player.i1
    public final void w() {
            r2 = this;
            android.animation.AnimatorSet r0 = r2.f46247A
            r1 = 0
            if (r0 == 0) goto La
            r0.cancel()
            r2.f46247A = r1
        La:
            r2.f46248B = r1
            return
    }

    @Override // com.apple.android.music.player.i1
    public final java.util.TreeSet x() {
            r1 = this;
            java.util.TreeSet r0 = new java.util.TreeSet
            java.util.TreeSet<java.lang.Integer> r1 = r1.f46253n
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.android.music.player.i1
    public final com.apple.android.music.ttml.j y() {
            r0 = this;
            com.apple.android.music.ttml.j r0 = r0.f46252m
            return r0
    }

    @Override // com.apple.android.music.player.i1
    public final com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr z() {
            r0 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r0.l
            return r0
    }
}
