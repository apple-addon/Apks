package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ShowsPageModule extends com.apple.android.music.model.PageModule {
    private java.util.List<com.apple.android.music.model.CollectionItemView> allViewsShows;

    public ShowsPageModule() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.allViewsShows = r0
            return
    }

    public void addCollection(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.allViewsShows
            r0.add(r1)
            return
    }

    public void addCollections(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.allViewsShows
            r0.addAll(r1)
            return
    }

    public void addPageModules(java.util.List<com.apple.android.music.model.PageModule> r1) {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.allViewsShows
            r0.addAll(r1)
            return
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.allViewsShows
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public int getItemCount() {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.allViewsShows
            int r0 = r0.size()
            return r0
    }
}
