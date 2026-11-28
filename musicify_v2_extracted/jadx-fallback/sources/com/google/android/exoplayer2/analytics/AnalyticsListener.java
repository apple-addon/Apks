package com.google.android.exoplayer2.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AnalyticsListener {

    /* JADX INFO: compiled from: MusicApp */
    public static final class EventTime {
        public final long currentPlaybackPositionMs;
        public final long eventPlaybackPositionMs;
        public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId mediaPeriodId;
        public final long realtimeMs;
        public final com.google.android.exoplayer2.Timeline timeline;
        public final long totalBufferedDurationMs;
        public final int windowIndex;

        public EventTime(long r1, com.google.android.exoplayer2.Timeline r3, int r4, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r5, long r6, long r8, long r10) {
                r0 = this;
                r0.<init>()
                r0.realtimeMs = r1
                r0.timeline = r3
                r0.windowIndex = r4
                r0.mediaPeriodId = r5
                r0.eventPlaybackPositionMs = r6
                r0.currentPlaybackPositionMs = r8
                r0.totalBufferedDurationMs = r10
                return
        }
    }

    default void onAudioAttributesChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.audio.AudioAttributes r2) {
            r0 = this;
            return
    }

    default void onAudioSessionId(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2) {
            r0 = this;
            return
    }

    default void onAudioUnderrun(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, long r3, long r5) {
            r0 = this;
            return
    }

    default void onBandwidthEstimate(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, long r3, long r5) {
            r0 = this;
            return
    }

    default void onDecoderDisabled(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, com.google.android.exoplayer2.decoder.DecoderCounters r3) {
            r0 = this;
            return
    }

    default void onDecoderEnabled(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, com.google.android.exoplayer2.decoder.DecoderCounters r3) {
            r0 = this;
            return
    }

    default void onDecoderInitialized(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, java.lang.String r3, long r4) {
            r0 = this;
            return
    }

    default void onDecoderInputFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, com.google.android.exoplayer2.Format r3) {
            r0 = this;
            return
    }

    default void onDownstreamFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r2) {
            r0 = this;
            return
    }

    default void onDrmKeysLoaded(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onDrmKeysRemoved(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onDrmKeysRestored(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onDrmSessionAcquired(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onDrmSessionManagerError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.Exception r2) {
            r0 = this;
            return
    }

    default void onDrmSessionReleased(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onDroppedVideoFrames(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, long r3) {
            r0 = this;
            return
    }

    default void onIsPlayingChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, boolean r2) {
            r0 = this;
            return
    }

    default void onLoadCanceled(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    default void onLoadCompleted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    default void onLoadError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3, java.io.IOException r4, boolean r5) {
            r0 = this;
            return
    }

    default void onLoadStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    default void onLoadingChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, boolean r2) {
            r0 = this;
            return
    }

    default void onMediaPeriodCreated(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onMediaPeriodReleased(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onMetadata(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.metadata.Metadata r2) {
            r0 = this;
            return
    }

    default void onPlaybackParametersChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.PlaybackParameters r2) {
            r0 = this;
            return
    }

    default void onPlaybackSuppressionReasonChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2) {
            r0 = this;
            return
    }

    default void onPlayerError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.ExoPlaybackException r2) {
            r0 = this;
            return
    }

    default void onPlayerStateChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, boolean r2, int r3) {
            r0 = this;
            return
    }

    default void onPositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2) {
            r0 = this;
            return
    }

    default void onReadingStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onRenderedFirstFrame(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, android.view.Surface r2) {
            r0 = this;
            return
    }

    default void onRepeatModeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2) {
            r0 = this;
            return
    }

    default void onSeekProcessed(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onSeekStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1) {
            r0 = this;
            return
    }

    default void onShuffleModeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, boolean r2) {
            r0 = this;
            return
    }

    default void onSurfaceSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, int r3) {
            r0 = this;
            return
    }

    default void onTimelineChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2) {
            r0 = this;
            return
    }

    default void onTracksChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.TrackGroupArray r2, com.google.android.exoplayer2.trackselection.TrackSelectionArray r3) {
            r0 = this;
            return
    }

    default void onUpstreamDiscarded(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r2) {
            r0 = this;
            return
    }

    default void onVideoSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, int r3, int r4, float r5) {
            r0 = this;
            return
    }

    default void onVolumeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, float r2) {
            r0 = this;
            return
    }
}
