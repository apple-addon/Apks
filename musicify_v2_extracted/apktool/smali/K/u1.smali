.class public final LK/u1;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/r;


# instance fields
.field public final Q:LK/k;

.field public final T:LK/g0;

.field public U:Landroid/graphics/RenderNode;


# direct methods
.method public constructor <init>(Li1/T;LK/k;LK/g0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LK/u1;->Q:LK/k;

    .line 5
    .line 6
    iput-object p3, p0, LK/u1;->T:LK/g0;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p0, v0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2, p0}, Landroid/graphics/Canvas;->rotate(F)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-virtual {p2, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 23
    .line 24
    .line 25
    return p0
.end method


# virtual methods
.method public final i(Lo1/H;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Lo1/H;->a:LX0/a;

    .line 6
    .line 7
    invoke-interface {v2}, LX0/e;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    iget-object v5, v0, LK/u1;->Q:LK/k;

    .line 12
    .line 13
    invoke-virtual {v5, v3, v4}, LK/k;->l(J)V

    .line 14
    .line 15
    .line 16
    iget-object v3, v2, LX0/a;->b:LX0/a$b;

    .line 17
    .line 18
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget-object v4, v5, LK/k;->d:Lz0/C0;

    .line 27
    .line 28
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-interface {v2}, LX0/e;->c()J

    .line 32
    .line 33
    .line 34
    move-result-wide v6

    .line 35
    invoke-static {v6, v7}, LU0/f;->e(J)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    invoke-virtual {v1}, Lo1/H;->Z1()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    invoke-virtual {v3}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iget-object v6, v0, LK/u1;->T:LK/g0;

    .line 50
    .line 51
    if-nez v4, :cond_9

    .line 52
    .line 53
    iget-object v0, v6, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v0, v6, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-object v0, v6, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 72
    .line 73
    .line 74
    :cond_3
    iget-object v0, v6, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 79
    .line 80
    .line 81
    :cond_4
    iget-object v0, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 86
    .line 87
    .line 88
    :cond_5
    iget-object v0, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 93
    .line 94
    .line 95
    :cond_6
    iget-object v0, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 96
    .line 97
    if-eqz v0, :cond_7

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 100
    .line 101
    .line 102
    :cond_7
    iget-object v0, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 103
    .line 104
    if-eqz v0, :cond_8

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 107
    .line 108
    .line 109
    :cond_8
    invoke-virtual {v1}, Lo1/H;->Z1()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_9
    sget v4, LK/X;->a:F

    .line 114
    .line 115
    invoke-virtual {v1, v4}, Lo1/H;->A1(F)F

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    iget-object v7, v6, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 120
    .line 121
    invoke-static {v7}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    const/4 v8, 0x1

    .line 126
    const/4 v9, 0x0

    .line 127
    if-nez v7, :cond_b

    .line 128
    .line 129
    iget-object v7, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 130
    .line 131
    invoke-static {v7}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-nez v7, :cond_b

    .line 136
    .line 137
    iget-object v7, v6, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 138
    .line 139
    invoke-static {v7}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-nez v7, :cond_b

    .line 144
    .line 145
    iget-object v7, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 146
    .line 147
    invoke-static {v7}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-eqz v7, :cond_a

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_a
    move v7, v9

    .line 155
    goto :goto_1

    .line 156
    :cond_b
    :goto_0
    move v7, v8

    .line 157
    :goto_1
    iget-object v10, v6, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 158
    .line 159
    invoke-static {v10}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    if-nez v10, :cond_d

    .line 164
    .line 165
    iget-object v10, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 166
    .line 167
    invoke-static {v10}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    if-nez v10, :cond_d

    .line 172
    .line 173
    iget-object v10, v6, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 174
    .line 175
    invoke-static {v10}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 176
    .line 177
    .line 178
    move-result v10

    .line 179
    if-nez v10, :cond_d

    .line 180
    .line 181
    iget-object v10, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 182
    .line 183
    invoke-static {v10}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 184
    .line 185
    .line 186
    move-result v10

    .line 187
    if-eqz v10, :cond_c

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_c
    move v10, v9

    .line 191
    goto :goto_3

    .line 192
    :cond_d
    :goto_2
    move v10, v8

    .line 193
    :goto_3
    if-eqz v7, :cond_e

    .line 194
    .line 195
    if-eqz v10, :cond_e

    .line 196
    .line 197
    invoke-virtual {v0}, LK/u1;->v2()Landroid/graphics/RenderNode;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    invoke-virtual {v3}, Landroid/graphics/Canvas;->getWidth()I

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    invoke-virtual {v3}, Landroid/graphics/Canvas;->getHeight()I

    .line 206
    .line 207
    .line 208
    move-result v13

    .line 209
    invoke-virtual {v11, v9, v9, v12, v13}, Landroid/graphics/RenderNode;->setPosition(IIII)Z

    .line 210
    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_e
    if-eqz v7, :cond_f

    .line 214
    .line 215
    invoke-virtual {v0}, LK/u1;->v2()Landroid/graphics/RenderNode;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    invoke-virtual {v3}, Landroid/graphics/Canvas;->getWidth()I

    .line 220
    .line 221
    .line 222
    move-result v12

    .line 223
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 224
    .line 225
    .line 226
    move-result v13

    .line 227
    mul-int/lit8 v13, v13, 0x2

    .line 228
    .line 229
    add-int/2addr v13, v12

    .line 230
    invoke-virtual {v3}, Landroid/graphics/Canvas;->getHeight()I

    .line 231
    .line 232
    .line 233
    move-result v12

    .line 234
    invoke-virtual {v11, v9, v9, v13, v12}, Landroid/graphics/RenderNode;->setPosition(IIII)Z

    .line 235
    .line 236
    .line 237
    goto :goto_4

    .line 238
    :cond_f
    if-eqz v10, :cond_33

    .line 239
    .line 240
    invoke-virtual {v0}, LK/u1;->v2()Landroid/graphics/RenderNode;

    .line 241
    .line 242
    .line 243
    move-result-object v11

    .line 244
    invoke-virtual {v3}, Landroid/graphics/Canvas;->getWidth()I

    .line 245
    .line 246
    .line 247
    move-result v12

    .line 248
    invoke-virtual {v3}, Landroid/graphics/Canvas;->getHeight()I

    .line 249
    .line 250
    .line 251
    move-result v13

    .line 252
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 253
    .line 254
    .line 255
    move-result v14

    .line 256
    mul-int/lit8 v14, v14, 0x2

    .line 257
    .line 258
    add-int/2addr v14, v13

    .line 259
    invoke-virtual {v11, v9, v9, v12, v14}, Landroid/graphics/RenderNode;->setPosition(IIII)Z

    .line 260
    .line 261
    .line 262
    :goto_4
    invoke-virtual {v0}, LK/u1;->v2()Landroid/graphics/RenderNode;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    invoke-virtual {v11}, Landroid/graphics/RenderNode;->beginRecording()Landroid/graphics/RecordingCanvas;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    iget-object v12, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 271
    .line 272
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 273
    .line 274
    .line 275
    move-result v12

    .line 276
    const/high16 v13, 0x42b40000    # 90.0f

    .line 277
    .line 278
    if-eqz v12, :cond_11

    .line 279
    .line 280
    iget-object v12, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 281
    .line 282
    if-nez v12, :cond_10

    .line 283
    .line 284
    sget-object v12, LO/D0;->Horizontal:LO/D0;

    .line 285
    .line 286
    invoke-virtual {v6, v12}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 287
    .line 288
    .line 289
    move-result-object v12

    .line 290
    iput-object v12, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 291
    .line 292
    :cond_10
    invoke-static {v13, v12, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 293
    .line 294
    .line 295
    invoke-virtual {v12}, Landroid/widget/EdgeEffect;->finish()V

    .line 296
    .line 297
    .line 298
    :cond_11
    iget-object v12, v6, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 299
    .line 300
    invoke-static {v12}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 301
    .line 302
    .line 303
    move-result v12

    .line 304
    const/high16 v14, 0x43870000    # 270.0f

    .line 305
    .line 306
    const-wide v16, 0xffffffffL

    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    const/16 v9, 0x1f

    .line 312
    .line 313
    if-eqz v12, :cond_15

    .line 314
    .line 315
    invoke-virtual {v6}, LK/g0;->c()Landroid/widget/EdgeEffect;

    .line 316
    .line 317
    .line 318
    move-result-object v12

    .line 319
    invoke-static {v14, v12, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 320
    .line 321
    .line 322
    move-result v18

    .line 323
    iget-object v13, v6, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 324
    .line 325
    invoke-static {v13}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 326
    .line 327
    .line 328
    move-result v13

    .line 329
    if-eqz v13, :cond_16

    .line 330
    .line 331
    invoke-virtual {v5}, LK/k;->b()J

    .line 332
    .line 333
    .line 334
    move-result-wide v19

    .line 335
    and-long v14, v19, v16

    .line 336
    .line 337
    long-to-int v14, v14

    .line 338
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 339
    .line 340
    .line 341
    move-result v14

    .line 342
    iget-object v15, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 343
    .line 344
    if-nez v15, :cond_12

    .line 345
    .line 346
    sget-object v15, LO/D0;->Horizontal:LO/D0;

    .line 347
    .line 348
    invoke-virtual {v6, v15}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 349
    .line 350
    .line 351
    move-result-object v15

    .line 352
    iput-object v15, v6, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 353
    .line 354
    :cond_12
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 355
    .line 356
    if-lt v13, v9, :cond_13

    .line 357
    .line 358
    invoke-static {v12}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 359
    .line 360
    .line 361
    move-result v12

    .line 362
    goto :goto_5

    .line 363
    :cond_13
    const/4 v12, 0x0

    .line 364
    :goto_5
    int-to-float v9, v8

    .line 365
    sub-float/2addr v9, v14

    .line 366
    const/16 v14, 0x1f

    .line 367
    .line 368
    if-lt v13, v14, :cond_14

    .line 369
    .line 370
    invoke-static {v15, v12, v9}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 371
    .line 372
    .line 373
    goto :goto_6

    .line 374
    :cond_14
    invoke-virtual {v15, v12, v9}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 375
    .line 376
    .line 377
    goto :goto_6

    .line 378
    :cond_15
    const/16 v18, 0x0

    .line 379
    .line 380
    :cond_16
    :goto_6
    iget-object v9, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 381
    .line 382
    invoke-static {v9}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    const/high16 v12, 0x43340000    # 180.0f

    .line 387
    .line 388
    if-eqz v9, :cond_18

    .line 389
    .line 390
    iget-object v9, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 391
    .line 392
    if-nez v9, :cond_17

    .line 393
    .line 394
    sget-object v9, LO/D0;->Vertical:LO/D0;

    .line 395
    .line 396
    invoke-virtual {v6, v9}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 397
    .line 398
    .line 399
    move-result-object v9

    .line 400
    iput-object v9, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 401
    .line 402
    :cond_17
    invoke-static {v12, v9, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 403
    .line 404
    .line 405
    invoke-virtual {v9}, Landroid/widget/EdgeEffect;->finish()V

    .line 406
    .line 407
    .line 408
    :cond_18
    iget-object v9, v6, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 409
    .line 410
    invoke-static {v9}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 411
    .line 412
    .line 413
    move-result v9

    .line 414
    const/16 v13, 0x20

    .line 415
    .line 416
    if-eqz v9, :cond_1e

    .line 417
    .line 418
    invoke-virtual {v6}, LK/g0;->e()Landroid/widget/EdgeEffect;

    .line 419
    .line 420
    .line 421
    move-result-object v9

    .line 422
    const/4 v14, 0x0

    .line 423
    invoke-static {v14, v9, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 424
    .line 425
    .line 426
    move-result v15

    .line 427
    if-nez v15, :cond_1a

    .line 428
    .line 429
    if-eqz v18, :cond_19

    .line 430
    .line 431
    goto :goto_7

    .line 432
    :cond_19
    const/16 v18, 0x0

    .line 433
    .line 434
    goto :goto_8

    .line 435
    :cond_1a
    :goto_7
    move/from16 v18, v8

    .line 436
    .line 437
    :goto_8
    iget-object v14, v6, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 438
    .line 439
    invoke-static {v14}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 440
    .line 441
    .line 442
    move-result v14

    .line 443
    if-eqz v14, :cond_1e

    .line 444
    .line 445
    invoke-virtual {v5}, LK/k;->b()J

    .line 446
    .line 447
    .line 448
    move-result-wide v14

    .line 449
    shr-long/2addr v14, v13

    .line 450
    long-to-int v14, v14

    .line 451
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 452
    .line 453
    .line 454
    move-result v14

    .line 455
    iget-object v15, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 456
    .line 457
    if-nez v15, :cond_1b

    .line 458
    .line 459
    sget-object v15, LO/D0;->Vertical:LO/D0;

    .line 460
    .line 461
    invoke-virtual {v6, v15}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 462
    .line 463
    .line 464
    move-result-object v15

    .line 465
    iput-object v15, v6, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 466
    .line 467
    :cond_1b
    move/from16 v21, v13

    .line 468
    .line 469
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 470
    .line 471
    const/16 v8, 0x1f

    .line 472
    .line 473
    if-lt v13, v8, :cond_1c

    .line 474
    .line 475
    invoke-static {v9}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 476
    .line 477
    .line 478
    move-result v9

    .line 479
    goto :goto_9

    .line 480
    :cond_1c
    const/4 v9, 0x0

    .line 481
    :goto_9
    if-lt v13, v8, :cond_1d

    .line 482
    .line 483
    invoke-static {v15, v9, v14}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 484
    .line 485
    .line 486
    goto :goto_a

    .line 487
    :cond_1d
    invoke-virtual {v15, v9, v14}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 488
    .line 489
    .line 490
    goto :goto_a

    .line 491
    :cond_1e
    move/from16 v21, v13

    .line 492
    .line 493
    :goto_a
    iget-object v8, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 494
    .line 495
    invoke-static {v8}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 496
    .line 497
    .line 498
    move-result v8

    .line 499
    if-eqz v8, :cond_20

    .line 500
    .line 501
    iget-object v8, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 502
    .line 503
    if-nez v8, :cond_1f

    .line 504
    .line 505
    sget-object v8, LO/D0;->Horizontal:LO/D0;

    .line 506
    .line 507
    invoke-virtual {v6, v8}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 508
    .line 509
    .line 510
    move-result-object v8

    .line 511
    iput-object v8, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 512
    .line 513
    :cond_1f
    const/high16 v13, 0x43870000    # 270.0f

    .line 514
    .line 515
    invoke-static {v13, v8, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 516
    .line 517
    .line 518
    invoke-virtual {v8}, Landroid/widget/EdgeEffect;->finish()V

    .line 519
    .line 520
    .line 521
    :cond_20
    iget-object v8, v6, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 522
    .line 523
    invoke-static {v8}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 524
    .line 525
    .line 526
    move-result v8

    .line 527
    if-eqz v8, :cond_26

    .line 528
    .line 529
    invoke-virtual {v6}, LK/g0;->d()Landroid/widget/EdgeEffect;

    .line 530
    .line 531
    .line 532
    move-result-object v8

    .line 533
    const/high16 v9, 0x42b40000    # 90.0f

    .line 534
    .line 535
    invoke-static {v9, v8, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 536
    .line 537
    .line 538
    move-result v9

    .line 539
    if-nez v9, :cond_22

    .line 540
    .line 541
    if-eqz v18, :cond_21

    .line 542
    .line 543
    goto :goto_b

    .line 544
    :cond_21
    const/16 v18, 0x0

    .line 545
    .line 546
    goto :goto_c

    .line 547
    :cond_22
    :goto_b
    const/16 v18, 0x1

    .line 548
    .line 549
    :goto_c
    iget-object v9, v6, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 550
    .line 551
    invoke-static {v9}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 552
    .line 553
    .line 554
    move-result v9

    .line 555
    if-eqz v9, :cond_26

    .line 556
    .line 557
    invoke-virtual {v5}, LK/k;->b()J

    .line 558
    .line 559
    .line 560
    move-result-wide v13

    .line 561
    and-long v13, v13, v16

    .line 562
    .line 563
    long-to-int v9, v13

    .line 564
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 565
    .line 566
    .line 567
    move-result v9

    .line 568
    iget-object v13, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 569
    .line 570
    if-nez v13, :cond_23

    .line 571
    .line 572
    sget-object v13, LO/D0;->Horizontal:LO/D0;

    .line 573
    .line 574
    invoke-virtual {v6, v13}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 575
    .line 576
    .line 577
    move-result-object v13

    .line 578
    iput-object v13, v6, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 579
    .line 580
    :cond_23
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 581
    .line 582
    const/16 v15, 0x1f

    .line 583
    .line 584
    if-lt v14, v15, :cond_24

    .line 585
    .line 586
    invoke-static {v8}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 587
    .line 588
    .line 589
    move-result v8

    .line 590
    goto :goto_d

    .line 591
    :cond_24
    const/4 v8, 0x0

    .line 592
    :goto_d
    if-lt v14, v15, :cond_25

    .line 593
    .line 594
    invoke-static {v13, v8, v9}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 595
    .line 596
    .line 597
    goto :goto_e

    .line 598
    :cond_25
    invoke-virtual {v13, v8, v9}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 599
    .line 600
    .line 601
    :cond_26
    :goto_e
    iget-object v8, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 602
    .line 603
    invoke-static {v8}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 604
    .line 605
    .line 606
    move-result v8

    .line 607
    if-eqz v8, :cond_28

    .line 608
    .line 609
    iget-object v8, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 610
    .line 611
    if-nez v8, :cond_27

    .line 612
    .line 613
    sget-object v8, LO/D0;->Vertical:LO/D0;

    .line 614
    .line 615
    invoke-virtual {v6, v8}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 616
    .line 617
    .line 618
    move-result-object v8

    .line 619
    iput-object v8, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 620
    .line 621
    :cond_27
    const/4 v14, 0x0

    .line 622
    invoke-static {v14, v8, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 623
    .line 624
    .line 625
    invoke-virtual {v8}, Landroid/widget/EdgeEffect;->finish()V

    .line 626
    .line 627
    .line 628
    goto :goto_f

    .line 629
    :cond_28
    const/4 v14, 0x0

    .line 630
    :goto_f
    iget-object v8, v6, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 631
    .line 632
    invoke-static {v8}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 633
    .line 634
    .line 635
    move-result v8

    .line 636
    if-eqz v8, :cond_2f

    .line 637
    .line 638
    invoke-virtual {v6}, LK/g0;->b()Landroid/widget/EdgeEffect;

    .line 639
    .line 640
    .line 641
    move-result-object v8

    .line 642
    invoke-static {v12, v8, v11}, LK/u1;->u2(FLandroid/widget/EdgeEffect;Landroid/graphics/RecordingCanvas;)Z

    .line 643
    .line 644
    .line 645
    move-result v9

    .line 646
    if-nez v9, :cond_2a

    .line 647
    .line 648
    if-eqz v18, :cond_29

    .line 649
    .line 650
    goto :goto_10

    .line 651
    :cond_29
    const/4 v9, 0x0

    .line 652
    goto :goto_11

    .line 653
    :cond_2a
    :goto_10
    const/4 v9, 0x1

    .line 654
    :goto_11
    iget-object v12, v6, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 655
    .line 656
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 657
    .line 658
    .line 659
    move-result v12

    .line 660
    if-eqz v12, :cond_2e

    .line 661
    .line 662
    invoke-virtual {v5}, LK/k;->b()J

    .line 663
    .line 664
    .line 665
    move-result-wide v12

    .line 666
    shr-long v12, v12, v21

    .line 667
    .line 668
    long-to-int v12, v12

    .line 669
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 670
    .line 671
    .line 672
    move-result v12

    .line 673
    iget-object v13, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 674
    .line 675
    if-nez v13, :cond_2b

    .line 676
    .line 677
    sget-object v13, LO/D0;->Vertical:LO/D0;

    .line 678
    .line 679
    invoke-virtual {v6, v13}, LK/g0;->a(LO/D0;)Landroid/widget/EdgeEffect;

    .line 680
    .line 681
    .line 682
    move-result-object v13

    .line 683
    iput-object v13, v6, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 684
    .line 685
    :cond_2b
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 686
    .line 687
    const/16 v15, 0x1f

    .line 688
    .line 689
    if-lt v6, v15, :cond_2c

    .line 690
    .line 691
    invoke-static {v8}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 692
    .line 693
    .line 694
    move-result v8

    .line 695
    :goto_12
    const/4 v14, 0x1

    .line 696
    goto :goto_13

    .line 697
    :cond_2c
    move v8, v14

    .line 698
    goto :goto_12

    .line 699
    :goto_13
    int-to-float v14, v14

    .line 700
    sub-float/2addr v14, v12

    .line 701
    if-lt v6, v15, :cond_2d

    .line 702
    .line 703
    invoke-static {v13, v8, v14}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 704
    .line 705
    .line 706
    goto :goto_14

    .line 707
    :cond_2d
    invoke-virtual {v13, v8, v14}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 708
    .line 709
    .line 710
    :cond_2e
    :goto_14
    move/from16 v18, v9

    .line 711
    .line 712
    :cond_2f
    if-eqz v18, :cond_30

    .line 713
    .line 714
    invoke-virtual {v5}, LK/k;->c()V

    .line 715
    .line 716
    .line 717
    :cond_30
    if-eqz v10, :cond_31

    .line 718
    .line 719
    const/4 v14, 0x0

    .line 720
    goto :goto_15

    .line 721
    :cond_31
    move v14, v4

    .line 722
    :goto_15
    if-eqz v7, :cond_32

    .line 723
    .line 724
    const/4 v4, 0x0

    .line 725
    :cond_32
    invoke-virtual {v1}, Lo1/H;->getLayoutDirection()LO1/n;

    .line 726
    .line 727
    .line 728
    move-result-object v5

    .line 729
    invoke-static {v11}, LV0/c;->a(Landroid/graphics/Canvas;)LV0/b;

    .line 730
    .line 731
    .line 732
    move-result-object v6

    .line 733
    invoke-interface {v2}, LX0/e;->c()J

    .line 734
    .line 735
    .line 736
    move-result-wide v7

    .line 737
    iget-object v9, v2, LX0/a;->b:LX0/a$b;

    .line 738
    .line 739
    invoke-virtual {v9}, LX0/a$b;->b()LO1/c;

    .line 740
    .line 741
    .line 742
    move-result-object v9

    .line 743
    iget-object v10, v2, LX0/a;->b:LX0/a$b;

    .line 744
    .line 745
    invoke-virtual {v10}, LX0/a$b;->c()LO1/n;

    .line 746
    .line 747
    .line 748
    move-result-object v10

    .line 749
    iget-object v11, v2, LX0/a;->b:LX0/a$b;

    .line 750
    .line 751
    invoke-virtual {v11}, LX0/a$b;->a()LV0/x;

    .line 752
    .line 753
    .line 754
    move-result-object v11

    .line 755
    iget-object v12, v2, LX0/a;->b:LX0/a$b;

    .line 756
    .line 757
    invoke-virtual {v12}, LX0/a$b;->d()J

    .line 758
    .line 759
    .line 760
    move-result-wide v12

    .line 761
    iget-object v15, v2, LX0/a;->b:LX0/a$b;

    .line 762
    .line 763
    move-object/from16 v16, v3

    .line 764
    .line 765
    iget-object v3, v15, LX0/a$b;->b:LY0/e;

    .line 766
    .line 767
    invoke-virtual {v15, v1}, LX0/a$b;->f(LO1/c;)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v15, v5}, LX0/a$b;->g(LO1/n;)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v15, v6}, LX0/a$b;->e(LV0/x;)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v15, v7, v8}, LX0/a$b;->h(J)V

    .line 777
    .line 778
    .line 779
    const/4 v5, 0x0

    .line 780
    iput-object v5, v15, LX0/a$b;->b:LY0/e;

    .line 781
    .line 782
    invoke-virtual {v6}, LV0/b;->save()V

    .line 783
    .line 784
    .line 785
    :try_start_0
    iget-object v5, v2, LX0/a;->b:LX0/a$b;

    .line 786
    .line 787
    iget-object v5, v5, LX0/a$b;->a:LX0/b;

    .line 788
    .line 789
    invoke-virtual {v5, v14, v4}, LX0/b;->a(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 790
    .line 791
    .line 792
    :try_start_1
    invoke-virtual {v1}, Lo1/H;->Z1()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 793
    .line 794
    .line 795
    :try_start_2
    iget-object v1, v2, LX0/a;->b:LX0/a$b;

    .line 796
    .line 797
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 798
    .line 799
    neg-float v5, v14

    .line 800
    neg-float v4, v4

    .line 801
    invoke-virtual {v1, v5, v4}, LX0/b;->a(FF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 802
    .line 803
    .line 804
    invoke-virtual {v6}, LV0/b;->g()V

    .line 805
    .line 806
    .line 807
    iget-object v1, v2, LX0/a;->b:LX0/a$b;

    .line 808
    .line 809
    invoke-virtual {v1, v9}, LX0/a$b;->f(LO1/c;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v1, v10}, LX0/a$b;->g(LO1/n;)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v1, v11}, LX0/a$b;->e(LV0/x;)V

    .line 816
    .line 817
    .line 818
    invoke-virtual {v1, v12, v13}, LX0/a$b;->h(J)V

    .line 819
    .line 820
    .line 821
    iput-object v3, v1, LX0/a$b;->b:LY0/e;

    .line 822
    .line 823
    invoke-virtual {v0}, LK/u1;->v2()Landroid/graphics/RenderNode;

    .line 824
    .line 825
    .line 826
    move-result-object v1

    .line 827
    invoke-virtual {v1}, Landroid/graphics/RenderNode;->endRecording()V

    .line 828
    .line 829
    .line 830
    invoke-virtual/range {v16 .. v16}, Landroid/graphics/Canvas;->save()I

    .line 831
    .line 832
    .line 833
    move-result v1

    .line 834
    move-object/from16 v2, v16

    .line 835
    .line 836
    invoke-virtual {v2, v5, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v0}, LK/u1;->v2()Landroid/graphics/RenderNode;

    .line 840
    .line 841
    .line 842
    move-result-object v0

    .line 843
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->drawRenderNode(Landroid/graphics/RenderNode;)V

    .line 844
    .line 845
    .line 846
    invoke-virtual {v2, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 847
    .line 848
    .line 849
    return-void

    .line 850
    :catchall_0
    move-exception v0

    .line 851
    goto :goto_16

    .line 852
    :catchall_1
    move-exception v0

    .line 853
    :try_start_3
    iget-object v1, v2, LX0/a;->b:LX0/a$b;

    .line 854
    .line 855
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 856
    .line 857
    neg-float v5, v14

    .line 858
    neg-float v4, v4

    .line 859
    invoke-virtual {v1, v5, v4}, LX0/b;->a(FF)V

    .line 860
    .line 861
    .line 862
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 863
    :goto_16
    invoke-virtual {v6}, LV0/b;->g()V

    .line 864
    .line 865
    .line 866
    iget-object v1, v2, LX0/a;->b:LX0/a$b;

    .line 867
    .line 868
    invoke-virtual {v1, v9}, LX0/a$b;->f(LO1/c;)V

    .line 869
    .line 870
    .line 871
    invoke-virtual {v1, v10}, LX0/a$b;->g(LO1/n;)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {v1, v11}, LX0/a$b;->e(LV0/x;)V

    .line 875
    .line 876
    .line 877
    invoke-virtual {v1, v12, v13}, LX0/a$b;->h(J)V

    .line 878
    .line 879
    .line 880
    iput-object v3, v1, LX0/a$b;->b:LY0/e;

    .line 881
    .line 882
    throw v0

    .line 883
    :cond_33
    invoke-virtual {v1}, Lo1/H;->Z1()V

    .line 884
    .line 885
    .line 886
    return-void
.end method

.method public final v2()Landroid/graphics/RenderNode;
    .locals 2

    .line 1
    iget-object v0, p0, LK/u1;->U:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/RenderNode;

    .line 6
    .line 7
    const-string v1, "AndroidEdgeEffectOverscrollEffect"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Landroid/graphics/RenderNode;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LK/u1;->U:Landroid/graphics/RenderNode;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method
