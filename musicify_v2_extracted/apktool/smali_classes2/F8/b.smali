.class public final LF8/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF8/b$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lz8/f$e;",
            "Lz8/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget-object v0, Lz8/f$e;->ARTWORK:Lz8/f$e;

    .line 2
    .line 3
    new-instance v1, Lz8/e;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-direct {v1, v2}, Lz8/e;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lkotlin/Pair;

    .line 10
    .line 11
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lz8/f$e;->ASSET:Lz8/f$e;

    .line 15
    .line 16
    new-instance v1, Lz8/b;

    .line 17
    .line 18
    invoke-direct {v1}, Lz8/b;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lkotlin/Pair;

    .line 22
    .line 23
    invoke-direct {v3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LF8/b;->a:Ljava/util/Map;

    .line 38
    .line 39
    return-void
.end method

.method public static final a(LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;Lgi/c;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    instance-of v4, v2, LF8/d;

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    move-object v4, v2

    .line 13
    check-cast v4, LF8/d;

    .line 14
    .line 15
    iget v5, v4, LF8/d;->y:I

    .line 16
    .line 17
    const/high16 v6, -0x80000000

    .line 18
    .line 19
    and-int v7, v5, v6

    .line 20
    .line 21
    if-eqz v7, :cond_0

    .line 22
    .line 23
    sub-int/2addr v5, v6

    .line 24
    iput v5, v4, LF8/d;->y:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v4, LF8/d;

    .line 28
    .line 29
    invoke-direct {v4, v0, v2}, LF8/d;-><init>(LF8/b;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v2, v4, LF8/d;->l:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v6, v4, LF8/d;->y:I

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    const-string v10, "HLS"

    .line 40
    .line 41
    packed-switch v6, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :pswitch_0
    iget-object v0, v4, LF8/d;->e:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Lz8/a;

    .line 55
    .line 56
    iget-object v1, v4, LF8/d;->d:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Lu8/b;

    .line 59
    .line 60
    iget-object v5, v4, LF8/d;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v5, LB8/e;

    .line 63
    .line 64
    iget-object v6, v4, LF8/d;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v6, LH8/b;

    .line 67
    .line 68
    iget-object v4, v4, LF8/d;->a:LF8/b;

    .line 69
    .line 70
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_28

    .line 74
    .line 75
    :pswitch_1
    iget-object v0, v4, LF8/d;->e:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, Lz8/a;

    .line 78
    .line 79
    iget-object v1, v4, LF8/d;->d:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v1, Lu8/b;

    .line 82
    .line 83
    iget-object v6, v4, LF8/d;->c:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v6, LB8/e;

    .line 86
    .line 87
    iget-object v10, v4, LF8/d;->b:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v10, LH8/b;

    .line 90
    .line 91
    iget-object v11, v4, LF8/d;->a:LF8/b;

    .line 92
    .line 93
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    move-object v3, v5

    .line 97
    move-object v5, v6

    .line 98
    move-object v6, v10

    .line 99
    goto/16 :goto_25

    .line 100
    .line 101
    :pswitch_2
    iget-object v0, v4, LF8/d;->h:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, LF8/k;

    .line 104
    .line 105
    iget-object v1, v4, LF8/d;->g:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v1, Ljava/lang/String;

    .line 108
    .line 109
    iget-object v6, v4, LF8/d;->f:Lz8/a;

    .line 110
    .line 111
    iget-object v11, v4, LF8/d;->e:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v11, Lz8/a;

    .line 114
    .line 115
    iget-object v12, v4, LF8/d;->d:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v12, Lu8/b;

    .line 118
    .line 119
    iget-object v13, v4, LF8/d;->c:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v13, LB8/e;

    .line 122
    .line 123
    iget-object v14, v4, LF8/d;->b:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v14, LH8/b;

    .line 126
    .line 127
    iget-object v15, v4, LF8/d;->a:LF8/b;

    .line 128
    .line 129
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object v3, v5

    .line 133
    goto/16 :goto_22

    .line 134
    .line 135
    :pswitch_3
    iget-object v0, v4, LF8/d;->k:Ljava/lang/String;

    .line 136
    .line 137
    iget-object v1, v4, LF8/d;->j:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v6, v4, LF8/d;->h:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v6, Ljava/lang/String;

    .line 142
    .line 143
    iget-object v11, v4, LF8/d;->g:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v11, Ljava/lang/String;

    .line 146
    .line 147
    iget-object v12, v4, LF8/d;->f:Lz8/a;

    .line 148
    .line 149
    iget-object v13, v4, LF8/d;->e:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v13, Lu8/b;

    .line 152
    .line 153
    iget-object v14, v4, LF8/d;->d:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v14, LB8/e;

    .line 156
    .line 157
    iget-object v15, v4, LF8/d;->c:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v15, LH8/b;

    .line 160
    .line 161
    iget-object v9, v4, LF8/d;->b:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v9, Landroid/content/Context;

    .line 164
    .line 165
    iget-object v8, v4, LF8/d;->a:LF8/b;

    .line 166
    .line 167
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :goto_1
    move-object/from16 v17, v11

    .line 171
    .line 172
    goto/16 :goto_b

    .line 173
    .line 174
    :pswitch_4
    iget-object v0, v4, LF8/d;->f:Lz8/a;

    .line 175
    .line 176
    iget-object v1, v4, LF8/d;->e:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v1, Lu8/b;

    .line 179
    .line 180
    iget-object v6, v4, LF8/d;->d:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v6, LB8/e;

    .line 183
    .line 184
    iget-object v8, v4, LF8/d;->c:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v8, LH8/b;

    .line 187
    .line 188
    iget-object v9, v4, LF8/d;->b:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v9, Landroid/content/Context;

    .line 191
    .line 192
    iget-object v11, v4, LF8/d;->a:LF8/b;

    .line 193
    .line 194
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_5

    .line 198
    .line 199
    :pswitch_5
    iget-object v0, v4, LF8/d;->g:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v0, Ljava/io/File;

    .line 202
    .line 203
    iget-object v1, v4, LF8/d;->f:Lz8/a;

    .line 204
    .line 205
    iget-object v6, v4, LF8/d;->e:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v6, Lu8/b;

    .line 208
    .line 209
    iget-object v8, v4, LF8/d;->d:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v8, LB8/e;

    .line 212
    .line 213
    iget-object v9, v4, LF8/d;->c:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v9, LH8/b;

    .line 216
    .line 217
    iget-object v11, v4, LF8/d;->b:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v11, Landroid/content/Context;

    .line 220
    .line 221
    iget-object v12, v4, LF8/d;->a:LF8/b;

    .line 222
    .line 223
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    move-object/from16 v26, v2

    .line 227
    .line 228
    move-object v2, v1

    .line 229
    move-object v1, v9

    .line 230
    move-object/from16 v9, v26

    .line 231
    .line 232
    goto :goto_3

    .line 233
    :pswitch_6
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    new-instance v2, Lz8/a;

    .line 237
    .line 238
    invoke-direct {v2}, Lz8/a;-><init>()V

    .line 239
    .line 240
    .line 241
    iget-wide v8, v1, LH8/b;->a:J

    .line 242
    .line 243
    invoke-static/range {p1 .. p1}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    sget-object v8, Lja/J;->a:Lja/J;

    .line 248
    .line 249
    iput-object v0, v4, LF8/d;->a:LF8/b;

    .line 250
    .line 251
    move-object/from16 v9, p1

    .line 252
    .line 253
    iput-object v9, v4, LF8/d;->b:Ljava/lang/Object;

    .line 254
    .line 255
    iput-object v1, v4, LF8/d;->c:Ljava/lang/Object;

    .line 256
    .line 257
    move-object/from16 v11, p3

    .line 258
    .line 259
    iput-object v11, v4, LF8/d;->d:Ljava/lang/Object;

    .line 260
    .line 261
    move-object/from16 v12, p4

    .line 262
    .line 263
    iput-object v12, v4, LF8/d;->e:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v2, v4, LF8/d;->f:Lz8/a;

    .line 266
    .line 267
    iput-object v6, v4, LF8/d;->g:Ljava/lang/Object;

    .line 268
    .line 269
    iput v3, v4, LF8/d;->y:I

    .line 270
    .line 271
    invoke-virtual {v8, v4}, Lja/J;->b(Lgi/c;)Ljava/lang/Enum;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    if-ne v8, v5, :cond_1

    .line 276
    .line 277
    :goto_2
    move-object v3, v5

    .line 278
    goto/16 :goto_27

    .line 279
    .line 280
    :cond_1
    move-object/from16 v26, v12

    .line 281
    .line 282
    move-object v12, v0

    .line 283
    move-object v0, v6

    .line 284
    move-object/from16 v6, v26

    .line 285
    .line 286
    move-object/from16 v26, v9

    .line 287
    .line 288
    move-object v9, v8

    .line 289
    move-object v8, v11

    .line 290
    move-object/from16 v11, v26

    .line 291
    .line 292
    :goto_3
    check-cast v9, Lcom/apple/android/music/download/g;

    .line 293
    .line 294
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    if-nez v0, :cond_4

    .line 298
    .line 299
    sget-object v13, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 300
    .line 301
    if-ne v9, v13, :cond_4

    .line 302
    .line 303
    invoke-static {}, Ls8/j;->h()Z

    .line 304
    .line 305
    .line 306
    move-result v9

    .line 307
    if-nez v9, :cond_4

    .line 308
    .line 309
    iput-object v12, v4, LF8/d;->a:LF8/b;

    .line 310
    .line 311
    iput-object v11, v4, LF8/d;->b:Ljava/lang/Object;

    .line 312
    .line 313
    iput-object v1, v4, LF8/d;->c:Ljava/lang/Object;

    .line 314
    .line 315
    iput-object v8, v4, LF8/d;->d:Ljava/lang/Object;

    .line 316
    .line 317
    iput-object v6, v4, LF8/d;->e:Ljava/lang/Object;

    .line 318
    .line 319
    iput-object v2, v4, LF8/d;->f:Lz8/a;

    .line 320
    .line 321
    iput-object v7, v4, LF8/d;->g:Ljava/lang/Object;

    .line 322
    .line 323
    const/4 v0, 0x2

    .line 324
    iput v0, v4, LF8/d;->y:I

    .line 325
    .line 326
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    sget-object v9, LNj/C0;->a:LNj/C0;

    .line 330
    .line 331
    new-instance v13, LF8/g;

    .line 332
    .line 333
    invoke-direct {v13, v0, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 334
    .line 335
    .line 336
    invoke-static {v9, v13, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    if-ne v0, v5, :cond_2

    .line 341
    .line 342
    goto :goto_4

    .line 343
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 344
    .line 345
    :goto_4
    if-ne v0, v5, :cond_3

    .line 346
    .line 347
    goto :goto_2

    .line 348
    :cond_3
    move-object v0, v8

    .line 349
    move-object v8, v1

    .line 350
    move-object v1, v6

    .line 351
    move-object v6, v0

    .line 352
    move-object v0, v2

    .line 353
    move-object v9, v11

    .line 354
    move-object v11, v12

    .line 355
    :goto_5
    invoke-static {v9}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    move-object v12, v6

    .line 360
    move-object v6, v1

    .line 361
    move-object v1, v8

    .line 362
    move-object v8, v12

    .line 363
    move-object v12, v0

    .line 364
    move-object v0, v2

    .line 365
    move-object/from16 v17, v11

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_4
    move-object v9, v11

    .line 369
    move-object/from16 v17, v12

    .line 370
    .line 371
    move-object v12, v2

    .line 372
    :goto_6
    if-nez v0, :cond_5

    .line 373
    .line 374
    new-instance v0, LF8/a;

    .line 375
    .line 376
    const-string v1, "fetchAssetData AssetDirectory is null or empty this should not be happening"

    .line 377
    .line 378
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-interface {v8, v0}, LB8/e;->a(Ljava/lang/Exception;)V

    .line 382
    .line 383
    .line 384
    sget-object v0, LF8/h;->STORE_ERROR:LF8/h;

    .line 385
    .line 386
    invoke-virtual {v12, v0}, Lz8/a;->a(LF8/h;)V

    .line 387
    .line 388
    .line 389
    return-object v12

    .line 390
    :cond_5
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v11

    .line 394
    iget v0, v1, LH8/b;->c:I

    .line 395
    .line 396
    if-ne v0, v3, :cond_7

    .line 397
    .line 398
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    if-eqz v0, :cond_7

    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-nez v0, :cond_6

    .line 409
    .line 410
    goto :goto_7

    .line 411
    :cond_6
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    move-object/from16 v20, v0

    .line 416
    .line 417
    goto :goto_8

    .line 418
    :cond_7
    :goto_7
    move-object/from16 v20, v7

    .line 419
    .line 420
    :goto_8
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 421
    .line 422
    .line 423
    invoke-static {v1}, LF8/b;->c(LH8/b;)Z

    .line 424
    .line 425
    .line 426
    move-result v0

    .line 427
    if-eqz v0, :cond_8

    .line 428
    .line 429
    const-string v0, "V"

    .line 430
    .line 431
    :goto_9
    move-object/from16 v19, v0

    .line 432
    .line 433
    goto :goto_a

    .line 434
    :cond_8
    const-string v0, "S"

    .line 435
    .line 436
    goto :goto_9

    .line 437
    :goto_a
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 438
    .line 439
    sget-object v0, LXj/b;->b:LXj/b;

    .line 440
    .line 441
    new-instance v16, LF8/e;

    .line 442
    .line 443
    const/16 v21, 0x0

    .line 444
    .line 445
    move-object/from16 v18, v1

    .line 446
    .line 447
    invoke-direct/range {v16 .. v21}, LF8/e;-><init>(LF8/b;LH8/b;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 448
    .line 449
    .line 450
    move-object/from16 v13, v16

    .line 451
    .line 452
    move-object/from16 v2, v17

    .line 453
    .line 454
    iput-object v2, v4, LF8/d;->a:LF8/b;

    .line 455
    .line 456
    iput-object v9, v4, LF8/d;->b:Ljava/lang/Object;

    .line 457
    .line 458
    iput-object v1, v4, LF8/d;->c:Ljava/lang/Object;

    .line 459
    .line 460
    iput-object v8, v4, LF8/d;->d:Ljava/lang/Object;

    .line 461
    .line 462
    iput-object v6, v4, LF8/d;->e:Ljava/lang/Object;

    .line 463
    .line 464
    iput-object v12, v4, LF8/d;->f:Lz8/a;

    .line 465
    .line 466
    iput-object v11, v4, LF8/d;->g:Ljava/lang/Object;

    .line 467
    .line 468
    const-string v14, ""

    .line 469
    .line 470
    iput-object v14, v4, LF8/d;->h:Ljava/lang/Object;

    .line 471
    .line 472
    iput-object v14, v4, LF8/d;->j:Ljava/lang/String;

    .line 473
    .line 474
    iput-object v14, v4, LF8/d;->k:Ljava/lang/String;

    .line 475
    .line 476
    const/4 v15, 0x3

    .line 477
    iput v15, v4, LF8/d;->y:I

    .line 478
    .line 479
    invoke-static {v0, v13, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    if-ne v0, v5, :cond_9

    .line 484
    .line 485
    goto/16 :goto_2

    .line 486
    .line 487
    :cond_9
    move-object v15, v1

    .line 488
    move-object v13, v6

    .line 489
    move-object v1, v14

    .line 490
    move-object v6, v1

    .line 491
    move-object v14, v8

    .line 492
    move-object v8, v2

    .line 493
    move-object v2, v0

    .line 494
    move-object v0, v6

    .line 495
    goto/16 :goto_1

    .line 496
    .line 497
    :goto_b
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 498
    .line 499
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->error()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 500
    .line 501
    .line 502
    move-result-object v11

    .line 503
    move-object/from16 v22, v7

    .line 504
    .line 505
    const-string v7, " playbackId: "

    .line 506
    .line 507
    const-string v3, "DownloadFactoryImpl"

    .line 508
    .line 509
    if-eqz v11, :cond_e

    .line 510
    .line 511
    move-object/from16 p0, v0

    .line 512
    .line 513
    new-instance v0, LF8/a;

    .line 514
    .line 515
    move-object/from16 p1, v1

    .line 516
    .line 517
    invoke-virtual {v11}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    move-object/from16 v24, v5

    .line 522
    .line 523
    move-object/from16 p2, v6

    .line 524
    .line 525
    invoke-virtual {v11}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getExtErrorCode()J

    .line 526
    .line 527
    .line 528
    move-result-wide v5

    .line 529
    move-object/from16 p3, v2

    .line 530
    .line 531
    invoke-virtual {v11}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    move-object/from16 p4, v11

    .line 536
    .line 537
    new-instance v11, Ljava/lang/StringBuilder;

    .line 538
    .line 539
    move-object/from16 v25, v4

    .line 540
    .line 541
    const-string v4, "storeErrCode: "

    .line 542
    .line 543
    invoke-direct {v11, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    const-string v1, " extErrCode: "

    .line 550
    .line 551
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v11, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    const-string v1, " msg: "

    .line 558
    .line 559
    invoke-static {v11, v1, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v2

    .line 563
    invoke-direct {v0, v2}, LF8/a;-><init>(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    invoke-interface {v14, v0}, LB8/e;->a(Ljava/lang/Exception;)V

    .line 567
    .line 568
    .line 569
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->cancelsPurchaseBatch()Z

    .line 570
    .line 571
    .line 572
    move-result v0

    .line 573
    if-eqz v0, :cond_a

    .line 574
    .line 575
    sget-object v0, LF8/h;->CANCEL_BATCH:LF8/h;

    .line 576
    .line 577
    invoke-virtual {v12, v0}, Lz8/a;->a(LF8/h;)V

    .line 578
    .line 579
    .line 580
    iget-wide v0, v15, LH8/b;->a:J

    .line 581
    .line 582
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 583
    .line 584
    .line 585
    move-result-object v0

    .line 586
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getExtErrorCode()J

    .line 587
    .line 588
    .line 589
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    return-object v12

    .line 596
    :cond_a
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    sget-object v2, LF8/b$a;->a:[I

    .line 601
    .line 602
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 603
    .line 604
    .line 605
    move-result v0

    .line 606
    aget v0, v2, v0

    .line 607
    .line 608
    const/4 v2, 0x1

    .line 609
    if-eq v0, v2, :cond_d

    .line 610
    .line 611
    const/4 v2, 0x2

    .line 612
    if-eq v0, v2, :cond_b

    .line 613
    .line 614
    iget-wide v0, v15, LH8/b;->a:J

    .line 615
    .line 616
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getExtErrorCode()J

    .line 621
    .line 622
    .line 623
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    sget-object v0, LF8/h;->RETRY_ITEM:LF8/h;

    .line 630
    .line 631
    invoke-virtual {v12, v0}, Lz8/a;->a(LF8/h;)V

    .line 632
    .line 633
    .line 634
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 635
    .line 636
    goto/16 :goto_20

    .line 637
    .line 638
    :cond_b
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getExtErrorCode()J

    .line 639
    .line 640
    .line 641
    iget-wide v0, v15, LH8/b;->a:J

    .line 642
    .line 643
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 647
    .line 648
    .line 649
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 654
    .line 655
    .line 656
    invoke-static {v9}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 657
    .line 658
    .line 659
    move-result v0

    .line 660
    if-eqz v0, :cond_c

    .line 661
    .line 662
    sget-object v0, LF8/h;->RETRY_ITEM:LF8/h;

    .line 663
    .line 664
    goto :goto_c

    .line 665
    :cond_c
    sget-object v0, LF8/h;->IGNORE:LF8/h;

    .line 666
    .line 667
    :goto_c
    invoke-virtual {v12, v0}, Lz8/a;->a(LF8/h;)V

    .line 668
    .line 669
    .line 670
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 671
    .line 672
    goto/16 :goto_20

    .line 673
    .line 674
    :cond_d
    sget-object v0, LF8/h;->STORE_ERROR:LF8/h;

    .line 675
    .line 676
    invoke-virtual {v12, v0}, Lz8/a;->a(LF8/h;)V

    .line 677
    .line 678
    .line 679
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    iput-object v0, v12, Lz8/a;->n:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 684
    .line 685
    iget-wide v4, v15, LH8/b;->a:J

    .line 686
    .line 687
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v0

    .line 691
    const-string v2, "fetchAssetData() iTunes STORE ERROR item persistentId: "

    .line 692
    .line 693
    invoke-static {v4, v5, v2, v7}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    iget-wide v4, v15, LH8/b;->b:J

    .line 698
    .line 699
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 700
    .line 701
    .line 702
    const-string v4, " name: "

    .line 703
    .line 704
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 705
    .line 706
    .line 707
    iget-object v4, v15, LH8/b;->e:Ljava/lang/String;

    .line 708
    .line 709
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 710
    .line 711
    .line 712
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 713
    .line 714
    .line 715
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 716
    .line 717
    .line 718
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 723
    .line 724
    .line 725
    move-result v0

    .line 726
    invoke-static {v0}, LNj/K;->c(I)V

    .line 727
    .line 728
    .line 729
    goto/16 :goto_20

    .line 730
    .line 731
    :cond_e
    move-object/from16 p0, v0

    .line 732
    .line 733
    move-object/from16 p1, v1

    .line 734
    .line 735
    move-object/from16 p3, v2

    .line 736
    .line 737
    move-object/from16 v25, v4

    .line 738
    .line 739
    move-object/from16 v24, v5

    .line 740
    .line 741
    move-object/from16 p2, v6

    .line 742
    .line 743
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->items()Ljava/util/List;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    move-object v1, v0

    .line 748
    check-cast v1, Ljava/util/Collection;

    .line 749
    .line 750
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 751
    .line 752
    .line 753
    move-result v1

    .line 754
    if-nez v1, :cond_25

    .line 755
    .line 756
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    check-cast v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;

    .line 761
    .line 762
    if-eqz v0, :cond_f

    .line 763
    .line 764
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->assets()Ljava/util/List;

    .line 765
    .line 766
    .line 767
    move-result-object v0

    .line 768
    goto :goto_d

    .line 769
    :cond_f
    move-object/from16 v0, v22

    .line 770
    .line 771
    :goto_d
    if-eqz v0, :cond_10

    .line 772
    .line 773
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 774
    .line 775
    .line 776
    move-result v2

    .line 777
    goto :goto_e

    .line 778
    :cond_10
    const/4 v2, 0x0

    .line 779
    :goto_e
    iget-object v3, v8, LF8/b;->a:Ljava/util/Map;

    .line 780
    .line 781
    sget-object v4, Lz8/f$e;->ASSET:Lz8/f$e;

    .line 782
    .line 783
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v3

    .line 787
    instance-of v4, v3, Lz8/b;

    .line 788
    .line 789
    if-eqz v4, :cond_11

    .line 790
    .line 791
    check-cast v3, Lz8/b;

    .line 792
    .line 793
    goto :goto_f

    .line 794
    :cond_11
    move-object/from16 v3, v22

    .line 795
    .line 796
    :goto_f
    sget-object v4, Lz8/c;->b:[Ljava/lang/String;

    .line 797
    .line 798
    if-eqz v3, :cond_12

    .line 799
    .line 800
    iget-object v5, v3, Lz8/b;->e:[Ljava/lang/String;

    .line 801
    .line 802
    if-nez v5, :cond_13

    .line 803
    .line 804
    :cond_12
    move-object v5, v4

    .line 805
    :cond_13
    if-eqz v3, :cond_14

    .line 806
    .line 807
    iget-object v3, v3, Lz8/b;->d:[Ljava/lang/String;

    .line 808
    .line 809
    goto :goto_10

    .line 810
    :cond_14
    sget-object v3, Lz8/c;->c:[Ljava/lang/String;

    .line 811
    .line 812
    :goto_10
    invoke-static {v15}, LF8/b;->c(LH8/b;)Z

    .line 813
    .line 814
    .line 815
    move-result v6

    .line 816
    if-eqz v6, :cond_15

    .line 817
    .line 818
    move-object v5, v3

    .line 819
    :cond_15
    array-length v3, v5

    .line 820
    const/4 v6, 0x0

    .line 821
    :goto_11
    if-ge v6, v3, :cond_1a

    .line 822
    .line 823
    aget-object v7, v5, v6

    .line 824
    .line 825
    const/4 v11, 0x0

    .line 826
    :goto_12
    if-ge v11, v2, :cond_19

    .line 827
    .line 828
    if-eqz v0, :cond_16

    .line 829
    .line 830
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    move-result-object v16

    .line 834
    check-cast v16, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 835
    .line 836
    move-object/from16 v1, v16

    .line 837
    .line 838
    :goto_13
    const/16 p3, 0x0

    .line 839
    .line 840
    goto :goto_14

    .line 841
    :cond_16
    move-object/from16 v1, v22

    .line 842
    .line 843
    goto :goto_13

    .line 844
    :goto_14
    move/from16 v16, v3

    .line 845
    .line 846
    if-eqz v1, :cond_18

    .line 847
    .line 848
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    move-result-object v3

    .line 852
    move-object/from16 p4, v4

    .line 853
    .line 854
    const/4 v4, 0x1

    .line 855
    invoke-static {v7, v3, v4}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 856
    .line 857
    .line 858
    move-result v3

    .line 859
    if-eqz v3, :cond_17

    .line 860
    .line 861
    invoke-static {v12, v1}, LF8/b;->d(Lz8/a;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;)V

    .line 862
    .line 863
    .line 864
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v3

    .line 868
    iput-object v3, v12, Lz8/a;->k:Ljava/lang/String;

    .line 869
    .line 870
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->itemId()J

    .line 871
    .line 872
    .line 873
    move-result-wide v3

    .line 874
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 875
    .line 876
    .line 877
    move-result-object v3

    .line 878
    iput-object v3, v12, Lz8/a;->b:Ljava/lang/String;

    .line 879
    .line 880
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hlsKeyServerProtocolType()Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v6

    .line 884
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hlsKeyServerUrl()Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object v3

    .line 888
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hlsKeyCertUrl()Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v1

    .line 892
    goto :goto_17

    .line 893
    :cond_17
    :goto_15
    const/16 v23, 0x1

    .line 894
    .line 895
    goto :goto_16

    .line 896
    :cond_18
    move-object/from16 p4, v4

    .line 897
    .line 898
    goto :goto_15

    .line 899
    :goto_16
    add-int/lit8 v11, v11, 0x1

    .line 900
    .line 901
    move-object/from16 v4, p4

    .line 902
    .line 903
    move/from16 v3, v16

    .line 904
    .line 905
    goto :goto_12

    .line 906
    :cond_19
    move/from16 v16, v3

    .line 907
    .line 908
    move-object/from16 p4, v4

    .line 909
    .line 910
    const/16 p3, 0x0

    .line 911
    .line 912
    const/16 v23, 0x1

    .line 913
    .line 914
    add-int/lit8 v6, v6, 0x1

    .line 915
    .line 916
    goto :goto_11

    .line 917
    :cond_1a
    move-object/from16 p4, v4

    .line 918
    .line 919
    const/16 p3, 0x0

    .line 920
    .line 921
    move-object/from16 v1, p0

    .line 922
    .line 923
    move-object/from16 v3, p1

    .line 924
    .line 925
    move-object/from16 v6, p2

    .line 926
    .line 927
    :goto_17
    aget-object v4, p4, p3

    .line 928
    .line 929
    move/from16 v5, p3

    .line 930
    .line 931
    :goto_18
    if-ge v5, v2, :cond_1e

    .line 932
    .line 933
    if-eqz v0, :cond_1b

    .line 934
    .line 935
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object v7

    .line 939
    check-cast v7, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 940
    .line 941
    goto :goto_19

    .line 942
    :cond_1b
    move-object/from16 v7, v22

    .line 943
    .line 944
    :goto_19
    if-eqz v7, :cond_1d

    .line 945
    .line 946
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v11

    .line 950
    move-object/from16 p3, v0

    .line 951
    .line 952
    const/4 v0, 0x1

    .line 953
    invoke-static {v4, v11, v0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 954
    .line 955
    .line 956
    move-result v11

    .line 957
    if-eqz v11, :cond_1c

    .line 958
    .line 959
    new-instance v0, Lz8/a;

    .line 960
    .line 961
    invoke-direct {v0}, Lz8/a;-><init>()V

    .line 962
    .line 963
    .line 964
    invoke-static {v0, v7}, LF8/b;->d(Lz8/a;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v2

    .line 971
    iput-object v2, v0, Lz8/a;->k:Ljava/lang/String;

    .line 972
    .line 973
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->itemId()J

    .line 974
    .line 975
    .line 976
    move-result-wide v4

    .line 977
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v2

    .line 981
    iput-object v2, v0, Lz8/a;->b:Ljava/lang/String;

    .line 982
    .line 983
    goto :goto_1c

    .line 984
    :cond_1c
    :goto_1a
    const/16 v23, 0x1

    .line 985
    .line 986
    goto :goto_1b

    .line 987
    :cond_1d
    move-object/from16 p3, v0

    .line 988
    .line 989
    goto :goto_1a

    .line 990
    :goto_1b
    add-int/lit8 v5, v5, 0x1

    .line 991
    .line 992
    move-object/from16 v0, p3

    .line 993
    .line 994
    goto :goto_18

    .line 995
    :cond_1e
    move-object/from16 p3, v0

    .line 996
    .line 997
    move-object/from16 v0, v22

    .line 998
    .line 999
    :goto_1c
    iget-object v2, v12, Lz8/a;->k:Ljava/lang/String;

    .line 1000
    .line 1001
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v2

    .line 1005
    if-nez v2, :cond_20

    .line 1006
    .line 1007
    iget-object v2, v12, Lz8/a;->g:Ljava/lang/String;

    .line 1008
    .line 1009
    if-nez v2, :cond_20

    .line 1010
    .line 1011
    if-eqz p3, :cond_1f

    .line 1012
    .line 1013
    invoke-static/range {p3 .. p3}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v2

    .line 1017
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 1018
    .line 1019
    goto :goto_1d

    .line 1020
    :cond_1f
    move-object/from16 v2, v22

    .line 1021
    .line 1022
    :goto_1d
    if-eqz v2, :cond_20

    .line 1023
    .line 1024
    invoke-static {v12, v2}, LF8/b;->d(Lz8/a;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;)V

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v2

    .line 1031
    iput-object v2, v12, Lz8/a;->k:Ljava/lang/String;

    .line 1032
    .line 1033
    :cond_20
    if-eqz v13, :cond_21

    .line 1034
    .line 1035
    sget-object v2, Lu8/a$a;->NETWORK:Lu8/a$a;

    .line 1036
    .line 1037
    invoke-interface {v13, v2}, Lu8/b;->a(Lu8/a$a;)Lu8/a;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v2

    .line 1041
    goto :goto_1e

    .line 1042
    :cond_21
    move-object/from16 v2, v22

    .line 1043
    .line 1044
    :goto_1e
    check-cast v2, Lu8/e;

    .line 1045
    .line 1046
    new-instance v4, Lkotlin/jvm/internal/F;

    .line 1047
    .line 1048
    invoke-direct {v4}, Lkotlin/jvm/internal/F;-><init>()V

    .line 1049
    .line 1050
    .line 1051
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v5

    .line 1055
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1056
    .line 1057
    .line 1058
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v5

    .line 1062
    check-cast v5, Lmb/b;

    .line 1063
    .line 1064
    invoke-virtual {v5, v9}, Lmb/b;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v5

    .line 1068
    iput-object v5, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1069
    .line 1070
    const-string v7, "wifi"

    .line 1071
    .line 1072
    invoke-virtual {v5, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1073
    .line 1074
    .line 1075
    move-result v5

    .line 1076
    const-string v7, "element"

    .line 1077
    .line 1078
    if-eqz v5, :cond_22

    .line 1079
    .line 1080
    iget-object v4, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1081
    .line 1082
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1083
    .line 1084
    .line 1085
    check-cast v4, Ljava/lang/String;

    .line 1086
    .line 1087
    goto :goto_1f

    .line 1088
    :cond_22
    sget-object v5, Lec/b;->INSTANCE:Lec/b;

    .line 1089
    .line 1090
    invoke-virtual {v5}, Lec/b;->p()Z

    .line 1091
    .line 1092
    .line 1093
    move-result v9

    .line 1094
    if-eqz v9, :cond_23

    .line 1095
    .line 1096
    invoke-virtual {v5}, Lec/b;->q()Lzh/i;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v5

    .line 1100
    new-instance v9, LF8/f;

    .line 1101
    .line 1102
    invoke-direct {v9, v4}, LF8/f;-><init>(Lkotlin/jvm/internal/F;)V

    .line 1103
    .line 1104
    .line 1105
    sget-object v11, LFh/a;->e:LFh/a$j;

    .line 1106
    .line 1107
    invoke-virtual {v5, v9, v11}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v5

    .line 1111
    invoke-static {v5}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 1112
    .line 1113
    .line 1114
    :cond_23
    iget-object v4, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1115
    .line 1116
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1117
    .line 1118
    .line 1119
    check-cast v4, Ljava/lang/String;

    .line 1120
    .line 1121
    :goto_1f
    if-nez v2, :cond_24

    .line 1122
    .line 1123
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1124
    .line 1125
    move-object/from16 v19, v1

    .line 1126
    .line 1127
    move-object/from16 v18, v3

    .line 1128
    .line 1129
    move-object/from16 v20, v6

    .line 1130
    .line 1131
    move-object v6, v0

    .line 1132
    goto :goto_21

    .line 1133
    :cond_24
    throw v22

    .line 1134
    :cond_25
    iget-wide v0, v15, LH8/b;->a:J

    .line 1135
    .line 1136
    const-string v2, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: "

    .line 1137
    .line 1138
    invoke-static {v0, v1, v2, v7}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v0

    .line 1142
    iget-wide v1, v15, LH8/b;->b:J

    .line 1143
    .line 1144
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1145
    .line 1146
    .line 1147
    const-string v1, " "

    .line 1148
    .line 1149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1150
    .line 1151
    .line 1152
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v0

    .line 1156
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1157
    .line 1158
    .line 1159
    move-result v0

    .line 1160
    invoke-static {v0}, LNj/K;->c(I)V

    .line 1161
    .line 1162
    .line 1163
    :goto_20
    move-object/from16 v19, p0

    .line 1164
    .line 1165
    move-object/from16 v18, p1

    .line 1166
    .line 1167
    move-object/from16 v20, p2

    .line 1168
    .line 1169
    move-object/from16 v6, v22

    .line 1170
    .line 1171
    :goto_21
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1172
    .line 1173
    .line 1174
    invoke-static {v15}, LF8/b;->c(LH8/b;)Z

    .line 1175
    .line 1176
    .line 1177
    move-result v0

    .line 1178
    iget-wide v1, v15, LH8/b;->b:J

    .line 1179
    .line 1180
    if-eqz v0, :cond_26

    .line 1181
    .line 1182
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1183
    .line 1184
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1185
    .line 1186
    .line 1187
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1188
    .line 1189
    .line 1190
    const-string v3, ".m4v"

    .line 1191
    .line 1192
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1193
    .line 1194
    .line 1195
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v0

    .line 1199
    iput-object v0, v12, Lz8/a;->i:Ljava/lang/String;

    .line 1200
    .line 1201
    :cond_26
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v0

    .line 1205
    iput-object v0, v12, Lz8/a;->a:Ljava/lang/String;

    .line 1206
    .line 1207
    iget-object v0, v12, Lz8/a;->k:Ljava/lang/String;

    .line 1208
    .line 1209
    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1210
    .line 1211
    .line 1212
    move-result v0

    .line 1213
    if-eqz v0, :cond_2b

    .line 1214
    .line 1215
    new-instance v16, LF8/k;

    .line 1216
    .line 1217
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1218
    .line 1219
    .line 1220
    move-object/from16 v21, v12

    .line 1221
    .line 1222
    invoke-direct/range {v16 .. v21}, LF8/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz8/a;)V

    .line 1223
    .line 1224
    .line 1225
    move-object/from16 v0, v16

    .line 1226
    .line 1227
    move-object/from16 v1, v17

    .line 1228
    .line 1229
    move-object/from16 v11, v21

    .line 1230
    .line 1231
    move-object/from16 v4, v25

    .line 1232
    .line 1233
    iput-object v8, v4, LF8/d;->a:LF8/b;

    .line 1234
    .line 1235
    iput-object v15, v4, LF8/d;->b:Ljava/lang/Object;

    .line 1236
    .line 1237
    iput-object v14, v4, LF8/d;->c:Ljava/lang/Object;

    .line 1238
    .line 1239
    iput-object v13, v4, LF8/d;->d:Ljava/lang/Object;

    .line 1240
    .line 1241
    iput-object v11, v4, LF8/d;->e:Ljava/lang/Object;

    .line 1242
    .line 1243
    iput-object v6, v4, LF8/d;->f:Lz8/a;

    .line 1244
    .line 1245
    iput-object v1, v4, LF8/d;->g:Ljava/lang/Object;

    .line 1246
    .line 1247
    iput-object v0, v4, LF8/d;->h:Ljava/lang/Object;

    .line 1248
    .line 1249
    move-object/from16 v2, v22

    .line 1250
    .line 1251
    iput-object v2, v4, LF8/d;->j:Ljava/lang/String;

    .line 1252
    .line 1253
    iput-object v2, v4, LF8/d;->k:Ljava/lang/String;

    .line 1254
    .line 1255
    const/4 v2, 0x4

    .line 1256
    iput v2, v4, LF8/d;->y:I

    .line 1257
    .line 1258
    invoke-virtual {v0, v4}, LF8/k;->k(Lgi/c;)Ljava/lang/Object;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v2

    .line 1262
    move-object/from16 v3, v24

    .line 1263
    .line 1264
    if-ne v2, v3, :cond_27

    .line 1265
    .line 1266
    goto/16 :goto_27

    .line 1267
    .line 1268
    :cond_27
    move-object v12, v13

    .line 1269
    move-object v13, v14

    .line 1270
    move-object v14, v15

    .line 1271
    move-object v15, v8

    .line 1272
    :goto_22
    iget-object v0, v0, LF8/k;->g:LF8/h;

    .line 1273
    .line 1274
    if-eqz v0, :cond_2a

    .line 1275
    .line 1276
    sget-object v2, LF8/h;->RETRY_DIFFERENT_FLAVOR:LF8/h;

    .line 1277
    .line 1278
    const-string v5, "fetchAssetData set Asset Data failed: "

    .line 1279
    .line 1280
    if-ne v0, v2, :cond_29

    .line 1281
    .line 1282
    if-eqz v6, :cond_28

    .line 1283
    .line 1284
    iget-wide v7, v14, LH8/b;->a:J

    .line 1285
    .line 1286
    move-object v8, v15

    .line 1287
    move-object v15, v14

    .line 1288
    move-object v14, v13

    .line 1289
    move-object v13, v12

    .line 1290
    move-object v12, v6

    .line 1291
    goto :goto_23

    .line 1292
    :cond_28
    new-instance v1, LF8/a;

    .line 1293
    .line 1294
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v0

    .line 1298
    invoke-static {v5, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v0

    .line 1302
    invoke-direct {v1, v0}, LF8/a;-><init>(Ljava/lang/String;)V

    .line 1303
    .line 1304
    .line 1305
    invoke-interface {v13, v1}, LB8/e;->a(Ljava/lang/Exception;)V

    .line 1306
    .line 1307
    .line 1308
    sget-object v0, LF8/h;->STORE_ERROR:LF8/h;

    .line 1309
    .line 1310
    invoke-virtual {v11, v0}, Lz8/a;->a(LF8/h;)V

    .line 1311
    .line 1312
    .line 1313
    return-object v11

    .line 1314
    :cond_29
    new-instance v1, LF8/a;

    .line 1315
    .line 1316
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v2

    .line 1320
    invoke-static {v5, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v2

    .line 1324
    invoke-direct {v1, v2}, LF8/a;-><init>(Ljava/lang/String;)V

    .line 1325
    .line 1326
    .line 1327
    invoke-interface {v13, v1}, LB8/e;->a(Ljava/lang/Exception;)V

    .line 1328
    .line 1329
    .line 1330
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1331
    .line 1332
    .line 1333
    iput-object v0, v11, Lz8/a;->m:LF8/h;

    .line 1334
    .line 1335
    return-object v11

    .line 1336
    :cond_2a
    move-object v8, v15

    .line 1337
    move-object v15, v14

    .line 1338
    move-object v14, v13

    .line 1339
    move-object v13, v12

    .line 1340
    move-object v12, v11

    .line 1341
    goto :goto_23

    .line 1342
    :cond_2b
    move-object v11, v12

    .line 1343
    move-object/from16 v1, v17

    .line 1344
    .line 1345
    move-object/from16 v3, v24

    .line 1346
    .line 1347
    move-object/from16 v4, v25

    .line 1348
    .line 1349
    :goto_23
    iget-object v0, v12, Lz8/a;->k:Ljava/lang/String;

    .line 1350
    .line 1351
    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1352
    .line 1353
    .line 1354
    move-result v0

    .line 1355
    if-nez v0, :cond_2e

    .line 1356
    .line 1357
    iput-object v1, v12, Lz8/a;->j:Ljava/lang/String;

    .line 1358
    .line 1359
    iget v0, v15, LH8/b;->c:I

    .line 1360
    .line 1361
    const-string v1, "_HQ.m4a"

    .line 1362
    .line 1363
    iget-wide v5, v15, LH8/b;->b:J

    .line 1364
    .line 1365
    const/4 v2, 0x1

    .line 1366
    if-eq v0, v2, :cond_2d

    .line 1367
    .line 1368
    const/4 v2, 0x2

    .line 1369
    if-eq v0, v2, :cond_2c

    .line 1370
    .line 1371
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1372
    .line 1373
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1374
    .line 1375
    .line 1376
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1377
    .line 1378
    .line 1379
    const-string v1, "_HQ.m4p"

    .line 1380
    .line 1381
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1382
    .line 1383
    .line 1384
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v0

    .line 1388
    iput-object v0, v12, Lz8/a;->i:Ljava/lang/String;

    .line 1389
    .line 1390
    goto :goto_24

    .line 1391
    :cond_2c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1392
    .line 1393
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1394
    .line 1395
    .line 1396
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1397
    .line 1398
    .line 1399
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1400
    .line 1401
    .line 1402
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v0

    .line 1406
    iput-object v0, v12, Lz8/a;->i:Ljava/lang/String;

    .line 1407
    .line 1408
    goto :goto_24

    .line 1409
    :cond_2d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1410
    .line 1411
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1412
    .line 1413
    .line 1414
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1415
    .line 1416
    .line 1417
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1418
    .line 1419
    .line 1420
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v0

    .line 1424
    iput-object v0, v12, Lz8/a;->i:Ljava/lang/String;

    .line 1425
    .line 1426
    :goto_24
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 1427
    .line 1428
    iput-object v0, v12, Lz8/a;->l:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 1429
    .line 1430
    :cond_2e
    sget-object v0, Lja/J;->a:Lja/J;

    .line 1431
    .line 1432
    iput-object v8, v4, LF8/d;->a:LF8/b;

    .line 1433
    .line 1434
    iput-object v15, v4, LF8/d;->b:Ljava/lang/Object;

    .line 1435
    .line 1436
    iput-object v14, v4, LF8/d;->c:Ljava/lang/Object;

    .line 1437
    .line 1438
    iput-object v13, v4, LF8/d;->d:Ljava/lang/Object;

    .line 1439
    .line 1440
    iput-object v12, v4, LF8/d;->e:Ljava/lang/Object;

    .line 1441
    .line 1442
    const/4 v2, 0x0

    .line 1443
    iput-object v2, v4, LF8/d;->f:Lz8/a;

    .line 1444
    .line 1445
    iput-object v2, v4, LF8/d;->g:Ljava/lang/Object;

    .line 1446
    .line 1447
    iput-object v2, v4, LF8/d;->h:Ljava/lang/Object;

    .line 1448
    .line 1449
    iput-object v2, v4, LF8/d;->j:Ljava/lang/String;

    .line 1450
    .line 1451
    iput-object v2, v4, LF8/d;->k:Ljava/lang/String;

    .line 1452
    .line 1453
    const/4 v1, 0x5

    .line 1454
    iput v1, v4, LF8/d;->y:I

    .line 1455
    .line 1456
    invoke-virtual {v0, v4}, Lja/J;->b(Lgi/c;)Ljava/lang/Enum;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v2

    .line 1460
    if-ne v2, v3, :cond_2f

    .line 1461
    .line 1462
    goto :goto_27

    .line 1463
    :cond_2f
    move-object v11, v8

    .line 1464
    move-object v0, v12

    .line 1465
    move-object v1, v13

    .line 1466
    move-object v5, v14

    .line 1467
    move-object v6, v15

    .line 1468
    :goto_25
    check-cast v2, Lcom/apple/android/music/download/g;

    .line 1469
    .line 1470
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1471
    .line 1472
    .line 1473
    iget-wide v7, v0, Lz8/a;->h:J

    .line 1474
    .line 1475
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1476
    .line 1477
    .line 1478
    invoke-static {v1, v7, v8}, LF8/b;->b(Lu8/b;J)Z

    .line 1479
    .line 1480
    .line 1481
    move-result v7

    .line 1482
    if-nez v7, :cond_35

    .line 1483
    .line 1484
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1485
    .line 1486
    .line 1487
    invoke-static {}, Ls8/j;->h()Z

    .line 1488
    .line 1489
    .line 1490
    sget-object v8, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 1491
    .line 1492
    if-ne v2, v8, :cond_32

    .line 1493
    .line 1494
    invoke-static {}, Ls8/j;->h()Z

    .line 1495
    .line 1496
    .line 1497
    move-result v2

    .line 1498
    if-nez v2, :cond_32

    .line 1499
    .line 1500
    iput-object v11, v4, LF8/d;->a:LF8/b;

    .line 1501
    .line 1502
    iput-object v6, v4, LF8/d;->b:Ljava/lang/Object;

    .line 1503
    .line 1504
    iput-object v5, v4, LF8/d;->c:Ljava/lang/Object;

    .line 1505
    .line 1506
    iput-object v1, v4, LF8/d;->d:Ljava/lang/Object;

    .line 1507
    .line 1508
    iput-object v0, v4, LF8/d;->e:Ljava/lang/Object;

    .line 1509
    .line 1510
    const/4 v2, 0x6

    .line 1511
    iput v2, v4, LF8/d;->y:I

    .line 1512
    .line 1513
    sget-object v2, LNj/C0;->a:LNj/C0;

    .line 1514
    .line 1515
    new-instance v7, LF8/g;

    .line 1516
    .line 1517
    const/4 v8, 0x0

    .line 1518
    const/4 v9, 0x2

    .line 1519
    invoke-direct {v7, v9, v8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 1520
    .line 1521
    .line 1522
    invoke-static {v2, v7, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v2

    .line 1526
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 1527
    .line 1528
    if-ne v2, v4, :cond_30

    .line 1529
    .line 1530
    goto :goto_26

    .line 1531
    :cond_30
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1532
    .line 1533
    :goto_26
    if-ne v2, v3, :cond_31

    .line 1534
    .line 1535
    :goto_27
    return-object v3

    .line 1536
    :cond_31
    move-object v4, v11

    .line 1537
    :goto_28
    iget-wide v2, v0, Lz8/a;->h:J

    .line 1538
    .line 1539
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1540
    .line 1541
    .line 1542
    invoke-static {v1, v2, v3}, LF8/b;->b(Lu8/b;J)Z

    .line 1543
    .line 1544
    .line 1545
    move-result v7

    .line 1546
    :cond_32
    if-nez v7, :cond_35

    .line 1547
    .line 1548
    const/4 v2, 0x0

    .line 1549
    iput-object v2, v0, Lz8/a;->g:Ljava/lang/String;

    .line 1550
    .line 1551
    sget-object v3, LF8/h;->FREE_SPACE_CONSTRAINT_ERROR:LF8/h;

    .line 1552
    .line 1553
    invoke-virtual {v0, v3}, Lz8/a;->a(LF8/h;)V

    .line 1554
    .line 1555
    .line 1556
    if-eqz v1, :cond_33

    .line 1557
    .line 1558
    sget-object v3, Lu8/a$a;->FREE_STORAGE:Lu8/a$a;

    .line 1559
    .line 1560
    invoke-interface {v1, v3}, Lu8/b;->a(Lu8/a$a;)Lu8/a;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v1

    .line 1564
    goto :goto_29

    .line 1565
    :cond_33
    move-object v1, v2

    .line 1566
    :goto_29
    check-cast v1, Lu8/d;

    .line 1567
    .line 1568
    if-eqz v1, :cond_34

    .line 1569
    .line 1570
    iget-object v1, v1, Lu8/d;->b:Ly8/b;

    .line 1571
    .line 1572
    if-eqz v1, :cond_34

    .line 1573
    .line 1574
    invoke-virtual {v1}, Ly8/b;->a()J

    .line 1575
    .line 1576
    .line 1577
    move-result-wide v1

    .line 1578
    new-instance v7, Ljava/lang/Long;

    .line 1579
    .line 1580
    invoke-direct {v7, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 1581
    .line 1582
    .line 1583
    goto :goto_2a

    .line 1584
    :cond_34
    move-object v7, v2

    .line 1585
    :goto_2a
    iget-wide v1, v6, LH8/b;->a:J

    .line 1586
    .line 1587
    new-instance v1, LF8/a;

    .line 1588
    .line 1589
    iget-wide v2, v0, Lz8/a;->h:J

    .line 1590
    .line 1591
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1592
    .line 1593
    const-string v8, "DOWNLOAD FREE SPACE CONSTRAINT ERROR id: "

    .line 1594
    .line 1595
    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1596
    .line 1597
    .line 1598
    iget-wide v8, v6, LH8/b;->b:J

    .line 1599
    .line 1600
    invoke-virtual {v4, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1601
    .line 1602
    .line 1603
    const-string v8, " endpoint: "

    .line 1604
    .line 1605
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1606
    .line 1607
    .line 1608
    iget v8, v6, LH8/b;->c:I

    .line 1609
    .line 1610
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1611
    .line 1612
    .line 1613
    const-string v8, " type: "

    .line 1614
    .line 1615
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1616
    .line 1617
    .line 1618
    iget v6, v6, LH8/b;->d:I

    .line 1619
    .line 1620
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1621
    .line 1622
    .line 1623
    const-string v6, " size: "

    .line 1624
    .line 1625
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1626
    .line 1627
    .line 1628
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1629
    .line 1630
    .line 1631
    const-string v2, " freeSpace: "

    .line 1632
    .line 1633
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1634
    .line 1635
    .line 1636
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1637
    .line 1638
    .line 1639
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v2

    .line 1643
    invoke-direct {v1, v2}, LF8/a;-><init>(Ljava/lang/String;)V

    .line 1644
    .line 1645
    .line 1646
    invoke-interface {v5, v1}, LB8/e;->a(Ljava/lang/Exception;)V

    .line 1647
    .line 1648
    .line 1649
    return-object v0

    .line 1650
    :cond_35
    iget v1, v6, LH8/b;->c:I

    .line 1651
    .line 1652
    const/4 v2, 0x1

    .line 1653
    if-eq v1, v2, :cond_37

    .line 1654
    .line 1655
    const/4 v9, 0x2

    .line 1656
    if-eq v1, v9, :cond_36

    .line 1657
    .line 1658
    const/4 v15, 0x3

    .line 1659
    iput v15, v0, Lz8/a;->c:I

    .line 1660
    .line 1661
    return-object v0

    .line 1662
    :cond_36
    iput v9, v0, Lz8/a;->c:I

    .line 1663
    .line 1664
    return-object v0

    .line 1665
    :cond_37
    iput v2, v0, Lz8/a;->c:I

    .line 1666
    .line 1667
    return-object v0

    .line 1668
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static b(Lu8/b;J)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, Lu8/a$a;->FREE_STORAGE:Lu8/a$a;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lu8/b;->a(Lu8/a$a;)Lu8/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    check-cast p0, Lu8/d;

    .line 12
    .line 13
    if-eqz p0, :cond_3

    .line 14
    .line 15
    iget-object p0, p0, Lu8/d;->b:Ly8/b;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ly8/b;->a()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const-wide v0, 0x7fffffffffffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    :goto_1
    cmp-long p0, v0, p1

    .line 30
    .line 31
    if-lez p0, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :cond_3
    :goto_2
    const/4 p0, 0x1

    .line 37
    return p0
.end method

.method public static c(LH8/b;)Z
    .locals 1

    .line 1
    iget p0, p0, LH8/b;->d:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/16 v0, 0x1e

    .line 7
    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x1b

    .line 11
    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public static d(Lz8/a;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HLS"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->url()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lz8/a;->o:Ljava/lang/String;

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->fileSize()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Lz8/a;->h:J

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->downloadKey()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->url()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lz8/a;->g:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->sinfIdentifiers()[Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    array-length v1, v0

    .line 40
    const/4 v2, 0x0

    .line 41
    :goto_0
    if-ge v2, v1, :cond_7

    .line 42
    .line 43
    aget-object v3, v0, v2

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->sinfById(J)[B

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    array-length v6, v5

    .line 56
    if-nez v6, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget-object v6, p0, Lz8/a;->d:Ljava/util/LinkedHashMap;

    .line 60
    .line 61
    long-to-int v7, v3

    .line 62
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_1
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->sinf2ById(J)[B

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    if-eqz v5, :cond_4

    .line 74
    .line 75
    array-length v6, v5

    .line 76
    if-nez v6, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    iget-object v6, p0, Lz8/a;->e:Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    long-to-int v7, v3

    .line 82
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    :cond_4
    :goto_2
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->dpInfoById(J)[B

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    if-eqz v5, :cond_6

    .line 94
    .line 95
    array-length v6, v5

    .line 96
    if-nez v6, :cond_5

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    iget-object v6, p0, Lz8/a;->f:Ljava/util/LinkedHashMap;

    .line 100
    .line 101
    long-to-int v3, v3

    .line 102
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-interface {v6, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    :cond_6
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hashStrings()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    move-object p1, p0

    .line 117
    check-cast p1, Ljava/util/Collection;

    .line 118
    .line 119
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_8

    .line 124
    .line 125
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Ljava/lang/String;

    .line 130
    .line 131
    :cond_8
    return-void
.end method
