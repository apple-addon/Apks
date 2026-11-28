package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PlaybackShuffleMode {
    public static final int SHUFFLE_MODE_INVALID = -1;
    public static final int SHUFFLE_MODE_OFF = 0;
    public static final int SHUFFLE_MODE_SONGS = 1;
}
