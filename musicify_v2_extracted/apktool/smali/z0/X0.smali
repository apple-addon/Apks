.class public final synthetic Lz0/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/U0;

.field public final synthetic b:LF/L;

.field public final synthetic c:LF/L;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LF/L;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:LF/L;

.field public final synthetic j:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Lz0/U0;LF/L;LF/L;Ljava/util/List;Ljava/util/List;LF/L;Ljava/util/List;LF/L;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/X0;->a:Lz0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lz0/X0;->b:LF/L;

    .line 7
    .line 8
    iput-object p3, p0, Lz0/X0;->c:LF/L;

    .line 9
    .line 10
    iput-object p4, p0, Lz0/X0;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lz0/X0;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, Lz0/X0;->f:LF/L;

    .line 15
    .line 16
    iput-object p7, p0, Lz0/X0;->g:Ljava/util/List;

    .line 17
    .line 18
    iput-object p8, p0, Lz0/X0;->h:LF/L;

    .line 19
    .line 20
    iput-object p9, p0, Lz0/X0;->j:Ljava/util/Set;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lz0/X0;->a:Lz0/U0;

    .line 5
    .line 6
    iget-object v8, v0, Lz0/X0;->b:LF/L;

    .line 7
    .line 8
    iget-object v9, v0, Lz0/X0;->c:LF/L;

    .line 9
    .line 10
    iget-object v3, v0, Lz0/X0;->d:Ljava/util/List;

    .line 11
    .line 12
    iget-object v4, v0, Lz0/X0;->e:Ljava/util/List;

    .line 13
    .line 14
    iget-object v6, v0, Lz0/X0;->f:LF/L;

    .line 15
    .line 16
    iget-object v5, v0, Lz0/X0;->g:Ljava/util/List;

    .line 17
    .line 18
    iget-object v7, v0, Lz0/X0;->h:LF/L;

    .line 19
    .line 20
    iget-object v0, v0, Lz0/X0;->j:Ljava/util/Set;

    .line 21
    .line 22
    move-object/from16 v10, p1

    .line 23
    .line 24
    check-cast v10, Ljava/lang/Long;

    .line 25
    .line 26
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 27
    .line 28
    .line 29
    move-result-wide v10

    .line 30
    iget-object v12, v2, Lz0/U0;->d:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v12

    .line 33
    :try_start_0
    invoke-virtual {v2}, Lz0/U0;->C()Z

    .line 34
    .line 35
    .line 36
    move-result v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_13

    .line 37
    monitor-exit v12

    .line 38
    const/4 v12, 0x0

    .line 39
    if-eqz v13, :cond_2

    .line 40
    .line 41
    const-string v13, "Recomposer:animation"

    .line 42
    .line 43
    invoke-static {v13}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :try_start_1
    iget-object v13, v2, Lz0/U0;->b:Lz0/e;

    .line 47
    .line 48
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    new-instance v14, Lz0/d;

    .line 52
    .line 53
    invoke-direct {v14, v10, v11}, Lz0/d;-><init>(J)V

    .line 54
    .line 55
    .line 56
    iget-object v10, v13, Lz0/e;->b:LH0/c;

    .line 57
    .line 58
    invoke-virtual {v10, v14}, LH0/c;->b(Loi/l;)V

    .line 59
    .line 60
    .line 61
    sget-object v10, LM0/n;->c:Ljava/lang/Object;

    .line 62
    .line 63
    monitor-enter v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    :try_start_2
    sget-object v11, LM0/n;->j:LM0/a;

    .line 65
    .line 66
    iget-object v11, v11, LM0/b;->h:LF/L;

    .line 67
    .line 68
    if-eqz v11, :cond_0

    .line 69
    .line 70
    invoke-virtual {v11}, LF/X;->c()Z

    .line 71
    .line 72
    .line 73
    move-result v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    if-ne v11, v1, :cond_0

    .line 75
    .line 76
    move v11, v1

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    move v11, v12

    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    goto :goto_1

    .line 82
    :goto_0
    :try_start_3
    monitor-exit v10

    .line 83
    if-eqz v11, :cond_1

    .line 84
    .line 85
    invoke-static {}, LM0/n;->a()V

    .line 86
    .line 87
    .line 88
    :cond_1
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 89
    .line 90
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    goto :goto_2

    .line 96
    :goto_1
    :try_start_4
    monitor-exit v10

    .line 97
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 98
    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 99
    .line 100
    .line 101
    throw v0

    .line 102
    :cond_2
    :goto_3
    const-string v10, "Recomposer:recompose"

    .line 103
    .line 104
    invoke-static {v10}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :try_start_5
    invoke-virtual {v2}, Lz0/U0;->N()Z

    .line 108
    .line 109
    .line 110
    iget-object v10, v2, Lz0/U0;->d:Ljava/lang/Object;

    .line 111
    .line 112
    monitor-enter v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_12

    .line 113
    :try_start_6
    iget-object v11, v2, Lz0/U0;->j:LB0/c;

    .line 114
    .line 115
    iget-object v13, v11, LB0/c;->a:[Ljava/lang/Object;

    .line 116
    .line 117
    iget v11, v11, LB0/c;->c:I

    .line 118
    .line 119
    move v14, v12

    .line 120
    :goto_4
    if-ge v14, v11, :cond_3

    .line 121
    .line 122
    aget-object v15, v13, v14

    .line 123
    .line 124
    check-cast v15, Lz0/L;

    .line 125
    .line 126
    move/from16 v16, v1

    .line 127
    .line 128
    move-object v1, v3

    .line 129
    check-cast v1, Ljava/util/Collection;

    .line 130
    .line 131
    invoke-interface {v1, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    add-int/lit8 v14, v14, 0x1

    .line 135
    .line 136
    move/from16 v1, v16

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :catchall_2
    move-exception v0

    .line 140
    goto/16 :goto_2c

    .line 141
    .line 142
    :cond_3
    move/from16 v16, v1

    .line 143
    .line 144
    iget-object v1, v2, Lz0/U0;->j:LB0/c;

    .line 145
    .line 146
    invoke-virtual {v1}, LB0/c;->o()V

    .line 147
    .line 148
    .line 149
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 150
    .line 151
    :try_start_7
    monitor-exit v10

    .line 152
    invoke-virtual {v8}, LF/L;->e()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v9}, LF/L;->e()V

    .line 156
    .line 157
    .line 158
    :goto_5
    move-object v1, v3

    .line 159
    check-cast v1, Ljava/util/Collection;

    .line 160
    .line 161
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    const/4 v10, 0x0

    .line 166
    if-eqz v1, :cond_15

    .line 167
    .line 168
    move-object v1, v4

    .line 169
    check-cast v1, Ljava/util/Collection;

    .line 170
    .line 171
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-nez v1, :cond_4

    .line 176
    .line 177
    goto/16 :goto_1c

    .line 178
    .line 179
    :cond_4
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    instance-of v1, v0, LM0/b;

    .line 184
    .line 185
    if-eqz v1, :cond_5

    .line 186
    .line 187
    new-instance v17, LM0/A;

    .line 188
    .line 189
    move-object/from16 v18, v0

    .line 190
    .line 191
    check-cast v18, LM0/b;

    .line 192
    .line 193
    const/16 v19, 0x0

    .line 194
    .line 195
    const/16 v20, 0x0

    .line 196
    .line 197
    const/16 v21, 0x1

    .line 198
    .line 199
    const/16 v22, 0x0

    .line 200
    .line 201
    invoke-direct/range {v17 .. v22}, LM0/A;-><init>(LM0/b;Loi/l;Loi/l;ZZ)V

    .line 202
    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_5
    new-instance v1, LM0/B;

    .line 206
    .line 207
    move/from16 v11, v16

    .line 208
    .line 209
    invoke-direct {v1, v0, v10, v11, v12}, LM0/B;-><init>(LM0/g;Loi/l;ZZ)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_12

    .line 210
    .line 211
    .line 212
    move-object/from16 v17, v1

    .line 213
    .line 214
    :goto_6
    :try_start_8
    invoke-virtual/range {v17 .. v17}, LM0/g;->j()LM0/g;

    .line 215
    .line 216
    .line 217
    move-result-object v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 218
    :try_start_9
    move-object v0, v5

    .line 219
    check-cast v0, Ljava/util/Collection;

    .line 220
    .line 221
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-nez v0, :cond_8

    .line 226
    .line 227
    iget-wide v13, v2, Lz0/U0;->a:J

    .line 228
    .line 229
    const-wide/16 v18, 0x1

    .line 230
    .line 231
    add-long v13, v13, v18

    .line 232
    .line 233
    iput-wide v13, v2, Lz0/U0;->a:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 234
    .line 235
    :try_start_a
    move-object v0, v5

    .line 236
    check-cast v0, Ljava/util/Collection;

    .line 237
    .line 238
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    move v11, v12

    .line 243
    :goto_7
    if-ge v11, v0, :cond_6

    .line 244
    .line 245
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v13

    .line 249
    check-cast v13, Lz0/L;

    .line 250
    .line 251
    invoke-virtual {v7, v13}, LF/L;->d(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    const/16 v16, 0x1

    .line 255
    .line 256
    add-int/lit8 v11, v11, 0x1

    .line 257
    .line 258
    goto :goto_7

    .line 259
    :catchall_3
    move-exception v0

    .line 260
    goto :goto_9

    .line 261
    :cond_6
    move-object v0, v5

    .line 262
    check-cast v0, Ljava/util/Collection;

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    move v11, v12

    .line 269
    :goto_8
    if-ge v11, v0, :cond_7

    .line 270
    .line 271
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v13

    .line 275
    check-cast v13, Lz0/L;

    .line 276
    .line 277
    invoke-interface {v13}, Lz0/L;->r()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 278
    .line 279
    .line 280
    const/16 v16, 0x1

    .line 281
    .line 282
    add-int/lit8 v11, v11, 0x1

    .line 283
    .line 284
    goto :goto_8

    .line 285
    :cond_7
    :try_start_b
    invoke-interface {v5}, Ljava/util/List;->clear()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 286
    .line 287
    .line 288
    goto :goto_b

    .line 289
    :catchall_4
    move-exception v0

    .line 290
    move-object v13, v1

    .line 291
    goto/16 :goto_1a

    .line 292
    .line 293
    :goto_9
    :try_start_c
    invoke-virtual {v2, v0, v10}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 294
    .line 295
    .line 296
    invoke-static/range {v2 .. v9}, Lz0/Y0;->c(Lz0/U0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LF/L;LF/L;LF/L;LF/L;)V

    .line 297
    .line 298
    .line 299
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 300
    .line 301
    :try_start_d
    invoke-interface {v5}, Ljava/util/List;->clear()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 302
    .line 303
    .line 304
    :try_start_e
    invoke-static {v1}, LM0/g;->q(LM0/g;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 305
    .line 306
    .line 307
    goto/16 :goto_18

    .line 308
    .line 309
    :goto_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 310
    .line 311
    .line 312
    goto/16 :goto_2b

    .line 313
    .line 314
    :catchall_5
    move-exception v0

    .line 315
    goto/16 :goto_1b

    .line 316
    .line 317
    :catchall_6
    move-exception v0

    .line 318
    :try_start_f
    invoke-interface {v5}, Ljava/util/List;->clear()V

    .line 319
    .line 320
    .line 321
    throw v0

    .line 322
    :cond_8
    :goto_b
    invoke-virtual {v6}, LF/X;->c()Z

    .line 323
    .line 324
    .line 325
    move-result v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    .line 326
    const-wide/16 v18, 0xff

    .line 327
    .line 328
    const-wide v20, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    if-eqz v0, :cond_e

    .line 334
    .line 335
    :try_start_10
    invoke-virtual {v7, v6}, LF/L;->j(LF/X;)V

    .line 336
    .line 337
    .line 338
    iget-object v0, v6, LF/X;->b:[Ljava/lang/Object;

    .line 339
    .line 340
    const/16 p0, 0x7

    .line 341
    .line 342
    iget-object v11, v6, LF/X;->a:[J

    .line 343
    .line 344
    array-length v12, v11

    .line 345
    add-int/lit8 v12, v12, -0x2

    .line 346
    .line 347
    if-ltz v12, :cond_c

    .line 348
    .line 349
    move-object/from16 v24, v11

    .line 350
    .line 351
    const/4 v13, 0x0

    .line 352
    const-wide/16 v22, 0x80

    .line 353
    .line 354
    :goto_c
    aget-wide v10, v24, v13

    .line 355
    .line 356
    const/16 v25, 0x8

    .line 357
    .line 358
    not-long v14, v10

    .line 359
    shl-long v14, v14, p0

    .line 360
    .line 361
    and-long/2addr v14, v10

    .line 362
    and-long v14, v14, v20

    .line 363
    .line 364
    cmp-long v14, v14, v20

    .line 365
    .line 366
    if-eqz v14, :cond_b

    .line 367
    .line 368
    sub-int v14, v13, v12

    .line 369
    .line 370
    not-int v14, v14

    .line 371
    ushr-int/lit8 v14, v14, 0x1f

    .line 372
    .line 373
    rsub-int/lit8 v15, v14, 0x8

    .line 374
    .line 375
    const/4 v14, 0x0

    .line 376
    :goto_d
    if-ge v14, v15, :cond_a

    .line 377
    .line 378
    and-long v26, v10, v18

    .line 379
    .line 380
    cmp-long v26, v26, v22

    .line 381
    .line 382
    if-gez v26, :cond_9

    .line 383
    .line 384
    shl-int/lit8 v26, v13, 0x3

    .line 385
    .line 386
    add-int v26, v26, v14

    .line 387
    .line 388
    aget-object v26, v0, v26

    .line 389
    .line 390
    check-cast v26, Lz0/L;

    .line 391
    .line 392
    invoke-interface/range {v26 .. v26}, Lz0/L;->f()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 393
    .line 394
    .line 395
    goto :goto_e

    .line 396
    :catchall_7
    move-exception v0

    .line 397
    const/4 v14, 0x0

    .line 398
    goto :goto_10

    .line 399
    :cond_9
    :goto_e
    shr-long v10, v10, v25

    .line 400
    .line 401
    const/16 v16, 0x1

    .line 402
    .line 403
    add-int/lit8 v14, v14, 0x1

    .line 404
    .line 405
    goto :goto_d

    .line 406
    :cond_a
    move/from16 v10, v25

    .line 407
    .line 408
    const/16 v16, 0x1

    .line 409
    .line 410
    if-ne v15, v10, :cond_d

    .line 411
    .line 412
    goto :goto_f

    .line 413
    :cond_b
    const/16 v16, 0x1

    .line 414
    .line 415
    :goto_f
    if-eq v13, v12, :cond_d

    .line 416
    .line 417
    add-int/lit8 v13, v13, 0x1

    .line 418
    .line 419
    goto :goto_c

    .line 420
    :cond_c
    const-wide/16 v22, 0x80

    .line 421
    .line 422
    :cond_d
    :try_start_11
    invoke-virtual {v6}, LF/L;->e()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 423
    .line 424
    .line 425
    goto :goto_11

    .line 426
    :goto_10
    :try_start_12
    invoke-virtual {v2, v0, v14}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 427
    .line 428
    .line 429
    invoke-static/range {v2 .. v9}, Lz0/Y0;->c(Lz0/U0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LF/L;LF/L;LF/L;LF/L;)V

    .line 430
    .line 431
    .line 432
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .line 433
    .line 434
    :try_start_13
    invoke-virtual {v6}, LF/L;->e()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    .line 435
    .line 436
    .line 437
    :try_start_14
    invoke-static {v1}, LM0/g;->q(LM0/g;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_5

    .line 438
    .line 439
    .line 440
    goto/16 :goto_18

    .line 441
    .line 442
    :catchall_8
    move-exception v0

    .line 443
    :try_start_15
    invoke-virtual {v6}, LF/L;->e()V

    .line 444
    .line 445
    .line 446
    throw v0

    .line 447
    :cond_e
    const/16 p0, 0x7

    .line 448
    .line 449
    const-wide/16 v22, 0x80

    .line 450
    .line 451
    :goto_11
    invoke-virtual {v7}, LF/X;->c()Z

    .line 452
    .line 453
    .line 454
    move-result v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    .line 455
    if-eqz v0, :cond_14

    .line 456
    .line 457
    :try_start_16
    iget-object v0, v7, LF/X;->b:[Ljava/lang/Object;

    .line 458
    .line 459
    iget-object v10, v7, LF/X;->a:[J

    .line 460
    .line 461
    array-length v11, v10

    .line 462
    add-int/lit8 v11, v11, -0x2

    .line 463
    .line 464
    if-ltz v11, :cond_12

    .line 465
    .line 466
    const/4 v12, 0x0

    .line 467
    :goto_12
    aget-wide v14, v10, v12
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_a

    .line 468
    .line 469
    move-object/from16 v24, v0

    .line 470
    .line 471
    move-object v13, v1

    .line 472
    not-long v0, v14

    .line 473
    shl-long v0, v0, p0

    .line 474
    .line 475
    and-long/2addr v0, v14

    .line 476
    and-long v0, v0, v20

    .line 477
    .line 478
    cmp-long v0, v0, v20

    .line 479
    .line 480
    if-eqz v0, :cond_11

    .line 481
    .line 482
    sub-int v0, v12, v11

    .line 483
    .line 484
    not-int v0, v0

    .line 485
    ushr-int/lit8 v0, v0, 0x1f

    .line 486
    .line 487
    const/16 v25, 0x8

    .line 488
    .line 489
    rsub-int/lit8 v0, v0, 0x8

    .line 490
    .line 491
    const/4 v1, 0x0

    .line 492
    :goto_13
    if-ge v1, v0, :cond_10

    .line 493
    .line 494
    and-long v26, v14, v18

    .line 495
    .line 496
    cmp-long v26, v26, v22

    .line 497
    .line 498
    if-gez v26, :cond_f

    .line 499
    .line 500
    shl-int/lit8 v26, v12, 0x3

    .line 501
    .line 502
    add-int v26, v26, v1

    .line 503
    .line 504
    :try_start_17
    aget-object v26, v24, v26

    .line 505
    .line 506
    check-cast v26, Lz0/L;

    .line 507
    .line 508
    invoke-interface/range {v26 .. v26}, Lz0/L;->z()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_9

    .line 509
    .line 510
    .line 511
    :cond_f
    move/from16 v26, v1

    .line 512
    .line 513
    const/16 v1, 0x8

    .line 514
    .line 515
    goto :goto_15

    .line 516
    :catchall_9
    move-exception v0

    .line 517
    :goto_14
    const/4 v14, 0x0

    .line 518
    goto :goto_17

    .line 519
    :goto_15
    shr-long/2addr v14, v1

    .line 520
    const/16 v16, 0x1

    .line 521
    .line 522
    add-int/lit8 v25, v26, 0x1

    .line 523
    .line 524
    move/from16 v1, v25

    .line 525
    .line 526
    goto :goto_13

    .line 527
    :cond_10
    const/16 v1, 0x8

    .line 528
    .line 529
    const/16 v16, 0x1

    .line 530
    .line 531
    if-ne v0, v1, :cond_13

    .line 532
    .line 533
    goto :goto_16

    .line 534
    :cond_11
    const/16 v1, 0x8

    .line 535
    .line 536
    const/16 v16, 0x1

    .line 537
    .line 538
    :goto_16
    if-eq v12, v11, :cond_13

    .line 539
    .line 540
    add-int/lit8 v12, v12, 0x1

    .line 541
    .line 542
    move-object v1, v13

    .line 543
    move-object/from16 v0, v24

    .line 544
    .line 545
    goto :goto_12

    .line 546
    :catchall_a
    move-exception v0

    .line 547
    move-object v13, v1

    .line 548
    goto :goto_14

    .line 549
    :cond_12
    move-object v13, v1

    .line 550
    :cond_13
    :try_start_18
    invoke-virtual {v7}, LF/L;->e()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_b

    .line 551
    .line 552
    .line 553
    goto :goto_19

    .line 554
    :catchall_b
    move-exception v0

    .line 555
    goto :goto_1a

    .line 556
    :goto_17
    :try_start_19
    invoke-virtual {v2, v0, v14}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 557
    .line 558
    .line 559
    invoke-static/range {v2 .. v9}, Lz0/Y0;->c(Lz0/U0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LF/L;LF/L;LF/L;LF/L;)V

    .line 560
    .line 561
    .line 562
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 563
    .line 564
    :try_start_1a
    invoke-virtual {v7}, LF/L;->e()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_b

    .line 565
    .line 566
    .line 567
    :try_start_1b
    invoke-static {v13}, LM0/g;->q(LM0/g;)V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_5

    .line 568
    .line 569
    .line 570
    :goto_18
    :try_start_1c
    invoke-virtual/range {v17 .. v17}, LM0/g;->c()V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_12

    .line 571
    .line 572
    .line 573
    goto/16 :goto_a

    .line 574
    .line 575
    :catchall_c
    move-exception v0

    .line 576
    :try_start_1d
    invoke-virtual {v7}, LF/L;->e()V

    .line 577
    .line 578
    .line 579
    throw v0

    .line 580
    :cond_14
    move-object v13, v1

    .line 581
    :goto_19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_b

    .line 582
    .line 583
    :try_start_1e
    invoke-static {v13}, LM0/g;->q(LM0/g;)V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_5

    .line 584
    .line 585
    .line 586
    :try_start_1f
    invoke-virtual/range {v17 .. v17}, LM0/g;->c()V

    .line 587
    .line 588
    .line 589
    iget-object v1, v2, Lz0/U0;->d:Ljava/lang/Object;

    .line 590
    .line 591
    monitor-enter v1
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_12

    .line 592
    :try_start_20
    invoke-virtual {v2}, Lz0/U0;->B()LNj/j;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_d

    .line 593
    .line 594
    .line 595
    :try_start_21
    monitor-exit v1

    .line 596
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    invoke-virtual {v0}, LM0/g;->m()V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v9}, LF/L;->e()V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v8}, LF/L;->e()V

    .line 607
    .line 608
    .line 609
    const/4 v14, 0x0

    .line 610
    iput-object v14, v2, Lz0/U0;->r:Ljava/util/LinkedHashSet;
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_12

    .line 611
    .line 612
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 613
    .line 614
    .line 615
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 616
    .line 617
    return-object v0

    .line 618
    :catchall_d
    move-exception v0

    .line 619
    :try_start_22
    monitor-exit v1

    .line 620
    throw v0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_12

    .line 621
    :goto_1a
    :try_start_23
    invoke-static {v13}, LM0/g;->q(LM0/g;)V

    .line 622
    .line 623
    .line 624
    throw v0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_5

    .line 625
    :goto_1b
    :try_start_24
    invoke-virtual/range {v17 .. v17}, LM0/g;->c()V

    .line 626
    .line 627
    .line 628
    throw v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_12

    .line 629
    :cond_15
    :goto_1c
    :try_start_25
    move-object v1, v3

    .line 630
    check-cast v1, Ljava/util/Collection;

    .line 631
    .line 632
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    const/4 v10, 0x0

    .line 637
    :goto_1d
    if-ge v10, v1, :cond_17

    .line 638
    .line 639
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v11

    .line 643
    check-cast v11, Lz0/L;

    .line 644
    .line 645
    invoke-virtual {v2, v11, v8}, Lz0/U0;->L(Lz0/L;LF/L;)Lz0/L;

    .line 646
    .line 647
    .line 648
    move-result-object v12

    .line 649
    if-eqz v12, :cond_16

    .line 650
    .line 651
    move-object v13, v5

    .line 652
    check-cast v13, Ljava/util/Collection;

    .line 653
    .line 654
    invoke-interface {v13, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 658
    .line 659
    goto :goto_1e

    .line 660
    :catchall_e
    move-exception v0

    .line 661
    const/4 v14, 0x0

    .line 662
    goto/16 :goto_2a

    .line 663
    .line 664
    :cond_16
    :goto_1e
    invoke-virtual {v9, v11}, LF/L;->d(Ljava/lang/Object;)Z
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_e

    .line 665
    .line 666
    .line 667
    const/16 v16, 0x1

    .line 668
    .line 669
    add-int/lit8 v10, v10, 0x1

    .line 670
    .line 671
    goto :goto_1d

    .line 672
    :cond_17
    :try_start_26
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 673
    .line 674
    .line 675
    invoke-virtual {v8}, LF/X;->c()Z

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    if-nez v1, :cond_19

    .line 680
    .line 681
    iget-object v1, v2, Lz0/U0;->j:LB0/c;

    .line 682
    .line 683
    iget v1, v1, LB0/c;->c:I

    .line 684
    .line 685
    if-eqz v1, :cond_18

    .line 686
    .line 687
    goto :goto_1f

    .line 688
    :cond_18
    const/16 v16, 0x1

    .line 689
    .line 690
    goto/16 :goto_25

    .line 691
    .line 692
    :cond_19
    :goto_1f
    iget-object v1, v2, Lz0/U0;->d:Ljava/lang/Object;

    .line 693
    .line 694
    monitor-enter v1
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_12

    .line 695
    :try_start_27
    invoke-virtual {v2}, Lz0/U0;->G()Ljava/util/List;

    .line 696
    .line 697
    .line 698
    move-result-object v10

    .line 699
    move-object v11, v10

    .line 700
    check-cast v11, Ljava/util/Collection;

    .line 701
    .line 702
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 703
    .line 704
    .line 705
    move-result v11

    .line 706
    const/4 v12, 0x0

    .line 707
    :goto_20
    if-ge v12, v11, :cond_1b

    .line 708
    .line 709
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object v13

    .line 713
    check-cast v13, Lz0/L;

    .line 714
    .line 715
    invoke-virtual {v9, v13}, LF/X;->a(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    move-result v15

    .line 719
    if-nez v15, :cond_1a

    .line 720
    .line 721
    invoke-interface {v13, v0}, Lz0/L;->n(Ljava/util/Set;)Z

    .line 722
    .line 723
    .line 724
    move-result v15

    .line 725
    if-eqz v15, :cond_1a

    .line 726
    .line 727
    move-object v15, v3

    .line 728
    check-cast v15, Ljava/util/Collection;

    .line 729
    .line 730
    invoke-interface {v15, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    :cond_1a
    const/16 v16, 0x1

    .line 734
    .line 735
    goto :goto_21

    .line 736
    :catchall_f
    move-exception v0

    .line 737
    goto/16 :goto_29

    .line 738
    .line 739
    :goto_21
    add-int/lit8 v12, v12, 0x1

    .line 740
    .line 741
    goto :goto_20

    .line 742
    :cond_1b
    iget-object v10, v2, Lz0/U0;->j:LB0/c;

    .line 743
    .line 744
    iget v11, v10, LB0/c;->c:I

    .line 745
    .line 746
    const/4 v12, 0x0

    .line 747
    const/4 v13, 0x0

    .line 748
    :goto_22
    if-ge v12, v11, :cond_1e

    .line 749
    .line 750
    iget-object v15, v10, LB0/c;->a:[Ljava/lang/Object;

    .line 751
    .line 752
    aget-object v15, v15, v12

    .line 753
    .line 754
    check-cast v15, Lz0/L;

    .line 755
    .line 756
    invoke-virtual {v9, v15}, LF/X;->a(Ljava/lang/Object;)Z

    .line 757
    .line 758
    .line 759
    move-result v17

    .line 760
    if-nez v17, :cond_1d

    .line 761
    .line 762
    invoke-interface {v3, v15}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 763
    .line 764
    .line 765
    move-result v17

    .line 766
    if-nez v17, :cond_1d

    .line 767
    .line 768
    move-object v14, v3

    .line 769
    check-cast v14, Ljava/util/Collection;

    .line 770
    .line 771
    invoke-interface {v14, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 772
    .line 773
    .line 774
    const/16 v16, 0x1

    .line 775
    .line 776
    add-int/lit8 v13, v13, 0x1

    .line 777
    .line 778
    :cond_1c
    :goto_23
    const/16 v16, 0x1

    .line 779
    .line 780
    goto :goto_24

    .line 781
    :cond_1d
    if-lez v13, :cond_1c

    .line 782
    .line 783
    iget-object v14, v10, LB0/c;->a:[Ljava/lang/Object;

    .line 784
    .line 785
    sub-int v15, v12, v13

    .line 786
    .line 787
    aget-object v17, v14, v12

    .line 788
    .line 789
    aput-object v17, v14, v15

    .line 790
    .line 791
    goto :goto_23

    .line 792
    :goto_24
    add-int/lit8 v12, v12, 0x1

    .line 793
    .line 794
    goto :goto_22

    .line 795
    :cond_1e
    const/16 v16, 0x1

    .line 796
    .line 797
    iget-object v12, v10, LB0/c;->a:[Ljava/lang/Object;

    .line 798
    .line 799
    sub-int v13, v11, v13

    .line 800
    .line 801
    const/4 v14, 0x0

    .line 802
    invoke-static {v12, v13, v11, v14}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 803
    .line 804
    .line 805
    iput v13, v10, LB0/c;->c:I

    .line 806
    .line 807
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_f

    .line 808
    .line 809
    :try_start_28
    monitor-exit v1

    .line 810
    :goto_25
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 811
    .line 812
    .line 813
    move-result v1
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_12

    .line 814
    if-eqz v1, :cond_20

    .line 815
    .line 816
    :try_start_29
    invoke-static {v4, v2}, Lz0/Y0;->i(Ljava/util/List;Lz0/U0;)V

    .line 817
    .line 818
    .line 819
    :goto_26
    move-object v1, v4

    .line 820
    check-cast v1, Ljava/util/Collection;

    .line 821
    .line 822
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 823
    .line 824
    .line 825
    move-result v1

    .line 826
    if-nez v1, :cond_20

    .line 827
    .line 828
    invoke-virtual {v2, v4, v8}, Lz0/U0;->K(Ljava/util/List;LF/L;)Ljava/util/List;

    .line 829
    .line 830
    .line 831
    move-result-object v1

    .line 832
    check-cast v1, Ljava/lang/Iterable;

    .line 833
    .line 834
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 835
    .line 836
    .line 837
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    :goto_27
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 842
    .line 843
    .line 844
    move-result v10

    .line 845
    if-eqz v10, :cond_1f

    .line 846
    .line 847
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v10

    .line 851
    invoke-virtual {v6, v10}, LF/L;->k(Ljava/lang/Object;)V

    .line 852
    .line 853
    .line 854
    goto :goto_27

    .line 855
    :cond_1f
    invoke-static {v4, v2}, Lz0/Y0;->i(Ljava/util/List;Lz0/U0;)V
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_10

    .line 856
    .line 857
    .line 858
    goto :goto_26

    .line 859
    :catchall_10
    move-exception v0

    .line 860
    const/4 v14, 0x0

    .line 861
    goto :goto_28

    .line 862
    :cond_20
    const/4 v12, 0x0

    .line 863
    goto/16 :goto_5

    .line 864
    .line 865
    :goto_28
    :try_start_2a
    invoke-virtual {v2, v0, v14}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 866
    .line 867
    .line 868
    invoke-static/range {v2 .. v9}, Lz0/Y0;->c(Lz0/U0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LF/L;LF/L;LF/L;LF/L;)V

    .line 869
    .line 870
    .line 871
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 872
    .line 873
    goto/16 :goto_a

    .line 874
    .line 875
    :goto_29
    monitor-exit v1

    .line 876
    throw v0
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_12

    .line 877
    :goto_2a
    :try_start_2b
    invoke-virtual {v2, v0, v14}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 878
    .line 879
    .line 880
    invoke-static/range {v2 .. v9}, Lz0/Y0;->c(Lz0/U0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LF/L;LF/L;LF/L;LF/L;)V

    .line 881
    .line 882
    .line 883
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_11

    .line 884
    .line 885
    :try_start_2c
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 886
    .line 887
    .line 888
    goto/16 :goto_a

    .line 889
    .line 890
    :goto_2b
    return-object v0

    .line 891
    :catchall_11
    move-exception v0

    .line 892
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 893
    .line 894
    .line 895
    throw v0

    .line 896
    :goto_2c
    monitor-exit v10

    .line 897
    throw v0
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_12

    .line 898
    :catchall_12
    move-exception v0

    .line 899
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 900
    .line 901
    .line 902
    throw v0

    .line 903
    :catchall_13
    move-exception v0

    .line 904
    monitor-exit v12

    .line 905
    throw v0
.end method
