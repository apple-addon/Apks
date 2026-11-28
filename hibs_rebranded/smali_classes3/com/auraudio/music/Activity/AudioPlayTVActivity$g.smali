.class public Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayTVActivity;->G3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Landroid/os/Bundle;

.field public final synthetic b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPosition()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 23
    .line 24
    invoke-static {v3}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->x3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v4, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->a:Landroid/os/Bundle;

    .line 35
    .line 36
    if-nez v4, :cond_0

    .line 37
    .line 38
    new-instance v4, Landroid/os/Bundle;

    .line 39
    .line 40
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v4, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->a:Landroid/os/Bundle;

    .line 44
    .line 45
    :cond_0
    iget-object v4, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->a:Landroid/os/Bundle;

    .line 46
    .line 47
    const-string v5, "position"

    .line 48
    .line 49
    invoke-virtual {v4, v5, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->a:Landroid/os/Bundle;

    .line 53
    .line 54
    const-string v4, "duration"

    .line 55
    .line 56
    long-to-int v1, v0

    .line 57
    invoke-virtual {v2, v4, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->a:Landroid/os/Bundle;

    .line 61
    .line 62
    invoke-virtual {v3, v0}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 66
    .line 67
    iget-object v0, v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->O:Landroid/os/Handler;

    .line 68
    .line 69
    invoke-virtual {v0, v3}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
.end method
