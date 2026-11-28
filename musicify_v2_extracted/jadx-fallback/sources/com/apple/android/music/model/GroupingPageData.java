package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class GroupingPageData {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName(alternate = {"iTunesBrandAdamId"}, value = "id")
    private java.lang.String f45531id;

    @com.google.gson.annotations.SerializedName("languages")
    private com.apple.android.music.model.ShowsAndMoviesLanguages languages;

    @com.google.gson.annotations.SerializedName("links")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenresLinksTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Link> linksPageModule;

    @com.google.gson.annotations.SerializedName("liveURLData")
    com.apple.android.music.model.LiveUrlData liveURLData;

    @com.google.gson.annotations.SerializedName("metricsBase")
    public com.apple.android.music.model.MetricsBase metricsBase;

    @com.google.gson.annotations.SerializedName("musicArtists")
    private java.util.List<java.lang.String> musicArtists;

    @com.google.gson.annotations.SerializedName("otherEpisodes")
    private java.util.List<java.lang.String> otherEpisodes;

    @com.google.gson.annotations.SerializedName("radioLinks")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenresLinksTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Link> radioLinks;

    @com.google.gson.annotations.SerializedName("fcStructure")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.FcStructureTypeAdapter.class)
    private com.apple.android.music.model.PageModule rootPageModule;

    @com.google.gson.annotations.SerializedName("unAvailableContentIds")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.UnavailableContentTypeAdapter.class)
    private java.util.List<java.lang.String> unAvailableContentIds;

    @com.google.gson.annotations.SerializedName("xmerchAdamIds")
    private java.util.List<java.lang.String> xmerchAdamIds;

    public GroupingPageData() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.unAvailableContentIds = r0
            r1.linksPageModule = r0
            r1.radioLinks = r0
            r1.xmerchAdamIds = r0
            return
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45531id
            return r0
    }

    public com.apple.android.music.model.ShowsAndMoviesLanguages getLanguages() {
            r0 = this;
            com.apple.android.music.model.ShowsAndMoviesLanguages r0 = r0.languages
            return r0
    }

    public java.util.List<com.apple.android.music.model.Link> getLinksPageModule() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.linksPageModule
            return r0
    }

    public com.apple.android.music.model.LiveUrlData getLiveURLData() {
            r0 = this;
            com.apple.android.music.model.LiveUrlData r0 = r0.liveURLData
            return r0
    }

    public java.util.List<java.lang.String> getMusicArtists() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.musicArtists
            return r0
    }

    public java.util.List<java.lang.String> getOtherEpisodes() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.otherEpisodes
            return r0
    }

    public java.util.List<com.apple.android.music.model.Link> getRadioLinks() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.radioLinks
            return r0
    }

    public com.apple.android.music.model.PageModule getRootPageModule() {
            r8 = this;
            com.apple.android.music.model.PageModule r0 = r8.rootPageModule
            if (r0 == 0) goto Lb7
            java.util.List r0 = r0.getChildren()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb7
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
            int r2 = r1.getKind()
            r3 = 316(0x13c, float:4.43E-43)
            if (r2 == r3) goto L40
            int r2 = r1.getKind()
            r3 = 326(0x146, float:4.57E-43)
            if (r2 == r3) goto L40
            int r2 = r1.getKind()
            r3 = 317(0x13d, float:4.44E-43)
            if (r2 == r3) goto L40
            int r2 = r1.getKind()
            r3 = 488(0x1e8, float:6.84E-43)
            if (r2 == r3) goto L40
            int r2 = r1.getKind()
            r3 = 489(0x1e9, float:6.85E-43)
            if (r2 != r3) goto Lc
        L40:
            java.util.List r2 = r1.getChildren()
            boolean r2 = r2.isEmpty()
            java.lang.String r3 = "subscriptionCover"
            java.lang.String r4 = "subscriptionHero"
            if (r2 != 0) goto L8d
            java.util.List r1 = r1.getChildren()
            java.util.Iterator r1 = r1.iterator()
        L56:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            int r5 = r2.getItemCount()
            if (r5 <= 0) goto L56
            r5 = 0
            com.apple.android.music.model.CollectionItemView r6 = r2.getItemAtIndex(r5)
            com.apple.android.music.model.CollectionItemView r5 = r2.getItemAtIndex(r5)
            java.lang.String[] r7 = new java.lang.String[]{r4, r3}
            java.lang.String r5 = r5.getImageUrlWithEditorialType(r7)
            boolean r7 = r6 instanceof com.apple.android.music.model.Link
            if (r7 == 0) goto L81
            java.lang.String r5 = r2.getImageUrl()
        L81:
            if (r5 != 0) goto L87
            java.lang.String r5 = r6.getImageUrl()
        L87:
            if (r5 != 0) goto L56
            r1.remove()
            goto L56
        L8d:
            java.util.List r1 = r1.getContentItems()
            java.util.Iterator r1 = r1.iterator()
        L95:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r2 == 0) goto L95
            java.lang.String[] r5 = new java.lang.String[]{r4, r3}
            java.lang.String r5 = r2.getImageUrlWithEditorialType(r5)
            if (r5 != 0) goto Lb1
            java.lang.String r5 = r2.getImageUrl()
        Lb1:
            if (r5 != 0) goto L95
            r1.remove()
            goto L95
        Lb7:
            com.apple.android.music.model.PageModule r8 = r8.rootPageModule
            return r8
    }

    public java.util.List<java.lang.String> getUnAvailableContentIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.unAvailableContentIds
            return r0
    }

    public java.util.List<java.lang.String> getXmerchAdamIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.xmerchAdamIds
            return r0
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45531id = r1
            return
    }

    public void setLiveURLData(com.apple.android.music.model.LiveUrlData r1) {
            r0 = this;
            r0.liveURLData = r1
            return
    }

    public void setRootPageModule(com.apple.android.music.model.PageModule r1) {
            r0 = this;
            r0.rootPageModule = r1
            return
    }
}
