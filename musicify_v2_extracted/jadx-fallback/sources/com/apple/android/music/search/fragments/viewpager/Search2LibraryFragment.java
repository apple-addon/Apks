package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2LibraryFragment extends com.apple.android.music.search.fragments.viewpager.v implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f48885o0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Hh.i f48886f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.C4064c f48887g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f48888h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController f48889i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48890j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48891k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48892l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.b f48893m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.c f48894n0;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48895a = null;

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
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.a.f48895a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.recyclerview.widget.RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment f48896a;

        public b(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48896a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(androidx.recyclerview.widget.RecyclerView r2, android.view.MotionEvent r3) {
                r1 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "e"
                kotlin.jvm.internal.l.g(r3, r2)
                int r2 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r1.f48896a
                r1.dismissKeyboard()
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean r1) {
                r0 = this;
                int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment f48897a;

        public c(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1) {
                r0 = this;
                r0.f48897a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
                r0 = this;
                java.lang.String r2 = "recyclerView"
                kotlin.jvm.internal.l.g(r1, r2)
                int r1 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
                if (r3 > 0) goto Ld
                if (r3 >= 0) goto Lc
                goto Ld
            Lc:
                return
            Ld:
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r0 = r0.f48897a
                r0.dismissKeyboard()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment f48898a;

        public d(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1) {
                r0 = this;
                r0.f48898a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r0 = r0.f48898a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.d f48899a;

        public e(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.d r1) {
                r0 = this;
                r0.f48899a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$d r0 = r0.f48899a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48900a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f48900a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48900a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48901a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f48901a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48901a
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
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment f48902a;

        public h(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1) {
                r0 = this;
                r0.f48902a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r0 = r0.f48902a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.h f48903a;

        public i(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.h r1) {
                r0 = this;
                r0.f48903a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$h r0 = r0.f48903a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48904a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f48904a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48904a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48905a;

        public k(p020ai.k r1) {
                r0 = this;
                r0.f48905a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48905a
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

    public Search2LibraryFragment() {
            r7 = this;
            r7.<init>()
            F7.f r0 = new F7.f
            r1 = 9
            r0.<init>(r7, r1)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$d r1 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$d
            r1.<init>(r7)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$e r3 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$e
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.search2.RecentlySearchedViewModel> r4 = com.apple.android.music.search2.RecentlySearchedViewModel.class
            vi.d r4 = r3.b(r4)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$f r5 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$f
            r5.<init>(r1)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$g r6 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$g
            r6.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r4, r5, r6, r0)
            r7.f48891k0 = r0
            F7.g r0 = new F7.g
            r1 = 5
            r0.<init>(r7, r1)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$h r1 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$h
            r1.<init>(r7)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$i r4 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$i
            r4.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r4)
            java.lang.Class<com.apple.android.music.search.Search2PageResultsViewModel> r2 = com.apple.android.music.search.Search2PageResultsViewModel.class
            vi.d r2 = r3.b(r2)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$j r3 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$j
            r3.<init>(r1)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$k r4 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$k
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r2, r3, r4, r0)
            r7.f48892l0 = r0
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$b r0 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$b
            r0.<init>(r7)
            r7.f48893m0 = r0
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$c r0 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$c
            r0.<init>(r7)
            r7.f48894n0 = r0
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final void A1(boolean r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 == 0) goto Lf
            r2 = r0
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.E()
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r0 == 0) goto L19
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.r()
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r2 != 0) goto L23
            if (r0 == 0) goto L1f
            goto L23
        L1f:
            super.A1(r4)
            return
        L23:
            super.A1(r1)
            return
    }

    @Override // Ha.c
    public final void C0(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getTitle()
            r3.getId()
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r2.J1()
            if (r2 == 0) goto L1d
            J9.a r2 = r2.getPlaylistSession()
            if (r2 == 0) goto L1d
            r0 = 8
            r1 = 0
            J9.a.e(r2, r3, r1, r4, r0)
        L1d:
            return
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v
    public final void I1(java.lang.String r1, Da.a.EnumC0030a r2) {
            r0 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public final com.apple.android.music.search.Search2PageResultsViewModel J1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48892l0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.search.Search2PageResultsViewModel r0 = (com.apple.android.music.search.Search2PageResultsViewModel) r0
            return r0
    }

    public final void K1(java.lang.String r2) {
            r1 = this;
            boolean r0 = F9.o.t()
            if (r0 == 0) goto L12
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r1.J1()
            if (r1 == 0) goto L11
            Da.a$a r0 = Da.a.EnumC0030a.LIBRARY
            r1.performSearch(r2, r0)
        L11:
            return
        L12:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "library_not_initialized"
            r2.<init>(r0)
            Da.a$a r0 = Da.a.EnumC0030a.LIBRARY
            r1.G1(r2, r0)
            return
    }

    public final void L1() {
            r2 = this;
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r2.f2844c0
            if (r0 == 0) goto L18
            androidx.lifecycle.H r0 = r0.getCurrentQueryTerm()
            if (r0 != 0) goto Lb
            goto L18
        Lb:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r2.f2844c0
            androidx.lifecycle.H r0 = r0.getCurrentQueryTerm()
            java.lang.Object r0 = r0.getValue()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            goto L1a
        L18:
            java.lang.String r0 = ""
        L1a:
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L2d
            int r1 = r0.length()
            if (r1 != 0) goto L26
            goto L2d
        L26:
            java.lang.String r0 = r0.toString()
            r2.K1(r0)
        L2d:
            return
    }

    @Override // Ha.c
    public final void U0(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r1.J1()
            if (r1 == 0) goto L18
            J9.a r1 = r1.getPlaylistSession()
            if (r1 == 0) goto L18
            r0 = 0
            r1.n(r2, r0)
        L18:
            return
    }

    @Override // Ha.b
    public final void Y(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.J1()
            if (r0 == 0) goto L9
            r0.getPid(r1)
        L9:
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
            com.apple.android.music.metrics.d r0 = r0.f48890j0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Library_SearchHints"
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
            java.lang.String r0 = "Library"
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void initUI() {
            r6 = this;
            super.initUI()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            F9.o.t()
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            Qb.a.h()
            java.util.Objects.toString(r0)
            boolean r1 = Qb.a.h()
            r2 = 0
            if (r1 == 0) goto Lfa
            if (r0 != 0) goto L25
            com.apple.android.music.library.LibraryBaseViewModel r6 = r6.f43790M
            r0 = 0
            r6.showErrorView(r0)
            return
        L25:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.SVMediaError r1 = r0.f37782k
            r3 = 1
            if (r1 == 0) goto L59
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r1.code()
            r1.name()
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            if (r0 != r1) goto L43
            com.apple.android.music.library.LibraryBaseViewModel r6 = r6.f43790M
            r6.showErrorView(r1)
            return
        L43:
            F9.o.t()
            boolean r0 = F9.o.t()
            if (r0 == 0) goto L53
            r6.z1()
            p202ja.Y.x(r3)
            return
        L53:
            com.apple.android.music.library.LibraryBaseViewModel r6 = r6.f43790M
            r6.showErrorView(r2)
            return
        L59:
            boolean r1 = F9.o.t()
            if (r1 == 0) goto L66
            r6.z1()
            p202ja.Y.x(r3)
            return
        L66:
            com.apple.android.music.common.views.Loader r1 = r6.f43792y
            if (r1 == 0) goto L6d
            r1.e(r3)
        L6d:
            com.apple.android.music.common.views.Loader r1 = r6.f43792y
            if (r1 == 0) goto L74
            r1.setIsIndeterminate(r3)
        L74:
            com.apple.android.music.library.LibraryBaseViewModel r1 = r6.f43790M
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = r1.getLatestUpdateEvent()
            if (r1 != 0) goto Lee
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            int[] r1 = com.apple.android.music.library.fragments.LibraryBaseFragment.a.f43793a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 2132018680(0x7f1405f8, float:1.9675673E38)
            if (r0 == r3) goto Le4
            r4 = 2
            if (r0 == r4) goto Ldc
            r4 = 3
            if (r0 == r4) goto Ldc
            r4 = 4
            if (r0 == r4) goto L95
            goto Ld7
        L95:
            android.view.View r0 = r6.f43789L
            r4 = 2131362675(0x7f0a0373, float:1.8345137E38)
            android.view.View r0 = r0.findViewById(r4)
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            android.view.View r4 = r6.f43789L
            r5 = 2131362673(0x7f0a0371, float:1.8345133E38)
            android.view.View r4 = r4.findViewById(r5)
            r5 = 8
            r4.setVisibility(r5)
            android.view.View r4 = r6.f43789L
            r5 = 2131362672(0x7f0a0370, float:1.8345131E38)
            android.view.View r4 = r4.findViewById(r5)
            com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
            com.apple.android.music.library.LibraryBaseViewModel r5 = r6.f43790M
            java.lang.String r5 = r5.getLoadingErrorTitle()
            r0.setText(r5)
            r0 = 2132018681(0x7f1405f9, float:1.9675676E38)
            java.lang.String r0 = r6.getString(r0)
            r4.setText(r0)
            r4.setVisibility(r2)
            com.apple.android.music.library.fragments.LibraryBaseFragment$b r0 = new com.apple.android.music.library.fragments.LibraryBaseFragment$b
            r0.<init>(r6)
            r4.setOnClickListener(r0)
        Ld7:
            java.lang.String r0 = r6.getString(r1)
            goto Le8
        Ldc:
            r0 = 2132018679(0x7f1405f7, float:1.9675671E38)
            java.lang.String r0 = r6.getString(r0)
            goto Le8
        Le4:
            java.lang.String r0 = r6.getString(r1)
        Le8:
            com.apple.android.music.library.LibraryBaseViewModel r6 = r6.f43790M
            r6.updateMainLoader(r3, r0, r2)
            return
        Lee:
            com.apple.android.music.library.LibraryBaseViewModel r0 = r6.f43790M
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r0.getLatestUpdateEvent()
            com.apple.android.music.library.LibraryBaseViewModel r6 = r6.f43790M
            r6.updateMainLoaderWithEvent(r0)
            return
        Lfa:
            p202ja.Y.x(r2)
            com.apple.android.music.common.views.Loader r0 = r6.f43792y
            if (r0 == 0) goto L104
            r0.b()
        L104:
            r6.z1()
            return
    }

    @Override // Ha.c
    public final java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r1.getTitle()
            r1.getId()
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.J1()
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
    public final boolean isMetricEnabled() {
            r0 = this;
            boolean r0 = r0.f48888h0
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
            androidx.lifecycle.d0 r1 = r1.f48891k0
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.search2.RecentlySearchedViewModel r1 = (com.apple.android.music.search2.RecentlySearchedViewModel) r1
            if (r1 == 0) goto L1c
            r1.addToRecentlySearched(r2)
        L1c:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onAttach(r3)
            Xh.c r3 = com.apple.android.medialibrary.library.a.f37767F
            W6.a r0 = new W6.a
            r0.<init>(r2)
            r3.getClass()
            Kh.o r1 = new Kh.o
            r1.<init>(r3, r0)
            com.apple.android.music.search.fragments.viewpager.d<T> r3 = com.apple.android.music.search.fragments.viewpager.C4065d.f49004a
            com.apple.android.music.search.fragments.viewpager.e<T> r0 = com.apple.android.music.search.fragments.viewpager.C4066e.f49005a
            Hh.i r3 = r1.j(r3, r0)
            r2.f48886f0 = r3
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$c r0 = r3.f48894n0
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.recyclerview.widget.RecyclerView r2 = r3.f2835T
            r2.l0(r0)
            r3.f48894n0 = r1
        Lc:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$b r0 = r3.f48893m0
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.RecyclerView r2 = r3.f2835T
            r2.k0(r0)
            r3.f48893m0 = r1
        L17:
            Hh.i r0 = r3.f48886f0
            if (r0 == 0) goto L28
            boolean r0 = r0.e()
            if (r0 != 0) goto L28
            Hh.i r0 = r3.f48886f0
            if (r0 == 0) goto L28
            Eh.b.a(r0)
        L28:
            r3.f48889i0 = r1
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDetach() {
            r1 = this;
            super.onDetach()
            com.apple.android.music.search.fragments.viewpager.c r0 = r1.f48887g0
            if (r0 == 0) goto L14
            boolean r0 = r0.e()
            if (r0 != 0) goto L14
            com.apple.android.music.search.fragments.viewpager.c r0 = r1.f48887g0
            if (r0 == 0) goto L14
            r0.dispose()
        L14:
            Hh.i r0 = r1.f48886f0
            if (r0 == 0) goto L25
            boolean r0 = r0.e()
            if (r0 != 0) goto L25
            Hh.i r1 = r1.f48886f0
            if (r1 == 0) goto L25
            Eh.b.a(r1)
        L25:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            r2.initUI()
            com.apple.android.music.metrics.d r0 = r2.f48890j0
            if (r0 != 0) goto L11
            com.apple.android.music.metrics.d r0 = new com.apple.android.music.metrics.d
            r0.<init>()
            r2.f48890j0 = r0
        L11:
            com.apple.android.music.metrics.d r0 = r2.f48890j0
            if (r0 == 0) goto L1a
            androidx.recyclerview.widget.RecyclerView r1 = r2.f2835T
            r0.a(r1)
        L1a:
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0 = r2.f48889i0
            if (r0 == 0) goto L23
            com.apple.android.music.metrics.d r2 = r2.f48890j0
            r0.setImpressionLogger(r2)
        L23:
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
            com.apple.android.music.metrics.d r0 = r2.f48890j0
            if (r0 == 0) goto L1c
            androidx.recyclerview.widget.RecyclerView r2 = r2.f2835T
            r0.m(r2)
        L1c:
            return
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v, Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            super.onViewCreated(r7, r8)
            android.os.Bundle r7 = r6.getArguments()
            r8 = 0
            r0 = 1
            if (r7 == 0) goto L40
            boolean r7 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r7)
            if (r7 != r0) goto L40
            androidx.databinding.ViewDataBinding r7 = r6.f43791x
            boolean r1 = r7 instanceof p338q8.AbstractC6058p5
            if (r1 == 0) goto L1f
            q8.p5 r7 = (p338q8.AbstractC6058p5) r7
            goto L20
        L1f:
            r7 = r8
        L20:
            if (r7 == 0) goto L40
            android.content.res.Resources r1 = r6.getResources()
            r2 = 2131165588(0x7f070194, float:1.7945397E38)
            float r1 = r1.getDimension(r2)
            android.content.res.Resources r2 = r6.getResources()
            r3 = 2131166503(0x7f070527, float:1.7947253E38)
            float r2 = r2.getDimension(r3)
            float r2 = r2 - r1
            java.lang.Float r1 = java.lang.Float.valueOf(r2)
            r7.o0(r1)
        L40:
            r6.D1()
            com.apple.android.music.search.Search2PageResultsViewModel r7 = r6.J1()
            if (r7 == 0) goto L62
            androidx.lifecycle.MutableLiveData r7 = r7.getSearchResultsPageLiveData()
            if (r7 == 0) goto L62
            androidx.lifecycle.C r1 = r6.getViewLifecycleOwner()
            C9.k r2 = new C9.k
            r3 = 11
            r2.<init>(r6, r3)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r7.observe(r1, r3)
        L62:
            androidx.fragment.app.o r7 = r6.getParentFragment()
            if (r7 == 0) goto L88
            androidx.lifecycle.C r7 = r7.getViewLifecycleOwner()
            if (r7 == 0) goto L88
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r6.J1()
            if (r1 == 0) goto L88
            androidx.lifecycle.MutableLiveData r1 = r1.getPidLiveData()
            if (r1 == 0) goto L88
            Sb.K1 r2 = new Sb.K1
            r3 = 7
            r2.<init>(r6, r3)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r1.observe(r7, r3)
        L88:
            androidx.recyclerview.widget.LinearLayoutManager r7 = new androidx.recyclerview.widget.LinearLayoutManager
            r6.getContext()
            r7.<init>(r0)
            Ga.b r1 = new Ga.b
            r1.<init>(r0, r6)
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r6.J1()
            if (r2 == 0) goto La0
            J9.a r2 = r2.getPlaylistSession()
            goto La1
        La0:
            r2 = r8
        La1:
            if (r2 == 0) goto La5
            r1.f41695b = r2
        La5:
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r2 = new com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController
            androidx.lifecycle.C r3 = r6.getViewLifecycleOwner()
            java.lang.String r4 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r2.<init>(r6, r6, r1, r3)
            r6.f48889i0 = r2
            boolean r1 = r6.isAddMusicToPlaylistMode()
            r2.setAddMusicMode(r1)
            Qj.l0 r1 = com.apple.android.music.player.C3890e.f46365g
            r2 = 3
            androidx.lifecycle.CoroutineLiveData r1 = androidx.lifecycle.C2916n.b(r1, r8, r2)
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            Sb.F5 r3 = new Sb.F5
            r5 = 9
            r3.<init>(r6, r5)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$sam$androidx_lifecycle_Observer$0
            r5.<init>(r3)
            r1.observe(r2, r5)
            androidx.recyclerview.widget.RecyclerView r1 = r6.f2835T
            r1.setLayoutManager(r7)
            r1.setHasFixedSize(r0)
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r7 = r6.f48889i0
            if (r7 == 0) goto Le6
            com.airbnb.epoxy.s r8 = r7.getAdapter()
        Le6:
            r1.setAdapter(r8)
            boolean r7 = r6.isAddMusicToPlaylistMode()
            if (r7 != 0) goto L104
            androidx.lifecycle.C r7 = r6.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r7, r4)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r8 = r6.getFloatingElementsViewModel()
            androidx.lifecycle.H r8 = r8.getContainerBottomGradientOverlayColor()
            r0 = 24
            r2 = 0
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r1, r7, r8, r2, r0)
        L104:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$c r7 = r6.f48894n0
            if (r7 == 0) goto L10d
            androidx.recyclerview.widget.RecyclerView r8 = r6.f2835T
            r8.j(r7)
        L10d:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$b r7 = r6.f48893m0
            if (r7 == 0) goto L116
            androidx.recyclerview.widget.RecyclerView r8 = r6.f2835T
            r8.i(r7)
        L116:
            boolean r7 = r6.isAddMusicToPlaylistMode()
            if (r7 != 0) goto L125
            android.graphics.drawable.Drawable r7 = Ia.d.f7557a
            androidx.recyclerview.widget.RecyclerView r7 = r6.f2835T
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r6 = r6.f48889i0
            Ia.d.a.b(r7, r6)
        L125:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r1.J1()
            if (r2 == 0) goto Lf
            r0 = 1
            r2.setForceRequery(r0)
        Lf:
            r1.L1()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(java.lang.String r1, int r2) {
            r0 = this;
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0 = r0.f48889i0
            if (r0 == 0) goto L7
            r0.putBackSwipedItem(r2)
        L7:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final java.lang.Class<? extends com.apple.android.music.library.LibraryBaseViewModel> w1() {
            r0 = this;
            java.lang.Class<com.apple.android.music.library.Search2LibraryTabViewModelImp> r0 = com.apple.android.music.library.Search2LibraryTabViewModelImp.class
            return r0
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final int x1() {
            r0 = this;
            r0 = 2131559001(0x7f0d0259, float:1.8743334E38)
            return r0
    }
}
