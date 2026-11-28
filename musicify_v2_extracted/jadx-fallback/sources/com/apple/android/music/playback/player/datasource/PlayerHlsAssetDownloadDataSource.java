package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0016J\"\u0010'\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;", "Lcom/google/android/exoplayer2/upstream/DataSource;", "cacheKey", "", "upstreamDataSource", "canWriteToCache", "", "<init>", "(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V", "TAG", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "playbackStoreId", "", "currentUpstreamDataSource", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "cacheName", "readFromCache", "resetCacheData", "downloadFile", "Ljava/io/RandomAccessFile;", "bytesToRead", "bytesRead", "open", "isReadingFromNetwork", "getUri", "Landroid/net/Uri;", "close", "", "addTransferListener", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "read", "", "buffer", "", "offset", "readLength", "cacheData", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PlayerHlsAssetDownloadDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private final java.lang.String TAG;
    private long bytesRead;
    private long bytesToRead;
    private java.lang.String cacheName;
    private final boolean canWriteToCache;
    private com.google.android.exoplayer2.upstream.DataSource currentUpstreamDataSource;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private java.io.RandomAccessFile downloadFile;
    private final long playbackStoreId;
    private boolean readFromCache;
    private boolean resetCacheData;
    private com.google.android.exoplayer2.upstream.DataSource upstreamDataSource;

    public PlayerHlsAssetDownloadDataSource(java.lang.String r2, com.google.android.exoplayer2.upstream.DataSource r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "cacheKey"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "upstreamDataSource"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.upstreamDataSource = r3
            r1.canWriteToCache = r4
            java.lang.String r3 = "PlayerHlsAssetDownloadDataSource"
            r1.TAG = r3
            java.lang.Long r3 = Gj.v.r(r2)
            if (r3 == 0) goto L26
            long r2 = r3.longValue()
            r1.playbackStoreId = r2
            com.google.android.exoplayer2.upstream.DataSource r2 = r1.upstreamDataSource
            r1.currentUpstreamDataSource = r2
            return
        L26:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r3 = "the cache key ("
            java.lang.String r4 = ") is invalid"
            java.lang.String r2 = F9.j.c(r3, r2, r4)
            r1.<init>(r2)
            throw r1
    }

    private final void cacheData(byte[] r10, int r11, int r12) {
            r9 = this;
            boolean r0 = r9.readFromCache
            if (r0 != 0) goto L4b
            java.lang.String r0 = r9.cacheName
            if (r0 == 0) goto L4b
            com.google.android.exoplayer2.upstream.DataSpec r0 = r9.dataSpec
            if (r0 == 0) goto L4b
            java.io.RandomAccessFile r0 = r9.downloadFile
            if (r0 == 0) goto L4b
            r1 = -1
            if (r12 == r1) goto L4b
            if (r0 == 0) goto L18
            r0.write(r10, r11, r12)     // Catch: java.lang.Exception -> L46
        L18:
            long r10 = r9.bytesRead     // Catch: java.lang.Exception -> L46
            long r0 = (long) r12     // Catch: java.lang.Exception -> L46
            long r10 = r10 + r0
            long r0 = r9.bytesToRead     // Catch: java.lang.Exception -> L46
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 != 0) goto L4b
            com.google.android.exoplayer2.upstream.DataSpec r10 = r9.dataSpec     // Catch: java.lang.Exception -> L46
            kotlin.jvm.internal.l.d(r10)     // Catch: java.lang.Exception -> L46
            long r4 = r10.position     // Catch: java.lang.Exception -> L46
            com.google.android.exoplayer2.upstream.DataSpec r10 = r9.dataSpec     // Catch: java.lang.Exception -> L46
            kotlin.jvm.internal.l.d(r10)     // Catch: java.lang.Exception -> L46
            long r10 = r10.position     // Catch: java.lang.Exception -> L46
            long r0 = r9.bytesToRead     // Catch: java.lang.Exception -> L46
            long r6 = r10 + r0
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion     // Catch: java.lang.Exception -> L46
            long r1 = r9.playbackStoreId     // Catch: java.lang.Exception -> L46
            java.lang.String r3 = r9.cacheName     // Catch: java.lang.Exception -> L46
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L46
            boolean r8 = r9.resetCacheData     // Catch: java.lang.Exception -> L46
            r0.setHlsChunkCached(r1, r3, r4, r6, r8)     // Catch: java.lang.Exception -> L46
            r10 = 0
            r9.resetCacheData = r10     // Catch: java.lang.Exception -> L46
            return
        L46:
            r0 = move-exception
            r9 = r0
            r9.toString()
        L4b:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.currentUpstreamDataSource
            r0.close()
            r0 = 0
            r1.readFromCache = r0
            r1.resetCacheData = r0
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            if (r0 == 0) goto L7
            android.net.Uri r0 = r0.uri
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.currentUpstreamDataSource
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r15) {
            r14 = this;
            if (r15 == 0) goto Lb1
            android.net.Uri r0 = r15.uri
            java.lang.String r0 = r0.getLastPathSegment()
            r14.cacheName = r0
            if (r0 == 0) goto La9
            int r0 = r0.length()
            if (r0 == 0) goto La9
            r14.dataSpec = r15
            android.net.Uri r0 = r15.uri
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r0)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            long r2 = r14.playbackStoreId
            java.lang.String r4 = r14.cacheName
            kotlin.jvm.internal.l.d(r4)
            long r5 = r15.position
            long r7 = r15.length
            long r7 = r7 + r5
            boolean r2 = r1.isHlsChunkCached(r2, r4, r5, r7)
            r15.toString()
            java.lang.String r3 = "the cacheFile is null"
            if (r0 != 0) goto L5c
            if (r2 == 0) goto L5c
            long r4 = r14.playbackStoreId
            java.lang.String r0 = r14.cacheName
            kotlin.jvm.internal.l.d(r0)
            java.io.File r0 = r1.getHlsAssetFile(r4, r0)
            if (r0 == 0) goto L56
            com.google.android.exoplayer2.upstream.DataSpec r4 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r5 = android.net.Uri.fromFile(r0)
            long r6 = r15.absoluteStreamPosition
            long r8 = r15.position
            long r10 = r15.length
            java.lang.String r12 = r15.key
            int r13 = r15.flags
            r4.<init>(r5, r6, r8, r10, r12, r13)
            goto L5d
        L56:
            java.io.IOException r14 = new java.io.IOException
            r14.<init>(r3)
            throw r14
        L5c:
            r4 = r15
        L5d:
            android.net.Uri r0 = r4.uri
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r0)
            r14.readFromCache = r0
            if (r0 == 0) goto L6f
            com.google.android.exoplayer2.upstream.FileDataSource r15 = new com.google.android.exoplayer2.upstream.FileDataSource
            r15.<init>()
            r14.currentUpstreamDataSource = r15
            goto L99
        L6f:
            com.google.android.exoplayer2.upstream.DataSource r0 = r14.upstreamDataSource
            r14.currentUpstreamDataSource = r0
            boolean r0 = r14.canWriteToCache
            if (r0 == 0) goto L99
            long r5 = r14.playbackStoreId
            java.lang.String r0 = r14.cacheName
            kotlin.jvm.internal.l.d(r0)
            java.io.File r0 = r1.getHlsAssetFile(r5, r0)
            if (r0 == 0) goto L93
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile
            java.lang.String r2 = "rw"
            r1.<init>(r0, r2)
            r14.downloadFile = r1
            long r2 = r15.position
            r1.seek(r2)
            goto L99
        L93:
            java.io.IOException r14 = new java.io.IOException
            r14.<init>(r3)
            throw r14
        L99:
            r15 = 1
            r14.resetCacheData = r15
            r0 = 0
            r14.bytesRead = r0
            com.google.android.exoplayer2.upstream.DataSource r15 = r14.currentUpstreamDataSource
            long r0 = r15.open(r4)
            r14.bytesToRead = r0
            return r0
        La9:
            java.io.IOException r14 = new java.io.IOException
            java.lang.String r15 = "the cache name is null"
            r14.<init>(r15)
            throw r14
        Lb1:
            java.io.IOException r14 = new java.io.IOException
            java.lang.String r15 = "DataSpec is null when opening"
            r14.<init>(r15)
            throw r14
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.currentUpstreamDataSource
            int r5 = r0.read(r3, r4, r5)
            boolean r0 = r2.canWriteToCache
            if (r0 == 0) goto Ld
            r2.cacheData(r3, r4, r5)
        Ld:
            long r3 = r2.bytesRead
            long r0 = (long) r5
            long r3 = r3 + r0
            r2.bytesRead = r3
            return r5
    }
}
