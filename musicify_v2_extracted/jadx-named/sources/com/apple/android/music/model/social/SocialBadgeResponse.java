package com.apple.android.music.model.social;

import android.util.ArrayMap;
import com.apple.android.music.model.CollectionItemView;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialBadgeResponse extends C8236c {

    @SerializedName("badgingMap")
    Map<String, String[]> badgingMap;
    private Map<String, CollectionItemView> storePlatformData = new ArrayMap();

    public Map<String, String[]> getBadgingMap() {
        return this.badgingMap;
    }

    public Map<String, CollectionItemView> getStorePlatformData() {
        return this.storePlatformData;
    }

    public void setBadgingMap(Map<String, String[]> map) {
        this.badgingMap = map;
    }

    public void setStorePlatformData(Map<String, CollectionItemView> map) {
        this.storePlatformData.putAll(map);
    }
}
