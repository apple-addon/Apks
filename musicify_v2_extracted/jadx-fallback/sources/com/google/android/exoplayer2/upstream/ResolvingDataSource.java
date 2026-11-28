package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ResolvingDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private final com.google.android.exoplayer2.upstream.ResolvingDataSource.Resolver resolver;
    private final com.google.android.exoplayer2.upstream.DataSource upstreamDataSource;
    private boolean upstreamOpened;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements com.google.android.exoplayer2.upstream.DataSource.Factory {
        private final com.google.android.exoplayer2.upstream.ResolvingDataSource.Resolver resolver;
        private final com.google.android.exoplayer2.upstream.DataSource.Factory upstreamFactory;

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory r1, com.google.android.exoplayer2.upstream.ResolvingDataSource.Resolver r2) {
                r0 = this;
                r0.<init>()
                r0.upstreamFactory = r1
                r0.resolver = r2
                return
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.DataSource createDataSource() {
                r0 = this;
                com.google.android.exoplayer2.upstream.ResolvingDataSource r0 = r0.createDataSource()
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public com.google.android.exoplayer2.upstream.ResolvingDataSource createDataSource() {
                r2 = this;
                com.google.android.exoplayer2.upstream.ResolvingDataSource r0 = new com.google.android.exoplayer2.upstream.ResolvingDataSource
                com.google.android.exoplayer2.upstream.DataSource$Factory r1 = r2.upstreamFactory
                com.google.android.exoplayer2.upstream.DataSource r1 = r1.createDataSource()
                com.google.android.exoplayer2.upstream.ResolvingDataSource$Resolver r2 = r2.resolver
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Resolver {
        com.google.android.exoplayer2.upstream.DataSpec resolveDataSpec(com.google.android.exoplayer2.upstream.DataSpec r1) throws java.io.IOException;

        default android.net.Uri resolveReportedUri(android.net.Uri r1) {
                r0 = this;
                return r1
        }
    }

    public ResolvingDataSource(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.ResolvingDataSource.Resolver r2) {
            r0 = this;
            r0.<init>()
            r0.upstreamDataSource = r1
            r0.resolver = r2
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstreamDataSource
            r0.addTransferListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.upstreamOpened
            if (r0 == 0) goto Lc
            r0 = 0
            r1.upstreamOpened = r0
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            r1.close()
        Lc:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstreamDataSource
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.upstreamDataSource
            android.net.Uri r0 = r0.getUri()
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.exoplayer2.upstream.ResolvingDataSource$Resolver r1 = r1.resolver
            android.net.Uri r1 = r1.resolveReportedUri(r0)
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstreamDataSource
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r2) throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.upstream.ResolvingDataSource$Resolver r0 = r1.resolver
            com.google.android.exoplayer2.upstream.DataSpec r2 = r0.resolveDataSpec(r2)
            r0 = 1
            r1.upstreamOpened = r0
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            long r1 = r1.open(r2)
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstreamDataSource
            int r0 = r0.read(r1, r2, r3)
            return r0
    }
}
