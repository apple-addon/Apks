package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface HlsDataSourceFactory {
    com.google.android.exoplayer2.upstream.DataSource createDataSource(int r1);

    java.lang.String getDedicateDownloadedPlaylist();
}
