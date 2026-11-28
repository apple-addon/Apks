package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class FileDataSourceFactory implements com.google.android.exoplayer2.upstream.DataSource.Factory {
    private final com.google.android.exoplayer2.upstream.FileDataSource.Factory wrappedFactory;

    public FileDataSourceFactory() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public FileDataSourceFactory(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.upstream.FileDataSource$Factory r0 = new com.google.android.exoplayer2.upstream.FileDataSource$Factory
            r0.<init>()
            com.google.android.exoplayer2.upstream.FileDataSource$Factory r2 = r0.setListener(r2)
            r1.wrappedFactory = r2
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.DataSource createDataSource() {
            r0 = this;
            com.google.android.exoplayer2.upstream.FileDataSource r0 = r0.createDataSource()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public com.google.android.exoplayer2.upstream.FileDataSource createDataSource() {
            r0 = this;
            com.google.android.exoplayer2.upstream.FileDataSource$Factory r0 = r0.wrappedFactory
            com.google.android.exoplayer2.upstream.FileDataSource r0 = r0.createDataSource()
            return r0
    }
}
