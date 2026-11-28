.class public final Lׅ/to0;
.super Lׅ/k90;
.source "_"


# instance fields
.field public D:I

.field public E:I

.field public q:Lׅ/ql0;

.field public r:F

.field public s:F

.field public final t:Lׅ/jo0;

.field public final u:Lׅ/ik0;

.field public final v:Lׅ/so0;

.field public w:Lׅ/z12;

.field public z:J


# direct methods
.method public constructor <init>(Lׅ/qo;Lׅ/jo0;Lׅ/ik0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 3
    .line 4
    .line 5
    const/high16 p1, 0x43fa0000    # 500.0f

    .line 6
    .line 7
    iput p1, p0, Lׅ/to0;->s:F

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/to0;->t:Lׅ/jo0;

    .line 10
    .line 11
    iput-object p3, p0, Lׅ/to0;->u:Lׅ/ik0;

    .line 12
    .line 13
    new-instance p1, Lׅ/so0;

    .line 14
    .line 15
    invoke-direct {p1, p2, p0, p3}, Lׅ/so0;-><init>(Lׅ/jo0;Lׅ/to0;Lׅ/ik0;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/to0;->v:Lׅ/so0;

    .line 19
    .line 20
    const/4 p1, -0x1

    .line 21
    iput p1, p0, Lׅ/to0;->D:I

    .line 22
    .line 23
    iput p1, p0, Lׅ/to0;->E:I

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final H(FFFFLandroid/graphics/PointF;FF)Z
    .locals 0

    .line 1
    invoke-super/range {p0 .. p7}, Lׅ/fc;->H(FFFFLandroid/graphics/PointF;FF)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    move-object p2, p0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p2, Lׅ/to0;->t:Lׅ/jo0;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 11
    .line 12
    iget-object p3, p2, Lׅ/to0;->v:Lׅ/so0;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 15
    .line 16
    invoke-virtual {p3, p1}, Lׅ/so0;->A(Lׅ/ej0;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method public final K(FF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget p1, p0, Lׅ/to0;->s:F

    .line 6
    .line 7
    div-float p1, p2, p1

    .line 8
    .line 9
    iget-boolean v1, v0, Lׅ/ql0;->B:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p2, p1}, Lׅ/ql0;->у(FF)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Lׅ/ql0;->Х()V

    .line 18
    .line 19
    .line 20
    :goto_0
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-super {p0, p1, p2}, Lׅ/fc;->K(FF)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final b(ZZZZ)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/to0;->u:Lׅ/ik0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ik0;->A()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_13

    .line 12
    .line 13
    :cond_0
    iget-boolean v2, v1, Lׅ/ik0;->B:Z

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    goto/16 :goto_13

    .line 18
    .line 19
    :cond_1
    iget-object v2, v0, Lׅ/to0;->t:Lׅ/jo0;

    .line 20
    .line 21
    iget-object v3, v2, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 22
    .line 23
    iget-object v4, v2, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 24
    .line 25
    iget-object v5, v2, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 26
    .line 27
    iget-boolean v3, v3, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 28
    .line 29
    if-eqz v3, :cond_24

    .line 30
    .line 31
    invoke-virtual {v2}, Lׅ/aj0;->g()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    goto/16 :goto_13

    .line 38
    .line 39
    :cond_2
    iget v3, v0, Lׅ/to0;->E:I

    .line 40
    .line 41
    iget-boolean v6, v1, Lׅ/ik0;->А:Z

    .line 42
    .line 43
    const/4 v7, -0x1

    .line 44
    if-eqz v6, :cond_3

    .line 45
    .line 46
    iget v6, v1, Lׅ/ik0;->A:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const/4 v6, -0x1

    .line 50
    :goto_0
    const/4 v8, 0x0

    .line 51
    if-eq v3, v6, :cond_7

    .line 52
    .line 53
    if-eq v3, v7, :cond_5

    .line 54
    .line 55
    iget-object v9, v5, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 56
    .line 57
    invoke-virtual {v9, v2, v3}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    if-eqz v3, :cond_5

    .line 62
    .line 63
    iget-object v9, v3, Lׅ/s51;->A:Landroid/view/View;

    .line 64
    .line 65
    instance-of v10, v9, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 66
    .line 67
    if-eqz v10, :cond_5

    .line 68
    .line 69
    iget-object v10, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 70
    .line 71
    iget v10, v10, Lׅ/p9;->В:I

    .line 72
    .line 73
    invoke-virtual {v3, v10}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eqz v3, :cond_5

    .line 78
    .line 79
    invoke-virtual {v3}, Lׅ/bj0;->A()Z

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    if-nez v10, :cond_5

    .line 84
    .line 85
    iget v10, v2, Lׅ/k0;->с:I

    .line 86
    .line 87
    invoke-virtual {v3, v10}, Lׅ/bj0;->H(I)V

    .line 88
    .line 89
    .line 90
    iget v10, v3, Lׅ/bj0;->K:I

    .line 91
    .line 92
    and-int/lit16 v10, v10, -0x81

    .line 93
    .line 94
    iput v10, v3, Lׅ/bj0;->K:I

    .line 95
    .line 96
    check-cast v9, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 97
    .line 98
    iget-object v9, v9, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 99
    .line 100
    iget v10, v3, Lׅ/bj0;->х:I

    .line 101
    .line 102
    if-eqz p3, :cond_4

    .line 103
    .line 104
    const v11, 0x3f19999a    # 0.6f

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    const/4 v11, 0x0

    .line 109
    :goto_1
    invoke-virtual {v3}, Lׅ/bj0;->Р()I

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    invoke-virtual {v3}, Lׅ/bj0;->B()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    invoke-virtual {v9, v10, v11, v12, v3}, Lׅ/rm1;->x(IFII)Z

    .line 118
    .line 119
    .line 120
    iput v7, v0, Lׅ/to0;->E:I

    .line 121
    .line 122
    :cond_5
    if-eq v6, v7, :cond_7

    .line 123
    .line 124
    if-ltz v6, :cond_7

    .line 125
    .line 126
    iget-object v3, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 127
    .line 128
    invoke-virtual {v3}, Lׅ/p9;->В()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-ge v6, v3, :cond_7

    .line 133
    .line 134
    iget-object v3, v5, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 135
    .line 136
    invoke-virtual {v3, v2, v6}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    if-eqz v3, :cond_7

    .line 141
    .line 142
    iget-object v9, v3, Lׅ/s51;->A:Landroid/view/View;

    .line 143
    .line 144
    instance-of v10, v9, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 145
    .line 146
    if-eqz v10, :cond_7

    .line 147
    .line 148
    iget-object v10, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 149
    .line 150
    iget v10, v10, Lׅ/p9;->В:I

    .line 151
    .line 152
    invoke-virtual {v3, v10}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    if-eqz v3, :cond_7

    .line 157
    .line 158
    invoke-virtual {v3}, Lׅ/bj0;->A()Z

    .line 159
    .line 160
    .line 161
    move-result v10

    .line 162
    if-nez v10, :cond_7

    .line 163
    .line 164
    invoke-virtual {v2}, Lׅ/jo0;->h0()I

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    invoke-virtual {v3, v10}, Lׅ/bj0;->H(I)V

    .line 169
    .line 170
    .line 171
    iget v10, v3, Lׅ/bj0;->K:I

    .line 172
    .line 173
    and-int/lit16 v10, v10, -0x81

    .line 174
    .line 175
    iput v10, v3, Lׅ/bj0;->K:I

    .line 176
    .line 177
    check-cast v9, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 178
    .line 179
    iget-object v9, v9, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 180
    .line 181
    iget v10, v3, Lׅ/bj0;->х:I

    .line 182
    .line 183
    if-eqz p3, :cond_6

    .line 184
    .line 185
    const/high16 v11, 0x3f000000    # 0.5f

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_6
    const/4 v11, 0x0

    .line 189
    :goto_2
    invoke-virtual {v3}, Lׅ/bj0;->Р()I

    .line 190
    .line 191
    .line 192
    move-result v12

    .line 193
    invoke-virtual {v3}, Lׅ/bj0;->B()I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    invoke-virtual {v9, v10, v11, v12, v3}, Lׅ/rm1;->x(IFII)Z

    .line 198
    .line 199
    .line 200
    iput v6, v0, Lׅ/to0;->E:I

    .line 201
    .line 202
    :cond_7
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 203
    .line 204
    .line 205
    move-result-wide v9

    .line 206
    iget-wide v11, v0, Lׅ/to0;->z:J

    .line 207
    .line 208
    if-eqz p2, :cond_8

    .line 209
    .line 210
    iput-wide v9, v0, Lׅ/to0;->z:J

    .line 211
    .line 212
    :cond_8
    iget v3, v0, Lׅ/to0;->D:I

    .line 213
    .line 214
    iget v1, v1, Lׅ/ik0;->A:I

    .line 215
    .line 216
    if-eq v1, v3, :cond_24

    .line 217
    .line 218
    if-nez p2, :cond_9

    .line 219
    .line 220
    if-eqz p1, :cond_9

    .line 221
    .line 222
    sub-long v11, v9, v11

    .line 223
    .line 224
    const-wide/16 v13, 0x3e8

    .line 225
    .line 226
    cmp-long v3, v11, v13

    .line 227
    .line 228
    if-gez v3, :cond_9

    .line 229
    .line 230
    goto/16 :goto_13

    .line 231
    .line 232
    :cond_9
    const/4 v3, 0x1

    .line 233
    const/4 v6, 0x0

    .line 234
    if-eqz p1, :cond_c

    .line 235
    .line 236
    iget-object v11, v0, Lׅ/to0;->w:Lׅ/z12;

    .line 237
    .line 238
    iget-object v12, v5, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 239
    .line 240
    invoke-virtual {v0, v3}, Lׅ/fc;->a(Z)Z

    .line 241
    .line 242
    .line 243
    move-result v13

    .line 244
    if-nez v13, :cond_b

    .line 245
    .line 246
    if-eqz v11, :cond_b

    .line 247
    .line 248
    iget v13, v11, Lׅ/m0;->р:I

    .line 249
    .line 250
    if-eqz v13, :cond_a

    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_a
    iget-wide v13, v11, Lׅ/m0;->С:J

    .line 254
    .line 255
    sub-long v13, v9, v13

    .line 256
    .line 257
    const-wide/16 v15, 0xbb8

    .line 258
    .line 259
    cmp-long v11, v13, v15

    .line 260
    .line 261
    if-lez v11, :cond_b

    .line 262
    .line 263
    if-eqz v12, :cond_b

    .line 264
    .line 265
    invoke-interface {v12}, Lׅ/nl0;->Х()Z

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    if-nez v11, :cond_b

    .line 270
    .line 271
    invoke-interface {v12}, Lׅ/nl0;->O()J

    .line 272
    .line 273
    .line 274
    move-result-wide v11

    .line 275
    sub-long/2addr v9, v11

    .line 276
    cmp-long v11, v9, v15

    .line 277
    .line 278
    if-lez v11, :cond_b

    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_b
    :goto_3
    const/4 v11, 0x0

    .line 282
    goto/16 :goto_9

    .line 283
    .line 284
    :cond_c
    :goto_4
    iget-object v9, v2, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 285
    .line 286
    invoke-virtual {v9}, Landroid/graphics/Rect;->height()I

    .line 287
    .line 288
    .line 289
    move-result v9

    .line 290
    div-int/lit8 v9, v9, 0x5

    .line 291
    .line 292
    iget-object v10, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 293
    .line 294
    invoke-virtual {v10}, Lׅ/p9;->B()I

    .line 295
    .line 296
    .line 297
    move-result v10

    .line 298
    if-lt v1, v10, :cond_10

    .line 299
    .line 300
    iget-object v11, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 301
    .line 302
    invoke-virtual {v11}, Lׅ/p9;->А()I

    .line 303
    .line 304
    .line 305
    move-result v11

    .line 306
    if-gt v1, v11, :cond_10

    .line 307
    .line 308
    iget-object v11, v5, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 309
    .line 310
    invoke-virtual {v11, v2, v1}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 311
    .line 312
    .line 313
    move-result-object v11

    .line 314
    if-eqz v11, :cond_10

    .line 315
    .line 316
    iget-object v12, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 317
    .line 318
    iget v12, v12, Lׅ/p9;->В:I

    .line 319
    .line 320
    invoke-virtual {v11, v12}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 321
    .line 322
    .line 323
    move-result-object v11

    .line 324
    if-eqz v11, :cond_10

    .line 325
    .line 326
    invoke-virtual {v11}, Lׅ/bj0;->A()Z

    .line 327
    .line 328
    .line 329
    move-result v12

    .line 330
    if-nez v12, :cond_10

    .line 331
    .line 332
    if-nez v10, :cond_f

    .line 333
    .line 334
    iget v12, v4, Landroid/graphics/Point;->y:I

    .line 335
    .line 336
    iget v11, v11, Lׅ/bj0;->B:I

    .line 337
    .line 338
    sub-int/2addr v11, v12

    .line 339
    sub-int v13, v9, v12

    .line 340
    .line 341
    if-le v11, v13, :cond_d

    .line 342
    .line 343
    sub-int/2addr v11, v13

    .line 344
    :goto_5
    neg-int v11, v11

    .line 345
    goto :goto_6

    .line 346
    :cond_d
    if-ge v11, v13, :cond_e

    .line 347
    .line 348
    sub-int/2addr v13, v11

    .line 349
    neg-int v11, v12

    .line 350
    invoke-static {v13, v11}, Ljava/lang/Math;->min(II)I

    .line 351
    .line 352
    .line 353
    move-result v11

    .line 354
    goto :goto_6

    .line 355
    :cond_e
    const/4 v11, 0x0

    .line 356
    goto :goto_6

    .line 357
    :cond_f
    iget v11, v11, Lׅ/bj0;->B:I

    .line 358
    .line 359
    sub-int/2addr v11, v9

    .line 360
    goto :goto_5

    .line 361
    :goto_6
    const/4 v12, 0x1

    .line 362
    goto :goto_7

    .line 363
    :cond_10
    const/4 v11, 0x0

    .line 364
    const/4 v12, 0x0

    .line 365
    :goto_7
    if-nez v12, :cond_13

    .line 366
    .line 367
    if-eq v1, v10, :cond_13

    .line 368
    .line 369
    invoke-virtual {v2}, Lׅ/p62;->L()I

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    filled-new-array {v10, v1}, [I

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    invoke-virtual {v2, v7, v6, v10}, Lׅ/jo0;->D(IZ[I)V

    .line 378
    .line 379
    .line 380
    aget v2, v10, v6

    .line 381
    .line 382
    aget v3, v10, v3

    .line 383
    .line 384
    sub-int/2addr v2, v5

    .line 385
    iget v4, v4, Landroid/graphics/Point;->y:I

    .line 386
    .line 387
    sub-int/2addr v2, v4

    .line 388
    add-int/2addr v9, v2

    .line 389
    sub-int/2addr v3, v9

    .line 390
    add-int v4, v2, v3

    .line 391
    .line 392
    if-gez v4, :cond_11

    .line 393
    .line 394
    neg-int v3, v2

    .line 395
    :cond_11
    neg-int v2, v3

    .line 396
    int-to-float v2, v2

    .line 397
    if-eqz p3, :cond_12

    .line 398
    .line 399
    const/16 v3, 0x190

    .line 400
    .line 401
    goto :goto_8

    .line 402
    :cond_12
    const/4 v3, 0x0

    .line 403
    :goto_8
    invoke-virtual {v0, v8, v2, v3, v6}, Lׅ/to0;->р(FFII)V

    .line 404
    .line 405
    .line 406
    iput v1, v0, Lׅ/to0;->D:I

    .line 407
    .line 408
    return-void

    .line 409
    :cond_13
    :goto_9
    if-eqz v11, :cond_23

    .line 410
    .line 411
    if-eqz p3, :cond_14

    .line 412
    .line 413
    const/16 v3, 0x226

    .line 414
    .line 415
    goto :goto_a

    .line 416
    :cond_14
    const/4 v3, 0x0

    .line 417
    :goto_a
    if-nez v11, :cond_15

    .line 418
    .line 419
    goto/16 :goto_12

    .line 420
    .line 421
    :cond_15
    iget-object v4, v0, Lׅ/fc;->K:Lׅ/en1;

    .line 422
    .line 423
    if-eqz v4, :cond_16

    .line 424
    .line 425
    invoke-interface {v4}, Lׅ/en1;->w()V

    .line 426
    .line 427
    .line 428
    :cond_16
    if-eqz p4, :cond_22

    .line 429
    .line 430
    if-gez v11, :cond_22

    .line 431
    .line 432
    if-lez v3, :cond_22

    .line 433
    .line 434
    iget-object v2, v2, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 435
    .line 436
    iget-object v4, v0, Lׅ/to0;->v:Lׅ/so0;

    .line 437
    .line 438
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    invoke-virtual {v2, v6, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    iget-object v2, v5, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 445
    .line 446
    iget-object v5, v4, Lׅ/so0;->В:Lׅ/jo0;

    .line 447
    .line 448
    iget v7, v5, Lׅ/aj0;->H:I

    .line 449
    .line 450
    and-int/lit16 v7, v7, 0xff

    .line 451
    .line 452
    if-nez v7, :cond_17

    .line 453
    .line 454
    goto/16 :goto_10

    .line 455
    .line 456
    :cond_17
    if-gez v11, :cond_22

    .line 457
    .line 458
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 459
    .line 460
    .line 461
    move-result-wide v9

    .line 462
    invoke-static {v11}, Ljava/lang/Math;->abs(I)I

    .line 463
    .line 464
    .line 465
    move-result v7

    .line 466
    int-to-float v7, v7

    .line 467
    iget-object v12, v5, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 468
    .line 469
    invoke-virtual {v12}, Landroid/graphics/Rect;->height()I

    .line 470
    .line 471
    .line 472
    move-result v12

    .line 473
    int-to-float v12, v12

    .line 474
    div-float v12, v7, v12

    .line 475
    .line 476
    const/high16 v13, 0x3f800000    # 1.0f

    .line 477
    .line 478
    invoke-static {v12, v8, v13}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 479
    .line 480
    .line 481
    move-result v12

    .line 482
    invoke-static {v12}, Ljava/lang/Float;->isNaN(F)Z

    .line 483
    .line 484
    .line 485
    move-result v13

    .line 486
    if-nez v13, :cond_18

    .line 487
    .line 488
    invoke-static {v12}, Ljava/lang/Float;->isInfinite(F)Z

    .line 489
    .line 490
    .line 491
    move-result v13

    .line 492
    if-eqz v13, :cond_19

    .line 493
    .line 494
    :cond_18
    const/4 v12, 0x0

    .line 495
    :cond_19
    const/16 v13, 0x20

    .line 496
    .line 497
    const/4 v14, 0x4

    .line 498
    invoke-static {v13, v14, v12}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 499
    .line 500
    .line 501
    move-result v12

    .line 502
    iput v12, v4, Lׅ/so0;->X:I

    .line 503
    .line 504
    iget-wide v12, v4, Lׅ/so0;->A:J

    .line 505
    .line 506
    sub-long v12, v9, v12

    .line 507
    .line 508
    const-wide/16 v14, 0x0

    .line 509
    .line 510
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 511
    .line 512
    .line 513
    move-result-wide v12

    .line 514
    iget-object v14, v5, Lׅ/aj0;->B:Lׅ/p9;

    .line 515
    .line 516
    invoke-virtual {v14}, Lׅ/p9;->B()I

    .line 517
    .line 518
    .line 519
    move-result v14

    .line 520
    iget-object v15, v5, Lׅ/aj0;->B:Lׅ/p9;

    .line 521
    .line 522
    invoke-virtual {v15}, Lׅ/p9;->А()I

    .line 523
    .line 524
    .line 525
    move-result v15

    .line 526
    if-gt v14, v15, :cond_20

    .line 527
    .line 528
    :goto_b
    invoke-virtual {v2, v5, v14}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 529
    .line 530
    .line 531
    move-result-object v6

    .line 532
    if-nez v6, :cond_1a

    .line 533
    .line 534
    :goto_c
    move/from16 v17, v1

    .line 535
    .line 536
    move-object/from16 p1, v2

    .line 537
    .line 538
    :goto_d
    move-object/from16 p4, v5

    .line 539
    .line 540
    goto :goto_f

    .line 541
    :cond_1a
    iget-object v8, v5, Lׅ/aj0;->B:Lׅ/p9;

    .line 542
    .line 543
    iget v8, v8, Lׅ/p9;->В:I

    .line 544
    .line 545
    invoke-virtual {v6, v8}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 546
    .line 547
    .line 548
    move-result-object v6

    .line 549
    if-nez v6, :cond_1b

    .line 550
    .line 551
    goto :goto_c

    .line 552
    :cond_1b
    invoke-static {v6}, Lׅ/s21;->р(Lׅ/bj0;)Lׅ/j31;

    .line 553
    .line 554
    .line 555
    move-result-object v8

    .line 556
    move-object/from16 p1, v2

    .line 557
    .line 558
    iget-object v2, v4, Lׅ/so0;->А:Lׅ/ik0;

    .line 559
    .line 560
    iget v2, v2, Lׅ/ik0;->A:I

    .line 561
    .line 562
    if-gt v14, v2, :cond_1c

    .line 563
    .line 564
    const/4 v2, 0x0

    .line 565
    iput v2, v8, Lׅ/j31;->А:F

    .line 566
    .line 567
    sget-object v2, Lׅ/i31;->B:Lׅ/i31;

    .line 568
    .line 569
    iput-object v2, v8, Lׅ/j31;->B:Lׅ/i31;

    .line 570
    .line 571
    move/from16 v17, v1

    .line 572
    .line 573
    goto :goto_d

    .line 574
    :cond_1c
    move/from16 p3, v2

    .line 575
    .line 576
    iget-object v2, v8, Lׅ/j31;->B:Lׅ/i31;

    .line 577
    .line 578
    move-object/from16 p4, v5

    .line 579
    .line 580
    sget-object v5, Lׅ/i31;->X:Lׅ/i31;

    .line 581
    .line 582
    move/from16 v17, v1

    .line 583
    .line 584
    sget-object v1, Lׅ/i31;->A:Lׅ/i31;

    .line 585
    .line 586
    if-eq v2, v1, :cond_1e

    .line 587
    .line 588
    if-ne v2, v5, :cond_1d

    .line 589
    .line 590
    goto :goto_e

    .line 591
    :cond_1d
    iget v2, v6, Lׅ/bj0;->B:I

    .line 592
    .line 593
    int-to-float v2, v2

    .line 594
    iput v2, v8, Lׅ/j31;->х:F

    .line 595
    .line 596
    iput v2, v8, Lׅ/j31;->Х:F

    .line 597
    .line 598
    iput-object v1, v8, Lׅ/j31;->B:Lׅ/i31;

    .line 599
    .line 600
    iput v7, v8, Lׅ/j31;->А:F

    .line 601
    .line 602
    iput v3, v8, Lׅ/j31;->x:I

    .line 603
    .line 604
    goto :goto_f

    .line 605
    :cond_1e
    :goto_e
    iget v1, v8, Lׅ/j31;->Х:F

    .line 606
    .line 607
    iget v6, v8, Lׅ/j31;->х:F

    .line 608
    .line 609
    sub-float/2addr v1, v6

    .line 610
    move/from16 v18, v1

    .line 611
    .line 612
    iget v1, v8, Lׅ/j31;->А:F

    .line 613
    .line 614
    sub-float v18, v7, v18

    .line 615
    .line 616
    add-float v1, v18, v1

    .line 617
    .line 618
    iput v1, v8, Lׅ/j31;->А:F

    .line 619
    .line 620
    iput v6, v8, Lׅ/j31;->Х:F

    .line 621
    .line 622
    if-ne v2, v5, :cond_1f

    .line 623
    .line 624
    sub-int v1, v14, p3

    .line 625
    .line 626
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 627
    .line 628
    .line 629
    move-result v1

    .line 630
    iget v2, v8, Lׅ/j31;->x:I

    .line 631
    .line 632
    long-to-int v5, v12

    .line 633
    sub-int v5, v3, v5

    .line 634
    .line 635
    add-int/2addr v5, v2

    .line 636
    iput v5, v8, Lׅ/j31;->x:I

    .line 637
    .line 638
    iget v2, v4, Lׅ/so0;->X:I

    .line 639
    .line 640
    mul-int v2, v2, v1

    .line 641
    .line 642
    int-to-long v1, v2

    .line 643
    add-long/2addr v1, v9

    .line 644
    iput-wide v1, v8, Lׅ/j31;->X:J

    .line 645
    .line 646
    :cond_1f
    :goto_f
    if-eq v14, v15, :cond_21

    .line 647
    .line 648
    add-int/lit8 v14, v14, 0x1

    .line 649
    .line 650
    move-object/from16 v2, p1

    .line 651
    .line 652
    move-object/from16 v5, p4

    .line 653
    .line 654
    move/from16 v1, v17

    .line 655
    .line 656
    const/4 v8, 0x0

    .line 657
    goto/16 :goto_b

    .line 658
    .line 659
    :cond_20
    move/from16 v17, v1

    .line 660
    .line 661
    :cond_21
    iput-wide v9, v4, Lׅ/so0;->A:J

    .line 662
    .line 663
    iput v11, v4, Lׅ/so0;->х:I

    .line 664
    .line 665
    iput v3, v4, Lׅ/so0;->Х:I

    .line 666
    .line 667
    goto :goto_11

    .line 668
    :cond_22
    :goto_10
    move/from16 v17, v1

    .line 669
    .line 670
    :goto_11
    int-to-float v1, v11

    .line 671
    const/4 v2, 0x0

    .line 672
    const/4 v4, 0x0

    .line 673
    invoke-virtual {v0, v2, v1, v3, v4}, Lׅ/to0;->р(FFII)V

    .line 674
    .line 675
    .line 676
    move/from16 v1, v17

    .line 677
    .line 678
    :goto_12
    iput v1, v0, Lׅ/to0;->D:I

    .line 679
    .line 680
    return-void

    .line 681
    :cond_23
    iget-object v1, v5, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 682
    .line 683
    invoke-virtual {v1, v3, v3}, Lׅ/ej0;->р(ZZ)V

    .line 684
    .line 685
    .line 686
    :cond_24
    :goto_13
    return-void
.end method

.method public final p(FFFFLandroid/graphics/PointF;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget p1, p0, Lׅ/to0;->r:F

    .line 6
    .line 7
    sub-float p1, p4, p1

    .line 8
    .line 9
    iget p2, p0, Lׅ/to0;->s:F

    .line 10
    .line 11
    div-float/2addr p1, p2

    .line 12
    iget p3, p5, Landroid/graphics/PointF;->y:F

    .line 13
    .line 14
    sub-float/2addr p4, p3

    .line 15
    div-float/2addr p4, p2

    .line 16
    iget-boolean p2, v0, Lׅ/ql0;->B:Z

    .line 17
    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, p4}, Lׅ/ql0;->О(F)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v0, p4, p1}, Lׅ/ql0;->p(FF)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-boolean p1, v0, Lׅ/ql0;->А:Z

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/ql0;->А()V

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    iput-object p1, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 40
    .line 41
    :cond_2
    return-void

    .line 42
    :cond_3
    iput p4, p0, Lׅ/to0;->r:F

    .line 43
    .line 44
    move-object v0, p0

    .line 45
    move v1, p1

    .line 46
    move v2, p2

    .line 47
    move v3, p3

    .line 48
    move v4, p4

    .line 49
    move-object v5, p5

    .line 50
    invoke-super/range {v0 .. v5}, Lׅ/fc;->p(FFFFLandroid/graphics/PointF;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/to0;->t:Lׅ/jo0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/to0;->v:Lׅ/so0;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lׅ/so0;->A(Lׅ/ej0;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0}, Lׅ/fc;->y(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final К()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/to0;->t:Lׅ/jo0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    :cond_0
    if-ge v3, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    check-cast v4, Lׅ/li0;

    .line 19
    .line 20
    invoke-interface {v4}, Lׅ/li0;->А()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/jo0;->j0()V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p0}, Lׅ/k90;->C()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final Н(J)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/to0;->v:Lׅ/so0;

    .line 2
    .line 3
    iget-wide v1, v0, Lׅ/so0;->A:J

    .line 4
    .line 5
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    cmp-long v5, v1, v3

    .line 8
    .line 9
    if-eqz v5, :cond_0

    .line 10
    .line 11
    iput-wide p1, v0, Lׅ/so0;->A:J

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final Р(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Х(Lׅ/b22;)V
    .locals 1

    .line 1
    check-cast p1, Lׅ/en1;

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/to0;->u:Lׅ/ik0;

    .line 6
    .line 7
    invoke-virtual {p1}, Lׅ/ik0;->A()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-boolean p1, p1, Lׅ/ik0;->B:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p0, v0, p1, v0, v0}, Lׅ/to0;->b(ZZZZ)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public final о()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ql0;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 10
    .line 11
    invoke-super {p0}, Lׅ/fc;->о()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final р(FFII)V
    .locals 4

    .line 1
    iget-object p4, p0, Lׅ/to0;->t:Lׅ/jo0;

    .line 2
    .line 3
    iget-object p4, p4, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    :cond_0
    if-ge v2, v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    check-cast v3, Lׅ/li0;

    .line 20
    .line 21
    invoke-interface {v3}, Lׅ/li0;->А()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    :cond_1
    invoke-super {p0, p1, p2, p3, v1}, Lׅ/fc;->р(FFII)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final у(Lׅ/en1;Lׅ/o61;ZIFLandroid/graphics/PointF;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ql0;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eqz p3, :cond_2

    .line 15
    .line 16
    instance-of v2, v0, Lׅ/v61;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-interface {p2}, Lׅ/o61;->Х()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    int-to-float v2, v2

    .line 25
    const v3, 0x3f7c28f6    # 0.985f

    .line 26
    .line 27
    .line 28
    mul-float v2, v2, v3

    .line 29
    .line 30
    float-to-int v2, v2

    .line 31
    if-le p4, v2, :cond_2

    .line 32
    .line 33
    move-object v2, v0

    .line 34
    check-cast v2, Lׅ/v61;

    .line 35
    .line 36
    const-class v3, Lcom/maxmpz/widget/list/B;

    .line 37
    .line 38
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 39
    .line 40
    invoke-virtual {v2, v3, v1}, Lcom/maxmpz/widget/list/PowerList;->d0(Ljava/lang/Class;Z)Lׅ/ql0;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    iput-object v2, p0, Lׅ/to0;->q:Lׅ/ql0;

    .line 47
    .line 48
    instance-of p1, v0, Lׅ/qt1;

    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    check-cast v0, Lׅ/qt1;

    .line 53
    .line 54
    invoke-interface {v0}, Lׅ/qt1;->О()F

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const p2, 0x3f266666    # 0.65f

    .line 59
    .line 60
    .line 61
    mul-float p1, p1, p2

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    cmpl-float p2, p1, p2

    .line 65
    .line 66
    if-lez p2, :cond_1

    .line 67
    .line 68
    iput p1, p0, Lׅ/to0;->s:F

    .line 69
    .line 70
    :cond_1
    const/4 p1, 0x0

    .line 71
    return p1

    .line 72
    :cond_2
    move-object v2, p0

    .line 73
    move-object v3, p1

    .line 74
    move-object v4, p2

    .line 75
    move v5, p3

    .line 76
    move v6, p4

    .line 77
    move v7, p5

    .line 78
    move-object v8, p6

    .line 79
    invoke-super/range {v2 .. v8}, Lׅ/fc;->у(Lׅ/en1;Lׅ/o61;ZIFLandroid/graphics/PointF;)Z

    .line 80
    .line 81
    .line 82
    return v1
.end method
