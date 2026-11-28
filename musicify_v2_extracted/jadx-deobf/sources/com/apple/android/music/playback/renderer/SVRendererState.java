package com.apple.android.music.playback.renderer;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface SVRendererState {
    public static final int ERROR = -1;
    public static final int IDLE = 0;
    public static final int INITIALIZED = 1;
    public static final int PAUSED = 3;
    public static final int STARTED = 2;
    public static final int STOPPED = 4;
}
