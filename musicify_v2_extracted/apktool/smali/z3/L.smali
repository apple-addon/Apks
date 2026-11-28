.class public final synthetic Lz3/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/e;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lz3/L;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 48

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    check-cast v1, Landroid/os/Bundle;

    .line 4
    .line 5
    sget-object v2, Lz3/M$b;->i:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    sget-object v4, Lz3/M$b;->j:Ljava/lang/String;

    .line 13
    .line 14
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v4, v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 20
    .line 21
    .line 22
    move-result-wide v7

    .line 23
    sget-object v4, Lz3/M$b;->k:Ljava/lang/String;

    .line 24
    .line 25
    const-wide/16 v9, 0x0

    .line 26
    .line 27
    invoke-virtual {v1, v4, v9, v10}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v11

    .line 31
    sget-object v4, Lz3/M$b;->l:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v1, v4, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    sget-object v13, Lz3/M$b;->m:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v13}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object v13

    .line 43
    if-eqz v13, :cond_11

    .line 44
    .line 45
    sget-object v15, Lz3/a;->h:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v13, v15}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 48
    .line 49
    .line 50
    move-result-object v15

    .line 51
    if-nez v15, :cond_0

    .line 52
    .line 53
    new-array v0, v3, [Lz3/a$a;

    .line 54
    .line 55
    move-object/from16 v18, v0

    .line 56
    .line 57
    goto/16 :goto_10

    .line 58
    .line 59
    :cond_0
    const/16 v16, 0x1

    .line 60
    .line 61
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    new-array v0, v0, [Lz3/a$a;

    .line 66
    .line 67
    move v14, v3

    .line 68
    :goto_0
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-ge v14, v5, :cond_10

    .line 73
    .line 74
    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Landroid/os/Bundle;

    .line 79
    .line 80
    sget-object v6, Lz3/a$a;->n:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v18

    .line 86
    sget-object v6, Lz3/a$a;->o:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v20

    .line 92
    sget-object v6, Lz3/a$a;->u:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v21

    .line 98
    sget-object v6, Lz3/a$a;->p:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v5, v6}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    sget-object v9, Lz3/a$a;->v:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v5, v9}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    sget-object v10, Lz3/a$a;->q:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v5, v10}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    sget-object v3, Lz3/a$a;->r:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v5, v3}, Landroid/os/BaseBundle;->getLongArray(Ljava/lang/String;)[J

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    move-object/from16 v32, v0

    .line 123
    .line 124
    sget-object v0, Lz3/a$a;->s:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v5, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v25

    .line 130
    sget-object v0, Lz3/a$a;->t:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v5, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v27

    .line 136
    sget-object v0, Lz3/a$a;->w:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v5, v0}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    move-object/from16 v17, v3

    .line 143
    .line 144
    sget-object v3, Lz3/a$a;->y:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v5, v3}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    move-object/from16 v22, v10

    .line 151
    .line 152
    sget-object v10, Lz3/a$a;->x:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v5, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    move-result v30

    .line 158
    sget-object v10, Lz3/a$a;->z:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v5, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result v31

    .line 164
    move-object/from16 v5, v17

    .line 165
    .line 166
    new-instance v17, Lz3/a$a;

    .line 167
    .line 168
    move-object/from16 v23, v5

    .line 169
    .line 170
    if-nez v22, :cond_1

    .line 171
    .line 172
    const/4 v10, 0x0

    .line 173
    new-array v5, v10, [I

    .line 174
    .line 175
    move-object/from16 v22, v5

    .line 176
    .line 177
    :cond_1
    if-eqz v9, :cond_4

    .line 178
    .line 179
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    new-array v5, v5, [Lz3/w;

    .line 184
    .line 185
    const/4 v6, 0x0

    .line 186
    :goto_1
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 187
    .line 188
    .line 189
    move-result v10

    .line 190
    if-ge v6, v10, :cond_3

    .line 191
    .line 192
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    check-cast v10, Landroid/os/Bundle;

    .line 197
    .line 198
    if-nez v10, :cond_2

    .line 199
    .line 200
    move-object/from16 v24, v5

    .line 201
    .line 202
    move/from16 v28, v6

    .line 203
    .line 204
    const/4 v6, 0x0

    .line 205
    move-object/from16 v5, p0

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_2
    move-object/from16 v24, v5

    .line 209
    .line 210
    move/from16 v28, v6

    .line 211
    .line 212
    move-object/from16 v5, p0

    .line 213
    .line 214
    iget v6, v5, Lz3/L;->a:I

    .line 215
    .line 216
    invoke-static {v6, v10}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    :goto_2
    aput-object v6, v24, v28

    .line 221
    .line 222
    add-int/lit8 v6, v28, 0x1

    .line 223
    .line 224
    move-object/from16 v5, v24

    .line 225
    .line 226
    goto :goto_1

    .line 227
    :cond_3
    move-object/from16 v24, v5

    .line 228
    .line 229
    move-object/from16 v5, p0

    .line 230
    .line 231
    move-object/from16 v5, v24

    .line 232
    .line 233
    :goto_3
    const/4 v10, 0x0

    .line 234
    goto/16 :goto_9

    .line 235
    .line 236
    :cond_4
    move-object/from16 v5, p0

    .line 237
    .line 238
    if-eqz v6, :cond_a

    .line 239
    .line 240
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 241
    .line 242
    .line 243
    move-result v9

    .line 244
    new-array v9, v9, [Lz3/w;

    .line 245
    .line 246
    const/4 v10, 0x0

    .line 247
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    if-ge v10, v5, :cond_9

    .line 252
    .line 253
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    move-object/from16 v34, v5

    .line 258
    .line 259
    check-cast v34, Landroid/net/Uri;

    .line 260
    .line 261
    if-nez v34, :cond_5

    .line 262
    .line 263
    move-object/from16 v24, v6

    .line 264
    .line 265
    move-object/from16 v28, v9

    .line 266
    .line 267
    move/from16 v29, v10

    .line 268
    .line 269
    const/16 v41, 0x0

    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_5
    sget-object v5, Lz3/w;->g:Lz3/w;

    .line 273
    .line 274
    new-instance v5, Lz3/w$c$a;

    .line 275
    .line 276
    invoke-direct {v5}, Lz3/w$c$a;-><init>()V

    .line 277
    .line 278
    .line 279
    move-object/from16 v24, v6

    .line 280
    .line 281
    new-instance v6, Lz3/w$e$a;

    .line 282
    .line 283
    invoke-direct {v6}, Lz3/w$e$a;-><init>()V

    .line 284
    .line 285
    .line 286
    sget-object v38, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 287
    .line 288
    sget-object v40, LUf/l0;->e:LUf/l0;

    .line 289
    .line 290
    move-object/from16 v28, v9

    .line 291
    .line 292
    new-instance v9, Lz3/w$f$a;

    .line 293
    .line 294
    invoke-direct {v9}, Lz3/w$f$a;-><init>()V

    .line 295
    .line 296
    .line 297
    sget-object v47, Lz3/w$h;->d:Lz3/w$h;

    .line 298
    .line 299
    move/from16 v29, v10

    .line 300
    .line 301
    iget-object v10, v6, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 302
    .line 303
    if-eqz v10, :cond_7

    .line 304
    .line 305
    iget-object v10, v6, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 306
    .line 307
    if-eqz v10, :cond_6

    .line 308
    .line 309
    goto :goto_5

    .line 310
    :cond_6
    const/4 v10, 0x0

    .line 311
    goto :goto_6

    .line 312
    :cond_7
    :goto_5
    move/from16 v10, v16

    .line 313
    .line 314
    :goto_6
    invoke-static {v10}, LF3/m;->y(Z)V

    .line 315
    .line 316
    .line 317
    new-instance v44, Lz3/w$g;

    .line 318
    .line 319
    iget-object v10, v6, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 320
    .line 321
    if-eqz v10, :cond_8

    .line 322
    .line 323
    new-instance v10, Lz3/w$e;

    .line 324
    .line 325
    invoke-direct {v10, v6}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 326
    .line 327
    .line 328
    move-object/from16 v36, v10

    .line 329
    .line 330
    goto :goto_7

    .line 331
    :cond_8
    const/16 v36, 0x0

    .line 332
    .line 333
    :goto_7
    const/16 v37, 0x0

    .line 334
    .line 335
    const/16 v39, 0x0

    .line 336
    .line 337
    const/16 v35, 0x0

    .line 338
    .line 339
    const-wide v41, -0x7fffffffffffffffL    # -4.9E-324

    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    move-object/from16 v33, v44

    .line 345
    .line 346
    invoke-direct/range {v33 .. v42}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 347
    .line 348
    .line 349
    new-instance v41, Lz3/w;

    .line 350
    .line 351
    new-instance v6, Lz3/w$d;

    .line 352
    .line 353
    invoke-direct {v6, v5}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 354
    .line 355
    .line 356
    new-instance v5, Lz3/w$f;

    .line 357
    .line 358
    invoke-direct {v5, v9}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 359
    .line 360
    .line 361
    sget-object v46, Lz3/y;->L:Lz3/y;

    .line 362
    .line 363
    const-string v42, ""

    .line 364
    .line 365
    move-object/from16 v45, v5

    .line 366
    .line 367
    move-object/from16 v43, v6

    .line 368
    .line 369
    invoke-direct/range {v41 .. v47}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 370
    .line 371
    .line 372
    :goto_8
    aput-object v41, v28, v29

    .line 373
    .line 374
    add-int/lit8 v10, v29, 0x1

    .line 375
    .line 376
    move-object/from16 v6, v24

    .line 377
    .line 378
    move-object/from16 v9, v28

    .line 379
    .line 380
    goto/16 :goto_4

    .line 381
    .line 382
    :cond_9
    move-object/from16 v28, v9

    .line 383
    .line 384
    move-object/from16 v5, v28

    .line 385
    .line 386
    goto/16 :goto_3

    .line 387
    .line 388
    :cond_a
    const/4 v10, 0x0

    .line 389
    new-array v5, v10, [Lz3/w;

    .line 390
    .line 391
    :goto_9
    if-nez v23, :cond_b

    .line 392
    .line 393
    new-array v6, v10, [J

    .line 394
    .line 395
    move-object/from16 v24, v6

    .line 396
    .line 397
    goto :goto_a

    .line 398
    :cond_b
    move-object/from16 v24, v23

    .line 399
    .line 400
    :goto_a
    if-nez v0, :cond_c

    .line 401
    .line 402
    new-array v0, v10, [Ljava/lang/String;

    .line 403
    .line 404
    :goto_b
    move-object/from16 v28, v0

    .line 405
    .line 406
    goto :goto_c

    .line 407
    :cond_c
    new-array v6, v10, [Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    check-cast v0, [Ljava/lang/String;

    .line 414
    .line 415
    goto :goto_b

    .line 416
    :goto_c
    if-nez v3, :cond_e

    .line 417
    .line 418
    new-array v0, v10, [Lz3/a$b;

    .line 419
    .line 420
    :cond_d
    move-object/from16 v29, v0

    .line 421
    .line 422
    move-object/from16 v23, v5

    .line 423
    .line 424
    goto :goto_f

    .line 425
    :cond_e
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    new-array v0, v0, [Lz3/a$b;

    .line 430
    .line 431
    const/4 v10, 0x0

    .line 432
    :goto_d
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 433
    .line 434
    .line 435
    move-result v6

    .line 436
    if-ge v10, v6, :cond_d

    .line 437
    .line 438
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v6

    .line 442
    check-cast v6, Landroid/os/Bundle;

    .line 443
    .line 444
    if-nez v6, :cond_f

    .line 445
    .line 446
    const/16 v33, 0x0

    .line 447
    .line 448
    goto :goto_e

    .line 449
    :cond_f
    new-instance v33, Lz3/a$b;

    .line 450
    .line 451
    sget-object v9, Lz3/a$b;->d:Ljava/lang/String;

    .line 452
    .line 453
    invoke-virtual {v6, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 454
    .line 455
    .line 456
    move-result-wide v34

    .line 457
    sget-object v9, Lz3/a$b;->e:Ljava/lang/String;

    .line 458
    .line 459
    invoke-virtual {v6, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 460
    .line 461
    .line 462
    move-result-wide v37

    .line 463
    sget-object v9, Lz3/a$b;->f:Ljava/lang/String;

    .line 464
    .line 465
    invoke-virtual {v6, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v36

    .line 469
    invoke-direct/range {v33 .. v38}, Lz3/a$b;-><init>(JLjava/lang/String;J)V

    .line 470
    .line 471
    .line 472
    :goto_e
    aput-object v33, v0, v10

    .line 473
    .line 474
    add-int/lit8 v10, v10, 0x1

    .line 475
    .line 476
    goto :goto_d

    .line 477
    :goto_f
    invoke-direct/range {v17 .. v31}, Lz3/a$a;-><init>(JII[I[Lz3/w;[JJZ[Ljava/lang/String;[Lz3/a$b;ZZ)V

    .line 478
    .line 479
    .line 480
    aput-object v17, v32, v14

    .line 481
    .line 482
    add-int/lit8 v14, v14, 0x1

    .line 483
    .line 484
    move-object/from16 v0, v32

    .line 485
    .line 486
    const/4 v3, 0x0

    .line 487
    const-wide/16 v9, 0x0

    .line 488
    .line 489
    goto/16 :goto_0

    .line 490
    .line 491
    :cond_10
    move-object/from16 v32, v0

    .line 492
    .line 493
    move-object/from16 v18, v32

    .line 494
    .line 495
    :goto_10
    sget-object v0, Lz3/a;->i:Ljava/lang/String;

    .line 496
    .line 497
    const-wide/16 v5, 0x0

    .line 498
    .line 499
    invoke-virtual {v13, v0, v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 500
    .line 501
    .line 502
    move-result-wide v19

    .line 503
    sget-object v0, Lz3/a;->j:Ljava/lang/String;

    .line 504
    .line 505
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    invoke-virtual {v13, v0, v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 511
    .line 512
    .line 513
    move-result-wide v21

    .line 514
    sget-object v0, Lz3/a;->k:Ljava/lang/String;

    .line 515
    .line 516
    const/4 v10, 0x0

    .line 517
    invoke-virtual {v13, v0, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 518
    .line 519
    .line 520
    move-result v23

    .line 521
    new-instance v17, Lz3/a;

    .line 522
    .line 523
    invoke-direct/range {v17 .. v23}, Lz3/a;-><init>([Lz3/a$a;JJI)V

    .line 524
    .line 525
    .line 526
    :goto_11
    move-object/from16 v0, v17

    .line 527
    .line 528
    goto :goto_12

    .line 529
    :cond_11
    sget-object v17, Lz3/a;->f:Lz3/a;

    .line 530
    .line 531
    goto :goto_11

    .line 532
    :goto_12
    sget-object v3, Lz3/M$b;->n:Ljava/lang/String;

    .line 533
    .line 534
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    new-instance v3, Lz3/M$b;

    .line 539
    .line 540
    invoke-direct {v3}, Lz3/M$b;-><init>()V

    .line 541
    .line 542
    .line 543
    const/4 v5, 0x0

    .line 544
    iput-object v5, v3, Lz3/M$b;->a:Ljava/lang/Object;

    .line 545
    .line 546
    iput-object v5, v3, Lz3/M$b;->b:Ljava/lang/Object;

    .line 547
    .line 548
    iput v2, v3, Lz3/M$b;->c:I

    .line 549
    .line 550
    iput-wide v7, v3, Lz3/M$b;->d:J

    .line 551
    .line 552
    iput-wide v11, v3, Lz3/M$b;->e:J

    .line 553
    .line 554
    iput-object v0, v3, Lz3/M$b;->g:Lz3/a;

    .line 555
    .line 556
    iput-boolean v4, v3, Lz3/M$b;->f:Z

    .line 557
    .line 558
    iput-object v1, v3, Lz3/M$b;->h:Ljava/lang/String;

    .line 559
    .line 560
    return-object v3
.end method
