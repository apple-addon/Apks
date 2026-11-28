package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectActivityFeedResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("likesData")
    private java.util.Map<java.lang.String, java.lang.Boolean> likesData;
    private com.apple.android.music.model.ConnectPostData postData;

    @com.google.gson.annotations.SerializedName("activities")
    private java.util.List<com.apple.android.music.model.ConnectPost> posts;

    @com.google.gson.annotations.SerializedName("recommendedEntities")
    private java.util.List<com.apple.android.music.model.FollowRecommendation> recommendedEntities;

    @com.google.gson.annotations.SerializedName("unavailableContent")
    private java.util.Map<java.lang.String, java.lang.Boolean> unavailableContent;

    public ConnectActivityFeedResponse() {
            r2 = this;
            r2.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r2.likesData = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.posts = r1
            r2.unavailableContent = r0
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
            r8 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        Lb:
            java.util.List<com.apple.android.music.model.ConnectPost> r3 = r8.posts
            int r3 = r3.size()
            if (r2 >= r3) goto L5e
            java.util.List<com.apple.android.music.model.ConnectPost> r3 = r8.posts
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.model.ConnectPost r3 = (com.apple.android.music.model.ConnectPost) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 3
            r4.<init>(r5)
            com.apple.android.music.model.ConnectPost$PostTarget r5 = r3.getTarget()
            if (r5 == 0) goto L32
            com.apple.android.music.model.ConnectPost$PostTarget r5 = r3.getTarget()
            java.lang.String r5 = r5.getId()
            r4.add(r5)
        L32:
            r4.trimToSize()
            java.util.Iterator r5 = r4.iterator()
        L39:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L50
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map<java.lang.String, java.lang.Boolean> r7 = r8.unavailableContent
            boolean r6 = r7.containsKey(r6)
            if (r6 == 0) goto L39
            r1.add(r3)
        L50:
            int r5 = r4.size()
            if (r5 <= 0) goto L5b
            r3.contentIds = r4
            r0.addAll(r4)
        L5b:
            int r2 = r2 + 1
            goto Lb
        L5e:
            java.util.Iterator r1 = r1.iterator()
        L62:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L74
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.ConnectPost r2 = (com.apple.android.music.model.ConnectPost) r2
            java.util.List<com.apple.android.music.model.ConnectPost> r3 = r8.posts
            r3.remove(r2)
            goto L62
        L74:
            return r0
    }

    public java.util.Map<java.lang.String, java.lang.Boolean> getLikesData() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r0.likesData
            return r0
    }

    public java.util.List<com.apple.android.music.model.FollowRecommendation> getRecommendedEntities() {
            r0 = this;
            java.util.List<com.apple.android.music.model.FollowRecommendation> r0 = r0.recommendedEntities
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r2 = this;
            com.apple.android.music.model.ConnectPostData r0 = r2.postData
            if (r0 != 0) goto Ld
            com.apple.android.music.model.ConnectPostData r0 = new com.apple.android.music.model.ConnectPostData
            java.util.List<com.apple.android.music.model.ConnectPost> r1 = r2.posts
            r0.<init>(r1)
            r2.postData = r0
        Ld:
            com.apple.android.music.model.ConnectPostData r2 = r2.postData
            return r2
    }

    public java.util.Map<java.lang.String, java.lang.Boolean> getUnavailableContent() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r0.unavailableContent
            return r0
    }

    public boolean hasRecommendedEntities() {
            r0 = this;
            java.util.List<com.apple.android.music.model.FollowRecommendation> r0 = r0.recommendedEntities
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
