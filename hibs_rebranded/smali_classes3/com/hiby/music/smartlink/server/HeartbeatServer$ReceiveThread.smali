.class Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/server/HeartbeatServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ReceiveThread"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 1-21 ReceiveThread start "

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$500(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$600(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$700(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "Read error, socket is disconnected."

    .line 29
    .line 30
    const-string v2, "HeartbeatClient"

    .line 31
    .line 32
    const/4 v3, -0x4

    .line 33
    if-ne v0, v3, :cond_0

    .line 34
    .line 35
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$800(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$900(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v4, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 51
    .line 52
    invoke-static {v4}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$1000(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V

    .line 53
    .line 54
    .line 55
    if-ne v0, v3, :cond_1

    .line 56
    .line 57
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$1100(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    const-wide/16 v0, 0x3e8

    .line 67
    .line 68
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catch_0
    move-exception v0

    .line 73
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 78
    .line 79
    new-instance v1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v2, "tag-n debug 1-21 ReceiveThread state:"

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 90
    .line 91
    invoke-static {v2}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$1200(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, ", exit thread."

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method
