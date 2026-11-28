package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowsResponse extends C8236c {

    @SerializedName("follows")
    private List<Follow> follows;

    public List<Follow> getFollows() {
        return this.follows;
    }
}
