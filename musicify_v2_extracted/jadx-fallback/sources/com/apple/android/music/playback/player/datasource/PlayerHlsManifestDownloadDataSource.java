package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;", "Lcom/google/android/exoplayer2/upstream/DataSource;", "cacheKey", "", "upstreamDataSource", "canWriteToCache", "", "<init>", "(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V", "playbackStoreId", "", "currentUpstreamDataSource", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "cacheName", "readFromCache", "byteOutput", "Ljava/io/ByteArrayOutputStream;", "open", "isReadingFromNetwork", "getUri", "Landroid/net/Uri;", "close", "", "addTransferListener", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "read", "", "buffer", "", "offset", "readLength", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerHlsManifestDownloadDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    public static final com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private java.io.ByteArrayOutputStream byteOutput;
    private java.lang.String cacheName;
    private final boolean canWriteToCache;
    private com.google.android.exoplayer2.upstream.DataSource currentUpstreamDataSource;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final long playbackStoreId;
    private boolean readFromCache;
    private com.google.android.exoplayer2.upstream.DataSource upstreamDataSource;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource$Companion r0 = new com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource.Companion = r0
            java.lang.String r0 = "PlayerHlsManifestDownloadDataSource"
            com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource.TAG = r0
            return
    }

    public PlayerHlsManifestDownloadDataSource(java.lang.String r2, com.google.android.exoplayer2.upstream.DataSource r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "cacheKey"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "upstreamDataSource"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.upstreamDataSource = r3
            r1.canWriteToCache = r4
            java.lang.Long r3 = Gj.v.r(r2)
            if (r3 == 0) goto L29
            long r2 = r3.longValue()
            r1.playbackStoreId = r2
            com.google.android.exoplayer2.upstream.DataSource r2 = r1.upstreamDataSource
            r1.currentUpstreamDataSource = r2
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            r1.byteOutput = r2
            return
        L29:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r3 = "the cache key ("
            java.lang.String r4 = ") is invalid"
            java.lang.String r2 = F9.j.c(r3, r2, r4)
            r1.<init>(r2)
            throw r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r1.dataSpec
            if (r0 == 0) goto Ld
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.currentUpstreamDataSource
            r0.close()
            r0 = 0
            r1.readFromCache = r0
            return
        Ld:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = "DataSpec is null when close"
            r1.<init>(r0)
            throw r1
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
    public long open(com.google.android.exoplayer2.upstream.DataSpec r12) {
            r11 = this;
            if (r12 == 0) goto L88
            android.net.Uri r0 = r12.uri
            java.lang.String r0 = r0.getLastPathSegment()
            r11.cacheName = r0
            if (r0 == 0) goto L80
            int r0 = r0.length()
            if (r0 == 0) goto L80
            r11.dataSpec = r12
            android.net.Uri r0 = r12.uri
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r0)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            long r2 = r11.playbackStoreId
            java.lang.String r4 = r11.cacheName
            kotlin.jvm.internal.l.d(r4)
            long r5 = r12.position
            long r7 = r12.length
            long r7 = r7 + r5
            boolean r2 = r1.isHlsChunkCached(r2, r4, r5, r7)
            android.net.Uri r3 = r12.uri
            java.util.Objects.toString(r3)
            if (r0 != 0) goto L5f
            if (r2 == 0) goto L5f
            long r2 = r11.playbackStoreId
            java.lang.String r0 = r11.cacheName
            kotlin.jvm.internal.l.d(r0)
            java.io.File r0 = r1.getHlsAssetFile(r2, r0)
            if (r0 == 0) goto L57
            com.google.android.exoplayer2.upstream.DataSpec r1 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r2 = android.net.Uri.fromFile(r0)
            long r3 = r12.absoluteStreamPosition
            long r5 = r12.position
            long r7 = r12.length
            java.lang.String r9 = r12.key
            int r10 = r12.flags
            r1.<init>(r2, r3, r5, r7, r9, r10)
            r12 = r1
            goto L5f
        L57:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "the cacheFile is null"
            r11.<init>(r12)
            throw r11
        L5f:
            android.net.Uri r0 = r12.uri
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r0)
            if (r0 == 0) goto L72
            r0 = 1
            r11.readFromCache = r0
            com.google.android.exoplayer2.upstream.FileDataSource r0 = new com.google.android.exoplayer2.upstream.FileDataSource
            r0.<init>()
            r11.currentUpstreamDataSource = r0
            goto L79
        L72:
            r0 = 0
            r11.readFromCache = r0
            com.google.android.exoplayer2.upstream.DataSource r0 = r11.upstreamDataSource
            r11.currentUpstreamDataSource = r0
        L79:
            com.google.android.exoplayer2.upstream.DataSource r11 = r11.currentUpstreamDataSource
            long r11 = r11.open(r12)
            return r11
        L80:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "the cache name is null"
            r11.<init>(r12)
            throw r11
        L88:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "DataSpec is null when opening"
            r11.<init>(r12)
            throw r11
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r12, int r13, int r14) {
            r11 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r11.currentUpstreamDataSource
            int r14 = r0.read(r12, r13, r14)
            boolean r0 = r11.readFromCache
            if (r0 == 0) goto Lb
            goto L5d
        Lb:
            java.lang.String r0 = r11.cacheName
            if (r0 == 0) goto L5d
            com.google.android.exoplayer2.upstream.DataSpec r1 = r11.dataSpec
            if (r1 != 0) goto L14
            goto L5d
        L14:
            boolean r1 = r11.canWriteToCache
            if (r1 == 0) goto L54
            r1 = -1
            if (r14 != r1) goto L54
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r2 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            long r12 = r11.playbackStoreId
            kotlin.jvm.internal.l.d(r0)
            java.io.File r12 = r2.getHlsAssetFile(r12, r0)
            if (r12 == 0) goto L5d
            java.io.RandomAccessFile r13 = new java.io.RandomAccessFile
            java.lang.String r0 = "rwd"
            r13.<init>(r12, r0)
            r0 = 0
            r13.seek(r0)
            java.io.ByteArrayOutputStream r12 = r11.byteOutput
            byte[] r12 = r12.toByteArray()
            java.io.ByteArrayOutputStream r0 = r11.byteOutput
            int r0 = r0.size()
            r1 = 0
            r13.write(r12, r1, r0)
            long r3 = r11.playbackStoreId
            java.lang.String r5 = r11.cacheName
            kotlin.jvm.internal.l.d(r5)
            r8 = -1
            r10 = 0
            r6 = 0
            r2.setHlsChunkCached(r3, r5, r6, r8, r10)
            return r14
        L54:
            if (r14 <= 0) goto L5d
            if (r12 == 0) goto L5d
            java.io.ByteArrayOutputStream r11 = r11.byteOutput
            r11.write(r12, r13, r14)
        L5d:
            return r14
    }
}
