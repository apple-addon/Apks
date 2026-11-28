package com.google.android.exoplayer2.extractor.flv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class AudioTagPayloadReader extends com.google.android.exoplayer2.extractor.flv.TagPayloadReader {
    private static final int AAC_PACKET_TYPE_AAC_RAW = 1;
    private static final int AAC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int AUDIO_FORMAT_AAC = 10;
    private static final int AUDIO_FORMAT_ALAW = 7;
    private static final int AUDIO_FORMAT_MP3 = 2;
    private static final int AUDIO_FORMAT_ULAW = 8;
    private static final int[] AUDIO_SAMPLING_RATE_TABLE = null;
    private int audioFormat;
    private boolean hasOutputFormat;
    private boolean hasParsedAudioDataHeader;

    static {
            r0 = 22050(0x5622, float:3.0899E-41)
            r1 = 44100(0xac44, float:6.1797E-41)
            r2 = 5512(0x1588, float:7.724E-42)
            r3 = 11025(0x2b11, float:1.545E-41)
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader.AUDIO_SAMPLING_RATE_TABLE = r0
            return
    }

    public AudioTagPayloadReader(com.google.android.exoplayer2.extractor.TrackOutput r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean parseHeader(com.google.android.exoplayer2.util.ParsableByteArray r15) throws com.google.android.exoplayer2.extractor.flv.TagPayloadReader.UnsupportedFormatException {
            r14 = this;
            boolean r0 = r14.hasParsedAudioDataHeader
            r1 = 1
            if (r0 != 0) goto L76
            int r15 = r15.readUnsignedByte()
            int r0 = r15 >> 4
            r0 = r0 & 15
            r14.audioFormat = r0
            r2 = 2
            if (r0 != r2) goto L30
            int r15 = r15 >> r2
            r15 = r15 & 3
            int[] r0 = com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader.AUDIO_SAMPLING_RATE_TABLE
            r8 = r0[r15]
            r11 = 0
            r12 = 0
            r2 = 0
            java.lang.String r3 = "audio/mpeg"
            r4 = 0
            r5 = -1
            r6 = -1
            r7 = 1
            r9 = 0
            r10 = 0
            com.google.android.exoplayer2.Format r15 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r14.output
            r0.format(r15)
            r14.hasOutputFormat = r1
            goto L73
        L30:
            r15 = 7
            if (r0 == r15) goto L53
            r2 = 8
            if (r0 != r2) goto L38
            goto L53
        L38:
            r15 = 10
            if (r0 != r15) goto L3d
            goto L73
        L3d:
            com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException r15 = new com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Audio format not supported: "
            r0.<init>(r1)
            int r14 = r14.audioFormat
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r15.<init>(r14)
            throw r15
        L53:
            if (r0 != r15) goto L59
            java.lang.String r15 = "audio/g711-alaw"
        L57:
            r3 = r15
            goto L5c
        L59:
            java.lang.String r15 = "audio/g711-mlaw"
            goto L57
        L5c:
            r12 = 0
            r13 = 0
            r2 = 0
            r4 = 0
            r5 = -1
            r6 = -1
            r7 = 1
            r8 = 8000(0x1f40, float:1.121E-41)
            r9 = -1
            r10 = 0
            r11 = 0
            com.google.android.exoplayer2.Format r15 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r14.output
            r0.format(r15)
            r14.hasOutputFormat = r1
        L73:
            r14.hasParsedAudioDataHeader = r1
            goto L79
        L76:
            r15.skipBytes(r1)
        L79:
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean parsePayload(com.google.android.exoplayer2.util.ParsableByteArray r20, long r21) throws com.google.android.exoplayer2.ParserException {
            r19 = this;
            r0 = r19
            r1 = r20
            int r2 = r0.audioFormat
            r3 = 2
            r4 = 1
            if (r2 != r3) goto L1e
            int r9 = r1.bytesLeft()
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r0.output
            r2.sampleData(r1, r9)
            com.google.android.exoplayer2.extractor.TrackOutput r5 = r0.output
            r10 = 0
            r11 = 0
            r8 = 1
            r6 = r21
            r5.sampleMetadata(r6, r8, r9, r10, r11)
            return r4
        L1e:
            int r2 = r1.readUnsignedByte()
            r3 = 0
            if (r2 != 0) goto L60
            boolean r5 = r0.hasOutputFormat
            if (r5 != 0) goto L60
            int r2 = r1.bytesLeft()
            byte[] r5 = new byte[r2]
            r1.readBytes(r5, r3, r2)
            android.util.Pair r1 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.parseAacAudioSpecificConfig(r5)
            java.lang.Object r2 = r1.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r11 = r2.intValue()
            java.lang.Object r1 = r1.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r12 = r1.intValue()
            java.util.List r13 = java.util.Collections.singletonList(r5)
            r15 = 0
            r16 = 0
            r6 = 0
            java.lang.String r7 = "audio/mp4a-latm"
            r8 = 0
            r9 = -1
            r10 = -1
            r14 = 0
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r0.output
            r2.format(r1)
            r0.hasOutputFormat = r4
            return r3
        L60:
            int r5 = r0.audioFormat
            r6 = 10
            if (r5 != r6) goto L6a
            if (r2 != r4) goto L69
            goto L6a
        L69:
            return r3
        L6a:
            int r2 = r1.bytesLeft()
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r0.output
            r3.sampleData(r1, r2)
            com.google.android.exoplayer2.extractor.TrackOutput r12 = r0.output
            r17 = 0
            r18 = 0
            r15 = 1
            r13 = r21
            r16 = r2
            r12.sampleMetadata(r13, r15, r16, r17, r18)
            return r4
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
            r0 = this;
            return
    }
}
