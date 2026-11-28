package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;", "Lcom/apple/android/music/player/fragment/e;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlayerQueueViewFragment extends com.apple.android.music.player.fragment.AbstractC3902e {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final java.lang.String f46482J0 = null;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static android.os.Parcelable f46483K0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public float[] f46484A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int[] f46485B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public float[] f46486C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public android.view.View[] f46487D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public java.lang.String f46488E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final Ah.a f46489F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46490G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46491H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final G8.w f46492I0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f46493l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f46494m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f46495n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public java.lang.Boolean f46496o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public java.util.LinkedList f46497p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f46498q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public p338q8.AbstractC6046oa f46499r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46500s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public p100ea.a f46501t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public com.apple.android.music.player.C3884b f46502u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f46503v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.AnonymousClass3 f46504w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f46505x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f46506y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f46507z0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.animation.ArgbEvaluator f46508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.animation.FloatEvaluator f46509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f46510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f46511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f46513f;

        public a(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r3, int r4) {
                r2 = this;
                r2.<init>()
                r2.f46512e = r3
                r2.f46513f = r4
                android.animation.ArgbEvaluator r4 = new android.animation.ArgbEvaluator
                r4.<init>()
                r2.f46508a = r4
                android.animation.FloatEvaluator r4 = new android.animation.FloatEvaluator
                r4.<init>()
                r2.f46509b = r4
                q8.oa r4 = r3.f46499r0
                r0 = 0
                java.lang.String r1 = "queueSheetBinding"
                if (r4 == 0) goto L35
                com.apple.android.music.common.views.AlphaGradientFrameLayout r4 = r4.f73140d0
                int[] r4 = r4.getBottomFadeColors()
                r2.f46510c = r4
                q8.oa r3 = r3.f46499r0
                if (r3 == 0) goto L31
                com.apple.android.music.common.views.AlphaGradientFrameLayout r3 = r3.f73140d0
                float[] r3 = r3.getBottomFadePositions()
                r2.f46511d = r3
                return
            L31:
                kotlin.jvm.internal.l.m(r1)
                throw r0
            L35:
                kotlin.jvm.internal.l.m(r1)
                throw r0
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r11) {
                r10 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r11, r0)
                float r11 = r11.getAnimatedFraction()
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r10.f46512e
                int r1 = r10.f46513f
                if (r1 != 0) goto L12
                int[] r2 = r0.f46507z0
                goto L14
            L12:
                int[] r2 = r0.f46485B0
            L14:
                kotlin.jvm.internal.l.d(r2)
                int r3 = r2.length
                int[] r3 = new int[r3]
                if (r1 != 0) goto L1f
                float[] r1 = r0.f46484A0
                goto L21
            L1f:
                float[] r1 = r0.f46486C0
            L21:
                kotlin.jvm.internal.l.d(r1)
                int r4 = r1.length
                float[] r4 = new float[r4]
                int r5 = r2.length
                r6 = 0
            L29:
                if (r6 >= r5) goto L6e
                android.animation.ArgbEvaluator r7 = r10.f46508a
                int[] r8 = r10.f46510c
                r8 = r8[r6]
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r9 = r2[r6]
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                java.lang.Object r7 = r7.evaluate(r11, r8, r9)
                java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
                kotlin.jvm.internal.l.e(r7, r8)
                java.lang.Integer r7 = (java.lang.Integer) r7
                int r7 = r7.intValue()
                r3[r6] = r7
                android.animation.FloatEvaluator r7 = r10.f46509b
                float[] r8 = r10.f46511d
                r8 = r8[r6]
                java.lang.Float r8 = java.lang.Float.valueOf(r8)
                r9 = r1[r6]
                java.lang.Float r9 = java.lang.Float.valueOf(r9)
                java.lang.Float r7 = r7.evaluate(r11, r8, r9)
                java.lang.String r8 = "evaluate(...)"
                kotlin.jvm.internal.l.f(r7, r8)
                float r7 = r7.floatValue()
                r4[r6] = r7
                int r6 = r6 + 1
                goto L29
            L6e:
                q8.oa r10 = r0.f46499r0
                if (r10 == 0) goto L78
                com.apple.android.music.common.views.AlphaGradientFrameLayout r10 = r10.f73140d0
                r10.b(r3, r4)
                return
            L78:
                java.lang.String r10 = "queueSheetBinding"
                kotlin.jvm.internal.l.m(r10)
                r10 = 0
                throw r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46514a;

        public b(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46514a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r4) {
                r3 = this;
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L31
                java.lang.String r4 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r3 = r3.f46514a
                com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
                if (r4 != 0) goto L13
                goto L2e
            L13:
                com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
                zh.m r4 = r4.k0()
                I3.w r0 = new I3.w
                r1 = 3
                r0.<init>(r3, r1)
                I3.x r1 = new I3.x
                r2 = 5
                r1.<init>(r3, r2)
                Ah.b r4 = r3.bindToUIAndSubscribeSingle(r4, r0, r1)
                Ah.a r3 = r3.f46489F0
                r3.c(r4)
            L2e:
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                return r3
            L31:
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.c<T> f46515a = null;

        static {
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$c r0 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$c
                r0.<init>()
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.c.f46515a = r0
                return
        }

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends android.view.ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r8, android.graphics.Outline r9) {
                r7 = this;
                java.lang.String r7 = "view"
                kotlin.jvm.internal.l.g(r8, r7)
                java.lang.String r7 = "outline"
                kotlin.jvm.internal.l.g(r9, r7)
                android.content.Context r7 = r8.getContext()
                android.content.res.Resources r7 = r7.getResources()
                r0 = 2131165399(0x7f0700d7, float:1.7945014E38)
                float r6 = r7.getDimension(r0)
                int r4 = r8.getWidth()
                int r5 = r8.getHeight()
                r2 = 0
                r3 = 0
                r1 = r9
                r1.setRoundRect(r2, r3, r4, r5, r6)
                java.lang.Float r7 = java.lang.Float.valueOf(r6)
                r9 = 2131364698(0x7f0a0b5a, float:1.834924E38)
                r8.setTag(r9, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46516a;

        public e(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
                r0 = this;
                r0.f46516a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r0.f46516a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46517a;

        public f(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
                r0 = this;
                r0.f46517a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r0.f46517a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46518a;

        public g(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
                r0 = this;
                r0.f46518a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1 = r1.f46518a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46519a;

        public h(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
                r0 = this;
                r0.f46519a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r0.f46519a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.h f46520a;

        public i(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.h r1) {
                r0 = this;
                r0.f46520a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$h r0 = r0.f46520a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f46521a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f46521a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f46521a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f46522a;

        public k(p020ai.k r1) {
                r0 = this;
                r0.f46522a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f46522a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }


    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.fragment.NewPlayerQueueViewFragment> r1 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.h()
            java.lang.String r1 = ".BUNDLE_RECYCLER_LAYOUT"
            java.lang.String r0 = A.c.d(r0, r1)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0 = r0
            return
    }

    public NewPlayerQueueViewFragment() {
            r6 = this;
            r6.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.f46496o0 = r0
            Ah.a r0 = new Ah.a
            r0.<init>()
            r6.f46489F0 = r0
            I.q0 r0 = new I.q0
            r1 = 4
            r0.<init>(r6, r1)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$h r1 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$h
            r1.<init>(r6)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$i r3 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$i
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.queuefa.NewPlayerQueueViewModel> r3 = com.apple.android.music.player.queuefa.NewPlayerQueueViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$j r4 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$j
            r4.<init>(r1)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$k r5 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$k
            r5.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r3, r4, r5, r0)
            r6.f46490G0 = r0
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r0 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r0 = r2.b(r0)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$e r1 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$e
            r1.<init>(r6)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$f r2 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$f
            r2.<init>(r6)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$g r3 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$g
            r3.<init>(r6)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r1, r2, r3)
            r6.f46491H0 = r0
            G8.w r0 = new G8.w
            r1 = 6
            r0.<init>(r6, r1)
            r6.f46492I0 = r0
            return
    }

    public static final com.apple.android.music.player.fragment.NewPlayerQueueViewFragment newInstance(android.os.Bundle r1) {
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment
            r0.<init>()
            r0.setArguments(r1)
            return r0
    }

    @Override // p161ha.e
    public final java.util.List<android.view.View> D0() {
            r8 = this;
            q8.oa r8 = r8.f46499r0
            if (r8 == 0) goto L60
            r0 = 0
            java.lang.String r1 = "queueSheetBinding"
            if (r8 == 0) goto L5c
            q8.d8 r2 = r8.f73136Z
            android.widget.LinearLayout r3 = r2.f72152c0
            if (r8 == 0) goto L58
            q8.h8 r4 = r8.f73137a0
            android.view.View r4 = r4.f30564d
            if (r8 == 0) goto L54
            android.widget.ImageView r5 = r2.f72147X
            if (r8 == 0) goto L50
            android.widget.ImageView r2 = r2.f72148Y
            if (r8 == 0) goto L4c
            if (r8 == 0) goto L48
            if (r8 == 0) goto L44
            android.widget.FrameLayout r0 = r8.f73135Y
            android.widget.FrameLayout r1 = r8.f73141e0
            com.apple.android.music.common.views.AlphaGradientFrameLayout r8 = r8.f73140d0
            r6 = 7
            android.view.View[] r6 = new android.view.View[r6]
            r7 = 0
            r6[r7] = r3
            r3 = 1
            r6[r3] = r4
            r3 = 2
            r6[r3] = r5
            r3 = 3
            r6[r3] = r2
            r2 = 4
            r6[r2] = r1
            r1 = 5
            r6[r1] = r8
            r8 = 6
            r6[r8] = r0
            java.util.List r8 = p042bi.o.t(r6)
            return r8
        L44:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L48:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L4c:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L50:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L54:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L58:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L5c:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L60:
            bi.x r8 = p042bi.x.f36258a
            return r8
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void D1() {
            r1 = this;
            super.D1()
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L1c
            com.apple.android.music.player.e1 r0 = r1.f46816a
            if (r0 == 0) goto L1c
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto L15
            r1.q0(r0)
            return
        L15:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L1c:
            return
    }

    @Override // p161ha.e
    public final java.util.Map<android.view.View, java.lang.String> O(com.apple.android.music.player.fragment.PlayerMainFragment.l r6) {
            r5 = this;
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r6, r0)
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            q8.oa r1 = r5.f46499r0
            r2 = 0
            java.lang.String r3 = "queueSheetBinding"
            if (r1 == 0) goto L49
            q8.d8 r1 = r1.f73136Z
            com.google.android.material.card.MaterialCardView r1 = r1.f72151b0
            com.apple.android.music.player.fragment.PlayerMainFragment$m r4 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_CONTAINER
            java.lang.String r4 = r6.g(r4)
            r0.put(r1, r4)
            q8.oa r1 = r5.f46499r0
            if (r1 == 0) goto L45
            q8.d8 r1 = r1.f73136Z
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72153d0
            com.apple.android.music.player.fragment.PlayerMainFragment$m r4 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_IMAGE
            java.lang.String r4 = r6.g(r4)
            r0.put(r1, r4)
            q8.oa r5 = r5.f46499r0
            if (r5 == 0) goto L41
            q8.d8 r5 = r5.f73136Z
            android.view.TextureView r5 = r5.f72154e0
            com.apple.android.music.player.fragment.PlayerMainFragment$m r1 = com.apple.android.music.player.fragment.PlayerMainFragment.m.VIDEO_SURFACE
            java.lang.String r6 = r6.g(r1)
            r0.put(r5, r6)
            return r0
        L41:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L45:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L49:
            kotlin.jvm.internal.l.m(r3)
            throw r2
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final com.apple.android.music.player.E0 P1() {
            r0 = this;
            com.apple.android.music.player.E0 r0 = r0.f46500s0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final android.animation.Animator Q1(int r3) {
            r2 = this;
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x002a: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            int[] r1 = r2.f46485B0
            if (r1 == 0) goto L29
            if (r3 != 0) goto L19
            android.view.animation.DecelerateInterpolator r1 = new android.view.animation.DecelerateInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
            goto L21
        L19:
            android.view.animation.AccelerateInterpolator r1 = new android.view.animation.AccelerateInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
        L21:
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$a r1 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$a
            r1.<init>(r2, r3)
            r0.addUpdateListener(r1)
        L29:
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final android.view.View R1() {
            r4 = this;
            com.apple.android.music.player.Y0 r0 = r4.f46817b
            boolean r0 = r0.f46304a
            java.lang.String r1 = "getRoot(...)"
            r2 = 0
            java.lang.String r3 = "queueSheetBinding"
            q8.oa r4 = r4.f46499r0
            if (r0 == 0) goto L1d
            if (r4 == 0) goto L19
            q8.t2 r4 = r4.f73138b0
            q8.nb r4 = r4.f73510Y
            android.view.View r4 = r4.f30564d
            kotlin.jvm.internal.l.f(r4, r1)
            return r4
        L19:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L1d:
            if (r4 == 0) goto L29
            q8.t2 r4 = r4.f73138b0
            q8.pb r4 = r4.f73519h0
            android.view.View r4 = r4.f30564d
            kotlin.jvm.internal.l.f(r4, r1)
            return r4
        L29:
            kotlin.jvm.internal.l.m(r3)
            throw r2
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final android.view.View S1() {
            r1 = this;
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto Le
            q8.t2 r1 = r1.f73138b0
            android.view.View r1 = r1.f30564d
            java.lang.String r0 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Le:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final android.view.View T1() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final Dh.e<com.apple.android.music.model.CollectionItemView> U1() {
            r0 = this;
            G8.w r0 = r0.f46492I0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void V1(com.apple.android.music.playback.player.PlaybackFormat r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final boolean W1() {
            r12 = this;
            r0 = 1
            r1 = 3
            r2 = 0
            q8.oa r3 = r12.f46499r0
            r4 = 0
            java.lang.String r5 = "queueSheetBinding"
            if (r3 == 0) goto L76
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f73134X
            int r3 = r3.getHeight()
            q8.oa r6 = r12.f46499r0
            if (r6 == 0) goto L72
            android.widget.FrameLayout r6 = r6.f73135Y
            int r6 = r6.getTop()
            int r6 = r3 - r6
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r7 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131166553(0x7f070559, float:1.7947355E38)
            int r7 = r7.getDimensionPixelSize(r8)
            int r6 = r6 + r7
            q8.oa r8 = r12.f46499r0
            if (r8 == 0) goto L6e
            com.apple.android.music.common.views.AlphaGradientFrameLayout r8 = r8.f73140d0
            r8.d(r2, r6)
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int[] r9 = new int[]{r8, r2, r2}
            r12.f46507z0 = r9
            float r7 = (float) r7
            float r6 = (float) r6
            float r7 = r7 / r6
            r6 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            float[] r11 = new float[r1]
            r11[r2] = r6
            r11[r0] = r7
            r6 = 2
            r11[r6] = r10
            r12.f46484A0 = r11
            q8.oa r6 = r12.f46499r0
            if (r6 == 0) goto L6a
            com.apple.android.music.common.views.AlphaGradientFrameLayout r4 = r6.f73140d0
            r4.b(r9, r11)
            int[] r4 = new int[]{r8, r8, r8}
            r12.f46485B0 = r4
            float[] r1 = new float[r1]
            r1 = {x007a: FILL_ARRAY_DATA , data: [0, 1056964608, 1065353216} // fill-array
            r12.f46486C0 = r1
            if (r3 <= 0) goto L69
            return r0
        L69:
            return r2
        L6a:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L6e:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L72:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L76:
            kotlin.jvm.internal.l.m(r5)
            throw r4
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void X1(int r5) {
            r4 = this;
            J4.x r5 = r4.getMediaBrowser()
            if (r5 == 0) goto L58
            android.os.Bundle r5 = r5.g()
            java.lang.String r0 = "getSessionExtras(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"
            r1 = 1
            boolean r0 = r5.getBoolean(r0, r1)
            com.apple.android.music.player.Y0 r2 = r4.f46817b
            r2.f46302Y = r0
            r0 = 67
            r2.notifyPropertyChanged(r0)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_NUM_REPEATABLE_TRACKS"
            int r5 = r5.getInt(r0)
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r0 = r4.f2()
            com.apple.android.music.model.BaseContentItem r2 = r4.f46818c
            r3 = 0
            if (r2 == 0) goto L37
            int r2 = r2.getTrackNumber()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L38
        L37:
            r2 = r3
        L38:
            r0.updateNumberOfMoreSongsTitle(r5, r2)
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r0 = r4.f2()
            java.lang.String r2 = r4.e2()
            r0.updateRepeatModeTitle(r2, r5)
            r4.f46503v0 = r1
            q8.oa r5 = r4.f46499r0
            if (r5 == 0) goto L52
            com.apple.android.music.player.Y0 r4 = r4.f46817b
            r5.r0(r4)
            return
        L52:
            java.lang.String r4 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L58:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void a2() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void b2(p509z3.y r4, com.apple.android.music.model.BaseContentItem r5, com.apple.android.music.player.fragment.AbstractC3902e.c r6) {
            r3 = this;
            java.lang.String r0 = "metadata"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.model.BaseContentItem r0 = r3.f46746Z
            r1 = 0
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getId()
            goto L10
        Lf:
            r0 = r1
        L10:
            r3.f46488E0 = r0
            super.b2(r4, r5, r6)
            boolean r6 = r6.f46761a
            if (r6 == 0) goto L77
            q8.oa r6 = r3.f46499r0
            java.lang.String r0 = "queueSheetBinding"
            if (r6 == 0) goto L73
            com.apple.android.music.model.BaseContentItem r2 = r3.f46818c
            r6.p0(r2)
            q8.oa r6 = r3.f46499r0
            if (r6 == 0) goto L6f
            q8.d8 r6 = r6.f73136Z
            android.widget.ImageView r6 = r6.f72148Y
            com.apple.android.music.model.BaseContentItem r2 = r3.f46818c
            if (r2 == 0) goto L32
            r2 = 1
            goto L33
        L32:
            r2 = 0
        L33:
            r6.setEnabled(r2)
            q8.oa r6 = r3.f46499r0
            if (r6 == 0) goto L6b
            r6.o0(r5)
            android.os.Bundle r4 = r4.f87167J
            if (r4 == 0) goto L48
            java.lang.String r5 = "com.apple.android.music.playback.metadata.ARTIST_ID"
            java.lang.String r4 = r4.getString(r5)
            goto L49
        L48:
            r4 = r1
        L49:
            q8.oa r5 = r3.f46499r0
            if (r5 == 0) goto L67
            r5.setArtistId(r4)
            q8.oa r4 = r3.f46499r0
            if (r4 == 0) goto L63
            r4.n()
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r4 = r3.f2()
            java.lang.String r3 = r3.e2()
            r4.updateContinuePlayingSubtitle(r3)
            return
        L63:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L67:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L6b:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L6f:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L73:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L77:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void c2(p509z3.M r3) {
            r2 = this;
            X3.l r0 = new X3.l
            r1 = 1
            r0.<init>(r2, r1, r3)
            java.util.LinkedList r3 = r2.f46497p0
            if (r3 != 0) goto L1d
            androidx.recyclerview.widget.RecyclerView r3 = r2.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r3 = r3.getItemAnimator()
            if (r3 == 0) goto L1c
            com.apple.android.music.player.fragment.p r1 = new com.apple.android.music.player.fragment.p
            r1.<init>(r2, r0)
            r3.h(r1)
        L1c:
            return
        L1d:
            r3.offer(r0)
            return
    }

    public final void d2(com.apple.android.medialibrary.results.l r5) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r5.getItemCount()
            r2 = 0
        La:
            if (r2 >= r1) goto L18
            com.apple.android.music.model.CollectionItemView r3 = r5.getItemAtIndex(r2)
            if (r3 == 0) goto L15
            r0.add(r3)
        L15:
            int r2 = r2 + 1
            goto La
        L18:
            r5.release()
            C3.h0 r5 = new C3.h0
            r1 = 2
            r5.<init>(r4, r1, r0)
            java.util.LinkedList r0 = r4.f46497p0
            if (r0 != 0) goto L38
            androidx.recyclerview.widget.RecyclerView r0 = r4.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r0 = r0.getItemAnimator()
            if (r0 == 0) goto L37
            com.apple.android.music.player.fragment.r r1 = new com.apple.android.music.player.fragment.r
            r1.<init>(r4, r5)
            r0.h(r1)
        L37:
            return
        L38:
            r0.offer(r5)
            return
    }

    public final java.lang.String e2() {
            r2 = this;
            androidx.fragment.app.t r0 = r2.getActivity()
            r1 = 0
            if (r0 == 0) goto L1c
            J4.x r2 = r2.getMediaBrowser()
            if (r2 == 0) goto L12
            android.os.Bundle r2 = r2.g()
            goto L13
        L12:
            r2 = r1
        L13:
            if (r2 == 0) goto L1c
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_SOURCE_CONTAINER_TITLE"
            java.lang.String r2 = r2.getString(r0)
            return r2
        L1c:
            return r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void f1() {
            r1 = this;
            android.view.View[] r1 = r1.f46487D0
            if (r1 == 0) goto L10
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.ADD
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            android.view.View[] r1 = (android.view.View[]) r1
            com.apple.android.music.player.f1.k(r1)
        L10:
            return
    }

    public final com.apple.android.music.player.queuefa.NewPlayerQueueViewModel f2() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f46490G0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r0 = (com.apple.android.music.player.queuefa.NewPlayerQueueViewModel) r0
            return r0
    }

    public final void g2() {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L2a
            com.apple.android.music.common.BaseActivityFragment r0 = r0.Y0()
            if (r0 != 0) goto L19
            r0 = 1
            r4.f46498q0 = r0
            return
        L19:
            r1 = 0
            r4.f46498q0 = r1
            com.apple.android.music.metrics.a r4 = new com.apple.android.music.metrics.a
            java.lang.String r1 = "NowPlaying"
            java.lang.String r3 = "UpNext"
            r4.<init>(r1, r3, r0)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r4, r2)
        L2a:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r1 = this;
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto Lc
            java.lang.String r0 = "queueMainContent"
            androidx.recyclerview.widget.RecyclerView r1 = r1.f73139c0
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.player.PlayerTransitionImageView m1() {
            r1 = this;
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto Le
            q8.d8 r1 = r1.f73136Z
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72153d0
            java.lang.String r0 = "thumbnail"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Le:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton n1() {
            r1 = this;
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto Le
            q8.t2 r1 = r1.f73138b0
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r1 = r1.f73511Z
            java.lang.String r0 = "mediaRouteButton"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Le:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.view.View[] o1() {
            r0 = this;
            android.view.View[] r0 = r0.f46487D0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r5) {
            r4 = this;
            super.onActivityCreated(r5)
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            Ah.a r0 = r4.f46489F0
            if (r5 == 0) goto L2c
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 != 0) goto L12
            return
        L12:
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            zh.m r5 = r5.k0()
            I3.w r1 = new I3.w
            r2 = 3
            r1.<init>(r4, r2)
            I3.x r2 = new I3.x
            r3 = 5
            r2.<init>(r4, r3)
            Ah.b r4 = r4.bindToUIAndSubscribeSingle(r5, r1, r2)
            r0.c(r4)
            return
        L2c:
            Xh.c r5 = com.apple.android.medialibrary.library.a.f37767F
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$b r1 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$b
            r1.<init>(r4)
            r5.getClass()
            Kh.o r4 = new Kh.o
            r4.<init>(r5, r1)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$c<T> r5 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.c.f46515a
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Hh.i r4 = r4.j(r5, r1)
            r0.c(r4)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void onBottomSheetSlide(float r3) {
            r2 = this;
            boolean r3 = r2.f46506y0
            if (r3 == 0) goto L1e
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r3 = r2.f46504w0
            r0 = 0
            if (r3 == 0) goto L1c
            ea.a r1 = r2.f46501t0
            if (r1 == 0) goto L15
            int r1 = r1.f57197n
            int r1 = r1 + 1
            r3.u1(r1, r0)
            goto L1c
        L15:
            java.lang.String r2 = "adapter"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L1c:
            r2.f46506y0 = r0
        L1e:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            com.apple.android.music.player.e1 r0 = r0.f46816a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
            r0.f46409d0 = r1
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
            r12 = this;
            r0 = 2
            java.lang.String r1 = "inflater"
            kotlin.jvm.internal.l.g(r13, r1)
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r12.f46497p0 = r1
            r1 = 1
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            r12.postponeEnterTransition(r1, r3)
            r1 = 0
            r2 = 1
            if (r15 == 0) goto L29
            java.lang.String r3 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            boolean r4 = r15.containsKey(r3)
            if (r4 == 0) goto L26
            android.os.Parcelable r15 = r15.getParcelable(r3)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46483K0 = r15
        L26:
            r12.f46493l0 = r2
            goto L2b
        L29:
            r12.f46493l0 = r1
        L2b:
            r12.f46503v0 = r1
            ea.a r15 = new ea.a
            android.content.Context r3 = r12.requireContext()
            java.lang.String r4 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            androidx.lifecycle.C r5 = r12.getViewLifecycleOwner()
            java.lang.String r6 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            com.apple.android.music.player.e1 r6 = r12.f46816a
            java.lang.String r7 = "viewController"
            kotlin.jvm.internal.l.f(r6, r7)
            androidx.lifecycle.d0 r7 = r12.f46491H0
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.viewmodel.PlayerActivityViewModel r7 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r7
            r15.<init>(r3, r5, r6, r7)
            r12.f46501t0 = r15
            com.apple.android.music.player.E0 r15 = new com.apple.android.music.player.E0
            ea.a r3 = r12.f46501t0
            r5 = 0
            java.lang.String r6 = "adapter"
            if (r3 == 0) goto L28e
            com.apple.android.music.player.e1 r7 = r12.f46816a
            r15.<init>(r3, r7)
            r12.f46500s0 = r15
            r3 = 2131559547(0x7f0d047b, float:1.8744441E38)
            androidx.databinding.ViewDataBinding r13 = androidx.databinding.g.d(r13, r3, r14, r1, r15)
            q8.oa r13 = (p338q8.AbstractC6046oa) r13
            r12.f46499r0 = r13
            java.lang.String r14 = "queueSheetBinding"
            if (r13 == 0) goto L28a
            q8.d8 r13 = r13.f73136Z
            com.apple.android.music.player.PlayerTransitionImageView r13 = r13.f72153d0
            I3.u r15 = new I3.u
            r15.<init>(r12)
            r13.setOnResourceAction(r15)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L286
            q8.d8 r13 = r13.f73136Z
            com.apple.android.music.player.PlayerTransitionImageView r13 = r13.f72153d0
            I3.v r15 = new I3.v
            r3 = 8
            r15.<init>(r12, r3)
            r13.setOnLoadFailedAction(r15)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L282
            com.apple.android.music.player.Y0 r15 = r12.f46817b
            r13.r0(r15)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L27e
            com.apple.android.music.player.e1 r15 = r12.f46816a
            r13.q0(r15)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L27a
            ea.a r15 = r12.f46501t0
            if (r15 == 0) goto L276
            androidx.recyclerview.widget.RecyclerView r13 = r13.f73139c0
            r13.setAdapter(r15)
            r12.getContext()
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r13 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3
            r13.<init>(r12)
            r12.f46504w0 = r13
            q8.oa r15 = r12.f46499r0
            if (r15 == 0) goto L272
            androidx.recyclerview.widget.RecyclerView r15 = r15.f73139c0
            r15.setLayoutManager(r13)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L26e
            q8.d8 r13 = r13.f73136Z
            android.widget.ImageView r13 = r13.f72148Y
            com.apple.android.music.model.BaseContentItem r15 = r12.f46818c
            if (r15 == 0) goto Ld2
            r15 = r2
            goto Ld3
        Ld2:
            r15 = r1
        Ld3:
            r13.setEnabled(r15)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L26a
            q8.t2 r13 = r13.f73138b0
            android.widget.ImageView r13 = r13.f73516e0
            java.lang.String r15 = "playerQueue"
            kotlin.jvm.internal.l.f(r13, r15)
            r13.setSelected(r2)
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L266
            q8.d8 r15 = r13.f73136Z
            android.widget.LinearLayout r3 = r15.f72152c0
            q8.h8 r7 = r13.f73137a0
            android.view.View r7 = r7.f30564d
            q8.t2 r8 = r13.f73138b0
            android.view.View r8 = r8.f30564d
            android.widget.FrameLayout r13 = r13.f73141e0
            android.widget.ImageView r9 = r15.f72147X
            android.widget.ImageView r10 = r15.f72148Y
            r11 = 6
            android.view.View[] r11 = new android.view.View[r11]
            r11[r1] = r3
            r11[r2] = r7
            r11[r0] = r9
            r3 = 3
            r11[r3] = r10
            r3 = 4
            r11[r3] = r13
            r13 = 5
            r11[r13] = r8
            r12.f46487D0 = r11
            android.view.TextureView r13 = r15.f72154e0
            com.apple.android.music.player.PlayerTransitionImageView r15 = r15.f72153d0
            android.view.View[] r3 = new android.view.View[r0]
            r3[r1] = r15
            r3[r2] = r13
        L11a:
            if (r1 >= r0) goto L12b
            r13 = r3[r1]
            r13.setClipToOutline(r2)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$d r15 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$d
            r15.<init>()
            r13.setOutlineProvider(r15)
            int r1 = r1 + r2
            goto L11a
        L12b:
            android.content.Context r13 = r12.requireContext()
            r15 = 2131100626(0x7f0603d2, float:1.7813639E38)
            r13.getColor(r15)
            r12.w1()
            com.apple.android.music.player.b r13 = new com.apple.android.music.player.b
            com.apple.android.music.player.z0 r15 = new com.apple.android.music.player.z0
            android.content.Context r1 = r12.requireContext()
            kotlin.jvm.internal.l.f(r1, r4)
            ea.a r2 = r12.f46501t0
            if (r2 == 0) goto L262
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r3 = r12.f2()
            r15.<init>(r1, r2, r3)
            r13.<init>(r15)
            r12.f46502u0 = r13
            q8.oa r15 = r12.f46499r0
            if (r15 == 0) goto L25e
            androidx.recyclerview.widget.RecyclerView r15 = r15.f73139c0
            r13.i(r15)
            com.apple.android.music.player.e1 r13 = r12.f46816a
            com.apple.android.music.player.b r15 = r12.f46502u0
            if (r15 == 0) goto L258
            r13.f46402W = r15
            q8.oa r15 = r12.f46499r0
            if (r15 == 0) goto L254
            androidx.recyclerview.widget.RecyclerView r1 = r15.f73139c0
            r13.f46400U = r1
            java.lang.String r13 = "controls"
            android.widget.FrameLayout r15 = r15.f73135Y
            kotlin.jvm.internal.l.f(r15, r13)
            boolean r13 = r15.isLaidOut()
            if (r13 == 0) goto L1a2
            boolean r13 = r15.isLayoutRequested()
            if (r13 != 0) goto L1a2
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L19e
            java.lang.String r1 = "queueMainContent"
            androidx.recyclerview.widget.RecyclerView r13 = r13.f73139c0
            kotlin.jvm.internal.l.f(r13, r1)
            int r15 = r15.getHeight()
            int r1 = r13.getPaddingLeft()
            int r2 = r13.getPaddingTop()
            int r3 = r13.getPaddingRight()
            r13.setPadding(r1, r2, r3, r15)
            goto L1aa
        L19e:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L1a2:
            com.apple.android.music.player.fragment.s r13 = new com.apple.android.music.player.fragment.s
            r13.<init>(r12)
            r15.addOnLayoutChangeListener(r13)
        L1aa:
            java.lang.Object r13 = r12.getEnterTransition()
            boolean r15 = r13 instanceof p433v5.p
            if (r15 == 0) goto L1b5
            v5.p r13 = (p433v5.p) r13
            goto L1b6
        L1b5:
            r13 = r5
        L1b6:
            if (r13 == 0) goto L1c1
            com.apple.android.music.player.fragment.u r15 = new com.apple.android.music.player.fragment.u
            r15.<init>(r13, r12)
            r13.a(r15)
            goto L1c3
        L1c1:
            r12.f46497p0 = r5
        L1c3:
            com.apple.android.music.player.fragment.C r13 = new com.apple.android.music.player.fragment.C
            r13.<init>(r12)
            q8.oa r15 = r12.f46499r0
            if (r15 == 0) goto L250
            androidx.recyclerview.widget.RecyclerView r15 = r15.f73139c0
            r15.j(r13)
            ea.a r15 = r12.f46501t0
            if (r15 == 0) goto L24c
            com.apple.android.music.player.fragment.y r1 = new com.apple.android.music.player.fragment.y
            r1.<init>(r12, r13)
            r15.t(r1)
            com.apple.android.music.player.fragment.B r13 = new com.apple.android.music.player.fragment.B
            r13.<init>(r12)
            com.apple.android.medialibrary.library.MediaLibrary r15 = com.apple.android.medialibrary.library.a.d0()
            Ah.a r1 = r12.f46489F0
            if (r15 == 0) goto L1fb
            com.apple.android.medialibrary.library.a r15 = (com.apple.android.medialibrary.library.a) r15
            Oh.f r2 = Wh.a.f25062c
            Xh.b r15 = r15.f37790t
            Kh.p r15 = r15.i(r2)
            r15.d(r13)
            r1.c(r13)
            goto L21c
        L1fb:
            Xh.c r15 = com.apple.android.medialibrary.library.a.f37767F
            Zc.c r2 = new Zc.c
            r2.<init>(r13, r12)
            r15.getClass()
            Kh.o r13 = new Kh.o
            r13.<init>(r15, r2)
            com.apple.android.music.player.fragment.A<T> r15 = com.apple.android.music.player.fragment.A.f46426a
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r13 = r13.j(r15, r2)
            r1.c(r13)
        L21c:
            q8.oa r13 = r12.f46499r0
            if (r13 == 0) goto L248
            q8.d8 r13 = r13.f73136Z
            com.google.android.material.card.MaterialCardView r13 = r13.f72151b0
            bb.d r15 = new bb.d
            r15.<init>(r12, r0)
            r13.setOnClickListener(r15)
            android.view.View r13 = r12.S1()
            com.apple.android.music.player.fragment.z r15 = new com.apple.android.music.player.fragment.z
            r15.<init>(r12)
            r13.setOnTouchListener(r15)
            q8.oa r12 = r12.f46499r0
            if (r12 == 0) goto L244
            android.view.View r12 = r12.f30564d
            java.lang.String r13 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            return r12
        L244:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L248:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L24c:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L250:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L254:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L258:
            java.lang.String r12 = "itemTouchHelper"
            kotlin.jvm.internal.l.m(r12)
            throw r5
        L25e:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L262:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L266:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L26a:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L26e:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L272:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L276:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L27a:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L27e:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L282:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L286:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L28a:
            kotlin.jvm.internal.l.m(r14)
            throw r5
        L28e:
            kotlin.jvm.internal.l.m(r6)
            throw r5
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            r0 = 0
            r1.f46504w0 = r0
            r0 = 0
            r1.f46503v0 = r0
            Ah.a r0 = r1.f46489F0
            r0.d()
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r0 = r1.f2()
            androidx.lifecycle.MutableLiveData r0 = r0.getDataItems()
            androidx.lifecycle.C r1 = r1.getViewLifecycleOwner()
            r0.removeObservers(r1)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r4) {
            r3 = this;
            super.onHiddenChanged(r4)
            q8.oa r0 = r3.f46499r0
            if (r0 == 0) goto L29
            r1 = r4 ^ 1
            androidx.recyclerview.widget.RecyclerView r0 = r0.f73139c0
            r0.setNestedScrollingEnabled(r1)
            if (r4 == 0) goto L1e
            android.os.Handler r4 = r3.f46813V
            I3.y r0 = new I3.y
            r1 = 3
            r0.<init>(r3, r1)
            r1 = 500(0x1f4, double:2.47E-321)
            r4.postDelayed(r0, r1)
            return
        L1e:
            r4 = 3
            boolean r4 = r3.h1(r4)
            if (r4 == 0) goto L28
            r3.g2()
        L28:
            return
        L29:
            java.lang.String r3 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L17
            r0 = 3
            boolean r0 = r1.h1(r0)
            if (r0 == 0) goto L17
            boolean r0 = r1.f46498q0
            if (r0 == 0) goto L17
            r1.g2()
        L17:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onSaveInstanceState(r4)
            androidx.fragment.app.t r0 = r3.getActivity()
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.isChangingConfigurations()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L19
        L18:
            r0 = r1
        L19:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L2e
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r3 = r3.f46504w0
            if (r3 == 0) goto L29
            android.os.Parcelable r1 = r3.w0()
        L29:
            java.lang.String r3 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            r4.putParcelable(r3, r1)
        L2e:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r3 = r2.f2()
            androidx.lifecycle.MutableLiveData r3 = r3.getDataItems()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            I.E0 r0 = new I.E0
            r1 = 6
            r0.<init>(r2, r1)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            r2.g2()
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final N8.e q1() {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r1 = 0
            if (r0 == 0) goto L2b
            androidx.fragment.app.t r4 = r4.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity"
            kotlin.jvm.internal.l.e(r4, r0)
            com.apple.android.music.common.activity.TopNavigationActivity r4 = (com.apple.android.music.common.activity.TopNavigationActivity) r4
            com.apple.android.music.common.BaseActivityFragment r4 = r4.Y0()
            if (r4 != 0) goto L1f
            N8.b r4 = new N8.b
            r4.<init>()
        L1f:
            N8.e r0 = new N8.e
            java.lang.String r2 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
            java.lang.String r3 = "UpNext"
            r0.<init>(r3, r2, r1, r4)
            return r0
        L2b:
            return r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.common.views.CustomTextView s1() {
            r1 = this;
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto Le
            q8.d8 r1 = r1.f73136Z
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72149Z
            java.lang.String r0 = "miniPlayerSubtitle"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Le:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.common.views.CustomTextView t1() {
            r1 = this;
            q8.oa r1 = r1.f46499r0
            if (r1 == 0) goto Le
            q8.d8 r1 = r1.f73136Z
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72150a0
            java.lang.String r0 = "miniPlayerTitle"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Le:
            java.lang.String r1 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.view.TextureView u1() {
            r2 = this;
            boolean r0 = r2.f46821f
            r1 = 0
            if (r0 == 0) goto L14
            q8.oa r2 = r2.f46499r0
            if (r2 == 0) goto Le
            q8.d8 r2 = r2.f73136Z
            android.view.TextureView r2 = r2.f72154e0
            return r2
        Le:
            java.lang.String r2 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L14:
            return r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final boolean x1() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void y1(int r1) {
            r0 = this;
            super.y1(r1)
            r1 = 1
            r0.f46506y0 = r1
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void z1(int r1) {
            r0 = this;
            super.z1(r1)
            boolean r1 = r0.isResumed()
            if (r1 == 0) goto L16
            boolean r1 = r0.isHidden()
            if (r1 != 0) goto L16
            boolean r1 = r0.f46498q0
            if (r1 == 0) goto L16
            r0.g2()
        L16:
            return
    }
}
