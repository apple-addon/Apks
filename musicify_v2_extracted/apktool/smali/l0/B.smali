.class public final Ll0/B;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ll0/m1;

.field public final b:Ll0/l1;

.field public final c:Ll0/p;

.field public final d:LNj/G;

.field public e:LNj/J0;

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public final j:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

.field public final k:[F

.field public final l:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Ll0/m1;Ll0/l1;Ll0/p;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/B;->a:Ll0/m1;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/B;->b:Ll0/l1;

    .line 7
    .line 8
    iput-object p3, p0, Ll0/B;->c:Ll0/p;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/B;->d:LNj/G;

    .line 11
    .line 12
    new-instance p1, Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 13
    .line 14
    invoke-direct {p1}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Ll0/B;->j:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 18
    .line 19
    invoke-static {}, LV0/T;->a()[F

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Ll0/B;->k:[F

    .line 24
    .line 25
    new-instance p1, Landroid/graphics/Matrix;

    .line 26
    .line 27
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Ll0/B;->l:Landroid/graphics/Matrix;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a()Landroid/view/inputmethod/CursorAnchorInfo;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ll0/B;->b:Ll0/l1;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll0/l1;->e()Lm1/A;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_1b

    .line 11
    .line 12
    invoke-interface {v2}, Lm1/A;->b()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v2, v3

    .line 20
    :goto_0
    if-nez v2, :cond_1

    .line 21
    .line 22
    goto/16 :goto_d

    .line 23
    .line 24
    :cond_1
    iget-object v4, v1, Ll0/l1;->d:Lz0/C0;

    .line 25
    .line 26
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Lm1/A;

    .line 31
    .line 32
    if-eqz v4, :cond_1b

    .line 33
    .line 34
    invoke-interface {v4}, Lm1/A;->b()Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object v4, v3

    .line 42
    :goto_1
    if-nez v4, :cond_3

    .line 43
    .line 44
    goto/16 :goto_d

    .line 45
    .line 46
    :cond_3
    invoke-virtual {v1}, Ll0/l1;->b()Lm1/A;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    if-eqz v5, :cond_1b

    .line 51
    .line 52
    invoke-interface {v5}, Lm1/A;->b()Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_4

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    move-object v5, v3

    .line 60
    :goto_2
    if-nez v5, :cond_5

    .line 61
    .line 62
    goto/16 :goto_d

    .line 63
    .line 64
    :cond_5
    invoke-virtual {v1}, Ll0/l1;->c()Lz1/Q;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    if-nez v1, :cond_6

    .line 69
    .line 70
    goto/16 :goto_d

    .line 71
    .line 72
    :cond_6
    iget-object v3, v0, Ll0/B;->a:Ll0/m1;

    .line 73
    .line 74
    invoke-virtual {v3}, Ll0/m1;->d()Lk0/b;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget-object v6, v0, Ll0/B;->k:[F

    .line 79
    .line 80
    invoke-static {v6}, LV0/T;->d([F)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v2, v6}, Lm1/A;->u([F)V

    .line 84
    .line 85
    .line 86
    iget-object v7, v0, Ll0/B;->l:Landroid/graphics/Matrix;

    .line 87
    .line 88
    invoke-static {v7, v6}, LP0/o;->n(Landroid/graphics/Matrix;[F)V

    .line 89
    .line 90
    .line 91
    invoke-static {v4}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const-wide/16 v8, 0x0

    .line 96
    .line 97
    invoke-interface {v2, v4, v8, v9}, Lm1/A;->q(Lm1/A;J)J

    .line 98
    .line 99
    .line 100
    move-result-wide v10

    .line 101
    invoke-virtual {v6, v10, v11}, LU0/d;->k(J)LU0/d;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-static {v5}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-interface {v2, v5, v8, v9}, Lm1/A;->q(Lm1/A;J)J

    .line 110
    .line 111
    .line 112
    move-result-wide v8

    .line 113
    invoke-virtual {v6, v8, v9}, LU0/d;->k(J)LU0/d;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iget-wide v5, v3, Lk0/b;->d:J

    .line 118
    .line 119
    iget-boolean v8, v0, Ll0/B;->f:Z

    .line 120
    .line 121
    iget-boolean v9, v0, Ll0/B;->g:Z

    .line 122
    .line 123
    iget-boolean v10, v0, Ll0/B;->h:Z

    .line 124
    .line 125
    iget-boolean v11, v0, Ll0/B;->i:Z

    .line 126
    .line 127
    iget-object v12, v0, Ll0/B;->j:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 128
    .line 129
    invoke-virtual {v12}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->reset()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v12, v7}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setMatrix(Landroid/graphics/Matrix;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 133
    .line 134
    .line 135
    invoke-static {v5, v6}, Lz1/W;->g(J)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    invoke-static {v5, v6}, Lz1/W;->f(J)I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    invoke-virtual {v12, v0, v5}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setSelectionRange(II)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 144
    .line 145
    .line 146
    if-eqz v8, :cond_e

    .line 147
    .line 148
    if-gez v0, :cond_7

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_7
    invoke-virtual {v1, v0}, Lz1/Q;->c(I)LU0/d;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    const/16 v8, 0x20

    .line 156
    .line 157
    iget-wide v13, v1, Lz1/Q;->c:J

    .line 158
    .line 159
    shr-long/2addr v13, v8

    .line 160
    long-to-int v8, v13

    .line 161
    int-to-float v8, v8

    .line 162
    iget v13, v7, LU0/d;->a:F

    .line 163
    .line 164
    const/4 v14, 0x0

    .line 165
    invoke-static {v13, v14, v8}, Lui/j;->g(FFF)F

    .line 166
    .line 167
    .line 168
    move-result v13

    .line 169
    iget v8, v7, LU0/d;->b:F

    .line 170
    .line 171
    invoke-static {v4, v13, v8}, Ll0/y0;->a(LU0/d;FF)Z

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    iget v14, v7, LU0/d;->d:F

    .line 176
    .line 177
    invoke-static {v4, v13, v14}, Ll0/y0;->a(LU0/d;FF)Z

    .line 178
    .line 179
    .line 180
    move-result v14

    .line 181
    invoke-virtual {v1, v0}, Lz1/Q;->a(I)LK1/g;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    sget-object v15, LK1/g;->Rtl:LK1/g;

    .line 186
    .line 187
    if-ne v0, v15, :cond_8

    .line 188
    .line 189
    const/4 v0, 0x1

    .line 190
    goto :goto_3

    .line 191
    :cond_8
    const/4 v0, 0x0

    .line 192
    :goto_3
    if-nez v8, :cond_a

    .line 193
    .line 194
    if-eqz v14, :cond_9

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_9
    const/4 v15, 0x0

    .line 198
    goto :goto_5

    .line 199
    :cond_a
    :goto_4
    const/4 v15, 0x1

    .line 200
    :goto_5
    if-eqz v8, :cond_b

    .line 201
    .line 202
    if-nez v14, :cond_c

    .line 203
    .line 204
    :cond_b
    or-int/lit8 v15, v15, 0x2

    .line 205
    .line 206
    :cond_c
    if-eqz v0, :cond_d

    .line 207
    .line 208
    or-int/lit8 v15, v15, 0x4

    .line 209
    .line 210
    :cond_d
    move/from16 v17, v15

    .line 211
    .line 212
    iget v14, v7, LU0/d;->b:F

    .line 213
    .line 214
    iget v15, v7, LU0/d;->d:F

    .line 215
    .line 216
    move/from16 v16, v15

    .line 217
    .line 218
    invoke-virtual/range {v12 .. v17}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setInsertionMarkerLocation(FFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 219
    .line 220
    .line 221
    :cond_e
    :goto_6
    if-eqz v9, :cond_18

    .line 222
    .line 223
    iget-object v0, v3, Lk0/b;->e:Lz1/W;

    .line 224
    .line 225
    const/4 v7, -0x1

    .line 226
    if-eqz v0, :cond_f

    .line 227
    .line 228
    iget-wide v8, v0, Lz1/W;->a:J

    .line 229
    .line 230
    invoke-static {v8, v9}, Lz1/W;->g(J)I

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    goto :goto_7

    .line 235
    :cond_f
    move v8, v7

    .line 236
    :goto_7
    if-eqz v0, :cond_10

    .line 237
    .line 238
    iget-wide v13, v0, Lz1/W;->a:J

    .line 239
    .line 240
    invoke-static {v13, v14}, Lz1/W;->f(J)I

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    :cond_10
    if-ltz v8, :cond_18

    .line 245
    .line 246
    if-ge v8, v7, :cond_18

    .line 247
    .line 248
    iget-object v0, v3, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 249
    .line 250
    invoke-interface {v0, v8, v7}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v12, v8, v0}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setComposingText(ILjava/lang/CharSequence;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 255
    .line 256
    .line 257
    sub-int v0, v7, v8

    .line 258
    .line 259
    mul-int/lit8 v0, v0, 0x4

    .line 260
    .line 261
    new-array v0, v0, [F

    .line 262
    .line 263
    invoke-static {v8, v7}, LNj/u0;->d(II)J

    .line 264
    .line 265
    .line 266
    move-result-wide v13

    .line 267
    iget-object v3, v1, Lz1/Q;->b:Lz1/s;

    .line 268
    .line 269
    invoke-virtual {v3, v13, v14, v0}, Lz1/s;->a(J[F)V

    .line 270
    .line 271
    .line 272
    move v13, v8

    .line 273
    :goto_8
    if-ge v13, v7, :cond_18

    .line 274
    .line 275
    sub-int v3, v13, v8

    .line 276
    .line 277
    mul-int/lit8 v3, v3, 0x4

    .line 278
    .line 279
    aget v14, v0, v3

    .line 280
    .line 281
    add-int/lit8 v9, v3, 0x1

    .line 282
    .line 283
    aget v15, v0, v9

    .line 284
    .line 285
    add-int/lit8 v9, v3, 0x2

    .line 286
    .line 287
    aget v9, v0, v9

    .line 288
    .line 289
    add-int/lit8 v3, v3, 0x3

    .line 290
    .line 291
    aget v3, v0, v3

    .line 292
    .line 293
    iget v5, v4, LU0/d;->a:F

    .line 294
    .line 295
    cmpg-float v5, v5, v9

    .line 296
    .line 297
    if-gez v5, :cond_11

    .line 298
    .line 299
    const/4 v5, 0x1

    .line 300
    goto :goto_9

    .line 301
    :cond_11
    const/4 v5, 0x0

    .line 302
    :goto_9
    iget v6, v4, LU0/d;->c:F

    .line 303
    .line 304
    cmpg-float v6, v14, v6

    .line 305
    .line 306
    if-gez v6, :cond_12

    .line 307
    .line 308
    const/4 v6, 0x1

    .line 309
    goto :goto_a

    .line 310
    :cond_12
    const/4 v6, 0x0

    .line 311
    :goto_a
    and-int/2addr v5, v6

    .line 312
    iget v6, v4, LU0/d;->b:F

    .line 313
    .line 314
    cmpg-float v6, v6, v3

    .line 315
    .line 316
    if-gez v6, :cond_13

    .line 317
    .line 318
    const/4 v6, 0x1

    .line 319
    goto :goto_b

    .line 320
    :cond_13
    const/4 v6, 0x0

    .line 321
    :goto_b
    and-int/2addr v5, v6

    .line 322
    iget v6, v4, LU0/d;->d:F

    .line 323
    .line 324
    cmpg-float v6, v15, v6

    .line 325
    .line 326
    if-gez v6, :cond_14

    .line 327
    .line 328
    const/4 v6, 0x1

    .line 329
    goto :goto_c

    .line 330
    :cond_14
    const/4 v6, 0x0

    .line 331
    :goto_c
    and-int/2addr v5, v6

    .line 332
    invoke-static {v4, v14, v15}, Ll0/y0;->a(LU0/d;FF)Z

    .line 333
    .line 334
    .line 335
    move-result v6

    .line 336
    if-eqz v6, :cond_15

    .line 337
    .line 338
    invoke-static {v4, v9, v3}, Ll0/y0;->a(LU0/d;FF)Z

    .line 339
    .line 340
    .line 341
    move-result v6

    .line 342
    if-nez v6, :cond_16

    .line 343
    .line 344
    :cond_15
    or-int/lit8 v5, v5, 0x2

    .line 345
    .line 346
    :cond_16
    invoke-virtual {v1, v13}, Lz1/Q;->a(I)LK1/g;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    move-object/from16 v19, v0

    .line 351
    .line 352
    sget-object v0, LK1/g;->Rtl:LK1/g;

    .line 353
    .line 354
    if-ne v6, v0, :cond_17

    .line 355
    .line 356
    or-int/lit8 v5, v5, 0x4

    .line 357
    .line 358
    :cond_17
    move/from16 v17, v3

    .line 359
    .line 360
    move/from16 v18, v5

    .line 361
    .line 362
    move/from16 v16, v9

    .line 363
    .line 364
    invoke-virtual/range {v12 .. v18}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->addCharacterBounds(IFFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 365
    .line 366
    .line 367
    add-int/lit8 v13, v13, 0x1

    .line 368
    .line 369
    move-object/from16 v0, v19

    .line 370
    .line 371
    goto :goto_8

    .line 372
    :cond_18
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 373
    .line 374
    const/16 v3, 0x21

    .line 375
    .line 376
    if-lt v0, v3, :cond_19

    .line 377
    .line 378
    if-eqz v10, :cond_19

    .line 379
    .line 380
    invoke-static {}, Ll0/u;->a()Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 385
    .line 386
    .line 387
    move-result-object v5

    .line 388
    invoke-static {v3, v5}, Ll0/v;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;Landroid/graphics/RectF;)Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    invoke-static {v3, v2}, Ll0/w;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;Landroid/graphics/RectF;)Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    invoke-static {v2}, Ll0/x;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;)Landroid/view/inputmethod/EditorBoundsInfo;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    invoke-static {v12, v2}, Ll0/y;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroid/view/inputmethod/EditorBoundsInfo;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 405
    .line 406
    .line 407
    :cond_19
    const/16 v2, 0x22

    .line 408
    .line 409
    if-lt v0, v2, :cond_1a

    .line 410
    .line 411
    if-eqz v11, :cond_1a

    .line 412
    .line 413
    invoke-static {v12, v1, v4}, Ll0/z;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lz1/Q;LU0/d;)V

    .line 414
    .line 415
    .line 416
    :cond_1a
    invoke-virtual {v12}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->build()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    return-object v0

    .line 421
    :cond_1b
    :goto_d
    return-object v3
.end method
