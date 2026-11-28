package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class InitializationChunk extends com.google.android.exoplayer2.source.chunk.Chunk {
    private static final com.google.android.exoplayer2.extractor.PositionHolder DUMMY_POSITION_HOLDER = null;
    private final com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper extractorWrapper;
    private volatile boolean loadCanceled;
    private long nextLoadPosition;
    private com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider trackOutputProvider;

    static {
            com.google.android.exoplayer2.extractor.PositionHolder r0 = new com.google.android.exoplayer2.extractor.PositionHolder
            r0.<init>()
            com.google.android.exoplayer2.source.chunk.InitializationChunk.DUMMY_POSITION_HOLDER = r0
            return
    }

    public InitializationChunk(com.google.android.exoplayer2.upstream.DataSource r12, com.google.android.exoplayer2.upstream.DataSpec r13, com.google.android.exoplayer2.Format r14, int r15, java.lang.Object r16, com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper r17) {
            r11 = this;
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = 2
            r0 = r11
            r1 = r12
            r2 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
            r12 = r17
            r11.extractorWrapper = r12
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
            r1 = this;
            r0 = 1
            r1.loadCanceled = r0
            return
    }

    public void init(com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider r1) {
            r0 = this;
            r0.trackOutputProvider = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            long r0 = r7.nextLoadPosition
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L19
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper r1 = r7.extractorWrapper
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$TrackOutputProvider r2 = r7.trackOutputProvider
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.init(r2, r3, r5)
        L19:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r7.dataSpec     // Catch: java.lang.Throwable -> L5b
            long r1 = r7.nextLoadPosition     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.subrange(r1)     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r1 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.upstream.StatsDataSource r2 = r7.dataSource     // Catch: java.lang.Throwable -> L5b
            long r3 = r0.absoluteStreamPosition     // Catch: java.lang.Throwable -> L5b
            long r5 = r2.open(r0)     // Catch: java.lang.Throwable -> L5b
            r1.<init>(r2, r3, r5)     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper r0 = r7.extractorWrapper     // Catch: java.lang.Throwable -> L41
            com.google.android.exoplayer2.extractor.Extractor r0 = r0.extractor     // Catch: java.lang.Throwable -> L41
            r2 = 0
            r3 = r2
        L34:
            if (r3 != 0) goto L43
            boolean r4 = r7.loadCanceled     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L43
            com.google.android.exoplayer2.extractor.PositionHolder r3 = com.google.android.exoplayer2.source.chunk.InitializationChunk.DUMMY_POSITION_HOLDER     // Catch: java.lang.Throwable -> L41
            int r3 = r0.read(r1, r3)     // Catch: java.lang.Throwable -> L41
            goto L34
        L41:
            r0 = move-exception
            goto L5d
        L43:
            r0 = 1
            if (r3 == r0) goto L47
            r2 = r0
        L47:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)     // Catch: java.lang.Throwable -> L41
            long r0 = r1.getPosition()     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.upstream.DataSpec r2 = r7.dataSpec     // Catch: java.lang.Throwable -> L5b
            long r2 = r2.absoluteStreamPosition     // Catch: java.lang.Throwable -> L5b
            long r0 = r0 - r2
            r7.nextLoadPosition = r0     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.upstream.StatsDataSource r7 = r7.dataSource
            com.google.android.exoplayer2.util.Util.closeQuietly(r7)
            return
        L5b:
            r0 = move-exception
            goto L69
        L5d:
            long r1 = r1.getPosition()     // Catch: java.lang.Throwable -> L5b
            com.google.android.exoplayer2.upstream.DataSpec r3 = r7.dataSpec     // Catch: java.lang.Throwable -> L5b
            long r3 = r3.absoluteStreamPosition     // Catch: java.lang.Throwable -> L5b
            long r1 = r1 - r3
            r7.nextLoadPosition = r1     // Catch: java.lang.Throwable -> L5b
            throw r0     // Catch: java.lang.Throwable -> L5b
        L69:
            com.google.android.exoplayer2.upstream.StatsDataSource r7 = r7.dataSource
            com.google.android.exoplayer2.util.Util.closeQuietly(r7)
            throw r0
    }
}
