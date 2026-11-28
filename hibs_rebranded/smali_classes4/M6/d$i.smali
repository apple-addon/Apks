.class public LM6/d$i;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:LM6/d;


# direct methods
.method public constructor <init>(LM6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/d$i;->a:LM6/d;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 1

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
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LM6/d$i;->a:LM6/d;

    .line 10
    .line 11
    iget-object p1, p1, LM6/d;->w:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v0, LM6/d$i$a;

    .line 14
    .line 15
    invoke-direct {v0, p0, p2}, LM6/d$i$a;-><init>(LM6/d$i;Landroid/graphics/Bitmap;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/d$i;->a:LM6/d;

    .line 2
    .line 3
    invoke-static {p1}, LM6/d;->A1(LM6/d;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LM6/d$i;->a:LM6/d;

    .line 10
    .line 11
    invoke-virtual {p1}, LM6/d;->p2()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    return-void
.end method
