.class public final LE1/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation


# instance fields
.field public final a:Landroidx/compose/ui/platform/a;

.field public final b:LE1/r;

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

.field public m:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LV0/T;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public n:LU0/d;

.field public o:LU0/d;

.field public final p:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

.field public final q:[F

.field public final r:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;LE1/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE1/f;->a:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    iput-object p2, p0, LE1/f;->b:LE1/r;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LE1/f;->c:Ljava/lang/Object;

    .line 14
    .line 15
    sget-object p1, LE1/e;->a:LE1/e;

    .line 16
    .line 17
    iput-object p1, p0, LE1/f;->m:Loi/l;

    .line 18
    .line 19
    new-instance p1, Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 20
    .line 21
    invoke-direct {p1}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LE1/f;->p:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 25
    .line 26
    invoke-static {}, LV0/T;->a()[F

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LE1/f;->q:[F

    .line 31
    .line 32
    new-instance p1, Landroid/graphics/Matrix;

    .line 33
    .line 34
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LE1/f;->r:Landroid/graphics/Matrix;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LE1/f;->b:LE1/r;

    .line 4
    .line 5
    iget-object v2, v1, LE1/r;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Landroid/view/inputmethod/InputMethodManager;

    .line 12
    .line 13
    iget-object v1, v1, LE1/r;->a:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v3, v1}, Landroid/view/inputmethod/InputMethodManager;->isActive(Landroid/view/View;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v3, v0, LE1/f;->m:Loi/l;

    .line 23
    .line 24
    new-instance v4, LV0/T;

    .line 25
    .line 26
    iget-object v5, v0, LE1/f;->q:[F

    .line 27
    .line 28
    invoke-direct {v4, v5}, LV0/T;-><init>([F)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v3, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object v3, v0, LE1/f;->a:Landroidx/compose/ui/platform/a;

    .line 35
    .line 36
    invoke-virtual {v3, v5}, Landroidx/compose/ui/platform/a;->c([F)V

    .line 37
    .line 38
    .line 39
    iget-object v3, v0, LE1/f;->r:Landroid/graphics/Matrix;

    .line 40
    .line 41
    invoke-static {v3, v5}, LP0/o;->n(Landroid/graphics/Matrix;[F)V

    .line 42
    .line 43
    .line 44
    iget-object v4, v0, LE1/f;->j:LE1/L;

    .line 45
    .line 46
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v5, v0, LE1/f;->l:LE1/B;

    .line 50
    .line 51
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v6, v0, LE1/f;->k:Lz1/Q;

    .line 55
    .line 56
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v7, v0, LE1/f;->n:LU0/d;

    .line 60
    .line 61
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object v8, v0, LE1/f;->o:LU0/d;

    .line 65
    .line 66
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-boolean v9, v0, LE1/f;->f:Z

    .line 70
    .line 71
    iget-boolean v10, v0, LE1/f;->g:Z

    .line 72
    .line 73
    iget-boolean v11, v0, LE1/f;->h:Z

    .line 74
    .line 75
    iget-boolean v12, v0, LE1/f;->i:Z

    .line 76
    .line 77
    iget-object v13, v0, LE1/f;->p:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 78
    .line 79
    invoke-virtual {v13}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->reset()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v13, v3}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setMatrix(Landroid/graphics/Matrix;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 83
    .line 84
    .line 85
    iget-wide v14, v4, LE1/L;->b:J

    .line 86
    .line 87
    invoke-static {v14, v15}, Lz1/W;->g(J)I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    invoke-static {v14, v15}, Lz1/W;->f(J)I

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    invoke-virtual {v13, v3, v14}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setSelectionRange(II)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 96
    .line 97
    .line 98
    const/16 v20, 0x1

    .line 99
    .line 100
    if-eqz v9, :cond_8

    .line 101
    .line 102
    if-gez v3, :cond_1

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_1
    invoke-interface {v5, v3}, LE1/B;->b(I)I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-virtual {v6, v3}, Lz1/Q;->c(I)LU0/d;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    const/16 v17, 0x20

    .line 114
    .line 115
    iget-wide v14, v6, Lz1/Q;->c:J

    .line 116
    .line 117
    shr-long v14, v14, v17

    .line 118
    .line 119
    long-to-int v14, v14

    .line 120
    int-to-float v14, v14

    .line 121
    iget v15, v9, LU0/d;->a:F

    .line 122
    .line 123
    move-object/from16 v21, v2

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    invoke-static {v15, v2, v14}, Lui/j;->g(FFF)F

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    iget v2, v9, LU0/d;->b:F

    .line 131
    .line 132
    invoke-static {v7, v14, v2}, LE1/c;->a(LU0/d;FF)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    iget v15, v9, LU0/d;->d:F

    .line 137
    .line 138
    invoke-static {v7, v14, v15}, LE1/c;->a(LU0/d;FF)Z

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    invoke-virtual {v6, v3}, Lz1/Q;->a(I)LK1/g;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    move/from16 v17, v2

    .line 147
    .line 148
    sget-object v2, LK1/g;->Rtl:LK1/g;

    .line 149
    .line 150
    if-ne v3, v2, :cond_2

    .line 151
    .line 152
    move/from16 v2, v20

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_2
    const/4 v2, 0x0

    .line 156
    :goto_0
    if-nez v17, :cond_4

    .line 157
    .line 158
    if-eqz v15, :cond_3

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_3
    const/4 v3, 0x0

    .line 162
    goto :goto_2

    .line 163
    :cond_4
    :goto_1
    move/from16 v3, v20

    .line 164
    .line 165
    :goto_2
    if-eqz v17, :cond_5

    .line 166
    .line 167
    if-nez v15, :cond_6

    .line 168
    .line 169
    :cond_5
    or-int/lit8 v3, v3, 0x2

    .line 170
    .line 171
    :cond_6
    if-eqz v2, :cond_7

    .line 172
    .line 173
    or-int/lit8 v3, v3, 0x4

    .line 174
    .line 175
    :cond_7
    move/from16 v18, v3

    .line 176
    .line 177
    iget v15, v9, LU0/d;->b:F

    .line 178
    .line 179
    iget v2, v9, LU0/d;->d:F

    .line 180
    .line 181
    move/from16 v17, v2

    .line 182
    .line 183
    move/from16 v16, v2

    .line 184
    .line 185
    const/4 v2, 0x0

    .line 186
    invoke-virtual/range {v13 .. v18}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setInsertionMarkerLocation(FFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_8
    :goto_3
    move-object/from16 v21, v2

    .line 191
    .line 192
    const/4 v2, 0x0

    .line 193
    :goto_4
    iget-object v3, v6, Lz1/Q;->b:Lz1/s;

    .line 194
    .line 195
    iget v9, v7, LU0/d;->d:F

    .line 196
    .line 197
    iget v14, v7, LU0/d;->b:F

    .line 198
    .line 199
    if-eqz v10, :cond_14

    .line 200
    .line 201
    iget-object v15, v4, LE1/L;->c:Lz1/W;

    .line 202
    .line 203
    move/from16 v22, v11

    .line 204
    .line 205
    if-eqz v15, :cond_9

    .line 206
    .line 207
    iget-wide v10, v15, Lz1/W;->a:J

    .line 208
    .line 209
    invoke-static {v10, v11}, Lz1/W;->g(J)I

    .line 210
    .line 211
    .line 212
    move-result v10

    .line 213
    goto :goto_5

    .line 214
    :cond_9
    const/4 v10, -0x1

    .line 215
    :goto_5
    move-object/from16 v23, v3

    .line 216
    .line 217
    if-eqz v15, :cond_a

    .line 218
    .line 219
    iget-wide v2, v15, Lz1/W;->a:J

    .line 220
    .line 221
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    goto :goto_6

    .line 226
    :cond_a
    const/4 v2, -0x1

    .line 227
    :goto_6
    if-ltz v10, :cond_13

    .line 228
    .line 229
    if-ge v10, v2, :cond_13

    .line 230
    .line 231
    iget-object v3, v4, LE1/L;->a:Lz1/c;

    .line 232
    .line 233
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 234
    .line 235
    invoke-virtual {v3, v10, v2}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v13, v10, v3}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setComposingText(ILjava/lang/CharSequence;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 240
    .line 241
    .line 242
    invoke-interface {v5, v10}, LE1/B;->b(I)I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    invoke-interface {v5, v2}, LE1/B;->b(I)I

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    sub-int v15, v4, v3

    .line 251
    .line 252
    mul-int/lit8 v15, v15, 0x4

    .line 253
    .line 254
    new-array v15, v15, [F

    .line 255
    .line 256
    move/from16 v24, v12

    .line 257
    .line 258
    invoke-static {v3, v4}, LNj/u0;->d(II)J

    .line 259
    .line 260
    .line 261
    move-result-wide v11

    .line 262
    move-object/from16 v4, v23

    .line 263
    .line 264
    invoke-virtual {v4, v11, v12, v15}, Lz1/s;->a(J[F)V

    .line 265
    .line 266
    .line 267
    :goto_7
    if-ge v10, v2, :cond_12

    .line 268
    .line 269
    invoke-interface {v5, v10}, LE1/B;->b(I)I

    .line 270
    .line 271
    .line 272
    move-result v11

    .line 273
    sub-int v12, v11, v3

    .line 274
    .line 275
    mul-int/lit8 v12, v12, 0x4

    .line 276
    .line 277
    move-object/from16 v16, v15

    .line 278
    .line 279
    aget v15, v16, v12

    .line 280
    .line 281
    add-int/lit8 v17, v12, 0x1

    .line 282
    .line 283
    move/from16 v23, v2

    .line 284
    .line 285
    aget v2, v16, v17

    .line 286
    .line 287
    add-int/lit8 v17, v12, 0x2

    .line 288
    .line 289
    move/from16 v25, v3

    .line 290
    .line 291
    aget v3, v16, v17

    .line 292
    .line 293
    add-int/lit8 v12, v12, 0x3

    .line 294
    .line 295
    aget v12, v16, v12

    .line 296
    .line 297
    move-object/from16 v26, v5

    .line 298
    .line 299
    iget v5, v7, LU0/d;->a:F

    .line 300
    .line 301
    cmpg-float v5, v5, v3

    .line 302
    .line 303
    if-gez v5, :cond_b

    .line 304
    .line 305
    move/from16 v17, v20

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_b
    const/16 v17, 0x0

    .line 309
    .line 310
    :goto_8
    iget v5, v7, LU0/d;->c:F

    .line 311
    .line 312
    cmpg-float v5, v15, v5

    .line 313
    .line 314
    if-gez v5, :cond_c

    .line 315
    .line 316
    move/from16 v5, v20

    .line 317
    .line 318
    goto :goto_9

    .line 319
    :cond_c
    const/4 v5, 0x0

    .line 320
    :goto_9
    and-int v5, v17, v5

    .line 321
    .line 322
    cmpg-float v17, v14, v12

    .line 323
    .line 324
    if-gez v17, :cond_d

    .line 325
    .line 326
    move/from16 v17, v20

    .line 327
    .line 328
    goto :goto_a

    .line 329
    :cond_d
    const/16 v17, 0x0

    .line 330
    .line 331
    :goto_a
    and-int v5, v5, v17

    .line 332
    .line 333
    cmpg-float v17, v2, v9

    .line 334
    .line 335
    if-gez v17, :cond_e

    .line 336
    .line 337
    move/from16 v17, v20

    .line 338
    .line 339
    goto :goto_b

    .line 340
    :cond_e
    const/16 v17, 0x0

    .line 341
    .line 342
    :goto_b
    and-int v5, v5, v17

    .line 343
    .line 344
    invoke-static {v7, v15, v2}, LE1/c;->a(LU0/d;FF)Z

    .line 345
    .line 346
    .line 347
    move-result v17

    .line 348
    if-eqz v17, :cond_f

    .line 349
    .line 350
    invoke-static {v7, v3, v12}, LE1/c;->a(LU0/d;FF)Z

    .line 351
    .line 352
    .line 353
    move-result v17

    .line 354
    if-nez v17, :cond_10

    .line 355
    .line 356
    :cond_f
    or-int/lit8 v5, v5, 0x2

    .line 357
    .line 358
    :cond_10
    invoke-virtual {v6, v11}, Lz1/Q;->a(I)LK1/g;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    move/from16 v17, v2

    .line 363
    .line 364
    sget-object v2, LK1/g;->Rtl:LK1/g;

    .line 365
    .line 366
    if-ne v11, v2, :cond_11

    .line 367
    .line 368
    or-int/lit8 v5, v5, 0x4

    .line 369
    .line 370
    :cond_11
    move/from16 v2, v17

    .line 371
    .line 372
    move/from16 v17, v3

    .line 373
    .line 374
    move-object/from16 v3, v16

    .line 375
    .line 376
    move/from16 v16, v2

    .line 377
    .line 378
    move/from16 v19, v5

    .line 379
    .line 380
    move/from16 v18, v12

    .line 381
    .line 382
    move v2, v14

    .line 383
    move v14, v10

    .line 384
    invoke-virtual/range {v13 .. v19}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->addCharacterBounds(IFFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 385
    .line 386
    .line 387
    add-int/lit8 v10, v14, 0x1

    .line 388
    .line 389
    move v14, v2

    .line 390
    move-object v15, v3

    .line 391
    move/from16 v2, v23

    .line 392
    .line 393
    move/from16 v3, v25

    .line 394
    .line 395
    move-object/from16 v5, v26

    .line 396
    .line 397
    goto/16 :goto_7

    .line 398
    .line 399
    :cond_12
    :goto_c
    move v2, v14

    .line 400
    goto :goto_d

    .line 401
    :cond_13
    move/from16 v24, v12

    .line 402
    .line 403
    move v2, v14

    .line 404
    move-object/from16 v4, v23

    .line 405
    .line 406
    goto :goto_d

    .line 407
    :cond_14
    move-object v4, v3

    .line 408
    move/from16 v22, v11

    .line 409
    .line 410
    move/from16 v24, v12

    .line 411
    .line 412
    goto :goto_c

    .line 413
    :goto_d
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 414
    .line 415
    const/16 v5, 0x21

    .line 416
    .line 417
    if-lt v3, v5, :cond_15

    .line 418
    .line 419
    if-eqz v22, :cond_15

    .line 420
    .line 421
    invoke-static {}, Ll0/u;->a()Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 426
    .line 427
    .line 428
    move-result-object v10

    .line 429
    invoke-static {v5, v10}, Ll0/v;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;Landroid/graphics/RectF;)Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 434
    .line 435
    .line 436
    move-result-object v8

    .line 437
    invoke-static {v5, v8}, Ll0/w;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;Landroid/graphics/RectF;)Landroid/view/inputmethod/EditorBoundsInfo$Builder;

    .line 438
    .line 439
    .line 440
    move-result-object v5

    .line 441
    invoke-static {v5}, Ll0/x;->a(Landroid/view/inputmethod/EditorBoundsInfo$Builder;)Landroid/view/inputmethod/EditorBoundsInfo;

    .line 442
    .line 443
    .line 444
    move-result-object v5

    .line 445
    invoke-static {v13, v5}, Ll0/y;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroid/view/inputmethod/EditorBoundsInfo;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 446
    .line 447
    .line 448
    :cond_15
    const/16 v5, 0x22

    .line 449
    .line 450
    if-lt v3, v5, :cond_17

    .line 451
    .line 452
    if-eqz v24, :cond_17

    .line 453
    .line 454
    invoke-virtual {v7}, LU0/d;->h()Z

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    if-nez v3, :cond_17

    .line 459
    .line 460
    iget v3, v4, Lz1/s;->f:I

    .line 461
    .line 462
    add-int/lit8 v14, v3, -0x1

    .line 463
    .line 464
    if-gez v14, :cond_16

    .line 465
    .line 466
    const/4 v14, 0x0

    .line 467
    :cond_16
    invoke-virtual {v4, v2}, Lz1/s;->e(F)I

    .line 468
    .line 469
    .line 470
    move-result v2

    .line 471
    const/4 v11, 0x0

    .line 472
    invoke-static {v2, v11, v14}, Lui/j;->h(III)I

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    invoke-virtual {v4, v9}, Lz1/s;->e(F)I

    .line 477
    .line 478
    .line 479
    move-result v3

    .line 480
    invoke-static {v3, v11, v14}, Lui/j;->h(III)I

    .line 481
    .line 482
    .line 483
    move-result v3

    .line 484
    if-gt v2, v3, :cond_17

    .line 485
    .line 486
    :goto_e
    invoke-virtual {v6, v2}, Lz1/Q;->f(I)F

    .line 487
    .line 488
    .line 489
    move-result v5

    .line 490
    invoke-virtual {v4, v2}, Lz1/s;->f(I)F

    .line 491
    .line 492
    .line 493
    move-result v7

    .line 494
    invoke-virtual {v6, v2}, Lz1/Q;->g(I)F

    .line 495
    .line 496
    .line 497
    move-result v8

    .line 498
    invoke-virtual {v4, v2}, Lz1/s;->b(I)F

    .line 499
    .line 500
    .line 501
    move-result v9

    .line 502
    invoke-static {v13, v5, v7, v8, v9}, LA1/b;->b(Landroid/view/inputmethod/CursorAnchorInfo$Builder;FFFF)V

    .line 503
    .line 504
    .line 505
    if-eq v2, v3, :cond_17

    .line 506
    .line 507
    add-int/lit8 v2, v2, 0x1

    .line 508
    .line 509
    goto :goto_e

    .line 510
    :cond_17
    invoke-virtual {v13}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->build()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    invoke-interface/range {v21 .. v21}, Lai/k;->getValue()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    check-cast v3, Landroid/view/inputmethod/InputMethodManager;

    .line 519
    .line 520
    invoke-virtual {v3, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->updateCursorAnchorInfo(Landroid/view/View;Landroid/view/inputmethod/CursorAnchorInfo;)V

    .line 521
    .line 522
    .line 523
    const/4 v11, 0x0

    .line 524
    iput-boolean v11, v0, LE1/f;->e:Z

    .line 525
    .line 526
    return-void
.end method
