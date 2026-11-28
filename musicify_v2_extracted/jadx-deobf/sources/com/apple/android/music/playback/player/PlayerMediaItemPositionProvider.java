package com.apple.android.music.playback.player;

import com.apple.android.music.playback.model.PlayerMediaItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerMediaItemPositionProvider {

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback {
        void onStartPositionProvided(PlayerMediaItem playerMediaItem, long j10);
    }

    void provideStartPositionForItem(PlayerMediaItem playerMediaItem, Callback callback);
}
