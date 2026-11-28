.class public interface abstract Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/player/IPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "PlayerStateListener"
.end annotation


# virtual methods
.method public abstract onAudioComplete(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end method

.method public abstract onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end method

.method public abstract onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
.end method

.method public abstract onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
.end method

.method public abstract onLyricAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end method

.method public abstract onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
.end method

.method public abstract onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
.end method

.method public abstract onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end method

.method public abstract onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
.end method

.method public abstract onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
.end method

.method public abstract onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
.end method
