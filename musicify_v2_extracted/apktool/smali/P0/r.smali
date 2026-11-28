.class public final LP0/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/view/ViewStructure;Lw1/s;Landroid/view/autofill/AutofillId;Ljava/lang/String;Lx1/d;)V
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 4
    .line 5
    sget-object v1, Lw1/p;->a:Lw1/K;

    .line 6
    .line 7
    invoke-interface/range {p1 .. p1}, Lw1/s;->u()Lw1/q;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v7, 0x2

    .line 12
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/16 v10, 0x8

    .line 18
    .line 19
    const/4 v13, 0x1

    .line 20
    if-eqz v1, :cond_15

    .line 21
    .line 22
    iget-object v1, v1, Lw1/q;->a:LF/K;

    .line 23
    .line 24
    if-eqz v1, :cond_15

    .line 25
    .line 26
    iget-object v14, v1, LF/V;->b:[Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v15, v1, LF/V;->c:[Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v1, v1, LF/V;->a:[J

    .line 31
    .line 32
    const-wide/16 v16, 0x80

    .line 33
    .line 34
    array-length v2, v1

    .line 35
    sub-int/2addr v2, v7

    .line 36
    if-ltz v2, :cond_13

    .line 37
    .line 38
    move/from16 v27, v13

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    const/16 v18, 0x0

    .line 42
    .line 43
    const/16 v19, 0x0

    .line 44
    .line 45
    const/16 v20, 0x0

    .line 46
    .line 47
    const/16 v21, 0x0

    .line 48
    .line 49
    const/16 v22, 0x0

    .line 50
    .line 51
    const/16 v23, 0x0

    .line 52
    .line 53
    const/16 v24, 0x0

    .line 54
    .line 55
    const/16 v25, 0x0

    .line 56
    .line 57
    const/16 v26, 0x0

    .line 58
    .line 59
    const/16 v28, 0x0

    .line 60
    .line 61
    const-wide/16 v29, 0xff

    .line 62
    .line 63
    :goto_0
    aget-wide v4, v1, v3

    .line 64
    .line 65
    move/from16 v32, v7

    .line 66
    .line 67
    const/16 v31, 0x7

    .line 68
    .line 69
    not-long v6, v4

    .line 70
    shl-long v6, v6, v31

    .line 71
    .line 72
    and-long/2addr v6, v4

    .line 73
    and-long/2addr v6, v8

    .line 74
    cmp-long v6, v6, v8

    .line 75
    .line 76
    if-eqz v6, :cond_12

    .line 77
    .line 78
    sub-int v6, v3, v2

    .line 79
    .line 80
    not-int v6, v6

    .line 81
    ushr-int/lit8 v6, v6, 0x1f

    .line 82
    .line 83
    rsub-int/lit8 v6, v6, 0x8

    .line 84
    .line 85
    const/4 v7, 0x0

    .line 86
    :goto_1
    if-ge v7, v6, :cond_11

    .line 87
    .line 88
    and-long v33, v4, v29

    .line 89
    .line 90
    cmp-long v33, v33, v16

    .line 91
    .line 92
    if-gez v33, :cond_f

    .line 93
    .line 94
    shl-int/lit8 v33, v3, 0x3

    .line 95
    .line 96
    add-int v33, v33, v7

    .line 97
    .line 98
    aget-object v34, v14, v33

    .line 99
    .line 100
    move-wide/from16 v35, v8

    .line 101
    .line 102
    aget-object v8, v15, v33

    .line 103
    .line 104
    move-object/from16 v9, v34

    .line 105
    .line 106
    check-cast v9, Lw1/K;

    .line 107
    .line 108
    sget-object v11, Lw1/D;->r:Lw1/K;

    .line 109
    .line 110
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-eqz v11, :cond_0

    .line 115
    .line 116
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType"

    .line 117
    .line 118
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    move-object/from16 v18, v8

    .line 122
    .line 123
    check-cast v18, LP0/m;

    .line 124
    .line 125
    goto/16 :goto_2

    .line 126
    .line 127
    :cond_0
    sget-object v11, Lw1/D;->a:Lw1/K;

    .line 128
    .line 129
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    if-eqz v11, :cond_1

    .line 134
    .line 135
    const-string v9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 136
    .line 137
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    check-cast v8, Ljava/util/List;

    .line 141
    .line 142
    invoke-static {v8}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    check-cast v8, Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v8, :cond_10

    .line 149
    .line 150
    invoke-virtual {v0, v8}, Landroid/view/ViewStructure;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_2

    .line 154
    .line 155
    :cond_1
    sget-object v11, Lw1/D;->q:Lw1/K;

    .line 156
    .line 157
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-eqz v11, :cond_2

    .line 162
    .line 163
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType"

    .line 164
    .line 165
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    move-object/from16 v23, v8

    .line 169
    .line 170
    check-cast v23, LP0/n;

    .line 171
    .line 172
    goto/16 :goto_2

    .line 173
    .line 174
    :cond_2
    sget-object v11, Lw1/D;->s:Lw1/K;

    .line 175
    .line 176
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v11

    .line 180
    if-eqz v11, :cond_3

    .line 181
    .line 182
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData"

    .line 183
    .line 184
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    move-object/from16 v22, v8

    .line 188
    .line 189
    check-cast v22, LP0/g;

    .line 190
    .line 191
    goto/16 :goto_2

    .line 192
    .line 193
    :cond_3
    sget-object v11, Lw1/D;->F:Lw1/K;

    .line 194
    .line 195
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v11

    .line 199
    if-eqz v11, :cond_4

    .line 200
    .line 201
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString"

    .line 202
    .line 203
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v21, v8

    .line 207
    .line 208
    check-cast v21, Lz1/c;

    .line 209
    .line 210
    goto/16 :goto_2

    .line 211
    .line 212
    :cond_4
    sget-object v11, Lw1/D;->k:Lw1/K;

    .line 213
    .line 214
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v11

    .line 218
    const-string v12, "null cannot be cast to non-null type kotlin.Boolean"

    .line 219
    .line 220
    if-eqz v11, :cond_5

    .line 221
    .line 222
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    check-cast v8, Ljava/lang/Boolean;

    .line 226
    .line 227
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    invoke-virtual {v0, v8}, Landroid/view/ViewStructure;->setFocused(Z)V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_2

    .line 235
    .line 236
    :cond_5
    sget-object v11, Lw1/D;->O:Lw1/K;

    .line 237
    .line 238
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v11

    .line 242
    if-eqz v11, :cond_6

    .line 243
    .line 244
    const-string v9, "null cannot be cast to non-null type kotlin.Int"

    .line 245
    .line 246
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    move-object/from16 v28, v8

    .line 250
    .line 251
    check-cast v28, Ljava/lang/Integer;

    .line 252
    .line 253
    goto/16 :goto_2

    .line 254
    .line 255
    :cond_6
    sget-object v11, Lw1/D;->K:Lw1/K;

    .line 256
    .line 257
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    if-eqz v11, :cond_7

    .line 262
    .line 263
    move/from16 v26, v13

    .line 264
    .line 265
    goto/16 :goto_2

    .line 266
    .line 267
    :cond_7
    sget-object v11, Lw1/D;->n:Lw1/K;

    .line 268
    .line 269
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v11

    .line 273
    if-eqz v11, :cond_8

    .line 274
    .line 275
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    check-cast v8, Ljava/lang/Boolean;

    .line 279
    .line 280
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 281
    .line 282
    .line 283
    move-result v27

    .line 284
    goto :goto_2

    .line 285
    :cond_8
    sget-object v11, Lw1/D;->y:Lw1/K;

    .line 286
    .line 287
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v11

    .line 291
    if-eqz v11, :cond_9

    .line 292
    .line 293
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role"

    .line 294
    .line 295
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    move-object/from16 v25, v8

    .line 299
    .line 300
    check-cast v25, Lw1/l;

    .line 301
    .line 302
    goto :goto_2

    .line 303
    :cond_9
    sget-object v11, Lw1/D;->I:Lw1/K;

    .line 304
    .line 305
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v11

    .line 309
    if-eqz v11, :cond_a

    .line 310
    .line 311
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    move-object/from16 v24, v8

    .line 315
    .line 316
    check-cast v24, Ljava/lang/Boolean;

    .line 317
    .line 318
    goto :goto_2

    .line 319
    :cond_a
    sget-object v11, Lw1/D;->J:Lw1/K;

    .line 320
    .line 321
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v11

    .line 325
    if-eqz v11, :cond_b

    .line 326
    .line 327
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState"

    .line 328
    .line 329
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    move-object/from16 v20, v8

    .line 333
    .line 334
    check-cast v20, Ly1/a;

    .line 335
    .line 336
    goto :goto_2

    .line 337
    :cond_b
    sget-object v8, Lw1/p;->b:Lw1/K;

    .line 338
    .line 339
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    if-eqz v8, :cond_c

    .line 344
    .line 345
    invoke-virtual {v0, v13}, Landroid/view/ViewStructure;->setClickable(Z)V

    .line 346
    .line 347
    .line 348
    goto :goto_2

    .line 349
    :cond_c
    sget-object v8, Lw1/p;->c:Lw1/K;

    .line 350
    .line 351
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v8

    .line 355
    if-eqz v8, :cond_d

    .line 356
    .line 357
    invoke-virtual {v0, v13}, Landroid/view/ViewStructure;->setLongClickable(Z)V

    .line 358
    .line 359
    .line 360
    goto :goto_2

    .line 361
    :cond_d
    sget-object v8, Lw1/p;->w:Lw1/K;

    .line 362
    .line 363
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v8

    .line 367
    if-eqz v8, :cond_e

    .line 368
    .line 369
    invoke-virtual {v0, v13}, Landroid/view/ViewStructure;->setFocusable(Z)V

    .line 370
    .line 371
    .line 372
    goto :goto_2

    .line 373
    :cond_e
    sget-object v8, Lw1/p;->k:Lw1/K;

    .line 374
    .line 375
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v8

    .line 379
    if-eqz v8, :cond_10

    .line 380
    .line 381
    move/from16 v19, v13

    .line 382
    .line 383
    goto :goto_2

    .line 384
    :cond_f
    move-wide/from16 v35, v8

    .line 385
    .line 386
    :cond_10
    :goto_2
    shr-long/2addr v4, v10

    .line 387
    add-int/2addr v7, v13

    .line 388
    move-wide/from16 v8, v35

    .line 389
    .line 390
    goto/16 :goto_1

    .line 391
    .line 392
    :cond_11
    move-wide/from16 v35, v8

    .line 393
    .line 394
    if-ne v6, v10, :cond_14

    .line 395
    .line 396
    goto :goto_3

    .line 397
    :cond_12
    move-wide/from16 v35, v8

    .line 398
    .line 399
    :goto_3
    if-eq v3, v2, :cond_14

    .line 400
    .line 401
    add-int/2addr v3, v13

    .line 402
    move/from16 v7, v32

    .line 403
    .line 404
    move-wide/from16 v8, v35

    .line 405
    .line 406
    goto/16 :goto_0

    .line 407
    .line 408
    :cond_13
    move/from16 v32, v7

    .line 409
    .line 410
    move-wide/from16 v35, v8

    .line 411
    .line 412
    const-wide/16 v29, 0xff

    .line 413
    .line 414
    const/16 v31, 0x7

    .line 415
    .line 416
    move/from16 v27, v13

    .line 417
    .line 418
    const/16 v18, 0x0

    .line 419
    .line 420
    const/16 v19, 0x0

    .line 421
    .line 422
    const/16 v20, 0x0

    .line 423
    .line 424
    const/16 v21, 0x0

    .line 425
    .line 426
    const/16 v22, 0x0

    .line 427
    .line 428
    const/16 v23, 0x0

    .line 429
    .line 430
    const/16 v24, 0x0

    .line 431
    .line 432
    const/16 v25, 0x0

    .line 433
    .line 434
    const/16 v26, 0x0

    .line 435
    .line 436
    const/16 v28, 0x0

    .line 437
    .line 438
    :cond_14
    move-object/from16 v1, v20

    .line 439
    .line 440
    move-object/from16 v2, v21

    .line 441
    .line 442
    move-object/from16 v3, v22

    .line 443
    .line 444
    move-object/from16 v4, v25

    .line 445
    .line 446
    goto :goto_4

    .line 447
    :cond_15
    move/from16 v32, v7

    .line 448
    .line 449
    move-wide/from16 v35, v8

    .line 450
    .line 451
    const-wide/16 v16, 0x80

    .line 452
    .line 453
    const-wide/16 v29, 0xff

    .line 454
    .line 455
    const/16 v31, 0x7

    .line 456
    .line 457
    move/from16 v27, v13

    .line 458
    .line 459
    const/4 v1, 0x0

    .line 460
    const/4 v2, 0x0

    .line 461
    const/4 v3, 0x0

    .line 462
    const/4 v4, 0x0

    .line 463
    const/16 v18, 0x0

    .line 464
    .line 465
    const/16 v19, 0x0

    .line 466
    .line 467
    const/16 v23, 0x0

    .line 468
    .line 469
    const/16 v24, 0x0

    .line 470
    .line 471
    const/16 v26, 0x0

    .line 472
    .line 473
    const/16 v28, 0x0

    .line 474
    .line 475
    :goto_4
    invoke-interface/range {p1 .. p1}, Lw1/s;->u()Lw1/q;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    if-eqz v5, :cond_19

    .line 480
    .line 481
    iget-boolean v6, v5, Lw1/q;->c:Z

    .line 482
    .line 483
    if-eqz v6, :cond_19

    .line 484
    .line 485
    iget-boolean v6, v5, Lw1/q;->d:Z

    .line 486
    .line 487
    if-eqz v6, :cond_16

    .line 488
    .line 489
    goto :goto_6

    .line 490
    :cond_16
    invoke-virtual {v5}, Lw1/q;->f()Lw1/q;

    .line 491
    .line 492
    .line 493
    move-result-object v5

    .line 494
    new-instance v6, LF/H;

    .line 495
    .line 496
    invoke-interface/range {p1 .. p1}, Lw1/s;->w()Ljava/util/List;

    .line 497
    .line 498
    .line 499
    move-result-object v7

    .line 500
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 501
    .line 502
    .line 503
    move-result v7

    .line 504
    invoke-direct {v6, v7}, LF/H;-><init>(I)V

    .line 505
    .line 506
    .line 507
    invoke-interface/range {p1 .. p1}, Lw1/s;->w()Ljava/util/List;

    .line 508
    .line 509
    .line 510
    move-result-object v7

    .line 511
    invoke-virtual {v6, v7}, LF/H;->i(Ljava/util/List;)V

    .line 512
    .line 513
    .line 514
    :cond_17
    :goto_5
    invoke-virtual {v6}, LF/P;->e()Z

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    if-eqz v7, :cond_19

    .line 519
    .line 520
    iget v7, v6, LF/P;->b:I

    .line 521
    .line 522
    sub-int/2addr v7, v13

    .line 523
    invoke-virtual {v6, v7}, LF/H;->l(I)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v7

    .line 527
    check-cast v7, Lw1/s;

    .line 528
    .line 529
    invoke-interface {v7}, Lw1/s;->u()Lw1/q;

    .line 530
    .line 531
    .line 532
    move-result-object v8

    .line 533
    if-eqz v8, :cond_17

    .line 534
    .line 535
    iget-boolean v9, v8, Lw1/q;->c:Z

    .line 536
    .line 537
    if-eqz v9, :cond_18

    .line 538
    .line 539
    goto :goto_5

    .line 540
    :cond_18
    invoke-virtual {v5, v8}, Lw1/q;->s(Lw1/q;)V

    .line 541
    .line 542
    .line 543
    iget-boolean v8, v8, Lw1/q;->d:Z

    .line 544
    .line 545
    if-nez v8, :cond_17

    .line 546
    .line 547
    invoke-interface {v7}, Lw1/s;->w()Ljava/util/List;

    .line 548
    .line 549
    .line 550
    move-result-object v7

    .line 551
    invoke-virtual {v6, v7}, LF/H;->i(Ljava/util/List;)V

    .line 552
    .line 553
    .line 554
    goto :goto_5

    .line 555
    :cond_19
    :goto_6
    if-eqz v5, :cond_1f

    .line 556
    .line 557
    iget-object v5, v5, Lw1/q;->a:LF/K;

    .line 558
    .line 559
    if-eqz v5, :cond_1f

    .line 560
    .line 561
    iget-object v6, v5, LF/V;->b:[Ljava/lang/Object;

    .line 562
    .line 563
    iget-object v7, v5, LF/V;->c:[Ljava/lang/Object;

    .line 564
    .line 565
    iget-object v5, v5, LF/V;->a:[J

    .line 566
    .line 567
    array-length v8, v5

    .line 568
    add-int/lit8 v8, v8, -0x2

    .line 569
    .line 570
    if-ltz v8, :cond_1f

    .line 571
    .line 572
    const/4 v9, 0x0

    .line 573
    const/4 v11, 0x0

    .line 574
    :goto_7
    aget-wide v14, v5, v9

    .line 575
    .line 576
    move v12, v10

    .line 577
    move-object/from16 v20, v11

    .line 578
    .line 579
    not-long v10, v14

    .line 580
    shl-long v10, v10, v31

    .line 581
    .line 582
    and-long/2addr v10, v14

    .line 583
    and-long v10, v10, v35

    .line 584
    .line 585
    cmp-long v10, v10, v35

    .line 586
    .line 587
    if-eqz v10, :cond_1e

    .line 588
    .line 589
    sub-int v10, v9, v8

    .line 590
    .line 591
    not-int v10, v10

    .line 592
    ushr-int/lit8 v10, v10, 0x1f

    .line 593
    .line 594
    rsub-int/lit8 v10, v10, 0x8

    .line 595
    .line 596
    move/from16 v21, v12

    .line 597
    .line 598
    move-object/from16 v11, v20

    .line 599
    .line 600
    const/4 v12, 0x0

    .line 601
    :goto_8
    if-ge v12, v10, :cond_1d

    .line 602
    .line 603
    and-long v37, v14, v29

    .line 604
    .line 605
    cmp-long v20, v37, v16

    .line 606
    .line 607
    if-gez v20, :cond_1b

    .line 608
    .line 609
    shl-int/lit8 v20, v9, 0x3

    .line 610
    .line 611
    add-int v20, v20, v12

    .line 612
    .line 613
    aget-object v22, v6, v20

    .line 614
    .line 615
    move/from16 v25, v13

    .line 616
    .line 617
    aget-object v13, v7, v20

    .line 618
    .line 619
    move-object/from16 v37, v5

    .line 620
    .line 621
    move-object/from16 v5, v22

    .line 622
    .line 623
    check-cast v5, Lw1/K;

    .line 624
    .line 625
    move-object/from16 v22, v6

    .line 626
    .line 627
    sget-object v6, Lw1/D;->i:Lw1/K;

    .line 628
    .line 629
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    move-result v6

    .line 633
    if-eqz v6, :cond_1a

    .line 634
    .line 635
    const/4 v6, 0x0

    .line 636
    invoke-virtual {v0, v6}, Landroid/view/ViewStructure;->setEnabled(Z)V

    .line 637
    .line 638
    .line 639
    goto :goto_9

    .line 640
    :cond_1a
    sget-object v6, Lw1/D;->B:Lw1/K;

    .line 641
    .line 642
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    move-result v5

    .line 646
    if-eqz v5, :cond_1c

    .line 647
    .line 648
    const-string v5, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>"

    .line 649
    .line 650
    invoke-static {v13, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    move-object v11, v13

    .line 654
    check-cast v11, Ljava/util/List;

    .line 655
    .line 656
    goto :goto_9

    .line 657
    :cond_1b
    move-object/from16 v37, v5

    .line 658
    .line 659
    move-object/from16 v22, v6

    .line 660
    .line 661
    move/from16 v25, v13

    .line 662
    .line 663
    :cond_1c
    :goto_9
    shr-long v14, v14, v21

    .line 664
    .line 665
    add-int/lit8 v12, v12, 0x1

    .line 666
    .line 667
    move-object/from16 v6, v22

    .line 668
    .line 669
    move/from16 v13, v25

    .line 670
    .line 671
    move-object/from16 v5, v37

    .line 672
    .line 673
    goto :goto_8

    .line 674
    :cond_1d
    move-object/from16 v37, v5

    .line 675
    .line 676
    move-object/from16 v22, v6

    .line 677
    .line 678
    move/from16 v25, v13

    .line 679
    .line 680
    move/from16 v12, v21

    .line 681
    .line 682
    if-ne v10, v12, :cond_20

    .line 683
    .line 684
    goto :goto_a

    .line 685
    :cond_1e
    move-object/from16 v37, v5

    .line 686
    .line 687
    move-object/from16 v22, v6

    .line 688
    .line 689
    move/from16 v25, v13

    .line 690
    .line 691
    move-object/from16 v11, v20

    .line 692
    .line 693
    :goto_a
    if-eq v9, v8, :cond_20

    .line 694
    .line 695
    add-int/lit8 v9, v9, 0x1

    .line 696
    .line 697
    move v10, v12

    .line 698
    move-object/from16 v6, v22

    .line 699
    .line 700
    move/from16 v13, v25

    .line 701
    .line 702
    move-object/from16 v5, v37

    .line 703
    .line 704
    goto/16 :goto_7

    .line 705
    .line 706
    :cond_1f
    move/from16 v25, v13

    .line 707
    .line 708
    const/4 v11, 0x0

    .line 709
    :cond_20
    invoke-interface/range {p1 .. p1}, Lm1/G;->c()I

    .line 710
    .line 711
    .line 712
    move-result v5

    .line 713
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 714
    .line 715
    .line 716
    move-result-object v5

    .line 717
    invoke-interface/range {p1 .. p1}, Lw1/s;->v()Lo1/E;

    .line 718
    .line 719
    .line 720
    move-result-object v6

    .line 721
    if-nez v6, :cond_21

    .line 722
    .line 723
    const/4 v5, 0x0

    .line 724
    :cond_21
    if-eqz v5, :cond_22

    .line 725
    .line 726
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 727
    .line 728
    .line 729
    move-result v5

    .line 730
    :goto_b
    move-object/from16 v6, p2

    .line 731
    .line 732
    goto :goto_c

    .line 733
    :cond_22
    const/4 v5, -0x1

    .line 734
    goto :goto_b

    .line 735
    :goto_c
    invoke-virtual {v0, v6, v5}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;I)V

    .line 736
    .line 737
    .line 738
    move-object/from16 v6, p3

    .line 739
    .line 740
    const/4 v7, 0x0

    .line 741
    invoke-virtual {v0, v5, v6, v7, v7}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 742
    .line 743
    .line 744
    if-eqz v18, :cond_23

    .line 745
    .line 746
    move-object/from16 v5, v18

    .line 747
    .line 748
    check-cast v5, LP0/e;

    .line 749
    .line 750
    iget v5, v5, LP0/e;->a:I

    .line 751
    .line 752
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    goto :goto_d

    .line 757
    :cond_23
    if-eqz v19, :cond_24

    .line 758
    .line 759
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 760
    .line 761
    .line 762
    move-result-object v5

    .line 763
    goto :goto_d

    .line 764
    :cond_24
    if-eqz v1, :cond_25

    .line 765
    .line 766
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 767
    .line 768
    .line 769
    move-result-object v5

    .line 770
    goto :goto_d

    .line 771
    :cond_25
    move-object v5, v7

    .line 772
    :goto_d
    if-eqz v5, :cond_26

    .line 773
    .line 774
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 775
    .line 776
    .line 777
    move-result v5

    .line 778
    invoke-virtual {v0, v5}, Landroid/view/ViewStructure;->setAutofillType(I)V

    .line 779
    .line 780
    .line 781
    :cond_26
    if-eqz v2, :cond_27

    .line 782
    .line 783
    iget-object v2, v2, Lz1/c;->b:Ljava/lang/String;

    .line 784
    .line 785
    invoke-static {v2}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    .line 786
    .line 787
    .line 788
    move-result-object v2

    .line 789
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    .line 790
    .line 791
    .line 792
    :cond_27
    if-eqz v3, :cond_28

    .line 793
    .line 794
    iget-object v2, v3, LP0/g;->a:Landroid/view/autofill/AutofillValue;

    .line 795
    .line 796
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    .line 797
    .line 798
    .line 799
    :cond_28
    if-eqz v23, :cond_29

    .line 800
    .line 801
    invoke-static/range {v23 .. v23}, LP0/o;->i(LP0/n;)[Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    if-eqz v2, :cond_29

    .line 806
    .line 807
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillHints([Ljava/lang/String;)V

    .line 808
    .line 809
    .line 810
    :cond_29
    move-object/from16 v2, p4

    .line 811
    .line 812
    iget-object v2, v2, Lx1/d;->a:Lx1/a;

    .line 813
    .line 814
    invoke-interface/range {p1 .. p1}, Lm1/G;->c()I

    .line 815
    .line 816
    .line 817
    move-result v3

    .line 818
    new-instance v5, LP0/r$a;

    .line 819
    .line 820
    invoke-direct {v5, v0}, LP0/r$a;-><init>(Landroid/view/ViewStructure;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v2, v3, v5}, Lx1/a;->e(ILoi/r;)V

    .line 824
    .line 825
    .line 826
    if-eqz v24, :cond_2a

    .line 827
    .line 828
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Boolean;->booleanValue()Z

    .line 829
    .line 830
    .line 831
    move-result v2

    .line 832
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setSelected(Z)V

    .line 833
    .line 834
    .line 835
    :cond_2a
    const/4 v2, 0x4

    .line 836
    if-eqz v1, :cond_2c

    .line 837
    .line 838
    move/from16 v3, v25

    .line 839
    .line 840
    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setCheckable(Z)V

    .line 841
    .line 842
    .line 843
    sget-object v3, Ly1/a;->On:Ly1/a;

    .line 844
    .line 845
    if-ne v1, v3, :cond_2b

    .line 846
    .line 847
    const/4 v1, 0x1

    .line 848
    goto :goto_e

    .line 849
    :cond_2b
    const/4 v1, 0x0

    .line 850
    :goto_e
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setChecked(Z)V

    .line 851
    .line 852
    .line 853
    goto :goto_10

    .line 854
    :cond_2c
    if-eqz v24, :cond_2f

    .line 855
    .line 856
    if-nez v4, :cond_2e

    .line 857
    .line 858
    :cond_2d
    const/4 v3, 0x1

    .line 859
    goto :goto_f

    .line 860
    :cond_2e
    iget v1, v4, Lw1/l;->a:I

    .line 861
    .line 862
    if-ne v1, v2, :cond_2d

    .line 863
    .line 864
    goto :goto_10

    .line 865
    :goto_f
    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setCheckable(Z)V

    .line 866
    .line 867
    .line 868
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Boolean;->booleanValue()Z

    .line 869
    .line 870
    .line 871
    move-result v1

    .line 872
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setChecked(Z)V

    .line 873
    .line 874
    .line 875
    :cond_2f
    :goto_10
    sget-object v1, LP0/n;->a:LP0/n$a;

    .line 876
    .line 877
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 878
    .line 879
    .line 880
    sget-object v1, LP0/n$a;->b:LP0/f;

    .line 881
    .line 882
    invoke-static {v1}, LP0/o;->i(LP0/n;)[Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v1

    .line 886
    invoke-static {v1}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v1

    .line 890
    check-cast v1, Ljava/lang/String;

    .line 891
    .line 892
    if-eqz v23, :cond_30

    .line 893
    .line 894
    invoke-static/range {v23 .. v23}, LP0/o;->i(LP0/n;)[Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object v3

    .line 898
    if-eqz v3, :cond_30

    .line 899
    .line 900
    invoke-static {v3, v1}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 901
    .line 902
    .line 903
    move-result v1

    .line 904
    const/4 v3, 0x1

    .line 905
    if-ne v1, v3, :cond_30

    .line 906
    .line 907
    const/4 v3, 0x1

    .line 908
    goto :goto_11

    .line 909
    :cond_30
    const/4 v3, 0x0

    .line 910
    :goto_11
    if-nez v26, :cond_32

    .line 911
    .line 912
    if-eqz v3, :cond_31

    .line 913
    .line 914
    goto :goto_12

    .line 915
    :cond_31
    const/4 v3, 0x0

    .line 916
    goto :goto_13

    .line 917
    :cond_32
    :goto_12
    const/4 v3, 0x1

    .line 918
    :goto_13
    if-nez v3, :cond_34

    .line 919
    .line 920
    if-eqz v27, :cond_33

    .line 921
    .line 922
    goto :goto_14

    .line 923
    :cond_33
    const/4 v1, 0x0

    .line 924
    goto :goto_15

    .line 925
    :cond_34
    :goto_14
    const/4 v1, 0x1

    .line 926
    :goto_15
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setDataIsSensitive(Z)V

    .line 927
    .line 928
    .line 929
    invoke-interface/range {p1 .. p1}, Lw1/s;->x()Z

    .line 930
    .line 931
    .line 932
    move-result v1

    .line 933
    if-eqz v1, :cond_35

    .line 934
    .line 935
    goto :goto_16

    .line 936
    :cond_35
    const/4 v2, 0x0

    .line 937
    :goto_16
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setVisibility(I)V

    .line 938
    .line 939
    .line 940
    if-eqz v11, :cond_37

    .line 941
    .line 942
    move-object v1, v11

    .line 943
    check-cast v1, Ljava/util/Collection;

    .line 944
    .line 945
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 946
    .line 947
    .line 948
    move-result v1

    .line 949
    const-string v2, ""

    .line 950
    .line 951
    const/4 v12, 0x0

    .line 952
    :goto_17
    if-ge v12, v1, :cond_36

    .line 953
    .line 954
    invoke-interface {v11, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v5

    .line 958
    check-cast v5, Lz1/c;

    .line 959
    .line 960
    invoke-static {v2}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 961
    .line 962
    .line 963
    move-result-object v2

    .line 964
    iget-object v5, v5, Lz1/c;->b:Ljava/lang/String;

    .line 965
    .line 966
    const/16 v6, 0xa

    .line 967
    .line 968
    invoke-static {v2, v5, v6}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 969
    .line 970
    .line 971
    move-result-object v2

    .line 972
    const/16 v25, 0x1

    .line 973
    .line 974
    add-int/lit8 v12, v12, 0x1

    .line 975
    .line 976
    goto :goto_17

    .line 977
    :cond_36
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setText(Ljava/lang/CharSequence;)V

    .line 978
    .line 979
    .line 980
    const-string v1, "android.widget.TextView"

    .line 981
    .line 982
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 983
    .line 984
    .line 985
    :cond_37
    invoke-interface/range {p1 .. p1}, Lw1/s;->w()Ljava/util/List;

    .line 986
    .line 987
    .line 988
    move-result-object v1

    .line 989
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 990
    .line 991
    .line 992
    move-result v1

    .line 993
    if-eqz v1, :cond_38

    .line 994
    .line 995
    if-eqz v4, :cond_38

    .line 996
    .line 997
    iget v1, v4, Lw1/l;->a:I

    .line 998
    .line 999
    invoke-static {v1}, Lp1/Y0;->d(I)Ljava/lang/String;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v1

    .line 1003
    if-eqz v1, :cond_38

    .line 1004
    .line 1005
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    :cond_38
    if-eqz v19, :cond_3a

    .line 1009
    .line 1010
    const-string v1, "android.widget.EditText"

    .line 1011
    .line 1012
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 1013
    .line 1014
    .line 1015
    if-eqz v28, :cond_39

    .line 1016
    .line 1017
    invoke-virtual/range {v28 .. v28}, Ljava/lang/Number;->intValue()I

    .line 1018
    .line 1019
    .line 1020
    move-result v1

    .line 1021
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setMaxTextLength(I)V

    .line 1022
    .line 1023
    .line 1024
    :cond_39
    if-eqz v3, :cond_3a

    .line 1025
    .line 1026
    const/16 v1, 0x81

    .line 1027
    .line 1028
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setInputType(I)V

    .line 1029
    .line 1030
    .line 1031
    :cond_3a
    return-void
.end method
