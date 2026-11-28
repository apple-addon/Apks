package com.google.android.exoplayer2.source.hls.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultHlsPlaylistParserFactory implements com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory {
    public DefaultHlsPlaylistParserFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    public com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> createPlaylistParser() {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser
            r0.<init>()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    public com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> createPlaylistParser(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r1) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser
            r0.<init>(r1)
            return r0
    }
}
