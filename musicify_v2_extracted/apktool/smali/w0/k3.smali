.class public final synthetic Lw0/k3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:Z

.field public final synthetic L:F

.field public final synthetic a:Lw0/m3;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lm1/y0;

.field public final synthetic e:Lm1/y0;

.field public final synthetic f:Lm1/y0;

.field public final synthetic g:Lm1/y0;

.field public final synthetic h:Lm1/y0;

.field public final synthetic j:Lkotlin/jvm/internal/F;

.field public final synthetic k:Lm1/y0;

.field public final synthetic l:Lm1/y0;

.field public final synthetic x:Lm1/y0;

.field public final synthetic y:Lm1/d0;


# direct methods
.method public synthetic constructor <init>(Lw0/m3;IILm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lkotlin/jvm/internal/F;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/d0;ZF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/k3;->a:Lw0/m3;

    .line 5
    .line 6
    iput p2, p0, Lw0/k3;->b:I

    .line 7
    .line 8
    iput p3, p0, Lw0/k3;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lw0/k3;->d:Lm1/y0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/k3;->e:Lm1/y0;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/k3;->f:Lm1/y0;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/k3;->g:Lm1/y0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/k3;->h:Lm1/y0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/k3;->j:Lkotlin/jvm/internal/F;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/k3;->k:Lm1/y0;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/k3;->l:Lm1/y0;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/k3;->x:Lm1/y0;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/k3;->y:Lm1/d0;

    .line 29
    .line 30
    iput-boolean p14, p0, Lw0/k3;->H:Z

    .line 31
    .line 32
    iput p15, p0, Lw0/k3;->L:F

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lm1/y0$a;

    .line 6
    .line 7
    iget-object v2, v0, Lw0/k3;->j:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object v2, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v7, v2

    .line 12
    check-cast v7, Lm1/y0;

    .line 13
    .line 14
    iget-object v2, v0, Lw0/k3;->y:Lm1/d0;

    .line 15
    .line 16
    invoke-interface {v2}, LO1/c;->getDensity()F

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-interface {v2}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iget-object v5, v0, Lw0/k3;->a:Lw0/m3;

    .line 25
    .line 26
    iget v6, v5, Lw0/m3;->f:F

    .line 27
    .line 28
    invoke-interface {v2, v6}, LO1/c;->A1(F)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v9, 0x0

    .line 33
    iget-boolean v6, v0, Lw0/k3;->H:Z

    .line 34
    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    if-eqz v7, :cond_0

    .line 38
    .line 39
    iget v8, v7, Lm1/y0;->b:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v8, v9

    .line 43
    :goto_0
    iget-object v10, v0, Lw0/k3;->l:Lm1/y0;

    .line 44
    .line 45
    invoke-static {v1, v10, v9, v8}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 46
    .line 47
    .line 48
    iget-object v10, v0, Lw0/k3;->x:Lm1/y0;

    .line 49
    .line 50
    if-eqz v10, :cond_1

    .line 51
    .line 52
    iget v11, v10, Lm1/y0;->b:I

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v11, v9

    .line 56
    :goto_1
    iget v12, v0, Lw0/k3;->b:I

    .line 57
    .line 58
    sub-int/2addr v12, v11

    .line 59
    if-eqz v6, :cond_2

    .line 60
    .line 61
    if-eqz v7, :cond_2

    .line 62
    .line 63
    iget v11, v7, Lm1/y0;->b:I

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move v11, v9

    .line 67
    :goto_2
    sub-int/2addr v12, v11

    .line 68
    iget-object v11, v5, Lw0/m3;->e:LS/T0;

    .line 69
    .line 70
    iget v13, v11, LS/T0;->c:F

    .line 71
    .line 72
    mul-float/2addr v13, v3

    .line 73
    invoke-static {v13}, Lqi/a;->b(F)I

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    iget-object v15, v0, Lw0/k3;->d:Lm1/y0;

    .line 78
    .line 79
    const/16 p1, 0x0

    .line 80
    .line 81
    const/4 v14, 0x1

    .line 82
    const/high16 v16, 0x40000000    # 2.0f

    .line 83
    .line 84
    if-eqz v15, :cond_3

    .line 85
    .line 86
    iget v9, v15, Lm1/y0;->b:I

    .line 87
    .line 88
    sub-int v9, v12, v9

    .line 89
    .line 90
    int-to-float v9, v9

    .line 91
    div-float v9, v9, v16

    .line 92
    .line 93
    move/from16 v17, v2

    .line 94
    .line 95
    int-to-float v2, v14

    .line 96
    add-float v2, v2, p1

    .line 97
    .line 98
    mul-float/2addr v2, v9

    .line 99
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    add-int/2addr v2, v8

    .line 104
    const/4 v9, 0x0

    .line 105
    invoke-static {v1, v15, v9, v2}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_3
    move/from16 v17, v2

    .line 110
    .line 111
    :goto_3
    iget v2, v0, Lw0/k3;->c:I

    .line 112
    .line 113
    iget-object v9, v0, Lw0/k3;->e:Lm1/y0;

    .line 114
    .line 115
    if-eqz v7, :cond_e

    .line 116
    .line 117
    if-eqz v6, :cond_4

    .line 118
    .line 119
    move/from16 v18, v3

    .line 120
    .line 121
    move/from16 v19, v6

    .line 122
    .line 123
    const/4 v3, 0x0

    .line 124
    goto :goto_4

    .line 125
    :cond_4
    iget-boolean v14, v5, Lw0/m3;->b:Z

    .line 126
    .line 127
    if-eqz v14, :cond_5

    .line 128
    .line 129
    iget v14, v7, Lm1/y0;->b:I

    .line 130
    .line 131
    sub-int v14, v12, v14

    .line 132
    .line 133
    int-to-float v14, v14

    .line 134
    div-float v14, v14, v16

    .line 135
    .line 136
    move/from16 v18, v3

    .line 137
    .line 138
    move/from16 v19, v6

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    int-to-float v6, v3

    .line 142
    add-float v6, v6, p1

    .line 143
    .line 144
    mul-float/2addr v6, v14

    .line 145
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    goto :goto_4

    .line 150
    :cond_5
    move/from16 v18, v3

    .line 151
    .line 152
    move/from16 v19, v6

    .line 153
    .line 154
    move v3, v13

    .line 155
    :goto_4
    if-eqz v19, :cond_6

    .line 156
    .line 157
    const/4 v6, 0x0

    .line 158
    goto :goto_5

    .line 159
    :cond_6
    iget v6, v7, Lm1/y0;->b:I

    .line 160
    .line 161
    div-int/lit8 v6, v6, 0x2

    .line 162
    .line 163
    neg-int v6, v6

    .line 164
    :goto_5
    iget v14, v0, Lw0/k3;->L:F

    .line 165
    .line 166
    invoke-static {v14, v3, v6}, LO1/q;->n(FII)I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    iget-object v6, v5, Lw0/m3;->c:Lw0/J5$b;

    .line 171
    .line 172
    if-eqz v19, :cond_7

    .line 173
    .line 174
    invoke-static {v6}, Lx0/G0;->f(Lw0/J5;)LO0/c$b;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    iget v11, v7, Lm1/y0;->a:I

    .line 179
    .line 180
    invoke-interface {v6, v11, v2, v4}, LO0/c$b;->a(IILO1/n;)I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    move/from16 v6, p1

    .line 185
    .line 186
    invoke-virtual {v1, v7, v4, v3, v6}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 187
    .line 188
    .line 189
    goto/16 :goto_b

    .line 190
    .line 191
    :cond_7
    invoke-static {v11, v4}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 192
    .line 193
    .line 194
    move-result v19

    .line 195
    mul-float v19, v19, v18

    .line 196
    .line 197
    invoke-static {v11, v4}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 198
    .line 199
    .line 200
    move-result v11

    .line 201
    mul-float v11, v11, v18

    .line 202
    .line 203
    if-nez v15, :cond_8

    .line 204
    .line 205
    move/from16 v18, v2

    .line 206
    .line 207
    move/from16 v2, v19

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_8
    move/from16 v18, v2

    .line 211
    .line 212
    iget v2, v15, Lm1/y0;->a:I

    .line 213
    .line 214
    int-to-float v2, v2

    .line 215
    sub-float v20, v19, v17

    .line 216
    .line 217
    const/16 v21, 0x0

    .line 218
    .line 219
    cmpg-float v22, v20, v21

    .line 220
    .line 221
    if-gez v22, :cond_9

    .line 222
    .line 223
    const/16 v20, 0x0

    .line 224
    .line 225
    :cond_9
    add-float v2, v2, v20

    .line 226
    .line 227
    :goto_6
    if-nez v9, :cond_a

    .line 228
    .line 229
    move/from16 v20, v2

    .line 230
    .line 231
    move/from16 v17, v11

    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_a
    move/from16 v20, v2

    .line 235
    .line 236
    iget v2, v9, Lm1/y0;->a:I

    .line 237
    .line 238
    int-to-float v2, v2

    .line 239
    sub-float v17, v11, v17

    .line 240
    .line 241
    const/16 v21, 0x0

    .line 242
    .line 243
    cmpg-float v22, v17, v21

    .line 244
    .line 245
    if-gez v22, :cond_b

    .line 246
    .line 247
    const/16 v17, 0x0

    .line 248
    .line 249
    :cond_b
    add-float v2, v2, v17

    .line 250
    .line 251
    move/from16 v17, v2

    .line 252
    .line 253
    :goto_7
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 254
    .line 255
    if-ne v4, v2, :cond_c

    .line 256
    .line 257
    move/from16 v21, v19

    .line 258
    .line 259
    goto :goto_8

    .line 260
    :cond_c
    move/from16 v21, v11

    .line 261
    .line 262
    :goto_8
    if-ne v4, v2, :cond_d

    .line 263
    .line 264
    move/from16 v22, v20

    .line 265
    .line 266
    goto :goto_9

    .line 267
    :cond_d
    move/from16 v22, v17

    .line 268
    .line 269
    :goto_9
    invoke-static {v6}, Lx0/G0;->e(Lw0/J5$b;)LO0/c$b;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    move-object/from16 v23, v5

    .line 274
    .line 275
    iget v5, v7, Lm1/y0;->a:I

    .line 276
    .line 277
    add-float v17, v20, v17

    .line 278
    .line 279
    invoke-static/range {v17 .. v17}, Lqi/a;->b(F)I

    .line 280
    .line 281
    .line 282
    move-result v17

    .line 283
    move-object/from16 v20, v6

    .line 284
    .line 285
    sub-int v6, v18, v17

    .line 286
    .line 287
    invoke-interface {v2, v5, v6, v4}, LO0/c$b;->a(IILO1/n;)I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    int-to-float v2, v2

    .line 292
    add-float v2, v2, v22

    .line 293
    .line 294
    invoke-static/range {v20 .. v20}, Lx0/G0;->f(Lw0/J5;)LO0/c$b;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    iget v6, v7, Lm1/y0;->a:I

    .line 299
    .line 300
    add-float v19, v19, v11

    .line 301
    .line 302
    invoke-static/range {v19 .. v19}, Lqi/a;->b(F)I

    .line 303
    .line 304
    .line 305
    move-result v11

    .line 306
    sub-int v11, v18, v11

    .line 307
    .line 308
    invoke-interface {v5, v6, v11, v4}, LO0/c$b;->a(IILO1/n;)I

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    int-to-float v4, v4

    .line 313
    add-float v4, v4, v21

    .line 314
    .line 315
    invoke-static {v2, v4, v14}, LO1/q;->m(FFF)F

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    const/4 v6, 0x0

    .line 324
    invoke-virtual {v1, v7, v2, v3, v6}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 325
    .line 326
    .line 327
    :goto_a
    move v3, v8

    .line 328
    goto :goto_c

    .line 329
    :cond_e
    :goto_b
    move/from16 v18, v2

    .line 330
    .line 331
    move-object/from16 v23, v5

    .line 332
    .line 333
    goto :goto_a

    .line 334
    :goto_c
    iget-object v8, v0, Lw0/k3;->f:Lm1/y0;

    .line 335
    .line 336
    if-eqz v8, :cond_10

    .line 337
    .line 338
    if-eqz v15, :cond_f

    .line 339
    .line 340
    iget v2, v15, Lm1/y0;->a:I

    .line 341
    .line 342
    :goto_d
    move v5, v12

    .line 343
    move v6, v13

    .line 344
    move-object/from16 v4, v23

    .line 345
    .line 346
    goto :goto_e

    .line 347
    :cond_f
    const/4 v2, 0x0

    .line 348
    goto :goto_d

    .line 349
    :goto_e
    invoke-static/range {v3 .. v8}, Lw0/m3;->e(ILw0/m3;IILm1/y0;Lm1/y0;)I

    .line 350
    .line 351
    .line 352
    move-result v11

    .line 353
    invoke-static {v1, v8, v2, v11}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 354
    .line 355
    .line 356
    goto :goto_f

    .line 357
    :cond_10
    move v5, v12

    .line 358
    move v6, v13

    .line 359
    move-object/from16 v4, v23

    .line 360
    .line 361
    :goto_f
    if-eqz v15, :cond_11

    .line 362
    .line 363
    iget v2, v15, Lm1/y0;->a:I

    .line 364
    .line 365
    goto :goto_10

    .line 366
    :cond_11
    const/4 v2, 0x0

    .line 367
    :goto_10
    if-eqz v8, :cond_12

    .line 368
    .line 369
    iget v8, v8, Lm1/y0;->a:I

    .line 370
    .line 371
    goto :goto_11

    .line 372
    :cond_12
    const/4 v8, 0x0

    .line 373
    :goto_11
    add-int/2addr v2, v8

    .line 374
    iget-object v8, v0, Lw0/k3;->h:Lm1/y0;

    .line 375
    .line 376
    invoke-static/range {v3 .. v8}, Lw0/m3;->e(ILw0/m3;IILm1/y0;Lm1/y0;)I

    .line 377
    .line 378
    .line 379
    move-result v11

    .line 380
    invoke-static {v1, v8, v2, v11}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 381
    .line 382
    .line 383
    iget-object v8, v0, Lw0/k3;->k:Lm1/y0;

    .line 384
    .line 385
    if-eqz v8, :cond_13

    .line 386
    .line 387
    invoke-static/range {v3 .. v8}, Lw0/m3;->e(ILw0/m3;IILm1/y0;Lm1/y0;)I

    .line 388
    .line 389
    .line 390
    move-result v11

    .line 391
    invoke-static {v1, v8, v2, v11}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 392
    .line 393
    .line 394
    :cond_13
    iget-object v8, v0, Lw0/k3;->g:Lm1/y0;

    .line 395
    .line 396
    if-eqz v8, :cond_15

    .line 397
    .line 398
    if-eqz v9, :cond_14

    .line 399
    .line 400
    iget v0, v9, Lm1/y0;->a:I

    .line 401
    .line 402
    goto :goto_12

    .line 403
    :cond_14
    const/4 v0, 0x0

    .line 404
    :goto_12
    sub-int v2, v18, v0

    .line 405
    .line 406
    iget v0, v8, Lm1/y0;->a:I

    .line 407
    .line 408
    sub-int/2addr v2, v0

    .line 409
    invoke-static/range {v3 .. v8}, Lw0/m3;->e(ILw0/m3;IILm1/y0;Lm1/y0;)I

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    invoke-static {v1, v8, v2, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 414
    .line 415
    .line 416
    :cond_15
    if-eqz v9, :cond_16

    .line 417
    .line 418
    iget v0, v9, Lm1/y0;->a:I

    .line 419
    .line 420
    sub-int v2, v18, v0

    .line 421
    .line 422
    iget v0, v9, Lm1/y0;->b:I

    .line 423
    .line 424
    sub-int v12, v5, v0

    .line 425
    .line 426
    int-to-float v0, v12

    .line 427
    div-float v0, v0, v16

    .line 428
    .line 429
    const/4 v4, 0x1

    .line 430
    int-to-float v4, v4

    .line 431
    const/4 v6, 0x0

    .line 432
    add-float/2addr v4, v6

    .line 433
    mul-float/2addr v4, v0

    .line 434
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    add-int/2addr v0, v3

    .line 439
    invoke-static {v1, v9, v2, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 440
    .line 441
    .line 442
    :cond_16
    if-eqz v10, :cond_17

    .line 443
    .line 444
    add-int v8, v3, v5

    .line 445
    .line 446
    const/4 v9, 0x0

    .line 447
    invoke-static {v1, v10, v9, v8}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 448
    .line 449
    .line 450
    :cond_17
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 451
    .line 452
    return-object v0
.end method
