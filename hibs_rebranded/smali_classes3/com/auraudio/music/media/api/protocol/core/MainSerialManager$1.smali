.class Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/base/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->startHandleSendCommandQueue()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

.field final synthetic val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###\u547d\u4ee4\u53d1\u9001\u5931\u8d25### name:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getCmdCallback()Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;->onFailed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->access$000(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)Ljava/util/concurrent/CountDownLatch;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->onSuccess(Ljava/lang/Void;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/Void;)V
    .locals 1

    .line 2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "###\u547d\u4ee4\u53d1\u9001\u6210\u529f### name:"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    invoke-virtual {p1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getCmdCallback()Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;->onSuccess(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->access$000(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)Ljava/util/concurrent/CountDownLatch;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
