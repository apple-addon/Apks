package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class FlacReader extends com.google.android.exoplayer2.extractor.ogg.StreamReader {
    private static final byte AUDIO_PACKET_TYPE = -1;
    private static final int FRAME_HEADER_SAMPLE_NUMBER_OFFSET = 4;
    private com.google.android.exoplayer2.extractor.ogg.FlacReader.FlacOggSeeker flacOggSeeker;
    private com.google.android.exoplayer2.util.FlacStreamMetadata streamMetadata;

    /* JADX INFO: compiled from: MusicApp */
    public class FlacOggSeeker implements com.google.android.exoplayer2.extractor.ogg.OggSeeker {
        private long firstFrameOffset;
        private long pendingSeekGranule;
        final /* synthetic */ com.google.android.exoplayer2.extractor.ogg.FlacReader this$0;

        public FlacOggSeeker(com.google.android.exoplayer2.extractor.ogg.FlacReader r3) {
                r2 = this;
                r2.this$0 = r3
                r2.<init>()
                r0 = -1
                r2.firstFrameOffset = r0
                r2.pendingSeekGranule = r0
                return
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public com.google.android.exoplayer2.extractor.SeekMap createSeekMap() {
                r4 = this;
                long r0 = r4.firstFrameOffset
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La
                r0 = 1
                goto Lb
            La:
                r0 = 0
            Lb:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap r0 = new com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap
                com.google.android.exoplayer2.extractor.ogg.FlacReader r1 = r4.this$0
                com.google.android.exoplayer2.util.FlacStreamMetadata r1 = com.google.android.exoplayer2.extractor.ogg.FlacReader.access$000(r1)
                long r2 = r4.firstFrameOffset
                r0.<init>(r1, r2)
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public long read(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
                r6 = this;
                long r0 = r6.pendingSeekGranule
                r2 = 0
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r2 = -1
                if (r7 < 0) goto L11
                r4 = 2
                long r0 = r0 + r4
                long r0 = -r0
                r6.pendingSeekGranule = r2
                return r0
            L11:
                return r2
        }

        public void setFirstFrameOffset(long r1) {
                r0 = this;
                r0.firstFrameOffset = r1
                return
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public void startSeek(long r3) {
                r2 = this;
                com.google.android.exoplayer2.extractor.ogg.FlacReader r0 = r2.this$0
                com.google.android.exoplayer2.util.FlacStreamMetadata r0 = com.google.android.exoplayer2.extractor.ogg.FlacReader.access$000(r0)
                com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r0 = r0.seekTable
                com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.extractor.ogg.FlacReader r0 = r2.this$0
                com.google.android.exoplayer2.util.FlacStreamMetadata r0 = com.google.android.exoplayer2.extractor.ogg.FlacReader.access$000(r0)
                com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r0 = r0.seekTable
                long[] r0 = r0.pointSampleNumbers
                r1 = 1
                int r3 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r0, r3, r1, r1)
                r3 = r0[r3]
                r2.pendingSeekGranule = r3
                return
        }
    }

    public FlacReader() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.util.FlacStreamMetadata access$000(com.google.android.exoplayer2.extractor.ogg.FlacReader r0) {
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = r0.streamMetadata
            return r0
    }

    private int getFlacFrameBlockSize(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r2 = this;
            byte[] r2 = r3.data
            r0 = 2
            r2 = r2[r0]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r0 = 4
            int r2 = r2 >> r0
            r1 = 6
            if (r2 == r1) goto Lf
            r1 = 7
            if (r2 != r1) goto L15
        Lf:
            r3.skipBytes(r0)
            r3.readUtf8EncodedLong()
        L15:
            int r2 = com.google.android.exoplayer2.extractor.FlacFrameReader.readFrameBlockSizeSamplesFromKey(r3, r2)
            r0 = 0
            r3.setPosition(r0)
            return r2
    }

    private static boolean isAudioPacket(byte[] r2) {
            r0 = 0
            r2 = r2[r0]
            r1 = -1
            if (r2 != r1) goto L8
            r2 = 1
            return r2
        L8:
            return r0
    }

    public static boolean verifyBitstreamType(com.google.android.exoplayer2.util.ParsableByteArray r4) {
            int r0 = r4.bytesLeft()
            r1 = 5
            if (r0 < r1) goto L1c
            int r0 = r4.readUnsignedByte()
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 != r1) goto L1c
            long r0 = r4.readUnsignedInt()
            r2 = 1179402563(0x464c4143, double:5.82702289E-315)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L1c
            r4 = 1
            return r4
        L1c:
            r4 = 0
            return r4
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public long preparePayload(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            r1 = this;
            byte[] r0 = r2.data
            boolean r0 = isAudioPacket(r0)
            if (r0 != 0) goto Lb
            r1 = -1
            return r1
        Lb:
            int r1 = r1.getFlacFrameBlockSize(r2)
            long r1 = (long) r1
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public boolean readHeaders(com.google.android.exoplayer2.util.ParsableByteArray r5, long r6, com.google.android.exoplayer2.extractor.ogg.StreamReader.SetupData r8) {
            r4 = this;
            byte[] r0 = r5.data
            com.google.android.exoplayer2.util.FlacStreamMetadata r1 = r4.streamMetadata
            if (r1 != 0) goto L23
            com.google.android.exoplayer2.util.FlacStreamMetadata r6 = new com.google.android.exoplayer2.util.FlacStreamMetadata
            r7 = 17
            r6.<init>(r0, r7)
            r4.streamMetadata = r6
            r6 = 9
            int r5 = r5.limit()
            byte[] r5 = java.util.Arrays.copyOfRange(r0, r6, r5)
            com.google.android.exoplayer2.util.FlacStreamMetadata r4 = r4.streamMetadata
            r6 = 0
            com.google.android.exoplayer2.Format r4 = r4.getFormat(r5, r6)
            r8.format = r4
            goto L51
        L23:
            r1 = 0
            r2 = r0[r1]
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r3 = 3
            if (r2 != r3) goto L3f
            com.google.android.exoplayer2.extractor.ogg.FlacReader$FlacOggSeeker r6 = new com.google.android.exoplayer2.extractor.ogg.FlacReader$FlacOggSeeker
            r6.<init>(r4)
            r4.flacOggSeeker = r6
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r5 = com.google.android.exoplayer2.extractor.FlacMetadataReader.readSeekTableMetadataBlock(r5)
            com.google.android.exoplayer2.util.FlacStreamMetadata r6 = r4.streamMetadata
            com.google.android.exoplayer2.util.FlacStreamMetadata r5 = r6.copyWithSeekTable(r5)
            r4.streamMetadata = r5
            goto L51
        L3f:
            boolean r5 = isAudioPacket(r0)
            if (r5 == 0) goto L51
            com.google.android.exoplayer2.extractor.ogg.FlacReader$FlacOggSeeker r5 = r4.flacOggSeeker
            if (r5 == 0) goto L50
            r5.setFirstFrameOffset(r6)
            com.google.android.exoplayer2.extractor.ogg.FlacReader$FlacOggSeeker r4 = r4.flacOggSeeker
            r8.oggSeeker = r4
        L50:
            return r1
        L51:
            r4 = 1
            return r4
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public void reset(boolean r1) {
            r0 = this;
            super.reset(r1)
            if (r1 == 0) goto La
            r1 = 0
            r0.streamMetadata = r1
            r0.flacOggSeeker = r1
        La:
            return
    }
}
