package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.utils.C4175t0;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E1 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f38722b;

    public /* synthetic */ E1(BaseActivityFragment baseActivityFragment, int i10) {
        this.f38721a = i10;
        this.f38722b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        List<Recommendation> list;
        BaseActivityFragment baseActivityFragment = this.f38722b;
        switch (this.f38721a) {
            case 0:
                ((Boolean) obj).getClass();
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                if (playlistFragment.f38943k) {
                    playlistFragment.v1(playlistFragment.z1(), false);
                    PlaylistPageController playlistPageController = playlistFragment.f38940g;
                    if (playlistPageController == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    playlistPageController.clearCachedHeader();
                    PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
                    if (playlistPageController2 != null) {
                        playlistPageController2.requestForcedModelBuild();
                        return;
                    } else {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                }
                return;
            default:
                com.apple.android.music.common.T0 refreshResult = (com.apple.android.music.common.T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                kotlin.jvm.internal.l.g(refreshResult, "refreshResult");
                com.apple.android.music.common.U0 u9 = refreshResult.f40702a;
                if ((u9 == null ? -1 : ListenNowFragment.b.f45093a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                    return;
                }
                Recommendation recommendation = (Recommendation) refreshResult.f40704c;
                if (recommendation != null) {
                    ListenNowFragment listenNowFragment = (ListenNowFragment) baseActivityFragment;
                    com.apple.android.music.common.T0<List<Recommendation>> value = listenNowFragment.D1().getRecommendationsLiveResult().getValue();
                    if (value == null || (list = value.f40704c) == null) {
                        return;
                    }
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        String id2 = list.get(i10).getId();
                        if (id2 != null && id2.equals(recommendation.getId())) {
                            Objects.toString(list.get(i10));
                            recommendation.toString();
                            list.set(i10, recommendation);
                            com.apple.android.music.common.T0<SocialProfile> value2 = listenNowFragment.D1().getUserSocialProfileLiveResult().getValue();
                            SocialProfile socialProfile = value2 != null ? value2.f40704c : null;
                            com.apple.android.music.common.T0<Map<String, List<C4175t0<String, SocialProfile>>>> value3 = listenNowFragment.B1().getSocialBadgingLiveResult().getValue();
                            Map<String, List<C4175t0<String, SocialProfile>>> map = value3 != null ? value3.f40704c : null;
                            com.apple.android.music.common.T0<Map<String, InflectionPoints>> value4 = listenNowFragment.D1().getLiveEventInflectionPointsLiveResult().getValue();
                            Map<String, InflectionPoints> map2 = value4 != null ? value4.f40704c : null;
                            Q7.n.a aVar = Q7.n.f15730a;
                            com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>> value5 = listenNowFragment.D1().getUpsellBannerLiveResult().getValue();
                            R7.a<com.apple.android.music.common.w0> aVar2 = value5 != null ? value5.f40704c : null;
                            aVar.getClass();
                            listenNowFragment.F1(list, socialProfile, map, map2, Q7.n.a.e(aVar2), listenNowFragment.A1());
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
