package com.google.android.exoplayer2.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultPlaybackSessionManager implements com.google.android.exoplayer2.analytics.PlaybackSessionManager {
    private static final java.util.Random RANDOM = null;
    private static final int SESSION_ID_LENGTH = 12;
    private java.lang.String activeSessionId;
    private com.google.android.exoplayer2.source.MediaSource.MediaPeriodId currentMediaPeriodId;
    private com.google.android.exoplayer2.Timeline currentTimeline;
    private com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener listener;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private final java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor> sessions;
    private final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: compiled from: MusicApp */
    public final class SessionDescriptor {
        private com.google.android.exoplayer2.source.MediaSource.MediaPeriodId adMediaPeriodId;
        private boolean isActive;
        private boolean isCreated;
        private final java.lang.String sessionId;
        final /* synthetic */ com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager this$0;
        private int windowIndex;
        private long windowSequenceNumber;

        public SessionDescriptor(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r1, java.lang.String r2, int r3, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r4) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.sessionId = r2
                r0.windowIndex = r3
                if (r4 != 0) goto Le
                r1 = -1
                goto L10
            Le:
                long r1 = r4.windowSequenceNumber
            L10:
                r0.windowSequenceNumber = r1
                if (r4 == 0) goto L1c
                boolean r1 = r4.isAd()
                if (r1 == 0) goto L1c
                r0.adMediaPeriodId = r4
            L1c:
                return
        }

        public static /* synthetic */ java.lang.String access$000(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r0) {
                java.lang.String r0 = r0.sessionId
                return r0
        }

        public static /* synthetic */ boolean access$100(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r0) {
                boolean r0 = r0.isCreated
                return r0
        }

        public static /* synthetic */ boolean access$102(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r0, boolean r1) {
                r0.isCreated = r1
                return r1
        }

        public static /* synthetic */ long access$200(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r2) {
                long r0 = r2.windowSequenceNumber
                return r0
        }

        public static /* synthetic */ com.google.android.exoplayer2.source.MediaSource.MediaPeriodId access$300(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r0) {
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.adMediaPeriodId
                return r0
        }

        public static /* synthetic */ boolean access$400(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r0) {
                boolean r0 = r0.isActive
                return r0
        }

        public static /* synthetic */ boolean access$402(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r0, boolean r1) {
                r0.isActive = r1
                return r1
        }

        private int resolveWindowIndexToNewTimeline(com.google.android.exoplayer2.Timeline r3, com.google.android.exoplayer2.Timeline r4, int r5) {
                r2 = this;
                int r0 = r3.getWindowCount()
                r1 = -1
                if (r5 < r0) goto Lf
                int r2 = r4.getWindowCount()
                if (r5 >= r2) goto Le
                return r5
            Le:
                return r1
            Lf:
                com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r0 = r2.this$0
                com.google.android.exoplayer2.Timeline$Window r0 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.access$500(r0)
                r3.getWindow(r5, r0)
                com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r5 = r2.this$0
                com.google.android.exoplayer2.Timeline$Window r5 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.access$500(r5)
                int r5 = r5.firstPeriodIndex
            L20:
                com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r0 = r2.this$0
                com.google.android.exoplayer2.Timeline$Window r0 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.access$500(r0)
                int r0 = r0.lastPeriodIndex
                if (r5 > r0) goto L44
                java.lang.Object r0 = r3.getUidOfPeriod(r5)
                int r0 = r4.getIndexOfPeriod(r0)
                if (r0 == r1) goto L41
                com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r2 = r2.this$0
                com.google.android.exoplayer2.Timeline$Period r2 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.access$600(r2)
                com.google.android.exoplayer2.Timeline$Period r2 = r4.getPeriod(r0, r2)
                int r2 = r2.windowIndex
                return r2
            L41:
                int r5 = r5 + 1
                goto L20
            L44:
                return r1
        }

        public boolean belongsToSession(int r7, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8) {
                r6 = this;
                r0 = 0
                r1 = 1
                if (r8 != 0) goto La
                int r6 = r6.windowIndex
                if (r7 != r6) goto L9
                return r1
            L9:
                return r0
            La:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r7 = r6.adMediaPeriodId
                if (r7 != 0) goto L1e
                boolean r7 = r8.isAd()
                if (r7 != 0) goto L1d
                long r7 = r8.windowSequenceNumber
                long r2 = r6.windowSequenceNumber
                int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r6 != 0) goto L1d
                return r1
            L1d:
                return r0
            L1e:
                long r2 = r8.windowSequenceNumber
                long r4 = r7.windowSequenceNumber
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 != 0) goto L33
                int r6 = r8.adGroupIndex
                int r2 = r7.adGroupIndex
                if (r6 != r2) goto L33
                int r6 = r8.adIndexInAdGroup
                int r7 = r7.adIndexInAdGroup
                if (r6 != r7) goto L33
                return r1
            L33:
                return r0
        }

        public boolean isFinishedAtEventTime(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r10) {
                r9 = this;
                long r0 = r9.windowSequenceNumber
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = 0
                if (r2 != 0) goto La
                return r3
            La:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r10.mediaPeriodId
                r4 = 1
                if (r2 != 0) goto L17
                int r9 = r9.windowIndex
                int r10 = r10.windowIndex
                if (r9 == r10) goto L16
                return r4
            L16:
                return r3
            L17:
                long r5 = r2.windowSequenceNumber
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 <= 0) goto L1e
                return r4
            L1e:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r9.adMediaPeriodId
                if (r0 != 0) goto L23
                return r3
            L23:
                com.google.android.exoplayer2.Timeline r0 = r10.timeline
                java.lang.Object r1 = r2.periodUid
                int r0 = r0.getIndexOfPeriod(r1)
                com.google.android.exoplayer2.Timeline r1 = r10.timeline
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r9.adMediaPeriodId
                java.lang.Object r2 = r2.periodUid
                int r1 = r1.getIndexOfPeriod(r2)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r10.mediaPeriodId
                long r5 = r2.windowSequenceNumber
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r7 = r9.adMediaPeriodId
                long r7 = r7.windowSequenceNumber
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 < 0) goto L72
                if (r0 >= r1) goto L44
                goto L72
            L44:
                if (r0 <= r1) goto L47
                return r4
            L47:
                boolean r0 = r2.isAd()
                if (r0 == 0) goto L62
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r10 = r10.mediaPeriodId
                int r0 = r10.adGroupIndex
                int r10 = r10.adIndexInAdGroup
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r9 = r9.adMediaPeriodId
                int r1 = r9.adGroupIndex
                if (r0 > r1) goto L61
                if (r0 != r1) goto L60
                int r9 = r9.adIndexInAdGroup
                if (r10 <= r9) goto L60
                goto L61
            L60:
                return r3
            L61:
                return r4
            L62:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r10 = r10.mediaPeriodId
                int r10 = r10.nextAdGroupIndex
                r0 = -1
                if (r10 == r0) goto L71
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r9 = r9.adMediaPeriodId
                int r9 = r9.adGroupIndex
                if (r10 <= r9) goto L70
                goto L71
            L70:
                return r3
            L71:
                return r4
            L72:
                return r3
        }

        public void maybeSetWindowSequenceNumber(int r5, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r6) {
                r4 = this;
                long r0 = r4.windowSequenceNumber
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L18
                int r0 = r4.windowIndex
                if (r5 != r0) goto L18
                if (r6 == 0) goto L18
                boolean r5 = r6.isAd()
                if (r5 != 0) goto L18
                long r5 = r6.windowSequenceNumber
                r4.windowSequenceNumber = r5
            L18:
                return
        }

        public boolean tryResolvingToNewTimeline(com.google.android.exoplayer2.Timeline r3, com.google.android.exoplayer2.Timeline r4) {
                r2 = this;
                int r0 = r2.windowIndex
                int r3 = r2.resolveWindowIndexToNewTimeline(r3, r4, r0)
                r2.windowIndex = r3
                r0 = 0
                r1 = -1
                if (r3 != r1) goto Ld
                return r0
            Ld:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.adMediaPeriodId
                r3 = 1
                if (r2 != 0) goto L13
                return r3
            L13:
                java.lang.Object r2 = r2.periodUid
                int r2 = r4.getIndexOfPeriod(r2)
                if (r2 == r1) goto L1c
                return r3
            L1c:
                return r0
        }
    }

    static {
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.RANDOM = r0
            return
    }

    public DefaultPlaybackSessionManager() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
            r0.<init>()
            r1.window = r0
            com.google.android.exoplayer2.Timeline$Period r0 = new com.google.android.exoplayer2.Timeline$Period
            r0.<init>()
            r1.period = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.sessions = r0
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
            r1.currentTimeline = r0
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.Timeline.Window access$500(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r0) {
            com.google.android.exoplayer2.Timeline$Window r0 = r0.window
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.Timeline.Period access$600(com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r0) {
            com.google.android.exoplayer2.Timeline$Period r0 = r0.period
            return r0
    }

    private static java.lang.String generateSessionId() {
            r0 = 12
            byte[] r0 = new byte[r0]
            java.util.Random r1 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.RANDOM
            r1.nextBytes(r0)
            r1 = 10
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            return r0
    }

    private com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor getOrAddSession(int r10, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r11) {
            r9 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r0 = r9.sessions
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L10:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r0.next()
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r4 = (com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r4
            r4.maybeSetWindowSequenceNumber(r10, r11)
            boolean r5 = r4.belongsToSession(r10, r11)
            if (r5 == 0) goto L10
            long r5 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$200(r4)
            r7 = -1
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L4a
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 >= 0) goto L34
            goto L4a
        L34:
            if (r7 != 0) goto L10
            java.lang.Object r5 = com.google.android.exoplayer2.util.Util.castNonNull(r1)
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r5 = (com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r5
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$300(r5)
            if (r5 == 0) goto L10
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$300(r4)
            if (r5 == 0) goto L10
            r1 = r4
            goto L10
        L4a:
            r1 = r4
            r2 = r5
            goto L10
        L4d:
            if (r1 != 0) goto L5d
            java.lang.String r0 = generateSessionId()
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r1 = new com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor
            r1.<init>(r9, r0, r10, r11)
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r9 = r9.sessions
            r9.put(r0, r1)
        L5d:
            return r1
    }

    private void updateActiveSession(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor r3) {
            r1 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r2.mediaPeriodId
            r1.currentMediaPeriodId = r0
            boolean r0 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r3)
            if (r0 == 0) goto L23
            java.lang.String r0 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)
            r1.activeSessionId = r0
            boolean r0 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$400(r3)
            if (r0 != 0) goto L23
            r0 = 1
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$402(r3, r0)
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r1 = r1.listener
            java.lang.String r3 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)
            r1.onSessionActive(r2, r3)
        L23:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized boolean belongsToSession(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, java.lang.String r4) {
            r2 = this;
            monitor-enter(r2)
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r0 = r2.sessions     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.Throwable -> L1f
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r4 = (com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r4     // Catch: java.lang.Throwable -> L1f
            if (r4 != 0) goto Le
            monitor-exit(r2)
            r2 = 0
            return r2
        Le:
            int r0 = r3.windowIndex     // Catch: java.lang.Throwable -> L1f
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r3.mediaPeriodId     // Catch: java.lang.Throwable -> L1f
            r4.maybeSetWindowSequenceNumber(r0, r1)     // Catch: java.lang.Throwable -> L1f
            int r0 = r3.windowIndex     // Catch: java.lang.Throwable -> L1f
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r3.mediaPeriodId     // Catch: java.lang.Throwable -> L1f
            boolean r3 = r4.belongsToSession(r0, r3)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)
            return r3
        L1f:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized java.lang.String getSessionForMediaPeriodId(com.google.android.exoplayer2.Timeline r3, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r4) {
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r4.periodUid     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.Timeline$Period r1 = r2.period     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.Timeline$Period r3 = r3.getPeriodByUid(r0, r1)     // Catch: java.lang.Throwable -> L15
            int r3 = r3.windowIndex     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r3 = r2.getOrAddSession(r3, r4)     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r2)
            return r3
        L15:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r3
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void handlePositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r7, int r8) {
            r6 = this;
            monitor-enter(r6)
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r0 = r6.listener     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L4d
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L10
            r2 = 3
            if (r8 != r2) goto Le
            goto L10
        Le:
            r8 = r1
            goto L11
        L10:
            r8 = r0
        L11:
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r2 = r6.sessions     // Catch: java.lang.Throwable -> L4d
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L4d
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L4d
        L1b:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L59
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r3 = (com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r3     // Catch: java.lang.Throwable -> L4d
            boolean r4 = r3.isFinishedAtEventTime(r7)     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L1b
            r2.remove()     // Catch: java.lang.Throwable -> L4d
            boolean r4 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r3)     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L1b
            java.lang.String r4 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r5 = r6.activeSessionId     // Catch: java.lang.Throwable -> L4d
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L4d
            if (r8 == 0) goto L46
            if (r4 == 0) goto L46
            r5 = r0
            goto L47
        L46:
            r5 = r1
        L47:
            if (r4 == 0) goto L4f
            r4 = 0
            r6.activeSessionId = r4     // Catch: java.lang.Throwable -> L4d
            goto L4f
        L4d:
            r7 = move-exception
            goto Lb4
        L4f:
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r4 = r6.listener     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)     // Catch: java.lang.Throwable -> L4d
            r4.onSessionFinished(r7, r3, r5)     // Catch: java.lang.Throwable -> L4d
            goto L1b
        L59:
            int r8 = r7.windowIndex     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r7.mediaPeriodId     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r8 = r6.getOrAddSession(r8, r0)     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r7.mediaPeriodId     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto Laf
            boolean r0 = r0.isAd()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto Laf
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r6.currentMediaPeriodId     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L85
            long r1 = r0.windowSequenceNumber     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r7.mediaPeriodId     // Catch: java.lang.Throwable -> L4d
            long r4 = r3.windowSequenceNumber     // Catch: java.lang.Throwable -> L4d
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L85
            int r1 = r0.adGroupIndex     // Catch: java.lang.Throwable -> L4d
            int r2 = r3.adGroupIndex     // Catch: java.lang.Throwable -> L4d
            if (r1 != r2) goto L85
            int r0 = r0.adIndexInAdGroup     // Catch: java.lang.Throwable -> L4d
            int r1 = r3.adIndexInAdGroup     // Catch: java.lang.Throwable -> L4d
            if (r0 == r1) goto Laf
        L85:
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r2 = r1.periodUid     // Catch: java.lang.Throwable -> L4d
            long r3 = r1.windowSequenceNumber     // Catch: java.lang.Throwable -> L4d
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L4d
            int r1 = r7.windowIndex     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r0 = r6.getOrAddSession(r1, r0)     // Catch: java.lang.Throwable -> L4d
            boolean r1 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r0)     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto Laf
            boolean r1 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r8)     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto Laf
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r1 = r6.listener     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r2 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r8)     // Catch: java.lang.Throwable -> L4d
            r1.onAdPlaybackStarted(r7, r0, r2)     // Catch: java.lang.Throwable -> L4d
        Laf:
            r6.updateActiveSession(r7, r8)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r6)
            return
        Lb4:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4d
            throw r7
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void handleTimelineUpdate(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r6) {
            r5 = this;
            monitor-enter(r5)
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r0 = r5.listener     // Catch: java.lang.Throwable -> L43
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L43
            com.google.android.exoplayer2.Timeline r0 = r5.currentTimeline     // Catch: java.lang.Throwable -> L43
            com.google.android.exoplayer2.Timeline r1 = r6.timeline     // Catch: java.lang.Throwable -> L43
            r5.currentTimeline = r1     // Catch: java.lang.Throwable -> L43
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r1 = r5.sessions     // Catch: java.lang.Throwable -> L43
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L43
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L43
        L16:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L50
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L43
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r2 = (com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r2     // Catch: java.lang.Throwable -> L43
            com.google.android.exoplayer2.Timeline r3 = r5.currentTimeline     // Catch: java.lang.Throwable -> L43
            boolean r3 = r2.tryResolvingToNewTimeline(r0, r3)     // Catch: java.lang.Throwable -> L43
            if (r3 != 0) goto L16
            r1.remove()     // Catch: java.lang.Throwable -> L43
            boolean r3 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r2)     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L16
            java.lang.String r3 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = r5.activeSessionId     // Catch: java.lang.Throwable -> L43
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L45
            r3 = 0
            r5.activeSessionId = r3     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            r6 = move-exception
            goto L56
        L45:
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r3 = r5.listener     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r2)     // Catch: java.lang.Throwable -> L43
            r4 = 0
            r3.onSessionFinished(r6, r2, r4)     // Catch: java.lang.Throwable -> L43
            goto L16
        L50:
            r0 = 4
            r5.handlePositionDiscontinuity(r6, r0)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r5)
            return
        L56:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L43
            throw r6
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public void setListener(com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener r1) {
            r0 = this;
            r0.listener = r1
            return
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void updateSessions(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r7) {
            r6 = this;
            monitor-enter(r6)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r7.mediaPeriodId     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r6.currentMediaPeriodId     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            long r2 = r0.windowSequenceNumber     // Catch: java.lang.Throwable -> L12
            long r4 = r1.windowSequenceNumber     // Catch: java.lang.Throwable -> L12
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 >= 0) goto L14
            goto L3a
        L12:
            r7 = move-exception
            goto L3c
        L14:
            int r1 = r7.windowIndex     // Catch: java.lang.Throwable -> L12
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r0 = r6.getOrAddSession(r1, r0)     // Catch: java.lang.Throwable -> L12
            boolean r1 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r0)     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L3a
            r1 = 1
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$102(r0, r1)     // Catch: java.lang.Throwable -> L12
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r1 = r6.listener     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L12
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r1 = (com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener) r1     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r0)     // Catch: java.lang.Throwable -> L12
            r1.onSessionCreated(r7, r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r6.activeSessionId     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L3a
            r6.updateActiveSession(r7, r0)     // Catch: java.lang.Throwable -> L12
        L3a:
            monitor-exit(r6)
            return
        L3c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L12
            throw r7
    }
}
