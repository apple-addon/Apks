package com.apple.android.music.playback.player.mediasource;

import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.PlayerMediaItem;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface AssetRequestCallback {
    void onAssetRequestComplete(PlayerMediaItem playerMediaItem, MediaAssetInfo mediaAssetInfo);

    void onAssetRequestError(PlayerMediaItem playerMediaItem, IOException iOException);

    default void onAssetRequestCancelled(PlayerMediaItem playerMediaItem) {
    }

    default void onPostAssetRequestComplete(PlayerMediaItem playerMediaItem, MediaAssetInfo mediaAssetInfo) {
    }

    default void onPostAssetRequestError(PlayerMediaItem playerMediaItem, Exception exc) {
    }
}
