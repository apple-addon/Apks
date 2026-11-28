.class public final Lp4/c;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final b:LC3/K;

.field public final c:LC3/I;

.field public d:LC3/U;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x13

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC3/K;

    .line 7
    .line 8
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lp4/c;->b:LC3/K;

    .line 12
    .line 13
    new-instance v0, LC3/I;

    .line 14
    .line 15
    invoke-direct {v0}, LC3/I;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lp4/c;->c:LC3/I;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final K0(Li4/a;Ljava/nio/ByteBuffer;)Lz3/z;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/16 v3, 0x20

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    iget-object v5, v0, Lp4/c;->d:LC3/U;

    .line 10
    .line 11
    if-eqz v5, :cond_0

    .line 12
    .line 13
    iget-wide v6, v1, Li4/a;->j:J

    .line 14
    .line 15
    monitor-enter v5

    .line 16
    :try_start_0
    iget-wide v8, v5, LC3/U;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit v5

    .line 19
    cmp-long v5, v6, v8

    .line 20
    .line 21
    if-eqz v5, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw v0

    .line 27
    :cond_0
    :goto_0
    new-instance v5, LC3/U;

    .line 28
    .line 29
    iget-wide v6, v1, LH3/f;->f:J

    .line 30
    .line 31
    invoke-direct {v5, v6, v7}, LC3/U;-><init>(J)V

    .line 32
    .line 33
    .line 34
    iput-object v5, v0, Lp4/c;->d:LC3/U;

    .line 35
    .line 36
    iget-wide v6, v1, LH3/f;->f:J

    .line 37
    .line 38
    iget-wide v8, v1, Li4/a;->j:J

    .line 39
    .line 40
    sub-long/2addr v6, v8

    .line 41
    invoke-virtual {v5, v6, v7}, LC3/U;->a(J)J

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual/range {p2 .. p2}, Ljava/nio/ByteBuffer;->array()[B

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual/range {p2 .. p2}, Ljava/nio/Buffer;->limit()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    iget-object v6, v0, Lp4/c;->b:LC3/K;

    .line 53
    .line 54
    invoke-virtual {v6, v1, v5}, LC3/K;->L([BI)V

    .line 55
    .line 56
    .line 57
    iget-object v7, v0, Lp4/c;->c:LC3/I;

    .line 58
    .line 59
    invoke-virtual {v7, v1, v5}, LC3/I;->l([BI)V

    .line 60
    .line 61
    .line 62
    const/16 v1, 0x27

    .line 63
    .line 64
    invoke-virtual {v7, v1}, LC3/I;->o(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7, v4}, LC3/I;->g(I)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    int-to-long v8, v1

    .line 72
    shl-long/2addr v8, v3

    .line 73
    invoke-virtual {v7, v3}, LC3/I;->g(I)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    int-to-long v10, v1

    .line 78
    or-long/2addr v8, v10

    .line 79
    const/16 v1, 0x14

    .line 80
    .line 81
    invoke-virtual {v7, v1}, LC3/I;->o(I)V

    .line 82
    .line 83
    .line 84
    const/16 v1, 0xc

    .line 85
    .line 86
    invoke-virtual {v7, v1}, LC3/I;->g(I)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    const/16 v5, 0x8

    .line 91
    .line 92
    invoke-virtual {v7, v5}, LC3/I;->g(I)I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    const/16 v7, 0xe

    .line 97
    .line 98
    invoke-virtual {v6, v7}, LC3/K;->O(I)V

    .line 99
    .line 100
    .line 101
    if-eqz v5, :cond_19

    .line 102
    .line 103
    const/16 v7, 0xff

    .line 104
    .line 105
    const/4 v10, 0x4

    .line 106
    if-eq v5, v7, :cond_18

    .line 107
    .line 108
    if-eq v5, v10, :cond_e

    .line 109
    .line 110
    const/4 v1, 0x5

    .line 111
    if-eq v5, v1, :cond_3

    .line 112
    .line 113
    const/4 v1, 0x6

    .line 114
    if-eq v5, v1, :cond_2

    .line 115
    .line 116
    const/4 v0, 0x0

    .line 117
    goto/16 :goto_f

    .line 118
    .line 119
    :cond_2
    iget-object v0, v0, Lp4/c;->d:LC3/U;

    .line 120
    .line 121
    invoke-static {v8, v9, v6}, Lp4/g;->b(JLC3/K;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v5

    .line 125
    invoke-virtual {v0, v5, v6}, LC3/U;->b(J)J

    .line 126
    .line 127
    .line 128
    move-result-wide v0

    .line 129
    new-instance v3, Lp4/g;

    .line 130
    .line 131
    invoke-direct {v3, v5, v6, v0, v1}, Lp4/g;-><init>(JJ)V

    .line 132
    .line 133
    .line 134
    move-object v0, v3

    .line 135
    goto/16 :goto_f

    .line 136
    .line 137
    :cond_3
    iget-object v0, v0, Lp4/c;->d:LC3/U;

    .line 138
    .line 139
    invoke-virtual {v6}, LC3/K;->C()J

    .line 140
    .line 141
    .line 142
    invoke-virtual {v6}, LC3/K;->A()I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    and-int/lit16 v1, v1, 0x80

    .line 147
    .line 148
    if-eqz v1, :cond_4

    .line 149
    .line 150
    move v1, v4

    .line 151
    goto :goto_1

    .line 152
    :cond_4
    move v1, v2

    .line 153
    :goto_1
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 154
    .line 155
    if-nez v1, :cond_d

    .line 156
    .line 157
    invoke-virtual {v6}, LC3/K;->A()I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    and-int/lit8 v7, v1, 0x40

    .line 162
    .line 163
    if-eqz v7, :cond_5

    .line 164
    .line 165
    move v7, v4

    .line 166
    goto :goto_2

    .line 167
    :cond_5
    move v7, v2

    .line 168
    :goto_2
    and-int/2addr v3, v1

    .line 169
    if-eqz v3, :cond_6

    .line 170
    .line 171
    move v3, v4

    .line 172
    goto :goto_3

    .line 173
    :cond_6
    move v3, v2

    .line 174
    :goto_3
    and-int/lit8 v1, v1, 0x10

    .line 175
    .line 176
    if-eqz v1, :cond_7

    .line 177
    .line 178
    move v1, v4

    .line 179
    goto :goto_4

    .line 180
    :cond_7
    move v1, v2

    .line 181
    :goto_4
    if-eqz v7, :cond_8

    .line 182
    .line 183
    if-nez v1, :cond_8

    .line 184
    .line 185
    invoke-static {v8, v9, v6}, Lp4/g;->b(JLC3/K;)J

    .line 186
    .line 187
    .line 188
    move-result-wide v12

    .line 189
    goto :goto_5

    .line 190
    :cond_8
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    :goto_5
    if-nez v7, :cond_b

    .line 196
    .line 197
    invoke-virtual {v6}, LC3/K;->A()I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    new-instance v7, Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-direct {v7, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 204
    .line 205
    .line 206
    move v14, v2

    .line 207
    :goto_6
    if-ge v14, v5, :cond_a

    .line 208
    .line 209
    invoke-virtual {v6}, LC3/K;->A()I

    .line 210
    .line 211
    .line 212
    if-nez v1, :cond_9

    .line 213
    .line 214
    invoke-static {v8, v9, v6}, Lp4/g;->b(JLC3/K;)J

    .line 215
    .line 216
    .line 217
    move-result-wide v15

    .line 218
    move-wide v10, v15

    .line 219
    goto :goto_7

    .line 220
    :cond_9
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    :goto_7
    new-instance v15, Lp4/d$a;

    .line 226
    .line 227
    invoke-virtual {v0, v10, v11}, LC3/U;->b(J)J

    .line 228
    .line 229
    .line 230
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    add-int/2addr v14, v4

    .line 237
    goto :goto_6

    .line 238
    :cond_a
    move-object v5, v7

    .line 239
    :cond_b
    if-eqz v3, :cond_c

    .line 240
    .line 241
    invoke-virtual {v6}, LC3/K;->A()I

    .line 242
    .line 243
    .line 244
    invoke-virtual {v6}, LC3/K;->C()J

    .line 245
    .line 246
    .line 247
    :cond_c
    invoke-virtual {v6}, LC3/K;->H()I

    .line 248
    .line 249
    .line 250
    invoke-virtual {v6}, LC3/K;->A()I

    .line 251
    .line 252
    .line 253
    invoke-virtual {v6}, LC3/K;->A()I

    .line 254
    .line 255
    .line 256
    move-wide v10, v12

    .line 257
    :goto_8
    move-object v15, v5

    .line 258
    goto :goto_9

    .line 259
    :cond_d
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    goto :goto_8

    .line 265
    :goto_9
    new-instance v14, Lp4/d;

    .line 266
    .line 267
    invoke-virtual {v0, v10, v11}, LC3/U;->b(J)J

    .line 268
    .line 269
    .line 270
    move-result-wide v18

    .line 271
    move-wide/from16 v16, v10

    .line 272
    .line 273
    invoke-direct/range {v14 .. v19}, Lp4/d;-><init>(Ljava/util/List;JJ)V

    .line 274
    .line 275
    .line 276
    move-object v0, v14

    .line 277
    goto/16 :goto_f

    .line 278
    .line 279
    :cond_e
    invoke-virtual {v6}, LC3/K;->A()I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    new-instance v1, Ljava/util/ArrayList;

    .line 284
    .line 285
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 286
    .line 287
    .line 288
    move v5, v2

    .line 289
    :goto_a
    if-ge v5, v0, :cond_17

    .line 290
    .line 291
    invoke-virtual {v6}, LC3/K;->C()J

    .line 292
    .line 293
    .line 294
    invoke-virtual {v6}, LC3/K;->A()I

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    and-int/lit16 v7, v7, 0x80

    .line 299
    .line 300
    if-eqz v7, :cond_f

    .line 301
    .line 302
    move v7, v4

    .line 303
    goto :goto_b

    .line 304
    :cond_f
    move v7, v2

    .line 305
    :goto_b
    new-instance v8, Ljava/util/ArrayList;

    .line 306
    .line 307
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 308
    .line 309
    .line 310
    if-nez v7, :cond_16

    .line 311
    .line 312
    invoke-virtual {v6}, LC3/K;->A()I

    .line 313
    .line 314
    .line 315
    move-result v7

    .line 316
    and-int/lit8 v9, v7, 0x40

    .line 317
    .line 318
    if-eqz v9, :cond_10

    .line 319
    .line 320
    move v9, v4

    .line 321
    goto :goto_c

    .line 322
    :cond_10
    move v9, v2

    .line 323
    :goto_c
    and-int/2addr v7, v3

    .line 324
    if-eqz v7, :cond_11

    .line 325
    .line 326
    move v7, v4

    .line 327
    goto :goto_d

    .line 328
    :cond_11
    move v7, v2

    .line 329
    :goto_d
    if-eqz v9, :cond_12

    .line 330
    .line 331
    invoke-virtual {v6}, LC3/K;->C()J

    .line 332
    .line 333
    .line 334
    :cond_12
    if-nez v9, :cond_14

    .line 335
    .line 336
    invoke-virtual {v6}, LC3/K;->A()I

    .line 337
    .line 338
    .line 339
    move-result v8

    .line 340
    new-instance v9, Ljava/util/ArrayList;

    .line 341
    .line 342
    invoke-direct {v9, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 343
    .line 344
    .line 345
    move v10, v2

    .line 346
    :goto_e
    if-ge v10, v8, :cond_13

    .line 347
    .line 348
    invoke-virtual {v6}, LC3/K;->A()I

    .line 349
    .line 350
    .line 351
    invoke-virtual {v6}, LC3/K;->C()J

    .line 352
    .line 353
    .line 354
    new-instance v11, Lp4/f$a;

    .line 355
    .line 356
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    add-int/2addr v10, v4

    .line 363
    goto :goto_e

    .line 364
    :cond_13
    move-object v8, v9

    .line 365
    :cond_14
    if-eqz v7, :cond_15

    .line 366
    .line 367
    invoke-virtual {v6}, LC3/K;->A()I

    .line 368
    .line 369
    .line 370
    invoke-virtual {v6}, LC3/K;->C()J

    .line 371
    .line 372
    .line 373
    :cond_15
    invoke-virtual {v6}, LC3/K;->H()I

    .line 374
    .line 375
    .line 376
    invoke-virtual {v6}, LC3/K;->A()I

    .line 377
    .line 378
    .line 379
    invoke-virtual {v6}, LC3/K;->A()I

    .line 380
    .line 381
    .line 382
    :cond_16
    new-instance v7, Lp4/f$b;

    .line 383
    .line 384
    invoke-direct {v7, v8}, Lp4/f$b;-><init>(Ljava/util/ArrayList;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    add-int/2addr v5, v4

    .line 391
    goto :goto_a

    .line 392
    :cond_17
    new-instance v0, Lp4/f;

    .line 393
    .line 394
    invoke-direct {v0, v1}, Lp4/f;-><init>(Ljava/util/ArrayList;)V

    .line 395
    .line 396
    .line 397
    goto :goto_f

    .line 398
    :cond_18
    invoke-virtual {v6}, LC3/K;->C()J

    .line 399
    .line 400
    .line 401
    move-result-wide v11

    .line 402
    sub-int/2addr v1, v10

    .line 403
    new-array v0, v1, [B

    .line 404
    .line 405
    invoke-virtual {v6, v0, v2, v1}, LC3/K;->k([BII)V

    .line 406
    .line 407
    .line 408
    new-instance v0, Lp4/a;

    .line 409
    .line 410
    invoke-direct {v0, v11, v12, v8, v9}, Lp4/a;-><init>(JJ)V

    .line 411
    .line 412
    .line 413
    goto :goto_f

    .line 414
    :cond_19
    new-instance v0, Lp4/e;

    .line 415
    .line 416
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 417
    .line 418
    .line 419
    :goto_f
    if-nez v0, :cond_1a

    .line 420
    .line 421
    new-instance v0, Lz3/z;

    .line 422
    .line 423
    new-array v1, v2, [Lz3/z$a;

    .line 424
    .line 425
    invoke-direct {v0, v1}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 426
    .line 427
    .line 428
    return-object v0

    .line 429
    :cond_1a
    new-instance v1, Lz3/z;

    .line 430
    .line 431
    new-array v3, v4, [Lz3/z$a;

    .line 432
    .line 433
    aput-object v0, v3, v2

    .line 434
    .line 435
    invoke-direct {v1, v3}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 436
    .line 437
    .line 438
    return-object v1
.end method
