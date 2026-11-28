package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;", "LDa/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchViewPagerFragment extends Da.a {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f48977k0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public androidx.viewpager2.widget.ViewPager2 f48978f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.search.a f48979g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout f48980h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f48981i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.google.android.material.tabs.c f48982j0;

    public SearchViewPagerFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Da.a
    public final p398t8.c B1() {
            r3 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r3.f48978f0
            r1 = 0
            if (r0 == 0) goto L1b
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L1b
            com.apple.android.music.search.fragments.viewpager.b r3 = r3.I1()
            if (r3 == 0) goto L1a
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r3 = r3.f48987h0
            if (r3 == 0) goto L1a
            t8.c r3 = r3.getContainerDownloadProgressListener()
            return r3
        L1a:
            return r1
        L1b:
            androidx.viewpager2.widget.ViewPager2 r0 = r3.f48978f0
            if (r0 == 0) goto L35
            int r0 = r0.getCurrentItem()
            r2 = 1
            if (r0 != r2) goto L35
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r3 = r3.J1()
            if (r3 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r3 = r3.f48889i0
            if (r3 == 0) goto L35
            t8.c r3 = r3.getContainerDownloadProgressListener()
            return r3
        L35:
            return r1
    }

    public final com.apple.android.music.search.fragments.viewpager.C4063b I1() {
            r1 = this;
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            java.lang.String r0 = "f0"
            androidx.fragment.app.o r1 = r1.E(r0)
            if (r1 == 0) goto Lf
            com.apple.android.music.search.fragments.viewpager.b r1 = (com.apple.android.music.search.fragments.viewpager.C4063b) r1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment J1() {
            r1 = this;
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            java.lang.String r0 = "f1"
            androidx.fragment.app.o r1 = r1.E(r0)
            if (r1 == 0) goto Lf
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final android.widget.LinearLayout.LayoutParams K1(int r5) {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            r1 = 17
            r2 = -2
            if (r0 != 0) goto L16
            android.widget.LinearLayout$LayoutParams r4 = new android.widget.LinearLayout$LayoutParams
            r5 = -1
            r4.<init>(r5, r2)
            r4.gravity = r1
            return r4
        L16:
            r0 = 2
            if (r5 != r0) goto L24
            android.util.DisplayMetrics r4 = com.apple.android.music.utils.f1.g()
            int r4 = r4.heightPixels
            int r4 = java.lang.Math.abs(r4)
            goto L3e
        L24:
            android.util.DisplayMetrics r5 = com.apple.android.music.utils.f1.g()
            int r5 = r5.widthPixels
            int r5 = java.lang.Math.abs(r5)
            float r0 = (float) r0
            android.content.res.Resources r4 = r4.getResources()
            r3 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r4 = r4.getDimension(r3)
            float r4 = r4 * r0
            int r4 = (int) r4
            int r4 = r5 - r4
        L3e:
            android.widget.LinearLayout$LayoutParams r5 = new android.widget.LinearLayout$LayoutParams
            r5.<init>(r4, r2)
            r5.gravity = r1
            return r5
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

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L1d
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L1d
            com.apple.android.music.search.fragments.viewpager.b r2 = r2.I1()
            if (r2 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2 = r2.f48987h0
            if (r2 == 0) goto L1c
            r2.onAddToLibrarySuccessMLEvent(r3)
        L1c:
            return
        L1d:
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L35
            int r0 = r0.getCurrentItem()
            r1 = 1
            if (r0 != r1) goto L35
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = r2.J1()
            if (r2 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r2 = r2.f48889i0
            if (r2 == 0) goto L35
            r2.onAddToLibrarySuccessMLEvent(r3)
        L35:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onConfigurationChanged(r2)
            int r2 = r2.orientation
            r1.K1(r2)
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onCreateView(r2, r3, r4)
            r1 = 2131559002(0x7f0d025a, float:1.8743336E38)
            r4 = 0
            android.view.View r1 = r2.inflate(r1, r3, r4)
            return r1
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r4 = this;
            com.google.android.material.tabs.c r0 = r4.f48982j0
            r1 = 0
            if (r0 == 0) goto Lf
            boolean r2 = r0.f55180g
            r3 = 1
            if (r2 != r3) goto Lf
            r0.b()
            r4.f48982j0 = r1
        Lf:
            androidx.viewpager2.widget.ViewPager2 r0 = r4.f48978f0
            if (r0 == 0) goto L16
            r0.setAdapter(r1)
        L16:
            r4.f48979g0 = r1
            r4.f48980h0 = r1
            r4.f48978f0 = r1
            super.onDestroyView()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L1d
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L1d
            com.apple.android.music.search.fragments.viewpager.b r2 = r2.I1()
            if (r2 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2 = r2.f48987h0
            if (r2 == 0) goto L1c
            r2.onRemoveFromLibraryFailedMLEvent(r3)
        L1c:
            return
        L1d:
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L35
            int r0 = r0.getCurrentItem()
            r1 = 1
            if (r0 != r1) goto L35
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = r2.J1()
            if (r2 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r2 = r2.f48889i0
            if (r2 == 0) goto L35
            r2.onRemoveFromLibraryFailedMLEvent(r3)
        L35:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L1d
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L1d
            com.apple.android.music.search.fragments.viewpager.b r2 = r2.I1()
            if (r2 == 0) goto L39
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2 = r2.f48987h0
            if (r2 == 0) goto L1c
            r2.onRemoveFromLibrarySuccessMLEvent(r3)
        L1c:
            return
        L1d:
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L39
            int r0 = r0.getCurrentItem()
            r1 = 1
            if (r0 != r1) goto L39
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = r2.J1()
            if (r2 == 0) goto L39
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r2.J1()
            if (r2 == 0) goto L39
            z9.f r0 = p515z9.f.TOP_RESULTS
            r2.removeItemForSearchSection(r3, r0)
        L39:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L1d
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L1d
            com.apple.android.music.search.fragments.viewpager.b r2 = r2.I1()
            if (r2 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2 = r2.f48987h0
            if (r2 == 0) goto L1c
            r2.onRemoveOfflineAvailableSuccessMLEvent(r3)
        L1c:
            return
        L1d:
            androidx.viewpager2.widget.ViewPager2 r0 = r2.f48978f0
            if (r0 == 0) goto L35
            int r0 = r0.getCurrentItem()
            r1 = 1
            if (r0 != r1) goto L35
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = r2.J1()
            if (r2 == 0) goto L35
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r2 = r2.f48889i0
            if (r2 == 0) goto L35
            r2.onRemoveOfflineAvailableSuccessMLEvent(r3)
        L35:
            return
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            r3 = 2131363982(0x7f0a088e, float:1.8347788E38)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"
            kotlin.jvm.internal.l.e(r3, r0)
            androidx.viewpager2.widget.ViewPager2 r3 = (androidx.viewpager2.widget.ViewPager2) r3
            r1.f48978f0 = r3
            r3 = 2131364185(0x7f0a0959, float:1.83482E38)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.LinearLayout"
            kotlin.jvm.internal.l.e(r3, r0)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = 2131364506(0x7f0a0a9a, float:1.834885E38)
            android.view.View r2 = r2.findViewById(r3)
            com.google.android.material.tabs.TabLayout r2 = (com.google.android.material.tabs.TabLayout) r2
            r1.f48980h0 = r2
            if (r2 == 0) goto L42
            android.content.res.Resources r3 = r1.getResources()
            r0 = 2131166635(0x7f0705ab, float:1.794752E38)
            int r3 = r3.getDimensionPixelSize(r0)
            r0 = 0
            r2.setPadding(r0, r3, r0, r0)
        L42:
            com.google.android.material.tabs.TabLayout r2 = r1.f48980h0
            if (r2 == 0) goto L4b
            r3 = 17
            r2.setForegroundGravity(r3)
        L4b:
            com.google.android.material.tabs.TabLayout r2 = r1.f48980h0
            if (r2 == 0) goto L68
            int r3 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.orientation
            android.widget.LinearLayout$LayoutParams r3 = r1.K1(r3)
            r2.setLayoutParams(r3)
        L68:
            androidx.viewpager2.widget.ViewPager2 r2 = r1.f48978f0
            if (r2 == 0) goto L74
            com.apple.android.music.search.fragments.viewpager.G r3 = new com.apple.android.music.search.fragments.viewpager.G
            r3.<init>(r1)
            r2.b(r3)
        L74:
            androidx.lifecycle.C r2 = r1.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            androidx.lifecycle.x r2 = E.a.g(r2)
            com.apple.android.music.search.fragments.viewpager.H r3 = new com.apple.android.music.search.fragments.viewpager.H
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }
}
