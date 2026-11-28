package com.apple.android.music.search2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/search2/RecentlySearchedFragment;", "LDa/a;", "LHa/b;", "LHa/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlySearchedFragment extends Da.a implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f49053m0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p338q8.Ob f49054f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.search2.RecentlySearchedEpoxyController f49055g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Ga.d f49056h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView f49057i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.apple.android.music.search2.RecentlySearchedFragment.a f49058j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final java.util.Set<java.lang.Integer> f49059k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49060l0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.recyclerview.widget.RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedFragment f49061a;

        public a(com.apple.android.music.search2.RecentlySearchedFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49061a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(androidx.recyclerview.widget.RecyclerView r2, android.view.MotionEvent r3) {
                r1 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "e"
                kotlin.jvm.internal.l.g(r3, r2)
                int r2 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
                com.apple.android.music.search2.RecentlySearchedFragment r1 = r1.f49061a
                androidx.fragment.app.o r1 = r1.getParentFragment()
                com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r1 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r1
                if (r1 == 0) goto L19
                r1.dismissKeyboard()
            L19:
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean r1) {
                r0 = this;
                int r0 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedFragment f49062a;

        public b(com.apple.android.music.search2.RecentlySearchedFragment r1) {
                r0 = this;
                r0.f49062a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search2.RecentlySearchedFragment r0 = r0.f49062a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedFragment.b f49063a;

        public c(com.apple.android.music.search2.RecentlySearchedFragment.b r1) {
                r0 = this;
                r0.f49063a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search2.RecentlySearchedFragment$b r0 = r0.f49063a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49064a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f49064a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49064a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49065a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f49065a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49065a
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

    public RecentlySearchedFragment() {
            r8 = this;
            r8.<init>()
            r0 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r0 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r0 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r0 = 36
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r0 = 2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r0 = 5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r1, r2, r3, r4, r5, r6, r7}
            java.util.Set r0 = p042bi.n.q0(r0)
            r8.f49059k0 = r0
            F7.b r0 = new F7.b
            r1 = 3
            r0.<init>(r8, r1)
            com.apple.android.music.search2.RecentlySearchedFragment$b r1 = new com.apple.android.music.search2.RecentlySearchedFragment$b
            r1.<init>(r8)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.search2.RecentlySearchedFragment$c r3 = new com.apple.android.music.search2.RecentlySearchedFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.search2.RecentlySearchedViewModel> r3 = com.apple.android.music.search2.RecentlySearchedViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.search2.RecentlySearchedFragment$d r3 = new com.apple.android.music.search2.RecentlySearchedFragment$d
            r3.<init>(r1)
            com.apple.android.music.search2.RecentlySearchedFragment$e r4 = new com.apple.android.music.search2.RecentlySearchedFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r8, r2, r3, r4, r0)
            r8.f49060l0 = r0
            return
    }

    @Override // Da.a
    public final p398t8.c B1() {
            r0 = this;
            com.apple.android.music.search2.RecentlySearchedEpoxyController r0 = r0.f49055g0
            if (r0 == 0) goto L9
            t8.c r0 = r0.getContainerDownloadProgressListener()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // Ha.c
    public final void C0(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getTitle()
            r3.getId()
            r3.toString()
            com.apple.android.music.search2.RecentlySearchedViewModel r2 = r2.I1()
            if (r2 == 0) goto L20
            J9.a r2 = r2.getPlaylistSession()
            if (r2 == 0) goto L20
            r0 = 8
            r1 = 0
            J9.a.e(r2, r3, r1, r4, r0)
        L20:
            return
    }

    public final com.apple.android.music.search2.RecentlySearchedViewModel I1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49060l0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.search2.RecentlySearchedViewModel r0 = (com.apple.android.music.search2.RecentlySearchedViewModel) r0
            return r0
    }

    @Override // Ha.c
    public final void U0(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            com.apple.android.music.search2.RecentlySearchedViewModel r1 = r1.I1()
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
            com.apple.android.music.search2.RecentlySearchedViewModel r4 = r4.I1()
            if (r4 == 0) goto L19
            r4.getPid(r5)
        L19:
            return
    }

    @Override // Ha.c
    public final boolean Y0(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.search2.RecentlySearchedViewModel r0 = r0.I1()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto Lb
            J9.a r0 = r0.getPlaylistSession()     // Catch: java.lang.Exception -> L42
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L3d
            boolean r0 = r0.C()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L3d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()     // Catch: java.lang.Exception -> L42
            boolean r0 = r0 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L3d
            boolean r0 = r1.isAvailable()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L3b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()     // Catch: java.lang.Exception -> L42
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r0     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L39
            java.lang.Integer r0 = r0.getEndPointType()     // Catch: java.lang.Exception -> L42
            if (r0 != 0) goto L31
            goto L39
        L31:
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L42
            r1 = 2
            if (r0 != r1) goto L39
            goto L3b
        L39:
            r0 = 1
            return r0
        L3b:
            r0 = 0
            return r0
        L3d:
            boolean r0 = r1.isAvailable()
            return r0
        L42:
            boolean r0 = r1.isAvailable()
            return r0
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
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Search_recent"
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
            java.lang.String r0 = "recent"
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
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void initUI() {
            r1 = this;
            com.apple.android.music.search2.RecentlySearchedFragment$a r0 = new com.apple.android.music.search2.RecentlySearchedFragment$a
            r0.<init>(r1)
            r1.f49058j0 = r0
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r1.f49057i0
            if (r1 == 0) goto Le
            r1.i(r0)
        Le:
            return
    }

    @Override // Ha.c
    public final java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r1.getTitle()
            r1.getId()
            com.apple.android.music.search2.RecentlySearchedViewModel r0 = r0.I1()
            if (r0 == 0) goto L1b
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L1b
            boolean r0 = r0.f(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1b:
            r0 = 0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Ha.b
    public final void j0() {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L1d
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto Ld
            goto L1d
        Ld:
            com.apple.android.music.search2.RecentlySearchedViewModel r0 = r1.I1()
            if (r0 == 0) goto L16
            r0.clearAllRecentlySearched()
        L16:
            com.apple.android.music.search2.RecentlySearchedEpoxyController r1 = r1.f49055g0
            if (r1 == 0) goto L1d
            r1.requestModelBuild()
        L1d:
            return
    }

    @Override // Ha.b
    public final void l0(com.apple.android.music.mediaapi.models.Search2Hint r1) {
            r0 = this;
            return
    }

    @Override // Ha.b
    public final void o(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            if (r2 == 0) goto L18
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L18
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto Lf
            goto L18
        Lf:
            com.apple.android.music.search2.RecentlySearchedViewModel r1 = r1.I1()
            if (r1 == 0) goto L18
            r1.addToRecentlySearched(r2)
        L18:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search2.RecentlySearchedEpoxyController r1 = r1.f49055g0
            if (r1 == 0) goto Lc
            r1.onAddToLibrarySuccessMLEvent(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131559723(0x7f0d052b, float:1.8744798E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.Ob r3 = (p338q8.Ob) r3
            r2.f49054f0 = r3
            r4 = 0
            if (r3 == 0) goto L27
            android.view.View r3 = r3.f30564d
            if (r3 == 0) goto L27
            r5 = 2131364248(0x7f0a0998, float:1.8348328E38)
            android.view.View r3 = r3.findViewById(r5)
            androidx.appcompat.widget.SearchView r3 = (androidx.appcompat.widget.SearchView) r3
            goto L28
        L27:
            r3 = r4
        L28:
            q8.Ob r5 = r2.f49054f0
            if (r5 == 0) goto L2f
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r5 = r5.f70756X
            goto L30
        L2f:
            r5 = r4
        L30:
            r2.f49057i0 = r5
            if (r3 == 0) goto L3e
            r5 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r3 = r3.findViewById(r5)
            android.widget.EditText r3 = (android.widget.EditText) r3
            goto L3f
        L3e:
            r3 = r4
        L3f:
            r5 = 2
            if (r3 == 0) goto L45
            r3.setTextDirection(r5)
        L45:
            if (r3 == 0) goto L4a
            r3.setTextAlignment(r5)
        L4a:
            java.lang.String r3 = "search"
            r2.setPlayActivityFeatureName(r3)
            r2.initUI()
            q8.Ob r2 = r2.f49054f0
            if (r2 == 0) goto L59
            android.view.View r2 = r2.f30564d
            return r2
        L59:
            return r4
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            com.apple.android.music.search2.RecentlySearchedFragment$a r0 = r3.f49058j0
            r1 = 0
            if (r0 == 0) goto Le
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r2 = r3.f49057i0
            if (r2 == 0) goto Lc
            r2.k0(r0)
        Lc:
            r3.f49058j0 = r1
        Le:
            r3.f49055g0 = r1
            r3.f49056h0 = r1
            r3.f49057i0 = r1
            r3.f49054f0 = r1
            super.onDestroyView()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search2.RecentlySearchedEpoxyController r1 = r1.f49055g0
            if (r1 == 0) goto Lc
            r1.onRemoveFromLibraryFailedMLEvent(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search2.RecentlySearchedEpoxyController r1 = r1.f49055g0
            if (r1 == 0) goto Lc
            r1.onRemoveFromLibrarySuccessMLEvent(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search2.RecentlySearchedEpoxyController r1 = r1.f49055g0
            if (r1 == 0) goto Lc
            r1.onRemoveOfflineAvailableSuccessMLEvent(r2)
        Lc:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            N8.d r0 = r2.f2846e0
            if (r0 == 0) goto Lc
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r2.f49057i0
            r0.a(r1)
        Lc:
            com.apple.android.music.search2.RecentlySearchedEpoxyController r0 = r2.f49055g0
            if (r0 == 0) goto L15
            N8.d r2 = r2.f2846e0
            r0.setImpressionLogger(r2)
        L15:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            N8.d r0 = r1.f2846e0
            if (r0 == 0) goto Lc
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r1.f49057i0
            r0.m(r1)
        Lc:
            return
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) {
            r10 = this;
            r0 = 3
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r11, r1)
            super.onViewCreated(r11, r12)
            Ga.d r11 = new Ga.d
            r11.<init>(r10)
            r10.f49056h0 = r11
            com.apple.android.music.search2.RecentlySearchedViewModel r12 = r10.I1()
            r1 = 0
            if (r12 == 0) goto L1c
            J9.a r12 = r12.getPlaylistSession()
            goto L1d
        L1c:
            r12 = r1
        L1d:
            if (r12 == 0) goto L21
            r11.f41695b = r12
        L21:
            com.apple.android.music.search2.RecentlySearchedEpoxyController r2 = new com.apple.android.music.search2.RecentlySearchedEpoxyController
            Ga.d r3 = r10.f49056h0
            androidx.lifecycle.C r6 = r10.getViewLifecycleOwner()
            java.lang.String r11 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r6, r11)
            android.os.Bundle r12 = r10.getArguments()
            r8 = 0
            r9 = 1
            if (r12 == 0) goto L3e
            boolean r12 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r12)
            if (r12 != r9) goto L3e
            r7 = r9
            goto L3f
        L3e:
            r7 = r8
        L3f:
            r5 = r10
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r4.f49055g0 = r2
            boolean r10 = r4.isAddMusicToPlaylistMode()
            r2.setAddMusicMode(r10)
            Qj.l0 r10 = com.apple.android.music.player.C3890e.f46365g
            androidx.lifecycle.CoroutineLiveData r10 = androidx.lifecycle.C2916n.b(r10, r1, r0)
            androidx.lifecycle.C r12 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.g r1 = new com.apple.android.music.collection.mediaapi.fragment.g
            r1.<init>(r4, r0)
            com.apple.android.music.search2.RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.search2.RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r1)
            r10.observe(r12, r0)
            com.apple.android.music.search2.RecentlySearchedViewModel r10 = r4.I1()
            if (r10 == 0) goto L82
            androidx.lifecycle.H r10 = r10.getRecentlySearchedPageResponse()
            if (r10 == 0) goto L82
            androidx.lifecycle.C r12 = r4.getViewLifecycleOwner()
            I.t0 r0 = new I.t0
            r1 = 6
            r0.<init>(r4, r1)
            com.apple.android.music.search2.RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.search2.RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r10.observe(r12, r1)
        L82:
            com.apple.android.music.search2.RecentlySearchedViewModel r10 = r4.I1()
            if (r10 == 0) goto La0
            androidx.lifecycle.MutableLiveData r10 = r10.getPidLiveData()
            if (r10 == 0) goto La0
            androidx.lifecycle.C r12 = r4.getViewLifecycleOwner()
            D0.g r0 = new D0.g
            r1 = 5
            r0.<init>(r4, r1)
            com.apple.android.music.search2.RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.search2.RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r10.observe(r12, r1)
        La0:
            com.apple.android.music.search2.RecentlySearchedViewModel r10 = r4.I1()
            if (r10 == 0) goto Lb0
            androidx.lifecycle.C r12 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r12, r11)
            r10.observeWithLifeCycleOwner(r12)
        Lb0:
            androidx.recyclerview.widget.LinearLayoutManager r10 = new androidx.recyclerview.widget.LinearLayoutManager
            r4.getContext()
            r10.<init>(r9)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r12 = r4.f49057i0
            if (r12 == 0) goto Le3
            r12.setLayoutManager(r10)
            r12.setHasFixedSize(r9)
            com.apple.android.music.search2.RecentlySearchedEpoxyController r10 = r4.f49055g0
            if (r10 == 0) goto Lc9
            r12.setController(r10)
        Lc9:
            boolean r10 = r4.isAddMusicToPlaylistMode()
            if (r10 != 0) goto Le3
            androidx.lifecycle.C r10 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r10, r11)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r11 = r4.getFloatingElementsViewModel()
            androidx.lifecycle.H r11 = r11.getContainerBottomGradientOverlayColor()
            r0 = 24
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r12, r10, r11, r8, r0)
        Le3:
            boolean r10 = r4.isAddMusicToPlaylistMode()
            if (r10 != 0) goto Lf2
            android.graphics.drawable.Drawable r10 = Ia.d.f7557a
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r10 = r4.f49057i0
            com.apple.android.music.search2.RecentlySearchedEpoxyController r11 = r4.f49055g0
            Ia.d.a.b(r10, r11)
        Lf2:
            com.apple.android.music.search2.RecentlySearchedViewModel r10 = r4.I1()
            if (r10 == 0) goto Lfb
            r10.getRecentlySearchedItems()
        Lfb:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search2.RecentlySearchedViewModel r1 = r1.I1()
            if (r1 == 0) goto Le
            r1.getRecentlySearchedItems()
        Le:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(java.lang.String r1, int r2) {
            r0 = this;
            com.apple.android.music.search2.RecentlySearchedEpoxyController r0 = r0.f49055g0
            if (r0 == 0) goto L7
            r0.putBackSwipedItem(r2)
        L7:
            return
    }
}
