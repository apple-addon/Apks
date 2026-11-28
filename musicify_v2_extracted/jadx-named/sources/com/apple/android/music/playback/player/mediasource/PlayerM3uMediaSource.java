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
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerM3uMediaSource extends PlayerUrlStreamMediaSource implements Loader.Callback<ParsingLoadable<IPlaylist>> {
    private static final String TAG = "PlayerM3uMediaSource";
    private final PlayerDataSourceFactory dataSourceFactory;
    private final PlaybackEventControl eventControl;
    private final String flavor;
    private final Loader m3uManifestLoadable;
    private Uri m3uStreamUri;
    private final Uri manifestUri;
    private TransferListener mediaTransferListener;
    private int nextStreamUrlIndexToTry;
    private IPlaylist playlist;

    public PlayerM3uMediaSource(String str, Uri uri, PlayerDataSourceFactory playerDataSourceFactory, String str2, PlaybackEventControl playbackEventControl, MediaSourcePrepareListener mediaSourcePrepareListener) {
        super(str, uri, playerDataSourceFactory, str2, playbackEventControl, mediaSourcePrepareListener);
        this.m3uStreamUri = null;
        this.manifestUri = uri;
        this.dataSourceFactory = playerDataSourceFactory;
        this.flavor = str2;
        this.eventControl = playbackEventControl;
        this.m3uManifestLoadable = new Loader("M3uPlaylistTracker:MasterPlaylist");
        this.nextStreamUrlIndexToTry = 0;
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j10) {
        return new PlayerM3uMediaPeriod(this.url, mediaPeriodId, this.flavor, createPeriodUpstream(mediaPeriodId, allocator, j10), this.eventControl, this);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource
    public void createUpstreamSourceInternal(Uri uri, TransferListener transferListener) {
        this.mediaTransferListener = transferListener;
        Uri uri2 = this.m3uStreamUri;
        if (uri2 != null) {
            super.createUpstreamSourceInternal(uri2, transferListener);
            return;
        }
        this.m3uManifestLoadable.startLoading(new ParsingLoadable(this.dataSourceFactory.createDataSource(), this.manifestUri, 4, new M3uPlaylistParser()), this, 1);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.m3uManifestLoadable.maybeThrowError();
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public void onLoadCanceled(ParsingLoadable parsingLoadable, long j10, long j11, boolean z10) {
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        ((PlayerM3uMediaPeriod) mediaPeriod).release();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(MediaSource.MediaSourceCaller mediaSourceCaller) {
        super.releaseSource(mediaSourceCaller);
        this.m3uManifestLoadable.release();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public void onLoadCompleted(ParsingLoadable<IPlaylist> parsingLoadable, long j10, long j11) {
        IPlaylist result = parsingLoadable.getResult();
        this.playlist = result;
        String streamUrl = result.getStreamUrl(0);
        if (streamUrl == null) {
            return;
        }
        Uri uri = Uri.parse(streamUrl);
        this.m3uStreamUri = uri;
        uri.toString();
        createUpstreamSourceInternal(this.m3uStreamUri, this.mediaTransferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public Loader.LoadErrorAction onLoadError(ParsingLoadable<IPlaylist> parsingLoadable, long j10, long j11, IOException iOException, int i10) {
        HttpDataSource.HttpDataSourceException httpDataSourceException;
        DataSpec dataSpec;
        Uri uri;
        iOException.toString();
        if ((iOException instanceof HttpDataSource.HttpDataSourceException) && (dataSpec = (httpDataSourceException = (HttpDataSource.HttpDataSourceException) iOException).dataSpec) != null && (uri = dataSpec.uri) != null && !uri.equals(this.m3uStreamUri)) {
            httpDataSourceException.dataSpec.uri.toString();
            Uri uri2 = this.m3uStreamUri;
            if (uri2 != null) {
                uri2.toString();
            }
            return Loader.DONT_RETRY;
        }
        int i11 = this.nextStreamUrlIndexToTry + 1;
        this.nextStreamUrlIndexToTry = i11;
        String streamUrl = this.playlist.getStreamUrl(i11);
        if (streamUrl == null) {
            this.m3uStreamUri = null;
        } else {
            this.m3uStreamUri = Uri.parse(streamUrl);
        }
        Uri uri3 = this.m3uStreamUri;
        if (uri3 == null) {
            this.nextStreamUrlIndexToTry = 0;
            iOException.toString();
        } else {
            uri3.toString();
            iOException.toString();
            super.createUpstreamSourceInternal(this.m3uStreamUri, this.mediaTransferListener);
        }
        return Loader.DONT_RETRY;
    }
}
