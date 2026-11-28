.class public final La9/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;ZILoi/a;Lz0/n;II)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZI",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v7, p5

    .line 6
    .line 7
    const-string v1, "title"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "onClick"

    .line 13
    .line 14
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v1, 0x17a3eca9

    .line 18
    .line 19
    .line 20
    move-object/from16 v2, p4

    .line 21
    .line 22
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    and-int/lit8 v1, v7, 0x6

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x2

    .line 39
    :goto_0
    or-int/2addr v1, v7

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v1, v7

    .line 42
    :goto_1
    and-int/lit8 v2, p6, 0x2

    .line 43
    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x30

    .line 47
    .line 48
    :cond_2
    move/from16 v3, p1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    and-int/lit8 v3, v7, 0x30

    .line 52
    .line 53
    if-nez v3, :cond_2

    .line 54
    .line 55
    move/from16 v3, p1

    .line 56
    .line 57
    invoke-virtual {v8, v3}, Lz0/q;->c(Z)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    const/16 v5, 0x20

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    const/16 v5, 0x10

    .line 67
    .line 68
    :goto_2
    or-int/2addr v1, v5

    .line 69
    :goto_3
    and-int/lit16 v5, v7, 0x180

    .line 70
    .line 71
    if-nez v5, :cond_7

    .line 72
    .line 73
    and-int/lit8 v5, p6, 0x4

    .line 74
    .line 75
    if-nez v5, :cond_5

    .line 76
    .line 77
    move/from16 v5, p2

    .line 78
    .line 79
    invoke-virtual {v8, v5}, Lz0/q;->e(I)Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_6

    .line 84
    .line 85
    const/16 v6, 0x100

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_5
    move/from16 v5, p2

    .line 89
    .line 90
    :cond_6
    const/16 v6, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v1, v6

    .line 93
    goto :goto_5

    .line 94
    :cond_7
    move/from16 v5, p2

    .line 95
    .line 96
    :goto_5
    and-int/lit16 v6, v7, 0xc00

    .line 97
    .line 98
    if-nez v6, :cond_9

    .line 99
    .line 100
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_8

    .line 105
    .line 106
    const/16 v6, 0x800

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_8
    const/16 v6, 0x400

    .line 110
    .line 111
    :goto_6
    or-int/2addr v1, v6

    .line 112
    :cond_9
    and-int/lit16 v6, v1, 0x493

    .line 113
    .line 114
    const/16 v9, 0x492

    .line 115
    .line 116
    if-ne v6, v9, :cond_b

    .line 117
    .line 118
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-nez v6, :cond_a

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_a
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 126
    .line 127
    .line 128
    move v2, v3

    .line 129
    move v3, v5

    .line 130
    move-object/from16 v21, v8

    .line 131
    .line 132
    goto/16 :goto_c

    .line 133
    .line 134
    :cond_b
    :goto_7
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 135
    .line 136
    .line 137
    and-int/lit8 v6, v7, 0x1

    .line 138
    .line 139
    const/4 v9, 0x1

    .line 140
    if-eqz v6, :cond_e

    .line 141
    .line 142
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-eqz v6, :cond_c

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_c
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 150
    .line 151
    .line 152
    and-int/lit8 v2, p6, 0x4

    .line 153
    .line 154
    if-eqz v2, :cond_d

    .line 155
    .line 156
    and-int/lit16 v1, v1, -0x381

    .line 157
    .line 158
    :cond_d
    move v11, v1

    .line 159
    move/from16 v25, v3

    .line 160
    .line 161
    move v10, v5

    .line 162
    goto :goto_9

    .line 163
    :cond_e
    :goto_8
    if-eqz v2, :cond_f

    .line 164
    .line 165
    move v3, v9

    .line 166
    :cond_f
    and-int/lit8 v2, p6, 0x4

    .line 167
    .line 168
    if-eqz v2, :cond_d

    .line 169
    .line 170
    and-int/lit16 v1, v1, -0x381

    .line 171
    .line 172
    const/4 v2, 0x3

    .line 173
    move v11, v1

    .line 174
    move v10, v2

    .line 175
    move/from16 v25, v3

    .line 176
    .line 177
    :goto_9
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 178
    .line 179
    .line 180
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 181
    .line 182
    const/high16 v2, 0x3f800000    # 1.0f

    .line 183
    .line 184
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    const v2, 0x7f0700e6

    .line 189
    .line 190
    .line 191
    invoke-static {v8, v2}, LE1/M;->f(Lz0/n;I)F

    .line 192
    .line 193
    .line 194
    move-result v14

    .line 195
    const/4 v15, 0x0

    .line 196
    const/16 v16, 0x0

    .line 197
    .line 198
    const/4 v13, 0x0

    .line 199
    const/16 v17, 0xd

    .line 200
    .line 201
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 206
    .line 207
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    check-cast v3, Lbc/f;

    .line 212
    .line 213
    iget-object v3, v3, Lbc/f;->i:La0/g;

    .line 214
    .line 215
    invoke-static {v2, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    if-eqz v25, :cond_10

    .line 220
    .line 221
    const/4 v3, 0x0

    .line 222
    const/4 v4, 0x0

    .line 223
    const/4 v2, 0x0

    .line 224
    const/16 v6, 0xf

    .line 225
    .line 226
    move-object/from16 v5, p3

    .line 227
    .line 228
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    :cond_10
    invoke-interface {v12, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    const v2, 0x7f070586

    .line 237
    .line 238
    .line 239
    invoke-static {v8, v2}, LE1/M;->f(Lz0/n;I)F

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    const/4 v3, 0x0

    .line 244
    invoke-static {v1, v3, v2, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 249
    .line 250
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    check-cast v2, Lbc/g;

    .line 255
    .line 256
    iget-object v2, v2, Lbc/g;->n:Lg8/a;

    .line 257
    .line 258
    invoke-virtual {v2, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 259
    .line 260
    .line 261
    move-result-object v20

    .line 262
    const/4 v2, 0x0

    .line 263
    if-eqz v25, :cond_11

    .line 264
    .line 265
    const v3, 0x3658c473

    .line 266
    .line 267
    .line 268
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 269
    .line 270
    .line 271
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 272
    .line 273
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    check-cast v3, Lbc/a;

    .line 278
    .line 279
    iget-wide v3, v3, Lbc/a;->J:J

    .line 280
    .line 281
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 282
    .line 283
    .line 284
    :goto_a
    move-wide v2, v3

    .line 285
    goto :goto_b

    .line 286
    :cond_11
    const v3, 0x3659c4ce

    .line 287
    .line 288
    .line 289
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 290
    .line 291
    .line 292
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 293
    .line 294
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    check-cast v3, Lbc/a;

    .line 299
    .line 300
    iget-wide v3, v3, Lbc/a;->C:J

    .line 301
    .line 302
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 303
    .line 304
    .line 305
    goto :goto_a

    .line 306
    :goto_b
    new-instance v12, LK1/h;

    .line 307
    .line 308
    invoke-direct {v12, v10}, LK1/h;-><init>(I)V

    .line 309
    .line 310
    .line 311
    and-int/lit8 v22, v11, 0xe

    .line 312
    .line 313
    shr-int/lit8 v4, v11, 0x6

    .line 314
    .line 315
    and-int/lit8 v23, v4, 0xe

    .line 316
    .line 317
    const/16 v18, 0x0

    .line 318
    .line 319
    const/16 v19, 0x0

    .line 320
    .line 321
    const-wide/16 v4, 0x0

    .line 322
    .line 323
    const/4 v6, 0x0

    .line 324
    const/4 v7, 0x0

    .line 325
    move-object/from16 v21, v8

    .line 326
    .line 327
    const/4 v8, 0x0

    .line 328
    move v11, v10

    .line 329
    const-wide/16 v9, 0x0

    .line 330
    .line 331
    move v13, v11

    .line 332
    const/4 v11, 0x0

    .line 333
    move v15, v13

    .line 334
    const-wide/16 v13, 0x0

    .line 335
    .line 336
    move/from16 v16, v15

    .line 337
    .line 338
    const/4 v15, 0x0

    .line 339
    move/from16 v17, v16

    .line 340
    .line 341
    const/16 v16, 0x0

    .line 342
    .line 343
    move/from16 v24, v17

    .line 344
    .line 345
    const/16 v17, 0x0

    .line 346
    .line 347
    move/from16 v26, v24

    .line 348
    .line 349
    const v24, 0x1fbf8

    .line 350
    .line 351
    .line 352
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 353
    .line 354
    .line 355
    move/from16 v2, v25

    .line 356
    .line 357
    move/from16 v3, v26

    .line 358
    .line 359
    :goto_c
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    if-eqz v7, :cond_12

    .line 364
    .line 365
    new-instance v0, La9/n;

    .line 366
    .line 367
    move-object/from16 v1, p0

    .line 368
    .line 369
    move-object/from16 v4, p3

    .line 370
    .line 371
    move/from16 v5, p5

    .line 372
    .line 373
    move/from16 v6, p6

    .line 374
    .line 375
    invoke-direct/range {v0 .. v6}, La9/n;-><init>(Ljava/lang/String;ZILoi/a;II)V

    .line 376
    .line 377
    .line 378
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 379
    .line 380
    :cond_12
    return-void
.end method
