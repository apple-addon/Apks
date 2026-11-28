package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class HlsMediaChunk extends com.google.android.exoplayer2.source.chunk.MediaChunk {
    private static final com.google.android.exoplayer2.extractor.PositionHolder DUMMY_POSITION_HOLDER = null;
    public static final java.lang.String PRIV_TIMESTAMP_FRAME_OWNER = "com.apple.streaming.transportStreamTimestamp";
    private static final java.lang.String TAG = "HlsMediaChunk";
    private static final java.util.concurrent.atomic.AtomicInteger uidSource = null;
    public final int discontinuitySequenceNumber;
    private final com.google.android.exoplayer2.drm.DrmInitData drmInitData;
    public final byte[] encryptionKey;
    public final int encryptionMethodType;
    private com.google.android.exoplayer2.extractor.Extractor extractor;
    private final com.google.android.exoplayer2.source.hls.HlsExtractorFactory extractorFactory;
    private final boolean hasGapTag;
    private final com.google.android.exoplayer2.metadata.id3.Id3Decoder id3Decoder;
    private boolean initDataLoadRequired;
    private final com.google.android.exoplayer2.upstream.DataSource initDataSource;
    private final com.google.android.exoplayer2.upstream.DataSpec initDataSpec;
    private final boolean initSegmentEncrypted;
    private boolean isExtractorReusable;
    private final boolean isMasterTimestampSource;
    private volatile boolean loadCanceled;
    private boolean loadCompleted;
    private final boolean mediaSegmentEncrypted;
    private final java.util.List<com.google.android.exoplayer2.Format> muxedCaptionFormats;
    private int nextLoadPosition;
    private com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper output;
    public final boolean persistentKey;
    public final android.net.Uri playlistUrl;
    private final com.google.android.exoplayer2.extractor.Extractor previousExtractor;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratchId3Data;
    private final boolean shouldSpliceIn;
    private final com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;
    public final int uid;

    static {
            com.google.android.exoplayer2.extractor.PositionHolder r0 = new com.google.android.exoplayer2.extractor.PositionHolder
            r0.<init>()
            com.google.android.exoplayer2.source.hls.HlsMediaChunk.DUMMY_POSITION_HOLDER = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            com.google.android.exoplayer2.source.hls.HlsMediaChunk.uidSource = r0
            return
    }

    private HlsMediaChunk(com.google.android.exoplayer2.source.hls.HlsExtractorFactory r14, com.google.android.exoplayer2.upstream.DataSource r15, com.google.android.exoplayer2.upstream.DataSpec r16, com.google.android.exoplayer2.Format r17, boolean r18, com.google.android.exoplayer2.upstream.DataSource r19, com.google.android.exoplayer2.upstream.DataSpec r20, boolean r21, android.net.Uri r22, java.util.List<com.google.android.exoplayer2.Format> r23, int r24, java.lang.Object r25, long r26, long r28, long r30, int r32, boolean r33, boolean r34, com.google.android.exoplayer2.util.TimestampAdjuster r35, com.google.android.exoplayer2.drm.DrmInitData r36, com.google.android.exoplayer2.extractor.Extractor r37, com.google.android.exoplayer2.metadata.id3.Id3Decoder r38, com.google.android.exoplayer2.util.ParsableByteArray r39, boolean r40, byte[] r41, int r42, boolean r43) {
            r13 = this;
            r0 = r20
            r1 = r13
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r24
            r6 = r25
            r7 = r26
            r9 = r28
            r11 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r11)
            r15 = r18
            r13.mediaSegmentEncrypted = r15
            r15 = r32
            r13.discontinuitySequenceNumber = r15
            r13.initDataSpec = r0
            r15 = r19
            r13.initDataSource = r15
            if (r0 == 0) goto L27
            r15 = 1
            goto L28
        L27:
            r15 = 0
        L28:
            r13.initDataLoadRequired = r15
            r15 = r21
            r13.initSegmentEncrypted = r15
            r15 = r22
            r13.playlistUrl = r15
            r15 = r34
            r13.isMasterTimestampSource = r15
            r15 = r35
            r13.timestampAdjuster = r15
            r15 = r33
            r13.hasGapTag = r15
            r13.extractorFactory = r14
            r14 = r23
            r13.muxedCaptionFormats = r14
            r14 = r36
            r13.drmInitData = r14
            r14 = r37
            r13.previousExtractor = r14
            r14 = r38
            r13.id3Decoder = r14
            r14 = r39
            r13.scratchId3Data = r14
            r14 = r40
            r13.shouldSpliceIn = r14
            java.util.concurrent.atomic.AtomicInteger r14 = com.google.android.exoplayer2.source.hls.HlsMediaChunk.uidSource
            int r14 = r14.getAndIncrement()
            r13.uid = r14
            r14 = r41
            r13.encryptionKey = r14
            r14 = r42
            r13.encryptionMethodType = r14
            r14 = r43
            r13.persistentKey = r14
            r3 = r16
            long r13 = r3.position
            return
    }

    private static com.google.android.exoplayer2.upstream.DataSource buildDataSource(com.google.android.exoplayer2.upstream.DataSource r1, byte[] r2, byte[] r3, int r4) {
            if (r2 == 0) goto Le
            r0 = 1
            if (r4 != r0) goto Le
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.source.hls.Aes128DataSource r4 = new com.google.android.exoplayer2.source.hls.Aes128DataSource
            r4.<init>(r1, r2, r3)
            return r4
        Le:
            return r1
    }

    public static com.google.android.exoplayer2.source.hls.HlsMediaChunk createInstance(com.google.android.exoplayer2.source.hls.HlsExtractorFactory r31, com.google.android.exoplayer2.upstream.DataSource r32, com.google.android.exoplayer2.Format r33, long r34, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r36, int r37, android.net.Uri r38, java.util.List<com.google.android.exoplayer2.Format> r39, int r40, java.lang.Object r41, boolean r42, com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r43, com.google.android.exoplayer2.source.hls.HlsMediaChunk r44, byte[] r45, byte[] r46, int r47, boolean r48) {
            r0 = r32
            r1 = r36
            r2 = r37
            r3 = r44
            r4 = r45
            r5 = r46
            r6 = r47
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r7 = r1.segments
            java.lang.Object r7 = r7.get(r2)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r7 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r7
            com.google.android.exoplayer2.upstream.DataSpec r8 = new com.google.android.exoplayer2.upstream.DataSpec
            java.lang.String r9 = r1.baseUri
            java.lang.String r10 = r7.url
            android.net.Uri r9 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r9, r10)
            long r10 = r7.byterangeOffset
            long r12 = r7.byterangeLength
            r14 = 0
            r8.<init>(r9, r10, r12, r14)
            if (r4 == 0) goto L2c
            r11 = 1
            goto L2d
        L2c:
            r11 = 0
        L2d:
            if (r11 == 0) goto L3c
            java.lang.String r13 = r7.encryptionIV
            java.lang.Object r13 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r13)
            java.lang.String r13 = (java.lang.String) r13
            byte[] r13 = getEncryptionIvArray(r13)
            goto L3d
        L3c:
            r13 = 0
        L3d:
            com.google.android.exoplayer2.upstream.DataSource r13 = buildDataSource(r0, r4, r13, r6)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r14 = r7.initializationSegment
            if (r14 == 0) goto L69
            if (r5 == 0) goto L49
            r15 = 1
            goto L4a
        L49:
            r15 = 0
        L4a:
            java.lang.String r9 = r1.baseUri
            java.lang.String r10 = r14.url
            android.net.Uri r19 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r9, r10)
            com.google.android.exoplayer2.upstream.DataSpec r18 = new com.google.android.exoplayer2.upstream.DataSpec
            long r9 = r14.byterangeOffset
            r26 = r13
            long r12 = r14.byterangeLength
            r24 = 0
            r20 = r9
            r22 = r12
            r18.<init>(r19, r20, r22, r24)
            r9 = 0
            com.google.android.exoplayer2.upstream.DataSource r0 = buildDataSource(r0, r5, r9, r6)
            goto L70
        L69:
            r26 = r13
            r9 = 0
            r0 = r9
            r18 = r0
            r15 = 0
        L70:
            long r12 = r7.relativeStartTimeUs
            long r13 = r34 + r12
            long r9 = r7.durationUs
            long r9 = r9 + r13
            int r5 = r1.discontinuitySequence
            int r12 = r7.relativeDiscontinuitySequence
            int r5 = r5 + r12
            if (r3 == 0) goto Lb3
            com.google.android.exoplayer2.metadata.id3.Id3Decoder r12 = r3.id3Decoder
            if (r12 == 0) goto Lb3
            r32 = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratchId3Data
            r19 = r0
            android.net.Uri r0 = r3.playlistUrl
            r4 = r38
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9a
            boolean r0 = r3.loadCompleted
            if (r0 != 0) goto L97
            goto L9a
        L97:
            r16 = 0
            goto L9c
        L9a:
            r16 = 1
        L9c:
            boolean r0 = r3.isExtractorReusable
            if (r0 == 0) goto La9
            int r0 = r3.discontinuitySequenceNumber
            if (r0 != r5) goto La9
            if (r16 != 0) goto La9
            com.google.android.exoplayer2.extractor.Extractor r0 = r3.extractor
            goto Laa
        La9:
            r0 = 0
        Laa:
            r24 = r0
            r27 = r16
            r0 = r19
        Lb0:
            r25 = r12
            goto Lc8
        Lb3:
            r4 = r38
            r32 = r0
            com.google.android.exoplayer2.metadata.id3.Id3Decoder r12 = new com.google.android.exoplayer2.metadata.id3.Id3Decoder
            r12.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3 = 10
            r0.<init>(r3)
            r24 = 0
            r27 = 0
            goto Lb0
        Lc8:
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r3 = new com.google.android.exoplayer2.source.hls.HlsMediaChunk
            r34 = r0
            long r0 = r1.mediaSequence
            r16 = r0
            long r0 = (long) r2
            long r0 = r16 + r0
            boolean r2 = r7.hasGapTag
            r12 = r43
            com.google.android.exoplayer2.util.TimestampAdjuster r22 = r12.getAdjuster(r5)
            com.google.android.exoplayer2.drm.DrmInitData r7 = r7.drmInitData
            r12 = r41
            r21 = r42
            r28 = r45
            r30 = r48
            r20 = r2
            r19 = r5
            r29 = r6
            r23 = r7
            r5 = r11
            r7 = r18
            r2 = r26
            r6 = r32
            r26 = r34
            r11 = r40
            r17 = r0
            r0 = r3
            r3 = r8
            r8 = r15
            r1 = r31
            r15 = r9
            r10 = r39
            r9 = r4
            r4 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return r0
    }

    private void feedDataToExtractor(com.google.android.exoplayer2.upstream.DataSource r4, com.google.android.exoplayer2.upstream.DataSpec r5, boolean r6) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            r0 = 0
            if (r6 == 0) goto Ld
            int r6 = r3.nextLoadPosition
            if (r6 == 0) goto L9
            r6 = 1
            goto La
        L9:
            r6 = r0
        La:
            r1 = r6
            r6 = r5
            goto L15
        Ld:
            int r6 = r3.nextLoadPosition
            long r1 = (long) r6
            com.google.android.exoplayer2.upstream.DataSpec r6 = r5.subrange(r1)
            r1 = r0
        L15:
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r6 = r3.prepareExtraction(r4, r6)     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L23
            int r1 = r3.nextLoadPosition     // Catch: java.lang.Throwable -> L21
            r6.skipFully(r1)     // Catch: java.lang.Throwable -> L21
            goto L23
        L21:
            r3 = move-exception
            goto L4c
        L23:
            if (r0 != 0) goto L3e
            boolean r0 = r3.loadCanceled     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L3e
            com.google.android.exoplayer2.extractor.Extractor r0 = r3.extractor     // Catch: java.lang.Throwable -> L32
            com.google.android.exoplayer2.extractor.PositionHolder r1 = com.google.android.exoplayer2.source.hls.HlsMediaChunk.DUMMY_POSITION_HOLDER     // Catch: java.lang.Throwable -> L32
            int r0 = r0.read(r6, r1)     // Catch: java.lang.Throwable -> L32
            goto L23
        L32:
            r0 = move-exception
            long r1 = r6.getPosition()     // Catch: java.lang.Throwable -> L21
            long r5 = r5.absoluteStreamPosition     // Catch: java.lang.Throwable -> L21
            long r1 = r1 - r5
            int r5 = (int) r1     // Catch: java.lang.Throwable -> L21
            r3.nextLoadPosition = r5     // Catch: java.lang.Throwable -> L21
            throw r0     // Catch: java.lang.Throwable -> L21
        L3e:
            long r0 = r6.getPosition()     // Catch: java.lang.Throwable -> L21
            long r5 = r5.absoluteStreamPosition     // Catch: java.lang.Throwable -> L21
            long r0 = r0 - r5
            int r5 = (int) r0     // Catch: java.lang.Throwable -> L21
            r3.nextLoadPosition = r5     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.util.Util.closeQuietly(r4)
            return
        L4c:
            com.google.android.exoplayer2.util.Util.closeQuietly(r4)
            throw r3
    }

    private static byte[] getEncryptionIvArray(java.lang.String r4) {
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r4)
            java.lang.String r1 = "0x"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L11
            r0 = 2
            java.lang.String r4 = r4.substring(r0)
        L11:
            java.math.BigInteger r0 = new java.math.BigInteger
            r1 = 16
            r0.<init>(r4, r1)
            byte[] r4 = r0.toByteArray()
            byte[] r0 = new byte[r1]
            int r2 = r4.length
            if (r2 <= r1) goto L24
            int r2 = r4.length
            int r2 = r2 - r1
            goto L25
        L24:
            r2 = 0
        L25:
            int r3 = r4.length
            int r1 = r1 - r3
            int r1 = r1 + r2
            int r3 = r4.length
            int r3 = r3 - r2
            java.lang.System.arraycopy(r4, r2, r0, r1, r3)
            return r0
    }

    private void loadMedia() throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            boolean r0 = r4.isMasterTimestampSource
            if (r0 != 0) goto La
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r4.timestampAdjuster
            r0.waitUntilInitialized()
            goto L20
        La:
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r4.timestampAdjuster
            long r0 = r0.getFirstSampleTimestampUs()
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L20
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r4.timestampAdjuster
            long r1 = r4.startTimeUs
            r0.setFirstSampleTimestampUs(r1)
        L20:
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = r4.dataSource
            com.google.android.exoplayer2.upstream.DataSpec r1 = r4.dataSpec
            boolean r2 = r4.mediaSegmentEncrypted
            r4.feedDataToExtractor(r0, r1, r2)
            return
    }

    private void maybeLoadInitData() throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            boolean r0 = r3.initDataLoadRequired
            if (r0 != 0) goto L5
            return
        L5:
            com.google.android.exoplayer2.upstream.DataSource r0 = r3.initDataSource
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.upstream.DataSpec r0 = r3.initDataSpec
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.upstream.DataSource r0 = r3.initDataSource
            com.google.android.exoplayer2.upstream.DataSpec r1 = r3.initDataSpec
            boolean r2 = r3.initSegmentEncrypted
            r3.feedDataToExtractor(r0, r1, r2)
            r0 = 0
            r3.nextLoadPosition = r0
            r3.initDataLoadRequired = r0
            return
    }

    private long peekId3PrivTimestamp(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            r9.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratchId3Data
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L9c
            byte[] r0 = r0.data
            if (r0 != 0) goto L12
            goto L9c
        L12:
            r3 = 10
            r4 = 0
            r9.peekFully(r0, r4, r3)     // Catch: java.io.EOFException -> L9c
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratchId3Data
            r0.reset(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratchId3Data
            int r0 = r0.readUnsignedInt24()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r0 == r5) goto L29
            return r1
        L29:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratchId3Data
            r5 = 3
            r0.skipBytes(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratchId3Data
            int r0 = r0.readSynchSafeInt()
            int r5 = r0 + 10
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r8.scratchId3Data
            int r6 = r6.capacity()
            if (r5 <= r6) goto L4d
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r8.scratchId3Data
            byte[] r7 = r6.data
            r6.reset(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.scratchId3Data
            byte[] r5 = r5.data
            java.lang.System.arraycopy(r7, r4, r5, r4, r3)
        L4d:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.scratchId3Data
            byte[] r5 = r5.data
            r9.peekFully(r5, r3, r0)
            com.google.android.exoplayer2.metadata.id3.Id3Decoder r9 = r8.id3Decoder
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r8.scratchId3Data
            byte[] r3 = r3.data
            com.google.android.exoplayer2.metadata.Metadata r9 = r9.decode(r3, r0)
            if (r9 != 0) goto L61
            return r1
        L61:
            int r0 = r9.length()
            r3 = r4
        L66:
            if (r3 >= r0) goto L9c
            com.google.android.exoplayer2.metadata.Metadata$Entry r5 = r9.get(r3)
            boolean r6 = r5 instanceof com.google.android.exoplayer2.metadata.id3.PrivFrame
            if (r6 == 0) goto L99
            com.google.android.exoplayer2.metadata.id3.PrivFrame r5 = (com.google.android.exoplayer2.metadata.id3.PrivFrame) r5
            java.lang.String r6 = r5.owner
            java.lang.String r7 = "com.apple.streaming.transportStreamTimestamp"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L99
            byte[] r9 = r5.privateData
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratchId3Data
            byte[] r0 = r0.data
            r1 = 8
            java.lang.System.arraycopy(r9, r4, r0, r4, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.scratchId3Data
            r9.reset(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r8.scratchId3Data
            long r8 = r8.readLong()
            r0 = 8589934591(0x1ffffffff, double:4.2439915814E-314)
            long r8 = r8 & r0
            return r8
        L99:
            int r3 = r3 + 1
            goto L66
        L9c:
            return r1
    }

    private com.google.android.exoplayer2.extractor.DefaultExtractorInput prepareExtraction(com.google.android.exoplayer2.upstream.DataSource r17, com.google.android.exoplayer2.upstream.DataSpec r18) throws java.io.IOException, java.lang.InterruptedException {
            r16 = this;
            r0 = r16
            r1 = r18
            long r6 = r17.open(r18)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r0.endTimeUs
            long r8 = r0.startTimeUs
            long r3 = r3 - r8
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MICROSECONDS
            long r2 = r2.convert(r3, r5)
            double r2 = (double) r2
            r4 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r2 = r2 * r4
            int r2 = (int) r2
            long r2 = (long) r2
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = java.lang.Math.max(r2, r4)
            if (r1 == 0) goto L2d
            android.net.Uri r4 = r1.uri
            if (r4 == 0) goto L2d
            r4.getLastPathSegment()
        L2d:
            long r4 = r1.position
            r4 = r17
            r4.setDownloadDeadlineInMs(r2)
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r15 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput
            long r4 = r1.absoluteStreamPosition
            r3 = r17
            r2 = r15
            r2.<init>(r3, r4, r6)
            com.google.android.exoplayer2.extractor.Extractor r2 = r0.extractor
            if (r2 != 0) goto L94
            long r2 = r0.peekId3PrivTimestamp(r15)
            r15.resetPeekPosition()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory r8 = r0.extractorFactory
            com.google.android.exoplayer2.extractor.Extractor r9 = r0.previousExtractor
            android.net.Uri r10 = r1.uri
            com.google.android.exoplayer2.Format r11 = r0.trackFormat
            java.util.List<com.google.android.exoplayer2.Format> r12 = r0.muxedCaptionFormats
            com.google.android.exoplayer2.util.TimestampAdjuster r13 = r0.timestampAdjuster
            java.util.Map r14 = r17.getResponseHeaders()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r1 = r8.createExtractor(r9, r10, r11, r12, r13, r14, r15)
            com.google.android.exoplayer2.extractor.Extractor r4 = r1.extractor
            r0.extractor = r4
            boolean r4 = r1.isReusable
            r0.isExtractorReusable = r4
            boolean r1 = r1.isPackedAudioExtractor
            if (r1 == 0) goto L81
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r1 = r0.output
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L7b
            com.google.android.exoplayer2.util.TimestampAdjuster r4 = r0.timestampAdjuster
            long r2 = r4.adjustTsTimestamp(r2)
            goto L7d
        L7b:
            long r2 = r0.startTimeUs
        L7d:
            r1.setSampleOffsetUs(r2)
            goto L88
        L81:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r1 = r0.output
            r2 = 0
            r1.setSampleOffsetUs(r2)
        L88:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r1 = r0.output
            r1.onNewExtractor()
            com.google.android.exoplayer2.extractor.Extractor r1 = r0.extractor
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r2 = r0.output
            r1.init(r2)
        L94:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r1 = r0.output
            com.google.android.exoplayer2.drm.DrmInitData r0 = r0.drmInitData
            r1.setDrmInitData(r0)
            return r15
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
            r4 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r4.initDataSpec
            java.lang.String r1 = "null"
            if (r0 != 0) goto L8
            r0 = r1
            goto Le
        L8:
            long r2 = r0.position
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
        Le:
            r0.toString()
            com.google.android.exoplayer2.upstream.DataSpec r0 = r4.initDataSpec
            if (r0 != 0) goto L16
            goto L1c
        L16:
            long r0 = r0.length
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L1c:
            r1.toString()
            r0 = 1
            r4.loadCanceled = r0
            return
    }

    public void init(com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r2) {
            r1 = this;
            r1.output = r2
            int r0 = r1.uid
            boolean r1 = r1.shouldSpliceIn
            r2.init(r0, r1)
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
            r4 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r4.initDataSpec
            java.lang.String r1 = "null"
            if (r0 != 0) goto L8
            r0 = r1
            goto Le
        L8:
            long r2 = r0.position
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
        Le:
            r0.toString()
            com.google.android.exoplayer2.upstream.DataSpec r0 = r4.initDataSpec
            if (r0 != 0) goto L16
            goto L1c
        L16:
            long r0 = r0.length
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L1c:
            r1.toString()
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r0 = r4.output
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.extractor.Extractor r0 = r4.extractor
            r1 = 1
            if (r0 != 0) goto L34
            com.google.android.exoplayer2.extractor.Extractor r0 = r4.previousExtractor
            if (r0 == 0) goto L34
            r4.extractor = r0
            r4.isExtractorReusable = r1
            r0 = 0
            r4.initDataLoadRequired = r0
        L34:
            r4.maybeLoadInitData()
            boolean r0 = r4.loadCanceled
            if (r0 != 0) goto L44
            boolean r0 = r4.hasGapTag
            if (r0 != 0) goto L42
            r4.loadMedia()
        L42:
            r4.loadCompleted = r1
        L44:
            return
    }

    public long segmentDurationMs() {
            r5 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r1 = r5.endTimeUs
            long r3 = r5.startTimeUs
            long r1 = r1 - r3
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MICROSECONDS
            long r0 = r0.convert(r1, r5)
            return r0
    }
}
