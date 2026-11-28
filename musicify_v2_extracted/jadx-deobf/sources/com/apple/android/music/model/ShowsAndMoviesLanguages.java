package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ShowsAndMoviesLanguages implements Serializable {

    @SerializedName("additional")
    private List<Language> additional = Collections.EMPTY_LIST;

    @SerializedName("primary")
    private Language primary;

    public List<Language> getAdditional() {
        return this.additional;
    }

    public Language getPrimary() {
        return this.primary;
    }

    public void setLanguageFromShows(List<Language> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (Language language : list) {
            if (language.isPrimary()) {
                this.primary = language;
                list.remove(language);
                break;
            }
        }
        if (this.primary == null) {
            this.primary = list.get(0);
        }
        this.additional = list;
    }
}
