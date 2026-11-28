.class public final LU3/n$h;
.super LU3/n$g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LU3/n$g<",
        "LU3/n$h;",
        ">;"
    }
.end annotation


# instance fields
.field public final H:I

.field public final L:I

.field public final M:I

.field public final Q:Z

.field public final T:I

.field public final U:Z

.field public final V:I

.field public final W:Z

.field public final X:Z

.field public final Y:Z

.field public final Z:I

.field public final a0:Z

.field public final b0:Ljava/lang/String;

.field public final e:Z

.field public final f:LU3/n$d;

.field public final g:Z

.field public final h:Z

.field public final j:Z

.field public final k:I

.field public final l:I

.field public final x:I

.field public final y:I


# direct methods
.method public constructor <init>(ILz3/N;ILU3/n$d;ILjava/lang/String;IZ)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    const/16 v6, 0x40

    .line 10
    .line 11
    const/4 v8, -0x1

    .line 12
    const/4 v9, 0x0

    .line 13
    const/4 v10, 0x1

    .line 14
    invoke-direct/range {p0 .. p3}, LU3/n$g;-><init>(ILz3/N;I)V

    .line 15
    .line 16
    .line 17
    iput-object v2, v0, LU3/n$h;->f:LU3/n$d;

    .line 18
    .line 19
    iget-boolean v11, v2, LU3/n$d;->x0:Z

    .line 20
    .line 21
    if-eqz v11, :cond_0

    .line 22
    .line 23
    const/16 v11, 0x18

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v11, 0x10

    .line 27
    .line 28
    :goto_0
    iput-boolean v9, v0, LU3/n$h;->U:Z

    .line 29
    .line 30
    const/high16 v12, -0x40800000    # -1.0f

    .line 31
    .line 32
    if-eqz p8, :cond_5

    .line 33
    .line 34
    iget-object v13, v0, LU3/n$g;->d:Lz3/r;

    .line 35
    .line 36
    iget v14, v13, Lz3/r;->v:I

    .line 37
    .line 38
    if-eq v14, v8, :cond_1

    .line 39
    .line 40
    iget v15, v2, Lz3/P;->a:I

    .line 41
    .line 42
    if-gt v14, v15, :cond_5

    .line 43
    .line 44
    :cond_1
    iget v14, v13, Lz3/r;->w:I

    .line 45
    .line 46
    if-eq v14, v8, :cond_2

    .line 47
    .line 48
    iget v15, v2, Lz3/P;->b:I

    .line 49
    .line 50
    if-gt v14, v15, :cond_5

    .line 51
    .line 52
    :cond_2
    iget v14, v13, Lz3/r;->z:F

    .line 53
    .line 54
    cmpl-float v15, v14, v12

    .line 55
    .line 56
    if-eqz v15, :cond_3

    .line 57
    .line 58
    iget v15, v2, Lz3/P;->c:I

    .line 59
    .line 60
    int-to-float v15, v15

    .line 61
    cmpg-float v14, v14, v15

    .line 62
    .line 63
    if-gtz v14, :cond_5

    .line 64
    .line 65
    :cond_3
    iget v13, v13, Lz3/r;->j:I

    .line 66
    .line 67
    if-eq v13, v8, :cond_4

    .line 68
    .line 69
    iget v14, v2, Lz3/P;->d:I

    .line 70
    .line 71
    if-gt v13, v14, :cond_5

    .line 72
    .line 73
    :cond_4
    move v13, v10

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    move v13, v9

    .line 76
    :goto_1
    iput-boolean v13, v0, LU3/n$h;->e:Z

    .line 77
    .line 78
    if-eqz p8, :cond_a

    .line 79
    .line 80
    iget-object v13, v0, LU3/n$g;->d:Lz3/r;

    .line 81
    .line 82
    iget v14, v13, Lz3/r;->v:I

    .line 83
    .line 84
    if-eq v14, v8, :cond_6

    .line 85
    .line 86
    iget v15, v2, Lz3/P;->e:I

    .line 87
    .line 88
    if-lt v14, v15, :cond_a

    .line 89
    .line 90
    :cond_6
    iget v14, v13, Lz3/r;->w:I

    .line 91
    .line 92
    if-eq v14, v8, :cond_7

    .line 93
    .line 94
    iget v15, v2, Lz3/P;->f:I

    .line 95
    .line 96
    if-lt v14, v15, :cond_a

    .line 97
    .line 98
    :cond_7
    iget v14, v13, Lz3/r;->z:F

    .line 99
    .line 100
    cmpl-float v15, v14, v12

    .line 101
    .line 102
    if-eqz v15, :cond_8

    .line 103
    .line 104
    iget v15, v2, Lz3/P;->g:I

    .line 105
    .line 106
    int-to-float v15, v15

    .line 107
    cmpl-float v14, v14, v15

    .line 108
    .line 109
    if-ltz v14, :cond_a

    .line 110
    .line 111
    :cond_8
    iget v13, v13, Lz3/r;->j:I

    .line 112
    .line 113
    if-eq v13, v8, :cond_9

    .line 114
    .line 115
    iget v14, v2, Lz3/P;->h:I

    .line 116
    .line 117
    if-lt v13, v14, :cond_a

    .line 118
    .line 119
    :cond_9
    move v13, v10

    .line 120
    goto :goto_2

    .line 121
    :cond_a
    move v13, v9

    .line 122
    :goto_2
    iput-boolean v13, v0, LU3/n$h;->g:Z

    .line 123
    .line 124
    invoke-static {v3, v9}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 125
    .line 126
    .line 127
    move-result v13

    .line 128
    iput-boolean v13, v0, LU3/n$h;->h:Z

    .line 129
    .line 130
    iget-object v13, v0, LU3/n$g;->d:Lz3/r;

    .line 131
    .line 132
    iget v14, v13, Lz3/r;->z:F

    .line 133
    .line 134
    cmpl-float v12, v14, v12

    .line 135
    .line 136
    if-eqz v12, :cond_b

    .line 137
    .line 138
    const/high16 v12, 0x41200000    # 10.0f

    .line 139
    .line 140
    cmpl-float v12, v14, v12

    .line 141
    .line 142
    if-ltz v12, :cond_b

    .line 143
    .line 144
    move v12, v10

    .line 145
    goto :goto_3

    .line 146
    :cond_b
    move v12, v9

    .line 147
    :goto_3
    iput-boolean v12, v0, LU3/n$h;->j:Z

    .line 148
    .line 149
    iget v12, v13, Lz3/r;->j:I

    .line 150
    .line 151
    iput v12, v0, LU3/n$h;->k:I

    .line 152
    .line 153
    iget v12, v13, Lz3/r;->v:I

    .line 154
    .line 155
    if-eq v12, v8, :cond_d

    .line 156
    .line 157
    iget v13, v13, Lz3/r;->w:I

    .line 158
    .line 159
    if-ne v13, v8, :cond_c

    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_c
    mul-int/2addr v12, v13

    .line 163
    goto :goto_5

    .line 164
    :cond_d
    :goto_4
    move v12, v8

    .line 165
    :goto_5
    iput v12, v0, LU3/n$h;->l:I

    .line 166
    .line 167
    move v12, v9

    .line 168
    :goto_6
    iget-object v13, v2, Lz3/P;->o:LUf/l0;

    .line 169
    .line 170
    iget v14, v13, LUf/l0;->d:I

    .line 171
    .line 172
    const v15, 0x7fffffff

    .line 173
    .line 174
    .line 175
    if-ge v12, v14, :cond_f

    .line 176
    .line 177
    iget-object v14, v0, LU3/n$g;->d:Lz3/r;

    .line 178
    .line 179
    invoke-virtual {v13, v12}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v13

    .line 183
    check-cast v13, Ljava/lang/String;

    .line 184
    .line 185
    invoke-static {v14, v13, v9}, LU3/n;->n(Lz3/r;Ljava/lang/String;Z)I

    .line 186
    .line 187
    .line 188
    move-result v13

    .line 189
    if-lez v13, :cond_e

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_e
    add-int/2addr v12, v10

    .line 193
    goto :goto_6

    .line 194
    :cond_f
    move v13, v9

    .line 195
    move v12, v15

    .line 196
    :goto_7
    iput v12, v0, LU3/n$h;->y:I

    .line 197
    .line 198
    iput v13, v0, LU3/n$h;->H:I

    .line 199
    .line 200
    iget-object v12, v0, LU3/n$g;->d:Lz3/r;

    .line 201
    .line 202
    iget v12, v12, Lz3/r;->f:I

    .line 203
    .line 204
    sget-object v13, LU3/n;->k:LUf/j0;

    .line 205
    .line 206
    iget v13, v2, Lz3/P;->p:I

    .line 207
    .line 208
    if-eqz v12, :cond_10

    .line 209
    .line 210
    if-ne v12, v13, :cond_10

    .line 211
    .line 212
    move v12, v15

    .line 213
    goto :goto_8

    .line 214
    :cond_10
    and-int/2addr v12, v13

    .line 215
    invoke-static {v12}, Ljava/lang/Integer;->bitCount(I)I

    .line 216
    .line 217
    .line 218
    move-result v12

    .line 219
    :goto_8
    iput v12, v0, LU3/n$h;->L:I

    .line 220
    .line 221
    iget-object v12, v0, LU3/n$g;->d:Lz3/r;

    .line 222
    .line 223
    iget v12, v12, Lz3/r;->f:I

    .line 224
    .line 225
    if-eqz v12, :cond_12

    .line 226
    .line 227
    and-int/2addr v12, v10

    .line 228
    if-eqz v12, :cond_11

    .line 229
    .line 230
    goto :goto_9

    .line 231
    :cond_11
    move v12, v9

    .line 232
    goto :goto_a

    .line 233
    :cond_12
    :goto_9
    move v12, v10

    .line 234
    :goto_a
    iput-boolean v12, v0, LU3/n$h;->Q:Z

    .line 235
    .line 236
    invoke-static/range {p6 .. p6}, LU3/n;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    if-nez v12, :cond_13

    .line 241
    .line 242
    move v12, v10

    .line 243
    goto :goto_b

    .line 244
    :cond_13
    move v12, v9

    .line 245
    :goto_b
    iget-object v14, v0, LU3/n$g;->d:Lz3/r;

    .line 246
    .line 247
    move-object/from16 v4, p6

    .line 248
    .line 249
    invoke-static {v14, v4, v12}, LU3/n;->n(Lz3/r;Ljava/lang/String;Z)I

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    iput v4, v0, LU3/n$h;->T:I

    .line 254
    .line 255
    iget-object v4, v0, LU3/n$g;->d:Lz3/r;

    .line 256
    .line 257
    iget-object v12, v4, Lz3/r;->o:Ljava/lang/String;

    .line 258
    .line 259
    and-int/lit16 v14, v3, 0x180

    .line 260
    .line 261
    const/16 v5, 0x100

    .line 262
    .line 263
    if-ne v14, v5, :cond_14

    .line 264
    .line 265
    invoke-static {v4}, LO3/y;->c(Lz3/r;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    if-eqz v4, :cond_14

    .line 270
    .line 271
    move-object v12, v4

    .line 272
    :cond_14
    move v4, v9

    .line 273
    :goto_c
    iget-object v7, v2, Lz3/P;->m:LUf/l0;

    .line 274
    .line 275
    move/from16 v16, v10

    .line 276
    .line 277
    iget v10, v7, LUf/l0;->d:I

    .line 278
    .line 279
    if-ge v4, v10, :cond_16

    .line 280
    .line 281
    if-eqz v12, :cond_15

    .line 282
    .line 283
    invoke-virtual {v7, v4}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v7

    .line 291
    if-eqz v7, :cond_15

    .line 292
    .line 293
    move v15, v4

    .line 294
    goto :goto_d

    .line 295
    :cond_15
    add-int/lit8 v4, v4, 0x1

    .line 296
    .line 297
    move/from16 v10, v16

    .line 298
    .line 299
    goto :goto_c

    .line 300
    :cond_16
    :goto_d
    iput v15, v0, LU3/n$h;->x:I

    .line 301
    .line 302
    iget-object v4, v0, LU3/n$g;->d:Lz3/r;

    .line 303
    .line 304
    iget-object v2, v2, Lz3/P;->n:LUf/l0;

    .line 305
    .line 306
    invoke-static {v4, v2}, LU3/n;->h(Lz3/r;LUf/l0;)I

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    iput v2, v0, LU3/n$h;->M:I

    .line 311
    .line 312
    const/16 v2, 0x80

    .line 313
    .line 314
    if-eq v14, v2, :cond_18

    .line 315
    .line 316
    if-ne v14, v5, :cond_17

    .line 317
    .line 318
    goto :goto_e

    .line 319
    :cond_17
    move v4, v9

    .line 320
    goto :goto_f

    .line 321
    :cond_18
    :goto_e
    move/from16 v4, v16

    .line 322
    .line 323
    :goto_f
    iput-boolean v4, v0, LU3/n$h;->W:Z

    .line 324
    .line 325
    if-ne v14, v2, :cond_19

    .line 326
    .line 327
    move/from16 v2, v16

    .line 328
    .line 329
    goto :goto_10

    .line 330
    :cond_19
    move v2, v9

    .line 331
    :goto_10
    iput-boolean v2, v0, LU3/n$h;->X:Z

    .line 332
    .line 333
    and-int/lit8 v4, v3, 0x40

    .line 334
    .line 335
    if-ne v4, v6, :cond_1a

    .line 336
    .line 337
    move/from16 v4, v16

    .line 338
    .line 339
    goto :goto_11

    .line 340
    :cond_1a
    move v4, v9

    .line 341
    :goto_11
    iput-boolean v4, v0, LU3/n$h;->Y:Z

    .line 342
    .line 343
    iput-object v12, v0, LU3/n$h;->b0:Ljava/lang/String;

    .line 344
    .line 345
    if-nez v12, :cond_1b

    .line 346
    .line 347
    :goto_12
    move v4, v9

    .line 348
    goto :goto_15

    .line 349
    :cond_1b
    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    .line 350
    .line 351
    .line 352
    move-result v4

    .line 353
    sparse-switch v4, :sswitch_data_0

    .line 354
    .line 355
    .line 356
    :goto_13
    move v4, v8

    .line 357
    goto :goto_14

    .line 358
    :sswitch_0
    const-string v4, "video/x-vnd.on2.vp9"

    .line 359
    .line 360
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v4

    .line 364
    if-nez v4, :cond_1c

    .line 365
    .line 366
    goto :goto_13

    .line 367
    :cond_1c
    const/4 v4, 0x4

    .line 368
    goto :goto_14

    .line 369
    :sswitch_1
    const-string v4, "video/avc"

    .line 370
    .line 371
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    if-nez v4, :cond_1d

    .line 376
    .line 377
    goto :goto_13

    .line 378
    :cond_1d
    const/4 v4, 0x3

    .line 379
    goto :goto_14

    .line 380
    :sswitch_2
    const-string v4, "video/hevc"

    .line 381
    .line 382
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    if-nez v4, :cond_1e

    .line 387
    .line 388
    goto :goto_13

    .line 389
    :cond_1e
    const/4 v4, 0x2

    .line 390
    goto :goto_14

    .line 391
    :sswitch_3
    const-string v4, "video/av01"

    .line 392
    .line 393
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    if-nez v4, :cond_1f

    .line 398
    .line 399
    goto :goto_13

    .line 400
    :cond_1f
    move/from16 v4, v16

    .line 401
    .line 402
    goto :goto_14

    .line 403
    :sswitch_4
    const-string v4, "video/dolby-vision"

    .line 404
    .line 405
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v4

    .line 409
    if-nez v4, :cond_20

    .line 410
    .line 411
    goto :goto_13

    .line 412
    :cond_20
    move v4, v9

    .line 413
    :goto_14
    packed-switch v4, :pswitch_data_0

    .line 414
    .line 415
    .line 416
    goto :goto_12

    .line 417
    :pswitch_0
    const/4 v4, 0x2

    .line 418
    goto :goto_15

    .line 419
    :pswitch_1
    move/from16 v4, v16

    .line 420
    .line 421
    goto :goto_15

    .line 422
    :pswitch_2
    const/4 v4, 0x3

    .line 423
    goto :goto_15

    .line 424
    :pswitch_3
    const/4 v4, 0x4

    .line 425
    goto :goto_15

    .line 426
    :pswitch_4
    const/4 v4, 0x5

    .line 427
    :goto_15
    iput v4, v0, LU3/n$h;->Z:I

    .line 428
    .line 429
    if-eqz v2, :cond_23

    .line 430
    .line 431
    iget-object v2, v0, LU3/n$g;->d:Lz3/r;

    .line 432
    .line 433
    iget-object v2, v2, Lz3/r;->E:Lz3/l;

    .line 434
    .line 435
    if-eqz v2, :cond_22

    .line 436
    .line 437
    const/4 v4, 0x7

    .line 438
    iget v2, v2, Lz3/l;->c:I

    .line 439
    .line 440
    if-eq v2, v4, :cond_21

    .line 441
    .line 442
    const/4 v4, 0x6

    .line 443
    if-ne v2, v4, :cond_23

    .line 444
    .line 445
    :cond_21
    move/from16 v2, v16

    .line 446
    .line 447
    goto :goto_16

    .line 448
    :cond_22
    sget-object v2, Lz3/l;->h:Lz3/l;

    .line 449
    .line 450
    :cond_23
    move v2, v9

    .line 451
    :goto_16
    iput-boolean v2, v0, LU3/n$h;->a0:Z

    .line 452
    .line 453
    and-int/lit16 v2, v13, 0x4000

    .line 454
    .line 455
    if-eqz v2, :cond_25

    .line 456
    .line 457
    iget-object v2, v1, Lz3/N;->d:[Lz3/r;

    .line 458
    .line 459
    aget-object v4, v2, p3

    .line 460
    .line 461
    iget v4, v4, Lz3/r;->f:I

    .line 462
    .line 463
    and-int/lit16 v4, v4, 0x4000

    .line 464
    .line 465
    if-nez v4, :cond_25

    .line 466
    .line 467
    move v4, v9

    .line 468
    :goto_17
    iget v5, v1, Lz3/N;->a:I

    .line 469
    .line 470
    if-ge v4, v5, :cond_25

    .line 471
    .line 472
    aget-object v5, v2, v4

    .line 473
    .line 474
    iget v5, v5, Lz3/r;->f:I

    .line 475
    .line 476
    and-int/lit16 v5, v5, 0x4000

    .line 477
    .line 478
    if-eqz v5, :cond_24

    .line 479
    .line 480
    iput v9, v0, LU3/n$h;->V:I

    .line 481
    .line 482
    return-void

    .line 483
    :cond_24
    add-int/lit8 v4, v4, 0x1

    .line 484
    .line 485
    goto :goto_17

    .line 486
    :cond_25
    iget-object v1, v0, LU3/n$h;->f:LU3/n$d;

    .line 487
    .line 488
    iget-boolean v2, v1, LU3/n$d;->B0:Z

    .line 489
    .line 490
    invoke-static {v3, v2}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 491
    .line 492
    .line 493
    move-result v2

    .line 494
    if-nez v2, :cond_26

    .line 495
    .line 496
    goto :goto_18

    .line 497
    :cond_26
    iget-boolean v2, v0, LU3/n$h;->e:Z

    .line 498
    .line 499
    if-nez v2, :cond_27

    .line 500
    .line 501
    iget-boolean v4, v1, LU3/n$d;->w0:Z

    .line 502
    .line 503
    if-nez v4, :cond_27

    .line 504
    .line 505
    :goto_18
    move v7, v9

    .line 506
    goto :goto_19

    .line 507
    :cond_27
    invoke-static {v3, v9}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 508
    .line 509
    .line 510
    move-result v4

    .line 511
    if-eqz v4, :cond_28

    .line 512
    .line 513
    iget-boolean v4, v0, LU3/n$h;->g:Z

    .line 514
    .line 515
    if-eqz v4, :cond_28

    .line 516
    .line 517
    if-eqz v2, :cond_28

    .line 518
    .line 519
    iget-object v2, v0, LU3/n$g;->d:Lz3/r;

    .line 520
    .line 521
    iget v2, v2, Lz3/r;->j:I

    .line 522
    .line 523
    if-eq v2, v8, :cond_28

    .line 524
    .line 525
    iget-boolean v2, v1, Lz3/P;->G:Z

    .line 526
    .line 527
    if-nez v2, :cond_28

    .line 528
    .line 529
    iget-boolean v1, v1, Lz3/P;->F:Z

    .line 530
    .line 531
    if-nez v1, :cond_28

    .line 532
    .line 533
    and-int v1, v3, v11

    .line 534
    .line 535
    if-eqz v1, :cond_28

    .line 536
    .line 537
    const/4 v7, 0x2

    .line 538
    goto :goto_19

    .line 539
    :cond_28
    move/from16 v7, v16

    .line 540
    .line 541
    :goto_19
    iput v7, v0, LU3/n$h;->V:I

    .line 542
    .line 543
    return-void

    .line 544
    nop

    .line 545
    :sswitch_data_0
    .sparse-switch
        -0x6e5534ef -> :sswitch_4
        -0x631b55f6 -> :sswitch_3
        -0x63185e82 -> :sswitch_2
        0x4f62373a -> :sswitch_1
        0x5f50bed9 -> :sswitch_0
    .end sparse-switch

    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static g(LU3/n$h;LU3/n$h;)I
    .locals 4

    .line 1
    sget-object v0, LUf/v;->a:LUf/v$a;

    .line 2
    .line 3
    iget-boolean v1, p0, LU3/n$h;->h:Z

    .line 4
    .line 5
    iget-boolean v2, p1, LU3/n$h;->h:Z

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LUf/v$a;->c(ZZ)LUf/v;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, LU3/n$h;->y:I

    .line 12
    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v2, p1, LU3/n$h;->y:I

    .line 18
    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, LUf/h0;->a:LUf/h0;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    sget-object v3, LUf/p0;->a:LUf/p0;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget v1, p0, LU3/n$h;->H:I

    .line 35
    .line 36
    iget v2, p1, LU3/n$h;->H:I

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, LUf/v;->a(II)LUf/v;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget v1, p0, LU3/n$h;->L:I

    .line 43
    .line 44
    iget v2, p1, LU3/n$h;->L:I

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, LUf/v;->a(II)LUf/v;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget v1, p0, LU3/n$h;->M:I

    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget v2, p1, LU3/n$h;->M:I

    .line 57
    .line 58
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v1, v2, v3}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-boolean v1, p0, LU3/n$h;->Q:Z

    .line 67
    .line 68
    iget-boolean v2, p1, LU3/n$h;->Q:Z

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2}, LUf/v;->c(ZZ)LUf/v;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget v1, p0, LU3/n$h;->T:I

    .line 75
    .line 76
    iget v2, p1, LU3/n$h;->T:I

    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, LUf/v;->a(II)LUf/v;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-boolean v1, p0, LU3/n$h;->j:Z

    .line 83
    .line 84
    iget-boolean v2, p1, LU3/n$h;->j:Z

    .line 85
    .line 86
    invoke-virtual {v0, v1, v2}, LUf/v;->c(ZZ)LUf/v;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-boolean v1, p0, LU3/n$h;->e:Z

    .line 91
    .line 92
    iget-boolean v2, p1, LU3/n$h;->e:Z

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2}, LUf/v;->c(ZZ)LUf/v;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-boolean v1, p0, LU3/n$h;->g:Z

    .line 99
    .line 100
    iget-boolean v2, p1, LU3/n$h;->g:Z

    .line 101
    .line 102
    invoke-virtual {v0, v1, v2}, LUf/v;->c(ZZ)LUf/v;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iget v1, p0, LU3/n$h;->x:I

    .line 107
    .line 108
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iget v2, p1, LU3/n$h;->x:I

    .line 113
    .line 114
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v0, v1, v2, v3}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iget-boolean v1, p0, LU3/n$h;->W:Z

    .line 123
    .line 124
    iget-boolean v2, p1, LU3/n$h;->W:Z

    .line 125
    .line 126
    invoke-virtual {v0, v1, v2}, LUf/v;->c(ZZ)LUf/v;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iget-boolean p0, p0, LU3/n$h;->Y:Z

    .line 131
    .line 132
    iget-boolean p1, p1, LU3/n$h;->Y:Z

    .line 133
    .line 134
    invoke-virtual {v0, p0, p1}, LUf/v;->c(ZZ)LUf/v;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p0}, LUf/v;->e()I

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    return p0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LU3/n$h;->V:I

    .line 2
    .line 3
    return p0
.end method

.method public final e(LU3/n$g;)Z
    .locals 2

    .line 1
    check-cast p1, LU3/n$h;

    .line 2
    .line 3
    iget-boolean v0, p0, LU3/n$h;->U:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LU3/n$h;->b0:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v1, p1, LU3/n$h;->b0:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LU3/n$h;->f:LU3/n$d;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-boolean v0, p1, LU3/n$h;->W:Z

    .line 23
    .line 24
    iget-boolean v1, p0, LU3/n$h;->W:Z

    .line 25
    .line 26
    if-ne v1, v0, :cond_1

    .line 27
    .line 28
    iget-boolean v0, p0, LU3/n$h;->Y:Z

    .line 29
    .line 30
    iget-boolean v1, p1, LU3/n$h;->Y:Z

    .line 31
    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, LU3/n$g;->d:Lz3/r;

    .line 35
    .line 36
    iget-object p0, p0, Lz3/r;->Q:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, p1, LU3/n$g;->d:Lz3/r;

    .line 39
    .line 40
    iget-object p1, p1, Lz3/r;->Q:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_1
    const/4 p0, 0x0

    .line 51
    return p0
.end method
