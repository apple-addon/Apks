.class public final LSb/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LU0/d;Loi/a;Ljava/lang/String;Ljava/lang/String;LO0/i;LSb/U4;LV0/y;LO1/h;La0/g;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move/from16 v1, p10

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const v4, 0x7f0804f4

    .line 9
    .line 10
    .line 11
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const-string v5, "onDismiss"

    .line 16
    .line 17
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const v5, -0x42a29f8c

    .line 21
    .line 22
    .line 23
    move-object/from16 v6, p9

    .line 24
    .line 25
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    and-int/lit8 v6, v1, 0x6

    .line 30
    .line 31
    move-object/from16 v7, p0

    .line 32
    .line 33
    if-nez v6, :cond_1

    .line 34
    .line 35
    invoke-virtual {v5, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    const/4 v6, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v6, 0x2

    .line 44
    :goto_0
    or-int/2addr v6, v1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v6, v1

    .line 47
    :goto_1
    and-int/lit8 v8, v1, 0x30

    .line 48
    .line 49
    if-nez v8, :cond_3

    .line 50
    .line 51
    invoke-virtual {v5, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-eqz v8, :cond_2

    .line 56
    .line 57
    const/16 v8, 0x20

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v8, 0x10

    .line 61
    .line 62
    :goto_2
    or-int/2addr v6, v8

    .line 63
    :cond_3
    and-int/lit16 v8, v1, 0x180

    .line 64
    .line 65
    if-nez v8, :cond_5

    .line 66
    .line 67
    move-object/from16 v8, p2

    .line 68
    .line 69
    invoke-virtual {v5, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    if-eqz v9, :cond_4

    .line 74
    .line 75
    const/16 v9, 0x100

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    const/16 v9, 0x80

    .line 79
    .line 80
    :goto_3
    or-int/2addr v6, v9

    .line 81
    goto :goto_4

    .line 82
    :cond_5
    move-object/from16 v8, p2

    .line 83
    .line 84
    :goto_4
    and-int/lit16 v9, v1, 0xc00

    .line 85
    .line 86
    if-nez v9, :cond_7

    .line 87
    .line 88
    move-object/from16 v9, p3

    .line 89
    .line 90
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-eqz v10, :cond_6

    .line 95
    .line 96
    const/16 v10, 0x800

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_6
    const/16 v10, 0x400

    .line 100
    .line 101
    :goto_5
    or-int/2addr v6, v10

    .line 102
    goto :goto_6

    .line 103
    :cond_7
    move-object/from16 v9, p3

    .line 104
    .line 105
    :goto_6
    and-int/lit16 v10, v1, 0x6000

    .line 106
    .line 107
    if-nez v10, :cond_9

    .line 108
    .line 109
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_8

    .line 114
    .line 115
    const/16 v4, 0x4000

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_8
    const/16 v4, 0x2000

    .line 119
    .line 120
    :goto_7
    or-int/2addr v6, v4

    .line 121
    :cond_9
    const/high16 v4, 0x30000

    .line 122
    .line 123
    and-int/2addr v4, v1

    .line 124
    if-nez v4, :cond_b

    .line 125
    .line 126
    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_a

    .line 131
    .line 132
    const/high16 v4, 0x20000

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_a
    const/high16 v4, 0x10000

    .line 136
    .line 137
    :goto_8
    or-int/2addr v6, v4

    .line 138
    :cond_b
    const/high16 v4, 0x180000

    .line 139
    .line 140
    and-int/2addr v4, v1

    .line 141
    move-object/from16 v14, p5

    .line 142
    .line 143
    if-nez v4, :cond_d

    .line 144
    .line 145
    invoke-virtual {v5, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_c

    .line 150
    .line 151
    const/high16 v4, 0x100000

    .line 152
    .line 153
    goto :goto_9

    .line 154
    :cond_c
    const/high16 v4, 0x80000

    .line 155
    .line 156
    :goto_9
    or-int/2addr v6, v4

    .line 157
    :cond_d
    const/high16 v4, 0xc00000

    .line 158
    .line 159
    and-int/2addr v4, v1

    .line 160
    move-object/from16 v11, p6

    .line 161
    .line 162
    if-nez v4, :cond_f

    .line 163
    .line 164
    invoke-virtual {v5, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_e

    .line 169
    .line 170
    const/high16 v4, 0x800000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_e
    const/high16 v4, 0x400000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v6, v4

    .line 176
    :cond_f
    const/high16 v4, 0x6000000

    .line 177
    .line 178
    and-int/2addr v4, v1

    .line 179
    move-object/from16 v12, p7

    .line 180
    .line 181
    if-nez v4, :cond_11

    .line 182
    .line 183
    invoke-virtual {v5, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    if-eqz v4, :cond_10

    .line 188
    .line 189
    const/high16 v4, 0x4000000

    .line 190
    .line 191
    goto :goto_b

    .line 192
    :cond_10
    const/high16 v4, 0x2000000

    .line 193
    .line 194
    :goto_b
    or-int/2addr v6, v4

    .line 195
    :cond_11
    const/high16 v4, 0x30000000

    .line 196
    .line 197
    and-int/2addr v4, v1

    .line 198
    move-object/from16 v13, p8

    .line 199
    .line 200
    if-nez v4, :cond_13

    .line 201
    .line 202
    invoke-virtual {v5, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-eqz v4, :cond_12

    .line 207
    .line 208
    const/high16 v4, 0x20000000

    .line 209
    .line 210
    goto :goto_c

    .line 211
    :cond_12
    const/high16 v4, 0x10000000

    .line 212
    .line 213
    :goto_c
    or-int/2addr v6, v4

    .line 214
    :cond_13
    const v4, 0x12492493

    .line 215
    .line 216
    .line 217
    and-int/2addr v4, v6

    .line 218
    const v6, 0x12492492

    .line 219
    .line 220
    .line 221
    if-ne v4, v6, :cond_15

    .line 222
    .line 223
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-nez v4, :cond_14

    .line 228
    .line 229
    goto :goto_d

    .line 230
    :cond_14
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 231
    .line 232
    .line 233
    move-object v9, v5

    .line 234
    goto/16 :goto_f

    .line 235
    .line 236
    :cond_15
    :goto_d
    invoke-virtual {v5}, Lz0/q;->z0()V

    .line 237
    .line 238
    .line 239
    and-int/lit8 v4, v1, 0x1

    .line 240
    .line 241
    if-eqz v4, :cond_17

    .line 242
    .line 243
    invoke-virtual {v5}, Lz0/q;->g0()Z

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    if-eqz v4, :cond_16

    .line 248
    .line 249
    goto :goto_e

    .line 250
    :cond_16
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 251
    .line 252
    .line 253
    :cond_17
    :goto_e
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 254
    .line 255
    .line 256
    const v4, 0x7f0705e8

    .line 257
    .line 258
    .line 259
    invoke-static {v5, v4}, LE1/M;->f(Lz0/n;I)F

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    const v6, 0x7f0705e7

    .line 264
    .line 265
    .line 266
    invoke-static {v5, v6}, LE1/M;->f(Lz0/n;I)F

    .line 267
    .line 268
    .line 269
    move-result v6

    .line 270
    const v10, 0x7f07013a

    .line 271
    .line 272
    .line 273
    invoke-static {v5, v10}, LE1/M;->f(Lz0/n;I)F

    .line 274
    .line 275
    .line 276
    move-result v10

    .line 277
    const v15, 0x7f0705ea

    .line 278
    .line 279
    .line 280
    invoke-static {v5, v15}, LE1/M;->f(Lz0/n;I)F

    .line 281
    .line 282
    .line 283
    move-result v15

    .line 284
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 285
    .line 286
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    check-cast v3, Landroid/content/res/Resources;

    .line 291
    .line 292
    const v1, -0x7031ccdf

    .line 293
    .line 294
    .line 295
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    move/from16 p9, v1

    .line 303
    .line 304
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    if-nez p9, :cond_18

    .line 309
    .line 310
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 311
    .line 312
    if-ne v1, v2, :cond_19

    .line 313
    .line 314
    :cond_18
    sget-object v1, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 315
    .line 316
    const v1, 0x7f0705fc

    .line 317
    .line 318
    .line 319
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getFloat(I)F

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {v5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    :cond_19
    check-cast v1, Ljava/lang/Number;

    .line 331
    .line 332
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    const/4 v2, 0x0

    .line 337
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 341
    .line 342
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    move-object v3, v2

    .line 347
    check-cast v3, LO1/c;

    .line 348
    .line 349
    sget-object v2, Lp1/o0;->n:Lz0/E1;

    .line 350
    .line 351
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    check-cast v2, LO1/n;

    .line 356
    .line 357
    move/from16 p9, v1

    .line 358
    .line 359
    const/high16 v1, 0x3f800000    # 1.0f

    .line 360
    .line 361
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 362
    .line 363
    .line 364
    move-result-object v16

    .line 365
    new-instance v0, LSb/c;

    .line 366
    .line 367
    move v1, v15

    .line 368
    move-object v15, v2

    .line 369
    move v2, v10

    .line 370
    move v10, v1

    .line 371
    move/from16 v1, p9

    .line 372
    .line 373
    move-object/from16 v17, v5

    .line 374
    .line 375
    move-object v5, v8

    .line 376
    move v8, v6

    .line 377
    move-object v6, v9

    .line 378
    move v9, v4

    .line 379
    move-object/from16 v4, p1

    .line 380
    .line 381
    invoke-direct/range {v0 .. v15}, LSb/c;-><init>(FFLO1/c;Loi/a;Ljava/lang/String;Ljava/lang/String;LU0/d;FFFLV0/y;LO1/h;La0/g;LSb/U4;LO1/n;)V

    .line 382
    .line 383
    .line 384
    const v1, 0x4aea3b4a    # 7675301.0f

    .line 385
    .line 386
    .line 387
    move-object/from16 v9, v17

    .line 388
    .line 389
    const/4 v2, 0x1

    .line 390
    invoke-static {v1, v2, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 391
    .line 392
    .line 393
    move-result-object v8

    .line 394
    const/4 v11, 0x6

    .line 395
    const/4 v7, 0x0

    .line 396
    const/16 v10, 0xc00

    .line 397
    .line 398
    move-object/from16 v6, v16

    .line 399
    .line 400
    invoke-static/range {v6 .. v11}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 401
    .line 402
    .line 403
    :goto_f
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 404
    .line 405
    .line 406
    move-result-object v11

    .line 407
    if-eqz v11, :cond_1a

    .line 408
    .line 409
    new-instance v0, LSb/a;

    .line 410
    .line 411
    move-object/from16 v1, p0

    .line 412
    .line 413
    move-object/from16 v2, p1

    .line 414
    .line 415
    move-object/from16 v3, p2

    .line 416
    .line 417
    move-object/from16 v4, p3

    .line 418
    .line 419
    move-object/from16 v5, p4

    .line 420
    .line 421
    move-object/from16 v6, p5

    .line 422
    .line 423
    move-object/from16 v7, p6

    .line 424
    .line 425
    move-object/from16 v8, p7

    .line 426
    .line 427
    move-object/from16 v9, p8

    .line 428
    .line 429
    move/from16 v10, p10

    .line 430
    .line 431
    invoke-direct/range {v0 .. v10}, LSb/a;-><init>(LU0/d;Loi/a;Ljava/lang/String;Ljava/lang/String;LO0/i;LSb/U4;LV0/y;LO1/h;La0/g;I)V

    .line 432
    .line 433
    .line 434
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 435
    .line 436
    :cond_1a
    return-void
.end method
