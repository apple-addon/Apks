.class public final synthetic LI/a1;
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
    iput p1, p0, LI/a1;->a:I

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
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    move-object/from16 v4, p0

    .line 6
    .line 7
    iget v4, v4, LI/a1;->a:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const-string v3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>"

    .line 13
    .line 14
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Ljava/util/List;

    .line 18
    .line 19
    new-instance v3, LK1/l;

    .line 20
    .line 21
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-direct {v3, v2, v0}, LK1/l;-><init>(FF)V

    .line 42
    .line 43
    .line 44
    return-object v3

    .line 45
    :pswitch_0
    check-cast v0, Lw1/L;

    .line 46
    .line 47
    const-string v1, "$this$semantics"

    .line 48
    .line 49
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, Lw1/H;->r(Lw1/L;)V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object v0

    .line 58
    :pswitch_1
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->b(Ljava/lang/Object;)Lkotlin/Unit;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    return-object v0

    .line 63
    :pswitch_2
    check-cast v0, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->b(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    return-object v0

    .line 70
    :pswitch_3
    check-cast v0, Lm1/y0$a;

    .line 71
    .line 72
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object v0

    .line 75
    :pswitch_4
    check-cast v0, Lo5/a;

    .line 76
    .line 77
    const-string v4, "_connection"

    .line 78
    .line 79
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v4, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time"

    .line 83
    .line 84
    invoke-interface {v0, v4}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    :try_start_0
    const-string v0, "id"

    .line 89
    .line 90
    invoke-static {v4, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const-string v5, "state"

    .line 95
    .line 96
    invoke-static {v4, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    const-string v6, "worker_class_name"

    .line 101
    .line 102
    invoke-static {v4, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    const-string v7, "input_merger_class_name"

    .line 107
    .line 108
    invoke-static {v4, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    const-string v8, "input"

    .line 113
    .line 114
    invoke-static {v4, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    const-string v9, "output"

    .line 119
    .line 120
    invoke-static {v4, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    const-string v10, "initial_delay"

    .line 125
    .line 126
    invoke-static {v4, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    const-string v11, "interval_duration"

    .line 131
    .line 132
    invoke-static {v4, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    const-string v12, "flex_duration"

    .line 137
    .line 138
    invoke-static {v4, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v12

    .line 142
    const-string v13, "run_attempt_count"

    .line 143
    .line 144
    invoke-static {v4, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    const-string v14, "backoff_policy"

    .line 149
    .line 150
    invoke-static {v4, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v14

    .line 154
    const-string v15, "backoff_delay_duration"

    .line 155
    .line 156
    invoke-static {v4, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result v15

    .line 160
    const-string v1, "last_enqueue_time"

    .line 161
    .line 162
    invoke-static {v4, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    const-string v2, "minimum_retention_duration"

    .line 167
    .line 168
    invoke-static {v4, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    const-string v3, "schedule_requested_at"

    .line 173
    .line 174
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    move/from16 p0, v3

    .line 179
    .line 180
    const-string v3, "run_in_foreground"

    .line 181
    .line 182
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    move/from16 p1, v3

    .line 187
    .line 188
    const-string v3, "out_of_quota_policy"

    .line 189
    .line 190
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    move/from16 v16, v3

    .line 195
    .line 196
    const-string v3, "period_count"

    .line 197
    .line 198
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    move/from16 v17, v3

    .line 203
    .line 204
    const-string v3, "generation"

    .line 205
    .line 206
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    move/from16 v18, v3

    .line 211
    .line 212
    const-string v3, "next_schedule_time_override"

    .line 213
    .line 214
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    move/from16 v19, v3

    .line 219
    .line 220
    const-string v3, "next_schedule_time_override_generation"

    .line 221
    .line 222
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    move/from16 v20, v3

    .line 227
    .line 228
    const-string v3, "stop_reason"

    .line 229
    .line 230
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    move/from16 v21, v3

    .line 235
    .line 236
    const-string v3, "trace_tag"

    .line 237
    .line 238
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    move/from16 v22, v3

    .line 243
    .line 244
    const-string v3, "backoff_on_system_interruptions"

    .line 245
    .line 246
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    move/from16 v23, v3

    .line 251
    .line 252
    const-string v3, "required_network_type"

    .line 253
    .line 254
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    move/from16 v24, v3

    .line 259
    .line 260
    const-string v3, "required_network_request"

    .line 261
    .line 262
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    move/from16 v25, v3

    .line 267
    .line 268
    const-string v3, "requires_charging"

    .line 269
    .line 270
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    move/from16 v26, v3

    .line 275
    .line 276
    const-string v3, "requires_device_idle"

    .line 277
    .line 278
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    move/from16 v27, v3

    .line 283
    .line 284
    const-string v3, "requires_battery_not_low"

    .line 285
    .line 286
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    move/from16 v28, v3

    .line 291
    .line 292
    const-string v3, "requires_storage_not_low"

    .line 293
    .line 294
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    move/from16 v29, v3

    .line 299
    .line 300
    const-string v3, "trigger_content_update_delay"

    .line 301
    .line 302
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    move/from16 v30, v3

    .line 307
    .line 308
    const-string v3, "trigger_max_content_delay"

    .line 309
    .line 310
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    move/from16 v31, v3

    .line 315
    .line 316
    const-string v3, "content_uri_triggers"

    .line 317
    .line 318
    invoke-static {v4, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    move/from16 v32, v3

    .line 323
    .line 324
    new-instance v3, Ljava/util/ArrayList;

    .line 325
    .line 326
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 327
    .line 328
    .line 329
    :goto_0
    invoke-interface {v4}, Lo5/c;->H0()Z

    .line 330
    .line 331
    .line 332
    move-result v33

    .line 333
    if-eqz v33, :cond_9

    .line 334
    .line 335
    invoke-interface {v4, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v35

    .line 339
    move/from16 v33, v2

    .line 340
    .line 341
    move-object/from16 v68, v3

    .line 342
    .line 343
    invoke-interface {v4, v5}, Lo5/c;->n0(I)J

    .line 344
    .line 345
    .line 346
    move-result-wide v2

    .line 347
    long-to-int v2, v2

    .line 348
    invoke-static {v2}, LU5/X;->f(I)LM5/C$b;

    .line 349
    .line 350
    .line 351
    move-result-object v36

    .line 352
    invoke-interface {v4, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v37

    .line 356
    invoke-interface {v4, v7}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v38

    .line 360
    invoke-interface {v4, v8}, Lo5/c;->i0(I)[B

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    sget-object v3, Landroidx/work/b;->b:Landroidx/work/b;

    .line 365
    .line 366
    invoke-static {v2}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 367
    .line 368
    .line 369
    move-result-object v39

    .line 370
    invoke-interface {v4, v9}, Lo5/c;->i0(I)[B

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    invoke-static {v2}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 375
    .line 376
    .line 377
    move-result-object v40

    .line 378
    invoke-interface {v4, v10}, Lo5/c;->n0(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v41

    .line 382
    invoke-interface {v4, v11}, Lo5/c;->n0(I)J

    .line 383
    .line 384
    .line 385
    move-result-wide v43

    .line 386
    invoke-interface {v4, v12}, Lo5/c;->n0(I)J

    .line 387
    .line 388
    .line 389
    move-result-wide v45

    .line 390
    invoke-interface {v4, v13}, Lo5/c;->n0(I)J

    .line 391
    .line 392
    .line 393
    move-result-wide v2

    .line 394
    long-to-int v2, v2

    .line 395
    move/from16 v48, v2

    .line 396
    .line 397
    invoke-interface {v4, v14}, Lo5/c;->n0(I)J

    .line 398
    .line 399
    .line 400
    move-result-wide v2

    .line 401
    long-to-int v2, v2

    .line 402
    invoke-static {v2}, LU5/X;->c(I)LM5/a;

    .line 403
    .line 404
    .line 405
    move-result-object v49

    .line 406
    invoke-interface {v4, v15}, Lo5/c;->n0(I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v50

    .line 410
    invoke-interface {v4, v1}, Lo5/c;->n0(I)J

    .line 411
    .line 412
    .line 413
    move-result-wide v52

    .line 414
    move/from16 v2, v33

    .line 415
    .line 416
    invoke-interface {v4, v2}, Lo5/c;->n0(I)J

    .line 417
    .line 418
    .line 419
    move-result-wide v54

    .line 420
    move/from16 v3, p0

    .line 421
    .line 422
    invoke-interface {v4, v3}, Lo5/c;->n0(I)J

    .line 423
    .line 424
    .line 425
    move-result-wide v56

    .line 426
    move/from16 p0, v0

    .line 427
    .line 428
    move/from16 v33, v2

    .line 429
    .line 430
    move/from16 v0, p1

    .line 431
    .line 432
    move/from16 p1, v1

    .line 433
    .line 434
    invoke-interface {v4, v0}, Lo5/c;->n0(I)J

    .line 435
    .line 436
    .line 437
    move-result-wide v1

    .line 438
    long-to-int v1, v1

    .line 439
    if-eqz v1, :cond_0

    .line 440
    .line 441
    const/16 v58, 0x1

    .line 442
    .line 443
    :goto_1
    move/from16 v1, v16

    .line 444
    .line 445
    move/from16 v16, v3

    .line 446
    .line 447
    goto :goto_2

    .line 448
    :cond_0
    const/16 v58, 0x0

    .line 449
    .line 450
    goto :goto_1

    .line 451
    :goto_2
    invoke-interface {v4, v1}, Lo5/c;->n0(I)J

    .line 452
    .line 453
    .line 454
    move-result-wide v2

    .line 455
    long-to-int v2, v2

    .line 456
    invoke-static {v2}, LU5/X;->e(I)LM5/A;

    .line 457
    .line 458
    .line 459
    move-result-object v59

    .line 460
    move v3, v0

    .line 461
    move/from16 v2, v17

    .line 462
    .line 463
    move/from16 v17, v1

    .line 464
    .line 465
    invoke-interface {v4, v2}, Lo5/c;->n0(I)J

    .line 466
    .line 467
    .line 468
    move-result-wide v0

    .line 469
    long-to-int v0, v0

    .line 470
    move/from16 v69, v3

    .line 471
    .line 472
    move/from16 v1, v18

    .line 473
    .line 474
    move/from16 v18, v2

    .line 475
    .line 476
    invoke-interface {v4, v1}, Lo5/c;->n0(I)J

    .line 477
    .line 478
    .line 479
    move-result-wide v2

    .line 480
    long-to-int v2, v2

    .line 481
    move/from16 v3, v19

    .line 482
    .line 483
    invoke-interface {v4, v3}, Lo5/c;->n0(I)J

    .line 484
    .line 485
    .line 486
    move-result-wide v62

    .line 487
    move/from16 v60, v0

    .line 488
    .line 489
    move/from16 v19, v1

    .line 490
    .line 491
    move/from16 v61, v2

    .line 492
    .line 493
    move/from16 v0, v20

    .line 494
    .line 495
    invoke-interface {v4, v0}, Lo5/c;->n0(I)J

    .line 496
    .line 497
    .line 498
    move-result-wide v1

    .line 499
    long-to-int v1, v1

    .line 500
    move/from16 v20, v0

    .line 501
    .line 502
    move/from16 v64, v1

    .line 503
    .line 504
    move/from16 v2, v21

    .line 505
    .line 506
    invoke-interface {v4, v2}, Lo5/c;->n0(I)J

    .line 507
    .line 508
    .line 509
    move-result-wide v0

    .line 510
    long-to-int v0, v0

    .line 511
    move/from16 v1, v22

    .line 512
    .line 513
    invoke-interface {v4, v1}, Lo5/c;->N(I)Z

    .line 514
    .line 515
    .line 516
    move-result v21

    .line 517
    if-eqz v21, :cond_1

    .line 518
    .line 519
    const/16 v66, 0x0

    .line 520
    .line 521
    :goto_3
    move/from16 v65, v0

    .line 522
    .line 523
    move/from16 v0, v23

    .line 524
    .line 525
    goto :goto_4

    .line 526
    :cond_1
    invoke-interface {v4, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v21

    .line 530
    move-object/from16 v66, v21

    .line 531
    .line 532
    goto :goto_3

    .line 533
    :goto_4
    invoke-interface {v4, v0}, Lo5/c;->N(I)Z

    .line 534
    .line 535
    .line 536
    move-result v21

    .line 537
    if-eqz v21, :cond_2

    .line 538
    .line 539
    move/from16 v22, v1

    .line 540
    .line 541
    move/from16 v21, v2

    .line 542
    .line 543
    const/4 v1, 0x0

    .line 544
    goto :goto_5

    .line 545
    :cond_2
    move/from16 v22, v1

    .line 546
    .line 547
    move/from16 v21, v2

    .line 548
    .line 549
    invoke-interface {v4, v0}, Lo5/c;->n0(I)J

    .line 550
    .line 551
    .line 552
    move-result-wide v1

    .line 553
    long-to-int v1, v1

    .line 554
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    :goto_5
    if-eqz v1, :cond_4

    .line 559
    .line 560
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 561
    .line 562
    .line 563
    move-result v1

    .line 564
    if-eqz v1, :cond_3

    .line 565
    .line 566
    const/4 v1, 0x1

    .line 567
    goto :goto_6

    .line 568
    :cond_3
    const/4 v1, 0x0

    .line 569
    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    move-object/from16 v67, v1

    .line 574
    .line 575
    :goto_7
    move/from16 v23, v3

    .line 576
    .line 577
    move/from16 v1, v24

    .line 578
    .line 579
    goto :goto_8

    .line 580
    :catchall_0
    move-exception v0

    .line 581
    goto/16 :goto_11

    .line 582
    .line 583
    :cond_4
    const/16 v67, 0x0

    .line 584
    .line 585
    goto :goto_7

    .line 586
    :goto_8
    invoke-interface {v4, v1}, Lo5/c;->n0(I)J

    .line 587
    .line 588
    .line 589
    move-result-wide v2

    .line 590
    long-to-int v2, v2

    .line 591
    invoke-static {v2}, LU5/X;->d(I)LM5/s;

    .line 592
    .line 593
    .line 594
    move-result-object v72

    .line 595
    move/from16 v2, v25

    .line 596
    .line 597
    invoke-interface {v4, v2}, Lo5/c;->i0(I)[B

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    invoke-static {v3}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 602
    .line 603
    .line 604
    move-result-object v71

    .line 605
    move/from16 v24, v0

    .line 606
    .line 607
    move/from16 v25, v1

    .line 608
    .line 609
    move/from16 v3, v26

    .line 610
    .line 611
    invoke-interface {v4, v3}, Lo5/c;->n0(I)J

    .line 612
    .line 613
    .line 614
    move-result-wide v0

    .line 615
    long-to-int v0, v0

    .line 616
    if-eqz v0, :cond_5

    .line 617
    .line 618
    const/16 v73, 0x1

    .line 619
    .line 620
    :goto_9
    move/from16 v26, v2

    .line 621
    .line 622
    move/from16 v0, v27

    .line 623
    .line 624
    goto :goto_a

    .line 625
    :cond_5
    const/16 v73, 0x0

    .line 626
    .line 627
    goto :goto_9

    .line 628
    :goto_a
    invoke-interface {v4, v0}, Lo5/c;->n0(I)J

    .line 629
    .line 630
    .line 631
    move-result-wide v1

    .line 632
    long-to-int v1, v1

    .line 633
    if-eqz v1, :cond_6

    .line 634
    .line 635
    const/16 v74, 0x1

    .line 636
    .line 637
    :goto_b
    move/from16 v27, v3

    .line 638
    .line 639
    move/from16 v1, v28

    .line 640
    .line 641
    goto :goto_c

    .line 642
    :cond_6
    const/16 v74, 0x0

    .line 643
    .line 644
    goto :goto_b

    .line 645
    :goto_c
    invoke-interface {v4, v1}, Lo5/c;->n0(I)J

    .line 646
    .line 647
    .line 648
    move-result-wide v2

    .line 649
    long-to-int v2, v2

    .line 650
    if-eqz v2, :cond_7

    .line 651
    .line 652
    const/16 v75, 0x1

    .line 653
    .line 654
    :goto_d
    move v3, v0

    .line 655
    move/from16 v28, v1

    .line 656
    .line 657
    move/from16 v2, v29

    .line 658
    .line 659
    goto :goto_e

    .line 660
    :cond_7
    const/16 v75, 0x0

    .line 661
    .line 662
    goto :goto_d

    .line 663
    :goto_e
    invoke-interface {v4, v2}, Lo5/c;->n0(I)J

    .line 664
    .line 665
    .line 666
    move-result-wide v0

    .line 667
    long-to-int v0, v0

    .line 668
    if-eqz v0, :cond_8

    .line 669
    .line 670
    const/16 v76, 0x1

    .line 671
    .line 672
    :goto_f
    move/from16 v0, v30

    .line 673
    .line 674
    goto :goto_10

    .line 675
    :cond_8
    const/16 v76, 0x0

    .line 676
    .line 677
    goto :goto_f

    .line 678
    :goto_10
    invoke-interface {v4, v0}, Lo5/c;->n0(I)J

    .line 679
    .line 680
    .line 681
    move-result-wide v77

    .line 682
    move/from16 v1, v31

    .line 683
    .line 684
    invoke-interface {v4, v1}, Lo5/c;->n0(I)J

    .line 685
    .line 686
    .line 687
    move-result-wide v79

    .line 688
    move/from16 v30, v0

    .line 689
    .line 690
    move/from16 v0, v32

    .line 691
    .line 692
    invoke-interface {v4, v0}, Lo5/c;->i0(I)[B

    .line 693
    .line 694
    .line 695
    move-result-object v29

    .line 696
    invoke-static/range {v29 .. v29}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 697
    .line 698
    .line 699
    move-result-object v81

    .line 700
    new-instance v47, LM5/e;

    .line 701
    .line 702
    move-object/from16 v70, v47

    .line 703
    .line 704
    invoke-direct/range {v70 .. v81}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 705
    .line 706
    .line 707
    move-object/from16 v47, v70

    .line 708
    .line 709
    new-instance v34, LU5/z;

    .line 710
    .line 711
    invoke-direct/range {v34 .. v67}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IIJIILjava/lang/String;Ljava/lang/Boolean;)V

    .line 712
    .line 713
    .line 714
    move/from16 v32, v0

    .line 715
    .line 716
    move-object/from16 v0, v34

    .line 717
    .line 718
    move/from16 v31, v1

    .line 719
    .line 720
    move-object/from16 v1, v68

    .line 721
    .line 722
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 723
    .line 724
    .line 725
    move/from16 v0, p0

    .line 726
    .line 727
    move/from16 v29, v2

    .line 728
    .line 729
    move/from16 p0, v16

    .line 730
    .line 731
    move/from16 v16, v17

    .line 732
    .line 733
    move/from16 v17, v18

    .line 734
    .line 735
    move/from16 v18, v19

    .line 736
    .line 737
    move/from16 v19, v23

    .line 738
    .line 739
    move/from16 v23, v24

    .line 740
    .line 741
    move/from16 v24, v25

    .line 742
    .line 743
    move/from16 v25, v26

    .line 744
    .line 745
    move/from16 v26, v27

    .line 746
    .line 747
    move/from16 v2, v33

    .line 748
    .line 749
    move/from16 v27, v3

    .line 750
    .line 751
    move-object v3, v1

    .line 752
    move/from16 v1, p1

    .line 753
    .line 754
    move/from16 p1, v69

    .line 755
    .line 756
    goto/16 :goto_0

    .line 757
    .line 758
    :cond_9
    move-object v1, v3

    .line 759
    invoke-interface {v4}, Ljava/lang/AutoCloseable;->close()V

    .line 760
    .line 761
    .line 762
    return-object v1

    .line 763
    :goto_11
    invoke-interface {v4}, Ljava/lang/AutoCloseable;->close()V

    .line 764
    .line 765
    .line 766
    throw v0

    .line 767
    :pswitch_5
    check-cast v0, Ljava/lang/Boolean;

    .line 768
    .line 769
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 770
    .line 771
    .line 772
    move-result v0

    .line 773
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->c(Z)Lkotlin/Unit;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    return-object v0

    .line 778
    :pswitch_6
    check-cast v0, LO4/G;

    .line 779
    .line 780
    const-string v1, "destination"

    .line 781
    .line 782
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    iget-object v1, v0, LO4/G;->c:LO4/H;

    .line 786
    .line 787
    if-eqz v1, :cond_a

    .line 788
    .line 789
    iget-object v2, v1, LO4/H;->g:LR4/q;

    .line 790
    .line 791
    iget v2, v2, LR4/q;->c:I

    .line 792
    .line 793
    iget-object v0, v0, LO4/G;->b:LR4/o;

    .line 794
    .line 795
    iget v0, v0, LR4/o;->e:I

    .line 796
    .line 797
    if-ne v2, v0, :cond_a

    .line 798
    .line 799
    move-object v3, v1

    .line 800
    goto :goto_12

    .line 801
    :cond_a
    const/4 v3, 0x0

    .line 802
    :goto_12
    return-object v3

    .line 803
    :pswitch_7
    check-cast v0, LO4/G;

    .line 804
    .line 805
    const-string v1, "it"

    .line 806
    .line 807
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 808
    .line 809
    .line 810
    instance-of v1, v0, LO4/H;

    .line 811
    .line 812
    if-eqz v1, :cond_b

    .line 813
    .line 814
    check-cast v0, LO4/H;

    .line 815
    .line 816
    iget-object v1, v0, LO4/H;->g:LR4/q;

    .line 817
    .line 818
    iget v1, v1, LR4/q;->c:I

    .line 819
    .line 820
    invoke-virtual {v0, v1}, LO4/H;->y(I)LO4/G;

    .line 821
    .line 822
    .line 823
    move-result-object v3

    .line 824
    goto :goto_13

    .line 825
    :cond_b
    const/4 v3, 0x0

    .line 826
    :goto_13
    return-object v3

    .line 827
    :pswitch_8
    check-cast v0, LI/p;

    .line 828
    .line 829
    iget v1, v0, LI/p;->a:F

    .line 830
    .line 831
    iget v0, v0, LI/p;->b:F

    .line 832
    .line 833
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 834
    .line 835
    .line 836
    move-result v1

    .line 837
    int-to-long v1, v1

    .line 838
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 839
    .line 840
    .line 841
    move-result v0

    .line 842
    int-to-long v3, v0

    .line 843
    const/16 v0, 0x20

    .line 844
    .line 845
    shl-long v0, v1, v0

    .line 846
    .line 847
    const-wide v5, 0xffffffffL

    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    and-long v2, v3, v5

    .line 853
    .line 854
    or-long/2addr v0, v2

    .line 855
    new-instance v2, LU0/f;

    .line 856
    .line 857
    invoke-direct {v2, v0, v1}, LU0/f;-><init>(J)V

    .line 858
    .line 859
    .line 860
    return-object v2

    .line 861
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
