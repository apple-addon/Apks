package com.apple.android.music.model;

import Z6.c;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowsResponse extends c {

    @SerializedName("follows")
    private List<Follow> follows;

    public List<Follow> getFollows() {
        return this.follows;
    }
}
