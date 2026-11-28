package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerM3uMediaPeriod extends com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod {
    private static final java.lang.String TAG = "PlayerM3uMediaPeriod";

    public PlayerM3uMediaPeriod(java.lang.String r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, java.lang.String r3, com.google.android.exoplayer2.source.MediaPeriod r4, com.apple.android.music.playback.player.PlaybackEventControl r5, com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod
    public java.lang.String getSourceType() {
            r0 = this;
            java.lang.String r0 = "m3u-streaming"
            return r0
    }
}
