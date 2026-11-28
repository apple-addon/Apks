.class public interface abstract Lcom/google/android/exoplayer2/AudioFadeControl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;,
        Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;,
        Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;,
        Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;
    }
.end annotation


# static fields
.field public static final DEFAULT_DURATION:J = 0xb71b00L

.field public static final DEFAULT_LOGBASE:D = 2.0

.field public static final DEFAULT_POWBASE:D = 10.0

.field public static final DEFAULT_SIGMOID:D = 10.0


# virtual methods
.method public abstract canFadeBetweenPeriods(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z
.end method

.method public abstract doCrossFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract getCrossFadeDuration()I
.end method

.method public abstract getCrossFadePhase()Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
.end method

.method public abstract getCrossFadeState()I
.end method

.method public abstract getFadeInRendererIndex()I
.end method

.method public abstract getFadeOutRendererIndex()I
.end method

.method public abstract isCrossFadeEnabled()Z
.end method

.method public abstract isCrossFadeInProgress()Z
.end method

.method public abstract maybeDoFadeOut(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract maybeStartCrossFading(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z
.end method

.method public abstract pauseFadeOut()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract prepareForCrossFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract reset()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract resumeFadeOut()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract setCrossFadeDuration(I)V
.end method

.method public abstract setCrossFadeState(I)V
.end method

.method public abstract setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V
.end method
