package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowRecommendationsResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("recommendedEntities")
    private java.util.List<com.apple.android.music.model.FollowRecommendation> follows;
    private com.apple.android.music.model.PageModule rootPageModule;

    public FollowRecommendationsResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.follows = r0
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

    public java.util.List<com.apple.android.music.model.FollowRecommendation> getFollows() {
            r0 = this;
            java.util.List<com.apple.android.music.model.FollowRecommendation> r0 = r0.follows
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.apple.android.music.model.FollowRecommendation> r1 = r3.follows
            int r1 = r1.size()
            r0.<init>(r1)
            java.util.List<com.apple.android.music.model.FollowRecommendation> r1 = r3.follows
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.FollowRecommendation r2 = (com.apple.android.music.model.FollowRecommendation) r2
            java.lang.String r2 = r2.getId()
            r0.add(r2)
            goto L11
        L25:
            com.apple.android.music.model.PageModule r3 = r3.rootPageModule
            r3.setContentIds(r0)
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r2 = this;
            com.apple.android.music.model.PageModule r0 = r2.rootPageModule
            java.lang.String r1 = "Followed Genres"
            r0.setTitle(r1)
            com.apple.android.music.model.PageModule r2 = r2.rootPageModule
            return r2
    }
}
