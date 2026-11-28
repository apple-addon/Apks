package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerProgressiveDownloadDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private static final java.lang.String TAG = "ProgressiveDataSource";
    private com.apple.android.music.playback.player.cache.MediaAssetDownload assetDownload;
    private java.io.RandomAccessFile cacheFile;
    private boolean canWriteToCache;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final com.apple.android.music.playback.player.cache.MediaAssetDownloadManager downloadManager;
    private long totalBytesRead;
    private com.google.android.exoplayer2.upstream.DataSource upstreamDataSource;
    private boolean useCache;

    public PlayerProgressiveDownloadDataSource(com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r1, com.google.android.exoplayer2.upstream.DataSource r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.downloadManager = r1
            r0.upstreamDataSource = r2
            r0.canWriteToCache = r3
            return
    }

    private long handleDownloadCancellation() throws java.io.IOException {
            r9 = this;
            r0 = 0
            r9.useCache = r0
            com.google.android.exoplayer2.upstream.DataSpec r1 = new com.google.android.exoplayer2.upstream.DataSpec
            com.google.android.exoplayer2.upstream.DataSpec r0 = r9.dataSpec
            android.net.Uri r2 = r0.uri
            long r3 = r9.totalBytesRead
            long r5 = r0.length
            java.lang.String r7 = r0.key
            int r8 = r0.flags
            r1.<init>(r2, r3, r5, r7, r8)
            r9.dataSpec = r1
            java.io.RandomAccessFile r0 = r9.cacheFile
            if (r0 == 0) goto L1d
            r0.close()
        L1d:
            com.google.android.exoplayer2.upstream.DataSource r0 = r9.upstreamDataSource
            r0.close()
            com.google.android.exoplayer2.upstream.DataSource r0 = r9.upstreamDataSource
            com.google.android.exoplayer2.upstream.DataSpec r9 = r9.dataSpec
            long r0 = r0.open(r9)
            return r0
    }

    private int readFromCacheFile(byte[] r4, int r5, int r6) throws java.io.IOException {
            r3 = this;
        L0:
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r3.assetDownload
            long r1 = r3.totalBytesRead
            boolean r0 = r0.hasBytesAvailable(r1)
            if (r0 != 0) goto L10
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r3.assetDownload
            r0.waitForData()
            goto L0
        L10:
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r3.assetDownload
            boolean r0 = r0.hasError()
            if (r0 != 0) goto L39
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r3.assetDownload
            boolean r0 = r0.isCancelled()
            if (r0 == 0) goto L2a
            r3.handleDownloadCancellation()
            com.google.android.exoplayer2.upstream.DataSource r3 = r3.upstreamDataSource
            int r3 = r3.read(r4, r5, r6)
            return r3
        L2a:
            java.io.RandomAccessFile r0 = r3.cacheFile
            int r4 = r0.read(r4, r5, r6)
            if (r4 <= 0) goto L38
            long r5 = r3.totalBytesRead
            long r0 = (long) r4
            long r5 = r5 + r0
            r3.totalBytesRead = r5
        L38:
            return r4
        L39:
            com.google.android.exoplayer2.upstream.DataSpec r4 = r3.dataSpec
            java.lang.String r4 = r4.key
            com.apple.android.music.playback.player.cache.MediaAssetDownload r3 = r3.assetDownload
            java.io.IOException r3 = r3.getError()
            throw r3
    }

    private long startDownload() throws java.io.IOException {
            r4 = this;
            com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r0 = r4.downloadManager
            com.google.android.exoplayer2.upstream.DataSource r1 = r4.upstreamDataSource
            com.google.android.exoplayer2.upstream.DataSpec r2 = r4.dataSpec
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r0.startDownload(r1, r2)
            r4.assetDownload = r0
            r0.waitForData()
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r4.assetDownload
            r0.isCancelled()
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r4.assetDownload
            boolean r0 = r0.isCancelled()
            if (r0 == 0) goto L21
            long r0 = r4.handleDownloadCancellation()
            return r0
        L21:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r4.dataSpec
            java.lang.String r0 = r0.key
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            com.google.android.exoplayer2.upstream.DataSpec r1 = r4.dataSpec
            java.lang.String r1 = r1.key
            java.io.File r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getAssetFile(r1)
            java.lang.String r2 = "r"
            r0.<init>(r1, r2)
            r4.cacheFile = r0
            com.google.android.exoplayer2.upstream.DataSpec r1 = r4.dataSpec
            long r1 = r1.position
            r0.seek(r1)
            com.google.android.exoplayer2.upstream.DataSpec r0 = r4.dataSpec
            long r0 = r0.position
            r4.totalBytesRead = r0
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r4.assetDownload
            long r0 = r0.getBytesTotal()
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L54
            com.google.android.exoplayer2.upstream.DataSpec r2 = r4.dataSpec
            long r2 = r2.position
            long r0 = r0 - r2
        L54:
            com.google.android.exoplayer2.upstream.DataSpec r4 = r4.dataSpec
            java.lang.String r4 = r4.key
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r2.dataSpec
            java.lang.String r1 = r0.key
            boolean r1 = r2.useCache
            if (r1 == 0) goto L12
            com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r1 = r2.downloadManager
            r1.stopDownload(r0)
            java.io.RandomAccessFile r0 = r2.cacheFile
            r0.close()
        L12:
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.upstreamDataSource
            r2.close()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstreamDataSource
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstreamDataSource
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r1 = this;
            boolean r0 = r1.useCache
            if (r0 == 0) goto Lf
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r1.assetDownload
            if (r0 == 0) goto Lf
            boolean r1 = r0.isCompleted()
            r1 = r1 ^ 1
            return r1
        Lf:
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            boolean r1 = r1.isReadingFromNetwork()
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r18) throws java.io.IOException {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = r1.key
            android.net.Uri r2 = r1.uri
            boolean r2 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r2)
            java.lang.String r3 = r1.key
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L1c
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r6 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            boolean r3 = r6.hasFullAsset(r3)
            if (r3 == 0) goto L1c
            r3 = r4
            goto L1d
        L1c:
            r3 = r5
        L1d:
            if (r3 == 0) goto L3d
            java.lang.String r6 = r1.key
            java.io.File r6 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getAssetFile(r6)
            com.google.android.exoplayer2.upstream.DataSpec r7 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r8 = android.net.Uri.fromFile(r6)
            long r9 = r1.absoluteStreamPosition
            long r11 = r1.position
            long r13 = r1.length
            java.lang.String r15 = r1.key
            int r1 = r1.flags
            r16 = r1
            r7.<init>(r8, r9, r11, r13, r15, r16)
            r0.dataSpec = r7
            goto L3f
        L3d:
            r0.dataSpec = r1
        L3f:
            com.google.android.exoplayer2.upstream.DataSpec r1 = r0.dataSpec
            java.lang.String r6 = r1.key
            java.util.Objects.toString(r1)
            if (r2 != 0) goto L6f
            if (r3 == 0) goto L4b
            goto L6f
        L4b:
            boolean r1 = r0.canWriteToCache
            if (r1 == 0) goto L5c
            com.google.android.exoplayer2.upstream.DataSpec r1 = r0.dataSpec
            java.lang.String r1 = r1.key
            if (r1 == 0) goto L5c
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L5c
            goto L5d
        L5c:
            r4 = r5
        L5d:
            r0.useCache = r4
            if (r4 == 0) goto L66
            long r0 = r0.startDownload()
            return r0
        L66:
            com.google.android.exoplayer2.upstream.DataSource r1 = r0.upstreamDataSource
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            long r0 = r1.open(r0)
            return r0
        L6f:
            r0.useCache = r5
            com.google.android.exoplayer2.upstream.FileDataSource r1 = new com.google.android.exoplayer2.upstream.FileDataSource
            r1.<init>()
            r0.upstreamDataSource = r1
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            long r0 = r1.open(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.useCache
            if (r0 == 0) goto L9
            int r1 = r1.readFromCacheFile(r2, r3, r4)
            return r1
        L9:
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            int r1 = r1.read(r2, r3, r4)
            return r1
    }
}
