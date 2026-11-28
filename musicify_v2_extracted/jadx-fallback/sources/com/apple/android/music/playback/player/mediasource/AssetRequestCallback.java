package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface AssetRequestCallback {
    default void onAssetRequestCancelled(com.apple.android.music.playback.model.PlayerMediaItem r1) {
            r0 = this;
            return
    }

    void onAssetRequestComplete(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.MediaAssetInfo r2);

    void onAssetRequestError(com.apple.android.music.playback.model.PlayerMediaItem r1, java.io.IOException r2);

    default void onPostAssetRequestComplete(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.MediaAssetInfo r2) {
            r0 = this;
            return
    }

    default void onPostAssetRequestError(com.apple.android.music.playback.model.PlayerMediaItem r1, java.lang.Exception r2) {
            r0 = this;
            return
    }
}
