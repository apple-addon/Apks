package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Y extends com.apple.android.music.medialibrary.BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f43965Z = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f43966H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout f43967L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.library.model.LibraryQueryHelper f43968M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f43969Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p120f9.c f43970T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.apple.android.music.library.fragments.b0 f43971U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f43972V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Hh.f f43973W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Ah.a f43974X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.apple.android.music.library.fragments.Z f43975Y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f43976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f43977y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.c<com.apple.android.medialibrary.results.l, com.apple.android.medialibrary.results.l, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.Y f43978a;

        public a(com.apple.android.music.library.fragments.Y r1) {
                r0 = this;
                r0.<init>()
                r0.f43978a = r1
                return
        }

        @Override // Dh.c
        public final java.lang.Boolean apply(com.apple.android.medialibrary.results.l r11, com.apple.android.medialibrary.results.l r12) throws java.lang.Throwable {
                r10 = this;
                com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11
                com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12
                com.apple.android.music.library.fragments.Y r10 = r10.f43978a
                r0 = 0
                r10.f43969Q = r0
                com.apple.android.medialibrary.results.l[] r6 = new com.apple.android.medialibrary.results.l[]{r11, r12}
                boolean r1 = r10.isAdded()
                if (r1 == 0) goto L124
                com.apple.android.music.library.fragments.Z r1 = new com.apple.android.music.library.fragments.Z
                r10.getContext()
                int r2 = r10.w1()
                r1.<init>(r2)
                r10.f43975Y = r1
                i9.a r7 = new i9.a
                r7.<init>()
                r1 = 2131559352(0x7f0d03b8, float:1.8744046E38)
                r7.f59733c = r1
                androidx.recyclerview.widget.RecyclerView r1 = r10.f43966H
                androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
                r8 = r1
                Z6.d r8 = (Z6.d) r8
                r9 = 2132019455(0x7f1408ff, float:1.9677245E38)
                if (r8 != 0) goto Lea
                f9.c r1 = new f9.c
                android.content.Context r2 = r10.getContext()
                r4 = 0
                r5 = 33
                r3 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                r10.f43970T = r1
                androidx.fragment.app.t r1 = r10.getActivity()
                r2 = 0
                if (r1 == 0) goto L7b
                Z6.d r1 = new Z6.d
                android.content.Context r3 = r10.getContext()
                f9.c r4 = r10.f43970T
                r1.<init>(r3, r4, r7, r2)
                r2 = r0
            L5b:
                r3 = 2
                if (r2 >= r3) goto L6b
                r3 = r6[r2]
                com.apple.android.music.medialibrary.a r4 = new com.apple.android.music.medialibrary.a
                r4.<init>()
                r3.addObserver(r4)
                int r2 = r2 + 1
                goto L5b
            L6b:
                androidx.recyclerview.widget.RecyclerView r2 = r10.f43966H
                r2.setAdapter(r1)
                int r2 = r10.f43972V
                if (r2 <= 0) goto L79
                androidx.recyclerview.widget.RecyclerView r3 = r10.f43966H
                r3.q0(r2)
            L79:
                r8 = r1
                goto L7c
            L7b:
                r8 = r2
            L7c:
                com.apple.android.music.library.fragments.Z r1 = r10.f43975Y
                com.apple.android.music.library.fragments.a0 r2 = new com.apple.android.music.library.fragments.a0
                r2.<init>(r10)
                r1.f33063n0 = r2
                androidx.recyclerview.widget.RecyclerView r1 = r10.f43966H
                com.apple.android.music.library.fragments.Z r2 = r10.f43975Y
                r1.setLayoutManager(r2)
            L8c:
                androidx.recyclerview.widget.RecyclerView r1 = r10.f43966H
                int r1 = r1.getItemDecorationCount()
                if (r1 == 0) goto L9a
                androidx.recyclerview.widget.RecyclerView r1 = r10.f43966H
                r1.j0()
                goto L8c
            L9a:
                androidx.recyclerview.widget.RecyclerView r1 = r10.f43966H
                com.apple.android.music.common.F0 r2 = new com.apple.android.music.common.F0
                android.content.Context r3 = r10.getContext()
                android.content.Context r4 = r10.getContext()
                int r4 = com.apple.android.music.utils.f1.e(r4)
                r2.<init>(r3, r4)
                r1.g(r2)
                java.lang.String r1 = r10.getString(r9)
                com.apple.android.music.library.fragments.b0 r2 = new com.apple.android.music.library.fragments.b0
                android.content.Context r3 = r10.getContext()
                f9.c r4 = r10.f43970T
                r2.<init>(r10, r3, r4, r1)
                r10.f43971U = r2
                android.os.Bundle r1 = r10.getArguments()
                java.lang.String r2 = "intent_key_add_item_to_playlist"
                boolean r1 = r1.containsKey(r2)
                if (r1 == 0) goto Ldf
                com.apple.android.music.library.fragments.b0 r1 = r10.f43971U
                androidx.fragment.app.t r3 = r10.getActivity()
                android.content.Intent r3 = r3.getIntent()
                java.io.Serializable r2 = r3.getSerializableExtra(r2)
                com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
                r1.f41697d = r2
            Ldf:
                com.apple.android.music.library.fragments.b0 r1 = r10.f43971U
                r8.z(r1)
                androidx.recyclerview.widget.RecyclerView r1 = r10.f43966H
                r1.setAdapter(r8)
                goto L106
            Lea:
                f9.c r1 = new f9.c
                android.content.Context r2 = r10.getContext()
                r5 = 33
                r3 = 0
                r4 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                r10.f43970T = r1
                com.apple.android.music.library.fragments.b0 r2 = r10.f43971U
                r2.A0(r1)
                f9.c r1 = r10.f43970T
                r8.A(r1)
                r8.g()
            L106:
                N8.d r1 = r10.impressionLogger
                r8.f28211m = r1
                com.apple.android.music.library.fragments.b0 r1 = r10.f43971U
                boolean r2 = r10.isDownloadedMusicMode()
                r1.f59093Z = r2
                java.lang.String r1 = r10.getString(r9)
                com.apple.android.music.library.fragments.b0 r2 = new com.apple.android.music.library.fragments.b0
                android.content.Context r3 = r10.getContext()
                f9.c r4 = r10.f43970T
                r2.<init>(r10, r3, r4, r1)
                r8.z(r2)
            L124:
                int r1 = r11.getItemCount()
                if (r1 != 0) goto L194
                int r1 = r12.getItemCount()
                if (r1 != 0) goto L194
                android.view.View r1 = r10.f45379h
                r1.setVisibility(r0)
                boolean r0 = r10.isDownloadedMusicMode()
                r1 = 2131362673(0x7f0a0371, float:1.8345133E38)
                r2 = 2131362675(0x7f0a0373, float:1.8345137E38)
                if (r0 == 0) goto L166
                android.view.ViewGroup r0 = r10.rootView
                android.view.View r0 = r0.findViewById(r2)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                r2 = 2132018326(0x7f140496, float:1.9674955E38)
                java.lang.String r2 = r10.getString(r2)
                r0.setText(r2)
                android.view.ViewGroup r0 = r10.rootView
                android.view.View r0 = r0.findViewById(r1)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                r1 = 2132018325(0x7f140495, float:1.9674953E38)
                java.lang.String r1 = r10.getString(r1)
                r0.setText(r1)
                goto L18a
            L166:
                android.view.ViewGroup r0 = r10.rootView
                android.view.View r0 = r0.findViewById(r2)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                r2 = 2132018331(0x7f14049b, float:1.9674966E38)
                java.lang.String r2 = r10.getString(r2)
                r0.setText(r2)
                android.view.ViewGroup r0 = r10.rootView
                android.view.View r0 = r0.findViewById(r1)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                r1 = 2132018329(0x7f140499, float:1.9674962E38)
                java.lang.String r1 = r10.getString(r1)
                r0.setText(r1)
            L18a:
                r11.release()
                r12.release()
                r10.v1()
                goto L1b0
            L194:
                android.view.View r11 = r10.f45379h
                int r11 = r11.getVisibility()
                r12 = 8
                if (r11 == r12) goto L1a3
                android.view.View r11 = r10.f45379h
                r11.setVisibility(r12)
            L1a3:
                androidx.recyclerview.widget.RecyclerView r11 = r10.f43966H
                int r11 = r11.getVisibility()
                if (r11 == 0) goto L1b0
                androidx.recyclerview.widget.RecyclerView r10 = r10.f43966H
                r10.setVisibility(r0)
            L1b0:
                java.lang.Boolean r10 = java.lang.Boolean.TRUE
                return r10
        }
    }

    public Y() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f43969Q = r0
            r0 = -1
            r1.f43972V = r0
            Ah.a r0 = new Ah.a
            r0.<init>()
            r1.f43974X = r0
            r0 = 0
            r1.f43975Y = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L55
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.r()
            if (r0 != 0) goto L13
            goto L55
        L13:
            boolean r0 = r3.f43969Q
            if (r0 != 0) goto L54
            r0 = 1
            r3.f43969Q = r0
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r3.f43968M
            zh.m r0 = r0.getLibraryShows()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r3.f43968M
            zh.m r1 = r1.getLibraryMovies()
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.library.fragments.Y$a r2 = new com.apple.android.music.library.fragments.Y$a
            r2.<init>(r3)
            zh.m r0 = p522zh.m.m(r0, r1, r2)
            G4.f r1 = new G4.f
            r2 = 5
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.f r0 = r0.j(r1, r2)
            r3.f43973W = r0
        L54:
            return
        L55:
            r3.showResponseErrorPage()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r3) {
            r2 = this;
            super.onConfigurationChanged(r3)
            android.content.Context r3 = r2.getContext()
            androidx.recyclerview.widget.RecyclerView r0 = r2.f43966H
            int r1 = r2.w1()
            com.apple.android.music.utils.f1.l(r3, r0, r1)
            androidx.recyclerview.widget.RecyclerView r3 = r2.f43966H
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
            boolean r3 = r3 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r3 == 0) goto L29
            androidx.recyclerview.widget.RecyclerView r3 = r2.f43966H
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r3 = (androidx.recyclerview.widget.GridLayoutManager) r3
            com.apple.android.music.library.fragments.a0 r0 = new com.apple.android.music.library.fragments.a0
            r0.<init>(r2)
            r3.f33063n0 = r0
        L29:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L19
            java.lang.String r0 = "intent_key_library_detail_title"
            java.lang.String r0 = r2.getString(r0)
            r1.f43976x = r0
            java.lang.String r0 = "num"
            int r2 = r2.getInt(r0)
            r1.f43977y = r2
        L19:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            super.onCreateView(r2, r3, r4)
            r4 = 2131559413(0x7f0d03f5, float:1.874417E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r1.rootView = r2
            r3 = 2131363530(0x7f0a06ca, float:1.8346871E38)
            android.view.View r2 = r2.findViewById(r3)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r1.f43966H = r2
            android.view.ViewGroup r2 = r1.rootView
            r3 = 2131363546(0x7f0a06da, float:1.8346904E38)
            android.view.View r2 = r2.findViewById(r3)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r2 = (androidx.swiperefreshlayout.widget.SwipeRefreshLayout) r2
            r1.f43967L = r2
            com.apple.android.music.library.fragments.X r3 = new com.apple.android.music.library.fragments.X
            r3.<init>(r1)
            r2.setOnRefreshListener(r3)
            android.view.ViewGroup r2 = r1.rootView
            r3 = 2131362670(0x7f0a036e, float:1.8345127E38)
            android.view.View r2 = r2.findViewById(r3)
            r1.f45379h = r2
            com.apple.android.music.library.model.LibraryQueryHelper r2 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r3 = r1.isDownloadedMusicMode()
            r2.<init>(r3)
            r1.f43968M = r2
            android.content.Context r2 = r1.getContext()
            boolean r2 = com.apple.android.music.utils.f1.j(r2)
            if (r2 == 0) goto L5f
            android.view.ViewGroup r2 = r1.rootView
            r3 = 2131362001(0x7f0a00d1, float:1.834377E38)
            android.view.View r2 = r2.findViewById(r3)
            com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
            r3 = 8
            r2.setVisibility(r3)
        L5f:
            android.os.Bundle r2 = r1.getArguments()
            java.lang.String r3 = "intent_key_library_downloaded_music"
            boolean r4 = r1.isDownloadedMusicMode()
            boolean r2 = r2.getBoolean(r3, r4)
            boolean r3 = r1.isDownloadedMusicMode()
            if (r2 == r3) goto L7e
            com.apple.android.music.library.model.LibraryQueryHelper r2 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r3 = r1.isDownloadedMusicMode()
            r2.<init>(r3)
            r1.f43968M = r2
        L7e:
            r1.loadData()
            android.view.ViewGroup r1 = r1.rootView
            return r1
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r2 = this;
            r0 = 0
            r2.f43968M = r0
            Hh.f r1 = r2.f43973W
            if (r1 == 0) goto La
            Eh.b.a(r1)
        La:
            Ah.a r1 = r2.f43974X
            if (r1 == 0) goto L13
            r1.d()
            r2.f43974X = r0
        L13:
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            f9.c r0 = r2.f43970T
            r1 = 0
            if (r0 == 0) goto La
            r0.release()
            r2.f43970T = r1
        La:
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r2.f43967L
            if (r0 == 0) goto L11
            r0.setOnRefreshListener(r1)
        L11:
            r2.f43966H = r1
            r2.f43967L = r1
            r2.f43971U = r1
            r2.f43975Y = r1
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            int r0 = r3.getItemId()
            r1 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            if (r0 != r1) goto Le
            r3 = 1
            r2.setIsShowLibrarySectionEditMode(r3)
            return r3
        Le:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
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
    public final void onPrepareOptionsMenu(android.view.Menu r4) {
            r3 = this;
            r0 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            android.view.MenuItem r0 = r4.findItem(r0)
            boolean r1 = A.b.g()
            r2 = 0
            if (r1 == 0) goto L25
            boolean r1 = r3.isDownloadedMusicMode()
            if (r1 != 0) goto L25
            androidx.fragment.app.t r3 = r3.getActivity()
            boolean r3 = com.apple.android.music.utils.f1.j(r3)
            if (r3 == 0) goto L25
            if (r0 == 0) goto L2a
            r3 = 1
            r0.setVisible(r3)
            goto L2a
        L25:
            if (r0 == 0) goto L2a
            r0.setVisible(r2)
        L2a:
            r3 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.MenuItem r3 = r4.findItem(r3)
            if (r3 == 0) goto L36
            r3.setVisible(r2)
        L36:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r4 = this;
            super.onResume()
            android.os.Bundle r0 = r4.getArguments()
            r1 = 1
            if (r0 == 0) goto L38
            android.os.Bundle r0 = r4.getArguments()
            java.lang.String r2 = "intent_key_library_downloaded_music"
            boolean r3 = r4.isDownloadedMusicMode()
            boolean r0 = r0.getBoolean(r2, r3)
            boolean r2 = r4.isDownloadedMusicMode()
            if (r0 == r2) goto L38
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r2 = r4.isDownloadedMusicMode()
            r0.<init>(r2)
            r4.f43968M = r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r4.f43967L
            if (r0 == 0) goto L35
            boolean r2 = r4.isDownloadedMusicMode()
            r2 = r2 ^ r1
            r0.setEnabled(r2)
        L35:
            r4.loadData()
        L38:
            boolean r0 = r4.isTablet()
            if (r0 == 0) goto L41
            r4.setHasOptionsMenu(r1)
        L41:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r1 = r1.isDownloadedMusicMode()
            r2.putBoolean(r0, r1)
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r3 = this;
            super.onStart()
            com.apple.android.music.library.fragments.c0 r0 = new com.apple.android.music.library.fragments.c0
            r0.<init>(r3)
            r1 = 0
            Kh.o r0 = F9.o.l(r0, r1)
            G4.f r1 = new G4.f
            r2 = 5
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            Ah.a r3 = r3.f43974X
            r3.c(r0)
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r0 = this;
            super.onStop()
            Ah.a r0 = r0.f43974X
            if (r0 == 0) goto La
            r0.d()
        La:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r0.f43967L
            if (r1 == 0) goto L10
            boolean r0 = r0.isDownloadedMusicMode()
            r0 = r0 ^ 1
            r1.setEnabled(r0)
        L10:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
            r2 = this;
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r1 = r2.isDownloadedMusicMode()
            r0.<init>(r1)
            r2.f43968M = r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r2.f43967L
            if (r0 == 0) goto L18
            boolean r1 = r2.isDownloadedMusicMode()
            r1 = r1 ^ 1
            r0.setEnabled(r1)
        L18:
            r2.loadData()
            return
    }

    public final int w1() {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L20
            android.content.Context r0 = r1.getContext()
            if (r0 == 0) goto L15
            android.content.Context r1 = r1.getContext()
            goto L1b
        L15:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        L1b:
            int r1 = com.apple.android.music.utils.f1.e(r1)
            return r1
        L20:
            r1 = 2
            return r1
    }
}
