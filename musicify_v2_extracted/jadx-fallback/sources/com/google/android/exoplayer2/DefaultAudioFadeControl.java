package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultAudioFadeControl implements com.google.android.exoplayer2.AudioFadeControl {
    private static final long DEFAULT_MAX_DURATION = 12000000;
    private static final long DEFAULT_MIN_DURATION = 0;
    private boolean crossFadeEnabled;
    private boolean crossFadeInProgress;
    private final long maxDuration;
    private final long minDuration;
    private boolean pauseResumeEnabled;
    private boolean seamlessTransitionEnabled;

    public DefaultAudioFadeControl() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.minDuration = r0
            r0 = 12000000(0xb71b00, double:5.9287878E-317)
            r2.maxDuration = r0
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean canFadeBetweenPeriods(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void doCrossFade(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2, long r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeDuration() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public com.google.android.exoplayer2.AudioFadeControl.FadePhase getCrossFadePhase() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeInRendererIndex() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeOutRendererIndex() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean isCrossFadeEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean isCrossFadeInProgress() {
            r0 = this;
            boolean r0 = r0.crossFadeInProgress
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void maybeDoFadeOut(com.google.android.exoplayer2.MediaPeriodHolder r1, long r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean maybeStartCrossFading(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2, long r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void pauseFadeOut() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void prepareForCrossFade(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void reset() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void resumeFadeOut() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void setCrossFadeDuration(int r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void setCrossFadeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void setFadeAudioEffect(com.google.android.exoplayer2.AudioFadeControl.FadeType r1, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r2) {
            r0 = this;
            return
    }
}
