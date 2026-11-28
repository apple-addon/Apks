package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostResponse extends BaseStorePlatformResponse {

    @SerializedName("activity")
    private ConnectPost post;

    public ConnectPost getPost() {
        return this.post;
    }
}
