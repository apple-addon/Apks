.class public final LE8/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements Lle/n;


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE8/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/g;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/g;

    .line 15
    .line 16
    iget v5, v4, Lx9/g;->f:I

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
    iput v5, v4, Lx9/g;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/g;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/g;-><init>(LE8/g;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/g;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/g;->f:I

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
    iget-object v0, v12, Lx9/g;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/g;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/g;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/g;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/g;->a:Ljava/lang/Object;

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
    const-string v5, "GET "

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
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 145
    .line 146
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 147
    .line 148
    .line 149
    if-eqz p1, :cond_6

    .line 150
    .line 151
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 152
    .line 153
    .line 154
    move-result-wide v10

    .line 155
    const-wide/16 v16, 0x0

    .line 156
    .line 157
    cmp-long v10, v10, v16

    .line 158
    .line 159
    if-lez v10, :cond_6

    .line 160
    .line 161
    const-string v10, "X-Dsid"

    .line 162
    .line 163
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    invoke-interface {v9, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    :cond_6
    if-eqz v1, :cond_8

    .line 171
    .line 172
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    if-eqz v10, :cond_7

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_7
    const-string v10, "User-Agent"

    .line 180
    .line 181
    invoke-interface {v9, v10, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 185
    .line 186
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_9

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_9
    const-string v1, "Authorization"

    .line 194
    .line 195
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    iput-object v3, v12, Lx9/g;->a:Ljava/lang/Object;

    .line 202
    .line 203
    const-string v1, "GET"

    .line 204
    .line 205
    iput-object v1, v12, Lx9/g;->b:Ljava/lang/String;

    .line 206
    .line 207
    iput-object v5, v12, Lx9/g;->c:Ljava/lang/Object;

    .line 208
    .line 209
    iput v7, v12, Lx9/g;->f:I

    .line 210
    .line 211
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v0, Ly9/k;

    .line 214
    .line 215
    move-object v2, v8

    .line 216
    const/4 v8, 0x0

    .line 217
    const/4 v11, 0x0

    .line 218
    move-object/from16 v10, p5

    .line 219
    .line 220
    move-object v7, v1

    .line 221
    move-object v1, v5

    .line 222
    move-object v5, v0

    .line 223
    move v0, v6

    .line 224
    move-object/from16 v6, p4

    .line 225
    .line 226
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    if-ne v5, v4, :cond_b

    .line 231
    .line 232
    goto/16 :goto_c

    .line 233
    .line 234
    :cond_b
    move-object/from16 v18, v5

    .line 235
    .line 236
    move-object v5, v3

    .line 237
    move-object/from16 v3, v18

    .line 238
    .line 239
    :goto_4
    check-cast v3, Ljk/D;

    .line 240
    .line 241
    if-eqz v3, :cond_c

    .line 242
    .line 243
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 244
    .line 245
    new-instance v8, Ljava/lang/Integer;

    .line 246
    .line 247
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 248
    .line 249
    .line 250
    goto :goto_7

    .line 251
    :goto_5
    move-object v1, v3

    .line 252
    goto/16 :goto_b

    .line 253
    .line 254
    :goto_6
    move-object v1, v3

    .line 255
    goto :goto_a

    .line 256
    :cond_c
    move-object v8, v2

    .line 257
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 258
    .line 259
    sget-object v6, LXj/b;->b:LXj/b;

    .line 260
    .line 261
    new-instance v9, Lx9/f;

    .line 262
    .line 263
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/f;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 264
    .line 265
    .line 266
    iput-object v5, v12, Lx9/g;->a:Ljava/lang/Object;

    .line 267
    .line 268
    iput-object v7, v12, Lx9/g;->b:Ljava/lang/String;

    .line 269
    .line 270
    iput-object v3, v12, Lx9/g;->c:Ljava/lang/Object;

    .line 271
    .line 272
    iput v0, v12, Lx9/g;->f:I

    .line 273
    .line 274
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 278
    if-ne v0, v4, :cond_d

    .line 279
    .line 280
    goto/16 :goto_c

    .line 281
    .line 282
    :cond_d
    move-object v1, v3

    .line 283
    move-object v3, v0

    .line 284
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_f

    .line 289
    .line 290
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    if-ne v0, v6, :cond_f

    .line 299
    .line 300
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    .line 302
    .line 303
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 304
    .line 305
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 306
    .line 307
    sget-object v0, LXj/b;->b:LXj/b;

    .line 308
    .line 309
    new-instance v5, Lx9/e1;

    .line 310
    .line 311
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 312
    .line 313
    .line 314
    iput-object v3, v12, Lx9/g;->a:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v2, v12, Lx9/g;->b:Ljava/lang/String;

    .line 317
    .line 318
    iput-object v2, v12, Lx9/g;->c:Ljava/lang/Object;

    .line 319
    .line 320
    iput v15, v12, Lx9/g;->f:I

    .line 321
    .line 322
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    if-ne v0, v4, :cond_e

    .line 327
    .line 328
    goto :goto_c

    .line 329
    :cond_e
    move-object/from16 v18, v3

    .line 330
    .line 331
    move-object v3, v0

    .line 332
    move-object/from16 v0, v18

    .line 333
    .line 334
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v1, :cond_10

    .line 338
    .line 339
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v3

    .line 343
    :catchall_1
    move-exception v0

    .line 344
    goto :goto_5

    .line 345
    :catch_1
    move-exception v0

    .line 346
    goto :goto_6

    .line 347
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 351
    .line 352
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 356
    :catchall_2
    move-exception v0

    .line 357
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    if-eqz v3, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v3, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v3, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/g;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v2, v12, Lx9/g;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v2, v12, Lx9/g;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/g;->f:I

    .line 394
    .line 395
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    if-ne v3, v4, :cond_11

    .line 400
    .line 401
    :goto_c
    return-object v4

    .line 402
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 403
    .line 404
    goto :goto_e

    .line 405
    :cond_12
    if-eqz v1, :cond_13

    .line 406
    .line 407
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 13
    check-cast p1, Lz8/h;

    .line 14
    const-string v0, "queueItemDownloadables"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v0, p1, Lz8/h;->a:LH8/b;

    .line 16
    iget-wide v0, v0, LH8/b;->a:J

    .line 17
    iget-object v0, p1, Lz8/h;->b:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    iget-object p0, p0, LE8/g;->a:Ljava/lang/Object;

    check-cast p0, LE8/e;

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    iget-object v0, p1, Lz8/h;->a:LH8/b;

    .line 22
    iget-object v1, p1, Lz8/h;->b:Ljava/util/ArrayList;

    .line 23
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    .line 24
    iget-object v2, v0, LH8/b;->e:Ljava/lang/String;

    if-nez v1, :cond_0

    .line 25
    new-instance v1, LC8/f;

    .line 26
    iget-object v2, p1, Lz8/h;->b:Ljava/util/ArrayList;

    .line 27
    invoke-direct {v1, v0, v2}, LC8/f;-><init>(LH8/b;Ljava/util/ArrayList;)V

    invoke-virtual {p0, v1}, LE8/e;->f(LC8/c;)V

    .line 28
    iget-object v1, p0, LE8/e;->k:LXh/b;

    new-instance v2, Lw8/d;

    invoke-direct {v2, p1}, Lw8/d;-><init>(Lz8/h;)V

    invoke-virtual {v1, v2}, LXh/b;->c(Ljava/lang/Object;)V

    goto/16 :goto_0

    .line 29
    :cond_0
    iget-object v1, p1, Lz8/h;->d:LF8/h;

    .line 30
    sget-object v2, LE8/e$a;->c:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-eq v1, v2, :cond_5

    const/4 p1, 0x2

    if-eq v1, p1, :cond_4

    if-eq v1, v3, :cond_3

    const/4 p1, 0x4

    const/4 v2, 0x0

    if-eq v1, p1, :cond_2

    const/4 p1, 0x5

    if-eq v1, p1, :cond_1

    goto/16 :goto_0

    .line 31
    :cond_1
    iput v3, v0, LH8/b;->x:I

    .line 32
    invoke-virtual {p0}, LE8/e;->e()V

    .line 33
    new-instance p1, Lw8/a;

    .line 34
    sget-object v1, Lw8/c$a;->CANCELALL:Lw8/c$a;

    invoke-direct {p1, v1}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 35
    iget-object v1, p0, LE8/e;->k:LXh/b;

    invoke-virtual {v1, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 36
    iget-object p1, p0, LE8/e;->f:LG8/x;

    new-instance v1, LC8/b;

    invoke-direct {v1, v0}, LC8/b;-><init>(LH8/b;)V

    invoke-virtual {p1, v1}, LG8/x;->i(LC8/c;)V

    .line 37
    iget-object p1, p0, LE8/e;->d:Ls8/a;

    new-instance v1, LB8/a;

    sget-object v3, LB8/a$a;->ERROR_LOW_SPACE:LB8/a$a;

    .line 38
    invoke-direct {v1, v3, v2}, LB8/a;-><init>(LB8/a$a;I)V

    .line 39
    invoke-virtual {p1, v1}, Ls8/a;->b(LB8/a;)V

    .line 40
    iget-object p1, p0, LE8/e;->f:LG8/x;

    invoke-virtual {p1}, LG8/x;->a()V

    goto :goto_0

    .line 41
    :cond_2
    iput v3, v0, LH8/b;->x:I

    .line 42
    iget-object p1, p0, LE8/e;->f:LG8/x;

    new-instance v1, LC8/b;

    invoke-direct {v1, v0}, LC8/b;-><init>(LH8/b;)V

    invoke-virtual {p1, v1}, LG8/x;->i(LC8/c;)V

    .line 43
    iget-object p1, p0, LE8/e;->d:Ls8/a;

    new-instance v1, LB8/a;

    sget-object v3, LB8/a$a;->SERVER_CONSTRAINT_ERROR:LB8/a$a;

    .line 44
    invoke-direct {v1, v3, v2}, LB8/a;-><init>(LB8/a$a;I)V

    .line 45
    invoke-virtual {p1, v1}, Ls8/a;->b(LB8/a;)V

    goto :goto_0

    .line 46
    :cond_3
    invoke-virtual {p0}, LE8/e;->e()V

    .line 47
    new-instance p1, Lw8/a;

    .line 48
    sget-object v1, Lw8/c$a;->CANCELALL:Lw8/c$a;

    invoke-direct {p1, v1}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 49
    iget-object v1, p0, LE8/e;->k:LXh/b;

    invoke-virtual {v1, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 50
    iget-object p1, p0, LE8/e;->f:LG8/x;

    invoke-virtual {p1}, LG8/x;->a()V

    goto :goto_0

    .line 51
    :cond_4
    iget-object p1, p0, LE8/e;->f:LG8/x;

    new-instance v1, LC8/b;

    invoke-direct {v1, v0}, LC8/b;-><init>(LH8/b;)V

    invoke-virtual {p1, v1}, LG8/x;->i(LC8/c;)V

    goto :goto_0

    .line 52
    :cond_5
    iput v3, v0, LH8/b;->x:I

    .line 53
    iget-object v1, p0, LE8/e;->f:LG8/x;

    new-instance v3, LC8/b;

    invoke-direct {v3, v0}, LC8/b;-><init>(LH8/b;)V

    invoke-virtual {v1, v3}, LG8/x;->i(LC8/c;)V

    .line 54
    iget-object p1, p1, Lz8/h;->e:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    if-eqz p1, :cond_6

    .line 55
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;->ITUNES_STORE_ERROR:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    if-eq p1, v1, :cond_7

    .line 56
    :cond_6
    iget p1, p0, LE8/e;->L:I

    add-int/2addr p1, v2

    iput p1, p0, LE8/e;->L:I

    .line 57
    :cond_7
    :goto_0
    iget-object p1, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    monitor-enter p1

    .line 58
    :try_start_0
    iget-object p0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 59
    iget-wide v0, v0, LH8/b;->a:J

    .line 60
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p0, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LAh/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p0

    monitor-exit p1

    throw p0
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    check-cast p2, LVe/l;

    check-cast p1, Lpe/d;

    sget-object v0, Lpe/c;->l:Lke/a;

    .line 1
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lpe/a;

    .line 2
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v0

    iget-object v1, p1, LGe/a;->g:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 4
    sget v1, LGe/c;->a:I

    const/4 v1, 0x1

    .line 5
    iget-object p0, p0, LE8/g;->a:Ljava/lang/Object;

    check-cast p0, Lne/p;

    const/4 v2, 0x0

    if-nez p0, :cond_0

    invoke-virtual {v0, v2}, Landroid/os/Parcel;->writeInt(I)V

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p0, v0, v2}, Lne/p;->writeToParcel(Landroid/os/Parcel;I)V

    .line 8
    :goto_0
    :try_start_0
    iget-object p0, p1, LGe/a;->f:Landroid/os/IBinder;

    const/4 p1, 0x0

    invoke-interface {p0, v1, v0, p1, v1}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 10
    invoke-virtual {p2, p1}, LVe/l;->b(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p0

    .line 11
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 12
    throw p0
.end method

.method public b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p8

    .line 8
    .line 9
    instance-of v4, v3, Lx9/i;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/i;

    .line 15
    .line 16
    iget v5, v4, Lx9/i;->f:I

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
    iput v5, v4, Lx9/i;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/i;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/i;-><init>(LE8/g;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/i;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/i;->f:I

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
    iget-object v0, v4, Lx9/i;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/i;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/i;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/i;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/i;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/i;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/i;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/i;->a:Ljava/lang/Object;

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
    const-string v6, "name"

    .line 126
    .line 127
    move-object/from16 v13, p5

    .line 128
    .line 129
    invoke-direct {v3, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    new-instance v6, Lkotlin/Pair;

    .line 133
    .line 134
    const-string v13, "platform"

    .line 135
    .line 136
    move-object/from16 v14, p6

    .line 137
    .line 138
    invoke-direct {v6, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    filled-new-array {v3, v6}, [Lkotlin/Pair;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-static {v3}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    move-object/from16 v6, p7

    .line 150
    .line 151
    invoke-static {v6, v3}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 156
    .line 157
    const-string v13, "/v1/editorial/"

    .line 158
    .line 159
    const-string v14, "/groupings"

    .line 160
    .line 161
    move-object/from16 v15, p4

    .line 162
    .line 163
    invoke-static {v13, v15, v14}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v13

    .line 167
    const-string v14, "GET "

    .line 168
    .line 169
    invoke-static {v14, v13}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v14

    .line 173
    new-instance v15, Ljava/util/LinkedHashMap;

    .line 174
    .line 175
    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    .line 176
    .line 177
    .line 178
    if-eqz p1, :cond_6

    .line 179
    .line 180
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 181
    .line 182
    .line 183
    move-result-wide v16

    .line 184
    const-wide/16 v18, 0x0

    .line 185
    .line 186
    cmp-long v16, v16, v18

    .line 187
    .line 188
    if-lez v16, :cond_6

    .line 189
    .line 190
    const-string v8, "X-Dsid"

    .line 191
    .line 192
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-interface {v15, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    :cond_6
    if-eqz v1, :cond_8

    .line 200
    .line 201
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    if-eqz v8, :cond_7

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_7
    const-string v8, "User-Agent"

    .line 209
    .line 210
    invoke-interface {v15, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    :cond_8
    :goto_1
    if-eqz v2, :cond_a

    .line 214
    .line 215
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-eqz v1, :cond_9

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_9
    const-string v1, "Authorization"

    .line 223
    .line 224
    invoke-interface {v15, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    :cond_a
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    iput-object v6, v4, Lx9/i;->a:Ljava/lang/Object;

    .line 231
    .line 232
    const-string v1, "GET"

    .line 233
    .line 234
    iput-object v1, v4, Lx9/i;->b:Ljava/lang/String;

    .line 235
    .line 236
    iput-object v14, v4, Lx9/i;->c:Ljava/lang/Object;

    .line 237
    .line 238
    iput v11, v4, Lx9/i;->f:I

    .line 239
    .line 240
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast v0, Ly9/k;

    .line 243
    .line 244
    const/4 v2, 0x0

    .line 245
    const/4 v8, 0x0

    .line 246
    move-object/from16 p0, v0

    .line 247
    .line 248
    move-object/from16 p2, v1

    .line 249
    .line 250
    move/from16 p3, v2

    .line 251
    .line 252
    move-object/from16 p5, v3

    .line 253
    .line 254
    move-object/from16 p7, v4

    .line 255
    .line 256
    move-object/from16 p6, v8

    .line 257
    .line 258
    move-object/from16 p1, v13

    .line 259
    .line 260
    move-object/from16 p4, v15

    .line 261
    .line 262
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    move-object/from16 v0, p2

    .line 267
    .line 268
    if-ne v3, v5, :cond_b

    .line 269
    .line 270
    goto/16 :goto_9

    .line 271
    .line 272
    :cond_b
    move-object v2, v0

    .line 273
    move-object v0, v14

    .line 274
    :goto_3
    move-object v1, v3

    .line 275
    check-cast v1, Ljk/D;

    .line 276
    .line 277
    if-eqz v1, :cond_c

    .line 278
    .line 279
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 280
    .line 281
    new-instance v8, Ljava/lang/Integer;

    .line 282
    .line 283
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 284
    .line 285
    .line 286
    goto :goto_4

    .line 287
    :cond_c
    move-object v8, v12

    .line 288
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 289
    .line 290
    sget-object v3, LXj/b;->b:LXj/b;

    .line 291
    .line 292
    new-instance v9, Lx9/h;

    .line 293
    .line 294
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/h;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 295
    .line 296
    .line 297
    iput-object v6, v4, Lx9/i;->a:Ljava/lang/Object;

    .line 298
    .line 299
    iput-object v2, v4, Lx9/i;->b:Ljava/lang/String;

    .line 300
    .line 301
    iput-object v1, v4, Lx9/i;->c:Ljava/lang/Object;

    .line 302
    .line 303
    iput v10, v4, Lx9/i;->f:I

    .line 304
    .line 305
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 309
    if-ne v3, v5, :cond_d

    .line 310
    .line 311
    goto/16 :goto_9

    .line 312
    .line 313
    :cond_d
    :goto_5
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_f

    .line 318
    .line 319
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    if-ne v0, v2, :cond_f

    .line 328
    .line 329
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 333
    .line 334
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 335
    .line 336
    sget-object v0, LXj/b;->b:LXj/b;

    .line 337
    .line 338
    new-instance v2, Lx9/e1;

    .line 339
    .line 340
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 341
    .line 342
    .line 343
    iput-object v3, v4, Lx9/i;->a:Ljava/lang/Object;

    .line 344
    .line 345
    iput-object v12, v4, Lx9/i;->b:Ljava/lang/String;

    .line 346
    .line 347
    iput-object v12, v4, Lx9/i;->c:Ljava/lang/Object;

    .line 348
    .line 349
    const/4 v1, 0x3

    .line 350
    iput v1, v4, Lx9/i;->f:I

    .line 351
    .line 352
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    if-ne v0, v5, :cond_e

    .line 357
    .line 358
    goto :goto_9

    .line 359
    :cond_e
    move-object/from16 v20, v3

    .line 360
    .line 361
    move-object v3, v0

    .line 362
    move-object/from16 v0, v20

    .line 363
    .line 364
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 365
    .line 366
    return-object v0

    .line 367
    :cond_f
    if-eqz v1, :cond_10

    .line 368
    .line 369
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 370
    .line 371
    .line 372
    :cond_10
    return-object v3

    .line 373
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 382
    :goto_8
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-eqz v2, :cond_12

    .line 387
    .line 388
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    if-ne v2, v3, :cond_12

    .line 397
    .line 398
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 399
    .line 400
    .line 401
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 402
    .line 403
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 404
    .line 405
    sget-object v2, LXj/b;->b:LXj/b;

    .line 406
    .line 407
    new-instance v3, Lx9/e1;

    .line 408
    .line 409
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 410
    .line 411
    .line 412
    iput-object v0, v4, Lx9/i;->a:Ljava/lang/Object;

    .line 413
    .line 414
    iput-object v12, v4, Lx9/i;->b:Ljava/lang/String;

    .line 415
    .line 416
    iput-object v12, v4, Lx9/i;->c:Ljava/lang/Object;

    .line 417
    .line 418
    const/4 v1, 0x4

    .line 419
    iput v1, v4, Lx9/i;->f:I

    .line 420
    .line 421
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    if-ne v3, v5, :cond_11

    .line 426
    .line 427
    :goto_9
    return-object v5

    .line 428
    :cond_11
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 429
    .line 430
    goto :goto_b

    .line 431
    :cond_12
    if-eqz v1, :cond_13

    .line 432
    .line 433
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 434
    .line 435
    .line 436
    :cond_13
    :goto_b
    throw v0
.end method

.method public c(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/k;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/k;

    .line 15
    .line 16
    iget v5, v4, Lx9/k;->f:I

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
    iput v5, v4, Lx9/k;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/k;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/k;-><init>(LE8/g;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/k;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/k;->f:I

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
    iget-object v0, v4, Lx9/k;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/k;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/k;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/k;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/k;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/k;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/k;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/k;->a:Ljava/lang/Object;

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
    const-string v6, "platform"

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
    const-string v13, "/v1/editorial/"

    .line 141
    .line 142
    const-string v14, "/groupings/"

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
    iput-object v6, v4, Lx9/k;->a:Ljava/lang/Object;

    .line 216
    .line 217
    const-string v1, "GET"

    .line 218
    .line 219
    iput-object v1, v4, Lx9/k;->b:Ljava/lang/String;

    .line 220
    .line 221
    iput-object v13, v4, Lx9/k;->c:Ljava/lang/Object;

    .line 222
    .line 223
    iput v11, v4, Lx9/k;->f:I

    .line 224
    .line 225
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v0, Ly9/k;

    .line 228
    .line 229
    const/4 v2, 0x0

    .line 230
    const/4 v9, 0x0

    .line 231
    move-object/from16 p0, v0

    .line 232
    .line 233
    move-object/from16 p2, v1

    .line 234
    .line 235
    move/from16 p3, v2

    .line 236
    .line 237
    move-object/from16 p5, v3

    .line 238
    .line 239
    move-object/from16 p7, v4

    .line 240
    .line 241
    move-object/from16 p1, v8

    .line 242
    .line 243
    move-object/from16 p6, v9

    .line 244
    .line 245
    move-object/from16 p4, v14

    .line 246
    .line 247
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    move-object/from16 v0, p2

    .line 252
    .line 253
    if-ne v3, v5, :cond_b

    .line 254
    .line 255
    goto/16 :goto_9

    .line 256
    .line 257
    :cond_b
    move-object v2, v0

    .line 258
    move-object v0, v13

    .line 259
    :goto_3
    move-object v1, v3

    .line 260
    check-cast v1, Ljk/D;

    .line 261
    .line 262
    if-eqz v1, :cond_c

    .line 263
    .line 264
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 265
    .line 266
    new-instance v8, Ljava/lang/Integer;

    .line 267
    .line 268
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 269
    .line 270
    .line 271
    goto :goto_4

    .line 272
    :cond_c
    move-object v8, v12

    .line 273
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 274
    .line 275
    sget-object v3, LXj/b;->b:LXj/b;

    .line 276
    .line 277
    new-instance v9, Lx9/j;

    .line 278
    .line 279
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/j;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 280
    .line 281
    .line 282
    iput-object v6, v4, Lx9/k;->a:Ljava/lang/Object;

    .line 283
    .line 284
    iput-object v2, v4, Lx9/k;->b:Ljava/lang/String;

    .line 285
    .line 286
    iput-object v1, v4, Lx9/k;->c:Ljava/lang/Object;

    .line 287
    .line 288
    iput v10, v4, Lx9/k;->f:I

    .line 289
    .line 290
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 294
    if-ne v3, v5, :cond_d

    .line 295
    .line 296
    goto/16 :goto_9

    .line 297
    .line 298
    :cond_d
    :goto_5
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    if-eqz v0, :cond_f

    .line 303
    .line 304
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    if-ne v0, v2, :cond_f

    .line 313
    .line 314
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    .line 316
    .line 317
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 318
    .line 319
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 320
    .line 321
    sget-object v0, LXj/b;->b:LXj/b;

    .line 322
    .line 323
    new-instance v2, Lx9/e1;

    .line 324
    .line 325
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 326
    .line 327
    .line 328
    iput-object v3, v4, Lx9/k;->a:Ljava/lang/Object;

    .line 329
    .line 330
    iput-object v12, v4, Lx9/k;->b:Ljava/lang/String;

    .line 331
    .line 332
    iput-object v12, v4, Lx9/k;->c:Ljava/lang/Object;

    .line 333
    .line 334
    const/4 v1, 0x3

    .line 335
    iput v1, v4, Lx9/k;->f:I

    .line 336
    .line 337
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    if-ne v0, v5, :cond_e

    .line 342
    .line 343
    goto :goto_9

    .line 344
    :cond_e
    move-object/from16 v19, v3

    .line 345
    .line 346
    move-object v3, v0

    .line 347
    move-object/from16 v0, v19

    .line 348
    .line 349
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 350
    .line 351
    return-object v0

    .line 352
    :cond_f
    if-eqz v1, :cond_10

    .line 353
    .line 354
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 355
    .line 356
    .line 357
    :cond_10
    return-object v3

    .line 358
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 359
    .line 360
    .line 361
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 362
    .line 363
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 367
    :goto_8
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_12

    .line 372
    .line 373
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    if-ne v2, v3, :cond_12

    .line 382
    .line 383
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 387
    .line 388
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 389
    .line 390
    sget-object v2, LXj/b;->b:LXj/b;

    .line 391
    .line 392
    new-instance v3, Lx9/e1;

    .line 393
    .line 394
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 395
    .line 396
    .line 397
    iput-object v0, v4, Lx9/k;->a:Ljava/lang/Object;

    .line 398
    .line 399
    iput-object v12, v4, Lx9/k;->b:Ljava/lang/String;

    .line 400
    .line 401
    iput-object v12, v4, Lx9/k;->c:Ljava/lang/Object;

    .line 402
    .line 403
    const/4 v1, 0x4

    .line 404
    iput v1, v4, Lx9/k;->f:I

    .line 405
    .line 406
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    if-ne v3, v5, :cond_11

    .line 411
    .line 412
    :goto_9
    return-object v5

    .line 413
    :cond_11
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 414
    .line 415
    goto :goto_b

    .line 416
    :cond_12
    if-eqz v1, :cond_13

    .line 417
    .line 418
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 419
    .line 420
    .line 421
    :cond_13
    :goto_b
    throw v0
.end method

.method public d(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/m;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/m;

    .line 15
    .line 16
    iget v5, v4, Lx9/m;->f:I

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
    iput v5, v4, Lx9/m;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/m;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/m;-><init>(LE8/g;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/m;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/m;->f:I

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
    iget-object v0, v12, Lx9/m;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/m;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/m;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/m;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/m;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/m;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/m;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/m;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/editorial/"

    .line 137
    .line 138
    const-string v9, "/multiplex/"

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
    iput-object v3, v12, Lx9/m;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/m;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/m;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/m;->f:I

    .line 220
    .line 221
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v0, Ly9/k;

    .line 224
    .line 225
    move-object v2, v8

    .line 226
    const/4 v8, 0x0

    .line 227
    const/4 v11, 0x0

    .line 228
    move-object v7, v1

    .line 229
    move-object v6, v5

    .line 230
    move-object v1, v9

    .line 231
    move-object v9, v10

    .line 232
    move-object/from16 v10, p6

    .line 233
    .line 234
    move-object v5, v0

    .line 235
    const/4 v0, 0x2

    .line 236
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    if-ne v5, v4, :cond_b

    .line 241
    .line 242
    goto/16 :goto_c

    .line 243
    .line 244
    :cond_b
    move-object/from16 v20, v5

    .line 245
    .line 246
    move-object v5, v3

    .line 247
    move-object/from16 v3, v20

    .line 248
    .line 249
    :goto_4
    check-cast v3, Ljk/D;

    .line 250
    .line 251
    if-eqz v3, :cond_c

    .line 252
    .line 253
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 254
    .line 255
    new-instance v8, Ljava/lang/Integer;

    .line 256
    .line 257
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 258
    .line 259
    .line 260
    goto :goto_7

    .line 261
    :goto_5
    move-object v1, v3

    .line 262
    goto/16 :goto_b

    .line 263
    .line 264
    :goto_6
    move-object v1, v3

    .line 265
    goto :goto_a

    .line 266
    :cond_c
    move-object v8, v2

    .line 267
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 268
    .line 269
    sget-object v6, LXj/b;->b:LXj/b;

    .line 270
    .line 271
    new-instance v9, Lx9/l;

    .line 272
    .line 273
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/l;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 274
    .line 275
    .line 276
    iput-object v5, v12, Lx9/m;->a:Ljava/lang/Object;

    .line 277
    .line 278
    iput-object v7, v12, Lx9/m;->b:Ljava/lang/String;

    .line 279
    .line 280
    iput-object v3, v12, Lx9/m;->c:Ljava/lang/Object;

    .line 281
    .line 282
    iput v0, v12, Lx9/m;->f:I

    .line 283
    .line 284
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 288
    if-ne v0, v4, :cond_d

    .line 289
    .line 290
    goto/16 :goto_c

    .line 291
    .line 292
    :cond_d
    move-object v1, v3

    .line 293
    move-object v3, v0

    .line 294
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_f

    .line 299
    .line 300
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    if-ne v0, v6, :cond_f

    .line 309
    .line 310
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 314
    .line 315
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 316
    .line 317
    sget-object v0, LXj/b;->b:LXj/b;

    .line 318
    .line 319
    new-instance v5, Lx9/e1;

    .line 320
    .line 321
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 322
    .line 323
    .line 324
    iput-object v3, v12, Lx9/m;->a:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/m;->b:Ljava/lang/String;

    .line 327
    .line 328
    iput-object v2, v12, Lx9/m;->c:Ljava/lang/Object;

    .line 329
    .line 330
    iput v15, v12, Lx9/m;->f:I

    .line 331
    .line 332
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    if-ne v0, v4, :cond_e

    .line 337
    .line 338
    goto :goto_c

    .line 339
    :cond_e
    move-object/from16 v20, v3

    .line 340
    .line 341
    move-object v3, v0

    .line 342
    move-object/from16 v0, v20

    .line 343
    .line 344
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 345
    .line 346
    return-object v0

    .line 347
    :cond_f
    if-eqz v1, :cond_10

    .line 348
    .line 349
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 350
    .line 351
    .line 352
    :cond_10
    return-object v3

    .line 353
    :catchall_1
    move-exception v0

    .line 354
    goto :goto_5

    .line 355
    :catch_1
    move-exception v0

    .line 356
    goto :goto_6

    .line 357
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 361
    .line 362
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 366
    :catchall_2
    move-exception v0

    .line 367
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-eqz v3, :cond_12

    .line 372
    .line 373
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 378
    .line 379
    .line 380
    move-result-object v6

    .line 381
    if-ne v3, v6, :cond_12

    .line 382
    .line 383
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 387
    .line 388
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 389
    .line 390
    sget-object v3, LXj/b;->b:LXj/b;

    .line 391
    .line 392
    new-instance v5, Lx9/e1;

    .line 393
    .line 394
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 395
    .line 396
    .line 397
    iput-object v0, v12, Lx9/m;->a:Ljava/lang/Object;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/m;->b:Ljava/lang/String;

    .line 400
    .line 401
    iput-object v2, v12, Lx9/m;->c:Ljava/lang/Object;

    .line 402
    .line 403
    iput v14, v12, Lx9/m;->f:I

    .line 404
    .line 405
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    if-ne v3, v4, :cond_11

    .line 410
    .line 411
    :goto_c
    return-object v4

    .line 412
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 413
    .line 414
    goto :goto_e

    .line 415
    :cond_12
    if-eqz v1, :cond_13

    .line 416
    .line 417
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 418
    .line 419
    .line 420
    :cond_13
    :goto_e
    throw v0
.end method

.method public e(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/o;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/o;

    .line 15
    .line 16
    iget v5, v4, Lx9/o;->f:I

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
    iput v5, v4, Lx9/o;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/o;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/o;-><init>(LE8/g;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/o;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/o;->f:I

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
    iget-object v0, v12, Lx9/o;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/o;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/o;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/o;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/o;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/editorial/"

    .line 137
    .line 138
    const-string v9, "/multirooms/"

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
    iput-object v3, v12, Lx9/o;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/o;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/o;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/o;->f:I

    .line 220
    .line 221
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v0, Ly9/k;

    .line 224
    .line 225
    move-object v2, v8

    .line 226
    const/4 v8, 0x0

    .line 227
    const/4 v11, 0x0

    .line 228
    move-object v7, v1

    .line 229
    move-object v6, v5

    .line 230
    move-object v1, v9

    .line 231
    move-object v9, v10

    .line 232
    move-object/from16 v10, p6

    .line 233
    .line 234
    move-object v5, v0

    .line 235
    const/4 v0, 0x2

    .line 236
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    if-ne v5, v4, :cond_b

    .line 241
    .line 242
    goto/16 :goto_c

    .line 243
    .line 244
    :cond_b
    move-object/from16 v20, v5

    .line 245
    .line 246
    move-object v5, v3

    .line 247
    move-object/from16 v3, v20

    .line 248
    .line 249
    :goto_4
    check-cast v3, Ljk/D;

    .line 250
    .line 251
    if-eqz v3, :cond_c

    .line 252
    .line 253
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 254
    .line 255
    new-instance v8, Ljava/lang/Integer;

    .line 256
    .line 257
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 258
    .line 259
    .line 260
    goto :goto_7

    .line 261
    :goto_5
    move-object v1, v3

    .line 262
    goto/16 :goto_b

    .line 263
    .line 264
    :goto_6
    move-object v1, v3

    .line 265
    goto :goto_a

    .line 266
    :cond_c
    move-object v8, v2

    .line 267
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 268
    .line 269
    sget-object v6, LXj/b;->b:LXj/b;

    .line 270
    .line 271
    new-instance v9, Lx9/n;

    .line 272
    .line 273
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/n;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 274
    .line 275
    .line 276
    iput-object v5, v12, Lx9/o;->a:Ljava/lang/Object;

    .line 277
    .line 278
    iput-object v7, v12, Lx9/o;->b:Ljava/lang/String;

    .line 279
    .line 280
    iput-object v3, v12, Lx9/o;->c:Ljava/lang/Object;

    .line 281
    .line 282
    iput v0, v12, Lx9/o;->f:I

    .line 283
    .line 284
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 288
    if-ne v0, v4, :cond_d

    .line 289
    .line 290
    goto/16 :goto_c

    .line 291
    .line 292
    :cond_d
    move-object v1, v3

    .line 293
    move-object v3, v0

    .line 294
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_f

    .line 299
    .line 300
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    if-ne v0, v6, :cond_f

    .line 309
    .line 310
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 314
    .line 315
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 316
    .line 317
    sget-object v0, LXj/b;->b:LXj/b;

    .line 318
    .line 319
    new-instance v5, Lx9/e1;

    .line 320
    .line 321
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 322
    .line 323
    .line 324
    iput-object v3, v12, Lx9/o;->a:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/o;->b:Ljava/lang/String;

    .line 327
    .line 328
    iput-object v2, v12, Lx9/o;->c:Ljava/lang/Object;

    .line 329
    .line 330
    iput v15, v12, Lx9/o;->f:I

    .line 331
    .line 332
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    if-ne v0, v4, :cond_e

    .line 337
    .line 338
    goto :goto_c

    .line 339
    :cond_e
    move-object/from16 v20, v3

    .line 340
    .line 341
    move-object v3, v0

    .line 342
    move-object/from16 v0, v20

    .line 343
    .line 344
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 345
    .line 346
    return-object v0

    .line 347
    :cond_f
    if-eqz v1, :cond_10

    .line 348
    .line 349
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 350
    .line 351
    .line 352
    :cond_10
    return-object v3

    .line 353
    :catchall_1
    move-exception v0

    .line 354
    goto :goto_5

    .line 355
    :catch_1
    move-exception v0

    .line 356
    goto :goto_6

    .line 357
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 361
    .line 362
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 366
    :catchall_2
    move-exception v0

    .line 367
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-eqz v3, :cond_12

    .line 372
    .line 373
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 378
    .line 379
    .line 380
    move-result-object v6

    .line 381
    if-ne v3, v6, :cond_12

    .line 382
    .line 383
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 387
    .line 388
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 389
    .line 390
    sget-object v3, LXj/b;->b:LXj/b;

    .line 391
    .line 392
    new-instance v5, Lx9/e1;

    .line 393
    .line 394
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 395
    .line 396
    .line 397
    iput-object v0, v12, Lx9/o;->a:Ljava/lang/Object;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/o;->b:Ljava/lang/String;

    .line 400
    .line 401
    iput-object v2, v12, Lx9/o;->c:Ljava/lang/Object;

    .line 402
    .line 403
    iput v14, v12, Lx9/o;->f:I

    .line 404
    .line 405
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    if-ne v3, v4, :cond_11

    .line 410
    .line 411
    :goto_c
    return-object v4

    .line 412
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 413
    .line 414
    goto :goto_e

    .line 415
    :cond_12
    if-eqz v1, :cond_13

    .line 416
    .line 417
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 418
    .line 419
    .line 420
    :cond_13
    :goto_e
    throw v0
.end method

.method public f(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/q;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/q;

    .line 15
    .line 16
    iget v5, v4, Lx9/q;->f:I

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
    iput v5, v4, Lx9/q;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/q;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/q;-><init>(LE8/g;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/q;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/q;->f:I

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
    iget-object v0, v12, Lx9/q;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/q;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/q;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/q;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/q;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/q;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/q;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/q;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/editorial/"

    .line 137
    .line 138
    const-string v9, "/groupings"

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
    iput-object v3, v12, Lx9/q;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/q;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/q;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/q;->f:I

    .line 218
    .line 219
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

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
    new-instance v9, Lx9/p;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/p;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/q;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/q;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/q;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/q;->f:I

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
    iput-object v3, v12, Lx9/q;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/q;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/q;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/q;->f:I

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
    iput-object v0, v12, Lx9/q;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/q;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/q;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/q;->f:I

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

.method public g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/s;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/s;

    .line 15
    .line 16
    iget v5, v4, Lx9/s;->f:I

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
    iput v5, v4, Lx9/s;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/s;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/s;-><init>(LE8/g;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/s;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/s;->f:I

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
    iget-object v0, v12, Lx9/s;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/s;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/s;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/s;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/s;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/s;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/s;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/s;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/editorial/"

    .line 137
    .line 138
    const-string v9, "/rooms/"

    .line 139
    .line 140
    move-object/from16 v10, p3

    .line 141
    .line 142
    move-object/from16 v11, p4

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
    if-eqz v1, :cond_7

    .line 160
    .line 161
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    if-eqz v11, :cond_6

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_6
    const-string v11, "User-Agent"

    .line 169
    .line 170
    invoke-interface {v10, v11, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    :cond_7
    :goto_2
    if-eqz v2, :cond_9

    .line 174
    .line 175
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_8

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_8
    const-string v1, "Authorization"

    .line 183
    .line 184
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    :cond_9
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    iput-object v3, v12, Lx9/s;->a:Ljava/lang/Object;

    .line 191
    .line 192
    const-string v1, "GET"

    .line 193
    .line 194
    iput-object v1, v12, Lx9/s;->b:Ljava/lang/String;

    .line 195
    .line 196
    iput-object v9, v12, Lx9/s;->c:Ljava/lang/Object;

    .line 197
    .line 198
    iput v7, v12, Lx9/s;->f:I

    .line 199
    .line 200
    iget-object v0, v0, LE8/g;->a:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v0, Ly9/k;

    .line 203
    .line 204
    move-object v2, v8

    .line 205
    const/4 v8, 0x0

    .line 206
    const/4 v11, 0x0

    .line 207
    move-object v7, v5

    .line 208
    move-object v5, v0

    .line 209
    move v0, v6

    .line 210
    move-object v6, v7

    .line 211
    move-object v7, v1

    .line 212
    move-object v1, v9

    .line 213
    move-object v9, v10

    .line 214
    move-object/from16 v10, p5

    .line 215
    .line 216
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    if-ne v5, v4, :cond_a

    .line 221
    .line 222
    goto/16 :goto_c

    .line 223
    .line 224
    :cond_a
    move-object/from16 v16, v5

    .line 225
    .line 226
    move-object v5, v3

    .line 227
    move-object/from16 v3, v16

    .line 228
    .line 229
    :goto_4
    check-cast v3, Ljk/D;

    .line 230
    .line 231
    if-eqz v3, :cond_b

    .line 232
    .line 233
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 234
    .line 235
    new-instance v8, Ljava/lang/Integer;

    .line 236
    .line 237
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 238
    .line 239
    .line 240
    goto :goto_7

    .line 241
    :goto_5
    move-object v1, v3

    .line 242
    goto/16 :goto_b

    .line 243
    .line 244
    :goto_6
    move-object v1, v3

    .line 245
    goto :goto_a

    .line 246
    :cond_b
    move-object v8, v2

    .line 247
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 248
    .line 249
    sget-object v6, LXj/b;->b:LXj/b;

    .line 250
    .line 251
    new-instance v9, Lx9/r;

    .line 252
    .line 253
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/r;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 254
    .line 255
    .line 256
    iput-object v5, v12, Lx9/s;->a:Ljava/lang/Object;

    .line 257
    .line 258
    iput-object v7, v12, Lx9/s;->b:Ljava/lang/String;

    .line 259
    .line 260
    iput-object v3, v12, Lx9/s;->c:Ljava/lang/Object;

    .line 261
    .line 262
    iput v0, v12, Lx9/s;->f:I

    .line 263
    .line 264
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 268
    if-ne v0, v4, :cond_c

    .line 269
    .line 270
    goto/16 :goto_c

    .line 271
    .line 272
    :cond_c
    move-object v1, v3

    .line 273
    move-object v3, v0

    .line 274
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_e

    .line 279
    .line 280
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    if-ne v0, v6, :cond_e

    .line 289
    .line 290
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 291
    .line 292
    .line 293
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 294
    .line 295
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 296
    .line 297
    sget-object v0, LXj/b;->b:LXj/b;

    .line 298
    .line 299
    new-instance v5, Lx9/e1;

    .line 300
    .line 301
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 302
    .line 303
    .line 304
    iput-object v3, v12, Lx9/s;->a:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v2, v12, Lx9/s;->b:Ljava/lang/String;

    .line 307
    .line 308
    iput-object v2, v12, Lx9/s;->c:Ljava/lang/Object;

    .line 309
    .line 310
    iput v15, v12, Lx9/s;->f:I

    .line 311
    .line 312
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    if-ne v0, v4, :cond_d

    .line 317
    .line 318
    goto :goto_c

    .line 319
    :cond_d
    move-object/from16 v16, v3

    .line 320
    .line 321
    move-object v3, v0

    .line 322
    move-object/from16 v0, v16

    .line 323
    .line 324
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 325
    .line 326
    return-object v0

    .line 327
    :cond_e
    if-eqz v1, :cond_f

    .line 328
    .line 329
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 330
    .line 331
    .line 332
    :cond_f
    return-object v3

    .line 333
    :catchall_1
    move-exception v0

    .line 334
    goto :goto_5

    .line 335
    :catch_1
    move-exception v0

    .line 336
    goto :goto_6

    .line 337
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 341
    .line 342
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 346
    :catchall_2
    move-exception v0

    .line 347
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_11

    .line 352
    .line 353
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    if-ne v3, v6, :cond_11

    .line 362
    .line 363
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 364
    .line 365
    .line 366
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 367
    .line 368
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 369
    .line 370
    sget-object v3, LXj/b;->b:LXj/b;

    .line 371
    .line 372
    new-instance v5, Lx9/e1;

    .line 373
    .line 374
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 375
    .line 376
    .line 377
    iput-object v0, v12, Lx9/s;->a:Ljava/lang/Object;

    .line 378
    .line 379
    iput-object v2, v12, Lx9/s;->b:Ljava/lang/String;

    .line 380
    .line 381
    iput-object v2, v12, Lx9/s;->c:Ljava/lang/Object;

    .line 382
    .line 383
    iput v14, v12, Lx9/s;->f:I

    .line 384
    .line 385
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    if-ne v3, v4, :cond_10

    .line 390
    .line 391
    :goto_c
    return-object v4

    .line 392
    :cond_10
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 393
    .line 394
    goto :goto_e

    .line 395
    :cond_11
    if-eqz v1, :cond_12

    .line 396
    .line 397
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 398
    .line 399
    .line 400
    :cond_12
    :goto_e
    throw v0
.end method
