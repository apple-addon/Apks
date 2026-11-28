package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerPlsMediaSource extends com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource implements com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.upstream.ParsingLoadable<com.apple.android.music.playback.player.mediasource.IPlaylist>> {
    private static final java.lang.String TAG = "PlayerPlsMediaSource";
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String flavor;
    private final android.net.Uri manifestUri;
    private com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;
    private int nextStreamUrlIndexToTry;
    private com.apple.android.music.playback.player.mediasource.IPlaylist playlist;
    private final com.google.android.exoplayer2.upstream.Loader plsManifestLoadable;
    private android.net.Uri plsStreamUri;

    public PlayerPlsMediaSource(java.lang.String r1, android.net.Uri r2, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r3, java.lang.String r4, com.apple.android.music.playback.player.PlaybackEventControl r5, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.manifestUri = r2
            r0.dataSourceFactory = r3
            r0.flavor = r4
            r0.eventControl = r5
            com.google.android.exoplayer2.upstream.Loader r1 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r2 = "PlsPlaylistTracker:MasterPlaylist"
            r1.<init>(r2)
            r0.plsManifestLoadable = r1
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8, com.google.android.exoplayer2.upstream.Allocator r9, long r10) {
            r7 = this;
            com.apple.android.music.playback.player.mediasource.PlayerPlsMediaPeriod r0 = new com.apple.android.music.playback.player.mediasource.PlayerPlsMediaPeriod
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
            android.net.Uri r0 = r3.plsStreamUri
            if (r0 != 0) goto L20
            com.apple.android.music.playback.player.mediasource.PlsPlaylistParser r4 = new com.apple.android.music.playback.player.mediasource.PlsPlaylistParser
            r4.<init>()
            com.google.android.exoplayer2.upstream.ParsingLoadable r5 = new com.google.android.exoplayer2.upstream.ParsingLoadable
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r0 = r3.dataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.createDataSource()
            android.net.Uri r1 = r3.manifestUri
            r2 = 4
            r5.<init>(r0, r1, r2, r4)
            com.google.android.exoplayer2.upstream.Loader r4 = r3.plsManifestLoadable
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
            com.google.android.exoplayer2.upstream.Loader r0 = r1.plsManifestLoadable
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

    public void onLoadCanceled(com.google.android.exoplayer2.upstream.ParsingLoadable r2, long r3, long r5, boolean r7) {
            r1 = this;
            java.lang.String r1 = com.apple.android.music.playback.player.mediasource.PlayerPlsMediaSource.TAG
            java.lang.String r2 = "onLoadCanceled "
            java.lang.String r0 = " "
            java.lang.StringBuilder r2 = H.C1151a.g(r3, r2, r0)
            r2.append(r5)
            r2.append(r0)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r2)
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
            if (r1 != 0) goto L17
            java.lang.String r0 = com.apple.android.music.playback.player.mediasource.PlayerPlsMediaSource.TAG
            java.lang.String r1 = "No stream in playlist!"
            com.google.android.exoplayer2.util.Log.e(r0, r1)
            return
        L17:
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r0.plsStreamUri = r1
            java.lang.String r1 = com.apple.android.music.playback.player.mediasource.PlayerPlsMediaSource.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Trying first stream (@"
            r2.<init>(r3)
            int r3 = r0.nextStreamUrlIndexToTry
            r2.append(r3)
            java.lang.String r3 = ") "
            r2.append(r3)
            android.net.Uri r3 = r0.plsStreamUri
            java.lang.String r3 = r3.toString()
            r2.append(r3)
            java.lang.String r3 = " ... "
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.i(r1, r2)
            android.net.Uri r1 = r0.plsStreamUri
            com.google.android.exoplayer2.upstream.TransferListener r2 = r0.mediaTransferListener
            super.createUpstreamSourceInternal(r1, r2)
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
            java.lang.String r1 = com.apple.android.music.playback.player.mediasource.PlayerPlsMediaSource.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onLoadError() at index: "
            r2.<init>(r3)
            int r3 = r0.nextStreamUrlIndexToTry
            r2.append(r3)
            java.lang.String r3 = " error: "
            r2.append(r3)
            java.lang.String r3 = r6.toString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r2)
            boolean r2 = r6 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException
            if (r2 == 0) goto L6c
            r2 = r6
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r2 = (com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException) r2
            com.google.android.exoplayer2.upstream.DataSpec r3 = r2.dataSpec
            if (r3 == 0) goto L6c
            android.net.Uri r3 = r3.uri
            if (r3 == 0) goto L6c
            android.net.Uri r4 = r0.plsStreamUri
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L6c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Ignore Error. Its is for another uri ("
            r3.<init>(r4)
            com.google.android.exoplayer2.upstream.DataSpec r2 = r2.dataSpec
            android.net.Uri r2 = r2.uri
            java.lang.String r2 = r2.toString()
            r3.append(r2)
            java.lang.String r2 = ") and not the currently loading one ("
            r3.append(r2)
            android.net.Uri r0 = r0.plsStreamUri
            if (r0 != 0) goto L56
            java.lang.String r0 = "null"
            goto L5a
        L56:
            java.lang.String r0 = r0.toString()
        L5a:
            r3.append(r0)
            java.lang.String r0 = ")"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r0)
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            return r0
        L6c:
            int r2 = r0.nextStreamUrlIndexToTry
            int r2 = r2 + 1
            r0.nextStreamUrlIndexToTry = r2
            com.apple.android.music.playback.player.mediasource.IPlaylist r3 = r0.playlist
            r4 = 0
            if (r3 == 0) goto L7c
            java.lang.String r2 = r3.getStreamUrl(r2)
            goto L7d
        L7c:
            r2 = r4
        L7d:
            if (r2 != 0) goto L82
            r0.plsStreamUri = r4
            goto L88
        L82:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r0.plsStreamUri = r2
        L88:
            android.net.Uri r2 = r0.plsStreamUri
            if (r2 != 0) goto Laf
            r2 = 0
            r0.nextStreamUrlIndexToTry = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Exhausted all streams (@"
            r2.<init>(r3)
            int r0 = r0.nextStreamUrlIndexToTry
            r2.append(r0)
            java.lang.String r0 = "), giving up until used taps Play again. "
            r2.append(r0)
            java.lang.String r0 = r6.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r0)
            goto Le3
        Laf:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Trying next stream (@"
            r2.<init>(r3)
            int r3 = r0.nextStreamUrlIndexToTry
            r2.append(r3)
            java.lang.String r3 = ") "
            r2.append(r3)
            android.net.Uri r3 = r0.plsStreamUri
            java.lang.String r3 = r3.toString()
            r2.append(r3)
            java.lang.String r3 = " ... "
            r2.append(r3)
            java.lang.String r3 = r6.toString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.i(r1, r2)
            android.net.Uri r1 = r0.plsStreamUri
            com.google.android.exoplayer2.upstream.TransferListener r2 = r0.mediaTransferListener
            super.createUpstreamSourceInternal(r1, r2)
        Le3:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            return r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.PlayerPlsMediaPeriod r1 = (com.apple.android.music.playback.player.mediasource.PlayerPlsMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            super.releaseSource(r1)
            com.google.android.exoplayer2.upstream.Loader r0 = r0.plsManifestLoadable
            r0.release()
            return
    }
}
