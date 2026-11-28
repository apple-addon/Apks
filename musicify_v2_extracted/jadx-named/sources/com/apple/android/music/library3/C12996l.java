package com.apple.android.music.library3;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.C14262w;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.C14697c;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import com.apple.android.music.utils.C15588t0;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0690g;
import p178I7.C2315b;
import p364R7.C5034a;
import p993z9.EnumC25768f;

/* JADX INFO: renamed from: com.apple.android.music.library3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12996l implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f45886b;

    public /* synthetic */ C12996l(BaseActivityFragment baseActivityFragment, int i10) {
        this.f45885a = i10;
        this.f45886b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse;
        List<MediaEntity> data;
        BaseActivityFragment baseActivityFragment = this.f45886b;
        switch (this.f45885a) {
            case 0:
                C2315b event = (C2315b) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(event, "event");
                ((LibraryComposeContentFragment) baseActivityFragment).onSubscriptionStatusUpdateEvent(event);
                break;
            case 1:
                C11590T0 recentsResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                C19981l.m26525g(recentsResult, "recentsResult");
                EnumC11592U0 enumC11592U0 = recentsResult.f41890a;
                if ((enumC11592U0 == null ? -1 : C14262w.a.f49542a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                } else {
                    C14262w c14262w = (C14262w) baseActivityFragment;
                    C11590T0<List<EditorialElement>> value = c14262w.m17703y1().getRadioGroupingsLiveResult().getValue();
                    if (value != null) {
                        List<EditorialElement> list = value.f41892c;
                        MediaEntity[] mediaEntityArr = (MediaEntity[]) recentsResult.f41892c;
                        C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value2 = c14262w.m17702x1().getSocialBadgingLiveResult().getValue();
                        Map<String, List<C15588t0<String, SocialProfile>>> map = value2 != null ? value2.f41892c : null;
                        C11590T0<C5034a<C12174w0>> value3 = c14262w.m17703y1().getBannerLiveResult().getValue();
                        c14262w.m16043t1(new C0690g(c14262w, (List) list, mediaEntityArr, (Map) map, (C5034a) (value3 != null ? (C5034a) value3.f41892c : null)));
                    }
                }
                break;
            default:
                C11590T0 viewModelResult = (C11590T0) obj;
                int i11 = Search2ResultsPageFragment.f50271p0;
                C19981l.m26525g(viewModelResult, "viewModelResult");
                Search2PageResultsViewModel.C14647c c14647c = (Search2PageResultsViewModel.C14647c) viewModelResult.f41892c;
                EnumC25768f enumC25768f = c14647c != null ? c14647c.f50174b : null;
                Search2ResultsPageFragment search2ResultsPageFragment = (Search2ResultsPageFragment) baseActivityFragment;
                EnumC25768f enumC25768f2 = search2ResultsPageFragment.f50273g0;
                Objects.toString(enumC25768f);
                Objects.toString(enumC25768f2);
                if ((c14647c != null ? c14647c.f50174b : null) == search2ResultsPageFragment.f50273g0) {
                    SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f50275i0;
                    if (searchResultsEpoxyController != null) {
                        searchResultsEpoxyController.addModelBuildListener(search2ResultsPageFragment.new C14697c());
                    }
                    EnumC25768f enumC25768f3 = search2ResultsPageFragment.f50273g0;
                    if (c14647c != null && (searchSectionResultResponse = c14647c.f50173a) != null && (data = searchSectionResultResponse.getData()) != null) {
                        data.size();
                    }
                    Objects.toString(enumC25768f3);
                    SearchResultsEpoxyController searchResultsEpoxyController2 = search2ResultsPageFragment.f50275i0;
                    if (searchResultsEpoxyController2 != null) {
                        searchResultsEpoxyController2.setData(c14647c != null ? c14647c.f50173a : null, viewModelResult.f41890a);
                    }
                }
                break;
        }
    }
}
