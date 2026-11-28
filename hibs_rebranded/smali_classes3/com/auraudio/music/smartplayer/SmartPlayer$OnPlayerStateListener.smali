.class public interface abstract Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnPlayerStateListener"
.end annotation


# virtual methods
.method public abstract getRemoveMark()Z
.end method

.method public abstract onAudioComplete()V
.end method

.method public abstract onAudioStarted(Ljava/lang/String;)V
.end method

.method public abstract onError(I)V
.end method

.method public abstract onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
.end method

.method public abstract onPause()V
.end method

.method public abstract onPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
.end method

.method public abstract onPreparing(Ljava/lang/String;)V
.end method

.method public abstract onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
.end method

.method public abstract onResume()V
.end method

.method public abstract onStop()V
.end method

.method public abstract updatePlaylist()V
.end method
