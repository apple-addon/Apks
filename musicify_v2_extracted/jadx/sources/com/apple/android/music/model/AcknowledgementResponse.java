package com.apple.android.music.model;

import Z6.c;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AcknowledgementResponse extends c {

    @SerializedName("com.apple.onboarding.applemusic")
    Integer appleMusicAppId = 0;

    public Integer getAppleMusicAppIdValue() {
        return this.appleMusicAppId;
    }
}
