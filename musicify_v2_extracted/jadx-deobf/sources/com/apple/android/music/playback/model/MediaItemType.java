package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MediaItemType {
    public static final int MOVIE = 3;
    public static final int MUSIC_VIDEO = 2;
    public static final int SONG = 1;
    public static final int TRAILER = 7;
    public static final int TV_EPISODE = 4;
    public static final int UNKNOWN = 0;
    public static final int UPLOADED_AUDIO = 5;
    public static final int UPLOADED_VIDEO = 6;
}
