package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExplicitSettingViewModel extends androidx.lifecycle.AndroidViewModel {
    private java.lang.Boolean currentExplicitSettingUsed;

    public ExplicitSettingViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.currentExplicitSettingUsed = r1
            return
    }

    public java.lang.Boolean getCurrentExplicitSettingUsed() {
            r0 = this;
            java.lang.Boolean r0 = r0.currentExplicitSettingUsed
            return r0
    }

    public void setCurrentExplicitSettingUsed(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.currentExplicitSettingUsed = r1
            return
    }
}
