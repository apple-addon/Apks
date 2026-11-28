package com.apple.android.music.medialibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;", "LYb/f;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseLibraryChildrenFragment extends Yb.f {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.ActivityViewModel f45372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.BaseActivityFragmentViewModel f45373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.ActivityViewModel f45374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.BaseActivityFragmentViewModel f45375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.library.model.LibraryState f45376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.view.View f45379h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.widget.RelativeLayout f45380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.a f45381k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment f45382a;

        public a(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f45382a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r8 = this;
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r0 = r8.f45382a
                android.view.View r1 = r0.f45379h
                if (r1 == 0) goto Lf
                android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
                if (r1 == 0) goto Lf
                r1.removeOnGlobalLayoutListener(r8)
            Lf:
                android.view.View r8 = r0.f45379h
                r1 = 8
                if (r8 == 0) goto L1d
                int r8 = r8.getVisibility()
                if (r8 != r1) goto L1d
                goto Ld2
            L1d:
                boolean r8 = r0.isFragmentFinishing()
                if (r8 == 0) goto L25
                goto Ld2
            L25:
                android.view.View r8 = r0.getView()
                if (r8 != 0) goto L2d
                goto Ld2
            L2d:
                int r2 = r8.getHeight()
                androidx.fragment.app.t r3 = r0.getActivity()
                boolean r3 = r3 instanceof com.apple.android.music.common.MainActivity
                if (r3 != 0) goto L3b
                goto Ld2
            L3b:
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                x2.V r3 = x2.E.e.a(r8)
                r4 = 0
                if (r3 != 0) goto L46
                r1 = r4
                goto L4e
            L46:
                x2.V$k r3 = r3.f82818a
                n2.b r1 = r3.g(r1)
                int r1 = r1.f65673d
            L4e:
                com.apple.android.music.common.MainActivityViewModel r3 = r0.getMainViewModel()
                androidx.lifecycle.MutableLiveData r3 = r3.getLiveNavBarHeight()
                java.lang.Object r3 = r3.getValue()
                java.lang.Integer r3 = (java.lang.Integer) r3
                if (r3 == 0) goto L63
                int r3 = r3.intValue()
                goto L64
            L63:
                r3 = r4
            L64:
                com.apple.android.music.common.MainActivityViewModel r5 = r0.getMainViewModel()
                androidx.lifecycle.MutableLiveData r5 = r5.getLiveNavTabsHeight()
                java.lang.Object r5 = r5.getValue()
                java.lang.Integer r5 = (java.lang.Integer) r5
                if (r5 == 0) goto L79
                int r5 = r5.intValue()
                goto L7a
            L79:
                r5 = r4
            L7a:
                com.apple.android.music.common.MainActivityViewModel r6 = r0.getMainViewModel()
                androidx.lifecycle.MutableLiveData r6 = r6.getLiveMiniPlayerHeight()
                java.lang.Object r6 = r6.getValue()
                java.lang.Integer r6 = (java.lang.Integer) r6
                if (r6 == 0) goto L8f
                int r6 = r6.intValue()
                goto L90
            L8f:
                r6 = r4
            L90:
                int r3 = r3 + r5
                int r3 = r3 + r6
                android.view.View r5 = r0.f45379h
                if (r5 == 0) goto L9b
                int r5 = r5.getHeight()
                goto L9c
            L9b:
                r5 = r4
            L9c:
                android.content.res.Resources r6 = r0.getResources()
                r7 = 2131166474(0x7f07050a, float:1.7947194E38)
                int r6 = r6.getDimensionPixelSize(r7)
                android.widget.RelativeLayout r7 = r0.f45380j
                if (r7 == 0) goto Lbc
                int r7 = r7.getVisibility()
                if (r7 != 0) goto Lbc
                android.widget.RelativeLayout r7 = r0.f45380j
                if (r7 == 0) goto Lb9
                int r4 = r7.getHeight()
            Lb9:
                int r6 = r6 * 2
                goto Lbd
            Lbc:
                r6 = r4
            Lbd:
                int r1 = java.lang.Math.max(r1, r3)
                int r2 = r2 - r1
                int r2 = r2 - r5
                int r2 = r2 - r4
                int r2 = r2 - r6
                int r2 = r2 / 2
                r8.getHeight()
                android.view.View r8 = r0.f45379h
                if (r8 == 0) goto Ld2
                float r0 = (float) r2
                r8.setY(r0)
            Ld2:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment f45383a;

        public b(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1) {
                r0 = this;
                r0.f45383a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r0 = r0.f45383a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment f45384a;

        public c(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1) {
                r0 = this;
                r0.f45384a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r0 = r0.f45384a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment f45385a;

        public d(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1) {
                r0 = this;
                r0.f45385a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1 = r1.f45385a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment f45386a;

        public e(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1) {
                r0 = this;
                r0.f45386a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r0 = r0.f45386a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.e f45387a;

        public f(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.e r1) {
                r0 = this;
                r0.f45387a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$e r0 = r0.f45387a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45388a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f45388a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f45388a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45389a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f45389a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f45389a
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
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.BaseLibraryChildrenFragment f45390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45391b;

        public i(com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f45390a = r1
                r0.f45391b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f45391b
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
                com.apple.android.music.medialibrary.BaseLibraryChildrenFragment r2 = r2.f45390a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }





    public BaseLibraryChildrenFragment() {
            r5 = this;
            r5.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$b r2 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$b
            r2.<init>(r5)
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$c r3 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$c
            r3.<init>(r5)
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$d r4 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$d
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f45377f = r1
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$e r1 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$e
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$f r3 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$f
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r2 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            vi.d r0 = r0.b(r2)
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$g r2 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$g
            r2.<init>(r1)
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$h r3 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$h
            r3.<init>(r1)
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$i r4 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$i
            r4.<init>(r5, r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r2, r3, r4)
            r5.f45378g = r0
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$a r0 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$a
            r0.<init>(r5)
            r5.f45381k = r0
            return
    }

    @Override // Yb.f
    public void PageContent(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r0 = 1030607226(0x3d6dd17a, float:0.0580611)
            r1.P(r0)
            r1.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r0 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r0.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            if (r0 != 0) goto Lc
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
        Lc:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getEditPlaylistSessionTrackCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public N8.d getMetricImpressionLogger() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPage() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageContext() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public java.lang.String getOpenUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.common.ActivityViewModel r2 = r2.f45374c
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getRefUrl() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void initViewModels() {
            r2 = this;
            boolean r0 = r2 instanceof com.apple.android.music.search2.RecentlySearchedFragment
            if (r0 != 0) goto L14
            boolean r0 = r2 instanceof com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment
            if (r0 != 0) goto L14
            boolean r0 = r2 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment
            if (r0 != 0) goto L14
            boolean r0 = r2 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment
            if (r0 != 0) goto L14
            boolean r0 = r2 instanceof com.apple.android.music.search.fragments.viewpager.C4063b
            if (r0 == 0) goto L1a
        L14:
            r0 = r2
            Da.a r0 = (Da.a) r0
            super.initViewModels()
        L1a:
            androidx.lifecycle.d0 r0 = r2.f45377f
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            r2.f45372a = r1
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r2.f45374c = r0
            androidx.lifecycle.d0 r0 = r2.f45378g
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.BaseActivityFragmentViewModel r0 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r0
            r2.f45375d = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicToPlaylistMode() {
            r1 = this;
            com.apple.android.music.common.ActivityViewModel r0 = r1.f45374c
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            boolean r1 = r1.isAddMusicMode()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isDownloadedMusicMode() {
            r1 = this;
            com.apple.android.music.common.ActivityViewModel r0 = r1.f45374c
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            boolean r1 = r1.isDownloadMode()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricImpressionEnabled() {
            r0 = this;
            boolean r0 = r0 instanceof com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isPageReadyForMetric() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 != 0) goto L8
            return
        L8:
            if (r0 == 0) goto L18
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r1 = 45
            r0.observeEvent(r1, r2)
        L18:
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L2a
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$2 r2 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$2
            r2.<init>(r3, r1)
            r1 = 46
            r0.observeEvent(r1, r2)
        L2a:
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L3c
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$3 r2 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$3
            r2.<init>(r3, r1)
            r1 = 63
            r0.observeEvent(r1, r2)
        L3c:
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            androidx.lifecycle.H r0 = r0.getLibraryStateLiveResult()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4 r2 = new com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4
            r2.<init>(r3)
            r0.observe(r1, r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onAttach(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttach(r2)
            com.apple.android.music.viewmodel.d r2 = r1.observeChangesFromActivity
            if (r2 != 0) goto L31
            androidx.fragment.app.o r2 = r1.getParentFragment()
        L10:
            if (r2 == 0) goto L1c
            boolean r0 = r2 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto L17
            goto L1c
        L17:
            androidx.fragment.app.o r2 = r2.getParentFragment()
            goto L10
        L1c:
            if (r2 != 0) goto L1f
            goto L31
        L1f:
            androidx.lifecycle.d0 r2 = r1.f45378g
            java.lang.Object r0 = r2.getValue()
            com.apple.android.music.common.BaseActivityFragmentViewModel r0 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r0
            r1.observeChangesFromActivity = r0
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.BaseActivityFragmentViewModel r2 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r2
            r1.f45373b = r2
        L31:
            return
    }

    @Override // p398t8.c
    public final void onCollectionsDownloadedRefresh() {
            r5 = this;
            com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r0 = new com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent
            r1 = -1
            r3 = 0
            r4 = 0
            r0.<init>(r3, r1, r4)
            r5.onSetOfflineAvailableSuccessMLEvent(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroy() {
            r1 = this;
            super.onDestroy()
            r0 = 0
            r1.f45372a = r0
            r1.f45374c = r0
            r1.f45375d = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            com.apple.android.music.viewmodel.d r0 = r2.observeChangesFromActivity
            if (r0 == 0) goto La
            r0.clearAllObservers(r2)
        La:
            r0 = 0
            r2.f45373b = r0
            android.view.View r0 = r2.f45379h
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$a r1 = r2.f45381k
            if (r0 == 0) goto L1d
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L1d
            r0.removeOnGlobalLayoutListener(r1)
            return
        L1d:
            android.view.View r2 = r2.getView()
            if (r2 == 0) goto L35
            r0 = 2131362670(0x7f0a036e, float:1.8345127E38)
            android.view.View r2 = r2.findViewById(r0)
            if (r2 == 0) goto L35
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            if (r2 == 0) goto L35
            r2.removeOnGlobalLayoutListener(r1)
        L35:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r0 = this;
            super.onStop()
            com.apple.android.music.download.controller.a.u(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void postAndNotifyActivityAttributeChange(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r1.shouldNotify()
            if (r0 != 0) goto Lc
            goto L13
        Lc:
            com.apple.android.music.common.ActivityViewModel r1 = r1.f45372a
            if (r1 == 0) goto L13
            r1.setAndPostAttributeChange(r2, r3)
        L13:
            return
    }

    public void s1() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void setAndNotifyActivityAttributeChange(int r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r1.shouldNotify()
            if (r0 != 0) goto L7
            goto Le
        L7:
            com.apple.android.music.common.ActivityViewModel r1 = r1.f45372a
            if (r1 == 0) goto Le
            r1.setAndNotifyAttributeChange(r2, r3)
        Le:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void setIsShowLibrarySectionEditMode(boolean r2) {
            r1 = this;
            com.apple.android.music.common.ActivityViewModel r1 = r1.f45372a
            if (r1 == 0) goto Ld
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 71
            r1.notifyEvent(r0, r2)
        Ld:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void setPageReadyForMetric(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean shouldNotify() {
            r5 = this;
            androidx.fragment.app.t r0 = r5.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r1 = 0
            if (r0 != 0) goto L11
            return r1
        L11:
            com.apple.android.music.common.BaseActivityFragment r3 = r0.Z0()
            com.apple.android.music.common.BaseActivityFragment r0 = r0.Y0()
            androidx.fragment.app.o r4 = r5.getParentFragment()
            if (r3 == r4) goto L2a
            androidx.fragment.app.o r4 = r5.getParentFragment()
            if (r0 == r4) goto L2a
            if (r3 == r5) goto L2a
            if (r0 == r5) goto L2a
            return r1
        L2a:
            android.os.Bundle r0 = r5.getArguments()
            r3 = 1
            if (r0 == 0) goto L3e
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L3e
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 != r3) goto L3e
            return r1
        L3e:
            androidx.fragment.app.o r0 = r5.getParentFragment()
            if (r0 == 0) goto L63
            androidx.fragment.app.o r0 = r5.getParentFragment()
            if (r0 == 0) goto L4e
            android.os.Bundle r2 = r0.getArguments()
        L4e:
            if (r2 == 0) goto L63
            androidx.fragment.app.o r5 = r5.getParentFragment()
            if (r5 == 0) goto L63
            android.os.Bundle r5 = r5.getArguments()
            if (r5 == 0) goto L63
            boolean r5 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r5)
            if (r5 != r3) goto L63
            return r1
        L63:
            return r3
    }

    public void t1() {
            r0 = this;
            return
    }

    public void u1() {
            r0 = this;
            return
    }

    public final void v1() {
            r1 = this;
            android.view.View r0 = r1.f45379h
            if (r0 != 0) goto L5
            goto L12
        L5:
            if (r0 == 0) goto L12
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L12
            com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$a r1 = r1.f45381k
            r0.addOnGlobalLayoutListener(r1)
        L12:
            return
    }
}
