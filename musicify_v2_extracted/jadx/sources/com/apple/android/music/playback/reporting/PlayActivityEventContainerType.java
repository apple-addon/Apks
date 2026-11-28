package com.apple.android.music.playback.reporting;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PlayActivityEventContainerType {
    public static final int ALBUM = 3;
    public static final int ARTIST = 4;
    public static final int PLAYLIST = 2;
    public static final int RADIO_STATION = 1;
    public static final int SEASON = 5;
    public static final int UNKNOWN = 0;
}
