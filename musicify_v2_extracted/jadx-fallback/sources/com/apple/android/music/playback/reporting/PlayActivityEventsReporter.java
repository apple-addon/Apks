package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityEventsReporter {
    private static final int MINIMUM_TIME_TOLERANCE = 500;
    public static final java.lang.String PLAYACTIVITY_FEATURENAME_MESSAGES_SHARE = "Messages_Share";
    private static final java.lang.String PLAYACTIVITY_FEATURENAME_NOWPLAYING = "now_playing";
    public static final java.lang.String PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE = "Social_Share";
    private static final java.lang.String TAG = "PlayActivityEventsReporter";
    private static final java.lang.String TRANSIENT_FEATURE_NAME = "transient";
    private static com.apple.android.music.playback.reporting.PlayActivityEventsReporter sInstance;
    private java.lang.String clientAppPackageName;
    private java.lang.String clientAppVersion;
    private long endBeforePauseTime;
    java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> formatChangesByPid;
    private com.apple.android.music.playback.reporting.PlayActivityEventBuilder hlsLastEvent;
    private boolean isPronunciationDisplayed;
    private boolean isTranslationDisplayed;
    private com.apple.android.music.playback.reporting.PlayActivityEventBuilder lastStartEventBuilder;
    private long lastStartEventPeriodId;
    private java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.playback.reporting.PlayActivityEventsReporter.Listener> listeners;
    private com.apple.android.music.playback.reporting.PlayActivityEventBuilder lyricsLastEvent;
    private long lyricsStartViewingTimestamp;
    private java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> playbackQueueManager;
    private long preSkipScreenTime;
    private com.apple.android.music.playback.reporting.PlayActivityEvent prevPlayStartEvent;
    private com.apple.android.music.playback.reporting.PlayActivityEvent previousEvent;
    private long startTime;
    private int vocalAttenuationDuration;
    private int vocalAttenuationState;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onTimeMetaDataPlayEndEventFired(long r1, boolean r3);
    }

    public PlayActivityEventsReporter() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.startTime = r0
            r3.endBeforePauseTime = r0
            r3.lastStartEventPeriodId = r0
            r2 = 2
            r3.vocalAttenuationState = r2
            r2 = 0
            r3.vocalAttenuationDuration = r2
            r3.preSkipScreenTime = r0
            r3.lyricsStartViewingTimestamp = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.formatChangesByPid = r0
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = r0.getPackageName()
            r3.clientAppPackageName = r1
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
            java.lang.String r1 = r3.clientAppPackageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
            java.lang.String r0 = r0.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
            r3.clientAppVersion = r0     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
        L3c:
            return
    }

    private synchronized void addEvent(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2) {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.addEvent(r2, r0)     // Catch: java.lang.Throwable -> L7
            monitor-exit(r1)
            return
        L7:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r2
    }

    private synchronized void addEvent(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r9, boolean r10) {
            r8 = this;
            monitor-enter(r8)
            int r0 = r9.eventType     // Catch: java.lang.Throwable -> L2a
            long r0 = r9.itemSubscriptionId     // Catch: java.lang.Throwable -> L2a
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2f
            long r0 = r9.itemPurchaseId     // Catch: java.lang.Throwable -> L2a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2f
            java.lang.String r0 = r9.itemLyricsId     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L2f
            java.lang.String r0 = r9.stationId     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L2f
            long r0 = r9.itemCloudId     // Catch: java.lang.Throwable -> L2a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2f
            java.lang.String r0 = r9.itemCloudLibraryUniversalId     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2f
            goto L2d
        L2a:
            r9 = move-exception
            goto Lb1
        L2d:
            monitor-exit(r8)
            return
        L2f:
            java.lang.String r0 = r8.getContainerIdFromBuilder(r9)     // Catch: java.lang.Throwable -> L2a
            int r1 = r9.eventType     // Catch: java.lang.Throwable -> L2a
            r4 = 0
            r5 = 1
            if (r1 != r5) goto L3b
            r1 = r5
            goto L3c
        L3b:
            r1 = r4
        L3c:
            com.apple.android.music.playback.reporting.PlayActivityEvent r6 = r8.prevPlayStartEvent     // Catch: java.lang.Throwable -> L2a
            r7 = 0
            if (r6 == 0) goto L46
            java.lang.String r6 = r8.getContainerIdFromEvent(r6)     // Catch: java.lang.Throwable -> L2a
            goto L47
        L46:
            r6 = r7
        L47:
            if (r1 == 0) goto L54
            if (r6 == 0) goto L51
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L54
        L51:
            r9.eventReasonHintType(r5)     // Catch: java.lang.Throwable -> L2a
        L54:
            int r0 = r9.itemType     // Catch: java.lang.Throwable -> L2a
            r1 = 9
            if (r0 != r1) goto L99
            r9.itemSubscriptionId(r2)     // Catch: java.lang.Throwable -> L2a
            r9.containerAdamId(r2)     // Catch: java.lang.Throwable -> L2a
            r9.containerType(r4)     // Catch: java.lang.Throwable -> L2a
            r9.itemType(r1)     // Catch: java.lang.Throwable -> L2a
            r9.stationId(r7)     // Catch: java.lang.Throwable -> L2a
            r9.stationHash(r7)     // Catch: java.lang.Throwable -> L2a
            r9.playlistVersionHash(r7)     // Catch: java.lang.Throwable -> L2a
            r9.itemCloudId(r2)     // Catch: java.lang.Throwable -> L2a
            r9.playlistCloudId(r2)     // Catch: java.lang.Throwable -> L2a
            r9.containerCloudAlbumId(r7)     // Catch: java.lang.Throwable -> L2a
            r9.itemPurchaseId(r2)     // Catch: java.lang.Throwable -> L2a
            r9.featureName(r7)     // Catch: java.lang.Throwable -> L2a
            r9.recommendationId(r7)     // Catch: java.lang.Throwable -> L2a
            r9.eventEndReasonType(r4)     // Catch: java.lang.Throwable -> L2a
            long r0 = r9.itemEndPosition     // Catch: java.lang.Throwable -> L2a
            long r6 = r9.itemStartPosition     // Catch: java.lang.Throwable -> L2a
            long r0 = r0 - r6
            long r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L2a
            r9.itemStartPosition(r2)     // Catch: java.lang.Throwable -> L2a
            r9.itemEndPosition(r0)     // Catch: java.lang.Throwable -> L2a
            r9.persistentId(r2)     // Catch: java.lang.Throwable -> L2a
            r9.timestamp(r2)     // Catch: java.lang.Throwable -> L2a
        L99:
            if (r10 == 0) goto La8
            com.apple.android.music.playback.reporting.PlayActivityEvent r10 = new com.apple.android.music.playback.reporting.PlayActivityEvent     // Catch: java.lang.Throwable -> L2a
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L2a
            r8.previousEvent = r10     // Catch: java.lang.Throwable -> L2a
            int r0 = r10.eventType     // Catch: java.lang.Throwable -> L2a
            if (r0 != r5) goto La8
            r8.prevPlayStartEvent = r10     // Catch: java.lang.Throwable -> L2a
        La8:
            com.apple.android.music.playback.reporting.PlayActivityEvent r9 = r9.build()     // Catch: java.lang.Throwable -> L2a
            recordPlayActivityEvent(r9)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            return
        Lb1:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2a
            throw r9
    }

    private java.lang.String getContainerIdFromBuilder(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r5) {
            r4 = this;
            long r0 = r5.containerAdamId
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            java.lang.String r4 = java.lang.String.valueOf(r0)
            return r4
        Ld:
            java.lang.String r4 = r5.playlistGlobalId
            if (r4 == 0) goto L12
            return r4
        L12:
            java.lang.String r4 = r5.stationId
            if (r4 == 0) goto L17
            return r4
        L17:
            long r0 = r5.playlistCloudId
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L26
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            java.lang.String r4 = r4.toString()
            return r4
        L26:
            java.lang.String r4 = r5.containerCloudAlbumId
            if (r4 == 0) goto L2b
            return r4
        L2b:
            r4 = 0
            return r4
    }

    private java.lang.String getContainerIdFromEvent(com.apple.android.music.playback.reporting.PlayActivityEvent r5) {
            r4 = this;
            long r0 = r5.containerAdamId
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            java.lang.String r4 = java.lang.String.valueOf(r0)
            return r4
        Ld:
            java.lang.String r4 = r5.playlistGlobalId
            if (r4 == 0) goto L12
            return r4
        L12:
            java.lang.String r4 = r5.stationId
            if (r4 == 0) goto L17
            return r4
        L17:
            long r0 = r5.playlistCloudId
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L26
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            java.lang.String r4 = r4.toString()
            return r4
        L26:
            java.lang.String r4 = r5.containerCloudAlbumId
            if (r4 == 0) goto L2b
            return r4
        L2b:
            r4 = 0
            return r4
    }

    private long getDisplayType(boolean r2, com.apple.android.music.playback.reporting.LyricsSongInfo r3) {
            r1 = this;
            if (r2 != 0) goto Ld
            Dk.a r1 = r3.getAvailableTiming()
            Dk.a r0 = Dk.a.Line
            if (r1 != r0) goto Ld
            r1 = 2
            return r1
        Ld:
            if (r2 != 0) goto L1a
            Dk.a r1 = r3.getAvailableTiming()
            Dk.a r2 = Dk.a.Word
            if (r1 != r2) goto L1a
            r1 = 3
            return r1
        L1a:
            r1 = 1
            return r1
    }

    public static synchronized com.apple.android.music.playback.reporting.PlayActivityEventsReporter getInstance() {
            java.lang.Class<com.apple.android.music.playback.reporting.PlayActivityEventsReporter> r0 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.class
            monitor-enter(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r1 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.sInstance     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r1 = new com.apple.android.music.playback.reporting.PlayActivityEventsReporter     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter.sInstance = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r1 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.sInstance     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    private long getPeriodIdForItemAtIndex(int r3) {
            r2 = this;
            java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> r2 = r2.playbackQueueManager
            java.lang.Object r2 = r2.get()
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = (com.apple.android.music.playback.queue.PlaybackQueueManager) r2
            r0 = 0
            if (r2 != 0) goto Ld
            return r0
        Ld:
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getItemAtIndex(r3)
            if (r2 == 0) goto L18
            long r2 = r2.getPlaybackQueueId()
            return r2
        L18:
            return r0
    }

    private boolean isOffline(com.apple.android.music.playback.player.MediaPlayerContext r1) {
            r0 = this;
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r1.getConnectivityChecker()
            boolean r0 = r0.isConnectedToInternet()
            r0 = r0 ^ 1
            return r0
    }

    private void populateFieldsPlayEvent(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4) {
            r3 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            long r1 = r3.startTime
            r4.itemStartPosition(r1)
            r1 = 0
            r4.itemLyricsId(r1)
            boolean r1 = r0.isSubscriptionEnabled()
            r4.subscriptionEnabled(r1)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r1 = r1.isPrivateListeningEnabled()
            r4.privateEnabled(r1)
            boolean r1 = r3.isOffline(r0)
            r4.offline(r1)
            java.lang.String r0 = r0.getStoreFront()
            r4.storeFrontId(r0)
            java.lang.String r0 = r3.clientAppPackageName
            r4.clientAppPackageName = r0
            java.lang.String r3 = r3.clientAppVersion
            r4.clientAppVersion = r3
            return
    }

    public static void recordPlayActivityEvent(com.apple.android.music.playback.reporting.PlayActivityEvent r0) {
            com.apple.android.music.playback.reporting.ReportingServiceApi26.enqueueWork(r0)
            return
    }

    private void setDurationHLS(com.apple.android.music.playback.player.MediaPlayer r2, com.apple.android.music.playback.reporting.PlayActivityEventBuilder r3) {
            r1 = this;
            int r1 = r3.itemType
            r0 = 4
            if (r1 == r0) goto La
            r0 = 7
            if (r1 != r0) goto L9
            goto La
        L9:
            return
        La:
            boolean r1 = r2.isLiveStream()
            if (r1 == 0) goto L13
            r1 = 0
            goto L17
        L13:
            long r1 = r2.getDuration()
        L17:
            r3.itemDuration(r1)
            return
    }

    private void setVocalAttenuationFields(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2) {
            r0 = this;
            r1 = 0
            r2.attenuationAvailable(r1)
            int r0 = r0.vocalAttenuationDuration
            r2.vocalAttenuationDurationMs(r0)
            return
    }

    private void updateEndPlayEventStartPosition(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r3) {
            r2 = this;
            int r0 = r3.itemType
            r1 = 9
            if (r0 == r1) goto L13
            com.apple.android.music.playback.reporting.PlayActivityEvent r2 = r2.previousEvent
            if (r2 == 0) goto L13
            int r0 = r2.eventType
            if (r0 != 0) goto L13
            long r0 = r2.itemEndPosition
            r3.itemStartPosition(r0)
        L13:
            return
    }

    public void addEndPlayEventManualPlayback(com.apple.android.music.playback.player.MediaPlayer r3, int r4, long r5, boolean r7, byte[] r8, int r9) {
            r2 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r2.lastStartEventBuilder
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            r0.eventType(r1)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r2.lastStartEventBuilder
            r0.itemEndPosition(r5)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r5 = r2.lastStartEventBuilder
            r5.eventEndReasonType(r4)
            if (r8 == 0) goto L1a
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            r4.timeMetadata(r8)
        L1a:
            if (r9 < 0) goto L21
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            r3.populatePlayActivityEventForIndex(r4, r9)
        L21:
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r4 = r2.formatChangesByPid
            long r5 = r2.lastStartEventPeriodId
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            boolean r4 = r4.containsKey(r5)
            r5 = 0
            if (r4 == 0) goto L43
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r4 = r2.formatChangesByPid
            long r8 = r2.lastStartEventPeriodId
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            java.lang.Object r4 = r4.get(r6)
            com.google.android.exoplayer2.Format r4 = (com.google.android.exoplayer2.Format) r4
            com.apple.android.music.playback.player.PlaybackFormat r4 = com.apple.android.music.playback.player.PlaybackFormat.fromFormat(r4)
            goto L44
        L43:
            r4 = r5
        L44:
            com.apple.android.music.playback.player.PlaybackFormat r6 = r3.getCurrentPlaybackFormat()
            if (r4 != 0) goto L4b
            goto L4e
        L4b:
            r4.toString()
        L4e:
            if (r6 != 0) goto L51
            goto L54
        L51:
            r6.toString()
        L54:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r8 = r2.lastStartEventBuilder
            if (r4 != 0) goto L59
            r4 = r6
        L59:
            r8.setAudioQualityProvided(r4)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            long r8 = r4.itemSubscriptionId
            com.apple.android.music.playback.player.PlaybackFormat r6 = r3.getTargetedPlaybackFormat(r8)
            r4.setAudioQualityTargeted(r6)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            r2.populateFieldsPlayEvent(r4)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            r2.setDurationHLS(r3, r4)
            if (r7 != 0) goto L78
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            r2.updateEndPlayEventStartPosition(r4)
        L78:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = r2.lastStartEventBuilder
            r2.setVocalAttenuationFields(r3, r4)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r3 = r2.lastStartEventBuilder
            r2.addEvent(r3)
            r2.lastStartEventBuilder = r5
            return
    }

    public void addEndPlayEventSameQueue(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, long r5, boolean r7, byte[] r8, int r9) {
            r0 = this;
            r0.startTime = r3
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r3 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r3.<init>()
            r4 = 0
            r3.eventType(r4)
            r3.itemEndPosition(r5)
            r3.eventEndReasonType(r2)
            if (r8 == 0) goto L16
            r3.timeMetadata(r8)
        L16:
            r1.populatePlayActivityEventForIndex(r3, r9)
            r0.populateFieldsPlayEvent(r3)
            r0.setDurationHLS(r1, r3)
            if (r7 != 0) goto L24
            r0.updateEndPlayEventStartPosition(r3)
        L24:
            long r4 = r0.getPeriodIdForItemAtIndex(r9)
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r2 = r0.formatChangesByPid
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            boolean r2 = r2.containsKey(r6)
            if (r2 == 0) goto L45
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r2 = r0.formatChangesByPid
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Object r2 = r2.get(r4)
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            com.apple.android.music.playback.player.PlaybackFormat r2 = com.apple.android.music.playback.player.PlaybackFormat.fromFormat(r2)
            goto L46
        L45:
            r2 = 0
        L46:
            com.apple.android.music.playback.player.PlaybackFormat r4 = r1.getCurrentPlaybackFormat()
            if (r2 != 0) goto L4d
            goto L50
        L4d:
            r2.toString()
        L50:
            if (r4 != 0) goto L53
            goto L56
        L53:
            r4.toString()
        L56:
            if (r2 != 0) goto L59
            r2 = r4
        L59:
            r3.setAudioQualityProvided(r2)
            long r4 = r3.itemSubscriptionId
            com.apple.android.music.playback.player.PlaybackFormat r2 = r1.getTargetedPlaybackFormat(r4)
            r3.setAudioQualityTargeted(r2)
            r0.setVocalAttenuationFields(r1, r3)
            r0.addEvent(r3)
            return
    }

    public void addEndPlayEventSameQueue(com.apple.android.music.playback.player.MediaPlayer r11, int r12, long r13, boolean r15, byte[] r16, int r17) {
            r10 = this;
            long r3 = r10.startTime
            r0 = r10
            r1 = r11
            r2 = r12
            r5 = r13
            r7 = r15
            r8 = r16
            r9 = r17
            r0.addEndPlayEventSameQueue(r1, r2, r3, r5, r7, r8, r9)
            return
    }

    public void addListener(com.apple.android.music.playback.reporting.PlayActivityEventsReporter.Listener r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.playback.reporting.PlayActivityEventsReporter$Listener> r0 = r1.listeners
            if (r0 != 0) goto Lb
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.listeners = r0
        Lb:
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.playback.reporting.PlayActivityEventsReporter$Listener> r1 = r1.listeners
            r1.add(r2)
            return
    }

    public void addLyricsPlayEvent(com.apple.android.music.playback.reporting.LyricsSongInfo r10, long r11, long r13, int r15, boolean r16) {
            r9 = this;
            java.lang.String r8 = "now_playing"
            r0 = r9
            r1 = r10
            r2 = r11
            r4 = r13
            r6 = r15
            r7 = r16
            r0.addLyricsPlayEvent(r1, r2, r4, r6, r7, r8)
            return
    }

    public void addLyricsPlayEvent(com.apple.android.music.playback.reporting.LyricsSongInfo r8, long r9, long r11, int r13, boolean r14, java.lang.String r15) {
            r7 = this;
            long r9 = r8.getAdamId()
            long r0 = r8.getQueueId()
            r8.getLyricsId()
            r8.getLanguage()
            r8.isTimingLineType()
            r2 = 0
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 != 0) goto L18
            return
        L18:
            r4 = 12
            if (r13 == r4) goto L30
            r4 = 13
            if (r13 == r4) goto L30
            r4 = 15
            if (r13 == r4) goto L30
            java.util.Date r11 = new java.util.Date
            r11.<init>()
            long r11 = r11.getTime()
            long r4 = r7.lyricsStartViewingTimestamp
            long r11 = r11 - r4
        L30:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r13 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r13.<init>()
            r7.populateFieldsPlayEvent(r13)
            r4 = 2
            r13.eventType(r4)
            java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> r5 = r7.playbackQueueManager
            if (r5 == 0) goto L47
            java.lang.Object r5 = r5.get()
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = (com.apple.android.music.playback.queue.PlaybackQueueManager) r5
            goto L48
        L47:
            r5 = 0
        L48:
            if (r5 == 0) goto L55
            int r0 = r5.indexOfId(r0)
            r1 = -1
            if (r0 == r1) goto La3
            r5.populatePlayActivityEventForIndex(r13, r0)
            goto La3
        L55:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            if (r0 == 0) goto La3
            long r5 = r0.itemSubscriptionId
            int r1 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r1 != 0) goto La3
            int r0 = r0.containerType
            r13.containerType(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            long r0 = r0.containerAdamId
            r13.containerAdamId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            java.lang.String r0 = r0.playlistGlobalId
            r13.playlistGlobalId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            java.lang.String r0 = r0.stationId
            r13.stationId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            long r0 = r0.itemSubscriptionId
            r13.itemSubscriptionId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            int r0 = r0.itemType
            r13.itemType(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            java.lang.String r0 = r0.containerCloudAlbumId
            r13.containerCloudAlbumId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            long r0 = r0.playlistCloudId
            r13.playlistCloudId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            java.lang.String r0 = r0.storeFrontId
            r13.storeFrontId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            long r0 = r0.itemPurchaseId
            r13.itemPurchaseId(r0)
        La3:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            if (r0 == 0) goto Lb9
            long r5 = r0.itemSubscriptionId
            int r1 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r1 != 0) goto Lb9
            long r0 = r0.itemCloudId
            r13.itemCloudId(r0)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r7.lyricsLastEvent
            int r0 = r0.itemMediaType
            r13.itemMediaType(r0)
        Lb9:
            r13.itemSubscriptionId(r9)
            java.util.TimeZone r9 = java.util.TimeZone.getDefault()
            java.util.Date r10 = new java.util.Date
            r10.<init>()
            long r0 = r10.getTime()
            int r9 = r9.getOffset(r0)
            int r9 = r9 / 1000
            r13.timeZoneOffset(r9)
            r9 = 0
            r13.eventEndReasonType(r9)
            long r0 = java.lang.System.currentTimeMillis()
            r13.timestamp(r0)
            r13.itemStartPosition(r2)
            r13.itemEndPosition(r11)
            r13.eventType(r4)
            r10 = 1
            r13.itemType(r10)
            if (r15 == 0) goto Led
            goto Lef
        Led:
            java.lang.String r15 = "now_playing"
        Lef:
            r13.featureName(r15)
            java.lang.String r10 = r8.getLyricsId()
            r13.itemLyricsId(r10)
            java.lang.String r10 = r8.getLanguage()
            r13.lyricsLanguage(r10)
            long r10 = r7.getDisplayType(r14, r8)
            r13.displayType(r10)
            r13.itemDuration(r2)
            r13.userPreferenceLyricsSyllable(r4)
            boolean r8 = r7.isPronunciationDisplayed
            r13.displayTransliteration(r8)
            boolean r8 = r7.isTranslationDisplayed
            r13.displayTranslation(r8)
            r7.addEvent(r13, r9)
            return
    }

    public void addStartPlayEvent(com.apple.android.music.playback.player.MediaPlayer r8, long r9, long r11, boolean r13, com.apple.android.music.playback.model.PlayerQueueItem r14) {
            r7 = this;
            r0 = 0
            r7.endBeforePauseTime = r0
            r2 = 0
            r7.vocalAttenuationDuration = r2
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r2.<init>()
            r3 = 1
            r2.eventType(r3)
            int r3 = r8.getPlaybackQueueIndex()
            r8.populatePlayActivityEventForIndex(r2, r3)
            r3 = 500(0x1f4, double:2.47E-321)
            if (r13 == 0) goto L38
            r7.startTime = r0
            com.apple.android.music.playback.model.PlayerQueueItem r11 = r8.getCurrentItem()
            if (r11 == 0) goto L54
            com.apple.android.music.playback.model.PlayerMediaItem r11 = r11.getItem()
            if (r11 == 0) goto L54
            boolean r11 = r11.shouldBookmarkPlayPosition()
            if (r11 == 0) goto L54
            r7.startTime = r9
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto L54
            r7.startTime = r0
            goto L54
        L38:
            r5 = -1
            int r13 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r13 == 0) goto L4c
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r9 = r7.lastStartEventBuilder
            if (r9 == 0) goto L49
            r7.startTime = r11
            long r9 = r9.itemEndPosition
            r7.endBeforePauseTime = r9
            goto L54
        L49:
            r7.startTime = r0
            goto L54
        L4c:
            r7.startTime = r9
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto L54
            r7.startTime = r0
        L54:
            r7.populateFieldsPlayEvent(r2)
            r7.lastStartEventBuilder = r2
            if (r14 != 0) goto L5c
            goto L60
        L5c:
            long r0 = r14.getPlaybackQueueId()
        L60:
            r7.lastStartEventPeriodId = r0
            r7.addEvent(r2)
            r8.getCurrentPosition()
            return
    }

    public void addTimedMetadataEvent(com.apple.android.music.playback.player.MediaPlayer r10, long r11, boolean r13, byte[] r14) {
            r9 = this;
            if (r14 != 0) goto L3
            return
        L3:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r9.lastStartEventBuilder
            if (r0 == 0) goto Lb
            java.lang.String r1 = r0.stationId
            r9.hlsLastEvent = r0
        Lb:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1 = r9.hlsLastEvent
            if (r1 == 0) goto L94
            r1 = 7
            if (r0 == 0) goto L15
            int r0 = r0.itemType
            goto L16
        L15:
            r0 = r1
        L16:
            boolean r2 = r10.isLiveStream()
            r3 = 0
            if (r2 == 0) goto L20
            r5 = r3
            goto L24
        L20:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2 = r9.hlsLastEvent
            long r5 = r2.itemStartPosition
        L24:
            boolean r2 = r10.isLiveStream()
            if (r2 != 0) goto L39
            long r7 = r9.endBeforePauseTime
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 != 0) goto L37
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2 = r9.hlsLastEvent
            long r2 = r2.itemEndPosition
            long r2 = r2 + r11
            r11 = r2
            goto L39
        L37:
            long r7 = r7 + r11
            r11 = r7
        L39:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2 = r9.hlsLastEvent
            java.lang.String r2 = r2.stationId
            r10.isLiveStream()
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2 = r9.hlsLastEvent
            r3 = 0
            r2.eventType(r3)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2 = r9.hlsLastEvent
            r2.timeMetadata(r14)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r14.itemType(r1)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r14.eventEndReasonType(r3)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r14.itemStartPosition(r5)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r14.itemEndPosition(r11)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r9.setDurationHLS(r10, r14)
            if (r13 != 0) goto L6b
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r9.updateEndPlayEventStartPosition(r14)
        L6b:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r14 = r9.hlsLastEvent
            r9.setVocalAttenuationFields(r10, r14)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r10 = r9.hlsLastEvent
            r9.addEvent(r10)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.playback.reporting.PlayActivityEventsReporter$Listener> r10 = r9.listeners
            if (r10 == 0) goto L8d
            java.util.Iterator r10 = r10.iterator()
        L7d:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto L8d
            java.lang.Object r14 = r10.next()
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter$Listener r14 = (com.apple.android.music.playback.reporting.PlayActivityEventsReporter.Listener) r14
            r14.onTimeMetaDataPlayEndEventFired(r11, r13)
            goto L7d
        L8d:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r9 = r9.lastStartEventBuilder
            if (r9 == 0) goto L94
            r9.itemType(r0)
        L94:
            return
    }

    public void onPlaybackAudioVariantChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
            r0 = this;
            java.util.Objects.toString(r6)
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r0 = r0.formatChangesByPid
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0.put(r1, r6)
            return
    }

    public void removeListener(com.apple.android.music.playback.reporting.PlayActivityEventsReporter.Listener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.playback.reporting.PlayActivityEventsReporter$Listener> r0 = r0.listeners
            if (r0 != 0) goto L5
            return
        L5:
            r0.remove(r1)
            return
    }

    public void resetStartEvent() {
            r1 = this;
            r0 = 0
            r1.lastStartEventBuilder = r0
            return
    }

    public void setIsPronunciationDisplayed(boolean r1) {
            r0 = this;
            r0.isPronunciationDisplayed = r1
            return
    }

    public void setIsTranslationDisplayed(boolean r1) {
            r0 = this;
            r0.isTranslationDisplayed = r1
            return
    }

    public void setPlaybackQueueManager(java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> r1) {
            r0 = this;
            r0.playbackQueueManager = r1
            return
    }

    public void startLyricsPlayEvent() {
            r2 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r0 = r2.lastStartEventBuilder
            r2.lyricsLastEvent = r0
            r0 = 0
            r2.preSkipScreenTime = r0
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r0 = r0.getTime()
            r2.lyricsStartViewingTimestamp = r0
            return
    }

    public void updateVocalAttenuationDuration(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            r0.vocalAttenuationDuration = r2
            return
    }

    public void updateVocalAttenuationState(com.apple.android.music.playback.player.MediaPlayer r1) {
            r0 = this;
            int r1 = r1.getVocalAttenuationState()
            r0.vocalAttenuationState = r1
            return
    }
}
