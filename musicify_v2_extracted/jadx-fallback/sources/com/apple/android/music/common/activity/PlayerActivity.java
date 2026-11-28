package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class PlayerActivity extends com.apple.android.music.common.activity.BaseActivity implements p182ia.a.InterfaceC0705a, ia.a.c {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static com.apple.android.music.common.activity.PlayerActivity.m f41235p1;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public com.apple.android.music.common.activity.PlayerActivity.m f41236S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f41237T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f41238U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f41239V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> f41240W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> f41241X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> f41242Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> f41243Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public Kh.b.a f41244a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Hh.i f41245b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final Ah.a f41246c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public android.widget.FrameLayout f41247d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public com.apple.android.music.common.activity.PlayerActivity.l f41248e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public com.apple.android.music.common.activity.PlayerActivity.k f41249f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f41250g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public android.os.Handler f41251h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final com.apple.android.music.common.activity.PlayerActivity.c f41252i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.C3368b f41253j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final com.apple.android.music.common.activity.PlayerActivity.d f41254k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f41255l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public com.apple.android.music.viewmodel.PlayerActivityViewModel f41256m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public java.lang.Integer f41257n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public java.util.HashSet f41258o1;

    /* JADX INFO: compiled from: MusicApp */
    public class FlatBottomNavigationHolder extends M9.e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior f41259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.android.material.bottomnavigation.BottomNavigationView f41260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.view.View f41261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.view.View f41262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.view.View f41263g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.lifecycle.K<java.lang.Integer> f41264h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41265i;


        public FlatBottomNavigationHolder(com.apple.android.music.common.activity.PlayerActivity r1, android.view.View r2, com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior r3, com.apple.android.music.player.PlayerBottomSheetBehavior r4) {
                r0 = this;
                r0.f41265i = r1
                r0.<init>()
                r0.f41259c = r3
                r0.f12330a = r4
                r3 = 2131362149(0x7f0a0165, float:1.834407E38)
                android.view.View r3 = r2.findViewById(r3)
                com.google.android.material.bottomnavigation.BottomNavigationView r3 = (com.google.android.material.bottomnavigation.BottomNavigationView) r3
                r0.f41260d = r3
                r3 = 2131362152(0x7f0a0168, float:1.8344077E38)
                android.view.View r3 = r2.findViewById(r3)
                r0.f41261e = r3
                r3 = 2131362572(0x7f0a030c, float:1.8344928E38)
                android.view.View r3 = r2.findViewById(r3)
                r0.f41262f = r3
                r3 = 2131362826(0x7f0a040a, float:1.8345444E38)
                android.view.View r2 = r2.findViewById(r3)
                r0.f41263g = r2
                com.apple.android.music.common.activity.PlayerActivity$FlatBottomNavigationHolder$1 r2 = new com.apple.android.music.common.activity.PlayerActivity$FlatBottomNavigationHolder$1
                r2.<init>(r0, r1, r4)
                r0.f41264h = r2
                androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r1.f41241X0
                r0.observe(r1, r2)
                return
        }

        @Override // M9.e
        public final boolean a() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // M9.e
        public final void b(float r7) {
                r6 = this;
                float r0 = r6.f12331b
                float r0 = r0 * r7
                com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior r1 = r6.f41259c
                r1.f46094H0 = r0
                com.apple.android.music.common.activity.PlayerActivity r1 = r6.f41265i
                android.content.res.Resources r2 = r1.getResources()
                r3 = 2131099698(0x7f060032, float:1.7811757E38)
                int r2 = r2.getColor(r3)
                int r2 = com.apple.android.music.utils.F.f(r0, r2)
                r3 = 16842912(0x10100a0, float:2.3694006E-38)
                int[] r3 = new int[]{r3}
                r4 = 0
                int[] r4 = new int[r4]
                int[][] r3 = new int[][]{r3, r4}
                r4 = 2131100658(0x7f0603f2, float:1.7813704E38)
                int r4 = r1.getColor(r4)
                int r4 = com.apple.android.music.utils.F.f(r0, r4)
                r5 = 2131099777(0x7f060081, float:1.7811917E38)
                int r5 = r1.getColor(r5)
                int r5 = com.apple.android.music.utils.F.f(r0, r5)
                int[] r4 = new int[]{r5, r4}
                android.content.res.ColorStateList r5 = new android.content.res.ColorStateList
                r5.<init>(r3, r4)
                com.google.android.material.bottomnavigation.BottomNavigationView r3 = r6.f41260d
                if (r3 == 0) goto L52
                r3.setBackgroundColor(r2)
                r3.setItemIconTintList(r5)
                r3.setItemTextColor(r5)
            L52:
                android.view.View r3 = r6.f41261e
                if (r3 == 0) goto L59
                r3.setBackgroundColor(r2)
            L59:
                android.view.View r2 = r6.f41262f
                if (r2 == 0) goto L6f
                android.content.res.Resources r1 = r1.getResources()
                r3 = 2131100690(0x7f060412, float:1.7813769E38)
                int r1 = r1.getColor(r3)
                int r0 = com.apple.android.music.utils.F.f(r0, r1)
                r2.setBackgroundColor(r0)
            L6f:
                android.view.View r6 = r6.f41263g
                int r0 = r6.getVisibility()
                if (r0 != 0) goto L9f
                r0 = 2131364152(0x7f0a0938, float:1.8348133E38)
                android.view.View r0 = r6.findViewById(r0)
                r1 = 1065353216(0x3f800000, float:1.0)
                if (r0 == 0) goto L8d
                float r2 = r1 - r7
                int r3 = r0.getHeight()
                float r3 = (float) r3
                float r2 = r2 * r3
                r0.setTranslationY(r2)
            L8d:
                double r2 = (double) r7
                double r2 = java.lang.Math.log(r2)
                r4 = 4598175219545276416(0x3fd0000000000000, double:0.25)
                double r2 = r2 * r4
                float r7 = (float) r2
                float r7 = r7 + r1
                r0 = 0
                float r7 = java.lang.Math.max(r0, r7)
                r6.setAlpha(r7)
            L9f:
                return
        }

        @Override // M9.e
        public final void c(int r3) {
                r2 = this;
                com.apple.android.music.common.activity.PlayerActivity r2 = r2.f41265i
                android.content.res.Resources r0 = r2.getResources()
                r1 = 2131034119(0x7f050007, float:1.7678747E38)
                boolean r0 = r0.getBoolean(r1)
                if (r0 == 0) goto L5b
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 35
                if (r0 < r1) goto L5b
                r0 = 3
                if (r3 == r0) goto L32
                r0 = 4
                if (r3 == r0) goto L1c
                goto L5b
            L1c:
                java.lang.Integer r3 = r2.f41257n1
                if (r3 == 0) goto L5b
                android.view.Window r3 = r2.getWindow()
                android.view.View r3 = r3.getDecorView()
                java.lang.Integer r2 = r2.f41257n1
                int r2 = r2.intValue()
                r3.setSystemUiVisibility(r2)
                return
            L32:
                java.lang.Integer r3 = r2.f41257n1
                if (r3 != 0) goto L48
                android.view.Window r3 = r2.getWindow()
                android.view.View r3 = r3.getDecorView()
                int r3 = r3.getSystemUiVisibility()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.f41257n1 = r3
            L48:
                android.view.Window r3 = r2.getWindow()
                android.view.View r3 = r3.getDecorView()
                java.lang.Integer r2 = r2.f41257n1
                int r2 = r2.intValue()
                r2 = r2 & (-8209(0xffffffffffffdfef, float:NaN))
                r3.setSystemUiVisibility(r2)
            L5b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class StackedBottomNavigationHolder extends M9.e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.view.View f41266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.view.View f41267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.view.View f41268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f41269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.lifecycle.K<java.lang.Integer> f41270g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41271h;


        public StackedBottomNavigationHolder(com.apple.android.music.common.activity.PlayerActivity r2, android.view.View r3, com.apple.android.music.player.PlayerBottomSheetBehavior r4) {
                r1 = this;
                r1.f41271h = r2
                r1.<init>()
                r1.f41266c = r3
                r1.f12330a = r4
                r0 = 2131362152(0x7f0a0168, float:1.8344077E38)
                android.view.View r0 = r3.findViewById(r0)
                r1.f41267d = r0
                r0 = 2131363889(0x7f0a0831, float:1.83476E38)
                android.view.View r3 = r3.findViewById(r0)
                r1.f41268e = r3
                boolean r3 = com.apple.android.music.player.f1.a(r2)
                r1.f41269f = r3
                com.apple.android.music.common.activity.PlayerActivity$StackedBottomNavigationHolder$1 r3 = new com.apple.android.music.common.activity.PlayerActivity$StackedBottomNavigationHolder$1
                r3.<init>(r1, r2, r4)
                r1.f41270g = r3
                androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r2.f41241X0
                r1.observe(r2, r3)
                return
        }

        @Override // M9.e
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // M9.e
        public final void b(float r8) {
                r7 = this;
                float r0 = r7.f12331b
                float r0 = r0 * r8
                boolean r1 = r7.f41269f
                if (r1 != 0) goto L8
                goto L1f
            L8:
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r7.f12330a
                r1.getClass()
                r1 = 1132396544(0x437f0000, float:255.0)
                float r0 = r0 * r1
                int r0 = java.lang.Math.round(r0)
                r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r0 = p272n2.a.i(r1, r0)
                android.view.View r1 = r7.f41266c
                r1.setBackgroundColor(r0)
            L1f:
                android.view.View r0 = r7.f41267d
                com.apple.android.music.common.activity.PlayerActivity r7 = r7.f41271h
                r1 = -1046478848(0xffffffffc1a00000, float:-20.0)
                r2 = 1065353216(0x3f800000, float:1.0)
                r3 = 0
                if (r0 == 0) goto L52
                float r4 = r8 * r1
                double r4 = (double) r4
                double r4 = java.lang.Math.exp(r4)
                float r4 = (float) r4
                float r4 = r2 - r4
                androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r7.f41241X0
                java.lang.Object r6 = r5.getValue()
                if (r6 == 0) goto L47
                java.lang.Object r5 = r5.getValue()
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                goto L48
            L47:
                r5 = r3
            L48:
                int r6 = r0.getHeight()
                int r6 = r6 + r5
                float r5 = (float) r6
                float r4 = r4 * r5
                r0.setTranslationY(r4)
            L52:
                android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
                r0.<init>()
                r4 = 2131362151(0x7f0a0167, float:1.8344074E38)
                android.view.View r5 = r7.findViewById(r4)
                r6 = 2131362150(0x7f0a0166, float:1.8344072E38)
                if (r5 != 0) goto L67
                android.view.View r5 = r7.findViewById(r6)
            L67:
                if (r5 == 0) goto L7a
                android.view.View r4 = r7.findViewById(r4)
                if (r4 != 0) goto L73
                android.view.View r4 = r7.findViewById(r6)
            L73:
                boolean r4 = r4.getFitsSystemWindows()
                r4 = r4 ^ 1
                goto L7b
            L7a:
                r4 = r3
            L7b:
                if (r4 == 0) goto L82
                boolean r4 = com.apple.android.music.player.f1.a(r7)
                goto L83
            L82:
                r4 = r3
            L83:
                if (r4 == 0) goto La9
                java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
                r5 = 1084227584(0x40a00000, float:5.0)
                float r6 = r8 - r2
                float r6 = r6 * r5
                double r5 = (double) r6
                double r5 = java.lang.Math.exp(r5)
                float r5 = (float) r5
                java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
                java.lang.Object r4 = r0.evaluate(r5, r4, r6)
                java.lang.Integer r4 = (java.lang.Integer) r4
                int r4 = r4.intValue()
                android.view.Window r5 = r7.getWindow()
                r5.setStatusBarColor(r4)
            La9:
                android.view.Window r4 = r7.getWindow()
                android.view.View r4 = r4.getDecorView()
                int r4 = r4.getSystemUiVisibility()
                r4 = r4 & 514(0x202, float:7.2E-43)
                if (r4 == 0) goto Le8
                r4 = 2131099698(0x7f060032, float:1.7811757E38)
                int r4 = r7.getColor(r4)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                float r8 = r8 * r1
                double r5 = (double) r8
                double r5 = java.lang.Math.exp(r5)
                float r8 = (float) r5
                float r2 = r2 - r8
                r8 = 1065319662(0x3f7f7cee, float:0.998)
                float r8 = java.lang.Math.min(r2, r8)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
                java.lang.Object r8 = r0.evaluate(r8, r4, r1)
                java.lang.Integer r8 = (java.lang.Integer) r8
                int r8 = r8.intValue()
                android.view.Window r7 = r7.getWindow()
                r7.setNavigationBarColor(r8)
            Le8:
                return
        }

        @Override // M9.e
        public final void c(int r3) {
                r2 = this;
                com.apple.android.music.common.activity.PlayerActivity r2 = r2.f41271h
                android.content.res.Resources r0 = r2.getResources()
                r1 = 2131034119(0x7f050007, float:1.7678747E38)
                boolean r0 = r0.getBoolean(r1)
                if (r0 == 0) goto L55
                r0 = 3
                if (r3 == r0) goto L2c
                r0 = 4
                if (r3 == r0) goto L16
                goto L55
            L16:
                java.lang.Integer r3 = r2.f41257n1
                if (r3 == 0) goto L55
                android.view.Window r3 = r2.getWindow()
                android.view.View r3 = r3.getDecorView()
                java.lang.Integer r2 = r2.f41257n1
                int r2 = r2.intValue()
                r3.setSystemUiVisibility(r2)
                return
            L2c:
                java.lang.Integer r3 = r2.f41257n1
                if (r3 != 0) goto L42
                android.view.Window r3 = r2.getWindow()
                android.view.View r3 = r3.getDecorView()
                int r3 = r3.getSystemUiVisibility()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.f41257n1 = r3
            L42:
                android.view.Window r3 = r2.getWindow()
                android.view.View r3 = r3.getDecorView()
                java.lang.Integer r2 = r2.f41257n1
                int r2 = r2.intValue()
                r2 = r2 & (-8209(0xffffffffffffdfef, float:NaN))
                r3.setSystemUiVisibility(r2)
            L55:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41272a = null;

        static {
                com.apple.android.music.common.activity.PlayerActivity$m[] r0 = com.apple.android.music.common.activity.PlayerActivity.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.activity.PlayerActivity.b.f41272a = r0
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.SHOW_MINI_PLAYER     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.common.activity.PlayerActivity.b.f41272a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.common.activity.PlayerActivity.b.f41272a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.EXPAND_PLAYER     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.common.activity.PlayerActivity.b.f41272a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41273a;

        public c(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41273a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.common.activity.PlayerActivity r1 = r1.f41273a
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r1.f41243Z0
                if (r0 == 0) goto Ld
                Kh.b$a r1 = r1.f41244a1
                com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.m.EXPAND_PLAYER
                r1.c(r0)
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements androidx.lifecycle.InterfaceC2910h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41274a;

        public d(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41274a = r1
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onDestroy(androidx.lifecycle.C r1) {
                r0 = this;
                androidx.lifecycle.u r1 = r1.getLifecycle()
                r1.d(r0)
                com.apple.android.music.common.activity.PlayerActivity r0 = r0.f41274a
                r1 = 0
                r0.f41253j1 = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41275a;

        public e(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41275a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements Dh.e<com.apple.android.music.common.activity.PlayerActivity.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41276a;

        public f(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41276a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.common.activity.PlayerActivity.m r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.music.common.activity.PlayerActivity$m r1 = (com.apple.android.music.common.activity.PlayerActivity.m) r1
                com.apple.android.music.common.activity.PlayerActivity r0 = r0.f41276a
                r0.i1(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends com.google.android.material.appbar.AppBarLayout.Behavior {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41277L;

        public g(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.f41277L = r1
                r0.<init>()
                return
        }

        @Override // Ye.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.MotionEvent r5) {
                r2 = this;
                com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
                com.apple.android.music.common.activity.PlayerActivity r0 = r2.f41277L
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r0.f41243Z0
                if (r0 == 0) goto L11
                int r0 = r0.f54409n0
                r1 = 3
                if (r0 != r1) goto L11
                com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                r2 = 0
                return r2
            L11:
                com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                boolean r2 = super.l(r3, r4, r5)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41278a;

        public h(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41278a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.common.activity.PlayerActivity r1 = r1.f41278a
                android.content.Intent r0 = r1.getIntent()
                com.apple.android.music.common.activity.PlayerActivity.Y0(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Intent f41279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41280b;

        public i(com.apple.android.music.common.activity.PlayerActivity r1, android.content.Intent r2) {
                r0 = this;
                r0.<init>()
                r0.f41280b = r1
                r0.f41279a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.common.activity.PlayerActivity r0 = r1.f41280b
                android.content.Intent r1 = r1.f41279a
                com.apple.android.music.common.activity.PlayerActivity.Y0(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements androidx.lifecycle.InterfaceC2910h {
        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onDestroy(androidx.lifecycle.C r1) {
                r0 = this;
                androidx.lifecycle.u r1 = r1.getLifecycle()
                r1.d(r0)
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onResume(androidx.lifecycle.C r1) {
                r0 = this;
                androidx.lifecycle.u r1 = r1.getLifecycle()
                r1.d(r0)
                com.apple.android.music.pushnotifications.PushNotificationsHandler.showPendingDialogs()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements J4.C1483x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41281a;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity.k f41282a;

            public a(com.apple.android.music.common.activity.PlayerActivity.k r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41282a = r1
                    return
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View r3) {
                    r2 = this;
                    r3 = 1
                    com.apple.android.music.common.activity.PlayerActivity$k r2 = r2.f41282a
                    com.apple.android.music.common.activity.PlayerActivity r2 = r2.f41281a
                    com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                    boolean[] r0 = new boolean[r3]
                    r1 = 0
                    r0[r1] = r3
                    r2.c1(r0)
                    com.apple.android.music.player.fragment.PlayerMainFragment r3 = r2.Z0()
                    androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment$l> r3 = r3.f46642X
                    java.lang.Object r3 = r3.getValue()
                    com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
                    if (r3 == r0) goto L27
                    com.apple.android.music.player.fragment.PlayerMainFragment r2 = r2.Z0()
                    if (r2 == 0) goto L27
                    r3 = 0
                    r2.s1(r0, r3)
                L27:
                    W7.d.a()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements android.view.View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity.k f41283a;

            public b(com.apple.android.music.common.activity.PlayerActivity.k r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41283a = r1
                    return
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View r3) {
                    r2 = this;
                    r3 = 1
                    com.apple.android.music.common.activity.PlayerActivity$k r2 = r2.f41283a
                    com.apple.android.music.common.activity.PlayerActivity r2 = r2.f41281a
                    com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                    boolean[] r0 = new boolean[r3]
                    r1 = 0
                    r0[r1] = r3
                    r2.c1(r0)
                    com.apple.android.music.player.fragment.PlayerMainFragment r3 = r2.Z0()
                    androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment$l> r3 = r3.f46642X
                    java.lang.Object r3 = r3.getValue()
                    com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
                    if (r3 == r0) goto L27
                    com.apple.android.music.player.fragment.PlayerMainFragment r2 = r2.Z0()
                    if (r2 == 0) goto L27
                    r3 = 0
                    r2.s1(r0, r3)
                L27:
                    W7.d.a()
                    return
            }
        }

        public k(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41281a = r1
                return
        }

        @Override // J4.B.a
        public final Zf.q<J4.v4> i(J4.B r4, J4.r4 r5, android.os.Bundle r6) {
                r3 = this;
                java.lang.String r0 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
                java.lang.String r5 = r5.f8990b
                boolean r0 = r0.equals(r5)
                com.apple.android.music.common.activity.PlayerActivity r1 = r3.f41281a
                if (r0 == 0) goto L54
                java.lang.String r4 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_TYPE"
                int r4 = r6.getInt(r4)
                java.lang.String r5 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_CONTAINER_TYPE"
                int r5 = r6.getInt(r5)
                java.lang.String r0 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE"
                int r0 = r6.getInt(r0)
                r2 = 2
                if (r0 != r2) goto La6
                r0 = 6
                if (r5 == r0) goto La6
                java.lang.String r0 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_ITEM_TYPE"
                int r6 = r6.getInt(r0)
                int r5 = com.apple.android.music.playback.queue.UtilsKt.convertTypesForQueueItemsAdded(r5, r6)
                r6 = 3
                if (r4 == r6) goto L45
                r6 = 10
                if (r4 == r6) goto L36
                goto La6
            L36:
                android.view.View r4 = r1.y0()
                W7.d$c r6 = W7.d.c.ADDED_TO_QUEUE
                com.apple.android.music.common.activity.PlayerActivity$k$a r0 = new com.apple.android.music.common.activity.PlayerActivity$k$a
                r0.<init>(r3)
                W7.d.e(r4, r5, r6, r0)
                goto La6
            L45:
                android.view.View r4 = r1.y0()
                W7.d$c r6 = W7.d.c.PLAY_NEXT
                com.apple.android.music.common.activity.PlayerActivity$k$b r0 = new com.apple.android.music.common.activity.PlayerActivity$k$b
                r0.<init>(r3)
                W7.d.e(r4, r5, r6, r0)
                goto La6
            L54:
                java.lang.String r3 = "com.apple.android.music.playback.event.EVENT_OVERWRITE_CAST_REMOTE_QUEUE"
                boolean r3 = r3.equals(r5)
                if (r3 == 0) goto L68
                com.apple.android.music.common.activity.PlayerActivity$m r3 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                G8.p r3 = new G8.p
                r5 = 4
                r3.<init>(r4, r5)
                r1.H0(r3)
                goto La6
            L68:
                java.lang.String r3 = "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"
                boolean r3 = r3.equals(r5)
                if (r3 == 0) goto La6
                java.lang.String r3 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
                android.os.Parcelable r3 = r6.getParcelable(r3)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
                java.lang.String r4 = "com.apple.android.music.playback.event.EXTRA_QUEUE_REPLACE_REMAINING_COUNT"
                int r4 = r6.getInt(r4)
                if (r3 == 0) goto La6
                com.apple.android.music.commerce.fragments.b r5 = r1.f41253j1
                com.apple.android.music.common.activity.PlayerActivity$d r6 = r1.f41254k1
                if (r5 == 0) goto L92
                androidx.lifecycle.u r5 = r5.getLifecycle()
                r5.d(r6)
                com.apple.android.music.commerce.fragments.b r5 = r1.f41253j1
                r5.dismissAllowingStateLoss()
            L92:
                com.apple.android.music.playback.model.PlaybackQueueReplaceException r5 = new com.apple.android.music.playback.model.PlaybackQueueReplaceException
                r5.<init>(r3, r4)
                com.apple.android.music.commerce.fragments.b r3 = com.apple.android.music.player.L0.S(r1, r5)
                r1.f41253j1 = r3
                if (r3 == 0) goto La6
                androidx.lifecycle.u r3 = r3.getLifecycle()
                r3.a(r6)
            La6:
                r3 = 0
                Zf.o r3 = F9.i.e(r3)
                return r3
        }

        @Override // J4.B.a
        public final void u(J4.B r2, android.os.Bundle r3) {
                r1 = this;
                com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                java.lang.String r2 = "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"
                boolean r0 = r3.containsKey(r2)
                if (r0 == 0) goto L19
                boolean r2 = r3.getBoolean(r2)
                N5.T r3 = new N5.T
                r0 = 5
                r3.<init>(r1, r0)
                com.apple.android.music.common.activity.PlayerActivity r1 = r1.f41281a
                r1.M0(r3, r2)
            L19:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41285b;

        public l(com.apple.android.music.common.activity.PlayerActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41285b = r1
                return
        }

        public final void i() {
                r3 = this;
                com.apple.android.music.common.activity.PlayerActivity r0 = r3.f41285b
                boolean r1 = r0.f41255l1
                if (r1 == 0) goto L7e
                boolean r3 = r3.f41284a
                if (r3 == 0) goto L7e
                r3 = 0
                r0.f41255l1 = r3
                androidx.fragment.app.H r3 = r0.M()
                r1 = 2131364037(0x7f0a08c5, float:1.83479E38)
                androidx.fragment.app.o r3 = r3.D(r1)
                boolean r1 = r3 instanceof com.apple.android.music.player.fragment.PlayerMainFragment
                if (r1 == 0) goto L52
                com.apple.android.music.player.fragment.PlayerMainFragment r3 = (com.apple.android.music.player.fragment.PlayerMainFragment) r3
                boolean r1 = r3.n1()
                if (r1 != 0) goto L48
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r3.f46649c
                if (r1 == 0) goto L2b
                int r1 = r1.f54409n0
                goto L2c
            L2b:
                r1 = -1
            L2c:
                r2 = 1
                if (r1 != r2) goto L30
                goto L48
            L30:
                q8.Z4 r1 = r3.f46651d
                q8.V9 r1 = r1.f71690a0
                com.apple.android.music.player.NowPlayingContentView r1 = r1.f71367k0
                android.view.TextureView r1 = r1.getVideoDisplay()
                android.graphics.SurfaceTexture r1 = r1.getSurfaceTexture()
                if (r1 == 0) goto L46
                android.view.Surface r2 = new android.view.Surface
                r2.<init>(r1)
                goto L4c
            L46:
                r2 = 0
                goto L4c
            L48:
                android.view.Surface r2 = r3.k1()
            L4c:
                if (r2 == 0) goto L5f
                r3.u1(r2)
                goto L5f
            L52:
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                java.util.Objects.toString(r3)
                java.lang.ClassCastException r3 = new java.lang.ClassCastException
                r3.<init>()
                r3.fillInStackTrace()
            L5f:
                android.content.Intent r3 = new android.content.Intent
                java.lang.Class<com.apple.android.music.player2.FullScreenVideoActivity> r1 = com.apple.android.music.player2.FullScreenVideoActivity.class
                r3.<init>(r0, r1)
                java.lang.String r1 = "startEnterTransition"
                r2 = 2130771980(0x7f01000c, float:1.7147065E38)
                r3.putExtra(r1, r2)
                java.lang.String r1 = "startExitTransition"
                r2 = 2130771981(0x7f01000d, float:1.7147068E38)
                r3.putExtra(r1, r2)
                int r1 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                r1 = 2131362822(0x7f0a0406, float:1.8345435E38)
                r0.startActivityForResult(r3, r1)
            L7e:
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r7, z3.F.b r8) {
                r6 = this;
                r0 = 4
                r1 = 5
                r2 = 1
                int[] r0 = new int[]{r0, r1, r2}
                z3.q r8 = r8.f86462a
                boolean r8 = r8.a(r0)
                if (r8 == 0) goto L6b
                z3.w r8 = r7.c()
                r0 = 0
                if (r8 == 0) goto L18
                r8 = r2
                goto L19
            L18:
                r8 = r0
            L19:
                int r1 = r7.getPlaybackState()
                com.apple.android.music.common.activity.PlayerActivity r3 = r6.f41285b
                if (r8 != 0) goto L2d
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r4 = r3.f41243Z0
                if (r4 == 0) goto L3c
                Kh.b$a r4 = r3.f41244a1
                com.apple.android.music.common.activity.PlayerActivity$m r5 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
                r4.c(r5)
                goto L3c
            L2d:
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r4 = r3.f41243Z0
                if (r4 == 0) goto L3c
                boolean r4 = r3.f41250g1
                if (r4 != 0) goto L3c
                Kh.b$a r4 = r3.f41244a1
                com.apple.android.music.common.activity.PlayerActivity$m r5 = com.apple.android.music.common.activity.PlayerActivity.m.SHOW_MINI_PLAYER
                r4.c(r5)
            L3c:
                if (r8 == 0) goto L56
                z3.W r8 = r7.O()
                int r8 = r8.f86692a
                if (r8 == 0) goto L4f
                z3.W r8 = r7.O()
                int r8 = r8.f86693b
                if (r8 == 0) goto L4f
                goto L50
            L4f:
                r2 = r0
            L50:
                r6.f41284a = r2
                r6.i()
                goto L58
            L56:
                r6.f41284a = r0
            L58:
                boolean r6 = r7.getPlayWhenReady()
                int r6 = com.apple.android.music.player.f1.b(r1, r6)
                com.apple.android.music.viewmodel.PlayerActivityViewModel r7 = r3.f41256m1
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r8 = 40
                r7.setAttributeValue(r8, r6)
            L6b:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r5) {
                r4 = this;
                com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
                com.apple.android.music.common.activity.PlayerActivity r0 = r4.f41285b
                boolean r1 = r0.f41255l1
                r4.i()
                android.os.Bundle r4 = r5.f87167J
                if (r4 == 0) goto L35
                java.lang.String r1 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
                r4.getString(r1)
                r0.getClass()
                java.lang.String r4 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
                android.os.Bundle r5 = r5.f87167J
                java.lang.String r4 = r5.getString(r4)
                java.lang.String r1 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                long r1 = r5.getLong(r1)
                com.apple.android.music.viewmodel.PlayerActivityViewModel r5 = r0.f41256m1
                r3 = 41
                r5.setAttributeValue(r3, r4)
                com.apple.android.music.viewmodel.PlayerActivityViewModel r4 = r0.f41256m1
                java.lang.Long r5 = java.lang.Long.valueOf(r1)
                r0 = 39
                r4.setAttributeValue(r0, r5)
            L35:
                return
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D r3) {
                r2 = this;
                java.lang.String r0 = r3.getMessage()
                java.lang.String r1 = "com.apple.android.music.playback.event.PLAYBACK_ERROR"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L4d
                java.lang.Throwable r3 = r3.getCause()     // Catch: java.lang.Exception -> L4b
                com.apple.android.music.playback.model.MediaPlayerException r3 = (com.apple.android.music.playback.model.MediaPlayerException) r3     // Catch: java.lang.Exception -> L4b
                if (r3 == 0) goto L4d
                com.apple.android.music.common.activity.PlayerActivity r2 = r2.f41285b     // Catch: java.lang.Exception -> L4b
                r2.f1(r3)     // Catch: java.lang.Exception -> L4b
                java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L4b
                r2.<init>()     // Catch: java.lang.Exception -> L4b
                java.lang.String r0 = com.apple.android.music.utils.B0.t(r3)     // Catch: java.lang.Exception -> L4b
                r2.add(r0)     // Catch: java.lang.Exception -> L4b
                java.lang.Throwable r0 = r3.getCause()     // Catch: java.lang.Exception -> L4b
                if (r0 == 0) goto L45
                java.lang.Throwable r0 = r3.getCause()     // Catch: java.lang.Exception -> L4b
                java.lang.String r0 = com.apple.android.music.utils.B0.s(r0)     // Catch: java.lang.Exception -> L4b
                r2.add(r0)     // Catch: java.lang.Exception -> L4b
                java.lang.Throwable r3 = r3.getCause()     // Catch: java.lang.Exception -> L4b
                java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Exception -> L4b
                java.lang.String r3 = r3.getCanonicalName()     // Catch: java.lang.Exception -> L4b
                r2.add(r3)     // Catch: java.lang.Exception -> L4b
            L45:
                com.apple.android.music.common.activity.PlayerActivity$m r3 = com.apple.android.music.common.activity.PlayerActivity.f41235p1     // Catch: java.lang.Exception -> L4b
                p202ja.C5143u0.m(r2)     // Catch: java.lang.Exception -> L4b
                return
            L4b:
                com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
            L4d:
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r2) {
                r1 = this;
                com.apple.android.music.common.activity.PlayerActivity r0 = r1.f41285b
                J4.x r0 = r0.getMediaBrowser()
                if (r0 == 0) goto L1e
                z3.w r0 = r0.c()
                if (r0 == 0) goto L1e
                int r0 = r2.f86692a
                if (r0 == 0) goto L18
                int r2 = r2.f86693b
                if (r2 == 0) goto L18
                r2 = 1
                goto L19
            L18:
                r2 = 0
            L19:
                r1.f41284a = r2
                r1.i()
            L1e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum m extends java.lang.Enum<com.apple.android.music.common.activity.PlayerActivity.m> {
        private static final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity.m[] $VALUES = null;
        public static final com.apple.android.music.common.activity.PlayerActivity.m COLLAPSE_PLAYER = null;
        public static final com.apple.android.music.common.activity.PlayerActivity.m EXPAND_PLAYER = null;
        public static final com.apple.android.music.common.activity.PlayerActivity.m HIDE_PLAYER = null;
        public static final com.apple.android.music.common.activity.PlayerActivity.m SHOW_MINI_PLAYER = null;

        static {
                com.apple.android.music.common.activity.PlayerActivity$m r0 = new com.apple.android.music.common.activity.PlayerActivity$m
                java.lang.String r1 = "SHOW_MINI_PLAYER"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.activity.PlayerActivity.m.SHOW_MINI_PLAYER = r0
                com.apple.android.music.common.activity.PlayerActivity$m r1 = new com.apple.android.music.common.activity.PlayerActivity$m
                java.lang.String r2 = "HIDE_PLAYER"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER = r1
                com.apple.android.music.common.activity.PlayerActivity$m r2 = new com.apple.android.music.common.activity.PlayerActivity$m
                java.lang.String r3 = "EXPAND_PLAYER"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.common.activity.PlayerActivity.m.EXPAND_PLAYER = r2
                com.apple.android.music.common.activity.PlayerActivity$m r3 = new com.apple.android.music.common.activity.PlayerActivity$m
                java.lang.String r4 = "COLLAPSE_PLAYER"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER = r3
                com.apple.android.music.common.activity.PlayerActivity$m[] r0 = new com.apple.android.music.common.activity.PlayerActivity.m[]{r0, r1, r2, r3}
                com.apple.android.music.common.activity.PlayerActivity.m.$VALUES = r0
                return
        }

        public m() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.activity.PlayerActivity.m valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.activity.PlayerActivity$m> r0 = com.apple.android.music.common.activity.PlayerActivity.m.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.activity.PlayerActivity$m r1 = (com.apple.android.music.common.activity.PlayerActivity.m) r1
                return r1
        }

        public static com.apple.android.music.common.activity.PlayerActivity.m[] values() {
                com.apple.android.music.common.activity.PlayerActivity$m[] r0 = com.apple.android.music.common.activity.PlayerActivity.m.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.activity.PlayerActivity$m[] r0 = (com.apple.android.music.common.activity.PlayerActivity.m[]) r0
                return r0
        }
    }

    public PlayerActivity() {
            r6 = this;
            r6.<init>()
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r6.f41240W0 = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r6.f41241X0 = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r6.f41242Y0 = r0
            Ah.a r0 = new Ah.a
            r0.<init>()
            r6.f41246c1 = r0
            com.apple.android.music.common.activity.PlayerActivity$c r0 = new com.apple.android.music.common.activity.PlayerActivity$c
            r0.<init>(r6)
            r6.f41252i1 = r0
            com.apple.android.music.common.activity.PlayerActivity$d r0 = new com.apple.android.music.common.activity.PlayerActivity$d
            r0.<init>(r6)
            r6.f41254k1 = r0
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 7
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2, r3, r4, r5}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            r6.f41258o1 = r0
            return
    }

    public static void Y0(com.apple.android.music.common.activity.PlayerActivity r8, android.content.Intent r9) {
            if (r9 == 0) goto L3
            goto L7
        L3:
            android.content.Intent r9 = r8.getIntent()
        L7:
            r8.getClass()
            r0 = 0
            if (r9 == 0) goto L21
            java.lang.String r1 = com.apple.android.music.utils.G.f51109f
            boolean r2 = r9.hasExtra(r1)
            if (r2 == 0) goto L21
            android.os.Bundle r2 = r9.getExtras()
            java.io.Serializable r1 = r2.getSerializable(r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            r6 = r1
            goto L22
        L21:
            r6 = r0
        L22:
            if (r6 == 0) goto L65
            java.lang.String r1 = com.apple.android.music.utils.G.f51109f
            r9.removeExtra(r1)
            java.lang.String r1 = "page_type"
            java.lang.String r1 = r9.getStringExtra(r1)
            java.lang.String r2 = "*/lyrics/*"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L65
            java.lang.String r1 = com.apple.android.music.utils.G.w
            java.lang.String r4 = r9.getStringExtra(r1)
            J4.x r5 = r8.getMediaBrowser()
            java.lang.String r9 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r5, r9)
            r6.getId()
            r6.getTitle()
            androidx.lifecycle.x r9 = E.a.g(r8)
            com.apple.android.music.utils.o0 r2 = new com.apple.android.music.utils.o0
            r7 = 0
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            Nj.J0 r8 = Nj.C1699g.c(r9, r0, r0, r2, r8)
            I.f1 r9 = new I.f1
            r0 = 3
            r9.<init>(r0)
            r8.G(r9)
        L65:
            return
    }

    public static int b1(int r4) {
            int r4 = java.lang.Math.abs(r4)
            int r0 = r4 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r4 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r4 >> 8
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = r4 & 255(0xff, float:3.57E-43)
            if (r0 == 0) goto L17
            r3 = 8
            goto L19
        L17:
            r0 = 0
            r3 = r0
        L19:
            if (r1 == 0) goto L1f
            int r1 = r1 << r3
            r0 = r0 | r1
            int r3 = r3 + 8
        L1f:
            if (r2 == 0) goto L26
            int r1 = r2 << r3
            r0 = r0 | r1
            int r3 = r3 + 8
        L26:
            if (r4 == 0) goto L2b
            int r4 = r4 << r3
            r4 = r4 | r0
            return r4
        L2b:
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void E0() {
            r3 = this;
            android.view.View r0 = r3.y0()
            if (r0 == 0) goto L15
            android.view.View r0 = r3.y0()
            J4.N0 r1 = new J4.N0
            r2 = 7
            r1.<init>(r3, r2)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.E.d.m(r0, r1)
        L15:
            r0 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            android.view.View r0 = r3.findViewById(r0)
            com.google.android.material.appbar.AppBarLayout r0 = (com.google.android.material.appbar.AppBarLayout) r0
            if (r0 == 0) goto L36
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r1 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r1 == 0) goto L36
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            com.apple.android.music.common.activity.PlayerActivity$g r1 = new com.apple.android.music.common.activity.PlayerActivity$g
            r1.<init>(r3)
            r0.b(r1)
        L36:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void L0() {
            r4 = this;
            super.L0()
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r4.getDefaultViewModelProviderFactory()
            s3.a r2 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r1, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L30
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            r4.f41256m1 = r0
            return
        L30:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r0)
            throw r4
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final boolean W0(boolean r2) {
            r1 = this;
            boolean r2 = super.W0(r2)
            if (r2 == 0) goto L3a
            androidx.fragment.app.H r1 = r1.M()
            r0 = 2131364037(0x7f0a08c5, float:1.83479E38)
            androidx.fragment.app.o r1 = r1.D(r0)
            boolean r0 = r1 instanceof com.apple.android.music.player.fragment.PlayerMainFragment
            if (r0 == 0) goto L2f
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = (com.apple.android.music.player.fragment.PlayerMainFragment) r1
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L3a
            androidx.fragment.app.o r1 = r1.m1()
            boolean r0 = r1 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r0 == 0) goto L3a
            com.apple.android.music.player.fragment.m r1 = (com.apple.android.music.player.fragment.AbstractC3918m) r1
            boolean r0 = com.apple.android.music.player.mediarouter.cast.ChromecastHelper.isChromecastEnabled()
            r1.I1(r0)
            return r2
        L2f:
            java.util.Objects.toString(r1)
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            r1.fillInStackTrace()
        L3a:
            return r2
    }

    public final com.apple.android.music.player.fragment.PlayerMainFragment Z0() {
            r4 = this;
            boolean r0 = r4.isFinishing()
            r1 = 0
            if (r0 == 0) goto L11
            androidx.fragment.app.H r0 = r4.M()
            boolean r0 = r0.Q()
            if (r0 != 0) goto L4a
        L11:
            androidx.fragment.app.H r4 = r4.M()
            boolean r0 = r4.f30874I
            if (r0 != 0) goto L4a
            r0 = 2131364037(0x7f0a08c5, float:1.83479E38)
            androidx.fragment.app.o r2 = r4.D(r0)
            com.apple.android.music.player.fragment.PlayerMainFragment r2 = (com.apple.android.music.player.fragment.PlayerMainFragment) r2
            if (r2 != 0) goto L34
            java.lang.String r2 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.player.fragment.PlayerMainFragment r3 = new com.apple.android.music.player.fragment.PlayerMainFragment
            r3.<init>()
            r3.setArguments(r2)
            r2 = r3
        L34:
            boolean r3 = r2.isAdded()
            if (r3 != 0) goto L49
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r4)
            r3.e(r0, r2, r1)
            r0 = 1
            r3.h(r0)
            r4.B()
        L49:
            return r2
        L4a:
            return r1
    }

    public final boolean a1(boolean... r5) {
            r4 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r4.f41243Z0
            r1 = 0
            if (r0 == 0) goto L20
            r0.K(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r4.f41243Z0
            int r2 = r0.f54409n0
            int r3 = r5.length
            if (r3 <= 0) goto L14
            boolean r5 = r5[r1]
            if (r5 == 0) goto L14
            goto L17
        L14:
            r5 = 3
            if (r2 != r5) goto L1d
        L17:
            r4 = 4
            r0.M(r4)
            r4 = 1
            return r4
        L1d:
            r4.g1()
        L20:
            return r1
    }

    public final void c1(boolean... r5) {
            r4 = this;
            r0 = 0
            r4.f41250g1 = r0
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r1 = r4.f41243Z0
            if (r1 == 0) goto L23
            r1.K(r0)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r1 = r4.f41243Z0
            int r2 = r1.f54409n0
            int r3 = r5.length
            if (r3 <= 0) goto L16
            boolean r5 = r5[r0]
            if (r5 == 0) goto L16
            goto L1c
        L16:
            r5 = 4
            if (r2 == r5) goto L1c
            r5 = 2
            if (r2 != r5) goto L20
        L1c:
            r5 = 3
            r1.M(r5)
        L20:
            r4.g1()
        L23:
            return
    }

    public final N8.e d1() {
            r2 = this;
            androidx.fragment.app.H r0 = r2.M()
            r1 = 2131364037(0x7f0a08c5, float:1.83479E38)
            androidx.fragment.app.o r0 = r0.D(r1)
            com.apple.android.music.player.fragment.PlayerMainFragment r0 = (com.apple.android.music.player.fragment.PlayerMainFragment) r0
            if (r0 == 0) goto L29
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r2 = r2.f41243Z0
            if (r2 == 0) goto L29
            int r2 = r2.f54409n0
            r1 = 3
            if (r2 != r1) goto L29
            androidx.fragment.app.o r2 = r0.m1()
            if (r2 == 0) goto L29
            boolean r0 = r2 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r0 == 0) goto L29
            com.apple.android.music.player.fragment.m r2 = (com.apple.android.music.player.fragment.AbstractC3918m) r2
            N8.e r2 = r2.q1()
            return r2
        L29:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public boolean e0() {
            r3 = this;
            r3.toString()
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r3.f41243Z0
            r1 = 0
            if (r0 == 0) goto Lf
            int r0 = r0.f54409n0
            r2 = 5
            if (r0 != r2) goto Lf
            r0 = r1
            goto L15
        Lf:
            boolean[] r0 = new boolean[r1]
            boolean r0 = r3.a1(r0)
        L15:
            if (r0 != 0) goto L1b
            super.e0()
            return r1
        L1b:
            r3 = 1
            return r3
    }

    public final android.widget.FrameLayout e1() {
            r1 = this;
            android.widget.FrameLayout r0 = r1.f41247d1
            if (r0 != 0) goto Lf
            r0 = 2131364037(0x7f0a08c5, float:1.83479E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r1.f41247d1 = r0
        Lf:
            android.widget.FrameLayout r1 = r1.f41247d1
            return r1
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void f0() {
            r1 = this;
            r0 = 0
            r1.o0(r0)
            return
    }

    public final void f1(com.apple.android.music.playback.model.MediaPlayerException r9) {
            r8 = this;
            r9.getType()
            java.lang.Throwable r0 = r9.getCause()
            java.util.Objects.toString(r0)
            int r0 = r9.getType()
            r1 = 2132019280(0x7f140850, float:1.967689E38)
            r2 = 2132019281(0x7f140851, float:1.9676892E38)
            r3 = 1
            r4 = 0
            if (r0 == r3) goto L33a
            r5 = 2
            if (r0 == r5) goto L28d
            r6 = 3
            if (r0 == r6) goto Lfa
            r5 = 5
            if (r0 == r5) goto Lc6
            r3 = 6
            if (r0 == r3) goto L6f
            r3 = 8
            if (r0 == r3) goto L54
            r3 = 14
            if (r0 == r3) goto L2e
            goto L379
        L2e:
            java.lang.Throwable r9 = r9.getCause()
            boolean r9 = r9 instanceof com.apple.android.music.playback.util.FailedActionException
            if (r9 == 0) goto L379
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            java.lang.String r0 = r8.getString(r2)
            r9.f40223a = r0
            java.lang.String r0 = r8.getString(r1)
            r9.f40224b = r0
            r8.l0(r9)
            p202ja.C5143u0.m(r4)
            r9 = 0
            boolean[] r9 = new boolean[r9]
            r8.a1(r9)
            return
        L54:
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            r0 = 2132018263(0x7f140457, float:1.9674828E38)
            java.lang.String r0 = r8.getString(r0)
            r9.f40223a = r0
            r0 = 2132018257(0x7f140451, float:1.9674816E38)
            java.lang.String r0 = r8.getString(r0)
            r9.f40224b = r0
            r8.l0(r9)
            return
        L6f:
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r0 = r0.h(r8)
            if (r0 == 0) goto La8
            java.util.Map r0 = r9.getExtraParams()
            if (r0 == 0) goto L94
            java.util.Map r9 = r9.getExtraParams()
            java.lang.String r0 = "itemId"
            java.lang.Object r9 = r9.get(r0)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r0 = "adamId"
            java.util.HashMap r9 = J3.B.b(r0, r9)
            goto L95
        L94:
            r9 = r4
        L95:
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            java.lang.String r1 = "korAgeVerificationUrl"
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.f51143c = r1
            r0.f51142b = r1
            r0.f51144d = r9
            r8.q0(r0)
            goto Lc2
        La8:
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            r0 = 2132018264(0x7f140458, float:1.967483E38)
            java.lang.String r0 = r8.getString(r0)
            r9.f40223a = r0
            r0 = 2132018258(0x7f140452, float:1.9674818E38)
            java.lang.String r0 = r8.getString(r0)
            r9.f40224b = r0
            r8.l0(r9)
        Lc2:
            p202ja.C5143u0.m(r4)
            return
        Lc6:
            java.lang.Throwable r9 = r9.getCause()
            com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException r9 = (com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException) r9
            java.lang.String r0 = r9.getMessage()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r3 = r8.getString(r3)
            r2.<init>(r3, r4)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r1, r2)
            r2 = 2132017910(0x7f1402f6, float:1.9674112E38)
            java.lang.String r2 = r8.getString(r2)
            r1.f40223a = r2
            r1.f40224b = r0
            r8.l0(r1)
            p080dc.c.c(r9)
            p202ja.C5143u0.m(r4)
            return
        Lfa:
            java.lang.Throwable r0 = r9.getCause()
            boolean r0 = r0 instanceof com.apple.android.music.playback.model.EmptyPlaybackQueueException
            if (r0 == 0) goto L118
            boolean r0 = p202ja.L0.d()
            if (r0 != 0) goto L118
            com.apple.android.music.utils.i r9 = com.apple.android.music.utils.C4153i.f51285a
            com.apple.android.music.utils.i$b r9 = com.apple.android.music.utils.C4153i.b.PLAY
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            r0.getClass()
            com.apple.android.music.utils.C4153i.D(r8, r9)
            p202ja.C5143u0.m(r4)
            return
        L118:
            java.lang.Throwable r0 = r9.getCause()
            boolean r0 = r0 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            if (r0 == 0) goto L14a
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            p144gc.d.e(r8)
            p202ja.C5143u0.a()
            boolean r0 = p144gc.d.f(r8)
            if (r0 != 0) goto L13a
            int r9 = r9.getType()
            p144gc.d.j(r8, r9, r4)
        L13a:
            boolean r9 = p144gc.d.e(r8)
            if (r9 == 0) goto L379
            boolean r9 = p202ja.C5143u0.a()
            if (r9 != 0) goto L379
            p144gc.d.k(r8)
            return
        L14a:
            java.lang.Throwable r0 = r9.getCause()
            boolean r0 = r0 instanceof com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException
            if (r0 == 0) goto L19a
            java.lang.Throwable r0 = r9.getCause()
            com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException r0 = (com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException) r0
            int r0 = r0.getReason()
            if (r0 != r3) goto L16d
            W7.d$c r9 = W7.d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS
            android.view.View r0 = r8.y0()
            com.apple.android.music.common.activity.K r1 = new com.apple.android.music.common.activity.K
            r1.<init>(r8)
            W7.d.f(r0, r9, r1)
            goto L196
        L16d:
            java.lang.Throwable r9 = r9.getCause()
            com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException r9 = (com.apple.android.music.player.mediarouter.cast.CastPlaybackNotSupportedException) r9
            int r9 = r9.getReason()
            if (r9 != r5) goto L188
            W7.d$c r9 = W7.d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO
            android.view.View r0 = r8.y0()
            com.apple.android.music.common.activity.K r1 = new com.apple.android.music.common.activity.K
            r1.<init>(r8)
            W7.d.f(r0, r9, r1)
            goto L196
        L188:
            W7.d$c r9 = W7.d.c.CHROMECAST_ON_CANT_PLAY_GENERAL
            android.view.View r0 = r8.y0()
            com.apple.android.music.common.activity.K r1 = new com.apple.android.music.common.activity.K
            r1.<init>(r8)
            W7.d.f(r0, r9, r1)
        L196:
            p202ja.C5143u0.m(r4)
            return
        L19a:
            java.lang.Throwable r0 = r9.getCause()
            boolean r0 = r0 instanceof com.apple.android.music.playback.model.HTTPErrorException
            if (r0 == 0) goto L1b4
            java.lang.Throwable r0 = r9.getCause()
            com.apple.android.music.playback.model.HTTPErrorException r0 = (com.apple.android.music.playback.model.HTTPErrorException) r0
            int r0 = r0.getHttpStatus()
            r3 = 401(0x191, float:5.62E-43)
            if (r0 != r3) goto L1b4
            r8.p0(r4)
            return
        L1b4:
            java.lang.Throwable r0 = r9.getCause()
            if (r0 == 0) goto L1dd
            java.lang.Throwable r0 = r9.getCause()
            boolean r0 = r0 instanceof com.apple.android.music.playback.model.ErrorConditionException
            if (r0 == 0) goto L1dd
            r9.getCause()
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            java.lang.String r0 = r8.getString(r2)
            r9.f40223a = r0
            java.lang.String r0 = r8.getString(r1)
            r9.f40224b = r0
            r8.l0(r9)
            p202ja.C5143u0.m(r4)
            return
        L1dd:
            java.lang.Throwable r0 = r9.getCause()
        L1e1:
            if (r0 == 0) goto L1ef
            boolean r3 = r0 instanceof com.apple.android.music.playback.queue.RadioPlaybackQueueException
            if (r3 == 0) goto L1ea
            com.apple.android.music.playback.queue.RadioPlaybackQueueException r0 = (com.apple.android.music.playback.queue.RadioPlaybackQueueException) r0
            goto L1f0
        L1ea:
            java.lang.Throwable r0 = r0.getCause()
            goto L1e1
        L1ef:
            r0 = r4
        L1f0:
            r3 = -1
            if (r0 == 0) goto L206
            java.lang.Throwable r9 = r9.getCause()
            java.lang.Throwable r9 = r9.getCause()
            com.apple.android.music.playback.queue.RadioPlaybackQueueException r9 = (com.apple.android.music.playback.queue.RadioPlaybackQueueException) r9
            int r0 = r9.getErrorCode()
            com.apple.android.music.model.RadioStation r9 = r9.getRadioStation()
            goto L208
        L206:
            r0 = r3
            r9 = r4
        L208:
            if (r0 == r3) goto L289
            boolean r3 = A.b.g()
            if (r3 == 0) goto L259
            r3 = 140(0x8c, float:1.96E-43)
            if (r0 != r3) goto L215
            goto L259
        L215:
            r9 = 125(0x7d, float:1.75E-43)
            if (r0 != r9) goto L22c
            boolean r9 = p202ja.L0.d()
            if (r9 != 0) goto L289
            com.apple.android.music.utils.i r9 = com.apple.android.music.utils.C4153i.f51285a
            com.apple.android.music.utils.i$b r9 = com.apple.android.music.utils.C4153i.b.PLAY
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            r0.getClass()
            com.apple.android.music.utils.C4153i.D(r8, r9)
            goto L289
        L22c:
            r9 = 141(0x8d, float:1.98E-43)
            if (r0 != r9) goto L244
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            r0 = 2132019282(0x7f140852, float:1.9676894E38)
            java.lang.String r0 = r8.getString(r0)
            r9.f40223a = r0
            r9.f40224b = r4
            r8.l0(r9)
            goto L289
        L244:
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            java.lang.String r0 = r8.getString(r2)
            r9.f40223a = r0
            java.lang.String r0 = r8.getString(r1)
            r9.f40224b = r0
            r8.l0(r9)
            goto L289
        L259:
            boolean r0 = A.b.g()
            if (r0 != 0) goto L272
            r8.p0(r4)
            boolean r9 = r8.isDestroyed()
            if (r9 == 0) goto L26e
            boolean r9 = r8.isFinishing()
            if (r9 != 0) goto L289
        L26e:
            r8.p0(r4)
            goto L289
        L272:
            Qb.a r8 = Qb.a.f15781a
            r8.getClass()
            boolean r8 = Qb.a.j()
            if (r8 != 0) goto L289
            lh.b r8 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r0 = new com.apple.android.music.common.event.UpsellEvent
            r0.<init>(r9)
            r8.f(r0)
        L289:
            p202ja.C5143u0.m(r4)
            return
        L28d:
            java.lang.Throwable r9 = r9.getCause()
            boolean r0 = r9 instanceof com.apple.android.music.playback.model.DrmException
            if (r0 == 0) goto L379
            com.apple.android.music.playback.model.DrmException r9 = (com.apple.android.music.playback.model.DrmException) r9
            int r0 = r9.getComponentErrorCode()
            r1 = -42587(0xffffffffffff59a5, float:NaN)
            if (r0 != r1) goto L2b4
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            r9.f40223a = r4
            r0 = 2132019963(0x7f140afb, float:1.9678276E38)
            java.lang.String r0 = r8.getString(r0)
            r9.f40224b = r0
            r8.l0(r9)
            return
        L2b4:
            r1 = -42017(0xffffffffffff5bdf, float:NaN)
            r2 = 2132019961(0x7f140af9, float:1.9678272E38)
            r5 = 2132019962(0x7f140afa, float:1.9678274E38)
            if (r0 != r1) goto L319
            long r6 = r9.getItemPersistentId()
            com.apple.android.music.common.activity.I r9 = new com.apple.android.music.common.activity.I
            r9.<init>(r8)
            M6.d r1 = F9.o.h(r3, r6)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L2d3
            goto L2f8
        L2d3:
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r1 = r3.C(r1, r4)
            Oh.f r3 = Wh.a.f25062c
            Mh.o r1 = r1.l(r3)
            zh.l r3 = p502yh.a.a()
            Mh.m r1 = r1.i(r3)
            J4.Z r3 = new J4.Z
            r4 = 4
            r3.<init>(r9, r4)
            Fh.a$j r9 = Fh.a.f4432e
            Hh.f r9 = r1.j(r3, r9)
            Ah.a r1 = r8.f41246c1
            r1.c(r9)
        L2f8:
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            java.lang.String r1 = r8.getString(r5)
            r9.f40223a = r1
            int r0 = b1(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = r8.getString(r2, r0)
            r9.f40224b = r0
            r8.l0(r9)
            return
        L319:
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            java.lang.String r1 = r8.getString(r5)
            r9.f40223a = r1
            int r0 = b1(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = r8.getString(r2, r0)
            r9.f40224b = r0
            r8.l0(r9)
            return
        L33a:
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.f(r8)
            if (r0 != 0) goto L34e
            int r0 = r9.getType()
            p144gc.d.j(r8, r0, r4)
        L34e:
            boolean r0 = p144gc.d.e(r8)
            if (r0 == 0) goto L35d
            boolean r0 = p202ja.C5143u0.a()
            if (r0 != 0) goto L35d
            p144gc.d.k(r8)
        L35d:
            java.lang.Throwable r9 = r9.getCause()
            boolean r9 = r9 instanceof com.apple.android.music.playback.util.FailedActionException
            if (r9 == 0) goto L379
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            java.lang.String r0 = r8.getString(r2)
            r9.f40223a = r0
            java.lang.String r0 = r8.getString(r1)
            r9.f40224b = r0
            r8.l0(r9)
        L379:
            return
    }

    public final void g1() {
            r2 = this;
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r2.f41164p0
            if (r0 == 0) goto L22
            r0 = 2131362151(0x7f0a0167, float:1.8344074E38)
            android.view.View r0 = r2.findViewById(r0)
            if (r0 != 0) goto L14
            r0 = 2131362150(0x7f0a0166, float:1.8344072E38)
            android.view.View r0 = r2.findViewById(r0)
        L14:
            androidx.databinding.DataBinderMapperImpl r1 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.ViewDataBinding.o(r0)
            q8.K0 r0 = (p338q8.K0) r0
            if (r0 == 0) goto L22
            r1 = 1
            r0.o0(r1)
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.f41242Y0
            java.lang.Object r1 = r2.getValue()
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L33
            r2.setValue(r0)
        L33:
            return
    }

    public final void h1() {
            r8 = this;
            com.apple.android.music.commerce.fragments.b$e r0 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            r1 = 2132018563(0x7f140583, float:1.9675436E38)
            java.lang.String r1 = r8.getString(r1)
            r2 = 2132018562(0x7f140582, float:1.9675434E38)
            java.lang.String r2 = r8.getString(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 1
            r3.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            r6 = 2132017390(0x7f1400ee, float:1.9673057E38)
            java.lang.String r6 = r8.getString(r6)
            com.apple.android.music.common.activity.PlayerActivity$a r7 = new com.apple.android.music.common.activity.PlayerActivity$a
            r7.<init>()
            r5.<init>(r6, r7)
            com.apple.android.music.commerce.fragments.b$c r5 = I6.P.d(r3, r5)
            r5.f40223a = r1
            r5.f40224b = r2
            r5.f40225c = r3
            r5.f40226d = r4
            if (r0 == 0) goto L37
            r5.f40228f = r0
        L37:
            r8.l0(r5)
            return
    }

    public final void i1(com.apple.android.music.common.activity.PlayerActivity.m r9) {
            r8 = this;
            int[] r0 = com.apple.android.music.common.activity.PlayerActivity.b.f41272a
            int r1 = r9.ordinal()
            r0 = r0[r1]
            r1 = -1
            r2 = 5
            r3 = 4
            r4 = 1
            r5 = 0
            if (r0 == r4) goto L75
            r6 = 2
            if (r0 == r6) goto L27
            r1 = 3
            if (r0 == r1) goto L20
            if (r0 == r3) goto L19
            goto L9e
        L19:
            boolean[] r0 = new boolean[r5]
            r8.a1(r0)
            goto L9e
        L20:
            boolean[] r0 = new boolean[r5]
            r8.c1(r0)
            goto L9e
        L27:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r8.f41243Z0
            if (r0 == 0) goto L9e
            int r7 = r0.f54409n0
            r0.K(r4)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r8.f41243Z0
            boolean r4 = r0.f54396f
            if (r4 == 0) goto L37
            goto L39
        L37:
            int r1 = r0.f54394e
        L39:
            if (r1 <= 0) goto L42
            if (r7 == r3) goto L3f
            if (r7 != r6) goto L42
        L3f:
            r0.M(r2)
        L42:
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r8.f41164p0
            if (r0 == 0) goto L63
            r0 = 2131362151(0x7f0a0167, float:1.8344074E38)
            android.view.View r0 = r8.findViewById(r0)
            if (r0 != 0) goto L56
            r0 = 2131362150(0x7f0a0166, float:1.8344072E38)
            android.view.View r0 = r8.findViewById(r0)
        L56:
            androidx.databinding.DataBinderMapperImpl r1 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.ViewDataBinding.o(r0)
            q8.K0 r0 = (p338q8.K0) r0
            if (r0 == 0) goto L63
            r0.o0(r5)
        L63:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r8.f41242Y0
            java.lang.Object r2 = r1.getValue()
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L9e
            r1.setValue(r0)
            goto L9e
        L75:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r8.f41243Z0
            if (r0 == 0) goto L95
            r0.K(r5)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r8.f41243Z0
            int r6 = r0.f54409n0
            boolean r7 = r0.f54396f
            if (r7 == 0) goto L85
            goto L87
        L85:
            int r1 = r0.f54394e
        L87:
            if (r1 == 0) goto L8e
            if (r6 != r2) goto L8c
            goto L8e
        L8c:
            r4 = r5
            goto L91
        L8e:
            r0.M(r3)
        L91:
            r8.g1()
            r5 = r4
        L95:
            if (r5 != 0) goto L9e
            com.apple.android.music.common.activity.PlayerActivity$m r0 = r8.f41236S0
            com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            if (r0 == r1) goto L9e
            return
        L9e:
            r8.f41236S0 = r9
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void l0(com.apple.android.music.commerce.fragments.C3368b.c r2) {
            r1 = this;
            r0 = 0
            p202ja.C5143u0.m(r0)
            super.l0(r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int r1, int r2, android.content.Intent r3) {
            r0 = this;
            super.onActivityResult(r1, r2, r3)
            r3 = 2131362822(0x7f0a0406, float:1.8345435E38)
            if (r1 != r3) goto L1e
            android.os.Handler r1 = r0.f41251h1
            com.apple.android.music.common.activity.PlayerActivity$c r3 = r0.f41252i1
            r1.removeCallbacks(r3)
            r1 = 2131362821(0x7f0a0405, float:1.8345433E38)
            if (r2 != r1) goto L1e
            com.apple.android.music.common.activity.PlayerActivity$j r1 = new com.apple.android.music.common.activity.PlayerActivity$j
            r1.<init>()
            androidx.lifecycle.D r0 = r0.f61764a
            r0.a(r1)
        L1e:
            return
    }

    @Override // p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(J4.C1483x r3) {
            r2 = this;
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            r3.m(r0)
            r3.Y(r0)
            com.apple.android.music.common.activity.PlayerActivity$l r0 = r2.f41248e1
            com.apple.android.music.player.C3890e.E(r0)
            com.apple.android.music.common.activity.PlayerActivity$k r0 = r2.f41249f1
            com.apple.android.music.player.C3890e.F(r0)
            android.widget.FrameLayout r0 = r2.e1()
            if (r0 == 0) goto L39
            com.apple.android.music.player.fragment.PlayerMainFragment r0 = r2.Z0()
            if (r0 == 0) goto L21
            r0.r1()
        L21:
            com.apple.android.music.common.activity.PlayerActivity$l r0 = r2.f41248e1
            z3.y r1 = r3.i0()
            r0.onMediaMetadataChanged(r1)
            com.apple.android.music.common.activity.PlayerActivity$l r0 = r2.f41248e1
            r1 = 4
            int[] r1 = new int[]{r1}
            z3.F$b r1 = com.apple.android.music.player.f1.c(r1)
            r0.onEvents(r3, r1)
            goto L44
        L39:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r3 = r2.f41243Z0
            if (r3 == 0) goto L44
            Kh.b$a r3 = r2.f41244a1
            com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            r3.c(r0)
        L44:
            lh.b r3 = p248lh.b.b()
            com.apple.android.music.common.event.MediaControllerReadyEvent r0 = new com.apple.android.music.common.event.MediaControllerReadyEvent
            r0.<init>()
            r3.f(r0)
            android.content.Intent r3 = r2.getIntent()
            if (r3 == 0) goto L57
            goto L5b
        L57:
            android.content.Intent r3 = r2.getIntent()
        L5b:
            if (r3 == 0) goto L70
            java.lang.String r0 = com.apple.android.music.utils.G.f51109f
            boolean r1 = r3.hasExtra(r0)
            if (r1 == 0) goto L70
            android.os.Bundle r3 = r3.getExtras()
            java.io.Serializable r3 = r3.getSerializable(r0)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            goto L71
        L70:
            r3 = 0
        L71:
            if (r3 == 0) goto L7d
            com.apple.android.music.viewmodel.PlayerActivityViewModel r3 = r2.f41256m1
            com.apple.android.music.common.activity.PlayerActivity$h r0 = new com.apple.android.music.common.activity.PlayerActivity$h
            r0.<init>(r2)
            r3.notifyPlayActionAvailable(r0)
        L7d:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
            r3 = this;
            super.onContentChanged()
            android.widget.FrameLayout r0 = r3.e1()
            if (r0 == 0) goto L24
            r3.Z0()
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r0)
            r3.f41243Z0 = r0
            r1 = 1
            r0.f54375H = r1
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2131166214(0x7f070406, float:1.7946667E38)
            r0.getDimensionPixelSize(r2)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r3 = r3.f41243Z0
            r3.K(r1)
        L24:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            if (r4 == 0) goto Lf
            java.lang.String r0 = "PLAYER_STATE"
            java.io.Serializable r4 = r4.getSerializable(r0)
            com.apple.android.music.common.activity.PlayerActivity$m r4 = (com.apple.android.music.common.activity.PlayerActivity.m) r4
            r3.f41236S0 = r4
        Lf:
            com.apple.android.music.common.activity.PlayerActivity$e r4 = new com.apple.android.music.common.activity.PlayerActivity$e
            r4.<init>(r3)
            Kh.b r0 = new Kh.b
            r0.<init>(r4)
            r1 = 1
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
            Kh.c r4 = r0.e(r1, r4)
            zh.l r0 = p502yh.a.a()
            Kh.p r4 = r4.i(r0)
            com.apple.android.music.common.activity.PlayerActivity$f r0 = new com.apple.android.music.common.activity.PlayerActivity$f
            r0.<init>(r3)
            I.W r1 = new I.W
            r2 = 7
            r1.<init>(r2)
            Hh.i r4 = r4.j(r0, r1)
            r3.f41245b1 = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = r3.getMainLooper()
            r4.<init>(r0)
            r3.f41251h1 = r4
            com.apple.android.music.common.activity.PlayerActivity$l r4 = new com.apple.android.music.common.activity.PlayerActivity$l
            r4.<init>(r3)
            r3.f41248e1 = r4
            com.apple.android.music.common.activity.PlayerActivity$k r4 = new com.apple.android.music.common.activity.PlayerActivity$k
            r4.<init>(r3)
            r3.f41249f1 = r4
            p182ia.a.a(r3)
            J4.x r4 = p182ia.a.f59746f
            if (r4 == 0) goto L6b
            J4.B$b r4 = r4.f7996c
            boolean r4 = r4.k()
            r0 = 1
            if (r4 != r0) goto L6b
            J4.x r4 = r3.getMediaBrowser()
            r3.onBrowserConnected(r4)
            goto L6e
        L6b:
            p182ia.a.b()
        L6e:
            com.apple.android.music.viewmodel.PlayerActivityViewModel r4 = r3.f41256m1
            android.content.Intent r3 = r3.getIntent()
            if (r3 == 0) goto L87
            java.lang.String r0 = "intent_key_automatic_play"
            boolean r1 = r3.hasExtra(r0)
            if (r1 == 0) goto L87
            android.os.Bundle r3 = r3.getExtras()
            boolean r3 = r3.getBoolean(r0)
            goto L88
        L87:
            r3 = 0
        L88:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0 = 30
            r4.setAttributeValue(r0, r3)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
            r1 = this;
            p182ia.a.f(r1)
            Hh.i r0 = r1.f41245b1
            if (r0 == 0) goto L15
            boolean r0 = r0.e()
            if (r0 != 0) goto L15
            Hh.i r0 = r1.f41245b1
            r0.getClass()
            Eh.b.a(r0)
        L15:
            Ah.a r0 = r1.f41246c1
            r0.dispose()
            r0 = 0
            r1.f41258o1 = r0
            com.apple.android.music.player.C3890e.release()
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent r10) {
            r9 = this;
            com.apple.android.music.model.notifications.Payload r10 = r10.f43081a
            if (r10 != 0) goto L8
            r9.h1()
            return
        L8:
            java.lang.String r0 = r10.getTitle()
            java.lang.String r1 = r10.getText()
            com.apple.android.music.commerce.fragments.b$e r2 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r4 = r10.getButtons()
            if (r4 == 0) goto L47
            java.util.List r10 = r10.getButtons()
            java.util.Iterator r10 = r10.iterator()
        L25:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L47
            java.lang.Object r4 = r10.next()
            com.apple.android.music.model.notifications.Button r4 = (com.apple.android.music.model.notifications.Button) r4
            java.lang.String r5 = r4.getTitle()
            java.lang.String r6 = r4.getClientActionDeepLink()
            com.apple.android.music.commerce.fragments.b$d r7 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.common.activity.L r8 = new com.apple.android.music.common.activity.L
            r8.<init>(r9, r4, r6)
            r7.<init>(r5, r8)
            r3.add(r7)
            goto L25
        L47:
            com.apple.android.music.commerce.fragments.b$c r10 = new com.apple.android.music.commerce.fragments.b$c
            r10.<init>()
            r10.f40223a = r0
            r10.f40224b = r1
            r10.f40225c = r3
            r0 = 1
            r10.f40226d = r0
            if (r2 == 0) goto L59
            r10.f40228f = r2
        L59:
            r9.l0(r10)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.events.FuseEvictionAlertEvent r1) {
            r0 = this;
            r0.h1()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public void onNewIntent(android.content.Intent r4) {
            r3 = this;
            super.onNewIntent(r4)
            android.os.Bundle r0 = r4.getExtras()
            r1 = 0
            if (r0 == 0) goto L36
            android.os.Bundle r0 = r4.getExtras()
            java.lang.String r2 = "com.apple.android.music.intent.showfullplayer"
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L20
            android.os.Bundle r0 = r4.getExtras()
            boolean r0 = r0.getBoolean(r2, r1)
            r3.f41237T0 = r0
        L20:
            android.os.Bundle r0 = r4.getExtras()
            java.lang.String r2 = "com.apple.android.music.intent.fullscreenvideo"
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L36
            android.os.Bundle r0 = r4.getExtras()
            boolean r0 = r0.getBoolean(r2, r1)
            r3.f41255l1 = r0
        L36:
            J4.x r0 = r3.getMediaBrowser()
            if (r0 == 0) goto L5c
            java.lang.String r0 = com.apple.android.music.utils.G.f51109f
            boolean r2 = r4.hasExtra(r0)
            if (r2 == 0) goto L4f
            android.os.Bundle r2 = r4.getExtras()
            java.io.Serializable r0 = r2.getSerializable(r0)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            goto L50
        L4f:
            r0 = 0
        L50:
            if (r0 == 0) goto L5c
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = r3.f41256m1
            com.apple.android.music.common.activity.PlayerActivity$i r2 = new com.apple.android.music.common.activity.PlayerActivity$i
            r2.<init>(r3, r4)
            r0.notifyPlayActionAvailable(r2)
        L5c:
            boolean r4 = r3.f41237T0
            if (r4 != 0) goto L6f
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r4 = r3.f41243Z0
            if (r4 == 0) goto L6a
            int r4 = r4.f54409n0
            r0 = 5
            if (r4 != r0) goto L6a
            goto L6f
        L6a:
            boolean[] r4 = new boolean[r1]
            r3.a1(r4)
        L6f:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onPause() {
            r0 = this;
            super.onPause()
            com.apple.android.music.common.activity.PlayerActivity$m r0 = r0.f41236S0
            com.apple.android.music.common.activity.PlayerActivity.f41235p1 = r0
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onResume() {
            r4 = this;
            super.onResume()
            android.content.Intent r0 = r4.getIntent()
            r1 = 0
            if (r0 == 0) goto L3c
            android.os.Bundle r2 = r0.getExtras()
            if (r2 == 0) goto L3c
            android.os.Bundle r2 = r0.getExtras()
            java.lang.String r3 = "com.apple.android.music.intent.showfullplayer"
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L26
            android.os.Bundle r2 = r0.getExtras()
            boolean r2 = r2.getBoolean(r3, r1)
            r4.f41237T0 = r2
        L26:
            android.os.Bundle r2 = r0.getExtras()
            java.lang.String r3 = "com.apple.android.music.intent.fullscreenvideo"
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L3c
            android.os.Bundle r0 = r0.getExtras()
            boolean r0 = r0.getBoolean(r3, r1)
            r4.f41255l1 = r0
        L3c:
            J4.x r0 = r4.getMediaBrowser()
            if (r0 == 0) goto L67
            com.apple.android.music.common.activity.PlayerActivity$l r2 = r4.f41248e1
            if (r2 == 0) goto L67
            z3.y r3 = r0.i0()
            r2.onMediaMetadataChanged(r3)
            com.apple.android.music.common.activity.PlayerActivity$l r2 = r4.f41248e1
            r3 = 4
            int[] r3 = new int[]{r3}
            z3.F$b r3 = com.apple.android.music.player.f1.c(r3)
            r2.onEvents(r0, r3)
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.common.event.MediaControllerReadyEvent r2 = new com.apple.android.music.common.event.MediaControllerReadyEvent
            r2.<init>()
            r0.f(r2)
        L67:
            boolean r0 = r4.f41237T0
            if (r0 == 0) goto L72
            boolean[] r0 = new boolean[r1]
            r4.c1(r0)
            r4.f41237T0 = r1
        L72:
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            java.lang.String r0 = "PLAYER_STATE"
            com.apple.android.music.common.activity.PlayerActivity$m r1 = r1.f41236S0
            r2.putSerializable(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
            r6 = this;
            super.onStart()
            com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
            if (r0 == 0) goto L4b
            com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.SHOW_MINI_PLAYER
            com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.m.EXPAND_PLAYER
            if (r0 != r2) goto L14
            com.apple.android.music.common.activity.PlayerActivity$m r3 = r6.f41236S0
            if (r3 != 0) goto L14
            com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER
            goto L25
        L14:
            com.apple.android.music.common.activity.PlayerActivity$m r3 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER
            if (r0 != r3) goto L20
            com.apple.android.music.common.activity.PlayerActivity$m r3 = r6.f41236S0
            com.apple.android.music.common.activity.PlayerActivity$m r4 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            if (r3 != r4) goto L20
        L1e:
            r0 = r1
            goto L25
        L20:
            com.apple.android.music.common.activity.PlayerActivity$m r1 = r6.f41236S0
            if (r1 == 0) goto L25
            goto L1e
        L25:
            r6.i1(r0)
            r1 = -1
            if (r0 != r2) goto L2d
            r0 = 3
            goto L3a
        L2d:
            com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER
            if (r0 != r2) goto L33
            r0 = 4
            goto L3a
        L33:
            com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            if (r0 != r2) goto L39
            r0 = 5
            goto L3a
        L39:
            r0 = r1
        L3a:
            android.widget.FrameLayout r2 = r6.e1()
            if (r2 == 0) goto L4b
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r2)
            com.apple.android.music.player.PlayerBottomSheetBehavior r2 = (com.apple.android.music.player.PlayerBottomSheetBehavior) r2
            if (r0 == r1) goto L4b
            r2.M(r0)
        L4b:
            J4.x r0 = r6.getMediaBrowser()
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L9e
            com.apple.android.music.player.e r1 = com.apple.android.music.player.C3890e.f46359a
            z3.y r2 = r0.i0()
            r1.onMediaMetadataChanged(r2)
            r0.m(r1)
            r0.Y(r1)
            com.apple.android.music.common.activity.PlayerActivity$l r1 = r6.f41248e1
            com.apple.android.music.player.C3890e.E(r1)
            com.apple.android.music.common.activity.PlayerActivity$k r1 = r6.f41249f1
            com.apple.android.music.player.C3890e.F(r1)
            com.apple.android.music.common.activity.PlayerActivity$l r1 = r6.f41248e1
            z3.y r0 = r0.i0()
            r1.onMediaMetadataChanged(r0)
            android.widget.FrameLayout r0 = r6.e1()
            if (r0 == 0) goto L9e
            com.apple.android.music.player.fragment.PlayerMainFragment r0 = r6.Z0()
            if (r0 == 0) goto L9e
            r0.r1()
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L9e
            r1 = 2131364031(0x7f0a08bf, float:1.8347888E38)
            android.view.View r1 = r0.findViewById(r1)
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            com.apple.android.music.common.activity.M r2 = new com.apple.android.music.common.activity.M
            r2.<init>(r0)
            r1.addOnGlobalLayoutListener(r2)
        L9e:
            r0 = 2131362150(0x7f0a0166, float:1.8344072E38)
            android.view.View r0 = r6.findViewById(r0)
            if (r0 == 0) goto Laf
            com.apple.android.music.common.activity.J r1 = new com.apple.android.music.common.activity.J
            r1.<init>(r6)
            r0.setOnTouchListener(r1)
        Laf:
            boolean r0 = p202ja.C5143u0.f60981v     // Catch: java.lang.Exception -> L125
            r1 = 0
            if (r0 == 0) goto Lba
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> L125
            r0.<init>()     // Catch: java.lang.Exception -> L125
            goto Le9
        Lba:
            O2.e$a<java.lang.String> r0 = p202ja.C5143u0.f60968h     // Catch: java.lang.Exception -> L125
            java.lang.String r0 = p202ja.I0.b(r0)     // Catch: java.lang.Exception -> L125
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L125
            r2.<init>()     // Catch: java.lang.Exception -> L125
            if (r0 == 0) goto Le8
            int r3 = r0.length()     // Catch: java.lang.Exception -> L125
            if (r3 != 0) goto Lce
            goto Le8
        Lce:
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> Le8 java.lang.Exception -> L125
            r3.<init>(r0)     // Catch: org.json.JSONException -> Le8 java.lang.Exception -> L125
            int r0 = r3.length()     // Catch: org.json.JSONException -> Le8 java.lang.Exception -> L125
            r4 = r1
        Ld8:
            if (r4 >= r0) goto Le8
            java.lang.Object r5 = r3.get(r4)     // Catch: org.json.JSONException -> Le8 java.lang.Exception -> L125
            java.lang.String r5 = r5.toString()     // Catch: org.json.JSONException -> Le8 java.lang.Exception -> L125
            r2.add(r5)     // Catch: org.json.JSONException -> Le8 java.lang.Exception -> L125
            int r4 = r4 + 1
            goto Ld8
        Le8:
            r0 = r2
        Le9:
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Exception -> L125
            if (r2 != 0) goto L125
            r0.toString()     // Catch: java.lang.Exception -> L125
            r0.size()     // Catch: java.lang.Exception -> L125
            int r2 = r0.size()     // Catch: java.lang.Exception -> L125
            r3 = 1
            if (r2 <= r3) goto L10e
            java.lang.Object r2 = r0.get(r3)     // Catch: java.lang.Exception -> L125
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L125
            r3 = 2
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Exception -> L125
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L125
            java.lang.Exception r2 = com.apple.android.music.utils.B0.i(r2, r3)     // Catch: java.lang.Exception -> L125
            goto L10f
        L10e:
            r2 = 0
        L10f:
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L125
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L125
            com.apple.android.music.playback.model.MediaPlayerException r0 = com.apple.android.music.utils.B0.g(r0)     // Catch: java.lang.Exception -> L125
            com.apple.android.music.playback.model.MediaPlayerException r1 = new com.apple.android.music.playback.model.MediaPlayerException     // Catch: java.lang.Exception -> L125
            int r0 = r0.getType()     // Catch: java.lang.Exception -> L125
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L125
            r6.f1(r1)     // Catch: java.lang.Exception -> L125
        L125:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
            r1 = this;
            super.onStop()
            com.apple.android.music.common.activity.PlayerActivity$l r0 = r1.f41248e1
            com.apple.android.music.player.C3890e.G(r0)
            com.apple.android.music.common.activity.PlayerActivity$k r1 = r1.f41249f1
            com.apple.android.music.player.C3890e.H(r1)
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p089e.i, android.app.Activity
    public final void startActivityForResult(android.content.Intent r5, int r6) {
            r4 = this;
            java.lang.String r0 = "playActivityFeatureName"
            java.lang.String r1 = r5.getStringExtra(r0)
            if (r1 == 0) goto Le
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2a
        Le:
            java.lang.String r1 = "playActivityFeatureNameSuffix"
            java.lang.String r1 = r5.getStringExtra(r1)
            if (r1 == 0) goto L23
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L23
            java.lang.String r2 = " / "
            java.lang.String r1 = r2.concat(r1)
            goto L25
        L23:
            java.lang.String r1 = ""
        L25:
            if (r1 == 0) goto L2a
            r5.putExtra(r0, r1)
        L2a:
            r0 = 2131362822(0x7f0a0406, float:1.8345435E38)
            if (r6 != r0) goto L41
            r0 = 1
            r4.f41250g1 = r0
            com.apple.android.music.common.activity.PlayerActivity$m r0 = r4.f41236S0
            com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            if (r0 == r1) goto L41
            android.os.Handler r0 = r4.f41251h1
            com.apple.android.music.common.activity.PlayerActivity$c r1 = r4.f41252i1
            r2 = 1000(0x3e8, double:4.94E-321)
            r0.postDelayed(r1, r2)
        L41:
            super.startActivityForResult(r5, r6)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastSender
    public final boolean tryConnectToCast() {
            r7 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            r1 = 0
            if (r0 != 0) goto L19
            lh.b r7 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r0 = new com.apple.android.music.common.event.UpsellEvent
            r0.<init>()
            r7.f(r0)
            return r1
        L19:
            J4.x r0 = r7.getMediaBrowser()
            r2 = 1
            if (r0 == 0) goto Lae
            boolean r3 = r7.f41172x0
            if (r3 != 0) goto Lae
            z3.y r0 = r0.i0()
            android.os.Bundle r0 = r0.f87167J
            if (r0 == 0) goto Lae
            java.lang.String r3 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            java.lang.String r3 = r0.getString(r3)
            java.lang.String r4 = "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"
            boolean r4 = r0.getBoolean(r4)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            int r5 = r0.getInt(r5)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r6 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            int r6 = r6.ordinal()
            if (r5 != r6) goto L48
            r5 = r2
            goto L49
        L48:
            r5 = r1
        L49:
            if (r4 == 0) goto L53
            boolean r3 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.isAppleMusicLiveRadio(r3)
            if (r3 == 0) goto L53
            r3 = r2
            goto L54
        L53:
            r3 = r1
        L54:
            if (r4 != 0) goto L5a
            if (r5 != 0) goto L5a
            r5 = r2
            goto L5b
        L5a:
            r5 = r1
        L5b:
            java.lang.String r6 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r0 = r0.getInt(r6)
            if (r3 != 0) goto L65
            if (r5 == 0) goto L7e
        L65:
            boolean r3 = p202ja.B.a()
            if (r3 != 0) goto L7a
            java.util.HashSet r3 = r7.f41258o1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r5)
            if (r3 != 0) goto L78
            goto L7a
        L78:
            r3 = 0
            goto L7b
        L7a:
            r3 = 1
        L7b:
            if (r3 == 0) goto L7e
            goto Lae
        L7e:
            r2 = 2
            r3 = 0
            if (r0 != r2) goto L90
            android.view.View r7 = r7.y0()
            W7.d$c r0 = W7.d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS
            java.lang.String r2 = r0.g(r1, r3)
            W7.d.g(r7, r2, r0, r3, r1)
            return r1
        L90:
            if (r4 == 0) goto La0
            android.view.View r7 = r7.y0()
            W7.d$c r0 = W7.d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO
            java.lang.String r2 = r0.g(r1, r3)
            W7.d.g(r7, r2, r0, r3, r1)
            return r1
        La0:
            android.view.View r7 = r7.y0()
            W7.d$c r0 = W7.d.c.CHROMECAST_CANT_PLAY_GENERAL
            java.lang.String r2 = r0.g(r1, r3)
            W7.d.g(r7, r2, r0, r3, r1)
            return r1
        Lae:
            return r2
    }
}
