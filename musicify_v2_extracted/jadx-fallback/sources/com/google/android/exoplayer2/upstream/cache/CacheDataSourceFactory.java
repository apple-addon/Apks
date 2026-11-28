package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheDataSourceFactory implements com.google.android.exoplayer2.upstream.DataSource.Factory {
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private final com.google.android.exoplayer2.upstream.cache.CacheKeyFactory cacheKeyFactory;
    private final com.google.android.exoplayer2.upstream.DataSource.Factory cacheReadDataSourceFactory;
    private final com.google.android.exoplayer2.upstream.DataSink.Factory cacheWriteDataSinkFactory;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSource.EventListener eventListener;
    private final int flags;
    private final com.google.android.exoplayer2.upstream.DataSource.Factory upstreamFactory;

    public CacheDataSourceFactory(com.google.android.exoplayer2.upstream.cache.Cache r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CacheDataSourceFactory(com.google.android.exoplayer2.upstream.cache.Cache r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, int r10) {
            r7 = this;
            com.google.android.exoplayer2.upstream.FileDataSource$Factory r3 = new com.google.android.exoplayer2.upstream.FileDataSource$Factory
            r3.<init>()
            com.google.android.exoplayer2.upstream.cache.CacheDataSinkFactory r4 = new com.google.android.exoplayer2.upstream.cache.CacheDataSinkFactory
            r0 = 5242880(0x500000, double:2.590327E-317)
            r4.<init>(r8, r0)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public CacheDataSourceFactory(com.google.android.exoplayer2.upstream.cache.Cache r9, com.google.android.exoplayer2.upstream.DataSource.Factory r10, com.google.android.exoplayer2.upstream.DataSource.Factory r11, com.google.android.exoplayer2.upstream.DataSink.Factory r12, int r13, com.google.android.exoplayer2.upstream.cache.CacheDataSource.EventListener r14) {
            r8 = this;
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public CacheDataSourceFactory(com.google.android.exoplayer2.upstream.cache.Cache r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.upstream.DataSink.Factory r4, int r5, com.google.android.exoplayer2.upstream.cache.CacheDataSource.EventListener r6, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r7) {
            r0 = this;
            r0.<init>()
            r0.cache = r1
            r0.upstreamFactory = r2
            r0.cacheReadDataSourceFactory = r3
            r0.cacheWriteDataSinkFactory = r4
            r0.flags = r5
            r0.eventListener = r6
            r0.cacheKeyFactory = r7
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.DataSource createDataSource() {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r0 = r0.createDataSource()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public com.google.android.exoplayer2.upstream.cache.CacheDataSource createDataSource() {
            r8 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r0 = new com.google.android.exoplayer2.upstream.cache.CacheDataSource
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r8.cache
            com.google.android.exoplayer2.upstream.DataSource$Factory r2 = r8.upstreamFactory
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.createDataSource()
            com.google.android.exoplayer2.upstream.DataSource$Factory r3 = r8.cacheReadDataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource r3 = r3.createDataSource()
            com.google.android.exoplayer2.upstream.DataSink$Factory r4 = r8.cacheWriteDataSinkFactory
            if (r4 != 0) goto L16
            r4 = 0
            goto L1a
        L16:
            com.google.android.exoplayer2.upstream.DataSink r4 = r4.createDataSink()
        L1a:
            int r5 = r8.flags
            com.google.android.exoplayer2.upstream.cache.CacheDataSource$EventListener r6 = r8.eventListener
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r7 = r8.cacheKeyFactory
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
