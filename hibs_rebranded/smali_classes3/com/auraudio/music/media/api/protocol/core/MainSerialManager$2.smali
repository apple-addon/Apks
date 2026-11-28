.class Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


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
        "Lja/I<",
        "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;",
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
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###\u547d\u4ee4\u5e94\u7b54\u5931\u8d25,\u5f02\u5e38->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " name:"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getCmdCallback()Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;->onFailed(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->access$000(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)Ljava/util/concurrent/CountDownLatch;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onNext(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###\u547d\u4ee4\u5e94\u7b54\u6210\u529f->data:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Lcom/auraudio/music/media/api/protocol/core/base/RecvData;->getAllPack()[B

    move-result-object v1

    invoke-static {v1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " name:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    invoke-virtual {v1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->val$cmd:Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getCmdCallback()Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;->onSuccess(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->this$0:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->access$000(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)Ljava/util/concurrent/CountDownLatch;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;->onNext(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    return-void
.end method
