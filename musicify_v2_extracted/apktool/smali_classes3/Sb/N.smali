.class public final LSb/N;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LSb/P;JLz1/X;Loi/l;Lz0/n;I)V
    .locals 33

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    move/from16 v7, p7

    .line 6
    .line 7
    const-string v0, "badgeType"

    .line 8
    .line 9
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onClick"

    .line 13
    .line 14
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x1415668e

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p6

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v13

    .line 26
    or-int/lit8 v0, v7, 0x6

    .line 27
    .line 28
    and-int/lit8 v1, v7, 0x30

    .line 29
    .line 30
    const/16 v3, 0x20

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    move v1, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/16 v1, 0x10

    .line 43
    .line 44
    :goto_0
    or-int/2addr v0, v1

    .line 45
    :cond_1
    and-int/lit16 v1, v7, 0x180

    .line 46
    .line 47
    move-wide/from16 v10, p2

    .line 48
    .line 49
    if-nez v1, :cond_3

    .line 50
    .line 51
    invoke-virtual {v13, v10, v11}, Lz0/q;->f(J)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    const/16 v1, 0x100

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/16 v1, 0x80

    .line 61
    .line 62
    :goto_1
    or-int/2addr v0, v1

    .line 63
    :cond_3
    and-int/lit16 v1, v7, 0xc00

    .line 64
    .line 65
    move-object/from16 v5, p4

    .line 66
    .line 67
    if-nez v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {v13, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    const/16 v1, 0x800

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    const/16 v1, 0x400

    .line 79
    .line 80
    :goto_2
    or-int/2addr v0, v1

    .line 81
    :cond_5
    and-int/lit16 v1, v7, 0x6000

    .line 82
    .line 83
    const/16 v4, 0x4000

    .line 84
    .line 85
    if-nez v1, :cond_7

    .line 86
    .line 87
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_6

    .line 92
    .line 93
    move v1, v4

    .line 94
    goto :goto_3

    .line 95
    :cond_6
    const/16 v1, 0x2000

    .line 96
    .line 97
    :goto_3
    or-int/2addr v0, v1

    .line 98
    :cond_7
    and-int/lit16 v1, v0, 0x2493

    .line 99
    .line 100
    const/16 v8, 0x2492

    .line 101
    .line 102
    if-ne v1, v8, :cond_9

    .line 103
    .line 104
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_8

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_8
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 112
    .line 113
    .line 114
    move-object/from16 v1, p0

    .line 115
    .line 116
    goto/16 :goto_9

    .line 117
    .line 118
    :cond_9
    :goto_4
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 119
    .line 120
    const v1, -0x1cc9848e

    .line 121
    .line 122
    .line 123
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    .line 124
    .line 125
    .line 126
    const v1, 0xe000

    .line 127
    .line 128
    .line 129
    and-int/2addr v1, v0

    .line 130
    const/4 v9, 0x0

    .line 131
    if-ne v1, v4, :cond_a

    .line 132
    .line 133
    const/4 v1, 0x1

    .line 134
    goto :goto_5

    .line 135
    :cond_a
    move v1, v9

    .line 136
    :goto_5
    and-int/lit8 v4, v0, 0x70

    .line 137
    .line 138
    if-ne v4, v3, :cond_b

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    goto :goto_6

    .line 142
    :cond_b
    move v3, v9

    .line 143
    :goto_6
    or-int/2addr v1, v3

    .line 144
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    if-nez v1, :cond_c

    .line 149
    .line 150
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 151
    .line 152
    if-ne v3, v1, :cond_d

    .line 153
    .line 154
    :cond_c
    new-instance v3, LSb/K;

    .line 155
    .line 156
    const/4 v1, 0x0

    .line 157
    invoke-direct {v3, v6, v1, v2}, LSb/K;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_d
    move-object/from16 v18, v3

    .line 164
    .line 165
    check-cast v18, Loi/a;

    .line 166
    .line 167
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 168
    .line 169
    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    const/16 v17, 0x0

    .line 173
    .line 174
    const/4 v15, 0x0

    .line 175
    const/16 v19, 0xf

    .line 176
    .line 177
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    move-object v3, v14

    .line 182
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 183
    .line 184
    sget-object v12, LS/e;->a:LS/e$k;

    .line 185
    .line 186
    const/16 v14, 0x30

    .line 187
    .line 188
    invoke-static {v12, v4, v13, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    iget-wide v14, v13, Lz0/q;->T:J

    .line 193
    .line 194
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 195
    .line 196
    .line 197
    move-result v12

    .line 198
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 199
    .line 200
    .line 201
    move-result-object v14

    .line 202
    invoke-static {v1, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 207
    .line 208
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 212
    .line 213
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 214
    .line 215
    .line 216
    iget-boolean v8, v13, Lz0/q;->S:Z

    .line 217
    .line 218
    if-eqz v8, :cond_e

    .line 219
    .line 220
    invoke-virtual {v13, v15}, Lz0/q;->H(Loi/a;)V

    .line 221
    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_e
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 225
    .line 226
    .line 227
    :goto_7
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 228
    .line 229
    invoke-static {v4, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 230
    .line 231
    .line 232
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 233
    .line 234
    invoke-static {v14, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 235
    .line 236
    .line 237
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 242
    .line 243
    invoke-static {v13, v4, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 244
    .line 245
    .line 246
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 247
    .line 248
    invoke-static {v13, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 249
    .line 250
    .line 251
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 252
    .line 253
    invoke-static {v1, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 254
    .line 255
    .line 256
    const/4 v1, 0x0

    .line 257
    const/4 v4, 0x3

    .line 258
    invoke-static {v3, v1, v4}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {v2}, LSb/P;->g()I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    const/4 v8, 0x6

    .line 267
    invoke-static {v4, v13, v8}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 268
    .line 269
    .line 270
    move-result-object v8

    .line 271
    invoke-virtual {v2}, LSb/P;->e()I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    invoke-static {v13, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    shl-int/lit8 v12, v0, 0x3

    .line 280
    .line 281
    and-int/lit16 v12, v12, 0x1c00

    .line 282
    .line 283
    or-int/lit16 v14, v12, 0x180

    .line 284
    .line 285
    const/4 v15, 0x0

    .line 286
    move v12, v9

    .line 287
    move-object v9, v4

    .line 288
    move v4, v12

    .line 289
    move-wide v11, v10

    .line 290
    move-object v10, v1

    .line 291
    const/4 v1, 0x1

    .line 292
    invoke-static/range {v8 .. v15}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2}, LSb/P;->n()Ljava/lang/Integer;

    .line 296
    .line 297
    .line 298
    move-result-object v8

    .line 299
    const v9, -0x129a7ed0

    .line 300
    .line 301
    .line 302
    invoke-virtual {v13, v9}, Lz0/q;->P(I)V

    .line 303
    .line 304
    .line 305
    if-nez v8, :cond_f

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_f
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 309
    .line 310
    .line 311
    move-result v8

    .line 312
    sget v9, LSb/F;->a:F

    .line 313
    .line 314
    invoke-static {v3, v9}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    invoke-static {v9, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v13, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    and-int/lit16 v9, v0, 0x380

    .line 326
    .line 327
    shl-int/lit8 v0, v0, 0xc

    .line 328
    .line 329
    const/high16 v10, 0x1c00000

    .line 330
    .line 331
    and-int v31, v0, v10

    .line 332
    .line 333
    const/16 v26, 0x0

    .line 334
    .line 335
    const/16 v27, 0x0

    .line 336
    .line 337
    move/from16 v30, v9

    .line 338
    .line 339
    const/4 v9, 0x0

    .line 340
    move-object/from16 v29, v13

    .line 341
    .line 342
    const-wide/16 v12, 0x0

    .line 343
    .line 344
    const/4 v14, 0x0

    .line 345
    const/4 v15, 0x0

    .line 346
    const/16 v16, 0x0

    .line 347
    .line 348
    const-wide/16 v17, 0x0

    .line 349
    .line 350
    const/16 v19, 0x0

    .line 351
    .line 352
    const/16 v20, 0x0

    .line 353
    .line 354
    const-wide/16 v21, 0x0

    .line 355
    .line 356
    const/16 v23, 0x0

    .line 357
    .line 358
    const/16 v24, 0x0

    .line 359
    .line 360
    const/16 v25, 0x0

    .line 361
    .line 362
    const v32, 0x1fffa

    .line 363
    .line 364
    .line 365
    move-wide/from16 v10, p2

    .line 366
    .line 367
    move-object/from16 v28, v5

    .line 368
    .line 369
    invoke-static/range {v8 .. v32}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 370
    .line 371
    .line 372
    move-object/from16 v13, v29

    .line 373
    .line 374
    :goto_8
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    .line 378
    .line 379
    .line 380
    move-object v1, v3

    .line 381
    :goto_9
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 382
    .line 383
    .line 384
    move-result-object v8

    .line 385
    if-eqz v8, :cond_10

    .line 386
    .line 387
    new-instance v0, LSb/L;

    .line 388
    .line 389
    move-wide/from16 v3, p2

    .line 390
    .line 391
    move-object/from16 v5, p4

    .line 392
    .line 393
    invoke-direct/range {v0 .. v7}, LSb/L;-><init>(LO0/i;LSb/P;JLz1/X;Loi/l;I)V

    .line 394
    .line 395
    .line 396
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 397
    .line 398
    :cond_10
    return-void
.end method

.method public static final b(LO0/i;LSb/O;JLz1/X;Loi/l;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v8, p5

    .line 6
    .line 7
    const-string v0, "badgeState"

    .line 8
    .line 9
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onBadgeClick"

    .line 13
    .line 14
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x6f7e4a38

    .line 18
    .line 19
    .line 20
    move-object/from16 v3, p6

    .line 21
    .line 22
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x2

    .line 35
    :goto_0
    or-int v0, p7, v0

    .line 36
    .line 37
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const/16 v3, 0x20

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/16 v3, 0x10

    .line 47
    .line 48
    :goto_1
    or-int/2addr v0, v3

    .line 49
    move-wide/from16 v5, p2

    .line 50
    .line 51
    invoke-virtual {v9, v5, v6}, Lz0/q;->f(J)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    const/16 v3, 0x100

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v3, 0x80

    .line 61
    .line 62
    :goto_2
    or-int/2addr v0, v3

    .line 63
    move-object/from16 v7, p4

    .line 64
    .line 65
    invoke-virtual {v9, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    const/16 v3, 0x800

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/16 v3, 0x400

    .line 75
    .line 76
    :goto_3
    or-int/2addr v0, v3

    .line 77
    invoke-virtual {v9, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    const/16 v3, 0x4000

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_4
    const/16 v3, 0x2000

    .line 87
    .line 88
    :goto_4
    or-int/2addr v0, v3

    .line 89
    and-int/lit16 v3, v0, 0x2493

    .line 90
    .line 91
    const/16 v4, 0x2492

    .line 92
    .line 93
    if-ne v3, v4, :cond_6

    .line 94
    .line 95
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-nez v3, :cond_5

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_5
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_8

    .line 106
    .line 107
    :cond_6
    :goto_5
    iget-boolean v11, v2, LSb/O;->c:Z

    .line 108
    .line 109
    iget-boolean v12, v2, LSb/O;->b:Z

    .line 110
    .line 111
    iget-boolean v13, v2, LSb/O;->a:Z

    .line 112
    .line 113
    if-nez v13, :cond_7

    .line 114
    .line 115
    if-nez v12, :cond_7

    .line 116
    .line 117
    if-eqz v11, :cond_e

    .line 118
    .line 119
    :cond_7
    sget-object v3, LO0/c$a;->l:LO0/e$b;

    .line 120
    .line 121
    sget-object v4, LS/e;->a:LS/e$k;

    .line 122
    .line 123
    const/16 v14, 0x30

    .line 124
    .line 125
    invoke-static {v4, v3, v9, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    move/from16 p6, v14

    .line 130
    .line 131
    iget-wide v14, v9, Lz0/q;->T:J

    .line 132
    .line 133
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 146
    .line 147
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 151
    .line 152
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 153
    .line 154
    .line 155
    iget-boolean v1, v9, Lz0/q;->S:Z

    .line 156
    .line 157
    if-eqz v1, :cond_8

    .line 158
    .line 159
    invoke-virtual {v9, v15}, Lz0/q;->H(Loi/a;)V

    .line 160
    .line 161
    .line 162
    goto :goto_6

    .line 163
    :cond_8
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 164
    .line 165
    .line 166
    :goto_6
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 167
    .line 168
    invoke-static {v3, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 169
    .line 170
    .line 171
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 172
    .line 173
    invoke-static {v10, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 174
    .line 175
    .line 176
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 181
    .line 182
    invoke-static {v9, v1, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 183
    .line 184
    .line 185
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 186
    .line 187
    invoke-static {v9, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 188
    .line 189
    .line 190
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 191
    .line 192
    invoke-static {v14, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 193
    .line 194
    .line 195
    const v1, 0x5b528b8c

    .line 196
    .line 197
    .line 198
    invoke-virtual {v9, v1}, Lz0/q;->P(I)V

    .line 199
    .line 200
    .line 201
    const v1, 0xe000

    .line 202
    .line 203
    .line 204
    if-eqz v13, :cond_9

    .line 205
    .line 206
    sget-object v4, LSb/P;->DolbyAtmos:LSb/P;

    .line 207
    .line 208
    and-int/lit16 v3, v0, 0x380

    .line 209
    .line 210
    or-int/lit8 v3, v3, 0x30

    .line 211
    .line 212
    and-int/lit16 v10, v0, 0x1c00

    .line 213
    .line 214
    or-int/2addr v3, v10

    .line 215
    and-int v10, v0, v1

    .line 216
    .line 217
    or-int/2addr v10, v3

    .line 218
    const/4 v3, 0x0

    .line 219
    invoke-static/range {v3 .. v10}, LSb/N;->a(LO0/i;LSb/P;JLz1/X;Loi/l;Lz0/n;I)V

    .line 220
    .line 221
    .line 222
    :cond_9
    const/4 v14, 0x0

    .line 223
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 224
    .line 225
    .line 226
    const v3, 0x5b52afc4

    .line 227
    .line 228
    .line 229
    invoke-virtual {v9, v3}, Lz0/q;->P(I)V

    .line 230
    .line 231
    .line 232
    if-eqz v13, :cond_b

    .line 233
    .line 234
    if-nez v11, :cond_a

    .line 235
    .line 236
    if-eqz v12, :cond_b

    .line 237
    .line 238
    :cond_a
    shr-int/lit8 v3, v0, 0x6

    .line 239
    .line 240
    and-int/lit8 v3, v3, 0x70

    .line 241
    .line 242
    and-int/lit16 v4, v0, 0x380

    .line 243
    .line 244
    or-int v8, v3, v4

    .line 245
    .line 246
    move-object v7, v9

    .line 247
    const/4 v9, 0x1

    .line 248
    const/4 v3, 0x0

    .line 249
    move-wide/from16 v5, p2

    .line 250
    .line 251
    move-object/from16 v4, p4

    .line 252
    .line 253
    invoke-static/range {v3 .. v9}, LSb/N;->d(LO0/i;Lz1/X;JLz0/n;II)V

    .line 254
    .line 255
    .line 256
    move-object v9, v7

    .line 257
    :cond_b
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 258
    .line 259
    .line 260
    if-eqz v11, :cond_c

    .line 261
    .line 262
    const v3, 0xf06ae51

    .line 263
    .line 264
    .line 265
    invoke-virtual {v9, v3}, Lz0/q;->P(I)V

    .line 266
    .line 267
    .line 268
    sget-object v4, LSb/P;->HiResLossless:LSb/P;

    .line 269
    .line 270
    and-int/lit16 v3, v0, 0x380

    .line 271
    .line 272
    or-int/lit8 v3, v3, 0x30

    .line 273
    .line 274
    and-int/lit16 v5, v0, 0x1c00

    .line 275
    .line 276
    or-int/2addr v3, v5

    .line 277
    and-int/2addr v0, v1

    .line 278
    or-int v10, v3, v0

    .line 279
    .line 280
    const/4 v3, 0x0

    .line 281
    move-wide/from16 v5, p2

    .line 282
    .line 283
    move-object/from16 v7, p4

    .line 284
    .line 285
    move-object/from16 v8, p5

    .line 286
    .line 287
    invoke-static/range {v3 .. v10}, LSb/N;->a(LO0/i;LSb/P;JLz1/X;Loi/l;Lz0/n;I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 291
    .line 292
    .line 293
    goto :goto_7

    .line 294
    :cond_c
    if-eqz v12, :cond_d

    .line 295
    .line 296
    const v3, 0xf0b01f6

    .line 297
    .line 298
    .line 299
    invoke-virtual {v9, v3}, Lz0/q;->P(I)V

    .line 300
    .line 301
    .line 302
    sget-object v4, LSb/P;->Lossless:LSb/P;

    .line 303
    .line 304
    and-int/lit16 v3, v0, 0x380

    .line 305
    .line 306
    or-int/lit8 v3, v3, 0x30

    .line 307
    .line 308
    and-int/lit16 v5, v0, 0x1c00

    .line 309
    .line 310
    or-int/2addr v3, v5

    .line 311
    and-int/2addr v0, v1

    .line 312
    or-int v10, v3, v0

    .line 313
    .line 314
    const/4 v3, 0x0

    .line 315
    move-wide/from16 v5, p2

    .line 316
    .line 317
    move-object/from16 v7, p4

    .line 318
    .line 319
    move-object/from16 v8, p5

    .line 320
    .line 321
    invoke-static/range {v3 .. v10}, LSb/N;->a(LO0/i;LSb/P;JLz1/X;Loi/l;Lz0/n;I)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 325
    .line 326
    .line 327
    goto :goto_7

    .line 328
    :cond_d
    const v0, 0xf0ea12d

    .line 329
    .line 330
    .line 331
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 335
    .line 336
    .line 337
    :goto_7
    const/4 v0, 0x1

    .line 338
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 339
    .line 340
    .line 341
    :cond_e
    :goto_8
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 342
    .line 343
    .line 344
    move-result-object v8

    .line 345
    if-eqz v8, :cond_f

    .line 346
    .line 347
    new-instance v0, LSb/I;

    .line 348
    .line 349
    move-object/from16 v1, p0

    .line 350
    .line 351
    move-wide/from16 v3, p2

    .line 352
    .line 353
    move-object/from16 v5, p4

    .line 354
    .line 355
    move-object/from16 v6, p5

    .line 356
    .line 357
    move/from16 v7, p7

    .line 358
    .line 359
    invoke-direct/range {v0 .. v7}, LSb/I;-><init>(LO0/i;LSb/O;JLz1/X;Loi/l;I)V

    .line 360
    .line 361
    .line 362
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 363
    .line 364
    :cond_f
    return-void
.end method

.method public static final c(LO0/i$a;Ljava/lang/String;Ljava/lang/Integer;Lz1/X;Loi/l;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v10, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v9, p4

    .line 8
    .line 9
    const-string v0, "onAudioBadgeClick"

    .line 10
    .line 11
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v0, 0x7231a360

    .line 15
    .line 16
    .line 17
    move-object/from16 v2, p5

    .line 18
    .line 19
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v11

    .line 23
    or-int/lit8 v0, p6, 0x6

    .line 24
    .line 25
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const/16 v2, 0x20

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/16 v2, 0x10

    .line 35
    .line 36
    :goto_0
    or-int/2addr v0, v2

    .line 37
    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/16 v3, 0x100

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    move v2, v3

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/16 v2, 0x80

    .line 48
    .line 49
    :goto_1
    or-int/2addr v0, v2

    .line 50
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    const/16 v2, 0x800

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v2, 0x400

    .line 60
    .line 61
    :goto_2
    or-int/2addr v0, v2

    .line 62
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    const/16 v2, 0x4000

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/16 v2, 0x2000

    .line 72
    .line 73
    :goto_3
    or-int/2addr v0, v2

    .line 74
    and-int/lit16 v2, v0, 0x2493

    .line 75
    .line 76
    const/16 v5, 0x2492

    .line 77
    .line 78
    if-ne v2, v5, :cond_5

    .line 79
    .line 80
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-nez v2, :cond_4

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 88
    .line 89
    .line 90
    move-object/from16 v1, p0

    .line 91
    .line 92
    move-object/from16 v18, v11

    .line 93
    .line 94
    goto/16 :goto_14

    .line 95
    .line 96
    :cond_5
    :goto_4
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 97
    .line 98
    .line 99
    and-int/lit8 v2, p6, 0x1

    .line 100
    .line 101
    if-eqz v2, :cond_7

    .line 102
    .line 103
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_6

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    move-object/from16 v12, p0

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_7
    :goto_5
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 117
    .line 118
    move-object v12, v2

    .line 119
    :goto_6
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 120
    .line 121
    .line 122
    invoke-static {v11}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iget-object v2, v2, LRb/b;->d:Lm7/d$a;

    .line 127
    .line 128
    iget v2, v2, Lm7/d$a;->b:I

    .line 129
    .line 130
    invoke-static {v2}, LF3/m;->c(I)J

    .line 131
    .line 132
    .line 133
    move-result-wide v5

    .line 134
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 135
    .line 136
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    check-cast v2, LO1/c;

    .line 141
    .line 142
    iget-object v7, v4, Lz1/X;->b:Lz1/y;

    .line 143
    .line 144
    iget-wide v13, v7, Lz1/y;->c:J

    .line 145
    .line 146
    invoke-static {v13, v14}, LO1/p;->d(J)Z

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    const/4 v13, 0x1

    .line 151
    if-eqz v8, :cond_8

    .line 152
    .line 153
    iget-wide v14, v7, Lz1/y;->c:J

    .line 154
    .line 155
    invoke-interface {v2, v14, v15}, LO1/c;->H0(J)F

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    float-to-int v2, v2

    .line 160
    if-ge v2, v13, :cond_9

    .line 161
    .line 162
    :goto_7
    move v2, v13

    .line 163
    goto :goto_8

    .line 164
    :cond_8
    iget-object v8, v4, Lz1/X;->a:Lz1/L;

    .line 165
    .line 166
    iget-wide v14, v8, Lz1/L;->b:J

    .line 167
    .line 168
    invoke-interface {v2, v14, v15}, LO1/c;->H0(J)F

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    float-to-int v2, v2

    .line 173
    if-ge v2, v13, :cond_9

    .line 174
    .line 175
    goto :goto_7

    .line 176
    :cond_9
    :goto_8
    const v8, 0xd3739a8

    .line 177
    .line 178
    .line 179
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 187
    .line 188
    if-ne v8, v14, :cond_a

    .line 189
    .line 190
    new-instance v8, Lz0/A0;

    .line 191
    .line 192
    invoke-direct {v8, v13}, Lz0/A0;-><init>(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_a
    check-cast v8, Lz0/r0;

    .line 199
    .line 200
    const/4 v15, 0x0

    .line 201
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 202
    .line 203
    .line 204
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 205
    .line 206
    .line 207
    move-result-object v16

    .line 208
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isEnhancedAudioEnabled()Z

    .line 209
    .line 210
    .line 211
    move-result v16

    .line 212
    const v13, 0xd374cad

    .line 213
    .line 214
    .line 215
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 216
    .line 217
    .line 218
    and-int/lit16 v0, v0, 0x380

    .line 219
    .line 220
    if-ne v0, v3, :cond_b

    .line 221
    .line 222
    const/4 v0, 0x1

    .line 223
    goto :goto_9

    .line 224
    :cond_b
    move v0, v15

    .line 225
    :goto_9
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    if-nez v0, :cond_c

    .line 230
    .line 231
    if-ne v3, v14, :cond_f

    .line 232
    .line 233
    :cond_c
    if-nez v10, :cond_d

    .line 234
    .line 235
    new-instance v0, LSb/O;

    .line 236
    .line 237
    invoke-direct {v0, v15, v15, v15}, LSb/O;-><init>(ZZZ)V

    .line 238
    .line 239
    .line 240
    move-object v3, v0

    .line 241
    goto :goto_b

    .line 242
    :cond_d
    sget-object v0, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 243
    .line 244
    invoke-static {v10, v0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    sget-object v3, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 249
    .line 250
    invoke-static {v10, v3}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    sget-object v13, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 255
    .line 256
    invoke-static {v10, v13}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 257
    .line 258
    .line 259
    move-result v13

    .line 260
    new-instance v15, LSb/O;

    .line 261
    .line 262
    if-eqz v3, :cond_e

    .line 263
    .line 264
    if-nez v13, :cond_e

    .line 265
    .line 266
    const/4 v3, 0x1

    .line 267
    goto :goto_a

    .line 268
    :cond_e
    const/4 v3, 0x0

    .line 269
    :goto_a
    invoke-direct {v15, v0, v3, v13}, LSb/O;-><init>(ZZZ)V

    .line 270
    .line 271
    .line 272
    move-object v3, v15

    .line 273
    :goto_b
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    :cond_f
    check-cast v3, LSb/O;

    .line 277
    .line 278
    const/4 v0, 0x0

    .line 279
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 280
    .line 281
    .line 282
    if-eqz v16, :cond_11

    .line 283
    .line 284
    iget-boolean v0, v3, LSb/O;->a:Z

    .line 285
    .line 286
    if-nez v0, :cond_10

    .line 287
    .line 288
    iget-boolean v0, v3, LSb/O;->b:Z

    .line 289
    .line 290
    if-nez v0, :cond_10

    .line 291
    .line 292
    iget-boolean v0, v3, LSb/O;->c:Z

    .line 293
    .line 294
    if-eqz v0, :cond_11

    .line 295
    .line 296
    :cond_10
    const/4 v0, 0x1

    .line 297
    goto :goto_c

    .line 298
    :cond_11
    const/4 v0, 0x0

    .line 299
    :goto_c
    if-eqz v1, :cond_13

    .line 300
    .line 301
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 302
    .line 303
    .line 304
    move-result v13

    .line 305
    if-nez v13, :cond_12

    .line 306
    .line 307
    goto :goto_d

    .line 308
    :cond_12
    if-eqz v0, :cond_13

    .line 309
    .line 310
    move-wide v15, v5

    .line 311
    const/4 v5, 0x1

    .line 312
    goto :goto_e

    .line 313
    :cond_13
    :goto_d
    move-wide v15, v5

    .line 314
    const/4 v5, 0x0

    .line 315
    :goto_e
    if-eqz v5, :cond_14

    .line 316
    .line 317
    invoke-interface {v8}, Lz0/r0;->p()I

    .line 318
    .line 319
    .line 320
    move-result v6

    .line 321
    const/4 v13, 0x1

    .line 322
    if-ne v6, v13, :cond_14

    .line 323
    .line 324
    const/4 v6, 0x1

    .line 325
    goto :goto_f

    .line 326
    :cond_14
    const/4 v6, 0x0

    .line 327
    :goto_f
    iget v7, v7, Lz1/y;->a:I

    .line 328
    .line 329
    const/4 v13, 0x5

    .line 330
    if-ne v7, v13, :cond_15

    .line 331
    .line 332
    sget-object v7, LS/e;->a:LS/e$k;

    .line 333
    .line 334
    :goto_10
    move-object v13, v7

    .line 335
    goto :goto_11

    .line 336
    :cond_15
    const/4 v13, 0x6

    .line 337
    if-ne v7, v13, :cond_16

    .line 338
    .line 339
    sget-object v7, LS/e;->b:LS/e$d;

    .line 340
    .line 341
    goto :goto_10

    .line 342
    :cond_16
    const/4 v13, 0x3

    .line 343
    if-ne v7, v13, :cond_17

    .line 344
    .line 345
    sget-object v7, LS/e;->e:LS/e$c;

    .line 346
    .line 347
    goto :goto_10

    .line 348
    :cond_17
    sget-object v7, LS/e;->e:LS/e$c;

    .line 349
    .line 350
    goto :goto_10

    .line 351
    :goto_11
    sget-object v7, LS/e;->e:LS/e$c;

    .line 352
    .line 353
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v17

    .line 357
    if-eqz v17, :cond_18

    .line 358
    .line 359
    sget-object v17, LO0/c$a;->e:LO0/e;

    .line 360
    .line 361
    :goto_12
    move/from16 v18, v0

    .line 362
    .line 363
    move-object/from16 v0, v17

    .line 364
    .line 365
    goto :goto_13

    .line 366
    :cond_18
    sget-object v17, LO0/c$a;->d:LO0/e;

    .line 367
    .line 368
    goto :goto_12

    .line 369
    :goto_13
    const/high16 v1, 0x3f800000    # 1.0f

    .line 370
    .line 371
    invoke-static {v12, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    move-object/from16 v17, v3

    .line 376
    .line 377
    const/4 v3, 0x2

    .line 378
    invoke-static {v1, v0, v3}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    const v1, 0xd37b8d9

    .line 383
    .line 384
    .line 385
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v11, v2}, Lz0/q;->e(I)Z

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    if-nez v1, :cond_19

    .line 397
    .line 398
    if-ne v3, v14, :cond_1a

    .line 399
    .line 400
    :cond_19
    new-instance v3, LSb/G;

    .line 401
    .line 402
    invoke-direct {v3, v8, v2}, LSb/G;-><init>(Lz0/r0;I)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_1a
    check-cast v3, Loi/l;

    .line 409
    .line 410
    const/4 v1, 0x0

    .line 411
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 412
    .line 413
    .line 414
    invoke-static {v0, v3}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 415
    .line 416
    .line 417
    move-result-object v14

    .line 418
    new-instance v0, LSb/M;

    .line 419
    .line 420
    move-object/from16 v1, p1

    .line 421
    .line 422
    move-wide v2, v15

    .line 423
    move-object/from16 v8, v17

    .line 424
    .line 425
    move-object v15, v7

    .line 426
    move/from16 v7, v18

    .line 427
    .line 428
    invoke-direct/range {v0 .. v9}, LSb/M;-><init>(Ljava/lang/String;JLz1/X;ZZZLSb/O;Loi/l;)V

    .line 429
    .line 430
    .line 431
    const v1, 0x243961c5

    .line 432
    .line 433
    .line 434
    const/4 v2, 0x1

    .line 435
    invoke-static {v1, v2, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 436
    .line 437
    .line 438
    move-result-object v17

    .line 439
    move-object v2, v12

    .line 440
    move-object v12, v13

    .line 441
    move-object v13, v15

    .line 442
    const/4 v15, 0x0

    .line 443
    const/16 v16, 0x2

    .line 444
    .line 445
    move-object/from16 v18, v11

    .line 446
    .line 447
    move-object v11, v14

    .line 448
    const/4 v14, 0x0

    .line 449
    const v19, 0x1b0180

    .line 450
    .line 451
    .line 452
    const/16 v20, 0x18

    .line 453
    .line 454
    invoke-static/range {v11 .. v20}, LS/S;->b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V

    .line 455
    .line 456
    .line 457
    move-object v1, v2

    .line 458
    :goto_14
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 459
    .line 460
    .line 461
    move-result-object v7

    .line 462
    if-eqz v7, :cond_1b

    .line 463
    .line 464
    new-instance v0, LSb/H;

    .line 465
    .line 466
    move-object/from16 v2, p1

    .line 467
    .line 468
    move-object/from16 v4, p3

    .line 469
    .line 470
    move-object/from16 v5, p4

    .line 471
    .line 472
    move/from16 v6, p6

    .line 473
    .line 474
    move-object v3, v10

    .line 475
    invoke-direct/range {v0 .. v6}, LSb/H;-><init>(LO0/i$a;Ljava/lang/String;Ljava/lang/Integer;Lz1/X;Loi/l;I)V

    .line 476
    .line 477
    .line 478
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 479
    .line 480
    :cond_1b
    return-void
.end method

.method public static final d(LO0/i;Lz1/X;JLz0/n;II)V
    .locals 31

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const v0, 0x1dee0382

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 v1, p6, 0x1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, v5, 0x6

    .line 17
    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v5, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 40
    .line 41
    move v3, v5

    .line 42
    :goto_1
    and-int/lit8 v4, v5, 0x30

    .line 43
    .line 44
    if-nez v4, :cond_4

    .line 45
    .line 46
    move-object/from16 v4, p1

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_3

    .line 53
    .line 54
    const/16 v6, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/16 v6, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v3, v6

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move-object/from16 v4, p1

    .line 62
    .line 63
    :goto_3
    and-int/lit16 v6, v5, 0x180

    .line 64
    .line 65
    move-wide/from16 v8, p2

    .line 66
    .line 67
    if-nez v6, :cond_6

    .line 68
    .line 69
    invoke-virtual {v0, v8, v9}, Lz0/q;->f(J)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_5

    .line 74
    .line 75
    const/16 v6, 0x100

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_5
    const/16 v6, 0x80

    .line 79
    .line 80
    :goto_4
    or-int/2addr v3, v6

    .line 81
    :cond_6
    and-int/lit16 v6, v3, 0x93

    .line 82
    .line 83
    const/16 v7, 0x92

    .line 84
    .line 85
    if-ne v6, v7, :cond_8

    .line 86
    .line 87
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-nez v6, :cond_7

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_7
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    move-object/from16 v27, v0

    .line 98
    .line 99
    move-object v1, v2

    .line 100
    goto :goto_7

    .line 101
    :cond_8
    :goto_5
    if-eqz v1, :cond_9

    .line 102
    .line 103
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 104
    .line 105
    move-object v7, v1

    .line 106
    goto :goto_6

    .line 107
    :cond_9
    move-object v7, v2

    .line 108
    :goto_6
    const v1, 0x7f140350

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    shl-int/lit8 v1, v3, 0x3

    .line 116
    .line 117
    and-int/lit8 v1, v1, 0x70

    .line 118
    .line 119
    and-int/lit16 v2, v3, 0x380

    .line 120
    .line 121
    or-int v28, v1, v2

    .line 122
    .line 123
    shl-int/lit8 v1, v3, 0x12

    .line 124
    .line 125
    const/high16 v2, 0x1c00000

    .line 126
    .line 127
    and-int v29, v1, v2

    .line 128
    .line 129
    const/16 v24, 0x0

    .line 130
    .line 131
    const/16 v25, 0x0

    .line 132
    .line 133
    const-wide/16 v10, 0x0

    .line 134
    .line 135
    const/4 v12, 0x0

    .line 136
    const/4 v13, 0x0

    .line 137
    const/4 v14, 0x0

    .line 138
    const-wide/16 v15, 0x0

    .line 139
    .line 140
    const/16 v17, 0x0

    .line 141
    .line 142
    const/16 v18, 0x0

    .line 143
    .line 144
    const-wide/16 v19, 0x0

    .line 145
    .line 146
    const/16 v21, 0x0

    .line 147
    .line 148
    const/16 v22, 0x0

    .line 149
    .line 150
    const/16 v23, 0x0

    .line 151
    .line 152
    const v30, 0x1fff8

    .line 153
    .line 154
    .line 155
    move-object/from16 v27, v0

    .line 156
    .line 157
    move-object/from16 v26, v4

    .line 158
    .line 159
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 160
    .line 161
    .line 162
    move-object v1, v7

    .line 163
    :goto_7
    invoke-virtual/range {v27 .. v27}, Lz0/q;->a0()Lz0/S0;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    if-eqz v7, :cond_a

    .line 168
    .line 169
    new-instance v0, LSb/J;

    .line 170
    .line 171
    move-object/from16 v2, p1

    .line 172
    .line 173
    move-wide/from16 v3, p2

    .line 174
    .line 175
    move/from16 v6, p6

    .line 176
    .line 177
    invoke-direct/range {v0 .. v6}, LSb/J;-><init>(LO0/i;Lz1/X;JII)V

    .line 178
    .line 179
    .line 180
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 181
    .line 182
    :cond_a
    return-void
.end method
