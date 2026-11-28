.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;
.end method

.method public abstract canPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;)Z
.end method

.method public abstract meta(I)Ljava/lang/Object;
.end method

.method public abstract play()V
.end method

.method public abstract play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end method

.method public abstract play(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
.end method

.method public abstract play(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end method
