.class public interface abstract Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract autoSave(Z)V
.end method

.method public abstract clear()V
.end method

.method public abstract detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
.end method

.method public abstract index()I
.end method

.method public abstract mode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
.end method

.method public abstract playlist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
.end method

.method public abstract position()I
.end method

.method public abstract record(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
.end method

.method public abstract record(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;IILcom/auraudio/music/smartplayer/meta/PlayMode;)Z
.end method

.method public abstract record(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;ILcom/auraudio/music/smartplayer/meta/PlayMode;)Z
.end method

.method public abstract record(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z
.end method

.method public abstract save()Z
.end method
