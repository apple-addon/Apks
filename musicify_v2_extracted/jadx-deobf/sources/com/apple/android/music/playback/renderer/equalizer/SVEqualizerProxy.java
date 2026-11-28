package com.apple.android.music.playback.renderer.equalizer;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVEqualizerProxy {
    boolean audioEffectsEnabled();

    void destroy();

    void enableAudioEffects(boolean z10);

    int getBassBoostStrength();

    int getCurrentPresetIdx();

    List<EqualizerPreset> getEqualizerPresets();

    FrequencyBand getFrequencyBandByIdx(int i10);

    List<FrequencyBand> getFrequencyBands();

    boolean isBassBoostSupported();

    boolean isEqualizerSupported();

    boolean isSurroundSoundSupported();

    void setBassBoostStrength(int i10);

    void setCustomEqualizerConfig(List<FrequencyBand> list);

    void setEqualizerPreset(int i10);

    void setFrequencyBandLevel(int i10, int i11);
}
