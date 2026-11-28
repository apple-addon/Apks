package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchStorePageData extends com.apple.android.music.model.PageModule {
    public static final int MAX_RESULTS_PER_SECTION = 3;
    public com.apple.android.music.model.search.PageData pageData;

    public SearchStorePageData() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.PageModule
    public java.util.List<java.lang.String> getContentIds() {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.search.PageData r1 = r5.pageData
            if (r1 == 0) goto L49
            java.util.List r1 = r1.getBubbles()
            if (r1 == 0) goto L49
            com.apple.android.music.model.search.PageData r5 = r5.pageData
            java.util.List r5 = r5.getBubbles()
            java.util.Iterator r5 = r5.iterator()
        L19:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r5.next()
            com.apple.android.music.model.search.StoreResults r1 = (com.apple.android.music.model.search.StoreResults) r1
            java.util.List r2 = r1.getResults()
            int r2 = r2.size()
            r3 = 3
            int r2 = java.lang.Math.min(r3, r2)
            r3 = 0
        L33:
            if (r3 >= r2) goto L19
            java.util.List r4 = r1.getResults()
            java.lang.Object r4 = r4.get(r3)
            com.apple.android.music.model.search.Result r4 = (com.apple.android.music.model.search.Result) r4
            java.lang.String r4 = r4.getId()
            r0.add(r4)
            int r3 = r3 + 1
            goto L33
        L49:
            return r0
    }

    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            return r0
    }
}
