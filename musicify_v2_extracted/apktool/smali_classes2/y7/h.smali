.class public final Ly7/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;LD7/n;LD7/u;LSb/z5;ZZLz0/n;I)V
    .locals 17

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
    move/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p5

    .line 10
    .line 11
    const v0, -0x5f29a795

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p6

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v14

    .line 20
    or-int/lit8 v0, p7, 0x6

    .line 21
    .line 22
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/16 v1, 0x10

    .line 32
    .line 33
    :goto_0
    or-int/2addr v0, v1

    .line 34
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const/16 v1, 0x100

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v1, 0x80

    .line 44
    .line 45
    :goto_1
    or-int/2addr v0, v1

    .line 46
    invoke-virtual {v14, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const/16 v1, 0x800

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v1, 0x400

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v1

    .line 58
    invoke-virtual {v14, v5}, Lz0/q;->c(Z)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    const/16 v1, 0x4000

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v1, 0x2000

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v1

    .line 70
    invoke-virtual {v14, v6}, Lz0/q;->c(Z)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    const/high16 v1, 0x20000

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    const/high16 v1, 0x10000

    .line 80
    .line 81
    :goto_4
    or-int/2addr v0, v1

    .line 82
    const v1, 0x12493

    .line 83
    .line 84
    .line 85
    and-int/2addr v0, v1

    .line 86
    const v1, 0x12492

    .line 87
    .line 88
    .line 89
    if-ne v0, v1, :cond_6

    .line 90
    .line 91
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_5

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_5
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 99
    .line 100
    .line 101
    move-object/from16 v1, p0

    .line 102
    .line 103
    goto/16 :goto_a

    .line 104
    .line 105
    :cond_6
    :goto_5
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 106
    .line 107
    instance-of v0, v3, LD7/u$a;

    .line 108
    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    move-object v0, v3

    .line 112
    check-cast v0, LD7/u$a;

    .line 113
    .line 114
    iget-boolean v0, v0, LD7/u$a;->d:Z

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_7
    sget-object v0, LD7/u$b;->a:LD7/u$b;

    .line 118
    .line 119
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_c

    .line 124
    .line 125
    const/4 v0, 0x0

    .line 126
    :goto_6
    sget v8, Ly7/G;->m:F

    .line 127
    .line 128
    invoke-static {v8, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->h(FLz0/n;)F

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 133
    .line 134
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    check-cast v8, Lbc/l;

    .line 139
    .line 140
    iget v8, v8, Lbc/l;->b:F

    .line 141
    .line 142
    const/4 v10, 0x0

    .line 143
    const/4 v11, 0x0

    .line 144
    const/4 v9, 0x0

    .line 145
    const/16 v12, 0xe

    .line 146
    .line 147
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    const-string v9, "<this>"

    .line 152
    .line 153
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    new-instance v9, Lcom/apple/android/music/utils/d0;

    .line 157
    .line 158
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-static {v8, v9}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object v8

    .line 165
    sget-object v9, LO0/c$a;->k:LO0/e$b;

    .line 166
    .line 167
    sget-object v10, LS/e;->a:LS/e$k;

    .line 168
    .line 169
    const/16 v11, 0x30

    .line 170
    .line 171
    invoke-static {v10, v9, v14, v11}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    iget-wide v10, v14, Lz0/q;->T:J

    .line 176
    .line 177
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    invoke-static {v8, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 190
    .line 191
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 195
    .line 196
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 197
    .line 198
    .line 199
    iget-boolean v15, v14, Lz0/q;->S:Z

    .line 200
    .line 201
    if-eqz v15, :cond_8

    .line 202
    .line 203
    invoke-virtual {v14, v12}, Lz0/q;->H(Loi/a;)V

    .line 204
    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_8
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 208
    .line 209
    .line 210
    :goto_7
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 211
    .line 212
    invoke-static {v9, v15, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 213
    .line 214
    .line 215
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 216
    .line 217
    invoke-static {v11, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 225
    .line 226
    invoke-static {v14, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 227
    .line 228
    .line 229
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 230
    .line 231
    invoke-static {v14, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 232
    .line 233
    .line 234
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 235
    .line 236
    invoke-static {v8, v1, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 237
    .line 238
    .line 239
    invoke-static {v7, v13}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    sget-object v13, LO0/c$a;->d:LO0/e;

    .line 244
    .line 245
    const/4 v3, 0x0

    .line 246
    invoke-static {v13, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    move-object v3, v7

    .line 251
    iget-wide v6, v14, Lz0/q;->T:J

    .line 252
    .line 253
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    invoke-static {v8, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 266
    .line 267
    .line 268
    move-object/from16 p6, v3

    .line 269
    .line 270
    iget-boolean v3, v14, Lz0/q;->S:Z

    .line 271
    .line 272
    if-eqz v3, :cond_9

    .line 273
    .line 274
    invoke-virtual {v14, v12}, Lz0/q;->H(Loi/a;)V

    .line 275
    .line 276
    .line 277
    goto :goto_8

    .line 278
    :cond_9
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 279
    .line 280
    .line 281
    :goto_8
    invoke-static {v13, v15, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v7, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 285
    .line 286
    .line 287
    invoke-static {v6, v14, v11, v14, v10}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 288
    .line 289
    .line 290
    invoke-static {v8, v1, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 291
    .line 292
    .line 293
    if-eqz p5, :cond_a

    .line 294
    .line 295
    const v0, -0x6a744597

    .line 296
    .line 297
    .line 298
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 299
    .line 300
    .line 301
    iget-object v0, v4, LSb/z5;->e:Lbc/s;

    .line 302
    .line 303
    invoke-virtual {v0, v5}, Lbc/s;->a(Z)J

    .line 304
    .line 305
    .line 306
    move-result-wide v0

    .line 307
    const/4 v3, 0x0

    .line 308
    invoke-static {v0, v1, v14, v3}, LSb/M0;->a(JLz0/n;I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 312
    .line 313
    .line 314
    move-object/from16 v3, p6

    .line 315
    .line 316
    goto :goto_9

    .line 317
    :cond_a
    const v1, -0x6a72b180

    .line 318
    .line 319
    .line 320
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 321
    .line 322
    .line 323
    iget-boolean v1, v2, LD7/n;->i:Z

    .line 324
    .line 325
    invoke-static {v1, v0}, LSb/z3;->d(ZZ)LSb/A3;

    .line 326
    .line 327
    .line 328
    move-result-object v9

    .line 329
    iget-object v0, v4, LSb/z5;->f:Lbc/s;

    .line 330
    .line 331
    invoke-virtual {v0, v5}, Lbc/s;->a(Z)J

    .line 332
    .line 333
    .line 334
    move-result-wide v10

    .line 335
    iget-object v0, v4, LSb/z5;->f:Lbc/s;

    .line 336
    .line 337
    invoke-virtual {v0, v5}, Lbc/s;->a(Z)J

    .line 338
    .line 339
    .line 340
    move-result-wide v12

    .line 341
    const/4 v7, 0x0

    .line 342
    const/4 v8, 0x0

    .line 343
    const/4 v15, 0x0

    .line 344
    const/16 v16, 0x3

    .line 345
    .line 346
    move-object/from16 v3, p6

    .line 347
    .line 348
    invoke-static/range {v7 .. v16}, LSb/z3;->c(LO0/i;LO0/i;LSb/A3;JJLz0/n;II)V

    .line 349
    .line 350
    .line 351
    const/4 v0, 0x0

    .line 352
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 353
    .line 354
    .line 355
    :goto_9
    const/4 v0, 0x1

    .line 356
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    move-object v1, v3

    .line 363
    :goto_a
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    if-eqz v8, :cond_b

    .line 368
    .line 369
    new-instance v0, Ly7/d;

    .line 370
    .line 371
    move-object/from16 v3, p2

    .line 372
    .line 373
    move/from16 v6, p5

    .line 374
    .line 375
    move/from16 v7, p7

    .line 376
    .line 377
    invoke-direct/range {v0 .. v7}, Ly7/d;-><init>(LO0/i$a;LD7/n;LD7/u;LSb/z5;ZZI)V

    .line 378
    .line 379
    .line 380
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 381
    .line 382
    :cond_b
    return-void

    .line 383
    :cond_c
    new-instance v0, Lai/n;

    .line 384
    .line 385
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 386
    .line 387
    .line 388
    throw v0
.end method

.method public static final b(LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move-object/from16 v11, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v6, p5

    .line 10
    .line 11
    move-object/from16 v0, p6

    .line 12
    .line 13
    move-object/from16 v1, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    const-string v3, "state"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v3, "item"

    .line 23
    .line 24
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v3, "colors"

    .line 28
    .line 29
    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v3, "layoutSpec"

    .line 33
    .line 34
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v3, "divider"

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v3, "onEvent"

    .line 43
    .line 44
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const v3, 0x220b578b

    .line 48
    .line 49
    .line 50
    move-object/from16 v4, p9

    .line 51
    .line 52
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 53
    .line 54
    .line 55
    move-result-object v15

    .line 56
    move-object/from16 v9, p0

    .line 57
    .line 58
    invoke-virtual {v15, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    const/4 v3, 0x4

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 v3, 0x2

    .line 67
    :goto_0
    or-int v3, p10, v3

    .line 68
    .line 69
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_1

    .line 74
    .line 75
    const/16 v4, 0x20

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const/16 v4, 0x10

    .line 79
    .line 80
    :goto_1
    or-int/2addr v3, v4

    .line 81
    invoke-virtual {v15, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    const/16 v4, 0x100

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    const/16 v4, 0x80

    .line 91
    .line 92
    :goto_2
    or-int/2addr v3, v4

    .line 93
    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    const/16 v4, 0x800

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_3
    const/16 v4, 0x400

    .line 103
    .line 104
    :goto_3
    or-int/2addr v3, v4

    .line 105
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_4

    .line 110
    .line 111
    const/16 v4, 0x4000

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    const/16 v4, 0x2000

    .line 115
    .line 116
    :goto_4
    or-int/2addr v3, v4

    .line 117
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_5

    .line 122
    .line 123
    const/high16 v4, 0x20000

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_5
    const/high16 v4, 0x10000

    .line 127
    .line 128
    :goto_5
    or-int/2addr v3, v4

    .line 129
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_6

    .line 134
    .line 135
    const/high16 v4, 0x100000

    .line 136
    .line 137
    goto :goto_6

    .line 138
    :cond_6
    const/high16 v4, 0x80000

    .line 139
    .line 140
    :goto_6
    or-int/2addr v3, v4

    .line 141
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-eqz v4, :cond_7

    .line 146
    .line 147
    const/high16 v4, 0x800000

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_7
    const/high16 v4, 0x400000

    .line 151
    .line 152
    :goto_7
    or-int/2addr v3, v4

    .line 153
    invoke-virtual {v15, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_8

    .line 158
    .line 159
    const/high16 v4, 0x4000000

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_8
    const/high16 v4, 0x2000000

    .line 163
    .line 164
    :goto_8
    or-int/2addr v3, v4

    .line 165
    const v4, 0x2492493

    .line 166
    .line 167
    .line 168
    and-int/2addr v4, v3

    .line 169
    const v10, 0x2492492

    .line 170
    .line 171
    .line 172
    if-ne v4, v10, :cond_a

    .line 173
    .line 174
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-nez v4, :cond_9

    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_9
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 182
    .line 183
    .line 184
    move-object/from16 v21, v15

    .line 185
    .line 186
    goto/16 :goto_e

    .line 187
    .line 188
    :cond_a
    :goto_9
    iget-boolean v4, v11, Ly7/P;->a:Z

    .line 189
    .line 190
    const/4 v10, 0x1

    .line 191
    xor-int/2addr v4, v10

    .line 192
    iget-object v12, v5, LD7/h;->d:LD7/t;

    .line 193
    .line 194
    instance-of v12, v12, LD7/t$a;

    .line 195
    .line 196
    move v13, v3

    .line 197
    iget-object v3, v5, LD7/h;->c:LD7/n;

    .line 198
    .line 199
    if-eqz v12, :cond_b

    .line 200
    .line 201
    sget-object v14, Ly7/a;->Playlist:Ly7/a;

    .line 202
    .line 203
    :goto_a
    move-object/from16 v17, v14

    .line 204
    .line 205
    goto :goto_c

    .line 206
    :cond_b
    iget-object v14, v3, LD7/n;->d:Ljava/lang/String;

    .line 207
    .line 208
    if-eqz v14, :cond_d

    .line 209
    .line 210
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 211
    .line 212
    .line 213
    move-result v14

    .line 214
    if-nez v14, :cond_c

    .line 215
    .line 216
    goto :goto_b

    .line 217
    :cond_c
    sget-object v14, Ly7/a;->AlbumMultiArtist:Ly7/a;

    .line 218
    .line 219
    goto :goto_a

    .line 220
    :cond_d
    :goto_b
    sget-object v14, Ly7/a;->AlbumOneArtist:Ly7/a;

    .line 221
    .line 222
    goto :goto_a

    .line 223
    :goto_c
    const/4 v14, 0x6

    .line 224
    invoke-static {v15, v14}, LSb/B5$b;->a(Lz0/n;I)LSb/B5$a;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    and-int/lit8 v16, v13, 0xe

    .line 229
    .line 230
    shr-int/lit8 v0, v13, 0x3

    .line 231
    .line 232
    and-int/lit16 v10, v0, 0x380

    .line 233
    .line 234
    or-int v10, v16, v10

    .line 235
    .line 236
    and-int/lit16 v1, v0, 0x1c00

    .line 237
    .line 238
    or-int/2addr v1, v10

    .line 239
    const v10, 0xe000

    .line 240
    .line 241
    .line 242
    and-int/2addr v10, v0

    .line 243
    or-int/2addr v1, v10

    .line 244
    shr-int/lit8 v10, v13, 0x9

    .line 245
    .line 246
    const/high16 v13, 0x70000

    .line 247
    .line 248
    and-int/2addr v10, v13

    .line 249
    or-int v16, v1, v10

    .line 250
    .line 251
    iget-object v10, v8, Ly7/Q;->a:Ly7/F;

    .line 252
    .line 253
    move v1, v12

    .line 254
    move-object v12, v5

    .line 255
    move v5, v1

    .line 256
    move-object v13, v6

    .line 257
    move-object v6, v14

    .line 258
    const/4 v1, 0x1

    .line 259
    move-object v14, v7

    .line 260
    invoke-static/range {v9 .. v16}, Ly7/E;->f(LO0/i;Ly7/F;Ly7/P;LD7/h;LSb/z5;Loi/l;Lz0/n;I)LO0/i;

    .line 261
    .line 262
    .line 263
    move-result-object v16

    .line 264
    invoke-virtual/range {v17 .. v17}, Ly7/a;->a()F

    .line 265
    .line 266
    .line 267
    move-result v9

    .line 268
    iget-object v7, v8, Ly7/Q;->c:LSb/J5;

    .line 269
    .line 270
    invoke-virtual {v13, v7}, LSb/z5;->a(LSb/J5;)J

    .line 271
    .line 272
    .line 273
    move-result-wide v11

    .line 274
    sget v7, Ly7/G;->a:F

    .line 275
    .line 276
    if-eqz v5, :cond_e

    .line 277
    .line 278
    sget v5, Ly7/G;->d:F

    .line 279
    .line 280
    goto :goto_d

    .line 281
    :cond_e
    sget v5, Ly7/G;->c:F

    .line 282
    .line 283
    :goto_d
    invoke-static {v15}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    if-eqz v7, :cond_f

    .line 288
    .line 289
    sget v7, Ly7/G;->f:F

    .line 290
    .line 291
    add-float/2addr v5, v7

    .line 292
    :cond_f
    move v14, v5

    .line 293
    move v5, v0

    .line 294
    new-instance v0, Ly7/e;

    .line 295
    .line 296
    iget-boolean v7, v8, Ly7/Q;->b:Z

    .line 297
    .line 298
    move-object/from16 v23, v13

    .line 299
    .line 300
    move v13, v1

    .line 301
    move-object/from16 v1, v17

    .line 302
    .line 303
    move/from16 v17, v5

    .line 304
    .line 305
    move-object/from16 v5, v23

    .line 306
    .line 307
    move-object/from16 v23, v6

    .line 308
    .line 309
    move v6, v4

    .line 310
    move-object v4, v2

    .line 311
    move-object/from16 v2, p4

    .line 312
    .line 313
    invoke-direct/range {v0 .. v7}, Ly7/e;-><init>(Ly7/a;LD7/h;LD7/n;LD7/u;LSb/z5;ZZ)V

    .line 314
    .line 315
    .line 316
    move/from16 v24, v6

    .line 317
    .line 318
    move-object v6, v5

    .line 319
    move/from16 v5, v24

    .line 320
    .line 321
    const v1, 0x5317d7dc

    .line 322
    .line 323
    .line 324
    invoke-static {v1, v13, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 325
    .line 326
    .line 327
    move-result-object v18

    .line 328
    new-instance v0, Ly7/f;

    .line 329
    .line 330
    move-object/from16 v1, v23

    .line 331
    .line 332
    invoke-direct {v0, v3, v6, v5, v1}, Ly7/f;-><init>(LD7/n;LSb/z5;ZLSb/B5$a;)V

    .line 333
    .line 334
    .line 335
    const v1, -0x79007945

    .line 336
    .line 337
    .line 338
    invoke-static {v1, v13, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 339
    .line 340
    .line 341
    move-result-object v19

    .line 342
    new-instance v0, Ly7/g;

    .line 343
    .line 344
    move-object/from16 v2, p1

    .line 345
    .line 346
    move-object/from16 v1, p4

    .line 347
    .line 348
    move-object/from16 v7, p8

    .line 349
    .line 350
    move-object v4, v6

    .line 351
    move-object v3, v10

    .line 352
    move-object/from16 v6, p6

    .line 353
    .line 354
    invoke-direct/range {v0 .. v7}, Ly7/g;-><init>(LD7/h;LD7/u;Ly7/F;LSb/z5;ZLSb/B5;Loi/l;)V

    .line 355
    .line 356
    .line 357
    move-object v6, v4

    .line 358
    const v1, -0x4518ca66

    .line 359
    .line 360
    .line 361
    invoke-static {v1, v13, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 362
    .line 363
    .line 364
    move-result-object v20

    .line 365
    const/high16 v0, 0x380000

    .line 366
    .line 367
    and-int v0, v17, v0

    .line 368
    .line 369
    const/high16 v1, 0x36c00000

    .line 370
    .line 371
    or-int v22, v0, v1

    .line 372
    .line 373
    move-object/from16 v21, v15

    .line 374
    .line 375
    move v15, v14

    .line 376
    iget-wide v13, v6, LSb/z5;->i:J

    .line 377
    .line 378
    move v10, v9

    .line 379
    move-object/from16 v9, v16

    .line 380
    .line 381
    const/16 v16, 0x0

    .line 382
    .line 383
    move-object/from16 v17, p7

    .line 384
    .line 385
    invoke-static/range {v9 .. v22}, LSb/I5;->a(LO0/i;FJJFFLSb/A5;LH0/h;LH0/h;LH0/h;Lz0/n;I)V

    .line 386
    .line 387
    .line 388
    :goto_e
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 389
    .line 390
    .line 391
    move-result-object v11

    .line 392
    if-eqz v11, :cond_10

    .line 393
    .line 394
    new-instance v0, Ly7/c;

    .line 395
    .line 396
    move-object/from16 v1, p0

    .line 397
    .line 398
    move-object/from16 v2, p1

    .line 399
    .line 400
    move-object/from16 v4, p3

    .line 401
    .line 402
    move-object/from16 v5, p4

    .line 403
    .line 404
    move-object/from16 v7, p6

    .line 405
    .line 406
    move-object/from16 v9, p8

    .line 407
    .line 408
    move/from16 v10, p10

    .line 409
    .line 410
    move-object v3, v8

    .line 411
    move-object/from16 v8, p7

    .line 412
    .line 413
    invoke-direct/range {v0 .. v10}, Ly7/c;-><init>(LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;I)V

    .line 414
    .line 415
    .line 416
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 417
    .line 418
    :cond_10
    return-void
.end method
