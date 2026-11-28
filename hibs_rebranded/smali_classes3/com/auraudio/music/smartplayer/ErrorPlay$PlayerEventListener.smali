.class Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;
.super Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->cancelErrorDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 15
    .line 16
    invoke-virtual {p1, p2, v0, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showErrorPlayDialog(IZZ)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showErrorPlayDialog(IZZ)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->cancelErrorDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
