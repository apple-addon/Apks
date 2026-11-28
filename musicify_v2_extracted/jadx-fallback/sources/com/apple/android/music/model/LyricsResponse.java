package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LyricsResponse extends Z6.c {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("id")
    private java.lang.String f45533id;

    @com.google.gson.annotations.SerializedName("lyrics")
    private java.lang.String lyrics;

    public LyricsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45533id
            return r0
    }

    public java.lang.String getLyrics() {
            r0 = this;
            java.lang.String r0 = r0.lyrics
            return r0
    }
}
