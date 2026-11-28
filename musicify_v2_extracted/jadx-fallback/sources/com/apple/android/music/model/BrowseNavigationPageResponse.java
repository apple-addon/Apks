package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BrowseNavigationPageResponse extends com.apple.android.music.model.BaseStorePlatformResponse implements com.apple.android.music.model.GroupingPageDataInterface {

    @com.google.gson.annotations.SerializedName("pageData")
    private com.apple.android.music.model.BrowseNavigationGroupingPageData pageData;

    public BrowseNavigationPageResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = new com.apple.android.music.model.BrowseNavigationGroupingPageData
            r0.<init>()
            r1.pageData = r0
            return
    }

    private static void collectItemIds(com.apple.android.music.model.PageModule r1, java.util.Set<java.lang.String> r2) {
            java.util.List r0 = r1.getContentIds()
            r2.addAll(r0)
            java.util.List r1 = r1.getChildren()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            collectItemIds(r0, r2)
            goto Lf
        L1f:
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    public com.apple.android.music.model.BrowseNavigationGroupingPageData getGroupingPageData() {
            r0 = this;
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r1 = this;
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = r1.pageData
            if (r0 != 0) goto L7
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
        L7:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.BrowseNavigationGroupingPageData r1 = r1.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            collectItemIds(r1, r0)
            return r0
    }

    public com.apple.android.music.model.Link getLinkForPath(java.lang.String r4) {
            r3 = this;
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = r3.pageData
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
            com.apple.android.music.model.BrowseNavigationGroupingPageData r3 = r3.pageData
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

    public java.util.List<com.apple.android.music.model.Link> getLinks() {
            r0 = this;
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = r0.pageData
            java.util.List r0 = r0.getLinksPageModule()
            return r0
    }

    @Override // com.apple.android.music.model.GroupingPageDataInterface
    public com.apple.android.music.model.GroupingPageData getPageData() {
            r0 = this;
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.BrowseNavigationGroupingPageData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            return r0
    }
}
