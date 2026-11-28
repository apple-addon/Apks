.class public final synthetic LI/f1;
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
    iput p1, p0, LI/f1;->a:I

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
    .locals 82

    .line 1
    const/4 v1, 0x1

    .line 2
    move-object/from16 v2, p0

    .line 3
    .line 4
    iget v2, v2, LI/f1;->a:I

    .line 5
    .line 6
    packed-switch v2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    move-object/from16 v0, p1

    .line 10
    .line 11
    check-cast v0, LV0/M;

    .line 12
    .line 13
    const-string v2, "$this$graphicsLayer"

    .line 14
    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, LV0/M;->P(I)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_0
    move-object/from16 v0, p1

    .line 25
    .line 26
    check-cast v0, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->d(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0

    .line 41
    :pswitch_1
    move-object/from16 v0, p1

    .line 42
    .line 43
    check-cast v0, Ljava/lang/Throwable;

    .line 44
    .line 45
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object v0

    .line 48
    :pswitch_2
    move-object/from16 v0, p1

    .line 49
    .line 50
    check-cast v0, Lm1/y0$a;

    .line 51
    .line 52
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object v0

    .line 55
    :pswitch_3
    move-object/from16 v2, p1

    .line 56
    .line 57
    check-cast v2, Lo5/a;

    .line 58
    .line 59
    const-string v3, "_connection"

    .line 60
    .line 61
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v3, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?"

    .line 65
    .line 66
    invoke-interface {v2, v3}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const/16 v3, 0xc8

    .line 71
    .line 72
    int-to-long v3, v3

    .line 73
    :try_start_0
    invoke-interface {v2, v1, v3, v4}, Lo5/c;->y(IJ)V

    .line 74
    .line 75
    .line 76
    const-string v3, "id"

    .line 77
    .line 78
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    const-string v4, "state"

    .line 83
    .line 84
    invoke-static {v2, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    const-string v5, "worker_class_name"

    .line 89
    .line 90
    invoke-static {v2, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    const-string v6, "input_merger_class_name"

    .line 95
    .line 96
    invoke-static {v2, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    const-string v7, "input"

    .line 101
    .line 102
    invoke-static {v2, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    const-string v8, "output"

    .line 107
    .line 108
    invoke-static {v2, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    const-string v9, "initial_delay"

    .line 113
    .line 114
    invoke-static {v2, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    const-string v10, "interval_duration"

    .line 119
    .line 120
    invoke-static {v2, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    const-string v11, "flex_duration"

    .line 125
    .line 126
    invoke-static {v2, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    const-string v12, "run_attempt_count"

    .line 131
    .line 132
    invoke-static {v2, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    const-string v13, "backoff_policy"

    .line 137
    .line 138
    invoke-static {v2, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v13

    .line 142
    const-string v14, "backoff_delay_duration"

    .line 143
    .line 144
    invoke-static {v2, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    const-string v15, "last_enqueue_time"

    .line 149
    .line 150
    invoke-static {v2, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    const-string v0, "minimum_retention_duration"

    .line 155
    .line 156
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    const-string v1, "schedule_requested_at"

    .line 161
    .line 162
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    move/from16 p0, v1

    .line 167
    .line 168
    const-string v1, "run_in_foreground"

    .line 169
    .line 170
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    move/from16 p1, v1

    .line 175
    .line 176
    const-string v1, "out_of_quota_policy"

    .line 177
    .line 178
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    move/from16 v16, v1

    .line 183
    .line 184
    const-string v1, "period_count"

    .line 185
    .line 186
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    move/from16 v17, v1

    .line 191
    .line 192
    const-string v1, "generation"

    .line 193
    .line 194
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    move/from16 v18, v1

    .line 199
    .line 200
    const-string v1, "next_schedule_time_override"

    .line 201
    .line 202
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    move/from16 v19, v1

    .line 207
    .line 208
    const-string v1, "next_schedule_time_override_generation"

    .line 209
    .line 210
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    move/from16 v20, v1

    .line 215
    .line 216
    const-string v1, "stop_reason"

    .line 217
    .line 218
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    move/from16 v21, v1

    .line 223
    .line 224
    const-string v1, "trace_tag"

    .line 225
    .line 226
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    move/from16 v22, v1

    .line 231
    .line 232
    const-string v1, "backoff_on_system_interruptions"

    .line 233
    .line 234
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    move/from16 v23, v1

    .line 239
    .line 240
    const-string v1, "required_network_type"

    .line 241
    .line 242
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    move/from16 v24, v1

    .line 247
    .line 248
    const-string v1, "required_network_request"

    .line 249
    .line 250
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    move/from16 v25, v1

    .line 255
    .line 256
    const-string v1, "requires_charging"

    .line 257
    .line 258
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    move/from16 v26, v1

    .line 263
    .line 264
    const-string v1, "requires_device_idle"

    .line 265
    .line 266
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    move/from16 v27, v1

    .line 271
    .line 272
    const-string v1, "requires_battery_not_low"

    .line 273
    .line 274
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    move/from16 v28, v1

    .line 279
    .line 280
    const-string v1, "requires_storage_not_low"

    .line 281
    .line 282
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    move/from16 v29, v1

    .line 287
    .line 288
    const-string v1, "trigger_content_update_delay"

    .line 289
    .line 290
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    move/from16 v30, v1

    .line 295
    .line 296
    const-string v1, "trigger_max_content_delay"

    .line 297
    .line 298
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    move/from16 v31, v1

    .line 303
    .line 304
    const-string v1, "content_uri_triggers"

    .line 305
    .line 306
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    move/from16 v32, v1

    .line 311
    .line 312
    new-instance v1, Ljava/util/ArrayList;

    .line 313
    .line 314
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 315
    .line 316
    .line 317
    :goto_0
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 318
    .line 319
    .line 320
    move-result v33

    .line 321
    if-eqz v33, :cond_9

    .line 322
    .line 323
    invoke-interface {v2, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v35

    .line 327
    move/from16 v33, v0

    .line 328
    .line 329
    move-object/from16 v68, v1

    .line 330
    .line 331
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 332
    .line 333
    .line 334
    move-result-wide v0

    .line 335
    long-to-int v0, v0

    .line 336
    invoke-static {v0}, LU5/X;->f(I)LM5/C$b;

    .line 337
    .line 338
    .line 339
    move-result-object v36

    .line 340
    invoke-interface {v2, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v37

    .line 344
    invoke-interface {v2, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v38

    .line 348
    invoke-interface {v2, v7}, Lo5/c;->i0(I)[B

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    sget-object v1, Landroidx/work/b;->b:Landroidx/work/b;

    .line 353
    .line 354
    invoke-static {v0}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 355
    .line 356
    .line 357
    move-result-object v39

    .line 358
    invoke-interface {v2, v8}, Lo5/c;->i0(I)[B

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-static {v0}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 363
    .line 364
    .line 365
    move-result-object v40

    .line 366
    invoke-interface {v2, v9}, Lo5/c;->n0(I)J

    .line 367
    .line 368
    .line 369
    move-result-wide v41

    .line 370
    invoke-interface {v2, v10}, Lo5/c;->n0(I)J

    .line 371
    .line 372
    .line 373
    move-result-wide v43

    .line 374
    invoke-interface {v2, v11}, Lo5/c;->n0(I)J

    .line 375
    .line 376
    .line 377
    move-result-wide v45

    .line 378
    invoke-interface {v2, v12}, Lo5/c;->n0(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v0

    .line 382
    long-to-int v0, v0

    .line 383
    move/from16 v48, v0

    .line 384
    .line 385
    invoke-interface {v2, v13}, Lo5/c;->n0(I)J

    .line 386
    .line 387
    .line 388
    move-result-wide v0

    .line 389
    long-to-int v0, v0

    .line 390
    invoke-static {v0}, LU5/X;->c(I)LM5/a;

    .line 391
    .line 392
    .line 393
    move-result-object v49

    .line 394
    invoke-interface {v2, v14}, Lo5/c;->n0(I)J

    .line 395
    .line 396
    .line 397
    move-result-wide v50

    .line 398
    invoke-interface {v2, v15}, Lo5/c;->n0(I)J

    .line 399
    .line 400
    .line 401
    move-result-wide v52

    .line 402
    move/from16 v0, v33

    .line 403
    .line 404
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 405
    .line 406
    .line 407
    move-result-wide v54

    .line 408
    move/from16 v1, p0

    .line 409
    .line 410
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 411
    .line 412
    .line 413
    move-result-wide v56

    .line 414
    move/from16 v33, v0

    .line 415
    .line 416
    move/from16 p0, v3

    .line 417
    .line 418
    move/from16 v0, p1

    .line 419
    .line 420
    move/from16 p1, v4

    .line 421
    .line 422
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 423
    .line 424
    .line 425
    move-result-wide v3

    .line 426
    long-to-int v3, v3

    .line 427
    if-eqz v3, :cond_0

    .line 428
    .line 429
    const/16 v58, 0x1

    .line 430
    .line 431
    :goto_1
    move v4, v1

    .line 432
    move/from16 v3, v16

    .line 433
    .line 434
    move/from16 v16, v0

    .line 435
    .line 436
    goto :goto_2

    .line 437
    :cond_0
    const/16 v58, 0x0

    .line 438
    .line 439
    goto :goto_1

    .line 440
    :goto_2
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 441
    .line 442
    .line 443
    move-result-wide v0

    .line 444
    long-to-int v0, v0

    .line 445
    invoke-static {v0}, LU5/X;->e(I)LM5/A;

    .line 446
    .line 447
    .line 448
    move-result-object v59

    .line 449
    move v1, v3

    .line 450
    move/from16 v0, v17

    .line 451
    .line 452
    move/from16 v17, v4

    .line 453
    .line 454
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 455
    .line 456
    .line 457
    move-result-wide v3

    .line 458
    long-to-int v3, v3

    .line 459
    move/from16 v69, v1

    .line 460
    .line 461
    move/from16 v4, v18

    .line 462
    .line 463
    move/from16 v18, v0

    .line 464
    .line 465
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 466
    .line 467
    .line 468
    move-result-wide v0

    .line 469
    long-to-int v0, v0

    .line 470
    move/from16 v1, v19

    .line 471
    .line 472
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 473
    .line 474
    .line 475
    move-result-wide v62

    .line 476
    move/from16 v61, v0

    .line 477
    .line 478
    move/from16 v60, v3

    .line 479
    .line 480
    move/from16 v19, v4

    .line 481
    .line 482
    move/from16 v0, v20

    .line 483
    .line 484
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 485
    .line 486
    .line 487
    move-result-wide v3

    .line 488
    long-to-int v3, v3

    .line 489
    move/from16 v20, v1

    .line 490
    .line 491
    move/from16 v4, v21

    .line 492
    .line 493
    move/from16 v21, v0

    .line 494
    .line 495
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 496
    .line 497
    .line 498
    move-result-wide v0

    .line 499
    long-to-int v0, v0

    .line 500
    move/from16 v1, v22

    .line 501
    .line 502
    invoke-interface {v2, v1}, Lo5/c;->N(I)Z

    .line 503
    .line 504
    .line 505
    move-result v22

    .line 506
    const/16 v34, 0x0

    .line 507
    .line 508
    if-eqz v22, :cond_1

    .line 509
    .line 510
    move-object/from16 v66, v34

    .line 511
    .line 512
    :goto_3
    move/from16 v65, v0

    .line 513
    .line 514
    move/from16 v0, v23

    .line 515
    .line 516
    goto :goto_4

    .line 517
    :cond_1
    invoke-interface {v2, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v22

    .line 521
    move-object/from16 v66, v22

    .line 522
    .line 523
    goto :goto_3

    .line 524
    :goto_4
    invoke-interface {v2, v0}, Lo5/c;->N(I)Z

    .line 525
    .line 526
    .line 527
    move-result v22

    .line 528
    if-eqz v22, :cond_2

    .line 529
    .line 530
    move/from16 v64, v3

    .line 531
    .line 532
    move/from16 v22, v4

    .line 533
    .line 534
    move-object/from16 v3, v34

    .line 535
    .line 536
    goto :goto_5

    .line 537
    :cond_2
    move/from16 v64, v3

    .line 538
    .line 539
    move/from16 v22, v4

    .line 540
    .line 541
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 542
    .line 543
    .line 544
    move-result-wide v3

    .line 545
    long-to-int v3, v3

    .line 546
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    :goto_5
    if-eqz v3, :cond_4

    .line 551
    .line 552
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 553
    .line 554
    .line 555
    move-result v3

    .line 556
    if-eqz v3, :cond_3

    .line 557
    .line 558
    const/4 v3, 0x1

    .line 559
    goto :goto_6

    .line 560
    :cond_3
    const/4 v3, 0x0

    .line 561
    :goto_6
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 562
    .line 563
    .line 564
    move-result-object v34

    .line 565
    :cond_4
    move/from16 v23, v0

    .line 566
    .line 567
    move v4, v1

    .line 568
    move/from16 v3, v24

    .line 569
    .line 570
    move-object/from16 v67, v34

    .line 571
    .line 572
    goto :goto_7

    .line 573
    :catchall_0
    move-exception v0

    .line 574
    goto/16 :goto_10

    .line 575
    .line 576
    :goto_7
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 577
    .line 578
    .line 579
    move-result-wide v0

    .line 580
    long-to-int v0, v0

    .line 581
    invoke-static {v0}, LU5/X;->d(I)LM5/s;

    .line 582
    .line 583
    .line 584
    move-result-object v72

    .line 585
    move/from16 v0, v25

    .line 586
    .line 587
    invoke-interface {v2, v0}, Lo5/c;->i0(I)[B

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    invoke-static {v1}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 592
    .line 593
    .line 594
    move-result-object v71

    .line 595
    move/from16 v24, v3

    .line 596
    .line 597
    move/from16 v25, v4

    .line 598
    .line 599
    move/from16 v1, v26

    .line 600
    .line 601
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 602
    .line 603
    .line 604
    move-result-wide v3

    .line 605
    long-to-int v3, v3

    .line 606
    if-eqz v3, :cond_5

    .line 607
    .line 608
    const/16 v73, 0x1

    .line 609
    .line 610
    :goto_8
    move v4, v0

    .line 611
    move/from16 v26, v1

    .line 612
    .line 613
    move/from16 v3, v27

    .line 614
    .line 615
    goto :goto_9

    .line 616
    :cond_5
    const/16 v73, 0x0

    .line 617
    .line 618
    goto :goto_8

    .line 619
    :goto_9
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 620
    .line 621
    .line 622
    move-result-wide v0

    .line 623
    long-to-int v0, v0

    .line 624
    if-eqz v0, :cond_6

    .line 625
    .line 626
    const/16 v74, 0x1

    .line 627
    .line 628
    :goto_a
    move/from16 v27, v3

    .line 629
    .line 630
    move v1, v4

    .line 631
    move/from16 v0, v28

    .line 632
    .line 633
    goto :goto_b

    .line 634
    :cond_6
    const/16 v74, 0x0

    .line 635
    .line 636
    goto :goto_a

    .line 637
    :goto_b
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 638
    .line 639
    .line 640
    move-result-wide v3

    .line 641
    long-to-int v3, v3

    .line 642
    if-eqz v3, :cond_7

    .line 643
    .line 644
    const/16 v75, 0x1

    .line 645
    .line 646
    :goto_c
    move/from16 v28, v0

    .line 647
    .line 648
    move v4, v1

    .line 649
    move/from16 v3, v29

    .line 650
    .line 651
    goto :goto_d

    .line 652
    :cond_7
    const/16 v75, 0x0

    .line 653
    .line 654
    goto :goto_c

    .line 655
    :goto_d
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 656
    .line 657
    .line 658
    move-result-wide v0

    .line 659
    long-to-int v0, v0

    .line 660
    if-eqz v0, :cond_8

    .line 661
    .line 662
    const/16 v76, 0x1

    .line 663
    .line 664
    :goto_e
    move/from16 v0, v30

    .line 665
    .line 666
    goto :goto_f

    .line 667
    :cond_8
    const/16 v76, 0x0

    .line 668
    .line 669
    goto :goto_e

    .line 670
    :goto_f
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 671
    .line 672
    .line 673
    move-result-wide v77

    .line 674
    move/from16 v1, v31

    .line 675
    .line 676
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 677
    .line 678
    .line 679
    move-result-wide v79

    .line 680
    move/from16 v30, v0

    .line 681
    .line 682
    move/from16 v0, v32

    .line 683
    .line 684
    invoke-interface {v2, v0}, Lo5/c;->i0(I)[B

    .line 685
    .line 686
    .line 687
    move-result-object v29

    .line 688
    invoke-static/range {v29 .. v29}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 689
    .line 690
    .line 691
    move-result-object v81

    .line 692
    new-instance v47, LM5/e;

    .line 693
    .line 694
    move-object/from16 v70, v47

    .line 695
    .line 696
    invoke-direct/range {v70 .. v81}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 697
    .line 698
    .line 699
    move-object/from16 v47, v70

    .line 700
    .line 701
    new-instance v34, LU5/z;

    .line 702
    .line 703
    invoke-direct/range {v34 .. v67}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IIJIILjava/lang/String;Ljava/lang/Boolean;)V

    .line 704
    .line 705
    .line 706
    move/from16 v32, v0

    .line 707
    .line 708
    move-object/from16 v0, v34

    .line 709
    .line 710
    move/from16 v31, v1

    .line 711
    .line 712
    move-object/from16 v1, v68

    .line 713
    .line 714
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 715
    .line 716
    .line 717
    move/from16 v29, v3

    .line 718
    .line 719
    move/from16 v0, v33

    .line 720
    .line 721
    move/from16 v3, p0

    .line 722
    .line 723
    move/from16 p0, v17

    .line 724
    .line 725
    move/from16 v17, v18

    .line 726
    .line 727
    move/from16 v18, v19

    .line 728
    .line 729
    move/from16 v19, v20

    .line 730
    .line 731
    move/from16 v20, v21

    .line 732
    .line 733
    move/from16 v21, v22

    .line 734
    .line 735
    move/from16 v22, v25

    .line 736
    .line 737
    move/from16 v25, v4

    .line 738
    .line 739
    move/from16 v4, p1

    .line 740
    .line 741
    move/from16 p1, v16

    .line 742
    .line 743
    move/from16 v16, v69

    .line 744
    .line 745
    goto/16 :goto_0

    .line 746
    .line 747
    :cond_9
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 748
    .line 749
    .line 750
    return-object v1

    .line 751
    :goto_10
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 752
    .line 753
    .line 754
    throw v0

    .line 755
    :pswitch_4
    move-object/from16 v0, p1

    .line 756
    .line 757
    check-cast v0, LI/p;

    .line 758
    .line 759
    iget v1, v0, LI/p;->a:F

    .line 760
    .line 761
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 762
    .line 763
    .line 764
    move-result v1

    .line 765
    if-gez v1, :cond_a

    .line 766
    .line 767
    const/4 v1, 0x0

    .line 768
    :cond_a
    iget v0, v0, LI/p;->b:F

    .line 769
    .line 770
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 771
    .line 772
    .line 773
    move-result v0

    .line 774
    if-gez v0, :cond_b

    .line 775
    .line 776
    const/4 v0, 0x0

    .line 777
    :cond_b
    int-to-long v1, v1

    .line 778
    const/16 v3, 0x20

    .line 779
    .line 780
    shl-long/2addr v1, v3

    .line 781
    int-to-long v3, v0

    .line 782
    const-wide v5, 0xffffffffL

    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    and-long/2addr v3, v5

    .line 788
    or-long v0, v1, v3

    .line 789
    .line 790
    new-instance v2, LO1/l;

    .line 791
    .line 792
    invoke-direct {v2, v0, v1}, LO1/l;-><init>(J)V

    .line 793
    .line 794
    .line 795
    return-object v2

    .line 796
    nop

    .line 797
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
