package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface EqualizerConfig {
    int getBassBoost();

    int getCurrentPresetIdx();

    java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> getCustomConfig();

    int getSurroundSound();

    boolean isCustomConfig();

    boolean isEnabled();
}
