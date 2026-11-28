package com.apple.android.music.model.rooms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RoomResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.PageModuleResponse, com.apple.android.music.model.MetricsBaseResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.model.rooms.RoomTypeAdapter.class)
    private final com.apple.android.music.model.rooms.RoomPageData pageData;

    public RoomResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.rooms.RoomPageData r0 = new com.apple.android.music.model.rooms.RoomPageData
            r0.<init>()
            r1.pageData = r0
            return
    }

    public java.lang.String getComponentName() {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = r0.pageData
            java.lang.String r0 = r0.componentName
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.rootModule
            java.util.List r0 = r0.getContentIds()
            return r0
    }

    @Override // com.apple.android.music.model.MetricsBaseResponse
    public com.apple.android.music.model.MetricsBase getResponseMetricBase() {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = r0.pageData
            com.apple.android.music.model.MetricsBase r0 = r0.metricsBase
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.rootModule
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

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibrarySongInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryVideoInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean shouldShowAsTracklist() {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = r0.pageData
            boolean r0 = r0.shouldShowAsTracklist
            return r0
    }
}
