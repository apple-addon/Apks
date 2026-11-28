.class public final synthetic LU5/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LU5/C;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 84

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v0, v0, LU5/C;->a:J

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    check-cast v2, Lo5/a;

    .line 8
    .line 9
    const-string v3, "_connection"

    .line 10
    .line 11
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC"

    .line 15
    .line 16
    invoke-interface {v2, v3}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x1

    .line 21
    :try_start_0
    invoke-interface {v2, v3, v0, v1}, Lo5/c;->y(IJ)V

    .line 22
    .line 23
    .line 24
    const-string v0, "id"

    .line 25
    .line 26
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const-string v1, "state"

    .line 31
    .line 32
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const-string v4, "worker_class_name"

    .line 37
    .line 38
    invoke-static {v2, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const-string v5, "input_merger_class_name"

    .line 43
    .line 44
    invoke-static {v2, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const-string v6, "input"

    .line 49
    .line 50
    invoke-static {v2, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    const-string v7, "output"

    .line 55
    .line 56
    invoke-static {v2, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    const-string v8, "initial_delay"

    .line 61
    .line 62
    invoke-static {v2, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const-string v9, "interval_duration"

    .line 67
    .line 68
    invoke-static {v2, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    const-string v10, "flex_duration"

    .line 73
    .line 74
    invoke-static {v2, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    const-string v11, "run_attempt_count"

    .line 79
    .line 80
    invoke-static {v2, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    const-string v12, "backoff_policy"

    .line 85
    .line 86
    invoke-static {v2, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    const-string v13, "backoff_delay_duration"

    .line 91
    .line 92
    invoke-static {v2, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    const-string v14, "last_enqueue_time"

    .line 97
    .line 98
    invoke-static {v2, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    const-string v15, "minimum_retention_duration"

    .line 103
    .line 104
    invoke-static {v2, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v15

    .line 108
    const-string v3, "schedule_requested_at"

    .line 109
    .line 110
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    move/from16 p1, v3

    .line 115
    .line 116
    const-string v3, "run_in_foreground"

    .line 117
    .line 118
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    move/from16 v16, v3

    .line 123
    .line 124
    const-string v3, "out_of_quota_policy"

    .line 125
    .line 126
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    move/from16 v17, v3

    .line 131
    .line 132
    const-string v3, "period_count"

    .line 133
    .line 134
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    move/from16 v18, v3

    .line 139
    .line 140
    const-string v3, "generation"

    .line 141
    .line 142
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    move/from16 v19, v3

    .line 147
    .line 148
    const-string v3, "next_schedule_time_override"

    .line 149
    .line 150
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    move/from16 v20, v3

    .line 155
    .line 156
    const-string v3, "next_schedule_time_override_generation"

    .line 157
    .line 158
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    move/from16 v21, v3

    .line 163
    .line 164
    const-string v3, "stop_reason"

    .line 165
    .line 166
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    move/from16 v22, v3

    .line 171
    .line 172
    const-string v3, "trace_tag"

    .line 173
    .line 174
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    move/from16 v23, v3

    .line 179
    .line 180
    const-string v3, "backoff_on_system_interruptions"

    .line 181
    .line 182
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    move/from16 v24, v3

    .line 187
    .line 188
    const-string v3, "required_network_type"

    .line 189
    .line 190
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    move/from16 v25, v3

    .line 195
    .line 196
    const-string v3, "required_network_request"

    .line 197
    .line 198
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    move/from16 v26, v3

    .line 203
    .line 204
    const-string v3, "requires_charging"

    .line 205
    .line 206
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    move/from16 v27, v3

    .line 211
    .line 212
    const-string v3, "requires_device_idle"

    .line 213
    .line 214
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    move/from16 v28, v3

    .line 219
    .line 220
    const-string v3, "requires_battery_not_low"

    .line 221
    .line 222
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    move/from16 v29, v3

    .line 227
    .line 228
    const-string v3, "requires_storage_not_low"

    .line 229
    .line 230
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    move/from16 v30, v3

    .line 235
    .line 236
    const-string v3, "trigger_content_update_delay"

    .line 237
    .line 238
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    move/from16 v31, v3

    .line 243
    .line 244
    const-string v3, "trigger_max_content_delay"

    .line 245
    .line 246
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    move/from16 v32, v3

    .line 251
    .line 252
    const-string v3, "content_uri_triggers"

    .line 253
    .line 254
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    move/from16 v33, v3

    .line 259
    .line 260
    new-instance v3, Ljava/util/ArrayList;

    .line 261
    .line 262
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 263
    .line 264
    .line 265
    :goto_0
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 266
    .line 267
    .line 268
    move-result v34

    .line 269
    if-eqz v34, :cond_9

    .line 270
    .line 271
    invoke-interface {v2, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v36

    .line 275
    move/from16 v34, v14

    .line 276
    .line 277
    move/from16 v69, v15

    .line 278
    .line 279
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 280
    .line 281
    .line 282
    move-result-wide v14

    .line 283
    long-to-int v14, v14

    .line 284
    invoke-static {v14}, LU5/X;->f(I)LM5/C$b;

    .line 285
    .line 286
    .line 287
    move-result-object v37

    .line 288
    invoke-interface {v2, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v38

    .line 292
    invoke-interface {v2, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v39

    .line 296
    invoke-interface {v2, v6}, Lo5/c;->i0(I)[B

    .line 297
    .line 298
    .line 299
    move-result-object v14

    .line 300
    sget-object v15, Landroidx/work/b;->b:Landroidx/work/b;

    .line 301
    .line 302
    invoke-static {v14}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 303
    .line 304
    .line 305
    move-result-object v40

    .line 306
    invoke-interface {v2, v7}, Lo5/c;->i0(I)[B

    .line 307
    .line 308
    .line 309
    move-result-object v14

    .line 310
    invoke-static {v14}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 311
    .line 312
    .line 313
    move-result-object v41

    .line 314
    invoke-interface {v2, v8}, Lo5/c;->n0(I)J

    .line 315
    .line 316
    .line 317
    move-result-wide v42

    .line 318
    invoke-interface {v2, v9}, Lo5/c;->n0(I)J

    .line 319
    .line 320
    .line 321
    move-result-wide v44

    .line 322
    invoke-interface {v2, v10}, Lo5/c;->n0(I)J

    .line 323
    .line 324
    .line 325
    move-result-wide v46

    .line 326
    invoke-interface {v2, v11}, Lo5/c;->n0(I)J

    .line 327
    .line 328
    .line 329
    move-result-wide v14

    .line 330
    long-to-int v14, v14

    .line 331
    move v15, v0

    .line 332
    move/from16 v70, v1

    .line 333
    .line 334
    invoke-interface {v2, v12}, Lo5/c;->n0(I)J

    .line 335
    .line 336
    .line 337
    move-result-wide v0

    .line 338
    long-to-int v0, v0

    .line 339
    invoke-static {v0}, LU5/X;->c(I)LM5/a;

    .line 340
    .line 341
    .line 342
    move-result-object v50

    .line 343
    invoke-interface {v2, v13}, Lo5/c;->n0(I)J

    .line 344
    .line 345
    .line 346
    move-result-wide v51

    .line 347
    move/from16 v0, v34

    .line 348
    .line 349
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 350
    .line 351
    .line 352
    move-result-wide v53

    .line 353
    move/from16 v1, v69

    .line 354
    .line 355
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 356
    .line 357
    .line 358
    move-result-wide v55

    .line 359
    move/from16 v34, v0

    .line 360
    .line 361
    move/from16 v0, p1

    .line 362
    .line 363
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 364
    .line 365
    .line 366
    move-result-wide v57

    .line 367
    move/from16 p1, v0

    .line 368
    .line 369
    move/from16 v69, v5

    .line 370
    .line 371
    move/from16 v0, v16

    .line 372
    .line 373
    move/from16 v16, v4

    .line 374
    .line 375
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 376
    .line 377
    .line 378
    move-result-wide v4

    .line 379
    long-to-int v4, v4

    .line 380
    if-eqz v4, :cond_0

    .line 381
    .line 382
    const/16 v59, 0x1

    .line 383
    .line 384
    :goto_1
    move/from16 v4, v17

    .line 385
    .line 386
    move/from16 v17, v6

    .line 387
    .line 388
    goto :goto_2

    .line 389
    :cond_0
    const/16 v59, 0x0

    .line 390
    .line 391
    goto :goto_1

    .line 392
    :goto_2
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 393
    .line 394
    .line 395
    move-result-wide v5

    .line 396
    long-to-int v5, v5

    .line 397
    invoke-static {v5}, LU5/X;->e(I)LM5/A;

    .line 398
    .line 399
    .line 400
    move-result-object v60

    .line 401
    move v6, v1

    .line 402
    move/from16 v5, v18

    .line 403
    .line 404
    move/from16 v18, v0

    .line 405
    .line 406
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v0

    .line 410
    long-to-int v0, v0

    .line 411
    move/from16 v71, v5

    .line 412
    .line 413
    move/from16 v1, v19

    .line 414
    .line 415
    move/from16 v19, v4

    .line 416
    .line 417
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 418
    .line 419
    .line 420
    move-result-wide v4

    .line 421
    long-to-int v4, v4

    .line 422
    move/from16 v5, v20

    .line 423
    .line 424
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 425
    .line 426
    .line 427
    move-result-wide v63

    .line 428
    move/from16 v61, v0

    .line 429
    .line 430
    move/from16 v62, v4

    .line 431
    .line 432
    move/from16 v0, v21

    .line 433
    .line 434
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 435
    .line 436
    .line 437
    move-result-wide v4

    .line 438
    long-to-int v4, v4

    .line 439
    move/from16 v21, v1

    .line 440
    .line 441
    move/from16 v5, v22

    .line 442
    .line 443
    move/from16 v22, v0

    .line 444
    .line 445
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 446
    .line 447
    .line 448
    move-result-wide v0

    .line 449
    long-to-int v0, v0

    .line 450
    move/from16 v1, v23

    .line 451
    .line 452
    invoke-interface {v2, v1}, Lo5/c;->N(I)Z

    .line 453
    .line 454
    .line 455
    move-result v23

    .line 456
    const/16 v48, 0x0

    .line 457
    .line 458
    if-eqz v23, :cond_1

    .line 459
    .line 460
    move-object/from16 v67, v48

    .line 461
    .line 462
    :goto_3
    move/from16 v66, v0

    .line 463
    .line 464
    move/from16 v0, v24

    .line 465
    .line 466
    goto :goto_4

    .line 467
    :cond_1
    invoke-interface {v2, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v23

    .line 471
    move-object/from16 v67, v23

    .line 472
    .line 473
    goto :goto_3

    .line 474
    :goto_4
    invoke-interface {v2, v0}, Lo5/c;->N(I)Z

    .line 475
    .line 476
    .line 477
    move-result v23

    .line 478
    if-eqz v23, :cond_2

    .line 479
    .line 480
    move/from16 v65, v4

    .line 481
    .line 482
    move/from16 v23, v5

    .line 483
    .line 484
    move-object/from16 v4, v48

    .line 485
    .line 486
    goto :goto_5

    .line 487
    :cond_2
    move/from16 v65, v4

    .line 488
    .line 489
    move/from16 v23, v5

    .line 490
    .line 491
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 492
    .line 493
    .line 494
    move-result-wide v4

    .line 495
    long-to-int v4, v4

    .line 496
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    :goto_5
    if-eqz v4, :cond_4

    .line 501
    .line 502
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 503
    .line 504
    .line 505
    move-result v4

    .line 506
    if-eqz v4, :cond_3

    .line 507
    .line 508
    const/4 v4, 0x1

    .line 509
    goto :goto_6

    .line 510
    :cond_3
    const/4 v4, 0x0

    .line 511
    :goto_6
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 512
    .line 513
    .line 514
    move-result-object v48

    .line 515
    :cond_4
    move/from16 v24, v0

    .line 516
    .line 517
    move v5, v1

    .line 518
    move/from16 v4, v25

    .line 519
    .line 520
    move-object/from16 v68, v48

    .line 521
    .line 522
    goto :goto_7

    .line 523
    :catchall_0
    move-exception v0

    .line 524
    goto/16 :goto_10

    .line 525
    .line 526
    :goto_7
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 527
    .line 528
    .line 529
    move-result-wide v0

    .line 530
    long-to-int v0, v0

    .line 531
    invoke-static {v0}, LU5/X;->d(I)LM5/s;

    .line 532
    .line 533
    .line 534
    move-result-object v74

    .line 535
    move/from16 v0, v26

    .line 536
    .line 537
    invoke-interface {v2, v0}, Lo5/c;->i0(I)[B

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    invoke-static {v1}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 542
    .line 543
    .line 544
    move-result-object v73

    .line 545
    move/from16 v25, v4

    .line 546
    .line 547
    move/from16 v26, v5

    .line 548
    .line 549
    move/from16 v1, v27

    .line 550
    .line 551
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 552
    .line 553
    .line 554
    move-result-wide v4

    .line 555
    long-to-int v4, v4

    .line 556
    if-eqz v4, :cond_5

    .line 557
    .line 558
    const/16 v75, 0x1

    .line 559
    .line 560
    :goto_8
    move v5, v0

    .line 561
    move/from16 v27, v1

    .line 562
    .line 563
    move/from16 v4, v28

    .line 564
    .line 565
    goto :goto_9

    .line 566
    :cond_5
    const/16 v75, 0x0

    .line 567
    .line 568
    goto :goto_8

    .line 569
    :goto_9
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 570
    .line 571
    .line 572
    move-result-wide v0

    .line 573
    long-to-int v0, v0

    .line 574
    if-eqz v0, :cond_6

    .line 575
    .line 576
    const/16 v76, 0x1

    .line 577
    .line 578
    :goto_a
    move/from16 v28, v4

    .line 579
    .line 580
    move v1, v5

    .line 581
    move/from16 v0, v29

    .line 582
    .line 583
    goto :goto_b

    .line 584
    :cond_6
    const/16 v76, 0x0

    .line 585
    .line 586
    goto :goto_a

    .line 587
    :goto_b
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 588
    .line 589
    .line 590
    move-result-wide v4

    .line 591
    long-to-int v4, v4

    .line 592
    if-eqz v4, :cond_7

    .line 593
    .line 594
    const/16 v77, 0x1

    .line 595
    .line 596
    :goto_c
    move/from16 v29, v0

    .line 597
    .line 598
    move v5, v1

    .line 599
    move/from16 v4, v30

    .line 600
    .line 601
    goto :goto_d

    .line 602
    :cond_7
    const/16 v77, 0x0

    .line 603
    .line 604
    goto :goto_c

    .line 605
    :goto_d
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 606
    .line 607
    .line 608
    move-result-wide v0

    .line 609
    long-to-int v0, v0

    .line 610
    if-eqz v0, :cond_8

    .line 611
    .line 612
    const/16 v78, 0x1

    .line 613
    .line 614
    :goto_e
    move/from16 v0, v31

    .line 615
    .line 616
    goto :goto_f

    .line 617
    :cond_8
    const/16 v78, 0x0

    .line 618
    .line 619
    goto :goto_e

    .line 620
    :goto_f
    invoke-interface {v2, v0}, Lo5/c;->n0(I)J

    .line 621
    .line 622
    .line 623
    move-result-wide v79

    .line 624
    move/from16 v1, v32

    .line 625
    .line 626
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 627
    .line 628
    .line 629
    move-result-wide v81

    .line 630
    move/from16 v31, v0

    .line 631
    .line 632
    move/from16 v0, v33

    .line 633
    .line 634
    invoke-interface {v2, v0}, Lo5/c;->i0(I)[B

    .line 635
    .line 636
    .line 637
    move-result-object v30

    .line 638
    invoke-static/range {v30 .. v30}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 639
    .line 640
    .line 641
    move-result-object v83

    .line 642
    new-instance v48, LM5/e;

    .line 643
    .line 644
    move-object/from16 v72, v48

    .line 645
    .line 646
    invoke-direct/range {v72 .. v83}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 647
    .line 648
    .line 649
    move-object/from16 v48, v72

    .line 650
    .line 651
    new-instance v35, LU5/z;

    .line 652
    .line 653
    move/from16 v49, v14

    .line 654
    .line 655
    invoke-direct/range {v35 .. v68}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IIJIILjava/lang/String;Ljava/lang/Boolean;)V

    .line 656
    .line 657
    .line 658
    move-object/from16 v14, v35

    .line 659
    .line 660
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 661
    .line 662
    .line 663
    move/from16 v33, v0

    .line 664
    .line 665
    move/from16 v32, v1

    .line 666
    .line 667
    move/from16 v30, v4

    .line 668
    .line 669
    move v0, v15

    .line 670
    move/from16 v4, v16

    .line 671
    .line 672
    move/from16 v16, v18

    .line 673
    .line 674
    move/from16 v14, v34

    .line 675
    .line 676
    move/from16 v1, v70

    .line 677
    .line 678
    move/from16 v18, v71

    .line 679
    .line 680
    move v15, v6

    .line 681
    move/from16 v6, v17

    .line 682
    .line 683
    move/from16 v17, v19

    .line 684
    .line 685
    move/from16 v19, v21

    .line 686
    .line 687
    move/from16 v21, v22

    .line 688
    .line 689
    move/from16 v22, v23

    .line 690
    .line 691
    move/from16 v23, v26

    .line 692
    .line 693
    move/from16 v26, v5

    .line 694
    .line 695
    move/from16 v5, v69

    .line 696
    .line 697
    goto/16 :goto_0

    .line 698
    .line 699
    :cond_9
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 700
    .line 701
    .line 702
    return-object v3

    .line 703
    :goto_10
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 704
    .line 705
    .line 706
    throw v0
.end method
