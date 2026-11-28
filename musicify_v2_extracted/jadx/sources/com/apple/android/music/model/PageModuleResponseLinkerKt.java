package com.apple.android.music.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¨\u0006\f"}, d2 = {"linkContentItems", "T", "Lcom/apple/android/music/model/PageModuleResponse;", "(Lcom/apple/android/music/model/PageModuleResponse;)Lcom/apple/android/music/model/PageModuleResponse;", "linkItems", "", "module", "Lcom/apple/android/music/model/PageModule;", "items", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "SV_DataModel_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageModuleResponseLinkerKt {
    public static final <T extends PageModuleResponse> T linkContentItems(T t9) {
        Map<String, CollectionItemView> contentItems;
        l.g(t9, "<this>");
        PageModule rootPageModule = t9.getRootPageModule();
        if (rootPageModule == null || (contentItems = t9.getContentItems()) == null) {
            return t9;
        }
        linkItems(rootPageModule, contentItems);
        return t9;
    }

    private static final void linkItems(PageModule pageModule, Map<String, ? extends CollectionItemView> map) {
        List<String> contentIds = pageModule.getContentIds();
        l.d(contentIds);
        if (!contentIds.isEmpty()) {
            ArrayList arrayList = new ArrayList(contentIds.size());
            Iterator<String> it = contentIds.iterator();
            while (it.hasNext()) {
                CollectionItemView collectionItemView = map.get(it.next());
                if (collectionItemView != null) {
                    arrayList.add(collectionItemView);
                }
            }
            pageModule.setContentItems(arrayList);
        }
        for (PageModule pageModule2 : pageModule.getChildren()) {
            l.d(pageModule2);
            linkItems(pageModule2, map);
        }
    }
}
