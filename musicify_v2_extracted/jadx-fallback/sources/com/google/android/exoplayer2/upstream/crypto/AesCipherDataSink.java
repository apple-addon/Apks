package com.google.android.exoplayer2.upstream.crypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AesCipherDataSink implements com.google.android.exoplayer2.upstream.DataSink {
    private com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher cipher;
    private final byte[] scratch;
    private final byte[] secretKey;
    private final com.google.android.exoplayer2.upstream.DataSink wrappedDataSink;

    public AesCipherDataSink(byte[] r2, com.google.android.exoplayer2.upstream.DataSink r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public AesCipherDataSink(byte[] r1, com.google.android.exoplayer2.upstream.DataSink r2, byte[] r3) {
            r0 = this;
            r0.<init>()
            r0.wrappedDataSink = r2
            r0.secretKey = r1
            r0.scratch = r3
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.cipher = r0
            com.google.android.exoplayer2.upstream.DataSink r1 = r1.wrappedDataSink
            r1.close()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void open(com.google.android.exoplayer2.upstream.DataSpec r9) throws java.io.IOException {
            r8 = this;
            com.google.android.exoplayer2.upstream.DataSink r0 = r8.wrappedDataSink
            r0.open(r9)
            java.lang.String r0 = r9.key
            long r4 = com.google.android.exoplayer2.upstream.crypto.CryptoUtil.getFNV64Hash(r0)
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r1 = new com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher
            byte[] r3 = r8.secretKey
            long r6 = r9.absoluteStreamPosition
            r2 = 1
            r1.<init>(r2, r3, r4, r6)
            r8.cipher = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] r11, int r12, int r13) throws java.io.IOException {
            r10 = this;
            byte[] r0 = r10.scratch
            if (r0 != 0) goto L15
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r0 = r10.cipher
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r0 = (com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher) r0
            r0.updateInPlace(r11, r12, r13)
            com.google.android.exoplayer2.upstream.DataSink r10 = r10.wrappedDataSink
            r10.write(r11, r12, r13)
            return
        L15:
            r0 = 0
            r1 = r0
        L17:
            if (r1 >= r13) goto L3e
            int r2 = r13 - r1
            byte[] r3 = r10.scratch
            int r3 = r3.length
            int r7 = java.lang.Math.min(r2, r3)
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r2 = r10.cipher
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            r4 = r2
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r4 = (com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher) r4
            int r6 = r12 + r1
            byte[] r8 = r10.scratch
            r9 = 0
            r5 = r11
            r4.update(r5, r6, r7, r8, r9)
            com.google.android.exoplayer2.upstream.DataSink r11 = r10.wrappedDataSink
            byte[] r2 = r10.scratch
            r11.write(r2, r0, r7)
            int r1 = r1 + r7
            r11 = r5
            goto L17
        L3e:
            return
    }
}
