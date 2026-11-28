package com.google.android.exoplayer2.extractor.flv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class VideoTagPayloadReader extends com.google.android.exoplayer2.extractor.flv.TagPayloadReader {
    private static final int AVC_PACKET_TYPE_AVC_NALU = 1;
    private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int VIDEO_CODEC_AVC = 7;
    private static final int VIDEO_FRAME_KEYFRAME = 1;
    private static final int VIDEO_FRAME_VIDEO_INFO = 5;
    private int frameType;
    private boolean hasOutputFormat;
    private boolean hasOutputKeyframe;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalLength;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalStartCode;
    private int nalUnitLengthFieldLength;

    public VideoTagPayloadReader(com.google.android.exoplayer2.extractor.TrackOutput r2) {
            r1 = this;
            r1.<init>(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            byte[] r0 = com.google.android.exoplayer2.util.NalUnitUtil.NAL_START_CODE
            r2.<init>(r0)
            r1.nalStartCode = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 4
            r2.<init>(r0)
            r1.nalLength = r2
            return
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean parseHeader(com.google.android.exoplayer2.util.ParsableByteArray r3) throws com.google.android.exoplayer2.extractor.flv.TagPayloadReader.UnsupportedFormatException {
            r2 = this;
            int r3 = r3.readUnsignedByte()
            int r0 = r3 >> 4
            r0 = r0 & 15
            r3 = r3 & 15
            r1 = 7
            if (r3 != r1) goto L16
            r2.frameType = r0
            r2 = 5
            if (r0 == r2) goto L14
            r2 = 1
            return r2
        L14:
            r2 = 0
            return r2
        L16:
            com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException r2 = new com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
            java.lang.String r0 = "Video format not supported: "
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean parsePayload(com.google.android.exoplayer2.util.ParsableByteArray r18, long r19) throws com.google.android.exoplayer2.ParserException {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.readUnsignedByte()
            int r3 = r1.readInt24()
            long r3 = (long) r3
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            long r6 = r3 + r19
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L55
            boolean r5 = r0.hasOutputFormat
            if (r5 != 0) goto L55
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            int r5 = r1.bytesLeft()
            byte[] r5 = new byte[r5]
            r2.<init>(r5)
            byte[] r5 = r2.data
            int r6 = r1.bytesLeft()
            r1.readBytes(r5, r4, r6)
            com.google.android.exoplayer2.video.AvcConfig r1 = com.google.android.exoplayer2.video.AvcConfig.parse(r2)
            int r2 = r1.nalUnitLengthFieldLength
            r0.nalUnitLengthFieldLength = r2
            int r10 = r1.width
            int r11 = r1.height
            java.util.List<byte[]> r13 = r1.initializationData
            float r15 = r1.pixelWidthAspectRatio
            r16 = 0
            r5 = 0
            java.lang.String r6 = "video/avc"
            r7 = 0
            r8 = -1
            r9 = -1
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            r14 = -1
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createVideoSampleFormat(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r0.output
            r2.format(r1)
            r0.hasOutputFormat = r3
            return r4
        L55:
            if (r2 != r3) goto Lb3
            boolean r2 = r0.hasOutputFormat
            if (r2 == 0) goto Lb3
            int r2 = r0.frameType
            if (r2 != r3) goto L61
            r8 = r3
            goto L62
        L61:
            r8 = r4
        L62:
            boolean r2 = r0.hasOutputKeyframe
            if (r2 != 0) goto L69
            if (r8 != 0) goto L69
            return r4
        L69:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.nalLength
            byte[] r2 = r2.data
            r2[r4] = r4
            r2[r3] = r4
            r5 = 2
            r2[r5] = r4
            int r2 = r0.nalUnitLengthFieldLength
            r5 = 4
            int r2 = 4 - r2
            r9 = r4
        L7a:
            int r10 = r1.bytesLeft()
            if (r10 <= 0) goto La9
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r0.nalLength
            byte[] r10 = r10.data
            int r11 = r0.nalUnitLengthFieldLength
            r1.readBytes(r10, r2, r11)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r0.nalLength
            r10.setPosition(r4)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r0.nalLength
            int r10 = r10.readUnsignedIntToInt()
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r0.nalStartCode
            r11.setPosition(r4)
            com.google.android.exoplayer2.extractor.TrackOutput r11 = r0.output
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r0.nalStartCode
            r11.sampleData(r12, r5)
            int r9 = r9 + 4
            com.google.android.exoplayer2.extractor.TrackOutput r11 = r0.output
            r11.sampleData(r1, r10)
            int r9 = r9 + r10
            goto L7a
        La9:
            com.google.android.exoplayer2.extractor.TrackOutput r5 = r0.output
            r10 = 0
            r11 = 0
            r5.sampleMetadata(r6, r8, r9, r10, r11)
            r0.hasOutputKeyframe = r3
            return r3
        Lb3:
            return r4
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
            r1 = this;
            r0 = 0
            r1.hasOutputKeyframe = r0
            return
    }
}
