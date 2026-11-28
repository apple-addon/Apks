package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedSinfExtractionException extends java.io.IOException {
    public DownloadedSinfExtractionException(com.apple.android.music.playback.model.PlayerMediaItem r3, java.lang.String r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Sinf Extraction Error for item id: "
            r0.<init>(r1)
            java.lang.String r1 = r3.getPlaybackStoreId()
            r0.append(r1)
            java.lang.String r1 = " filePath: "
            r0.append(r1)
            java.lang.String r3 = r3.getAssetUrl()
            r0.append(r3)
            java.lang.String r3 = " msg: "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            return
    }
}
