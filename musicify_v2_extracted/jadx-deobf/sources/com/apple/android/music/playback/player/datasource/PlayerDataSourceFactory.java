package com.apple.android.music.playback.player.datasource;

import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.MediaAssetDownloadManager;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayerDataSourceFactory implements DataSource.Factory {
    private static final String TAG = "PlayerDataSourceFactory";
    private int connectTimeoutMs;
    private final CookieManager cookieManager;
    private final MediaAssetDownloadManager downloadManager;
    private final MediaPlayerContext playerContext;
    private int readTimeoutMs;
    private final TransferListener transferListener;

    public PlayerDataSourceFactory(MediaPlayerContext mediaPlayerContext, MediaAssetDownloadManager mediaAssetDownloadManager, TransferListener transferListener, int i10, int i11) {
        this.playerContext = mediaPlayerContext;
        this.downloadManager = mediaAssetDownloadManager;
        this.transferListener = transferListener;
        this.cookieManager = new CookieManager(null, CookiePolicy.ACCEPT_ORIGINAL_SERVER);
        this.connectTimeoutMs = i10;
        this.readTimeoutMs = i11;
    }

    public void addDownloadKeyCookie(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        try {
            URI uri = new URI(str);
            HttpCookie httpCookie = new HttpCookie("downloadKey", URLEncoder.encode(str2, C16311C.UTF8_NAME));
            httpCookie.setDomain(uri.getHost());
            httpCookie.setMaxAge(604800L);
            httpCookie.setPath(uri.getPath());
            httpCookie.setVersion(0);
            this.cookieManager.getCookieStore().add(uri, httpCookie);
        } catch (IOException | URISyntaxException unused) {
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public DataSource createDataSource() {
        return new PlayerProgressiveDownloadDataSource(this.downloadManager, new PlayerHttpDataSource(1, this.playerContext.getUserAgent(), this.playerContext, this.cookieManager, UUID.randomUUID(), this.transferListener, this.connectTimeoutMs, this.readTimeoutMs), this.playerContext.canWriteToPlaybackCache());
    }

    public MediaPlayerContext getPlayerContext() {
        return this.playerContext;
    }

    public TransferListener getTransferListener() {
        return this.transferListener;
    }

    public String getUserAgent() {
        return this.playerContext.getUserAgent();
    }

    public void setConnectTimeout(int i10) {
        this.connectTimeoutMs = i10;
    }

    public void setReadTimeout(int i10) {
        this.readTimeoutMs = i10;
    }

    public PlayerDataSourceFactory(MediaPlayerContext mediaPlayerContext, MediaAssetDownloadManager mediaAssetDownloadManager, TransferListener transferListener) {
        this(mediaPlayerContext, mediaAssetDownloadManager, transferListener, 4000, 2000);
    }
}
