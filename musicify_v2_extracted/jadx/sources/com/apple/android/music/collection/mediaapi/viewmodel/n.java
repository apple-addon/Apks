package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.K;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.w0;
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
public final /* synthetic */ class n implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39631b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f39630a = i10;
        this.f39631b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f39631b;
        switch (this.f39630a) {
            case 0:
                PlaylistEditViewModel.sessionObserver$lambda$2((PlaylistEditViewModel) obj2, (com.apple.android.medialibrary.playlist.events.f) obj);
                break;
            default:
                T0 userProfileResult = (T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                kotlin.jvm.internal.l.g(userProfileResult, "userProfileResult");
                U0 u9 = userProfileResult.f40702a;
                if ((u9 == null ? -1 : ListenNowFragment.b.f45093a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                } else {
                    ListenNowFragment listenNowFragment = (ListenNowFragment) obj2;
                    T0<List<Recommendation>> value = listenNowFragment.D1().getRecommendationsLiveResult().getValue();
                    if (value != null) {
                        List<Recommendation> list = value.f40704c;
                        SocialProfile socialProfile = (SocialProfile) userProfileResult.f40704c;
                        T0<Map<String, List<C4175t0<String, SocialProfile>>>> value2 = listenNowFragment.B1().getSocialBadgingLiveResult().getValue();
                        Map<String, List<C4175t0<String, SocialProfile>>> map = value2 != null ? value2.f40704c : null;
                        T0<Map<String, InflectionPoints>> value3 = listenNowFragment.D1().getLiveEventInflectionPointsLiveResult().getValue();
                        Map<String, InflectionPoints> map2 = value3 != null ? value3.f40704c : null;
                        Q7.n.a aVar = Q7.n.f15730a;
                        T0<R7.a<w0>> value4 = listenNowFragment.D1().getUpsellBannerLiveResult().getValue();
                        R7.a<w0> aVar2 = value4 != null ? value4.f40704c : null;
                        aVar.getClass();
                        listenNowFragment.F1(list, socialProfile, map, map2, Q7.n.a.e(aVar2), listenNowFragment.A1());
                    }
                }
                break;
        }
    }
}
