package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SingleSampleMediaChunk extends com.google.android.exoplayer2.source.chunk.BaseMediaChunk {
    private boolean loadCompleted;
    private long nextLoadPosition;
    private final com.google.android.exoplayer2.Format sampleFormat;
    private final int trackType;

    public SingleSampleMediaChunk(com.google.android.exoplayer2.upstream.DataSource r17, com.google.android.exoplayer2.upstream.DataSpec r18, com.google.android.exoplayer2.Format r19, int r20, java.lang.Object r21, long r22, long r24, long r26, int r28, com.google.android.exoplayer2.Format r29) {
            r16 = this;
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r8 = r24
            r14 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r12, r14)
            r1 = r28
            r0.trackType = r1
            r1 = r29
            r0.sampleFormat = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    public boolean isLoadCompleted() {
            r0 = this;
            boolean r0 = r0.loadCompleted
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r0 = r10.getOutput()
            r1 = 0
            r0.setSampleOffsetUs(r1)
            int r1 = r10.trackType
            r2 = 0
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r0.track(r2, r1)
            com.google.android.exoplayer2.Format r0 = r10.sampleFormat
            r3.format(r0)
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec     // Catch: java.lang.Throwable -> L2e
            long r4 = r10.nextLoadPosition     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.subrange(r4)     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = r10.dataSource     // Catch: java.lang.Throwable -> L2e
            long r0 = r1.open(r0)     // Catch: java.lang.Throwable -> L2e
            r4 = -1
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 == 0) goto L2c
            long r4 = r10.nextLoadPosition     // Catch: java.lang.Throwable -> L2e
            long r0 = r0 + r4
        L2c:
            r8 = r0
            goto L30
        L2e:
            r0 = move-exception
            goto L5e
        L30:
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r4 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.StatsDataSource r5 = r10.dataSource     // Catch: java.lang.Throwable -> L2e
            long r6 = r10.nextLoadPosition     // Catch: java.lang.Throwable -> L2e
            r4.<init>(r5, r6, r8)     // Catch: java.lang.Throwable -> L2e
        L39:
            r0 = -1
            r1 = 1
            if (r2 == r0) goto L4b
            long r5 = r10.nextLoadPosition     // Catch: java.lang.Throwable -> L2e
            long r7 = (long) r2     // Catch: java.lang.Throwable -> L2e
            long r5 = r5 + r7
            r10.nextLoadPosition = r5     // Catch: java.lang.Throwable -> L2e
            r0 = 2147483647(0x7fffffff, float:NaN)
            int r2 = r3.sampleData(r4, r0, r1)     // Catch: java.lang.Throwable -> L2e
            goto L39
        L4b:
            long r4 = r10.nextLoadPosition     // Catch: java.lang.Throwable -> L2e
            int r7 = (int) r4     // Catch: java.lang.Throwable -> L2e
            long r4 = r10.startTimeUs     // Catch: java.lang.Throwable -> L2e
            r8 = 0
            r9 = 0
            r6 = 1
            r3.sampleMetadata(r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = r10.dataSource
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            r10.loadCompleted = r1
            return
        L5e:
            com.google.android.exoplayer2.upstream.StatsDataSource r10 = r10.dataSource
            com.google.android.exoplayer2.util.Util.closeQuietly(r10)
            throw r0
    }
}
