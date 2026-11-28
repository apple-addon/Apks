package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10970d2 implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40297a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f40298b;

    public /* synthetic */ C10970d2(BaseActivityFragment baseActivityFragment, int i10) {
        this.f40297a = i10;
        this.f40298b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f40298b;
        switch (this.f40297a) {
            case 0:
                Set playlistWithItemToAdd = (Set) obj;
                HashMap<String, String> map = SelectPlaylistFragment.f40174x;
                C19981l.m26525g(playlistWithItemToAdd, "playlistWithItemToAdd");
                SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) baseActivityFragment;
                List<CollectionItemView> value = selectPlaylistFragment.m15552s1().getSuggestedPlaylistResultLiveData().getValue();
                if (value != null) {
                    AbstractC10525l value2 = selectPlaylistFragment.m15552s1().getLibraryUserPlaylistResultLiveData().getValue();
                    SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f40176b;
                    if (selectPlaylistPageController != null) {
                        selectPlaylistPageController.setData(value, value2, null, playlistWithItemToAdd);
                    }
                }
                break;
            default:
                C11590T0 c11590t0 = (C11590T0) obj;
                int i10 = BaseMediaApiRoomFragment.f49910f;
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                if ((enumC11592U0 == null ? -1 : BaseMediaApiRoomFragment.C14527a.f49916a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(c11590t0.f41890a);
                } else {
                    BaseMediaApiRoomFragment baseMediaApiRoomFragment = (BaseMediaApiRoomFragment) baseActivityFragment;
                    C11590T0 c11590t1 = (C11590T0) baseMediaApiRoomFragment.mo16836u1().getLiveResult().getValue();
                    if (c11590t1 != null) {
                        baseMediaApiRoomFragment.mo16837z1(c11590t1.f41892c, (Map) c11590t0.f41892c);
                    }
                }
                break;
        }
    }
}
