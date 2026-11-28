.class public final Lׅ/w11;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static volatile p:I

.field public static volatile О:Z

.field public static final р:Lׅ/dc0;


# instance fields
.field public final A:Lׅ/yf0;

.field public final B:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public final H:Ljava/lang/Object;

.field public K:Z

.field public P:Lcom/auris/audioplayer/processing/Pipeline2;

.field public final X:Lׅ/i7;

.field public x:Lׅ/t01;

.field public y:I

.field public volatile Р:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/dc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/w11;->р:Lׅ/dc0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerServiceCore;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    new-instance v0, Lׅ/yf0;

    .line 7
    .line 8
    const/16 v1, 0x15

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/w11;->A:Lׅ/yf0;

    .line 14
    .line 15
    new-instance v0, Lׅ/i7;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lׅ/i7;-><init>(Lcom/auris/audioplayer/player/PlayerServiceCore;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/w11;->X:Lׅ/i7;

    .line 21
    .line 22
    new-instance p1, Ljava/lang/Object;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/w11;->H:Ljava/lang/Object;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final B(ILjava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const p1, 0x7f08099d

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const p1, 0x7f08008e

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const p1, 0x7f08099e

    .line 16
    .line 17
    .line 18
    :goto_0
    if-nez p2, :cond_3

    .line 19
    .line 20
    iget-object p2, p0, Lׅ/w11;->x:Lׅ/t01;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    iget-object p2, p2, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    iget-object p2, p2, Lcom/auris/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 p2, 0x0

    .line 32
    :goto_1
    if-nez p2, :cond_3

    .line 33
    .line 34
    const-string p2, "?"

    .line 35
    .line 36
    :cond_3
    iget-object v0, p0, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 37
    .line 38
    iget-object v1, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 45
    .line 46
    const v2, 0x7f080203

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {p2, v1}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const/16 v1, 0x1388

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-static {v0, v2, p2, p1, v1}, Lׅ/u12;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-boolean v0, v1, Lׅ/w11;->Р:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "PSPipelineThread"

    .line 8
    .line 9
    const-string v2, "exitRequested before build, exiting"

    .line 10
    .line 11
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string v0, "PSPipelineThread"

    .line 16
    .line 17
    sget v2, Lׅ/w11;->p:I

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-lez v2, :cond_1

    .line 22
    .line 23
    new-array v2, v3, [B

    .line 24
    .line 25
    sget v5, Lׅ/w11;->p:I

    .line 26
    .line 27
    const-wide/16 v6, 0x0

    .line 28
    .line 29
    invoke-static {v5, v6, v7, v2}, Lcom/auris/audioplayer/jni/NativeUtils;->pread_byte(IJ[B)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_2

    .line 34
    .line 35
    aget-byte v2, v2, v4

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const-string v2, "readCrashTransFileByte !crashTransFileFD"

    .line 39
    .line 40
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_2
    const/4 v2, 0x0

    .line 44
    :goto_0
    const/4 v5, 0x2

    .line 45
    const/4 v6, 0x0

    .line 46
    if-eqz v2, :cond_6

    .line 47
    .line 48
    sget-boolean v7, Lׅ/w11;->О:Z

    .line 49
    .line 50
    if-nez v7, :cond_6

    .line 51
    .line 52
    new-instance v7, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v8, "Previous pipeline start failed, reverting to the safe mode. Transaction byte="

    .line 55
    .line 56
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    iget-object v0, v1, Lׅ/w11;->A:Lׅ/yf0;

    .line 70
    .line 71
    invoke-virtual {v0, v4, v6}, Lׅ/yf0;->у(ZLׅ/t01;)Lׅ/t01;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-boolean v2, v0, Lׅ/t01;->х:Z

    .line 76
    .line 77
    if-nez v2, :cond_5

    .line 78
    .line 79
    iget v2, v0, Lׅ/t01;->B:I

    .line 80
    .line 81
    if-ltz v2, :cond_4

    .line 82
    .line 83
    const/4 v7, 0x6

    .line 84
    if-ge v2, v7, :cond_4

    .line 85
    .line 86
    iget-object v7, v0, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 87
    .line 88
    if-nez v7, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    iget-object v7, v0, Lׅ/t01;->А:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v2, v6, v7}, Lׅ/l30;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    sget-object v2, Lׅ/l30;->K:Lׅ/l30;

    .line 97
    .line 98
    invoke-virtual {v2, v4}, Lׅ/y40;->С(Z)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    :goto_1
    const-string v2, "PSOutputOptsManager"

    .line 103
    .line 104
    new-instance v7, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v8, "bad outputOpts="

    .line 107
    .line 108
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-static {v2, v7}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :cond_5
    :goto_2
    iput-boolean v3, v1, Lׅ/w11;->K:Z

    .line 122
    .line 123
    iget-object v0, v0, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 124
    .line 125
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v1, v5, v0}, Lׅ/w11;->B(ILjava/lang/String;)V

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_6
    if-eqz v2, :cond_7

    .line 132
    .line 133
    new-instance v7, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v8, "ignoring own in-process transaction byte="

    .line 136
    .line 137
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    :cond_7
    iput-boolean v4, v1, Lׅ/w11;->K:Z

    .line 151
    .line 152
    :goto_3
    const/4 v2, 0x3

    .line 153
    move-object v7, v6

    .line 154
    const/4 v0, 0x3

    .line 155
    :goto_4
    add-int/lit8 v8, v0, -0x1

    .line 156
    .line 157
    if-lez v0, :cond_1d

    .line 158
    .line 159
    iget-boolean v0, v1, Lׅ/w11;->Р:Z

    .line 160
    .line 161
    if-eqz v0, :cond_8

    .line 162
    .line 163
    const-string v0, "PSPipelineThread"

    .line 164
    .line 165
    const-string v2, "exitRequested before pipeline attempt, exiting"

    .line 166
    .line 167
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_8
    iget-object v0, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 172
    .line 173
    iget-object v7, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 174
    .line 175
    sput-boolean v3, Lׅ/w11;->О:Z

    .line 176
    .line 177
    :try_start_0
    new-instance v9, Lcom/auris/audioplayer/processing/Pipeline2;

    .line 178
    .line 179
    iget-object v0, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 180
    .line 181
    iget-object v10, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 182
    .line 183
    iget-object v11, v1, Lׅ/w11;->X:Lׅ/i7;

    .line 184
    .line 185
    iget-object v12, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 186
    .line 187
    invoke-virtual {v7}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 188
    .line 189
    .line 190
    move-result-object v13

    .line 191
    iget-object v0, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 192
    .line 193
    iget-object v14, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 194
    .line 195
    iget-object v15, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->H:Lcom/auris/widget/StateBus;

    .line 196
    .line 197
    sget v16, Lׅ/w11;->p:I

    .line 198
    .line 199
    invoke-direct/range {v9 .. v16}, Lcom/auris/audioplayer/processing/Pipeline2;-><init>(Landroid/content/Context;Lׅ/i7;Lׅ/wv;Landroid/os/Looper;Lcom/auris/audioplayer/plugin/NativePluginManager;Lcom/auris/widget/StateBus;I)V
    :try_end_0
    .catch Lׅ/r01; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 200
    .line 201
    .line 202
    goto :goto_8

    .line 203
    :catchall_0
    move-exception v0

    .line 204
    goto :goto_5

    .line 205
    :catch_0
    move-exception v0

    .line 206
    goto :goto_6

    .line 207
    :goto_5
    const-string v9, "PSPipelineThread"

    .line 208
    .line 209
    const-string v10, "failed to start pipeline"

    .line 210
    .line 211
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 212
    .line 213
    .line 214
    goto :goto_7

    .line 215
    :goto_6
    const-string v9, "PSPipelineThread"

    .line 216
    .line 217
    const-string v10, "failed to start output"

    .line 218
    .line 219
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 220
    .line 221
    .line 222
    :goto_7
    move-object v9, v6

    .line 223
    :goto_8
    iget-object v10, v1, Lׅ/w11;->H:Ljava/lang/Object;

    .line 224
    .line 225
    monitor-enter v10

    .line 226
    :try_start_1
    iget-boolean v0, v1, Lׅ/w11;->Р:Z

    .line 227
    .line 228
    if-eqz v0, :cond_9

    .line 229
    .line 230
    const/4 v0, 0x1

    .line 231
    goto :goto_a

    .line 232
    :cond_9
    if-eqz v9, :cond_a

    .line 233
    .line 234
    iput-object v9, v1, Lׅ/w11;->P:Lcom/auris/audioplayer/processing/Pipeline2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 235
    .line 236
    goto :goto_9

    .line 237
    :catchall_1
    move-exception v0

    .line 238
    goto/16 :goto_15

    .line 239
    .line 240
    :cond_a
    :goto_9
    const/4 v0, 0x0

    .line 241
    :goto_a
    monitor-exit v10

    .line 242
    if-eqz v0, :cond_b

    .line 243
    .line 244
    const-string v0, "PSPipelineThread"

    .line 245
    .line 246
    new-instance v2, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    const-string v3, "exitRequested during pipeline build, pipeline="

    .line 249
    .line 250
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 261
    .line 262
    .line 263
    if-eqz v9, :cond_1e

    .line 264
    .line 265
    invoke-virtual {v9, v4}, Lcom/auris/audioplayer/processing/Pipeline2;->a(I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v9}, Lcom/auris/audioplayer/processing/Pipeline2;->o()I

    .line 269
    .line 270
    .line 271
    goto/16 :goto_17

    .line 272
    .line 273
    :cond_b
    if-eqz v9, :cond_d

    .line 274
    .line 275
    const/16 v0, 0xa

    .line 276
    .line 277
    invoke-virtual {v7, v0, v9}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v9}, Lcom/auris/audioplayer/processing/Pipeline2;->o()I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    iget-object v7, v1, Lׅ/w11;->H:Ljava/lang/Object;

    .line 289
    .line 290
    monitor-enter v7

    .line 291
    :try_start_2
    iget-object v10, v1, Lׅ/w11;->P:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 292
    .line 293
    if-ne v10, v9, :cond_c

    .line 294
    .line 295
    iput-object v6, v1, Lׅ/w11;->P:Lcom/auris/audioplayer/processing/Pipeline2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 296
    .line 297
    goto :goto_b

    .line 298
    :catchall_2
    move-exception v0

    .line 299
    goto :goto_c

    .line 300
    :cond_c
    :goto_b
    monitor-exit v7

    .line 301
    goto :goto_d

    .line 302
    :goto_c
    monitor-exit v7

    .line 303
    throw v0

    .line 304
    :cond_d
    const/4 v0, 0x0

    .line 305
    :goto_d
    iget-boolean v7, v1, Lׅ/w11;->Р:Z

    .line 306
    .line 307
    if-eqz v7, :cond_e

    .line 308
    .line 309
    goto/16 :goto_17

    .line 310
    .line 311
    :cond_e
    if-nez v0, :cond_f

    .line 312
    .line 313
    if-nez v9, :cond_16

    .line 314
    .line 315
    :cond_f
    if-eqz v9, :cond_10

    .line 316
    .line 317
    invoke-virtual {v9}, Lcom/auris/audioplayer/processing/Pipeline2;->p()Lׅ/t01;

    .line 318
    .line 319
    .line 320
    move-result-object v7

    .line 321
    if-nez v7, :cond_11

    .line 322
    .line 323
    :cond_10
    iget-object v7, v1, Lׅ/w11;->x:Lׅ/t01;

    .line 324
    .line 325
    if-nez v7, :cond_11

    .line 326
    .line 327
    invoke-virtual {v1}, Lׅ/w11;->В()Lׅ/t01;

    .line 328
    .line 329
    .line 330
    move-result-object v7

    .line 331
    :cond_11
    iget-boolean v10, v7, Lׅ/t01;->х:Z

    .line 332
    .line 333
    iget-object v11, v1, Lׅ/w11;->x:Lׅ/t01;

    .line 334
    .line 335
    if-eqz v11, :cond_12

    .line 336
    .line 337
    iget-object v11, v11, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 338
    .line 339
    if-eqz v11, :cond_12

    .line 340
    .line 341
    iget-object v12, v7, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 342
    .line 343
    iget v12, v12, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 344
    .line 345
    iget v11, v11, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 346
    .line 347
    if-ne v12, v11, :cond_12

    .line 348
    .line 349
    const/4 v11, 0x1

    .line 350
    goto :goto_e

    .line 351
    :cond_12
    const/4 v11, 0x0

    .line 352
    :goto_e
    const/4 v12, -0x2

    .line 353
    if-eq v0, v12, :cond_14

    .line 354
    .line 355
    if-nez v9, :cond_13

    .line 356
    .line 357
    goto :goto_f

    .line 358
    :cond_13
    const/4 v12, 0x0

    .line 359
    goto :goto_10

    .line 360
    :cond_14
    :goto_f
    const/4 v12, 0x1

    .line 361
    :goto_10
    const-string v13, "PSPipelineThread"

    .line 362
    .line 363
    new-instance v14, Ljava/lang/StringBuilder;

    .line 364
    .line 365
    const-string v15, "Pipeline failed, pipelineLoopResult="

    .line 366
    .line 367
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    const-string v0, " isSafe="

    .line 374
    .line 375
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    const-string v0, " retryPipelines="

    .line 382
    .line 383
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    const-string v0, " usingTargetOutput="

    .line 390
    .line 391
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-static {v13, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    if-eqz v10, :cond_17

    .line 405
    .line 406
    if-eqz v12, :cond_15

    .line 407
    .line 408
    goto :goto_11

    .line 409
    :cond_15
    invoke-virtual {v1, v2, v6}, Lׅ/w11;->B(ILjava/lang/String;)V

    .line 410
    .line 411
    .line 412
    :cond_16
    move-object v7, v9

    .line 413
    goto :goto_16

    .line 414
    :cond_17
    :goto_11
    iget-object v0, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 415
    .line 416
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 417
    .line 418
    const v10, 0x7f0d0683

    .line 419
    .line 420
    .line 421
    invoke-interface {v0, v10, v4, v4, v7}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    if-eqz v12, :cond_19

    .line 425
    .line 426
    iput v3, v1, Lׅ/w11;->y:I

    .line 427
    .line 428
    const-string v0, "PSPipelineThread"

    .line 429
    .line 430
    const-string v10, "failed pipeline loop, trying safe output"

    .line 431
    .line 432
    invoke-static {v0, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 433
    .line 434
    .line 435
    iget-object v0, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 436
    .line 437
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 438
    .line 439
    iget v10, v7, Lׅ/t01;->B:I

    .line 440
    .line 441
    iget-object v7, v7, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 442
    .line 443
    iget-object v7, v7, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 444
    .line 445
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 446
    .line 447
    .line 448
    if-ne v10, v2, :cond_1a

    .line 449
    .line 450
    const-string v10, "com.auris.audioplayer/output.usbx"

    .line 451
    .line 452
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v7

    .line 456
    if-nez v7, :cond_18

    .line 457
    .line 458
    goto :goto_12

    .line 459
    :cond_18
    iget-object v7, v0, Lׅ/c21;->у:Lׅ/x8;

    .line 460
    .line 461
    new-instance v10, Lׅ/u70;

    .line 462
    .line 463
    const/16 v13, 0x15

    .line 464
    .line 465
    invoke-direct {v10, v13, v0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v7, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 469
    .line 470
    .line 471
    goto :goto_12

    .line 472
    :cond_19
    iput v5, v1, Lׅ/w11;->y:I

    .line 473
    .line 474
    const-string v0, "PSPipelineThread"

    .line 475
    .line 476
    const-string v7, "failed pipeline loop, trying safe opts"

    .line 477
    .line 478
    invoke-static {v0, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 479
    .line 480
    .line 481
    :cond_1a
    :goto_12
    if-eqz v11, :cond_1c

    .line 482
    .line 483
    if-eqz v12, :cond_1b

    .line 484
    .line 485
    goto :goto_13

    .line 486
    :cond_1b
    const/4 v0, 0x1

    .line 487
    goto :goto_14

    .line 488
    :cond_1c
    :goto_13
    const/4 v0, 0x2

    .line 489
    :goto_14
    invoke-virtual {v1, v0, v6}, Lׅ/w11;->B(ILjava/lang/String;)V

    .line 490
    .line 491
    .line 492
    move v0, v8

    .line 493
    move-object v7, v9

    .line 494
    goto/16 :goto_4

    .line 495
    .line 496
    :goto_15
    monitor-exit v10

    .line 497
    throw v0

    .line 498
    :cond_1d
    :goto_16
    if-nez v7, :cond_1e

    .line 499
    .line 500
    iget-object v0, v1, Lׅ/w11;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 501
    .line 502
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 503
    .line 504
    const/16 v2, 0x20

    .line 505
    .line 506
    invoke-virtual {v0, v2, v7}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 511
    .line 512
    .line 513
    :cond_1e
    :goto_17
    return-void
.end method

.method public final В()Lׅ/t01;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/w11;->y:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/w11;->A:Lׅ/yf0;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v3, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/w11;->x:Lׅ/t01;

    .line 15
    .line 16
    invoke-virtual {v2, v3, v0}, Lׅ/yf0;->у(ZLׅ/t01;)Lׅ/t01;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v0

    .line 27
    :cond_1
    invoke-virtual {v2, v3, v1}, Lׅ/yf0;->у(ZLׅ/t01;)Lׅ/t01;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/4 v0, 0x0

    .line 33
    invoke-virtual {v2, v0, v1}, Lׅ/yf0;->у(ZLׅ/t01;)Lׅ/t01;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    iput-object v0, p0, Lׅ/w11;->x:Lׅ/t01;

    .line 38
    .line 39
    return-object v0
.end method
