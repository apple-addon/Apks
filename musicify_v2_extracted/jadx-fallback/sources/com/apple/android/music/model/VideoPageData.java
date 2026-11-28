package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VideoPageData extends com.apple.android.music.model.PageModule {

    @com.google.gson.annotations.Expose
    private java.util.List<java.lang.String> moreMusicVideosByArtist;

    @com.google.gson.annotations.Expose
    private java.util.List<java.lang.String> moreMusicVideosInGenre;

    public VideoPageData() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<java.lang.String> getMoreMusicVideosByArtist() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.moreMusicVideosByArtist
            return r0
    }

    public java.util.List<java.lang.String> getMoreMusicVideosInGenre() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.moreMusicVideosInGenre
            return r0
    }
}
