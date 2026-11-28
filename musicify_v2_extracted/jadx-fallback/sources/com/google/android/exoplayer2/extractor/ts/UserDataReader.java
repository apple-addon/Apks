package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class UserDataReader {
    private static final int USER_DATA_START_CODE = 434;
    private final java.util.List<com.google.android.exoplayer2.Format> closedCaptionFormats;
    private final com.google.android.exoplayer2.extractor.TrackOutput[] outputs;

    public UserDataReader(java.util.List<com.google.android.exoplayer2.Format> r1) {
            r0 = this;
            r0.<init>()
            r0.closedCaptionFormats = r1
            int r1 = r1.size()
            com.google.android.exoplayer2.extractor.TrackOutput[] r1 = new com.google.android.exoplayer2.extractor.TrackOutput[r1]
            r0.outputs = r1
            return
    }

    public void consume(long r5, com.google.android.exoplayer2.util.ParsableByteArray r7) {
            r4 = this;
            int r0 = r7.bytesLeft()
            r1 = 9
            if (r0 >= r1) goto L9
            goto L26
        L9:
            int r0 = r7.readInt()
            int r1 = r7.readInt()
            int r2 = r7.readUnsignedByte()
            r3 = 434(0x1b2, float:6.08E-43)
            if (r0 != r3) goto L26
            r0 = 1195456820(0x47413934, float:49465.203)
            if (r1 != r0) goto L26
            r0 = 3
            if (r2 != r0) goto L26
            com.google.android.exoplayer2.extractor.TrackOutput[] r4 = r4.outputs
            com.google.android.exoplayer2.text.cea.CeaUtil.consumeCcData(r5, r7, r4)
        L26:
            return
    }

    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r18, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r19) {
            r17 = this;
            r0 = r17
            r1 = 0
            r2 = r1
        L4:
            com.google.android.exoplayer2.extractor.TrackOutput[] r3 = r0.outputs
            int r3 = r3.length
            if (r2 >= r3) goto L6a
            r19.generateNewId()
            int r3 = r19.getTrackId()
            r4 = 3
            r5 = r18
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r5.track(r3, r4)
            java.util.List<com.google.android.exoplayer2.Format> r4 = r0.closedCaptionFormats
            java.lang.Object r4 = r4.get(r2)
            com.google.android.exoplayer2.Format r4 = (com.google.android.exoplayer2.Format) r4
            java.lang.String r7 = r4.sampleMimeType
            java.lang.String r6 = "application/cea-608"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L34
            java.lang.String r6 = "application/cea-708"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L32
            goto L34
        L32:
            r6 = r1
            goto L35
        L34:
            r6 = 1
        L35:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Invalid closed caption mime type provided: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            com.google.android.exoplayer2.util.Assertions.checkArgument(r6, r8)
            java.lang.String r6 = r19.getFormatId()
            int r10 = r4.selectionFlags
            java.lang.String r11 = r4.language
            int r12 = r4.accessibilityChannel
            r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.List<byte[]> r4 = r4.initializationData
            r8 = 0
            r9 = -1
            r13 = 0
            r16 = r4
            com.google.android.exoplayer2.Format r4 = com.google.android.exoplayer2.Format.createTextSampleFormat(r6, r7, r8, r9, r10, r11, r12, r13, r14, r16)
            r3.format(r4)
            com.google.android.exoplayer2.extractor.TrackOutput[] r4 = r0.outputs
            r4[r2] = r3
            int r2 = r2 + 1
            goto L4
        L6a:
            return
    }
}
