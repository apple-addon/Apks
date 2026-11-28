.class public final Lub/e;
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
    const-class v0, Lub/e;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lub/e;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 23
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
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lub/e$a;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lub/e$a;

    .line 11
    .line 12
    iget v3, v2, Lub/e$a;->l:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lub/e$a;->l:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lub/e$a;

    .line 25
    .line 26
    check-cast v1, Lgi/c;

    .line 27
    .line 28
    invoke-direct {v2, v0, v1}, Lub/e$a;-><init>(Lub/e;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v1, v2, Lub/e$a;->j:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v4, v2, Lub/e$a;->l:I

    .line 36
    .line 37
    const/4 v5, 0x3

    .line 38
    const/4 v6, 0x1

    .line 39
    const-string v7, "getBytes(...)"

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const-string v10, "fields"

    .line 43
    .line 44
    const-string v11, "headers"

    .line 45
    .line 46
    packed-switch v4, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :pswitch_0
    iget-object v0, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 58
    .line 59
    iget-object v3, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v3, Lkotlin/jvm/internal/F;

    .line 62
    .line 63
    iget-object v2, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 66
    .line 67
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_20

    .line 71
    .line 72
    :pswitch_1
    iget-object v0, v2, Lub/e$a;->h:Lkotlin/jvm/internal/F;

    .line 73
    .line 74
    iget-object v4, v2, Lub/e$a;->g:Ljava/util/Iterator;

    .line 75
    .line 76
    iget-object v5, v2, Lub/e$a;->f:Lob/e;

    .line 77
    .line 78
    iget-object v12, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v12, Landroid/net/Uri;

    .line 81
    .line 82
    iget-object v13, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 83
    .line 84
    iget-object v14, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 85
    .line 86
    iget-object v15, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v15, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 89
    .line 90
    iget-object v9, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v9, Lub/e;

    .line 93
    .line 94
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object v6, v12

    .line 98
    move-object v12, v10

    .line 99
    goto/16 :goto_1a

    .line 100
    .line 101
    :pswitch_2
    iget-object v0, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 104
    .line 105
    iget-object v4, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 106
    .line 107
    iget-object v5, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 108
    .line 109
    iget-object v6, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v6, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 112
    .line 113
    iget-object v7, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v7, Lub/e;

    .line 116
    .line 117
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_10

    .line 121
    .line 122
    :pswitch_3
    iget-object v0, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 125
    .line 126
    iget-object v4, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 127
    .line 128
    iget-object v5, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 129
    .line 130
    iget-object v6, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v6, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 133
    .line 134
    iget-object v7, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v7, Lub/e;

    .line 137
    .line 138
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_1c

    .line 142
    .line 143
    :pswitch_4
    iget-object v0, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 146
    .line 147
    iget-object v4, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 148
    .line 149
    iget-object v5, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 150
    .line 151
    iget-object v6, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v6, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 154
    .line 155
    iget-object v7, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v7, Lub/e;

    .line 158
    .line 159
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_7

    .line 163
    .line 164
    :pswitch_5
    iget-object v0, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 165
    .line 166
    iget-object v4, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v4, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 169
    .line 170
    iget-object v9, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v9, Lub/e;

    .line 173
    .line 174
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    move-object/from16 v22, v1

    .line 178
    .line 179
    move-object v1, v0

    .line 180
    move-object v0, v9

    .line 181
    move-object/from16 v9, v22

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :pswitch_6
    invoke-static {v1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    iput-object v0, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 193
    .line 194
    move-object/from16 v9, p1

    .line 195
    .line 196
    iput-object v9, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 197
    .line 198
    iput-object v1, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 199
    .line 200
    iput v6, v2, Lub/e$a;->l:I

    .line 201
    .line 202
    invoke-static {v4, v8, v2, v5}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    if-ne v4, v3, :cond_1

    .line 207
    .line 208
    goto/16 :goto_1f

    .line 209
    .line 210
    :cond_1
    move-object/from16 v22, v9

    .line 211
    .line 212
    move-object v9, v4

    .line 213
    move-object/from16 v4, v22

    .line 214
    .line 215
    :goto_1
    check-cast v9, Lcom/apple/android/music/storeapi/model/Bag;

    .line 216
    .line 217
    const-string v12, "sign-sap-request"

    .line 218
    .line 219
    invoke-virtual {v9, v8, v12}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v12

    .line 223
    check-cast v12, Ljava/util/Map;

    .line 224
    .line 225
    const-string v13, "musicCommon"

    .line 226
    .line 227
    const-string v14, "musicMescal"

    .line 228
    .line 229
    const-string v15, "actions"

    .line 230
    .line 231
    filled-new-array {v13, v14, v15}, [Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v15

    .line 235
    invoke-virtual {v9, v8, v15}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v15

    .line 239
    check-cast v15, Ljava/util/ArrayList;

    .line 240
    .line 241
    const-string v5, "signed-actions"

    .line 242
    .line 243
    const-string v6, "apiToken"

    .line 244
    .line 245
    filled-new-array {v5, v6}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    invoke-virtual {v9, v8, v6}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    check-cast v6, Ljava/util/Map;

    .line 254
    .line 255
    move-object/from16 p0, v5

    .line 256
    .line 257
    filled-new-array {v13, v14, v11}, [Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-virtual {v9, v8, v5}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    check-cast v5, Ljava/util/ArrayList;

    .line 266
    .line 267
    filled-new-array {v13, v14, v10}, [Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v13

    .line 271
    invoke-virtual {v9, v8, v13}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v13

    .line 275
    check-cast v13, Ljava/util/ArrayList;

    .line 276
    .line 277
    filled-new-array/range {p0 .. p0}, [Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v14

    .line 281
    invoke-virtual {v9, v8, v14}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v14

    .line 285
    check-cast v14, Ljava/util/Map;

    .line 286
    .line 287
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 288
    .line 289
    .line 290
    move-result-object v17

    .line 291
    invoke-static/range {v17 .. v17}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v17

    .line 295
    :try_start_0
    invoke-static/range {v17 .. v17}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 296
    .line 297
    .line 298
    move-result-object v17
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 299
    move-object/from16 v8, v17

    .line 300
    .line 301
    :catch_0
    if-nez v8, :cond_2

    .line 302
    .line 303
    iget-object v0, v0, Lub/e;->a:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 313
    .line 314
    return-object v0

    .line 315
    :cond_2
    if-eqz v12, :cond_3

    .line 316
    .line 317
    if-eqz v15, :cond_3

    .line 318
    .line 319
    if-eqz v6, :cond_3

    .line 320
    .line 321
    if-nez v14, :cond_4

    .line 322
    .line 323
    :cond_3
    move-object/from16 p0, v14

    .line 324
    .line 325
    goto/16 :goto_22

    .line 326
    .line 327
    :cond_4
    move-object/from16 p0, v14

    .line 328
    .line 329
    new-instance v14, Lob/e;

    .line 330
    .line 331
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 332
    .line 333
    .line 334
    move-result-object v18

    .line 335
    move-object/from16 v19, v10

    .line 336
    .line 337
    invoke-virtual/range {v18 .. v18}, Llb/b;->h()Llb/b$b;

    .line 338
    .line 339
    .line 340
    move-result-object v10

    .line 341
    iget-object v10, v10, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 342
    .line 343
    invoke-direct {v14, v10}, Lob/e;-><init>(Lcom/apple/android/music/foothill/impl/e;)V

    .line 344
    .line 345
    .line 346
    invoke-static {v8, v12}, Lob/e;->i(Landroid/net/Uri;Ljava/util/Map;)Z

    .line 347
    .line 348
    .line 349
    move-result v10

    .line 350
    move-object/from16 p1, v8

    .line 351
    .line 352
    const/4 v12, 0x0

    .line 353
    new-array v8, v12, [Ljava/lang/String;

    .line 354
    .line 355
    invoke-interface {v15, v8}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v8

    .line 359
    check-cast v8, [Ljava/lang/String;

    .line 360
    .line 361
    const-string v12, "actionsArray"

    .line 362
    .line 363
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v12

    .line 370
    if-eqz v12, :cond_5

    .line 371
    .line 372
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 373
    .line 374
    .line 375
    move-result v15

    .line 376
    if-nez v15, :cond_5

    .line 377
    .line 378
    goto :goto_2

    .line 379
    :cond_5
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v15

    .line 383
    if-eqz v15, :cond_7

    .line 384
    .line 385
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 386
    .line 387
    .line 388
    move-result v15

    .line 389
    if-nez v15, :cond_7

    .line 390
    .line 391
    :cond_6
    :goto_2
    move/from16 v21, v10

    .line 392
    .line 393
    const/4 v8, 0x0

    .line 394
    goto :goto_4

    .line 395
    :cond_7
    array-length v15, v8

    .line 396
    move-object/from16 v18, v8

    .line 397
    .line 398
    const/4 v8, 0x0

    .line 399
    :goto_3
    if-ge v8, v15, :cond_6

    .line 400
    .line 401
    move/from16 v20, v8

    .line 402
    .line 403
    aget-object v8, v18, v20

    .line 404
    .line 405
    move/from16 v21, v10

    .line 406
    .line 407
    const/4 v10, 0x0

    .line 408
    invoke-static {v12, v8, v10}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 409
    .line 410
    .line 411
    move-result v8

    .line 412
    if-eqz v8, :cond_8

    .line 413
    .line 414
    const/4 v8, 0x1

    .line 415
    goto :goto_4

    .line 416
    :cond_8
    add-int/lit8 v8, v20, 0x1

    .line 417
    .line 418
    move/from16 v10, v21

    .line 419
    .line 420
    goto :goto_3

    .line 421
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v10

    .line 425
    if-eqz v10, :cond_9

    .line 426
    .line 427
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 428
    .line 429
    .line 430
    move-result v12

    .line 431
    if-nez v12, :cond_9

    .line 432
    .line 433
    goto :goto_5

    .line 434
    :cond_9
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v12

    .line 438
    if-eqz v12, :cond_a

    .line 439
    .line 440
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 441
    .line 442
    .line 443
    move-result v12

    .line 444
    if-nez v12, :cond_a

    .line 445
    .line 446
    :goto_5
    const/4 v10, 0x0

    .line 447
    goto :goto_6

    .line 448
    :cond_a
    invoke-interface {v6, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v10

    .line 452
    :goto_6
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getMethod()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 453
    .line 454
    .line 455
    move-result-object v12

    .line 456
    sget-object v15, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 457
    .line 458
    if-ne v12, v15, :cond_c

    .line 459
    .line 460
    if-eqz v8, :cond_c

    .line 461
    .line 462
    if-eqz v5, :cond_f

    .line 463
    .line 464
    if-eqz v13, :cond_f

    .line 465
    .line 466
    const/4 v10, 0x0

    .line 467
    new-array v6, v10, [Ljava/lang/String;

    .line 468
    .line 469
    invoke-interface {v5, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    check-cast v5, [Ljava/lang/String;

    .line 474
    .line 475
    new-array v6, v10, [Ljava/lang/String;

    .line 476
    .line 477
    invoke-interface {v13, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v6

    .line 481
    check-cast v6, [Ljava/lang/String;

    .line 482
    .line 483
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 484
    .line 485
    .line 486
    move-result-object v8

    .line 487
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getParams()Ljava/util/Map;

    .line 488
    .line 489
    .line 490
    move-result-object v10

    .line 491
    invoke-static {v5, v6, v8, v10}, Lob/e;->h([Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/storeapi/modelprivate/Headers;Ljava/util/Map;)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    iput-object v0, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 496
    .line 497
    iput-object v4, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 498
    .line 499
    iput-object v1, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 500
    .line 501
    iput-object v9, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 502
    .line 503
    iput-object v1, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 504
    .line 505
    const/4 v6, 0x2

    .line 506
    iput v6, v2, Lub/e$a;->l:I

    .line 507
    .line 508
    sget-object v6, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 509
    .line 510
    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 511
    .line 512
    .line 513
    move-result-object v5

    .line 514
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v14, v5, v2}, Lob/e;->g([BLgi/c;)Ljava/io/Serializable;

    .line 518
    .line 519
    .line 520
    move-result-object v5

    .line 521
    if-ne v5, v3, :cond_b

    .line 522
    .line 523
    goto/16 :goto_1f

    .line 524
    .line 525
    :cond_b
    move-object v7, v0

    .line 526
    move-object v0, v1

    .line 527
    move-object v6, v4

    .line 528
    move-object v4, v9

    .line 529
    move-object v1, v5

    .line 530
    move-object v5, v0

    .line 531
    :goto_7
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 532
    .line 533
    :goto_8
    move-object v1, v2

    .line 534
    move-object v9, v4

    .line 535
    move-object v0, v5

    .line 536
    move-object v2, v6

    .line 537
    goto/16 :goto_1d

    .line 538
    .line 539
    :cond_c
    if-nez v21, :cond_2b

    .line 540
    .line 541
    if-eqz v8, :cond_d

    .line 542
    .line 543
    goto/16 :goto_1b

    .line 544
    .line 545
    :cond_d
    if-eqz v10, :cond_1b

    .line 546
    .line 547
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 548
    .line 549
    .line 550
    move-result-object v5

    .line 551
    new-instance v8, Ljava/text/SimpleDateFormat;

    .line 552
    .line 553
    const-string v10, "yyyy-MM-dd HH:mm:ss ZZZ"

    .line 554
    .line 555
    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 556
    .line 557
    invoke-direct {v8, v10, v12}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 558
    .line 559
    .line 560
    new-instance v10, Ljava/util/Date;

    .line 561
    .line 562
    invoke-direct {v10}, Ljava/util/Date;-><init>()V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v8, v10}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v8

    .line 569
    const-string v10, "format(...)"

    .line 570
    .line 571
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    const-string v10, "X-Request-TimeStamp"

    .line 575
    .line 576
    invoke-virtual {v5, v10, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v5

    .line 583
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v5

    .line 587
    instance-of v6, v5, Ljava/util/Map;

    .line 588
    .line 589
    if-eqz v6, :cond_e

    .line 590
    .line 591
    check-cast v5, Ljava/util/Map;

    .line 592
    .line 593
    goto :goto_9

    .line 594
    :cond_e
    const/4 v5, 0x0

    .line 595
    :goto_9
    if-nez v5, :cond_10

    .line 596
    .line 597
    iget-object v5, v0, Lub/e;->a:Ljava/lang/String;

    .line 598
    .line 599
    const-string v6, "Failed to get the apiSpecific Map."

    .line 600
    .line 601
    invoke-static {v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 602
    .line 603
    .line 604
    move-result v5

    .line 605
    invoke-static {v5}, LNj/K;->c(I)V

    .line 606
    .line 607
    .line 608
    :cond_f
    move-object v7, v0

    .line 609
    move-object v0, v1

    .line 610
    move-object v1, v2

    .line 611
    move-object v2, v4

    .line 612
    goto/16 :goto_1d

    .line 613
    .line 614
    :cond_10
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 615
    .line 616
    .line 617
    move-result-object v6

    .line 618
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getParams()Ljava/util/Map;

    .line 619
    .line 620
    .line 621
    move-result-object v8

    .line 622
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    const-string v10, "params"

    .line 626
    .line 627
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v10

    .line 634
    instance-of v11, v10, Ljava/util/ArrayList;

    .line 635
    .line 636
    if-eqz v11, :cond_11

    .line 637
    .line 638
    check-cast v10, Ljava/util/ArrayList;

    .line 639
    .line 640
    :goto_a
    move-object/from16 v12, v19

    .line 641
    .line 642
    goto :goto_b

    .line 643
    :cond_11
    const/4 v10, 0x0

    .line 644
    goto :goto_a

    .line 645
    :goto_b
    invoke-interface {v5, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v5

    .line 649
    instance-of v11, v5, Ljava/util/ArrayList;

    .line 650
    .line 651
    if-eqz v11, :cond_12

    .line 652
    .line 653
    check-cast v5, Ljava/util/ArrayList;

    .line 654
    .line 655
    goto :goto_c

    .line 656
    :cond_12
    const/4 v5, 0x0

    .line 657
    :goto_c
    const-string v11, ""

    .line 658
    .line 659
    if-eqz v10, :cond_16

    .line 660
    .line 661
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 662
    .line 663
    .line 664
    move-result-object v10

    .line 665
    :cond_13
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 666
    .line 667
    .line 668
    move-result v12

    .line 669
    if-eqz v12, :cond_16

    .line 670
    .line 671
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v12

    .line 675
    check-cast v12, Ljava/lang/String;

    .line 676
    .line 677
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 678
    .line 679
    .line 680
    move-result-object v13

    .line 681
    :goto_d
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 682
    .line 683
    .line 684
    move-result v15

    .line 685
    if-eqz v15, :cond_13

    .line 686
    .line 687
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v15

    .line 691
    check-cast v15, Lkotlin/Pair;

    .line 692
    .line 693
    invoke-virtual {v15}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v16

    .line 697
    move-object/from16 p0, v5

    .line 698
    .line 699
    move-object/from16 v5, v16

    .line 700
    .line 701
    check-cast v5, Ljava/lang/String;

    .line 702
    .line 703
    invoke-static {v12, v5}, LGj/w;->t(Ljava/lang/String;Ljava/lang/String;)I

    .line 704
    .line 705
    .line 706
    move-result v5

    .line 707
    if-nez v5, :cond_15

    .line 708
    .line 709
    invoke-virtual {v15}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    instance-of v15, v5, Ljava/lang/String;

    .line 714
    .line 715
    if-eqz v15, :cond_14

    .line 716
    .line 717
    check-cast v5, Ljava/lang/String;

    .line 718
    .line 719
    goto :goto_e

    .line 720
    :cond_14
    const/4 v5, 0x0

    .line 721
    :goto_e
    if-eqz v5, :cond_15

    .line 722
    .line 723
    invoke-static {v5}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 724
    .line 725
    .line 726
    move-result-object v5

    .line 727
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    new-instance v15, Ljava/lang/StringBuilder;

    .line 732
    .line 733
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 734
    .line 735
    .line 736
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 737
    .line 738
    .line 739
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 740
    .line 741
    .line 742
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v11

    .line 746
    :cond_15
    move-object/from16 v5, p0

    .line 747
    .line 748
    goto :goto_d

    .line 749
    :cond_16
    move-object/from16 p0, v5

    .line 750
    .line 751
    if-eqz p0, :cond_19

    .line 752
    .line 753
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 754
    .line 755
    .line 756
    move-result-object v5

    .line 757
    :cond_17
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 758
    .line 759
    .line 760
    move-result v6

    .line 761
    if-eqz v6, :cond_19

    .line 762
    .line 763
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v6

    .line 767
    check-cast v6, Ljava/lang/String;

    .line 768
    .line 769
    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 770
    .line 771
    .line 772
    move-result-object v10

    .line 773
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 774
    .line 775
    .line 776
    move-result-object v10

    .line 777
    :cond_18
    :goto_f
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 778
    .line 779
    .line 780
    move-result v12

    .line 781
    if-eqz v12, :cond_17

    .line 782
    .line 783
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v12

    .line 787
    check-cast v12, Ljava/util/Map$Entry;

    .line 788
    .line 789
    invoke-interface {v12}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v13

    .line 793
    check-cast v13, Ljava/lang/String;

    .line 794
    .line 795
    invoke-static {v6, v13}, LGj/w;->t(Ljava/lang/String;Ljava/lang/String;)I

    .line 796
    .line 797
    .line 798
    move-result v13

    .line 799
    if-nez v13, :cond_18

    .line 800
    .line 801
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v12

    .line 805
    new-instance v13, Ljava/lang/StringBuilder;

    .line 806
    .line 807
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 808
    .line 809
    .line 810
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 811
    .line 812
    .line 813
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 814
    .line 815
    .line 816
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 817
    .line 818
    .line 819
    move-result-object v11

    .line 820
    goto :goto_f

    .line 821
    :cond_19
    iput-object v0, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 822
    .line 823
    iput-object v4, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 824
    .line 825
    iput-object v1, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 826
    .line 827
    iput-object v9, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 828
    .line 829
    iput-object v1, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 830
    .line 831
    const/4 v5, 0x4

    .line 832
    iput v5, v2, Lub/e$a;->l:I

    .line 833
    .line 834
    sget-object v5, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 835
    .line 836
    invoke-virtual {v11, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 837
    .line 838
    .line 839
    move-result-object v5

    .line 840
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v14, v5, v2}, Lob/e;->g([BLgi/c;)Ljava/io/Serializable;

    .line 844
    .line 845
    .line 846
    move-result-object v5

    .line 847
    if-ne v5, v3, :cond_1a

    .line 848
    .line 849
    goto/16 :goto_1f

    .line 850
    .line 851
    :cond_1a
    move-object v7, v0

    .line 852
    move-object v0, v1

    .line 853
    move-object v6, v4

    .line 854
    move-object v4, v9

    .line 855
    move-object v1, v5

    .line 856
    move-object v5, v0

    .line 857
    :goto_10
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 858
    .line 859
    goto/16 :goto_8

    .line 860
    .line 861
    :cond_1b
    move-object/from16 v12, v19

    .line 862
    .line 863
    invoke-interface/range {p0 .. p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 864
    .line 865
    .line 866
    move-result-object v5

    .line 867
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 868
    .line 869
    .line 870
    move-result-object v5

    .line 871
    move-object v15, v4

    .line 872
    move-object v4, v5

    .line 873
    move-object v13, v9

    .line 874
    move-object v5, v14

    .line 875
    move-object v9, v0

    .line 876
    move-object v0, v1

    .line 877
    move-object/from16 v1, p1

    .line 878
    .line 879
    :cond_1c
    :goto_11
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 880
    .line 881
    .line 882
    move-result v6

    .line 883
    if-eqz v6, :cond_2a

    .line 884
    .line 885
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v6

    .line 889
    check-cast v6, Ljava/util/Map$Entry;

    .line 890
    .line 891
    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v8

    .line 895
    if-eqz v8, :cond_1c

    .line 896
    .line 897
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v10

    .line 901
    check-cast v10, Ljava/lang/CharSequence;

    .line 902
    .line 903
    const/4 v14, 0x0

    .line 904
    invoke-static {v8, v10, v14}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 905
    .line 906
    .line 907
    move-result v8

    .line 908
    const/4 v10, 0x1

    .line 909
    if-ne v8, v10, :cond_1c

    .line 910
    .line 911
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 912
    .line 913
    .line 914
    move-result-object v6

    .line 915
    instance-of v8, v6, Ljava/util/Map;

    .line 916
    .line 917
    if-eqz v8, :cond_1d

    .line 918
    .line 919
    check-cast v6, Ljava/util/Map;

    .line 920
    .line 921
    goto :goto_12

    .line 922
    :cond_1d
    const/4 v6, 0x0

    .line 923
    :goto_12
    if-eqz v6, :cond_1c

    .line 924
    .line 925
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 926
    .line 927
    .line 928
    move-result-object v6

    .line 929
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 930
    .line 931
    .line 932
    move-result-object v6

    .line 933
    :goto_13
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 934
    .line 935
    .line 936
    move-result v8

    .line 937
    if-eqz v8, :cond_1c

    .line 938
    .line 939
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    move-result-object v8

    .line 943
    check-cast v8, Ljava/util/Map$Entry;

    .line 944
    .line 945
    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 946
    .line 947
    .line 948
    move-result-object v10

    .line 949
    if-eqz v10, :cond_28

    .line 950
    .line 951
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 952
    .line 953
    .line 954
    move-result-object v14

    .line 955
    check-cast v14, Ljava/lang/CharSequence;

    .line 956
    .line 957
    move-object/from16 p0, v6

    .line 958
    .line 959
    const/4 v6, 0x0

    .line 960
    invoke-static {v10, v14, v6}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 961
    .line 962
    .line 963
    move-result v10

    .line 964
    const/4 v6, 0x1

    .line 965
    if-ne v10, v6, :cond_29

    .line 966
    .line 967
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 968
    .line 969
    .line 970
    move-result-object v8

    .line 971
    instance-of v10, v8, Ljava/util/Map;

    .line 972
    .line 973
    if-eqz v10, :cond_1e

    .line 974
    .line 975
    check-cast v8, Ljava/util/Map;

    .line 976
    .line 977
    goto :goto_14

    .line 978
    :cond_1e
    const/4 v8, 0x0

    .line 979
    :goto_14
    if-eqz v8, :cond_1f

    .line 980
    .line 981
    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 982
    .line 983
    .line 984
    move-result-object v10

    .line 985
    goto :goto_15

    .line 986
    :cond_1f
    const/4 v10, 0x0

    .line 987
    :goto_15
    instance-of v14, v10, Ljava/util/List;

    .line 988
    .line 989
    if-eqz v14, :cond_20

    .line 990
    .line 991
    check-cast v10, Ljava/util/List;

    .line 992
    .line 993
    goto :goto_16

    .line 994
    :cond_20
    const/4 v10, 0x0

    .line 995
    :goto_16
    if-eqz v8, :cond_21

    .line 996
    .line 997
    invoke-interface {v8, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 998
    .line 999
    .line 1000
    move-result-object v8

    .line 1001
    goto :goto_17

    .line 1002
    :cond_21
    const/4 v8, 0x0

    .line 1003
    :goto_17
    instance-of v14, v8, Ljava/util/List;

    .line 1004
    .line 1005
    if-eqz v14, :cond_22

    .line 1006
    .line 1007
    check-cast v8, Ljava/util/List;

    .line 1008
    .line 1009
    goto :goto_18

    .line 1010
    :cond_22
    const/4 v8, 0x0

    .line 1011
    :goto_18
    if-eqz v10, :cond_23

    .line 1012
    .line 1013
    check-cast v10, Ljava/util/Collection;

    .line 1014
    .line 1015
    const/4 v14, 0x0

    .line 1016
    new-array v6, v14, [Ljava/lang/String;

    .line 1017
    .line 1018
    invoke-interface {v10, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v6

    .line 1022
    check-cast v6, [Ljava/lang/String;

    .line 1023
    .line 1024
    if-nez v6, :cond_24

    .line 1025
    .line 1026
    goto :goto_19

    .line 1027
    :cond_23
    const/4 v14, 0x0

    .line 1028
    :goto_19
    new-array v6, v14, [Ljava/lang/String;

    .line 1029
    .line 1030
    :cond_24
    if-eqz v8, :cond_25

    .line 1031
    .line 1032
    check-cast v8, Ljava/util/Collection;

    .line 1033
    .line 1034
    new-array v10, v14, [Ljava/lang/String;

    .line 1035
    .line 1036
    invoke-interface {v8, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v8

    .line 1040
    check-cast v8, [Ljava/lang/String;

    .line 1041
    .line 1042
    if-nez v8, :cond_26

    .line 1043
    .line 1044
    :cond_25
    new-array v8, v14, [Ljava/lang/String;

    .line 1045
    .line 1046
    :cond_26
    invoke-virtual {v15}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v10

    .line 1050
    invoke-virtual {v15}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getParams()Ljava/util/Map;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v14

    .line 1054
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1055
    .line 1056
    .line 1057
    invoke-static {v6, v8, v10, v14}, Lob/e;->h([Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/storeapi/modelprivate/Headers;Ljava/util/Map;)Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v6

    .line 1061
    iput-object v9, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 1062
    .line 1063
    iput-object v15, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 1064
    .line 1065
    iput-object v0, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 1066
    .line 1067
    iput-object v13, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 1068
    .line 1069
    iput-object v1, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 1070
    .line 1071
    iput-object v5, v2, Lub/e$a;->f:Lob/e;

    .line 1072
    .line 1073
    iput-object v4, v2, Lub/e$a;->g:Ljava/util/Iterator;

    .line 1074
    .line 1075
    iput-object v0, v2, Lub/e$a;->h:Lkotlin/jvm/internal/F;

    .line 1076
    .line 1077
    const/4 v8, 0x5

    .line 1078
    iput v8, v2, Lub/e$a;->l:I

    .line 1079
    .line 1080
    sget-object v8, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 1081
    .line 1082
    invoke-virtual {v6, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1083
    .line 1084
    .line 1085
    move-result-object v6

    .line 1086
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1087
    .line 1088
    .line 1089
    invoke-virtual {v5, v6, v2}, Lob/e;->g([BLgi/c;)Ljava/io/Serializable;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v6

    .line 1093
    if-ne v6, v3, :cond_27

    .line 1094
    .line 1095
    goto/16 :goto_1f

    .line 1096
    .line 1097
    :cond_27
    move-object v14, v6

    .line 1098
    move-object v6, v1

    .line 1099
    move-object v1, v14

    .line 1100
    move-object v14, v0

    .line 1101
    :goto_1a
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1102
    .line 1103
    move-object v1, v6

    .line 1104
    move-object v0, v14

    .line 1105
    goto/16 :goto_11

    .line 1106
    .line 1107
    :cond_28
    move-object/from16 p0, v6

    .line 1108
    .line 1109
    :cond_29
    move-object/from16 v6, p0

    .line 1110
    .line 1111
    goto/16 :goto_13

    .line 1112
    .line 1113
    :cond_2a
    move-object v1, v2

    .line 1114
    move-object v7, v9

    .line 1115
    move-object v9, v13

    .line 1116
    move-object v2, v15

    .line 1117
    goto :goto_1d

    .line 1118
    :cond_2b
    :goto_1b
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getBody()[B

    .line 1119
    .line 1120
    .line 1121
    move-result-object v5

    .line 1122
    iput-object v0, v2, Lub/e$a;->a:Ljava/lang/Object;

    .line 1123
    .line 1124
    iput-object v4, v2, Lub/e$a;->b:Ljava/lang/Object;

    .line 1125
    .line 1126
    iput-object v1, v2, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 1127
    .line 1128
    iput-object v9, v2, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 1129
    .line 1130
    iput-object v1, v2, Lub/e$a;->e:Ljava/lang/Object;

    .line 1131
    .line 1132
    const/4 v6, 0x3

    .line 1133
    iput v6, v2, Lub/e$a;->l:I

    .line 1134
    .line 1135
    invoke-virtual {v14, v5, v2}, Lob/e;->g([BLgi/c;)Ljava/io/Serializable;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v5

    .line 1139
    if-ne v5, v3, :cond_2c

    .line 1140
    .line 1141
    goto/16 :goto_1f

    .line 1142
    .line 1143
    :cond_2c
    move-object v7, v0

    .line 1144
    move-object v0, v1

    .line 1145
    move-object v6, v4

    .line 1146
    move-object v4, v9

    .line 1147
    move-object v1, v5

    .line 1148
    move-object v5, v0

    .line 1149
    :goto_1c
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1150
    .line 1151
    goto/16 :goto_8

    .line 1152
    .line 1153
    :goto_1d
    iget-object v4, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1154
    .line 1155
    if-nez v4, :cond_30

    .line 1156
    .line 1157
    const-string v4, "account-flow-url-patterns"

    .line 1158
    .line 1159
    const/4 v5, 0x0

    .line 1160
    invoke-virtual {v9, v5, v4}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v4

    .line 1164
    check-cast v4, Ljava/lang/String;

    .line 1165
    .line 1166
    if-eqz v4, :cond_2e

    .line 1167
    .line 1168
    sget-object v5, LGj/q;->IGNORE_CASE:LGj/q;

    .line 1169
    .line 1170
    const-string v6, "option"

    .line 1171
    .line 1172
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1173
    .line 1174
    .line 1175
    invoke-virtual {v5}, LGj/q;->a()I

    .line 1176
    .line 1177
    .line 1178
    move-result v5

    .line 1179
    and-int/lit8 v6, v5, 0x2

    .line 1180
    .line 1181
    if-eqz v6, :cond_2d

    .line 1182
    .line 1183
    or-int/lit8 v5, v5, 0x40

    .line 1184
    .line 1185
    :cond_2d
    invoke-static {v4, v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v4

    .line 1189
    const-string v5, "compile(...)"

    .line 1190
    .line 1191
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1192
    .line 1193
    .line 1194
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v5

    .line 1198
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v5

    .line 1202
    invoke-virtual {v4, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v4

    .line 1206
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 1207
    .line 1208
    .line 1209
    move-result v4

    .line 1210
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v5

    .line 1214
    goto :goto_1e

    .line 1215
    :cond_2e
    const/4 v5, 0x0

    .line 1216
    :goto_1e
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1217
    .line 1218
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v4

    .line 1222
    if-eqz v4, :cond_31

    .line 1223
    .line 1224
    const/4 v14, 0x0

    .line 1225
    new-array v4, v14, [B

    .line 1226
    .line 1227
    new-instance v5, Lob/e;

    .line 1228
    .line 1229
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v6

    .line 1233
    const-string v7, "timeLimited"

    .line 1234
    .line 1235
    invoke-virtual {v6, v7}, LP8/a;->b(Ljava/lang/String;)Lcom/apple/android/music/foothill/impl/e;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v6

    .line 1239
    sget-object v7, Lob/e$b;->TimeLimited:Lob/e$b;

    .line 1240
    .line 1241
    invoke-direct {v5, v6, v7}, Lob/e;-><init>(Lcom/apple/android/music/foothill/impl/e;Lob/e$b;)V

    .line 1242
    .line 1243
    .line 1244
    sget-object v6, Lob/e$a;->AccountCreation:Lob/e$a;

    .line 1245
    .line 1246
    iput-object v2, v1, Lub/e$a;->a:Ljava/lang/Object;

    .line 1247
    .line 1248
    iput-object v0, v1, Lub/e$a;->b:Ljava/lang/Object;

    .line 1249
    .line 1250
    iput-object v0, v1, Lub/e$a;->c:Lkotlin/jvm/internal/F;

    .line 1251
    .line 1252
    const/4 v7, 0x0

    .line 1253
    iput-object v7, v1, Lub/e$a;->d:Lcom/apple/android/music/storeapi/model/Bag;

    .line 1254
    .line 1255
    iput-object v7, v1, Lub/e$a;->e:Ljava/lang/Object;

    .line 1256
    .line 1257
    iput-object v7, v1, Lub/e$a;->f:Lob/e;

    .line 1258
    .line 1259
    iput-object v7, v1, Lub/e$a;->g:Ljava/util/Iterator;

    .line 1260
    .line 1261
    iput-object v7, v1, Lub/e$a;->h:Lkotlin/jvm/internal/F;

    .line 1262
    .line 1263
    const/4 v7, 0x6

    .line 1264
    iput v7, v1, Lub/e$a;->l:I

    .line 1265
    .line 1266
    invoke-virtual {v5, v6, v4, v1}, Lob/e;->e(Lob/e$a;[BLgi/c;)Ljava/io/Serializable;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v1

    .line 1270
    if-ne v1, v3, :cond_2f

    .line 1271
    .line 1272
    :goto_1f
    return-object v3

    .line 1273
    :cond_2f
    move-object v3, v0

    .line 1274
    :goto_20
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1275
    .line 1276
    move-object v0, v3

    .line 1277
    goto :goto_21

    .line 1278
    :cond_30
    iget-object v1, v7, Lub/e;->a:Ljava/lang/String;

    .line 1279
    .line 1280
    const-string v3, "Sig not needed"

    .line 1281
    .line 1282
    invoke-static {v1, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 1283
    .line 1284
    .line 1285
    move-result v1

    .line 1286
    invoke-static {v1}, LNj/K;->c(I)V

    .line 1287
    .line 1288
    .line 1289
    :cond_31
    :goto_21
    iget-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1290
    .line 1291
    check-cast v1, [B

    .line 1292
    .line 1293
    if-eqz v1, :cond_32

    .line 1294
    .line 1295
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v1

    .line 1299
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1300
    .line 1301
    check-cast v0, [B

    .line 1302
    .line 1303
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 1304
    .line 1305
    .line 1306
    move-result-object v0

    .line 1307
    new-instance v2, Ljava/lang/String;

    .line 1308
    .line 1309
    sget-object v3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 1310
    .line 1311
    invoke-direct {v2, v0, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 1312
    .line 1313
    .line 1314
    const-string v0, "X-Apple-ActionSignature"

    .line 1315
    .line 1316
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1317
    .line 1318
    .line 1319
    :cond_32
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1320
    .line 1321
    return-object v0

    .line 1322
    :goto_22
    iget-object v0, v0, Lub/e;->a:Ljava/lang/String;

    .line 1323
    .line 1324
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1325
    .line 1326
    .line 1327
    invoke-static {v15}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1328
    .line 1329
    .line 1330
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1331
    .line 1332
    .line 1333
    invoke-static/range {p0 .. p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1334
    .line 1335
    .line 1336
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1337
    .line 1338
    return-object v0

    .line 1339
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

.method public final b(Lcom/apple/android/music/storeapi/modelprivate/Request;)V
    .locals 0

    .line 1
    return-void
.end method
