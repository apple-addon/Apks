package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.commerce.fragments.OffersFragment;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import com.apple.android.music.utils.C4175t0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c2 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f39101b;

    public /* synthetic */ c2(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f39100a = i10;
        this.f39101b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f39101b;
        switch (this.f39100a) {
            case 0:
                com.apple.android.medialibrary.results.l userPlaylists = (com.apple.android.medialibrary.results.l) obj;
                HashMap<String, String> map = SelectPlaylistFragment.f38999x;
                kotlin.jvm.internal.l.g(userPlaylists, "userPlaylists");
                SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) componentCallbacksC2867o;
                com.apple.android.medialibrary.results.l lVar = selectPlaylistFragment.f39009k;
                if (lVar != null) {
                    lVar.release();
                }
                selectPlaylistFragment.f39009k = userPlaylists;
                List<CollectionItemView> value = selectPlaylistFragment.s1().getSuggestedPlaylistResultLiveData().getValue();
                if (value != null) {
                    Set<Long> value2 = selectPlaylistFragment.s1().getLibraryUserPlaylistWithAddToPlaylistItem().getValue();
                    SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f39001b;
                    if (selectPlaylistPageController != null) {
                        selectPlaylistPageController.setData(value, userPlaylists, null, value2);
                    }
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                OffersFragment offersFragment = (OffersFragment) componentCallbacksC2867o;
                String str = offersFragment.f40102f;
                if (num != null && num.intValue() == 0) {
                    offersFragment.n1().setPurchaseSuccessful(true);
                }
                break;
            default:
                com.apple.android.music.common.T0 t9 = (com.apple.android.music.common.T0) obj;
                int i10 = BaseMediaApiRoomFragment.f48552f;
                BaseMediaApiRoomFragment baseMediaApiRoomFragment = (BaseMediaApiRoomFragment) componentCallbacksC2867o;
                baseMediaApiRoomFragment.showLoader(false);
                com.apple.android.music.common.U0 u9 = t9.f40702a;
                int i11 = u9 == null ? -1 : BaseMediaApiRoomFragment.a.f48558a[u9.ordinal()];
                if (i11 == 1) {
                    com.apple.android.music.common.T0<Map<String, List<C4175t0<String, SocialProfile>>>> value3 = baseMediaApiRoomFragment.t1().getSocialBadgingLiveResult().getValue();
                    baseMediaApiRoomFragment.z1(t9.f40704c, value3 != null ? value3.f40704c : null);
                } else if (i11 == 2) {
                    baseMediaApiRoomFragment.showNetworkErrorPage();
                } else if (i11 == 3) {
                    baseMediaApiRoomFragment.showResponseErrorPage(false);
                } else if (i11 == 4) {
                    baseMediaApiRoomFragment.showResponseErrorPage(true);
                } else {
                    Objects.toString(t9.f40702a);
                }
                break;
        }
    }
}
