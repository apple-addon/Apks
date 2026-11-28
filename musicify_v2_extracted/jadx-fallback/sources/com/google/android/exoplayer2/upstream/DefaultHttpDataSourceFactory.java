package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultHttpDataSourceFactory extends com.google.android.exoplayer2.upstream.HttpDataSource.BaseFactory {
    private final boolean allowCrossProtocolRedirects;
    private final int connectTimeoutMillis;
    private final com.google.android.exoplayer2.upstream.TransferListener listener;
    private final int readTimeoutMillis;
    private final java.lang.String userAgent;

    public DefaultHttpDataSourceFactory(java.lang.String r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public DefaultHttpDataSourceFactory(java.lang.String r7, int r8, int r9, boolean r10) {
            r6 = this;
            r2 = 0
            r0 = r6
            r1 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public DefaultHttpDataSourceFactory(java.lang.String r7, com.google.android.exoplayer2.upstream.TransferListener r8) {
            r6 = this;
            r4 = 8000(0x1f40, float:1.121E-41)
            r5 = 0
            r3 = 8000(0x1f40, float:1.121E-41)
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public DefaultHttpDataSourceFactory(java.lang.String r1, com.google.android.exoplayer2.upstream.TransferListener r2, int r3, int r4, boolean r5) {
            r0 = this;
            r0.<init>()
            java.lang.String r1 = com.google.android.exoplayer2.util.Assertions.checkNotEmpty(r1)
            r0.userAgent = r1
            r0.listener = r2
            r0.connectTimeoutMillis = r3
            r0.readTimeoutMillis = r4
            r0.allowCrossProtocolRedirects = r5
            return
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.BaseFactory
    public com.google.android.exoplayer2.upstream.DefaultHttpDataSource createDataSourceInternal(com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties r7) {
            r6 = this;
            com.google.android.exoplayer2.upstream.DefaultHttpDataSource r0 = new com.google.android.exoplayer2.upstream.DefaultHttpDataSource
            java.lang.String r1 = r6.userAgent
            int r2 = r6.connectTimeoutMillis
            int r3 = r6.readTimeoutMillis
            boolean r4 = r6.allowCrossProtocolRedirects
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            com.google.android.exoplayer2.upstream.TransferListener r6 = r6.listener
            if (r6 == 0) goto L15
            r0.addTransferListener(r6)
        L15:
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.BaseFactory
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.HttpDataSource createDataSourceInternal(com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DefaultHttpDataSource r0 = r0.createDataSourceInternal(r1)
            return r0
    }
}
