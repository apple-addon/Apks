package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaChunkListIterator extends com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator {
    private final java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> chunks;
    private final boolean reverseOrder;

    public MediaChunkListIterator(java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r5, boolean r6) {
            r4 = this;
            int r0 = r5.size()
            int r0 = r0 + (-1)
            long r0 = (long) r0
            r2 = 0
            r4.<init>(r2, r0)
            r4.chunks = r5
            r4.reverseOrder = r6
            return
    }

    private com.google.android.exoplayer2.source.chunk.MediaChunk getCurrentChunk() {
            r2 = this;
            long r0 = r2.getCurrentIndex()
            int r0 = (int) r0
            boolean r1 = r2.reverseOrder
            if (r1 == 0) goto L13
            java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r1 = r2.chunks
            int r1 = r1.size()
            int r1 = r1 + (-1)
            int r0 = r1 - r0
        L13:
            java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r2 = r2.chunks
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.source.chunk.MediaChunk r2 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r2
            return r2
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
    public long getChunkEndTimeUs() {
            r2 = this;
            com.google.android.exoplayer2.source.chunk.MediaChunk r2 = r2.getCurrentChunk()
            long r0 = r2.endTimeUs
            return r0
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
    public long getChunkStartTimeUs() {
            r2 = this;
            com.google.android.exoplayer2.source.chunk.MediaChunk r2 = r2.getCurrentChunk()
            long r0 = r2.startTimeUs
            return r0
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
    public com.google.android.exoplayer2.upstream.DataSpec getDataSpec() {
            r0 = this;
            com.google.android.exoplayer2.source.chunk.MediaChunk r0 = r0.getCurrentChunk()
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            return r0
    }
}
