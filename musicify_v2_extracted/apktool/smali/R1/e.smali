.class public final LR1/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LR1/e$h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LR1/e$h;->a:LR1/e$h;

    .line 2
    .line 3
    sput-object v0, LR1/e;->a:LR1/e$h;

    .line 4
    .line 5
    return-void
.end method

.method public static final a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "LO0/i;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v6, p6

    .line 6
    .line 7
    const v0, -0xabaf393

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p5

    .line 11
    .line 12
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v7

    .line 16
    and-int/lit8 v0, v6, 0x6

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v6

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v6

    .line 32
    :goto_1
    and-int/lit8 v3, v6, 0x30

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v3, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v3

    .line 48
    :cond_3
    and-int/lit8 v3, p7, 0x4

    .line 49
    .line 50
    if-eqz v3, :cond_5

    .line 51
    .line 52
    or-int/lit16 v0, v0, 0x180

    .line 53
    .line 54
    :cond_4
    move-object/from16 v4, p2

    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_5
    and-int/lit16 v4, v6, 0x180

    .line 58
    .line 59
    if-nez v4, :cond_4

    .line 60
    .line 61
    move-object/from16 v4, p2

    .line 62
    .line 63
    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_6

    .line 68
    .line 69
    const/16 v5, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_6
    const/16 v5, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v0, v5

    .line 75
    :goto_4
    and-int/lit8 v5, p7, 0x8

    .line 76
    .line 77
    if-eqz v5, :cond_8

    .line 78
    .line 79
    or-int/lit16 v0, v0, 0xc00

    .line 80
    .line 81
    :cond_7
    move-object/from16 v8, p3

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_8
    and-int/lit16 v8, v6, 0xc00

    .line 85
    .line 86
    if-nez v8, :cond_7

    .line 87
    .line 88
    move-object/from16 v8, p3

    .line 89
    .line 90
    invoke-virtual {v7, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-eqz v9, :cond_9

    .line 95
    .line 96
    const/16 v9, 0x800

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_9
    const/16 v9, 0x400

    .line 100
    .line 101
    :goto_5
    or-int/2addr v0, v9

    .line 102
    :goto_6
    and-int/lit8 v9, p7, 0x10

    .line 103
    .line 104
    if-eqz v9, :cond_b

    .line 105
    .line 106
    or-int/lit16 v0, v0, 0x6000

    .line 107
    .line 108
    :cond_a
    move-object/from16 v10, p4

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_b
    and-int/lit16 v10, v6, 0x6000

    .line 112
    .line 113
    if-nez v10, :cond_a

    .line 114
    .line 115
    move-object/from16 v10, p4

    .line 116
    .line 117
    invoke-virtual {v7, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    if-eqz v11, :cond_c

    .line 122
    .line 123
    const/16 v11, 0x4000

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_c
    const/16 v11, 0x2000

    .line 127
    .line 128
    :goto_7
    or-int/2addr v0, v11

    .line 129
    :goto_8
    and-int/lit16 v11, v0, 0x2493

    .line 130
    .line 131
    const/16 v12, 0x2492

    .line 132
    .line 133
    if-eq v11, v12, :cond_d

    .line 134
    .line 135
    const/4 v11, 0x1

    .line 136
    goto :goto_9

    .line 137
    :cond_d
    const/4 v11, 0x0

    .line 138
    :goto_9
    and-int/lit8 v12, v0, 0x1

    .line 139
    .line 140
    invoke-virtual {v7, v12, v11}, Lz0/q;->s(IZ)Z

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_16

    .line 145
    .line 146
    if-eqz v3, :cond_e

    .line 147
    .line 148
    const/4 v4, 0x0

    .line 149
    :cond_e
    sget-object v3, LR1/e;->a:LR1/e$h;

    .line 150
    .line 151
    if-eqz v5, :cond_f

    .line 152
    .line 153
    move-object v5, v3

    .line 154
    goto :goto_a

    .line 155
    :cond_f
    move-object v5, v8

    .line 156
    :goto_a
    if-eqz v9, :cond_10

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    move-object v3, v10

    .line 160
    :goto_b
    iget-wide v8, v7, Lz0/q;->T:J

    .line 161
    .line 162
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    sget-object v8, LR1/k;->a:LR1/k;

    .line 167
    .line 168
    invoke-interface {v2, v8}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    sget-object v10, LT0/J$a;->a:LT0/J$a;

    .line 173
    .line 174
    invoke-interface {v8, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    sget-object v10, LR1/p;->a:LR1/p;

    .line 179
    .line 180
    invoke-interface {v8, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    sget-object v10, LR1/m;->a:LR1/m;

    .line 185
    .line 186
    invoke-interface {v8, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    invoke-static {v8, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    sget-object v10, Lp1/o0;->h:Lz0/E1;

    .line 195
    .line 196
    invoke-virtual {v7, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    check-cast v10, LO1/c;

    .line 201
    .line 202
    sget-object v12, Lp1/o0;->n:Lz0/E1;

    .line 203
    .line 204
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    check-cast v12, LO1/n;

    .line 209
    .line 210
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    const/16 p5, 0x0

    .line 215
    .line 216
    sget-object v11, Lq3/c;->a:Lz0/O0;

    .line 217
    .line 218
    invoke-virtual {v7, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v11

    .line 222
    check-cast v11, Landroidx/lifecycle/C;

    .line 223
    .line 224
    sget-object v13, Ll5/a;->a:Lz0/O0;

    .line 225
    .line 226
    invoke-virtual {v7, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v13

    .line 230
    check-cast v13, Lk5/e;

    .line 231
    .line 232
    iget-object v15, v7, Lz0/q;->a:Lp/b;

    .line 233
    .line 234
    if-eqz v4, :cond_13

    .line 235
    .line 236
    move/from16 v16, v0

    .line 237
    .line 238
    const v0, 0x4e50c9b8    # 8.757202E8f

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 242
    .line 243
    .line 244
    and-int/lit8 v0, v16, 0xe

    .line 245
    .line 246
    invoke-static {v1, v7, v0}, LR1/e;->d(Loi/l;Lz0/n;I)Loi/a;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    instance-of v15, v15, Lo1/M0;

    .line 251
    .line 252
    if-eqz v15, :cond_12

    .line 253
    .line 254
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 255
    .line 256
    .line 257
    iget-boolean v15, v7, Lz0/q;->S:Z

    .line 258
    .line 259
    if-eqz v15, :cond_11

    .line 260
    .line 261
    invoke-virtual {v7, v0}, Lz0/q;->H(Loi/a;)V

    .line 262
    .line 263
    .line 264
    :goto_c
    move-object v0, v13

    .line 265
    move-object v13, v12

    .line 266
    move-object v12, v0

    .line 267
    const/4 v0, 0x1

    .line 268
    goto :goto_d

    .line 269
    :cond_11
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 270
    .line 271
    .line 272
    goto :goto_c

    .line 273
    :goto_d
    invoke-static/range {v7 .. v14}, LR1/e;->e(Lz0/n;LO0/i;ILO1/c;Landroidx/lifecycle/C;Lk5/e;LO1/n;Lz0/G;)V

    .line 274
    .line 275
    .line 276
    sget-object v8, LR1/e$b;->a:LR1/e$b;

    .line 277
    .line 278
    invoke-static {v4, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    sget-object v8, LR1/e$c;->a:LR1/e$c;

    .line 282
    .line 283
    invoke-static {v3, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 284
    .line 285
    .line 286
    sget-object v8, LR1/e$d;->a:LR1/e$d;

    .line 287
    .line 288
    invoke-static {v5, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 292
    .line 293
    .line 294
    const/4 v0, 0x0

    .line 295
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 296
    .line 297
    .line 298
    goto :goto_f

    .line 299
    :cond_12
    invoke-static {}, LNj/K;->g()V

    .line 300
    .line 301
    .line 302
    throw p5

    .line 303
    :cond_13
    move-object/from16 v16, v13

    .line 304
    .line 305
    move-object v13, v12

    .line 306
    move-object/from16 v12, v16

    .line 307
    .line 308
    move/from16 v16, v0

    .line 309
    .line 310
    const v0, 0x4e5ddecf    # 9.305917E8f

    .line 311
    .line 312
    .line 313
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 314
    .line 315
    .line 316
    and-int/lit8 v0, v16, 0xe

    .line 317
    .line 318
    invoke-static {v1, v7, v0}, LR1/e;->d(Loi/l;Lz0/n;I)Loi/a;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    instance-of v15, v15, Lo1/M0;

    .line 323
    .line 324
    if-eqz v15, :cond_15

    .line 325
    .line 326
    invoke-virtual {v7}, Lz0/q;->l()V

    .line 327
    .line 328
    .line 329
    iget-boolean v15, v7, Lz0/q;->S:Z

    .line 330
    .line 331
    if-eqz v15, :cond_14

    .line 332
    .line 333
    invoke-virtual {v7, v0}, Lz0/q;->H(Loi/a;)V

    .line 334
    .line 335
    .line 336
    goto :goto_e

    .line 337
    :cond_14
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 338
    .line 339
    .line 340
    :goto_e
    invoke-static/range {v7 .. v14}, LR1/e;->e(Lz0/n;LO0/i;ILO1/c;Landroidx/lifecycle/C;Lk5/e;LO1/n;Lz0/G;)V

    .line 341
    .line 342
    .line 343
    sget-object v0, LR1/e$e;->a:LR1/e$e;

    .line 344
    .line 345
    invoke-static {v3, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 346
    .line 347
    .line 348
    sget-object v0, LR1/e$f;->a:LR1/e$f;

    .line 349
    .line 350
    invoke-static {v5, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 351
    .line 352
    .line 353
    const/4 v0, 0x1

    .line 354
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 355
    .line 356
    .line 357
    const/4 v0, 0x0

    .line 358
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 359
    .line 360
    .line 361
    :goto_f
    move-object/from16 v17, v5

    .line 362
    .line 363
    move-object v5, v3

    .line 364
    move-object v3, v4

    .line 365
    move-object/from16 v4, v17

    .line 366
    .line 367
    goto :goto_10

    .line 368
    :cond_15
    invoke-static {}, LNj/K;->g()V

    .line 369
    .line 370
    .line 371
    throw p5

    .line 372
    :cond_16
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 373
    .line 374
    .line 375
    move-object v3, v4

    .line 376
    move-object v4, v8

    .line 377
    move-object v5, v10

    .line 378
    :goto_10
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 379
    .line 380
    .line 381
    move-result-object v8

    .line 382
    if-eqz v8, :cond_17

    .line 383
    .line 384
    new-instance v0, LR1/e$g;

    .line 385
    .line 386
    move/from16 v7, p7

    .line 387
    .line 388
    invoke-direct/range {v0 .. v7}, LR1/e$g;-><init>(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;II)V

    .line 389
    .line 390
    .line 391
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 392
    .line 393
    :cond_17
    return-void
.end method

.method public static final b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "LO0/i;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, -0x6a521d79

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x2

    .line 21
    :goto_0
    or-int/2addr p3, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p3, p4

    .line 24
    :goto_1
    and-int/lit8 v0, p5, 0x2

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    or-int/lit8 p3, p3, 0x30

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_2
    and-int/lit8 v1, p4, 0x30

    .line 32
    .line 33
    if-nez v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    const/16 v1, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v1, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr p3, v1

    .line 47
    :cond_4
    :goto_3
    and-int/lit8 v1, p5, 0x4

    .line 48
    .line 49
    if-eqz v1, :cond_5

    .line 50
    .line 51
    or-int/lit16 p3, p3, 0x180

    .line 52
    .line 53
    goto :goto_5

    .line 54
    :cond_5
    and-int/lit16 v2, p4, 0x180

    .line 55
    .line 56
    if-nez v2, :cond_7

    .line 57
    .line 58
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_6

    .line 63
    .line 64
    const/16 v2, 0x100

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_6
    const/16 v2, 0x80

    .line 68
    .line 69
    :goto_4
    or-int/2addr p3, v2

    .line 70
    :cond_7
    :goto_5
    and-int/lit16 v2, p3, 0x93

    .line 71
    .line 72
    const/16 v3, 0x92

    .line 73
    .line 74
    if-eq v2, v3, :cond_8

    .line 75
    .line 76
    const/4 v2, 0x1

    .line 77
    goto :goto_6

    .line 78
    :cond_8
    const/4 v2, 0x0

    .line 79
    :goto_6
    and-int/lit8 v3, p3, 0x1

    .line 80
    .line 81
    invoke-virtual {v6, v3, v2}, Lz0/q;->s(IZ)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_b

    .line 86
    .line 87
    if-eqz v0, :cond_9

    .line 88
    .line 89
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 90
    .line 91
    :cond_9
    move-object v2, p1

    .line 92
    sget-object v4, LR1/e;->a:LR1/e$h;

    .line 93
    .line 94
    if-eqz v1, :cond_a

    .line 95
    .line 96
    move-object v5, v4

    .line 97
    goto :goto_7

    .line 98
    :cond_a
    move-object v5, p2

    .line 99
    :goto_7
    and-int/lit8 p1, p3, 0xe

    .line 100
    .line 101
    or-int/lit16 p1, p1, 0xc00

    .line 102
    .line 103
    and-int/lit8 p2, p3, 0x70

    .line 104
    .line 105
    or-int/2addr p1, p2

    .line 106
    const p2, 0xe000

    .line 107
    .line 108
    .line 109
    shl-int/lit8 p3, p3, 0x6

    .line 110
    .line 111
    and-int/2addr p2, p3

    .line 112
    or-int v7, p1, p2

    .line 113
    .line 114
    const/4 v8, 0x4

    .line 115
    const/4 v3, 0x0

    .line 116
    move-object v1, p0

    .line 117
    invoke-static/range {v1 .. v8}, LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V

    .line 118
    .line 119
    .line 120
    move-object p2, v2

    .line 121
    move-object p3, v5

    .line 122
    goto :goto_8

    .line 123
    :cond_b
    move-object v1, p0

    .line 124
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 125
    .line 126
    .line 127
    move-object p3, p2

    .line 128
    move-object p2, p1

    .line 129
    :goto_8
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_c

    .line 134
    .line 135
    new-instance p0, LR1/e$a;

    .line 136
    .line 137
    move-object p1, v1

    .line 138
    invoke-direct/range {p0 .. p5}, LR1/e$a;-><init>(Loi/l;LO0/i;Loi/l;II)V

    .line 139
    .line 140
    .line 141
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 142
    .line 143
    :cond_c
    return-void
.end method

.method public static final c(Lo1/E;)LR1/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->M:LR1/s;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "Required value was null."

    .line 7
    .line 8
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    throw p0
.end method

.method public static final d(Loi/l;Lz0/n;I)Loi/a;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Lz0/n;",
            "I)",
            "Loi/a<",
            "Lo1/E;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lz0/n;->m()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result v7

    .line 9
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    move-object v3, v0

    .line 16
    check-cast v3, Landroid/content/Context;

    .line 17
    .line 18
    invoke-interface {p1}, Lz0/n;->L()Lz0/q$b;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    sget-object v0, LL0/q;->a:Lz0/E1;

    .line 23
    .line 24
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v6, v0

    .line 29
    check-cast v6, LL0/n;

    .line 30
    .line 31
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 32
    .line 33
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v8, v0

    .line 38
    check-cast v8, Landroid/view/View;

    .line 39
    .line 40
    invoke-interface {p1, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    and-int/lit8 v1, p2, 0xe

    .line 45
    .line 46
    xor-int/lit8 v1, v1, 0x6

    .line 47
    .line 48
    const/4 v2, 0x4

    .line 49
    if-le v1, v2, :cond_0

    .line 50
    .line 51
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    :cond_0
    and-int/lit8 p2, p2, 0x6

    .line 58
    .line 59
    if-ne p2, v2, :cond_2

    .line 60
    .line 61
    :cond_1
    const/4 p2, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 p2, 0x0

    .line 64
    :goto_0
    or-int/2addr p2, v0

    .line 65
    invoke-interface {p1, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    or-int/2addr p2, v0

    .line 70
    invoke-interface {p1, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    or-int/2addr p2, v0

    .line 75
    invoke-interface {p1, v7}, Lz0/n;->e(I)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    or-int/2addr p2, v0

    .line 80
    invoke-interface {p1, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    or-int/2addr p2, v0

    .line 85
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-nez p2, :cond_3

    .line 90
    .line 91
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 92
    .line 93
    if-ne v0, p2, :cond_4

    .line 94
    .line 95
    :cond_3
    new-instance v2, LR1/e$i;

    .line 96
    .line 97
    move-object v4, p0

    .line 98
    invoke-direct/range {v2 .. v8}, LR1/e$i;-><init>(Landroid/content/Context;Loi/l;Lz0/x;LL0/n;ILandroid/view/View;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v0, v2

    .line 105
    :cond_4
    check-cast v0, Loi/a;

    .line 106
    .line 107
    return-object v0
.end method

.method public static final e(Lz0/n;LO0/i;ILO1/c;Landroidx/lifecycle/C;Lk5/e;LO1/n;Lz0/G;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Lz0/n;",
            "LO0/i;",
            "I",
            "LO1/c;",
            "Landroidx/lifecycle/C;",
            "Lk5/e;",
            "LO1/n;",
            "Lz0/G;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lo1/g;->I:Lo1/g$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 7
    .line 8
    invoke-static {p7, v0, p0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 9
    .line 10
    .line 11
    sget-object p7, LR1/e$j;->a:LR1/e$j;

    .line 12
    .line 13
    invoke-static {p1, p7, p0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LR1/e$k;->a:LR1/e$k;

    .line 17
    .line 18
    invoke-static {p3, p1, p0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    .line 20
    .line 21
    sget-object p1, LR1/e$l;->a:LR1/e$l;

    .line 22
    .line 23
    invoke-static {p4, p1, p0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    .line 25
    .line 26
    sget-object p1, LR1/e$m;->a:LR1/e$m;

    .line 27
    .line 28
    invoke-static {p5, p1, p0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, LR1/e$n;->a:LR1/e$n;

    .line 32
    .line 33
    invoke-static {p6, p1, p0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object p2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 41
    .line 42
    invoke-static {p0, p1, p2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
