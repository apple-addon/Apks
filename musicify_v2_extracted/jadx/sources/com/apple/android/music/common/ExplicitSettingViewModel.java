package com.apple.android.music.common;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExplicitSettingViewModel extends AndroidViewModel {
    private Boolean currentExplicitSettingUsed;

    public ExplicitSettingViewModel(Application application) {
        super(application);
        this.currentExplicitSettingUsed = null;
    }

    public Boolean getCurrentExplicitSettingUsed() {
        return this.currentExplicitSettingUsed;
    }

    public void setCurrentExplicitSettingUsed(boolean z10) {
        this.currentExplicitSettingUsed = Boolean.valueOf(z10);
    }
}
