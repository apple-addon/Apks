package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.profiles.AppleCuratorViewModel;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11170x implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40829a;

    public /* synthetic */ C11170x(int i10) {
        this.f40829a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f40829a) {
            case 0:
                return new MutableLiveData();
            case 1:
                return ListenNowViewModel.mInflectionPtsResult_delegate$lambda$4();
            case 2:
                return AppleCuratorViewModel.getPageResponse$lambda$0();
            case 3:
                return "Error loading social room";
            default:
                return Integer.valueOf(R.drawable.placeholder_playlist_new);
        }
    }
}
