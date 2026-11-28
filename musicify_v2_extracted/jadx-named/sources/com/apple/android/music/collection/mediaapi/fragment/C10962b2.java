package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.commerce.fragments.OffersFragment;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10962b2 implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40268a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40269b;

    public /* synthetic */ C10962b2(Object obj, int i10) {
        this.f40268a = i10;
        this.f40269b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40269b;
        switch (this.f40268a) {
            case 0:
                List suggestedPlaylists = (List) obj;
                HashMap<String, String> map = SelectPlaylistFragment.f40174x;
                C19981l.m26525g(suggestedPlaylists, "suggestedPlaylists");
                if (!suggestedPlaylists.isEmpty()) {
                    SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) obj2;
                    AbstractC10525l value = selectPlaylistFragment.m15552s1().getLibraryUserPlaylistResultLiveData().getValue();
                    Set<Long> value2 = selectPlaylistFragment.m15552s1().getLibraryUserPlaylistWithAddToPlaylistItem().getValue();
                    SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f40176b;
                    if (selectPlaylistPageController != null) {
                        selectPlaylistPageController.setData(suggestedPlaylists, value, null, value2);
                    }
                }
                break;
            case 1:
                FuseSkuDetails fuseSkuDetails = (FuseSkuDetails) obj;
                C19981l.m26522d(fuseSkuDetails);
                ((OffersFragment) obj2).m15693q1(fuseSkuDetails);
                break;
            default:
                int i10 = BaseActivity.f42337R0;
                BaseActivity baseActivity = (BaseActivity) obj2;
                baseActivity.getClass();
                if (((Boolean) obj).booleanValue()) {
                    baseActivity.m15970P0();
                }
                break;
        }
    }
}
