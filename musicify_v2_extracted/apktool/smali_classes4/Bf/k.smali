.class public final LBf/k;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBf/k$a;
    }
.end annotation


# instance fields
.field public final a:[LBf/m;

.field public final b:[Landroid/graphics/Matrix;

.field public final c:[Landroid/graphics/Matrix;

.field public final d:Landroid/graphics/PointF;

.field public final e:Landroid/graphics/Path;

.field public final f:Landroid/graphics/Path;

.field public final g:LBf/m;

.field public final h:[F

.field public final i:[F

.field public final j:Landroid/graphics/Path;

.field public final k:Landroid/graphics/Path;

.field public final l:Z


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v1, v0, [LBf/m;

    .line 6
    .line 7
    iput-object v1, p0, LBf/k;->a:[LBf/m;

    .line 8
    .line 9
    new-array v1, v0, [Landroid/graphics/Matrix;

    .line 10
    .line 11
    iput-object v1, p0, LBf/k;->b:[Landroid/graphics/Matrix;

    .line 12
    .line 13
    new-array v1, v0, [Landroid/graphics/Matrix;

    .line 14
    .line 15
    iput-object v1, p0, LBf/k;->c:[Landroid/graphics/Matrix;

    .line 16
    .line 17
    new-instance v1, Landroid/graphics/PointF;

    .line 18
    .line 19
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, LBf/k;->d:Landroid/graphics/PointF;

    .line 23
    .line 24
    new-instance v1, Landroid/graphics/Path;

    .line 25
    .line 26
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, LBf/k;->e:Landroid/graphics/Path;

    .line 30
    .line 31
    new-instance v1, Landroid/graphics/Path;

    .line 32
    .line 33
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, LBf/k;->f:Landroid/graphics/Path;

    .line 37
    .line 38
    new-instance v1, LBf/m;

    .line 39
    .line 40
    invoke-direct {v1}, LBf/m;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, LBf/k;->g:LBf/m;

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    new-array v2, v1, [F

    .line 47
    .line 48
    iput-object v2, p0, LBf/k;->h:[F

    .line 49
    .line 50
    new-array v1, v1, [F

    .line 51
    .line 52
    iput-object v1, p0, LBf/k;->i:[F

    .line 53
    .line 54
    new-instance v1, Landroid/graphics/Path;

    .line 55
    .line 56
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v1, p0, LBf/k;->j:Landroid/graphics/Path;

    .line 60
    .line 61
    new-instance v1, Landroid/graphics/Path;

    .line 62
    .line 63
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v1, p0, LBf/k;->k:Landroid/graphics/Path;

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    iput-boolean v1, p0, LBf/k;->l:Z

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    :goto_0
    if-ge v1, v0, :cond_0

    .line 73
    .line 74
    iget-object v2, p0, LBf/k;->a:[LBf/m;

    .line 75
    .line 76
    new-instance v3, LBf/m;

    .line 77
    .line 78
    invoke-direct {v3}, LBf/m;-><init>()V

    .line 79
    .line 80
    .line 81
    aput-object v3, v2, v1

    .line 82
    .line 83
    iget-object v2, p0, LBf/k;->b:[Landroid/graphics/Matrix;

    .line 84
    .line 85
    new-instance v3, Landroid/graphics/Matrix;

    .line 86
    .line 87
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 88
    .line 89
    .line 90
    aput-object v3, v2, v1

    .line 91
    .line 92
    iget-object v2, p0, LBf/k;->c:[Landroid/graphics/Matrix;

    .line 93
    .line 94
    new-instance v3, Landroid/graphics/Matrix;

    .line 95
    .line 96
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 97
    .line 98
    .line 99
    aput-object v3, v2, v1

    .line 100
    .line 101
    add-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(LBf/j;FLandroid/graphics/RectF;LBf/g$a;Landroid/graphics/Path;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    invoke-virtual {v5}, Landroid/graphics/Path;->rewind()V

    .line 14
    .line 15
    .line 16
    iget-object v6, v0, LBf/k;->e:Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-virtual {v6}, Landroid/graphics/Path;->rewind()V

    .line 19
    .line 20
    .line 21
    iget-object v7, v0, LBf/k;->f:Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-virtual {v7}, Landroid/graphics/Path;->rewind()V

    .line 24
    .line 25
    .line 26
    sget-object v8, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 27
    .line 28
    invoke-virtual {v7, v3, v8}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    .line 29
    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    :goto_0
    iget-object v10, v0, LBf/k;->c:[Landroid/graphics/Matrix;

    .line 33
    .line 34
    iget-object v11, v0, LBf/k;->b:[Landroid/graphics/Matrix;

    .line 35
    .line 36
    iget-object v12, v0, LBf/k;->a:[LBf/m;

    .line 37
    .line 38
    const/4 v13, 0x1

    .line 39
    const/4 v14, 0x4

    .line 40
    const/4 v15, 0x2

    .line 41
    const/16 v16, 0x0

    .line 42
    .line 43
    iget-object v8, v0, LBf/k;->h:[F

    .line 44
    .line 45
    if-ge v9, v14, :cond_9

    .line 46
    .line 47
    if-eq v9, v13, :cond_2

    .line 48
    .line 49
    if-eq v9, v15, :cond_1

    .line 50
    .line 51
    const/4 v14, 0x3

    .line 52
    if-eq v9, v14, :cond_0

    .line 53
    .line 54
    iget-object v14, v1, LBf/j;->f:LBf/c;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    iget-object v14, v1, LBf/j;->e:LBf/c;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    iget-object v14, v1, LBf/j;->h:LBf/c;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    iget-object v14, v1, LBf/j;->g:LBf/c;

    .line 64
    .line 65
    :goto_1
    if-eq v9, v13, :cond_5

    .line 66
    .line 67
    if-eq v9, v15, :cond_4

    .line 68
    .line 69
    const/4 v15, 0x3

    .line 70
    if-eq v9, v15, :cond_3

    .line 71
    .line 72
    iget-object v15, v1, LBf/j;->b:LBf/d;

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    iget-object v15, v1, LBf/j;->a:LBf/d;

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    iget-object v15, v1, LBf/j;->d:LBf/d;

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    iget-object v15, v1, LBf/j;->c:LBf/d;

    .line 82
    .line 83
    :goto_2
    aget-object v13, v12, v9

    .line 84
    .line 85
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-interface {v14, v3}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 89
    .line 90
    .line 91
    move-result v14

    .line 92
    invoke-virtual {v15, v13, v2, v14}, LBf/d;->c(LBf/m;FF)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v13, v9, 0x1

    .line 96
    .line 97
    rem-int/lit8 v14, v13, 0x4

    .line 98
    .line 99
    mul-int/lit8 v14, v14, 0x5a

    .line 100
    .line 101
    int-to-float v14, v14

    .line 102
    aget-object v15, v11, v9

    .line 103
    .line 104
    invoke-virtual {v15}, Landroid/graphics/Matrix;->reset()V

    .line 105
    .line 106
    .line 107
    iget-object v15, v0, LBf/k;->d:Landroid/graphics/PointF;

    .line 108
    .line 109
    move-object/from16 v19, v10

    .line 110
    .line 111
    const/4 v10, 0x1

    .line 112
    if-eq v9, v10, :cond_8

    .line 113
    .line 114
    const/4 v10, 0x2

    .line 115
    if-eq v9, v10, :cond_7

    .line 116
    .line 117
    const/4 v10, 0x3

    .line 118
    if-eq v9, v10, :cond_6

    .line 119
    .line 120
    iget v10, v3, Landroid/graphics/RectF;->right:F

    .line 121
    .line 122
    move/from16 v17, v9

    .line 123
    .line 124
    iget v9, v3, Landroid/graphics/RectF;->top:F

    .line 125
    .line 126
    invoke-virtual {v15, v10, v9}, Landroid/graphics/PointF;->set(FF)V

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_6
    move/from16 v17, v9

    .line 131
    .line 132
    iget v9, v3, Landroid/graphics/RectF;->left:F

    .line 133
    .line 134
    iget v10, v3, Landroid/graphics/RectF;->top:F

    .line 135
    .line 136
    invoke-virtual {v15, v9, v10}, Landroid/graphics/PointF;->set(FF)V

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_7
    move/from16 v17, v9

    .line 141
    .line 142
    iget v9, v3, Landroid/graphics/RectF;->left:F

    .line 143
    .line 144
    iget v10, v3, Landroid/graphics/RectF;->bottom:F

    .line 145
    .line 146
    invoke-virtual {v15, v9, v10}, Landroid/graphics/PointF;->set(FF)V

    .line 147
    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    move/from16 v17, v9

    .line 151
    .line 152
    iget v9, v3, Landroid/graphics/RectF;->right:F

    .line 153
    .line 154
    iget v10, v3, Landroid/graphics/RectF;->bottom:F

    .line 155
    .line 156
    invoke-virtual {v15, v9, v10}, Landroid/graphics/PointF;->set(FF)V

    .line 157
    .line 158
    .line 159
    :goto_3
    aget-object v9, v11, v17

    .line 160
    .line 161
    iget v10, v15, Landroid/graphics/PointF;->x:F

    .line 162
    .line 163
    iget v15, v15, Landroid/graphics/PointF;->y:F

    .line 164
    .line 165
    invoke-virtual {v9, v10, v15}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 166
    .line 167
    .line 168
    aget-object v9, v11, v17

    .line 169
    .line 170
    invoke-virtual {v9, v14}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 171
    .line 172
    .line 173
    aget-object v9, v12, v17

    .line 174
    .line 175
    iget v10, v9, LBf/m;->b:F

    .line 176
    .line 177
    aput v10, v8, v16

    .line 178
    .line 179
    iget v9, v9, LBf/m;->c:F

    .line 180
    .line 181
    const/16 v18, 0x1

    .line 182
    .line 183
    aput v9, v8, v18

    .line 184
    .line 185
    aget-object v9, v11, v17

    .line 186
    .line 187
    invoke-virtual {v9, v8}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 188
    .line 189
    .line 190
    aget-object v9, v19, v17

    .line 191
    .line 192
    invoke-virtual {v9}, Landroid/graphics/Matrix;->reset()V

    .line 193
    .line 194
    .line 195
    aget-object v9, v19, v17

    .line 196
    .line 197
    aget v10, v8, v16

    .line 198
    .line 199
    aget v8, v8, v18

    .line 200
    .line 201
    invoke-virtual {v9, v10, v8}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 202
    .line 203
    .line 204
    aget-object v8, v19, v17

    .line 205
    .line 206
    invoke-virtual {v8, v14}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 207
    .line 208
    .line 209
    move v9, v13

    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :cond_9
    move-object/from16 v19, v10

    .line 213
    .line 214
    move/from16 v9, v16

    .line 215
    .line 216
    :goto_4
    if-ge v9, v14, :cond_13

    .line 217
    .line 218
    aget-object v10, v12, v9

    .line 219
    .line 220
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    const/4 v13, 0x0

    .line 224
    aput v13, v8, v16

    .line 225
    .line 226
    iget v10, v10, LBf/m;->a:F

    .line 227
    .line 228
    const/16 v18, 0x1

    .line 229
    .line 230
    aput v10, v8, v18

    .line 231
    .line 232
    aget-object v10, v11, v9

    .line 233
    .line 234
    invoke-virtual {v10, v8}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 235
    .line 236
    .line 237
    if-nez v9, :cond_a

    .line 238
    .line 239
    aget v10, v8, v16

    .line 240
    .line 241
    aget v15, v8, v18

    .line 242
    .line 243
    invoke-virtual {v5, v10, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 244
    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_a
    aget v10, v8, v16

    .line 248
    .line 249
    aget v15, v8, v18

    .line 250
    .line 251
    invoke-virtual {v5, v10, v15}, Landroid/graphics/Path;->lineTo(FF)V

    .line 252
    .line 253
    .line 254
    :goto_5
    aget-object v10, v12, v9

    .line 255
    .line 256
    aget-object v15, v11, v9

    .line 257
    .line 258
    invoke-virtual {v10, v15, v5}, LBf/m;->c(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 259
    .line 260
    .line 261
    if-eqz v4, :cond_b

    .line 262
    .line 263
    aget-object v10, v12, v9

    .line 264
    .line 265
    aget-object v15, v11, v9

    .line 266
    .line 267
    iget-object v14, v4, LBf/g$a;->a:LBf/g;

    .line 268
    .line 269
    move/from16 v20, v13

    .line 270
    .line 271
    iget-object v13, v14, LBf/g;->d:Ljava/util/BitSet;

    .line 272
    .line 273
    iget-boolean v3, v10, LBf/m;->h:Z

    .line 274
    .line 275
    invoke-virtual {v13, v9, v3}, Ljava/util/BitSet;->set(IZ)V

    .line 276
    .line 277
    .line 278
    iget v3, v10, LBf/m;->e:F

    .line 279
    .line 280
    invoke-virtual {v10, v3}, LBf/m;->b(F)V

    .line 281
    .line 282
    .line 283
    new-instance v3, Landroid/graphics/Matrix;

    .line 284
    .line 285
    invoke-direct {v3, v15}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 286
    .line 287
    .line 288
    new-instance v13, Ljava/util/ArrayList;

    .line 289
    .line 290
    iget-object v10, v10, LBf/m;->g:Ljava/util/ArrayList;

    .line 291
    .line 292
    invoke-direct {v13, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 293
    .line 294
    .line 295
    new-instance v10, LBf/l;

    .line 296
    .line 297
    invoke-direct {v10, v13, v3}, LBf/l;-><init>(Ljava/util/ArrayList;Landroid/graphics/Matrix;)V

    .line 298
    .line 299
    .line 300
    iget-object v3, v14, LBf/g;->b:[LBf/m$g;

    .line 301
    .line 302
    aput-object v10, v3, v9

    .line 303
    .line 304
    goto :goto_6

    .line 305
    :cond_b
    move/from16 v20, v13

    .line 306
    .line 307
    :goto_6
    add-int/lit8 v3, v9, 0x1

    .line 308
    .line 309
    rem-int/lit8 v10, v3, 0x4

    .line 310
    .line 311
    aget-object v13, v12, v9

    .line 312
    .line 313
    iget v14, v13, LBf/m;->b:F

    .line 314
    .line 315
    aput v14, v8, v16

    .line 316
    .line 317
    iget v13, v13, LBf/m;->c:F

    .line 318
    .line 319
    const/16 v18, 0x1

    .line 320
    .line 321
    aput v13, v8, v18

    .line 322
    .line 323
    aget-object v13, v11, v9

    .line 324
    .line 325
    invoke-virtual {v13, v8}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 326
    .line 327
    .line 328
    aget-object v13, v12, v10

    .line 329
    .line 330
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    iget-object v14, v0, LBf/k;->i:[F

    .line 334
    .line 335
    aput v20, v14, v16

    .line 336
    .line 337
    iget v13, v13, LBf/m;->a:F

    .line 338
    .line 339
    const/16 v18, 0x1

    .line 340
    .line 341
    aput v13, v14, v18

    .line 342
    .line 343
    aget-object v13, v11, v10

    .line 344
    .line 345
    invoke-virtual {v13, v14}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 346
    .line 347
    .line 348
    aget v13, v8, v16

    .line 349
    .line 350
    aget v15, v14, v16

    .line 351
    .line 352
    sub-float/2addr v13, v15

    .line 353
    move-object/from16 v21, v11

    .line 354
    .line 355
    move-object v15, v12

    .line 356
    float-to-double v11, v13

    .line 357
    aget v13, v8, v18

    .line 358
    .line 359
    aget v14, v14, v18

    .line 360
    .line 361
    sub-float/2addr v13, v14

    .line 362
    float-to-double v13, v13

    .line 363
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->hypot(DD)D

    .line 364
    .line 365
    .line 366
    move-result-wide v11

    .line 367
    double-to-float v11, v11

    .line 368
    const v12, 0x3a83126f    # 0.001f

    .line 369
    .line 370
    .line 371
    sub-float/2addr v11, v12

    .line 372
    move/from16 v12, v20

    .line 373
    .line 374
    invoke-static {v11, v12}, Ljava/lang/Math;->max(FF)F

    .line 375
    .line 376
    .line 377
    move-result v11

    .line 378
    aget-object v12, v15, v9

    .line 379
    .line 380
    iget v13, v12, LBf/m;->b:F

    .line 381
    .line 382
    aput v13, v8, v16

    .line 383
    .line 384
    iget v12, v12, LBf/m;->c:F

    .line 385
    .line 386
    const/4 v13, 0x1

    .line 387
    aput v12, v8, v13

    .line 388
    .line 389
    aget-object v12, v21, v9

    .line 390
    .line 391
    invoke-virtual {v12, v8}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 392
    .line 393
    .line 394
    if-eq v9, v13, :cond_c

    .line 395
    .line 396
    const/4 v14, 0x3

    .line 397
    if-eq v9, v14, :cond_c

    .line 398
    .line 399
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/RectF;->centerY()F

    .line 400
    .line 401
    .line 402
    move-result v12

    .line 403
    aget v14, v8, v13

    .line 404
    .line 405
    sub-float/2addr v12, v14

    .line 406
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 407
    .line 408
    .line 409
    move-result v12

    .line 410
    goto :goto_7

    .line 411
    :cond_c
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/RectF;->centerX()F

    .line 412
    .line 413
    .line 414
    move-result v12

    .line 415
    aget v13, v8, v16

    .line 416
    .line 417
    sub-float/2addr v12, v13

    .line 418
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 419
    .line 420
    .line 421
    move-result v12

    .line 422
    :goto_7
    const/high16 v13, 0x43870000    # 270.0f

    .line 423
    .line 424
    iget-object v14, v0, LBf/k;->g:LBf/m;

    .line 425
    .line 426
    move/from16 v22, v3

    .line 427
    .line 428
    const/4 v3, 0x0

    .line 429
    invoke-virtual {v14, v3, v13, v3}, LBf/m;->f(FFF)V

    .line 430
    .line 431
    .line 432
    const/4 v13, 0x1

    .line 433
    if-eq v9, v13, :cond_f

    .line 434
    .line 435
    const/4 v3, 0x2

    .line 436
    if-eq v9, v3, :cond_e

    .line 437
    .line 438
    const/4 v13, 0x3

    .line 439
    if-eq v9, v13, :cond_d

    .line 440
    .line 441
    iget-object v3, v1, LBf/j;->j:LBf/f;

    .line 442
    .line 443
    goto :goto_8

    .line 444
    :cond_d
    iget-object v3, v1, LBf/j;->i:LBf/f;

    .line 445
    .line 446
    goto :goto_8

    .line 447
    :cond_e
    const/4 v13, 0x3

    .line 448
    iget-object v3, v1, LBf/j;->l:LBf/f;

    .line 449
    .line 450
    goto :goto_8

    .line 451
    :cond_f
    const/4 v13, 0x3

    .line 452
    iget-object v3, v1, LBf/j;->k:LBf/f;

    .line 453
    .line 454
    :goto_8
    invoke-virtual {v3, v11, v12, v2, v14}, LBf/f;->a(FFFLBf/m;)V

    .line 455
    .line 456
    .line 457
    iget-object v3, v0, LBf/k;->j:Landroid/graphics/Path;

    .line 458
    .line 459
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 460
    .line 461
    .line 462
    aget-object v11, v19, v9

    .line 463
    .line 464
    invoke-virtual {v14, v11, v3}, LBf/m;->c(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 465
    .line 466
    .line 467
    iget-boolean v11, v0, LBf/k;->l:Z

    .line 468
    .line 469
    if-eqz v11, :cond_10

    .line 470
    .line 471
    invoke-virtual {v0, v3, v9}, LBf/k;->b(Landroid/graphics/Path;I)Z

    .line 472
    .line 473
    .line 474
    move-result v11

    .line 475
    if-nez v11, :cond_11

    .line 476
    .line 477
    invoke-virtual {v0, v3, v10}, LBf/k;->b(Landroid/graphics/Path;I)Z

    .line 478
    .line 479
    .line 480
    move-result v10

    .line 481
    if-eqz v10, :cond_10

    .line 482
    .line 483
    goto :goto_9

    .line 484
    :cond_10
    const/16 v18, 0x1

    .line 485
    .line 486
    goto :goto_a

    .line 487
    :cond_11
    :goto_9
    sget-object v10, Landroid/graphics/Path$Op;->DIFFERENCE:Landroid/graphics/Path$Op;

    .line 488
    .line 489
    invoke-virtual {v3, v3, v7, v10}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 490
    .line 491
    .line 492
    const/16 v20, 0x0

    .line 493
    .line 494
    aput v20, v8, v16

    .line 495
    .line 496
    iget v3, v14, LBf/m;->a:F

    .line 497
    .line 498
    const/16 v18, 0x1

    .line 499
    .line 500
    aput v3, v8, v18

    .line 501
    .line 502
    aget-object v3, v19, v9

    .line 503
    .line 504
    invoke-virtual {v3, v8}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 505
    .line 506
    .line 507
    aget v3, v8, v16

    .line 508
    .line 509
    aget v10, v8, v18

    .line 510
    .line 511
    invoke-virtual {v6, v3, v10}, Landroid/graphics/Path;->moveTo(FF)V

    .line 512
    .line 513
    .line 514
    aget-object v3, v19, v9

    .line 515
    .line 516
    invoke-virtual {v14, v3, v6}, LBf/m;->c(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 517
    .line 518
    .line 519
    goto :goto_b

    .line 520
    :goto_a
    aget-object v3, v19, v9

    .line 521
    .line 522
    invoke-virtual {v14, v3, v5}, LBf/m;->c(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 523
    .line 524
    .line 525
    :goto_b
    if-eqz v4, :cond_12

    .line 526
    .line 527
    aget-object v3, v19, v9

    .line 528
    .line 529
    iget-object v10, v4, LBf/g$a;->a:LBf/g;

    .line 530
    .line 531
    iget-object v11, v10, LBf/g;->d:Ljava/util/BitSet;

    .line 532
    .line 533
    add-int/lit8 v12, v9, 0x4

    .line 534
    .line 535
    iget-boolean v13, v14, LBf/m;->h:Z

    .line 536
    .line 537
    invoke-virtual {v11, v12, v13}, Ljava/util/BitSet;->set(IZ)V

    .line 538
    .line 539
    .line 540
    iget v11, v14, LBf/m;->e:F

    .line 541
    .line 542
    invoke-virtual {v14, v11}, LBf/m;->b(F)V

    .line 543
    .line 544
    .line 545
    new-instance v11, Landroid/graphics/Matrix;

    .line 546
    .line 547
    invoke-direct {v11, v3}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 548
    .line 549
    .line 550
    new-instance v3, Ljava/util/ArrayList;

    .line 551
    .line 552
    iget-object v12, v14, LBf/m;->g:Ljava/util/ArrayList;

    .line 553
    .line 554
    invoke-direct {v3, v12}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 555
    .line 556
    .line 557
    new-instance v12, LBf/l;

    .line 558
    .line 559
    invoke-direct {v12, v3, v11}, LBf/l;-><init>(Ljava/util/ArrayList;Landroid/graphics/Matrix;)V

    .line 560
    .line 561
    .line 562
    iget-object v3, v10, LBf/g;->c:[LBf/m$g;

    .line 563
    .line 564
    aput-object v12, v3, v9

    .line 565
    .line 566
    :cond_12
    move-object/from16 v3, p3

    .line 567
    .line 568
    move-object v12, v15

    .line 569
    move-object/from16 v11, v21

    .line 570
    .line 571
    move/from16 v9, v22

    .line 572
    .line 573
    const/4 v14, 0x4

    .line 574
    goto/16 :goto_4

    .line 575
    .line 576
    :cond_13
    invoke-virtual {v5}, Landroid/graphics/Path;->close()V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v6}, Landroid/graphics/Path;->close()V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v6}, Landroid/graphics/Path;->isEmpty()Z

    .line 583
    .line 584
    .line 585
    move-result v0

    .line 586
    if-nez v0, :cond_14

    .line 587
    .line 588
    sget-object v0, Landroid/graphics/Path$Op;->UNION:Landroid/graphics/Path$Op;

    .line 589
    .line 590
    invoke-virtual {v5, v6, v0}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 591
    .line 592
    .line 593
    :cond_14
    return-void
.end method

.method public final b(Landroid/graphics/Path;I)Z
    .locals 2

    .line 1
    iget-object v0, p0, LBf/k;->k:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LBf/k;->a:[LBf/m;

    .line 7
    .line 8
    aget-object v1, v1, p2

    .line 9
    .line 10
    iget-object p0, p0, LBf/k;->b:[Landroid/graphics/Matrix;

    .line 11
    .line 12
    aget-object p0, p0, p2

    .line 13
    .line 14
    invoke-virtual {v1, p0, v0}, LBf/m;->c(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Landroid/graphics/RectF;

    .line 18
    .line 19
    invoke-direct {p0}, Landroid/graphics/RectF;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    invoke-virtual {p1, p0, p2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p0, p2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Landroid/graphics/Path$Op;->INTERSECT:Landroid/graphics/Path$Op;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p0, p2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/graphics/RectF;->width()F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    const/high16 v0, 0x3f800000    # 1.0f

    .line 48
    .line 49
    cmpl-float p1, p1, v0

    .line 50
    .line 51
    if-lez p1, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/graphics/RectF;->height()F

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    cmpl-float p0, p0, v0

    .line 58
    .line 59
    if-lez p0, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const/4 p0, 0x0

    .line 63
    return p0

    .line 64
    :cond_1
    :goto_0
    return p2
.end method
