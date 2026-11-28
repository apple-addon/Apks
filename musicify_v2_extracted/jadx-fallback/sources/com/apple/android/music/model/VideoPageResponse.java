package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VideoPageResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.PageModuleResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    private com.apple.android.music.model.VideoPageData pageData;

    public VideoPageResponse() {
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
            r2 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.VideoPageData r1 = r2.pageData
            java.util.List r1 = r1.getMoreMusicVideosInGenre()
            if (r1 == 0) goto L16
            com.apple.android.music.model.VideoPageData r1 = r2.pageData
            java.util.List r1 = r1.getMoreMusicVideosInGenre()
            r0.addAll(r1)
        L16:
            com.apple.android.music.model.VideoPageData r1 = r2.pageData
            java.util.List r1 = r1.getMoreMusicVideosByArtist()
            if (r1 == 0) goto L27
            com.apple.android.music.model.VideoPageData r2 = r2.pageData
            java.util.List r2 = r2.getMoreMusicVideosByArtist()
            r0.addAll(r2)
        L27:
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public int getPageContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.VideoPageData getPageData() {
            r0 = this;
            com.apple.android.music.model.VideoPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryVideoInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
