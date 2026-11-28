package com.apple.android.music.common;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends PageModule {
    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView itemAtIndex = super.getItemAtIndex(i10);
        if (itemAtIndex instanceof ItemWrapper) {
            itemAtIndex = ((ItemWrapper) itemAtIndex).getSourceItem();
        }
        itemAtIndex.getId();
        throw null;
    }
}
