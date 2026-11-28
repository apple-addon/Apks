package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchStoreFullPageResponse extends SearchStorePageResponse {
    @Override // com.apple.android.music.model.SearchStorePageResponse
    public int getMaxResults() {
        return getStoreResults().size() > 0 ? getStoreResults().size() : super.getMaxResults();
    }
}
