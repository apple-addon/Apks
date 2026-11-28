package com.apple.android.music.collection.mediaapi.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.profiles.AppleCuratorViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39651a;

    public /* synthetic */ x(int i10) {
        this.f39651a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f39651a) {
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
