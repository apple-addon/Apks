package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class PlaybackInfo {
    private static final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId DUMMY_MEDIA_PERIOD_ID = null;
    public volatile long bufferedPositionUs;
    public final long contentPositionUs;
    public final boolean isLoading;
    public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId loadingMediaPeriodId;
    public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId periodId;
    public final com.google.android.exoplayer2.ExoPlaybackException playbackError;
    public final int playbackState;
    public volatile long positionUs;
    public final long startPositionUs;
    public final com.google.android.exoplayer2.Timeline timeline;
    public volatile long totalBufferedDurationUs;
    public final com.google.android.exoplayer2.source.TrackGroupArray trackGroups;
    public final com.google.android.exoplayer2.trackselection.TrackSelectorResult trackSelectorResult;

    static {
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.<init>(r1)
            com.google.android.exoplayer2.PlaybackInfo.DUMMY_MEDIA_PERIOD_ID = r0
            return
    }

    public PlaybackInfo(com.google.android.exoplayer2.Timeline r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, long r3, long r5, int r7, com.google.android.exoplayer2.ExoPlaybackException r8, boolean r9, com.google.android.exoplayer2.source.TrackGroupArray r10, com.google.android.exoplayer2.trackselection.TrackSelectorResult r11, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r12, long r13, long r15, long r17) {
            r0 = this;
            r0.<init>()
            r0.timeline = r1
            r0.periodId = r2
            r0.startPositionUs = r3
            r0.contentPositionUs = r5
            r0.playbackState = r7
            r0.playbackError = r8
            r0.isLoading = r9
            r0.trackGroups = r10
            r0.trackSelectorResult = r11
            r0.loadingMediaPeriodId = r12
            r0.bufferedPositionUs = r13
            r1 = r15
            r0.totalBufferedDurationUs = r1
            r1 = r17
            r0.positionUs = r1
            return
    }

    public static com.google.android.exoplayer2.PlaybackInfo createDummy(long r19, com.google.android.exoplayer2.trackselection.TrackSelectorResult r21) {
            com.google.android.exoplayer2.PlaybackInfo r0 = new com.google.android.exoplayer2.PlaybackInfo
            com.google.android.exoplayer2.Timeline r1 = com.google.android.exoplayer2.Timeline.EMPTY
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = com.google.android.exoplayer2.PlaybackInfo.DUMMY_MEDIA_PERIOD_ID
            com.google.android.exoplayer2.source.TrackGroupArray r10 = com.google.android.exoplayer2.source.TrackGroupArray.EMPTY
            r15 = 0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 1
            r8 = 0
            r9 = 0
            r12 = r2
            r13 = r19
            r17 = r19
            r3 = r19
            r11 = r21
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r0
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithIsLoading(boolean r23) {
            r22 = this;
            r0 = r22
            com.google.android.exoplayer2.PlaybackInfo r1 = new com.google.android.exoplayer2.PlaybackInfo
            r2 = r1
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            r3 = r2
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.periodId
            r5 = r3
            long r3 = r0.startPositionUs
            r7 = r5
            long r5 = r0.contentPositionUs
            r8 = r7
            int r7 = r0.playbackState
            r9 = r8
            com.google.android.exoplayer2.ExoPlaybackException r8 = r0.playbackError
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r0.trackGroups
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r11 = r0.trackSelectorResult
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r0.loadingMediaPeriodId
            long r13 = r0.bufferedPositionUs
            r15 = r1
            r16 = r2
            long r1 = r0.totalBufferedDurationUs
            r17 = r1
            long r0 = r0.positionUs
            r2 = r16
            r19 = r9
            r9 = r23
            r20 = r0
            r0 = r19
            r1 = r15
            r15 = r17
            r17 = r20
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r0
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithLoadingMediaPeriodId(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r23) {
            r22 = this;
            r0 = r22
            com.google.android.exoplayer2.PlaybackInfo r1 = new com.google.android.exoplayer2.PlaybackInfo
            r2 = r1
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            r3 = r2
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.periodId
            r5 = r3
            long r3 = r0.startPositionUs
            r7 = r5
            long r5 = r0.contentPositionUs
            r8 = r7
            int r7 = r0.playbackState
            r9 = r8
            com.google.android.exoplayer2.ExoPlaybackException r8 = r0.playbackError
            r10 = r9
            boolean r9 = r0.isLoading
            r11 = r10
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r0.trackGroups
            r12 = r11
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r11 = r0.trackSelectorResult
            long r13 = r0.bufferedPositionUs
            r15 = r1
            r16 = r2
            long r1 = r0.totalBufferedDurationUs
            r17 = r1
            long r0 = r0.positionUs
            r2 = r16
            r19 = r12
            r12 = r23
            r20 = r0
            r0 = r19
            r1 = r15
            r15 = r17
            r17 = r20
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r0
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithNewPosition(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r23, long r24, long r26, long r28) {
            r22 = this;
            r0 = r22
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "copyWithNewPosition() periodId: "
            r1.<init>(r2)
            r5 = r23
            r1.append(r5)
            java.lang.String r2 = " positionUs: "
            r1.append(r2)
            r6 = r24
            r1.append(r6)
            java.lang.String r2 = " contentPositionUs: "
            java.lang.String r3 = " totalBufferedDurationUs: "
            r8 = r26
            J3.B.c(r1, r2, r8, r3)
            r2 = r28
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r4, r1)
            com.google.android.exoplayer2.PlaybackInfo r3 = new com.google.android.exoplayer2.PlaybackInfo
            com.google.android.exoplayer2.Timeline r4 = r0.timeline
            boolean r1 = r5.isAd()
            if (r1 == 0) goto L3a
            goto L40
        L3a:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r1
        L40:
            int r10 = r0.playbackState
            com.google.android.exoplayer2.ExoPlaybackException r11 = r0.playbackError
            boolean r12 = r0.isLoading
            com.google.android.exoplayer2.source.TrackGroupArray r13 = r0.trackGroups
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r14 = r0.trackSelectorResult
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r15 = r0.loadingMediaPeriodId
            long r0 = r0.bufferedPositionUs
            r20 = r24
            r18 = r28
            r16 = r0
            r3.<init>(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16, r18, r20)
            return r3
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithPlaybackError(com.google.android.exoplayer2.ExoPlaybackException r23) {
            r22 = this;
            r0 = r22
            com.google.android.exoplayer2.PlaybackInfo r1 = new com.google.android.exoplayer2.PlaybackInfo
            r2 = r1
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            r3 = r2
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.periodId
            r5 = r3
            long r3 = r0.startPositionUs
            r7 = r5
            long r5 = r0.contentPositionUs
            r8 = r7
            int r7 = r0.playbackState
            boolean r9 = r0.isLoading
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r0.trackGroups
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r11 = r0.trackSelectorResult
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r0.loadingMediaPeriodId
            long r13 = r0.bufferedPositionUs
            r15 = r1
            r16 = r2
            long r1 = r0.totalBufferedDurationUs
            r17 = r1
            long r0 = r0.positionUs
            r2 = r16
            r19 = r8
            r8 = r23
            r20 = r0
            r0 = r19
            r1 = r15
            r15 = r17
            r17 = r20
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r0
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithPlaybackState(int r23) {
            r22 = this;
            r0 = r22
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "copyWithPlaybackState() playbackState: "
            r1.<init>(r2)
            r10 = r23
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            com.google.android.exoplayer2.PlaybackInfo r3 = new com.google.android.exoplayer2.PlaybackInfo
            com.google.android.exoplayer2.Timeline r4 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r0.periodId
            long r6 = r0.startPositionUs
            long r8 = r0.contentPositionUs
            com.google.android.exoplayer2.ExoPlaybackException r11 = r0.playbackError
            boolean r12 = r0.isLoading
            com.google.android.exoplayer2.source.TrackGroupArray r13 = r0.trackGroups
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r14 = r0.trackSelectorResult
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r15 = r0.loadingMediaPeriodId
            long r1 = r0.bufferedPositionUs
            r16 = r1
            long r1 = r0.totalBufferedDurationUs
            r18 = r1
            long r0 = r0.positionUs
            r20 = r0
            r3.<init>(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16, r18, r20)
            return r3
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithTimeline(com.google.android.exoplayer2.Timeline r22) {
            r21 = this;
            r0 = r21
            com.google.android.exoplayer2.PlaybackInfo r1 = new com.google.android.exoplayer2.PlaybackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.periodId
            long r3 = r0.startPositionUs
            long r5 = r0.contentPositionUs
            int r7 = r0.playbackState
            com.google.android.exoplayer2.ExoPlaybackException r8 = r0.playbackError
            boolean r9 = r0.isLoading
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r0.trackGroups
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r11 = r0.trackSelectorResult
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r0.loadingMediaPeriodId
            long r13 = r0.bufferedPositionUs
            r15 = r1
            r16 = r2
            long r1 = r0.totalBufferedDurationUs
            r17 = r1
            long r0 = r0.positionUs
            r2 = r16
            r19 = r0
            r1 = r22
            r0 = r15
            r15 = r17
            r17 = r19
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r15, r17)
            r15 = r0
            return r15
    }

    public com.google.android.exoplayer2.PlaybackInfo copyWithTrackInfo(com.google.android.exoplayer2.source.TrackGroupArray r20, com.google.android.exoplayer2.trackselection.TrackSelectorResult r21) {
            r19 = this;
            r0 = r19
            com.google.android.exoplayer2.PlaybackInfo r1 = new com.google.android.exoplayer2.PlaybackInfo
            r2 = r1
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            r3 = r2
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.periodId
            r5 = r3
            long r3 = r0.startPositionUs
            r7 = r5
            long r5 = r0.contentPositionUs
            r8 = r7
            int r7 = r0.playbackState
            r9 = r8
            com.google.android.exoplayer2.ExoPlaybackException r8 = r0.playbackError
            r10 = r9
            boolean r9 = r0.isLoading
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r0.loadingMediaPeriodId
            long r13 = r0.bufferedPositionUs
            r11 = r1
            r15 = r2
            long r1 = r0.totalBufferedDurationUs
            r16 = r1
            long r0 = r0.positionUs
            r2 = r15
            r15 = r16
            r17 = r0
            r0 = r10
            r1 = r11
            r10 = r20
            r11 = r21
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r0
    }

    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getDummyFirstMediaPeriodId(boolean r3, com.google.android.exoplayer2.Timeline.Window r4, com.google.android.exoplayer2.Timeline.Period r5) {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.timeline
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = com.google.android.exoplayer2.PlaybackInfo.DUMMY_MEDIA_PERIOD_ID
            return r2
        Lb:
            com.google.android.exoplayer2.Timeline r0 = r2.timeline
            int r3 = r0.getFirstWindowIndex(r3)
            com.google.android.exoplayer2.Timeline r0 = r2.timeline
            com.google.android.exoplayer2.Timeline$Window r4 = r0.getWindow(r3, r4)
            int r4 = r4.firstPeriodIndex
            com.google.android.exoplayer2.Timeline r0 = r2.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r2.periodId
            java.lang.Object r1 = r1.periodUid
            int r0 = r0.getIndexOfPeriod(r1)
            r1 = -1
            if (r0 == r1) goto L35
            com.google.android.exoplayer2.Timeline r1 = r2.timeline
            com.google.android.exoplayer2.Timeline$Period r5 = r1.getPeriod(r0, r5)
            int r5 = r5.windowIndex
            if (r3 != r5) goto L35
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r2.periodId
            long r0 = r3.windowSequenceNumber
            goto L37
        L35:
            r0 = -1
        L37:
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            com.google.android.exoplayer2.Timeline r2 = r2.timeline
            java.lang.Object r2 = r2.getUidOfPeriod(r4)
            r3.<init>(r2, r0)
            return r3
    }
}
