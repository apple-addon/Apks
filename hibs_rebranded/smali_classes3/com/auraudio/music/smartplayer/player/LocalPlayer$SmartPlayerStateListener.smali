.class Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/player/LocalPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SmartPlayerStateListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAuidoComplete(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onAudioStarted(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$302(Lcom/auraudio/music/smartplayer/player/LocalPlayer;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStarted(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$400(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->playOrPause(Z)Z

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$500(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$500(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;->changeTo(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public onError(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyErr(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMetaAvailable(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioPause()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPreparing(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPreparing(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyRenderChanged(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioResume()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStop()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
