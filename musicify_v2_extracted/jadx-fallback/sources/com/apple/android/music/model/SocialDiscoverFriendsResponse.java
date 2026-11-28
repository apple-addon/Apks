package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialDiscoverFriendsResponse extends com.apple.android.music.model.BaseResponse {

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.DiscoverFriendsContactRecommendationTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Contact> friends;

    public SocialDiscoverFriendsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.Contact> getFriends() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Contact> r0 = r0.friends
            return r0
    }
}
