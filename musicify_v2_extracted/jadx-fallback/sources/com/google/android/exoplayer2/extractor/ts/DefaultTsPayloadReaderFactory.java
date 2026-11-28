package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultTsPayloadReaderFactory implements com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory {
    private static final int DESCRIPTOR_TAG_CAPTION_SERVICE = 134;
    public static final int FLAG_ALLOW_NON_IDR_KEYFRAMES = 1;
    public static final int FLAG_DETECT_ACCESS_UNITS = 8;
    public static final int FLAG_ENABLE_HDMV_DTS_AUDIO_STREAMS = 64;
    public static final int FLAG_IGNORE_AAC_STREAM = 2;
    public static final int FLAG_IGNORE_H264_STREAM = 4;
    public static final int FLAG_IGNORE_SPLICE_INFO_STREAM = 16;
    public static final int FLAG_OVERRIDE_CAPTION_DESCRIPTORS = 32;
    private final java.util.List<com.google.android.exoplayer2.Format> closedCaptionFormats;
    private final int flags;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public DefaultTsPayloadReaderFactory(int r4) {
            r3 = this;
            java.lang.String r0 = "application/cea-608"
            r1 = 0
            r2 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createTextSampleFormat(r2, r0, r1, r2)
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r3.<init>(r4, r0)
            return
    }

    public DefaultTsPayloadReaderFactory(int r1, java.util.List<com.google.android.exoplayer2.Format> r2) {
            r0 = this;
            r0.<init>()
            r0.flags = r1
            r0.closedCaptionFormats = r2
            return
    }

    private com.google.android.exoplayer2.extractor.ts.SeiReader buildSeiReader(com.google.android.exoplayer2.extractor.ts.TsPayloadReader.EsInfo r2) {
            r1 = this;
            com.google.android.exoplayer2.extractor.ts.SeiReader r0 = new com.google.android.exoplayer2.extractor.ts.SeiReader
            java.util.List r1 = r1.getClosedCaptionFormats(r2)
            r0.<init>(r1)
            return r0
    }

    private com.google.android.exoplayer2.extractor.ts.UserDataReader buildUserDataReader(com.google.android.exoplayer2.extractor.ts.TsPayloadReader.EsInfo r2) {
            r1 = this;
            com.google.android.exoplayer2.extractor.ts.UserDataReader r0 = new com.google.android.exoplayer2.extractor.ts.UserDataReader
            java.util.List r1 = r1.getClosedCaptionFormats(r2)
            r0.<init>(r1)
            return r0
    }

    private java.util.List<com.google.android.exoplayer2.Format> getClosedCaptionFormats(com.google.android.exoplayer2.extractor.ts.TsPayloadReader.EsInfo r19) {
            r18 = this;
            r0 = r18
            r1 = 32
            boolean r1 = r0.isSet(r1)
            if (r1 == 0) goto Ld
            java.util.List<com.google.android.exoplayer2.Format> r0 = r0.closedCaptionFormats
            return r0
        Ld:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2 = r19
            byte[] r2 = r2.descriptorBytes
            r1.<init>(r2)
            java.util.List<com.google.android.exoplayer2.Format> r0 = r0.closedCaptionFormats
        L18:
            int r2 = r1.bytesLeft()
            if (r2 <= 0) goto L8c
            int r2 = r1.readUnsignedByte()
            int r3 = r1.readUnsignedByte()
            int r4 = r1.getPosition()
            int r4 = r4 + r3
            r3 = 134(0x86, float:1.88E-43)
            if (r2 != r3) goto L88
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r2 = r1.readUnsignedByte()
            r2 = r2 & 31
            r3 = 0
            r5 = r3
        L3c:
            if (r5 >= r2) goto L88
            r6 = 3
            java.lang.String r12 = r1.readString(r6)
            int r6 = r1.readUnsignedByte()
            r7 = r6 & 128(0x80, float:1.8E-43)
            r8 = 1
            if (r7 == 0) goto L4e
            r7 = r8
            goto L4f
        L4e:
            r7 = r3
        L4f:
            if (r7 == 0) goto L57
            r6 = r6 & 63
            java.lang.String r9 = "application/cea-708"
            r13 = r6
            goto L5a
        L57:
            java.lang.String r9 = "application/cea-608"
            r13 = r8
        L5a:
            int r6 = r1.readUnsignedByte()
            byte r6 = (byte) r6
            r1.skipBytes(r8)
            if (r7 == 0) goto L71
            r6 = r6 & 64
            if (r6 == 0) goto L69
            goto L6a
        L69:
            r8 = r3
        L6a:
            java.util.List r6 = com.google.android.exoplayer2.text.cea.Cea708InitializationData.buildData(r8)
        L6e:
            r17 = r6
            goto L73
        L71:
            r6 = 0
            goto L6e
        L73:
            r14 = 0
            r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r7 = 0
            r8 = r9
            r9 = 0
            r10 = -1
            r11 = 0
            com.google.android.exoplayer2.Format r6 = com.google.android.exoplayer2.Format.createTextSampleFormat(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17)
            r0.add(r6)
            int r5 = r5 + 1
            goto L3c
        L88:
            r1.setPosition(r4)
            goto L18
        L8c:
            return r0
    }

    private boolean isSet(int r1) {
            r0 = this;
            int r0 = r0.flags
            r0 = r0 & r1
            if (r0 == 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory
    public android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> createInitialPayloadReaders() {
            r0 = this;
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory
    public com.google.android.exoplayer2.extractor.ts.TsPayloadReader createPayloadReader(int r5, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.EsInfo r6) {
            r4 = this;
            r0 = 2
            if (r5 == r0) goto L105
            r1 = 3
            if (r5 == r1) goto Lf8
            r1 = 4
            if (r5 == r1) goto Lf8
            r2 = 15
            r3 = 0
            if (r5 == r2) goto Le3
            r2 = 17
            if (r5 == r2) goto Lcf
            r2 = 21
            if (r5 == r2) goto Lc4
            r2 = 27
            if (r5 == r2) goto La3
            r2 = 36
            if (r5 == r2) goto L94
            r2 = 89
            if (r5 == r2) goto L87
            r2 = 138(0x8a, float:1.93E-43)
            if (r5 == r2) goto L7a
            r2 = 172(0xac, float:2.41E-43)
            if (r5 == r2) goto L6d
            r2 = 207(0xcf, float:2.9E-43)
            if (r5 == r2) goto Le3
            r0 = 219(0xdb, float:3.07E-43)
            if (r5 == r0) goto La3
            r0 = 129(0x81, float:1.81E-43)
            if (r5 == r0) goto L60
            r0 = 130(0x82, float:1.82E-43)
            if (r5 == r0) goto L57
            r0 = 134(0x86, float:1.88E-43)
            if (r5 == r0) goto L43
            r4 = 135(0x87, float:1.89E-43)
            if (r5 == r4) goto L60
            return r3
        L43:
            r5 = 16
            boolean r4 = r4.isSet(r5)
            if (r4 == 0) goto L4c
            return r3
        L4c:
            com.google.android.exoplayer2.extractor.ts.SectionReader r4 = new com.google.android.exoplayer2.extractor.ts.SectionReader
            com.google.android.exoplayer2.extractor.ts.SpliceInfoSectionReader r5 = new com.google.android.exoplayer2.extractor.ts.SpliceInfoSectionReader
            r5.<init>()
            r4.<init>(r5)
            return r4
        L57:
            r5 = 64
            boolean r4 = r4.isSet(r5)
            if (r4 != 0) goto L7a
            return r3
        L60:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.Ac3Reader r5 = new com.google.android.exoplayer2.extractor.ts.Ac3Reader
            java.lang.String r6 = r6.language
            r5.<init>(r6)
            r4.<init>(r5)
            return r4
        L6d:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.Ac4Reader r5 = new com.google.android.exoplayer2.extractor.ts.Ac4Reader
            java.lang.String r6 = r6.language
            r5.<init>(r6)
            r4.<init>(r5)
            return r4
        L7a:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.DtsReader r5 = new com.google.android.exoplayer2.extractor.ts.DtsReader
            java.lang.String r6 = r6.language
            r5.<init>(r6)
            r4.<init>(r5)
            return r4
        L87:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.DvbSubtitleReader r5 = new com.google.android.exoplayer2.extractor.ts.DvbSubtitleReader
            java.util.List<com.google.android.exoplayer2.extractor.ts.TsPayloadReader$DvbSubtitleInfo> r6 = r6.dvbSubtitleInfos
            r5.<init>(r6)
            r4.<init>(r5)
            return r4
        L94:
            com.google.android.exoplayer2.extractor.ts.PesReader r5 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.H265Reader r0 = new com.google.android.exoplayer2.extractor.ts.H265Reader
            com.google.android.exoplayer2.extractor.ts.SeiReader r4 = r4.buildSeiReader(r6)
            r0.<init>(r4)
            r5.<init>(r0)
            return r5
        La3:
            boolean r5 = r4.isSet(r1)
            if (r5 == 0) goto Laa
            return r3
        Laa:
            com.google.android.exoplayer2.extractor.ts.PesReader r5 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.H264Reader r0 = new com.google.android.exoplayer2.extractor.ts.H264Reader
            com.google.android.exoplayer2.extractor.ts.SeiReader r6 = r4.buildSeiReader(r6)
            r1 = 1
            boolean r1 = r4.isSet(r1)
            r2 = 8
            boolean r4 = r4.isSet(r2)
            r0.<init>(r6, r1, r4)
            r5.<init>(r0)
            return r5
        Lc4:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.Id3Reader r5 = new com.google.android.exoplayer2.extractor.ts.Id3Reader
            r5.<init>()
            r4.<init>(r5)
            return r4
        Lcf:
            boolean r4 = r4.isSet(r0)
            if (r4 == 0) goto Ld6
            return r3
        Ld6:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.LatmReader r5 = new com.google.android.exoplayer2.extractor.ts.LatmReader
            java.lang.String r6 = r6.language
            r5.<init>(r6)
            r4.<init>(r5)
            return r4
        Le3:
            boolean r4 = r4.isSet(r0)
            if (r4 == 0) goto Lea
            return r3
        Lea:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.AdtsReader r5 = new com.google.android.exoplayer2.extractor.ts.AdtsReader
            r0 = 0
            java.lang.String r6 = r6.language
            r5.<init>(r0, r6)
            r4.<init>(r5)
            return r4
        Lf8:
            com.google.android.exoplayer2.extractor.ts.PesReader r4 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.MpegAudioReader r5 = new com.google.android.exoplayer2.extractor.ts.MpegAudioReader
            java.lang.String r6 = r6.language
            r5.<init>(r6)
            r4.<init>(r5)
            return r4
        L105:
            com.google.android.exoplayer2.extractor.ts.PesReader r5 = new com.google.android.exoplayer2.extractor.ts.PesReader
            com.google.android.exoplayer2.extractor.ts.H262Reader r0 = new com.google.android.exoplayer2.extractor.ts.H262Reader
            com.google.android.exoplayer2.extractor.ts.UserDataReader r4 = r4.buildUserDataReader(r6)
            r0.<init>(r4)
            r5.<init>(r0)
            return r5
    }
}
