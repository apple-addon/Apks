.class public Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;
.super Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker<",
        "Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;",
        "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;",
        ">;"
    }
.end annotation


# instance fields
.field private mReceiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic isMyResponse(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;

    check-cast p2, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;->isMyResponse(Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z

    move-result p1

    return p1
.end method

.method public isMyResponse(Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z
    .locals 2

    .line 2
    invoke-interface {p1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;->getCmd()I

    move-result v0

    invoke-interface {p2}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;->getCmd()I

    move-result v1

    if-eq v0, v1, :cond_1

    invoke-interface {p1, p2}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;->isMyResponse(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public newReceiver()Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver<",
            "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic onReceiveData(Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;->onReceiveData(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    return-void
.end method

.method public onReceiveData(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;->mReceiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;->onReceive(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    :cond_0
    return-void
.end method

.method public setReceiveCallback(Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;->mReceiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;

    .line 2
    .line 3
    return-void
.end method
