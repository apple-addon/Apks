package com.apple.android.music.playback.player.mediasource;

import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.util.MetadataUtil;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Timeline;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlaybackQueueTimeline extends Timeline {
    private final PlaybackQueueManager playbackQueueManager;
    private final Map<Long, Timeline> timelines;

    public PlaybackQueueTimeline(PlaybackQueueManager playbackQueueManager, Map<Long, Timeline> map) {
        this.playbackQueueManager = playbackQueueManager;
        this.timelines = map;
    }

    private long getId(Object obj) {
        try {
            return ((Long) obj).longValue();
        } catch (Exception unused) {
            return -1L;
        }
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getIndexOfPeriod(Object obj) {
        int iTimelineIndexOfId = this.playbackQueueManager.timelineIndexOfId(getId(obj));
        if (this.playbackQueueManager.getItemAtIndex(iTimelineIndexOfId) == null || !this.playbackQueueManager.isItemAtIndexPlayable(iTimelineIndexOfId)) {
            return -1;
        }
        return iTimelineIndexOfId;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        int iNextPlaybackIndexForIndex = this.playbackQueueManager.nextPlaybackIndexForIndex(i10);
        if (iNextPlaybackIndexForIndex == -1) {
            return -1;
        }
        return iNextPlaybackIndexForIndex;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
        int i11;
        Timeline.Period period2;
        PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(i10);
        Timeline timeline = this.timelines.get(Long.valueOf(this.playbackQueueManager.getIdAtIndex(i10)));
        if (timeline != null) {
            timeline.getPeriod(0, period, z10);
        }
        if (itemAtIndex != null) {
            Long lValueOf = z10 ? Long.valueOf(itemAtIndex.getPlaybackQueueId()) : null;
            i11 = i10;
            period2 = period;
            period2.set(lValueOf, lValueOf, i11, timeline != null ? period.getDurationUs() : MetadataUtil.itemDurationUs(itemAtIndex.getItem()), timeline != null ? period.getPositionInWindowUs() : 0L);
        } else {
            i11 = i10;
            period2 = period;
            if (z10) {
                period2.f53899id = -1L;
            }
        }
        period2.windowIndex = i11;
        return period2;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
        return this.playbackQueueManager.getItemCount();
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        int iPreviousPlaybackIndexForIndex = this.playbackQueueManager.previousPlaybackIndexForIndex(i10);
        if (iPreviousPlaybackIndexForIndex == -1) {
            return -1;
        }
        return iPreviousPlaybackIndexForIndex;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Object getUidOfPeriod(int i10) {
        return Integer.valueOf(i10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    @Override // com.google.android.exoplayer2.Timeline
    public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
        long j11;
        boolean z10;
        long j12;
        PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(i10);
        Timeline timeline = this.timelines.get(Long.valueOf(this.playbackQueueManager.getIdAtIndex(i10)));
        boolean z11 = false;
        if (timeline != null) {
            timeline.getWindow(0, window, j10);
        }
        if (itemAtIndex != null) {
            long jItemDurationUs = MetadataUtil.itemDurationUs(itemAtIndex.getItem());
            Long lValueOf = Long.valueOf(itemAtIndex.getPlaybackQueueId());
            Object obj = timeline != null ? window.tag : null;
            Object obj2 = timeline != null ? window.manifest : null;
            if (timeline != null) {
                long j13 = window.durationUs;
                if (j13 != C16311C.TIME_UNSET) {
                    j11 = j13;
                } else {
                    j11 = jItemDurationUs;
                }
            } else {
                j11 = jItemDurationUs;
            }
            boolean z12 = true;
            boolean z13 = timeline == null ? jItemDurationUs == C16311C.TIME_UNSET : window.isDynamic || j11 == C16311C.TIME_UNSET;
            if (timeline != null) {
                z10 = window.isSeekable;
            } else {
                z10 = j11 != r8;
            }
            if (timeline != null) {
                z11 = window.isLive;
            } else {
                if (j11 != r8) {
                }
                if (timeline != null) {
                    j12 = window.defaultPositionUs;
                    if (j12 == C16311C.TIME_UNSET) {
                        j12 = 0;
                    }
                } else {
                    j12 = 0;
                }
                window.set(lValueOf, obj, obj2, C16311C.TIME_UNSET, C16311C.TIME_UNSET, z10, z13, z12, j12, j11, i10, i10, timeline != null ? window.positionInFirstPeriodUs : 0L);
            }
            z12 = z11;
            if (timeline != null) {
                j12 = window.defaultPositionUs;
                if (j12 == C16311C.TIME_UNSET) {
                    j12 = 0;
                }
            } else {
                j12 = 0;
            }
            window.set(lValueOf, obj, obj2, C16311C.TIME_UNSET, C16311C.TIME_UNSET, z10, z13, z12, j12, j11, i10, i10, timeline != null ? window.positionInFirstPeriodUs : 0L);
        }
        return window;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
        return this.playbackQueueManager.getItemCount();
    }
}
