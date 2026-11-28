.class public final Lx9/c1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/j;


# instance fields
.field public final a:Ly9/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lx9/c1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Ly9/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx9/c1;->a:Ly9/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;ZLgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/R0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/R0;

    .line 15
    .line 16
    iget v5, v4, Lx9/R0;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/R0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/R0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/R0;-><init>(Lx9/c1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/R0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/R0;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_f

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_b

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/R0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/R0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v0, v3

    .line 98
    move-object v3, v1

    .line 99
    move-object v1, v8

    .line 100
    goto/16 :goto_a

    .line 101
    .line 102
    :catchall_0
    move-exception v0

    .line 103
    move-object v3, v1

    .line 104
    move-object v1, v8

    .line 105
    goto/16 :goto_d

    .line 106
    .line 107
    :catch_0
    move-exception v0

    .line 108
    move-object v3, v1

    .line 109
    move-object v1, v8

    .line 110
    goto/16 :goto_c

    .line 111
    .line 112
    :cond_4
    iget-object v0, v12, Lx9/R0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/R0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v2, Lx9/d1;

    .line 121
    .line 122
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    move-object v7, v1

    .line 126
    move-object v5, v2

    .line 127
    move-object v1, v8

    .line 128
    move-object v2, v0

    .line 129
    move v0, v6

    .line 130
    goto/16 :goto_6

    .line 131
    .line 132
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 136
    .line 137
    if-eqz p5, :cond_6

    .line 138
    .line 139
    const-string v5, "Cache-Control"

    .line 140
    .line 141
    const-string v9, "no-cache"

    .line 142
    .line 143
    invoke-static {v5, v9}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    goto :goto_2

    .line 148
    :cond_6
    move-object v5, v8

    .line 149
    :goto_2
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 150
    .line 151
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 152
    .line 153
    .line 154
    if-eqz p1, :cond_7

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 157
    .line 158
    .line 159
    move-result-wide v10

    .line 160
    const-wide/16 v16, 0x0

    .line 161
    .line 162
    cmp-long v10, v10, v16

    .line 163
    .line 164
    if-lez v10, :cond_7

    .line 165
    .line 166
    const-string v10, "X-Dsid"

    .line 167
    .line 168
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    invoke-interface {v9, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    :cond_7
    if-eqz v1, :cond_9

    .line 176
    .line 177
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    if-eqz v10, :cond_8

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_8
    const-string v10, "User-Agent"

    .line 185
    .line 186
    invoke-interface {v9, v10, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    :cond_9
    :goto_3
    if-eqz v2, :cond_b

    .line 190
    .line 191
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_a

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_a
    const-string v1, "Authorization"

    .line 199
    .line 200
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    :cond_b
    :goto_4
    if-eqz v5, :cond_e

    .line 204
    .line 205
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    :cond_c
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_e

    .line 218
    .line 219
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    check-cast v2, Ljava/util/Map$Entry;

    .line 224
    .line 225
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    check-cast v5, Ljava/lang/String;

    .line 230
    .line 231
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, Ljava/lang/String;

    .line 236
    .line 237
    if-eqz v2, :cond_c

    .line 238
    .line 239
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 240
    .line 241
    .line 242
    move-result v10

    .line 243
    if-eqz v10, :cond_d

    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_d
    invoke-interface {v9, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_e
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 254
    .line 255
    iput-object v3, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 256
    .line 257
    const-string v1, "GET"

    .line 258
    .line 259
    iput-object v1, v12, Lx9/R0;->b:Ljava/lang/String;

    .line 260
    .line 261
    const-string v2, "GET /v1/me/recent/played"

    .line 262
    .line 263
    iput-object v2, v12, Lx9/R0;->c:Ljava/lang/Object;

    .line 264
    .line 265
    iput v7, v12, Lx9/R0;->f:I

    .line 266
    .line 267
    iget-object v5, v0, Lx9/c1;->a:Ly9/k;

    .line 268
    .line 269
    move-object v7, v8

    .line 270
    const/4 v8, 0x0

    .line 271
    const/4 v11, 0x0

    .line 272
    move v0, v6

    .line 273
    const-string v6, "/v1/me/recent/played"

    .line 274
    .line 275
    move-object v10, v7

    .line 276
    move-object v7, v1

    .line 277
    move-object v1, v10

    .line 278
    move-object/from16 v10, p4

    .line 279
    .line 280
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    if-ne v5, v4, :cond_f

    .line 285
    .line 286
    goto/16 :goto_e

    .line 287
    .line 288
    :cond_f
    move-object/from16 v18, v5

    .line 289
    .line 290
    move-object v5, v3

    .line 291
    move-object/from16 v3, v18

    .line 292
    .line 293
    :goto_6
    check-cast v3, Ljk/D;

    .line 294
    .line 295
    if-eqz v3, :cond_10

    .line 296
    .line 297
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 298
    .line 299
    new-instance v8, Ljava/lang/Integer;

    .line 300
    .line 301
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 302
    .line 303
    .line 304
    goto :goto_9

    .line 305
    :goto_7
    move-object v2, v7

    .line 306
    goto :goto_d

    .line 307
    :goto_8
    move-object v2, v7

    .line 308
    goto :goto_c

    .line 309
    :cond_10
    move-object v8, v1

    .line 310
    :goto_9
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v6, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v9, Lx9/Q0;

    .line 315
    .line 316
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/Q0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v5, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v7, v12, Lx9/R0;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v3, v12, Lx9/R0;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v0, v12, Lx9/R0;->f:I

    .line 326
    .line 327
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 331
    if-ne v0, v4, :cond_11

    .line 332
    .line 333
    goto/16 :goto_e

    .line 334
    .line 335
    :cond_11
    move-object v2, v7

    .line 336
    :goto_a
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_13

    .line 341
    .line 342
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    if-ne v2, v6, :cond_13

    .line 351
    .line 352
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    .line 354
    .line 355
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 356
    .line 357
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 358
    .line 359
    sget-object v2, LXj/b;->b:LXj/b;

    .line 360
    .line 361
    new-instance v5, Lx9/e1;

    .line 362
    .line 363
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 364
    .line 365
    .line 366
    iput-object v0, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 367
    .line 368
    iput-object v1, v12, Lx9/R0;->b:Ljava/lang/String;

    .line 369
    .line 370
    iput-object v1, v12, Lx9/R0;->c:Ljava/lang/Object;

    .line 371
    .line 372
    iput v15, v12, Lx9/R0;->f:I

    .line 373
    .line 374
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    if-ne v3, v4, :cond_12

    .line 379
    .line 380
    goto :goto_e

    .line 381
    :cond_12
    :goto_b
    check-cast v3, Lkotlin/Unit;

    .line 382
    .line 383
    return-object v0

    .line 384
    :cond_13
    if-eqz v3, :cond_14

    .line 385
    .line 386
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 387
    .line 388
    .line 389
    :cond_14
    return-object v0

    .line 390
    :catchall_1
    move-exception v0

    .line 391
    goto :goto_7

    .line 392
    :catch_1
    move-exception v0

    .line 393
    goto :goto_8

    .line 394
    :goto_c
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 398
    .line 399
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 403
    :catchall_2
    move-exception v0

    .line 404
    :goto_d
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    if-eqz v2, :cond_16

    .line 409
    .line 410
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    if-ne v2, v6, :cond_16

    .line 419
    .line 420
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 421
    .line 422
    .line 423
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 424
    .line 425
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 426
    .line 427
    sget-object v2, LXj/b;->b:LXj/b;

    .line 428
    .line 429
    new-instance v5, Lx9/e1;

    .line 430
    .line 431
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 432
    .line 433
    .line 434
    iput-object v0, v12, Lx9/R0;->a:Ljava/lang/Object;

    .line 435
    .line 436
    iput-object v1, v12, Lx9/R0;->b:Ljava/lang/String;

    .line 437
    .line 438
    iput-object v1, v12, Lx9/R0;->c:Ljava/lang/Object;

    .line 439
    .line 440
    iput v14, v12, Lx9/R0;->f:I

    .line 441
    .line 442
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    if-ne v3, v4, :cond_15

    .line 447
    .line 448
    :goto_e
    return-object v4

    .line 449
    :cond_15
    :goto_f
    check-cast v3, Lkotlin/Unit;

    .line 450
    .line 451
    goto :goto_10

    .line 452
    :cond_16
    if-eqz v3, :cond_17

    .line 453
    .line 454
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 455
    .line 456
    .line 457
    :cond_17
    :goto_10
    throw v0
.end method

.method public final b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    instance-of v4, v3, Lx9/X0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/X0;

    .line 15
    .line 16
    iget v5, v4, Lx9/X0;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/X0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/X0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/X0;-><init>(Lx9/c1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/X0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/X0;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/X0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/X0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v0, v3

    .line 98
    move-object v3, v1

    .line 99
    move-object v1, v8

    .line 100
    goto/16 :goto_8

    .line 101
    .line 102
    :catchall_0
    move-exception v0

    .line 103
    move-object v3, v1

    .line 104
    move-object v1, v8

    .line 105
    goto/16 :goto_b

    .line 106
    .line 107
    :catch_0
    move-exception v0

    .line 108
    move-object v3, v1

    .line 109
    move-object v1, v8

    .line 110
    goto/16 :goto_a

    .line 111
    .line 112
    :cond_4
    iget-object v0, v12, Lx9/X0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/X0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v2, Lx9/d1;

    .line 121
    .line 122
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    move-object v7, v1

    .line 126
    move-object v5, v2

    .line 127
    move-object v1, v8

    .line 128
    move-object v2, v0

    .line 129
    move v0, v6

    .line 130
    goto/16 :goto_4

    .line 131
    .line 132
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 136
    .line 137
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 138
    .line 139
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 140
    .line 141
    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 145
    .line 146
    .line 147
    move-result-wide v10

    .line 148
    const-wide/16 v16, 0x0

    .line 149
    .line 150
    cmp-long v5, v10, v16

    .line 151
    .line 152
    if-lez v5, :cond_6

    .line 153
    .line 154
    const-string v5, "X-Dsid"

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    :cond_6
    if-eqz v1, :cond_8

    .line 164
    .line 165
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_7

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_7
    const-string v5, "User-Agent"

    .line 173
    .line 174
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 178
    .line 179
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_9

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_9
    const-string v1, "Authorization"

    .line 187
    .line 188
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    iput-object v3, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/X0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/recommendations/modules"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/X0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/X0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/c1;->a:Ly9/k;

    .line 207
    .line 208
    move-object v7, v8

    .line 209
    const/4 v8, 0x0

    .line 210
    const/4 v11, 0x0

    .line 211
    move v0, v6

    .line 212
    const-string v6, "/v1/me/recommendations/modules"

    .line 213
    .line 214
    move-object v10, v7

    .line 215
    move-object v7, v1

    .line 216
    move-object v1, v10

    .line 217
    move-object/from16 v10, p4

    .line 218
    .line 219
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    if-ne v5, v4, :cond_b

    .line 224
    .line 225
    goto/16 :goto_c

    .line 226
    .line 227
    :cond_b
    move-object/from16 v18, v5

    .line 228
    .line 229
    move-object v5, v3

    .line 230
    move-object/from16 v3, v18

    .line 231
    .line 232
    :goto_4
    check-cast v3, Ljk/D;

    .line 233
    .line 234
    if-eqz v3, :cond_c

    .line 235
    .line 236
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 237
    .line 238
    new-instance v8, Ljava/lang/Integer;

    .line 239
    .line 240
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 241
    .line 242
    .line 243
    goto :goto_7

    .line 244
    :goto_5
    move-object v2, v7

    .line 245
    goto :goto_b

    .line 246
    :goto_6
    move-object v2, v7

    .line 247
    goto :goto_a

    .line 248
    :cond_c
    move-object v8, v1

    .line 249
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 250
    .line 251
    sget-object v6, LXj/b;->b:LXj/b;

    .line 252
    .line 253
    new-instance v9, Lx9/W0;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/W0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/X0;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/X0;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/X0;->f:I

    .line 265
    .line 266
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 270
    if-ne v0, v4, :cond_d

    .line 271
    .line 272
    goto/16 :goto_c

    .line 273
    .line 274
    :cond_d
    move-object v2, v7

    .line 275
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-eqz v2, :cond_f

    .line 280
    .line 281
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    if-ne v2, v6, :cond_f

    .line 290
    .line 291
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 295
    .line 296
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 297
    .line 298
    sget-object v2, LXj/b;->b:LXj/b;

    .line 299
    .line 300
    new-instance v5, Lx9/e1;

    .line 301
    .line 302
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 303
    .line 304
    .line 305
    iput-object v0, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/X0;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/X0;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/X0;->f:I

    .line 312
    .line 313
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    if-ne v3, v4, :cond_e

    .line 318
    .line 319
    goto :goto_c

    .line 320
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 321
    .line 322
    return-object v0

    .line 323
    :cond_f
    if-eqz v3, :cond_10

    .line 324
    .line 325
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 326
    .line 327
    .line 328
    :cond_10
    return-object v0

    .line 329
    :catchall_1
    move-exception v0

    .line 330
    goto :goto_5

    .line 331
    :catch_1
    move-exception v0

    .line 332
    goto :goto_6

    .line 333
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    .line 335
    .line 336
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 337
    .line 338
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 342
    :catchall_2
    move-exception v0

    .line 343
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    if-eqz v2, :cond_12

    .line 348
    .line 349
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    if-ne v2, v6, :cond_12

    .line 358
    .line 359
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    .line 361
    .line 362
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 363
    .line 364
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 365
    .line 366
    sget-object v2, LXj/b;->b:LXj/b;

    .line 367
    .line 368
    new-instance v5, Lx9/e1;

    .line 369
    .line 370
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 371
    .line 372
    .line 373
    iput-object v0, v12, Lx9/X0;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/X0;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/X0;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/X0;->f:I

    .line 380
    .line 381
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    if-ne v3, v4, :cond_11

    .line 386
    .line 387
    :goto_c
    return-object v4

    .line 388
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 389
    .line 390
    goto :goto_e

    .line 391
    :cond_12
    if-eqz v3, :cond_13

    .line 392
    .line 393
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 394
    .line 395
    .line 396
    :cond_13
    :goto_e
    throw v0
.end method

.method public final c(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Ljk/B;Lgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/T0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/T0;

    .line 15
    .line 16
    iget v5, v4, Lx9/T0;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/T0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/T0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/T0;-><init>(Lx9/c1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/T0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/T0;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/T0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/T0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v0, v3

    .line 98
    move-object v3, v1

    .line 99
    move-object v1, v8

    .line 100
    goto/16 :goto_8

    .line 101
    .line 102
    :catchall_0
    move-exception v0

    .line 103
    move-object v3, v1

    .line 104
    move-object v1, v8

    .line 105
    goto/16 :goto_b

    .line 106
    .line 107
    :catch_0
    move-exception v0

    .line 108
    move-object v3, v1

    .line 109
    move-object v1, v8

    .line 110
    goto/16 :goto_a

    .line 111
    .line 112
    :cond_4
    iget-object v0, v12, Lx9/T0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/T0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v2, Lx9/d1;

    .line 121
    .line 122
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    move-object v7, v1

    .line 126
    move-object v5, v2

    .line 127
    move-object v1, v8

    .line 128
    move-object v2, v0

    .line 129
    move v0, v6

    .line 130
    goto/16 :goto_4

    .line 131
    .line 132
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 136
    .line 137
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 138
    .line 139
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 140
    .line 141
    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 145
    .line 146
    .line 147
    move-result-wide v10

    .line 148
    const-wide/16 v16, 0x0

    .line 149
    .line 150
    cmp-long v5, v10, v16

    .line 151
    .line 152
    if-lez v5, :cond_6

    .line 153
    .line 154
    const-string v5, "X-Dsid"

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    :cond_6
    if-eqz v1, :cond_8

    .line 164
    .line 165
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_7

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_7
    const-string v5, "User-Agent"

    .line 173
    .line 174
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 178
    .line 179
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_9

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_9
    const-string v1, "Authorization"

    .line 187
    .line 188
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    iput-object v3, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "POST"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/T0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "POST /v1/me/recommendations/suggested"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/T0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/T0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/c1;->a:Ly9/k;

    .line 207
    .line 208
    move v0, v6

    .line 209
    const-string v6, "/v1/me/recommendations/suggested"

    .line 210
    .line 211
    move-object v7, v8

    .line 212
    const/4 v8, 0x0

    .line 213
    move-object v10, v7

    .line 214
    move-object v7, v1

    .line 215
    move-object v1, v10

    .line 216
    move-object/from16 v10, p4

    .line 217
    .line 218
    move-object/from16 v11, p5

    .line 219
    .line 220
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    if-ne v5, v4, :cond_b

    .line 225
    .line 226
    goto/16 :goto_c

    .line 227
    .line 228
    :cond_b
    move-object/from16 v18, v5

    .line 229
    .line 230
    move-object v5, v3

    .line 231
    move-object/from16 v3, v18

    .line 232
    .line 233
    :goto_4
    check-cast v3, Ljk/D;

    .line 234
    .line 235
    if-eqz v3, :cond_c

    .line 236
    .line 237
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 238
    .line 239
    new-instance v8, Ljava/lang/Integer;

    .line 240
    .line 241
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 242
    .line 243
    .line 244
    goto :goto_7

    .line 245
    :goto_5
    move-object v2, v7

    .line 246
    goto :goto_b

    .line 247
    :goto_6
    move-object v2, v7

    .line 248
    goto :goto_a

    .line 249
    :cond_c
    move-object v8, v1

    .line 250
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 251
    .line 252
    sget-object v6, LXj/b;->b:LXj/b;

    .line 253
    .line 254
    new-instance v9, Lx9/S0;

    .line 255
    .line 256
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/S0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 257
    .line 258
    .line 259
    iput-object v5, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 260
    .line 261
    iput-object v7, v12, Lx9/T0;->b:Ljava/lang/String;

    .line 262
    .line 263
    iput-object v3, v12, Lx9/T0;->c:Ljava/lang/Object;

    .line 264
    .line 265
    iput v0, v12, Lx9/T0;->f:I

    .line 266
    .line 267
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 271
    if-ne v0, v4, :cond_d

    .line 272
    .line 273
    goto/16 :goto_c

    .line 274
    .line 275
    :cond_d
    move-object v2, v7

    .line 276
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    if-eqz v2, :cond_f

    .line 281
    .line 282
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    if-ne v2, v6, :cond_f

    .line 291
    .line 292
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 296
    .line 297
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 298
    .line 299
    sget-object v2, LXj/b;->b:LXj/b;

    .line 300
    .line 301
    new-instance v5, Lx9/e1;

    .line 302
    .line 303
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 304
    .line 305
    .line 306
    iput-object v0, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v1, v12, Lx9/T0;->b:Ljava/lang/String;

    .line 309
    .line 310
    iput-object v1, v12, Lx9/T0;->c:Ljava/lang/Object;

    .line 311
    .line 312
    iput v15, v12, Lx9/T0;->f:I

    .line 313
    .line 314
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    if-ne v3, v4, :cond_e

    .line 319
    .line 320
    goto :goto_c

    .line 321
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 322
    .line 323
    return-object v0

    .line 324
    :cond_f
    if-eqz v3, :cond_10

    .line 325
    .line 326
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 327
    .line 328
    .line 329
    :cond_10
    return-object v0

    .line 330
    :catchall_1
    move-exception v0

    .line 331
    goto :goto_5

    .line 332
    :catch_1
    move-exception v0

    .line 333
    goto :goto_6

    .line 334
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 338
    .line 339
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 343
    :catchall_2
    move-exception v0

    .line 344
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    if-eqz v2, :cond_12

    .line 349
    .line 350
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    if-ne v2, v6, :cond_12

    .line 359
    .line 360
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    .line 362
    .line 363
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 364
    .line 365
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 366
    .line 367
    sget-object v2, LXj/b;->b:LXj/b;

    .line 368
    .line 369
    new-instance v5, Lx9/e1;

    .line 370
    .line 371
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 372
    .line 373
    .line 374
    iput-object v0, v12, Lx9/T0;->a:Ljava/lang/Object;

    .line 375
    .line 376
    iput-object v1, v12, Lx9/T0;->b:Ljava/lang/String;

    .line 377
    .line 378
    iput-object v1, v12, Lx9/T0;->c:Ljava/lang/Object;

    .line 379
    .line 380
    iput v14, v12, Lx9/T0;->f:I

    .line 381
    .line 382
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    if-ne v3, v4, :cond_11

    .line 387
    .line 388
    :goto_c
    return-object v4

    .line 389
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 390
    .line 391
    goto :goto_e

    .line 392
    :cond_12
    if-eqz v3, :cond_13

    .line 393
    .line 394
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 395
    .line 396
    .line 397
    :cond_13
    :goto_e
    throw v0
.end method

.method public final d(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/Z0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/Z0;

    .line 15
    .line 16
    iget v5, v4, Lx9/Z0;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/Z0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/Z0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/Z0;-><init>(Lx9/c1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/Z0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/Z0;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/Z0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/Z0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v7, v2

    .line 98
    move-object v2, v8

    .line 99
    goto/16 :goto_8

    .line 100
    .line 101
    :catchall_0
    move-exception v0

    .line 102
    move-object v7, v2

    .line 103
    move-object v2, v8

    .line 104
    goto/16 :goto_b

    .line 105
    .line 106
    :catch_0
    move-exception v0

    .line 107
    move-object v7, v2

    .line 108
    move-object v2, v8

    .line 109
    goto/16 :goto_a

    .line 110
    .line 111
    :cond_4
    iget-object v0, v12, Lx9/Z0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/Z0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v2, Lx9/d1;

    .line 120
    .line 121
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object v7, v1

    .line 125
    move-object v5, v2

    .line 126
    move-object v2, v8

    .line 127
    move-object v1, v0

    .line 128
    move v0, v6

    .line 129
    goto/16 :goto_4

    .line 130
    .line 131
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 135
    .line 136
    const-string v5, "/v1/me/recommendations/"

    .line 137
    .line 138
    const-string v9, "/view/see-all"

    .line 139
    .line 140
    move-object/from16 v10, p4

    .line 141
    .line 142
    invoke-static {v5, v10, v9}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    const-string v9, "GET "

    .line 147
    .line 148
    invoke-static {v9, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 153
    .line 154
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    if-eqz p1, :cond_6

    .line 158
    .line 159
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 160
    .line 161
    .line 162
    move-result-wide v16

    .line 163
    const-wide/16 v18, 0x0

    .line 164
    .line 165
    cmp-long v11, v16, v18

    .line 166
    .line 167
    if-lez v11, :cond_6

    .line 168
    .line 169
    const-string v11, "X-Dsid"

    .line 170
    .line 171
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-interface {v10, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    :cond_6
    if-eqz v1, :cond_8

    .line 179
    .line 180
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    if-eqz v6, :cond_7

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_7
    const-string v6, "User-Agent"

    .line 188
    .line 189
    invoke-interface {v10, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 193
    .line 194
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-eqz v1, :cond_9

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_9
    const-string v1, "Authorization"

    .line 202
    .line 203
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    iput-object v3, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/Z0;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/Z0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/Z0;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/c1;->a:Ly9/k;

    .line 220
    .line 221
    move-object v2, v8

    .line 222
    const/4 v8, 0x0

    .line 223
    const/4 v11, 0x0

    .line 224
    move-object v7, v1

    .line 225
    move-object v6, v5

    .line 226
    move-object v1, v9

    .line 227
    move-object v9, v10

    .line 228
    move-object/from16 v10, p5

    .line 229
    .line 230
    move-object v5, v0

    .line 231
    const/4 v0, 0x2

    .line 232
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    if-ne v5, v4, :cond_b

    .line 237
    .line 238
    goto/16 :goto_c

    .line 239
    .line 240
    :cond_b
    move-object/from16 v20, v5

    .line 241
    .line 242
    move-object v5, v3

    .line 243
    move-object/from16 v3, v20

    .line 244
    .line 245
    :goto_4
    check-cast v3, Ljk/D;

    .line 246
    .line 247
    if-eqz v3, :cond_c

    .line 248
    .line 249
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 250
    .line 251
    new-instance v8, Ljava/lang/Integer;

    .line 252
    .line 253
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 254
    .line 255
    .line 256
    goto :goto_7

    .line 257
    :goto_5
    move-object v1, v3

    .line 258
    goto/16 :goto_b

    .line 259
    .line 260
    :goto_6
    move-object v1, v3

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v2

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/Y0;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/Y0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/Z0;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/Z0;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/Z0;->f:I

    .line 279
    .line 280
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 284
    if-ne v0, v4, :cond_d

    .line 285
    .line 286
    goto/16 :goto_c

    .line 287
    .line 288
    :cond_d
    move-object v1, v3

    .line 289
    move-object v3, v0

    .line 290
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-eqz v0, :cond_f

    .line 295
    .line 296
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    if-ne v0, v6, :cond_f

    .line 305
    .line 306
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 310
    .line 311
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 312
    .line 313
    sget-object v0, LXj/b;->b:LXj/b;

    .line 314
    .line 315
    new-instance v5, Lx9/e1;

    .line 316
    .line 317
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 318
    .line 319
    .line 320
    iput-object v3, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/Z0;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/Z0;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/Z0;->f:I

    .line 327
    .line 328
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-ne v0, v4, :cond_e

    .line 333
    .line 334
    goto :goto_c

    .line 335
    :cond_e
    move-object/from16 v20, v3

    .line 336
    .line 337
    move-object v3, v0

    .line 338
    move-object/from16 v0, v20

    .line 339
    .line 340
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 341
    .line 342
    return-object v0

    .line 343
    :cond_f
    if-eqz v1, :cond_10

    .line 344
    .line 345
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 346
    .line 347
    .line 348
    :cond_10
    return-object v3

    .line 349
    :catchall_1
    move-exception v0

    .line 350
    goto :goto_5

    .line 351
    :catch_1
    move-exception v0

    .line 352
    goto :goto_6

    .line 353
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 354
    .line 355
    .line 356
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 357
    .line 358
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 362
    :catchall_2
    move-exception v0

    .line 363
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    if-eqz v3, :cond_12

    .line 368
    .line 369
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    if-ne v3, v6, :cond_12

    .line 378
    .line 379
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 383
    .line 384
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 385
    .line 386
    sget-object v3, LXj/b;->b:LXj/b;

    .line 387
    .line 388
    new-instance v5, Lx9/e1;

    .line 389
    .line 390
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 391
    .line 392
    .line 393
    iput-object v0, v12, Lx9/Z0;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/Z0;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/Z0;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/Z0;->f:I

    .line 400
    .line 401
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v3

    .line 405
    if-ne v3, v4, :cond_11

    .line 406
    .line 407
    :goto_c
    return-object v4

    .line 408
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 409
    .line 410
    goto :goto_e

    .line 411
    :cond_12
    if-eqz v1, :cond_13

    .line 412
    .line 413
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 414
    .line 415
    .line 416
    :cond_13
    :goto_e
    throw v0
.end method

.method public final e(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/b1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/b1;

    .line 15
    .line 16
    iget v5, v4, Lx9/b1;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/b1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/b1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/b1;-><init>(Lx9/c1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/b1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/b1;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/b1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/b1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v7, v2

    .line 98
    move-object v2, v8

    .line 99
    goto/16 :goto_8

    .line 100
    .line 101
    :catchall_0
    move-exception v0

    .line 102
    move-object v7, v2

    .line 103
    move-object v2, v8

    .line 104
    goto/16 :goto_b

    .line 105
    .line 106
    :catch_0
    move-exception v0

    .line 107
    move-object v7, v2

    .line 108
    move-object v2, v8

    .line 109
    goto/16 :goto_a

    .line 110
    .line 111
    :cond_4
    iget-object v0, v12, Lx9/b1;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/b1;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v2, Lx9/d1;

    .line 120
    .line 121
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object v7, v1

    .line 125
    move-object v5, v2

    .line 126
    move-object v2, v8

    .line 127
    move-object v1, v0

    .line 128
    move v0, v6

    .line 129
    goto/16 :goto_4

    .line 130
    .line 131
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 135
    .line 136
    const-string v5, "/v1/me/recommendations/"

    .line 137
    .line 138
    move-object/from16 v9, p4

    .line 139
    .line 140
    invoke-static {v5, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    const-string v9, "GET "

    .line 145
    .line 146
    invoke-static {v9, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 151
    .line 152
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 153
    .line 154
    .line 155
    if-eqz p1, :cond_6

    .line 156
    .line 157
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 158
    .line 159
    .line 160
    move-result-wide v16

    .line 161
    const-wide/16 v18, 0x0

    .line 162
    .line 163
    cmp-long v11, v16, v18

    .line 164
    .line 165
    if-lez v11, :cond_6

    .line 166
    .line 167
    const-string v11, "X-Dsid"

    .line 168
    .line 169
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-interface {v10, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    :cond_6
    if-eqz v1, :cond_8

    .line 177
    .line 178
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    if-eqz v6, :cond_7

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_7
    const-string v6, "User-Agent"

    .line 186
    .line 187
    invoke-interface {v10, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 191
    .line 192
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_9

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_9
    const-string v1, "Authorization"

    .line 200
    .line 201
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    iput-object v3, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const-string v1, "GET"

    .line 210
    .line 211
    iput-object v1, v12, Lx9/b1;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v9, v12, Lx9/b1;->c:Ljava/lang/Object;

    .line 214
    .line 215
    iput v7, v12, Lx9/b1;->f:I

    .line 216
    .line 217
    iget-object v0, v0, Lx9/c1;->a:Ly9/k;

    .line 218
    .line 219
    move-object v2, v8

    .line 220
    const/4 v8, 0x0

    .line 221
    const/4 v11, 0x0

    .line 222
    move-object v7, v1

    .line 223
    move-object v6, v5

    .line 224
    move-object v1, v9

    .line 225
    move-object v9, v10

    .line 226
    move-object/from16 v10, p5

    .line 227
    .line 228
    move-object v5, v0

    .line 229
    const/4 v0, 0x2

    .line 230
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    if-ne v5, v4, :cond_b

    .line 235
    .line 236
    goto/16 :goto_c

    .line 237
    .line 238
    :cond_b
    move-object/from16 v20, v5

    .line 239
    .line 240
    move-object v5, v3

    .line 241
    move-object/from16 v3, v20

    .line 242
    .line 243
    :goto_4
    check-cast v3, Ljk/D;

    .line 244
    .line 245
    if-eqz v3, :cond_c

    .line 246
    .line 247
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 248
    .line 249
    new-instance v8, Ljava/lang/Integer;

    .line 250
    .line 251
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 252
    .line 253
    .line 254
    goto :goto_7

    .line 255
    :goto_5
    move-object v1, v3

    .line 256
    goto/16 :goto_b

    .line 257
    .line 258
    :goto_6
    move-object v1, v3

    .line 259
    goto :goto_a

    .line 260
    :cond_c
    move-object v8, v2

    .line 261
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 262
    .line 263
    sget-object v6, LXj/b;->b:LXj/b;

    .line 264
    .line 265
    new-instance v9, Lx9/a1;

    .line 266
    .line 267
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/a1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 268
    .line 269
    .line 270
    iput-object v5, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object v7, v12, Lx9/b1;->b:Ljava/lang/String;

    .line 273
    .line 274
    iput-object v3, v12, Lx9/b1;->c:Ljava/lang/Object;

    .line 275
    .line 276
    iput v0, v12, Lx9/b1;->f:I

    .line 277
    .line 278
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 282
    if-ne v0, v4, :cond_d

    .line 283
    .line 284
    goto/16 :goto_c

    .line 285
    .line 286
    :cond_d
    move-object v1, v3

    .line 287
    move-object v3, v0

    .line 288
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_f

    .line 293
    .line 294
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    if-ne v0, v6, :cond_f

    .line 303
    .line 304
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 308
    .line 309
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 310
    .line 311
    sget-object v0, LXj/b;->b:LXj/b;

    .line 312
    .line 313
    new-instance v5, Lx9/e1;

    .line 314
    .line 315
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 316
    .line 317
    .line 318
    iput-object v3, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v2, v12, Lx9/b1;->b:Ljava/lang/String;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/b1;->c:Ljava/lang/Object;

    .line 323
    .line 324
    iput v15, v12, Lx9/b1;->f:I

    .line 325
    .line 326
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    if-ne v0, v4, :cond_e

    .line 331
    .line 332
    goto :goto_c

    .line 333
    :cond_e
    move-object/from16 v20, v3

    .line 334
    .line 335
    move-object v3, v0

    .line 336
    move-object/from16 v0, v20

    .line 337
    .line 338
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 339
    .line 340
    return-object v0

    .line 341
    :cond_f
    if-eqz v1, :cond_10

    .line 342
    .line 343
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 344
    .line 345
    .line 346
    :cond_10
    return-object v3

    .line 347
    :catchall_1
    move-exception v0

    .line 348
    goto :goto_5

    .line 349
    :catch_1
    move-exception v0

    .line 350
    goto :goto_6

    .line 351
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 352
    .line 353
    .line 354
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 355
    .line 356
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 360
    :catchall_2
    move-exception v0

    .line 361
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-eqz v3, :cond_12

    .line 366
    .line 367
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    if-ne v3, v6, :cond_12

    .line 376
    .line 377
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 378
    .line 379
    .line 380
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 381
    .line 382
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 383
    .line 384
    sget-object v3, LXj/b;->b:LXj/b;

    .line 385
    .line 386
    new-instance v5, Lx9/e1;

    .line 387
    .line 388
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 389
    .line 390
    .line 391
    iput-object v0, v12, Lx9/b1;->a:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v2, v12, Lx9/b1;->b:Ljava/lang/String;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/b1;->c:Ljava/lang/Object;

    .line 396
    .line 397
    iput v14, v12, Lx9/b1;->f:I

    .line 398
    .line 399
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    if-ne v3, v4, :cond_11

    .line 404
    .line 405
    :goto_c
    return-object v4

    .line 406
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 407
    .line 408
    goto :goto_e

    .line 409
    :cond_12
    if-eqz v1, :cond_13

    .line 410
    .line 411
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 412
    .line 413
    .line 414
    :cond_13
    :goto_e
    throw v0
.end method

.method public final f(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    instance-of v4, v3, Lx9/V0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/V0;

    .line 15
    .line 16
    iget v5, v4, Lx9/V0;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/V0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/V0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/V0;-><init>(Lx9/c1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/V0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/V0;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/V0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/V0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v0, v3

    .line 98
    move-object v3, v1

    .line 99
    move-object v1, v8

    .line 100
    goto/16 :goto_8

    .line 101
    .line 102
    :catchall_0
    move-exception v0

    .line 103
    move-object v3, v1

    .line 104
    move-object v1, v8

    .line 105
    goto/16 :goto_b

    .line 106
    .line 107
    :catch_0
    move-exception v0

    .line 108
    move-object v3, v1

    .line 109
    move-object v1, v8

    .line 110
    goto/16 :goto_a

    .line 111
    .line 112
    :cond_4
    iget-object v0, v12, Lx9/V0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/V0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v2, Lx9/d1;

    .line 121
    .line 122
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    move-object v7, v1

    .line 126
    move-object v5, v2

    .line 127
    move-object v1, v8

    .line 128
    move-object v2, v0

    .line 129
    move v0, v6

    .line 130
    goto/16 :goto_4

    .line 131
    .line 132
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 136
    .line 137
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 138
    .line 139
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 140
    .line 141
    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 145
    .line 146
    .line 147
    move-result-wide v10

    .line 148
    const-wide/16 v16, 0x0

    .line 149
    .line 150
    cmp-long v5, v10, v16

    .line 151
    .line 152
    if-lez v5, :cond_6

    .line 153
    .line 154
    const-string v5, "X-Dsid"

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    :cond_6
    if-eqz v1, :cond_8

    .line 164
    .line 165
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_7

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_7
    const-string v5, "User-Agent"

    .line 173
    .line 174
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 178
    .line 179
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_9

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_9
    const-string v1, "Authorization"

    .line 187
    .line 188
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    iput-object v3, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/V0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/recommendations"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/V0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/V0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/c1;->a:Ly9/k;

    .line 207
    .line 208
    move-object v7, v8

    .line 209
    const/4 v8, 0x0

    .line 210
    const/4 v11, 0x0

    .line 211
    move v0, v6

    .line 212
    const-string v6, "/v1/me/recommendations"

    .line 213
    .line 214
    move-object v10, v7

    .line 215
    move-object v7, v1

    .line 216
    move-object v1, v10

    .line 217
    move-object/from16 v10, p4

    .line 218
    .line 219
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    if-ne v5, v4, :cond_b

    .line 224
    .line 225
    goto/16 :goto_c

    .line 226
    .line 227
    :cond_b
    move-object/from16 v18, v5

    .line 228
    .line 229
    move-object v5, v3

    .line 230
    move-object/from16 v3, v18

    .line 231
    .line 232
    :goto_4
    check-cast v3, Ljk/D;

    .line 233
    .line 234
    if-eqz v3, :cond_c

    .line 235
    .line 236
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 237
    .line 238
    new-instance v8, Ljava/lang/Integer;

    .line 239
    .line 240
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 241
    .line 242
    .line 243
    goto :goto_7

    .line 244
    :goto_5
    move-object v2, v7

    .line 245
    goto :goto_b

    .line 246
    :goto_6
    move-object v2, v7

    .line 247
    goto :goto_a

    .line 248
    :cond_c
    move-object v8, v1

    .line 249
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 250
    .line 251
    sget-object v6, LXj/b;->b:LXj/b;

    .line 252
    .line 253
    new-instance v9, Lx9/U0;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/U0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/V0;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/V0;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/V0;->f:I

    .line 265
    .line 266
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 270
    if-ne v0, v4, :cond_d

    .line 271
    .line 272
    goto/16 :goto_c

    .line 273
    .line 274
    :cond_d
    move-object v2, v7

    .line 275
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-eqz v2, :cond_f

    .line 280
    .line 281
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    if-ne v2, v6, :cond_f

    .line 290
    .line 291
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 295
    .line 296
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 297
    .line 298
    sget-object v2, LXj/b;->b:LXj/b;

    .line 299
    .line 300
    new-instance v5, Lx9/e1;

    .line 301
    .line 302
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 303
    .line 304
    .line 305
    iput-object v0, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/V0;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/V0;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/V0;->f:I

    .line 312
    .line 313
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    if-ne v3, v4, :cond_e

    .line 318
    .line 319
    goto :goto_c

    .line 320
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 321
    .line 322
    return-object v0

    .line 323
    :cond_f
    if-eqz v3, :cond_10

    .line 324
    .line 325
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 326
    .line 327
    .line 328
    :cond_10
    return-object v0

    .line 329
    :catchall_1
    move-exception v0

    .line 330
    goto :goto_5

    .line 331
    :catch_1
    move-exception v0

    .line 332
    goto :goto_6

    .line 333
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    .line 335
    .line 336
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 337
    .line 338
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 342
    :catchall_2
    move-exception v0

    .line 343
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    if-eqz v2, :cond_12

    .line 348
    .line 349
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    if-ne v2, v6, :cond_12

    .line 358
    .line 359
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    .line 361
    .line 362
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 363
    .line 364
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 365
    .line 366
    sget-object v2, LXj/b;->b:LXj/b;

    .line 367
    .line 368
    new-instance v5, Lx9/e1;

    .line 369
    .line 370
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 371
    .line 372
    .line 373
    iput-object v0, v12, Lx9/V0;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/V0;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/V0;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/V0;->f:I

    .line 380
    .line 381
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    if-ne v3, v4, :cond_11

    .line 386
    .line 387
    :goto_c
    return-object v4

    .line 388
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 389
    .line 390
    goto :goto_e

    .line 391
    :cond_12
    if-eqz v3, :cond_13

    .line 392
    .line 393
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 394
    .line 395
    .line 396
    :cond_13
    :goto_e
    throw v0
.end method
