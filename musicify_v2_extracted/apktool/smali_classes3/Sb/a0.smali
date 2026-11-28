.class public final LSb/a0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;ZZZLjava/lang/String;LH0/h;LH0/h;Loi/l;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v8, p1

    .line 2
    .line 3
    move/from16 v5, p4

    .line 4
    .line 5
    move/from16 v10, p10

    .line 6
    .line 7
    const-string v0, "title"

    .line 8
    .line 9
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, 0x20914568

    .line 13
    .line 14
    .line 15
    move-object/from16 v1, p9

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    and-int/lit8 v0, v10, 0x6

    .line 22
    .line 23
    move-object/from16 v1, p0

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int/2addr v0, v10

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v0, v10

    .line 39
    :goto_1
    and-int/lit8 v2, v10, 0x30

    .line 40
    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {v11, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    const/16 v2, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v2, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v0, v2

    .line 55
    :cond_3
    and-int/lit16 v2, v10, 0x180

    .line 56
    .line 57
    move/from16 v3, p2

    .line 58
    .line 59
    if-nez v2, :cond_5

    .line 60
    .line 61
    invoke-virtual {v11, v3}, Lz0/q;->c(Z)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    const/16 v2, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v2, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v0, v2

    .line 73
    :cond_5
    and-int/lit16 v2, v10, 0xc00

    .line 74
    .line 75
    if-nez v2, :cond_7

    .line 76
    .line 77
    move/from16 v2, p3

    .line 78
    .line 79
    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_6

    .line 84
    .line 85
    const/16 v4, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v4, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v0, v4

    .line 91
    goto :goto_5

    .line 92
    :cond_7
    move/from16 v2, p3

    .line 93
    .line 94
    :goto_5
    and-int/lit16 v4, v10, 0x6000

    .line 95
    .line 96
    if-nez v4, :cond_9

    .line 97
    .line 98
    invoke-virtual {v11, v5}, Lz0/q;->c(Z)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_8

    .line 103
    .line 104
    const/16 v4, 0x4000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_8
    const/16 v4, 0x2000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v0, v4

    .line 110
    :cond_9
    const/high16 v4, 0x30000

    .line 111
    .line 112
    and-int/2addr v4, v10

    .line 113
    move-object/from16 v6, p5

    .line 114
    .line 115
    if-nez v4, :cond_b

    .line 116
    .line 117
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_a

    .line 122
    .line 123
    const/high16 v4, 0x20000

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_a
    const/high16 v4, 0x10000

    .line 127
    .line 128
    :goto_7
    or-int/2addr v0, v4

    .line 129
    :cond_b
    const/high16 v4, 0x180000

    .line 130
    .line 131
    and-int/2addr v4, v10

    .line 132
    move-object/from16 v7, p6

    .line 133
    .line 134
    if-nez v4, :cond_d

    .line 135
    .line 136
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_c

    .line 141
    .line 142
    const/high16 v4, 0x100000

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_c
    const/high16 v4, 0x80000

    .line 146
    .line 147
    :goto_8
    or-int/2addr v0, v4

    .line 148
    :cond_d
    const/high16 v4, 0xc00000

    .line 149
    .line 150
    and-int/2addr v4, v10

    .line 151
    if-nez v4, :cond_f

    .line 152
    .line 153
    move-object/from16 v4, p7

    .line 154
    .line 155
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v9

    .line 159
    if-eqz v9, :cond_e

    .line 160
    .line 161
    const/high16 v9, 0x800000

    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_e
    const/high16 v9, 0x400000

    .line 165
    .line 166
    :goto_9
    or-int/2addr v0, v9

    .line 167
    goto :goto_a

    .line 168
    :cond_f
    move-object/from16 v4, p7

    .line 169
    .line 170
    :goto_a
    const/high16 v9, 0x6000000

    .line 171
    .line 172
    and-int/2addr v9, v10

    .line 173
    if-nez v9, :cond_11

    .line 174
    .line 175
    move-object/from16 v9, p8

    .line 176
    .line 177
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    if-eqz v12, :cond_10

    .line 182
    .line 183
    const/high16 v12, 0x4000000

    .line 184
    .line 185
    goto :goto_b

    .line 186
    :cond_10
    const/high16 v12, 0x2000000

    .line 187
    .line 188
    :goto_b
    or-int/2addr v0, v12

    .line 189
    goto :goto_c

    .line 190
    :cond_11
    move-object/from16 v9, p8

    .line 191
    .line 192
    :goto_c
    const v12, 0x2492493

    .line 193
    .line 194
    .line 195
    and-int/2addr v0, v12

    .line 196
    const v12, 0x2492492

    .line 197
    .line 198
    .line 199
    if-ne v0, v12, :cond_13

    .line 200
    .line 201
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_12

    .line 206
    .line 207
    goto :goto_d

    .line 208
    :cond_12
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_12

    .line 212
    .line 213
    :cond_13
    :goto_d
    sget-object v0, Lq0/w;->a:Lz0/T;

    .line 214
    .line 215
    const/4 v12, 0x0

    .line 216
    if-eqz v5, :cond_16

    .line 217
    .line 218
    const v13, -0x5582b77c

    .line 219
    .line 220
    .line 221
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 222
    .line 223
    .line 224
    sget-object v13, Lq0/x;->a:Lz0/T;

    .line 225
    .line 226
    invoke-virtual {v11, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v13

    .line 230
    check-cast v13, LV0/y;

    .line 231
    .line 232
    iget-wide v13, v13, LV0/y;->a:J

    .line 233
    .line 234
    sget-object v15, Lq0/p;->a:Lz0/E1;

    .line 235
    .line 236
    invoke-virtual {v11, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v15

    .line 240
    check-cast v15, Lq0/o;

    .line 241
    .line 242
    invoke-virtual {v15}, Lq0/o;->d()Z

    .line 243
    .line 244
    .line 245
    move-result v15

    .line 246
    const-wide/high16 v16, 0x3fe0000000000000L    # 0.5

    .line 247
    .line 248
    if-eqz v15, :cond_14

    .line 249
    .line 250
    invoke-static {v13, v14}, LF3/m;->D(J)F

    .line 251
    .line 252
    .line 253
    move-result v13

    .line 254
    float-to-double v13, v13

    .line 255
    cmpl-double v13, v13, v16

    .line 256
    .line 257
    if-lez v13, :cond_15

    .line 258
    .line 259
    goto :goto_e

    .line 260
    :cond_14
    invoke-static {v13, v14}, LF3/m;->D(J)F

    .line 261
    .line 262
    .line 263
    move-result v13

    .line 264
    float-to-double v13, v13

    .line 265
    cmpg-double v13, v13, v16

    .line 266
    .line 267
    if-gez v13, :cond_15

    .line 268
    .line 269
    :goto_e
    const/high16 v13, 0x3f800000    # 1.0f

    .line 270
    .line 271
    goto :goto_f

    .line 272
    :cond_15
    const v13, 0x3f5eb852    # 0.87f

    .line 273
    .line 274
    .line 275
    :goto_f
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 276
    .line 277
    .line 278
    goto :goto_11

    .line 279
    :cond_16
    const v13, -0x5582b498

    .line 280
    .line 281
    .line 282
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 283
    .line 284
    .line 285
    sget-object v13, Lq0/x;->a:Lz0/T;

    .line 286
    .line 287
    invoke-virtual {v11, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v13

    .line 291
    check-cast v13, LV0/y;

    .line 292
    .line 293
    iget-wide v13, v13, LV0/y;->a:J

    .line 294
    .line 295
    sget-object v15, Lq0/p;->a:Lz0/E1;

    .line 296
    .line 297
    invoke-virtual {v11, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v15

    .line 301
    check-cast v15, Lq0/o;

    .line 302
    .line 303
    invoke-virtual {v15}, Lq0/o;->d()Z

    .line 304
    .line 305
    .line 306
    move-result v15

    .line 307
    if-eqz v15, :cond_17

    .line 308
    .line 309
    invoke-static {v13, v14}, LF3/m;->D(J)F

    .line 310
    .line 311
    .line 312
    goto :goto_10

    .line 313
    :cond_17
    invoke-static {v13, v14}, LF3/m;->D(J)F

    .line 314
    .line 315
    .line 316
    :goto_10
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 317
    .line 318
    .line 319
    const v13, 0x3ec28f5c    # 0.38f

    .line 320
    .line 321
    .line 322
    :goto_11
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 323
    .line 324
    .line 325
    move-result-object v12

    .line 326
    invoke-virtual {v0, v12}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 327
    .line 328
    .line 329
    move-result-object v12

    .line 330
    new-instance v0, LSb/Z;

    .line 331
    .line 332
    move-object/from16 v18, v4

    .line 333
    .line 334
    move-object v4, v1

    .line 335
    move v1, v3

    .line 336
    move v3, v5

    .line 337
    move-object v5, v9

    .line 338
    move-object v9, v6

    .line 339
    move-object v6, v7

    .line 340
    move-object/from16 v7, v18

    .line 341
    .line 342
    invoke-direct/range {v0 .. v9}, LSb/Z;-><init>(ZZZLO0/i;Loi/l;LH0/h;LH0/h;Ljava/lang/String;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    const v1, -0x58699758

    .line 346
    .line 347
    .line 348
    const/4 v2, 0x1

    .line 349
    invoke-static {v1, v2, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    const/16 v1, 0x38

    .line 354
    .line 355
    invoke-static {v12, v0, v11, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 356
    .line 357
    .line 358
    :goto_12
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    if-eqz v11, :cond_18

    .line 363
    .line 364
    new-instance v0, LSb/W;

    .line 365
    .line 366
    move-object/from16 v1, p0

    .line 367
    .line 368
    move-object/from16 v2, p1

    .line 369
    .line 370
    move/from16 v3, p2

    .line 371
    .line 372
    move/from16 v4, p3

    .line 373
    .line 374
    move/from16 v5, p4

    .line 375
    .line 376
    move-object/from16 v6, p5

    .line 377
    .line 378
    move-object/from16 v7, p6

    .line 379
    .line 380
    move-object/from16 v8, p7

    .line 381
    .line 382
    move-object/from16 v9, p8

    .line 383
    .line 384
    invoke-direct/range {v0 .. v10}, LSb/W;-><init>(LO0/i;Ljava/lang/String;ZZZLjava/lang/String;LH0/h;LH0/h;Loi/l;I)V

    .line 385
    .line 386
    .line 387
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 388
    .line 389
    :cond_18
    return-void
.end method
