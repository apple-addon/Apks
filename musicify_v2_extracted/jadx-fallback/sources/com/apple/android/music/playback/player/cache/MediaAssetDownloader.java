package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class MediaAssetDownloader implements java.lang.Runnable {
    private static final int BUFFER_SIZE = 131072;
    private static final java.lang.String TAG = "MediaAssetDownloader";
    private final com.google.android.exoplayer2.upstream.DataSource dataSource;
    private final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final com.apple.android.music.playback.player.cache.MediaAssetDownload download;
    private final com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener listener;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onDownloadCancelled(com.google.android.exoplayer2.upstream.DataSpec r1);

        void onDownloadCompleted(com.google.android.exoplayer2.upstream.DataSpec r1);

        void onDownloadError(com.google.android.exoplayer2.upstream.DataSpec r1, java.io.IOException r2);

        void onDownloadProgressSize(com.google.android.exoplayer2.upstream.DataSpec r1, long r2);

        void onDownloadStarted(com.google.android.exoplayer2.upstream.DataSpec r1);

        void onDownloadTotalSize(com.google.android.exoplayer2.upstream.DataSpec r1, long r2);
    }

    public MediaAssetDownloader(com.apple.android.music.playback.player.cache.MediaAssetDownload r1, com.google.android.exoplayer2.upstream.DataSource r2, com.google.android.exoplayer2.upstream.DataSpec r3, com.apple.android.music.playback.player.cache.MediaAssetDownloader.Listener r4) {
            r0 = this;
            r0.<init>()
            r0.download = r1
            r0.dataSource = r2
            r0.dataSpec = r3
            r0.listener = r4
            return
    }

    private static boolean checkFreeSpace(java.io.File r4, long r5) {
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 1
            if (r0 <= 0) goto L1b
            android.os.StatFs r0 = new android.os.StatFs
            java.lang.String r4 = r4.getParent()
            r0.<init>(r4)
            long r2 = r0.getAvailableBytes()
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L19
            return r1
        L19:
            r4 = 0
            return r4
        L1b:
            return r1
    }

    private static void closeDataSource(com.google.android.exoplayer2.upstream.DataSource r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    private static void closeOutput(java.io.Closeable r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    private static long openConnection(com.google.android.exoplayer2.upstream.DataSource r7, com.google.android.exoplayer2.upstream.DataSpec r8, java.io.RandomAccessFile r9, com.apple.android.music.playback.player.cache.MediaAssetDownload r10) throws java.io.IOException {
            long r2 = r9.length()
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r1 = r8.uri
            r4 = -1
            java.lang.String r6 = r8.key
            r0.<init>(r1, r2, r4, r6)
            long r7 = r7.open(r0)
            long r0 = r2 + r7
            r10.setBytesTotal(r0)
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L21
            r10.appendBytes(r2)
        L21:
            r9.seek(r2)
            return r7
    }

    private static int readData(com.google.android.exoplayer2.upstream.DataSource r1, byte[] r2, int r3) throws java.io.IOException {
            r0 = 131072(0x20000, float:1.83671E-40)
            int r0 = r0 - r3
            int r1 = r1.read(r2, r3, r0)
            return r1
    }

    private static void writeData(java.io.RandomAccessFile r0, byte[] r1, int r2, int r3, com.apple.android.music.playback.player.cache.MediaAssetDownload r4) throws java.io.IOException {
            r0.write(r1, r2, r3)
            long r0 = (long) r3
            r4.appendBytes(r0)
            return
    }

    @Override // java.lang.Runnable
    public void run() {
            r10 = this;
            r0 = 9
            android.os.Process.setThreadPriority(r0)
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec
            java.lang.String r1 = r0.key
            if (r1 != 0) goto Lf
            java.util.Objects.toString(r0)
            return
        Lf:
            java.io.File r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getAssetFile(r1)
            if (r0 != 0) goto L20
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.player.cache.MediaAssetDownload r10 = r10.download
            r10.setCancelled()
            return
        L20:
            java.io.File r1 = r0.getParentFile()
            if (r1 == 0) goto L14c
            boolean r1 = r1.canWrite()
            if (r1 != 0) goto L2e
            goto L14c
        L2e:
            r1 = 0
            com.google.android.exoplayer2.upstream.DataSpec r2 = r10.dataSpec     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r2 = r10.listener     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            com.google.android.exoplayer2.upstream.DataSpec r3 = r10.dataSpec     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            r2.onDownloadStarted(r3)     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            java.lang.String r3 = "rwd"
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L126
            com.google.android.exoplayer2.upstream.DataSource r1 = r10.dataSource     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r3 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r4 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            long r3 = openConnection(r1, r3, r2, r4)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r1 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r5 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r1.onDownloadTotalSize(r5, r3)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L8d
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            long r3 = r2.length()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.setBytesTotal(r3)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            long r3 = r2.length()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.appendBytes(r3)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.setCompleted()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r0 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r1 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.onDownloadCompleted(r1)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            closeOutput(r2)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            return
        L85:
            r0 = move-exception
            r1 = r2
            goto L143
        L89:
            r0 = move-exception
            r1 = r2
            goto L127
        L8d:
            boolean r0 = checkFreeSpace(r0, r3)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            if (r0 != 0) goto Laa
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            java.lang.String r1 = r0.key     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r1 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r1.onDownloadCancelled(r0)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.setCancelled()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            closeOutput(r2)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            return
        Laa:
            r0 = 131072(0x20000, float:1.83671E-40)
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r3 = 0
        Laf:
            r4 = r3
        Lb0:
            boolean r7 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            if (r7 == 0) goto Lcf
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            java.lang.String r0 = r0.key     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r0 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r1 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.onDownloadCancelled(r1)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.setCancelled()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            closeOutput(r2)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            return
        Lcf:
            com.google.android.exoplayer2.upstream.DataSource r7 = r10.dataSource     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            int r7 = readData(r7, r1, r4)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r8 = -1
            if (r7 != r8) goto Lf1
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            java.lang.String r0 = r0.key     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r0 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r1 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.onDownloadCompleted(r1)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.setCompleted()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            closeOutput(r2)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            return
        Lf1:
            long r8 = (long) r7
            long r5 = r5 + r8
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r8 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r9 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r8.onDownloadProgressSize(r9, r5)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            boolean r8 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            if (r8 == 0) goto L119
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            java.lang.String r0 = r0.key     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r0 = r10.listener     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.google.android.exoplayer2.upstream.DataSpec r1 = r10.dataSpec     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.onDownloadCancelled(r1)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            com.apple.android.music.playback.player.cache.MediaAssetDownload r0 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            r0.setCancelled()     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            closeOutput(r2)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            return
        L119:
            if (r7 <= 0) goto L120
            com.apple.android.music.playback.player.cache.MediaAssetDownload r8 = r10.download     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
            writeData(r2, r1, r4, r7, r8)     // Catch: java.lang.Throwable -> L85 java.io.IOException -> L89
        L120:
            int r4 = r4 + r7
            if (r4 < r0) goto Lb0
            goto Laf
        L124:
            r0 = move-exception
            goto L143
        L126:
            r0 = move-exception
        L127:
            com.google.android.exoplayer2.upstream.DataSpec r2 = r10.dataSpec     // Catch: java.lang.Throwable -> L124
            java.lang.String r2 = r2.key     // Catch: java.lang.Throwable -> L124
            r0.toString()     // Catch: java.lang.Throwable -> L124
            com.apple.android.music.playback.player.cache.MediaAssetDownloader$Listener r2 = r10.listener     // Catch: java.lang.Throwable -> L124
            com.google.android.exoplayer2.upstream.DataSpec r3 = r10.dataSpec     // Catch: java.lang.Throwable -> L124
            r2.onDownloadError(r3, r0)     // Catch: java.lang.Throwable -> L124
            com.apple.android.music.playback.player.cache.MediaAssetDownload r2 = r10.download     // Catch: java.lang.Throwable -> L124
            r2.setError(r0)     // Catch: java.lang.Throwable -> L124
            closeOutput(r1)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            return
        L143:
            closeOutput(r1)
            com.google.android.exoplayer2.upstream.DataSource r10 = r10.dataSource
            closeDataSource(r10)
            throw r0
        L14c:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.player.cache.MediaAssetDownload r10 = r10.download
            r10.setCancelled()
            return
    }
}
