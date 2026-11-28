.class public final LIb/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Llb/b;Ljava/lang/String;ZIZZZLjava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    move-object/from16 v2, p8

    .line 6
    .line 7
    instance-of v3, v2, LIb/c;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, LIb/c;

    .line 13
    .line 14
    iget v4, v3, LIb/c;->c:I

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
    iput v4, v3, LIb/c;->c:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, LIb/c;

    .line 27
    .line 28
    invoke-direct {v3, v2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, LIb/c;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, LIb/c;->c:I

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    if-eqz v5, :cond_2

    .line 39
    .line 40
    if-ne v5, v6, :cond_1

    .line 41
    .line 42
    iget-object v0, v3, LIb/c;->a:Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;

    .line 43
    .line 44
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_1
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
    :cond_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    xor-int/lit8 v2, p5, 0x1

    .line 61
    .line 62
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    new-instance v5, Lkotlin/Pair;

    .line 67
    .line 68
    const-string v7, "clean"

    .line 69
    .line 70
    invoke-direct {v5, v7, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {v5}, [Lkotlin/Pair;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v2}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const/4 v5, 0x2

    .line 82
    if-eqz p2, :cond_3

    .line 83
    .line 84
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    new-instance v7, Lkotlin/Pair;

    .line 93
    .line 94
    const-string v8, "id"

    .line 95
    .line 96
    invoke-direct {v7, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v7}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    new-instance v7, Lkotlin/Pair;

    .line 104
    .line 105
    const-string v8, "store"

    .line 106
    .line 107
    invoke-direct {v7, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v7}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string v7, "match"

    .line 115
    .line 116
    invoke-interface {v2, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-le v7, v5, :cond_4

    .line 125
    .line 126
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    const/16 v8, 0x2e

    .line 131
    .line 132
    if-ne v7, v8, :cond_4

    .line 133
    .line 134
    const-string v7, "radio-station-id"

    .line 135
    .line 136
    invoke-interface {v2, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    const-string v7, "station-hash"

    .line 141
    .line 142
    invoke-interface {v2, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    :goto_1
    const/4 v0, 0x0

    .line 146
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    new-instance v8, Lkotlin/Pair;

    .line 151
    .line 152
    const-string v9, "global-version"

    .line 153
    .line 154
    invoke-direct {v8, v9, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 158
    .line 159
    new-instance v9, Lkotlin/Pair;

    .line 160
    .line 161
    const-string v10, "include-asset-info"

    .line 162
    .line 163
    invoke-direct {v9, v10, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    new-instance v10, Lkotlin/Pair;

    .line 167
    .line 168
    const-string v11, "include-metadata"

    .line 169
    .line 170
    invoke-direct {v10, v11, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v11, Lkotlin/Pair;

    .line 174
    .line 175
    const-string v12, "include-station-dict"

    .line 176
    .line 177
    invoke-direct {v11, v12, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 181
    .line 182
    new-instance v12, Lkotlin/Pair;

    .line 183
    .line 184
    const-string v13, "is-async"

    .line 185
    .line 186
    invoke-direct {v12, v13, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    new-instance v13, Lkotlin/Pair;

    .line 194
    .line 195
    const-string v14, "reason-type"

    .line 196
    .line 197
    invoke-direct {v13, v14, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    new-instance v14, Lkotlin/Pair;

    .line 205
    .line 206
    const-string v7, "station-requests"

    .line 207
    .line 208
    invoke-direct {v14, v7, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    new-instance v15, Lkotlin/Pair;

    .line 216
    .line 217
    const-string v7, "will-continue-playback"

    .line 218
    .line 219
    invoke-direct {v15, v7, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    filled-new-array/range {v8 .. v15}, [Lkotlin/Pair;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-static {v2}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    invoke-interface {v7}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 235
    .line 236
    .line 237
    move-result-wide v7

    .line 238
    const-wide/16 v9, 0x0

    .line 239
    .line 240
    cmp-long v9, v7, v9

    .line 241
    .line 242
    if-lez v9, :cond_5

    .line 243
    .line 244
    invoke-virtual/range {p0 .. p0}, Llb/b;->h()Llb/b$b;

    .line 245
    .line 246
    .line 247
    move-result-object v9

    .line 248
    iget-object v9, v9, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 249
    .line 250
    sget-object v10, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 251
    .line 252
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    sget-wide v10, Lcom/apple/android/music/foothill/javanative/ADIInterface;->i:J

    .line 256
    .line 257
    long-to-int v10, v10

    .line 258
    invoke-virtual {v9, v10, v7, v8}, Lcom/apple/android/music/foothill/impl/e;->g(IJ)[B

    .line 259
    .line 260
    .line 261
    move-result-object v7

    .line 262
    invoke-static {v7, v5}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    const-string v7, "kbsyncs"

    .line 267
    .line 268
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    invoke-interface {v2, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 273
    .line 274
    .line 275
    :catch_0
    :cond_5
    const/4 v5, 0x7

    .line 276
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    new-instance v7, Lkotlin/Pair;

    .line 281
    .line 282
    const-string v8, "version"

    .line 283
    .line 284
    invoke-direct {v7, v8, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    new-instance v5, Lkotlin/Pair;

    .line 288
    .line 289
    const-string v8, "content"

    .line 290
    .line 291
    invoke-direct {v5, v8, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    filled-new-array {v7, v5}, [Lkotlin/Pair;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    invoke-static {v2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    sget-object v5, Lcom/apple/android/music/storeapi/bplist/c;->a:Ljava/util/logging/Logger;

    .line 303
    .line 304
    new-instance v5, Lcom/apple/android/music/storeapi/bplist/a;

    .line 305
    .line 306
    invoke-direct {v5, v0}, Lcom/apple/android/music/storeapi/bplist/a;-><init>(I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v5, v2}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    invoke-static {v5}, Lcom/apple/android/music/storeapi/bplist/c;->h(Lcom/apple/android/music/storeapi/bplist/a;)[B

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual/range {p0 .. p0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    if-eqz v2, :cond_8

    .line 328
    .line 329
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRadioBaseUrl()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    if-eqz v2, :cond_8

    .line 334
    .line 335
    const-string v5, "/getTracks"

    .line 336
    .line 337
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    new-instance v5, Ltb/c$a;

    .line 342
    .line 343
    invoke-direct {v5}, Ltb/c$a;-><init>()V

    .line 344
    .line 345
    .line 346
    sget-object v7, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 347
    .line 348
    invoke-virtual {v5, v7}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v5, v2}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    const-string v7, "X-Guid"

    .line 367
    .line 368
    invoke-virtual {v5, v7, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    const-string v2, "Content-Type"

    .line 372
    .line 373
    const-string v7, "application/x-apple-plist"

    .line 374
    .line 375
    invoke-virtual {v5, v2, v7}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-static/range {p6 .. p6}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    const-string v7, "X-Apple-Private-Listening"

    .line 383
    .line 384
    invoke-virtual {v5, v7, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v5, v0}, Ltb/c$a;->b([B)V

    .line 388
    .line 389
    .line 390
    iput-boolean v6, v5, Ltb/c$a;->f:Z

    .line 391
    .line 392
    if-eqz v1, :cond_6

    .line 393
    .line 394
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    if-lez v0, :cond_6

    .line 399
    .line 400
    const-string v0, "X-Apple-Device-Forwarded"

    .line 401
    .line 402
    invoke-virtual {v5, v0, v1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    :cond_6
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;

    .line 406
    .line 407
    invoke-virtual {v5}, Ltb/c$a;->a()Ltb/b;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    iput-object v0, v3, LIb/c;->a:Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;

    .line 412
    .line 413
    iput v6, v3, LIb/c;->c:I

    .line 414
    .line 415
    invoke-static {v1, v3}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    if-ne v2, v4, :cond_7

    .line 420
    .line 421
    return-object v4

    .line 422
    :cond_7
    :goto_2
    check-cast v2, Ltb/f;

    .line 423
    .line 424
    invoke-static {v2}, LH1/n;->i(Ltb/f;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0, v2}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;->toRadioGetTracksResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    return-object v0

    .line 432
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 433
    .line 434
    const-string v1, "Radio base URL not available in bag config"

    .line 435
    .line 436
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw v0
.end method
