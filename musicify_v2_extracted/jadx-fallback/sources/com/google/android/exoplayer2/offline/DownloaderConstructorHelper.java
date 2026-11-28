package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloaderConstructorHelper {
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private final com.google.android.exoplayer2.upstream.cache.CacheKeyFactory cacheKeyFactory;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory offlineCacheDataSourceFactory;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory onlineCacheDataSourceFactory;
    private final com.google.android.exoplayer2.util.PriorityTaskManager priorityTaskManager;

    public DownloaderConstructorHelper(com.google.android.exoplayer2.upstream.cache.Cache r7, com.google.android.exoplayer2.upstream.DataSource.Factory r8) {
            r6 = this;
            r4 = 0
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public DownloaderConstructorHelper(com.google.android.exoplayer2.upstream.cache.Cache r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, com.google.android.exoplayer2.upstream.DataSource.Factory r10, com.google.android.exoplayer2.upstream.DataSink.Factory r11, com.google.android.exoplayer2.util.PriorityTaskManager r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public DownloaderConstructorHelper(com.google.android.exoplayer2.upstream.cache.Cache r9, com.google.android.exoplayer2.upstream.DataSource.Factory r10, com.google.android.exoplayer2.upstream.DataSource.Factory r11, com.google.android.exoplayer2.upstream.DataSink.Factory r12, com.google.android.exoplayer2.util.PriorityTaskManager r13, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r14) {
            r8 = this;
            r8.<init>()
            if (r13 == 0) goto Le
            com.google.android.exoplayer2.upstream.PriorityDataSourceFactory r0 = new com.google.android.exoplayer2.upstream.PriorityDataSourceFactory
            r2 = -1000(0xfffffffffffffc18, float:NaN)
            r0.<init>(r10, r13, r2)
            r2 = r0
            goto Lf
        Le:
            r2 = r10
        Lf:
            if (r11 == 0) goto L13
            r3 = r11
            goto L19
        L13:
            com.google.android.exoplayer2.upstream.FileDataSource$Factory r0 = new com.google.android.exoplayer2.upstream.FileDataSource$Factory
            r0.<init>()
            r3 = r0
        L19:
            if (r12 != 0) goto L25
            com.google.android.exoplayer2.upstream.cache.CacheDataSinkFactory r0 = new com.google.android.exoplayer2.upstream.cache.CacheDataSinkFactory
            r4 = 5242880(0x500000, double:2.590327E-317)
            r0.<init>(r9, r4)
            r4 = r0
            goto L26
        L25:
            r4 = r12
        L26:
            com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory r0 = new com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory
            r5 = 1
            r6 = 0
            r1 = r9
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.onlineCacheDataSourceFactory = r0
            com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory r0 = new com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource$Factory r2 = com.google.android.exoplayer2.upstream.DummyDataSource.FACTORY
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.offlineCacheDataSourceFactory = r0
            r8.cache = r9
            r8.priorityTaskManager = r13
            r8.cacheKeyFactory = r7
            return
    }

    public com.google.android.exoplayer2.upstream.cache.CacheDataSource createCacheDataSource() {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory r0 = r0.onlineCacheDataSourceFactory
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r0 = r0.createDataSource()
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.CacheDataSource createOfflineCacheDataSource() {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory r0 = r0.offlineCacheDataSourceFactory
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r0 = r0.createDataSource()
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.Cache getCache() {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.Cache r0 = r0.cache
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.CacheKeyFactory getCacheKeyFactory() {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r0 = r0.cacheKeyFactory
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r0 = com.google.android.exoplayer2.upstream.cache.CacheUtil.DEFAULT_CACHE_KEY_FACTORY
            return r0
    }

    public com.google.android.exoplayer2.util.PriorityTaskManager getPriorityTaskManager() {
            r0 = this;
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r0.priorityTaskManager
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = new com.google.android.exoplayer2.util.PriorityTaskManager
            r0.<init>()
            return r0
    }
}
