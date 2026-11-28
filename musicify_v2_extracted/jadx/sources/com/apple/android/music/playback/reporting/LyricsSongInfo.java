package com.apple.android.music.playback.reporting;

import Dk.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface LyricsSongInfo {
    long getAdamId();

    a getAvailableTiming();

    int getDuration();

    String getLanguage();

    String getLyricsId();

    long getQueueId();

    boolean isTimingLineType();
}
