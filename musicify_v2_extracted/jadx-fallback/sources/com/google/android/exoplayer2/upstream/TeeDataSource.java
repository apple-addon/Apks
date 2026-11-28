package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TeeDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private long bytesRemaining;
    private final com.google.android.exoplayer2.upstream.DataSink dataSink;
    private boolean dataSinkNeedsClosing;
    private final com.google.android.exoplayer2.upstream.DataSource upstream;

    public TeeDataSource(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSink r2) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.upstream.DataSource r1 = (com.google.android.exoplayer2.upstream.DataSource) r1
            r0.upstream = r1
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.upstream.DataSink r1 = (com.google.android.exoplayer2.upstream.DataSink) r1
            r0.dataSink = r1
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
            r3 = this;
            r0 = 0
            com.google.android.exoplayer2.upstream.DataSource r1 = r3.upstream     // Catch: java.lang.Throwable -> L12
            r1.close()     // Catch: java.lang.Throwable -> L12
            boolean r1 = r3.dataSinkNeedsClosing
            if (r1 == 0) goto L11
            r3.dataSinkNeedsClosing = r0
            com.google.android.exoplayer2.upstream.DataSink r3 = r3.dataSink
            r3.close()
        L11:
            return
        L12:
            r1 = move-exception
            boolean r2 = r3.dataSinkNeedsClosing
            if (r2 == 0) goto L1e
            r3.dataSinkNeedsClosing = r0
            com.google.android.exoplayer2.upstream.DataSink r3 = r3.dataSink
            r3.close()
        L1e:
            throw r1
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
    public long open(com.google.android.exoplayer2.upstream.DataSpec r9) throws java.io.IOException {
            r8 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r8.upstream
            long r0 = r0.open(r9)
            r8.bytesRemaining = r0
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lf
            return r2
        Lf:
            long r4 = r9.length
            r6 = -1
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L1f
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 == 0) goto L1f
            com.google.android.exoplayer2.upstream.DataSpec r9 = r9.subrange(r2, r0)
        L1f:
            r0 = 1
            r8.dataSinkNeedsClosing = r0
            com.google.android.exoplayer2.upstream.DataSink r0 = r8.dataSink
            r0.open(r9)
            long r8 = r8.bytesRemaining
            return r8
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r5, int r6, int r7) throws java.io.IOException {
            r4 = this;
            long r0 = r4.bytesRemaining
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La
            r4 = -1
            return r4
        La:
            com.google.android.exoplayer2.upstream.DataSource r0 = r4.upstream
            int r7 = r0.read(r5, r6, r7)
            if (r7 <= 0) goto L23
            com.google.android.exoplayer2.upstream.DataSink r0 = r4.dataSink
            r0.write(r5, r6, r7)
            long r5 = r4.bytesRemaining
            r0 = -1
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L23
            long r0 = (long) r7
            long r5 = r5 - r0
            r4.bytesRemaining = r5
        L23:
            return r7
    }
}
