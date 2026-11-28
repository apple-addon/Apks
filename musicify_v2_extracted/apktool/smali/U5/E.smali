.class public final synthetic LU5/E;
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LU5/E;->a:I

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
    iget v0, v0, LU5/E;->a:I

    .line 4
    .line 5
    move-object/from16 v1, p1

    .line 6
    .line 7
    check-cast v1, Lo5/a;

    .line 8
    .line 9
    const-string v2, "_connection"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))"

    .line 15
    .line 16
    invoke-interface {v1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    int-to-long v2, v0

    .line 21
    const/4 v0, 0x1

    .line 22
    :try_start_0
    invoke-interface {v1, v0, v2, v3}, Lo5/c;->y(IJ)V

    .line 23
    .line 24
    .line 25
    const-string v2, "id"

    .line 26
    .line 27
    invoke-static {v1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const-string v3, "state"

    .line 32
    .line 33
    invoke-static {v1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const-string v4, "worker_class_name"

    .line 38
    .line 39
    invoke-static {v1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    const-string v5, "input_merger_class_name"

    .line 44
    .line 45
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    const-string v6, "input"

    .line 50
    .line 51
    invoke-static {v1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    const-string v7, "output"

    .line 56
    .line 57
    invoke-static {v1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    const-string v8, "initial_delay"

    .line 62
    .line 63
    invoke-static {v1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    const-string v9, "interval_duration"

    .line 68
    .line 69
    invoke-static {v1, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    const-string v10, "flex_duration"

    .line 74
    .line 75
    invoke-static {v1, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    const-string v11, "run_attempt_count"

    .line 80
    .line 81
    invoke-static {v1, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    const-string v12, "backoff_policy"

    .line 86
    .line 87
    invoke-static {v1, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    const-string v13, "backoff_delay_duration"

    .line 92
    .line 93
    invoke-static {v1, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result v13

    .line 97
    const-string v14, "last_enqueue_time"

    .line 98
    .line 99
    invoke-static {v1, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    const-string v15, "minimum_retention_duration"

    .line 104
    .line 105
    invoke-static {v1, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v15

    .line 109
    const-string v0, "schedule_requested_at"

    .line 110
    .line 111
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    move/from16 p1, v0

    .line 116
    .line 117
    const-string v0, "run_in_foreground"

    .line 118
    .line 119
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    move/from16 v16, v0

    .line 124
    .line 125
    const-string v0, "out_of_quota_policy"

    .line 126
    .line 127
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    move/from16 v17, v0

    .line 132
    .line 133
    const-string v0, "period_count"

    .line 134
    .line 135
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    move/from16 v18, v0

    .line 140
    .line 141
    const-string v0, "generation"

    .line 142
    .line 143
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    move/from16 v19, v0

    .line 148
    .line 149
    const-string v0, "next_schedule_time_override"

    .line 150
    .line 151
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    move/from16 v20, v0

    .line 156
    .line 157
    const-string v0, "next_schedule_time_override_generation"

    .line 158
    .line 159
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    move/from16 v21, v0

    .line 164
    .line 165
    const-string v0, "stop_reason"

    .line 166
    .line 167
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    move/from16 v22, v0

    .line 172
    .line 173
    const-string v0, "trace_tag"

    .line 174
    .line 175
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    move/from16 v23, v0

    .line 180
    .line 181
    const-string v0, "backoff_on_system_interruptions"

    .line 182
    .line 183
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    move/from16 v24, v0

    .line 188
    .line 189
    const-string v0, "required_network_type"

    .line 190
    .line 191
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    move/from16 v25, v0

    .line 196
    .line 197
    const-string v0, "required_network_request"

    .line 198
    .line 199
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    move/from16 v26, v0

    .line 204
    .line 205
    const-string v0, "requires_charging"

    .line 206
    .line 207
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    move/from16 v27, v0

    .line 212
    .line 213
    const-string v0, "requires_device_idle"

    .line 214
    .line 215
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    move/from16 v28, v0

    .line 220
    .line 221
    const-string v0, "requires_battery_not_low"

    .line 222
    .line 223
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    move/from16 v29, v0

    .line 228
    .line 229
    const-string v0, "requires_storage_not_low"

    .line 230
    .line 231
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    move/from16 v30, v0

    .line 236
    .line 237
    const-string v0, "trigger_content_update_delay"

    .line 238
    .line 239
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    move/from16 v31, v0

    .line 244
    .line 245
    const-string v0, "trigger_max_content_delay"

    .line 246
    .line 247
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    move/from16 v32, v0

    .line 252
    .line 253
    const-string v0, "content_uri_triggers"

    .line 254
    .line 255
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    move/from16 v33, v0

    .line 260
    .line 261
    new-instance v0, Ljava/util/ArrayList;

    .line 262
    .line 263
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 264
    .line 265
    .line 266
    :goto_0
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 267
    .line 268
    .line 269
    move-result v34

    .line 270
    if-eqz v34, :cond_9

    .line 271
    .line 272
    invoke-interface {v1, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v36

    .line 276
    move/from16 v34, v14

    .line 277
    .line 278
    move/from16 v69, v15

    .line 279
    .line 280
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 281
    .line 282
    .line 283
    move-result-wide v14

    .line 284
    long-to-int v14, v14

    .line 285
    invoke-static {v14}, LU5/X;->f(I)LM5/C$b;

    .line 286
    .line 287
    .line 288
    move-result-object v37

    .line 289
    invoke-interface {v1, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v38

    .line 293
    invoke-interface {v1, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v39

    .line 297
    invoke-interface {v1, v6}, Lo5/c;->i0(I)[B

    .line 298
    .line 299
    .line 300
    move-result-object v14

    .line 301
    sget-object v15, Landroidx/work/b;->b:Landroidx/work/b;

    .line 302
    .line 303
    invoke-static {v14}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 304
    .line 305
    .line 306
    move-result-object v40

    .line 307
    invoke-interface {v1, v7}, Lo5/c;->i0(I)[B

    .line 308
    .line 309
    .line 310
    move-result-object v14

    .line 311
    invoke-static {v14}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 312
    .line 313
    .line 314
    move-result-object v41

    .line 315
    invoke-interface {v1, v8}, Lo5/c;->n0(I)J

    .line 316
    .line 317
    .line 318
    move-result-wide v42

    .line 319
    invoke-interface {v1, v9}, Lo5/c;->n0(I)J

    .line 320
    .line 321
    .line 322
    move-result-wide v44

    .line 323
    invoke-interface {v1, v10}, Lo5/c;->n0(I)J

    .line 324
    .line 325
    .line 326
    move-result-wide v46

    .line 327
    invoke-interface {v1, v11}, Lo5/c;->n0(I)J

    .line 328
    .line 329
    .line 330
    move-result-wide v14

    .line 331
    long-to-int v14, v14

    .line 332
    move v15, v2

    .line 333
    move/from16 v70, v3

    .line 334
    .line 335
    invoke-interface {v1, v12}, Lo5/c;->n0(I)J

    .line 336
    .line 337
    .line 338
    move-result-wide v2

    .line 339
    long-to-int v2, v2

    .line 340
    invoke-static {v2}, LU5/X;->c(I)LM5/a;

    .line 341
    .line 342
    .line 343
    move-result-object v50

    .line 344
    invoke-interface {v1, v13}, Lo5/c;->n0(I)J

    .line 345
    .line 346
    .line 347
    move-result-wide v51

    .line 348
    move/from16 v2, v34

    .line 349
    .line 350
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 351
    .line 352
    .line 353
    move-result-wide v53

    .line 354
    move/from16 v3, v69

    .line 355
    .line 356
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 357
    .line 358
    .line 359
    move-result-wide v55

    .line 360
    move/from16 v34, v2

    .line 361
    .line 362
    move/from16 v2, p1

    .line 363
    .line 364
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 365
    .line 366
    .line 367
    move-result-wide v57

    .line 368
    move/from16 p1, v2

    .line 369
    .line 370
    move/from16 v69, v3

    .line 371
    .line 372
    move/from16 v2, v16

    .line 373
    .line 374
    move/from16 v16, v4

    .line 375
    .line 376
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 377
    .line 378
    .line 379
    move-result-wide v3

    .line 380
    long-to-int v3, v3

    .line 381
    if-eqz v3, :cond_0

    .line 382
    .line 383
    const/16 v59, 0x1

    .line 384
    .line 385
    :goto_1
    move/from16 v3, v17

    .line 386
    .line 387
    move/from16 v17, v5

    .line 388
    .line 389
    goto :goto_2

    .line 390
    :cond_0
    const/16 v59, 0x0

    .line 391
    .line 392
    goto :goto_1

    .line 393
    :goto_2
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 394
    .line 395
    .line 396
    move-result-wide v4

    .line 397
    long-to-int v4, v4

    .line 398
    invoke-static {v4}, LU5/X;->e(I)LM5/A;

    .line 399
    .line 400
    .line 401
    move-result-object v60

    .line 402
    move v5, v2

    .line 403
    move/from16 v4, v18

    .line 404
    .line 405
    move/from16 v18, v3

    .line 406
    .line 407
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 408
    .line 409
    .line 410
    move-result-wide v2

    .line 411
    long-to-int v2, v2

    .line 412
    move/from16 v71, v5

    .line 413
    .line 414
    move/from16 v3, v19

    .line 415
    .line 416
    move/from16 v19, v4

    .line 417
    .line 418
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 419
    .line 420
    .line 421
    move-result-wide v4

    .line 422
    long-to-int v4, v4

    .line 423
    move/from16 v5, v20

    .line 424
    .line 425
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 426
    .line 427
    .line 428
    move-result-wide v63

    .line 429
    move/from16 v61, v2

    .line 430
    .line 431
    move/from16 v20, v3

    .line 432
    .line 433
    move/from16 v62, v4

    .line 434
    .line 435
    move/from16 v2, v21

    .line 436
    .line 437
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 438
    .line 439
    .line 440
    move-result-wide v3

    .line 441
    long-to-int v3, v3

    .line 442
    move/from16 v21, v2

    .line 443
    .line 444
    move/from16 v65, v3

    .line 445
    .line 446
    move/from16 v4, v22

    .line 447
    .line 448
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 449
    .line 450
    .line 451
    move-result-wide v2

    .line 452
    long-to-int v2, v2

    .line 453
    move/from16 v3, v23

    .line 454
    .line 455
    invoke-interface {v1, v3}, Lo5/c;->N(I)Z

    .line 456
    .line 457
    .line 458
    move-result v22

    .line 459
    const/16 v23, 0x0

    .line 460
    .line 461
    if-eqz v22, :cond_1

    .line 462
    .line 463
    move-object/from16 v67, v23

    .line 464
    .line 465
    :goto_3
    move/from16 v66, v2

    .line 466
    .line 467
    move/from16 v2, v24

    .line 468
    .line 469
    goto :goto_4

    .line 470
    :cond_1
    invoke-interface {v1, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v22

    .line 474
    move-object/from16 v67, v22

    .line 475
    .line 476
    goto :goto_3

    .line 477
    :goto_4
    invoke-interface {v1, v2}, Lo5/c;->N(I)Z

    .line 478
    .line 479
    .line 480
    move-result v22

    .line 481
    if-eqz v22, :cond_2

    .line 482
    .line 483
    move/from16 v24, v3

    .line 484
    .line 485
    move/from16 v22, v4

    .line 486
    .line 487
    move-object/from16 v3, v23

    .line 488
    .line 489
    goto :goto_5

    .line 490
    :cond_2
    move/from16 v24, v3

    .line 491
    .line 492
    move/from16 v22, v4

    .line 493
    .line 494
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 495
    .line 496
    .line 497
    move-result-wide v3

    .line 498
    long-to-int v3, v3

    .line 499
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    :goto_5
    if-eqz v3, :cond_4

    .line 504
    .line 505
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 506
    .line 507
    .line 508
    move-result v3

    .line 509
    if-eqz v3, :cond_3

    .line 510
    .line 511
    const/4 v3, 0x1

    .line 512
    goto :goto_6

    .line 513
    :cond_3
    const/4 v3, 0x0

    .line 514
    :goto_6
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 515
    .line 516
    .line 517
    move-result-object v23

    .line 518
    :cond_4
    move-object/from16 v68, v23

    .line 519
    .line 520
    move/from16 v3, v25

    .line 521
    .line 522
    move/from16 v23, v5

    .line 523
    .line 524
    goto :goto_7

    .line 525
    :catchall_0
    move-exception v0

    .line 526
    goto/16 :goto_10

    .line 527
    .line 528
    :goto_7
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 529
    .line 530
    .line 531
    move-result-wide v4

    .line 532
    long-to-int v4, v4

    .line 533
    invoke-static {v4}, LU5/X;->d(I)LM5/s;

    .line 534
    .line 535
    .line 536
    move-result-object v74

    .line 537
    move/from16 v4, v26

    .line 538
    .line 539
    invoke-interface {v1, v4}, Lo5/c;->i0(I)[B

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    invoke-static {v5}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 544
    .line 545
    .line 546
    move-result-object v73

    .line 547
    move/from16 v25, v2

    .line 548
    .line 549
    move/from16 v26, v3

    .line 550
    .line 551
    move/from16 v5, v27

    .line 552
    .line 553
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 554
    .line 555
    .line 556
    move-result-wide v2

    .line 557
    long-to-int v2, v2

    .line 558
    if-eqz v2, :cond_5

    .line 559
    .line 560
    const/16 v75, 0x1

    .line 561
    .line 562
    :goto_8
    move/from16 v27, v4

    .line 563
    .line 564
    move/from16 v2, v28

    .line 565
    .line 566
    goto :goto_9

    .line 567
    :cond_5
    const/16 v75, 0x0

    .line 568
    .line 569
    goto :goto_8

    .line 570
    :goto_9
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 571
    .line 572
    .line 573
    move-result-wide v3

    .line 574
    long-to-int v3, v3

    .line 575
    if-eqz v3, :cond_6

    .line 576
    .line 577
    const/16 v76, 0x1

    .line 578
    .line 579
    :goto_a
    move/from16 v28, v5

    .line 580
    .line 581
    move/from16 v3, v29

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
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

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
    move v5, v2

    .line 597
    move/from16 v29, v3

    .line 598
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
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 606
    .line 607
    .line 608
    move-result-wide v2

    .line 609
    long-to-int v2, v2

    .line 610
    if-eqz v2, :cond_8

    .line 611
    .line 612
    const/16 v78, 0x1

    .line 613
    .line 614
    :goto_e
    move/from16 v2, v31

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
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 621
    .line 622
    .line 623
    move-result-wide v79

    .line 624
    move/from16 v3, v32

    .line 625
    .line 626
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 627
    .line 628
    .line 629
    move-result-wide v81

    .line 630
    move/from16 v31, v2

    .line 631
    .line 632
    move/from16 v2, v33

    .line 633
    .line 634
    invoke-interface {v1, v2}, Lo5/c;->i0(I)[B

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
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 661
    .line 662
    .line 663
    move/from16 v14, v28

    .line 664
    .line 665
    move/from16 v28, v5

    .line 666
    .line 667
    move/from16 v5, v17

    .line 668
    .line 669
    move/from16 v17, v18

    .line 670
    .line 671
    move/from16 v18, v19

    .line 672
    .line 673
    move/from16 v19, v20

    .line 674
    .line 675
    move/from16 v20, v23

    .line 676
    .line 677
    move/from16 v23, v24

    .line 678
    .line 679
    move/from16 v24, v25

    .line 680
    .line 681
    move/from16 v25, v26

    .line 682
    .line 683
    move/from16 v26, v27

    .line 684
    .line 685
    move/from16 v27, v14

    .line 686
    .line 687
    move/from16 v33, v2

    .line 688
    .line 689
    move/from16 v32, v3

    .line 690
    .line 691
    move/from16 v30, v4

    .line 692
    .line 693
    move v2, v15

    .line 694
    move/from16 v4, v16

    .line 695
    .line 696
    move/from16 v14, v34

    .line 697
    .line 698
    move/from16 v15, v69

    .line 699
    .line 700
    move/from16 v3, v70

    .line 701
    .line 702
    move/from16 v16, v71

    .line 703
    .line 704
    goto/16 :goto_0

    .line 705
    .line 706
    :cond_9
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 707
    .line 708
    .line 709
    return-object v0

    .line 710
    :goto_10
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 711
    .line 712
    .line 713
    throw v0
.end method
