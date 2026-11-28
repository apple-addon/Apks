package com.apple.android.music.playback.player.mediasource;

import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.player.PlaybackEventControl;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerPlsMediaPeriod extends PlayerUrlStreamMediaPeriod {
    private static final String TAG = "PlayerPlsMediaPeriod";

    public PlayerPlsMediaPeriod(String str, MediaSource.MediaPeriodId mediaPeriodId, String str2, MediaPeriod mediaPeriod, PlaybackEventControl playbackEventControl, MediaPeriodPrepareListener mediaPeriodPrepareListener) {
        super(str, mediaPeriodId, str2, mediaPeriod, playbackEventControl, mediaPeriodPrepareListener);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod
    public String getSourceType() {
        return PlaybackSource.PLS_STREAMING;
    }
}
