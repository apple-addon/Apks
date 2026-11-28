.class public final synthetic Lw0/M5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:Lm1/y0;

.field public final synthetic L:Lm1/y0;

.field public final synthetic M:Lm1/y0;

.field public final synthetic Q:F

.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Z

.field public final synthetic c:Lw0/O5;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Lm1/d0;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:Lm1/y0;

.field public final synthetic k:Lm1/y0;

.field public final synthetic l:Lm1/y0;

.field public final synthetic x:Lm1/y0;

.field public final synthetic y:Lm1/y0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;ZLw0/O5;IILm1/d0;IILm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/M5;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/M5;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw0/M5;->c:Lw0/O5;

    .line 9
    .line 10
    iput p4, p0, Lw0/M5;->d:I

    .line 11
    .line 12
    iput p5, p0, Lw0/M5;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lw0/M5;->f:Lm1/d0;

    .line 15
    .line 16
    iput p7, p0, Lw0/M5;->g:I

    .line 17
    .line 18
    iput p8, p0, Lw0/M5;->h:I

    .line 19
    .line 20
    iput-object p9, p0, Lw0/M5;->j:Lm1/y0;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/M5;->k:Lm1/y0;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/M5;->l:Lm1/y0;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/M5;->x:Lm1/y0;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/M5;->y:Lm1/y0;

    .line 29
    .line 30
    iput-object p14, p0, Lw0/M5;->H:Lm1/y0;

    .line 31
    .line 32
    iput-object p15, p0, Lw0/M5;->L:Lm1/y0;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lw0/M5;->M:Lm1/y0;

    .line 37
    .line 38
    move/from16 p1, p17

    .line 39
    .line 40
    iput p1, p0, Lw0/M5;->Q:F

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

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
    iget-object v2, v0, Lw0/M5;->a:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object v3, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v4, v0, Lw0/M5;->j:Lm1/y0;

    .line 12
    .line 13
    iget-object v7, v0, Lw0/M5;->c:Lw0/O5;

    .line 14
    .line 15
    iget-object v8, v0, Lw0/M5;->f:Lm1/d0;

    .line 16
    .line 17
    iget v9, v0, Lw0/M5;->g:I

    .line 18
    .line 19
    iget v10, v0, Lw0/M5;->h:I

    .line 20
    .line 21
    iget-object v11, v0, Lw0/M5;->k:Lm1/y0;

    .line 22
    .line 23
    iget-object v12, v0, Lw0/M5;->l:Lm1/y0;

    .line 24
    .line 25
    iget-object v13, v0, Lw0/M5;->x:Lm1/y0;

    .line 26
    .line 27
    iget-object v14, v0, Lw0/M5;->y:Lm1/y0;

    .line 28
    .line 29
    iget-object v15, v0, Lw0/M5;->H:Lm1/y0;

    .line 30
    .line 31
    const/16 p1, 0x0

    .line 32
    .line 33
    iget-object v5, v0, Lw0/M5;->L:Lm1/y0;

    .line 34
    .line 35
    iget-object v6, v0, Lw0/M5;->M:Lm1/y0;

    .line 36
    .line 37
    move-object/from16 v16, v3

    .line 38
    .line 39
    const/high16 v17, 0x40000000    # 2.0f

    .line 40
    .line 41
    if-eqz v16, :cond_17

    .line 42
    .line 43
    iget-boolean v3, v0, Lw0/M5;->b:Z

    .line 44
    .line 45
    move/from16 v18, v3

    .line 46
    .line 47
    iget v3, v0, Lw0/M5;->e:I

    .line 48
    .line 49
    if-eqz v18, :cond_0

    .line 50
    .line 51
    move/from16 v19, v3

    .line 52
    .line 53
    move/from16 v20, v10

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move/from16 v19, v3

    .line 58
    .line 59
    iget-boolean v3, v7, Lw0/O5;->a:Z

    .line 60
    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    move-object/from16 v3, v16

    .line 64
    .line 65
    check-cast v3, Lm1/y0;

    .line 66
    .line 67
    iget v3, v3, Lm1/y0;->b:I

    .line 68
    .line 69
    move/from16 v16, v3

    .line 70
    .line 71
    iget v3, v0, Lw0/M5;->d:I

    .line 72
    .line 73
    sub-int v3, v3, v16

    .line 74
    .line 75
    int-to-float v3, v3

    .line 76
    div-float v3, v3, v17

    .line 77
    .line 78
    move/from16 v16, v3

    .line 79
    .line 80
    move/from16 v20, v10

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    int-to-float v10, v3

    .line 84
    add-float v10, v10, p1

    .line 85
    .line 86
    mul-float v10, v10, v16

    .line 87
    .line 88
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    goto :goto_0

    .line 93
    :cond_1
    move/from16 v20, v10

    .line 94
    .line 95
    iget v3, v7, Lw0/O5;->e:F

    .line 96
    .line 97
    invoke-interface {v8, v3}, LO1/c;->x0(F)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    add-int v3, v3, v19

    .line 102
    .line 103
    :goto_0
    if-eqz v18, :cond_2

    .line 104
    .line 105
    const/4 v10, 0x0

    .line 106
    goto :goto_1

    .line 107
    :cond_2
    move/from16 v10, v19

    .line 108
    .line 109
    :goto_1
    iget-object v2, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Lm1/y0;

    .line 112
    .line 113
    if-eqz v18, :cond_3

    .line 114
    .line 115
    move-object/from16 v16, v8

    .line 116
    .line 117
    const/4 v8, 0x0

    .line 118
    goto :goto_2

    .line 119
    :cond_3
    move-object/from16 v16, v8

    .line 120
    .line 121
    iget v8, v2, Lm1/y0;->b:I

    .line 122
    .line 123
    :goto_2
    add-int v8, v19, v8

    .line 124
    .line 125
    move/from16 v19, v8

    .line 126
    .line 127
    invoke-interface/range {v16 .. v16}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    move-object/from16 v21, v15

    .line 135
    .line 136
    if-eqz v18, :cond_4

    .line 137
    .line 138
    iget v15, v2, Lm1/y0;->b:I

    .line 139
    .line 140
    :goto_3
    move-object/from16 v22, v11

    .line 141
    .line 142
    const/4 v11, 0x0

    .line 143
    goto :goto_4

    .line 144
    :cond_4
    const/4 v15, 0x0

    .line 145
    goto :goto_3

    .line 146
    :goto_4
    invoke-static {v1, v5, v11, v15}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 147
    .line 148
    .line 149
    if-eqz v6, :cond_5

    .line 150
    .line 151
    iget v5, v6, Lm1/y0;->b:I

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_5
    const/4 v5, 0x0

    .line 155
    :goto_5
    sub-int v5, v20, v5

    .line 156
    .line 157
    if-eqz v18, :cond_6

    .line 158
    .line 159
    iget v11, v2, Lm1/y0;->b:I

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_6
    const/4 v11, 0x0

    .line 163
    :goto_6
    sub-int/2addr v5, v11

    .line 164
    if-eqz v12, :cond_7

    .line 165
    .line 166
    iget v11, v12, Lm1/y0;->b:I

    .line 167
    .line 168
    sub-int v11, v5, v11

    .line 169
    .line 170
    int-to-float v11, v11

    .line 171
    div-float v11, v11, v17

    .line 172
    .line 173
    move/from16 v16, v5

    .line 174
    .line 175
    move/from16 v20, v11

    .line 176
    .line 177
    const/4 v5, 0x1

    .line 178
    int-to-float v11, v5

    .line 179
    add-float v11, v11, p1

    .line 180
    .line 181
    mul-float v11, v11, v20

    .line 182
    .line 183
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    add-int/2addr v5, v15

    .line 188
    const/4 v11, 0x0

    .line 189
    invoke-static {v1, v12, v11, v5}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 190
    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_7
    move/from16 v16, v5

    .line 194
    .line 195
    :goto_7
    iget v0, v0, Lw0/M5;->Q:F

    .line 196
    .line 197
    invoke-static {v0, v3, v10}, LO1/q;->n(FII)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    iget-object v5, v7, Lw0/O5;->b:Lw0/J5$b;

    .line 202
    .line 203
    if-eqz v18, :cond_8

    .line 204
    .line 205
    invoke-static {v5}, Lx0/G0;->f(Lw0/J5;)LO0/c$b;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iget v5, v2, Lm1/y0;->a:I

    .line 210
    .line 211
    invoke-interface {v0, v5, v9, v8}, LO0/c$b;->a(IILO1/n;)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    move/from16 v5, p1

    .line 216
    .line 217
    invoke-virtual {v1, v2, v0, v3, v5}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 218
    .line 219
    .line 220
    goto :goto_d

    .line 221
    :cond_8
    sget-object v7, LO1/n;->Ltr:LO1/n;

    .line 222
    .line 223
    if-ne v8, v7, :cond_a

    .line 224
    .line 225
    if-eqz v12, :cond_9

    .line 226
    .line 227
    iget v7, v12, Lm1/y0;->a:I

    .line 228
    .line 229
    goto :goto_8

    .line 230
    :cond_9
    const/4 v7, 0x0

    .line 231
    goto :goto_8

    .line 232
    :cond_a
    if-eqz v13, :cond_9

    .line 233
    .line 234
    iget v7, v13, Lm1/y0;->a:I

    .line 235
    .line 236
    :goto_8
    invoke-static {v5}, Lx0/G0;->e(Lw0/J5$b;)LO0/c$b;

    .line 237
    .line 238
    .line 239
    move-result-object v10

    .line 240
    iget v11, v2, Lm1/y0;->a:I

    .line 241
    .line 242
    move-object/from16 v18, v5

    .line 243
    .line 244
    if-eqz v12, :cond_b

    .line 245
    .line 246
    iget v5, v12, Lm1/y0;->a:I

    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_b
    const/4 v5, 0x0

    .line 250
    :goto_9
    sub-int v5, v9, v5

    .line 251
    .line 252
    move/from16 p0, v5

    .line 253
    .line 254
    if-eqz v13, :cond_c

    .line 255
    .line 256
    iget v5, v13, Lm1/y0;->a:I

    .line 257
    .line 258
    goto :goto_a

    .line 259
    :cond_c
    const/4 v5, 0x0

    .line 260
    :goto_a
    sub-int v5, p0, v5

    .line 261
    .line 262
    invoke-interface {v10, v11, v5, v8}, LO0/c$b;->a(IILO1/n;)I

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    add-int/2addr v5, v7

    .line 267
    invoke-static/range {v18 .. v18}, Lx0/G0;->f(Lw0/J5;)LO0/c$b;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    iget v11, v2, Lm1/y0;->a:I

    .line 272
    .line 273
    move/from16 p0, v7

    .line 274
    .line 275
    if-eqz v12, :cond_d

    .line 276
    .line 277
    iget v7, v12, Lm1/y0;->a:I

    .line 278
    .line 279
    goto :goto_b

    .line 280
    :cond_d
    const/4 v7, 0x0

    .line 281
    :goto_b
    sub-int v7, v9, v7

    .line 282
    .line 283
    move/from16 v18, v7

    .line 284
    .line 285
    if-eqz v13, :cond_e

    .line 286
    .line 287
    iget v7, v13, Lm1/y0;->a:I

    .line 288
    .line 289
    goto :goto_c

    .line 290
    :cond_e
    const/4 v7, 0x0

    .line 291
    :goto_c
    sub-int v7, v18, v7

    .line 292
    .line 293
    invoke-interface {v10, v11, v7, v8}, LO0/c$b;->a(IILO1/n;)I

    .line 294
    .line 295
    .line 296
    move-result v7

    .line 297
    add-int v7, v7, p0

    .line 298
    .line 299
    invoke-static {v0, v5, v7}, LO1/q;->n(FII)I

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    const/4 v5, 0x0

    .line 304
    invoke-virtual {v1, v2, v0, v3, v5}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 305
    .line 306
    .line 307
    :goto_d
    if-eqz v14, :cond_10

    .line 308
    .line 309
    if-eqz v12, :cond_f

    .line 310
    .line 311
    iget v0, v12, Lm1/y0;->a:I

    .line 312
    .line 313
    goto :goto_e

    .line 314
    :cond_f
    const/4 v0, 0x0

    .line 315
    :goto_e
    add-int v8, v15, v19

    .line 316
    .line 317
    invoke-static {v1, v14, v0, v8}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 318
    .line 319
    .line 320
    :cond_10
    if-eqz v12, :cond_11

    .line 321
    .line 322
    iget v0, v12, Lm1/y0;->a:I

    .line 323
    .line 324
    goto :goto_f

    .line 325
    :cond_11
    const/4 v0, 0x0

    .line 326
    :goto_f
    if-eqz v14, :cond_12

    .line 327
    .line 328
    iget v2, v14, Lm1/y0;->a:I

    .line 329
    .line 330
    goto :goto_10

    .line 331
    :cond_12
    const/4 v2, 0x0

    .line 332
    :goto_10
    add-int/2addr v0, v2

    .line 333
    add-int v8, v15, v19

    .line 334
    .line 335
    invoke-static {v1, v4, v0, v8}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 336
    .line 337
    .line 338
    if-eqz v22, :cond_13

    .line 339
    .line 340
    move-object/from16 v2, v22

    .line 341
    .line 342
    invoke-static {v1, v2, v0, v8}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 343
    .line 344
    .line 345
    :cond_13
    if-eqz v21, :cond_15

    .line 346
    .line 347
    if-eqz v13, :cond_14

    .line 348
    .line 349
    iget v0, v13, Lm1/y0;->a:I

    .line 350
    .line 351
    goto :goto_11

    .line 352
    :cond_14
    const/4 v0, 0x0

    .line 353
    :goto_11
    sub-int v0, v9, v0

    .line 354
    .line 355
    move-object/from16 v3, v21

    .line 356
    .line 357
    iget v2, v3, Lm1/y0;->a:I

    .line 358
    .line 359
    sub-int/2addr v0, v2

    .line 360
    invoke-static {v1, v3, v0, v8}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 361
    .line 362
    .line 363
    :cond_15
    if-eqz v13, :cond_16

    .line 364
    .line 365
    iget v0, v13, Lm1/y0;->a:I

    .line 366
    .line 367
    sub-int/2addr v9, v0

    .line 368
    iget v0, v13, Lm1/y0;->b:I

    .line 369
    .line 370
    sub-int v5, v16, v0

    .line 371
    .line 372
    int-to-float v0, v5

    .line 373
    div-float v0, v0, v17

    .line 374
    .line 375
    const/4 v3, 0x1

    .line 376
    int-to-float v2, v3

    .line 377
    const/4 v5, 0x0

    .line 378
    add-float/2addr v2, v5

    .line 379
    mul-float/2addr v2, v0

    .line 380
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    add-int/2addr v0, v15

    .line 385
    invoke-static {v1, v13, v9, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 386
    .line 387
    .line 388
    :cond_16
    if-eqz v6, :cond_22

    .line 389
    .line 390
    add-int v15, v15, v16

    .line 391
    .line 392
    const/4 v11, 0x0

    .line 393
    invoke-static {v1, v6, v11, v15}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 394
    .line 395
    .line 396
    goto/16 :goto_17

    .line 397
    .line 398
    :cond_17
    move-object/from16 v16, v8

    .line 399
    .line 400
    move/from16 v20, v10

    .line 401
    .line 402
    move-object v2, v11

    .line 403
    move-object v3, v15

    .line 404
    invoke-interface/range {v16 .. v16}, LO1/c;->getDensity()F

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    const-wide/16 v10, 0x0

    .line 412
    .line 413
    invoke-static {v1, v5, v10, v11}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 414
    .line 415
    .line 416
    if-eqz v6, :cond_18

    .line 417
    .line 418
    iget v5, v6, Lm1/y0;->b:I

    .line 419
    .line 420
    goto :goto_12

    .line 421
    :cond_18
    const/4 v5, 0x0

    .line 422
    :goto_12
    sub-int v10, v20, v5

    .line 423
    .line 424
    iget-object v5, v7, Lw0/O5;->d:LS/T0;

    .line 425
    .line 426
    iget v5, v5, LS/T0;->c:F

    .line 427
    .line 428
    mul-float/2addr v5, v0

    .line 429
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    if-eqz v12, :cond_19

    .line 434
    .line 435
    iget v5, v12, Lm1/y0;->b:I

    .line 436
    .line 437
    sub-int v5, v10, v5

    .line 438
    .line 439
    int-to-float v5, v5

    .line 440
    div-float v5, v5, v17

    .line 441
    .line 442
    const/4 v8, 0x1

    .line 443
    int-to-float v11, v8

    .line 444
    const/4 v8, 0x0

    .line 445
    add-float/2addr v11, v8

    .line 446
    mul-float/2addr v11, v5

    .line 447
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 448
    .line 449
    .line 450
    move-result v5

    .line 451
    const/4 v11, 0x0

    .line 452
    invoke-static {v1, v12, v11, v5}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 453
    .line 454
    .line 455
    :cond_19
    if-eqz v14, :cond_1b

    .line 456
    .line 457
    if-eqz v12, :cond_1a

    .line 458
    .line 459
    iget v11, v12, Lm1/y0;->a:I

    .line 460
    .line 461
    goto :goto_13

    .line 462
    :cond_1a
    const/4 v11, 0x0

    .line 463
    :goto_13
    invoke-static {v7, v10, v0, v14}, Lw0/O5;->d(Lw0/O5;IILm1/y0;)I

    .line 464
    .line 465
    .line 466
    move-result v5

    .line 467
    invoke-static {v1, v14, v11, v5}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 468
    .line 469
    .line 470
    :cond_1b
    if-eqz v12, :cond_1c

    .line 471
    .line 472
    iget v11, v12, Lm1/y0;->a:I

    .line 473
    .line 474
    goto :goto_14

    .line 475
    :cond_1c
    const/4 v11, 0x0

    .line 476
    :goto_14
    if-eqz v14, :cond_1d

    .line 477
    .line 478
    iget v5, v14, Lm1/y0;->a:I

    .line 479
    .line 480
    goto :goto_15

    .line 481
    :cond_1d
    const/4 v5, 0x0

    .line 482
    :goto_15
    add-int/2addr v11, v5

    .line 483
    invoke-static {v7, v10, v0, v4}, Lw0/O5;->d(Lw0/O5;IILm1/y0;)I

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    invoke-static {v1, v4, v11, v5}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 488
    .line 489
    .line 490
    if-eqz v2, :cond_1e

    .line 491
    .line 492
    invoke-static {v7, v10, v0, v2}, Lw0/O5;->d(Lw0/O5;IILm1/y0;)I

    .line 493
    .line 494
    .line 495
    move-result v4

    .line 496
    invoke-static {v1, v2, v11, v4}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 497
    .line 498
    .line 499
    :cond_1e
    if-eqz v3, :cond_20

    .line 500
    .line 501
    if-eqz v13, :cond_1f

    .line 502
    .line 503
    iget v11, v13, Lm1/y0;->a:I

    .line 504
    .line 505
    goto :goto_16

    .line 506
    :cond_1f
    const/4 v11, 0x0

    .line 507
    :goto_16
    sub-int v2, v9, v11

    .line 508
    .line 509
    iget v4, v3, Lm1/y0;->a:I

    .line 510
    .line 511
    sub-int/2addr v2, v4

    .line 512
    invoke-static {v7, v10, v0, v3}, Lw0/O5;->d(Lw0/O5;IILm1/y0;)I

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    invoke-static {v1, v3, v2, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 517
    .line 518
    .line 519
    :cond_20
    if-eqz v13, :cond_21

    .line 520
    .line 521
    iget v0, v13, Lm1/y0;->a:I

    .line 522
    .line 523
    sub-int/2addr v9, v0

    .line 524
    iget v0, v13, Lm1/y0;->b:I

    .line 525
    .line 526
    sub-int v0, v10, v0

    .line 527
    .line 528
    int-to-float v0, v0

    .line 529
    div-float v0, v0, v17

    .line 530
    .line 531
    const/4 v3, 0x1

    .line 532
    int-to-float v2, v3

    .line 533
    const/4 v5, 0x0

    .line 534
    add-float/2addr v2, v5

    .line 535
    mul-float/2addr v2, v0

    .line 536
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 537
    .line 538
    .line 539
    move-result v0

    .line 540
    invoke-static {v1, v13, v9, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 541
    .line 542
    .line 543
    :cond_21
    if-eqz v6, :cond_22

    .line 544
    .line 545
    const/4 v11, 0x0

    .line 546
    invoke-static {v1, v6, v11, v10}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 547
    .line 548
    .line 549
    :cond_22
    :goto_17
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 550
    .line 551
    return-object v0
.end method
