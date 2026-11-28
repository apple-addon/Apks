.class public final synthetic LBa/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LBa/q;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 60

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, LBa/q;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v0, p1

    .line 9
    .line 10
    check-cast v0, Lwc/b$b;

    .line 11
    .line 12
    const-string v1, "it"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lwc/b$b;->INITIALIZED:Lwc/b$b;

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :pswitch_0
    move-object/from16 v0, p1

    .line 30
    .line 31
    check-cast v0, LJ4/x;

    .line 32
    .line 33
    const-string v1, "it"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, LJ4/B;->w()V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object v0

    .line 44
    :pswitch_1
    move-object/from16 v0, p1

    .line 45
    .line 46
    check-cast v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->a(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    return-object v0

    .line 53
    :pswitch_2
    move-object/from16 v0, p1

    .line 54
    .line 55
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;->b(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0

    .line 62
    :pswitch_3
    move-object/from16 v0, p1

    .line 63
    .line 64
    check-cast v0, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;

    .line 65
    .line 66
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->d0(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0

    .line 71
    :pswitch_4
    move-object/from16 v0, p1

    .line 72
    .line 73
    check-cast v0, Lo5/a;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->g(Lo5/a;)Lkotlin/Unit;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    return-object v0

    .line 80
    :pswitch_5
    move-object/from16 v0, p1

    .line 81
    .line 82
    check-cast v0, Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    new-instance v1, Lg8/a;

    .line 89
    .line 90
    const v8, 0x7f090030

    .line 91
    .line 92
    .line 93
    const v9, 0x7f090041

    .line 94
    .line 95
    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    move v4, v9

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    move v4, v8

    .line 101
    :goto_1
    const/16 v10, 0x22

    .line 102
    .line 103
    invoke-static {v10}, LO1/q;->k(I)J

    .line 104
    .line 105
    .line 106
    move-result-wide v2

    .line 107
    const/16 v11, 0x29

    .line 108
    .line 109
    invoke-static {v11}, LO1/q;->k(I)J

    .line 110
    .line 111
    .line 112
    move-result-wide v6

    .line 113
    const/16 v5, 0x14

    .line 114
    .line 115
    invoke-direct/range {v1 .. v7}, Lg8/a;-><init>(JIIJ)V

    .line 116
    .line 117
    .line 118
    new-instance v3, Lg8/a;

    .line 119
    .line 120
    const/high16 v2, 0x7f090000

    .line 121
    .line 122
    const v4, 0x7f09000f

    .line 123
    .line 124
    .line 125
    if-eqz v0, :cond_2

    .line 126
    .line 127
    move v15, v2

    .line 128
    goto :goto_2

    .line 129
    :cond_2
    move v15, v4

    .line 130
    :goto_2
    invoke-static {v10}, LO1/q;->k(I)J

    .line 131
    .line 132
    .line 133
    move-result-wide v13

    .line 134
    invoke-static {v11}, LO1/q;->k(I)J

    .line 135
    .line 136
    .line 137
    move-result-wide v17

    .line 138
    const/16 v16, 0x14

    .line 139
    .line 140
    move-object v12, v3

    .line 141
    invoke-direct/range {v12 .. v18}, Lg8/a;-><init>(JIIJ)V

    .line 142
    .line 143
    .line 144
    new-instance v11, Lg8/a;

    .line 145
    .line 146
    if-eqz v0, :cond_3

    .line 147
    .line 148
    move v14, v9

    .line 149
    goto :goto_3

    .line 150
    :cond_3
    move v14, v8

    .line 151
    :goto_3
    const/16 v5, 0x1c

    .line 152
    .line 153
    invoke-static {v5}, LO1/q;->k(I)J

    .line 154
    .line 155
    .line 156
    move-result-wide v12

    .line 157
    invoke-static {v10}, LO1/q;->k(I)J

    .line 158
    .line 159
    .line 160
    move-result-wide v16

    .line 161
    const/16 v15, 0x14

    .line 162
    .line 163
    invoke-direct/range {v11 .. v17}, Lg8/a;-><init>(JIIJ)V

    .line 164
    .line 165
    .line 166
    new-instance v12, Lg8/a;

    .line 167
    .line 168
    if-eqz v0, :cond_4

    .line 169
    .line 170
    move v15, v2

    .line 171
    goto :goto_4

    .line 172
    :cond_4
    move v15, v4

    .line 173
    :goto_4
    invoke-static {v5}, LO1/q;->k(I)J

    .line 174
    .line 175
    .line 176
    move-result-wide v13

    .line 177
    invoke-static {v10}, LO1/q;->k(I)J

    .line 178
    .line 179
    .line 180
    move-result-wide v17

    .line 181
    const/16 v16, 0x14

    .line 182
    .line 183
    invoke-direct/range {v12 .. v18}, Lg8/a;-><init>(JIIJ)V

    .line 184
    .line 185
    .line 186
    new-instance v6, Lg8/a;

    .line 187
    .line 188
    if-eqz v0, :cond_5

    .line 189
    .line 190
    move/from16 v16, v9

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_5
    move/from16 v16, v8

    .line 194
    .line 195
    :goto_5
    const/16 v7, 0x16

    .line 196
    .line 197
    invoke-static {v7}, LO1/q;->k(I)J

    .line 198
    .line 199
    .line 200
    move-result-wide v14

    .line 201
    invoke-static {v5}, LO1/q;->k(I)J

    .line 202
    .line 203
    .line 204
    move-result-wide v18

    .line 205
    const/16 v17, 0x14

    .line 206
    .line 207
    move-object v13, v6

    .line 208
    invoke-direct/range {v13 .. v19}, Lg8/a;-><init>(JIIJ)V

    .line 209
    .line 210
    .line 211
    new-instance v13, Lg8/a;

    .line 212
    .line 213
    if-eqz v0, :cond_6

    .line 214
    .line 215
    move/from16 v16, v2

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_6
    move/from16 v16, v4

    .line 219
    .line 220
    :goto_6
    invoke-static {v7}, LO1/q;->k(I)J

    .line 221
    .line 222
    .line 223
    move-result-wide v14

    .line 224
    invoke-static {v5}, LO1/q;->k(I)J

    .line 225
    .line 226
    .line 227
    move-result-wide v18

    .line 228
    const/16 v17, 0x14

    .line 229
    .line 230
    invoke-direct/range {v13 .. v19}, Lg8/a;-><init>(JIIJ)V

    .line 231
    .line 232
    .line 233
    new-instance v14, Lg8/a;

    .line 234
    .line 235
    if-eqz v0, :cond_7

    .line 236
    .line 237
    move/from16 v17, v4

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_7
    move/from16 v17, v9

    .line 241
    .line 242
    :goto_7
    invoke-static {v7}, LO1/q;->k(I)J

    .line 243
    .line 244
    .line 245
    move-result-wide v15

    .line 246
    invoke-static {v5}, LO1/q;->k(I)J

    .line 247
    .line 248
    .line 249
    move-result-wide v19

    .line 250
    const/16 v18, 0x14

    .line 251
    .line 252
    invoke-direct/range {v14 .. v20}, Lg8/a;-><init>(JIIJ)V

    .line 253
    .line 254
    .line 255
    new-instance v15, Lg8/a;

    .line 256
    .line 257
    const v5, 0x7f09001f

    .line 258
    .line 259
    .line 260
    if-eqz v0, :cond_8

    .line 261
    .line 262
    move/from16 v18, v9

    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_8
    move/from16 v18, v5

    .line 266
    .line 267
    :goto_8
    const/16 v22, 0x14

    .line 268
    .line 269
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 270
    .line 271
    .line 272
    move-result-wide v16

    .line 273
    const/16 v23, 0x18

    .line 274
    .line 275
    invoke-static/range {v23 .. v23}, LO1/q;->k(I)J

    .line 276
    .line 277
    .line 278
    move-result-wide v20

    .line 279
    const/16 v19, 0x14

    .line 280
    .line 281
    invoke-direct/range {v15 .. v21}, Lg8/a;-><init>(JIIJ)V

    .line 282
    .line 283
    .line 284
    new-instance v24, Lg8/a;

    .line 285
    .line 286
    if-eqz v0, :cond_9

    .line 287
    .line 288
    move/from16 v27, v9

    .line 289
    .line 290
    goto :goto_9

    .line 291
    :cond_9
    move/from16 v27, v8

    .line 292
    .line 293
    :goto_9
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 294
    .line 295
    .line 296
    move-result-wide v25

    .line 297
    invoke-static/range {v23 .. v23}, LO1/q;->k(I)J

    .line 298
    .line 299
    .line 300
    move-result-wide v29

    .line 301
    const/16 v28, 0x14

    .line 302
    .line 303
    invoke-direct/range {v24 .. v30}, Lg8/a;-><init>(JIIJ)V

    .line 304
    .line 305
    .line 306
    new-instance v25, Lg8/a;

    .line 307
    .line 308
    if-eqz v0, :cond_a

    .line 309
    .line 310
    move/from16 v28, v2

    .line 311
    .line 312
    goto :goto_a

    .line 313
    :cond_a
    move/from16 v28, v4

    .line 314
    .line 315
    :goto_a
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 316
    .line 317
    .line 318
    move-result-wide v26

    .line 319
    invoke-static/range {v23 .. v23}, LO1/q;->k(I)J

    .line 320
    .line 321
    .line 322
    move-result-wide v30

    .line 323
    const/16 v29, 0x14

    .line 324
    .line 325
    invoke-direct/range {v25 .. v31}, Lg8/a;-><init>(JIIJ)V

    .line 326
    .line 327
    .line 328
    new-instance v26, Lg8/a;

    .line 329
    .line 330
    if-eqz v0, :cond_b

    .line 331
    .line 332
    move/from16 v29, v4

    .line 333
    .line 334
    goto :goto_b

    .line 335
    :cond_b
    move/from16 v29, v9

    .line 336
    .line 337
    :goto_b
    const/16 v16, 0x11

    .line 338
    .line 339
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 340
    .line 341
    .line 342
    move-result-wide v27

    .line 343
    invoke-static {v7}, LO1/q;->k(I)J

    .line 344
    .line 345
    .line 346
    move-result-wide v31

    .line 347
    const/16 v30, 0x14

    .line 348
    .line 349
    invoke-direct/range {v26 .. v32}, Lg8/a;-><init>(JIIJ)V

    .line 350
    .line 351
    .line 352
    new-instance v27, Lg8/a;

    .line 353
    .line 354
    if-eqz v0, :cond_c

    .line 355
    .line 356
    move/from16 v30, v2

    .line 357
    .line 358
    goto :goto_c

    .line 359
    :cond_c
    move/from16 v30, v4

    .line 360
    .line 361
    :goto_c
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 362
    .line 363
    .line 364
    move-result-wide v28

    .line 365
    invoke-static {v7}, LO1/q;->k(I)J

    .line 366
    .line 367
    .line 368
    move-result-wide v32

    .line 369
    const/16 v31, 0x14

    .line 370
    .line 371
    invoke-direct/range {v27 .. v33}, Lg8/a;-><init>(JIIJ)V

    .line 372
    .line 373
    .line 374
    new-instance v28, Lg8/a;

    .line 375
    .line 376
    if-eqz v0, :cond_d

    .line 377
    .line 378
    move/from16 v31, v9

    .line 379
    .line 380
    goto :goto_d

    .line 381
    :cond_d
    move/from16 v31, v8

    .line 382
    .line 383
    :goto_d
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 384
    .line 385
    .line 386
    move-result-wide v29

    .line 387
    invoke-static {v7}, LO1/q;->k(I)J

    .line 388
    .line 389
    .line 390
    move-result-wide v33

    .line 391
    const/16 v32, 0x14

    .line 392
    .line 393
    invoke-direct/range {v28 .. v34}, Lg8/a;-><init>(JIIJ)V

    .line 394
    .line 395
    .line 396
    new-instance v29, Lg8/a;

    .line 397
    .line 398
    if-eqz v0, :cond_e

    .line 399
    .line 400
    move/from16 v32, v9

    .line 401
    .line 402
    goto :goto_e

    .line 403
    :cond_e
    move/from16 v32, v8

    .line 404
    .line 405
    :goto_e
    const/16 v17, 0xf

    .line 406
    .line 407
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 408
    .line 409
    .line 410
    move-result-wide v30

    .line 411
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 412
    .line 413
    .line 414
    move-result-wide v34

    .line 415
    const/16 v33, 0x14

    .line 416
    .line 417
    invoke-direct/range {v29 .. v35}, Lg8/a;-><init>(JIIJ)V

    .line 418
    .line 419
    .line 420
    new-instance v30, Lg8/a;

    .line 421
    .line 422
    if-eqz v0, :cond_f

    .line 423
    .line 424
    move/from16 v33, v9

    .line 425
    .line 426
    goto :goto_f

    .line 427
    :cond_f
    move/from16 v33, v4

    .line 428
    .line 429
    :goto_f
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 430
    .line 431
    .line 432
    move-result-wide v31

    .line 433
    invoke-static {v7}, LO1/q;->k(I)J

    .line 434
    .line 435
    .line 436
    move-result-wide v35

    .line 437
    const/16 v34, 0x14

    .line 438
    .line 439
    invoke-direct/range {v30 .. v36}, Lg8/a;-><init>(JIIJ)V

    .line 440
    .line 441
    .line 442
    new-instance v31, Lg8/a;

    .line 443
    .line 444
    if-eqz v0, :cond_10

    .line 445
    .line 446
    move/from16 v34, v4

    .line 447
    .line 448
    goto :goto_10

    .line 449
    :cond_10
    move/from16 v34, v9

    .line 450
    .line 451
    :goto_10
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 452
    .line 453
    .line 454
    move-result-wide v32

    .line 455
    invoke-static {v7}, LO1/q;->k(I)J

    .line 456
    .line 457
    .line 458
    move-result-wide v36

    .line 459
    const/16 v35, 0x14

    .line 460
    .line 461
    invoke-direct/range {v31 .. v37}, Lg8/a;-><init>(JIIJ)V

    .line 462
    .line 463
    .line 464
    new-instance v32, Lg8/a;

    .line 465
    .line 466
    if-eqz v0, :cond_11

    .line 467
    .line 468
    move/from16 v35, v4

    .line 469
    .line 470
    goto :goto_11

    .line 471
    :cond_11
    move/from16 v35, v9

    .line 472
    .line 473
    :goto_11
    const/16 v7, 0x10

    .line 474
    .line 475
    invoke-static {v7}, LO1/q;->k(I)J

    .line 476
    .line 477
    .line 478
    move-result-wide v33

    .line 479
    const/16 v18, 0x15

    .line 480
    .line 481
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 482
    .line 483
    .line 484
    move-result-wide v37

    .line 485
    const/16 v36, 0x14

    .line 486
    .line 487
    invoke-direct/range {v32 .. v38}, Lg8/a;-><init>(JIIJ)V

    .line 488
    .line 489
    .line 490
    new-instance v33, Lg8/a;

    .line 491
    .line 492
    if-eqz v0, :cond_12

    .line 493
    .line 494
    move/from16 v36, v9

    .line 495
    .line 496
    goto :goto_12

    .line 497
    :cond_12
    move/from16 v36, v8

    .line 498
    .line 499
    :goto_12
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 500
    .line 501
    .line 502
    move-result-wide v34

    .line 503
    invoke-static/range {v23 .. v23}, LO1/q;->k(I)J

    .line 504
    .line 505
    .line 506
    move-result-wide v38

    .line 507
    const/16 v37, 0x14

    .line 508
    .line 509
    invoke-direct/range {v33 .. v39}, Lg8/a;-><init>(JIIJ)V

    .line 510
    .line 511
    .line 512
    new-instance v34, Lg8/a;

    .line 513
    .line 514
    if-eqz v0, :cond_13

    .line 515
    .line 516
    move/from16 v37, v9

    .line 517
    .line 518
    goto :goto_13

    .line 519
    :cond_13
    move/from16 v37, v8

    .line 520
    .line 521
    :goto_13
    invoke-static {v7}, LO1/q;->k(I)J

    .line 522
    .line 523
    .line 524
    move-result-wide v35

    .line 525
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 526
    .line 527
    .line 528
    move-result-wide v39

    .line 529
    const/16 v38, 0x14

    .line 530
    .line 531
    invoke-direct/range {v34 .. v40}, Lg8/a;-><init>(JIIJ)V

    .line 532
    .line 533
    .line 534
    new-instance v35, Lg8/a;

    .line 535
    .line 536
    if-eqz v0, :cond_14

    .line 537
    .line 538
    move/from16 v38, v2

    .line 539
    .line 540
    goto :goto_14

    .line 541
    :cond_14
    move/from16 v38, v4

    .line 542
    .line 543
    :goto_14
    invoke-static {v7}, LO1/q;->k(I)J

    .line 544
    .line 545
    .line 546
    move-result-wide v36

    .line 547
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 548
    .line 549
    .line 550
    move-result-wide v40

    .line 551
    const/16 v39, 0x14

    .line 552
    .line 553
    invoke-direct/range {v35 .. v41}, Lg8/a;-><init>(JIIJ)V

    .line 554
    .line 555
    .line 556
    new-instance v36, Lg8/a;

    .line 557
    .line 558
    if-eqz v0, :cond_15

    .line 559
    .line 560
    move/from16 v39, v4

    .line 561
    .line 562
    goto :goto_15

    .line 563
    :cond_15
    move/from16 v39, v9

    .line 564
    .line 565
    :goto_15
    invoke-static {v7}, LO1/q;->k(I)J

    .line 566
    .line 567
    .line 568
    move-result-wide v37

    .line 569
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 570
    .line 571
    .line 572
    move-result-wide v41

    .line 573
    const/16 v40, 0x14

    .line 574
    .line 575
    invoke-direct/range {v36 .. v42}, Lg8/a;-><init>(JIIJ)V

    .line 576
    .line 577
    .line 578
    new-instance v37, Lg8/a;

    .line 579
    .line 580
    if-eqz v0, :cond_16

    .line 581
    .line 582
    move/from16 v40, v9

    .line 583
    .line 584
    goto :goto_16

    .line 585
    :cond_16
    move/from16 v40, v8

    .line 586
    .line 587
    :goto_16
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 588
    .line 589
    .line 590
    move-result-wide v38

    .line 591
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 592
    .line 593
    .line 594
    move-result-wide v42

    .line 595
    const/16 v41, 0x14

    .line 596
    .line 597
    invoke-direct/range {v37 .. v43}, Lg8/a;-><init>(JIIJ)V

    .line 598
    .line 599
    .line 600
    new-instance v38, Lg8/a;

    .line 601
    .line 602
    if-eqz v0, :cond_17

    .line 603
    .line 604
    move/from16 v41, v9

    .line 605
    .line 606
    goto :goto_17

    .line 607
    :cond_17
    move/from16 v41, v5

    .line 608
    .line 609
    :goto_17
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 610
    .line 611
    .line 612
    move-result-wide v39

    .line 613
    const/16 v2, 0x12

    .line 614
    .line 615
    invoke-static {v2}, LO1/q;->k(I)J

    .line 616
    .line 617
    .line 618
    move-result-wide v43

    .line 619
    const/16 v42, 0x14

    .line 620
    .line 621
    invoke-direct/range {v38 .. v44}, Lg8/a;-><init>(JIIJ)V

    .line 622
    .line 623
    .line 624
    new-instance v39, Lg8/a;

    .line 625
    .line 626
    if-eqz v0, :cond_18

    .line 627
    .line 628
    move/from16 v42, v4

    .line 629
    .line 630
    goto :goto_18

    .line 631
    :cond_18
    move/from16 v42, v9

    .line 632
    .line 633
    :goto_18
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 634
    .line 635
    .line 636
    move-result-wide v40

    .line 637
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 638
    .line 639
    .line 640
    move-result-wide v44

    .line 641
    const/16 v43, 0x14

    .line 642
    .line 643
    invoke-direct/range {v39 .. v45}, Lg8/a;-><init>(JIIJ)V

    .line 644
    .line 645
    .line 646
    new-instance v40, Lg8/a;

    .line 647
    .line 648
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 649
    .line 650
    .line 651
    move-result-wide v41

    .line 652
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 653
    .line 654
    .line 655
    move-result-wide v45

    .line 656
    const/16 v44, 0x14

    .line 657
    .line 658
    const v43, 0x7f09000f

    .line 659
    .line 660
    .line 661
    invoke-direct/range {v40 .. v46}, Lg8/a;-><init>(JIIJ)V

    .line 662
    .line 663
    .line 664
    new-instance v41, Lg8/a;

    .line 665
    .line 666
    if-eqz v0, :cond_19

    .line 667
    .line 668
    move/from16 v44, v9

    .line 669
    .line 670
    goto :goto_19

    .line 671
    :cond_19
    move/from16 v44, v8

    .line 672
    .line 673
    :goto_19
    const/16 v16, 0xd

    .line 674
    .line 675
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 676
    .line 677
    .line 678
    move-result-wide v42

    .line 679
    invoke-static {v2}, LO1/q;->k(I)J

    .line 680
    .line 681
    .line 682
    move-result-wide v46

    .line 683
    const/16 v45, 0x14

    .line 684
    .line 685
    invoke-direct/range {v41 .. v47}, Lg8/a;-><init>(JIIJ)V

    .line 686
    .line 687
    .line 688
    new-instance v42, Lg8/a;

    .line 689
    .line 690
    if-eqz v0, :cond_1a

    .line 691
    .line 692
    move/from16 v45, v9

    .line 693
    .line 694
    goto :goto_1a

    .line 695
    :cond_1a
    move/from16 v45, v8

    .line 696
    .line 697
    :goto_1a
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 698
    .line 699
    .line 700
    move-result-wide v43

    .line 701
    invoke-static/range {v22 .. v22}, LO1/q;->k(I)J

    .line 702
    .line 703
    .line 704
    move-result-wide v47

    .line 705
    const/16 v46, 0x14

    .line 706
    .line 707
    invoke-direct/range {v42 .. v48}, Lg8/a;-><init>(JIIJ)V

    .line 708
    .line 709
    .line 710
    new-instance v17, Lg8/a;

    .line 711
    .line 712
    if-eqz v0, :cond_1b

    .line 713
    .line 714
    move/from16 v20, v4

    .line 715
    .line 716
    goto :goto_1b

    .line 717
    :cond_1b
    move/from16 v20, v9

    .line 718
    .line 719
    :goto_1b
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 720
    .line 721
    .line 722
    move-result-wide v18

    .line 723
    invoke-static {v2}, LO1/q;->k(I)J

    .line 724
    .line 725
    .line 726
    move-result-wide v22

    .line 727
    const/16 v21, 0x14

    .line 728
    .line 729
    invoke-direct/range {v17 .. v23}, Lg8/a;-><init>(JIIJ)V

    .line 730
    .line 731
    .line 732
    new-instance v43, Lg8/a;

    .line 733
    .line 734
    if-eqz v0, :cond_1c

    .line 735
    .line 736
    move/from16 v46, v9

    .line 737
    .line 738
    goto :goto_1c

    .line 739
    :cond_1c
    move/from16 v46, v8

    .line 740
    .line 741
    :goto_1c
    const/16 v18, 0xc

    .line 742
    .line 743
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 744
    .line 745
    .line 746
    move-result-wide v44

    .line 747
    invoke-static {v7}, LO1/q;->k(I)J

    .line 748
    .line 749
    .line 750
    move-result-wide v48

    .line 751
    const/16 v47, 0x14

    .line 752
    .line 753
    invoke-direct/range {v43 .. v49}, Lg8/a;-><init>(JIIJ)V

    .line 754
    .line 755
    .line 756
    new-instance v44, Lg8/a;

    .line 757
    .line 758
    if-eqz v0, :cond_1d

    .line 759
    .line 760
    move/from16 v47, v4

    .line 761
    .line 762
    goto :goto_1d

    .line 763
    :cond_1d
    move/from16 v47, v9

    .line 764
    .line 765
    :goto_1d
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 766
    .line 767
    .line 768
    move-result-wide v45

    .line 769
    invoke-static {v7}, LO1/q;->k(I)J

    .line 770
    .line 771
    .line 772
    move-result-wide v49

    .line 773
    const/16 v48, 0x14

    .line 774
    .line 775
    invoke-direct/range {v44 .. v50}, Lg8/a;-><init>(JIIJ)V

    .line 776
    .line 777
    .line 778
    new-instance v45, Lg8/a;

    .line 779
    .line 780
    if-eqz v0, :cond_1e

    .line 781
    .line 782
    move/from16 v48, v9

    .line 783
    .line 784
    goto :goto_1e

    .line 785
    :cond_1e
    move/from16 v48, v8

    .line 786
    .line 787
    :goto_1e
    const/16 v19, 0xb

    .line 788
    .line 789
    invoke-static/range {v19 .. v19}, LO1/q;->k(I)J

    .line 790
    .line 791
    .line 792
    move-result-wide v46

    .line 793
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 794
    .line 795
    .line 796
    move-result-wide v50

    .line 797
    const/16 v49, 0x14

    .line 798
    .line 799
    invoke-direct/range {v45 .. v51}, Lg8/a;-><init>(JIIJ)V

    .line 800
    .line 801
    .line 802
    new-instance v46, Lg8/a;

    .line 803
    .line 804
    if-eqz v0, :cond_1f

    .line 805
    .line 806
    move/from16 v49, v4

    .line 807
    .line 808
    goto :goto_1f

    .line 809
    :cond_1f
    move/from16 v49, v9

    .line 810
    .line 811
    :goto_1f
    invoke-static/range {v19 .. v19}, LO1/q;->k(I)J

    .line 812
    .line 813
    .line 814
    move-result-wide v47

    .line 815
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 816
    .line 817
    .line 818
    move-result-wide v51

    .line 819
    const/16 v50, 0x14

    .line 820
    .line 821
    invoke-direct/range {v46 .. v52}, Lg8/a;-><init>(JIIJ)V

    .line 822
    .line 823
    .line 824
    if-eqz v0, :cond_20

    .line 825
    .line 826
    const v19, 0x7f09004d

    .line 827
    .line 828
    .line 829
    :goto_20
    move/from16 v50, v19

    .line 830
    .line 831
    goto :goto_21

    .line 832
    :cond_20
    const v19, 0x7f09003d

    .line 833
    .line 834
    .line 835
    goto :goto_20

    .line 836
    :goto_21
    const/16 v19, 0xe

    .line 837
    .line 838
    invoke-static/range {v19 .. v19}, LO1/q;->k(I)J

    .line 839
    .line 840
    .line 841
    move-result-wide v48

    .line 842
    invoke-static {v10}, LO1/q;->k(I)J

    .line 843
    .line 844
    .line 845
    move-result-wide v52

    .line 846
    new-instance v47, Lg8/a;

    .line 847
    .line 848
    const/16 v51, 0x10

    .line 849
    .line 850
    invoke-direct/range {v47 .. v53}, Lg8/a;-><init>(JIIJ)V

    .line 851
    .line 852
    .line 853
    new-instance v48, Lg8/a;

    .line 854
    .line 855
    if-eqz v0, :cond_21

    .line 856
    .line 857
    move/from16 v51, v9

    .line 858
    .line 859
    goto :goto_22

    .line 860
    :cond_21
    move/from16 v51, v8

    .line 861
    .line 862
    :goto_22
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 863
    .line 864
    .line 865
    move-result-wide v49

    .line 866
    invoke-static {v7}, LO1/q;->k(I)J

    .line 867
    .line 868
    .line 869
    move-result-wide v53

    .line 870
    const/16 v52, 0x14

    .line 871
    .line 872
    invoke-direct/range {v48 .. v54}, Lg8/a;-><init>(JIIJ)V

    .line 873
    .line 874
    .line 875
    new-instance v49, Lg8/a;

    .line 876
    .line 877
    if-eqz v0, :cond_22

    .line 878
    .line 879
    move/from16 v52, v9

    .line 880
    .line 881
    goto :goto_23

    .line 882
    :cond_22
    move/from16 v52, v5

    .line 883
    .line 884
    :goto_23
    invoke-static {v2}, LO1/q;->k(I)J

    .line 885
    .line 886
    .line 887
    move-result-wide v50

    .line 888
    const/16 v7, 0x17

    .line 889
    .line 890
    invoke-static {v7}, LO1/q;->k(I)J

    .line 891
    .line 892
    .line 893
    move-result-wide v54

    .line 894
    const/16 v53, 0x14

    .line 895
    .line 896
    invoke-direct/range {v49 .. v55}, Lg8/a;-><init>(JIIJ)V

    .line 897
    .line 898
    .line 899
    new-instance v50, Lg8/a;

    .line 900
    .line 901
    if-eqz v0, :cond_23

    .line 902
    .line 903
    move/from16 v53, v9

    .line 904
    .line 905
    goto :goto_24

    .line 906
    :cond_23
    move/from16 v53, v4

    .line 907
    .line 908
    :goto_24
    const/16 v7, 0x1a

    .line 909
    .line 910
    invoke-static {v7}, LO1/q;->k(I)J

    .line 911
    .line 912
    .line 913
    move-result-wide v51

    .line 914
    const/16 v7, 0x20

    .line 915
    .line 916
    invoke-static {v7}, LO1/q;->k(I)J

    .line 917
    .line 918
    .line 919
    move-result-wide v55

    .line 920
    const/16 v54, 0x14

    .line 921
    .line 922
    invoke-direct/range {v50 .. v56}, Lg8/a;-><init>(JIIJ)V

    .line 923
    .line 924
    .line 925
    new-instance v51, Lg8/a;

    .line 926
    .line 927
    const/16 v7, 0x2e

    .line 928
    .line 929
    invoke-static {v7}, LO1/q;->k(I)J

    .line 930
    .line 931
    .line 932
    move-result-wide v52

    .line 933
    const v54, 0x7f09000f

    .line 934
    .line 935
    .line 936
    const-wide/16 v56, 0x0

    .line 937
    .line 938
    const/16 v55, 0x1c

    .line 939
    .line 940
    invoke-direct/range {v51 .. v57}, Lg8/a;-><init>(JIIJ)V

    .line 941
    .line 942
    .line 943
    new-instance v52, Lg8/a;

    .line 944
    .line 945
    if-eqz v0, :cond_24

    .line 946
    .line 947
    move/from16 v55, v9

    .line 948
    .line 949
    goto :goto_25

    .line 950
    :cond_24
    move/from16 v55, v5

    .line 951
    .line 952
    :goto_25
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 953
    .line 954
    .line 955
    move-result-wide v53

    .line 956
    invoke-static {v2}, LO1/q;->k(I)J

    .line 957
    .line 958
    .line 959
    move-result-wide v57

    .line 960
    const/16 v56, 0x14

    .line 961
    .line 962
    invoke-direct/range {v52 .. v58}, Lg8/a;-><init>(JIIJ)V

    .line 963
    .line 964
    .line 965
    new-instance v53, Lg8/a;

    .line 966
    .line 967
    if-eqz v0, :cond_25

    .line 968
    .line 969
    move/from16 v56, v4

    .line 970
    .line 971
    goto :goto_26

    .line 972
    :cond_25
    move/from16 v56, v9

    .line 973
    .line 974
    :goto_26
    invoke-static/range {v19 .. v19}, LO1/q;->k(I)J

    .line 975
    .line 976
    .line 977
    move-result-wide v54

    .line 978
    const/16 v0, 0x13

    .line 979
    .line 980
    invoke-static {v0}, LO1/q;->k(I)J

    .line 981
    .line 982
    .line 983
    move-result-wide v58

    .line 984
    const/16 v57, 0x14

    .line 985
    .line 986
    invoke-direct/range {v53 .. v59}, Lg8/a;-><init>(JIIJ)V

    .line 987
    .line 988
    .line 989
    move-object v2, v1

    .line 990
    new-instance v1, Lbc/g;

    .line 991
    .line 992
    move-object v4, v11

    .line 993
    move-object v5, v12

    .line 994
    move-object v7, v13

    .line 995
    move-object v8, v14

    .line 996
    move-object v9, v15

    .line 997
    move-object/from16 v10, v24

    .line 998
    .line 999
    move-object/from16 v11, v25

    .line 1000
    .line 1001
    move-object/from16 v12, v26

    .line 1002
    .line 1003
    move-object/from16 v13, v27

    .line 1004
    .line 1005
    move-object/from16 v14, v28

    .line 1006
    .line 1007
    move-object/from16 v15, v29

    .line 1008
    .line 1009
    move-object/from16 v16, v30

    .line 1010
    .line 1011
    move-object/from16 v18, v32

    .line 1012
    .line 1013
    move-object/from16 v19, v33

    .line 1014
    .line 1015
    move-object/from16 v20, v34

    .line 1016
    .line 1017
    move-object/from16 v21, v35

    .line 1018
    .line 1019
    move-object/from16 v22, v36

    .line 1020
    .line 1021
    move-object/from16 v23, v37

    .line 1022
    .line 1023
    move-object/from16 v24, v39

    .line 1024
    .line 1025
    move-object/from16 v25, v40

    .line 1026
    .line 1027
    move-object/from16 v26, v41

    .line 1028
    .line 1029
    move-object/from16 v39, v42

    .line 1030
    .line 1031
    move-object/from16 v28, v43

    .line 1032
    .line 1033
    move-object/from16 v29, v44

    .line 1034
    .line 1035
    move-object/from16 v32, v46

    .line 1036
    .line 1037
    move-object/from16 v33, v47

    .line 1038
    .line 1039
    move-object/from16 v30, v48

    .line 1040
    .line 1041
    move-object/from16 v34, v49

    .line 1042
    .line 1043
    move-object/from16 v35, v50

    .line 1044
    .line 1045
    move-object/from16 v36, v51

    .line 1046
    .line 1047
    move-object/from16 v37, v52

    .line 1048
    .line 1049
    move-object/from16 v40, v53

    .line 1050
    .line 1051
    move-object/from16 v27, v17

    .line 1052
    .line 1053
    move-object/from16 v17, v31

    .line 1054
    .line 1055
    move-object/from16 v31, v45

    .line 1056
    .line 1057
    invoke-direct/range {v1 .. v40}, Lbc/g;-><init>(Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;Lg8/a;)V

    .line 1058
    .line 1059
    .line 1060
    return-object v1

    .line 1061
    :pswitch_6
    move-object/from16 v0, p1

    .line 1062
    .line 1063
    check-cast v0, Lw1/L;

    .line 1064
    .line 1065
    sget-object v1, Lw1/D;->A:Lw1/K;

    .line 1066
    .line 1067
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1068
    .line 1069
    invoke-interface {v0, v1, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 1070
    .line 1071
    .line 1072
    return-object v2

    .line 1073
    :pswitch_7
    move-object/from16 v0, p1

    .line 1074
    .line 1075
    check-cast v0, Lkotlin/Pair;

    .line 1076
    .line 1077
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v0

    .line 1081
    check-cast v0, LNj/r0;

    .line 1082
    .line 1083
    invoke-interface {v0}, LNj/r0;->z()Z

    .line 1084
    .line 1085
    .line 1086
    move-result v0

    .line 1087
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    return-object v0

    .line 1092
    :pswitch_8
    move-object/from16 v0, p1

    .line 1093
    .line 1094
    check-cast v0, LV0/M;

    .line 1095
    .line 1096
    const-string v1, "$this$graphicsLayer"

    .line 1097
    .line 1098
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1099
    .line 1100
    .line 1101
    const/4 v1, 0x1

    .line 1102
    invoke-interface {v0, v1}, LV0/M;->P(I)V

    .line 1103
    .line 1104
    .line 1105
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1106
    .line 1107
    return-object v0

    .line 1108
    nop

    .line 1109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
