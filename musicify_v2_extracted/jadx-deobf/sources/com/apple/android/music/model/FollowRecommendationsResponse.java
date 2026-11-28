package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FollowRecommendationsResponse extends BaseStorePlatformResponse {

    @SerializedName("recommendedEntities")
    private List<FollowRecommendation> follows = Collections.EMPTY_LIST;
    private PageModule rootPageModule = new PageModule();

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Map<String, CollectionItemView> getContentItems() {
        return getStorePlatformData();
    }

    public List<FollowRecommendation> getFollows() {
        return this.follows;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Collection<String> getItemIds() {
        ArrayList arrayList = new ArrayList(this.follows.size());
        Iterator<FollowRecommendation> it = this.follows.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        this.rootPageModule.setContentIds(arrayList);
        return arrayList;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public PageModule getRootPageModule() {
        this.rootPageModule.setTitle("Followed Genres");
        return this.rootPageModule;
    }
}
