package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.PageModuleResponse, com.apple.android.music.model.MetricsBaseResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    public com.apple.android.music.model.TopChartRoomData pageData;

    public TopChartRoomResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r0 = this;
            com.apple.android.music.model.TopChartRoomData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.getChartRoom()
            java.util.List r0 = r0.getContentIds()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public int getPageContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.MetricsBaseResponse
    public com.apple.android.music.model.MetricsBase getResponseMetricBase() {
            r0 = this;
            com.apple.android.music.model.TopChartRoomData r0 = r0.pageData
            com.apple.android.music.model.MetricsBase r0 = r0.getMetricsBase()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.TopChartRoomData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.getChartRoom()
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
}
