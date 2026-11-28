.class public abstract Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;
.super Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S::",
        "Lcom/auraudio/music/media/api/protocol/core/base/SendData;",
        "R::",
        "Lcom/auraudio/music/media/api/protocol/core/base/RecvData;",
        ">",
        "Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;",
        "Lcom/auraudio/music/media/api/protocol/core/base/SendReceive<",
        "TS;TR;>;"
    }
.end annotation


# static fields
.field public static final SERIAL_PORT_RECEIVES_DATA_TIMEOUT:Ljava/lang/String; = "Receive data timeout!"


# instance fields
.field private mTimeout:J

.field protected final mWaitRooms:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom<",
            "TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x7d0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mTimeout:J

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mWaitRooms:Ljava/util/List;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->lambda$rawSendNoNullCallable$1(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->lambda$sendOnly$3(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Ljava/lang/Void;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->lambda$rxSend$4(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->lambda$send$2(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic j(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->lambda$rawSendCallable$0(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$rawSendCallable$0(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method private synthetic lambda$rawSendNoNullCallable$1(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSendNoNull(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method private synthetic lambda$rxSend$4(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->getTimeout()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSendNoNullCallable(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->callOnSerialThread(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 14
    .line 15
    return-object p1
.end method

.method private synthetic lambda$send$2(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->getTimeout()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSendNoNull(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method private synthetic lambda$sendOnly$3(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Ljava/lang/Void;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method private rawSendCallable(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;J)",
            "Ljava/util/concurrent/Callable<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/h;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private rawSendNoNullCallable(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;J)",
            "Ljava/util/concurrent/Callable<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/f;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public getTimeout()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public handleValidData(Lcom/auraudio/music/media/api/protocol/core/base/ValidData;Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/media/api/protocol/core/base/ValidData;->getAll()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, [B

    .line 20
    .line 21
    invoke-interface {p2, v0}, Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;->adaptReceive([B)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mWaitRooms:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom;

    .line 46
    .line 47
    invoke-interface {v2, v0}, Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom;->putResponse(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catch_0
    nop

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-interface {p0, v0}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;->onReceiveData(Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return-void
.end method

.method public notifyRunningReceive(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mWaitRooms:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom;->notifyRunningReceive(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    nop

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public onReceiveData([BII)V
    .locals 0

    return-void
.end method

.method public rawSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;J)TR;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    cmp-long v3, p2, v0

    .line 5
    .line 6
    if-lez v3, :cond_0

    .line 7
    .line 8
    :try_start_0
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    .line 12
    .line 13
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mWaitRooms:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    move-object v2, v0

    .line 21
    goto :goto_1

    .line 22
    :catchall_1
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move-object v0, v2

    .line 25
    :goto_0
    invoke-interface {p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendData;->toBytes()[B

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendData;->updateSendTime()V

    .line 30
    .line 31
    .line 32
    array-length p1, v1

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {p0, v1, v3, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->rawSend([BII)V

    .line 35
    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/SingleWaitRoom;->getResponse(J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 40
    .line 41
    .line 42
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    :cond_1
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mWaitRooms:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_2
    return-object v2

    .line 51
    :goto_1
    if-eqz v2, :cond_3

    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mWaitRooms:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {p2, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    throw p1
.end method

.method public rawSendNoNull(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;J)TR;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/TimeoutException;,
            Ljava/io/IOException;,
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Ljava/util/concurrent/TimeoutException;

    .line 9
    .line 10
    const-string p2, "Receive data timeout!"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/i;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/i;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V

    invoke-virtual {p0, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->getRxObservable(Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:TR;>(TS;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;

    move-result-object p1

    invoke-virtual {p1, p2}, Lja/B;->cast(Ljava/lang/Class;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public rxSendOnIo(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;

    move-result-object p1

    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public rxSendOnIo(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:TR;>(TS;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rxSendOnIo(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;

    move-result-object p1

    invoke-virtual {p1, p2}, Lja/B;->cast(Ljava/lang/Class;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public send(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->getTimeout()J

    move-result-wide v0

    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSendNoNullCallable(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Ljava/util/concurrent/Callable;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->asyncCallOnSerialThread(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    return-void
.end method

.method public send(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:TR;>(TS;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "TT;>;)V"
        }
    .end annotation

    .line 2
    new-instance p2, Lcom/auraudio/music/media/api/protocol/core/base/g;

    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/g;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V

    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->asyncCallOnSerialThread(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    return-void
.end method

.method public sendOnly(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/j;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/j;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->asyncCallOnSerialThread(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setTimeout(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->mTimeout:J

    .line 2
    .line 3
    return-void
.end method

.method public syncSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)TR;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->getTimeout()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSendNoNullCallable(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->callOnSerialThread(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 14
    .line 15
    return-object p1
.end method

.method public syncSendNoThrow(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)TR;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->syncSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public syncSendOnly(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rawSendCallable(Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->callOnSerialThread(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public syncSendOnlyNoThrow(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->syncSendOnly(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    return-void
.end method
