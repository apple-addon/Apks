package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ShowsAndMoviesLanguages implements java.io.Serializable {

    @com.google.gson.annotations.SerializedName("additional")
    private java.util.List<com.apple.android.music.model.Language> additional;

    @com.google.gson.annotations.SerializedName("primary")
    private com.apple.android.music.model.Language primary;

    public ShowsAndMoviesLanguages() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.additional = r0
            return
    }

    public java.util.List<com.apple.android.music.model.Language> getAdditional() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Language> r0 = r0.additional
            return r0
    }

    public com.apple.android.music.model.Language getPrimary() {
            r0 = this;
            com.apple.android.music.model.Language r0 = r0.primary
            return r0
    }

    public void setLanguageFromShows(java.util.List<com.apple.android.music.model.Language> r4) {
            r3 = this;
            if (r4 == 0) goto L32
            int r0 = r4.size()
            if (r0 <= 0) goto L32
            java.util.Iterator r0 = r4.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.Language r1 = (com.apple.android.music.model.Language) r1
            boolean r2 = r1.isPrimary()
            if (r2 == 0) goto Lc
            r3.primary = r1
            r4.remove(r1)
        L23:
            com.apple.android.music.model.Language r0 = r3.primary
            if (r0 != 0) goto L30
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            com.apple.android.music.model.Language r0 = (com.apple.android.music.model.Language) r0
            r3.primary = r0
        L30:
            r3.additional = r4
        L32:
            return
    }
}
