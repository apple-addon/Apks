package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowRecommendation {

    /* JADX INFO: renamed from: id */
    @SerializedName("entityId")
    private String f46773id;

    @SerializedName("entityType")
    private String type;

    public String getId() {
        return this.f46773id;
    }

    public String getType() {
        return this.type;
    }
}
