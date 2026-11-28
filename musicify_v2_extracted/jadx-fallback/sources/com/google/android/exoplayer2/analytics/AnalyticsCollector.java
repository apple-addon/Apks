package com.google.android.exoplayer2.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class AnalyticsCollector implements com.google.android.exoplayer2.Player.EventListener, com.google.android.exoplayer2.metadata.MetadataOutput, com.google.android.exoplayer2.audio.AudioRendererEventListener, com.google.android.exoplayer2.video.VideoRendererEventListener, com.google.android.exoplayer2.source.MediaSourceEventListener, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener, com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener, com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.audio.AudioListener {
    private final com.google.android.exoplayer2.util.Clock clock;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> listeners;
    private final com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodQueueTracker mediaPeriodQueueTracker;
    private com.google.android.exoplayer2.Player player;
    private final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaPeriodInfo {
        public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId mediaPeriodId;
        public final com.google.android.exoplayer2.Timeline timeline;
        public final int windowIndex;

        public MediaPeriodInfo(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.Timeline r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.mediaPeriodId = r1
                r0.timeline = r2
                r0.windowIndex = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaPeriodQueueTracker {
        private boolean isSeeking;
        private com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo lastPlayingMediaPeriod;
        private com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo lastReportedPlayingMediaPeriod;
        private final java.util.HashMap<com.google.android.exoplayer2.source.MediaSource.MediaPeriodId, com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo> mediaPeriodIdToInfo;
        private final java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo> mediaPeriodInfoQueue;
        private final com.google.android.exoplayer2.Timeline.Period period;
        private com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo readingMediaPeriod;
        private com.google.android.exoplayer2.Timeline timeline;

        public MediaPeriodQueueTracker() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mediaPeriodInfoQueue = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.mediaPeriodIdToInfo = r0
                com.google.android.exoplayer2.Timeline$Period r0 = new com.google.android.exoplayer2.Timeline$Period
                r0.<init>()
                r1.period = r0
                com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
                r1.timeline = r0
                return
        }

        public static /* synthetic */ java.util.ArrayList access$000(com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodQueueTracker r0) {
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r0 = r0.mediaPeriodInfoQueue
                return r0
        }

        private com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo updateMediaPeriodInfoToNewTimeline(com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo r3, com.google.android.exoplayer2.Timeline r4) {
                r2 = this;
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r3.mediaPeriodId
                java.lang.Object r0 = r0.periodUid
                int r0 = r4.getIndexOfPeriod(r0)
                r1 = -1
                if (r0 != r1) goto Lc
                return r3
            Lc:
                com.google.android.exoplayer2.Timeline$Period r2 = r2.period
                com.google.android.exoplayer2.Timeline$Period r2 = r4.getPeriod(r0, r2)
                int r2 = r2.windowIndex
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = new com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r3.mediaPeriodId
                r0.<init>(r3, r4, r2)
                return r0
        }

        public com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo getLastReportedPlayingMediaPeriod() {
                r0 = this;
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.lastReportedPlayingMediaPeriod
                return r0
        }

        public com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo getLoadingMediaPeriod() {
                r1 = this;
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r0 = r1.mediaPeriodInfoQueue
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto La
                r1 = 0
                return r1
            La:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r1 = r1.mediaPeriodInfoQueue
                r0 = 1
                java.lang.Object r1 = J3.C1330c.b(r0, r1)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r1 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r1
                return r1
        }

        public com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo getMediaPeriodInfo(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
                r0 = this;
                java.util.HashMap<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r0 = r0.mediaPeriodIdToInfo
                java.lang.Object r0 = r0.get(r1)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r0
                return r0
        }

        public com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo getPlayingMediaPeriod() {
                r1 = this;
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r0 = r1.mediaPeriodInfoQueue
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1f
                com.google.android.exoplayer2.Timeline r0 = r1.timeline
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1f
                boolean r0 = r1.isSeeking
                if (r0 == 0) goto L15
                goto L1f
            L15:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r1 = r1.mediaPeriodInfoQueue
                r0 = 0
                java.lang.Object r1 = r1.get(r0)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r1 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r1
                return r1
            L1f:
                r1 = 0
                return r1
        }

        public com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo getReadingMediaPeriod() {
                r0 = this;
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.readingMediaPeriod
                return r0
        }

        public boolean isSeeking() {
                r0 = this;
                boolean r0 = r0.isSeeking
                return r0
        }

        public void onMediaPeriodCreated(int r7, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8) {
                r6 = this;
                com.google.android.exoplayer2.Timeline r0 = r6.timeline
                java.lang.Object r1 = r8.periodUid
                int r0 = r0.getIndexOfPeriod(r1)
                r1 = -1
                r2 = 0
                r3 = 1
                if (r0 == r1) goto Lf
                r1 = r3
                goto L10
            Lf:
                r1 = r2
            L10:
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r4 = new com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo
                if (r1 == 0) goto L17
                com.google.android.exoplayer2.Timeline r5 = r6.timeline
                goto L19
            L17:
                com.google.android.exoplayer2.Timeline r5 = com.google.android.exoplayer2.Timeline.EMPTY
            L19:
                if (r1 == 0) goto L25
                com.google.android.exoplayer2.Timeline r7 = r6.timeline
                com.google.android.exoplayer2.Timeline$Period r1 = r6.period
                com.google.android.exoplayer2.Timeline$Period r7 = r7.getPeriod(r0, r1)
                int r7 = r7.windowIndex
            L25:
                r4.<init>(r8, r5, r7)
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r7 = r6.mediaPeriodInfoQueue
                r7.add(r4)
                java.util.HashMap<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r7 = r6.mediaPeriodIdToInfo
                r7.put(r8, r4)
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r7 = r6.mediaPeriodInfoQueue
                java.lang.Object r7 = r7.get(r2)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r7 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r7
                r6.lastPlayingMediaPeriod = r7
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r7 = r6.mediaPeriodInfoQueue
                int r7 = r7.size()
                if (r7 != r3) goto L50
                com.google.android.exoplayer2.Timeline r7 = r6.timeline
                boolean r7 = r7.isEmpty()
                if (r7 != 0) goto L50
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r7 = r6.lastPlayingMediaPeriod
                r6.lastReportedPlayingMediaPeriod = r7
            L50:
                return
        }

        public boolean onMediaPeriodReleased(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r4) {
                r3 = this;
                java.util.HashMap<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r0 = r3.mediaPeriodIdToInfo
                java.lang.Object r0 = r0.remove(r4)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r0
                r1 = 0
                if (r0 != 0) goto Lc
                return r1
            Lc:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r2 = r3.mediaPeriodInfoQueue
                r2.remove(r0)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r3.readingMediaPeriod
                if (r0 == 0) goto L31
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.mediaPeriodId
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L31
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r4 = r3.mediaPeriodInfoQueue
                boolean r4 = r4.isEmpty()
                if (r4 == 0) goto L27
                r4 = 0
                goto L2f
            L27:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r4 = r3.mediaPeriodInfoQueue
                java.lang.Object r4 = r4.get(r1)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r4 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r4
            L2f:
                r3.readingMediaPeriod = r4
            L31:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r4 = r3.mediaPeriodInfoQueue
                boolean r4 = r4.isEmpty()
                if (r4 != 0) goto L43
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r4 = r3.mediaPeriodInfoQueue
                java.lang.Object r4 = r4.get(r1)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r4 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r4
                r3.lastPlayingMediaPeriod = r4
            L43:
                r3 = 1
                return r3
        }

        public void onPositionDiscontinuity(int r1) {
                r0 = this;
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r1 = r0.lastPlayingMediaPeriod
                r0.lastReportedPlayingMediaPeriod = r1
                return
        }

        public void onReadingStarted(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r1 = this;
                java.util.HashMap<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r0 = r1.mediaPeriodIdToInfo
                java.lang.Object r2 = r0.get(r2)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r2 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r2
                r1.readingMediaPeriod = r2
                return
        }

        public void onSeekProcessed() {
                r1 = this;
                r0 = 0
                r1.isSeeking = r0
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r1.lastPlayingMediaPeriod
                r1.lastReportedPlayingMediaPeriod = r0
                return
        }

        public void onSeekStarted() {
                r1 = this;
                r0 = 1
                r1.isSeeking = r0
                return
        }

        public void onTimelineChanged(com.google.android.exoplayer2.Timeline r5) {
                r4 = this;
                r0 = 0
            L1:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r1 = r4.mediaPeriodInfoQueue
                int r1 = r1.size()
                if (r0 >= r1) goto L24
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r1 = r4.mediaPeriodInfoQueue
                java.lang.Object r1 = r1.get(r0)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r1 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r1
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r1 = r4.updateMediaPeriodInfoToNewTimeline(r1, r5)
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r2 = r4.mediaPeriodInfoQueue
                r2.set(r0, r1)
                java.util.HashMap<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r2 = r4.mediaPeriodIdToInfo
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r1.mediaPeriodId
                r2.put(r3, r1)
                int r0 = r0 + 1
                goto L1
            L24:
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r4.readingMediaPeriod
                if (r0 == 0) goto L2e
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r4.updateMediaPeriodInfoToNewTimeline(r0, r5)
                r4.readingMediaPeriod = r0
            L2e:
                r4.timeline = r5
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r5 = r4.lastPlayingMediaPeriod
                r4.lastReportedPlayingMediaPeriod = r5
                return
        }

        public com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo tryResolveWindowIndex(int r8) {
                r7 = this;
                r0 = 0
                r1 = 0
                r2 = r0
            L3:
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r3 = r7.mediaPeriodInfoQueue
                int r3 = r3.size()
                if (r1 >= r3) goto L33
                java.util.ArrayList<com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo> r3 = r7.mediaPeriodInfoQueue
                java.lang.Object r3 = r3.get(r1)
                com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r3 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r3
                com.google.android.exoplayer2.Timeline r4 = r7.timeline
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r3.mediaPeriodId
                java.lang.Object r5 = r5.periodUid
                int r4 = r4.getIndexOfPeriod(r5)
                r5 = -1
                if (r4 == r5) goto L30
                com.google.android.exoplayer2.Timeline r5 = r7.timeline
                com.google.android.exoplayer2.Timeline$Period r6 = r7.period
                com.google.android.exoplayer2.Timeline$Period r4 = r5.getPeriod(r4, r6)
                int r4 = r4.windowIndex
                if (r4 != r8) goto L30
                if (r2 == 0) goto L2f
                return r0
            L2f:
                r2 = r3
            L30:
                int r1 = r1 + 1
                goto L3
            L33:
                return r2
        }
    }

    public AnalyticsCollector(com.google.android.exoplayer2.util.Clock r1) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.util.Clock r1 = (com.google.android.exoplayer2.util.Clock) r1
            r0.clock = r1
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            r0.listeners = r1
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r1 = new com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker
            r1.<init>()
            r0.mediaPeriodQueueTracker = r1
            com.google.android.exoplayer2.Timeline$Window r1 = new com.google.android.exoplayer2.Timeline$Window
            r1.<init>()
            r0.window = r1
            return
    }

    private com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generateEventTime(com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo r3) {
            r2 = this;
            com.google.android.exoplayer2.Player r0 = r2.player
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            if (r3 != 0) goto L2b
            com.google.android.exoplayer2.Player r3 = r2.player
            int r3 = r3.getCurrentWindowIndex()
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r2.mediaPeriodQueueTracker
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.tryResolveWindowIndex(r3)
            if (r0 != 0) goto L2a
            com.google.android.exoplayer2.Player r0 = r2.player
            com.google.android.exoplayer2.Timeline r0 = r0.getCurrentTimeline()
            int r1 = r0.getWindowCount()
            if (r3 >= r1) goto L22
            goto L24
        L22:
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
        L24:
            r1 = 0
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r2.generateEventTime(r0, r3, r1)
            return r2
        L2a:
            r3 = r0
        L2b:
            com.google.android.exoplayer2.Timeline r0 = r3.timeline
            int r1 = r3.windowIndex
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r3.mediaPeriodId
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r2.generateEventTime(r0, r1, r3)
            return r2
    }

    private com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generateLastReportedPlayingMediaPeriodEventTime() {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.getLastReportedPlayingMediaPeriod()
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r0)
            return r1
    }

    private com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generateLoadingMediaPeriodEventTime() {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.getLoadingMediaPeriod()
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r0)
            return r1
    }

    private com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generateMediaPeriodEventTime(int r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3) {
            r1 = this;
            com.google.android.exoplayer2.Player r0 = r1.player
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            if (r3 == 0) goto L1b
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.getMediaPeriodInfo(r3)
            if (r0 == 0) goto L14
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r0)
            return r1
        L14:
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r0, r2, r3)
            return r1
        L1b:
            com.google.android.exoplayer2.Player r3 = r1.player
            com.google.android.exoplayer2.Timeline r3 = r3.getCurrentTimeline()
            int r0 = r3.getWindowCount()
            if (r2 >= r0) goto L28
            goto L2a
        L28:
            com.google.android.exoplayer2.Timeline r3 = com.google.android.exoplayer2.Timeline.EMPTY
        L2a:
            r0 = 0
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r3, r2, r0)
            return r1
    }

    private com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generatePlayingMediaPeriodEventTime() {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.getPlayingMediaPeriod()
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r0)
            return r1
    }

    private com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generateReadingMediaPeriodEventTime() {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r0 = r0.getReadingMediaPeriod()
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r1.generateEventTime(r0)
            return r1
    }

    public void addListener(com.google.android.exoplayer2.analytics.AnalyticsListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    public com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime generateEventTime(com.google.android.exoplayer2.Timeline r13, int r14, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r15) {
            r12 = this;
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L7
            r15 = 0
        L7:
            r5 = r15
            com.google.android.exoplayer2.util.Clock r15 = r12.clock
            long r1 = r15.elapsedRealtime()
            com.google.android.exoplayer2.Player r15 = r12.player
            com.google.android.exoplayer2.Timeline r15 = r15.getCurrentTimeline()
            if (r13 != r15) goto L20
            com.google.android.exoplayer2.Player r15 = r12.player
            int r15 = r15.getCurrentWindowIndex()
            if (r14 != r15) goto L20
            r15 = 1
            goto L21
        L20:
            r15 = 0
        L21:
            r3 = 0
            if (r5 == 0) goto L49
            boolean r0 = r5.isAd()
            if (r0 == 0) goto L49
            if (r15 == 0) goto L47
            com.google.android.exoplayer2.Player r15 = r12.player
            int r15 = r15.getCurrentAdGroupIndex()
            int r0 = r5.adGroupIndex
            if (r15 != r0) goto L47
            com.google.android.exoplayer2.Player r15 = r12.player
            int r15 = r15.getCurrentAdIndexInAdGroup()
            int r0 = r5.adIndexInAdGroup
            if (r15 != r0) goto L47
            com.google.android.exoplayer2.Player r15 = r12.player
            long r3 = r15.getCurrentPosition()
        L47:
            r6 = r3
            goto L64
        L49:
            if (r15 == 0) goto L52
            com.google.android.exoplayer2.Player r15 = r12.player
            long r3 = r15.getContentPosition()
            goto L47
        L52:
            boolean r15 = r13.isEmpty()
            if (r15 == 0) goto L59
            goto L47
        L59:
            com.google.android.exoplayer2.Timeline$Window r15 = r12.window
            com.google.android.exoplayer2.Timeline$Window r15 = r13.getWindow(r14, r15)
            long r3 = r15.getDefaultPositionMs()
            goto L47
        L64:
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = new com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime
            com.google.android.exoplayer2.Player r15 = r12.player
            long r8 = r15.getCurrentPosition()
            com.google.android.exoplayer2.Player r12 = r12.player
            long r10 = r12.getTotalBufferedDuration()
            r3 = r13
            r4 = r14
            r0.<init>(r1, r3, r4, r5, r6, r8, r10)
            return r0
    }

    public java.util.Set<com.google.android.exoplayer2.analytics.AnalyticsListener> getListeners() {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            return r0
    }

    public final void notifySeekStarted() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r2.mediaPeriodQueueTracker
            boolean r0 = r0.isSeeking()
            if (r0 != 0) goto L27
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r1 = r2.mediaPeriodQueueTracker
            r1.onSeekStarted()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onSeekStarted(r0)
            goto L17
        L27:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener
    public void onAudioAttributesChanged(com.google.android.exoplayer2.audio.AudioAttributes r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onAudioAttributesChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioDecoderInitialized(java.lang.String r2, long r3, long r5) {
            r1 = this;
            r4 = r2
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r0 = r1.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r3 = 1
            r1.onDecoderInitialized(r2, r3, r4, r5)
            goto Lb
        L1c:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r3.generateLastReportedPlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r3 = r3.listeners
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r3.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r2 = 1
            r1.onDecoderDisabled(r0, r2, r4)
            goto La
        L1b:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r3.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r3 = r3.listeners
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r3.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r2 = 1
            r1.onDecoderEnabled(r0, r2, r4)
            goto La
        L1b:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioInputFormatChanged(java.lang.Object r3, com.google.android.exoplayer2.Format r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r3 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r0 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r0
            r1 = 1
            r0.onDecoderInputFormatChanged(r3, r1, r4)
            goto La
        L1b:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioSessionId(int r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onAudioSessionId(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioSinkUnderrun(int r8, long r9, long r11) {
            r7 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r7.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r7 = r7.listeners
            java.util.Iterator r7 = r7.iterator()
        La:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r7.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r0 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r0
            r2 = r8
            r3 = r9
            r5 = r11
            r0.onAudioUnderrun(r1, r2, r3, r5)
            goto La
        L1d:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener
    public final void onBandwidthSample(int r8, long r9, long r11) {
            r7 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r7.generateLoadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r7 = r7.listeners
            java.util.Iterator r7 = r7.iterator()
        La:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r7.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r0 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r0
            r2 = r8
            r3 = r9
            r5 = r11
            r0.onBandwidthEstimate(r1, r2, r3, r5)
            goto La
        L1d:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onDownstreamFormatChanged(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r0.generateMediaPeriodEventTime(r1, r2)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r2 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r2
            r2.onDownstreamFormatChanged(r1, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    public final void onDrmKeysLoaded() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDrmKeysLoaded(r0)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    public final void onDrmKeysRemoved() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDrmKeysRemoved(r0)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    public final void onDrmKeysRestored() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDrmKeysRestored(r0)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    public final void onDrmSessionAcquired() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDrmSessionAcquired(r0)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    public final void onDrmSessionManagerError(java.lang.Exception r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDrmSessionManagerError(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    public final void onDrmSessionReleased() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateLastReportedPlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDrmSessionReleased(r0)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onDroppedFrames(int r3, long r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateLastReportedPlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onDroppedVideoFrames(r0, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onIsPlayingChanged(boolean r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onIsPlayingChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onLoadCanceled(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r0 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r0.generateMediaPeriodEventTime(r1, r2)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r2 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r2
            r2.onLoadCanceled(r1, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onLoadCompleted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r0 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r0.generateMediaPeriodEventTime(r1, r2)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r2 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r2
            r2.onLoadCompleted(r1, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onLoadError(int r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r4, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r5, java.io.IOException r6, boolean r7) {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generateMediaPeriodEventTime(r2, r3)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r0 = r1.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r1.onLoadError(r2, r3, r4, r5, r6)
            r6 = r5
            r5 = r4
            r4 = r3
            goto La
        L21:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onLoadStarted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r0 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r0.generateMediaPeriodEventTime(r1, r2)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r2 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r2
            r2.onLoadStarted(r1, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onLoadingChanged(boolean r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onLoadingChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onMediaPeriodCreated(int r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3) {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            r0.onMediaPeriodCreated(r2, r3)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generateMediaPeriodEventTime(r2, r3)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L1f
            java.lang.Object r3 = r1.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r3 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r3
            r3.onMediaPeriodCreated(r2)
            goto Lf
        L1f:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onMediaPeriodReleased(int r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3) {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generateMediaPeriodEventTime(r2, r3)
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            boolean r3 = r0.onMediaPeriodReleased(r3)
            if (r3 == 0) goto L22
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L22
            java.lang.Object r3 = r1.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r3 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r3
            r3.onMediaPeriodReleased(r2)
            goto L12
        L22:
            return
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public final void onMetadata(com.google.android.exoplayer2.metadata.Metadata r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onMetadata(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlaybackParametersChanged(com.google.android.exoplayer2.PlaybackParameters r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onPlaybackParametersChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackSuppressionReasonChanged(int r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onPlaybackSuppressionReasonChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlayerError(com.google.android.exoplayer2.ExoPlaybackException r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateLastReportedPlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onPlayerError(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlayerStateChanged(boolean r3, int r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onPlayerStateChanged(r0, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPositionDiscontinuity(int r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r2.mediaPeriodQueueTracker
            r0.onPositionDiscontinuity(r3)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onPositionDiscontinuity(r0, r3)
            goto Lf
        L1f:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onReadingStarted(int r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3) {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            r0.onReadingStarted(r3)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generateMediaPeriodEventTime(r2, r3)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L1f
            java.lang.Object r3 = r1.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r3 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r3
            r3.onReadingStarted(r2)
            goto Lf
        L1f:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public final void onRenderedFirstFrame() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onRenderedFirstFrame(android.view.Surface r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onRenderedFirstFrame(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onRepeatModeChanged(int r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onRepeatModeChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onSeekProcessed() {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r2.mediaPeriodQueueTracker
            boolean r0 = r0.isSeeking()
            if (r0 == 0) goto L27
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r2.mediaPeriodQueueTracker
            r0.onSeekProcessed()
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onSeekProcessed(r0)
            goto L17
        L27:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onShuffleModeEnabledChanged(boolean r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onShuffleModeChanged(r0, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public void onSurfaceSizeChanged(int r3, int r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onSurfaceSizeChanged(r0, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onTimelineChanged(com.google.android.exoplayer2.Timeline r2, int r3) {
            r1 = this;
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            r0.onTimelineChanged(r2)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r0 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r0
            r0.onTimelineChanged(r2, r3)
            goto Lf
        L1f:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onTracksChanged(com.google.android.exoplayer2.source.TrackGroupArray r3, com.google.android.exoplayer2.trackselection.TrackSelectionArray r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onTracksChanged(r0, r3, r4)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public final void onUpstreamDiscarded(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r0.generateMediaPeriodEventTime(r1, r2)
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r2 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r2
            r2.onUpstreamDiscarded(r1, r3)
            goto La
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoDecoderInitialized(java.lang.String r2, long r3, long r5) {
            r1 = this;
            r4 = r2
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = r1.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r1 = r1.listeners
            java.util.Iterator r0 = r1.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r3 = 2
            r1.onDecoderInitialized(r2, r3, r4, r5)
            goto Lb
        L1c:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r3.generateLastReportedPlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r3 = r3.listeners
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r3.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r2 = 2
            r1.onDecoderDisabled(r0, r2, r4)
            goto La
        L1b:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r3.generatePlayingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r3 = r3.listeners
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r3.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r2 = 2
            r1.onDecoderEnabled(r0, r2, r4)
            goto La
        L1b:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoInputFormatChanged(com.google.android.exoplayer2.Format r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r3.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r3 = r3.listeners
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r3.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r2 = 2
            r1.onDecoderInputFormatChanged(r0, r2, r4)
            goto La
        L1b:
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoSizeChanged(int r7, int r8, int r9, float r10) {
            r6 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r1 = r6.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r6 = r6.listeners
            java.util.Iterator r6 = r6.iterator()
        La:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r6.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r0 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r0
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.onVideoSizeChanged(r1, r2, r3, r4, r5)
            goto La
        L1e:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener
    public void onVolumeChanged(float r3) {
            r2 = this;
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r0 = r2.generateReadingMediaPeriodEventTime()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r2 = r2.listeners
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            com.google.android.exoplayer2.analytics.AnalyticsListener r1 = (com.google.android.exoplayer2.analytics.AnalyticsListener) r1
            r1.onVolumeChanged(r0, r3)
            goto La
        L1a:
            return
    }

    public void removeListener(com.google.android.exoplayer2.analytics.AnalyticsListener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.analytics.AnalyticsListener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    public final void resetForNewMediaSource() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r1 = r3.mediaPeriodQueueTracker
            java.util.ArrayList r1 = com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodQueueTracker.access$000(r1)
            r0.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodInfo r1 = (com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodInfo) r1
            int r2 = r1.windowIndex
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.mediaPeriodId
            r3.onMediaPeriodReleased(r2, r1)
            goto Lf
        L23:
            return
    }

    public void setPlayer(com.google.android.exoplayer2.Player r2) {
            r1 = this;
            com.google.android.exoplayer2.Player r0 = r1.player
            if (r0 == 0) goto L13
            com.google.android.exoplayer2.analytics.AnalyticsCollector$MediaPeriodQueueTracker r0 = r1.mediaPeriodQueueTracker
            java.util.ArrayList r0 = com.google.android.exoplayer2.analytics.AnalyticsCollector.MediaPeriodQueueTracker.access$000(r0)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.Player r2 = (com.google.android.exoplayer2.Player) r2
            r1.player = r2
            return
    }
}
