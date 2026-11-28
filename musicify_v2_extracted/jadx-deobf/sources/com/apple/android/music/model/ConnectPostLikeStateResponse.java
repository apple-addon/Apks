package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostLikeStateResponse extends C8236c {

    @SerializedName("likesData")
    private Map<String, Boolean> postLikeData;

    public Map<String, Boolean> getPostLikeData() {
        return this.postLikeData;
    }
}
