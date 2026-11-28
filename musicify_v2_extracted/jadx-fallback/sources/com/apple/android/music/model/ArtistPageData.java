package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ArtistPageData extends com.apple.android.music.model.PageData {
    private java.lang.String artistContainerUrl;
    private java.lang.String featuredRelease;
    private int featuredReleaseContentType;
    private com.apple.android.music.model.HeroImage heroImage;
    private com.apple.android.music.model.PageModule rootPageModule;

    public ArtistPageData() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.featuredReleaseContentType = r0
            return
    }

    public java.lang.String getArtistContainerUrl() {
            r0 = this;
            java.lang.String r0 = r0.artistContainerUrl
            return r0
    }

    public java.lang.String getFeaturedRelease() {
            r0 = this;
            java.lang.String r0 = r0.featuredRelease
            return r0
    }

    public int getFeaturedReleaseContentType() {
            r0 = this;
            int r0 = r0.featuredReleaseContentType
            return r0
    }

    public com.apple.android.music.model.HeroImage getHeroImage() {
            r0 = this;
            com.apple.android.music.model.HeroImage r0 = r0.heroImage
            return r0
    }

    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.rootPageModule
            return r0
    }

    public void setArtistContainerUrl(java.lang.String r1) {
            r0 = this;
            r0.artistContainerUrl = r1
            return
    }

    public void setFeaturedRelease(java.lang.String r1) {
            r0 = this;
            r0.featuredRelease = r1
            return
    }

    public void setFeaturedReleaseContentType(int r1) {
            r0 = this;
            r0.featuredReleaseContentType = r1
            return
    }

    public void setHeroImage(com.apple.android.music.model.HeroImage r1) {
            r0 = this;
            r0.heroImage = r1
            return
    }

    public void setRootPageModule(com.apple.android.music.model.PageModule r1) {
            r0 = this;
            r0.rootPageModule = r1
            return
    }
}
