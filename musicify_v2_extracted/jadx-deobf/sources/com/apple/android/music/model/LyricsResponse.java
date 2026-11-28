package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LyricsResponse extends C8236c {

    /* JADX INFO: renamed from: id */
    @SerializedName("id")
    private String f46777id;

    @SerializedName("lyrics")
    private String lyrics;

    public String getId() {
        return this.f46777id;
    }

    public String getLyrics() {
        return this.lyrics;
    }
}
