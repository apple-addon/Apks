package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ArtistPageResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtistPageDataTypeAdapter.class)
    private com.apple.android.music.model.ArtistPageData pageData;

    public ArtistPageResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    private void collectArtistItemIds(com.apple.android.music.model.Artist r1, java.util.Set<java.lang.String> r2) {
            r0 = this;
            if (r1 == 0) goto L12
            r0 = 0
            java.util.List r0 = r1.getArtistContemporaries(r0)
            if (r0 == 0) goto L12
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L12
            r2.addAll(r0)
        L12:
            return
    }

    private static void collectItemIds(com.apple.android.music.model.PageModule r3, java.util.Set<java.lang.String> r4) {
            if (r3 == 0) goto L34
            java.util.List r0 = r3.getContentIds()
            int r0 = r0.size()
            java.util.List r1 = r3.getContentIds()
            r2 = 8
            int r0 = java.lang.Math.min(r2, r0)
            r2 = 0
            java.util.List r0 = r1.subList(r2, r0)
            r4.addAll(r0)
            java.util.List r3 = r3.getChildren()
            java.util.Iterator r3 = r3.iterator()
        L24:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            collectItemIds(r0, r4)
            goto L24
        L34:
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.lang.String getFeaturedContentItemId() {
            r0 = this;
            com.apple.android.music.model.ArtistPageData r0 = r0.pageData
            java.lang.String r0 = r0.getFeaturedRelease()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public int getFeaturedContentType() {
            r0 = this;
            com.apple.android.music.model.ArtistPageData r0 = r0.pageData
            int r0 = r0.getFeaturedReleaseContentType()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r3 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.ArtistPageData r1 = r3.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            collectItemIds(r1, r0)
            java.util.Map r1 = r3.getStorePlatformData()
            com.apple.android.music.model.ArtistPageData r2 = r3.pageData
            java.lang.String r2 = r2.getId()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.model.Artist r1 = (com.apple.android.music.model.Artist) r1
            r3.collectArtistItemIds(r1, r0)
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public int getPageContentType() {
            r0 = this;
            r0 = 6
            return r0
    }

    public com.apple.android.music.model.ArtistPageData getPageData() {
            r0 = this;
            com.apple.android.music.model.ArtistPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.ArtistPageData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryAlbumInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
