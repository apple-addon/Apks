.class Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->send(Ljava/lang/String;[B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

.field final synthetic val$data:[B

.field final synthetic val$frameBytesCount:I

.field final synthetic val$isMyResponse:Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;

.field final synthetic val$totalSeq:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;I[BILcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$totalSeq:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$data:[B

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$frameBytesCount:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$isMyResponse:Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 9
    .param p1    # Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-class v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->getResult()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->getSequence()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "sendData: success seq:"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, " ,totalSeq:"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$totalSeq:I

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$totalSeq:I

    .line 59
    .line 60
    if-ge p1, v0, :cond_1

    .line 61
    .line 62
    add-int/lit8 v3, p1, 0x1

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$data:[B

    .line 65
    .line 66
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$frameBytesCount:I

    .line 67
    .line 68
    invoke-static {p1, v3, v0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->access$200([BII)[B

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->access$300(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;)Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->access$400(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    iget v4, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$totalSeq:I

    .line 85
    .line 86
    iget-object v6, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;->val$isMyResponse:Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;

    .line 87
    .line 88
    const-class v7, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    .line 89
    .line 90
    move-object v8, p0

    .line 91
    invoke-static/range {v1 .. v8}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->access$500(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    return-void
.end method
