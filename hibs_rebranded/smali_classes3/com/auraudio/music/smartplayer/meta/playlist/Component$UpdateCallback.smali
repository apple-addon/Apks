.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/Component;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "UpdateCallback"
.end annotation


# virtual methods
.method public abstract onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V
.end method

.method public abstract onError(Lcom/auraudio/music/smartplayer/meta/playlist/Component;I)V
.end method

.method public abstract onProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V
.end method

.method public abstract onStart(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V
.end method
