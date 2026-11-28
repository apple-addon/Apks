.class Lcom/savitech_ic/lhdclib/LHDCLib$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;->stopStream()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$15;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 6
    .line 7
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->StreamStarted:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "stopStream : Request stop stream"

    .line 17
    .line 18
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageStopStream()[B

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->writeCmd([B)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    :goto_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 41
    .line 42
    sget-object v3, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 43
    .line 44
    if-eq v2, v3, :cond_3

    .line 45
    .line 46
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 51
    .line 52
    sget-object v3, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Disconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 53
    .line 54
    if-ne v2, v3, :cond_1

    .line 55
    .line 56
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "stopStream : Disconnected!!!!"

    .line 61
    .line 62
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v2

    .line 70
    sub-long/2addr v2, v0

    .line 71
    const-wide/16 v4, 0x1388

    .line 72
    .line 73
    const/16 v6, 0x8

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    cmp-long v8, v2, v4

    .line 77
    .line 78
    if-ltz v8, :cond_2

    .line 79
    .line 80
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0, v7}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1102(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const-string v1, "stopStream : Timeout!!!!"

    .line 92
    .line 93
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    new-instance v0, Landroid/os/Bundle;

    .line 97
    .line 98
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StreamStatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 113
    .line 114
    invoke-virtual {v1, v2, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_2
    const-wide/16 v2, 0x64

    .line 119
    .line 120
    :try_start_0
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :catch_0
    move-exception v0

    .line 125
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {v0, v7}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1102(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 133
    .line 134
    .line 135
    new-instance v0, Landroid/os/Bundle;

    .line 136
    .line 137
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 145
    .line 146
    .line 147
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StreamStatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 152
    .line 153
    invoke-virtual {v1, v2, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const-string v1, "stopStream : Wait fails!!!!"

    .line 161
    .line 162
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_3
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const-string v1, "stopStream : Stop stream success!"

    .line 171
    .line 172
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 173
    .line 174
    .line 175
    return-void
.end method
