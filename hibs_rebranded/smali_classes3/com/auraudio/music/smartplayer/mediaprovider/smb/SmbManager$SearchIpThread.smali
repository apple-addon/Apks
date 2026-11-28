.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SearchIpThread"
.end annotation


# instance fields
.field private mNetTool:Lcom/auraudio/music/smartplayer/utils/PingTool;

.field private num:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/utils/PingTool;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->mNetTool:Lcom/auraudio/music/smartplayer/utils/PingTool;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->num:I

    .line 9
    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string p2, "th_ping_"

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    const-string v0, "ping"

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v4, ",start:"

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v0, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->mNetTool:Lcom/auraudio/music/smartplayer/utils/PingTool;

    .line 35
    .line 36
    iget v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->num:I

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/utils/PingTool;->scan(I)Landroid/util/Pair;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v5, ",end:"

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 60
    .line 61
    .line 62
    move-result-wide v5

    .line 63
    sub-long/2addr v5, v1

    .line 64
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    if-eqz v3, :cond_0

    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 77
    .line 78
    iget-object v2, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Ljava/lang/String;

    .line 81
    .line 82
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v3, Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    move-exception v1

    .line 91
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    new-instance v2, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 121
    .line 122
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    const/16 v2, 0xff

    .line 131
    .line 132
    if-lt v1, v2, :cond_1

    .line 133
    .line 134
    const-string v1, "ping done"

    .line 135
    .line 136
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->stopSearch()V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 145
    .line 146
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_1

    .line 151
    .line 152
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 153
    .line 154
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 159
    .line 160
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/Map;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;->onDismissProgress(Ljava/util/Map;)V

    .line 165
    .line 166
    .line 167
    :cond_1
    return-void
.end method
