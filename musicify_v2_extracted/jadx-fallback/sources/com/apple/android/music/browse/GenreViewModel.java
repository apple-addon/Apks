package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class GenreViewModel extends androidx.lifecycle.AndroidViewModel {
    java.util.List<com.apple.android.music.model.PageModule> pageData;

    public GenreViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public java.util.List<com.apple.android.music.model.PageModule> getPageData() {
            r0 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r0.pageData
            return r0
    }

    public void setPageData(java.util.List<com.apple.android.music.model.PageModule> r1) {
            r0 = this;
            r0.pageData = r1
            return
    }
}
