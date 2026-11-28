.class public final synthetic LI/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/Q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    iget v5, v0, LI/Q;->a:I

    .line 8
    .line 9
    packed-switch v5, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget v1, Lcom/apple/android/music/radio3/RadioFragment;->c:I

    .line 13
    .line 14
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/music/radio3/RadioFragment;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/radio3/RadioFragment;->t1()Lcom/apple/android/music/radio3/RadioViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/radio3/RadioViewModel;->reload()V

    .line 23
    .line 24
    .line 25
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object v0

    .line 28
    :pswitch_0
    sget v1, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 29
    .line 30
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 33
    .line 34
    invoke-static {v0, v3}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object v0

    .line 40
    :pswitch_1
    sget-object v1, Lp1/o0;->t:Lz0/E1;

    .line 41
    .line 42
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Ll0/b1;

    .line 45
    .line 46
    invoke-static {v0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lp1/r1;

    .line 51
    .line 52
    iput-object v1, v0, Ll0/b1;->g0:Lp1/r1;

    .line 53
    .line 54
    iget-object v1, v0, Ll0/b1;->U:Lm0/q;

    .line 55
    .line 56
    invoke-virtual {v0}, Ll0/b1;->w2()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    iput-boolean v4, v1, Lm0/q;->d:Z

    .line 61
    .line 62
    invoke-virtual {v0}, Ll0/b1;->w2()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_0

    .line 67
    .line 68
    iget-object v1, v0, Ll0/b1;->h0:LNj/J0;

    .line 69
    .line 70
    if-nez v1, :cond_0

    .line 71
    .line 72
    invoke-virtual {v0}, LO0/i$c;->f2()LNj/G;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v4, Ll0/d1;

    .line 77
    .line 78
    invoke-direct {v4, v0, v3}, Ll0/d1;-><init>(Ll0/b1;Lkotlin/coroutines/Continuation;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v1, v3, v3, v4, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iput-object v1, v0, Ll0/b1;->h0:LNj/J0;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    invoke-virtual {v0}, Ll0/b1;->w2()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_2

    .line 93
    .line 94
    iget-object v1, v0, Ll0/b1;->h0:LNj/J0;

    .line 95
    .line 96
    if-eqz v1, :cond_1

    .line 97
    .line 98
    invoke-virtual {v1, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    iput-object v3, v0, Ll0/b1;->h0:LNj/J0;

    .line 102
    .line 103
    :cond_2
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object v0

    .line 106
    :pswitch_2
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, LU/L;

    .line 109
    .line 110
    invoke-virtual {v0}, LU/L;->h()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    const/4 v2, 0x0

    .line 115
    if-lez v1, :cond_3

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    invoke-virtual {v0}, LU/L;->i()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    int-to-float v0, v0

    .line 123
    sget v1, Lk8/A0;->a:F

    .line 124
    .line 125
    const/high16 v1, 0x42f00000    # 120.0f

    .line 126
    .line 127
    div-float/2addr v0, v1

    .line 128
    const/high16 v1, 0x3f800000    # 1.0f

    .line 129
    .line 130
    sub-float v0, v1, v0

    .line 131
    .line 132
    invoke-static {v0, v2, v1}, Lui/j;->g(FFF)F

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    :goto_1
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    return-object v0

    .line 141
    :pswitch_3
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v0, Lh0/o;

    .line 144
    .line 145
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 146
    .line 147
    if-eqz v1, :cond_4

    .line 148
    .line 149
    invoke-static {v0}, Lh0/j;->a(Lo1/j;)Le0/c;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    goto :goto_2

    .line 154
    :cond_4
    sget-object v0, Le0/c;->b:Le0/c;

    .line 155
    .line 156
    :goto_2
    return-object v0

    .line 157
    :pswitch_4
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v0, Lg8/a;

    .line 160
    .line 161
    iget-wide v0, v0, Lg8/a;->b:J

    .line 162
    .line 163
    invoke-static {v0, v1}, LO1/p;->c(J)F

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    return-object v0

    .line 176
    :pswitch_5
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 179
    .line 180
    iget-object v0, v0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->f:LSb/s1;

    .line 181
    .line 182
    if-eqz v0, :cond_5

    .line 183
    .line 184
    invoke-static {v0, v3, v2}, LSb/m1;->a(LSb/m1;Ljava/lang/String;I)V

    .line 185
    .line 186
    .line 187
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object v0

    .line 190
    :pswitch_6
    sget v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 191
    .line 192
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v0, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->setSignOutDialogOpen(Z)V

    .line 201
    .line 202
    .line 203
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object v0

    .line 206
    :pswitch_7
    sget v1, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 207
    .line 208
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v0, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 211
    .line 212
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/CuratorLabelFragment;->t1()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    new-instance v1, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    const-string v2, "Unknown PageType for contentType: "

    .line 223
    .line 224
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    return-object v0

    .line 235
    :pswitch_8
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v0, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 238
    .line 239
    invoke-static {v0}, Lcom/apple/android/music/mli/MLIViewModel;->e(Lcom/apple/android/music/mli/MLIViewModel$a;)Lkotlin/Unit;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    return-object v0

    .line 244
    :pswitch_9
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v0, Lb0/T1;

    .line 247
    .line 248
    if-eqz v0, :cond_6

    .line 249
    .line 250
    new-instance v1, LK/k1;

    .line 251
    .line 252
    invoke-direct {v1, v0, v4}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1}, LK/k1;->invoke()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    check-cast v0, Ljava/lang/Boolean;

    .line 260
    .line 261
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    :cond_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    return-object v0

    .line 270
    :pswitch_a
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v0, Loi/a;

    .line 273
    .line 274
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->g(Loi/a;)Lkotlin/Unit;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    return-object v0

    .line 279
    :pswitch_b
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 280
    .line 281
    move-object v3, v0

    .line 282
    check-cast v3, LM0/t;

    .line 283
    .line 284
    :goto_3
    iget-object v5, v3, LM0/t;->g:Ljava/lang/Object;

    .line 285
    .line 286
    monitor-enter v5

    .line 287
    :try_start_0
    iget-boolean v0, v3, LM0/t;->c:Z

    .line 288
    .line 289
    if-nez v0, :cond_d

    .line 290
    .line 291
    iput-boolean v4, v3, LM0/t;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 292
    .line 293
    :try_start_1
    iget-object v0, v3, LM0/t;->f:LB0/c;

    .line 294
    .line 295
    iget-object v6, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 296
    .line 297
    iget v0, v0, LB0/c;->c:I

    .line 298
    .line 299
    move v7, v1

    .line 300
    :goto_4
    if-ge v7, v0, :cond_c

    .line 301
    .line 302
    aget-object v8, v6, v7

    .line 303
    .line 304
    check-cast v8, LM0/t$a;

    .line 305
    .line 306
    iget-object v9, v8, LM0/t$a;->g:LF/L;

    .line 307
    .line 308
    iget-object v10, v9, LF/X;->b:[Ljava/lang/Object;

    .line 309
    .line 310
    iget-object v11, v9, LF/X;->a:[J

    .line 311
    .line 312
    array-length v12, v11

    .line 313
    add-int/lit8 v12, v12, -0x2

    .line 314
    .line 315
    if-ltz v12, :cond_a

    .line 316
    .line 317
    move v13, v1

    .line 318
    :goto_5
    aget-wide v14, v11, v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 319
    .line 320
    move/from16 v16, v4

    .line 321
    .line 322
    move-object/from16 p0, v5

    .line 323
    .line 324
    not-long v4, v14

    .line 325
    const/16 v17, 0x7

    .line 326
    .line 327
    shl-long v4, v4, v17

    .line 328
    .line 329
    and-long/2addr v4, v14

    .line 330
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    and-long v4, v4, v17

    .line 336
    .line 337
    cmp-long v4, v4, v17

    .line 338
    .line 339
    if-eqz v4, :cond_9

    .line 340
    .line 341
    sub-int v4, v13, v12

    .line 342
    .line 343
    not-int v4, v4

    .line 344
    ushr-int/lit8 v4, v4, 0x1f

    .line 345
    .line 346
    const/16 v5, 0x8

    .line 347
    .line 348
    rsub-int/lit8 v4, v4, 0x8

    .line 349
    .line 350
    move/from16 v17, v2

    .line 351
    .line 352
    move v2, v1

    .line 353
    :goto_6
    if-ge v2, v4, :cond_8

    .line 354
    .line 355
    const-wide/16 v18, 0xff

    .line 356
    .line 357
    and-long v18, v14, v18

    .line 358
    .line 359
    const-wide/16 v20, 0x80

    .line 360
    .line 361
    cmp-long v18, v18, v20

    .line 362
    .line 363
    if-gez v18, :cond_7

    .line 364
    .line 365
    shl-int/lit8 v18, v13, 0x3

    .line 366
    .line 367
    add-int v18, v18, v2

    .line 368
    .line 369
    :try_start_2
    aget-object v1, v10, v18

    .line 370
    .line 371
    move/from16 v18, v5

    .line 372
    .line 373
    iget-object v5, v8, LM0/t$a;->a:Loi/l;

    .line 374
    .line 375
    invoke-interface {v5, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    goto :goto_7

    .line 379
    :cond_7
    move/from16 v18, v5

    .line 380
    .line 381
    :goto_7
    shr-long v14, v14, v18

    .line 382
    .line 383
    add-int/lit8 v2, v2, 0x1

    .line 384
    .line 385
    move/from16 v5, v18

    .line 386
    .line 387
    const/4 v1, 0x0

    .line 388
    goto :goto_6

    .line 389
    :cond_8
    move v1, v5

    .line 390
    if-ne v4, v1, :cond_b

    .line 391
    .line 392
    goto :goto_8

    .line 393
    :cond_9
    move/from16 v17, v2

    .line 394
    .line 395
    :goto_8
    if-eq v13, v12, :cond_b

    .line 396
    .line 397
    add-int/lit8 v13, v13, 0x1

    .line 398
    .line 399
    const/4 v1, 0x0

    .line 400
    move-object/from16 v5, p0

    .line 401
    .line 402
    move/from16 v4, v16

    .line 403
    .line 404
    move/from16 v2, v17

    .line 405
    .line 406
    goto :goto_5

    .line 407
    :cond_a
    move/from16 v17, v2

    .line 408
    .line 409
    move/from16 v16, v4

    .line 410
    .line 411
    move-object/from16 p0, v5

    .line 412
    .line 413
    :cond_b
    invoke-virtual {v9}, LF/L;->e()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 414
    .line 415
    .line 416
    add-int/lit8 v7, v7, 0x1

    .line 417
    .line 418
    const/4 v1, 0x0

    .line 419
    move-object/from16 v5, p0

    .line 420
    .line 421
    move/from16 v4, v16

    .line 422
    .line 423
    move/from16 v2, v17

    .line 424
    .line 425
    goto :goto_4

    .line 426
    :catchall_0
    move-exception v0

    .line 427
    :goto_9
    const/4 v1, 0x0

    .line 428
    goto :goto_a

    .line 429
    :catchall_1
    move-exception v0

    .line 430
    move-object/from16 p0, v5

    .line 431
    .line 432
    goto :goto_9

    .line 433
    :cond_c
    move/from16 v17, v2

    .line 434
    .line 435
    move/from16 v16, v4

    .line 436
    .line 437
    move-object/from16 p0, v5

    .line 438
    .line 439
    :try_start_3
    iput-boolean v1, v3, LM0/t;->c:Z

    .line 440
    .line 441
    const/4 v1, 0x0

    .line 442
    goto :goto_b

    .line 443
    :catchall_2
    move-exception v0

    .line 444
    goto :goto_c

    .line 445
    :goto_a
    iput-boolean v1, v3, LM0/t;->c:Z

    .line 446
    .line 447
    throw v0

    .line 448
    :catchall_3
    move-exception v0

    .line 449
    move-object/from16 p0, v5

    .line 450
    .line 451
    goto :goto_c

    .line 452
    :cond_d
    move/from16 v17, v2

    .line 453
    .line 454
    move/from16 v16, v4

    .line 455
    .line 456
    move-object/from16 p0, v5

    .line 457
    .line 458
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 459
    .line 460
    monitor-exit p0

    .line 461
    invoke-virtual {v3}, LM0/t;->b()Z

    .line 462
    .line 463
    .line 464
    move-result v0

    .line 465
    if-nez v0, :cond_e

    .line 466
    .line 467
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 468
    .line 469
    return-object v0

    .line 470
    :cond_e
    move/from16 v4, v16

    .line 471
    .line 472
    move/from16 v2, v17

    .line 473
    .line 474
    goto/16 :goto_3

    .line 475
    .line 476
    :goto_c
    monitor-exit p0

    .line 477
    throw v0

    .line 478
    :pswitch_c
    iget-object v0, v0, LI/Q;->b:Ljava/lang/Object;

    .line 479
    .line 480
    check-cast v0, LNj/G;

    .line 481
    .line 482
    invoke-interface {v0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    invoke-static {v0}, LI/v0;->h(Lei/e;)F

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    return-object v0

    .line 495
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
