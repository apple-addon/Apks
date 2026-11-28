.class public final Lmh/m;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LL0/m;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LL0/m;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 8
    .line 9
    invoke-static {v1, v0}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lmh/m;->a:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method

.method public static a(Lmh/k;)F
    .locals 3

    .line 1
    invoke-static {p0}, Lmh/m;->f(Lmh/k;)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "$this$calculateInputScaleFactor"

    .line 6
    .line 7
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lmh/k;->T:Lmh/p;

    .line 11
    .line 12
    sget-object v2, Lmh/p$c;->a:Lmh/p$c;

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v2, v1, Lmh/p$b;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    check-cast v1, Lmh/p$b;

    .line 26
    .line 27
    iget p0, v1, Lmh/p$b;->a:F

    .line 28
    .line 29
    return p0

    .line 30
    :cond_1
    sget-object v2, Lmh/p$a;->a:Lmh/p$a;

    .line 31
    .line 32
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    const/4 v1, 0x7

    .line 39
    int-to-float v1, v1

    .line 40
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-gez v0, :cond_2

    .line 45
    .line 46
    :goto_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    iget-object p0, p0, Lmh/k;->i0:Lmh/q$a;

    .line 50
    .line 51
    if-eqz p0, :cond_3

    .line 52
    .line 53
    const/high16 p0, 0x3f000000    # 0.5f

    .line 54
    .line 55
    return p0

    .line 56
    :cond_3
    const p0, 0x3eaab368    # 0.3334f

    .line 57
    .line 58
    .line 59
    return p0

    .line 60
    :cond_4
    new-instance p0, Lai/n;

    .line 61
    .line 62
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 63
    .line 64
    .line 65
    throw p0
.end method

.method public static final b(Lmh/k;Lmh/G;)LV0/b0;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lmh/m;->a:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Lmh/W;

    .line 17
    .line 18
    iget-object v3, v3, Lmh/W;->b:Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-virtual {v3, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lmh/e;

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    iput-wide v5, v3, Lmh/e;->b:J

    .line 33
    .line 34
    iget-object v3, v3, Lmh/e;->a:Ljava/lang/Object;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v3, 0x0

    .line 38
    :goto_0
    check-cast v3, LV0/b0;

    .line 39
    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    return-object v3

    .line 43
    :cond_1
    sget-object v3, Lmh/J;->a:Ljava/lang/Object;

    .line 44
    .line 45
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    .line 47
    const/16 v5, 0x1f

    .line 48
    .line 49
    if-ge v3, v5, :cond_2

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    goto/16 :goto_c

    .line 54
    .line 55
    :cond_2
    iget v5, v1, Lmh/G;->a:F

    .line 56
    .line 57
    iget v6, v1, Lmh/G;->c:F

    .line 58
    .line 59
    mul-float/2addr v5, v6

    .line 60
    const/4 v7, 0x0

    .line 61
    int-to-float v7, v7

    .line 62
    invoke-static {v5, v7}, LO1/f;->a(FF)I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-ltz v8, :cond_16

    .line 67
    .line 68
    iget-wide v8, v1, Lmh/G;->d:J

    .line 69
    .line 70
    invoke-static {v8, v9, v6}, LU0/f;->f(JF)J

    .line 71
    .line 72
    .line 73
    move-result-wide v8

    .line 74
    const/16 v10, 0x20

    .line 75
    .line 76
    shr-long v11, v8, v10

    .line 77
    .line 78
    long-to-int v11, v11

    .line 79
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    float-to-double v11, v11

    .line 84
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 85
    .line 86
    .line 87
    move-result-wide v11

    .line 88
    double-to-float v11, v11

    .line 89
    const-wide v12, 0xffffffffL

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    and-long/2addr v8, v12

    .line 95
    long-to-int v8, v8

    .line 96
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    float-to-double v8, v8

    .line 101
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 102
    .line 103
    .line 104
    move-result-wide v8

    .line 105
    double-to-float v8, v8

    .line 106
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    int-to-long v14, v9

    .line 111
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    int-to-long v8, v8

    .line 116
    shl-long/2addr v14, v10

    .line 117
    and-long/2addr v8, v12

    .line 118
    or-long/2addr v8, v14

    .line 119
    iget-wide v14, v1, Lmh/G;->e:J

    .line 120
    .line 121
    invoke-static {v14, v15, v6}, LU0/c;->g(JF)J

    .line 122
    .line 123
    .line 124
    move-result-wide v14

    .line 125
    move v6, v10

    .line 126
    shr-long v10, v14, v6

    .line 127
    .line 128
    long-to-int v10, v10

    .line 129
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    invoke-static {v10}, Lqi/a;->b(F)I

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    int-to-float v10, v10

    .line 138
    and-long/2addr v14, v12

    .line 139
    long-to-int v11, v14

    .line 140
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    invoke-static {v11}, Lqi/a;->b(F)I

    .line 145
    .line 146
    .line 147
    move-result v11

    .line 148
    int-to-float v11, v11

    .line 149
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    int-to-long v14, v10

    .line 154
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 155
    .line 156
    .line 157
    move-result v10

    .line 158
    int-to-long v10, v10

    .line 159
    shl-long/2addr v14, v6

    .line 160
    and-long/2addr v10, v12

    .line 161
    or-long v17, v14, v10

    .line 162
    .line 163
    iget-object v6, v1, Lmh/G;->i:Lmh/q;

    .line 164
    .line 165
    if-eqz v6, :cond_4

    .line 166
    .line 167
    invoke-static {v6}, Lmh/f;->a(Lmh/q;)LV0/v;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    if-eqz v6, :cond_4

    .line 172
    .line 173
    instance-of v10, v6, LV0/d0;

    .line 174
    .line 175
    if-eqz v10, :cond_3

    .line 176
    .line 177
    check-cast v6, LV0/d0;

    .line 178
    .line 179
    invoke-virtual {v6, v8, v9}, LV0/d0;->b(J)Landroid/graphics/Shader;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    goto :goto_1

    .line 184
    :cond_3
    const/4 v6, 0x0

    .line 185
    :goto_1
    move-object/from16 v21, v6

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_4
    const/16 v21, 0x0

    .line 189
    .line 190
    :goto_2
    invoke-static {v5, v7}, LO1/f;->a(FF)I

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    if-gtz v6, :cond_5

    .line 195
    .line 196
    invoke-static {}, LJ3/p0;->a()Landroid/graphics/RenderEffect;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    move-wide v6, v8

    .line 201
    move-wide/from16 v8, v17

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_5
    const/16 v6, 0x21

    .line 205
    .line 206
    if-lt v3, v6, :cond_6

    .line 207
    .line 208
    if-eqz v21, :cond_6

    .line 209
    .line 210
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 211
    .line 212
    invoke-static {v0, v3}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    check-cast v3, LO1/c;

    .line 217
    .line 218
    invoke-interface {v3, v5}, LO1/c;->A1(F)F

    .line 219
    .line 220
    .line 221
    move-result v16

    .line 222
    const/16 v22, 0x0

    .line 223
    .line 224
    move-wide/from16 v19, v8

    .line 225
    .line 226
    invoke-static/range {v16 .. v22}, Lmh/J;->b(FJJLandroid/graphics/Shader;Z)Landroid/graphics/RenderEffect;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    const/16 v22, 0x1

    .line 231
    .line 232
    invoke-static/range {v16 .. v22}, Lmh/J;->b(FJJLandroid/graphics/Shader;Z)Landroid/graphics/RenderEffect;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    move-wide/from16 v8, v17

    .line 237
    .line 238
    move-wide/from16 v6, v19

    .line 239
    .line 240
    invoke-static {v5, v3}, LA1/k;->b(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    const-string v5, "createChainEffect(...)"

    .line 245
    .line 246
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_6
    move-wide v6, v8

    .line 251
    move-wide/from16 v8, v17

    .line 252
    .line 253
    :try_start_0
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 254
    .line 255
    invoke-static {v0, v3}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    check-cast v3, LO1/c;

    .line 260
    .line 261
    invoke-interface {v3, v5}, LO1/c;->A1(F)F

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    iget v10, v1, Lmh/G;->j:I

    .line 266
    .line 267
    invoke-static {v10}, LV0/p;->a(I)Landroid/graphics/Shader$TileMode;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    invoke-static {v3, v3, v10}, LJ3/q0;->a(FFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 272
    .line 273
    .line 274
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 275
    :goto_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 279
    .line 280
    invoke-static {v0, v5}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    check-cast v0, Landroid/content/Context;

    .line 285
    .line 286
    iget v5, v1, Lmh/G;->b:F

    .line 287
    .line 288
    const v10, 0x3ba3d70a    # 0.005f

    .line 289
    .line 290
    .line 291
    cmpl-float v11, v5, v10

    .line 292
    .line 293
    if-ltz v11, :cond_8

    .line 294
    .line 295
    new-instance v11, Landroid/graphics/BitmapShader;

    .line 296
    .line 297
    invoke-static {v5, v0}, Lmh/J;->c(FLandroid/content/Context;)Landroid/graphics/Bitmap;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    sget-object v5, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 302
    .line 303
    invoke-direct {v11, v0, v5, v5}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 304
    .line 305
    .line 306
    if-eqz v21, :cond_7

    .line 307
    .line 308
    invoke-static/range {v21 .. v21}, LJ3/j0;->a(Landroid/graphics/Shader;)Landroid/graphics/RenderEffect;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-static {v11}, LC3/W;->a(Landroid/graphics/BitmapShader;)Landroid/graphics/RenderEffect;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    sget-object v11, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 317
    .line 318
    invoke-static {v0, v5}, LA1/j;->c(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    goto :goto_4

    .line 323
    :cond_7
    invoke-static {v11}, LC3/W;->a(Landroid/graphics/BitmapShader;)Landroid/graphics/RenderEffect;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    :goto_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    sget-object v5, Landroid/graphics/BlendMode;->DST_ATOP:Landroid/graphics/BlendMode;

    .line 331
    .line 332
    invoke-static {v0, v3}, LJ3/k0;->a(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    :cond_8
    iget-object v0, v1, Lmh/G;->f:Ljava/util/List;

    .line 340
    .line 341
    check-cast v0, Ljava/lang/Iterable;

    .line 342
    .line 343
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    if-eqz v5, :cond_11

    .line 352
    .line 353
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v5

    .line 357
    check-cast v5, Lmh/z;

    .line 358
    .line 359
    invoke-virtual {v5}, Lmh/z;->a()Z

    .line 360
    .line 361
    .line 362
    move-result v11

    .line 363
    if-nez v11, :cond_9

    .line 364
    .line 365
    move/from16 p0, v10

    .line 366
    .line 367
    goto :goto_8

    .line 368
    :cond_9
    iget-object v11, v5, Lmh/z;->c:LV0/v;

    .line 369
    .line 370
    if-eqz v11, :cond_a

    .line 371
    .line 372
    instance-of v12, v11, LV0/d0;

    .line 373
    .line 374
    if-eqz v12, :cond_a

    .line 375
    .line 376
    check-cast v11, LV0/d0;

    .line 377
    .line 378
    invoke-virtual {v11, v6, v7}, LV0/d0;->b(J)Landroid/graphics/Shader;

    .line 379
    .line 380
    .line 381
    move-result-object v11

    .line 382
    goto :goto_6

    .line 383
    :cond_a
    const/4 v11, 0x0

    .line 384
    :goto_6
    iget v12, v1, Lmh/G;->g:F

    .line 385
    .line 386
    const/high16 v13, 0x3f800000    # 1.0f

    .line 387
    .line 388
    iget v14, v5, Lmh/z;->b:I

    .line 389
    .line 390
    if-eqz v11, :cond_d

    .line 391
    .line 392
    cmpl-float v5, v12, v13

    .line 393
    .line 394
    if-ltz v5, :cond_b

    .line 395
    .line 396
    invoke-static {v11}, LJ3/j0;->a(Landroid/graphics/Shader;)Landroid/graphics/RenderEffect;

    .line 397
    .line 398
    .line 399
    move-result-object v5

    .line 400
    move/from16 p0, v10

    .line 401
    .line 402
    goto :goto_7

    .line 403
    :cond_b
    new-instance v5, Landroid/graphics/BlendModeColorFilter;

    .line 404
    .line 405
    move/from16 p0, v10

    .line 406
    .line 407
    move-object v15, v11

    .line 408
    sget-wide v10, LV0/y;->g:J

    .line 409
    .line 410
    invoke-static {v10, v11, v12}, LV0/y;->b(JF)J

    .line 411
    .line 412
    .line 413
    move-result-wide v10

    .line 414
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 415
    .line 416
    .line 417
    move-result v10

    .line 418
    sget-object v11, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 419
    .line 420
    invoke-direct {v5, v10, v11}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v15}, LJ3/j0;->a(Landroid/graphics/Shader;)Landroid/graphics/RenderEffect;

    .line 424
    .line 425
    .line 426
    move-result-object v10

    .line 427
    invoke-static {v5, v10}, LA1/i;->a(Landroid/graphics/BlendModeColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    :goto_7
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    if-eqz v21, :cond_c

    .line 435
    .line 436
    invoke-static/range {v21 .. v21}, LJ3/j0;->a(Landroid/graphics/Shader;)Landroid/graphics/RenderEffect;

    .line 437
    .line 438
    .line 439
    move-result-object v10

    .line 440
    sget-object v11, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 441
    .line 442
    invoke-static {v10, v5}, LA1/j;->c(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    const-string v10, "createBlendModeEffect(...)"

    .line 447
    .line 448
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-static {v14}, LEi/N;->i(I)Landroid/graphics/BlendMode;

    .line 452
    .line 453
    .line 454
    move-result-object v10

    .line 455
    invoke-static {v3, v5, v10, v8, v9}, Lmh/J;->a(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;Landroid/graphics/BlendMode;J)Landroid/graphics/RenderEffect;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    :goto_8
    const/4 v11, 0x0

    .line 460
    goto :goto_9

    .line 461
    :cond_c
    invoke-static {v14}, LEi/N;->i(I)Landroid/graphics/BlendMode;

    .line 462
    .line 463
    .line 464
    move-result-object v10

    .line 465
    invoke-static {v3, v5, v10, v8, v9}, Lmh/J;->a(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;Landroid/graphics/BlendMode;J)Landroid/graphics/RenderEffect;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    goto :goto_8

    .line 470
    :cond_d
    move/from16 p0, v10

    .line 471
    .line 472
    cmpg-float v10, v12, v13

    .line 473
    .line 474
    const/4 v11, 0x0

    .line 475
    iget-wide v4, v5, Lmh/z;->a:J

    .line 476
    .line 477
    if-gez v10, :cond_e

    .line 478
    .line 479
    invoke-static {v4, v5}, LV0/y;->d(J)F

    .line 480
    .line 481
    .line 482
    move-result v10

    .line 483
    mul-float/2addr v10, v12

    .line 484
    invoke-static {v4, v5, v10}, LV0/y;->b(JF)J

    .line 485
    .line 486
    .line 487
    move-result-wide v4

    .line 488
    :cond_e
    invoke-static {v4, v5}, LV0/y;->d(J)F

    .line 489
    .line 490
    .line 491
    move-result v10

    .line 492
    cmpl-float v10, v10, p0

    .line 493
    .line 494
    if-ltz v10, :cond_10

    .line 495
    .line 496
    if-eqz v21, :cond_f

    .line 497
    .line 498
    new-instance v10, Landroid/graphics/BlendModeColorFilter;

    .line 499
    .line 500
    invoke-static {v4, v5}, LF3/m;->L(J)I

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    sget-object v5, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 505
    .line 506
    invoke-direct {v10, v4, v5}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    .line 507
    .line 508
    .line 509
    invoke-static/range {v21 .. v21}, LJ3/j0;->a(Landroid/graphics/Shader;)Landroid/graphics/RenderEffect;

    .line 510
    .line 511
    .line 512
    move-result-object v4

    .line 513
    invoke-static {v10, v4}, LA1/i;->a(Landroid/graphics/BlendModeColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    const-string v5, "createColorFilterEffect(...)"

    .line 518
    .line 519
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-static {v14}, LEi/N;->i(I)Landroid/graphics/BlendMode;

    .line 523
    .line 524
    .line 525
    move-result-object v5

    .line 526
    invoke-static {v3, v4, v5, v8, v9}, Lmh/J;->a(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;Landroid/graphics/BlendMode;J)Landroid/graphics/RenderEffect;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    goto :goto_9

    .line 531
    :cond_f
    new-instance v10, Landroid/graphics/BlendModeColorFilter;

    .line 532
    .line 533
    invoke-static {v4, v5}, LF3/m;->L(J)I

    .line 534
    .line 535
    .line 536
    move-result v4

    .line 537
    invoke-static {v14}, LEi/N;->i(I)Landroid/graphics/BlendMode;

    .line 538
    .line 539
    .line 540
    move-result-object v5

    .line 541
    invoke-direct {v10, v4, v5}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    .line 542
    .line 543
    .line 544
    invoke-static {v10, v3}, LA1/i;->a(Landroid/graphics/BlendModeColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 545
    .line 546
    .line 547
    move-result-object v3

    .line 548
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    :cond_10
    :goto_9
    move/from16 v10, p0

    .line 552
    .line 553
    goto/16 :goto_5

    .line 554
    .line 555
    :cond_11
    const/4 v11, 0x0

    .line 556
    sget-object v0, Landroid/graphics/BlendMode;->DST_IN:Landroid/graphics/BlendMode;

    .line 557
    .line 558
    iget-object v4, v1, Lmh/G;->h:LV0/v;

    .line 559
    .line 560
    if-eqz v4, :cond_14

    .line 561
    .line 562
    instance-of v5, v4, LV0/d0;

    .line 563
    .line 564
    if-eqz v5, :cond_12

    .line 565
    .line 566
    check-cast v4, LV0/d0;

    .line 567
    .line 568
    invoke-virtual {v4, v6, v7}, LV0/d0;->b(J)Landroid/graphics/Shader;

    .line 569
    .line 570
    .line 571
    move-result-object v4

    .line 572
    goto :goto_a

    .line 573
    :cond_12
    move-object v4, v11

    .line 574
    :goto_a
    if-nez v4, :cond_13

    .line 575
    .line 576
    goto :goto_b

    .line 577
    :cond_13
    invoke-static {v4}, LJ3/j0;->a(Landroid/graphics/Shader;)Landroid/graphics/RenderEffect;

    .line 578
    .line 579
    .line 580
    move-result-object v4

    .line 581
    const-string v5, "createShaderEffect(...)"

    .line 582
    .line 583
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    invoke-static {v3, v4, v0, v8, v9}, Lmh/J;->a(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;Landroid/graphics/BlendMode;J)Landroid/graphics/RenderEffect;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    :cond_14
    :goto_b
    new-instance v0, LV0/n;

    .line 591
    .line 592
    invoke-direct {v0, v3}, LV0/n;-><init>(Landroid/graphics/RenderEffect;)V

    .line 593
    .line 594
    .line 595
    :goto_c
    if-eqz v0, :cond_15

    .line 596
    .line 597
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v2

    .line 601
    check-cast v2, Lmh/W;

    .line 602
    .line 603
    invoke-virtual {v2, v1, v0}, Lmh/W;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 604
    .line 605
    .line 606
    return-object v0

    .line 607
    :cond_15
    return-object v11

    .line 608
    :catch_0
    move-exception v0

    .line 609
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 610
    .line 611
    invoke-static {v5}, LO1/f;->g(F)Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v2

    .line 615
    const-string v3, "Error whilst calling RenderEffect.createBlurEffect. This is likely because this device does not support a blur radius of "

    .line 616
    .line 617
    const-string v4, "dp"

    .line 618
    .line 619
    invoke-static {v3, v2, v4}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v2

    .line 623
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 624
    .line 625
    .line 626
    throw v1

    .line 627
    :cond_16
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 628
    .line 629
    const-string v1, "blurRadius needs to be equal or greater than 0.dp"

    .line 630
    .line 631
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    throw v0
.end method

.method public static c(Lmh/k;FLV0/v;Lmh/q$a;I)LV0/b0;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    invoke-static {v0}, Lmh/m;->a(Lmh/k;)F

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    and-int/lit8 v2, v1, 0x2

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-static {v0}, Lmh/m;->f(Lmh/k;)F

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    int-to-float v2, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move/from16 v2, p1

    .line 28
    .line 29
    :goto_0
    and-int/lit8 v5, v1, 0x4

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    if-eqz v5, :cond_2

    .line 33
    .line 34
    invoke-static {v0}, Lmh/m;->g(Lmh/k;)F

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v5, v6

    .line 40
    :goto_1
    and-int/lit8 v7, v1, 0x8

    .line 41
    .line 42
    const/4 v8, 0x0

    .line 43
    if-eqz v7, :cond_3

    .line 44
    .line 45
    invoke-static {v0}, Lmh/m;->h(Lmh/k;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    move-object v9, v7

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    move-object v9, v8

    .line 52
    :goto_2
    and-int/lit8 v7, v1, 0x10

    .line 53
    .line 54
    if-eqz v7, :cond_4

    .line 55
    .line 56
    const/high16 v6, 0x3f800000    # 1.0f

    .line 57
    .line 58
    :cond_4
    move v7, v3

    .line 59
    move v3, v5

    .line 60
    move v10, v6

    .line 61
    iget-wide v5, v0, Lmh/k;->Z:J

    .line 62
    .line 63
    iget-wide v11, v0, Lmh/k;->b0:J

    .line 64
    .line 65
    and-int/lit16 v13, v1, 0x80

    .line 66
    .line 67
    if-eqz v13, :cond_5

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-object v13, v8

    .line 73
    goto :goto_3

    .line 74
    :cond_5
    move-object/from16 v13, p2

    .line 75
    .line 76
    :goto_3
    and-int/lit16 v1, v1, 0x100

    .line 77
    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    move-object v1, v8

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    move-object/from16 v1, p3

    .line 83
    .line 84
    :goto_4
    iget-object v14, v0, Lmh/k;->n0:LV0/a0$a;

    .line 85
    .line 86
    invoke-static {v14, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_7

    .line 91
    .line 92
    const/4 v7, 0x3

    .line 93
    :cond_7
    const-string v8, "$this$getOrCreateRenderEffect"

    .line 94
    .line 95
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const-string v8, "tints"

    .line 99
    .line 100
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v8, "HazeEffectNode-getOrCreateRenderEffect"

    .line 104
    .line 105
    invoke-static {v8}, Lu5/a;->b(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    move-object v15, v13

    .line 109
    move v13, v7

    .line 110
    move-wide v7, v11

    .line 111
    move-object v11, v15

    .line 112
    move-object v12, v1

    .line 113
    :try_start_0
    new-instance v1, Lmh/G;

    .line 114
    .line 115
    invoke-direct/range {v1 .. v13}, Lmh/G;-><init>(FFFJJLjava/util/List;FLV0/v;Lmh/q;I)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0, v1}, Lmh/m;->b(Lmh/k;Lmh/G;)LV0/b0;

    .line 119
    .line 120
    .line 121
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 123
    .line 124
    .line 125
    return-object v0

    .line 126
    :catchall_0
    move-exception v0

    .line 127
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 128
    .line 129
    .line 130
    throw v0
.end method

.method public static final d(Lmh/k;)J
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lmh/k;->e0:J

    .line 7
    .line 8
    const-wide/16 v2, 0x10

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lmh/k;->V:Lmh/x;

    .line 16
    .line 17
    iget-wide v0, v0, Lmh/x;->a:J

    .line 18
    .line 19
    :goto_0
    cmp-long v2, v0, v2

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    return-wide v0

    .line 24
    :cond_1
    iget-object p0, p0, Lmh/k;->U:Lmh/x;

    .line 25
    .line 26
    iget-wide v0, p0, Lmh/x;->a:J

    .line 27
    .line 28
    return-wide v0
.end method

.method public static final e(Lmh/k;)Z
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lmh/k;->L:Lmh/w;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lmh/w;->b:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-ne p0, v0, :cond_0

    .line 25
    .line 26
    return v0

    .line 27
    :cond_0
    return v1

    .line 28
    :cond_1
    sget p0, Lmh/i;->a:F

    .line 29
    .line 30
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/16 v2, 0x1f

    .line 33
    .line 34
    if-lt p0, v2, :cond_2

    .line 35
    .line 36
    return v0

    .line 37
    :cond_2
    return v1
.end method

.method public static final f(Lmh/k;)F
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lmh/k;->c0:F

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lmh/k;->V:Lmh/x;

    .line 16
    .line 17
    iget v0, v0, Lmh/x;->c:F

    .line 18
    .line 19
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    iget-object p0, p0, Lmh/k;->U:Lmh/x;

    .line 27
    .line 28
    iget p0, p0, Lmh/x;->c:F

    .line 29
    .line 30
    return p0
.end method

.method public static final g(Lmh/k;)F
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lmh/k;->d0:F

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    cmpg-float v2, v1, v0

    .line 10
    .line 11
    const/high16 v3, 0x3f800000    # 1.0f

    .line 12
    .line 13
    if-gtz v2, :cond_0

    .line 14
    .line 15
    cmpg-float v2, v0, v3

    .line 16
    .line 17
    if-gtz v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lmh/k;->V:Lmh/x;

    .line 21
    .line 22
    iget v0, v0, Lmh/x;->d:F

    .line 23
    .line 24
    :goto_0
    cmpg-float v1, v1, v0

    .line 25
    .line 26
    if-gtz v1, :cond_1

    .line 27
    .line 28
    cmpg-float v1, v0, v3

    .line 29
    .line 30
    if-gtz v1, :cond_1

    .line 31
    .line 32
    return v0

    .line 33
    :cond_1
    iget-object p0, p0, Lmh/k;->U:Lmh/x;

    .line 34
    .line 35
    iget p0, p0, Lmh/x;->d:F

    .line 36
    .line 37
    return p0
.end method

.method public static final h(Lmh/k;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmh/k;",
            ")",
            "Ljava/util/List<",
            "Lmh/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lmh/k;->f0:Ljava/util/List;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Ljava/util/Collection;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v2

    .line 20
    :goto_0
    if-nez v0, :cond_4

    .line 21
    .line 22
    iget-object v0, p0, Lmh/k;->V:Lmh/x;

    .line 23
    .line 24
    iget-object v0, v0, Lmh/x;->b:Ljava/util/List;

    .line 25
    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, Ljava/util/Collection;

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object v0, v2

    .line 37
    :goto_1
    if-nez v0, :cond_4

    .line 38
    .line 39
    iget-object p0, p0, Lmh/k;->U:Lmh/x;

    .line 40
    .line 41
    iget-object p0, p0, Lmh/x;->b:Ljava/util/List;

    .line 42
    .line 43
    move-object v0, p0

    .line 44
    check-cast v0, Ljava/util/Collection;

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    move-object v2, p0

    .line 53
    :cond_2
    if-nez v2, :cond_3

    .line 54
    .line 55
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_3
    return-object v2

    .line 59
    :cond_4
    return-object v0
.end method

.method public static final i(Lmh/k;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lmh/k;->n0:LV0/a0$a;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method
