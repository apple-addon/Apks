package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LiveUrlData {

    @SerializedName("stationId")
    private String stationId;

    @SerializedName("upcomingShows")
    private List<MultiplyRadioShow> upcomingShows = Collections.EMPTY_LIST;

    public String getStationId() {
        return this.stationId;
    }

    public List<? extends RadioShow> getUpcomingShows() {
        return this.upcomingShows;
    }
}
