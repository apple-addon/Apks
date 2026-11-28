package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailFragment extends com.apple.android.music.library.fragments.g0<com.apple.android.music.library.LibraryShowsDetailViewModel> {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f43937Z = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f43938L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f43939M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout f43940Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public android.widget.ProgressBar f43941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.apple.android.music.library.FastScroller f43942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Z6.d f43943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public h9.c f43944W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.apple.android.music.library.fragments.e0 f43945X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.apple.android.music.library.LibraryShowsDetailViewModel f43946Y;







    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryShowsDetailFragment f43947a;

        public a(com.apple.android.music.library.fragments.LibraryShowsDetailFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43947a = r1
                return
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
        public final void a() {
                r5 = this;
                com.apple.android.music.library.fragments.LibraryShowsDetailFragment r0 = r5.f43947a
                boolean r1 = r0.canLoadContent()
                r2 = 0
                if (r1 == 0) goto L26
                com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r0.f43946Y
                r0.updateRefreshLoader(r2)
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
                com.apple.android.medialibrary.library.MediaLibrary$g r1 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
                G4.E r2 = new G4.E
                r3 = 5
                r2.<init>(r5, r3)
                I3.J r3 = new I3.J
                r4 = 3
                r3.<init>(r5, r4)
                r0.l(r1, r2, r3)
                return
            L26:
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r5 = r0.f43940Q
                r5.setRefreshing(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p338q8.W2 {
        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void a(int r2, android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
                r1 = this;
                if (r2 != 0) goto L7
                r0 = 8
                r3.setVisibility(r0)
            L7:
                super.a(r2, r3, r4)
                return
        }
    }

    public LibraryShowsDetailFragment() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f43939M = r0
            return
    }

    public final Z6.d B1(int r4, com.apple.android.music.common.C3568x r5, com.apple.android.music.library.fragments.LibraryShowsDetailFragment.b r6) {
            r3 = this;
            r0 = 0
            r3.f43943V = r0
            androidx.fragment.app.t r1 = r3.getActivity()
            if (r1 == 0) goto L5f
            Z6.d r1 = new Z6.d
            android.content.Context r2 = r3.getContext()
            r1.<init>(r2, r0, r5, r0)
            r3.f43943V = r1
            if (r6 == 0) goto L18
            r1.l = r6
        L18:
            h9.c r5 = new h9.c
            android.content.Context r6 = r3.getContext()
            r5.<init>(r6, r0, r0, r0)
            r3.f43944W = r5
            android.os.Bundle r5 = r3.getArguments()
            if (r5 == 0) goto L3f
            java.lang.String r6 = "intent_key_add_item_to_playlist"
            boolean r5 = r5.containsKey(r6)
            if (r5 == 0) goto L3f
            h9.c r5 = r3.f43944W
            android.os.Bundle r0 = r3.getArguments()
            java.io.Serializable r6 = r0.getSerializable(r6)
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r5.f41697d = r6
        L3f:
            h9.c r5 = r3.f43944W
            r5.f59089V = r4
            boolean r4 = r3.isDownloadedMusicMode()
            r5.f59093Z = r4
            Z6.d r4 = r3.f43943V
            h9.c r5 = r3.f43944W
            r4.z(r5)
            Z6.d r4 = r3.f43943V
            N8.d r5 = r3.impressionLogger
            r4.f28211m = r5
            int r4 = r3.f43939M
            if (r4 <= 0) goto L5f
            androidx.recyclerview.widget.RecyclerView r5 = r3.f43938L
            r5.q0(r4)
        L5f:
            Z6.d r3 = r3.f43943V
            return r3
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
            r0 = this;
            com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r0.f43946Y
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            int r2 = r2.f3289c
            com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r1.f43946Y
            int r0 = r0.getContentType()
            if (r2 != r0) goto Ld
            r1.loadData()
        Ld:
            return
    }

    @Override // com.apple.android.music.library.fragments.g0, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            androidx.lifecycle.f0 r4 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r3.getDefaultViewModelProviderFactory()
            s3.a r1 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "defaultCreationExtras"
            u3.d r4 = B3.b.b(r1, r2, r4, r0, r1)
            java.lang.Class<com.apple.android.music.library.LibraryShowsDetailViewModel> r0 = com.apple.android.music.library.LibraryShowsDetailViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L72
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r4 = r4.a(r1, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r4 = (com.apple.android.music.library.LibraryShowsDetailViewModel) r4
            r3.f43946Y = r4
            android.os.Bundle r4 = r3.getArguments()
            java.lang.String r0 = "content_type"
            r1 = 0
            int r4 = r4.getInt(r0, r1)
            com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r3.f43946Y
            r0.setContentType(r4)
            com.apple.android.music.library.LibraryShowsDetailViewModel r4 = r3.f43946Y
            int r4 = r4.getContentType()
            r0 = 30
            if (r4 == r0) goto L65
            r0 = 33
            if (r4 == r0) goto L58
            return
        L58:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.SHOWS
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r3.f44009y
            r0.setDetailTypeSection(r4)
            com.apple.android.music.library.LibraryShowsDetailViewModel r3 = r3.f43946Y
            r3.setDetailTypeSection(r4)
            return
        L65:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.SHOWS
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r3.f44009y
            r0.setDetailTypeSection(r4)
            com.apple.android.music.library.LibraryShowsDetailViewModel r3 = r3.f43946Y
            r3.setDetailTypeSection(r4)
            return
        L72:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r1, android.view.ViewGroup r2, android.os.Bundle r3) {
            r0 = this;
            super.onCreateView(r1, r2, r3)
            r3 = 1
            r0.setRetainInstance(r3)
            r0 = 2131560232(0x7f0d0728, float:1.874583E38)
            r3 = 0
            android.view.View r0 = r1.inflate(r0, r2, r3)
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            int r2 = r2.f3289c
            com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r1.f43946Y
            int r0 = r0.getContentType()
            if (r2 != r0) goto Ld
            r1.loadData()
        Ld:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            boolean r0 = r1.isDownloadedMusicMode()
            if (r0 == 0) goto L13
            int r2 = r2.f3289c
            com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r1.f43946Y
            int r0 = r0.getContentType()
            if (r2 != r0) goto L13
            r1.loadData()
        L13:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.library.LibraryShowsDetailViewModel r0 = r0.f43946Y
            r0.onStart()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f43938L
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            boolean r1 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r1 == 0) goto L22
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r1 = r0.J()
            r2 = 1
            r3 = 0
            android.view.View r0 = r0.h1(r3, r1, r2, r3)
            if (r0 != 0) goto L1c
            r0 = -1
            goto L20
        L1c:
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r0)
        L20:
            r4.f43939M = r0
        L22:
            super.onStop()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
            r5 = this;
            r7 = 2131363530(0x7f0a06ca, float:1.8346871E38)
            android.view.View r7 = r6.findViewById(r7)
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            r5.f43938L = r7
            r7 = 2131363546(0x7f0a06da, float:1.8346904E38)
            android.view.View r7 = r6.findViewById(r7)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r7 = (androidx.swiperefreshlayout.widget.SwipeRefreshLayout) r7
            r5.f43940Q = r7
            boolean r7 = r5.isDownloadedMusicMode()
            if (r7 == 0) goto L23
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r7 = r5.f43940Q
            r0 = 0
            r7.setEnabled(r0)
            goto L2d
        L23:
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r7 = r5.f43940Q
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$a r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$a
            r0.<init>(r5)
            r7.setOnRefreshListener(r0)
        L2d:
            r7 = 2131363543(0x7f0a06d7, float:1.8346898E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.ProgressBar r7 = (android.widget.ProgressBar) r7
            r5.f43941T = r7
            android.graphics.drawable.Drawable r7 = r7.getProgressDrawable()
            android.content.res.Resources r0 = r5.getResources()
            r1 = 2131099782(0x7f060086, float:1.7811927E38)
            int r0 = r0.getColor(r1)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            r7.setColorFilter(r0, r1)
            r7 = 2131362773(0x7f0a03d5, float:1.8345336E38)
            android.view.View r7 = r6.findViewById(r7)
            com.apple.android.music.library.FastScroller r7 = (com.apple.android.music.library.FastScroller) r7
            r5.f43942U = r7
            r7 = 2131362670(0x7f0a036e, float:1.8345127E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f45379h = r6
            com.apple.android.music.library.FastScroller r6 = r5.f43942U
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            r6.setRecyclerView(r7)
            com.apple.android.music.library.FastScroller r6 = r5.f43942U
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            com.apple.android.music.library.FastScroller$d r0 = new com.apple.android.music.library.FastScroller$d
            r0.<init>(r7, r6)
            int r7 = r6.getHeight()
            if (r7 == 0) goto L7e
            int r7 = r6.getHeight()
            r0.f43658c = r7
        L7e:
            r6.setScrollListener(r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            int r6 = r6.getContentType()
            r7 = 30
            if (r6 == r7) goto L115
            r7 = 33
            if (r6 == r7) goto L91
            goto L173
        L91:
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            int r6 = r6.getContentType()
            androidx.recyclerview.widget.GridLayoutManager r0 = new androidx.recyclerview.widget.GridLayoutManager
            r5.getContext()
            if (r6 != r7) goto Lb1
            android.content.Context r7 = r5.getContext()
            boolean r7 = com.apple.android.music.utils.f1.j(r7)
            if (r7 == 0) goto Lb1
            android.content.Context r7 = r5.getContext()
            int r7 = com.apple.android.music.utils.f1.e(r7)
            goto Lb2
        Lb1:
            r7 = 2
        Lb2:
            r0.<init>(r7)
            i9.a r7 = new i9.a
            r7.<init>()
            r1 = 0
            Z6.d r6 = r5.B1(r6, r7, r1)
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            r7.setLayoutManager(r0)
        Lc4:
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            int r7 = r7.getItemDecorationCount()
            if (r7 == 0) goto Ld2
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            r7.j0()
            goto Lc4
        Ld2:
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto Ldf
            android.content.Context r0 = r5.getContext()
            goto Le5
        Ldf:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        Le5:
            com.apple.android.music.common.F0 r1 = new com.apple.android.music.common.F0
            android.content.Context r2 = r5.getContext()
            int r0 = com.apple.android.music.utils.f1.e(r0)
            r1.<init>(r2, r0)
            r7.g(r1)
            if (r6 == 0) goto L173
            com.apple.android.music.library.LibraryShowsDetailViewModel r7 = r5.f43946Y
            int r7 = r7.getContentType()
            r0 = 2132019455(0x7f1408ff, float:1.9677245E38)
            java.lang.String r0 = r5.getString(r0)
            com.apple.android.music.library.fragments.e0 r1 = new com.apple.android.music.library.fragments.e0
            android.content.Context r2 = r5.getContext()
            r1.<init>(r5, r2, r0, r7)
            r5.f43945X = r1
            r1.f59089V = r7
            r6.z(r1)
            goto L173
        L115:
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            int r6 = r6.getContentType()
            androidx.recyclerview.widget.RecyclerView r0 = r5.f43938L
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 != 0) goto L131
            androidx.recyclerview.widget.RecyclerView r0 = r5.f43938L
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.getContext()
            r2 = 1
            r1.<init>(r2)
            r0.setLayoutManager(r1)
        L131:
            i9.b r0 = new i9.b
            r0.<init>()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$b r1 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$b
            r1.<init>()
        L13b:
            androidx.recyclerview.widget.RecyclerView r2 = r5.f43938L
            int r2 = r2.getItemDecorationCount()
            if (r2 == 0) goto L149
            androidx.recyclerview.widget.RecyclerView r2 = r5.f43938L
            r2.j0()
            goto L13b
        L149:
            if (r6 != r7) goto L170
            androidx.recyclerview.widget.RecyclerView r7 = r5.f43938L
            android.content.res.Resources r2 = r5.getResources()
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r2 = r2.getDimension(r3)
            V7.b r3 = new V7.b
            android.content.Context r4 = r5.getContext()
            r3.<init>(r2, r4)
            r2 = 2131100748(0x7f06044c, float:1.7813886E38)
            int r2 = r4.getColor(r2)
            android.graphics.Paint r4 = r3.f23515a
            r4.setColor(r2)
            r7.g(r3)
        L170:
            r5.B1(r6, r0, r1)
        L173:
            androidx.recyclerview.widget.RecyclerView r6 = r5.f43938L
            Z6.d r7 = r5.f43943V
            r6.setAdapter(r7)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            boolean r7 = r5.isDownloadedMusicMode()
            r6.setDownloadedMusicMode(r7)
            androidx.recyclerview.widget.RecyclerView r6 = r5.f43938L
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r5.getFloatingElementsViewModel()
            androidx.lifecycle.H r0 = r0.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.a(r6, r7, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            androidx.lifecycle.MutableLiveData r6 = r6.getIsErrorLayoutVisibleLiveData()
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$2 r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$2
            r0.<init>(r5)
            r6.observe(r7, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            androidx.lifecycle.MutableLiveData r6 = r6.getIsFastScrollerEnabled()
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$3 r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$3
            r0.<init>(r5)
            r6.observe(r7, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            androidx.lifecycle.MutableLiveData r6 = r6.getIsRefreshLibraryProgressBarVisible()
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$4 r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$4
            r0.<init>(r5)
            r6.observe(r7, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            androidx.lifecycle.MutableLiveData r6 = r6.getRefreshLayoutRefreshing()
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$5 r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$5
            r0.<init>(r5)
            r6.observe(r7, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            androidx.lifecycle.MutableLiveData r6 = r6.getLibraryProgressBarProgress()
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$6 r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$6
            r0.<init>(r5)
            r6.observe(r7, r0)
            com.apple.android.music.library.LibraryShowsDetailViewModel r6 = r5.f43946Y
            androidx.lifecycle.MutableLiveData r6 = r6.getDataSourceMutableLiveData()
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$7 r0 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment$7
            r0.<init>(r5)
            r6.observe(r7, r0)
            return
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final java.lang.Class<com.apple.android.music.library.LibraryShowsDetailViewModel> w1() {
            r0 = this;
            java.lang.Class<com.apple.android.music.library.LibraryShowsDetailViewModel> r0 = com.apple.android.music.library.LibraryShowsDetailViewModel.class
            return r0
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final void x1() {
            r0 = this;
            r0.loadData()
            return
    }
}
