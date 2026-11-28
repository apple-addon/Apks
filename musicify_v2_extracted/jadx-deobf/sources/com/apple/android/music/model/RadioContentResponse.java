package com.apple.android.music.model;

import com.apple.android.music.typeadapter.ContentIdAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioContentResponse extends BaseStorePlatformResponse {

    @SerializedName("contentIds")
    @JsonAdapter(ContentIdAdapter.class)
    private List<String> contentIds = Collections.EMPTY_LIST;

    public List<String> getContentIds() {
        return this.contentIds;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Map<String, CollectionItemView> getContentItems() {
        return getStorePlatformData();
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Collection<String> getItemIds() {
        return this.contentIds;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public PageModule getRootPageModule() {
        return null;
    }
}
