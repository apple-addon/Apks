package com.apple.android.music.model;

import Z6.c;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostLikeStateResponse extends c {

    @SerializedName("likesData")
    private Map<String, Boolean> postLikeData;

    public Map<String, Boolean> getPostLikeData() {
        return this.postLikeData;
    }
}
