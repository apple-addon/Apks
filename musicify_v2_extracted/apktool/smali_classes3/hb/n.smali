.class public final Lhb/n;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;Lz0/n;I)V
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    move/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "onLyricsClicked"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x552b06ac

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p1

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x4

    .line 24
    const/4 v4, 0x2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    move v2, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v2, v4

    .line 30
    :goto_0
    or-int/2addr v2, v1

    .line 31
    and-int/lit8 v5, v2, 0x3

    .line 32
    .line 33
    if-ne v5, v4, :cond_2

    .line 34
    .line 35
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-nez v5, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_5

    .line 46
    .line 47
    :cond_2
    :goto_1
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 48
    .line 49
    const/high16 v12, 0x3f800000    # 1.0f

    .line 50
    .line 51
    invoke-static {v11, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    sget v6, Lhb/m;->a:F

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static {v5, v6, v7, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 63
    .line 64
    invoke-virtual {v8, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Lbc/f;

    .line 69
    .line 70
    iget-object v6, v6, Lbc/f;->k:La0/g;

    .line 71
    .line 72
    invoke-static {v5, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 77
    .line 78
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    check-cast v6, Lbc/a;

    .line 83
    .line 84
    iget-wide v9, v6, Lbc/a;->r:J

    .line 85
    .line 86
    sget-object v6, LV0/a0;->a:LV0/a0$a;

    .line 87
    .line 88
    invoke-static {v5, v9, v10, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v14

    .line 92
    const v5, 0x64b68e0

    .line 93
    .line 94
    .line 95
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 96
    .line 97
    .line 98
    and-int/lit8 v2, v2, 0xe

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    const/4 v6, 0x1

    .line 102
    if-ne v2, v3, :cond_3

    .line 103
    .line 104
    move v2, v6

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    move v2, v5

    .line 107
    :goto_2
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-nez v2, :cond_4

    .line 112
    .line 113
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 114
    .line 115
    if-ne v3, v2, :cond_5

    .line 116
    .line 117
    :cond_4
    new-instance v3, LF7/g;

    .line 118
    .line 119
    const/16 v2, 0x8

    .line 120
    .line 121
    invoke-direct {v3, v0, v2}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    move-object/from16 v18, v3

    .line 128
    .line 129
    check-cast v18, Loi/a;

    .line 130
    .line 131
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 132
    .line 133
    .line 134
    const/16 v16, 0x0

    .line 135
    .line 136
    const/16 v17, 0x0

    .line 137
    .line 138
    const/4 v15, 0x0

    .line 139
    const/16 v19, 0xf

    .line 140
    .line 141
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    sget v3, Lhb/m;->b:F

    .line 146
    .line 147
    invoke-static {v2, v3, v7, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 152
    .line 153
    sget-object v4, LS/e;->a:LS/e$k;

    .line 154
    .line 155
    const/16 v5, 0x30

    .line 156
    .line 157
    invoke-static {v4, v3, v8, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    iget-wide v4, v8, Lz0/q;->T:J

    .line 162
    .line 163
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    invoke-static {v2, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 176
    .line 177
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 181
    .line 182
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 183
    .line 184
    .line 185
    iget-boolean v9, v8, Lz0/q;->S:Z

    .line 186
    .line 187
    if-eqz v9, :cond_6

    .line 188
    .line 189
    invoke-virtual {v8, v7}, Lz0/q;->H(Loi/a;)V

    .line 190
    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_6
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 194
    .line 195
    .line 196
    :goto_3
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 197
    .line 198
    invoke-static {v3, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 199
    .line 200
    .line 201
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 202
    .line 203
    invoke-static {v5, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 211
    .line 212
    invoke-static {v8, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 213
    .line 214
    .line 215
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 216
    .line 217
    invoke-static {v8, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 218
    .line 219
    .line 220
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 221
    .line 222
    invoke-static {v2, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    const v2, 0x7f080840

    .line 226
    .line 227
    .line 228
    const/4 v3, 0x6

    .line 229
    invoke-static {v2, v8, v3}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    move v2, v6

    .line 234
    sget-wide v6, LV0/y;->i:J

    .line 235
    .line 236
    const/4 v4, 0x0

    .line 237
    const/4 v5, 0x0

    .line 238
    const/16 v9, 0xc38

    .line 239
    .line 240
    const/4 v10, 0x4

    .line 241
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 242
    .line 243
    .line 244
    sget v3, Lhb/m;->c:F

    .line 245
    .line 246
    invoke-static {v11, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-static {v3, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 251
    .line 252
    .line 253
    const v3, 0x7f140bde

    .line 254
    .line 255
    .line 256
    invoke-static {v8, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 261
    .line 262
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    check-cast v4, Lbc/g;

    .line 267
    .line 268
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 269
    .line 270
    invoke-virtual {v4, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 271
    .line 272
    .line 273
    move-result-object v23

    .line 274
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    check-cast v4, Lbc/a;

    .line 279
    .line 280
    iget-wide v5, v4, Lbc/a;->z:J

    .line 281
    .line 282
    const/16 v22, 0x0

    .line 283
    .line 284
    const/16 v25, 0x0

    .line 285
    .line 286
    const/4 v4, 0x0

    .line 287
    move-object/from16 v24, v8

    .line 288
    .line 289
    const-wide/16 v7, 0x0

    .line 290
    .line 291
    const/4 v9, 0x0

    .line 292
    const/4 v10, 0x0

    .line 293
    const/4 v11, 0x0

    .line 294
    move v14, v12

    .line 295
    move-object v15, v13

    .line 296
    const-wide/16 v12, 0x0

    .line 297
    .line 298
    move/from16 v16, v14

    .line 299
    .line 300
    const/4 v14, 0x0

    .line 301
    move-object/from16 v17, v15

    .line 302
    .line 303
    const/4 v15, 0x0

    .line 304
    move/from16 v18, v16

    .line 305
    .line 306
    move-object/from16 v19, v17

    .line 307
    .line 308
    const-wide/16 v16, 0x0

    .line 309
    .line 310
    move/from16 v20, v18

    .line 311
    .line 312
    const/16 v18, 0x0

    .line 313
    .line 314
    move-object/from16 v21, v19

    .line 315
    .line 316
    const/16 v19, 0x0

    .line 317
    .line 318
    move/from16 v26, v20

    .line 319
    .line 320
    const/16 v20, 0x0

    .line 321
    .line 322
    move-object/from16 v27, v21

    .line 323
    .line 324
    const/16 v21, 0x0

    .line 325
    .line 326
    move/from16 v28, v26

    .line 327
    .line 328
    const/16 v26, 0x0

    .line 329
    .line 330
    move-object/from16 v29, v27

    .line 331
    .line 332
    const v27, 0x1fffa

    .line 333
    .line 334
    .line 335
    move/from16 v2, v28

    .line 336
    .line 337
    move-object/from16 v30, v29

    .line 338
    .line 339
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 340
    .line 341
    .line 342
    move-object/from16 v8, v24

    .line 343
    .line 344
    float-to-double v3, v2

    .line 345
    const-wide/16 v5, 0x0

    .line 346
    .line 347
    cmpl-double v3, v3, v5

    .line 348
    .line 349
    if-lez v3, :cond_7

    .line 350
    .line 351
    goto :goto_4

    .line 352
    :cond_7
    const-string v3, "invalid weight; must be greater than zero"

    .line 353
    .line 354
    invoke-static {v3}, LT/a;->a(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    :goto_4
    new-instance v3, LS/x0;

    .line 358
    .line 359
    const/4 v4, 0x1

    .line 360
    invoke-direct {v3, v2, v4}, LS/x0;-><init>(FZ)V

    .line 361
    .line 362
    .line 363
    invoke-static {v3, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 364
    .line 365
    .line 366
    const v2, 0x7f0804f2

    .line 367
    .line 368
    .line 369
    const/16 v3, 0x36

    .line 370
    .line 371
    invoke-static {v2, v8, v3}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    move-object/from16 v15, v30

    .line 376
    .line 377
    invoke-virtual {v8, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    check-cast v2, Lbc/a;

    .line 382
    .line 383
    iget-wide v6, v2, Lbc/a;->C:J

    .line 384
    .line 385
    const/4 v4, 0x0

    .line 386
    const/4 v5, 0x0

    .line 387
    const/16 v9, 0x30

    .line 388
    .line 389
    const/4 v10, 0x4

    .line 390
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 391
    .line 392
    .line 393
    const/4 v2, 0x1

    .line 394
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 395
    .line 396
    .line 397
    :goto_5
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    if-eqz v2, :cond_8

    .line 402
    .line 403
    new-instance v3, Lcom/apple/android/music/social/fragments/o;

    .line 404
    .line 405
    invoke-direct {v3, v1, v0}, Lcom/apple/android/music/social/fragments/o;-><init>(ILoi/a;)V

    .line 406
    .line 407
    .line 408
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 409
    .line 410
    :cond_8
    return-void
.end method
