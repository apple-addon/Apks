.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor$ITaskListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ITaskListener"
.end annotation


# virtual methods
.method public abstract onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/Command;I)V
.end method

.method public abstract onProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Command;I)V
.end method

.method public abstract onStart(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V
.end method
