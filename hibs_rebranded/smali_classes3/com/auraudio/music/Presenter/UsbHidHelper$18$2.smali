.class Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper$18;->onSuccess([B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper$18;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;Lo5/a;LZ6/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->lambda$onSuccess$0(Lo5/a;LZ6/q;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onSuccess$0(Lo5/a;LZ6/q;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    move-object v2, p1

    .line 8
    move-object v4, p2

    .line 9
    move v6, p3

    .line 10
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$4300(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "startTransferImage endImageTransfer failed"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 15
    .line 16
    iget-object v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 17
    .line 18
    iget-object v2, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$info:Lo5/a;

    .line 19
    .line 20
    iget-object v3, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$retryCover:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iget-object v4, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 23
    .line 24
    iget v5, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$playbackEpoch:I

    .line 25
    .line 26
    iget v6, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 27
    .line 28
    move-object v7, p1

    .line 29
    invoke-static/range {v1 .. v7}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$4100(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Landroid/graphics/Bitmap;LZ6/q;IILjava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 37
    .line 38
    iget-boolean v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$sjpgTransfer:Z

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 43
    .line 44
    iget v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 45
    .line 46
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$4200(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-interface {v0, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public onSuccess()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 2
    .line 3
    iget v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3600(Lcom/auraudio/music/Presenter/UsbHidHelper;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eq v1, v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "startTransferImage endImageTransfer success"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 28
    .line 29
    iget-boolean v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$sjpgTransfer:Z

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v1, :cond_4

    .line 33
    .line 34
    iget-object v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 35
    .line 36
    monitor-enter v1

    .line 37
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 38
    .line 39
    iget v3, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 40
    .line 41
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3600(Lcom/auraudio/music/Presenter/UsbHidHelper;)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eq v3, v0, :cond_1

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v2, "startTransferImage frame done but chain superseded, stop"

    .line 58
    .line 59
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    monitor-exit v1

    .line 63
    return-void

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 68
    .line 69
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3704(Lcom/auraudio/music/Presenter/UsbHidHelper;)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iget-object v3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 76
    .line 77
    iget v4, v3, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$sjpgFrameCount:I

    .line 78
    .line 79
    if-ge v0, v4, :cond_2

    .line 80
    .line 81
    iget-object v0, v3, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 88
    .line 89
    iget-object v3, v2, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$info:Lo5/a;

    .line 90
    .line 91
    iget-object v4, v2, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 92
    .line 93
    iget v2, v2, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 94
    .line 95
    new-instance v5, Lcom/auraudio/music/Presenter/E5;

    .line 96
    .line 97
    invoke-direct {v5, p0, v3, v4, v2}, Lcom/auraudio/music/Presenter/E5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;Lo5/a;LZ6/q;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 101
    .line 102
    .line 103
    monitor-exit v1

    .line 104
    return-void

    .line 105
    :cond_2
    iget-object v0, v3, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 106
    .line 107
    iget v4, v3, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$playbackEpoch:I

    .line 108
    .line 109
    iget v3, v3, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$imageFormat:I

    .line 110
    .line 111
    invoke-static {v0, v4, v3}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3800(Lcom/auraudio/music/Presenter/UsbHidHelper;II)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 115
    .line 116
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 117
    .line 118
    invoke-static {v0, v2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3902(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 122
    .line 123
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 124
    .line 125
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$4000(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 126
    .line 127
    .line 128
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 130
    .line 131
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferSjpg:Lcom/auraudio/music/tools/Sjpg;

    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Sjpg;->getFrames()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    const-wide/16 v1, 0x0

    .line 142
    .line 143
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-eqz v3, :cond_3

    .line 148
    .line 149
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    check-cast v3, [B

    .line 154
    .line 155
    array-length v3, v3

    .line 156
    add-int/lit8 v3, v3, 0x33

    .line 157
    .line 158
    div-int/lit8 v3, v3, 0x34

    .line 159
    .line 160
    int-to-long v3, v3

    .line 161
    add-long/2addr v1, v3

    .line 162
    goto :goto_0

    .line 163
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 164
    .line 165
    .line 166
    move-result-wide v3

    .line 167
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 168
    .line 169
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 170
    .line 171
    iget-wide v5, v0, Lcom/auraudio/music/Presenter/UsbHidHelper;->s:J

    .line 172
    .line 173
    sub-long/2addr v3, v5

    .line 174
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    new-instance v5, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    const-string v6, "setCover() sjpg is sent, useTime:"

    .line 184
    .line 185
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v6, ", packets:"

    .line 192
    .line 193
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v6, ", avgPerPacket:"

    .line 200
    .line 201
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    sget-object v6, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 205
    .line 206
    const-string v7, "%.2f"

    .line 207
    .line 208
    long-to-double v3, v3

    .line 209
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 210
    .line 211
    mul-double v3, v3, v8

    .line 212
    .line 213
    long-to-double v1, v1

    .line 214
    div-double/2addr v3, v1

    .line 215
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    const/4 v2, 0x1

    .line 220
    new-array v2, v2, [Ljava/lang/Object;

    .line 221
    .line 222
    const/4 v3, 0x0

    .line 223
    aput-object v1, v2, v3

    .line 224
    .line 225
    invoke-static {v6, v7, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 240
    .line 241
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 242
    .line 243
    if-eqz v0, :cond_6

    .line 244
    .line 245
    invoke-interface {v0}, LZ6/q;->onSuccess()V

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 250
    throw v0

    .line 251
    :cond_4
    iget-object v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 252
    .line 253
    iget v3, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$playbackEpoch:I

    .line 254
    .line 255
    iget v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$imageFormat:I

    .line 256
    .line 257
    invoke-static {v1, v3, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3800(Lcom/auraudio/music/Presenter/UsbHidHelper;II)V

    .line 258
    .line 259
    .line 260
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 261
    .line 262
    iget v1, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 263
    .line 264
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 265
    .line 266
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3600(Lcom/auraudio/music/Presenter/UsbHidHelper;)I

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-ne v1, v0, :cond_5

    .line 271
    .line 272
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 273
    .line 274
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 275
    .line 276
    invoke-static {v0, v2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3902(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 277
    .line 278
    .line 279
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    .line 280
    .line 281
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 282
    .line 283
    if-eqz v0, :cond_6

    .line 284
    .line 285
    invoke-interface {v0}, LZ6/q;->onSuccess()V

    .line 286
    .line 287
    .line 288
    :cond_6
    :goto_2
    return-void
.end method
