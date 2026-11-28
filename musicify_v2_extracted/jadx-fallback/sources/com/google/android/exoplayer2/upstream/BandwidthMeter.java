package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface BandwidthMeter {

    /* JADX INFO: compiled from: MusicApp */
    public interface EventListener {
        void onBandwidthSample(int r1, long r2, long r4);
    }

    void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r2);

    long getBitrateEstimate();

    com.google.android.exoplayer2.upstream.TransferListener getTransferListener();

    void removeEventListener(com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r1);
}
