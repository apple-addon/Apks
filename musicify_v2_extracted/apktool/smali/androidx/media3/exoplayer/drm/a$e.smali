.class public final Landroidx/media3/exoplayer/drm/a$e;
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
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/drm/a;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/drm/a;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a$e;->a:Landroidx/media3/exoplayer/drm/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 9

    .line 1
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/util/Pair;

    .line 4
    .line 5
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 8
    .line 9
    iget p1, p1, Landroid/os/Message;->what:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x2

    .line 14
    const/4 v5, 0x1

    .line 15
    if-eq p1, v5, :cond_d

    .line 16
    .line 17
    if-eq p1, v4, :cond_4

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq p1, v1, :cond_0

    .line 21
    .line 22
    goto/16 :goto_8

    .line 23
    .line 24
    :cond_0
    const-string p1, "ResponseHandler::handleMessage() MSG_CERT"

    .line 25
    .line 26
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a$e;->a:Landroidx/media3/exoplayer/drm/a;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string p1, "onCertificateResponse() certificateData: "

    .line 35
    .line 36
    const-string v1, "onCertificateResponse() IN"

    .line 37
    .line 38
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->g()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    const-string p0, "onCertificateResponse() This event is stale"

    .line 48
    .line 49
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :cond_1
    instance-of v1, v0, Ljava/lang/Exception;

    .line 55
    .line 56
    const-string v2, "onCertificateResponse() ERROR "

    .line 57
    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    check-cast v0, Ljava/lang/Exception;

    .line 61
    .line 62
    new-instance p1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, LC3/x;->d(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0, v3}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_8

    .line 85
    .line 86
    :cond_2
    :try_start_0
    check-cast v0, Landroidx/media3/exoplayer/drm/x$a;

    .line 87
    .line 88
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/x$a;->a:[B

    .line 89
    .line 90
    new-instance v1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    array-length p1, v0

    .line 96
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 107
    .line 108
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/drm/p;->a([B)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->j()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_3

    .line 116
    .line 117
    invoke-virtual {p0, v5}, Landroidx/media3/exoplayer/drm/a;->f(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :catch_0
    move-exception p1

    .line 122
    new-instance v0, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {v0}, LC3/x;->d(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1, v3}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 142
    .line 143
    .line 144
    :cond_3
    :goto_0
    const-string p0, "onCertificateResponse() OUT"

    .line 145
    .line 146
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    goto/16 :goto_8

    .line 150
    .line 151
    :cond_4
    const-string p1, "ResponseHandler::handleMessage() MSG_KEYS"

    .line 152
    .line 153
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a$e;->a:Landroidx/media3/exoplayer/drm/a;

    .line 157
    .line 158
    const-string p1, "onKeyResponse() state: "

    .line 159
    .line 160
    const-string v4, "onKeyResponse() keySetIdLen: "

    .line 161
    .line 162
    const-string v6, "onKeyResponse() pushing keys sessionId: "

    .line 163
    .line 164
    iget-object v7, p0, Landroidx/media3/exoplayer/drm/a;->y:Landroidx/media3/exoplayer/drm/p$a;

    .line 165
    .line 166
    if-ne v1, v7, :cond_c

    .line 167
    .line 168
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->g()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_5

    .line 173
    .line 174
    goto/16 :goto_6

    .line 175
    .line 176
    :cond_5
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->p:Ljava/lang/Object;

    .line 177
    .line 178
    monitor-enter v1

    .line 179
    :try_start_1
    iget-object v7, p0, Landroidx/media3/exoplayer/drm/a;->z:Landroidx/media3/exoplayer/drm/v$a;

    .line 180
    .line 181
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    new-instance v8, Landroidx/media3/exoplayer/drm/v;

    .line 185
    .line 186
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 187
    .line 188
    .line 189
    iget-object v7, v7, Landroidx/media3/exoplayer/drm/v$a;->a:LUf/E$a;

    .line 190
    .line 191
    invoke-virtual {v7}, LUf/E$a;->g()LUf/l0;

    .line 192
    .line 193
    .line 194
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->z:Landroidx/media3/exoplayer/drm/v$a;

    .line 195
    .line 196
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 197
    instance-of v1, v0, Ljava/lang/Exception;

    .line 198
    .line 199
    if-nez v1, :cond_b

    .line 200
    .line 201
    instance-of v1, v0, Ljava/lang/NoSuchMethodError;

    .line 202
    .line 203
    if-eqz v1, :cond_6

    .line 204
    .line 205
    goto/16 :goto_5

    .line 206
    .line 207
    :cond_6
    :try_start_2
    check-cast v0, Landroidx/media3/exoplayer/drm/x$a;

    .line 208
    .line 209
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/x$a;->c:Landroidx/media3/exoplayer/drm/e;

    .line 210
    .line 211
    iget-object v1, v0, Landroidx/media3/exoplayer/drm/e;->c:[B

    .line 212
    .line 213
    const-string v2, "onKeyResponse() mode: 0, status: 0"

    .line 214
    .line 215
    invoke-static {v2}, LC3/x;->b(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    new-instance v2, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 224
    .line 225
    invoke-static {v3}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string v3, " key: "

    .line 233
    .line 234
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-static {v1}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-static {v2}, LC3/x;->b(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 252
    .line 253
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 254
    .line 255
    invoke-interface {v2, v3, v1}, Landroidx/media3/exoplayer/drm/p;->provideKeyResponse([B[B)[B

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    new-instance v2, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    if-eqz v1, :cond_7

    .line 265
    .line 266
    array-length v3, v1

    .line 267
    goto :goto_1

    .line 268
    :catch_1
    move-exception p1

    .line 269
    goto :goto_4

    .line 270
    :cond_7
    const/4 v3, -0x1

    .line 271
    :goto_1
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-static {v2}, LC3/x;->b(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 282
    .line 283
    if-eqz v2, :cond_8

    .line 284
    .line 285
    if-eqz v1, :cond_8

    .line 286
    .line 287
    array-length v2, v1

    .line 288
    if-eqz v2, :cond_8

    .line 289
    .line 290
    iput-object v1, p0, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 291
    .line 292
    invoke-virtual {v0}, Landroidx/media3/exoplayer/drm/e;->a()Landroidx/media3/exoplayer/drm/e$a;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    iput-object v1, v2, Landroidx/media3/exoplayer/drm/e$a;->c:[B

    .line 297
    .line 298
    new-instance v1, Landroidx/media3/exoplayer/drm/e;

    .line 299
    .line 300
    invoke-direct {v1, v2}, Landroidx/media3/exoplayer/drm/e;-><init>(Landroidx/media3/exoplayer/drm/e$a;)V

    .line 301
    .line 302
    .line 303
    :cond_8
    iget-wide v1, v0, Landroidx/media3/exoplayer/drm/e;->a:J

    .line 304
    .line 305
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    cmp-long v1, v1, v3

    .line 311
    .line 312
    if-eqz v1, :cond_9

    .line 313
    .line 314
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 315
    .line 316
    .line 317
    goto :goto_2

    .line 318
    :cond_9
    iget-wide v0, v0, Landroidx/media3/exoplayer/drm/e;->d:J

    .line 319
    .line 320
    cmp-long v0, v0, v3

    .line 321
    .line 322
    if-eqz v0, :cond_a

    .line 323
    .line 324
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 325
    .line 326
    .line 327
    :cond_a
    :goto_2
    const/4 v0, 0x4

    .line 328
    iput v0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 329
    .line 330
    new-instance v0, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    iget p1, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 336
    .line 337
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    const-string p1, " drmKeysLoaded"

    .line 341
    .line 342
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 353
    .line 354
    iget-object v0, p1, LC3/p;->a:Ljava/lang/Object;

    .line 355
    .line 356
    monitor-enter v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_2 .. :try_end_2} :catch_1

    .line 357
    :try_start_3
    iget-object p1, p1, LC3/p;->c:Ljava/util/Set;

    .line 358
    .line 359
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 360
    :try_start_4
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-eqz v0, :cond_11

    .line 369
    .line 370
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    check-cast v0, Landroidx/media3/exoplayer/drm/j$a;

    .line 375
    .line 376
    invoke-virtual {v0, v8}, Landroidx/media3/exoplayer/drm/j$a;->a(Landroidx/media3/exoplayer/drm/v;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_4 .. :try_end_4} :catch_1

    .line 377
    .line 378
    .line 379
    goto :goto_3

    .line 380
    :catchall_0
    move-exception p1

    .line 381
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 382
    :try_start_6
    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_6 .. :try_end_6} :catch_1

    .line 383
    :goto_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 384
    .line 385
    const-string v1, "onKeyResponse() ERROR "

    .line 386
    .line 387
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-static {v0}, LC3/x;->d(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {p0, p1, v5}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 405
    .line 406
    .line 407
    goto/16 :goto_8

    .line 408
    .line 409
    :cond_b
    :goto_5
    const-string p1, "onKeyResponse() response is an Exception"

    .line 410
    .line 411
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    check-cast v0, Ljava/lang/Throwable;

    .line 415
    .line 416
    invoke-virtual {p0, v0, v3}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 417
    .line 418
    .line 419
    goto/16 :goto_8

    .line 420
    .line 421
    :catchall_1
    move-exception p0

    .line 422
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 423
    throw p0

    .line 424
    :cond_c
    :goto_6
    const-string p1, "onKeyResponse() This event is stale"

    .line 425
    .line 426
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    instance-of p1, v0, Ljava/lang/Exception;

    .line 430
    .line 431
    if-eqz p1, :cond_11

    .line 432
    .line 433
    const-string p1, "onKeyResponse() stale response is an Exception"

    .line 434
    .line 435
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    check-cast v0, Ljava/lang/Exception;

    .line 439
    .line 440
    invoke-virtual {p0, v0, v3}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 441
    .line 442
    .line 443
    goto :goto_8

    .line 444
    :cond_d
    const-string p1, "ResponseHandler::handleMessage() MSG_PROVISION"

    .line 445
    .line 446
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a$e;->a:Landroidx/media3/exoplayer/drm/a;

    .line 450
    .line 451
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->A:Landroidx/media3/exoplayer/drm/p$b;

    .line 452
    .line 453
    if-ne v1, p1, :cond_11

    .line 454
    .line 455
    iget p1, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 456
    .line 457
    if-eq p1, v4, :cond_e

    .line 458
    .line 459
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->g()Z

    .line 460
    .line 461
    .line 462
    move-result p1

    .line 463
    if-nez p1, :cond_e

    .line 464
    .line 465
    goto :goto_8

    .line 466
    :cond_e
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->A:Landroidx/media3/exoplayer/drm/p$b;

    .line 467
    .line 468
    instance-of p1, v0, Ljava/lang/Exception;

    .line 469
    .line 470
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->d:Landroidx/media3/exoplayer/drm/a$a;

    .line 471
    .line 472
    if-eqz p1, :cond_f

    .line 473
    .line 474
    check-cast v0, Ljava/lang/Exception;

    .line 475
    .line 476
    check-cast v1, Landroidx/media3/exoplayer/drm/b$e;

    .line 477
    .line 478
    invoke-virtual {v1, v0, v3}, Landroidx/media3/exoplayer/drm/b$e;->a(Ljava/lang/Exception;Z)V

    .line 479
    .line 480
    .line 481
    goto :goto_8

    .line 482
    :cond_f
    :try_start_8
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 483
    .line 484
    check-cast v0, Landroidx/media3/exoplayer/drm/x$a;

    .line 485
    .line 486
    iget-object p1, v0, Landroidx/media3/exoplayer/drm/x$a;->a:[B

    .line 487
    .line 488
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/drm/p;->provideProvisionResponse([B)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    .line 489
    .line 490
    .line 491
    check-cast v1, Landroidx/media3/exoplayer/drm/b$e;

    .line 492
    .line 493
    iput-object v2, v1, Landroidx/media3/exoplayer/drm/b$e;->b:Landroidx/media3/exoplayer/drm/a;

    .line 494
    .line 495
    iget-object p0, v1, Landroidx/media3/exoplayer/drm/b$e;->a:Ljava/util/HashSet;

    .line 496
    .line 497
    invoke-static {p0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    invoke-virtual {p0}, Ljava/util/HashSet;->clear()V

    .line 502
    .line 503
    .line 504
    invoke-virtual {p1, v3}, LUf/E;->B(I)LUf/E$b;

    .line 505
    .line 506
    .line 507
    move-result-object p0

    .line 508
    :cond_10
    :goto_7
    invoke-virtual {p0}, LUf/a;->hasNext()Z

    .line 509
    .line 510
    .line 511
    move-result p1

    .line 512
    if-eqz p1, :cond_11

    .line 513
    .line 514
    invoke-virtual {p0}, LUf/a;->next()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object p1

    .line 518
    check-cast p1, Landroidx/media3/exoplayer/drm/a;

    .line 519
    .line 520
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 521
    .line 522
    .line 523
    const-string v0, "onProvisionCompleted()"

    .line 524
    .line 525
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {p1}, Landroidx/media3/exoplayer/drm/a;->j()Z

    .line 529
    .line 530
    .line 531
    move-result v0

    .line 532
    if-eqz v0, :cond_10

    .line 533
    .line 534
    invoke-virtual {p1, v5}, Landroidx/media3/exoplayer/drm/a;->f(Z)V

    .line 535
    .line 536
    .line 537
    goto :goto_7

    .line 538
    :catch_2
    move-exception p0

    .line 539
    check-cast v1, Landroidx/media3/exoplayer/drm/b$e;

    .line 540
    .line 541
    invoke-virtual {v1, p0, v5}, Landroidx/media3/exoplayer/drm/b$e;->a(Ljava/lang/Exception;Z)V

    .line 542
    .line 543
    .line 544
    :cond_11
    :goto_8
    return-void
.end method
