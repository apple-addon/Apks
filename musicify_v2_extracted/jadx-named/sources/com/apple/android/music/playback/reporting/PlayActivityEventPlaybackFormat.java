package com.apple.android.music.playback.reporting;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PlayActivityEventPlaybackFormat {
    public static final int SPATIAL = 2;
    public static final int STEREO = 1;
    public static final int UNKNOWN = 0;
}
