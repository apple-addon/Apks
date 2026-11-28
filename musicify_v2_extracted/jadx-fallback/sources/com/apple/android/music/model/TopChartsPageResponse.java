package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartsPageResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.PageModuleResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    private com.apple.android.music.model.TopChartsPageData pageData;
    private com.apple.android.music.model.PageModule rootPageModule;

    public TopChartsPageResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            r1.rootPageModule = r0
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
            r6 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.TopChartsPageData r6 = r6.pageData
            java.util.List r6 = r6.getTopCharts()
            java.util.Iterator r6 = r6.iterator()
        Lf:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r6.next()
            com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
            java.util.List r2 = r1.getContentIds()
            int r2 = r2.size()
            r3 = 50
            if (r2 <= r3) goto L4c
            java.lang.String r4 = r1.getId()
            java.lang.String r5 = "119"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L41
            java.util.List r3 = r1.getContentIds()
            r4 = 12
            java.util.List r2 = r3.subList(r4, r2)
            r2.clear()
            goto L4c
        L41:
            java.util.List r4 = r1.getContentIds()
            java.util.List r2 = r4.subList(r3, r2)
            r2.clear()
        L4c:
            java.util.List r1 = r1.getContentIds()
            r0.addAll(r1)
            goto Lf
        L54:
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.lang.String getPageContentItemId() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.TopChartsPageData getPageData() {
            r0 = this;
            com.apple.android.music.model.TopChartsPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r2 = this;
            com.apple.android.music.model.PageModule r0 = r2.rootPageModule
            java.util.List r0 = r0.getChildren()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
            com.apple.android.music.model.PageModule r0 = r2.rootPageModule
            com.apple.android.music.model.TopChartsPageData r1 = r2.pageData
            java.util.List r1 = r1.getTopCharts()
            r0.setChildren(r1)
        L17:
            com.apple.android.music.model.PageModule r2 = r2.rootPageModule
            return r2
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
