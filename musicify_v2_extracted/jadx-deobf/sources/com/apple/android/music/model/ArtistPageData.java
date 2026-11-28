package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ArtistPageData extends PageData {
    private String artistContainerUrl;
    private String featuredRelease;
    private int featuredReleaseContentType = 0;
    private HeroImage heroImage;
    private PageModule rootPageModule;

    public String getArtistContainerUrl() {
        return this.artistContainerUrl;
    }

    public String getFeaturedRelease() {
        return this.featuredRelease;
    }

    public int getFeaturedReleaseContentType() {
        return this.featuredReleaseContentType;
    }

    public HeroImage getHeroImage() {
        return this.heroImage;
    }

    public PageModule getRootPageModule() {
        return this.rootPageModule;
    }

    public void setArtistContainerUrl(String str) {
        this.artistContainerUrl = str;
    }

    public void setFeaturedRelease(String str) {
        this.featuredRelease = str;
    }

    public void setFeaturedReleaseContentType(int i10) {
        this.featuredReleaseContentType = i10;
    }

    public void setHeroImage(HeroImage heroImage) {
        this.heroImage = heroImage;
    }

    public void setRootPageModule(PageModule pageModule) {
        this.rootPageModule = pageModule;
    }
}
