package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialBadgeResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("badgingMap")
    java.util.Map<java.lang.String, java.lang.String[]> badgingMap;
    private java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> storePlatformData;

    public SocialBadgeResponse() {
            r1 = this;
            r1.<init>()
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            r1.storePlatformData = r0
            return
    }

    public java.util.Map<java.lang.String, java.lang.String[]> getBadgingMap() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r0.badgingMap
            return r0
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getStorePlatformData() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.storePlatformData
            return r0
    }

    public void setBadgingMap(java.util.Map<java.lang.String, java.lang.String[]> r1) {
            r0 = this;
            r0.badgingMap = r1
            return
    }

    public void setStorePlatformData(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.storePlatformData
            r0.putAll(r1)
            return
    }
}
