package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultAudioFadeControl implements AudioFadeControl {
    private static final long DEFAULT_MAX_DURATION = 12000000;
    private static final long DEFAULT_MIN_DURATION = 0;
    private boolean crossFadeEnabled;
    private boolean crossFadeInProgress;
    private boolean pauseResumeEnabled;
    private boolean seamlessTransitionEnabled;
    private final long minDuration = 0;
    private final long maxDuration = 12000000;

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean canFadeBetweenPeriods(MediaPeriodHolder mediaPeriodHolder, MediaPeriodHolder mediaPeriodHolder2) {
        return false;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeDuration() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public AudioFadeControl.FadePhase getCrossFadePhase() {
        return null;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeState() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeInRendererIndex() {
        return -1;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeOutRendererIndex() {
        return -1;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean isCrossFadeEnabled() {
        return false;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean isCrossFadeInProgress() {
        return this.crossFadeInProgress;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean maybeStartCrossFading(MediaPeriodHolder mediaPeriodHolder, MediaPeriodHolder mediaPeriodHolder2, long j10) {
        return false;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void pauseFadeOut() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void reset() {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void resumeFadeOut() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void setCrossFadeDuration(int i10) {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void setCrossFadeState(int i10) {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void maybeDoFadeOut(MediaPeriodHolder mediaPeriodHolder, long j10) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void prepareForCrossFade(MediaPeriodHolder mediaPeriodHolder, MediaPeriodHolder mediaPeriodHolder2) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void setFadeAudioEffect(AudioFadeControl.FadeType fadeType, AudioFadeControl.AudioFadeTransition audioFadeTransition) {
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void doCrossFade(MediaPeriodHolder mediaPeriodHolder, MediaPeriodHolder mediaPeriodHolder2, long j10) throws ExoPlaybackException {
    }
}
