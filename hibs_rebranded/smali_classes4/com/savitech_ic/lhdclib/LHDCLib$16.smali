.class Lcom/savitech_ic/lhdclib/LHDCLib$16;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;->upgradeFirmware(Ljava/lang/String;[B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

.field final synthetic val$firmwarebin:[B

.field final synthetic val$proStr:Ljava/lang/String;

.field final synthetic val$result:[Z


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;[ZLjava/lang/String;[B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$proStr:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$firmwarebin:[B

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 11

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :try_start_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    iget-object v4, v4, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 10
    .line 11
    sget-object v5, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Connected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 12
    .line 13
    if-eq v4, v5, :cond_1

    .line 14
    .line 15
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 16
    .line 17
    aput-boolean v3, v4, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 20
    .line 21
    invoke-static {v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    sget-object v5, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 26
    .line 27
    invoke-virtual {v4, v5, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 39
    .line 40
    aget-boolean v0, v0, v3

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void

    .line 60
    :catchall_0
    move-exception v4

    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :cond_1
    :try_start_2
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const-string v5, "openSession : Request open session"

    .line 68
    .line 69
    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$proStr:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v4}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageOpenSession(Ljava/lang/String;)[B

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v5, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->writeCmd([B)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    :goto_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    iget-object v6, v6, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 94
    .line 95
    sget-object v7, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 96
    .line 97
    if-eq v6, v7, :cond_7

    .line 98
    .line 99
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    iget-object v6, v6, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 104
    .line 105
    sget-object v7, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Disconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 106
    .line 107
    if-ne v6, v7, :cond_3

    .line 108
    .line 109
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    const-string v5, "openSession : Disconnected"

    .line 114
    .line 115
    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 119
    .line 120
    aput-boolean v3, v4, v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 121
    .line 122
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 123
    .line 124
    invoke-static {v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    sget-object v5, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 129
    .line 130
    invoke-virtual {v4, v5, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :try_start_3
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :catch_1
    move-exception v0

    .line 138
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 139
    .line 140
    .line 141
    :goto_2
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 142
    .line 143
    aget-boolean v0, v0, v3

    .line 144
    .line 145
    if-eqz v0, :cond_2

    .line 146
    .line 147
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 148
    .line 149
    .line 150
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;

    .line 155
    .line 156
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 160
    .line 161
    .line 162
    :cond_2
    return-void

    .line 163
    :cond_3
    :try_start_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 164
    .line 165
    .line 166
    move-result-wide v6

    .line 167
    sub-long/2addr v6, v4

    .line 168
    const-wide/16 v8, 0x1388

    .line 169
    .line 170
    cmp-long v10, v6, v8

    .line 171
    .line 172
    if-ltz v10, :cond_5

    .line 173
    .line 174
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    const-string v5, "openSession : Request timeout"

    .line 179
    .line 180
    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 184
    .line 185
    aput-boolean v3, v4, v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 186
    .line 187
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 188
    .line 189
    invoke-static {v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    sget-object v5, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 194
    .line 195
    invoke-virtual {v4, v5, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :try_start_5
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_2

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :catch_2
    move-exception v0

    .line 203
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 204
    .line 205
    .line 206
    :goto_3
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 207
    .line 208
    aget-boolean v0, v0, v3

    .line 209
    .line 210
    if-eqz v0, :cond_4

    .line 211
    .line 212
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 213
    .line 214
    .line 215
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;

    .line 220
    .line 221
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 225
    .line 226
    .line 227
    :cond_4
    return-void

    .line 228
    :cond_5
    const-wide/16 v6, 0x64

    .line 229
    .line 230
    :try_start_6
    invoke-static {v6, v7}, Ljava/lang/Thread;->sleep(J)V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 231
    .line 232
    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :catch_3
    move-exception v4

    .line 236
    :try_start_7
    invoke-virtual {v4}, Ljava/lang/Throwable;->printStackTrace()V

    .line 237
    .line 238
    .line 239
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    const-string v5, "openSession : Wait fails"

    .line 244
    .line 245
    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 249
    .line 250
    aput-boolean v3, v4, v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 251
    .line 252
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 253
    .line 254
    invoke-static {v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    sget-object v5, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 259
    .line 260
    invoke-virtual {v4, v5, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :try_start_8
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_8
    .catch Ljava/lang/InterruptedException; {:try_start_8 .. :try_end_8} :catch_4

    .line 264
    .line 265
    .line 266
    goto :goto_4

    .line 267
    :catch_4
    move-exception v0

    .line 268
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 269
    .line 270
    .line 271
    :goto_4
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 272
    .line 273
    aget-boolean v0, v0, v3

    .line 274
    .line 275
    if-eqz v0, :cond_6

    .line 276
    .line 277
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 278
    .line 279
    .line 280
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;

    .line 285
    .line 286
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 290
    .line 291
    .line 292
    :cond_6
    return-void

    .line 293
    :cond_7
    :try_start_9
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    const-string v5, "openSession : Request open session success"

    .line 298
    .line 299
    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 300
    .line 301
    .line 302
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 303
    .line 304
    const/4 v5, 0x1

    .line 305
    aput-boolean v5, v4, v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 306
    .line 307
    iget-object v4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 308
    .line 309
    invoke-static {v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    sget-object v5, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 314
    .line 315
    invoke-virtual {v4, v5, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :try_start_a
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_a
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_a} :catch_5

    .line 319
    .line 320
    .line 321
    goto :goto_5

    .line 322
    :catch_5
    move-exception v0

    .line 323
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 324
    .line 325
    .line 326
    :goto_5
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 327
    .line 328
    aget-boolean v0, v0, v3

    .line 329
    .line 330
    if-eqz v0, :cond_8

    .line 331
    .line 332
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 333
    .line 334
    .line 335
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;

    .line 340
    .line 341
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 345
    .line 346
    .line 347
    :cond_8
    return-void

    .line 348
    :goto_6
    iget-object v5, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 349
    .line 350
    invoke-static {v5}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    sget-object v6, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 355
    .line 356
    invoke-virtual {v5, v6, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    :try_start_b
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_b
    .catch Ljava/lang/InterruptedException; {:try_start_b .. :try_end_b} :catch_6

    .line 360
    .line 361
    .line 362
    goto :goto_7

    .line 363
    :catch_6
    move-exception v0

    .line 364
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 365
    .line 366
    .line 367
    :goto_7
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$result:[Z

    .line 368
    .line 369
    aget-boolean v0, v0, v3

    .line 370
    .line 371
    if-eqz v0, :cond_9

    .line 372
    .line 373
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 374
    .line 375
    .line 376
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;

    .line 381
    .line 382
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 386
    .line 387
    .line 388
    :cond_9
    throw v4
.end method
