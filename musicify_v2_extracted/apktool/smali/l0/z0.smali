.class public final Ll0/z0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ll0/b$a$b;

.field public final b:Ll0/t0;

.field public final c:Ljava/lang/Object;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:LE1/L;

.field public k:Lz1/Q;

.field public l:LE1/B;

.field public m:LU0/d;

.field public n:LU0/d;

.field public final o:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

.field public final p:[F

.field public final q:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Ll0/b$a$b;Ll0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/z0;->a:Ll0/b$a$b;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/z0;->b:Ll0/t0;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Ll0/z0;->c:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance p1, Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 16
    .line 17
    invoke-direct {p1}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Ll0/z0;->o:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 21
    .line 22
    invoke-static {}, LV0/T;->a()[F

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Ll0/z0;->p:[F

    .line 27
    .line 28
    new-instance p1, Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Ll0/z0;->q:Landroid/graphics/Matrix;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, Ll0/z0;->b:Ll0/t0;

    .line 4
    .line 5
    invoke-virtual {v2}, Ll0/t0;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    iget-object v4, v2, Ll0/t0;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v3, v4}, Landroid/view/inputmethod/InputMethodManager;->isActive(Landroid/view/View;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_18

    .line 16
    .line 17
    iget-object v3, v0, Ll0/z0;->j:LE1/L;

    .line 18
    .line 19
    if-eqz v3, :cond_18

    .line 20
    .line 21
    iget-object v3, v0, Ll0/z0;->l:LE1/B;

    .line 22
    .line 23
    if-eqz v3, :cond_18

    .line 24
    .line 25
    iget-object v3, v0, Ll0/z0;->k:Lz1/Q;

    .line 26
    .line 27
    if-eqz v3, :cond_18

    .line 28
    .line 29
    iget-object v3, v0, Ll0/z0;->m:LU0/d;

    .line 30
    .line 31
    if-eqz v3, :cond_18

    .line 32
    .line 33
    iget-object v3, v0, Ll0/z0;->n:LU0/d;

    .line 34
    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    goto/16 :goto_d

    .line 38
    .line 39
    :cond_0
    iget-object v3, v0, Ll0/z0;->p:[F

    .line 40
    .line 41
    invoke-static {v3}, LV0/T;->d([F)V

    .line 42
    .line 43
    .line 44
    iget-object v5, v0, Ll0/z0;->a:Ll0/b$a$b;

    .line 45
    .line 46
    iget-object v5, v5, Ll0/b$a$b;->a:Ll0/w0;

    .line 47
    .line 48
    iget-object v5, v5, Ll0/w0;->T:Lz0/C0;

    .line 49
    .line 50
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Lm1/A;

    .line 55
    .line 56
    if-eqz v5, :cond_3

    .line 57
    .line 58
    invoke-interface {v5}, Lm1/A;->b()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v5, 0x0

    .line 66
    :goto_0
    if-nez v5, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-interface {v5, v3}, Lm1/A;->u([F)V

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_1
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    iget-object v5, v0, Ll0/z0;->n:LU0/d;

    .line 75
    .line 76
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget v5, v5, LU0/d;->a:F

    .line 80
    .line 81
    neg-float v5, v5

    .line 82
    iget-object v6, v0, Ll0/z0;->n:LU0/d;

    .line 83
    .line 84
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget v6, v6, LU0/d;->b:F

    .line 88
    .line 89
    neg-float v6, v6

    .line 90
    invoke-static {v3, v5, v6}, LV0/T;->f([FFF)V

    .line 91
    .line 92
    .line 93
    iget-object v5, v0, Ll0/z0;->q:Landroid/graphics/Matrix;

    .line 94
    .line 95
    invoke-static {v5, v3}, LP0/o;->n(Landroid/graphics/Matrix;[F)V

    .line 96
    .line 97
    .line 98
    iget-object v3, v0, Ll0/z0;->j:LE1/L;

    .line 99
    .line 100
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object v6, v0, Ll0/z0;->l:LE1/B;

    .line 104
    .line 105
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v7, v0, Ll0/z0;->k:Lz1/Q;

    .line 109
    .line 110
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    iget-object v8, v0, Ll0/z0;->m:LU0/d;

    .line 114
    .line 115
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v9, v0, Ll0/z0;->n:LU0/d;

    .line 119
    .line 120
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-boolean v10, v0, Ll0/z0;->f:Z

    .line 124
    .line 125
    iget-boolean v11, v0, Ll0/z0;->g:Z

    .line 126
    .line 127
    iget-boolean v12, v0, Ll0/z0;->h:Z

    .line 128
    .line 129
    iget-boolean v13, v0, Ll0/z0;->i:Z

    .line 130
    .line 131
    iget-object v14, v0, Ll0/z0;->o:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 132
    .line 133
    invoke-virtual {v14}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->reset()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v14, v5}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setMatrix(Landroid/graphics/Matrix;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 137
    .line 138
    .line 139
    move-object/from16 v21, v2

    .line 140
    .line 141
    const/4 v5, 0x1

    .line 142
    iget-wide v1, v3, LE1/L;->b:J

    .line 143
    .line 144
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    invoke-static {v1, v2}, Lz1/W;->f(J)I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-virtual {v14, v15, v1}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setSelectionRange(II)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 153
    .line 154
    .line 155
    if-eqz v10, :cond_b

    .line 156
    .line 157
    if-gez v15, :cond_4

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_4
    invoke-interface {v6, v15}, LE1/B;->b(I)I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    invoke-virtual {v7, v2}, Lz1/Q;->c(I)LU0/d;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    const/16 v15, 0x20

    .line 169
    .line 170
    move/from16 v23, v5

    .line 171
    .line 172
    move-object/from16 v22, v6

    .line 173
    .line 174
    iget-wide v5, v7, Lz1/Q;->c:J

    .line 175
    .line 176
    shr-long/2addr v5, v15

    .line 177
    long-to-int v5, v5

    .line 178
    int-to-float v5, v5

    .line 179
    iget v6, v10, LU0/d;->a:F

    .line 180
    .line 181
    const/4 v15, 0x0

    .line 182
    invoke-static {v6, v15, v5}, Lui/j;->g(FFF)F

    .line 183
    .line 184
    .line 185
    move-result v15

    .line 186
    iget v5, v10, LU0/d;->b:F

    .line 187
    .line 188
    invoke-static {v8, v15, v5}, Ll0/y0;->a(LU0/d;FF)Z

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    iget v6, v10, LU0/d;->d:F

    .line 193
    .line 194
    invoke-static {v8, v15, v6}, Ll0/y0;->a(LU0/d;FF)Z

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    invoke-virtual {v7, v2}, Lz1/Q;->a(I)LK1/g;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    sget-object v1, LK1/g;->Rtl:LK1/g;

    .line 203
    .line 204
    if-ne v2, v1, :cond_5

    .line 205
    .line 206
    move/from16 v1, v23

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_5
    const/4 v1, 0x0

    .line 210
    :goto_2
    if-nez v5, :cond_7

    .line 211
    .line 212
    if-eqz v6, :cond_6

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_6
    const/4 v2, 0x0

    .line 216
    goto :goto_4

    .line 217
    :cond_7
    :goto_3
    move/from16 v2, v23

    .line 218
    .line 219
    :goto_4
    if-eqz v5, :cond_8

    .line 220
    .line 221
    if-nez v6, :cond_9

    .line 222
    .line 223
    :cond_8
    or-int/lit8 v2, v2, 0x2

    .line 224
    .line 225
    :cond_9
    if-eqz v1, :cond_a

    .line 226
    .line 227
    or-int/lit8 v2, v2, 0x4

    .line 228
    .line 229
    :cond_a
    move/from16 v19, v2

    .line 230
    .line 231
    iget v1, v10, LU0/d;->b:F

    .line 232
    .line 233
    iget v2, v10, LU0/d;->d:F

    .line 234
    .line 235
    move/from16 v18, v2

    .line 236
    .line 237
    move/from16 v16, v1

    .line 238
    .line 239
    move/from16 v17, v2

    .line 240
    .line 241
    invoke-virtual/range {v14 .. v19}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setInsertionMarkerLocation(FFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 242
    .line 243
    .line 244
    goto :goto_6

    .line 245
    :cond_b
    :goto_5
    move/from16 v23, v5

    .line 246
    .line 247
    move-object/from16 v22, v6

    .line 248
    .line 249
    :goto_6
    if-eqz v11, :cond_15

    .line 250
    .line 251
    const/4 v1, -0x1

    .line 252
    iget-object v2, v3, LE1/L;->c:Lz1/W;

    .line 253
    .line 254
    if-eqz v2, :cond_c

    .line 255
    .line 256
    iget-wide v5, v2, Lz1/W;->a:J

    .line 257
    .line 258
    invoke-static {v5, v6}, Lz1/W;->g(J)I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    goto :goto_7

    .line 263
    :cond_c
    move v5, v1

    .line 264
    :goto_7
    if-eqz v2, :cond_d

    .line 265
    .line 266
    iget-wide v1, v2, Lz1/W;->a:J

    .line 267
    .line 268
    invoke-static {v1, v2}, Lz1/W;->f(J)I

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    :cond_d
    if-ltz v5, :cond_15

    .line 273
    .line 274
    if-ge v5, v1, :cond_15

    .line 275
    .line 276
    iget-object v2, v3, LE1/L;->a:Lz1/c;

    .line 277
    .line 278
    iget-object v2, v2, Lz1/c;->b:Ljava/lang/String;

    .line 279
    .line 280
    invoke-virtual {v2, v5, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v14, v5, v2}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setComposingText(ILjava/lang/CharSequence;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 285
    .line 286
    .line 287
    move-object/from16 v2, v22

    .line 288
    .line 289
    invoke-interface {v2, v5}, LE1/B;->b(I)I

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    invoke-interface {v2, v1}, LE1/B;->b(I)I

    .line 294
    .line 295
    .line 296
    move-result v6

    .line 297
    sub-int v10, v6, v3

    .line 298
    .line 299
    mul-int/lit8 v10, v10, 0x4

    .line 300
    .line 301
    new-array v10, v10, [F

    .line 302
    .line 303
    move v11, v5

    .line 304
    invoke-static {v3, v6}, LNj/u0;->d(II)J

    .line 305
    .line 306
    .line 307
    move-result-wide v5

    .line 308
    iget-object v15, v7, Lz1/Q;->b:Lz1/s;

    .line 309
    .line 310
    invoke-virtual {v15, v5, v6, v10}, Lz1/s;->a(J[F)V

    .line 311
    .line 312
    .line 313
    move v15, v11

    .line 314
    :goto_8
    if-ge v15, v1, :cond_15

    .line 315
    .line 316
    invoke-interface {v2, v15}, LE1/B;->b(I)I

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    sub-int v6, v5, v3

    .line 321
    .line 322
    mul-int/lit8 v6, v6, 0x4

    .line 323
    .line 324
    aget v11, v10, v6

    .line 325
    .line 326
    add-int/lit8 v16, v6, 0x1

    .line 327
    .line 328
    move/from16 v22, v1

    .line 329
    .line 330
    aget v1, v10, v16

    .line 331
    .line 332
    add-int/lit8 v16, v6, 0x2

    .line 333
    .line 334
    move-object/from16 v24, v2

    .line 335
    .line 336
    aget v2, v10, v16

    .line 337
    .line 338
    add-int/lit8 v6, v6, 0x3

    .line 339
    .line 340
    aget v6, v10, v6

    .line 341
    .line 342
    move/from16 v25, v3

    .line 343
    .line 344
    iget v3, v8, LU0/d;->a:F

    .line 345
    .line 346
    cmpg-float v3, v3, v2

    .line 347
    .line 348
    if-gez v3, :cond_e

    .line 349
    .line 350
    move/from16 v16, v23

    .line 351
    .line 352
    goto :goto_9

    .line 353
    :cond_e
    const/16 v16, 0x0

    .line 354
    .line 355
    :goto_9
    iget v3, v8, LU0/d;->c:F

    .line 356
    .line 357
    cmpg-float v3, v11, v3

    .line 358
    .line 359
    if-gez v3, :cond_f

    .line 360
    .line 361
    move/from16 v3, v23

    .line 362
    .line 363
    goto :goto_a

    .line 364
    :cond_f
    const/4 v3, 0x0

    .line 365
    :goto_a
    and-int v3, v16, v3

    .line 366
    .line 367
    move/from16 v16, v3

    .line 368
    .line 369
    iget v3, v8, LU0/d;->b:F

    .line 370
    .line 371
    cmpg-float v3, v3, v6

    .line 372
    .line 373
    if-gez v3, :cond_10

    .line 374
    .line 375
    move/from16 v3, v23

    .line 376
    .line 377
    goto :goto_b

    .line 378
    :cond_10
    const/4 v3, 0x0

    .line 379
    :goto_b
    and-int v3, v16, v3

    .line 380
    .line 381
    move/from16 v16, v3

    .line 382
    .line 383
    iget v3, v8, LU0/d;->d:F

    .line 384
    .line 385
    cmpg-float v3, v1, v3

    .line 386
    .line 387
    if-gez v3, :cond_11

    .line 388
    .line 389
    move/from16 v3, v23

    .line 390
    .line 391
    goto :goto_c

    .line 392
    :cond_11
    const/4 v3, 0x0

    .line 393
    :goto_c
    and-int v3, v16, v3

    .line 394
    .line 395
    invoke-static {v8, v11, v1}, Ll0/y0;->a(LU0/d;FF)Z

    .line 396
    .line 397
    .line 398
    move-result v16

    .line 399
    if-eqz v16, :cond_12

    .line 400
    .line 401
    invoke-static {v8, v2, v6}, Ll0/y0;->a(LU0/d;FF)Z

    .line 402
    .line 403
    .line 404
    move-result v16

    .line 405
    if-nez v16, :cond_13

    .line 406
    .line 407
    :cond_12
    or-int/lit8 v3, v3, 0x2

    .line 408
    .line 409
    :cond_13
    invoke-virtual {v7, v5}, Lz1/Q;->a(I)LK1/g;

    .line 410
    .line 411
    .line 412
    move-result-object v5

    .line 413
    move/from16 v17, v1

    .line 414
    .line 415
    sget-object v1, LK1/g;->Rtl:LK1/g;

    .line 416
    .line 417
    if-ne v5, v1, :cond_14

    .line 418
    .line 419
    or-int/lit8 v3, v3, 0x4

    .line 420
    .line 421
    :cond_14
    move/from16 v18, v2

    .line 422
    .line 423
    move/from16 v20, v3

    .line 424
    .line 425
    move/from16 v19, v6

    .line 426
    .line 427
    move/from16 v16, v11

    .line 428
    .line 429
    invoke-virtual/range {v14 .. v20}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->addCharacterBounds(IFFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 430
    .line 431
    .line 432
    add-int/lit8 v15, v15, 0x1

    .line 433
    .line 434
    move/from16 v1, v22

    .line 435
    .line 436
    move-object/from16 v2, v24

    .line 437
    .line 438
    move/from16 v3, v25

    .line 439
    .line 440
    goto :goto_8

    .line 441
    :cond_15
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 442
    .line 443
    const/16 v2, 0x21

    .line 444
    .line 445
    if-lt v1, v2, :cond_16

    .line 446
    .line 447
    if-eqz v12, :cond_16

    .line 448
    .line 449
    invoke-static {}, Ll0/u;->a()Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    invoke-static {v9}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-static {v2, v3}, Ll0/v;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;Landroid/graphics/RectF;)Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    invoke-static {v9}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    invoke-static {v2, v3}, Ll0/w;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;Landroid/graphics/RectF;)Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    invoke-static {v2}, Ll0/x;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;)Landroid/view/inputmethod/EditorBoundsInfo;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    invoke-static {v14, v2}, Ll0/y;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroid/view/inputmethod/EditorBoundsInfo;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 474
    .line 475
    .line 476
    :cond_16
    const/16 v2, 0x22

    .line 477
    .line 478
    if-lt v1, v2, :cond_17

    .line 479
    .line 480
    if-eqz v13, :cond_17

    .line 481
    .line 482
    invoke-static {v14, v7, v8}, Ll0/z;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lz1/Q;LU0/d;)V

    .line 483
    .line 484
    .line 485
    :cond_17
    invoke-virtual {v14}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->build()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    invoke-virtual/range {v21 .. v21}, Ll0/t0;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {v2, v4, v1}, Landroid/view/inputmethod/InputMethodManager;->updateCursorAnchorInfo(Landroid/view/View;Landroid/view/inputmethod/CursorAnchorInfo;)V

    .line 494
    .line 495
    .line 496
    const/4 v1, 0x0

    .line 497
    iput-boolean v1, v0, Ll0/z0;->e:Z

    .line 498
    .line 499
    :cond_18
    :goto_d
    return-void
.end method
