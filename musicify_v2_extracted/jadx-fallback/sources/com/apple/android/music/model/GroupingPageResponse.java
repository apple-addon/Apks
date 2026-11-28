package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class GroupingPageResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.GroupingPageDataInterface {
    public static final int PAGE_SHELF_ITEM_SIZE = 28;

    @com.google.gson.annotations.SerializedName("pageData")
    private com.apple.android.music.model.GroupingPageData pageData;

    public GroupingPageResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.GroupingPageData r0 = new com.apple.android.music.model.GroupingPageData
            r0.<init>()
            r1.pageData = r0
            return
    }

    private static void collectItemIds(com.apple.android.music.model.PageModule r3, java.util.Set<java.lang.String> r4) {
            if (r3 == 0) goto L34
            java.util.List r0 = r3.getContentIds()
            java.util.List r1 = r3.getContentIds()
            int r1 = r1.size()
            r2 = 28
            int r1 = java.lang.Math.min(r2, r1)
            r2 = 0
            java.util.List r0 = r0.subList(r2, r1)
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

    private void collectPlaylistIds(java.util.Set<java.lang.String> r6) {
            r5 = this;
            java.util.Map r0 = r5.getStorePlatformData()
            com.apple.android.music.model.GroupingPageData r1 = r5.getPageData()
            java.lang.String r1 = r1.getId()
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L8d
            boolean r1 = r0 instanceof com.apple.android.music.model.Editor
            r2 = 28
            r3 = 0
            if (r1 == 0) goto L58
            r1 = r0
            com.apple.android.music.model.Editor r1 = (com.apple.android.music.model.Editor) r1
            com.apple.android.music.model.Editor$BrandType r1 = r1.getBrandType()
            com.apple.android.music.model.Editor$BrandType r4 = com.apple.android.music.model.Editor.BrandType.SHOW
            if (r1 == r4) goto L2e
            com.apple.android.music.model.GroupingPageData r1 = r5.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            if (r1 != 0) goto L58
        L2e:
            java.util.Map r0 = r5.getStorePlatformData()
            com.apple.android.music.model.GroupingPageData r5 = r5.getPageData()
            java.lang.String r5 = r5.getId()
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.model.Editor r5 = (com.apple.android.music.model.Editor) r5
            java.util.List r0 = r5.getPlaylistIds()
            java.util.List r5 = r5.getPlaylistIds()
            int r5 = r5.size()
            int r5 = java.lang.Math.min(r2, r5)
            java.util.List r5 = r0.subList(r3, r5)
            r6.addAll(r5)
            return
        L58:
            boolean r0 = r0 instanceof com.apple.android.music.model.Curator
            if (r0 == 0) goto L8d
            com.apple.android.music.model.GroupingPageData r0 = r5.pageData
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            if (r0 != 0) goto L8d
            java.util.Map r0 = r5.getStorePlatformData()
            com.apple.android.music.model.GroupingPageData r5 = r5.getPageData()
            java.lang.String r5 = r5.getId()
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.model.Curator r5 = (com.apple.android.music.model.Curator) r5
            java.util.List r0 = r5.getPlaylistIds()
            java.util.List r5 = r5.getPlaylistIds()
            int r5 = r5.size()
            int r5 = java.lang.Math.min(r2, r5)
            java.util.List r5 = r0.subList(r3, r5)
            r6.addAll(r5)
        L8d:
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
            com.apple.android.music.model.GroupingPageData r1 = r2.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            if (r1 == 0) goto L16
            com.apple.android.music.model.GroupingPageData r1 = r2.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            collectItemIds(r1, r0)
        L16:
            r2.collectPlaylistIds(r0)
            return r0
    }

    public com.apple.android.music.model.Link getLinkForPath(java.lang.String r4) {
            r3 = this;
            com.apple.android.music.model.GroupingPageData r0 = r3.pageData
            if (r0 == 0) goto L44
            java.util.List r0 = r0.getLinksPageModule()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.Link r1 = (com.apple.android.music.model.Link) r1
            java.lang.String r2 = r1.getPath()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto Lc
            return r1
        L23:
            com.apple.android.music.model.GroupingPageData r3 = r3.pageData
            java.util.List r3 = r3.getRadioLinks()
            java.util.Iterator r3 = r3.iterator()
        L2d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.Link r0 = (com.apple.android.music.model.Link) r0
            java.lang.String r1 = r0.getPath()
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L2d
            return r0
        L44:
            r3 = 0
            return r3
    }

    public com.apple.android.music.model.MetricsBase getMetricBase() {
            r0 = this;
            com.apple.android.music.model.GroupingPageData r0 = r0.pageData
            com.apple.android.music.model.MetricsBase r0 = r0.metricsBase
            return r0
    }

    @Override // com.apple.android.music.model.GroupingPageDataInterface
    public com.apple.android.music.model.GroupingPageData getPageData() {
            r0 = this;
            com.apple.android.music.model.GroupingPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r1 = this;
            com.apple.android.music.model.GroupingPageData r0 = r1.pageData
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            if (r0 == 0) goto L1b
            com.apple.android.music.model.GroupingPageData r0 = r1.pageData
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto L1b
            com.apple.android.music.model.GroupingPageData r1 = r1.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            return r1
        L1b:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibrarySongInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
