.class public final Lcom/apple/android/music/ui/modal/D;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;Lcom/apple/android/music/ui/modal/b1;Ljava/util/List;ZFLS/T0;Loi/a;Lz0/n;I)V
    .locals 26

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
    move-object/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p5

    .line 10
    .line 11
    move-object/from16 v9, p8

    .line 12
    .line 13
    const-string v0, "menuItems"

    .line 14
    .line 15
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const v0, -0x5f16ddf2

    .line 19
    .line 20
    .line 21
    move-object/from16 v1, p9

    .line 22
    .line 23
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object/from16 v10, p0

    .line 28
    .line 29
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x2

    .line 38
    :goto_0
    or-int v1, p10, v1

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_1

    .line 45
    .line 46
    const/16 v8, 0x20

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v8, 0x10

    .line 50
    .line 51
    :goto_1
    or-int/2addr v1, v8

    .line 52
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    if-eqz v8, :cond_2

    .line 57
    .line 58
    const/16 v8, 0x100

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v8, 0x80

    .line 62
    .line 63
    :goto_2
    or-int/2addr v1, v8

    .line 64
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_3

    .line 69
    .line 70
    const/16 v8, 0x800

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const/16 v8, 0x400

    .line 74
    .line 75
    :goto_3
    or-int/2addr v1, v8

    .line 76
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_4

    .line 81
    .line 82
    const/16 v8, 0x4000

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_4
    const/16 v8, 0x2000

    .line 86
    .line 87
    :goto_4
    or-int/2addr v1, v8

    .line 88
    invoke-virtual {v0, v6}, Lz0/q;->c(Z)Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    const/high16 v11, 0x20000

    .line 93
    .line 94
    if-eqz v8, :cond_5

    .line 95
    .line 96
    move v8, v11

    .line 97
    goto :goto_5

    .line 98
    :cond_5
    const/high16 v8, 0x10000

    .line 99
    .line 100
    :goto_5
    or-int/2addr v1, v8

    .line 101
    const/high16 v8, 0xd80000

    .line 102
    .line 103
    or-int/2addr v1, v8

    .line 104
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    if-eqz v8, :cond_6

    .line 109
    .line 110
    const/high16 v8, 0x4000000

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_6
    const/high16 v8, 0x2000000

    .line 114
    .line 115
    :goto_6
    or-int/2addr v1, v8

    .line 116
    const v8, 0x2492493

    .line 117
    .line 118
    .line 119
    and-int/2addr v8, v1

    .line 120
    const v13, 0x2492492

    .line 121
    .line 122
    .line 123
    if-ne v8, v13, :cond_8

    .line 124
    .line 125
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-nez v8, :cond_7

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_7
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 133
    .line 134
    .line 135
    move/from16 v7, p6

    .line 136
    .line 137
    move-object/from16 v8, p7

    .line 138
    .line 139
    move-object/from16 v23, v0

    .line 140
    .line 141
    goto/16 :goto_a

    .line 142
    .line 143
    :cond_8
    :goto_7
    const/4 v8, 0x0

    .line 144
    int-to-float v13, v8

    .line 145
    int-to-float v14, v8

    .line 146
    new-instance v15, LS/T0;

    .line 147
    .line 148
    invoke-direct {v15, v14, v14, v14, v14}, LS/T0;-><init>(FFFF)V

    .line 149
    .line 150
    .line 151
    new-array v14, v8, [Ljava/lang/Object;

    .line 152
    .line 153
    const v12, -0x16c32c25

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 157
    .line 158
    .line 159
    const/high16 v12, 0x70000

    .line 160
    .line 161
    and-int/2addr v12, v1

    .line 162
    if-ne v12, v11, :cond_9

    .line 163
    .line 164
    const/4 v11, 0x1

    .line 165
    goto :goto_8

    .line 166
    :cond_9
    move v11, v8

    .line 167
    :goto_8
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 172
    .line 173
    if-nez v11, :cond_a

    .line 174
    .line 175
    if-ne v12, v7, :cond_b

    .line 176
    .line 177
    :cond_a
    new-instance v12, Lcom/apple/android/music/ui/modal/A;

    .line 178
    .line 179
    invoke-direct {v12, v6}, Lcom/apple/android/music/ui/modal/A;-><init>(Z)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_b
    check-cast v12, Loi/a;

    .line 186
    .line 187
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 188
    .line 189
    .line 190
    invoke-static {v14, v12, v0, v8}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    check-cast v11, Lz0/t0;

    .line 195
    .line 196
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    check-cast v11, Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    const/4 v12, 0x2

    .line 207
    invoke-static {v11, v0, v8, v12}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 208
    .line 209
    .line 210
    move-result-object v18

    .line 211
    const v11, -0x16c2d0bd

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 215
    .line 216
    .line 217
    const/high16 v11, 0xe000000

    .line 218
    .line 219
    and-int/2addr v11, v1

    .line 220
    const/high16 v12, 0x4000000

    .line 221
    .line 222
    if-ne v11, v12, :cond_c

    .line 223
    .line 224
    const/4 v11, 0x1

    .line 225
    goto :goto_9

    .line 226
    :cond_c
    move v11, v8

    .line 227
    :goto_9
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v12

    .line 231
    if-nez v11, :cond_d

    .line 232
    .line 233
    if-ne v12, v7, :cond_e

    .line 234
    .line 235
    :cond_d
    new-instance v12, Lb9/a0;

    .line 236
    .line 237
    const/4 v11, 0x1

    .line 238
    invoke-direct {v12, v11, v9}, Lb9/a0;-><init>(ILoi/a;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :cond_e
    move-object/from16 v19, v12

    .line 245
    .line 246
    check-cast v19, Loi/a;

    .line 247
    .line 248
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    const v11, -0x16c2fe35

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v12

    .line 265
    if-nez v11, :cond_f

    .line 266
    .line 267
    if-ne v12, v7, :cond_10

    .line 268
    .line 269
    :cond_f
    new-instance v12, LW/n;

    .line 270
    .line 271
    const/16 v11, 0x9

    .line 272
    .line 273
    invoke-direct {v12, v3, v11}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    :cond_10
    move-object/from16 v20, v12

    .line 280
    .line 281
    check-cast v20, Loi/l;

    .line 282
    .line 283
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 284
    .line 285
    .line 286
    const v11, -0x16c2e3ef

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v11

    .line 296
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v12

    .line 300
    if-nez v11, :cond_11

    .line 301
    .line 302
    if-ne v12, v7, :cond_12

    .line 303
    .line 304
    :cond_11
    new-instance v12, LCk/i0;

    .line 305
    .line 306
    const/4 v7, 0x5

    .line 307
    invoke-direct {v12, v2, v7}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_12
    move-object/from16 v21, v12

    .line 314
    .line 315
    check-cast v21, Loi/l;

    .line 316
    .line 317
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    new-instance v7, Lcom/apple/android/music/ui/modal/C;

    .line 321
    .line 322
    invoke-direct {v7, v4, v5}, Lcom/apple/android/music/ui/modal/C;-><init>(Lcom/apple/android/music/ui/modal/b1;Ljava/util/List;)V

    .line 323
    .line 324
    .line 325
    const v8, -0x7d186b2a

    .line 326
    .line 327
    .line 328
    const/4 v11, 0x1

    .line 329
    invoke-static {v8, v11, v7, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 330
    .line 331
    .line 332
    move-result-object v22

    .line 333
    and-int/lit8 v1, v1, 0xe

    .line 334
    .line 335
    or-int/lit16 v1, v1, 0x1b0

    .line 336
    .line 337
    move-object v11, v15

    .line 338
    const-wide/16 v15, 0x0

    .line 339
    .line 340
    const/16 v17, 0x0

    .line 341
    .line 342
    move v12, v13

    .line 343
    const-wide/16 v13, 0x0

    .line 344
    .line 345
    const/16 v25, 0x38

    .line 346
    .line 347
    move-object/from16 v23, v0

    .line 348
    .line 349
    move/from16 v24, v1

    .line 350
    .line 351
    invoke-static/range {v10 .. v25}, Lcom/apple/android/music/ui/modal/x0;->a(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;Lz0/n;II)V

    .line 352
    .line 353
    .line 354
    move-object v8, v11

    .line 355
    move v7, v12

    .line 356
    :goto_a
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 357
    .line 358
    .line 359
    move-result-object v11

    .line 360
    if-eqz v11, :cond_13

    .line 361
    .line 362
    new-instance v0, Lcom/apple/android/music/ui/modal/B;

    .line 363
    .line 364
    move-object/from16 v1, p0

    .line 365
    .line 366
    move/from16 v10, p10

    .line 367
    .line 368
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/ui/modal/B;-><init>(LO0/i;Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;Lcom/apple/android/music/ui/modal/b1;Ljava/util/List;ZFLS/T0;Loi/a;I)V

    .line 369
    .line 370
    .line 371
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 372
    .line 373
    :cond_13
    return-void
.end method

.method public static final b(LO0/i;Lcom/apple/android/music/ui/modal/b1;Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const v5, 0x5c44e2cf

    .line 10
    .line 11
    .line 12
    move-object/from16 v6, p2

    .line 13
    .line 14
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v12

    .line 18
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    const/4 v15, 0x4

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    move v5, v15

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v5, 0x2

    .line 28
    :goto_0
    or-int/2addr v5, v2

    .line 29
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    const/16 v6, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v6, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v5, v6

    .line 41
    and-int/lit8 v5, v5, 0x13

    .line 42
    .line 43
    const/16 v6, 0x12

    .line 44
    .line 45
    if-ne v5, v6, :cond_3

    .line 46
    .line 47
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-nez v5, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_3
    :goto_2
    const/high16 v5, 0x3f800000    # 1.0f

    .line 60
    .line 61
    invoke-static {v0, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    const v5, 0x6094dc76

    .line 66
    .line 67
    .line 68
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    if-nez v5, :cond_4

    .line 80
    .line 81
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 82
    .line 83
    if-ne v7, v5, :cond_5

    .line 84
    .line 85
    :cond_4
    new-instance v7, LN5/P;

    .line 86
    .line 87
    const/16 v5, 0x9

    .line 88
    .line 89
    invoke-direct {v7, v1, v5}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    move-object v10, v7

    .line 96
    check-cast v10, Loi/a;

    .line 97
    .line 98
    invoke-virtual {v12, v4}, Lz0/q;->Y(Z)V

    .line 99
    .line 100
    .line 101
    const/4 v8, 0x0

    .line 102
    const/4 v9, 0x0

    .line 103
    const/4 v7, 0x0

    .line 104
    const/16 v11, 0xf

    .line 105
    .line 106
    invoke-static/range {v6 .. v11}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    sget-object v6, LS/e;->a:LS/e$k;

    .line 111
    .line 112
    sget v6, Lcom/apple/android/music/ui/modal/H;->e:F

    .line 113
    .line 114
    invoke-static {v6}, LS/e;->g(F)LS/e$j;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    sget-object v7, LO0/c$a;->k:LO0/e$b;

    .line 119
    .line 120
    const/16 v8, 0x36

    .line 121
    .line 122
    invoke-static {v6, v7, v12, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    iget-wide v7, v12, Lz0/q;->T:J

    .line 127
    .line 128
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    invoke-static {v5, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 141
    .line 142
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 146
    .line 147
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 148
    .line 149
    .line 150
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 151
    .line 152
    if-eqz v10, :cond_6

    .line 153
    .line 154
    invoke-virtual {v12, v9}, Lz0/q;->H(Loi/a;)V

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_6
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 159
    .line 160
    .line 161
    :goto_3
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 162
    .line 163
    invoke-static {v6, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 167
    .line 168
    invoke-static {v8, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 176
    .line 177
    invoke-static {v12, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 178
    .line 179
    .line 180
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 181
    .line 182
    invoke-static {v12, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 183
    .line 184
    .line 185
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 186
    .line 187
    invoke-static {v5, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 188
    .line 189
    .line 190
    sget-wide v17, LV0/y;->h:J

    .line 191
    .line 192
    new-instance v16, Lw0/N;

    .line 193
    .line 194
    move-wide/from16 v19, v17

    .line 195
    .line 196
    move-wide/from16 v21, v17

    .line 197
    .line 198
    move-wide/from16 v23, v17

    .line 199
    .line 200
    invoke-direct/range {v16 .. v24}, Lw0/N;-><init>(JJJJ)V

    .line 201
    .line 202
    .line 203
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 204
    .line 205
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    check-cast v5, Lbc/f;

    .line 210
    .line 211
    iget-object v5, v5, Lbc/f;->g:La0/g;

    .line 212
    .line 213
    new-instance v13, Lcom/apple/android/music/ui/modal/D$a;

    .line 214
    .line 215
    invoke-direct {v13, v1}, Lcom/apple/android/music/ui/modal/D$a;-><init>(Lcom/apple/android/music/ui/modal/b1;)V

    .line 216
    .line 217
    .line 218
    const v14, -0x531ce8c7

    .line 219
    .line 220
    .line 221
    invoke-static {v14, v3, v13, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 222
    .line 223
    .line 224
    move-result-object v13

    .line 225
    move-object v14, v9

    .line 226
    const/4 v9, 0x0

    .line 227
    move-object/from16 v17, v10

    .line 228
    .line 229
    const/4 v10, 0x0

    .line 230
    move-object/from16 v18, v6

    .line 231
    .line 232
    const/4 v6, 0x0

    .line 233
    move-object/from16 v19, v11

    .line 234
    .line 235
    move-object v11, v13

    .line 236
    const/high16 v13, 0x30000

    .line 237
    .line 238
    move-object/from16 v20, v14

    .line 239
    .line 240
    const/16 v14, 0x19

    .line 241
    .line 242
    move-object/from16 v27, v7

    .line 243
    .line 244
    move-object/from16 v26, v8

    .line 245
    .line 246
    move-object/from16 v8, v16

    .line 247
    .line 248
    move-object/from16 v3, v17

    .line 249
    .line 250
    move-object/from16 v25, v18

    .line 251
    .line 252
    move-object/from16 v28, v19

    .line 253
    .line 254
    move-object v7, v5

    .line 255
    move-object/from16 v5, v20

    .line 256
    .line 257
    invoke-static/range {v6 .. v14}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 258
    .line 259
    .line 260
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 261
    .line 262
    sget v7, Lcom/apple/android/music/ui/modal/H;->d:F

    .line 263
    .line 264
    invoke-static {v6, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    int-to-float v7, v15

    .line 269
    new-instance v8, LS/e$j;

    .line 270
    .line 271
    new-instance v9, LS/d;

    .line 272
    .line 273
    invoke-direct {v9, v4, v4}, LS/d;-><init>(IB)V

    .line 274
    .line 275
    .line 276
    invoke-direct {v8, v7, v4, v9}, LS/e$j;-><init>(FZLoi/p;)V

    .line 277
    .line 278
    .line 279
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 280
    .line 281
    const/4 v9, 0x6

    .line 282
    invoke-static {v8, v7, v12, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    iget-wide v8, v12, Lz0/q;->T:J

    .line 287
    .line 288
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 289
    .line 290
    .line 291
    move-result v8

    .line 292
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 293
    .line 294
    .line 295
    move-result-object v9

    .line 296
    invoke-static {v6, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 301
    .line 302
    .line 303
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 304
    .line 305
    if-eqz v10, :cond_7

    .line 306
    .line 307
    invoke-virtual {v12, v5}, Lz0/q;->H(Loi/a;)V

    .line 308
    .line 309
    .line 310
    goto :goto_4

    .line 311
    :cond_7
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 312
    .line 313
    .line 314
    :goto_4
    invoke-static {v7, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v3, v25

    .line 318
    .line 319
    invoke-static {v9, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 320
    .line 321
    .line 322
    move-object/from16 v3, v26

    .line 323
    .line 324
    move-object/from16 v5, v27

    .line 325
    .line 326
    invoke-static {v8, v12, v3, v12, v5}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 327
    .line 328
    .line 329
    move-object/from16 v3, v28

    .line 330
    .line 331
    invoke-static {v6, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 332
    .line 333
    .line 334
    const v3, -0x702b6b1d

    .line 335
    .line 336
    .line 337
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 338
    .line 339
    .line 340
    iget-object v3, v1, Lcom/apple/android/music/ui/modal/b1;->b:Lcom/apple/android/music/ui/modal/c0;

    .line 341
    .line 342
    if-eqz v3, :cond_8

    .line 343
    .line 344
    invoke-static {v3, v12, v4}, Lcom/apple/android/music/ui/modal/b0;->a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 345
    .line 346
    .line 347
    :cond_8
    invoke-virtual {v12, v4}, Lz0/q;->Y(Z)V

    .line 348
    .line 349
    .line 350
    const v3, -0x702b56fc

    .line 351
    .line 352
    .line 353
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 354
    .line 355
    .line 356
    iget-object v3, v1, Lcom/apple/android/music/ui/modal/b1;->d:Lcom/apple/android/music/ui/modal/c0;

    .line 357
    .line 358
    if-eqz v3, :cond_a

    .line 359
    .line 360
    iget-object v5, v3, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 361
    .line 362
    if-eqz v5, :cond_a

    .line 363
    .line 364
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    if-nez v5, :cond_9

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :cond_9
    invoke-static {v3, v12, v4}, Lcom/apple/android/music/ui/modal/b0;->a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 372
    .line 373
    .line 374
    :cond_a
    :goto_5
    const/4 v3, 0x1

    .line 375
    invoke-static {v12, v4, v3, v3}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 376
    .line 377
    .line 378
    :goto_6
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    if-eqz v4, :cond_b

    .line 383
    .line 384
    new-instance v5, Lcom/apple/android/music/player2/O;

    .line 385
    .line 386
    invoke-direct {v5, v2, v3, v0, v1}, Lcom/apple/android/music/player2/O;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 390
    .line 391
    :cond_b
    return-void
.end method

.method public static final c(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V
    .locals 11

    .line 1
    const-string v0, "imageState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x374cc699

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v8

    .line 13
    invoke-virtual {v8, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p1, v0

    .line 23
    :goto_0
    or-int/2addr p1, p2

    .line 24
    and-int/lit8 p1, p1, 0x3

    .line 25
    .line 26
    if-ne p1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sget v2, Lcom/apple/android/music/ui/modal/H;->n:F

    .line 52
    .line 53
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    invoke-static {v2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iget-wide v3, v8, Lz0/q;->T:J

    .line 65
    .line 66
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 79
    .line 80
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 84
    .line 85
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 86
    .line 87
    .line 88
    iget-boolean v6, v8, Lz0/q;->S:Z

    .line 89
    .line 90
    if-eqz v6, :cond_3

    .line 91
    .line 92
    invoke-virtual {v8, v5}, Lz0/q;->H(Loi/a;)V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 97
    .line 98
    .line 99
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 100
    .line 101
    invoke-static {v2, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 105
    .line 106
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 114
    .line 115
    invoke-static {v8, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 116
    .line 117
    .line 118
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 119
    .line 120
    invoke-static {v8, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 121
    .line 122
    .line 123
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 124
    .line 125
    invoke-static {v1, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    sget v1, Lcom/apple/android/music/ui/modal/H;->o:F

    .line 129
    .line 130
    invoke-static {v0, v1}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-static {p1, v8}, LY5/s;->a(Ljava/lang/Object;Lz0/n;)LY5/b;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    const/4 v6, 0x0

    .line 139
    const/4 v7, 0x0

    .line 140
    const/4 v2, 0x0

    .line 141
    const/4 v4, 0x0

    .line 142
    const/4 v5, 0x0

    .line 143
    const/16 v9, 0x1b0

    .line 144
    .line 145
    const/16 v10, 0x78

    .line 146
    .line 147
    invoke-static/range {v1 .. v10}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 148
    .line 149
    .line 150
    const/4 p1, 0x1

    .line 151
    invoke-virtual {v8, p1}, Lz0/q;->Y(Z)V

    .line 152
    .line 153
    .line 154
    :cond_4
    :goto_3
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    if-eqz p1, :cond_5

    .line 159
    .line 160
    new-instance v0, La7/b;

    .line 161
    .line 162
    invoke-direct {v0, p0, p2}, La7/b;-><init>(Lcom/apple/android/music/ui/modal/X;I)V

    .line 163
    .line 164
    .line 165
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_5
    return-void
.end method
