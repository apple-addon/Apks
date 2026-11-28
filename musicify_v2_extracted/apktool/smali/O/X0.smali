.class public final synthetic LO/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LO/X0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/X0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LO/X0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 45

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "_connection"

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, v0, LO/X0;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v7, v0, LO/X0;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iget v0, v0, LO/X0;->a:I

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    move-object/from16 v0, p1

    .line 19
    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    sget v1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 23
    .line 24
    const-string v1, "platformId"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast v7, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 30
    .line 31
    invoke-virtual {v7}, Landroidx/fragment/app/o;->isAdded()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-static {v7, v4, v5, v4}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, v7, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->b:Landroidx/lifecycle/d0;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 47
    .line 48
    invoke-virtual {v7}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-string v3, "requireActivity(...)"

    .line 53
    .line 54
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast v6, Ljava/io/File;

    .line 58
    .line 59
    invoke-virtual {v1, v6, v0, v2}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->shareAssetToPlatform(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object v0

    .line 65
    :pswitch_0
    move-object/from16 v0, p1

    .line 66
    .line 67
    check-cast v0, Lo5/a;

    .line 68
    .line 69
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    check-cast v7, Lp9/h;

    .line 73
    .line 74
    iget-object v1, v7, Lp9/h;->b:Lp9/h$a;

    .line 75
    .line 76
    check-cast v6, Ljava/util/List;

    .line 77
    .line 78
    check-cast v6, Ljava/lang/Iterable;

    .line 79
    .line 80
    invoke-virtual {v1, v0, v6}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Iterable;)V

    .line 81
    .line 82
    .line 83
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object v0

    .line 86
    :pswitch_1
    move-object/from16 v0, p1

    .line 87
    .line 88
    check-cast v0, LO1/h;

    .line 89
    .line 90
    iget-wide v1, v0, LO1/h;->a:J

    .line 91
    .line 92
    invoke-static {v1, v2}, LO1/h;->c(J)F

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    check-cast v7, LO1/c;

    .line 97
    .line 98
    invoke-interface {v7, v1}, LO1/c;->x0(F)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    iget-wide v2, v0, LO1/h;->a:J

    .line 103
    .line 104
    invoke-static {v2, v3}, LO1/h;->b(J)F

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    invoke-interface {v7, v0}, LO1/c;->x0(F)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    int-to-long v1, v1

    .line 113
    const/16 v3, 0x20

    .line 114
    .line 115
    shl-long/2addr v1, v3

    .line 116
    int-to-long v3, v0

    .line 117
    const-wide v7, 0xffffffffL

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    and-long/2addr v3, v7

    .line 123
    or-long v0, v1, v3

    .line 124
    .line 125
    new-instance v2, LO1/l;

    .line 126
    .line 127
    invoke-direct {v2, v0, v1}, LO1/l;-><init>(J)V

    .line 128
    .line 129
    .line 130
    check-cast v6, Lz0/t0;

    .line 131
    .line 132
    invoke-interface {v6, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object v0

    .line 138
    :pswitch_2
    move-object/from16 v0, p1

    .line 139
    .line 140
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 141
    .line 142
    if-eqz v0, :cond_1

    .line 143
    .line 144
    iget-boolean v1, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 145
    .line 146
    if-ne v1, v5, :cond_1

    .line 147
    .line 148
    check-cast v6, Lcom/apple/android/music/player/A$a;

    .line 149
    .line 150
    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    check-cast v7, Lcom/apple/android/music/player/A;

    .line 155
    .line 156
    invoke-virtual {v7, v1, v5}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    iget v0, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 161
    .line 162
    if-ne v0, v1, :cond_1

    .line 163
    .line 164
    move v2, v5

    .line 165
    :cond_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    return-object v0

    .line 170
    :pswitch_3
    check-cast v7, Ljava/lang/String;

    .line 171
    .line 172
    check-cast v6, LU5/S;

    .line 173
    .line 174
    move-object/from16 v0, p1

    .line 175
    .line 176
    check-cast v0, Lo5/a;

    .line 177
    .line 178
    const-string v4, "getValue(...)"

    .line 179
    .line 180
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    const-string v3, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 184
    .line 185
    invoke-interface {v0, v3}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    :try_start_0
    invoke-interface {v3, v5, v7}, Lo5/c;->J(ILjava/lang/String;)V

    .line 190
    .line 191
    .line 192
    new-instance v7, LF/a;

    .line 193
    .line 194
    invoke-direct {v7}, LF/a;-><init>()V

    .line 195
    .line 196
    .line 197
    new-instance v8, LF/a;

    .line 198
    .line 199
    invoke-direct {v8}, LF/a;-><init>()V

    .line 200
    .line 201
    .line 202
    :cond_2
    :goto_0
    invoke-interface {v3}, Lo5/c;->H0()Z

    .line 203
    .line 204
    .line 205
    move-result v9

    .line 206
    if-eqz v9, :cond_4

    .line 207
    .line 208
    invoke-interface {v3, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    invoke-virtual {v7, v9}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    if-nez v10, :cond_3

    .line 217
    .line 218
    new-instance v10, Ljava/util/ArrayList;

    .line 219
    .line 220
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v7, v9, v10}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    goto :goto_1

    .line 227
    :catchall_0
    move-exception v0

    .line 228
    goto/16 :goto_7

    .line 229
    .line 230
    :cond_3
    :goto_1
    invoke-interface {v3, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    invoke-virtual {v8, v9}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    if-nez v10, :cond_2

    .line 239
    .line 240
    new-instance v10, Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v8, v9, v10}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    goto :goto_0

    .line 249
    :cond_4
    invoke-interface {v3}, Lo5/c;->reset()V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v6, v0, v7}, LU5/S;->D(Lo5/a;LF/a;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v6, v0, v8}, LU5/S;->C(Lo5/a;LF/a;)V

    .line 256
    .line 257
    .line 258
    new-instance v0, Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 261
    .line 262
    .line 263
    :goto_2
    invoke-interface {v3}, Lo5/c;->H0()Z

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    if-eqz v6, :cond_9

    .line 268
    .line 269
    invoke-interface {v3, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 274
    .line 275
    .line 276
    move-result-wide v11

    .line 277
    long-to-int v6, v11

    .line 278
    invoke-static {v6}, LU5/X;->f(I)LM5/C$b;

    .line 279
    .line 280
    .line 281
    move-result-object v11

    .line 282
    invoke-interface {v3, v1}, Lo5/c;->i0(I)[B

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    sget-object v9, Landroidx/work/b;->b:Landroidx/work/b;

    .line 287
    .line 288
    invoke-static {v6}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    const/4 v6, 0x3

    .line 293
    invoke-interface {v3, v6}, Lo5/c;->n0(I)J

    .line 294
    .line 295
    .line 296
    move-result-wide v13

    .line 297
    long-to-int v6, v13

    .line 298
    const/4 v9, 0x4

    .line 299
    invoke-interface {v3, v9}, Lo5/c;->n0(I)J

    .line 300
    .line 301
    .line 302
    move-result-wide v13

    .line 303
    long-to-int v9, v13

    .line 304
    const/16 v13, 0xe

    .line 305
    .line 306
    invoke-interface {v3, v13}, Lo5/c;->n0(I)J

    .line 307
    .line 308
    .line 309
    move-result-wide v13

    .line 310
    const/16 v15, 0xf

    .line 311
    .line 312
    invoke-interface {v3, v15}, Lo5/c;->n0(I)J

    .line 313
    .line 314
    .line 315
    move-result-wide v15

    .line 316
    const/16 v1, 0x10

    .line 317
    .line 318
    invoke-interface {v3, v1}, Lo5/c;->n0(I)J

    .line 319
    .line 320
    .line 321
    move-result-wide v17

    .line 322
    const/16 v1, 0x11

    .line 323
    .line 324
    move/from16 v20, v6

    .line 325
    .line 326
    invoke-interface {v3, v1}, Lo5/c;->n0(I)J

    .line 327
    .line 328
    .line 329
    move-result-wide v5

    .line 330
    long-to-int v1, v5

    .line 331
    invoke-static {v1}, LU5/X;->c(I)LM5/a;

    .line 332
    .line 333
    .line 334
    move-result-object v21

    .line 335
    const/16 v1, 0x12

    .line 336
    .line 337
    invoke-interface {v3, v1}, Lo5/c;->n0(I)J

    .line 338
    .line 339
    .line 340
    move-result-wide v22

    .line 341
    const/16 v1, 0x13

    .line 342
    .line 343
    invoke-interface {v3, v1}, Lo5/c;->n0(I)J

    .line 344
    .line 345
    .line 346
    move-result-wide v24

    .line 347
    const/16 v1, 0x14

    .line 348
    .line 349
    invoke-interface {v3, v1}, Lo5/c;->n0(I)J

    .line 350
    .line 351
    .line 352
    move-result-wide v5

    .line 353
    long-to-int v1, v5

    .line 354
    const/16 v5, 0x15

    .line 355
    .line 356
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 357
    .line 358
    .line 359
    move-result-wide v28

    .line 360
    const/16 v5, 0x16

    .line 361
    .line 362
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 363
    .line 364
    .line 365
    move-result-wide v5

    .line 366
    long-to-int v5, v5

    .line 367
    const/4 v6, 0x5

    .line 368
    move/from16 v30, v5

    .line 369
    .line 370
    invoke-interface {v3, v6}, Lo5/c;->n0(I)J

    .line 371
    .line 372
    .line 373
    move-result-wide v5

    .line 374
    long-to-int v5, v5

    .line 375
    invoke-static {v5}, LU5/X;->d(I)LM5/s;

    .line 376
    .line 377
    .line 378
    move-result-object v35

    .line 379
    const/4 v5, 0x6

    .line 380
    invoke-interface {v3, v5}, Lo5/c;->i0(I)[B

    .line 381
    .line 382
    .line 383
    move-result-object v5

    .line 384
    invoke-static {v5}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 385
    .line 386
    .line 387
    move-result-object v34

    .line 388
    const/4 v5, 0x7

    .line 389
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 390
    .line 391
    .line 392
    move-result-wide v5

    .line 393
    long-to-int v5, v5

    .line 394
    if-eqz v5, :cond_5

    .line 395
    .line 396
    const/16 v36, 0x1

    .line 397
    .line 398
    goto :goto_3

    .line 399
    :cond_5
    move/from16 v36, v2

    .line 400
    .line 401
    :goto_3
    const/16 v5, 0x8

    .line 402
    .line 403
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 404
    .line 405
    .line 406
    move-result-wide v5

    .line 407
    long-to-int v5, v5

    .line 408
    if-eqz v5, :cond_6

    .line 409
    .line 410
    const/16 v37, 0x1

    .line 411
    .line 412
    goto :goto_4

    .line 413
    :cond_6
    move/from16 v37, v2

    .line 414
    .line 415
    :goto_4
    const/16 v5, 0x9

    .line 416
    .line 417
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 418
    .line 419
    .line 420
    move-result-wide v5

    .line 421
    long-to-int v5, v5

    .line 422
    if-eqz v5, :cond_7

    .line 423
    .line 424
    const/16 v38, 0x1

    .line 425
    .line 426
    goto :goto_5

    .line 427
    :cond_7
    move/from16 v38, v2

    .line 428
    .line 429
    :goto_5
    const/16 v5, 0xa

    .line 430
    .line 431
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 432
    .line 433
    .line 434
    move-result-wide v5

    .line 435
    long-to-int v5, v5

    .line 436
    if-eqz v5, :cond_8

    .line 437
    .line 438
    const/16 v39, 0x1

    .line 439
    .line 440
    goto :goto_6

    .line 441
    :cond_8
    move/from16 v39, v2

    .line 442
    .line 443
    :goto_6
    const/16 v5, 0xb

    .line 444
    .line 445
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 446
    .line 447
    .line 448
    move-result-wide v40

    .line 449
    const/16 v5, 0xc

    .line 450
    .line 451
    invoke-interface {v3, v5}, Lo5/c;->n0(I)J

    .line 452
    .line 453
    .line 454
    move-result-wide v42

    .line 455
    const/16 v5, 0xd

    .line 456
    .line 457
    invoke-interface {v3, v5}, Lo5/c;->i0(I)[B

    .line 458
    .line 459
    .line 460
    move-result-object v5

    .line 461
    invoke-static {v5}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 462
    .line 463
    .line 464
    move-result-object v44

    .line 465
    new-instance v33, LM5/e;

    .line 466
    .line 467
    invoke-direct/range {v33 .. v44}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 468
    .line 469
    .line 470
    invoke-interface {v3, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v5

    .line 474
    invoke-static {v5, v7}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v5

    .line 478
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    move-object/from16 v31, v5

    .line 482
    .line 483
    check-cast v31, Ljava/util/List;

    .line 484
    .line 485
    invoke-interface {v3, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    invoke-static {v5, v8}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    move-object/from16 v32, v5

    .line 497
    .line 498
    check-cast v32, Ljava/util/List;

    .line 499
    .line 500
    move/from16 v27, v9

    .line 501
    .line 502
    new-instance v9, LU5/z$c;

    .line 503
    .line 504
    move/from16 v26, v1

    .line 505
    .line 506
    move-object/from16 v19, v33

    .line 507
    .line 508
    invoke-direct/range {v9 .. v32}, LU5/z$c;-><init>(Ljava/lang/String;LM5/C$b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 512
    .line 513
    .line 514
    const/4 v1, 0x2

    .line 515
    const/4 v5, 0x1

    .line 516
    goto/16 :goto_2

    .line 517
    .line 518
    :cond_9
    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V

    .line 519
    .line 520
    .line 521
    return-object v0

    .line 522
    :goto_7
    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V

    .line 523
    .line 524
    .line 525
    throw v0

    .line 526
    :pswitch_4
    move-object/from16 v0, p1

    .line 527
    .line 528
    check-cast v0, Landroid/view/TextureView;

    .line 529
    .line 530
    const-string v1, "it"

    .line 531
    .line 532
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    check-cast v7, Loi/l;

    .line 536
    .line 537
    invoke-interface {v7, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    check-cast v6, LRb/q;

    .line 541
    .line 542
    invoke-virtual {v6}, LRb/q;->f()V

    .line 543
    .line 544
    .line 545
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 546
    .line 547
    return-object v0

    .line 548
    :pswitch_5
    move-object/from16 v0, p1

    .line 549
    .line 550
    check-cast v0, LO/F$b;

    .line 551
    .line 552
    iget-boolean v1, v0, LO/F$b;->b:Z

    .line 553
    .line 554
    if-eqz v1, :cond_a

    .line 555
    .line 556
    const/high16 v1, -0x40800000    # -1.0f

    .line 557
    .line 558
    goto :goto_8

    .line 559
    :cond_a
    const/high16 v1, 0x3f800000    # 1.0f

    .line 560
    .line 561
    :goto_8
    check-cast v6, LO/m1;

    .line 562
    .line 563
    iget-object v2, v6, LO/m1;->d:LO/D0;

    .line 564
    .line 565
    sget-object v3, LO/D0;->Horizontal:LO/D0;

    .line 566
    .line 567
    iget-wide v4, v0, LO/F$b;->a:J

    .line 568
    .line 569
    const/4 v0, 0x0

    .line 570
    if-ne v2, v3, :cond_b

    .line 571
    .line 572
    const/4 v2, 0x1

    .line 573
    invoke-static {v4, v5, v0, v2}, LU0/c;->a(JFI)J

    .line 574
    .line 575
    .line 576
    move-result-wide v3

    .line 577
    goto :goto_9

    .line 578
    :cond_b
    const/4 v2, 0x1

    .line 579
    const/4 v3, 0x2

    .line 580
    invoke-static {v4, v5, v0, v3}, LU0/c;->a(JFI)J

    .line 581
    .line 582
    .line 583
    move-result-wide v3

    .line 584
    :goto_9
    invoke-static {v3, v4, v1}, LU0/c;->g(JF)J

    .line 585
    .line 586
    .line 587
    move-result-wide v0

    .line 588
    check-cast v7, LO/B0;

    .line 589
    .line 590
    invoke-interface {v7, v2, v0, v1}, LO/B0;->b(IJ)J

    .line 591
    .line 592
    .line 593
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 594
    .line 595
    return-object v0

    .line 596
    nop

    .line 597
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
