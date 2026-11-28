package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class StatsDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private long bytesRead;
    private final com.google.android.exoplayer2.upstream.DataSource dataSource;
    private android.net.Uri lastOpenedUri;
    private java.util.Map<java.lang.String, java.util.List<java.lang.String>> lastResponseHeaders;

    public StatsDataSource(com.google.android.exoplayer2.upstream.DataSource r1) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.upstream.DataSource r1 = (com.google.android.exoplayer2.upstream.DataSource) r1
            r0.dataSource = r1
            android.net.Uri r1 = android.net.Uri.EMPTY
            r0.lastOpenedUri = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.lastResponseHeaders = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            r0.addTransferListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            r0.close()
            return
    }

    public long getBytesRead() {
            r2 = this;
            long r0 = r2.bytesRead
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long getDownloadDeadlineInMs() {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.dataSource
            long r0 = r2.getDownloadDeadlineInMs()
            return r0
    }

    public android.net.Uri getLastOpenedUri() {
            r0 = this;
            android.net.Uri r0 = r0.lastOpenedUri
            return r0
    }

    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getLastResponseHeaders() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r0.lastResponseHeaders
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long licenseExpiryTimeInMillis() {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.dataSource
            long r0 = r2.licenseExpiryTimeInMillis()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r3) throws java.io.IOException {
            r2 = this;
            android.net.Uri r0 = r3.uri
            r2.lastOpenedUri = r0
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r2.lastResponseHeaders = r0
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.dataSource
            long r0 = r0.open(r3)
            android.net.Uri r3 = r2.getUri()
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            android.net.Uri r3 = (android.net.Uri) r3
            r2.lastOpenedUri = r3
            java.util.Map r3 = r2.getResponseHeaders()
            r2.lastResponseHeaders = r3
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.dataSource
            int r3 = r0.read(r3, r4, r5)
            r4 = -1
            if (r3 == r4) goto Lf
            long r4 = r2.bytesRead
            long r0 = (long) r3
            long r4 = r4 + r0
            r2.bytesRead = r4
        Lf:
            return r3
    }

    public void resetBytesRead() {
            r2 = this;
            r0 = 0
            r2.bytesRead = r0
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void setDownloadDeadlineInMs(long r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            r0.setDownloadDeadlineInMs(r1)
            return
    }
}
