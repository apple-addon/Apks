package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\"\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;", "Lcom/google/android/exoplayer2/source/hls/HlsDataSourceFactory;", "userAgent", "", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "cacheKey", "storeId", "adamId", "keyServerUri", "Landroid/net/Uri;", "keyCertUri", "keyServerProtocolType", "assetDownloadedName", "downloadedUri", "cacheToFile", "", "drmManager", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/TransferListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V", "playbackSessionId", "Ljava/util/UUID;", "cookieManager", "Ljava/net/CookieManager;", "hlsDownloadInfo", "Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "createDataSource", "Lcom/google/android/exoplayer2/upstream/DataSource;", "dataType", "", "getDedicateDownloadedPlaylist", "getHlsDownloadInfo", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerHlsDataSourceFactory implements com.google.android.exoplayer2.source.hls.HlsDataSourceFactory {
    public static final com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory.Companion Companion = null;
    private static final java.lang.String TAG = "HlsDataSrcFactory";
    private final java.lang.String adamId;
    private final java.lang.String assetDownloadedName;
    private final java.lang.String cacheKey;
    private final boolean cacheToFile;
    private final java.net.CookieManager cookieManager;
    private final java.lang.String downloadedUri;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final com.apple.android.music.playback.util.HlsDownloadInfo hlsDownloadInfo;
    private final android.net.Uri keyCertUri;
    private final java.lang.String keyServerProtocolType;
    private final android.net.Uri keyServerUri;
    private final java.util.UUID playbackSessionId;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final java.lang.String storeId;
    private final com.google.android.exoplayer2.upstream.TransferListener transferListener;
    private final java.lang.String userAgent;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory$Companion;", "", "<init>", "()V", "TAG", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory$Companion r0 = new com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory.Companion = r0
            return
    }

    public PlayerHlsDataSourceFactory(java.lang.String r2, com.apple.android.music.playback.player.MediaPlayerContext r3, com.google.android.exoplayer2.upstream.TransferListener r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, android.net.Uri r8, android.net.Uri r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13, com.google.android.exoplayer2.drm.appledrm.DrmManager r14) {
            r1 = this;
            java.lang.String r0 = "userAgent"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "drmManager"
            kotlin.jvm.internal.l.g(r14, r0)
            r1.<init>()
            r1.userAgent = r2
            r1.playerContext = r3
            r1.transferListener = r4
            r1.cacheKey = r5
            r1.storeId = r6
            r1.adamId = r7
            r1.keyServerUri = r8
            r1.keyCertUri = r9
            r1.keyServerProtocolType = r10
            r1.assetDownloadedName = r11
            r1.downloadedUri = r12
            r1.cacheToFile = r13
            r1.drmManager = r14
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r3 = "randomUUID(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.playbackSessionId = r2
            java.net.CookieManager r2 = new java.net.CookieManager
            r3 = 0
            java.net.CookiePolicy r4 = java.net.CookiePolicy.ACCEPT_ORIGINAL_SERVER
            r2.<init>(r3, r4)
            r1.cookieManager = r2
            com.apple.android.music.playback.util.HlsDownloadInfo r2 = r1.getHlsDownloadInfo()
            r1.hlsDownloadInfo = r2
            return
    }

    private final com.apple.android.music.playback.util.HlsDownloadInfo getHlsDownloadInfo() {
            r10 = this;
            java.lang.String r10 = r10.downloadedUri
            if (r10 != 0) goto L14
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo
            r8 = 63
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            return r0
        L14:
            android.net.Uri r10 = android.net.Uri.parse(r10)
            if (r10 == 0) goto L51
            java.lang.String r10 = r10.getPath()
            if (r10 != 0) goto L21
            goto L51
        L21:
            java.io.File r0 = new java.io.File
            r0.<init>(r10)
            java.lang.String r10 = r0.getParent()
            if (r10 != 0) goto L3c
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo
            r8 = 63
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            return r0
        L3c:
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion
            java.io.File r1 = new java.io.File
            r1.<init>(r10)
            com.apple.android.music.playback.util.HlsDownloadInfo r10 = r0.deserializing(r1)
            r10.getDownloadLocation()
            r10.getAssetFilename()
            r10.getPlaylistManifest()
            return r10
        L51:
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo
            r8 = 63
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    public com.google.android.exoplayer2.upstream.DataSource createDataSource(int r12) {
            r11 = this;
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r12 != r0) goto L4e
            android.net.Uri r12 = r11.keyServerUri
            android.net.Uri r0 = r11.keyCertUri
            java.util.Objects.toString(r12)
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.util.HlsDownloadInfo r12 = r11.hlsDownloadInfo
            boolean r12 = r12.isValid()
            if (r12 == 0) goto L39
            java.io.File r12 = new java.io.File
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = r11.hlsDownloadInfo
            java.lang.String r0 = r0.getDownloadLocation()
            r12.<init>(r0)
            com.apple.android.music.playback.player.datasource.PlayerFootHillPDataSource r1 = new com.apple.android.music.playback.player.datasource.PlayerFootHillPDataSource
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r11.playerContext
            java.lang.String r3 = r11.storeId
            java.lang.String r4 = r11.adamId
            android.net.Uri r5 = r11.keyServerUri
            android.net.Uri r6 = r11.keyCertUri
            java.lang.String r7 = r11.keyServerProtocolType
            java.lang.String r8 = r12.getAbsolutePath()
            com.google.android.exoplayer2.drm.appledrm.DrmManager r9 = r11.drmManager
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        L39:
            com.apple.android.music.playback.player.datasource.PlayerFootHillPDataSource r2 = new com.apple.android.music.playback.player.datasource.PlayerFootHillPDataSource
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r11.playerContext
            java.lang.String r4 = r11.storeId
            java.lang.String r5 = r11.adamId
            android.net.Uri r6 = r11.keyServerUri
            android.net.Uri r7 = r11.keyCertUri
            java.lang.String r8 = r11.keyServerProtocolType
            r9 = 0
            com.google.android.exoplayer2.drm.appledrm.DrmManager r10 = r11.drmManager
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
        L4e:
            java.util.UUID r0 = r11.playbackSessionId
            com.apple.android.music.playback.util.HlsDownloadInfo r1 = r11.hlsDownloadInfo
            r1.isValid()
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = r11.hlsDownloadInfo
            boolean r0 = r0.isValid()
            r1 = 4
            if (r0 == 0) goto L8f
            if (r12 != r1) goto L79
            com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource r0 = new com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource
            java.lang.String r2 = r11.downloadedUri
            com.apple.android.music.playback.util.HlsDownloadInfo r3 = r11.hlsDownloadInfo
            java.io.File r3 = r3.getPlaylistManifestFile()
            android.net.Uri r3 = android.net.Uri.fromFile(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r2, r3)
            goto L8d
        L79:
            com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource r0 = new com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource
            com.apple.android.music.playback.util.HlsDownloadInfo r2 = r11.hlsDownloadInfo
            java.io.File r2 = r2.getAssetFile()
            android.net.Uri r2 = android.net.Uri.fromFile(r2)
            java.lang.String r2 = r2.toString()
            r3 = 0
            r0.<init>(r3, r2)
        L8d:
            r3 = r12
            goto La0
        L8f:
            com.apple.android.music.playback.player.datasource.PlayerHttpDataSource r2 = new com.apple.android.music.playback.player.datasource.PlayerHttpDataSource
            java.lang.String r4 = r11.userAgent
            com.apple.android.music.playback.player.MediaPlayerContext r5 = r11.playerContext
            java.net.CookieManager r6 = r11.cookieManager
            java.util.UUID r7 = r11.playbackSessionId
            com.google.android.exoplayer2.upstream.TransferListener r8 = r11.transferListener
            r3 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0 = r2
        La0:
            com.apple.android.music.playback.player.MediaPlayerContext r12 = r11.playerContext
            boolean r12 = r12.isAssetCacheEnabled()
            if (r12 == 0) goto Ld4
            boolean r12 = r11.cacheToFile
            if (r12 == 0) goto Ld4
            com.apple.android.music.playback.util.HlsDownloadInfo r12 = r11.hlsDownloadInfo
            boolean r12 = r12.isValid()
            if (r12 != 0) goto Ld4
            java.lang.String r12 = r11.cacheKey
            if (r12 == 0) goto Ld4
            if (r3 != r1) goto Lc8
            com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource r12 = new com.apple.android.music.playback.player.datasource.PlayerHlsManifestDownloadDataSource
            java.lang.String r1 = r11.cacheKey
            com.apple.android.music.playback.player.MediaPlayerContext r11 = r11.playerContext
            boolean r11 = r11.canWriteToPlaybackCache()
            r12.<init>(r1, r0, r11)
            return r12
        Lc8:
            com.apple.android.music.playback.player.datasource.PlayerHlsAssetDownloadDataSource r1 = new com.apple.android.music.playback.player.datasource.PlayerHlsAssetDownloadDataSource
            com.apple.android.music.playback.player.MediaPlayerContext r11 = r11.playerContext
            boolean r11 = r11.canWriteToPlaybackCache()
            r1.<init>(r12, r0, r11)
            return r1
        Ld4:
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    public java.lang.String getDedicateDownloadedPlaylist() {
            r2 = this;
            java.lang.String r0 = r2.assetDownloadedName
            com.apple.android.music.playback.util.HlsDownloadInfo r1 = r2.hlsDownloadInfo
            boolean r1 = r1.isValid()
            if (r1 == 0) goto L10
            com.apple.android.music.playback.util.HlsDownloadInfo r2 = r2.hlsDownloadInfo
            java.lang.String r0 = r2.getPlaylistManifest()
        L10:
            return r0
    }
}
