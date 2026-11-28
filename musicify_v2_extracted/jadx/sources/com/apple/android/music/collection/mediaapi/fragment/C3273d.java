package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3273d implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f39103b;

    public /* synthetic */ C3273d(BaseActivityFragment baseActivityFragment, int i10) {
        this.f39102a = i10;
        this.f39103b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f39103b;
        switch (this.f39102a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$6((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                return;
            case 1:
                List<? extends MediaEntity> list = (List) obj;
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                List<? extends MediaEntity> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                if (list.size() > 5) {
                    PlaylistPageController playlistPageController = playlistFragment.f38940g;
                    if (playlistPageController == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    playlistPageController.setSuggestedItems$app_fuseRelease(p042bi.v.M0(list.subList(0, 5)));
                } else {
                    PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
                    if (playlistPageController2 == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    playlistPageController2.setSuggestedItems$app_fuseRelease(list);
                    playlistFragment.B1().getUserPlaylistSuggestions(true, false);
                }
                PlaylistPageController playlistPageController3 = playlistFragment.f38940g;
                if (playlistPageController3 != null) {
                    playlistPageController3.requestModelBuild();
                    return;
                } else {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
            case 2:
                int i10 = LibraryDetailsPageFragment.f43795w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                if (libraryDetailsPageFragment.isFragmentFinishing()) {
                    return;
                }
                libraryDetailsPageFragment.invalidateOptionsMenu();
                return;
            default:
                com.apple.android.music.common.T0 t9 = (com.apple.android.music.common.T0) obj;
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                if (t9 == null) {
                    return;
                }
                com.apple.android.music.common.U0 u9 = t9.f40702a;
                int i11 = u9 == null ? -1 : SearchLandingFragment.a.f48848a[u9.ordinal()];
                SearchLandingFragment searchLandingFragment = (SearchLandingFragment) baseActivityFragment;
                if (i11 == 1) {
                    Throwable th2 = t9.f40703b;
                    if (th2 == null) {
                        searchLandingFragment.showLoader(true);
                        return;
                    }
                    String message = th2.getMessage();
                    if (kotlin.jvm.internal.l.c(message, SearchLandingEpoxyController.LOADER_FORCE_SHOW)) {
                        searchLandingFragment.f48838a = true;
                        searchLandingFragment.getF38316e().setBackgroundColor(searchLandingFragment.requireContext().getColor(R.color.black_alpha_30));
                        searchLandingFragment.showLoader(true);
                        return;
                    } else {
                        if (kotlin.jvm.internal.l.c(message, SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)) {
                            searchLandingFragment.showLoader(false);
                            return;
                        }
                        return;
                    }
                }
                if (i11 == 2 || i11 == 3) {
                    searchLandingFragment.showLoader(false);
                    searchLandingFragment.removeErrorPage();
                    searchLandingFragment.v1().setData(t9.f40704c, searchLandingFragment.t1().getIdsToRecommendationId());
                    searchLandingFragment.onPageContentReady(searchLandingFragment.pageUrl);
                    return;
                }
                if (i11 == 4) {
                    searchLandingFragment.showLoader(false);
                    searchLandingFragment.showNetworkErrorPage();
                    return;
                } else {
                    if (i11 != 5) {
                        return;
                    }
                    searchLandingFragment.showLoader(false);
                    searchLandingFragment.showResponseErrorPage(true);
                    return;
                }
        }
    }
}
