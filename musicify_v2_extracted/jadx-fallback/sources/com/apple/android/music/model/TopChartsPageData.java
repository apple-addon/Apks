package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartsPageData {

    @com.google.gson.annotations.SerializedName("genre")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreLinkTypeAdapter.class)
    public com.apple.android.music.model.Link selectedTopChartGenre;

    @com.google.gson.annotations.SerializedName("categoryList")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreLinkTypeAdapter.class)
    public com.apple.android.music.model.Link topChartGenreLinks;

    @com.google.gson.annotations.SerializedName("topCharts")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.TopChartsTypeAdapter.class)
    public java.util.List<com.apple.android.music.model.PageModule> topCharts;

    public TopChartsPageData() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.PageModule> getTopCharts() {
            r0 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r0.topCharts
            return r0
    }
}
