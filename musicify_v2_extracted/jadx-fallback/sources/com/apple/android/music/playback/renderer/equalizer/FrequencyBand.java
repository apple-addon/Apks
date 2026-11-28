package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface FrequencyBand extends java.io.Serializable {
    int getFrequency();

    int getIdx();

    int getLevel();

    int getMaxLevel();

    int getMinLevel();

    void setLevel(int r1);
}
