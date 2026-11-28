package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;", "LDa/a;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2ResultsPagerFragment extends Da.a {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f48920u0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p338q8.AbstractC5973k5 f48921f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public androidx.viewpager2.widget.ViewPager2 f48922g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomSearchView f48923h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f48924i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f48925j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f48926k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Ga.e f48927l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public java.util.HashMap<java.lang.Integer, p515z9.f> f48928m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Integer, java.lang.String> f48929n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.a f48930o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public com.google.android.material.tabs.c f48931p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public com.apple.android.music.library2.y f48932q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48933r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48934s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final com.apple.android.music.search.fragments.viewpager.ViewOnLongClickListenerC4069h f48935t0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends A5.b {
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f48936m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final java.util.HashMap<java.lang.Integer, p515z9.f> f48937n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment f48938o;

        public a(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1, com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r2, java.util.HashMap r3, boolean r4, int r5) {
                r0 = this;
                r0.f48938o = r1
                r0.<init>(r2)
                r0.l = r4
                r0.f48936m = r5
                r0.f48937n = r3
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
                r0 = this;
                java.util.HashMap<java.lang.Integer, z9.f> r0 = r0.f48937n
                if (r0 == 0) goto L9
                int r0 = r0.size()
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // A5.b
        public final androidx.fragment.app.ComponentCallbacksC2867o y(int r5) {
                r4 = this;
                int r0 = r4.f48936m
                boolean r1 = r4.l
                java.util.HashMap<java.lang.Integer, z9.f> r2 = r4.f48937n
                if (r2 == 0) goto L13
                java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
                java.lang.Object r2 = r2.get(r3)
                z9.f r2 = (p515z9.f) r2
                goto L14
            L13:
                r2 = 0
            L14:
                int r3 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
                java.util.Objects.toString(r2)
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r4 = r4.f48938o
                if (r2 == 0) goto L24
                int r3 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r4 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.a.a(r4, r2, r5, r1, r0)
                return r4
            L24:
                int r2 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
                z9.f r2 = p515z9.f.NONE
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r4 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.a.a(r4, r2, r5, r1, r0)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48939a = null;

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
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.b.f48939a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment f48940a;

        public c(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1) {
                r0 = this;
                r0.f48940a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = r0.f48940a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.c f48941a;

        public d(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.c r1) {
                r0 = this;
                r0.f48941a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$c r0 = r0.f48941a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48942a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f48942a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48942a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48943a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f48943a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48943a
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
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment f48944a;

        public g(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1) {
                r0 = this;
                r0.f48944a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = r0.f48944a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.g f48945a;

        public h(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.g r1) {
                r0 = this;
                r0.f48945a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$g r0 = r0.f48945a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48946a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f48946a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48946a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48947a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f48947a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48947a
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

    public Search2ResultsPagerFragment() {
            r7 = this;
            r7.<init>()
            r0 = -1
            r7.f48924i0 = r0
            r0 = 1
            r7.f48925j0 = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.f48929n0 = r0
            Ba.A r0 = new Ba.A
            r1 = 5
            r0.<init>(r7, r1)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$c r1 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$c
            r1.<init>(r7)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$d r3 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$d
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.search.Search2PageResultsViewModel> r4 = com.apple.android.music.search.Search2PageResultsViewModel.class
            vi.d r4 = r3.b(r4)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$e r5 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$e
            r5.<init>(r1)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$f r6 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$f
            r6.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r4, r5, r6, r0)
            r7.f48933r0 = r0
            G5.d r0 = new G5.d
            r1 = 4
            r0.<init>(r7, r1)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$g r1 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$g
            r1.<init>(r7)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$h r4 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$h
            r4.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r4)
            java.lang.Class<com.apple.android.music.search2.RecentlySearchedViewModel> r2 = com.apple.android.music.search2.RecentlySearchedViewModel.class
            vi.d r2 = r3.b(r2)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$i r3 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$i
            r3.<init>(r1)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$j r4 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$j
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r2, r3, r4, r0)
            r7.f48934s0 = r0
            com.apple.android.music.search.fragments.viewpager.h r0 = new com.apple.android.music.search.fragments.viewpager.h
            r0.<init>(r7)
            r7.f48935t0 = r0
            return
    }

    public static void I1(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r16, com.apple.android.music.common.T0 r17) {
            r1 = r16
            r0 = r17
            r6 = 1
            java.lang.String r2 = "viewModelResult"
            kotlin.jvm.internal.l.g(r0, r2)
            androidx.recyclerview.widget.RecyclerView r2 = r1.f2835T
            if (r2 == 0) goto L11
            r2.getVisibility()
        L11:
            com.apple.android.music.common.U0 r2 = r0.f40702a
            r7 = -1
            if (r2 != 0) goto L18
            r2 = r7
            goto L20
        L18:
            int[] r3 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.b.f48939a
            int r2 = r2.ordinal()
            r2 = r3[r2]
        L20:
            r8 = 0
            if (r2 == r6) goto L544
            r3 = 3
            r4 = 2
            if (r2 == r4) goto L35
            if (r2 == r3) goto L35
            r0 = 4
            if (r2 == r0) goto L2e
            goto L557
        L2e:
            r1.C1()
            r1.showResponseErrorPage(r8)
            return
        L35:
            r1.C1()
            java.util.HashMap<java.lang.Integer, z9.f> r2 = r1.f48928m0
            if (r2 != 0) goto L44a
            T r0 = r0.f40704c
            com.apple.android.music.search.Search2PageResultsViewModel$d r0 = (com.apple.android.music.search.Search2PageResultsViewModel.d) r0
            if (r0 == 0) goto L447
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r0 = r0.f48812a
            if (r0 == 0) goto L447
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r2 = r1.f2844c0
            if (r2 == 0) goto L58
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r0.getSearchResultsResponse()
            if (r5 == 0) goto L55
            com.apple.android.music.mediaapi.models.QueryContext r5 = r5.getQueryContext()
            goto L56
        L55:
            r5 = 0
        L56:
            r2.queryContext = r5
        L58:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r2 = r1.f2844c0
            if (r2 == 0) goto L7b
            com.apple.android.music.mediaapi.models.QueryContext r2 = r2.queryContext
            if (r2 == 0) goto L7b
            com.apple.android.music.search.Search2PageResultsViewModel r5 = r1.K1()
            if (r5 == 0) goto L77
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r5.getSearchResultsMeta()
            if (r5 == 0) goto L77
            com.apple.android.music.mediaapi.models.internals.Metrics r5 = r5.getMetrics()
            if (r5 == 0) goto L77
            java.lang.String r5 = r5.getDataSetId()
            goto L78
        L77:
            r5 = 0
        L78:
            r2.setDataSetId(r5)
        L7b:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r2 = r1.f2844c0
            if (r2 == 0) goto L8a
            com.apple.android.music.mediaapi.models.QueryContext r5 = r2.queryContext
            if (r5 == 0) goto L8a
            java.lang.String r2 = r2.getNewSearchTerm()
            r5.setSearchTerm(r2)
        L8a:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r2 = r1.f2844c0
            if (r2 == 0) goto La2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r0.getSearchResultsResponse()
            if (r5 == 0) goto L9f
            com.apple.android.music.mediaapi.models.QueryContext r5 = r5.getQueryContext()
            if (r5 == 0) goto L9f
            com.apple.android.music.mediaapi.models.internals.Citation[] r5 = r5.getCitations()
            goto La0
        L9f:
            r5 = 0
        La0:
            r2.citations = r5
        La2:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r2 = r1.f2844c0
            if (r2 == 0) goto Lba
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r0.getSearchResultsResponse()
            if (r5 == 0) goto Lb7
            com.apple.android.music.mediaapi.models.QueryContext r5 = r5.getQueryContext()
            if (r5 == 0) goto Lb7
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r5 = r5.getLinks()
            goto Lb8
        Lb7:
            r5 = 0
        Lb8:
            r2.links = r5
        Lba:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r0.getSearchResultsResponse()
            if (r2 == 0) goto Lc5
            com.apple.android.music.mediaapi.models.QueryContext r2 = r2.getQueryContext()
            goto Lc6
        Lc5:
            r2 = 0
        Lc6:
            q8.k5 r5 = r1.f48921f0
            if (r5 == 0) goto Ld5
            if (r2 == 0) goto Ld1
            java.lang.String r10 = r2.getText()
            goto Ld2
        Ld1:
            r10 = 0
        Ld2:
            r5.t0(r10)
        Ld5:
            q8.k5 r5 = r1.f48921f0
            if (r5 == 0) goto Le4
            if (r2 == 0) goto Le0
            java.lang.String r10 = r2.getAnswer()
            goto Le1
        Le0:
            r10 = 0
        Le1:
            r5.u0(r10)
        Le4:
            q8.k5 r5 = r1.f48921f0
            if (r5 == 0) goto L210
            if (r2 == 0) goto L10a
            com.apple.android.music.mediaapi.models.internals.Citation[] r10 = r2.getCitations()
            if (r10 == 0) goto L10a
            int r10 = r10.length
            if (r10 != 0) goto Lf4
            goto L10a
        Lf4:
            com.apple.android.music.mediaapi.models.internals.Citation[] r10 = r2.getCitations()
            if (r10 == 0) goto L100
            int r10 = r10.length
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            goto L101
        L100:
            r10 = 0
        L101:
            if (r10 != 0) goto L104
            goto L10d
        L104:
            int r11 = r10.intValue()
            if (r11 != 0) goto L10d
        L10a:
            r3 = 0
            goto L20d
        L10d:
            if (r10 != 0) goto L110
            goto L12a
        L110:
            int r11 = r10.intValue()
            if (r11 != r6) goto L12a
            com.apple.android.music.mediaapi.models.internals.Citation[] r3 = r2.getCitations()
            if (r3 == 0) goto L10a
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.internals.Citation r3 = (com.apple.android.music.mediaapi.models.internals.Citation) r3
            if (r3 == 0) goto L10a
            java.lang.String r3 = r3.getSource()
            goto L20d
        L12a:
            java.lang.String r11 = "getString(...)"
            if (r10 != 0) goto L12f
            goto L171
        L12f:
            int r12 = r10.intValue()
            if (r12 != r4) goto L171
            com.apple.android.music.mediaapi.models.internals.Citation[] r3 = r2.getCitations()
            if (r3 == 0) goto L144
            r3 = r3[r8]
            if (r3 == 0) goto L144
            java.lang.String r3 = r3.getSource()
            goto L145
        L144:
            r3 = 0
        L145:
            com.apple.android.music.mediaapi.models.internals.Citation[] r10 = r2.getCitations()
            if (r10 == 0) goto L154
            r10 = r10[r6]
            if (r10 == 0) goto L154
            java.lang.String r10 = r10.getSource()
            goto L155
        L154:
            r10 = 0
        L155:
            android.content.res.Resources r12 = r1.getResources()
            r13 = 2132020073(0x7f140b69, float:1.9678499E38)
            java.lang.String r12 = r12.getString(r13)
            kotlin.jvm.internal.l.f(r12, r11)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r10}
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r3 = java.lang.String.format(r12, r3)
            goto L20d
        L171:
            if (r10 != 0) goto L174
            goto L1c5
        L174:
            int r10 = r10.intValue()
            if (r10 != r3) goto L1c5
            com.apple.android.music.mediaapi.models.internals.Citation[] r10 = r2.getCitations()
            if (r10 == 0) goto L189
            r10 = r10[r8]
            if (r10 == 0) goto L189
            java.lang.String r10 = r10.getSource()
            goto L18a
        L189:
            r10 = 0
        L18a:
            com.apple.android.music.mediaapi.models.internals.Citation[] r12 = r2.getCitations()
            if (r12 == 0) goto L199
            r12 = r12[r6]
            if (r12 == 0) goto L199
            java.lang.String r12 = r12.getSource()
            goto L19a
        L199:
            r12 = 0
        L19a:
            com.apple.android.music.mediaapi.models.internals.Citation[] r13 = r2.getCitations()
            if (r13 == 0) goto L1a9
            r13 = r13[r4]
            if (r13 == 0) goto L1a9
            java.lang.String r13 = r13.getSource()
            goto L1aa
        L1a9:
            r13 = 0
        L1aa:
            android.content.res.Resources r14 = r1.getResources()
            r15 = 2132020003(0x7f140b23, float:1.9678357E38)
            java.lang.String r14 = r14.getString(r15)
            kotlin.jvm.internal.l.f(r14, r11)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r12, r13}
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r10, r3)
            java.lang.String r3 = java.lang.String.format(r14, r3)
            goto L20d
        L1c5:
            com.apple.android.music.mediaapi.models.internals.Citation[] r10 = r2.getCitations()
            if (r10 == 0) goto L1d4
            r10 = r10[r8]
            if (r10 == 0) goto L1d4
            java.lang.String r10 = r10.getSource()
            goto L1d5
        L1d4:
            r10 = 0
        L1d5:
            com.apple.android.music.mediaapi.models.internals.Citation[] r12 = r2.getCitations()
            if (r12 == 0) goto L1e4
            r12 = r12[r6]
            if (r12 == 0) goto L1e4
            java.lang.String r12 = r12.getSource()
            goto L1e5
        L1e4:
            r12 = 0
        L1e5:
            com.apple.android.music.mediaapi.models.internals.Citation[] r13 = r2.getCitations()
            if (r13 == 0) goto L1ed
            int r13 = r13.length
            goto L1ee
        L1ed:
            r13 = r8
        L1ee:
            int r13 = r13 - r4
            android.content.res.Resources r14 = r1.getResources()
            r15 = 2132018866(0x7f1406b2, float:1.967605E38)
            java.lang.String r14 = r14.getString(r15)
            kotlin.jvm.internal.l.f(r14, r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r12, r11}
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r10, r3)
            java.lang.String r3 = java.lang.String.format(r14, r3)
        L20d:
            r5.s0(r3)
        L210:
            if (r2 == 0) goto L217
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r3 = r2.getLinks()
            goto L218
        L217:
            r3 = 0
        L218:
            if (r3 == 0) goto L307
            int r3 = r3.length
            if (r3 != 0) goto L21f
            goto L307
        L21f:
            if (r2 == 0) goto L226
            java.lang.String r3 = r2.getText()
            goto L227
        L226:
            r3 = 0
        L227:
            if (r3 == 0) goto L307
            int r3 = r3.length()
            if (r3 != 0) goto L231
            goto L307
        L231:
            if (r2 == 0) goto L238
            java.lang.String r3 = r2.getText()
            goto L239
        L238:
            r3 = 0
        L239:
            java.lang.String r5 = ""
            if (r3 == 0) goto L26a
            int r3 = r3.length()
            if (r3 != 0) goto L244
            goto L26a
        L244:
            if (r2 == 0) goto L25a
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r3 = r2.getLinks()
            if (r3 == 0) goto L25a
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.internals.QueryContextLink r3 = (com.apple.android.music.mediaapi.models.internals.QueryContextLink) r3
            if (r3 == 0) goto L25a
            java.lang.String r3 = r3.getLabel()
            if (r3 != 0) goto L25b
        L25a:
            r3 = r5
        L25b:
            if (r2 == 0) goto L262
            java.lang.String r10 = r2.getText()
            goto L263
        L262:
            r10 = 0
        L263:
            java.lang.String r11 = " "
            java.lang.String r3 = J3.C1334e.a(r10, r11, r3)
            goto L26b
        L26a:
            r3 = 0
        L26b:
            q8.k5 r10 = r1.f48921f0
            if (r10 == 0) goto L276
            q8.Mb r10 = r10.f72779Z
            if (r10 == 0) goto L276
            com.apple.android.music.common.views.CustomTextView r10 = r10.f70567Z
            goto L277
        L276:
            r10 = 0
        L277:
            android.text.SpannableStringBuilder r11 = new android.text.SpannableStringBuilder
            r11.<init>(r3)
            com.apple.android.music.search.fragments.viewpager.i r3 = new com.apple.android.music.search.fragments.viewpager.i
            r3.<init>(r1)
            if (r2 == 0) goto L289
            java.lang.String r12 = r2.getText()
            if (r12 != 0) goto L28a
        L289:
            r12 = r5
        L28a:
            if (r2 == 0) goto L2a0
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r2 = r2.getLinks()
            if (r2 == 0) goto L2a0
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.internals.QueryContextLink r2 = (com.apple.android.music.mediaapi.models.internals.QueryContextLink) r2
            if (r2 == 0) goto L2a0
            java.lang.String r2 = r2.getLabel()
            if (r2 != 0) goto L2a1
        L2a0:
            r2 = r5
        L2a1:
            int r12 = r12.length()
            int r12 = r12 + r6
            int r2 = r2.length()
            int r2 = r2 + r12
            r13 = 33
            r11.setSpan(r3, r12, r2, r13)
            android.content.Context r2 = r1.requireContext()
            int r3 = com.apple.android.music.utils.f1.f51264a
            r3 = 2131232770(0x7f080802, float:1.8081659E38)
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            if (r3 != 0) goto L2c5
            android.text.SpannableString r2 = new android.text.SpannableString
            r2.<init>(r5)
            goto L2f4
        L2c5:
            android.graphics.drawable.Drawable r3 = r3.mutate()
            int r5 = r3.getIntrinsicWidth()
            int r12 = r3.getIntrinsicHeight()
            r3.setBounds(r8, r8, r5, r12)
            r5 = 2131099777(0x7f060081, float:1.7811917E38)
            int r2 = r2.getColor(r5)
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.setTintMode(r5)
            r3.setTint(r2)
            android.text.SpannableString r2 = new android.text.SpannableString
            java.lang.String r5 = "  "
            r2.<init>(r5)
            android.text.style.ImageSpan r5 = new android.text.style.ImageSpan
            r5.<init>(r3, r4)
            r3 = 18
            r2.setSpan(r5, r6, r4, r3)
        L2f4:
            r11.append(r2)
            q8.k5 r2 = r1.f48921f0
            if (r2 == 0) goto L2fe
            r2.r0(r11)
        L2fe:
            if (r10 == 0) goto L307
            android.text.method.MovementMethod r2 = android.text.method.LinkMovementMethod.getInstance()
            r10.setMovementMethod(r2)
        L307:
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r1.K1()
            if (r2 == 0) goto L324
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r2.getSearchResultsMeta()
            if (r2 == 0) goto L324
            com.apple.android.music.mediaapi.models.internals.Results r2 = r2.getResults()
            if (r2 == 0) goto L324
            java.lang.Boolean r2 = r2.getHideCategories()
            if (r2 == 0) goto L324
            boolean r2 = r2.booleanValue()
            goto L325
        L324:
            r2 = r8
        L325:
            if (r2 == 0) goto L338
            q8.k5 r2 = r1.f48921f0
            if (r2 == 0) goto L338
            q8.C2 r2 = r2.f72780a0
            if (r2 == 0) goto L338
            com.google.android.material.tabs.TabLayout r2 = r2.f69697Z
            if (r2 == 0) goto L338
            r3 = 8
            r2.setVisibility(r3)
        L338:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.apple.android.music.search.Search2PageResultsViewModel r3 = r1.K1()
            if (r3 == 0) goto L354
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getSearchResultsMeta()
            if (r3 == 0) goto L354
            com.apple.android.music.mediaapi.models.internals.Results r3 = r3.getResults()
            if (r3 == 0) goto L354
            java.lang.String[] r3 = r3.getRawOrder()
            goto L355
        L354:
            r3 = 0
        L355:
            if (r3 == 0) goto L373
            int r4 = r3.length
            if (r4 != 0) goto L35b
            goto L373
        L35b:
            boolean r4 = p202ja.T0.a()
            if (r4 == 0) goto L379
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r4 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PROFILES
            java.lang.String r4 = r4.getTag()
            int r5 = r3.length
            int r10 = r5 + 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r10)
            r3[r5] = r4
            java.lang.String[] r3 = (java.lang.String[]) r3
            goto L379
        L373:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails$Companion r3 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.Companion
            java.lang.String[] r3 = r3.getDefaultOrder()
        L379:
            int r4 = r3.length
            if (r4 != 0) goto L37e
            r4 = r6
            goto L37f
        L37e:
            r4 = r8
        L37f:
            java.util.HashMap<java.lang.Integer, java.lang.String> r5 = r1.f48929n0
            if (r4 != 0) goto L440
            int r4 = r3.length
            r11 = r7
            r10 = r8
        L386:
            if (r10 >= r4) goto L440
            r12 = r3[r10]
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails$Companion r13 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.Companion
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r13 = r13.getResultDetailsByName(r12)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r12 = r0.getResponseOfType(r12)
            if (r12 == 0) goto L3a7
            java.util.List r14 = r12.getData()
            java.util.Collection r14 = (java.util.Collection) r14
            if (r14 == 0) goto L3a7
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L3a5
            goto L3a7
        L3a5:
            r14 = r8
            goto L3a8
        L3a7:
            r14 = r6
        L3a8:
            if (r13 == 0) goto L43d
            boolean r15 = r13.getHideInAddMusicMode()
            if (r15 == 0) goto L3b8
            boolean r15 = r1.isAddMusicToPlaylistMode()
            if (r15 == 0) goto L3b8
            goto L43d
        L3b8:
            z9.f r15 = r13.getSearchSectionType()
            z9.f r9 = p515z9.f.MUSIC_VIDEOS
            if (r15 != r9) goto L3d2
            android.content.Context r9 = r1.getContext()
            if (r9 == 0) goto L3d2
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r9 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r9 = r9.areMusicVideosAllowed()
            if (r9 != 0) goto L3d2
            goto L43d
        L3d2:
            z9.f r9 = r13.getSearchSectionType()
            z9.f r15 = p515z9.f.PLAYLISTS
            if (r9 != r15) goto L3f6
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r0.getSharedPlaylist()
            if (r9 == 0) goto L3f6
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r0.getSharedPlaylist()
            if (r9 == 0) goto L3eb
            java.util.List r9 = r9.getData()
            goto L3ec
        L3eb:
            r9 = 0
        L3ec:
            java.util.Collection r9 = (java.util.Collection) r9
            if (r9 == 0) goto L3f6
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L41b
        L3f6:
            z9.f r9 = r13.getSearchSectionType()
            z9.f r15 = p515z9.f.TOP_RESULTS
            if (r9 != r15) goto L41c
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r0.getSharedTop()
            if (r9 == 0) goto L41c
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r0.getSharedTop()
            if (r9 == 0) goto L40f
            java.util.List r9 = r9.getData()
            goto L410
        L40f:
            r9 = 0
        L410:
            java.util.Collection r9 = (java.util.Collection) r9
            if (r9 == 0) goto L41c
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L41b
            goto L41c
        L41b:
            r14 = r8
        L41c:
            if (r14 != 0) goto L43d
            int r11 = r11 + r6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            z9.f r14 = r13.getSearchSectionType()
            r2.put(r9, r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            if (r12 == 0) goto L436
            java.lang.String r12 = r12.getName()
            if (r12 != 0) goto L43a
        L436:
            java.lang.String r12 = r13.getTitle()
        L43a:
            r5.put(r9, r12)
        L43d:
            int r10 = r10 + r6
            goto L386
        L440:
            r2.toString()
            java.util.Objects.toString(r5)
            goto L448
        L447:
            r2 = 0
        L448:
            r1.f48928m0 = r2
        L44a:
            java.util.HashMap<java.lang.Integer, z9.f> r0 = r1.f48928m0
            if (r0 == 0) goto L452
            boolean r0 = r0.isEmpty()
        L452:
            java.util.HashMap<java.lang.Integer, z9.f> r0 = r1.f48928m0
            if (r0 == 0) goto L45f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L45d
            goto L45f
        L45d:
            r0 = r8
            goto L460
        L45f:
            r0 = r6
        L460:
            if (r0 == 0) goto L4be
            Da.a$a r0 = Da.a.EnumC0030a.STORE
            r1.F1(r0)
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r1.K1()
            if (r0 == 0) goto L47e
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.getSearchResultsMeta()
            if (r0 == 0) goto L47e
            com.apple.android.music.mediaapi.models.internals.Results r0 = r0.getResults()
            if (r0 == 0) goto L47e
            java.lang.String[] r0 = r0.getOrder()
            goto L47f
        L47e:
            r0 = 0
        L47f:
            if (r0 == 0) goto L484
            int r0 = r0.length
            if (r0 != 0) goto L557
        L484:
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r1.K1()
            if (r0 == 0) goto L49b
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.getSearchResultsMeta()
            if (r0 == 0) goto L49b
            com.apple.android.music.mediaapi.models.internals.Results r0 = r0.getResults()
            if (r0 == 0) goto L49b
            com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult r0 = r0.getReason()
            goto L49c
        L49b:
            r0 = 0
        L49c:
            if (r0 == 0) goto L4a1
            r0.getText()
        L4a1:
            if (r0 == 0) goto L4a6
            r0.getKind()
        L4a6:
            q8.k5 r1 = r1.f48921f0
            if (r1 == 0) goto L557
            q8.fc r1 = r1.f72782c0
            if (r1 == 0) goto L557
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72348Y
            if (r1 == 0) goto L557
            if (r0 == 0) goto L4b9
            java.lang.String r9 = r0.getText()
            goto L4ba
        L4b9:
            r9 = 0
        L4ba:
            r1.setText(r9)
            return
        L4be:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.f48922g0
            if (r0 == 0) goto L4c5
            r0.setVisibility(r8)
        L4c5:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$a r0 = r1.f48930o0
            if (r0 == 0) goto L4cc
            r0.d()
        L4cc:
            java.util.Objects.toString(r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r1.f48922g0
            if (r0 == 0) goto L4d8
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            goto L4d9
        L4d8:
            r0 = 0
        L4d9:
            if (r0 == 0) goto L4dd
            goto L557
        L4dd:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$a r0 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$a
            java.util.HashMap<java.lang.Integer, z9.f> r3 = r1.f48928m0
            int r2 = r1.f48926k0
            if (r2 != r6) goto L4e7
            r4 = r6
            goto L4e8
        L4e7:
            r4 = r8
        L4e8:
            int r5 = r1.numOfFragmentsToPop
            r2 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r1.f48930o0 = r0
            androidx.viewpager2.widget.ViewPager2 r2 = r1.f48922g0
            if (r2 == 0) goto L4f8
            r2.setAdapter(r0)
        L4f8:
            q8.k5 r0 = r1.f48921f0
            if (r0 == 0) goto L503
            q8.C2 r0 = r0.f72780a0
            if (r0 == 0) goto L503
            com.google.android.material.tabs.TabLayout r9 = r0.f69697Z
            goto L504
        L503:
            r9 = 0
        L504:
            if (r9 == 0) goto L519
            androidx.viewpager2.widget.ViewPager2 r0 = r1.f48922g0
            if (r0 == 0) goto L519
            com.google.android.material.tabs.c r2 = new com.google.android.material.tabs.c
            C2.f r3 = new C2.f
            r3.<init>(r1)
            r2.<init>(r9, r0, r6, r3)
            r1.f48931p0 = r2
            r2.a()
        L519:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.f48922g0
            if (r0 == 0) goto L525
            com.apple.android.music.search.fragments.viewpager.j r2 = new com.apple.android.music.search.fragments.viewpager.j
            r2.<init>(r1)
            r0.b(r2)
        L525:
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r1.K1()
            if (r0 == 0) goto L532
            int r0 = r0.getSelectedFilterIndex()
            if (r0 != r7) goto L532
            goto L557
        L532:
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r1.K1()
            if (r0 == 0) goto L557
            int r0 = r0.getSelectedFilterIndex()
            androidx.viewpager2.widget.ViewPager2 r1 = r1.f48922g0
            if (r1 == 0) goto L557
            r1.d(r0, r8)
            return
        L544:
            java.util.HashMap<java.lang.Integer, z9.f> r0 = r1.f48928m0
            if (r0 == 0) goto L550
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L54f
            goto L550
        L54f:
            r6 = r8
        L550:
            if (r6 == 0) goto L557
            Da.a$a r0 = Da.a.EnumC0030a.STORE
            r1.H1(r0)
        L557:
            return
    }

    @Override // Da.a
    public final void F1(Da.a.EnumC0030a r2) {
            r1 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r2, r0)
            super.F1(r2)
            androidx.viewpager2.widget.ViewPager2 r1 = r1.f48922g0
            if (r1 == 0) goto L11
            r2 = 8
            r1.setVisibility(r2)
        L11:
            return
    }

    @Override // Da.a
    public final void H1(Da.a.EnumC0030a r1) {
            r0 = this;
            super.H1(r1)
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f48922g0
            if (r0 == 0) goto Lc
            r1 = 8
            r0.setVisibility(r1)
        Lc:
            return
    }

    public final com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment J1() {
            r4 = this;
            java.lang.String r0 = "f"
            androidx.viewpager2.widget.ViewPager2 r1 = r4.f48922g0
            r2 = -1
            if (r1 == 0) goto Lc
            int r1 = r1.getCurrentItem()
            goto Ld
        Lc:
            r1 = r2
        Ld:
            r3 = 0
            if (r1 != r2) goto L11
            return r3
        L11:
            androidx.fragment.app.G r4 = r4.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L2c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.IllegalStateException -> L2c
            r2.<init>(r0)     // Catch: java.lang.IllegalStateException -> L2c
            r2.append(r1)     // Catch: java.lang.IllegalStateException -> L2c
            java.lang.String r0 = r2.toString()     // Catch: java.lang.IllegalStateException -> L2c
            androidx.fragment.app.o r4 = r4.E(r0)     // Catch: java.lang.IllegalStateException -> L2c
            boolean r0 = r4 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment
            if (r0 == 0) goto L2c
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r4 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment) r4
            return r4
        L2c:
            return r3
    }

    public final com.apple.android.music.search.Search2PageResultsViewModel K1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48933r0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.search.Search2PageResultsViewModel r0 = (com.apple.android.music.search.Search2PageResultsViewModel) r0
            return r0
    }

    public final void L1() {
            r7 = this;
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r7.f2844c0
            r1 = 0
            if (r0 == 0) goto L8
            com.apple.android.music.mediaapi.models.QueryContext r0 = r0.queryContext
            goto L9
        L8:
            r0 = r1
        L9:
            java.util.Objects.toString(r0)
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r7.f2844c0
            if (r0 == 0) goto L13
            com.apple.android.music.mediaapi.models.QueryContext r0 = r0.queryContext
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 != 0) goto L18
            goto L7c
        L18:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r2 = r7.J1()
            if (r2 == 0) goto L23
            N8.d r2 = r2.getMetricImpressionLogger()
            goto L24
        L23:
            r2 = r1
        L24:
            java.util.Objects.toString(r2)
            java.lang.String r3 = "SearchQueryContext"
            if (r2 == 0) goto L37
            java.lang.String r4 = r0.getAnswer()
            if (r4 != 0) goto L32
            r4 = r3
        L32:
            N8.c r4 = r2.e(r4)
            goto L38
        L37:
            r4 = r1
        L38:
            if (r4 != 0) goto L6f
            N8.c$b r4 = new N8.c$b
            r4.<init>()
            java.lang.String r5 = r0.getText()
            r4.f13243k = r5
            r4.f13234b = r3
            java.lang.String r5 = r0.getAnswer()
            if (r5 != 0) goto L4e
            r5 = r3
        L4e:
            r4.f13233a = r5
            r5 = -1
            r4.f13236d = r5
            long r5 = java.lang.System.currentTimeMillis()
            r4.b(r5)
            N8.c r4 = r4.a()
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r7 = r7.J1()
            if (r7 == 0) goto L68
            N8.d r1 = r7.getMetricImpressionLogger()
        L68:
            if (r1 == 0) goto L6f
            java.lang.String r7 = "0"
            r1.h(r4, r7)
        L6f:
            if (r2 == 0) goto L7c
            java.lang.String r7 = r0.getAnswer()
            if (r7 != 0) goto L78
            goto L79
        L78:
            r3 = r7
        L79:
            r2.b(r3)
        L7c:
            return
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            java.lang.String r1 = r1.getMetricPageId()
            java.lang.String r0 = "Search_"
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r3 = this;
            int r0 = r3.f48924i0
            r1 = -1
            if (r0 == r1) goto L40
            androidx.viewpager2.widget.ViewPager2 r0 = r3.f48922g0
            r1 = 0
            if (r0 == 0) goto Lf
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r0 != 0) goto L13
            goto L40
        L13:
            androidx.viewpager2.widget.ViewPager2 r0 = r3.f48922g0
            if (r0 == 0) goto L1c
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter"
            kotlin.jvm.internal.l.e(r0, r2)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$a r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.a) r0
            int r3 = r3.f48924i0
            java.util.HashMap<java.lang.Integer, z9.f> r0 = r0.f48937n
            if (r0 == 0) goto L35
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            z9.f r3 = (p515z9.f) r3
            goto L36
        L35:
            r3 = r1
        L36:
            if (r3 == 0) goto L3c
            java.lang.String r1 = r3.e()
        L3c:
            if (r1 != 0) goto L3f
            goto L40
        L3f:
            return r1
        L40:
            java.lang.String r3 = ""
            return r3
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r0.f2844c0
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getNewSearchTerm()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r2 = this;
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r2.f2844c0
            if (r0 == 0) goto L9
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setShowSearchKeyboardAutomatically(r1)
        L9:
            O4.w r2 = E1.M.g(r2)
            boolean r2 = r2.f()
            return r2
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.library2.y r2 = new com.apple.android.music.library2.y
            r0 = 2
            r2.<init>(r1, r0)
            r1.f48932q0 = r2
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onCreateView(r4, r5, r6)
            com.apple.android.music.library2.y r6 = r3.f48932q0
            if (r6 == 0) goto L1f
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r3.K1()
            if (r0 == 0) goto L1f
            androidx.lifecycle.MutableLiveData r0 = r0.getSearchResultsPageLiveData()
            if (r0 == 0) goto L1f
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            r0.observe(r1, r6)
        L1f:
            android.os.Bundle r6 = r3.getArguments()
            if (r6 == 0) goto L2d
            java.lang.String r0 = "source_selected_tab_search"
            int r6 = r6.getInt(r0)
            r3.f48926k0 = r6
        L2d:
            com.apple.android.music.search.Search2PageResultsViewModel r6 = r3.K1()
            if (r6 == 0) goto L3a
            boolean r0 = r3.isAddMusicToPlaylistMode()
            r6.setAddMusicMode(r0)
        L3a:
            android.os.Bundle r6 = r3.getArguments()
            r0 = 0
            if (r6 == 0) goto L48
            java.lang.String r1 = "intent_key_fragments_to_pop"
            int r6 = r6.getInt(r1, r0)
            goto L49
        L48:
            r6 = r0
        L49:
            r3.numOfFragmentsToPop = r6
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r6 = r3.f2844c0
            if (r6 == 0) goto L6d
            java.lang.String r6 = r6.getNewSearchTerm()
            if (r6 == 0) goto L6d
            int r1 = r3.f48926k0
            if (r1 != 0) goto L5c
            Da.a$a r1 = Da.a.EnumC0030a.STORE
            goto L5e
        L5c:
            Da.a$a r1 = Da.a.EnumC0030a.LIBRARY
        L5e:
            r3.H1(r1)
            java.util.Objects.toString(r1)
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r3.K1()
            if (r2 == 0) goto L6d
            r2.performSearch(r6, r1)
        L6d:
            q8.W2 r6 = androidx.databinding.g.f30585b
            r1 = 2131559000(0x7f0d0258, float:1.8743332E38)
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r1, r5, r0, r6)
            q8.k5 r4 = (p338q8.AbstractC5973k5) r4
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            r4.g0(r5)
            com.apple.android.music.common.MainActivityViewModel r5 = r3.getMainViewModel()
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveStatusBarHeight()
            r4.v0(r5)
            boolean r5 = r3.isAddMusicToPlaylistMode()
            r4.q0(r5)
            boolean r5 = r3.isTablet()
            if (r5 == 0) goto L9f
            android.content.Context r5 = r3.requireContext()
            int r0 = com.apple.android.music.utils.f1.d(r5)
        L9f:
            r4.o0(r0)
            android.os.Bundle r5 = r3.getArguments()
            if (r5 == 0) goto Lc1
            boolean r5 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r5)
            r6 = 1
            if (r5 != r6) goto Lc1
            android.content.res.Resources r5 = r3.getResources()
            r6 = 2131166503(0x7f070527, float:1.7947253E38)
            float r5 = r5.getDimension(r6)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r4.p0(r5)
        Lc1:
            r3.f48921f0 = r4
            android.view.View r4 = r4.f30564d
            if (r4 == 0) goto Ld1
            J3.F r5 = new J3.F
            r5.<init>(r3)
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            x2.E.d.m(r4, r5)
        Ld1:
            return r4
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r4 = this;
            r0 = 0
            r4.f48927l0 = r0
            com.google.android.material.tabs.c r1 = r4.f48931p0
            if (r1 == 0) goto L11
            boolean r2 = r1.f55180g
            r3 = 1
            if (r2 != r3) goto L11
            r1.b()
            r4.f48931p0 = r0
        L11:
            androidx.viewpager2.widget.ViewPager2 r1 = r4.f48922g0
            if (r1 == 0) goto L18
            r1.setAdapter(r0)
        L18:
            r4.f48922g0 = r0
            r4.f48923h0 = r0
            r4.f48930o0 = r0
            r4.f48928m0 = r0
            java.util.HashMap<java.lang.Integer, java.lang.String> r1 = r4.f48929n0
            r1.clear()
            r4.f48921f0 = r0
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getItemId()
            r1 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r0 != r1) goto L21
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L1f
            boolean r3 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r3)
            r0 = 1
            if (r3 != r0) goto L1f
            r2.popUntilAddMusicFragment()
            return r0
        L1f:
            r2 = 0
            return r2
        L21:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r0 = this;
            super.onResume()
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f48923h0
            if (r0 == 0) goto La
            r0.clearFocus()
        La:
            return
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
            r8 = this;
            r0 = 1
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r9, r1)
            super.onViewCreated(r9, r10)
            Ga.e r10 = new Ga.e
            r1 = 0
            r10.<init>(r8, r1)
            r8.f48927l0 = r10
            q8.k5 r10 = r8.f48921f0
            r2 = 0
            if (r10 == 0) goto L1d
            q8.C2 r3 = r10.f72780a0
            if (r3 == 0) goto L1d
            androidx.viewpager2.widget.ViewPager2 r3 = r3.f69696Y
            goto L1e
        L1d:
            r3 = r2
        L1e:
            r8.f48922g0 = r3
            if (r10 == 0) goto L29
            q8.fc r10 = r10.f72782c0
            if (r10 == 0) goto L29
            android.widget.LinearLayout r10 = r10.f72347X
            goto L2a
        L29:
            r10 = r2
        L2a:
            r8.f2841Z = r10
            r10 = 2
            if (r3 == 0) goto L32
            r3.setOffscreenPageLimit(r10)
        L32:
            androidx.viewpager2.widget.ViewPager2 r3 = r8.f48922g0
            if (r3 == 0) goto L39
            r3.setUserInputEnabled(r1)
        L39:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r0)
            N8.c r5 = new N8.c
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r6 = "filters"
            r5.f13212a = r6
            r5.f13213b = r1
            java.lang.String r6 = "shelf"
            r5.f13214c = r6
            r5.f13215d = r2
            r5.f13216e = r1
            r5.f13217f = r3
            r5.f13218g = r2
            r5.f13220i = r2
            r5.f13221j = r2
            r5.f13224n = r2
            r5.f13225o = r2
            r5.f13222k = r4
            r5.f13226p = r2
            r5.f13227q = r2
            r5.f13228r = r1
            r5.f13229s = r1
            r5.l = r2
            r5.f13223m = r2
            r5.f13219h = r2
            r5.f13230t = r2
            N8.d r3 = r8.f2846e0
            if (r3 == 0) goto L82
            java.lang.String r4 = "-1"
            r3.h(r5, r4)
        L82:
            q8.k5 r3 = r8.f48921f0
            if (r3 == 0) goto L8d
            q8.lc r3 = r3.f72781b0
            if (r3 == 0) goto L8d
            android.widget.ImageButton r3 = r3.f72906X
            goto L8e
        L8d:
            r3 = r2
        L8e:
            if (r3 == 0) goto L93
            r3.setVisibility(r1)
        L93:
            if (r3 == 0) goto L9e
            D9.b r4 = new D9.b
            r5 = 5
            r4.<init>(r8, r5)
            r3.setOnClickListener(r4)
        L9e:
            android.os.Bundle r4 = r8.getArguments()
            if (r4 == 0) goto L105
            boolean r4 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r4)
            if (r4 != r0) goto L105
            q8.k5 r4 = r8.f48921f0
            if (r4 == 0) goto Lc8
            android.widget.LinearLayout r4 = r4.f72777X
            if (r4 == 0) goto Lc8
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            if (r5 == 0) goto Lc0
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            r5.topMargin = r1
            r4.setLayoutParams(r5)
            goto Lc8
        Lc0:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r8.<init>(r9)
            throw r8
        Lc8:
            q8.k5 r4 = r8.f48921f0
            if (r4 == 0) goto Le3
            q8.lc r4 = r4.f72781b0
            if (r4 == 0) goto Le3
            android.widget.RelativeLayout r4 = r4.f72909a0
            if (r4 == 0) goto Le3
            int r5 = r4.getPaddingLeft()
            int r6 = r4.getPaddingRight()
            int r7 = r4.getPaddingBottom()
            r4.setPadding(r5, r1, r6, r7)
        Le3:
            r4 = 8
            if (r3 == 0) goto Lea
            r3.setVisibility(r4)
        Lea:
            q8.k5 r3 = r8.f48921f0
            if (r3 == 0) goto Lf5
            q8.lc r3 = r3.f72781b0
            if (r3 == 0) goto Lf5
            android.widget.ImageButton r3 = r3.f72907Y
            goto Lf6
        Lf5:
            r3 = r2
        Lf6:
            if (r3 == 0) goto Lfb
            r3.setVisibility(r4)
        Lfb:
            if (r3 == 0) goto L105
            com.apple.android.music.listennow.m r4 = new com.apple.android.music.listennow.m
            r4.<init>(r8, r0)
            r3.setOnClickListener(r4)
        L105:
            q8.k5 r3 = r8.f48921f0
            if (r3 == 0) goto L110
            q8.lc r3 = r3.f72781b0
            if (r3 == 0) goto L110
            com.apple.android.music.common.views.CustomSearchView r3 = r3.f72911c0
            goto L111
        L110:
            r3 = r2
        L111:
            r8.f48923h0 = r3
            if (r3 == 0) goto L118
            r3.setIconifiedByDefault(r1)
        L118:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r3 = r8.f2844c0
            if (r3 == 0) goto L15e
            java.lang.String r3 = r3.getNewSearchTerm()
            if (r3 == 0) goto L15e
            int r4 = r8.f48926k0
            if (r4 != 0) goto L142
            android.content.Context r4 = r8.getContext()
            if (r4 == 0) goto L15e
            android.content.res.Resources r4 = r4.getResources()
            if (r4 == 0) goto L15e
            java.lang.String r3 = android.text.TextUtils.htmlEncode(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r5 = 2132019445(0x7f1408f5, float:1.9677225E38)
            java.lang.String r3 = r4.getString(r5, r3)
            goto L15f
        L142:
            android.content.Context r4 = r8.getContext()
            if (r4 == 0) goto L15e
            android.content.res.Resources r4 = r4.getResources()
            if (r4 == 0) goto L15e
            java.lang.String r3 = android.text.TextUtils.htmlEncode(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r5 = 2132019446(0x7f1408f6, float:1.9677227E38)
            java.lang.String r3 = r4.getString(r5, r3)
            goto L15f
        L15e:
            r3 = r2
        L15f:
            if (r3 == 0) goto L16e
            com.apple.android.music.common.views.CustomSearchView r4 = r8.f48923h0
            if (r4 == 0) goto L16e
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            android.text.Spanned r3 = android.text.Html.fromHtml(r3, r1)
            r4.s(r3, r1)
        L16e:
            com.apple.android.music.common.views.CustomSearchView r1 = r8.f48923h0
            if (r1 == 0) goto L175
            r1.clearFocus()
        L175:
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            com.apple.android.music.common.views.CustomSearchView r3 = r8.f48923h0
            if (r3 == 0) goto L193
            if (r1 == 0) goto L189
            boolean r1 = r1.isSearchLyricsEnabled()
            if (r1 == 0) goto L189
            r1 = 2132019424(0x7f1408e0, float:1.9677183E38)
            goto L18c
        L189:
            r1 = 2132019407(0x7f1408cf, float:1.9677148E38)
        L18c:
            java.lang.String r1 = r8.getString(r1)
            r3.setQueryHint(r1)
        L193:
            com.apple.android.music.common.views.CustomSearchView r1 = r8.f48923h0
            if (r1 == 0) goto L19f
            com.apple.android.music.common.views.U r3 = new com.apple.android.music.common.views.U
            r3.<init>(r8, r0)
            r1.setOnQueryTextFocusChangeListener(r3)
        L19f:
            com.apple.android.music.common.views.CustomSearchView r0 = r8.f48923h0
            if (r0 == 0) goto L1ad
            r1 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r0 = r0.findViewById(r1)
            r2 = r0
            android.widget.EditText r2 = (android.widget.EditText) r2
        L1ad:
            if (r2 == 0) goto L1b5
            r2.setTextDirection(r10)
            r2.setTextAlignment(r10)
        L1b5:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.E.c.b(r9)
            q8.k5 r9 = r8.f48921f0
            if (r9 == 0) goto L1ce
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L1ce
            com.apple.android.music.common.views.CustomTextView r9 = r9.f70569b0
            if (r9 == 0) goto L1ce
            int r0 = r9.getLineHeight()
            int r0 = r0 + r10
            r9.setLineHeight(r0)
        L1ce:
            q8.k5 r9 = r8.f48921f0
            if (r9 == 0) goto L1e7
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L1e7
            com.apple.android.music.common.views.ExpandCollapseTextView r9 = r9.f70568a0
            if (r9 == 0) goto L1e7
            int r0 = r9.getLineHeight()
            int r0 = r0 + r10
            r9.setLineHeight(r0)
            java.lang.String r0 = "searchQueryContext"
            r9.setActionContext(r0)
        L1e7:
            q8.k5 r9 = r8.f48921f0
            if (r9 == 0) goto L1fb
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L1fb
            com.apple.android.music.common.views.CustomTextView r9 = r9.f70567Z
            if (r9 == 0) goto L1fb
            int r0 = r9.getLineHeight()
            int r0 = r0 + r10
            r9.setLineHeight(r0)
        L1fb:
            q8.k5 r9 = r8.f48921f0
            if (r9 == 0) goto L210
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L210
            com.apple.android.music.common.views.CustomTextView r9 = r9.f70566Y
            if (r9 == 0) goto L210
            Gf.m r10 = new Gf.m
            r0 = 3
            r10.<init>(r8, r0)
            r9.setOnClickListener(r10)
        L210:
            q8.k5 r9 = r8.f48921f0
            com.apple.android.music.search.fragments.viewpager.h r10 = r8.f48935t0
            if (r9 == 0) goto L221
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L221
            com.google.android.material.card.MaterialCardView r9 = r9.f70565X
            if (r9 == 0) goto L221
            r9.setOnLongClickListener(r10)
        L221:
            q8.k5 r9 = r8.f48921f0
            if (r9 == 0) goto L230
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L230
            com.apple.android.music.common.views.CustomTextView r9 = r9.f70569b0
            if (r9 == 0) goto L230
            r9.setOnLongClickListener(r10)
        L230:
            q8.k5 r9 = r8.f48921f0
            if (r9 == 0) goto L23f
            q8.Mb r9 = r9.f72779Z
            if (r9 == 0) goto L23f
            com.apple.android.music.common.views.CustomTextView r9 = r9.f70566Y
            if (r9 == 0) goto L23f
            r9.setOnLongClickListener(r10)
        L23f:
            q8.k5 r8 = r8.f48921f0
            if (r8 == 0) goto L24e
            q8.Mb r8 = r8.f72779Z
            if (r8 == 0) goto L24e
            com.apple.android.music.common.views.ExpandCollapseTextView r8 = r8.f70568a0
            if (r8 == 0) goto L24e
            r8.setOnLongClickListener(r10)
        L24e:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r1.K1()
            if (r1 == 0) goto Le
            r1.refreshSearchResultsData()
        Le:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showResponseErrorPage(boolean r1) {
            r0 = this;
            super.showResponseErrorPage(r1)
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f48922g0
            if (r0 == 0) goto Lc
            r1 = 8
            r0.setVisibility(r1)
        Lc:
            return
    }
}
