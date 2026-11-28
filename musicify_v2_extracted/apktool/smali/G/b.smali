.class public LG/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/J;


# static fields
.field public static final synthetic a:I


# direct methods
.method public static final b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V
    .locals 18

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
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move/from16 v7, p7

    .line 12
    .line 13
    const-string v0, "id"

    .line 14
    .line 15
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "debugLabel"

    .line 19
    .line 20
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "logImpression"

    .line 24
    .line 25
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x2afc54fa

    .line 29
    .line 30
    .line 31
    move-object/from16 v3, p6

    .line 32
    .line 33
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    and-int/lit8 v0, v7, 0x6

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    const/4 v0, 0x4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v0, 0x2

    .line 50
    :goto_0
    or-int/2addr v0, v7

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move v0, v7

    .line 53
    :goto_1
    and-int/lit8 v3, v7, 0x30

    .line 54
    .line 55
    const/16 v9, 0x20

    .line 56
    .line 57
    if-nez v3, :cond_3

    .line 58
    .line 59
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    move v3, v9

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/16 v3, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v0, v3

    .line 70
    :cond_3
    and-int/lit16 v3, v7, 0x180

    .line 71
    .line 72
    if-nez v3, :cond_5

    .line 73
    .line 74
    invoke-virtual {v8, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    const/16 v3, 0x100

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_4
    const/16 v3, 0x80

    .line 84
    .line 85
    :goto_3
    or-int/2addr v0, v3

    .line 86
    :cond_5
    and-int/lit16 v3, v7, 0xc00

    .line 87
    .line 88
    const/16 v10, 0x800

    .line 89
    .line 90
    if-nez v3, :cond_7

    .line 91
    .line 92
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_6

    .line 97
    .line 98
    move v3, v10

    .line 99
    goto :goto_4

    .line 100
    :cond_6
    const/16 v3, 0x400

    .line 101
    .line 102
    :goto_4
    or-int/2addr v0, v3

    .line 103
    :cond_7
    and-int/lit16 v3, v7, 0x6000

    .line 104
    .line 105
    const/16 v11, 0x4000

    .line 106
    .line 107
    if-nez v3, :cond_9

    .line 108
    .line 109
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_8

    .line 114
    .line 115
    move v3, v11

    .line 116
    goto :goto_5

    .line 117
    :cond_8
    const/16 v3, 0x2000

    .line 118
    .line 119
    :goto_5
    or-int/2addr v0, v3

    .line 120
    :cond_9
    const/high16 v3, 0x30000

    .line 121
    .line 122
    and-int v12, v7, v3

    .line 123
    .line 124
    if-nez v12, :cond_c

    .line 125
    .line 126
    and-int/lit8 v12, p8, 0x20

    .line 127
    .line 128
    if-nez v12, :cond_a

    .line 129
    .line 130
    move-object/from16 v12, p5

    .line 131
    .line 132
    invoke-virtual {v8, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    if-eqz v14, :cond_b

    .line 137
    .line 138
    const/high16 v14, 0x20000

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :cond_a
    move-object/from16 v12, p5

    .line 142
    .line 143
    :cond_b
    const/high16 v14, 0x10000

    .line 144
    .line 145
    :goto_6
    or-int/2addr v0, v14

    .line 146
    goto :goto_7

    .line 147
    :cond_c
    move-object/from16 v12, p5

    .line 148
    .line 149
    :goto_7
    const v14, 0x12493

    .line 150
    .line 151
    .line 152
    and-int/2addr v14, v0

    .line 153
    const v15, 0x12492

    .line 154
    .line 155
    .line 156
    if-ne v14, v15, :cond_e

    .line 157
    .line 158
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    if-nez v14, :cond_d

    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_d
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 166
    .line 167
    .line 168
    move-object v6, v12

    .line 169
    goto/16 :goto_13

    .line 170
    .line 171
    :cond_e
    :goto_8
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 172
    .line 173
    .line 174
    and-int/lit8 v14, v7, 0x1

    .line 175
    .line 176
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 177
    .line 178
    const/16 v16, 0x1

    .line 179
    .line 180
    const/4 v13, 0x0

    .line 181
    const v17, -0x70001

    .line 182
    .line 183
    .line 184
    if-eqz v14, :cond_10

    .line 185
    .line 186
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 187
    .line 188
    .line 189
    move-result v14

    .line 190
    if-eqz v14, :cond_f

    .line 191
    .line 192
    goto :goto_a

    .line 193
    :cond_f
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 194
    .line 195
    .line 196
    and-int/lit8 v14, p8, 0x20

    .line 197
    .line 198
    if-eqz v14, :cond_14

    .line 199
    .line 200
    :goto_9
    and-int v0, v0, v17

    .line 201
    .line 202
    goto :goto_c

    .line 203
    :cond_10
    :goto_a
    and-int/lit8 v14, p8, 0x20

    .line 204
    .line 205
    if-eqz v14, :cond_14

    .line 206
    .line 207
    const v12, 0x4776ecf2

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8, v12}, Lz0/q;->P(I)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    and-int/lit8 v14, v0, 0x70

    .line 218
    .line 219
    if-ne v14, v9, :cond_11

    .line 220
    .line 221
    move/from16 v14, v16

    .line 222
    .line 223
    goto :goto_b

    .line 224
    :cond_11
    move v14, v13

    .line 225
    :goto_b
    or-int/2addr v12, v14

    .line 226
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    if-nez v12, :cond_12

    .line 231
    .line 232
    if-ne v14, v15, :cond_13

    .line 233
    .line 234
    :cond_12
    new-instance v14, LRb/r;

    .line 235
    .line 236
    const/4 v12, 0x0

    .line 237
    invoke-direct {v14, v1, v12, v2}, LRb/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v8, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    :cond_13
    move-object v12, v14

    .line 244
    check-cast v12, Loi/a;

    .line 245
    .line 246
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 247
    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_14
    :goto_c
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 251
    .line 252
    .line 253
    if-eqz v1, :cond_15

    .line 254
    .line 255
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 256
    .line 257
    .line 258
    move-result v14

    .line 259
    if-eqz v14, :cond_16

    .line 260
    .line 261
    :cond_15
    move-object v5, v12

    .line 262
    goto/16 :goto_14

    .line 263
    .line 264
    :cond_16
    const v14, 0x4777026d

    .line 265
    .line 266
    .line 267
    invoke-virtual {v8, v14}, Lz0/q;->P(I)V

    .line 268
    .line 269
    .line 270
    and-int/lit16 v14, v0, 0x1c00

    .line 271
    .line 272
    if-ne v14, v10, :cond_17

    .line 273
    .line 274
    move/from16 v10, v16

    .line 275
    .line 276
    goto :goto_d

    .line 277
    :cond_17
    move v10, v13

    .line 278
    :goto_d
    and-int/lit8 v14, v0, 0x70

    .line 279
    .line 280
    if-ne v14, v9, :cond_18

    .line 281
    .line 282
    move/from16 v9, v16

    .line 283
    .line 284
    goto :goto_e

    .line 285
    :cond_18
    move v9, v13

    .line 286
    :goto_e
    or-int/2addr v9, v10

    .line 287
    const v10, 0xe000

    .line 288
    .line 289
    .line 290
    and-int/2addr v10, v0

    .line 291
    if-ne v10, v11, :cond_19

    .line 292
    .line 293
    move/from16 v10, v16

    .line 294
    .line 295
    goto :goto_f

    .line 296
    :cond_19
    move v10, v13

    .line 297
    :goto_f
    or-int/2addr v9, v10

    .line 298
    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v10

    .line 302
    or-int/2addr v9, v10

    .line 303
    const/high16 v10, 0x70000

    .line 304
    .line 305
    and-int/2addr v10, v0

    .line 306
    xor-int/2addr v10, v3

    .line 307
    const/high16 v11, 0x20000

    .line 308
    .line 309
    if-le v10, v11, :cond_1a

    .line 310
    .line 311
    invoke-virtual {v8, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v10

    .line 315
    if-nez v10, :cond_1c

    .line 316
    .line 317
    :cond_1a
    and-int/2addr v0, v3

    .line 318
    if-ne v0, v11, :cond_1b

    .line 319
    .line 320
    goto :goto_10

    .line 321
    :cond_1b
    move/from16 v16, v13

    .line 322
    .line 323
    :cond_1c
    :goto_10
    or-int v0, v9, v16

    .line 324
    .line 325
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    if-nez v0, :cond_1e

    .line 330
    .line 331
    if-ne v3, v15, :cond_1d

    .line 332
    .line 333
    goto :goto_11

    .line 334
    :cond_1d
    move-object v5, v12

    .line 335
    goto :goto_12

    .line 336
    :cond_1e
    :goto_11
    new-instance v0, LRb/t;

    .line 337
    .line 338
    move-object v3, v4

    .line 339
    move-object v4, v1

    .line 340
    move-object v1, v3

    .line 341
    move-object v3, v5

    .line 342
    move-object v5, v12

    .line 343
    invoke-direct/range {v0 .. v5}, LRb/t;-><init>(Loi/a;Ljava/lang/String;Loi/a;LN8/d;Loi/a;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    move-object v3, v0

    .line 350
    :goto_12
    check-cast v3, Loi/l;

    .line 351
    .line 352
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 353
    .line 354
    .line 355
    invoke-static {v2, v6, v3, v8}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    move-object v6, v5

    .line 359
    :goto_13
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 360
    .line 361
    .line 362
    move-result-object v9

    .line 363
    if-eqz v9, :cond_1f

    .line 364
    .line 365
    new-instance v0, LRb/u;

    .line 366
    .line 367
    move-object/from16 v1, p0

    .line 368
    .line 369
    move-object/from16 v3, p2

    .line 370
    .line 371
    move-object/from16 v4, p3

    .line 372
    .line 373
    move-object/from16 v5, p4

    .line 374
    .line 375
    move/from16 v8, p8

    .line 376
    .line 377
    invoke-direct/range {v0 .. v8}, LRb/u;-><init>(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;II)V

    .line 378
    .line 379
    .line 380
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 381
    .line 382
    return-void

    .line 383
    :goto_14
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    if-eqz v9, :cond_1f

    .line 388
    .line 389
    new-instance v0, LRb/s;

    .line 390
    .line 391
    move-object/from16 v1, p0

    .line 392
    .line 393
    move-object/from16 v2, p1

    .line 394
    .line 395
    move-object/from16 v3, p2

    .line 396
    .line 397
    move-object/from16 v4, p3

    .line 398
    .line 399
    move/from16 v7, p7

    .line 400
    .line 401
    move/from16 v8, p8

    .line 402
    .line 403
    move-object v6, v5

    .line 404
    move-object/from16 v5, p4

    .line 405
    .line 406
    invoke-direct/range {v0 .. v8}, LRb/s;-><init>(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;II)V

    .line 407
    .line 408
    .line 409
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 410
    .line 411
    :cond_1f
    return-void
.end method

.method public static final c(Lmk/a;Lmk/c;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lmk/d;->i:Ljava/util/logging/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lmk/c;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p1, 0x20

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, "%-22s"

    .line 28
    .line 29
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, ": "

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lmk/a;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {v0, p0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static final d(Ljava/util/Collection;Lgi/i;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v1, LNj/c;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    new-array v3, v2, [LNj/N;

    .line 15
    .line 16
    invoke-interface {p0, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, [LNj/N;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LNj/c;-><init>([LNj/N;)V

    .line 23
    .line 24
    .line 25
    new-instance v3, LNj/l;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v3, v0, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, LNj/l;->s()V

    .line 35
    .line 36
    .line 37
    array-length p1, p0

    .line 38
    new-array v4, p1, [LNj/c$a;

    .line 39
    .line 40
    move v5, v2

    .line 41
    :goto_0
    if-ge v5, p1, :cond_1

    .line 42
    .line 43
    aget-object v6, p0, v5

    .line 44
    .line 45
    invoke-interface {v6}, LNj/r0;->start()Z

    .line 46
    .line 47
    .line 48
    new-instance v7, LNj/c$a;

    .line 49
    .line 50
    invoke-direct {v7, v1, v3}, LNj/c$a;-><init>(LNj/c;LNj/l;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v6, v7}, LNj/u0;->l(LNj/r0;LNj/w0;)LNj/a0;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    iput-object v6, v7, LNj/c$a;->f:LNj/a0;

    .line 58
    .line 59
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    aput-object v7, v4, v5

    .line 62
    .line 63
    add-int/2addr v5, v0

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-instance p0, LNj/c$b;

    .line 66
    .line 67
    invoke-direct {p0, v4}, LNj/c$b;-><init>([LNj/c$a;)V

    .line 68
    .line 69
    .line 70
    :goto_1
    if-ge v2, p1, :cond_2

    .line 71
    .line 72
    aget-object v1, v4, v2

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    sget-object v5, LNj/c$a;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 78
    .line 79
    invoke-virtual {v5, v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    add-int/2addr v2, v0

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {v3}, LNj/l;->w()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    invoke-virtual {p0}, LNj/c$b;->b()V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    invoke-virtual {v3, p0}, LNj/l;->v(LNj/E0;)V

    .line 95
    .line 96
    .line 97
    :goto_2
    invoke-virtual {v3}, LNj/l;->r()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 102
    .line 103
    return-object p0
.end method

.method public static e(Lci/i;)Lci/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lci/i;->a:Lci/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lci/c;->b()Lci/c;

    .line 4
    .line 5
    .line 6
    iget v0, v0, Lci/c;->j:I

    .line 7
    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    sget-object p0, Lci/i;->b:Lci/i;

    .line 12
    .line 13
    return-object p0
.end method

.method public static final f(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p0, v0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    const-string v0, "Expected positive parallelism level, but got "

    .line 6
    .line 7
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public static final g(Landroid/database/Cursor;)LH8/b;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    new-instance v1, LH8/a;

    .line 6
    .line 7
    const-string v2, "persistent_id"

    .line 8
    .line 9
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    const-string v4, "playback_id"

    .line 18
    .line 19
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    const-string v6, "playback_endpoint_type"

    .line 28
    .line 29
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const-string v7, "media_type"

    .line 38
    .line 39
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    const-string v8, "title"

    .line 48
    .line 49
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    if-nez v8, :cond_0

    .line 58
    .line 59
    const-string v8, "null"

    .line 60
    .line 61
    :cond_0
    const-string v9, "album_persistent_id"

    .line 62
    .line 63
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 68
    .line 69
    .line 70
    move-result-wide v9

    .line 71
    const-string v11, "playlist_persistent_id"

    .line 72
    .line 73
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v11

    .line 81
    const-string v13, "artist_id"

    .line 82
    .line 83
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v13

    .line 87
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 88
    .line 89
    .line 90
    move-result-wide v13

    .line 91
    const-string v15, "artist_name"

    .line 92
    .line 93
    invoke-interface {v0, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    invoke-interface {v0, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    move-object/from16 v16, v1

    .line 102
    .line 103
    const-string v1, "track_number"

    .line 104
    .line 105
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    move/from16 v17, v1

    .line 114
    .line 115
    const-string v1, "disc_number"

    .line 116
    .line 117
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    move/from16 v18, v1

    .line 126
    .line 127
    const-string v1, "download_state"

    .line 128
    .line 129
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    move/from16 v19, v1

    .line 138
    .line 139
    const-string v1, "download_progress"

    .line 140
    .line 141
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    move/from16 v20, v1

    .line 150
    .line 151
    const-string v1, "file_size"

    .line 152
    .line 153
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    move/from16 v21, v1

    .line 162
    .line 163
    const-string v1, "retry_count"

    .line 164
    .line 165
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    move/from16 v22, v1

    .line 174
    .line 175
    const-string v1, "artwork_token"

    .line 176
    .line 177
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    move-object/from16 v23, v1

    .line 186
    .line 187
    const-string v1, "explicit_content"

    .line 188
    .line 189
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    const/16 v24, 0x0

    .line 198
    .line 199
    const/16 v25, 0x1

    .line 200
    .line 201
    move-object/from16 v26, v16

    .line 202
    .line 203
    move/from16 v16, v18

    .line 204
    .line 205
    move/from16 v18, v20

    .line 206
    .line 207
    move/from16 v20, v22

    .line 208
    .line 209
    if-lez v1, :cond_1

    .line 210
    .line 211
    move/from16 v22, v25

    .line 212
    .line 213
    goto :goto_0

    .line 214
    :cond_1
    move/from16 v22, v24

    .line 215
    .line 216
    :goto_0
    const-string v1, "download_params"

    .line 217
    .line 218
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    if-nez v1, :cond_2

    .line 227
    .line 228
    const-string v1, ""

    .line 229
    .line 230
    :cond_2
    move-object/from16 v27, v1

    .line 231
    .line 232
    const-string v1, "has_lyrics"

    .line 233
    .line 234
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-lez v0, :cond_3

    .line 243
    .line 244
    move/from16 v24, v25

    .line 245
    .line 246
    :cond_3
    move-wide v1, v2

    .line 247
    move-wide v3, v4

    .line 248
    move v5, v6

    .line 249
    move v6, v7

    .line 250
    move-object v7, v8

    .line 251
    move-wide v8, v9

    .line 252
    move-wide v10, v11

    .line 253
    move-wide v12, v13

    .line 254
    move-object v14, v15

    .line 255
    move/from16 v15, v17

    .line 256
    .line 257
    move/from16 v17, v19

    .line 258
    .line 259
    move/from16 v19, v21

    .line 260
    .line 261
    move-object/from16 v21, v23

    .line 262
    .line 263
    move-object/from16 v0, v26

    .line 264
    .line 265
    move-object/from16 v23, v27

    .line 266
    .line 267
    invoke-direct/range {v0 .. v24}, LH8/a;-><init>(JJIILjava/lang/String;JJJLjava/lang/String;IIIIIILjava/lang/String;ZLjava/lang/String;Z)V

    .line 268
    .line 269
    .line 270
    new-instance v1, LH8/b;

    .line 271
    .line 272
    invoke-direct {v1, v0}, LH8/b;-><init>(LH8/a;)V

    .line 273
    .line 274
    .line 275
    return-object v1

    .line 276
    :cond_4
    const/4 v0, 0x0

    .line 277
    return-object v0
.end method

.method public static final h(Lcom/apple/android/music/model/BasePlaybackItem;)LH8/b;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "playbackItem"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, LH8/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 11
    .line 12
    .line 13
    move-result-wide v3

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v5, "getId(...)"

    .line 19
    .line 20
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    const-string v1, "getTitle(...)"

    .line 40
    .line 41
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 45
    .line 46
    .line 47
    move-result-wide v10

    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 49
    .line 50
    .line 51
    move-result-wide v12

    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 59
    .line 60
    .line 61
    move-result-wide v14

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const-wide/16 v14, 0x0

    .line 64
    .line 65
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v16

    .line 69
    iget v1, v0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 70
    .line 71
    move/from16 v17, v1

    .line 72
    .line 73
    iget v1, v0, Lcom/apple/android/music/model/BasePlaybackItem;->discNumber:I

    .line 74
    .line 75
    sget-object v18, LG8/A;->NONE:LG8/A;

    .line 76
    .line 77
    invoke-virtual/range {v18 .. v18}, LG8/A;->a()I

    .line 78
    .line 79
    .line 80
    move-result v19

    .line 81
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v23

    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->isExplicit()Z

    .line 86
    .line 87
    .line 88
    move-result v24

    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v25

    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->hasLyrics()Z

    .line 94
    .line 95
    .line 96
    move-result v26

    .line 97
    const/16 v20, 0x0

    .line 98
    .line 99
    const/16 v21, 0x0

    .line 100
    .line 101
    const/16 v22, 0x0

    .line 102
    .line 103
    move/from16 v18, v1

    .line 104
    .line 105
    invoke-direct/range {v2 .. v26}, LH8/a;-><init>(JJIILjava/lang/String;JJJLjava/lang/String;IIIIIILjava/lang/String;ZLjava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    new-instance v0, LH8/b;

    .line 109
    .line 110
    invoke-direct {v0, v2}, LH8/b;-><init>(LH8/a;)V

    .line 111
    .line 112
    .line 113
    return-object v0
.end method

.method public static final i(LN0/a;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LN0/a;->a:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v1, :cond_3

    .line 21
    .line 22
    add-int/lit8 v4, v3, 0x1

    .line 23
    .line 24
    iget-object v5, p0, LN0/a;->a:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    check-cast v6, LN0/d;

    .line 31
    .line 32
    iget v7, v6, LN0/d;->a:I

    .line 33
    .line 34
    invoke-static {v7, v0}, Lbi/n;->M(I[I)Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    if-nez v7, :cond_2

    .line 39
    .line 40
    const/16 v7, 0x64

    .line 41
    .line 42
    iget v8, v6, LN0/d;->a:I

    .line 43
    .line 44
    if-ne v8, v7, :cond_1

    .line 45
    .line 46
    add-int/lit8 v3, v3, 0x2

    .line 47
    .line 48
    if-ge v3, v1, :cond_0

    .line 49
    .line 50
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, LN0/d;

    .line 55
    .line 56
    iget v3, v3, LN0/d;->a:I

    .line 57
    .line 58
    const/16 v5, 0x3e8

    .line 59
    .line 60
    if-ne v3, v5, :cond_0

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_0
    invoke-static {v2}, Lbi/s;->N(Ljava/util/AbstractList;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_1
    move v3, v4

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    :goto_2
    return-object v2

    .line 73
    :array_0
    .array-data 4
        0xc9
        0xca
        0xcc
        0xce
        0xcf
        0x7d
        -0x7f
        0x78cc281
        0xc8
    .end array-data
.end method

.method public static final j(ILW/L;Ljava/lang/Object;)I
    .locals 1

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, LW/L;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p1}, LW/L;->getItemCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ge p0, v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1, p0}, LW/L;->f(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-interface {p1, p2}, LW/L;->b(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 p2, -0x1

    .line 32
    if-eq p1, p2, :cond_2

    .line 33
    .line 34
    return p1

    .line 35
    :cond_2
    :goto_0
    return p0
.end method

.method public static final k(J)Ljava/lang/String;
    .locals 12

    .line 1
    const-wide/32 v0, -0x3b9328e0

    .line 2
    .line 3
    .line 4
    cmp-long v0, p0, v0

    .line 5
    .line 6
    const-string v1, " s "

    .line 7
    .line 8
    const v2, 0x3b9aca00

    .line 9
    .line 10
    .line 11
    const v3, 0x1dcd6500

    .line 12
    .line 13
    .line 14
    if-gtz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    int-to-long v3, v3

    .line 22
    sub-long/2addr p0, v3

    .line 23
    int-to-long v2, v2

    .line 24
    div-long/2addr p0, v2

    .line 25
    invoke-static {p0, p1, v1, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-wide/32 v4, -0xf404c

    .line 31
    .line 32
    .line 33
    cmp-long v0, p0, v4

    .line 34
    .line 35
    const-string v4, " ms"

    .line 36
    .line 37
    const v5, 0xf4240

    .line 38
    .line 39
    .line 40
    const v6, 0x7a120

    .line 41
    .line 42
    .line 43
    if-gtz v0, :cond_1

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    int-to-long v1, v6

    .line 51
    sub-long/2addr p0, v1

    .line 52
    int-to-long v1, v5

    .line 53
    div-long/2addr p0, v1

    .line 54
    invoke-static {p0, p1, v4, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const-wide/16 v7, 0x0

    .line 60
    .line 61
    cmp-long v0, p0, v7

    .line 62
    .line 63
    const-string v7, " \u00b5s"

    .line 64
    .line 65
    const/16 v8, 0x3e8

    .line 66
    .line 67
    const/16 v9, 0x1f4

    .line 68
    .line 69
    if-gtz v0, :cond_2

    .line 70
    .line 71
    new-instance v0, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    int-to-long v1, v9

    .line 77
    sub-long/2addr p0, v1

    .line 78
    int-to-long v1, v8

    .line 79
    div-long/2addr p0, v1

    .line 80
    invoke-static {p0, p1, v7, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const-wide/32 v10, 0xf404c

    .line 86
    .line 87
    .line 88
    cmp-long v0, p0, v10

    .line 89
    .line 90
    if-gez v0, :cond_3

    .line 91
    .line 92
    new-instance v0, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    int-to-long v1, v9

    .line 98
    add-long/2addr p0, v1

    .line 99
    int-to-long v1, v8

    .line 100
    div-long/2addr p0, v1

    .line 101
    invoke-static {p0, p1, v7, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    goto :goto_0

    .line 106
    :cond_3
    const-wide/32 v7, 0x3b9328e0

    .line 107
    .line 108
    .line 109
    cmp-long v0, p0, v7

    .line 110
    .line 111
    if-gez v0, :cond_4

    .line 112
    .line 113
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    int-to-long v1, v6

    .line 119
    add-long/2addr p0, v1

    .line 120
    int-to-long v1, v5

    .line 121
    div-long/2addr p0, v1

    .line 122
    invoke-static {p0, p1, v4, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    goto :goto_0

    .line 127
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    int-to-long v3, v3

    .line 133
    add-long/2addr p0, v3

    .line 134
    int-to-long v2, v2

    .line 135
    div-long/2addr p0, v2

    .line 136
    invoke-static {p0, p1, v1, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    :goto_0
    const/4 p1, 0x1

    .line 141
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const-string p1, "%6s"

    .line 150
    .line 151
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    return-object p0
.end method

.method public static final l(Ljava/util/Collection;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LNj/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LNj/d;

    .line 7
    .line 8
    iget v1, v0, LNj/d;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LNj/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LNj/d;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LNj/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LNj/d;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LNj/d;->a:Ljava/util/Iterator;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    check-cast p0, Ljava/lang/Iterable;

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, LNj/r0;

    .line 70
    .line 71
    iput-object p0, v0, LNj/d;->a:Ljava/util/Iterator;

    .line 72
    .line 73
    iput v3, v0, LNj/d;->c:I

    .line 74
    .line 75
    invoke-interface {p1, v0}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0
.end method

.method public static m(Ljava/lang/Object;)Ljava/util/Set;
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "singleton(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public static final n(Li1/o;JLoi/l;Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Li1/o;->a()Landroid/view/MotionEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz p4, :cond_0

    .line 12
    .line 13
    const/4 p4, 0x3

    .line 14
    invoke-virtual {p0, p4}, Landroid/view/MotionEvent;->setAction(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/16 p4, 0x20

    .line 18
    .line 19
    shr-long v1, p1, p4

    .line 20
    .line 21
    long-to-int p4, v1

    .line 22
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    neg-float v1, v1

    .line 27
    const-wide v2, 0xffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    and-long/2addr p1, v2

    .line 33
    long-to-int p1, p1

    .line 34
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    neg-float p2, p2

    .line 39
    invoke-virtual {p0, v1, p2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-virtual {p0, p2, p1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/view/MotionEvent;->setAction(I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    const-string p1, "The PointerEvent receiver cannot have a null MotionEvent."

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method

.method public static final o(Ljava/lang/Throwable;Loi/a;)Z
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lii/b;->a:Lki/a;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lji/a;->b(Ljava/lang/Throwable;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Ljava/util/Collection;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    move v3, v2

    .line 21
    :goto_0
    if-ge v3, v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/Throwable;

    .line 28
    .line 29
    instance-of v4, v4, LN0/k;

    .line 30
    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    return v2

    .line 34
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :try_start_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, LN0/a;

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget-object v0, p1, LN0/a;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Ljava/util/Collection;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_2

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    :goto_1
    if-eqz v2, :cond_3

    .line 60
    .line 61
    new-instance v0, LN0/k;

    .line 62
    .line 63
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {v0, p1}, LN0/k;-><init>(LN0/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    const/4 v0, 0x0

    .line 71
    goto :goto_3

    .line 72
    :goto_2
    move-object v0, p1

    .line 73
    :goto_3
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-static {p0, v0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    return v2
.end method


# virtual methods
.method public a(LI3/b0;LH3/f;I)I
    .locals 0

    .line 1
    const/4 p0, 0x4

    .line 2
    iput p0, p2, LH3/a;->a:I

    .line 3
    .line 4
    const/4 p0, -0x4

    .line 5
    return p0
.end method

.method public isReady()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public maybeThrowError()V
    .locals 0

    .line 1
    return-void
.end method

.method public skipData(J)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
