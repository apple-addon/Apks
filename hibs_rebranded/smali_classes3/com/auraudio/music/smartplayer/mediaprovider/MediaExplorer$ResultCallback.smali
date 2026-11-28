.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ResultCallback"
.end annotation


# virtual methods
.method public abstract onComplete()V
.end method

.method public abstract onError(Ljava/lang/Throwable;)V
.end method

.method public abstract onItem(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;)V
.end method

.method public abstract onStart(I)V
.end method
