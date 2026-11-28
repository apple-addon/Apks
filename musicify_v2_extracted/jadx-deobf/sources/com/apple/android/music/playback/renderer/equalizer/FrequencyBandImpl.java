package com.apple.android.music.playback.renderer.equalizer;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FrequencyBandImpl implements FrequencyBand, Externalizable {
    public static final int VERSION_CODE = 1;
    private int freq;
    private int idx;
    private int level;
    private int maxLevel;
    private int minLevel;

    public FrequencyBandImpl() {
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getFrequency() {
        return this.freq;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getIdx() {
        return this.idx;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getLevel() {
        return this.level;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getMaxLevel() {
        return this.maxLevel;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public int getMinLevel() {
        return this.minLevel;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        this.idx = objectInput.readInt();
        this.freq = objectInput.readInt();
        this.level = objectInput.readInt();
        this.minLevel = objectInput.readInt();
        this.maxLevel = objectInput.readInt();
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.FrequencyBand
    public void setLevel(int i10) {
        this.level = i10;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeInt(this.idx);
        objectOutput.writeInt(this.freq);
        objectOutput.writeInt(this.level);
        objectOutput.writeInt(this.minLevel);
        objectOutput.writeInt(this.maxLevel);
    }

    public FrequencyBandImpl(int i10, int i11, int i12, int i13, int i14) {
        this.idx = i10;
        this.freq = i11;
        this.level = i12;
        this.minLevel = i13;
        this.maxLevel = i14;
    }
}
