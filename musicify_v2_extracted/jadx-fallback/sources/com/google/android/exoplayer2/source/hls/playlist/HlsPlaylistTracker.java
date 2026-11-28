package com.google.android.exoplayer2.source.hls.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface HlsPlaylistTracker {

    /* JADX INFO: compiled from: MusicApp */
    public interface Factory {
        com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker createTracker(com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface PlaylistEventListener {
        void onPlaylistChanged();

        boolean onPlaylistError(android.net.Uri r1, long r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaylistResetException extends java.io.IOException {
        public final android.net.Uri url;

        public PlaylistResetException(android.net.Uri r1) {
                r0 = this;
                r0.<init>()
                r0.url = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaylistStuckException extends java.io.IOException {
        public final android.net.Uri url;

        public PlaylistStuckException(android.net.Uri r1) {
                r0 = this;
                r0.<init>()
                r0.url = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface PrimaryPlaylistListener {
        void onPrimaryPlaylistRefreshed(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r1);
    }

    void addListener(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener r1);

    long getInitialStartTimeUs();

    com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist getMasterPlaylist();

    com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist getPlaylistSnapshot(android.net.Uri r1, boolean r2);

    boolean isLive();

    boolean isSnapshotValid(android.net.Uri r1);

    void maybeThrowPlaylistRefreshError(android.net.Uri r1) throws java.io.IOException;

    void maybeThrowPrimaryPlaylistRefreshError() throws java.io.IOException;

    void refreshPlaylist(android.net.Uri r1);

    void removeListener(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener r1);

    void start(android.net.Uri r1, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r2, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener r3);

    void stop();
}
