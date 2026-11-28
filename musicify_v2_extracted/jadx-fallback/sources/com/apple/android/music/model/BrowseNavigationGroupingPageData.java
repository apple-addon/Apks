package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BrowseNavigationGroupingPageData extends com.apple.android.music.model.GroupingPageData {

    @com.google.gson.annotations.SerializedName("links")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenresLinksTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Link> linksPageModule;

    @com.google.gson.annotations.SerializedName("radioLinks")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenresLinksTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Link> radioLinks;

    public BrowseNavigationGroupingPageData() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.linksPageModule = r0
            r1.radioLinks = r0
            return
    }

    @Override // com.apple.android.music.model.GroupingPageData
    public java.util.List<com.apple.android.music.model.Link> getLinksPageModule() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.linksPageModule
            return r0
    }

    @Override // com.apple.android.music.model.GroupingPageData
    public java.util.List<com.apple.android.music.model.Link> getRadioLinks() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.radioLinks
            return r0
    }
}
