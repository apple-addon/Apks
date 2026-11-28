package com.apple.android.music.playback.player;

import android.net.Uri;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerLoadControl implements LoadControl {
    private static final int AHEAD_HLS_PERIOD_MAX = 2;
    private static final int AHEAD_HLS_PERIOD_UNKNOWN = -1;
    private static final int HLS_PERIOD_BUFFER_MAX_MS = 300000;
    private static final int PLAYER_BUFFER_REBUFFER_MS = 10000;
    private static final int PLAYER_BUFFER_START_MS = 5000;
    private static final int PLAYER_MAX_BUFFER_MS = 50000;
    private static final int PLAYER_MIN_BUFFER_MS = 50000;
    private final MediaPlayer mediaPlayer;
    private final MediaPlayerContext playerContext;
    private final LoadControl delegateLoadControl = new DefaultLoadControl.Builder().setAllocator(new DefaultAllocator(true, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE)).setBufferDurationsMs(50000, 50000, 5000, 10000).createDefaultLoadControl();
    private int bufferAheadPeriods = -1;

    public PlayerLoadControl(MediaPlayer mediaPlayer, MediaPlayerContext mediaPlayerContext) {
        this.mediaPlayer = mediaPlayer;
        this.playerContext = mediaPlayerContext;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public Allocator getAllocator() {
        return this.delegateLoadControl.getAllocator();
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public long getBackBufferDurationUs() {
        return this.delegateLoadControl.getBackBufferDurationUs();
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onPrepared() {
        this.bufferAheadPeriods = -1;
        this.delegateLoadControl.onPrepared();
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onReleased() {
        this.bufferAheadPeriods = -1;
        this.delegateLoadControl.onReleased();
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onStopped() {
        this.bufferAheadPeriods = -1;
        this.delegateLoadControl.onStopped();
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onTracksSelected(Renderer[] rendererArr, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        this.delegateLoadControl.onTracksSelected(rendererArr, trackGroupArray, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean retainBackBufferFromKeyframe() {
        return this.delegateLoadControl.retainBackBufferFromKeyframe();
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void setBufferAheadPeriods(int i10) {
        this.bufferAheadPeriods = i10;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldContinueLoading(long j10, float f10) {
        int i10 = this.bufferAheadPeriods;
        if (i10 == -1 || i10 > 2 || j10 >= 300000000) {
            return this.delegateLoadControl.shouldContinueLoading(j10, f10);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldPrepareNextPeriodForCaching(MediaSource.MediaPeriodId mediaPeriodId, MediaPeriod mediaPeriod) {
        int i10;
        if (this.playerContext.isAssetCacheEnabled() && this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            try {
                int queueItemIndex = this.mediaPlayer.getQueueItemIndex(((Long) mediaPeriodId.periodUid).longValue());
                if (queueItemIndex == -1 || (i10 = queueItemIndex - 1) < 0) {
                    return false;
                }
                PlayerQueueItem queueItemAtIndex = this.mediaPlayer.getQueueItemAtIndex(i10);
                PlayerQueueItem queueItemAtIndex2 = this.mediaPlayer.getQueueItemAtIndex(queueItemIndex);
                if (queueItemAtIndex != null && queueItemAtIndex2 != null) {
                    PlayerMediaItem item = queueItemAtIndex.getItem();
                    PlayerMediaItem item2 = queueItemAtIndex2.getItem();
                    if (item.isCacheable() && item2.isCacheable()) {
                        if (item2.getAssetUrl() == null || !PlaybackUtil.isReadableFile(Uri.parse(item2.getAssetUrl()))) {
                            return !mediaPeriod.isReadingFromNetwork();
                        }
                        return false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldStartPlayback(long j10, float f10, boolean z10) {
        return this.delegateLoadControl.shouldStartPlayback(j10, f10, z10);
    }
}
