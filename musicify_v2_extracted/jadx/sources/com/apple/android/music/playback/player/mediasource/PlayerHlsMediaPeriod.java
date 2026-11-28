package com.apple.android.music.playback.player.mediasource;

import F9.g;
import android.os.Bundle;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.player.PlaybackEventControl;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerHlsMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    private static final String TAG = "PlayerHlsMediaPeriod";
    private static final MediaSource.MediaPeriodId assetPeriodId = new MediaSource.MediaPeriodId(0);
    private final String assetId;
    private final PlaybackEventControl eventControl;
    private final String flavor;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final MediaSource.MediaPeriodId f45752id;
    private final MediaPeriodPrepareListener listener;
    private MediaPeriod.Callback mediaPeriodCallback;
    private final MediaPeriod mediaPeriodUpstream;
    private final String url;

    public PlayerHlsMediaPeriod(String str, String str2, MediaSource.MediaPeriodId mediaPeriodId, String str3, MediaPeriod mediaPeriod, PlaybackEventControl playbackEventControl, MediaPeriodPrepareListener mediaPeriodPrepareListener) {
        this.assetId = str;
        this.url = str2;
        this.mediaPeriodUpstream = mediaPeriod;
        this.f45752id = mediaPeriodId;
        this.flavor = str3;
        this.eventControl = playbackEventControl;
        this.listener = mediaPeriodPrepareListener;
        ((Integer) assetPeriodId.periodUid).intValue();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j10) {
        return this.mediaPeriodUpstream.continueLoading(j10);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j10, boolean z10) {
        this.mediaPeriodUpstream.discardBuffer(j10, z10);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long j10, SeekParameters seekParameters) {
        return this.mediaPeriodUpstream.getAdjustedSeekPositionUs(j10, seekParameters);
    }

    public Bundle getAssetInfo() {
        Bundle bundleD = g.d("source", PlaybackSource.HLS_STREAMING);
        String str = this.url;
        if (str == null) {
            str = "";
        }
        bundleD.putString("url", str);
        String str2 = this.assetId;
        bundleD.putString("id", str2 != null ? str2 : "");
        return bundleD;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.mediaPeriodUpstream.getBufferedPositionUs();
    }

    public long getId() {
        return MediaPeriodUtil.getPeriodUid(this.f45752id);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.mediaPeriodUpstream.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.mediaPeriodUpstream.getTrackGroups();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.mediaPeriodUpstream.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        this.mediaPeriodUpstream.maybeThrowPrepareError();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(MediaPeriod mediaPeriod) {
        long periodUid = MediaPeriodUtil.getPeriodUid(this.f45752id);
        this.eventControl.onAssetRequestCompleted(periodUid);
        this.eventControl.onPrepareComplete(periodUid);
        MediaPeriod.Callback callback = this.mediaPeriodCallback;
        if (callback != null) {
            callback.onPrepared(this);
        }
        MediaPeriodPrepareListener mediaPeriodPrepareListener = this.listener;
        if (mediaPeriodPrepareListener != null) {
            mediaPeriodPrepareListener.onPeriodPrepared(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback callback, long j10) {
        this.mediaPeriodCallback = callback;
        try {
            long jLongValue = ((Long) this.f45752id.periodUid).longValue();
            PlaybackEventControl playbackEventControl = this.eventControl;
            String str = this.flavor;
            if (str == null) {
                str = "Unknown";
            }
            playbackEventControl.onAssetProperties(jLongValue, 0, str, null);
            this.eventControl.onAssetRequested(jLongValue);
        } catch (Exception e10) {
            e10.toString();
        }
        this.mediaPeriodUpstream.prepare(this, j10);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return this.mediaPeriodUpstream.readDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j10) {
        this.mediaPeriodUpstream.reevaluateBuffer(j10);
    }

    public void release() {
        this.mediaPeriodCallback = null;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j10) {
        return this.mediaPeriodUpstream.seekToUs(j10);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(TrackSelection[] trackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j10) {
        return this.mediaPeriodUpstream.selectTracks(trackSelectionArr, zArr, sampleStreamArr, zArr2, j10);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        MediaPeriod.Callback callback = this.mediaPeriodCallback;
        if (callback != null) {
            callback.onContinueLoadingRequested(this);
        }
    }
}
