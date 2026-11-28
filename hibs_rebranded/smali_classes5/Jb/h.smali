.class public LJb/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/util/Date;

.field public b:Ljava/util/Date;

.field public c:Ljava/util/Date;

.field public d:Ljava/util/Date;

.field public e:Ljava/util/Date;

.field public f:Ljava/util/Date;

.field public g:S

.field public h:S

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:LLb/C;

.field public r:LLb/C;

.field public s:[LLb/C;

.field public t:[LLb/C;

.field public u:[LLb/C;

.field public v:I

.field public w:I


# direct methods
.method public constructor <init>([B)V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, LJb/f;

    .line 7
    .line 8
    new-instance v2, Ljava/io/DataInputStream;

    .line 9
    .line 10
    new-instance v3, Ljava/io/ByteArrayInputStream;

    .line 11
    .line 12
    move-object/from16 v4, p1

    .line 13
    .line 14
    invoke-direct {v3, v4}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v2}, LJb/f;-><init>(Ljava/io/InputStream;)V

    .line 21
    .line 22
    .line 23
    const/16 v2, 0x14

    .line 24
    .line 25
    invoke-virtual {v0, v2}, LJb/f;->r(I)I

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, LJb/f;->e()Ljava/util/Date;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iput-object v2, v1, LJb/h;->a:Ljava/util/Date;

    .line 33
    .line 34
    invoke-virtual {v0}, LJb/f;->e()Ljava/util/Date;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iput-object v2, v1, LJb/h;->b:Ljava/util/Date;

    .line 39
    .line 40
    invoke-virtual {v0}, LJb/f;->e()Ljava/util/Date;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iput-object v2, v1, LJb/h;->c:Ljava/util/Date;

    .line 45
    .line 46
    invoke-virtual {v0}, LJb/f;->e()Ljava/util/Date;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iput-object v2, v1, LJb/h;->d:Ljava/util/Date;

    .line 51
    .line 52
    invoke-virtual {v0}, LJb/f;->e()Ljava/util/Date;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iput-object v2, v1, LJb/h;->e:Ljava/util/Date;

    .line 57
    .line 58
    invoke-virtual {v0}, LJb/f;->e()Ljava/util/Date;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iput-object v2, v1, LJb/h;->f:Ljava/util/Date;

    .line 63
    .line 64
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-virtual {v0}, LJb/f;->k()S

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    iput-short v8, v1, LJb/h;->g:S

    .line 93
    .line 94
    invoke-virtual {v0}, LJb/f;->k()S

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    iput-short v8, v1, LJb/h;->h:S

    .line 99
    .line 100
    invoke-virtual {v0}, LJb/f;->h()LLb/C;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    invoke-virtual {v0}, LJb/f;->h()LLb/C;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-virtual {v0}, LJb/f;->i()I

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    invoke-virtual {v0}, LJb/f;->i()I

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    invoke-virtual {v0}, LJb/f;->i()I

    .line 117
    .line 118
    .line 119
    move-result v12

    .line 120
    iput v12, v1, LJb/h;->w:I

    .line 121
    .line 122
    and-int/lit8 v13, v12, 0x20

    .line 123
    .line 124
    const/16 v14, 0x20

    .line 125
    .line 126
    if-ne v13, v14, :cond_0

    .line 127
    .line 128
    const/4 v13, 0x1

    .line 129
    goto :goto_0

    .line 130
    :cond_0
    const/4 v13, 0x0

    .line 131
    :goto_0
    const/16 v14, 0x200

    .line 132
    .line 133
    and-int/2addr v12, v14

    .line 134
    if-ne v12, v14, :cond_1

    .line 135
    .line 136
    const/4 v12, 0x1

    .line 137
    goto :goto_1

    .line 138
    :cond_1
    const/4 v12, 0x0

    .line 139
    :goto_1
    const/16 v14, 0x10

    .line 140
    .line 141
    invoke-virtual {v0, v14}, LJb/f;->r(I)I

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 145
    .line 146
    .line 147
    move-result-object v14

    .line 148
    invoke-virtual {v0}, LJb/f;->n()LJb/l;

    .line 149
    .line 150
    .line 151
    move-result-object v15

    .line 152
    invoke-virtual {v0}, LJb/f;->i()I

    .line 153
    .line 154
    .line 155
    move-result v16

    .line 156
    move-object/from16 v17, v9

    .line 157
    .line 158
    const/16 v9, 0x8

    .line 159
    .line 160
    invoke-virtual {v0, v9}, LJb/f;->r(I)I

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, LJb/f;->i()I

    .line 164
    .line 165
    .line 166
    move-result v9

    .line 167
    iput v9, v1, LJb/h;->v:I

    .line 168
    .line 169
    const/16 v9, 0x1c

    .line 170
    .line 171
    invoke-virtual {v0, v9}, LJb/f;->r(I)I

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, LJb/f;->i()I

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    invoke-virtual {v0}, LJb/f;->i()I

    .line 179
    .line 180
    .line 181
    move-result v18

    .line 182
    invoke-virtual {v0}, LJb/f;->i()I

    .line 183
    .line 184
    .line 185
    move-result v19

    .line 186
    move-object/from16 v20, v8

    .line 187
    .line 188
    invoke-virtual {v0}, LJb/f;->i()I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    invoke-virtual {v0}, LJb/f;->i()I

    .line 193
    .line 194
    .line 195
    move-result v21

    .line 196
    move/from16 v22, v8

    .line 197
    .line 198
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    invoke-virtual {v2, v8}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    iput-object v2, v1, LJb/h;->i:Ljava/lang/String;

    .line 207
    .line 208
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v3, v2}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    iput-object v2, v1, LJb/h;->j:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v4, v2}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    iput-object v2, v1, LJb/h;->k:Ljava/lang/String;

    .line 227
    .line 228
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v5, v2}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    iput-object v2, v1, LJb/h;->l:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v6, v2}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    iput-object v2, v1, LJb/h;->m:Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v7, v2}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    iput-object v2, v1, LJb/h;->n:Ljava/lang/String;

    .line 257
    .line 258
    const/4 v2, 0x0

    .line 259
    new-array v3, v2, [LJb/g;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 260
    .line 261
    const-string v2, " have "

    .line 262
    .line 263
    if-eqz v11, :cond_3

    .line 264
    .line 265
    :try_start_1
    invoke-virtual {v0}, LJb/f;->i()I

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    if-ne v3, v10, :cond_2

    .line 270
    .line 271
    new-array v3, v10, [LJb/g;

    .line 272
    .line 273
    const/4 v4, 0x0

    .line 274
    :goto_2
    if-ge v4, v10, :cond_3

    .line 275
    .line 276
    const/4 v5, 0x4

    .line 277
    invoke-virtual {v0, v5}, LJb/f;->a(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0}, LJb/f;->h()LLb/C;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    invoke-virtual {v0}, LJb/f;->i()I

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    new-instance v7, LJb/g;

    .line 289
    .line 290
    invoke-direct {v7, v5, v6}, LJb/g;-><init>(LLb/C;I)V

    .line 291
    .line 292
    .line 293
    aput-object v7, v3, v4

    .line 294
    .line 295
    add-int/lit8 v4, v4, 0x1

    .line 296
    .line 297
    goto :goto_2

    .line 298
    :catch_0
    move-exception v0

    .line 299
    goto/16 :goto_e

    .line 300
    .line 301
    :cond_2
    new-instance v0, LJb/b;

    .line 302
    .line 303
    new-instance v4, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 306
    .line 307
    .line 308
    const-string v5, "Invalid number of groups in PAC expect"

    .line 309
    .line 310
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    throw v0

    .line 330
    :cond_3
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-virtual {v14, v4}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    iput-object v4, v1, LJb/h;->o:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v0}, LJb/f;->m()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    invoke-virtual {v15, v4}, LJb/l;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    iput-object v4, v1, LJb/h;->p:Ljava/lang/String;

    .line 349
    .line 350
    const/4 v4, 0x0

    .line 351
    if-eqz v16, :cond_4

    .line 352
    .line 353
    invoke-virtual {v0}, LJb/f;->l()LLb/C;

    .line 354
    .line 355
    .line 356
    move-result-object v5

    .line 357
    :goto_3
    const/4 v6, 0x0

    .line 358
    goto :goto_4

    .line 359
    :cond_4
    move-object v5, v4

    .line 360
    goto :goto_3

    .line 361
    :goto_4
    new-array v7, v6, [LJb/j;

    .line 362
    .line 363
    if-eqz v13, :cond_8

    .line 364
    .line 365
    if-eqz v18, :cond_8

    .line 366
    .line 367
    invoke-virtual {v0}, LJb/f;->i()I

    .line 368
    .line 369
    .line 370
    move-result v6

    .line 371
    if-ne v6, v9, :cond_7

    .line 372
    .line 373
    new-array v7, v9, [LJb/j;

    .line 374
    .line 375
    new-array v6, v9, [I

    .line 376
    .line 377
    new-array v8, v9, [I

    .line 378
    .line 379
    const/4 v10, 0x0

    .line 380
    :goto_5
    if-ge v10, v9, :cond_5

    .line 381
    .line 382
    invoke-virtual {v0}, LJb/f;->i()I

    .line 383
    .line 384
    .line 385
    move-result v11

    .line 386
    aput v11, v6, v10

    .line 387
    .line 388
    invoke-virtual {v0}, LJb/f;->i()I

    .line 389
    .line 390
    .line 391
    move-result v11

    .line 392
    aput v11, v8, v10

    .line 393
    .line 394
    add-int/lit8 v10, v10, 0x1

    .line 395
    .line 396
    goto :goto_5

    .line 397
    :cond_5
    const/4 v10, 0x0

    .line 398
    :goto_6
    if-ge v10, v9, :cond_8

    .line 399
    .line 400
    aget v11, v6, v10

    .line 401
    .line 402
    if-eqz v11, :cond_6

    .line 403
    .line 404
    invoke-virtual {v0}, LJb/f;->l()LLb/C;

    .line 405
    .line 406
    .line 407
    move-result-object v11

    .line 408
    goto :goto_7

    .line 409
    :cond_6
    move-object v11, v4

    .line 410
    :goto_7
    new-instance v13, LJb/j;

    .line 411
    .line 412
    aget v14, v8, v10

    .line 413
    .line 414
    invoke-direct {v13, v11, v14}, LJb/j;-><init>(LLb/C;I)V

    .line 415
    .line 416
    .line 417
    aput-object v13, v7, v10

    .line 418
    .line 419
    add-int/lit8 v10, v10, 0x1

    .line 420
    .line 421
    goto :goto_6

    .line 422
    :cond_7
    new-instance v0, LJb/b;

    .line 423
    .line 424
    new-instance v3, Ljava/lang/StringBuilder;

    .line 425
    .line 426
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 427
    .line 428
    .line 429
    const-string v4, "Invalid number of SIDs in PAC expect"

    .line 430
    .line 431
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    throw v0

    .line 451
    :cond_8
    if-eqz v19, :cond_9

    .line 452
    .line 453
    invoke-virtual {v0}, LJb/f;->l()LLb/C;

    .line 454
    .line 455
    .line 456
    move-result-object v4

    .line 457
    :cond_9
    const/4 v6, 0x0

    .line 458
    new-array v8, v6, [LJb/g;

    .line 459
    .line 460
    if-eqz v12, :cond_c

    .line 461
    .line 462
    if-eqz v21, :cond_c

    .line 463
    .line 464
    invoke-virtual {v0}, LJb/f;->i()I

    .line 465
    .line 466
    .line 467
    move-result v6

    .line 468
    move/from16 v8, v22

    .line 469
    .line 470
    if-ne v6, v8, :cond_b

    .line 471
    .line 472
    new-array v2, v8, [LJb/g;

    .line 473
    .line 474
    const/4 v6, 0x0

    .line 475
    :goto_8
    if-ge v6, v8, :cond_a

    .line 476
    .line 477
    invoke-virtual {v0}, LJb/f;->l()LLb/C;

    .line 478
    .line 479
    .line 480
    move-result-object v9

    .line 481
    invoke-virtual {v0}, LJb/f;->i()I

    .line 482
    .line 483
    .line 484
    move-result v10

    .line 485
    new-instance v11, LJb/g;

    .line 486
    .line 487
    invoke-direct {v11, v9, v10}, LJb/g;-><init>(LLb/C;I)V

    .line 488
    .line 489
    .line 490
    aput-object v11, v2, v6

    .line 491
    .line 492
    add-int/lit8 v6, v6, 0x1

    .line 493
    .line 494
    goto :goto_8

    .line 495
    :cond_a
    move-object v8, v2

    .line 496
    goto :goto_9

    .line 497
    :cond_b
    new-instance v0, LJb/b;

    .line 498
    .line 499
    new-instance v3, Ljava/lang/StringBuilder;

    .line 500
    .line 501
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 502
    .line 503
    .line 504
    const-string v4, "Invalid number of Resource Groups in PAC expect"

    .line 505
    .line 506
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    invoke-direct {v0, v2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    throw v0

    .line 526
    :cond_c
    :goto_9
    array-length v0, v7

    .line 527
    new-array v0, v0, [LLb/C;

    .line 528
    .line 529
    iput-object v0, v1, LJb/h;->u:[LLb/C;

    .line 530
    .line 531
    const/4 v2, 0x0

    .line 532
    :goto_a
    array-length v0, v7

    .line 533
    if-ge v2, v0, :cond_d

    .line 534
    .line 535
    iget-object v0, v1, LJb/h;->u:[LLb/C;

    .line 536
    .line 537
    aget-object v6, v7, v2

    .line 538
    .line 539
    invoke-virtual {v6}, LJb/j;->b()LLb/C;

    .line 540
    .line 541
    .line 542
    move-result-object v6

    .line 543
    aput-object v6, v0, v2

    .line 544
    .line 545
    add-int/lit8 v2, v2, 0x1

    .line 546
    .line 547
    goto :goto_a

    .line 548
    :cond_d
    array-length v0, v8

    .line 549
    new-array v0, v0, [LLb/C;

    .line 550
    .line 551
    iput-object v0, v1, LJb/h;->t:[LLb/C;

    .line 552
    .line 553
    const/4 v2, 0x0

    .line 554
    :goto_b
    array-length v0, v8

    .line 555
    if-ge v2, v0, :cond_e

    .line 556
    .line 557
    iget-object v0, v1, LJb/h;->t:[LLb/C;

    .line 558
    .line 559
    new-instance v6, LLb/C;

    .line 560
    .line 561
    aget-object v7, v8, v2

    .line 562
    .line 563
    invoke-virtual {v7}, LJb/g;->b()LLb/C;

    .line 564
    .line 565
    .line 566
    move-result-object v7

    .line 567
    invoke-direct {v6, v4, v7}, LLb/C;-><init>(LLb/C;LLb/C;)V

    .line 568
    .line 569
    .line 570
    aput-object v6, v0, v2

    .line 571
    .line 572
    add-int/lit8 v2, v2, 0x1

    .line 573
    .line 574
    goto :goto_b

    .line 575
    :cond_e
    invoke-virtual/range {v20 .. v20}, LLb/C;->D()Z

    .line 576
    .line 577
    .line 578
    move-result v0

    .line 579
    if-nez v0, :cond_10

    .line 580
    .line 581
    invoke-virtual/range {v20 .. v20}, LLb/C;->C()Z

    .line 582
    .line 583
    .line 584
    move-result v0

    .line 585
    if-nez v0, :cond_10

    .line 586
    .line 587
    new-instance v0, LLb/C;

    .line 588
    .line 589
    move-object/from16 v2, v20

    .line 590
    .line 591
    invoke-direct {v0, v5, v2}, LLb/C;-><init>(LLb/C;LLb/C;)V

    .line 592
    .line 593
    .line 594
    iput-object v0, v1, LJb/h;->q:LLb/C;

    .line 595
    .line 596
    :cond_f
    const/4 v2, 0x0

    .line 597
    goto :goto_c

    .line 598
    :cond_10
    iget-object v0, v1, LJb/h;->u:[LLb/C;

    .line 599
    .line 600
    array-length v2, v0

    .line 601
    if-lez v2, :cond_f

    .line 602
    .line 603
    const/4 v2, 0x0

    .line 604
    aget-object v0, v0, v2

    .line 605
    .line 606
    iput-object v0, v1, LJb/h;->q:LLb/C;

    .line 607
    .line 608
    :goto_c
    new-instance v0, LLb/C;

    .line 609
    .line 610
    move-object/from16 v4, v17

    .line 611
    .line 612
    invoke-direct {v0, v5, v4}, LLb/C;-><init>(LLb/C;LLb/C;)V

    .line 613
    .line 614
    .line 615
    iput-object v0, v1, LJb/h;->r:LLb/C;

    .line 616
    .line 617
    array-length v0, v3

    .line 618
    new-array v0, v0, [LLb/C;

    .line 619
    .line 620
    iput-object v0, v1, LJb/h;->s:[LLb/C;

    .line 621
    .line 622
    const/4 v15, 0x0

    .line 623
    :goto_d
    array-length v0, v3

    .line 624
    if-ge v15, v0, :cond_11

    .line 625
    .line 626
    iget-object v0, v1, LJb/h;->s:[LLb/C;

    .line 627
    .line 628
    new-instance v2, LLb/C;

    .line 629
    .line 630
    aget-object v4, v3, v15

    .line 631
    .line 632
    invoke-virtual {v4}, LJb/g;->b()LLb/C;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    invoke-direct {v2, v5, v4}, LLb/C;-><init>(LLb/C;LLb/C;)V

    .line 637
    .line 638
    .line 639
    aput-object v2, v0, v15
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 640
    .line 641
    add-int/lit8 v15, v15, 0x1

    .line 642
    .line 643
    goto :goto_d

    .line 644
    :cond_11
    return-void

    .line 645
    :goto_e
    new-instance v2, LJb/b;

    .line 646
    .line 647
    const-string v3, "Malformed PAC"

    .line 648
    .line 649
    invoke-direct {v2, v3, v0}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 650
    .line 651
    .line 652
    throw v2
.end method


# virtual methods
.method public a()S
    .locals 1

    .line 1
    iget-short v0, p0, LJb/h;->h:S

    .line 2
    .line 3
    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()[LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->u:[LLb/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->r:LLb/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()[LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->s:[LLb/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->c:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->b:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()S
    .locals 1

    .line 1
    iget-short v0, p0, LJb/h;->g:S

    .line 2
    .line 3
    return v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->a:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->e:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->d:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->f:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()[LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->t:[LLb/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()I
    .locals 1

    .line 1
    iget v0, p0, LJb/h;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()I
    .locals 1

    .line 1
    iget v0, p0, LJb/h;->w:I

    .line 2
    .line 3
    return v0
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h;->q:LLb/C;

    .line 2
    .line 3
    return-object v0
.end method
