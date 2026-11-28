.class public interface abstract Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract currentOutputBits()I
.end method

.method public abstract currentOutputFormat()I
.end method

.method public abstract currentOutputSampleRate()F
.end method

.method public abstract onMoveToBackground()V
.end method

.method public abstract onMoveToForeground()V
.end method

.method public abstract render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
.end method

.method public abstract render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;ILjava/lang/String;)V
.end method
