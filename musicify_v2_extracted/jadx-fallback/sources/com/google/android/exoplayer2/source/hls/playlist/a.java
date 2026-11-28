package com.google.android.exoplayer2.source.hls.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory {
    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory
    public final com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker createTracker(com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r3) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0 = new com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker
            r0.<init>(r1, r2, r3)
            return r0
    }
}
