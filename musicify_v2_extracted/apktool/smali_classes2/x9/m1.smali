.class public final Lx9/m1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ly9/m;


# instance fields
.field public final a:Ly9/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lx9/m1;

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
    iput-object p1, p0, Lx9/m1;->a:Ly9/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    instance-of v4, v3, Lx9/l1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/l1;

    .line 15
    .line 16
    iget v5, v4, Lx9/l1;->f:I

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
    iput v5, v4, Lx9/l1;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lx9/l1;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lx9/l1;-><init>(Lx9/m1;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lx9/l1;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lx9/l1;->f:I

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
    iget-object v0, v4, Lx9/l1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/l1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/l1;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Ljk/D;

    .line 84
    .line 85
    iget-object v2, v4, Lx9/l1;->b:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, v4, Lx9/l1;->a:Ljava/lang/Object;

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
    iget-object v0, v4, Lx9/l1;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v4, Lx9/l1;->b:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v4, Lx9/l1;->a:Ljava/lang/Object;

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
    const-string v14, "/search/suggestions"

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
    iput-object v6, v4, Lx9/l1;->a:Ljava/lang/Object;

    .line 214
    .line 215
    const-string v1, "GET"

    .line 216
    .line 217
    iput-object v1, v4, Lx9/l1;->b:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v14, v4, Lx9/l1;->c:Ljava/lang/Object;

    .line 220
    .line 221
    iput v11, v4, Lx9/l1;->f:I

    .line 222
    .line 223
    iget-object v0, v0, Lx9/m1;->a:Ly9/k;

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
    new-instance v9, Lx9/k1;

    .line 274
    .line 275
    invoke-direct {v9, v1, v0, v8, v12}, Lx9/k1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 276
    .line 277
    .line 278
    iput-object v6, v4, Lx9/l1;->a:Ljava/lang/Object;

    .line 279
    .line 280
    iput-object v2, v4, Lx9/l1;->b:Ljava/lang/String;

    .line 281
    .line 282
    iput-object v1, v4, Lx9/l1;->c:Ljava/lang/Object;

    .line 283
    .line 284
    iput v10, v4, Lx9/l1;->f:I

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
    iput-object v3, v4, Lx9/l1;->a:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v12, v4, Lx9/l1;->b:Ljava/lang/String;

    .line 327
    .line 328
    iput-object v12, v4, Lx9/l1;->c:Ljava/lang/Object;

    .line 329
    .line 330
    const/4 v1, 0x3

    .line 331
    iput v1, v4, Lx9/l1;->f:I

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
    iput-object v0, v4, Lx9/l1;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v12, v4, Lx9/l1;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v12, v4, Lx9/l1;->c:Ljava/lang/Object;

    .line 398
    .line 399
    const/4 v1, 0x4

    .line 400
    iput v1, v4, Lx9/l1;->f:I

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
