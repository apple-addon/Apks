package com.apple.android.music.playback.renderer.equalizer;

import android.content.Context;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DefaultEqualizerConfig implements EqualizerConfig {
    private static final String TAG = "DefaultEqualizerConfig";
    private static final String configFileName = "eq_config";
    private static DefaultEqualizerConfig instance;
    private int currentPresetIdx;
    private List<FrequencyBand> customConfig;
    private MediaPlaybackPreferences sharePreferences;

    private DefaultEqualizerConfig() throws Throwable {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        this.sharePreferences = mediaPlaybackPreferences;
        this.currentPresetIdx = mediaPlaybackPreferences.getCurrentEQPresetIdx();
        initCustomConfig();
    }

    public static DefaultEqualizerConfig getInstance() {
        DefaultEqualizerConfig defaultEqualizerConfig;
        synchronized (DefaultEqualizerConfig.class) {
            try {
                if (instance == null) {
                    instance = new DefaultEqualizerConfig();
                }
                defaultEqualizerConfig = instance;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return defaultEqualizerConfig;
    }

    private void initCustomConfig() throws Throwable {
        File file = new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), configFileName);
        if (!file.exists()) {
            return;
        }
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(new FileInputStream(file));
                try {
                    objectInputStream2.readInt();
                    int i10 = objectInputStream2.readInt();
                    if (i10 > 0) {
                        this.customConfig = new ArrayList(i10);
                        for (int i11 = 0; i11 < i10; i11++) {
                            this.customConfig.add((FrequencyBand) objectInputStream2.readObject());
                        }
                    }
                    objectInputStream2.close();
                } catch (IOException unused) {
                    objectInputStream = objectInputStream2;
                    if (objectInputStream == null) {
                        return;
                    }
                    objectInputStream.close();
                } catch (ClassNotFoundException unused2) {
                    objectInputStream = objectInputStream2;
                    if (objectInputStream == null) {
                        return;
                    }
                    objectInputStream.close();
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream = objectInputStream2;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
            }
        } catch (IOException unused5) {
        } catch (ClassNotFoundException unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public int getBassBoost() {
        return this.sharePreferences.getEQBassBoost();
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public int getCurrentPresetIdx() {
        return this.currentPresetIdx;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public List<FrequencyBand> getCustomConfig() {
        return this.customConfig;
    }

    public int getSelectedFrequencyConfigsIdx() {
        List<FrequencyBand> list = this.customConfig;
        int i10 = this.currentPresetIdx;
        return list != null ? i10 + 1 : i10;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public int getSurroundSound() {
        return this.sharePreferences.getEQSurroundSound();
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public boolean isCustomConfig() {
        return this.currentPresetIdx == -1;
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public boolean isEnabled() {
        return this.sharePreferences.isEQEnabled();
    }

    public void saveCustomConfig() throws Throwable {
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new FileOutputStream(new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), configFileName)));
                try {
                    objectOutputStream2.writeInt(1);
                    List<FrequencyBand> list = this.customConfig;
                    objectOutputStream2.writeInt(list != null ? list.size() : 0);
                    Iterator<FrequencyBand> it = this.customConfig.iterator();
                    while (it.hasNext()) {
                        objectOutputStream2.writeObject(it.next());
                    }
                    objectOutputStream2.close();
                } catch (IOException unused) {
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        objectOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void setBassBoost(int i10) {
        this.sharePreferences.setEQBassBoost(i10);
    }

    public void setCurrentPresetIdx(int i10) {
        this.currentPresetIdx = i10;
        this.sharePreferences.setEQCurrentPresetIdx(i10);
    }

    public void setCustomConfig(List<FrequencyBand> list) throws Throwable {
        this.customConfig = list;
        saveCustomConfig();
        setCurrentPresetIdx(-1);
    }

    public void setEQEnabled(boolean z10) {
        this.sharePreferences.setEQEnabled(z10);
    }

    public void setFrequencyBandLevel(FrequencyBand frequencyBand, int i10) {
        List<FrequencyBand> list = this.customConfig;
        if (list != null) {
            for (FrequencyBand frequencyBand2 : list) {
                if (frequencyBand2.getIdx() == frequencyBand.getIdx()) {
                    frequencyBand2.setLevel(i10);
                    return;
                }
            }
        }
    }

    public void setPreset(EqualizerPreset equalizerPreset) throws Throwable {
        if (equalizerPreset instanceof CustomEqualizerPreset) {
            setCustomConfig(((CustomEqualizerPreset) equalizerPreset).getFrequencyBands());
        } else {
            setCurrentPresetIdx(equalizerPreset.getIdx());
        }
    }

    public void setSurroundSound(int i10) {
        this.sharePreferences.setEQSurroundSound(i10);
    }
}
