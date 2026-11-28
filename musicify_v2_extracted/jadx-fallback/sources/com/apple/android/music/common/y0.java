package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends com.apple.android.music.model.PageModule {
    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = super.getItemAtIndex(r1)
            boolean r1 = r0 instanceof com.apple.android.music.model.ItemWrapper
            if (r1 == 0) goto Le
            com.apple.android.music.model.ItemWrapper r0 = (com.apple.android.music.model.ItemWrapper) r0
            com.apple.android.music.model.CollectionItemView r0 = r0.getSourceItem()
        Le:
            r0.getId()
            r0 = 0
            throw r0
    }
}
