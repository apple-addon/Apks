.class Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/player/BasePlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyMmqEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/BasePlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;->this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onActivedChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;->this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMqMEsActivedChanged(I)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setCurrnetPlayingMusicLightValue(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onFsChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;->this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMmqFsChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLightChanged(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setCurrnetPlayingMusicLightValue(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;->this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMmqLightChanged(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x3

    .line 18
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqEncodeForSystemAudioManger(II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onOrfsChanged(ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setCurrnetMmqSampleRate(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;->this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;

    .line 9
    .line 10
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMmqOrfsChanged(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onOrfsStringChanged(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer$MyMmqEventListener;->this$0:Lcom/auraudio/music/smartplayer/player/BasePlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMmqOrfsStringChanged(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
