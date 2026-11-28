package com.apple.android.music.lyrics;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticLyricsViewModel extends AndroidViewModel {
    private String[] lyrics;
    private String lyricsId;
    private String[] translations;

    public StaticLyricsViewModel(Application application) {
        super(application);
    }

    public String[] getLyrics() {
        return this.lyrics;
    }

    public String getLyricsId() {
        return this.lyricsId;
    }

    public String[] getTranslations() {
        return this.translations;
    }

    public void setLyrics(String[] strArr, String[] strArr2) {
        this.lyrics = strArr;
        this.translations = strArr2;
    }

    public void setLyricsId(String str) {
        this.lyricsId = str;
    }
}
