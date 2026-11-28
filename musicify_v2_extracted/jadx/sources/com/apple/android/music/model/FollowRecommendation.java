package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowRecommendation {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("entityId")
    private String f45529id;

    @SerializedName("entityType")
    private String type;

    public String getId() {
        return this.f45529id;
    }

    public String getType() {
        return this.type;
    }
}
