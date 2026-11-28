package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialPlaylistResponse extends com.apple.android.music.model.BaseStorePlatformResponse {
    private java.util.List<java.lang.String> ids;

    public SocialPlaylistResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.ids = r0
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public /* bridge */ /* synthetic */ java.util.Collection getItemIds() {
            r0 = this;
            java.util.List r0 = r0.getItemIds()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.List<java.lang.String> getItemIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.ids
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
