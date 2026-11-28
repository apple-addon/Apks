package com.apple.android.music.common;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;

/* JADX INFO: renamed from: com.apple.android.music.common.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12178y0 extends PageModule {
    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView itemAtIndex = super.getItemAtIndex(i10);
        if (itemAtIndex instanceof ItemWrapper) {
            itemAtIndex = ((ItemWrapper) itemAtIndex).getSourceItem();
        }
        itemAtIndex.getId();
        throw null;
    }
}
