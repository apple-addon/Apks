package com.apple.android.music.search.fragments.activityfragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "LN8/r;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLandingFragment extends com.apple.android.music.common.BaseActivityFragment implements N8.r {
    public static final com.apple.android.music.search.d l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p338q8.AbstractC6082qc f48841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p338q8.B4 f48842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f48843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f48844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48845h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f48846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.CharSequence f48847k;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48848a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.LOADING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.CACHED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.a.f48848a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.B4 f48849a;

        public b(p338q8.B4 r1) {
                r0 = this;
                r0.<init>()
                r0.f48849a = r1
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
                goto L2d
            L18:
                com.apple.android.music.search.fragments.activityfragment.d r4 = new com.apple.android.music.search.fragments.activityfragment.d
                q8.B4 r2 = r2.f48849a
                r4.<init>(r2)
                r2 = 1479450297(0x582e9eb9, float:7.679869E14)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment f48850a;

        public c(com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1) {
                r0 = this;
                r0.f48850a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = r0.f48850a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment f48851a;

        public d(com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1) {
                r0 = this;
                r0.f48851a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = r0.f48851a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment f48852a;

        public e(com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1) {
                r0 = this;
                r0.f48852a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = r0.f48852a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.e f48853a;

        public f(com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.e r1) {
                r0 = this;
                r0.f48853a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$e r0 = r0.f48853a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48854a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f48854a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48854a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48855a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f48855a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48855a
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
            com.apple.android.music.search.d r0 = new com.apple.android.music.search.d
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint
            r0.<init>()
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l = r0
            return
    }

    public SearchLandingFragment() {
            r5 = this;
            r5.<init>()
            F5.j r0 = new F5.j
            r1 = 5
            r0.<init>(r5, r1)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.search.SearchViewModel> r2 = com.apple.android.music.search.SearchViewModel.class
            vi.d r2 = r1.b(r2)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$c r3 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$c
            r3.<init>(r5)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$d r4 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$d
            r4.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f48839b = r0
            Sb.w1 r0 = new Sb.w1
            r2 = 5
            r0.<init>(r5, r2)
            ai.t r0 = p020ai.l.b(r0)
            r5.f48843f = r0
            I.s0 r0 = new I.s0
            r0.<init>(r5, r2)
            ai.t r0 = p020ai.l.b(r0)
            r5.f48844g = r0
            Ck.h0 r0 = new Ck.h0
            r2 = 7
            r0.<init>(r5, r2)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$e r2 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$e
            r2.<init>(r5)
            ai.m r3 = p020ai.m.NONE
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$f r4 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$f
            r4.<init>(r2)
            ai.k r2 = p020ai.l.a(r3, r4)
            java.lang.Class<com.apple.android.music.search2.SearchLandingViewModel> r3 = com.apple.android.music.search2.SearchLandingViewModel.class
            vi.d r1 = r1.b(r3)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$g r3 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$g
            r3.<init>(r2)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$h r4 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$h
            r4.<init>(r2)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r3, r4, r0)
            r5.f48845h = r0
            Rb.h r0 = new Rb.h
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f48846j = r0
            return
    }

    public static p184ic.b r1(com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1) {
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r1.metricsPageRenderEvent
            r0.<init>(r1)
            return r0
    }

    @Override // N8.r
    public final java.lang.String F0() {
            r0 = this;
            com.apple.android.music.search2.SearchLandingViewModel r0 = r0.t1()
            java.lang.String r0 = r0.getDataSetId()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            com.apple.android.music.metrics.d r0 = r0.f48840c
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Search_SearchLanding"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "SearchLanding"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            com.apple.android.music.search2.SearchLandingViewModel r0 = r0.t1()
            java.lang.String r0 = r0.getMainDataMetricsPageUrl()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            q8.B4 r0 = r0.f48842e
            if (r0 == 0) goto L7
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f69602b0
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.f48846j
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean logPageEvent(java.lang.String r1) {
            r0 = this;
            r1 = 1
            r0.setPageReadyForMetric(r1)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            if (r3 == 0) goto L11
            java.lang.String r0 = "orientation_change"
            r1 = 0
            r3.getBoolean(r0, r1)
            java.lang.String r0 = "previous_search_query"
            r1 = 0
            r3.getCharSequence(r0, r1)
        L11:
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L1a
            r2.isAddMusicMode()
        L1a:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onCreateView(r5, r6, r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131558979(0x7f0d0243, float:1.874329E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            q8.B4 r5 = (p338q8.B4) r5
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            r5.g0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r4.getMainViewModel()
            androidx.lifecycle.MutableLiveData r6 = r6.getLiveStatusBarHeight()
            r5.p0(r6)
            boolean r6 = r4.isTablet()
            if (r6 == 0) goto L51
            q8.S8 r6 = r5.f69606f0
            android.view.View r6 = r6.f30564d
            java.lang.String r7 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            if (r7 == 0) goto L49
            android.content.Context r0 = r4.requireContext()
            int r0 = com.apple.android.music.utils.f1.d(r0)
            r7.height = r0
            r6.setLayoutParams(r7)
            goto L51
        L49:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r4.<init>(r5)
            throw r4
        L51:
            com.apple.android.music.viewmodel.FloatingElementsViewModel r6 = r4.getFloatingElementsViewModel()
            androidx.lifecycle.H r6 = r6.getFloatingElementColorScheme()
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            K.P r0 = new K.P
            q8.lc r2 = r5.f69600Z
            r3 = 7
            r0.<init>(r2, r3)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r0)
            r6.observe(r7, r3)
            com.apple.android.music.common.views.CustomSearchView r6 = r2.f72911c0
            r6.setIconifiedByDefault(r1)
            int r6 = p202ja.M0.b()
            r7 = 1
            if (r6 != 0) goto L7b
            r6 = r7
            goto L7c
        L7b:
            r6 = r1
        L7c:
            if (r6 == 0) goto L86
            r0 = 2132019424(0x7f1408e0, float:1.9677183E38)
            java.lang.String r0 = r4.getString(r0)
            goto L8d
        L86:
            r0 = 2132019448(0x7f1408f8, float:1.9677231E38)
            java.lang.String r0 = r4.getString(r0)
        L8d:
            com.apple.android.music.common.views.CustomSearchView r3 = r2.f72911c0
            r3.setQueryHint(r0)
            if (r6 == 0) goto L9c
            r6 = 2132017738(0x7f14024a, float:1.9673763E38)
            java.lang.String r6 = r4.getString(r6)
            goto La3
        L9c:
            r6 = 2132017739(0x7f14024b, float:1.9673765E38)
            java.lang.String r6 = r4.getString(r6)
        La3:
            com.apple.android.music.common.views.CustomTextView r0 = r2.f72908Z
            r0.setContentDescription(r6)
            r0.setVisibility(r1)
            p1.i1$c r6 = p1.i1.c.f67935a
            androidx.compose.ui.platform.ComposeView r0 = r5.f69599Y
            r0.setViewCompositionStrategy(r6)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$b r6 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$b
            r6.<init>(r5)
            H0.h r2 = new H0.h
            r3 = 505163943(0x1e1c30a7, float:8.268632E-21)
            r2.<init>(r3, r6, r7)
            r0.setContent(r2)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r5.f69602b0
            java.lang.String r7 = "landingSearchRecycler"
            kotlin.jvm.internal.l.f(r6, r7)
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r4.getFloatingElementsViewModel()
            androidx.lifecycle.H r0 = r0.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r6, r7, r0, r1)
            r4.f48842e = r5
            android.os.Bundle r6 = r4.getArguments()
            if (r6 == 0) goto Le8
            r4.isAddMusicMode()
        Le8:
            java.lang.String r6 = "search"
            r4.setPlayActivityFeatureName(r6)
            q8.B4 r6 = r4.f48842e
            if (r6 == 0) goto Lf9
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r6.f69602b0
            if (r6 == 0) goto Lf9
            r7 = 2
            r6.setOverScrollMode(r7)
        Lf9:
            q8.B4 r6 = r4.f48842e
            if (r6 == 0) goto L10c
            q8.lc r6 = r6.f69600Z
            if (r6 == 0) goto L10c
            com.apple.android.music.collection.mediaapi.viewmodel.k r7 = new com.apple.android.music.collection.mediaapi.viewmodel.k
            r0 = 1
            r7.<init>(r4, r0, r6)
            com.apple.android.music.common.views.CustomTextView r6 = r6.f72908Z
            r6.setOnClickListener(r7)
        L10c:
            boolean r6 = r4.isTablet()
            android.view.View r5 = r5.f30564d
            if (r6 != 0) goto L12c
            q8.B4 r6 = r4.f48842e
            if (r6 == 0) goto L12c
            q8.lc r7 = r6.f69600Z
            if (r7 == 0) goto L12c
            android.view.View r7 = r7.f30564d
            if (r7 == 0) goto L12c
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r6.f69602b0
            if (r6 == 0) goto L12c
            com.apple.android.music.search.fragments.activityfragment.e r0 = new com.apple.android.music.search.fragments.activityfragment.e
            r0.<init>(r7, r4)
            r6.j(r0)
        L12c:
            return r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            q8.qc r0 = r3.f48841d
            r1 = 0
            if (r0 == 0) goto L1d
            android.view.View r0 = r0.f30564d
            if (r0 == 0) goto L1d
            boolean r0 = r0.isAttachedToWindow()
            r2 = 1
            if (r0 != r2) goto L1d
            android.view.ViewGroup r0 = r3.rootView
            q8.qc r2 = r3.f48841d
            if (r2 == 0) goto L19
            android.view.View r2 = r2.f30564d
            goto L1a
        L19:
            r2 = r1
        L1a:
            r0.removeView(r2)
        L1d:
            r3.f48847k = r1
            r3.f48841d = r1
            r3.f48842e = r1
            super.onDestroyView()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean r1) {
            r0 = this;
            super.onFragmentChange(r1)
            if (r1 == 0) goto L8
            r0.w1()
        L8:
            r0.x1()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r0 = this;
            super.onPause()
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r0.v1()
            r0.logDisplayDurationTimes()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f r3) {
            r2 = this;
            java.lang.String r0 = "svPlaylistSessionEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.toString()
            r3.toString()
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG
            com.apple.android.medialibrary.playlist.events.f$a r1 = r3.f37813a
            if (r1 != r0) goto L14
            super.onSVPlaylistSessionEvent(r3)
        L14:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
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
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = r0.booleanValue()
            java.lang.String r2 = "orientation_change"
            r4.putBoolean(r2, r0)
            java.lang.CharSequence r0 = r3.f48847k
            if (r0 == 0) goto L2e
            java.lang.String r2 = "previous_search_query"
            r4.putCharSequence(r2, r0)
        L2e:
            r3.f48847k = r1
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSignInSuccessful() {
            r0 = this;
            r0.s1()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            com.apple.android.music.metrics.d r0 = r2.f48840c
            if (r0 != 0) goto Le
            com.apple.android.music.metrics.d r0 = new com.apple.android.music.metrics.d
            r0.<init>()
            r2.f48840c = r0
        Le:
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r2.v1()
            com.apple.android.music.metrics.d r1 = r2.f48840c
            r0.setImpressionLogger(r1)
            r2.x1()
            r2.s1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSubscriptionStatusUpdateEvent(r2)
            r1.s1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r6, r0)
            super.onViewCreated(r6, r7)
            q8.B4 r6 = r5.f48842e
            if (r6 == 0) goto L3a
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r6.f69602b0
            if (r6 == 0) goto L3a
            android.content.Context r7 = r5.getContext()
            if (r7 == 0) goto L36
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager
            r0.<init>(r7)
            com.apple.android.music.common.MainActivityViewModel r1 = r5.getMainViewModel()
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveStatusBarHeight()
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            b0.g1 r3 = new b0.g1
            r4 = 1
            r3.<init>(r5, r7, r0, r4)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$sam$androidx_lifecycle_Observer$0 r7 = new com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$sam$androidx_lifecycle_Observer$0
            r7.<init>(r3)
            r1.observe(r2, r7)
            goto L37
        L36:
            r0 = 0
        L37:
            r6.setLayoutManager(r0)
        L3a:
            q8.B4 r6 = r5.f48842e
            if (r6 == 0) goto L49
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r6.f69602b0
            if (r6 == 0) goto L49
            com.apple.android.music.search2.SearchLandingEpoxyController r7 = r5.v1()
            r6.setController(r7)
        L49:
            com.apple.android.music.search2.SearchLandingViewModel r6 = r5.t1()
            androidx.lifecycle.MutableLiveData r6 = r6.getPageResponse()
            if (r6 == 0) goto L60
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.d r0 = new com.apple.android.music.collection.mediaapi.fragment.d
            r1 = 3
            r0.<init>(r5, r1)
            r6.observe(r7, r0)
        L60:
            r5.w1()
            q8.B4 r6 = r5.f48842e
            if (r6 == 0) goto Lcf
            q8.lc r7 = r6.f69600Z
            android.view.View r7 = r7.f30564d
            java.lang.String r0 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            boolean r0 = r7.isLaidOut()
            eightbitlab.com.blurview.BlurView r1 = r6.f69601a0
            if (r0 == 0) goto La5
            boolean r0 = r7.isLayoutRequested()
            if (r0 != 0) goto La5
            java.lang.String r0 = "floatingSearchBarBlur"
            kotlin.jvm.internal.l.f(r1, r0)
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L9d
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r2 = r7.getPaddingStart()
            r0.setMarginStart(r2)
            int r7 = r7.getPaddingEnd()
            r0.setMarginEnd(r7)
            r1.setLayoutParams(r0)
            goto Lad
        L9d:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r5.<init>(r6)
            throw r5
        La5:
            com.apple.android.music.search.fragments.activityfragment.c r0 = new com.apple.android.music.search.fragments.activityfragment.c
            r0.<init>(r6)
            r7.addOnLayoutChangeListener(r0)
        Lad:
            androidx.fragment.app.t r5 = r5.requireActivity()
            android.view.Window r5 = r5.getWindow()
            android.view.View r5 = r5.getDecorView()
            java.lang.String r7 = "getDecorView(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            eightbitlab.com.blurview.BlurTarget r6 = r6.f69598X
            nh.a r6 = r1.b(r6)
            nh.a r6 = r6.c()
            android.graphics.drawable.Drawable r5 = r5.getBackground()
            r6.d(r5)
        Lcf:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r1 = this;
            r0 = 1
            r1.showLoader(r0)
            r1.removeErrorPage()
            r1.w1()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, com.apple.android.music.library2.J
    public final void removeErrorPage() {
            r3 = this;
            super.removeErrorPage()
            android.view.ViewGroup r0 = r3.rootView
            if (r0 == 0) goto L24
            q8.qc r1 = r3.f48841d
            if (r1 == 0) goto L24
            r2 = 0
            if (r1 == 0) goto L11
            android.view.View r1 = r1.f30564d
            goto L12
        L11:
            r1 = r2
        L12:
            r0.removeView(r1)
            q8.B4 r0 = r3.f48842e
            if (r0 == 0) goto L1d
            r1 = 0
            r0.o0(r1)
        L1d:
            android.view.ViewGroup r0 = r3.rootView
            r0.requestLayout()
            r3.f48841d = r2
        L24:
            return
    }

    public final void s1() {
            r2 = this;
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r2.v1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getMSearchUpsell()
            if (r0 == 0) goto L20
            boolean r0 = A.b.g()
            if (r0 == 0) goto L20
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r2.v1()
            r1 = 0
            r0.setMSearchUpsell(r1)
            r0 = 1
            r1 = 0
            r2.showLoader(r0, r1)
            r2.w1()
        L20:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r4 = this;
            q8.B4 r0 = r4.f48842e
            if (r0 == 0) goto Lc
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f69602b0
            if (r0 == 0) goto Lc
            r1 = 0
            r0.u0(r1)
        Lc:
            android.view.View r0 = r4.getView()
            if (r0 == 0) goto L1d
            androidx.room.C r1 = new androidx.room.C
            r2 = 2
            r1.<init>(r4, r2)
            r2 = 50
            r0.postDelayed(r1, r2)
        L1d:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r5) {
            r4 = this;
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r4.v1()
            r0.getItemCount()
            boolean r0 = r4.f48838a
            if (r0 != 0) goto L19
            if (r5 == 0) goto L19
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r4.v1()
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto L19
            goto Ldb
        L19:
            r0 = 0
            r4.f48838a = r0
            super.showLoader(r5)
            if (r5 == 0) goto L91
            com.apple.android.music.search2.SearchLandingEpoxyController r5 = r4.v1()
            int r5 = r5.getItemCount()
            if (r5 != 0) goto L91
            q8.B4 r5 = r4.f48842e
            if (r5 != 0) goto L31
            goto Ldb
        L31:
            q8.qc r5 = r5.f69604d0
            q8.lc r1 = r5.f73301Y
            com.apple.android.music.common.views.CustomSearchView r1 = r1.f72911c0
            r1.setVisibility(r0)
            q8.lc r5 = r5.f73301Y
            com.apple.android.music.common.views.CustomTextView r1 = r5.f72908Z
            r1.setVisibility(r0)
            int r1 = p202ja.M0.b()
            if (r1 != 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = r0
        L4a:
            if (r1 == 0) goto L54
            r2 = 2132019424(0x7f1408e0, float:1.9677183E38)
            java.lang.String r2 = r4.getString(r2)
            goto L5b
        L54:
            r2 = 2132019448(0x7f1408f8, float:1.9677231E38)
            java.lang.String r2 = r4.getString(r2)
        L5b:
            kotlin.jvm.internal.l.d(r2)
            if (r1 == 0) goto L68
            r1 = 2132017738(0x7f14024a, float:1.9673763E38)
            java.lang.String r1 = r4.getString(r1)
            goto L6f
        L68:
            r1 = 2132017739(0x7f14024b, float:1.9673765E38)
            java.lang.String r1 = r4.getString(r1)
        L6f:
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.music.common.views.CustomSearchView r3 = r5.f72911c0
            java.util.Objects.toString(r3)
            com.apple.android.music.common.views.CustomSearchView r3 = r5.f72911c0
            r3.setQueryHint(r2)
            com.apple.android.music.common.views.CustomTextView r2 = r5.f72908Z
            r2.setContentDescription(r1)
            com.apple.android.music.common.views.CustomSearchView r1 = r5.f72911c0
            r1.setIconifiedByDefault(r0)
            com.apple.android.music.common.views.CustomTextView r5 = r5.f72908Z
            com.apple.android.music.search.fragments.activityfragment.b r0 = new com.apple.android.music.search.fragments.activityfragment.b
            r0.<init>(r4)
            r5.setOnClickListener(r0)
            return
        L91:
            q8.B4 r5 = r4.f48842e
            if (r5 == 0) goto La0
            q8.qc r5 = r5.f69604d0
            if (r5 == 0) goto La0
            q8.lc r5 = r5.f73301Y
            if (r5 == 0) goto La0
            com.apple.android.music.common.views.CustomSearchView r5 = r5.f72911c0
            goto La1
        La0:
            r5 = 0
        La1:
            java.util.Objects.toString(r5)
            q8.B4 r5 = r4.f48842e
            r0 = 8
            if (r5 == 0) goto Lb9
            q8.qc r5 = r5.f69604d0
            if (r5 == 0) goto Lb9
            q8.lc r5 = r5.f73301Y
            if (r5 == 0) goto Lb9
            com.apple.android.music.common.views.CustomSearchView r5 = r5.f72911c0
            if (r5 == 0) goto Lb9
            r5.setVisibility(r0)
        Lb9:
            q8.B4 r5 = r4.f48842e
            if (r5 == 0) goto Lcc
            q8.qc r5 = r5.f69604d0
            if (r5 == 0) goto Lcc
            q8.lc r5 = r5.f73301Y
            if (r5 == 0) goto Lcc
            com.apple.android.music.common.views.CustomTextView r5 = r5.f72908Z
            if (r5 == 0) goto Lcc
            r5.setVisibility(r0)
        Lcc:
            q8.B4 r4 = r4.f48842e
            if (r4 == 0) goto Ldb
            q8.qc r4 = r4.f69604d0
            if (r4 == 0) goto Ldb
            android.view.View r4 = r4.f30564d
            if (r4 == 0) goto Ldb
            r4.setVisibility(r0)
        Ldb:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showNetworkErrorPage() {
            r1 = this;
            super.showNetworkErrorPage()
            q8.qc r0 = r1.u1()
            r1.f48841d = r0
            android.view.ViewGroup r1 = r1.rootView
            r1.requestLayout()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showResponseErrorPage() {
            r1 = this;
            super.showResponseErrorPage()
            q8.qc r0 = r1.u1()
            r1.f48841d = r0
            android.view.ViewGroup r1 = r1.rootView
            r1.requestLayout()
            return
    }

    public final com.apple.android.music.search2.SearchLandingViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48845h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.search2.SearchLandingViewModel r0 = (com.apple.android.music.search2.SearchLandingViewModel) r0
            return r0
    }

    public final p338q8.AbstractC6082qc u1() {
            r5 = this;
            q8.B4 r0 = r5.f48842e
            r1 = 1
            if (r0 == 0) goto L8
            r0.o0(r1)
        L8:
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.ViewGroup r2 = r5.rootView
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131560219(0x7f0d071b, float:1.8745804E38)
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r0, r4, r2, r1, r3)
            r1 = r0
            q8.qc r1 = (p338q8.AbstractC6082qc) r1
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            r1.g0(r2)
            com.apple.android.music.common.MainActivityViewModel r2 = r5.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveStatusBarHeight()
            r1.q0(r2)
            boolean r2 = r5.isTablet()
            r1.p0(r2)
            boolean r2 = r5.isTablet()
            if (r2 == 0) goto L47
            android.content.Context r2 = r5.getContext()
            int r2 = com.apple.android.music.utils.f1.d(r2)
            float r2 = (float) r2
            goto L48
        L47:
            r2 = 0
        L48:
            r1.o0(r2)
            android.content.Context r2 = r5.getContext()
            if (r2 == 0) goto L59
            r3 = 2132019448(0x7f1408f8, float:1.9677231E38)
            java.lang.String r2 = r2.getString(r3)
            goto L5a
        L59:
            r2 = 0
        L5a:
            q8.lc r1 = r1.f73301Y
            com.apple.android.music.common.views.CustomSearchView r3 = r1.f72911c0
            r3.setQueryHint(r2)
            com.apple.android.music.common.views.CustomSearchView r2 = r1.f72911c0
            r3 = 0
            r2.setIconifiedByDefault(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72908Z
            r1.setVisibility(r3)
            r2 = 2132017739(0x7f14024b, float:1.9673765E38)
            java.lang.String r2 = r5.getString(r2)
            r1.setContentDescription(r2)
            a7.f r2 = new a7.f
            r3 = 2
            r2.<init>(r5, r3)
            r1.setOnClickListener(r2)
            java.lang.String r5 = "apply(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            q8.qc r0 = (p338q8.AbstractC6082qc) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
            r1 = this;
            android.util.DisplayMetrics r1 = com.apple.android.music.utils.f1.g()
            int r1 = r1.widthPixels
            float r1 = (float) r1
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            float r1 = com.apple.android.music.utils.f1.c(r1, r0)
            r0 = 1143930880(0x442f0000, float:700.0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L19
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.search2.SearchLandingEpoxyController v1() {
            r0 = this;
            ai.t r0 = r0.f48844g
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = (com.apple.android.music.search2.SearchLandingEpoxyController) r0
            return r0
    }

    public final void w1() {
            r9 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 != 0) goto L14
            boolean r1 = r9.canLoadContent()
            if (r1 != 0) goto L14
            r0 = 0
            r9.showLoader(r0)
            r9.showNetworkErrorPage()
            return
        L14:
            r1 = 1
            r9.showLoader(r1)
            if (r0 == 0) goto L22
            com.apple.android.music.search2.SearchLandingViewModel r9 = r9.t1()
            r9.getLandingSearchItems()
            return
        L22:
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r0.d()
            androidx.lifecycle.C r0 = r9.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            androidx.lifecycle.x r2 = E.a.g(r0)
            U5.e r3 = new U5.e
            r0 = 6
            r3.<init>(r9, r0)
            Q9.p r4 = new Q9.p
            r0 = 2
            r4.<init>(r9, r0)
            r8 = 0
            r5 = 0
            r7 = 8
            com.apple.android.music.storeapi.stores.ConfigurationStore.awaitBagConfigWithTimeout$default(r1, r2, r3, r4, r5, r7, r8)
            return
    }

    public final void x1() {
            r2 = this;
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r2.v1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getMSearchUpsell()
            if (r0 == 0) goto L39
            androidx.recyclerview.widget.RecyclerView r0 = r2.getRecyclerView()
            if (r0 == 0) goto L39
            androidx.recyclerview.widget.RecyclerView r0 = r2.getRecyclerView()
            if (r0 == 0) goto L1b
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.l.e(r0, r1)
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r0 = r0.e1()
            r1 = 2
            if (r0 > r1) goto L39
            com.apple.android.music.search2.SearchLandingEpoxyController r0 = r2.v1()
            com.apple.android.music.search2.SearchLandingEpoxyController r2 = r2.v1()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getMSearchUpsell()
            r0.logSearchUpsellImpressions(r2)
        L39:
            return
    }
}
