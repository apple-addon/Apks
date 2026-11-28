package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ProgressiveDownloader implements com.google.android.exoplayer2.offline.Downloader {
    private static final int BUFFER_SIZE_BYTES = 131072;
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private final com.google.android.exoplayer2.upstream.cache.CacheKeyFactory cacheKeyFactory;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSource dataSource;
    private final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final java.util.concurrent.atomic.AtomicBoolean isCanceled;
    private final com.google.android.exoplayer2.util.PriorityTaskManager priorityTaskManager;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProgressForwarder implements com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener {
        private final com.google.android.exoplayer2.offline.Downloader.ProgressListener progessListener;

        public ProgressForwarder(com.google.android.exoplayer2.offline.Downloader.ProgressListener r1) {
                r0 = this;
                r0.<init>()
                r0.progessListener = r1
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener
        public void onProgress(long r7, long r9, long r11) {
                r6 = this;
                r11 = -1
                int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r11 == 0) goto L15
                r11 = 0
                int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r11 != 0) goto Ld
                goto L15
            Ld:
                float r11 = (float) r9
                r12 = 1120403456(0x42c80000, float:100.0)
                float r11 = r11 * r12
                float r12 = (float) r7
                float r11 = r11 / r12
            L13:
                r5 = r11
                goto L18
            L15:
                r11 = -1082130432(0xffffffffbf800000, float:-1.0)
                goto L13
            L18:
                com.google.android.exoplayer2.offline.Downloader$ProgressListener r0 = r6.progessListener
                r1 = r7
                r3 = r9
                r0.onProgress(r1, r3, r5)
                return
        }
    }

    public ProgressiveDownloader(android.net.Uri r9, java.lang.String r10, com.google.android.exoplayer2.offline.DownloaderConstructorHelper r11) {
            r8 = this;
            r8.<init>()
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            r4 = -1
            r7 = 4
            r2 = 0
            r1 = r9
            r6 = r10
            r0.<init>(r1, r2, r4, r6, r7)
            r8.dataSpec = r0
            com.google.android.exoplayer2.upstream.cache.Cache r9 = r11.getCache()
            r8.cache = r9
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r9 = r11.createCacheDataSource()
            r8.dataSource = r9
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r9 = r11.getCacheKeyFactory()
            r8.cacheKeyFactory = r9
            com.google.android.exoplayer2.util.PriorityTaskManager r9 = r11.getPriorityTaskManager()
            r8.priorityTaskManager = r9
            java.util.concurrent.atomic.AtomicBoolean r9 = new java.util.concurrent.atomic.AtomicBoolean
            r9.<init>()
            r8.isCanceled = r9
            return
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.isCanceled
            r0 = 1
            r1.set(r0)
            return
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void download(com.google.android.exoplayer2.offline.Downloader.ProgressListener r13) throws java.lang.InterruptedException, java.io.IOException {
            r12 = this;
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r12.priorityTaskManager
            r1 = -1000(0xfffffffffffffc18, float:NaN)
            r0.add(r1)
            com.google.android.exoplayer2.upstream.DataSpec r2 = r12.dataSpec     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r12.cache     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r4 = r12.cacheKeyFactory     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r5 = r12.dataSource     // Catch: java.lang.Throwable -> L2e
            r0 = 131072(0x20000, float:1.83671E-40)
            byte[] r6 = new byte[r0]     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.util.PriorityTaskManager r7 = r12.priorityTaskManager     // Catch: java.lang.Throwable -> L2e
            if (r13 != 0) goto L1a
            r13 = 0
            r9 = r13
            goto L20
        L1a:
            com.google.android.exoplayer2.offline.ProgressiveDownloader$ProgressForwarder r0 = new com.google.android.exoplayer2.offline.ProgressiveDownloader$ProgressForwarder     // Catch: java.lang.Throwable -> L2e
            r0.<init>(r13)     // Catch: java.lang.Throwable -> L2e
            r9 = r0
        L20:
            java.util.concurrent.atomic.AtomicBoolean r10 = r12.isCanceled     // Catch: java.lang.Throwable -> L2e
            r11 = 1
            r8 = -1000(0xfffffffffffffc18, float:NaN)
            com.google.android.exoplayer2.upstream.cache.CacheUtil.cache(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.util.PriorityTaskManager r12 = r12.priorityTaskManager
            r12.remove(r1)
            return
        L2e:
            r0 = move-exception
            r13 = r0
            com.google.android.exoplayer2.util.PriorityTaskManager r12 = r12.priorityTaskManager
            r12.remove(r1)
            throw r13
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void remove() {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r2.dataSpec
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r2.cache
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r2 = r2.cacheKeyFactory
            com.google.android.exoplayer2.upstream.cache.CacheUtil.remove(r0, r1, r2)
            return
    }
}
