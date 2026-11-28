.class public Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public audioEffectsEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->audioEffectsEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public destroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->destroy()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public enableAudioEffects(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->enableAudioEffects(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getBassBoostStrength()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->getBassBoostStrength()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public getCurrentPresetIdx()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->getCurrentPresetIdx()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, -0x1

    .line 11
    return p0
.end method

.method public getEqualizerPresets()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/EqualizerPreset;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->getEqualizerPresets()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getFrequencyBandByIdx(I)Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->getFrequencyBandByIdx(I)Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getFrequencyBands()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->getFrequencyBands()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public isBassBoostSupported()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->isBassBoostSupported()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public isEqualizerSupported()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->isEqualizerSupported()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public isSurroundSoundSupported()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->isSurroundSoundSupported()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public setBassBoostStrength(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->setBassBoostStrength(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setCustomEqualizerConfig(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/renderer/equalizer/FrequencyBand;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->setCustomEqualizerConfig(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setEqualizerPreset(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->setEqualizerPreset(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setFrequencyBandLevel(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizer;->proxy:Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/renderer/equalizer/SVEqualizerProxy;->setFrequencyBandLevel(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
