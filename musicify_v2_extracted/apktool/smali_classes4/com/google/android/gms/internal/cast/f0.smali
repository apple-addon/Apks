.class public final synthetic Lcom/google/android/gms/internal/cast/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/f;


# instance fields
.field public a:Ljava/lang/Object;


# virtual methods
.method public a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/o1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/o1;

    .line 15
    .line 16
    iget v5, v4, Lx9/o1;->f:I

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
    iput v5, v4, Lx9/o1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/o1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/o1;-><init>(Lcom/google/android/gms/internal/cast/f0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/o1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/o1;->f:I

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
    iget-object v0, v12, Lx9/o1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/o1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/o1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o1;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/o1;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/o1;->a:Ljava/lang/Object;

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
    const-string v9, "/search/query"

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
    iput-object v3, v12, Lx9/o1;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/o1;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/o1;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/o1;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/f0;->a:Ljava/lang/Object;

    .line 220
    .line 221
    check-cast v0, Ly9/k;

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
    move-object/from16 v10, p5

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
    new-instance v9, Lx9/n1;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/n1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/o1;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/o1;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/o1;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/o1;->f:I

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
    iput-object v3, v12, Lx9/o1;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/o1;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/o1;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/o1;->f:I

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
    iput-object v0, v12, Lx9/o1;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/o1;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/o1;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/o1;->f:I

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

.method public b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/q1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/q1;

    .line 15
    .line 16
    iget v5, v4, Lx9/q1;->f:I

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
    iput v5, v4, Lx9/q1;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/q1;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/q1;-><init>(Lcom/google/android/gms/internal/cast/f0;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/q1;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/q1;->f:I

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
    iget-object v0, v4, Lx9/q1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/q1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/q1;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/q1;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/q1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/q1;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/q1;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/q1;->a:Ljava/lang/Object;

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
    const-string v6, "term"

    .line 126
    .line 127
    move-object/from16 v13, p5

    .line 128
    .line 129
    invoke-direct {v3, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object/from16 v6, p6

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
    const-string v14, "/search"

    .line 143
    .line 144
    move-object/from16 v15, p4

    .line 145
    .line 146
    invoke-static {v13, v15, v14}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v13

    .line 150
    const-string v14, "GET "

    .line 151
    .line 152
    invoke-static {v14, v13}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    new-instance v15, Ljava/util/LinkedHashMap;

    .line 157
    .line 158
    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    .line 159
    .line 160
    .line 161
    if-eqz p1, :cond_6

    .line 162
    .line 163
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 164
    .line 165
    .line 166
    move-result-wide v16

    .line 167
    const-wide/16 v18, 0x0

    .line 168
    .line 169
    cmp-long v16, v16, v18

    .line 170
    .line 171
    if-lez v16, :cond_6

    .line 172
    .line 173
    const-string v8, "X-Dsid"

    .line 174
    .line 175
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-interface {v15, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    :cond_6
    if-eqz v1, :cond_8

    .line 183
    .line 184
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    if-eqz v8, :cond_7

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_7
    const-string v8, "User-Agent"

    .line 192
    .line 193
    invoke-interface {v15, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    :cond_8
    :goto_1
    if-eqz v2, :cond_a

    .line 197
    .line 198
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-eqz v1, :cond_9

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_9
    const-string v1, "Authorization"

    .line 206
    .line 207
    invoke-interface {v15, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_a
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    iput-object v6, v4, Lx9/q1;->a:Ljava/lang/Object;

    .line 214
    .line 215
    const-string v1, "GET"

    .line 216
    .line 217
    iput-object v1, v4, Lx9/q1;->b:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v14, v4, Lx9/q1;->c:Ljava/lang/Object;

    .line 220
    .line 221
    iput v11, v4, Lx9/q1;->f:I

    .line 222
    .line 223
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/f0;->a:Ljava/lang/Object;

    .line 224
    .line 225
    check-cast v0, Ly9/k;

    .line 226
    .line 227
    const/4 v2, 0x0

    .line 228
    const/4 v8, 0x0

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
    move-object/from16 p6, v8

    .line 240
    .line 241
    move-object/from16 p1, v13

    .line 242
    .line 243
    move-object/from16 p4, v15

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
    move-object v0, v14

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
    new-instance v9, Lx9/p1;

    .line 276
    .line 277
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/p1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 278
    .line 279
    .line 280
    iput-object v6, v4, Lx9/q1;->a:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v2, v4, Lx9/q1;->b:Ljava/lang/String;

    .line 283
    .line 284
    iput-object v1, v4, Lx9/q1;->c:Ljava/lang/Object;

    .line 285
    .line 286
    iput v10, v4, Lx9/q1;->f:I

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
    iput-object v3, v4, Lx9/q1;->a:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v12, v4, Lx9/q1;->b:Ljava/lang/String;

    .line 329
    .line 330
    iput-object v12, v4, Lx9/q1;->c:Ljava/lang/Object;

    .line 331
    .line 332
    const/4 v1, 0x3

    .line 333
    iput v1, v4, Lx9/q1;->f:I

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
    move-object/from16 v20, v3

    .line 343
    .line 344
    move-object v3, v0

    .line 345
    move-object/from16 v0, v20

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
    iput-object v0, v4, Lx9/q1;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v12, v4, Lx9/q1;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v12, v4, Lx9/q1;->c:Ljava/lang/Object;

    .line 400
    .line 401
    const/4 v1, 0x4

    .line 402
    iput v1, v4, Lx9/q1;->f:I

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

.method public c(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/s1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/s1;

    .line 15
    .line 16
    iget v5, v4, Lx9/s1;->f:I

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
    iput v5, v4, Lx9/s1;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/s1;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/s1;-><init>(Lcom/google/android/gms/internal/cast/f0;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/s1;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/s1;->f:I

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
    iget-object v0, v4, Lx9/s1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/s1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/s1;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/s1;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/s1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/s1;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/s1;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/s1;->a:Ljava/lang/Object;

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
    const-string v6, "term"

    .line 126
    .line 127
    move-object/from16 v13, p5

    .line 128
    .line 129
    invoke-direct {v3, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object/from16 v6, p6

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
    const-string v14, "/search/stations"

    .line 143
    .line 144
    move-object/from16 v15, p4

    .line 145
    .line 146
    invoke-static {v13, v15, v14}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v13

    .line 150
    const-string v14, "GET "

    .line 151
    .line 152
    invoke-static {v14, v13}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    new-instance v15, Ljava/util/LinkedHashMap;

    .line 157
    .line 158
    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    .line 159
    .line 160
    .line 161
    if-eqz p1, :cond_6

    .line 162
    .line 163
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 164
    .line 165
    .line 166
    move-result-wide v16

    .line 167
    const-wide/16 v18, 0x0

    .line 168
    .line 169
    cmp-long v16, v16, v18

    .line 170
    .line 171
    if-lez v16, :cond_6

    .line 172
    .line 173
    const-string v8, "X-Dsid"

    .line 174
    .line 175
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-interface {v15, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    :cond_6
    if-eqz v1, :cond_8

    .line 183
    .line 184
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    if-eqz v8, :cond_7

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_7
    const-string v8, "User-Agent"

    .line 192
    .line 193
    invoke-interface {v15, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    :cond_8
    :goto_1
    if-eqz v2, :cond_a

    .line 197
    .line 198
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-eqz v1, :cond_9

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_9
    const-string v1, "Authorization"

    .line 206
    .line 207
    invoke-interface {v15, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_a
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    iput-object v6, v4, Lx9/s1;->a:Ljava/lang/Object;

    .line 214
    .line 215
    const-string v1, "GET"

    .line 216
    .line 217
    iput-object v1, v4, Lx9/s1;->b:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v14, v4, Lx9/s1;->c:Ljava/lang/Object;

    .line 220
    .line 221
    iput v11, v4, Lx9/s1;->f:I

    .line 222
    .line 223
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/f0;->a:Ljava/lang/Object;

    .line 224
    .line 225
    check-cast v0, Ly9/k;

    .line 226
    .line 227
    const/4 v2, 0x0

    .line 228
    const/4 v8, 0x0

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
    move-object/from16 p6, v8

    .line 240
    .line 241
    move-object/from16 p1, v13

    .line 242
    .line 243
    move-object/from16 p4, v15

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
    move-object v0, v14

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
    new-instance v9, Lx9/r1;

    .line 276
    .line 277
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/r1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 278
    .line 279
    .line 280
    iput-object v6, v4, Lx9/s1;->a:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v2, v4, Lx9/s1;->b:Ljava/lang/String;

    .line 283
    .line 284
    iput-object v1, v4, Lx9/s1;->c:Ljava/lang/Object;

    .line 285
    .line 286
    iput v10, v4, Lx9/s1;->f:I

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
    iput-object v3, v4, Lx9/s1;->a:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v12, v4, Lx9/s1;->b:Ljava/lang/String;

    .line 329
    .line 330
    iput-object v12, v4, Lx9/s1;->c:Ljava/lang/Object;

    .line 331
    .line 332
    const/4 v1, 0x3

    .line 333
    iput v1, v4, Lx9/s1;->f:I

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
    move-object/from16 v20, v3

    .line 343
    .line 344
    move-object v3, v0

    .line 345
    move-object/from16 v0, v20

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
    iput-object v0, v4, Lx9/s1;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v12, v4, Lx9/s1;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v12, v4, Lx9/s1;->c:Ljava/lang/Object;

    .line 400
    .line 401
    const/4 v1, 0x4

    .line 402
    iput v1, v4, Lx9/s1;->f:I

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

.method public onFailure(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const-string v2, "unknown error"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 9
    .line 10
    .line 11
    instance-of v1, p1, Lke/b;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast p1, Lke/b;

    .line 16
    .line 17
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 18
    .line 19
    iget-object v1, p1, Lke/b;->a:Lcom/google/android/gms/common/api/Status;

    .line 20
    .line 21
    iget v1, v1, Lcom/google/android/gms/common/api/Status;->a:I

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, v1, p1, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    sget-object p1, Lce/e;->n:Lge/b;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f0;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lcom/google/android/gms/internal/cast/e0;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
