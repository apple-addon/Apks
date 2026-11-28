package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileAdditionalSettingsResponse extends C8236c {

    @SerializedName("listeningToSettings")
    public SocialProfileAdditionalSettings additionalSettings;

    public SocialProfileAdditionalSettings getAdditionalSettings() {
        return this.additionalSettings;
    }

    public void setAdditionalSettings(SocialProfileAdditionalSettings socialProfileAdditionalSettings) {
        this.additionalSettings = socialProfileAdditionalSettings;
    }
}
