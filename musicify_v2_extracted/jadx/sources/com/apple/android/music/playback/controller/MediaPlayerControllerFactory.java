package com.apple.android.music.playback.controller;

import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.playback.player.MediaPlayerContext;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MediaPlayerControllerFactory {
    public static MediaPlayerController createDummyLocalController() {
        return new DummyMediaPlayerController();
    }

    public static MediaPlayerController createLocalController() {
        return createLocalController(new Handler(Looper.getMainLooper()));
    }

    public static SimpleMediaPlayerController createSimpleController() {
        return new SimpleMediaPlayerController();
    }

    public static MediaPlayerController createLocalController(Handler handler) {
        if (handler != null) {
            return new LocalMediaPlayerController(handler);
        }
        throw new NullPointerException("eventHandler cannot be null");
    }

    public static SimpleMediaPlayerController createSimpleController(MediaPlayerContext mediaPlayerContext) {
        return new SimpleMediaPlayerController(mediaPlayerContext);
    }
}
