package com.apple.android.music.playback.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MediaPlayerControllerFactory {
    public MediaPlayerControllerFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.playback.controller.MediaPlayerController createDummyLocalController() {
            com.apple.android.music.playback.controller.DummyMediaPlayerController r0 = new com.apple.android.music.playback.controller.DummyMediaPlayerController
            r0.<init>()
            return r0
    }

    public static com.apple.android.music.playback.controller.MediaPlayerController createLocalController() {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.apple.android.music.playback.controller.MediaPlayerController r0 = createLocalController(r0)
            return r0
    }

    public static com.apple.android.music.playback.controller.MediaPlayerController createLocalController(android.os.Handler r1) {
            if (r1 == 0) goto L8
            com.apple.android.music.playback.controller.LocalMediaPlayerController r0 = new com.apple.android.music.playback.controller.LocalMediaPlayerController
            r0.<init>(r1)
            return r0
        L8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "eventHandler cannot be null"
            r1.<init>(r0)
            throw r1
    }

    public static com.apple.android.music.playback.controller.SimpleMediaPlayerController createSimpleController() {
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController
            r0.<init>()
            return r0
    }

    public static com.apple.android.music.playback.controller.SimpleMediaPlayerController createSimpleController(com.apple.android.music.playback.player.MediaPlayerContext r1) {
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController
            r0.<init>(r1)
            return r0
    }
}
