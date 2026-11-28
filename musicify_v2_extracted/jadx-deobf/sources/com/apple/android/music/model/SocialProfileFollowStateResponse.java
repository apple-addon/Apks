package com.apple.android.music.model;

import com.apple.android.music.typeadapter.SocialProfileIdsToFollowStateMapTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileFollowStateResponse extends C8236c {

    @SerializedName("followStates")
    @JsonAdapter(SocialProfileIdsToFollowStateMapTypeAdapter.class)
    private Map<String, SocialProfileStatus> followStates;

    public Map<String, SocialProfileStatus> getFollowStates() {
        return this.followStates;
    }
}
