.class public final Lx9/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/l;


# instance fields
.field public final a:Ly9/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lx9/j1;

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
    iput-object p1, p0, Lx9/j1;->a:Ly9/k;

    .line 5
    .line 6
    return-void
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
    instance-of v4, v3, Lx9/i1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/i1;

    .line 15
    .line 16
    iget v5, v4, Lx9/i1;->f:I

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
    iput v5, v4, Lx9/i1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/i1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/i1;-><init>(Lx9/j1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/i1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/i1;->f:I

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
    iget-object v0, v12, Lx9/i1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/i1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/i1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/i1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/i1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/i1;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v12, Lx9/i1;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v2, v12, Lx9/i1;->a:Ljava/lang/Object;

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
    iput-object v3, v12, Lx9/i1;->a:Ljava/lang/Object;

    .line 195
    .line 196
    const-string v1, "GET"

    .line 197
    .line 198
    iput-object v1, v12, Lx9/i1;->b:Ljava/lang/String;

    .line 199
    .line 200
    const-string v2, "GET /v1/me/recent/radio-stations"

    .line 201
    .line 202
    iput-object v2, v12, Lx9/i1;->c:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v12, Lx9/i1;->f:I

    .line 205
    .line 206
    iget-object v5, v0, Lx9/j1;->a:Ly9/k;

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
    const-string v6, "/v1/me/recent/radio-stations"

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
    new-instance v9, Lx9/h1;

    .line 254
    .line 255
    invoke-direct {v9, v3, v2, v8, v1}, Lx9/h1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 256
    .line 257
    .line 258
    iput-object v5, v12, Lx9/i1;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, v12, Lx9/i1;->b:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v3, v12, Lx9/i1;->c:Ljava/lang/Object;

    .line 263
    .line 264
    iput v0, v12, Lx9/i1;->f:I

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
    iput-object v0, v12, Lx9/i1;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, v12, Lx9/i1;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v1, v12, Lx9/i1;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput v15, v12, Lx9/i1;->f:I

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
    iput-object v0, v12, Lx9/i1;->a:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v1, v12, Lx9/i1;->b:Ljava/lang/String;

    .line 376
    .line 377
    iput-object v1, v12, Lx9/i1;->c:Ljava/lang/Object;

    .line 378
    .line 379
    iput v14, v12, Lx9/i1;->f:I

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

.method public final b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljk/C;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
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
    instance-of v4, v3, Lx9/g1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/g1;

    .line 15
    .line 16
    iget v5, v4, Lx9/g1;->f:I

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
    iput v5, v4, Lx9/g1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/g1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/g1;-><init>(Lx9/j1;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/g1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/g1;->f:I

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
    iget-object v0, v12, Lx9/g1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/g1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/g1;->a:Ljava/lang/Object;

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
    iget-object v0, v12, Lx9/g1;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/g1;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/g1;->a:Ljava/lang/Object;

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
    const-string v5, "/v1/me/stations/next-tracks/"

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
    iput-object v3, v12, Lx9/g1;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const-string v1, "POST"

    .line 210
    .line 211
    iput-object v1, v12, Lx9/g1;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v9, v12, Lx9/g1;->c:Ljava/lang/Object;

    .line 214
    .line 215
    iput v7, v12, Lx9/g1;->f:I

    .line 216
    .line 217
    iget-object v0, v0, Lx9/j1;->a:Ly9/k;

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
    new-instance v9, Lx9/f1;

    .line 267
    .line 268
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/f1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 269
    .line 270
    .line 271
    iput-object v5, v12, Lx9/g1;->a:Ljava/lang/Object;

    .line 272
    .line 273
    iput-object v7, v12, Lx9/g1;->b:Ljava/lang/String;

    .line 274
    .line 275
    iput-object v3, v12, Lx9/g1;->c:Ljava/lang/Object;

    .line 276
    .line 277
    iput v0, v12, Lx9/g1;->f:I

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
    iput-object v3, v12, Lx9/g1;->a:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v2, v12, Lx9/g1;->b:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v2, v12, Lx9/g1;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput v15, v12, Lx9/g1;->f:I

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
    iput-object v0, v12, Lx9/g1;->a:Ljava/lang/Object;

    .line 393
    .line 394
    iput-object v2, v12, Lx9/g1;->b:Ljava/lang/String;

    .line 395
    .line 396
    iput-object v2, v12, Lx9/g1;->c:Ljava/lang/Object;

    .line 397
    .line 398
    iput v14, v12, Lx9/g1;->f:I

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
