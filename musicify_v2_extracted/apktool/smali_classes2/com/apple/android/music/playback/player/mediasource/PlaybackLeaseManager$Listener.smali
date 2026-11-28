.class public interface abstract Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation


# virtual methods
.method public abstract onLeaseAcquired()V
.end method

.method public abstract onLeaseErrorCondition(ILjava/lang/String;)V
    .param p1    # I
        .annotation build Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$ErrorCode;
        .end annotation
    .end param
.end method
