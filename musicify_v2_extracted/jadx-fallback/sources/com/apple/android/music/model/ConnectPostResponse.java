package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("activity")
    private com.apple.android.music.model.ConnectPost post;

    public ConnectPostResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.model.ConnectPost getPost() {
            r0 = this;
            com.apple.android.music.model.ConnectPost r0 = r0.post
            return r0
    }
}
