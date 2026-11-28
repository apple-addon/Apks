package com.apple.android.music.model.search;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Result {

    @SerializedName("entity")
    @Expose
    private String entity;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private String f45542id;
    private String lyricSnippet;

    public String getEntity() {
        return this.entity;
    }

    public String getId() {
        return this.f45542id;
    }

    public String getLyricSnippet() {
        return this.lyricSnippet;
    }

    public void setEntity(String str) {
        this.entity = str;
    }

    public void setId(String str) {
        this.f45542id = str;
    }
}
