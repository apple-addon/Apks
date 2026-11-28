package com.apple.android.music.playback.player.datasource;

import android.net.Uri;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.File;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\"\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;", "Lcom/google/android/exoplayer2/source/hls/HlsDataSourceFactory;", Event.USER_AGENT, "", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "cacheKey", "storeId", "adamId", "keyServerUri", "Landroid/net/Uri;", "keyCertUri", "keyServerProtocolType", "assetDownloadedName", "downloadedUri", "cacheToFile", "", "drmManager", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/TransferListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V", "playbackSessionId", "Ljava/util/UUID;", "cookieManager", "Ljava/net/CookieManager;", "hlsDownloadInfo", "Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "createDataSource", "Lcom/google/android/exoplayer2/upstream/DataSource;", "dataType", "", "getDedicateDownloadedPlaylist", "getHlsDownloadInfo", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerHlsDataSourceFactory implements HlsDataSourceFactory {
    private static final String TAG = "HlsDataSrcFactory";
    private final String adamId;
    private final String assetDownloadedName;
    private final String cacheKey;
    private final boolean cacheToFile;
    private final CookieManager cookieManager;
    private final String downloadedUri;
    private final DrmManager drmManager;
    private final HlsDownloadInfo hlsDownloadInfo;
    private final Uri keyCertUri;
    private final String keyServerProtocolType;
    private final Uri keyServerUri;
    private final UUID playbackSessionId;
    private final MediaPlayerContext playerContext;
    private final String storeId;
    private final TransferListener transferListener;
    private final String userAgent;

    public PlayerHlsDataSourceFactory(String userAgent, MediaPlayerContext playerContext, TransferListener transferListener, String str, String str2, String str3, Uri uri, Uri uri2, String str4, String str5, String str6, boolean z10, DrmManager drmManager) {
        C19981l.m26525g(userAgent, "userAgent");
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(drmManager, "drmManager");
        this.userAgent = userAgent;
        this.playerContext = playerContext;
        this.transferListener = transferListener;
        this.cacheKey = str;
        this.storeId = str2;
        this.adamId = str3;
        this.keyServerUri = uri;
        this.keyCertUri = uri2;
        this.keyServerProtocolType = str4;
        this.assetDownloadedName = str5;
        this.downloadedUri = str6;
        this.cacheToFile = z10;
        this.drmManager = drmManager;
        UUID uuidRandomUUID = UUID.randomUUID();
        C19981l.m26524f(uuidRandomUUID, "randomUUID(...)");
        this.playbackSessionId = uuidRandomUUID;
        this.cookieManager = new CookieManager(null, CookiePolicy.ACCEPT_ORIGINAL_SERVER);
        this.hlsDownloadInfo = getHlsDownloadInfo();
    }

    private final HlsDownloadInfo getHlsDownloadInfo() {
        String path;
        String str = this.downloadedUri;
        if (str == null) {
            return new HlsDownloadInfo((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C19976g) null);
        }
        Uri uri = Uri.parse(str);
        if (uri == null || (path = uri.getPath()) == null) {
            return new HlsDownloadInfo((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C19976g) null);
        }
        String parent = new File(path).getParent();
        if (parent == null) {
            return new HlsDownloadInfo((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C19976g) null);
        }
        HlsDownloadInfo hlsDownloadInfoDeserializing = HlsDownloadInfo.INSTANCE.deserializing(new File(parent));
        hlsDownloadInfoDeserializing.getDownloadLocation();
        hlsDownloadInfoDeserializing.getAssetFilename();
        hlsDownloadInfoDeserializing.getPlaylistManifest();
        return hlsDownloadInfoDeserializing;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    public DataSource createDataSource(int dataType) {
        int i10;
        DataSource playerHttpDataSource;
        String str;
        if (dataType == 10001) {
            Uri uri = this.keyServerUri;
            Uri uri2 = this.keyCertUri;
            Objects.toString(uri);
            Objects.toString(uri2);
            return this.hlsDownloadInfo.isValid() ? new PlayerFootHillPDataSource(this.playerContext, this.storeId, this.adamId, this.keyServerUri, this.keyCertUri, this.keyServerProtocolType, new File(this.hlsDownloadInfo.getDownloadLocation()).getAbsolutePath(), this.drmManager) : new PlayerFootHillPDataSource(this.playerContext, this.storeId, this.adamId, this.keyServerUri, this.keyCertUri, this.keyServerProtocolType, null, this.drmManager);
        }
        UUID uuid = this.playbackSessionId;
        this.hlsDownloadInfo.isValid();
        Objects.toString(uuid);
        if (this.hlsDownloadInfo.isValid()) {
            playerHttpDataSource = dataType == 4 ? new PlayerHlsLocalDataSource(this.downloadedUri, Uri.fromFile(this.hlsDownloadInfo.getPlaylistManifestFile()).toString()) : new PlayerHlsLocalDataSource(null, Uri.fromFile(this.hlsDownloadInfo.getAssetFile()).toString());
            i10 = dataType;
        } else {
            i10 = dataType;
            playerHttpDataSource = new PlayerHttpDataSource(i10, this.userAgent, this.playerContext, this.cookieManager, this.playbackSessionId, this.transferListener);
        }
        if (!this.playerContext.isAssetCacheEnabled() || !this.cacheToFile || this.hlsDownloadInfo.isValid() || (str = this.cacheKey) == null) {
            return playerHttpDataSource;
        }
        return i10 == 4 ? new PlayerHlsManifestDownloadDataSource(this.cacheKey, playerHttpDataSource, this.playerContext.canWriteToPlaybackCache()) : new PlayerHlsAssetDownloadDataSource(str, playerHttpDataSource, this.playerContext.canWriteToPlaybackCache());
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    public String getDedicateDownloadedPlaylist() {
        return this.hlsDownloadInfo.isValid() ? this.hlsDownloadInfo.getPlaylistManifest() : this.assetDownloadedName;
    }
}
