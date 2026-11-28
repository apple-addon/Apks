package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaAssetNotFoundException extends java.io.IOException {
    public MediaAssetNotFoundException(com.apple.android.music.playback.model.PlayerMediaItem r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No asset found for item id: "
            r0.<init>(r1)
            java.lang.String r3 = r3.getPlaybackStoreId()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            return
    }
}
