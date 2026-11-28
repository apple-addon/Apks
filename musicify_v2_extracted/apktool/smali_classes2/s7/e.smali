.class public final Ls7/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ls7/a;Ljava/util/List;Loi/a;LH0/h;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    const v0, 0x2d28bb2f

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p5

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const/16 v1, 0x20

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v1, 0x10

    .line 26
    .line 27
    :goto_0
    or-int v1, p6, v1

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    const/16 v5, 0x100

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v5, 0x80

    .line 39
    .line 40
    :goto_1
    or-int/2addr v1, v5

    .line 41
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    const/16 v5, 0x800

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x400

    .line 51
    .line 52
    :goto_2
    or-int/2addr v1, v5

    .line 53
    const v5, 0x36000

    .line 54
    .line 55
    .line 56
    or-int/2addr v1, v5

    .line 57
    const v5, 0x92493

    .line 58
    .line 59
    .line 60
    and-int/2addr v1, v5

    .line 61
    const v5, 0x92492

    .line 62
    .line 63
    .line 64
    if-ne v1, v5, :cond_4

    .line 65
    .line 66
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 74
    .line 75
    .line 76
    move-object/from16 v5, p4

    .line 77
    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_4
    :goto_3
    const v1, -0x214da5

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 84
    .line 85
    .line 86
    sget-object v1, Ls7/a;->Stacked:Ls7/a;

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v6, 0x1

    .line 90
    if-ne v2, v1, :cond_5

    .line 91
    .line 92
    sget-object v1, LSb/v;->a:LSb/v;

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    const/16 v1, 0x36

    .line 98
    .line 99
    invoke-static {v6, v0, v1, v5}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iget v1, v1, LS/T0;->c:F

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_5
    sget-object v1, Ls7/a;->Overlay:Ls7/a;

    .line 107
    .line 108
    if-ne v2, v1, :cond_b

    .line 109
    .line 110
    int-to-float v1, v5

    .line 111
    :goto_4
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 112
    .line 113
    .line 114
    invoke-static {v0}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    const/high16 v8, 0x3f800000    # 1.0f

    .line 119
    .line 120
    move-object/from16 v9, p0

    .line 121
    .line 122
    invoke-static {v9, v8}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    sget-object v11, LO0/c$a;->a:LO0/e;

    .line 127
    .line 128
    invoke-static {v11, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    iget-wide v13, v0, Lz0/q;->T:J

    .line 133
    .line 134
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 139
    .line 140
    .line 141
    move-result-object v14

    .line 142
    invoke-static {v10, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 147
    .line 148
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 152
    .line 153
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 154
    .line 155
    .line 156
    iget-boolean v6, v0, Lz0/q;->S:Z

    .line 157
    .line 158
    if-eqz v6, :cond_6

    .line 159
    .line 160
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 161
    .line 162
    .line 163
    goto :goto_5

    .line 164
    :cond_6
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 165
    .line 166
    .line 167
    :goto_5
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 168
    .line 169
    invoke-static {v12, v6, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    sget-object v12, Lo1/g$a;->e:Lo1/g$a$e;

    .line 173
    .line 174
    invoke-static {v14, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 175
    .line 176
    .line 177
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v13

    .line 181
    sget-object v14, Lo1/g$a;->g:Lo1/g$a$b;

    .line 182
    .line 183
    invoke-static {v0, v13, v14}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 184
    .line 185
    .line 186
    sget-object v13, Lo1/g$a;->h:Lo1/g$a$a;

    .line 187
    .line 188
    invoke-static {v0, v13}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 189
    .line 190
    .line 191
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 192
    .line 193
    invoke-static {v10, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 194
    .line 195
    .line 196
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 197
    .line 198
    invoke-static {v10, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v16

    .line 202
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    const/4 v2, 0x0

    .line 207
    invoke-static {v11, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    move/from16 v16, v1

    .line 212
    .line 213
    iget-wide v1, v0, Lz0/q;->T:J

    .line 214
    .line 215
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-static {v8, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 228
    .line 229
    .line 230
    move-object/from16 v17, v11

    .line 231
    .line 232
    iget-boolean v11, v0, Lz0/q;->S:Z

    .line 233
    .line 234
    if-eqz v11, :cond_7

    .line 235
    .line 236
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 237
    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_7
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 241
    .line 242
    .line 243
    :goto_6
    invoke-static {v9, v6, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v2, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 247
    .line 248
    .line 249
    invoke-static {v1, v0, v14, v0, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 250
    .line 251
    .line 252
    invoke-static {v8, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 253
    .line 254
    .line 255
    sget-object v1, LRb/n;->b:Lz0/E1;

    .line 256
    .line 257
    invoke-virtual {v1, v7}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    new-instance v2, Ls7/d;

    .line 262
    .line 263
    invoke-direct {v2, v3, v4}, Ls7/d;-><init>(Ljava/util/List;Loi/a;)V

    .line 264
    .line 265
    .line 266
    const v8, 0x63953263

    .line 267
    .line 268
    .line 269
    const/4 v9, 0x1

    .line 270
    invoke-static {v8, v9, v2, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    const/16 v8, 0x38

    .line 275
    .line 276
    invoke-static {v1, v2, v0, v8}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 280
    .line 281
    .line 282
    sget-object v1, LRb/n;->l:Lz0/E1;

    .line 283
    .line 284
    invoke-virtual {v0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    check-cast v1, LRb/b;

    .line 289
    .line 290
    const/high16 v2, 0x3f800000    # 1.0f

    .line 291
    .line 292
    invoke-static {v10, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    const/4 v8, 0x6

    .line 297
    const/4 v9, 0x0

    .line 298
    invoke-static {v2, v7, v9, v8}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    if-eqz v1, :cond_8

    .line 303
    .line 304
    sget-object v7, LV0/a0;->a:LV0/a0$a;

    .line 305
    .line 306
    iget-wide v8, v1, LRb/b;->b:J

    .line 307
    .line 308
    invoke-static {v2, v8, v9, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    :cond_8
    move-object/from16 v7, v17

    .line 313
    .line 314
    const/4 v1, 0x0

    .line 315
    invoke-static {v7, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    iget-wide v7, v0, Lz0/q;->T:J

    .line 320
    .line 321
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    invoke-static {v2, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 334
    .line 335
    .line 336
    iget-boolean v9, v0, Lz0/q;->S:Z

    .line 337
    .line 338
    if-eqz v9, :cond_9

    .line 339
    .line 340
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 341
    .line 342
    .line 343
    goto :goto_7

    .line 344
    :cond_9
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 345
    .line 346
    .line 347
    :goto_7
    invoke-static {v1, v6, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v8, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v7, v0, v14, v0, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 354
    .line 355
    .line 356
    invoke-static {v2, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 357
    .line 358
    .line 359
    new-instance v1, LO1/f;

    .line 360
    .line 361
    move/from16 v2, v16

    .line 362
    .line 363
    invoke-direct {v1, v2}, LO1/f;-><init>(F)V

    .line 364
    .line 365
    .line 366
    const/16 v2, 0x30

    .line 367
    .line 368
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    move-object/from16 v5, p4

    .line 373
    .line 374
    invoke-virtual {v5, v1, v0, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    const/4 v9, 0x1

    .line 378
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 382
    .line 383
    .line 384
    :goto_8
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 385
    .line 386
    .line 387
    move-result-object v7

    .line 388
    if-eqz v7, :cond_a

    .line 389
    .line 390
    new-instance v0, Ls7/c;

    .line 391
    .line 392
    move-object/from16 v1, p0

    .line 393
    .line 394
    move-object/from16 v2, p1

    .line 395
    .line 396
    move/from16 v6, p6

    .line 397
    .line 398
    invoke-direct/range {v0 .. v6}, Ls7/c;-><init>(LO0/i;Ls7/a;Ljava/util/List;Loi/a;LH0/h;I)V

    .line 399
    .line 400
    .line 401
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 402
    .line 403
    :cond_a
    return-void

    .line 404
    :cond_b
    new-instance v0, Lai/n;

    .line 405
    .line 406
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 407
    .line 408
    .line 409
    throw v0
.end method
