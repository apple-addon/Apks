.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "MediaExplorerEventListener"
.end annotation


# virtual methods
.method public abstract onChangedError(Ljava/lang/Throwable;)V
.end method

.method public abstract onListChanged()V
.end method

.method public abstract onLoadCompleted()V
.end method

.method public abstract onLoadStart()V
.end method
