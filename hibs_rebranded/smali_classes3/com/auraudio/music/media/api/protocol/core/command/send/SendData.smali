.class public Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;
.super Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;
    }
.end annotation


# instance fields
.field private isMyResponse:Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;

.field private final mCommandData:[B


# direct methods
.method public constructor <init>([BILcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;)V
    .locals 2

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;-><init>(I)V

    .line 2
    .line 3
    .line 4
    array-length p2, p1

    .line 5
    new-array p2, p2, [B

    .line 6
    .line 7
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;->mCommandData:[B

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    array-length v1, p1

    .line 11
    invoke-static {p1, v0, p2, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    .line 13
    .line 14
    iput-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;->isMyResponse:Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public getCommandDataN()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;->mCommandData:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public isMyResponse(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;->isMyResponse:Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;->isMyResponse(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method
