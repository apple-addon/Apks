package com.apple.android.music.playback.player.datasource;

import android.net.Uri;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1731v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0016J\"\u0010'\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m26487d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;", "Lcom/google/android/exoplayer2/upstream/DataSource;", "cacheKey", "", "upstreamDataSource", "canWriteToCache", "", "<init>", "(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V", "TAG", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "playbackStoreId", "", "currentUpstreamDataSource", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "cacheName", "readFromCache", "resetCacheData", "downloadFile", "Ljava/io/RandomAccessFile;", "bytesToRead", "bytesRead", "open", "isReadingFromNetwork", "getUri", "Landroid/net/Uri;", "close", "", "addTransferListener", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "read", "", "buffer", "", "offset", "readLength", "cacheData", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class PlayerHlsAssetDownloadDataSource implements DataSource {
    private final String TAG;
    private long bytesRead;
    private long bytesToRead;
    private String cacheName;
    private final boolean canWriteToCache;
    private DataSource currentUpstreamDataSource;
    private DataSpec dataSpec;
    private RandomAccessFile downloadFile;
    private final long playbackStoreId;
    private boolean readFromCache;
    private boolean resetCacheData;
    private DataSource upstreamDataSource;

    public PlayerHlsAssetDownloadDataSource(String cacheKey, DataSource upstreamDataSource, boolean z10) throws IOException {
        C19981l.m26525g(cacheKey, "cacheKey");
        C19981l.m26525g(upstreamDataSource, "upstreamDataSource");
        this.upstreamDataSource = upstreamDataSource;
        this.canWriteToCache = z10;
        this.TAG = "PlayerHlsAssetDownloadDataSource";
        Long lM2968r = C1731v.m2968r(cacheKey);
        if (lM2968r == null) {
            throw new IOException(C1364j.m2297c("the cache key (", cacheKey, ") is invalid"));
        }
        this.playbackStoreId = lM2968r.longValue();
        this.currentUpstreamDataSource = this.upstreamDataSource;
    }

    private final void cacheData(byte[] buffer, int offset, int readLength) {
        RandomAccessFile randomAccessFile;
        if (this.readFromCache || this.cacheName == null || this.dataSpec == null || (randomAccessFile = this.downloadFile) == null || readLength == -1) {
            return;
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.write(buffer, offset, readLength);
            } catch (Exception e10) {
                e10.toString();
                return;
            }
        }
        if (this.bytesRead + ((long) readLength) == this.bytesToRead) {
            DataSpec dataSpec = this.dataSpec;
            C19981l.m26522d(dataSpec);
            long j10 = dataSpec.position;
            DataSpec dataSpec2 = this.dataSpec;
            C19981l.m26522d(dataSpec2);
            long j11 = dataSpec2.position + this.bytesToRead;
            MediaAssetCacheManager.Companion companion = MediaAssetCacheManager.INSTANCE;
            long j12 = this.playbackStoreId;
            String str = this.cacheName;
            C19981l.m26522d(str);
            companion.setHlsChunkCached(j12, str, j10, j11, this.resetCacheData);
            this.resetCacheData = false;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.currentUpstreamDataSource.close();
        this.readFromCache = false;
        this.resetCacheData = false;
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
        DataSpec dataSpec2;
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
        dataSpec.toString();
        if (zIsFileUri || !zIsHlsChunkCached) {
            dataSpec2 = dataSpec;
        } else {
            long j12 = this.playbackStoreId;
            String str2 = this.cacheName;
            C19981l.m26522d(str2);
            File hlsAssetFile = companion.getHlsAssetFile(j12, str2);
            if (hlsAssetFile == null) {
                throw new IOException("the cacheFile is null");
            }
            dataSpec2 = new DataSpec(Uri.fromFile(hlsAssetFile), dataSpec.absoluteStreamPosition, dataSpec.position, dataSpec.length, dataSpec.key, dataSpec.flags);
        }
        boolean zIsFileUri2 = PlaybackUtil.isFileUri(dataSpec2.uri);
        this.readFromCache = zIsFileUri2;
        if (zIsFileUri2) {
            this.currentUpstreamDataSource = new FileDataSource();
        } else {
            this.currentUpstreamDataSource = this.upstreamDataSource;
            if (this.canWriteToCache) {
                long j13 = this.playbackStoreId;
                String str3 = this.cacheName;
                C19981l.m26522d(str3);
                File hlsAssetFile2 = companion.getHlsAssetFile(j13, str3);
                if (hlsAssetFile2 == null) {
                    throw new IOException("the cacheFile is null");
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(hlsAssetFile2, "rw");
                this.downloadFile = randomAccessFile;
                randomAccessFile.seek(dataSpec.position);
            }
        }
        this.resetCacheData = true;
        this.bytesRead = 0L;
        long jOpen = this.currentUpstreamDataSource.open(dataSpec2);
        this.bytesToRead = jOpen;
        return jOpen;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws IOException {
        int i10 = this.currentUpstreamDataSource.read(buffer, offset, readLength);
        if (this.canWriteToCache) {
            cacheData(buffer, offset, i10);
        }
        this.bytesRead += (long) i10;
        return i10;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }
}
