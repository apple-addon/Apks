package com.google.android.exoplayer2.source.ads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AdsLoader {

    /* JADX INFO: compiled from: MusicApp */
    public interface AdViewProvider {
        android.view.View[] getAdOverlayViews();

        android.view.ViewGroup getAdViewGroup();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface EventListener {
        default void onAdClicked() {
                r0 = this;
                return
        }

        default void onAdLoadError(com.google.android.exoplayer2.source.ads.AdsMediaSource.AdLoadException r1, com.google.android.exoplayer2.upstream.DataSpec r2) {
                r0 = this;
                return
        }

        default void onAdPlaybackState(com.google.android.exoplayer2.source.ads.AdPlaybackState r1) {
                r0 = this;
                return
        }

        default void onAdTapped() {
                r0 = this;
                return
        }
    }

    void handlePrepareError(int r1, int r2, java.io.IOException r3);

    void release();

    void setPlayer(com.google.android.exoplayer2.Player r1);

    void setSupportedContentTypes(int... r1);

    void start(com.google.android.exoplayer2.source.ads.AdsLoader.EventListener r1, com.google.android.exoplayer2.source.ads.AdsLoader.AdViewProvider r2);

    void stop();
}
