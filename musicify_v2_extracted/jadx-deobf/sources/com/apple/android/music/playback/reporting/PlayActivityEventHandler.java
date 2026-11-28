package com.apple.android.music.playback.reporting;

import android.os.SystemClock;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.MediaAssetNotFoundException;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.player.MediaPlayer;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.google.android.exoplayer2.Format;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityEventHandler implements MediaPlayer.Listener, MediaPlayer.SkipInProgressListener {
    private static final String TAG = "PlayActivityEventHandler";
    private long endPosition;
    private boolean isBuffering;
    private boolean isLiveOfEndedItem;
    private boolean isSeeking;
    private long lastPlaybackState;
    private boolean naturalTransition;
    private boolean onItemEnded;
    private long pauseTime;
    private long pauseToMetadataTs;
    private boolean pendingStartEvent;
    WeakReference<PlaybackQueueManager> playbackQueueManager;
    private long playbackStartTimestamp;
    private byte[] previousTimeMetadataRawValue;
    private PlayActivityEventsReporter reporter;
    private int skipDelta;
    private boolean skipPressed;
    private boolean startEventIndexChanged;
    private long timeMetadataTs;
    private int vocalAttenuationDurationMs;
    private long vocalAttenuationStartTimestamp;

    public PlayActivityEventHandler(PlaybackQueueManager playbackQueueManager) {
        this.playbackQueueManager = new WeakReference<>(playbackQueueManager);
        PlayActivityEventsReporter playActivityEventsReporter = PlayActivityEventsReporter.getInstance();
        this.reporter = playActivityEventsReporter;
        playActivityEventsReporter.setPlaybackQueueManager(new WeakReference<>(playbackQueueManager));
        this.onItemEnded = false;
        this.endPosition = 0L;
        this.naturalTransition = false;
        this.startEventIndexChanged = false;
        this.previousTimeMetadataRawValue = null;
        this.timeMetadataTs = -1L;
        this.playbackStartTimestamp = -1L;
        this.pauseToMetadataTs = -1L;
        this.lastPlaybackState = 0L;
        this.isBuffering = false;
        this.pendingStartEvent = false;
        this.skipPressed = false;
        this.pauseTime = -1L;
        this.vocalAttenuationStartTimestamp = -1L;
        this.vocalAttenuationDurationMs = 0;
    }

    private void accumulateVocalAttenuation(MediaPlayer mediaPlayer, long j10) {
        mediaPlayer.getVocalAttenuationState();
        int i10 = this.vocalAttenuationDurationMs;
        long j11 = this.vocalAttenuationStartTimestamp;
        if (j11 != -1) {
            int i11 = i10 + ((int) (j10 - j11));
            this.vocalAttenuationDurationMs = i11;
            this.reporter.updateVocalAttenuationDuration(mediaPlayer, i11);
        }
        this.vocalAttenuationStartTimestamp = -1L;
    }

    private void reportPause(MediaPlayer mediaPlayer, long j10) {
        long jElapsedRealtime;
        int i10;
        PlaybackQueueManager playbackQueueManager;
        int currentIndex;
        PlayerQueueItem itemAtIndex;
        if (j10 == -1) {
            boolean z10 = this.onItemEnded;
            jElapsedRealtime = this.endPosition;
            if (!z10) {
                if (this.playbackStartTimestamp == 0) {
                    this.playbackStartTimestamp = SystemClock.elapsedRealtime();
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.playbackStartTimestamp;
            }
        } else {
            jElapsedRealtime = j10;
        }
        if (mediaPlayer.getPauseReason() == 1) {
            mediaPlayer.setPauseReason(0);
            i10 = 4;
        } else {
            i10 = 3;
        }
        boolean zIsLiveStream = mediaPlayer.isLiveStream();
        if (!zIsLiveStream && (playbackQueueManager = this.playbackQueueManager.get()) != null && (currentIndex = playbackQueueManager.getCurrentIndex()) != -1 && (itemAtIndex = playbackQueueManager.getItemAtIndex(currentIndex)) != null) {
            zIsLiveStream = itemAtIndex.getItem().isLiveRadio();
        }
        if (this.previousTimeMetadataRawValue != null) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j11 = this.timeMetadataTs;
            if (j11 != -1) {
                long j12 = jElapsedRealtime2 - j11;
                this.pauseToMetadataTs = j12;
                if (j12 <= 0) {
                    this.pauseToMetadataTs = -1L;
                }
            }
            this.timeMetadataTs = jElapsedRealtime2;
            mediaPlayer.getCurrentPosition();
            int length = this.previousTimeMetadataRawValue.length;
        }
        accumulateVocalAttenuation(mediaPlayer, jElapsedRealtime);
        this.reporter.addEndPlayEventSameQueue(mediaPlayer, i10, jElapsedRealtime, zIsLiveStream, this.previousTimeMetadataRawValue, mediaPlayer.getPlaybackQueueIndex());
    }

    private void resetSkipPressed() {
        this.skipPressed = false;
    }

    private void setVocalAttenuationStartTime(MediaPlayer mediaPlayer, long j10, boolean z10) {
        int vocalAttenuationState = mediaPlayer.getVocalAttenuationState();
        if (z10) {
            this.vocalAttenuationDurationMs = 0;
            this.reporter.updateVocalAttenuationDuration(mediaPlayer, 0);
        }
        if (vocalAttenuationState == 0 && mediaPlayer.getPlaybackState() == 1) {
            this.vocalAttenuationStartTimestamp = j10;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onAvailableTracksChanged(MediaPlayer mediaPlayer, Set<MediaPlayerTrackInfo> set) {
        mediaPlayer.getPlaybackState();
        set.size();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onBufferingStateChanged(MediaPlayer mediaPlayer, boolean z10) {
        mediaPlayer.getPlaybackState();
        if (this.pendingStartEvent && !z10) {
            if (mediaPlayer.getPlaybackState() == 1) {
                long currentPosition = mediaPlayer.getCurrentPosition();
                long j10 = this.pauseTime;
                if (j10 == -1) {
                    j10 = currentPosition;
                }
                setVocalAttenuationStartTime(mediaPlayer, j10, true);
                this.reporter.updateVocalAttenuationState(mediaPlayer);
                this.reporter.addStartPlayEvent(mediaPlayer, currentPosition, this.pauseTime, false, mediaPlayer.getCurrentItem());
            }
            this.pendingStartEvent = false;
            this.startEventIndexChanged = false;
            this.lastPlaybackState = 1L;
        }
        this.isBuffering = z10;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onItemEnded(MediaPlayer mediaPlayer, PlayerQueueItem playerQueueItem, long j10) {
        PlayerMediaItem storeItem;
        PlayerMediaItem item = playerQueueItem.getItem();
        long duration = item.getDuration();
        boolean zIsLiveRadio = item.isLiveRadio();
        if ((item instanceof PlayerRadioMediaItem) && (storeItem = ((PlayerRadioMediaItem) item).getStoreItem()) != null) {
            duration = storeItem.getDuration();
        }
        long j11 = j10 - duration;
        playerQueueItem.getItem().getTitle();
        if (duration <= 0 || Math.abs(j11) >= 999) {
            this.onItemEnded = true;
        } else {
            this.onItemEnded = false;
            this.naturalTransition = true;
        }
        if (j10 == -1) {
            if (this.playbackStartTimestamp == 0) {
                this.playbackStartTimestamp = SystemClock.elapsedRealtime();
            }
            j10 = SystemClock.elapsedRealtime() - this.playbackStartTimestamp;
        }
        if (!this.naturalTransition) {
            duration = j10;
        }
        this.endPosition = duration;
        this.isLiveOfEndedItem = zIsLiveRadio;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMetadataUpdated(MediaPlayer mediaPlayer, PlayerQueueItem playerQueueItem) {
        mediaPlayer.getPlaybackState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackAudioVariantChanged(MediaPlayer mediaPlayer, int i10, long j10, Format format, Format format2) {
        this.reporter.onPlaybackAudioVariantChanged(mediaPlayer, i10, j10, format, format2);
        Objects.toString(format);
        Objects.toString(format2);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackIndexChanged(MediaPlayer mediaPlayer, int i10, int i11) {
        this.pendingStartEvent = false;
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager.get();
        if (playbackQueueManager == null) {
            return;
        }
        long j10 = this.lastPlaybackState;
        boolean z10 = this.naturalTransition;
        this.pauseToMetadataTs = -1L;
        this.pauseTime = -1L;
        if ((j10 == 2 || j10 == 0) && !this.isSeeking && !z10) {
            this.pendingStartEvent = i10 != -1;
            return;
        }
        if (this.previousTimeMetadataRawValue != null) {
            this.timeMetadataTs = SystemClock.elapsedRealtime();
        }
        accumulateVocalAttenuation(mediaPlayer, this.endPosition);
        boolean z11 = playbackQueueManager.getLastInsertionType() == 7;
        if (this.onItemEnded) {
            if (i11 == -1) {
                this.reporter.addEndPlayEventManualPlayback(mediaPlayer, 5, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, -1);
            } else if (this.skipPressed) {
                this.reporter.addEndPlayEventSameQueue(mediaPlayer, this.skipDelta == -1 ? 14 : 2, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, i10);
            } else if (z11) {
                this.reporter.addEndPlayEventManualPlayback(mediaPlayer, 7, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, i10);
            } else {
                this.reporter.addEndPlayEventManualPlayback(mediaPlayer, 5, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, i10);
            }
            this.onItemEnded = false;
            this.playbackStartTimestamp = SystemClock.elapsedRealtime();
            this.endPosition = 0L;
        } else if (this.naturalTransition) {
            this.reporter.addEndPlayEventSameQueue(mediaPlayer, 7, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, i10);
        } else if (this.skipPressed) {
            this.reporter.addEndPlayEventSameQueue(mediaPlayer, this.skipDelta == -1 ? 14 : 2, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, i10);
        } else {
            this.reporter.addEndPlayEventManualPlayback(mediaPlayer, 5, this.endPosition, this.isLiveOfEndedItem, this.previousTimeMetadataRawValue, -1);
        }
        resetSkipPressed();
        this.startEventIndexChanged = false;
        this.naturalTransition = false;
        setVocalAttenuationStartTime(mediaPlayer, 0L, true);
        if (mediaPlayer.getPlaybackState() == 1) {
            boolean z12 = this.isBuffering;
            this.startEventIndexChanged = true;
            if (z12) {
                this.pendingStartEvent = true;
            } else {
                this.pendingStartEvent = false;
                this.reporter.addStartPlayEvent(mediaPlayer, mediaPlayer.getCurrentPosition(), this.pauseTime, true, playbackQueueManager.getItemAtIndex(i11));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackMetadataChanged(MediaPlayer mediaPlayer, List<MetadataItem> list) {
        MediaPlayer mediaPlayer2;
        list.size();
        for (MetadataItem metadataItem : list) {
            if ("PRIV".equals(metadataItem.getId()) && "com.apple.radio.ping.jingle".equals(metadataItem.getInfo())) {
                byte[] bArrRawValue = metadataItem.rawValue();
                if (Arrays.equals(this.previousTimeMetadataRawValue, bArrRawValue)) {
                    mediaPlayer2 = mediaPlayer;
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.previousTimeMetadataRawValue != null) {
                        if (this.pauseToMetadataTs != -1 && this.playbackStartTimestamp <= this.timeMetadataTs) {
                            this.pauseToMetadataTs = -1L;
                        }
                        long j10 = this.pauseToMetadataTs;
                        mediaPlayer2 = mediaPlayer;
                        this.reporter.addTimedMetadataEvent(mediaPlayer2, j10 != -1 ? (j10 + jElapsedRealtime) - this.playbackStartTimestamp : jElapsedRealtime - this.timeMetadataTs, mediaPlayer.isLiveStream(), this.previousTimeMetadataRawValue);
                        mediaPlayer2.isLiveStream();
                        mediaPlayer2.getCurrentPosition();
                        byte[] bArr = this.previousTimeMetadataRawValue;
                        if (bArr != null) {
                            int length = bArr.length;
                        }
                        this.playbackStartTimestamp = jElapsedRealtime;
                        this.pauseToMetadataTs = -1L;
                    } else {
                        mediaPlayer2 = mediaPlayer;
                    }
                    this.timeMetadataTs = jElapsedRealtime;
                    this.previousTimeMetadataRawValue = bArrRawValue;
                }
            } else {
                mediaPlayer2 = mediaPlayer;
            }
            mediaPlayer = mediaPlayer2;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueChanged(MediaPlayer mediaPlayer, List<PlayerQueueItem> list) {
        mediaPlayer.getPlaybackState();
        list.size();
        this.timeMetadataTs = -1L;
        this.previousTimeMetadataRawValue = null;
        if (this.lastPlaybackState == 2) {
            this.startEventIndexChanged = true;
            this.reporter.resetStartEvent();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateChanged(MediaPlayer mediaPlayer, int i10, int i11) {
        MediaPlayer mediaPlayer2;
        long currentPosition = mediaPlayer.getCurrentPosition();
        boolean z10 = this.startEventIndexChanged;
        long j10 = this.lastPlaybackState;
        if (j10 != 2) {
            this.pauseTime = -1L;
        }
        if (i11 == 0) {
            this.lastPlaybackState = i11;
            this.startEventIndexChanged = false;
            return;
        }
        if (i11 != 1) {
            if (i11 == 2 && j10 == 1) {
                this.lastPlaybackState = i11;
                this.pauseTime = currentPosition;
                reportPause(mediaPlayer, currentPosition);
                this.startEventIndexChanged = false;
                return;
            }
            return;
        }
        this.lastPlaybackState = i11;
        if (z10) {
            mediaPlayer2 = mediaPlayer;
        } else {
            mediaPlayer2 = mediaPlayer;
            this.reporter.addStartPlayEvent(mediaPlayer2, currentPosition, this.pauseTime, false, mediaPlayer.getCurrentItem());
        }
        this.playbackStartTimestamp = SystemClock.elapsedRealtime();
        long j11 = this.pauseTime;
        if (j11 != -1) {
            currentPosition = j11;
        }
        setVocalAttenuationStartTime(mediaPlayer2, currentPosition, true);
        if (mediaPlayer2.isLiveStream()) {
            this.previousTimeMetadataRawValue = null;
            this.timeMetadataTs = -1L;
            this.pauseToMetadataTs = -1L;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateUpdated(MediaPlayer mediaPlayer) {
        this.lastPlaybackState = mediaPlayer.getPlaybackState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlayerError(MediaPlayer mediaPlayer, MediaPlayerException mediaPlayerException) {
        Objects.toString(mediaPlayerException);
        if (mediaPlayerException.getType() == 3) {
            Throwable cause = mediaPlayerException.getCause();
            if (cause instanceof PlaybackQueueReplaceException) {
                return;
            }
            if ((cause instanceof ErrorConditionException) && ((ErrorConditionException) cause).ignorableForPlayback()) {
                return;
            }
        } else if (mediaPlayerException.getCause() instanceof MediaAssetNotFoundException) {
            this.pendingStartEvent = false;
            return;
        }
        if (this.previousTimeMetadataRawValue != null) {
            this.timeMetadataTs = SystemClock.elapsedRealtime();
        }
        accumulateVocalAttenuation(mediaPlayer, mediaPlayer.getCurrentPosition());
        this.reporter.addEndPlayEventSameQueue(mediaPlayer, 10, mediaPlayer.getCurrentPosition(), mediaPlayer.isLiveStream(), this.previousTimeMetadataRawValue, mediaPlayer.getPlaybackQueueIndex());
        resetSkipPressed();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekBegin(MediaPlayer mediaPlayer, long j10, long j11) {
        accumulateVocalAttenuation(mediaPlayer, j10);
        this.reporter.addEndPlayEventSameQueue(mediaPlayer, 12, j10, false, null, mediaPlayer.getPlaybackQueueIndex());
        this.isSeeking = true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekEnd(MediaPlayer mediaPlayer, long j10, long j11) {
        setVocalAttenuationStartTime(mediaPlayer, j11, true);
        this.reporter.addEndPlayEventSameQueue(mediaPlayer, 13, j10, j11, false, null, mediaPlayer.getPlaybackQueueIndex());
        this.isSeeking = false;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener
    public void onSkipInProgress(int i10) {
        this.skipPressed = true;
        this.skipDelta = i10;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVocalAttenuationModeChanged(MediaPlayer mediaPlayer, int i10) {
        long currentPosition = mediaPlayer.getCurrentPosition();
        accumulateVocalAttenuation(mediaPlayer, currentPosition);
        if (i10 == 1) {
            setVocalAttenuationStartTime(mediaPlayer, currentPosition, false);
        }
        this.reporter.updateVocalAttenuationState(mediaPlayer);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackModeChanged(MediaPlayer mediaPlayer, PlaybackModeContainer playbackModeContainer) {
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueItemsAdded(MediaPlayer mediaPlayer, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackRepeatModeChanged(MediaPlayer mediaPlayer, int i10) {
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackShuffleModeChanged(MediaPlayer mediaPlayer, int i10) {
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11, float f10) {
    }
}
