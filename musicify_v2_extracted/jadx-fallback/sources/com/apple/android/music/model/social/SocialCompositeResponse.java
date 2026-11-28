package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialCompositeResponse extends Z6.c implements com.apple.android.music.model.PageModuleResponse {
    private static final int MAX_BADGE_COUNT = 3;
    java.util.Collection<java.lang.String> itemIds;
    com.apple.android.music.model.PageModuleResponse pageModuleResponse;
    com.apple.android.music.model.social.SocialBadgeResponse socialBadgeResponse;
    java.util.Map<java.lang.String, java.util.List<java.lang.String>> socialProfileToContentMap;

    public SocialCompositeResponse(com.apple.android.music.model.social.SocialBadgeResponse r1, com.apple.android.music.model.PageModuleResponse r2) {
            r0 = this;
            r0.<init>()
            r0.socialBadgeResponse = r1
            r0.pageModuleResponse = r2
            F.a r1 = new F.a
            r1.<init>()
            r0.socialProfileToContentMap = r1
            java.util.Collection r1 = r0.combineIds()
            r0.itemIds = r1
            return
    }

    private java.util.Collection<java.lang.String> combineIds() {
            r12 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r12.pageModuleResponse
            java.util.Collection r0 = r0.getItemIds()
            if (r0 != 0) goto La
            r12 = 0
            return r12
        La:
            java.util.ArrayList r0 = new java.util.ArrayList
            com.apple.android.music.model.PageModuleResponse r1 = r12.pageModuleResponse
            java.util.Collection r1 = r1.getItemIds()
            r0.<init>(r1)
            com.apple.android.music.model.social.SocialBadgeResponse r1 = r12.socialBadgeResponse
            if (r1 == 0) goto L82
            java.util.Map r1 = r1.getBadgingMap()
            com.apple.android.music.model.PageModuleResponse r2 = r12.pageModuleResponse
            java.util.Map r2 = r2.getAdditionalBadgingMap()
            if (r2 == 0) goto L2c
            if (r1 != 0) goto L29
            r1 = r2
            goto L2c
        L29:
            r1.putAll(r2)
        L2c:
            if (r1 == 0) goto L82
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
        L37:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L7f
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = r1.containsKey(r4)
            if (r5 == 0) goto L37
            java.lang.Object r5 = r1.get(r4)
            java.lang.String[] r5 = (java.lang.String[]) r5
            int r6 = r5.length
            r7 = 0
            r8 = r7
        L52:
            if (r7 >= r6) goto L37
            r9 = r5[r7]
            r10 = 3
            if (r8 != r10) goto L5a
            goto L37
        L5a:
            int r8 = r8 + 1
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10 = r12.socialProfileToContentMap
            boolean r10 = r10.containsKey(r9)
            if (r10 != 0) goto L71
            r2.add(r9)
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10 = r12.socialProfileToContentMap
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r10.put(r9, r11)
        L71:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10 = r12.socialProfileToContentMap
            java.lang.Object r9 = r10.get(r9)
            java.util.List r9 = (java.util.List) r9
            r9.add(r4)
            int r7 = r7 + 1
            goto L52
        L7f:
            r0.addAll(r2)
        L82:
            return r0
    }

    public void associateSocialInfoToContentItem() {
            r6 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r6.pageModuleResponse
            java.util.Map r0 = r0.getContentItems()
            com.apple.android.music.model.social.SocialBadgeResponse r1 = r6.socialBadgeResponse
            java.util.Map r1 = r1.getStorePlatformData()
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2 = r6.socialProfileToContentMap
            if (r2 == 0) goto L5c
            if (r0 == 0) goto L5c
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5c
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.get(r3)
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            if (r4 != 0) goto L36
            if (r1 == 0) goto L36
            java.lang.Object r4 = r1.get(r3)
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
        L36:
            if (r4 == 0) goto L1a
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r5 = r6.socialProfileToContentMap
            java.lang.Object r3 = r5.get(r3)
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
        L44:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L1a
            java.lang.Object r5 = r3.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r5 == 0) goto L44
            r5.addSocialProfile(r4)
            goto L44
        L5c:
            return
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, java.lang.String[]> getAdditionalBadgingMap() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            java.util.Map r0 = r0.getContentItems()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.lang.String getFeaturedContentItemId() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            java.lang.String r0 = r0.getFeaturedContentItemId()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public int getFeaturedContentType() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            int r0 = r0.getFeaturedContentType()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r0 = this;
            java.util.Collection<java.lang.String> r0 = r0.itemIds
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public java.lang.String getPageContentItemId() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            java.lang.String r0 = r0.getPageContentItemId()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public int getPageContentType() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            int r0 = r0.getPageContentType()
            return r0
    }

    public com.apple.android.music.model.PageModuleResponse getPageModuleResponse() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForEpisodeInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForEpisodeInfo()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryAlbumInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForLibraryAlbumInfo()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForLibraryPlaylistInfo()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibrarySongInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForLibrarySongInfo()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryVideoInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForLibraryVideoInfo()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForMatchedAlbumInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForMatchedAlbumInfo()
            return r0
    }

    @Override // com.apple.android.music.model.PageModuleResponse
    public boolean queryForMoviesInfo() {
            r0 = this;
            com.apple.android.music.model.PageModuleResponse r0 = r0.pageModuleResponse
            boolean r0 = r0.queryForMoviesInfo()
            return r0
    }
}
