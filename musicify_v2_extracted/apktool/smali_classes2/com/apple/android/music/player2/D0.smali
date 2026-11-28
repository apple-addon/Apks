.class public final Lcom/apple/android/music/player2/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZLoi/a;Lcom/apple/android/music/player2/H$a;ZLz0/n;II)V
    .locals 18

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v0, p6

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    const-string v2, "onClick"

    .line 9
    .line 10
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v2, 0xaebd399

    .line 14
    .line 15
    .line 16
    move-object/from16 v5, p5

    .line 17
    .line 18
    invoke-interface {v5, v2}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object/from16 v10, p0

    .line 23
    .line 24
    invoke-virtual {v2, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    const/4 v5, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v5, v1

    .line 33
    :goto_0
    or-int/2addr v5, v0

    .line 34
    invoke-virtual {v2, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    const/16 v7, 0x100

    .line 39
    .line 40
    if-eqz v6, :cond_1

    .line 41
    .line 42
    move v6, v7

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v6, 0x80

    .line 45
    .line 46
    :goto_1
    or-int/2addr v5, v6

    .line 47
    invoke-virtual {v2, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_2

    .line 52
    .line 53
    const/16 v6, 0x800

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v6, 0x400

    .line 57
    .line 58
    :goto_2
    or-int/2addr v5, v6

    .line 59
    and-int/lit8 v6, p7, 0x10

    .line 60
    .line 61
    if-eqz v6, :cond_4

    .line 62
    .line 63
    or-int/lit16 v5, v5, 0x6000

    .line 64
    .line 65
    :cond_3
    move/from16 v8, p4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    and-int/lit16 v8, v0, 0x6000

    .line 69
    .line 70
    if-nez v8, :cond_3

    .line 71
    .line 72
    move/from16 v8, p4

    .line 73
    .line 74
    invoke-virtual {v2, v8}, Lz0/q;->c(Z)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_5

    .line 79
    .line 80
    const/16 v9, 0x4000

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    const/16 v9, 0x2000

    .line 84
    .line 85
    :goto_3
    or-int/2addr v5, v9

    .line 86
    :goto_4
    const/high16 v9, 0x30000

    .line 87
    .line 88
    or-int v11, v5, v9

    .line 89
    .line 90
    const v5, 0x12493

    .line 91
    .line 92
    .line 93
    and-int/2addr v5, v11

    .line 94
    const v9, 0x12492

    .line 95
    .line 96
    .line 97
    if-ne v5, v9, :cond_7

    .line 98
    .line 99
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-nez v5, :cond_6

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_6
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    move-object v9, v2

    .line 110
    move v5, v8

    .line 111
    goto/16 :goto_b

    .line 112
    .line 113
    :cond_7
    :goto_5
    if-eqz v6, :cond_8

    .line 114
    .line 115
    const/4 v13, 0x1

    .line 116
    goto :goto_6

    .line 117
    :cond_8
    move v13, v8

    .line 118
    :goto_6
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 123
    .line 124
    if-ne v5, v6, :cond_9

    .line 125
    .line 126
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 127
    .line 128
    invoke-virtual {v2}, Lz0/q;->p()Lei/e;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-static {v5, v2}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    :cond_9
    check-cast v5, LNj/G;

    .line 137
    .line 138
    const v8, 0x11bff880

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v8}, Lz0/q;->P(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    if-ne v8, v6, :cond_a

    .line 149
    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-static {v8}, LI/e;->a(F)LI/c;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-virtual {v2, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_a
    check-cast v8, LI/c;

    .line 159
    .line 160
    const/4 v9, 0x0

    .line 161
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    .line 162
    .line 163
    .line 164
    const v14, 0x11c00040

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v14}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v14

    .line 174
    invoke-virtual {v2, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    or-int/2addr v14, v15

    .line 179
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v15

    .line 183
    if-nez v14, :cond_c

    .line 184
    .line 185
    if-ne v15, v6, :cond_b

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_b
    move/from16 v14, p1

    .line 189
    .line 190
    goto :goto_8

    .line 191
    :cond_c
    :goto_7
    new-instance v15, Lcom/apple/android/music/player2/x0;

    .line 192
    .line 193
    move/from16 v14, p1

    .line 194
    .line 195
    invoke-direct {v15, v5, v8, v14}, Lcom/apple/android/music/player2/x0;-><init>(LNj/G;LI/c;Z)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :goto_8
    check-cast v15, Loi/a;

    .line 202
    .line 203
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    .line 204
    .line 205
    .line 206
    const v5, 0x11c02420

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 210
    .line 211
    .line 212
    const/4 v5, 0x0

    .line 213
    invoke-virtual {v2, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v16

    .line 217
    invoke-virtual {v2, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v17

    .line 221
    or-int v16, v16, v17

    .line 222
    .line 223
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    if-nez v16, :cond_d

    .line 228
    .line 229
    if-ne v12, v6, :cond_e

    .line 230
    .line 231
    :cond_d
    new-instance v12, Lcom/apple/android/music/player2/z0;

    .line 232
    .line 233
    invoke-direct {v12, v15, v5}, Lcom/apple/android/music/player2/z0;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    :cond_e
    check-cast v12, Loi/p;

    .line 240
    .line 241
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    .line 242
    .line 243
    .line 244
    invoke-static {v5, v12, v2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 245
    .line 246
    .line 247
    if-eqz v13, :cond_f

    .line 248
    .line 249
    iget-wide v9, v4, Lcom/apple/android/music/player2/H$a;->c:J

    .line 250
    .line 251
    goto :goto_9

    .line 252
    :cond_f
    iget-wide v9, v4, Lcom/apple/android/music/player2/H$a;->d:J

    .line 253
    .line 254
    :goto_9
    const v5, 0x11c04a44

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 258
    .line 259
    .line 260
    and-int/lit16 v5, v11, 0x380

    .line 261
    .line 262
    if-ne v5, v7, :cond_10

    .line 263
    .line 264
    const/4 v5, 0x1

    .line 265
    goto :goto_a

    .line 266
    :cond_10
    const/4 v5, 0x0

    .line 267
    :goto_a
    invoke-virtual {v2, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v7

    .line 271
    or-int/2addr v5, v7

    .line 272
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    if-nez v5, :cond_11

    .line 277
    .line 278
    if-ne v7, v6, :cond_12

    .line 279
    .line 280
    :cond_11
    new-instance v7, LRb/F;

    .line 281
    .line 282
    invoke-direct {v7, v3, v1, v15}, LRb/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v2, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    :cond_12
    move-object v1, v7

    .line 289
    check-cast v1, Loi/a;

    .line 290
    .line 291
    const/4 v5, 0x0

    .line 292
    invoke-virtual {v2, v5}, Lz0/q;->Y(Z)V

    .line 293
    .line 294
    .line 295
    new-instance v4, Lcom/apple/android/music/player2/B0;

    .line 296
    .line 297
    move-object/from16 v7, p3

    .line 298
    .line 299
    move-object v6, v8

    .line 300
    move-wide v8, v9

    .line 301
    move v5, v14

    .line 302
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/player2/B0;-><init>(ZLI/c;Lcom/apple/android/music/player2/H$a;J)V

    .line 303
    .line 304
    .line 305
    const v5, -0x1bff48

    .line 306
    .line 307
    .line 308
    const/4 v6, 0x1

    .line 309
    invoke-static {v5, v6, v4, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 310
    .line 311
    .line 312
    move-result-object v8

    .line 313
    and-int/lit8 v4, v11, 0xe

    .line 314
    .line 315
    or-int/lit16 v4, v4, 0x6000

    .line 316
    .line 317
    shr-int/lit8 v5, v11, 0x6

    .line 318
    .line 319
    and-int/lit8 v5, v5, 0x70

    .line 320
    .line 321
    or-int/2addr v4, v5

    .line 322
    shr-int/lit8 v5, v11, 0x3

    .line 323
    .line 324
    and-int/lit16 v5, v5, 0x1c00

    .line 325
    .line 326
    or-int v10, v4, v5

    .line 327
    .line 328
    move-object/from16 v4, p0

    .line 329
    .line 330
    move-object/from16 v5, p3

    .line 331
    .line 332
    move-object v6, v1

    .line 333
    move-object v9, v2

    .line 334
    move v7, v13

    .line 335
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/player2/G;->b(LO0/i;Lcom/apple/android/music/player2/H$a;Loi/a;ZLH0/h;Lz0/n;I)V

    .line 336
    .line 337
    .line 338
    move v5, v7

    .line 339
    :goto_b
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    if-eqz v8, :cond_13

    .line 344
    .line 345
    new-instance v0, Lcom/apple/android/music/player2/y0;

    .line 346
    .line 347
    move-object/from16 v1, p0

    .line 348
    .line 349
    move/from16 v2, p1

    .line 350
    .line 351
    move-object/from16 v4, p3

    .line 352
    .line 353
    move/from16 v6, p6

    .line 354
    .line 355
    move/from16 v7, p7

    .line 356
    .line 357
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/player2/y0;-><init>(LO0/i;ZLoi/a;Lcom/apple/android/music/player2/H$a;ZII)V

    .line 358
    .line 359
    .line 360
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 361
    .line 362
    :cond_13
    return-void
.end method
