package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PushNotificationSetting {

    @com.google.gson.annotations.SerializedName("isEnabled")
    @com.google.gson.annotations.Expose
    private java.lang.Boolean isEnabled;

    @com.google.gson.annotations.SerializedName("name")
    @com.google.gson.annotations.Expose
    private java.lang.String name;

    public PushNotificationSetting() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.Boolean getIsEnabled() {
            r0 = this;
            java.lang.Boolean r0 = r0.isEnabled
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public void setIsEnabled(java.lang.Boolean r1) {
            r0 = this;
            r0.isEnabled = r1
            return
    }

    public void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }
}
