package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackAssetRequestManager implements java.util.concurrent.ThreadFactory, com.apple.android.music.playback.player.mediasource.AssetRequestCallback {
    private static final java.lang.String TAG = "PlaybackAssetRequestManager";
    private static final long THREAD_KEEP_ALIVE_TIME = 90000;
    private final java.util.Map<java.lang.String, java.util.List<com.apple.android.music.playback.player.mediasource.AssetRequestCallback>> callbacksByMediaItem;
    private final com.apple.android.music.playback.player.mediasource.AssetFlavorSelector flavorSelector;
    private final com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager leaseManager;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final java.util.concurrent.ExecutorService requestExecutor;
    private final java.util.Map<java.lang.String, java.util.concurrent.Future> tasksByMediaItem;

    public PlaybackAssetRequestManager(com.apple.android.music.playback.player.MediaPlayerContext r9, com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r10, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r11) {
            r8 = this;
            r8.<init>()
            r8.playerContext = r9
            r8.flavorSelector = r10
            r8.leaseManager = r11
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r6 = new java.util.concurrent.LinkedBlockingQueue
            r6.<init>()
            r1 = 2
            r2 = 2
            r3 = 90000(0x15f90, double:4.4466E-319)
            r7 = r8
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r7.requestExecutor = r0
            F.a r8 = new F.a
            r9 = 6
            r8.<init>(r9)
            r7.tasksByMediaItem = r8
            F.a r8 = new F.a
            r8.<init>(r9)
            r7.callbacksByMediaItem = r8
            return
    }

    private com.apple.android.music.playback.player.mediasource.BaseAssetRequest createRequest(com.apple.android.music.playback.model.PlayerMediaItem r9, android.os.Looper r10, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r11, com.apple.android.music.playback.player.mediasource.AssetRequestCallback r12, boolean r13) {
            r8 = this;
            int r13 = r9.getPlaybackEndpointType()
            r0 = 0
            if (r13 == 0) goto L51
            r1 = 1
            if (r13 == r1) goto L43
            r1 = 2
            if (r13 == r1) goto L35
            r1 = 3
            if (r13 == r1) goto L11
            return r0
        L11:
            com.apple.android.music.playback.player.MediaPlayerContext r13 = r8.playerContext
            boolean r13 = r13.shouldUseLeaseForSubscriptionPlayback()
            if (r13 == 0) goto L27
            com.apple.android.music.playback.player.mediasource.LeaseAssetRequest r0 = new com.apple.android.music.playback.player.mediasource.LeaseAssetRequest
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r8.playerContext
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r4 = r8.flavorSelector
            r1 = r9
            r5 = r10
            r3 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L27:
            r2 = r9
            r6 = r10
            r4 = r11
            r7 = r12
            com.apple.android.music.playback.player.mediasource.AccountLessAssetRequest r1 = new com.apple.android.music.playback.player.mediasource.AccountLessAssetRequest
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r8.playerContext
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r5 = r8.flavorSelector
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L35:
            r2 = r9
            r6 = r10
            r4 = r11
            r7 = r12
            com.apple.android.music.playback.player.mediasource.MatchAssetRequest r1 = new com.apple.android.music.playback.player.mediasource.MatchAssetRequest
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r8.playerContext
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r5 = r8.flavorSelector
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L43:
            r2 = r9
            r6 = r10
            r4 = r11
            r7 = r12
            com.apple.android.music.playback.player.mediasource.PurchaseAssetRequest r1 = new com.apple.android.music.playback.player.mediasource.PurchaseAssetRequest
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r8.playerContext
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r5 = r8.flavorSelector
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L51:
            r2 = r9
            r2.getPlaybackEndpointType()
            return r0
    }

    private static java.lang.String keyForMediaItem(com.apple.android.music.playback.model.PlayerMediaItem r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r2.getPlaybackEndpointType()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            java.lang.String r2 = r2.getPlaybackStoreId()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    private java.io.IOException shouldAssetRequestCompletionContinue(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.MediaAssetInfo r2) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.getPlaybackStoreConfiguration()
            java.io.IOException r0 = r0.shouldAssetRequestCompletionContinue(r1, r2)
            return r0
    }

    public void cancelAssetRequest(com.apple.android.music.playback.model.PlayerMediaItem r4) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = keyForMediaItem(r4)     // Catch: java.lang.Throwable -> L19
            java.util.Map<java.lang.String, java.util.concurrent.Future> r1 = r3.tasksByMediaItem     // Catch: java.lang.Throwable -> L19
            r1.size()     // Catch: java.lang.Throwable -> L19
            java.util.Map<java.lang.String, java.util.concurrent.Future> r1 = r3.tasksByMediaItem     // Catch: java.lang.Throwable -> L19
            java.lang.Object r1 = r1.remove(r0)     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            r2 = 1
            r1.cancel(r2)     // Catch: java.lang.Throwable -> L19
            goto L1b
        L19:
            r4 = move-exception
            goto L45
        L1b:
            java.util.Map<java.lang.String, java.util.concurrent.Future> r1 = r3.tasksByMediaItem     // Catch: java.lang.Throwable -> L19
            r1.size()     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.ExecutorService r1 = r3.requestExecutor     // Catch: java.lang.Throwable -> L19
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L19
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.playback.player.mediasource.AssetRequestCallback>> r1 = r3.callbacksByMediaItem     // Catch: java.lang.Throwable -> L19
            java.lang.Object r0 = r1.remove(r0)     // Catch: java.lang.Throwable -> L19
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L43
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L19
        L33:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L43
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L19
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r1 = (com.apple.android.music.playback.player.mediasource.AssetRequestCallback) r1     // Catch: java.lang.Throwable -> L19
            r1.onAssetRequestCancelled(r4)     // Catch: java.lang.Throwable -> L19
            goto L33
        L43:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            return
        L45:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            throw r4
    }

    public com.apple.android.music.playback.player.mediasource.AssetFlavorSelector getFlavorSelector() {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r0 = r0.flavorSelector
            return r0
    }

    @Override // java.util.concurrent.ThreadFactory
    public java.lang.Thread newThread(java.lang.Runnable r2) {
            r1 = this;
            java.util.Objects.toString(r2)
            java.lang.Thread r1 = new java.lang.Thread
            java.lang.String r0 = "PlaybackAssetRequestManager:Executor"
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestComplete(com.apple.android.music.playback.model.PlayerMediaItem r5, com.apple.android.music.playback.model.MediaAssetInfo r6) {
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = keyForMediaItem(r5)     // Catch: java.lang.Throwable -> L34
            java.util.Map<java.lang.String, java.util.concurrent.Future> r1 = r4.tasksByMediaItem     // Catch: java.lang.Throwable -> L34
            r1.size()     // Catch: java.lang.Throwable -> L34
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.playback.player.mediasource.AssetRequestCallback>> r1 = r4.callbacksByMediaItem     // Catch: java.lang.Throwable -> L34
            java.lang.Object r1 = r1.remove(r0)     // Catch: java.lang.Throwable -> L34
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L3f
            java.io.IOException r2 = r4.shouldAssetRequestCompletionContinue(r5, r6)     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L34
        L1c:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L34
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r3 = (com.apple.android.music.playback.player.mediasource.AssetRequestCallback) r3     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L36
            r6.getDownloadUrl()     // Catch: java.lang.Throwable -> L34
            r6.getAssetDownloadName()     // Catch: java.lang.Throwable -> L34
            r3.onAssetRequestComplete(r5, r6)     // Catch: java.lang.Throwable -> L34
            goto L1c
        L34:
            r5 = move-exception
            goto L46
        L36:
            r3.onAssetRequestError(r5, r2)     // Catch: java.lang.Throwable -> L34
            goto L1c
        L3a:
            java.util.Map<java.lang.String, java.util.concurrent.Future> r5 = r4.tasksByMediaItem     // Catch: java.lang.Throwable -> L34
            r5.remove(r0)     // Catch: java.lang.Throwable -> L34
        L3f:
            java.util.Map<java.lang.String, java.util.concurrent.Future> r5 = r4.tasksByMediaItem     // Catch: java.lang.Throwable -> L34
            r5.size()     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            return
        L46:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestError(com.apple.android.music.playback.model.PlayerMediaItem r4, java.io.IOException r5) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = keyForMediaItem(r4)     // Catch: java.lang.Throwable -> L28
            java.util.Map<java.lang.String, java.util.concurrent.Future> r1 = r3.tasksByMediaItem     // Catch: java.lang.Throwable -> L28
            r1.size()     // Catch: java.lang.Throwable -> L28
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.playback.player.mediasource.AssetRequestCallback>> r1 = r3.callbacksByMediaItem     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r1.remove(r0)     // Catch: java.lang.Throwable -> L28
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L28
        L18:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L28
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r2 = (com.apple.android.music.playback.player.mediasource.AssetRequestCallback) r2     // Catch: java.lang.Throwable -> L28
            r2.onAssetRequestError(r4, r5)     // Catch: java.lang.Throwable -> L28
            goto L18
        L28:
            r4 = move-exception
            goto L36
        L2a:
            java.util.Map<java.lang.String, java.util.concurrent.Future> r4 = r3.tasksByMediaItem     // Catch: java.lang.Throwable -> L28
            r4.remove(r0)     // Catch: java.lang.Throwable -> L28
            java.util.Map<java.lang.String, java.util.concurrent.Future> r4 = r3.tasksByMediaItem     // Catch: java.lang.Throwable -> L28
            r4.size()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return
        L36:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
    }

    public void requestAsset(com.apple.android.music.playback.model.PlayerMediaItem r8, com.apple.android.music.playback.player.mediasource.AssetRequestCallback r9, long r10, boolean r12) {
            r7 = this;
            android.os.Looper r3 = android.os.Looper.myLooper()
            if (r3 == 0) goto L78
            monitor-enter(r7)
            java.lang.String r10 = keyForMediaItem(r8)     // Catch: java.lang.Throwable -> L73
            java.util.Map<java.lang.String, java.util.concurrent.Future> r11 = r7.tasksByMediaItem     // Catch: java.lang.Throwable -> L73
            boolean r11 = r11.containsKey(r10)     // Catch: java.lang.Throwable -> L73
            if (r11 == 0) goto L24
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.playback.player.mediasource.AssetRequestCallback>> r8 = r7.callbacksByMediaItem     // Catch: java.lang.Throwable -> L20
            java.lang.Object r8 = r8.get(r10)     // Catch: java.lang.Throwable -> L20
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L20
            r8.add(r9)     // Catch: java.lang.Throwable -> L20
            r1 = r7
            goto L71
        L20:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L76
        L24:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r4 = r7.leaseManager     // Catch: java.lang.Throwable -> L73
            r5 = r7
            r1 = r7
            r2 = r8
            r6 = r12
            com.apple.android.music.playback.player.mediasource.BaseAssetRequest r7 = r1.createRequest(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L3c
            if (r7 != 0) goto L3f
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L3c
            java.lang.String r8 = "Unsupported asset endpoint type"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L3c
            r9.onAssetRequestError(r2, r7)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            return
        L3c:
            r0 = move-exception
        L3d:
            r8 = r0
            goto L76
        L3f:
            java.util.concurrent.ExecutorService r8 = r1.requestExecutor     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.Future r7 = r8.submit(r7)     // Catch: java.lang.Throwable -> L3c
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3c
            r11 = 2
            r8.<init>(r11)     // Catch: java.lang.Throwable -> L3c
            r8.add(r9)     // Catch: java.lang.Throwable -> L3c
            java.util.Map<java.lang.String, java.util.concurrent.Future> r9 = r1.tasksByMediaItem     // Catch: java.lang.Throwable -> L3c
            r9.put(r10, r7)     // Catch: java.lang.Throwable -> L3c
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.playback.player.mediasource.AssetRequestCallback>> r7 = r1.callbacksByMediaItem     // Catch: java.lang.Throwable -> L3c
            r7.put(r10, r8)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r7 = "requestAsset() scheduled request for itemTitle: %s, key: %s numOfTasks: %d, requestExecutor: %s"
            java.lang.String r8 = r2.getTitle()     // Catch: java.lang.Throwable -> L3c
            java.util.Map<java.lang.String, java.util.concurrent.Future> r9 = r1.tasksByMediaItem     // Catch: java.lang.Throwable -> L3c
            int r9 = r9.size()     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.ExecutorService r11 = r1.requestExecutor     // Catch: java.lang.Throwable -> L3c
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r10, r9, r11}     // Catch: java.lang.Throwable -> L3c
            java.lang.String.format(r7, r8)     // Catch: java.lang.Throwable -> L3c
        L71:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            return
        L73:
            r0 = move-exception
            r1 = r7
            goto L3d
        L76:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            throw r8
        L78:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "requestAsset must be called from a thread with an associated looper"
            r7.<init>(r8)
            throw r7
    }
}
