package com.apple.android.music.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.common.O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UpsellViewModel extends AndroidViewModel {
    private O0 bannerDS;

    public UpsellViewModel(Application application) {
        super(application);
    }

    public O0 getBannerDS() {
        return this.bannerDS;
    }

    public void invalidateResponse() {
        this.bannerDS = null;
    }

    public void setBannerDS(O0 o10) {
        this.bannerDS = o10;
    }
}
