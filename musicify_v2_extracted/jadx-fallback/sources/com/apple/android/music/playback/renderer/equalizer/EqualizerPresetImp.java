package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EqualizerPresetImp implements com.apple.android.music.playback.renderer.equalizer.EqualizerPreset {
    private int idx;
    private java.lang.String name;

    public EqualizerPresetImp(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.idx = r1
            r0.name = r2
            return
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerPreset
    public int getIdx() {
            r0 = this;
            int r0 = r0.idx
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerPreset
    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }
}
