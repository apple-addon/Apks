.class public final Lx9/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/i;


# instance fields
.field public final a:Ly9/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lx9/P0;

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
    iput-object p1, p0, Lx9/P0;->a:Ly9/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljk/C;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/U;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/U;

    .line 15
    .line 16
    iget v5, v4, Lx9/U;->f:I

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
    iput v5, v4, Lx9/U;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/U;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/U;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/U;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/U;->f:I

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
    iget-object v0, v12, Lx9/U;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/U;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/U;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/U;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/U;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/U;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/U;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/U;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/U;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "POST"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/U;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "POST /v1/me/stations/continuous"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/U;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/U;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/P0;->a:Ly9/k;

    .line 207
    .line 208
    move v0, v6

    .line 209
    const-string v6, "/v1/me/stations/continuous"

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
    move-object/from16 v11, p4

    .line 217
    .line 218
    move-object/from16 v10, p5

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
    new-instance v9, Lx9/T;

    .line 255
    .line 256
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/T;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 257
    .line 258
    .line 259
    iput-object v5, v12, Lx9/U;->a:Ljava/lang/Object;

    .line 260
    .line 261
    iput-object v7, v12, Lx9/U;->b:Ljava/lang/String;

    .line 262
    .line 263
    iput-object v3, v12, Lx9/U;->c:Ljava/lang/Object;

    .line 264
    .line 265
    iput v0, v12, Lx9/U;->f:I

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
    iput-object v0, v12, Lx9/U;->a:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v1, v12, Lx9/U;->b:Ljava/lang/String;

    .line 309
    .line 310
    iput-object v1, v12, Lx9/U;->c:Ljava/lang/Object;

    .line 311
    .line 312
    iput v15, v12, Lx9/U;->f:I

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
    iput-object v0, v12, Lx9/U;->a:Ljava/lang/Object;

    .line 375
    .line 376
    iput-object v1, v12, Lx9/U;->b:Ljava/lang/String;

    .line 377
    .line 378
    iput-object v1, v12, Lx9/U;->c:Ljava/lang/Object;

    .line 379
    .line 380
    iput v14, v12, Lx9/U;->f:I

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

.method public final B(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/A0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/A0;

    .line 15
    .line 16
    iget v5, v4, Lx9/A0;->f:I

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
    iput v5, v4, Lx9/A0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/A0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/A0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/A0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/A0;->f:I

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
    iget-object v0, v12, Lx9/A0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/A0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/A0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/A0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/A0;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/social/"

    .line 137
    .line 138
    const-string v9, "/social-profiles"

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
    iput-object v3, v12, Lx9/A0;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/A0;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/A0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/A0;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/z0;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/z0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/A0;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/A0;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/A0;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/A0;->f:I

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
    iput-object v3, v12, Lx9/A0;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/A0;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/A0;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/A0;->f:I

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
    iput-object v0, v12, Lx9/A0;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/A0;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/A0;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/A0;->f:I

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

.method public final C(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p4

    .line 8
    .line 9
    instance-of v4, v3, Lx9/E0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/E0;

    .line 15
    .line 16
    iget v5, v4, Lx9/E0;->f:I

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
    iput v5, v4, Lx9/E0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/E0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/E0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/E0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/E0;->f:I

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
    iget-object v0, v12, Lx9/E0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/E0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/E0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/E0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/E0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/E0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/E0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/E0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/E0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/E0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/storefront"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/E0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/E0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/P0;->a:Ly9/k;

    .line 207
    .line 208
    const/4 v10, 0x0

    .line 209
    const/4 v11, 0x0

    .line 210
    move v0, v6

    .line 211
    const-string v6, "/v1/me/storefront"

    .line 212
    .line 213
    move-object v7, v8

    .line 214
    const/4 v8, 0x0

    .line 215
    move-object/from16 v18, v7

    .line 216
    .line 217
    move-object v7, v1

    .line 218
    move-object/from16 v1, v18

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
    new-instance v9, Lx9/D0;

    .line 255
    .line 256
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/D0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 257
    .line 258
    .line 259
    iput-object v5, v12, Lx9/E0;->a:Ljava/lang/Object;

    .line 260
    .line 261
    iput-object v7, v12, Lx9/E0;->b:Ljava/lang/String;

    .line 262
    .line 263
    iput-object v3, v12, Lx9/E0;->c:Ljava/lang/Object;

    .line 264
    .line 265
    iput v0, v12, Lx9/E0;->f:I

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
    iput-object v0, v12, Lx9/E0;->a:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v1, v12, Lx9/E0;->b:Ljava/lang/String;

    .line 309
    .line 310
    iput-object v1, v12, Lx9/E0;->c:Ljava/lang/Object;

    .line 311
    .line 312
    iput v15, v12, Lx9/E0;->f:I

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
    iput-object v0, v12, Lx9/E0;->a:Ljava/lang/Object;

    .line 375
    .line 376
    iput-object v1, v12, Lx9/E0;->b:Ljava/lang/String;

    .line 377
    .line 378
    iput-object v1, v12, Lx9/E0;->c:Ljava/lang/Object;

    .line 379
    .line 380
    iput v14, v12, Lx9/E0;->f:I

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

.method public final D(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/I0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/I0;

    .line 15
    .line 16
    iget v5, v4, Lx9/I0;->f:I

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
    iput v5, v4, Lx9/I0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/I0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/I0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/I0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/I0;->f:I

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
    iget-object v0, v12, Lx9/I0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/I0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/I0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/I0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/I0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/I0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/I0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/I0;->a:Ljava/lang/Object;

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
    const-string v9, "/charts"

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
    iput-object v3, v12, Lx9/I0;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/I0;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/I0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/I0;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/H0;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/H0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/I0;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/I0;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/I0;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/I0;->f:I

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
    iput-object v3, v12, Lx9/I0;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/I0;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/I0;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/I0;->f:I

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
    iput-object v0, v12, Lx9/I0;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/I0;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/I0;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/I0;->f:I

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

.method public final E(Ljava/lang/Long;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v3, v2, Lx9/k0;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lx9/k0;

    .line 13
    .line 14
    iget v4, v3, Lx9/k0;->f:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lx9/k0;->f:I

    .line 24
    .line 25
    :goto_0
    move-object v11, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v3, Lx9/k0;

    .line 28
    .line 29
    invoke-direct {v3, v0, v2}, Lx9/k0;-><init>(Lx9/P0;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v2, v11, Lx9/k0;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v4, v11, Lx9/k0;->f:I

    .line 38
    .line 39
    const-string v12, "POST"

    .line 40
    .line 41
    const/4 v13, 0x4

    .line 42
    const/4 v14, 0x3

    .line 43
    const/4 v15, 0x2

    .line 44
    const/4 v5, 0x1

    .line 45
    const/4 v6, 0x0

    .line 46
    if-eqz v4, :cond_5

    .line 47
    .line 48
    if-eq v4, v5, :cond_4

    .line 49
    .line 50
    if-eq v4, v15, :cond_3

    .line 51
    .line 52
    if-eq v4, v14, :cond_2

    .line 53
    .line 54
    if-eq v4, v13, :cond_1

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
    iget-object v0, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Ljava/lang/Throwable;

    .line 67
    .line 68
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_a

    .line 72
    .line 73
    :cond_2
    iget-object v0, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_6

    .line 79
    .line 80
    :cond_3
    iget-object v0, v11, Lx9/k0;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v4, v11, Lx9/k0;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v5, v0

    .line 90
    check-cast v5, Lx9/d1;

    .line 91
    .line 92
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    move-object v0, v2

    .line 96
    move-object v2, v1

    .line 97
    move-object v1, v6

    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object v2, v1

    .line 102
    move-object v1, v6

    .line 103
    goto/16 :goto_8

    .line 104
    .line 105
    :catch_0
    move-exception v0

    .line 106
    move-object v2, v1

    .line 107
    move-object v1, v6

    .line 108
    goto/16 :goto_7

    .line 109
    .line 110
    :cond_4
    iget-object v0, v11, Lx9/k0;->c:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Ljava/lang/String;

    .line 113
    .line 114
    iget-object v1, v11, Lx9/k0;->b:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v4, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v4, Lx9/d1;

    .line 119
    .line 120
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    move-object v5, v4

    .line 124
    move-object v4, v1

    .line 125
    move-object v1, v6

    .line 126
    goto :goto_3

    .line 127
    :cond_5
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 131
    .line 132
    new-instance v8, Ljava/util/LinkedHashMap;

    .line 133
    .line 134
    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 135
    .line 136
    .line 137
    if-eqz p1, :cond_6

    .line 138
    .line 139
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 140
    .line 141
    .line 142
    move-result-wide v9

    .line 143
    const-wide/16 v16, 0x0

    .line 144
    .line 145
    cmp-long v4, v9, v16

    .line 146
    .line 147
    if-lez v4, :cond_6

    .line 148
    .line 149
    const-string v4, "X-Dsid"

    .line 150
    .line 151
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    invoke-interface {v8, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    :cond_6
    if-eqz v1, :cond_8

    .line 159
    .line 160
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    if-eqz v4, :cond_7

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_7
    const-string v4, "User-Agent"

    .line 168
    .line 169
    invoke-interface {v8, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    :cond_8
    :goto_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    iput-object v2, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 176
    .line 177
    move-object v1, v6

    .line 178
    const-string v6, "GET"

    .line 179
    .line 180
    iput-object v6, v11, Lx9/k0;->b:Ljava/lang/String;

    .line 181
    .line 182
    const-string v4, "GET https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv"

    .line 183
    .line 184
    iput-object v4, v11, Lx9/k0;->c:Ljava/lang/Object;

    .line 185
    .line 186
    iput v5, v11, Lx9/k0;->f:I

    .line 187
    .line 188
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 189
    .line 190
    const/4 v9, 0x0

    .line 191
    const/4 v10, 0x0

    .line 192
    const-string v5, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv"

    .line 193
    .line 194
    const/4 v7, 0x1

    .line 195
    move-object/from16 v18, v4

    .line 196
    .line 197
    move-object v4, v0

    .line 198
    move-object/from16 v0, v18

    .line 199
    .line 200
    invoke-virtual/range {v4 .. v11}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    if-ne v4, v3, :cond_9

    .line 205
    .line 206
    goto/16 :goto_9

    .line 207
    .line 208
    :cond_9
    move-object v5, v2

    .line 209
    move-object v2, v4

    .line 210
    move-object v4, v6

    .line 211
    :goto_3
    check-cast v2, Ljk/D;

    .line 212
    .line 213
    if-eqz v2, :cond_a

    .line 214
    .line 215
    :try_start_1
    iget v6, v2, Ljk/D;->d:I

    .line 216
    .line 217
    new-instance v7, Ljava/lang/Integer;

    .line 218
    .line 219
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 220
    .line 221
    .line 222
    move-object v6, v7

    .line 223
    goto :goto_4

    .line 224
    :cond_a
    move-object v6, v1

    .line 225
    :goto_4
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 226
    .line 227
    sget-object v7, LXj/b;->b:LXj/b;

    .line 228
    .line 229
    new-instance v8, Lx9/j0;

    .line 230
    .line 231
    invoke-direct {v8, v2, v0, v6, v1}, Lx9/j0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 232
    .line 233
    .line 234
    iput-object v5, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v4, v11, Lx9/k0;->b:Ljava/lang/String;

    .line 237
    .line 238
    iput-object v2, v11, Lx9/k0;->c:Ljava/lang/Object;

    .line 239
    .line 240
    iput v15, v11, Lx9/k0;->f:I

    .line 241
    .line 242
    invoke-static {v7, v8, v11}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 246
    if-ne v0, v3, :cond_b

    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_b
    :goto_5
    invoke-virtual {v12, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    if-eqz v4, :cond_d

    .line 254
    .line 255
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    if-ne v4, v6, :cond_d

    .line 264
    .line 265
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    sget-object v4, Lx9/d1;->a:Lx9/d1;

    .line 269
    .line 270
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 271
    .line 272
    sget-object v4, LXj/b;->b:LXj/b;

    .line 273
    .line 274
    new-instance v5, Lx9/e1;

    .line 275
    .line 276
    invoke-direct {v5, v2, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 277
    .line 278
    .line 279
    iput-object v0, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 280
    .line 281
    iput-object v1, v11, Lx9/k0;->b:Ljava/lang/String;

    .line 282
    .line 283
    iput-object v1, v11, Lx9/k0;->c:Ljava/lang/Object;

    .line 284
    .line 285
    iput v14, v11, Lx9/k0;->f:I

    .line 286
    .line 287
    invoke-static {v4, v5, v11}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    if-ne v2, v3, :cond_c

    .line 292
    .line 293
    goto :goto_9

    .line 294
    :cond_c
    :goto_6
    check-cast v2, Lkotlin/Unit;

    .line 295
    .line 296
    return-object v0

    .line 297
    :cond_d
    if-eqz v2, :cond_e

    .line 298
    .line 299
    invoke-virtual {v2}, Ljk/D;->close()V

    .line 300
    .line 301
    .line 302
    :cond_e
    return-object v0

    .line 303
    :catchall_1
    move-exception v0

    .line 304
    goto :goto_8

    .line 305
    :catch_1
    move-exception v0

    .line 306
    :goto_7
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 310
    .line 311
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 315
    :goto_8
    invoke-virtual {v12, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v4

    .line 319
    if-eqz v4, :cond_10

    .line 320
    .line 321
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 326
    .line 327
    .line 328
    move-result-object v6

    .line 329
    if-ne v4, v6, :cond_10

    .line 330
    .line 331
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    sget-object v4, Lx9/d1;->a:Lx9/d1;

    .line 335
    .line 336
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 337
    .line 338
    sget-object v4, LXj/b;->b:LXj/b;

    .line 339
    .line 340
    new-instance v5, Lx9/e1;

    .line 341
    .line 342
    invoke-direct {v5, v2, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 343
    .line 344
    .line 345
    iput-object v0, v11, Lx9/k0;->a:Ljava/lang/Object;

    .line 346
    .line 347
    iput-object v1, v11, Lx9/k0;->b:Ljava/lang/String;

    .line 348
    .line 349
    iput-object v1, v11, Lx9/k0;->c:Ljava/lang/Object;

    .line 350
    .line 351
    iput v13, v11, Lx9/k0;->f:I

    .line 352
    .line 353
    invoke-static {v4, v5, v11}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    if-ne v2, v3, :cond_f

    .line 358
    .line 359
    :goto_9
    return-object v3

    .line 360
    :cond_f
    :goto_a
    check-cast v2, Lkotlin/Unit;

    .line 361
    .line 362
    goto :goto_b

    .line 363
    :cond_10
    if-eqz v2, :cond_11

    .line 364
    .line 365
    invoke-virtual {v2}, Ljk/D;->close()V

    .line 366
    .line 367
    .line 368
    :cond_11
    :goto_b
    throw v0
.end method

.method public final a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/P;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/P;

    .line 15
    .line 16
    iget v5, v4, Lx9/P;->f:I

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
    iput v5, v4, Lx9/P;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/P;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/P;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/P;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/P;->f:I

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
    iget-object v0, v12, Lx9/P;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/P;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/P;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/P;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/P;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/P;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/P;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/P;->a:Ljava/lang/Object;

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
    const-string v9, "/apple-curators/"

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
    iput-object v3, v12, Lx9/P;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/P;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/P;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/P;->f:I

    .line 220
    .line 221
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/O;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/O;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/P;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/P;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/P;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/P;->f:I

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
    iput-object v3, v12, Lx9/P;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/P;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/P;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/P;->f:I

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
    iput-object v0, v12, Lx9/P;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/P;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/P;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/P;->f:I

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

.method public final b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/N;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/N;

    .line 15
    .line 16
    iget v5, v4, Lx9/N;->f:I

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
    iput v5, v4, Lx9/N;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/N;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/N;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/N;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/N;->f:I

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
    iget-object v0, v12, Lx9/N;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/N;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/N;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/N;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/N;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/N;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/N;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/N;->a:Ljava/lang/Object;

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
    const-string v9, "/genres"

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
    iput-object v3, v12, Lx9/N;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/N;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/N;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/N;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/M;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/M;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/N;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/N;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/N;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/N;->f:I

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
    iput-object v3, v12, Lx9/N;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/N;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/N;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/N;->f:I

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
    iput-object v0, v12, Lx9/N;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/N;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/N;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/N;->f:I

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

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p5

    .line 8
    .line 9
    instance-of v4, v3, Lx9/g0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/g0;

    .line 15
    .line 16
    iget v5, v4, Lx9/g0;->f:I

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
    iput v5, v4, Lx9/g0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/g0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/g0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/g0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/g0;->f:I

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
    iget-object v0, v12, Lx9/g0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/g0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/g0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/g0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/g0;->a:Ljava/lang/Object;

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
    goto :goto_4

    .line 130
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 134
    .line 135
    const-string v5, "GET "

    .line 136
    .line 137
    move-object/from16 v9, p3

    .line 138
    .line 139
    invoke-static {v5, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 144
    .line 145
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 146
    .line 147
    .line 148
    if-eqz v1, :cond_7

    .line 149
    .line 150
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-eqz v10, :cond_6

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_6
    const-string v10, "User-Agent"

    .line 158
    .line 159
    invoke-interface {v9, v10, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    :cond_7
    :goto_2
    if-eqz v2, :cond_9

    .line 163
    .line 164
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    if-eqz v1, :cond_8

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_8
    const-string v1, "Authorization"

    .line 172
    .line 173
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    :cond_9
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    iput-object v3, v12, Lx9/g0;->a:Ljava/lang/Object;

    .line 180
    .line 181
    const-string v1, "GET"

    .line 182
    .line 183
    iput-object v1, v12, Lx9/g0;->b:Ljava/lang/String;

    .line 184
    .line 185
    iput-object v5, v12, Lx9/g0;->c:Ljava/lang/Object;

    .line 186
    .line 187
    iput v7, v12, Lx9/g0;->f:I

    .line 188
    .line 189
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 190
    .line 191
    move-object v2, v8

    .line 192
    const/4 v8, 0x1

    .line 193
    const/4 v11, 0x0

    .line 194
    move-object/from16 v10, p4

    .line 195
    .line 196
    move-object v7, v1

    .line 197
    move-object v1, v5

    .line 198
    move-object v5, v0

    .line 199
    move v0, v6

    .line 200
    move-object/from16 v6, p3

    .line 201
    .line 202
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    if-ne v5, v4, :cond_a

    .line 207
    .line 208
    goto/16 :goto_c

    .line 209
    .line 210
    :cond_a
    move-object/from16 v16, v5

    .line 211
    .line 212
    move-object v5, v3

    .line 213
    move-object/from16 v3, v16

    .line 214
    .line 215
    :goto_4
    check-cast v3, Ljk/D;

    .line 216
    .line 217
    if-eqz v3, :cond_b

    .line 218
    .line 219
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 220
    .line 221
    new-instance v8, Ljava/lang/Integer;

    .line 222
    .line 223
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 224
    .line 225
    .line 226
    goto :goto_7

    .line 227
    :goto_5
    move-object v1, v3

    .line 228
    goto/16 :goto_b

    .line 229
    .line 230
    :goto_6
    move-object v1, v3

    .line 231
    goto :goto_a

    .line 232
    :cond_b
    move-object v8, v2

    .line 233
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 234
    .line 235
    sget-object v6, LXj/b;->b:LXj/b;

    .line 236
    .line 237
    new-instance v9, Lx9/f0;

    .line 238
    .line 239
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/f0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 240
    .line 241
    .line 242
    iput-object v5, v12, Lx9/g0;->a:Ljava/lang/Object;

    .line 243
    .line 244
    iput-object v7, v12, Lx9/g0;->b:Ljava/lang/String;

    .line 245
    .line 246
    iput-object v3, v12, Lx9/g0;->c:Ljava/lang/Object;

    .line 247
    .line 248
    iput v0, v12, Lx9/g0;->f:I

    .line 249
    .line 250
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 254
    if-ne v0, v4, :cond_c

    .line 255
    .line 256
    goto/16 :goto_c

    .line 257
    .line 258
    :cond_c
    move-object v1, v3

    .line 259
    move-object v3, v0

    .line 260
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_e

    .line 265
    .line 266
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 271
    .line 272
    .line 273
    move-result-object v6

    .line 274
    if-ne v0, v6, :cond_e

    .line 275
    .line 276
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 280
    .line 281
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 282
    .line 283
    sget-object v0, LXj/b;->b:LXj/b;

    .line 284
    .line 285
    new-instance v5, Lx9/e1;

    .line 286
    .line 287
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 288
    .line 289
    .line 290
    iput-object v3, v12, Lx9/g0;->a:Ljava/lang/Object;

    .line 291
    .line 292
    iput-object v2, v12, Lx9/g0;->b:Ljava/lang/String;

    .line 293
    .line 294
    iput-object v2, v12, Lx9/g0;->c:Ljava/lang/Object;

    .line 295
    .line 296
    iput v15, v12, Lx9/g0;->f:I

    .line 297
    .line 298
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    if-ne v0, v4, :cond_d

    .line 303
    .line 304
    goto :goto_c

    .line 305
    :cond_d
    move-object/from16 v16, v3

    .line 306
    .line 307
    move-object v3, v0

    .line 308
    move-object/from16 v0, v16

    .line 309
    .line 310
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 311
    .line 312
    return-object v0

    .line 313
    :cond_e
    if-eqz v1, :cond_f

    .line 314
    .line 315
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 316
    .line 317
    .line 318
    :cond_f
    return-object v3

    .line 319
    :catchall_1
    move-exception v0

    .line 320
    goto :goto_5

    .line 321
    :catch_1
    move-exception v0

    .line 322
    goto :goto_6

    .line 323
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    .line 325
    .line 326
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 327
    .line 328
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 332
    :catchall_2
    move-exception v0

    .line 333
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v3

    .line 337
    if-eqz v3, :cond_11

    .line 338
    .line 339
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    if-ne v3, v6, :cond_11

    .line 348
    .line 349
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 350
    .line 351
    .line 352
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 353
    .line 354
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 355
    .line 356
    sget-object v3, LXj/b;->b:LXj/b;

    .line 357
    .line 358
    new-instance v5, Lx9/e1;

    .line 359
    .line 360
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 361
    .line 362
    .line 363
    iput-object v0, v12, Lx9/g0;->a:Ljava/lang/Object;

    .line 364
    .line 365
    iput-object v2, v12, Lx9/g0;->b:Ljava/lang/String;

    .line 366
    .line 367
    iput-object v2, v12, Lx9/g0;->c:Ljava/lang/Object;

    .line 368
    .line 369
    iput v14, v12, Lx9/g0;->f:I

    .line 370
    .line 371
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    if-ne v3, v4, :cond_10

    .line 376
    .line 377
    :goto_c
    return-object v4

    .line 378
    :cond_10
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 379
    .line 380
    goto :goto_e

    .line 381
    :cond_11
    if-eqz v1, :cond_12

    .line 382
    .line 383
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 384
    .line 385
    .line 386
    :cond_12
    :goto_e
    throw v0
.end method

.method public final d(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/s0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/s0;

    .line 15
    .line 16
    iget v5, v4, Lx9/s0;->f:I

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
    iput v5, v4, Lx9/s0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/s0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/s0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/s0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/s0;->f:I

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
    iget-object v0, v12, Lx9/s0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/s0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/s0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/s0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/s0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/s0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/s0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/s0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/s0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/s0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/play/assets"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/s0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/s0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/P0;->a:Ly9/k;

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
    const-string v6, "/v1/play/assets"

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
    new-instance v9, Lx9/r0;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/r0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/s0;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/s0;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/s0;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/s0;->f:I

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
    iput-object v0, v12, Lx9/s0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/s0;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/s0;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/s0;->f:I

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
    iput-object v0, v12, Lx9/s0;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/s0;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/s0;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/s0;->f:I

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

.method public final e(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/L;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/L;

    .line 15
    .line 16
    iget v5, v4, Lx9/L;->f:I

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
    iput v5, v4, Lx9/L;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/L;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/L;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/L;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/L;->f:I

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
    iget-object v0, v12, Lx9/L;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/L;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/L;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/L;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/L;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/L;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/L;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/L;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/L;->a:Ljava/lang/Object;

    .line 202
    .line 203
    const-string v1, "GET"

    .line 204
    .line 205
    iput-object v1, v12, Lx9/L;->b:Ljava/lang/String;

    .line 206
    .line 207
    iput-object v5, v12, Lx9/L;->c:Ljava/lang/Object;

    .line 208
    .line 209
    iput v7, v12, Lx9/L;->f:I

    .line 210
    .line 211
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 212
    .line 213
    const/4 v10, 0x0

    .line 214
    const/4 v11, 0x0

    .line 215
    move-object v2, v8

    .line 216
    const/4 v8, 0x1

    .line 217
    move-object v7, v1

    .line 218
    move-object v1, v5

    .line 219
    move-object v5, v0

    .line 220
    move v0, v6

    .line 221
    move-object/from16 v6, p4

    .line 222
    .line 223
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    if-ne v5, v4, :cond_b

    .line 228
    .line 229
    goto/16 :goto_c

    .line 230
    .line 231
    :cond_b
    move-object/from16 v18, v5

    .line 232
    .line 233
    move-object v5, v3

    .line 234
    move-object/from16 v3, v18

    .line 235
    .line 236
    :goto_4
    check-cast v3, Ljk/D;

    .line 237
    .line 238
    if-eqz v3, :cond_c

    .line 239
    .line 240
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 241
    .line 242
    new-instance v8, Ljava/lang/Integer;

    .line 243
    .line 244
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_7

    .line 248
    :goto_5
    move-object v1, v3

    .line 249
    goto/16 :goto_b

    .line 250
    .line 251
    :goto_6
    move-object v1, v3

    .line 252
    goto :goto_a

    .line 253
    :cond_c
    move-object v8, v2

    .line 254
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 255
    .line 256
    sget-object v6, LXj/b;->b:LXj/b;

    .line 257
    .line 258
    new-instance v9, Lx9/K;

    .line 259
    .line 260
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/K;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    iput-object v5, v12, Lx9/L;->a:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v7, v12, Lx9/L;->b:Ljava/lang/String;

    .line 266
    .line 267
    iput-object v3, v12, Lx9/L;->c:Ljava/lang/Object;

    .line 268
    .line 269
    iput v0, v12, Lx9/L;->f:I

    .line 270
    .line 271
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 275
    if-ne v0, v4, :cond_d

    .line 276
    .line 277
    goto/16 :goto_c

    .line 278
    .line 279
    :cond_d
    move-object v1, v3

    .line 280
    move-object v3, v0

    .line 281
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_f

    .line 286
    .line 287
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 292
    .line 293
    .line 294
    move-result-object v6

    .line 295
    if-ne v0, v6, :cond_f

    .line 296
    .line 297
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 301
    .line 302
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 303
    .line 304
    sget-object v0, LXj/b;->b:LXj/b;

    .line 305
    .line 306
    new-instance v5, Lx9/e1;

    .line 307
    .line 308
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 309
    .line 310
    .line 311
    iput-object v3, v12, Lx9/L;->a:Ljava/lang/Object;

    .line 312
    .line 313
    iput-object v2, v12, Lx9/L;->b:Ljava/lang/String;

    .line 314
    .line 315
    iput-object v2, v12, Lx9/L;->c:Ljava/lang/Object;

    .line 316
    .line 317
    iput v15, v12, Lx9/L;->f:I

    .line 318
    .line 319
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-ne v0, v4, :cond_e

    .line 324
    .line 325
    goto :goto_c

    .line 326
    :cond_e
    move-object/from16 v18, v3

    .line 327
    .line 328
    move-object v3, v0

    .line 329
    move-object/from16 v0, v18

    .line 330
    .line 331
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 332
    .line 333
    return-object v0

    .line 334
    :cond_f
    if-eqz v1, :cond_10

    .line 335
    .line 336
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 337
    .line 338
    .line 339
    :cond_10
    return-object v3

    .line 340
    :catchall_1
    move-exception v0

    .line 341
    goto :goto_5

    .line 342
    :catch_1
    move-exception v0

    .line 343
    goto :goto_6

    .line 344
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    .line 346
    .line 347
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 348
    .line 349
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 353
    :catchall_2
    move-exception v0

    .line 354
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    if-eqz v3, :cond_12

    .line 359
    .line 360
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    if-ne v3, v6, :cond_12

    .line 369
    .line 370
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 374
    .line 375
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 376
    .line 377
    sget-object v3, LXj/b;->b:LXj/b;

    .line 378
    .line 379
    new-instance v5, Lx9/e1;

    .line 380
    .line 381
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 382
    .line 383
    .line 384
    iput-object v0, v12, Lx9/L;->a:Ljava/lang/Object;

    .line 385
    .line 386
    iput-object v2, v12, Lx9/L;->b:Ljava/lang/String;

    .line 387
    .line 388
    iput-object v2, v12, Lx9/L;->c:Ljava/lang/Object;

    .line 389
    .line 390
    iput v14, v12, Lx9/L;->f:I

    .line 391
    .line 392
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    if-ne v3, v4, :cond_11

    .line 397
    .line 398
    :goto_c
    return-object v4

    .line 399
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 400
    .line 401
    goto :goto_e

    .line 402
    :cond_12
    if-eqz v1, :cond_13

    .line 403
    .line 404
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 405
    .line 406
    .line 407
    :cond_13
    :goto_e
    throw v0
.end method

.method public final f(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/S;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/S;

    .line 15
    .line 16
    iget v5, v4, Lx9/S;->f:I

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
    iput v5, v4, Lx9/S;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/S;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/S;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/S;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/S;->f:I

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
    iget-object v0, v12, Lx9/S;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/S;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/S;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/S;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/S;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/S;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/S;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/S;->a:Ljava/lang/Object;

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
    const-string v9, "/artists/"

    .line 139
    .line 140
    const-string v10, "/default-playable-content"

    .line 141
    .line 142
    move-object/from16 v11, p4

    .line 143
    .line 144
    move-object/from16 v6, p5

    .line 145
    .line 146
    invoke-static {v5, v11, v9, v6, v10}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    const-string v5, "GET "

    .line 151
    .line 152
    invoke-static {v5, v6}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 157
    .line 158
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    move-result-wide v10

    .line 167
    const-wide/16 v16, 0x0

    .line 168
    .line 169
    cmp-long v10, v10, v16

    .line 170
    .line 171
    if-lez v10, :cond_6

    .line 172
    .line 173
    const-string v10, "X-Dsid"

    .line 174
    .line 175
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    invoke-interface {v9, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v10

    .line 188
    if-eqz v10, :cond_7

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_7
    const-string v10, "User-Agent"

    .line 192
    .line 193
    invoke-interface {v9, v10, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    :cond_8
    :goto_2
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
    goto :goto_3

    .line 205
    :cond_9
    const-string v1, "Authorization"

    .line 206
    .line 207
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    iput-object v3, v12, Lx9/S;->a:Ljava/lang/Object;

    .line 214
    .line 215
    const-string v1, "GET"

    .line 216
    .line 217
    iput-object v1, v12, Lx9/S;->b:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v5, v12, Lx9/S;->c:Ljava/lang/Object;

    .line 220
    .line 221
    iput v7, v12, Lx9/S;->f:I

    .line 222
    .line 223
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 224
    .line 225
    const/4 v10, 0x0

    .line 226
    const/4 v11, 0x0

    .line 227
    move-object v2, v8

    .line 228
    const/4 v8, 0x0

    .line 229
    move-object v7, v1

    .line 230
    move-object v1, v5

    .line 231
    move-object v5, v0

    .line 232
    const/4 v0, 0x2

    .line 233
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    if-ne v5, v4, :cond_b

    .line 238
    .line 239
    goto/16 :goto_c

    .line 240
    .line 241
    :cond_b
    move-object/from16 v18, v5

    .line 242
    .line 243
    move-object v5, v3

    .line 244
    move-object/from16 v3, v18

    .line 245
    .line 246
    :goto_4
    check-cast v3, Ljk/D;

    .line 247
    .line 248
    if-eqz v3, :cond_c

    .line 249
    .line 250
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 251
    .line 252
    new-instance v8, Ljava/lang/Integer;

    .line 253
    .line 254
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 255
    .line 256
    .line 257
    goto :goto_7

    .line 258
    :goto_5
    move-object v1, v3

    .line 259
    goto/16 :goto_b

    .line 260
    .line 261
    :goto_6
    move-object v1, v3

    .line 262
    goto :goto_a

    .line 263
    :cond_c
    move-object v8, v2

    .line 264
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 265
    .line 266
    sget-object v6, LXj/b;->b:LXj/b;

    .line 267
    .line 268
    new-instance v9, Lx9/Q;

    .line 269
    .line 270
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/Q;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 271
    .line 272
    .line 273
    iput-object v5, v12, Lx9/S;->a:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v7, v12, Lx9/S;->b:Ljava/lang/String;

    .line 276
    .line 277
    iput-object v3, v12, Lx9/S;->c:Ljava/lang/Object;

    .line 278
    .line 279
    iput v0, v12, Lx9/S;->f:I

    .line 280
    .line 281
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 285
    if-ne v0, v4, :cond_d

    .line 286
    .line 287
    goto/16 :goto_c

    .line 288
    .line 289
    :cond_d
    move-object v1, v3

    .line 290
    move-object v3, v0

    .line 291
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_f

    .line 296
    .line 297
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    if-ne v0, v6, :cond_f

    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 311
    .line 312
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 313
    .line 314
    sget-object v0, LXj/b;->b:LXj/b;

    .line 315
    .line 316
    new-instance v5, Lx9/e1;

    .line 317
    .line 318
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 319
    .line 320
    .line 321
    iput-object v3, v12, Lx9/S;->a:Ljava/lang/Object;

    .line 322
    .line 323
    iput-object v2, v12, Lx9/S;->b:Ljava/lang/String;

    .line 324
    .line 325
    iput-object v2, v12, Lx9/S;->c:Ljava/lang/Object;

    .line 326
    .line 327
    iput v15, v12, Lx9/S;->f:I

    .line 328
    .line 329
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    if-ne v0, v4, :cond_e

    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_e
    move-object/from16 v18, v3

    .line 337
    .line 338
    move-object v3, v0

    .line 339
    move-object/from16 v0, v18

    .line 340
    .line 341
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 342
    .line 343
    return-object v0

    .line 344
    :cond_f
    if-eqz v1, :cond_10

    .line 345
    .line 346
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 347
    .line 348
    .line 349
    :cond_10
    return-object v3

    .line 350
    :catchall_1
    move-exception v0

    .line 351
    goto :goto_5

    .line 352
    :catch_1
    move-exception v0

    .line 353
    goto :goto_6

    .line 354
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 363
    :catchall_2
    move-exception v0

    .line 364
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    if-eqz v3, :cond_12

    .line 369
    .line 370
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 375
    .line 376
    .line 377
    move-result-object v6

    .line 378
    if-ne v3, v6, :cond_12

    .line 379
    .line 380
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 384
    .line 385
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 386
    .line 387
    sget-object v3, LXj/b;->b:LXj/b;

    .line 388
    .line 389
    new-instance v5, Lx9/e1;

    .line 390
    .line 391
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 392
    .line 393
    .line 394
    iput-object v0, v12, Lx9/S;->a:Ljava/lang/Object;

    .line 395
    .line 396
    iput-object v2, v12, Lx9/S;->b:Ljava/lang/String;

    .line 397
    .line 398
    iput-object v2, v12, Lx9/S;->c:Ljava/lang/Object;

    .line 399
    .line 400
    iput v14, v12, Lx9/S;->f:I

    .line 401
    .line 402
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    if-ne v3, v4, :cond_11

    .line 407
    .line 408
    :goto_c
    return-object v4

    .line 409
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 410
    .line 411
    goto :goto_e

    .line 412
    :cond_12
    if-eqz v1, :cond_13

    .line 413
    .line 414
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 415
    .line 416
    .line 417
    :cond_13
    :goto_e
    throw v0
.end method

.method public final g(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/e0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/e0;

    .line 15
    .line 16
    iget v5, v4, Lx9/e0;->f:I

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
    iput v5, v4, Lx9/e0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/e0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/e0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/e0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/e0;->f:I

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
    iget-object v0, v12, Lx9/e0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/e0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/e0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/e0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/e0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/e0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/e0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/e0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/e0;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const-string v1, "GET"

    .line 210
    .line 211
    iput-object v1, v12, Lx9/e0;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v9, v12, Lx9/e0;->c:Ljava/lang/Object;

    .line 214
    .line 215
    iput v7, v12, Lx9/e0;->f:I

    .line 216
    .line 217
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/d0;

    .line 266
    .line 267
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/d0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 268
    .line 269
    .line 270
    iput-object v5, v12, Lx9/e0;->a:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object v7, v12, Lx9/e0;->b:Ljava/lang/String;

    .line 273
    .line 274
    iput-object v3, v12, Lx9/e0;->c:Ljava/lang/Object;

    .line 275
    .line 276
    iput v0, v12, Lx9/e0;->f:I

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
    iput-object v3, v12, Lx9/e0;->a:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v2, v12, Lx9/e0;->b:Ljava/lang/String;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/e0;->c:Ljava/lang/Object;

    .line 323
    .line 324
    iput v15, v12, Lx9/e0;->f:I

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
    iput-object v0, v12, Lx9/e0;->a:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v2, v12, Lx9/e0;->b:Ljava/lang/String;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/e0;->c:Ljava/lang/Object;

    .line 396
    .line 397
    iput v14, v12, Lx9/e0;->f:I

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

.method public final h(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljk/C;Lbi/y;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/H;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/H;

    .line 15
    .line 16
    iget v5, v4, Lx9/H;->f:I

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
    iput v5, v4, Lx9/H;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/H;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/H;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/H;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/H;->f:I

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
    iget-object v0, v12, Lx9/H;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/H;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/H;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/H;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/H;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/H;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/H;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/H;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/me/stations/change-station/"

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
    const-string v9, "POST "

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
    iput-object v3, v12, Lx9/H;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const-string v1, "POST"

    .line 210
    .line 211
    iput-object v1, v12, Lx9/H;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v9, v12, Lx9/H;->c:Ljava/lang/Object;

    .line 214
    .line 215
    iput v7, v12, Lx9/H;->f:I

    .line 216
    .line 217
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 218
    .line 219
    move-object v2, v8

    .line 220
    const/4 v8, 0x0

    .line 221
    move-object/from16 v11, p5

    .line 222
    .line 223
    move-object v7, v1

    .line 224
    move-object v6, v5

    .line 225
    move-object v1, v9

    .line 226
    move-object v9, v10

    .line 227
    move-object/from16 v10, p6

    .line 228
    .line 229
    move-object v5, v0

    .line 230
    const/4 v0, 0x2

    .line 231
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    if-ne v5, v4, :cond_b

    .line 236
    .line 237
    goto/16 :goto_c

    .line 238
    .line 239
    :cond_b
    move-object/from16 v20, v5

    .line 240
    .line 241
    move-object v5, v3

    .line 242
    move-object/from16 v3, v20

    .line 243
    .line 244
    :goto_4
    check-cast v3, Ljk/D;

    .line 245
    .line 246
    if-eqz v3, :cond_c

    .line 247
    .line 248
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 249
    .line 250
    new-instance v8, Ljava/lang/Integer;

    .line 251
    .line 252
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 253
    .line 254
    .line 255
    goto :goto_7

    .line 256
    :goto_5
    move-object v1, v3

    .line 257
    goto/16 :goto_b

    .line 258
    .line 259
    :goto_6
    move-object v1, v3

    .line 260
    goto :goto_a

    .line 261
    :cond_c
    move-object v8, v2

    .line 262
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 263
    .line 264
    sget-object v6, LXj/b;->b:LXj/b;

    .line 265
    .line 266
    new-instance v9, Lx9/G;

    .line 267
    .line 268
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/G;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 269
    .line 270
    .line 271
    iput-object v5, v12, Lx9/H;->a:Ljava/lang/Object;

    .line 272
    .line 273
    iput-object v7, v12, Lx9/H;->b:Ljava/lang/String;

    .line 274
    .line 275
    iput-object v3, v12, Lx9/H;->c:Ljava/lang/Object;

    .line 276
    .line 277
    iput v0, v12, Lx9/H;->f:I

    .line 278
    .line 279
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 283
    if-ne v0, v4, :cond_d

    .line 284
    .line 285
    goto/16 :goto_c

    .line 286
    .line 287
    :cond_d
    move-object v1, v3

    .line 288
    move-object v3, v0

    .line 289
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v0, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v0, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v3, v12, Lx9/H;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v2, v12, Lx9/H;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v2, v12, Lx9/H;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/H;->f:I

    .line 326
    .line 327
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    if-ne v0, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    move-object/from16 v20, v3

    .line 335
    .line 336
    move-object v3, v0

    .line 337
    move-object/from16 v0, v20

    .line 338
    .line 339
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 340
    .line 341
    return-object v0

    .line 342
    :cond_f
    if-eqz v1, :cond_10

    .line 343
    .line 344
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 345
    .line 346
    .line 347
    :cond_10
    return-object v3

    .line 348
    :catchall_1
    move-exception v0

    .line 349
    goto :goto_5

    .line 350
    :catch_1
    move-exception v0

    .line 351
    goto :goto_6

    .line 352
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    .line 354
    .line 355
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 356
    .line 357
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 361
    :catchall_2
    move-exception v0

    .line 362
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    if-eqz v3, :cond_12

    .line 367
    .line 368
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    if-ne v3, v6, :cond_12

    .line 377
    .line 378
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 379
    .line 380
    .line 381
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 382
    .line 383
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 384
    .line 385
    sget-object v3, LXj/b;->b:LXj/b;

    .line 386
    .line 387
    new-instance v5, Lx9/e1;

    .line 388
    .line 389
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 390
    .line 391
    .line 392
    iput-object v0, v12, Lx9/H;->a:Ljava/lang/Object;

    .line 393
    .line 394
    iput-object v2, v12, Lx9/H;->b:Ljava/lang/String;

    .line 395
    .line 396
    iput-object v2, v12, Lx9/H;->c:Ljava/lang/Object;

    .line 397
    .line 398
    iput v14, v12, Lx9/H;->f:I

    .line 399
    .line 400
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    if-ne v3, v4, :cond_11

    .line 405
    .line 406
    :goto_c
    return-object v4

    .line 407
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 408
    .line 409
    goto :goto_e

    .line 410
    :cond_12
    if-eqz v1, :cond_13

    .line 411
    .line 412
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 413
    .line 414
    .line 415
    :cond_13
    :goto_e
    throw v0
.end method

.method public final i(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 17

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
    move-object/from16 v4, p8

    .line 10
    .line 11
    move-object/from16 v5, p11

    .line 12
    .line 13
    instance-of v6, v5, Lx9/q0;

    .line 14
    .line 15
    if-eqz v6, :cond_0

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    check-cast v6, Lx9/q0;

    .line 19
    .line 20
    iget v7, v6, Lx9/q0;->f:I

    .line 21
    .line 22
    const/high16 v8, -0x80000000

    .line 23
    .line 24
    and-int v9, v7, v8

    .line 25
    .line 26
    if-eqz v9, :cond_0

    .line 27
    .line 28
    sub-int/2addr v7, v8

    .line 29
    iput v7, v6, Lx9/q0;->f:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v6, Lx9/q0;

    .line 33
    .line 34
    invoke-direct {v6, v0, v5}, Lx9/q0;-><init>(Lx9/P0;Lgi/c;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-object v5, v6, Lx9/q0;->d:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 40
    .line 41
    iget v8, v6, Lx9/q0;->f:I

    .line 42
    .line 43
    const-string v9, "POST"

    .line 44
    .line 45
    const/4 v10, 0x4

    .line 46
    const/4 v11, 0x3

    .line 47
    const/4 v12, 0x2

    .line 48
    const/4 v13, 0x1

    .line 49
    if-eqz v8, :cond_5

    .line 50
    .line 51
    if-eq v8, v13, :cond_4

    .line 52
    .line 53
    if-eq v8, v12, :cond_3

    .line 54
    .line 55
    if-eq v8, v11, :cond_2

    .line 56
    .line 57
    if-eq v8, v10, :cond_1

    .line 58
    .line 59
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_1
    iget-object v0, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Ljava/lang/Throwable;

    .line 70
    .line 71
    invoke-static {v5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_a

    .line 75
    .line 76
    :cond_2
    iget-object v0, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {v5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_6

    .line 82
    .line 83
    :cond_3
    iget-object v0, v6, Lx9/q0;->c:Ljava/lang/Object;

    .line 84
    .line 85
    move-object v1, v0

    .line 86
    check-cast v1, Ljk/D;

    .line 87
    .line 88
    iget-object v2, v6, Lx9/q0;->b:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v0, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 91
    .line 92
    move-object v3, v0

    .line 93
    check-cast v3, Lx9/d1;

    .line 94
    .line 95
    :try_start_0
    invoke-static {v5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto/16 :goto_8

    .line 102
    .line 103
    :catch_0
    move-exception v0

    .line 104
    goto/16 :goto_7

    .line 105
    .line 106
    :cond_4
    iget-object v0, v6, Lx9/q0;->c:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Ljava/lang/String;

    .line 109
    .line 110
    iget-object v1, v6, Lx9/q0;->b:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v2, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v2, Lx9/d1;

    .line 115
    .line 116
    invoke-static {v5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    move-object v3, v2

    .line 120
    move-object v2, v1

    .line 121
    goto/16 :goto_3

    .line 122
    .line 123
    :cond_5
    invoke-static {v5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-static/range {p10 .. p10}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    new-instance v8, Lkotlin/Pair;

    .line 131
    .line 132
    const-string v15, "action"

    .line 133
    .line 134
    const-string v10, "generate-url"

    .line 135
    .line 136
    invoke-direct {v8, v15, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    new-instance v10, Lkotlin/Pair;

    .line 140
    .line 141
    const-string v15, "assetKind"

    .line 142
    .line 143
    move-object/from16 v11, p5

    .line 144
    .line 145
    invoke-direct {v10, v15, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    new-instance v11, Lkotlin/Pair;

    .line 149
    .line 150
    const-string v15, "backgroundColorScheme"

    .line 151
    .line 152
    move-object/from16 v12, p7

    .line 153
    .line 154
    invoke-direct {v11, v15, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    new-instance v12, Lkotlin/Pair;

    .line 158
    .line 159
    const-string v15, "colorTheme"

    .line 160
    .line 161
    move-object/from16 v14, p9

    .line 162
    .line 163
    invoke-direct {v12, v15, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    filled-new-array {v8, v10, v11, v12}, [Lkotlin/Pair;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    invoke-static {v8}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    invoke-interface {v5, v8}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 175
    .line 176
    .line 177
    if-eqz v3, :cond_6

    .line 178
    .line 179
    const-string v8, "value"

    .line 180
    .line 181
    invoke-interface {v5, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    :cond_6
    if-eqz v4, :cond_7

    .line 185
    .line 186
    const-string v3, "priorYearBackgroundColorScheme"

    .line 187
    .line 188
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_7
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 192
    .line 193
    const-string v4, "/v1/me/music-summaries/"

    .line 194
    .line 195
    const-string v8, "/share-asset"

    .line 196
    .line 197
    move-object/from16 v10, p4

    .line 198
    .line 199
    invoke-static {v4, v10, v8}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    const-string v8, "GET "

    .line 204
    .line 205
    invoke-static {v8, v4}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 210
    .line 211
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 212
    .line 213
    .line 214
    if-eqz p1, :cond_8

    .line 215
    .line 216
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 217
    .line 218
    .line 219
    move-result-wide v11

    .line 220
    const-wide/16 v14, 0x0

    .line 221
    .line 222
    cmp-long v11, v11, v14

    .line 223
    .line 224
    if-lez v11, :cond_8

    .line 225
    .line 226
    const-string v11, "X-Dsid"

    .line 227
    .line 228
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    :cond_8
    if-eqz v1, :cond_a

    .line 236
    .line 237
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 238
    .line 239
    .line 240
    move-result v11

    .line 241
    if-eqz v11, :cond_9

    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_9
    const-string v11, "User-Agent"

    .line 245
    .line 246
    invoke-interface {v10, v11, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    :cond_a
    :goto_1
    if-eqz v2, :cond_c

    .line 250
    .line 251
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-eqz v1, :cond_b

    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_b
    const-string v1, "Authorization"

    .line 259
    .line 260
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    :cond_c
    :goto_2
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    .line 265
    .line 266
    iput-object v3, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 267
    .line 268
    const-string v1, "GET"

    .line 269
    .line 270
    iput-object v1, v6, Lx9/q0;->b:Ljava/lang/String;

    .line 271
    .line 272
    iput-object v8, v6, Lx9/q0;->c:Ljava/lang/Object;

    .line 273
    .line 274
    iput v13, v6, Lx9/q0;->f:I

    .line 275
    .line 276
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 277
    .line 278
    const/4 v2, 0x0

    .line 279
    const/4 v11, 0x0

    .line 280
    move-object/from16 p0, v0

    .line 281
    .line 282
    move-object/from16 p2, v1

    .line 283
    .line 284
    move/from16 p3, v2

    .line 285
    .line 286
    move-object/from16 p1, v4

    .line 287
    .line 288
    move-object/from16 p5, v5

    .line 289
    .line 290
    move-object/from16 p7, v6

    .line 291
    .line 292
    move-object/from16 p4, v10

    .line 293
    .line 294
    move-object/from16 p6, v11

    .line 295
    .line 296
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    move-object/from16 v0, p2

    .line 301
    .line 302
    if-ne v5, v7, :cond_d

    .line 303
    .line 304
    goto/16 :goto_9

    .line 305
    .line 306
    :cond_d
    move-object v2, v0

    .line 307
    move-object v0, v8

    .line 308
    :goto_3
    move-object v1, v5

    .line 309
    check-cast v1, Ljk/D;

    .line 310
    .line 311
    if-eqz v1, :cond_e

    .line 312
    .line 313
    :try_start_1
    iget v4, v1, Ljk/D;->d:I

    .line 314
    .line 315
    new-instance v5, Ljava/lang/Integer;

    .line 316
    .line 317
    invoke-direct {v5, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 318
    .line 319
    .line 320
    goto :goto_4

    .line 321
    :cond_e
    const/4 v5, 0x0

    .line 322
    :goto_4
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 323
    .line 324
    sget-object v4, LXj/b;->b:LXj/b;

    .line 325
    .line 326
    new-instance v8, Lx9/p0;

    .line 327
    .line 328
    const/4 v10, 0x0

    .line 329
    invoke-direct {v8, v1, v0, v5, v10}, Lx9/p0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 330
    .line 331
    .line 332
    iput-object v3, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 333
    .line 334
    iput-object v2, v6, Lx9/q0;->b:Ljava/lang/String;

    .line 335
    .line 336
    iput-object v1, v6, Lx9/q0;->c:Ljava/lang/Object;

    .line 337
    .line 338
    const/4 v0, 0x2

    .line 339
    iput v0, v6, Lx9/q0;->f:I

    .line 340
    .line 341
    invoke-static {v4, v8, v6}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 345
    if-ne v5, v7, :cond_f

    .line 346
    .line 347
    goto/16 :goto_9

    .line 348
    .line 349
    :cond_f
    :goto_5
    invoke-virtual {v9, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-eqz v0, :cond_11

    .line 354
    .line 355
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    if-ne v0, v2, :cond_11

    .line 364
    .line 365
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 366
    .line 367
    .line 368
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 369
    .line 370
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 371
    .line 372
    sget-object v0, LXj/b;->b:LXj/b;

    .line 373
    .line 374
    new-instance v2, Lx9/e1;

    .line 375
    .line 376
    const/4 v10, 0x0

    .line 377
    invoke-direct {v2, v1, v10}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 378
    .line 379
    .line 380
    iput-object v5, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 381
    .line 382
    iput-object v10, v6, Lx9/q0;->b:Ljava/lang/String;

    .line 383
    .line 384
    iput-object v10, v6, Lx9/q0;->c:Ljava/lang/Object;

    .line 385
    .line 386
    const/4 v1, 0x3

    .line 387
    iput v1, v6, Lx9/q0;->f:I

    .line 388
    .line 389
    invoke-static {v0, v2, v6}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    if-ne v0, v7, :cond_10

    .line 394
    .line 395
    goto :goto_9

    .line 396
    :cond_10
    move-object/from16 v16, v5

    .line 397
    .line 398
    move-object v5, v0

    .line 399
    move-object/from16 v0, v16

    .line 400
    .line 401
    :goto_6
    check-cast v5, Lkotlin/Unit;

    .line 402
    .line 403
    return-object v0

    .line 404
    :cond_11
    if-eqz v1, :cond_12

    .line 405
    .line 406
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 407
    .line 408
    .line 409
    :cond_12
    return-object v5

    .line 410
    :goto_7
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 411
    .line 412
    .line 413
    sget-object v4, Lx9/d1;->a:Lx9/d1;

    .line 414
    .line 415
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 419
    :goto_8
    invoke-virtual {v9, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v2

    .line 423
    if-eqz v2, :cond_14

    .line 424
    .line 425
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    if-ne v2, v4, :cond_14

    .line 434
    .line 435
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 436
    .line 437
    .line 438
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 439
    .line 440
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 441
    .line 442
    sget-object v2, LXj/b;->b:LXj/b;

    .line 443
    .line 444
    new-instance v3, Lx9/e1;

    .line 445
    .line 446
    const/4 v10, 0x0

    .line 447
    invoke-direct {v3, v1, v10}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 448
    .line 449
    .line 450
    iput-object v0, v6, Lx9/q0;->a:Ljava/lang/Object;

    .line 451
    .line 452
    iput-object v10, v6, Lx9/q0;->b:Ljava/lang/String;

    .line 453
    .line 454
    iput-object v10, v6, Lx9/q0;->c:Ljava/lang/Object;

    .line 455
    .line 456
    const/4 v1, 0x4

    .line 457
    iput v1, v6, Lx9/q0;->f:I

    .line 458
    .line 459
    invoke-static {v2, v3, v6}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    if-ne v5, v7, :cond_13

    .line 464
    .line 465
    :goto_9
    return-object v7

    .line 466
    :cond_13
    :goto_a
    check-cast v5, Lkotlin/Unit;

    .line 467
    .line 468
    goto :goto_b

    .line 469
    :cond_14
    if-eqz v1, :cond_15

    .line 470
    .line 471
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 472
    .line 473
    .line 474
    :cond_15
    :goto_b
    throw v0
.end method

.method public final j(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/M0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/M0;

    .line 15
    .line 16
    iget v5, v4, Lx9/M0;->f:I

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
    iput v5, v4, Lx9/M0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/M0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/M0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/M0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/M0;->f:I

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
    iget-object v0, v12, Lx9/M0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/M0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/M0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/M0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/M0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/M0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/M0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/M0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/M0;->a:Ljava/lang/Object;

    .line 202
    .line 203
    const-string v1, "GET"

    .line 204
    .line 205
    iput-object v1, v12, Lx9/M0;->b:Ljava/lang/String;

    .line 206
    .line 207
    iput-object v5, v12, Lx9/M0;->c:Ljava/lang/Object;

    .line 208
    .line 209
    iput v7, v12, Lx9/M0;->f:I

    .line 210
    .line 211
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 212
    .line 213
    const/4 v10, 0x0

    .line 214
    const/4 v11, 0x0

    .line 215
    move-object v2, v8

    .line 216
    const/4 v8, 0x1

    .line 217
    move-object v7, v1

    .line 218
    move-object v1, v5

    .line 219
    move-object v5, v0

    .line 220
    move v0, v6

    .line 221
    move-object/from16 v6, p4

    .line 222
    .line 223
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    if-ne v5, v4, :cond_b

    .line 228
    .line 229
    goto/16 :goto_c

    .line 230
    .line 231
    :cond_b
    move-object/from16 v18, v5

    .line 232
    .line 233
    move-object v5, v3

    .line 234
    move-object/from16 v3, v18

    .line 235
    .line 236
    :goto_4
    check-cast v3, Ljk/D;

    .line 237
    .line 238
    if-eqz v3, :cond_c

    .line 239
    .line 240
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 241
    .line 242
    new-instance v8, Ljava/lang/Integer;

    .line 243
    .line 244
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_7

    .line 248
    :goto_5
    move-object v1, v3

    .line 249
    goto/16 :goto_b

    .line 250
    .line 251
    :goto_6
    move-object v1, v3

    .line 252
    goto :goto_a

    .line 253
    :cond_c
    move-object v8, v2

    .line 254
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 255
    .line 256
    sget-object v6, LXj/b;->b:LXj/b;

    .line 257
    .line 258
    new-instance v9, Lx9/L0;

    .line 259
    .line 260
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/L0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    iput-object v5, v12, Lx9/M0;->a:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v7, v12, Lx9/M0;->b:Ljava/lang/String;

    .line 266
    .line 267
    iput-object v3, v12, Lx9/M0;->c:Ljava/lang/Object;

    .line 268
    .line 269
    iput v0, v12, Lx9/M0;->f:I

    .line 270
    .line 271
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 275
    if-ne v0, v4, :cond_d

    .line 276
    .line 277
    goto/16 :goto_c

    .line 278
    .line 279
    :cond_d
    move-object v1, v3

    .line 280
    move-object v3, v0

    .line 281
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_f

    .line 286
    .line 287
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 292
    .line 293
    .line 294
    move-result-object v6

    .line 295
    if-ne v0, v6, :cond_f

    .line 296
    .line 297
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 301
    .line 302
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 303
    .line 304
    sget-object v0, LXj/b;->b:LXj/b;

    .line 305
    .line 306
    new-instance v5, Lx9/e1;

    .line 307
    .line 308
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 309
    .line 310
    .line 311
    iput-object v3, v12, Lx9/M0;->a:Ljava/lang/Object;

    .line 312
    .line 313
    iput-object v2, v12, Lx9/M0;->b:Ljava/lang/String;

    .line 314
    .line 315
    iput-object v2, v12, Lx9/M0;->c:Ljava/lang/Object;

    .line 316
    .line 317
    iput v15, v12, Lx9/M0;->f:I

    .line 318
    .line 319
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-ne v0, v4, :cond_e

    .line 324
    .line 325
    goto :goto_c

    .line 326
    :cond_e
    move-object/from16 v18, v3

    .line 327
    .line 328
    move-object v3, v0

    .line 329
    move-object/from16 v0, v18

    .line 330
    .line 331
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 332
    .line 333
    return-object v0

    .line 334
    :cond_f
    if-eqz v1, :cond_10

    .line 335
    .line 336
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 337
    .line 338
    .line 339
    :cond_10
    return-object v3

    .line 340
    :catchall_1
    move-exception v0

    .line 341
    goto :goto_5

    .line 342
    :catch_1
    move-exception v0

    .line 343
    goto :goto_6

    .line 344
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    .line 346
    .line 347
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 348
    .line 349
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 353
    :catchall_2
    move-exception v0

    .line 354
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    if-eqz v3, :cond_12

    .line 359
    .line 360
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    if-ne v3, v6, :cond_12

    .line 369
    .line 370
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 374
    .line 375
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 376
    .line 377
    sget-object v3, LXj/b;->b:LXj/b;

    .line 378
    .line 379
    new-instance v5, Lx9/e1;

    .line 380
    .line 381
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 382
    .line 383
    .line 384
    iput-object v0, v12, Lx9/M0;->a:Ljava/lang/Object;

    .line 385
    .line 386
    iput-object v2, v12, Lx9/M0;->b:Ljava/lang/String;

    .line 387
    .line 388
    iput-object v2, v12, Lx9/M0;->c:Ljava/lang/Object;

    .line 389
    .line 390
    iput v14, v12, Lx9/M0;->f:I

    .line 391
    .line 392
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    if-ne v3, v4, :cond_11

    .line 397
    .line 398
    :goto_c
    return-object v4

    .line 399
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 400
    .line 401
    goto :goto_e

    .line 402
    :cond_12
    if-eqz v1, :cond_13

    .line 403
    .line 404
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 405
    .line 406
    .line 407
    :cond_13
    :goto_e
    throw v0
.end method

.method public final k(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/C0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/C0;

    .line 15
    .line 16
    iget v5, v4, Lx9/C0;->f:I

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
    iput v5, v4, Lx9/C0;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/C0;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/C0;-><init>(Lx9/P0;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/C0;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/C0;->f:I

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
    iget-object v0, v4, Lx9/C0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/C0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/C0;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/C0;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/C0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/C0;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/C0;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/C0;->a:Ljava/lang/Object;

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
    const-string v13, "/v1/social/"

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
    iput-object v6, v4, Lx9/C0;->a:Ljava/lang/Object;

    .line 214
    .line 215
    const-string v1, "GET"

    .line 216
    .line 217
    iput-object v1, v4, Lx9/C0;->b:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v14, v4, Lx9/C0;->c:Ljava/lang/Object;

    .line 220
    .line 221
    iput v11, v4, Lx9/C0;->f:I

    .line 222
    .line 223
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 224
    .line 225
    const/4 v2, 0x0

    .line 226
    const/4 v8, 0x0

    .line 227
    move-object/from16 p0, v0

    .line 228
    .line 229
    move-object/from16 p2, v1

    .line 230
    .line 231
    move/from16 p3, v2

    .line 232
    .line 233
    move-object/from16 p5, v3

    .line 234
    .line 235
    move-object/from16 p7, v4

    .line 236
    .line 237
    move-object/from16 p6, v8

    .line 238
    .line 239
    move-object/from16 p1, v13

    .line 240
    .line 241
    move-object/from16 p4, v15

    .line 242
    .line 243
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    move-object/from16 v0, p2

    .line 248
    .line 249
    if-ne v3, v5, :cond_b

    .line 250
    .line 251
    goto/16 :goto_9

    .line 252
    .line 253
    :cond_b
    move-object v2, v0

    .line 254
    move-object v0, v14

    .line 255
    :goto_3
    move-object v1, v3

    .line 256
    check-cast v1, Ljk/D;

    .line 257
    .line 258
    if-eqz v1, :cond_c

    .line 259
    .line 260
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 261
    .line 262
    new-instance v8, Ljava/lang/Integer;

    .line 263
    .line 264
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_c
    move-object v8, v12

    .line 269
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 270
    .line 271
    sget-object v3, LXj/b;->b:LXj/b;

    .line 272
    .line 273
    new-instance v9, Lx9/B0;

    .line 274
    .line 275
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/B0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 276
    .line 277
    .line 278
    iput-object v6, v4, Lx9/C0;->a:Ljava/lang/Object;

    .line 279
    .line 280
    iput-object v2, v4, Lx9/C0;->b:Ljava/lang/String;

    .line 281
    .line 282
    iput-object v1, v4, Lx9/C0;->c:Ljava/lang/Object;

    .line 283
    .line 284
    iput v10, v4, Lx9/C0;->f:I

    .line 285
    .line 286
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 290
    if-ne v3, v5, :cond_d

    .line 291
    .line 292
    goto/16 :goto_9

    .line 293
    .line 294
    :cond_d
    :goto_5
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    move-result-object v2

    .line 308
    if-ne v0, v2, :cond_f

    .line 309
    .line 310
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    new-instance v2, Lx9/e1;

    .line 320
    .line 321
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 322
    .line 323
    .line 324
    iput-object v3, v4, Lx9/C0;->a:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v12, v4, Lx9/C0;->b:Ljava/lang/String;

    .line 327
    .line 328
    iput-object v12, v4, Lx9/C0;->c:Ljava/lang/Object;

    .line 329
    .line 330
    const/4 v1, 0x3

    .line 331
    iput v1, v4, Lx9/C0;->f:I

    .line 332
    .line 333
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    if-ne v0, v5, :cond_e

    .line 338
    .line 339
    goto :goto_9

    .line 340
    :cond_e
    move-object/from16 v20, v3

    .line 341
    .line 342
    move-object v3, v0

    .line 343
    move-object/from16 v0, v20

    .line 344
    .line 345
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 346
    .line 347
    return-object v0

    .line 348
    :cond_f
    if-eqz v1, :cond_10

    .line 349
    .line 350
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 351
    .line 352
    .line 353
    :cond_10
    return-object v3

    .line 354
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 363
    :goto_8
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-eqz v2, :cond_12

    .line 368
    .line 369
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    if-ne v2, v3, :cond_12

    .line 378
    .line 379
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 383
    .line 384
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 385
    .line 386
    sget-object v2, LXj/b;->b:LXj/b;

    .line 387
    .line 388
    new-instance v3, Lx9/e1;

    .line 389
    .line 390
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 391
    .line 392
    .line 393
    iput-object v0, v4, Lx9/C0;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v12, v4, Lx9/C0;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v12, v4, Lx9/C0;->c:Ljava/lang/Object;

    .line 398
    .line 399
    const/4 v1, 0x4

    .line 400
    iput v1, v4, Lx9/C0;->f:I

    .line 401
    .line 402
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    if-ne v3, v5, :cond_11

    .line 407
    .line 408
    :goto_9
    return-object v5

    .line 409
    :cond_11
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 410
    .line 411
    goto :goto_b

    .line 412
    :cond_12
    if-eqz v1, :cond_13

    .line 413
    .line 414
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 415
    .line 416
    .line 417
    :cond_13
    :goto_b
    throw v0
.end method

.method public final l(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/i0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/i0;

    .line 15
    .line 16
    iget v5, v4, Lx9/i0;->f:I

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
    iput v5, v4, Lx9/i0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/i0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/i0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/i0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/i0;->f:I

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
    iget-object v0, v12, Lx9/i0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/i0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/i0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/i0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/i0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/i0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/i0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/i0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/i0;->a:Ljava/lang/Object;

    .line 202
    .line 203
    const-string v1, "GET"

    .line 204
    .line 205
    iput-object v1, v12, Lx9/i0;->b:Ljava/lang/String;

    .line 206
    .line 207
    iput-object v5, v12, Lx9/i0;->c:Ljava/lang/Object;

    .line 208
    .line 209
    iput v7, v12, Lx9/i0;->f:I

    .line 210
    .line 211
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 212
    .line 213
    move-object v2, v8

    .line 214
    const/4 v8, 0x1

    .line 215
    const/4 v11, 0x0

    .line 216
    move-object/from16 v10, p5

    .line 217
    .line 218
    move-object v7, v1

    .line 219
    move-object v1, v5

    .line 220
    move-object v5, v0

    .line 221
    move v0, v6

    .line 222
    move-object/from16 v6, p4

    .line 223
    .line 224
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    if-ne v5, v4, :cond_b

    .line 229
    .line 230
    goto/16 :goto_c

    .line 231
    .line 232
    :cond_b
    move-object/from16 v18, v5

    .line 233
    .line 234
    move-object v5, v3

    .line 235
    move-object/from16 v3, v18

    .line 236
    .line 237
    :goto_4
    check-cast v3, Ljk/D;

    .line 238
    .line 239
    if-eqz v3, :cond_c

    .line 240
    .line 241
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 242
    .line 243
    new-instance v8, Ljava/lang/Integer;

    .line 244
    .line 245
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 246
    .line 247
    .line 248
    goto :goto_7

    .line 249
    :goto_5
    move-object v1, v3

    .line 250
    goto/16 :goto_b

    .line 251
    .line 252
    :goto_6
    move-object v1, v3

    .line 253
    goto :goto_a

    .line 254
    :cond_c
    move-object v8, v2

    .line 255
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 256
    .line 257
    sget-object v6, LXj/b;->b:LXj/b;

    .line 258
    .line 259
    new-instance v9, Lx9/h0;

    .line 260
    .line 261
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/h0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 262
    .line 263
    .line 264
    iput-object v5, v12, Lx9/i0;->a:Ljava/lang/Object;

    .line 265
    .line 266
    iput-object v7, v12, Lx9/i0;->b:Ljava/lang/String;

    .line 267
    .line 268
    iput-object v3, v12, Lx9/i0;->c:Ljava/lang/Object;

    .line 269
    .line 270
    iput v0, v12, Lx9/i0;->f:I

    .line 271
    .line 272
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 276
    if-ne v0, v4, :cond_d

    .line 277
    .line 278
    goto/16 :goto_c

    .line 279
    .line 280
    :cond_d
    move-object v1, v3

    .line 281
    move-object v3, v0

    .line 282
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-eqz v0, :cond_f

    .line 287
    .line 288
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    if-ne v0, v6, :cond_f

    .line 297
    .line 298
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 299
    .line 300
    .line 301
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 302
    .line 303
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 304
    .line 305
    sget-object v0, LXj/b;->b:LXj/b;

    .line 306
    .line 307
    new-instance v5, Lx9/e1;

    .line 308
    .line 309
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 310
    .line 311
    .line 312
    iput-object v3, v12, Lx9/i0;->a:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v2, v12, Lx9/i0;->b:Ljava/lang/String;

    .line 315
    .line 316
    iput-object v2, v12, Lx9/i0;->c:Ljava/lang/Object;

    .line 317
    .line 318
    iput v15, v12, Lx9/i0;->f:I

    .line 319
    .line 320
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    if-ne v0, v4, :cond_e

    .line 325
    .line 326
    goto :goto_c

    .line 327
    :cond_e
    move-object/from16 v18, v3

    .line 328
    .line 329
    move-object v3, v0

    .line 330
    move-object/from16 v0, v18

    .line 331
    .line 332
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 333
    .line 334
    return-object v0

    .line 335
    :cond_f
    if-eqz v1, :cond_10

    .line 336
    .line 337
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 338
    .line 339
    .line 340
    :cond_10
    return-object v3

    .line 341
    :catchall_1
    move-exception v0

    .line 342
    goto :goto_5

    .line 343
    :catch_1
    move-exception v0

    .line 344
    goto :goto_6

    .line 345
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 354
    :catchall_2
    move-exception v0

    .line 355
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v3

    .line 359
    if-eqz v3, :cond_12

    .line 360
    .line 361
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    if-ne v3, v6, :cond_12

    .line 370
    .line 371
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 375
    .line 376
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 377
    .line 378
    sget-object v3, LXj/b;->b:LXj/b;

    .line 379
    .line 380
    new-instance v5, Lx9/e1;

    .line 381
    .line 382
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 383
    .line 384
    .line 385
    iput-object v0, v12, Lx9/i0;->a:Ljava/lang/Object;

    .line 386
    .line 387
    iput-object v2, v12, Lx9/i0;->b:Ljava/lang/String;

    .line 388
    .line 389
    iput-object v2, v12, Lx9/i0;->c:Ljava/lang/Object;

    .line 390
    .line 391
    iput v14, v12, Lx9/i0;->f:I

    .line 392
    .line 393
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    if-ne v3, v4, :cond_11

    .line 398
    .line 399
    :goto_c
    return-object v4

    .line 400
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 401
    .line 402
    goto :goto_e

    .line 403
    :cond_12
    if-eqz v1, :cond_13

    .line 404
    .line 405
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 406
    .line 407
    .line 408
    :cond_13
    :goto_e
    throw v0
.end method

.method public final m(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p5

    .line 8
    .line 9
    instance-of v4, v3, Lx9/J;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/J;

    .line 15
    .line 16
    iget v5, v4, Lx9/J;->f:I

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
    iput v5, v4, Lx9/J;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/J;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/J;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/J;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/J;->f:I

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
    iget-object v0, v12, Lx9/J;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/J;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/J;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/J;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/J;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/J;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/J;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/J;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/me/library/import/jobs/"

    .line 138
    .line 139
    move-object/from16 v9, p4

    .line 140
    .line 141
    invoke-static {v5, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    const-string v9, "DELETE "

    .line 146
    .line 147
    invoke-static {v9, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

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
    move-result-wide v16

    .line 162
    const-wide/16 v18, 0x0

    .line 163
    .line 164
    cmp-long v11, v16, v18

    .line 165
    .line 166
    if-lez v11, :cond_6

    .line 167
    .line 168
    const-string v11, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    invoke-interface {v10, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v6

    .line 183
    if-eqz v6, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v6, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v10, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/J;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "DELETE"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/J;->b:Ljava/lang/String;

    .line 213
    .line 214
    iput-object v9, v12, Lx9/J;->c:Ljava/lang/Object;

    .line 215
    .line 216
    iput v7, v12, Lx9/J;->f:I

    .line 217
    .line 218
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 219
    .line 220
    move-object v2, v9

    .line 221
    move-object v9, v10

    .line 222
    const/4 v10, 0x0

    .line 223
    const/4 v11, 0x0

    .line 224
    move-object v6, v8

    .line 225
    const/4 v8, 0x0

    .line 226
    move-object v7, v1

    .line 227
    move-object v1, v6

    .line 228
    move-object v6, v5

    .line 229
    move-object v5, v0

    .line 230
    const/4 v0, 0x2

    .line 231
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    if-ne v5, v4, :cond_b

    .line 236
    .line 237
    goto/16 :goto_c

    .line 238
    .line 239
    :cond_b
    move-object/from16 v20, v5

    .line 240
    .line 241
    move-object v5, v3

    .line 242
    move-object/from16 v3, v20

    .line 243
    .line 244
    :goto_4
    check-cast v3, Ljk/D;

    .line 245
    .line 246
    if-eqz v3, :cond_c

    .line 247
    .line 248
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 249
    .line 250
    new-instance v8, Ljava/lang/Integer;

    .line 251
    .line 252
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 253
    .line 254
    .line 255
    goto :goto_7

    .line 256
    :goto_5
    move-object v2, v7

    .line 257
    goto :goto_b

    .line 258
    :goto_6
    move-object v2, v7

    .line 259
    goto :goto_a

    .line 260
    :cond_c
    move-object v8, v1

    .line 261
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 262
    .line 263
    sget-object v6, LXj/b;->b:LXj/b;

    .line 264
    .line 265
    new-instance v9, Lx9/I;

    .line 266
    .line 267
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/I;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 268
    .line 269
    .line 270
    iput-object v5, v12, Lx9/J;->a:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object v7, v12, Lx9/J;->b:Ljava/lang/String;

    .line 273
    .line 274
    iput-object v3, v12, Lx9/J;->c:Ljava/lang/Object;

    .line 275
    .line 276
    iput v0, v12, Lx9/J;->f:I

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
    move-object v2, v7

    .line 287
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-eqz v2, :cond_f

    .line 292
    .line 293
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    if-ne v2, v6, :cond_f

    .line 302
    .line 303
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 307
    .line 308
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 309
    .line 310
    sget-object v2, LXj/b;->b:LXj/b;

    .line 311
    .line 312
    new-instance v5, Lx9/e1;

    .line 313
    .line 314
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 315
    .line 316
    .line 317
    iput-object v0, v12, Lx9/J;->a:Ljava/lang/Object;

    .line 318
    .line 319
    iput-object v1, v12, Lx9/J;->b:Ljava/lang/String;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/J;->c:Ljava/lang/Object;

    .line 322
    .line 323
    iput v15, v12, Lx9/J;->f:I

    .line 324
    .line 325
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    if-ne v3, v4, :cond_e

    .line 330
    .line 331
    goto :goto_c

    .line 332
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 333
    .line 334
    return-object v0

    .line 335
    :cond_f
    if-eqz v3, :cond_10

    .line 336
    .line 337
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 338
    .line 339
    .line 340
    :cond_10
    return-object v0

    .line 341
    :catchall_1
    move-exception v0

    .line 342
    goto :goto_5

    .line 343
    :catch_1
    move-exception v0

    .line 344
    goto :goto_6

    .line 345
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 354
    :catchall_2
    move-exception v0

    .line 355
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    if-eqz v2, :cond_12

    .line 360
    .line 361
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    if-ne v2, v6, :cond_12

    .line 370
    .line 371
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 375
    .line 376
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 377
    .line 378
    sget-object v2, LXj/b;->b:LXj/b;

    .line 379
    .line 380
    new-instance v5, Lx9/e1;

    .line 381
    .line 382
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 383
    .line 384
    .line 385
    iput-object v0, v12, Lx9/J;->a:Ljava/lang/Object;

    .line 386
    .line 387
    iput-object v1, v12, Lx9/J;->b:Ljava/lang/String;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/J;->c:Ljava/lang/Object;

    .line 390
    .line 391
    iput v14, v12, Lx9/J;->f:I

    .line 392
    .line 393
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    if-ne v3, v4, :cond_11

    .line 398
    .line 399
    :goto_c
    return-object v4

    .line 400
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 401
    .line 402
    goto :goto_e

    .line 403
    :cond_12
    if-eqz v3, :cond_13

    .line 404
    .line 405
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 406
    .line 407
    .line 408
    :cond_13
    :goto_e
    throw v0
.end method

.method public final n(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/u0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/u0;

    .line 15
    .line 16
    iget v5, v4, Lx9/u0;->f:I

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
    iput v5, v4, Lx9/u0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/u0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/u0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/u0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/u0;->f:I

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
    iget-object v0, v12, Lx9/u0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/u0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/u0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/u0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/u0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/u0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/u0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/u0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/u0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/u0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/recent/played/tracks"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/u0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/u0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/P0;->a:Ly9/k;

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
    const-string v6, "/v1/me/recent/played/tracks"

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
    new-instance v9, Lx9/t0;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/t0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/u0;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/u0;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/u0;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/u0;->f:I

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
    iput-object v0, v12, Lx9/u0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/u0;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/u0;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/u0;->f:I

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
    iput-object v0, v12, Lx9/u0;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/u0;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/u0;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/u0;->f:I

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

.method public final o(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/o0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/o0;

    .line 15
    .line 16
    iget v5, v4, Lx9/o0;->f:I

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
    iput v5, v4, Lx9/o0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/o0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/o0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/o0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/o0;->f:I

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
    iget-object v0, v12, Lx9/o0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/o0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/o0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/o0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/o0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/o0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/o0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/o0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/music-summaries/search"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/o0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/o0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/P0;->a:Ly9/k;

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
    const-string v6, "/v1/me/music-summaries/search"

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
    new-instance v9, Lx9/n0;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/n0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/o0;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/o0;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/o0;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/o0;->f:I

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
    iput-object v0, v12, Lx9/o0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/o0;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/o0;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/o0;->f:I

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
    iput-object v0, v12, Lx9/o0;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/o0;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/o0;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/o0;->f:I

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

.method public final p(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/F;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/F;

    .line 15
    .line 16
    iget v5, v4, Lx9/F;->f:I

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
    iput v5, v4, Lx9/F;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/F;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/F;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/F;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/F;->f:I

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
    iget-object v0, v12, Lx9/F;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/F;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/F;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/F;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/F;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/F;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/F;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/F;->a:Ljava/lang/Object;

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
    const-string v9, "/playlist-collaborations/"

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
    iput-object v3, v12, Lx9/F;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/F;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/F;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/F;->f:I

    .line 220
    .line 221
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/E;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/E;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/F;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/F;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/F;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/F;->f:I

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
    iput-object v3, v12, Lx9/F;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/F;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/F;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/F;->f:I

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
    iput-object v0, v12, Lx9/F;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/F;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/F;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/F;->f:I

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

.method public final q(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/w0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/w0;

    .line 15
    .line 16
    iget v5, v4, Lx9/w0;->f:I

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
    iput v5, v4, Lx9/w0;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/w0;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/w0;-><init>(Lx9/P0;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/w0;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/w0;->f:I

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
    iget-object v0, v4, Lx9/w0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/w0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/w0;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/w0;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/w0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/w0;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/w0;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/w0;->a:Ljava/lang/Object;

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
    const-string v14, "/rooms/"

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
    iput-object v6, v4, Lx9/w0;->a:Ljava/lang/Object;

    .line 216
    .line 217
    const-string v1, "GET"

    .line 218
    .line 219
    iput-object v1, v4, Lx9/w0;->b:Ljava/lang/String;

    .line 220
    .line 221
    iput-object v13, v4, Lx9/w0;->c:Ljava/lang/Object;

    .line 222
    .line 223
    iput v11, v4, Lx9/w0;->f:I

    .line 224
    .line 225
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/v0;

    .line 276
    .line 277
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/v0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 278
    .line 279
    .line 280
    iput-object v6, v4, Lx9/w0;->a:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v2, v4, Lx9/w0;->b:Ljava/lang/String;

    .line 283
    .line 284
    iput-object v1, v4, Lx9/w0;->c:Ljava/lang/Object;

    .line 285
    .line 286
    iput v10, v4, Lx9/w0;->f:I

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
    iput-object v3, v4, Lx9/w0;->a:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v12, v4, Lx9/w0;->b:Ljava/lang/String;

    .line 329
    .line 330
    iput-object v12, v4, Lx9/w0;->c:Ljava/lang/Object;

    .line 331
    .line 332
    const/4 v1, 0x3

    .line 333
    iput v1, v4, Lx9/w0;->f:I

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
    iput-object v0, v4, Lx9/w0;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v12, v4, Lx9/w0;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v12, v4, Lx9/w0;->c:Ljava/lang/Object;

    .line 400
    .line 401
    const/4 v1, 0x4

    .line 402
    iput v1, v4, Lx9/w0;->f:I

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

.method public final r(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/c0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/c0;

    .line 15
    .line 16
    iget v5, v4, Lx9/c0;->f:I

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
    iput v5, v4, Lx9/c0;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/c0;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/c0;-><init>(Lx9/P0;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/c0;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/c0;->f:I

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
    iget-object v0, v4, Lx9/c0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/c0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/c0;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/c0;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/c0;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/c0;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/c0;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/c0;->a:Ljava/lang/Object;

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
    iput-object v6, v4, Lx9/c0;->a:Ljava/lang/Object;

    .line 231
    .line 232
    const-string v1, "GET"

    .line 233
    .line 234
    iput-object v1, v4, Lx9/c0;->b:Ljava/lang/String;

    .line 235
    .line 236
    iput-object v14, v4, Lx9/c0;->c:Ljava/lang/Object;

    .line 237
    .line 238
    iput v11, v4, Lx9/c0;->f:I

    .line 239
    .line 240
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 241
    .line 242
    const/4 v2, 0x0

    .line 243
    const/4 v8, 0x0

    .line 244
    move-object/from16 p0, v0

    .line 245
    .line 246
    move-object/from16 p2, v1

    .line 247
    .line 248
    move/from16 p3, v2

    .line 249
    .line 250
    move-object/from16 p5, v3

    .line 251
    .line 252
    move-object/from16 p7, v4

    .line 253
    .line 254
    move-object/from16 p6, v8

    .line 255
    .line 256
    move-object/from16 p1, v13

    .line 257
    .line 258
    move-object/from16 p4, v15

    .line 259
    .line 260
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    move-object/from16 v0, p2

    .line 265
    .line 266
    if-ne v3, v5, :cond_b

    .line 267
    .line 268
    goto/16 :goto_9

    .line 269
    .line 270
    :cond_b
    move-object v2, v0

    .line 271
    move-object v0, v14

    .line 272
    :goto_3
    move-object v1, v3

    .line 273
    check-cast v1, Ljk/D;

    .line 274
    .line 275
    if-eqz v1, :cond_c

    .line 276
    .line 277
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 278
    .line 279
    new-instance v8, Ljava/lang/Integer;

    .line 280
    .line 281
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 282
    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_c
    move-object v8, v12

    .line 286
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 287
    .line 288
    sget-object v3, LXj/b;->b:LXj/b;

    .line 289
    .line 290
    new-instance v9, Lx9/b0;

    .line 291
    .line 292
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/b0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 293
    .line 294
    .line 295
    iput-object v6, v4, Lx9/c0;->a:Ljava/lang/Object;

    .line 296
    .line 297
    iput-object v2, v4, Lx9/c0;->b:Ljava/lang/String;

    .line 298
    .line 299
    iput-object v1, v4, Lx9/c0;->c:Ljava/lang/Object;

    .line 300
    .line 301
    iput v10, v4, Lx9/c0;->f:I

    .line 302
    .line 303
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 307
    if-ne v3, v5, :cond_d

    .line 308
    .line 309
    goto/16 :goto_9

    .line 310
    .line 311
    :cond_d
    :goto_5
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_f

    .line 316
    .line 317
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    if-ne v0, v2, :cond_f

    .line 326
    .line 327
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 328
    .line 329
    .line 330
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 331
    .line 332
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 333
    .line 334
    sget-object v0, LXj/b;->b:LXj/b;

    .line 335
    .line 336
    new-instance v2, Lx9/e1;

    .line 337
    .line 338
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 339
    .line 340
    .line 341
    iput-object v3, v4, Lx9/c0;->a:Ljava/lang/Object;

    .line 342
    .line 343
    iput-object v12, v4, Lx9/c0;->b:Ljava/lang/String;

    .line 344
    .line 345
    iput-object v12, v4, Lx9/c0;->c:Ljava/lang/Object;

    .line 346
    .line 347
    const/4 v1, 0x3

    .line 348
    iput v1, v4, Lx9/c0;->f:I

    .line 349
    .line 350
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    if-ne v0, v5, :cond_e

    .line 355
    .line 356
    goto :goto_9

    .line 357
    :cond_e
    move-object/from16 v20, v3

    .line 358
    .line 359
    move-object v3, v0

    .line 360
    move-object/from16 v0, v20

    .line 361
    .line 362
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 363
    .line 364
    return-object v0

    .line 365
    :cond_f
    if-eqz v1, :cond_10

    .line 366
    .line 367
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 368
    .line 369
    .line 370
    :cond_10
    return-object v3

    .line 371
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 375
    .line 376
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 380
    :goto_8
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v2

    .line 384
    if-eqz v2, :cond_12

    .line 385
    .line 386
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    if-ne v2, v3, :cond_12

    .line 395
    .line 396
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 397
    .line 398
    .line 399
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 400
    .line 401
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 402
    .line 403
    sget-object v2, LXj/b;->b:LXj/b;

    .line 404
    .line 405
    new-instance v3, Lx9/e1;

    .line 406
    .line 407
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 408
    .line 409
    .line 410
    iput-object v0, v4, Lx9/c0;->a:Ljava/lang/Object;

    .line 411
    .line 412
    iput-object v12, v4, Lx9/c0;->b:Ljava/lang/String;

    .line 413
    .line 414
    iput-object v12, v4, Lx9/c0;->c:Ljava/lang/Object;

    .line 415
    .line 416
    const/4 v1, 0x4

    .line 417
    iput v1, v4, Lx9/c0;->f:I

    .line 418
    .line 419
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v3

    .line 423
    if-ne v3, v5, :cond_11

    .line 424
    .line 425
    :goto_9
    return-object v5

    .line 426
    :cond_11
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 427
    .line 428
    goto :goto_b

    .line 429
    :cond_12
    if-eqz v1, :cond_13

    .line 430
    .line 431
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 432
    .line 433
    .line 434
    :cond_13
    :goto_b
    throw v0
.end method

.method public final s(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljk/C;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/O0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/O0;

    .line 15
    .line 16
    iget v5, v4, Lx9/O0;->f:I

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
    iput v5, v4, Lx9/O0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/O0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/O0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/O0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/O0;->f:I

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
    iget-object v0, v12, Lx9/O0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/O0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/O0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/O0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/O0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/O0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/O0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/O0;->a:Ljava/lang/Object;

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
    const-string v9, "/concerns"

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
    const-string v9, "POST "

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
    iput-object v3, v12, Lx9/O0;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "POST"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/O0;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/O0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/O0;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 220
    .line 221
    move-object v2, v8

    .line 222
    const/4 v8, 0x0

    .line 223
    move-object v6, v9

    .line 224
    move-object v9, v10

    .line 225
    const/4 v10, 0x0

    .line 226
    move-object/from16 v11, p5

    .line 227
    .line 228
    move-object v7, v1

    .line 229
    move-object v1, v6

    .line 230
    move-object v6, v5

    .line 231
    move-object v5, v0

    .line 232
    const/4 v0, 0x2

    .line 233
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    if-ne v5, v4, :cond_b

    .line 238
    .line 239
    goto/16 :goto_c

    .line 240
    .line 241
    :cond_b
    move-object/from16 v20, v5

    .line 242
    .line 243
    move-object v5, v3

    .line 244
    move-object/from16 v3, v20

    .line 245
    .line 246
    :goto_4
    check-cast v3, Ljk/D;

    .line 247
    .line 248
    if-eqz v3, :cond_c

    .line 249
    .line 250
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 251
    .line 252
    new-instance v8, Ljava/lang/Integer;

    .line 253
    .line 254
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 255
    .line 256
    .line 257
    goto :goto_7

    .line 258
    :goto_5
    move-object v1, v3

    .line 259
    goto/16 :goto_b

    .line 260
    .line 261
    :goto_6
    move-object v1, v3

    .line 262
    goto :goto_a

    .line 263
    :cond_c
    move-object v8, v2

    .line 264
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 265
    .line 266
    sget-object v6, LXj/b;->b:LXj/b;

    .line 267
    .line 268
    new-instance v9, Lx9/N0;

    .line 269
    .line 270
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/N0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 271
    .line 272
    .line 273
    iput-object v5, v12, Lx9/O0;->a:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v7, v12, Lx9/O0;->b:Ljava/lang/String;

    .line 276
    .line 277
    iput-object v3, v12, Lx9/O0;->c:Ljava/lang/Object;

    .line 278
    .line 279
    iput v0, v12, Lx9/O0;->f:I

    .line 280
    .line 281
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 285
    if-ne v0, v4, :cond_d

    .line 286
    .line 287
    goto/16 :goto_c

    .line 288
    .line 289
    :cond_d
    move-object v1, v3

    .line 290
    move-object v3, v0

    .line 291
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_f

    .line 296
    .line 297
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    if-ne v0, v6, :cond_f

    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 311
    .line 312
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 313
    .line 314
    sget-object v0, LXj/b;->b:LXj/b;

    .line 315
    .line 316
    new-instance v5, Lx9/e1;

    .line 317
    .line 318
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 319
    .line 320
    .line 321
    iput-object v3, v12, Lx9/O0;->a:Ljava/lang/Object;

    .line 322
    .line 323
    iput-object v2, v12, Lx9/O0;->b:Ljava/lang/String;

    .line 324
    .line 325
    iput-object v2, v12, Lx9/O0;->c:Ljava/lang/Object;

    .line 326
    .line 327
    iput v15, v12, Lx9/O0;->f:I

    .line 328
    .line 329
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    if-ne v0, v4, :cond_e

    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_e
    move-object/from16 v20, v3

    .line 337
    .line 338
    move-object v3, v0

    .line 339
    move-object/from16 v0, v20

    .line 340
    .line 341
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 342
    .line 343
    return-object v0

    .line 344
    :cond_f
    if-eqz v1, :cond_10

    .line 345
    .line 346
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 347
    .line 348
    .line 349
    :cond_10
    return-object v3

    .line 350
    :catchall_1
    move-exception v0

    .line 351
    goto :goto_5

    .line 352
    :catch_1
    move-exception v0

    .line 353
    goto :goto_6

    .line 354
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 363
    :catchall_2
    move-exception v0

    .line 364
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    if-eqz v3, :cond_12

    .line 369
    .line 370
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 375
    .line 376
    .line 377
    move-result-object v6

    .line 378
    if-ne v3, v6, :cond_12

    .line 379
    .line 380
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 384
    .line 385
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 386
    .line 387
    sget-object v3, LXj/b;->b:LXj/b;

    .line 388
    .line 389
    new-instance v5, Lx9/e1;

    .line 390
    .line 391
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 392
    .line 393
    .line 394
    iput-object v0, v12, Lx9/O0;->a:Ljava/lang/Object;

    .line 395
    .line 396
    iput-object v2, v12, Lx9/O0;->b:Ljava/lang/String;

    .line 397
    .line 398
    iput-object v2, v12, Lx9/O0;->c:Ljava/lang/Object;

    .line 399
    .line 400
    iput v14, v12, Lx9/O0;->f:I

    .line 401
    .line 402
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    if-ne v3, v4, :cond_11

    .line 407
    .line 408
    :goto_c
    return-object v4

    .line 409
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 410
    .line 411
    goto :goto_e

    .line 412
    :cond_12
    if-eqz v1, :cond_13

    .line 413
    .line 414
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 415
    .line 416
    .line 417
    :cond_13
    :goto_e
    throw v0
.end method

.method public final t(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/K0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/K0;

    .line 15
    .line 16
    iget v5, v4, Lx9/K0;->f:I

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
    iput v5, v4, Lx9/K0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/K0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/K0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/K0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/K0;->f:I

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
    iget-object v0, v12, Lx9/K0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/K0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/K0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/K0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/K0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/K0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/K0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/K0;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/me/library/import/jobs/"

    .line 137
    .line 138
    const-string v9, "/progress"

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
    iput-object v3, v12, Lx9/K0;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/K0;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/K0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/K0;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/J0;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/J0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/K0;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/K0;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/K0;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/K0;->f:I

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
    iput-object v3, v12, Lx9/K0;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/K0;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/K0;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/K0;->f:I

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
    iput-object v0, v12, Lx9/K0;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/K0;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/K0;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/K0;->f:I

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

.method public final u(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/a0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/a0;

    .line 15
    .line 16
    iget v5, v4, Lx9/a0;->f:I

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
    iput v5, v4, Lx9/a0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/a0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/a0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/a0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/a0;->f:I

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
    iget-object v0, v12, Lx9/a0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/a0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/a0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/a0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/a0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/a0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/a0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/a0;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/concerts/"

    .line 137
    .line 138
    const-string v9, "/hub"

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
    iput-object v3, v12, Lx9/a0;->a:Ljava/lang/Object;

    .line 210
    .line 211
    const-string v1, "GET"

    .line 212
    .line 213
    iput-object v1, v12, Lx9/a0;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v9, v12, Lx9/a0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v7, v12, Lx9/a0;->f:I

    .line 218
    .line 219
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/Z;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/Z;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/a0;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/a0;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/a0;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/a0;->f:I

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
    iput-object v3, v12, Lx9/a0;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/a0;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/a0;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/a0;->f:I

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
    iput-object v0, v12, Lx9/a0;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/a0;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/a0;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/a0;->f:I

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

.method public final v(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/m0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/m0;

    .line 15
    .line 16
    iget v5, v4, Lx9/m0;->f:I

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
    iput v5, v4, Lx9/m0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/m0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/m0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/m0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/m0;->f:I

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
    iget-object v0, v12, Lx9/m0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/m0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/m0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/m0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/m0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/m0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/m0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/m0;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/me/music-summaries/"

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
    iput-object v3, v12, Lx9/m0;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const-string v1, "GET"

    .line 210
    .line 211
    iput-object v1, v12, Lx9/m0;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v9, v12, Lx9/m0;->c:Ljava/lang/Object;

    .line 214
    .line 215
    iput v7, v12, Lx9/m0;->f:I

    .line 216
    .line 217
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/l0;

    .line 266
    .line 267
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/l0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 268
    .line 269
    .line 270
    iput-object v5, v12, Lx9/m0;->a:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object v7, v12, Lx9/m0;->b:Ljava/lang/String;

    .line 273
    .line 274
    iput-object v3, v12, Lx9/m0;->c:Ljava/lang/Object;

    .line 275
    .line 276
    iput v0, v12, Lx9/m0;->f:I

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
    iput-object v3, v12, Lx9/m0;->a:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v2, v12, Lx9/m0;->b:Ljava/lang/String;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/m0;->c:Ljava/lang/Object;

    .line 323
    .line 324
    iput v15, v12, Lx9/m0;->f:I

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
    iput-object v0, v12, Lx9/m0;->a:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v2, v12, Lx9/m0;->b:Ljava/lang/String;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/m0;->c:Ljava/lang/Object;

    .line 396
    .line 397
    iput v14, v12, Lx9/m0;->f:I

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

.method public final w(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/Y;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/Y;

    .line 15
    .line 16
    iget v5, v4, Lx9/Y;->f:I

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
    iput v5, v4, Lx9/Y;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/Y;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/Y;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/Y;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/Y;->f:I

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
    iget-object v0, v12, Lx9/Y;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Y;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Y;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/Y;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/Y;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Y;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/Y;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/Y;->a:Ljava/lang/Object;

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
    const-string v9, "/concerts/"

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
    iput-object v3, v12, Lx9/Y;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/Y;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/Y;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/Y;->f:I

    .line 220
    .line 221
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/X;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/X;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/Y;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/Y;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/Y;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/Y;->f:I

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
    iput-object v3, v12, Lx9/Y;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/Y;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/Y;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/Y;->f:I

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
    iput-object v0, v12, Lx9/Y;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/Y;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/Y;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/Y;->f:I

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

.method public final x(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p7

    .line 8
    .line 9
    instance-of v4, v3, Lx9/G0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/G0;

    .line 15
    .line 16
    iget v5, v4, Lx9/G0;->f:I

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
    iput v5, v4, Lx9/G0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/G0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/G0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/G0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/G0;->f:I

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
    iget-object v0, v12, Lx9/G0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/G0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/G0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/G0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/G0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/G0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/G0;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/G0;->a:Ljava/lang/Object;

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
    const-string v9, "/songs/"

    .line 139
    .line 140
    const-string v10, "/syllable-lyrics"

    .line 141
    .line 142
    move-object/from16 v11, p4

    .line 143
    .line 144
    move-object/from16 v6, p5

    .line 145
    .line 146
    invoke-static {v5, v11, v9, v6, v10}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    const-string v5, "GET "

    .line 151
    .line 152
    invoke-static {v5, v6}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 157
    .line 158
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    move-result-wide v10

    .line 167
    const-wide/16 v16, 0x0

    .line 168
    .line 169
    cmp-long v10, v10, v16

    .line 170
    .line 171
    if-lez v10, :cond_6

    .line 172
    .line 173
    const-string v10, "X-Dsid"

    .line 174
    .line 175
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    invoke-interface {v9, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v10

    .line 188
    if-eqz v10, :cond_7

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_7
    const-string v10, "User-Agent"

    .line 192
    .line 193
    invoke-interface {v9, v10, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    :cond_8
    :goto_2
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
    goto :goto_3

    .line 205
    :cond_9
    const-string v1, "Authorization"

    .line 206
    .line 207
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    iput-object v3, v12, Lx9/G0;->a:Ljava/lang/Object;

    .line 214
    .line 215
    const-string v1, "GET"

    .line 216
    .line 217
    iput-object v1, v12, Lx9/G0;->b:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v5, v12, Lx9/G0;->c:Ljava/lang/Object;

    .line 220
    .line 221
    iput v7, v12, Lx9/G0;->f:I

    .line 222
    .line 223
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

    .line 224
    .line 225
    move-object v2, v8

    .line 226
    const/4 v8, 0x0

    .line 227
    const/4 v11, 0x0

    .line 228
    move-object/from16 v10, p6

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object v1, v5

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
    move-object/from16 v18, v5

    .line 243
    .line 244
    move-object v5, v3

    .line 245
    move-object/from16 v3, v18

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
    new-instance v9, Lx9/F0;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/F0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/G0;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/G0;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/G0;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/G0;->f:I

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
    iput-object v3, v12, Lx9/G0;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/G0;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/G0;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/G0;->f:I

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
    move-object/from16 v18, v3

    .line 338
    .line 339
    move-object v3, v0

    .line 340
    move-object/from16 v0, v18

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
    iput-object v0, v12, Lx9/G0;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/G0;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/G0;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/G0;->f:I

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

.method public final y(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/W;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/W;

    .line 15
    .line 16
    iget v5, v4, Lx9/W;->f:I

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
    iput v5, v4, Lx9/W;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/W;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/W;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/W;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/W;->f:I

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
    iget-object v0, v12, Lx9/W;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/W;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/W;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/W;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/W;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/W;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/W;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/W;->a:Ljava/lang/Object;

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
    const-string v9, "/playlists/"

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
    iput-object v3, v12, Lx9/W;->a:Ljava/lang/Object;

    .line 212
    .line 213
    const-string v1, "GET"

    .line 214
    .line 215
    iput-object v1, v12, Lx9/W;->b:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v9, v12, Lx9/W;->c:Ljava/lang/Object;

    .line 218
    .line 219
    iput v7, v12, Lx9/W;->f:I

    .line 220
    .line 221
    iget-object v0, v0, Lx9/P0;->a:Ly9/k;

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
    new-instance v9, Lx9/V;

    .line 270
    .line 271
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/V;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    iput-object v5, v12, Lx9/W;->a:Ljava/lang/Object;

    .line 275
    .line 276
    iput-object v7, v12, Lx9/W;->b:Ljava/lang/String;

    .line 277
    .line 278
    iput-object v3, v12, Lx9/W;->c:Ljava/lang/Object;

    .line 279
    .line 280
    iput v0, v12, Lx9/W;->f:I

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
    iput-object v3, v12, Lx9/W;->a:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/W;->b:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v2, v12, Lx9/W;->c:Ljava/lang/Object;

    .line 327
    .line 328
    iput v15, v12, Lx9/W;->f:I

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
    iput-object v0, v12, Lx9/W;->a:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/W;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v2, v12, Lx9/W;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput v14, v12, Lx9/W;->f:I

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

.method public final z(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/y0;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/y0;

    .line 15
    .line 16
    iget v5, v4, Lx9/y0;->f:I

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
    iput v5, v4, Lx9/y0;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/y0;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/y0;-><init>(Lx9/P0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/y0;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/y0;->f:I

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
    iget-object v0, v12, Lx9/y0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/y0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/y0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/y0;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/y0;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/y0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/y0;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/y0;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/y0;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/y0;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/social/badging-map"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/y0;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/y0;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/P0;->a:Ly9/k;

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
    const-string v6, "/v1/social/badging-map"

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
    new-instance v9, Lx9/x0;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/x0;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/y0;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/y0;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/y0;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/y0;->f:I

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
    iput-object v0, v12, Lx9/y0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/y0;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/y0;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/y0;->f:I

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
    iput-object v0, v12, Lx9/y0;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/y0;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/y0;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/y0;->f:I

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
