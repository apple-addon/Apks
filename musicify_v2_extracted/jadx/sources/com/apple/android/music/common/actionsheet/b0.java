package com.apple.android.music.common.actionsheet;

import Ck.C1022g;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.w0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b0 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40922b;

    public /* synthetic */ b0(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40921a = i10;
        this.f40922b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        SearchResultsEpoxyController searchResultsEpoxyController;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40922b;
        switch (this.f40921a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                SleepTimerViewModel.INSTANCE.getClass();
                if (iIntValue == SleepTimerViewModel.CLOSE_DIALOG) {
                    ExtensionsKt.w((d0) componentCallbacksC2867o);
                }
                break;
            case 1:
                List<? extends LibrarySections> headerSectionsList = (List) obj;
                int i10 = LibraryTabbedContentFragment.f44138W;
                kotlin.jvm.internal.l.g(headerSectionsList, "headerSectionsList");
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) componentCallbacksC2867o;
                libraryTabbedContentFragment.showLoader(false);
                com.apple.android.music.library2.H h3 = libraryTabbedContentFragment.f44152g;
                if (h3 != null && !headerSectionsList.equals(h3.l)) {
                    List<? extends LibrarySections> list = h3.l;
                    headerSectionsList.toString();
                    Objects.toString(list);
                    h3.l = headerSectionsList;
                    h3.g();
                    break;
                }
                break;
            case 2:
                T0 badgingResult = (T0) obj;
                BannerTargetLocation bannerTargetLocation = com.apple.android.music.radio2.w.f48228U;
                kotlin.jvm.internal.l.g(badgingResult, "badgingResult");
                U0 u9 = badgingResult.f40702a;
                if ((u9 == null ? -1 : com.apple.android.music.radio2.w.a.f48241a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                } else {
                    com.apple.android.music.radio2.w wVar = (com.apple.android.music.radio2.w) componentCallbacksC2867o;
                    T0<List<EditorialElement>> value = wVar.y1().getRadioGroupingsLiveResult().getValue();
                    if (value != null) {
                        List<EditorialElement> list2 = value.f40704c;
                        T0<MediaEntity[]> value2 = wVar.y1().getRadioRecentsLiveResult().getValue();
                        MediaEntity[] mediaEntityArr = value2 != null ? value2.f40704c : null;
                        Map map = (Map) badgingResult.f40704c;
                        T0<R7.a<w0>> value3 = wVar.y1().getBannerLiveResult().getValue();
                        wVar.t1(new C1022g(wVar, list2, mediaEntityArr, map, value3 != null ? value3.f40704c : null));
                    }
                }
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i11 = Search2ResultsPageFragment.f48906p0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (searchResultsEpoxyController = ((Search2ResultsPageFragment) componentCallbacksC2867o).f48910i0) != null) {
                    searchResultsEpoxyController.onPersistentIdUpdated(mediaEntity);
                    break;
                }
                break;
        }
    }
}
