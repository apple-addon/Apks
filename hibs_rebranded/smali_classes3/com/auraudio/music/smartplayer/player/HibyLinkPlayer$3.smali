.class Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$3;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->initHandler()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$3;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$3;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 11
    .line 12
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const-string v1, ""

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMmqOrfsChanged(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$3;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 27
    .line 28
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->access$1200(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;Landroid/os/Message;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method
