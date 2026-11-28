package com.apple.android.music.model;

import Z6.c;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileAdditionalSettingsResponse extends c {

    @SerializedName("listeningToSettings")
    public SocialProfileAdditionalSettings additionalSettings;

    public SocialProfileAdditionalSettings getAdditionalSettings() {
        return this.additionalSettings;
    }

    public void setAdditionalSettings(SocialProfileAdditionalSettings socialProfileAdditionalSettings) {
        this.additionalSettings = socialProfileAdditionalSettings;
    }
}
