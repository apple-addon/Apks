package com.apple.android.music.playback.model;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaAssetNotFoundException extends IOException {
    public MediaAssetNotFoundException(PlayerMediaItem playerMediaItem) {
        super("No asset found for item id: " + playerMediaItem.getPlaybackStoreId());
    }
}
