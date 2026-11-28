package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioShow extends com.apple.android.music.model.BaseContentItem implements com.apple.android.music.model.ItemWrapper {
    private boolean allowRequests;
    private java.lang.String artworkUrl;
    private java.lang.String captionPrefix;
    private java.lang.String curatorId;
    private java.lang.String description;
    private java.util.Date endTime;
    protected java.lang.String heroArtworkUrl;
    private java.util.Date nextStartTime;
    private java.lang.String secondarySubtitle;
    private java.lang.String showHost;
    private java.lang.String showcaseTimeCaption;
    private java.util.Date startTime;
    protected com.apple.android.music.model.CollectionItemView station;

    @com.google.gson.annotations.SerializedName("subTitle")
    private java.lang.String subTitle;

    @com.google.gson.annotations.SerializedName("subtitle")
    private java.lang.String subtitle;
    private java.lang.String title;

    public RadioShow() {
            r1 = this;
            r0 = 9
            r1.<init>(r0)
            java.lang.String r0 = ""
            r1.captionPrefix = r0
            r1.secondarySubtitle = r0
            r1.showcaseTimeCaption = r0
            return
    }

    private void setHeroArtworkUrl(java.lang.String r1) {
            r0 = this;
            r0.heroArtworkUrl = r1
            return
    }

    public java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.artworkUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r2 = this;
            java.util.Date r0 = r2.startTime
            if (r0 == 0) goto L1c
            java.util.Date r0 = r2.endTime
            if (r0 == 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.captionPrefix
            r0.append(r1)
            java.lang.String r2 = r2.showcaseTimeCaption
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L1c:
            java.lang.String r2 = ""
            return r2
    }

    public java.lang.String getCuratorId() {
            r0 = this;
            java.lang.String r0 = r0.curatorId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.description
            return r0
    }

    public java.util.Date getEndTime() {
            r0 = this;
            java.util.Date r0 = r0.endTime
            return r0
    }

    public java.lang.String getHeroArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.heroArtworkUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.url
            if (r0 == 0) goto L13
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L13
            com.apple.android.music.model.Artwork r1 = r1.artwork
            java.lang.String r1 = r1.url
            return r1
        L13:
            java.lang.String r1 = r1.getArtworkUrl()
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r1) {
            r0 = this;
            java.lang.String r0 = r0.getImageUrl()
            return r0
    }

    public java.util.Date getNextStartTime() {
            r0 = this;
            java.util.Date r0 = r0.nextStartTime
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r1 = this;
            java.lang.String r0 = r1.secondarySubtitle
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            goto Le
        Lb:
            java.lang.String r1 = r1.secondarySubtitle
            return r1
        Le:
            java.lang.String r1 = r1.getCaption()
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getShowHost() {
            r0 = this;
            java.lang.String r0 = r0.showHost
            return r0
    }

    public java.lang.String getShowcaseSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.subtitle
            return r0
    }

    @Override // com.apple.android.music.model.ItemWrapper
    public com.apple.android.music.model.CollectionItemView getSourceItem() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.station
            if (r0 == 0) goto L5
            return r0
        L5:
            return r1
    }

    public java.util.Date getStartTime() {
            r0 = this;
            java.util.Date r0 = r0.startTime
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subTitle
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = r1.subtitle
            if (r0 == 0) goto L12
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L12
            java.lang.String r1 = r1.subtitle
            return r1
        L12:
            java.lang.String r1 = r1.showHost
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public boolean isAllowRequests() {
            r0 = this;
            boolean r0 = r0.allowRequests
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void setAllowRequests(boolean r1) {
            r0 = this;
            r0.allowRequests = r1
            return
    }

    public void setArtworkUrl(java.lang.String r1) {
            r0 = this;
            r0.artworkUrl = r1
            r1 = 29
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setCaptionPrefix(java.lang.String r1) {
            r0 = this;
            r0.captionPrefix = r1
            return
    }

    public void setCuratorId(java.lang.String r1) {
            r0 = this;
            r0.curatorId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            r0.description = r1
            r1 = 108(0x6c, float:1.51E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setEndTime(java.util.Date r1) {
            r0 = this;
            r0.endTime = r1
            return
    }

    public void setSecondarySubtitle(java.lang.String r1) {
            r0 = this;
            r0.secondarySubtitle = r1
            return
    }

    public void setShowHost(java.lang.String r1) {
            r0 = this;
            r0.showHost = r1
            r1 = 423(0x1a7, float:5.93E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setShowcaseShow(com.apple.android.music.model.RadioShow r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = r2.getTitle()
            r1.setTitle(r0)
            java.lang.String r0 = r2.getCuratorId()
            r1.setCuratorId(r0)
            java.lang.String r0 = r2.getDescription()
            r1.setDescription(r0)
            java.lang.String r0 = r2.getArtworkUrl()
            r1.setArtworkUrl(r0)
            java.lang.String r0 = r2.getArtworkBGColor()
            r1.setArtworkBGColor(r0)
            java.lang.String r0 = r2.getShowHost()
            r1.setShowHost(r0)
            java.lang.String r0 = r2.getHeroArtworkUrl()
            r1.setHeroArtworkUrl(r0)
            java.lang.String r0 = r2.getArtworkUrl()
            r1.setImageUrl(r0)
            java.util.Date r0 = r2.getStartTime()
            r1.setStartTime(r0)
            java.util.Date r0 = r2.getEndTime()
            r1.setEndTime(r0)
            java.lang.String r2 = r2.getShowcaseSubtitle()
            r1.setSubTitle(r2)
            r1.setShowcaseTimeCaption(r3)
            r1.notifyChange()
            return
    }

    public void setShowcaseTimeCaption(java.lang.String r1) {
            r0 = this;
            r0.showcaseTimeCaption = r1
            return
    }

    public void setStartTime(java.util.Date r1) {
            r0 = this;
            r0.startTime = r1
            return
    }

    public void setStation(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.station = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = r1.subtitle
            if (r0 == 0) goto L7
            r1.subtitle = r2
            return
        L7:
            r1.subTitle = r2
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            r1 = 441(0x1b9, float:6.18E-43)
            r0.notifyPropertyChanged(r1)
            return
    }
}
