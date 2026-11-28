package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Artist extends com.apple.android.music.model.ArtistCollectionItem {
    private java.lang.String artistBio;
    private java.lang.String artistContainerUrl;
    private java.util.List<java.lang.String> artistContemporaries;

    @com.google.gson.annotations.SerializedName("bornOrFormed")
    private java.lang.String bornOrFormed;
    private boolean hasArtistBio;

    @com.google.gson.annotations.SerializedName("hero")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.HeroArtworkTypeAdapter.class)
    protected com.apple.android.music.model.Artwork heroArtwork;

    @com.google.gson.annotations.SerializedName("isGroup")
    private boolean isGroup;

    @com.google.gson.annotations.SerializedName("origin")
    private java.lang.String origin;

    public Artist() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getArtistBio() {
            r0 = this;
            java.lang.String r0 = r0.artistBio
            return r0
    }

    public java.lang.String getArtistContainerUrl() {
            r0 = this;
            java.lang.String r0 = r0.artistContainerUrl
            return r0
    }

    public java.util.List<java.lang.String> getArtistContemporaries(int r2) {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.artistContemporaries
            if (r0 == 0) goto L20
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            goto L20
        Lb:
            if (r2 > 0) goto L10
            java.util.List<java.lang.String> r1 = r1.artistContemporaries
            return r1
        L10:
            java.util.List<java.lang.String> r1 = r1.artistContemporaries
            int r0 = r1.size()
            int r2 = java.lang.Math.min(r0, r2)
            r0 = 0
            java.util.List r1 = r1.subList(r0, r2)
            return r1
        L20:
            r1 = 0
            return r1
    }

    public java.lang.String getBornOrFormed() {
            r0 = this;
            java.lang.String r0 = r0.bornOrFormed
            return r0
    }

    public java.lang.String getHeroArtworkUrl() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.heroArtwork
            if (r0 == 0) goto L7
            java.lang.String r0 = r0.url
            return r0
        L7:
            r0 = 0
            return r0
    }

    public java.lang.String getOrigin() {
            r0 = this;
            java.lang.String r0 = r0.origin
            return r0
    }

    public boolean hasArtistBio() {
            r1 = this;
            boolean r0 = r1.hasArtistBio
            if (r0 == 0) goto L10
            java.lang.String r1 = r1.artistBio
            if (r1 == 0) goto L10
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public boolean isGroup() {
            r0 = this;
            boolean r0 = r0.isGroup
            return r0
    }

    public void setArtistContainerUrl(java.lang.String r1) {
            r0 = this;
            r0.artistContainerUrl = r1
            return
    }
}
