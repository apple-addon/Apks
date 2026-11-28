package com.google.android.exoplayer2.upstream.crypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AesCipherDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher cipher;
    private final byte[] secretKey;
    private final com.google.android.exoplayer2.upstream.DataSource upstream;

    public AesCipherDataSource(byte[] r1, com.google.android.exoplayer2.upstream.DataSource r2) {
            r0 = this;
            r0.<init>()
            r0.upstream = r2
            r0.secretKey = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            r0.addTransferListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.cipher = r0
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstream
            r1.close()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r11) throws java.io.IOException {
            r10 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r10.upstream
            long r0 = r0.open(r11)
            java.lang.String r2 = r11.key
            long r6 = com.google.android.exoplayer2.upstream.crypto.CryptoUtil.getFNV64Hash(r2)
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r3 = new com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher
            byte[] r5 = r10.secretKey
            long r8 = r11.absoluteStreamPosition
            r4 = 2
            r3.<init>(r4, r5, r6, r8)
            r10.cipher = r3
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            if (r4 != 0) goto L4
            r1 = 0
            return r1
        L4:
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.upstream
            int r4 = r0.read(r2, r3, r4)
            r0 = -1
            if (r4 != r0) goto Le
            return r0
        Le:
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r1 = r1.cipher
            java.lang.Object r1 = com.google.android.exoplayer2.util.Util.castNonNull(r1)
            com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher r1 = (com.google.android.exoplayer2.upstream.crypto.AesFlushingCipher) r1
            r1.updateInPlace(r2, r3, r4)
            return r4
    }
}
