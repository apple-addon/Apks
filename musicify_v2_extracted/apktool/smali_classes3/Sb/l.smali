.class public final LSb/l;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;LO0/i$a;ZJLz1/X;Lz0/n;I)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v1, "text"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "onClick"

    .line 11
    .line 12
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x101e988a

    .line 16
    .line 17
    .line 18
    move-object/from16 v3, p7

    .line 19
    .line 20
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    and-int/lit8 v1, p8, 0x6

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x2

    .line 37
    :goto_0
    or-int v1, p8, v1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move/from16 v1, p8

    .line 41
    .line 42
    :goto_1
    and-int/lit8 v3, p8, 0x30

    .line 43
    .line 44
    if-nez v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v7, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    const/16 v3, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v3, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v1, v3

    .line 58
    :cond_3
    or-int/lit16 v1, v1, 0x6d80

    .line 59
    .line 60
    const/high16 v3, 0x30000

    .line 61
    .line 62
    and-int v3, p8, v3

    .line 63
    .line 64
    move-wide/from16 v8, p4

    .line 65
    .line 66
    if-nez v3, :cond_5

    .line 67
    .line 68
    invoke-virtual {v7, v8, v9}, Lz0/q;->f(J)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    const/high16 v3, 0x20000

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    const/high16 v3, 0x10000

    .line 78
    .line 79
    :goto_3
    or-int/2addr v1, v3

    .line 80
    :cond_5
    const/high16 v3, 0x180000

    .line 81
    .line 82
    and-int v3, p8, v3

    .line 83
    .line 84
    if-nez v3, :cond_6

    .line 85
    .line 86
    const/high16 v3, 0x80000

    .line 87
    .line 88
    or-int/2addr v1, v3

    .line 89
    :cond_6
    const v3, 0x92493

    .line 90
    .line 91
    .line 92
    and-int/2addr v3, v1

    .line 93
    const v4, 0x92492

    .line 94
    .line 95
    .line 96
    if-ne v3, v4, :cond_8

    .line 97
    .line 98
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-nez v3, :cond_7

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_7
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 106
    .line 107
    .line 108
    move-object/from16 v3, p2

    .line 109
    .line 110
    move/from16 v4, p3

    .line 111
    .line 112
    move-object v0, v7

    .line 113
    move-object/from16 v7, p6

    .line 114
    .line 115
    goto/16 :goto_a

    .line 116
    .line 117
    :cond_8
    :goto_4
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 118
    .line 119
    .line 120
    and-int/lit8 v3, p8, 0x1

    .line 121
    .line 122
    const/4 v10, 0x1

    .line 123
    const v4, -0x380001

    .line 124
    .line 125
    .line 126
    if-eqz v3, :cond_a

    .line 127
    .line 128
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_9

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_9
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 136
    .line 137
    .line 138
    and-int/2addr v1, v4

    .line 139
    move-object/from16 v11, p2

    .line 140
    .line 141
    move/from16 v2, p3

    .line 142
    .line 143
    move-object/from16 v20, p6

    .line 144
    .line 145
    :goto_5
    move v12, v1

    .line 146
    goto :goto_7

    .line 147
    :cond_a
    :goto_6
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 148
    .line 149
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 150
    .line 151
    invoke-virtual {v7, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    check-cast v5, Lbc/g;

    .line 156
    .line 157
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 158
    .line 159
    invoke-virtual {v5, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    and-int/2addr v1, v4

    .line 164
    move-object v11, v3

    .line 165
    move-object/from16 v20, v5

    .line 166
    .line 167
    move v2, v10

    .line 168
    goto :goto_5

    .line 169
    :goto_7
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 170
    .line 171
    .line 172
    const v1, -0x5fcf7bea

    .line 173
    .line 174
    .line 175
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    sget-wide v3, LV0/y;->h:J

    .line 179
    .line 180
    const v1, 0x3e4ccccd    # 0.2f

    .line 181
    .line 182
    .line 183
    invoke-static {v3, v4, v1}, LV0/y;->b(JF)J

    .line 184
    .line 185
    .line 186
    move-result-wide v3

    .line 187
    const/4 v13, 0x0

    .line 188
    invoke-virtual {v7, v13}, Lz0/q;->Y(Z)V

    .line 189
    .line 190
    .line 191
    sget-object v1, La0/h;->a:La0/g;

    .line 192
    .line 193
    invoke-static {v11, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 198
    .line 199
    invoke-static {v1, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    const/4 v3, 0x0

    .line 204
    const/4 v4, 0x0

    .line 205
    const/16 v6, 0xe

    .line 206
    .line 207
    move-object/from16 v5, p1

    .line 208
    .line 209
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    const v3, -0x5fcf4f2b

    .line 214
    .line 215
    .line 216
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 217
    .line 218
    .line 219
    and-int/lit16 v3, v12, 0x1c00

    .line 220
    .line 221
    const/16 v4, 0x800

    .line 222
    .line 223
    if-ne v3, v4, :cond_b

    .line 224
    .line 225
    move v3, v10

    .line 226
    goto :goto_8

    .line 227
    :cond_b
    move v3, v13

    .line 228
    :goto_8
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    if-nez v3, :cond_c

    .line 233
    .line 234
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 235
    .line 236
    if-ne v4, v3, :cond_d

    .line 237
    .line 238
    :cond_c
    new-instance v4, LSb/j;

    .line 239
    .line 240
    invoke-direct {v4, v2}, LSb/j;-><init>(Z)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :cond_d
    check-cast v4, Loi/l;

    .line 247
    .line 248
    invoke-virtual {v7, v13}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    invoke-static {v1, v13, v4}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    sget v3, LSb/m;->a:F

    .line 256
    .line 257
    const/4 v4, 0x0

    .line 258
    invoke-static {v1, v4, v3, v10}, LS/f1;->b(LO0/i;FFI)LO0/i;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    sget v3, LSb/m;->b:F

    .line 263
    .line 264
    sget v4, LSb/m;->c:F

    .line 265
    .line 266
    invoke-static {v1, v3, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 271
    .line 272
    invoke-static {v3, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    iget-wide v4, v7, Lz0/q;->T:J

    .line 277
    .line 278
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    invoke-static {v1, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 291
    .line 292
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 296
    .line 297
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 298
    .line 299
    .line 300
    iget-boolean v13, v7, Lz0/q;->S:Z

    .line 301
    .line 302
    if-eqz v13, :cond_e

    .line 303
    .line 304
    invoke-virtual {v7, v6}, Lz0/q;->H(Loi/a;)V

    .line 305
    .line 306
    .line 307
    goto :goto_9

    .line 308
    :cond_e
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 309
    .line 310
    .line 311
    :goto_9
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 312
    .line 313
    invoke-static {v3, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 314
    .line 315
    .line 316
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 317
    .line 318
    invoke-static {v5, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 326
    .line 327
    invoke-static {v7, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 328
    .line 329
    .line 330
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 331
    .line 332
    invoke-static {v7, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 333
    .line 334
    .line 335
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 336
    .line 337
    invoke-static {v1, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 338
    .line 339
    .line 340
    and-int/lit8 v1, v12, 0xe

    .line 341
    .line 342
    shr-int/lit8 v3, v12, 0x9

    .line 343
    .line 344
    and-int/lit16 v3, v3, 0x380

    .line 345
    .line 346
    or-int v22, v1, v3

    .line 347
    .line 348
    const/16 v18, 0x0

    .line 349
    .line 350
    const/16 v19, 0x0

    .line 351
    .line 352
    const/4 v1, 0x0

    .line 353
    const-wide/16 v4, 0x0

    .line 354
    .line 355
    const/4 v6, 0x0

    .line 356
    move-object/from16 v21, v7

    .line 357
    .line 358
    const/4 v7, 0x0

    .line 359
    const/4 v8, 0x0

    .line 360
    move v3, v10

    .line 361
    const-wide/16 v9, 0x0

    .line 362
    .line 363
    move-object v12, v11

    .line 364
    const/4 v11, 0x0

    .line 365
    move-object v13, v12

    .line 366
    const/4 v12, 0x0

    .line 367
    move-object v15, v13

    .line 368
    const-wide/16 v13, 0x0

    .line 369
    .line 370
    move-object/from16 v16, v15

    .line 371
    .line 372
    const/4 v15, 0x0

    .line 373
    move-object/from16 v17, v16

    .line 374
    .line 375
    const/16 v16, 0x0

    .line 376
    .line 377
    move-object/from16 v23, v17

    .line 378
    .line 379
    const/16 v17, 0x1

    .line 380
    .line 381
    move-object/from16 v24, v23

    .line 382
    .line 383
    const/16 v23, 0x6000

    .line 384
    .line 385
    move-object/from16 v25, v24

    .line 386
    .line 387
    const v24, 0x1bffa

    .line 388
    .line 389
    .line 390
    move/from16 v26, v2

    .line 391
    .line 392
    move-wide/from16 v2, p4

    .line 393
    .line 394
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 395
    .line 396
    .line 397
    move-object/from16 v0, v21

    .line 398
    .line 399
    const/4 v3, 0x1

    .line 400
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 401
    .line 402
    .line 403
    move-object/from16 v7, v20

    .line 404
    .line 405
    move-object/from16 v3, v25

    .line 406
    .line 407
    move/from16 v4, v26

    .line 408
    .line 409
    :goto_a
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    if-eqz v9, :cond_f

    .line 414
    .line 415
    new-instance v0, LSb/k;

    .line 416
    .line 417
    move-object/from16 v1, p0

    .line 418
    .line 419
    move-object/from16 v2, p1

    .line 420
    .line 421
    move-wide/from16 v5, p4

    .line 422
    .line 423
    move/from16 v8, p8

    .line 424
    .line 425
    invoke-direct/range {v0 .. v8}, LSb/k;-><init>(Ljava/lang/String;Loi/a;LO0/i$a;ZJLz1/X;I)V

    .line 426
    .line 427
    .line 428
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 429
    .line 430
    :cond_f
    return-void
.end method
