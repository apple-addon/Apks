package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends com.apple.android.music.common.C3466g {
    public q(java.lang.String r5, com.apple.android.music.model.TopChartsPageResponse r6) {
            r4 = this;
            r0 = 1
            r4.<init>()
            com.apple.android.music.common.J r1 = new com.apple.android.music.common.J
            com.apple.android.music.model.CommonHeaderCollectionItem r2 = new com.apple.android.music.model.CommonHeaderCollectionItem
            r2.<init>(r5)
            r1.<init>(r2, r0)
            com.apple.android.music.browse.e r5 = new com.apple.android.music.browse.e
            com.apple.android.music.model.PageModule r2 = r6.getRootPageModule()
            java.util.List r2 = r2.getContentIds()
            com.apple.android.music.model.PageModule r6 = r6.getRootPageModule()
            java.util.List r6 = r6.getChildren()
            r5.<init>(r2, r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 2
            com.apple.android.music.common.w0[] r2 = new com.apple.android.music.common.w0[r2]
            r3 = 0
            r2[r3] = r1
            r2[r0] = r5
            java.util.List r5 = java.util.Arrays.asList(r2)
            r6.<init>(r5)
            r4.f41620c = r6
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
