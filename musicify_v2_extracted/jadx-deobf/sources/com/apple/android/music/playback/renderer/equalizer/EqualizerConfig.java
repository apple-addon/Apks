package com.apple.android.music.playback.renderer.equalizer;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface EqualizerConfig {
    int getBassBoost();

    int getCurrentPresetIdx();

    List<FrequencyBand> getCustomConfig();

    int getSurroundSound();

    boolean isCustomConfig();

    boolean isEnabled();
}
