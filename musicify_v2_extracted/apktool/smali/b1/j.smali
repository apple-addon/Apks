.class public final Lb1/j;
.super Lb1/i;
.source "MusicApp"


# instance fields
.field public final b:Lb1/c;

.field public c:Ljava/lang/String;

.field public d:Z

.field public final e:Lb1/a;

.field public f:Lkotlin/jvm/internal/n;

.field public final g:Lz0/C0;

.field public h:LV0/r;

.field public final i:Lz0/C0;

.field public j:J

.field public k:F

.field public l:F

.field public final m:Lb1/j$b;


# direct methods
.method public constructor <init>(Lb1/c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lb1/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb1/j;->b:Lb1/c;

    .line 5
    .line 6
    new-instance v0, Lb1/j$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lb1/j$a;-><init>(Lb1/j;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p1, Lb1/c;->i:Lkotlin/jvm/internal/n;

    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    iput-object p1, p0, Lb1/j;->c:Ljava/lang/String;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lb1/j;->d:Z

    .line 19
    .line 20
    new-instance p1, Lb1/a;

    .line 21
    .line 22
    invoke-direct {p1}, Lb1/a;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lb1/j;->e:Lb1/a;

    .line 26
    .line 27
    sget-object p1, Lb1/j$c;->a:Lb1/j$c;

    .line 28
    .line 29
    iput-object p1, p0, Lb1/j;->f:Lkotlin/jvm/internal/n;

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lb1/j;->g:Lz0/C0;

    .line 37
    .line 38
    new-instance p1, LU0/f;

    .line 39
    .line 40
    const-wide/16 v0, 0x0

    .line 41
    .line 42
    invoke-direct {p1, v0, v1}, LU0/f;-><init>(J)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lb1/j;->i:Lz0/C0;

    .line 50
    .line 51
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    iput-wide v0, p0, Lb1/j;->j:J

    .line 57
    .line 58
    const/high16 p1, 0x3f800000    # 1.0f

    .line 59
    .line 60
    iput p1, p0, Lb1/j;->k:F

    .line 61
    .line 62
    iput p1, p0, Lb1/j;->l:F

    .line 63
    .line 64
    new-instance p1, Lb1/j$b;

    .line 65
    .line 66
    invoke-direct {p1, p0}, Lb1/j$b;-><init>(Lb1/j;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lb1/j;->m:Lb1/j$b;

    .line 70
    .line 71
    return-void
.end method


# virtual methods
.method public final a(LX0/e;)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lb1/j;->e(LX0/e;FLV0/z;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e(LX0/e;FLV0/z;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    iget-object v3, v0, Lb1/j;->b:Lb1/c;

    .line 8
    .line 9
    iget-boolean v4, v3, Lb1/c;->d:Z

    .line 10
    .line 11
    const/4 v5, 0x5

    .line 12
    iget-object v6, v0, Lb1/j;->g:Lz0/C0;

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    if-eqz v4, :cond_4

    .line 16
    .line 17
    iget-wide v9, v3, Lb1/c;->e:J

    .line 18
    .line 19
    const-wide/16 v11, 0x10

    .line 20
    .line 21
    cmp-long v4, v9, v11

    .line 22
    .line 23
    if-eqz v4, :cond_4

    .line 24
    .line 25
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, LV0/z;

    .line 30
    .line 31
    sget v9, Lb1/l;->a:I

    .line 32
    .line 33
    instance-of v9, v4, LV0/r;

    .line 34
    .line 35
    const/4 v10, 0x3

    .line 36
    if-eqz v9, :cond_1

    .line 37
    .line 38
    check-cast v4, LV0/r;

    .line 39
    .line 40
    iget v4, v4, LV0/r;->c:I

    .line 41
    .line 42
    if-ne v4, v5, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    if-ne v4, v10, :cond_4

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-nez v4, :cond_4

    .line 49
    .line 50
    :goto_0
    instance-of v4, v2, LV0/r;

    .line 51
    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    move-object v4, v2

    .line 55
    check-cast v4, LV0/r;

    .line 56
    .line 57
    iget v4, v4, LV0/r;->c:I

    .line 58
    .line 59
    if-ne v4, v5, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    if-ne v4, v10, :cond_4

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    if-nez v2, :cond_4

    .line 66
    .line 67
    :goto_1
    move v4, v7

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    const/4 v4, 0x0

    .line 70
    :goto_2
    iget-boolean v9, v0, Lb1/j;->d:Z

    .line 71
    .line 72
    iget-object v10, v0, Lb1/j;->e:Lb1/a;

    .line 73
    .line 74
    if-nez v9, :cond_6

    .line 75
    .line 76
    iget-wide v11, v0, Lb1/j;->j:J

    .line 77
    .line 78
    invoke-interface {v1}, LX0/e;->c()J

    .line 79
    .line 80
    .line 81
    move-result-wide v13

    .line 82
    invoke-static {v11, v12, v13, v14}, LU0/f;->a(JJ)Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-eqz v9, :cond_6

    .line 87
    .line 88
    iget-object v9, v10, Lb1/a;->a:LV0/g;

    .line 89
    .line 90
    if-eqz v9, :cond_5

    .line 91
    .line 92
    invoke-virtual {v9}, LV0/g;->a()I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    goto :goto_3

    .line 97
    :cond_5
    const/4 v9, 0x0

    .line 98
    :goto_3
    if-ne v4, v9, :cond_6

    .line 99
    .line 100
    goto/16 :goto_7

    .line 101
    .line 102
    :cond_6
    if-ne v4, v7, :cond_8

    .line 103
    .line 104
    iget-wide v11, v3, Lb1/c;->e:J

    .line 105
    .line 106
    sget v3, Lb1/l;->a:I

    .line 107
    .line 108
    invoke-static {v11, v12}, LV0/y;->d(J)F

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    const/high16 v7, 0x3f800000    # 1.0f

    .line 113
    .line 114
    cmpg-float v3, v3, v7

    .line 115
    .line 116
    if-nez v3, :cond_7

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_7
    invoke-static {v11, v12, v7}, LV0/y;->b(JF)J

    .line 120
    .line 121
    .line 122
    move-result-wide v11

    .line 123
    :goto_4
    new-instance v3, LV0/r;

    .line 124
    .line 125
    invoke-direct {v3, v11, v12, v5}, LV0/r;-><init>(JI)V

    .line 126
    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_8
    const/4 v3, 0x0

    .line 130
    :goto_5
    iput-object v3, v0, Lb1/j;->h:LV0/r;

    .line 131
    .line 132
    invoke-interface {v1}, LX0/e;->c()J

    .line 133
    .line 134
    .line 135
    move-result-wide v11

    .line 136
    const/16 v3, 0x20

    .line 137
    .line 138
    shr-long/2addr v11, v3

    .line 139
    long-to-int v5, v11

    .line 140
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    iget-object v7, v0, Lb1/j;->i:Lz0/C0;

    .line 145
    .line 146
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    check-cast v9, LU0/f;

    .line 151
    .line 152
    iget-wide v11, v9, LU0/f;->a:J

    .line 153
    .line 154
    shr-long/2addr v11, v3

    .line 155
    long-to-int v9, v11

    .line 156
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 157
    .line 158
    .line 159
    move-result v9

    .line 160
    div-float/2addr v5, v9

    .line 161
    iput v5, v0, Lb1/j;->k:F

    .line 162
    .line 163
    invoke-interface {v1}, LX0/e;->c()J

    .line 164
    .line 165
    .line 166
    move-result-wide v11

    .line 167
    const-wide v13, 0xffffffffL

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    and-long/2addr v11, v13

    .line 173
    long-to-int v5, v11

    .line 174
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    check-cast v7, LU0/f;

    .line 183
    .line 184
    iget-wide v11, v7, LU0/f;->a:J

    .line 185
    .line 186
    and-long/2addr v11, v13

    .line 187
    long-to-int v7, v11

    .line 188
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    div-float/2addr v5, v7

    .line 193
    iput v5, v0, Lb1/j;->l:F

    .line 194
    .line 195
    invoke-interface {v1}, LX0/e;->c()J

    .line 196
    .line 197
    .line 198
    move-result-wide v11

    .line 199
    shr-long/2addr v11, v3

    .line 200
    long-to-int v5, v11

    .line 201
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    float-to-double v11, v5

    .line 206
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 207
    .line 208
    .line 209
    move-result-wide v11

    .line 210
    double-to-float v5, v11

    .line 211
    float-to-int v5, v5

    .line 212
    invoke-interface {v1}, LX0/e;->c()J

    .line 213
    .line 214
    .line 215
    move-result-wide v11

    .line 216
    and-long/2addr v11, v13

    .line 217
    long-to-int v7, v11

    .line 218
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    float-to-double v11, v7

    .line 223
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 224
    .line 225
    .line 226
    move-result-wide v11

    .line 227
    double-to-float v7, v11

    .line 228
    float-to-int v7, v7

    .line 229
    int-to-long v11, v5

    .line 230
    shl-long/2addr v11, v3

    .line 231
    move-wide v15, v13

    .line 232
    int-to-long v13, v7

    .line 233
    and-long/2addr v13, v15

    .line 234
    or-long/2addr v11, v13

    .line 235
    invoke-interface {v1}, LX0/e;->getLayoutDirection()LO1/n;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    iput-object v1, v10, Lb1/a;->c:LX0/e;

    .line 240
    .line 241
    iget-object v7, v10, Lb1/a;->a:LV0/g;

    .line 242
    .line 243
    iget-object v9, v10, Lb1/a;->b:LV0/b;

    .line 244
    .line 245
    if-eqz v7, :cond_9

    .line 246
    .line 247
    if-eqz v9, :cond_9

    .line 248
    .line 249
    shr-long v13, v11, v3

    .line 250
    .line 251
    long-to-int v13, v13

    .line 252
    iget-object v14, v7, LV0/g;->a:Landroid/graphics/Bitmap;

    .line 253
    .line 254
    move/from16 v17, v3

    .line 255
    .line 256
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getWidth()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    if-gt v13, v3, :cond_a

    .line 261
    .line 262
    move-object v13, v9

    .line 263
    and-long v8, v11, v15

    .line 264
    .line 265
    long-to-int v8, v8

    .line 266
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getHeight()I

    .line 267
    .line 268
    .line 269
    move-result v9

    .line 270
    if-gt v8, v9, :cond_a

    .line 271
    .line 272
    iget v8, v10, Lb1/a;->e:I

    .line 273
    .line 274
    if-ne v8, v4, :cond_a

    .line 275
    .line 276
    move-object v9, v13

    .line 277
    goto :goto_6

    .line 278
    :cond_9
    move/from16 v17, v3

    .line 279
    .line 280
    :cond_a
    shr-long v7, v11, v17

    .line 281
    .line 282
    long-to-int v7, v7

    .line 283
    and-long v8, v11, v15

    .line 284
    .line 285
    long-to-int v8, v8

    .line 286
    invoke-static {v7, v8, v4}, Lcom/apple/android/music/library3/librarypin/o;->b(III)LV0/g;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    invoke-static {v7}, Lla/f0;->b(LV0/g;)LV0/b;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    iput-object v7, v10, Lb1/a;->a:LV0/g;

    .line 295
    .line 296
    iput-object v9, v10, Lb1/a;->b:LV0/b;

    .line 297
    .line 298
    iput v4, v10, Lb1/a;->e:I

    .line 299
    .line 300
    :goto_6
    iput-wide v11, v10, Lb1/a;->d:J

    .line 301
    .line 302
    invoke-static {v11, v12}, LO1/m;->c(J)J

    .line 303
    .line 304
    .line 305
    move-result-wide v11

    .line 306
    iget-object v13, v10, Lb1/a;->f:LX0/a;

    .line 307
    .line 308
    iget-object v4, v13, LX0/a;->a:LX0/a$a;

    .line 309
    .line 310
    iget-object v8, v4, LX0/a$a;->a:LO1/c;

    .line 311
    .line 312
    iget-object v14, v4, LX0/a$a;->b:LO1/n;

    .line 313
    .line 314
    iget-object v15, v4, LX0/a$a;->c:LV0/x;

    .line 315
    .line 316
    iget-wide v2, v4, LX0/a$a;->d:J

    .line 317
    .line 318
    iput-object v1, v4, LX0/a$a;->a:LO1/c;

    .line 319
    .line 320
    iput-object v5, v4, LX0/a$a;->b:LO1/n;

    .line 321
    .line 322
    iput-object v9, v4, LX0/a$a;->c:LV0/x;

    .line 323
    .line 324
    iput-wide v11, v4, LX0/a$a;->d:J

    .line 325
    .line 326
    invoke-virtual {v9}, LV0/b;->save()V

    .line 327
    .line 328
    .line 329
    move-object v4, v14

    .line 330
    move-object v5, v15

    .line 331
    sget-wide v14, LV0/y;->b:J

    .line 332
    .line 333
    const/16 v20, 0x0

    .line 334
    .line 335
    const/16 v21, 0x0

    .line 336
    .line 337
    const-wide/16 v16, 0x0

    .line 338
    .line 339
    const-wide/16 v18, 0x0

    .line 340
    .line 341
    const/16 v22, 0x3e

    .line 342
    .line 343
    invoke-static/range {v13 .. v22}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 344
    .line 345
    .line 346
    iget-object v11, v0, Lb1/j;->m:Lb1/j$b;

    .line 347
    .line 348
    invoke-virtual {v11, v13}, Lb1/j$b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v9}, LV0/b;->g()V

    .line 352
    .line 353
    .line 354
    iget-object v9, v13, LX0/a;->a:LX0/a$a;

    .line 355
    .line 356
    iput-object v8, v9, LX0/a$a;->a:LO1/c;

    .line 357
    .line 358
    iput-object v4, v9, LX0/a$a;->b:LO1/n;

    .line 359
    .line 360
    iput-object v5, v9, LX0/a$a;->c:LV0/x;

    .line 361
    .line 362
    iput-wide v2, v9, LX0/a$a;->d:J

    .line 363
    .line 364
    invoke-virtual {v7}, LV0/g;->b()V

    .line 365
    .line 366
    .line 367
    const/4 v3, 0x0

    .line 368
    iput-boolean v3, v0, Lb1/j;->d:Z

    .line 369
    .line 370
    invoke-interface {v1}, LX0/e;->c()J

    .line 371
    .line 372
    .line 373
    move-result-wide v2

    .line 374
    iput-wide v2, v0, Lb1/j;->j:J

    .line 375
    .line 376
    :goto_7
    if-eqz p3, :cond_b

    .line 377
    .line 378
    move-object/from16 v12, p3

    .line 379
    .line 380
    goto :goto_9

    .line 381
    :cond_b
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    check-cast v2, LV0/z;

    .line 386
    .line 387
    if-eqz v2, :cond_c

    .line 388
    .line 389
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    check-cast v0, LV0/z;

    .line 394
    .line 395
    :goto_8
    move-object v12, v0

    .line 396
    goto :goto_9

    .line 397
    :cond_c
    iget-object v0, v0, Lb1/j;->h:LV0/r;

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :goto_9
    iget-object v1, v10, Lb1/a;->a:LV0/g;

    .line 401
    .line 402
    if-eqz v1, :cond_d

    .line 403
    .line 404
    goto :goto_a

    .line 405
    :cond_d
    const-string v0, "drawCachedImage must be invoked first before attempting to draw the result into another destination"

    .line 406
    .line 407
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    :goto_a
    iget-wide v4, v10, Lb1/a;->d:J

    .line 411
    .line 412
    const/4 v11, 0x0

    .line 413
    const/16 v15, 0x35a

    .line 414
    .line 415
    const-wide/16 v2, 0x0

    .line 416
    .line 417
    const-wide/16 v6, 0x0

    .line 418
    .line 419
    const-wide/16 v8, 0x0

    .line 420
    .line 421
    const/4 v13, 0x0

    .line 422
    const/4 v14, 0x0

    .line 423
    move-object/from16 v0, p1

    .line 424
    .line 425
    move/from16 v10, p2

    .line 426
    .line 427
    invoke-static/range {v0 .. v15}, LX0/e;->b1(LX0/e;LV0/O;JJJJFLX0/f;LV0/z;III)V

    .line 428
    .line 429
    .line 430
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Params: \tname: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lb1/j;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "\n\tviewportWidth: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lb1/j;->i:Lz0/C0;

    .line 19
    .line 20
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, LU0/f;

    .line 25
    .line 26
    iget-wide v1, v1, LU0/f;->a:J

    .line 27
    .line 28
    const/16 v3, 0x20

    .line 29
    .line 30
    shr-long/2addr v1, v3

    .line 31
    long-to-int v1, v1

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v1, "\n\tviewportHeight: "

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, LU0/f;

    .line 49
    .line 50
    iget-wide v1, p0, LU0/f;->a:J

    .line 51
    .line 52
    const-wide v3, 0xffffffffL

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    and-long/2addr v1, v3

    .line 58
    long-to-int p0, v1

    .line 59
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p0, "\n"

    .line 67
    .line 68
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v0, "toString(...)"

    .line 76
    .line 77
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-object p0
.end method
