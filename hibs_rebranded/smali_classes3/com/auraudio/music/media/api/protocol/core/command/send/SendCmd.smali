.class public Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;
    }
.end annotation


# instance fields
.field private cmdCallback:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

.field private name:Ljava/lang/String;

.field private receivedClass:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;",
            ">;"
        }
    .end annotation
.end field

.field private send:Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->send:Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->cmdCallback:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getCmdCallback()Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->cmdCallback:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReceivedClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->receivedClass:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSend()Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->send:Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCmdCallback(Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->cmdCallback:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReceivedClass(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->receivedClass:Ljava/lang/Class;

    .line 2
    .line 3
    return-void
.end method

.method public setSend(Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->send:Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SendCmd{send="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->send:Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "name="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->name:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x7d

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
