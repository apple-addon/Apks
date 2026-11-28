package com.apple.android.music.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.common.C11558O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UpsellViewModel extends AndroidViewModel {
    private C11558O0 bannerDS;

    public UpsellViewModel(Application application) {
        super(application);
    }

    public C11558O0 getBannerDS() {
        return this.bannerDS;
    }

    public void invalidateResponse() {
        this.bannerDS = null;
    }

    public void setBannerDS(C11558O0 c11558o0) {
        this.bannerDS = c11558o0;
    }
}
