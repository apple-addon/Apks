package com.apple.android.music.playback.model;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedMediaAssetReadPermissionException extends IOException {
    public DownloadedMediaAssetReadPermissionException(PlayerMediaItem playerMediaItem, int i10) {
        super("Can't read downloaded asset with item id: " + playerMediaItem.getPlaybackStoreId() + " protectionType: " + i10 + " filePath: " + playerMediaItem.getAssetUrl());
    }
}
