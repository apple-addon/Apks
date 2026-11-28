.class public final LSb/f6;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JLjava/lang/String;Loi/a;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v5, p4

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    const-string v2, "onClick"

    .line 6
    .line 7
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x7fd42cb9

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p5

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v11

    .line 19
    move-object/from16 v12, p0

    .line 20
    .line 21
    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x2

    .line 30
    :goto_0
    or-int v2, p6, v2

    .line 31
    .line 32
    move-wide/from16 v9, p1

    .line 33
    .line 34
    invoke-virtual {v11, v9, v10}, Lz0/q;->f(J)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    const/16 v3, 0x20

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v3, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v2, v3

    .line 46
    or-int/lit16 v2, v2, 0x80

    .line 47
    .line 48
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/16 v4, 0x800

    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    move v3, v4

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/16 v3, 0x400

    .line 59
    .line 60
    :goto_2
    or-int/2addr v2, v3

    .line 61
    and-int/lit16 v3, v2, 0x493

    .line 62
    .line 63
    const/16 v6, 0x492

    .line 64
    .line 65
    if-ne v3, v6, :cond_4

    .line 66
    .line 67
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_3

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 75
    .line 76
    .line 77
    move-object/from16 v4, p3

    .line 78
    .line 79
    goto/16 :goto_9

    .line 80
    .line 81
    :cond_4
    :goto_3
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 82
    .line 83
    .line 84
    and-int/lit8 v3, p6, 0x1

    .line 85
    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_5

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_5
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    and-int/lit16 v2, v2, -0x381

    .line 99
    .line 100
    move-object/from16 v3, p3

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_6
    :goto_4
    const v3, 0x7f140251

    .line 104
    .line 105
    .line 106
    invoke-static {v11, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    and-int/lit16 v2, v2, -0x381

    .line 111
    .line 112
    :goto_5
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 113
    .line 114
    .line 115
    const v6, 0x7b0b730f

    .line 116
    .line 117
    .line 118
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 126
    .line 127
    if-ne v6, v7, :cond_7

    .line 128
    .line 129
    invoke-static {v11}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    :cond_7
    move-object v13, v6

    .line 134
    check-cast v13, LQ/k;

    .line 135
    .line 136
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 137
    .line 138
    .line 139
    const v6, 0x7b0b7d29

    .line 140
    .line 141
    .line 142
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 143
    .line 144
    .line 145
    and-int/lit16 v6, v2, 0x1c00

    .line 146
    .line 147
    if-ne v6, v4, :cond_8

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_8
    move v0, v1

    .line 151
    :goto_6
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    if-nez v0, :cond_9

    .line 156
    .line 157
    if-ne v4, v7, :cond_a

    .line 158
    .line 159
    :cond_9
    new-instance v4, LSb/c6;

    .line 160
    .line 161
    invoke-direct {v4, v1, v5}, LSb/c6;-><init>(ILoi/a;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :cond_a
    move-object/from16 v17, v4

    .line 168
    .line 169
    check-cast v17, Loi/a;

    .line 170
    .line 171
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 172
    .line 173
    .line 174
    const/4 v15, 0x0

    .line 175
    const/16 v16, 0x0

    .line 176
    .line 177
    const/4 v14, 0x0

    .line 178
    const/16 v18, 0x1c

    .line 179
    .line 180
    invoke-static/range {v12 .. v18}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    const v4, 0x7b0b83ff

    .line 185
    .line 186
    .line 187
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    if-nez v4, :cond_b

    .line 199
    .line 200
    if-ne v6, v7, :cond_c

    .line 201
    .line 202
    :cond_b
    new-instance v6, LSb/d6;

    .line 203
    .line 204
    invoke-direct {v6, v3, v1}, LSb/d6;-><init>(Ljava/lang/String;I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    :cond_c
    check-cast v6, Loi/l;

    .line 211
    .line 212
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 213
    .line 214
    .line 215
    invoke-static {v0, v1, v6}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v8

    .line 219
    sget-object v0, Ls0/e;->a:Lb1/d;

    .line 220
    .line 221
    if-eqz v0, :cond_d

    .line 222
    .line 223
    :goto_7
    move-object v6, v0

    .line 224
    goto/16 :goto_8

    .line 225
    .line 226
    :cond_d
    new-instance v12, Lb1/d$a;

    .line 227
    .line 228
    const-wide/16 v18, 0x0

    .line 229
    .line 230
    const/16 v22, 0x60

    .line 231
    .line 232
    const-string v13, "Filled.MoreVert"

    .line 233
    .line 234
    const/high16 v14, 0x41c00000    # 24.0f

    .line 235
    .line 236
    const/high16 v15, 0x41c00000    # 24.0f

    .line 237
    .line 238
    const/high16 v16, 0x41c00000    # 24.0f

    .line 239
    .line 240
    const/high16 v17, 0x41c00000    # 24.0f

    .line 241
    .line 242
    const/16 v20, 0x0

    .line 243
    .line 244
    const/16 v21, 0x0

    .line 245
    .line 246
    invoke-direct/range {v12 .. v22}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 247
    .line 248
    .line 249
    sget v0, Lb1/l;->a:I

    .line 250
    .line 251
    new-instance v0, LV0/i0;

    .line 252
    .line 253
    sget-wide v6, LV0/y;->b:J

    .line 254
    .line 255
    invoke-direct {v0, v6, v7}, LV0/i0;-><init>(J)V

    .line 256
    .line 257
    .line 258
    new-instance v13, Lb1/e;

    .line 259
    .line 260
    invoke-direct {v13}, Lb1/e;-><init>()V

    .line 261
    .line 262
    .line 263
    const/high16 v1, 0x41000000    # 8.0f

    .line 264
    .line 265
    const/high16 v4, 0x41400000    # 12.0f

    .line 266
    .line 267
    invoke-virtual {v13, v4, v1}, Lb1/e;->f(FF)V

    .line 268
    .line 269
    .line 270
    const/high16 v18, 0x40000000    # 2.0f

    .line 271
    .line 272
    const/high16 v19, -0x40000000    # -2.0f

    .line 273
    .line 274
    const v14, 0x3f8ccccd    # 1.1f

    .line 275
    .line 276
    .line 277
    const/4 v15, 0x0

    .line 278
    const/high16 v16, 0x40000000    # 2.0f

    .line 279
    .line 280
    const v17, -0x4099999a    # -0.9f

    .line 281
    .line 282
    .line 283
    invoke-virtual/range {v13 .. v19}, Lb1/e;->b(FFFFFF)V

    .line 284
    .line 285
    .line 286
    const v1, -0x4099999a    # -0.9f

    .line 287
    .line 288
    .line 289
    const/high16 v6, -0x40000000    # -2.0f

    .line 290
    .line 291
    invoke-virtual {v13, v1, v6, v6, v6}, Lb1/e;->h(FFFF)V

    .line 292
    .line 293
    .line 294
    const v7, 0x3f666666    # 0.9f

    .line 295
    .line 296
    .line 297
    const/high16 v14, 0x40000000    # 2.0f

    .line 298
    .line 299
    invoke-virtual {v13, v6, v7, v6, v14}, Lb1/e;->h(FFFF)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v13, v7, v14, v14, v14}, Lb1/e;->h(FFFF)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v13}, Lb1/e;->a()V

    .line 306
    .line 307
    .line 308
    const/high16 v15, 0x41200000    # 10.0f

    .line 309
    .line 310
    invoke-virtual {v13, v4, v15}, Lb1/e;->f(FF)V

    .line 311
    .line 312
    .line 313
    const/high16 v18, -0x40000000    # -2.0f

    .line 314
    .line 315
    const/high16 v19, 0x40000000    # 2.0f

    .line 316
    .line 317
    move v15, v14

    .line 318
    const v14, -0x40733333    # -1.1f

    .line 319
    .line 320
    .line 321
    move/from16 v16, v15

    .line 322
    .line 323
    const/4 v15, 0x0

    .line 324
    move/from16 v17, v16

    .line 325
    .line 326
    const/high16 v16, -0x40000000    # -2.0f

    .line 327
    .line 328
    move/from16 v20, v17

    .line 329
    .line 330
    const v17, 0x3f666666    # 0.9f

    .line 331
    .line 332
    .line 333
    move/from16 v4, v20

    .line 334
    .line 335
    invoke-virtual/range {v13 .. v19}, Lb1/e;->b(FFFFFF)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v13, v7, v4, v4, v4}, Lb1/e;->h(FFFF)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v13, v4, v1, v4, v6}, Lb1/e;->h(FFFF)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v13, v1, v6, v6, v6}, Lb1/e;->h(FFFF)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v13}, Lb1/e;->a()V

    .line 348
    .line 349
    .line 350
    const/high16 v14, 0x41800000    # 16.0f

    .line 351
    .line 352
    const/high16 v15, 0x41400000    # 12.0f

    .line 353
    .line 354
    invoke-virtual {v13, v15, v14}, Lb1/e;->f(FF)V

    .line 355
    .line 356
    .line 357
    const v14, -0x40733333    # -1.1f

    .line 358
    .line 359
    .line 360
    const/4 v15, 0x0

    .line 361
    invoke-virtual/range {v13 .. v19}, Lb1/e;->b(FFFFFF)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v13, v7, v4, v4, v4}, Lb1/e;->h(FFFF)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v13, v4, v1, v4, v6}, Lb1/e;->h(FFFF)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v13, v1, v6, v6, v6}, Lb1/e;->h(FFFF)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v13}, Lb1/e;->a()V

    .line 374
    .line 375
    .line 376
    iget-object v1, v13, Lb1/e;->a:Ljava/util/ArrayList;

    .line 377
    .line 378
    invoke-static {v12, v1, v0}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v12}, Lb1/d$a;->b()Lb1/d;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    sput-object v0, Ls0/e;->a:Lb1/d;

    .line 386
    .line 387
    goto/16 :goto_7

    .line 388
    .line 389
    :goto_8
    shl-int/lit8 v0, v2, 0x6

    .line 390
    .line 391
    and-int/lit16 v0, v0, 0x1c00

    .line 392
    .line 393
    or-int/lit8 v12, v0, 0x30

    .line 394
    .line 395
    const/4 v13, 0x0

    .line 396
    const/4 v7, 0x0

    .line 397
    invoke-static/range {v6 .. v13}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 398
    .line 399
    .line 400
    move-object v4, v3

    .line 401
    :goto_9
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    if-eqz v7, :cond_e

    .line 406
    .line 407
    new-instance v0, LSb/e6;

    .line 408
    .line 409
    move-object/from16 v1, p0

    .line 410
    .line 411
    move-wide/from16 v2, p1

    .line 412
    .line 413
    move/from16 v6, p6

    .line 414
    .line 415
    invoke-direct/range {v0 .. v6}, LSb/e6;-><init>(LO0/i;JLjava/lang/String;Loi/a;I)V

    .line 416
    .line 417
    .line 418
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 419
    .line 420
    :cond_e
    return-void
.end method
