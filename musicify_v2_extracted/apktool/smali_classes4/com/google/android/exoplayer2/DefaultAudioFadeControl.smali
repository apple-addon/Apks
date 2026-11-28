.class public Lcom/google/android/exoplayer2/DefaultAudioFadeControl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/AudioFadeControl;


# static fields
.field private static final DEFAULT_MAX_DURATION:J = 0xb71b00L

.field private static final DEFAULT_MIN_DURATION:J


# instance fields
.field private crossFadeEnabled:Z

.field private crossFadeInProgress:Z

.field private final maxDuration:J

.field private final minDuration:J

.field private pauseResumeEnabled:Z

.field private seamlessTransitionEnabled:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/google/android/exoplayer2/DefaultAudioFadeControl;->minDuration:J

    .line 7
    .line 8
    const-wide/32 v0, 0xb71b00

    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, Lcom/google/android/exoplayer2/DefaultAudioFadeControl;->maxDuration:J

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public canFadeBetweenPeriods(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public doCrossFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public getCrossFadeDuration()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCrossFadePhase()Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getFadeInRendererIndex()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getFadeOutRendererIndex()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public isCrossFadeEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isCrossFadeInProgress()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/DefaultAudioFadeControl;->crossFadeInProgress:Z

    .line 2
    .line 3
    return p0
.end method

.method public maybeDoFadeOut(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public maybeStartCrossFading(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public pauseFadeOut()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public prepareForCrossFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public reset()V
    .locals 0

    .line 1
    return-void
.end method

.method public resumeFadeOut()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public setCrossFadeDuration(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setCrossFadeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V
    .locals 0

    .line 1
    return-void
.end method
