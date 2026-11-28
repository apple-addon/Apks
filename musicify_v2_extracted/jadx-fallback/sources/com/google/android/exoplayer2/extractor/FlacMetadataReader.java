package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FlacMetadataReader {
    private static final int SEEK_POINT_SIZE = 18;
    private static final int STREAM_MARKER = 1716281667;
    private static final int SYNC_CODE = 16382;

    /* JADX INFO: compiled from: MusicApp */
    public static final class FlacStreamMetadataHolder {
        public com.google.android.exoplayer2.util.FlacStreamMetadata flacStreamMetadata;

        public FlacStreamMetadataHolder(com.google.android.exoplayer2.util.FlacStreamMetadata r1) {
                r0 = this;
                r0.<init>()
                r0.flacStreamMetadata = r1
                return
        }
    }

    private FlacMetadataReader() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean checkAndPeekStreamMarker(com.google.android.exoplayer2.extractor.ExtractorInput r6) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 4
            r0.<init>(r1)
            byte[] r2 = r0.data
            r3 = 0
            r6.peekFully(r2, r3, r1)
            long r0 = r0.readUnsignedInt()
            r4 = 1716281667(0x664c6143, double:8.479558103E-315)
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L19
            r6 = 1
            return r6
        L19:
            return r3
    }

    public static int getFrameStartMarker(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
            r4.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 2
            r0.<init>(r1)
            byte[] r2 = r0.data
            r3 = 0
            r4.peekFully(r2, r3, r1)
            int r0 = r0.readUnsignedShort()
            int r1 = r0 >> 2
            r2 = 16382(0x3ffe, float:2.2956E-41)
            if (r1 != r2) goto L1d
            r4.resetPeekPosition()
            return r0
        L1d:
            r4.resetPeekPosition()
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "First frame does not start with sync code."
            r4.<init>(r0)
            throw r4
    }

    public static com.google.android.exoplayer2.metadata.Metadata peekId3Metadata(com.google.android.exoplayer2.extractor.ExtractorInput r2, boolean r3) throws java.io.IOException, java.lang.InterruptedException {
            r0 = 0
            if (r3 == 0) goto L5
            r3 = r0
            goto L7
        L5:
            com.google.android.exoplayer2.metadata.id3.Id3Decoder$FramePredicate r3 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.NO_FRAMES_PREDICATE
        L7:
            com.google.android.exoplayer2.extractor.Id3Peeker r1 = new com.google.android.exoplayer2.extractor.Id3Peeker
            r1.<init>()
            com.google.android.exoplayer2.metadata.Metadata r2 = r1.peekId3Data(r2, r3)
            if (r2 == 0) goto L1a
            int r3 = r2.length()
            if (r3 != 0) goto L19
            goto L1a
        L19:
            return r2
        L1a:
            return r0
    }

    public static com.google.android.exoplayer2.metadata.Metadata readId3Metadata(com.google.android.exoplayer2.extractor.ExtractorInput r4, boolean r5) throws java.io.IOException, java.lang.InterruptedException {
            r4.resetPeekPosition()
            long r0 = r4.getPeekPosition()
            com.google.android.exoplayer2.metadata.Metadata r5 = peekId3Metadata(r4, r5)
            long r2 = r4.getPeekPosition()
            long r2 = r2 - r0
            int r0 = (int) r2
            r4.skipFully(r0)
            return r5
    }

    public static boolean readMetadataBlock(com.google.android.exoplayer2.extractor.ExtractorInput r6, com.google.android.exoplayer2.extractor.FlacMetadataReader.FlacStreamMetadataHolder r7) throws java.io.IOException, java.lang.InterruptedException {
            r6.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            r1 = 4
            byte[] r2 = new byte[r1]
            r0.<init>(r2)
            byte[] r2 = r0.data
            r3 = 0
            r6.peekFully(r2, r3, r1)
            boolean r2 = r0.readBit()
            r3 = 7
            int r3 = r0.readBits(r3)
            r4 = 24
            int r0 = r0.readBits(r4)
            int r0 = r0 + r1
            if (r3 != 0) goto L2a
            com.google.android.exoplayer2.util.FlacStreamMetadata r6 = readStreamInfoBlock(r6)
            r7.flacStreamMetadata = r6
            return r2
        L2a:
            com.google.android.exoplayer2.util.FlacStreamMetadata r4 = r7.flacStreamMetadata
            if (r4 == 0) goto L5f
            r5 = 3
            if (r3 != r5) goto L3c
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r6 = readSeekTableMetadataBlock(r6, r0)
            com.google.android.exoplayer2.util.FlacStreamMetadata r6 = r4.copyWithSeekTable(r6)
            r7.flacStreamMetadata = r6
            return r2
        L3c:
            if (r3 != r1) goto L49
            java.util.List r6 = readVorbisCommentMetadataBlock(r6, r0)
            com.google.android.exoplayer2.util.FlacStreamMetadata r6 = r4.copyWithVorbisComments(r6)
            r7.flacStreamMetadata = r6
            return r2
        L49:
            r1 = 6
            if (r3 != r1) goto L5b
            com.google.android.exoplayer2.metadata.flac.PictureFrame r6 = readPictureMetadataBlock(r6, r0)
            java.util.List r6 = java.util.Collections.singletonList(r6)
            com.google.android.exoplayer2.util.FlacStreamMetadata r6 = r4.copyWithPictureFrames(r6)
            r7.flacStreamMetadata = r6
            return r2
        L5b:
            r6.skipFully(r0)
            return r2
        L5f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
    }

    private static com.google.android.exoplayer2.metadata.flac.PictureFrame readPictureMetadataBlock(com.google.android.exoplayer2.extractor.ExtractorInput r12, int r13) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>(r13)
            byte[] r1 = r0.data
            r2 = 0
            r12.readFully(r1, r2, r13)
            r12 = 4
            r0.skipBytes(r12)
            int r4 = r0.readInt()
            int r12 = r0.readInt()
            java.lang.String r13 = "US-ASCII"
            java.nio.charset.Charset r13 = java.nio.charset.Charset.forName(r13)
            java.lang.String r5 = r0.readString(r12, r13)
            int r12 = r0.readInt()
            java.lang.String r6 = r0.readString(r12)
            int r7 = r0.readInt()
            int r8 = r0.readInt()
            int r9 = r0.readInt()
            int r10 = r0.readInt()
            int r12 = r0.readInt()
            byte[] r11 = new byte[r12]
            r0.readBytes(r11, r2, r12)
            com.google.android.exoplayer2.metadata.flac.PictureFrame r3 = new com.google.android.exoplayer2.metadata.flac.PictureFrame
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r3
    }

    private static com.google.android.exoplayer2.util.FlacStreamMetadata.SeekTable readSeekTableMetadataBlock(com.google.android.exoplayer2.extractor.ExtractorInput r3, int r4) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>(r4)
            byte[] r1 = r0.data
            r2 = 0
            r3.readFully(r1, r2, r4)
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r3 = readSeekTableMetadataBlock(r0)
            return r3
    }

    public static com.google.android.exoplayer2.util.FlacStreamMetadata.SeekTable readSeekTableMetadataBlock(com.google.android.exoplayer2.util.ParsableByteArray r10) {
            r0 = 1
            r10.skipBytes(r0)
            int r0 = r10.readUnsignedInt24()
            int r1 = r10.getPosition()
            int r1 = r1 + r0
            long r1 = (long) r1
            int r0 = r0 / 18
            long[] r3 = new long[r0]
            long[] r4 = new long[r0]
            r5 = 0
        L15:
            if (r5 >= r0) goto L39
            long r6 = r10.readLong()
            r8 = -1
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L2a
            long[] r3 = java.util.Arrays.copyOf(r3, r5)
            long[] r4 = java.util.Arrays.copyOf(r4, r5)
            goto L39
        L2a:
            r3[r5] = r6
            long r6 = r10.readLong()
            r4[r5] = r6
            r6 = 2
            r10.skipBytes(r6)
            int r5 = r5 + 1
            goto L15
        L39:
            int r0 = r10.getPosition()
            long r5 = (long) r0
            long r1 = r1 - r5
            int r0 = (int) r1
            r10.skipBytes(r0)
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r10 = new com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable
            r10.<init>(r3, r4)
            return r10
    }

    private static com.google.android.exoplayer2.util.FlacStreamMetadata readStreamInfoBlock(com.google.android.exoplayer2.extractor.ExtractorInput r3) throws java.io.IOException, java.lang.InterruptedException {
            r0 = 38
            byte[] r1 = new byte[r0]
            r2 = 0
            r3.readFully(r1, r2, r0)
            com.google.android.exoplayer2.util.FlacStreamMetadata r3 = new com.google.android.exoplayer2.util.FlacStreamMetadata
            r0 = 4
            r3.<init>(r1, r0)
            return r3
    }

    public static void readStreamMarker(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 4
            r0.<init>(r1)
            byte[] r2 = r0.data
            r3 = 0
            r4.readFully(r2, r3, r1)
            long r0 = r0.readUnsignedInt()
            r2 = 1716281667(0x664c6143, double:8.479558103E-315)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L18
            return
        L18:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Failed to read FLAC stream marker."
            r4.<init>(r0)
            throw r4
    }

    private static java.util.List<java.lang.String> readVorbisCommentMetadataBlock(com.google.android.exoplayer2.extractor.ExtractorInput r3, int r4) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>(r4)
            byte[] r1 = r0.data
            r2 = 0
            r3.readFully(r1, r2, r4)
            r3 = 4
            r0.skipBytes(r3)
            com.google.android.exoplayer2.extractor.VorbisUtil$CommentHeader r3 = com.google.android.exoplayer2.extractor.VorbisUtil.readVorbisCommentHeader(r0, r2, r2)
            java.lang.String[] r3 = r3.comments
            java.util.List r3 = java.util.Arrays.asList(r3)
            return r3
    }
}
