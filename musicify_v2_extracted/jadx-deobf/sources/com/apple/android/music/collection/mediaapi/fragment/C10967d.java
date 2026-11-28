package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9141K;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10967d implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40278a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f40279b;

    public /* synthetic */ C10967d(BaseActivityFragment baseActivityFragment, int i10) {
        this.f40278a = i10;
        this.f40279b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f40279b;
        switch (this.f40278a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$6((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                return;
            case 1:
                List<? extends MediaEntity> list = (List) obj;
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                List<? extends MediaEntity> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                if (list.size() > 5) {
                    PlaylistPageController playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    playlistPageController.setSuggestedItems$app_fuseRelease(C10083v.m14426M0(list.subList(0, 5)));
                } else {
                    PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
                    if (playlistPageController2 == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    playlistPageController2.setSuggestedItems$app_fuseRelease(list);
                    playlistFragment.m15531B1().getUserPlaylistSuggestions(true, false);
                }
                PlaylistPageController playlistPageController3 = playlistFragment.f40112g;
                if (playlistPageController3 != null) {
                    playlistPageController3.requestModelBuild();
                    return;
                } else {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
            case 2:
                int i10 = LibraryDetailsPageFragment.f45021w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                if (libraryDetailsPageFragment.isFragmentFinishing()) {
                    return;
                }
                libraryDetailsPageFragment.invalidateOptionsMenu();
                return;
            default:
                C11590T0 c11590t0 = (C11590T0) obj;
                C14660d c14660d = SearchLandingFragment.f50202l;
                if (c11590t0 == null) {
                    return;
                }
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                int i11 = enumC11592U0 == null ? -1 : SearchLandingFragment.C14663a.f50213a[enumC11592U0.ordinal()];
                SearchLandingFragment searchLandingFragment = (SearchLandingFragment) baseActivityFragment;
                if (i11 == 1) {
                    Throwable th2 = c11590t0.f41891b;
                    if (th2 == null) {
                        searchLandingFragment.showLoader(true);
                        return;
                    }
                    String message = th2.getMessage();
                    if (C19981l.m26521c(message, SearchLandingEpoxyController.LOADER_FORCE_SHOW)) {
                        searchLandingFragment.f50203a = true;
                        searchLandingFragment.getF39480e().setBackgroundColor(searchLandingFragment.requireContext().getColor(R.color.black_alpha_30));
                        searchLandingFragment.showLoader(true);
                        return;
                    } else {
                        if (C19981l.m26521c(message, SearchLandingEpoxyController.LOADER_HIDE_NO_REFRESH_DATA)) {
                            searchLandingFragment.showLoader(false);
                            return;
                        }
                        return;
                    }
                }
                if (i11 == 2 || i11 == 3) {
                    searchLandingFragment.showLoader(false);
                    searchLandingFragment.removeErrorPage();
                    searchLandingFragment.m18879v1().setData(c11590t0.f41892c, searchLandingFragment.m18877t1().getIdsToRecommendationId());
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
