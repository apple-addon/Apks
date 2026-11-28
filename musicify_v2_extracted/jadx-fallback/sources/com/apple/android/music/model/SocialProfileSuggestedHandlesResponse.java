package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileSuggestedHandlesResponse extends Z6.c {

    @com.google.gson.annotations.SerializedName("suggestions")
    public java.util.List<java.lang.String> suggestedHandles;

    public SocialProfileSuggestedHandlesResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.suggestedHandles = r0
            return
    }

    public java.util.List<java.lang.String> getSuggestedHandles() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.suggestedHandles
            return r0
    }
}
