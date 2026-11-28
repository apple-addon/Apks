package com.apple.android.music.model.search;

import com.apple.android.music.model.BaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VoiceSearchResponse extends BaseResponse {

    @SerializedName("data")
    private List<VoiceSearchData> dataList;

    public List<VoiceSearchData> getDataList() {
        return this.dataList;
    }
}
