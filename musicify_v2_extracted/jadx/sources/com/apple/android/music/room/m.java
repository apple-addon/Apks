package com.apple.android.music.room;

import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PageModule f48641c;

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return 0;
    }

    @Override // com.apple.android.music.common.w0
    public final List<String> getContentIds() {
        return this.f48641c.getContentIds();
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f48641c.getItemAtIndex(i10);
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return this.f48641c.getItemCount();
    }

    @Override // com.apple.android.music.common.w0
    public final void m(ArrayList arrayList, HashMap map) {
        PageModule pageModule = this.f48641c;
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
