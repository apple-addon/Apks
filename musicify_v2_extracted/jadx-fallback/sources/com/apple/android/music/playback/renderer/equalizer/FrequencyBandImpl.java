package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FrequencyBandImpl implements com.apple.android.music.playback.renderer.equalizer.FrequencyBand, java.io.Externalizable {
    public static final int VERSION_CODE = 1;
    private int freq;
    private int idx;
    private int level;
    private int maxLevel;
    private int minLevel;

    public FrequencyBandImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    public FrequencyBandImpl(int r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.idx = r1
            r0.freq = r2
            r0.level = r3
            r0.minLevel = r4
            r0.maxLevel = r5
            return
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getFrequency() {
            r0 = this;
            int r0 = r0.freq
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getIdx() {
            r0 = this;
            int r0 = r0.idx
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getLevel() {
            r0 = this;
            int r0 = r0.level
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getMaxLevel() {
            r0 = this;
            int r0 = r0.maxLevel
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getMinLevel() {
            r0 = this;
            int r0 = r0.minLevel
            return r0
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r2) throws java.io.IOException, java.lang.ClassNotFoundException {
            r1 = this;
            int r0 = r2.readInt()
            r1.idx = r0
            int r0 = r2.readInt()
            r1.freq = r0
            int r0 = r2.readInt()
            r1.level = r0
            int r0 = r2.readInt()
            r1.minLevel = r0
            int r2 = r2.readInt()
            r1.maxLevel = r2
            return
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public void setLevel(int r1) {
            r0 = this;
            r0.level = r1
            return
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) throws java.io.IOException {
            r1 = this;
            int r0 = r1.idx
            r2.writeInt(r0)
            int r0 = r1.freq
            r2.writeInt(r0)
            int r0 = r1.level
            r2.writeInt(r0)
            int r0 = r1.minLevel
            r2.writeInt(r0)
            int r1 = r1.maxLevel
            r2.writeInt(r1)
            return
    }
}
