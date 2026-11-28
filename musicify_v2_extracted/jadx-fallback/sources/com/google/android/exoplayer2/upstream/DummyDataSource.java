package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DummyDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    public static final com.google.android.exoplayer2.upstream.DataSource.Factory FACTORY = null;
    public static final com.google.android.exoplayer2.upstream.DummyDataSource INSTANCE = null;

    static {
            com.google.android.exoplayer2.upstream.DummyDataSource r0 = new com.google.android.exoplayer2.upstream.DummyDataSource
            r0.<init>()
            com.google.android.exoplayer2.upstream.DummyDataSource.INSTANCE = r0
            com.google.android.exoplayer2.upstream.c r0 = new com.google.android.exoplayer2.upstream.c
            r0.<init>()
            com.google.android.exoplayer2.upstream.DummyDataSource.FACTORY = r0
            return
    }

    private DummyDataSource() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.DummyDataSource b() {
            com.google.android.exoplayer2.upstream.DummyDataSource r0 = new com.google.android.exoplayer2.upstream.DummyDataSource
            r0.<init>()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r1) throws java.io.IOException {
            r0 = this;
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Dummy source"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r1, int r2, int r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
