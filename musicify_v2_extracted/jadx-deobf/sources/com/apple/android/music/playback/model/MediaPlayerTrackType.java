package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MediaPlayerTrackType {
    public static final int TRACK_TYPE_AUDIO = 1;
    public static final int TRACK_TYPE_CLOSED_CAPTION = 3;
    public static final int TRACK_TYPE_SUBTITLE = 4;
    public static final int TRACK_TYPE_VIDEO = 2;
}
