package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class HlsSampleStreamWrapper implements com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.source.chunk.Chunk>, com.google.android.exoplayer2.upstream.Loader.ReleaseCallback, com.google.android.exoplayer2.source.SequenceableLoader, com.google.android.exoplayer2.extractor.ExtractorOutput, com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener {
    private static final java.util.Set<java.lang.Integer> MAPPABLE_TYPES = null;
    private static final int SAMPLE_PROTECTION_FMP4 = 7;
    private static final int SAMPLE_PROTECTION_TS = 5;
    public static final int SAMPLE_QUEUE_INDEX_NO_MAPPING_FATAL = -2;
    public static final int SAMPLE_QUEUE_INDEX_NO_MAPPING_NON_FATAL = -3;
    public static final int SAMPLE_QUEUE_INDEX_PENDING = -1;
    private static final java.lang.String TAG = "HlsSampleStreamWrapper";
    private final com.google.android.exoplayer2.upstream.Allocator allocator;
    private final com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback callback;
    private final com.google.android.exoplayer2.source.hls.HlsChunkSource chunkSource;
    private int chunkUid;
    private com.google.android.exoplayer2.Format downstreamTrackFormat;
    private com.google.android.exoplayer2.drm.DrmInitData drmInitData;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
    private com.google.android.exoplayer2.extractor.TrackOutput emsgUnwrappingTrackOutput;
    private int enabledTrackGroupCount;
    private final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    private final android.os.Handler handler;
    private boolean haveAudioVideoSampleQueues;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsSampleStream> hlsSampleStreams;
    private long lastSeekPositionUs;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private final com.google.android.exoplayer2.upstream.Loader loader;
    private boolean loadingFinished;
    private final java.lang.Runnable maybeFinishPrepareRunnable;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> mediaChunks;
    private final int metadataType;
    private final com.google.android.exoplayer2.Format muxedAudioFormat;
    private final com.google.android.exoplayer2.source.hls.HlsChunkSource.HlsChunkHolder nextChunkHolder;
    private final java.lang.Runnable onTracksEndedRunnable;
    private java.util.Set<com.google.android.exoplayer2.source.TrackGroup> optionalTrackGroups;
    private final java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> overridingDrmInitData;
    private long pendingResetPositionUs;
    private boolean pendingResetUpstreamFormats;
    private boolean prepared;
    private int primarySampleQueueIndex;
    private int primarySampleQueueType;
    private int primaryTrackGroupIndex;
    private final java.util.List<com.google.android.exoplayer2.source.hls.HlsMediaChunk> readOnlyMediaChunks;
    private boolean released;
    private com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager sampleAESKeyManager;
    private long sampleOffsetUs;
    private android.util.SparseIntArray sampleQueueIndicesByType;
    private boolean[] sampleQueueIsAudioVideoFlags;
    private java.util.Set<java.lang.Integer> sampleQueueMappingDoneByType;
    private int[] sampleQueueTrackIds;
    private com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.FormatAdjustingSampleQueue[] sampleQueues;
    private boolean sampleQueuesBuilt;
    private boolean[] sampleQueuesEnabledStates;
    private boolean seenFirstTrackSelection;
    private int[] trackGroupToSampleQueueIndex;
    private com.google.android.exoplayer2.source.TrackGroupArray trackGroups;
    private final int trackType;
    private boolean tracksEnded;
    private com.google.android.exoplayer2.Format upstreamTrackFormat;

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback extends com.google.android.exoplayer2.source.SequenceableLoader.Callback<com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper> {
        void onPlaylistRefreshRequired(android.net.Uri r1);

        void onPrepared();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class EmsgUnwrappingTrackOutput implements com.google.android.exoplayer2.extractor.TrackOutput {
        private static final com.google.android.exoplayer2.Format EMSG_FORMAT = null;
        private static final com.google.android.exoplayer2.Format ID3_FORMAT = null;
        private static final java.lang.String TAG = "EmsgUnwrappingTrackOutput";
        private byte[] buffer;
        private int bufferPosition;
        private final com.google.android.exoplayer2.extractor.TrackOutput delegate;
        private final com.google.android.exoplayer2.Format delegateFormat;
        private final com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder emsgDecoder;
        private com.google.android.exoplayer2.Format format;

        static {
                r0 = 0
                java.lang.String r1 = "application/id3"
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createSampleFormat(r0, r1, r2)
                com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.EmsgUnwrappingTrackOutput.ID3_FORMAT = r1
                java.lang.String r1 = "application/x-emsg"
                com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createSampleFormat(r0, r1, r2)
                com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.EmsgUnwrappingTrackOutput.EMSG_FORMAT = r0
                return
        }

        public EmsgUnwrappingTrackOutput(com.google.android.exoplayer2.extractor.TrackOutput r2, int r3) {
                r1 = this;
                r1.<init>()
                com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder r0 = new com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder
                r0.<init>()
                r1.emsgDecoder = r0
                r1.delegate = r2
                r2 = 1
                if (r3 == r2) goto L23
                r2 = 3
                if (r3 != r2) goto L17
                com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.EmsgUnwrappingTrackOutput.EMSG_FORMAT
                r1.delegateFormat = r2
                goto L27
            L17:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Unknown metadataType: "
                java.lang.String r2 = F9.c.a(r3, r2)
                r1.<init>(r2)
                throw r1
            L23:
                com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.EmsgUnwrappingTrackOutput.ID3_FORMAT
                r1.delegateFormat = r2
            L27:
                r2 = 0
                byte[] r3 = new byte[r2]
                r1.buffer = r3
                r1.bufferPosition = r2
                return
        }

        private boolean emsgContainsExpectedWrappedFormat(com.google.android.exoplayer2.metadata.emsg.EventMessage r1) {
                r0 = this;
                com.google.android.exoplayer2.Format r1 = r1.getWrappedMetadataFormat()
                if (r1 == 0) goto L14
                com.google.android.exoplayer2.Format r0 = r0.delegateFormat
                java.lang.String r0 = r0.sampleMimeType
                java.lang.String r1 = r1.sampleMimeType
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r1)
                if (r0 == 0) goto L14
                r0 = 1
                return r0
            L14:
                r0 = 0
                return r0
        }

        private void ensureBufferCapacity(int r3) {
                r2 = this;
                byte[] r0 = r2.buffer
                int r1 = r0.length
                if (r1 >= r3) goto Le
                int r1 = r3 / 2
                int r1 = r1 + r3
                byte[] r3 = java.util.Arrays.copyOf(r0, r1)
                r2.buffer = r3
            Le:
                return
        }

        private com.google.android.exoplayer2.util.ParsableByteArray getSampleAndTrimBuffer(int r4, int r5) {
                r3 = this;
                int r0 = r3.bufferPosition
                int r0 = r0 - r5
                int r4 = r0 - r4
                byte[] r1 = r3.buffer
                byte[] r4 = java.util.Arrays.copyOfRange(r1, r4, r0)
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                r1.<init>(r4)
                byte[] r4 = r3.buffer
                r2 = 0
                java.lang.System.arraycopy(r4, r0, r4, r2, r5)
                r3.bufferPosition = r5
                return r1
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void format(com.google.android.exoplayer2.Format r1) {
                r0 = this;
                r0.format = r1
                com.google.android.exoplayer2.extractor.TrackOutput r1 = r0.delegate
                com.google.android.exoplayer2.Format r0 = r0.delegateFormat
                r1.format(r0)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public int sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r3, int r4, boolean r5) throws java.io.IOException, java.lang.InterruptedException {
                r2 = this;
                int r0 = r2.bufferPosition
                int r0 = r0 + r4
                r2.ensureBufferCapacity(r0)
                byte[] r0 = r2.buffer
                int r1 = r2.bufferPosition
                int r3 = r3.read(r0, r1, r4)
                r4 = -1
                if (r3 != r4) goto L1a
                if (r5 == 0) goto L14
                return r4
            L14:
                java.io.EOFException r2 = new java.io.EOFException
                r2.<init>()
                throw r2
            L1a:
                int r4 = r2.bufferPosition
                int r4 = r4 + r3
                r2.bufferPosition = r4
                return r3
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleData(com.google.android.exoplayer2.util.ParsableByteArray r3, int r4) {
                r2 = this;
                int r0 = r2.bufferPosition
                int r0 = r0 + r4
                r2.ensureBufferCapacity(r0)
                byte[] r0 = r2.buffer
                int r1 = r2.bufferPosition
                r3.readBytes(r0, r1, r4)
                int r3 = r2.bufferPosition
                int r3 = r3 + r4
                r2.bufferPosition = r3
                return
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleMetadata(long r8, int r10, int r11, int r12, com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r13) {
                r7 = this;
                com.google.android.exoplayer2.Format r0 = r7.format
                com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.util.ParsableByteArray r11 = r7.getSampleAndTrimBuffer(r11, r12)
                com.google.android.exoplayer2.Format r0 = r7.format
                java.lang.String r0 = r0.sampleMimeType
                com.google.android.exoplayer2.Format r1 = r7.delegateFormat
                java.lang.String r1 = r1.sampleMimeType
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r1)
                if (r0 == 0) goto L18
                goto L64
            L18:
                com.google.android.exoplayer2.Format r0 = r7.format
                java.lang.String r0 = r0.sampleMimeType
                java.lang.String r1 = "application/x-emsg"
                boolean r0 = r1.equals(r0)
                java.lang.String r1 = "EmsgUnwrappingTrackOutput"
                if (r0 == 0) goto L77
                com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder r0 = r7.emsgDecoder
                com.google.android.exoplayer2.metadata.emsg.EventMessage r11 = r0.decode(r11)
                boolean r0 = r7.emsgContainsExpectedWrappedFormat(r11)
                if (r0 != 0) goto L54
                com.google.android.exoplayer2.Format r7 = r7.delegateFormat
                java.lang.String r7 = r7.sampleMimeType
                com.google.android.exoplayer2.Format r8 = r11.getWrappedMetadataFormat()
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                java.lang.String r10 = "Ignoring EMSG. Expected it to contain wrapped "
                r9.<init>(r10)
                r9.append(r7)
                java.lang.String r7 = " but actual wrapped format: "
                r9.append(r7)
                r9.append(r8)
                java.lang.String r7 = r9.toString()
                com.google.android.exoplayer2.util.Log.w(r1, r7)
                return
            L54:
                com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
                byte[] r11 = r11.getWrappedMetadataBytes()
                java.lang.Object r11 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r11)
                byte[] r11 = (byte[]) r11
                r0.<init>(r11)
                r11 = r0
            L64:
                int r4 = r11.bytesLeft()
                com.google.android.exoplayer2.extractor.TrackOutput r0 = r7.delegate
                r0.sampleData(r11, r4)
                com.google.android.exoplayer2.extractor.TrackOutput r0 = r7.delegate
                r1 = r8
                r3 = r10
                r5 = r12
                r6 = r13
                r0.sampleMetadata(r1, r3, r4, r5, r6)
                return
            L77:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                java.lang.String r9 = "Ignoring sample for unsupported format: "
                r8.<init>(r9)
                com.google.android.exoplayer2.Format r7 = r7.format
                java.lang.String r7 = r7.sampleMimeType
                r8.append(r7)
                java.lang.String r7 = r8.toString()
                com.google.android.exoplayer2.util.Log.w(r1, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class FormatAdjustingSampleQueue extends com.google.android.exoplayer2.source.SampleQueue {
        private com.google.android.exoplayer2.drm.DrmInitData drmInitData;
        private final java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> overridingDrmInitData;

        public FormatAdjustingSampleQueue(com.google.android.exoplayer2.upstream.Allocator r1, com.google.android.exoplayer2.drm.DrmSessionManager<?> r2, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.overridingDrmInitData = r3
                return
        }

        private com.google.android.exoplayer2.metadata.Metadata getAdjustedMetadata(com.google.android.exoplayer2.metadata.Metadata r7) {
                r6 = this;
                r6 = 0
                if (r7 != 0) goto L4
                return r6
            L4:
                int r0 = r7.length()
                r1 = 0
                r2 = r1
            La:
                r3 = -1
                if (r2 >= r0) goto L25
                com.google.android.exoplayer2.metadata.Metadata$Entry r4 = r7.get(r2)
                boolean r5 = r4 instanceof com.google.android.exoplayer2.metadata.id3.PrivFrame
                if (r5 == 0) goto L22
                com.google.android.exoplayer2.metadata.id3.PrivFrame r4 = (com.google.android.exoplayer2.metadata.id3.PrivFrame) r4
                java.lang.String r5 = "com.apple.streaming.transportStreamTimestamp"
                java.lang.String r4 = r4.owner
                boolean r4 = r5.equals(r4)
                if (r4 == 0) goto L22
                goto L26
            L22:
                int r2 = r2 + 1
                goto La
            L25:
                r2 = r3
            L26:
                if (r2 != r3) goto L29
                return r7
            L29:
                r3 = 1
                if (r0 != r3) goto L2d
                return r6
            L2d:
                int r6 = r0 + (-1)
                com.google.android.exoplayer2.metadata.Metadata$Entry[] r6 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r6]
            L31:
                if (r1 >= r0) goto L44
                if (r1 == r2) goto L41
                if (r1 >= r2) goto L39
                r3 = r1
                goto L3b
            L39:
                int r3 = r1 + (-1)
            L3b:
                com.google.android.exoplayer2.metadata.Metadata$Entry r4 = r7.get(r1)
                r6[r3] = r4
            L41:
                int r1 = r1 + 1
                goto L31
            L44:
                com.google.android.exoplayer2.metadata.Metadata r7 = new com.google.android.exoplayer2.metadata.Metadata
                r7.<init>(r6)
                return r7
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue
        public com.google.android.exoplayer2.Format getAdjustedUpstreamFormat(com.google.android.exoplayer2.Format r4) {
                r3 = this;
                com.google.android.exoplayer2.drm.DrmInitData r0 = r3.drmInitData
                if (r0 == 0) goto L5
                goto L7
            L5:
                com.google.android.exoplayer2.drm.DrmInitData r0 = r4.drmInitData
            L7:
                if (r0 == 0) goto L16
                java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r1 = r3.overridingDrmInitData
                java.lang.String r2 = r0.schemeType
                java.lang.Object r1 = r1.get(r2)
                com.google.android.exoplayer2.drm.DrmInitData r1 = (com.google.android.exoplayer2.drm.DrmInitData) r1
                if (r1 == 0) goto L16
                r0 = r1
            L16:
                com.google.android.exoplayer2.metadata.Metadata r1 = r4.metadata
                com.google.android.exoplayer2.metadata.Metadata r1 = r3.getAdjustedMetadata(r1)
                com.google.android.exoplayer2.Format r4 = r4.copyWithAdjustments(r0, r1)
                com.google.android.exoplayer2.Format r3 = super.getAdjustedUpstreamFormat(r4)
                return r3
        }

        public void setDrmInitData(com.google.android.exoplayer2.drm.DrmInitData r1) {
                r0 = this;
                r0.drmInitData = r1
                r0.invalidateUpstreamFormatAdjustment()
                return
        }
    }

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2, r3}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.MAPPABLE_TYPES = r0
            return
    }

    public HlsSampleStreamWrapper(int r3, com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback r4, com.google.android.exoplayer2.source.hls.HlsChunkSource r5, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r6, com.google.android.exoplayer2.upstream.Allocator r7, long r8, com.google.android.exoplayer2.Format r10, com.google.android.exoplayer2.drm.DrmSessionManager<?> r11, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r12, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r13, int r14) {
            r2 = this;
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HlsSampleStreamWrapper() position: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            r2.trackType = r3
            r2.callback = r4
            r2.chunkSource = r5
            r2.overridingDrmInitData = r6
            r2.allocator = r7
            r2.muxedAudioFormat = r10
            r2.drmSessionManager = r11
            r2.loadErrorHandlingPolicy = r12
            r2.eventDispatcher = r13
            r2.metadataType = r14
            com.google.android.exoplayer2.upstream.Loader r3 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r4 = "Loader:HlsSampleStreamWrapper"
            r3.<init>(r4)
            r2.loader = r3
            com.google.android.exoplayer2.source.hls.HlsChunkSource$HlsChunkHolder r3 = new com.google.android.exoplayer2.source.hls.HlsChunkSource$HlsChunkHolder
            r3.<init>()
            r2.nextChunkHolder = r3
            r3 = 0
            int[] r4 = new int[r3]
            r2.sampleQueueTrackIds = r4
            java.util.HashSet r4 = new java.util.HashSet
            java.util.Set<java.lang.Integer> r5 = com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.MAPPABLE_TYPES
            int r6 = r5.size()
            r4.<init>(r6)
            r2.sampleQueueMappingDoneByType = r4
            android.util.SparseIntArray r4 = new android.util.SparseIntArray
            int r5 = r5.size()
            r4.<init>(r5)
            r2.sampleQueueIndicesByType = r4
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r4 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.FormatAdjustingSampleQueue[r3]
            r2.sampleQueues = r4
            boolean[] r4 = new boolean[r3]
            r2.sampleQueueIsAudioVideoFlags = r4
            boolean[] r3 = new boolean[r3]
            r2.sampleQueuesEnabledStates = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.mediaChunks = r3
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            r2.readOnlyMediaChunks = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.hlsSampleStreams = r3
            com.google.android.exoplayer2.source.hls.a r3 = new com.google.android.exoplayer2.source.hls.a
            r3.<init>(r2)
            r2.maybeFinishPrepareRunnable = r3
            com.google.android.exoplayer2.source.hls.b r3 = new com.google.android.exoplayer2.source.hls.b
            r3.<init>(r2)
            r2.onTracksEndedRunnable = r3
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r2.handler = r3
            r2.lastSeekPositionUs = r8
            r2.pendingResetPositionUs = r8
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager r3 = new com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager
            r3.<init>()
            r2.sampleAESKeyManager = r3
            return
    }

    public static /* synthetic */ void a(com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r0) {
            r0.onTracksEnded()
            return
    }

    private void assertIsPrepared() {
            r1 = this;
            boolean r0 = r1.prepared
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r1.trackGroups
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            java.util.Set<com.google.android.exoplayer2.source.TrackGroup> r1 = r1.optionalTrackGroups
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            return
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r0) {
            r0.maybeFinishPrepare()
            return
    }

    private void buildTracksFromSampleStreams() {
            r15 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r15.sampleQueues
            int r0 = r0.length
            r1 = 6
            r2 = -1
            r3 = 0
            r5 = r1
            r6 = r2
            r4 = r3
        L9:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L44
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r9 = r15.sampleQueues
            r9 = r9[r4]
            com.google.android.exoplayer2.Format r9 = r9.getUpstreamFormat()
            java.lang.String r9 = r9.sampleMimeType
            boolean r10 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r9)
            if (r10 == 0) goto L1e
            goto L2f
        L1e:
            boolean r7 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r9)
            if (r7 == 0) goto L26
            r7 = r8
            goto L2f
        L26:
            boolean r7 = com.google.android.exoplayer2.util.MimeTypes.isText(r9)
            if (r7 == 0) goto L2e
            r7 = 3
            goto L2f
        L2e:
            r7 = r1
        L2f:
            int r8 = getTrackTypeScore(r7)
            int r9 = getTrackTypeScore(r5)
            if (r8 <= r9) goto L3c
            r6 = r4
            r5 = r7
            goto L41
        L3c:
            if (r7 != r5) goto L41
            if (r6 == r2) goto L41
            r6 = r2
        L41:
            int r4 = r4 + 1
            goto L9
        L44:
            com.google.android.exoplayer2.source.hls.HlsChunkSource r1 = r15.chunkSource
            com.google.android.exoplayer2.source.TrackGroup r1 = r1.getTrackGroup()
            int r4 = r1.length
            r15.primaryTrackGroupIndex = r2
            int[] r2 = new int[r0]
            r15.trackGroupToSampleQueueIndex = r2
            r2 = r3
        L53:
            if (r2 >= r0) goto L5c
            int[] r9 = r15.trackGroupToSampleQueueIndex
            r9[r2] = r2
            int r2 = r2 + 1
            goto L53
        L5c:
            com.google.android.exoplayer2.source.TrackGroup[] r2 = new com.google.android.exoplayer2.source.TrackGroup[r0]
            r9 = r3
        L5f:
            if (r9 >= r0) goto Lbe
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r10 = r15.sampleQueues
            r10 = r10[r9]
            com.google.android.exoplayer2.Format r10 = r10.getUpstreamFormat()
            if (r9 != r6) goto L9e
            com.google.android.exoplayer2.Format[] r11 = new com.google.android.exoplayer2.Format[r4]
            if (r4 != r8) goto L7a
            com.google.android.exoplayer2.Format r12 = r1.getFormat(r3)
            com.google.android.exoplayer2.Format r10 = r10.copyWithManifestFormatInfo(r12)
            r11[r3] = r10
            goto L94
        L7a:
            r12 = r3
        L7b:
            if (r12 >= r4) goto L94
            com.google.android.exoplayer2.Format r13 = r1.getFormat(r12)
            com.google.android.exoplayer2.Format r13 = deriveFormat(r13, r10, r8)
            r11[r12] = r13
            com.google.android.exoplayer2.Format r14 = r1.getFormat(r12)
            com.google.android.exoplayer2.Format r13 = r15.modifyDerivedFormat(r13, r14, r12)
            r11[r12] = r13
            int r12 = r12 + 1
            goto L7b
        L94:
            com.google.android.exoplayer2.source.TrackGroup r10 = new com.google.android.exoplayer2.source.TrackGroup
            r10.<init>(r11)
            r2[r9] = r10
            r15.primaryTrackGroupIndex = r9
            goto Lbb
        L9e:
            if (r5 != r7) goto Lab
            java.lang.String r11 = r10.sampleMimeType
            boolean r11 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r11)
            if (r11 == 0) goto Lab
            com.google.android.exoplayer2.Format r11 = r15.muxedAudioFormat
            goto Lac
        Lab:
            r11 = 0
        Lac:
            com.google.android.exoplayer2.source.TrackGroup r12 = new com.google.android.exoplayer2.source.TrackGroup
            com.google.android.exoplayer2.Format r10 = deriveFormat(r11, r10, r3)
            com.google.android.exoplayer2.Format[] r10 = new com.google.android.exoplayer2.Format[]{r10}
            r12.<init>(r10)
            r2[r9] = r12
        Lbb:
            int r9 = r9 + 1
            goto L5f
        Lbe:
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r15.createTrackGroupArrayWithDrmInfo(r2)
            r15.trackGroups = r0
            java.util.Set<com.google.android.exoplayer2.source.TrackGroup> r0 = r15.optionalTrackGroups
            if (r0 != 0) goto Lc9
            r3 = r8
        Lc9:
            com.google.android.exoplayer2.util.Assertions.checkState(r3)
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            r15.optionalTrackGroups = r0
            return
    }

    private static com.google.android.exoplayer2.extractor.DummyTrackOutput createDummyTrackOutput(int r2, int r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unmapped track with id "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " of type "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            java.lang.String r3 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.w(r3, r2)
            com.google.android.exoplayer2.extractor.DummyTrackOutput r2 = new com.google.android.exoplayer2.extractor.DummyTrackOutput
            r2.<init>()
            return r2
    }

    private com.google.android.exoplayer2.source.SampleQueue createSampleQueue(int r7, int r8) {
            r6 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r6.sampleQueues
            int r0 = r0.length
            r1 = 1
            if (r8 == r1) goto Lb
            r2 = 2
            if (r8 != r2) goto La
            goto Lb
        La:
            r1 = 0
        Lb:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue r2 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue
            com.google.android.exoplayer2.upstream.Allocator r3 = r6.allocator
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r4 = r6.drmSessionManager
            java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r5 = r6.overridingDrmInitData
            r2.<init>(r3, r4, r5)
            if (r1 == 0) goto L1d
            com.google.android.exoplayer2.drm.DrmInitData r3 = r6.drmInitData
            r2.setDrmInitData(r3)
        L1d:
            long r3 = r6.sampleOffsetUs
            r2.setSampleOffsetUs(r3)
            int r3 = r6.chunkUid
            r2.sourceId(r3)
            r2.setUpstreamFormatChangeListener(r6)
            int[] r3 = r6.sampleQueueTrackIds
            int r4 = r0 + 1
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            r6.sampleQueueTrackIds = r3
            r3[r0] = r7
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r7 = r6.sampleQueues
            java.lang.Object[] r7 = com.google.android.exoplayer2.util.Util.nullSafeArrayAppend(r7, r2)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r7 = (com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.FormatAdjustingSampleQueue[]) r7
            r6.sampleQueues = r7
            boolean[] r7 = r6.sampleQueueIsAudioVideoFlags
            boolean[] r7 = java.util.Arrays.copyOf(r7, r4)
            r6.sampleQueueIsAudioVideoFlags = r7
            r7[r0] = r1
            boolean r7 = r6.haveAudioVideoSampleQueues
            r7 = r7 | r1
            r6.haveAudioVideoSampleQueues = r7
            java.util.Set<java.lang.Integer> r7 = r6.sampleQueueMappingDoneByType
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            r7.add(r1)
            android.util.SparseIntArray r7 = r6.sampleQueueIndicesByType
            r7.append(r8, r0)
            int r7 = getTrackTypeScore(r8)
            int r1 = r6.primarySampleQueueType
            int r1 = getTrackTypeScore(r1)
            if (r7 <= r1) goto L6d
            r6.primarySampleQueueIndex = r0
            r6.primarySampleQueueType = r8
        L6d:
            boolean[] r7 = r6.sampleQueuesEnabledStates
            boolean[] r7 = java.util.Arrays.copyOf(r7, r4)
            r6.sampleQueuesEnabledStates = r7
            return r2
    }

    private com.google.android.exoplayer2.source.TrackGroupArray createTrackGroupArrayWithDrmInfo(com.google.android.exoplayer2.source.TrackGroup[] r9) {
            r8 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r9.length
            if (r1 >= r2) goto L31
            r2 = r9[r1]
            int r3 = r2.length
            com.google.android.exoplayer2.Format[] r3 = new com.google.android.exoplayer2.Format[r3]
            r4 = r0
        Lc:
            int r5 = r2.length
            if (r4 >= r5) goto L27
            com.google.android.exoplayer2.Format r5 = r2.getFormat(r4)
            com.google.android.exoplayer2.drm.DrmInitData r6 = r5.drmInitData
            if (r6 == 0) goto L22
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r7 = r8.drmSessionManager
            java.lang.Class r6 = r7.getExoMediaCryptoType(r6)
            com.google.android.exoplayer2.Format r5 = r5.copyWithExoMediaCryptoType(r6)
        L22:
            r3[r4] = r5
            int r4 = r4 + 1
            goto Lc
        L27:
            com.google.android.exoplayer2.source.TrackGroup r2 = new com.google.android.exoplayer2.source.TrackGroup
            r2.<init>(r3)
            r9[r1] = r2
            int r1 = r1 + 1
            goto L2
        L31:
            com.google.android.exoplayer2.source.TrackGroupArray r8 = new com.google.android.exoplayer2.source.TrackGroupArray
            r8.<init>(r9)
            return r8
    }

    private static com.google.android.exoplayer2.Format deriveFormat(com.google.android.exoplayer2.Format r13, com.google.android.exoplayer2.Format r14, boolean r15) {
            if (r13 != 0) goto L3
            return r14
        L3:
            r0 = -1
            if (r15 == 0) goto La
            int r15 = r13.bitrate
            r7 = r15
            goto Lb
        La:
            r7 = r0
        Lb:
            int r15 = r13.channelCount
            if (r15 == r0) goto L11
        Lf:
            r10 = r15
            goto L14
        L11:
            int r15 = r14.channelCount
            goto Lf
        L14:
            java.lang.String r15 = r14.sampleMimeType
            int r15 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r15)
            java.lang.String r0 = r13.codecs
            java.lang.String r5 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r0, r15)
            java.lang.String r15 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r5)
            if (r15 != 0) goto L28
            java.lang.String r15 = r14.sampleMimeType
        L28:
            r4 = r15
            java.lang.String r2 = r13.f52480id
            java.lang.String r3 = r13.label
            com.google.android.exoplayer2.metadata.Metadata r6 = r13.metadata
            int r8 = r13.width
            int r9 = r13.height
            int r11 = r13.selectionFlags
            java.lang.String r12 = r13.language
            r1 = r14
            com.google.android.exoplayer2.Format r13 = r1.copyWithContainerInfo(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    private boolean finishedReadingChunk(com.google.android.exoplayer2.source.hls.HlsMediaChunk r6) {
            r5 = this;
            int r0 = r6.uid
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r1 = r5.sampleQueues
            int r1 = r1.length
            r2 = 0
            r3 = r2
        L7:
            if (r3 >= r1) goto L1d
            boolean[] r4 = r5.sampleQueuesEnabledStates
            boolean r4 = r4[r3]
            if (r4 == 0) goto L1a
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r4 = r5.sampleQueues
            r4 = r4[r3]
            int r4 = r4.peekSourceId()
            if (r4 != r0) goto L1a
            return r2
        L1a:
            int r3 = r3 + 1
            goto L7
        L1d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "finishedReadingChunk() chunkIndex: "
            r5.<init>(r0)
            long r0 = r6.chunkIndex
            r5.append(r0)
            java.lang.String r0 = " chunkStartTs: "
            r5.append(r0)
            long r0 = r6.startTimeUs
            r5.append(r0)
            java.lang.String r0 = " chunkEndTs: "
            r5.append(r0)
            long r0 = r6.endTimeUs
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r6, r5)
            r5 = 1
            return r5
    }

    private static boolean formatsMatch(com.google.android.exoplayer2.Format r6, com.google.android.exoplayer2.Format r7) {
            java.lang.String r0 = r6.sampleMimeType
            java.lang.String r1 = r7.sampleMimeType
            int r2 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r0)
            r3 = 3
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L15
            int r6 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r1)
            if (r2 != r6) goto L14
            return r5
        L14:
            return r4
        L15:
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r0, r1)
            if (r1 != 0) goto L1c
            return r4
        L1c:
            java.lang.String r1 = "application/cea-608"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L2e
            java.lang.String r1 = "application/cea-708"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2d
            goto L2e
        L2d:
            return r5
        L2e:
            int r6 = r6.accessibilityChannel
            int r7 = r7.accessibilityChannel
            if (r6 != r7) goto L35
            return r5
        L35:
            return r4
    }

    private com.google.android.exoplayer2.source.hls.HlsMediaChunk getLastMediaChunk() {
            r1 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r1 = r1.mediaChunks
            r0 = 1
            java.lang.Object r1 = J3.C1330c.b(r0, r1)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r1 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r1
            return r1
    }

    private com.google.android.exoplayer2.extractor.TrackOutput getMappedTrackOutput(int r4, int r5) {
            r3 = this;
            java.util.Set<java.lang.Integer> r0 = com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.MAPPABLE_TYPES
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r0 = r0.contains(r1)
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            android.util.SparseIntArray r0 = r3.sampleQueueIndicesByType
            r1 = -1
            int r0 = r0.get(r5, r1)
            if (r0 != r1) goto L18
            r3 = 0
            return r3
        L18:
            java.util.Set<java.lang.Integer> r1 = r3.sampleQueueMappingDoneByType
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            boolean r1 = r1.add(r2)
            if (r1 == 0) goto L28
            int[] r1 = r3.sampleQueueTrackIds
            r1[r0] = r4
        L28:
            int[] r1 = r3.sampleQueueTrackIds
            r1 = r1[r0]
            if (r1 != r4) goto L33
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r3 = r3.sampleQueues
            r3 = r3[r0]
            return r3
        L33:
            com.google.android.exoplayer2.extractor.DummyTrackOutput r3 = createDummyTrackOutput(r4, r5)
            return r3
    }

    private static int getTrackTypeScore(int r3) {
            r0 = 2
            r1 = 1
            if (r3 == r1) goto Ld
            r2 = 3
            if (r3 == r0) goto Lc
            if (r3 == r2) goto Lb
            r3 = 0
            return r3
        Lb:
            return r1
        Lc:
            return r2
        Ld:
            return r0
    }

    private static boolean isMediaChunk(com.google.android.exoplayer2.source.chunk.Chunk r0) {
            boolean r0 = r0 instanceof com.google.android.exoplayer2.source.hls.HlsMediaChunk
            return r0
    }

    private boolean isPendingReset() {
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

    private void mapSampleQueuesToMatchTrackGroups() {
            r6 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r6.trackGroups
            int r0 = r0.length
            int[] r1 = new int[r0]
            r6.trackGroupToSampleQueueIndex = r1
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            r1 = 0
            r2 = r1
        Le:
            if (r2 >= r0) goto L37
            r3 = r1
        L11:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r4 = r6.sampleQueues
            int r5 = r4.length
            if (r3 >= r5) goto L34
            r4 = r4[r3]
            com.google.android.exoplayer2.Format r4 = r4.getUpstreamFormat()
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r6.trackGroups
            com.google.android.exoplayer2.source.TrackGroup r5 = r5.get(r2)
            com.google.android.exoplayer2.Format r5 = r5.getFormat(r1)
            boolean r4 = formatsMatch(r4, r5)
            if (r4 == 0) goto L31
            int[] r4 = r6.trackGroupToSampleQueueIndex
            r4[r2] = r3
            goto L34
        L31:
            int r3 = r3 + 1
            goto L11
        L34:
            int r2 = r2 + 1
            goto Le
        L37:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsSampleStream> r6 = r6.hlsSampleStreams
            java.util.Iterator r6 = r6.iterator()
        L3d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r6.next()
            com.google.android.exoplayer2.source.hls.HlsSampleStream r0 = (com.google.android.exoplayer2.source.hls.HlsSampleStream) r0
            r0.bindSampleQueue()
            goto L3d
        L4d:
            return
    }

    private void maybeFinishPrepare() {
            r4 = this;
            boolean r0 = r4.released
            if (r0 != 0) goto L32
            int[] r0 = r4.trackGroupToSampleQueueIndex
            if (r0 != 0) goto L32
            boolean r0 = r4.sampleQueuesBuilt
            if (r0 != 0) goto Ld
            goto L32
        Ld:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r4.sampleQueues
            int r1 = r0.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L1f
            r3 = r0[r2]
            com.google.android.exoplayer2.Format r3 = r3.getUpstreamFormat()
            if (r3 != 0) goto L1c
            goto L32
        L1c:
            int r2 = r2 + 1
            goto L11
        L1f:
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r4.trackGroups
            if (r0 == 0) goto L27
            r4.mapSampleQueuesToMatchTrackGroups()
            return
        L27:
            r4.buildTracksFromSampleStreams()
            r4.setIsPrepared()
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r4 = r4.callback
            r4.onPrepared()
        L32:
            return
    }

    private com.google.android.exoplayer2.Format modifyDerivedFormat(com.google.android.exoplayer2.Format r2, com.google.android.exoplayer2.Format r3, int r4) {
            r1 = this;
            int r1 = r3.sampleRate
            r0 = -1
            if (r1 == r0) goto Le
            com.google.android.exoplayer2.Format r1 = r2.copyWithSampleRate(r1)
            int r2 = r3.bitDepth
            r1.bitDepth = r2
            return r1
        Le:
            java.lang.String r1 = r2.sampleMimeType
            java.lang.String r3 = "audio/ac3"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L28
            java.lang.String r3 = "audio/eac3"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L28
            java.lang.String r3 = "audio/eac3-joc"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L4a
        L28:
            int r1 = r2.sampleRate
            r3 = 48000(0xbb80, float:6.7262E-41)
            if (r1 == r3) goto L4a
            java.lang.String r1 = "modifyDerivedFormat() Forcing sample rate for variant "
            java.lang.String r3 = " to be unset. Old sample rate: "
            java.lang.StringBuilder r1 = J3.C1334e.c(r4, r1, r3)
            int r3 = r2.sampleRate
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r3, r1)
            com.google.android.exoplayer2.Format r1 = r2.copyWithSampleRate(r0)
            return r1
        L4a:
            return r2
    }

    private void onTracksEnded() {
            r1 = this;
            r0 = 1
            r1.sampleQueuesBuilt = r0
            r1.maybeFinishPrepare()
            return
    }

    private void resetSampleQueues() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "resetSampleQueues() pendingResetUpstreamFormats: "
            r0.<init>(r1)
            boolean r1 = r6.pendingResetUpstreamFormats
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r6.sampleQueues
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L1a:
            if (r3 >= r1) goto L26
            r4 = r0[r3]
            boolean r5 = r6.pendingResetUpstreamFormats
            r4.reset(r5)
            int r3 = r3 + 1
            goto L1a
        L26:
            r6.pendingResetUpstreamFormats = r2
            return
    }

    private boolean seekInsideBufferUs(long r5) {
            r4 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r4.sampleQueues
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L1f
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r3 = r4.sampleQueues
            r3 = r3[r2]
            boolean r3 = r3.seekTo(r5, r1)
            if (r3 != 0) goto L1c
            boolean[] r3 = r4.sampleQueueIsAudioVideoFlags
            boolean r3 = r3[r2]
            if (r3 != 0) goto L1b
            boolean r3 = r4.haveAudioVideoSampleQueues
            if (r3 != 0) goto L1c
        L1b:
            return r1
        L1c:
            int r2 = r2 + 1
            goto L5
        L1f:
            r4 = 1
            return r4
    }

    private void setIsPrepared() {
            r1 = this;
            r0 = 1
            r1.prepared = r0
            return
    }

    private void updateSampleStreams(com.google.android.exoplayer2.source.SampleStream[] r5) {
            r4 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsSampleStream> r0 = r4.hlsSampleStreams
            r0.clear()
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L17
            r2 = r5[r1]
            if (r2 == 0) goto L14
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsSampleStream> r3 = r4.hlsSampleStreams
            com.google.android.exoplayer2.source.hls.HlsSampleStream r2 = (com.google.android.exoplayer2.source.hls.HlsSampleStream) r2
            r3.add(r2)
        L14:
            int r1 = r1 + 1
            goto L7
        L17:
            return
    }

    public int bindSampleQueueToSampleStream(int r4) {
            r3 = this;
            r3.assertIsPrepared()
            int[] r0 = r3.trackGroupToSampleQueueIndex
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            int[] r0 = r3.trackGroupToSampleQueueIndex
            r0 = r0[r4]
            r1 = -1
            r2 = -2
            if (r0 != r1) goto L21
            java.util.Set<com.google.android.exoplayer2.source.TrackGroup> r0 = r3.optionalTrackGroups
            com.google.android.exoplayer2.source.TrackGroupArray r3 = r3.trackGroups
            com.google.android.exoplayer2.source.TrackGroup r3 = r3.get(r4)
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L20
            r3 = -3
            return r3
        L20:
            return r2
        L21:
            boolean[] r3 = r3.sampleQueuesEnabledStates
            boolean r4 = r3[r0]
            if (r4 == 0) goto L28
            return r2
        L28:
            r4 = 1
            r3[r0] = r4
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r20) {
            r19 = this;
            r0 = r19
            boolean r1 = r0.loadingFinished
            r2 = 0
            if (r1 != 0) goto Lc6
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.isLoading()
            if (r1 != 0) goto Lc6
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.hasFatalError()
            if (r1 == 0) goto L19
            goto Lc6
        L19:
            boolean r1 = r0.isPendingReset()
            if (r1 == 0) goto L26
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            long r3 = r0.pendingResetPositionUs
        L23:
            r10 = r1
            r8 = r3
            goto L3e
        L26:
            java.util.List<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r1 = r0.readOnlyMediaChunks
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r3 = r0.getLastMediaChunk()
            boolean r4 = r3.isLoadCompleted()
            if (r4 == 0) goto L35
            long r3 = r3.endTimeUs
            goto L23
        L35:
            long r4 = r0.lastSeekPositionUs
            long r6 = r3.startTimeUs
            long r3 = java.lang.Math.max(r4, r6)
            goto L23
        L3e:
            com.google.android.exoplayer2.source.hls.HlsChunkSource r5 = r0.chunkSource
            boolean r1 = r0.prepared
            r3 = 1
            if (r1 != 0) goto L4e
            boolean r1 = r10.isEmpty()
            if (r1 != 0) goto L4c
            goto L4e
        L4c:
            r11 = r2
            goto L4f
        L4e:
            r11 = r3
        L4f:
            com.google.android.exoplayer2.source.hls.HlsChunkSource$HlsChunkHolder r12 = r0.nextChunkHolder
            r6 = r20
            r5.getNextChunk(r6, r8, r10, r11, r12)
            com.google.android.exoplayer2.source.hls.HlsChunkSource$HlsChunkHolder r1 = r0.nextChunkHolder
            boolean r4 = r1.endOfStream
            com.google.android.exoplayer2.source.chunk.Chunk r5 = r1.chunk
            android.net.Uri r6 = r1.playlistUrl
            r1.clear()
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L6d
            r0.pendingResetPositionUs = r7
            r0.loadingFinished = r3
            return r3
        L6d:
            if (r5 != 0) goto L77
            if (r6 == 0) goto L76
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r0 = r0.callback
            r0.onPlaylistRefreshRequired(r6)
        L76:
            return r2
        L77:
            boolean r1 = isMediaChunk(r5)
            if (r1 == 0) goto La1
            r0.pendingResetPositionUs = r7
            r1 = r5
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r1 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r1
            int r2 = r1.encryptionMethodType
            r4 = 2
            if (r2 == r4) goto L8a
            r4 = 3
            if (r2 != r4) goto L95
        L8a:
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager r4 = r0.sampleAESKeyManager
            int r6 = r1.uid
            byte[] r7 = r1.encryptionKey
            boolean r8 = r1.persistentKey
            r4.addSampleKey(r6, r7, r2, r8)
        L95:
            r1.init(r0)
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r0.mediaChunks
            r2.add(r1)
            com.google.android.exoplayer2.Format r1 = r1.trackFormat
            r0.upstreamTrackFormat = r1
        La1:
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2 = r0.loadErrorHandlingPolicy
            int r4 = r5.type
            int r2 = r2.getMinimumLoadableRetryCount(r4)
            long r17 = r1.startLoading(r5, r0, r2)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r6 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r7 = r5.dataSpec
            int r8 = r5.type
            int r9 = r0.trackType
            com.google.android.exoplayer2.Format r10 = r5.trackFormat
            int r11 = r5.trackSelectionReason
            java.lang.Object r12 = r5.trackSelectionData
            long r13 = r5.startTimeUs
            long r0 = r5.endTimeUs
            r15 = r0
            r6.loadStarted(r7, r8, r9, r10, r11, r12, r13, r15, r17)
            return r3
        Lc6:
            return r2
    }

    public void continuePreparing() {
            r2 = this;
            boolean r0 = r2.prepared
            if (r0 != 0) goto L9
            long r0 = r2.lastSeekPositionUs
            r2.continueLoading(r0)
        L9:
            return
    }

    public void discardBuffer(long r5, boolean r7) {
            r4 = this;
            boolean r0 = r4.sampleQueuesBuilt
            if (r0 == 0) goto L1f
            boolean r0 = r4.isPendingReset()
            if (r0 == 0) goto Lb
            goto L1f
        Lb:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r4.sampleQueues
            int r0 = r0.length
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r2 = r4.sampleQueues
            r2 = r2[r1]
            boolean[] r3 = r4.sampleQueuesEnabledStates
            boolean r3 = r3[r1]
            r2.discardTo(r5, r7, r3)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
            r1 = this;
            r0 = 1
            r1.tracksEnded = r0
            android.os.Handler r0 = r1.handler
            java.lang.Runnable r1 = r1.onTracksEndedRunnable
            r0.post(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r6 = this;
            boolean r0 = r6.loadingFinished
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r6.isPendingReset()
            if (r0 == 0) goto L10
            long r0 = r6.pendingResetPositionUs
            return r0
        L10:
            long r0 = r6.lastSeekPositionUs
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = r6.getLastMediaChunk()
            boolean r3 = r2.isLoadCompleted()
            if (r3 == 0) goto L1d
            goto L31
        L1d:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r6.mediaChunks
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L30
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r6.mediaChunks
            r3 = 2
            java.lang.Object r2 = J3.C1330c.b(r3, r2)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
            goto L31
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L39
            long r2 = r2.endTimeUs
            long r0 = java.lang.Math.max(r0, r2)
        L39:
            boolean r2 = r6.sampleQueuesBuilt
            if (r2 == 0) goto L50
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r6 = r6.sampleQueues
            int r2 = r6.length
            r3 = 0
        L41:
            if (r3 >= r2) goto L50
            r4 = r6[r3]
            long r4 = r4.getLargestQueuedTimestampUs()
            long r0 = java.lang.Math.max(r0, r4)
            int r3 = r3 + 1
            goto L41
        L50:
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
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = r2.getLastMediaChunk()
            long r0 = r2.endTimeUs
            return r0
    }

    public int getPrimaryTrackGroupIndex() {
            r0 = this;
            int r0 = r0.primaryTrackGroupIndex
            return r0
    }

    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            r0.assertIsPrepared()
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.trackGroups
            return r0
    }

    public void init(int r6, boolean r7) {
            r5 = this;
            r5.chunkUid = r6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "init() chunkUid: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = " shouldSpliceIn: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r5.sampleQueues
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L22:
            if (r3 >= r1) goto L2c
            r4 = r0[r3]
            r4.sourceId(r6)
            int r3 = r3 + 1
            goto L22
        L2c:
            if (r7 == 0) goto L3b
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r5 = r5.sampleQueues
            int r6 = r5.length
        L31:
            if (r2 >= r6) goto L3b
            r7 = r5[r2]
            r7.splice()
            int r2 = r2 + 1
            goto L31
        L3b:
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r0.loader
            boolean r0 = r0.isLoading()
            return r0
    }

    public boolean isReady(int r2) {
            r1 = this;
            boolean r0 = r1.isPendingReset()
            if (r0 != 0) goto L14
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r1.sampleQueues
            r2 = r0[r2]
            boolean r1 = r1.loadingFinished
            boolean r1 = r2.isReady(r1)
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public void maybeThrowError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r1.loader
            r0.maybeThrowError()
            com.google.android.exoplayer2.source.hls.HlsChunkSource r1 = r1.chunkSource
            r1.maybeThrowError()
            return
    }

    public void maybeThrowError(int r1) throws java.io.IOException {
            r0 = this;
            r0.maybeThrowError()
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r0.sampleQueues
            r0 = r0[r1]
            r0.maybeThrowError()
            return
    }

    public void maybeThrowPrepareError() throws java.io.IOException {
            r1 = this;
            r1.maybeThrowError()
            boolean r0 = r1.loadingFinished
            if (r0 == 0) goto L14
            boolean r1 = r1.prepared
            if (r1 == 0) goto Lc
            goto L14
        Lc:
            com.google.android.exoplayer2.ParserException r1 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Loading finished before preparation is complete."
            r1.<init>(r0)
            throw r1
        L14:
            return
    }

    public void onLoadCanceled(com.google.android.exoplayer2.source.chunk.Chunk r25, long r26, long r28, boolean r30) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r30
            boolean r3 = r1 instanceof com.google.android.exoplayer2.source.hls.HlsMediaChunk
            if (r3 == 0) goto L42
            r3 = r1
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r3 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r3
            com.google.android.exoplayer2.upstream.DataSpec r4 = r3.dataSpec
            r5 = -1
            if (r4 == 0) goto L16
            long r7 = r4.position
            goto L17
        L16:
            r7 = r5
        L17:
            if (r4 == 0) goto L1b
            long r5 = r4.length
        L1b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r9 = "onLoadCanceled() index: "
            r4.<init>(r9)
            long r9 = r3.chunkIndex
            r4.append(r9)
            java.lang.String r3 = " offset: "
            java.lang.String r9 = " length: "
            J3.B.c(r4, r3, r7, r9)
            r4.append(r5)
            java.lang.String r3 = " released: "
            r4.append(r3)
            r4.append(r2)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r4, r3)
        L42:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r5 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r6 = r1.dataSpec
            android.net.Uri r7 = r1.getUri()
            java.util.Map r8 = r1.getResponseHeaders()
            int r9 = r1.type
            int r10 = r0.trackType
            com.google.android.exoplayer2.Format r11 = r1.trackFormat
            int r12 = r1.trackSelectionReason
            java.lang.Object r13 = r1.trackSelectionData
            long r14 = r1.startTimeUs
            long r3 = r1.endTimeUs
            long r22 = r1.bytesLoaded()
            r18 = r26
            r20 = r28
            r16 = r3
            r5.loadCanceled(r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r18, r20, r22)
            if (r2 != 0) goto L77
            r0.resetSampleQueues()
            int r1 = r0.enabledTrackGroupCount
            if (r1 <= 0) goto L77
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r1 = r0.callback
            r1.onContinueLoadingRequested(r0)
        L77:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            com.google.android.exoplayer2.source.chunk.Chunk r1 = (com.google.android.exoplayer2.source.chunk.Chunk) r1
            r0.onLoadCanceled(r1, r2, r4, r6)
            return
    }

    public void onLoadCompleted(com.google.android.exoplayer2.source.chunk.Chunk r24, long r25, long r27) {
            r23 = this;
            r0 = r23
            r1 = r24
            com.google.android.exoplayer2.source.hls.HlsChunkSource r2 = r0.chunkSource
            r2.onChunkLoadCompleted(r1)
            boolean r2 = r1 instanceof com.google.android.exoplayer2.source.hls.HlsMediaChunk
            if (r2 == 0) goto L47
            r2 = r1
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
            com.google.android.exoplayer2.upstream.DataSpec r3 = r2.dataSpec
            r4 = -1
            if (r3 == 0) goto L19
            long r6 = r3.position
            goto L1a
        L19:
            r6 = r4
        L1a:
            if (r3 == 0) goto L1e
            long r4 = r3.length
        L1e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "onLoadCompleted() index: "
            r3.<init>(r8)
            long r8 = r2.chunkIndex
            r3.append(r8)
            java.lang.String r2 = " offset: "
            java.lang.String r8 = " length: "
            J3.B.c(r3, r2, r6, r8)
            r3.append(r4)
            java.lang.String r2 = " prepared: "
            r3.append(r2)
            boolean r2 = r0.prepared
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
        L47:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r5 = r1.dataSpec
            android.net.Uri r6 = r1.getUri()
            java.util.Map r7 = r1.getResponseHeaders()
            int r8 = r1.type
            int r9 = r0.trackType
            com.google.android.exoplayer2.Format r10 = r1.trackFormat
            int r11 = r1.trackSelectionReason
            java.lang.Object r12 = r1.trackSelectionData
            long r13 = r1.startTimeUs
            long r2 = r1.endTimeUs
            long r21 = r1.bytesLoaded()
            r17 = r25
            r19 = r27
            r15 = r2
            r4.loadCompleted(r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r17, r19, r21)
            boolean r1 = r0.prepared
            if (r1 != 0) goto L77
            long r1 = r0.lastSeekPositionUs
            r0.continueLoading(r1)
            return
        L77:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r1 = r0.callback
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

    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.source.chunk.Chunk r26, long r27, long r29, java.io.IOException r31, int r32) {
            r25 = this;
            r0 = r25
            r1 = r26
            boolean r2 = r1 instanceof com.google.android.exoplayer2.source.hls.HlsMediaChunk
            if (r2 == 0) goto L45
            r2 = r1
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
            com.google.android.exoplayer2.upstream.DataSpec r3 = r2.dataSpec
            r4 = -1
            if (r3 == 0) goto L14
            long r6 = r3.position
            goto L15
        L14:
            r6 = r4
        L15:
            if (r3 == 0) goto L19
            long r4 = r3.length
        L19:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "onLoadError() index: "
            r3.<init>(r8)
            long r8 = r2.chunkIndex
            r3.append(r8)
            java.lang.String r2 = " offset: "
            java.lang.String r8 = " length: "
            J3.B.c(r3, r2, r6, r8)
            r3.append(r4)
            java.lang.String r2 = " released: "
            r3.append(r2)
            boolean r2 = r0.released
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
            r31.printStackTrace()
        L45:
            long r21 = r1.bytesLoaded()
            boolean r2 = isMediaChunk(r1)
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r3 = r0.loadErrorHandlingPolicy
            int r4 = r1.type
            r5 = r29
            r7 = r31
            r8 = r32
            long r3 = r3.getBlacklistDurationMsFor(r4, r5, r7, r8)
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            r13 = 0
            if (r5 == 0) goto L6c
            com.google.android.exoplayer2.source.hls.HlsChunkSource r5 = r0.chunkSource
            boolean r3 = r5.maybeBlacklistTrack(r1, r3)
            goto L6d
        L6c:
            r3 = r13
        L6d:
            r4 = 1
            if (r3 == 0) goto L9b
            if (r2 == 0) goto L97
            r5 = 0
            int r2 = (r21 > r5 ? 1 : (r21 == r5 ? 0 : -1))
            if (r2 != 0) goto L97
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r0.mediaChunks
            int r5 = r2.size()
            int r5 = r5 - r4
            java.lang.Object r2 = r2.remove(r5)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
            if (r2 != r1) goto L88
            r13 = r4
        L88:
            com.google.android.exoplayer2.util.Assertions.checkState(r13)
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r0.mediaChunks
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L97
            long r5 = r0.lastSeekPositionUs
            r0.pendingResetPositionUs = r5
        L97:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r2 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
        L99:
            r5 = r4
            goto Lb5
        L9b:
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r5 = r0.loadErrorHandlingPolicy
            int r6 = r1.type
            r7 = r29
            r9 = r31
            r10 = r32
            long r5 = r5.getRetryDelayMsFor(r6, r7, r9, r10)
            int r2 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r2 == 0) goto Lb2
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r2 = com.google.android.exoplayer2.upstream.Loader.createRetryAction(r13, r5)
            goto L99
        Lb2:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r2 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL
            goto L99
        Lb5:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r0.eventDispatcher
            r6 = r5
            com.google.android.exoplayer2.upstream.DataSpec r5 = r1.dataSpec
            r7 = r6
            android.net.Uri r6 = r1.getUri()
            r8 = r7
            java.util.Map r7 = r1.getResponseHeaders()
            r9 = r8
            int r8 = r1.type
            r10 = r9
            int r9 = r0.trackType
            r11 = r10
            com.google.android.exoplayer2.Format r10 = r1.trackFormat
            r12 = r11
            int r11 = r1.trackSelectionReason
            r13 = r12
            java.lang.Object r12 = r1.trackSelectionData
            r15 = r13
            long r13 = r1.startTimeUs
            r32 = r2
            long r1 = r1.endTimeUs
            boolean r16 = r32.isRetry()
            r24 = r16 ^ 1
            r17 = r27
            r19 = r29
            r23 = r31
            r15 = r1
            r4.loadError(r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r17, r19, r21, r23, r24)
            if (r3 == 0) goto Lfb
            boolean r1 = r0.prepared
            if (r1 != 0) goto Lf6
            long r1 = r0.lastSeekPositionUs
            r0.continueLoading(r1)
            return r32
        Lf6:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r1 = r0.callback
            r1.onContinueLoadingRequested(r0)
        Lfb:
            return r32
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
            r3 = this;
            java.lang.String r0 = "HlsSampleStreamWrapper"
            java.lang.String r1 = "onLoaderReleased()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r3 = r3.sampleQueues
            int r0 = r3.length
            r1 = 0
        Lb:
            if (r1 >= r0) goto L15
            r2 = r3[r1]
            r2.release()
            int r1 = r1 + 1
            goto Lb
        L15:
            return
    }

    public void onNewExtractor() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.sampleQueueMappingDoneByType
            r0.clear()
            return
    }

    public boolean onPlaylistError(android.net.Uri r1, long r2) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.HlsChunkSource r0 = r0.chunkSource
            boolean r0 = r0.onPlaylistError(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    public void onUpstreamFormatChanged(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            android.os.Handler r1 = r0.handler
            java.lang.Runnable r0 = r0.maybeFinishPrepareRunnable
            r1.post(r0)
            return
    }

    public void prepareWithMasterPlaylistInfo(com.google.android.exoplayer2.source.TrackGroup[] r5, int r6, int... r7) {
            r4 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r4.createTrackGroupArrayWithDrmInfo(r5)
            r4.trackGroups = r5
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r4.optionalTrackGroups = r5
            int r5 = r7.length
            r0 = 0
        Lf:
            if (r0 >= r5) goto L21
            r1 = r7[r0]
            java.util.Set<com.google.android.exoplayer2.source.TrackGroup> r2 = r4.optionalTrackGroups
            com.google.android.exoplayer2.source.TrackGroupArray r3 = r4.trackGroups
            com.google.android.exoplayer2.source.TrackGroup r1 = r3.get(r1)
            r2.add(r1)
            int r0 = r0 + 1
            goto Lf
        L21:
            r4.primaryTrackGroupIndex = r6
            android.os.Handler r5 = r4.handler
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r6 = r4.callback
            java.util.Objects.requireNonNull(r6)
            A3.a r7 = new A3.a
            r0 = 4
            r7.<init>(r6, r0)
            r5.post(r7)
            r4.setIsPrepared()
            return
    }

    public int readData(int r10, com.google.android.exoplayer2.FormatHolder r11, com.google.android.exoplayer2.decoder.DecoderInputBuffer r12, boolean r13) {
            r9 = this;
            boolean r0 = r9.isPendingReset()
            if (r0 == 0) goto L8
            r9 = -3
            return r9
        L8:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r0 = r9.mediaChunks
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L81
            r0 = r1
        L12:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r9.mediaChunks
            int r2 = r2.size()
            int r2 = r2 + (-1)
            if (r0 >= r2) goto L3e
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r9.mediaChunks
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
            boolean r2 = r9.finishedReadingChunk(r2)
            if (r2 == 0) goto L3e
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager r2 = r9.sampleAESKeyManager
            if (r2 == 0) goto L3b
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r3 = r9.mediaChunks
            java.lang.Object r3 = r3.get(r0)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r3 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r3
            int r3 = r3.uid
            r2.removeSampleKey(r3)
        L3b:
            int r0 = r0 + 1
            goto L12
        L3e:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r9.mediaChunks
            com.google.android.exoplayer2.util.Util.removeRange(r2, r1, r0)
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r0 = r9.mediaChunks
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r0 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r0
            com.google.android.exoplayer2.Format r4 = r0.trackFormat
            com.google.android.exoplayer2.Format r2 = r9.downstreamTrackFormat
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L7f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "readData() Format Changed oldFormat: "
            r2.<init>(r3)
            com.google.android.exoplayer2.Format r3 = r9.downstreamTrackFormat
            r2.append(r3)
            java.lang.String r3 = " newFormat: "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r9.eventDispatcher
            int r3 = r9.trackType
            int r5 = r0.trackSelectionReason
            java.lang.Object r6 = r0.trackSelectionData
            long r7 = r0.startTimeUs
            r2.downstreamFormatChanged(r3, r4, r5, r6, r7)
        L7f:
            r9.downstreamTrackFormat = r4
        L81:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r9.sampleQueues
            r2 = r0[r10]
            boolean r6 = r9.loadingFinished
            long r7 = r9.lastSeekPositionUs
            r3 = r11
            r4 = r12
            r5 = r13
            int r11 = r2.read(r3, r4, r5, r6, r7)
            r12 = -5
            if (r11 != r12) goto Le0
            com.google.android.exoplayer2.Format r13 = r3.format
            java.lang.Object r13 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r13)
            com.google.android.exoplayer2.Format r13 = (com.google.android.exoplayer2.Format) r13
            int r0 = r9.primarySampleQueueIndex
            if (r10 != r0) goto Lde
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r9.sampleQueues
            r10 = r0[r10]
            int r10 = r10.peekSourceId()
            r0 = r1
        La8:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r9.mediaChunks
            int r2 = r2.size()
            if (r0 >= r2) goto Lbf
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r2 = r9.mediaChunks
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
            int r2 = r2.uid
            if (r2 == r10) goto Lbf
            int r0 = r0 + 1
            goto La8
        Lbf:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r10 = r9.mediaChunks
            int r10 = r10.size()
            if (r0 >= r10) goto Ld2
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r10 = r9.mediaChunks
            java.lang.Object r10 = r10.get(r0)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r10 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r10
            com.google.android.exoplayer2.Format r10 = r10.trackFormat
            goto Lda
        Ld2:
            com.google.android.exoplayer2.Format r10 = r9.upstreamTrackFormat
            java.lang.Object r10 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r10)
            com.google.android.exoplayer2.Format r10 = (com.google.android.exoplayer2.Format) r10
        Lda:
            com.google.android.exoplayer2.Format r13 = r13.copyWithManifestFormatInfo(r10)
        Lde:
            r3.format = r13
        Le0:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r10 = r9.mediaChunks
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L11c
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager r10 = r9.sampleAESKeyManager
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L11c
            r10 = -4
            if (r11 == r10) goto Lf5
            if (r11 != r12) goto L11c
        Lf5:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r10 = r9.mediaChunks
            java.lang.Object r10 = r10.get(r1)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r10 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r10
            int r10 = r10.uid
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager r9 = r9.sampleAESKeyManager
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey r9 = r9.getSampleKey(r10)
            r10 = 5
            if (r9 == 0) goto L111
            byte[] r12 = r9.aesSampleKey
            int r13 = r9.encryptionMethodType
            r0 = 3
            if (r13 != r0) goto L112
            r10 = 7
            goto L112
        L111:
            r12 = 0
        L112:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r13 = r4.appCryptoInfo
            r13.protectionType = r10
            r13.data1 = r12
            boolean r9 = r9.persistentKey
            r13.persistentKey = r9
        L11c:
            return r11
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            return
    }

    public void release() {
            r4 = this;
            java.lang.String r0 = "HlsSampleStreamWrapper"
            java.lang.String r1 = "release()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            boolean r0 = r4.prepared
            if (r0 == 0) goto L19
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r4.sampleQueues
            int r1 = r0.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            r3.preRelease()
            int r2 = r2 + 1
            goto Lf
        L19:
            com.google.android.exoplayer2.upstream.Loader r0 = r4.loader
            r0.release(r4)
            android.os.Handler r0 = r4.handler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            r0 = 1
            r4.released = r0
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsSampleStream> r4 = r4.hlsSampleStreams
            r4.clear()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void seekMap(com.google.android.exoplayer2.extractor.SeekMap r1) {
            r0 = this;
            return
    }

    public boolean seekToUs(long r5, boolean r7) {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "seekToUs() IN positionUs: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = " forceReset: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            r4.lastSeekPositionUs = r5
            boolean r0 = r4.isPendingReset()
            r2 = 1
            if (r0 == 0) goto L27
            r4.pendingResetPositionUs = r5
            return r2
        L27:
            boolean r0 = r4.sampleQueuesBuilt
            r3 = 0
            if (r0 == 0) goto L3a
            if (r7 != 0) goto L3a
            boolean r7 = r4.seekInsideBufferUs(r5)
            if (r7 == 0) goto L3a
            java.lang.String r4 = "seekToUs() seekInsideBufferUs OUT"
            com.google.android.exoplayer2.util.Log.d(r1, r4)
            return r3
        L3a:
            r4.pendingResetPositionUs = r5
            r4.loadingFinished = r3
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r5 = r4.mediaChunks
            r5.clear()
            com.google.android.exoplayer2.upstream.Loader r5 = r4.loader
            boolean r5 = r5.isLoading()
            if (r5 == 0) goto L51
            com.google.android.exoplayer2.upstream.Loader r4 = r4.loader
            r4.cancelLoading()
            goto L59
        L51:
            com.google.android.exoplayer2.upstream.Loader r5 = r4.loader
            r5.clearFatalError()
            r4.resetSampleQueues()
        L59:
            java.lang.String r4 = "seekToUs() OUT"
            com.google.android.exoplayer2.util.Log.d(r1, r4)
            return r2
    }

    public boolean selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r21, boolean[] r22, com.google.android.exoplayer2.source.SampleStream[] r23, boolean[] r24, long r25, boolean r27) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r23
            r4 = r25
            r14 = r27
            r0.assertIsPrepared()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "selectTracks() positionUs: "
            r3.<init>(r6)
            r3.append(r4)
            java.lang.String r6 = " forceReset: "
            r3.append(r6)
            r3.append(r14)
            java.lang.String r3 = r3.toString()
            java.lang.String r6 = "HlsSampleStreamWrapper"
            com.google.android.exoplayer2.util.Log.d(r6, r3)
            int r3 = r0.enabledTrackGroupCount
            r6 = 0
        L2b:
            int r7 = r1.length
            r8 = 0
            r9 = 1
            if (r6 >= r7) goto L4b
            r7 = r2[r6]
            com.google.android.exoplayer2.source.hls.HlsSampleStream r7 = (com.google.android.exoplayer2.source.hls.HlsSampleStream) r7
            if (r7 == 0) goto L48
            r10 = r1[r6]
            if (r10 == 0) goto L3e
            boolean r10 = r22[r6]
            if (r10 != 0) goto L48
        L3e:
            int r10 = r0.enabledTrackGroupCount
            int r10 = r10 - r9
            r0.enabledTrackGroupCount = r10
            r7.unbindSampleQueue()
            r2[r6] = r8
        L48:
            int r6 = r6 + 1
            goto L2b
        L4b:
            if (r14 != 0) goto L5d
            boolean r6 = r0.seenFirstTrackSelection
            if (r6 == 0) goto L54
            if (r3 != 0) goto L5b
            goto L5d
        L54:
            long r6 = r0.lastSeekPositionUs
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 == 0) goto L5b
            goto L5d
        L5b:
            r3 = 0
            goto L5e
        L5d:
            r3 = r9
        L5e:
            com.google.android.exoplayer2.source.hls.HlsChunkSource r6 = r0.chunkSource
            com.google.android.exoplayer2.trackselection.TrackSelection r6 = r6.getTrackSelection()
            r16 = r3
            r7 = r6
            r3 = 0
        L68:
            int r10 = r1.length
            if (r3 >= r10) goto Lbb
            r10 = r1[r3]
            if (r10 != 0) goto L70
            goto Lb8
        L70:
            com.google.android.exoplayer2.source.TrackGroupArray r11 = r0.trackGroups
            com.google.android.exoplayer2.source.TrackGroup r12 = r10.getTrackGroup()
            int r11 = r11.indexOf(r12)
            int r12 = r0.primaryTrackGroupIndex
            if (r11 != r12) goto L84
            com.google.android.exoplayer2.source.hls.HlsChunkSource r7 = r0.chunkSource
            r7.setTrackSelection(r10)
            r7 = r10
        L84:
            r10 = r2[r3]
            if (r10 != 0) goto Lb8
            int r10 = r0.enabledTrackGroupCount
            int r10 = r10 + r9
            r0.enabledTrackGroupCount = r10
            com.google.android.exoplayer2.source.hls.HlsSampleStream r10 = new com.google.android.exoplayer2.source.hls.HlsSampleStream
            r10.<init>(r0, r11)
            r2[r3] = r10
            r24[r3] = r9
            int[] r12 = r0.trackGroupToSampleQueueIndex
            if (r12 == 0) goto Lb8
            r10.bindSampleQueue()
            if (r16 != 0) goto Lb8
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r10 = r0.sampleQueues
            int[] r12 = r0.trackGroupToSampleQueueIndex
            r11 = r12[r11]
            r10 = r10[r11]
            boolean r11 = r10.seekTo(r4, r9)
            if (r11 != 0) goto Lb5
            int r10 = r10.getReadIndex()
            if (r10 == 0) goto Lb5
            r10 = r9
            goto Lb6
        Lb5:
            r10 = 0
        Lb6:
            r16 = r10
        Lb8:
            int r3 = r3 + 1
            goto L68
        Lbb:
            int r1 = r0.enabledTrackGroupCount
            if (r1 != 0) goto Lf3
            com.google.android.exoplayer2.source.hls.HlsChunkSource r1 = r0.chunkSource
            r1.reset()
            r0.downstreamTrackFormat = r8
            r0.pendingResetUpstreamFormats = r9
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r1 = r0.mediaChunks
            r1.clear()
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.isLoading()
            if (r1 == 0) goto Led
            boolean r1 = r0.sampleQueuesBuilt
            if (r1 == 0) goto Le7
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r1 = r0.sampleQueues
            int r3 = r1.length
            r15 = 0
        Ldd:
            if (r15 >= r3) goto Le7
            r4 = r1[r15]
            r4.discardToEnd()
            int r15 = r15 + 1
            goto Ldd
        Le7:
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            r1.cancelLoading()
            goto Lf0
        Led:
            r0.resetSampleQueues()
        Lf0:
            r15 = r9
            goto L15e
        Lf3:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r1 = r0.mediaChunks
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L147
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r7, r6)
            if (r1 != 0) goto L147
            boolean r1 = r0.seenFirstTrackSelection
            if (r1 != 0) goto L141
            r10 = 0
            int r1 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r1 >= 0) goto L10c
            long r10 = -r4
        L10c:
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r1 = r0.getLastMediaChunk()
            com.google.android.exoplayer2.source.hls.HlsChunkSource r3 = r0.chunkSource
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r3 = r3.createMediaChunkIterators(r1, r4)
            r18 = r10
            r11 = r3
            r3 = r7
            r6 = r18
            java.util.List<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r10 = r0.readOnlyMediaChunks
            long r12 = r1.segmentDurationMs()
            r17 = r9
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r15 = r17
            r3.updateSelectedTrack(r4, r6, r8, r10, r11, r12)
            com.google.android.exoplayer2.source.hls.HlsChunkSource r6 = r0.chunkSource
            com.google.android.exoplayer2.source.TrackGroup r6 = r6.getTrackGroup()
            com.google.android.exoplayer2.Format r1 = r1.trackFormat
            int r1 = r6.indexOf(r1)
            int r3 = r3.getSelectedIndexInTrackGroup()
            if (r3 == r1) goto L148
            goto L142
        L141:
            r15 = r9
        L142:
            r0.pendingResetUpstreamFormats = r15
            r9 = r15
            r14 = r9
            goto L14a
        L147:
            r15 = r9
        L148:
            r9 = r16
        L14a:
            if (r9 == 0) goto L15c
            r0.seekToUs(r4, r14)
            r1 = 0
        L150:
            int r3 = r2.length
            if (r1 >= r3) goto L15c
            r3 = r2[r1]
            if (r3 == 0) goto L159
            r24[r1] = r15
        L159:
            int r1 = r1 + 1
            goto L150
        L15c:
            r16 = r9
        L15e:
            r0.updateSampleStreams(r2)
            r0.seenFirstTrackSelection = r15
            return r16
    }

    public void setDrmInitData(com.google.android.exoplayer2.drm.DrmInitData r4) {
            r3 = this;
            com.google.android.exoplayer2.drm.DrmInitData r0 = r3.drmInitData
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r4)
            if (r0 != 0) goto L1e
            r3.drmInitData = r4
            r0 = 0
        Lb:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r1 = r3.sampleQueues
            int r2 = r1.length
            if (r0 >= r2) goto L1e
            boolean[] r2 = r3.sampleQueueIsAudioVideoFlags
            boolean r2 = r2[r0]
            if (r2 == 0) goto L1b
            r1 = r1[r0]
            r1.setDrmInitData(r4)
        L1b:
            int r0 = r0 + 1
            goto Lb
        L1e:
            return
    }

    public void setIsTimestampMaster(boolean r1) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.HlsChunkSource r0 = r0.chunkSource
            r0.setIsTimestampMaster(r1)
            return
    }

    public void setSampleOffsetUs(long r4) {
            r3 = this;
            long r0 = r3.sampleOffsetUs
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L16
            r3.sampleOffsetUs = r4
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r3 = r3.sampleQueues
            int r0 = r3.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L16
            r2 = r3[r1]
            r2.setSampleOffsetUs(r4)
            int r1 = r1 + 1
            goto Lc
        L16:
            return
    }

    public int skipData(int r3, long r4) {
            r2 = this;
            boolean r0 = r2.isPendingReset()
            if (r0 == 0) goto L8
            r2 = 0
            return r2
        L8:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r0 = r2.sampleQueues
            r3 = r0[r3]
            boolean r2 = r2.loadingFinished
            if (r2 == 0) goto L1d
            long r0 = r3.getLargestQueuedTimestampUs()
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L1d
            int r2 = r3.advanceToEnd()
            return r2
        L1d:
            int r2 = r3.advanceTo(r4)
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public com.google.android.exoplayer2.extractor.TrackOutput track(int r4, int r5) {
            r3 = this;
            java.util.Set<java.lang.Integer> r0 = com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.MAPPABLE_TYPES
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L11
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r3.getMappedTrackOutput(r4, r5)
            goto L24
        L11:
            r0 = 0
        L12:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$FormatAdjustingSampleQueue[] r1 = r3.sampleQueues
            int r2 = r1.length
            if (r0 >= r2) goto L23
            int[] r2 = r3.sampleQueueTrackIds
            r2 = r2[r0]
            if (r2 != r4) goto L20
            r0 = r1[r0]
            goto L24
        L20:
            int r0 = r0 + 1
            goto L12
        L23:
            r0 = 0
        L24:
            if (r0 != 0) goto L33
            boolean r0 = r3.tracksEnded
            if (r0 == 0) goto L2f
            com.google.android.exoplayer2.extractor.DummyTrackOutput r3 = createDummyTrackOutput(r4, r5)
            return r3
        L2f:
            com.google.android.exoplayer2.source.SampleQueue r0 = r3.createSampleQueue(r4, r5)
        L33:
            r4 = 4
            if (r5 != r4) goto L46
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r3.emsgUnwrappingTrackOutput
            if (r4 != 0) goto L43
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$EmsgUnwrappingTrackOutput r4 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$EmsgUnwrappingTrackOutput
            int r5 = r3.metadataType
            r4.<init>(r0, r5)
            r3.emsgUnwrappingTrackOutput = r4
        L43:
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r3.emsgUnwrappingTrackOutput
            return r3
        L46:
            return r0
    }

    public void unbindSampleQueue(int r2) {
            r1 = this;
            r1.assertIsPrepared()
            int[] r0 = r1.trackGroupToSampleQueueIndex
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            int[] r0 = r1.trackGroupToSampleQueueIndex
            r2 = r0[r2]
            boolean[] r0 = r1.sampleQueuesEnabledStates
            boolean r0 = r0[r2]
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            boolean[] r1 = r1.sampleQueuesEnabledStates
            r0 = 0
            r1[r2] = r0
            return
    }
}
