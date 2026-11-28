package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseStorePlatformResponse extends Z6.c implements com.apple.android.music.model.PageModuleResponse {
    public static final int PAGE_SHELF_ITEM_SIZE = 8;
    public static final java.lang.String PRODUCT_KEY = "productItem";
    private java.util.Map<java.lang.String, java.lang.String[]> additionalBadgingMap;

    @com.google.gson.annotations.SerializedName(alternate = {"results"}, value = "storePlatformData")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.StorePlatformDataTypeAdapterFactory.class)
    private java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> storePlatformData;

    public BaseStorePlatformResponse() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.storePlatformData = r0
            r0 = 0
            r1.additionalBadgingMap = r0
            return
    }

    public BaseStorePlatformResponse(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r2) {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r0 = 0
            r1.additionalBadgingMap = r0
            r1.storePlatformData = r2
            return
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, java.lang.String[]> getAdditionalBadgingMap() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r0.additionalBadgingMap
            return r0
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.storePlatformData
            return r0
    }

    public java.lang.String getFeaturedContentItemId() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getFeaturedContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.Collection<java.lang.String> getItemIds() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.lang.String getPageContentItemId() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getPageContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getStorePlatformData() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.storePlatformData
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForEpisodeInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean queryForLibraryAlbumInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean queryForLibraryPlaylistInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibrarySongInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryVideoInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForMatchedAlbumInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForMoviesInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void setAdditionalBadgingMap(java.util.Map<java.lang.String, java.lang.String[]> r1) {
            r0 = this;
            r0.additionalBadgingMap = r1
            return
    }
}
