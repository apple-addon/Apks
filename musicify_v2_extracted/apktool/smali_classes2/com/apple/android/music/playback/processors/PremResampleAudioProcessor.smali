.class public final Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;
.super Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;",
        "Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;",
        "<init>",
        "()V",
        "TAG",
        "",
        "VOCAL_ATTENUATION_SAMPLE_RATE",
        "",
        "mode",
        "vocalAttenuationStateProvider",
        "Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;",
        "getVocalAttenuationStateProvider",
        "()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;",
        "setVocalAttenuationStateProvider",
        "(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V",
        "configure",
        "Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;",
        "inputAudioFormat",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final VOCAL_ATTENUATION_SAMPLE_RATE:I

.field private mode:I

.field public vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "ResampleAudioProcessor"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const v0, 0xac44

    .line 9
    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->VOCAL_ATTENUATION_SAMPLE_RATE:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public configure(Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;)Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/audio/AudioProcessor$UnhandledAudioFormatException;
        }
    .end annotation

    .line 1
    const-string v0, "inputAudioFormat"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->getVocalAttenuationStateProvider()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->getState()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :cond_0
    iput v1, p0, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->mode:I

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget v0, p1, Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;->sampleRate:I

    .line 28
    .line 29
    iget v1, p0, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->VOCAL_ATTENUATION_SAMPLE_RATE:I

    .line 30
    .line 31
    if-ne v0, v1, :cond_2

    .line 32
    .line 33
    :cond_1
    const/4 v1, -0x1

    .line 34
    :cond_2
    invoke-virtual {p0, v1}, Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;->setOutputSampleRateHz(I)V

    .line 35
    .line 36
    .line 37
    invoke-super {p0, p1}, Lcom/google/android/exoplayer2/audio/SonicAudioProcessor;->configure(Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;)Lcom/google/android/exoplayer2/audio/AudioProcessor$AudioFormat;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string p1, "configure(...)"

    .line 42
    .line 43
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p0
.end method

.method public final getVocalAttenuationStateProvider()Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "vocalAttenuationStateProvider"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final setVocalAttenuationStateProvider(Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/processors/PremResampleAudioProcessor;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 7
    .line 8
    return-void
.end method
