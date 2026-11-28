package com.apple.android.music.playback.renderer.equalizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DefaultEqualizerConfig implements com.apple.android.music.playback.renderer.equalizer.EqualizerConfig {
    private static final java.lang.String TAG = "DefaultEqualizerConfig";
    private static final java.lang.String configFileName = "eq_config";
    private static com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig instance;
    private int currentPresetIdx;
    private java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> customConfig;
    private com.apple.android.music.playback.preferences.MediaPlaybackPreferences sharePreferences;

    private DefaultEqualizerConfig() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r1.sharePreferences = r0
            int r0 = r0.getCurrentEQPresetIdx()
            r1.currentPresetIdx = r0
            r1.initCustomConfig()
            return
    }

    public static com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig getInstance() {
            java.lang.Class<com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig> r0 = com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig.class
            monitor-enter(r0)
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig.instance     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = new com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig.instance = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig r1 = com.apple.android.music.playback.renderer.equalizer.DefaultEqualizerConfig.instance     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    private void initCustomConfig() {
            r5 = this;
            java.io.File r0 = new java.io.File
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r2 = "eq_config"
            r0.<init>(r1, r2)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L64
            r1 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L54 java.lang.ClassNotFoundException -> L5b java.io.IOException -> L61
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L54 java.lang.ClassNotFoundException -> L5b java.io.IOException -> L61
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L54 java.lang.ClassNotFoundException -> L5b java.io.IOException -> L61
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L54 java.lang.ClassNotFoundException -> L5b java.io.IOException -> L61
            r2.readInt()     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            int r0 = r2.readInt()     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            if (r0 <= 0) goto L50
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            r5.customConfig = r1     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            r1 = 0
        L39:
            if (r1 >= r0) goto L50
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r3 = r5.customConfig     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            java.lang.Object r4 = r2.readObject()     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r4 = (com.apple.android.music.playback.renderer.equalizer.FrequencyBand) r4     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            r3.add(r4)     // Catch: java.lang.Throwable -> L49 java.lang.ClassNotFoundException -> L4c java.io.IOException -> L4e
            int r1 = r1 + 1
            goto L39
        L49:
            r5 = move-exception
            r1 = r2
            goto L55
        L4c:
            r1 = r2
            goto L5b
        L4e:
            r1 = r2
            goto L61
        L50:
            r2.close()     // Catch: java.io.IOException -> L64
            return
        L54:
            r5 = move-exception
        L55:
            if (r1 == 0) goto L5a
            r1.close()     // Catch: java.io.IOException -> L5a
        L5a:
            throw r5
        L5b:
            if (r1 == 0) goto L64
        L5d:
            r1.close()     // Catch: java.io.IOException -> L64
            goto L64
        L61:
            if (r1 == 0) goto L64
            goto L5d
        L64:
            return
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public int getBassBoost() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            int r0 = r0.getEQBassBoost()
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public int getCurrentPresetIdx() {
            r0 = this;
            int r0 = r0.currentPresetIdx
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> getCustomConfig() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r0 = r0.customConfig
            return r0
    }

    public int getSelectedFrequencyConfigsIdx() {
            r1 = this;
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r0 = r1.customConfig
            int r1 = r1.currentPresetIdx
            if (r0 == 0) goto L8
            int r1 = r1 + 1
        L8:
            return r1
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public int getSurroundSound() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            int r0 = r0.getEQSurroundSound()
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public boolean isCustomConfig() {
            r1 = this;
            int r1 = r1.currentPresetIdx
            r0 = -1
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.renderer.equalizer.EqualizerConfig
    public boolean isEnabled() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            boolean r0 = r0.isEQEnabled()
            return r0
    }

    public void saveCustomConfig() {
            r6 = this;
            r0 = 0
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            lb.a r4 = Oc.c.h()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            Ck.b0 r4 = r4.a()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            java.lang.Object r4 = r4.f2301a     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            android.content.Context r4 = (android.content.Context) r4     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            java.io.File r4 = r4.getFilesDir()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            java.lang.String r5 = "eq_config"
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L59
            r0 = 1
            r1.writeInt(r0)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r0 = r6.customConfig     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            if (r0 == 0) goto L34
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            goto L35
        L2f:
            r6 = move-exception
            r0 = r1
            goto L53
        L32:
            r0 = r1
            goto L59
        L34:
            r0 = 0
        L35:
            r1.writeInt(r0)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r6 = r6.customConfig     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
        L3e:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r0 = (com.apple.android.music.playback.renderer.equalizer.FrequencyBand) r0     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            r1.writeObject(r0)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32
            goto L3e
        L4e:
            r1.close()     // Catch: java.io.IOException -> L5e
            return
        L52:
            r6 = move-exception
        L53:
            if (r0 == 0) goto L58
            r0.close()     // Catch: java.io.IOException -> L58
        L58:
            throw r6
        L59:
            if (r0 == 0) goto L5e
            r0.close()     // Catch: java.io.IOException -> L5e
        L5e:
            return
    }

    public void setBassBoost(int r1) {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            r0.setEQBassBoost(r1)
            return
    }

    public void setCurrentPresetIdx(int r1) {
            r0 = this;
            r0.currentPresetIdx = r1
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            r0.setEQCurrentPresetIdx(r1)
            return
    }

    public void setCustomConfig(java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r1) {
            r0 = this;
            r0.customConfig = r1
            r0.saveCustomConfig()
            r1 = -1
            r0.setCurrentPresetIdx(r1)
            return
    }

    public void setEQEnabled(boolean r1) {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            r0.setEQEnabled(r1)
            return
    }

    public void setFrequencyBandLevel(com.apple.android.music.playback.renderer.equalizer.FrequencyBand r4, int r5) {
            r3 = this;
            java.util.List<com.apple.android.music.playback.renderer.equalizer.FrequencyBand> r3 = r3.customConfig
            if (r3 == 0) goto L21
            java.util.Iterator r3 = r3.iterator()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r3.next()
            com.apple.android.music.playback.renderer.equalizer.FrequencyBand r0 = (com.apple.android.music.playback.renderer.equalizer.FrequencyBand) r0
            int r1 = r0.getIdx()
            int r2 = r4.getIdx()
            if (r1 != r2) goto L8
            r0.setLevel(r5)
        L21:
            return
    }

    public void setPreset(com.apple.android.music.playback.renderer.equalizer.EqualizerPreset r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.playback.renderer.equalizer.CustomEqualizerPreset
            if (r0 == 0) goto Le
            com.apple.android.music.playback.renderer.equalizer.CustomEqualizerPreset r2 = (com.apple.android.music.playback.renderer.equalizer.CustomEqualizerPreset) r2
            java.util.List r2 = r2.getFrequencyBands()
            r1.setCustomConfig(r2)
            return
        Le:
            int r2 = r2.getIdx()
            r1.setCurrentPresetIdx(r2)
            return
    }

    public void setSurroundSound(int r1) {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.sharePreferences
            r0.setEQSurroundSound(r1)
            return
    }
}
