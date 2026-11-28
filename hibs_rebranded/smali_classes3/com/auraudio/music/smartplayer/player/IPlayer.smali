.class public interface abstract Lcom/auraudio/music/smartplayer/player/IPlayer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/xmodule/IXModule;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;,
        Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;,
        Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;,
        Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;
    }
.end annotation


# virtual methods
.method public abstract addToPlaylist(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
.end method

.method public abstract clear()V
.end method

.method public abstract currentAudioDuration()I
.end method

.method public abstract currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
.end method

.method public abstract currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
.end method

.method public abstract currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.end method

.method public abstract currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
.end method

.method public abstract currentPlaylistName()Ljava/lang/String;
.end method

.method public abstract currentPosition()I
.end method

.method public abstract getCurVolLevel()I
.end method

.method public abstract getCurrentCover()Landroid/graphics/Bitmap;
.end method

.method public abstract getCurrentLyric()Ljava/lang/String;
.end method

.method public abstract getMaxVolLevel()I
.end method

.method public abstract getOutputInfo(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
.end method

.method public abstract hasVolCtrl()Z
.end method

.method public abstract isPlaying()Z
.end method

.method public abstract nextPlayMode()V
.end method

.method public abstract onMoveToBackground()V
.end method

.method public abstract onMoveToForeground()V
.end method

.method public abstract play()Z
.end method

.method public abstract play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
.end method

.method public abstract playIndex(I)Z
.end method

.method public abstract playIndex(II)Z
.end method

.method public abstract playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z
.end method

.method public abstract playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
.end method

.method public abstract playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract playNext()Z
.end method

.method public abstract playOrPause(Z)Z
.end method

.method public abstract playPrevious()Z
.end method

.method public abstract seek(J)Z
.end method

.method public abstract setCurVolLevel(I)V
.end method

.method public abstract setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
.end method

.method public abstract setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
.end method

.method public abstract stop()V
.end method

.method public abstract volDown()V
.end method

.method public abstract volUp()V
.end method
