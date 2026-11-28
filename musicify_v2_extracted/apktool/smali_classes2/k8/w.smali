.class public final Lk8/w;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;LV0/y;Ljava/time/LocalDateTime;Ljava/lang/String;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    const v1, 0x1defb7a4

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p5

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v14

    .line 12
    or-int/lit8 v1, p6, 0x6

    .line 13
    .line 14
    move-object/from16 v2, p1

    .line 15
    .line 16
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v3, 0x10

    .line 26
    .line 27
    :goto_0
    or-int/2addr v1, v3

    .line 28
    move-object/from16 v9, p2

    .line 29
    .line 30
    invoke-virtual {v14, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const/16 v3, 0x100

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v3, 0x80

    .line 40
    .line 41
    :goto_1
    or-int/2addr v1, v3

    .line 42
    move-object/from16 v3, p3

    .line 43
    .line 44
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    const/16 v4, 0x800

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v4, 0x400

    .line 54
    .line 55
    :goto_2
    or-int/2addr v1, v4

    .line 56
    invoke-virtual {v14, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    const/16 v4, 0x4000

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v4, 0x2000

    .line 66
    .line 67
    :goto_3
    or-int/2addr v1, v4

    .line 68
    and-int/lit16 v4, v1, 0x2493

    .line 69
    .line 70
    const/16 v5, 0x2492

    .line 71
    .line 72
    if-ne v4, v5, :cond_5

    .line 73
    .line 74
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_4

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 82
    .line 83
    .line 84
    move-object/from16 v1, p0

    .line 85
    .line 86
    goto/16 :goto_9

    .line 87
    .line 88
    :cond_5
    :goto_4
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 89
    .line 90
    const/high16 v5, 0x3f800000    # 1.0f

    .line 91
    .line 92
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const-string v6, "concert_details_header"

    .line 97
    .line 98
    invoke-static {v5, v6, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 103
    .line 104
    sget-object v7, LS/e;->c:LS/e$l;

    .line 105
    .line 106
    const/16 v8, 0x30

    .line 107
    .line 108
    invoke-static {v7, v6, v14, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    iget-wide v7, v14, Lz0/q;->T:J

    .line 113
    .line 114
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-static {v5, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 127
    .line 128
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 132
    .line 133
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 134
    .line 135
    .line 136
    iget-boolean v11, v14, Lz0/q;->S:Z

    .line 137
    .line 138
    if-eqz v11, :cond_6

    .line 139
    .line 140
    invoke-virtual {v14, v10}, Lz0/q;->H(Loi/a;)V

    .line 141
    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_6
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 145
    .line 146
    .line 147
    :goto_5
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 148
    .line 149
    invoke-static {v6, v11, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 153
    .line 154
    invoke-static {v8, v6, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 162
    .line 163
    invoke-static {v14, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 164
    .line 165
    .line 166
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 167
    .line 168
    invoke-static {v14, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 169
    .line 170
    .line 171
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 172
    .line 173
    invoke-static {v5, v12, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 174
    .line 175
    .line 176
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 177
    .line 178
    const/4 v13, 0x0

    .line 179
    invoke-static {v5, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    move/from16 p5, v1

    .line 184
    .line 185
    iget-wide v0, v14, Lz0/q;->T:J

    .line 186
    .line 187
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-static {v4, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 200
    .line 201
    .line 202
    iget-boolean v13, v14, Lz0/q;->S:Z

    .line 203
    .line 204
    if-eqz v13, :cond_7

    .line 205
    .line 206
    invoke-virtual {v14, v10}, Lz0/q;->H(Loi/a;)V

    .line 207
    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_7
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 211
    .line 212
    .line 213
    :goto_6
    invoke-static {v5, v11, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v1, v6, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v0, v14, v8, v14, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v15, v12, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    sget-object v0, LS/q;->a:LS/q;

    .line 226
    .line 227
    sget v1, Lk8/x;->a:F

    .line 228
    .line 229
    invoke-static {v4, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    sget v18, Lk8/x;->b:F

    .line 234
    .line 235
    const/16 v16, 0x0

    .line 236
    .line 237
    const/16 v17, 0x0

    .line 238
    .line 239
    const/16 v20, 0x3

    .line 240
    .line 241
    move/from16 v19, v18

    .line 242
    .line 243
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    const-string v5, "concert_details_artwork"

    .line 248
    .line 249
    invoke-static {v1, v5, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    sget-object v5, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 254
    .line 255
    invoke-virtual {v5}, Lj7/a;->a()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    sget-object v6, La0/h;->a:La0/g;

    .line 260
    .line 261
    and-int/lit8 v5, p5, 0x70

    .line 262
    .line 263
    const v7, 0x30c00

    .line 264
    .line 265
    .line 266
    or-int/2addr v5, v7

    .line 267
    shl-int/lit8 v7, p5, 0xf

    .line 268
    .line 269
    const/high16 v10, 0x1c00000

    .line 270
    .line 271
    and-int/2addr v7, v10

    .line 272
    or-int v15, v5, v7

    .line 273
    .line 274
    const/4 v12, 0x0

    .line 275
    const/4 v13, 0x0

    .line 276
    move-object v5, v4

    .line 277
    const/4 v4, 0x0

    .line 278
    move-object v7, v5

    .line 279
    const/high16 v5, 0x3f800000    # 1.0f

    .line 280
    .line 281
    move-object v10, v7

    .line 282
    const/4 v7, 0x1

    .line 283
    move-object v11, v10

    .line 284
    const/4 v10, 0x0

    .line 285
    move-object/from16 v16, v11

    .line 286
    .line 287
    const/4 v11, 0x0

    .line 288
    move-object/from16 v17, v16

    .line 289
    .line 290
    const/16 v16, 0x0

    .line 291
    .line 292
    move-object/from16 v18, v17

    .line 293
    .line 294
    const/16 v17, 0xf04

    .line 295
    .line 296
    move-object v3, v2

    .line 297
    move-object v2, v1

    .line 298
    move-object/from16 v1, v18

    .line 299
    .line 300
    invoke-static/range {v2 .. v17}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 301
    .line 302
    .line 303
    sget-object v2, LO0/c$a;->i:LO0/e;

    .line 304
    .line 305
    invoke-virtual {v0, v1, v2}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    const-string v2, "concert_details_calendar_badge"

    .line 310
    .line 311
    invoke-static {v0, v2, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    invoke-static {v14}, LSb/V;->a(Lz0/n;)LSb/V$a;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    shr-int/lit8 v0, p5, 0x6

    .line 320
    .line 321
    and-int/lit8 v7, v0, 0x70

    .line 322
    .line 323
    const/16 v8, 0x8

    .line 324
    .line 325
    const/4 v5, 0x0

    .line 326
    move-object/from16 v3, p3

    .line 327
    .line 328
    move-object v6, v14

    .line 329
    invoke-static/range {v2 .. v8}, LSb/U;->a(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZLz0/n;II)V

    .line 330
    .line 331
    .line 332
    const/4 v0, 0x1

    .line 333
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 334
    .line 335
    .line 336
    const v2, -0x40d70592

    .line 337
    .line 338
    .line 339
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 340
    .line 341
    .line 342
    if-eqz p4, :cond_8

    .line 343
    .line 344
    sget v7, Lk8/x;->c:F

    .line 345
    .line 346
    const/4 v8, 0x0

    .line 347
    const/4 v9, 0x0

    .line 348
    const/4 v6, 0x0

    .line 349
    const/16 v10, 0xd

    .line 350
    .line 351
    move-object v5, v1

    .line 352
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    move-object/from16 v25, v5

    .line 357
    .line 358
    const-string v2, "concert_details_artist_name"

    .line 359
    .line 360
    invoke-static {v1, v2, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 365
    .line 366
    invoke-virtual {v14, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    check-cast v2, Lbc/a;

    .line 371
    .line 372
    iget-wide v2, v2, Lbc/a;->z:J

    .line 373
    .line 374
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 375
    .line 376
    invoke-virtual {v14, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    check-cast v4, Lbc/g;

    .line 381
    .line 382
    iget-object v4, v4, Lbc/g;->b:Lg8/a;

    .line 383
    .line 384
    invoke-virtual {v4, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 385
    .line 386
    .line 387
    move-result-object v20

    .line 388
    new-instance v12, LK1/h;

    .line 389
    .line 390
    const/4 v4, 0x3

    .line 391
    invoke-direct {v12, v4}, LK1/h;-><init>(I)V

    .line 392
    .line 393
    .line 394
    shr-int/lit8 v4, p5, 0xc

    .line 395
    .line 396
    and-int/lit8 v22, v4, 0xe

    .line 397
    .line 398
    const/16 v18, 0x0

    .line 399
    .line 400
    const/16 v19, 0x0

    .line 401
    .line 402
    const-wide/16 v4, 0x0

    .line 403
    .line 404
    const/4 v6, 0x0

    .line 405
    const/4 v7, 0x0

    .line 406
    const/4 v8, 0x0

    .line 407
    const-wide/16 v9, 0x0

    .line 408
    .line 409
    const/4 v11, 0x0

    .line 410
    move-object/from16 v21, v14

    .line 411
    .line 412
    const-wide/16 v13, 0x0

    .line 413
    .line 414
    const/4 v15, 0x0

    .line 415
    const/16 v16, 0x0

    .line 416
    .line 417
    const/16 v17, 0x0

    .line 418
    .line 419
    const/16 v23, 0x0

    .line 420
    .line 421
    const v24, 0x1fbf8

    .line 422
    .line 423
    .line 424
    move-object/from16 v0, p4

    .line 425
    .line 426
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 427
    .line 428
    .line 429
    move-object/from16 v14, v21

    .line 430
    .line 431
    :goto_7
    const/4 v0, 0x0

    .line 432
    goto :goto_8

    .line 433
    :cond_8
    move-object/from16 v25, v1

    .line 434
    .line 435
    goto :goto_7

    .line 436
    :goto_8
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 437
    .line 438
    .line 439
    const/4 v0, 0x1

    .line 440
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 441
    .line 442
    .line 443
    move-object/from16 v1, v25

    .line 444
    .line 445
    :goto_9
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 446
    .line 447
    .line 448
    move-result-object v7

    .line 449
    if-eqz v7, :cond_9

    .line 450
    .line 451
    new-instance v0, Lk8/v;

    .line 452
    .line 453
    move-object/from16 v2, p1

    .line 454
    .line 455
    move-object/from16 v3, p2

    .line 456
    .line 457
    move-object/from16 v4, p3

    .line 458
    .line 459
    move-object/from16 v5, p4

    .line 460
    .line 461
    move/from16 v6, p6

    .line 462
    .line 463
    invoke-direct/range {v0 .. v6}, Lk8/v;-><init>(LO0/i$a;Ljava/lang/String;LV0/y;Ljava/time/LocalDateTime;Ljava/lang/String;I)V

    .line 464
    .line 465
    .line 466
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 467
    .line 468
    :cond_9
    return-void
.end method
