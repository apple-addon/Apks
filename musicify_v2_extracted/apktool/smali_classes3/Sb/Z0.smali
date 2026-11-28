.class public final LSb/Z0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz0/n;I)V
    .locals 2

    .line 1
    const v0, 0x20573d38

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p2

    .line 25
    :goto_1
    and-int/lit8 v1, p2, 0x30

    .line 26
    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v0, v1

    .line 41
    :cond_3
    and-int/lit8 v0, v0, 0x13

    .line 42
    .line 43
    const/16 v1, 0x12

    .line 44
    .line 45
    if-ne v0, v1, :cond_5

    .line 46
    .line 47
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    :cond_5
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_6

    .line 62
    .line 63
    new-instance v0, LSb/Y0;

    .line 64
    .line 65
    invoke-direct {v0, p0, p2}, LSb/Y0;-><init>(LO0/i;I)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 69
    .line 70
    :cond_6
    return-void
.end method

.method public static final b(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V
    .locals 32

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    const-string v1, "message"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v1, -0x5eb92e85

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p5

    .line 12
    .line 13
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x2

    .line 26
    :goto_0
    or-int v2, p0, v2

    .line 27
    .line 28
    and-int/lit8 v3, p1, 0x2

    .line 29
    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    or-int/lit8 v2, v2, 0x30

    .line 33
    .line 34
    :cond_1
    move-object/from16 v4, p2

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    and-int/lit8 v4, p0, 0x30

    .line 38
    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    move-object/from16 v4, p2

    .line 42
    .line 43
    invoke-virtual {v1, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_3

    .line 48
    .line 49
    const/16 v5, 0x20

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    const/16 v5, 0x10

    .line 53
    .line 54
    :goto_1
    or-int/2addr v2, v5

    .line 55
    :goto_2
    and-int/lit8 v5, p1, 0x4

    .line 56
    .line 57
    if-eqz v5, :cond_4

    .line 58
    .line 59
    or-int/lit16 v2, v2, 0x180

    .line 60
    .line 61
    move-object/from16 v6, p4

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_4
    move-object/from16 v6, p4

    .line 65
    .line 66
    invoke-virtual {v1, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_5

    .line 71
    .line 72
    const/16 v7, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const/16 v7, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr v2, v7

    .line 78
    :goto_4
    or-int/lit16 v2, v2, 0xc00

    .line 79
    .line 80
    and-int/lit16 v7, v2, 0x493

    .line 81
    .line 82
    const/16 v8, 0x492

    .line 83
    .line 84
    if-ne v7, v8, :cond_7

    .line 85
    .line 86
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-nez v7, :cond_6

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_6
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 94
    .line 95
    .line 96
    move-object v2, v1

    .line 97
    move-object v3, v4

    .line 98
    move-object v5, v6

    .line 99
    goto/16 :goto_b

    .line 100
    .line 101
    :cond_7
    :goto_5
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 102
    .line 103
    if-eqz v3, :cond_8

    .line 104
    .line 105
    move-object v3, v8

    .line 106
    goto :goto_6

    .line 107
    :cond_8
    move-object v3, v4

    .line 108
    :goto_6
    if-eqz v5, :cond_9

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    goto :goto_7

    .line 112
    :cond_9
    move-object v4, v6

    .line 113
    :goto_7
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 114
    .line 115
    const/4 v6, 0x0

    .line 116
    invoke-static {v5, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    iget-wide v9, v1, Lz0/q;->T:J

    .line 121
    .line 122
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    invoke-static {v8, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 135
    .line 136
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 140
    .line 141
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 142
    .line 143
    .line 144
    iget-boolean v12, v1, Lz0/q;->S:Z

    .line 145
    .line 146
    if-eqz v12, :cond_a

    .line 147
    .line 148
    invoke-virtual {v1, v11}, Lz0/q;->H(Loi/a;)V

    .line 149
    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_a
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 153
    .line 154
    .line 155
    :goto_8
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 156
    .line 157
    invoke-static {v5, v12, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 161
    .line 162
    invoke-static {v9, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 170
    .line 171
    invoke-static {v1, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 172
    .line 173
    .line 174
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 175
    .line 176
    invoke-static {v1, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 177
    .line 178
    .line 179
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 180
    .line 181
    invoke-static {v10, v13, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 182
    .line 183
    .line 184
    sget v10, LSb/a1;->b:F

    .line 185
    .line 186
    const/4 v14, 0x0

    .line 187
    const/4 v15, 0x1

    .line 188
    invoke-static {v3, v14, v10, v15}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    sget v14, LSb/a1;->c:F

    .line 193
    .line 194
    invoke-static {v10, v14}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    sget-object v14, LS/e;->e:LS/e$c;

    .line 199
    .line 200
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 201
    .line 202
    const/16 v15, 0x36

    .line 203
    .line 204
    invoke-static {v14, v6, v1, v15}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    move v14, v2

    .line 209
    move-object/from16 v16, v3

    .line 210
    .line 211
    iget-wide v2, v1, Lz0/q;->T:J

    .line 212
    .line 213
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-static {v10, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 226
    .line 227
    .line 228
    iget-boolean v15, v1, Lz0/q;->S:Z

    .line 229
    .line 230
    if-eqz v15, :cond_b

    .line 231
    .line 232
    invoke-virtual {v1, v11}, Lz0/q;->H(Loi/a;)V

    .line 233
    .line 234
    .line 235
    goto :goto_9

    .line 236
    :cond_b
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 237
    .line 238
    .line 239
    :goto_9
    invoke-static {v6, v12, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    invoke-static {v3, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 243
    .line 244
    .line 245
    invoke-static {v2, v1, v9, v1, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 246
    .line 247
    .line 248
    invoke-static {v10, v13, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    const v2, -0x2b4348e5

    .line 252
    .line 253
    .line 254
    invoke-virtual {v1, v2}, Lz0/q;->P(I)V

    .line 255
    .line 256
    .line 257
    const/4 v2, 0x3

    .line 258
    if-eqz v4, :cond_c

    .line 259
    .line 260
    const v3, 0x7f0705a7

    .line 261
    .line 262
    .line 263
    invoke-static {v1, v3}, LE1/M;->f(Lz0/n;I)F

    .line 264
    .line 265
    .line 266
    move-result v12

    .line 267
    const/4 v10, 0x0

    .line 268
    const/4 v11, 0x0

    .line 269
    const/4 v9, 0x0

    .line 270
    const/4 v13, 0x7

    .line 271
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    move-object/from16 v27, v8

    .line 276
    .line 277
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 278
    .line 279
    invoke-virtual {v1, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    check-cast v5, Lbc/g;

    .line 284
    .line 285
    iget-object v5, v5, Lbc/g;->f:Lg8/a;

    .line 286
    .line 287
    invoke-virtual {v5, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 288
    .line 289
    .line 290
    move-result-object v22

    .line 291
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 292
    .line 293
    invoke-virtual {v1, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    check-cast v5, Lbc/a;

    .line 298
    .line 299
    iget-wide v5, v5, Lbc/a;->z:J

    .line 300
    .line 301
    move v7, v14

    .line 302
    new-instance v14, LK1/h;

    .line 303
    .line 304
    invoke-direct {v14, v2}, LK1/h;-><init>(I)V

    .line 305
    .line 306
    .line 307
    shr-int/lit8 v8, v7, 0x6

    .line 308
    .line 309
    and-int/lit8 v24, v8, 0xe

    .line 310
    .line 311
    const/16 v20, 0x0

    .line 312
    .line 313
    const/16 v21, 0x0

    .line 314
    .line 315
    move-wide v8, v5

    .line 316
    move v5, v7

    .line 317
    const-wide/16 v6, 0x0

    .line 318
    .line 319
    move v10, v2

    .line 320
    move-object v2, v4

    .line 321
    move-wide/from16 v30, v8

    .line 322
    .line 323
    move v9, v5

    .line 324
    move-wide/from16 v4, v30

    .line 325
    .line 326
    const/4 v8, 0x0

    .line 327
    move v11, v9

    .line 328
    const/4 v9, 0x0

    .line 329
    move v12, v10

    .line 330
    const/4 v10, 0x0

    .line 331
    move v13, v11

    .line 332
    move v15, v12

    .line 333
    const-wide/16 v11, 0x0

    .line 334
    .line 335
    move/from16 v17, v13

    .line 336
    .line 337
    const/4 v13, 0x0

    .line 338
    move/from16 v19, v15

    .line 339
    .line 340
    move-object/from16 v18, v16

    .line 341
    .line 342
    const-wide/16 v15, 0x0

    .line 343
    .line 344
    move/from16 v23, v17

    .line 345
    .line 346
    const/16 v17, 0x0

    .line 347
    .line 348
    move-object/from16 v25, v18

    .line 349
    .line 350
    const/16 v18, 0x0

    .line 351
    .line 352
    move/from16 v26, v19

    .line 353
    .line 354
    const/16 v19, 0x0

    .line 355
    .line 356
    move-object/from16 v28, v25

    .line 357
    .line 358
    const/16 v25, 0x0

    .line 359
    .line 360
    move/from16 v29, v26

    .line 361
    .line 362
    const v26, 0x1fbf8

    .line 363
    .line 364
    .line 365
    move/from16 v0, v23

    .line 366
    .line 367
    move-object/from16 v23, v1

    .line 368
    .line 369
    move v1, v0

    .line 370
    const/4 v0, 0x0

    .line 371
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 372
    .line 373
    .line 374
    move-object/from16 v25, v2

    .line 375
    .line 376
    move-object/from16 v2, v23

    .line 377
    .line 378
    goto :goto_a

    .line 379
    :cond_c
    move-object v2, v1

    .line 380
    move-object/from16 v25, v4

    .line 381
    .line 382
    move-object/from16 v27, v8

    .line 383
    .line 384
    move v1, v14

    .line 385
    move-object/from16 v28, v16

    .line 386
    .line 387
    const/4 v0, 0x0

    .line 388
    :goto_a
    invoke-virtual {v2, v0}, Lz0/q;->Y(Z)V

    .line 389
    .line 390
    .line 391
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 392
    .line 393
    invoke-virtual {v2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Lbc/g;

    .line 398
    .line 399
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 400
    .line 401
    invoke-virtual {v0, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 402
    .line 403
    .line 404
    move-result-object v20

    .line 405
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 406
    .line 407
    invoke-virtual {v2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    check-cast v0, Lbc/a;

    .line 412
    .line 413
    iget-wide v3, v0, Lbc/a;->A:J

    .line 414
    .line 415
    new-instance v12, LK1/h;

    .line 416
    .line 417
    const/4 v10, 0x3

    .line 418
    invoke-direct {v12, v10}, LK1/h;-><init>(I)V

    .line 419
    .line 420
    .line 421
    and-int/lit8 v22, v1, 0xe

    .line 422
    .line 423
    const/16 v18, 0x0

    .line 424
    .line 425
    const/16 v19, 0x0

    .line 426
    .line 427
    const/4 v1, 0x0

    .line 428
    move-object/from16 v21, v2

    .line 429
    .line 430
    move-wide v2, v3

    .line 431
    const-wide/16 v4, 0x0

    .line 432
    .line 433
    const/4 v6, 0x0

    .line 434
    const/4 v7, 0x0

    .line 435
    const/4 v8, 0x0

    .line 436
    const-wide/16 v9, 0x0

    .line 437
    .line 438
    const/4 v11, 0x0

    .line 439
    const-wide/16 v13, 0x0

    .line 440
    .line 441
    const/4 v15, 0x0

    .line 442
    const/16 v16, 0x0

    .line 443
    .line 444
    const/16 v17, 0x0

    .line 445
    .line 446
    const/16 v23, 0x0

    .line 447
    .line 448
    const v24, 0x1fbfa

    .line 449
    .line 450
    .line 451
    move-object/from16 v0, p3

    .line 452
    .line 453
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 454
    .line 455
    .line 456
    move-object/from16 v2, v21

    .line 457
    .line 458
    sget v10, LSb/a1;->a:F

    .line 459
    .line 460
    const/4 v11, 0x0

    .line 461
    const/4 v12, 0x0

    .line 462
    const/4 v9, 0x0

    .line 463
    const/16 v13, 0xd

    .line 464
    .line 465
    move-object/from16 v8, v27

    .line 466
    .line 467
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    const/16 v1, 0x36

    .line 472
    .line 473
    invoke-static {v0, v2, v1}, LSb/Z0;->a(LO0/i;Lz0/n;I)V

    .line 474
    .line 475
    .line 476
    const/4 v0, 0x1

    .line 477
    invoke-virtual {v2, v0}, Lz0/q;->Y(Z)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2, v0}, Lz0/q;->Y(Z)V

    .line 481
    .line 482
    .line 483
    move-object/from16 v5, v25

    .line 484
    .line 485
    move-object/from16 v3, v28

    .line 486
    .line 487
    :goto_b
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    if-eqz v6, :cond_d

    .line 492
    .line 493
    new-instance v0, LSb/X0;

    .line 494
    .line 495
    move/from16 v1, p0

    .line 496
    .line 497
    move/from16 v2, p1

    .line 498
    .line 499
    move-object/from16 v4, p3

    .line 500
    .line 501
    invoke-direct/range {v0 .. v5}, LSb/X0;-><init>(IILO0/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 505
    .line 506
    :cond_d
    return-void
.end method
