package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVEqualizerProxy {
    boolean audioEffectsEnabled();

    void destroy();

    void enableAudioEffects(boolean r1);

    int getBassBoostStrength();

    int getCurrentPresetIdx();

    java.util.List<com.apple.android.music.playback.renderer.equalizer.EqualizerPreset> getEqualizerPresets();

    com.apple.android.music.playback.renderer.equalizer.FrequencyBand getFrequencyBandByIdx(int r1);

    java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> getFrequencyBands();

    boolean isBassBoostSupported();

    boolean isEqualizerSupported();

    boolean isSurroundSoundSupported();

    void setBassBoostStrength(int r1);

    void setCustomEqualizerConfig(java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r1);

    void setEqualizerPreset(int r1);

    void setFrequencyBandLevel(int r1, int r2);
}
