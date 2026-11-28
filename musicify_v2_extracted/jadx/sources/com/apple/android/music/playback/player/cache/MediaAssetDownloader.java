package com.apple.android.music.playback.player.cache;

import android.os.Process;
import android.os.StatFs;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class MediaAssetDownloader implements Runnable {
    private static final int BUFFER_SIZE = 131072;
    private static final String TAG = "MediaAssetDownloader";
    private final DataSource dataSource;
    private final DataSpec dataSpec;
    private final MediaAssetDownload download;
    private final Listener listener;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onDownloadCancelled(DataSpec dataSpec);

        void onDownloadCompleted(DataSpec dataSpec);

        void onDownloadError(DataSpec dataSpec, IOException iOException);

        void onDownloadProgressSize(DataSpec dataSpec, long j10);

        void onDownloadStarted(DataSpec dataSpec);

        void onDownloadTotalSize(DataSpec dataSpec, long j10);
    }

    public MediaAssetDownloader(MediaAssetDownload mediaAssetDownload, DataSource dataSource, DataSpec dataSpec, Listener listener) {
        this.download = mediaAssetDownload;
        this.dataSource = dataSource;
        this.dataSpec = dataSpec;
        this.listener = listener;
    }

    private static boolean checkFreeSpace(File file, long j10) {
        return j10 <= 0 || new StatFs(file.getParent()).getAvailableBytes() > j10;
    }

    private static void closeDataSource(DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }

    private static void closeOutput(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static long openConnection(DataSource dataSource, DataSpec dataSpec, RandomAccessFile randomAccessFile, MediaAssetDownload mediaAssetDownload) throws IOException {
        long length = randomAccessFile.length();
        long jOpen = dataSource.open(new DataSpec(dataSpec.uri, length, -1L, dataSpec.key));
        mediaAssetDownload.setBytesTotal(length + jOpen);
        if (length > 0) {
            mediaAssetDownload.appendBytes(length);
        }
        randomAccessFile.seek(length);
        return jOpen;
    }

    private static int readData(DataSource dataSource, byte[] bArr, int i10) throws IOException {
        return dataSource.read(bArr, i10, 131072 - i10);
    }

    private static void writeData(RandomAccessFile randomAccessFile, byte[] bArr, int i10, int i11, MediaAssetDownload mediaAssetDownload) throws IOException {
        randomAccessFile.write(bArr, i10, i11);
        mediaAssetDownload.appendBytes(i11);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Process.setThreadPriority(9);
        DataSpec dataSpec = this.dataSpec;
        String str = dataSpec.key;
        if (str == null) {
            Objects.toString(dataSpec);
            return;
        }
        File assetFile = MediaAssetCacheManager.getAssetFile(str);
        if (assetFile == null) {
            Objects.toString(this.dataSpec);
            this.download.setCancelled();
            return;
        }
        File parentFile = assetFile.getParentFile();
        if (parentFile == null || !parentFile.canWrite()) {
            Objects.toString(this.dataSpec);
            this.download.setCancelled();
            return;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                Objects.toString(this.dataSpec);
                this.listener.onDownloadStarted(this.dataSpec);
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(assetFile, "rwd");
                try {
                    long jOpenConnection = openConnection(this.dataSource, this.dataSpec, randomAccessFile2, this.download);
                    this.listener.onDownloadTotalSize(this.dataSpec, jOpenConnection);
                    long j10 = 0;
                    if (jOpenConnection == 0) {
                        Objects.toString(this.dataSpec);
                        this.download.setBytesTotal(randomAccessFile2.length());
                        this.download.appendBytes(randomAccessFile2.length());
                        this.download.setCompleted();
                        this.listener.onDownloadCompleted(this.dataSpec);
                        closeOutput(randomAccessFile2);
                        closeDataSource(this.dataSource);
                        return;
                    }
                    if (!checkFreeSpace(assetFile, jOpenConnection)) {
                        DataSpec dataSpec2 = this.dataSpec;
                        String str2 = dataSpec2.key;
                        this.listener.onDownloadCancelled(dataSpec2);
                        this.download.setCancelled();
                        closeOutput(randomAccessFile2);
                        closeDataSource(this.dataSource);
                        return;
                    }
                    byte[] bArr = new byte[131072];
                    while (true) {
                        int i10 = 0;
                        do {
                            if (Thread.interrupted()) {
                                String str3 = this.dataSpec.key;
                                this.listener.onDownloadCancelled(this.dataSpec);
                                this.download.setCancelled();
                                closeOutput(randomAccessFile2);
                                closeDataSource(this.dataSource);
                                return;
                            }
                            int data = readData(this.dataSource, bArr, i10);
                            if (data == -1) {
                                String str4 = this.dataSpec.key;
                                this.listener.onDownloadCompleted(this.dataSpec);
                                this.download.setCompleted();
                                closeOutput(randomAccessFile2);
                                closeDataSource(this.dataSource);
                                return;
                            }
                            j10 += (long) data;
                            this.listener.onDownloadProgressSize(this.dataSpec, j10);
                            if (Thread.interrupted()) {
                                String str5 = this.dataSpec.key;
                                this.listener.onDownloadCancelled(this.dataSpec);
                                this.download.setCancelled();
                                closeOutput(randomAccessFile2);
                                closeDataSource(this.dataSource);
                                return;
                            }
                            if (data > 0) {
                                writeData(randomAccessFile2, bArr, i10, data, this.download);
                            }
                            i10 += data;
                        } while (i10 < 131072);
                    }
                } catch (IOException e10) {
                    e = e10;
                    randomAccessFile = randomAccessFile2;
                    String str6 = this.dataSpec.key;
                    e.toString();
                    this.listener.onDownloadError(this.dataSpec, e);
                    this.download.setError(e);
                    closeOutput(randomAccessFile);
                    closeDataSource(this.dataSource);
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    closeOutput(randomAccessFile);
                    closeDataSource(this.dataSource);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }
}
