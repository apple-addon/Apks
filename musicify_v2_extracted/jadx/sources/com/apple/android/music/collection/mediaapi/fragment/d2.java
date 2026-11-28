package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d2 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f39121b;

    public /* synthetic */ d2(BaseActivityFragment baseActivityFragment, int i10) {
        this.f39120a = i10;
        this.f39121b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f39121b;
        switch (this.f39120a) {
            case 0:
                Set playlistWithItemToAdd = (Set) obj;
                HashMap<String, String> map = SelectPlaylistFragment.f38999x;
                kotlin.jvm.internal.l.g(playlistWithItemToAdd, "playlistWithItemToAdd");
                SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) baseActivityFragment;
                List<CollectionItemView> value = selectPlaylistFragment.s1().getSuggestedPlaylistResultLiveData().getValue();
                if (value != null) {
                    com.apple.android.medialibrary.results.l value2 = selectPlaylistFragment.s1().getLibraryUserPlaylistResultLiveData().getValue();
                    SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f39001b;
                    if (selectPlaylistPageController != null) {
                        selectPlaylistPageController.setData(value, value2, null, playlistWithItemToAdd);
                    }
                }
                break;
            default:
                com.apple.android.music.common.T0 t9 = (com.apple.android.music.common.T0) obj;
                int i10 = BaseMediaApiRoomFragment.f48552f;
                com.apple.android.music.common.U0 u9 = t9.f40702a;
                if ((u9 == null ? -1 : BaseMediaApiRoomFragment.a.f48558a[u9.ordinal()]) != 1) {
                    Objects.toString(t9.f40702a);
                } else {
                    BaseMediaApiRoomFragment baseMediaApiRoomFragment = (BaseMediaApiRoomFragment) baseActivityFragment;
                    com.apple.android.music.common.T0 t10 = (com.apple.android.music.common.T0) baseMediaApiRoomFragment.u1().getLiveResult().getValue();
                    if (t10 != null) {
                        baseMediaApiRoomFragment.z1(t10.f40704c, (Map) t9.f40704c);
                    }
                }
                break;
        }
    }
}
