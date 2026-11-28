package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ContinuousPlaybackState {
    public static final int OFF = 1;
    public static final int ON = 2;
    public static final int ON_CONTENT_UNSUPPORTED = 3;
    public static final int UNSET = 0;
}
