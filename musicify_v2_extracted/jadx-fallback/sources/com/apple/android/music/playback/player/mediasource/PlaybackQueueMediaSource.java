package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackQueueMediaSource extends com.google.android.exoplayer2.source.BaseMediaSource implements com.apple.android.music.playback.queue.PlaybackQueueManager.Listener, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener {
    private static final java.lang.String TAG = "QueueMediaSource";
    private final com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager assetRequestManager;
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private com.apple.android.music.playback.player.PlayerMediaItemPositionProvider itemPositionProvider;
    private final java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder> mediaSourceByMediaPeriod;
    private com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;
    private android.os.Handler playbackHandler;
    private final com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
    private int playbackState;
    private final com.apple.android.music.playback.player.MediaPlayer.Listener playerListener;
    private final com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate playerListenerDelegate;
    private long prepareStartTimestampMs;
    private final java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller> sourceCallers;
    private final java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder> sourceHolders;
    private final com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener sourcePrepareListener;
    private final java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> timelines;

    /* JADX INFO: compiled from: MusicApp */
    public class MediaPlayerListenerImpl extends com.apple.android.music.playback.player.BaseMediaPlayerListener {
        private final java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource> mediaSourceRef;
        final /* synthetic */ com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource this$0;

        public MediaPlayerListenerImpl(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r1, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r2)
                r0.mediaSourceRef = r1
                return
        }

        @Override // com.apple.android.music.playback.player.BaseMediaPlayerListener, com.apple.android.music.playback.player.MediaPlayer.Listener
        public void onPlaybackIndexChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3) {
                r0 = this;
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r1 = r0.this$0
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.c(r1)
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r1 = r0.this$0
                int r1 = com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.c(r1)
                r2 = 1
                if (r1 == r2) goto Lf
                goto L23
            Lf:
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource> r0 = r0.mediaSourceRef
                java.lang.Object r0 = r0.get()
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource) r0
                if (r0 != 0) goto L1a
                goto L23
            L1a:
                if (r3 < 0) goto L23
                com.apple.android.music.playback.queue.PlaybackQueueManager r0 = com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.b(r0)
                r0.getItemCount()
            L23:
                return
        }

        @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
        public void onPlaybackModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
                r0 = this;
                return
        }

        @Override // com.apple.android.music.playback.player.BaseMediaPlayerListener, com.apple.android.music.playback.player.MediaPlayer.Listener
        public void onPlaybackStateChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3) {
                r0 = this;
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r1 = r0.this$0
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.d(r1, r3)
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource> r0 = r0.mediaSourceRef
                java.lang.Object r0 = r0.get()
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource) r0
                if (r0 != 0) goto L10
                return
            L10:
                com.apple.android.music.playback.queue.PlaybackQueueManager r0 = com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.b(r0)
                r0.getCurrentIndex()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaSourceHolder {
        public final java.util.List<com.google.android.exoplayer2.source.MediaPeriod> activeMediaPeriods;
        public final com.google.android.exoplayer2.source.MediaSource mediaSource;

        public MediaSourceHolder(com.google.android.exoplayer2.source.MediaSource r1) {
                r0 = this;
                r0.<init>()
                r0.mediaSource = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.activeMediaPeriods = r1
                return
        }

        public void reset() {
                r0 = this;
                java.util.List<com.google.android.exoplayer2.source.MediaPeriod> r0 = r0.activeMediaPeriods
                r0.clear()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class MediaSourceUpstreamCallerListener implements com.apple.android.music.playback.player.mediasource.SourceTimelineCaller.MediaSourceCallerListener {
        private final long queueId;
        private final java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource> queueMediaSourceRef;

        public MediaSourceUpstreamCallerListener(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r2, long r3) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.queueMediaSourceRef = r0
                r1.queueId = r3
                return
        }

        @Override // com.apple.android.music.playback.player.mediasource.SourceTimelineCaller.MediaSourceCallerListener
        public void onSourceInfoRefreshed(com.google.android.exoplayer2.Timeline r4) {
                r3 = this;
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource> r0 = r3.queueMediaSourceRef
                java.lang.Object r0 = r0.get()
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource) r0
                if (r0 != 0) goto Lb
                return
            Lb:
                long r1 = r3.queueId
                com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.e(r0, r1, r4)
                return
        }
    }

    public PlaybackQueueMediaSource(com.apple.android.music.playback.queue.PlaybackQueueManager r3, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r4, com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r5, com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r6, int r7, com.apple.android.music.playback.player.PlaybackEventControl r8, com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate r9, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r10, com.google.android.exoplayer2.drm.appledrm.DrmManager r11) {
            r2 = this;
            r2.<init>()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2.prepareStartTimestampMs = r0
            r2.playbackQueueManager = r3
            r2.dataSourceFactory = r4
            r2.assetRequestManager = r5
            r2.itemPositionProvider = r6
            r2.playbackState = r7
            r2.eventControl = r8
            r2.playerListenerDelegate = r9
            r2.sourcePrepareListener = r10
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaPlayerListenerImpl r4 = new com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaPlayerListenerImpl
            r4.<init>(r2, r2)
            r2.playerListener = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.sourceHolders = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.sourceCallers = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.mediaSourceByMediaPeriod = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.timelines = r4
            r3.addListener(r2)
            r2.drmManager = r11
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0, com.apple.android.music.playback.queue.PlaybackQueueManager r1) {
            r0.lambda$onPlaybackQueueTimelineInvalidated$0(r1)
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueManager b(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0) {
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            return r0
    }

    public static /* bridge */ /* synthetic */ int c(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0) {
            int r0 = r0.playbackState
            return r0
    }

    private com.google.android.exoplayer2.source.MediaSource createMediaSource(com.apple.android.music.playback.model.PlayerMediaItem r10, java.lang.String r11) {
            r9 = this;
            r10.getSubscriptionStoreId()
            r10.getTitle()
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r1 = r9.dataSourceFactory
            com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r2 = r9.assetRequestManager
            com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r3 = r9.itemPositionProvider
            com.apple.android.music.playback.player.PlaybackEventControl r4 = r9.eventControl
            com.google.android.exoplayer2.upstream.TransferListener r6 = r9.mediaTransferListener
            com.google.android.exoplayer2.drm.appledrm.DrmManager r8 = r9.drmManager
            r7 = r9
            r0 = r10
            r5 = r11
            com.google.android.exoplayer2.source.MediaSource r9 = com.apple.android.music.playback.player.mediasource.PlayerMediaSourceFactory.createMediaSource(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    private void createPlaybackHandler() {
            r2 = this;
            monitor-enter(r2)
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L13
            android.os.Handler r1 = r2.playbackHandler     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            if (r0 == 0) goto L15
            android.os.Handler r1 = new android.os.Handler     // Catch: java.lang.Throwable -> L13
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L13
            r2.playbackHandler = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r0 = move-exception
            goto L17
        L15:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            return
        L17:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0, int r1) {
            r0.playbackState = r1
            return
    }

    private void destroyPlaybackHandler() {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            r1.playbackHandler = r0     // Catch: java.lang.Throwable -> L6
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6
            return
        L6:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6
            throw r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0, long r1, com.google.android.exoplayer2.Timeline r3) {
            r0.refreshTimeline(r1, r3)
            return
    }

    private /* synthetic */ void lambda$onPlaybackQueueTimelineInvalidated$0(com.apple.android.music.playback.queue.PlaybackQueueManager r3) {
            r2 = this;
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r0 = r2.timelines
            r0.size()
            com.apple.android.music.playback.player.mediasource.PlaybackQueueTimeline r0 = new com.apple.android.music.playback.player.mediasource.PlaybackQueueTimeline
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r1 = r2.timelines
            r0.<init>(r3, r1)
            r2.refreshSourceInfo(r0)
            return
    }

    private void maybeReleaseSource(com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder r5) {
            r4 = this;
            java.util.List<com.google.android.exoplayer2.source.MediaPeriod> r0 = r5.activeMediaPeriods
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5f
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r4.sourceHolders
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            if (r2 != r5) goto L12
            java.lang.Object r0 = r1.getKey()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            goto L31
        L2f:
            r0 = 0
        L31:
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r2 = r4.sourceCallers
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r2 = (com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller) r2
            if (r2 == 0) goto L44
            com.google.android.exoplayer2.source.MediaSource r5 = r5.mediaSource
            r5.releaseSource(r2)
        L44:
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r5 = r4.sourceHolders
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            r5.remove(r2)
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r5 = r4.sourceCallers
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            r5.remove(r2)
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r4 = r4.timelines
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            r4.remove(r5)
        L5f:
            return
    }

    private void postOrRun(java.lang.Runnable r3) {
            r2 = this;
            monitor-enter(r2)
            android.os.Handler r0 = r2.playbackHandler     // Catch: java.lang.Throwable -> L7
            if (r0 != 0) goto L9
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r3 = move-exception
            goto L1e
        L9:
            android.os.Looper r0 = r0.getLooper()     // Catch: java.lang.Throwable -> L7
            android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L7
            if (r0 != r1) goto L17
            r3.run()     // Catch: java.lang.Throwable -> L7
            goto L1c
        L17:
            android.os.Handler r0 = r2.playbackHandler     // Catch: java.lang.Throwable -> L7
            r0.post(r3)     // Catch: java.lang.Throwable -> L7
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            return
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            throw r3
    }

    private void prepareMediaSourceUpstream(com.apple.android.music.playback.model.PlayerQueueItem r6) {
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            long r0 = r6.getPlaybackQueueId()
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r5.playbackQueueManager
            int r2 = r2.indexOfId(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r5.playbackQueueManager
            java.lang.String r2 = r3.getFeatureNameAtIndex(r2)
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.getItem()
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r3 = new com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder
            com.google.android.exoplayer2.source.MediaSource r6 = r5.createMediaSource(r6, r2)
            r3.<init>(r6)
            r6 = 0
            r5.itemPositionProvider = r6
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener r6 = new com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener
            r6.<init>(r5, r0)
            com.apple.android.music.playback.player.mediasource.SourceTimelineCaller r2 = new com.apple.android.music.playback.player.mediasource.SourceTimelineCaller
            r2.<init>(r6)
            com.google.android.exoplayer2.source.MediaSource r6 = r3.mediaSource
            com.google.android.exoplayer2.upstream.TransferListener r4 = r5.mediaTransferListener
            r6.prepareSource(r2, r4)
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r6 = r5.sourceHolders
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r6.put(r4, r3)
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r5 = r5.sourceCallers
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            r5.put(r6, r2)
            return
    }

    private void refreshTimeline(long r2, com.google.android.exoplayer2.Timeline r4) {
            r1 = this;
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r0 = r1.timelines
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r2, r4)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueTimeline r2 = new com.apple.android.music.playback.player.mediasource.PlaybackQueueTimeline
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r1.playbackQueueManager
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.Timeline> r4 = r1.timelines
            r2.<init>(r3, r4)
            r1.refreshSourceInfo(r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r11, com.google.android.exoplayer2.upstream.Allocator r12, long r13) {
            r10 = this;
            java.lang.Object r0 = r11.periodUid     // Catch: java.lang.Exception -> L8e
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Exception -> L8e
            long r2 = r0.longValue()     // Catch: java.lang.Exception -> L8e
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r10.playbackQueueManager
            int r7 = r1.indexOfId(r2)
            if (r7 < 0) goto L88
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r10.playbackQueueManager
            int r1 = r1.getItemCount()
            if (r7 < r1) goto L19
            goto L88
        L19:
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r10.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getItemAtIndex(r7)
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r4 = r10.sourceHolders
            java.lang.Object r4 = r4.get(r0)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r4 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r4
            if (r4 != 0) goto L3d
            r10.prepareMediaSourceUpstream(r1)
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r1 = r10.sourceHolders
            java.lang.Object r0 = r1.get(r0)
            r4 = r0
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r4 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r4
            if (r4 != 0) goto L3d
            com.apple.android.music.playback.player.mediasource.InvalidQueueItemMediaPeriod r10 = new com.apple.android.music.playback.player.mediasource.InvalidQueueItemMediaPeriod
            r10.<init>(r7)
            return r10
        L3d:
            com.google.android.exoplayer2.source.MediaSource r0 = r4.mediaSource
            com.google.android.exoplayer2.source.MediaPeriod r11 = r0.createPeriod(r11, r12, r13)
            java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r12 = r10.mediaSourceByMediaPeriod
            r12.put(r11, r4)
            java.util.List<com.google.android.exoplayer2.source.MediaPeriod> r12 = r4.activeMediaPeriods
            r12.add(r11)
            com.apple.android.music.playback.queue.PlaybackQueueManager r12 = r10.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r12 = r12.getItemAtIndex(r7)
            if (r12 == 0) goto L87
            long r13 = android.os.SystemClock.elapsedRealtime()
            long r5 = r10.prepareStartTimestampMs
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L6c
            com.apple.android.music.playback.player.PlaybackEventControl r1 = r10.eventControl
            r4 = 1
            r1.startEvent(r2, r4, r5)
            r10.prepareStartTimestampMs = r8
        L6c:
            boolean r0 = r11 instanceof com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod
            if (r0 == 0) goto L77
            r10 = r11
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r10 = (com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod) r10
            r10.setCreatedTime(r13)
            return r11
        L77:
            com.apple.android.music.playback.player.PlaybackEventControl r1 = r10.eventControl
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r12.getItem()
            com.apple.android.music.playback.queue.PlaybackQueueManager r10 = r10.playbackQueueManager
            java.lang.String r7 = r10.getFeatureNameAtIndex(r7)
            r5 = r13
            r1.onPeriodCreated(r2, r4, r5, r7)
        L87:
            return r11
        L88:
            com.apple.android.music.playback.player.mediasource.InvalidQueueItemMediaPeriod r10 = new com.apple.android.music.playback.player.mediasource.InvalidQueueItemMediaPeriod
            r10.<init>(r7)
            return r10
        L8e:
            r0 = move-exception
            r10 = r0
            r10.toString()
            com.apple.android.music.playback.player.mediasource.InvalidQueueItemMediaPeriod r10 = new com.apple.android.music.playback.player.mediasource.InvalidQueueItemMediaPeriod
            r11 = -1
            r10.<init>(r11)
            return r10
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void disableInternal() {
            r4 = this;
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r4.sourceHolders
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            java.lang.Long r1 = (java.lang.Long) r1
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r2 = r4.sourceHolders
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r2 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r2
            if (r2 == 0) goto La
            com.google.android.exoplayer2.source.MediaSource r2 = r2.mediaSource
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r3 = r4.sourceCallers
            java.lang.Object r1 = r3.get(r1)
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r1 = (com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller) r1
            r2.disable(r1)
            goto La
        L2e:
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void enableInternal() {
            r4 = this;
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r4.sourceHolders
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            java.lang.Long r1 = (java.lang.Long) r1
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r2 = r4.sourceHolders
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r2 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r2
            if (r2 == 0) goto La
            com.google.android.exoplayer2.source.MediaSource r2 = r2.mediaSource
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r3 = r4.sourceCallers
            java.lang.Object r1 = r3.get(r1)
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r1 = (com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller) r1
            r2.enable(r1)
            goto La
        L2e:
            return
    }

    public android.os.Bundle getMediaPeriodAssetInfo(long r2) {
            r1 = this;
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r1 = r1.sourceHolders
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r1 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r1
            r2 = 0
            if (r1 == 0) goto L43
            java.util.List<com.google.android.exoplayer2.source.MediaPeriod> r1 = r1.activeMediaPeriods
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L43
            java.lang.Object r3 = r1.next()
            com.google.android.exoplayer2.source.MediaPeriod r3 = (com.google.android.exoplayer2.source.MediaPeriod) r3
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod
            if (r0 == 0) goto L2c
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r3 = (com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod) r3
            android.os.Bundle r2 = r3.getAssetInfo()
            goto L41
        L2c:
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod
            if (r0 == 0) goto L37
            com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod r3 = (com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod) r3
            android.os.Bundle r2 = r3.getAssetInfo()
            goto L41
        L37:
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod
            if (r0 == 0) goto L41
            com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod r3 = (com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod) r3
            android.os.Bundle r2 = r3.getAssetInfo()
        L41:
            if (r2 == 0) goto L15
        L43:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r3 = this;
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r3.sourceHolders
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            java.lang.Long r1 = (java.lang.Long) r1
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r2 = r3.sourceHolders
            java.lang.Object r1 = r2.get(r1)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r1 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r1
            if (r1 == 0) goto La
            com.google.android.exoplayer2.source.MediaSource r1 = r1.mediaSource
            r1.maybeThrowSourceInfoRefreshError()
            goto La
        L26:
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackModeChange(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.lang.Exception r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemProviderError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, java.lang.Exception r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueTimelineInvalidated(com.apple.android.music.playback.queue.PlaybackQueueManager r2) {
            r1 = this;
            com.apple.android.music.playback.player.mediasource.d r0 = new com.apple.android.music.playback.player.mediasource.d
            r0.<init>(r1, r2)
            r1.postOrRun(r0)
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueUpdated(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueUpdate r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onReadyToAddContinuousProvider(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener
    public void onSourcePrepared(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r0 = r0.sourcePrepareListener
            r0.onSourcePrepared(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r5) {
            r4 = this;
            r4.createPlaybackHandler()
            r4.mediaTransferListener = r5
            com.apple.android.music.playback.player.MediaPlayer$ListenerDelegate r5 = r4.playerListenerDelegate
            com.apple.android.music.playback.player.MediaPlayer$Listener r0 = r4.playerListener
            r5.addListener(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = r4.playbackQueueManager
            int r5 = r5.getCurrentIndex()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r4.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r5 = r0.getItemAtIndex(r5)
            if (r5 == 0) goto L2b
            long r0 = r5.getPlaybackQueueId()
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r2 = r4.sourceHolders
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r2 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r2
            goto L2e
        L2b:
            r0 = 0
            r2 = 0
        L2e:
            if (r2 == 0) goto L41
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r3 = r4.sourceCallers
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r3.get(r0)
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = (com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller) r0
            com.google.android.exoplayer2.source.MediaSource r1 = r2.mediaSource
            r1.releaseSource(r0)
        L41:
            r4.prepareMediaSourceUpstream(r5)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r2.mediaSourceByMediaPeriod
            java.lang.Object r0 = r0.remove(r3)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r0 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r0
            if (r0 != 0) goto L11
            java.util.Objects.toString(r3)
            return
        L11:
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSource
            r1.releasePeriod(r3)
            java.util.List<com.google.android.exoplayer2.source.MediaPeriod> r1 = r0.activeMediaPeriods
            r1.remove(r3)
            r2.maybeReleaseSource(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r5 = this;
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r5.sourceHolders
            r0.size()
            r5.destroyPlaybackHandler()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r1 = r5.sourceHolders
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4f
            java.lang.Object r2 = r1.next()
            java.lang.Long r2 = (java.lang.Long) r2
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r3 = r5.sourceHolders
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder r3 = (com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource.MediaSourceHolder) r3
            if (r3 != 0) goto L37
            com.apple.android.music.playback.util.ThreadUtils$Companion r2 = com.apple.android.music.playback.util.ThreadUtils.Companion
            java.lang.String r2 = r2.dumpAllThreads()
            p080dc.c.b(r2)
            goto L17
        L37:
            java.util.List<com.google.android.exoplayer2.source.MediaPeriod> r4 = r3.activeMediaPeriods
            r0.addAll(r4)
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r4 = r5.sourceCallers
            java.lang.Object r2 = r4.get(r2)
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r2 = (com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller) r2
            if (r2 == 0) goto L4b
            com.google.android.exoplayer2.source.MediaSource r4 = r3.mediaSource
            r4.releaseSource(r2)
        L4b:
            r3.reset()
            goto L17
        L4f:
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.source.MediaPeriod r1 = (com.google.android.exoplayer2.source.MediaPeriod) r1
            java.util.Objects.toString(r1)
            r5.releasePeriod(r1)
            goto L53
        L66:
            java.util.Map<java.lang.Long, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r5.sourceHolders
            r0.clear()
            java.util.Map<java.lang.Long, com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r5.sourceCallers
            r0.clear()
            java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource$MediaSourceHolder> r0 = r5.mediaSourceByMediaPeriod
            r0.clear()
            r0 = 0
            r5.mediaTransferListener = r0
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r5.playbackQueueManager
            r0.removeListener(r5)
            com.apple.android.music.playback.player.MediaPlayer$ListenerDelegate r0 = r5.playerListenerDelegate
            com.apple.android.music.playback.player.MediaPlayer$Listener r5 = r5.playerListener
            r0.removeListener(r5)
            return
    }

    public void setDiscontinuityReason(int r1) {
            r0 = this;
            return
    }
}
