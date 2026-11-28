.class public final Lub/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lub/f;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lub/c;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lub/c;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Request;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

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
    instance-of v3, v2, Lub/c$a;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lub/c$a;

    .line 13
    .line 14
    iget v4, v3, Lub/c$a;->e:I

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
    iput v4, v3, Lub/c$a;->e:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lub/c$a;

    .line 27
    .line 28
    check-cast v2, Lgi/c;

    .line 29
    .line 30
    invoke-direct {v3, v0, v2}, Lub/c$a;-><init>(Lub/c;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v2, v3, Lub/c$a;->c:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v5, v3, Lub/c$a;->e:I

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    const/4 v7, 0x3

    .line 41
    const/4 v8, 0x2

    .line 42
    if-eqz v5, :cond_4

    .line 43
    .line 44
    if-eq v5, v6, :cond_3

    .line 45
    .line 46
    if-eq v5, v8, :cond_2

    .line 47
    .line 48
    if-ne v5, v7, :cond_1

    .line 49
    .line 50
    iget-object v0, v3, Lub/c$a;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 53
    .line 54
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_11

    .line 58
    .line 59
    :cond_1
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
    :cond_2
    iget-object v0, v3, Lub/c$a;->a:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 70
    .line 71
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_f

    .line 75
    .line 76
    :cond_3
    iget-object v0, v3, Lub/c$a;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 77
    .line 78
    iget-object v1, v3, Lub/c$a;->a:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lub/c;

    .line 81
    .line 82
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v23, v1

    .line 86
    .line 87
    move-object v1, v0

    .line 88
    move-object/from16 v0, v23

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-object v0, v3, Lub/c$a;->a:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v1, v3, Lub/c$a;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 97
    .line 98
    iput v6, v3, Lub/c$a;->e:I

    .line 99
    .line 100
    invoke-virtual {v0, v1, v3}, Lub/c;->c(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-ne v2, v4, :cond_5

    .line 105
    .line 106
    goto/16 :goto_10

    .line 107
    .line 108
    :cond_5
    :goto_1
    check-cast v2, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;

    .line 109
    .line 110
    if-eqz v2, :cond_1e

    .line 111
    .line 112
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;->getFpdiConfig()Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;->getSignedAction()Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getActions()Lcom/apple/android/music/storeapi/modelprivate/Actions;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    const/4 v0, 0x0

    .line 131
    new-array v10, v0, [B

    .line 132
    .line 133
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->getOrder()[Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    array-length v11, v5

    .line 138
    move v12, v0

    .line 139
    :goto_2
    const/4 v13, 0x0

    .line 140
    if-ge v12, v11, :cond_15

    .line 141
    .line 142
    aget-object v14, v5, v12

    .line 143
    .line 144
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    const-string v16, ""

    .line 149
    .line 150
    sparse-switch v15, :sswitch_data_0

    .line 151
    .line 152
    .line 153
    goto/16 :goto_b

    .line 154
    .line 155
    :sswitch_0
    const-string v13, "cookies"

    .line 156
    .line 157
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v13

    .line 161
    if-eqz v13, :cond_14

    .line 162
    .line 163
    :cond_6
    :goto_3
    move-object/from16 v7, v16

    .line 164
    .line 165
    goto/16 :goto_a

    .line 166
    .line 167
    :sswitch_1
    const-string v15, "headers"

    .line 168
    .line 169
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v15

    .line 173
    if-eqz v15, :cond_14

    .line 174
    .line 175
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/Actions;->getHeaders()Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    if-eqz v14, :cond_6

    .line 180
    .line 181
    check-cast v14, Ljava/lang/Iterable;

    .line 182
    .line 183
    new-instance v15, Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v14

    .line 192
    :goto_4
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v17

    .line 196
    if-eqz v17, :cond_b

    .line 197
    .line 198
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v17

    .line 202
    move-object/from16 v7, v17

    .line 203
    .line 204
    check-cast v7, Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 207
    .line 208
    .line 209
    move-result-object v17

    .line 210
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->getHeaders$StoreApi_musicRelease()Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object v17

    .line 214
    check-cast v17, Ljava/lang/Iterable;

    .line 215
    .line 216
    invoke-interface/range {v17 .. v17}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 217
    .line 218
    .line 219
    move-result-object v17

    .line 220
    :goto_5
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 221
    .line 222
    .line 223
    move-result v18

    .line 224
    if-eqz v18, :cond_8

    .line 225
    .line 226
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v18

    .line 230
    move-object/from16 v19, v18

    .line 231
    .line 232
    check-cast v19, Lkotlin/Pair;

    .line 233
    .line 234
    invoke-virtual/range {v19 .. v19}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v19

    .line 238
    move-object/from16 v8, v19

    .line 239
    .line 240
    check-cast v8, Ljava/lang/String;

    .line 241
    .line 242
    invoke-static {v8, v7, v6}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 243
    .line 244
    .line 245
    move-result v8

    .line 246
    if-eqz v8, :cond_7

    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_7
    const/4 v8, 0x2

    .line 250
    goto :goto_5

    .line 251
    :cond_8
    move-object/from16 v18, v13

    .line 252
    .line 253
    :goto_6
    check-cast v18, Lkotlin/Pair;

    .line 254
    .line 255
    if-eqz v18, :cond_9

    .line 256
    .line 257
    invoke-virtual/range {v18 .. v18}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    invoke-virtual/range {v18 .. v18}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    goto :goto_7

    .line 269
    :cond_9
    move-object v7, v13

    .line 270
    :goto_7
    if-eqz v7, :cond_a

    .line 271
    .line 272
    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    :cond_a
    const/4 v7, 0x3

    .line 276
    const/4 v8, 0x2

    .line 277
    goto :goto_4

    .line 278
    :cond_b
    const/16 v20, 0x0

    .line 279
    .line 280
    const/16 v22, 0x3e

    .line 281
    .line 282
    const-string v18, ""

    .line 283
    .line 284
    const/16 v19, 0x0

    .line 285
    .line 286
    const/16 v21, 0x0

    .line 287
    .line 288
    move-object/from16 v17, v15

    .line 289
    .line 290
    invoke-static/range {v17 .. v22}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    if-nez v7, :cond_13

    .line 295
    .line 296
    goto/16 :goto_3

    .line 297
    .line 298
    :sswitch_2
    const-string v7, "path"

    .line 299
    .line 300
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v7

    .line 304
    if-eqz v7, :cond_14

    .line 305
    .line 306
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 307
    .line 308
    .line 309
    move-result-object v7

    .line 310
    if-eqz v7, :cond_c

    .line 311
    .line 312
    invoke-virtual {v7}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v13

    .line 316
    :cond_c
    if-eqz v13, :cond_6

    .line 317
    .line 318
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 319
    .line 320
    .line 321
    move-result v7

    .line 322
    if-nez v7, :cond_d

    .line 323
    .line 324
    goto/16 :goto_3

    .line 325
    .line 326
    :cond_d
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/Actions;->getPath()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    if-eqz v7, :cond_6

    .line 331
    .line 332
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 333
    .line 334
    .line 335
    move-result v7

    .line 336
    if-nez v7, :cond_e

    .line 337
    .line 338
    goto/16 :goto_3

    .line 339
    .line 340
    :cond_e
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/Actions;->getPath()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v16

    .line 344
    goto/16 :goto_3

    .line 345
    .line 346
    :sswitch_3
    const-string v7, "body"

    .line 347
    .line 348
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    if-eqz v7, :cond_14

    .line 353
    .line 354
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getBody()[B

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    array-length v7, v7

    .line 359
    if-nez v7, :cond_f

    .line 360
    .line 361
    goto/16 :goto_3

    .line 362
    .line 363
    :cond_f
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/Actions;->getBody()Ljava/lang/Boolean;

    .line 364
    .line 365
    .line 366
    move-result-object v7

    .line 367
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 368
    .line 369
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v7

    .line 373
    if-eqz v7, :cond_6

    .line 374
    .line 375
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getBody()[B

    .line 376
    .line 377
    .line 378
    move-result-object v7

    .line 379
    invoke-static {v7}, LGj/w;->w([B)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v16

    .line 383
    goto/16 :goto_3

    .line 384
    .line 385
    :sswitch_4
    const-string v7, "params"

    .line 386
    .line 387
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v7

    .line 391
    if-eqz v7, :cond_14

    .line 392
    .line 393
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/Actions;->getParams()Ljava/util/List;

    .line 394
    .line 395
    .line 396
    move-result-object v7

    .line 397
    if-eqz v7, :cond_6

    .line 398
    .line 399
    check-cast v7, Ljava/lang/Iterable;

    .line 400
    .line 401
    new-instance v8, Ljava/util/ArrayList;

    .line 402
    .line 403
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 404
    .line 405
    .line 406
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 407
    .line 408
    .line 409
    move-result-object v7

    .line 410
    :cond_10
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 411
    .line 412
    .line 413
    move-result v14

    .line 414
    if-eqz v14, :cond_12

    .line 415
    .line 416
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v14

    .line 420
    check-cast v14, Ljava/lang/String;

    .line 421
    .line 422
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getParams()Ljava/util/Map;

    .line 423
    .line 424
    .line 425
    move-result-object v15

    .line 426
    invoke-interface {v15, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v14

    .line 430
    check-cast v14, Ljava/lang/String;

    .line 431
    .line 432
    if-eqz v14, :cond_11

    .line 433
    .line 434
    goto :goto_9

    .line 435
    :cond_11
    move-object v14, v13

    .line 436
    :goto_9
    if-eqz v14, :cond_10

    .line 437
    .line 438
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    goto :goto_8

    .line 442
    :cond_12
    const/16 v20, 0x0

    .line 443
    .line 444
    const/16 v22, 0x3e

    .line 445
    .line 446
    const-string v18, ""

    .line 447
    .line 448
    const/16 v19, 0x0

    .line 449
    .line 450
    const/16 v21, 0x0

    .line 451
    .line 452
    move-object/from16 v17, v8

    .line 453
    .line 454
    invoke-static/range {v17 .. v22}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v7

    .line 458
    if-nez v7, :cond_13

    .line 459
    .line 460
    goto/16 :goto_3

    .line 461
    .line 462
    :cond_13
    :goto_a
    sget-object v8, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 463
    .line 464
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 465
    .line 466
    .line 467
    move-result-object v7

    .line 468
    const-string v8, "getBytes(...)"

    .line 469
    .line 470
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    array-length v8, v10

    .line 474
    array-length v13, v7

    .line 475
    add-int v14, v8, v13

    .line 476
    .line 477
    invoke-static {v10, v14}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 478
    .line 479
    .line 480
    move-result-object v10

    .line 481
    invoke-static {v7, v0, v10, v8, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 482
    .line 483
    .line 484
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    add-int/lit8 v12, v12, 0x1

    .line 488
    .line 489
    const/4 v7, 0x3

    .line 490
    const/4 v8, 0x2

    .line 491
    goto/16 :goto_2

    .line 492
    .line 493
    :cond_14
    :goto_b
    new-instance v0, Ljava/lang/RuntimeException;

    .line 494
    .line 495
    const-string v1, "Unsupported order "

    .line 496
    .line 497
    invoke-virtual {v1, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    throw v0

    .line 505
    :cond_15
    invoke-static {v10}, LGj/w;->w([B)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;->getFpdiConfig()Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->getHashAlgo()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    const-string v5, "toLowerCase(...)"

    .line 517
    .line 518
    if-eqz v0, :cond_16

    .line 519
    .line 520
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 521
    .line 522
    invoke-virtual {v0, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    goto :goto_c

    .line 530
    :cond_16
    move-object v0, v13

    .line 531
    :goto_c
    const-string v6, "sha-256"

    .line 532
    .line 533
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v6

    .line 537
    const-string v7, "digest(...)"

    .line 538
    .line 539
    if-eqz v6, :cond_17

    .line 540
    .line 541
    const-string v0, "SHA-256"

    .line 542
    .line 543
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-virtual {v0, v10}, Ljava/security/MessageDigest;->digest([B)[B

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    goto :goto_d

    .line 555
    :cond_17
    const-string v6, "sha-512"

    .line 556
    .line 557
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    move-result v0

    .line 561
    if-eqz v0, :cond_1d

    .line 562
    .line 563
    const-string v0, "SHA-512"

    .line 564
    .line 565
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    invoke-virtual {v0, v10}, Ljava/security/MessageDigest;->digest([B)[B

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    :goto_d
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 577
    .line 578
    .line 579
    move-result-object v6

    .line 580
    invoke-static {v6}, LGj/w;->w([B)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;->getSignedAction()Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getMode()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v2

    .line 591
    if-eqz v2, :cond_18

    .line 592
    .line 593
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 594
    .line 595
    invoke-virtual {v2, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v2

    .line 599
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    goto :goto_e

    .line 603
    :cond_18
    move-object v2, v13

    .line 604
    :goto_e
    const-string v5, "full"

    .line 605
    .line 606
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 607
    .line 608
    .line 609
    move-result v5

    .line 610
    if-eqz v5, :cond_1a

    .line 611
    .line 612
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    invoke-virtual {v2}, Llb/b;->h()Llb/b$b;

    .line 617
    .line 618
    .line 619
    move-result-object v2

    .line 620
    iget-object v2, v2, Llb/b$b;->e:Lob/b;

    .line 621
    .line 622
    iput-object v1, v3, Lub/c$a;->a:Ljava/lang/Object;

    .line 623
    .line 624
    iput-object v13, v3, Lub/c$a;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 625
    .line 626
    const/4 v5, 0x2

    .line 627
    iput v5, v3, Lub/c$a;->e:I

    .line 628
    .line 629
    invoke-virtual {v2, v0, v3}, Lob/b;->b([BLgi/c;)Ljava/io/Serializable;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    if-ne v2, v4, :cond_19

    .line 634
    .line 635
    goto :goto_10

    .line 636
    :cond_19
    move-object v0, v1

    .line 637
    :goto_f
    check-cast v2, [B

    .line 638
    .line 639
    goto :goto_12

    .line 640
    :cond_1a
    const-string v5, "basic"

    .line 641
    .line 642
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    move-result v2

    .line 646
    if-eqz v2, :cond_1c

    .line 647
    .line 648
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    invoke-virtual {v2}, Llb/b;->h()Llb/b$b;

    .line 653
    .line 654
    .line 655
    move-result-object v2

    .line 656
    iget-object v2, v2, Llb/b$b;->d:Lob/b;

    .line 657
    .line 658
    iput-object v1, v3, Lub/c$a;->a:Ljava/lang/Object;

    .line 659
    .line 660
    iput-object v13, v3, Lub/c$a;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 661
    .line 662
    const/4 v5, 0x3

    .line 663
    iput v5, v3, Lub/c$a;->e:I

    .line 664
    .line 665
    invoke-virtual {v2, v0, v3}, Lob/b;->b([BLgi/c;)Ljava/io/Serializable;

    .line 666
    .line 667
    .line 668
    move-result-object v2

    .line 669
    if-ne v2, v4, :cond_1b

    .line 670
    .line 671
    :goto_10
    return-object v4

    .line 672
    :cond_1b
    move-object v0, v1

    .line 673
    :goto_11
    check-cast v2, [B

    .line 674
    .line 675
    :goto_12
    if-eqz v2, :cond_1e

    .line 676
    .line 677
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 678
    .line 679
    .line 680
    move-result-object v0

    .line 681
    invoke-static {v2}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    new-instance v2, Ljava/lang/String;

    .line 686
    .line 687
    sget-object v3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 688
    .line 689
    invoke-direct {v2, v1, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 690
    .line 691
    .line 692
    const-string v1, "X-Apple-FPDISignature"

    .line 693
    .line 694
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    goto :goto_13

    .line 698
    :cond_1c
    new-instance v0, Ljava/lang/RuntimeException;

    .line 699
    .line 700
    const-string v1, "Unsupported FPDI mode"

    .line 701
    .line 702
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 703
    .line 704
    .line 705
    throw v0

    .line 706
    :cond_1d
    new-instance v0, Ljava/lang/RuntimeException;

    .line 707
    .line 708
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;->getFpdiConfig()Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 709
    .line 710
    .line 711
    move-result-object v1

    .line 712
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->getHashAlgo()Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v1

    .line 716
    const-string v2, "Unsupported hashing algo "

    .line 717
    .line 718
    invoke-static {v2, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v1

    .line 722
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    throw v0

    .line 726
    :cond_1e
    :goto_13
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 727
    .line 728
    return-object v0

    .line 729
    :sswitch_data_0
    .sparse-switch
        -0x3b55067a -> :sswitch_4
        0x2e39a2 -> :sswitch_3
        0x346425 -> :sswitch_2
        0x2f676f86 -> :sswitch_1
        0x38c1428f -> :sswitch_0
    .end sparse-switch
.end method

.method public final b(Lcom/apple/android/music/storeapi/modelprivate/Request;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p2, Lub/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lub/d;

    .line 7
    .line 8
    iget v1, v0, Lub/d;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lub/d;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lub/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lub/d;-><init>(Lub/c;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lub/d;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lub/d;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p1, v0, Lub/d;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 38
    .line 39
    iget-object p0, v0, Lub/d;->a:Lub/c;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    iput-object p0, v0, Lub/d;->a:Lub/c;

    .line 61
    .line 62
    iput-object p1, v0, Lub/d;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 63
    .line 64
    iput v4, v0, Lub/d;->e:I

    .line 65
    .line 66
    const/4 v2, 0x3

    .line 67
    invoke-static {p2, v3, v0, v2}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-ne p2, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/storeapi/model/Bag;

    .line 75
    .line 76
    const-string v0, "fpdi-config"

    .line 77
    .line 78
    invoke-virtual {p2, v3, v0}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Ljava/util/Map;

    .line 83
    .line 84
    if-nez p2, :cond_4

    .line 85
    .line 86
    goto/16 :goto_c

    .line 87
    .line 88
    :cond_4
    new-instance v0, Lcom/google/gson/Gson;

    .line 89
    .line 90
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lcom/google/gson/Gson;

    .line 94
    .line 95
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    const-class v2, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->getSignedActions()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-eqz v1, :cond_18

    .line 115
    .line 116
    array-length v1, v1

    .line 117
    if-nez v1, :cond_5

    .line 118
    .line 119
    goto/16 :goto_d

    .line 120
    .line 121
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->getSignedActions()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    array-length v1, p2

    .line 126
    const/4 v2, 0x0

    .line 127
    move v5, v2

    .line 128
    :goto_2
    if-ge v5, v1, :cond_17

    .line 129
    .line 130
    aget-object v6, p2, v5

    .line 131
    .line 132
    iget-object v7, p0, Lub/c;->a:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    if-eqz v7, :cond_6

    .line 139
    .line 140
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getHost()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    goto :goto_3

    .line 145
    :cond_6
    move-object v7, v3

    .line 146
    :goto_3
    if-eqz v7, :cond_7

    .line 147
    .line 148
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    if-nez v7, :cond_a

    .line 153
    .line 154
    :cond_7
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    if-eqz v7, :cond_8

    .line 159
    .line 160
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getUrlRegex()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    goto :goto_4

    .line 165
    :cond_8
    move-object v7, v3

    .line 166
    :goto_4
    if-eqz v7, :cond_9

    .line 167
    .line 168
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-nez v7, :cond_a

    .line 173
    .line 174
    :cond_9
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getActions()Lcom/apple/android/music/storeapi/modelprivate/Actions;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    if-eqz v7, :cond_16

    .line 179
    .line 180
    :cond_a
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    if-eqz v7, :cond_b

    .line 185
    .line 186
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getHost()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    if-eqz v7, :cond_b

    .line 191
    .line 192
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    if-lez v7, :cond_b

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    if-eqz v7, :cond_b

    .line 203
    .line 204
    invoke-virtual {v7}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    if-eqz v7, :cond_b

    .line 209
    .line 210
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getHost()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    invoke-static {v7, v8, v2}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    if-ne v7, v4, :cond_b

    .line 223
    .line 224
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    goto/16 :goto_b

    .line 228
    .line 229
    :cond_b
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    if-eqz v7, :cond_c

    .line 234
    .line 235
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getUrlRegex()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    if-eqz v7, :cond_c

    .line 240
    .line 241
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    if-lez v7, :cond_c

    .line 246
    .line 247
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    if-eqz v7, :cond_c

    .line 252
    .line 253
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getUrlRegex()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    const-string v8, "pattern"

    .line 262
    .line 263
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    const-string v8, "compile(...)"

    .line 271
    .line 272
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v8

    .line 283
    invoke-virtual {v7, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->matches()Z

    .line 288
    .line 289
    .line 290
    move-result v7

    .line 291
    if-nez v7, :cond_c

    .line 292
    .line 293
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    goto/16 :goto_b

    .line 297
    .line 298
    :cond_c
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    if-eqz v7, :cond_10

    .line 303
    .line 304
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getPath()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v7

    .line 308
    if-eqz v7, :cond_10

    .line 309
    .line 310
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 311
    .line 312
    .line 313
    move-result v7

    .line 314
    if-lez v7, :cond_10

    .line 315
    .line 316
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 317
    .line 318
    .line 319
    move-result-object v7

    .line 320
    if-eqz v7, :cond_10

    .line 321
    .line 322
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 323
    .line 324
    .line 325
    move-result-object v7

    .line 326
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v7}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    const-string v8, "getPathSegments(...)"

    .line 334
    .line 335
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    check-cast v7, Ljava/lang/Iterable;

    .line 339
    .line 340
    instance-of v8, v7, Ljava/util/Collection;

    .line 341
    .line 342
    if-eqz v8, :cond_d

    .line 343
    .line 344
    move-object v8, v7

    .line 345
    check-cast v8, Ljava/util/Collection;

    .line 346
    .line 347
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 348
    .line 349
    .line 350
    move-result v8

    .line 351
    if-eqz v8, :cond_d

    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_d
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    :cond_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    if-eqz v8, :cond_f

    .line 363
    .line 364
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v8

    .line 368
    check-cast v8, Ljava/lang/String;

    .line 369
    .line 370
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 371
    .line 372
    .line 373
    move-result-object v9

    .line 374
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getPath()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v9

    .line 378
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v8

    .line 382
    if-eqz v8, :cond_e

    .line 383
    .line 384
    goto :goto_6

    .line 385
    :cond_f
    :goto_5
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    goto/16 :goto_b

    .line 389
    .line 390
    :cond_10
    :goto_6
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 391
    .line 392
    .line 393
    move-result-object v7

    .line 394
    if-eqz v7, :cond_11

    .line 395
    .line 396
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getAction()Ljava/util/Map;

    .line 397
    .line 398
    .line 399
    move-result-object v7

    .line 400
    goto :goto_7

    .line 401
    :cond_11
    move-object v7, v3

    .line 402
    :goto_7
    if-eqz v7, :cond_15

    .line 403
    .line 404
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    if-eqz v7, :cond_15

    .line 409
    .line 410
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 411
    .line 412
    .line 413
    move-result-object v7

    .line 414
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v7}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v7

    .line 421
    if-eqz v7, :cond_12

    .line 422
    .line 423
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 424
    .line 425
    .line 426
    move-result-object v8

    .line 427
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getAction()Ljava/util/Map;

    .line 428
    .line 429
    .line 430
    move-result-object v8

    .line 431
    invoke-interface {v8}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 432
    .line 433
    .line 434
    move-result-object v8

    .line 435
    check-cast v8, Ljava/lang/Iterable;

    .line 436
    .line 437
    invoke-static {v8}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v8

    .line 441
    new-instance v9, Ljava/lang/StringBuilder;

    .line 442
    .line 443
    const-string v10, "/"

    .line 444
    .line 445
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v8

    .line 455
    invoke-static {v7, v8, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 456
    .line 457
    .line 458
    move-result v7

    .line 459
    if-nez v7, :cond_12

    .line 460
    .line 461
    goto :goto_9

    .line 462
    :cond_12
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 463
    .line 464
    .line 465
    move-result-object v7

    .line 466
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getAction()Ljava/util/Map;

    .line 467
    .line 468
    .line 469
    move-result-object v7

    .line 470
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->getCriteria()Lcom/apple/android/music/storeapi/modelprivate/Criteria;

    .line 471
    .line 472
    .line 473
    move-result-object v8

    .line 474
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/modelprivate/Criteria;->getAction()Ljava/util/Map;

    .line 475
    .line 476
    .line 477
    move-result-object v8

    .line 478
    invoke-interface {v8}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 479
    .line 480
    .line 481
    move-result-object v8

    .line 482
    check-cast v8, Ljava/lang/Iterable;

    .line 483
    .line 484
    invoke-static {v8}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v8

    .line 488
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v7

    .line 492
    check-cast v7, [Ljava/lang/String;

    .line 493
    .line 494
    if-eqz v7, :cond_15

    .line 495
    .line 496
    array-length v8, v7

    .line 497
    move v9, v2

    .line 498
    :goto_8
    if-ge v9, v8, :cond_14

    .line 499
    .line 500
    aget-object v10, v7, v9

    .line 501
    .line 502
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 503
    .line 504
    .line 505
    move-result-object v11

    .line 506
    invoke-static {v11}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v11}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v11

    .line 513
    if-eqz v11, :cond_13

    .line 514
    .line 515
    invoke-static {v11, v10, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 516
    .line 517
    .line 518
    move-result v10

    .line 519
    if-ne v10, v4, :cond_13

    .line 520
    .line 521
    goto :goto_a

    .line 522
    :cond_13
    add-int/lit8 v9, v9, 0x1

    .line 523
    .line 524
    goto :goto_8

    .line 525
    :cond_14
    :goto_9
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    goto :goto_b

    .line 529
    :cond_15
    :goto_a
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 530
    .line 531
    .line 532
    move-result-object p0

    .line 533
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->toString()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    new-instance p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;

    .line 540
    .line 541
    invoke-direct {p0, v6, v0}, Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;-><init>(Lcom/apple/android/music/storeapi/modelprivate/SignedAction;Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;)V

    .line 542
    .line 543
    .line 544
    return-object p0

    .line 545
    :cond_16
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/modelprivate/SignedAction;->toString()Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    :goto_b
    add-int/lit8 v5, v5, 0x1

    .line 549
    .line 550
    goto/16 :goto_2

    .line 551
    .line 552
    :cond_17
    :goto_c
    return-object v3

    .line 553
    :cond_18
    :goto_d
    iget-object p0, p0, Lub/c;->a:Ljava/lang/String;

    .line 554
    .line 555
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    return-object v3
.end method
