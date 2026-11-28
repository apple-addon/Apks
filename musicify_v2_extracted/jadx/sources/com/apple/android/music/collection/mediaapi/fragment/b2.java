package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.commerce.fragments.OffersFragment;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b2 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39093b;

    public /* synthetic */ b2(Object obj, int i10) {
        this.f39092a = i10;
        this.f39093b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f39093b;
        switch (this.f39092a) {
            case 0:
                List suggestedPlaylists = (List) obj;
                HashMap<String, String> map = SelectPlaylistFragment.f38999x;
                kotlin.jvm.internal.l.g(suggestedPlaylists, "suggestedPlaylists");
                if (!suggestedPlaylists.isEmpty()) {
                    SelectPlaylistFragment selectPlaylistFragment = (SelectPlaylistFragment) obj2;
                    com.apple.android.medialibrary.results.l value = selectPlaylistFragment.s1().getLibraryUserPlaylistResultLiveData().getValue();
                    Set<Long> value2 = selectPlaylistFragment.s1().getLibraryUserPlaylistWithAddToPlaylistItem().getValue();
                    SelectPlaylistPageController selectPlaylistPageController = selectPlaylistFragment.f39001b;
                    if (selectPlaylistPageController != null) {
                        selectPlaylistPageController.setData(suggestedPlaylists, value, null, value2);
                    }
                }
                break;
            case 1:
                FuseSkuDetails fuseSkuDetails = (FuseSkuDetails) obj;
                kotlin.jvm.internal.l.d(fuseSkuDetails);
                ((OffersFragment) obj2).q1(fuseSkuDetails);
                break;
            default:
                int i10 = BaseActivity.f41145R0;
                BaseActivity baseActivity = (BaseActivity) obj2;
                baseActivity.getClass();
                if (((Boolean) obj).booleanValue()) {
                    baseActivity.P0();
                }
                break;
        }
    }
}
