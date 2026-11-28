.class public final Lx9/Z1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/n;


# instance fields
.field public final a:Ly9/k;


# direct methods
.method public constructor <init>(Ly9/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx9/Z1;->a:Ly9/k;

    .line 5
    .line 6
    return-void
.end method

.method public static o(Ljava/util/List;)Ljava/lang/String;
    .locals 6

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Ljava/lang/Iterable;

    .line 3
    .line 4
    new-instance v4, LEc/a;

    .line 5
    .line 6
    const/4 p0, 0x5

    .line 7
    invoke-direct {v4, p0}, LEc/a;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const-string v1, ","

    .line 13
    .line 14
    const/16 v5, 0x1e

    .line 15
    .line 16
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string v0, "{\"data\":["

    .line 21
    .line 22
    const-string v1, "]}"

    .line 23
    .line 24
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/Q1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/Q1;

    .line 15
    .line 16
    iget v5, v4, Lx9/Q1;->f:I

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
    iput v5, v4, Lx9/Q1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/Q1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/Q1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/Q1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/Q1;->f:I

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
    iget-object v0, v12, Lx9/Q1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Q1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Q1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/Q1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/Q1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Q1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/Q1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/Q1;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/Q1;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/Q1;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/social/profile"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/Q1;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/Q1;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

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
    const-string v6, "/v1/me/social/profile"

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
    new-instance v9, Lx9/P1;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/P1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/Q1;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/Q1;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/Q1;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/Q1;->f:I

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
    iput-object v0, v12, Lx9/Q1;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/Q1;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/Q1;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/Q1;->f:I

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
    iput-object v0, v12, Lx9/Q1;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/Q1;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/Q1;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/Q1;->f:I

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

.method public final b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/S1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/S1;

    .line 15
    .line 16
    iget v5, v4, Lx9/S1;->f:I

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
    iput v5, v4, Lx9/S1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/S1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/S1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/S1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/S1;->f:I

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
    iget-object v0, v12, Lx9/S1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/S1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/S1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/S1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/S1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/S1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/S1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/S1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    cmp-long v5, v16, v18

    .line 165
    .line 166
    if-lez v5, :cond_6

    .line 167
    .line 168
    const-string v5, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v5

    .line 183
    if-eqz v5, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v5, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/S1;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "DELETE"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/S1;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "DELETE /v1/me/social/profile/blocked-profiles"

    .line 215
    .line 216
    iput-object v2, v12, Lx9/S1;->c:Ljava/lang/Object;

    .line 217
    .line 218
    iput v7, v12, Lx9/S1;->f:I

    .line 219
    .line 220
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 221
    .line 222
    move-object v7, v8

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move v0, v6

    .line 226
    const-string v6, "/v1/me/social/profile/blocked-profiles"

    .line 227
    .line 228
    move-object/from16 v20, v7

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object/from16 v1, v20

    .line 232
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
    move-object v2, v7

    .line 259
    goto :goto_b

    .line 260
    :goto_6
    move-object v2, v7

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v1

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/R1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/R1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/S1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/S1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/S1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/S1;->f:I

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
    move-object v2, v7

    .line 289
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v2, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v12, Lx9/S1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/S1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v1, v12, Lx9/S1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/S1;->f:I

    .line 326
    .line 327
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    if-ne v3, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v3, :cond_10

    .line 338
    .line 339
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v2, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v2, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/S1;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/S1;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v1, v12, Lx9/S1;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/S1;->f:I

    .line 394
    .line 395
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 406
    .line 407
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public final c(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/G1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/G1;

    .line 15
    .line 16
    iget v5, v4, Lx9/G1;->f:I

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
    iput v5, v4, Lx9/G1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/G1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/G1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/G1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/G1;->f:I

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
    iget-object v0, v12, Lx9/G1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/G1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/G1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/G1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/G1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/G1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/G1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/G1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    cmp-long v5, v16, v18

    .line 165
    .line 166
    if-lez v5, :cond_6

    .line 167
    .line 168
    const-string v5, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v5

    .line 183
    if-eqz v5, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v5, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/G1;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "DELETE"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/G1;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "DELETE /v1/me/social/profile/pending-followers"

    .line 215
    .line 216
    iput-object v2, v12, Lx9/G1;->c:Ljava/lang/Object;

    .line 217
    .line 218
    iput v7, v12, Lx9/G1;->f:I

    .line 219
    .line 220
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 221
    .line 222
    move-object v7, v8

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move v0, v6

    .line 226
    const-string v6, "/v1/me/social/profile/pending-followers"

    .line 227
    .line 228
    move-object/from16 v20, v7

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object/from16 v1, v20

    .line 232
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
    move-object v2, v7

    .line 259
    goto :goto_b

    .line 260
    :goto_6
    move-object v2, v7

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v1

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/F1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/F1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/G1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/G1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/G1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/G1;->f:I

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
    move-object v2, v7

    .line 289
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v2, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v12, Lx9/G1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/G1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v1, v12, Lx9/G1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/G1;->f:I

    .line 326
    .line 327
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    if-ne v3, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v3, :cond_10

    .line 338
    .line 339
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v2, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v2, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/G1;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/G1;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v1, v12, Lx9/G1;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/G1;->f:I

    .line 394
    .line 395
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 406
    .line 407
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public final d(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/C1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/C1;

    .line 15
    .line 16
    iget v5, v4, Lx9/C1;->f:I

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
    iput v5, v4, Lx9/C1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/C1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/C1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/C1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/C1;->f:I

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
    iget-object v0, v12, Lx9/C1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/C1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/C1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/C1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/C1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/C1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/C1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/C1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    cmp-long v5, v16, v18

    .line 165
    .line 166
    if-lez v5, :cond_6

    .line 167
    .line 168
    const-string v5, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v5

    .line 183
    if-eqz v5, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v5, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/C1;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "DELETE"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/C1;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "DELETE /v1/me/social/profile/pending-followees"

    .line 215
    .line 216
    iput-object v2, v12, Lx9/C1;->c:Ljava/lang/Object;

    .line 217
    .line 218
    iput v7, v12, Lx9/C1;->f:I

    .line 219
    .line 220
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 221
    .line 222
    move-object v7, v8

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move v0, v6

    .line 226
    const-string v6, "/v1/me/social/profile/pending-followees"

    .line 227
    .line 228
    move-object/from16 v20, v7

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object/from16 v1, v20

    .line 232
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
    move-object v2, v7

    .line 259
    goto :goto_b

    .line 260
    :goto_6
    move-object v2, v7

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v1

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/B1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/B1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/C1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/C1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/C1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/C1;->f:I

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
    move-object v2, v7

    .line 289
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v2, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v12, Lx9/C1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/C1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v1, v12, Lx9/C1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/C1;->f:I

    .line 326
    .line 327
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    if-ne v3, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v3, :cond_10

    .line 338
    .line 339
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v2, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v2, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/C1;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/C1;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v1, v12, Lx9/C1;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/C1;->f:I

    .line 394
    .line 395
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 406
    .line 407
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public final e(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/Y1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/Y1;

    .line 15
    .line 16
    iget v5, v4, Lx9/Y1;->f:I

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
    iput v5, v4, Lx9/Y1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/Y1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/Y1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/Y1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/Y1;->f:I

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
    iget-object v0, v12, Lx9/Y1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Y1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Y1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/Y1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/Y1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/Y1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/Y1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/Y1;->a:Ljava/lang/Object;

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
    invoke-interface/range {p5 .. p5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    move-object/from16 v16, v5

    .line 142
    .line 143
    check-cast v16, Ljava/lang/Iterable;

    .line 144
    .line 145
    new-instance v5, LFj/q;

    .line 146
    .line 147
    const/4 v9, 0x6

    .line 148
    invoke-direct {v5, v9}, LFj/q;-><init>(I)V

    .line 149
    .line 150
    .line 151
    const/16 v19, 0x0

    .line 152
    .line 153
    const/16 v21, 0x1e

    .line 154
    .line 155
    const-string v17, ","

    .line 156
    .line 157
    const/16 v18, 0x0

    .line 158
    .line 159
    move-object/from16 v20, v5

    .line 160
    .line 161
    invoke-static/range {v16 .. v21}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    const-string v9, "{\"attributes\":{"

    .line 166
    .line 167
    const-string v10, "}}"

    .line 168
    .line 169
    invoke-static {v9, v5, v10}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 174
    .line 175
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 180
    .line 181
    .line 182
    move-result-object v11

    .line 183
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 184
    .line 185
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 186
    .line 187
    .line 188
    if-eqz p1, :cond_6

    .line 189
    .line 190
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 191
    .line 192
    .line 193
    move-result-wide v16

    .line 194
    const-wide/16 v18, 0x0

    .line 195
    .line 196
    cmp-long v5, v16, v18

    .line 197
    .line 198
    if-lez v5, :cond_6

    .line 199
    .line 200
    const-string v5, "X-Dsid"

    .line 201
    .line 202
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    :cond_6
    if-eqz v1, :cond_8

    .line 210
    .line 211
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-eqz v5, :cond_7

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_7
    const-string v5, "User-Agent"

    .line 219
    .line 220
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 224
    .line 225
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-eqz v1, :cond_9

    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_9
    const-string v1, "Authorization"

    .line 233
    .line 234
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    iput-object v3, v12, Lx9/Y1;->a:Ljava/lang/Object;

    .line 241
    .line 242
    const-string v1, "PATCH"

    .line 243
    .line 244
    iput-object v1, v12, Lx9/Y1;->b:Ljava/lang/String;

    .line 245
    .line 246
    const-string v2, "PATCH /v1/me/social/profile"

    .line 247
    .line 248
    iput-object v2, v12, Lx9/Y1;->c:Ljava/lang/Object;

    .line 249
    .line 250
    iput v7, v12, Lx9/Y1;->f:I

    .line 251
    .line 252
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 253
    .line 254
    move-object v7, v8

    .line 255
    const/4 v8, 0x0

    .line 256
    const/4 v10, 0x0

    .line 257
    move v0, v6

    .line 258
    const-string v6, "/v1/me/social/profile"

    .line 259
    .line 260
    move-object/from16 v22, v7

    .line 261
    .line 262
    move-object v7, v1

    .line 263
    move-object/from16 v1, v22

    .line 264
    .line 265
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    if-ne v5, v4, :cond_b

    .line 270
    .line 271
    goto/16 :goto_c

    .line 272
    .line 273
    :cond_b
    move-object/from16 v22, v5

    .line 274
    .line 275
    move-object v5, v3

    .line 276
    move-object/from16 v3, v22

    .line 277
    .line 278
    :goto_4
    check-cast v3, Ljk/D;

    .line 279
    .line 280
    if-eqz v3, :cond_c

    .line 281
    .line 282
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 283
    .line 284
    new-instance v8, Ljava/lang/Integer;

    .line 285
    .line 286
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 287
    .line 288
    .line 289
    goto :goto_7

    .line 290
    :goto_5
    move-object v2, v7

    .line 291
    goto :goto_b

    .line 292
    :goto_6
    move-object v2, v7

    .line 293
    goto :goto_a

    .line 294
    :cond_c
    move-object v8, v1

    .line 295
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 296
    .line 297
    sget-object v6, LXj/b;->b:LXj/b;

    .line 298
    .line 299
    new-instance v9, Lx9/X1;

    .line 300
    .line 301
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/X1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 302
    .line 303
    .line 304
    iput-object v5, v12, Lx9/Y1;->a:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v7, v12, Lx9/Y1;->b:Ljava/lang/String;

    .line 307
    .line 308
    iput-object v3, v12, Lx9/Y1;->c:Ljava/lang/Object;

    .line 309
    .line 310
    iput v0, v12, Lx9/Y1;->f:I

    .line 311
    .line 312
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 316
    if-ne v0, v4, :cond_d

    .line 317
    .line 318
    goto/16 :goto_c

    .line 319
    .line 320
    :cond_d
    move-object v2, v7

    .line 321
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    if-eqz v2, :cond_f

    .line 326
    .line 327
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 332
    .line 333
    .line 334
    move-result-object v6

    .line 335
    if-ne v2, v6, :cond_f

    .line 336
    .line 337
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 341
    .line 342
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 343
    .line 344
    sget-object v2, LXj/b;->b:LXj/b;

    .line 345
    .line 346
    new-instance v5, Lx9/e1;

    .line 347
    .line 348
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 349
    .line 350
    .line 351
    iput-object v0, v12, Lx9/Y1;->a:Ljava/lang/Object;

    .line 352
    .line 353
    iput-object v1, v12, Lx9/Y1;->b:Ljava/lang/String;

    .line 354
    .line 355
    iput-object v1, v12, Lx9/Y1;->c:Ljava/lang/Object;

    .line 356
    .line 357
    iput v15, v12, Lx9/Y1;->f:I

    .line 358
    .line 359
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    if-ne v3, v4, :cond_e

    .line 364
    .line 365
    goto :goto_c

    .line 366
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 367
    .line 368
    return-object v0

    .line 369
    :cond_f
    if-eqz v3, :cond_10

    .line 370
    .line 371
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 372
    .line 373
    .line 374
    :cond_10
    return-object v0

    .line 375
    :catchall_1
    move-exception v0

    .line 376
    goto :goto_5

    .line 377
    :catch_1
    move-exception v0

    .line 378
    goto :goto_6

    .line 379
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 383
    .line 384
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 388
    :catchall_2
    move-exception v0

    .line 389
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    if-eqz v2, :cond_12

    .line 394
    .line 395
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 400
    .line 401
    .line 402
    move-result-object v6

    .line 403
    if-ne v2, v6, :cond_12

    .line 404
    .line 405
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 406
    .line 407
    .line 408
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 409
    .line 410
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 411
    .line 412
    sget-object v2, LXj/b;->b:LXj/b;

    .line 413
    .line 414
    new-instance v5, Lx9/e1;

    .line 415
    .line 416
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 417
    .line 418
    .line 419
    iput-object v0, v12, Lx9/Y1;->a:Ljava/lang/Object;

    .line 420
    .line 421
    iput-object v1, v12, Lx9/Y1;->b:Ljava/lang/String;

    .line 422
    .line 423
    iput-object v1, v12, Lx9/Y1;->c:Ljava/lang/Object;

    .line 424
    .line 425
    iput v14, v12, Lx9/Y1;->f:I

    .line 426
    .line 427
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    if-ne v3, v4, :cond_11

    .line 432
    .line 433
    :goto_c
    return-object v4

    .line 434
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 435
    .line 436
    goto :goto_e

    .line 437
    :cond_12
    if-eqz v3, :cond_13

    .line 438
    .line 439
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 440
    .line 441
    .line 442
    :cond_13
    :goto_e
    throw v0
.end method

.method public final f(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/M1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/M1;

    .line 15
    .line 16
    iget v5, v4, Lx9/M1;->f:I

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
    iput v5, v4, Lx9/M1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/M1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/M1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/M1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/M1;->f:I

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
    iget-object v0, v12, Lx9/M1;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Ljava/lang/Throwable;

    .line 68
    .line 69
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_d

    .line 73
    .line 74
    :cond_2
    iget-object v0, v12, Lx9/M1;->a:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_9

    .line 80
    .line 81
    :cond_3
    iget-object v0, v12, Lx9/M1;->c:Ljava/lang/Object;

    .line 82
    .line 83
    move-object v1, v0

    .line 84
    check-cast v1, Ljk/D;

    .line 85
    .line 86
    iget-object v2, v12, Lx9/M1;->b:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v0, v12, Lx9/M1;->a:Ljava/lang/Object;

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
    goto/16 :goto_8

    .line 100
    .line 101
    :catchall_0
    move-exception v0

    .line 102
    move-object v3, v1

    .line 103
    const/4 v1, 0x0

    .line 104
    goto/16 :goto_b

    .line 105
    .line 106
    :catch_0
    move-exception v0

    .line 107
    move-object v3, v1

    .line 108
    const/4 v1, 0x0

    .line 109
    goto/16 :goto_a

    .line 110
    .line 111
    :cond_4
    iget-object v0, v12, Lx9/M1;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/M1;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/M1;->a:Ljava/lang/Object;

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
    new-instance v5, Lkotlin/Pair;

    .line 137
    .line 138
    const-string v9, "l"

    .line 139
    .line 140
    move-object/from16 v10, p4

    .line 141
    .line 142
    invoke-direct {v5, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    new-instance v9, Lkotlin/Pair;

    .line 146
    .line 147
    const-string v10, "extend"

    .line 148
    .line 149
    const-string v11, "followState,pendingFollowersCount"

    .line 150
    .line 151
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    new-instance v10, Lkotlin/Pair;

    .line 155
    .line 156
    const-string v11, "include"

    .line 157
    .line 158
    const-string v6, "followers,followees,pending-followers,shared-playlists,listening-to"

    .line 159
    .line 160
    invoke-direct {v10, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    new-instance v6, Lkotlin/Pair;

    .line 164
    .line 165
    const-string v11, "relate[playlists]"

    .line 166
    .line 167
    const-string v8, "library"

    .line 168
    .line 169
    invoke-direct {v6, v11, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    filled-new-array {v5, v9, v10, v6}, [Lkotlin/Pair;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    invoke-static {v5}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 181
    .line 182
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 183
    .line 184
    .line 185
    if-eqz p1, :cond_6

    .line 186
    .line 187
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 188
    .line 189
    .line 190
    move-result-wide v5

    .line 191
    const-wide/16 v16, 0x0

    .line 192
    .line 193
    cmp-long v5, v5, v16

    .line 194
    .line 195
    if-lez v5, :cond_6

    .line 196
    .line 197
    const-string v5, "X-Dsid"

    .line 198
    .line 199
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    invoke-interface {v9, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    :cond_6
    if-eqz v1, :cond_8

    .line 207
    .line 208
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-eqz v5, :cond_7

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_7
    const-string v5, "User-Agent"

    .line 216
    .line 217
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 221
    .line 222
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_9

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_9
    const-string v1, "Authorization"

    .line 230
    .line 231
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    iput-object v3, v12, Lx9/M1;->a:Ljava/lang/Object;

    .line 238
    .line 239
    const-string v1, "GET"

    .line 240
    .line 241
    iput-object v1, v12, Lx9/M1;->b:Ljava/lang/String;

    .line 242
    .line 243
    const-string v2, "GET /v1/me/social/profile"

    .line 244
    .line 245
    iput-object v2, v12, Lx9/M1;->c:Ljava/lang/Object;

    .line 246
    .line 247
    iput v7, v12, Lx9/M1;->f:I

    .line 248
    .line 249
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 250
    .line 251
    const/4 v8, 0x0

    .line 252
    const/4 v11, 0x0

    .line 253
    const-string v6, "/v1/me/social/profile"

    .line 254
    .line 255
    move-object v7, v1

    .line 256
    const/4 v0, 0x2

    .line 257
    const/4 v1, 0x0

    .line 258
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    if-ne v5, v4, :cond_b

    .line 263
    .line 264
    goto/16 :goto_c

    .line 265
    .line 266
    :cond_b
    move-object/from16 v18, v5

    .line 267
    .line 268
    move-object v5, v3

    .line 269
    move-object/from16 v3, v18

    .line 270
    .line 271
    :goto_4
    check-cast v3, Ljk/D;

    .line 272
    .line 273
    if-eqz v3, :cond_c

    .line 274
    .line 275
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 276
    .line 277
    new-instance v8, Ljava/lang/Integer;

    .line 278
    .line 279
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :goto_5
    move-object v2, v7

    .line 284
    goto :goto_b

    .line 285
    :goto_6
    move-object v2, v7

    .line 286
    goto :goto_a

    .line 287
    :cond_c
    move-object v8, v1

    .line 288
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 289
    .line 290
    sget-object v6, LXj/b;->b:LXj/b;

    .line 291
    .line 292
    new-instance v9, Lx9/L1;

    .line 293
    .line 294
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/L1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 295
    .line 296
    .line 297
    iput-object v5, v12, Lx9/M1;->a:Ljava/lang/Object;

    .line 298
    .line 299
    iput-object v7, v12, Lx9/M1;->b:Ljava/lang/String;

    .line 300
    .line 301
    iput-object v3, v12, Lx9/M1;->c:Ljava/lang/Object;

    .line 302
    .line 303
    iput v0, v12, Lx9/M1;->f:I

    .line 304
    .line 305
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 309
    if-ne v0, v4, :cond_d

    .line 310
    .line 311
    goto/16 :goto_c

    .line 312
    .line 313
    :cond_d
    move-object v2, v7

    .line 314
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    if-eqz v2, :cond_f

    .line 319
    .line 320
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    if-ne v2, v6, :cond_f

    .line 329
    .line 330
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 334
    .line 335
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 336
    .line 337
    sget-object v2, LXj/b;->b:LXj/b;

    .line 338
    .line 339
    new-instance v5, Lx9/e1;

    .line 340
    .line 341
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 342
    .line 343
    .line 344
    iput-object v0, v12, Lx9/M1;->a:Ljava/lang/Object;

    .line 345
    .line 346
    iput-object v1, v12, Lx9/M1;->b:Ljava/lang/String;

    .line 347
    .line 348
    iput-object v1, v12, Lx9/M1;->c:Ljava/lang/Object;

    .line 349
    .line 350
    iput v15, v12, Lx9/M1;->f:I

    .line 351
    .line 352
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    if-ne v3, v4, :cond_e

    .line 357
    .line 358
    goto :goto_c

    .line 359
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 360
    .line 361
    return-object v0

    .line 362
    :cond_f
    if-eqz v3, :cond_10

    .line 363
    .line 364
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 365
    .line 366
    .line 367
    :cond_10
    return-object v0

    .line 368
    :catchall_1
    move-exception v0

    .line 369
    goto :goto_5

    .line 370
    :catch_1
    move-exception v0

    .line 371
    goto :goto_6

    .line 372
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    .line 374
    .line 375
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 376
    .line 377
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 381
    :catchall_2
    move-exception v0

    .line 382
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    move-result-object v6

    .line 396
    if-ne v2, v6, :cond_12

    .line 397
    .line 398
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    new-instance v5, Lx9/e1;

    .line 408
    .line 409
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 410
    .line 411
    .line 412
    iput-object v0, v12, Lx9/M1;->a:Ljava/lang/Object;

    .line 413
    .line 414
    iput-object v1, v12, Lx9/M1;->b:Ljava/lang/String;

    .line 415
    .line 416
    iput-object v1, v12, Lx9/M1;->c:Ljava/lang/Object;

    .line 417
    .line 418
    iput v14, v12, Lx9/M1;->f:I

    .line 419
    .line 420
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    if-ne v3, v4, :cond_11

    .line 425
    .line 426
    :goto_c
    return-object v4

    .line 427
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 428
    .line 429
    goto :goto_e

    .line 430
    :cond_12
    if-eqz v3, :cond_13

    .line 431
    .line 432
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 433
    .line 434
    .line 435
    :cond_13
    :goto_e
    throw v0
.end method

.method public final g(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/A1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/A1;

    .line 15
    .line 16
    iget v5, v4, Lx9/A1;->f:I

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
    iput v5, v4, Lx9/A1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/A1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/A1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/A1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/A1;->f:I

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
    iget-object v0, v12, Lx9/A1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/A1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/A1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/A1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/A1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/A1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    cmp-long v5, v16, v18

    .line 165
    .line 166
    if-lez v5, :cond_6

    .line 167
    .line 168
    const-string v5, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v5

    .line 183
    if-eqz v5, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v5, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/A1;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "POST"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/A1;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "POST /v1/me/social/profile/blocked-profiles"

    .line 215
    .line 216
    iput-object v2, v12, Lx9/A1;->c:Ljava/lang/Object;

    .line 217
    .line 218
    iput v7, v12, Lx9/A1;->f:I

    .line 219
    .line 220
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 221
    .line 222
    move-object v7, v8

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move v0, v6

    .line 226
    const-string v6, "/v1/me/social/profile/blocked-profiles"

    .line 227
    .line 228
    move-object/from16 v20, v7

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object/from16 v1, v20

    .line 232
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
    move-object v2, v7

    .line 259
    goto :goto_b

    .line 260
    :goto_6
    move-object v2, v7

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v1

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/z1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/z1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/A1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/A1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/A1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/A1;->f:I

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
    move-object v2, v7

    .line 289
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v2, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v12, Lx9/A1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/A1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v1, v12, Lx9/A1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/A1;->f:I

    .line 326
    .line 327
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    if-ne v3, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v3, :cond_10

    .line 338
    .line 339
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v2, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v2, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/A1;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/A1;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v1, v12, Lx9/A1;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/A1;->f:I

    .line 394
    .line 395
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 406
    .line 407
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public final h(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/E1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/E1;

    .line 15
    .line 16
    iget v5, v4, Lx9/E1;->f:I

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
    iput v5, v4, Lx9/E1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/E1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/E1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/E1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/E1;->f:I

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
    iget-object v0, v12, Lx9/E1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/E1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/E1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/E1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/E1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/E1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/E1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/E1;->a:Ljava/lang/Object;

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
    sget-object v5, Lx9/d1$a;->a:Lgk/r;

    .line 138
    .line 139
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    new-instance v9, Lfk/L;

    .line 143
    .line 144
    sget-object v10, Lfk/o0;->a:Lfk/o0;

    .line 145
    .line 146
    sget-object v11, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Attributes$Companion;

    .line 147
    .line 148
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes$Companion;->serializer()Lbk/c;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    invoke-direct {v9, v10, v11}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 153
    .line 154
    .line 155
    move-object/from16 v10, p6

    .line 156
    .line 157
    invoke-virtual {v5, v9, v10}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 162
    .line 163
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 168
    .line 169
    .line 170
    move-result-object v11

    .line 171
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 172
    .line 173
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 174
    .line 175
    .line 176
    if-eqz p1, :cond_6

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
    cmp-long v5, v16, v18

    .line 185
    .line 186
    if-lez v5, :cond_6

    .line 187
    .line 188
    const-string v5, "X-Dsid"

    .line 189
    .line 190
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    :cond_6
    if-eqz v1, :cond_8

    .line 198
    .line 199
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-eqz v5, :cond_7

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_7
    const-string v5, "User-Agent"

    .line 207
    .line 208
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 212
    .line 213
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    if-eqz v1, :cond_9

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_9
    const-string v1, "Authorization"

    .line 221
    .line 222
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    iput-object v3, v12, Lx9/E1;->a:Ljava/lang/Object;

    .line 229
    .line 230
    const-string v1, "PATCH"

    .line 231
    .line 232
    iput-object v1, v12, Lx9/E1;->b:Ljava/lang/String;

    .line 233
    .line 234
    const-string v2, "PATCH /v1/me/social/profile"

    .line 235
    .line 236
    iput-object v2, v12, Lx9/E1;->c:Ljava/lang/Object;

    .line 237
    .line 238
    iput v7, v12, Lx9/E1;->f:I

    .line 239
    .line 240
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 241
    .line 242
    move v0, v6

    .line 243
    const-string v6, "/v1/me/social/profile"

    .line 244
    .line 245
    move-object v7, v8

    .line 246
    const/4 v8, 0x0

    .line 247
    move-object v10, v7

    .line 248
    move-object v7, v1

    .line 249
    move-object v1, v10

    .line 250
    move-object/from16 v10, p5

    .line 251
    .line 252
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    if-ne v5, v4, :cond_b

    .line 257
    .line 258
    goto/16 :goto_c

    .line 259
    .line 260
    :cond_b
    move-object/from16 v20, v5

    .line 261
    .line 262
    move-object v5, v3

    .line 263
    move-object/from16 v3, v20

    .line 264
    .line 265
    :goto_4
    check-cast v3, Ljk/D;

    .line 266
    .line 267
    if-eqz v3, :cond_c

    .line 268
    .line 269
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 270
    .line 271
    new-instance v8, Ljava/lang/Integer;

    .line 272
    .line 273
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 274
    .line 275
    .line 276
    goto :goto_7

    .line 277
    :goto_5
    move-object v2, v7

    .line 278
    goto :goto_b

    .line 279
    :goto_6
    move-object v2, v7

    .line 280
    goto :goto_a

    .line 281
    :cond_c
    move-object v8, v1

    .line 282
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 283
    .line 284
    sget-object v6, LXj/b;->b:LXj/b;

    .line 285
    .line 286
    new-instance v9, Lx9/D1;

    .line 287
    .line 288
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/D1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 289
    .line 290
    .line 291
    iput-object v5, v12, Lx9/E1;->a:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v7, v12, Lx9/E1;->b:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v3, v12, Lx9/E1;->c:Ljava/lang/Object;

    .line 296
    .line 297
    iput v0, v12, Lx9/E1;->f:I

    .line 298
    .line 299
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 303
    if-ne v0, v4, :cond_d

    .line 304
    .line 305
    goto/16 :goto_c

    .line 306
    .line 307
    :cond_d
    move-object v2, v7

    .line 308
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_f

    .line 313
    .line 314
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    if-ne v2, v6, :cond_f

    .line 323
    .line 324
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 328
    .line 329
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 330
    .line 331
    sget-object v2, LXj/b;->b:LXj/b;

    .line 332
    .line 333
    new-instance v5, Lx9/e1;

    .line 334
    .line 335
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 336
    .line 337
    .line 338
    iput-object v0, v12, Lx9/E1;->a:Ljava/lang/Object;

    .line 339
    .line 340
    iput-object v1, v12, Lx9/E1;->b:Ljava/lang/String;

    .line 341
    .line 342
    iput-object v1, v12, Lx9/E1;->c:Ljava/lang/Object;

    .line 343
    .line 344
    iput v15, v12, Lx9/E1;->f:I

    .line 345
    .line 346
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    if-ne v3, v4, :cond_e

    .line 351
    .line 352
    goto :goto_c

    .line 353
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 354
    .line 355
    return-object v0

    .line 356
    :cond_f
    if-eqz v3, :cond_10

    .line 357
    .line 358
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 359
    .line 360
    .line 361
    :cond_10
    return-object v0

    .line 362
    :catchall_1
    move-exception v0

    .line 363
    goto :goto_5

    .line 364
    :catch_1
    move-exception v0

    .line 365
    goto :goto_6

    .line 366
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 370
    .line 371
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 375
    :catchall_2
    move-exception v0

    .line 376
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    if-eqz v2, :cond_12

    .line 381
    .line 382
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    if-ne v2, v6, :cond_12

    .line 391
    .line 392
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 393
    .line 394
    .line 395
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 396
    .line 397
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 398
    .line 399
    sget-object v2, LXj/b;->b:LXj/b;

    .line 400
    .line 401
    new-instance v5, Lx9/e1;

    .line 402
    .line 403
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 404
    .line 405
    .line 406
    iput-object v0, v12, Lx9/E1;->a:Ljava/lang/Object;

    .line 407
    .line 408
    iput-object v1, v12, Lx9/E1;->b:Ljava/lang/String;

    .line 409
    .line 410
    iput-object v1, v12, Lx9/E1;->c:Ljava/lang/Object;

    .line 411
    .line 412
    iput v14, v12, Lx9/E1;->f:I

    .line 413
    .line 414
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    if-ne v3, v4, :cond_11

    .line 419
    .line 420
    :goto_c
    return-object v4

    .line 421
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 422
    .line 423
    goto :goto_e

    .line 424
    :cond_12
    if-eqz v3, :cond_13

    .line 425
    .line 426
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 427
    .line 428
    .line 429
    :cond_13
    :goto_e
    throw v0
.end method

.method public final i(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/y1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/y1;

    .line 15
    .line 16
    iget v5, v4, Lx9/y1;->f:I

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
    iput v5, v4, Lx9/y1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/y1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/y1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/y1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/y1;->f:I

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
    iget-object v0, v12, Lx9/y1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/y1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/y1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/y1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/y1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/y1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/y1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/y1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    cmp-long v5, v16, v18

    .line 165
    .line 166
    if-lez v5, :cond_6

    .line 167
    .line 168
    const-string v5, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v5

    .line 183
    if-eqz v5, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v5, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/y1;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "POST"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/y1;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "POST /v1/me/social/profile/followers"

    .line 215
    .line 216
    iput-object v2, v12, Lx9/y1;->c:Ljava/lang/Object;

    .line 217
    .line 218
    iput v7, v12, Lx9/y1;->f:I

    .line 219
    .line 220
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 221
    .line 222
    move-object v7, v8

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move v0, v6

    .line 226
    const-string v6, "/v1/me/social/profile/followers"

    .line 227
    .line 228
    move-object/from16 v20, v7

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object/from16 v1, v20

    .line 232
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
    move-object v2, v7

    .line 259
    goto :goto_b

    .line 260
    :goto_6
    move-object v2, v7

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v1

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/x1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/x1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/y1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/y1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/y1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/y1;->f:I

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
    move-object v2, v7

    .line 289
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v2, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v12, Lx9/y1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/y1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v1, v12, Lx9/y1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/y1;->f:I

    .line 326
    .line 327
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    if-ne v3, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v3, :cond_10

    .line 338
    .line 339
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v2, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v2, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/y1;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/y1;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v1, v12, Lx9/y1;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/y1;->f:I

    .line 394
    .line 395
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 406
    .line 407
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public final j(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/K1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/K1;

    .line 15
    .line 16
    iget v5, v4, Lx9/K1;->f:I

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
    iput v5, v4, Lx9/K1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/K1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/K1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/K1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/K1;->f:I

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
    iget-object v0, v12, Lx9/K1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/K1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/K1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/K1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/K1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/K1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/K1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/K1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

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
    cmp-long v5, v16, v18

    .line 165
    .line 166
    if-lez v5, :cond_6

    .line 167
    .line 168
    const-string v5, "X-Dsid"

    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    move-result v5

    .line 183
    if-eqz v5, :cond_7

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    const-string v5, "User-Agent"

    .line 187
    .line 188
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iput-object v3, v12, Lx9/K1;->a:Ljava/lang/Object;

    .line 209
    .line 210
    const-string v1, "POST"

    .line 211
    .line 212
    iput-object v1, v12, Lx9/K1;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "POST /v1/me/social/profile/followees"

    .line 215
    .line 216
    iput-object v2, v12, Lx9/K1;->c:Ljava/lang/Object;

    .line 217
    .line 218
    iput v7, v12, Lx9/K1;->f:I

    .line 219
    .line 220
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 221
    .line 222
    move-object v7, v8

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move v0, v6

    .line 226
    const-string v6, "/v1/me/social/profile/followees"

    .line 227
    .line 228
    move-object/from16 v20, v7

    .line 229
    .line 230
    move-object v7, v1

    .line 231
    move-object/from16 v1, v20

    .line 232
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
    move-object v2, v7

    .line 259
    goto :goto_b

    .line 260
    :goto_6
    move-object v2, v7

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v1

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/J1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/J1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/K1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/K1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/K1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/K1;->f:I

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
    move-object v2, v7

    .line 289
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-ne v2, v6, :cond_f

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 309
    .line 310
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    new-instance v5, Lx9/e1;

    .line 315
    .line 316
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v12, Lx9/K1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v12, Lx9/K1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v1, v12, Lx9/K1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/K1;->f:I

    .line 326
    .line 327
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    if-ne v3, v4, :cond_e

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_f
    if-eqz v3, :cond_10

    .line 338
    .line 339
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 340
    .line 341
    .line 342
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_12

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v2, v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v2, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lx9/e1;

    .line 383
    .line 384
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v12, Lx9/K1;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v1, v12, Lx9/K1;->b:Ljava/lang/String;

    .line 390
    .line 391
    iput-object v1, v12, Lx9/K1;->c:Ljava/lang/Object;

    .line 392
    .line 393
    iput v14, v12, Lx9/K1;->f:I

    .line 394
    .line 395
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 406
    .line 407
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 408
    .line 409
    .line 410
    :cond_13
    :goto_e
    throw v0
.end method

.method public final k(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;[BLgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    instance-of v5, v4, Lx9/I1;

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    move-object v5, v4

    .line 16
    check-cast v5, Lx9/I1;

    .line 17
    .line 18
    iget v6, v5, Lx9/I1;->f:I

    .line 19
    .line 20
    const/high16 v7, -0x80000000

    .line 21
    .line 22
    and-int v8, v6, v7

    .line 23
    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    sub-int/2addr v6, v7

    .line 27
    iput v6, v5, Lx9/I1;->f:I

    .line 28
    .line 29
    :goto_0
    move-object v13, v5

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    new-instance v5, Lx9/I1;

    .line 32
    .line 33
    invoke-direct {v5, v0, v4}, Lx9/I1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :goto_1
    iget-object v4, v13, Lx9/I1;->d:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 40
    .line 41
    iget v6, v13, Lx9/I1;->f:I

    .line 42
    .line 43
    const-string v14, "POST"

    .line 44
    .line 45
    const/4 v15, 0x3

    .line 46
    const/4 v7, 0x4

    .line 47
    const/4 v8, 0x2

    .line 48
    const/4 v9, 0x1

    .line 49
    if-eqz v6, :cond_5

    .line 50
    .line 51
    if-eq v6, v9, :cond_4

    .line 52
    .line 53
    if-eq v6, v8, :cond_3

    .line 54
    .line 55
    if-eq v6, v15, :cond_2

    .line 56
    .line 57
    if-eq v6, v7, :cond_1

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
    iget-object v0, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Ljava/lang/Throwable;

    .line 70
    .line 71
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_d

    .line 75
    .line 76
    :cond_2
    iget-object v0, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_9

    .line 82
    .line 83
    :cond_3
    iget-object v0, v13, Lx9/I1;->c:Ljava/lang/Object;

    .line 84
    .line 85
    move-object v1, v0

    .line 86
    check-cast v1, Ljk/D;

    .line 87
    .line 88
    iget-object v2, v13, Lx9/I1;->b:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v0, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 91
    .line 92
    move-object v3, v0

    .line 93
    check-cast v3, Lx9/d1;

    .line 94
    .line 95
    :try_start_0
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    move-object v8, v2

    .line 99
    const/4 v2, 0x0

    .line 100
    goto/16 :goto_8

    .line 101
    .line 102
    :catchall_0
    move-exception v0

    .line 103
    move-object v8, v2

    .line 104
    move-object v4, v3

    .line 105
    move v3, v7

    .line 106
    const/4 v2, 0x0

    .line 107
    goto/16 :goto_b

    .line 108
    .line 109
    :catch_0
    move-exception v0

    .line 110
    move-object v8, v2

    .line 111
    move-object v4, v3

    .line 112
    move v3, v7

    .line 113
    const/4 v2, 0x0

    .line 114
    goto/16 :goto_a

    .line 115
    .line 116
    :cond_4
    iget-object v0, v13, Lx9/I1;->c:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Ljava/lang/String;

    .line 119
    .line 120
    iget-object v1, v13, Lx9/I1;->b:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v2, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v2, Lx9/d1;

    .line 125
    .line 126
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    move-object v3, v1

    .line 130
    move-object v1, v0

    .line 131
    move v0, v8

    .line 132
    move-object v8, v3

    .line 133
    move-object v6, v4

    .line 134
    move v3, v7

    .line 135
    move-object v4, v2

    .line 136
    const/4 v2, 0x0

    .line 137
    goto/16 :goto_4

    .line 138
    .line 139
    :cond_5
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    sget-object v4, Lx9/d1;->a:Lx9/d1;

    .line 143
    .line 144
    sget-object v6, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 145
    .line 146
    const-string v6, "application/json"

    .line 147
    .line 148
    invoke-static {v6}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    array-length v11, v3

    .line 153
    const-string v12, "<this>"

    .line 154
    .line 155
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    array-length v12, v3

    .line 159
    int-to-long v7, v12

    .line 160
    const/4 v12, 0x0

    .line 161
    int-to-long v9, v12

    .line 162
    move-wide/from16 v16, v7

    .line 163
    .line 164
    int-to-long v7, v11

    .line 165
    move-wide/from16 v20, v7

    .line 166
    .line 167
    move-wide/from16 v18, v9

    .line 168
    .line 169
    invoke-static/range {v16 .. v21}, Lkk/b;->c(JJJ)V

    .line 170
    .line 171
    .line 172
    new-instance v12, Ljk/B;

    .line 173
    .line 174
    invoke-direct {v12, v11, v6, v3}, Ljk/B;-><init>(ILjk/w;[B)V

    .line 175
    .line 176
    .line 177
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 178
    .line 179
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 180
    .line 181
    .line 182
    if-eqz p1, :cond_6

    .line 183
    .line 184
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 185
    .line 186
    .line 187
    move-result-wide v6

    .line 188
    const-wide/16 v8, 0x0

    .line 189
    .line 190
    cmp-long v3, v6, v8

    .line 191
    .line 192
    if-lez v3, :cond_6

    .line 193
    .line 194
    const-string v3, "X-Dsid"

    .line 195
    .line 196
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    invoke-interface {v10, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    :cond_6
    if-eqz v1, :cond_8

    .line 204
    .line 205
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    if-eqz v3, :cond_7

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_7
    const-string v3, "User-Agent"

    .line 213
    .line 214
    invoke-interface {v10, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 218
    .line 219
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-eqz v1, :cond_9

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_9
    const-string v1, "Authorization"

    .line 227
    .line 228
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    :cond_a
    :goto_3
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    iput-object v4, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 235
    .line 236
    const-string v8, "POST"

    .line 237
    .line 238
    iput-object v8, v13, Lx9/I1;->b:Ljava/lang/String;

    .line 239
    .line 240
    const-string v1, "POST /v1/me/social/recommended-friends/find"

    .line 241
    .line 242
    iput-object v1, v13, Lx9/I1;->c:Ljava/lang/Object;

    .line 243
    .line 244
    const/4 v2, 0x1

    .line 245
    iput v2, v13, Lx9/I1;->f:I

    .line 246
    .line 247
    iget-object v6, v0, Lx9/Z1;->a:Ly9/k;

    .line 248
    .line 249
    const/4 v9, 0x0

    .line 250
    const/4 v11, 0x0

    .line 251
    const-string v7, "/v1/me/social/recommended-friends/find"

    .line 252
    .line 253
    const/4 v0, 0x2

    .line 254
    const/4 v2, 0x0

    .line 255
    const/4 v3, 0x4

    .line 256
    invoke-virtual/range {v6 .. v13}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    if-ne v6, v5, :cond_b

    .line 261
    .line 262
    goto/16 :goto_c

    .line 263
    .line 264
    :cond_b
    :goto_4
    check-cast v6, Ljk/D;

    .line 265
    .line 266
    if-eqz v6, :cond_c

    .line 267
    .line 268
    :try_start_1
    iget v7, v6, Ljk/D;->d:I

    .line 269
    .line 270
    new-instance v10, Ljava/lang/Integer;

    .line 271
    .line 272
    invoke-direct {v10, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 273
    .line 274
    .line 275
    goto :goto_7

    .line 276
    :goto_5
    move-object v1, v6

    .line 277
    goto/16 :goto_b

    .line 278
    .line 279
    :goto_6
    move-object v1, v6

    .line 280
    goto :goto_a

    .line 281
    :cond_c
    move-object v10, v2

    .line 282
    :goto_7
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 283
    .line 284
    sget-object v7, LXj/b;->b:LXj/b;

    .line 285
    .line 286
    new-instance v9, Lx9/H1;

    .line 287
    .line 288
    invoke-direct {v9, v6, v1, v10, v2}, Lx9/H1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 289
    .line 290
    .line 291
    iput-object v4, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v8, v13, Lx9/I1;->b:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v6, v13, Lx9/I1;->c:Ljava/lang/Object;

    .line 296
    .line 297
    iput v0, v13, Lx9/I1;->f:I

    .line 298
    .line 299
    invoke-static {v7, v9, v13}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 303
    if-ne v0, v5, :cond_d

    .line 304
    .line 305
    goto/16 :goto_c

    .line 306
    .line 307
    :cond_d
    move-object v3, v4

    .line 308
    move-object v1, v6

    .line 309
    move-object v4, v0

    .line 310
    :goto_8
    invoke-virtual {v14, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    if-eqz v0, :cond_f

    .line 315
    .line 316
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    if-ne v0, v6, :cond_f

    .line 325
    .line 326
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 330
    .line 331
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 332
    .line 333
    sget-object v0, LXj/b;->b:LXj/b;

    .line 334
    .line 335
    new-instance v3, Lx9/e1;

    .line 336
    .line 337
    invoke-direct {v3, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 338
    .line 339
    .line 340
    iput-object v4, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 341
    .line 342
    iput-object v2, v13, Lx9/I1;->b:Ljava/lang/String;

    .line 343
    .line 344
    iput-object v2, v13, Lx9/I1;->c:Ljava/lang/Object;

    .line 345
    .line 346
    iput v15, v13, Lx9/I1;->f:I

    .line 347
    .line 348
    invoke-static {v0, v3, v13}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    if-ne v0, v5, :cond_e

    .line 353
    .line 354
    goto :goto_c

    .line 355
    :cond_e
    move-object/from16 v22, v4

    .line 356
    .line 357
    move-object v4, v0

    .line 358
    move-object/from16 v0, v22

    .line 359
    .line 360
    :goto_9
    check-cast v4, Lkotlin/Unit;

    .line 361
    .line 362
    return-object v0

    .line 363
    :cond_f
    if-eqz v1, :cond_10

    .line 364
    .line 365
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 366
    .line 367
    .line 368
    :cond_10
    return-object v4

    .line 369
    :catchall_1
    move-exception v0

    .line 370
    goto :goto_5

    .line 371
    :catch_1
    move-exception v0

    .line 372
    goto :goto_6

    .line 373
    :goto_a
    :try_start_2
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 382
    :catchall_2
    move-exception v0

    .line 383
    :goto_b
    invoke-virtual {v14, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v6

    .line 387
    if-eqz v6, :cond_12

    .line 388
    .line 389
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 390
    .line 391
    .line 392
    move-result-object v6

    .line 393
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 394
    .line 395
    .line 396
    move-result-object v7

    .line 397
    if-ne v6, v7, :cond_12

    .line 398
    .line 399
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    sget-object v4, Lx9/d1;->a:Lx9/d1;

    .line 403
    .line 404
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 405
    .line 406
    sget-object v4, LXj/b;->b:LXj/b;

    .line 407
    .line 408
    new-instance v6, Lx9/e1;

    .line 409
    .line 410
    invoke-direct {v6, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 411
    .line 412
    .line 413
    iput-object v0, v13, Lx9/I1;->a:Ljava/lang/Object;

    .line 414
    .line 415
    iput-object v2, v13, Lx9/I1;->b:Ljava/lang/String;

    .line 416
    .line 417
    iput-object v2, v13, Lx9/I1;->c:Ljava/lang/Object;

    .line 418
    .line 419
    iput v3, v13, Lx9/I1;->f:I

    .line 420
    .line 421
    invoke-static {v4, v6, v13}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    if-ne v4, v5, :cond_11

    .line 426
    .line 427
    :goto_c
    return-object v5

    .line 428
    :cond_11
    :goto_d
    check-cast v4, Lkotlin/Unit;

    .line 429
    .line 430
    goto :goto_e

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
    :goto_e
    throw v0
.end method

.method public final l(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/O1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/O1;

    .line 15
    .line 16
    iget v5, v4, Lx9/O1;->f:I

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
    iput v5, v4, Lx9/O1;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/O1;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/O1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/O1;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/O1;->f:I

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
    iget-object v0, v4, Lx9/O1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/O1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/O1;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/O1;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/O1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/O1;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/O1;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/O1;->a:Ljava/lang/Object;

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
    const-string v6, "/v1/social/"

    .line 126
    .line 127
    const-string v13, "/social-profiles"

    .line 128
    .line 129
    move-object/from16 v14, p4

    .line 130
    .line 131
    invoke-static {v6, v14, v13}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    new-instance v13, Lkotlin/Pair;

    .line 136
    .line 137
    const-string v14, "l"

    .line 138
    .line 139
    move-object/from16 v15, p6

    .line 140
    .line 141
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    new-instance v14, Lkotlin/Pair;

    .line 145
    .line 146
    const-string v15, "ids"

    .line 147
    .line 148
    move-object/from16 v8, p5

    .line 149
    .line 150
    invoke-direct {v14, v15, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    new-instance v8, Lkotlin/Pair;

    .line 154
    .line 155
    const-string v15, "extend"

    .line 156
    .line 157
    const-string v9, "followState"

    .line 158
    .line 159
    invoke-direct {v8, v15, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    new-instance v9, Lkotlin/Pair;

    .line 163
    .line 164
    const-string v15, "include"

    .line 165
    .line 166
    const-string v10, "followers,followees,shared-playlists,listening-to"

    .line 167
    .line 168
    invoke-direct {v9, v15, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    filled-new-array {v13, v14, v8, v9}, [Lkotlin/Pair;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    invoke-static {v8}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    const-string v9, "GET "

    .line 180
    .line 181
    invoke-static {v9, v6}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 186
    .line 187
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 188
    .line 189
    .line 190
    if-eqz p1, :cond_6

    .line 191
    .line 192
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 193
    .line 194
    .line 195
    move-result-wide v13

    .line 196
    const-wide/16 v16, 0x0

    .line 197
    .line 198
    cmp-long v13, v13, v16

    .line 199
    .line 200
    if-lez v13, :cond_6

    .line 201
    .line 202
    const-string v13, "X-Dsid"

    .line 203
    .line 204
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v14

    .line 208
    invoke-interface {v10, v13, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    :cond_6
    if-eqz v1, :cond_8

    .line 212
    .line 213
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 214
    .line 215
    .line 216
    move-result v13

    .line 217
    if-eqz v13, :cond_7

    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_7
    const-string v13, "User-Agent"

    .line 221
    .line 222
    invoke-interface {v10, v13, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 226
    .line 227
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_9

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_9
    const-string v1, "Authorization"

    .line 235
    .line 236
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    iput-object v3, v4, Lx9/O1;->a:Ljava/lang/Object;

    .line 243
    .line 244
    const-string v1, "GET"

    .line 245
    .line 246
    iput-object v1, v4, Lx9/O1;->b:Ljava/lang/String;

    .line 247
    .line 248
    iput-object v9, v4, Lx9/O1;->c:Ljava/lang/Object;

    .line 249
    .line 250
    iput v11, v4, Lx9/O1;->f:I

    .line 251
    .line 252
    iget-object v0, v0, Lx9/Z1;->a:Ly9/k;

    .line 253
    .line 254
    const/4 v2, 0x0

    .line 255
    const/4 v11, 0x0

    .line 256
    move-object/from16 p0, v0

    .line 257
    .line 258
    move-object/from16 p2, v1

    .line 259
    .line 260
    move/from16 p3, v2

    .line 261
    .line 262
    move-object/from16 p7, v4

    .line 263
    .line 264
    move-object/from16 p1, v6

    .line 265
    .line 266
    move-object/from16 p5, v8

    .line 267
    .line 268
    move-object/from16 p4, v10

    .line 269
    .line 270
    move-object/from16 p6, v11

    .line 271
    .line 272
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-ne v0, v5, :cond_b

    .line 277
    .line 278
    goto/16 :goto_a

    .line 279
    .line 280
    :cond_b
    move-object v6, v3

    .line 281
    move-object v3, v0

    .line 282
    move-object v0, v9

    .line 283
    goto/16 :goto_1

    .line 284
    .line 285
    :goto_4
    move-object v1, v3

    .line 286
    check-cast v1, Ljk/D;

    .line 287
    .line 288
    if-eqz v1, :cond_c

    .line 289
    .line 290
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 291
    .line 292
    new-instance v8, Ljava/lang/Integer;

    .line 293
    .line 294
    invoke-direct {v8, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 295
    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_c
    move-object v8, v12

    .line 299
    :goto_5
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 300
    .line 301
    sget-object v3, LXj/b;->b:LXj/b;

    .line 302
    .line 303
    new-instance v9, Lx9/N1;

    .line 304
    .line 305
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/N1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 306
    .line 307
    .line 308
    iput-object v6, v4, Lx9/O1;->a:Ljava/lang/Object;

    .line 309
    .line 310
    iput-object v2, v4, Lx9/O1;->b:Ljava/lang/String;

    .line 311
    .line 312
    iput-object v1, v4, Lx9/O1;->c:Ljava/lang/Object;

    .line 313
    .line 314
    const/4 v0, 0x2

    .line 315
    iput v0, v4, Lx9/O1;->f:I

    .line 316
    .line 317
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 321
    if-ne v3, v5, :cond_d

    .line 322
    .line 323
    goto/16 :goto_a

    .line 324
    .line 325
    :cond_d
    :goto_6
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-eqz v0, :cond_f

    .line 330
    .line 331
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    if-ne v0, v2, :cond_f

    .line 340
    .line 341
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 342
    .line 343
    .line 344
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 345
    .line 346
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 347
    .line 348
    sget-object v0, LXj/b;->b:LXj/b;

    .line 349
    .line 350
    new-instance v2, Lx9/e1;

    .line 351
    .line 352
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 353
    .line 354
    .line 355
    iput-object v3, v4, Lx9/O1;->a:Ljava/lang/Object;

    .line 356
    .line 357
    iput-object v12, v4, Lx9/O1;->b:Ljava/lang/String;

    .line 358
    .line 359
    iput-object v12, v4, Lx9/O1;->c:Ljava/lang/Object;

    .line 360
    .line 361
    const/4 v1, 0x3

    .line 362
    iput v1, v4, Lx9/O1;->f:I

    .line 363
    .line 364
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    if-ne v0, v5, :cond_e

    .line 369
    .line 370
    goto :goto_a

    .line 371
    :cond_e
    move-object/from16 v18, v3

    .line 372
    .line 373
    move-object v3, v0

    .line 374
    move-object/from16 v0, v18

    .line 375
    .line 376
    :goto_7
    check-cast v3, Lkotlin/Unit;

    .line 377
    .line 378
    return-object v0

    .line 379
    :cond_f
    if-eqz v1, :cond_10

    .line 380
    .line 381
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 382
    .line 383
    .line 384
    :cond_10
    return-object v3

    .line 385
    :goto_8
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 389
    .line 390
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 394
    :goto_9
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    if-eqz v2, :cond_12

    .line 399
    .line 400
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    if-ne v2, v3, :cond_12

    .line 409
    .line 410
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 411
    .line 412
    .line 413
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 414
    .line 415
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 416
    .line 417
    sget-object v2, LXj/b;->b:LXj/b;

    .line 418
    .line 419
    new-instance v3, Lx9/e1;

    .line 420
    .line 421
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 422
    .line 423
    .line 424
    iput-object v0, v4, Lx9/O1;->a:Ljava/lang/Object;

    .line 425
    .line 426
    iput-object v12, v4, Lx9/O1;->b:Ljava/lang/String;

    .line 427
    .line 428
    iput-object v12, v4, Lx9/O1;->c:Ljava/lang/Object;

    .line 429
    .line 430
    const/4 v1, 0x4

    .line 431
    iput v1, v4, Lx9/O1;->f:I

    .line 432
    .line 433
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    if-ne v3, v5, :cond_11

    .line 438
    .line 439
    :goto_a
    return-object v5

    .line 440
    :cond_11
    :goto_b
    check-cast v3, Lkotlin/Unit;

    .line 441
    .line 442
    goto :goto_c

    .line 443
    :cond_12
    if-eqz v1, :cond_13

    .line 444
    .line 445
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 446
    .line 447
    .line 448
    :cond_13
    :goto_c
    throw v0
.end method

.method public final m(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/U1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/U1;

    .line 15
    .line 16
    iget v5, v4, Lx9/U1;->f:I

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
    iput v5, v4, Lx9/U1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/U1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/U1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/U1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/U1;->f:I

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
    iget-object v0, v12, Lx9/U1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/U1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/U1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/U1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/U1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/U1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/U1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/U1;->a:Ljava/lang/Object;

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
    invoke-static/range {p5 .. p5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-static {v5}, Lx9/Z1;->o(Ljava/util/List;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 146
    .line 147
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 156
    .line 157
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 158
    .line 159
    .line 160
    if-eqz p1, :cond_6

    .line 161
    .line 162
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 163
    .line 164
    .line 165
    move-result-wide v16

    .line 166
    const-wide/16 v18, 0x0

    .line 167
    .line 168
    cmp-long v5, v16, v18

    .line 169
    .line 170
    if-lez v5, :cond_6

    .line 171
    .line 172
    const-string v5, "X-Dsid"

    .line 173
    .line 174
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    :cond_6
    if-eqz v1, :cond_8

    .line 182
    .line 183
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_7

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_7
    const-string v5, "User-Agent"

    .line 191
    .line 192
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 196
    .line 197
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-eqz v1, :cond_9

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_9
    const-string v1, "Authorization"

    .line 205
    .line 206
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    iput-object v3, v12, Lx9/U1;->a:Ljava/lang/Object;

    .line 213
    .line 214
    const-string v1, "DELETE"

    .line 215
    .line 216
    iput-object v1, v12, Lx9/U1;->b:Ljava/lang/String;

    .line 217
    .line 218
    const-string v2, "DELETE /v1/me/social/profile/followees"

    .line 219
    .line 220
    iput-object v2, v12, Lx9/U1;->c:Ljava/lang/Object;

    .line 221
    .line 222
    iput v7, v12, Lx9/U1;->f:I

    .line 223
    .line 224
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 225
    .line 226
    move-object v7, v8

    .line 227
    const/4 v8, 0x0

    .line 228
    const/4 v10, 0x0

    .line 229
    move v0, v6

    .line 230
    const-string v6, "/v1/me/social/profile/followees"

    .line 231
    .line 232
    move-object/from16 v20, v7

    .line 233
    .line 234
    move-object v7, v1

    .line 235
    move-object/from16 v1, v20

    .line 236
    .line 237
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    if-ne v5, v4, :cond_b

    .line 242
    .line 243
    goto/16 :goto_c

    .line 244
    .line 245
    :cond_b
    move-object/from16 v20, v5

    .line 246
    .line 247
    move-object v5, v3

    .line 248
    move-object/from16 v3, v20

    .line 249
    .line 250
    :goto_4
    check-cast v3, Ljk/D;

    .line 251
    .line 252
    if-eqz v3, :cond_c

    .line 253
    .line 254
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 255
    .line 256
    new-instance v8, Ljava/lang/Integer;

    .line 257
    .line 258
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 259
    .line 260
    .line 261
    goto :goto_7

    .line 262
    :goto_5
    move-object v2, v7

    .line 263
    goto :goto_b

    .line 264
    :goto_6
    move-object v2, v7

    .line 265
    goto :goto_a

    .line 266
    :cond_c
    move-object v8, v1

    .line 267
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 268
    .line 269
    sget-object v6, LXj/b;->b:LXj/b;

    .line 270
    .line 271
    new-instance v9, Lx9/T1;

    .line 272
    .line 273
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/T1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 274
    .line 275
    .line 276
    iput-object v5, v12, Lx9/U1;->a:Ljava/lang/Object;

    .line 277
    .line 278
    iput-object v7, v12, Lx9/U1;->b:Ljava/lang/String;

    .line 279
    .line 280
    iput-object v3, v12, Lx9/U1;->c:Ljava/lang/Object;

    .line 281
    .line 282
    iput v0, v12, Lx9/U1;->f:I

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
    move-object v2, v7

    .line 293
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v2

    .line 297
    if-eqz v2, :cond_f

    .line 298
    .line 299
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    if-ne v2, v6, :cond_f

    .line 308
    .line 309
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    .line 311
    .line 312
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 313
    .line 314
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 315
    .line 316
    sget-object v2, LXj/b;->b:LXj/b;

    .line 317
    .line 318
    new-instance v5, Lx9/e1;

    .line 319
    .line 320
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 321
    .line 322
    .line 323
    iput-object v0, v12, Lx9/U1;->a:Ljava/lang/Object;

    .line 324
    .line 325
    iput-object v1, v12, Lx9/U1;->b:Ljava/lang/String;

    .line 326
    .line 327
    iput-object v1, v12, Lx9/U1;->c:Ljava/lang/Object;

    .line 328
    .line 329
    iput v15, v12, Lx9/U1;->f:I

    .line 330
    .line 331
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    if-ne v3, v4, :cond_e

    .line 336
    .line 337
    goto :goto_c

    .line 338
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 339
    .line 340
    return-object v0

    .line 341
    :cond_f
    if-eqz v3, :cond_10

    .line 342
    .line 343
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 344
    .line 345
    .line 346
    :cond_10
    return-object v0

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
    sget-object v6, Lx9/d1;->a:Lx9/d1;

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
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v2

    .line 365
    if-eqz v2, :cond_12

    .line 366
    .line 367
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    if-ne v2, v6, :cond_12

    .line 376
    .line 377
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 378
    .line 379
    .line 380
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 381
    .line 382
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 383
    .line 384
    sget-object v2, LXj/b;->b:LXj/b;

    .line 385
    .line 386
    new-instance v5, Lx9/e1;

    .line 387
    .line 388
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 389
    .line 390
    .line 391
    iput-object v0, v12, Lx9/U1;->a:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v1, v12, Lx9/U1;->b:Ljava/lang/String;

    .line 394
    .line 395
    iput-object v1, v12, Lx9/U1;->c:Ljava/lang/Object;

    .line 396
    .line 397
    iput v14, v12, Lx9/U1;->f:I

    .line 398
    .line 399
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    if-eqz v3, :cond_13

    .line 410
    .line 411
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 412
    .line 413
    .line 414
    :cond_13
    :goto_e
    throw v0
.end method

.method public final n(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/W1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/W1;

    .line 15
    .line 16
    iget v5, v4, Lx9/W1;->f:I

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
    iput v5, v4, Lx9/W1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/W1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/W1;-><init>(Lx9/Z1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/W1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/W1;->f:I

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
    iget-object v0, v12, Lx9/W1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/W1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/W1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/W1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/W1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/W1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/W1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/W1;->a:Ljava/lang/Object;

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
    move-object/from16 v16, p5

    .line 138
    .line 139
    check-cast v16, Ljava/lang/Iterable;

    .line 140
    .line 141
    new-instance v5, LFj/o;

    .line 142
    .line 143
    const/16 v9, 0xb

    .line 144
    .line 145
    invoke-direct {v5, v9}, LFj/o;-><init>(I)V

    .line 146
    .line 147
    .line 148
    const/16 v19, 0x0

    .line 149
    .line 150
    const/16 v21, 0x1e

    .line 151
    .line 152
    const-string v17, ","

    .line 153
    .line 154
    const/16 v18, 0x0

    .line 155
    .line 156
    move-object/from16 v20, v5

    .line 157
    .line 158
    invoke-static/range {v16 .. v21}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    const-string v9, "{\"data\":["

    .line 163
    .line 164
    const-string v10, "]}"

    .line 165
    .line 166
    invoke-static {v9, v5, v10}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    sget-object v9, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 171
    .line 172
    invoke-static/range {p4 .. p4}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    invoke-static {v5, v9}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 181
    .line 182
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 183
    .line 184
    .line 185
    if-eqz p1, :cond_6

    .line 186
    .line 187
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 188
    .line 189
    .line 190
    move-result-wide v16

    .line 191
    const-wide/16 v18, 0x0

    .line 192
    .line 193
    cmp-long v5, v16, v18

    .line 194
    .line 195
    if-lez v5, :cond_6

    .line 196
    .line 197
    const-string v5, "X-Dsid"

    .line 198
    .line 199
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v10

    .line 203
    invoke-interface {v9, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    :cond_6
    if-eqz v1, :cond_8

    .line 207
    .line 208
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-eqz v5, :cond_7

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_7
    const-string v5, "User-Agent"

    .line 216
    .line 217
    invoke-interface {v9, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 221
    .line 222
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_9

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_9
    const-string v1, "Authorization"

    .line 230
    .line 231
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    iput-object v3, v12, Lx9/W1;->a:Ljava/lang/Object;

    .line 238
    .line 239
    const-string v1, "PUT"

    .line 240
    .line 241
    iput-object v1, v12, Lx9/W1;->b:Ljava/lang/String;

    .line 242
    .line 243
    const-string v2, "PUT /v1/me/social/profile/shared-playlists"

    .line 244
    .line 245
    iput-object v2, v12, Lx9/W1;->c:Ljava/lang/Object;

    .line 246
    .line 247
    iput v7, v12, Lx9/W1;->f:I

    .line 248
    .line 249
    iget-object v5, v0, Lx9/Z1;->a:Ly9/k;

    .line 250
    .line 251
    move-object v7, v8

    .line 252
    const/4 v8, 0x0

    .line 253
    const/4 v10, 0x0

    .line 254
    move v0, v6

    .line 255
    const-string v6, "/v1/me/social/profile/shared-playlists"

    .line 256
    .line 257
    move-object/from16 v22, v7

    .line 258
    .line 259
    move-object v7, v1

    .line 260
    move-object/from16 v1, v22

    .line 261
    .line 262
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    if-ne v5, v4, :cond_b

    .line 267
    .line 268
    goto/16 :goto_c

    .line 269
    .line 270
    :cond_b
    move-object/from16 v22, v5

    .line 271
    .line 272
    move-object v5, v3

    .line 273
    move-object/from16 v3, v22

    .line 274
    .line 275
    :goto_4
    check-cast v3, Ljk/D;

    .line 276
    .line 277
    if-eqz v3, :cond_c

    .line 278
    .line 279
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 280
    .line 281
    new-instance v8, Ljava/lang/Integer;

    .line 282
    .line 283
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 284
    .line 285
    .line 286
    goto :goto_7

    .line 287
    :goto_5
    move-object v2, v7

    .line 288
    goto :goto_b

    .line 289
    :goto_6
    move-object v2, v7

    .line 290
    goto :goto_a

    .line 291
    :cond_c
    move-object v8, v1

    .line 292
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 293
    .line 294
    sget-object v6, LXj/b;->b:LXj/b;

    .line 295
    .line 296
    new-instance v9, Lx9/V1;

    .line 297
    .line 298
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/V1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 299
    .line 300
    .line 301
    iput-object v5, v12, Lx9/W1;->a:Ljava/lang/Object;

    .line 302
    .line 303
    iput-object v7, v12, Lx9/W1;->b:Ljava/lang/String;

    .line 304
    .line 305
    iput-object v3, v12, Lx9/W1;->c:Ljava/lang/Object;

    .line 306
    .line 307
    iput v0, v12, Lx9/W1;->f:I

    .line 308
    .line 309
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 313
    if-ne v0, v4, :cond_d

    .line 314
    .line 315
    goto/16 :goto_c

    .line 316
    .line 317
    :cond_d
    move-object v2, v7

    .line 318
    :goto_8
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_f

    .line 323
    .line 324
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    if-ne v2, v6, :cond_f

    .line 333
    .line 334
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 338
    .line 339
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 340
    .line 341
    sget-object v2, LXj/b;->b:LXj/b;

    .line 342
    .line 343
    new-instance v5, Lx9/e1;

    .line 344
    .line 345
    invoke-direct {v5, v3, v1}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 346
    .line 347
    .line 348
    iput-object v0, v12, Lx9/W1;->a:Ljava/lang/Object;

    .line 349
    .line 350
    iput-object v1, v12, Lx9/W1;->b:Ljava/lang/String;

    .line 351
    .line 352
    iput-object v1, v12, Lx9/W1;->c:Ljava/lang/Object;

    .line 353
    .line 354
    iput v15, v12, Lx9/W1;->f:I

    .line 355
    .line 356
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    if-ne v3, v4, :cond_e

    .line 361
    .line 362
    goto :goto_c

    .line 363
    :cond_e
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 364
    .line 365
    return-object v0

    .line 366
    :cond_f
    if-eqz v3, :cond_10

    .line 367
    .line 368
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 369
    .line 370
    .line 371
    :cond_10
    return-object v0

    .line 372
    :catchall_1
    move-exception v0

    .line 373
    goto :goto_5

    .line 374
    :catch_1
    move-exception v0

    .line 375
    goto :goto_6

    .line 376
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 385
    :catchall_2
    move-exception v0

    .line 386
    :goto_b
    invoke-virtual {v13, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-eqz v2, :cond_12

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
    if-ne v2, v6, :cond_12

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
    iput-object v0, v12, Lx9/W1;->a:Ljava/lang/Object;

    .line 417
    .line 418
    iput-object v1, v12, Lx9/W1;->b:Ljava/lang/String;

    .line 419
    .line 420
    iput-object v1, v12, Lx9/W1;->c:Ljava/lang/Object;

    .line 421
    .line 422
    iput v14, v12, Lx9/W1;->f:I

    .line 423
    .line 424
    invoke-static {v2, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    if-ne v3, v4, :cond_11

    .line 429
    .line 430
    :goto_c
    return-object v4

    .line 431
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 432
    .line 433
    goto :goto_e

    .line 434
    :cond_12
    if-eqz v3, :cond_13

    .line 435
    .line 436
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 437
    .line 438
    .line 439
    :cond_13
    :goto_e
    throw v0
.end method
