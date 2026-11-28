package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3273d implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f39103b;

    public /* synthetic */ C3273d(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f39102a = r2
            r0.f39103b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r7) {
            r6 = this;
            r0 = 5
            r1 = 1
            r2 = 0
            com.apple.android.music.common.BaseActivityFragment r3 = r6.f39103b
            int r6 = r6.f39102a
            switch(r6) {
                case 0: goto Lf3;
                case 1: goto La3;
                case 2: goto L93;
                default: goto La;
            }
        La:
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            com.apple.android.music.search.d r6 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            if (r7 != 0) goto L12
            goto L92
        L12:
            com.apple.android.music.common.U0 r6 = r7.f40702a
            if (r6 != 0) goto L18
            r6 = -1
            goto L20
        L18:
            int[] r4 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.a.f48848a
            int r6 = r6.ordinal()
            r6 = r4[r6]
        L20:
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r3 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r3
            if (r6 == r1) goto L5b
            r4 = 2
            if (r6 == r4) goto L3e
            r4 = 3
            if (r6 == r4) goto L3e
            r7 = 4
            if (r6 == r7) goto L37
            if (r6 == r0) goto L30
            goto L92
        L30:
            r3.showLoader(r2)
            r3.showResponseErrorPage(r1)
            goto L92
        L37:
            r3.showLoader(r2)
            r3.showNetworkErrorPage()
            goto L92
        L3e:
            r3.showLoader(r2)
            r3.removeErrorPage()
            com.apple.android.music.search2.SearchLandingEpoxyController r6 = r3.v1()
            com.apple.android.music.search2.SearchLandingViewModel r0 = r3.t1()
            java.util.Map r0 = r0.getIdsToRecommendationId()
            T r7 = r7.f40704c
            r6.setData(r7, r0)
            java.lang.String r6 = r3.pageUrl
            r3.onPageContentReady(r6)
            goto L92
        L5b:
            java.lang.Throwable r6 = r7.f40703b
            if (r6 == 0) goto L8f
            java.lang.String r6 = r6.getMessage()
            java.lang.String r7 = "force_show_loader"
            boolean r7 = kotlin.jvm.internal.l.c(r6, r7)
            if (r7 == 0) goto L83
            r3.f48838a = r1
            com.apple.android.music.common.views.Loader r6 = r3.getLoader()
            android.content.Context r7 = r3.requireContext()
            r0 = 2131099712(0x7f060040, float:1.7811785E38)
            int r7 = r7.getColor(r0)
            r6.setBackgroundColor(r7)
            r3.showLoader(r1)
            goto L92
        L83:
            java.lang.String r7 = "hide_loader_dont_refresh_data"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L92
            r3.showLoader(r2)
            goto L92
        L8f:
            r3.showLoader(r1)
        L92:
            return
        L93:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r3 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r3
            boolean r6 = r3.isFragmentFinishing()
            if (r6 != 0) goto La2
            r3.invalidateOptionsMenu()
        La2:
            return
        La3:
            java.util.List r7 = (java.util.List) r7
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            r6 = r7
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto Lf2
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto Lb3
            goto Lf2
        Lb3:
            int r6 = r7.size()
            r4 = 0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r3
            java.lang.String r5 = "playlistPageController"
            if (r6 <= r0) goto Ld4
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6 = r3.f38940g
            if (r6 == 0) goto Ld0
            java.util.List r7 = r7.subList(r2, r0)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r7 = p042bi.v.M0(r7)
            r6.setSuggestedItems$app_fuseRelease(r7)
            goto Le2
        Ld0:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        Ld4:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6 = r3.f38940g
            if (r6 == 0) goto Lee
            r6.setSuggestedItems$app_fuseRelease(r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r3.B1()
            r6.getUserPlaylistSuggestions(r1, r2)
        Le2:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6 = r3.f38940g
            if (r6 == 0) goto Lea
            r6.requestModelBuild()
            goto Lf2
        Lea:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        Lee:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        Lf2:
            return
        Lf3:
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r3
            java.util.List r7 = (java.util.List) r7
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.w1(r3, r7)
            return
    }
}
