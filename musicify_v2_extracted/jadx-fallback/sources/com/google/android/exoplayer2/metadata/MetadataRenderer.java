package com.google.android.exoplayer2.metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MetadataRenderer extends com.google.android.exoplayer2.BaseRenderer implements android.os.Handler.Callback {
    private static final int MAX_PENDING_METADATA_COUNT = 5;
    private static final int MSG_INVOKE_RENDERER = 0;
    private final com.google.android.exoplayer2.metadata.MetadataInputBuffer buffer;
    private com.google.android.exoplayer2.metadata.MetadataDecoder decoder;
    private final com.google.android.exoplayer2.metadata.MetadataDecoderFactory decoderFactory;
    private boolean inputStreamEnded;
    private final com.google.android.exoplayer2.metadata.MetadataOutput output;
    private final android.os.Handler outputHandler;
    private final com.google.android.exoplayer2.metadata.Metadata[] pendingMetadata;
    private int pendingMetadataCount;
    private int pendingMetadataIndex;
    private final long[] pendingMetadataTimestamps;
    private long subsampleOffsetUs;

    public MetadataRenderer(com.google.android.exoplayer2.metadata.MetadataOutput r2, android.os.Looper r3) {
            r1 = this;
            com.google.android.exoplayer2.metadata.MetadataDecoderFactory r0 = com.google.android.exoplayer2.metadata.MetadataDecoderFactory.DEFAULT
            r1.<init>(r2, r3, r0)
            return
    }

    public MetadataRenderer(com.google.android.exoplayer2.metadata.MetadataOutput r2, android.os.Looper r3, com.google.android.exoplayer2.metadata.MetadataDecoderFactory r4) {
            r1 = this;
            r0 = 4
            r1.<init>(r0)
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.metadata.MetadataOutput r2 = (com.google.android.exoplayer2.metadata.MetadataOutput) r2
            r1.output = r2
            if (r3 != 0) goto L10
            r2 = 0
            goto L14
        L10:
            android.os.Handler r2 = com.google.android.exoplayer2.util.Util.createHandler(r3, r1)
        L14:
            r1.outputHandler = r2
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            com.google.android.exoplayer2.metadata.MetadataDecoderFactory r2 = (com.google.android.exoplayer2.metadata.MetadataDecoderFactory) r2
            r1.decoderFactory = r2
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r2 = new com.google.android.exoplayer2.metadata.MetadataInputBuffer
            r2.<init>()
            r1.buffer = r2
            r2 = 5
            com.google.android.exoplayer2.metadata.Metadata[] r3 = new com.google.android.exoplayer2.metadata.Metadata[r2]
            r1.pendingMetadata = r3
            long[] r2 = new long[r2]
            r1.pendingMetadataTimestamps = r2
            return
    }

    private void decodeWrappedMetadata(com.google.android.exoplayer2.metadata.Metadata r6, java.util.List<com.google.android.exoplayer2.metadata.Metadata.Entry> r7) {
            r5 = this;
            r0 = 0
        L1:
            int r1 = r6.length()
            if (r0 >= r1) goto L60
            com.google.android.exoplayer2.metadata.Metadata$Entry r1 = r6.get(r0)
            com.google.android.exoplayer2.Format r1 = r1.getWrappedMetadataFormat()
            if (r1 == 0) goto L56
            com.google.android.exoplayer2.metadata.MetadataDecoderFactory r2 = r5.decoderFactory
            boolean r2 = r2.supportsFormat(r1)
            if (r2 == 0) goto L56
            com.google.android.exoplayer2.metadata.MetadataDecoderFactory r2 = r5.decoderFactory
            com.google.android.exoplayer2.metadata.MetadataDecoder r1 = r2.createDecoder(r1)
            com.google.android.exoplayer2.metadata.Metadata$Entry r2 = r6.get(r0)
            byte[] r2 = r2.getWrappedMetadataBytes()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            byte[] r2 = (byte[]) r2
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r3 = r5.buffer
            r3.clear()
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r3 = r5.buffer
            int r4 = r2.length
            r3.ensureSpaceForWrite(r4)
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r3 = r5.buffer
            java.nio.ByteBuffer r3 = r3.data
            java.lang.Object r3 = com.google.android.exoplayer2.util.Util.castNonNull(r3)
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            r3.put(r2)
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r2 = r5.buffer
            r2.flip()
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r2 = r5.buffer
            com.google.android.exoplayer2.metadata.Metadata r1 = r1.decode(r2)
            if (r1 == 0) goto L5d
            r5.decodeWrappedMetadata(r1, r7)
            goto L5d
        L56:
            com.google.android.exoplayer2.metadata.Metadata$Entry r1 = r6.get(r0)
            r7.add(r1)
        L5d:
            int r0 = r0 + 1
            goto L1
        L60:
            return
    }

    private void flushPendingMetadata() {
            r2 = this;
            com.google.android.exoplayer2.metadata.Metadata[] r0 = r2.pendingMetadata
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            r0 = 0
            r2.pendingMetadataIndex = r0
            r2.pendingMetadataCount = r0
            return
    }

    private void invokeRenderer(com.google.android.exoplayer2.metadata.Metadata r2) {
            r1 = this;
            android.os.Handler r0 = r1.outputHandler
            if (r0 == 0) goto Ld
            r1 = 0
            android.os.Message r1 = r0.obtainMessage(r1, r2)
            r1.sendToTarget()
            return
        Ld:
            r1.invokeRendererInternal(r2)
            return
    }

    private void invokeRendererInternal(com.google.android.exoplayer2.metadata.Metadata r1) {
            r0 = this;
            com.google.android.exoplayer2.metadata.MetadataOutput r0 = r0.output
            r0.onMetadata(r1)
            return
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r2) {
            r1 = this;
            int r0 = r2.what
            if (r0 != 0) goto Ld
            java.lang.Object r2 = r2.obj
            com.google.android.exoplayer2.metadata.Metadata r2 = (com.google.android.exoplayer2.metadata.Metadata) r2
            r1.invokeRendererInternal(r2)
            r1 = 1
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r0 = this;
            boolean r0 = r0.inputStreamEnded
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r1 = this;
            r1.flushPendingMetadata()
            r0 = 0
            r1.decoder = r0
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r1, boolean r3) {
            r0 = this;
            r0.flushPendingMetadata()
            r1 = 0
            r0.inputStreamEnded = r1
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(com.google.android.exoplayer2.Format[] r1, long r2) {
            r0 = this;
            com.google.android.exoplayer2.metadata.MetadataDecoderFactory r2 = r0.decoderFactory
            r3 = 0
            r1 = r1[r3]
            com.google.android.exoplayer2.metadata.MetadataDecoder r1 = r2.createDecoder(r1)
            r0.decoder = r1
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long r6, long r8) {
            r5 = this;
            boolean r8 = r5.inputStreamEnded
            r9 = 5
            r0 = 1
            if (r8 != 0) goto L86
            int r8 = r5.pendingMetadataCount
            if (r8 >= r9) goto L86
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r8 = r5.buffer
            r8.clear()
            com.google.android.exoplayer2.FormatHolder r8 = r5.getFormatHolder()
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r1 = r5.buffer
            r2 = 0
            int r1 = r5.readSource(r8, r1, r2)
            r2 = -4
            if (r1 != r2) goto L77
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r8 = r5.buffer
            boolean r8 = r8.isEndOfStream()
            if (r8 == 0) goto L28
            r5.inputStreamEnded = r0
            goto L86
        L28:
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r8 = r5.buffer
            boolean r8 = r8.isDecodeOnly()
            if (r8 == 0) goto L31
            goto L86
        L31:
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r8 = r5.buffer
            long r1 = r5.subsampleOffsetUs
            r8.subsampleOffsetUs = r1
            r8.flip()
            com.google.android.exoplayer2.metadata.MetadataDecoder r8 = r5.decoder
            java.lang.Object r8 = com.google.android.exoplayer2.util.Util.castNonNull(r8)
            com.google.android.exoplayer2.metadata.MetadataDecoder r8 = (com.google.android.exoplayer2.metadata.MetadataDecoder) r8
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r1 = r5.buffer
            com.google.android.exoplayer2.metadata.Metadata r8 = r8.decode(r1)
            if (r8 == 0) goto L86
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r8.length()
            r1.<init>(r2)
            r5.decodeWrappedMetadata(r8, r1)
            boolean r8 = r1.isEmpty()
            if (r8 != 0) goto L86
            com.google.android.exoplayer2.metadata.Metadata r8 = new com.google.android.exoplayer2.metadata.Metadata
            r8.<init>(r1)
            int r1 = r5.pendingMetadataIndex
            int r2 = r5.pendingMetadataCount
            int r1 = r1 + r2
            int r1 = r1 % r9
            com.google.android.exoplayer2.metadata.Metadata[] r3 = r5.pendingMetadata
            r3[r1] = r8
            long[] r8 = r5.pendingMetadataTimestamps
            com.google.android.exoplayer2.metadata.MetadataInputBuffer r3 = r5.buffer
            long r3 = r3.timeUs
            r8[r1] = r3
            int r2 = r2 + r0
            r5.pendingMetadataCount = r2
            goto L86
        L77:
            r2 = -5
            if (r1 != r2) goto L86
            com.google.android.exoplayer2.Format r8 = r8.format
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            com.google.android.exoplayer2.Format r8 = (com.google.android.exoplayer2.Format) r8
            long r1 = r8.subsampleOffsetUs
            r5.subsampleOffsetUs = r1
        L86:
            int r8 = r5.pendingMetadataCount
            if (r8 <= 0) goto Lb1
            long[] r8 = r5.pendingMetadataTimestamps
            int r1 = r5.pendingMetadataIndex
            r2 = r8[r1]
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 > 0) goto Lb1
            com.google.android.exoplayer2.metadata.Metadata[] r6 = r5.pendingMetadata
            r6 = r6[r1]
            java.lang.Object r6 = com.google.android.exoplayer2.util.Util.castNonNull(r6)
            com.google.android.exoplayer2.metadata.Metadata r6 = (com.google.android.exoplayer2.metadata.Metadata) r6
            r5.invokeRenderer(r6)
            com.google.android.exoplayer2.metadata.Metadata[] r6 = r5.pendingMetadata
            int r7 = r5.pendingMetadataIndex
            r8 = 0
            r6[r7] = r8
            int r7 = r7 + r0
            int r7 = r7 % r9
            r5.pendingMetadataIndex = r7
            int r6 = r5.pendingMetadataCount
            int r6 = r6 - r0
            r5.pendingMetadataCount = r6
        Lb1:
            return
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            com.google.android.exoplayer2.metadata.MetadataDecoderFactory r0 = r0.decoderFactory
            boolean r0 = r0.supportsFormat(r1)
            if (r0 == 0) goto L19
            r0 = 0
            com.google.android.exoplayer2.drm.DrmInitData r1 = r1.drmInitData
            boolean r0 = com.google.android.exoplayer2.BaseRenderer.supportsFormatDrm(r0, r1)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r0
        L19:
            r0 = 0
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r0
    }
}
