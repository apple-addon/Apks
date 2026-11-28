package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileSuggestedHandlesResponse extends C8236c {

    @SerializedName("suggestions")
    public List<String> suggestedHandles = Collections.EMPTY_LIST;

    public List<String> getSuggestedHandles() {
        return this.suggestedHandles;
    }
}
