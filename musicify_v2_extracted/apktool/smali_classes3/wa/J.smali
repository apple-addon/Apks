.class public final Lwa/J;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LQ7/c;

.field public static final b:LZ2/I0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LQ7/c;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LQ7/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lwa/J;->a:LQ7/c;

    .line 8
    .line 9
    new-instance v0, LZ2/I0;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v1, v2}, LZ2/I0;-><init>(IB)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lwa/J;->b:LZ2/I0;

    .line 17
    .line 18
    return-void
.end method

.method public static final a(IILU/L;Lz0/n;)V
    .locals 22

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v11, p2

    .line 6
    .line 7
    const v2, 0x6c3fc7f8

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p3

    .line 11
    .line 12
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v12

    .line 16
    invoke-virtual {v12, v0}, Lz0/q;->e(I)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x4

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    move v2, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x2

    .line 26
    :goto_0
    or-int/2addr v2, v1

    .line 27
    invoke-virtual {v12, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/16 v6, 0x20

    .line 32
    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    move v5, v6

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v5, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v2, v5

    .line 40
    and-int/lit8 v5, v2, 0x13

    .line 41
    .line 42
    const/16 v7, 0x12

    .line 43
    .line 44
    if-ne v5, v7, :cond_3

    .line 45
    .line 46
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_3
    :goto_2
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 59
    .line 60
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, Landroid/content/res/Configuration;

    .line 65
    .line 66
    iget v7, v7, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 67
    .line 68
    int-to-float v7, v7

    .line 69
    invoke-static {v7, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Landroid/content/res/Configuration;

    .line 78
    .line 79
    iget v5, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 80
    .line 81
    int-to-float v5, v5

    .line 82
    invoke-static {v5, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    int-to-float v7, v7

    .line 87
    const/high16 v8, 0x40000000    # 2.0f

    .line 88
    .line 89
    div-float v8, v7, v8

    .line 90
    .line 91
    int-to-float v5, v5

    .line 92
    const/high16 v9, 0x40400000    # 3.0f

    .line 93
    .line 94
    div-float/2addr v5, v9

    .line 95
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    int-to-long v8, v8

    .line 100
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    int-to-long v13, v10

    .line 105
    shl-long/2addr v8, v6

    .line 106
    const-wide v15, 0xffffffffL

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    and-long/2addr v13, v15

    .line 112
    or-long/2addr v8, v13

    .line 113
    const/high16 v10, 0x3fc00000    # 1.5f

    .line 114
    .line 115
    div-float/2addr v7, v10

    .line 116
    sget v10, Lwa/F0;->f:F

    .line 117
    .line 118
    invoke-static {v10, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    int-to-float v10, v10

    .line 123
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    int-to-long v13, v7

    .line 128
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    move/from16 p3, v6

    .line 133
    .line 134
    int-to-long v6, v7

    .line 135
    shl-long v13, v13, p3

    .line 136
    .line 137
    and-long/2addr v6, v15

    .line 138
    or-long/2addr v6, v13

    .line 139
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    int-to-long v13, v10

    .line 144
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    int-to-long v4, v5

    .line 149
    shl-long v13, v13, p3

    .line 150
    .line 151
    and-long/2addr v4, v15

    .line 152
    or-long/2addr v4, v13

    .line 153
    and-int/lit8 v13, v2, 0xe

    .line 154
    .line 155
    invoke-static {v12, v0}, Lwa/P0;->a(Lz0/n;I)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v14

    .line 159
    move-object v15, v14

    .line 160
    check-cast v15, Ljava/util/Collection;

    .line 161
    .line 162
    if-eqz v15, :cond_e

    .line 163
    .line 164
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 165
    .line 166
    .line 167
    move-result v15

    .line 168
    if-eqz v15, :cond_4

    .line 169
    .line 170
    goto/16 :goto_7

    .line 171
    .line 172
    :cond_4
    const v15, 0x4ceb4aaf    # 1.2336063E8f

    .line 173
    .line 174
    .line 175
    invoke-virtual {v12, v15}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    const/4 v10, 0x1

    .line 179
    if-ne v13, v3, :cond_5

    .line 180
    .line 181
    move/from16 v16, v10

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_5
    const/16 v16, 0x0

    .line 185
    .line 186
    :goto_3
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 191
    .line 192
    if-nez v16, :cond_6

    .line 193
    .line 194
    if-ne v3, v15, :cond_7

    .line 195
    .line 196
    :cond_6
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    check-cast v3, LV0/y;

    .line 201
    .line 202
    iget-wide v10, v3, LV0/y;->a:J

    .line 203
    .line 204
    invoke-static {v10, v11, v8, v9}, Lwa/L;->a(JJ)Landroid/graphics/Bitmap;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-virtual {v12, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_7
    check-cast v3, Lz0/t0;

    .line 216
    .line 217
    const/4 v10, 0x0

    .line 218
    invoke-virtual {v12, v10}, Lz0/q;->Y(Z)V

    .line 219
    .line 220
    .line 221
    const v10, 0x4ceb6c2e

    .line 222
    .line 223
    .line 224
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 225
    .line 226
    .line 227
    const/4 v10, 0x4

    .line 228
    if-ne v13, v10, :cond_8

    .line 229
    .line 230
    const/4 v10, 0x1

    .line 231
    goto :goto_4

    .line 232
    :cond_8
    const/4 v10, 0x0

    .line 233
    :goto_4
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v11

    .line 237
    if-nez v10, :cond_9

    .line 238
    .line 239
    if-ne v11, v15, :cond_a

    .line 240
    .line 241
    :cond_9
    const/4 v10, 0x0

    .line 242
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v11

    .line 246
    check-cast v11, LV0/y;

    .line 247
    .line 248
    iget-wide v10, v11, LV0/y;->a:J

    .line 249
    .line 250
    invoke-static {v10, v11, v6, v7}, Lwa/L;->a(JJ)Landroid/graphics/Bitmap;

    .line 251
    .line 252
    .line 253
    move-result-object v10

    .line 254
    invoke-static {v10}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    :cond_a
    check-cast v11, Lz0/t0;

    .line 262
    .line 263
    const/4 v10, 0x0

    .line 264
    invoke-virtual {v12, v10}, Lz0/q;->Y(Z)V

    .line 265
    .line 266
    .line 267
    const v10, 0x4ceb8d6d    # 1.2349732E8f

    .line 268
    .line 269
    .line 270
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 271
    .line 272
    .line 273
    const/4 v10, 0x4

    .line 274
    if-ne v13, v10, :cond_b

    .line 275
    .line 276
    const/4 v10, 0x1

    .line 277
    goto :goto_5

    .line 278
    :cond_b
    const/4 v10, 0x0

    .line 279
    :goto_5
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v13

    .line 283
    if-nez v10, :cond_c

    .line 284
    .line 285
    if-ne v13, v15, :cond_d

    .line 286
    .line 287
    :cond_c
    const/4 v10, 0x2

    .line 288
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v10

    .line 292
    check-cast v10, LV0/y;

    .line 293
    .line 294
    iget-wide v13, v10, LV0/y;->a:J

    .line 295
    .line 296
    invoke-static {v13, v14, v4, v5}, Lwa/L;->a(JJ)Landroid/graphics/Bitmap;

    .line 297
    .line 298
    .line 299
    move-result-object v10

    .line 300
    invoke-static {v10}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 301
    .line 302
    .line 303
    move-result-object v13

    .line 304
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    :cond_d
    check-cast v13, Lz0/t0;

    .line 308
    .line 309
    const/4 v10, 0x0

    .line 310
    invoke-virtual {v12, v10}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    check-cast v3, Landroid/graphics/Bitmap;

    .line 318
    .line 319
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v10

    .line 323
    check-cast v10, Landroid/graphics/Bitmap;

    .line 324
    .line 325
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v11

    .line 329
    check-cast v11, Landroid/graphics/Bitmap;

    .line 330
    .line 331
    shl-int/lit8 v2, v2, 0xf

    .line 332
    .line 333
    const/high16 v13, 0x380000

    .line 334
    .line 335
    and-int/2addr v13, v2

    .line 336
    move-object v2, v3

    .line 337
    move-object v3, v10

    .line 338
    move-object/from16 v17, v11

    .line 339
    .line 340
    move-object/from16 v11, p2

    .line 341
    .line 342
    move-wide/from16 v18, v4

    .line 343
    .line 344
    move-object/from16 v4, v17

    .line 345
    .line 346
    move-wide/from16 v20, v8

    .line 347
    .line 348
    move-wide/from16 v9, v18

    .line 349
    .line 350
    move-wide v7, v6

    .line 351
    move-wide/from16 v5, v20

    .line 352
    .line 353
    invoke-static/range {v2 .. v13}, Lwa/J;->b(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;JJJLU/L;Lz0/n;I)V

    .line 354
    .line 355
    .line 356
    :goto_6
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    if-eqz v2, :cond_f

    .line 361
    .line 362
    new-instance v3, Lwa/G;

    .line 363
    .line 364
    invoke-direct {v3, v0, v11, v1}, Lwa/G;-><init>(ILU/L;I)V

    .line 365
    .line 366
    .line 367
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 368
    .line 369
    return-void

    .line 370
    :cond_e
    :goto_7
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    if-eqz v2, :cond_f

    .line 375
    .line 376
    new-instance v3, Lwa/F;

    .line 377
    .line 378
    invoke-direct {v3, v0, v11, v1}, Lwa/F;-><init>(ILU/L;I)V

    .line 379
    .line 380
    .line 381
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 382
    .line 383
    :cond_f
    return-void
.end method

.method public static final b(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;JJJLU/L;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-wide/from16 v4, p3

    .line 8
    .line 9
    move-wide/from16 v6, p5

    .line 10
    .line 11
    move-wide/from16 v8, p7

    .line 12
    .line 13
    move-object/from16 v10, p9

    .line 14
    .line 15
    move/from16 v11, p11

    .line 16
    .line 17
    const v0, -0x4d4f5407

    .line 18
    .line 19
    .line 20
    move-object/from16 v12, p10

    .line 21
    .line 22
    invoke-interface {v12, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    and-int/lit8 v12, v11, 0x6

    .line 27
    .line 28
    if-nez v12, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    if-eqz v12, :cond_0

    .line 35
    .line 36
    const/4 v12, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v12, 0x2

    .line 39
    :goto_0
    or-int/2addr v12, v11

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v12, v11

    .line 42
    :goto_1
    and-int/lit8 v13, v11, 0x30

    .line 43
    .line 44
    const/16 v19, 0x20

    .line 45
    .line 46
    if-nez v13, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v13

    .line 52
    if-eqz v13, :cond_2

    .line 53
    .line 54
    move/from16 v13, v19

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v13, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v12, v13

    .line 60
    :cond_3
    and-int/lit16 v13, v11, 0x180

    .line 61
    .line 62
    if-nez v13, :cond_5

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v13

    .line 68
    if-eqz v13, :cond_4

    .line 69
    .line 70
    const/16 v13, 0x100

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/16 v13, 0x80

    .line 74
    .line 75
    :goto_3
    or-int/2addr v12, v13

    .line 76
    :cond_5
    and-int/lit16 v13, v11, 0xc00

    .line 77
    .line 78
    if-nez v13, :cond_7

    .line 79
    .line 80
    invoke-virtual {v0, v4, v5}, Lz0/q;->f(J)Z

    .line 81
    .line 82
    .line 83
    move-result v13

    .line 84
    if-eqz v13, :cond_6

    .line 85
    .line 86
    const/16 v13, 0x800

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_6
    const/16 v13, 0x400

    .line 90
    .line 91
    :goto_4
    or-int/2addr v12, v13

    .line 92
    :cond_7
    and-int/lit16 v13, v11, 0x6000

    .line 93
    .line 94
    if-nez v13, :cond_9

    .line 95
    .line 96
    invoke-virtual {v0, v6, v7}, Lz0/q;->f(J)Z

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    if-eqz v13, :cond_8

    .line 101
    .line 102
    const/16 v13, 0x4000

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_8
    const/16 v13, 0x2000

    .line 106
    .line 107
    :goto_5
    or-int/2addr v12, v13

    .line 108
    :cond_9
    const/high16 v13, 0x30000

    .line 109
    .line 110
    and-int/2addr v13, v11

    .line 111
    if-nez v13, :cond_b

    .line 112
    .line 113
    invoke-virtual {v0, v8, v9}, Lz0/q;->f(J)Z

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    if-eqz v13, :cond_a

    .line 118
    .line 119
    const/high16 v13, 0x20000

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_a
    const/high16 v13, 0x10000

    .line 123
    .line 124
    :goto_6
    or-int/2addr v12, v13

    .line 125
    :cond_b
    const/high16 v13, 0x180000

    .line 126
    .line 127
    and-int/2addr v13, v11

    .line 128
    if-nez v13, :cond_d

    .line 129
    .line 130
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    if-eqz v13, :cond_c

    .line 135
    .line 136
    const/high16 v13, 0x100000

    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_c
    const/high16 v13, 0x80000

    .line 140
    .line 141
    :goto_7
    or-int/2addr v12, v13

    .line 142
    :cond_d
    const v13, 0x92493

    .line 143
    .line 144
    .line 145
    and-int/2addr v13, v12

    .line 146
    const v15, 0x92492

    .line 147
    .line 148
    .line 149
    if-ne v13, v15, :cond_f

    .line 150
    .line 151
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    if-nez v13, :cond_e

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_e
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    move-object v9, v0

    .line 162
    goto/16 :goto_10

    .line 163
    .line 164
    :cond_f
    :goto_8
    sget v13, Lwa/F0;->i:F

    .line 165
    .line 166
    invoke-static {v13, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    const v15, 0x727e924d

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v15}, Lz0/q;->P(I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v15

    .line 180
    move/from16 p10, v13

    .line 181
    .line 182
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 183
    .line 184
    const/4 v14, 0x0

    .line 185
    if-ne v15, v13, :cond_10

    .line 186
    .line 187
    invoke-static {v14}, LI/e;->a(F)LI/c;

    .line 188
    .line 189
    .line 190
    move-result-object v15

    .line 191
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_10
    check-cast v15, LI/c;

    .line 195
    .line 196
    const/4 v14, 0x0

    .line 197
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 198
    .line 199
    .line 200
    sget-object v14, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    const v4, 0x727e9a36

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    move/from16 v20, v4

    .line 217
    .line 218
    const/4 v4, 0x0

    .line 219
    if-nez v20, :cond_11

    .line 220
    .line 221
    if-ne v5, v13, :cond_12

    .line 222
    .line 223
    :cond_11
    new-instance v5, Lwa/J$a;

    .line 224
    .line 225
    invoke-direct {v5, v15, v4}, Lwa/J$a;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    :cond_12
    check-cast v5, Loi/p;

    .line 232
    .line 233
    const/4 v4, 0x0

    .line 234
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 235
    .line 236
    .line 237
    invoke-static {v14, v5, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 238
    .line 239
    .line 240
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 241
    .line 242
    invoke-virtual {v0, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    check-cast v4, Landroid/content/res/Configuration;

    .line 247
    .line 248
    iget v4, v4, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 249
    .line 250
    int-to-float v4, v4

    .line 251
    invoke-static {v4, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    int-to-float v4, v4

    .line 256
    const v5, 0x727ed66e

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    if-ne v5, v13, :cond_13

    .line 267
    .line 268
    new-instance v5, Lz0/z0;

    .line 269
    .line 270
    invoke-direct {v5, v4}, Lz0/z0;-><init>(F)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    :cond_13
    check-cast v5, Lz0/q0;

    .line 277
    .line 278
    const/4 v14, 0x0

    .line 279
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 280
    .line 281
    .line 282
    const v14, 0x727ee689

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v14}, Lz0/q;->P(I)V

    .line 286
    .line 287
    .line 288
    const/high16 v14, 0x380000

    .line 289
    .line 290
    and-int/2addr v12, v14

    .line 291
    const/high16 v14, 0x100000

    .line 292
    .line 293
    if-ne v12, v14, :cond_14

    .line 294
    .line 295
    const/4 v12, 0x1

    .line 296
    goto :goto_9

    .line 297
    :cond_14
    const/4 v12, 0x0

    .line 298
    :goto_9
    invoke-virtual {v0, v4}, Lz0/q;->d(F)Z

    .line 299
    .line 300
    .line 301
    move-result v14

    .line 302
    or-int/2addr v12, v14

    .line 303
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v14

    .line 307
    if-nez v12, :cond_16

    .line 308
    .line 309
    if-ne v14, v13, :cond_15

    .line 310
    .line 311
    goto :goto_a

    .line 312
    :cond_15
    const/4 v12, 0x0

    .line 313
    goto :goto_b

    .line 314
    :cond_16
    :goto_a
    new-instance v14, Lwa/J$b;

    .line 315
    .line 316
    const/4 v12, 0x0

    .line 317
    invoke-direct {v14, v10, v4, v5, v12}, Lwa/J$b;-><init>(LU/L;FLz0/q0;Lkotlin/coroutines/Continuation;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    :goto_b
    check-cast v14, Loi/p;

    .line 324
    .line 325
    const/4 v4, 0x0

    .line 326
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 327
    .line 328
    .line 329
    invoke-static {v10, v14, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 330
    .line 331
    .line 332
    sget v4, Lwa/F0;->h:F

    .line 333
    .line 334
    invoke-static {v4, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 335
    .line 336
    .line 337
    move-result v4

    .line 338
    int-to-float v4, v4

    .line 339
    const v14, 0x727f6496

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v14}, Lz0/q;->P(I)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v14

    .line 349
    if-ne v14, v13, :cond_18

    .line 350
    .line 351
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 352
    .line 353
    const/16 v12, 0x1f

    .line 354
    .line 355
    if-lt v14, v12, :cond_17

    .line 356
    .line 357
    sget-object v12, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 358
    .line 359
    invoke-static {v4, v4}, LJ3/S;->a(FF)Landroid/graphics/RenderEffect;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    const-string v12, "createBlurEffect(...)"

    .line 364
    .line 365
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    new-instance v12, LV0/n;

    .line 369
    .line 370
    invoke-direct {v12, v4}, LV0/n;-><init>(Landroid/graphics/RenderEffect;)V

    .line 371
    .line 372
    .line 373
    move-object v4, v12

    .line 374
    goto :goto_c

    .line 375
    :cond_17
    const/4 v4, 0x0

    .line 376
    :goto_c
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 377
    .line 378
    .line 379
    move-result-object v14

    .line 380
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    :cond_18
    check-cast v14, Lz0/t0;

    .line 384
    .line 385
    const/4 v4, 0x0

    .line 386
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 387
    .line 388
    .line 389
    sget-object v4, LRb/n;->b:Lz0/E1;

    .line 390
    .line 391
    invoke-virtual {v0, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    check-cast v4, Lmh/w;

    .line 396
    .line 397
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 398
    .line 399
    const/high16 v6, 0x3f800000    # 1.0f

    .line 400
    .line 401
    invoke-static {v12, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 402
    .line 403
    .line 404
    move-result-object v6

    .line 405
    if-eqz v4, :cond_19

    .line 406
    .line 407
    const/4 v7, 0x6

    .line 408
    const/4 v8, 0x0

    .line 409
    invoke-static {v6, v4, v8, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    :cond_19
    const v4, 0x727fbdb6

    .line 414
    .line 415
    .line 416
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    if-ne v4, v13, :cond_1a

    .line 424
    .line 425
    new-instance v4, LY9/b;

    .line 426
    .line 427
    const/4 v7, 0x2

    .line 428
    invoke-direct {v4, v14, v7, v5}, LY9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :cond_1a
    check-cast v4, Loi/l;

    .line 435
    .line 436
    const/4 v14, 0x0

    .line 437
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 438
    .line 439
    .line 440
    invoke-static {v6, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 445
    .line 446
    invoke-static {v5, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    iget-wide v6, v0, Lz0/q;->T:J

    .line 451
    .line 452
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 453
    .line 454
    .line 455
    move-result v6

    .line 456
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 457
    .line 458
    .line 459
    move-result-object v7

    .line 460
    invoke-static {v4, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 465
    .line 466
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 467
    .line 468
    .line 469
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 470
    .line 471
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 472
    .line 473
    .line 474
    iget-boolean v9, v0, Lz0/q;->S:Z

    .line 475
    .line 476
    if-eqz v9, :cond_1b

    .line 477
    .line 478
    invoke-virtual {v0, v8}, Lz0/q;->H(Loi/a;)V

    .line 479
    .line 480
    .line 481
    goto :goto_d

    .line 482
    :cond_1b
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 483
    .line 484
    .line 485
    :goto_d
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 486
    .line 487
    invoke-static {v5, v8, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 488
    .line 489
    .line 490
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 491
    .line 492
    invoke-static {v7, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 493
    .line 494
    .line 495
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 496
    .line 497
    .line 498
    move-result-object v5

    .line 499
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 500
    .line 501
    invoke-static {v0, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 502
    .line 503
    .line 504
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 505
    .line 506
    invoke-static {v0, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 507
    .line 508
    .line 509
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 510
    .line 511
    invoke-static {v4, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 512
    .line 513
    .line 514
    sget-object v4, LS/q;->a:LS/q;

    .line 515
    .line 516
    const v5, 0x446429b

    .line 517
    .line 518
    .line 519
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 520
    .line 521
    .line 522
    sget-object v5, LO0/c$a;->g:LO0/e;

    .line 523
    .line 524
    const/high16 v8, 0x40000000    # 2.0f

    .line 525
    .line 526
    if-eqz v1, :cond_1f

    .line 527
    .line 528
    sget-object v9, Lwa/J;->b:LZ2/I0;

    .line 529
    .line 530
    invoke-virtual {v15}, LI/c;->d()Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v14

    .line 534
    const-wide v21, 0xffffffffL

    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    invoke-static/range {p10 .. p10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 540
    .line 541
    .line 542
    move-result-object v6

    .line 543
    invoke-virtual {v9, v14, v6}, LZ2/I0;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    check-cast v6, Ljava/lang/Number;

    .line 548
    .line 549
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 550
    .line 551
    .line 552
    move-result v6

    .line 553
    sget-object v7, Lwa/J;->a:LQ7/c;

    .line 554
    .line 555
    invoke-virtual {v15}, LI/c;->d()Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v9

    .line 559
    invoke-static/range {p10 .. p10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 560
    .line 561
    .line 562
    move-result-object v14

    .line 563
    invoke-virtual {v7, v9, v14}, LQ7/c;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v7

    .line 567
    check-cast v7, Ljava/lang/Number;

    .line 568
    .line 569
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 570
    .line 571
    .line 572
    move-result v7

    .line 573
    and-long v14, p3, v21

    .line 574
    .line 575
    long-to-int v9, v14

    .line 576
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 577
    .line 578
    .line 579
    move-result v9

    .line 580
    div-float/2addr v9, v8

    .line 581
    float-to-int v9, v9

    .line 582
    sget-object v14, LRb/n;->c:Lz0/E1;

    .line 583
    .line 584
    invoke-virtual {v0, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v14

    .line 588
    check-cast v14, Lbc/l;

    .line 589
    .line 590
    iget-boolean v14, v14, Lbc/l;->d:Z

    .line 591
    .line 592
    if-eqz v14, :cond_1c

    .line 593
    .line 594
    const/high16 v14, 0x41200000    # 10.0f

    .line 595
    .line 596
    goto :goto_e

    .line 597
    :cond_1c
    const/high16 v14, -0x3ee00000    # -10.0f

    .line 598
    .line 599
    :goto_e
    invoke-virtual {v4, v12, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 600
    .line 601
    .line 602
    move-result-object v15

    .line 603
    invoke-static {v15, v14}, Lla/f0;->G(LO0/i;F)LO0/i;

    .line 604
    .line 605
    .line 606
    move-result-object v14

    .line 607
    const v15, 0x4469615

    .line 608
    .line 609
    .line 610
    invoke-virtual {v0, v15}, Lz0/q;->P(I)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v0, v6}, Lz0/q;->e(I)Z

    .line 614
    .line 615
    .line 616
    move-result v15

    .line 617
    invoke-virtual {v0, v9}, Lz0/q;->e(I)Z

    .line 618
    .line 619
    .line 620
    move-result v16

    .line 621
    or-int v15, v15, v16

    .line 622
    .line 623
    invoke-virtual {v0, v7}, Lz0/q;->e(I)Z

    .line 624
    .line 625
    .line 626
    move-result v16

    .line 627
    or-int v15, v15, v16

    .line 628
    .line 629
    move/from16 p10, v8

    .line 630
    .line 631
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v8

    .line 635
    if-nez v15, :cond_1d

    .line 636
    .line 637
    if-ne v8, v13, :cond_1e

    .line 638
    .line 639
    :cond_1d
    new-instance v8, Lwa/z;

    .line 640
    .line 641
    invoke-direct {v8, v6, v9, v7}, Lwa/z;-><init>(III)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    :cond_1e
    check-cast v8, Loi/l;

    .line 648
    .line 649
    const/4 v6, 0x0

    .line 650
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 651
    .line 652
    .line 653
    invoke-static {v14, v8}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 654
    .line 655
    .line 656
    move-result-object v14

    .line 657
    move-object v7, v12

    .line 658
    new-instance v12, LV0/g;

    .line 659
    .line 660
    invoke-direct {v12, v1}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 661
    .line 662
    .line 663
    move-object v8, v13

    .line 664
    const/4 v13, 0x0

    .line 665
    const/4 v15, 0x0

    .line 666
    const/16 v17, 0x30

    .line 667
    .line 668
    const/16 v18, 0xf8

    .line 669
    .line 670
    move-object/from16 v16, v0

    .line 671
    .line 672
    const/4 v0, 0x1

    .line 673
    invoke-static/range {v12 .. v18}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 674
    .line 675
    .line 676
    move-object/from16 v9, v16

    .line 677
    .line 678
    goto :goto_f

    .line 679
    :cond_1f
    move-object v9, v0

    .line 680
    move/from16 p10, v8

    .line 681
    .line 682
    move-object v7, v12

    .line 683
    move-object v8, v13

    .line 684
    const/4 v0, 0x1

    .line 685
    const/4 v6, 0x0

    .line 686
    const-wide v21, 0xffffffffL

    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    :goto_f
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 692
    .line 693
    .line 694
    const v12, 0x446c3ad

    .line 695
    .line 696
    .line 697
    invoke-virtual {v9, v12}, Lz0/q;->P(I)V

    .line 698
    .line 699
    .line 700
    if-eqz v2, :cond_22

    .line 701
    .line 702
    sget v12, Lwa/F0;->g:F

    .line 703
    .line 704
    invoke-static {v12, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 705
    .line 706
    .line 707
    move-result v12

    .line 708
    and-long v13, p5, v21

    .line 709
    .line 710
    long-to-int v13, v13

    .line 711
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 712
    .line 713
    .line 714
    move-result v13

    .line 715
    div-float v13, v13, p10

    .line 716
    .line 717
    float-to-int v13, v13

    .line 718
    sget-object v14, LO0/c$a;->i:LO0/e;

    .line 719
    .line 720
    invoke-virtual {v4, v7, v14}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 721
    .line 722
    .line 723
    move-result-object v14

    .line 724
    const v15, 0x446ee1b

    .line 725
    .line 726
    .line 727
    invoke-virtual {v9, v15}, Lz0/q;->P(I)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v9, v12}, Lz0/q;->e(I)Z

    .line 731
    .line 732
    .line 733
    move-result v15

    .line 734
    invoke-virtual {v9, v13}, Lz0/q;->e(I)Z

    .line 735
    .line 736
    .line 737
    move-result v16

    .line 738
    or-int v15, v15, v16

    .line 739
    .line 740
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    if-nez v15, :cond_20

    .line 745
    .line 746
    if-ne v0, v8, :cond_21

    .line 747
    .line 748
    :cond_20
    new-instance v0, Lwa/A;

    .line 749
    .line 750
    invoke-direct {v0, v12, v13}, Lwa/A;-><init>(II)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v9, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 754
    .line 755
    .line 756
    :cond_21
    check-cast v0, Loi/l;

    .line 757
    .line 758
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 759
    .line 760
    .line 761
    invoke-static {v14, v0}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 762
    .line 763
    .line 764
    move-result-object v14

    .line 765
    new-instance v12, LV0/g;

    .line 766
    .line 767
    invoke-direct {v12, v2}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 768
    .line 769
    .line 770
    const/4 v13, 0x0

    .line 771
    const/4 v15, 0x0

    .line 772
    const/16 v17, 0x30

    .line 773
    .line 774
    const/16 v18, 0xf8

    .line 775
    .line 776
    move-object/from16 v16, v9

    .line 777
    .line 778
    invoke-static/range {v12 .. v18}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 779
    .line 780
    .line 781
    :cond_22
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 782
    .line 783
    .line 784
    const v0, 0x4471814

    .line 785
    .line 786
    .line 787
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 788
    .line 789
    .line 790
    if-eqz v3, :cond_25

    .line 791
    .line 792
    shr-long v12, p7, v19

    .line 793
    .line 794
    long-to-int v0, v12

    .line 795
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    div-float v0, v0, p10

    .line 800
    .line 801
    float-to-int v0, v0

    .line 802
    mul-int/lit8 v0, v0, -0x1

    .line 803
    .line 804
    invoke-virtual {v4, v7, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 805
    .line 806
    .line 807
    move-result-object v4

    .line 808
    const v5, 0x44738d3

    .line 809
    .line 810
    .line 811
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 812
    .line 813
    .line 814
    invoke-virtual {v9, v0}, Lz0/q;->e(I)Z

    .line 815
    .line 816
    .line 817
    move-result v5

    .line 818
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 819
    .line 820
    .line 821
    move-result-object v7

    .line 822
    if-nez v5, :cond_23

    .line 823
    .line 824
    if-ne v7, v8, :cond_24

    .line 825
    .line 826
    :cond_23
    new-instance v7, Lwa/B;

    .line 827
    .line 828
    invoke-direct {v7, v0}, Lwa/B;-><init>(I)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v9, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 832
    .line 833
    .line 834
    :cond_24
    check-cast v7, Loi/l;

    .line 835
    .line 836
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 837
    .line 838
    .line 839
    invoke-static {v4, v7}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 840
    .line 841
    .line 842
    move-result-object v14

    .line 843
    new-instance v12, LV0/g;

    .line 844
    .line 845
    invoke-direct {v12, v3}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 846
    .line 847
    .line 848
    const/4 v13, 0x0

    .line 849
    const/4 v15, 0x0

    .line 850
    const/16 v17, 0x30

    .line 851
    .line 852
    const/16 v18, 0xf8

    .line 853
    .line 854
    move-object/from16 v16, v9

    .line 855
    .line 856
    invoke-static/range {v12 .. v18}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 857
    .line 858
    .line 859
    :cond_25
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 860
    .line 861
    .line 862
    const/4 v0, 0x1

    .line 863
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 864
    .line 865
    .line 866
    :goto_10
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 867
    .line 868
    .line 869
    move-result-object v12

    .line 870
    if-eqz v12, :cond_26

    .line 871
    .line 872
    new-instance v0, Lwa/C;

    .line 873
    .line 874
    move-wide/from16 v4, p3

    .line 875
    .line 876
    move-wide/from16 v6, p5

    .line 877
    .line 878
    move-wide/from16 v8, p7

    .line 879
    .line 880
    invoke-direct/range {v0 .. v11}, Lwa/C;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;JJJLU/L;I)V

    .line 881
    .line 882
    .line 883
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 884
    .line 885
    :cond_26
    return-void
.end method

.method public static final c(ILoi/a;Loi/a;Lz0/n;I)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    move/from16 v8, p4

    .line 8
    .line 9
    const-string v1, "alpha"

    .line 10
    .line 11
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "translateY"

    .line 15
    .line 16
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v1, 0x6fbb1e2b

    .line 20
    .line 21
    .line 22
    move-object/from16 v2, p3

    .line 23
    .line 24
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v6, v0}, Lz0/q;->e(I)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x4

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    move v1, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x2

    .line 38
    :goto_0
    or-int/2addr v1, v8

    .line 39
    and-int/lit16 v7, v1, 0x93

    .line 40
    .line 41
    const/16 v9, 0x92

    .line 42
    .line 43
    if-ne v7, v9, :cond_2

    .line 44
    .line 45
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    if-nez v7, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_7

    .line 56
    .line 57
    :cond_2
    :goto_1
    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 58
    .line 59
    invoke-virtual {v6, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    check-cast v9, Landroid/content/res/Configuration;

    .line 64
    .line 65
    iget v9, v9, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 66
    .line 67
    int-to-float v9, v9

    .line 68
    invoke-static {v9, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    invoke-virtual {v6, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Landroid/content/res/Configuration;

    .line 77
    .line 78
    iget v7, v7, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 79
    .line 80
    int-to-float v7, v7

    .line 81
    invoke-static {v7, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    int-to-float v9, v9

    .line 86
    const/high16 v10, 0x40000000    # 2.0f

    .line 87
    .line 88
    div-float v10, v9, v10

    .line 89
    .line 90
    sget v11, Lwa/F0;->a:F

    .line 91
    .line 92
    invoke-static {v11, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    int-to-float v11, v11

    .line 97
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    int-to-long v12, v10

    .line 102
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    int-to-long v10, v10

    .line 107
    const/16 v14, 0x20

    .line 108
    .line 109
    shl-long/2addr v12, v14

    .line 110
    const-wide v15, 0xffffffffL

    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    and-long/2addr v10, v15

    .line 116
    or-long/2addr v10, v12

    .line 117
    sget v12, Lwa/F0;->d:F

    .line 118
    .line 119
    invoke-static {v12, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    int-to-float v12, v12

    .line 124
    int-to-float v7, v7

    .line 125
    const/high16 v13, 0x40200000    # 2.5f

    .line 126
    .line 127
    div-float/2addr v7, v13

    .line 128
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    .line 130
    .line 131
    move-result v12

    .line 132
    int-to-long v12, v12

    .line 133
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    move/from16 p3, v14

    .line 138
    .line 139
    move-wide/from16 v17, v15

    .line 140
    .line 141
    int-to-long v14, v7

    .line 142
    shl-long v12, v12, p3

    .line 143
    .line 144
    and-long v14, v14, v17

    .line 145
    .line 146
    or-long/2addr v12, v14

    .line 147
    const/high16 v7, 0x3fc00000    # 1.5f

    .line 148
    .line 149
    div-float/2addr v9, v7

    .line 150
    sget v7, Lwa/F0;->e:F

    .line 151
    .line 152
    invoke-static {v7, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    int-to-float v7, v7

    .line 157
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 158
    .line 159
    .line 160
    move-result v9

    .line 161
    int-to-long v14, v9

    .line 162
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    int-to-long v3, v7

    .line 167
    shl-long v14, v14, p3

    .line 168
    .line 169
    and-long v3, v3, v17

    .line 170
    .line 171
    or-long/2addr v3, v14

    .line 172
    and-int/lit8 v1, v1, 0xe

    .line 173
    .line 174
    invoke-static {v6, v0}, Lwa/P0;->a(Lz0/n;I)Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    move-object v14, v7

    .line 179
    check-cast v14, Ljava/util/Collection;

    .line 180
    .line 181
    if-eqz v14, :cond_3

    .line 182
    .line 183
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v14

    .line 187
    if-eqz v14, :cond_4

    .line 188
    .line 189
    :cond_3
    move-object/from16 v4, p1

    .line 190
    .line 191
    goto/16 :goto_8

    .line 192
    .line 193
    :cond_4
    const v14, 0x1bbcb355

    .line 194
    .line 195
    .line 196
    invoke-virtual {v6, v14}, Lz0/q;->P(I)V

    .line 197
    .line 198
    .line 199
    const/4 v15, 0x1

    .line 200
    if-ne v1, v2, :cond_5

    .line 201
    .line 202
    move/from16 v16, v15

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_5
    const/16 v16, 0x0

    .line 206
    .line 207
    :goto_2
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 212
    .line 213
    if-nez v16, :cond_6

    .line 214
    .line 215
    if-ne v9, v2, :cond_7

    .line 216
    .line 217
    :cond_6
    invoke-interface {v7, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v9

    .line 221
    check-cast v9, LV0/y;

    .line 222
    .line 223
    iget-wide v14, v9, LV0/y;->a:J

    .line 224
    .line 225
    invoke-static {v14, v15, v10, v11}, Lwa/L;->a(JJ)Landroid/graphics/Bitmap;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    invoke-static {v9}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    invoke-virtual {v6, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    :cond_7
    check-cast v9, Lz0/t0;

    .line 237
    .line 238
    const/4 v10, 0x0

    .line 239
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 240
    .line 241
    .line 242
    const v10, 0x1bbcd4d4

    .line 243
    .line 244
    .line 245
    invoke-virtual {v6, v10}, Lz0/q;->P(I)V

    .line 246
    .line 247
    .line 248
    const/4 v10, 0x4

    .line 249
    if-ne v1, v10, :cond_8

    .line 250
    .line 251
    const/4 v10, 0x1

    .line 252
    goto :goto_3

    .line 253
    :cond_8
    const/4 v10, 0x0

    .line 254
    :goto_3
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    if-nez v10, :cond_9

    .line 259
    .line 260
    if-ne v11, v2, :cond_a

    .line 261
    .line 262
    :cond_9
    const/4 v10, 0x0

    .line 263
    goto :goto_4

    .line 264
    :cond_a
    const/4 v10, 0x0

    .line 265
    goto :goto_5

    .line 266
    :goto_4
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    check-cast v11, LV0/y;

    .line 271
    .line 272
    iget-wide v14, v11, LV0/y;->a:J

    .line 273
    .line 274
    invoke-static {v14, v15, v12, v13}, Lwa/L;->a(JJ)Landroid/graphics/Bitmap;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    invoke-static {v11}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 279
    .line 280
    .line 281
    move-result-object v11

    .line 282
    invoke-virtual {v6, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    :goto_5
    check-cast v11, Lz0/t0;

    .line 286
    .line 287
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 288
    .line 289
    .line 290
    const v10, 0x1bbcf613

    .line 291
    .line 292
    .line 293
    invoke-virtual {v6, v10}, Lz0/q;->P(I)V

    .line 294
    .line 295
    .line 296
    const/4 v10, 0x4

    .line 297
    if-ne v1, v10, :cond_b

    .line 298
    .line 299
    const/4 v15, 0x1

    .line 300
    goto :goto_6

    .line 301
    :cond_b
    const/4 v15, 0x0

    .line 302
    :goto_6
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    if-nez v15, :cond_c

    .line 307
    .line 308
    if-ne v1, v2, :cond_d

    .line 309
    .line 310
    :cond_c
    const/4 v1, 0x2

    .line 311
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    check-cast v1, LV0/y;

    .line 316
    .line 317
    iget-wide v1, v1, LV0/y;->a:J

    .line 318
    .line 319
    invoke-static {v1, v2, v3, v4}, Lwa/L;->a(JJ)Landroid/graphics/Bitmap;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    :cond_d
    check-cast v1, Lz0/t0;

    .line 331
    .line 332
    const/4 v10, 0x0

    .line 333
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 334
    .line 335
    .line 336
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    check-cast v2, Landroid/graphics/Bitmap;

    .line 341
    .line 342
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    check-cast v3, Landroid/graphics/Bitmap;

    .line 347
    .line 348
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    check-cast v1, Landroid/graphics/Bitmap;

    .line 353
    .line 354
    const/16 v7, 0x6c00

    .line 355
    .line 356
    move-object v4, v3

    .line 357
    move-object v3, v1

    .line 358
    move-object v1, v2

    .line 359
    move-object v2, v4

    .line 360
    move-object/from16 v4, p1

    .line 361
    .line 362
    invoke-static/range {v1 .. v7}, Lwa/J;->d(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Loi/a;Loi/a;Lz0/n;I)V

    .line 363
    .line 364
    .line 365
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    if-eqz v1, :cond_e

    .line 370
    .line 371
    new-instance v2, Lwa/E;

    .line 372
    .line 373
    invoke-direct {v2, v0, v4, v5, v8}, Lwa/E;-><init>(ILoi/a;Loi/a;I)V

    .line 374
    .line 375
    .line 376
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 377
    .line 378
    return-void

    .line 379
    :goto_8
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    if-eqz v1, :cond_e

    .line 384
    .line 385
    new-instance v2, Lwa/D;

    .line 386
    .line 387
    invoke-direct {v2, v0, v4, v5, v8}, Lwa/D;-><init>(ILoi/a;Loi/a;I)V

    .line 388
    .line 389
    .line 390
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 391
    .line 392
    :cond_e
    return-void
.end method

.method public static final d(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Loi/a;Loi/a;Lz0/n;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Bitmap;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move/from16 v6, p6

    .line 12
    .line 13
    const v0, 0x181e8375

    .line 14
    .line 15
    .line 16
    move-object/from16 v7, p5

    .line 17
    .line 18
    invoke-interface {v7, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v11

    .line 22
    and-int/lit8 v0, v6, 0x6

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x2

    .line 35
    :goto_0
    or-int/2addr v0, v6

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v0, v6

    .line 38
    :goto_1
    and-int/lit8 v7, v6, 0x30

    .line 39
    .line 40
    if-nez v7, :cond_3

    .line 41
    .line 42
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    const/16 v7, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v7, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v7

    .line 54
    :cond_3
    and-int/lit16 v7, v6, 0x180

    .line 55
    .line 56
    if-nez v7, :cond_5

    .line 57
    .line 58
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_4

    .line 63
    .line 64
    const/16 v7, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v7, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v7

    .line 70
    :cond_5
    and-int/lit16 v7, v6, 0xc00

    .line 71
    .line 72
    if-nez v7, :cond_7

    .line 73
    .line 74
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_6

    .line 79
    .line 80
    const/16 v7, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v7, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v7

    .line 86
    :cond_7
    and-int/lit16 v7, v6, 0x6000

    .line 87
    .line 88
    if-nez v7, :cond_9

    .line 89
    .line 90
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_8

    .line 95
    .line 96
    const/16 v7, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v7, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v0, v7

    .line 102
    :cond_9
    and-int/lit16 v7, v0, 0x2493

    .line 103
    .line 104
    const/16 v10, 0x2492

    .line 105
    .line 106
    if-ne v7, v10, :cond_b

    .line 107
    .line 108
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-nez v7, :cond_a

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_a
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_d

    .line 119
    .line 120
    :cond_b
    :goto_6
    sget v7, Lwa/F0;->i:F

    .line 121
    .line 122
    invoke-static {v7, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    const v10, 0x35d32bf3

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    const/4 v12, 0x0

    .line 139
    if-ne v10, v14, :cond_c

    .line 140
    .line 141
    invoke-static {v12}, LI/e;->a(F)LI/c;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_c
    check-cast v10, LI/c;

    .line 149
    .line 150
    const/4 v15, 0x0

    .line 151
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 152
    .line 153
    .line 154
    sget-object v13, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    const v9, 0x35d333dc

    .line 157
    .line 158
    .line 159
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v11, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    const/4 v12, 0x0

    .line 171
    if-nez v9, :cond_d

    .line 172
    .line 173
    if-ne v8, v14, :cond_e

    .line 174
    .line 175
    :cond_d
    new-instance v8, Lwa/J$c;

    .line 176
    .line 177
    invoke-direct {v8, v10, v12}, Lwa/J$c;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_e
    check-cast v8, Loi/p;

    .line 184
    .line 185
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 186
    .line 187
    .line 188
    invoke-static {v13, v8, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 189
    .line 190
    .line 191
    sget v8, Lwa/F0;->h:F

    .line 192
    .line 193
    invoke-static {v8, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 194
    .line 195
    .line 196
    move-result v8

    .line 197
    int-to-float v8, v8

    .line 198
    const v9, 0x35d36dbc

    .line 199
    .line 200
    .line 201
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    if-ne v9, v14, :cond_10

    .line 209
    .line 210
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 211
    .line 212
    const/16 v13, 0x1f

    .line 213
    .line 214
    if-lt v9, v13, :cond_f

    .line 215
    .line 216
    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 217
    .line 218
    invoke-static {v8, v8}, LJ3/S;->a(FF)Landroid/graphics/RenderEffect;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    const-string v9, "createBlurEffect(...)"

    .line 223
    .line 224
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    new-instance v12, LV0/n;

    .line 228
    .line 229
    invoke-direct {v12, v8}, LV0/n;-><init>(Landroid/graphics/RenderEffect;)V

    .line 230
    .line 231
    .line 232
    :cond_f
    invoke-static {v12}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    invoke-virtual {v11, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    :cond_10
    check-cast v9, Lz0/t0;

    .line 240
    .line 241
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 242
    .line 243
    .line 244
    sget-object v8, LRb/n;->b:Lz0/E1;

    .line 245
    .line 246
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v8

    .line 250
    check-cast v8, Lmh/w;

    .line 251
    .line 252
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 253
    .line 254
    const/high16 v13, 0x3f800000    # 1.0f

    .line 255
    .line 256
    invoke-static {v12, v13}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    if-eqz v8, :cond_11

    .line 261
    .line 262
    const/4 v15, 0x6

    .line 263
    const/4 v6, 0x0

    .line 264
    invoke-static {v13, v8, v6, v15}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v13

    .line 268
    :cond_11
    const v6, 0x35d3c6e4

    .line 269
    .line 270
    .line 271
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 272
    .line 273
    .line 274
    and-int/lit16 v6, v0, 0x1c00

    .line 275
    .line 276
    const/4 v15, 0x1

    .line 277
    const/16 v8, 0x800

    .line 278
    .line 279
    if-ne v6, v8, :cond_12

    .line 280
    .line 281
    move v6, v15

    .line 282
    goto :goto_7

    .line 283
    :cond_12
    const/4 v6, 0x0

    .line 284
    :goto_7
    const v8, 0xe000

    .line 285
    .line 286
    .line 287
    and-int/2addr v0, v8

    .line 288
    const/16 v8, 0x4000

    .line 289
    .line 290
    if-ne v0, v8, :cond_13

    .line 291
    .line 292
    move v0, v15

    .line 293
    goto :goto_8

    .line 294
    :cond_13
    const/4 v0, 0x0

    .line 295
    :goto_8
    or-int/2addr v0, v6

    .line 296
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    if-nez v0, :cond_14

    .line 301
    .line 302
    if-ne v6, v14, :cond_15

    .line 303
    .line 304
    :cond_14
    new-instance v6, LXb/b;

    .line 305
    .line 306
    const/4 v0, 0x2

    .line 307
    invoke-direct {v6, v4, v5, v9, v0}, LXb/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_15
    check-cast v6, Loi/l;

    .line 314
    .line 315
    const/4 v0, 0x0

    .line 316
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 317
    .line 318
    .line 319
    invoke-static {v13, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 320
    .line 321
    .line 322
    move-result-object v6

    .line 323
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 324
    .line 325
    invoke-static {v8, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    iget-wide v4, v11, Lz0/q;->T:J

    .line 330
    .line 331
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    invoke-static {v6, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 344
    .line 345
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 349
    .line 350
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 351
    .line 352
    .line 353
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 354
    .line 355
    if-eqz v9, :cond_16

    .line 356
    .line 357
    invoke-virtual {v11, v6}, Lz0/q;->H(Loi/a;)V

    .line 358
    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_16
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 362
    .line 363
    .line 364
    :goto_9
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 365
    .line 366
    invoke-static {v8, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 367
    .line 368
    .line 369
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 370
    .line 371
    invoke-static {v4, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 372
    .line 373
    .line 374
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 379
    .line 380
    invoke-static {v11, v0, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 381
    .line 382
    .line 383
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 384
    .line 385
    invoke-static {v11, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 386
    .line 387
    .line 388
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 389
    .line 390
    invoke-static {v5, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 391
    .line 392
    .line 393
    sget-object v0, LS/q;->a:LS/q;

    .line 394
    .line 395
    const v4, 0x6f6be3ff

    .line 396
    .line 397
    .line 398
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 399
    .line 400
    .line 401
    sget-object v4, LO0/c$a;->c:LO0/e;

    .line 402
    .line 403
    if-eqz v1, :cond_1a

    .line 404
    .line 405
    sget-object v5, Lwa/J;->b:LZ2/I0;

    .line 406
    .line 407
    invoke-virtual {v10}, LI/c;->d()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v6

    .line 411
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 412
    .line 413
    .line 414
    move-result-object v8

    .line 415
    invoke-virtual {v5, v6, v8}, LZ2/I0;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    check-cast v5, Ljava/lang/Number;

    .line 420
    .line 421
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    sget-object v6, Lwa/J;->a:LQ7/c;

    .line 426
    .line 427
    invoke-virtual {v10}, LI/c;->d()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v8

    .line 431
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v7

    .line 435
    invoke-virtual {v6, v8, v7}, LQ7/c;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v6

    .line 439
    check-cast v6, Ljava/lang/Number;

    .line 440
    .line 441
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 442
    .line 443
    .line 444
    move-result v6

    .line 445
    sget v7, Lwa/F0;->b:F

    .line 446
    .line 447
    invoke-static {v7, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 448
    .line 449
    .line 450
    move-result v7

    .line 451
    sget v8, Lwa/F0;->c:F

    .line 452
    .line 453
    invoke-static {v8, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 454
    .line 455
    .line 456
    move-result v8

    .line 457
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 458
    .line 459
    invoke-virtual {v11, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v9

    .line 463
    check-cast v9, Lbc/l;

    .line 464
    .line 465
    iget-boolean v9, v9, Lbc/l;->d:Z

    .line 466
    .line 467
    if-eqz v9, :cond_17

    .line 468
    .line 469
    const/high16 v9, 0x41200000    # 10.0f

    .line 470
    .line 471
    goto :goto_a

    .line 472
    :cond_17
    const/high16 v9, -0x3ee00000    # -10.0f

    .line 473
    .line 474
    :goto_a
    invoke-virtual {v0, v12, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 475
    .line 476
    .line 477
    move-result-object v10

    .line 478
    invoke-static {v10, v9}, Lla/f0;->G(LO0/i;F)LO0/i;

    .line 479
    .line 480
    .line 481
    move-result-object v9

    .line 482
    const v10, 0x6f6c3d87

    .line 483
    .line 484
    .line 485
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v11, v5}, Lz0/q;->e(I)Z

    .line 489
    .line 490
    .line 491
    move-result v10

    .line 492
    invoke-virtual {v11, v7}, Lz0/q;->e(I)Z

    .line 493
    .line 494
    .line 495
    move-result v13

    .line 496
    or-int/2addr v10, v13

    .line 497
    invoke-virtual {v11, v6}, Lz0/q;->e(I)Z

    .line 498
    .line 499
    .line 500
    move-result v13

    .line 501
    or-int/2addr v10, v13

    .line 502
    invoke-virtual {v11, v8}, Lz0/q;->e(I)Z

    .line 503
    .line 504
    .line 505
    move-result v13

    .line 506
    or-int/2addr v10, v13

    .line 507
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v13

    .line 511
    if-nez v10, :cond_18

    .line 512
    .line 513
    if-ne v13, v14, :cond_19

    .line 514
    .line 515
    :cond_18
    new-instance v13, Lwa/H;

    .line 516
    .line 517
    invoke-direct {v13, v5, v7, v6, v8}, Lwa/H;-><init>(IIII)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    :cond_19
    check-cast v13, Loi/l;

    .line 524
    .line 525
    const/4 v5, 0x0

    .line 526
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 527
    .line 528
    .line 529
    invoke-static {v9, v13}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 530
    .line 531
    .line 532
    move-result-object v9

    .line 533
    new-instance v7, LV0/g;

    .line 534
    .line 535
    invoke-direct {v7, v1}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 536
    .line 537
    .line 538
    const/4 v8, 0x0

    .line 539
    const/4 v10, 0x0

    .line 540
    move-object v5, v12

    .line 541
    const/16 v12, 0x30

    .line 542
    .line 543
    const/16 v13, 0xf8

    .line 544
    .line 545
    invoke-static/range {v7 .. v13}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 546
    .line 547
    .line 548
    :goto_b
    const/4 v6, 0x0

    .line 549
    goto :goto_c

    .line 550
    :cond_1a
    move-object v5, v12

    .line 551
    goto :goto_b

    .line 552
    :goto_c
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 553
    .line 554
    .line 555
    const v6, 0x6f6c6c35

    .line 556
    .line 557
    .line 558
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 559
    .line 560
    .line 561
    const/high16 v6, 0x3fc00000    # 1.5f

    .line 562
    .line 563
    if-eqz v2, :cond_1d

    .line 564
    .line 565
    sget v7, Lwa/F0;->d:F

    .line 566
    .line 567
    div-float/2addr v7, v6

    .line 568
    invoke-static {v7, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 569
    .line 570
    .line 571
    move-result v7

    .line 572
    invoke-virtual {v0, v5, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 573
    .line 574
    .line 575
    move-result-object v8

    .line 576
    const v9, 0x6f6c8e59

    .line 577
    .line 578
    .line 579
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v11, v7}, Lz0/q;->e(I)Z

    .line 583
    .line 584
    .line 585
    move-result v9

    .line 586
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v10

    .line 590
    if-nez v9, :cond_1b

    .line 591
    .line 592
    if-ne v10, v14, :cond_1c

    .line 593
    .line 594
    :cond_1b
    new-instance v10, Lwa/I;

    .line 595
    .line 596
    invoke-direct {v10, v7}, Lwa/I;-><init>(I)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 600
    .line 601
    .line 602
    :cond_1c
    check-cast v10, Loi/l;

    .line 603
    .line 604
    const/4 v7, 0x0

    .line 605
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 606
    .line 607
    .line 608
    invoke-static {v8, v10}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 609
    .line 610
    .line 611
    move-result-object v9

    .line 612
    new-instance v7, LV0/g;

    .line 613
    .line 614
    invoke-direct {v7, v2}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 615
    .line 616
    .line 617
    const/4 v8, 0x0

    .line 618
    const/4 v10, 0x0

    .line 619
    const/16 v12, 0x30

    .line 620
    .line 621
    const/16 v13, 0xf8

    .line 622
    .line 623
    invoke-static/range {v7 .. v13}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 624
    .line 625
    .line 626
    :cond_1d
    const/4 v7, 0x0

    .line 627
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 628
    .line 629
    .line 630
    const v7, 0x6f6cb538

    .line 631
    .line 632
    .line 633
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 634
    .line 635
    .line 636
    if-eqz v3, :cond_20

    .line 637
    .line 638
    sget v7, Lwa/F0;->e:F

    .line 639
    .line 640
    div-float/2addr v7, v6

    .line 641
    invoke-static {v7, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 642
    .line 643
    .line 644
    move-result v6

    .line 645
    mul-int/lit8 v6, v6, -0x1

    .line 646
    .line 647
    invoke-virtual {v0, v5, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    const v4, 0x6f6cd7d9

    .line 652
    .line 653
    .line 654
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 655
    .line 656
    .line 657
    invoke-virtual {v11, v6}, Lz0/q;->e(I)Z

    .line 658
    .line 659
    .line 660
    move-result v4

    .line 661
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v5

    .line 665
    if-nez v4, :cond_1e

    .line 666
    .line 667
    if-ne v5, v14, :cond_1f

    .line 668
    .line 669
    :cond_1e
    new-instance v5, Lwa/x;

    .line 670
    .line 671
    invoke-direct {v5, v6}, Lwa/x;-><init>(I)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 675
    .line 676
    .line 677
    :cond_1f
    check-cast v5, Loi/l;

    .line 678
    .line 679
    const/4 v7, 0x0

    .line 680
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 681
    .line 682
    .line 683
    invoke-static {v0, v5}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 684
    .line 685
    .line 686
    move-result-object v9

    .line 687
    new-instance v7, LV0/g;

    .line 688
    .line 689
    invoke-direct {v7, v3}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 690
    .line 691
    .line 692
    const/4 v8, 0x0

    .line 693
    const/4 v10, 0x0

    .line 694
    const/16 v12, 0x30

    .line 695
    .line 696
    const/16 v13, 0xf8

    .line 697
    .line 698
    invoke-static/range {v7 .. v13}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 699
    .line 700
    .line 701
    :cond_20
    const/4 v7, 0x0

    .line 702
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 703
    .line 704
    .line 705
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 706
    .line 707
    .line 708
    :goto_d
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 709
    .line 710
    .line 711
    move-result-object v7

    .line 712
    if-eqz v7, :cond_21

    .line 713
    .line 714
    new-instance v0, Lwa/y;

    .line 715
    .line 716
    move-object/from16 v4, p3

    .line 717
    .line 718
    move-object/from16 v5, p4

    .line 719
    .line 720
    move/from16 v6, p6

    .line 721
    .line 722
    invoke-direct/range {v0 .. v6}, Lwa/y;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Loi/a;Loi/a;I)V

    .line 723
    .line 724
    .line 725
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 726
    .line 727
    :cond_21
    return-void
.end method
