.class public final Landroidx/media3/exoplayer/drm/a$c;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "HandlerLeak"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Landroidx/media3/exoplayer/drm/a;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/drm/a;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;Z)V
    .locals 7

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/a$d;

    .line 2
    .line 3
    sget-object v1, LR3/q;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v4

    .line 13
    move-object v6, p2

    .line 14
    move v3, p3

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/drm/a$d;-><init>(JZJLjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v0, "RequestHandler::handleMessage() MSG_PROVISION executeProvisionRequest uuid: "

    .line 6
    .line 7
    const-string v3, "RequestHandler::handleMessage() MSG_KEYS executeKeyRequest uuid: "

    .line 8
    .line 9
    const-string v4, "RequestHandler::handleMessage() MSG_CERT executeKeyRequest uuid: "

    .line 10
    .line 11
    iget-object v5, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v5, Landroidx/media3/exoplayer/drm/a$d;

    .line 14
    .line 15
    const/4 v6, 0x3

    .line 16
    const/4 v7, 0x1

    .line 17
    :try_start_0
    iget v8, v2, Landroid/os/Message;->what:I

    .line 18
    .line 19
    if-eq v8, v7, :cond_4

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    if-eq v8, v0, :cond_2

    .line 23
    .line 24
    if-ne v8, v6, :cond_1

    .line 25
    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 32
    .line 33
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 46
    .line 47
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 48
    .line 49
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/p;->d()[B

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    array-length v3, v0

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    iget-object v0, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 57
    .line 58
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/a;->l:Landroidx/media3/exoplayer/drm/x;

    .line 59
    .line 60
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 61
    .line 62
    invoke-interface {v3, v0}, Landroidx/media3/exoplayer/drm/x;->executeCertRequest(Ljava/util/UUID;)Landroidx/media3/exoplayer/drm/x$a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto/16 :goto_5

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :catch_1
    move-exception v0

    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :cond_0
    const-string v3, "RequestHandler::handleMessage() FOUND A LOCAL CERT"

    .line 75
    .line 76
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    new-instance v3, Landroidx/media3/exoplayer/drm/x$a;

    .line 80
    .line 81
    invoke-direct {v3, v0}, Landroidx/media3/exoplayer/drm/x$a;-><init>([B)V

    .line 82
    .line 83
    .line 84
    move-object v0, v3

    .line 85
    goto/16 :goto_5

    .line 86
    .line 87
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 88
    .line 89
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 99
    .line 100
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 101
    .line 102
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 113
    .line 114
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/a;->l:Landroidx/media3/exoplayer/drm/x;

    .line 115
    .line 116
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 117
    .line 118
    iget-object v4, v5, Landroidx/media3/exoplayer/drm/a$d;->d:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v4, Landroidx/media3/exoplayer/drm/p$a;

    .line 121
    .line 122
    invoke-interface {v3, v0, v4}, Landroidx/media3/exoplayer/drm/x;->executeLicenseKeyRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$a;)Landroidx/media3/exoplayer/drm/x$a;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 127
    .line 128
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/a;->p:Ljava/lang/Object;

    .line 129
    .line 130
    monitor-enter v3
    :try_end_0
    .catch Landroidx/media3/exoplayer/drm/y; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 131
    :try_start_1
    iget-object v4, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 132
    .line 133
    iget-object v4, v4, Landroidx/media3/exoplayer/drm/a;->z:Landroidx/media3/exoplayer/drm/v$a;

    .line 134
    .line 135
    if-eqz v4, :cond_3

    .line 136
    .line 137
    iget-object v8, v0, Landroidx/media3/exoplayer/drm/x$a;->b:LR3/q;

    .line 138
    .line 139
    if-eqz v8, :cond_3

    .line 140
    .line 141
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 142
    .line 143
    .line 144
    move-result-wide v9

    .line 145
    iget-wide v11, v5, Landroidx/media3/exoplayer/drm/a$d;->c:J

    .line 146
    .line 147
    sub-long v19, v9, v11

    .line 148
    .line 149
    new-instance v13, LR3/q;

    .line 150
    .line 151
    iget-wide v9, v8, LR3/q;->d:J

    .line 152
    .line 153
    iget-wide v11, v8, LR3/q;->f:J

    .line 154
    .line 155
    iget-object v14, v8, LR3/q;->a:LF3/n;

    .line 156
    .line 157
    iget-object v15, v8, LR3/q;->b:Landroid/net/Uri;

    .line 158
    .line 159
    iget-object v8, v8, LR3/q;->c:Ljava/util/Map;

    .line 160
    .line 161
    move-object/from16 v16, v8

    .line 162
    .line 163
    move-wide/from16 v17, v9

    .line 164
    .line 165
    move-wide/from16 v21, v11

    .line 166
    .line 167
    invoke-direct/range {v13 .. v22}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 168
    .line 169
    .line 170
    iget-object v4, v4, Landroidx/media3/exoplayer/drm/v$a;->a:LUf/E$a;

    .line 171
    .line 172
    invoke-virtual {v4, v13}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :catchall_0
    move-exception v0

    .line 177
    goto :goto_1

    .line 178
    :cond_3
    :goto_0
    monitor-exit v3

    .line 179
    goto/16 :goto_5

    .line 180
    .line 181
    :goto_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 182
    :try_start_2
    throw v0

    .line 183
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iget-object v0, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 189
    .line 190
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 191
    .line 192
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-object v0, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 203
    .line 204
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/a;->l:Landroidx/media3/exoplayer/drm/x;

    .line 205
    .line 206
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 207
    .line 208
    iget-object v4, v5, Landroidx/media3/exoplayer/drm/a$d;->d:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v4, Landroidx/media3/exoplayer/drm/p$b;

    .line 211
    .line 212
    invoke-interface {v3, v0, v4}, Landroidx/media3/exoplayer/drm/x;->executeProvisionRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$b;)Landroidx/media3/exoplayer/drm/x$a;

    .line 213
    .line 214
    .line 215
    move-result-object v0
    :try_end_2
    .catch Landroidx/media3/exoplayer/drm/y; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 216
    goto/16 :goto_5

    .line 217
    .line 218
    :goto_2
    const-string v3, "Key/provisioning request produced an unexpected exception. Not retrying."

    .line 219
    .line 220
    invoke-static {v3, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_5

    .line 224
    .line 225
    :goto_3
    iget-object v3, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v3, Landroidx/media3/exoplayer/drm/a$d;

    .line 228
    .line 229
    iget-boolean v4, v3, Landroidx/media3/exoplayer/drm/a$d;->b:Z

    .line 230
    .line 231
    if-nez v4, :cond_5

    .line 232
    .line 233
    goto/16 :goto_5

    .line 234
    .line 235
    :cond_5
    iget v4, v3, Landroidx/media3/exoplayer/drm/a$d;->e:I

    .line 236
    .line 237
    add-int/2addr v4, v7

    .line 238
    iput v4, v3, Landroidx/media3/exoplayer/drm/a$d;->e:I

    .line 239
    .line 240
    iget-object v7, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 241
    .line 242
    iget-object v7, v7, Landroidx/media3/exoplayer/drm/a;->j:LV3/i;

    .line 243
    .line 244
    invoke-interface {v7, v6}, LV3/i;->getMinimumLoadableRetryCount(I)I

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-le v4, v6, :cond_6

    .line 249
    .line 250
    goto/16 :goto_5

    .line 251
    .line 252
    :cond_6
    new-instance v7, LR3/q;

    .line 253
    .line 254
    iget-object v8, v0, Landroidx/media3/exoplayer/drm/y;->a:LF3/n;

    .line 255
    .line 256
    iget-object v9, v0, Landroidx/media3/exoplayer/drm/y;->b:Landroid/net/Uri;

    .line 257
    .line 258
    iget-object v10, v0, Landroidx/media3/exoplayer/drm/y;->c:Ljava/util/Map;

    .line 259
    .line 260
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 261
    .line 262
    .line 263
    move-result-wide v11

    .line 264
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 265
    .line 266
    .line 267
    move-result-wide v13

    .line 268
    move-object v4, v7

    .line 269
    iget-wide v6, v3, Landroidx/media3/exoplayer/drm/a$d;->c:J

    .line 270
    .line 271
    sub-long/2addr v13, v6

    .line 272
    iget-wide v6, v0, Landroidx/media3/exoplayer/drm/y;->d:J

    .line 273
    .line 274
    move-wide v15, v6

    .line 275
    move-object v7, v4

    .line 276
    invoke-direct/range {v7 .. v16}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    instance-of v6, v6, Ljava/io/IOException;

    .line 284
    .line 285
    if-eqz v6, :cond_7

    .line 286
    .line 287
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 288
    .line 289
    .line 290
    move-result-object v6

    .line 291
    check-cast v6, Ljava/io/IOException;

    .line 292
    .line 293
    goto :goto_4

    .line 294
    :cond_7
    new-instance v6, Landroidx/media3/exoplayer/drm/a$f;

    .line 295
    .line 296
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    invoke-direct {v6, v7}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    :goto_4
    iget-object v7, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 304
    .line 305
    iget-object v7, v7, Landroidx/media3/exoplayer/drm/a;->j:LV3/i;

    .line 306
    .line 307
    new-instance v8, LV3/i$c;

    .line 308
    .line 309
    iget v3, v3, Landroidx/media3/exoplayer/drm/a$d;->e:I

    .line 310
    .line 311
    invoke-direct {v8, v3, v6}, LV3/i$c;-><init>(ILjava/io/IOException;)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v7, v8}, LV3/i;->a(LV3/i$c;)J

    .line 315
    .line 316
    .line 317
    move-result-wide v6

    .line 318
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    cmp-long v3, v6, v8

    .line 324
    .line 325
    if-nez v3, :cond_8

    .line 326
    .line 327
    goto :goto_5

    .line 328
    :cond_8
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 329
    .line 330
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/a;->p:Ljava/lang/Object;

    .line 331
    .line 332
    monitor-enter v3

    .line 333
    :try_start_3
    iget-object v8, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 334
    .line 335
    iget-object v8, v8, Landroidx/media3/exoplayer/drm/a;->z:Landroidx/media3/exoplayer/drm/v$a;

    .line 336
    .line 337
    if-eqz v8, :cond_9

    .line 338
    .line 339
    iget-object v8, v8, Landroidx/media3/exoplayer/drm/v$a;->a:LUf/E$a;

    .line 340
    .line 341
    invoke-virtual {v8, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    :cond_9
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 345
    monitor-enter p0

    .line 346
    :try_start_4
    iget-boolean v3, v1, Landroidx/media3/exoplayer/drm/a$c;->a:Z

    .line 347
    .line 348
    if-nez v3, :cond_a

    .line 349
    .line 350
    invoke-static {v2}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {v1, v0, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 355
    .line 356
    .line 357
    monitor-exit p0

    .line 358
    goto :goto_7

    .line 359
    :catchall_1
    move-exception v0

    .line 360
    goto :goto_9

    .line 361
    :cond_a
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 362
    :goto_5
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 363
    .line 364
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/a;->j:LV3/i;

    .line 365
    .line 366
    iget-wide v6, v5, Landroidx/media3/exoplayer/drm/a$d;->a:J

    .line 367
    .line 368
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    monitor-enter p0

    .line 372
    :try_start_5
    iget-boolean v3, v1, Landroidx/media3/exoplayer/drm/a$c;->a:Z

    .line 373
    .line 374
    if-nez v3, :cond_b

    .line 375
    .line 376
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/a$c;->b:Landroidx/media3/exoplayer/drm/a;

    .line 377
    .line 378
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/a;->o:Landroidx/media3/exoplayer/drm/a$e;

    .line 379
    .line 380
    iget v2, v2, Landroid/os/Message;->what:I

    .line 381
    .line 382
    iget-object v4, v5, Landroidx/media3/exoplayer/drm/a$d;->d:Ljava/lang/Object;

    .line 383
    .line 384
    invoke-static {v4, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v3, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 393
    .line 394
    .line 395
    goto :goto_6

    .line 396
    :catchall_2
    move-exception v0

    .line 397
    goto :goto_8

    .line 398
    :cond_b
    :goto_6
    monitor-exit p0

    .line 399
    :goto_7
    return-void

    .line 400
    :goto_8
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 401
    throw v0

    .line 402
    :goto_9
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 403
    throw v0

    .line 404
    :catchall_3
    move-exception v0

    .line 405
    :try_start_7
    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 406
    throw v0
.end method
