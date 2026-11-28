.class Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ReceiveThread"
.end annotation


# instance fields
.field testCount:I

.field final synthetic this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0x28

    .line 7
    .line 8
    iput p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->testCount:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    const-string v1, "ReceiveThread start"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->printLog(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 9
    .line 10
    iget v0, v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    const-string v2, "HeartbeatClient"

    .line 14
    .line 15
    if-ne v0, v1, :cond_2

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->write()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v4, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 28
    .line 29
    invoke-virtual {v4}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->startTimeoutTimied()V

    .line 30
    .line 31
    .line 32
    const/4 v4, -0x4

    .line 33
    if-ne v3, v4, :cond_0

    .line 34
    .line 35
    const-string v0, "Write error, socket is disconnected."

    .line 36
    .line 37
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->notifyTimeout()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 47
    .line 48
    new-instance v5, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v6, "write, use time: "

    .line 54
    .line 55
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 59
    .line 60
    .line 61
    move-result-wide v6

    .line 62
    sub-long/2addr v6, v0

    .line 63
    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v3, v5}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->printLog(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 74
    .line 75
    invoke-virtual {v3}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->read()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    iget-object v5, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 80
    .line 81
    invoke-virtual {v5}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->closeTimeoutTimied()V

    .line 82
    .line 83
    .line 84
    if-ne v3, v4, :cond_1

    .line 85
    .line 86
    const-string v0, "Read error, socket is disconnected."

    .line 87
    .line 88
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->notifyTimeout()V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_1
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 98
    .line 99
    new-instance v3, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string v4, "read, use time: "

    .line 105
    .line 106
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 110
    .line 111
    .line 112
    move-result-wide v4

    .line 113
    sub-long/2addr v4, v0

    .line 114
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v2, v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->printLog(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const-wide/16 v0, 0x3e8

    .line 125
    .line 126
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :catch_0
    move-exception v0

    .line 131
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    const-string v1, "ReceiveThread state:"

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 146
    .line 147
    iget v1, v1, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v1, ", exit thread."

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    return-void
.end method
