package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class EventLogger implements com.google.android.exoplayer2.analytics.AnalyticsListener {
    private static final java.lang.String DEFAULT_TAG = "EventLogger";
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final java.text.NumberFormat TIME_FORMAT = null;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private final long startTimeMs;
    private final java.lang.String tag;
    private final com.google.android.exoplayer2.trackselection.MappingTrackSelector trackSelector;
    private final com.google.android.exoplayer2.Timeline.Window window;

    static {
            java.util.Locale r0 = java.util.Locale.US
            java.text.NumberFormat r0 = java.text.NumberFormat.getInstance(r0)
            com.google.android.exoplayer2.util.EventLogger.TIME_FORMAT = r0
            r1 = 2
            r0.setMinimumFractionDigits(r1)
            r0.setMaximumFractionDigits(r1)
            r1 = 0
            r0.setGroupingUsed(r1)
            return
    }

    public EventLogger(com.google.android.exoplayer2.trackselection.MappingTrackSelector r2) {
            r1 = this;
            java.lang.String r0 = "EventLogger"
            r1.<init>(r2, r0)
            return
    }

    public EventLogger(com.google.android.exoplayer2.trackselection.MappingTrackSelector r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.trackSelector = r1
            r0.tag = r2
            com.google.android.exoplayer2.Timeline$Window r1 = new com.google.android.exoplayer2.Timeline$Window
            r1.<init>()
            r0.window = r1
            com.google.android.exoplayer2.Timeline$Period r1 = new com.google.android.exoplayer2.Timeline$Period
            r1.<init>()
            r0.period = r1
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.startTimeMs = r1
            return
    }

    private static java.lang.String getAdaptiveSupportString(int r1, int r2) {
            r0 = 2
            if (r1 >= r0) goto L6
            java.lang.String r1 = "N/A"
            return r1
        L6:
            if (r2 == 0) goto L1c
            r1 = 8
            if (r2 == r1) goto L19
            r1 = 16
            if (r2 != r1) goto L13
            java.lang.String r1 = "YES"
            return r1
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L19:
            java.lang.String r1 = "YES_NOT_SEAMLESS"
            return r1
        L1c:
            java.lang.String r1 = "NO"
            return r1
    }

    private static java.lang.String getDiscontinuityReasonString(int r1) {
            if (r1 == 0) goto L1d
            r0 = 1
            if (r1 == r0) goto L1a
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 == r0) goto L14
            r0 = 4
            if (r1 == r0) goto L11
            java.lang.String r1 = "?"
            return r1
        L11:
            java.lang.String r1 = "INTERNAL"
            return r1
        L14:
            java.lang.String r1 = "AD_INSERTION"
            return r1
        L17:
            java.lang.String r1 = "SEEK_ADJUSTMENT"
            return r1
        L1a:
            java.lang.String r1 = "SEEK"
            return r1
        L1d:
            java.lang.String r1 = "PERIOD_TRANSITION"
            return r1
    }

    private java.lang.String getEventString(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = " ["
            java.lang.StringBuilder r3 = A.e.e(r3, r0)
            java.lang.String r1 = r1.getEventTimeString(r2)
            java.lang.String r2 = "]"
            java.lang.String r1 = J3.B.a(r3, r1, r2)
            return r1
    }

    private java.lang.String getEventString(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = " ["
            java.lang.StringBuilder r3 = A.e.e(r3, r0)
            java.lang.String r1 = r1.getEventTimeString(r2)
            java.lang.String r2 = ", "
            java.lang.String r0 = "]"
            java.lang.String r1 = I3.C1283d.e(r3, r1, r2, r4, r0)
            return r1
    }

    private java.lang.String getEventTimeString(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r7) {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "window="
            r0.<init>(r1)
            int r1 = r7.windowIndex
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId
            if (r1 == 0) goto L55
            java.lang.String r1 = ", period="
            java.lang.StringBuilder r0 = A.e.e(r0, r1)
            com.google.android.exoplayer2.Timeline r1 = r7.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r7.mediaPeriodId
            java.lang.Object r2 = r2.periodUid
            int r1 = r1.getIndexOfPeriod(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId
            boolean r1 = r1.isAd()
            if (r1 == 0) goto L55
            java.lang.String r1 = ", adGroup="
            java.lang.StringBuilder r0 = A.e.e(r0, r1)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId
            int r1 = r1.adGroupIndex
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = ", ad="
            java.lang.StringBuilder r0 = A.e.e(r0, r1)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId
            int r1 = r1.adIndexInAdGroup
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L55:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "eventTime="
            r1.<init>(r2)
            long r2 = r7.realtimeMs
            long r4 = r6.startTimeMs
            long r2 = r2 - r4
            java.lang.String r6 = getTimeString(r2)
            r1.append(r6)
            java.lang.String r6 = ", mediaPos="
            r1.append(r6)
            long r6 = r7.currentPlaybackPositionMs
            java.lang.String r6 = getTimeString(r6)
            java.lang.String r7 = ", "
            java.lang.String r6 = F9.k.c(r1, r6, r7, r0)
            return r6
    }

    private static java.lang.String getPlaybackSuppressionReasonString(int r1) {
            if (r1 == 0) goto Lb
            r0 = 1
            if (r1 == r0) goto L8
            java.lang.String r1 = "?"
            return r1
        L8:
            java.lang.String r1 = "TRANSIENT_AUDIO_FOCUS_LOSS"
            return r1
        Lb:
            java.lang.String r1 = "NONE"
            return r1
    }

    private static java.lang.String getRepeatModeString(int r1) {
            if (r1 == 0) goto L11
            r0 = 1
            if (r1 == r0) goto Le
            r0 = 2
            if (r1 == r0) goto Lb
            java.lang.String r1 = "?"
            return r1
        Lb:
            java.lang.String r1 = "ALL"
            return r1
        Le:
            java.lang.String r1 = "ONE"
            return r1
        L11:
            java.lang.String r1 = "OFF"
            return r1
    }

    private static java.lang.String getStateString(int r1) {
            r0 = 1
            if (r1 == r0) goto L18
            r0 = 2
            if (r1 == r0) goto L15
            r0 = 3
            if (r1 == r0) goto L12
            r0 = 4
            if (r1 == r0) goto Lf
            java.lang.String r1 = "?"
            return r1
        Lf:
            java.lang.String r1 = "ENDED"
            return r1
        L12:
            java.lang.String r1 = "READY"
            return r1
        L15:
            java.lang.String r1 = "BUFFERING"
            return r1
        L18:
            java.lang.String r1 = "IDLE"
            return r1
    }

    private static java.lang.String getTimeString(long r2) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Lc
            java.lang.String r2 = "?"
            return r2
        Lc:
            java.text.NumberFormat r0 = com.google.android.exoplayer2.util.EventLogger.TIME_FORMAT
            float r2 = (float) r2
            r3 = 1148846080(0x447a0000, float:1000.0)
            float r2 = r2 / r3
            double r2 = (double) r2
            java.lang.String r2 = r0.format(r2)
            return r2
    }

    private static java.lang.String getTimelineChangeReasonString(int r1) {
            if (r1 == 0) goto L11
            r0 = 1
            if (r1 == r0) goto Le
            r0 = 2
            if (r1 == r0) goto Lb
            java.lang.String r1 = "?"
            return r1
        Lb:
            java.lang.String r1 = "DYNAMIC"
            return r1
        Le:
            java.lang.String r1 = "RESET"
            return r1
        L11:
            java.lang.String r1 = "PREPARED"
            return r1
    }

    private static java.lang.String getTrackStatusString(com.google.android.exoplayer2.trackselection.TrackSelection r1, com.google.android.exoplayer2.source.TrackGroup r2, int r3) {
            if (r1 == 0) goto L11
            com.google.android.exoplayer2.source.TrackGroup r0 = r1.getTrackGroup()
            if (r0 != r2) goto L11
            int r1 = r1.indexOf(r3)
            r2 = -1
            if (r1 == r2) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            java.lang.String r1 = getTrackStatusString(r1)
            return r1
    }

    private static java.lang.String getTrackStatusString(boolean r0) {
            if (r0 == 0) goto L5
            java.lang.String r0 = "[X]"
            return r0
        L5:
            java.lang.String r0 = "[ ]"
            return r0
    }

    private void logd(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r1 = r0.getEventString(r1, r2)
            r0.logd(r1)
            return
    }

    private void logd(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r1 = r0.getEventString(r1, r2, r3)
            r0.logd(r1)
            return
    }

    private void loge(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2, java.lang.String r3, java.lang.Throwable r4) {
            r0 = this;
            java.lang.String r1 = r0.getEventString(r1, r2, r3)
            r0.loge(r1, r4)
            return
    }

    private void loge(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2, java.lang.Throwable r3) {
            r0 = this;
            java.lang.String r1 = r0.getEventString(r1, r2)
            r0.loge(r1, r3)
            return
    }

    private void printInternalError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, java.lang.String r3, java.lang.Exception r4) {
            r1 = this;
            java.lang.String r0 = "internalError"
            r1.loge(r2, r0, r3, r4)
            return
    }

    private void printMetadata(com.google.android.exoplayer2.metadata.Metadata r4, java.lang.String r5) {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r4.length()
            if (r0 >= r1) goto L1c
            java.lang.StringBuilder r1 = G3.f.c(r5)
            com.google.android.exoplayer2.metadata.Metadata$Entry r2 = r4.get(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3.logd(r1)
            int r0 = r0 + 1
            goto L1
        L1c:
            return
    }

    public void logd(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = r0.tag
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            return
    }

    public void loge(java.lang.String r1, java.lang.Throwable r2) {
            r0 = this;
            java.lang.String r0 = r0.tag
            com.google.android.exoplayer2.util.Log.e(r0, r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioAttributesChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, com.google.android.exoplayer2.audio.AudioAttributes r5) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r5.contentType
            r0.append(r1)
            java.lang.String r1 = ","
            r0.append(r1)
            int r2 = r5.flags
            r0.append(r2)
            r0.append(r1)
            int r2 = r5.usage
            r0.append(r2)
            r0.append(r1)
            int r5 = r5.allowedCapturePolicy
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "audioAttributes"
            r3.logd(r4, r0, r5)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioSessionId(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3) {
            r1 = this;
            java.lang.String r0 = "audioSessionId"
            java.lang.String r3 = java.lang.Integer.toString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioUnderrun(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3, long r4, long r6) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = ", "
            r0.append(r3)
            r0.append(r4)
            r0.append(r3)
            java.lang.String r3 = "]"
            java.lang.String r3 = F9.k.b(r6, r3, r0)
            r4 = 0
            java.lang.String r5 = "audioTrackUnderrun"
            r1.loge(r2, r5, r3, r4)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, long r3, long r5) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDecoderDisabled(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, com.google.android.exoplayer2.decoder.DecoderCounters r3) {
            r0 = this;
            java.lang.String r3 = "decoderDisabled"
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.getTrackTypeString(r2)
            r0.logd(r1, r3, r2)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDecoderEnabled(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, com.google.android.exoplayer2.decoder.DecoderCounters r3) {
            r0 = this;
            java.lang.String r3 = "decoderEnabled"
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.getTrackTypeString(r2)
            r0.logd(r1, r3, r2)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDecoderInitialized(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, java.lang.String r3, long r4) {
            r0 = this;
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.getTrackTypeString(r2)
            r4.append(r2)
            java.lang.String r2 = ", "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            java.lang.String r3 = "decoderInitialized"
            r0.logd(r1, r3, r2)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDecoderInputFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3, com.google.android.exoplayer2.Format r4) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.getTrackTypeString(r3)
            r0.append(r3)
            java.lang.String r3 = ", "
            r0.append(r3)
            java.lang.String r3 = com.google.android.exoplayer2.Format.toLogString(r4)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r4 = "decoderInputFormat"
            r1.logd(r2, r4, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDownstreamFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r1 = this;
            com.google.android.exoplayer2.Format r3 = r3.trackFormat
            java.lang.String r3 = com.google.android.exoplayer2.Format.toLogString(r3)
            java.lang.String r0 = "downstreamFormat"
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysLoaded(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "drmKeysLoaded"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysRemoved(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "drmKeysRemoved"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysRestored(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "drmKeysRestored"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionAcquired(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "drmSessionAcquired"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionManagerError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, java.lang.Exception r3) {
            r1 = this;
            java.lang.String r0 = "drmSessionManagerError"
            r1.printInternalError(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionReleased(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "drmSessionReleased"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDroppedVideoFrames(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, long r3) {
            r0 = this;
            java.lang.String r3 = "droppedFrames"
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r0.logd(r1, r3, r2)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onIsPlayingChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "isPlaying"
            java.lang.String r3 = java.lang.Boolean.toString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadCanceled(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadCompleted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3, java.io.IOException r4, boolean r5) {
            r0 = this;
            java.lang.String r2 = "loadError"
            r0.printInternalError(r1, r2, r4)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadingChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "loading"
            java.lang.String r3 = java.lang.Boolean.toString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onMediaPeriodCreated(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "mediaPeriodCreated"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onMediaPeriodReleased(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "mediaPeriodReleased"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onMetadata(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, com.google.android.exoplayer2.metadata.Metadata r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "metadata ["
            r0.<init>(r1)
            java.lang.String r3 = r2.getEventTimeString(r3)
            r0.append(r3)
            java.lang.String r3 = ", "
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.logd(r3)
            java.lang.String r3 = "  "
            r2.printMetadata(r4, r3)
            java.lang.String r3 = "]"
            r2.logd(r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlaybackParametersChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, com.google.android.exoplayer2.PlaybackParameters r4) {
            r2 = this;
            float r0 = r4.speed
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r1 = r4.pitch
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            boolean r4 = r4.skipSilence
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r4}
            java.lang.String r0 = "speed=%.2f, pitch=%.2f, skipSilence=%s"
            java.lang.String r4 = com.google.android.exoplayer2.util.Util.formatInvariant(r0, r4)
            java.lang.String r0 = "playbackParameters"
            r2.logd(r3, r0, r4)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlaybackSuppressionReasonChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3) {
            r1 = this;
            java.lang.String r0 = "playbackSuppressionReason"
            java.lang.String r3 = getPlaybackSuppressionReasonString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayerError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, com.google.android.exoplayer2.ExoPlaybackException r3) {
            r1 = this;
            java.lang.String r0 = "playerFailed"
            r1.loge(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayerStateChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, boolean r3, int r4) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = ", "
            r0.append(r3)
            java.lang.String r3 = getStateString(r4)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r4 = "state"
            r1.logd(r2, r4, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3) {
            r1 = this;
            java.lang.String r0 = "positionDiscontinuity"
            java.lang.String r3 = getDiscontinuityReasonString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onReadingStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "mediaPeriodReadingStarted"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onRenderedFirstFrame(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, android.view.Surface r3) {
            r1 = this;
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "renderedFirstFrame"
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onRepeatModeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3) {
            r1 = this;
            java.lang.String r0 = "repeatMode"
            java.lang.String r3 = getRepeatModeString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onSeekProcessed(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "seekProcessed"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onSeekStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
            r1 = this;
            java.lang.String r0 = "seekStarted"
            r1.logd(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onShuffleModeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "shuffleModeEnabled"
            java.lang.String r3 = java.lang.Boolean.toString(r3)
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onSurfaceSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3, int r4) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = ", "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            java.lang.String r4 = "surfaceSize"
            r1.logd(r2, r4, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTimelineChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r9, int r10) {
            r8 = this;
            com.google.android.exoplayer2.Timeline r0 = r9.timeline
            int r0 = r0.getPeriodCount()
            com.google.android.exoplayer2.Timeline r1 = r9.timeline
            int r1 = r1.getWindowCount()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "timeline ["
            r2.<init>(r3)
            java.lang.String r3 = r8.getEventTimeString(r9)
            java.lang.String r4 = ", periodCount="
            java.lang.String r5 = ", windowCount="
            J3.B.e(r2, r3, r4, r0, r5)
            r2.append(r1)
            java.lang.String r3 = ", reason="
            r2.append(r3)
            java.lang.String r10 = getTimelineChangeReasonString(r10)
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            r8.logd(r10)
            r10 = 0
            r2 = r10
        L36:
            r3 = 3
            int r4 = java.lang.Math.min(r0, r3)
            java.lang.String r5 = "]"
            if (r2 >= r4) goto L67
            com.google.android.exoplayer2.Timeline r3 = r9.timeline
            com.google.android.exoplayer2.Timeline$Period r4 = r8.period
            r3.getPeriod(r2, r4)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "  period ["
            r3.<init>(r4)
            com.google.android.exoplayer2.Timeline$Period r4 = r8.period
            long r6 = r4.getDurationMs()
            java.lang.String r4 = getTimeString(r6)
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r8.logd(r3)
            int r2 = r2 + 1
            goto L36
        L67:
            java.lang.String r2 = "  ..."
            if (r0 <= r3) goto L6e
            r8.logd(r2)
        L6e:
            int r0 = java.lang.Math.min(r1, r3)
            if (r10 >= r0) goto Lb2
            com.google.android.exoplayer2.Timeline r0 = r9.timeline
            com.google.android.exoplayer2.Timeline$Window r4 = r8.window
            r0.getWindow(r10, r4)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "  window ["
            r0.<init>(r4)
            com.google.android.exoplayer2.Timeline$Window r4 = r8.window
            long r6 = r4.getDurationMs()
            java.lang.String r4 = getTimeString(r6)
            r0.append(r4)
            java.lang.String r4 = ", "
            r0.append(r4)
            com.google.android.exoplayer2.Timeline$Window r6 = r8.window
            boolean r6 = r6.isSeekable
            r0.append(r6)
            r0.append(r4)
            com.google.android.exoplayer2.Timeline$Window r4 = r8.window
            boolean r4 = r4.isDynamic
            r0.append(r4)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r8.logd(r0)
            int r10 = r10 + 1
            goto L6e
        Lb2:
            if (r1 <= r3) goto Lb7
            r8.logd(r2)
        Lb7:
            r8.logd(r5)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTracksChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r21, com.google.android.exoplayer2.source.TrackGroupArray r22, com.google.android.exoplayer2.trackselection.TrackSelectionArray r23) {
            r20 = this;
            r0 = r20
            com.google.android.exoplayer2.trackselection.MappingTrackSelector r1 = r0.trackSelector
            if (r1 == 0) goto Lb
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r1 = r1.getCurrentMappedTrackInfo()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 != 0) goto L18
            java.lang.String r1 = "tracks"
            java.lang.String r2 = "[]"
            r3 = r21
            r0.logd(r3, r1, r2)
            return
        L18:
            r3 = r21
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "tracks ["
            r2.<init>(r4)
            java.lang.String r3 = r20.getEventTimeString(r21)
            r2.append(r3)
            java.lang.String r3 = ", "
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.logd(r2)
            int r2 = r1.getRendererCount()
            r5 = 0
        L39:
            java.lang.String r6 = "  ]"
            java.lang.String r7 = ", supported="
            java.lang.String r8 = " Track:"
            java.lang.String r9 = "    Group:"
            java.lang.String r10 = "    ]"
            java.lang.String r11 = "      "
            java.lang.String r12 = " ["
            if (r5 >= r2) goto L117
            com.google.android.exoplayer2.source.TrackGroupArray r13 = r1.getTrackGroups(r5)
            r14 = r23
            com.google.android.exoplayer2.trackselection.TrackSelection r15 = r14.get(r5)
            int r4 = r13.length
            if (r4 <= 0) goto L10b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r22 = r2
            java.lang.String r2 = "  Renderer:"
            r4.<init>(r2)
            r4.append(r5)
            r4.append(r12)
            java.lang.String r2 = r4.toString()
            r0.logd(r2)
            r2 = 0
        L6e:
            int r4 = r13.length
            if (r2 >= r4) goto Le1
            com.google.android.exoplayer2.source.TrackGroup r4 = r13.get(r2)
            r16 = r13
            int r13 = r4.length
            r17 = r6
            r14 = 0
            int r6 = r1.getAdaptiveSupport(r5, r2, r14)
            java.lang.String r6 = getAdaptiveSupportString(r13, r6)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r9)
            r13.append(r2)
            java.lang.String r14 = ", adaptive_supported="
            r13.append(r14)
            r13.append(r6)
            r13.append(r12)
            java.lang.String r6 = r13.toString()
            r0.logd(r6)
            r14 = 0
        La0:
            int r6 = r4.length
            if (r14 >= r6) goto Ld3
            java.lang.String r6 = getTrackStatusString(r15, r4, r14)
            int r13 = r1.getTrackSupport(r5, r2, r14)
            java.lang.String r13 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupportString(r13)
            java.lang.StringBuilder r6 = J3.G.c(r11, r14, r6, r8, r3)
            com.google.android.exoplayer2.Format r18 = r4.getFormat(r14)
            r19 = r1
            java.lang.String r1 = com.google.android.exoplayer2.Format.toLogString(r18)
            r6.append(r1)
            r6.append(r7)
            r6.append(r13)
            java.lang.String r1 = r6.toString()
            r0.logd(r1)
            int r14 = r14 + 1
            r1 = r19
            goto La0
        Ld3:
            r19 = r1
            r0.logd(r10)
            int r2 = r2 + 1
            r14 = r23
            r13 = r16
            r6 = r17
            goto L6e
        Le1:
            r19 = r1
            r17 = r6
            if (r15 == 0) goto L101
            r14 = 0
        Le8:
            int r1 = r15.length()
            if (r14 >= r1) goto L101
            com.google.android.exoplayer2.Format r1 = r15.getFormat(r14)
            com.google.android.exoplayer2.metadata.Metadata r1 = r1.metadata
            if (r1 == 0) goto L104
            java.lang.String r2 = "    Metadata ["
            r0.logd(r2)
            r0.printMetadata(r1, r11)
            r0.logd(r10)
        L101:
            r1 = r17
            goto L107
        L104:
            int r14 = r14 + 1
            goto Le8
        L107:
            r0.logd(r1)
            goto L10f
        L10b:
            r19 = r1
            r22 = r2
        L10f:
            int r5 = r5 + 1
            r2 = r22
            r1 = r19
            goto L39
        L117:
            r19 = r1
            r1 = r6
            com.google.android.exoplayer2.source.TrackGroupArray r2 = r19.getUnmappedTrackGroups()
            int r4 = r2.length
            if (r4 <= 0) goto L178
            java.lang.String r4 = "  Renderer:None ["
            r0.logd(r4)
            r14 = 0
        L128:
            int r4 = r2.length
            if (r14 >= r4) goto L175
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r9)
            r4.append(r14)
            r4.append(r12)
            java.lang.String r4 = r4.toString()
            r0.logd(r4)
            com.google.android.exoplayer2.source.TrackGroup r4 = r2.get(r14)
            r5 = 0
        L143:
            int r6 = r4.length
            if (r5 >= r6) goto L16f
            r6 = 0
            java.lang.String r13 = getTrackStatusString(r6)
            java.lang.String r15 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupportString(r6)
            java.lang.StringBuilder r13 = J3.G.c(r11, r5, r13, r8, r3)
            com.google.android.exoplayer2.Format r16 = r4.getFormat(r5)
            java.lang.String r6 = com.google.android.exoplayer2.Format.toLogString(r16)
            r13.append(r6)
            r13.append(r7)
            r13.append(r15)
            java.lang.String r6 = r13.toString()
            r0.logd(r6)
            int r5 = r5 + 1
            goto L143
        L16f:
            r0.logd(r10)
            int r14 = r14 + 1
            goto L128
        L175:
            r0.logd(r1)
        L178:
            java.lang.String r1 = "]"
            r0.logd(r1)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onUpstreamDiscarded(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r1 = this;
            com.google.android.exoplayer2.Format r3 = r3.trackFormat
            java.lang.String r3 = com.google.android.exoplayer2.Format.toLogString(r3)
            java.lang.String r0 = "upstreamDiscarded"
            r1.logd(r2, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, int r3, int r4, float r5) {
            r0 = this;
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = ", "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            java.lang.String r3 = "videoSize"
            r0.logd(r1, r3, r2)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVolumeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, float r3) {
            r1 = this;
            java.lang.String r0 = "volume"
            java.lang.String r3 = java.lang.Float.toString(r3)
            r1.logd(r2, r0, r3)
            return
    }
}
