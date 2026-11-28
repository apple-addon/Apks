.class public final Lx9/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/g;


# instance fields
.field public final a:Ly9/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lx9/e;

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
    iput-object p1, p0, Lx9/e;->a:Ly9/k;

    .line 5
    .line 6
    return-void
.end method

.method public static c(Ljava/util/LinkedHashMap;)Ljava/util/Map;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    new-instance v3, Lkotlin/Pair;

    .line 37
    .line 38
    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v3, 0x0

    .line 43
    :goto_1
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-static {v0}, Lbi/H;->y(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p8

    .line 8
    .line 9
    instance-of v4, v3, Lx9/b;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/b;

    .line 15
    .line 16
    iget v5, v4, Lx9/b;->f:I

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
    iput v5, v4, Lx9/b;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/b;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/b;-><init>(Lx9/e;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/b;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/b;->f:I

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
    iget-object v0, v4, Lx9/b;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/b;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/b;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/b;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/b;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/b;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/b;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/b;->a:Ljava/lang/Object;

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
    const-string v6, "timezone"

    .line 126
    .line 127
    move-object/from16 v13, p4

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
    move-object/from16 v14, p5

    .line 137
    .line 138
    invoke-direct {v6, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    new-instance v13, Lkotlin/Pair;

    .line 142
    .line 143
    const-string v14, "limit"

    .line 144
    .line 145
    move-object/from16 v15, p6

    .line 146
    .line 147
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    filled-new-array {v3, v6, v13}, [Lkotlin/Pair;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-static {v3}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    move-object/from16 v6, p7

    .line 159
    .line 160
    invoke-static {v3, v6}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 165
    .line 166
    invoke-static {v3}, Lx9/e;->c(Ljava/util/LinkedHashMap;)Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    new-instance v13, Ljava/util/LinkedHashMap;

    .line 171
    .line 172
    invoke-direct {v13}, Ljava/util/LinkedHashMap;-><init>()V

    .line 173
    .line 174
    .line 175
    if-eqz p1, :cond_6

    .line 176
    .line 177
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 178
    .line 179
    .line 180
    move-result-wide v14

    .line 181
    const-wide/16 v16, 0x0

    .line 182
    .line 183
    cmp-long v14, v14, v16

    .line 184
    .line 185
    if-lez v14, :cond_6

    .line 186
    .line 187
    const-string v14, "X-Dsid"

    .line 188
    .line 189
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v15

    .line 193
    invoke-interface {v13, v14, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    :cond_6
    if-eqz v1, :cond_8

    .line 197
    .line 198
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 199
    .line 200
    .line 201
    move-result v14

    .line 202
    if-eqz v14, :cond_7

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_7
    const-string v14, "User-Agent"

    .line 206
    .line 207
    invoke-interface {v13, v14, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_8
    :goto_1
    if-eqz v2, :cond_a

    .line 211
    .line 212
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    if-eqz v1, :cond_9

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_9
    const-string v1, "Authorization"

    .line 220
    .line 221
    invoke-interface {v13, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    :cond_a
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    iput-object v6, v4, Lx9/b;->a:Ljava/lang/Object;

    .line 228
    .line 229
    const-string v1, "GET"

    .line 230
    .line 231
    iput-object v1, v4, Lx9/b;->b:Ljava/lang/String;

    .line 232
    .line 233
    const-string v2, "GET /v1/intelligence/playlists/ideas"

    .line 234
    .line 235
    iput-object v2, v4, Lx9/b;->c:Ljava/lang/Object;

    .line 236
    .line 237
    iput v11, v4, Lx9/b;->f:I

    .line 238
    .line 239
    iget-object v0, v0, Lx9/e;->a:Ly9/k;

    .line 240
    .line 241
    const/4 v11, 0x0

    .line 242
    const/4 v14, 0x0

    .line 243
    const-string v15, "/v1/intelligence/playlists/ideas"

    .line 244
    .line 245
    move-object/from16 p0, v0

    .line 246
    .line 247
    move-object/from16 p2, v1

    .line 248
    .line 249
    move-object/from16 p5, v3

    .line 250
    .line 251
    move-object/from16 p7, v4

    .line 252
    .line 253
    move/from16 p3, v11

    .line 254
    .line 255
    move-object/from16 p4, v13

    .line 256
    .line 257
    move-object/from16 p6, v14

    .line 258
    .line 259
    move-object/from16 p1, v15

    .line 260
    .line 261
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    move-object/from16 v0, p2

    .line 266
    .line 267
    if-ne v3, v5, :cond_b

    .line 268
    .line 269
    goto/16 :goto_9

    .line 270
    .line 271
    :cond_b
    move-object/from16 v18, v2

    .line 272
    .line 273
    move-object v2, v0

    .line 274
    move-object/from16 v0, v18

    .line 275
    .line 276
    :goto_3
    move-object v1, v3

    .line 277
    check-cast v1, Ljk/D;

    .line 278
    .line 279
    if-eqz v1, :cond_c

    .line 280
    .line 281
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 282
    .line 283
    new-instance v11, Ljava/lang/Integer;

    .line 284
    .line 285
    invoke-direct {v11, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 286
    .line 287
    .line 288
    goto :goto_4

    .line 289
    :cond_c
    move-object v11, v12

    .line 290
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 291
    .line 292
    sget-object v3, LXj/b;->b:LXj/b;

    .line 293
    .line 294
    new-instance v13, Lx9/a;

    .line 295
    .line 296
    invoke-direct {v13, v1, v0, v11, v12}, Lx9/a;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 297
    .line 298
    .line 299
    iput-object v6, v4, Lx9/b;->a:Ljava/lang/Object;

    .line 300
    .line 301
    iput-object v2, v4, Lx9/b;->b:Ljava/lang/String;

    .line 302
    .line 303
    iput-object v1, v4, Lx9/b;->c:Ljava/lang/Object;

    .line 304
    .line 305
    iput v10, v4, Lx9/b;->f:I

    .line 306
    .line 307
    invoke-static {v3, v13, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 311
    if-ne v3, v5, :cond_d

    .line 312
    .line 313
    goto/16 :goto_9

    .line 314
    .line 315
    :cond_d
    :goto_5
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_f

    .line 320
    .line 321
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    if-ne v0, v2, :cond_f

    .line 330
    .line 331
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 335
    .line 336
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 337
    .line 338
    sget-object v0, LXj/b;->b:LXj/b;

    .line 339
    .line 340
    new-instance v2, Lx9/e1;

    .line 341
    .line 342
    invoke-direct {v2, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 343
    .line 344
    .line 345
    iput-object v3, v4, Lx9/b;->a:Ljava/lang/Object;

    .line 346
    .line 347
    iput-object v12, v4, Lx9/b;->b:Ljava/lang/String;

    .line 348
    .line 349
    iput-object v12, v4, Lx9/b;->c:Ljava/lang/Object;

    .line 350
    .line 351
    iput v9, v4, Lx9/b;->f:I

    .line 352
    .line 353
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-ne v0, v5, :cond_e

    .line 358
    .line 359
    goto :goto_9

    .line 360
    :cond_e
    move-object/from16 v18, v3

    .line 361
    .line 362
    move-object v3, v0

    .line 363
    move-object/from16 v0, v18

    .line 364
    .line 365
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 366
    .line 367
    return-object v0

    .line 368
    :cond_f
    if-eqz v1, :cond_10

    .line 369
    .line 370
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 371
    .line 372
    .line 373
    :cond_10
    return-object v3

    .line 374
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 375
    .line 376
    .line 377
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 378
    .line 379
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 383
    :goto_8
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    if-eqz v2, :cond_12

    .line 388
    .line 389
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    if-ne v2, v3, :cond_12

    .line 398
    .line 399
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 403
    .line 404
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 405
    .line 406
    sget-object v2, LXj/b;->b:LXj/b;

    .line 407
    .line 408
    new-instance v3, Lx9/e1;

    .line 409
    .line 410
    invoke-direct {v3, v1, v12}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 411
    .line 412
    .line 413
    iput-object v0, v4, Lx9/b;->a:Ljava/lang/Object;

    .line 414
    .line 415
    iput-object v12, v4, Lx9/b;->b:Ljava/lang/String;

    .line 416
    .line 417
    iput-object v12, v4, Lx9/b;->c:Ljava/lang/Object;

    .line 418
    .line 419
    iput v8, v4, Lx9/b;->f:I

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

.method public final b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljk/B;Lgi/c;)Ljava/lang/Object;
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
    move-object/from16 v3, p11

    .line 8
    .line 9
    instance-of v4, v3, Lx9/d;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/d;

    .line 15
    .line 16
    iget v5, v4, Lx9/d;->f:I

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
    iput v5, v4, Lx9/d;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/d;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/d;-><init>(Lx9/e;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/d;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/d;->f:I

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    const-string v8, "POST"

    .line 41
    .line 42
    const/4 v9, 0x4

    .line 43
    const/4 v10, 0x3

    .line 44
    const/4 v11, 0x2

    .line 45
    const/4 v12, 0x1

    .line 46
    if-eqz v6, :cond_5

    .line 47
    .line 48
    if-eq v6, v12, :cond_4

    .line 49
    .line 50
    if-eq v6, v11, :cond_3

    .line 51
    .line 52
    if-eq v6, v10, :cond_2

    .line 53
    .line 54
    if-eq v6, v9, :cond_1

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
    iget-object v0, v4, Lx9/d;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/d;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/d;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/d;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/d;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/d;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/d;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/d;->a:Ljava/lang/Object;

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
    new-instance v13, Lkotlin/Pair;

    .line 124
    .line 125
    const-string v3, "action"

    .line 126
    .line 127
    move-object/from16 v6, p4

    .line 128
    .line 129
    invoke-direct {v13, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    new-instance v14, Lkotlin/Pair;

    .line 133
    .line 134
    const-string v3, "types"

    .line 135
    .line 136
    move-object/from16 v6, p5

    .line 137
    .line 138
    invoke-direct {v14, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-static/range {p6 .. p6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    new-instance v15, Lkotlin/Pair;

    .line 146
    .line 147
    const-string v6, "with"

    .line 148
    .line 149
    invoke-direct {v15, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    new-instance v3, Lkotlin/Pair;

    .line 153
    .line 154
    const-string v6, "id "

    .line 155
    .line 156
    invoke-direct {v3, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    new-instance v6, Lkotlin/Pair;

    .line 160
    .line 161
    const-string v9, "session"

    .line 162
    .line 163
    invoke-direct {v6, v9, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    new-instance v9, Lkotlin/Pair;

    .line 167
    .line 168
    const-string v10, "revision"

    .line 169
    .line 170
    invoke-direct {v9, v10, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v10, Lkotlin/Pair;

    .line 174
    .line 175
    const-string v11, "positionUUID"

    .line 176
    .line 177
    invoke-direct {v10, v11, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    invoke-static/range {p7 .. p7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    new-instance v7, Lkotlin/Pair;

    .line 185
    .line 186
    const-string v12, "sparseLimit"

    .line 187
    .line 188
    invoke-direct {v7, v12, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    new-instance v11, Lkotlin/Pair;

    .line 192
    .line 193
    const-string v12, "platform"

    .line 194
    .line 195
    move-object/from16 v16, v3

    .line 196
    .line 197
    move-object/from16 v3, p8

    .line 198
    .line 199
    invoke-direct {v11, v12, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    move-object/from16 v17, v6

    .line 203
    .line 204
    move-object/from16 v20, v7

    .line 205
    .line 206
    move-object/from16 v18, v9

    .line 207
    .line 208
    move-object/from16 v19, v10

    .line 209
    .line 210
    move-object/from16 v21, v11

    .line 211
    .line 212
    filled-new-array/range {v13 .. v21}, [Lkotlin/Pair;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    invoke-static {v3}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    move-object/from16 v6, p9

    .line 221
    .line 222
    invoke-static {v3, v6}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 227
    .line 228
    invoke-static {v3}, Lx9/e;->c(Ljava/util/LinkedHashMap;)Ljava/util/Map;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 233
    .line 234
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 235
    .line 236
    .line 237
    if-eqz p1, :cond_6

    .line 238
    .line 239
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 240
    .line 241
    .line 242
    move-result-wide v9

    .line 243
    const-wide/16 v11, 0x0

    .line 244
    .line 245
    cmp-long v9, v9, v11

    .line 246
    .line 247
    if-lez v9, :cond_6

    .line 248
    .line 249
    const-string v9, "X-Dsid"

    .line 250
    .line 251
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v10

    .line 255
    invoke-interface {v7, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    :cond_6
    if-eqz v1, :cond_8

    .line 259
    .line 260
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 261
    .line 262
    .line 263
    move-result v9

    .line 264
    if-eqz v9, :cond_7

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :cond_7
    const-string v9, "User-Agent"

    .line 268
    .line 269
    invoke-interface {v7, v9, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    :cond_8
    :goto_1
    if-eqz v2, :cond_a

    .line 273
    .line 274
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-eqz v1, :cond_9

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_9
    const-string v1, "Authorization"

    .line 282
    .line 283
    invoke-interface {v7, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    :cond_a
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    iput-object v6, v4, Lx9/d;->a:Ljava/lang/Object;

    .line 290
    .line 291
    const-string v1, "POST"

    .line 292
    .line 293
    iput-object v1, v4, Lx9/d;->b:Ljava/lang/String;

    .line 294
    .line 295
    const-string v2, "POST /v1/intelligence/playlists/edit"

    .line 296
    .line 297
    iput-object v2, v4, Lx9/d;->c:Ljava/lang/Object;

    .line 298
    .line 299
    const/4 v9, 0x1

    .line 300
    iput v9, v4, Lx9/d;->f:I

    .line 301
    .line 302
    iget-object v0, v0, Lx9/e;->a:Ly9/k;

    .line 303
    .line 304
    const-string v9, "/v1/intelligence/playlists/edit"

    .line 305
    .line 306
    const/4 v10, 0x0

    .line 307
    move-object/from16 p6, p10

    .line 308
    .line 309
    move-object/from16 p0, v0

    .line 310
    .line 311
    move-object/from16 p2, v1

    .line 312
    .line 313
    move-object/from16 p5, v3

    .line 314
    .line 315
    move-object/from16 p7, v4

    .line 316
    .line 317
    move-object/from16 p4, v7

    .line 318
    .line 319
    move-object/from16 p1, v9

    .line 320
    .line 321
    move/from16 p3, v10

    .line 322
    .line 323
    invoke-virtual/range {p0 .. p7}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    move-object/from16 v0, p2

    .line 328
    .line 329
    if-ne v3, v5, :cond_b

    .line 330
    .line 331
    goto/16 :goto_9

    .line 332
    .line 333
    :cond_b
    move-object/from16 v22, v2

    .line 334
    .line 335
    move-object v2, v0

    .line 336
    move-object/from16 v0, v22

    .line 337
    .line 338
    :goto_3
    move-object v1, v3

    .line 339
    check-cast v1, Ljk/D;

    .line 340
    .line 341
    if-eqz v1, :cond_c

    .line 342
    .line 343
    :try_start_1
    iget v3, v1, Ljk/D;->d:I

    .line 344
    .line 345
    new-instance v7, Ljava/lang/Integer;

    .line 346
    .line 347
    invoke-direct {v7, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 348
    .line 349
    .line 350
    goto :goto_4

    .line 351
    :cond_c
    const/4 v7, 0x0

    .line 352
    :goto_4
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 353
    .line 354
    sget-object v3, LXj/b;->b:LXj/b;

    .line 355
    .line 356
    new-instance v9, Lx9/c;

    .line 357
    .line 358
    const/4 v10, 0x0

    .line 359
    invoke-direct {v9, v1, v0, v7, v10}, Lx9/c;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 360
    .line 361
    .line 362
    iput-object v6, v4, Lx9/d;->a:Ljava/lang/Object;

    .line 363
    .line 364
    iput-object v2, v4, Lx9/d;->b:Ljava/lang/String;

    .line 365
    .line 366
    iput-object v1, v4, Lx9/d;->c:Ljava/lang/Object;

    .line 367
    .line 368
    const/4 v0, 0x2

    .line 369
    iput v0, v4, Lx9/d;->f:I

    .line 370
    .line 371
    invoke-static {v3, v9, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 375
    if-ne v3, v5, :cond_d

    .line 376
    .line 377
    goto/16 :goto_9

    .line 378
    .line 379
    :cond_d
    :goto_5
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    if-eqz v0, :cond_f

    .line 384
    .line 385
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    if-ne v0, v2, :cond_f

    .line 394
    .line 395
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 396
    .line 397
    .line 398
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 399
    .line 400
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 401
    .line 402
    sget-object v0, LXj/b;->b:LXj/b;

    .line 403
    .line 404
    new-instance v2, Lx9/e1;

    .line 405
    .line 406
    const/4 v10, 0x0

    .line 407
    invoke-direct {v2, v1, v10}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 408
    .line 409
    .line 410
    iput-object v3, v4, Lx9/d;->a:Ljava/lang/Object;

    .line 411
    .line 412
    iput-object v10, v4, Lx9/d;->b:Ljava/lang/String;

    .line 413
    .line 414
    iput-object v10, v4, Lx9/d;->c:Ljava/lang/Object;

    .line 415
    .line 416
    const/4 v1, 0x3

    .line 417
    iput v1, v4, Lx9/d;->f:I

    .line 418
    .line 419
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    if-ne v0, v5, :cond_e

    .line 424
    .line 425
    goto :goto_9

    .line 426
    :cond_e
    move-object/from16 v22, v3

    .line 427
    .line 428
    move-object v3, v0

    .line 429
    move-object/from16 v0, v22

    .line 430
    .line 431
    :goto_6
    check-cast v3, Lkotlin/Unit;

    .line 432
    .line 433
    return-object v0

    .line 434
    :cond_f
    if-eqz v1, :cond_10

    .line 435
    .line 436
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 437
    .line 438
    .line 439
    :cond_10
    return-object v3

    .line 440
    :goto_7
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 441
    .line 442
    .line 443
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 444
    .line 445
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 449
    :goto_8
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eqz v2, :cond_12

    .line 454
    .line 455
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 460
    .line 461
    .line 462
    move-result-object v3

    .line 463
    if-ne v2, v3, :cond_12

    .line 464
    .line 465
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 466
    .line 467
    .line 468
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 469
    .line 470
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 471
    .line 472
    sget-object v2, LXj/b;->b:LXj/b;

    .line 473
    .line 474
    new-instance v3, Lx9/e1;

    .line 475
    .line 476
    const/4 v10, 0x0

    .line 477
    invoke-direct {v3, v1, v10}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 478
    .line 479
    .line 480
    iput-object v0, v4, Lx9/d;->a:Ljava/lang/Object;

    .line 481
    .line 482
    iput-object v10, v4, Lx9/d;->b:Ljava/lang/String;

    .line 483
    .line 484
    iput-object v10, v4, Lx9/d;->c:Ljava/lang/Object;

    .line 485
    .line 486
    const/4 v1, 0x4

    .line 487
    iput v1, v4, Lx9/d;->f:I

    .line 488
    .line 489
    invoke-static {v2, v3, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    if-ne v3, v5, :cond_11

    .line 494
    .line 495
    :goto_9
    return-object v5

    .line 496
    :cond_11
    :goto_a
    check-cast v3, Lkotlin/Unit;

    .line 497
    .line 498
    goto :goto_b

    .line 499
    :cond_12
    if-eqz v1, :cond_13

    .line 500
    .line 501
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 502
    .line 503
    .line 504
    :cond_13
    :goto_b
    throw v0
.end method
