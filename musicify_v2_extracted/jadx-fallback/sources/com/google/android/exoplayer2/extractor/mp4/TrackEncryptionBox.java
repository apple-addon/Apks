package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackEncryptionBox {
    private static final java.lang.String TAG = "TrackEncryptionBox";
    public final com.google.android.exoplayer2.extractor.TrackOutput.CryptoData cryptoData;
    public final byte[] defaultInitializationVector;
    public final boolean isEncrypted;
    public final int perSampleIvSize;
    public final java.lang.String schemeType;

    public TrackEncryptionBox(boolean r4, java.lang.String r5, int r6, byte[] r7, int r8, int r9, byte[] r10) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r1 = 1
            if (r6 != 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            if (r10 != 0) goto Ld
            r0 = r1
        Ld:
            r0 = r0 ^ r2
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r3.isEncrypted = r4
            r3.schemeType = r5
            r3.perSampleIvSize = r6
            r3.defaultInitializationVector = r10
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r4 = new com.google.android.exoplayer2.extractor.TrackOutput$CryptoData
            int r5 = schemeToCryptoMode(r5)
            r4.<init>(r5, r7, r8, r9)
            r3.cryptoData = r4
            return
    }

    private static int schemeToCryptoMode(java.lang.String r4) {
            r0 = 2
            r1 = 1
            if (r4 != 0) goto L5
            return r1
        L5:
            r2 = -1
            int r3 = r4.hashCode()
            switch(r3) {
                case 3046605: goto L2f;
                case 3046671: goto L24;
                case 3049879: goto L19;
                case 3049895: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L39
        Le:
            java.lang.String r3 = "cens"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L17
            goto L39
        L17:
            r2 = 3
            goto L39
        L19:
            java.lang.String r3 = "cenc"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L22
            goto L39
        L22:
            r2 = r0
            goto L39
        L24:
            java.lang.String r3 = "cbcs"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L2d
            goto L39
        L2d:
            r2 = r1
            goto L39
        L2f:
            java.lang.String r3 = "cbc1"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L38
            goto L39
        L38:
            r2 = 0
        L39:
            switch(r2) {
                case 0: goto L55;
                case 1: goto L55;
                case 2: goto L54;
                case 3: goto L54;
                default: goto L3c;
            }
        L3c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported protection scheme type '"
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r4 = "'. Assuming AES-CTR crypto mode."
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "TrackEncryptionBox"
            com.google.android.exoplayer2.util.Log.w(r0, r4)
        L54:
            return r1
        L55:
            return r0
    }
}
