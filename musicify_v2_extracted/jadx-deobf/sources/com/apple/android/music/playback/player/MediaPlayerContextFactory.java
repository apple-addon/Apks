package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerContextFactory {
    private MediaPlayerContextFactory() {
    }

    public static MediaPlayerContext createPlayerContext() {
        return new AppMediaPlayerContext();
    }
}
