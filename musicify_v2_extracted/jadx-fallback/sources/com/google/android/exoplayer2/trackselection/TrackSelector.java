package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class TrackSelector {
    private com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
    private com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener listener;

    /* JADX INFO: compiled from: MusicApp */
    public interface InvalidationListener {
        void onTrackSelectionsInvalidated();
    }

    public TrackSelector() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.google.android.exoplayer2.upstream.BandwidthMeter getBandwidthMeter() {
            r0 = this;
            com.google.android.exoplayer2.upstream.BandwidthMeter r0 = r0.bandwidthMeter
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.upstream.BandwidthMeter r0 = (com.google.android.exoplayer2.upstream.BandwidthMeter) r0
            return r0
    }

    public final void init(com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener r1, com.google.android.exoplayer2.upstream.BandwidthMeter r2) {
            r0 = this;
            r0.listener = r1
            r0.bandwidthMeter = r2
            return
    }

    public final void invalidate() {
            r0 = this;
            com.google.android.exoplayer2.trackselection.TrackSelector$InvalidationListener r0 = r0.listener
            if (r0 == 0) goto L7
            r0.onTrackSelectionsInvalidated()
        L7:
            return
    }

    public abstract void onSelectionActivated(java.lang.Object r1);

    public abstract com.google.android.exoplayer2.trackselection.TrackSelectorResult selectTracks(com.google.android.exoplayer2.RendererCapabilities[] r1, com.google.android.exoplayer2.source.TrackGroupArray r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, com.google.android.exoplayer2.Timeline r4) throws com.google.android.exoplayer2.ExoPlaybackException;
}
