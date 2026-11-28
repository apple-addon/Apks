package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RecommendedFriendsResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.model.social.ChildrenTypeAdapter.class)
    com.apple.android.music.model.PageModule recommendedFriends;

    public RecommendedFriendsResponse() {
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
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            com.apple.android.music.model.PageModule r1 = r3.recommendedFriends
            int r1 = r1.getItemCount()
            r0.<init>(r1)
            r1 = 0
        Lc:
            com.apple.android.music.model.PageModule r2 = r3.recommendedFriends
            int r2 = r2.getItemCount()
            if (r1 >= r2) goto L24
            com.apple.android.music.model.PageModule r2 = r3.recommendedFriends
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r1)
            java.lang.String r2 = r2.getId()
            r0.add(r2)
            int r1 = r1 + 1
            goto Lc
        L24:
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.recommendedFriends
            return r0
    }
}
