.class Lcom/hierynomus/smbj/connection/Connection$CancelRequest;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/protocol/commons/concurrent/CancellableFuture$CancelCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hierynomus/smbj/connection/Connection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CancelRequest"
.end annotation


# instance fields
.field private request:Lcom/hierynomus/smbj/connection/Request;

.field private sessionId:J

.field final synthetic this$0:Lcom/hierynomus/smbj/connection/Connection;


# direct methods
.method public constructor <init>(Lcom/hierynomus/smbj/connection/Connection;Lcom/hierynomus/smbj/connection/Request;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->this$0:Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->request:Lcom/hierynomus/smbj/connection/Request;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->sessionId:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 7

    .line 1
    new-instance v6, Lcom/hierynomus/mssmb2/messages/SMB2CancelRequest;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->this$0:Lcom/hierynomus/smbj/connection/Connection;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/hierynomus/smbj/connection/Connection;->access$000(Lcom/hierynomus/smbj/connection/Connection;)Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->request:Lcom/hierynomus/smbj/connection/Request;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Request;->getMessageId()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->request:Lcom/hierynomus/smbj/connection/Request;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Request;->getAsyncId()J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    move-object v0, v6

    .line 30
    invoke-direct/range {v0 .. v5}, Lcom/hierynomus/mssmb2/messages/SMB2CancelRequest;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;JJ)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->this$0:Lcom/hierynomus/smbj/connection/Connection;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/hierynomus/smbj/connection/Connection;->access$100(Lcom/hierynomus/smbj/connection/Connection;)Lcom/hierynomus/smbj/connection/SessionTable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-wide v1, p0, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;->sessionId:J

    .line 40
    .line 41
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/SessionTable;->find(Ljava/lang/Long;)Lcom/hierynomus/smbj/session/Session;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, v6}, Lcom/hierynomus/smbj/session/Session;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;
    :try_end_0
    .catch Lcom/hierynomus/protocol/transport/TransportException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    invoke-static {}, Lcom/hierynomus/smbj/connection/Connection;->access$200()Lorg/slf4j/Logger;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "Failed to send {}"

    .line 58
    .line 59
    invoke-interface {v0, v1, v6}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method
