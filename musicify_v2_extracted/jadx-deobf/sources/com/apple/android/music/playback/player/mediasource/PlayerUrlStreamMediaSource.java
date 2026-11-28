package com.apple.android.music.playback.player.mediasource;

import android.net.Uri;
import android.os.Handler;
import com.apple.android.music.playback.player.PlaybackEventControl;
import com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerUrlStreamMediaSource implements MediaSource, MediaSource.MediaSourceCaller, MediaPeriodPrepareListener {
    private final PlayerDataSourceFactory dataSourceFactory;
    private final PlaybackEventControl eventControl;
    private final String flavor;
    private final MediaSourcePrepareListener listener;
    private final Uri manifestUri;
    private MediaSource.MediaSourceCaller mediaSourceCaller;
    private MediaSource mediaSourceUpstream;
    protected final String url;

    public PlayerUrlStreamMediaSource(String str, Uri uri, PlayerDataSourceFactory playerDataSourceFactory, String str2, PlaybackEventControl playbackEventControl, MediaSourcePrepareListener mediaSourcePrepareListener) {
        this.url = str;
        this.manifestUri = uri;
        this.dataSourceFactory = playerDataSourceFactory;
        this.flavor = str2;
        this.eventControl = playbackEventControl;
        this.listener = mediaSourcePrepareListener;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j10) {
        return new PlayerUrlStreamMediaPeriod(this.url, mediaPeriodId, this.flavor, createPeriodUpstream(mediaPeriodId, allocator, j10), this.eventControl, this);
    }

    public MediaPeriod createPeriodUpstream(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j10) {
        MediaSource mediaSource = this.mediaSourceUpstream;
        if (mediaSource == null) {
            return null;
        }
        return mediaSource.createPeriod(mediaPeriodId, allocator, j10);
    }

    public void createUpstreamSourceInternal(Uri uri, TransferListener transferListener) {
        ProgressiveMediaSource progressiveMediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(this.dataSourceFactory, new DefaultExtractorsFactory().setTsExtractorMode(0)).setLoadErrorHandlingPolicy(new DefaultLoadErrorHandlingPolicy(3)).setContinueLoadingCheckIntervalBytes(1048576).createMediaSource(uri);
        this.mediaSourceUpstream = progressiveMediaSourceCreateMediaSource;
        progressiveMediaSourceCreateMediaSource.prepareSource(this, transferListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void disable(MediaSource.MediaSourceCaller mediaSourceCaller) {
        MediaSource mediaSource = this.mediaSourceUpstream;
        if (mediaSource != null) {
            mediaSource.disable(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void enable(MediaSource.MediaSourceCaller mediaSourceCaller) {
        MediaSource mediaSource = this.mediaSourceUpstream;
        if (mediaSource != null) {
            mediaSource.enable(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        MediaSource mediaSource = this.mediaSourceUpstream;
        if (mediaSource != null) {
            mediaSource.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onPeriodPrepared(MediaPeriod mediaPeriod) {
        MediaSourcePrepareListener mediaSourcePrepareListener = this.listener;
        if (mediaSourcePrepareListener == null || !(mediaPeriod instanceof PlayerUrlStreamMediaPeriod)) {
            return;
        }
        mediaSourcePrepareListener.onSourcePrepared(((PlayerUrlStreamMediaPeriod) mediaPeriod).getId());
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        MediaSource.MediaSourceCaller mediaSourceCaller = this.mediaSourceCaller;
        if (mediaSourceCaller != null) {
            mediaSourceCaller.onSourceInfoRefreshed(this, timeline);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void prepareSource(MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener) {
        this.mediaSourceCaller = mediaSourceCaller;
        createUpstreamSourceInternal(this.manifestUri, transferListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        ((PlayerUrlStreamMediaPeriod) mediaPeriod).release();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(MediaSource.MediaSourceCaller mediaSourceCaller) {
        MediaSource mediaSource = this.mediaSourceUpstream;
        if (mediaSource != null) {
            mediaSource.releaseSource(this);
        }
        this.mediaSourceUpstream = null;
        this.mediaSourceCaller = null;
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onPrepareError(IOException iOException) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void removeEventListener(MediaSourceEventListener mediaSourceEventListener) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void addEventListener(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onMediaSourceUpstreamCreated(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller) {
    }
}
