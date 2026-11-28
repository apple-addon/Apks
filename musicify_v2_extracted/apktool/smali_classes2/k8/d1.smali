.class public final Lk8/d1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;ZLoi/a;ZLoi/l;Lz0/n;I)V
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;Z",
            "Loi/l<",
            "-",
            "LU0/d;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p6

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v7, "filterLabel"

    .line 13
    .line 14
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v7, "onShowPicker"

    .line 18
    .line 19
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v7, "onPositioned"

    .line 23
    .line 24
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const v7, -0x7ed81ab8

    .line 28
    .line 29
    .line 30
    move-object/from16 v8, p5

    .line 31
    .line 32
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    and-int/lit8 v8, v6, 0x6

    .line 37
    .line 38
    if-nez v8, :cond_1

    .line 39
    .line 40
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_0

    .line 45
    .line 46
    const/4 v8, 0x4

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v8, 0x2

    .line 49
    :goto_0
    or-int/2addr v8, v6

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v8, v6

    .line 52
    :goto_1
    and-int/lit8 v9, v6, 0x30

    .line 53
    .line 54
    if-nez v9, :cond_3

    .line 55
    .line 56
    move/from16 v9, p1

    .line 57
    .line 58
    invoke-virtual {v7, v9}, Lz0/q;->c(Z)Z

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    if-eqz v10, :cond_2

    .line 63
    .line 64
    const/16 v10, 0x20

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/16 v10, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v8, v10

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    move/from16 v9, p1

    .line 72
    .line 73
    :goto_3
    and-int/lit16 v10, v6, 0x180

    .line 74
    .line 75
    if-nez v10, :cond_5

    .line 76
    .line 77
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    if-eqz v10, :cond_4

    .line 82
    .line 83
    const/16 v10, 0x100

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_4
    const/16 v10, 0x80

    .line 87
    .line 88
    :goto_4
    or-int/2addr v8, v10

    .line 89
    :cond_5
    and-int/lit16 v10, v6, 0xc00

    .line 90
    .line 91
    if-nez v10, :cond_7

    .line 92
    .line 93
    invoke-virtual {v7, v4}, Lz0/q;->c(Z)Z

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    if-eqz v10, :cond_6

    .line 98
    .line 99
    const/16 v10, 0x800

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_6
    const/16 v10, 0x400

    .line 103
    .line 104
    :goto_5
    or-int/2addr v8, v10

    .line 105
    :cond_7
    and-int/lit16 v10, v6, 0x6000

    .line 106
    .line 107
    const/16 v12, 0x4000

    .line 108
    .line 109
    if-nez v10, :cond_9

    .line 110
    .line 111
    invoke-virtual {v7, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-eqz v10, :cond_8

    .line 116
    .line 117
    move v10, v12

    .line 118
    goto :goto_6

    .line 119
    :cond_8
    const/16 v10, 0x2000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v8, v10

    .line 122
    :cond_9
    and-int/lit16 v10, v8, 0x2493

    .line 123
    .line 124
    const/16 v13, 0x2492

    .line 125
    .line 126
    if-ne v10, v13, :cond_b

    .line 127
    .line 128
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 129
    .line 130
    .line 131
    move-result v10

    .line 132
    if-nez v10, :cond_a

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_a
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 136
    .line 137
    .line 138
    move-object/from16 v18, v7

    .line 139
    .line 140
    goto/16 :goto_c

    .line 141
    .line 142
    :cond_b
    :goto_7
    sget-object v10, LRb/n;->i:Lz0/E1;

    .line 143
    .line 144
    invoke-virtual {v7, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    check-cast v10, LN8/q;

    .line 149
    .line 150
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 151
    .line 152
    const-string v14, "concert_hub_location_filter_chip"

    .line 153
    .line 154
    invoke-static {v13, v14, v7}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    const v14, 0x4f3ce8a1

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7, v14}, Lz0/q;->P(I)V

    .line 162
    .line 163
    .line 164
    const v22, 0xe000

    .line 165
    .line 166
    .line 167
    and-int v14, v8, v22

    .line 168
    .line 169
    const/4 v15, 0x1

    .line 170
    if-ne v14, v12, :cond_c

    .line 171
    .line 172
    move v12, v15

    .line 173
    goto :goto_8

    .line 174
    :cond_c
    move v12, v2

    .line 175
    :goto_8
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 180
    .line 181
    if-nez v12, :cond_d

    .line 182
    .line 183
    if-ne v14, v0, :cond_e

    .line 184
    .line 185
    :cond_d
    new-instance v14, Lk8/b1;

    .line 186
    .line 187
    invoke-direct {v14, v5, v2}, Lk8/b1;-><init>(Loi/l;I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v7, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_e
    check-cast v14, Loi/l;

    .line 194
    .line 195
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    invoke-static {v13, v14}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v24

    .line 202
    sget v12, Lw0/G1;->a:F

    .line 203
    .line 204
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 205
    .line 206
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v13

    .line 210
    check-cast v13, Lbc/a;

    .line 211
    .line 212
    iget-wide v13, v13, Lbc/a;->l:J

    .line 213
    .line 214
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v16

    .line 218
    move-object/from16 v11, v16

    .line 219
    .line 220
    check-cast v11, Lbc/a;

    .line 221
    .line 222
    iget-wide v2, v11, Lbc/a;->l:J

    .line 223
    .line 224
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v11

    .line 228
    check-cast v11, Lbc/a;

    .line 229
    .line 230
    move-wide/from16 v18, v2

    .line 231
    .line 232
    iget-wide v2, v11, Lbc/a;->J:J

    .line 233
    .line 234
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    check-cast v11, Lbc/a;

    .line 239
    .line 240
    move-wide/from16 v16, v2

    .line 241
    .line 242
    iget-wide v2, v11, Lbc/a;->p:J

    .line 243
    .line 244
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v11

    .line 248
    check-cast v11, Lbc/a;

    .line 249
    .line 250
    iget-wide v11, v11, Lbc/a;->z:J

    .line 251
    .line 252
    const/16 v21, 0x97c

    .line 253
    .line 254
    move-wide/from16 v25, v11

    .line 255
    .line 256
    move v11, v15

    .line 257
    move-wide/from16 v27, v16

    .line 258
    .line 259
    move-wide/from16 v16, v13

    .line 260
    .line 261
    move-wide/from16 v14, v27

    .line 262
    .line 263
    const-wide/16 v12, 0x0

    .line 264
    .line 265
    move-object/from16 v20, v7

    .line 266
    .line 267
    move v7, v8

    .line 268
    move-wide v8, v2

    .line 269
    move-object v2, v10

    .line 270
    move-wide/from16 v10, v25

    .line 271
    .line 272
    const/16 v3, 0x100

    .line 273
    .line 274
    invoke-static/range {v8 .. v21}, Lw0/G1;->a(JJJJJJLz0/n;I)Lw0/V3;

    .line 275
    .line 276
    .line 277
    move-result-object v15

    .line 278
    move-object/from16 v8, v20

    .line 279
    .line 280
    sget-object v9, LRb/n;->f:Lz0/E1;

    .line 281
    .line 282
    invoke-virtual {v8, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    check-cast v9, Lbc/f;

    .line 287
    .line 288
    iget-object v14, v9, Lbc/f;->k:La0/g;

    .line 289
    .line 290
    const v9, 0x4f3d0667

    .line 291
    .line 292
    .line 293
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 294
    .line 295
    .line 296
    and-int/lit16 v9, v7, 0x380

    .line 297
    .line 298
    if-ne v9, v3, :cond_f

    .line 299
    .line 300
    const/4 v3, 0x1

    .line 301
    goto :goto_9

    .line 302
    :cond_f
    const/4 v3, 0x0

    .line 303
    :goto_9
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v9

    .line 307
    or-int/2addr v3, v9

    .line 308
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v9

    .line 312
    if-nez v3, :cond_11

    .line 313
    .line 314
    if-ne v9, v0, :cond_10

    .line 315
    .line 316
    goto :goto_a

    .line 317
    :cond_10
    move-object/from16 v3, p2

    .line 318
    .line 319
    goto :goto_b

    .line 320
    :cond_11
    :goto_a
    new-instance v9, LXa/a;

    .line 321
    .line 322
    move-object/from16 v3, p2

    .line 323
    .line 324
    const/4 v0, 0x3

    .line 325
    invoke-direct {v9, v3, v0, v2}, LXa/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    :goto_b
    check-cast v9, Loi/a;

    .line 332
    .line 333
    const/4 v0, 0x0

    .line 334
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 335
    .line 336
    .line 337
    new-instance v0, Lk8/d1$a;

    .line 338
    .line 339
    invoke-direct {v0, v1}, Lk8/d1$a;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    const v2, -0x65c2ce8b

    .line 343
    .line 344
    .line 345
    const/4 v11, 0x1

    .line 346
    invoke-static {v2, v11, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 347
    .line 348
    .line 349
    move-result-object v10

    .line 350
    new-instance v0, Lk8/d1$b;

    .line 351
    .line 352
    invoke-direct {v0, v4}, Lk8/d1$b;-><init>(Z)V

    .line 353
    .line 354
    .line 355
    const v2, 0x22795a12

    .line 356
    .line 357
    .line 358
    invoke-static {v2, v11, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 359
    .line 360
    .line 361
    move-result-object v13

    .line 362
    const/16 v23, 0x3

    .line 363
    .line 364
    shr-int/lit8 v0, v7, 0x3

    .line 365
    .line 366
    and-int/lit8 v0, v0, 0xe

    .line 367
    .line 368
    const v2, 0x30180

    .line 369
    .line 370
    .line 371
    or-int/2addr v0, v2

    .line 372
    shl-int/lit8 v2, v7, 0x9

    .line 373
    .line 374
    and-int v2, v2, v22

    .line 375
    .line 376
    or-int v19, v0, v2

    .line 377
    .line 378
    const/16 v16, 0x0

    .line 379
    .line 380
    const/16 v17, 0x0

    .line 381
    .line 382
    const/16 v20, 0xe40

    .line 383
    .line 384
    move/from16 v12, p1

    .line 385
    .line 386
    move-object/from16 v18, v8

    .line 387
    .line 388
    move-object/from16 v11, v24

    .line 389
    .line 390
    move/from16 v8, p1

    .line 391
    .line 392
    invoke-static/range {v8 .. v20}, Lw0/l0;->b(ZLoi/a;LH0/h;LO0/i;ZLH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;Lz0/n;II)V

    .line 393
    .line 394
    .line 395
    :goto_c
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    if-eqz v7, :cond_12

    .line 400
    .line 401
    new-instance v0, Lk8/c1;

    .line 402
    .line 403
    move/from16 v2, p1

    .line 404
    .line 405
    invoke-direct/range {v0 .. v6}, Lk8/c1;-><init>(Ljava/lang/String;ZLoi/a;ZLoi/l;I)V

    .line 406
    .line 407
    .line 408
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 409
    .line 410
    :cond_12
    return-void
.end method
