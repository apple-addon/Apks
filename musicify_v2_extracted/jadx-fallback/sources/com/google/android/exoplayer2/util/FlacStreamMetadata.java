package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FlacStreamMetadata {
    public static final int NOT_IN_LOOKUP_TABLE = -1;
    private static final java.lang.String SEPARATOR = "=";
    private static final java.lang.String TAG = "FlacStreamMetadata";
    public final int bitsPerSample;
    public final int bitsPerSampleLookupKey;
    public final int channels;
    public final int maxBlockSizeSamples;
    public final int maxFrameSize;
    private final com.google.android.exoplayer2.metadata.Metadata metadata;
    public final int minBlockSizeSamples;
    public final int minFrameSize;
    public final int sampleRate;
    public final int sampleRateLookupKey;
    public final com.google.android.exoplayer2.util.FlacStreamMetadata.SeekTable seekTable;
    public final long totalSamples;

    /* JADX INFO: compiled from: MusicApp */
    public static class SeekTable {
        public final long[] pointOffsets;
        public final long[] pointSampleNumbers;

        public SeekTable(long[] r1, long[] r2) {
                r0 = this;
                r0.<init>()
                r0.pointSampleNumbers = r1
                r0.pointOffsets = r2
                return
        }
    }

    private FlacStreamMetadata(int r1, int r2, int r3, int r4, int r5, int r6, int r7, long r8, com.google.android.exoplayer2.util.FlacStreamMetadata.SeekTable r10, com.google.android.exoplayer2.metadata.Metadata r11) {
            r0 = this;
            r0.<init>()
            r0.minBlockSizeSamples = r1
            r0.maxBlockSizeSamples = r2
            r0.minFrameSize = r3
            r0.maxFrameSize = r4
            r0.sampleRate = r5
            int r1 = getSampleRateLookupKey(r5)
            r0.sampleRateLookupKey = r1
            r0.channels = r6
            r0.bitsPerSample = r7
            int r1 = getBitsPerSampleLookupKey(r7)
            r0.bitsPerSampleLookupKey = r1
            r0.totalSamples = r8
            r0.seekTable = r10
            r0.metadata = r11
            return
    }

    public FlacStreamMetadata(int r2, int r3, int r4, int r5, int r6, int r7, int r8, long r9, java.util.ArrayList<java.lang.String> r11, java.util.ArrayList<com.google.android.exoplayer2.metadata.flac.PictureFrame> r12) {
            r1 = this;
            r0 = r11
            r11 = 0
            com.google.android.exoplayer2.metadata.Metadata r12 = buildMetadata(r0, r12)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r11, r12)
            return
    }

    public FlacStreamMetadata(byte[] r2, int r3) {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            r0.<init>(r2)
            int r3 = r3 * 8
            r0.setPosition(r3)
            r2 = 16
            int r3 = r0.readBits(r2)
            r1.minBlockSizeSamples = r3
            int r2 = r0.readBits(r2)
            r1.maxBlockSizeSamples = r2
            r2 = 24
            int r3 = r0.readBits(r2)
            r1.minFrameSize = r3
            int r2 = r0.readBits(r2)
            r1.maxFrameSize = r2
            r2 = 20
            int r2 = r0.readBits(r2)
            r1.sampleRate = r2
            int r2 = getSampleRateLookupKey(r2)
            r1.sampleRateLookupKey = r2
            r2 = 3
            int r2 = r0.readBits(r2)
            int r2 = r2 + 1
            r1.channels = r2
            r2 = 5
            int r2 = r0.readBits(r2)
            int r2 = r2 + 1
            r1.bitsPerSample = r2
            int r2 = getBitsPerSampleLookupKey(r2)
            r1.bitsPerSampleLookupKey = r2
            r2 = 36
            long r2 = r0.readBitsToLong(r2)
            r1.totalSamples = r2
            r2 = 0
            r1.seekTable = r2
            r1.metadata = r2
            return
    }

    private static com.google.android.exoplayer2.metadata.Metadata buildMetadata(java.util.List<java.lang.String> r8, java.util.List<com.google.android.exoplayer2.metadata.flac.PictureFrame> r9) {
            boolean r0 = r8.isEmpty()
            r1 = 0
            if (r0 == 0) goto Le
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto Le
            return r1
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2 = 0
            r3 = r2
        L15:
            int r4 = r8.size()
            if (r3 >= r4) goto L43
            java.lang.Object r4 = r8.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "="
            java.lang.String[] r5 = com.google.android.exoplayer2.util.Util.splitAtFirst(r4, r5)
            int r6 = r5.length
            r7 = 2
            if (r6 == r7) goto L33
            java.lang.String r5 = "Failed to parse Vorbis comment: "
            java.lang.String r6 = "FlacStreamMetadata"
            C3.C0993k.i(r5, r4, r6)
            goto L40
        L33:
            com.google.android.exoplayer2.metadata.flac.VorbisComment r4 = new com.google.android.exoplayer2.metadata.flac.VorbisComment
            r6 = r5[r2]
            r7 = 1
            r5 = r5[r7]
            r4.<init>(r6, r5)
            r0.add(r4)
        L40:
            int r3 = r3 + 1
            goto L15
        L43:
            r0.addAll(r9)
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L4d
            return r1
        L4d:
            com.google.android.exoplayer2.metadata.Metadata r8 = new com.google.android.exoplayer2.metadata.Metadata
            r8.<init>(r0)
            return r8
    }

    private static int getBitsPerSampleLookupKey(int r1) {
            r0 = 8
            if (r1 == r0) goto L1e
            r0 = 12
            if (r1 == r0) goto L1c
            r0 = 16
            if (r1 == r0) goto L1a
            r0 = 20
            if (r1 == r0) goto L18
            r0 = 24
            if (r1 == r0) goto L16
            r1 = -1
            return r1
        L16:
            r1 = 6
            return r1
        L18:
            r1 = 5
            return r1
        L1a:
            r1 = 4
            return r1
        L1c:
            r1 = 2
            return r1
        L1e:
            r1 = 1
            return r1
    }

    private static int getSampleRateLookupKey(int r0) {
            switch(r0) {
                case 8000: goto L1d;
                case 16000: goto L1b;
                case 22050: goto L19;
                case 24000: goto L17;
                case 32000: goto L14;
                case 44100: goto L11;
                case 48000: goto Le;
                case 88200: goto Lc;
                case 96000: goto L9;
                case 176400: goto L7;
                case 192000: goto L5;
                default: goto L3;
            }
        L3:
            r0 = -1
            return r0
        L5:
            r0 = 3
            return r0
        L7:
            r0 = 2
            return r0
        L9:
            r0 = 11
            return r0
        Lc:
            r0 = 1
            return r0
        Le:
            r0 = 10
            return r0
        L11:
            r0 = 9
            return r0
        L14:
            r0 = 8
            return r0
        L17:
            r0 = 7
            return r0
        L19:
            r0 = 6
            return r0
        L1b:
            r0 = 5
            return r0
        L1d:
            r0 = 4
            return r0
    }

    public com.google.android.exoplayer2.util.FlacStreamMetadata copyWithPictureFrames(java.util.List<com.google.android.exoplayer2.metadata.flac.PictureFrame> r13) {
            r12 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            com.google.android.exoplayer2.metadata.Metadata r13 = buildMetadata(r0, r13)
            com.google.android.exoplayer2.metadata.Metadata r11 = r12.getMetadataCopyWithAppendedEntriesFrom(r13)
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = new com.google.android.exoplayer2.util.FlacStreamMetadata
            int r1 = r12.minBlockSizeSamples
            int r2 = r12.maxBlockSizeSamples
            int r3 = r12.minFrameSize
            int r4 = r12.maxFrameSize
            int r5 = r12.sampleRate
            int r6 = r12.channels
            int r7 = r12.bitsPerSample
            long r8 = r12.totalSamples
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r10 = r12.seekTable
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11)
            return r0
    }

    public com.google.android.exoplayer2.util.FlacStreamMetadata copyWithSeekTable(com.google.android.exoplayer2.util.FlacStreamMetadata.SeekTable r13) {
            r12 = this;
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = new com.google.android.exoplayer2.util.FlacStreamMetadata
            int r1 = r12.minBlockSizeSamples
            int r2 = r12.maxBlockSizeSamples
            int r3 = r12.minFrameSize
            int r4 = r12.maxFrameSize
            int r5 = r12.sampleRate
            int r6 = r12.channels
            int r7 = r12.bitsPerSample
            long r8 = r12.totalSamples
            com.google.android.exoplayer2.metadata.Metadata r11 = r12.metadata
            r10 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11)
            return r0
    }

    public com.google.android.exoplayer2.util.FlacStreamMetadata copyWithVorbisComments(java.util.List<java.lang.String> r13) {
            r12 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            com.google.android.exoplayer2.metadata.Metadata r13 = buildMetadata(r13, r0)
            com.google.android.exoplayer2.metadata.Metadata r11 = r12.getMetadataCopyWithAppendedEntriesFrom(r13)
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = new com.google.android.exoplayer2.util.FlacStreamMetadata
            int r1 = r12.minBlockSizeSamples
            int r2 = r12.maxBlockSizeSamples
            int r3 = r12.minFrameSize
            int r4 = r12.maxFrameSize
            int r5 = r12.sampleRate
            int r6 = r12.channels
            int r7 = r12.bitsPerSample
            long r8 = r12.totalSamples
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r10 = r12.seekTable
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11)
            return r0
    }

    public long getApproxBytesPerFrame() {
            r4 = this;
            int r0 = r4.maxFrameSize
            if (r0 <= 0) goto L10
            long r0 = (long) r0
            int r4 = r4.minFrameSize
            long r2 = (long) r4
            long r0 = r0 + r2
            r2 = 2
            long r0 = r0 / r2
            r2 = 1
        Le:
            long r0 = r0 + r2
            return r0
        L10:
            int r0 = r4.minBlockSizeSamples
            int r1 = r4.maxBlockSizeSamples
            if (r0 != r1) goto L1a
            if (r0 <= 0) goto L1a
            long r0 = (long) r0
            goto L1c
        L1a:
            r0 = 4096(0x1000, double:2.0237E-320)
        L1c:
            int r2 = r4.channels
            long r2 = (long) r2
            long r0 = r0 * r2
            int r4 = r4.bitsPerSample
            long r2 = (long) r4
            long r0 = r0 * r2
            r2 = 8
            long r0 = r0 / r2
            r2 = 64
            goto Le
    }

    public int getBitRate() {
            r2 = this;
            int r0 = r2.bitsPerSample
            int r1 = r2.sampleRate
            int r0 = r0 * r1
            int r2 = r2.channels
            int r0 = r0 * r2
            return r0
    }

    public long getDurationUs() {
            r4 = this;
            long r0 = r4.totalSamples
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Le
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        Le:
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            int r4 = r4.sampleRate
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public com.google.android.exoplayer2.Format getFormat(byte[] r18, com.google.android.exoplayer2.metadata.Metadata r19) {
            r17 = this;
            r0 = r17
            r1 = 4
            r2 = -128(0xffffffffffffff80, float:NaN)
            r18[r1] = r2
            int r1 = r0.maxFrameSize
            if (r1 <= 0) goto Lf
        Lb:
            r6 = r1
            r1 = r19
            goto L11
        Lf:
            r1 = -1
            goto Lb
        L11:
            com.google.android.exoplayer2.metadata.Metadata r16 = r0.getMetadataCopyWithAppendedEntriesFrom(r1)
            int r5 = r0.getBitRate()
            int r7 = r0.channels
            int r8 = r0.sampleRate
            java.util.List r12 = java.util.Collections.singletonList(r18)
            r14 = 0
            r15 = 0
            r2 = 0
            java.lang.String r3 = "audio/flac"
            r4 = 0
            r9 = -1
            r10 = 0
            r11 = 0
            r13 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
    }

    public int getMaxDecodedFrameSize() {
            r2 = this;
            int r0 = r2.maxBlockSizeSamples
            int r1 = r2.channels
            int r0 = r0 * r1
            int r2 = r2.bitsPerSample
            int r2 = r2 / 8
            int r2 = r2 * r0
            return r2
    }

    public com.google.android.exoplayer2.metadata.Metadata getMetadataCopyWithAppendedEntriesFrom(com.google.android.exoplayer2.metadata.Metadata r1) {
            r0 = this;
            com.google.android.exoplayer2.metadata.Metadata r0 = r0.metadata
            if (r0 != 0) goto L5
            return r1
        L5:
            com.google.android.exoplayer2.metadata.Metadata r0 = r0.copyWithAppendedEntriesFrom(r1)
            return r0
    }

    public long getSampleNumber(long r9) {
            r8 = this;
            int r0 = r8.sampleRate
            long r0 = (long) r0
            long r9 = r9 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r9 / r0
            long r8 = r8.totalSamples
            r0 = 1
            long r6 = r8 - r0
            r4 = 0
            long r8 = com.google.android.exoplayer2.util.Util.constrainValue(r2, r4, r6)
            return r8
    }
}
