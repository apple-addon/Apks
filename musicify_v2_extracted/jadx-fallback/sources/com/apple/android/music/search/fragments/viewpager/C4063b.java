package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/b;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToCellularEvent;", "e", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V", "Lcom/apple/android/music/events/ConnectedToWifiEvent;", "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4063b extends com.apple.android.music.search.fragments.viewpager.v implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f48984n0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p338q8.AbstractC6007m5 f48985f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f48986g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController f48987h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48988i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48989j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48990k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.C4063b.C0572b f48991l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.C4063b.a f48992m0;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.recyclerview.widget.RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.C4063b f48993a;

        public a(com.apple.android.music.search.fragments.viewpager.C4063b r1) {
                r0 = this;
                r0.<init>()
                r0.f48993a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(androidx.recyclerview.widget.RecyclerView r2, android.view.MotionEvent r3) {
                r1 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "e"
                kotlin.jvm.internal.l.g(r3, r2)
                int r2 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
                com.apple.android.music.search.fragments.viewpager.b r1 = r1.f48993a
                r1.dismissKeyboard()
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean r1) {
                r0 = this;
                int r0 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0572b extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.C4063b f48994a;

        public C0572b(com.apple.android.music.search.fragments.viewpager.C4063b r1) {
                r0 = this;
                r0.f48994a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
                r0 = this;
                java.lang.String r2 = "recyclerView"
                kotlin.jvm.internal.l.g(r1, r2)
                int r1 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
                if (r3 > 0) goto Ld
                if (r3 >= 0) goto Lc
                goto Ld
            Lc:
                return
            Ld:
                com.apple.android.music.search.fragments.viewpager.b r0 = r0.f48994a
                r0.dismissKeyboard()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.C4063b f48995a;

        public c(com.apple.android.music.search.fragments.viewpager.C4063b r1) {
                r0 = this;
                r0.f48995a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.b r0 = r0.f48995a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.C4063b.c f48996a;

        public d(com.apple.android.music.search.fragments.viewpager.C4063b.c r1) {
                r0 = this;
                r0.f48996a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.b$c r0 = r0.f48996a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48997a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f48997a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48997a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48998a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f48998a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48998a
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

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.C4063b f48999a;

        public g(com.apple.android.music.search.fragments.viewpager.C4063b r1) {
                r0 = this;
                r0.f48999a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.b r0 = r0.f48999a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.C4063b.g f49000a;

        public h(com.apple.android.music.search.fragments.viewpager.C4063b.g r1) {
                r0 = this;
                r0.f49000a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.b$g r0 = r0.f49000a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49001a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f49001a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49001a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49002a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f49002a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49002a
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

    public C4063b() {
            r7 = this;
            r7.<init>()
            F7.b r0 = new F7.b
            r1 = 2
            r0.<init>(r7, r1)
            com.apple.android.music.search.fragments.viewpager.b$c r1 = new com.apple.android.music.search.fragments.viewpager.b$c
            r1.<init>(r7)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.search.fragments.viewpager.b$d r3 = new com.apple.android.music.search.fragments.viewpager.b$d
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.search2.RecentlySearchedViewModel> r4 = com.apple.android.music.search2.RecentlySearchedViewModel.class
            vi.d r4 = r3.b(r4)
            com.apple.android.music.search.fragments.viewpager.b$e r5 = new com.apple.android.music.search.fragments.viewpager.b$e
            r5.<init>(r1)
            com.apple.android.music.search.fragments.viewpager.b$f r6 = new com.apple.android.music.search.fragments.viewpager.b$f
            r6.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r4, r5, r6, r0)
            r7.f48989j0 = r0
            F7.c r0 = new F7.c
            r1 = 6
            r0.<init>(r7, r1)
            com.apple.android.music.search.fragments.viewpager.b$g r1 = new com.apple.android.music.search.fragments.viewpager.b$g
            r1.<init>(r7)
            com.apple.android.music.search.fragments.viewpager.b$h r4 = new com.apple.android.music.search.fragments.viewpager.b$h
            r4.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r4)
            java.lang.Class<com.apple.android.music.search.Search2HintsViewModel> r2 = com.apple.android.music.search.Search2HintsViewModel.class
            vi.d r2 = r3.b(r2)
            com.apple.android.music.search.fragments.viewpager.b$i r3 = new com.apple.android.music.search.fragments.viewpager.b$i
            r3.<init>(r1)
            com.apple.android.music.search.fragments.viewpager.b$j r4 = new com.apple.android.music.search.fragments.viewpager.b$j
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r2, r3, r4, r0)
            r7.f48990k0 = r0
            com.apple.android.music.search.fragments.viewpager.b$b r0 = new com.apple.android.music.search.fragments.viewpager.b$b
            r0.<init>(r7)
            r7.f48991l0 = r0
            com.apple.android.music.search.fragments.viewpager.b$a r0 = new com.apple.android.music.search.fragments.viewpager.b$a
            r0.<init>(r7)
            r7.f48992m0 = r0
            return
    }

    @Override // Ha.c
    public final void C0(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getTitle()
            r3.getId()
            com.apple.android.music.search.Search2HintsViewModel r2 = r2.J1()
            if (r2 == 0) goto L1d
            J9.a r2 = r2.getPlaylistSession()
            if (r2 == 0) goto L1d
            r0 = 8
            r1 = 0
            J9.a.e(r2, r3, r1, r4, r0)
        L1d:
            return
    }

    @Override // Da.a
    public final void H1(Da.a.EnumC0030a r2) {
            r1 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.D1()
            return
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v
    public final void I1(java.lang.String r1, Da.a.EnumC0030a r2) {
            r0 = this;
            r0.reload()
            return
    }

    public final com.apple.android.music.search.Search2HintsViewModel J1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48990k0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.search.Search2HintsViewModel r0 = (com.apple.android.music.search.Search2HintsViewModel) r0
            return r0
    }

    public final void K1(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "searchTerm"
            kotlin.jvm.internal.l.g(r2, r0)
            Da.a$a r0 = Da.a.EnumC0030a.HINTS
            r1.H1(r0)
            com.apple.android.music.search.Search2HintsViewModel r1 = r1.J1()
            if (r1 == 0) goto L13
            r1.performHintSearch(r2)
        L13:
            return
    }

    @Override // Ha.c
    public final void U0(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            com.apple.android.music.search.Search2HintsViewModel r1 = r1.J1()
            if (r1 == 0) goto L18
            J9.a r1 = r1.getPlaylistSession()
            if (r1 == 0) goto L18
            r0 = 0
            r1.n(r2, r0)
        L18:
            return
    }

    @Override // Ha.b
    public final void Y(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.Long r0 = r5.getPersistentId()
            if (r0 == 0) goto L10
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L19
        L10:
            com.apple.android.music.search.Search2HintsViewModel r4 = r4.J1()
            if (r4 == 0) goto L19
            r4.getPid(r5)
        L19:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ha.b
    public final void c0() {
            r3 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L19
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L19
            androidx.fragment.app.t r3 = r3.requireActivity()
            com.apple.android.music.common.r.u0(r3)
            return
        L19:
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r1 = "subscribe"
            r2 = 0
            r0.<init>(r1, r2, r2)
            r1 = 15
            r3.notifyActivityOfEvent(r1, r0)
            return
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            com.apple.android.music.metrics.d r0 = r0.f48988i0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Search_SearchHints"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "SearchHints"
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r2 = this;
            androidx.fragment.app.o r2 = r2.getParentFragment()
            r0 = 0
            if (r2 == 0) goto Lc
            androidx.fragment.app.o r2 = r2.getParentFragment()
            goto Ld
        Lc:
            r2 = r0
        Ld:
            boolean r1 = r2 instanceof com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment
            if (r1 == 0) goto L2e
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r2 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r2
            com.apple.android.music.common.views.CustomSearchView r1 = r2.f48950b
            if (r1 == 0) goto L21
            java.lang.CharSequence r1 = r1.getQuery()
            if (r1 == 0) goto L21
            java.lang.String r0 = r1.toString()
        L21:
            if (r0 == 0) goto L2b
            boolean r1 = Gj.A.Q(r0)
            if (r1 == 0) goto L2a
            goto L2b
        L2a:
            return r0
        L2b:
            java.lang.String r2 = r2.f48958k
            return r2
        L2e:
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r2 = this;
            com.apple.android.music.search.Search2HintsViewModel r0 = r2.J1()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getStoreFrontID()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L21
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L16
            goto L21
        L16:
            com.apple.android.music.search.Search2HintsViewModel r2 = r2.J1()
            if (r2 == 0) goto L21
            java.lang.String r2 = r2.getPageUrl()
            return r2
        L21:
            return r1
    }

    @Override // Ha.c
    public final java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r1.toString()
            com.apple.android.music.search.Search2HintsViewModel r0 = r0.J1()
            if (r0 == 0) goto L12
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L12
            r0.f(r1)
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            boolean r0 = r0.f48986g0
            return r0
    }

    @Override // Ha.b
    public final void j0() {
            r0 = this;
            return
    }

    @Override // Ha.b
    public final void l0(com.apple.android.music.mediaapi.models.Search2Hint r1) {
            r0 = this;
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r0.f2844c0
            if (r1 == 0) goto L9
            java.lang.String r1 = r1.getSearchTerm()
            goto La
        L9:
            r1 = 0
        La:
            r0.setNewSearchTerm(r1)
            return
    }

    @Override // Ha.b
    public final void o(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            if (r2 == 0) goto L1c
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L1c
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto Lf
            goto L1c
        Lf:
            androidx.lifecycle.d0 r1 = r1.f48989j0
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.search2.RecentlySearchedViewModel r1 = (com.apple.android.music.search2.RecentlySearchedViewModel) r1
            if (r1 == 0) goto L1c
            r1.addToRecentlySearched(r2)
        L1c:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.figarometrics.events.PageRenderEvent r3 = r2.f2845d0
            long r0 = java.lang.System.currentTimeMillis()
            r3.setPageRequestTime(r0)
            com.apple.android.music.search.Search2HintsViewModel r3 = r2.J1()
            if (r3 == 0) goto L19
            boolean r2 = r2.isAddMusicToPlaylistMode()
            r3.setAddMusicMode(r2)
        L19:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558999(0x7f0d0257, float:1.874333E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.m5 r3 = (p338q8.AbstractC6007m5) r3
            r2.f48985f0 = r3
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L45
            boolean r3 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r3)
            r4 = 1
            if (r3 != r4) goto L45
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131165588(0x7f070194, float:1.7945397E38)
            float r3 = r3.getDimension(r4)
            android.content.res.Resources r4 = r2.getResources()
            r5 = 2131166503(0x7f070527, float:1.7947253E38)
            float r4 = r4.getDimension(r5)
            q8.m5 r5 = r2.f48985f0
            if (r5 == 0) goto L45
            float r4 = r4 - r3
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            r5.o0(r3)
        L45:
            q8.m5 r2 = r2.f48985f0
            if (r2 == 0) goto L4c
            android.view.View r2 = r2.f30564d
            return r2
        L4c:
            r2 = 0
            return r2
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            com.apple.android.music.search.fragments.viewpager.b$b r0 = r3.f48991l0
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.recyclerview.widget.RecyclerView r2 = r3.f2835T
            r2.l0(r0)
            r3.f48991l0 = r1
        Lc:
            com.apple.android.music.search.fragments.viewpager.b$a r0 = r3.f48992m0
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.RecyclerView r2 = r3.f2835T
            r2.k0(r0)
            r3.f48992m0 = r1
        L17:
            r3.f48987h0 = r1
            r3.f48988i0 = r1
            r3.f48985f0 = r1
            super.onDestroyView()
            return
    }

    public final void onEventMainThread(com.apple.android.music.events.ConnectedToCellularEvent r1) {
            r0 = this;
            return
    }

    public final void onEventMainThread(com.apple.android.music.events.ConnectedToWifiEvent r1) {
            r0 = this;
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            com.apple.android.music.metrics.d r0 = r2.f48988i0
            if (r0 != 0) goto Le
            com.apple.android.music.metrics.d r0 = new com.apple.android.music.metrics.d
            r0.<init>()
            r2.f48988i0 = r0
        Le:
            com.apple.android.music.metrics.d r0 = r2.f48988i0
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.RecyclerView r1 = r2.f2835T
            r0.a(r1)
        L17:
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r0 = r2.f48987h0
            if (r0 == 0) goto L20
            com.apple.android.music.metrics.d r2 = r2.f48988i0
            r0.setImpressionLogger(r2)
        L20:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r2 = this;
            super.onStop()
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r2.f2845d0
            if (r0 == 0) goto L13
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            r0.collectData()
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
        L13:
            com.apple.android.music.metrics.d r0 = r2.f48988i0
            if (r0 == 0) goto L1c
            androidx.recyclerview.widget.RecyclerView r2 = r2.f2835T
            r0.m(r2)
        L1c:
            return
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v, Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r8, android.os.Bundle r9) {
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r8, r0)
            super.onViewCreated(r8, r9)
            r7.D1()
            com.apple.android.music.search.Search2HintsViewModel r8 = r7.J1()
            if (r8 == 0) goto L23
            androidx.lifecycle.MutableLiveData r8 = r8.getPageResponse()
            if (r8 == 0) goto L23
            androidx.lifecycle.C r9 = r7.getViewLifecycleOwner()
            com.apple.android.music.search.fragments.viewpager.a r0 = new com.apple.android.music.search.fragments.viewpager.a
            r0.<init>(r7)
            r8.observe(r9, r0)
        L23:
            androidx.fragment.app.o r8 = r7.getParentFragment()
            if (r8 == 0) goto L44
            androidx.lifecycle.C r8 = r8.getViewLifecycleOwner()
            if (r8 == 0) goto L44
            com.apple.android.music.search.Search2HintsViewModel r9 = r7.J1()
            if (r9 == 0) goto L44
            androidx.lifecycle.MutableLiveData r9 = r9.getPidLiveData()
            if (r9 == 0) goto L44
            androidx.lifecycle.m r0 = new androidx.lifecycle.m
            r1 = 2
            r0.<init>(r7, r1)
            r9.observe(r8, r0)
        L44:
            com.apple.android.music.search.Search2HintsViewModel r8 = r7.J1()
            if (r8 == 0) goto L51
            boolean r9 = r7.isAddMusicToPlaylistMode()
            r8.setAddMusicMode(r9)
        L51:
            com.apple.android.music.search.Search2HintsViewModel r8 = r7.J1()
            java.lang.String r9 = "getViewLifecycleOwner(...)"
            if (r8 == 0) goto L63
            androidx.lifecycle.C r0 = r7.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r9)
            r8.observeWithLifeCycleOwner(r0)
        L63:
            android.content.res.Resources r8 = r7.getResources()
            r0 = 2131166476(0x7f07050c, float:1.7947198E38)
            float r8 = r8.getDimension(r0)
            V7.c r0 = new V7.c
            android.content.Context r1 = r7.getContext()
            r0.<init>(r8, r1)
            android.content.Context r8 = r7.requireContext()
            r1 = 2131100748(0x7f06044c, float:1.7813886E38)
            int r8 = r8.getColor(r1)
            android.graphics.Paint r1 = r0.f23515a
            r1.setColor(r8)
            android.content.res.Resources r8 = r7.getResources()
            android.util.DisplayMetrics r8 = r8.getDisplayMetrics()
            r1 = 1056964608(0x3f000000, float:0.5)
            r2 = 1
            float r8 = android.util.TypedValue.applyDimension(r2, r1, r8)
            int r8 = (int) r8
            float r8 = (float) r8
            r0.f23516b = r8
            androidx.recyclerview.widget.RecyclerView r8 = r7.f2835T
            r8.g(r0)
            androidx.recyclerview.widget.LinearLayoutManager r8 = new androidx.recyclerview.widget.LinearLayoutManager
            r7.getContext()
            r8.<init>(r2)
            Ga.b r0 = new Ga.b
            r1 = 0
            r0.<init>(r1, r7)
            com.apple.android.music.search.Search2HintsViewModel r3 = r7.J1()
            r4 = 0
            if (r3 == 0) goto Lb9
            J9.a r3 = r3.getPlaylistSession()
            goto Lba
        Lb9:
            r3 = r4
        Lba:
            android.os.Bundle r5 = r7.getArguments()
            if (r5 == 0) goto Lc7
            java.lang.String r6 = "intent_key_fragments_to_pop"
            int r5 = r5.getInt(r6, r1)
            goto Lc8
        Lc7:
            r5 = r1
        Lc8:
            if (r3 == 0) goto Lce
            r0.f41695b = r3
            r0.f41705y = r5
        Lce:
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r3 = new com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController
            androidx.lifecycle.C r5 = r7.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r5, r9)
            r3.<init>(r7, r7, r0, r5)
            r7.f48987h0 = r3
            androidx.recyclerview.widget.RecyclerView r0 = r7.f2835T
            r0.setLayoutManager(r8)
            r0.setHasFixedSize(r2)
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r8 = r7.f48987h0
            if (r8 == 0) goto Lec
            com.airbnb.epoxy.s r4 = r8.getAdapter()
        Lec:
            r0.setAdapter(r4)
            boolean r8 = r7.isAddMusicToPlaylistMode()
            if (r8 != 0) goto L109
            androidx.lifecycle.C r8 = r7.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r8, r9)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r9 = r7.getFloatingElementsViewModel()
            androidx.lifecycle.H r9 = r9.getContainerBottomGradientOverlayColor()
            r2 = 24
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r0, r8, r9, r1, r2)
        L109:
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r8 = r7.f48987h0
            if (r8 == 0) goto L114
            boolean r9 = r7.isAddMusicToPlaylistMode()
            r8.setAddMusicMode(r9)
        L114:
            com.apple.android.music.search.fragments.viewpager.b$b r8 = r7.f48991l0
            if (r8 == 0) goto L11d
            androidx.recyclerview.widget.RecyclerView r9 = r7.f2835T
            r9.j(r8)
        L11d:
            com.apple.android.music.search.fragments.viewpager.b$a r8 = r7.f48992m0
            if (r8 == 0) goto L126
            androidx.recyclerview.widget.RecyclerView r9 = r7.f2835T
            r9.i(r8)
        L126:
            boolean r8 = r7.isAddMusicToPlaylistMode()
            if (r8 != 0) goto L135
            android.graphics.drawable.Drawable r8 = Ia.d.f7557a
            androidx.recyclerview.widget.RecyclerView r8 = r7.f2835T
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r7 = r7.f48987h0
            Ia.d.a.b(r8, r7)
        L135:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r3 = this;
            boolean r0 = r3.canLoadContent()
            if (r0 == 0) goto L36
            r3.removeErrorPage()
            androidx.fragment.app.o r0 = r3.getParentFragment()
            r1 = 0
            if (r0 == 0) goto L15
            androidx.fragment.app.o r0 = r0.getParentFragment()
            goto L16
        L15:
            r0 = r1
        L16:
            boolean r2 = r0 instanceof com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment
            if (r2 == 0) goto L2a
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r0 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r0
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f48950b
            if (r0 == 0) goto L2a
            java.lang.CharSequence r0 = r0.getQuery()
            if (r0 == 0) goto L2a
            java.lang.String r1 = r0.toString()
        L2a:
            if (r1 == 0) goto L36
            int r0 = r1.length()
            if (r0 != 0) goto L33
            goto L36
        L33:
            r3.K1(r1)
        L36:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r3) {
            r2 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.search.Search2HintsViewModel r3 = r2.J1()
            if (r3 == 0) goto L24
            java.lang.String r3 = r3.getLastHintSearchTerm()
            if (r3 == 0) goto L24
            com.apple.android.music.search.Search2HintsViewModel r0 = r2.J1()
            if (r0 == 0) goto L1b
            r1 = 1
            r0.setForceRequery(r1)
        L1b:
            com.apple.android.music.search.Search2HintsViewModel r2 = r2.J1()
            if (r2 == 0) goto L24
            r2.performHintSearch(r3)
        L24:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(java.lang.String r1, int r2) {
            r0 = this;
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r0 = r0.f48987h0
            if (r0 == 0) goto L7
            r0.putBackSwipedItem(r2)
        L7:
            return
    }
}
