.class public final LSb/Q4;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;ZLoi/l;Lz0/n;I)V
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    move-object/from16 v8, p3

    .line 8
    .line 9
    const-string v1, "modifier"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "onSwitchUpdated"

    .line 15
    .line 16
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v1, 0x764eaba1

    .line 20
    .line 21
    .line 22
    move-object/from16 v2, p4

    .line 23
    .line 24
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v14

    .line 28
    invoke-virtual {v14, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v9, 0x2

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v1, v9

    .line 38
    :goto_0
    or-int v1, p5, v1

    .line 39
    .line 40
    invoke-virtual {v14, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    const/16 v2, 0x20

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v2, 0x10

    .line 50
    .line 51
    :goto_1
    or-int/2addr v1, v2

    .line 52
    invoke-virtual {v14, v7}, Lz0/q;->c(Z)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    const/16 v2, 0x100

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v2, 0x80

    .line 62
    .line 63
    :goto_2
    or-int/2addr v1, v2

    .line 64
    invoke-virtual {v14, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    const/16 v2, 0x800

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const/16 v2, 0x400

    .line 74
    .line 75
    :goto_3
    or-int/2addr v1, v2

    .line 76
    and-int/lit16 v1, v1, 0x493

    .line 77
    .line 78
    const/16 v2, 0x492

    .line 79
    .line 80
    if-ne v1, v2, :cond_5

    .line 81
    .line 82
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_8

    .line 93
    .line 94
    :cond_5
    :goto_4
    new-instance v10, Lkotlin/jvm/internal/B;

    .line 95
    .line 96
    invoke-direct {v10}, Lkotlin/jvm/internal/B;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-boolean v7, v10, Lkotlin/jvm/internal/B;->a:Z

    .line 100
    .line 101
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 102
    .line 103
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lbc/l;

    .line 108
    .line 109
    iget v2, v1, Lbc/l;->g:F

    .line 110
    .line 111
    const/4 v3, 0x0

    .line 112
    const/4 v4, 0x0

    .line 113
    const/4 v1, 0x0

    .line 114
    const/16 v5, 0xd

    .line 115
    .line 116
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const v0, 0x4f01ce7c

    .line 121
    .line 122
    .line 123
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 131
    .line 132
    if-ne v0, v3, :cond_6

    .line 133
    .line 134
    new-instance v0, LSb/O4;

    .line 135
    .line 136
    const/4 v3, 0x0

    .line 137
    invoke-direct {v0, v3}, LSb/O4;-><init>(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    check-cast v0, Loi/l;

    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 147
    .line 148
    .line 149
    const/4 v4, 0x1

    .line 150
    invoke-static {v1, v4, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iget-boolean v1, v10, Lkotlin/jvm/internal/B;->a:Z

    .line 155
    .line 156
    new-instance v5, Lw1/l;

    .line 157
    .line 158
    invoke-direct {v5, v9}, Lw1/l;-><init>(I)V

    .line 159
    .line 160
    .line 161
    new-instance v11, LK/H;

    .line 162
    .line 163
    const/4 v12, 0x1

    .line 164
    invoke-direct {v11, v10, v12, v8}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v0, v1, v5, v11}, LZ/g;->b(LO0/i;ZLw1/l;LK/H;)LO0/i;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    const/16 v1, 0x3c

    .line 172
    .line 173
    int-to-float v1, v1

    .line 174
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 179
    .line 180
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    check-cast v5, Lbc/a;

    .line 185
    .line 186
    iget-wide v11, v5, Lbc/a;->l:J

    .line 187
    .line 188
    const v5, 0x3da3d70a    # 0.08f

    .line 189
    .line 190
    .line 191
    invoke-static {v11, v12, v5}, LV0/y;->b(JF)J

    .line 192
    .line 193
    .line 194
    move-result-wide v11

    .line 195
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-static {v0, v11, v12, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    sget-object v5, LS/e;->a:LS/e$k;

    .line 204
    .line 205
    sget-object v11, LO0/c$a;->j:LO0/e$b;

    .line 206
    .line 207
    invoke-static {v5, v11, v14, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    iget-wide v11, v14, Lz0/q;->T:J

    .line 212
    .line 213
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 214
    .line 215
    .line 216
    move-result v11

    .line 217
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    invoke-static {v0, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 226
    .line 227
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 231
    .line 232
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 233
    .line 234
    .line 235
    iget-boolean v15, v14, Lz0/q;->S:Z

    .line 236
    .line 237
    if-eqz v15, :cond_7

    .line 238
    .line 239
    invoke-virtual {v14, v13}, Lz0/q;->H(Loi/a;)V

    .line 240
    .line 241
    .line 242
    goto :goto_5

    .line 243
    :cond_7
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 244
    .line 245
    .line 246
    :goto_5
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 247
    .line 248
    invoke-static {v5, v13, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 252
    .line 253
    invoke-static {v12, v5, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 261
    .line 262
    invoke-static {v14, v5, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 263
    .line 264
    .line 265
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 266
    .line 267
    invoke-static {v14, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 268
    .line 269
    .line 270
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 271
    .line 272
    invoke-static {v0, v5, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 273
    .line 274
    .line 275
    if-nez v6, :cond_8

    .line 276
    .line 277
    const-string v0, ""

    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_8
    move-object v0, v6

    .line 281
    :goto_6
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    check-cast v1, Lbc/a;

    .line 286
    .line 287
    iget-wide v11, v1, Lbc/a;->l:J

    .line 288
    .line 289
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 290
    .line 291
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    check-cast v1, Lbc/g;

    .line 296
    .line 297
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 298
    .line 299
    invoke-virtual {v1, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 300
    .line 301
    .line 302
    move-result-object v29

    .line 303
    const/high16 v1, 0x3f800000    # 1.0f

    .line 304
    .line 305
    float-to-double v4, v1

    .line 306
    const-wide/16 v15, 0x0

    .line 307
    .line 308
    cmpl-double v4, v4, v15

    .line 309
    .line 310
    if-lez v4, :cond_9

    .line 311
    .line 312
    goto :goto_7

    .line 313
    :cond_9
    const-string v4, "invalid weight; must be greater than zero"

    .line 314
    .line 315
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    :goto_7
    new-instance v4, LS/x0;

    .line 319
    .line 320
    invoke-direct {v4, v1, v3}, LS/x0;-><init>(FZ)V

    .line 321
    .line 322
    .line 323
    invoke-static {v4, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    const/4 v3, 0x0

    .line 328
    invoke-static {v1, v2, v3, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    new-instance v4, LS/r1;

    .line 333
    .line 334
    invoke-direct {v4}, LS/r1;-><init>()V

    .line 335
    .line 336
    .line 337
    invoke-interface {v1, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    const/16 v28, 0x0

    .line 342
    .line 343
    const/16 v31, 0x0

    .line 344
    .line 345
    move-object/from16 v30, v14

    .line 346
    .line 347
    const-wide/16 v13, 0x0

    .line 348
    .line 349
    const/4 v15, 0x0

    .line 350
    const/16 v16, 0x0

    .line 351
    .line 352
    const/16 v17, 0x0

    .line 353
    .line 354
    const-wide/16 v18, 0x0

    .line 355
    .line 356
    const/16 v20, 0x0

    .line 357
    .line 358
    const/16 v21, 0x0

    .line 359
    .line 360
    const-wide/16 v22, 0x0

    .line 361
    .line 362
    const/16 v24, 0x0

    .line 363
    .line 364
    const/16 v25, 0x0

    .line 365
    .line 366
    const/16 v26, 0x0

    .line 367
    .line 368
    const/16 v27, 0x0

    .line 369
    .line 370
    const/16 v32, 0x0

    .line 371
    .line 372
    const v33, 0x1fff8

    .line 373
    .line 374
    .line 375
    move/from16 v34, v9

    .line 376
    .line 377
    move-object v9, v0

    .line 378
    move/from16 v0, v34

    .line 379
    .line 380
    move-object/from16 v34, v10

    .line 381
    .line 382
    move-object v10, v1

    .line 383
    move-object/from16 v1, v34

    .line 384
    .line 385
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 386
    .line 387
    .line 388
    new-instance v4, LS/r1;

    .line 389
    .line 390
    invoke-direct {v4}, LS/r1;-><init>()V

    .line 391
    .line 392
    .line 393
    invoke-static {v4, v2, v3, v0}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 394
    .line 395
    .line 396
    move-result-object v11

    .line 397
    iget-boolean v9, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 398
    .line 399
    const/4 v12, 0x0

    .line 400
    const/4 v13, 0x0

    .line 401
    const/4 v10, 0x0

    .line 402
    const/16 v15, 0x30

    .line 403
    .line 404
    const/16 v16, 0x78

    .line 405
    .line 406
    move-object/from16 v14, v30

    .line 407
    .line 408
    invoke-static/range {v9 .. v16}, Lw0/t5;->a(ZLoi/l;LO0/i;ZLw0/p5;Lz0/n;II)V

    .line 409
    .line 410
    .line 411
    const/4 v0, 0x1

    .line 412
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 413
    .line 414
    .line 415
    :goto_8
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    if-eqz v9, :cond_a

    .line 420
    .line 421
    new-instance v0, LSb/P4;

    .line 422
    .line 423
    move-object/from16 v1, p0

    .line 424
    .line 425
    move/from16 v5, p5

    .line 426
    .line 427
    move-object v2, v6

    .line 428
    move v3, v7

    .line 429
    move-object v4, v8

    .line 430
    invoke-direct/range {v0 .. v5}, LSb/P4;-><init>(LO0/i;Ljava/lang/String;ZLoi/l;I)V

    .line 431
    .line 432
    .line 433
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 434
    .line 435
    :cond_a
    return-void
.end method
