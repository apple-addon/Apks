.class public final Lcom/apple/android/music/profiles/S;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LU/L;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move/from16 v12, p6

    .line 8
    .line 9
    const v0, -0x61c96a91

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p5

    .line 13
    .line 14
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    and-int/lit8 v0, v12, 0x6

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    move-object/from16 v0, p0

    .line 23
    .line 24
    invoke-virtual {v9, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const/4 v2, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v2, 0x2

    .line 33
    :goto_0
    or-int/2addr v2, v12

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object/from16 v0, p0

    .line 36
    .line 37
    move v2, v12

    .line 38
    :goto_1
    and-int/lit8 v4, v12, 0x30

    .line 39
    .line 40
    if-nez v4, :cond_3

    .line 41
    .line 42
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    const/16 v4, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v4, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v2, v4

    .line 54
    :cond_3
    and-int/lit16 v4, v12, 0x180

    .line 55
    .line 56
    if-nez v4, :cond_5

    .line 57
    .line 58
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    const/16 v4, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v4, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v2, v4

    .line 70
    :cond_5
    and-int/lit16 v4, v12, 0xc00

    .line 71
    .line 72
    const/16 v6, 0x800

    .line 73
    .line 74
    if-nez v4, :cond_7

    .line 75
    .line 76
    move-object/from16 v4, p3

    .line 77
    .line 78
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_6

    .line 83
    .line 84
    move v7, v6

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v7, 0x400

    .line 87
    .line 88
    :goto_4
    or-int/2addr v2, v7

    .line 89
    goto :goto_5

    .line 90
    :cond_7
    move-object/from16 v4, p3

    .line 91
    .line 92
    :goto_5
    and-int/lit16 v7, v12, 0x6000

    .line 93
    .line 94
    const v10, 0x8000

    .line 95
    .line 96
    .line 97
    if-nez v7, :cond_a

    .line 98
    .line 99
    and-int v7, v12, v10

    .line 100
    .line 101
    if-nez v7, :cond_8

    .line 102
    .line 103
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    goto :goto_6

    .line 108
    :cond_8
    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    :goto_6
    if-eqz v7, :cond_9

    .line 113
    .line 114
    const/16 v7, 0x4000

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_9
    const/16 v7, 0x2000

    .line 118
    .line 119
    :goto_7
    or-int/2addr v2, v7

    .line 120
    :cond_a
    move v11, v2

    .line 121
    and-int/lit16 v2, v11, 0x2493

    .line 122
    .line 123
    const/16 v7, 0x2492

    .line 124
    .line 125
    if-ne v2, v7, :cond_c

    .line 126
    .line 127
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_b

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_b
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_e

    .line 138
    .line 139
    :cond_c
    :goto_8
    const v2, 0x56103a73

    .line 140
    .line 141
    .line 142
    invoke-virtual {v9, v2}, Lz0/q;->P(I)V

    .line 143
    .line 144
    .line 145
    iget-object v2, v3, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 146
    .line 147
    iget-boolean v2, v2, Lcom/apple/android/music/profiles/d0;->f:Z

    .line 148
    .line 149
    const/16 v7, 0x1b0

    .line 150
    .line 151
    if-eqz v2, :cond_d

    .line 152
    .line 153
    sget-object v2, LBa/j0;->a:LBa/j0;

    .line 154
    .line 155
    shr-int/lit8 v13, v11, 0x3

    .line 156
    .line 157
    and-int/lit8 v13, v13, 0xe

    .line 158
    .line 159
    or-int/2addr v13, v7

    .line 160
    invoke-virtual {v2, v1, v9, v13}, LBa/j0;->g(LU/L;Lz0/n;I)V

    .line 161
    .line 162
    .line 163
    :cond_d
    const/4 v13, 0x0

    .line 164
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 165
    .line 166
    .line 167
    sget-object v2, LRb/n;->h:Lz0/E1;

    .line 168
    .line 169
    invoke-virtual {v9, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    check-cast v2, LZb/g;

    .line 174
    .line 175
    iget-object v14, v3, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 176
    .line 177
    iget-object v15, v14, Lcom/apple/android/music/profiles/d0;->c:Ljava/lang/String;

    .line 178
    .line 179
    move/from16 p5, v10

    .line 180
    .line 181
    const v10, 0x56106ea6

    .line 182
    .line 183
    .line 184
    invoke-virtual {v9, v10}, Lz0/q;->P(I)V

    .line 185
    .line 186
    .line 187
    if-nez v15, :cond_e

    .line 188
    .line 189
    const/4 v10, 0x0

    .line 190
    goto :goto_9

    .line 191
    :cond_e
    const v10, -0x5b691fe5

    .line 192
    .line 193
    .line 194
    invoke-virtual {v9, v10}, Lz0/q;->P(I)V

    .line 195
    .line 196
    .line 197
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 198
    .line 199
    invoke-virtual {v9, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v10

    .line 203
    check-cast v10, Lbc/g;

    .line 204
    .line 205
    iget-object v10, v10, Lbc/g;->q:Lg8/a;

    .line 206
    .line 207
    invoke-static {v15, v10, v9}, Lg8/c;->b(Ljava/lang/String;Lg8/a;Lz0/n;)Lz1/c;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    :goto_9
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 215
    .line 216
    .line 217
    const/4 v15, 0x1

    .line 218
    iget-boolean v14, v14, Lcom/apple/android/music/profiles/d0;->f:Z

    .line 219
    .line 220
    if-eqz v14, :cond_f

    .line 221
    .line 222
    const v7, 0x6c000707

    .line 223
    .line 224
    .line 225
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 226
    .line 227
    .line 228
    sget-object v7, LSb/v;->a:LSb/v;

    .line 229
    .line 230
    sget v14, Lcom/apple/android/music/profiles/T;->a:F

    .line 231
    .line 232
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    const/16 v7, 0x36

    .line 236
    .line 237
    invoke-static {v14, v9, v7, v13}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 242
    .line 243
    .line 244
    :goto_a
    move-object v8, v7

    .line 245
    goto :goto_b

    .line 246
    :cond_f
    const v14, 0x6c01f9b1

    .line 247
    .line 248
    .line 249
    invoke-virtual {v9, v14}, Lz0/q;->P(I)V

    .line 250
    .line 251
    .line 252
    sget-object v14, LSb/v;->a:LSb/v;

    .line 253
    .line 254
    sget v8, Lcom/apple/android/music/profiles/T;->a:F

    .line 255
    .line 256
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    .line 259
    invoke-static {v13, v8, v9, v7, v15}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    goto :goto_a

    .line 267
    :goto_b
    const v7, 0x5610aba3

    .line 268
    .line 269
    .line 270
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    invoke-virtual {v9, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v14

    .line 281
    or-int/2addr v7, v14

    .line 282
    and-int/lit16 v14, v11, 0x1c00

    .line 283
    .line 284
    if-ne v14, v6, :cond_10

    .line 285
    .line 286
    move v6, v15

    .line 287
    goto :goto_c

    .line 288
    :cond_10
    move v6, v13

    .line 289
    :goto_c
    or-int/2addr v6, v7

    .line 290
    const v7, 0xe000

    .line 291
    .line 292
    .line 293
    and-int/2addr v7, v11

    .line 294
    const/16 v14, 0x4000

    .line 295
    .line 296
    if-eq v7, v14, :cond_12

    .line 297
    .line 298
    and-int v7, v11, p5

    .line 299
    .line 300
    if-eqz v7, :cond_11

    .line 301
    .line 302
    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v7

    .line 306
    if-eqz v7, :cond_11

    .line 307
    .line 308
    goto :goto_d

    .line 309
    :cond_11
    move v15, v13

    .line 310
    :cond_12
    :goto_d
    or-int/2addr v6, v15

    .line 311
    invoke-virtual {v9, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v7

    .line 315
    or-int/2addr v6, v7

    .line 316
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v7

    .line 320
    if-nez v6, :cond_13

    .line 321
    .line 322
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 323
    .line 324
    if-ne v7, v6, :cond_14

    .line 325
    .line 326
    :cond_13
    move-object v7, v2

    .line 327
    new-instance v2, Lcom/apple/android/music/profiles/H;

    .line 328
    .line 329
    move-object v6, v5

    .line 330
    move-object v5, v4

    .line 331
    move-object v4, v10

    .line 332
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/profiles/H;-><init>(Lcom/apple/android/music/profiles/W$d;Lz1/c;Lcom/apple/android/music/profiles/D;LZb/g;LZb/g;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v9, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    move-object v7, v2

    .line 339
    :cond_14
    check-cast v7, Loi/l;

    .line 340
    .line 341
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 342
    .line 343
    .line 344
    and-int/lit8 v10, v11, 0x7e

    .line 345
    .line 346
    const/4 v6, 0x0

    .line 347
    move-object v2, v8

    .line 348
    move-object v8, v7

    .line 349
    const/4 v7, 0x0

    .line 350
    const/4 v3, 0x0

    .line 351
    const/4 v4, 0x0

    .line 352
    const/4 v5, 0x0

    .line 353
    const/16 v11, 0x1f8

    .line 354
    .line 355
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 356
    .line 357
    .line 358
    :goto_e
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    if-eqz v7, :cond_15

    .line 363
    .line 364
    new-instance v0, Lcom/apple/android/music/profiles/I;

    .line 365
    .line 366
    move-object/from16 v1, p0

    .line 367
    .line 368
    move-object/from16 v2, p1

    .line 369
    .line 370
    move-object/from16 v3, p2

    .line 371
    .line 372
    move-object/from16 v4, p3

    .line 373
    .line 374
    move-object/from16 v5, p4

    .line 375
    .line 376
    move v6, v12

    .line 377
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/I;-><init>(LO0/i;LU/L;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;I)V

    .line 378
    .line 379
    .line 380
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 381
    .line 382
    :cond_15
    return-void
.end method

.method public static final b(Lcom/apple/android/music/profiles/W;Ljava/lang/String;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Loi/l;Loi/a;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    const-string v0, "uiState"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "mixedContentLockupFactory"

    .line 15
    .line 16
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v0, -0x7406bfba

    .line 20
    .line 21
    .line 22
    move-object/from16 v5, p7

    .line 23
    .line 24
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v5, 0x4

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    move v0, v5

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x2

    .line 38
    :goto_0
    or-int v0, p8, v0

    .line 39
    .line 40
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    const/16 v8, 0x20

    .line 45
    .line 46
    if-eqz v6, :cond_1

    .line 47
    .line 48
    move v6, v8

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/16 v6, 0x10

    .line 51
    .line 52
    :goto_1
    or-int/2addr v0, v6

    .line 53
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    const/16 v6, 0x100

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v6, 0x80

    .line 63
    .line 64
    :goto_2
    or-int/2addr v0, v6

    .line 65
    invoke-virtual {v7, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    const/16 v6, 0x800

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/16 v6, 0x400

    .line 75
    .line 76
    :goto_3
    or-int/2addr v0, v6

    .line 77
    move-object/from16 v6, p4

    .line 78
    .line 79
    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_4

    .line 84
    .line 85
    const/16 v9, 0x4000

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_4
    const/16 v9, 0x2000

    .line 89
    .line 90
    :goto_4
    or-int/2addr v0, v9

    .line 91
    const/high16 v9, 0x30000

    .line 92
    .line 93
    or-int/2addr v0, v9

    .line 94
    move-object/from16 v9, p6

    .line 95
    .line 96
    invoke-virtual {v7, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v10

    .line 100
    if-eqz v10, :cond_5

    .line 101
    .line 102
    const/high16 v10, 0x100000

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_5
    const/high16 v10, 0x80000

    .line 106
    .line 107
    :goto_5
    or-int/2addr v0, v10

    .line 108
    const v10, 0x92493

    .line 109
    .line 110
    .line 111
    and-int/2addr v10, v0

    .line 112
    const v11, 0x92492

    .line 113
    .line 114
    .line 115
    if-ne v10, v11, :cond_7

    .line 116
    .line 117
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-nez v10, :cond_6

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_6
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 125
    .line 126
    .line 127
    move-object/from16 v6, p5

    .line 128
    .line 129
    goto/16 :goto_d

    .line 130
    .line 131
    :cond_7
    :goto_6
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 132
    .line 133
    .line 134
    and-int/lit8 v10, p8, 0x1

    .line 135
    .line 136
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    const/4 v12, 0x0

    .line 139
    if-eqz v10, :cond_9

    .line 140
    .line 141
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    if-eqz v10, :cond_8

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_8
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 149
    .line 150
    .line 151
    move-object/from16 v10, p5

    .line 152
    .line 153
    goto :goto_8

    .line 154
    :cond_9
    :goto_7
    const v10, 0x3e0d73aa

    .line 155
    .line 156
    .line 157
    invoke-virtual {v7, v10}, Lz0/q;->P(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    if-ne v10, v11, :cond_a

    .line 165
    .line 166
    new-instance v10, LO4/a;

    .line 167
    .line 168
    const/4 v13, 0x3

    .line 169
    invoke-direct {v10, v13}, LO4/a;-><init>(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v7, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_a
    check-cast v10, Loi/l;

    .line 176
    .line 177
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 178
    .line 179
    .line 180
    :goto_8
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 181
    .line 182
    .line 183
    instance-of v13, v1, Lcom/apple/android/music/profiles/W$b;

    .line 184
    .line 185
    const/4 v14, 0x1

    .line 186
    const/4 v15, 0x0

    .line 187
    if-eqz v13, :cond_b

    .line 188
    .line 189
    const v0, -0x7c5d46d6

    .line 190
    .line 191
    .line 192
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 193
    .line 194
    .line 195
    invoke-static {v15, v7, v12, v14}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_c

    .line 202
    .line 203
    :cond_b
    instance-of v13, v1, Lcom/apple/android/music/profiles/W$d;

    .line 204
    .line 205
    iget-object v14, v3, Lcom/apple/android/music/profiles/D;->e:Loi/a;

    .line 206
    .line 207
    if-eqz v13, :cond_11

    .line 208
    .line 209
    const v13, -0x7c5b86ca

    .line 210
    .line 211
    .line 212
    invoke-virtual {v7, v13}, Lz0/q;->P(I)V

    .line 213
    .line 214
    .line 215
    move-object v3, v1

    .line 216
    check-cast v3, Lcom/apple/android/music/profiles/W$d;

    .line 217
    .line 218
    iget-object v13, v3, Lcom/apple/android/music/profiles/W$d;->a:Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v13

    .line 224
    if-eqz v13, :cond_c

    .line 225
    .line 226
    const v5, -0x7c5a2b21

    .line 227
    .line 228
    .line 229
    invoke-virtual {v7, v5}, Lz0/q;->P(I)V

    .line 230
    .line 231
    .line 232
    iget-object v5, v3, Lcom/apple/android/music/profiles/W$d;->b:Ljava/lang/String;

    .line 233
    .line 234
    invoke-interface {v10, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    shr-int/lit8 v0, v0, 0x3

    .line 238
    .line 239
    and-int/lit16 v8, v0, 0x1ff0

    .line 240
    .line 241
    move-object v5, v4

    .line 242
    move-object/from16 v4, p2

    .line 243
    .line 244
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/profiles/S;->c(Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Lz0/n;I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 248
    .line 249
    .line 250
    goto :goto_b

    .line 251
    :cond_c
    const v3, -0x7c555058

    .line 252
    .line 253
    .line 254
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 255
    .line 256
    .line 257
    const v3, 0x3e0dc617

    .line 258
    .line 259
    .line 260
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 261
    .line 262
    .line 263
    and-int/lit8 v3, v0, 0xe

    .line 264
    .line 265
    if-ne v3, v5, :cond_d

    .line 266
    .line 267
    const/4 v3, 0x1

    .line 268
    goto :goto_9

    .line 269
    :cond_d
    move v3, v12

    .line 270
    :goto_9
    and-int/lit8 v0, v0, 0x70

    .line 271
    .line 272
    if-ne v0, v8, :cond_e

    .line 273
    .line 274
    const/4 v0, 0x1

    .line 275
    goto :goto_a

    .line 276
    :cond_e
    move v0, v12

    .line 277
    :goto_a
    or-int/2addr v0, v3

    .line 278
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    if-nez v0, :cond_f

    .line 283
    .line 284
    if-ne v3, v11, :cond_10

    .line 285
    .line 286
    :cond_f
    new-instance v3, Lcom/apple/android/music/profiles/E;

    .line 287
    .line 288
    const/4 v0, 0x0

    .line 289
    invoke-direct {v3, v1, v0, v2}, Lcom/apple/android/music/profiles/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    :cond_10
    check-cast v3, Loi/a;

    .line 296
    .line 297
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 298
    .line 299
    .line 300
    const-string v0, "message"

    .line 301
    .line 302
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v9}, Loi/a;->invoke()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    const/4 v0, 0x6

    .line 309
    invoke-static {v15, v14, v7, v0, v12}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 313
    .line 314
    .line 315
    :goto_b
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 316
    .line 317
    .line 318
    goto :goto_c

    .line 319
    :cond_11
    instance-of v0, v1, Lcom/apple/android/music/profiles/W$c;

    .line 320
    .line 321
    if-eqz v0, :cond_12

    .line 322
    .line 323
    const v0, -0x7c4fd481

    .line 324
    .line 325
    .line 326
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 327
    .line 328
    .line 329
    move-object v0, v1

    .line 330
    check-cast v0, Lcom/apple/android/music/profiles/W$c;

    .line 331
    .line 332
    iget-object v0, v0, Lcom/apple/android/music/profiles/W$c;->a:Ljava/util/List;

    .line 333
    .line 334
    invoke-static {v0, v14, v7, v12, v12}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    goto :goto_c

    .line 341
    :cond_12
    instance-of v0, v1, Lcom/apple/android/music/profiles/W$a;

    .line 342
    .line 343
    if-eqz v0, :cond_14

    .line 344
    .line 345
    const v0, -0x7c4cb641

    .line 346
    .line 347
    .line 348
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 349
    .line 350
    .line 351
    move-object v0, v1

    .line 352
    check-cast v0, Lcom/apple/android/music/profiles/W$a;

    .line 353
    .line 354
    iget-object v0, v0, Lcom/apple/android/music/profiles/W$a;->a:Ljava/util/List;

    .line 355
    .line 356
    invoke-static {v0, v14, v7, v12, v12}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    :goto_c
    move-object v6, v10

    .line 363
    :goto_d
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    if-eqz v10, :cond_13

    .line 368
    .line 369
    new-instance v0, Lcom/apple/android/music/profiles/F;

    .line 370
    .line 371
    move-object/from16 v3, p2

    .line 372
    .line 373
    move-object/from16 v4, p3

    .line 374
    .line 375
    move-object/from16 v5, p4

    .line 376
    .line 377
    move/from16 v8, p8

    .line 378
    .line 379
    move-object v7, v9

    .line 380
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/profiles/F;-><init>(Lcom/apple/android/music/profiles/W;Ljava/lang/String;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Loi/l;Loi/a;I)V

    .line 381
    .line 382
    .line 383
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 384
    .line 385
    :cond_13
    return-void

    .line 386
    :cond_14
    const v0, 0x3e0d7f29    # 0.13818039f

    .line 387
    .line 388
    .line 389
    invoke-static {v0, v7, v12}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    throw v0
.end method

.method public static final c(Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Lz0/n;I)V
    .locals 9

    .line 1
    const v0, -0xd57e12d

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p4, p5, 0x6

    .line 9
    .line 10
    if-nez p4, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_0

    .line 17
    .line 18
    const/4 p4, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p4, 0x2

    .line 21
    :goto_0
    or-int/2addr p4, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p4, p5

    .line 24
    :goto_1
    and-int/lit8 v0, p5, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p4, v0

    .line 40
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 41
    .line 42
    if-nez v0, :cond_6

    .line 43
    .line 44
    and-int/lit16 v0, p5, 0x200

    .line 45
    .line 46
    if-nez v0, :cond_4

    .line 47
    .line 48
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    :goto_3
    if-eqz v0, :cond_5

    .line 58
    .line 59
    const/16 v0, 0x100

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_5
    const/16 v0, 0x80

    .line 63
    .line 64
    :goto_4
    or-int/2addr p4, v0

    .line 65
    :cond_6
    and-int/lit16 v0, p5, 0xc00

    .line 66
    .line 67
    if-nez v0, :cond_8

    .line 68
    .line 69
    invoke-virtual {v6, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    const/16 v0, 0x800

    .line 76
    .line 77
    goto :goto_5

    .line 78
    :cond_7
    const/16 v0, 0x400

    .line 79
    .line 80
    :goto_5
    or-int/2addr p4, v0

    .line 81
    :cond_8
    and-int/lit16 v0, p4, 0x493

    .line 82
    .line 83
    const/16 v1, 0x492

    .line 84
    .line 85
    if-ne v0, v1, :cond_a

    .line 86
    .line 87
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_9

    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_9
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    move-object p4, p3

    .line 98
    move-object p3, p2

    .line 99
    move-object p2, p1

    .line 100
    move-object p1, p0

    .line 101
    goto/16 :goto_9

    .line 102
    .line 103
    :cond_a
    :goto_6
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 104
    .line 105
    .line 106
    and-int/lit8 v0, p5, 0x1

    .line 107
    .line 108
    if-eqz v0, :cond_c

    .line 109
    .line 110
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_b

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_b
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    :cond_c
    :goto_7
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 121
    .line 122
    .line 123
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 124
    .line 125
    const/high16 v1, 0x3f800000    # 1.0f

    .line 126
    .line 127
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 132
    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-static {v2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    iget-wide v3, v6, Lz0/q;->T:J

    .line 139
    .line 140
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 153
    .line 154
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 158
    .line 159
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 160
    .line 161
    .line 162
    iget-boolean v7, v6, Lz0/q;->S:Z

    .line 163
    .line 164
    if-eqz v7, :cond_d

    .line 165
    .line 166
    invoke-virtual {v6, v5}, Lz0/q;->H(Loi/a;)V

    .line 167
    .line 168
    .line 169
    goto :goto_8

    .line 170
    :cond_d
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 171
    .line 172
    .line 173
    :goto_8
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 174
    .line 175
    invoke-static {v2, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 176
    .line 177
    .line 178
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 179
    .line 180
    invoke-static {v4, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 181
    .line 182
    .line 183
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 188
    .line 189
    invoke-static {v6, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 190
    .line 191
    .line 192
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 193
    .line 194
    invoke-static {v6, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 195
    .line 196
    .line 197
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 198
    .line 199
    invoke-static {v1, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v6}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    const/4 v1, 0x0

    .line 207
    const/4 v2, 0x6

    .line 208
    invoke-static {v0, v8, v1, v2}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    shr-int/lit8 v0, p4, 0x6

    .line 213
    .line 214
    and-int/lit8 v0, v0, 0x70

    .line 215
    .line 216
    shl-int/2addr p4, v2

    .line 217
    and-int/lit16 v2, p4, 0x380

    .line 218
    .line 219
    or-int/2addr v0, v2

    .line 220
    and-int/lit16 v2, p4, 0x1c00

    .line 221
    .line 222
    or-int/2addr v0, v2

    .line 223
    const v2, 0xe000

    .line 224
    .line 225
    .line 226
    and-int/2addr p4, v2

    .line 227
    or-int v7, v0, p4

    .line 228
    .line 229
    move-object v3, p0

    .line 230
    move-object v4, p1

    .line 231
    move-object v5, p2

    .line 232
    move-object v2, p3

    .line 233
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/profiles/S;->a(LO0/i;LU/L;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;Lz0/n;I)V

    .line 234
    .line 235
    .line 236
    move-object p4, v2

    .line 237
    move-object p1, v3

    .line 238
    move-object p2, v4

    .line 239
    move-object p3, v5

    .line 240
    sget-object p0, LRb/n;->b:Lz0/E1;

    .line 241
    .line 242
    invoke-virtual {p0, v8}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    new-instance v0, Lcom/apple/android/music/profiles/Q;

    .line 247
    .line 248
    invoke-direct {v0, p2}, Lcom/apple/android/music/profiles/Q;-><init>(Lcom/apple/android/music/profiles/D;)V

    .line 249
    .line 250
    .line 251
    const v1, -0x7a758ab3

    .line 252
    .line 253
    .line 254
    const/4 v2, 0x1

    .line 255
    invoke-static {v1, v2, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    const/16 v1, 0x38

    .line 260
    .line 261
    invoke-static {p0, v0, v6, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 265
    .line 266
    .line 267
    :goto_9
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    if-eqz v0, :cond_e

    .line 272
    .line 273
    new-instance p0, Lcom/apple/android/music/profiles/G;

    .line 274
    .line 275
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/profiles/G;-><init>(Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;I)V

    .line 276
    .line 277
    .line 278
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 279
    .line 280
    :cond_e
    return-void
.end method
