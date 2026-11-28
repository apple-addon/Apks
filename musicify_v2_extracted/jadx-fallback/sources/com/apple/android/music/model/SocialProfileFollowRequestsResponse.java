package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileFollowRequestsResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("followRequests")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SocialProfileFollowRequestsTypeAdapter.class)
    public java.util.List<java.lang.String> followRequests;

    @com.google.gson.annotations.SerializedName("next")
    public java.lang.String nextPageUrl;

    public SocialProfileFollowRequestsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.followRequests
            return r0
    }
}
