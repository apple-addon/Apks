package com.apple.android.music.browse;

import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.J;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.TopChartsPageResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends C3466g {
    public q(String str, TopChartsPageResponse topChartsPageResponse) {
        this.f41620c = new ArrayList(Arrays.asList(new J(new CommonHeaderCollectionItem(str), true), new e(topChartsPageResponse.getRootPageModule().getContentIds(), topChartsPageResponse.getRootPageModule().getChildren())));
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(Z6.f.a aVar) {
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a aVar) {
    }
}
