.class public interface abstract Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract audioEffectsEnabled()Z
.end method

.method public abstract destroy()V
.end method

.method public abstract enableAudioEffects(Z)V
.end method

.method public abstract getBassBoostStrength()I
.end method

.method public abstract getCurrentPresetIdx()I
.end method

.method public abstract getEqualizerPresets()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPreset;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getFrequencyBandByIdx(I)Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;
.end method

.method public abstract getFrequencyBands()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;"
        }
    .end annotation
.end method

.method public abstract isBassBoostSupported()Z
.end method

.method public abstract isEqualizerSupported()Z
.end method

.method public abstract isSurroundSoundSupported()Z
.end method

.method public abstract setBassBoostStrength(I)V
.end method

.method public abstract setCustomEqualizerConfig(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setEqualizerPreset(I)V
.end method

.method public abstract setFrequencyBandLevel(II)V
.end method
