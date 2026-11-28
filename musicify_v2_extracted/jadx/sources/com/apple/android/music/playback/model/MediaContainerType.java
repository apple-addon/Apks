package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MediaContainerType {
    public static final int ALBUM = 1;
    public static final int ARTIST = 4;
    public static final int CONTINUOUS_PLAYBACK = 6;
    public static final int NONE = 0;
    public static final int PLAYLIST = 2;
    public static final int RADIO_STATION = 3;
    public static final int SEASON = 5;
}
