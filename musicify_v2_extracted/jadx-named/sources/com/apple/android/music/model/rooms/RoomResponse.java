package com.apple.android.music.model.rooms;

import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.MetricsBase;
import com.apple.android.music.model.MetricsBaseResponse;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PageModuleResponse;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RoomResponse extends BaseStorePlatformResponse implements PageModuleResponse, MetricsBaseResponse {

    @SerializedName("pageData")
    @JsonAdapter(RoomTypeAdapter.class)
    private final RoomPageData pageData = new RoomPageData();

    public String getComponentName() {
        return this.pageData.componentName;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Collection<String> getItemIds() {
        return this.pageData.rootModule.getContentIds();
    }

    @Override // com.apple.android.music.model.MetricsBaseResponse
    public MetricsBase getResponseMetricBase() {
        return this.pageData.metricsBase;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public PageModule getRootPageModule() {
        return this.pageData.rootModule;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryAlbumInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibrarySongInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryVideoInfo() {
        return true;
    }

    public boolean shouldShowAsTracklist() {
        return this.pageData.shouldShowAsTracklist;
    }
}
