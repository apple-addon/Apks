package com.apple.android.music.common.actionsheet;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.C12782H;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.C14262w;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0690g;
import p364R7.C5034a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11658b0 implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42112a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f42113b;

    public /* synthetic */ C11658b0(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f42112a = i10;
        this.f42113b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        SearchResultsEpoxyController searchResultsEpoxyController;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f42113b;
        switch (this.f42112a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                SleepTimerViewModel.INSTANCE.getClass();
                if (iIntValue == SleepTimerViewModel.CLOSE_DIALOG) {
                    ExtensionsKt.m19317w((C11662d0) componentCallbacksC9028o);
                }
                break;
            case 1:
                List<? extends LibrarySections> headerSectionsList = (List) obj;
                int i10 = LibraryTabbedContentFragment.f45366W;
                C19981l.m26525g(headerSectionsList, "headerSectionsList");
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) componentCallbacksC9028o;
                libraryTabbedContentFragment.showLoader(false);
                C12782H c12782h = libraryTabbedContentFragment.f45380g;
                if (c12782h != null && !headerSectionsList.equals(c12782h.f45285l)) {
                    List<? extends LibrarySections> list = c12782h.f45285l;
                    headerSectionsList.toString();
                    Objects.toString(list);
                    c12782h.f45285l = headerSectionsList;
                    c12782h.m13533g();
                    break;
                }
                break;
            case 2:
                C11590T0 badgingResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                C19981l.m26525g(badgingResult, "badgingResult");
                EnumC11592U0 enumC11592U0 = badgingResult.f41890a;
                if ((enumC11592U0 == null ? -1 : C14262w.a.f49542a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                } else {
                    C14262w c14262w = (C14262w) componentCallbacksC9028o;
                    C11590T0<List<EditorialElement>> value = c14262w.m17703y1().getRadioGroupingsLiveResult().getValue();
                    if (value != null) {
                        List<EditorialElement> list2 = value.f41892c;
                        C11590T0<MediaEntity[]> value2 = c14262w.m17703y1().getRadioRecentsLiveResult().getValue();
                        MediaEntity[] mediaEntityArr = value2 != null ? value2.f41892c : null;
                        Map map = (Map) badgingResult.f41892c;
                        C11590T0<C5034a<C12174w0>> value3 = c14262w.m17703y1().getBannerLiveResult().getValue();
                        c14262w.m16043t1(new C0690g(c14262w, list2, mediaEntityArr, map, value3 != null ? value3.f41892c : null));
                    }
                }
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i11 = Search2ResultsPageFragment.f50271p0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (searchResultsEpoxyController = ((Search2ResultsPageFragment) componentCallbacksC9028o).f50275i0) != null) {
                    searchResultsEpoxyController.onPersistentIdUpdated(mediaEntity);
                    break;
                }
                break;
        }
    }
}
