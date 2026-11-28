package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ContainerMediaChunk extends com.google.android.exoplayer2.source.chunk.BaseMediaChunk {
    private static final com.google.android.exoplayer2.extractor.PositionHolder DUMMY_POSITION_HOLDER = null;
    private final int chunkCount;
    private final com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper extractorWrapper;
    private volatile boolean loadCanceled;
    private boolean loadCompleted;
    private long nextLoadPosition;
    private final long sampleOffsetUs;

    static {
            com.google.android.exoplayer2.extractor.PositionHolder r0 = new com.google.android.exoplayer2.extractor.PositionHolder
            r0.<init>()
            com.google.android.exoplayer2.source.chunk.ContainerMediaChunk.DUMMY_POSITION_HOLDER = r0
            return
    }

    public ContainerMediaChunk(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, com.google.android.exoplayer2.Format r3, int r4, java.lang.Object r5, long r6, long r8, long r10, long r12, long r14, int r16, long r17, com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper r19) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r12, r14)
            r1 = r16
            r0.chunkCount = r1
            r1 = r17
            r0.sampleOffsetUs = r1
            r1 = r19
            r0.extractorWrapper = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
            r1 = this;
            r0 = 1
            r1.loadCanceled = r0
            return
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    public long getNextChunkIndex() {
            r4 = this;
            long r0 = r4.chunkIndex
            int r4 = r4.chunkCount
            long r2 = (long) r4
            long r0 = r0 + r2
            return r0
    }

    public com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider getTrackOutputProvider(com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r1) {
            r0 = this;
            return r1
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    public boolean isLoadCompleted() {
            r0 = this;
            boolean r0 = r0.loadCompleted
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void load() throws java.io.IOException, java.lang.InterruptedException {
            r9 = this;
            long r0 = r9.nextLoadPosition
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L38
            com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r0 = r9.getOutput()
            long r1 = r9.sampleOffsetUs
            r0.setSampleOffsetUs(r1)
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper r3 = r9.extractorWrapper
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$TrackOutputProvider r4 = r9.getTrackOutputProvider(r0)
            long r0 = r9.clippedStartTimeUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L24
            r0 = r5
            goto L27
        L24:
            long r7 = r9.sampleOffsetUs
            long r0 = r0 - r7
        L27:
            long r7 = r9.clippedEndTimeUs
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 != 0) goto L30
        L2d:
            r7 = r5
            r5 = r0
            goto L35
        L30:
            long r5 = r9.sampleOffsetUs
            long r5 = r7 - r5
            goto L2d
        L35:
            r3.init(r4, r5, r7)
        L38:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r9.dataSpec     // Catch: java.lang.Throwable -> L7c
            long r1 = r9.nextLoadPosition     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.subrange(r1)     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r1 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.upstream.StatsDataSource r2 = r9.dataSource     // Catch: java.lang.Throwable -> L7c
            long r3 = r0.absoluteStreamPosition     // Catch: java.lang.Throwable -> L7c
            long r5 = r2.open(r0)     // Catch: java.lang.Throwable -> L7c
            r1.<init>(r2, r3, r5)     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper r0 = r9.extractorWrapper     // Catch: java.lang.Throwable -> L60
            com.google.android.exoplayer2.extractor.Extractor r0 = r0.extractor     // Catch: java.lang.Throwable -> L60
            r2 = 0
            r3 = r2
        L53:
            if (r3 != 0) goto L62
            boolean r4 = r9.loadCanceled     // Catch: java.lang.Throwable -> L60
            if (r4 != 0) goto L62
            com.google.android.exoplayer2.extractor.PositionHolder r3 = com.google.android.exoplayer2.source.chunk.ContainerMediaChunk.DUMMY_POSITION_HOLDER     // Catch: java.lang.Throwable -> L60
            int r3 = r0.read(r1, r3)     // Catch: java.lang.Throwable -> L60
            goto L53
        L60:
            r0 = move-exception
            goto L7e
        L62:
            r0 = 1
            if (r3 == r0) goto L66
            r2 = r0
        L66:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)     // Catch: java.lang.Throwable -> L60
            long r1 = r1.getPosition()     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.upstream.DataSpec r3 = r9.dataSpec     // Catch: java.lang.Throwable -> L7c
            long r3 = r3.absoluteStreamPosition     // Catch: java.lang.Throwable -> L7c
            long r1 = r1 - r3
            r9.nextLoadPosition = r1     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = r9.dataSource
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            r9.loadCompleted = r0
            return
        L7c:
            r0 = move-exception
            goto L8a
        L7e:
            long r1 = r1.getPosition()     // Catch: java.lang.Throwable -> L7c
            com.google.android.exoplayer2.upstream.DataSpec r3 = r9.dataSpec     // Catch: java.lang.Throwable -> L7c
            long r3 = r3.absoluteStreamPosition     // Catch: java.lang.Throwable -> L7c
            long r1 = r1 - r3
            r9.nextLoadPosition = r1     // Catch: java.lang.Throwable -> L7c
            throw r0     // Catch: java.lang.Throwable -> L7c
        L8a:
            com.google.android.exoplayer2.upstream.StatsDataSource r9 = r9.dataSource
            com.google.android.exoplayer2.util.Util.closeQuietly(r9)
            throw r0
    }
}
