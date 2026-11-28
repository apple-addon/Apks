package com.apple.android.music.common.fragment;

import ai.C8531h;
import ai.C8541r;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p149Gj.C1708A;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p298O4.C4386s;
import p355Qj.C4875l0;
import p355Qj.InterfaceC4866h;
import p601da.C18074a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.NavHostContainerFragment$collectPlayActivityFeatureName$1", m24904f = "NavHostContainerFragment.kt", m24905l = {C13449BR.isGreyedOut}, m24906m = "invokeSuspend")
public final class C11907y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42804a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f42805b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4875l0 f42806c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ NavHostContainerFragment f42807d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f42808e;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ NavHostContainerFragment f42809a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f42810b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4052G f42811c;

        public a(NavHostContainerFragment navHostContainerFragment, boolean z10, InterfaceC4052G interfaceC4052G) {
            this.f42809a = navHostContainerFragment;
            this.f42810b = z10;
            this.f42811c = interfaceC4052G;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            List list = (List) obj;
            ArrayList<String> arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                String playActivityFeatureName = null;
                if (!it.hasNext()) {
                    int i10 = C18074a.f58190a;
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : arrayList) {
                        if (str != null && !C1708A.m2860Q(str)) {
                            arrayList2.add(str);
                        }
                    }
                    String strM14454j0 = C10083v.m14454j0(arrayList2, " / ", null, null, null, 62);
                    ActivityC9033t activity = this.f42809a.getActivity();
                    TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
                    if (topNavigationActivity != null) {
                        topNavigationActivity.f42489W0 = strM14454j0;
                    }
                    if (this.f42810b) {
                        C4054H.m6144c(this.f42811c, "cancelling after receiving first value", null);
                    }
                    return Unit.f64582a;
                }
                C4386s c4386s = (C4386s) it.next();
                int i11 = c4386s.f14909b.f14820b.f17135e;
                Bundle bundleM7299a = c4386s.f14915h.m7299a();
                int i12 = C18074a.f58190a;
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
                        Integer numValueOf = bundleM7299a != null ? Integer.valueOf(bundleM7299a.getInt("intent_key_library_detail_pagetype_position", -1)) : null;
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
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(i11);
                        break;
                }
                arrayList.add(playActivityFeatureName);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11907y(C4875l0 c4875l0, NavHostContainerFragment navHostContainerFragment, boolean z10, Continuation continuation) {
        super(2, continuation);
        this.f42806c = c4875l0;
        this.f42807d = navHostContainerFragment;
        this.f42808e = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C11907y c11907y = new C11907y(this.f42806c, this.f42807d, this.f42808e, continuation);
        c11907y.f42805b = obj;
        return c11907y;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11907y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42804a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a(this.f42807d, this.f42808e, (InterfaceC4052G) this.f42805b);
            this.f42804a = 1;
            if (this.f42806c.f16334a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
