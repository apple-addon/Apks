.class public final Lj5/j$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj5/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method public static a(Ljava/lang/String;Lo5/a;)Lj5/j;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v3, "PRAGMA table_info(`"

    .line 8
    .line 9
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v3, "`)"

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :try_start_0
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 29
    .line 30
    .line 31
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 32
    const-wide/16 v7, 0x0

    .line 33
    .line 34
    const-string v9, "name"

    .line 35
    .line 36
    if-nez v4, :cond_0

    .line 37
    .line 38
    :try_start_1
    sget-object v4, Lbi/y;->a:Lbi/y;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :goto_0
    move-object v1, v0

    .line 45
    goto/16 :goto_e

    .line 46
    .line 47
    :cond_0
    :try_start_2
    invoke-static {v2, v9}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    const-string v11, "type"

    .line 52
    .line 53
    invoke-static {v2, v11}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    const-string v12, "notnull"

    .line 58
    .line 59
    invoke-static {v2, v12}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    const-string v13, "pk"

    .line 64
    .line 65
    invoke-static {v2, v13}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v13

    .line 69
    const-string v14, "dflt_value"

    .line 70
    .line 71
    invoke-static {v2, v14}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v14

    .line 75
    new-instance v15, Lci/c;

    .line 76
    .line 77
    invoke-direct {v15}, Lci/c;-><init>()V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-interface {v2, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v18

    .line 84
    invoke-interface {v2, v11}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v19

    .line 88
    invoke-interface {v2, v12}, Lo5/c;->n0(I)J

    .line 89
    .line 90
    .line 91
    move-result-wide v16

    .line 92
    cmp-long v16, v16, v7

    .line 93
    .line 94
    if-eqz v16, :cond_2

    .line 95
    .line 96
    const/16 v21, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    const/16 v21, 0x0

    .line 100
    .line 101
    :goto_1
    invoke-interface {v2, v13}, Lo5/c;->n0(I)J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    long-to-int v5, v5

    .line 106
    invoke-interface {v2, v14}, Lo5/c;->N(I)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_3

    .line 111
    .line 112
    const/16 v20, 0x0

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    invoke-interface {v2, v14}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    move-object/from16 v20, v6

    .line 120
    .line 121
    :goto_2
    new-instance v16, Lj5/j$a;

    .line 122
    .line 123
    const/16 v22, 0x2

    .line 124
    .line 125
    move/from16 v17, v5

    .line 126
    .line 127
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 128
    .line 129
    .line 130
    move-object/from16 v6, v16

    .line 131
    .line 132
    move-object/from16 v5, v18

    .line 133
    .line 134
    invoke-virtual {v15, v5, v6}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-nez v5, :cond_1

    .line 142
    .line 143
    invoke-virtual {v15}, Lci/c;->b()Lci/c;

    .line 144
    .line 145
    .line 146
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 147
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 148
    .line 149
    .line 150
    :goto_3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v5, "PRAGMA foreign_key_list(`"

    .line 153
    .line 154
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-interface {v1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    :try_start_3
    const-string v5, "id"

    .line 172
    .line 173
    invoke-static {v2, v5}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    const-string v6, "seq"

    .line 178
    .line 179
    invoke-static {v2, v6}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    const-string v11, "table"

    .line 184
    .line 185
    invoke-static {v2, v11}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v11

    .line 189
    const-string v12, "on_delete"

    .line 190
    .line 191
    invoke-static {v2, v12}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    move-result v12

    .line 195
    const-string v13, "on_update"

    .line 196
    .line 197
    invoke-static {v2, v13}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    invoke-static {v2}, Lj5/i;->b(Lo5/c;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v14

    .line 205
    invoke-interface {v2}, Lo5/c;->reset()V

    .line 206
    .line 207
    .line 208
    new-instance v15, Lci/i;

    .line 209
    .line 210
    invoke-direct {v15}, Lci/i;-><init>()V

    .line 211
    .line 212
    .line 213
    :goto_4
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 214
    .line 215
    .line 216
    move-result v16

    .line 217
    if-eqz v16, :cond_8

    .line 218
    .line 219
    invoke-interface {v2, v6}, Lo5/c;->n0(I)J

    .line 220
    .line 221
    .line 222
    move-result-wide v16

    .line 223
    cmp-long v16, v16, v7

    .line 224
    .line 225
    if-eqz v16, :cond_4

    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_4
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 229
    .line 230
    .line 231
    move-result-wide v7

    .line 232
    long-to-int v7, v7

    .line 233
    new-instance v8, Ljava/util/ArrayList;

    .line 234
    .line 235
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 236
    .line 237
    .line 238
    new-instance v10, Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 241
    .line 242
    .line 243
    move-object/from16 v19, v14

    .line 244
    .line 245
    check-cast v19, Ljava/lang/Iterable;

    .line 246
    .line 247
    move/from16 v20, v5

    .line 248
    .line 249
    new-instance v5, Ljava/util/ArrayList;

    .line 250
    .line 251
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 252
    .line 253
    .line 254
    invoke-interface/range {v19 .. v19}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v19

    .line 258
    :goto_5
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v21

    .line 262
    if-eqz v21, :cond_6

    .line 263
    .line 264
    move/from16 v21, v6

    .line 265
    .line 266
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    move-object/from16 v22, v14

    .line 271
    .line 272
    move-object v14, v6

    .line 273
    check-cast v14, Lj5/e;

    .line 274
    .line 275
    iget v14, v14, Lj5/e;->a:I

    .line 276
    .line 277
    if-ne v14, v7, :cond_5

    .line 278
    .line 279
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    :cond_5
    move/from16 v6, v21

    .line 283
    .line 284
    move-object/from16 v14, v22

    .line 285
    .line 286
    goto :goto_5

    .line 287
    :catchall_0
    move-exception v0

    .line 288
    move-object v1, v0

    .line 289
    goto/16 :goto_d

    .line 290
    .line 291
    :cond_6
    move/from16 v21, v6

    .line 292
    .line 293
    move-object/from16 v22, v14

    .line 294
    .line 295
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 300
    .line 301
    .line 302
    move-result v6

    .line 303
    if-eqz v6, :cond_7

    .line 304
    .line 305
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    check-cast v6, Lj5/e;

    .line 310
    .line 311
    iget-object v7, v6, Lj5/e;->c:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    iget-object v6, v6, Lj5/e;->d:Ljava/lang/String;

    .line 317
    .line 318
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    goto :goto_6

    .line 322
    :cond_7
    new-instance v23, Lj5/j$c;

    .line 323
    .line 324
    invoke-interface {v2, v11}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v24

    .line 328
    invoke-interface {v2, v12}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v25

    .line 332
    invoke-interface {v2, v13}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v26

    .line 336
    move-object/from16 v27, v8

    .line 337
    .line 338
    move-object/from16 v28, v10

    .line 339
    .line 340
    invoke-direct/range {v23 .. v28}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 341
    .line 342
    .line 343
    move-object/from16 v5, v23

    .line 344
    .line 345
    invoke-virtual {v15, v5}, Lci/i;->add(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move/from16 v5, v20

    .line 349
    .line 350
    move/from16 v6, v21

    .line 351
    .line 352
    move-object/from16 v14, v22

    .line 353
    .line 354
    const-wide/16 v7, 0x0

    .line 355
    .line 356
    goto/16 :goto_4

    .line 357
    .line 358
    :cond_8
    invoke-static {v15}, LG/b;->e(Lci/i;)Lci/i;

    .line 359
    .line 360
    .line 361
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 362
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 363
    .line 364
    .line 365
    new-instance v2, Ljava/lang/StringBuilder;

    .line 366
    .line 367
    const-string v6, "PRAGMA index_list(`"

    .line 368
    .line 369
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-interface {v1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    :try_start_4
    invoke-static {v2, v9}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 387
    .line 388
    .line 389
    move-result v3

    .line 390
    const-string v6, "origin"

    .line 391
    .line 392
    invoke-static {v2, v6}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 393
    .line 394
    .line 395
    move-result v6

    .line 396
    const-string v7, "unique"

    .line 397
    .line 398
    invoke-static {v2, v7}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 399
    .line 400
    .line 401
    move-result v7

    .line 402
    const/4 v8, -0x1

    .line 403
    if-eq v3, v8, :cond_e

    .line 404
    .line 405
    if-eq v6, v8, :cond_e

    .line 406
    .line 407
    if-ne v7, v8, :cond_9

    .line 408
    .line 409
    goto :goto_a

    .line 410
    :cond_9
    new-instance v8, Lci/i;

    .line 411
    .line 412
    invoke-direct {v8}, Lci/i;-><init>()V

    .line 413
    .line 414
    .line 415
    :goto_7
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 416
    .line 417
    .line 418
    move-result v9

    .line 419
    if-eqz v9, :cond_d

    .line 420
    .line 421
    invoke-interface {v2, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    const-string v10, "c"

    .line 426
    .line 427
    invoke-virtual {v10, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v9

    .line 431
    if-nez v9, :cond_a

    .line 432
    .line 433
    goto :goto_7

    .line 434
    :cond_a
    invoke-interface {v2, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v9

    .line 438
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 439
    .line 440
    .line 441
    move-result-wide v10

    .line 442
    const-wide/16 v12, 0x1

    .line 443
    .line 444
    cmp-long v10, v10, v12

    .line 445
    .line 446
    if-nez v10, :cond_b

    .line 447
    .line 448
    const/4 v10, 0x1

    .line 449
    goto :goto_8

    .line 450
    :cond_b
    const/4 v10, 0x0

    .line 451
    :goto_8
    invoke-static {v1, v9, v10}, Lj5/i;->c(Lo5/a;Ljava/lang/String;Z)Lj5/j$d;

    .line 452
    .line 453
    .line 454
    move-result-object v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 455
    if-nez v9, :cond_c

    .line 456
    .line 457
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 458
    .line 459
    .line 460
    :goto_9
    const/4 v10, 0x0

    .line 461
    goto :goto_b

    .line 462
    :cond_c
    :try_start_5
    invoke-virtual {v8, v9}, Lci/i;->add(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    goto :goto_7

    .line 466
    :catchall_1
    move-exception v0

    .line 467
    move-object v1, v0

    .line 468
    goto :goto_c

    .line 469
    :cond_d
    invoke-static {v8}, LG/b;->e(Lci/i;)Lci/i;

    .line 470
    .line 471
    .line 472
    move-result-object v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 473
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 474
    .line 475
    .line 476
    goto :goto_b

    .line 477
    :cond_e
    :goto_a
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 478
    .line 479
    .line 480
    goto :goto_9

    .line 481
    :goto_b
    new-instance v1, Lj5/j;

    .line 482
    .line 483
    invoke-direct {v1, v0, v4, v5, v10}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 484
    .line 485
    .line 486
    return-object v1

    .line 487
    :goto_c
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 488
    :catchall_2
    move-exception v0

    .line 489
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 490
    .line 491
    .line 492
    throw v0

    .line 493
    :goto_d
    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 494
    :catchall_3
    move-exception v0

    .line 495
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 496
    .line 497
    .line 498
    throw v0

    .line 499
    :catchall_4
    move-exception v0

    .line 500
    goto/16 :goto_0

    .line 501
    .line 502
    :goto_e
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 503
    :catchall_5
    move-exception v0

    .line 504
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 505
    .line 506
    .line 507
    throw v0
.end method
