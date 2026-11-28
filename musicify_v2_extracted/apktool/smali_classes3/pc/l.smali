.class public final Lpc/l;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;Lz0/n;II)V
    .locals 16

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move/from16 v12, p8

    .line 4
    .line 5
    const v0, -0x22320e7e

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p7

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v13

    .line 14
    and-int/lit8 v0, v12, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v13, v1}, Lz0/q;->c(Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, v12

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v12

    .line 30
    :goto_1
    and-int/lit8 v2, p9, 0x2

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    or-int/lit8 v0, v0, 0x30

    .line 35
    .line 36
    :cond_2
    move-object/from16 v3, p1

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v3, v12, 0x30

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    move-object/from16 v3, p1

    .line 44
    .line 45
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_4

    .line 50
    .line 51
    const/16 v4, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v4, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v4

    .line 57
    :goto_3
    and-int/lit8 v4, p9, 0x4

    .line 58
    .line 59
    if-eqz v4, :cond_6

    .line 60
    .line 61
    or-int/lit16 v0, v0, 0x180

    .line 62
    .line 63
    :cond_5
    move/from16 v5, p2

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v5, v12, 0x180

    .line 67
    .line 68
    if-nez v5, :cond_5

    .line 69
    .line 70
    move/from16 v5, p2

    .line 71
    .line 72
    invoke-virtual {v13, v5}, Lz0/q;->c(Z)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_7

    .line 77
    .line 78
    const/16 v6, 0x100

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v6, 0x80

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v6

    .line 84
    :goto_5
    and-int/lit8 v6, p9, 0x8

    .line 85
    .line 86
    if-eqz v6, :cond_9

    .line 87
    .line 88
    or-int/lit16 v0, v0, 0xc00

    .line 89
    .line 90
    :cond_8
    move/from16 v7, p3

    .line 91
    .line 92
    goto :goto_7

    .line 93
    :cond_9
    and-int/lit16 v7, v12, 0xc00

    .line 94
    .line 95
    if-nez v7, :cond_8

    .line 96
    .line 97
    move/from16 v7, p3

    .line 98
    .line 99
    invoke-virtual {v13, v7}, Lz0/q;->c(Z)Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_a

    .line 104
    .line 105
    const/16 v8, 0x800

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_a
    const/16 v8, 0x400

    .line 109
    .line 110
    :goto_6
    or-int/2addr v0, v8

    .line 111
    :goto_7
    and-int/lit8 v8, p9, 0x10

    .line 112
    .line 113
    if-eqz v8, :cond_c

    .line 114
    .line 115
    or-int/lit16 v0, v0, 0x6000

    .line 116
    .line 117
    :cond_b
    move/from16 v9, p4

    .line 118
    .line 119
    goto :goto_9

    .line 120
    :cond_c
    and-int/lit16 v9, v12, 0x6000

    .line 121
    .line 122
    if-nez v9, :cond_b

    .line 123
    .line 124
    move/from16 v9, p4

    .line 125
    .line 126
    invoke-virtual {v13, v9}, Lz0/q;->d(F)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_d

    .line 131
    .line 132
    const/16 v10, 0x4000

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const/16 v10, 0x2000

    .line 136
    .line 137
    :goto_8
    or-int/2addr v0, v10

    .line 138
    :goto_9
    and-int/lit8 v10, p9, 0x20

    .line 139
    .line 140
    const/high16 v11, 0x30000

    .line 141
    .line 142
    if-eqz v10, :cond_f

    .line 143
    .line 144
    or-int/2addr v0, v11

    .line 145
    :cond_e
    move-object/from16 v11, p5

    .line 146
    .line 147
    goto :goto_b

    .line 148
    :cond_f
    and-int/2addr v11, v12

    .line 149
    if-nez v11, :cond_e

    .line 150
    .line 151
    move-object/from16 v11, p5

    .line 152
    .line 153
    invoke-virtual {v13, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    if-eqz v14, :cond_10

    .line 158
    .line 159
    const/high16 v14, 0x20000

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_10
    const/high16 v14, 0x10000

    .line 163
    .line 164
    :goto_a
    or-int/2addr v0, v14

    .line 165
    :goto_b
    const/high16 v14, 0x180000

    .line 166
    .line 167
    and-int/2addr v14, v12

    .line 168
    if-nez v14, :cond_12

    .line 169
    .line 170
    move-object/from16 v14, p6

    .line 171
    .line 172
    invoke-virtual {v13, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    if-eqz v15, :cond_11

    .line 177
    .line 178
    const/high16 v15, 0x100000

    .line 179
    .line 180
    goto :goto_c

    .line 181
    :cond_11
    const/high16 v15, 0x80000

    .line 182
    .line 183
    :goto_c
    or-int/2addr v0, v15

    .line 184
    goto :goto_d

    .line 185
    :cond_12
    move-object/from16 v14, p6

    .line 186
    .line 187
    :goto_d
    const v15, 0x92493

    .line 188
    .line 189
    .line 190
    and-int/2addr v0, v15

    .line 191
    const v15, 0x92492

    .line 192
    .line 193
    .line 194
    if-ne v0, v15, :cond_14

    .line 195
    .line 196
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_13

    .line 201
    .line 202
    goto :goto_e

    .line 203
    :cond_13
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 204
    .line 205
    .line 206
    move-object v2, v3

    .line 207
    move v3, v5

    .line 208
    move v4, v7

    .line 209
    move v5, v9

    .line 210
    move-object v6, v11

    .line 211
    goto/16 :goto_14

    .line 212
    .line 213
    :cond_14
    :goto_e
    const/4 v0, 0x0

    .line 214
    if-eqz v2, :cond_15

    .line 215
    .line 216
    move-object v3, v0

    .line 217
    :cond_15
    if-eqz v4, :cond_16

    .line 218
    .line 219
    const/4 v5, 0x1

    .line 220
    :cond_16
    if-eqz v6, :cond_17

    .line 221
    .line 222
    const/4 v6, 0x1

    .line 223
    goto :goto_f

    .line 224
    :cond_17
    move v6, v7

    .line 225
    :goto_f
    if-eqz v8, :cond_18

    .line 226
    .line 227
    sget v2, Loc/b;->r:F

    .line 228
    .line 229
    move v8, v2

    .line 230
    goto :goto_10

    .line 231
    :cond_18
    move v8, v9

    .line 232
    :goto_10
    if-eqz v10, :cond_19

    .line 233
    .line 234
    move-object v7, v0

    .line 235
    goto :goto_11

    .line 236
    :cond_19
    move-object v7, v11

    .line 237
    :goto_11
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 238
    .line 239
    invoke-virtual {v13, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    check-cast v0, Landroid/content/Context;

    .line 244
    .line 245
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 246
    .line 247
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    sget-object v2, Lmc/O;->o:LQj/l0;

    .line 251
    .line 252
    invoke-static {v2, v13}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    sget-object v2, Lmc/O;->k:LQj/l0;

    .line 257
    .line 258
    invoke-static {v2, v13}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    sget-object v9, Lmc/O;->m:LQj/l0;

    .line 263
    .line 264
    invoke-static {v9, v13}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 265
    .line 266
    .line 267
    move-result-object v9

    .line 268
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    check-cast v10, Ljava/lang/Boolean;

    .line 273
    .line 274
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 275
    .line 276
    .line 277
    move-result v10

    .line 278
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v11

    .line 282
    check-cast v11, Ljava/lang/Boolean;

    .line 283
    .line 284
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 285
    .line 286
    .line 287
    move-result v11

    .line 288
    const v15, 0x3b397d76

    .line 289
    .line 290
    .line 291
    invoke-virtual {v13, v15}, Lz0/q;->P(I)V

    .line 292
    .line 293
    .line 294
    if-eqz v10, :cond_1a

    .line 295
    .line 296
    if-eqz v1, :cond_1a

    .line 297
    .line 298
    sget-object v10, Loc/a;->b:Lf3/b;

    .line 299
    .line 300
    :goto_12
    move-object v15, v10

    .line 301
    goto :goto_13

    .line 302
    :cond_1a
    if-eqz v11, :cond_1b

    .line 303
    .line 304
    sget-object v10, LX2/j;->e:Lz0/E1;

    .line 305
    .line 306
    invoke-virtual {v13, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    check-cast v10, Lf3/a;

    .line 311
    .line 312
    goto :goto_12

    .line 313
    :cond_1b
    sget-object v10, Loc/a;->a:Lf3/b;

    .line 314
    .line 315
    goto :goto_12

    .line 316
    :goto_13
    const/4 v10, 0x0

    .line 317
    invoke-virtual {v13, v10}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    move-object v1, v0

    .line 321
    new-instance v0, Lpc/k;

    .line 322
    .line 323
    move-object v10, v3

    .line 324
    move-object v3, v9

    .line 325
    move-object v11, v14

    .line 326
    move v9, v5

    .line 327
    move-object v5, v2

    .line 328
    move/from16 v2, p0

    .line 329
    .line 330
    invoke-direct/range {v0 .. v11}, Lpc/k;-><init>(Landroid/content/Context;ZLz0/t0;Lz0/t0;Lz0/t0;ZLjava/lang/String;FZLjava/lang/String;LH0/h;)V

    .line 331
    .line 332
    .line 333
    const v1, -0x5a5b3b07

    .line 334
    .line 335
    .line 336
    const/4 v2, 0x1

    .line 337
    invoke-static {v1, v2, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    const/16 v1, 0x30

    .line 342
    .line 343
    invoke-static {v15, v0, v13, v1}, LH1/n;->d(Lf3/a;LH0/h;Lz0/n;I)V

    .line 344
    .line 345
    .line 346
    move v4, v6

    .line 347
    move-object v6, v7

    .line 348
    move v5, v8

    .line 349
    move v3, v9

    .line 350
    move-object v2, v10

    .line 351
    :goto_14
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 352
    .line 353
    .line 354
    move-result-object v10

    .line 355
    if-eqz v10, :cond_1c

    .line 356
    .line 357
    new-instance v0, Lpc/d;

    .line 358
    .line 359
    move/from16 v1, p0

    .line 360
    .line 361
    move-object/from16 v7, p6

    .line 362
    .line 363
    move/from16 v9, p9

    .line 364
    .line 365
    move v8, v12

    .line 366
    invoke-direct/range {v0 .. v9}, Lpc/d;-><init>(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;II)V

    .line 367
    .line 368
    .line 369
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 370
    .line 371
    :cond_1c
    return-void
.end method

.method public static final b(ZLz0/n;)LX2/f;
    .locals 2

    .line 1
    const v0, -0x68ac91e2

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lmc/O;->o:LQj/l0;

    .line 13
    .line 14
    invoke-static {v0, p1}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lmc/O;->m:LQj/l0;

    .line 19
    .line 20
    invoke-static {v1, p1}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    :goto_0
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    if-nez p0, :cond_1

    .line 54
    .line 55
    sget-object p0, LX2/j;->e:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lf3/a;

    .line 62
    .line 63
    iget-object p0, p0, Lf3/a;->e:Lm3/a;

    .line 64
    .line 65
    new-instance v0, LX2/f;

    .line 66
    .line 67
    new-instance v1, LX2/F;

    .line 68
    .line 69
    invoke-direct {v1, p0}, LX2/F;-><init>(Lm3/a;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {v0, v1}, LX2/f;-><init>(LX2/F;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/4 v0, 0x0

    .line 77
    :goto_1
    invoke-interface {p1}, Lz0/n;->J()V

    .line 78
    .line 79
    .line 80
    return-object v0
.end method
