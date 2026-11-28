.class public final Lcb/Y0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcb/Y0$l;
    }
.end annotation


# direct methods
.method public static final a(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;Lz0/n;I)V
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/SocialProfileStatus;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    move/from16 v7, p3

    .line 6
    .line 7
    const v1, -0x66d75208

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p2

    .line 11
    .line 12
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v8

    .line 16
    and-int/lit8 v1, v7, 0x6

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v1, v2

    .line 30
    :goto_0
    or-int/2addr v1, v7

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v1, v7

    .line 33
    :goto_1
    and-int/lit8 v3, v7, 0x30

    .line 34
    .line 35
    if-nez v3, :cond_3

    .line 36
    .line 37
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    const/16 v3, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v3, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v1, v3

    .line 49
    :cond_3
    and-int/lit8 v1, v1, 0x13

    .line 50
    .line 51
    const/16 v3, 0x12

    .line 52
    .line 53
    if-ne v1, v3, :cond_5

    .line 54
    .line 55
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 63
    .line 64
    .line 65
    move-object v2, v8

    .line 66
    goto/16 :goto_9

    .line 67
    .line 68
    :cond_5
    :goto_3
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 69
    .line 70
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lbc/a;

    .line 75
    .line 76
    iget-wide v3, v3, Lbc/a;->i:J

    .line 77
    .line 78
    sget-object v6, Lcb/Y0$l;->a:[I

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    aget v9, v6, v9

    .line 85
    .line 86
    const/4 v10, 0x1

    .line 87
    const/4 v11, 0x0

    .line 88
    if-eq v9, v10, :cond_7

    .line 89
    .line 90
    if-eq v9, v2, :cond_6

    .line 91
    .line 92
    const v9, -0x75dadf8f

    .line 93
    .line 94
    .line 95
    const v12, 0x7f140ab0

    .line 96
    .line 97
    .line 98
    invoke-static {v8, v9, v12, v8, v11}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    goto :goto_4

    .line 103
    :cond_6
    const v9, -0x75dae96c

    .line 104
    .line 105
    .line 106
    const v12, 0x7f140aad

    .line 107
    .line 108
    .line 109
    invoke-static {v8, v9, v12, v8, v11}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    goto :goto_4

    .line 114
    :cond_7
    const v9, -0x75daf773

    .line 115
    .line 116
    .line 117
    const v12, 0x7f140aae

    .line 118
    .line 119
    .line 120
    invoke-static {v8, v9, v12, v8, v11}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    aget v6, v6, v12

    .line 129
    .line 130
    if-eq v6, v10, :cond_9

    .line 131
    .line 132
    if-eq v6, v2, :cond_8

    .line 133
    .line 134
    sget-object v2, LSb/u3;->Filled:LSb/u3;

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_8
    sget-object v2, LSb/u3;->OutlinedSecondary:LSb/u3;

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_9
    sget-object v2, LSb/u3;->OutlinedKey:LSb/u3;

    .line 141
    .line 142
    :goto_5
    const v6, -0x75daaf88

    .line 143
    .line 144
    .line 145
    invoke-virtual {v8, v6}, Lz0/q;->P(I)V

    .line 146
    .line 147
    .line 148
    sget-object v6, LSb/u3;->Filled:LSb/u3;

    .line 149
    .line 150
    if-ne v2, v6, :cond_a

    .line 151
    .line 152
    new-instance v1, Lkotlin/Pair;

    .line 153
    .line 154
    sget-wide v12, LV0/y;->e:J

    .line 155
    .line 156
    new-instance v2, LV0/y;

    .line 157
    .line 158
    invoke-direct {v2, v12, v13}, LV0/y;-><init>(J)V

    .line 159
    .line 160
    .line 161
    const/4 v6, 0x0

    .line 162
    invoke-direct {v1, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto :goto_6

    .line 166
    :cond_a
    sget-object v6, LSb/u3;->OutlinedKey:LSb/u3;

    .line 167
    .line 168
    if-ne v2, v6, :cond_b

    .line 169
    .line 170
    new-instance v1, Lkotlin/Pair;

    .line 171
    .line 172
    new-instance v2, LV0/y;

    .line 173
    .line 174
    invoke-direct {v2, v3, v4}, LV0/y;-><init>(J)V

    .line 175
    .line 176
    .line 177
    new-instance v6, LV0/y;

    .line 178
    .line 179
    invoke-direct {v6, v3, v4}, LV0/y;-><init>(J)V

    .line 180
    .line 181
    .line 182
    invoke-direct {v1, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_b
    sget-object v6, LSb/u3;->OutlinedSecondary:LSb/u3;

    .line 187
    .line 188
    if-ne v2, v6, :cond_f

    .line 189
    .line 190
    new-instance v2, Lkotlin/Pair;

    .line 191
    .line 192
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    check-cast v6, Lbc/a;

    .line 197
    .line 198
    iget-wide v12, v6, Lbc/a;->A:J

    .line 199
    .line 200
    new-instance v6, LV0/y;

    .line 201
    .line 202
    invoke-direct {v6, v12, v13}, LV0/y;-><init>(J)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    check-cast v1, Lbc/a;

    .line 210
    .line 211
    iget-wide v12, v1, Lbc/a;->A:J

    .line 212
    .line 213
    new-instance v1, LV0/y;

    .line 214
    .line 215
    invoke-direct {v1, v12, v13}, LV0/y;-><init>(J)V

    .line 216
    .line 217
    .line 218
    invoke-direct {v2, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    move-object v1, v2

    .line 222
    :goto_6
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    check-cast v2, LV0/y;

    .line 230
    .line 231
    iget-wide v12, v2, LV0/y;->a:J

    .line 232
    .line 233
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    check-cast v1, LV0/y;

    .line 238
    .line 239
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 240
    .line 241
    sget v6, Lcb/B;->i:F

    .line 242
    .line 243
    invoke-static {v6}, La0/h;->a(F)La0/g;

    .line 244
    .line 245
    .line 246
    move-result-object v14

    .line 247
    invoke-static {v2, v14}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    if-eqz v1, :cond_c

    .line 252
    .line 253
    sget v3, Lcb/B;->j:F

    .line 254
    .line 255
    invoke-static {v6}, La0/h;->a(F)La0/g;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    iget-wide v10, v1, LV0/y;->a:J

    .line 260
    .line 261
    invoke-static {v3, v10, v11, v2, v4}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    goto :goto_7

    .line 266
    :cond_c
    sget-object v1, LV0/a0;->a:LV0/a0$a;

    .line 267
    .line 268
    invoke-static {v2, v3, v4, v1}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    :goto_7
    invoke-interface {v14, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    const/4 v3, 0x0

    .line 277
    const/4 v4, 0x0

    .line 278
    const/4 v2, 0x0

    .line 279
    const/16 v6, 0xf

    .line 280
    .line 281
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    sget v2, Lcb/B;->k:F

    .line 286
    .line 287
    sget v3, Lcb/B;->l:F

    .line 288
    .line 289
    invoke-static {v1, v2, v3}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 294
    .line 295
    const/4 v15, 0x0

    .line 296
    invoke-static {v2, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    iget-wide v3, v8, Lz0/q;->T:J

    .line 301
    .line 302
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 315
    .line 316
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 317
    .line 318
    .line 319
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 320
    .line 321
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 322
    .line 323
    .line 324
    iget-boolean v10, v8, Lz0/q;->S:Z

    .line 325
    .line 326
    if-eqz v10, :cond_d

    .line 327
    .line 328
    invoke-virtual {v8, v6}, Lz0/q;->H(Loi/a;)V

    .line 329
    .line 330
    .line 331
    goto :goto_8

    .line 332
    :cond_d
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 333
    .line 334
    .line 335
    :goto_8
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 336
    .line 337
    invoke-static {v2, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 338
    .line 339
    .line 340
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 341
    .line 342
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 343
    .line 344
    .line 345
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 350
    .line 351
    invoke-static {v8, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 352
    .line 353
    .line 354
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 355
    .line 356
    invoke-static {v8, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 357
    .line 358
    .line 359
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 360
    .line 361
    invoke-static {v1, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 362
    .line 363
    .line 364
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 365
    .line 366
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    check-cast v1, Lbc/g;

    .line 371
    .line 372
    iget-object v1, v1, Lbc/g;->x:Lg8/a;

    .line 373
    .line 374
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 375
    .line 376
    .line 377
    move-result-object v28

    .line 378
    const/16 v27, 0x0

    .line 379
    .line 380
    const/16 v30, 0x0

    .line 381
    .line 382
    move-object/from16 v29, v8

    .line 383
    .line 384
    move-object v8, v9

    .line 385
    const/4 v9, 0x0

    .line 386
    move-wide v10, v12

    .line 387
    const-wide/16 v12, 0x0

    .line 388
    .line 389
    const/4 v14, 0x0

    .line 390
    const/4 v15, 0x0

    .line 391
    const/16 v16, 0x0

    .line 392
    .line 393
    const-wide/16 v17, 0x0

    .line 394
    .line 395
    const/16 v19, 0x0

    .line 396
    .line 397
    const/16 v20, 0x0

    .line 398
    .line 399
    const-wide/16 v21, 0x0

    .line 400
    .line 401
    const/16 v23, 0x0

    .line 402
    .line 403
    const/16 v24, 0x0

    .line 404
    .line 405
    const/16 v25, 0x1

    .line 406
    .line 407
    const/16 v26, 0x0

    .line 408
    .line 409
    const/16 v31, 0x6000

    .line 410
    .line 411
    const v32, 0x1bffa

    .line 412
    .line 413
    .line 414
    const/4 v1, 0x1

    .line 415
    invoke-static/range {v8 .. v32}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 416
    .line 417
    .line 418
    move-object/from16 v2, v29

    .line 419
    .line 420
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    .line 421
    .line 422
    .line 423
    :goto_9
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    if-eqz v1, :cond_e

    .line 428
    .line 429
    new-instance v2, Lcb/R0;

    .line 430
    .line 431
    invoke-direct {v2, v0, v5, v7}, Lcb/R0;-><init>(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;I)V

    .line 432
    .line 433
    .line 434
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 435
    .line 436
    :cond_e
    return-void

    .line 437
    :cond_f
    new-instance v0, Lai/n;

    .line 438
    .line 439
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 440
    .line 441
    .line 442
    throw v0
.end method

.method public static final b(ILoi/a;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Loi/a<",
            "Ljava/lang/Integer;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x7b35cb6

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p4, 0x6

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p3, p0}, Lz0/q;->e(I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    move v0, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, p4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p4

    .line 25
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    .line 27
    const/16 v3, 0x20

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    move v2, v3

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v2, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v2

    .line 42
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 43
    .line 44
    const/16 v4, 0x100

    .line 45
    .line 46
    if-nez v2, :cond_5

    .line 47
    .line 48
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    move v2, v4

    .line 55
    goto :goto_3

    .line 56
    :cond_4
    const/16 v2, 0x80

    .line 57
    .line 58
    :goto_3
    or-int/2addr v0, v2

    .line 59
    :cond_5
    and-int/lit16 v2, v0, 0x93

    .line 60
    .line 61
    const/16 v5, 0x92

    .line 62
    .line 63
    if-ne v2, v5, :cond_7

    .line 64
    .line 65
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_6

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_6
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    goto :goto_8

    .line 76
    :cond_7
    :goto_4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const v5, 0x46e770ef

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3, v5}, Lz0/q;->P(I)V

    .line 84
    .line 85
    .line 86
    and-int/lit8 v5, v0, 0x70

    .line 87
    .line 88
    const/4 v6, 0x0

    .line 89
    const/4 v7, 0x1

    .line 90
    if-ne v5, v3, :cond_8

    .line 91
    .line 92
    move v3, v7

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move v3, v6

    .line 95
    :goto_5
    and-int/lit8 v5, v0, 0xe

    .line 96
    .line 97
    if-ne v5, v1, :cond_9

    .line 98
    .line 99
    move v1, v7

    .line 100
    goto :goto_6

    .line 101
    :cond_9
    move v1, v6

    .line 102
    :goto_6
    or-int/2addr v1, v3

    .line 103
    and-int/lit16 v0, v0, 0x380

    .line 104
    .line 105
    if-ne v0, v4, :cond_a

    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_a
    move v7, v6

    .line 109
    :goto_7
    or-int v0, v1, v7

    .line 110
    .line 111
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-nez v0, :cond_b

    .line 116
    .line 117
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-ne v1, v0, :cond_c

    .line 120
    .line 121
    :cond_b
    new-instance v1, Lcb/Y0$a;

    .line 122
    .line 123
    const/4 v0, 0x0

    .line 124
    invoke-direct {v1, p1, p0, p2, v0}, Lcb/Y0$a;-><init>(Loi/a;ILoi/a;Lkotlin/coroutines/Continuation;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p3, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_c
    check-cast v1, Loi/p;

    .line 131
    .line 132
    invoke-virtual {p3, v6}, Lz0/q;->Y(Z)V

    .line 133
    .line 134
    .line 135
    invoke-static {v2, v1, p3}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 136
    .line 137
    .line 138
    :goto_8
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    if-eqz p3, :cond_d

    .line 143
    .line 144
    new-instance v0, Lcb/V0;

    .line 145
    .line 146
    invoke-direct {v0, p0, p1, p2, p4}, Lcb/V0;-><init>(ILoi/a;Loi/a;I)V

    .line 147
    .line 148
    .line 149
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 150
    .line 151
    :cond_d
    return-void
.end method

.method public static final c(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v9, p3

    .line 6
    .line 7
    const v2, -0x5569bdac

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p2

    .line 11
    .line 12
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    or-int/2addr v2, v9

    .line 27
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v4, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v2, v4

    .line 39
    and-int/lit8 v4, v2, 0x13

    .line 40
    .line 41
    const/16 v5, 0x12

    .line 42
    .line 43
    if-ne v4, v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_7

    .line 56
    .line 57
    :cond_3
    :goto_2
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 58
    .line 59
    sget v5, Lcb/B;->d:F

    .line 60
    .line 61
    invoke-static {v4, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    sget-object v7, La0/h;->a:La0/g;

    .line 66
    .line 67
    invoke-static {v5, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const v8, 0x7f060370

    .line 72
    .line 73
    .line 74
    invoke-static {v6, v8}, Lu1/a;->a(Lz0/n;I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v10

    .line 78
    new-instance v8, LV0/y;

    .line 79
    .line 80
    invoke-direct {v8, v10, v11}, LV0/y;-><init>(J)V

    .line 81
    .line 82
    .line 83
    const v10, 0x7f060371

    .line 84
    .line 85
    .line 86
    invoke-static {v6, v10}, Lu1/a;->a(Lz0/n;I)J

    .line 87
    .line 88
    .line 89
    move-result-wide v10

    .line 90
    new-instance v12, LV0/y;

    .line 91
    .line 92
    invoke-direct {v12, v10, v11}, LV0/y;-><init>(J)V

    .line 93
    .line 94
    .line 95
    filled-new-array {v8, v12}, [LV0/y;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {v8}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    const/4 v10, 0x0

    .line 104
    const/16 v11, 0xe

    .line 105
    .line 106
    invoke-static {v8, v10, v10, v11}, LV0/v$a;->g(Ljava/util/List;FFI)LV0/S;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    const/4 v10, 0x0

    .line 111
    const/4 v12, 0x6

    .line 112
    invoke-static {v5, v8, v10, v12}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 117
    .line 118
    const/4 v10, 0x0

    .line 119
    invoke-static {v8, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    iget-wide v13, v6, Lz0/q;->T:J

    .line 124
    .line 125
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    invoke-static {v5, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 138
    .line 139
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 143
    .line 144
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 145
    .line 146
    .line 147
    move/from16 p2, v11

    .line 148
    .line 149
    iget-boolean v11, v6, Lz0/q;->S:Z

    .line 150
    .line 151
    if-eqz v11, :cond_4

    .line 152
    .line 153
    invoke-virtual {v6, v15}, Lz0/q;->H(Loi/a;)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_4
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 158
    .line 159
    .line 160
    :goto_3
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 161
    .line 162
    invoke-static {v8, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 166
    .line 167
    invoke-static {v14, v8, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 175
    .line 176
    invoke-static {v6, v8, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 177
    .line 178
    .line 179
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 180
    .line 181
    invoke-static {v6, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 182
    .line 183
    .line 184
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 185
    .line 186
    invoke-static {v5, v8, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    const/4 v11, 0x1

    .line 190
    if-eqz v1, :cond_5

    .line 191
    .line 192
    const v3, -0x17ca60a3

    .line 193
    .line 194
    .line 195
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 196
    .line 197
    .line 198
    sget-object v3, Lm1/k$a;->a:Lm1/k$a$a;

    .line 199
    .line 200
    const/high16 v5, 0x3f800000    # 1.0f

    .line 201
    .line 202
    invoke-static {v4, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-static {v4, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    shr-int/lit8 v2, v2, 0x3

    .line 211
    .line 212
    and-int/lit8 v2, v2, 0xe

    .line 213
    .line 214
    const v5, 0x180030

    .line 215
    .line 216
    .line 217
    or-int v7, v2, v5

    .line 218
    .line 219
    const/4 v2, 0x0

    .line 220
    const/4 v5, 0x0

    .line 221
    const/16 v8, 0xfb8

    .line 222
    .line 223
    move-object/from16 v35, v4

    .line 224
    .line 225
    move-object v4, v3

    .line 226
    move-object/from16 v3, v35

    .line 227
    .line 228
    invoke-static/range {v1 .. v8}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 232
    .line 233
    .line 234
    move v3, v11

    .line 235
    goto/16 :goto_6

    .line 236
    .line 237
    :cond_5
    const v2, -0x17c5ff11

    .line 238
    .line 239
    .line 240
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    const-string v4, " "

    .line 252
    .line 253
    filled-new-array {v4}, [Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-static {v2, v4, v12}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    check-cast v2, Ljava/lang/Iterable;

    .line 262
    .line 263
    new-instance v4, Ljava/util/ArrayList;

    .line 264
    .line 265
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 266
    .line 267
    .line 268
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    :cond_6
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    if-eqz v5, :cond_7

    .line 277
    .line 278
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    move-object v7, v5

    .line 283
    check-cast v7, Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    if-lez v7, :cond_6

    .line 290
    .line 291
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-lt v2, v3, :cond_8

    .line 300
    .line 301
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Ljava/lang/CharSequence;

    .line 306
    .line 307
    invoke-static {v2}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    invoke-static {v2}, Ljava/lang/Character;->toUpperCase(C)C

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Ljava/lang/CharSequence;

    .line 320
    .line 321
    invoke-static {v3}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    invoke-static {v3}, Ljava/lang/Character;->toUpperCase(C)C

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    new-instance v4, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    goto :goto_5

    .line 345
    :cond_8
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    if-ne v2, v11, :cond_9

    .line 350
    .line 351
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    check-cast v2, Ljava/lang/CharSequence;

    .line 356
    .line 357
    invoke-static {v2}, LGj/B;->n0(Ljava/lang/CharSequence;)C

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    invoke-static {v2}, Ljava/lang/Character;->toUpperCase(C)C

    .line 362
    .line 363
    .line 364
    move-result v2

    .line 365
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    goto :goto_5

    .line 370
    :cond_9
    const-string v2, ""

    .line 371
    .line 372
    :goto_5
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 373
    .line 374
    invoke-virtual {v6, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Lbc/g;

    .line 379
    .line 380
    iget-object v3, v3, Lbc/g;->i:Lg8/a;

    .line 381
    .line 382
    invoke-virtual {v3, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 383
    .line 384
    .line 385
    move-result-object v30

    .line 386
    sget-wide v12, LV0/y;->e:J

    .line 387
    .line 388
    const/16 v29, 0x0

    .line 389
    .line 390
    const/16 v32, 0x180

    .line 391
    .line 392
    move v3, v11

    .line 393
    const/4 v11, 0x0

    .line 394
    const-wide/16 v14, 0x0

    .line 395
    .line 396
    const/16 v16, 0x0

    .line 397
    .line 398
    const/16 v17, 0x0

    .line 399
    .line 400
    const/16 v18, 0x0

    .line 401
    .line 402
    const-wide/16 v19, 0x0

    .line 403
    .line 404
    const/16 v21, 0x0

    .line 405
    .line 406
    const/16 v22, 0x0

    .line 407
    .line 408
    const-wide/16 v23, 0x0

    .line 409
    .line 410
    const/16 v25, 0x0

    .line 411
    .line 412
    const/16 v26, 0x0

    .line 413
    .line 414
    const/16 v27, 0x0

    .line 415
    .line 416
    const/16 v28, 0x0

    .line 417
    .line 418
    const/16 v33, 0x0

    .line 419
    .line 420
    const v34, 0x1fffa

    .line 421
    .line 422
    .line 423
    move/from16 v31, v10

    .line 424
    .line 425
    move-object v10, v2

    .line 426
    move/from16 v2, v31

    .line 427
    .line 428
    move-object/from16 v31, v6

    .line 429
    .line 430
    invoke-static/range {v10 .. v34}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 434
    .line 435
    .line 436
    :goto_6
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 437
    .line 438
    .line 439
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    if-eqz v2, :cond_a

    .line 444
    .line 445
    new-instance v3, LN/e;

    .line 446
    .line 447
    const/4 v4, 0x1

    .line 448
    invoke-direct {v3, v9, v4, v0, v1}, LN/e;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 452
    .line 453
    :cond_a
    return-void
.end method

.method public static final d(Ldb/g;ZLoi/a;Loi/a;Loi/a;Lz0/n;I)V
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/g;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    const v0, -0x66ab47cd

    .line 12
    .line 13
    .line 14
    move-object/from16 v6, p5

    .line 15
    .line 16
    invoke-interface {v6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v10

    .line 20
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int v0, p6, v0

    .line 30
    .line 31
    invoke-virtual {v10, v2}, Lz0/q;->c(Z)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    const/16 v6, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v6, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v0, v6

    .line 43
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_2

    .line 48
    .line 49
    const/16 v6, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v6, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v0, v6

    .line 55
    invoke-virtual {v10, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_3

    .line 60
    .line 61
    const/16 v6, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v6, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v6

    .line 67
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_4

    .line 72
    .line 73
    const/16 v6, 0x4000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/16 v6, 0x2000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v0, v6

    .line 79
    and-int/lit16 v6, v0, 0x2493

    .line 80
    .line 81
    const/16 v8, 0x2492

    .line 82
    .line 83
    if-ne v6, v8, :cond_6

    .line 84
    .line 85
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-nez v6, :cond_5

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_d

    .line 96
    .line 97
    :cond_6
    :goto_5
    sget-object v6, Lp1/o0;->l:Lz0/E1;

    .line 98
    .line 99
    invoke-virtual {v10, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Ld1/a;

    .line 104
    .line 105
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 106
    .line 107
    sget-object v9, LS/e;->c:LS/e$l;

    .line 108
    .line 109
    sget-object v11, LO0/c$a;->m:LO0/e$a;

    .line 110
    .line 111
    const/4 v12, 0x0

    .line 112
    invoke-static {v9, v11, v10, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 113
    .line 114
    .line 115
    move-result-object v13

    .line 116
    iget-wide v14, v10, Lz0/q;->T:J

    .line 117
    .line 118
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 123
    .line 124
    .line 125
    move-result-object v15

    .line 126
    invoke-static {v8, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v12

    .line 130
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 131
    .line 132
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 136
    .line 137
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 138
    .line 139
    .line 140
    iget-boolean v2, v10, Lz0/q;->S:Z

    .line 141
    .line 142
    if-eqz v2, :cond_7

    .line 143
    .line 144
    invoke-virtual {v10, v7}, Lz0/q;->H(Loi/a;)V

    .line 145
    .line 146
    .line 147
    goto :goto_6

    .line 148
    :cond_7
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 149
    .line 150
    .line 151
    :goto_6
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 152
    .line 153
    invoke-static {v13, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 157
    .line 158
    invoke-static {v15, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v14

    .line 165
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 166
    .line 167
    invoke-static {v10, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 168
    .line 169
    .line 170
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 171
    .line 172
    invoke-static {v10, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 173
    .line 174
    .line 175
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 176
    .line 177
    invoke-static {v12, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 178
    .line 179
    .line 180
    const/high16 v12, 0x3f800000    # 1.0f

    .line 181
    .line 182
    move-object/from16 v17, v9

    .line 183
    .line 184
    invoke-static {v8, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    const v12, -0x71add065

    .line 189
    .line 190
    .line 191
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v12

    .line 198
    move/from16 v19, v12

    .line 199
    .line 200
    and-int/lit16 v12, v0, 0x1c00

    .line 201
    .line 202
    move/from16 v31, v0

    .line 203
    .line 204
    const/16 v0, 0x800

    .line 205
    .line 206
    if-ne v12, v0, :cond_8

    .line 207
    .line 208
    const/4 v0, 0x1

    .line 209
    goto :goto_7

    .line 210
    :cond_8
    const/4 v0, 0x0

    .line 211
    :goto_7
    or-int v0, v19, v0

    .line 212
    .line 213
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v12

    .line 217
    if-nez v0, :cond_9

    .line 218
    .line 219
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 220
    .line 221
    if-ne v12, v0, :cond_a

    .line 222
    .line 223
    :cond_9
    new-instance v12, LN0/g;

    .line 224
    .line 225
    const/4 v0, 0x1

    .line 226
    invoke-direct {v12, v6, v0, v4}, LN0/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_a
    check-cast v12, Loi/a;

    .line 233
    .line 234
    const/4 v0, 0x0

    .line 235
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 236
    .line 237
    .line 238
    invoke-static {v9, v12, v3}, LK/U;->e(LO0/i;Loi/a;Loi/a;)LO0/i;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    sget v6, Lcb/B;->a:F

    .line 243
    .line 244
    sget v9, Lcb/B;->c:F

    .line 245
    .line 246
    invoke-static {v0, v6, v9}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    sget-object v9, LO0/c$a;->k:LO0/e$b;

    .line 251
    .line 252
    sget-object v12, LS/e;->a:LS/e$k;

    .line 253
    .line 254
    const/16 v3, 0x30

    .line 255
    .line 256
    invoke-static {v12, v9, v10, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    move-object v9, v11

    .line 261
    iget-wide v11, v10, Lz0/q;->T:J

    .line 262
    .line 263
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 264
    .line 265
    .line 266
    move-result v11

    .line 267
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 268
    .line 269
    .line 270
    move-result-object v12

    .line 271
    invoke-static {v0, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 276
    .line 277
    .line 278
    iget-boolean v4, v10, Lz0/q;->S:Z

    .line 279
    .line 280
    if-eqz v4, :cond_b

    .line 281
    .line 282
    invoke-virtual {v10, v7}, Lz0/q;->H(Loi/a;)V

    .line 283
    .line 284
    .line 285
    goto :goto_8

    .line 286
    :cond_b
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 287
    .line 288
    .line 289
    :goto_8
    invoke-static {v3, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 290
    .line 291
    .line 292
    invoke-static {v12, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 293
    .line 294
    .line 295
    invoke-static {v11, v10, v15, v10, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 296
    .line 297
    .line 298
    invoke-static {v0, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 299
    .line 300
    .line 301
    iget-object v0, v1, Ldb/g;->b:Ljava/lang/String;

    .line 302
    .line 303
    iget-object v3, v1, Ldb/g;->d:Ljava/lang/String;

    .line 304
    .line 305
    const/4 v4, 0x0

    .line 306
    invoke-static {v0, v3, v10, v4}, Lcb/Y0;->c(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 307
    .line 308
    .line 309
    sget v0, Lcb/B;->e:F

    .line 310
    .line 311
    invoke-static {v8, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    invoke-static {v3, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 316
    .line 317
    .line 318
    const/high16 v3, 0x3f800000    # 1.0f

    .line 319
    .line 320
    float-to-double v11, v3

    .line 321
    const-wide/16 v18, 0x0

    .line 322
    .line 323
    cmpl-double v4, v11, v18

    .line 324
    .line 325
    if-lez v4, :cond_c

    .line 326
    .line 327
    goto :goto_9

    .line 328
    :cond_c
    const-string v4, "invalid weight; must be greater than zero"

    .line 329
    .line 330
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :goto_9
    new-instance v4, LS/x0;

    .line 334
    .line 335
    const/4 v11, 0x1

    .line 336
    invoke-direct {v4, v3, v11}, LS/x0;-><init>(FZ)V

    .line 337
    .line 338
    .line 339
    move-object/from16 v3, v17

    .line 340
    .line 341
    const/4 v11, 0x0

    .line 342
    invoke-static {v3, v9, v10, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    iget-wide v11, v10, Lz0/q;->T:J

    .line 347
    .line 348
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 349
    .line 350
    .line 351
    move-result v9

    .line 352
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 353
    .line 354
    .line 355
    move-result-object v11

    .line 356
    invoke-static {v4, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 361
    .line 362
    .line 363
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 364
    .line 365
    if-eqz v12, :cond_d

    .line 366
    .line 367
    invoke-virtual {v10, v7}, Lz0/q;->H(Loi/a;)V

    .line 368
    .line 369
    .line 370
    goto :goto_a

    .line 371
    :cond_d
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 372
    .line 373
    .line 374
    :goto_a
    invoke-static {v3, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 375
    .line 376
    .line 377
    invoke-static {v11, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 378
    .line 379
    .line 380
    invoke-static {v9, v10, v15, v10, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 381
    .line 382
    .line 383
    invoke-static {v4, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 384
    .line 385
    .line 386
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 387
    .line 388
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    check-cast v3, Lbc/g;

    .line 393
    .line 394
    iget-object v3, v3, Lbc/g;->n:Lg8/a;

    .line 395
    .line 396
    invoke-virtual {v3, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 397
    .line 398
    .line 399
    move-result-object v26

    .line 400
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 401
    .line 402
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    check-cast v4, Lbc/a;

    .line 407
    .line 408
    iget-wide v4, v4, Lbc/a;->z:J

    .line 409
    .line 410
    move v7, v6

    .line 411
    iget-object v6, v1, Ldb/g;->b:Ljava/lang/String;

    .line 412
    .line 413
    const/16 v25, 0x0

    .line 414
    .line 415
    const/16 v28, 0x0

    .line 416
    .line 417
    move v9, v7

    .line 418
    const/4 v7, 0x0

    .line 419
    move-object/from16 v27, v10

    .line 420
    .line 421
    const-wide/16 v10, 0x0

    .line 422
    .line 423
    const/4 v12, 0x0

    .line 424
    const/4 v13, 0x0

    .line 425
    const/4 v14, 0x0

    .line 426
    const-wide/16 v15, 0x0

    .line 427
    .line 428
    const/16 v17, 0x0

    .line 429
    .line 430
    const/16 v18, 0x0

    .line 431
    .line 432
    const-wide/16 v19, 0x0

    .line 433
    .line 434
    const/16 v21, 0x2

    .line 435
    .line 436
    const/16 v22, 0x0

    .line 437
    .line 438
    const/16 v23, 0x1

    .line 439
    .line 440
    const/16 v24, 0x0

    .line 441
    .line 442
    const/16 v29, 0x6180

    .line 443
    .line 444
    const v30, 0x1affa

    .line 445
    .line 446
    .line 447
    move/from16 v32, v9

    .line 448
    .line 449
    move-wide/from16 v33, v4

    .line 450
    .line 451
    move-object v4, v8

    .line 452
    move-wide/from16 v8, v33

    .line 453
    .line 454
    const/4 v5, 0x0

    .line 455
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v10, v27

    .line 459
    .line 460
    const v6, 0x31e26585

    .line 461
    .line 462
    .line 463
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 464
    .line 465
    .line 466
    iget-object v6, v1, Ldb/g;->c:Ljava/lang/String;

    .line 467
    .line 468
    if-eqz v6, :cond_f

    .line 469
    .line 470
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 471
    .line 472
    .line 473
    move-result v7

    .line 474
    if-nez v7, :cond_e

    .line 475
    .line 476
    goto :goto_b

    .line 477
    :cond_e
    const-string v7, "@"

    .line 478
    .line 479
    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v6

    .line 483
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    check-cast v2, Lbc/g;

    .line 488
    .line 489
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 490
    .line 491
    invoke-virtual {v2, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 492
    .line 493
    .line 494
    move-result-object v26

    .line 495
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    check-cast v2, Lbc/a;

    .line 500
    .line 501
    iget-wide v8, v2, Lbc/a;->A:J

    .line 502
    .line 503
    const/16 v25, 0x0

    .line 504
    .line 505
    const/16 v28, 0x0

    .line 506
    .line 507
    const/4 v7, 0x0

    .line 508
    move-object/from16 v27, v10

    .line 509
    .line 510
    const-wide/16 v10, 0x0

    .line 511
    .line 512
    const/4 v12, 0x0

    .line 513
    const/4 v13, 0x0

    .line 514
    const/4 v14, 0x0

    .line 515
    const-wide/16 v15, 0x0

    .line 516
    .line 517
    const/16 v17, 0x0

    .line 518
    .line 519
    const/16 v18, 0x0

    .line 520
    .line 521
    const-wide/16 v19, 0x0

    .line 522
    .line 523
    const/16 v21, 0x2

    .line 524
    .line 525
    const/16 v22, 0x0

    .line 526
    .line 527
    const/16 v23, 0x1

    .line 528
    .line 529
    const/16 v24, 0x0

    .line 530
    .line 531
    const/16 v29, 0x6180

    .line 532
    .line 533
    const v30, 0x1affa

    .line 534
    .line 535
    .line 536
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 537
    .line 538
    .line 539
    move-object/from16 v10, v27

    .line 540
    .line 541
    :cond_f
    :goto_b
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 542
    .line 543
    .line 544
    const/4 v11, 0x1

    .line 545
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 546
    .line 547
    .line 548
    const v2, -0x71f57a59

    .line 549
    .line 550
    .line 551
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 552
    .line 553
    .line 554
    iget-object v2, v1, Ldb/g;->f:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 555
    .line 556
    if-eqz v2, :cond_10

    .line 557
    .line 558
    sget-object v6, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 559
    .line 560
    if-eq v2, v6, :cond_10

    .line 561
    .line 562
    sget v6, Lcb/B;->f:F

    .line 563
    .line 564
    invoke-static {v4, v6}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 565
    .line 566
    .line 567
    move-result-object v6

    .line 568
    invoke-static {v6, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 569
    .line 570
    .line 571
    shr-int/lit8 v6, v31, 0x9

    .line 572
    .line 573
    and-int/lit8 v6, v6, 0x70

    .line 574
    .line 575
    move-object/from16 v7, p4

    .line 576
    .line 577
    invoke-static {v2, v7, v10, v6}, Lcb/Y0;->a(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;Lz0/n;I)V

    .line 578
    .line 579
    .line 580
    goto :goto_c

    .line 581
    :cond_10
    move-object/from16 v7, p4

    .line 582
    .line 583
    :goto_c
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 584
    .line 585
    .line 586
    const/4 v11, 0x1

    .line 587
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 588
    .line 589
    .line 590
    const v2, -0x71acfae2

    .line 591
    .line 592
    .line 593
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 594
    .line 595
    .line 596
    if-eqz p1, :cond_11

    .line 597
    .line 598
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    check-cast v2, Lbc/a;

    .line 603
    .line 604
    iget-wide v8, v2, Lbc/a;->G:J

    .line 605
    .line 606
    sget v2, Lcb/B;->d:F

    .line 607
    .line 608
    add-float v6, v32, v2

    .line 609
    .line 610
    add-float v12, v6, v0

    .line 611
    .line 612
    const/4 v14, 0x0

    .line 613
    const/4 v15, 0x0

    .line 614
    const/4 v13, 0x0

    .line 615
    const/16 v16, 0xe

    .line 616
    .line 617
    move-object v11, v4

    .line 618
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 619
    .line 620
    .line 621
    move-result-object v6

    .line 622
    const/4 v12, 0x2

    .line 623
    const/4 v7, 0x0

    .line 624
    const/4 v11, 0x6

    .line 625
    invoke-static/range {v6 .. v12}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 626
    .line 627
    .line 628
    :cond_11
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 629
    .line 630
    .line 631
    const/4 v11, 0x1

    .line 632
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 633
    .line 634
    .line 635
    :goto_d
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 636
    .line 637
    .line 638
    move-result-object v7

    .line 639
    if-eqz v7, :cond_12

    .line 640
    .line 641
    new-instance v0, Lcb/X0;

    .line 642
    .line 643
    move/from16 v2, p1

    .line 644
    .line 645
    move-object/from16 v3, p2

    .line 646
    .line 647
    move-object/from16 v4, p3

    .line 648
    .line 649
    move-object/from16 v5, p4

    .line 650
    .line 651
    move/from16 v6, p6

    .line 652
    .line 653
    invoke-direct/range {v0 .. v6}, Lcb/X0;-><init>(Ldb/g;ZLoi/a;Loi/a;Loi/a;I)V

    .line 654
    .line 655
    .line 656
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 657
    .line 658
    :cond_12
    return-void
.end method

.method public static final e(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/c;Loi/a;Loi/l;Loi/p;Loi/l;Loi/q;Loi/p;Loi/a;Lz0/n;I)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/social/viewmodel/c;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ldb/g;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v0, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move-object/from16 v8, p7

    .line 16
    .line 17
    move-object/from16 v9, p8

    .line 18
    .line 19
    const-string v11, "title"

    .line 20
    .line 21
    invoke-static {v1, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v11, "uiState"

    .line 25
    .line 26
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v11, "onBack"

    .line 30
    .line 31
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v11, "onPersonClick"

    .line 35
    .line 36
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v11, "onPersonLongClick"

    .line 40
    .line 41
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v11, "onFollowToggle"

    .line 45
    .line 46
    invoke-static {v0, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v11, "onContentClick"

    .line 50
    .line 51
    invoke-static {v7, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v11, "onContentLongClick"

    .line 55
    .line 56
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v11, "onLoadMore"

    .line 60
    .line 61
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const v11, -0x6b7fb92e

    .line 65
    .line 66
    .line 67
    move-object/from16 v12, p9

    .line 68
    .line 69
    invoke-interface {v12, v11}, Lz0/n;->i(I)Lz0/q;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v12

    .line 77
    if-eqz v12, :cond_0

    .line 78
    .line 79
    const/4 v12, 0x4

    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/4 v12, 0x2

    .line 82
    :goto_0
    or-int v12, p10, v12

    .line 83
    .line 84
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v14

    .line 88
    if-eqz v14, :cond_1

    .line 89
    .line 90
    const/16 v14, 0x20

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    const/16 v14, 0x10

    .line 94
    .line 95
    :goto_1
    or-int/2addr v12, v14

    .line 96
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v14

    .line 100
    if-eqz v14, :cond_2

    .line 101
    .line 102
    const/16 v14, 0x100

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    const/16 v14, 0x80

    .line 106
    .line 107
    :goto_2
    or-int/2addr v12, v14

    .line 108
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    if-eqz v14, :cond_3

    .line 113
    .line 114
    const/16 v14, 0x800

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_3
    const/16 v14, 0x400

    .line 118
    .line 119
    :goto_3
    or-int/2addr v12, v14

    .line 120
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v14

    .line 124
    if-eqz v14, :cond_4

    .line 125
    .line 126
    const/16 v14, 0x4000

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    const/16 v14, 0x2000

    .line 130
    .line 131
    :goto_4
    or-int/2addr v12, v14

    .line 132
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    if-eqz v14, :cond_5

    .line 137
    .line 138
    const/high16 v14, 0x20000

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_5
    const/high16 v14, 0x10000

    .line 142
    .line 143
    :goto_5
    or-int/2addr v12, v14

    .line 144
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    if-eqz v14, :cond_6

    .line 149
    .line 150
    const/high16 v14, 0x100000

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_6
    const/high16 v14, 0x80000

    .line 154
    .line 155
    :goto_6
    or-int/2addr v12, v14

    .line 156
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v14

    .line 160
    if-eqz v14, :cond_7

    .line 161
    .line 162
    const/high16 v14, 0x800000

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_7
    const/high16 v14, 0x400000

    .line 166
    .line 167
    :goto_7
    or-int/2addr v12, v14

    .line 168
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    if-eqz v14, :cond_8

    .line 173
    .line 174
    const/high16 v14, 0x4000000

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_8
    const/high16 v14, 0x2000000

    .line 178
    .line 179
    :goto_8
    or-int/2addr v12, v14

    .line 180
    const v14, 0x2492493

    .line 181
    .line 182
    .line 183
    and-int/2addr v14, v12

    .line 184
    const v10, 0x2492492

    .line 185
    .line 186
    .line 187
    if-ne v14, v10, :cond_a

    .line 188
    .line 189
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    if-nez v10, :cond_9

    .line 194
    .line 195
    goto :goto_9

    .line 196
    :cond_9
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 197
    .line 198
    .line 199
    move-object v0, v2

    .line 200
    move-object v2, v1

    .line 201
    move-object v1, v7

    .line 202
    goto/16 :goto_1b

    .line 203
    .line 204
    :cond_a
    :goto_9
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 205
    .line 206
    const/high16 v14, 0x3f800000    # 1.0f

    .line 207
    .line 208
    invoke-static {v10, v14}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v15

    .line 212
    const v13, 0x7f060031

    .line 213
    .line 214
    .line 215
    invoke-static {v11, v13}, Lu1/a;->a(Lz0/n;I)J

    .line 216
    .line 217
    .line 218
    move-result-wide v4

    .line 219
    sget-object v13, LV0/a0;->a:LV0/a0$a;

    .line 220
    .line 221
    invoke-static {v15, v4, v5, v13}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 226
    .line 227
    const/4 v13, 0x0

    .line 228
    invoke-static {v5, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    iget-wide v14, v11, Lz0/q;->T:J

    .line 233
    .line 234
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 235
    .line 236
    .line 237
    move-result v14

    .line 238
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 239
    .line 240
    .line 241
    move-result-object v15

    .line 242
    invoke-static {v4, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    sget-object v25, Lo1/g;->I:Lo1/g$a;

    .line 247
    .line 248
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 252
    .line 253
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 254
    .line 255
    .line 256
    iget-boolean v0, v11, Lz0/q;->S:Z

    .line 257
    .line 258
    if-eqz v0, :cond_b

    .line 259
    .line 260
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 261
    .line 262
    .line 263
    goto :goto_a

    .line 264
    :cond_b
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 265
    .line 266
    .line 267
    :goto_a
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 268
    .line 269
    invoke-static {v5, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 270
    .line 271
    .line 272
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 273
    .line 274
    invoke-static {v15, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v14

    .line 281
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 282
    .line 283
    invoke-static {v11, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 284
    .line 285
    .line 286
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 287
    .line 288
    invoke-static {v11, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 289
    .line 290
    .line 291
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 292
    .line 293
    invoke-static {v4, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 294
    .line 295
    .line 296
    sget-object v4, LSb/v;->a:LSb/v;

    .line 297
    .line 298
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 299
    .line 300
    .line 301
    const/16 v4, 0x36

    .line 302
    .line 303
    const/4 v3, 0x0

    .line 304
    invoke-static {v3, v11, v4, v3}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    const/16 v3, 0x30

    .line 309
    .line 310
    const/4 v6, 0x0

    .line 311
    move/from16 v26, v12

    .line 312
    .line 313
    const/4 v12, 0x1

    .line 314
    invoke-static {v6, v11, v3, v12}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    invoke-static {v11}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    instance-of v12, v2, Lcom/apple/android/music/social/viewmodel/c$d;

    .line 323
    .line 324
    if-eqz v12, :cond_d

    .line 325
    .line 326
    const v3, -0x45dec18b

    .line 327
    .line 328
    .line 329
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 330
    .line 331
    .line 332
    const/high16 v3, 0x3f800000    # 1.0f

    .line 333
    .line 334
    invoke-static {v10, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 339
    .line 340
    const/4 v10, 0x0

    .line 341
    invoke-static {v4, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    iget-wide v7, v11, Lz0/q;->T:J

    .line 346
    .line 347
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 352
    .line 353
    .line 354
    move-result-object v8

    .line 355
    invoke-static {v3, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 360
    .line 361
    .line 362
    iget-boolean v12, v11, Lz0/q;->S:Z

    .line 363
    .line 364
    if-eqz v12, :cond_c

    .line 365
    .line 366
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 367
    .line 368
    .line 369
    goto :goto_b

    .line 370
    :cond_c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 371
    .line 372
    .line 373
    :goto_b
    invoke-static {v4, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v8, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v7, v11, v15, v11, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 380
    .line 381
    .line 382
    invoke-static {v3, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 383
    .line 384
    .line 385
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 386
    .line 387
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    check-cast v0, Lbc/a;

    .line 392
    .line 393
    iget-wide v13, v0, Lbc/a;->J:J

    .line 394
    .line 395
    const/16 v18, 0x0

    .line 396
    .line 397
    const/16 v19, 0x0

    .line 398
    .line 399
    const/4 v12, 0x0

    .line 400
    const/4 v15, 0x0

    .line 401
    const-wide/16 v16, 0x0

    .line 402
    .line 403
    const/16 v21, 0x0

    .line 404
    .line 405
    const/16 v22, 0x3d

    .line 406
    .line 407
    move v7, v10

    .line 408
    move-object/from16 v20, v11

    .line 409
    .line 410
    const/4 v8, 0x1

    .line 411
    invoke-static/range {v12 .. v22}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 418
    .line 419
    .line 420
    move-object/from16 v1, p6

    .line 421
    .line 422
    move-object/from16 v8, p7

    .line 423
    .line 424
    move-object v0, v2

    .line 425
    move-object/from16 v2, p0

    .line 426
    .line 427
    goto/16 :goto_1a

    .line 428
    .line 429
    :cond_d
    const/4 v7, 0x0

    .line 430
    const/4 v8, 0x1

    .line 431
    instance-of v0, v2, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 432
    .line 433
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 434
    .line 435
    const/4 v5, 0x6

    .line 436
    iget v4, v4, LS/T0;->c:F

    .line 437
    .line 438
    iget v3, v3, LS/T0;->e:F

    .line 439
    .line 440
    if-eqz v0, :cond_17

    .line 441
    .line 442
    const v0, -0x45da39d4

    .line 443
    .line 444
    .line 445
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 446
    .line 447
    .line 448
    const/4 v0, 0x3

    .line 449
    invoke-static {v7, v11, v0}, LU/O;->a(ILz0/n;I)LU/L;

    .line 450
    .line 451
    .line 452
    move-result-object v13

    .line 453
    move-object v0, v2

    .line 454
    check-cast v0, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 455
    .line 456
    iget-object v0, v0, Lcom/apple/android/music/social/viewmodel/c$e;->a:Ljava/util/List;

    .line 457
    .line 458
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 459
    .line 460
    .line 461
    move-result v0

    .line 462
    const v12, 0x5053de80

    .line 463
    .line 464
    .line 465
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v12

    .line 472
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v14

    .line 476
    if-nez v12, :cond_e

    .line 477
    .line 478
    if-ne v14, v1, :cond_f

    .line 479
    .line 480
    :cond_e
    new-instance v14, LN5/T;

    .line 481
    .line 482
    const/4 v12, 0x3

    .line 483
    invoke-direct {v14, v13, v12}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    :cond_f
    check-cast v14, Loi/a;

    .line 490
    .line 491
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 492
    .line 493
    .line 494
    shr-int/lit8 v12, v26, 0x12

    .line 495
    .line 496
    and-int/lit16 v12, v12, 0x380

    .line 497
    .line 498
    invoke-static {v0, v14, v9, v11, v12}, Lcb/Y0;->b(ILoi/a;Loi/a;Lz0/n;I)V

    .line 499
    .line 500
    .line 501
    const/high16 v0, 0x3f800000    # 1.0f

    .line 502
    .line 503
    invoke-static {v10, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    const/4 v10, 0x0

    .line 508
    invoke-static {v0, v6, v10, v5}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 509
    .line 510
    .line 511
    move-result-object v12

    .line 512
    sget v0, Lcb/B;->b:F

    .line 513
    .line 514
    add-float/2addr v3, v0

    .line 515
    const/4 v0, 0x5

    .line 516
    invoke-static {v10, v4, v10, v3, v0}, LS/O0;->b(FFFFI)LS/T0;

    .line 517
    .line 518
    .line 519
    move-result-object v14

    .line 520
    const v0, 0x50542073

    .line 521
    .line 522
    .line 523
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 524
    .line 525
    .line 526
    and-int/lit8 v0, v26, 0xe

    .line 527
    .line 528
    const/4 v3, 0x4

    .line 529
    if-ne v0, v3, :cond_10

    .line 530
    .line 531
    move v0, v8

    .line 532
    goto :goto_c

    .line 533
    :cond_10
    move v0, v7

    .line 534
    :goto_c
    and-int/lit8 v3, v26, 0x70

    .line 535
    .line 536
    const/16 v4, 0x20

    .line 537
    .line 538
    if-ne v3, v4, :cond_11

    .line 539
    .line 540
    move v3, v8

    .line 541
    goto :goto_d

    .line 542
    :cond_11
    move v3, v7

    .line 543
    :goto_d
    or-int/2addr v0, v3

    .line 544
    move/from16 v15, v26

    .line 545
    .line 546
    and-int/lit16 v3, v15, 0x1c00

    .line 547
    .line 548
    const/16 v4, 0x800

    .line 549
    .line 550
    if-ne v3, v4, :cond_12

    .line 551
    .line 552
    move v3, v8

    .line 553
    goto :goto_e

    .line 554
    :cond_12
    move v3, v7

    .line 555
    :goto_e
    or-int/2addr v0, v3

    .line 556
    const v3, 0xe000

    .line 557
    .line 558
    .line 559
    and-int/2addr v3, v15

    .line 560
    const/16 v4, 0x4000

    .line 561
    .line 562
    if-ne v3, v4, :cond_13

    .line 563
    .line 564
    move v3, v8

    .line 565
    goto :goto_f

    .line 566
    :cond_13
    move v3, v7

    .line 567
    :goto_f
    or-int/2addr v0, v3

    .line 568
    const/high16 v3, 0x70000

    .line 569
    .line 570
    and-int/2addr v3, v15

    .line 571
    const/high16 v4, 0x20000

    .line 572
    .line 573
    if-ne v3, v4, :cond_14

    .line 574
    .line 575
    move v3, v8

    .line 576
    goto :goto_10

    .line 577
    :cond_14
    move v3, v7

    .line 578
    :goto_10
    or-int/2addr v0, v3

    .line 579
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    if-nez v0, :cond_16

    .line 584
    .line 585
    if-ne v3, v1, :cond_15

    .line 586
    .line 587
    goto :goto_11

    .line 588
    :cond_15
    move-object/from16 v2, p0

    .line 589
    .line 590
    goto :goto_12

    .line 591
    :cond_16
    :goto_11
    new-instance v0, Lcb/S0;

    .line 592
    .line 593
    move-object/from16 v3, p3

    .line 594
    .line 595
    move-object/from16 v4, p4

    .line 596
    .line 597
    move-object/from16 v5, p5

    .line 598
    .line 599
    move-object v1, v2

    .line 600
    move-object/from16 v2, p0

    .line 601
    .line 602
    invoke-direct/range {v0 .. v5}, Lcb/S0;-><init>(Lcom/apple/android/music/social/viewmodel/c;Ljava/lang/String;Loi/l;Loi/p;Loi/l;)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    move-object v3, v0

    .line 609
    :goto_12
    move-object/from16 v20, v3

    .line 610
    .line 611
    check-cast v20, Loi/l;

    .line 612
    .line 613
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 614
    .line 615
    .line 616
    const/16 v18, 0x0

    .line 617
    .line 618
    const/16 v19, 0x0

    .line 619
    .line 620
    const/4 v15, 0x0

    .line 621
    const/16 v16, 0x0

    .line 622
    .line 623
    const/16 v17, 0x0

    .line 624
    .line 625
    const/16 v22, 0x0

    .line 626
    .line 627
    const/16 v23, 0x1f8

    .line 628
    .line 629
    move-object/from16 v21, v11

    .line 630
    .line 631
    invoke-static/range {v12 .. v23}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 635
    .line 636
    .line 637
    move-object/from16 v0, p1

    .line 638
    .line 639
    move-object/from16 v1, p6

    .line 640
    .line 641
    move-object/from16 v8, p7

    .line 642
    .line 643
    goto/16 :goto_1a

    .line 644
    .line 645
    :cond_17
    move-object v0, v2

    .line 646
    move/from16 v15, v26

    .line 647
    .line 648
    move-object/from16 v2, p0

    .line 649
    .line 650
    instance-of v12, v0, Lcom/apple/android/music/social/viewmodel/c$a;

    .line 651
    .line 652
    if-eqz v12, :cond_20

    .line 653
    .line 654
    const v12, -0x45c4d0c3

    .line 655
    .line 656
    .line 657
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 658
    .line 659
    .line 660
    invoke-static {v11}, LV/c0;->a(Lz0/n;)LV/Z;

    .line 661
    .line 662
    .line 663
    move-result-object v14

    .line 664
    move-object v12, v0

    .line 665
    check-cast v12, Lcom/apple/android/music/social/viewmodel/c$a;

    .line 666
    .line 667
    iget-object v12, v12, Lcom/apple/android/music/social/viewmodel/c$a;->a:Ljava/util/List;

    .line 668
    .line 669
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 670
    .line 671
    .line 672
    move-result v12

    .line 673
    const v13, 0x50548d00

    .line 674
    .line 675
    .line 676
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 677
    .line 678
    .line 679
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    move-result v13

    .line 683
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v8

    .line 687
    if-nez v13, :cond_18

    .line 688
    .line 689
    if-ne v8, v1, :cond_19

    .line 690
    .line 691
    :cond_18
    new-instance v8, LSb/w1;

    .line 692
    .line 693
    const/4 v13, 0x2

    .line 694
    invoke-direct {v8, v14, v13}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 698
    .line 699
    .line 700
    :cond_19
    check-cast v8, Loi/a;

    .line 701
    .line 702
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 703
    .line 704
    .line 705
    shr-int/lit8 v13, v15, 0x12

    .line 706
    .line 707
    and-int/lit16 v13, v13, 0x380

    .line 708
    .line 709
    invoke-static {v12, v8, v9, v11, v13}, Lcb/Y0;->b(ILoi/a;Loi/a;Lz0/n;I)V

    .line 710
    .line 711
    .line 712
    new-instance v12, LV/b$a;

    .line 713
    .line 714
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 715
    .line 716
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v8

    .line 720
    check-cast v8, Landroid/content/res/Resources;

    .line 721
    .line 722
    const v13, 0x7f0b001f

    .line 723
    .line 724
    .line 725
    invoke-virtual {v8, v13}, Landroid/content/res/Resources;->getInteger(I)I

    .line 726
    .line 727
    .line 728
    move-result v8

    .line 729
    invoke-direct {v12, v8}, LV/b$a;-><init>(I)V

    .line 730
    .line 731
    .line 732
    const/high16 v8, 0x3f800000    # 1.0f

    .line 733
    .line 734
    invoke-static {v10, v8}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 735
    .line 736
    .line 737
    move-result-object v8

    .line 738
    const/4 v10, 0x0

    .line 739
    invoke-static {v8, v6, v10, v5}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 740
    .line 741
    .line 742
    move-result-object v13

    .line 743
    sget v5, Lcb/B;->g:F

    .line 744
    .line 745
    add-float/2addr v3, v5

    .line 746
    move/from16 v26, v15

    .line 747
    .line 748
    new-instance v15, LS/T0;

    .line 749
    .line 750
    invoke-direct {v15, v5, v4, v5, v3}, LS/T0;-><init>(FFFF)V

    .line 751
    .line 752
    .line 753
    sget-object v3, LS/e;->a:LS/e$k;

    .line 754
    .line 755
    sget v3, Lcb/B;->h:F

    .line 756
    .line 757
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 758
    .line 759
    .line 760
    move-result-object v17

    .line 761
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 762
    .line 763
    .line 764
    move-result-object v16

    .line 765
    const v3, 0x505507a1

    .line 766
    .line 767
    .line 768
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 769
    .line 770
    .line 771
    and-int/lit8 v3, v26, 0xe

    .line 772
    .line 773
    const/4 v4, 0x4

    .line 774
    if-ne v3, v4, :cond_1a

    .line 775
    .line 776
    const/4 v3, 0x1

    .line 777
    goto :goto_13

    .line 778
    :cond_1a
    move v3, v7

    .line 779
    :goto_13
    and-int/lit8 v4, v26, 0x70

    .line 780
    .line 781
    const/16 v5, 0x20

    .line 782
    .line 783
    if-ne v4, v5, :cond_1b

    .line 784
    .line 785
    const/4 v4, 0x1

    .line 786
    goto :goto_14

    .line 787
    :cond_1b
    move v4, v7

    .line 788
    :goto_14
    or-int/2addr v3, v4

    .line 789
    const/high16 v4, 0x380000

    .line 790
    .line 791
    and-int v4, v26, v4

    .line 792
    .line 793
    const/high16 v5, 0x100000

    .line 794
    .line 795
    if-ne v4, v5, :cond_1c

    .line 796
    .line 797
    const/4 v4, 0x1

    .line 798
    goto :goto_15

    .line 799
    :cond_1c
    move v4, v7

    .line 800
    :goto_15
    or-int/2addr v3, v4

    .line 801
    const/high16 v4, 0x1c00000

    .line 802
    .line 803
    and-int v4, v26, v4

    .line 804
    .line 805
    const/high16 v5, 0x800000

    .line 806
    .line 807
    if-ne v4, v5, :cond_1d

    .line 808
    .line 809
    const/4 v4, 0x1

    .line 810
    goto :goto_16

    .line 811
    :cond_1d
    move v4, v7

    .line 812
    :goto_16
    or-int/2addr v3, v4

    .line 813
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v4

    .line 817
    if-nez v3, :cond_1f

    .line 818
    .line 819
    if-ne v4, v1, :cond_1e

    .line 820
    .line 821
    goto :goto_17

    .line 822
    :cond_1e
    move-object/from16 v1, p6

    .line 823
    .line 824
    move-object/from16 v8, p7

    .line 825
    .line 826
    goto :goto_18

    .line 827
    :cond_1f
    :goto_17
    new-instance v4, Lcb/T0;

    .line 828
    .line 829
    move-object/from16 v1, p6

    .line 830
    .line 831
    move-object/from16 v8, p7

    .line 832
    .line 833
    invoke-direct {v4, v0, v2, v1, v8}, Lcb/T0;-><init>(Lcom/apple/android/music/social/viewmodel/c;Ljava/lang/String;Loi/q;Loi/p;)V

    .line 834
    .line 835
    .line 836
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 837
    .line 838
    .line 839
    :goto_18
    move-object/from16 v21, v4

    .line 840
    .line 841
    check-cast v21, Loi/l;

    .line 842
    .line 843
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 844
    .line 845
    .line 846
    const/16 v20, 0x0

    .line 847
    .line 848
    const/high16 v23, 0x1b0000

    .line 849
    .line 850
    const/16 v18, 0x0

    .line 851
    .line 852
    const/16 v19, 0x0

    .line 853
    .line 854
    const/16 v24, 0x390

    .line 855
    .line 856
    move-object/from16 v22, v11

    .line 857
    .line 858
    invoke-static/range {v12 .. v24}, LV/h;->a(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 859
    .line 860
    .line 861
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 862
    .line 863
    .line 864
    goto :goto_1a

    .line 865
    :cond_20
    move-object/from16 v1, p6

    .line 866
    .line 867
    move-object/from16 v8, p7

    .line 868
    .line 869
    instance-of v3, v0, Lcom/apple/android/music/social/viewmodel/c$b;

    .line 870
    .line 871
    if-nez v3, :cond_22

    .line 872
    .line 873
    instance-of v3, v0, Lcom/apple/android/music/social/viewmodel/c$c;

    .line 874
    .line 875
    if-eqz v3, :cond_21

    .line 876
    .line 877
    goto :goto_19

    .line 878
    :cond_21
    const v0, 0x5053ade0

    .line 879
    .line 880
    .line 881
    invoke-static {v0, v11, v7}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 882
    .line 883
    .line 884
    move-result-object v0

    .line 885
    throw v0

    .line 886
    :cond_22
    :goto_19
    const v3, -0x45a623b6

    .line 887
    .line 888
    .line 889
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 890
    .line 891
    .line 892
    const/high16 v3, 0x3f800000    # 1.0f

    .line 893
    .line 894
    invoke-static {v10, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 895
    .line 896
    .line 897
    move-result-object v3

    .line 898
    invoke-static {v3, v11, v5}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 899
    .line 900
    .line 901
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 902
    .line 903
    .line 904
    :goto_1a
    sget-object v3, LRb/n;->b:Lz0/E1;

    .line 905
    .line 906
    invoke-virtual {v3, v6}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 907
    .line 908
    .line 909
    move-result-object v3

    .line 910
    new-instance v4, Lcb/Y0$h;

    .line 911
    .line 912
    move-object/from16 v6, p2

    .line 913
    .line 914
    invoke-direct {v4, v6}, Lcb/Y0$h;-><init>(Loi/a;)V

    .line 915
    .line 916
    .line 917
    const v5, 0x5a454f4c

    .line 918
    .line 919
    .line 920
    const/4 v7, 0x1

    .line 921
    invoke-static {v5, v7, v4, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 922
    .line 923
    .line 924
    move-result-object v4

    .line 925
    const/16 v5, 0x38

    .line 926
    .line 927
    invoke-static {v3, v4, v11, v5}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 928
    .line 929
    .line 930
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 931
    .line 932
    .line 933
    :goto_1b
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 934
    .line 935
    .line 936
    move-result-object v11

    .line 937
    if-eqz v11, :cond_23

    .line 938
    .line 939
    new-instance v0, Lcb/U0;

    .line 940
    .line 941
    move-object/from16 v4, p3

    .line 942
    .line 943
    move-object/from16 v5, p4

    .line 944
    .line 945
    move/from16 v10, p10

    .line 946
    .line 947
    move-object v7, v1

    .line 948
    move-object v1, v2

    .line 949
    move-object v3, v6

    .line 950
    move-object/from16 v2, p1

    .line 951
    .line 952
    move-object/from16 v6, p5

    .line 953
    .line 954
    invoke-direct/range {v0 .. v10}, Lcb/U0;-><init>(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/c;Loi/a;Loi/l;Loi/p;Loi/l;Loi/q;Loi/p;Loi/a;I)V

    .line 955
    .line 956
    .line 957
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 958
    .line 959
    :cond_23
    return-void
.end method
