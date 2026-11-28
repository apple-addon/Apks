package com.apple.android.music.model;

import Z6.c;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileSuggestedHandlesResponse extends c {

    @SerializedName("suggestions")
    public List<String> suggestedHandles = Collections.EMPTY_LIST;

    public List<String> getSuggestedHandles() {
        return this.suggestedHandles;
    }
}
