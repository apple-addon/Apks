package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AcknowledgementResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("com.apple.onboarding.applemusic")
    java.lang.Integer appleMusicAppId;

    public AcknowledgementResponse() {
            r1 = this;
            r1.<init>()
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.appleMusicAppId = r0
            return
    }

    public java.lang.Integer getAppleMusicAppIdValue() {
            r0 = this;
            java.lang.Integer r0 = r0.appleMusicAppId
            return r0
    }
}
