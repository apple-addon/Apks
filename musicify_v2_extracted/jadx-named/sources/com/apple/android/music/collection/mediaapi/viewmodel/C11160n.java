package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.medialibrary.playlist.events.C10512f;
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

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11160n implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40808a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40809b;

    public /* synthetic */ C11160n(Object obj, int i10) {
        this.f40808a = i10;
        this.f40809b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40809b;
        switch (this.f40808a) {
            case 0:
                PlaylistEditViewModel.sessionObserver$lambda$2((PlaylistEditViewModel) obj2, (C10512f) obj);
                break;
            default:
                C11590T0 userProfileResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                C19981l.m26525g(userProfileResult, "userProfileResult");
                EnumC11592U0 enumC11592U0 = userProfileResult.f41890a;
                if ((enumC11592U0 == null ? -1 : ListenNowFragment.C13123b.f46327a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                } else {
                    ListenNowFragment listenNowFragment = (ListenNowFragment) obj2;
                    C11590T0<List<Recommendation>> value = listenNowFragment.m16829D1().getRecommendationsLiveResult().getValue();
                    if (value != null) {
                        List<Recommendation> list = value.f41892c;
                        SocialProfile socialProfile = (SocialProfile) userProfileResult.f41892c;
                        C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value2 = listenNowFragment.m16827B1().getSocialBadgingLiveResult().getValue();
                        Map<String, List<C15588t0<String, SocialProfile>>> map = value2 != null ? value2.f41892c : null;
                        C11590T0<Map<String, InflectionPoints>> value3 = listenNowFragment.m16829D1().getLiveEventInflectionPointsLiveResult().getValue();
                        Map<String, InflectionPoints> map2 = value3 != null ? value3.f41892c : null;
                        C4755n.a aVar = C4755n.f15926a;
                        C11590T0<C5034a<C12174w0>> value4 = listenNowFragment.m16829D1().getUpsellBannerLiveResult().getValue();
                        C5034a<C12174w0> c5034a = value4 != null ? value4.f41892c : null;
                        aVar.getClass();
                        listenNowFragment.m16831F1(list, socialProfile, map, map2, C4755n.a.m7038e(c5034a), listenNowFragment.m16826A1());
                    }
                }
                break;
        }
    }
}
