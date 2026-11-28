.class public final synthetic LU5/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, LU5/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/B;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 69

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LU5/B;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget v0, v0, LU5/B;->a:I

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object/from16 v0, p1

    .line 11
    .line 12
    check-cast v0, Lw1/L;

    .line 13
    .line 14
    const-string v2, "$this$semantics"

    .line 15
    .line 16
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1, v0}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object v0

    .line 25
    :pswitch_0
    move-object/from16 v0, p1

    .line 26
    .line 27
    check-cast v0, Ldb/d;

    .line 28
    .line 29
    iget-object v0, v0, Ldb/d;->a:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :pswitch_1
    move-object/from16 v0, p1

    .line 41
    .line 42
    check-cast v0, Lo5/a;

    .line 43
    .line 44
    const-string v2, "_connection"

    .line 45
    .line 46
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v2, "SELECT * FROM workspec WHERE id=?"

    .line 50
    .line 51
    invoke-interface {v0, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const/4 v0, 0x1

    .line 56
    :try_start_0
    invoke-interface {v2, v0, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v1, "id"

    .line 60
    .line 61
    invoke-static {v2, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const-string v3, "state"

    .line 66
    .line 67
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const-string v4, "worker_class_name"

    .line 72
    .line 73
    invoke-static {v2, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const-string v5, "input_merger_class_name"

    .line 78
    .line 79
    invoke-static {v2, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    const-string v6, "input"

    .line 84
    .line 85
    invoke-static {v2, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    const-string v7, "output"

    .line 90
    .line 91
    invoke-static {v2, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    const-string v8, "initial_delay"

    .line 96
    .line 97
    invoke-static {v2, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    const-string v9, "interval_duration"

    .line 102
    .line 103
    invoke-static {v2, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    const-string v10, "flex_duration"

    .line 108
    .line 109
    invoke-static {v2, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    const-string v11, "run_attempt_count"

    .line 114
    .line 115
    invoke-static {v2, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v11

    .line 119
    const-string v12, "backoff_policy"

    .line 120
    .line 121
    invoke-static {v2, v12}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    const-string v13, "backoff_delay_duration"

    .line 126
    .line 127
    invoke-static {v2, v13}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v13

    .line 131
    const-string v14, "last_enqueue_time"

    .line 132
    .line 133
    invoke-static {v2, v14}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v14

    .line 137
    const-string v15, "minimum_retention_duration"

    .line 138
    .line 139
    invoke-static {v2, v15}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v15

    .line 143
    const-string v0, "schedule_requested_at"

    .line 144
    .line 145
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    move/from16 p1, v0

    .line 150
    .line 151
    const-string v0, "run_in_foreground"

    .line 152
    .line 153
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    move/from16 v16, v0

    .line 158
    .line 159
    const-string v0, "out_of_quota_policy"

    .line 160
    .line 161
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    move/from16 v17, v0

    .line 166
    .line 167
    const-string v0, "period_count"

    .line 168
    .line 169
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    move/from16 v18, v0

    .line 174
    .line 175
    const-string v0, "generation"

    .line 176
    .line 177
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    move/from16 v19, v0

    .line 182
    .line 183
    const-string v0, "next_schedule_time_override"

    .line 184
    .line 185
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    move/from16 v20, v0

    .line 190
    .line 191
    const-string v0, "next_schedule_time_override_generation"

    .line 192
    .line 193
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    move/from16 v21, v0

    .line 198
    .line 199
    const-string v0, "stop_reason"

    .line 200
    .line 201
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    move/from16 v22, v0

    .line 206
    .line 207
    const-string v0, "trace_tag"

    .line 208
    .line 209
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    move/from16 v23, v0

    .line 214
    .line 215
    const-string v0, "backoff_on_system_interruptions"

    .line 216
    .line 217
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    move/from16 v24, v0

    .line 222
    .line 223
    const-string v0, "required_network_type"

    .line 224
    .line 225
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    move/from16 v25, v0

    .line 230
    .line 231
    const-string v0, "required_network_request"

    .line 232
    .line 233
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    move/from16 v26, v0

    .line 238
    .line 239
    const-string v0, "requires_charging"

    .line 240
    .line 241
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    move/from16 v27, v0

    .line 246
    .line 247
    const-string v0, "requires_device_idle"

    .line 248
    .line 249
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    move/from16 v28, v0

    .line 254
    .line 255
    const-string v0, "requires_battery_not_low"

    .line 256
    .line 257
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    move/from16 v29, v0

    .line 262
    .line 263
    const-string v0, "requires_storage_not_low"

    .line 264
    .line 265
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    move/from16 v30, v0

    .line 270
    .line 271
    const-string v0, "trigger_content_update_delay"

    .line 272
    .line 273
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    move/from16 v31, v0

    .line 278
    .line 279
    const-string v0, "trigger_max_content_delay"

    .line 280
    .line 281
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    move/from16 v32, v0

    .line 286
    .line 287
    const-string v0, "content_uri_triggers"

    .line 288
    .line 289
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 294
    .line 295
    .line 296
    move-result v33

    .line 297
    const/16 v34, 0x0

    .line 298
    .line 299
    if-eqz v33, :cond_9

    .line 300
    .line 301
    invoke-interface {v2, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v36

    .line 305
    move/from16 v33, v0

    .line 306
    .line 307
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 308
    .line 309
    .line 310
    move-result-wide v0

    .line 311
    long-to-int v0, v0

    .line 312
    invoke-static {v0}, LU5/X;->f(I)LM5/C$b;

    .line 313
    .line 314
    .line 315
    move-result-object v37

    .line 316
    invoke-interface {v2, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v38

    .line 320
    invoke-interface {v2, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v39

    .line 324
    invoke-interface {v2, v6}, Lo5/c;->i0(I)[B

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    sget-object v1, Landroidx/work/b;->b:Landroidx/work/b;

    .line 329
    .line 330
    invoke-static {v0}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 331
    .line 332
    .line 333
    move-result-object v40

    .line 334
    invoke-interface {v2, v7}, Lo5/c;->i0(I)[B

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-static {v0}, Landroidx/work/b$b;->a([B)Landroidx/work/b;

    .line 339
    .line 340
    .line 341
    move-result-object v41

    .line 342
    invoke-interface {v2, v8}, Lo5/c;->n0(I)J

    .line 343
    .line 344
    .line 345
    move-result-wide v42

    .line 346
    invoke-interface {v2, v9}, Lo5/c;->n0(I)J

    .line 347
    .line 348
    .line 349
    move-result-wide v44

    .line 350
    invoke-interface {v2, v10}, Lo5/c;->n0(I)J

    .line 351
    .line 352
    .line 353
    move-result-wide v46

    .line 354
    invoke-interface {v2, v11}, Lo5/c;->n0(I)J

    .line 355
    .line 356
    .line 357
    move-result-wide v0

    .line 358
    long-to-int v0, v0

    .line 359
    invoke-interface {v2, v12}, Lo5/c;->n0(I)J

    .line 360
    .line 361
    .line 362
    move-result-wide v3

    .line 363
    long-to-int v1, v3

    .line 364
    invoke-static {v1}, LU5/X;->c(I)LM5/a;

    .line 365
    .line 366
    .line 367
    move-result-object v50

    .line 368
    invoke-interface {v2, v13}, Lo5/c;->n0(I)J

    .line 369
    .line 370
    .line 371
    move-result-wide v51

    .line 372
    invoke-interface {v2, v14}, Lo5/c;->n0(I)J

    .line 373
    .line 374
    .line 375
    move-result-wide v53

    .line 376
    invoke-interface {v2, v15}, Lo5/c;->n0(I)J

    .line 377
    .line 378
    .line 379
    move-result-wide v55

    .line 380
    move/from16 v1, p1

    .line 381
    .line 382
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 383
    .line 384
    .line 385
    move-result-wide v57

    .line 386
    move/from16 v1, v16

    .line 387
    .line 388
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 389
    .line 390
    .line 391
    move-result-wide v3

    .line 392
    long-to-int v1, v3

    .line 393
    const/4 v3, 0x0

    .line 394
    if-eqz v1, :cond_0

    .line 395
    .line 396
    const/16 v59, 0x1

    .line 397
    .line 398
    :goto_0
    move/from16 v1, v17

    .line 399
    .line 400
    goto :goto_1

    .line 401
    :cond_0
    move/from16 v59, v3

    .line 402
    .line 403
    goto :goto_0

    .line 404
    :goto_1
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 405
    .line 406
    .line 407
    move-result-wide v4

    .line 408
    long-to-int v1, v4

    .line 409
    invoke-static {v1}, LU5/X;->e(I)LM5/A;

    .line 410
    .line 411
    .line 412
    move-result-object v60

    .line 413
    move/from16 v1, v18

    .line 414
    .line 415
    invoke-interface {v2, v1}, Lo5/c;->n0(I)J

    .line 416
    .line 417
    .line 418
    move-result-wide v4

    .line 419
    long-to-int v1, v4

    .line 420
    move/from16 v4, v19

    .line 421
    .line 422
    invoke-interface {v2, v4}, Lo5/c;->n0(I)J

    .line 423
    .line 424
    .line 425
    move-result-wide v4

    .line 426
    long-to-int v4, v4

    .line 427
    move/from16 v5, v20

    .line 428
    .line 429
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 430
    .line 431
    .line 432
    move-result-wide v63

    .line 433
    move/from16 v5, v21

    .line 434
    .line 435
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 436
    .line 437
    .line 438
    move-result-wide v5

    .line 439
    long-to-int v5, v5

    .line 440
    move/from16 v6, v22

    .line 441
    .line 442
    invoke-interface {v2, v6}, Lo5/c;->n0(I)J

    .line 443
    .line 444
    .line 445
    move-result-wide v6

    .line 446
    long-to-int v6, v6

    .line 447
    move/from16 v7, v23

    .line 448
    .line 449
    invoke-interface {v2, v7}, Lo5/c;->N(I)Z

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    if-eqz v8, :cond_1

    .line 454
    .line 455
    move-object/from16 v67, v34

    .line 456
    .line 457
    :goto_2
    move/from16 v7, v24

    .line 458
    .line 459
    goto :goto_3

    .line 460
    :cond_1
    invoke-interface {v2, v7}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    move-object/from16 v67, v7

    .line 465
    .line 466
    goto :goto_2

    .line 467
    :goto_3
    invoke-interface {v2, v7}, Lo5/c;->N(I)Z

    .line 468
    .line 469
    .line 470
    move-result v8

    .line 471
    if-eqz v8, :cond_2

    .line 472
    .line 473
    move-object/from16 v7, v34

    .line 474
    .line 475
    goto :goto_4

    .line 476
    :cond_2
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 477
    .line 478
    .line 479
    move-result-wide v7

    .line 480
    long-to-int v7, v7

    .line 481
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 482
    .line 483
    .line 484
    move-result-object v7

    .line 485
    :goto_4
    if-eqz v7, :cond_4

    .line 486
    .line 487
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 488
    .line 489
    .line 490
    move-result v7

    .line 491
    if-eqz v7, :cond_3

    .line 492
    .line 493
    const/4 v7, 0x1

    .line 494
    goto :goto_5

    .line 495
    :cond_3
    move v7, v3

    .line 496
    :goto_5
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 497
    .line 498
    .line 499
    move-result-object v34

    .line 500
    :cond_4
    move/from16 v7, v25

    .line 501
    .line 502
    move-object/from16 v68, v34

    .line 503
    .line 504
    goto :goto_6

    .line 505
    :catchall_0
    move-exception v0

    .line 506
    goto/16 :goto_f

    .line 507
    .line 508
    :goto_6
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 509
    .line 510
    .line 511
    move-result-wide v7

    .line 512
    long-to-int v7, v7

    .line 513
    invoke-static {v7}, LU5/X;->d(I)LM5/s;

    .line 514
    .line 515
    .line 516
    move-result-object v10

    .line 517
    move/from16 v7, v26

    .line 518
    .line 519
    invoke-interface {v2, v7}, Lo5/c;->i0(I)[B

    .line 520
    .line 521
    .line 522
    move-result-object v7

    .line 523
    invoke-static {v7}, LU5/X;->j([B)Landroidx/work/impl/utils/h;

    .line 524
    .line 525
    .line 526
    move-result-object v9

    .line 527
    move/from16 v7, v27

    .line 528
    .line 529
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 530
    .line 531
    .line 532
    move-result-wide v7

    .line 533
    long-to-int v7, v7

    .line 534
    if-eqz v7, :cond_5

    .line 535
    .line 536
    const/4 v11, 0x1

    .line 537
    :goto_7
    move/from16 v7, v28

    .line 538
    .line 539
    goto :goto_8

    .line 540
    :cond_5
    move v11, v3

    .line 541
    goto :goto_7

    .line 542
    :goto_8
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 543
    .line 544
    .line 545
    move-result-wide v7

    .line 546
    long-to-int v7, v7

    .line 547
    if-eqz v7, :cond_6

    .line 548
    .line 549
    const/4 v12, 0x1

    .line 550
    :goto_9
    move/from16 v7, v29

    .line 551
    .line 552
    goto :goto_a

    .line 553
    :cond_6
    move v12, v3

    .line 554
    goto :goto_9

    .line 555
    :goto_a
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 556
    .line 557
    .line 558
    move-result-wide v7

    .line 559
    long-to-int v7, v7

    .line 560
    if-eqz v7, :cond_7

    .line 561
    .line 562
    const/4 v13, 0x1

    .line 563
    :goto_b
    move/from16 v7, v30

    .line 564
    .line 565
    goto :goto_c

    .line 566
    :cond_7
    move v13, v3

    .line 567
    goto :goto_b

    .line 568
    :goto_c
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 569
    .line 570
    .line 571
    move-result-wide v7

    .line 572
    long-to-int v7, v7

    .line 573
    if-eqz v7, :cond_8

    .line 574
    .line 575
    const/4 v14, 0x1

    .line 576
    :goto_d
    move/from16 v3, v31

    .line 577
    .line 578
    goto :goto_e

    .line 579
    :cond_8
    move v14, v3

    .line 580
    goto :goto_d

    .line 581
    :goto_e
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 582
    .line 583
    .line 584
    move-result-wide v15

    .line 585
    move/from16 v3, v32

    .line 586
    .line 587
    invoke-interface {v2, v3}, Lo5/c;->n0(I)J

    .line 588
    .line 589
    .line 590
    move-result-wide v17

    .line 591
    move/from16 v3, v33

    .line 592
    .line 593
    invoke-interface {v2, v3}, Lo5/c;->i0(I)[B

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    invoke-static {v3}, LU5/X;->a([B)Ljava/util/LinkedHashSet;

    .line 598
    .line 599
    .line 600
    move-result-object v19

    .line 601
    new-instance v48, LM5/e;

    .line 602
    .line 603
    move-object/from16 v8, v48

    .line 604
    .line 605
    invoke-direct/range {v8 .. v19}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 606
    .line 607
    .line 608
    move-object/from16 v48, v8

    .line 609
    .line 610
    new-instance v35, LU5/z;

    .line 611
    .line 612
    move/from16 v49, v0

    .line 613
    .line 614
    move/from16 v61, v1

    .line 615
    .line 616
    move/from16 v62, v4

    .line 617
    .line 618
    move/from16 v65, v5

    .line 619
    .line 620
    move/from16 v66, v6

    .line 621
    .line 622
    invoke-direct/range {v35 .. v68}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IIJIILjava/lang/String;Ljava/lang/Boolean;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 623
    .line 624
    .line 625
    move-object/from16 v34, v35

    .line 626
    .line 627
    :cond_9
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 628
    .line 629
    .line 630
    return-object v34

    .line 631
    :goto_f
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 632
    .line 633
    .line 634
    throw v0

    .line 635
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
