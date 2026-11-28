package com.apple.android.music.sdk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/sdk/SDKLandingFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKLandingFragment extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.sdk.SdkLandingViewModel.d f48747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f48748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f48749d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48750a = null;

        static {
                com.apple.android.music.sdk.SdkLandingViewModel$b[] r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = com.apple.android.music.sdk.SdkLandingViewModel.b.TOKEN_FETCH_FAILED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = com.apple.android.music.sdk.SdkLandingViewModel.b.NO_SUBSCRIPTION     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = com.apple.android.music.sdk.SdkLandingViewModel.b.CONSENT_DENIED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = com.apple.android.music.sdk.SdkLandingViewModel.b.SIGN_IN_CANCELLED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.sdk.SDKLandingFragment.a.f48750a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment f48751d;

        public b(com.apple.android.music.sdk.SDKLandingFragment r1) {
                r0 = this;
                r0.f48751d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r2 = this;
                Ca.d r0 = Ca.d.USER_CANCELLED
                com.apple.android.music.sdk.SDKLandingFragment r2 = r2.f48751d
                android.content.Intent r0 = com.apple.android.music.sdk.SDKLandingFragment.e1(r0)
                r1 = 0
                r2.d1(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKLandingFragment$onViewCreated$3", f = "SDKLandingFragment.kt", l = {85}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O4.C1808s f48753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment f48754c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SDKLandingFragment$onViewCreated$3$1", f = "SDKLandingFragment.kt", l = {86}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48755a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment f48756b;

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0569a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment f48757a;

                public C0569a(com.apple.android.music.sdk.SDKLandingFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f48757a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                        r10 = this;
                        com.apple.android.music.sdk.SdkLandingViewModel$e r11 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r11
                        com.apple.android.music.sdk.SDKLandingFragment r10 = r10.f48757a
                        com.apple.android.music.sdk.SdkLandingViewModel$b r12 = r11.f48774f
                        java.util.Objects.toString(r12)
                        r12 = -1
                        com.apple.android.music.sdk.SdkLandingViewModel$b r0 = r11.f48774f
                        if (r0 == 0) goto L67
                        int[] r11 = com.apple.android.music.sdk.SDKLandingFragment.a.f48750a
                        int r0 = r0.ordinal()
                        r11 = r11[r0]
                        r0 = 1
                        if (r11 == r0) goto L5d
                        r12 = 2
                        r0 = 0
                        if (r11 == r12) goto L53
                        r12 = 3
                        if (r11 == r12) goto L48
                        r12 = 4
                        if (r11 != r12) goto L42
                        gc.d r11 = p144gc.d.d()
                        android.content.Context r12 = r10.requireContext()
                        r11.getClass()
                        boolean r11 = p144gc.d.f(r12)
                        if (r11 == 0) goto L37
                        Ca.d r11 = Ca.d.USER_CANCELLED
                        goto L39
                    L37:
                        Ca.d r11 = Ca.d.TOKEN_FETCH_ERROR
                    L39:
                        android.content.Intent r11 = com.apple.android.music.sdk.SDKLandingFragment.e1(r11)
                        r10.d1(r0, r11)
                        goto Lc6
                    L42:
                        ai.n r10 = new ai.n
                        r10.<init>()
                        throw r10
                    L48:
                        Ca.d r11 = Ca.d.USER_CANCELLED
                        android.content.Intent r11 = com.apple.android.music.sdk.SDKLandingFragment.e1(r11)
                        r10.d1(r0, r11)
                        goto Lc6
                    L53:
                        Ca.d r11 = Ca.d.NO_SUBSCRIPTION
                        android.content.Intent r11 = com.apple.android.music.sdk.SDKLandingFragment.e1(r11)
                        r10.d1(r0, r11)
                        goto Lc6
                    L5d:
                        Ca.d r11 = Ca.d.TOKEN_FETCH_ERROR
                        android.content.Intent r11 = com.apple.android.music.sdk.SDKLandingFragment.e1(r11)
                        r10.d1(r12, r11)
                        goto Lc6
                    L67:
                        com.apple.android.music.sdk.SdkLandingViewModel$c r0 = r11.f48773e
                        if (r0 == 0) goto L8f
                        android.content.Intent r11 = new android.content.Intent
                        r11.<init>()
                        java.lang.String r1 = "music_user_token"
                        java.lang.String r2 = r0.f48764a
                        r11.putExtra(r1, r2)
                        java.lang.String r0 = r0.f48765b
                        java.lang.String r1 = "music_storefront"
                        r11.putExtra(r1, r0)
                        lb.b r0 = D1.v.e()
                        java.lang.String r0 = r0.k()
                        java.lang.String r1 = "apple_music_storefront"
                        r11.putExtra(r1, r0)
                        r10.d1(r12, r11)
                        goto Lc6
                    L8f:
                        boolean r11 = r11.f48771c
                        if (r11 == 0) goto Lc6
                        java.lang.String r11 = r10.f48748c
                        kotlin.Pair r12 = new kotlin.Pair
                        java.lang.String r0 = "sdk_app_name"
                        r12.<init>(r0, r11)
                        java.lang.String r11 = r10.f48749d
                        kotlin.Pair r0 = new kotlin.Pair
                        java.lang.String r1 = "sdk_app_package"
                        r0.<init>(r1, r11)
                        kotlin.Pair[] r11 = new kotlin.Pair[]{r12, r0}
                        android.os.Bundle r11 = p352r2.c.a(r11)
                        O4.w r10 = E1.M.g(r10)
                        O4.L r0 = new O4.L
                        r4 = 0
                        r5 = 0
                        r1 = 1
                        r2 = 0
                        r3 = -1
                        r6 = r3
                        r7 = r3
                        r8 = r3
                        r9 = r3
                        r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                        r12 = 2131364207(0x7f0a096f, float:1.8348245E38)
                        r1 = 0
                        r10.e(r12, r11, r0, r1)
                    Lc6:
                        kotlin.Unit r10 = kotlin.Unit.f62964a
                        return r10
                }
            }

            public a(com.apple.android.music.sdk.SDKLandingFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKLandingFragment.c.a> r2) {
                    r0 = this;
                    r0.f48756b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.sdk.SDKLandingFragment$c$a r1 = new com.apple.android.music.sdk.SDKLandingFragment$c$a
                    com.apple.android.music.sdk.SDKLandingFragment r0 = r0.f48756b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.sdk.SDKLandingFragment$c$a r0 = (com.apple.android.music.sdk.SDKLandingFragment.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f48755a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 == r2) goto L11
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L11:
                    p020ai.r.b(r5)
                    goto L34
                L15:
                    p020ai.r.b(r5)
                    com.apple.android.music.sdk.SDKLandingFragment r5 = r4.f48756b
                    androidx.lifecycle.d0 r1 = r5.f48746a
                    java.lang.Object r1 = r1.getValue()
                    com.apple.android.music.sdk.SdkLandingViewModel r1 = (com.apple.android.music.sdk.SdkLandingViewModel) r1
                    Qj.x0 r1 = r1.getState()
                    com.apple.android.music.sdk.SDKLandingFragment$c$a$a r3 = new com.apple.android.music.sdk.SDKLandingFragment$c$a$a
                    r3.<init>(r5)
                    r4.f48755a = r2
                    java.lang.Object r4 = r1.collect(r3, r4)
                    if (r4 != r0) goto L34
                    return r0
                L34:
                    ai.h r4 = new ai.h
                    r4.<init>()
                    throw r4
            }
        }

        public c(O4.C1808s r1, com.apple.android.music.sdk.SDKLandingFragment r2, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SDKLandingFragment.c> r3) {
                r0 = this;
                r0.f48753b = r1
                r0.f48754c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.sdk.SDKLandingFragment$c r2 = new com.apple.android.music.sdk.SDKLandingFragment$c
                O4.s r0 = r1.f48753b
                com.apple.android.music.sdk.SDKLandingFragment r1 = r1.f48754c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.sdk.SDKLandingFragment$c r0 = (com.apple.android.music.sdk.SDKLandingFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48752a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2d
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                com.apple.android.music.sdk.SDKLandingFragment$c$a r1 = new com.apple.android.music.sdk.SDKLandingFragment$c$a
                com.apple.android.music.sdk.SDKLandingFragment r3 = r5.f48754c
                r4 = 0
                r1.<init>(r3, r4)
                r5.f48752a = r2
                O4.s r2 = r5.f48753b
                java.lang.Object r5 = androidx.lifecycle.P.b(r2, r6, r1, r5)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment f48758a;

        public d(com.apple.android.music.sdk.SDKLandingFragment r1) {
                r0 = this;
                r0.f48758a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.sdk.SDKLandingFragment r0 = r0.f48758a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment.d f48759a;

        public e(com.apple.android.music.sdk.SDKLandingFragment.d r1) {
                r0 = this;
                r0.f48759a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.sdk.SDKLandingFragment$d r0 = r0.f48759a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48760a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f48760a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48760a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48761a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f48761a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48761a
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SDKLandingFragment f48762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48763b;

        public h(com.apple.android.music.sdk.SDKLandingFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48762a = r1
                r0.f48763b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48763b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.sdk.SDKLandingFragment r2 = r2.f48762a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public SDKLandingFragment() {
            r5 = this;
            r0 = 2131560359(0x7f0d07a7, float:1.8746088E38)
            r5.<init>(r0)
            com.apple.android.music.sdk.SDKLandingFragment$d r0 = new com.apple.android.music.sdk.SDKLandingFragment$d
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.sdk.SDKLandingFragment$e r2 = new com.apple.android.music.sdk.SDKLandingFragment$e
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.sdk.SdkLandingViewModel> r2 = com.apple.android.music.sdk.SdkLandingViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.sdk.SDKLandingFragment$f r2 = new com.apple.android.music.sdk.SDKLandingFragment$f
            r2.<init>(r0)
            com.apple.android.music.sdk.SDKLandingFragment$g r3 = new com.apple.android.music.sdk.SDKLandingFragment$g
            r3.<init>(r0)
            com.apple.android.music.sdk.SDKLandingFragment$h r4 = new com.apple.android.music.sdk.SDKLandingFragment$h
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f48746a = r0
            java.lang.String r0 = ""
            r5.f48748c = r0
            return
    }

    public static android.content.Intent e1(Ca.d r2) {
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "music_user_token_error"
            int r2 = r2.a()
            android.content.Intent r2 = r0.putExtra(r1, r2)
            java.lang.String r0 = "putExtra(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public final void d1(int r5, android.content.Intent r6) {
            r4 = this;
            androidx.lifecycle.d0 r0 = r4.f48746a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.sdk.SdkLandingViewModel r0 = (com.apple.android.music.sdk.SdkLandingViewModel) r0
            boolean r0 = r0.processResult()
            if (r0 != 0) goto Lf
            return
        Lf:
            android.os.Bundle r0 = r4.getArguments()
            if (r0 == 0) goto L1c
            java.lang.String r1 = "sdk_auth_result_key"
            java.lang.String r0 = r0.getString(r1)
            goto L1d
        L1c:
            r0 = 0
        L1d:
            if (r0 == 0) goto L3c
            androidx.fragment.app.t r1 = r4.requireActivity()
            androidx.fragment.app.H r1 = r1.M()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "sdk_auth_result_code"
            r2.putInt(r3, r5)
            java.lang.String r5 = "sdk_auth_result_data"
            r2.putParcelable(r5, r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r1.g0(r0, r2)
            goto L4d
        L3c:
            com.apple.android.music.navigation.deeplink.A r0 = com.apple.android.music.navigation.deeplink.A.f45557a
            androidx.fragment.app.t r1 = r4.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.getClass()
            com.apple.android.music.navigation.deeplink.A.c(r5, r6, r1)
        L4d:
            O4.w r4 = E1.M.g(r4)
            R4.m r4 = r4.f14735b
            r5 = 2131364208(0x7f0a0970, float:1.8348247E38)
            r6 = 1
            r4.l(r5, r6)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            r2 = 2132082719(0x7f15001f, float:1.980556E38)
            r0 = 0
            r1.setStyle(r0, r2)
            r1.setCancelable(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            super.onViewCreated(r7, r8)
            android.os.Bundle r7 = r6.getArguments()
            r8 = 0
            if (r7 == 0) goto L16
            java.lang.String r0 = "sdk_app_package"
            java.lang.String r7 = r7.getString(r0)
            goto L17
        L16:
            r7 = r8
        L17:
            r6.f48749d = r7
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L26
            java.lang.String r1 = "sdk_app_name"
            java.lang.String r0 = r0.getString(r1)
            goto L27
        L26:
            r0 = r8
        L27:
            if (r7 == 0) goto L54
            int r1 = r7.length()
            if (r1 != 0) goto L30
            goto L54
        L30:
            android.content.Context r1 = r6.requireContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r7 = r1.getApplicationInfo(r7, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            java.lang.String r1 = "getApplicationInfo(...)"
            kotlin.jvm.internal.l.f(r7, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.Context r1 = r6.requireContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            java.lang.CharSequence r7 = r1.getApplicationLabel(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            java.lang.String r7 = r7.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            goto L59
        L54:
            if (r0 != 0) goto L58
            java.lang.String r0 = ""
        L58:
            r7 = r0
        L59:
            r6.f48748c = r7
            com.apple.android.music.sdk.SdkLandingViewModel$d r7 = new com.apple.android.music.sdk.SdkLandingViewModel$d
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L6a
            java.lang.String r1 = "developer_token"
            java.lang.String r0 = r0.getString(r1)
            goto L6b
        L6a:
            r0 = r8
        L6b:
            android.os.Bundle r1 = r6.getArguments()
            if (r1 == 0) goto L78
            java.lang.String r2 = "buyParams"
            java.lang.String r1 = r1.getString(r2)
            goto L79
        L78:
            r1 = r8
        L79:
            java.lang.String r2 = r6.f48749d
            r3 = 0
            if (r2 == 0) goto L9d
            int r4 = r2.length()
            if (r4 != 0) goto L85
            goto L9d
        L85:
            android.content.Context r4 = r6.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            android.content.pm.PackageManager r5 = r4.getPackageManager()
            java.lang.String r4 = r4.getPackageName()
            int r2 = r5.checkSignatures(r4, r2)
            if (r2 != 0) goto L9d
            r3 = 1
        L9d:
            r7.<init>(r0, r1, r3)
            r6.f48747b = r7
            e.m r7 = r6.requireComponentDialog()
            e.y r7 = r7.f57035c
            androidx.lifecycle.C r0 = r6.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.sdk.SDKLandingFragment$b r2 = new com.apple.android.music.sdk.SDKLandingFragment$b
            r2.<init>(r6)
            r7.a(r0, r2)
            Ca.c r7 = new Ca.c
            r0 = 0
            r7.<init>(r6, r0)
            java.lang.String r0 = "sdk_approve_access_consent"
            p221k8.V.e(r6, r0, r7)
            O4.w r7 = E1.M.g(r6)
            R4.m r7 = r7.f14735b
            r0 = 2131364208(0x7f0a0970, float:1.8348247E38)
            O4.s r7 = r7.e(r0)
            androidx.lifecycle.C r0 = r6.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.sdk.SDKLandingFragment$c r1 = new com.apple.android.music.sdk.SDKLandingFragment$c
            r1.<init>(r7, r6, r8)
            r7 = 3
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            androidx.lifecycle.d0 r7 = r6.f48746a
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.sdk.SdkLandingViewModel r7 = (com.apple.android.music.sdk.SdkLandingViewModel) r7
            com.apple.android.music.sdk.SdkLandingViewModel$d r6 = r6.f48747b
            if (r6 == 0) goto Lf5
            r7.execute(r6)
            return
        Lf5:
            java.lang.String r6 = "request"
            kotlin.jvm.internal.l.m(r6)
            throw r8
    }
}
