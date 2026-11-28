package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowFragment;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "LN8/r;", "Lcom/apple/android/music/common/J0;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowFragment extends com.apple.android.music.common.fragment.TopNavigationEpoxyFragment implements N8.r, com.apple.android.music.common.J0 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final com.apple.android.music.model.notifications.BannerTargetLocation f45070d0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController f45071H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public X8.C2737v f45072L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.library.fragments.C3635s f45073M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.E1 f45074Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.n f45075T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.apple.android.music.library3.C3688h f45076U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.listennow.J f45077V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.listennow.H f45078W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public java.lang.String f45079X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.airbnb.epoxy.r f45080Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p020ai.t f45081Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Nj.J0 f45082a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p020ai.t f45083b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Nj.J0 f45084c0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f45085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.listennow.ListenNowFragment.a f45086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45087h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45089k;
    public final p020ai.t l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p338q8.L4 f45090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.listennow.ListenNowEpoxyController f45091y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ActivityC2871t f45092a;

        public a(androidx.fragment.app.ActivityC2871t r1) {
                r0 = this;
                r0.<init>()
                r0.f45092a = r1
                return
        }

        @Override // androidx.lifecycle.C
        public final androidx.lifecycle.AbstractC2922u getLifecycle() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f45092a
                androidx.lifecycle.D r0 = r0.f61764a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45093a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NONE     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.listennow.ListenNowFragment.b.f45093a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p278n8.a<p200j8.B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45094b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$concertLocationCollectorDelegate$1$1", f = "ListenNowFragment.kt", l = {144}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.apple.android.music.listennow.ListenNowFragment.c f45095a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f45096b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment.c f45097c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f45098d;

            public a(com.apple.android.music.listennow.ListenNowFragment.c r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowFragment.c.a> r2) {
                    r0 = this;
                    r0.f45097c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f45096b = r2
                    int r2 = r1.f45098d
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f45098d = r2
                    com.apple.android.music.listennow.ListenNowFragment$c r2 = r1.f45097c
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public c(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45094b = r1
                r0.<init>()
                return
        }

        public final java.lang.Object c(p200j8.B r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r4 = this;
                boolean r0 = r6 instanceof com.apple.android.music.listennow.ListenNowFragment.c.a
                if (r0 == 0) goto L13
                r0 = r6
                com.apple.android.music.listennow.ListenNowFragment$c$a r0 = (com.apple.android.music.listennow.ListenNowFragment.c.a) r0
                int r1 = r0.f45098d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f45098d = r1
                goto L18
            L13:
                com.apple.android.music.listennow.ListenNowFragment$c$a r0 = new com.apple.android.music.listennow.ListenNowFragment$c$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f45096b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f45098d
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                com.apple.android.music.listennow.ListenNowFragment$c r4 = r0.f45095a
                p020ai.r.b(r6)
                goto L42
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                p020ai.r.b(r6)
                r0.f45095a = r4
                r0.f45098d = r3
                java.util.concurrent.atomic.AtomicReference<T> r6 = r4.f65777a
                r6.set(r5)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                if (r5 != r1) goto L42
                return r1
            L42:
                com.apple.android.music.listennow.ListenNowFragment r4 = r4.f45094b
                com.apple.android.music.model.notifications.BannerTargetLocation r5 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
                com.apple.android.music.listennow.ListenNowViewModel r4 = r4.D1()
                r4.loadRecommendations(r3)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                j8.B r1 = (p200j8.B) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p278n8.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45099b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$isMotionEnabledCollectorDelegate$1$1", f = "ListenNowFragment.kt", l = {118}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.apple.android.music.listennow.ListenNowFragment.d f45100a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f45101b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f45102c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment.d f45103d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f45104e;

            public a(com.apple.android.music.listennow.ListenNowFragment.d r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowFragment.d.a> r2) {
                    r0 = this;
                    r0.f45103d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f45102c = r2
                    int r2 = r1.f45104e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f45104e = r2
                    com.apple.android.music.listennow.ListenNowFragment$d r2 = r1.f45103d
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public d(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45099b = r1
                r0.<init>()
                return
        }

        public final java.lang.Object c(boolean r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
                r10 = this;
                boolean r0 = r12 instanceof com.apple.android.music.listennow.ListenNowFragment.d.a
                if (r0 == 0) goto L13
                r0 = r12
                com.apple.android.music.listennow.ListenNowFragment$d$a r0 = (com.apple.android.music.listennow.ListenNowFragment.d.a) r0
                int r1 = r0.f45104e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f45104e = r1
                goto L18
            L13:
                com.apple.android.music.listennow.ListenNowFragment$d$a r0 = new com.apple.android.music.listennow.ListenNowFragment$d$a
                r0.<init>(r10, r12)
            L18:
                java.lang.Object r12 = r0.f45102c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f45104e
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                boolean r11 = r0.f45101b
                com.apple.android.music.listennow.ListenNowFragment$d r10 = r0.f45100a
                p020ai.r.b(r12)
                goto L4a
            L2b:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L33:
                p020ai.r.b(r12)
                java.lang.Boolean r12 = java.lang.Boolean.valueOf(r11)
                r0.f45100a = r10
                r0.f45101b = r11
                r0.f45104e = r3
                java.util.concurrent.atomic.AtomicReference<T> r0 = r10.f65777a
                r0.set(r12)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                if (r12 != r1) goto L4a
                return r1
            L4a:
                com.apple.android.music.listennow.ListenNowFragment r12 = r10.f45099b
                com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
                com.apple.android.music.listennow.ListenNowViewModel r12 = r12.D1()
                androidx.lifecycle.H r12 = r12.getRecommendationsLiveResult()
                java.lang.Object r12 = r12.getValue()
                com.apple.android.music.common.T0 r12 = (com.apple.android.music.common.T0) r12
                if (r12 == 0) goto Lf3
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                com.apple.android.music.common.U0 r1 = r12.f40702a
                r2 = 0
                if (r1 != r0) goto L66
                goto L67
            L66:
                r12 = r2
            L67:
                if (r12 == 0) goto Lf3
                T r12 = r12.f40704c
                r4 = r12
                java.util.List r4 = (java.util.List) r4
                com.apple.android.music.listennow.ListenNowFragment r3 = r10.f45099b
                com.apple.android.music.listennow.ListenNowViewModel r10 = r3.D1()
                androidx.lifecycle.H r10 = r10.getUserSocialProfileLiveResult()
                java.lang.Object r10 = r10.getValue()
                com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
                if (r10 == 0) goto L86
                T r10 = r10.f40704c
                com.apple.android.music.mediaapi.models.SocialProfile r10 = (com.apple.android.music.mediaapi.models.SocialProfile) r10
                r5 = r10
                goto L87
            L86:
                r5 = r2
            L87:
                com.apple.android.music.viewmodel.SocialBadgingViewModel r10 = r3.B1()
                androidx.lifecycle.H r10 = r10.getSocialBadgingLiveResult()
                java.lang.Object r10 = r10.getValue()
                com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
                if (r10 == 0) goto L9d
                T r10 = r10.f40704c
                java.util.Map r10 = (java.util.Map) r10
                r6 = r10
                goto L9e
            L9d:
                r6 = r2
            L9e:
                com.apple.android.music.listennow.ListenNowViewModel r10 = r3.D1()
                androidx.lifecycle.H r10 = r10.getLiveEventInflectionPointsLiveResult()
                java.lang.Object r10 = r10.getValue()
                com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
                if (r10 == 0) goto Lb4
                T r10 = r10.f40704c
                java.util.Map r10 = (java.util.Map) r10
                r7 = r10
                goto Lb5
            Lb4:
                r7 = r2
            Lb5:
                Q7.n$a r10 = Q7.n.f15730a
                com.apple.android.music.listennow.ListenNowViewModel r12 = r3.D1()
                androidx.lifecycle.H r12 = r12.getUpsellBannerLiveResult()
                java.lang.Object r12 = r12.getValue()
                com.apple.android.music.common.T0 r12 = (com.apple.android.music.common.T0) r12
                if (r12 == 0) goto Lcc
                T r12 = r12.f40704c
                R7.a r12 = (R7.a) r12
                goto Lcd
            Lcc:
                r12 = r2
            Lcd:
                r10.getClass()
                com.apple.android.music.model.BaseCollectionItemView r8 = Q7.n.a.e(r12)
                com.apple.android.music.listennow.b r9 = new com.apple.android.music.listennow.b
                ai.t r10 = r3.f45083b0
                boolean r12 = r10.isInitialized()
                if (r12 == 0) goto Led
                java.lang.Object r10 = r10.getValue()
                com.apple.android.music.listennow.ListenNowFragment$c r10 = (com.apple.android.music.listennow.ListenNowFragment.c) r10
                java.util.concurrent.atomic.AtomicReference<T> r10 = r10.f65777a
                java.lang.Object r10 = r10.get()
                r2 = r10
                j8.B r2 = (p200j8.B) r2
            Led:
                r9.<init>(r11, r2)
                r3.F1(r4, r5, r6, r7, r8, r9)
            Lf3:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45105a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p073d5.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45106a;

            public a(com.apple.android.music.listennow.ListenNowFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f45106a = r1
                    return
            }

            @Override // p073d5.b
            public final void a(int r1, int r2) {
                    r0 = this;
                    if (r1 != 0) goto La
                    r1 = 1
                    if (r2 != r1) goto La
                    com.apple.android.music.listennow.ListenNowFragment r0 = r0.f45106a
                    r0.scrollToTop()
                La:
                    return
            }

            @Override // p073d5.b
            public final void b(int r1, int r2) {
                    r0 = this;
                    return
            }

            @Override // p073d5.b
            public final void d(int r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    return
            }

            @Override // p073d5.b
            public final void e(int r1, int r2) {
                    r0 = this;
                    return
            }
        }

        public e(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f45105a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r3) {
                r2 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.listennow.ListenNowFragment r0 = r2.f45105a
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f45091y
                if (r1 == 0) goto Le
                r1.removeModelBuildListener(r2)
            Le:
                com.apple.android.music.listennow.ListenNowFragment$e$a r2 = new com.apple.android.music.listennow.ListenNowFragment$e$a
                r2.<init>(r0)
                r3.a(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p338q8.L4 f45108b;

        public f(com.apple.android.music.listennow.ListenNowFragment r1, p338q8.L4 r2) {
                r0 = this;
                r0.<init>()
                r0.f45107a = r1
                r0.f45108b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2f
            L18:
                com.apple.android.music.listennow.M r4 = new com.apple.android.music.listennow.M
                com.apple.android.music.listennow.ListenNowFragment r0 = r2.f45107a
                q8.L4 r2 = r2.f45108b
                r4.<init>(r0, r2)
                r2 = -26683887(0xfffffffffe68d611, float:-7.73731E37)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r7 = this;
                java.lang.Object r7 = r7.receiver
                com.apple.android.music.listennow.ListenNowFragment r7 = (com.apple.android.music.listennow.ListenNowFragment) r7
                com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
                r7.getClass()
                O4.w r1 = E1.M.g(r7)
                M9.n$a r5 = new M9.n$a
                M9.n$b r7 = M9.n.b.ADD
                r5.<init>(r7)
                r2 = 2131362459(0x7f0a029b, float:1.83447E38)
                r6 = 6
                r3 = 0
                r4 = 0
                M9.p.p(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45109a;

        public h(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45109a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowFragment r0 = r0.f45109a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45110a;

        public i(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45110a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowFragment r0 = r0.f45110a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45111a;

        public j(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45111a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.listennow.ListenNowFragment r1 = r1.f45111a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45113b;

        public k(com.apple.android.music.listennow.ListenNowFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f45112a = r1
                r0.f45113b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f45113b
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
                com.apple.android.music.listennow.ListenNowFragment r2 = r2.f45112a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45114a;

        public l(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45114a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowFragment r0 = r0.f45114a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment.l f45115a;

        public m(com.apple.android.music.listennow.ListenNowFragment.l r1) {
                r0 = this;
                r0.f45115a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowFragment$l r0 = r0.f45115a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45116a;

        public n(p020ai.k r1) {
                r0 = this;
                r0.f45116a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f45116a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45117a;

        public o(p020ai.k r1) {
                r0 = this;
                r0.f45117a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f45117a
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
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45119b;

        public p(com.apple.android.music.listennow.ListenNowFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f45118a = r1
                r0.f45119b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f45119b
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
                com.apple.android.music.listennow.ListenNowFragment r2 = r2.f45118a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45120a;

        public q(com.apple.android.music.listennow.ListenNowFragment r1) {
                r0 = this;
                r0.f45120a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowFragment r0 = r0.f45120a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment.q f45121a;

        public r(com.apple.android.music.listennow.ListenNowFragment.q r1) {
                r0 = this;
                r0.f45121a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowFragment$q r0 = r0.f45121a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45122a;

        public s(p020ai.k r1) {
                r0 = this;
                r0.f45122a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f45122a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45123a;

        public t(p020ai.k r1) {
                r0 = this;
                r0.f45123a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f45123a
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
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.ForYou
            com.apple.android.music.listennow.ListenNowFragment.f45070d0 = r0
            return
    }

    public ListenNowFragment() {
            r7 = this;
            r7.<init>()
            Rb.e r0 = new Rb.e
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.f45085f = r0
            com.apple.android.music.listennow.ListenNowFragment$l r0 = new com.apple.android.music.listennow.ListenNowFragment$l
            r0.<init>(r7)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.listennow.ListenNowFragment$m r2 = new com.apple.android.music.listennow.ListenNowFragment$m
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.listennow.ListenNowViewModel> r3 = com.apple.android.music.listennow.ListenNowViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.listennow.ListenNowFragment$n r4 = new com.apple.android.music.listennow.ListenNowFragment$n
            r4.<init>(r0)
            com.apple.android.music.listennow.ListenNowFragment$o r5 = new com.apple.android.music.listennow.ListenNowFragment$o
            r5.<init>(r0)
            com.apple.android.music.listennow.ListenNowFragment$p r6 = new com.apple.android.music.listennow.ListenNowFragment$p
            r6.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r3, r4, r5, r6)
            r7.f45087h = r0
            com.apple.android.music.listennow.ListenNowFragment$q r0 = new com.apple.android.music.listennow.ListenNowFragment$q
            r0.<init>(r7)
            com.apple.android.music.listennow.ListenNowFragment$r r3 = new com.apple.android.music.listennow.ListenNowFragment$r
            r3.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r3)
            java.lang.Class<com.apple.android.music.listennow.ListenNowUnsubscribedViewModel> r1 = com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.class
            vi.d r1 = r2.b(r1)
            com.apple.android.music.listennow.ListenNowFragment$s r3 = new com.apple.android.music.listennow.ListenNowFragment$s
            r3.<init>(r0)
            com.apple.android.music.listennow.ListenNowFragment$t r4 = new com.apple.android.music.listennow.ListenNowFragment$t
            r4.<init>(r0)
            com.apple.android.music.listennow.ListenNowFragment$k r5 = new com.apple.android.music.listennow.ListenNowFragment$k
            r5.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r1, r3, r4, r5)
            r7.f45088j = r0
            java.lang.Class<com.apple.android.music.viewmodel.SocialBadgingViewModel> r0 = com.apple.android.music.viewmodel.SocialBadgingViewModel.class
            vi.d r0 = r2.b(r0)
            com.apple.android.music.listennow.ListenNowFragment$h r1 = new com.apple.android.music.listennow.ListenNowFragment$h
            r1.<init>(r7)
            com.apple.android.music.listennow.ListenNowFragment$i r2 = new com.apple.android.music.listennow.ListenNowFragment$i
            r2.<init>(r7)
            com.apple.android.music.listennow.ListenNowFragment$j r3 = new com.apple.android.music.listennow.ListenNowFragment$j
            r3.<init>(r7)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r0, r1, r2, r3)
            r7.f45089k = r0
            Rb.j r0 = new Rb.j
            r1 = 7
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.l = r0
            N5.P r0 = new N5.P
            r1 = 6
            r0.<init>(r7, r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.f45081Z = r0
            N5.Q r0 = new N5.Q
            r1 = 4
            r0.<init>(r7, r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.f45083b0 = r0
            return
    }

    public static kotlin.Unit v1(com.apple.android.music.listennow.ListenNowFragment r2) {
            com.apple.android.music.library.fragments.s r0 = r2.f45073M
            if (r0 == 0) goto L1b
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r2.C1()
            r1.isCarrier()
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r2.C1()
            androidx.lifecycle.H r1 = r1.loadUnsubscribedMarketingItems()
            androidx.lifecycle.C r2 = r2.getViewLifecycleOwner()
            r1.observe(r2, r0)
            goto L1f
        L1b:
            r0 = 0
            super.showLoader(r0)
        L1f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static kotlin.Unit w1(com.apple.android.music.listennow.ListenNowFragment r6) {
            X8.v r0 = r6.f45072L
            r1 = 0
            if (r0 == 0) goto L15
            com.apple.android.music.listennow.ListenNowViewModel r2 = r6.D1()
            androidx.lifecycle.H r1 = r2.loadRecommendations(r1)
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
            goto L18
        L15:
            super.showLoader(r1)
        L18:
            com.apple.android.music.collection.mediaapi.fragment.E1 r0 = r6.f45074Q
            if (r0 == 0) goto L2d
            ai.t r1 = com.apple.android.music.listennow.RecommendationHelper.f45194c
            com.apple.android.music.listennow.RecommendationHelper r1 = com.apple.android.music.listennow.RecommendationHelper.b.a()
            androidx.lifecycle.MediatorLiveData r1 = r1.a()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L2d:
            com.apple.android.music.collection.mediaapi.viewmodel.n r0 = r6.f45075T
            if (r0 == 0) goto L40
            com.apple.android.music.listennow.ListenNowViewModel r1 = r6.D1()
            androidx.lifecycle.H r1 = r1.getUserSocialProfileLiveResult()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L40:
            com.apple.android.music.library3.h r0 = r6.f45076U
            if (r0 == 0) goto L53
            com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = r6.B1()
            androidx.lifecycle.H r1 = r1.getSocialBadgingLiveResult()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L53:
            com.apple.android.music.listennow.J r0 = r6.f45077V
            if (r0 == 0) goto L66
            com.apple.android.music.listennow.ListenNowViewModel r1 = r6.D1()
            androidx.lifecycle.H r1 = r1.getLiveEventInflectionPointsLiveResult()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L66:
            com.apple.android.music.listennow.H r0 = r6.f45078W
            if (r0 == 0) goto L79
            com.apple.android.music.listennow.ListenNowViewModel r1 = r6.D1()
            androidx.lifecycle.H r1 = r1.getUpsellBannerLiveResult()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L79:
            Nj.J0 r0 = r6.f45082a0
            r1 = 3
            r2 = 0
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            r4 = 1
            if (r0 == 0) goto L89
            boolean r0 = r0.isActive()
            if (r0 != r4) goto L89
            goto L9f
        L89:
            androidx.lifecycle.C r0 = r6.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r3)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.listennow.K r5 = new com.apple.android.music.listennow.K
            r5.<init>(r6, r2)
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r5, r1)
            r6.f45082a0 = r0
        L9f:
            Nj.J0 r0 = r6.f45084c0
            if (r0 == 0) goto Laa
            boolean r0 = r0.isActive()
            if (r0 != r4) goto Laa
            goto Lc0
        Laa:
            androidx.lifecycle.C r0 = r6.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r3)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.listennow.L r3 = new com.apple.android.music.listennow.L
            r3.<init>(r6, r2)
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r3, r1)
            r6.f45084c0 = r0
        Lc0:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static void x1(com.apple.android.music.listennow.ListenNowFragment r4, com.apple.android.music.common.T0 r5) {
            java.lang.String r0 = "itemsResult"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
            super.showLoader(r0)
            q8.L4 r1 = r4.f45090x
            if (r1 == 0) goto L91
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f70419b0
            r1.setRefreshing(r0)
            com.apple.android.music.common.U0 r5 = r5.f40702a
            if (r5 != 0) goto L18
            r1 = -1
            goto L20
        L18:
            int[] r1 = com.apple.android.music.listennow.ListenNowFragment.b.f45093a
            int r2 = r5.ordinal()
            r1 = r1[r2]
        L20:
            r2 = 1
            if (r1 == r2) goto L61
            r3 = 2
            if (r1 == r3) goto L53
            r3 = 3
            if (r1 == r3) goto L45
            r0 = 4
            if (r1 == r0) goto L37
            r0 = 5
            if (r1 == r0) goto L33
            java.util.Objects.toString(r5)
            return
        L33:
            r4.showResponseErrorPage(r2)
            return
        L37:
            boolean r5 = r4.r1()
            if (r5 != 0) goto L41
            r4.showResponseErrorPage(r2)
            return
        L41:
            C3.C0993k.e()
            return
        L45:
            boolean r5 = r4.r1()
            if (r5 != 0) goto L4f
            r4.showResponseErrorPage(r0)
            return
        L4f:
            C3.C0993k.e()
            return
        L53:
            boolean r5 = r4.r1()
            if (r5 != 0) goto L5d
            r4.showNetworkErrorPage()
            return
        L5d:
            C3.C0993k.e()
            return
        L61:
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r5 = r4.C1()
            androidx.lifecycle.H r5 = r5.getMarketingItemsLiveResult()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto L90
            T r5 = r5.f40704c
            java.util.Objects.toString(r5)
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r0 = r4.f45071H
            if (r0 == 0) goto L8b
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r4.C1()
            boolean r1 = r1.isCarrier()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setData(r5, r1)
        L8b:
            java.lang.String r5 = r4.pageUrl
            r4.onPageContentReady(r5)
        L90:
            return
        L91:
            java.lang.String r4 = "mBinding"
            kotlin.jvm.internal.l.m(r4)
            r4 = 0
            throw r4
    }

    public static void y1(com.apple.android.music.listennow.ListenNowFragment r10, com.apple.android.music.common.T0 r11) {
            java.lang.String r0 = "recommendationsResult"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 0
            super.showLoader(r0)
            q8.L4 r1 = r10.f45090x
            r2 = 0
            if (r1 == 0) goto Ldb
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f70419b0
            r1.setRefreshing(r0)
            com.apple.android.music.common.U0 r1 = r11.f40702a
            if (r1 != 0) goto L19
            r3 = -1
            goto L21
        L19:
            int[] r3 = com.apple.android.music.listennow.ListenNowFragment.b.f45093a
            int r4 = r1.ordinal()
            r3 = r3[r4]
        L21:
            r4 = 1
            if (r3 == r4) goto L6a
            r11 = 2
            if (r3 == r11) goto L5c
            r11 = 3
            if (r3 == r11) goto L4e
            r11 = 4
            if (r3 == r11) goto L40
            r11 = 5
            if (r3 == r11) goto L34
            java.util.Objects.toString(r1)
            return
        L34:
            java.lang.Throwable r11 = new java.lang.Throwable
            r11.<init>()
            r11.fillInStackTrace()
            r10.showResponseErrorPage(r4)
            return
        L40:
            boolean r11 = r10.r1()
            if (r11 != 0) goto L4a
            r10.showResponseErrorPage(r4)
            return
        L4a:
            C3.C0993k.e()
            return
        L4e:
            boolean r11 = r10.r1()
            if (r11 != 0) goto L58
            r10.showResponseErrorPage(r0)
            return
        L58:
            C3.C0993k.e()
            return
        L5c:
            boolean r11 = r10.r1()
            if (r11 != 0) goto L66
            r10.showNetworkErrorPage()
            return
        L66:
            C3.C0993k.e()
            return
        L6a:
            T r11 = r11.f40704c
            r4 = r11
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.listennow.ListenNowViewModel r11 = r10.D1()
            androidx.lifecycle.H r11 = r11.getUserSocialProfileLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto L85
            T r11 = r11.f40704c
            com.apple.android.music.mediaapi.models.SocialProfile r11 = (com.apple.android.music.mediaapi.models.SocialProfile) r11
            r5 = r11
            goto L86
        L85:
            r5 = r2
        L86:
            com.apple.android.music.viewmodel.SocialBadgingViewModel r11 = r10.B1()
            androidx.lifecycle.H r11 = r11.getSocialBadgingLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto L9c
            T r11 = r11.f40704c
            java.util.Map r11 = (java.util.Map) r11
            r6 = r11
            goto L9d
        L9c:
            r6 = r2
        L9d:
            com.apple.android.music.listennow.ListenNowViewModel r11 = r10.D1()
            androidx.lifecycle.H r11 = r11.getLiveEventInflectionPointsLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto Lb3
            T r11 = r11.f40704c
            java.util.Map r11 = (java.util.Map) r11
            r7 = r11
            goto Lb4
        Lb3:
            r7 = r2
        Lb4:
            Q7.n$a r11 = Q7.n.f15730a
            com.apple.android.music.listennow.ListenNowViewModel r0 = r10.D1()
            androidx.lifecycle.H r0 = r0.getUpsellBannerLiveResult()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto Lcb
            T r0 = r0.f40704c
            r2 = r0
            R7.a r2 = (R7.a) r2
        Lcb:
            r11.getClass()
            com.apple.android.music.model.BaseCollectionItemView r8 = Q7.n.a.e(r2)
            com.apple.android.music.listennow.b r9 = r10.A1()
            r3 = r10
            r3.F1(r4, r5, r6, r7, r8, r9)
            return
        Ldb:
            java.lang.String r10 = "mBinding"
            kotlin.jvm.internal.l.m(r10)
            throw r2
    }

    public final com.apple.android.music.listennow.C3752b A1() {
            r4 = this;
            com.apple.android.music.listennow.b r0 = new com.apple.android.music.listennow.b
            ai.t r1 = r4.f45081Z
            boolean r2 = r1.isInitialized()
            r3 = 1
            if (r2 == 0) goto L1f
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.listennow.ListenNowFragment$d r1 = (com.apple.android.music.listennow.ListenNowFragment.d) r1
            java.util.concurrent.atomic.AtomicReference<T> r1 = r1.f65777a
            java.lang.Object r1 = r1.get()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L1f
            boolean r3 = r1.booleanValue()
        L1f:
            ai.t r4 = r4.f45083b0
            boolean r1 = r4.isInitialized()
            if (r1 == 0) goto L36
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.listennow.ListenNowFragment$c r4 = (com.apple.android.music.listennow.ListenNowFragment.c) r4
            java.util.concurrent.atomic.AtomicReference<T> r4 = r4.f65777a
            java.lang.Object r4 = r4.get()
            j8.B r4 = (p200j8.B) r4
            goto L37
        L36:
            r4 = 0
        L37:
            r0.<init>(r3, r4)
            return r0
    }

    public final com.apple.android.music.viewmodel.SocialBadgingViewModel B1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f45089k
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r0
            return r0
    }

    public final com.apple.android.music.listennow.ListenNowUnsubscribedViewModel C1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f45088j
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r0 = (com.apple.android.music.listennow.ListenNowUnsubscribedViewModel) r0
            return r0
    }

    public final com.apple.android.music.listennow.ListenNowViewModel D1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f45087h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.listennow.ListenNowViewModel r0 = (com.apple.android.music.listennow.ListenNowViewModel) r0
            return r0
    }

    public final void E1() {
            r5 = this;
            com.airbnb.epoxy.r r0 = r5.f45080Y
            java.lang.String r1 = "mBinding"
            r2 = 0
            if (r0 == 0) goto Lb
            com.apple.android.music.listennow.ListenNowEpoxyController r3 = r5.f45091y
            if (r0 == r3) goto L23
        Lb:
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r5.f45091y
            if (r0 == 0) goto L1d
            q8.L4 r3 = r5.f45090x
            if (r3 == 0) goto L19
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r3 = r3.f70418a0
            r3.setController(r0)
            goto L1d
        L19:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L1d:
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r5.f45091y
            r5.f45080Y = r0
            r5.f45071H = r2
        L23:
            q8.L4 r0 = r5.f45090x
            if (r0 == 0) goto L50
            java.lang.String r3 = "listenNowRefreshLayout"
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f70419b0
            kotlin.jvm.internal.l.f(r0, r3)
            androidx.fragment.app.t r3 = r5.getActivity()
            r4 = 1
            if (r3 == 0) goto L3f
            boolean r3 = com.apple.android.music.utils.C4153i.w(r3)
            if (r3 != 0) goto L42
            r0.setEnabled(r4)
            goto L42
        L3f:
            r0.setEnabled(r4)
        L42:
            q8.L4 r5 = r5.f45090x
            if (r5 == 0) goto L4c
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = r5.f70418a0
            r5.setOverScrollMode(r4)
            return
        L4c:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L50:
            kotlin.jvm.internal.l.m(r1)
            throw r2
    }

    @Override // N8.r
    public final java.lang.String F0() {
            r0 = this;
            java.lang.String r0 = r0.f45079X
            return r0
    }

    public final void F1(java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r9, com.apple.android.music.mediaapi.models.SocialProfile r10, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r11, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints> r12, com.apple.android.music.model.BaseCollectionItemView r13, com.apple.android.music.listennow.C3752b r14) {
            r8 = this;
            com.apple.android.music.listennow.I r0 = new com.apple.android.music.listennow.I
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1.t1(r0)
            return
    }

    @Override // com.apple.android.music.common.J0
    public final void P() {
            r2 = this;
            r2.toString()
            com.apple.android.music.listennow.ListenNowViewModel r0 = r2.D1()
            androidx.lifecycle.C r2 = r2.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.refreshForUpsellBanner(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Home"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r4 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r1 = super.getMetricPageDetails()
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L3d
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            if (r3 == 0) goto L17
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r0.put(r3, r2)
            goto L17
        L3d:
            r1 = 2132018727(0x7f140627, float:1.9675769E38)
            java.lang.String r4 = r4.getString(r1)
            java.lang.String r1 = "name"
            r0.put(r1, r4)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "HomeLanding"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Home"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            q8.L4 r0 = r0.f45090x
            if (r0 == 0) goto L7
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f70418a0
            return r0
        L7:
            java.lang.String r0 = "mBinding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.common.J0
    public final boolean h0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "bannerSetId"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.listennow.ListenNowViewModel r1 = r1.D1()
            androidx.lifecycle.H r1 = r1.getUpsellBannerLiveResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L20
            T r1 = r1.f40704c
            R7.a r1 = (R7.a) r1
            if (r1 == 0) goto L20
            java.lang.String r1 = r1.b()
            goto L21
        L20:
            r1 = 0
        L21:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.listennow.ListenNowFragment$a r0 = r3.f45086g
            if (r0 == 0) goto L1c
            com.apple.android.music.viewmodel.d r1 = r3.observeChangesFromActivity
            if (r1 == 0) goto Le
            r1.clearAllObservers(r0)
        Le:
            com.apple.android.music.viewmodel.d r1 = r3.observeChangesFromActivity
            if (r1 == 0) goto L1c
            com.apple.android.music.listennow.ListenNowFragment$observeChangesForNavigationFragment$1$1 r2 = new com.apple.android.music.listennow.ListenNowFragment$observeChangesForNavigationFragment$1$1
            r2.<init>(r0, r3)
            r3 = 72
            r1.observeEvent(r3, r2)
        L1c:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r2) {
            r1 = this;
            super.onActivityCreated(r2)
            if (r2 == 0) goto L15
            java.lang.String r0 = "saved_state_view_holders"
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L15
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45091y
            if (r1 == 0) goto L14
            r1.onRestoreInstanceState(r2)
        L14:
            return
        L15:
            com.apple.android.music.listennow.ListenNowViewModel r2 = r1.D1()
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45091y
            r2.onRestoreInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
            r0 = this;
            super.onBottomSheetCollapsed()
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f45091y
            if (r0 == 0) goto La
            r0.restartMotion()
        La:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
            r0 = this;
            super.onBottomSheetExpanded()
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f45091y
            if (r0 == 0) goto La
            r0.pauseMotion()
        La:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.listennow.ListenNowFragment$a r3 = new com.apple.android.music.listennow.ListenNowFragment$a
            androidx.fragment.app.t r0 = r2.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3.<init>(r0)
            r2.f45086g = r3
            com.apple.android.music.figarometrics.events.PageRenderEvent r3 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            r3.<init>(r2)
            r2.metricsPageRenderEvent = r3
            X8.v r3 = new X8.v
            r0 = 2
            r3.<init>(r2, r0)
            r2.f45072L = r3
            com.apple.android.music.collection.mediaapi.fragment.E1 r3 = new com.apple.android.music.collection.mediaapi.fragment.E1
            r0 = 1
            r3.<init>(r2, r0)
            r2.f45074Q = r3
            com.apple.android.music.collection.mediaapi.viewmodel.n r3 = new com.apple.android.music.collection.mediaapi.viewmodel.n
            r3.<init>(r2, r0)
            r2.f45075T = r3
            com.apple.android.music.library3.h r3 = new com.apple.android.music.library3.h
            r3.<init>(r2, r0)
            r2.f45076U = r3
            com.apple.android.music.listennow.J r3 = new com.apple.android.music.listennow.J
            r3.<init>(r2)
            r2.f45077V = r3
            com.apple.android.music.listennow.H r3 = new com.apple.android.music.listennow.H
            r3.<init>(r2)
            r2.f45078W = r3
            com.apple.android.music.library.fragments.s r3 = new com.apple.android.music.library.fragments.s
            r3.<init>(r2, r0)
            r2.f45073M = r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r15, android.view.ViewGroup r16, android.os.Bundle r17) {
            r14 = this;
            java.lang.String r1 = "inflater"
            kotlin.jvm.internal.l.g(r15, r1)
            super.onCreateView(r15, r16, r17)
            java.lang.String r1 = "home"
            r14.setPlayActivityFeatureName(r1)
            q8.W2 r1 = androidx.databinding.g.f30585b
            r3 = 2131558984(0x7f0d0248, float:1.87433E38)
            r4 = 0
            r5 = r16
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r15, r3, r5, r4, r1)
            q8.L4 r0 = (p338q8.L4) r0
            androidx.compose.ui.platform.ComposeView r1 = r0.f70416Y
            p1.i1$c r3 = p1.i1.c.f67935a
            r1.setViewCompositionStrategy(r3)
            com.apple.android.music.listennow.ListenNowFragment$f r3 = new com.apple.android.music.listennow.ListenNowFragment$f
            r3.<init>(r14, r0)
            H0.h r5 = new H0.h
            r6 = 239807103(0xe4b2a7f, float:2.5042143E-30)
            r7 = 1
            r5.<init>(r6, r3, r7)
            r1.setContent(r5)
            androidx.fragment.app.t r1 = r14.getActivity()
            boolean r1 = com.apple.android.music.utils.C4153i.w(r1)
            r1 = r1 ^ r7
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r3 = r0.f70419b0
            r3.setEnabled(r1)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1 = r0.f70418a0
            java.lang.String r3 = "listenNowRecycler"
            kotlin.jvm.internal.l.f(r1, r3)
            androidx.lifecycle.C r3 = r14.getViewLifecycleOwner()
            java.lang.String r7 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r3, r7)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r5 = r14.getFloatingElementsViewModel()
            androidx.lifecycle.H r5 = r5.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r1, r3, r5, r4)
            r14.f45090x = r0
            com.apple.android.music.listennow.ListenNowEpoxyController r8 = new com.apple.android.music.listennow.ListenNowEpoxyController
            androidx.fragment.app.t r9 = r14.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            com.apple.android.music.listennow.ListenNowViewModel r10 = r14.D1()
            com.apple.android.music.listennow.ListenNowFragment$g r0 = new com.apple.android.music.listennow.ListenNowFragment$g
            java.lang.String r5 = "showConcertLocationPicker()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.listennow.ListenNowFragment> r3 = com.apple.android.music.listennow.ListenNowFragment.class
            java.lang.String r4 = "showConcertLocationPicker"
            r2 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Xa.b r12 = new Xa.b
            androidx.lifecycle.C r1 = r14.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r1, r7)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r3 = r14.B1()
            r12.<init>(r1, r3)
            androidx.lifecycle.C r13 = r14.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r13, r7)
            r11 = r0
            r8.<init>(r9, r10, r11, r12, r13)
            q8.L4 r0 = r14.f45090x
            r1 = 0
            java.lang.String r3 = "mBinding"
            if (r0 == 0) goto Leb
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f70418a0
            r0.setController(r8)
            r14.f45091y = r8
            q8.L4 r0 = r14.f45090x
            if (r0 == 0) goto Le7
            com.apple.android.music.listennow.N r4 = new com.apple.android.music.listennow.N
            r4.<init>(r14)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f70419b0
            r0.setOnRefreshListener(r4)
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.utils.StoreListener.f51179i
            if (r0 == 0) goto Lc2
            androidx.lifecycle.C r4 = r14.getViewLifecycleOwner()
            com.apple.android.music.listennow.ListenNowFragment$setupListeners$2 r5 = new com.apple.android.music.listennow.ListenNowFragment$setupListeners$2
            r5.<init>(r14)
            r0.observe(r4, r5)
        Lc2:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            Qj.b0 r0 = p202ja.C5143u0.l()
            r4 = 3
            androidx.lifecycle.CoroutineLiveData r0 = androidx.lifecycle.C2916n.b(r0, r1, r4)
            androidx.lifecycle.C r4 = r14.getViewLifecycleOwner()
            com.apple.android.music.listennow.ListenNowFragment$setupListeners$3 r5 = new com.apple.android.music.listennow.ListenNowFragment$setupListeners$3
            r5.<init>(r14)
            r0.observe(r4, r5)
            q8.L4 r0 = r14.f45090x
            if (r0 == 0) goto Le3
            android.view.View r0 = r0.f30564d
            return r0
        Le3:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        Le7:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        Leb:
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            com.apple.android.music.listennow.ListenNowFragment$a r0 = r1.f45086g
            if (r0 == 0) goto Le
            com.apple.android.music.viewmodel.d r1 = r1.observeChangesFromActivity
            if (r1 == 0) goto Le
            r1.clearAllObservers(r0)
        Le:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            q8.L4 r0 = r2.f45090x
            r1 = 0
            if (r0 == 0) goto L12
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f70418a0
            r0.z0()
            r2.f45091y = r1
            r2.f45080Y = r1
            return
        L12:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean r5) {
            r4 = this;
            super.onFragmentChange(r5)
            ai.t r0 = r4.f45085f
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.Q0 r0 = (com.apple.android.music.common.Q0) r0
            r0.getClass()
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            r1 = 1
            if (r5 == 0) goto L86
            com.airbnb.epoxy.r r5 = r4.f45080Y
            com.apple.android.music.listennow.ListenNowEpoxyController r2 = r4.f45091y
            if (r5 != r2) goto L22
            r5 = r1
            goto L23
        L22:
            r5 = 0
        L23:
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r2 = r4.C1()
            boolean r2 = r2.isCarrier()
            if (r0 == 0) goto L3a
            if (r5 == 0) goto L3a
            r4.reload()
            com.apple.android.music.listennow.ListenNowEpoxyController r5 = r4.f45091y
            if (r5 == 0) goto L48
            r5.onListenNowTabShown()
            goto L48
        L3a:
            r5 = r5 ^ r0
            if (r5 == 0) goto L41
            r4.z1()
            goto L48
        L41:
            if (r0 != 0) goto L48
            if (r2 == 0) goto L48
            r4.z1()
        L48:
            androidx.recyclerview.widget.RecyclerView r5 = r4.getRecyclerView()
            r2 = 0
            if (r5 == 0) goto L54
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            goto L55
        L54:
            r5 = r2
        L55:
            boolean r3 = r5 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r3 == 0) goto L5c
            androidx.recyclerview.widget.LinearLayoutManager r5 = (androidx.recyclerview.widget.LinearLayoutManager) r5
            goto L5d
        L5c:
            r5 = r2
        L5d:
            if (r5 == 0) goto L86
            com.apple.android.music.listennow.ListenNowViewModel r3 = r4.D1()
            androidx.lifecycle.H r3 = r3.getUpsellBannerLiveResult()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.common.T0 r3 = (com.apple.android.music.common.T0) r3
            if (r3 == 0) goto L74
            T r3 = r3.f40704c
            R7.a r3 = (R7.a) r3
            goto L75
        L74:
            r3 = r2
        L75:
            if (r3 == 0) goto L78
            r2 = r3
        L78:
            if (r2 == 0) goto L86
            Q7.n$a r3 = Q7.n.f15730a
            int r5 = r5.e1()
            r3.getClass()
            Q7.n.a.f(r2, r5)
        L86:
            android.content.Context r5 = r4.getContext()
            if (r5 == 0) goto Lab
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r5 = r5.areMusicVideosAllowed()
            boolean r2 = r4.areMusicVideosAllowed
            if (r5 == r2) goto Lab
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r5 = r5.areMusicVideosAllowed()
            r4.areMusicVideosAllowed = r5
            if (r0 == 0) goto Lab
            com.apple.android.music.listennow.ListenNowViewModel r4 = r4.D1()
            r4.reload(r1)
        Lab:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean r1) {
            r0 = this;
            super.onFragmentHidden(r1)
            if (r1 == 0) goto Ld
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f45091y
            if (r0 == 0) goto L14
            r0.pauseMotion()
            return
        Ld:
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f45091y
            if (r0 == 0) goto L14
            r0.restartMotion()
        L14:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            com.apple.android.music.listennow.ListenNowViewModel r0 = r1.D1()
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45091y
            r0.onSaveInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            boolean r0 = r1.isCurrentNavigationDestination()
            if (r0 == 0) goto L15
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45091y
            if (r1 == 0) goto L15
            r1.onSaveInstanceState(r2)
        L15:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r2.f45091y
            if (r0 == 0) goto Le
            N8.d r1 = r2.getMetricImpressionLogger()
            r0.setImpressionLogger(r1)
        Le:
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r0 = r2.C1()
            if (r0 == 0) goto L1c
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r2 = r2.C1()
            r0 = 0
            r2.setShowTasteProfileUpsell(r0)
        L1c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.c()
            r3.a()
            r3.d()
            boolean r0 = r3.c()
            if (r0 == 0) goto L3b
            boolean r0 = r3.a()
            if (r0 == 0) goto L3b
            boolean r3 = r3.b()
            if (r3 == 0) goto L37
            java.util.LinkedHashSet r3 = r2.f41516d
            java.util.Iterator r3 = r3.iterator()
        L26:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.next()
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            r1 = 0
            J3.I.a(r0, r1)
            goto L26
        L37:
            r2.z1()
            return
        L3b:
            boolean r0 = r3.d()
            if (r0 == 0) goto L4d
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r3 = r2.C1()
            r0 = 1
            r3.setCarrier(r0)
            r2.z1()
            return
        L4d:
            boolean r0 = r3.c()
            if (r0 != 0) goto L57
            r2.z1()
            return
        L57:
            boolean r3 = r3.b()
            if (r3 == 0) goto L60
            r2.z1()
        L60:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            ai.t r2 = r1.f45085f
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.Q0 r2 = (com.apple.android.music.common.Q0) r2
            r2.getClass()
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L21
            r1.z1()
        L21:
            java.lang.String r2 = r1.pageUrl
            r1.onPageContentReady(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            r0.removeErrorPage()
            r0.z1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.listennow.ListenNowViewModel r1 = r1.D1()
            r2 = 0
            r1.reload(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L1b
            com.airbnb.epoxy.r r0 = r2.f45080Y
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = r2.f45091y
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1b
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = r2.f45091y
            if (r0 == 0) goto L1b
            com.airbnb.epoxy.s r0 = r0.getAdapter()
            if (r0 == 0) goto L1b
            int r0 = r0.l
            if (r0 <= 0) goto L1b
            return
        L1b:
            super.showLoader(r3)
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    public final void u1() {
            r2 = this;
            com.apple.android.music.listennow.ListenNowViewModel r0 = r2.D1()
            r1 = 0
            r0.reload(r1)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r2.B1()
            r0 = 1
            r2.reload(r0)
            return
    }

    @Override // com.apple.android.music.common.J0
    public final boolean z(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "bannerId"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.listennow.ListenNowViewModel r1 = r1.D1()
            androidx.lifecycle.H r1 = r1.getUpsellBannerLiveResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L20
            T r1 = r1.f40704c
            R7.a r1 = (R7.a) r1
            if (r1 == 0) goto L20
            java.lang.String r1 = r1.j()
            goto L21
        L20:
            r1 = 0
        L21:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final void z1() {
            r7 = this;
            boolean r0 = r7.initLoadContent()
            if (r0 == 0) goto Lb0
            ai.t r0 = r7.f45085f
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.common.Q0 r1 = (com.apple.android.music.common.Q0) r1
            r1.getClass()
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            java.util.LinkedHashSet r2 = r7.f41516d
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L40
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r7.C1()
            boolean r1 = r1.getShowTasteProfileUpsell()
            if (r1 != 0) goto L40
            r7.E1()
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lb0
            r7.showLoader(r4)
            N5.S r0 = new N5.S
            r1 = 4
            r0.<init>(r7, r1)
            r7.s1(r3, r0)
            return
        L40:
            com.apple.android.music.utils.x r1 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r5 = com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR
            if (r1 != r5) goto L4c
            r7.E1()
            return
        L4c:
            com.airbnb.epoxy.r r1 = r7.f45080Y
            if (r1 == 0) goto L54
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r5 = r7.f45071H
            if (r1 == r5) goto L6f
        L54:
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r1 = new com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            androidx.fragment.app.t r6 = r7.requireActivity()
            r5.<init>(r6)
            r1.<init>(r5)
            q8.L4 r5 = r7.f45090x
            if (r5 == 0) goto Laa
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = r5.f70418a0
            r5.setController(r1)
            r7.f45071H = r1
            r7.f45080Y = r1
        L6f:
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.Q0 r0 = (com.apple.android.music.common.Q0) r0
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 != 0) goto L91
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lb0
            r7.showLoader(r4)
            Q9.f r0 = new Q9.f
            r1 = 5
            r0.<init>(r7, r1)
            r7.s1(r3, r0)
            return
        L91:
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r0 = r7.f45071H
            if (r0 == 0) goto La4
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r7.C1()
            boolean r1 = r1.isCarrier()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setData(r3, r1)
        La4:
            java.lang.String r0 = r7.pageUrl
            r7.onPageContentReady(r0)
            return
        Laa:
            java.lang.String r7 = "mBinding"
            kotlin.jvm.internal.l.m(r7)
            throw r3
        Lb0:
            return
    }
}
