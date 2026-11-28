package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerMediaItemPositionProvider {

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback {
        void onStartPositionProvided(com.apple.android.music.playback.model.PlayerMediaItem r1, long r2);
    }

    void provideStartPositionForItem(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.PlayerMediaItemPositionProvider.Callback r2);
}
