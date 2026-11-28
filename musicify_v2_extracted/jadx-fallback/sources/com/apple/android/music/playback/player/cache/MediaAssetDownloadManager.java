package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaAssetDownloadManager implements java.util.concurrent.ThreadFactory, com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener {
    private static final java.lang.String TAG = "MediaAssetDownloadManager";
    private static final long THREAD_KEEP_ALIVE_TIME = 90000;
    private final java.util.concurrent.ExecutorService downloadExecutorService;
    private final java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> downloads;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.util.Map<java.lang.String, java.util.concurrent.Future<?>> taskFutures;

    public MediaAssetDownloadManager(com.apple.android.music.playback.player.PlaybackEventControl r9) {
            r8 = this;
            r8.<init>()
            r8.eventControl = r9
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r6 = new java.util.concurrent.LinkedBlockingQueue
            r6.<init>()
            r1 = 0
            r2 = 1
            r3 = 90000(0x15f90, double:4.4466E-319)
            r7 = r8
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r7.downloadExecutorService = r0
            java.util.concurrent.ConcurrentHashMap r8 = new java.util.concurrent.ConcurrentHashMap
            r8.<init>()
            r7.taskFutures = r8
            java.util.concurrent.ConcurrentHashMap r8 = new java.util.concurrent.ConcurrentHashMap
            r8.<init>()
            r7.downloads = r8
            return
    }

    public static /* synthetic */ java.util.concurrent.Future a(java.lang.String r0) {
            java.util.concurrent.Future r0 = lambda$stopDownload$0(r0)
            return r0
    }

    private static /* synthetic */ java.util.concurrent.Future lambda$stopDownload$0(java.lang.String r0) {
            r0 = 0
            return r0
    }

    private void stopDownload(java.lang.String r3) {
            r2 = this;
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r0 = r2.taskFutures
            com.apple.android.music.playback.player.cache.a r1 = new com.apple.android.music.playback.player.cache.a
            r1.<init>()
            java.lang.Object r0 = r0.computeIfAbsent(r3, r1)
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            if (r0 == 0) goto L1d
            r1 = 1
            r0.cancel(r1)
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r0 = r2.taskFutures
            r0.remove(r3)
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> r2 = r2.downloads
            r2.remove(r3)
        L1d:
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public java.lang.Thread newThread(java.lang.Runnable r2) {
            r1 = this;
            java.lang.Thread r1 = new java.lang.Thread
            java.lang.String r0 = "MediaAssetDownloadManager:Executor"
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener
    public void onDownloadCancelled(com.google.android.exoplayer2.upstream.DataSpec r3) {
            r2 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r2.eventControl
            android.net.Uri r1 = r3.uri
            r0.onDownloadCancelled(r1)
            java.lang.String r3 = r3.key
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r0 = r2.taskFutures
            r0.remove(r3)
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> r2 = r2.downloads
            r2.remove(r3)
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener
    public void onDownloadCompleted(com.google.android.exoplayer2.upstream.DataSpec r3) {
            r2 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r2.eventControl
            android.net.Uri r1 = r3.uri
            r0.onDownloadCompleted(r1)
            java.lang.String r3 = r3.key
            if (r3 != 0) goto Lc
            return
        Lc:
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r0 = r2.taskFutures
            r0.remove(r3)
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> r2 = r2.downloads
            r2.remove(r3)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r2 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            r2.setAssetFullyCached(r3)
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener
    public void onDownloadError(com.google.android.exoplayer2.upstream.DataSpec r1, java.io.IOException r2) {
            r0 = this;
            java.lang.String r1 = r1.key
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r2 = r0.taskFutures
            r2.remove(r1)
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> r0 = r0.downloads
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener
    public void onDownloadProgressSize(com.google.android.exoplayer2.upstream.DataSpec r1, long r2) {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.eventControl
            android.net.Uri r1 = r1.uri
            r0.onDownloadProgressSize(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener
    public void onDownloadStarted(com.google.android.exoplayer2.upstream.DataSpec r1) {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.eventControl
            android.net.Uri r1 = r1.uri
            r0.onDownloadStarted(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener
    public void onDownloadTotalSize(com.google.android.exoplayer2.upstream.DataSpec r1, long r2) {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.eventControl
            android.net.Uri r1 = r1.uri
            r0.onDownloadTotalSize(r1, r2)
            return
    }

    public void release() {
            r0 = this;
            r0.stopAllDownloads()
            java.util.concurrent.ExecutorService r0 = r0.downloadExecutorService
            r0.shutdownNow()
            return
    }

    public com.apple.android.music.playback.player.cache.MediaAssetDownload startDownload(com.google.android.exoplayer2.upstream.DataSource r5, com.google.android.exoplayer2.upstream.DataSpec r6) {
            r4 = this;
            java.lang.String r0 = r6.key
            if (r0 == 0) goto L35
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L35
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> r1 = r4.downloads
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.playback.player.cache.MediaAssetDownload r1 = (com.apple.android.music.playback.player.cache.MediaAssetDownload) r1
            if (r1 == 0) goto L15
            return r1
        L15:
            com.apple.android.music.playback.player.cache.MediaAssetDownload r1 = new com.apple.android.music.playback.player.cache.MediaAssetDownload
            r1.<init>()
            java.util.concurrent.ExecutorService r2 = r4.downloadExecutorService
            com.apple.android.music.playback.player.cache.MediaAssetDownloader r3 = new com.apple.android.music.playback.player.cache.MediaAssetDownloader
            r3.<init>(r1, r5, r6, r4)
            java.util.concurrent.Future r5 = r2.submit(r3)
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r6 = r4.taskFutures
            r6.containsKey(r0)
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r6 = r4.taskFutures
            r6.putIfAbsent(r0, r5)
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetDownload> r4 = r4.downloads
            r4.putIfAbsent(r0, r1)
            return r1
        L35:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No cache key specified"
            r4.<init>(r5)
            throw r4
    }

    public void stopAllDownloads() {
            r2 = this;
            java.util.Map<java.lang.String, java.util.concurrent.Future<?>> r0 = r2.taskFutures
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r2.stopDownload(r1)
            goto La
        L1a:
            return
    }

    public void stopDownload(com.google.android.exoplayer2.upstream.DataSpec r2) {
            r1 = this;
            java.lang.String r2 = r2.key
            if (r2 == 0) goto Le
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Le
            r1.stopDownload(r2)
            return
        Le:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "No cache key specified"
            r1.<init>(r2)
            throw r1
    }
}
