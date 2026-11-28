.class public final Lq0/o0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:LI/w;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    sget v0, Lq0/l0;->a:I

    .line 2
    .line 3
    const/16 v0, 0x28

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    sput v0, Lq0/o0;->a:F

    .line 7
    .line 8
    new-instance v0, LI/w;

    .line 9
    .line 10
    const v1, 0x3e4ccccd    # 0.2f

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const v3, 0x3f4ccccd    # 0.8f

    .line 15
    .line 16
    .line 17
    const/high16 v4, 0x3f800000    # 1.0f

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3, v4}, LI/w;-><init>(FFFF)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LI/w;

    .line 23
    .line 24
    const v3, 0x3ecccccd    # 0.4f

    .line 25
    .line 26
    .line 27
    invoke-direct {v0, v3, v2, v4, v4}, LI/w;-><init>(FFFF)V

    .line 28
    .line 29
    .line 30
    new-instance v0, LI/w;

    .line 31
    .line 32
    const v5, 0x3f266666    # 0.65f

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v2, v2, v5, v4}, LI/w;-><init>(FFFF)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LI/w;

    .line 39
    .line 40
    const v5, 0x3dcccccd    # 0.1f

    .line 41
    .line 42
    .line 43
    const v6, 0x3ee66666    # 0.45f

    .line 44
    .line 45
    .line 46
    invoke-direct {v0, v5, v2, v6, v4}, LI/w;-><init>(FFFF)V

    .line 47
    .line 48
    .line 49
    new-instance v0, LI/w;

    .line 50
    .line 51
    invoke-direct {v0, v3, v2, v1, v4}, LI/w;-><init>(FFFF)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lq0/o0;->b:LI/w;

    .line 55
    .line 56
    return-void
.end method

.method public static final a(LO0/i;JFJILz0/n;I)V
    .locals 24

    .line 1
    move-wide/from16 v2, p1

    .line 2
    .line 3
    const v0, -0x42b466e0

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p7

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v9

    .line 12
    invoke-virtual {v9, v2, v3}, Lz0/q;->f(J)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x20

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v0, 0x10

    .line 22
    .line 23
    :goto_0
    or-int v0, p8, v0

    .line 24
    .line 25
    or-int/lit16 v0, v0, 0x2c00

    .line 26
    .line 27
    and-int/lit16 v4, v0, 0x2493

    .line 28
    .line 29
    const/4 v13, 0x1

    .line 30
    const/16 v5, 0x2492

    .line 31
    .line 32
    const/4 v14, 0x0

    .line 33
    if-eq v4, v5, :cond_1

    .line 34
    .line 35
    move v4, v13

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v4, v14

    .line 38
    :goto_1
    and-int/lit8 v5, v0, 0x1

    .line 39
    .line 40
    invoke-virtual {v9, v5, v4}, Lz0/q;->s(IZ)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_b

    .line 45
    .line 46
    invoke-virtual {v9}, Lz0/q;->z0()V

    .line 47
    .line 48
    .line 49
    and-int/lit8 v4, p8, 0x1

    .line 50
    .line 51
    const/4 v15, 0x2

    .line 52
    const v5, -0xe001

    .line 53
    .line 54
    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    invoke-virtual {v9}, Lz0/q;->g0()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    and-int/2addr v0, v5

    .line 68
    move-wide/from16 v16, p4

    .line 69
    .line 70
    move/from16 v19, p6

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    :goto_2
    sget-wide v6, LV0/y;->h:J

    .line 74
    .line 75
    and-int/2addr v0, v5

    .line 76
    move-wide/from16 v16, v6

    .line 77
    .line 78
    move/from16 v19, v15

    .line 79
    .line 80
    :goto_3
    invoke-virtual {v9}, Lz0/q;->Z()V

    .line 81
    .line 82
    .line 83
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 84
    .line 85
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, LO1/c;

    .line 90
    .line 91
    new-instance v18, LX0/j;

    .line 92
    .line 93
    move/from16 v5, p3

    .line 94
    .line 95
    invoke-interface {v4, v5}, LO1/c;->A1(F)F

    .line 96
    .line 97
    .line 98
    move-result v21

    .line 99
    const/16 v22, 0x0

    .line 100
    .line 101
    const/16 v20, 0x0

    .line 102
    .line 103
    const/16 v23, 0x1a

    .line 104
    .line 105
    invoke-direct/range {v18 .. v23}, LX0/j;-><init>(IIFFI)V

    .line 106
    .line 107
    .line 108
    const/4 v4, 0x0

    .line 109
    invoke-static {v4, v9, v13}, LI/V;->c(Ljava/lang/String;Lz0/n;I)LI/O;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    const/4 v7, 0x5

    .line 118
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    move-object v8, v6

    .line 123
    move-object v6, v7

    .line 124
    sget-object v7, LI/i1;->b:LI/T0;

    .line 125
    .line 126
    sget-object v10, LI/D;->d:LI/C;

    .line 127
    .line 128
    const/16 v11, 0x1a04

    .line 129
    .line 130
    invoke-static {v11, v14, v10, v15}, LI/m;->f(IILI/B;I)LI/R0;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    const/4 v12, 0x6

    .line 135
    invoke-static {v11, v4, v12}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    move/from16 v20, v12

    .line 140
    .line 141
    const/16 v12, 0x10

    .line 142
    .line 143
    move-object/from16 v21, v10

    .line 144
    .line 145
    move-object v10, v9

    .line 146
    const/4 v9, 0x0

    .line 147
    move-object/from16 v22, v4

    .line 148
    .line 149
    move-object v4, v8

    .line 150
    move-object v8, v11

    .line 151
    const v11, 0x81b8

    .line 152
    .line 153
    .line 154
    move-object/from16 v1, v18

    .line 155
    .line 156
    move-object/from16 v13, v21

    .line 157
    .line 158
    invoke-static/range {v4 .. v12}, LI/V;->b(LI/O;Ljava/lang/Number;Ljava/lang/Number;LI/T0;LI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 159
    .line 160
    .line 161
    move-result-object v12

    .line 162
    move-object v9, v10

    .line 163
    const/16 v5, 0x534

    .line 164
    .line 165
    invoke-static {v5, v14, v13, v15}, LI/m;->f(IILI/B;I)LI/R0;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    const/4 v6, 0x0

    .line 170
    const/4 v13, 0x6

    .line 171
    invoke-static {v5, v6, v13}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    const/4 v5, 0x0

    .line 176
    const/high16 v6, 0x438f0000    # 286.0f

    .line 177
    .line 178
    const/4 v8, 0x0

    .line 179
    const/16 v10, 0x11b8

    .line 180
    .line 181
    const/16 v11, 0x8

    .line 182
    .line 183
    invoke-static/range {v4 .. v11}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 184
    .line 185
    .line 186
    move-result-object v15

    .line 187
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 192
    .line 193
    if-ne v5, v6, :cond_4

    .line 194
    .line 195
    new-instance v5, LSa/D;

    .line 196
    .line 197
    const/4 v7, 0x5

    .line 198
    invoke-direct {v5, v7}, LSa/D;-><init>(I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v9, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_4
    check-cast v5, Loi/l;

    .line 205
    .line 206
    invoke-static {v5}, LI/m;->b(Loi/l;)LI/X;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    const/4 v7, 0x0

    .line 211
    invoke-static {v5, v7, v13}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    move-object v7, v5

    .line 216
    const/4 v5, 0x0

    .line 217
    move-object v8, v6

    .line 218
    const/high16 v6, 0x43910000    # 290.0f

    .line 219
    .line 220
    move-object v11, v8

    .line 221
    const/4 v8, 0x0

    .line 222
    move-object/from16 v20, v11

    .line 223
    .line 224
    const/16 v11, 0x8

    .line 225
    .line 226
    move-object/from16 v14, v20

    .line 227
    .line 228
    invoke-static/range {v4 .. v11}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    if-ne v5, v14, :cond_5

    .line 237
    .line 238
    new-instance v5, LSa/E;

    .line 239
    .line 240
    const/4 v6, 0x6

    .line 241
    invoke-direct {v5, v6}, LSa/E;-><init>(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v9, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_5
    check-cast v5, Loi/l;

    .line 248
    .line 249
    invoke-static {v5}, LI/m;->b(Loi/l;)LI/X;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    const/4 v7, 0x0

    .line 254
    invoke-static {v5, v7, v13}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    const/4 v5, 0x0

    .line 259
    const/high16 v6, 0x43910000    # 290.0f

    .line 260
    .line 261
    move-object v11, v8

    .line 262
    const/4 v8, 0x0

    .line 263
    move-object v13, v11

    .line 264
    const/16 v11, 0x8

    .line 265
    .line 266
    invoke-static/range {v4 .. v11}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    move-object v11, v9

    .line 271
    new-instance v5, LK/f1;

    .line 272
    .line 273
    const/4 v6, 0x0

    .line 274
    invoke-direct {v5, v6}, LK/f1;-><init>(I)V

    .line 275
    .line 276
    .line 277
    const/4 v7, 0x1

    .line 278
    move-object/from16 v6, p0

    .line 279
    .line 280
    invoke-static {v6, v7, v5}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    sget v8, Lq0/o0;->a:F

    .line 285
    .line 286
    invoke-static {v5, v8}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v8

    .line 294
    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v9

    .line 298
    or-int/2addr v8, v9

    .line 299
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v9

    .line 303
    or-int/2addr v8, v9

    .line 304
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v9

    .line 308
    or-int/2addr v8, v9

    .line 309
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v9

    .line 313
    or-int/2addr v8, v9

    .line 314
    and-int/lit8 v9, v0, 0x70

    .line 315
    .line 316
    xor-int/lit8 v9, v9, 0x30

    .line 317
    .line 318
    const/16 v10, 0x20

    .line 319
    .line 320
    if-le v9, v10, :cond_6

    .line 321
    .line 322
    invoke-virtual {v11, v2, v3}, Lz0/q;->f(J)Z

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    if-nez v9, :cond_8

    .line 327
    .line 328
    :cond_6
    and-int/lit8 v0, v0, 0x30

    .line 329
    .line 330
    if-ne v0, v10, :cond_7

    .line 331
    .line 332
    goto :goto_4

    .line 333
    :cond_7
    const/4 v7, 0x0

    .line 334
    :cond_8
    :goto_4
    or-int v0, v8, v7

    .line 335
    .line 336
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    if-nez v0, :cond_a

    .line 341
    .line 342
    if-ne v7, v14, :cond_9

    .line 343
    .line 344
    goto :goto_5

    .line 345
    :cond_9
    move-object v12, v5

    .line 346
    move-wide/from16 v1, v16

    .line 347
    .line 348
    goto :goto_6

    .line 349
    :cond_a
    :goto_5
    new-instance v0, Lq0/m0;

    .line 350
    .line 351
    move-object v9, v4

    .line 352
    move-object v7, v12

    .line 353
    move-object v8, v13

    .line 354
    move-object v10, v15

    .line 355
    move/from16 v4, p3

    .line 356
    .line 357
    move-object v12, v5

    .line 358
    move-wide v5, v2

    .line 359
    move-object v3, v1

    .line 360
    move-wide/from16 v1, v16

    .line 361
    .line 362
    invoke-direct/range {v0 .. v10}, Lq0/m0;-><init>(JLX0/j;FJLI/O$a;LI/O$a;LI/O$a;LI/O$a;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    move-object v7, v0

    .line 369
    :goto_6
    check-cast v7, Loi/l;

    .line 370
    .line 371
    const/4 v0, 0x0

    .line 372
    invoke-static {v12, v7, v11, v0}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 373
    .line 374
    .line 375
    move-wide v5, v1

    .line 376
    move/from16 v7, v19

    .line 377
    .line 378
    goto :goto_7

    .line 379
    :cond_b
    move-object v11, v9

    .line 380
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 381
    .line 382
    .line 383
    move-wide/from16 v5, p4

    .line 384
    .line 385
    move/from16 v7, p6

    .line 386
    .line 387
    :goto_7
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 388
    .line 389
    .line 390
    move-result-object v9

    .line 391
    if-eqz v9, :cond_c

    .line 392
    .line 393
    new-instance v0, Lq0/n0;

    .line 394
    .line 395
    move-object/from16 v1, p0

    .line 396
    .line 397
    move-wide/from16 v2, p1

    .line 398
    .line 399
    move/from16 v4, p3

    .line 400
    .line 401
    move/from16 v8, p8

    .line 402
    .line 403
    invoke-direct/range {v0 .. v8}, Lq0/n0;-><init>(LO0/i;JFJII)V

    .line 404
    .line 405
    .line 406
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 407
    .line 408
    :cond_c
    return-void
.end method

.method public static final b(LX0/e;FFJLX0/j;)V
    .locals 15

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    move-object/from16 v12, p5

    .line 4
    .line 5
    iget v1, v12, LX0/j;->a:F

    .line 6
    .line 7
    div-float/2addr v1, v0

    .line 8
    invoke-interface {p0}, LX0/e;->c()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    const/16 v4, 0x20

    .line 13
    .line 14
    shr-long/2addr v2, v4

    .line 15
    long-to-int v2, v2

    .line 16
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    mul-float/2addr v0, v1

    .line 21
    sub-float/2addr v2, v0

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-long v5, v0

    .line 27
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    shl-long/2addr v5, v4

    .line 33
    const-wide v7, 0xffffffffL

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    and-long/2addr v0, v7

    .line 39
    or-long/2addr v0, v5

    .line 40
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    int-to-long v5, v3

    .line 45
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    int-to-long v2, v2

    .line 50
    shl-long v4, v5, v4

    .line 51
    .line 52
    and-long/2addr v2, v7

    .line 53
    or-long v9, v4, v2

    .line 54
    .line 55
    const/4 v11, 0x0

    .line 56
    const/4 v13, 0x0

    .line 57
    const/4 v6, 0x0

    .line 58
    const/16 v14, 0x340

    .line 59
    .line 60
    move/from16 v4, p1

    .line 61
    .line 62
    move/from16 v5, p2

    .line 63
    .line 64
    move-wide/from16 v2, p3

    .line 65
    .line 66
    move-wide v7, v0

    .line 67
    move-object v1, p0

    .line 68
    invoke-static/range {v1 .. v14}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
