.class public final Lw0/h1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS/T0;

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    const/16 v1, 0x14

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    int-to-float v2, v2

    .line 10
    const/4 v3, 0x4

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v1, v4, v2, v3}, LS/O0;->b(FFFFI)LS/T0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lw0/h1;->a:LS/T0;

    .line 17
    .line 18
    const/16 v0, 0x40

    .line 19
    .line 20
    int-to-float v0, v0

    .line 21
    const/16 v1, 0xc

    .line 22
    .line 23
    int-to-float v1, v1

    .line 24
    const/16 v2, 0xa

    .line 25
    .line 26
    invoke-static {v0, v4, v1, v4, v2}, LS/O0;->b(FFFFI)LS/T0;

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    invoke-static {v0, v4, v1, v1, v2}, LS/O0;->b(FFFFI)LS/T0;

    .line 31
    .line 32
    .line 33
    const/16 v0, 0x3c

    .line 34
    .line 35
    int-to-float v0, v0

    .line 36
    sput v0, Lw0/h1;->b:F

    .line 37
    .line 38
    return-void
.end method

.method public static final a(Lw0/p1;LO0/i;Lw0/H0;Lw0/F0;LH0/h;LH0/h;ZLT0/A;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v10, p6

    .line 6
    .line 7
    move/from16 v11, p9

    .line 8
    .line 9
    const/4 v6, 0x1

    .line 10
    const v0, 0x7567a3a0

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p8

    .line 14
    .line 15
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    and-int/lit8 v0, v11, 0x6

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x2

    .line 32
    :goto_0
    or-int/2addr v0, v11

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v0, v11

    .line 35
    :goto_1
    and-int/lit8 v2, v11, 0x30

    .line 36
    .line 37
    move-object/from16 v7, p1

    .line 38
    .line 39
    if-nez v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {v8, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    const/16 v2, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v2, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v2

    .line 53
    :cond_3
    and-int/lit16 v2, v11, 0x180

    .line 54
    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    or-int/lit16 v0, v0, 0x80

    .line 58
    .line 59
    :cond_4
    and-int/lit16 v2, v11, 0xc00

    .line 60
    .line 61
    if-nez v2, :cond_6

    .line 62
    .line 63
    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_5

    .line 68
    .line 69
    const/16 v2, 0x800

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_5
    const/16 v2, 0x400

    .line 73
    .line 74
    :goto_3
    or-int/2addr v0, v2

    .line 75
    :cond_6
    and-int/lit16 v2, v11, 0x6000

    .line 76
    .line 77
    move-object/from16 v9, p4

    .line 78
    .line 79
    if-nez v2, :cond_8

    .line 80
    .line 81
    invoke-virtual {v8, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_7

    .line 86
    .line 87
    const/16 v2, 0x4000

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_7
    const/16 v2, 0x2000

    .line 91
    .line 92
    :goto_4
    or-int/2addr v0, v2

    .line 93
    :cond_8
    const/high16 v2, 0x30000

    .line 94
    .line 95
    and-int/2addr v2, v11

    .line 96
    move-object/from16 v12, p5

    .line 97
    .line 98
    if-nez v2, :cond_a

    .line 99
    .line 100
    invoke-virtual {v8, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_9

    .line 105
    .line 106
    const/high16 v2, 0x20000

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_9
    const/high16 v2, 0x10000

    .line 110
    .line 111
    :goto_5
    or-int/2addr v0, v2

    .line 112
    :cond_a
    const/high16 v2, 0x180000

    .line 113
    .line 114
    and-int/2addr v2, v11

    .line 115
    if-nez v2, :cond_c

    .line 116
    .line 117
    invoke-virtual {v8, v10}, Lz0/q;->c(Z)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_b

    .line 122
    .line 123
    const/high16 v2, 0x100000

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_b
    const/high16 v2, 0x80000

    .line 127
    .line 128
    :goto_6
    or-int/2addr v0, v2

    .line 129
    :cond_c
    const/high16 v2, 0xc00000

    .line 130
    .line 131
    or-int/2addr v0, v2

    .line 132
    const v2, 0x492493

    .line 133
    .line 134
    .line 135
    and-int/2addr v2, v0

    .line 136
    const v3, 0x492492

    .line 137
    .line 138
    .line 139
    const/4 v5, 0x0

    .line 140
    if-eq v2, v3, :cond_d

    .line 141
    .line 142
    move v2, v6

    .line 143
    goto :goto_7

    .line 144
    :cond_d
    move v2, v5

    .line 145
    :goto_7
    and-int/lit8 v3, v0, 0x1

    .line 146
    .line 147
    invoke-virtual {v8, v3, v2}, Lz0/q;->s(IZ)Z

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    if-eqz v2, :cond_15

    .line 152
    .line 153
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 154
    .line 155
    .line 156
    and-int/lit8 v2, v11, 0x1

    .line 157
    .line 158
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 159
    .line 160
    if-eqz v2, :cond_f

    .line 161
    .line 162
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_e

    .line 167
    .line 168
    goto :goto_9

    .line 169
    :cond_e
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 170
    .line 171
    .line 172
    and-int/lit16 v0, v0, -0x381

    .line 173
    .line 174
    move-object/from16 v2, p2

    .line 175
    .line 176
    move-object/from16 v13, p7

    .line 177
    .line 178
    :goto_8
    move v14, v0

    .line 179
    goto :goto_a

    .line 180
    :cond_f
    :goto_9
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    if-ne v2, v3, :cond_10

    .line 185
    .line 186
    sget-object v2, Lw0/G0;->a:Lui/f;

    .line 187
    .line 188
    new-instance v2, Lw0/I0;

    .line 189
    .line 190
    invoke-direct {v2}, Lw0/I0;-><init>()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v8, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_10
    check-cast v2, Lw0/H0;

    .line 197
    .line 198
    and-int/lit16 v0, v0, -0x381

    .line 199
    .line 200
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    if-ne v13, v3, :cond_11

    .line 205
    .line 206
    new-instance v13, LT0/A;

    .line 207
    .line 208
    invoke-direct {v13}, LT0/A;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_11
    check-cast v13, LT0/A;

    .line 215
    .line 216
    goto :goto_8

    .line 217
    :goto_a
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 218
    .line 219
    .line 220
    iget-object v0, v1, Lw0/p1;->b:Ljava/util/Locale;

    .line 221
    .line 222
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    if-nez v0, :cond_12

    .line 231
    .line 232
    if-ne v15, v3, :cond_13

    .line 233
    .line 234
    :cond_12
    iget-object v15, v1, Lw0/p1;->c:Lx0/N;

    .line 235
    .line 236
    invoke-virtual {v8, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    :cond_13
    check-cast v15, Lx0/M;

    .line 240
    .line 241
    if-eqz v10, :cond_14

    .line 242
    .line 243
    const v0, -0x784eeeca

    .line 244
    .line 245
    .line 246
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 247
    .line 248
    .line 249
    new-instance v0, Lw0/f1;

    .line 250
    .line 251
    invoke-direct {v0, v1, v4}, Lw0/f1;-><init>(Lw0/p1;Lw0/F0;)V

    .line 252
    .line 253
    .line 254
    const v3, 0x50102ab2

    .line 255
    .line 256
    .line 257
    invoke-static {v3, v6, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 262
    .line 263
    .line 264
    :goto_b
    move-object/from16 v16, v0

    .line 265
    .line 266
    goto :goto_c

    .line 267
    :cond_14
    const v0, -0x784904a2

    .line 268
    .line 269
    .line 270
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 274
    .line 275
    .line 276
    const/4 v0, 0x0

    .line 277
    goto :goto_b

    .line 278
    :goto_c
    sget-object v0, Ly0/n;->t:Ly0/V;

    .line 279
    .line 280
    invoke-static {v0, v8}, Lw0/o6;->a(Ly0/V;Lz0/n;)Lz1/X;

    .line 281
    .line 282
    .line 283
    move-result-object v17

    .line 284
    sget v0, Ly0/n;->s:F

    .line 285
    .line 286
    sget v3, Lw0/h1;->b:F

    .line 287
    .line 288
    sub-float v18, v0, v3

    .line 289
    .line 290
    new-instance v0, Lw0/g1;

    .line 291
    .line 292
    move-object v3, v2

    .line 293
    move-object v5, v13

    .line 294
    move-object v2, v15

    .line 295
    invoke-direct/range {v0 .. v5}, Lw0/g1;-><init>(Lw0/p1;Lx0/M;Lw0/H0;Lw0/F0;LT0/A;)V

    .line 296
    .line 297
    .line 298
    move-object v13, v3

    .line 299
    move-object v15, v5

    .line 300
    const v1, 0x28d28471

    .line 301
    .line 302
    .line 303
    invoke-static {v1, v6, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    shr-int/lit8 v1, v14, 0x3

    .line 308
    .line 309
    and-int/lit8 v1, v1, 0xe

    .line 310
    .line 311
    const/high16 v2, 0xd80000

    .line 312
    .line 313
    or-int/2addr v1, v2

    .line 314
    shr-int/lit8 v2, v14, 0x9

    .line 315
    .line 316
    and-int/lit8 v3, v2, 0x70

    .line 317
    .line 318
    or-int/2addr v1, v3

    .line 319
    and-int/lit16 v2, v2, 0x380

    .line 320
    .line 321
    or-int/2addr v1, v2

    .line 322
    const v2, 0xe000

    .line 323
    .line 324
    .line 325
    shl-int/lit8 v3, v14, 0x3

    .line 326
    .line 327
    and-int/2addr v2, v3

    .line 328
    or-int/2addr v1, v2

    .line 329
    move-object v2, v7

    .line 330
    move-object v7, v0

    .line 331
    move-object v0, v2

    .line 332
    move-object v2, v9

    .line 333
    move v9, v1

    .line 334
    move-object v1, v2

    .line 335
    move-object/from16 v4, p3

    .line 336
    .line 337
    move-object v2, v12

    .line 338
    move-object/from16 v3, v16

    .line 339
    .line 340
    move-object/from16 v5, v17

    .line 341
    .line 342
    move/from16 v6, v18

    .line 343
    .line 344
    invoke-static/range {v0 .. v9}, Lw0/U0;->a(LO0/i;LH0/h;LH0/h;LH0/h;Lw0/F0;Lz1/X;FLH0/h;Lz0/n;I)V

    .line 345
    .line 346
    .line 347
    move-object v0, v8

    .line 348
    move-object v3, v13

    .line 349
    move-object v8, v15

    .line 350
    goto :goto_d

    .line 351
    :cond_15
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 352
    .line 353
    .line 354
    move-object/from16 v3, p2

    .line 355
    .line 356
    move-object v0, v8

    .line 357
    move-object/from16 v8, p7

    .line 358
    .line 359
    :goto_d
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 360
    .line 361
    .line 362
    move-result-object v12

    .line 363
    if-eqz v12, :cond_16

    .line 364
    .line 365
    new-instance v0, Lw0/a1;

    .line 366
    .line 367
    move-object/from16 v1, p0

    .line 368
    .line 369
    move-object/from16 v2, p1

    .line 370
    .line 371
    move-object/from16 v4, p3

    .line 372
    .line 373
    move-object/from16 v5, p4

    .line 374
    .line 375
    move-object/from16 v6, p5

    .line 376
    .line 377
    move v7, v10

    .line 378
    move v9, v11

    .line 379
    invoke-direct/range {v0 .. v9}, Lw0/a1;-><init>(Lw0/p1;LO0/i;Lw0/H0;Lw0/F0;LH0/h;LH0/h;ZLT0/A;I)V

    .line 380
    .line 381
    .line 382
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 383
    .line 384
    :cond_16
    return-void
.end method

.method public static final b(Ljava/lang/Long;Ljava/lang/Long;JLoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;Lz0/n;I)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "J",
            "Loi/p<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Lx0/M;",
            "Lui/f;",
            "Lw0/H0;",
            "Lw0/Z3;",
            "Lw0/F0;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-wide/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v7, p6

    .line 4
    .line 5
    move-object/from16 v8, p7

    .line 6
    .line 7
    move-object/from16 v11, p10

    .line 8
    .line 9
    const v0, -0x2ee9a3a9

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p11

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v15

    .line 18
    move-object/from16 v6, p0

    .line 19
    .line 20
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int v0, p12, v0

    .line 30
    .line 31
    move-object/from16 v2, p1

    .line 32
    .line 33
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    const/16 v5, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v5, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v0, v5

    .line 45
    invoke-virtual {v15, v3, v4}, Lz0/q;->f(J)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    const/16 v5, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v5, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v5

    .line 57
    move-object/from16 v5, p4

    .line 58
    .line 59
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_3

    .line 64
    .line 65
    const/16 v9, 0x800

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    const/16 v9, 0x400

    .line 69
    .line 70
    :goto_3
    or-int/2addr v0, v9

    .line 71
    move-object/from16 v9, p5

    .line 72
    .line 73
    invoke-virtual {v15, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-eqz v10, :cond_4

    .line 78
    .line 79
    const/16 v10, 0x4000

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    const/16 v10, 0x2000

    .line 83
    .line 84
    :goto_4
    or-int/2addr v0, v10

    .line 85
    invoke-virtual {v15, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    if-eqz v10, :cond_5

    .line 90
    .line 91
    const/high16 v10, 0x20000

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_5
    const/high16 v10, 0x10000

    .line 95
    .line 96
    :goto_5
    or-int/2addr v0, v10

    .line 97
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-eqz v10, :cond_6

    .line 102
    .line 103
    const/high16 v10, 0x100000

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    const/high16 v10, 0x80000

    .line 107
    .line 108
    :goto_6
    or-int/2addr v0, v10

    .line 109
    move-object/from16 v12, p8

    .line 110
    .line 111
    invoke-virtual {v15, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-eqz v10, :cond_7

    .line 116
    .line 117
    const/high16 v10, 0x800000

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_7
    const/high16 v10, 0x400000

    .line 121
    .line 122
    :goto_7
    or-int/2addr v0, v10

    .line 123
    move-object/from16 v10, p9

    .line 124
    .line 125
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    if-eqz v13, :cond_8

    .line 130
    .line 131
    const/high16 v13, 0x4000000

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_8
    const/high16 v13, 0x2000000

    .line 135
    .line 136
    :goto_8
    or-int/2addr v0, v13

    .line 137
    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v13

    .line 141
    if-eqz v13, :cond_9

    .line 142
    .line 143
    const/high16 v13, 0x20000000

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_9
    const/high16 v13, 0x10000000

    .line 147
    .line 148
    :goto_9
    or-int/2addr v0, v13

    .line 149
    const v13, 0x12492493

    .line 150
    .line 151
    .line 152
    and-int/2addr v13, v0

    .line 153
    const/16 p11, 0x1

    .line 154
    .line 155
    const v14, 0x12492492

    .line 156
    .line 157
    .line 158
    if-eq v13, v14, :cond_a

    .line 159
    .line 160
    move/from16 v13, p11

    .line 161
    .line 162
    goto :goto_a

    .line 163
    :cond_a
    const/4 v13, 0x0

    .line 164
    :goto_a
    and-int/lit8 v14, v0, 0x1

    .line 165
    .line 166
    invoke-virtual {v15, v14, v13}, Lz0/q;->s(IZ)Z

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    if-eqz v13, :cond_11

    .line 171
    .line 172
    invoke-virtual {v7, v3, v4}, Lx0/M;->f(J)Lx0/P;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    iget v14, v8, Lui/d;->a:I

    .line 180
    .line 181
    iget v1, v13, Lx0/P;->a:I

    .line 182
    .line 183
    sub-int/2addr v1, v14

    .line 184
    mul-int/lit8 v1, v1, 0xc

    .line 185
    .line 186
    iget v13, v13, Lx0/P;->b:I

    .line 187
    .line 188
    add-int/2addr v1, v13

    .line 189
    add-int/lit8 v1, v1, -0x1

    .line 190
    .line 191
    if-gez v1, :cond_b

    .line 192
    .line 193
    const/4 v1, 0x0

    .line 194
    :cond_b
    const/4 v13, 0x2

    .line 195
    invoke-static {v1, v15, v13}, LU/O;->a(ILz0/n;I)LU/L;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v14

    .line 207
    invoke-virtual {v15, v1}, Lz0/q;->e(I)Z

    .line 208
    .line 209
    .line 210
    move-result v17

    .line 211
    or-int v14, v14, v17

    .line 212
    .line 213
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    if-nez v14, :cond_c

    .line 218
    .line 219
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 220
    .line 221
    if-ne v2, v14, :cond_d

    .line 222
    .line 223
    :cond_c
    new-instance v2, Lw0/h1$a;

    .line 224
    .line 225
    const/4 v14, 0x0

    .line 226
    invoke-direct {v2, v5, v1, v14}, Lw0/h1$a;-><init>(LU/L;ILkotlin/coroutines/Continuation;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_d
    check-cast v2, Loi/p;

    .line 233
    .line 234
    invoke-static {v13, v2, v15}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 235
    .line 236
    .line 237
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 238
    .line 239
    sget v2, Lw0/U0;->b:F

    .line 240
    .line 241
    const/4 v13, 0x0

    .line 242
    const/4 v14, 0x2

    .line 243
    invoke-static {v1, v2, v13, v14}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    sget-object v2, LS/e;->c:LS/e$l;

    .line 248
    .line 249
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 250
    .line 251
    const/4 v14, 0x0

    .line 252
    invoke-static {v2, v13, v15, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-interface {v15}, Lz0/n;->K()I

    .line 257
    .line 258
    .line 259
    move-result v13

    .line 260
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 261
    .line 262
    .line 263
    move-result-object v14

    .line 264
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 269
    .line 270
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    .line 272
    .line 273
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 274
    .line 275
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 276
    .line 277
    .line 278
    iget-boolean v4, v15, Lz0/q;->S:Z

    .line 279
    .line 280
    if-eqz v4, :cond_e

    .line 281
    .line 282
    invoke-virtual {v15, v3}, Lz0/q;->H(Loi/a;)V

    .line 283
    .line 284
    .line 285
    goto :goto_b

    .line 286
    :cond_e
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 287
    .line 288
    .line 289
    :goto_b
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 290
    .line 291
    invoke-static {v2, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 292
    .line 293
    .line 294
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 295
    .line 296
    invoke-static {v14, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 297
    .line 298
    .line 299
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 300
    .line 301
    iget-boolean v3, v15, Lz0/q;->S:Z

    .line 302
    .line 303
    if-nez v3, :cond_f

    .line 304
    .line 305
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v3

    .line 317
    if-nez v3, :cond_10

    .line 318
    .line 319
    :cond_f
    invoke-static {v13, v15, v13, v2}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 320
    .line 321
    .line 322
    :cond_10
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 323
    .line 324
    invoke-static {v1, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 325
    .line 326
    .line 327
    shr-int/lit8 v1, v0, 0x1b

    .line 328
    .line 329
    and-int/lit8 v1, v1, 0xe

    .line 330
    .line 331
    shr-int/lit8 v2, v0, 0xc

    .line 332
    .line 333
    and-int/lit8 v2, v2, 0x70

    .line 334
    .line 335
    or-int/2addr v1, v2

    .line 336
    invoke-static {v11, v7, v15, v1}, Lw0/U0;->g(Lw0/F0;Lx0/M;Lz0/n;I)V

    .line 337
    .line 338
    .line 339
    shl-int/lit8 v1, v0, 0x3

    .line 340
    .line 341
    and-int/lit16 v1, v1, 0x3f0

    .line 342
    .line 343
    and-int/lit16 v2, v0, 0x1c00

    .line 344
    .line 345
    or-int/2addr v1, v2

    .line 346
    const v2, 0xe000

    .line 347
    .line 348
    .line 349
    and-int/2addr v2, v0

    .line 350
    or-int/2addr v1, v2

    .line 351
    const/high16 v2, 0x70000

    .line 352
    .line 353
    and-int/2addr v2, v0

    .line 354
    or-int/2addr v1, v2

    .line 355
    const/high16 v2, 0x380000

    .line 356
    .line 357
    and-int/2addr v2, v0

    .line 358
    or-int/2addr v1, v2

    .line 359
    const/high16 v2, 0x1c00000

    .line 360
    .line 361
    and-int/2addr v2, v0

    .line 362
    or-int/2addr v1, v2

    .line 363
    const/high16 v2, 0xe000000

    .line 364
    .line 365
    and-int/2addr v2, v0

    .line 366
    or-int/2addr v1, v2

    .line 367
    const/high16 v2, 0x70000000

    .line 368
    .line 369
    and-int/2addr v0, v2

    .line 370
    or-int v16, v1, v0

    .line 371
    .line 372
    move/from16 v0, p11

    .line 373
    .line 374
    move-object v13, v10

    .line 375
    move-object v14, v11

    .line 376
    move-object v10, v7

    .line 377
    move-object v11, v8

    .line 378
    move-object/from16 v7, p1

    .line 379
    .line 380
    move-object/from16 v8, p4

    .line 381
    .line 382
    invoke-static/range {v5 .. v16}, Lw0/h1;->d(LU/L;Ljava/lang/Long;Ljava/lang/Long;Loi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;Lz0/n;I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 386
    .line 387
    .line 388
    goto :goto_c

    .line 389
    :cond_11
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 390
    .line 391
    .line 392
    :goto_c
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 393
    .line 394
    .line 395
    move-result-object v13

    .line 396
    if-eqz v13, :cond_12

    .line 397
    .line 398
    new-instance v0, Lw0/c1;

    .line 399
    .line 400
    move-object/from16 v1, p0

    .line 401
    .line 402
    move-object/from16 v2, p1

    .line 403
    .line 404
    move-wide/from16 v3, p2

    .line 405
    .line 406
    move-object/from16 v5, p4

    .line 407
    .line 408
    move-object/from16 v6, p5

    .line 409
    .line 410
    move-object/from16 v7, p6

    .line 411
    .line 412
    move-object/from16 v8, p7

    .line 413
    .line 414
    move-object/from16 v9, p8

    .line 415
    .line 416
    move-object/from16 v10, p9

    .line 417
    .line 418
    move-object/from16 v11, p10

    .line 419
    .line 420
    move/from16 v12, p12

    .line 421
    .line 422
    invoke-direct/range {v0 .. v12}, Lw0/c1;-><init>(Ljava/lang/Long;Ljava/lang/Long;JLoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;I)V

    .line 423
    .line 424
    .line 425
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 426
    .line 427
    :cond_12
    return-void
.end method

.method public static final c(Ljava/lang/Long;Ljava/lang/Long;JILoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;Lz0/n;I)V
    .locals 25

    .line 1
    move/from16 v5, p4

    .line 2
    .line 3
    const v0, 0x250422db

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p13

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v11

    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x2

    .line 23
    :goto_0
    or-int v0, p14, v0

    .line 24
    .line 25
    move-object/from16 v14, p1

    .line 26
    .line 27
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/16 v7, 0x20

    .line 32
    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    move v4, v7

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v4, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v4

    .line 40
    move-wide/from16 v8, p2

    .line 41
    .line 42
    invoke-virtual {v11, v8, v9}, Lz0/q;->f(J)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    const/16 v4, 0x100

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v4, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v4

    .line 54
    invoke-virtual {v11, v5}, Lz0/q;->e(I)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    const/16 v4, 0x800

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v4, 0x400

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v4

    .line 66
    move-object/from16 v4, p5

    .line 67
    .line 68
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    if-eqz v10, :cond_4

    .line 73
    .line 74
    const/16 v10, 0x4000

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v10, 0x2000

    .line 78
    .line 79
    :goto_4
    or-int/2addr v0, v10

    .line 80
    move-object/from16 v10, p6

    .line 81
    .line 82
    invoke-virtual {v11, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    if-eqz v12, :cond_5

    .line 87
    .line 88
    const/high16 v12, 0x20000

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    const/high16 v12, 0x10000

    .line 92
    .line 93
    :goto_5
    or-int/2addr v0, v12

    .line 94
    move-object/from16 v12, p7

    .line 95
    .line 96
    invoke-virtual {v11, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    if-eqz v13, :cond_6

    .line 101
    .line 102
    const/high16 v13, 0x100000

    .line 103
    .line 104
    goto :goto_6

    .line 105
    :cond_6
    const/high16 v13, 0x80000

    .line 106
    .line 107
    :goto_6
    or-int/2addr v0, v13

    .line 108
    move-object/from16 v13, p8

    .line 109
    .line 110
    invoke-virtual {v11, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v15

    .line 114
    if-eqz v15, :cond_7

    .line 115
    .line 116
    const/high16 v15, 0x800000

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_7
    const/high16 v15, 0x400000

    .line 120
    .line 121
    :goto_7
    or-int/2addr v0, v15

    .line 122
    move-object/from16 v15, p9

    .line 123
    .line 124
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v16

    .line 128
    if-eqz v16, :cond_8

    .line 129
    .line 130
    const/high16 v16, 0x4000000

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_8
    const/high16 v16, 0x2000000

    .line 134
    .line 135
    :goto_8
    or-int v0, v0, v16

    .line 136
    .line 137
    move-object/from16 v2, p10

    .line 138
    .line 139
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v16

    .line 143
    if-eqz v16, :cond_9

    .line 144
    .line 145
    const/high16 v16, 0x20000000

    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_9
    const/high16 v16, 0x10000000

    .line 149
    .line 150
    :goto_9
    or-int v0, v0, v16

    .line 151
    .line 152
    move-object/from16 v3, p11

    .line 153
    .line 154
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v17

    .line 158
    if-eqz v17, :cond_a

    .line 159
    .line 160
    const/16 v16, 0x4

    .line 161
    .line 162
    :goto_a
    move-object/from16 v6, p12

    .line 163
    .line 164
    goto :goto_b

    .line 165
    :cond_a
    const/16 v16, 0x2

    .line 166
    .line 167
    goto :goto_a

    .line 168
    :goto_b
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v17

    .line 172
    if-eqz v17, :cond_b

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_b
    const/16 v7, 0x10

    .line 176
    .line 177
    :goto_c
    or-int v7, v16, v7

    .line 178
    .line 179
    const v16, 0x12492493

    .line 180
    .line 181
    .line 182
    move/from16 p13, v0

    .line 183
    .line 184
    and-int v0, p13, v16

    .line 185
    .line 186
    const v1, 0x12492492

    .line 187
    .line 188
    .line 189
    if-ne v0, v1, :cond_d

    .line 190
    .line 191
    and-int/lit8 v0, v7, 0x13

    .line 192
    .line 193
    const/16 v1, 0x12

    .line 194
    .line 195
    if-eq v0, v1, :cond_c

    .line 196
    .line 197
    goto :goto_d

    .line 198
    :cond_c
    const/4 v0, 0x0

    .line 199
    goto :goto_e

    .line 200
    :cond_d
    :goto_d
    const/4 v0, 0x1

    .line 201
    :goto_e
    and-int/lit8 v1, p13, 0x1

    .line 202
    .line 203
    invoke-virtual {v11, v1, v0}, Lz0/q;->s(IZ)Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_f

    .line 208
    .line 209
    sget-object v0, Ly0/A;->FastEffects:Ly0/A;

    .line 210
    .line 211
    invoke-static {v0, v11}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 216
    .line 217
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 222
    .line 223
    if-ne v7, v2, :cond_e

    .line 224
    .line 225
    new-instance v7, Lcom/apple/android/music/common/views/N0;

    .line 226
    .line 227
    const/4 v2, 0x5

    .line 228
    invoke-direct {v7, v2}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_e
    check-cast v7, Loi/l;

    .line 235
    .line 236
    const/4 v2, 0x0

    .line 237
    invoke-static {v1, v2, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    new-instance v6, Lw0/y1;

    .line 242
    .line 243
    invoke-direct {v6, v5}, Lw0/y1;-><init>(I)V

    .line 244
    .line 245
    .line 246
    new-instance v12, Lw0/i1;

    .line 247
    .line 248
    move-object/from16 v19, p7

    .line 249
    .line 250
    move-object/from16 v22, p10

    .line 251
    .line 252
    move-object/from16 v24, p12

    .line 253
    .line 254
    move-object/from16 v23, v3

    .line 255
    .line 256
    move-object/from16 v17, v4

    .line 257
    .line 258
    move-object/from16 v18, v10

    .line 259
    .line 260
    move-object/from16 v20, v13

    .line 261
    .line 262
    move-object/from16 v21, v15

    .line 263
    .line 264
    move-object/from16 v13, p0

    .line 265
    .line 266
    move-wide v15, v8

    .line 267
    invoke-direct/range {v12 .. v24}, Lw0/i1;-><init>(Ljava/lang/Long;Ljava/lang/Long;JLoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;)V

    .line 268
    .line 269
    .line 270
    const v1, -0x2e1fae41

    .line 271
    .line 272
    .line 273
    const/4 v2, 0x1

    .line 274
    invoke-static {v1, v2, v12, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    shr-int/lit8 v1, p13, 0x9

    .line 279
    .line 280
    and-int/lit8 v1, v1, 0xe

    .line 281
    .line 282
    or-int/lit16 v12, v1, 0x6000

    .line 283
    .line 284
    const/16 v13, 0x8

    .line 285
    .line 286
    const/4 v9, 0x0

    .line 287
    move-object v8, v0

    .line 288
    invoke-static/range {v6 .. v13}, LH/l0;->b(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 289
    .line 290
    .line 291
    goto :goto_f

    .line 292
    :cond_f
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 293
    .line 294
    .line 295
    :goto_f
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 296
    .line 297
    .line 298
    move-result-object v15

    .line 299
    if-eqz v15, :cond_10

    .line 300
    .line 301
    new-instance v0, Lw0/b1;

    .line 302
    .line 303
    move-object/from16 v1, p0

    .line 304
    .line 305
    move-object/from16 v2, p1

    .line 306
    .line 307
    move-wide/from16 v3, p2

    .line 308
    .line 309
    move-object/from16 v6, p5

    .line 310
    .line 311
    move-object/from16 v7, p6

    .line 312
    .line 313
    move-object/from16 v8, p7

    .line 314
    .line 315
    move-object/from16 v9, p8

    .line 316
    .line 317
    move-object/from16 v10, p9

    .line 318
    .line 319
    move-object/from16 v11, p10

    .line 320
    .line 321
    move-object/from16 v12, p11

    .line 322
    .line 323
    move-object/from16 v13, p12

    .line 324
    .line 325
    move/from16 v14, p14

    .line 326
    .line 327
    invoke-direct/range {v0 .. v14}, Lw0/b1;-><init>(Ljava/lang/Long;Ljava/lang/Long;JILoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;I)V

    .line 328
    .line 329
    .line 330
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 331
    .line 332
    :cond_10
    return-void
.end method

.method public static final d(LU/L;Ljava/lang/Long;Ljava/lang/Long;Loi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;Lz0/n;I)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LU/L;",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Loi/p<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Lx0/M;",
            "Lui/f;",
            "Lw0/H0;",
            "Lw0/Z3;",
            "Lw0/F0;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    move-object/from16 v4, p6

    .line 6
    .line 7
    move/from16 v12, p11

    .line 8
    .line 9
    const v0, 0x4af1de09    # 7925508.5f

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p10

    .line 13
    .line 14
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v13

    .line 18
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, v12

    .line 28
    and-int/lit8 v2, v12, 0x30

    .line 29
    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    move-object/from16 v2, p1

    .line 33
    .line 34
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v3

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move-object/from16 v2, p1

    .line 48
    .line 49
    :goto_2
    and-int/lit16 v3, v12, 0x180

    .line 50
    .line 51
    if-nez v3, :cond_4

    .line 52
    .line 53
    move-object/from16 v3, p2

    .line 54
    .line 55
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    const/16 v5, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v5, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v5

    .line 67
    :goto_4
    move-object/from16 v3, p3

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_4
    move-object/from16 v3, p2

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :goto_5
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_5

    .line 78
    .line 79
    const/16 v5, 0x800

    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_5
    const/16 v5, 0x400

    .line 83
    .line 84
    :goto_6
    or-int/2addr v0, v5

    .line 85
    move-object/from16 v15, p4

    .line 86
    .line 87
    invoke-virtual {v13, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    const/16 v7, 0x4000

    .line 92
    .line 93
    if-eqz v5, :cond_6

    .line 94
    .line 95
    move v5, v7

    .line 96
    goto :goto_7

    .line 97
    :cond_6
    const/16 v5, 0x2000

    .line 98
    .line 99
    :goto_7
    or-int/2addr v0, v5

    .line 100
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_7

    .line 105
    .line 106
    const/high16 v5, 0x20000

    .line 107
    .line 108
    goto :goto_8

    .line 109
    :cond_7
    const/high16 v5, 0x10000

    .line 110
    .line 111
    :goto_8
    or-int/2addr v0, v5

    .line 112
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    if-eqz v5, :cond_8

    .line 117
    .line 118
    const/high16 v5, 0x100000

    .line 119
    .line 120
    goto :goto_9

    .line 121
    :cond_8
    const/high16 v5, 0x80000

    .line 122
    .line 123
    :goto_9
    or-int/2addr v0, v5

    .line 124
    move-object/from16 v8, p7

    .line 125
    .line 126
    invoke-virtual {v13, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_9

    .line 131
    .line 132
    const/high16 v5, 0x800000

    .line 133
    .line 134
    goto :goto_a

    .line 135
    :cond_9
    const/high16 v5, 0x400000

    .line 136
    .line 137
    :goto_a
    or-int/2addr v0, v5

    .line 138
    move-object/from16 v9, p8

    .line 139
    .line 140
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_a

    .line 145
    .line 146
    const/high16 v5, 0x4000000

    .line 147
    .line 148
    goto :goto_b

    .line 149
    :cond_a
    const/high16 v5, 0x2000000

    .line 150
    .line 151
    :goto_b
    or-int/2addr v0, v5

    .line 152
    move-object/from16 v10, p9

    .line 153
    .line 154
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-eqz v5, :cond_b

    .line 159
    .line 160
    const/high16 v5, 0x20000000

    .line 161
    .line 162
    goto :goto_c

    .line 163
    :cond_b
    const/high16 v5, 0x10000000

    .line 164
    .line 165
    :goto_c
    or-int v16, v0, v5

    .line 166
    .line 167
    const v0, 0x12492493

    .line 168
    .line 169
    .line 170
    and-int v0, v16, v0

    .line 171
    .line 172
    const/4 v5, 0x1

    .line 173
    const v11, 0x12492492

    .line 174
    .line 175
    .line 176
    const/16 v17, 0x0

    .line 177
    .line 178
    if-eq v0, v11, :cond_c

    .line 179
    .line 180
    move v0, v5

    .line 181
    goto :goto_d

    .line 182
    :cond_c
    move/from16 v0, v17

    .line 183
    .line 184
    :goto_d
    and-int/lit8 v11, v16, 0x1

    .line 185
    .line 186
    invoke-virtual {v13, v11, v0}, Lz0/q;->s(IZ)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_13

    .line 191
    .line 192
    invoke-virtual {v6}, Lx0/M;->g()Lx0/L;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 205
    .line 206
    if-nez v0, :cond_d

    .line 207
    .line 208
    if-ne v11, v14, :cond_e

    .line 209
    .line 210
    :cond_d
    iget v0, v4, Lui/d;->a:I

    .line 211
    .line 212
    invoke-virtual {v6, v0, v5}, Lx0/M;->e(II)Lx0/P;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    invoke-virtual {v13, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_e
    check-cast v11, Lx0/P;

    .line 220
    .line 221
    sget-object v0, Ly0/n;->f:Ly0/V;

    .line 222
    .line 223
    invoke-static {v0, v13}, Lw0/o6;->a(Ly0/V;Lz0/n;)Lz1/X;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    move-object/from16 v18, v0

    .line 228
    .line 229
    new-instance v0, Lw0/h1$b;

    .line 230
    .line 231
    move v12, v5

    .line 232
    move-object v7, v11

    .line 233
    move-object/from16 v19, v18

    .line 234
    .line 235
    move-object v5, v4

    .line 236
    move-object v11, v9

    .line 237
    move-object/from16 v9, p9

    .line 238
    .line 239
    move-object v4, v1

    .line 240
    move-object v1, v2

    .line 241
    move-object/from16 v2, p2

    .line 242
    .line 243
    invoke-direct/range {v0 .. v11}, Lw0/h1$b;-><init>(Ljava/lang/Long;Ljava/lang/Long;Loi/p;LU/L;Lui/f;Lx0/M;Lx0/P;Lw0/H0;Lw0/F0;Lx0/L;Lw0/Z3;)V

    .line 244
    .line 245
    .line 246
    move-object v4, v5

    .line 247
    const v1, 0x4103e1b8

    .line 248
    .line 249
    .line 250
    invoke-static {v1, v12, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    const/16 v1, 0x30

    .line 255
    .line 256
    move-object/from16 v2, v19

    .line 257
    .line 258
    invoke-static {v2, v0, v13, v1}, Lw0/S5;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 259
    .line 260
    .line 261
    and-int/lit8 v0, v16, 0xe

    .line 262
    .line 263
    const/4 v1, 0x4

    .line 264
    if-ne v0, v1, :cond_f

    .line 265
    .line 266
    move v5, v12

    .line 267
    goto :goto_e

    .line 268
    :cond_f
    move/from16 v5, v17

    .line 269
    .line 270
    :goto_e
    const v0, 0xe000

    .line 271
    .line 272
    .line 273
    and-int v0, v16, v0

    .line 274
    .line 275
    const/16 v1, 0x4000

    .line 276
    .line 277
    if-ne v0, v1, :cond_10

    .line 278
    .line 279
    goto :goto_f

    .line 280
    :cond_10
    move/from16 v12, v17

    .line 281
    .line 282
    :goto_f
    or-int v0, v5, v12

    .line 283
    .line 284
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    or-int/2addr v0, v1

    .line 289
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    or-int/2addr v0, v1

    .line 294
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    if-nez v0, :cond_12

    .line 299
    .line 300
    if-ne v1, v14, :cond_11

    .line 301
    .line 302
    goto :goto_10

    .line 303
    :cond_11
    move-object v0, v1

    .line 304
    move-object/from16 v1, p0

    .line 305
    .line 306
    goto :goto_11

    .line 307
    :cond_12
    :goto_10
    new-instance v0, Lw0/h1$c;

    .line 308
    .line 309
    const/4 v5, 0x0

    .line 310
    move-object/from16 v1, p0

    .line 311
    .line 312
    move-object v3, v6

    .line 313
    move-object v2, v15

    .line 314
    invoke-direct/range {v0 .. v5}, Lw0/h1$c;-><init>(LU/L;Loi/l;Lx0/M;Lui/f;Lkotlin/coroutines/Continuation;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :goto_11
    check-cast v0, Loi/p;

    .line 321
    .line 322
    invoke-static {v1, v0, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 323
    .line 324
    .line 325
    goto :goto_12

    .line 326
    :cond_13
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 327
    .line 328
    .line 329
    :goto_12
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 330
    .line 331
    .line 332
    move-result-object v12

    .line 333
    if-eqz v12, :cond_14

    .line 334
    .line 335
    new-instance v0, Lw0/d1;

    .line 336
    .line 337
    move-object/from16 v2, p1

    .line 338
    .line 339
    move-object/from16 v3, p2

    .line 340
    .line 341
    move-object/from16 v4, p3

    .line 342
    .line 343
    move-object/from16 v5, p4

    .line 344
    .line 345
    move-object/from16 v6, p5

    .line 346
    .line 347
    move-object/from16 v7, p6

    .line 348
    .line 349
    move-object/from16 v8, p7

    .line 350
    .line 351
    move-object/from16 v9, p8

    .line 352
    .line 353
    move-object/from16 v10, p9

    .line 354
    .line 355
    move/from16 v11, p11

    .line 356
    .line 357
    invoke-direct/range {v0 .. v11}, Lw0/d1;-><init>(LU/L;Ljava/lang/Long;Ljava/lang/Long;Loi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;I)V

    .line 358
    .line 359
    .line 360
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 361
    .line 362
    :cond_14
    return-void
.end method
