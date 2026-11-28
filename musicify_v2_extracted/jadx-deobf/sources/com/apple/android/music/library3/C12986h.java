package com.apple.android.music.library3;

import ai.C8537n;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.utils.C15588t0;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4059J0;
import p343Q7.C4755n;
import p364R7.C5034a;

/* JADX INFO: renamed from: com.apple.android.music.library3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12986h implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f45860b;

    public /* synthetic */ C12986h(BaseActivityFragment baseActivityFragment, int i10) {
        this.f45859a = i10;
        this.f45860b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f45860b;
        switch (this.f45859a) {
            case 0:
                LibraryState newState = (LibraryState) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(newState, "newState");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) baseActivityFragment;
                switch (LibraryComposeContentFragment.C12921l.f45676a[newState.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        libraryComposeContentFragment.m16583l(false);
                        if (libraryComposeContentFragment.getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue() && newState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            C4059J0 c4059j0 = libraryComposeContentFragment.f45628y;
                            if (c4059j0 != null) {
                                c4059j0.mo6280Q(new CancellationException("Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."));
                            }
                            libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(false);
                            return;
                        }
                        return;
                    case 4:
                    case 5:
                    case 6:
                        if (libraryComposeContentFragment.getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue()) {
                            C4059J0 c4059j1 = libraryComposeContentFragment.f45628y;
                            if (c4059j1 != null) {
                                c4059j1.mo6280Q(new CancellationException("Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."));
                            }
                            libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(false);
                            return;
                        }
                        return;
                    default:
                        throw new C8537n();
                }
            default:
                C11590T0 badgingResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                C19981l.m26525g(badgingResult, "badgingResult");
                EnumC11592U0 enumC11592U0 = badgingResult.f41890a;
                if ((enumC11592U0 == null ? -1 : ListenNowFragment.C13123b.f46327a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                    return;
                }
                ListenNowFragment listenNowFragment = (ListenNowFragment) baseActivityFragment;
                C11590T0<List<Recommendation>> value = listenNowFragment.m16829D1().getRecommendationsLiveResult().getValue();
                if (value != null) {
                    List<Recommendation> list = value.f41892c;
                    C11590T0<SocialProfile> value2 = listenNowFragment.m16829D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f41892c : null;
                    Map<String, ? extends List<C15588t0<String, SocialProfile>>> map = (Map) badgingResult.f41892c;
                    C11590T0<Map<String, InflectionPoints>> value3 = listenNowFragment.m16829D1().getLiveEventInflectionPointsLiveResult().getValue();
                    Map<String, InflectionPoints> map2 = value3 != null ? value3.f41892c : null;
                    C4755n.a aVar = C4755n.f15926a;
                    C11590T0<C5034a<C12174w0>> value4 = listenNowFragment.m16829D1().getUpsellBannerLiveResult().getValue();
                    C5034a<C12174w0> c5034a = value4 != null ? value4.f41892c : null;
                    aVar.getClass();
                    listenNowFragment.m16831F1(list, socialProfile, map, map2, C4755n.a.m7038e(c5034a), listenNowFragment.m16826A1());
                    return;
                }
                return;
        }
    }
}
