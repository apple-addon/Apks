package com.apple.android.music.library3;

import Ck.C1022g;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.c;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import com.apple.android.music.utils.C4175t0;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.library3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3696l implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f44655b;

    public /* synthetic */ C3696l(BaseActivityFragment baseActivityFragment, int i10) {
        this.f44654a = i10;
        this.f44655b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse;
        List<MediaEntity> data;
        BaseActivityFragment baseActivityFragment = this.f44655b;
        switch (this.f44654a) {
            case 0:
                I7.b event = (I7.b) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(event, "event");
                ((LibraryComposeContentFragment) baseActivityFragment).onSubscriptionStatusUpdateEvent(event);
                break;
            case 1:
                com.apple.android.music.common.T0 recentsResult = (com.apple.android.music.common.T0) obj;
                BannerTargetLocation bannerTargetLocation = com.apple.android.music.radio2.w.f48228U;
                kotlin.jvm.internal.l.g(recentsResult, "recentsResult");
                com.apple.android.music.common.U0 u9 = recentsResult.f40702a;
                if ((u9 == null ? -1 : com.apple.android.music.radio2.w.a.f48241a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                } else {
                    com.apple.android.music.radio2.w wVar = (com.apple.android.music.radio2.w) baseActivityFragment;
                    com.apple.android.music.common.T0<List<EditorialElement>> value = wVar.y1().getRadioGroupingsLiveResult().getValue();
                    if (value != null) {
                        List<EditorialElement> list = value.f40704c;
                        MediaEntity[] mediaEntityArr = (MediaEntity[]) recentsResult.f40704c;
                        com.apple.android.music.common.T0<Map<String, List<C4175t0<String, SocialProfile>>>> value2 = wVar.x1().getSocialBadgingLiveResult().getValue();
                        Map<String, List<C4175t0<String, SocialProfile>>> map = value2 != null ? value2.f40704c : null;
                        com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>> value3 = wVar.y1().getBannerLiveResult().getValue();
                        wVar.t1(new C1022g(wVar, (List) list, mediaEntityArr, (Map) map, (R7.a) (value3 != null ? (R7.a) value3.f40704c : null)));
                    }
                }
                break;
            default:
                com.apple.android.music.common.T0 viewModelResult = (com.apple.android.music.common.T0) obj;
                int i11 = Search2ResultsPageFragment.f48906p0;
                kotlin.jvm.internal.l.g(viewModelResult, "viewModelResult");
                Search2PageResultsViewModel.c cVar = (Search2PageResultsViewModel.c) viewModelResult.f40704c;
                p515z9.f fVar = cVar != null ? cVar.f48811b : null;
                Search2ResultsPageFragment search2ResultsPageFragment = (Search2ResultsPageFragment) baseActivityFragment;
                p515z9.f fVar2 = search2ResultsPageFragment.f48908g0;
                Objects.toString(fVar);
                Objects.toString(fVar2);
                if ((cVar != null ? cVar.f48811b : null) == search2ResultsPageFragment.f48908g0) {
                    SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f48910i0;
                    if (searchResultsEpoxyController != null) {
                        searchResultsEpoxyController.addModelBuildListener(search2ResultsPageFragment.new c());
                    }
                    p515z9.f fVar3 = search2ResultsPageFragment.f48908g0;
                    if (cVar != null && (searchSectionResultResponse = cVar.f48810a) != null && (data = searchSectionResultResponse.getData()) != null) {
                        data.size();
                    }
                    Objects.toString(fVar3);
                    SearchResultsEpoxyController searchResultsEpoxyController2 = search2ResultsPageFragment.f48910i0;
                    if (searchResultsEpoxyController2 != null) {
                        searchResultsEpoxyController2.setData(cVar != null ? cVar.f48810a : null, viewModelResult.f40702a);
                    }
                }
                break;
        }
    }
}
