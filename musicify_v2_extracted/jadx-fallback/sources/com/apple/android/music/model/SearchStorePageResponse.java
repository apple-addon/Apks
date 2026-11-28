package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchStorePageResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.PageModuleResponse {
    public static final java.lang.String FIELDS = "fields";
    public static final int MAX_RESULTS = 3;
    public static final java.lang.String SEARCH_TERM = "searchTerm";

    @com.google.gson.annotations.SerializedName("pageData")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SearchStoreTypeAdapter.class)
    private com.apple.android.music.model.SearchStorePageData searchStorePageData;

    public SearchStorePageResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.SearchStorePageData r0 = new com.apple.android.music.model.SearchStorePageData
            r0.<init>()
            r1.searchStorePageData = r0
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public /* bridge */ /* synthetic */ java.util.Collection getItemIds() {
            r0 = this;
            java.util.LinkedHashSet r0 = r0.getItemIds()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.LinkedHashSet<java.lang.String> getItemIds() {
            r6 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.List r1 = r6.getStoreResults()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.search.StoreResults r2 = (com.apple.android.music.model.search.StoreResults) r2
            java.util.List r2 = r2.getResults()
            int r3 = r2.size()
            int r4 = r6.getMaxResults()
            int r3 = java.lang.Math.min(r3, r4)
            r4 = 0
        L2a:
            if (r4 >= r3) goto Ld
            java.lang.Object r5 = r2.get(r4)
            com.apple.android.music.model.search.Result r5 = (com.apple.android.music.model.search.Result) r5
            java.lang.String r5 = r5.getId()
            r0.add(r5)
            int r4 = r4 + 1
            goto L2a
        L3c:
            return r0
    }

    public int getMaxResults() {
            r0 = this;
            r0 = 3
            return r0
    }

    public com.google.gson.internal.LinkedTreeMap getMetrics() {
            r2 = this;
            com.apple.android.music.model.SearchStorePageData r2 = r2.searchStorePageData
            if (r2 == 0) goto L1b
            com.apple.android.music.model.search.PageData r2 = r2.pageData
            if (r2 == 0) goto L1b
            com.google.gson.internal.LinkedTreeMap<java.lang.String, java.lang.Object> r2 = r2.metrics
            if (r2 == 0) goto L1b
            java.lang.String r0 = "fields"
            java.lang.Object r1 = r2.get(r0)
            if (r1 == 0) goto L1b
            java.lang.Object r2 = r2.get(r0)
            com.google.gson.internal.LinkedTreeMap r2 = (com.google.gson.internal.LinkedTreeMap) r2
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public com.apple.android.music.model.MetricsBase getMetricsBase() {
            r0 = this;
            com.apple.android.music.model.SearchStorePageData r0 = r0.searchStorePageData
            if (r0 == 0) goto Ld
            com.apple.android.music.model.search.PageData r0 = r0.pageData
            if (r0 == 0) goto Ld
            com.apple.android.music.model.MetricsBase r0 = r0.getMetricsBase()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public int getPageContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public /* bridge */ /* synthetic */ com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.SearchStorePageData r0 = r0.getRootPageModule()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.SearchStorePageData getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.SearchStorePageData r0 = r0.searchStorePageData
            return r0
    }

    public java.lang.String getSearchTermFromMetrics() {
            r2 = this;
            com.google.gson.internal.LinkedTreeMap r2 = r2.getMetrics()
            if (r2 == 0) goto L15
            java.lang.String r0 = "searchTerm"
            java.lang.Object r1 = r2.get(r0)
            if (r1 == 0) goto L15
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L15:
            r2 = 0
            return r2
    }

    public java.util.List<com.apple.android.music.model.search.StoreResults> getStoreResults() {
            r1 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            com.apple.android.music.model.SearchStorePageData r1 = r1.searchStorePageData
            if (r1 == 0) goto Lf
            com.apple.android.music.model.search.PageData r1 = r1.pageData
            if (r1 == 0) goto Lf
            java.util.List r1 = r1.getBubbles()
            return r1
        Lf:
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForEpisodeInfo() {
            r0 = this;
            r0 = 1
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
    public boolean queryForLibraryVideoInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForMoviesInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
