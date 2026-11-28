package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerFactory {
    private static final java.lang.String LIB_LOADER_CLASS_PATH = "com.apple.android.music.util.LibLoader";

    private MediaPlayerFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.playback.player.MediaPlayer create(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.apple.android.music.playback.player.MediaPlayer r2 = create(r2, r0)
            return r2
    }

    public static com.apple.android.music.playback.player.MediaPlayer create(com.apple.android.music.playback.player.MediaPlayerContext r1, android.os.Handler r2) {
            com.apple.android.music.playback.player.ExoMediaPlayer r0 = new com.apple.android.music.playback.player.ExoMediaPlayer
            r0.<init>(r1, r2)
            return r0
    }
}
