package com.apple.android.music.library3;

import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.utils.C4175t0;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.apple.android.music.library3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3688h implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f44629b;

    public /* synthetic */ C3688h(BaseActivityFragment baseActivityFragment, int i10) {
        this.f44628a = i10;
        this.f44629b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f44629b;
        switch (this.f44628a) {
            case 0:
                LibraryState newState = (LibraryState) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(newState, "newState");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) baseActivityFragment;
                switch (LibraryComposeContentFragment.l.f44446a[newState.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        libraryComposeContentFragment.l(false);
                        if (libraryComposeContentFragment.getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue() && newState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            Nj.J0 j10 = libraryComposeContentFragment.f44398y;
                            if (j10 != null) {
                                j10.Q(new CancellationException("Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."));
                            }
                            libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(false);
                            return;
                        }
                        return;
                    case 4:
                    case 5:
                    case 6:
                        if (libraryComposeContentFragment.getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue()) {
                            Nj.J0 j11 = libraryComposeContentFragment.f44398y;
                            if (j11 != null) {
                                j11.Q(new CancellationException("Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."));
                            }
                            libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(false);
                            return;
                        }
                        return;
                    default:
                        throw new p020ai.n();
                }
            default:
                com.apple.android.music.common.T0 badgingResult = (com.apple.android.music.common.T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                kotlin.jvm.internal.l.g(badgingResult, "badgingResult");
                com.apple.android.music.common.U0 u9 = badgingResult.f40702a;
                if ((u9 == null ? -1 : ListenNowFragment.b.f45093a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                    return;
                }
                ListenNowFragment listenNowFragment = (ListenNowFragment) baseActivityFragment;
                com.apple.android.music.common.T0<List<Recommendation>> value = listenNowFragment.D1().getRecommendationsLiveResult().getValue();
                if (value != null) {
                    List<Recommendation> list = value.f40704c;
                    com.apple.android.music.common.T0<SocialProfile> value2 = listenNowFragment.D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f40704c : null;
                    Map<String, ? extends List<C4175t0<String, SocialProfile>>> map = (Map) badgingResult.f40704c;
                    com.apple.android.music.common.T0<Map<String, InflectionPoints>> value3 = listenNowFragment.D1().getLiveEventInflectionPointsLiveResult().getValue();
                    Map<String, InflectionPoints> map2 = value3 != null ? value3.f40704c : null;
                    Q7.n.a aVar = Q7.n.f15730a;
                    com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>> value4 = listenNowFragment.D1().getUpsellBannerLiveResult().getValue();
                    R7.a<com.apple.android.music.common.w0> aVar2 = value4 != null ? value4.f40704c : null;
                    aVar.getClass();
                    listenNowFragment.F1(list, socialProfile, map, map2, Q7.n.a.e(aVar2), listenNowFragment.A1());
                    return;
                }
                return;
        }
    }
}
