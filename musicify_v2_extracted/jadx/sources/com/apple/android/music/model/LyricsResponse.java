package com.apple.android.music.model;

import Z6.c;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LyricsResponse extends c {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f45533id;

    @SerializedName("lyrics")
    private String lyrics;

    public String getId() {
        return this.f45533id;
    }

    public String getLyrics() {
        return this.lyrics;
    }
}
