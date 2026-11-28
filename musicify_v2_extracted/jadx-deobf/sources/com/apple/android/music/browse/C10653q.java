package com.apple.android.music.browse;

import com.apple.android.music.common.C11508J;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.TopChartsPageResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: com.apple.android.music.browse.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10653q extends C11909g {
    public C10653q(String str, TopChartsPageResponse topChartsPageResponse) {
        this.f42813c = new ArrayList(Arrays.asList(new C11508J(new CommonHeaderCollectionItem(str), true), new C10641e(topChartsPageResponse.getRootPageModule().getContentIds(), topChartsPageResponse.getRootPageModule().getChildren())));
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // com.apple.android.music.common.C12174w0
    public final void release() {
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}
