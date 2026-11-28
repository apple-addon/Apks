package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowsResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("follows")
    private java.util.List<com.apple.android.music.model.Follow> follows;

    public FollowsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.Follow> getFollows() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Follow> r0 = r0.follows
            return r0
    }
}
