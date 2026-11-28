.class public final Lx9/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/h;


# instance fields
.field public a:Ly9/k;


# virtual methods
.method public final a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p7

    .line 8
    .line 9
    instance-of v4, v3, Lx9/u;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/u;

    .line 15
    .line 16
    iget v5, v4, Lx9/u;->f:I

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
    iput v5, v4, Lx9/u;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/u;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/u;-><init>(Lx9/D;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/u;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/u;->f:I

    .line 38
    .line 39
    const-string v7, "POST"

    .line 40
    .line 41
    const/4 v8, 0x4

    .line 42
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x2

    .line 44
    const/4 v11, 0x1

    .line 45
    const/4 v12, 0x0

    .line 46
    if-eqz v6, :cond_5

    .line 47
    .line 48
    if-eq v6, v11, :cond_4

    .line 49
    .line 50
    if-eq v6, v10, :cond_3

    .line 51
    .line 52
    if-eq v6, v9, :cond_2

    .line 53
    .line 54
    if-eq v6, v8, :cond_1

    .line 55
    .line 56
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_1
    iget-object v0, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Ljava/lang/Throwable;

    .line 67
    .line 68
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_b

    .line 72
    .line 73
    :cond_2
    iget-object v0, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_3
    iget-object v0, v4, Lx9/u;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/u;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v6, v0

    .line 90
    check-cast v6, Lx9/d1;

    .line 91
    .line 92
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :catchall_0
    move-exception v0

    .line 98
    goto/16 :goto_9

    .line 99
    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto/16 :goto_8

    .line 102
    .line 103
    :cond_4
    iget-object v0, v4, Lx9/u;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/u;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Lx9/d1;

    .line 112
    .line 113
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    move-object v6, v2

    .line 117
    move-object v2, v1

    .line 118
    goto/16 :goto_4

    .line 119
    .line 120
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-static/range {p6 .. p6}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    move-object/from16 v6, p5

    .line 128
    .line 129
    check-cast v6, Ljava/lang/Iterable;

    .line 130
    .line 131
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    if-eqz v13, :cond_6

    .line 140
    .line 141
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v13

    .line 145
    check-cast v13, Ljava/lang/String;

    .line 146
    .line 147
    const-string v14, "ids"

    .line 148
    .line 149
    invoke-interface {v3, v14, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_6
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 154
    .line 155
    const-string v13, "/v1/editorial/"

    .line 156
    .line 157
    const-string v14, "/editorial-items"

    .line 158
    .line 159
    move-object/from16 v15, p4

    .line 160
    .line 161
    invoke-static {v13, v15, v14}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    const-string v14, "GET "

    .line 166
    .line 167
    invoke-static {v14, v13}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v14

    .line 171
    new-instance v15, Ljava/util/LinkedHashMap;

    .line 172
    .line 173
    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    .line 174
    .line 175
    .line 176
    if-eqz p1, :cond_7

    .line 177
    .line 178
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 179
    .line 180
    .line 181
    move-result-wide v16

    .line 182
    const-wide/16 v18, 0x0

    .line 183
    .line 184
    cmp-long v16, v16, v18

    .line 185
    .line 186
    if-lez v16, :cond_7

    .line 187
    .line 188
    const-string v8, "X-Dsid"

    .line 189
    .line 190
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    invoke-interface {v15, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    :cond_7
    if-eqz v1, :cond_9

    .line 198
    .line 199
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 200
    .line 201
    .line 202
    move-result v8

    .line 203
    if-eqz v8, :cond_8

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_8
    const-string v8, "User-Agent"

    .line 207
    .line 208
    invoke-interface {v15, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    :cond_9
    :goto_2
    if-eqz v2, :cond_b

    .line 212
    .line 213
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    if-eqz v1, :cond_a

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_a
    const-string v1, "Authorization"

    .line 221
    .line 222
    invoke-interface {v15, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    :cond_b
    :goto_3
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    iput-object v6, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 229
    .line 230
    const-string v1, "GET"

    .line 231
    .line 232
    iput-object v1, v4, Lx9/u;->b:Ljava/lang/String;

    .line 233
    .line 234
    iput-object v14, v4, Lx9/u;->c:Ljava/lang/Object;

    .line 235
    .line 236
    iput v11, v4, Lx9/u;->f:I

    .line 237
    .line 238
    iget-object v0, v0, Lx9/D;->a:Ly9/k;

    .line 239
    .line 240
    const/4 v2, 0x0

    .line 241
    const/4 v8, 0x0

    .line 242
    move-object/from16 p0, v0

    .line 243
    .line 244
    move-object/from16 p2, v1

    .line 245
    .line 246
    move/from16 p3, v2

    .line 247
    .line 248
    move-object/from16 p5, v3

    .line 249
    .line 250
    move-object/from16 p7, v4

    .line 251
    .line 252
    move-object/from16 p6, v8

    .line 253
    .line 254
    move-object/from16 p1, v13

    .line 255
    .line 256
    move-object/from16 p4, v15

    .line 257
    .line 258
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    move-object/from16 v0, p2

    .line 263
    .line 264
    if-ne v3, v5, :cond_c

    .line 265
    .line 266
    goto/16 :goto_a

    .line 267
    .line 268
    :cond_c
    move-object v2, v0

    .line 269
    move-object v0, v14

    .line 270
    :goto_4
    move-object v1, v3

    .line 271
    check-cast v1, Ljk/D;

    .line 272
    .line 273
    if-eqz v1, :cond_d

    .line 274
    .line 275
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 276
    .line 277
    new-instance v8, Ljava/lang/Integer;

    .line 278
    .line 279
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 280
    .line 281
    .line 282
    goto :goto_5

    .line 283
    :cond_d
    move-object v8, v12

    .line 284
    :goto_5
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 285
    .line 286
    sget-object v3, LXj/b;->b:LXj/b;

    .line 287
    .line 288
    new-instance v9, Lx9/t;

    .line 289
    .line 290
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/t;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 291
    .line 292
    .line 293
    iput-object v6, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v2, v4, Lx9/u;->b:Ljava/lang/String;

    .line 296
    .line 297
    iput-object v1, v4, Lx9/u;->c:Ljava/lang/Object;

    .line 298
    .line 299
    iput v10, v4, Lx9/u;->f:I

    .line 300
    .line 301
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 305
    if-ne v3, v5, :cond_e

    .line 306
    .line 307
    goto/16 :goto_a

    .line 308
    .line 309
    :cond_e
    :goto_6
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-eqz v0, :cond_10

    .line 314
    .line 315
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    if-ne v0, v2, :cond_10

    .line 324
    .line 325
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 326
    .line 327
    .line 328
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 329
    .line 330
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 331
    .line 332
    sget-object v0, LXj/b;->b:LXj/b;

    .line 333
    .line 334
    new-instance v2, Lx9/e1;

    .line 335
    .line 336
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 337
    .line 338
    .line 339
    iput-object v3, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 340
    .line 341
    iput-object v12, v4, Lx9/u;->b:Ljava/lang/String;

    .line 342
    .line 343
    iput-object v12, v4, Lx9/u;->c:Ljava/lang/Object;

    .line 344
    .line 345
    const/4 v1, 0x3

    .line 346
    iput v1, v4, Lx9/u;->f:I

    .line 347
    .line 348
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    if-ne v0, v5, :cond_f

    .line 353
    .line 354
    goto :goto_a

    .line 355
    :cond_f
    move-object/from16 v20, v3

    .line 356
    .line 357
    move-object v3, v0

    .line 358
    move-object/from16 v0, v20

    .line 359
    .line 360
    :goto_7
    check-cast v3, Lkotlin/Unit;

    .line 361
    .line 362
    return-object v0

    .line 363
    :cond_10
    if-eqz v1, :cond_11

    .line 364
    .line 365
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 366
    .line 367
    .line 368
    :cond_11
    return-object v3

    .line 369
    :goto_8
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 373
    .line 374
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 378
    :goto_9
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-eqz v2, :cond_13

    .line 383
    .line 384
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    if-ne v2, v3, :cond_13

    .line 393
    .line 394
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 398
    .line 399
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 400
    .line 401
    sget-object v2, LXj/b;->b:LXj/b;

    .line 402
    .line 403
    new-instance v3, Lx9/e1;

    .line 404
    .line 405
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 406
    .line 407
    .line 408
    iput-object v0, v4, Lx9/u;->a:Ljava/lang/Object;

    .line 409
    .line 410
    iput-object v12, v4, Lx9/u;->b:Ljava/lang/String;

    .line 411
    .line 412
    iput-object v12, v4, Lx9/u;->c:Ljava/lang/Object;

    .line 413
    .line 414
    const/4 v1, 0x4

    .line 415
    iput v1, v4, Lx9/u;->f:I

    .line 416
    .line 417
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    if-ne v3, v5, :cond_12

    .line 422
    .line 423
    :goto_a
    return-object v5

    .line 424
    :cond_12
    :goto_b
    check-cast v3, Lkotlin/Unit;

    .line 425
    .line 426
    goto :goto_c

    .line 427
    :cond_13
    if-eqz v1, :cond_14

    .line 428
    .line 429
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 430
    .line 431
    .line 432
    :cond_14
    :goto_c
    throw v0
.end method

.method public final b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p7

    .line 8
    .line 9
    instance-of v4, v3, Lx9/A;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/A;

    .line 15
    .line 16
    iget v5, v4, Lx9/A;->f:I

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
    iput v5, v4, Lx9/A;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/A;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/A;-><init>(Lx9/D;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/A;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/A;->f:I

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
    iget-object v0, v12, Lx9/A;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/A;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/A;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/A;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/A;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/catalog/"

    .line 137
    .line 138
    const-string v9, "/"

    .line 139
    .line 140
    move-object/from16 v10, p4

    .line 141
    .line 142
    move-object/from16 v11, p5

    .line 143
    .line 144
    invoke-static {v5, v10, v9, v11}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    const-string v9, "GET "

    .line 149
    .line 150
    invoke-static {v9, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 155
    .line 156
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 157
    .line 158
    .line 159
    if-eqz p1, :cond_6

    .line 160
    .line 161
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 162
    .line 163
    .line 164
    move-result-wide v16

    .line 165
    const-wide/16 v18, 0x0

    .line 166
    .line 167
    cmp-long v11, v16, v18

    .line 168
    .line 169
    if-lez v11, :cond_6

    .line 170
    .line 171
    const-string v11, "X-Dsid"

    .line 172
    .line 173
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    invoke-interface {v10, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    :cond_6
    if-eqz v1, :cond_8

    .line 181
    .line 182
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v6, :cond_7

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_7
    const-string v6, "User-Agent"

    .line 190
    .line 191
    invoke-interface {v10, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 195
    .line 196
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_9

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_9
    const-string v1, "Authorization"

    .line 204
    .line 205
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    iput-object v3, v12, Lx9/A;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/A;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/A;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/A;->f:I

    .line 220
    .line 221
    iget-object v0, v0, Lx9/D;->a:Ly9/k;

    .line 222
    .line 223
    move-object v2, v8

    .line 224
    const/4 v8, 0x0

    .line 225
    const/4 v11, 0x0

    .line 226
    move-object v7, v1

    .line 227
    move-object v6, v5

    .line 228
    move-object v1, v9

    .line 229
    move-object v9, v10

    .line 230
    move-object/from16 v10, p6

    .line 231
    .line 232
    move-object v5, v0

    .line 233
    const/4 v0, 0x2

    .line 234
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    if-ne v5, v4, :cond_b

    .line 239
    .line 240
    goto/16 :goto_c

    .line 241
    .line 242
    :cond_b
    move-object/from16 v20, v5

    .line 243
    .line 244
    move-object v5, v3

    .line 245
    move-object/from16 v3, v20

    .line 246
    .line 247
    :goto_4
    check-cast v3, Ljk/D;

    .line 248
    .line 249
    if-eqz v3, :cond_c

    .line 250
    .line 251
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 252
    .line 253
    new-instance v8, Ljava/lang/Integer;

    .line 254
    .line 255
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 256
    .line 257
    .line 258
    goto :goto_7

    .line 259
    :goto_5
    move-object v1, v3

    .line 260
    goto/16 :goto_b

    .line 261
    .line 262
    :goto_6
    move-object v1, v3

    .line 263
    goto :goto_a

    .line 264
    :cond_c
    move-object v8, v2

    .line 265
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 266
    .line 267
    sget-object v6, LXj/b;->b:LXj/b;

    .line 268
    .line 269
    new-instance v9, Lx9/z;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/z;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/A;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/A;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/A;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/A;->f:I

    .line 281
    .line 282
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 286
    if-ne v0, v4, :cond_d

    .line 287
    .line 288
    goto/16 :goto_c

    .line 289
    .line 290
    :cond_d
    move-object v1, v3

    .line 291
    move-object v3, v0

    .line 292
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_f

    .line 297
    .line 298
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    if-ne v0, v6, :cond_f

    .line 307
    .line 308
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 312
    .line 313
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 314
    .line 315
    sget-object v0, LXj/b;->b:LXj/b;

    .line 316
    .line 317
    new-instance v5, Lx9/e1;

    .line 318
    .line 319
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 320
    .line 321
    .line 322
    iput-object v3, v12, Lx9/A;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/A;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/A;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/A;->f:I

    .line 329
    .line 330
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-ne v0, v4, :cond_e

    .line 335
    .line 336
    goto :goto_c

    .line 337
    :cond_e
    move-object/from16 v20, v3

    .line 338
    .line 339
    move-object v3, v0

    .line 340
    move-object/from16 v0, v20

    .line 341
    .line 342
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 343
    .line 344
    return-object v0

    .line 345
    :cond_f
    if-eqz v1, :cond_10

    .line 346
    .line 347
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 348
    .line 349
    .line 350
    :cond_10
    return-object v3

    .line 351
    :catchall_1
    move-exception v0

    .line 352
    goto :goto_5

    .line 353
    :catch_1
    move-exception v0

    .line 354
    goto :goto_6

    .line 355
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 364
    :catchall_2
    move-exception v0

    .line 365
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    if-eqz v3, :cond_12

    .line 370
    .line 371
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    if-ne v3, v6, :cond_12

    .line 380
    .line 381
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 385
    .line 386
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 387
    .line 388
    sget-object v3, LXj/b;->b:LXj/b;

    .line 389
    .line 390
    new-instance v5, Lx9/e1;

    .line 391
    .line 392
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 393
    .line 394
    .line 395
    iput-object v0, v12, Lx9/A;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/A;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/A;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/A;->f:I

    .line 402
    .line 403
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    if-ne v3, v4, :cond_11

    .line 408
    .line 409
    :goto_c
    return-object v4

    .line 410
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 411
    .line 412
    goto :goto_e

    .line 413
    :cond_12
    if-eqz v1, :cond_13

    .line 414
    .line 415
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 416
    .line 417
    .line 418
    :cond_13
    :goto_e
    throw v0
.end method

.method public final c(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 20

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
    move-object/from16 v3, p8

    .line 8
    .line 9
    instance-of v4, v3, Lx9/w;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/w;

    .line 15
    .line 16
    iget v5, v4, Lx9/w;->f:I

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
    iput v5, v4, Lx9/w;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/w;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/w;-><init>(Lx9/D;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/w;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/w;->f:I

    .line 38
    .line 39
    const-string v7, "POST"

    .line 40
    .line 41
    const/4 v8, 0x4

    .line 42
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x2

    .line 44
    const/4 v11, 0x1

    .line 45
    const/4 v12, 0x0

    .line 46
    if-eqz v6, :cond_5

    .line 47
    .line 48
    if-eq v6, v11, :cond_4

    .line 49
    .line 50
    if-eq v6, v10, :cond_3

    .line 51
    .line 52
    if-eq v6, v9, :cond_2

    .line 53
    .line 54
    if-eq v6, v8, :cond_1

    .line 55
    .line 56
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_1
    iget-object v0, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Ljava/lang/Throwable;

    .line 67
    .line 68
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_a

    .line 72
    .line 73
    :cond_2
    iget-object v0, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_6

    .line 79
    .line 80
    :cond_3
    iget-object v0, v4, Lx9/w;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/w;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v6, v0

    .line 90
    check-cast v6, Lx9/d1;

    .line 91
    .line 92
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto/16 :goto_5

    .line 96
    .line 97
    :catchall_0
    move-exception v0

    .line 98
    goto/16 :goto_8

    .line 99
    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto/16 :goto_7

    .line 102
    .line 103
    :cond_4
    iget-object v0, v4, Lx9/w;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/w;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Lx9/d1;

    .line 112
    .line 113
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    move-object v6, v2

    .line 117
    move-object v2, v1

    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    new-instance v3, Lkotlin/Pair;

    .line 124
    .line 125
    const-string v6, "ids"

    .line 126
    .line 127
    move-object/from16 v13, p6

    .line 128
    .line 129
    invoke-direct {v3, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object/from16 v6, p7

    .line 133
    .line 134
    invoke-static {v6, v3}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 139
    .line 140
    const-string v13, "/v1/catalog/"

    .line 141
    .line 142
    const-string v14, "/"

    .line 143
    .line 144
    move-object/from16 v15, p4

    .line 145
    .line 146
    move-object/from16 v8, p5

    .line 147
    .line 148
    invoke-static {v13, v15, v14, v8}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    const-string v13, "GET "

    .line 153
    .line 154
    invoke-static {v13, v8}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    new-instance v14, Ljava/util/LinkedHashMap;

    .line 159
    .line 160
    invoke-direct {v14}, Ljava/util/LinkedHashMap;-><init>()V

    .line 161
    .line 162
    .line 163
    if-eqz p1, :cond_6

    .line 164
    .line 165
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 166
    .line 167
    .line 168
    move-result-wide v15

    .line 169
    const-wide/16 v17, 0x0

    .line 170
    .line 171
    cmp-long v15, v15, v17

    .line 172
    .line 173
    if-lez v15, :cond_6

    .line 174
    .line 175
    const-string v15, "X-Dsid"

    .line 176
    .line 177
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    invoke-interface {v14, v15, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    :cond_6
    if-eqz v1, :cond_8

    .line 185
    .line 186
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    if-eqz v9, :cond_7

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_7
    const-string v9, "User-Agent"

    .line 194
    .line 195
    invoke-interface {v14, v9, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    :cond_8
    :goto_1
    if-eqz v2, :cond_a

    .line 199
    .line 200
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_9

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_9
    const-string v1, "Authorization"

    .line 208
    .line 209
    invoke-interface {v14, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    :cond_a
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    iput-object v6, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 216
    .line 217
    const-string v1, "GET"

    .line 218
    .line 219
    iput-object v1, v4, Lx9/w;->b:Ljava/lang/String;

    .line 220
    .line 221
    iput-object v13, v4, Lx9/w;->c:Ljava/lang/Object;

    .line 222
    .line 223
    iput v11, v4, Lx9/w;->f:I

    .line 224
    .line 225
    iget-object v0, v0, Lx9/D;->a:Ly9/k;

    .line 226
    .line 227
    const/4 v2, 0x0

    .line 228
    const/4 v9, 0x0

    .line 229
    move-object/from16 p0, v0

    .line 230
    .line 231
    move-object/from16 p2, v1

    .line 232
    .line 233
    move/from16 p3, v2

    .line 234
    .line 235
    move-object/from16 p5, v3

    .line 236
    .line 237
    move-object/from16 p7, v4

    .line 238
    .line 239
    move-object/from16 p1, v8

    .line 240
    .line 241
    move-object/from16 p6, v9

    .line 242
    .line 243
    move-object/from16 p4, v14

    .line 244
    .line 245
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    move-object/from16 v0, p2

    .line 250
    .line 251
    if-ne v3, v5, :cond_b

    .line 252
    .line 253
    goto/16 :goto_9

    .line 254
    .line 255
    :cond_b
    move-object v2, v0

    .line 256
    move-object v0, v13

    .line 257
    :goto_3
    move-object v1, v3

    .line 258
    check-cast v1, Ljk/D;

    .line 259
    .line 260
    if-eqz v1, :cond_c

    .line 261
    .line 262
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 263
    .line 264
    new-instance v8, Ljava/lang/Integer;

    .line 265
    .line 266
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_c
    move-object v8, v12

    .line 271
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 272
    .line 273
    sget-object v3, LXj/b;->b:LXj/b;

    .line 274
    .line 275
    new-instance v9, Lx9/v;

    .line 276
    .line 277
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/v;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 278
    .line 279
    .line 280
    iput-object v6, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v2, v4, Lx9/w;->b:Ljava/lang/String;

    .line 283
    .line 284
    iput-object v1, v4, Lx9/w;->c:Ljava/lang/Object;

    .line 285
    .line 286
    iput v10, v4, Lx9/w;->f:I

    .line 287
    .line 288
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 292
    if-ne v3, v5, :cond_d

    .line 293
    .line 294
    goto/16 :goto_9

    .line 295
    .line 296
    :cond_d
    :goto_5
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_f

    .line 301
    .line 302
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    if-ne v0, v2, :cond_f

    .line 311
    .line 312
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 316
    .line 317
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 318
    .line 319
    sget-object v0, LXj/b;->b:LXj/b;

    .line 320
    .line 321
    new-instance v2, Lx9/e1;

    .line 322
    .line 323
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 324
    .line 325
    .line 326
    iput-object v3, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v12, v4, Lx9/w;->b:Ljava/lang/String;

    .line 329
    .line 330
    iput-object v12, v4, Lx9/w;->c:Ljava/lang/Object;

    .line 331
    .line 332
    const/4 v1, 0x3

    .line 333
    iput v1, v4, Lx9/w;->f:I

    .line 334
    .line 335
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    if-ne v0, v5, :cond_e

    .line 340
    .line 341
    goto :goto_9

    .line 342
    :cond_e
    move-object/from16 v19, v3

    .line 343
    .line 344
    move-object v3, v0

    .line 345
    move-object/from16 v0, v19

    .line 346
    .line 347
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 348
    .line 349
    return-object v0

    .line 350
    :cond_f
    if-eqz v1, :cond_10

    .line 351
    .line 352
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 353
    .line 354
    .line 355
    :cond_10
    return-object v3

    .line 356
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 357
    .line 358
    .line 359
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 360
    .line 361
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 365
    :goto_8
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    if-eqz v2, :cond_12

    .line 370
    .line 371
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    if-ne v2, v3, :cond_12

    .line 380
    .line 381
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 385
    .line 386
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 387
    .line 388
    sget-object v2, LXj/b;->b:LXj/b;

    .line 389
    .line 390
    new-instance v3, Lx9/e1;

    .line 391
    .line 392
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 393
    .line 394
    .line 395
    iput-object v0, v4, Lx9/w;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v12, v4, Lx9/w;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v12, v4, Lx9/w;->c:Ljava/lang/Object;

    .line 400
    .line 401
    const/4 v1, 0x4

    .line 402
    iput v1, v4, Lx9/w;->f:I

    .line 403
    .line 404
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    if-ne v3, v5, :cond_11

    .line 409
    .line 410
    :goto_9
    return-object v5

    .line 411
    :cond_11
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 412
    .line 413
    goto :goto_b

    .line 414
    :cond_12
    if-eqz v1, :cond_13

    .line 415
    .line 416
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 417
    .line 418
    .line 419
    :cond_13
    :goto_b
    throw v0
.end method

.method public final d(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 20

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
    move-object/from16 v3, p9

    .line 8
    .line 9
    instance-of v4, v3, Lx9/y;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/y;

    .line 15
    .line 16
    iget v5, v4, Lx9/y;->f:I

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
    iput v5, v4, Lx9/y;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/y;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/y;-><init>(Lx9/D;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/y;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/y;->f:I

    .line 38
    .line 39
    const-string v7, "POST"

    .line 40
    .line 41
    const/4 v8, 0x4

    .line 42
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x2

    .line 44
    const/4 v11, 0x1

    .line 45
    const/4 v12, 0x0

    .line 46
    if-eqz v6, :cond_5

    .line 47
    .line 48
    if-eq v6, v11, :cond_4

    .line 49
    .line 50
    if-eq v6, v10, :cond_3

    .line 51
    .line 52
    if-eq v6, v9, :cond_2

    .line 53
    .line 54
    if-eq v6, v8, :cond_1

    .line 55
    .line 56
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_1
    iget-object v0, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Ljava/lang/Throwable;

    .line 67
    .line 68
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_b

    .line 72
    .line 73
    :cond_2
    iget-object v0, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_3
    iget-object v0, v4, Lx9/y;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/y;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v6, v0

    .line 90
    check-cast v6, Lx9/d1;

    .line 91
    .line 92
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :catchall_0
    move-exception v0

    .line 98
    goto/16 :goto_9

    .line 99
    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto/16 :goto_8

    .line 102
    .line 103
    :cond_4
    iget-object v0, v4, Lx9/y;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/y;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Lx9/d1;

    .line 112
    .line 113
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    move-object v6, v2

    .line 117
    :goto_1
    move-object v2, v1

    .line 118
    goto/16 :goto_4

    .line 119
    .line 120
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 124
    .line 125
    const-string v6, "/v1/catalog/"

    .line 126
    .line 127
    const-string v13, "/"

    .line 128
    .line 129
    move-object/from16 v14, p4

    .line 130
    .line 131
    move-object/from16 v15, p5

    .line 132
    .line 133
    invoke-static {v6, v14, v13, v15, v13}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    move-object/from16 v14, p6

    .line 138
    .line 139
    move-object/from16 v15, p7

    .line 140
    .line 141
    invoke-static {v6, v14, v13, v15}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    const-string v13, "GET "

    .line 146
    .line 147
    invoke-static {v13, v6}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v13

    .line 151
    new-instance v14, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v14}, Ljava/util/LinkedHashMap;-><init>()V

    .line 154
    .line 155
    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 159
    .line 160
    .line 161
    move-result-wide v15

    .line 162
    const-wide/16 v17, 0x0

    .line 163
    .line 164
    cmp-long v15, v15, v17

    .line 165
    .line 166
    if-lez v15, :cond_6

    .line 167
    .line 168
    const-string v15, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    invoke-interface {v14, v15, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_6
    if-eqz v1, :cond_8

    .line 178
    .line 179
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    if-eqz v8, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v8, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v14, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 192
    .line 193
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_9

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_9
    const-string v1, "Authorization"

    .line 201
    .line 202
    invoke-interface {v14, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "GET"

    .line 211
    .line 212
    iput-object v1, v4, Lx9/y;->b:Ljava/lang/String;

    .line 213
    .line 214
    iput-object v13, v4, Lx9/y;->c:Ljava/lang/Object;

    .line 215
    .line 216
    iput v11, v4, Lx9/y;->f:I

    .line 217
    .line 218
    iget-object v0, v0, Lx9/D;->a:Ly9/k;

    .line 219
    .line 220
    const/4 v2, 0x0

    .line 221
    const/4 v8, 0x0

    .line 222
    move-object/from16 p5, p8

    .line 223
    .line 224
    move-object/from16 p0, v0

    .line 225
    .line 226
    move-object/from16 p2, v1

    .line 227
    .line 228
    move/from16 p3, v2

    .line 229
    .line 230
    move-object/from16 p7, v4

    .line 231
    .line 232
    move-object/from16 p1, v6

    .line 233
    .line 234
    move-object/from16 p6, v8

    .line 235
    .line 236
    move-object/from16 p4, v14

    .line 237
    .line 238
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    if-ne v0, v5, :cond_b

    .line 243
    .line 244
    goto/16 :goto_a

    .line 245
    .line 246
    :cond_b
    move-object v6, v3

    .line 247
    move-object v3, v0

    .line 248
    move-object v0, v13

    .line 249
    goto/16 :goto_1

    .line 250
    .line 251
    :goto_4
    move-object v1, v3

    .line 252
    check-cast v1, Ljk/D;

    .line 253
    .line 254
    if-eqz v1, :cond_c

    .line 255
    .line 256
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 257
    .line 258
    new-instance v8, Ljava/lang/Integer;

    .line 259
    .line 260
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 261
    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_c
    move-object v8, v12

    .line 265
    :goto_5
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 266
    .line 267
    sget-object v3, LXj/b;->b:LXj/b;

    .line 268
    .line 269
    new-instance v11, Lx9/x;

    .line 270
    .line 271
    invoke-direct {v11, v1, v0, v8, v12}, Lx9/x;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v6, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v2, v4, Lx9/y;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v1, v4, Lx9/y;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v10, v4, Lx9/y;->f:I

    .line 281
    .line 282
    invoke-static {v3, v11, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 286
    if-ne v3, v5, :cond_d

    .line 287
    .line 288
    goto/16 :goto_a

    .line 289
    .line 290
    :cond_d
    :goto_6
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    move-result-object v2

    .line 304
    if-ne v0, v2, :cond_f

    .line 305
    .line 306
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    new-instance v2, Lx9/e1;

    .line 316
    .line 317
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 318
    .line 319
    .line 320
    iput-object v3, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v12, v4, Lx9/y;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v12, v4, Lx9/y;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v9, v4, Lx9/y;->f:I

    .line 327
    .line 328
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-ne v0, v5, :cond_e

    .line 333
    .line 334
    goto :goto_a

    .line 335
    :cond_e
    move-object/from16 v19, v3

    .line 336
    .line 337
    move-object v3, v0

    .line 338
    move-object/from16 v0, v19

    .line 339
    .line 340
    :goto_7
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
    :goto_8
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 350
    .line 351
    .line 352
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 358
    :goto_9
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    if-eqz v2, :cond_12

    .line 363
    .line 364
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    if-ne v2, v3, :cond_12

    .line 373
    .line 374
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 375
    .line 376
    .line 377
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 378
    .line 379
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 380
    .line 381
    sget-object v2, LXj/b;->b:LXj/b;

    .line 382
    .line 383
    new-instance v3, Lx9/e1;

    .line 384
    .line 385
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 386
    .line 387
    .line 388
    iput-object v0, v4, Lx9/y;->a:Ljava/lang/Object;

    .line 389
    .line 390
    iput-object v12, v4, Lx9/y;->b:Ljava/lang/String;

    .line 391
    .line 392
    iput-object v12, v4, Lx9/y;->c:Ljava/lang/Object;

    .line 393
    .line 394
    const/4 v1, 0x4

    .line 395
    iput v1, v4, Lx9/y;->f:I

    .line 396
    .line 397
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    if-ne v3, v5, :cond_11

    .line 402
    .line 403
    :goto_a
    return-object v5

    .line 404
    :cond_11
    :goto_b
    check-cast v3, Lkotlin/Unit;

    .line 405
    .line 406
    goto :goto_c

    .line 407
    :cond_12
    if-eqz v1, :cond_13

    .line 408
    .line 409
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 410
    .line 411
    .line 412
    :cond_13
    :goto_c
    throw v0
.end method

.method public final e(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 23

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
    move-object/from16 v3, p7

    .line 8
    .line 9
    instance-of v4, v3, Lx9/C;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/C;

    .line 15
    .line 16
    iget v5, v4, Lx9/C;->f:I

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
    iput v5, v4, Lx9/C;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/C;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/C;-><init>(Lx9/D;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/C;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/C;->f:I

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
    if-eqz v5, :cond_5

    .line 48
    .line 49
    if-eq v5, v7, :cond_4

    .line 50
    .line 51
    if-eq v5, v6, :cond_3

    .line 52
    .line 53
    if-eq v5, v15, :cond_2

    .line 54
    .line 55
    if-eq v5, v14, :cond_1

    .line 56
    .line 57
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_1
    iget-object v0, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Ljava/lang/Throwable;

    .line 68
    .line 69
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_e

    .line 73
    .line 74
    :cond_2
    iget-object v0, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_a

    .line 80
    .line 81
    :cond_3
    iget-object v0, v12, Lx9/C;->c:Ljava/lang/Object;

    .line 82
    .line 83
    move-object v1, v0

    .line 84
    check-cast v1, Ljk/D;

    .line 85
    .line 86
    iget-object v2, v12, Lx9/C;->b:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v0, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 89
    .line 90
    move-object v5, v0

    .line 91
    check-cast v5, Lx9/d1;

    .line 92
    .line 93
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    move-object v0, v3

    .line 97
    move-object v3, v1

    .line 98
    const/4 v1, 0x0

    .line 99
    goto/16 :goto_9

    .line 100
    .line 101
    :catchall_0
    move-exception v0

    .line 102
    move-object v3, v1

    .line 103
    const/4 v1, 0x0

    .line 104
    goto/16 :goto_c

    .line 105
    .line 106
    :catch_0
    move-exception v0

    .line 107
    move-object v3, v1

    .line 108
    const/4 v1, 0x0

    .line 109
    goto/16 :goto_b

    .line 110
    .line 111
    :cond_4
    iget-object v0, v12, Lx9/C;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/C;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/C;->a:Ljava/lang/Object;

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
    const/4 v1, 0x0

    .line 127
    move-object v2, v0

    .line 128
    move v0, v6

    .line 129
    goto/16 :goto_5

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
    new-instance v5, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-interface/range {p5 .. p5}, Ljava/util/Map;->size()I

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    invoke-direct {v5, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual/range {p5 .. p5}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_6

    .line 158
    .line 159
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    check-cast v10, Ljava/util/Map$Entry;

    .line 164
    .line 165
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v11

    .line 169
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    move-object/from16 v16, v10

    .line 174
    .line 175
    check-cast v16, Ljava/lang/Iterable;

    .line 176
    .line 177
    const/16 v19, 0x0

    .line 178
    .line 179
    const/16 v20, 0x0

    .line 180
    .line 181
    const-string v17, ","

    .line 182
    .line 183
    const/16 v18, 0x0

    .line 184
    .line 185
    const/16 v21, 0x3e

    .line 186
    .line 187
    invoke-static/range {v16 .. v21}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    new-instance v6, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    const-string v8, "ids["

    .line 194
    .line 195
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v8, "]="

    .line 202
    .line 203
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    const/4 v6, 0x2

    .line 217
    goto :goto_2

    .line 218
    :cond_6
    const/16 v19, 0x0

    .line 219
    .line 220
    const/16 v20, 0x0

    .line 221
    .line 222
    const-string v17, "&"

    .line 223
    .line 224
    const/16 v18, 0x0

    .line 225
    .line 226
    const/16 v21, 0x3e

    .line 227
    .line 228
    move-object/from16 v16, v5

    .line 229
    .line 230
    invoke-static/range {v16 .. v21}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    const-string v6, "/v1/catalog/"

    .line 235
    .line 236
    const-string v8, "?"

    .line 237
    .line 238
    move-object/from16 v9, p4

    .line 239
    .line 240
    invoke-static {v6, v9, v8, v5}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    const-string v5, "GET "

    .line 245
    .line 246
    invoke-static {v5, v6}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 251
    .line 252
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 253
    .line 254
    .line 255
    if-eqz p1, :cond_7

    .line 256
    .line 257
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 258
    .line 259
    .line 260
    move-result-wide v10

    .line 261
    const-wide/16 v16, 0x0

    .line 262
    .line 263
    cmp-long v8, v10, v16

    .line 264
    .line 265
    if-lez v8, :cond_7

    .line 266
    .line 267
    const-string v8, "X-Dsid"

    .line 268
    .line 269
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    invoke-interface {v9, v8, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    :cond_7
    if-eqz v1, :cond_9

    .line 277
    .line 278
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    if-eqz v8, :cond_8

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_8
    const-string v8, "User-Agent"

    .line 286
    .line 287
    invoke-interface {v9, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    :cond_9
    :goto_3
    if-eqz v2, :cond_b

    .line 291
    .line 292
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-eqz v1, :cond_a

    .line 297
    .line 298
    goto :goto_4

    .line 299
    :cond_a
    const-string v1, "Authorization"

    .line 300
    .line 301
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    :cond_b
    :goto_4
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 308
    .line 309
    iput-object v3, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 310
    .line 311
    const-string v1, "GET"

    .line 312
    .line 313
    iput-object v1, v12, Lx9/C;->b:Ljava/lang/String;

    .line 314
    .line 315
    iput-object v5, v12, Lx9/C;->c:Ljava/lang/Object;

    .line 316
    .line 317
    iput v7, v12, Lx9/C;->f:I

    .line 318
    .line 319
    iget-object v0, v0, Lx9/D;->a:Ly9/k;

    .line 320
    .line 321
    const/4 v8, 0x0

    .line 322
    const/4 v11, 0x0

    .line 323
    move-object/from16 v10, p6

    .line 324
    .line 325
    move-object v7, v1

    .line 326
    move-object v2, v5

    .line 327
    const/4 v1, 0x0

    .line 328
    move-object v5, v0

    .line 329
    const/4 v0, 0x2

    .line 330
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    if-ne v5, v4, :cond_c

    .line 335
    .line 336
    goto/16 :goto_d

    .line 337
    .line 338
    :cond_c
    move-object/from16 v22, v5

    .line 339
    .line 340
    move-object v5, v3

    .line 341
    move-object/from16 v3, v22

    .line 342
    .line 343
    :goto_5
    check-cast v3, Ljk/D;

    .line 344
    .line 345
    if-eqz v3, :cond_d

    .line 346
    .line 347
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 348
    .line 349
    new-instance v8, Ljava/lang/Integer;

    .line 350
    .line 351
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 352
    .line 353
    .line 354
    goto :goto_8

    .line 355
    :goto_6
    move-object v2, v7

    .line 356
    goto :goto_c

    .line 357
    :goto_7
    move-object v2, v7

    .line 358
    goto :goto_b

    .line 359
    :cond_d
    move-object v8, v1

    .line 360
    :goto_8
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 361
    .line 362
    sget-object v6, LXj/b;->b:LXj/b;

    .line 363
    .line 364
    new-instance v9, Lx9/B;

    .line 365
    .line 366
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/B;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 367
    .line 368
    .line 369
    iput-object v5, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 370
    .line 371
    iput-object v7, v12, Lx9/C;->b:Ljava/lang/String;

    .line 372
    .line 373
    iput-object v3, v12, Lx9/C;->c:Ljava/lang/Object;

    .line 374
    .line 375
    iput v0, v12, Lx9/C;->f:I

    .line 376
    .line 377
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 381
    if-ne v0, v4, :cond_e

    .line 382
    .line 383
    goto/16 :goto_d

    .line 384
    .line 385
    :cond_e
    move-object v2, v7

    .line 386
    :goto_9
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-eqz v2, :cond_10

    .line 391
    .line 392
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 397
    .line 398
    .line 399
    move-result-object v6

    .line 400
    if-ne v2, v6, :cond_10

    .line 401
    .line 402
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 403
    .line 404
    .line 405
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 406
    .line 407
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 408
    .line 409
    sget-object v2, LXj/b;->b:LXj/b;

    .line 410
    .line 411
    new-instance v5, Lx9/e1;

    .line 412
    .line 413
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 414
    .line 415
    .line 416
    iput-object v0, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 417
    .line 418
    iput-object v1, v12, Lx9/C;->b:Ljava/lang/String;

    .line 419
    .line 420
    iput-object v1, v12, Lx9/C;->c:Ljava/lang/Object;

    .line 421
    .line 422
    iput v15, v12, Lx9/C;->f:I

    .line 423
    .line 424
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    if-ne v3, v4, :cond_f

    .line 429
    .line 430
    goto :goto_d

    .line 431
    :cond_f
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 432
    .line 433
    return-object v0

    .line 434
    :cond_10
    if-eqz v3, :cond_11

    .line 435
    .line 436
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 437
    .line 438
    .line 439
    :cond_11
    return-object v0

    .line 440
    :catchall_1
    move-exception v0

    .line 441
    goto :goto_6

    .line 442
    :catch_1
    move-exception v0

    .line 443
    goto :goto_7

    .line 444
    :goto_b
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 445
    .line 446
    .line 447
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 448
    .line 449
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 453
    :catchall_2
    move-exception v0

    .line 454
    :goto_c
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    if-eqz v2, :cond_13

    .line 459
    .line 460
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    if-ne v2, v6, :cond_13

    .line 469
    .line 470
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 471
    .line 472
    .line 473
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 474
    .line 475
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 476
    .line 477
    sget-object v2, LXj/b;->b:LXj/b;

    .line 478
    .line 479
    new-instance v5, Lx9/e1;

    .line 480
    .line 481
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 482
    .line 483
    .line 484
    iput-object v0, v12, Lx9/C;->a:Ljava/lang/Object;

    .line 485
    .line 486
    iput-object v1, v12, Lx9/C;->b:Ljava/lang/String;

    .line 487
    .line 488
    iput-object v1, v12, Lx9/C;->c:Ljava/lang/Object;

    .line 489
    .line 490
    iput v14, v12, Lx9/C;->f:I

    .line 491
    .line 492
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    if-ne v3, v4, :cond_12

    .line 497
    .line 498
    :goto_d
    return-object v4

    .line 499
    :cond_12
    :goto_e
    check-cast v3, Lkotlin/Unit;

    .line 500
    .line 501
    goto :goto_f

    .line 502
    :cond_13
    if-eqz v3, :cond_14

    .line 503
    .line 504
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 505
    .line 506
    .line 507
    :cond_14
    :goto_f
    throw v0
.end method
