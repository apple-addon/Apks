package com.apple.android.music.common.fragment;

import Nj.G;
import Nj.H;
import O4.C1808s;
import Qj.InterfaceC1833h;
import Qj.l0;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.NavHostContainerFragment$collectPlayActivityFeatureName$1", f = "NavHostContainerFragment.kt", l = {BR.isGreyedOut}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f41612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f41613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NavHostContainerFragment f41614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f41615e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NavHostContainerFragment f41616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f41617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ G f41618c;

        public a(NavHostContainerFragment navHostContainerFragment, boolean z10, G g10) {
            this.f41616a = navHostContainerFragment;
            this.f41617b = z10;
            this.f41618c = g10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            List list = (List) obj;
            ArrayList<String> arrayList = new ArrayList(p042bi.p.A(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                String playActivityFeatureName = null;
                if (!it.hasNext()) {
                    int i10 = p078da.a.f56684a;
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : arrayList) {
                        if (str != null && !Gj.A.Q(str)) {
                            arrayList2.add(str);
                        }
                    }
                    String strJ0 = p042bi.v.j0(arrayList2, " / ", null, null, null, 62);
                    ActivityC2871t activity = this.f41616a.getActivity();
                    TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
                    if (topNavigationActivity != null) {
                        topNavigationActivity.f41297W0 = strJ0;
                    }
                    if (this.f41617b) {
                        H.c(this.f41618c, "cancelling after receiving first value", null);
                    }
                    return Unit.f62964a;
                }
                C1808s c1808s = (C1808s) it.next();
                int i11 = c1808s.f14721b.f14633b.f16919e;
                Bundle bundleA = c1808s.f14727h.a();
                int i12 = p078da.a.f56684a;
                switch (i11) {
                    case R.id.action_album_compose /* 2131361880 */:
                    case R.id.action_album_legacy /* 2131361881 */:
                        playActivityFeatureName = "album_detail";
                        break;
                    case R.id.action_compose_path_room /* 2131361892 */:
                    case R.id.action_id_room /* 2131361901 */:
                    case R.id.action_listen_now_room /* 2131361907 */:
                    case R.id.action_paginated_path_room /* 2131361923 */:
                    case R.id.action_path_room /* 2131361924 */:
                    case R.id.action_room /* 2131361929 */:
                    case R.id.action_top_chart_room /* 2131361948 */:
                        playActivityFeatureName = EditorialElement.Relationship.ROOM;
                        break;
                    case R.id.action_grouping_fragment /* 2131361900 */:
                    case R.id.top_level_new_page /* 2131364612 */:
                        playActivityFeatureName = "new";
                        break;
                    case R.id.action_multi_room /* 2131361918 */:
                        playActivityFeatureName = "multi_room";
                        break;
                    case R.id.action_playlist /* 2131361925 */:
                        playActivityFeatureName = "playlist_detail";
                        break;
                    case R.id.action_social_profile /* 2131361942 */:
                        playActivityFeatureName = "profile";
                        break;
                    case R.id.action_social_profile_room /* 2131361943 */:
                    case R.id.concert_hub /* 2131362458 */:
                    case R.id.hints_search_fragment /* 2131363430 */:
                    case R.id.home_navigation /* 2131363436 */:
                    case R.id.library_navigation /* 2131363542 */:
                    case R.id.new_navigation /* 2131363898 */:
                    case R.id.radio_navigation /* 2131364134 */:
                    case R.id.recently_search_fragment /* 2131364144 */:
                    case R.id.results_search_fragment /* 2131364167 */:
                    case R.id.search_navigation /* 2131364226 */:
                    case R.id.social_edit_profile /* 2131364359 */:
                    case R.id.social_edit_profile_options /* 2131364360 */:
                    case R.id.social_onboarding_follow_friends /* 2131364363 */:
                    case R.id.social_onboarding_privacy_setup /* 2131364365 */:
                    case R.id.social_onboarding_profile_setup /* 2131364366 */:
                    case R.id.social_onboarding_share_playlist /* 2131364367 */:
                    case R.id.social_privacy_consent /* 2131364368 */:
                    case R.id.social_profile_follow_fragment /* 2131364369 */:
                    case R.id.social_upsell_fragment /* 2131364370 */:
                        playActivityFeatureName = "";
                        break;
                    case R.id.action_top_chart /* 2131361947 */:
                        playActivityFeatureName = "top_charts";
                        break;
                    case R.id.artist_fragment /* 2131362056 */:
                        playActivityFeatureName = "artist_detail";
                        break;
                    case R.id.concert_details /* 2131362457 */:
                        playActivityFeatureName = "concert_detail";
                        break;
                    case R.id.curator_label_fragment /* 2131362508 */:
                        playActivityFeatureName = "apple_curator";
                        break;
                    case R.id.library_details_fragment /* 2131363528 */:
                        Integer numValueOf = bundleA != null ? Integer.valueOf(bundleA.getInt("intent_key_library_detail_pagetype_position", -1)) : null;
                        if (numValueOf != null && numValueOf.intValue() != -1) {
                            playActivityFeatureName = LibrarySections.getItemAtPosition(numValueOf.intValue()).getPlayActivityFeatureName();
                        }
                        break;
                    case R.id.replay_in_app_fragment /* 2131364160 */:
                    case R.id.replay_room_fragment /* 2131364162 */:
                        playActivityFeatureName = "Replay";
                        break;
                    case R.id.song_credits_fragment /* 2131364372 */:
                        playActivityFeatureName = "credits_detail";
                        break;
                    case R.id.top_level_home_page /* 2131364610 */:
                        playActivityFeatureName = "home";
                        break;
                    case R.id.top_level_library_page /* 2131364611 */:
                        playActivityFeatureName = "library";
                        break;
                    case R.id.top_level_radio_page /* 2131364613 */:
                        playActivityFeatureName = "radio";
                        break;
                    case R.id.top_level_search_page /* 2131364614 */:
                        playActivityFeatureName = "search";
                        break;
                    default:
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        AppleMusicApplication.a.a().getResources().getResourceName(i11);
                        break;
                }
                arrayList.add(playActivityFeatureName);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(l0 l0Var, NavHostContainerFragment navHostContainerFragment, boolean z10, Continuation continuation) {
        super(2, continuation);
        this.f41613c = l0Var;
        this.f41614d = navHostContainerFragment;
        this.f41615e = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        y yVar = new y(this.f41613c, this.f41614d, this.f41615e, continuation);
        yVar.f41612b = obj;
        return yVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41611a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            a aVar2 = new a(this.f41614d, this.f41615e, (G) this.f41612b);
            this.f41611a = 1;
            if (this.f41613c.f16135a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }
}
