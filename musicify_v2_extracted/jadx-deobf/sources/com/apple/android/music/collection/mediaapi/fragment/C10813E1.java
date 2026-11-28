package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.utils.C15588t0;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4755n;
import p364R7.C5034a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10813E1 implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39892a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f39893b;

    public /* synthetic */ C10813E1(BaseActivityFragment baseActivityFragment, int i10) {
        this.f39892a = i10;
        this.f39893b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        List<Recommendation> list;
        BaseActivityFragment baseActivityFragment = this.f39893b;
        switch (this.f39892a) {
            case 0:
                ((Boolean) obj).getClass();
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                if (playlistFragment.f40115k) {
                    playlistFragment.m15545v1(playlistFragment.m15549z1(), false);
                    PlaylistPageController playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    playlistPageController.clearCachedHeader();
                    PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
                    if (playlistPageController2 != null) {
                        playlistPageController2.requestForcedModelBuild();
                        return;
                    } else {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                }
                return;
            default:
                C11590T0 refreshResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                C19981l.m26525g(refreshResult, "refreshResult");
                EnumC11592U0 enumC11592U0 = refreshResult.f41890a;
                if ((enumC11592U0 == null ? -1 : ListenNowFragment.C13123b.f46327a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                    return;
                }
                Recommendation recommendation = (Recommendation) refreshResult.f41892c;
                if (recommendation != null) {
                    ListenNowFragment listenNowFragment = (ListenNowFragment) baseActivityFragment;
                    C11590T0<List<Recommendation>> value = listenNowFragment.m16829D1().getRecommendationsLiveResult().getValue();
                    if (value == null || (list = value.f41892c) == null) {
                        return;
                    }
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        String id2 = list.get(i10).getId();
                        if (id2 != null && id2.equals(recommendation.getId())) {
                            Objects.toString(list.get(i10));
                            recommendation.toString();
                            list.set(i10, recommendation);
                            C11590T0<SocialProfile> value2 = listenNowFragment.m16829D1().getUserSocialProfileLiveResult().getValue();
                            SocialProfile socialProfile = value2 != null ? value2.f41892c : null;
                            C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value3 = listenNowFragment.m16827B1().getSocialBadgingLiveResult().getValue();
                            Map<String, List<C15588t0<String, SocialProfile>>> map = value3 != null ? value3.f41892c : null;
                            C11590T0<Map<String, InflectionPoints>> value4 = listenNowFragment.m16829D1().getLiveEventInflectionPointsLiveResult().getValue();
                            Map<String, InflectionPoints> map2 = value4 != null ? value4.f41892c : null;
                            C4755n.a aVar = C4755n.f15926a;
                            C11590T0<C5034a<C12174w0>> value5 = listenNowFragment.m16829D1().getUpsellBannerLiveResult().getValue();
                            C5034a<C12174w0> c5034a = value5 != null ? value5.f41892c : null;
                            aVar.getClass();
                            listenNowFragment.m16831F1(list, socialProfile, map, map2, C4755n.a.m7038e(c5034a), listenNowFragment.m16826A1());
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
