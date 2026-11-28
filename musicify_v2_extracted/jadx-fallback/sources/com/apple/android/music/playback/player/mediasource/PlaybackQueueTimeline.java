package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlaybackQueueTimeline extends com.google.android.exoplayer2.Timeline {
    private final com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
    private final java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> timelines;

    public PlaybackQueueTimeline(com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r2) {
            r0 = this;
            r0.<init>()
            r0.playbackQueueManager = r1
            r0.timelines = r2
            return
    }

    private long getId(java.lang.Object r1) {
            r0 = this;
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Exception -> L7
            long r0 = r1.longValue()     // Catch: java.lang.Exception -> L7
            return r0
        L7:
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getIndexOfPeriod(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.getId(r3)
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r2.playbackQueueManager
            int r3 = r3.timelineIndexOfId(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r3)
            if (r0 == 0) goto L1c
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            boolean r2 = r2.isItemAtIndexPlayable(r3)
            if (r2 != 0) goto L1b
            goto L1c
        L1b:
            return r3
        L1c:
            r2 = -1
            return r2
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getNextWindowIndex(int r1, int r2, boolean r3) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.nextPlaybackIndexForIndex(r1)
            r1 = -1
            if (r0 != r1) goto La
            return r1
        La:
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Period getPeriod(int r10, com.google.android.exoplayer2.Timeline.Period r11, boolean r12) {
            r9 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r9.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r10)
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r9.playbackQueueManager
            long r1 = r1.getIdAtIndex(r10)
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r9 = r9.timelines
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object r9 = r9.get(r1)
            com.google.android.exoplayer2.Timeline r9 = (com.google.android.exoplayer2.Timeline) r9
            if (r9 == 0) goto L1e
            r1 = 0
            r9.getPeriod(r1, r11, r12)
        L1e:
            if (r0 == 0) goto L51
            if (r12 == 0) goto L2c
            long r1 = r0.getPlaybackQueueId()
            java.lang.Long r12 = java.lang.Long.valueOf(r1)
        L2a:
            r2 = r12
            goto L2e
        L2c:
            r12 = 0
            goto L2a
        L2e:
            if (r9 == 0) goto L36
            long r0 = r11.getDurationUs()
        L34:
            r5 = r0
            goto L3f
        L36:
            com.apple.android.music.playback.model.PlayerMediaItem r12 = r0.getItem()
            long r0 = com.apple.android.music.playback.util.MetadataUtil.itemDurationUs(r12)
            goto L34
        L3f:
            if (r9 == 0) goto L47
            long r0 = r11.getPositionInWindowUs()
        L45:
            r7 = r0
            goto L4a
        L47:
            r0 = 0
            goto L45
        L4a:
            r3 = r2
            r4 = r10
            r1 = r11
            r1.set(r2, r3, r4, r5, r7)
            goto L5d
        L51:
            r4 = r10
            r1 = r11
            if (r12 == 0) goto L5d
            r9 = -1
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r1.f52482id = r9
        L5d:
            r1.windowIndex = r4
            return r1
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPreviousWindowIndex(int r1, int r2, boolean r3) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.previousPlaybackIndexForIndex(r1)
            r1 = -1
            if (r0 != r1) goto La
            return r1
        La:
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public java.lang.Object getUidOfPeriod(int r1) {
            r0 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Window getWindow(int r20, com.google.android.exoplayer2.Timeline.Window r21, long r22) {
            r19 = this;
            r0 = r19
            r15 = r20
            r1 = r21
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r0.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getItemAtIndex(r15)
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r0.playbackQueueManager
            long r3 = r3.getIdAtIndex(r15)
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r0 = r0.timelines
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.exoplayer2.Timeline r0 = (com.google.android.exoplayer2.Timeline) r0
            r3 = 0
            if (r0 == 0) goto L26
            r4 = r22
            r0.getWindow(r3, r1, r4)
        L26:
            if (r2 == 0) goto La9
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r2.getItem()
            long r4 = com.apple.android.music.playback.util.MetadataUtil.itemDurationUs(r4)
            long r6 = r2.getPlaybackQueueId()
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            r6 = 0
            if (r0 == 0) goto L3e
            java.lang.Object r7 = r1.tag
            goto L3f
        L3e:
            r7 = r6
        L3f:
            if (r0 == 0) goto L43
            java.lang.Object r6 = r1.manifest
        L43:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L52
            long r10 = r1.durationUs
            int r12 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r12 == 0) goto L52
            r13 = r10
            goto L53
        L52:
            r13 = r4
        L53:
            r10 = 1
            if (r0 == 0) goto L65
            boolean r4 = r1.isDynamic
            if (r4 != 0) goto L62
            int r4 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r4 != 0) goto L5f
            goto L62
        L5f:
            r4 = r8
            r9 = r3
            goto L6a
        L62:
            r4 = r8
            r9 = r10
            goto L6a
        L65:
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L5f
            goto L62
        L6a:
            if (r0 == 0) goto L6f
            boolean r8 = r1.isSeekable
            goto L76
        L6f:
            int r8 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r8 == 0) goto L75
            r8 = r10
            goto L76
        L75:
            r8 = r3
        L76:
            if (r0 == 0) goto L7c
            boolean r3 = r1.isLive
        L7a:
            r10 = r3
            goto L80
        L7c:
            int r11 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r11 != 0) goto L7a
        L80:
            r11 = 0
            if (r0 == 0) goto L8d
            r22 = r4
            long r4 = r1.defaultPositionUs
            int r3 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r3 == 0) goto L8d
            goto L8e
        L8d:
            r4 = r11
        L8e:
            if (r0 == 0) goto L92
            long r11 = r1.positionInFirstPeriodUs
        L92:
            r17 = r11
            r11 = r4
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1 = r2
            r3 = r6
            r2 = r7
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r16 = r20
            r0 = r21
            r0.set(r1, r2, r3, r4, r6, r8, r9, r10, r11, r13, r15, r16, r17)
        La9:
            return r21
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getItemCount()
            return r0
    }
}
