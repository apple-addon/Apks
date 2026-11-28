.class public final Lׅ/mk;
.super Landroid/util/Property;
.source "_"


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/mk;->В:I

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/mk;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    check-cast p1, Landroid/view/View;

    .line 8
    .line 9
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getClipBounds()Landroid/graphics/Rect;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :pswitch_0
    check-cast p1, Landroid/view/View;

    .line 17
    .line 18
    sget-object v0, Lׅ/h82;->В:Lׅ/j82;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lׅ/j82;->a(Landroid/view/View;)F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :pswitch_1
    check-cast p1, Lׅ/cw;

    .line 30
    .line 31
    invoke-virtual {p1}, Lׅ/cw;->B()F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :pswitch_2
    check-cast p1, Lׅ/bl;

    .line 41
    .line 42
    iget p1, p1, Lׅ/bl;->у:F

    .line 43
    .line 44
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :pswitch_3
    check-cast p1, Lׅ/bl;

    .line 50
    .line 51
    iget p1, p1, Lׅ/bl;->y:F

    .line 52
    .line 53
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :pswitch_4
    check-cast p1, Landroid/view/View;

    .line 59
    .line 60
    return-object v1

    .line 61
    :pswitch_5
    check-cast p1, Landroid/view/View;

    .line 62
    .line 63
    return-object v1

    .line 64
    :pswitch_6
    check-cast p1, Landroid/view/View;

    .line 65
    .line 66
    return-object v1

    .line 67
    :pswitch_7
    check-cast p1, Lׅ/pk;

    .line 68
    .line 69
    return-object v1

    .line 70
    :pswitch_8
    check-cast p1, Lׅ/pk;

    .line 71
    .line 72
    return-object v1

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/mk;->В:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p1

    .line 11
    .line 12
    check-cast v1, Landroid/view/View;

    .line 13
    .line 14
    move-object/from16 v2, p2

    .line 15
    .line 16
    check-cast v2, Landroid/graphics/Rect;

    .line 17
    .line 18
    sget-object v3, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    move-object/from16 v1, p1

    .line 25
    .line 26
    check-cast v1, Landroid/view/View;

    .line 27
    .line 28
    move-object/from16 v2, p2

    .line 29
    .line 30
    check-cast v2, Ljava/lang/Float;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    sget-object v3, Lׅ/h82;->В:Lׅ/j82;

    .line 37
    .line 38
    invoke-virtual {v3, v1, v2}, Lׅ/j82;->b(Landroid/view/View;F)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_1
    move-object/from16 v1, p1

    .line 43
    .line 44
    check-cast v1, Lׅ/cw;

    .line 45
    .line 46
    move-object/from16 v2, p2

    .line 47
    .line 48
    check-cast v2, Ljava/lang/Float;

    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    iget v3, v1, Lׅ/cw;->Р:F

    .line 55
    .line 56
    cmpl-float v3, v3, v2

    .line 57
    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    iput v2, v1, Lׅ/cw;->Р:F

    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void

    .line 66
    :pswitch_2
    move-object/from16 v1, p1

    .line 67
    .line 68
    check-cast v1, Lׅ/bl;

    .line 69
    .line 70
    move-object/from16 v2, p2

    .line 71
    .line 72
    check-cast v2, Ljava/lang/Float;

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    iput v2, v1, Lׅ/bl;->у:F

    .line 79
    .line 80
    return-void

    .line 81
    :pswitch_3
    move-object/from16 v1, p1

    .line 82
    .line 83
    check-cast v1, Lׅ/bl;

    .line 84
    .line 85
    move-object/from16 v4, p2

    .line 86
    .line 87
    check-cast v4, Ljava/lang/Float;

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    iput v4, v1, Lׅ/bl;->y:F

    .line 94
    .line 95
    const v5, 0x45a8c000    # 5400.0f

    .line 96
    .line 97
    .line 98
    mul-float v5, v5, v4

    .line 99
    .line 100
    float-to-int v5, v5

    .line 101
    iget-object v6, v1, Lׅ/bl;->Х:Lׅ/g30;

    .line 102
    .line 103
    iget-object v7, v1, Lׅ/af0;->B:[F

    .line 104
    .line 105
    const/high16 v8, 0x44be0000    # 1520.0f

    .line 106
    .line 107
    mul-float v4, v4, v8

    .line 108
    .line 109
    const/high16 v8, -0x3e600000    # -20.0f

    .line 110
    .line 111
    add-float/2addr v8, v4

    .line 112
    aput v8, v7, v3

    .line 113
    .line 114
    aput v4, v7, v2

    .line 115
    .line 116
    const/4 v4, 0x0

    .line 117
    :goto_0
    const/4 v8, 0x4

    .line 118
    if-ge v4, v8, :cond_1

    .line 119
    .line 120
    sget-object v8, Lׅ/bl;->K:[I

    .line 121
    .line 122
    aget v8, v8, v4

    .line 123
    .line 124
    sub-int v8, v5, v8

    .line 125
    .line 126
    int-to-float v8, v8

    .line 127
    const/16 v9, 0x29b

    .line 128
    .line 129
    int-to-float v9, v9

    .line 130
    div-float/2addr v8, v9

    .line 131
    aget v10, v7, v2

    .line 132
    .line 133
    invoke-virtual {v6, v8}, Lׅ/kn0;->getInterpolation(F)F

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    const/high16 v11, 0x437a0000    # 250.0f

    .line 138
    .line 139
    mul-float v8, v8, v11

    .line 140
    .line 141
    add-float/2addr v8, v10

    .line 142
    aput v8, v7, v2

    .line 143
    .line 144
    sget-object v8, Lׅ/bl;->Н:[I

    .line 145
    .line 146
    aget v8, v8, v4

    .line 147
    .line 148
    sub-int v8, v5, v8

    .line 149
    .line 150
    int-to-float v8, v8

    .line 151
    div-float/2addr v8, v9

    .line 152
    aget v9, v7, v3

    .line 153
    .line 154
    invoke-virtual {v6, v8}, Lׅ/kn0;->getInterpolation(F)F

    .line 155
    .line 156
    .line 157
    move-result v8

    .line 158
    mul-float v8, v8, v11

    .line 159
    .line 160
    add-float/2addr v8, v9

    .line 161
    aput v8, v7, v3

    .line 162
    .line 163
    add-int/lit8 v4, v4, 0x1

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_1
    aget v4, v7, v3

    .line 167
    .line 168
    aget v9, v7, v2

    .line 169
    .line 170
    sub-float v10, v9, v4

    .line 171
    .line 172
    iget v11, v1, Lׅ/bl;->у:F

    .line 173
    .line 174
    mul-float v10, v10, v11

    .line 175
    .line 176
    add-float/2addr v10, v4

    .line 177
    aput v10, v7, v3

    .line 178
    .line 179
    const/high16 v4, 0x43b40000    # 360.0f

    .line 180
    .line 181
    div-float/2addr v10, v4

    .line 182
    aput v10, v7, v3

    .line 183
    .line 184
    div-float/2addr v9, v4

    .line 185
    aput v9, v7, v2

    .line 186
    .line 187
    iget-object v2, v1, Lׅ/bl;->X:Lׅ/cl;

    .line 188
    .line 189
    const/4 v4, 0x0

    .line 190
    :goto_1
    if-ge v4, v8, :cond_3

    .line 191
    .line 192
    sget-object v7, Lׅ/bl;->H:[I

    .line 193
    .line 194
    aget v7, v7, v4

    .line 195
    .line 196
    sub-int v7, v5, v7

    .line 197
    .line 198
    int-to-float v7, v7

    .line 199
    const/16 v9, 0x14d

    .line 200
    .line 201
    int-to-float v9, v9

    .line 202
    div-float/2addr v7, v9

    .line 203
    const/4 v9, 0x0

    .line 204
    cmpl-float v9, v7, v9

    .line 205
    .line 206
    if-ltz v9, :cond_2

    .line 207
    .line 208
    const/high16 v9, 0x3f800000    # 1.0f

    .line 209
    .line 210
    cmpg-float v9, v7, v9

    .line 211
    .line 212
    if-gtz v9, :cond_2

    .line 213
    .line 214
    iget v5, v1, Lׅ/bl;->x:I

    .line 215
    .line 216
    add-int/2addr v4, v5

    .line 217
    iget-object v5, v2, Lׅ/cl;->А:[I

    .line 218
    .line 219
    array-length v8, v5

    .line 220
    rem-int/2addr v4, v8

    .line 221
    add-int/lit8 v8, v4, 0x1

    .line 222
    .line 223
    array-length v9, v5

    .line 224
    rem-int/2addr v8, v9

    .line 225
    aget v4, v5, v4

    .line 226
    .line 227
    iget-object v5, v1, Lׅ/af0;->В:Lׅ/bf0;

    .line 228
    .line 229
    iget v5, v5, Lׅ/cw;->р:I

    .line 230
    .line 231
    invoke-static {v4, v5}, Lׅ/tt0;->X(II)I

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    iget-object v2, v2, Lׅ/cl;->А:[I

    .line 236
    .line 237
    aget v2, v2, v8

    .line 238
    .line 239
    iget-object v5, v1, Lׅ/af0;->В:Lׅ/bf0;

    .line 240
    .line 241
    iget v5, v5, Lׅ/cw;->р:I

    .line 242
    .line 243
    invoke-static {v2, v5}, Lׅ/tt0;->X(II)I

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    invoke-virtual {v6, v7}, Lׅ/kn0;->getInterpolation(F)F

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    iget-object v6, v1, Lׅ/af0;->А:[I

    .line 252
    .line 253
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    shr-int/lit8 v7, v4, 0x18

    .line 266
    .line 267
    and-int/lit16 v7, v7, 0xff

    .line 268
    .line 269
    int-to-float v7, v7

    .line 270
    const/high16 v8, 0x437f0000    # 255.0f

    .line 271
    .line 272
    div-float/2addr v7, v8

    .line 273
    shr-int/lit8 v9, v4, 0x10

    .line 274
    .line 275
    and-int/lit16 v9, v9, 0xff

    .line 276
    .line 277
    int-to-float v9, v9

    .line 278
    div-float/2addr v9, v8

    .line 279
    shr-int/lit8 v10, v4, 0x8

    .line 280
    .line 281
    and-int/lit16 v10, v10, 0xff

    .line 282
    .line 283
    int-to-float v10, v10

    .line 284
    div-float/2addr v10, v8

    .line 285
    and-int/lit16 v4, v4, 0xff

    .line 286
    .line 287
    int-to-float v4, v4

    .line 288
    div-float/2addr v4, v8

    .line 289
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    shr-int/lit8 v11, v2, 0x18

    .line 294
    .line 295
    and-int/lit16 v11, v11, 0xff

    .line 296
    .line 297
    int-to-float v11, v11

    .line 298
    div-float/2addr v11, v8

    .line 299
    shr-int/lit8 v12, v2, 0x10

    .line 300
    .line 301
    and-int/lit16 v12, v12, 0xff

    .line 302
    .line 303
    int-to-float v12, v12

    .line 304
    div-float/2addr v12, v8

    .line 305
    shr-int/lit8 v13, v2, 0x8

    .line 306
    .line 307
    and-int/lit16 v13, v13, 0xff

    .line 308
    .line 309
    int-to-float v13, v13

    .line 310
    div-float/2addr v13, v8

    .line 311
    and-int/lit16 v2, v2, 0xff

    .line 312
    .line 313
    int-to-float v2, v2

    .line 314
    div-float/2addr v2, v8

    .line 315
    float-to-double v14, v9

    .line 316
    const/high16 p1, 0x437f0000    # 255.0f

    .line 317
    .line 318
    const-wide v8, 0x400199999999999aL    # 2.2

    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    invoke-static {v14, v15, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 324
    .line 325
    .line 326
    move-result-wide v14

    .line 327
    double-to-float v14, v14

    .line 328
    move/from16 p2, v4

    .line 329
    .line 330
    const/4 v15, 0x0

    .line 331
    float-to-double v3, v10

    .line 332
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 333
    .line 334
    .line 335
    move-result-wide v3

    .line 336
    double-to-float v3, v3

    .line 337
    move/from16 v4, p2

    .line 338
    .line 339
    move-object v10, v1

    .line 340
    float-to-double v0, v4

    .line 341
    invoke-static {v0, v1, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 342
    .line 343
    .line 344
    move-result-wide v0

    .line 345
    double-to-float v0, v0

    .line 346
    move v4, v0

    .line 347
    float-to-double v0, v12

    .line 348
    invoke-static {v0, v1, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 349
    .line 350
    .line 351
    move-result-wide v0

    .line 352
    double-to-float v0, v0

    .line 353
    float-to-double v12, v13

    .line 354
    invoke-static {v12, v13, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 355
    .line 356
    .line 357
    move-result-wide v12

    .line 358
    double-to-float v1, v12

    .line 359
    float-to-double v12, v2

    .line 360
    invoke-static {v12, v13, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 361
    .line 362
    .line 363
    move-result-wide v8

    .line 364
    double-to-float v2, v8

    .line 365
    invoke-static {v11, v7, v5, v7}, Lׅ/hw1;->X(FFFF)F

    .line 366
    .line 367
    .line 368
    move-result v7

    .line 369
    invoke-static {v0, v14, v5, v14}, Lׅ/hw1;->X(FFFF)F

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    invoke-static {v1, v3, v5, v3}, Lׅ/hw1;->X(FFFF)F

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    invoke-static {v2, v4, v5, v4}, Lׅ/hw1;->X(FFFF)F

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    mul-float v7, v7, p1

    .line 382
    .line 383
    float-to-double v3, v0

    .line 384
    const-wide v8, 0x3fdd1745d1745d17L    # 0.45454545454545453

    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 390
    .line 391
    .line 392
    move-result-wide v3

    .line 393
    double-to-float v0, v3

    .line 394
    mul-float v0, v0, p1

    .line 395
    .line 396
    float-to-double v3, v1

    .line 397
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 398
    .line 399
    .line 400
    move-result-wide v3

    .line 401
    double-to-float v1, v3

    .line 402
    mul-float v1, v1, p1

    .line 403
    .line 404
    float-to-double v2, v2

    .line 405
    invoke-static {v2, v3, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 406
    .line 407
    .line 408
    move-result-wide v2

    .line 409
    double-to-float v2, v2

    .line 410
    mul-float v2, v2, p1

    .line 411
    .line 412
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    shl-int/lit8 v3, v3, 0x18

    .line 417
    .line 418
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    shl-int/lit8 v0, v0, 0x10

    .line 423
    .line 424
    or-int/2addr v0, v3

    .line 425
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    shl-int/lit8 v1, v1, 0x8

    .line 430
    .line 431
    or-int/2addr v0, v1

    .line 432
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 433
    .line 434
    .line 435
    move-result v1

    .line 436
    or-int/2addr v0, v1

    .line 437
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    aput v0, v6, v15

    .line 446
    .line 447
    goto :goto_2

    .line 448
    :cond_2
    move-object v10, v1

    .line 449
    const/4 v15, 0x0

    .line 450
    add-int/lit8 v4, v4, 0x1

    .line 451
    .line 452
    move-object/from16 v0, p0

    .line 453
    .line 454
    move-object v1, v10

    .line 455
    const/4 v3, 0x0

    .line 456
    goto/16 :goto_1

    .line 457
    .line 458
    :cond_3
    move-object v10, v1

    .line 459
    :goto_2
    iget-object v0, v10, Lׅ/af0;->В:Lׅ/bf0;

    .line 460
    .line 461
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 462
    .line 463
    .line 464
    return-void

    .line 465
    :pswitch_4
    move-object/from16 v0, p1

    .line 466
    .line 467
    check-cast v0, Landroid/view/View;

    .line 468
    .line 469
    move-object/from16 v1, p2

    .line 470
    .line 471
    check-cast v1, Landroid/graphics/PointF;

    .line 472
    .line 473
    iget v2, v1, Landroid/graphics/PointF;->x:F

    .line 474
    .line 475
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 480
    .line 481
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 486
    .line 487
    .line 488
    move-result v3

    .line 489
    add-int/2addr v3, v2

    .line 490
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    add-int/2addr v4, v1

    .line 495
    invoke-static {v0, v2, v1, v3, v4}, Lׅ/h82;->В(Landroid/view/View;IIII)V

    .line 496
    .line 497
    .line 498
    return-void

    .line 499
    :pswitch_5
    move-object/from16 v0, p1

    .line 500
    .line 501
    check-cast v0, Landroid/view/View;

    .line 502
    .line 503
    move-object/from16 v1, p2

    .line 504
    .line 505
    check-cast v1, Landroid/graphics/PointF;

    .line 506
    .line 507
    iget v2, v1, Landroid/graphics/PointF;->x:F

    .line 508
    .line 509
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 510
    .line 511
    .line 512
    move-result v2

    .line 513
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 514
    .line 515
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 524
    .line 525
    .line 526
    move-result v4

    .line 527
    invoke-static {v0, v2, v1, v3, v4}, Lׅ/h82;->В(Landroid/view/View;IIII)V

    .line 528
    .line 529
    .line 530
    return-void

    .line 531
    :pswitch_6
    move-object/from16 v0, p1

    .line 532
    .line 533
    check-cast v0, Landroid/view/View;

    .line 534
    .line 535
    move-object/from16 v1, p2

    .line 536
    .line 537
    check-cast v1, Landroid/graphics/PointF;

    .line 538
    .line 539
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 540
    .line 541
    .line 542
    move-result v2

    .line 543
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 544
    .line 545
    .line 546
    move-result v3

    .line 547
    iget v4, v1, Landroid/graphics/PointF;->x:F

    .line 548
    .line 549
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 550
    .line 551
    .line 552
    move-result v4

    .line 553
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 554
    .line 555
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    invoke-static {v0, v2, v3, v4, v1}, Lׅ/h82;->В(Landroid/view/View;IIII)V

    .line 560
    .line 561
    .line 562
    return-void

    .line 563
    :pswitch_7
    const/4 v15, 0x0

    .line 564
    move-object/from16 v0, p1

    .line 565
    .line 566
    check-cast v0, Lׅ/pk;

    .line 567
    .line 568
    move-object/from16 v1, p2

    .line 569
    .line 570
    check-cast v1, Landroid/graphics/PointF;

    .line 571
    .line 572
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 573
    .line 574
    .line 575
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 576
    .line 577
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    iput v3, v0, Lׅ/pk;->А:I

    .line 582
    .line 583
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 584
    .line 585
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 586
    .line 587
    .line 588
    move-result v1

    .line 589
    iput v1, v0, Lׅ/pk;->A:I

    .line 590
    .line 591
    iget v3, v0, Lׅ/pk;->X:I

    .line 592
    .line 593
    add-int/2addr v3, v2

    .line 594
    iput v3, v0, Lׅ/pk;->X:I

    .line 595
    .line 596
    iget v2, v0, Lׅ/pk;->Х:I

    .line 597
    .line 598
    if-ne v2, v3, :cond_4

    .line 599
    .line 600
    iget-object v2, v0, Lׅ/pk;->х:Landroid/view/View;

    .line 601
    .line 602
    iget v3, v0, Lׅ/pk;->В:I

    .line 603
    .line 604
    iget v4, v0, Lׅ/pk;->B:I

    .line 605
    .line 606
    iget v5, v0, Lׅ/pk;->А:I

    .line 607
    .line 608
    invoke-static {v2, v3, v4, v5, v1}, Lׅ/h82;->В(Landroid/view/View;IIII)V

    .line 609
    .line 610
    .line 611
    iput v15, v0, Lׅ/pk;->Х:I

    .line 612
    .line 613
    iput v15, v0, Lׅ/pk;->X:I

    .line 614
    .line 615
    :cond_4
    return-void

    .line 616
    :pswitch_8
    move-object/from16 v0, p1

    .line 617
    .line 618
    check-cast v0, Lׅ/pk;

    .line 619
    .line 620
    move-object/from16 v1, p2

    .line 621
    .line 622
    check-cast v1, Landroid/graphics/PointF;

    .line 623
    .line 624
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 625
    .line 626
    .line 627
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 628
    .line 629
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    iput v3, v0, Lׅ/pk;->В:I

    .line 634
    .line 635
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 636
    .line 637
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    iput v1, v0, Lׅ/pk;->B:I

    .line 642
    .line 643
    iget v3, v0, Lׅ/pk;->Х:I

    .line 644
    .line 645
    add-int/2addr v3, v2

    .line 646
    iput v3, v0, Lׅ/pk;->Х:I

    .line 647
    .line 648
    iget v2, v0, Lׅ/pk;->X:I

    .line 649
    .line 650
    if-ne v3, v2, :cond_5

    .line 651
    .line 652
    iget-object v2, v0, Lׅ/pk;->х:Landroid/view/View;

    .line 653
    .line 654
    iget v3, v0, Lׅ/pk;->В:I

    .line 655
    .line 656
    iget v4, v0, Lׅ/pk;->А:I

    .line 657
    .line 658
    iget v5, v0, Lׅ/pk;->A:I

    .line 659
    .line 660
    invoke-static {v2, v3, v1, v4, v5}, Lׅ/h82;->В(Landroid/view/View;IIII)V

    .line 661
    .line 662
    .line 663
    const/4 v15, 0x0

    .line 664
    iput v15, v0, Lׅ/pk;->Х:I

    .line 665
    .line 666
    iput v15, v0, Lׅ/pk;->X:I

    .line 667
    .line 668
    :cond_5
    return-void

    .line 669
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
