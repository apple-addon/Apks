package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchPersonalizedStoreResponse extends com.apple.android.music.model.SearchStorePageResponse {

    @com.google.gson.annotations.SerializedName("bubbles")
    @com.google.gson.annotations.Expose
    private java.util.List<com.apple.android.music.model.search.StoreResults> storeResultsList;

    public SearchPersonalizedStoreResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.storeResultsList = r0
            return
    }

    @Override // com.apple.android.music.model.SearchStorePageResponse
    public int getMaxResults() {
            r0 = this;
            java.util.List<com.apple.android.music.model.search.StoreResults> r0 = r0.storeResultsList
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.model.SearchStorePageResponse
    public java.util.List<com.apple.android.music.model.search.StoreResults> getStoreResults() {
            r0 = this;
            java.util.List<com.apple.android.music.model.search.StoreResults> r0 = r0.storeResultsList
            return r0
    }
}
