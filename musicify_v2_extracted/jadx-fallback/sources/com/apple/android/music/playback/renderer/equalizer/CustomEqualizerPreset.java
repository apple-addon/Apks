package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomEqualizerPreset implements com.apple.android.music.playback.renderer.equalizer.EqualizerPreset {
    private java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> frequencyBands;
    private final java.lang.String name;

    public CustomEqualizerPreset(java.lang.String r1, java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r2) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            r0.frequencyBands = r2
            return
    }

    public java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> getFrequencyBands() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r0 = r0.frequencyBands
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerPreset
    public int getIdx() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerPreset
    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }
}
