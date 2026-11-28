.class public final LSb/c4;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/c4$b;
    }
.end annotation


# direct methods
.method public static final a(Lz0/n;I)V
    .locals 18

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    const v3, 0x56b104fa

    .line 6
    .line 7
    .line 8
    move-object/from16 v4, p0

    .line 9
    .line 10
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v8

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_b

    .line 27
    .line 28
    :cond_1
    :goto_0
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_1d

    .line 33
    .line 34
    instance-of v4, v3, Landroidx/lifecycle/q;

    .line 35
    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    move-object v4, v3

    .line 39
    check-cast v4, Landroidx/lifecycle/q;

    .line 40
    .line 41
    invoke-interface {v4}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    sget-object v4, Ls3/a$a;->b:Ls3/a$a;

    .line 47
    .line 48
    :goto_1
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 49
    .line 50
    const-class v6, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-static {v5, v3, v4, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 61
    .line 62
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getShouldShowAuthenticationDialog()LQj/x0;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v4, v8}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getShouldShowStandardDialog()LQj/x0;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-static {v4, v8}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getShouldShowCommerceWebView()LQj/x0;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-static {v4, v8}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 86
    .line 87
    .line 88
    move-result-object v13

    .line 89
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getShouldShowAMSAuthWithType()LQj/x0;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-static {v4, v8}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    check-cast v5, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 112
    .line 113
    const v7, -0x1da333e8

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v8, v5}, Lz0/q;->c(Z)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    invoke-virtual {v8, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    or-int/2addr v5, v6

    .line 128
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 133
    .line 134
    if-nez v5, :cond_3

    .line 135
    .line 136
    if-ne v6, v14, :cond_4

    .line 137
    .line 138
    :cond_3
    sget-object v5, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 139
    .line 140
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 144
    .line 145
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_4
    check-cast v6, Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    const/4 v5, 0x0

    .line 155
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    check-cast v6, Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    check-cast v6, Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    check-cast v6, Ljava/lang/Boolean;

    .line 181
    .line 182
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    check-cast v6, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 190
    .line 191
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    check-cast v6, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 199
    .line 200
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    const v6, -0x1da2e49d

    .line 204
    .line 205
    .line 206
    invoke-virtual {v8, v6}, Lz0/q;->P(I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    if-ne v6, v14, :cond_5

    .line 214
    .line 215
    new-instance v6, LNj/B;

    .line 216
    .line 217
    invoke-direct {v6, v1}, LNj/B;-><init>(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    check-cast v6, Loi/l;

    .line 224
    .line 225
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    check-cast v4, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 233
    .line 234
    const v7, -0x1da2650d

    .line 235
    .line 236
    .line 237
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 238
    .line 239
    .line 240
    const/4 v7, 0x0

    .line 241
    if-nez v4, :cond_6

    .line 242
    .line 243
    move v1, v5

    .line 244
    goto :goto_6

    .line 245
    :cond_6
    const v9, -0x1da2601c

    .line 246
    .line 247
    .line 248
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 249
    .line 250
    .line 251
    if-eqz v15, :cond_c

    .line 252
    .line 253
    sget-object v9, LSb/c4$b;->a:[I

    .line 254
    .line 255
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    aget v4, v9, v4

    .line 260
    .line 261
    if-eq v4, v1, :cond_8

    .line 262
    .line 263
    if-eq v4, v2, :cond_7

    .line 264
    .line 265
    sget-object v1, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->Interactive:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 266
    .line 267
    :goto_2
    move-object v4, v1

    .line 268
    goto :goto_3

    .line 269
    :cond_7
    sget-object v1, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->SilentPreferred:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 270
    .line 271
    goto :goto_2

    .line 272
    :cond_8
    sget-object v1, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->Silent:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 273
    .line 274
    goto :goto_2

    .line 275
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    if-eqz v1, :cond_9

    .line 280
    .line 281
    iget-object v1, v1, Lg7/a;->d:Landroid/os/Bundle;

    .line 282
    .line 283
    goto :goto_4

    .line 284
    :cond_9
    move-object v1, v7

    .line 285
    :goto_4
    const v9, 0x19d07b21

    .line 286
    .line 287
    .line 288
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v9

    .line 295
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v10

    .line 299
    if-nez v9, :cond_a

    .line 300
    .line 301
    if-ne v10, v14, :cond_b

    .line 302
    .line 303
    :cond_a
    new-instance v10, LF7/o;

    .line 304
    .line 305
    invoke-direct {v10, v3, v2}, LF7/o;-><init>(Ljava/lang/Object;I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v8, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    :cond_b
    check-cast v10, Loi/a;

    .line 312
    .line 313
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    const/16 v9, 0x180

    .line 317
    .line 318
    move-object/from16 v16, v7

    .line 319
    .line 320
    move-object v7, v10

    .line 321
    const/4 v10, 0x0

    .line 322
    move/from16 v17, v5

    .line 323
    .line 324
    move-object v5, v1

    .line 325
    move/from16 v1, v17

    .line 326
    .line 327
    invoke-static/range {v4 .. v10}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;->AuthenticationDialogAms(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V

    .line 328
    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_c
    move v1, v5

    .line 332
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->hideAMSAuthWithType()V

    .line 333
    .line 334
    .line 335
    :goto_5
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 336
    .line 337
    .line 338
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 339
    .line 340
    :goto_6
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 341
    .line 342
    .line 343
    const v4, -0x1da1f16e

    .line 344
    .line 345
    .line 346
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    check-cast v4, Ljava/lang/Boolean;

    .line 354
    .line 355
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    if-eqz v4, :cond_10

    .line 360
    .line 361
    if-eqz v15, :cond_10

    .line 362
    .line 363
    sget-object v4, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->Interactive:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 364
    .line 365
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    if-eqz v5, :cond_d

    .line 370
    .line 371
    iget-object v7, v5, Lg7/a;->d:Landroid/os/Bundle;

    .line 372
    .line 373
    move-object v5, v7

    .line 374
    goto :goto_7

    .line 375
    :cond_d
    const/4 v5, 0x0

    .line 376
    :goto_7
    const v7, -0x1da1c461

    .line 377
    .line 378
    .line 379
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v7

    .line 386
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v9

    .line 390
    if-nez v7, :cond_e

    .line 391
    .line 392
    if-ne v9, v14, :cond_f

    .line 393
    .line 394
    :cond_e
    new-instance v9, LF7/p;

    .line 395
    .line 396
    invoke-direct {v9, v3, v2}, LF7/p;-><init>(Ljava/lang/Object;I)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    :cond_f
    move-object v7, v9

    .line 403
    check-cast v7, Loi/a;

    .line 404
    .line 405
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 406
    .line 407
    .line 408
    const/16 v9, 0x186

    .line 409
    .line 410
    const/4 v10, 0x0

    .line 411
    invoke-static/range {v4 .. v10}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;->AuthenticationDialogAms(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V

    .line 412
    .line 413
    .line 414
    :cond_10
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    const v4, -0x1da1a85c

    .line 418
    .line 419
    .line 420
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 421
    .line 422
    .line 423
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    check-cast v4, Ljava/lang/Boolean;

    .line 428
    .line 429
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 430
    .line 431
    .line 432
    move-result v4

    .line 433
    if-eqz v4, :cond_18

    .line 434
    .line 435
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 436
    .line 437
    .line 438
    move-result-object v4

    .line 439
    const-string v5, ""

    .line 440
    .line 441
    if-eqz v4, :cond_11

    .line 442
    .line 443
    iget-object v4, v4, Lg7/a;->a:Lyb/c;

    .line 444
    .line 445
    if-eqz v4, :cond_11

    .line 446
    .line 447
    iget-object v4, v4, Lyb/c;->f:Ljava/lang/String;

    .line 448
    .line 449
    if-nez v4, :cond_12

    .line 450
    .line 451
    :cond_11
    move-object v4, v5

    .line 452
    :cond_12
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    if-eqz v6, :cond_14

    .line 457
    .line 458
    iget-object v6, v6, Lg7/a;->a:Lyb/c;

    .line 459
    .line 460
    if-eqz v6, :cond_14

    .line 461
    .line 462
    iget-object v6, v6, Lyb/c;->e:Ljava/lang/String;

    .line 463
    .line 464
    if-nez v6, :cond_13

    .line 465
    .line 466
    move-object v7, v5

    .line 467
    goto :goto_8

    .line 468
    :cond_13
    move-object v7, v6

    .line 469
    :goto_8
    move-object v5, v7

    .line 470
    goto :goto_9

    .line 471
    :cond_14
    const/4 v5, 0x0

    .line 472
    :goto_9
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    if-eqz v6, :cond_15

    .line 477
    .line 478
    iget-object v6, v6, Lg7/a;->a:Lyb/c;

    .line 479
    .line 480
    if-eqz v6, :cond_15

    .line 481
    .line 482
    iget-object v7, v6, Lyb/c;->b:Ljava/util/ArrayList;

    .line 483
    .line 484
    move-object v6, v7

    .line 485
    goto :goto_a

    .line 486
    :cond_15
    const/4 v6, 0x0

    .line 487
    :goto_a
    const v7, -0x1da17b04

    .line 488
    .line 489
    .line 490
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result v7

    .line 497
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v9

    .line 501
    if-nez v7, :cond_16

    .line 502
    .line 503
    if-ne v9, v14, :cond_17

    .line 504
    .line 505
    :cond_16
    new-instance v9, LF7/r;

    .line 506
    .line 507
    invoke-direct {v9, v3, v2}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    :cond_17
    move-object v7, v9

    .line 514
    check-cast v7, Loi/l;

    .line 515
    .line 516
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 517
    .line 518
    .line 519
    const/4 v9, 0x0

    .line 520
    invoke-static/range {v4 .. v9}, LGj/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Loi/l;Lz0/n;I)V

    .line 521
    .line 522
    .line 523
    :cond_18
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 524
    .line 525
    .line 526
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    check-cast v2, Ljava/lang/Boolean;

    .line 531
    .line 532
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 533
    .line 534
    .line 535
    move-result v2

    .line 536
    if-eqz v2, :cond_1b

    .line 537
    .line 538
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 539
    .line 540
    const v4, -0x1da15244

    .line 541
    .line 542
    .line 543
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    move-result v4

    .line 550
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v5

    .line 554
    if-nez v4, :cond_19

    .line 555
    .line 556
    if-ne v5, v14, :cond_1a

    .line 557
    .line 558
    :cond_19
    new-instance v5, LSb/c4$a;

    .line 559
    .line 560
    const/4 v4, 0x0

    .line 561
    invoke-direct {v5, v3, v4}, LSb/c4$a;-><init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 565
    .line 566
    .line 567
    :cond_1a
    check-cast v5, Loi/p;

    .line 568
    .line 569
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 570
    .line 571
    .line 572
    invoke-static {v2, v5, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 573
    .line 574
    .line 575
    :cond_1b
    :goto_b
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    if-eqz v1, :cond_1c

    .line 580
    .line 581
    new-instance v2, LSb/b4;

    .line 582
    .line 583
    invoke-direct {v2, v0}, LSb/b4;-><init>(I)V

    .line 584
    .line 585
    .line 586
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 587
    .line 588
    :cond_1c
    return-void

    .line 589
    :cond_1d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 590
    .line 591
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 592
    .line 593
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    throw v0
.end method
