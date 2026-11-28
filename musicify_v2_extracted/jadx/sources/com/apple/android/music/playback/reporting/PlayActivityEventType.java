package com.apple.android.music.playback.reporting;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PlayActivityEventType {
    public static final int LYRIC_DISPLAY = 2;
    public static final int PLAY_END = 0;
    public static final int PLAY_START = 1;
}
