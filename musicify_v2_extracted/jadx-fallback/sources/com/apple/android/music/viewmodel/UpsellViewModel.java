package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UpsellViewModel extends androidx.lifecycle.AndroidViewModel {
    private com.apple.android.music.common.O0 bannerDS;

    public UpsellViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public com.apple.android.music.common.O0 getBannerDS() {
            r0 = this;
            com.apple.android.music.common.O0 r0 = r0.bannerDS
            return r0
    }

    public void invalidateResponse() {
            r1 = this;
            r0 = 0
            r1.bannerDS = r0
            return
    }

    public void setBannerDS(com.apple.android.music.common.O0 r1) {
            r0 = this;
            r0.bannerDS = r1
            return
    }
}
