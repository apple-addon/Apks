package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomData {

    @com.google.gson.annotations.SerializedName("selectedChart")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.TopChartRoomTypeAdapter.class)
    private com.apple.android.music.model.PageModule chartRoom;

    @com.google.gson.annotations.SerializedName("metricsBase")
    @com.google.gson.annotations.Expose
    private com.apple.android.music.model.MetricsBase metricsBase;

    @com.google.gson.annotations.SerializedName("genre")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreLinkTypeAdapter.class)
    public com.apple.android.music.model.Link selectedTopChartGenre;

    @com.google.gson.annotations.SerializedName("categoryList")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreLinkTypeAdapter.class)
    public com.apple.android.music.model.Link topChartGenreLinks;

    public TopChartRoomData() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.model.PageModule getChartRoom() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.chartRoom
            return r0
    }

    public com.apple.android.music.model.MetricsBase getMetricsBase() {
            r0 = this;
            com.apple.android.music.model.MetricsBase r0 = r0.metricsBase
            return r0
    }
}
