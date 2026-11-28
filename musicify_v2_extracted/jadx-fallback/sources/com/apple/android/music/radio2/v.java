package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f48227b;

    public /* synthetic */ v(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f48226a = r2
            r0.f48227b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r6) {
            r5 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r5.f48227b
            int r5 = r5.f48226a
            switch(r5) {
                case 0: goto L256;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            int r5 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
            java.lang.String r5 = "viewModelResult"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment) r0
            z9.f r5 = r0.f48908g0
            java.util.Objects.toString(r5)
            z9.f r5 = r0.f48908g0
            androidx.recyclerview.widget.RecyclerView r1 = r0.f2835T
            if (r1 == 0) goto L20
            r1.getVisibility()
        L20:
            java.util.Objects.toString(r5)
            com.apple.android.music.common.U0 r5 = r6.f40702a
            if (r5 != 0) goto L29
            r5 = -1
            goto L31
        L29:
            int[] r1 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.b.f48917a
            int r5 = r5.ordinal()
            r5 = r1[r5]
        L31:
            r1 = 1
            if (r5 == r1) goto L246
            T r6 = r6.f40704c
            r2 = 2
            r3 = 0
            if (r5 == r2) goto L20f
            r2 = 3
            if (r5 == r2) goto L47
            r6 = 4
            if (r5 == r6) goto L42
            goto L255
        L42:
            r0.C1()
            goto L255
        L47:
            r0.C1()
            com.apple.android.music.search.Search2PageResultsViewModel$d r6 = (com.apple.android.music.search.Search2PageResultsViewModel.d) r6
            if (r6 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r5 = r6.f48812a
            if (r5 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r5.getSearchResultsResponse()
            goto L58
        L57:
            r5 = r3
        L58:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r0.J1(r5)
            r2 = 0
            if (r5 != 0) goto L17f
            z9.f r5 = r0.f48908g0
            java.util.Objects.toString(r5)
            z9.f r5 = r0.f48908g0
            z9.f r4 = p515z9.f.PLAYLISTS
            if (r5 != r4) goto Lef
            if (r6 == 0) goto L7b
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r5 = r6.f48812a
            if (r5 == 0) goto L7b
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r5.getSharedPlaylist()
            if (r5 == 0) goto L7b
            java.util.List r5 = r5.getData()
            goto L7c
        L7b:
            r5 = r3
        L7c:
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto Le8
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L87
            goto Le8
        L87:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L93
            boolean r5 = r5.hasResults()
            if (r5 != r1) goto L93
            goto L255
        L93:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L9f
            boolean r5 = r5.isSocialItemsAdded()
            if (r5 != r1) goto L9f
            goto L255
        L9f:
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.E1(r5)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto Lab
            r5.setFirstLoad(r2)
        Lab:
            com.apple.android.music.search.Search2PageResultsViewModel r5 = r0.K1()
            if (r5 == 0) goto Lbe
            androidx.lifecycle.MutableLiveData r5 = r5.getSearchResultsPageLiveData()
            if (r5 == 0) goto Lbe
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            goto Lbf
        Lbe:
            r5 = r3
        Lbf:
            if (r5 == 0) goto Lca
            T r5 = r5.f40704c
            com.apple.android.music.search.Search2PageResultsViewModel$d r5 = (com.apple.android.music.search.Search2PageResultsViewModel.d) r5
            if (r5 == 0) goto Lca
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r5 = r5.f48812a
            goto Lcb
        Lca:
            r5 = r3
        Lcb:
            if (r5 == 0) goto Ld1
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r5.getSharedPlaylist()
        Ld1:
            if (r3 == 0) goto Ldc
            java.util.List r5 = r3.getData()
            if (r5 == 0) goto Ldc
            r5.size()
        Ldc:
            java.util.Objects.toString(r3)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L255
            r5.addSocialItems(r3)
            goto L255
        Le8:
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.F1(r5)
            goto L255
        Lef:
            z9.f r4 = p515z9.f.TOP_RESULTS
            if (r5 != r4) goto L178
            if (r6 == 0) goto L104
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r5 = r6.f48812a
            if (r5 == 0) goto L104
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r5.getSharedTop()
            if (r5 == 0) goto L104
            java.util.List r5 = r5.getData()
            goto L105
        L104:
            r5 = r3
        L105:
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L171
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L110
            goto L171
        L110:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L11c
            boolean r5 = r5.hasResults()
            if (r5 != r1) goto L11c
            goto L255
        L11c:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L128
            boolean r5 = r5.isSocialItemsAdded()
            if (r5 != r1) goto L128
            goto L255
        L128:
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.E1(r5)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L134
            r5.setFirstLoad(r2)
        L134:
            com.apple.android.music.search.Search2PageResultsViewModel r5 = r0.K1()
            if (r5 == 0) goto L147
            androidx.lifecycle.MutableLiveData r5 = r5.getSearchResultsPageLiveData()
            if (r5 == 0) goto L147
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            goto L148
        L147:
            r5 = r3
        L148:
            if (r5 == 0) goto L153
            T r5 = r5.f40704c
            com.apple.android.music.search.Search2PageResultsViewModel$d r5 = (com.apple.android.music.search.Search2PageResultsViewModel.d) r5
            if (r5 == 0) goto L153
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r5 = r5.f48812a
            goto L154
        L153:
            r5 = r3
        L154:
            if (r5 == 0) goto L15a
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r5.getSharedTop()
        L15a:
            if (r3 == 0) goto L165
            java.util.List r5 = r3.getData()
            if (r5 == 0) goto L165
            r5.size()
        L165:
            java.util.Objects.toString(r3)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L255
            r5.addSocialItems(r3)
            goto L255
        L171:
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.F1(r5)
            goto L255
        L178:
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.F1(r5)
            goto L255
        L17f:
            java.util.List r6 = r5.getData()
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L204
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L18f
            goto L204
        L18f:
            com.apple.android.music.search.Search2PageResultsViewModel r6 = r0.K1()
            if (r6 == 0) goto L199
            java.lang.String r3 = r6.getLastHintSearchTerm()
        L199:
            r0.f2837V = r3
            z9.f r6 = r0.f48908g0
            java.util.List r3 = r5.getData()
            if (r3 == 0) goto L1a6
            r3.size()
        L1a6:
            java.util.Objects.toString(r6)
            Da.a$a r6 = Da.a.EnumC0030a.STORE
            r0.E1(r6)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r0.f48910i0
            if (r6 == 0) goto L1b5
            r6.isFirstLoad()
        L1b5:
            com.apple.android.music.search.Search2PageResultsViewModel r6 = r0.K1()
            if (r6 == 0) goto L1c4
            z9.f r3 = r0.f48908g0
            boolean r6 = r6.isSearchSectionFetched(r3)
            if (r6 != r1) goto L1c4
            goto L1c8
        L1c4:
            boolean r6 = r0.f48911j0
            if (r6 == 0) goto L1f3
        L1c8:
            z9.f r6 = r0.f48908g0
            java.util.Objects.toString(r6)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r0.f48910i0
            if (r6 == 0) goto L1d6
            java.lang.String r1 = r0.f2837V
            r6.setCurrentSearchingTerm(r1)
        L1d6:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r0.f48910i0
            if (r6 == 0) goto L1e2
            com.apple.android.music.search.fragments.viewpager.f r1 = new com.apple.android.music.search.fragments.viewpager.f
            r1.<init>(r0)
            r6.addModelBuildListener(r1)
        L1e2:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r0.f48910i0
            if (r6 == 0) goto L1eb
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
            r6.setData(r5, r1)
        L1eb:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L255
            r5.setFirstLoad(r2)
            goto L255
        L1f3:
            z9.f r6 = r0.f48908g0
            java.util.Objects.toString(r6)
            com.apple.android.music.search.Search2PageResultsViewModel r6 = r0.K1()
            if (r6 == 0) goto L255
            z9.f r0 = r0.f48908g0
            r6.fetchEntities(r5, r0)
            goto L255
        L204:
            z9.f r5 = r0.f48908g0
            java.util.Objects.toString(r5)
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.F1(r5)
            goto L255
        L20f:
            com.apple.android.music.search.Search2PageResultsViewModel$d r6 = (com.apple.android.music.search.Search2PageResultsViewModel.d) r6
            if (r6 == 0) goto L21b
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r5 = r6.f48812a
            if (r5 == 0) goto L21b
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3 = r5.getSearchResultsResponse()
        L21b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r0.J1(r3)
            if (r5 != 0) goto L227
            z9.f r5 = r0.f48908g0
            java.util.Objects.toString(r5)
            goto L255
        L227:
            java.util.List r6 = r5.getData()
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L240
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L236
            goto L240
        L236:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r0.f48910i0
            if (r6 == 0) goto L255
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
            r6.setData(r5, r0)
            goto L255
        L240:
            z9.f r5 = r0.f48908g0
            java.util.Objects.toString(r5)
            goto L255
        L246:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r5 = r0.f48910i0
            if (r5 == 0) goto L255
            boolean r5 = r5.isFirstLoad()
            if (r5 != r1) goto L255
            Da.a$a r5 = Da.a.EnumC0030a.STORE
            r0.H1(r5)
        L255:
            return
        L256:
            com.apple.android.music.radio2.w r0 = (com.apple.android.music.radio2.w) r0
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            com.apple.android.music.radio2.w.w1(r0, r6)
            return
    }
}
