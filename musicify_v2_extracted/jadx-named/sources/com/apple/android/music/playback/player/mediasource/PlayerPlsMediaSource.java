package com.apple.android.music.playback.player.mediasource;

import android.net.Uri;
import com.apple.android.music.playback.player.PlaybackEventControl;
import com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerPlsMediaSource extends PlayerUrlStreamMediaSource implements Loader.Callback<ParsingLoadable<IPlaylist>> {
    private static final String TAG = "PlayerPlsMediaSource";
    private final PlayerDataSourceFactory dataSourceFactory;
    private final PlaybackEventControl eventControl;
    private final String flavor;
    private final Uri manifestUri;
    private TransferListener mediaTransferListener;
    private int nextStreamUrlIndexToTry;
    private IPlaylist playlist;
    private final Loader plsManifestLoadable;
    private Uri plsStreamUri;

    public PlayerPlsMediaSource(String str, Uri uri, PlayerDataSourceFactory playerDataSourceFactory, String str2, PlaybackEventControl playbackEventControl, MediaSourcePrepareListener mediaSourcePrepareListener) {
        super(str, uri, playerDataSourceFactory, str2, playbackEventControl, mediaSourcePrepareListener);
        this.manifestUri = uri;
        this.dataSourceFactory = playerDataSourceFactory;
        this.flavor = str2;
        this.eventControl = playbackEventControl;
        this.plsManifestLoadable = new Loader("PlsPlaylistTracker:MasterPlaylist");
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j10) {
        return new PlayerPlsMediaPeriod(this.url, mediaPeriodId, this.flavor, createPeriodUpstream(mediaPeriodId, allocator, j10), this.eventControl, this);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource
    public void createUpstreamSourceInternal(Uri uri, TransferListener transferListener) {
        this.mediaTransferListener = transferListener;
        if (this.plsStreamUri != null) {
            super.createUpstreamSourceInternal(uri, transferListener);
            return;
        }
        this.plsManifestLoadable.startLoading(new ParsingLoadable(this.dataSourceFactory.createDataSource(), this.manifestUri, 4, new PlsPlaylistParser()), this, 1);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.plsManifestLoadable.maybeThrowError();
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        ((PlayerPlsMediaPeriod) mediaPeriod).release();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(MediaSource.MediaSourceCaller mediaSourceCaller) {
        super.releaseSource(mediaSourceCaller);
        this.plsManifestLoadable.release();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public void onLoadCanceled(ParsingLoadable parsingLoadable, long j10, long j11, boolean z10) {
        String str = TAG;
        StringBuilder sbM3021g = C1787a.m3021g(j10, "onLoadCanceled ", " ");
        sbM3021g.append(j11);
        sbM3021g.append(" ");
        sbM3021g.append(z10);
        Log.m20256w(str, sbM3021g.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public void onLoadCompleted(ParsingLoadable<IPlaylist> parsingLoadable, long j10, long j11) {
        IPlaylist result = parsingLoadable.getResult();
        this.playlist = result;
        String streamUrl = result.getStreamUrl(0);
        if (streamUrl == null) {
            Log.m20252e(TAG, "No stream in playlist!");
            return;
        }
        this.plsStreamUri = Uri.parse(streamUrl);
        Log.m20254i(TAG, "Trying first stream (@" + this.nextStreamUrlIndexToTry + ") " + this.plsStreamUri.toString() + " ... ");
        super.createUpstreamSourceInternal(this.plsStreamUri, this.mediaTransferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public Loader.LoadErrorAction onLoadError(ParsingLoadable<IPlaylist> parsingLoadable, long j10, long j11, IOException iOException, int i10) {
        HttpDataSource.HttpDataSourceException httpDataSourceException;
        DataSpec dataSpec;
        Uri uri;
        String str = TAG;
        Log.m20252e(str, "onLoadError() at index: " + this.nextStreamUrlIndexToTry + " error: " + iOException.toString());
        if ((iOException instanceof HttpDataSource.HttpDataSourceException) && (dataSpec = (httpDataSourceException = (HttpDataSource.HttpDataSourceException) iOException).dataSpec) != null && (uri = dataSpec.uri) != null && !uri.equals(this.plsStreamUri)) {
            StringBuilder sb2 = new StringBuilder("Ignore Error. Its is for another uri (");
            sb2.append(httpDataSourceException.dataSpec.uri.toString());
            sb2.append(") and not the currently loading one (");
            Uri uri2 = this.plsStreamUri;
            sb2.append(uri2 == null ? "null" : uri2.toString());
            sb2.append(")");
            Log.m20256w(str, sb2.toString());
            return Loader.DONT_RETRY;
        }
        int i11 = this.nextStreamUrlIndexToTry + 1;
        this.nextStreamUrlIndexToTry = i11;
        IPlaylist iPlaylist = this.playlist;
        String streamUrl = iPlaylist != null ? iPlaylist.getStreamUrl(i11) : null;
        if (streamUrl == null) {
            this.plsStreamUri = null;
        } else {
            this.plsStreamUri = Uri.parse(streamUrl);
        }
        if (this.plsStreamUri == null) {
            this.nextStreamUrlIndexToTry = 0;
            Log.m20256w(str, "Exhausted all streams (@" + this.nextStreamUrlIndexToTry + "), giving up until used taps Play again. " + iOException.toString());
        } else {
            Log.m20254i(str, "Trying next stream (@" + this.nextStreamUrlIndexToTry + ") " + this.plsStreamUri.toString() + " ... " + iOException.toString());
            super.createUpstreamSourceInternal(this.plsStreamUri, this.mediaTransferListener);
        }
        return Loader.DONT_RETRY;
    }
}
