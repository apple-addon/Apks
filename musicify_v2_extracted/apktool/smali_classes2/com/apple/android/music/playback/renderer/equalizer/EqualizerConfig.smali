.class public interface abstract Lcom/apple/android/music/playback/renderer/equalizer/EqualizerConfig;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract getBassBoost()I
.end method

.method public abstract getCurrentPresetIdx()I
.end method

.method public abstract getCustomConfig()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getSurroundSound()I
.end method

.method public abstract isCustomConfig()Z
.end method

.method public abstract isEnabled()Z
.end method
