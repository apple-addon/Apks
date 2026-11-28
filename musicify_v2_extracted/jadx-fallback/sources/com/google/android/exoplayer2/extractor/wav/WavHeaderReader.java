package com.google.android.exoplayer2.extractor.wav;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class WavHeaderReader {
    private static final java.lang.String TAG = "WavHeaderReader";

    /* JADX INFO: compiled from: MusicApp */
    public static final class ChunkHeader {
        public static final int SIZE_IN_BYTES = 8;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f52516id;
        public final long size;

        private ChunkHeader(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f52516id = r1
                r0.size = r2
                return
        }

        public static com.google.android.exoplayer2.extractor.wav.WavHeaderReader.ChunkHeader peek(com.google.android.exoplayer2.extractor.ExtractorInput r3, com.google.android.exoplayer2.util.ParsableByteArray r4) throws java.io.IOException, java.lang.InterruptedException {
                byte[] r0 = r4.data
                r1 = 8
                r2 = 0
                r3.peekFully(r0, r2, r1)
                r4.setPosition(r2)
                int r3 = r4.readInt()
                long r0 = r4.readLittleEndianUnsignedInt()
                com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader r4 = new com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader
                r4.<init>(r3, r0)
                return r4
        }
    }

    private WavHeaderReader() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.exoplayer2.extractor.wav.WavHeader peek(com.google.android.exoplayer2.extractor.ExtractorInput r14) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r14)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 16
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader r2 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.ChunkHeader.peek(r14, r0)
            int r2 = r2.f52516id
            r3 = 1380533830(0x52494646, float:2.1611685E11)
            r4 = 0
            if (r2 == r3) goto L17
            return r4
        L17:
            byte[] r2 = r0.data
            r3 = 4
            r5 = 0
            r14.peekFully(r2, r5, r3)
            r0.setPosition(r5)
            int r2 = r0.readInt()
            r3 = 1463899717(0x57415645, float:2.1257627E14)
            if (r2 == r3) goto L3e
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported RIFF format: "
            r14.<init>(r0)
            r14.append(r2)
            java.lang.String r14 = r14.toString()
            java.lang.String r0 = "WavHeaderReader"
            com.google.android.exoplayer2.util.Log.e(r0, r14)
            return r4
        L3e:
            com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader r2 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.ChunkHeader.peek(r14, r0)
        L42:
            int r3 = r2.f52516id
            r4 = 1718449184(0x666d7420, float:2.8033575E23)
            if (r3 == r4) goto L54
            long r2 = r2.size
            int r2 = (int) r2
            r14.advancePeekPosition(r2)
            com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader r2 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.ChunkHeader.peek(r14, r0)
            goto L42
        L54:
            long r3 = r2.size
            r6 = 16
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 < 0) goto L5e
            r3 = 1
            goto L5f
        L5e:
            r3 = r5
        L5f:
            com.google.android.exoplayer2.util.Assertions.checkState(r3)
            byte[] r3 = r0.data
            r14.peekFully(r3, r5, r1)
            r0.setPosition(r5)
            int r7 = r0.readLittleEndianUnsignedShort()
            int r8 = r0.readLittleEndianUnsignedShort()
            int r9 = r0.readLittleEndianUnsignedIntToInt()
            int r10 = r0.readLittleEndianUnsignedIntToInt()
            int r11 = r0.readLittleEndianUnsignedShort()
            int r12 = r0.readLittleEndianUnsignedShort()
            long r2 = r2.size
            int r0 = (int) r2
            int r0 = r0 - r1
            if (r0 <= 0) goto L8f
            byte[] r1 = new byte[r0]
            r14.peekFully(r1, r5, r0)
        L8d:
            r13 = r1
            goto L92
        L8f:
            byte[] r1 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            goto L8d
        L92:
            com.google.android.exoplayer2.extractor.wav.WavHeader r6 = new com.google.android.exoplayer2.extractor.wav.WavHeader
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return r6
    }

    public static android.util.Pair<java.lang.Long, java.lang.Long> skipToData(com.google.android.exoplayer2.extractor.ExtractorInput r10) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r10)
            r10.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 8
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader r2 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.ChunkHeader.peek(r10, r0)
        L11:
            int r3 = r2.f52516id
            r4 = 1684108385(0x64617461, float:1.6635614E22)
            java.lang.String r5 = "WavHeaderReader"
            if (r3 == r4) goto L68
            r4 = 1380533830(0x52494646, float:2.1611685E11)
            if (r3 == r4) goto L37
            r6 = 1718449184(0x666d7420, float:2.8033575E23)
            if (r3 == r6) goto L37
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Ignoring unknown WAV chunk: "
            r3.<init>(r6)
            int r6 = r2.f52516id
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            com.google.android.exoplayer2.util.Log.w(r5, r3)
        L37:
            r5 = 8
            long r7 = r2.size
            long r7 = r7 + r5
            int r3 = r2.f52516id
            if (r3 != r4) goto L42
            r7 = 12
        L42:
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 > 0) goto L52
            int r2 = (int) r7
            r10.skipFully(r2)
            com.google.android.exoplayer2.extractor.wav.WavHeaderReader$ChunkHeader r2 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.ChunkHeader.peek(r10, r0)
            goto L11
        L52:
            com.google.android.exoplayer2.ParserException r10 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Chunk is too large (~2GB+) to skip; id: "
            r0.<init>(r1)
            int r1 = r2.f52516id
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L68:
            r10.skipFully(r1)
            long r0 = r10.getPosition()
            long r2 = r2.size
            long r2 = r2 + r0
            long r6 = r10.getLength()
            r8 = -1
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 == 0) goto L93
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 <= 0) goto L93
            java.lang.String r10 = "Data exceeds input length: "
            java.lang.String r4 = ", "
            java.lang.StringBuilder r10 = H.C1151a.g(r2, r10, r4)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            com.google.android.exoplayer2.util.Log.w(r5, r10)
            r2 = r6
        L93:
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            android.util.Pair r10 = android.util.Pair.create(r10, r0)
            return r10
    }
}
