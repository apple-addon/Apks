.class public Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S::",
        "Lcom/auraudio/music/media/api/protocol/core/base/SendData;",
        "R::",
        "Lcom/auraudio/music/media/api/protocol/core/base/RecvData;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom<",
        "TR;>;"
    }
.end annotation


# instance fields
.field private mResponse:Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field private final mSendData:Lcom/auraudio/music/media/api/protocol/core/base/SendData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field

.field private final mWork:Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/media/api/protocol/core/base/SendReceive<",
            "TS;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/media/api/protocol/core/base/SendReceive<",
            "TS;TR;>;TS;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mWork:Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mSendData:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

    .line 7
    .line 8
    return-void
.end method

.method private waitNoThrow(J)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2}, Ljava/lang/Object;->wait(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-void
.end method


# virtual methods
.method public declared-synchronized getResponse(J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TR;"
        }
    .end annotation

    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mResponse:Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    .line 3
    monitor-exit p0

    return-object v0

    .line 4
    :cond_0
    :try_start_1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->waitNoThrow(J)V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mResponse:Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public bridge synthetic getResponse(J)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->getResponse(J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object p1

    return-object p1
.end method

.method public notifyRunningReceive(Z)V
    .locals 0

    return-void
.end method

.method public declared-synchronized putResponse(Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    monitor-enter p0

    if-nez p1, :cond_0

    .line 2
    monitor-exit p0

    return-void

    .line 3
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mWork:Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mSendData:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;->isMyResponse(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->mResponse:Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 6
    :cond_1
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public bridge synthetic putResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->putResponse(Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)V

    return-void
.end method
