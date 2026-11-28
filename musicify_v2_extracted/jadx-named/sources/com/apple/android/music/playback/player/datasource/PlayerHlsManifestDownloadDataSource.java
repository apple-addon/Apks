package com.apple.android.music.playback.player.datasource;

import android.net.Uri;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1731v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m26487d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;", "Lcom/google/android/exoplayer2/upstream/DataSource;", "cacheKey", "", "upstreamDataSource", "canWriteToCache", "", "<init>", "(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V", "playbackStoreId", "", "currentUpstreamDataSource", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "cacheName", "readFromCache", "byteOutput", "Ljava/io/ByteArrayOutputStream;", "open", "isReadingFromNetwork", "getUri", "Landroid/net/Uri;", "close", "", "addTransferListener", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "read", "", "buffer", "", "offset", "readLength", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerHlsManifestDownloadDataSource implements DataSource {
    private static final String TAG = "PlayerHlsManifestDownloadDataSource";
    private ByteArrayOutputStream byteOutput;
    private String cacheName;
    private final boolean canWriteToCache;
    private DataSource currentUpstreamDataSource;
    private DataSpec dataSpec;
    private final long playbackStoreId;
    private boolean readFromCache;
    private DataSource upstreamDataSource;

    public PlayerHlsManifestDownloadDataSource(String cacheKey, DataSource upstreamDataSource, boolean z10) throws IOException {
        C19981l.m26525g(cacheKey, "cacheKey");
        C19981l.m26525g(upstreamDataSource, "upstreamDataSource");
        this.upstreamDataSource = upstreamDataSource;
        this.canWriteToCache = z10;
        Long lM2968r = C1731v.m2968r(cacheKey);
        if (lM2968r == null) {
            throw new IOException(C1364j.m2297c("the cache key (", cacheKey, ") is invalid"));
        }
        this.playbackStoreId = lM2968r.longValue();
        this.currentUpstreamDataSource = this.upstreamDataSource;
        this.byteOutput = new ByteArrayOutputStream();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        if (this.dataSpec == null) {
            throw new IOException("DataSpec is null when close");
        }
        this.currentUpstreamDataSource.close();
        this.readFromCache = false;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        DataSpec dataSpec = this.dataSpec;
        if (dataSpec != null) {
            return dataSpec.uri;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
        return this.currentUpstreamDataSource.isReadingFromNetwork();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        if (dataSpec == null) {
            throw new IOException("DataSpec is null when opening");
        }
        String lastPathSegment = dataSpec.uri.getLastPathSegment();
        this.cacheName = lastPathSegment;
        if (lastPathSegment == null || lastPathSegment.length() == 0) {
            throw new IOException("the cache name is null");
        }
        this.dataSpec = dataSpec;
        boolean zIsFileUri = PlaybackUtil.isFileUri(dataSpec.uri);
        MediaAssetCacheManager.Companion companion = MediaAssetCacheManager.INSTANCE;
        long j10 = this.playbackStoreId;
        String str = this.cacheName;
        C19981l.m26522d(str);
        long j11 = dataSpec.position;
        boolean zIsHlsChunkCached = companion.isHlsChunkCached(j10, str, j11, dataSpec.length + j11);
        Objects.toString(dataSpec.uri);
        if (!zIsFileUri && zIsHlsChunkCached) {
            long j12 = this.playbackStoreId;
            String str2 = this.cacheName;
            C19981l.m26522d(str2);
            File hlsAssetFile = companion.getHlsAssetFile(j12, str2);
            if (hlsAssetFile == null) {
                throw new IOException("the cacheFile is null");
            }
            dataSpec = new DataSpec(Uri.fromFile(hlsAssetFile), dataSpec.absoluteStreamPosition, dataSpec.position, dataSpec.length, dataSpec.key, dataSpec.flags);
        }
        if (PlaybackUtil.isFileUri(dataSpec.uri)) {
            this.readFromCache = true;
            this.currentUpstreamDataSource = new FileDataSource();
        } else {
            this.readFromCache = false;
            this.currentUpstreamDataSource = this.upstreamDataSource;
        }
        return this.currentUpstreamDataSource.open(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws IOException {
        String str;
        int i10 = this.currentUpstreamDataSource.read(buffer, offset, readLength);
        if (!this.readFromCache && (str = this.cacheName) != null && this.dataSpec != null) {
            if (this.canWriteToCache && i10 == -1) {
                MediaAssetCacheManager.Companion companion = MediaAssetCacheManager.INSTANCE;
                long j10 = this.playbackStoreId;
                C19981l.m26522d(str);
                File hlsAssetFile = companion.getHlsAssetFile(j10, str);
                if (hlsAssetFile != null) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(hlsAssetFile, "rwd");
                    randomAccessFile.seek(0L);
                    randomAccessFile.write(this.byteOutput.toByteArray(), 0, this.byteOutput.size());
                    long j11 = this.playbackStoreId;
                    String str2 = this.cacheName;
                    C19981l.m26522d(str2);
                    companion.setHlsChunkCached(j11, str2, 0L, -1L, false);
                    return i10;
                }
            } else if (i10 > 0 && buffer != null) {
                this.byteOutput.write(buffer, offset, i10);
            }
        }
        return i10;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }
}
