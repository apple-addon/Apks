package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryRecentlyAddedFragment extends com.apple.android.music.medialibrary.BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f43917b0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p181i9.c f43918H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Z6.d f43919L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.library.LibraryRecentlyAddedViewModel f43920M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout f43921Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f43922T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f43923U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p119f8.a f43924V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public h9.d f43925W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public android.os.Parcelable f43926X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public android.os.Parcelable f43927Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.apple.android.music.library.fragments.W f43928Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.a f43929a0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.SafeRecyclerView f43930x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f43931y;








    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment f43932a;

        public a(com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43932a = r1
                return
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
        public final void a() {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment r0 = r0.f43932a
                com.apple.android.music.library.LibraryRecentlyAddedViewModel r0 = r0.f43920M
                r0.onRefresh()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p338q8.W2 {
        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final int b(com.apple.android.music.model.ContentTypeAware r3) {
                r2 = this;
                boolean r0 = r3 instanceof com.apple.android.music.model.AlbumCollectionItem
                if (r0 == 0) goto L25
                r0 = r3
                com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
                int r0 = r0.getAlbumMediaType()
                r1 = 1
                if (r0 != r1) goto L14
                com.apple.android.music.model.MusicVideo r3 = new com.apple.android.music.model.MusicVideo
                r3.<init>()
                goto L25
            L14:
                r1 = 5
                if (r0 != r1) goto L1d
                com.apple.android.music.model.Show r3 = new com.apple.android.music.model.Show
                r3.<init>()
                goto L25
            L1d:
                r1 = 4
                if (r0 != r1) goto L25
                com.apple.android.music.model.Movie r3 = new com.apple.android.music.model.Movie
                r3.<init>()
            L25:
                int r2 = super.b(r3)
                return r2
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final p199j7.a k(com.apple.android.music.model.CollectionItemView r4) {
                r3 = this;
                boolean r0 = r4 instanceof com.apple.android.music.model.AlbumCollectionItem
                if (r0 == 0) goto L1b
                r0 = r4
                com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
                int r1 = r0.getAlbumMediaType()
                int r0 = r0.getItemCount()
                r2 = 1
                if (r0 != r2) goto L1b
                int r3 = p338q8.W2.A(r1)
                j7.a r3 = com.apple.android.music.common.G.b(r3)
                return r3
            L1b:
                j7.a r3 = super.k(r4)
                return r3
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void v(com.apple.android.music.common.CustomImageView r2, float r3, com.apple.android.music.model.CollectionItemView r4) {
                r1 = this;
                boolean r1 = r4 instanceof com.apple.android.music.model.AlbumCollectionItem
                if (r1 == 0) goto L29
                r1 = r4
                com.apple.android.music.model.AlbumCollectionItem r1 = (com.apple.android.music.model.AlbumCollectionItem) r1
                int r3 = r1.getAlbumMediaType()
                int r1 = r1.getItemCount()
                r0 = 1
                if (r1 != r0) goto L29
                if (r3 == r0) goto L22
                r1 = 5
                if (r3 != r1) goto L18
                goto L22
            L18:
                r1 = 4
                if (r3 != r1) goto L29
                r1 = 1059760811(0x3f2aaaab, float:0.6666667)
                r2.setAspectRatio(r1)
                return
            L22:
                r1 = 1071877689(0x3fe38e39, float:1.7777778)
                r2.setAspectRatio(r1)
                return
            L29:
                float r1 = r4.getImageAspectRatio()
                r2.setAspectRatio(r1)
                return
        }
    }

    public LibraryRecentlyAddedFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f43931y = r0
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$a r0 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$a
            r0.<init>(r1)
            r1.f43929a0 = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r1 = this;
            android.os.Bundle r0 = r1.getArguments()
            if (r0 == 0) goto L12
            android.os.Bundle r1 = r1.getArguments()
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            if (r1 == 0) goto L12
            r1 = 0
            return r1
        L12:
            r1 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L10
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r3 = super.isAddMusicMode()
            if (r3 == 0) goto L1a
            if (r0 == 0) goto L1a
            return r2
        L1a:
            return r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
            r0 = this;
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r0 = r0.f43920M
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 != 0) goto L8
            return
        L8:
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$8 r1 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$8
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.<init>(r3, r2)
            r3 = 60
            r0.observeEvent(r3, r1)
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            super.onConfigurationChanged(r2)
            android.content.Context r2 = r1.getContext()
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r1.f43930x
            int r1 = r1.w1()
            com.apple.android.music.utils.f1.l(r2, r0, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r9) {
            r8 = this;
            super.onCreate(r9)
            androidx.fragment.app.t r9 = r8.getActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r9, r0)
            androidx.lifecycle.f0 r1 = r9.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r9.getDefaultViewModelProviderFactory()
            s3.a r9 = r9.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r9 = C3.C0993k.c(r2, r3, r1, r2, r9)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            if (r2 == 0) goto Lb2
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r5.concat(r2)
            androidx.lifecycle.b0 r9 = r9.a(r2, r1)
            com.apple.android.music.common.ActivityViewModel r9 = (com.apple.android.music.common.ActivityViewModel) r9
            androidx.fragment.app.t r1 = r8.getActivity()
            kotlin.jvm.internal.l.g(r1, r0)
            androidx.lifecycle.f0 r0 = r1.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r1.getDefaultViewModelProviderFactory()
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            u3.d r0 = C3.C0993k.c(r2, r3, r0, r2, r1)
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r1 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto Lac
            java.lang.String r2 = r5.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.library2.LibraryViewModel r0 = (com.apple.android.music.library2.LibraryViewModel) r0
            androidx.lifecycle.f0 r1 = r8.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r8.getDefaultViewModelProviderFactory()
            s3.a r6 = r8.getDefaultViewModelCreationExtras()
            java.lang.String r7 = "store"
            kotlin.jvm.internal.l.g(r1, r7)
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "defaultCreationExtras"
            u3.d r1 = B3.b.b(r6, r3, r1, r2, r6)
            java.lang.Class<com.apple.android.music.library.LibraryRecentlyAddedViewModel> r2 = com.apple.android.music.library.LibraryRecentlyAddedViewModel.class
            vi.d r2 = p287ni.a.k(r2)
            java.lang.String r3 = r2.h()
            if (r3 == 0) goto La6
            java.lang.String r3 = r5.concat(r3)
            androidx.lifecycle.b0 r1 = r1.a(r3, r2)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r1 = (com.apple.android.music.library.LibraryRecentlyAddedViewModel) r1
            r8.f43920M = r1
            r1.init(r9, r0)
            android.os.Bundle r9 = r8.getArguments()
            if (r9 == 0) goto La5
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r8 = r8.f43920M
            r8.parseArguments(r9)
        La5:
            return
        La6:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r4)
            throw r8
        Lac:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r4)
            throw r8
        Lb2:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r4)
            throw r8
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
            r6 = this;
            super.onCreateView(r7, r8, r9)
            if (r9 == 0) goto Ld
            java.lang.String r0 = "recycler_state"
            android.os.Parcelable r9 = r9.getParcelable(r0)
            r6.f43926X = r9
        Ld:
            q8.W2 r9 = androidx.databinding.g.f30585b
            r0 = 2131559413(0x7f0d03f5, float:1.874417E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.g.d(r7, r0, r8, r1, r9)
            q8.s8 r7 = (p338q8.AbstractC6111s8) r7
            android.view.View r8 = r7.f30564d
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            r6.rootView = r8
            q8.A2 r8 = r7.f73443d0
            com.apple.android.music.common.recyclerview.SafeRecyclerView r9 = r8.f69532b0
            r6.f43930x = r9
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r8 = r8.f69533c0
            r6.f43921Q = r8
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$a r9 = r6.f43929a0
            r8.setOnRefreshListener(r9)
            android.view.ViewGroup r8 = r6.rootView
            r9 = 2131362670(0x7f0a036e, float:1.8345127E38)
            android.view.View r8 = r8.findViewById(r9)
            r6.f45379h = r8
            r9 = 2131362675(0x7f0a0373, float:1.8345137E38)
            android.view.View r8 = r8.findViewById(r9)
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r6.f43922T = r8
            android.view.View r8 = r6.f45379h
            r9 = 2131362673(0x7f0a0371, float:1.8345133E38)
            android.view.View r8 = r8.findViewById(r9)
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r6.f43923U = r8
            com.google.android.material.appbar.AppBarLayout r7 = r7.f73437X
            r8 = 8
            r7.setVisibility(r8)
            i9.c r7 = new i9.c
            r7.<init>()
            r6.f43918H = r7
            Z6.d r7 = new Z6.d
            android.content.Context r8 = r6.getContext()
            i9.c r9 = r6.f43918H
            r0 = 0
            r7.<init>(r8, r0, r9, r0)
            r6.f43919L = r7
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$b r7 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$b
            r7.<init>()
            Z6.d r8 = r6.f43919L
            r8.l = r7
            N8.d r7 = r6.impressionLogger
            r8.f28211m = r7
            int r7 = r6.w1()
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r8 = new com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager
            r6.getContext()
            r8.<init>(r7)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r9 = r6.f43930x
            com.apple.android.music.library.fragments.V r2 = new com.apple.android.music.library.fragments.V
            r2.<init>(r6)
            r9.g(r2)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r9 = r6.f43930x
            android.os.Bundle r2 = r6.getArguments()
            if (r2 == 0) goto Lbe
            android.os.Bundle r2 = r6.getArguments()
            boolean r2 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r2)
            if (r2 == 0) goto Lbe
            com.apple.android.music.common.F0 r2 = new com.apple.android.music.common.F0
            android.content.res.Resources r3 = r6.getResources()
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r3 = r3.getDimensionPixelSize(r4)
            android.content.res.Resources r4 = r6.getResources()
            r5 = 2131166503(0x7f070527, float:1.7947253E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r2.<init>(r7, r3, r4)
            goto Lc7
        Lbe:
            com.apple.android.music.common.F0 r2 = new com.apple.android.music.common.F0
            android.content.Context r3 = r6.getContext()
            r2.<init>(r3, r7)
        Lc7:
            r2.f40451j = r1
            r9.g(r2)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r7 = r6.f43930x
            r7.setLayoutManager(r8)
            android.os.Parcelable r7 = r6.f43926X
            if (r7 == 0) goto Le0
            com.apple.android.music.common.recyclerview.SafeRecyclerView r7 = r6.f43930x
            androidx.recyclerview.widget.RecyclerView$n r7 = r7.getLayoutManager()
            android.os.Parcelable r9 = r6.f43926X
            r7.v0(r9)
        Le0:
            h9.d r7 = new h9.d
            android.content.Context r9 = r6.getContext()
            com.apple.android.music.library.model.LibraryState r2 = r6.getCurrentLibraryState()
            r7.<init>(r9, r0, r2, r0)
            r6.f43925W = r7
            boolean r7 = r6.isAddMusicToPlaylistMode()
            if (r7 == 0) goto L10b
            h9.d r7 = r6.f43925W
            J9.a r9 = r6.getPlaylistSession()
            if (r9 == 0) goto L100
            r7.f41695b = r9
            goto L103
        L100:
            r7.getClass()
        L103:
            h9.d r7 = r6.f43925W
            int r9 = r6.getEditPlaylistSessionTrackCount()
            r7.f41696c = r9
        L10b:
            f8.a r7 = new f8.a
            Z6.d r9 = r6.f43919L
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r6.f43930x
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            h9.d r2 = r6.f43925W
            r7.<init>(r9, r0, r2)
            r6.f43924V = r7
            com.apple.android.music.common.recyclerview.SafeRecyclerView r7 = r6.f43930x
            Z6.d r9 = r6.f43919L
            r7.setAdapter(r9)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r7 = r6.f43930x
            r9 = 1
            r7.setPreserveFocusAfterLayout(r9)
            r8.w1(r1)
            com.apple.android.music.library.fragments.W r7 = new com.apple.android.music.library.fragments.W
            r7.<init>(r6, r8)
            r6.f43928Z = r7
            Z6.d r8 = r6.f43919L
            r8.t(r7)
            Z6.d r7 = r6.f43919L
            h9.d r8 = r6.f43925W
            r7.z(r8)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r7 = r6.f43920M
            androidx.lifecycle.MutableLiveData r7 = r7.getErrorLayoutVisibleLiveData()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$2 r9 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$2
            r9.<init>(r6)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r7 = r6.f43920M
            androidx.lifecycle.MutableLiveData r7 = r7.getErrorTitleLiveData()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$3 r9 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$3
            r9.<init>(r6)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r7 = r6.f43920M
            androidx.lifecycle.MutableLiveData r7 = r7.getErrorDescriptionLiveData()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$4 r9 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$4
            r9.<init>(r6)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r7 = r6.f43920M
            androidx.lifecycle.MutableLiveData r7 = r7.getRefreshLayoutRefreshingLiveData()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$5 r9 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$5
            r9.<init>(r6)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r7 = r6.f43920M
            androidx.lifecycle.MutableLiveData r7 = r7.getPayloadLiveData()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$6 r9 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$6
            r9.<init>(r6)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r7 = r6.f43920M
            r7.createView()
            com.apple.android.music.library2.LibraryViewModel r7 = r6.getLibraryViewModel()
            androidx.lifecycle.H r7 = r7.getLibraryStateLiveResult()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$7 r9 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$7
            r9.<init>(r6)
            r7.observe(r8, r9)
            android.view.ViewGroup r6 = r6.rootView
            return r6
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            r0 = 0
            r1.f43920M = r0
            r1.f43929a0 = r0
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43930x
            if (r0 == 0) goto L19
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 == 0) goto L19
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43930x
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            android.os.Parcelable r0 = r0.w0()
            r3.f43927Y = r0
            r0 = 1
            r3.f43931y = r0
        L19:
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r3.f43921Q
            r1 = 0
            if (r0 == 0) goto L21
            r0.setOnRefreshListener(r1)
        L21:
            Z6.d r0 = r3.f43919L
            if (r0 == 0) goto L2c
            com.apple.android.music.library.fragments.W r2 = r3.f43928Z
            if (r2 == 0) goto L2c
            r0.v(r2)
        L2c:
            Z6.d r0 = r3.f43919L
            if (r0 == 0) goto L3a
            r0.f28212n = r1
            r0.f28203d = r1
            r0.f28210k = r1
            r0.f28204e = r1
            r0.f28205f = r1
        L3a:
            f8.a r0 = r3.f43924V
            if (r0 == 0) goto L44
            r0.f57997a = r1
            r0.f57998b = r1
            r0.f57999c = r1
        L44:
            r3.f43930x = r1
            r3.f43918H = r1
            r3.f43919L = r1
            r3.f43921Q = r1
            r3.f43922T = r1
            r3.f43923U = r1
            r3.f43924V = r1
            r3.f45379h = r1
            r3.f43925W = r1
            r3.rootView = r1
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r6) {
            r5 = this;
            int r0 = r6.getItemId()
            r1 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            r2 = 1
            if (r0 != r1) goto Le
            r5.setIsShowLibrarySectionEditMode(r2)
            return r2
        Le:
            int r0 = r6.getItemId()
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            if (r0 != r1) goto L52
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L51
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L2a
            goto L51
        L2a:
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L4c
            com.apple.android.music.library2.LibraryViewModel r6 = r5.getLibraryViewModel()
            android.content.Context r0 = r5.getContext()
            r3 = -1
            r6.createNewPlaylist(r0, r3)
            android.content.Context r5 = r5.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r1 = "NewPlaylist"
            r3 = 0
            com.apple.android.music.metrics.b.v(r5, r6, r0, r1, r3)
            return r2
        L4c:
            boolean r5 = super.onOptionsItemSelected(r6)
            return r5
        L51:
            return r2
        L52:
            boolean r5 = super.onOptionsItemSelected(r6)
            return r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            boolean r0 = r1.isTablet()
            if (r0 == 0) goto Ld
            r0 = 0
            r1.setHasOptionsMenu(r0)
        Ld:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r6) {
            r5 = this;
            r0 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            android.view.MenuItem r0 = r6.findItem(r0)
            boolean r1 = A.b.g()
            r2 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.MenuItem r6 = r6.findItem(r2)
            r2 = 0
            r3 = 1
            if (r6 == 0) goto L39
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.h()
            if (r4 == 0) goto L35
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L35
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.isReady()
            if (r4 == 0) goto L35
            r4 = r3
            goto L36
        L35:
            r4 = r2
        L36:
            r6.setVisible(r4)
        L39:
            if (r1 == 0) goto L51
            boolean r6 = r5.isDownloadedMusicMode()
            if (r6 != 0) goto L51
            androidx.fragment.app.t r5 = r5.getActivity()
            boolean r5 = com.apple.android.music.utils.f1.j(r5)
            if (r5 == 0) goto L51
            if (r0 == 0) goto L56
            r0.setVisible(r3)
            return
        L51:
            if (r0 == 0) goto L56
            r0.setVisible(r2)
        L56:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            super.onRemoveFromLibrarySuccessMLEvent(r1)
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            boolean r1 = r0.isDownloadedMusicMode()
            if (r1 == 0) goto L9
            r0.loadData()
        L9:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.isTablet()
            if (r0 == 0) goto L13
            int r0 = r1.getOptionsMenuLayout()
            if (r0 == 0) goto L13
            r0 = 1
            r1.setHasOptionsMenu(r0)
        L13:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r1 = r2.isDownloadedMusicMode()
            r3.putBoolean(r0, r1)
            boolean r0 = r2.f43931y
            java.lang.String r1 = "recycler_state"
            if (r0 == 0) goto L18
            android.os.Parcelable r2 = r2.f43927Y
            r3.putParcelable(r1, r2)
            return
        L18:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r2.f43930x
            if (r0 == 0) goto L2f
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 == 0) goto L2f
            com.apple.android.music.common.recyclerview.SafeRecyclerView r2 = r2.f43930x
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.getLayoutManager()
            android.os.Parcelable r2 = r2.w0()
            r3.putParcelable(r1, r2)
        L2f:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            boolean r1 = r0.isDownloadedMusicMode()
            if (r1 == 0) goto L9
            r0.loadData()
        L9:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r0 = r0.f43920M
            r0.onStart()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            boolean r1 = r0.isAddMusicMode()
            if (r1 != 0) goto L1a
            com.apple.android.music.common.recyclerview.SafeRecyclerView r1 = r0.f43930x
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.getFloatingElementsViewModel()
            androidx.lifecycle.H r0 = r0.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.a(r1, r2, r0)
        L1a:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r1 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r1 = r1.f43930x
            if (r1 == 0) goto L8
            r0 = 0
            r1.u0(r0)
        L8:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
            r2 = this;
            h9.d r0 = r2.f43925W
            if (r0 == 0) goto La
            com.apple.android.music.library.model.LibraryState r1 = r2.getCurrentLibraryState()
            r0.f59098U = r1
        La:
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r0 = r2.f43920M
            r0.onDownloadedLibraryStateChanged()
            r2.loadData()
            return
    }

    public final int w1() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto Lb
            android.content.Context r0 = r2.getContext()
            goto L11
        Lb:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L11:
            android.os.Bundle r1 = r2.getArguments()
            if (r1 == 0) goto L2d
            android.os.Bundle r1 = r2.getArguments()
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            if (r1 == 0) goto L2d
            android.content.res.Resources r2 = r0.getResources()
            r0 = 2131427448(0x7f0b0078, float:1.8476513E38)
            int r2 = r2.getInteger(r0)
            return r2
        L2d:
            androidx.fragment.app.t r2 = r2.getActivity()
            boolean r2 = com.apple.android.music.utils.f1.j(r2)
            r1 = 3
            int r2 = W.K.e(r1, r0, r2)
            return r2
    }
}
