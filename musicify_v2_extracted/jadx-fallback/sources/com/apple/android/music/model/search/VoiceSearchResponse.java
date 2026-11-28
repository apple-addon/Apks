package com.apple.android.music.model.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VoiceSearchResponse extends com.apple.android.music.model.BaseResponse {

    @com.google.gson.annotations.SerializedName("data")
    private java.util.List<com.apple.android.music.model.search.VoiceSearchData> dataList;

    public VoiceSearchResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.search.VoiceSearchData> getDataList() {
            r0 = this;
            java.util.List<com.apple.android.music.model.search.VoiceSearchData> r0 = r0.dataList
            return r0
    }
}
