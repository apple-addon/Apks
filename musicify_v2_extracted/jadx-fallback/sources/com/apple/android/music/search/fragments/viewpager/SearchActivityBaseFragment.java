package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToNetworkEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchActivityBaseFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f48948x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC6175w4 f48949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomSearchView f48950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.CharSequence f48952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Hh.i f48955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f48956h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.search.SearchViewModel<?> f48957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f48958k;
    public com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.a l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment f48959a;

        public a(com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48959a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                int r1 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.f48948x
                if (r2 != 0) goto Lb
                if (r4 != 0) goto Lb
                if (r5 != 0) goto Lb
                if (r3 != 0) goto Lb
                goto L37
            Lb:
                com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r0 = r0.f48959a
                com.apple.android.music.search.SearchViewModel<?> r1 = r0.f48957j
                r2 = 0
                if (r1 == 0) goto L1d
                java.lang.Boolean r1 = r1.getShowSearchKeyboardAutomatically()
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                goto L1e
            L1d:
                r1 = r2
            L1e:
                if (r1 == 0) goto L30
                com.apple.android.music.search.SearchViewModel<?> r1 = r0.f48957j
                if (r1 == 0) goto L29
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                r1.setShowSearchKeyboardAutomatically(r3)
            L29:
                com.apple.android.music.common.views.CustomSearchView r1 = r0.f48950b
                if (r1 == 0) goto L30
                r1.setIconified(r2)
            L30:
                com.apple.android.music.common.views.CustomSearchView r0 = r0.f48950b
                if (r0 == 0) goto L37
                r0.setIconifiedByDefault(r2)
            L37:
                return
        }
    }

    public SearchActivityBaseFragment() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment$a r0 = new com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment$a
            r0.<init>(r1)
            r1.l = r0
            return
    }

    public static Kh.i r1(com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r23, com.apple.android.music.search.f.a r24) {
            r0 = r23
            r1 = r24
            java.lang.String r2 = "searchViewQueryTextEvent"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = r1.f48836a
            kotlin.jvm.internal.l.d(r2)
            java.lang.CharSequence r3 = Gj.A.k0(r2)
            java.lang.String r6 = r3.toString()
            com.apple.android.music.search.SearchViewModel<?> r3 = r0.f48957j
            if (r3 == 0) goto L1d
            r3.setCurrentQueryTerm(r6)
        L1d:
            androidx.viewpager2.widget.ViewPager2 r3 = r0.v1()
            r4 = 0
            java.lang.String r11 = "intent_key_fragments_to_pop"
            if (r3 != 0) goto L76
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 != 0) goto L76
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r1 = new com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment
            r1.<init>()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "intent_key_library_add_music"
            boolean r5 = r0.isAddMusicMode()
            r2.putBoolean(r3, r5)
            java.lang.String r3 = "intent_key_playlist_track_count"
            int r5 = r0.f48954f
            r2.putInt(r3, r5)
            int r3 = r0.numOfFragmentsToPop
            r2.putInt(r11, r3)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r0, r2)
            r1.setArguments(r2)
            androidx.fragment.app.G r2 = r0.getChildFragmentManager()
            boolean r2 = r2.Q()
            if (r2 == 0) goto L5c
            goto L73
        L5c:
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            r0.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r0)
            r0 = 2131362814(0x7f0a03fe, float:1.834542E38)
            java.lang.String r3 = "SEARCH_VIEW_PAGER_FRAGMENT_TAG"
            r2.e(r0, r1, r3)
            r2.h(r4)
        L73:
            Kh.i r0 = Kh.i.f11080a
            return r0
        L76:
            r12 = 0
            r13 = 1
            boolean r1 = r1.f48837b
            if (r1 != 0) goto L8d
            com.apple.android.music.search.SearchViewModel<?> r5 = r0.f48957j
            if (r5 == 0) goto L85
            java.lang.String r5 = r5.getQueryTerm()
            goto L86
        L85:
            r5 = r12
        L86:
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L8d
            r4 = r13
        L8d:
            if (r4 != 0) goto Lee
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto Lee
            java.lang.String r1 = r0.f48958k
            if (r1 == 0) goto Le8
            boolean r1 = Gj.A.Q(r1)
            if (r1 == 0) goto La0
            goto Le8
        La0:
            java.lang.String r1 = r0.f48958k
            if (r1 == 0) goto Lad
            int r1 = r1.length()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto Lae
        Lad:
            r1 = r12
        Lae:
            kotlin.jvm.internal.l.d(r1)
            int r1 = r1.intValue()
            if (r1 <= r13) goto Le8
            androidx.viewpager2.widget.ViewPager2 r1 = r0.v1()
            java.lang.String r2 = "clearText"
            if (r1 == 0) goto Ld7
            int r1 = r1.getCurrentItem()
            if (r1 != 0) goto Ld7
            com.apple.android.music.search.fragments.viewpager.b r1 = r0.t1()
            if (r1 == 0) goto Le8
            android.content.Context r1 = r1.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.metrics.b.v(r1, r3, r4, r2, r12)
            goto Le8
        Ld7:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r0.s1()
            if (r1 == 0) goto Le8
            android.content.Context r1 = r1.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.metrics.b.v(r1, r3, r4, r2, r12)
        Le8:
            r0.w1()
            Kh.i r0 = Kh.i.f11080a
            return r0
        Lee:
            r0.f48958k = r6
            if (r1 != 0) goto L181
            boolean r1 = r0.f48953e
            if (r1 != 0) goto L181
            if (r4 == 0) goto Lfa
            goto L181
        Lfa:
            java.util.Objects.toString(r3)
            if (r3 != 0) goto L102
            Kh.i r0 = Kh.i.f11080a
            return r0
        L102:
            r3.getCurrentItem()
            int r1 = r3.getCurrentItem()
            if (r1 != 0) goto L13a
            com.apple.android.music.search.fragments.viewpager.b r1 = r0.t1()
            java.util.Objects.toString(r1)
            com.apple.android.music.search.fragments.viewpager.b r1 = r0.t1()
            if (r1 == 0) goto L11a
            r1.f48986g0 = r13
        L11a:
            com.apple.android.music.search.fragments.viewpager.b r1 = r0.t1()
            if (r1 == 0) goto L12f
            android.view.View r2 = r1.getView()
            if (r2 == 0) goto L12f
            J4.Q1 r3 = new J4.Q1
            r4 = 1
            r3.<init>(r1, r6, r4)
            r2.post(r3)
        L12f:
            com.apple.android.music.search.fragments.viewpager.b r0 = r0.t1()
            if (r0 == 0) goto L267
            r0.K1(r6)
            goto L267
        L13a:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r0.s1()
            java.util.Objects.toString(r1)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r0.s1()
            if (r1 == 0) goto L149
            r1.f48888h0 = r13
        L149:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r4 = r0.s1()
            if (r4 == 0) goto L15a
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r7 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.input
            java.lang.String r5 = "Search"
            r8 = 0
            r9 = 0
            java.lang.String r10 = "keyboard"
            com.apple.android.music.metrics.b.J(r4, r5, r6, r7, r8, r9, r10)
        L15a:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r0.s1()
            if (r1 == 0) goto L163
            r1.K1(r6)
        L163:
            boolean r1 = r0.isAddMusicMode()
            if (r1 == 0) goto L17e
            J9.a r1 = r0.getPlaylistSession()
            if (r1 == 0) goto L17e
            com.apple.android.music.search.fragments.viewpager.b r0 = r0.t1()
            if (r0 == 0) goto L17e
            Ga.e r0 = r0.f2836U
            if (r0 == 0) goto L17e
            java.util.BitSet r0 = r0.f5242U
            r0.clear()
        L17e:
            Kh.i r0 = Kh.i.f11080a
            return r0
        L181:
            com.apple.android.music.search.SearchViewModel<?> r1 = r0.f48957j
            if (r1 == 0) goto L188
            r1.setNewSearchTerm(r6)
        L188:
            if (r3 == 0) goto L199
            int r1 = r3.getCurrentItem()
            if (r1 != r13) goto L199
            boolean r1 = F9.o.t()
            if (r1 != 0) goto L199
            Kh.i r0 = Kh.i.f11080a
            return r0
        L199:
            if (r3 == 0) goto L1b0
            int r1 = r3.getCurrentItem()
            if (r1 != 0) goto L1b0
            boolean r1 = r0.canLoadContent()
            if (r1 == 0) goto L1ad
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            if (r1 != 0) goto L1b0
        L1ad:
            Kh.i r0 = Kh.i.f11080a
            return r0
        L1b0:
            androidx.viewpager2.widget.ViewPager2 r1 = r0.v1()
            if (r1 == 0) goto L1da
            int r1 = r1.getCurrentItem()
            if (r1 != 0) goto L1da
            com.apple.android.music.search.fragments.viewpager.b r1 = r0.t1()
            if (r1 == 0) goto L1f7
            android.content.Context r14 = r1.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT
            r21 = 0
            java.lang.String r22 = "keyboard"
            java.lang.String r17 = "search"
            r18 = 0
            r19 = 0
            r20 = 0
            com.apple.android.music.metrics.b.u(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto L1f7
        L1da:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r0.s1()
            if (r1 == 0) goto L1f7
            android.content.Context r14 = r1.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT
            r21 = 0
            java.lang.String r22 = "keyboard"
            java.lang.String r17 = "search"
            r18 = 0
            r19 = 0
            r20 = 0
            com.apple.android.music.metrics.b.u(r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L1f7:
            androidx.viewpager2.widget.ViewPager2 r1 = r0.v1()
            if (r1 == 0) goto L219
            int r1 = r1.getCurrentItem()
            if (r1 != 0) goto L219
            com.apple.android.music.search.fragments.viewpager.b r1 = r0.t1()
            if (r1 == 0) goto L22a
            android.content.Context r4 = r1.getContext()
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r7 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.submit
            r9 = 0
            java.lang.String r10 = "keyboard"
            java.lang.String r5 = "Search"
            r8 = 0
            com.apple.android.music.metrics.b.J(r4, r5, r6, r7, r8, r9, r10)
            goto L22a
        L219:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r4 = r0.s1()
            if (r4 == 0) goto L22a
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r7 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.submit
            r9 = 0
            java.lang.String r10 = "keyboard"
            java.lang.String r5 = "Search"
            r8 = 0
            com.apple.android.music.metrics.b.J(r4, r5, r6, r7, r8, r9, r10)
        L22a:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            if (r3 == 0) goto L239
            int r2 = r3.getCurrentItem()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
        L239:
            kotlin.jvm.internal.l.d(r12)
            int r2 = r12.intValue()
            java.lang.String r3 = "source_selected_tab_search"
            r1.putInt(r3, r2)
            int r2 = r0.numOfFragmentsToPop
            int r2 = r2 + r13
            r1.putInt(r11, r2)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r0, r1)
            com.apple.android.music.common.views.CustomSearchView r2 = r0.f48950b
            if (r2 == 0) goto L255
            r2.clearFocus()
        L255:
            O4.w r14 = E1.M.g(r0)
            r15 = 2131364167(0x7f0a0947, float:1.8348163E38)
            r19 = 12
            r17 = 0
            r18 = 0
            r16 = r1
            M9.p.p(r14, r15, r16, r17, r18, r19)
        L267:
            Kh.i r0 = Kh.i.f11080a
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
            r0 = this;
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f48950b
            if (r0 == 0) goto L7
            r0.clearFocus()
        L7:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean logPageEvent(java.lang.String r1) {
            r0 = this;
            r1 = 1
            r0.setPageReadyForMetric(r1)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto Le
            r0.getCurrentItem()
        Le:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 != 0) goto L15
            goto L3c
        L15:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto L2f
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L2f
            com.apple.android.music.search.fragments.viewpager.b r1 = r1.t1()
            if (r1 == 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1 = r1.f48987h0
            if (r1 == 0) goto L3c
            r1.onAddToLibrarySuccessMLEvent(r2)
            return
        L2f:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r1.s1()
            if (r1 == 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1 = r1.f48889i0
            if (r1 == 0) goto L3c
            r1.onAddToLibrarySuccessMLEvent(r2)
        L3c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r5) {
            r4 = this;
            super.onCreate(r5)
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L17
            java.lang.String r2 = "orientation_change"
            boolean r2 = r5.getBoolean(r2, r0)
            r4.f48951c = r2
            java.lang.String r2 = "previous_search_query"
            java.lang.CharSequence r5 = r5.getCharSequence(r2, r1)
            r4.f48952d = r5
        L17:
            androidx.fragment.app.t r5 = r4.getActivity()
            if (r5 == 0) goto L53
            ic.b r1 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r4.metricsPageRenderEvent
            r1.<init>(r2)
            androidx.lifecycle.f0 r2 = r5.getViewModelStore()
            s3.a r5 = r5.getDefaultViewModelCreationExtras()
            u3.d r3 = new u3.d
            r3.<init>(r2, r1, r5)
            java.lang.Class<com.apple.android.music.search.SearchViewModel> r5 = com.apple.android.music.search.SearchViewModel.class
            vi.d r5 = p287ni.a.k(r5)
            java.lang.String r1 = r5.h()
            if (r1 == 0) goto L4b
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r5 = r3.a(r1, r5)
            r1 = r5
            com.apple.android.music.search.SearchViewModel r1 = (com.apple.android.music.search.SearchViewModel) r1
            goto L53
        L4b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r5)
            throw r4
        L53:
            r4.f48957j = r1
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L71
            boolean r1 = r4.isAddMusicMode()
            if (r1 == 0) goto L71
            java.lang.String r1 = "intent_key_playlist_track_count"
            int r1 = r5.getInt(r1, r0)
            r4.f48954f = r1
            java.lang.String r1 = "intent_key_fragments_to_pop"
            int r5 = r5.getInt(r1, r0)
            r4.numOfFragmentsToPop = r5
        L71:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) {
            r7 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r8, r0)
            super.onCreateView(r8, r9, r10)
            java.lang.String r10 = "search"
            r7.setPlayActivityFeatureName(r10)
            q8.W2 r10 = androidx.databinding.g.f30585b
            r0 = 2131558977(0x7f0d0241, float:1.8743285E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r8 = androidx.databinding.g.d(r8, r0, r9, r1, r10)
            q8.w4 r8 = (p338q8.AbstractC6175w4) r8
            r7.f48949a = r8
            r9 = 0
            if (r8 == 0) goto L21
            android.view.View r8 = r8.f30564d
            goto L22
        L21:
            r8 = r9
        L22:
            android.os.Bundle r10 = r7.getArguments()
            if (r10 == 0) goto L3e
            boolean r0 = r7.isAddMusicMode()
            if (r0 == 0) goto L3e
            java.lang.String r0 = "intent_key_playlist_track_count"
            int r0 = r10.getInt(r0, r1)
            r7.f48954f = r0
            java.lang.String r0 = "intent_key_fragments_to_pop"
            int r10 = r10.getInt(r0, r1)
            r7.numOfFragmentsToPop = r10
        L3e:
            q8.w4 r10 = r7.f48949a
            r0 = 1
            if (r10 == 0) goto Lbd
            androidx.lifecycle.C r2 = r7.getViewLifecycleOwner()
            r10.g0(r2)
            com.apple.android.music.common.MainActivityViewModel r2 = r7.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveStatusBarHeight()
            r10.q0(r2)
            boolean r2 = r7.isAddMusicMode()
            r10.p0(r2)
            q8.lc r2 = r10.f73738Y
            android.widget.ImageButton r3 = r2.f72906X
            java.lang.String r4 = "btnBack"
            kotlin.jvm.internal.l.f(r3, r4)
            r3.setVisibility(r1)
            com.apple.android.music.search.fragments.viewpager.k r4 = new com.apple.android.music.search.fragments.viewpager.k
            r5 = 0
            r4.<init>(r7, r5)
            r3.setOnClickListener(r4)
            android.os.Bundle r4 = r7.getArguments()
            if (r4 == 0) goto Lbd
            boolean r4 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r4)
            if (r4 != r0) goto Lbd
            android.content.res.Resources r4 = r7.getResources()
            r5 = 2131166503(0x7f070527, float:1.7947253E38)
            float r4 = r4.getDimension(r5)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r10.o0(r4)
            android.widget.RelativeLayout r10 = r2.f72909a0
            java.lang.String r4 = "landingFragmentSearchView"
            kotlin.jvm.internal.l.f(r10, r4)
            int r4 = r10.getPaddingLeft()
            int r5 = r10.getPaddingRight()
            int r6 = r10.getPaddingBottom()
            r10.setPadding(r4, r1, r5, r6)
            r10 = 8
            r3.setVisibility(r10)
            android.widget.ImageButton r2 = r2.f72907Y
            java.lang.String r3 = "btnCheck"
            kotlin.jvm.internal.l.f(r2, r3)
            r2.setVisibility(r10)
            com.apple.android.music.search.fragments.viewpager.l r10 = new com.apple.android.music.search.fragments.viewpager.l
            r3 = 0
            r10.<init>(r7, r3)
            r2.setOnClickListener(r10)
        Lbd:
            android.os.Bundle r10 = r7.getArguments()
            if (r10 == 0) goto Lc8
            java.lang.String r2 = "search_add_playlist_song"
            r10.getBoolean(r2, r1)
        Lc8:
            java.lang.String r2 = "SEARCH_TERM"
            if (r10 == 0) goto Ld1
            java.lang.String r3 = r10.getString(r2)
            goto Ld2
        Ld1:
            r3 = r9
        Ld2:
            if (r3 == 0) goto Ld9
            java.lang.String r10 = r10.getString(r2)
            goto Lda
        Ld9:
            r10 = r9
        Lda:
            q8.w4 r2 = r7.f48949a
            if (r2 == 0) goto Le5
            q8.lc r2 = r2.f73738Y
            if (r2 == 0) goto Le5
            com.apple.android.music.common.views.CustomSearchView r2 = r2.f72911c0
            goto Le6
        Le5:
            r2 = r9
        Le6:
            r7.f48950b = r2
            if (r2 == 0) goto Lf3
            D9.o r3 = new D9.o
            r4 = 4
            r3.<init>(r7, r4)
            r2.setOnCloseListener(r3)
        Lf3:
            com.apple.android.music.common.views.CustomSearchView r2 = r7.f48950b
            if (r2 == 0) goto L100
            r9 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r9 = r2.findViewById(r9)
            android.widget.EditText r9 = (android.widget.EditText) r9
        L100:
            if (r9 == 0) goto L109
            r2 = 2
            r9.setTextDirection(r2)
            r9.setTextAlignment(r2)
        L109:
            if (r10 == 0) goto L122
            java.lang.CharSequence r9 = Gj.A.k0(r10)
            java.lang.String r9 = r9.toString()
            int r9 = r9.length()
            if (r9 != 0) goto L11a
            goto L122
        L11a:
            com.apple.android.music.common.views.CustomSearchView r9 = r7.f48950b
            if (r9 == 0) goto L129
            r9.s(r10, r1)
            goto L129
        L122:
            com.apple.android.music.common.views.CustomSearchView r9 = r7.f48950b
            if (r9 == 0) goto L129
            r9.clearFocus()
        L129:
            com.apple.android.music.common.views.CustomSearchView r9 = r7.f48950b
            if (r9 == 0) goto L136
            com.apple.android.music.search.fragments.viewpager.m r2 = new com.apple.android.music.search.fragments.viewpager.m
            r3 = 0
            r2.<init>(r7, r3)
            r9.setOnQueryTextFocusChangeListener(r2)
        L136:
            com.apple.android.music.storeapi.model.BagConfig r9 = H.C1151a.b()
            com.apple.android.music.common.views.CustomSearchView r2 = r7.f48950b
            if (r2 == 0) goto L154
            if (r9 == 0) goto L14a
            boolean r9 = r9.isSearchLyricsEnabled()
            if (r9 == 0) goto L14a
            r9 = 2132019424(0x7f1408e0, float:1.9677183E38)
            goto L14d
        L14a:
            r9 = 2132019407(0x7f1408cf, float:1.9677148E38)
        L14d:
            java.lang.String r9 = r7.getString(r9)
            r2.setQueryHint(r9)
        L154:
            r7.x1()
            if (r10 == 0) goto L162
            r7.f48953e = r0
            com.apple.android.music.common.views.CustomSearchView r9 = r7.f48950b
            if (r9 == 0) goto L162
            r9.s(r10, r0)
        L162:
            r7.setPageReadyForMetric(r0)
            boolean r9 = r7.f48951c
            if (r9 != 0) goto L173
            androidx.fragment.app.o r9 = r7.u1()
            if (r9 != 0) goto L1ce
            r7.w1()
            return r8
        L173:
            java.lang.CharSequence r9 = r7.f48952d
            if (r9 == 0) goto L1ce
            java.lang.String r9 = java.lang.String.valueOf(r9)
            int r10 = r9.length()
            int r10 = r10 - r0
            r2 = r1
            r3 = r2
        L182:
            if (r2 > r10) goto L1a7
            if (r3 != 0) goto L188
            r4 = r2
            goto L189
        L188:
            r4 = r10
        L189:
            char r4 = r9.charAt(r4)
            r5 = 32
            int r4 = kotlin.jvm.internal.l.h(r4, r5)
            if (r4 > 0) goto L197
            r4 = r0
            goto L198
        L197:
            r4 = r1
        L198:
            if (r3 != 0) goto L1a1
            if (r4 != 0) goto L19e
            r3 = r0
            goto L182
        L19e:
            int r2 = r2 + 1
            goto L182
        L1a1:
            if (r4 != 0) goto L1a4
            goto L1a7
        L1a4:
            int r10 = r10 + (-1)
            goto L182
        L1a7:
            int r10 = r10 + r0
            java.lang.CharSequence r10 = r9.subSequence(r2, r10)
            java.lang.String r10 = r10.toString()
            int r10 = r10.length()
            if (r10 != 0) goto L1be
            com.apple.android.music.common.views.CustomSearchView r10 = r7.f48950b
            if (r10 == 0) goto L1c5
            r10.clearFocus()
            goto L1c5
        L1be:
            com.apple.android.music.common.views.CustomSearchView r10 = r7.f48950b
            if (r10 == 0) goto L1c5
            r10.s(r9, r1)
        L1c5:
            r7.f48953e = r1
            com.apple.android.music.common.views.CustomSearchView r7 = r7.f48950b
            if (r7 == 0) goto L1ce
            r7.s(r9, r0)
        L1ce:
            return r8
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            r0 = 0
            r1.l = r0
            r1.f48957j = r0
            r1.f48958k = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r4 = this;
            com.apple.android.music.common.views.CustomSearchView r0 = r4.f48950b
            r1 = 0
            if (r0 == 0) goto L8
            r0.setOnQueryTextListener(r1)
        L8:
            com.apple.android.music.common.views.CustomSearchView r0 = r4.f48950b
            if (r0 == 0) goto Lf
            r0.setOnQueryTextFocusChangeListener(r1)
        Lf:
            com.apple.android.music.common.views.CustomSearchView r0 = r4.f48950b
            if (r0 == 0) goto L16
            r0.setOnCloseListener(r1)
        L16:
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment$a r0 = r4.l
            if (r0 == 0) goto L21
            com.apple.android.music.common.views.CustomSearchView r2 = r4.f48950b
            if (r2 == 0) goto L21
            r2.removeOnLayoutChangeListener(r0)
        L21:
            com.apple.android.music.common.views.CustomSearchView r0 = r4.f48950b
            if (r0 == 0) goto L2b
            java.lang.String r2 = ""
            r3 = 0
            r0.s(r2, r3)
        L2b:
            r4.f48950b = r1
            Hh.i r0 = r4.f48955g
            if (r0 == 0) goto L40
            boolean r0 = r0.e()
            if (r0 != 0) goto L40
            Hh.i r0 = r4.f48955g
            if (r0 == 0) goto L3e
            Eh.b.a(r0)
        L3e:
            r4.f48955g = r1
        L40:
            r4.f48952d = r1
            r4.f48949a = r1
            super.onDestroyView()
            return
    }

    public final void onEventMainThread(com.apple.android.music.events.ConnectedToNetworkEvent r9) {
            r8 = this;
            boolean r9 = r8.canLoadContent()
            if (r9 == 0) goto L30
            com.apple.android.music.storeapi.model.BagConfig r9 = H.C1151a.b()
            if (r9 != 0) goto L30
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r9.d()
            androidx.lifecycle.C r9 = r8.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r9, r1)
            androidx.lifecycle.x r1 = E.a.g(r9)
            com.apple.android.music.collection.mediaapi.fragment.m0 r2 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r9 = 3
            r2.<init>(r8, r9)
            r6 = 12
            r7 = 0
            r3 = 0
            r4 = 0
            com.apple.android.music.storeapi.stores.ConfigurationStore.awaitBagConfigWithTimeout$default(r0, r1, r2, r3, r4, r6, r7)
        L30:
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto Le
            r0.getCurrentItem()
        Le:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 != 0) goto L15
            goto L3c
        L15:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto L2f
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L2f
            com.apple.android.music.search.fragments.viewpager.b r1 = r1.t1()
            if (r1 == 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1 = r1.f48987h0
            if (r1 == 0) goto L3c
            r1.onRemoveFromLibraryFailedMLEvent(r2)
            return
        L2f:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r1.s1()
            if (r1 == 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1 = r1.f48889i0
            if (r1 == 0) goto L3c
            r1.onRemoveFromLibraryFailedMLEvent(r2)
        L3c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto Le
            r0.getCurrentItem()
        Le:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 != 0) goto L15
            goto L40
        L15:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto L2f
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L2f
            com.apple.android.music.search.fragments.viewpager.b r1 = r1.t1()
            if (r1 == 0) goto L40
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1 = r1.f48987h0
            if (r1 == 0) goto L40
            r1.onRemoveFromLibrarySuccessMLEvent(r2)
            return
        L2f:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r1.s1()
            if (r1 == 0) goto L40
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r1.J1()
            if (r1 == 0) goto L40
            z9.f r0 = p515z9.f.TOP_RESULTS
            r1.removeItemForSearchSection(r2, r0)
        L40:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto Le
            r0.getCurrentItem()
        Le:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 != 0) goto L15
            goto L3c
        L15:
            androidx.viewpager2.widget.ViewPager2 r0 = r1.v1()
            if (r0 == 0) goto L2f
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L2f
            com.apple.android.music.search.fragments.viewpager.b r1 = r1.t1()
            if (r1 == 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1 = r1.f48987h0
            if (r1 == 0) goto L3c
            r1.onRemoveOfflineAvailableSuccessMLEvent(r2)
            return
        L2f:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = r1.s1()
            if (r1 == 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1 = r1.f48889i0
            if (r1 == 0) goto L3c
            r1.onRemoveOfflineAvailableSuccessMLEvent(r2)
        L3c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            super.onResume()
            com.apple.android.music.search.SearchViewModel<?> r0 = r3.f48957j
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.Boolean r0 = r0.isSearchCloseButtonClicked()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L2b
            com.apple.android.music.search.SearchViewModel<?> r0 = r3.f48957j
            if (r0 == 0) goto L1f
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.setSearchCloseButtonClicked(r2)
        L1f:
            com.apple.android.music.common.views.CustomSearchView r0 = r3.f48950b
            if (r0 == 0) goto L28
            java.lang.String r2 = ""
            r0.s(r2, r1)
        L28:
            r3.w1()
        L2b:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f r3) {
            r2 = this;
            java.lang.String r0 = "svPlaylistSessionEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.toString()
            r3.toString()
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG
            com.apple.android.medialibrary.playlist.events.f$a r1 = r3.f37813a
            if (r1 != r0) goto L14
            super.onSVPlaylistSessionEvent(r3)
        L14:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            androidx.fragment.app.t r0 = r2.requireActivity()
            boolean r0 = r0.isChangingConfigurations()
            java.lang.String r1 = "orientation_change"
            r3.putBoolean(r1, r0)
            com.apple.android.music.common.views.CustomSearchView r2 = r2.f48950b
            if (r2 == 0) goto L22
            java.lang.CharSequence r2 = r2.getQuery()
            java.lang.String r0 = "previous_search_query"
            r3.putCharSequence(r0, r2)
        L22:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            lh.b r0 = p248lh.b.b()
            r1 = 0
            r0.j(r1, r2, r1)
            Hh.i r0 = r2.f48955g
            if (r0 == 0) goto L12
            Eh.b.a(r0)
        L12:
            r2.x1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            Hh.i r0 = r1.f48955g
            if (r0 == 0) goto L17
            boolean r0 = r0.e()
            if (r0 != 0) goto L17
            Hh.i r0 = r1.f48955g
            if (r0 == 0) goto L14
            Eh.b.a(r0)
        L14:
            r0 = 0
            r1.f48955g = r0
        L17:
            lh.b r0 = p248lh.b.b()
            r0.l(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.common.views.CustomSearchView r2 = r1.f48950b
            if (r2 == 0) goto L11
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment$a r1 = r1.l
            r2.addOnLayoutChangeListener(r1)
        L11:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int r1) {
            r0 = this;
            androidx.viewpager2.widget.ViewPager2 r1 = r0.v1()
            if (r1 == 0) goto L10
            int r1 = r1.getCurrentItem()
            if (r1 != 0) goto L10
            r0.t1()
            return
        L10:
            r0.s1()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r2 = this;
            com.apple.android.music.common.views.CustomSearchView r2 = r2.f48950b
            if (r2 == 0) goto L10
            java.lang.CharSequence r0 = r2.getQuery()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1 = 1
            r2.s(r0, r1)
        L10:
            return
    }

    public final com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment s1() {
            r2 = this;
            androidx.fragment.app.o r0 = r2.u1()
            r1 = 0
            if (r0 == 0) goto L20
            androidx.fragment.app.o r2 = r2.u1()
            if (r2 == 0) goto L1a
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            if (r2 == 0) goto L1a
            java.lang.String r0 = "f1"
            androidx.fragment.app.o r2 = r2.E(r0)
            goto L1b
        L1a:
            r2 = r1
        L1b:
            if (r2 == 0) goto L20
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r2
            return r2
        L20:
            return r1
    }

    public final com.apple.android.music.search.fragments.viewpager.C4063b t1() {
            r2 = this;
            androidx.fragment.app.o r0 = r2.u1()
            r1 = 0
            if (r0 == 0) goto L20
            androidx.fragment.app.o r2 = r2.u1()
            if (r2 == 0) goto L1a
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            if (r2 == 0) goto L1a
            java.lang.String r0 = "f0"
            androidx.fragment.app.o r2 = r2.E(r0)
            goto L1b
        L1a:
            r2 = r1
        L1b:
            if (r2 == 0) goto L20
            com.apple.android.music.search.fragments.viewpager.b r2 = (com.apple.android.music.search.fragments.viewpager.C4063b) r2
            return r2
        L20:
            return r1
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o u1() {
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L11
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            java.lang.String r0 = "SEARCH_VIEW_PAGER_FRAGMENT_TAG"
            androidx.fragment.app.o r1 = r1.E(r0)
            return r1
        L11:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
            r1 = this;
            android.util.DisplayMetrics r1 = com.apple.android.music.utils.f1.g()
            int r1 = r1.widthPixels
            float r1 = (float) r1
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            float r1 = com.apple.android.music.utils.f1.c(r1, r0)
            r0 = 1143930880(0x442f0000, float:700.0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L19
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
    }

    public final androidx.viewpager2.widget.ViewPager2 v1() {
            r2 = this;
            boolean r0 = r2.isAdded()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.fragment.app.o r2 = r2.u1()
            if (r2 == 0) goto L13
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r2 = (com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment) r2
            androidx.viewpager2.widget.ViewPager2 r2 = r2.f48978f0
            return r2
        L13:
            return r1
    }

    public final void w1() {
            r7 = this;
            boolean r0 = r7.isAdded()
            java.lang.String r1 = "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG"
            if (r0 == 0) goto L11
            androidx.fragment.app.G r0 = r7.getChildFragmentManager()
            androidx.fragment.app.o r0 = r0.E(r1)
            goto L12
        L11:
            r0 = 0
        L12:
            com.apple.android.music.search2.RecentlySearchedFragment r0 = (com.apple.android.music.search2.RecentlySearchedFragment) r0
            androidx.fragment.app.o r2 = r7.u1()
            if (r2 == 0) goto L2c
            androidx.fragment.app.G r3 = r7.getChildFragmentManager()
            r3.getClass()
            androidx.fragment.app.a r4 = new androidx.fragment.app.a
            r4.<init>(r3)
            r4.m(r2)
            r4.j()
        L2c:
            r2 = 2131362814(0x7f0a03fe, float:1.834542E38)
            if (r0 == 0) goto L44
            androidx.fragment.app.G r7 = r7.getChildFragmentManager()
            r7.getClass()
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r7)
            r3.e(r2, r0, r1)
            r3.j()
            return
        L44:
            com.apple.android.music.search2.RecentlySearchedFragment r0 = new com.apple.android.music.search2.RecentlySearchedFragment
            r0.<init>()
            boolean r3 = r7.isAddMusicMode()
            r4 = 1
            if (r3 == 0) goto L67
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r7, r3)
            java.lang.String r5 = "intent_key_library_add_music"
            r3.putBoolean(r5, r4)
            java.lang.String r5 = "intent_key_playlist_track_count"
            int r6 = r7.f48954f
            r3.putInt(r5, r6)
            r0.setArguments(r3)
        L67:
            androidx.fragment.app.G r7 = r7.getChildFragmentManager()
            r7.getClass()
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r7)
            r3.d(r2, r0, r1, r4)
            r3.j()
            return
    }

    public final void x1() {
            r3 = this;
            com.apple.android.music.common.views.CustomSearchView r0 = r3.f48950b
            Xh.b r0 = com.apple.android.music.search.f.a(r0)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            Kh.r r0 = r0.n()
            zh.l r1 = p502yh.a.a()
            Kh.p r0 = r0.i(r1)
            C2.g r1 = new C2.g
            r1.<init>(r3)
            zh.i r0 = r0.m(r1)
            C2.h r1 = new C2.h
            r1.<init>(r3)
            r0.getClass()
            Kh.q r2 = new Kh.q
            r2.<init>(r0, r1)
            Fh.a$e r0 = Fh.a.f4431d
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r0 = r2.j(r0, r1)
            r3.f48955g = r0
            return
    }
}
