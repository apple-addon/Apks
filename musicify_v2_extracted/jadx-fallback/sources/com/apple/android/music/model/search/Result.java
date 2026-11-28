package com.apple.android.music.model.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Result {

    @com.google.gson.annotations.SerializedName("entity")
    @com.google.gson.annotations.Expose
    private java.lang.String entity;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("id")
    @com.google.gson.annotations.Expose
    private java.lang.String f45542id;
    private java.lang.String lyricSnippet;

    public Result() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getEntity() {
            r0 = this;
            java.lang.String r0 = r0.entity
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45542id
            return r0
    }

    public java.lang.String getLyricSnippet() {
            r0 = this;
            java.lang.String r0 = r0.lyricSnippet
            return r0
    }

    public void setEntity(java.lang.String r1) {
            r0 = this;
            r0.entity = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45542id = r1
            return
    }
}
