package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class LibraryFragment extends com.apple.android.music.library.fragments.LibraryBaseFragment implements p077d9.h {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static java.util.ArrayList f43846m0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p077d9.d f43847T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f43848U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.common.C3568x f43849V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager f43850W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout f43851X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public androidx.viewpager.widget.ViewPager f43852Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout f43853Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p077d9.f f43854a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public androidx.recyclerview.widget.p f43855b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public h9.d f43856c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.apple.android.music.library.fragments.LibraryFragment.b f43857d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f43858e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f43859f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.common.F0 f43860g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public p119f8.e f43861h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public android.os.Parcelable f43862i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.apple.android.music.library.LibraryPrimaryViewModel f43863j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public com.apple.android.music.library.fragments.LibraryFragment.a f43864k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public android.view.ViewGroup f43865l0;








    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass2 implements androidx.lifecycle.K<java.lang.Boolean> {
        final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment this$0;

        public AnonymousClass2(com.apple.android.music.library.fragments.LibraryFragment r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ void a(com.apple.android.music.library.fragments.LibraryFragment.AnonymousClass2 r0) {
                r0.lambda$onChanged$0()
                return
        }

        private /* synthetic */ void lambda$onChanged$0() {
                r1 = this;
                com.apple.android.music.library.fragments.LibraryFragment r1 = r1.this$0
                r0 = 0
                r1.onPageContentReady(r0)
                return
        }

        /* JADX INFO: renamed from: onChanged, reason: avoid collision after fix types in other method */
        public void onChanged2(java.lang.Boolean r4) {
                r3 = this;
                com.apple.android.music.library.fragments.LibraryFragment r0 = r3.this$0
                com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
                androidx.lifecycle.MutableLiveData r0 = r0.getMainDataSourceMutableLiveData()
                java.lang.Object r0 = r0.getValue()
                if (r0 == 0) goto L21
                com.apple.android.music.library.fragments.LibraryFragment r0 = r3.this$0
                com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
                androidx.lifecycle.MutableLiveData r0 = r0.getMainDataSourceMutableLiveData()
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.library.LibraryPrimaryViewModel$f r0 = (com.apple.android.music.library.LibraryPrimaryViewModel.f) r0
                com.apple.android.music.common.w0 r0 = r0.f43736b
                f9.g r0 = (p120f9.g) r0
                goto L22
            L21:
                r0 = 0
            L22:
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L3e
                r4 = 1
                java.lang.String r1 = "LF_CanViewLib"
                java.lang.String r2 = "initializePageForActiveLibrary: "
                p080dc.c.d(r1, r2, r4)
                com.apple.android.music.library.fragments.LibraryFragment r4 = r3.this$0
                r4.G1()
                if (r0 == 0) goto L4a
                com.apple.android.music.library.fragments.LibraryFragment r4 = r3.this$0
                r1 = 0
                com.apple.android.music.library.fragments.LibraryFragment.B1(r4, r0, r1)
                goto L4a
            L3e:
                com.apple.android.music.library.fragments.LibraryFragment r4 = r3.this$0
                r4.H1()
                if (r0 == 0) goto L4a
                com.apple.android.music.library.fragments.LibraryFragment r4 = r3.this$0
                com.apple.android.music.library.fragments.LibraryFragment.C1(r4, r0)
            L4a:
                com.apple.android.music.library.fragments.LibraryFragment r4 = r3.this$0
                android.view.View r4 = r4.getView()
                if (r4 == 0) goto L60
                com.apple.android.music.library.fragments.LibraryFragment r4 = r3.this$0
                android.view.View r4 = r4.getView()
                com.apple.android.music.library.fragments.J r0 = new com.apple.android.music.library.fragments.J
                r0.<init>(r3)
                r4.post(r0)
            L60:
                return
        }

        @Override // androidx.lifecycle.K
        public /* bridge */ /* synthetic */ void onChanged(java.lang.Boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                r0.onChanged2(r1)
                return
        }
    }








    /* JADX INFO: compiled from: MusicApp */
    public static class ReinitializeLibraryUpdateEvent {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.viewpager.widget.ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.ViewGroup f43866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment f43867b;

        /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0526a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f43868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment.a f43869b;

            public RunnableC0526a(com.apple.android.music.library.fragments.LibraryFragment.a r1, int r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f43869b = r1
                    r0.f43868a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r3 = this;
                    com.apple.android.music.library.fragments.LibraryFragment$a r0 = r3.f43869b
                    com.apple.android.music.library.fragments.LibraryFragment r1 = r0.f43867b
                    d9.f r2 = r1.f43854a0
                    if (r2 == 0) goto L3c
                    r1.dismissKeyboard()
                    com.apple.android.music.library.fragments.LibraryFragment r0 = r0.f43867b
                    d9.f r1 = r0.f43854a0
                    com.apple.android.music.common.w0 r2 = r1.f56679i
                    if (r2 == 0) goto L32
                    int r2 = r2.getItemCount()
                    if (r2 <= 0) goto L32
                    com.apple.android.music.common.w0 r2 = r1.f56679i
                    int r2 = r2.getItemCount()
                    int r3 = r3.f43868a
                    if (r2 < r3) goto L32
                    com.apple.android.music.common.w0 r2 = r1.f56679i
                    int r2 = r2.getItemCount()
                    if (r3 >= r2) goto L32
                    com.apple.android.music.common.w0 r1 = r1.f56679i
                    com.apple.android.music.model.CollectionItemView r3 = r1.getItemAtIndex(r3)
                    goto L33
                L32:
                    r3 = 0
                L33:
                    if (r3 == 0) goto L3c
                    android.content.Context r0 = r0.getContext()
                    com.apple.android.music.metrics.b.C(r0, r3)
                L3c:
                    return
            }
        }

        public a(com.apple.android.music.library.fragments.LibraryFragment r1, android.view.ViewGroup r2) {
                r0 = this;
                r0.<init>()
                r0.f43867b = r1
                r0.f43866a = r2
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(float r1, int r2, int r3) {
                r0 = this;
                java.util.ArrayList r1 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
                com.apple.android.music.library.fragments.LibraryFragment r0 = r0.f43867b
                r0.I1(r2)
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void b(int r1) {
                r0 = this;
                java.util.ArrayList r0 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int r2) {
                r1 = this;
                java.util.ArrayList r0 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
                com.apple.android.music.library.fragments.LibraryFragment$a$a r0 = new com.apple.android.music.library.fragments.LibraryFragment$a$a
                r0.<init>(r1, r2)
                android.view.ViewGroup r1 = r1.f43866a
                r1.post(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends p338q8.W2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f43870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment f43871c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment.b f43872a;

            public a(com.apple.android.music.library.fragments.LibraryFragment.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43872a = r1
                    return
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View r2) {
                    r1 = this;
                    com.apple.android.music.library.fragments.LibraryFragment$b r1 = r1.f43872a
                    com.apple.android.music.library.fragments.LibraryFragment r2 = r1.f43871c
                    com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
                    androidx.lifecycle.MutableLiveData r2 = r2.getIsEditButtonEnabledLiveData()
                    java.lang.Object r2 = r2.getValue()
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    if (r2 == 0) goto L52
                    boolean r2 = r2.booleanValue()
                    if (r2 == 0) goto L52
                    com.apple.android.music.library.fragments.LibraryFragment r2 = r1.f43871c
                    com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
                    androidx.lifecycle.MutableLiveData r2 = r2.getIsEditButtonEnabledLiveData()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r2.setValue(r0)
                    java.util.ArrayList r2 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
                    com.apple.android.music.library.fragments.LibraryFragment r2 = r1.f43871c
                    com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
                    com.apple.android.music.library.model.LibraryState r2 = r2.getCurrentLibraryState()
                    java.util.Objects.toString(r2)
                    com.apple.android.music.library.fragments.LibraryFragment r2 = r1.f43871c
                    com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
                    com.apple.android.music.library.model.LibraryState r2 = r2.getCurrentLibraryState()
                    com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
                    if (r2 != r0) goto L4c
                    com.apple.android.music.library.fragments.LibraryFragment r2 = r1.f43871c
                    com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
                    r2.commitChangesToLibraryHeader()
                    com.apple.android.music.library.fragments.LibraryFragment r1 = r1.f43871c
                    r2 = 0
                    r1.setIsShowLibrarySectionEditMode(r2)
                    return
                L4c:
                    com.apple.android.music.library.fragments.LibraryFragment r1 = r1.f43871c
                    r2 = 1
                    r1.setIsShowLibrarySectionEditMode(r2)
                L52:
                    return
            }
        }

        public b(com.apple.android.music.library.fragments.LibraryFragment r1, java.lang.String r2) {
                r0 = this;
                r0.f43871c = r1
                r0.<init>()
                r0.f43870b = r2
                return
        }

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
        public final void l(com.apple.android.music.common.views.CustomTextView r2, com.apple.android.music.model.CollectionItemView r3) {
                r1 = this;
                java.lang.String r3 = r1.f43870b
                r2.setText(r3)
                java.util.ArrayList r3 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
                com.apple.android.music.library.fragments.LibraryFragment r3 = r1.f43871c
                boolean r0 = r3.isAddMusicToPlaylistMode()
                if (r0 != 0) goto L1f
                boolean r3 = r3.isDownloadedMusicMode()
                if (r3 == 0) goto L16
                goto L1f
            L16:
                com.apple.android.music.library.fragments.LibraryFragment$b$a r3 = new com.apple.android.music.library.fragments.LibraryFragment$b$a
                r3.<init>(r1)
                r2.setOnClickListener(r3)
                return
            L1f:
                r1 = 8
                r2.setVisibility(r1)
                return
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

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.recyclerview.widget.GridLayoutManager.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p120f9.g f43873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f43874f;

        public c(p120f9.g r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f43873e = r1
                r0.f43874f = r2
                return
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int f(int r2) {
                r1 = this;
                f9.g r0 = r1.f43873e
                int r0 = r0.r()
                if (r2 < r0) goto La
                r1 = 1
                return r1
            La:
                int r1 = r1.f43874f
                return r1
        }
    }

    public LibraryFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void B1(com.apple.android.music.library.fragments.LibraryFragment r3, p120f9.g r4, boolean r5) {
            boolean r0 = r3.isTablet()
            if (r0 == 0) goto L2f
            d9.d r4 = r3.f43847T
            if (r4 == 0) goto Ld
            r4.g()
        Ld:
            d9.f r4 = r3.f43854a0
            if (r4 == 0) goto L2e
            r3.K1()
            d9.f r3 = r3.f43854a0
            android.util.SparseArray<androidx.fragment.app.o> r4 = r3.f56683n
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            androidx.fragment.app.o r4 = (androidx.fragment.app.ComponentCallbacksC2867o) r4
            if (r4 == 0) goto L2e
            android.util.SparseArray<androidx.fragment.app.o> r3 = r3.f56683n
            java.lang.Object r3 = r3.get(r5)
            androidx.fragment.app.o r3 = (androidx.fragment.app.ComponentCallbacksC2867o) r3
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment r3 = (com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment) r3
            r3.loadData()
        L2e:
            return
        L2f:
            com.apple.android.music.common.x r0 = r3.f43849V
            r0.c(r4)
            if (r4 == 0) goto L45
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r0 = r3.f43850W
            if (r0 == 0) goto L45
            com.apple.android.music.library.fragments.LibraryFragment$c r1 = new com.apple.android.music.library.fragments.LibraryFragment$c
            int r2 = r3.E1()
            r1.<init>(r4, r2)
            r0.f33063n0 = r1
        L45:
            h9.d r0 = r3.f43856c0
            if (r0 == 0) goto L53
            r0.f41694a = r4
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r3.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            r0.f59098U = r1
        L53:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UpdateData:"
            r0.<init>(r1)
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r3.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            java.lang.String r1 = r1.name()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            java.lang.String r2 = "LF_1"
            p080dc.c.d(r2, r0, r1)
            f8.e r3 = r3.f43861h0
            r3.g(r4, r5)
            return
    }

    public static void C1(com.apple.android.music.library.fragments.LibraryFragment r3, com.apple.android.music.common.C3466g r4) {
            com.apple.android.music.common.x r0 = r3.f43849V
            r0.c(r4)
            d9.d r0 = r3.f43847T
            r0.A(r4)
            d9.d r0 = r3.f43847T
            com.apple.android.music.library.fragments.I r1 = new com.apple.android.music.library.fragments.I
            android.content.Context r2 = r3.getContext()
            r1.<init>(r3, r2, r4, r4)
            r0.z(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Upsell UpdateData:"
            r0.<init>(r1)
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r3.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            java.lang.String r1 = r1.name()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            java.lang.String r2 = "LF_2"
            p080dc.c.d(r2, r0, r1)
            f8.e r3 = r3.f43861h0
            r0 = 0
            r3.g(r4, r0)
            return
    }

    public final void D1() {
            r0 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            r0.initializePage()
            return
    }

    public final int E1() {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            if (r0 == 0) goto Lb
            android.content.Context r1 = r1.getContext()
            goto L11
        Lb:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        L11:
            int r1 = com.apple.android.music.utils.f1.e(r1)
            return r1
    }

    public final void F1(android.view.ViewGroup r4) {
            r3 = this;
            r0 = 2131363539(0x7f0a06d3, float:1.834689E38)
            android.view.View r0 = r4.findViewById(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r3.f43848U = r0
            boolean r0 = r3.isTablet()
            if (r0 == 0) goto L28
            r0 = 2131363541(0x7f0a06d5, float:1.8346894E38)
            android.view.View r0 = r4.findViewById(r0)
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            r3.f43852Y = r0
            r0 = 2131364347(0x7f0a09fb, float:1.8348528E38)
            android.view.View r4 = r4.findViewById(r0)
            com.google.android.material.tabs.TabLayout r4 = (com.google.android.material.tabs.TabLayout) r4
            r3.f43853Z = r4
            return
        L28:
            com.apple.android.music.common.F0 r0 = new com.apple.android.music.common.F0
            android.content.Context r1 = r3.getContext()
            int r2 = r3.E1()
            r0.<init>(r1, r2)
            r3.f43860g0 = r0
            androidx.recyclerview.widget.RecyclerView r0 = r3.f43848U
            int r0 = r0.getItemDecorationCount()
            if (r0 != 0) goto L46
            androidx.recyclerview.widget.RecyclerView r0 = r3.f43848U
            com.apple.android.music.common.F0 r1 = r3.f43860g0
            r0.g(r1)
        L46:
            r0 = 2131363546(0x7f0a06da, float:1.8346904E38)
            android.view.View r4 = r4.findViewById(r0)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r4 = (androidx.swiperefreshlayout.widget.SwipeRefreshLayout) r4
            r3.f43851X = r4
            if (r4 == 0) goto L5b
            com.apple.android.music.library.fragments.H r0 = new com.apple.android.music.library.fragments.H
            r0.<init>(r3)
            r4.setOnRefreshListener(r0)
        L5b:
            return
    }

    public final void G1() {
            r8 = this;
            boolean r0 = r8.isTablet()
            if (r0 == 0) goto L94
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r8.f43863j0
            androidx.lifecycle.MutableLiveData r0 = r0.getRecyclerViewVisibleLiveData()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            androidx.viewpager.widget.ViewPager r0 = r8.f43852Y
            if (r0 != 0) goto L1d
            android.view.ViewGroup r0 = r8.f43865l0
            if (r0 == 0) goto L1d
            r8.F1(r0)
            goto L25
        L1d:
            android.view.ViewGroup r0 = r8.f43865l0
            if (r0 != 0) goto L25
            r8.reload()
            return
        L25:
            androidx.viewpager.widget.ViewPager r0 = r8.f43852Y
            if (r0 != 0) goto L2d
            r8.reload()
            return
        L2d:
            d9.f r0 = new d9.f
            r8.getContext()
            androidx.fragment.app.G r1 = r8.getChildFragmentManager()
            r0.<init>(r1)
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r0.f56683n = r1
            r8.f43854a0 = r0
            androidx.viewpager.widget.ViewPager r0 = r8.f43852Y
            com.apple.android.music.library.fragments.LibraryFragment$a r1 = r8.f43864k0
            java.util.ArrayList r0 = r0.f33932w0
            if (r0 == 0) goto L4d
            r0.remove(r1)
        L4d:
            androidx.viewpager.widget.ViewPager r0 = r8.f43852Y
            com.apple.android.music.library.fragments.LibraryFragment$a r1 = r8.f43864k0
            r0.b(r1)
            d9.f r0 = r8.f43854a0
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r8.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            r0.l(r1)
            J9.a r0 = r8.getPlaylistSession()
            if (r0 == 0) goto L71
            d9.f r1 = r8.f43854a0
            com.apple.android.music.library.LibraryPrimaryViewModel r2 = r8.f43863j0
            int r2 = r2.getPlaylistTrackCount()
            r1.l = r0
            r1.f56682m = r2
        L71:
            androidx.viewpager.widget.ViewPager r0 = r8.f43852Y
            int r0 = r0.getCurrentItem()
            r8.I1(r0)
            com.google.android.material.tabs.TabLayout r0 = r8.f43853Z
            androidx.viewpager.widget.ViewPager r1 = r8.f43852Y
            r0.setupWithViewPager(r1)
            r8.K1()
            androidx.viewpager.widget.ViewPager r0 = r8.f43852Y
            y5.a r0 = r0.getAdapter()
            d9.f r1 = r8.f43854a0
            if (r0 == r1) goto L93
            androidx.viewpager.widget.ViewPager r8 = r8.f43852Y
            r8.setAdapter(r1)
        L93:
            return
        L94:
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r8.f43863j0
            androidx.lifecycle.MutableLiveData r0 = r0.getRecyclerViewVisibleLiveData()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            i9.c r0 = new i9.c
            r0.<init>()
            r8.f43849V = r0
            d9.d r0 = new d9.d
            android.content.Context r1 = r8.getContext()
            com.apple.android.music.common.x r2 = r8.f43849V
            r3 = 0
            r0.<init>(r1, r3, r2)
            r8.f43847T = r0
            com.apple.android.music.library.fragments.LibraryFragment$b r0 = new com.apple.android.music.library.fragments.LibraryFragment$b
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r8.f43863j0
            androidx.lifecycle.MutableLiveData r1 = r1.getHeaderLinkTextLiveData()
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r0.<init>(r8, r1)
            r8.f43857d0 = r0
            d9.d r1 = r8.f43847T
            r1.l = r0
            h9.d r0 = new h9.d
            android.content.Context r1 = r8.getContext()
            com.apple.android.music.library.LibraryPrimaryViewModel r2 = r8.f43863j0
            com.apple.android.music.library.model.LibraryState r2 = r2.getCurrentLibraryState()
            androidx.fragment.app.t r4 = r8.getActivity()
            java.lang.String r5 = "owner"
            kotlin.jvm.internal.l.g(r4, r5)
            androidx.lifecycle.f0 r5 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r4.getDefaultViewModelProviderFactory()
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r7 = "factory"
            u3.d r4 = C3.C0993k.c(r6, r7, r5, r6, r4)
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r5 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r5 = p287ni.a.k(r5)
            java.lang.String r6 = r5.h()
            if (r6 == 0) goto L17b
            java.lang.String r7 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r6 = r7.concat(r6)
            androidx.lifecycle.b0 r4 = r4.a(r6, r5)
            com.apple.android.music.library2.LibraryViewModel r4 = (com.apple.android.music.library2.LibraryViewModel) r4
            r0.<init>(r1, r3, r2, r4)
            r8.f43856c0 = r0
            boolean r0 = r8.isAddMusicToPlaylistMode()
            if (r0 == 0) goto L12d
            h9.d r0 = r8.f43856c0
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r8.f43863j0
            int r1 = r1.getPlaylistTrackCount()
            r0.f41696c = r1
            h9.d r0 = r8.f43856c0
            J9.a r1 = r8.getPlaylistSession()
            if (r1 == 0) goto L12a
            r0.f41695b = r1
            goto L12d
        L12a:
            r0.getClass()
        L12d:
            d9.d r0 = r8.f43847T
            h9.d r1 = r8.f43856c0
            r0.z(r1)
            d9.d r0 = r8.f43847T
            r0.f56674t = r8
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r0 = new com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager
            r8.getContext()
            int r1 = r8.E1()
            r0.<init>(r1)
            r8.f43850W = r0
            f8.e r1 = new f8.e
            d9.d r2 = r8.f43847T
            h9.d r3 = r8.f43856c0
            r1.<init>(r2, r0, r3)
            r8.f43861h0 = r1
            androidx.recyclerview.widget.RecyclerView r0 = r8.f43848U
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r1 = r8.f43850W
            r0.setLayoutManager(r1)
            d9.d r0 = r8.f43847T
            f8.e r1 = r8.f43861h0
            r0.f28205f = r1
            androidx.recyclerview.widget.RecyclerView r1 = r8.f43848U
            r1.setAdapter(r0)
            android.os.Parcelable r0 = r8.f43862i0
            if (r0 == 0) goto L173
            androidx.recyclerview.widget.RecyclerView r0 = r8.f43848U
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            android.os.Parcelable r8 = r8.f43862i0
            r0.v0(r8)
            return
        L173:
            androidx.recyclerview.widget.RecyclerView r0 = r8.f43848U
            int r8 = r8.f43859f0
            r0.q0(r8)
            return
        L17b:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r8.<init>(r0)
            throw r8
    }

    public final void H1() {
            r5 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r5.f43863j0
            androidx.lifecycle.MutableLiveData r0 = r0.getRecyclerViewVisibleLiveData()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            Q7.h r0 = new Q7.h
            i9.c r1 = new i9.c
            r1.<init>()
            r0.<init>()
            r0.f15710c = r1
            r5.f43849V = r0
            d9.d r0 = new d9.d
            android.content.Context r1 = r5.getContext()
            com.apple.android.music.common.x r2 = r5.f43849V
            r3 = 0
            r0.<init>(r1, r3, r2)
            r5.f43847T = r0
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r5.f43863j0
            androidx.lifecycle.MutableLiveData r0 = r0.getMainDataSourceMutableLiveData()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L44
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r5.f43863j0
            androidx.lifecycle.MutableLiveData r0 = r0.getMainDataSourceMutableLiveData()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library.LibraryPrimaryViewModel$f r0 = (com.apple.android.music.library.LibraryPrimaryViewModel.f) r0
            com.apple.android.music.common.w0 r0 = r0.f43736b
            f9.g r0 = (p120f9.g) r0
            goto L45
        L44:
            r0 = r3
        L45:
            if (r0 == 0) goto L70
            com.apple.android.music.common.w0 r1 = r0.f58052f
            boolean r1 = r1.isEnabled()
            if (r1 != 0) goto L70
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r1 = new com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager
            r5.getContext()
            int r2 = r5.E1()
            r1.<init>(r2)
            r5.f43850W = r1
            com.apple.android.music.library.fragments.LibraryFragment$c r2 = new com.apple.android.music.library.fragments.LibraryFragment$c
            int r4 = r5.E1()
            r2.<init>(r0, r4)
            r1.f33063n0 = r2
            androidx.recyclerview.widget.RecyclerView r0 = r5.f43848U
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r1 = r5.f43850W
            r0.setLayoutManager(r1)
            goto L7e
        L70:
            androidx.recyclerview.widget.RecyclerView r0 = r5.f43848U
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.getContext()
            r2 = 1
            r1.<init>(r2)
            r0.setLayoutManager(r1)
        L7e:
            androidx.recyclerview.widget.RecyclerView r0 = r5.f43848U
            d9.d r1 = r5.f43847T
            r0.setAdapter(r1)
            f8.e r0 = new f8.e
            d9.d r1 = r5.f43847T
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r2 = r5.f43850W
            r0.<init>(r1, r2, r3)
            r5.f43861h0 = r0
            return
    }

    public final void I1(int r5) {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            d9.f r2 = r4.f43854a0
            int r2 = r2.c()
            if (r1 >= r2) goto L21
            d9.f r2 = r4.f43854a0
            android.util.SparseArray<androidx.fragment.app.o> r2 = r2.f56683n
            java.lang.Object r2 = r2.get(r1)
            androidx.fragment.app.o r2 = (androidx.fragment.app.ComponentCallbacksC2867o) r2
            if (r2 == 0) goto L1e
            if (r1 != r5) goto L1a
            r3 = 1
            goto L1b
        L1a:
            r3 = r0
        L1b:
            r2.setHasOptionsMenu(r3)
        L1e:
            int r1 = r1 + 1
            goto L2
        L21:
            return
    }

    public final void J1() {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f43848U
            if (r0 == 0) goto L24
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 == 0) goto L24
            boolean r1 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r1 == 0) goto L24
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            int r1 = r0.J()
            r2 = 1
            r3 = 0
            android.view.View r0 = r0.h1(r3, r1, r2, r3)
            if (r0 != 0) goto L1e
            r0 = -1
            goto L22
        L1e:
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r0)
        L22:
            r4.f43859f0 = r0
        L24:
            return
    }

    public final void K1() {
            r2 = this;
            d9.f r0 = r2.f43854a0
            if (r0 == 0) goto L38
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r2.f43863j0
            androidx.lifecycle.MutableLiveData r0 = r0.getHeaderSourceMutableLiveData()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L38
            d9.f r0 = r2.f43854a0
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r2.f43863j0
            androidx.lifecycle.MutableLiveData r1 = r1.getHeaderSourceMutableLiveData()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.library.LibraryPrimaryViewModel$f r1 = (com.apple.android.music.library.LibraryPrimaryViewModel.f) r1
            com.apple.android.music.common.w0 r1 = r1.f43736b
            r0.f56679i = r1
            d9.f r2 = r2.f43854a0
            monitor-enter(r2)
            android.database.DataSetObserver r0 = r2.f84875b     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2f
            r0.onChanged()     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2d:
            r0 = move-exception
            goto L36
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            android.database.DataSetObservable r2 = r2.f84874a
            r2.notifyChanged()
            return
        L36:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            throw r0
        L38:
            return
    }

    @Override // p077d9.h
    public final void L0(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r2.f43863j0
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r1) goto Lf
            androidx.recyclerview.widget.p r2 = r2.f43855b0
            r2.t(r3)
        Lf:
            return
    }

    public final void L1() {
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.f43848U
            r0.y0()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Editmode:"
            r0.<init>(r1)
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r3.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "LF_EditMode"
            r2 = 1
            p080dc.c.d(r1, r0, r2)
            h9.d r0 = r3.f43856c0
            if (r0 == 0) goto L2b
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r3.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            r0.f59098U = r1
        L2b:
            d9.d r0 = r3.f43847T
            if (r0 == 0) goto L3e
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r3.f43863j0
            com.apple.android.music.library.model.LibraryState r3 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r3 != r1) goto L3a
            goto L3b
        L3a:
            r2 = 0
        L3b:
            r0.B(r2)
        L3e:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r1 = this;
            boolean r0 = r1.isTablet()
            if (r0 != 0) goto L7
            return r1
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r0 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final int getEditPlaylistSessionTrackCount() {
            r0 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            int r0 = r0.getPlaylistTrackCount()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$PageType r1 = com.apple.android.music.figarometrics.events.Event.PageType.Library
            java.lang.String r0 = r1.name()
            if (r0 != 0) goto L13
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.LibraryMenuSelection
            java.lang.String r0 = r0.name()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.name()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            com.apple.android.music.figarometrics.events.Event$PageContext r1 = com.apple.android.music.figarometrics.events.Event.PageContext.LibraryMenuSelection
            java.lang.String r1 = r1.name()
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.Library
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            androidx.fragment.app.t r0 = r2.getActivity()
            r1 = 0
            if (r0 == 0) goto L16
            androidx.fragment.app.t r0 = r2.getActivity()
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L16
            androidx.fragment.app.t r2 = r2.getActivity()
            goto L17
        L16:
            r2 = r1
        L17:
            if (r2 == 0) goto L23
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.j()
            goto L24
        L23:
            r2 = 0
        L24:
            if (r2 == 0) goto L27
            return r1
        L27:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.apple.android.music.figarometrics.events.Event$PageDetails r0 = com.apple.android.music.figarometrics.events.Event.PageDetails.upsell
            java.lang.String r0 = r0.name()
            java.lang.String r1 = "name"
            r2.put(r1, r0)
            return r2
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.LibraryMenuSelection
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageType r0 = com.apple.android.music.figarometrics.events.Event.PageType.Library
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r0.f43848U
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.ArrayList r0 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void initUI() {
            r0 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            r0.initUI()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r2) {
            r1 = this;
            super.onActivityCreated(r2)
            if (r2 == 0) goto Le
            java.lang.String r0 = "recycler_state"
            android.os.Parcelable r2 = r2.getParcelable(r0)
            r1.f43862i0 = r2
            return
        Le:
            androidx.recyclerview.widget.RecyclerView r2 = r1.f43848U
            int r1 = r1.f43859f0
            r2.q0(r1)
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            r0.refreshRecentlyAddedOnly()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r8) {
            r7 = this;
            super.onCreate(r8)
            java.util.ArrayList r8 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
            if (r8 != 0) goto L1f
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.apple.android.music.library.fragments.LibraryFragment.f43846m0 = r8
            h8.a r0 = new h8.a
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131363387(0x7f0a063b, float:1.8346581E38)
            r3 = 2131363388(0x7f0a063c, float:1.8346583E38)
            r0.<init>(r2, r3, r1)
            r8.add(r0)
        L1f:
            androidx.lifecycle.f0 r8 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r7.getDefaultViewModelProviderFactory()
            s3.a r1 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r3 = "defaultCreationExtras"
            u3.d r8 = B3.b.b(r1, r3, r8, r0, r1)
            java.lang.Class<com.apple.android.music.library.LibraryPrimaryViewModel> r0 = com.apple.android.music.library.LibraryPrimaryViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            if (r1 == 0) goto Lce
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r8 = r8.a(r1, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r8 = (com.apple.android.music.library.LibraryPrimaryViewModel) r8
            r7.f43863j0 = r8
            androidx.fragment.app.t r0 = r7.getActivity()
            java.lang.String r1 = "owner"
            kotlin.jvm.internal.l.g(r0, r1)
            androidx.lifecycle.f0 r5 = r0.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r0.getDefaultViewModelProviderFactory()
            s3.a r0 = r0.getDefaultViewModelCreationExtras()
            u3.d r0 = C3.C0993k.c(r6, r2, r5, r6, r0)
            java.lang.Class<com.apple.android.music.library.model.LibraryViewModel> r5 = com.apple.android.music.library.model.LibraryViewModel.class
            vi.d r5 = p287ni.a.k(r5)
            java.lang.String r6 = r5.h()
            if (r6 == 0) goto Lc8
            java.lang.String r6 = r4.concat(r6)
            androidx.lifecycle.b0 r0 = r0.a(r6, r5)
            com.apple.android.music.library.model.LibraryViewModel r0 = (com.apple.android.music.library.model.LibraryViewModel) r0
            r8.setLibraryViewModel(r0)
            androidx.fragment.app.t r8 = r7.getActivity()
            kotlin.jvm.internal.l.g(r8, r1)
            androidx.lifecycle.f0 r0 = r8.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r8.getDefaultViewModelProviderFactory()
            s3.a r8 = r8.getDefaultViewModelCreationExtras()
            u3.d r8 = C3.C0993k.c(r1, r2, r0, r1, r8)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto Lc2
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r8 = r8.a(r1, r0)
            com.apple.android.music.common.ActivityViewModel r8 = (com.apple.android.music.common.ActivityViewModel) r8
            r7.f45372a = r8
            com.apple.android.music.library.LibraryPrimaryViewModel r8 = r7.f43863j0
            android.os.Bundle r7 = r7.getArguments()
            r8.parseArguments(r7)
            return
        Lc2:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r3)
            throw r7
        Lc8:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r3)
            throw r7
        Lce:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r3)
            throw r7
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            android.view.View r2 = super.onCreateView(r2, r3, r4)
            r3 = r2
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r1.f43865l0 = r3
            boolean r3 = r1.isDownloadedMusicMode()
            if (r3 == 0) goto L15
            java.lang.String r3 = "downloaded_music"
            r1.pushPlayActivityFeatureName(r3)
            goto L1a
        L15:
            java.lang.String r3 = "library"
            r1.setPlayActivityFeatureName(r3)
        L1a:
            android.view.ViewGroup r3 = r1.f43865l0
            r1.F1(r3)
            r3 = 2131363537(0x7f0a06d1, float:1.8346886E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.Loader r3 = (com.apple.android.music.common.views.Loader) r3
            r1.f43858e0 = r3
            android.content.res.Resources r4 = r1.getResources()
            r0 = 2131099697(0x7f060031, float:1.7811755E38)
            int r4 = r4.getColor(r0)
            r3.setPrimaryColor(r4)
            com.apple.android.music.library.fragments.LibraryFragment$a r3 = new com.apple.android.music.library.fragments.LibraryFragment$a
            r4 = r2
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r3.<init>(r1, r4)
            r1.f43864k0 = r3
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getCanViewLibraryLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$2 r0 = new com.apple.android.music.library.fragments.LibraryFragment$2
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getMainDataSourceMutableLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$3 r0 = new com.apple.android.music.library.fragments.LibraryFragment$3
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            com.apple.android.music.viewmodel.DisposableEventObservable r3 = r3.getShouldFinishAppLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$4 r0 = new com.apple.android.music.library.fragments.LibraryFragment$4
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getHeaderSourceMutableLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$5 r0 = new com.apple.android.music.library.fragments.LibraryFragment$5
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getRefreshLayoutEnabledLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$6 r0 = new com.apple.android.music.library.fragments.LibraryFragment$6
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getViewPagerTabsColorLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$7 r0 = new com.apple.android.music.library.fragments.LibraryFragment$7
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getIndexForLeftRightSpacingLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$8 r0 = new com.apple.android.music.library.fragments.LibraryFragment$8
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getRefreshLayoutIsRefreshingMutableLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$9 r0 = new com.apple.android.music.library.fragments.LibraryFragment$9
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getProgressLoaderLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$10 r0 = new com.apple.android.music.library.fragments.LibraryFragment$10
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getRecyclerViewVisibleLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$11 r0 = new com.apple.android.music.library.fragments.LibraryFragment$11
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getRefreshLayoutEnabledLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$12 r0 = new com.apple.android.music.library.fragments.LibraryFragment$12
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getHeaderLinkTextLiveData()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$13 r0 = new com.apple.android.music.library.fragments.LibraryFragment$13
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r1.f43863j0
            androidx.lifecycle.MutableLiveData r3 = r3.getOfflineBannerVisible()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$14 r0 = new com.apple.android.music.library.fragments.LibraryFragment$14
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.viewmodel.d r3 = r1.observeChangesFromActivity
            com.apple.android.music.library.fragments.LibraryFragment$15 r4 = new com.apple.android.music.library.fragments.LibraryFragment$15
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            r4.<init>(r1, r0)
            r0 = 60
            r3.observeEvent(r0, r4)
            r3 = 0
            r1.setRetainInstance(r3)
            com.apple.android.music.library2.LibraryViewModel r3 = r1.getLibraryViewModel()
            androidx.lifecycle.H r3 = r3.getLibraryStateLiveResult()
            androidx.lifecycle.C r4 = r1.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryFragment$16 r0 = new com.apple.android.music.library.fragments.LibraryFragment$16
            r0.<init>(r1)
            r3.observe(r4, r0)
            androidx.recyclerview.widget.p r3 = r1.f43855b0
            if (r3 == 0) goto L15c
            r4 = 0
            r3.i(r4)
        L15c:
            r1.L1()
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r1.f43863j0
            r1.hideEditModeState()
            return r2
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r0 = this;
            super.onDestroyView()
            r0.J1()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r3) {
            r2 = this;
            int r0 = r3.f3289c
            r1 = 3
            if (r0 == r1) goto L11
            r1 = 4
            if (r0 == r1) goto L11
            r1 = 30
            if (r0 == r1) goto L11
            r1 = 5
            if (r0 != r1) goto L10
            goto L11
        L10:
            return
        L11:
            r2.J1()
            com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
            r2.onRemoveFromLibrarySuccessMLEvent(r3)
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r3) {
            r2 = this;
            r2.J1()
            r3 = 0
            java.lang.String r0 = "LF_RemoveOffline"
            java.lang.String r1 = "RemoveOfflineAvailableSuccessMLEvent:"
            p080dc.c.d(r0, r1, r3)
            android.view.View r3 = r2.getView()
            if (r3 == 0) goto L24
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r2.f43863j0
            r0 = 1
            r3.setForceRequeryRecentlyDownloads(r0)
            android.view.View r3 = r2.getView()
            F6.f r0 = new F6.f
            r1 = 2
            r0.<init>(r2, r1)
            r3.post(r0)
        L24:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r2 = this;
            super.onResume()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            boolean r1 = r2.areMusicVideosAllowed
            if (r0 == r1) goto L1e
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            r2.areMusicVideosAllowed = r0
            com.apple.android.music.library.LibraryPrimaryViewModel r2 = r2.f43863j0
            r2.refresh()
        L1e:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            boolean r0 = r1.isTablet()
            if (r0 != 0) goto L22
            androidx.recyclerview.widget.RecyclerView r0 = r1.f43848U
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView r1 = r1.f43848U
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.getLayoutManager()
            android.os.Parcelable r1 = r1.w0()
            java.lang.String r0 = "recycler_state"
            r2.putParcelable(r0, r1)
        L22:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r4) {
            r3 = this;
            r3.J1()
            java.lang.String r0 = "SetOfflineAvailableSuccessMLEvent:"
            r1 = 0
            java.lang.String r2 = "LF_AddOffline"
            p080dc.c.d(r2, r0, r1)
            com.apple.android.music.library.LibraryPrimaryViewModel r3 = r3.f43863j0
            r3.onSetOfflineAvailableSuccessMLEvent(r4)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSignInSuccessful() {
            r0 = this;
            super.onSignInSuccessful()
            r0.initUI()
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            android.view.ViewGroup r0 = r1.f43865l0
            if (r0 == 0) goto La
            r1.F1(r0)
        La:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r0 = this;
            super.onStop()
            r0.J1()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r4 = this;
            super.reload()
            android.view.ViewGroup r0 = r4.rootView
            r0.removeAllViews()
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.ViewGroup r1 = r4.rootView
            r2 = 0
            r3 = 2131559417(0x7f0d03f9, float:1.8744177E38)
            r0.inflate(r3, r1, r2)
            r4.D1()
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r1 = this;
            d9.f r0 = r1.f43854a0
            if (r0 == 0) goto Lc
            com.apple.android.music.common.fragment.a r1 = r0.f56680j
            if (r1 == 0) goto L14
            r1.scrollToTop()
            return
        Lc:
            androidx.recyclerview.widget.RecyclerView r1 = r1.f43848U
            if (r1 == 0) goto L14
            r0 = 0
            r1.u0(r0)
        L14:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
            r1 = this;
            d9.f r0 = r1.f43854a0
            if (r0 == 0) goto Ld
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = r1.f43863j0
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            r0.l(r1)
        Ld:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final java.lang.Class<com.apple.android.music.library.LibraryPrimaryViewModel> w1() {
            r0 = this;
            java.lang.Class<com.apple.android.music.library.LibraryPrimaryViewModel> r0 = com.apple.android.music.library.LibraryPrimaryViewModel.class
            return r0
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final void y1() {
            r1 = this;
            super.y1()
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f43851X
            if (r1 == 0) goto Lb
            r0 = 0
            r1.setRefreshing(r0)
        Lb:
            return
    }
}
