package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseMediaChunk extends com.google.android.exoplayer2.source.chunk.MediaChunk {
    public final long clippedEndTimeUs;
    public final long clippedStartTimeUs;
    private int[] firstSampleIndices;
    private com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput output;

    public BaseMediaChunk(com.google.android.exoplayer2.upstream.DataSource r13, com.google.android.exoplayer2.upstream.DataSpec r14, com.google.android.exoplayer2.Format r15, int r16, java.lang.Object r17, long r18, long r20, long r22, long r24, long r26) {
            r12 = this;
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r8 = r20
            r10 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10)
            r13 = r22
            r12.clippedStartTimeUs = r13
            r13 = r24
            r12.clippedEndTimeUs = r13
            return
    }

    public final int getFirstSampleIndex(int r1) {
            r0 = this;
            int[] r0 = r0.firstSampleIndices
            r0 = r0[r1]
            return r0
    }

    public final com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput getOutput() {
            r0 = this;
            com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r0 = r0.output
            return r0
    }

    public void init(com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r1) {
            r0 = this;
            r0.output = r1
            int[] r1 = r1.getWriteIndices()
            r0.firstSampleIndices = r1
            return
    }
}
