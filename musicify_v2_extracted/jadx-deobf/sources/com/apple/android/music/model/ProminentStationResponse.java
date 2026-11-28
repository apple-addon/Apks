package com.apple.android.music.model;

import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.typeadapter.StorePlatformDataTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ProminentStationResponse extends BaseResponse {

    @SerializedName(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)
    @JsonAdapter(StorePlatformDataTypeAdapterFactory.class)
    private Map<String, CollectionItemView> contentItems = Collections.EMPTY_MAP;

    public Map<String, CollectionItemView> getContentItems() {
        return this.contentItems;
    }
}
