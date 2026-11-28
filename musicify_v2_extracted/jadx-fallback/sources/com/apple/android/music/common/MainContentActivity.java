package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
public final class MainContentActivity extends com.apple.android.music.common.activity.PlayerActivity implements M9.m, M9.r, com.apple.android.music.common.E, B8.b {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final java.lang.Integer[] f40549v1 = null;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final java.lang.String f40550w1 = null;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public p338q8.V f40551q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public M9.h f40552r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final java.util.ArrayList f40553s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40554t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public p289o.b f40555u1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40556a;

        public a(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f40556a = r1
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_CREATE)
        public final void activateMediaPlayerPool() {
                r0 = this;
                Y7.e r0 = Y7.e.f26802a
                r0.getClass()
                r0 = 1
                Y7.e.f26804c = r0
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
                r1 = this;
                java.lang.Integer[] r0 = com.apple.android.music.common.MainContentActivity.f40549v1
                com.apple.android.music.common.MainContentActivity r0 = r1.f40556a
                androidx.lifecycle.D r0 = r0.f61764a
                r0.d(r1)
                Y7.e r1 = Y7.e.f26802a
                r1.getClass()
                r1 = 0
                Y7.e.f26804c = r1
            L11:
                w2.c<com.apple.android.music.playback.controller.SimpleMediaPlayerController> r1 = Y7.e.f26803b
                java.lang.Object r1 = r1.a()
                com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = (com.apple.android.music.playback.controller.SimpleMediaPlayerController) r1
                if (r1 == 0) goto L1f
                r1.release()
                goto L11
            L1f:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40557a;

        public b(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40557a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40557a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40558a;

        public c(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40558a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40558a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40559a;

        public d(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40559a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40559a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40560a;

        public e(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40560a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40560a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40561a;

        public f(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40561a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40561a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40562a;

        public g(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40562a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40562a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40563a;

        public h(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40563a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40563a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40564a;

        public i(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40564a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40564a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainContentActivity f40565a;

        public j(com.apple.android.music.common.MainContentActivity r1) {
                r0 = this;
                r0.f40565a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainContentActivity r0 = r0.f40565a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    static {
            r0 = 2131361906(0x7f0a0072, float:1.8343578E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 2131361889(0x7f0a0061, float:1.8343543E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2131361919(0x7f0a007f, float:1.8343604E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 2131361904(0x7f0a0070, float:1.8343574E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2131364216(0x7f0a0978, float:1.8348263E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r1, r2, r3, r4}
            com.apple.android.music.common.MainContentActivity.f40549v1 = r0
            java.lang.Class<com.apple.android.music.common.MainContentActivity> r0 = com.apple.android.music.common.MainContentActivity.class
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = ".BUNDLE_IS_ACTION_MODE"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.common.MainContentActivity.f40550w1 = r0
            return
    }

    public MainContentActivity() {
            r6 = this;
            r6.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.f40553s1 = r0
            com.apple.android.music.common.MainContentActivity$e r0 = new com.apple.android.music.common.MainContentActivity$e
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.NavTabsViewModel> r3 = com.apple.android.music.common.NavTabsViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.common.MainContentActivity$f r4 = new com.apple.android.music.common.MainContentActivity$f
            r4.<init>(r6)
            com.apple.android.music.common.MainContentActivity$g r5 = new com.apple.android.music.common.MainContentActivity$g
            r5.<init>(r6)
            r1.<init>(r3, r4, r0, r5)
            r6.f40554t1 = r1
            com.apple.android.music.common.MainContentActivity$h r0 = new com.apple.android.music.common.MainContentActivity$h
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            java.lang.Class<com.apple.android.music.common.viewmodel.FamilyViewModel> r3 = com.apple.android.music.common.viewmodel.FamilyViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.common.MainContentActivity$i r3 = new com.apple.android.music.common.MainContentActivity$i
            r3.<init>(r6)
            com.apple.android.music.common.MainContentActivity$j r4 = new com.apple.android.music.common.MainContentActivity$j
            r4.<init>(r6)
            r1.<init>(r2, r3, r0, r4)
            return
    }

    @Override // com.apple.android.music.common.E
    public final java.lang.String B() {
            r2 = this;
            com.apple.android.music.common.BaseActivityFragment r2 = r2.j1()
            boolean r0 = r2 instanceof com.apple.android.music.common.E
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.common.E r2 = (com.apple.android.music.common.E) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L14
            java.lang.String r2 = r2.B()
            return r2
        L14:
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void C0() {
            r1 = this;
            super.C0()
            M9.o r0 = M9.o.b()
            r0.getClass()
            r0 = 2131361920(0x7f0a0080, float:1.8343606E38)
            M9.o.d(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void D0(com.apple.android.medialibrary.playlist.events.f r4) {
            r3 = this;
            com.apple.android.music.common.BaseActivityFragment r3 = r3.j1()
            if (r3 == 0) goto L4f
            boolean r0 = r3.isDetached()
            if (r0 == 0) goto Ld
            goto L4f
        Ld:
            androidx.lifecycle.f0 r0 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "defaultCreationExtras"
            u3.d r3 = B3.b.b(r3, r2, r0, r1, r3)
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r0 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L47
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r3 = r3.a(r1, r0)
            com.apple.android.music.viewmodel.c r3 = (com.apple.android.music.viewmodel.c) r3
            r0 = 58
            r3.notifyEvent(r0, r4)
            return
        L47:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
        L4f:
            return
    }

    @Override // B8.b
    public final void E(B8.a r6) {
            r5 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r6, r0)
            B8.a$a r6 = r6.f965a
            java.util.Objects.toString(r6)
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DownloadError:"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            int r1 = com.apple.android.music.utils.f1.f51264a
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r2 = "yyyy-MM-dd HH:mm:ss.z"
            r1.<init>(r2)
            java.util.Date r2 = new java.util.Date
            long r3 = java.lang.System.currentTimeMillis()
            r2.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r1 = r1.format(r2)
            r3.append(r1)
            java.lang.String r1 = ": "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DF:Finish:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.String r2 = "DH_1"
            p080dc.c.d(r2, r0, r1)
            int[] r0 = com.apple.android.music.download.controller.a.b.f43036a
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            r1 = 0
            if (r6 == r0) goto Ld4
            r0 = 2
            if (r6 == r0) goto Lbd
            r0 = 3
            if (r6 == r0) goto La6
            r0 = 4
            if (r6 == r0) goto L8f
            r0 = 5
            if (r6 == r0) goto L77
            r6 = r1
            r0 = r6
            goto L10d
        L77:
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018471(0x7f140527, float:1.967525E38)
            java.lang.String r6 = r6.getString(r0)
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2132019685(0x7f1409e5, float:1.9677712E38)
            java.lang.String r0 = r0.getString(r2)
            goto L10d
        L8f:
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018292(0x7f140474, float:1.9674887E38)
            java.lang.String r6 = r6.getString(r0)
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2132018288(0x7f140470, float:1.9674878E38)
            java.lang.String r0 = r0.getString(r2)
            goto L10d
        La6:
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018293(0x7f140475, float:1.9674889E38)
            java.lang.String r6 = r6.getString(r0)
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2132018289(0x7f140471, float:1.967488E38)
            java.lang.String r0 = r0.getString(r2)
            goto L10d
        Lbd:
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018295(0x7f140477, float:1.9674893E38)
            java.lang.String r6 = r6.getString(r0)
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2132018291(0x7f140473, float:1.9674885E38)
            java.lang.String r0 = r0.getString(r2)
            goto L10d
        Ld4:
            java.lang.String r6 = p202ja.J.a()
            android.content.res.Resources r2 = r5.getResources()
            r3 = 2130903055(0x7f03000f, float:1.7412917E38)
            java.lang.String[] r2 = r2.getStringArray(r3)
            r0 = r2[r0]
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            if (r6 == 0) goto Lf7
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018296(0x7f140478, float:1.9674895E38)
            java.lang.String r6 = r6.getString(r0)
            goto L102
        Lf7:
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018294(0x7f140476, float:1.967489E38)
            java.lang.String r6 = r6.getString(r0)
        L102:
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2132018290(0x7f140472, float:1.9674882E38)
            java.lang.String r0 = r0.getString(r2)
        L10d:
            if (r6 == 0) goto L118
            com.apple.android.music.commerce.fragments.b$c r1 = new com.apple.android.music.commerce.fragments.b$c
            r1.<init>()
            r1.f40223a = r6
            r1.f40224b = r0
        L118:
            if (r1 == 0) goto L11d
            r5.l0(r1)
        L11d:
            return
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity
    public final void E0() {
            r27 = this;
            r0 = r27
            r1 = 1
            super.E0()
            q8.V r2 = r0.f40551q1
            if (r2 == 0) goto L106
            q8.yf r2 = r2.f71286X
            com.google.android.material.appbar.CollapsingToolbarLayout r2 = r2.f74003c0
            A6.m r3 = new A6.m
            r3.<init>()
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            x2.E.d.m(r2, r3)
            com.apple.android.music.common.z r2 = com.apple.android.music.common.EnumC3570z.HOME
            java.lang.String r2 = r2.p()
            com.apple.android.music.common.z r3 = com.apple.android.music.common.EnumC3570z.NEW
            java.lang.String r3 = r3.p()
            com.apple.android.music.common.z r4 = com.apple.android.music.common.EnumC3570z.RADIO
            java.lang.String r4 = r4.p()
            com.apple.android.music.common.z r5 = com.apple.android.music.common.EnumC3570z.LIBRARY
            java.lang.String r5 = r5.p()
            com.apple.android.music.common.z r6 = com.apple.android.music.common.EnumC3570z.SEARCH
            java.lang.String r6 = r6.p()
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6}
            android.content.res.Resources r3 = r0.getResources()
            r4 = 2131034143(0x7f05001f, float:1.7678795E38)
            boolean r3 = r3.getBoolean(r4)
            r4 = 0
        L46:
            r5 = 5
            if (r4 >= r5) goto L106
            r5 = r2[r4]
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = 2131362151(0x7f0a0167, float:1.8344074E38)
            android.view.View r7 = r0.findViewById(r7)
            if (r7 != 0) goto L60
            r7 = 2131362150(0x7f0a0166, float:1.8344072E38)
            android.view.View r7 = r0.findViewById(r7)
        L60:
            r7.findViewsWithText(r6, r5, r1)
            java.util.Iterator r5 = r6.iterator()
            java.lang.String r6 = "iterator(...)"
            kotlin.jvm.internal.l.f(r5, r6)
        L6c:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lfd
            java.lang.Object r6 = r5.next()
            java.lang.String r7 = "next(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            android.view.View r6 = (android.view.View) r6
            boolean r7 = r6 instanceof android.widget.TextView
            if (r7 == 0) goto L6c
            g8.a r8 = new g8.a
            android.widget.TextView r6 = (android.widget.TextView) r6
            float r5 = r6.getTextSize()
            android.content.Context r7 = r6.getContext()
            float r5 = com.apple.android.music.utils.f1.c(r5, r7)
            r9 = 4294967296(0x100000000, double:2.121995791E-314)
            long r11 = O1.q.p(r9, r5)
            r25 = r11
            r12 = r9
            r9 = r25
            r11 = 2131296287(0x7f09001f, float:1.8210486E38)
            r15 = r12
            r13 = 0
            r12 = 28
            r7 = r1
            r17 = r2
            r1 = r15
            r8.<init>(r9, r11, r12, r13)
            r5 = r3 ^ 1
            r9 = 0
            r10 = 2
            com.apple.android.music.utils.i1.q(r6, r9, r8, r5, r10)
            int r8 = r6.getId()
            r11 = 2131363885(0x7f0a082d, float:1.8347591E38)
            if (r11 != r8) goto Lc1
            r11 = 2131363884(0x7f0a082c, float:1.834759E38)
        Lc1:
            android.view.ViewParent r6 = r6.getParent()
            boolean r8 = r6 instanceof android.view.ViewGroup
            if (r8 == 0) goto Lcc
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            goto Lcd
        Lcc:
            r6 = r9
        Lcd:
            if (r6 == 0) goto Ld4
            android.view.View r6 = r6.findViewById(r11)
            goto Ld5
        Ld4:
            r6 = r9
        Ld5:
            boolean r8 = r6 instanceof android.widget.TextView
            if (r8 == 0) goto L100
            g8.a r18 = new g8.a
            android.widget.TextView r6 = (android.widget.TextView) r6
            float r8 = r6.getTextSize()
            android.content.Context r11 = r6.getContext()
            float r8 = com.apple.android.music.utils.f1.c(r8, r11)
            long r19 = O1.q.p(r1, r8)
            r21 = 2131296287(0x7f09001f, float:1.8210486E38)
            r23 = 0
            r22 = 28
            r18.<init>(r19, r21, r22, r23)
            r1 = r18
            com.apple.android.music.utils.i1.q(r6, r9, r1, r5, r10)
            goto L100
        Lfd:
            r7 = r1
            r17 = r2
        L100:
            int r4 = r4 + r7
            r1 = r7
            r2 = r17
            goto L46
        L106:
            return
    }

    @Override // com.apple.android.music.common.E
    public final long G() {
            r2 = this;
            com.apple.android.music.common.BaseActivityFragment r2 = r2.j1()
            boolean r0 = r2 instanceof com.apple.android.music.common.E
            if (r0 == 0) goto Lb
            com.apple.android.music.common.E r2 = (com.apple.android.music.common.E) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 == 0) goto L13
            long r0 = r2.G()
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity
    public final void L0() {
            r4 = this;
            super.L0()
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.MainContentActivity$setUpViewModel$1 r1 = new com.apple.android.music.common.MainContentActivity$setUpViewModel$1
            r1.<init>(r4)
            r2 = 32
            r0.observeAttribute(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.MainContentActivity$setUpViewModel$2 r1 = new com.apple.android.music.common.MainContentActivity$setUpViewModel$2
            r1.<init>(r4)
            r3 = 24
            r0.observeAttribute(r3, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.MainContentActivity$setUpViewModel$3 r1 = new com.apple.android.music.common.MainContentActivity$setUpViewModel$3
            r1.<init>(r4)
            r3 = 29
            r0.observeAttribute(r3, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.MainContentActivity$setUpViewModel$4 r1 = new com.apple.android.music.common.MainContentActivity$setUpViewModel$4
            r1.<init>(r4)
            r0.observeAttribute(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.MainContentActivity$setUpViewModel$5 r1 = new com.apple.android.music.common.MainContentActivity$setUpViewModel$5
            r1.<init>(r4)
            r4 = 75
            r0.observeEvent(r4, r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d
    public final boolean R() {
            r4 = this;
            q8.V r0 = r4.f40551q1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            java.lang.String r3 = "dialogView"
            com.apple.android.music.common.views.DialogFrameLayout r0 = r0.f71289a0
            kotlin.jvm.internal.l.f(r0, r3)
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto L1c
            androidx.fragment.app.H r0 = r4.M()
            boolean r0 = r0.Q()
            goto L37
        L1c:
            M9.h r0 = r4.f40552r1
            androidx.fragment.app.H r3 = r4.M()
            androidx.navigation.fragment.NavHostFragment r0 = r0.a(r3)
            if (r0 == 0) goto L36
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            if (r0 == 0) goto L36
            boolean r0 = r0.Q()
            if (r0 != r1) goto L36
            r0 = r1
            goto L37
        L36:
            r0 = r2
        L37:
            if (r0 == 0) goto L3a
            return r2
        L3a:
            M9.h r0 = r4.f40552r1
            androidx.fragment.app.H r2 = r4.M()
            androidx.navigation.fragment.NavHostFragment r0 = r0.a(r2)
            r2 = 0
            if (r0 == 0) goto L50
            androidx.fragment.app.G r3 = r0.getChildFragmentManager()
            if (r3 == 0) goto L50
            androidx.fragment.app.o r3 = r3.f30903y
            goto L51
        L50:
            r3 = r2
        L51:
            if (r3 != 0) goto L54
            goto L6c
        L54:
            android.os.Bundle r3 = r3.getArguments()
            if (r3 == 0) goto L60
            java.lang.String r2 = "playActivityFeatureName"
            java.lang.String r2 = r3.getString(r2)
        L60:
            O4.J r0 = r0.d1()
            com.apple.android.music.common.k0 r3 = new com.apple.android.music.common.k0
            r3.<init>(r2, r4)
            r0.a(r3)
        L6c:
            super.R()
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void U0(boolean r2) {
            r1 = this;
            q8.V r1 = r1.f40551q1
            if (r1 == 0) goto Lb
            q8.yf r0 = r1.f71286X
            if (r0 == 0) goto Lb
            android.widget.FrameLayout r0 = r0.f74001a0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r1 == 0) goto L10
            q8.yf r1 = r1.f71286X
        L10:
            if (r2 == 0) goto L19
            if (r0 == 0) goto L20
            r1 = 0
            r0.setVisibility(r1)
            return
        L19:
            if (r0 == 0) goto L20
            r1 = 8
            r0.setVisibility(r1)
        L20:
            return
    }

    @Override // M9.r
    public final androidx.navigation.fragment.NavHostFragment b() {
            r1 = this;
            M9.h r0 = r1.f40552r1
            androidx.fragment.app.H r1 = r1.M()
            androidx.navigation.fragment.NavHostFragment r1 = r0.a(r1)
            return r1
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
            r4 = this;
            q8.V r0 = r4.f40551q1
            if (r0 != 0) goto L9
            boolean r4 = super.e0()
            return r4
        L9:
            com.apple.android.music.common.views.DialogFrameLayout r0 = r0.f71289a0
            java.lang.String r1 = "dialogView"
            kotlin.jvm.internal.l.f(r0, r1)
            int r0 = r0.getChildCount()
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L7a
            androidx.fragment.app.H r0 = r4.M()
            r3 = 2131362558(0x7f0a02fe, float:1.83449E38)
            androidx.fragment.app.o r0 = r0.D(r3)
            boolean r3 = r0 instanceof com.apple.android.music.common.fragment.C3464a
            if (r3 == 0) goto L32
            r3 = r0
            com.apple.android.music.common.fragment.a r3 = (com.apple.android.music.common.fragment.C3464a) r3
            boolean r3 = r3.onBackPressed()
            if (r3 == 0) goto L32
            goto Lf4
        L32:
            M9.i r3 = M9.i.a()
            r3.getClass()
            com.apple.android.music.common.activity.BaseActivity r3 = D1.v.j(r4)
            if (r3 != 0) goto L40
            r3 = r1
        L40:
            if (r3 != 0) goto L44
            goto Lf4
        L44:
            androidx.fragment.app.H r3 = r3.M()
            boolean r3 = r3.Q()
            if (r3 == 0) goto L50
            goto Lf4
        L50:
            android.os.Bundle r0 = r0.getArguments()
            java.lang.String r3 = "finishEnterTransition"
            r0.getInt(r3)
            java.lang.String r3 = "finishExitTransition"
            r0.getInt(r3)
            com.apple.android.music.common.activity.BaseActivity r4 = D1.v.j(r4)
            if (r4 != 0) goto L65
            goto L66
        L65:
            r1 = r4
        L66:
            if (r1 != 0) goto L6a
            goto Lf4
        L6a:
            androidx.fragment.app.H r4 = r1.M()
            boolean r0 = r4.Q()
            if (r0 == 0) goto L76
            goto Lf4
        L76:
            r4.T()
            return r2
        L7a:
            M9.h r0 = r4.f40552r1
            androidx.fragment.app.H r3 = r4.M()
            androidx.navigation.fragment.NavHostFragment r0 = r0.a(r3)
            if (r0 == 0) goto L8e
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            if (r0 == 0) goto L8e
            androidx.fragment.app.o r1 = r0.f30903y
        L8e:
            boolean r0 = r1 instanceof Da.a
            if (r0 == 0) goto Le8
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r4.f41243Z0
            if (r0 == 0) goto La0
            int r0 = r0.f54409n0
            r3 = 3
            if (r0 != r3) goto La0
            boolean r4 = super.e0()
            return r4
        La0:
            r4 = r1
            Da.a r4 = (Da.a) r4
            r4.onBackPressed()
            boolean r0 = r1 instanceof com.apple.android.music.search2.RecentlySearchedFragment
            if (r0 != 0) goto Lb2
            boolean r0 = r1 instanceof com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment
            if (r0 != 0) goto Lb2
            boolean r0 = r1 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment
            if (r0 == 0) goto Lf4
        Lb2:
            M9.o r0 = M9.o.b()
            android.content.Context r4 = r4.getContext()
            r0.getClass()
            com.apple.android.music.common.activity.BaseActivity r0 = D1.v.j(r4)
            if (r0 == 0) goto Lce
            androidx.fragment.app.H r0 = r0.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto Lce
            goto Lf4
        Lce:
            androidx.navigation.fragment.NavHostFragment r4 = M9.p.g(r4)
            if (r4 != 0) goto Ld5
            goto Lf4
        Ld5:
            androidx.fragment.app.G r0 = r4.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto Le0
            goto Lf4
        Le0:
            O4.J r4 = r4.d1()
            r4.f()
            return r2
        Le8:
            boolean r0 = r1 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto Lf5
            com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
            boolean r0 = r1.onBackPressed()
            if (r0 == 0) goto Lf5
        Lf4:
            return r2
        Lf5:
            boolean r4 = super.e0()
            return r4
    }

    @Override // p212k.d, p212k.e
    public final void g(p289o.b r2) {
            r1 = this;
            java.lang.String r0 = "actionMode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0 = 23
            r1.K0(r0, r2)
            return
    }

    public final com.apple.android.music.common.BaseActivityFragment j1() {
            r3 = this;
            androidx.navigation.fragment.NavHostFragment r3 = r3.b()
            r0 = 0
            if (r3 == 0) goto L6c
            boolean r1 = r3.isAdded()
            if (r1 != 0) goto Le
            goto L6c
        Le:
            O4.J r1 = r3.d1()     // Catch: java.lang.IllegalStateException -> L6c
            R4.m r1 = r1.f14735b     // Catch: java.lang.IllegalStateException -> L6c
            O4.T r1 = r1.f16906s     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.Class<M9.l> r2 = M9.l.class
            r1.getClass()     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.String r2 = O4.T.a.a(r2)     // Catch: java.lang.IllegalStateException -> L6c
            O4.S r1 = r1.b(r2)     // Catch: java.lang.IllegalStateException -> L6c
            M9.l r1 = (M9.l) r1     // Catch: java.lang.IllegalStateException -> L6c
            O4.U r1 = r1.b()     // Catch: java.lang.IllegalStateException -> L6c
            Qj.l0 r1 = r1.f14702e     // Catch: java.lang.IllegalStateException -> L6c
            Qj.j0 r1 = r1.f16135a     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.IllegalStateException -> L6c
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.Object r1 = p042bi.v.m0(r1)     // Catch: java.lang.IllegalStateException -> L6c
            O4.s r1 = (O4.C1808s) r1     // Catch: java.lang.IllegalStateException -> L6c
            if (r1 == 0) goto L3e
            java.lang.String r1 = r1.f14725f     // Catch: java.lang.IllegalStateException -> L6c
            goto L3f
        L3e:
            r1 = r0
        L3f:
            if (r1 == 0) goto L4a
            androidx.fragment.app.G r2 = r3.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.o r1 = r2.E(r1)     // Catch: java.lang.IllegalStateException -> L6c
            goto L4b
        L4a:
            r1 = r0
        L4b:
            boolean r2 = r1 instanceof com.apple.android.music.collection.fragment.DialogHostFragment     // Catch: java.lang.IllegalStateException -> L6c
            if (r2 == 0) goto L5c
            com.apple.android.music.collection.fragment.DialogHostFragment r1 = (com.apple.android.music.collection.fragment.DialogHostFragment) r1     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.G r3 = r1.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.String r1 = r1.f38415a     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.o r3 = r3.E(r1)     // Catch: java.lang.IllegalStateException -> L6c
            goto L62
        L5c:
            androidx.fragment.app.G r3 = r3.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.o r3 = r3.f30903y     // Catch: java.lang.IllegalStateException -> L6c
        L62:
            boolean r1 = r3 instanceof com.apple.android.music.common.BaseActivityFragment     // Catch: java.lang.IllegalStateException -> L6c
            if (r1 == 0) goto L69
            com.apple.android.music.common.BaseActivityFragment r3 = (com.apple.android.music.common.BaseActivityFragment) r3     // Catch: java.lang.IllegalStateException -> L6c
            return r3
        L69:
            java.util.Objects.toString(r3)     // Catch: java.lang.IllegalStateException -> L6c
        L6c:
            return r0
    }

    public final void k1(boolean r5) {
            r4 = this;
            q8.V r0 = r4.f40551q1
            if (r0 == 0) goto Lb
            q8.yf r0 = r0.f71286X
            if (r0 == 0) goto Lb
            com.apple.android.music.common.views.CustomTextView r0 = r0.f74002b0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.apple.android.music.common.BaseActivityFragment r1 = r4.j1()
            boolean r2 = r1 instanceof com.apple.android.music.library.fragments.LibraryActivityFragment
            r3 = 0
            if (r2 != 0) goto L1c
            boolean r1 = r1 instanceof com.apple.android.music.library2.LibraryTabbedContentFragment
            if (r1 == 0) goto L1a
            goto L1c
        L1a:
            r1 = r3
            goto L1d
        L1c:
            r1 = 1
        L1d:
            if (r5 == 0) goto L34
            if (r1 != 0) goto L22
            goto L34
        L22:
            if (r0 == 0) goto L2e
            r5 = 2132019107(0x7f1407a3, float:1.967654E38)
            java.lang.CharSequence r4 = r4.getText(r5)
            r0.setText(r4)
        L2e:
            if (r0 == 0) goto L3a
            r0.setVisibility(r3)
            return
        L34:
            if (r0 == 0) goto L3a
            r4 = 4
            r0.setVisibility(r4)
        L3a:
            return
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r21) {
            r20 = this;
            r3 = r20
            r6 = r21
            r7 = 0
            super.onCreate(r21)
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r8 = "getDecorView(...)"
            kotlin.jvm.internal.l.f(r0, r8)
            int r1 = r0.getSystemUiVisibility()
            android.content.res.Resources r2 = r3.getResources()
            r4 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r2 = r2.getBoolean(r4)
            if (r2 == 0) goto L29
            r4 = 1792(0x700, float:2.511E-42)
            goto L2b
        L29:
            r4 = 1024(0x400, float:1.435E-42)
        L2b:
            r1 = r1 | r4
            r0.setSystemUiVisibility(r1)
            Jc.a.e(r0, r3)
            android.view.LayoutInflater r0 = r3.getLayoutInflater()
            q8.W2 r1 = androidx.databinding.g.f30585b
            r4 = 2131558464(0x7f0d0040, float:1.8742245E38)
            r9 = 0
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r0, r4, r9, r7, r1)
            q8.V r0 = (p338q8.V) r0
            r3.f40551q1 = r0
            java.lang.String r10 = "intent_destination_id"
            java.lang.String r11 = "getIntent(...)"
            if (r0 == 0) goto L2d3
            android.view.View r1 = r0.f30564d
            r3.setContentView(r1)
            java.lang.String r4 = "composeView"
            androidx.compose.ui.platform.ComposeView r5 = r0.f71287Y
            kotlin.jvm.internal.l.f(r5, r4)
            com.apple.android.music.commerce.activities.p.T(r5)
            if (r2 == 0) goto L68
            r0.g0(r3)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r3.f41240W0
            r0.p0(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r3.f41241X0
            r0.o0(r2)
        L68:
            r0 = 2131362149(0x7f0a0165, float:1.834407E38)
            android.view.View r2 = r3.findViewById(r0)
            com.google.android.material.bottomnavigation.BottomNavigationView r2 = (com.google.android.material.bottomnavigation.BottomNavigationView) r2
            if (r2 != 0) goto L7a
            android.view.View r0 = r1.findViewById(r0)
            r2 = r0
            com.google.android.material.bottomnavigation.BottomNavigationView r2 = (com.google.android.material.bottomnavigation.BottomNavigationView) r2
        L7a:
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r3.f41164p0
            if (r0 != 0) goto L80
            r3.f41164p0 = r2
        L80:
            java.util.ArrayList r0 = r3.f40553s1
            java.lang.Integer[] r1 = com.apple.android.music.common.MainContentActivity.f40549v1
            r2 = 5
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.util.Collections.addAll(r0, r1)
            android.content.Intent r1 = r3.getIntent()
            kotlin.jvm.internal.l.f(r1, r11)
            android.content.Intent r2 = r3.getIntent()
            android.os.Bundle r2 = r2.getExtras()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            if (r2 == 0) goto La5
            r4.putAll(r2)
        La5:
            java.lang.String r5 = "social_profile_offboard"
            boolean r12 = r1.getBooleanExtra(r5, r7)
            r4.putBoolean(r5, r12)
            java.lang.String r5 = "intent_nav_argument_bundle"
            android.os.Bundle r12 = r1.getBundleExtra(r5)
            if (r12 == 0) goto Lbf
            if (r2 == 0) goto Lbf
            android.os.Bundle r1 = r1.getBundleExtra(r5)
            r2.putAll(r1)
        Lbf:
            com.google.android.material.bottomnavigation.BottomNavigationView r5 = r3.f41164p0
            androidx.fragment.app.H r2 = r3.M()
            android.content.Intent r1 = r3.getIntent()
            M9.h r12 = new M9.h
            r12.<init>()
            if (r6 == 0) goto Lda
            java.lang.String r13 = "intent_fragment_key_id"
            int r13 = r6.getInt(r13, r7)
            r5.setSelectedItemId(r13)
            goto Lf9
        Lda:
            r13 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r14 = r1.getIntExtra(r10, r13)
            java.lang.String r15 = "intent_start_navigation_tab"
            int r15 = r1.getIntExtra(r15, r13)
            if (r15 == r13) goto Lf6
            r5.setSelectedItemId(r15)
            int r13 = r5.getSelectedItemId()
            if (r13 == r15) goto Lf9
            r5.setSelectedItemId(r14)
            goto Lf9
        Lf6:
            r5.setSelectedItemId(r14)
        Lf9:
            if (r6 == 0) goto L103
            java.lang.String r13 = "initial_fragment"
            java.lang.String r13 = r6.getString(r13, r9)
            r12.f12341c = r13
        L103:
            r13 = 2131363888(0x7f0a0830, float:1.8347598E38)
            r12.f12342d = r13
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r0 = r0.iterator()
        L111:
            boolean r15 = r0.hasNext()
            if (r15 == 0) goto L12d
            java.lang.Object r15 = r0.next()
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r7 = r5.getSelectedItemId()
            int r9 = r15.intValue()
            if (r7 == r9) goto L12a
            r14.add(r15)
        L12a:
            r7 = 0
            r9 = 0
            goto L111
        L12d:
            int r0 = r5.getSelectedItemId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14.add(r0)
            java.util.Iterator r0 = r14.iterator()
        L13c:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L255
            java.lang.Object r7 = r0.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r9 = r7.intValue()
            java.lang.String r9 = com.apple.android.music.common.EnumC3570z.e(r9)
            androidx.fragment.app.o r15 = r2.E(r9)
            if (r15 != 0) goto L158
            r15 = 1
            goto L159
        L158:
            r15 = 0
        L159:
            int r13 = r7.intValue()
            androidx.fragment.app.o r16 = r2.E(r9)
            androidx.navigation.fragment.NavHostFragment r16 = (androidx.navigation.fragment.NavHostFragment) r16
            if (r16 != 0) goto L186
            boolean r17 = r2.Q()
            if (r17 != 0) goto L186
            r17 = r0
            com.apple.android.music.common.K0 r0 = new com.apple.android.music.common.K0
            r0.<init>()
            r18 = r14
            androidx.fragment.app.a r14 = new androidx.fragment.app.a
            r14.<init>(r2)
            r19 = r15
            r6 = 1
            r15 = 2131363888(0x7f0a0830, float:1.8347598E38)
            r14.d(r15, r0, r9, r6)
            r14.i()
            goto L191
        L186:
            r17 = r0
            r18 = r14
            r19 = r15
            r15 = 2131363888(0x7f0a0830, float:1.8347598E38)
            r0 = r16
        L191:
            androidx.navigation.fragment.FragmentNavigator r6 = new androidx.navigation.fragment.FragmentNavigator
            androidx.fragment.app.G r14 = r0.getChildFragmentManager()
            r6.<init>(r3, r14, r15)
            M9.l r14 = new M9.l
            androidx.fragment.app.G r15 = r0.getChildFragmentManager()
            r14.<init>(r3, r15)
            O4.J r15 = r0.d1()
            R4.m r15 = r15.f14735b
            O4.T r15 = r15.f16906s
            r15.a(r6)
            O4.J r6 = r0.d1()
            R4.m r6 = r6.f14735b
            O4.T r6 = r6.f16906s
            r6.a(r14)
            O4.J r6 = r0.d1()
            O4.K r6 = r6.c()
            r14 = 2131820547(0x7f110003, float:1.9273812E38)
            O4.H r14 = r6.b(r14)
            R4.q r15 = r14.f14644g
            r15.d(r13)
            r15 = 2131820546(0x7f110002, float:1.927381E38)
            O4.H r6 = r6.b(r15)
            r14.u(r6)
            switch(r13) {
                case 2131361889: goto L1ec;
                case 2131361904: goto L1e8;
                case 2131361906: goto L1e4;
                case 2131361919: goto L1e0;
                case 2131364216: goto L1dc;
                default: goto L1da;
            }
        L1da:
            r6 = -1
            goto L1ef
        L1dc:
            r6 = 2131364218(0x7f0a097a, float:1.8348267E38)
            goto L1ef
        L1e0:
            r6 = 2131364131(0x7f0a0923, float:1.834809E38)
            goto L1ef
        L1e4:
            r6 = 2131363599(0x7f0a070f, float:1.8347011E38)
            goto L1ef
        L1e8:
            r6 = 2131363536(0x7f0a06d0, float:1.8346884E38)
            goto L1ef
        L1ec:
            r6 = 2131362160(0x7f0a0170, float:1.8344093E38)
        L1ef:
            R4.o r13 = r14.f14633b
            r13.f16919e = r6
            r6 = 0
            r13.f16916b = r6
            O4.J r13 = r0.d1()
            R4.m r13 = r13.f14735b
            r13.r(r14, r4)
            java.util.HashMap<java.lang.Integer, java.lang.String> r13 = M9.h.f12338e
            r13.put(r7, r9)
            java.util.HashSet<androidx.navigation.fragment.NavHostFragment> r9 = r12.f12340b
            r9.add(r0)
            int r9 = r5.getSelectedItemId()
            int r14 = r7.intValue()
            if (r9 != r14) goto L22b
            androidx.fragment.app.o r0 = r2.f30903y
            if (r0 != 0) goto L21e
            int r0 = r7.intValue()
            r12.b(r2, r0)
        L21e:
            java.lang.String r0 = r12.f12341c
            if (r0 != 0) goto L24a
            java.lang.Object r0 = r13.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            r12.f12341c = r0
            goto L24a
        L22b:
            boolean r7 = r2.Q()
            if (r7 != 0) goto L24a
            if (r19 == 0) goto L23f
            androidx.fragment.app.a r7 = new androidx.fragment.app.a
            r7.<init>(r2)
            r7.l(r0)
            r7.i()
            goto L24a
        L23f:
            androidx.fragment.app.a r7 = new androidx.fragment.app.a
            r7.<init>(r2)
            r7.l(r0)
            r7.i()
        L24a:
            r6 = r21
            r0 = r17
            r14 = r18
            r13 = 2131363888(0x7f0a0830, float:1.8347598E38)
            goto L13c
        L255:
            r18 = r14
            r6 = 0
            int r0 = r5.getSelectedItemId()
            java.util.HashMap<java.lang.Integer, java.lang.String> r4 = M9.h.f12338e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r12.f12339a = r0
            M9.f r0 = new M9.f
            r0.<init>(r12, r2, r3)
            r5.setOnNavigationItemSelectedListener(r0)
            java.util.Iterator r0 = r18.iterator()
        L276:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L2ac
            java.lang.Object r4 = r0.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.String r4 = com.apple.android.music.common.EnumC3570z.e(r4)
            androidx.fragment.app.o r4 = r2.E(r4)
            androidx.navigation.fragment.NavHostFragment r4 = (androidx.navigation.fragment.NavHostFragment) r4
            O4.J r7 = r4.d1()
            boolean r7 = r7.d(r1)
            if (r7 == 0) goto L276
            O4.J r4 = r4.d1()
            R4.m r4 = r4.f14735b
            O4.H r4 = r4.g()
            R4.q r4 = r4.f14644g
            int r4 = r4.f16926c
            r5.setSelectedItemId(r4)
            goto L276
        L2ac:
            M9.g r0 = new M9.g
            r1 = r12
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r2.b(r0)
            androidx.fragment.app.o r0 = r2.f30903y
            boolean r2 = r0 instanceof androidx.navigation.fragment.NavHostFragment
            if (r2 != 0) goto L2be
            goto L2c6
        L2be:
            androidx.navigation.fragment.NavHostFragment r0 = (androidx.navigation.fragment.NavHostFragment) r0
            java.lang.String r0 = r0.getTag()
            r1.f12339a = r0
        L2c6:
            r3.f40552r1 = r1
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r3.f41164p0
            I3.M r1 = new I3.M
            r1.<init>(r3)
            r0.setOnNavigationItemReselectedListener(r1)
            goto L2d4
        L2d3:
            r6 = r9
        L2d4:
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r8)
            Jc.a.e(r0, r3)
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "KEY_CARRIER_COLD_START"
            r2 = 0
            r0.getBooleanExtra(r1, r2)
            android.content.Intent r0 = r3.getIntent()
            boolean r0 = r0.getBooleanExtra(r1, r2)
            if (r0 == 0) goto L316
            D1.v.e()
            Pb.a r0 = p243lb.b.c()
            com.apple.android.music.common.activity.h r1 = new com.apple.android.music.common.activity.h
            r1.<init>(r3, r2)
            r0.f15360b = r1
            com.apple.android.music.common.activity.i r1 = new com.apple.android.music.common.activity.i
            r1.<init>()
            r0.f15361c = r1
            r0.b()
            android.content.Intent r0 = r3.getIntent()
            r0.removeExtra(r10)
            goto L339
        L316:
            if (r21 != 0) goto L335
            android.content.Intent r0 = r3.getIntent()
            kotlin.jvm.internal.l.f(r0, r11)
            java.io.Serializable r0 = com.apple.android.music.utils.ExtensionsKt.m(r10, r0)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r0
            android.content.Intent r1 = r3.getIntent()
            kotlin.jvm.internal.l.f(r1, r11)
            java.lang.String r2 = "dialog_overlay"
            java.io.Serializable r1 = com.apple.android.music.utils.ExtensionsKt.m(r2, r1)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r1
            goto L336
        L335:
            r0 = r6
        L336:
            java.util.Objects.toString(r0)
        L339:
            Qj.k0 r0 = com.apple.android.music.common.activity.F.f41212a
            androidx.lifecycle.D r0 = r3.f61764a
            java.lang.String r1 = "lifecycle"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.common.MainContentActivity$a r1 = new com.apple.android.music.common.MainContentActivity$a
            r1.<init>(r3)
            r0.a(r1)
            if (r21 == 0) goto L385
            java.lang.String r0 = com.apple.android.music.common.MainContentActivity.f40550w1
            r1 = r21
            r2 = 0
            boolean r0 = r1.getBoolean(r0, r2)
            if (r0 == 0) goto L385
            o.b r0 = r3.f40555u1
            if (r0 != 0) goto L385
            com.apple.android.music.common.BaseActivityFragment r0 = r3.j1()
            boolean r1 = r0 instanceof o.b.a
            if (r1 == 0) goto L367
            r9 = r0
            o.b$a r9 = (o.b.a) r9
            goto L368
        L367:
            r9 = r6
        L368:
            if (r9 == 0) goto L385
            k.f r0 = r3.O()
            o.b r0 = r0.s(r9)
            r3.f40555u1 = r0
            if (r0 == 0) goto L385
            com.apple.android.music.common.ActivityViewModel r1 = r3.f41155J0
            r2 = 24
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r1 = r1.getAttributeValue(r2, r4)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.o(r1)
        L385:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = com.apple.android.music.utils.StoreListener.f51181k
            if (r0 == 0) goto L397
            O.g1 r1 = new O.g1
            r2 = 6
            r1.<init>(r3, r2)
            com.apple.android.music.common.MainContentActivity$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.MainContentActivity$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r0.observe(r3, r2)
        L397:
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60715K
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3c6
            ja.E0 r0 = p202ja.C5107c.f()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r5 = p202ja.C5107c.f60716L
            java.lang.Object r0 = r0.d(r5, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3c5
            goto L3c6
        L3c5:
            return
        L3c6:
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 3
            r0.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132018249(0x7f140449, float:1.96748E38)
            java.lang.String r5 = r3.getString(r5)
            com.apple.android.music.common.activity.n r6 = new com.apple.android.music.common.activity.n
            r6.<init>()
            r4.<init>(r5, r6)
            r0.add(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132018248(0x7f140448, float:1.9674797E38)
            java.lang.String r5 = r3.getString(r5)
            com.apple.android.music.common.activity.o r6 = new com.apple.android.music.common.activity.o
            r6.<init>()
            r4.<init>(r5, r6)
            r0.add(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132018244(0x7f140444, float:1.967479E38)
            java.lang.String r5 = r3.getString(r5)
            com.apple.android.music.common.activity.p r6 = new com.apple.android.music.common.activity.p
            r6.<init>(r3)
            r4.<init>(r5, r6)
            r0.add(r4)
            r4 = 2132018253(0x7f14044d, float:1.9674807E38)
            java.lang.String r4 = r3.getString(r4)
            r5 = 2132018250(0x7f14044a, float:1.9674801E38)
            java.lang.String r5 = r3.getString(r5)
            r3.n0(r4, r0, r5)
            ja.E0 r0 = p202ja.C5107c.f()
            r0.h(r2, r1)
            ja.E0 r0 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60716L
            r0.h(r2, r1)
            return
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r2 = this;
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L2a
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L2a
            s8.a r0 = r0.f43007b
            if (r0 == 0) goto L2a
            android.util.ArrayMap<B8.b, Ah.b> r0 = r0.f75455a
            boolean r1 = r0.containsKey(r2)
            if (r1 == 0) goto L2a
            java.lang.Object r0 = r0.remove(r2)
            Ah.b r0 = (Ah.b) r0
            if (r0 == 0) goto L2a
            r0.dispose()
        L2a:
            super.onDestroy()
            return
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int r4, android.view.KeyEvent r5) {
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L28
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L66
            androidx.fragment.app.H r0 = r3.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L1d
            goto L66
        L1d:
            androidx.fragment.app.H r0 = r3.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L28
            goto L66
        L28:
            int r0 = r5.getKeyCode()
            r1 = 24
            if (r0 == r1) goto L38
            int r0 = r5.getKeyCode()
            r1 = 25
            if (r0 != r1) goto L61
        L38:
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r3.getSystemService(r0)
            boolean r1 = r0 instanceof android.media.AudioManager
            if (r1 == 0) goto L45
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            goto L46
        L45:
            r0 = 0
        L46:
            if (r0 == 0) goto L61
            r1 = 3
            int r2 = r0.getStreamMaxVolume(r1)
            int r0 = r0.getStreamVolume(r1)
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.a()
            if (r1 == 0) goto L61
            Z9.a r1 = r1.b()
            float r0 = (float) r0
            float r2 = (float) r2
            float r0 = r0 / r2
            r1.setVolume(r0)
        L61:
            boolean r3 = super.onKeyUp(r4, r5)     // Catch: java.lang.IllegalStateException -> L66
            return r3
        L66:
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public final void onNewIntent(android.content.Intent r8) {
            r7 = this;
            java.lang.String r0 = "intent_destination_id"
            java.lang.String r1 = "intent_start_navigation_tab"
            java.lang.String r2 = "newIntent"
            kotlin.jvm.internal.l.g(r8, r2)
            super.onNewIntent(r8)
            java.lang.ClassLoader r2 = r7.getClassLoader()
            r8.setExtrasClassLoader(r2)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()
            J9.a r2 = r2.f37876H
            if (r2 == 0) goto L22
            r2 = 88
            r7.A0(r2)
        L22:
            android.os.Bundle r2 = r8.getExtras()
            if (r2 == 0) goto La6
            java.lang.String r2 = "intent_close_offers_if_subscribed"
            r3 = 0
            boolean r2 = r8.getBooleanExtra(r2, r3)
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            Qb.a.j()
            boolean r4 = Qb.a.j()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "onNewIntent: closeOffers? "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r6 = ", isSubscribed?"
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "MainContentActivity"
            R6.b.f(r5, r4, r3)
            if (r2 == 0) goto L61
            boolean r2 = Qb.a.j()
            if (r2 == 0) goto L61
            r7.Z()
        L61:
            android.os.Bundle r7 = r8.getExtras()
            r8 = 2131361889(0x7f0a0061, float:1.8343543E38)
            r2 = 1
            if (r7 == 0) goto L75
            boolean r3 = r7.containsKey(r1)     // Catch: java.lang.Exception -> L81
            if (r3 != r2) goto L75
            r7.getInt(r1, r8)     // Catch: java.lang.Exception -> L81
            goto La6
        L75:
            if (r7 == 0) goto La6
            boolean r1 = r7.containsKey(r0)     // Catch: java.lang.Exception -> L81
            if (r1 != r2) goto La6
            r7.getInt(r0, r8)     // Catch: java.lang.Exception -> L81
            goto La6
        L81:
            r0 = move-exception
            r7 = r0
            r4 = r7
            W6.a r0 = R6.b.f16945b
            if (r0 != 0) goto L89
            goto L92
        L89:
            java.lang.String r2 = "MainContentActivity"
            java.lang.String r3 = "MainActivity - Exception when reading serializable from bundle"
            r1 = 5
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
        L92:
            boolean r7 = p202ja.C5107c.g()
            if (r7 == 0) goto La6
            com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            java.lang.Throwable r8 = new java.lang.Throwable
            java.lang.String r0 = "MainActivity - Exception when reading serializable from bundle"
            r8.<init>(r0, r4)
            r7.recordException(r8)
        La6:
            return
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "savedInstanceState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onRestoreInstanceState(r2)
            r2 = 79
            r1.A0(r2)
            return
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
            r1 = this;
            super.onResume()
            android.content.Intent r1 = r1.getIntent()
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r0 = "intent_destination_id"
            java.io.Serializable r1 = com.apple.android.music.utils.ExtensionsKt.m(r0, r1)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r1
            return
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r2.f41164p0
            int r0 = r0.getSelectedItemId()
            java.lang.String r1 = "intent_fragment_key_id"
            r3.putInt(r1, r0)
            o.b r0 = r2.f40555u1
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            java.lang.String r1 = com.apple.android.music.common.MainContentActivity.f40550w1
            r3.putBoolean(r1, r0)
            M9.h r2 = r2.f40552r1
            java.lang.String r0 = "initial_fragment"
            java.lang.String r2 = r2.f12341c
            r3.putString(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.PlayerActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r5 = this;
            super.onStart()
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r5.f41164p0
            androidx.lifecycle.d0 r1 = r5.f40554t1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.common.NavTabsViewModel r2 = (com.apple.android.music.common.NavTabsViewModel) r2
            androidx.lifecycle.H r2 = r2.getGetBottomTabsLiveData()
            com.apple.android.music.common.e0 r3 = new com.apple.android.music.common.e0
            r4 = 0
            r3.<init>(r0, r4, r5)
            com.apple.android.music.common.MainContentActivity$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.MainContentActivity$sam$androidx_lifecycle_Observer$0
            r0.<init>(r3)
            r2.observe(r5, r0)
            java.lang.Object r0 = r1.getValue()
            com.apple.android.music.common.NavTabsViewModel r0 = (com.apple.android.music.common.NavTabsViewModel) r0
            r0.getTabs()
            com.apple.android.music.common.MainContentActivity$b r0 = new com.apple.android.music.common.MainContentActivity$b
            r0.<init>(r5)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ExplicitSettingViewModel> r3 = com.apple.android.music.common.ExplicitSettingViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.common.MainContentActivity$c r3 = new com.apple.android.music.common.MainContentActivity$c
            r3.<init>(r5)
            com.apple.android.music.common.MainContentActivity$d r4 = new com.apple.android.music.common.MainContentActivity$d
            r4.<init>(r5)
            r1.<init>(r2, r3, r0, r4)
            java.lang.Object r0 = r1.getValue()
            com.apple.android.music.common.ExplicitSettingViewModel r0 = (com.apple.android.music.common.ExplicitSettingViewModel) r0
            java.lang.Boolean r0 = r0.getCurrentExplicitSettingUsed()
            boolean r2 = p202ja.U.c()
            if (r0 == 0) goto L60
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L5f
            goto L60
        L5f:
            return
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r3 = 45
            r5.K0(r3, r0)
            java.lang.Object r5 = r1.getValue()
            com.apple.android.music.common.ExplicitSettingViewModel r5 = (com.apple.android.music.common.ExplicitSettingViewModel) r5
            r5.setCurrentExplicitSettingUsed(r2)
            return
    }

    @Override // p212k.d, p212k.e
    public final void p(p289o.b r2) {
            r1 = this;
            java.lang.String r0 = "actionMode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0 = 23
            r1.K0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final android.view.View y0() {
            r0 = this;
            q8.V r0 = r0.f40551q1
            if (r0 == 0) goto L7
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.f71288Z
            return r0
        L7:
            r0 = 0
            return r0
    }
}
