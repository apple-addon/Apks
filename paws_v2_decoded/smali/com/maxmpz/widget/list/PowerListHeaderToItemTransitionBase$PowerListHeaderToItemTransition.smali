.class public abstract Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition;
.super Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "PowerListHeaderToItemTransition"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListBackHeaderToItemTransition;,
        Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListBackSwipeHeaderToItemTransition;,
        Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListForwardHeaderToItemTransition;,
        Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListForwardSwipeHeaderToItemTransition;
    }
.end annotation


# instance fields
.field public final p:Z

.field public final р:Z


# direct methods
.method public constructor <init>(ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition;->р:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition;->p:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 19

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
    move/from16 v7, p4

    .line 8
    .line 9
    iget-object v8, v6, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return v9

    .line 15
    :cond_0
    iget-object v0, v1, Lׅ/k32;->A:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v11, v0

    .line 18
    check-cast v11, Lׅ/aj0;

    .line 19
    .line 20
    move-object/from16 v0, p7

    .line 21
    .line 22
    iput-object v0, v5, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 23
    .line 24
    invoke-virtual {v8}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 25
    .line 26
    .line 27
    move-result-object v10

    .line 28
    instance-of v12, v10, Lׅ/k0;

    .line 29
    .line 30
    if-eqz v12, :cond_1

    .line 31
    .line 32
    move-object v0, v10

    .line 33
    check-cast v0, Lׅ/k0;

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object v0, v0, Lׅ/xk;->K:Lׅ/ct;

    .line 42
    .line 43
    invoke-static {v0}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    iput v7, v0, Lׅ/ct;->А:I

    .line 50
    .line 51
    move-object v14, v0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v14, 0x0

    .line 54
    :goto_0
    iget-object v0, v6, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 55
    .line 56
    iget-boolean v2, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition;->р:Z

    .line 57
    .line 58
    move/from16 v3, p5

    .line 59
    .line 60
    move/from16 v4, p6

    .line 61
    .line 62
    invoke-virtual/range {v0 .. v5}, Lׅ/l32;->В(Lׅ/k32;ZZZLcom/maxmpz/widget/list/PowerListTransitionBase;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_18

    .line 67
    .line 68
    const/4 v0, -0x1

    .line 69
    const/4 v1, 0x1

    .line 70
    if-eq v7, v0, :cond_6

    .line 71
    .line 72
    if-eqz v14, :cond_6

    .line 73
    .line 74
    invoke-static {v11, v7}, Lׅ/pl2;->В(Lׅ/aj0;I)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput-boolean v0, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->P:Z

    .line 79
    .line 80
    invoke-virtual {v8, v1, v9}, Lׅ/ej0;->р(ZZ)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v8}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget v3, v14, Lׅ/ct;->B:I

    .line 88
    .line 89
    invoke-static {v11, v3, v7}, Lׅ/s21;->H(Lׅ/aj0;II)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_5

    .line 94
    .line 95
    instance-of v3, v0, Lׅ/k0;

    .line 96
    .line 97
    if-eqz v3, :cond_2

    .line 98
    .line 99
    move-object v3, v0

    .line 100
    check-cast v3, Lׅ/k0;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    const/4 v3, 0x0

    .line 104
    :goto_1
    if-eqz v3, :cond_3

    .line 105
    .line 106
    iget-object v3, v3, Lׅ/k0;->O:Lׅ/xk;

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    const/4 v3, 0x0

    .line 110
    :goto_2
    if-eqz v3, :cond_5

    .line 111
    .line 112
    invoke-virtual {v3}, Lׅ/xk;->А()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_5

    .line 117
    .line 118
    new-instance v4, Lׅ/bj0;

    .line 119
    .line 120
    invoke-direct {v4}, Lׅ/bj0;-><init>()V

    .line 121
    .line 122
    .line 123
    iget v15, v14, Lׅ/ct;->B:I

    .line 124
    .line 125
    invoke-static {v11, v15, v7, v4}, Lׅ/s21;->E(Lׅ/aj0;IILׅ/bj0;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_5

    .line 130
    .line 131
    iput-object v6, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->A:Lcom/maxmpz/widget/list/PowerList;

    .line 132
    .line 133
    iput-object v14, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->X:Lׅ/ct;

    .line 134
    .line 135
    check-cast v0, Lׅ/k0;

    .line 136
    .line 137
    iput-object v0, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->x:Lׅ/k0;

    .line 138
    .line 139
    iget-object v0, v11, Lׅ/aj0;->B:Lׅ/p9;

    .line 140
    .line 141
    iget v0, v0, Lׅ/p9;->В:I

    .line 142
    .line 143
    iget-object v3, v3, Lׅ/xk;->p:Lׅ/s51;

    .line 144
    .line 145
    if-nez v0, :cond_4

    .line 146
    .line 147
    iput-object v4, v3, Lׅ/s51;->Х:Lׅ/bj0;

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_4
    iput-object v4, v3, Lׅ/s51;->X:Lׅ/bj0;

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_5
    const/4 v4, 0x0

    .line 154
    :goto_3
    if-eqz v4, :cond_6

    .line 155
    .line 156
    iget v0, v4, Lׅ/bj0;->В:I

    .line 157
    .line 158
    iget v3, v4, Lׅ/bj0;->B:I

    .line 159
    .line 160
    invoke-virtual {v4}, Lׅ/bj0;->Р()I

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    invoke-virtual {v4}, Lׅ/bj0;->B()I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    goto :goto_4

    .line 169
    :cond_6
    const/4 v0, 0x0

    .line 170
    const/4 v3, 0x0

    .line 171
    const/4 v4, 0x0

    .line 172
    const/4 v7, 0x0

    .line 173
    :goto_4
    if-eqz v12, :cond_f

    .line 174
    .line 175
    instance-of v12, v11, Lׅ/k0;

    .line 176
    .line 177
    if-eqz v12, :cond_f

    .line 178
    .line 179
    move-object v12, v10

    .line 180
    check-cast v12, Lׅ/k0;

    .line 181
    .line 182
    iget-object v12, v12, Lׅ/k0;->O:Lׅ/xk;

    .line 183
    .line 184
    move-object v14, v11

    .line 185
    check-cast v14, Lׅ/k0;

    .line 186
    .line 187
    iget-object v14, v14, Lׅ/k0;->O:Lׅ/xk;

    .line 188
    .line 189
    if-eqz v12, :cond_f

    .line 190
    .line 191
    if-eqz v14, :cond_f

    .line 192
    .line 193
    invoke-virtual {v14}, Lׅ/xk;->А()Z

    .line 194
    .line 195
    .line 196
    move-result v15

    .line 197
    if-eqz v15, :cond_f

    .line 198
    .line 199
    iget-object v15, v12, Lׅ/xk;->p:Lׅ/s51;

    .line 200
    .line 201
    iget-object v15, v15, Lׅ/s51;->A:Landroid/view/View;

    .line 202
    .line 203
    if-nez v15, :cond_7

    .line 204
    .line 205
    goto/16 :goto_b

    .line 206
    .line 207
    :cond_7
    iget-object v15, v10, Lׅ/aj0;->B:Lׅ/p9;

    .line 208
    .line 209
    iget v15, v15, Lׅ/p9;->В:I

    .line 210
    .line 211
    if-nez v15, :cond_8

    .line 212
    .line 213
    const/4 v15, 0x1

    .line 214
    goto :goto_5

    .line 215
    :cond_8
    const/4 v15, 0x0

    .line 216
    :goto_5
    iget-object v14, v14, Lׅ/xk;->p:Lׅ/s51;

    .line 217
    .line 218
    iget-object v12, v12, Lׅ/xk;->Р:Lׅ/s51;

    .line 219
    .line 220
    invoke-virtual {v14, v15}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 221
    .line 222
    .line 223
    move-result-object v13

    .line 224
    if-eqz v12, :cond_f

    .line 225
    .line 226
    iget-boolean v9, v12, Lׅ/s51;->x:Z

    .line 227
    .line 228
    if-nez v9, :cond_f

    .line 229
    .line 230
    iget-object v9, v12, Lׅ/s51;->A:Landroid/view/View;

    .line 231
    .line 232
    instance-of v1, v9, Landroid/view/ViewGroup;

    .line 233
    .line 234
    if-eqz v1, :cond_9

    .line 235
    .line 236
    check-cast v9, Landroid/view/ViewGroup;

    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_9
    const/4 v9, 0x0

    .line 240
    :goto_6
    iget-object v1, v14, Lׅ/s51;->A:Landroid/view/View;

    .line 241
    .line 242
    instance-of v14, v1, Landroid/view/ViewGroup;

    .line 243
    .line 244
    if-eqz v14, :cond_a

    .line 245
    .line 246
    check-cast v1, Landroid/view/ViewGroup;

    .line 247
    .line 248
    goto :goto_7

    .line 249
    :cond_a
    const/4 v1, 0x0

    .line 250
    :goto_7
    iget-object v14, v10, Lׅ/aj0;->B:Lׅ/p9;

    .line 251
    .line 252
    iget v14, v14, Lׅ/p9;->В:I

    .line 253
    .line 254
    invoke-virtual {v12, v14}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 255
    .line 256
    .line 257
    move-result-object v14

    .line 258
    if-eqz v9, :cond_f

    .line 259
    .line 260
    if-eqz v1, :cond_f

    .line 261
    .line 262
    if-eqz v13, :cond_f

    .line 263
    .line 264
    invoke-virtual {v13}, Lׅ/bj0;->A()Z

    .line 265
    .line 266
    .line 267
    move-result v16

    .line 268
    if-nez v16, :cond_f

    .line 269
    .line 270
    invoke-virtual {v14}, Lׅ/bj0;->A()Z

    .line 271
    .line 272
    .line 273
    move-result v14

    .line 274
    if-nez v14, :cond_f

    .line 275
    .line 276
    invoke-virtual {v12, v15}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    invoke-virtual {v12, v13}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 281
    .line 282
    .line 283
    iget v13, v13, Lׅ/bj0;->х:I

    .line 284
    .line 285
    const v14, 0x7f0d027d

    .line 286
    .line 287
    .line 288
    if-ne v13, v14, :cond_b

    .line 289
    .line 290
    goto :goto_8

    .line 291
    :cond_b
    const/4 v14, 0x0

    .line 292
    :goto_8
    invoke-virtual {v12, v14}, Lׅ/bj0;->H(I)V

    .line 293
    .line 294
    .line 295
    const v12, 0x7f0d001d

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 303
    .line 304
    iput-object v1, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->y:Lcom/maxmpz/widget/base/FastTextView;

    .line 305
    .line 306
    invoke-virtual {v9, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 311
    .line 312
    iput-object v1, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->H:Lcom/maxmpz/widget/base/FastTextView;

    .line 313
    .line 314
    if-eqz v1, :cond_d

    .line 315
    .line 316
    if-nez v14, :cond_c

    .line 317
    .line 318
    const v14, 0x7f0d0133

    .line 319
    .line 320
    .line 321
    :cond_c
    invoke-virtual {v1, v14}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    goto :goto_9

    .line 326
    :cond_d
    const/4 v1, 0x0

    .line 327
    :goto_9
    instance-of v9, v1, Lׅ/nm1;

    .line 328
    .line 329
    if-eqz v9, :cond_e

    .line 330
    .line 331
    move-object v13, v1

    .line 332
    check-cast v13, Lׅ/nm1;

    .line 333
    .line 334
    goto :goto_a

    .line 335
    :cond_e
    const/4 v13, 0x0

    .line 336
    :goto_a
    iput-object v13, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->Р:Lׅ/nm1;

    .line 337
    .line 338
    const/4 v9, 0x1

    .line 339
    goto :goto_b

    .line 340
    :cond_f
    const/4 v9, 0x0

    .line 341
    :goto_b
    iget-boolean v1, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition;->p:Z

    .line 342
    .line 343
    if-eqz v1, :cond_10

    .line 344
    .line 345
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 346
    .line 347
    .line 348
    move-result v12

    .line 349
    if-eqz v2, :cond_11

    .line 350
    .line 351
    neg-int v2, v12

    .line 352
    move v12, v2

    .line 353
    goto :goto_c

    .line 354
    :cond_10
    const/4 v12, 0x0

    .line 355
    :cond_11
    :goto_c
    iget-object v2, v11, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 356
    .line 357
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    neg-int v2, v2

    .line 362
    const/4 v13, 0x2

    .line 363
    div-int/2addr v2, v13

    .line 364
    add-int/2addr v4, v3

    .line 365
    add-int v15, v2, v4

    .line 366
    .line 367
    const/4 v2, 0x2

    .line 368
    const/4 v13, 0x0

    .line 369
    const/16 v16, 0x1

    .line 370
    .line 371
    const/16 v17, 0x0

    .line 372
    .line 373
    move v14, v12

    .line 374
    invoke-static/range {v10 .. v17}, Lׅ/pl2;->A(Lׅ/aj0;Lׅ/aj0;IIIIZZ)V

    .line 375
    .line 376
    .line 377
    if-nez v1, :cond_14

    .line 378
    .line 379
    if-eqz v9, :cond_14

    .line 380
    .line 381
    instance-of v1, v11, Lׅ/k0;

    .line 382
    .line 383
    if-eqz v1, :cond_14

    .line 384
    .line 385
    move-object v1, v11

    .line 386
    check-cast v1, Lׅ/k0;

    .line 387
    .line 388
    invoke-virtual {v1}, Lׅ/k0;->A()I

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    const/4 v9, 0x1

    .line 393
    if-le v1, v9, :cond_14

    .line 394
    .line 395
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 400
    .line 401
    .line 402
    move-result v6

    .line 403
    instance-of v9, v10, Lׅ/k0;

    .line 404
    .line 405
    if-eqz v9, :cond_13

    .line 406
    .line 407
    check-cast v10, Lׅ/k0;

    .line 408
    .line 409
    add-int v9, v0, v7

    .line 410
    .line 411
    add-int/2addr v9, v0

    .line 412
    add-int/2addr v4, v3

    .line 413
    iget-object v12, v10, Lׅ/k0;->i:Landroid/graphics/Rect;

    .line 414
    .line 415
    if-nez v12, :cond_12

    .line 416
    .line 417
    new-instance v12, Landroid/graphics/Rect;

    .line 418
    .line 419
    invoke-direct {v12}, Landroid/graphics/Rect;-><init>()V

    .line 420
    .line 421
    .line 422
    iput-object v12, v10, Lׅ/k0;->i:Landroid/graphics/Rect;

    .line 423
    .line 424
    :cond_12
    invoke-virtual {v12, v0, v3, v9, v4}, Landroid/graphics/Rect;->set(IIII)V

    .line 425
    .line 426
    .line 427
    iput v2, v10, Lׅ/k0;->c:I

    .line 428
    .line 429
    :cond_13
    instance-of v2, v11, Lׅ/k0;

    .line 430
    .line 431
    if-eqz v2, :cond_14

    .line 432
    .line 433
    check-cast v11, Lׅ/k0;

    .line 434
    .line 435
    add-int/2addr v7, v0

    .line 436
    move/from16 p2, v0

    .line 437
    .line 438
    move/from16 p5, v1

    .line 439
    .line 440
    move/from16 p3, v3

    .line 441
    .line 442
    move/from16 p6, v6

    .line 443
    .line 444
    move/from16 p4, v7

    .line 445
    .line 446
    move-object/from16 p1, v11

    .line 447
    .line 448
    invoke-static/range {p1 .. p6}, Lׅ/pl2;->А(Lׅ/k0;IIIII)V

    .line 449
    .line 450
    .line 451
    :cond_14
    const/4 v0, 0x0

    .line 452
    const/4 v9, 0x1

    .line 453
    invoke-virtual {v8, v0, v9}, Lׅ/ej0;->р(ZZ)V

    .line 454
    .line 455
    .line 456
    iget-object v0, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->y:Lcom/maxmpz/widget/base/FastTextView;

    .line 457
    .line 458
    if-eqz v0, :cond_17

    .line 459
    .line 460
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 461
    .line 462
    .line 463
    move-result v1

    .line 464
    if-nez v1, :cond_15

    .line 465
    .line 466
    const/4 v1, 0x4

    .line 467
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 468
    .line 469
    .line 470
    iput-boolean v9, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->K:Z

    .line 471
    .line 472
    :cond_15
    iget-object v1, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->H:Lcom/maxmpz/widget/base/FastTextView;

    .line 473
    .line 474
    iget-object v2, v5, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->Р:Lׅ/nm1;

    .line 475
    .line 476
    if-eqz v1, :cond_16

    .line 477
    .line 478
    if-eqz v2, :cond_16

    .line 479
    .line 480
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->h()I

    .line 481
    .line 482
    .line 483
    move-result v3

    .line 484
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->h()I

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    sub-int/2addr v3, v4

    .line 489
    int-to-float v3, v3

    .line 490
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    mul-float v4, v4, v3

    .line 495
    .line 496
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->i()I

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->i()I

    .line 505
    .line 506
    .line 507
    move-result v4

    .line 508
    sub-int/2addr v1, v4

    .line 509
    int-to-float v1, v1

    .line 510
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 511
    .line 512
    .line 513
    move-result v4

    .line 514
    mul-float v4, v4, v1

    .line 515
    .line 516
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    iget-object v2, v2, Lׅ/nm1;->р:Landroid/graphics/Rect;

    .line 521
    .line 522
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 527
    .line 528
    .line 529
    move-result v6

    .line 530
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 531
    .line 532
    .line 533
    move-result v7

    .line 534
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 535
    .line 536
    .line 537
    move-result v8

    .line 538
    add-int/2addr v8, v7

    .line 539
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 544
    .line 545
    .line 546
    move-result v7

    .line 547
    add-int/2addr v7, v0

    .line 548
    invoke-virtual {v2, v4, v6, v8, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 549
    .line 550
    .line 551
    neg-int v0, v3

    .line 552
    neg-int v1, v1

    .line 553
    invoke-virtual {v2, v0, v1}, Landroid/graphics/Rect;->offset(II)V

    .line 554
    .line 555
    .line 556
    const/4 v9, 0x1

    .line 557
    return v9

    .line 558
    :cond_16
    const/4 v9, 0x1

    .line 559
    :cond_17
    return v9

    .line 560
    :cond_18
    const/4 v0, 0x0

    .line 561
    iput-object v0, v5, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 562
    .line 563
    const/16 v18, 0x0

    .line 564
    .line 565
    return v18
.end method
