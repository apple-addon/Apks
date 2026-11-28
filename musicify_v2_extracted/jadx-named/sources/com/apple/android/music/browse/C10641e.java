package com.apple.android.music.browse;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PlaylistCollectionItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.browse.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10641e extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public final List<CollectionItemView> f39533c;

    /* JADX INFO: renamed from: d */
    public final List<String> f39534d;

    /* JADX INFO: renamed from: e */
    public final List<String> f39535e = Arrays.asList("119", "135");

    /* JADX WARN: Multi-variable type inference failed */
    public C10641e(List<String> list, List<? extends CollectionItemView> list2) {
        this.f39533c = list2;
        this.f39534d = list;
        m15253o();
    }

    /* JADX INFO: renamed from: n */
    public static void m15252n(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            CollectionItemView collectionItemView = (CollectionItemView) list.get(i10);
            if (collectionItemView != null && (!(collectionItemView instanceof PlaylistCollectionItem) || !((PlaylistCollectionItem) collectionItemView).isChart())) {
                collectionItemView.setPositionInPlaylist(i10 + 1);
            }
        }
    }

    @Override // com.apple.android.music.common.C12174w0
    public final List<String> getContentIds() {
        return this.f39534d;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f39533c.get(i10);
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f39533c.size();
    }

    @Override // com.apple.android.music.common.C12174w0
    /* JADX INFO: renamed from: m */
    public final void mo8651m(ArrayList arrayList, HashMap map) {
        List<String> list = this.f39534d;
        list.removeAll(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            if (map.containsKey(str)) {
                arrayList2.add((CollectionItemView) map.get(str));
            }
        }
        List<CollectionItemView> list2 = this.f39533c;
        list2.clear();
        list2.addAll(arrayList2);
        m15253o();
    }

    /* JADX INFO: renamed from: o */
    public final void m15253o() {
        List<CollectionItemView> list = this.f39533c;
        if (list.size() == 0) {
            return;
        }
        if (!(list.get(0) instanceof PageModule)) {
            m15252n(list);
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            PageModule pageModule = (PageModule) list.get(i10);
            if (!this.f39535e.contains(pageModule.getId())) {
                m15252n(pageModule.getContentItems());
            }
        }
    }
}
