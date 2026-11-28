package com.apple.android.music.model;

import com.apple.android.music.typeadapter.GenresLinksTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BrowseNavigationGroupingPageData extends GroupingPageData {

    @SerializedName("links")
    @JsonAdapter(GenresLinksTypeAdapter.class)
    private List<Link> linksPageModule;

    @SerializedName("radioLinks")
    @JsonAdapter(GenresLinksTypeAdapter.class)
    private List<Link> radioLinks;

    public BrowseNavigationGroupingPageData() {
        List<Link> list = Collections.EMPTY_LIST;
        this.linksPageModule = list;
        this.radioLinks = list;
    }

    @Override // com.apple.android.music.model.GroupingPageData
    public List<Link> getLinksPageModule() {
        return this.linksPageModule;
    }

    @Override // com.apple.android.music.model.GroupingPageData
    public List<Link> getRadioLinks() {
        return this.radioLinks;
    }
}
