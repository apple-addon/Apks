package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Aes128DataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private javax.crypto.CipherInputStream cipherInputStream;
    private final byte[] encryptionIv;
    private final byte[] encryptionKey;
    private final com.google.android.exoplayer2.upstream.DataSource upstream;

    public Aes128DataSource(com.google.android.exoplayer2.upstream.DataSource r1, byte[] r2, byte[] r3) {
            r0 = this;
            r0.<init>()
            r0.upstream = r1
            r0.encryptionKey = r2
            r0.encryptionIv = r3
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            r0.addTransferListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r1 = this;
            javax.crypto.CipherInputStream r0 = r1.cipherInputStream
            if (r0 == 0) goto Lc
            r0 = 0
            r1.cipherInputStream = r0
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstream
            r1.close()
        Lc:
            return
    }

    public javax.crypto.Cipher getCipherInstance() throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException {
            r0 = this;
            java.lang.String r0 = "AES/CBC/PKCS7Padding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final android.net.Uri getUri() {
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
    public final long open(com.google.android.exoplayer2.upstream.DataSpec r5) throws java.io.IOException {
            r4 = this;
            javax.crypto.Cipher r0 = r4.getCipherInstance()     // Catch: java.lang.Throwable -> L33
            javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec
            byte[] r2 = r4.encryptionKey
            java.lang.String r3 = "AES"
            r1.<init>(r2, r3)
            javax.crypto.spec.IvParameterSpec r2 = new javax.crypto.spec.IvParameterSpec
            byte[] r3 = r4.encryptionIv
            r2.<init>(r3)
            r3 = 2
            r0.init(r3, r1, r2)     // Catch: java.lang.Throwable -> L2c
            com.google.android.exoplayer2.upstream.DataSourceInputStream r1 = new com.google.android.exoplayer2.upstream.DataSourceInputStream
            com.google.android.exoplayer2.upstream.DataSource r2 = r4.upstream
            r1.<init>(r2, r5)
            javax.crypto.CipherInputStream r5 = new javax.crypto.CipherInputStream
            r5.<init>(r1, r0)
            r4.cipherInputStream = r5
            r1.open()
            r4 = -1
            return r4
        L2c:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r4)
            throw r5
        L33:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r4)
            throw r5
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            javax.crypto.CipherInputStream r0 = r1.cipherInputStream
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            javax.crypto.CipherInputStream r1 = r1.cipherInputStream
            int r1 = r1.read(r2, r3, r4)
            if (r1 >= 0) goto Le
            r1 = -1
        Le:
            return r1
    }
}
