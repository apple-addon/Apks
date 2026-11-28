.class public final synthetic Lq0/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:I

.field public final synthetic e:LS/t1;

.field public final synthetic f:Lq0/y0;

.field public final synthetic g:LH0/h;

.field public final synthetic h:LH0/h;


# direct methods
.method public synthetic constructor <init>(LH0/h;LH0/h;LH0/h;ILS/t1;Lq0/y0;LH0/h;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/x0;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/x0;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/x0;->c:LH0/h;

    .line 9
    .line 10
    iput p4, p0, Lq0/x0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lq0/x0;->e:LS/t1;

    .line 13
    .line 14
    iput-object p6, p0, Lq0/x0;->f:Lq0/y0;

    .line 15
    .line 16
    iput-object p7, p0, Lq0/x0;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lq0/x0;->h:LH0/h;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lm1/N0;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, LO1/a;

    .line 10
    .line 11
    iget-wide v3, v2, LO1/a;->a:J

    .line 12
    .line 13
    invoke-static {v3, v4}, LO1/a;->h(J)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget-wide v4, v2, LO1/a;->a:J

    .line 18
    .line 19
    invoke-static {v4, v5}, LO1/a;->g(J)I

    .line 20
    .line 21
    .line 22
    move-result v13

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    iget-wide v4, v2, LO1/a;->a:J

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/16 v10, 0xa

    .line 30
    .line 31
    invoke-static/range {v4 .. v10}, LO1/a;->a(JIIIII)J

    .line 32
    .line 33
    .line 34
    move-result-wide v14

    .line 35
    sget-object v2, Lq0/A0;->TopBar:Lq0/A0;

    .line 36
    .line 37
    iget-object v4, v0, Lq0/x0;->a:LH0/h;

    .line 38
    .line 39
    invoke-interface {v1, v2, v4}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v8, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-direct {v8, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    .line 51
    .line 52
    move-object v4, v2

    .line 53
    check-cast v4, Ljava/util/Collection;

    .line 54
    .line 55
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    const/4 v5, 0x0

    .line 60
    move v6, v5

    .line 61
    :goto_0
    if-ge v6, v4, :cond_0

    .line 62
    .line 63
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    check-cast v7, Lm1/Z;

    .line 68
    .line 69
    invoke-interface {v7, v14, v15}, Lm1/Z;->z(J)Lm1/y0;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    add-int/lit8 v6, v6, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const/4 v4, 0x1

    .line 84
    if-eqz v2, :cond_1

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    goto :goto_2

    .line 88
    :cond_1
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    move-object v7, v2

    .line 93
    check-cast v7, Lm1/y0;

    .line 94
    .line 95
    iget v7, v7, Lm1/y0;->b:I

    .line 96
    .line 97
    invoke-static {v8}, Lbi/o;->s(Ljava/util/List;)I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-gt v4, v9, :cond_3

    .line 102
    .line 103
    move v10, v4

    .line 104
    :goto_1
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    move-object v12, v11

    .line 109
    check-cast v12, Lm1/y0;

    .line 110
    .line 111
    iget v12, v12, Lm1/y0;->b:I

    .line 112
    .line 113
    if-ge v7, v12, :cond_2

    .line 114
    .line 115
    move-object v2, v11

    .line 116
    move v7, v12

    .line 117
    :cond_2
    if-eq v10, v9, :cond_3

    .line 118
    .line 119
    add-int/lit8 v10, v10, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_3
    :goto_2
    check-cast v2, Lm1/y0;

    .line 123
    .line 124
    if-eqz v2, :cond_4

    .line 125
    .line 126
    iget v2, v2, Lm1/y0;->b:I

    .line 127
    .line 128
    move v12, v2

    .line 129
    goto :goto_3

    .line 130
    :cond_4
    move v12, v5

    .line 131
    :goto_3
    sget-object v2, Lq0/A0;->Snackbar:Lq0/A0;

    .line 132
    .line 133
    iget-object v7, v0, Lq0/x0;->b:LH0/h;

    .line 134
    .line 135
    invoke-interface {v1, v2, v7}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    new-instance v9, Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    invoke-direct {v9, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 146
    .line 147
    .line 148
    move-object v7, v2

    .line 149
    check-cast v7, Ljava/util/Collection;

    .line 150
    .line 151
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    move v10, v5

    .line 156
    :goto_4
    iget-object v11, v0, Lq0/x0;->e:LS/t1;

    .line 157
    .line 158
    if-ge v10, v7, :cond_5

    .line 159
    .line 160
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v16

    .line 164
    move-object/from16 v6, v16

    .line 165
    .line 166
    check-cast v6, Lm1/Z;

    .line 167
    .line 168
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-interface {v11, v1, v4}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    invoke-interface {v11, v1, v5}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    invoke-interface {v11, v1}, LS/t1;->a(LO1/c;)I

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    neg-int v4, v4

    .line 189
    sub-int/2addr v4, v5

    .line 190
    neg-int v5, v11

    .line 191
    invoke-static {v4, v5, v14, v15}, LO1/b;->i(IIJ)J

    .line 192
    .line 193
    .line 194
    move-result-wide v4

    .line 195
    invoke-interface {v6, v4, v5}, Lm1/Z;->z(J)Lm1/y0;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    add-int/lit8 v10, v10, 0x1

    .line 203
    .line 204
    const/4 v4, 0x1

    .line 205
    const/4 v5, 0x0

    .line 206
    goto :goto_4

    .line 207
    :cond_5
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-eqz v2, :cond_6

    .line 212
    .line 213
    const/4 v4, 0x0

    .line 214
    goto :goto_6

    .line 215
    :cond_6
    const/4 v2, 0x0

    .line 216
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    move-object v2, v4

    .line 221
    check-cast v2, Lm1/y0;

    .line 222
    .line 223
    iget v2, v2, Lm1/y0;->b:I

    .line 224
    .line 225
    invoke-static {v9}, Lbi/o;->s(Ljava/util/List;)I

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    const/4 v6, 0x1

    .line 230
    if-gt v6, v5, :cond_9

    .line 231
    .line 232
    move-object v6, v4

    .line 233
    move v4, v2

    .line 234
    const/4 v2, 0x1

    .line 235
    :goto_5
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    move-object v10, v7

    .line 240
    check-cast v10, Lm1/y0;

    .line 241
    .line 242
    iget v10, v10, Lm1/y0;->b:I

    .line 243
    .line 244
    if-ge v4, v10, :cond_7

    .line 245
    .line 246
    move-object v6, v7

    .line 247
    move v4, v10

    .line 248
    :cond_7
    if-eq v2, v5, :cond_8

    .line 249
    .line 250
    add-int/lit8 v2, v2, 0x1

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_8
    move-object v4, v6

    .line 254
    :cond_9
    :goto_6
    check-cast v4, Lm1/y0;

    .line 255
    .line 256
    if-eqz v4, :cond_a

    .line 257
    .line 258
    iget v2, v4, Lm1/y0;->b:I

    .line 259
    .line 260
    goto :goto_7

    .line 261
    :cond_a
    const/4 v2, 0x0

    .line 262
    :goto_7
    sget-object v4, Lq0/A0;->Fab:Lq0/A0;

    .line 263
    .line 264
    iget-object v5, v0, Lq0/x0;->c:LH0/h;

    .line 265
    .line 266
    invoke-interface {v1, v4, v5}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    new-instance v5, Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 277
    .line 278
    .line 279
    move-object v6, v4

    .line 280
    check-cast v6, Ljava/util/Collection;

    .line 281
    .line 282
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 283
    .line 284
    .line 285
    move-result v6

    .line 286
    const/4 v7, 0x0

    .line 287
    :goto_8
    if-ge v7, v6, :cond_b

    .line 288
    .line 289
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v10

    .line 293
    check-cast v10, Lm1/Z;

    .line 294
    .line 295
    move/from16 v17, v2

    .line 296
    .line 297
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-interface {v11, v1, v2}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    move-object/from16 v18, v4

    .line 306
    .line 307
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-interface {v11, v1, v4}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 312
    .line 313
    .line 314
    move-result v4

    .line 315
    move/from16 v19, v4

    .line 316
    .line 317
    invoke-interface {v11, v1}, LS/t1;->a(LO1/c;)I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    neg-int v2, v2

    .line 322
    sub-int v2, v2, v19

    .line 323
    .line 324
    neg-int v4, v4

    .line 325
    move/from16 v19, v6

    .line 326
    .line 327
    move/from16 v20, v7

    .line 328
    .line 329
    invoke-static {v2, v4, v14, v15}, LO1/b;->i(IIJ)J

    .line 330
    .line 331
    .line 332
    move-result-wide v6

    .line 333
    invoke-interface {v10, v6, v7}, Lm1/Z;->z(J)Lm1/y0;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    add-int/lit8 v7, v20, 0x1

    .line 341
    .line 342
    move/from16 v2, v17

    .line 343
    .line 344
    move-object/from16 v4, v18

    .line 345
    .line 346
    move/from16 v6, v19

    .line 347
    .line 348
    goto :goto_8

    .line 349
    :cond_b
    move/from16 v17, v2

    .line 350
    .line 351
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    sget v4, Lq0/z0;->b:F

    .line 356
    .line 357
    if-nez v2, :cond_1b

    .line 358
    .line 359
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-eqz v2, :cond_c

    .line 364
    .line 365
    move-object/from16 v21, v8

    .line 366
    .line 367
    const/4 v6, 0x0

    .line 368
    goto :goto_a

    .line 369
    :cond_c
    const/4 v2, 0x0

    .line 370
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v6

    .line 374
    move-object v2, v6

    .line 375
    check-cast v2, Lm1/y0;

    .line 376
    .line 377
    iget v2, v2, Lm1/y0;->a:I

    .line 378
    .line 379
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 380
    .line 381
    .line 382
    move-result v7

    .line 383
    const/4 v10, 0x1

    .line 384
    if-gt v10, v7, :cond_f

    .line 385
    .line 386
    move-object v10, v6

    .line 387
    move v6, v2

    .line 388
    const/4 v2, 0x1

    .line 389
    :goto_9
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v18

    .line 393
    move-object/from16 v21, v8

    .line 394
    .line 395
    move-object/from16 v8, v18

    .line 396
    .line 397
    check-cast v8, Lm1/y0;

    .line 398
    .line 399
    iget v8, v8, Lm1/y0;->a:I

    .line 400
    .line 401
    if-ge v6, v8, :cond_d

    .line 402
    .line 403
    move v6, v8

    .line 404
    move-object/from16 v10, v18

    .line 405
    .line 406
    :cond_d
    if-eq v2, v7, :cond_e

    .line 407
    .line 408
    add-int/lit8 v2, v2, 0x1

    .line 409
    .line 410
    move-object/from16 v8, v21

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_e
    move-object v6, v10

    .line 414
    goto :goto_a

    .line 415
    :cond_f
    move-object/from16 v21, v8

    .line 416
    .line 417
    :goto_a
    check-cast v6, Lm1/y0;

    .line 418
    .line 419
    if-eqz v6, :cond_10

    .line 420
    .line 421
    iget v2, v6, Lm1/y0;->a:I

    .line 422
    .line 423
    goto :goto_b

    .line 424
    :cond_10
    const/4 v2, 0x0

    .line 425
    :goto_b
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 426
    .line 427
    .line 428
    move-result v6

    .line 429
    if-eqz v6, :cond_11

    .line 430
    .line 431
    move/from16 v19, v2

    .line 432
    .line 433
    const/4 v7, 0x0

    .line 434
    goto :goto_d

    .line 435
    :cond_11
    const/4 v6, 0x0

    .line 436
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v7

    .line 440
    move-object v6, v7

    .line 441
    check-cast v6, Lm1/y0;

    .line 442
    .line 443
    iget v6, v6, Lm1/y0;->b:I

    .line 444
    .line 445
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 446
    .line 447
    .line 448
    move-result v8

    .line 449
    const/4 v10, 0x1

    .line 450
    if-gt v10, v8, :cond_14

    .line 451
    .line 452
    move-object v10, v7

    .line 453
    move v7, v6

    .line 454
    const/4 v6, 0x1

    .line 455
    :goto_c
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v18

    .line 459
    move/from16 v19, v2

    .line 460
    .line 461
    move-object/from16 v2, v18

    .line 462
    .line 463
    check-cast v2, Lm1/y0;

    .line 464
    .line 465
    iget v2, v2, Lm1/y0;->b:I

    .line 466
    .line 467
    if-ge v7, v2, :cond_12

    .line 468
    .line 469
    move v7, v2

    .line 470
    move-object/from16 v10, v18

    .line 471
    .line 472
    :cond_12
    if-eq v6, v8, :cond_13

    .line 473
    .line 474
    add-int/lit8 v6, v6, 0x1

    .line 475
    .line 476
    move/from16 v2, v19

    .line 477
    .line 478
    goto :goto_c

    .line 479
    :cond_13
    move-object v7, v10

    .line 480
    goto :goto_d

    .line 481
    :cond_14
    move/from16 v19, v2

    .line 482
    .line 483
    :goto_d
    check-cast v7, Lm1/y0;

    .line 484
    .line 485
    if-eqz v7, :cond_15

    .line 486
    .line 487
    iget v2, v7, Lm1/y0;->b:I

    .line 488
    .line 489
    goto :goto_e

    .line 490
    :cond_15
    const/4 v2, 0x0

    .line 491
    :goto_e
    if-eqz v19, :cond_1a

    .line 492
    .line 493
    if-eqz v2, :cond_1a

    .line 494
    .line 495
    iget v6, v0, Lq0/x0;->d:I

    .line 496
    .line 497
    if-nez v6, :cond_17

    .line 498
    .line 499
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 500
    .line 501
    .line 502
    move-result-object v6

    .line 503
    sget-object v7, LO1/n;->Ltr:LO1/n;

    .line 504
    .line 505
    if-ne v6, v7, :cond_16

    .line 506
    .line 507
    invoke-interface {v1, v4}, LO1/c;->x0(F)I

    .line 508
    .line 509
    .line 510
    move-result v6

    .line 511
    goto :goto_10

    .line 512
    :cond_16
    invoke-interface {v1, v4}, LO1/c;->x0(F)I

    .line 513
    .line 514
    .line 515
    move-result v6

    .line 516
    :goto_f
    sub-int v6, v3, v6

    .line 517
    .line 518
    sub-int v6, v6, v19

    .line 519
    .line 520
    goto :goto_10

    .line 521
    :cond_17
    const/4 v7, 0x2

    .line 522
    if-ne v6, v7, :cond_19

    .line 523
    .line 524
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 525
    .line 526
    .line 527
    move-result-object v6

    .line 528
    sget-object v7, LO1/n;->Ltr:LO1/n;

    .line 529
    .line 530
    if-ne v6, v7, :cond_18

    .line 531
    .line 532
    invoke-interface {v1, v4}, LO1/c;->x0(F)I

    .line 533
    .line 534
    .line 535
    move-result v6

    .line 536
    goto :goto_f

    .line 537
    :cond_18
    invoke-interface {v1, v4}, LO1/c;->x0(F)I

    .line 538
    .line 539
    .line 540
    move-result v6

    .line 541
    goto :goto_10

    .line 542
    :cond_19
    sub-int v6, v3, v19

    .line 543
    .line 544
    div-int/2addr v6, v7

    .line 545
    :goto_10
    new-instance v7, Lq0/S;

    .line 546
    .line 547
    invoke-direct {v7, v6, v2}, Lq0/S;-><init>(II)V

    .line 548
    .line 549
    .line 550
    goto :goto_12

    .line 551
    :cond_1a
    :goto_11
    const/4 v7, 0x0

    .line 552
    goto :goto_12

    .line 553
    :cond_1b
    move-object/from16 v21, v8

    .line 554
    .line 555
    goto :goto_11

    .line 556
    :goto_12
    sget-object v2, Lq0/A0;->BottomBar:Lq0/A0;

    .line 557
    .line 558
    new-instance v6, LZ2/j;

    .line 559
    .line 560
    iget-object v8, v0, Lq0/x0;->g:LH0/h;

    .line 561
    .line 562
    const/4 v10, 0x1

    .line 563
    invoke-direct {v6, v7, v10, v8}, LZ2/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 564
    .line 565
    .line 566
    new-instance v8, LH0/h;

    .line 567
    .line 568
    const v10, -0x1df5ddbb

    .line 569
    .line 570
    .line 571
    move-object/from16 v22, v5

    .line 572
    .line 573
    const/4 v5, 0x1

    .line 574
    invoke-direct {v8, v10, v6, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 575
    .line 576
    .line 577
    invoke-interface {v1, v2, v8}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 578
    .line 579
    .line 580
    move-result-object v2

    .line 581
    new-instance v10, Ljava/util/ArrayList;

    .line 582
    .line 583
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 584
    .line 585
    .line 586
    move-result v5

    .line 587
    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 588
    .line 589
    .line 590
    move-object v5, v2

    .line 591
    check-cast v5, Ljava/util/Collection;

    .line 592
    .line 593
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    const/4 v6, 0x0

    .line 598
    :goto_13
    if-ge v6, v5, :cond_1c

    .line 599
    .line 600
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v8

    .line 604
    check-cast v8, Lm1/Z;

    .line 605
    .line 606
    invoke-interface {v8, v14, v15}, Lm1/Z;->z(J)Lm1/y0;

    .line 607
    .line 608
    .line 609
    move-result-object v8

    .line 610
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    add-int/lit8 v6, v6, 0x1

    .line 614
    .line 615
    goto :goto_13

    .line 616
    :cond_1c
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 617
    .line 618
    .line 619
    move-result v2

    .line 620
    if-eqz v2, :cond_1d

    .line 621
    .line 622
    const/4 v5, 0x0

    .line 623
    goto :goto_16

    .line 624
    :cond_1d
    const/4 v2, 0x0

    .line 625
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v5

    .line 629
    move-object v2, v5

    .line 630
    check-cast v2, Lm1/y0;

    .line 631
    .line 632
    iget v2, v2, Lm1/y0;->b:I

    .line 633
    .line 634
    invoke-static {v10}, Lbi/o;->s(Ljava/util/List;)I

    .line 635
    .line 636
    .line 637
    move-result v6

    .line 638
    const/4 v8, 0x1

    .line 639
    if-gt v8, v6, :cond_1f

    .line 640
    .line 641
    const/4 v8, 0x1

    .line 642
    :goto_14
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v18

    .line 646
    move-object/from16 v19, v5

    .line 647
    .line 648
    move-object/from16 v5, v18

    .line 649
    .line 650
    check-cast v5, Lm1/y0;

    .line 651
    .line 652
    iget v5, v5, Lm1/y0;->b:I

    .line 653
    .line 654
    if-ge v2, v5, :cond_1e

    .line 655
    .line 656
    move v2, v5

    .line 657
    move-object/from16 v5, v18

    .line 658
    .line 659
    goto :goto_15

    .line 660
    :cond_1e
    move-object/from16 v5, v19

    .line 661
    .line 662
    :goto_15
    if-eq v8, v6, :cond_1f

    .line 663
    .line 664
    add-int/lit8 v8, v8, 0x1

    .line 665
    .line 666
    goto :goto_14

    .line 667
    :cond_1f
    :goto_16
    check-cast v5, Lm1/y0;

    .line 668
    .line 669
    if-eqz v5, :cond_20

    .line 670
    .line 671
    iget v2, v5, Lm1/y0;->b:I

    .line 672
    .line 673
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 674
    .line 675
    .line 676
    move-result-object v2

    .line 677
    goto :goto_17

    .line 678
    :cond_20
    const/4 v2, 0x0

    .line 679
    :goto_17
    if-eqz v7, :cond_22

    .line 680
    .line 681
    iget v5, v7, Lq0/S;->b:I

    .line 682
    .line 683
    if-nez v2, :cond_21

    .line 684
    .line 685
    invoke-interface {v1, v4}, LO1/c;->x0(F)I

    .line 686
    .line 687
    .line 688
    move-result v4

    .line 689
    add-int/2addr v4, v5

    .line 690
    invoke-interface {v11, v1}, LS/t1;->a(LO1/c;)I

    .line 691
    .line 692
    .line 693
    move-result v5

    .line 694
    add-int/2addr v5, v4

    .line 695
    goto :goto_18

    .line 696
    :cond_21
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 697
    .line 698
    .line 699
    move-result v6

    .line 700
    add-int/2addr v6, v5

    .line 701
    invoke-interface {v1, v4}, LO1/c;->x0(F)I

    .line 702
    .line 703
    .line 704
    move-result v4

    .line 705
    add-int v5, v4, v6

    .line 706
    .line 707
    :goto_18
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 708
    .line 709
    .line 710
    move-result-object v6

    .line 711
    goto :goto_19

    .line 712
    :cond_22
    const/4 v6, 0x0

    .line 713
    :goto_19
    if-eqz v17, :cond_25

    .line 714
    .line 715
    if-eqz v6, :cond_23

    .line 716
    .line 717
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 718
    .line 719
    .line 720
    move-result v4

    .line 721
    goto :goto_1a

    .line 722
    :cond_23
    if-eqz v2, :cond_24

    .line 723
    .line 724
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 725
    .line 726
    .line 727
    move-result v4

    .line 728
    goto :goto_1a

    .line 729
    :cond_24
    invoke-interface {v11, v1}, LS/t1;->a(LO1/c;)I

    .line 730
    .line 731
    .line 732
    move-result v4

    .line 733
    :goto_1a
    add-int v4, v17, v4

    .line 734
    .line 735
    goto :goto_1b

    .line 736
    :cond_25
    const/4 v4, 0x0

    .line 737
    :goto_1b
    new-instance v5, LS/m0;

    .line 738
    .line 739
    invoke-direct {v5, v11, v1}, LS/m0;-><init>(LS/t1;LO1/c;)V

    .line 740
    .line 741
    .line 742
    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->isEmpty()Z

    .line 743
    .line 744
    .line 745
    move-result v8

    .line 746
    if-eqz v8, :cond_26

    .line 747
    .line 748
    invoke-virtual {v5}, LS/m0;->d()F

    .line 749
    .line 750
    .line 751
    move-result v8

    .line 752
    move v11, v8

    .line 753
    const/4 v8, 0x0

    .line 754
    goto :goto_1c

    .line 755
    :cond_26
    const/4 v8, 0x0

    .line 756
    int-to-float v11, v8

    .line 757
    :goto_1c
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 758
    .line 759
    .line 760
    move-result v16

    .line 761
    if-nez v16, :cond_28

    .line 762
    .line 763
    if-nez v2, :cond_27

    .line 764
    .line 765
    goto :goto_1e

    .line 766
    :cond_27
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 767
    .line 768
    .line 769
    move-result v8

    .line 770
    invoke-interface {v1, v8}, LO1/c;->q1(I)F

    .line 771
    .line 772
    .line 773
    move-result v8

    .line 774
    :goto_1d
    move-object/from16 p1, v2

    .line 775
    .line 776
    goto :goto_1f

    .line 777
    :cond_28
    :goto_1e
    invoke-virtual {v5}, LS/m0;->a()F

    .line 778
    .line 779
    .line 780
    move-result v8

    .line 781
    goto :goto_1d

    .line 782
    :goto_1f
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 783
    .line 784
    .line 785
    move-result-object v2

    .line 786
    invoke-static {v5, v2}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 787
    .line 788
    .line 789
    move-result v2

    .line 790
    move/from16 v23, v4

    .line 791
    .line 792
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 793
    .line 794
    .line 795
    move-result-object v4

    .line 796
    invoke-static {v5, v4}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 797
    .line 798
    .line 799
    move-result v4

    .line 800
    new-instance v5, LS/T0;

    .line 801
    .line 802
    invoke-direct {v5, v2, v11, v4, v8}, LS/T0;-><init>(FFFF)V

    .line 803
    .line 804
    .line 805
    iget-object v2, v0, Lq0/x0;->f:Lq0/y0;

    .line 806
    .line 807
    iget-object v4, v2, Lq0/y0;->b:Lz0/C0;

    .line 808
    .line 809
    invoke-virtual {v4, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 810
    .line 811
    .line 812
    sub-int v19, v13, v12

    .line 813
    .line 814
    sget-object v4, Lq0/A0;->MainContent:Lq0/A0;

    .line 815
    .line 816
    new-instance v5, Lg0/n;

    .line 817
    .line 818
    iget-object v0, v0, Lq0/x0;->h:LH0/h;

    .line 819
    .line 820
    const/4 v8, 0x2

    .line 821
    invoke-direct {v5, v0, v8, v2}, Lg0/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 822
    .line 823
    .line 824
    new-instance v0, LH0/h;

    .line 825
    .line 826
    const v2, -0x223ea6ea

    .line 827
    .line 828
    .line 829
    const/4 v8, 0x1

    .line 830
    invoke-direct {v0, v2, v5, v8}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 831
    .line 832
    .line 833
    invoke-interface {v1, v4, v0}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    move-object v2, v7

    .line 838
    new-instance v7, Ljava/util/ArrayList;

    .line 839
    .line 840
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 841
    .line 842
    .line 843
    move-result v4

    .line 844
    invoke-direct {v7, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 845
    .line 846
    .line 847
    move-object v4, v0

    .line 848
    check-cast v4, Ljava/util/Collection;

    .line 849
    .line 850
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 851
    .line 852
    .line 853
    move-result v4

    .line 854
    const/4 v5, 0x0

    .line 855
    :goto_20
    if-ge v5, v4, :cond_29

    .line 856
    .line 857
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 858
    .line 859
    .line 860
    move-result-object v8

    .line 861
    check-cast v8, Lm1/Z;

    .line 862
    .line 863
    const/16 v17, 0x0

    .line 864
    .line 865
    const/16 v18, 0x0

    .line 866
    .line 867
    const/16 v16, 0x0

    .line 868
    .line 869
    const/16 v20, 0x7

    .line 870
    .line 871
    move/from16 p0, v4

    .line 872
    .line 873
    move v11, v5

    .line 874
    invoke-static/range {v14 .. v20}, LO1/a;->a(JIIIII)J

    .line 875
    .line 876
    .line 877
    move-result-wide v4

    .line 878
    invoke-interface {v8, v4, v5}, Lm1/Z;->z(J)Lm1/y0;

    .line 879
    .line 880
    .line 881
    move-result-object v4

    .line 882
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 883
    .line 884
    .line 885
    add-int/lit8 v5, v11, 0x1

    .line 886
    .line 887
    move/from16 v4, p0

    .line 888
    .line 889
    goto :goto_20

    .line 890
    :cond_29
    new-instance v0, Lq0/s0;

    .line 891
    .line 892
    move-object/from16 v15, p1

    .line 893
    .line 894
    move-object/from16 v16, v2

    .line 895
    .line 896
    move-object/from16 v17, v6

    .line 897
    .line 898
    move-object/from16 v8, v21

    .line 899
    .line 900
    move-object/from16 v11, v22

    .line 901
    .line 902
    move/from16 v14, v23

    .line 903
    .line 904
    move-object v6, v0

    .line 905
    invoke-direct/range {v6 .. v17}, Lq0/s0;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;IIILjava/lang/Integer;Lq0/S;Ljava/lang/Integer;)V

    .line 906
    .line 907
    .line 908
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 909
    .line 910
    invoke-interface {v1, v3, v13, v0, v6}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 911
    .line 912
    .line 913
    move-result-object v0

    .line 914
    return-object v0
.end method
