package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ChunkExtractorWrapper implements com.google.android.exoplayer2.extractor.ExtractorOutput {
    private final android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.BindingTrackOutput> bindingTrackOutputs;
    private long endTimeUs;
    public final com.google.android.exoplayer2.extractor.Extractor extractor;
    private boolean extractorInitialized;
    private final com.google.android.exoplayer2.Format primaryTrackManifestFormat;
    private final int primaryTrackType;
    private com.google.android.exoplayer2.Format[] sampleFormats;
    private com.google.android.exoplayer2.extractor.SeekMap seekMap;
    private com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider trackOutputProvider;

    /* JADX INFO: compiled from: MusicApp */
    public static final class BindingTrackOutput implements com.google.android.exoplayer2.extractor.TrackOutput {
        private final com.google.android.exoplayer2.extractor.DummyTrackOutput dummyTrackOutput;
        private long endTimeUs;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f52558id;
        private final com.google.android.exoplayer2.Format manifestFormat;
        public com.google.android.exoplayer2.Format sampleFormat;
        private com.google.android.exoplayer2.extractor.TrackOutput trackOutput;
        private final int type;

        public BindingTrackOutput(int r1, int r2, com.google.android.exoplayer2.Format r3) {
                r0 = this;
                r0.<init>()
                r0.f52558id = r1
                r0.type = r2
                r0.manifestFormat = r3
                com.google.android.exoplayer2.extractor.DummyTrackOutput r1 = new com.google.android.exoplayer2.extractor.DummyTrackOutput
                r1.<init>()
                r0.dummyTrackOutput = r1
                return
        }

        public void bind(com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider r1, long r2) {
                r0 = this;
                if (r1 != 0) goto L7
                com.google.android.exoplayer2.extractor.DummyTrackOutput r1 = r0.dummyTrackOutput
                r0.trackOutput = r1
                return
            L7:
                r0.endTimeUs = r2
                int r2 = r0.f52558id
                int r3 = r0.type
                com.google.android.exoplayer2.extractor.TrackOutput r1 = r1.track(r2, r3)
                r0.trackOutput = r1
                com.google.android.exoplayer2.Format r0 = r0.sampleFormat
                if (r0 == 0) goto L1a
                r1.format(r0)
            L1a:
                return
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void format(com.google.android.exoplayer2.Format r2) {
                r1 = this;
                com.google.android.exoplayer2.Format r0 = r1.manifestFormat
                if (r0 == 0) goto L8
                com.google.android.exoplayer2.Format r2 = r2.copyWithManifestFormatInfo(r0)
            L8:
                r1.sampleFormat = r2
                com.google.android.exoplayer2.extractor.TrackOutput r1 = r1.trackOutput
                r1.format(r2)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public int sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r1, int r2, boolean r3) throws java.io.IOException, java.lang.InterruptedException {
                r0 = this;
                com.google.android.exoplayer2.extractor.TrackOutput r0 = r0.trackOutput
                int r0 = r0.sampleData(r1, r2, r3)
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleData(com.google.android.exoplayer2.util.ParsableByteArray r1, int r2) {
                r0 = this;
                com.google.android.exoplayer2.extractor.TrackOutput r0 = r0.trackOutput
                r0.sampleData(r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleMetadata(long r5, int r7, int r8, int r9, com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r10) {
                r4 = this;
                long r0 = r4.endTimeUs
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L13
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 < 0) goto L13
                com.google.android.exoplayer2.extractor.DummyTrackOutput r0 = r4.dummyTrackOutput
                r4.trackOutput = r0
            L13:
                com.google.android.exoplayer2.extractor.TrackOutput r4 = r4.trackOutput
                r4.sampleMetadata(r5, r7, r8, r9, r10)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface TrackOutputProvider {
        com.google.android.exoplayer2.extractor.TrackOutput track(int r1, int r2);
    }

    public ChunkExtractorWrapper(com.google.android.exoplayer2.extractor.Extractor r1, int r2, com.google.android.exoplayer2.Format r3) {
            r0 = this;
            r0.<init>()
            r0.extractor = r1
            r0.primaryTrackType = r2
            r0.primaryTrackManifestFormat = r3
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r0.bindingTrackOutputs = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
            r3 = this;
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r0 = r3.bindingTrackOutputs
            int r0 = r0.size()
            com.google.android.exoplayer2.Format[] r0 = new com.google.android.exoplayer2.Format[r0]
            r1 = 0
        L9:
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r2 = r3.bindingTrackOutputs
            int r2 = r2.size()
            if (r1 >= r2) goto L20
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r2 = r3.bindingTrackOutputs
            java.lang.Object r2 = r2.valueAt(r1)
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput r2 = (com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.BindingTrackOutput) r2
            com.google.android.exoplayer2.Format r2 = r2.sampleFormat
            r0[r1] = r2
            int r1 = r1 + 1
            goto L9
        L20:
            r3.sampleFormats = r0
            return
    }

    public com.google.android.exoplayer2.Format[] getSampleFormats() {
            r0 = this;
            com.google.android.exoplayer2.Format[] r0 = r0.sampleFormats
            return r0
    }

    public com.google.android.exoplayer2.extractor.SeekMap getSeekMap() {
            r0 = this;
            com.google.android.exoplayer2.extractor.SeekMap r0 = r0.seekMap
            return r0
    }

    public void init(com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider r6, long r7, long r9) {
            r5 = this;
            r5.trackOutputProvider = r6
            r5.endTimeUs = r9
            boolean r0 = r5.extractorInitialized
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = 0
            if (r0 != 0) goto L21
            com.google.android.exoplayer2.extractor.Extractor r6 = r5.extractor
            r6.init(r5)
            int r6 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r6 == 0) goto L1d
            com.google.android.exoplayer2.extractor.Extractor r6 = r5.extractor
            r6.seek(r3, r7)
        L1d:
            r6 = 1
            r5.extractorInitialized = r6
            return
        L21:
            com.google.android.exoplayer2.extractor.Extractor r0 = r5.extractor
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L28
            r7 = r3
        L28:
            r0.seek(r3, r7)
            r7 = 0
        L2c:
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r8 = r5.bindingTrackOutputs
            int r8 = r8.size()
            if (r7 >= r8) goto L42
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r8 = r5.bindingTrackOutputs
            java.lang.Object r8 = r8.valueAt(r7)
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput r8 = (com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.BindingTrackOutput) r8
            r8.bind(r6, r9)
            int r7 = r7 + 1
            goto L2c
        L42:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void seekMap(com.google.android.exoplayer2.extractor.SeekMap r1) {
            r0 = this;
            r0.seekMap = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public com.google.android.exoplayer2.extractor.TrackOutput track(int r4, int r5) {
            r3 = this;
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r0 = r3.bindingTrackOutputs
            java.lang.Object r0 = r0.get(r4)
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput r0 = (com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper.BindingTrackOutput) r0
            if (r0 != 0) goto L2d
            com.google.android.exoplayer2.Format[] r0 = r3.sampleFormats
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput r0 = new com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput
            int r1 = r3.primaryTrackType
            if (r5 != r1) goto L1d
            com.google.android.exoplayer2.Format r1 = r3.primaryTrackManifestFormat
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r0.<init>(r4, r5, r1)
            com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$TrackOutputProvider r5 = r3.trackOutputProvider
            long r1 = r3.endTimeUs
            r0.bind(r5, r1)
            android.util.SparseArray<com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper$BindingTrackOutput> r3 = r3.bindingTrackOutputs
            r3.put(r4, r0)
        L2d:
            return r0
    }
}
