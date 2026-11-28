package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LiveUrlData {

    @com.google.gson.annotations.SerializedName("stationId")
    private java.lang.String stationId;

    @com.google.gson.annotations.SerializedName("upcomingShows")
    private java.util.List<com.apple.android.music.model.MultiplyRadioShow> upcomingShows;

    public LiveUrlData() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.upcomingShows = r0
            return
    }

    public java.lang.String getStationId() {
            r0 = this;
            java.lang.String r0 = r0.stationId
            return r0
    }

    public java.util.List<? extends com.apple.android.music.model.RadioShow> getUpcomingShows() {
            r0 = this;
            java.util.List<com.apple.android.music.model.MultiplyRadioShow> r0 = r0.upcomingShows
            return r0
    }
}
