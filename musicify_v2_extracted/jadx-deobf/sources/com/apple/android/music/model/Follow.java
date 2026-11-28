package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Follow {

    /* JADX INFO: renamed from: id */
    @SerializedName(alternate = {"entityId"}, value = "targetEntityId")
    private String f46772id;

    @SerializedName(alternate = {"entityType"}, value = "targetEntityType")
    private String type;

    public String getId() {
        return this.f46772id;
    }

    public String getType() {
        return this.type;
    }
}
