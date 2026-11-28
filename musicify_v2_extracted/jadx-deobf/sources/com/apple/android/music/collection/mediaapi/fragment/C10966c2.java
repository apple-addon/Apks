package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.commerce.fragments.OffersFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import com.apple.android.music.utils.C15588t0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10966c2 implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40276a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f40277b;

    public /* synthetic */ C10966c2(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f40276a = i10;
        this.f40277b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f40277b;
        switch (this.f40276a) {
            case 0:
                AbstractC10525l userPlaylists = (AbstractC10525l) obj;
                HashMap<String, String> map = SelectPlaylistFragment.f40174x;
                C19981l.m26525g(userPlaylists, "userPlaylists");
                SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) componentCallbacksC9028o;
                AbstractC10525l abstractC10525l = selectPlaylistFragment.f40184k;
                if (abstractC10525l != null) {
                    abstractC10525l.release();
                }
                selectPlaylistFragment.f40184k = userPlaylists;
                List<CollectionItemView> value = selectPlaylistFragment.m15552s1().getSuggestedPlaylistResultLiveData().getValue();
                if (value != null) {
                    Set<Long> value2 = selectPlaylistFragment.m15552s1().getLibraryUserPlaylistWithAddToPlaylistItem().getValue();
                    SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f40176b;
                    if (selectPlaylistPageController != null) {
                        selectPlaylistPageController.setData(value, userPlaylists, null, value2);
                    }
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                OffersFragment offersFragment = (OffersFragment) componentCallbacksC9028o;
                String str = offersFragment.f41282f;
                if (num != null && num.intValue() == 0) {
                    offersFragment.m15691n1().setPurchaseSuccessful(true);
                }
                break;
            default:
                C11590T0 c11590t0 = (C11590T0) obj;
                int i10 = BaseMediaApiRoomFragment.f49910f;
                BaseMediaApiRoomFragment baseMediaApiRoomFragment = (BaseMediaApiRoomFragment) componentCallbacksC9028o;
                baseMediaApiRoomFragment.showLoader(false);
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                int i11 = enumC11592U0 == null ? -1 : BaseMediaApiRoomFragment.C14527a.f49916a[enumC11592U0.ordinal()];
                if (i11 == 1) {
                    C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value3 = baseMediaApiRoomFragment.m18826t1().getSocialBadgingLiveResult().getValue();
                    baseMediaApiRoomFragment.mo16837z1(c11590t0.f41892c, value3 != null ? value3.f41892c : null);
                } else if (i11 == 2) {
                    baseMediaApiRoomFragment.showNetworkErrorPage();
                } else if (i11 == 3) {
                    baseMediaApiRoomFragment.showResponseErrorPage(false);
                } else if (i11 == 4) {
                    baseMediaApiRoomFragment.showResponseErrorPage(true);
                } else {
                    Objects.toString(c11590t0.f41890a);
                }
                break;
        }
    }
}
