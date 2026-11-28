package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SVEqualizer {
    private com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy proxy;

    public SVEqualizer(com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r1) {
            r0 = this;
            r0.<init>()
            r0.proxy = r1
            return
    }

    public boolean audioEffectsEnabled() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            boolean r0 = r0.audioEffectsEnabled()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public void destroy() {
            r1 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r1.proxy
            if (r0 == 0) goto La
            r0.destroy()
            r0 = 0
            r1.proxy = r0
        La:
            return
    }

    public void enableAudioEffects(boolean r1) {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L7
            r0.enableAudioEffects(r1)
        L7:
            return
    }

    public int getBassBoostStrength() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            int r0 = r0.getBassBoostStrength()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public int getCurrentPresetIdx() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            int r0 = r0.getCurrentPresetIdx()
            return r0
        L9:
            r0 = -1
            return r0
    }

    public java.util.List<com.apple.android.music.playback.renderer.equalizer.EqualizerPreset> getEqualizerPresets() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            java.util.List r0 = r0.getEqualizerPresets()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public com.apple.android.music.playback.renderer.equalizer.FrequencyBand getFrequencyBandByIdx(int r1) {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r0 = r0.getFrequencyBandByIdx(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    public java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> getFrequencyBands() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            java.util.List r0 = r0.getFrequencyBands()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public boolean isBassBoostSupported() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            boolean r0 = r0.isBassBoostSupported()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public boolean isEqualizerSupported() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            boolean r0 = r0.isEqualizerSupported()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public boolean isSurroundSoundSupported() {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L9
            boolean r0 = r0.isSurroundSoundSupported()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public void setBassBoostStrength(int r1) {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L7
            r0.setBassBoostStrength(r1)
        L7:
            return
    }

    public void setCustomEqualizerConfig(java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r1) {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L7
            r0.setCustomEqualizerConfig(r1)
        L7:
            return
    }

    public void setEqualizerPreset(int r1) {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L7
            r0.setEqualizerPreset(r1)
        L7:
            return
    }

    public void setFrequencyBandLevel(int r1, int r2) {
            r0 = this;
            com.apple.android.music.playback.renderer.equalizer.SVEqualizerProxy r0 = r0.proxy
            if (r0 == 0) goto L7
            r0.setFrequencyBandLevel(r1, r2)
        L7:
            return
    }
}
