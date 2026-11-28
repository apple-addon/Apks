package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HevcConfig {
    public final java.util.List<byte[]> initializationData;
    public final int nalUnitLengthFieldLength;

    private HevcConfig(java.util.List<byte[]> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.initializationData = r1
            r0.nalUnitLengthFieldLength = r2
            return
    }

    public static com.google.android.exoplayer2.video.HevcConfig parse(com.google.android.exoplayer2.util.ParsableByteArray r13) throws com.google.android.exoplayer2.ParserException {
            r0 = 21
            r13.skipBytes(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r0 = r13.readUnsignedByte()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            r0 = r0 & 3
            int r1 = r13.readUnsignedByte()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r2 = r13.getPosition()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            r3 = 0
            r4 = r3
            r5 = r4
        L16:
            r6 = 1
            if (r4 >= r1) goto L33
            r13.skipBytes(r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r6 = r13.readUnsignedShort()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            r7 = r3
        L21:
            if (r7 >= r6) goto L30
            int r8 = r13.readUnsignedShort()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r9 = r8 + 4
            int r5 = r5 + r9
            r13.skipBytes(r8)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r7 = r7 + 1
            goto L21
        L30:
            int r4 = r4 + 1
            goto L16
        L33:
            r13.setPosition(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            byte[] r2 = new byte[r5]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            r4 = r3
            r7 = r4
        L3a:
            if (r4 >= r1) goto L65
            r13.skipBytes(r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r8 = r13.readUnsignedShort()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            r9 = r3
        L44:
            if (r9 >= r8) goto L62
            int r10 = r13.readUnsignedShort()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            byte[] r11 = com.google.android.exoplayer2.util.NalUnitUtil.NAL_START_CODE     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r12 = r11.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            java.lang.System.arraycopy(r11, r3, r2, r7, r12)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r11 = r11.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r7 = r7 + r11
            byte[] r11 = r13.data     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r12 = r13.getPosition()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            java.lang.System.arraycopy(r11, r12, r2, r7, r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r7 = r7 + r10
            r13.skipBytes(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r9 = r9 + 1
            goto L44
        L62:
            int r4 = r4 + 1
            goto L3a
        L65:
            if (r5 != 0) goto L69
            r13 = 0
            goto L6d
        L69:
            java.util.List r13 = java.util.Collections.singletonList(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
        L6d:
            com.google.android.exoplayer2.video.HevcConfig r1 = new com.google.android.exoplayer2.video.HevcConfig     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            int r0 = r0 + r6
            r1.<init>(r13, r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L74
            return r1
        L74:
            r13 = move-exception
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Error parsing HEVC config"
            r0.<init>(r1, r13)
            throw r0
    }
}
