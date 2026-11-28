package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AppleHlsPlaylistParserFactory implements com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory {
    private boolean persistentEncryptionKey;

    public AppleHlsPlaylistParserFactory(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.persistentEncryptionKey = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    public com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> createPlaylistParser() {
            r1 = this;
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser r0 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser
            boolean r1 = r1.persistentEncryptionKey
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    public com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> createPlaylistParser(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r2) {
            r1 = this;
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser r0 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser
            boolean r1 = r1.persistentEncryptionKey
            r0.<init>(r2, r1)
            return r0
    }
}
