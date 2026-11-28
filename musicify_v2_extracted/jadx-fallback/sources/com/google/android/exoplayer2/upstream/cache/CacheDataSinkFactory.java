package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheDataSinkFactory implements com.google.android.exoplayer2.upstream.DataSink.Factory {
    private final int bufferSize;
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private final long fragmentSize;

    public CacheDataSinkFactory(com.google.android.exoplayer2.upstream.cache.Cache r2, long r3) {
            r1 = this;
            r0 = 20480(0x5000, float:2.8699E-41)
            r1.<init>(r2, r3, r0)
            return
    }

    public CacheDataSinkFactory(com.google.android.exoplayer2.upstream.cache.Cache r1, long r2, int r4) {
            r0 = this;
            r0.<init>()
            r0.cache = r1
            r0.fragmentSize = r2
            r0.bufferSize = r4
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink.Factory
    public com.google.android.exoplayer2.upstream.DataSink createDataSink() {
            r4 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSink r0 = new com.google.android.exoplayer2.upstream.cache.CacheDataSink
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.cache
            long r2 = r4.fragmentSize
            int r4 = r4.bufferSize
            r0.<init>(r1, r2, r4)
            return r0
    }
}
