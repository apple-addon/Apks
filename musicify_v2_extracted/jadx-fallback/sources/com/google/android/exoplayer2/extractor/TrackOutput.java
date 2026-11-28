package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface TrackOutput {

    /* JADX INFO: compiled from: MusicApp */
    public static final class CryptoData {
        public final int clearBlocks;
        public final int cryptoMode;
        public final int encryptedBlocks;
        public final byte[] encryptionKey;

        public CryptoData(int r1, byte[] r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.cryptoMode = r1
                r0.encryptionKey = r2
                r0.encryptedBlocks = r3
                r0.clearBlocks = r4
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L2f
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.extractor.TrackOutput$CryptoData> r3 = com.google.android.exoplayer2.extractor.TrackOutput.CryptoData.class
                if (r3 == r2) goto L10
                goto L2f
            L10:
                com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r5 = (com.google.android.exoplayer2.extractor.TrackOutput.CryptoData) r5
                int r2 = r4.cryptoMode
                int r3 = r5.cryptoMode
                if (r2 != r3) goto L2f
                int r2 = r4.encryptedBlocks
                int r3 = r5.encryptedBlocks
                if (r2 != r3) goto L2f
                int r2 = r4.clearBlocks
                int r3 = r5.clearBlocks
                if (r2 != r3) goto L2f
                byte[] r4 = r4.encryptionKey
                byte[] r5 = r5.encryptionKey
                boolean r4 = java.util.Arrays.equals(r4, r5)
                if (r4 == 0) goto L2f
                return r0
            L2f:
                return r1
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.cryptoMode
                int r0 = r0 * 31
                byte[] r1 = r2.encryptionKey
                int r1 = java.util.Arrays.hashCode(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r0 = r2.encryptedBlocks
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r2 = r2.clearBlocks
                int r1 = r1 + r2
                return r1
        }
    }

    void format(com.google.android.exoplayer2.Format r1);

    int sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r1, int r2, boolean r3) throws java.io.IOException, java.lang.InterruptedException;

    void sampleData(com.google.android.exoplayer2.util.ParsableByteArray r1, int r2);

    void sampleMetadata(long r1, int r3, int r4, int r5, com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r6);
}
