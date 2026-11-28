.class public Lcom/maxmpz/widget/list/PowerListSharedItemTransition;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/list/TransType$TransTypeSharedItem;
.implements Lׅ/v22;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownForwardItemTransition;,
        Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownItemTransition;,
        Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownReverseItemTransition;,
        Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveItemTransitionBase;,
        Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveUpItemTransition;
    }
.end annotation


# instance fields
.field public A:Landroid/view/View;

.field public K:Z

.field public X:I

.field public x:Lׅ/s51;

.field public y:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->y:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 20

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    iget-object v7, v6, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    return v8

    .line 13
    :cond_0
    iget-object v0, v1, Lׅ/k32;->X:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/a61;

    .line 16
    .line 17
    move-object/from16 v2, p7

    .line 18
    .line 19
    iput-object v2, v5, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 20
    .line 21
    invoke-virtual {v7}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, v1, Lׅ/k32;->A:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v9, v3

    .line 28
    check-cast v9, Lׅ/aj0;

    .line 29
    .line 30
    const/4 v3, -0x1

    .line 31
    move/from16 v4, p3

    .line 32
    .line 33
    if-ne v4, v3, :cond_1

    .line 34
    .line 35
    instance-of v4, v2, Lׅ/ys1;

    .line 36
    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    move-object v4, v2

    .line 40
    check-cast v4, Lׅ/ys1;

    .line 41
    .line 42
    invoke-interface {v4}, Lׅ/ys1;->H()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    :cond_1
    :goto_0
    move v10, v4

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v4, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 49
    .line 50
    invoke-virtual {v4}, Lׅ/p9;->B()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    goto :goto_0

    .line 55
    :goto_1
    invoke-virtual {v7}, Lׅ/ej0;->K()Lׅ/a61;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-ne v4, v0, :cond_4

    .line 60
    .line 61
    iget-object v0, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 62
    .line 63
    invoke-virtual {v0}, Lׅ/p9;->В()I

    .line 64
    .line 65
    .line 66
    move-result v12

    .line 67
    if-ltz v10, :cond_3

    .line 68
    .line 69
    const/4 v13, 0x0

    .line 70
    const/4 v14, 0x0

    .line 71
    move v11, v10

    .line 72
    invoke-virtual/range {v9 .. v14}, Lׅ/aj0;->u(IIIII)V

    .line 73
    .line 74
    .line 75
    :cond_3
    move v9, v10

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    move/from16 v2, p4

    .line 78
    .line 79
    if-ne v2, v3, :cond_5

    .line 80
    .line 81
    invoke-virtual {v7}, Lׅ/ej0;->K()Lׅ/a61;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    instance-of v4, v3, Lׅ/v51;

    .line 86
    .line 87
    if-eqz v4, :cond_5

    .line 88
    .line 89
    check-cast v3, Lׅ/v51;

    .line 90
    .line 91
    invoke-interface {v3, v10}, Lׅ/v51;->х(I)J

    .line 92
    .line 93
    .line 94
    move-result-wide v11

    .line 95
    const-wide/16 v3, 0x0

    .line 96
    .line 97
    cmp-long v13, v11, v3

    .line 98
    .line 99
    if-eqz v13, :cond_5

    .line 100
    .line 101
    instance-of v3, v0, Lׅ/y51;

    .line 102
    .line 103
    if-eqz v3, :cond_5

    .line 104
    .line 105
    check-cast v0, Lׅ/y51;

    .line 106
    .line 107
    iget-object v2, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 108
    .line 109
    invoke-virtual {v2}, Lׅ/p9;->B()I

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    iget-object v2, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 114
    .line 115
    invoke-virtual {v2}, Lׅ/p9;->А()I

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    const/16 v16, 0x1

    .line 120
    .line 121
    move v13, v10

    .line 122
    move-object v10, v0

    .line 123
    invoke-interface/range {v10 .. v16}, Lׅ/y51;->В(JIIIZ)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    move v10, v13

    .line 128
    move v9, v0

    .line 129
    goto :goto_2

    .line 130
    :cond_5
    move v9, v2

    .line 131
    :goto_2
    iget-object v0, v6, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 132
    .line 133
    iget-boolean v2, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->y:Z

    .line 134
    .line 135
    move/from16 v3, p5

    .line 136
    .line 137
    move/from16 v4, p6

    .line 138
    .line 139
    invoke-virtual/range {v0 .. v5}, Lׅ/l32;->В(Lׅ/k32;ZZZLcom/maxmpz/widget/list/PowerListTransitionBase;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    const/4 v1, 0x0

    .line 144
    if-eqz v0, :cond_1f

    .line 145
    .line 146
    invoke-virtual {v7}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iget-object v2, v7, Lׅ/ej0;->А:Lׅ/rt;

    .line 151
    .line 152
    iget-object v2, v2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v2, Lׅ/aj0;

    .line 155
    .line 156
    iget v3, v7, Lׅ/ej0;->x:I

    .line 157
    .line 158
    if-eqz v2, :cond_1f

    .line 159
    .line 160
    const/4 v4, 0x1

    .line 161
    const/4 v11, 0x2

    .line 162
    if-eq v3, v11, :cond_6

    .line 163
    .line 164
    if-eq v3, v4, :cond_6

    .line 165
    .line 166
    goto/16 :goto_b

    .line 167
    .line 168
    :cond_6
    move/from16 v3, p5

    .line 169
    .line 170
    invoke-virtual {v5, v0, v2, v3}, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->X(Lׅ/aj0;Lׅ/aj0;Z)V

    .line 171
    .line 172
    .line 173
    invoke-static {v2, v9}, Lׅ/pl2;->В(Lׅ/aj0;I)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    iput-boolean v0, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->K:Z

    .line 178
    .line 179
    invoke-virtual {v7, v4, v8}, Lׅ/ej0;->р(ZZ)V

    .line 180
    .line 181
    .line 182
    iget v0, v7, Lׅ/ej0;->x:I

    .line 183
    .line 184
    if-eq v0, v4, :cond_7

    .line 185
    .line 186
    if-eq v0, v11, :cond_7

    .line 187
    .line 188
    goto/16 :goto_a

    .line 189
    .line 190
    :cond_7
    invoke-virtual {v7}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 191
    .line 192
    .line 193
    move-result-object v12

    .line 194
    iget-object v2, v7, Lׅ/ej0;->А:Lׅ/rt;

    .line 195
    .line 196
    iget-object v2, v2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 197
    .line 198
    move-object v13, v2

    .line 199
    check-cast v13, Lׅ/aj0;

    .line 200
    .line 201
    if-nez v13, :cond_8

    .line 202
    .line 203
    goto/16 :goto_a

    .line 204
    .line 205
    :cond_8
    instance-of v2, v13, Lׅ/P;

    .line 206
    .line 207
    instance-of v3, v12, Lׅ/P;

    .line 208
    .line 209
    if-nez v2, :cond_a

    .line 210
    .line 211
    if-eqz v3, :cond_9

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_9
    const/4 v14, 0x0

    .line 215
    goto :goto_4

    .line 216
    :cond_a
    :goto_3
    const/4 v14, 0x1

    .line 217
    :goto_4
    if-eqz v2, :cond_b

    .line 218
    .line 219
    if-eqz v3, :cond_b

    .line 220
    .line 221
    const/4 v15, 0x1

    .line 222
    goto :goto_5

    .line 223
    :cond_b
    const/4 v15, 0x0

    .line 224
    :goto_5
    if-eqz v14, :cond_f

    .line 225
    .line 226
    if-nez v15, :cond_f

    .line 227
    .line 228
    invoke-virtual {v7, v12, v10}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    invoke-virtual {v7, v13, v9}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    if-eqz v10, :cond_e

    .line 237
    .line 238
    if-eqz v9, :cond_e

    .line 239
    .line 240
    if-eqz v2, :cond_d

    .line 241
    .line 242
    instance-of v14, v12, Lׅ/vi0;

    .line 243
    .line 244
    if-eqz v14, :cond_c

    .line 245
    .line 246
    move-object v14, v12

    .line 247
    check-cast v14, Lׅ/vi0;

    .line 248
    .line 249
    move-object/from16 p2, v5

    .line 250
    .line 251
    move-object/from16 p5, v6

    .line 252
    .line 253
    move-object/from16 p6, v9

    .line 254
    .line 255
    move-object/from16 p7, v10

    .line 256
    .line 257
    move-object/from16 p3, v13

    .line 258
    .line 259
    move-object/from16 p4, v14

    .line 260
    .line 261
    invoke-virtual/range {p2 .. p7}, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->Х(Lׅ/aj0;Lׅ/vi0;Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/s51;)V

    .line 262
    .line 263
    .line 264
    const/4 v6, 0x1

    .line 265
    move-object/from16 v5, p0

    .line 266
    .line 267
    goto :goto_7

    .line 268
    :cond_c
    move-object/from16 v5, p0

    .line 269
    .line 270
    goto :goto_6

    .line 271
    :cond_d
    instance-of v5, v13, Lׅ/vi0;

    .line 272
    .line 273
    if-eqz v5, :cond_c

    .line 274
    .line 275
    move-object v5, v13

    .line 276
    check-cast v5, Lׅ/vi0;

    .line 277
    .line 278
    move-object/from16 p2, p0

    .line 279
    .line 280
    move-object/from16 p5, p1

    .line 281
    .line 282
    move-object/from16 p4, v5

    .line 283
    .line 284
    move-object/from16 p7, v9

    .line 285
    .line 286
    move-object/from16 p6, v10

    .line 287
    .line 288
    move-object/from16 p3, v12

    .line 289
    .line 290
    invoke-virtual/range {p2 .. p7}, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->Х(Lׅ/aj0;Lׅ/vi0;Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/s51;)V

    .line 291
    .line 292
    .line 293
    move-object/from16 v5, p2

    .line 294
    .line 295
    const/4 v6, 0x1

    .line 296
    goto :goto_7

    .line 297
    :cond_e
    :goto_6
    const/4 v6, 0x0

    .line 298
    goto :goto_7

    .line 299
    :cond_f
    move-object v9, v1

    .line 300
    move-object v10, v9

    .line 301
    goto :goto_6

    .line 302
    :goto_7
    if-nez v6, :cond_12

    .line 303
    .line 304
    instance-of v0, v13, Lׅ/ju0;

    .line 305
    .line 306
    if-eqz v0, :cond_11

    .line 307
    .line 308
    instance-of v0, v12, Lׅ/ti0;

    .line 309
    .line 310
    if-eqz v0, :cond_10

    .line 311
    .line 312
    check-cast v12, Lׅ/ti0;

    .line 313
    .line 314
    invoke-interface {v12}, Lׅ/ti0;->у()V

    .line 315
    .line 316
    .line 317
    :cond_10
    instance-of v0, v13, Lׅ/ti0;

    .line 318
    .line 319
    if-eqz v0, :cond_1e

    .line 320
    .line 321
    check-cast v13, Lׅ/ti0;

    .line 322
    .line 323
    invoke-interface {v13}, Lׅ/ti0;->у()V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_a

    .line 327
    .line 328
    :cond_11
    const/16 v18, 0x1

    .line 329
    .line 330
    const/16 v19, 0x0

    .line 331
    .line 332
    const/4 v14, 0x0

    .line 333
    const/4 v15, 0x0

    .line 334
    const/16 v16, 0x0

    .line 335
    .line 336
    const/16 v17, 0x0

    .line 337
    .line 338
    invoke-static/range {v12 .. v19}, Lׅ/pl2;->A(Lׅ/aj0;Lׅ/aj0;IIIIZZ)V

    .line 339
    .line 340
    .line 341
    goto/16 :goto_a

    .line 342
    .line 343
    :cond_12
    if-ne v0, v11, :cond_1e

    .line 344
    .line 345
    if-eqz v3, :cond_13

    .line 346
    .line 347
    if-nez v2, :cond_13

    .line 348
    .line 349
    const/4 v0, 0x1

    .line 350
    goto :goto_8

    .line 351
    :cond_13
    const/4 v0, 0x0

    .line 352
    :goto_8
    iget-object v2, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 353
    .line 354
    if-eqz v2, :cond_14

    .line 355
    .line 356
    goto/16 :goto_a

    .line 357
    .line 358
    :cond_14
    if-eqz v10, :cond_1e

    .line 359
    .line 360
    if-eqz v9, :cond_1e

    .line 361
    .line 362
    iget v2, v10, Lׅ/s51;->А:I

    .line 363
    .line 364
    iget v3, v9, Lׅ/s51;->А:I

    .line 365
    .line 366
    if-eq v2, v3, :cond_15

    .line 367
    .line 368
    goto/16 :goto_a

    .line 369
    .line 370
    :cond_15
    iget-object v2, v7, Lׅ/ej0;->А:Lׅ/rt;

    .line 371
    .line 372
    iget-object v2, v2, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast v2, Lׅ/a61;

    .line 375
    .line 376
    iget-object v3, v10, Lׅ/s51;->A:Landroid/view/View;

    .line 377
    .line 378
    instance-of v6, v3, Lׅ/d61;

    .line 379
    .line 380
    if-eqz v6, :cond_16

    .line 381
    .line 382
    move-object v6, v3

    .line 383
    check-cast v6, Lׅ/d61;

    .line 384
    .line 385
    iget v11, v9, Lׅ/s51;->В:I

    .line 386
    .line 387
    invoke-interface {v6, v11}, Lׅ/d61;->A(I)V

    .line 388
    .line 389
    .line 390
    :cond_16
    instance-of v6, v2, Lׅ/md;

    .line 391
    .line 392
    if-eqz v6, :cond_17

    .line 393
    .line 394
    if-eqz v3, :cond_17

    .line 395
    .line 396
    check-cast v2, Lׅ/md;

    .line 397
    .line 398
    iget v6, v9, Lׅ/s51;->А:I

    .line 399
    .line 400
    iget v11, v9, Lׅ/s51;->В:I

    .line 401
    .line 402
    invoke-virtual {v2, v9, v3, v6, v11}, Lׅ/md;->О(Lׅ/s51;Landroid/view/View;II)V

    .line 403
    .line 404
    .line 405
    :cond_17
    if-eqz v0, :cond_18

    .line 406
    .line 407
    move-object v12, v13

    .line 408
    :cond_18
    if-eqz v0, :cond_19

    .line 409
    .line 410
    move-object v2, v9

    .line 411
    goto :goto_9

    .line 412
    :cond_19
    move-object v2, v10

    .line 413
    :goto_9
    if-eqz v0, :cond_1a

    .line 414
    .line 415
    move-object v9, v10

    .line 416
    :cond_1a
    iget-object v3, v12, Lׅ/aj0;->B:Lׅ/p9;

    .line 417
    .line 418
    iget v3, v3, Lׅ/p9;->В:I

    .line 419
    .line 420
    invoke-virtual {v2, v3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 421
    .line 422
    .line 423
    move-result-object v6

    .line 424
    if-eqz v6, :cond_1b

    .line 425
    .line 426
    invoke-virtual {v9, v3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-virtual {v3, v6}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 431
    .line 432
    .line 433
    :cond_1b
    if-nez v0, :cond_1c

    .line 434
    .line 435
    iget-object v0, v2, Lׅ/s51;->A:Landroid/view/View;

    .line 436
    .line 437
    iput-object v1, v2, Lׅ/s51;->A:Landroid/view/View;

    .line 438
    .line 439
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    iget-object v3, v9, Lׅ/s51;->A:Landroid/view/View;

    .line 443
    .line 444
    iput-object v1, v9, Lׅ/s51;->A:Landroid/view/View;

    .line 445
    .line 446
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    iget v1, v9, Lׅ/s51;->А:I

    .line 450
    .line 451
    invoke-virtual {v9, v0, v1}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 452
    .line 453
    .line 454
    iget v0, v2, Lׅ/s51;->А:I

    .line 455
    .line 456
    invoke-virtual {v2, v3, v0}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 457
    .line 458
    .line 459
    :cond_1c
    iget v0, v2, Lׅ/s51;->А:I

    .line 460
    .line 461
    iput v0, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->X:I

    .line 462
    .line 463
    iget-object v0, v2, Lׅ/s51;->A:Landroid/view/View;

    .line 464
    .line 465
    iput-object v0, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 466
    .line 467
    invoke-virtual/range {p1 .. p1}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 468
    .line 469
    .line 470
    iget-object v0, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 471
    .line 472
    if-eqz v0, :cond_1d

    .line 473
    .line 474
    const/16 v1, 0x8

    .line 475
    .line 476
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 477
    .line 478
    .line 479
    :cond_1d
    iput-object v2, v5, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->x:Lׅ/s51;

    .line 480
    .line 481
    invoke-virtual/range {p1 .. p1}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 482
    .line 483
    .line 484
    :cond_1e
    :goto_a
    invoke-virtual {v7, v8, v4}, Lׅ/ej0;->р(ZZ)V

    .line 485
    .line 486
    .line 487
    return v4

    .line 488
    :cond_1f
    :goto_b
    iput-object v1, v5, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 489
    .line 490
    return v8
.end method

.method public X(Lׅ/aj0;Lׅ/aj0;Z)V
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lׅ/P;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v1

    .line 10
    :goto_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iput-boolean p3, p1, Lׅ/P;->U:Z

    .line 13
    .line 14
    :cond_1
    instance-of p1, p2, Lׅ/P;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    move-object v1, p2

    .line 19
    check-cast v1, Lׅ/P;

    .line 20
    .line 21
    :cond_2
    if-eqz v1, :cond_3

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-boolean p1, v1, Lׅ/P;->U:Z

    .line 25
    .line 26
    :cond_3
    return-void
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->x:Lׅ/s51;

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-boolean v3, v0, Lׅ/s51;->x:Z

    .line 12
    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    iget v0, v0, Lׅ/s51;->А:I

    .line 16
    .line 17
    iget v3, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->X:I

    .line 18
    .line 19
    if-ne v0, v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 36
    .line 37
    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->x:Lׅ/s51;

    .line 38
    .line 39
    iput v1, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->X:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->A:Landroid/view/View;

    .line 43
    .line 44
    iput v1, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->X:I

    .line 45
    .line 46
    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->x:Lׅ/s51;

    .line 47
    .line 48
    :cond_2
    :goto_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerListTransitionBase;->g0(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->K:Z

    .line 2
    .line 3
    return v0
.end method

.method public Х(Lׅ/aj0;Lׅ/vi0;Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/s51;)V
    .locals 3

    .line 1
    const-string p3, "null cannot be cast to non-null type com.maxmpz.widget.list.LayoutEngine"

    .line 2
    .line 3
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    move-object p3, p2

    .line 7
    check-cast p3, Lׅ/aj0;

    .line 8
    .line 9
    iget-object p3, p3, Lׅ/aj0;->B:Lׅ/p9;

    .line 10
    .line 11
    iget p3, p3, Lׅ/p9;->В:I

    .line 12
    .line 13
    invoke-virtual {p5, p3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 21
    .line 22
    iget p1, p1, Lׅ/p9;->В:I

    .line 23
    .line 24
    invoke-virtual {p4, p1}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lׅ/bj0;->B()I

    .line 32
    .line 33
    .line 34
    move-result p4

    .line 35
    int-to-float p4, p4

    .line 36
    invoke-virtual {p3}, Lׅ/bj0;->B()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    int-to-float v0, v0

    .line 41
    div-float/2addr p4, v0

    .line 42
    iget v0, p1, Lׅ/bj0;->B:I

    .line 43
    .line 44
    iget p1, p1, Lׅ/bj0;->A:I

    .line 45
    .line 46
    add-int/2addr v0, p1

    .line 47
    int-to-float p1, v0

    .line 48
    const/high16 v0, 0x40000000    # 2.0f

    .line 49
    .line 50
    div-float/2addr p1, v0

    .line 51
    iget v1, p3, Lׅ/bj0;->B:I

    .line 52
    .line 53
    iget v2, p3, Lׅ/bj0;->A:I

    .line 54
    .line 55
    add-int/2addr v1, v2

    .line 56
    int-to-float v1, v1

    .line 57
    div-float/2addr v1, v0

    .line 58
    sub-float/2addr v1, p1

    .line 59
    iget p1, p5, Lׅ/s51;->В:I

    .line 60
    .line 61
    invoke-interface {p2, p3, p1}, Lׅ/vi0;->А(Lׅ/bj0;I)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iget p5, p3, Lׅ/bj0;->B:I

    .line 66
    .line 67
    iget p3, p3, Lׅ/bj0;->A:I

    .line 68
    .line 69
    add-int/2addr p5, p3

    .line 70
    int-to-float p3, p5

    .line 71
    div-float/2addr p3, v0

    .line 72
    div-float/2addr v1, p4

    .line 73
    add-float/2addr v1, p3

    .line 74
    invoke-interface {p2, p1, v1, p4}, Lׅ/vi0;->c(FFF)V

    .line 75
    .line 76
    .line 77
    return-void
.end method
