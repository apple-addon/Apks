package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Follow {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName(alternate = {"entityId"}, value = "targetEntityId")
    private java.lang.String f45528id;

    @com.google.gson.annotations.SerializedName(alternate = {"entityType"}, value = "targetEntityType")
    private java.lang.String type;

    public Follow() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45528id
            return r0
    }

    public java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }
}
