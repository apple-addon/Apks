package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.source.chunk.ChunkSource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ChunkSampleStream<T extends com.google.android.exoplayer2.source.chunk.ChunkSource> implements com.google.android.exoplayer2.source.SampleStream, com.google.android.exoplayer2.source.SequenceableLoader, com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.source.chunk.Chunk>, com.google.android.exoplayer2.upstream.Loader.ReleaseCallback {
    private static final java.lang.String TAG = "ChunkSampleStream";
    private final com.google.android.exoplayer2.source.SequenceableLoader.Callback<com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T>> callback;
    private final com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput chunkOutput;
    private final T chunkSource;
    long decodeOnlyUntilPositionUs;
    private final com.google.android.exoplayer2.source.SampleQueue[] embeddedSampleQueues;
    private final com.google.android.exoplayer2.Format[] embeddedTrackFormats;
    private final int[] embeddedTrackTypes;
    private final boolean[] embeddedTracksSelected;
    private final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    private long lastSeekPositionUs;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private final com.google.android.exoplayer2.upstream.Loader loader;
    boolean loadingFinished;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> mediaChunks;
    private final com.google.android.exoplayer2.source.chunk.ChunkHolder nextChunkHolder;
    private int nextNotifyPrimaryFormatMediaChunkIndex;
    private long pendingResetPositionUs;
    private com.google.android.exoplayer2.Format primaryDownstreamTrackFormat;
    private final com.google.android.exoplayer2.source.SampleQueue primarySampleQueue;
    public final int primaryTrackType;
    private final java.util.List<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> readOnlyMediaChunks;
    private com.google.android.exoplayer2.source.chunk.ChunkSampleStream.ReleaseCallback<T> releaseCallback;

    /* JADX INFO: compiled from: MusicApp */
    public final class EmbeddedSampleStream implements com.google.android.exoplayer2.source.SampleStream {
        private final int index;
        private boolean notifiedDownstreamFormat;
        public final com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T> parent;
        private final com.google.android.exoplayer2.source.SampleQueue sampleQueue;
        final /* synthetic */ com.google.android.exoplayer2.source.chunk.ChunkSampleStream this$0;

        public EmbeddedSampleStream(com.google.android.exoplayer2.source.chunk.ChunkSampleStream r1, com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T> r2, com.google.android.exoplayer2.source.SampleQueue r3, int r4) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.parent = r2
                r0.sampleQueue = r3
                r0.index = r4
                return
        }

        private void maybeNotifyDownstreamFormat() {
                r8 = this;
                boolean r0 = r8.notifiedDownstreamFormat
                if (r0 != 0) goto L2c
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r8.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = com.google.android.exoplayer2.source.chunk.ChunkSampleStream.access$400(r0)
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r8.this$0
                int[] r0 = com.google.android.exoplayer2.source.chunk.ChunkSampleStream.access$100(r0)
                int r2 = r8.index
                r2 = r0[r2]
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r8.this$0
                com.google.android.exoplayer2.Format[] r0 = com.google.android.exoplayer2.source.chunk.ChunkSampleStream.access$200(r0)
                int r3 = r8.index
                r3 = r0[r3]
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r8.this$0
                long r6 = com.google.android.exoplayer2.source.chunk.ChunkSampleStream.access$300(r0)
                r4 = 0
                r5 = 0
                r1.downstreamFormatChanged(r2, r3, r4, r5, r6)
                r0 = 1
                r8.notifiedDownstreamFormat = r0
            L2c:
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int getTrack() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
                r1 = this;
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r1.this$0
                boolean r0 = r0.isPendingReset()
                if (r0 != 0) goto L16
                com.google.android.exoplayer2.source.SampleQueue r0 = r1.sampleQueue
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r1 = r1.this$0
                boolean r1 = r1.loadingFinished
                boolean r1 = r0.isReady(r1)
                if (r1 == 0) goto L16
                r1 = 1
                return r1
            L16:
                r1 = 0
                return r1
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws java.io.IOException {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(com.google.android.exoplayer2.FormatHolder r8, com.google.android.exoplayer2.decoder.DecoderInputBuffer r9, boolean r10) {
                r7 = this;
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r7.this$0
                boolean r0 = r0.isPendingReset()
                if (r0 == 0) goto La
                r7 = -3
                return r7
            La:
                r7.maybeNotifyDownstreamFormat()
                com.google.android.exoplayer2.source.SampleQueue r0 = r7.sampleQueue
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r7 = r7.this$0
                boolean r4 = r7.loadingFinished
                long r5 = r7.decodeOnlyUntilPositionUs
                r1 = r8
                r2 = r9
                r3 = r10
                int r7 = r0.read(r1, r2, r3, r4, r5)
                return r7
        }

        public void release() {
                r2 = this;
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r2.this$0
                boolean[] r0 = com.google.android.exoplayer2.source.chunk.ChunkSampleStream.access$000(r0)
                int r1 = r2.index
                boolean r0 = r0[r1]
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r2.this$0
                boolean[] r0 = com.google.android.exoplayer2.source.chunk.ChunkSampleStream.access$000(r0)
                int r2 = r2.index
                r1 = 0
                r0[r2] = r1
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long r3) {
                r2 = this;
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r2.this$0
                boolean r0 = r0.isPendingReset()
                if (r0 == 0) goto La
                r2 = 0
                return r2
            La:
                r2.maybeNotifyDownstreamFormat()
                com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0 = r2.this$0
                boolean r0 = r0.loadingFinished
                if (r0 == 0) goto L24
                com.google.android.exoplayer2.source.SampleQueue r0 = r2.sampleQueue
                long r0 = r0.getLargestQueuedTimestampUs()
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 <= 0) goto L24
                com.google.android.exoplayer2.source.SampleQueue r2 = r2.sampleQueue
                int r2 = r2.advanceToEnd()
                return r2
            L24:
                com.google.android.exoplayer2.source.SampleQueue r2 = r2.sampleQueue
                int r2 = r2.advanceTo(r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ReleaseCallback<T extends com.google.android.exoplayer2.source.chunk.ChunkSource> {
        void onSampleStreamReleased(com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T> r1);
    }

    public ChunkSampleStream(int r1, int[] r2, com.google.android.exoplayer2.Format[] r3, T r4, com.google.android.exoplayer2.source.SequenceableLoader.Callback<com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T>> r5, com.google.android.exoplayer2.upstream.Allocator r6, long r7, com.google.android.exoplayer2.drm.DrmSessionManager<?> r9, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r10, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r11) {
            r0 = this;
            r0.<init>()
            r0.primaryTrackType = r1
            r0.embeddedTrackTypes = r2
            r0.embeddedTrackFormats = r3
            r0.chunkSource = r4
            r0.callback = r5
            r0.eventDispatcher = r11
            r0.loadErrorHandlingPolicy = r10
            com.google.android.exoplayer2.upstream.Loader r3 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r4 = "Loader:ChunkSampleStream"
            r3.<init>(r4)
            r0.loader = r3
            com.google.android.exoplayer2.source.chunk.ChunkHolder r3 = new com.google.android.exoplayer2.source.chunk.ChunkHolder
            r3.<init>()
            r0.nextChunkHolder = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.mediaChunks = r3
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            r0.readOnlyMediaChunks = r3
            r3 = 0
            if (r2 != 0) goto L33
            r4 = r3
            goto L34
        L33:
            int r4 = r2.length
        L34:
            com.google.android.exoplayer2.source.SampleQueue[] r5 = new com.google.android.exoplayer2.source.SampleQueue[r4]
            r0.embeddedSampleQueues = r5
            boolean[] r5 = new boolean[r4]
            r0.embeddedTracksSelected = r5
            int r5 = r4 + 1
            int[] r10 = new int[r5]
            com.google.android.exoplayer2.source.SampleQueue[] r5 = new com.google.android.exoplayer2.source.SampleQueue[r5]
            com.google.android.exoplayer2.source.SampleQueue r11 = new com.google.android.exoplayer2.source.SampleQueue
            r11.<init>(r6, r9)
            r0.primarySampleQueue = r11
            r10[r3] = r1
            r5[r3] = r11
        L4d:
            if (r3 >= r4) goto L66
            com.google.android.exoplayer2.source.SampleQueue r1 = new com.google.android.exoplayer2.source.SampleQueue
            com.google.android.exoplayer2.drm.DrmSessionManager r9 = com.google.android.exoplayer2.drm.DrmSessionManager.getDummyDrmSessionManager()
            r1.<init>(r6, r9)
            com.google.android.exoplayer2.source.SampleQueue[] r9 = r0.embeddedSampleQueues
            r9[r3] = r1
            int r9 = r3 + 1
            r5[r9] = r1
            r1 = r2[r3]
            r10[r9] = r1
            r3 = r9
            goto L4d
        L66:
            com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r1 = new com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput
            r1.<init>(r10, r5)
            r0.chunkOutput = r1
            r0.pendingResetPositionUs = r7
            r0.lastSeekPositionUs = r7
            return
    }

    public static /* synthetic */ boolean[] access$000(com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0) {
            boolean[] r0 = r0.embeddedTracksSelected
            return r0
    }

    public static /* synthetic */ int[] access$100(com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0) {
            int[] r0 = r0.embeddedTrackTypes
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.Format[] access$200(com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0) {
            com.google.android.exoplayer2.Format[] r0 = r0.embeddedTrackFormats
            return r0
    }

    public static /* synthetic */ long access$300(com.google.android.exoplayer2.source.chunk.ChunkSampleStream r2) {
            long r0 = r2.lastSeekPositionUs
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher access$400(com.google.android.exoplayer2.source.chunk.ChunkSampleStream r0) {
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
            return r0
    }

    private void discardDownstreamMediaChunks(int r3) {
            r2 = this;
            r0 = 0
            int r3 = r2.primarySampleIndexToMediaChunkIndex(r3, r0)
            int r1 = r2.nextNotifyPrimaryFormatMediaChunkIndex
            int r3 = java.lang.Math.min(r3, r1)
            if (r3 <= 0) goto L17
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r1 = r2.mediaChunks
            com.google.android.exoplayer2.util.Util.removeRange(r1, r0, r3)
            int r0 = r2.nextNotifyPrimaryFormatMediaChunkIndex
            int r0 = r0 - r3
            r2.nextNotifyPrimaryFormatMediaChunkIndex = r0
        L17:
            return
    }

    private com.google.android.exoplayer2.source.chunk.BaseMediaChunk discardUpstreamMediaChunksFromIndex(int r4) {
            r3 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r0 = r3.mediaChunks
            java.lang.Object r0 = r0.get(r4)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r0 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r0
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r1 = r3.mediaChunks
            int r2 = r1.size()
            com.google.android.exoplayer2.util.Util.removeRange(r1, r4, r2)
            int r4 = r3.nextNotifyPrimaryFormatMediaChunkIndex
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r1 = r3.mediaChunks
            int r1 = r1.size()
            int r4 = java.lang.Math.max(r4, r1)
            r3.nextNotifyPrimaryFormatMediaChunkIndex = r4
            com.google.android.exoplayer2.source.SampleQueue r4 = r3.primarySampleQueue
            r1 = 0
            int r2 = r0.getFirstSampleIndex(r1)
            r4.discardUpstreamSamples(r2)
        L29:
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r3.embeddedSampleQueues
            int r2 = r4.length
            if (r1 >= r2) goto L3a
            r4 = r4[r1]
            int r1 = r1 + 1
            int r2 = r0.getFirstSampleIndex(r1)
            r4.discardUpstreamSamples(r2)
            goto L29
        L3a:
            return r0
    }

    private com.google.android.exoplayer2.source.chunk.BaseMediaChunk getLastMediaChunk() {
            r1 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r1 = r1.mediaChunks
            r0 = 1
            java.lang.Object r1 = J3.C1330c.b(r0, r1)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r1 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r1
            return r1
    }

    private boolean haveReadFromMediaChunk(int r6) {
            r5 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r0 = r5.mediaChunks
            java.lang.Object r6 = r0.get(r6)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r6 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r6
            com.google.android.exoplayer2.source.SampleQueue r0 = r5.primarySampleQueue
            int r0 = r0.getReadIndex()
            r1 = 0
            int r2 = r6.getFirstSampleIndex(r1)
            r3 = 1
            if (r0 <= r2) goto L17
            return r3
        L17:
            r0 = r1
        L18:
            com.google.android.exoplayer2.source.SampleQueue[] r2 = r5.embeddedSampleQueues
            int r4 = r2.length
            if (r0 >= r4) goto L2c
            r2 = r2[r0]
            int r2 = r2.getReadIndex()
            int r0 = r0 + 1
            int r4 = r6.getFirstSampleIndex(r0)
            if (r2 <= r4) goto L18
            return r3
        L2c:
            return r1
    }

    private boolean isMediaChunk(com.google.android.exoplayer2.source.chunk.Chunk r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.google.android.exoplayer2.source.chunk.BaseMediaChunk
            return r0
    }

    private void maybeNotifyPrimaryTrackFormatChanged() {
            r3 = this;
            com.google.android.exoplayer2.source.SampleQueue r0 = r3.primarySampleQueue
            int r0 = r0.getReadIndex()
            int r1 = r3.nextNotifyPrimaryFormatMediaChunkIndex
            int r1 = r1 + (-1)
            int r0 = r3.primarySampleIndexToMediaChunkIndex(r0, r1)
        Le:
            int r1 = r3.nextNotifyPrimaryFormatMediaChunkIndex
            if (r1 > r0) goto L1a
            int r2 = r1 + 1
            r3.nextNotifyPrimaryFormatMediaChunkIndex = r2
            r3.maybeNotifyPrimaryTrackFormatChanged(r1)
            goto Le
        L1a:
            return
    }

    private void maybeNotifyPrimaryTrackFormatChanged(int r8) {
            r7 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r0 = r7.mediaChunks
            java.lang.Object r8 = r0.get(r8)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r8 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r8
            com.google.android.exoplayer2.Format r2 = r8.trackFormat
            com.google.android.exoplayer2.Format r0 = r7.primaryDownstreamTrackFormat
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1f
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r7.eventDispatcher
            int r1 = r7.primaryTrackType
            int r3 = r8.trackSelectionReason
            java.lang.Object r4 = r8.trackSelectionData
            long r5 = r8.startTimeUs
            r0.downstreamFormatChanged(r1, r2, r3, r4, r5)
        L1f:
            r7.primaryDownstreamTrackFormat = r2
            return
    }

    private int primarySampleIndexToMediaChunkIndex(int r3, int r4) {
            r2 = this;
        L0:
            int r4 = r4 + 1
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r0 = r2.mediaChunks
            int r0 = r0.size()
            if (r4 >= r0) goto L1c
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r0 = r2.mediaChunks
            java.lang.Object r0 = r0.get(r4)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r0 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r0
            r1 = 0
            int r0 = r0.getFirstSampleIndex(r1)
            if (r0 <= r3) goto L0
            int r4 = r4 + (-1)
            return r4
        L1c:
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r2 = r2.mediaChunks
            int r2 = r2.size()
            int r2 = r2 + (-1)
            return r2
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r20) {
            r19 = this;
            r0 = r19
            boolean r1 = r0.loadingFinished
            r2 = 0
            if (r1 != 0) goto La6
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.isLoading()
            if (r1 != 0) goto La6
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.hasFatalError()
            if (r1 == 0) goto L19
            goto La6
        L19:
            boolean r1 = r0.isPendingReset()
            if (r1 == 0) goto L26
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            long r4 = r0.pendingResetPositionUs
        L23:
            r11 = r3
            r9 = r4
            goto L2f
        L26:
            java.util.List<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r3 = r0.readOnlyMediaChunks
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r4 = r0.getLastMediaChunk()
            long r4 = r4.endTimeUs
            goto L23
        L2f:
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r6 = r0.chunkSource
            com.google.android.exoplayer2.source.chunk.ChunkHolder r12 = r0.nextChunkHolder
            r7 = r20
            r6.getNextChunk(r7, r9, r11, r12)
            com.google.android.exoplayer2.source.chunk.ChunkHolder r3 = r0.nextChunkHolder
            boolean r4 = r3.endOfStream
            com.google.android.exoplayer2.source.chunk.Chunk r5 = r3.chunk
            r3.clear()
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = 1
            if (r4 == 0) goto L4e
            r0.pendingResetPositionUs = r6
            r0.loadingFinished = r3
            return r3
        L4e:
            if (r5 != 0) goto L51
            return r2
        L51:
            boolean r2 = r0.isMediaChunk(r5)
            if (r2 == 0) goto L75
            r2 = r5
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r2 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r2
            if (r1 == 0) goto L6a
            long r8 = r2.startTimeUs
            long r10 = r0.pendingResetPositionUs
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r1 != 0) goto L66
            r10 = 0
        L66:
            r0.decodeOnlyUntilPositionUs = r10
            r0.pendingResetPositionUs = r6
        L6a:
            com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r1 = r0.chunkOutput
            r2.init(r1)
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r1 = r0.mediaChunks
            r1.add(r2)
            goto L81
        L75:
            boolean r1 = r5 instanceof com.google.android.exoplayer2.source.chunk.InitializationChunk
            if (r1 == 0) goto L81
            r1 = r5
            com.google.android.exoplayer2.source.chunk.InitializationChunk r1 = (com.google.android.exoplayer2.source.chunk.InitializationChunk) r1
            com.google.android.exoplayer2.source.chunk.BaseMediaChunkOutput r2 = r0.chunkOutput
            r1.init(r2)
        L81:
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2 = r0.loadErrorHandlingPolicy
            int r4 = r5.type
            int r2 = r2.getMinimumLoadableRetryCount(r4)
            long r17 = r1.startLoading(r5, r0, r2)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r6 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r7 = r5.dataSpec
            int r8 = r5.type
            int r9 = r0.primaryTrackType
            com.google.android.exoplayer2.Format r10 = r5.trackFormat
            int r11 = r5.trackSelectionReason
            java.lang.Object r12 = r5.trackSelectionData
            long r13 = r5.startTimeUs
            long r0 = r5.endTimeUs
            r15 = r0
            r6.loadStarted(r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r3
        La6:
            return r2
    }

    public void discardBuffer(long r5, boolean r7) {
            r4 = this;
            boolean r0 = r4.isPendingReset()
            if (r0 == 0) goto L7
            return
        L7:
            com.google.android.exoplayer2.source.SampleQueue r0 = r4.primarySampleQueue
            int r0 = r0.getFirstIndex()
            com.google.android.exoplayer2.source.SampleQueue r1 = r4.primarySampleQueue
            r2 = 1
            r1.discardTo(r5, r7, r2)
            com.google.android.exoplayer2.source.SampleQueue r5 = r4.primarySampleQueue
            int r5 = r5.getFirstIndex()
            if (r5 <= r0) goto L33
            com.google.android.exoplayer2.source.SampleQueue r6 = r4.primarySampleQueue
            long r0 = r6.getFirstTimestampUs()
            r6 = 0
        L22:
            com.google.android.exoplayer2.source.SampleQueue[] r2 = r4.embeddedSampleQueues
            int r3 = r2.length
            if (r6 >= r3) goto L33
            r2 = r2[r6]
            boolean[] r3 = r4.embeddedTracksSelected
            boolean r3 = r3[r6]
            r2.discardTo(r0, r7, r3)
            int r6 = r6 + 1
            goto L22
        L33:
            r4.discardDownstreamMediaChunks(r5)
            return
    }

    public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
            r0 = this;
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r0 = r0.chunkSource
            long r0 = r0.getAdjustedSeekPositionUs(r1, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r4 = this;
            boolean r0 = r4.loadingFinished
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r4.isPendingReset()
            if (r0 == 0) goto L10
            long r0 = r4.pendingResetPositionUs
            return r0
        L10:
            long r0 = r4.lastSeekPositionUs
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r2 = r4.getLastMediaChunk()
            boolean r3 = r2.isLoadCompleted()
            if (r3 == 0) goto L1d
            goto L31
        L1d:
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r2 = r4.mediaChunks
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L30
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r2 = r4.mediaChunks
            r3 = 2
            java.lang.Object r2 = J3.C1330c.b(r3, r2)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r2 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r2
            goto L31
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L39
            long r2 = r2.endTimeUs
            long r0 = java.lang.Math.max(r0, r2)
        L39:
            com.google.android.exoplayer2.source.SampleQueue r4 = r4.primarySampleQueue
            long r2 = r4.getLargestQueuedTimestampUs()
            long r0 = java.lang.Math.max(r0, r2)
            return r0
    }

    public T getChunkSource() {
            r0 = this;
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r0 = r0.chunkSource
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            boolean r0 = r2.isPendingReset()
            if (r0 == 0) goto L9
            long r0 = r2.pendingResetPositionUs
            return r0
        L9:
            boolean r0 = r2.loadingFinished
            if (r0 == 0) goto L10
            r0 = -9223372036854775808
            return r0
        L10:
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r2 = r2.getLastMediaChunk()
            long r0 = r2.endTimeUs
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int getTrack() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r0.loader
            boolean r0 = r0.isLoading()
            return r0
    }

    public boolean isPendingReset() {
            r4 = this;
            long r0 = r4.pendingResetPositionUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            r4 = 1
            return r4
        Ld:
            r4 = 0
            return r4
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
            r1 = this;
            boolean r0 = r1.isPendingReset()
            if (r0 != 0) goto L12
            com.google.android.exoplayer2.source.SampleQueue r0 = r1.primarySampleQueue
            boolean r1 = r1.loadingFinished
            boolean r1 = r0.isReady(r1)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r1.loader
            r0.maybeThrowError()
            com.google.android.exoplayer2.source.SampleQueue r0 = r1.primarySampleQueue
            r0.maybeThrowError()
            com.google.android.exoplayer2.upstream.Loader r0 = r1.loader
            boolean r0 = r0.isLoading()
            if (r0 != 0) goto L17
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r1 = r1.chunkSource
            r1.maybeThrowError()
        L17:
            return
    }

    public void onLoadCanceled(com.google.android.exoplayer2.source.chunk.Chunk r21, long r22, long r24, boolean r26) {
            r20 = this;
            r0 = r20
            r1 = r21
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r0.eventDispatcher
            r3 = r2
            com.google.android.exoplayer2.upstream.DataSpec r2 = r1.dataSpec
            r4 = r3
            android.net.Uri r3 = r1.getUri()
            r5 = r4
            java.util.Map r4 = r1.getResponseHeaders()
            r6 = r5
            int r5 = r1.type
            r7 = r6
            int r6 = r0.primaryTrackType
            r8 = r7
            com.google.android.exoplayer2.Format r7 = r1.trackFormat
            r9 = r8
            int r8 = r1.trackSelectionReason
            r10 = r9
            java.lang.Object r9 = r1.trackSelectionData
            r12 = r10
            long r10 = r1.startTimeUs
            r14 = r12
            long r12 = r1.endTimeUs
            long r18 = r1.bytesLoaded()
            r16 = r24
            r1 = r14
            r14 = r22
            r1.loadCanceled(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)
            if (r26 != 0) goto L4e
            com.google.android.exoplayer2.source.SampleQueue r1 = r0.primarySampleQueue
            r1.reset()
            com.google.android.exoplayer2.source.SampleQueue[] r1 = r0.embeddedSampleQueues
            int r2 = r1.length
            r3 = 0
        L3f:
            if (r3 >= r2) goto L49
            r4 = r1[r3]
            r4.reset()
            int r3 = r3 + 1
            goto L3f
        L49:
            com.google.android.exoplayer2.source.SequenceableLoader$Callback<com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T extends com.google.android.exoplayer2.source.chunk.ChunkSource>> r1 = r0.callback
            r1.onContinueLoadingRequested(r0)
        L4e:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            com.google.android.exoplayer2.source.chunk.Chunk r1 = (com.google.android.exoplayer2.source.chunk.Chunk) r1
            r0.onLoadCanceled(r1, r2, r4, r6)
            return
    }

    public void onLoadCompleted(com.google.android.exoplayer2.source.chunk.Chunk r23, long r24, long r26) {
            r22 = this;
            r0 = r22
            r1 = r23
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r2 = r0.chunkSource
            r2.onChunkLoadCompleted(r1)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r4 = r1.dataSpec
            android.net.Uri r5 = r1.getUri()
            java.util.Map r6 = r1.getResponseHeaders()
            int r7 = r1.type
            int r8 = r0.primaryTrackType
            com.google.android.exoplayer2.Format r9 = r1.trackFormat
            int r10 = r1.trackSelectionReason
            java.lang.Object r11 = r1.trackSelectionData
            long r12 = r1.startTimeUs
            long r14 = r1.endTimeUs
            long r20 = r1.bytesLoaded()
            r16 = r24
            r18 = r26
            r3.loadCompleted(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20)
            com.google.android.exoplayer2.source.SequenceableLoader$Callback<com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T extends com.google.android.exoplayer2.source.chunk.ChunkSource>> r1 = r0.callback
            r1.onContinueLoadingRequested(r0)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCompleted(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4) {
            r0 = this;
            com.google.android.exoplayer2.source.chunk.Chunk r1 = (com.google.android.exoplayer2.source.chunk.Chunk) r1
            r0.onLoadCompleted(r1, r2, r4)
            return
    }

    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.source.chunk.Chunk r27, long r28, long r30, java.io.IOException r32, int r33) {
            r26 = this;
            r0 = r26
            r2 = r27
            long r18 = r2.bytesLoaded()
            boolean r7 = r26.isMediaChunk(r27)
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r1 = r0.mediaChunks
            int r1 = r1.size()
            r8 = 1
            int r9 = r1 + (-1)
            r3 = 0
            int r1 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
            r10 = 0
            if (r1 == 0) goto L27
            if (r7 == 0) goto L27
            boolean r1 = r0.haveReadFromMediaChunk(r9)
            if (r1 != 0) goto L25
            goto L27
        L25:
            r3 = r10
            goto L28
        L27:
            r3 = r8
        L28:
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L43
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = r0.loadErrorHandlingPolicy
            int r4 = r2.type
            r22 = r30
            r24 = r32
            r25 = r33
            r20 = r1
            r21 = r4
            long r4 = r20.getBlacklistDurationMsFor(r21, r22, r24, r25)
            r5 = r4
            goto L44
        L43:
            r5 = r11
        L44:
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r1 = r0.chunkSource
            r4 = r32
            boolean r1 = r1.onChunkLoadError(r2, r3, r4, r5)
            if (r1 == 0) goto L73
            if (r3 == 0) goto L6c
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            if (r7 == 0) goto L74
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r3 = r0.discardUpstreamMediaChunksFromIndex(r9)
            if (r3 != r2) goto L5b
            goto L5c
        L5b:
            r8 = r10
        L5c:
            com.google.android.exoplayer2.util.Assertions.checkState(r8)
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r3 = r0.mediaChunks
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L74
            long r3 = r0.lastSeekPositionUs
            r0.pendingResetPositionUs = r3
            goto L74
        L6c:
            java.lang.String r1 = "ChunkSampleStream"
            java.lang.String r3 = "Ignoring attempt to cancel non-cancelable load."
            com.google.android.exoplayer2.util.Log.w(r1, r3)
        L73:
            r1 = 0
        L74:
            if (r1 != 0) goto L93
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = r0.loadErrorHandlingPolicy
            int r3 = r2.type
            r22 = r30
            r24 = r32
            r25 = r33
            r20 = r1
            r21 = r3
            long r3 = r20.getRetryDelayMsFor(r21, r22, r24, r25)
            int r1 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r1 == 0) goto L91
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.createRetryAction(r10, r3)
            goto L93
        L91:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL
        L93:
            r22 = r1
            boolean r23 = r22.isRetry()
            r21 = r23 ^ 1
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r3 = r2.dataSpec
            r4 = r3
            android.net.Uri r3 = r2.getUri()
            r5 = r4
            java.util.Map r4 = r2.getResponseHeaders()
            r6 = r5
            int r5 = r2.type
            r7 = r6
            int r6 = r0.primaryTrackType
            r8 = r7
            com.google.android.exoplayer2.Format r7 = r2.trackFormat
            r9 = r8
            int r8 = r2.trackSelectionReason
            r10 = r9
            java.lang.Object r9 = r2.trackSelectionData
            r12 = r10
            long r10 = r2.startTimeUs
            long r13 = r2.endTimeUs
            r16 = r30
            r20 = r32
            r2 = r12
            r12 = r13
            r14 = r28
            r1.loadError(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18, r20, r21)
            if (r23 != 0) goto Lcf
            com.google.android.exoplayer2.source.SequenceableLoader$Callback<com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T extends com.google.android.exoplayer2.source.chunk.ChunkSource>> r1 = r0.callback
            r1.onContinueLoadingRequested(r0)
        Lcf:
            return r22
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, java.io.IOException r6, int r7) {
            r0 = this;
            com.google.android.exoplayer2.source.chunk.Chunk r1 = (com.google.android.exoplayer2.source.chunk.Chunk) r1
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = r0.onLoadError(r1, r2, r4, r6, r7)
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
            r4 = this;
            com.google.android.exoplayer2.source.SampleQueue r0 = r4.primarySampleQueue
            r0.release()
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r4.embeddedSampleQueues
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L13
            r3 = r0[r2]
            r3.release()
            int r2 = r2 + 1
            goto L9
        L13:
            com.google.android.exoplayer2.source.chunk.ChunkSampleStream$ReleaseCallback<T extends com.google.android.exoplayer2.source.chunk.ChunkSource> r0 = r4.releaseCallback
            if (r0 == 0) goto L1a
            r0.onSampleStreamReleased(r4)
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int readData(com.google.android.exoplayer2.FormatHolder r8, com.google.android.exoplayer2.decoder.DecoderInputBuffer r9, boolean r10) {
            r7 = this;
            boolean r0 = r7.isPendingReset()
            if (r0 == 0) goto L8
            r7 = -3
            return r7
        L8:
            r7.maybeNotifyPrimaryTrackFormatChanged()
            com.google.android.exoplayer2.source.SampleQueue r0 = r7.primarySampleQueue
            boolean r4 = r7.loadingFinished
            long r5 = r7.decodeOnlyUntilPositionUs
            r1 = r8
            r2 = r9
            r3 = r10
            int r7 = r0.read(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r7) {
            r6 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r6.loader
            boolean r0 = r0.isLoading()
            if (r0 != 0) goto L5a
            com.google.android.exoplayer2.upstream.Loader r0 = r6.loader
            boolean r0 = r0.hasFatalError()
            if (r0 != 0) goto L5a
            boolean r0 = r6.isPendingReset()
            if (r0 == 0) goto L17
            goto L5a
        L17:
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r0 = r6.mediaChunks
            int r0 = r0.size()
            T extends com.google.android.exoplayer2.source.chunk.ChunkSource r1 = r6.chunkSource
            java.util.List<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r2 = r6.readOnlyMediaChunks
            int r7 = r1.getPreferredQueueSize(r7, r2)
            if (r0 > r7) goto L28
            goto L5a
        L28:
            if (r7 >= r0) goto L34
            boolean r8 = r6.haveReadFromMediaChunk(r7)
            if (r8 != 0) goto L31
            goto L35
        L31:
            int r7 = r7 + 1
            goto L28
        L34:
            r7 = r0
        L35:
            if (r7 != r0) goto L38
            goto L5a
        L38:
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r8 = r6.getLastMediaChunk()
            long r4 = r8.endTimeUs
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r7 = r6.discardUpstreamMediaChunksFromIndex(r7)
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r8 = r6.mediaChunks
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L4e
            long r0 = r6.lastSeekPositionUs
            r6.pendingResetPositionUs = r0
        L4e:
            r8 = 0
            r6.loadingFinished = r8
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r6.eventDispatcher
            int r1 = r6.primaryTrackType
            long r2 = r7.startTimeUs
            r0.upstreamDiscarded(r1, r2, r4)
        L5a:
            return
    }

    public void release() {
            r1 = this;
            r0 = 0
            r1.release(r0)
            return
    }

    public void release(com.google.android.exoplayer2.source.chunk.ChunkSampleStream.ReleaseCallback<T> r4) {
            r3 = this;
            r3.releaseCallback = r4
            com.google.android.exoplayer2.source.SampleQueue r4 = r3.primarySampleQueue
            r4.preRelease()
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r3.embeddedSampleQueues
            int r0 = r4.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L15
            r2 = r4[r1]
            r2.preRelease()
            int r1 = r1 + 1
            goto Lb
        L15:
            com.google.android.exoplayer2.upstream.Loader r4 = r3.loader
            r4.release(r3)
            return
    }

    public void seekToUs(long r9) {
            r8 = this;
            r8.lastSeekPositionUs = r9
            boolean r0 = r8.isPendingReset()
            if (r0 == 0) goto Lb
            r8.pendingResetPositionUs = r9
            return
        Lb:
            r0 = 0
            r1 = r0
        Ld:
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r2 = r8.mediaChunks
            int r2 = r2.size()
            if (r1 >= r2) goto L35
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r2 = r8.mediaChunks
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.source.chunk.BaseMediaChunk r2 = (com.google.android.exoplayer2.source.chunk.BaseMediaChunk) r2
            long r3 = r2.startTimeUs
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L2f
            long r4 = r2.clippedStartTimeUs
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L2f
            goto L36
        L2f:
            if (r3 <= 0) goto L32
            goto L35
        L32:
            int r1 = r1 + 1
            goto Ld
        L35:
            r2 = 0
        L36:
            r1 = 1
            if (r2 == 0) goto L48
            com.google.android.exoplayer2.source.SampleQueue r3 = r8.primarySampleQueue
            int r2 = r2.getFirstSampleIndex(r0)
            boolean r2 = r3.seekTo(r2)
            r3 = 0
            r8.decodeOnlyUntilPositionUs = r3
            goto L5d
        L48:
            com.google.android.exoplayer2.source.SampleQueue r2 = r8.primarySampleQueue
            long r3 = r8.getNextLoadPositionUs()
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 >= 0) goto L54
            r3 = r1
            goto L55
        L54:
            r3 = r0
        L55:
            boolean r2 = r2.seekTo(r9, r3)
            long r3 = r8.lastSeekPositionUs
            r8.decodeOnlyUntilPositionUs = r3
        L5d:
            if (r2 == 0) goto L78
            com.google.android.exoplayer2.source.SampleQueue r2 = r8.primarySampleQueue
            int r2 = r2.getReadIndex()
            int r2 = r8.primarySampleIndexToMediaChunkIndex(r2, r0)
            r8.nextNotifyPrimaryFormatMediaChunkIndex = r2
            com.google.android.exoplayer2.source.SampleQueue[] r8 = r8.embeddedSampleQueues
            int r2 = r8.length
        L6e:
            if (r0 >= r2) goto La8
            r3 = r8[r0]
            r3.seekTo(r9, r1)
            int r0 = r0 + 1
            goto L6e
        L78:
            r8.pendingResetPositionUs = r9
            r8.loadingFinished = r0
            java.util.ArrayList<com.google.android.exoplayer2.source.chunk.BaseMediaChunk> r9 = r8.mediaChunks
            r9.clear()
            r8.nextNotifyPrimaryFormatMediaChunkIndex = r0
            com.google.android.exoplayer2.upstream.Loader r9 = r8.loader
            boolean r9 = r9.isLoading()
            if (r9 == 0) goto L91
            com.google.android.exoplayer2.upstream.Loader r8 = r8.loader
            r8.cancelLoading()
            return
        L91:
            com.google.android.exoplayer2.upstream.Loader r9 = r8.loader
            r9.clearFatalError()
            com.google.android.exoplayer2.source.SampleQueue r9 = r8.primarySampleQueue
            r9.reset()
            com.google.android.exoplayer2.source.SampleQueue[] r8 = r8.embeddedSampleQueues
            int r9 = r8.length
        L9e:
            if (r0 >= r9) goto La8
            r10 = r8[r0]
            r10.reset()
            int r0 = r0 + 1
            goto L9e
        La8:
            return
    }

    public com.google.android.exoplayer2.source.chunk.ChunkSampleStream<T>.EmbeddedSampleStream selectEmbeddedTrack(long r3, int r5) {
            r2 = this;
            r0 = 0
        L1:
            com.google.android.exoplayer2.source.SampleQueue[] r1 = r2.embeddedSampleQueues
            int r1 = r1.length
            if (r0 >= r1) goto L2d
            int[] r1 = r2.embeddedTrackTypes
            r1 = r1[r0]
            if (r1 != r5) goto L2a
            boolean[] r5 = r2.embeddedTracksSelected
            boolean r5 = r5[r0]
            r1 = 1
            r5 = r5 ^ r1
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            boolean[] r5 = r2.embeddedTracksSelected
            r5[r0] = r1
            com.google.android.exoplayer2.source.SampleQueue[] r5 = r2.embeddedSampleQueues
            r5 = r5[r0]
            r5.seekTo(r3, r1)
            com.google.android.exoplayer2.source.chunk.ChunkSampleStream$EmbeddedSampleStream r3 = new com.google.android.exoplayer2.source.chunk.ChunkSampleStream$EmbeddedSampleStream
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r2.embeddedSampleQueues
            r4 = r4[r0]
            r3.<init>(r2, r2, r4, r0)
            return r3
        L2a:
            int r0 = r0 + 1
            goto L1
        L2d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long r3) {
            r2 = this;
            boolean r0 = r2.isPendingReset()
            if (r0 == 0) goto L8
            r2 = 0
            return r2
        L8:
            boolean r0 = r2.loadingFinished
            if (r0 == 0) goto L1d
            com.google.android.exoplayer2.source.SampleQueue r0 = r2.primarySampleQueue
            long r0 = r0.getLargestQueuedTimestampUs()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1d
            com.google.android.exoplayer2.source.SampleQueue r3 = r2.primarySampleQueue
            int r3 = r3.advanceToEnd()
            goto L23
        L1d:
            com.google.android.exoplayer2.source.SampleQueue r0 = r2.primarySampleQueue
            int r3 = r0.advanceTo(r3)
        L23:
            r2.maybeNotifyPrimaryTrackFormatChanged()
            return r3
    }
}
