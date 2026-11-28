package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerM3uMediaSource extends com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource implements com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.upstream.ParsingLoadable<com.apple.android.music.playback.player.mediasource.IPlaylist>> {
    private static final java.lang.String TAG = "PlayerM3uMediaSource";
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String flavor;
    private final com.google.android.exoplayer2.upstream.Loader m3uManifestLoadable;
    private android.net.Uri m3uStreamUri;
    private final android.net.Uri manifestUri;
    private com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;
    private int nextStreamUrlIndexToTry;
    private com.apple.android.music.playback.player.mediasource.IPlaylist playlist;

    public PlayerM3uMediaSource(java.lang.String r1, android.net.Uri r2, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r3, java.lang.String r4, com.apple.android.music.playback.player.PlaybackEventControl r5, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = 0
            r0.m3uStreamUri = r1
            r0.manifestUri = r2
            r0.dataSourceFactory = r3
            r0.flavor = r4
            r0.eventControl = r5
            com.google.android.exoplayer2.upstream.Loader r1 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r2 = "M3uPlaylistTracker:MasterPlaylist"
            r1.<init>(r2)
            r0.m3uManifestLoadable = r1
            r1 = 0
            r0.nextStreamUrlIndexToTry = r1
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8, com.google.android.exoplayer2.upstream.Allocator r9, long r10) {
            r7 = this;
            com.apple.android.music.playback.player.mediasource.PlayerM3uMediaPeriod r0 = new com.apple.android.music.playback.player.mediasource.PlayerM3uMediaPeriod
            java.lang.String r1 = r7.url
            java.lang.String r3 = r7.flavor
            com.google.android.exoplayer2.source.MediaPeriod r4 = r7.createPeriodUpstream(r8, r9, r10)
            com.apple.android.music.playback.player.PlaybackEventControl r5 = r7.eventControl
            r6 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource
    public void createUpstreamSourceInternal(android.net.Uri r4, com.google.android.exoplayer2.upstream.TransferListener r5) {
            r3 = this;
            r3.mediaTransferListener = r5
            android.net.Uri r4 = r3.m3uStreamUri
            if (r4 != 0) goto L20
            com.apple.android.music.playback.player.mediasource.M3uPlaylistParser r4 = new com.apple.android.music.playback.player.mediasource.M3uPlaylistParser
            r4.<init>()
            com.google.android.exoplayer2.upstream.ParsingLoadable r5 = new com.google.android.exoplayer2.upstream.ParsingLoadable
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r0 = r3.dataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.createDataSource()
            android.net.Uri r1 = r3.manifestUri
            r2 = 4
            r5.<init>(r0, r1, r2, r4)
            com.google.android.exoplayer2.upstream.Loader r4 = r3.m3uManifestLoadable
            r0 = 1
            r4.startLoading(r5, r3, r0)
            return
        L20:
            super.createUpstreamSourceInternal(r4, r5)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r1.m3uManifestLoadable
            r0.maybeThrowError()
            super.maybeThrowSourceInfoRefreshError()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
            r0.onLoadCanceled(r1, r2, r4, r6)
            return
    }

    public void onLoadCanceled(com.google.android.exoplayer2.upstream.ParsingLoadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCompleted(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4) {
            r0 = this;
            com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
            r0.onLoadCompleted(r1, r2, r4)
            return
    }

    public void onLoadCompleted(com.google.android.exoplayer2.upstream.ParsingLoadable<com.apple.android.music.playback.player.mediasource.IPlaylist> r1, long r2, long r4) {
            r0 = this;
            java.lang.Object r1 = r1.getResult()
            com.apple.android.music.playback.player.mediasource.IPlaylist r1 = (com.apple.android.music.playback.player.mediasource.IPlaylist) r1
            r0.playlist = r1
            r2 = 0
            java.lang.String r1 = r1.getStreamUrl(r2)
            if (r1 != 0) goto L10
            return
        L10:
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r0.m3uStreamUri = r1
            r1.toString()
            android.net.Uri r1 = r0.m3uStreamUri
            com.google.android.exoplayer2.upstream.TransferListener r2 = r0.mediaTransferListener
            r0.createUpstreamSourceInternal(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, java.io.IOException r6, int r7) {
            r0 = this;
            com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = r0.onLoadError(r1, r2, r4, r6, r7)
            return r0
    }

    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.ParsingLoadable<com.apple.android.music.playback.player.mediasource.IPlaylist> r1, long r2, long r4, java.io.IOException r6, int r7) {
            r0 = this;
            r6.toString()
            boolean r1 = r6 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException
            if (r1 == 0) goto L2c
            r1 = r6
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r1 = (com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException) r1
            com.google.android.exoplayer2.upstream.DataSpec r2 = r1.dataSpec
            if (r2 == 0) goto L2c
            android.net.Uri r2 = r2.uri
            if (r2 == 0) goto L2c
            android.net.Uri r3 = r0.m3uStreamUri
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2c
            com.google.android.exoplayer2.upstream.DataSpec r1 = r1.dataSpec
            android.net.Uri r1 = r1.uri
            r1.toString()
            android.net.Uri r0 = r0.m3uStreamUri
            if (r0 != 0) goto L26
            goto L29
        L26:
            r0.toString()
        L29:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            return r0
        L2c:
            int r1 = r0.nextStreamUrlIndexToTry
            int r1 = r1 + 1
            r0.nextStreamUrlIndexToTry = r1
            com.apple.android.music.playback.player.mediasource.IPlaylist r2 = r0.playlist
            java.lang.String r1 = r2.getStreamUrl(r1)
            if (r1 != 0) goto L3e
            r1 = 0
            r0.m3uStreamUri = r1
            goto L44
        L3e:
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r0.m3uStreamUri = r1
        L44:
            android.net.Uri r1 = r0.m3uStreamUri
            if (r1 != 0) goto L4f
            r1 = 0
            r0.nextStreamUrlIndexToTry = r1
            r6.toString()
            goto L5c
        L4f:
            r1.toString()
            r6.toString()
            android.net.Uri r1 = r0.m3uStreamUri
            com.google.android.exoplayer2.upstream.TransferListener r2 = r0.mediaTransferListener
            super.createUpstreamSourceInternal(r1, r2)
        L5c:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            return r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.PlayerM3uMediaPeriod r1 = (com.apple.android.music.playback.player.mediasource.PlayerM3uMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            super.releaseSource(r1)
            com.google.android.exoplayer2.upstream.Loader r0 = r0.m3uManifestLoadable
            r0.release()
            return
    }
}
