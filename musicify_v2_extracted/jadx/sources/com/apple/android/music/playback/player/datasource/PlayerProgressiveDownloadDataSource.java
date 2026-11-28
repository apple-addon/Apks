package com.apple.android.music.playback.player.datasource;

import android.net.Uri;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.cache.MediaAssetDownload;
import com.apple.android.music.playback.player.cache.MediaAssetDownloadManager;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerProgressiveDownloadDataSource implements DataSource {
    private static final String TAG = "ProgressiveDataSource";
    private MediaAssetDownload assetDownload;
    private RandomAccessFile cacheFile;
    private boolean canWriteToCache;
    private DataSpec dataSpec;
    private final MediaAssetDownloadManager downloadManager;
    private long totalBytesRead;
    private DataSource upstreamDataSource;
    private boolean useCache;

    public PlayerProgressiveDownloadDataSource(MediaAssetDownloadManager mediaAssetDownloadManager, DataSource dataSource, boolean z10) {
        this.downloadManager = mediaAssetDownloadManager;
        this.upstreamDataSource = dataSource;
        this.canWriteToCache = z10;
    }

    private long handleDownloadCancellation() throws IOException {
        this.useCache = false;
        DataSpec dataSpec = this.dataSpec;
        this.dataSpec = new DataSpec(dataSpec.uri, this.totalBytesRead, dataSpec.length, dataSpec.key, dataSpec.flags);
        RandomAccessFile randomAccessFile = this.cacheFile;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.upstreamDataSource.close();
        return this.upstreamDataSource.open(this.dataSpec);
    }

    private int readFromCacheFile(byte[] bArr, int i10, int i11) throws IOException {
        while (!this.assetDownload.hasBytesAvailable(this.totalBytesRead)) {
            this.assetDownload.waitForData();
        }
        if (this.assetDownload.hasError()) {
            String str = this.dataSpec.key;
            throw this.assetDownload.getError();
        }
        if (this.assetDownload.isCancelled()) {
            handleDownloadCancellation();
            return this.upstreamDataSource.read(bArr, i10, i11);
        }
        int i12 = this.cacheFile.read(bArr, i10, i11);
        if (i12 > 0) {
            this.totalBytesRead += (long) i12;
        }
        return i12;
    }

    private long startDownload() throws IOException {
        MediaAssetDownload mediaAssetDownloadStartDownload = this.downloadManager.startDownload(this.upstreamDataSource, this.dataSpec);
        this.assetDownload = mediaAssetDownloadStartDownload;
        mediaAssetDownloadStartDownload.waitForData();
        this.assetDownload.isCancelled();
        if (this.assetDownload.isCancelled()) {
            return handleDownloadCancellation();
        }
        String str = this.dataSpec.key;
        RandomAccessFile randomAccessFile = new RandomAccessFile(MediaAssetCacheManager.getAssetFile(this.dataSpec.key), "r");
        this.cacheFile = randomAccessFile;
        randomAccessFile.seek(this.dataSpec.position);
        this.totalBytesRead = this.dataSpec.position;
        long bytesTotal = this.assetDownload.getBytesTotal();
        if (bytesTotal != -1) {
            bytesTotal -= this.dataSpec.position;
        }
        String str2 = this.dataSpec.key;
        return bytesTotal;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        DataSpec dataSpec = this.dataSpec;
        String str = dataSpec.key;
        if (this.useCache) {
            this.downloadManager.stopDownload(dataSpec);
            this.cacheFile.close();
        }
        this.upstreamDataSource.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map<String, List<String>> getResponseHeaders() {
        return this.upstreamDataSource.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.upstreamDataSource.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
        MediaAssetDownload mediaAssetDownload;
        return (!this.useCache || (mediaAssetDownload = this.assetDownload) == null) ? this.upstreamDataSource.isReadingFromNetwork() : !mediaAssetDownload.isCompleted();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        String str;
        String str2 = dataSpec.key;
        boolean zIsFileUri = PlaybackUtil.isFileUri(dataSpec.uri);
        String str3 = dataSpec.key;
        boolean z10 = str3 != null && MediaAssetCacheManager.INSTANCE.hasFullAsset(str3);
        if (z10) {
            this.dataSpec = new DataSpec(Uri.fromFile(MediaAssetCacheManager.getAssetFile(dataSpec.key)), dataSpec.absoluteStreamPosition, dataSpec.position, dataSpec.length, dataSpec.key, dataSpec.flags);
        } else {
            this.dataSpec = dataSpec;
        }
        DataSpec dataSpec2 = this.dataSpec;
        String str4 = dataSpec2.key;
        Objects.toString(dataSpec2);
        if (!zIsFileUri && !z10) {
            boolean z11 = (!this.canWriteToCache || (str = this.dataSpec.key) == null || str.isEmpty()) ? false : true;
            this.useCache = z11;
            return z11 ? startDownload() : this.upstreamDataSource.open(this.dataSpec);
        }
        this.useCache = false;
        FileDataSource fileDataSource = new FileDataSource();
        this.upstreamDataSource = fileDataSource;
        return fileDataSource.open(this.dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.useCache ? readFromCacheFile(bArr, i10, i11) : this.upstreamDataSource.read(bArr, i10, i11);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }
}
