package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchStoreFullPageResponse extends com.apple.android.music.model.SearchStorePageResponse {
    public SearchStoreFullPageResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.SearchStorePageResponse
    public int getMaxResults() {
            r2 = this;
            int r0 = super.getMaxResults()
            java.util.List r1 = r2.getStoreResults()
            int r1 = r1.size()
            if (r1 <= 0) goto L17
            java.util.List r2 = r2.getStoreResults()
            int r2 = r2.size()
            return r2
        L17:
            return r0
    }
}
