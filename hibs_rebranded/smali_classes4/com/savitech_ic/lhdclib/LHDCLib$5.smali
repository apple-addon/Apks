.class final Lcom/savitech_ic/lhdclib/LHDCLib$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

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
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Disconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, -0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    new-instance v0, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->ProgressValue:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 20
    .line 21
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v3, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->ProgressPercentage:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 31
    .line 32
    invoke-static {v1, v3, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADE_FINISH:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_poll()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const/16 v1, 0x64

    .line 54
    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2400(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_remaining_jobs()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    sub-int/2addr v0, v2

    .line 70
    mul-int/lit8 v0, v0, 0x64

    .line 71
    .line 72
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2400(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    div-int/2addr v0, v2

    .line 81
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq v0, v2, :cond_1

    .line 90
    .line 91
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-static {v2, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2502(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eq v0, v1, :cond_1

    .line 107
    .line 108
    new-instance v0, Landroid/os/Bundle;

    .line 109
    .line 110
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 111
    .line 112
    .line 113
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->ProgressValue:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 114
    .line 115
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->ProgressPercentage:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 133
    .line 134
    invoke-static {v1, v2, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 135
    .line 136
    .line 137
    :cond_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 138
    .line 139
    .line 140
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 145
    .line 146
    .line 147
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->upgradeFirmwareTimerRunnable:Ljava/lang/Runnable;

    .line 148
    .line 149
    const-wide/16 v2, 0xa

    .line 150
    .line 151
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_2
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_exit()V

    .line 156
    .line 157
    .line 158
    if-gez v0, :cond_3

    .line 159
    .line 160
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    const-string v1, "upgrade firmware: failed!"

    .line 165
    .line 166
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_3
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    const-string v3, "upgrade firmware: success"

    .line 175
    .line 176
    invoke-static {v0, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 177
    .line 178
    .line 179
    const/16 v3, 0x64

    .line 180
    .line 181
    :goto_0
    new-instance v0, Landroid/os/Bundle;

    .line 182
    .line 183
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 184
    .line 185
    .line 186
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->ProgressValue:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 187
    .line 188
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 189
    .line 190
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 191
    .line 192
    .line 193
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    sget-object v3, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->ProgressPercentage:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 198
    .line 199
    invoke-static {v1, v3, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 200
    .line 201
    .line 202
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADE_FINISH:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 211
    .line 212
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :goto_1
    return-void
.end method
