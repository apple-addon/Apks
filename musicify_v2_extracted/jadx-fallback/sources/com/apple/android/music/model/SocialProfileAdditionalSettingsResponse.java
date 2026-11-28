package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileAdditionalSettingsResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("listeningToSettings")
    public com.apple.android.music.model.SocialProfileAdditionalSettings additionalSettings;

    public SocialProfileAdditionalSettingsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.model.SocialProfileAdditionalSettings getAdditionalSettings() {
            r0 = this;
            com.apple.android.music.model.SocialProfileAdditionalSettings r0 = r0.additionalSettings
            return r0
    }

    public void setAdditionalSettings(com.apple.android.music.model.SocialProfileAdditionalSettings r1) {
            r0 = this;
            r0.additionalSettings = r1
            return
    }
}
