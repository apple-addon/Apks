.class public abstract Lׅ/bt;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public A:Z

.field public final B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;


# direct methods
.method public constructor <init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/bt;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/bt;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/bt;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lׅ/bt;->В(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public abstract В(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
.end method
