package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ForYouPageResponse extends com.apple.android.music.model.BaseStorePlatformResponse {
    public static final int PAGE_SHELF_ITEM_SIZE = 16;

    @com.google.gson.annotations.SerializedName("timestamp")
    private java.util.Date date;

    @com.google.gson.annotations.SerializedName("recommendations")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.RecommendationsTypeAdapter.class)
    private com.apple.android.music.model.PageModule pageData;

    @com.google.gson.annotations.SerializedName("socialNetworkData")
    public java.util.List<com.apple.android.music.model.SocialNetwork> socialNetworks;

    public ForYouPageResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void collectItemIds(com.apple.android.music.model.PageModule r3, java.util.Set<java.lang.String> r4) {
            java.util.List r0 = r3.getContentIds()
            java.util.List r1 = r3.getContentIds()
            int r1 = r1.size()
            r2 = 16
            int r1 = java.lang.Math.min(r2, r1)
            r2 = 0
            java.util.List r0 = r0.subList(r2, r1)
            r4.addAll(r0)
            java.util.List r3 = r3.getChildren()
            java.util.Iterator r3 = r3.iterator()
        L22:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            collectItemIds(r0, r4)
            goto L22
        L32:
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    public java.util.Date getDate() {
            r0 = this;
            java.util.Date r0 = r0.date
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r1 = this;
            com.apple.android.music.model.PageModule r0 = r1.pageData
            if (r0 != 0) goto L7
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
        L7:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.PageModule r1 = r1.pageData
            collectItemIds(r1, r0)
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForMatchedAlbumInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    public void removeSocialContent() {
            r3 = this;
            com.apple.android.music.model.PageModule r0 = r3.pageData
            if (r0 == 0) goto L34
            java.util.List r0 = r0.getChildren()
            if (r0 == 0) goto L34
            com.apple.android.music.model.PageModule r3 = r3.pageData
            java.util.List r3 = r3.getChildren()
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            int r1 = r0.getKind()
            r2 = 111(0x6f, float:1.56E-43)
            if (r1 == r2) goto L30
            int r0 = r0.getKind()
            r1 = 113(0x71, float:1.58E-43)
            if (r0 != r1) goto L14
        L30:
            r3.remove()
            goto L14
        L34:
            return
    }

    public void removeSocialUpsell() {
            r2 = this;
            com.apple.android.music.model.PageModule r0 = r2.pageData
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getChildren()
            if (r0 == 0) goto L2b
            com.apple.android.music.model.PageModule r2 = r2.pageData
            java.util.List r2 = r2.getChildren()
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            int r0 = r0.getKind()
            r1 = 112(0x70, float:1.57E-43)
            if (r0 != r1) goto L14
            r2.remove()
        L2b:
            return
    }

    public void replaceSocialFriendRecommendation(com.apple.android.music.model.RecommendedFriendsResponse r5) {
            r4 = this;
            com.apple.android.music.model.PageModule r0 = r5.recommendedFriends
            java.util.List r0 = r0.getContentIds()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L19
            com.apple.android.music.model.PageModule r0 = r5.recommendedFriends
            java.util.List r0 = r0.getContentIds()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            com.apple.android.music.model.PageModule r3 = r5.recommendedFriends
            java.util.List r3 = r3.getContentItems()
            if (r3 == 0) goto L30
            com.apple.android.music.model.PageModule r3 = r5.recommendedFriends
            java.util.List r3 = r3.getContentItems()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L2f
            goto L30
        L2f:
            r1 = r2
        L30:
            com.apple.android.music.model.PageModule r2 = r4.pageData
            if (r2 == 0) goto L6f
            java.util.List r2 = r2.getChildren()
            if (r2 == 0) goto L6f
            if (r0 != 0) goto L6f
            if (r1 != 0) goto L6f
            com.apple.android.music.model.PageModule r4 = r4.pageData
            java.util.List r4 = r4.getChildren()
            java.util.Iterator r4 = r4.iterator()
        L48:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r4.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            int r1 = r0.getKind()
            r2 = 111(0x6f, float:1.56E-43)
            if (r1 != r2) goto L48
            com.apple.android.music.model.PageModule r1 = r5.recommendedFriends
            java.util.List r1 = r1.getContentIds()
            r0.setContentIds(r1)
            com.apple.android.music.model.PageModule r1 = r5.recommendedFriends
            java.util.List r1 = r1.getContentItems()
            r0.setContentItems(r1)
            goto L48
        L6f:
            return
    }
}
