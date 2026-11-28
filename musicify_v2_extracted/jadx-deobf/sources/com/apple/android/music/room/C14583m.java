package com.apple.android.music.room;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.room.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14583m extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public PageModule f50002c;

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return 0;
    }

    @Override // com.apple.android.music.common.C12174w0
    public final List<String> getContentIds() {
        return this.f50002c.getContentIds();
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f50002c.getItemAtIndex(i10);
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f50002c.getItemCount();
    }

    @Override // com.apple.android.music.common.C12174w0
    /* JADX INFO: renamed from: m */
    public final void mo8651m(ArrayList arrayList, HashMap map) {
        PageModule pageModule = this.f50002c;
        List<String> contentIds = pageModule.getContentIds();
        contentIds.removeAll(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < contentIds.size(); i10++) {
            String str = contentIds.get(i10);
            if (map.containsKey(str)) {
                arrayList2.add((CollectionItemView) map.get(str));
            }
        }
        pageModule.setContentItems(arrayList2);
    }
}
