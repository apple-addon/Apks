package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/radio2/w;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/common/J0;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w extends com.apple.android.music.common.fragment.TopNavigationEpoxyFragment implements com.apple.android.music.common.J0 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final com.apple.android.music.model.notifications.BannerTargetLocation f48228U = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.library2.x f48229H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.library2.y f48230L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f48231M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final com.apple.android.music.radio2.w.b f48232Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.radio2.w.c f48233T;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f48234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p338q8.AbstractC6226z4 f48235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.radio2.RadioEpoxyController f48236h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48238k;
    public com.apple.android.music.radio2.v l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.library3.C3696l f48239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.b0 f48240y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48241a = null;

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
                com.apple.android.music.radio2.w.a.f48241a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48242a;

        public b(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.<init>()
                r0.f48242a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.radio2.w.f48228U
                com.apple.android.music.radio2.w r1 = r1.f48242a
                r1.A1()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48243a;

        public c(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48243a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r2, android.content.Intent r3) {
                r1 = this;
                com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.radio2.w.f48228U
                com.apple.android.music.radio2.w r1 = r1.f48243a
                com.apple.android.music.radio2.RadioViewModel r2 = r1.y1()
                java.util.Date r2 = r2.getNextLiveRadioUpdateTime()
                if (r2 == 0) goto L4d
                java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
                java.util.Locale r3 = java.util.Locale.getDefault()
                java.lang.String r0 = "h:mm a"
                java.lang.String r3 = android.text.format.DateFormat.getBestDateTimePattern(r3, r0)
                r2.<init>(r3)
                java.util.Date r3 = new java.util.Date
                r3.<init>()
                com.apple.android.music.radio2.RadioViewModel r0 = r1.y1()
                java.util.Date r0 = r0.getNextLiveRadioUpdateTime()
                boolean r0 = r3.before(r0)
                if (r0 != 0) goto L3f
                com.apple.android.music.radio2.RadioViewModel r3 = r1.y1()
                java.util.Date r3 = r3.getNextLiveRadioUpdateTime()
                r2.format(r3)
                r1.reload()
                return
            L3f:
                r2.format(r3)
                com.apple.android.music.radio2.RadioViewModel r1 = r1.y1()
                java.util.Date r1 = r1.getNextLiveRadioUpdateTime()
                r2.format(r1)
            L4d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48244a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p073d5.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.radio2.w f48245a;

            public a(com.apple.android.music.radio2.w r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f48245a = r1
                    return
            }

            @Override // p073d5.b
            public final void a(int r1, int r2) {
                    r0 = this;
                    if (r1 != 0) goto La
                    r1 = 1
                    if (r2 != r1) goto La
                    com.apple.android.music.radio2.w r0 = r0.f48245a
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

        public d(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.<init>()
                r0.f48244a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r3) {
                r2 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.radio2.w r0 = r2.f48244a
                com.apple.android.music.radio2.RadioEpoxyController r1 = r0.f48236h
                if (r1 == 0) goto Le
                r1.removeModelBuildListener(r2)
            Le:
                com.apple.android.music.radio2.w$d$a r2 = new com.apple.android.music.radio2.w$d$a
                r2.<init>(r0)
                r3.a(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48246a;

        public e(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48246a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.radio2.w r0 = r0.f48246a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48247a;

        public f(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48247a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.radio2.w r0 = r0.f48247a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48248a;

        public g(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48248a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.radio2.w r1 = r1.f48248a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48249a;

        public h(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48249a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.radio2.w r0 = r0.f48249a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48250a;

        public i(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48250a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.radio2.w r0 = r0.f48250a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48251a;

        public j(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.f48251a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.radio2.w r1 = r1.f48251a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    static {
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.Radio
            com.apple.android.music.radio2.w.f48228U = r0
            return
    }

    public w() {
            r5 = this;
            r5.<init>()
            K.V0 r0 = new K.V0
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f48234f = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.radio2.RadioViewModel> r1 = com.apple.android.music.radio2.RadioViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.radio2.w$e r2 = new com.apple.android.music.radio2.w$e
            r2.<init>(r5)
            com.apple.android.music.radio2.w$f r3 = new com.apple.android.music.radio2.w$f
            r3.<init>(r5)
            com.apple.android.music.radio2.w$g r4 = new com.apple.android.music.radio2.w$g
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f48237j = r1
            java.lang.Class<com.apple.android.music.viewmodel.SocialBadgingViewModel> r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.radio2.w$h r1 = new com.apple.android.music.radio2.w$h
            r1.<init>(r5)
            com.apple.android.music.radio2.w$i r2 = new com.apple.android.music.radio2.w$i
            r2.<init>(r5)
            com.apple.android.music.radio2.w$j r3 = new com.apple.android.music.radio2.w$j
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r5.f48238k = r0
            com.apple.android.music.radio2.w$b r0 = new com.apple.android.music.radio2.w$b
            r0.<init>(r5)
            r5.f48232Q = r0
            com.apple.android.music.radio2.w$c r0 = new com.apple.android.music.radio2.w$c
            r0.<init>(r5)
            r5.f48233T = r0
            return
    }

    public static kotlin.Unit v1(com.apple.android.music.radio2.w r3) {
            com.apple.android.music.radio2.v r0 = r3.l
            if (r0 == 0) goto L14
            com.apple.android.music.radio2.RadioViewModel r1 = r3.y1()
            androidx.lifecycle.H r1 = r1.loadRadioGroupings()
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.observe(r2, r0)
            goto L18
        L14:
            r0 = 0
            super.showLoader(r0)
        L18:
            com.apple.android.music.library3.l r0 = r3.f48239x
            if (r0 == 0) goto L2b
            com.apple.android.music.radio2.RadioViewModel r1 = r3.y1()
            androidx.lifecycle.H r1 = r1.getRadioRecentsLiveResult()
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L2b:
            com.apple.android.music.common.actionsheet.b0 r0 = r3.f48240y
            if (r0 == 0) goto L3e
            com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = r3.x1()
            androidx.lifecycle.H r1 = r1.getSocialBadgingLiveResult()
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L3e:
            com.apple.android.music.library2.x r0 = r3.f48229H
            if (r0 == 0) goto L51
            com.apple.android.music.radio2.RadioViewModel r1 = r3.y1()
            androidx.lifecycle.H r1 = r1.getBannerLiveResult()
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L51:
            com.apple.android.music.library2.y r0 = r3.f48230L
            if (r0 == 0) goto L64
            com.apple.android.music.radio2.RadioViewModel r1 = r3.y1()
            androidx.lifecycle.MutableLiveData r1 = r1.getPersonalGenreStationItemResult()
            androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
            r1.observe(r3, r0)
        L64:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static void w1(com.apple.android.music.radio2.w r6, com.apple.android.music.common.T0 r7) {
            java.lang.String r0 = "groupingsResult"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            super.showLoader(r0)
            com.apple.android.music.common.U0 r1 = r7.f40702a
            if (r1 != 0) goto Lf
            r2 = -1
            goto L17
        Lf:
            int[] r2 = com.apple.android.music.radio2.w.a.f48241a
            int r3 = r1.ordinal()
            r2 = r2[r3]
        L17:
            r3 = 1
            if (r2 == r3) goto L51
            r7 = 2
            if (r2 == r7) goto L43
            r7 = 3
            if (r2 == r7) goto L35
            r7 = 4
            if (r2 == r7) goto L27
            java.util.Objects.toString(r1)
            return
        L27:
            boolean r7 = r6.r1()
            if (r7 != 0) goto L31
            r6.showResponseErrorPage(r3)
            return
        L31:
            C3.C0993k.e()
            return
        L35:
            boolean r7 = r6.r1()
            if (r7 != 0) goto L3f
            r6.showResponseErrorPage(r0)
            return
        L3f:
            C3.C0993k.e()
            return
        L43:
            boolean r7 = r6.r1()
            if (r7 != 0) goto L4d
            r6.showNetworkErrorPage()
            return
        L4d:
            C3.C0993k.e()
            return
        L51:
            T r7 = r7.f40704c
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.radio2.RadioViewModel r7 = r6.y1()
            androidx.lifecycle.H r7 = r7.getRadioRecentsLiveResult()
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            r0 = 0
            if (r7 == 0) goto L6d
            T r7 = r7.f40704c
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r7
            r3 = r7
            goto L6e
        L6d:
            r3 = r0
        L6e:
            com.apple.android.music.viewmodel.SocialBadgingViewModel r7 = r6.x1()
            androidx.lifecycle.H r7 = r7.getSocialBadgingLiveResult()
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            if (r7 == 0) goto L84
            T r7 = r7.f40704c
            java.util.Map r7 = (java.util.Map) r7
            r4 = r7
            goto L85
        L84:
            r4 = r0
        L85:
            com.apple.android.music.radio2.RadioViewModel r7 = r6.y1()
            androidx.lifecycle.H r7 = r7.getBannerLiveResult()
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            if (r7 == 0) goto L9a
            T r7 = r7.f40704c
            r0 = r7
            R7.a r0 = (R7.a) r0
        L9a:
            r5 = r0
            Ck.g r0 = new Ck.g
            r1 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r1.t1(r0)
            return
    }

    public final void A1() {
            r1 = this;
            boolean r0 = r1.f41515c
            if (r0 != 0) goto L15
            boolean r0 = r1.isResumed()
            if (r0 == 0) goto L15
            com.apple.android.music.radio2.RadioViewModel r0 = r1.y1()
            r0.fetchRadioRecentlyPlayed()
            r0 = 0
            r1.f48231M = r0
            return
        L15:
            r0 = 1
            r1.f48231M = r0
            return
    }

    @Override // com.apple.android.music.common.J0
    public final void P() {
            r2 = this;
            r2.toString()
            com.apple.android.music.radio2.RadioViewModel r0 = r2.y1()
            androidx.lifecycle.C r2 = r2.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.refreshForBanner(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Radio"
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
            if (r1 == 0) goto L3b
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            if (r3 == 0) goto L17
            if (r2 == 0) goto L17
            java.lang.String r3 = r3.toString()
            java.lang.String r2 = r2.toString()
            r0.put(r3, r2)
            goto L17
        L3b:
            r1 = 2132019277(0x7f14084d, float:1.9676884E38)
            java.lang.String r4 = r4.getString(r1)
            java.lang.String r1 = "grouping"
            r0.put(r1, r4)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.radio2.RadioViewModel r0 = r0.y1()
            androidx.lifecycle.H r0 = r0.getPageIdResult()
            java.lang.Object r0 = r0.getValue()
            X8.o0 r0 = (X8.o0) r0
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.f26070a
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Genre"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r3 = this;
            com.apple.android.music.radio2.RadioViewModel r0 = r3.y1()
            androidx.lifecycle.H r0 = r0.getPageIdResult()
            java.lang.Object r0 = r0.getValue()
            X8.o0 r0 = (X8.o0) r0
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.f26071b
            if (r0 == 0) goto L3b
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = "https"
            android.net.Uri$Builder r1 = r1.scheme(r2)
            com.apple.android.music.radio2.RadioViewModel r3 = r3.y1()
            java.lang.String r3 = r3.getMediaApiDefaultDomain()
            android.net.Uri$Builder r3 = r1.authority(r3)
            android.net.Uri$Builder r3 = r3.path(r0)
            android.net.Uri r3 = r3.build()
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L3a
            goto L3b
        L3a:
            return r3
        L3b:
            java.lang.String r3 = ""
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            q8.z4 r0 = r0.f48235g
            if (r0 == 0) goto L7
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f74027a0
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
            ai.t r0 = r0.f48234f
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.common.J0
    public final boolean h0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "bannerSetId"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.radio2.RadioViewModel r1 = r1.y1()
            androidx.lifecycle.H r1 = r1.getBannerLiveResult()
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

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r2) {
            r1 = this;
            super.onActivityCreated(r2)
            if (r2 == 0) goto L15
            java.lang.String r0 = "saved_state_view_holders"
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L15
            com.apple.android.music.radio2.RadioEpoxyController r1 = r1.f48236h
            if (r1 == 0) goto L14
            r1.onRestoreInstanceState(r2)
        L14:
            return
        L15:
            com.apple.android.music.radio2.RadioViewModel r2 = r1.y1()
            com.apple.android.music.radio2.RadioEpoxyController r1 = r1.f48236h
            r2.onRestoreInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
            r0 = this;
            super.onBottomSheetCollapsed()
            com.apple.android.music.radio2.RadioEpoxyController r0 = r0.f48236h
            if (r0 == 0) goto La
            r0.restartMotion()
        La:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
            r0 = this;
            super.onBottomSheetExpanded()
            com.apple.android.music.radio2.RadioEpoxyController r0 = r0.f48236h
            if (r0 == 0) goto La
            r0.pauseMotion()
        La:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(J4.C1483x r2) {
            r1 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r2, r0)
            android.os.Bundle r2 = r1.getArguments()
            r1.z1(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            lh.b r3 = p248lh.b.b()
            r0 = 0
            com.apple.android.music.radio2.w$b r1 = r2.f48232Q
            r3.j(r0, r1, r0)
            com.apple.android.music.radio2.v r3 = new com.apple.android.music.radio2.v
            r0 = 0
            r3.<init>(r2, r0)
            r2.l = r3
            com.apple.android.music.library3.l r3 = new com.apple.android.music.library3.l
            r0 = 1
            r3.<init>(r2, r0)
            r2.f48239x = r3
            com.apple.android.music.common.actionsheet.b0 r3 = new com.apple.android.music.common.actionsheet.b0
            r0 = 2
            r3.<init>(r2, r0)
            r2.f48240y = r3
            com.apple.android.music.library2.x r3 = new com.apple.android.music.library2.x
            r0 = 1
            r3.<init>(r2, r0)
            r2.f48229H = r3
            com.apple.android.music.library2.y r3 = new com.apple.android.music.library2.y
            r3.<init>(r2, r0)
            r2.f48230L = r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r10, android.view.ViewGroup r11, android.os.Bundle r12) {
            r9 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r10, r0)
            super.onCreateView(r10, r11, r12)
            java.lang.String r12 = "radio"
            r9.setPlayActivityFeatureName(r12)
            q8.W2 r12 = androidx.databinding.g.f30585b
            r0 = 2131558978(0x7f0d0242, float:1.8743287E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r10 = androidx.databinding.g.d(r10, r0, r11, r1, r12)
            q8.z4 r10 = (p338q8.AbstractC6226z4) r10
            androidx.compose.ui.platform.ComposeView r11 = r10.f74025Y
            p1.i1$c r12 = p1.i1.c.f67935a
            r11.setViewCompositionStrategy(r12)
            H0.h r12 = com.apple.android.music.radio2.a.f48149b
            r11.setContent(r12)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r11 = r10.f74027a0
            java.lang.String r12 = "groupingRecycler"
            kotlin.jvm.internal.l.f(r11, r12)
            androidx.lifecycle.C r12 = r9.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r9.getFloatingElementsViewModel()
            androidx.lifecycle.H r2 = r2.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r11, r12, r2, r1)
            r9.f48235g = r10
            com.apple.android.music.radio2.RadioEpoxyController r3 = new com.apple.android.music.radio2.RadioEpoxyController
            androidx.fragment.app.t r4 = r9.requireActivity()
            java.lang.String r10 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r4, r10)
            com.apple.android.music.radio2.RadioViewModel r5 = r9.y1()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r6 = r9.getFloatingElementsViewModel()
            Xa.b r7 = new Xa.b
            androidx.lifecycle.C r10 = r9.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r10, r0)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r11 = r9.x1()
            r7.<init>(r10, r11)
            androidx.lifecycle.C r8 = r9.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r8, r0)
            r3.<init>(r4, r5, r6, r7, r8)
            q8.z4 r10 = r9.f48235g
            r11 = 0
            java.lang.String r12 = "mBinding"
            if (r10 == 0) goto La2
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r10 = r10.f74027a0
            r10.setController(r3)
            r9.f48236h = r3
            ja.u0 r10 = p202ja.C5143u0.f60961a
            r10.getClass()
            Qj.b0 r10 = p202ja.C5143u0.l()
            r0 = 3
            androidx.lifecycle.CoroutineLiveData r10 = androidx.lifecycle.C2916n.b(r10, r11, r0)
            androidx.lifecycle.C r0 = r9.getViewLifecycleOwner()
            com.apple.android.music.radio2.RadioFragment$setupListeners$1 r1 = new com.apple.android.music.radio2.RadioFragment$setupListeners$1
            r1.<init>(r9)
            r10.observe(r0, r1)
            q8.z4 r9 = r9.f48235g
            if (r9 == 0) goto L9e
            android.view.View r9 = r9.f30564d
            return r9
        L9e:
            kotlin.jvm.internal.l.m(r12)
            throw r11
        La2:
            kotlin.jvm.internal.l.m(r12)
            throw r11
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.radio2.w$b r1 = r1.f48232Q
            r0.l(r1)
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            q8.z4 r0 = r2.f48235g
            r1 = 0
            if (r0 == 0) goto L10
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f74027a0
            r0.z0()
            r2.f48236h = r1
            return
        L10:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean r3) {
            r2 = this;
            super.onFragmentChange(r3)
            if (r3 == 0) goto L46
            r2.reload()
            androidx.recyclerview.widget.RecyclerView r3 = r2.getRecyclerView()
            r0 = 0
            if (r3 == 0) goto L14
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
            goto L15
        L14:
            r3 = r0
        L15:
            boolean r1 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r1 == 0) goto L1c
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            goto L1d
        L1c:
            r3 = r0
        L1d:
            if (r3 == 0) goto L46
            com.apple.android.music.radio2.RadioViewModel r2 = r2.y1()
            androidx.lifecycle.H r2 = r2.getBannerLiveResult()
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.T0 r2 = (com.apple.android.music.common.T0) r2
            if (r2 == 0) goto L34
            T r2 = r2.f40704c
            R7.a r2 = (R7.a) r2
            goto L35
        L34:
            r2 = r0
        L35:
            if (r2 == 0) goto L38
            r0 = r2
        L38:
            if (r0 == 0) goto L46
            Q7.n$a r2 = Q7.n.f15730a
            int r3 = r3.e1()
            r2.getClass()
            Q7.n.a.f(r0, r3)
        L46:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean r2) {
            r1 = this;
            super.onFragmentHidden(r2)
            if (r2 != 0) goto Lc
            boolean r0 = r1.f48231M
            if (r0 == 0) goto Lc
            r1.A1()
        Lc:
            if (r2 == 0) goto L16
            com.apple.android.music.radio2.RadioEpoxyController r1 = r1.f48236h
            if (r1 == 0) goto L1d
            r1.pauseMotion()
            return
        L16:
            com.apple.android.music.radio2.RadioEpoxyController r1 = r1.f48236h
            if (r1 == 0) goto L1d
            r1.restartMotion()
        L1d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNewIntent(android.content.Intent r2) {
            r1 = this;
            super.onNewIntent(r2)
            if (r2 == 0) goto L18
            android.os.Bundle r0 = r2.getExtras()
            if (r0 == 0) goto L18
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L18
            android.os.Bundle r2 = r2.getExtras()
            r1.z1(r2)
        L18:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            com.apple.android.music.radio2.RadioViewModel r0 = r1.y1()
            com.apple.android.music.radio2.RadioEpoxyController r1 = r1.f48236h
            r0.onSaveInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.f48231M
            if (r0 == 0) goto La
            r1.A1()
        La:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            com.apple.android.music.radio2.RadioEpoxyController r1 = r1.f48236h
            if (r1 == 0) goto Lf
            r1.onSaveInstanceState(r2)
        Lf:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r3 = this;
            super.onStart()
            com.apple.android.music.radio2.RadioEpoxyController r0 = r3.f48236h
            if (r0 == 0) goto Le
            N8.d r1 = r3.getMetricImpressionLogger()
            r0.setImpressionLogger(r1)
        Le:
            r3.reload()
            androidx.fragment.app.t r0 = r3.getActivity()
            if (r0 == 0) goto L23
            android.content.IntentFilter r1 = new android.content.IntentFilter
            java.lang.String r2 = "android.intent.action.TIME_TICK"
            r1.<init>(r2)
            com.apple.android.music.radio2.w$c r3 = r3.f48233T
            r0.registerReceiver(r3, r1)
        L23:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto Le
            com.apple.android.music.radio2.w$c r1 = r1.f48233T
            r0.unregisterReceiver(r1)
        Le:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.c()
            if (r0 == 0) goto L1b
            boolean r0 = r2.a()
            if (r0 == 0) goto L1b
            r1.reload()
            r1.A1()
            r1.P()
            return
        L1b:
            boolean r0 = r2.d()
            if (r0 != 0) goto L29
            boolean r2 = r2.a()
            if (r2 != 0) goto L28
            goto L29
        L28:
            return
        L29:
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            boolean r2 = r1.initLoadContent()
            if (r2 == 0) goto L24
            java.util.LinkedHashSet r2 = r1.f41516d
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L24
            r2 = 1
            r1.showLoader(r2)
            O4.C r2 = new O4.C
            r3 = 3
            r2.<init>(r1, r3)
            r3 = 0
            r1.s1(r3, r2)
        L24:
            java.lang.String r2 = r1.pageUrl
            r1.onPageContentReady(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r2 = this;
            r2.removeErrorPage()
            boolean r0 = r2.initLoadContent()
            if (r0 == 0) goto L1f
            java.util.LinkedHashSet r0 = r2.f41516d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1f
            r0 = 1
            r2.showLoader(r0)
            O4.C r0 = new O4.C
            r1 = 3
            r0.<init>(r2, r1)
            r1 = 0
            r2.s1(r1, r0)
        L1f:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L11
            com.apple.android.music.radio2.RadioEpoxyController r0 = r1.f48236h
            if (r0 == 0) goto L11
            com.airbnb.epoxy.s r0 = r0.getAdapter()
            if (r0 == 0) goto L11
            int r0 = r0.l
            if (r0 <= 0) goto L11
            return
        L11:
            super.showLoader(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    public final void u1() {
            r1 = this;
            com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = r1.x1()
            r0 = 1
            r1.reload(r0)
            return
    }

    public final com.apple.android.music.viewmodel.SocialBadgingViewModel x1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48238k
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r0
            return r0
    }

    public final com.apple.android.music.radio2.RadioViewModel y1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48237j
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.radio2.RadioViewModel r0 = (com.apple.android.music.radio2.RadioViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.common.J0
    public final boolean z(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "bannerId"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.radio2.RadioViewModel r1 = r1.y1()
            androidx.lifecycle.H r1 = r1.getBannerLiveResult()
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

    public final void z1(android.os.Bundle r10) {
            r9 = this;
            if (r10 != 0) goto L3
            return
        L3:
            java.util.Set r0 = r10.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r10.get(r1)
            java.util.Objects.toString(r1)
            goto Lb
        L1f:
            java.lang.String r0 = "intent_key_play_content_url"
            java.lang.String r1 = r10.getString(r0)
            java.lang.String r2 = "intent_key_is_url_from_user_tap"
            r3 = 0
            boolean r4 = r10.getBoolean(r2, r3)
            java.lang.String r5 = "requireContext(...)"
            r6 = -1
            java.lang.String r7 = "page_code"
            if (r4 == 0) goto L5a
            int r4 = r10.getInt(r7, r6)
            r8 = 57
            if (r4 == r8) goto L52
            r8 = 58
            if (r4 == r8) goto L4a
            android.content.Context r9 = r9.requireContext()
            kotlin.jvm.internal.l.f(r9, r5)
            com.apple.android.music.player.L0.J(r9, r1)
            goto L64
        L4a:
            com.apple.android.music.radio2.RadioViewModel r9 = r9.y1()
            r9.getGenreStationId(r1)
            goto L64
        L52:
            com.apple.android.music.radio2.RadioViewModel r9 = r9.y1()
            r9.getPersonalStationItem(r1)
            goto L64
        L5a:
            android.content.Context r9 = r9.requireContext()
            kotlin.jvm.internal.l.f(r9, r5)
            com.apple.android.music.player.L0.J(r9, r1)
        L64:
            r10.putBoolean(r2, r3)
            r10.putInt(r7, r6)
            r9 = 0
            r10.putString(r0, r9)
            return
    }
}
