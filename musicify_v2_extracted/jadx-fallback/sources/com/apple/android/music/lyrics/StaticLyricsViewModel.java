package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticLyricsViewModel extends androidx.lifecycle.AndroidViewModel {
    private java.lang.String[] lyrics;
    private java.lang.String lyricsId;
    private java.lang.String[] translations;

    public StaticLyricsViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public java.lang.String[] getLyrics() {
            r0 = this;
            java.lang.String[] r0 = r0.lyrics
            return r0
    }

    public java.lang.String getLyricsId() {
            r0 = this;
            java.lang.String r0 = r0.lyricsId
            return r0
    }

    public java.lang.String[] getTranslations() {
            r0 = this;
            java.lang.String[] r0 = r0.translations
            return r0
    }

    public void setLyrics(java.lang.String[] r1, java.lang.String[] r2) {
            r0 = this;
            r0.lyrics = r1
            r0.translations = r2
            return
    }

    public void setLyricsId(java.lang.String r1) {
            r0 = this;
            r0.lyricsId = r1
            return
    }
}
