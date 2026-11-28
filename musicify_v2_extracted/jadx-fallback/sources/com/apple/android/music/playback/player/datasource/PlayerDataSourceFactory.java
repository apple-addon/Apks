package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayerDataSourceFactory implements com.google.android.exoplayer2.upstream.DataSource.Factory {
    private static final java.lang.String TAG = "PlayerDataSourceFactory";
    private int connectTimeoutMs;
    private final java.net.CookieManager cookieManager;
    private final com.apple.android.music.playback.player.cache.MediaAssetDownloadManager downloadManager;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private int readTimeoutMs;
    private final com.google.android.exoplayer2.upstream.TransferListener transferListener;

    public PlayerDataSourceFactory(com.apple.android.music.playback.player.MediaPlayerContext r7, com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r8, com.google.android.exoplayer2.upstream.TransferListener r9) {
            r6 = this;
            r4 = 4000(0xfa0, float:5.605E-42)
            r5 = 2000(0x7d0, float:2.803E-42)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public PlayerDataSourceFactory(com.apple.android.music.playback.player.MediaPlayerContext r1, com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r2, com.google.android.exoplayer2.upstream.TransferListener r3, int r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.playerContext = r1
            r0.downloadManager = r2
            r0.transferListener = r3
            java.net.CookieManager r1 = new java.net.CookieManager
            r2 = 0
            java.net.CookiePolicy r3 = java.net.CookiePolicy.ACCEPT_ORIGINAL_SERVER
            r1.<init>(r2, r3)
            r0.cookieManager = r1
            r0.connectTimeoutMs = r4
            r0.readTimeoutMs = r5
            return
    }

    public void addDownloadKeyCookie(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            if (r5 == 0) goto L3c
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L9
            goto L3c
        L9:
            java.net.URI r0 = new java.net.URI     // Catch: java.lang.Throwable -> L3c
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L3c
            java.net.HttpCookie r4 = new java.net.HttpCookie     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "downloadKey"
            java.lang.String r2 = "UTF-8"
            java.lang.String r5 = java.net.URLEncoder.encode(r5, r2)     // Catch: java.lang.Throwable -> L3c
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = r0.getHost()     // Catch: java.lang.Throwable -> L3c
            r4.setDomain(r5)     // Catch: java.lang.Throwable -> L3c
            r1 = 604800(0x93a80, double:2.98811E-318)
            r4.setMaxAge(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = r0.getPath()     // Catch: java.lang.Throwable -> L3c
            r4.setPath(r5)     // Catch: java.lang.Throwable -> L3c
            r5 = 0
            r4.setVersion(r5)     // Catch: java.lang.Throwable -> L3c
            java.net.CookieManager r3 = r3.cookieManager     // Catch: java.lang.Throwable -> L3c
            java.net.CookieStore r3 = r3.getCookieStore()     // Catch: java.lang.Throwable -> L3c
            r3.add(r0, r4)     // Catch: java.lang.Throwable -> L3c
        L3c:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public com.google.android.exoplayer2.upstream.DataSource createDataSource() {
            r9 = this;
            com.apple.android.music.playback.player.datasource.PlayerHttpDataSource r0 = new com.apple.android.music.playback.player.datasource.PlayerHttpDataSource
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r9.playerContext
            java.lang.String r2 = r1.getUserAgent()
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r9.playerContext
            java.net.CookieManager r4 = r9.cookieManager
            java.util.UUID r5 = java.util.UUID.randomUUID()
            com.google.android.exoplayer2.upstream.TransferListener r6 = r9.transferListener
            int r7 = r9.connectTimeoutMs
            int r8 = r9.readTimeoutMs
            r1 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.playback.player.datasource.PlayerProgressiveDownloadDataSource r1 = new com.apple.android.music.playback.player.datasource.PlayerProgressiveDownloadDataSource
            com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r2 = r9.downloadManager
            com.apple.android.music.playback.player.MediaPlayerContext r9 = r9.playerContext
            boolean r9 = r9.canWriteToPlaybackCache()
            r1.<init>(r2, r0, r9)
            return r1
    }

    public com.apple.android.music.playback.player.MediaPlayerContext getPlayerContext() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            return r0
    }

    public com.google.android.exoplayer2.upstream.TransferListener getTransferListener() {
            r0 = this;
            com.google.android.exoplayer2.upstream.TransferListener r0 = r0.transferListener
            return r0
    }

    public java.lang.String getUserAgent() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            java.lang.String r0 = r0.getUserAgent()
            return r0
    }

    public void setConnectTimeout(int r1) {
            r0 = this;
            r0.connectTimeoutMs = r1
            return
    }

    public void setReadTimeout(int r1) {
            r0 = this;
            r0.readTimeoutMs = r1
            return
    }
}
