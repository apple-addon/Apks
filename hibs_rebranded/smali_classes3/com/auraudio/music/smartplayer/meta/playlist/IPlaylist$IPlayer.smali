.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IPlayer"
.end annotation


# virtual methods
.method public abstract play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
.end method

.method public abstract play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z
.end method

.method public abstract play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;)Z
.end method

.method public abstract stop()V
.end method
