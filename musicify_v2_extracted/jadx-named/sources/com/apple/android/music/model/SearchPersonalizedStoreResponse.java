package com.apple.android.music.model;

import com.apple.android.music.model.search.StoreResults;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchPersonalizedStoreResponse extends SearchStorePageResponse {

    @SerializedName("bubbles")
    @Expose
    private List<StoreResults> storeResultsList = Collections.EMPTY_LIST;

    @Override // com.apple.android.music.model.SearchStorePageResponse
    public int getMaxResults() {
        return this.storeResultsList.size();
    }

    @Override // com.apple.android.music.model.SearchStorePageResponse
    public List<StoreResults> getStoreResults() {
        return this.storeResultsList;
    }
}
