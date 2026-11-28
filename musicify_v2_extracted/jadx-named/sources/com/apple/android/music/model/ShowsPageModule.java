package com.apple.android.music.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ShowsPageModule extends PageModule {
    private List<CollectionItemView> allViewsShows = new ArrayList();

    public void addCollection(CollectionItemView collectionItemView) {
        this.allViewsShows.add(collectionItemView);
    }

    public void addCollections(List<? extends CollectionItemView> list) {
        this.allViewsShows.addAll(list);
    }

    public void addPageModules(List<PageModule> list) {
        this.allViewsShows.addAll(list);
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public CollectionItemView getItemAtIndex(int i10) {
        return this.allViewsShows.get(i10);
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public int getItemCount() {
        return this.allViewsShows.size();
    }
}
