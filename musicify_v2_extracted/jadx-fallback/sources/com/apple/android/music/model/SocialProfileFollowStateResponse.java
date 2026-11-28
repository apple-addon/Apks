package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileFollowStateResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("followStates")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SocialProfileIdsToFollowStateMapTypeAdapter.class)
    private java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> followStates;

    public SocialProfileFollowStateResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> getFollowStates() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> r0 = r0.followStates
            return r0
    }
}
