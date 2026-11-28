package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultHlsDataSourceFactory implements com.google.android.exoplayer2.source.hls.HlsDataSourceFactory {
    private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;

    public DefaultHlsDataSourceFactory(com.google.android.exoplayer2.upstream.DataSource.Factory r1) {
            r0 = this;
            r0.<init>()
            r0.dataSourceFactory = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    public com.google.android.exoplayer2.upstream.DataSource createDataSource(int r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource$Factory r0 = r0.dataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.createDataSource()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    public java.lang.String getDedicateDownloadedPlaylist() {
            r0 = this;
            r0 = 0
            return r0
    }
}
