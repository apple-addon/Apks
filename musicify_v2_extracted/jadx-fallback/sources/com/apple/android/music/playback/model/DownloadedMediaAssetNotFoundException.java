package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedMediaAssetNotFoundException extends java.io.IOException {
    public DownloadedMediaAssetNotFoundException(com.apple.android.music.playback.model.PlayerMediaItem r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No downloaded asset found for item id: "
            r0.<init>(r1)
            java.lang.String r1 = r3.getPlaybackStoreId()
            r0.append(r1)
            java.lang.String r1 = " protectionType: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = " filePath: "
            r0.append(r4)
            java.lang.String r3 = r3.getAssetUrl()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            return
    }
}
