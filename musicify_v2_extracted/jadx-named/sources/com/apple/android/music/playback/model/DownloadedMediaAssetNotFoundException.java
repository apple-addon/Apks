package com.apple.android.music.playback.model;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedMediaAssetNotFoundException extends IOException {
    public DownloadedMediaAssetNotFoundException(PlayerMediaItem playerMediaItem, int i10) {
        super("No downloaded asset found for item id: " + playerMediaItem.getPlaybackStoreId() + " protectionType: " + i10 + " filePath: " + playerMediaItem.getAssetUrl());
    }
}
