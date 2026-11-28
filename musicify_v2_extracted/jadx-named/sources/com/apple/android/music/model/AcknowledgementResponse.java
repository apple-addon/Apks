package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AcknowledgementResponse extends C8236c {

    @SerializedName("com.apple.onboarding.applemusic")
    Integer appleMusicAppId = 0;

    public Integer getAppleMusicAppIdValue() {
        return this.appleMusicAppId;
    }
}
