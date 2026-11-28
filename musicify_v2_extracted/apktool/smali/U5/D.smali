.class public final synthetic LU5/D;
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
    iput p1, p0, LU5/D;->a:I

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
    .locals 83

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, LU5/D;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v0, p1

    .line 9
    .line 10
    check-cast v0, Lm7/d;

    .line 11
    .line 12
    const-string v1, "it"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget v0, v0, Lm7/d;->b:I

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :pswitch_0
    move-object/from16 v0, p1

    .line 25
    .line 26
    check-cast v0, LV/x;

    .line 27
    .line 28
    sget v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 29
    .line 30
    const-string v1, "$this$item"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/16 v0, 0xc

    .line 36
    .line 37
    invoke-static {v0}, LGj/a;->b(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    new-instance v2, LV/c;

    .line 42
    .line 43
    invoke-direct {v2, v0, v1}, LV/c;-><init>(J)V

    .line 44
    .line 45
    .line 46
    return-object v2

    .line 47
    :pswitch_1
    move-object/from16 v0, p1

    .line 48
    .line 49
    check-cast v0, Lgk/g;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->a(Lgk/g;)Lkotlin/Unit;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :pswitch_2
    move-object/from16 v0, p1

    .line 57
    .line 58
    check-cast v0, Lo5/a;

    .line 59
    .line 60
    const-string v1, "_connection"

    .line 61
    .line 62
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1"

    .line 66
    .line 67
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    :try_start_0
    const-string v0, "id"

    .line 72
    .line 73
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const-string v2, "state"

    .line 78
    .line 79
    invoke-static {v1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const-string v3, "worker_class_name"

    .line 84
    .line 85
    invoke-static {v1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const-string v4, "input_merger_class_name"

    .line 90
    .line 91
    invoke-static {v1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    const-string v5, "input"

    .line 96
    .line 97
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    const-string v6, "output"

    .line 102
    .line 103
    invoke-static {v1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    const-string v7, "initial_delay"

    .line 108
    .line 109
    invoke-static {v1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    const-string v8, "interval_duration"

    .line 114
    .line 115
    invoke-static {v1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    const-string v9, "flex_duration"

    .line 120
    .line 121
    invoke-static {v1, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    const-string v10, "run_attempt_count"

    .line 126
    .line 127
    invoke-static {v1, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    const-string v11, "backoff_policy"

    .line 132
    .line 133
    invoke-static {v1, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    const-string v12, "backoff_delay_duration"

    .line 138
    .line 139
    invoke-static {v1, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v12

    .line 143
    const-string v13, "last_enqueue_time"

    .line 144
    .line 145
    invoke-static {v1, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v13

    .line 149
    const-string v14, "minimum_retention_duration"

    .line 150
    .line 151
    invoke-static {v1, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result v14

    .line 155
    const-string v15, "schedule_requested_at"

    .line 156
    .line 157
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v15

    .line 161
    move/from16 p0, v15

    .line 162
    .line 163
    const-string v15, "run_in_foreground"

    .line 164
    .line 165
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v15

    .line 169
    move/from16 p1, v15

    .line 170
    .line 171
    const-string v15, "out_of_quota_policy"

    .line 172
    .line 173
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v15

    .line 177
    move/from16 v16, v15

    .line 178
    .line 179
    const-string v15, "period_count"

    .line 180
    .line 181
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v15

    .line 185
    move/from16 v17, v15

    .line 186
    .line 187
    const-string v15, "generation"

    .line 188
    .line 189
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    move-result v15

    .line 193
    move/from16 v18, v15

    .line 194
    .line 195
    const-string v15, "next_schedule_time_override"

    .line 196
    .line 197
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v15

    .line 201
    move/from16 v19, v15

    .line 202
    .line 203
    const-string v15, "next_schedule_time_override_generation"

    .line 204
    .line 205
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 206
    .line 207
    .line 208
    move-result v15

    .line 209
    move/from16 v20, v15

    .line 210
    .line 211
    const-string v15, "stop_reason"

    .line 212
    .line 213
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 214
    .line 215
    .line 216
    move-result v15

    .line 217
    move/from16 v21, v15

    .line 218
    .line 219
    const-string v15, "trace_tag"

    .line 220
    .line 221
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 222
    .line 223
    .line 224
    move-result v15

    .line 225
    move/from16 v22, v15

    .line 226
    .line 227
    const-string v15, "backoff_on_system_interruptions"

    .line 228
    .line 229
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    move-result v15

    .line 233
    move/from16 v23, v15

    .line 234
    .line 235
    const-string v15, "required_network_type"

    .line 236
    .line 237
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    move-result v15

    .line 241
    move/from16 v24, v15

    .line 242
    .line 243
    const-string v15, "required_network_request"

    .line 244
    .line 245
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    move-result v15

    .line 249
    move/from16 v25, v15

    .line 250
    .line 251
    const-string v15, "requires_charging"

    .line 252
    .line 253
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    move-result v15

    .line 257
    move/from16 v26, v15

    .line 258
    .line 259
    const-string v15, "requires_device_idle"

    .line 260
    .line 261
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result v15

    .line 265
    move/from16 v27, v15

    .line 266
    .line 267
    const-string v15, "requires_battery_not_low"

    .line 268
    .line 269
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 270
    .line 271
    .line 272
    move-result v15

    .line 273
    move/from16 v28, v15

    .line 274
    .line 275
    const-string v15, "requires_storage_not_low"

    .line 276
    .line 277
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 278
    .line 279
    .line 280
    move-result v15

    .line 281
    move/from16 v29, v15

    .line 282
    .line 283
    const-string v15, "trigger_content_update_delay"

    .line 284
    .line 285
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 286
    .line 287
    .line 288
    move-result v15

    .line 289
    move/from16 v30, v15

    .line 290
    .line 291
    const-string v15, "trigger_max_content_delay"

    .line 292
    .line 293
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 294
    .line 295
    .line 296
    move-result v15

    .line 297
    move/from16 v31, v15

    .line 298
    .line 299
    const-string v15, "content_uri_triggers"

    .line 300
    .line 301
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 302
    .line 303
    .line 304
    move-result v15

    .line 305
    move/from16 v32, v15

    .line 306
    .line 307
    new-instance v15, Ljava/util/ArrayList;

    .line 308
    .line 309
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 310
    .line 311
    .line 312
    :goto_0
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 313
    .line 314
    .line 315
    move-result v33

    .line 316
    if-eqz v33, :cond_9

    .line 317
    .line 318
    invoke-interface {v1, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v35

    .line 322
    move/from16 v33, v14

    .line 323
    .line 324
    move-object/from16 v68, v15

    .line 325
    .line 326
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 327
    .line 328
    .line 329
    move-result-wide v14

    .line 330
    long-to-int v14, v14

    .line 331
    invoke-static {v14}, LU5/X;->f(I)LM5/C$b;

    .line 332
    .line 333
    .line 334
    move-result-object v36

    .line 335
    invoke-interface {v1, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v37

    .line 339
    invoke-interface {v1, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v38

    .line 343
    invoke-interface {v1, v5}, Lo5/c;->i0(I)[B

    .line 344
    .line 345
    .line 346
    move-result-object v14

    .line 347
    sget-object v15, Landroidx/work/b;->b:Landroidx/work/b;

    .line 348
    .line 349
    invoke-static {v14}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 350
    .line 351
    .line 352
    move-result-object v39

    .line 353
    invoke-interface {v1, v6}, Lo5/c;->i0(I)[B

    .line 354
    .line 355
    .line 356
    move-result-object v14

    .line 357
    invoke-static {v14}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 358
    .line 359
    .line 360
    move-result-object v40

    .line 361
    invoke-interface {v1, v7}, Lo5/c;->n0(I)J

    .line 362
    .line 363
    .line 364
    move-result-wide v41

    .line 365
    invoke-interface {v1, v8}, Lo5/c;->n0(I)J

    .line 366
    .line 367
    .line 368
    move-result-wide v43

    .line 369
    invoke-interface {v1, v9}, Lo5/c;->n0(I)J

    .line 370
    .line 371
    .line 372
    move-result-wide v45

    .line 373
    invoke-interface {v1, v10}, Lo5/c;->n0(I)J

    .line 374
    .line 375
    .line 376
    move-result-wide v14

    .line 377
    long-to-int v14, v14

    .line 378
    move v15, v2

    .line 379
    move/from16 v69, v3

    .line 380
    .line 381
    invoke-interface {v1, v11}, Lo5/c;->n0(I)J

    .line 382
    .line 383
    .line 384
    move-result-wide v2

    .line 385
    long-to-int v2, v2

    .line 386
    invoke-static {v2}, LU5/X;->c(I)LM5/a;

    .line 387
    .line 388
    .line 389
    move-result-object v49

    .line 390
    invoke-interface {v1, v12}, Lo5/c;->n0(I)J

    .line 391
    .line 392
    .line 393
    move-result-wide v50

    .line 394
    invoke-interface {v1, v13}, Lo5/c;->n0(I)J

    .line 395
    .line 396
    .line 397
    move-result-wide v52

    .line 398
    move/from16 v2, v33

    .line 399
    .line 400
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 401
    .line 402
    .line 403
    move-result-wide v54

    .line 404
    move/from16 v3, p0

    .line 405
    .line 406
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v56

    .line 410
    move/from16 p0, v0

    .line 411
    .line 412
    move/from16 v33, v2

    .line 413
    .line 414
    move/from16 v0, p1

    .line 415
    .line 416
    move/from16 p1, v3

    .line 417
    .line 418
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 419
    .line 420
    .line 421
    move-result-wide v2

    .line 422
    long-to-int v2, v2

    .line 423
    const/16 v34, 0x1

    .line 424
    .line 425
    if-eqz v2, :cond_0

    .line 426
    .line 427
    move/from16 v58, v34

    .line 428
    .line 429
    :goto_1
    move/from16 v2, v16

    .line 430
    .line 431
    move/from16 v16, v4

    .line 432
    .line 433
    goto :goto_2

    .line 434
    :cond_0
    const/16 v58, 0x0

    .line 435
    .line 436
    goto :goto_1

    .line 437
    :goto_2
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 438
    .line 439
    .line 440
    move-result-wide v3

    .line 441
    long-to-int v3, v3

    .line 442
    invoke-static {v3}, LU5/X;->e(I)LM5/A;

    .line 443
    .line 444
    .line 445
    move-result-object v59

    .line 446
    move/from16 v3, v17

    .line 447
    .line 448
    move/from16 v17, v5

    .line 449
    .line 450
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 451
    .line 452
    .line 453
    move-result-wide v4

    .line 454
    long-to-int v4, v4

    .line 455
    move/from16 v70, v3

    .line 456
    .line 457
    move/from16 v5, v18

    .line 458
    .line 459
    move/from16 v18, v2

    .line 460
    .line 461
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 462
    .line 463
    .line 464
    move-result-wide v2

    .line 465
    long-to-int v2, v2

    .line 466
    move/from16 v3, v19

    .line 467
    .line 468
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 469
    .line 470
    .line 471
    move-result-wide v62

    .line 472
    move/from16 v19, v0

    .line 473
    .line 474
    move/from16 v61, v2

    .line 475
    .line 476
    move/from16 v0, v20

    .line 477
    .line 478
    move/from16 v20, v3

    .line 479
    .line 480
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 481
    .line 482
    .line 483
    move-result-wide v2

    .line 484
    long-to-int v2, v2

    .line 485
    move/from16 v60, v4

    .line 486
    .line 487
    move/from16 v3, v21

    .line 488
    .line 489
    move/from16 v21, v5

    .line 490
    .line 491
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 492
    .line 493
    .line 494
    move-result-wide v4

    .line 495
    long-to-int v4, v4

    .line 496
    move/from16 v5, v22

    .line 497
    .line 498
    invoke-interface {v1, v5}, Lo5/c;->N(I)Z

    .line 499
    .line 500
    .line 501
    move-result v22

    .line 502
    const/16 v48, 0x0

    .line 503
    .line 504
    if-eqz v22, :cond_1

    .line 505
    .line 506
    move-object/from16 v66, v48

    .line 507
    .line 508
    :goto_3
    move/from16 v22, v0

    .line 509
    .line 510
    move/from16 v0, v23

    .line 511
    .line 512
    goto :goto_4

    .line 513
    :cond_1
    invoke-interface {v1, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v22

    .line 517
    move-object/from16 v66, v22

    .line 518
    .line 519
    goto :goto_3

    .line 520
    :goto_4
    invoke-interface {v1, v0}, Lo5/c;->N(I)Z

    .line 521
    .line 522
    .line 523
    move-result v23

    .line 524
    if-eqz v23, :cond_2

    .line 525
    .line 526
    move/from16 v64, v2

    .line 527
    .line 528
    move/from16 v23, v3

    .line 529
    .line 530
    move-object/from16 v2, v48

    .line 531
    .line 532
    goto :goto_5

    .line 533
    :cond_2
    move/from16 v64, v2

    .line 534
    .line 535
    move/from16 v23, v3

    .line 536
    .line 537
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 538
    .line 539
    .line 540
    move-result-wide v2

    .line 541
    long-to-int v2, v2

    .line 542
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    :goto_5
    if-eqz v2, :cond_4

    .line 547
    .line 548
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    if-eqz v2, :cond_3

    .line 553
    .line 554
    move/from16 v2, v34

    .line 555
    .line 556
    goto :goto_6

    .line 557
    :cond_3
    const/4 v2, 0x0

    .line 558
    :goto_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 559
    .line 560
    .line 561
    move-result-object v48

    .line 562
    :cond_4
    move/from16 v65, v4

    .line 563
    .line 564
    move/from16 v2, v24

    .line 565
    .line 566
    move-object/from16 v67, v48

    .line 567
    .line 568
    goto :goto_7

    .line 569
    :catchall_0
    move-exception v0

    .line 570
    goto/16 :goto_10

    .line 571
    .line 572
    :goto_7
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 573
    .line 574
    .line 575
    move-result-wide v3

    .line 576
    long-to-int v3, v3

    .line 577
    invoke-static {v3}, LU5/X;->d(I)LM5/s;

    .line 578
    .line 579
    .line 580
    move-result-object v73

    .line 581
    move/from16 v3, v25

    .line 582
    .line 583
    invoke-interface {v1, v3}, Lo5/c;->i0(I)[B

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    invoke-static {v4}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 588
    .line 589
    .line 590
    move-result-object v72

    .line 591
    move/from16 v24, v2

    .line 592
    .line 593
    move/from16 v25, v3

    .line 594
    .line 595
    move/from16 v4, v26

    .line 596
    .line 597
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 598
    .line 599
    .line 600
    move-result-wide v2

    .line 601
    long-to-int v2, v2

    .line 602
    if-eqz v2, :cond_5

    .line 603
    .line 604
    move/from16 v74, v34

    .line 605
    .line 606
    :goto_8
    move/from16 v26, v4

    .line 607
    .line 608
    move/from16 v2, v27

    .line 609
    .line 610
    goto :goto_9

    .line 611
    :cond_5
    const/16 v74, 0x0

    .line 612
    .line 613
    goto :goto_8

    .line 614
    :goto_9
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 615
    .line 616
    .line 617
    move-result-wide v3

    .line 618
    long-to-int v3, v3

    .line 619
    if-eqz v3, :cond_6

    .line 620
    .line 621
    move/from16 v75, v34

    .line 622
    .line 623
    :goto_a
    move/from16 v27, v5

    .line 624
    .line 625
    move/from16 v3, v28

    .line 626
    .line 627
    goto :goto_b

    .line 628
    :cond_6
    const/16 v75, 0x0

    .line 629
    .line 630
    goto :goto_a

    .line 631
    :goto_b
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 632
    .line 633
    .line 634
    move-result-wide v4

    .line 635
    long-to-int v4, v4

    .line 636
    if-eqz v4, :cond_7

    .line 637
    .line 638
    move/from16 v76, v34

    .line 639
    .line 640
    :goto_c
    move v5, v2

    .line 641
    move/from16 v28, v3

    .line 642
    .line 643
    move/from16 v4, v29

    .line 644
    .line 645
    goto :goto_d

    .line 646
    :cond_7
    const/16 v76, 0x0

    .line 647
    .line 648
    goto :goto_c

    .line 649
    :goto_d
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 650
    .line 651
    .line 652
    move-result-wide v2

    .line 653
    long-to-int v2, v2

    .line 654
    if-eqz v2, :cond_8

    .line 655
    .line 656
    move/from16 v77, v34

    .line 657
    .line 658
    :goto_e
    move/from16 v2, v30

    .line 659
    .line 660
    goto :goto_f

    .line 661
    :cond_8
    const/16 v77, 0x0

    .line 662
    .line 663
    goto :goto_e

    .line 664
    :goto_f
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 665
    .line 666
    .line 667
    move-result-wide v78

    .line 668
    move/from16 v3, v31

    .line 669
    .line 670
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 671
    .line 672
    .line 673
    move-result-wide v80

    .line 674
    move/from16 v29, v0

    .line 675
    .line 676
    move/from16 v0, v32

    .line 677
    .line 678
    invoke-interface {v1, v0}, Lo5/c;->i0(I)[B

    .line 679
    .line 680
    .line 681
    move-result-object v30

    .line 682
    invoke-static/range {v30 .. v30}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 683
    .line 684
    .line 685
    move-result-object v82

    .line 686
    new-instance v47, LM5/e;

    .line 687
    .line 688
    move-object/from16 v71, v47

    .line 689
    .line 690
    invoke-direct/range {v71 .. v82}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 691
    .line 692
    .line 693
    move-object/from16 v47, v71

    .line 694
    .line 695
    new-instance v34, LU5/z;

    .line 696
    .line 697
    move/from16 v48, v14

    .line 698
    .line 699
    invoke-direct/range {v34 .. v67}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IIJIILjava/lang/String;Ljava/lang/Boolean;)V

    .line 700
    .line 701
    .line 702
    move-object/from16 v14, v34

    .line 703
    .line 704
    move/from16 v32, v0

    .line 705
    .line 706
    move-object/from16 v0, v68

    .line 707
    .line 708
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 709
    .line 710
    .line 711
    move/from16 v14, v29

    .line 712
    .line 713
    move/from16 v29, v4

    .line 714
    .line 715
    move/from16 v4, v16

    .line 716
    .line 717
    move/from16 v16, v18

    .line 718
    .line 719
    move/from16 v18, v21

    .line 720
    .line 721
    move/from16 v21, v23

    .line 722
    .line 723
    move/from16 v23, v14

    .line 724
    .line 725
    move/from16 v30, v2

    .line 726
    .line 727
    move/from16 v31, v3

    .line 728
    .line 729
    move v2, v15

    .line 730
    move/from16 v14, v33

    .line 731
    .line 732
    move/from16 v3, v69

    .line 733
    .line 734
    move-object v15, v0

    .line 735
    move/from16 v0, p0

    .line 736
    .line 737
    move/from16 p0, p1

    .line 738
    .line 739
    move/from16 p1, v19

    .line 740
    .line 741
    move/from16 v19, v20

    .line 742
    .line 743
    move/from16 v20, v22

    .line 744
    .line 745
    move/from16 v22, v27

    .line 746
    .line 747
    move/from16 v27, v5

    .line 748
    .line 749
    move/from16 v5, v17

    .line 750
    .line 751
    move/from16 v17, v70

    .line 752
    .line 753
    goto/16 :goto_0

    .line 754
    .line 755
    :cond_9
    move-object v0, v15

    .line 756
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 757
    .line 758
    .line 759
    return-object v0

    .line 760
    :goto_10
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 761
    .line 762
    .line 763
    throw v0

    .line 764
    nop

    .line 765
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
