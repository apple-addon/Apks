package com.apple.android.music.browse;

import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PlaylistCollectionItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<CollectionItemView> f38366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<String> f38367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f38368e = Arrays.asList("119", "135");

    /* JADX WARN: Multi-variable type inference failed */
    public e(List<String> list, List<? extends CollectionItemView> list2) {
        this.f38366c = list2;
        this.f38367d = list;
        o();
    }

    public static void n(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            CollectionItemView collectionItemView = (CollectionItemView) list.get(i10);
            if (collectionItemView != null && (!(collectionItemView instanceof PlaylistCollectionItem) || !((PlaylistCollectionItem) collectionItemView).isChart())) {
                collectionItemView.setPositionInPlaylist(i10 + 1);
            }
        }
    }

    @Override // com.apple.android.music.common.w0
    public final List<String> getContentIds() {
        return this.f38367d;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f38366c.get(i10);
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return this.f38366c.size();
    }

    @Override // com.apple.android.music.common.w0
    public final void m(ArrayList arrayList, HashMap map) {
        List<String> list = this.f38367d;
        list.removeAll(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            if (map.containsKey(str)) {
                arrayList2.add((CollectionItemView) map.get(str));
            }
        }
        List<CollectionItemView> list2 = this.f38366c;
        list2.clear();
        list2.addAll(arrayList2);
        o();
    }

    public final void o() {
        List<CollectionItemView> list = this.f38366c;
        if (list.size() == 0) {
            return;
        }
        if (!(list.get(0) instanceof PageModule)) {
            n(list);
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            PageModule pageModule = (PageModule) list.get(i10);
            if (!this.f38368e.contains(pageModule.getId())) {
                n(pageModule.getContentItems());
            }
        }
    }
}
