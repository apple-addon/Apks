.class public final LVb/F0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lj7/a;Loi/l;Lz0/n;I)V
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    move-object/from16 v12, p4

    .line 8
    .line 9
    const v3, -0x6561ad0e

    .line 10
    .line 11
    .line 12
    move-object/from16 v4, p7

    .line 13
    .line 14
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int v3, p8, v3

    .line 28
    .line 29
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    const/16 v4, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v4, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v3, v4

    .line 41
    move-object/from16 v5, p2

    .line 42
    .line 43
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    const/16 v4, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v4, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v3, v4

    .line 55
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_3

    .line 60
    .line 61
    const/16 v4, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v4, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v3, v4

    .line 67
    invoke-virtual {v9, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_4

    .line 72
    .line 73
    const/16 v4, 0x4000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/16 v4, 0x2000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v3, v4

    .line 79
    const/high16 v4, 0x30000

    .line 80
    .line 81
    or-int/2addr v3, v4

    .line 82
    move-object/from16 v7, p6

    .line 83
    .line 84
    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_5

    .line 89
    .line 90
    const/high16 v4, 0x100000

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_5
    const/high16 v4, 0x80000

    .line 94
    .line 95
    :goto_5
    or-int v29, v3, v4

    .line 96
    .line 97
    const v3, 0x92493

    .line 98
    .line 99
    .line 100
    and-int v3, v29, v3

    .line 101
    .line 102
    const v4, 0x92492

    .line 103
    .line 104
    .line 105
    if-ne v3, v4, :cond_7

    .line 106
    .line 107
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-nez v3, :cond_6

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_6
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 115
    .line 116
    .line 117
    move-object/from16 v6, p5

    .line 118
    .line 119
    goto/16 :goto_14

    .line 120
    .line 121
    :cond_7
    :goto_6
    sget-object v30, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 122
    .line 123
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 124
    .line 125
    invoke-virtual {v9, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    check-cast v4, Lbc/l;

    .line 130
    .line 131
    iget-boolean v4, v4, Lbc/l;->m:Z

    .line 132
    .line 133
    if-eqz v4, :cond_8

    .line 134
    .line 135
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->WIDE_21x9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_8
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->TALL_3x4:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 139
    .line 140
    :goto_7
    if-eqz v12, :cond_9

    .line 141
    .line 142
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    invoke-interface {v12, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 151
    .line 152
    goto :goto_8

    .line 153
    :cond_9
    const/4 v8, 0x0

    .line 154
    :goto_8
    const v10, -0x7b258990

    .line 155
    .line 156
    .line 157
    invoke-virtual {v9, v10}, Lz0/q;->P(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 165
    .line 166
    if-ne v10, v11, :cond_a

    .line 167
    .line 168
    sget-object v10, Lja/u0;->a:Lja/u0;

    .line 169
    .line 170
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    invoke-static {}, Lja/u0;->l()LQj/b0;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    invoke-virtual {v9, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    :cond_a
    check-cast v10, LQj/g;

    .line 181
    .line 182
    const/4 v11, 0x0

    .line 183
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 184
    .line 185
    .line 186
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 187
    .line 188
    const/16 v14, 0x30

    .line 189
    .line 190
    invoke-static {v10, v13, v9, v14}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v13

    .line 198
    check-cast v13, Ljava/lang/Boolean;

    .line 199
    .line 200
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 201
    .line 202
    .line 203
    move-result v13

    .line 204
    if-eqz v13, :cond_c

    .line 205
    .line 206
    if-eqz v8, :cond_c

    .line 207
    .line 208
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v13

    .line 212
    :cond_b
    :goto_9
    move-object v14, v13

    .line 213
    goto :goto_a

    .line 214
    :cond_c
    if-eqz v0, :cond_d

    .line 215
    .line 216
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v13

    .line 224
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v13

    .line 228
    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 229
    .line 230
    if-eqz v13, :cond_d

    .line 231
    .line 232
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    if-nez v13, :cond_b

    .line 237
    .line 238
    :cond_d
    if-eqz v0, :cond_e

    .line 239
    .line 240
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v13

    .line 248
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v13

    .line 252
    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 253
    .line 254
    if-eqz v13, :cond_e

    .line 255
    .line 256
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    goto :goto_9

    .line 261
    :cond_e
    const/4 v14, 0x0

    .line 262
    :goto_a
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    check-cast v13, Ljava/lang/Boolean;

    .line 267
    .line 268
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 269
    .line 270
    .line 271
    move-result v13

    .line 272
    if-eqz v13, :cond_f

    .line 273
    .line 274
    if-eqz v8, :cond_f

    .line 275
    .line 276
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    goto :goto_c

    .line 281
    :cond_f
    if-eqz v0, :cond_11

    .line 282
    .line 283
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 284
    .line 285
    .line 286
    move-result-object v13

    .line 287
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v13

    .line 291
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v13

    .line 295
    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 296
    .line 297
    if-eqz v13, :cond_11

    .line 298
    .line 299
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v13

    .line 303
    if-nez v13, :cond_10

    .line 304
    .line 305
    goto :goto_b

    .line 306
    :cond_10
    move-object v4, v13

    .line 307
    goto :goto_c

    .line 308
    :cond_11
    :goto_b
    if-eqz v0, :cond_12

    .line 309
    .line 310
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 323
    .line 324
    if-eqz v4, :cond_12

    .line 325
    .line 326
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    goto :goto_c

    .line 331
    :cond_12
    const/4 v4, 0x0

    .line 332
    :goto_c
    if-eqz v4, :cond_13

    .line 333
    .line 334
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 335
    .line 336
    .line 337
    move-result v4

    .line 338
    invoke-static {v4}, LF3/m;->c(I)J

    .line 339
    .line 340
    .line 341
    move-result-wide v6

    .line 342
    new-instance v4, LV0/y;

    .line 343
    .line 344
    invoke-direct {v4, v6, v7}, LV0/y;-><init>(J)V

    .line 345
    .line 346
    .line 347
    move-object/from16 v20, v4

    .line 348
    .line 349
    goto :goto_d

    .line 350
    :cond_13
    const/16 v20, 0x0

    .line 351
    .line 352
    :goto_d
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    check-cast v4, Ljava/lang/Boolean;

    .line 357
    .line 358
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 359
    .line 360
    .line 361
    move-result v4

    .line 362
    if-eqz v4, :cond_14

    .line 363
    .line 364
    if-eqz v8, :cond_14

    .line 365
    .line 366
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    goto :goto_e

    .line 371
    :cond_14
    const/4 v4, 0x0

    .line 372
    :goto_e
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 373
    .line 374
    invoke-virtual {v9, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v7

    .line 378
    check-cast v7, Lbc/f;

    .line 379
    .line 380
    iget-object v7, v7, Lbc/f;->i:La0/g;

    .line 381
    .line 382
    invoke-static {v1, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 383
    .line 384
    .line 385
    move-result-object v7

    .line 386
    sget-object v8, LO0/c$a;->h:LO0/e;

    .line 387
    .line 388
    invoke-static {v8, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 389
    .line 390
    .line 391
    move-result-object v10

    .line 392
    iget-wide v11, v9, Lz0/q;->T:J

    .line 393
    .line 394
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 395
    .line 396
    .line 397
    move-result v11

    .line 398
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 399
    .line 400
    .line 401
    move-result-object v12

    .line 402
    invoke-static {v7, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 403
    .line 404
    .line 405
    move-result-object v7

    .line 406
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 407
    .line 408
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 412
    .line 413
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 414
    .line 415
    .line 416
    iget-boolean v15, v9, Lz0/q;->S:Z

    .line 417
    .line 418
    if-eqz v15, :cond_15

    .line 419
    .line 420
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 421
    .line 422
    .line 423
    goto :goto_f

    .line 424
    :cond_15
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 425
    .line 426
    .line 427
    :goto_f
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 428
    .line 429
    invoke-static {v10, v15, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 430
    .line 431
    .line 432
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 433
    .line 434
    invoke-static {v12, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 435
    .line 436
    .line 437
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 438
    .line 439
    .line 440
    move-result-object v11

    .line 441
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 442
    .line 443
    invoke-static {v9, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 444
    .line 445
    .line 446
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 447
    .line 448
    invoke-static {v9, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 449
    .line 450
    .line 451
    move-object/from16 v31, v11

    .line 452
    .line 453
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 454
    .line 455
    invoke-static {v7, v11, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 456
    .line 457
    .line 458
    sget-object v7, LS/q;->a:LS/q;

    .line 459
    .line 460
    invoke-virtual/range {v30 .. v30}, Lj7/a;->a()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v19

    .line 464
    invoke-virtual {v9, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    check-cast v3, Lbc/l;

    .line 469
    .line 470
    iget v3, v3, Lbc/l;->l:F

    .line 471
    .line 472
    invoke-virtual {v9, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    check-cast v6, Lbc/f;

    .line 477
    .line 478
    iget-object v6, v6, Lbc/f;->i:La0/g;

    .line 479
    .line 480
    const/16 v24, 0x0

    .line 481
    .line 482
    const/16 v26, 0x0

    .line 483
    .line 484
    move-object/from16 v16, v13

    .line 485
    .line 486
    const/4 v13, 0x0

    .line 487
    move-object/from16 v17, v15

    .line 488
    .line 489
    const/4 v15, 0x0

    .line 490
    const/16 v18, 0x0

    .line 491
    .line 492
    const/16 v21, 0x0

    .line 493
    .line 494
    const/16 v22, 0x0

    .line 495
    .line 496
    const/16 v23, 0x0

    .line 497
    .line 498
    const/16 v27, 0x0

    .line 499
    .line 500
    const/16 v28, 0xf25

    .line 501
    .line 502
    move-object/from16 v25, v16

    .line 503
    .line 504
    move/from16 v16, v3

    .line 505
    .line 506
    move-object/from16 v3, v25

    .line 507
    .line 508
    move-object/from16 v25, v17

    .line 509
    .line 510
    move-object/from16 v17, v6

    .line 511
    .line 512
    move-object/from16 v6, v25

    .line 513
    .line 514
    move-object/from16 v25, v9

    .line 515
    .line 516
    invoke-static/range {v13 .. v28}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 517
    .line 518
    .line 519
    const v13, -0x753f43af

    .line 520
    .line 521
    .line 522
    invoke-virtual {v9, v13}, Lz0/q;->P(I)V

    .line 523
    .line 524
    .line 525
    if-eqz v4, :cond_16

    .line 526
    .line 527
    invoke-virtual {v7}, LS/q;->b()LO0/i;

    .line 528
    .line 529
    .line 530
    move-result-object v7

    .line 531
    shl-int/lit8 v13, v29, 0x3

    .line 532
    .line 533
    and-int/lit16 v14, v13, 0x380

    .line 534
    .line 535
    or-int/lit16 v14, v14, 0x6000

    .line 536
    .line 537
    and-int/lit16 v13, v13, 0x1c00

    .line 538
    .line 539
    or-int/2addr v13, v14

    .line 540
    const/high16 v14, 0x380000

    .line 541
    .line 542
    and-int v14, v29, v14

    .line 543
    .line 544
    or-int/2addr v13, v14

    .line 545
    move-object/from16 v17, v6

    .line 546
    .line 547
    const-string v6, "PosterItem"

    .line 548
    .line 549
    move-object v2, v7

    .line 550
    const/4 v7, 0x0

    .line 551
    move-object v14, v11

    .line 552
    const/16 v11, 0x20

    .line 553
    .line 554
    move-object/from16 v32, v3

    .line 555
    .line 556
    move-object v3, v4

    .line 557
    move-object v15, v8

    .line 558
    move-object/from16 v34, v10

    .line 559
    .line 560
    move v10, v13

    .line 561
    move-object/from16 v36, v14

    .line 562
    .line 563
    move-object/from16 v33, v17

    .line 564
    .line 565
    move-object/from16 v35, v31

    .line 566
    .line 567
    const/4 v13, 0x0

    .line 568
    const/4 v14, 0x0

    .line 569
    move-object/from16 v4, p1

    .line 570
    .line 571
    move-object/from16 v8, p6

    .line 572
    .line 573
    invoke-static/range {v2 .. v11}, LSb/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V

    .line 574
    .line 575
    .line 576
    goto :goto_10

    .line 577
    :cond_16
    move-object/from16 v32, v3

    .line 578
    .line 579
    move-object/from16 v33, v6

    .line 580
    .line 581
    move-object v15, v8

    .line 582
    move-object/from16 v34, v10

    .line 583
    .line 584
    move-object/from16 v36, v11

    .line 585
    .line 586
    move-object/from16 v35, v31

    .line 587
    .line 588
    const/4 v13, 0x0

    .line 589
    const/4 v14, 0x0

    .line 590
    :goto_10
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 591
    .line 592
    .line 593
    const v2, -0x753f0fcd

    .line 594
    .line 595
    .line 596
    invoke-virtual {v9, v2}, Lz0/q;->P(I)V

    .line 597
    .line 598
    .line 599
    if-eqz p1, :cond_18

    .line 600
    .line 601
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 602
    .line 603
    const v4, 0x7f0705d4

    .line 604
    .line 605
    .line 606
    invoke-static {v9, v4}, LE1/M;->f(Lz0/n;I)F

    .line 607
    .line 608
    .line 609
    move-result v4

    .line 610
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 611
    .line 612
    .line 613
    move-result-object v4

    .line 614
    const/high16 v5, 0x3f800000    # 1.0f

    .line 615
    .line 616
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 617
    .line 618
    .line 619
    move-result-object v4

    .line 620
    const/4 v6, 0x0

    .line 621
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 622
    .line 623
    .line 624
    move-result-object v7

    .line 625
    sget-wide v10, LV0/y;->h:J

    .line 626
    .line 627
    new-instance v8, LV0/y;

    .line 628
    .line 629
    invoke-direct {v8, v10, v11}, LV0/y;-><init>(J)V

    .line 630
    .line 631
    .line 632
    new-instance v10, Lkotlin/Pair;

    .line 633
    .line 634
    invoke-direct {v10, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 635
    .line 636
    .line 637
    const/high16 v7, 0x3f000000    # 0.5f

    .line 638
    .line 639
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 640
    .line 641
    .line 642
    move-result-object v7

    .line 643
    const v8, 0x7f060040

    .line 644
    .line 645
    .line 646
    move-object/from16 p7, v3

    .line 647
    .line 648
    invoke-static {v9, v8}, Lu1/a;->a(Lz0/n;I)J

    .line 649
    .line 650
    .line 651
    move-result-wide v2

    .line 652
    new-instance v8, LV0/y;

    .line 653
    .line 654
    invoke-direct {v8, v2, v3}, LV0/y;-><init>(J)V

    .line 655
    .line 656
    .line 657
    new-instance v2, Lkotlin/Pair;

    .line 658
    .line 659
    invoke-direct {v2, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 660
    .line 661
    .line 662
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    const v5, 0x7f060043

    .line 667
    .line 668
    .line 669
    invoke-static {v9, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 670
    .line 671
    .line 672
    move-result-wide v7

    .line 673
    new-instance v5, LV0/y;

    .line 674
    .line 675
    invoke-direct {v5, v7, v8}, LV0/y;-><init>(J)V

    .line 676
    .line 677
    .line 678
    new-instance v7, Lkotlin/Pair;

    .line 679
    .line 680
    invoke-direct {v7, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 681
    .line 682
    .line 683
    filled-new-array {v10, v2, v7}, [Lkotlin/Pair;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    const/16 v3, 0xe

    .line 688
    .line 689
    invoke-static {v2, v6, v6, v3}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 690
    .line 691
    .line 692
    move-result-object v2

    .line 693
    const/4 v5, 0x6

    .line 694
    invoke-static {v4, v2, v13, v5}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 695
    .line 696
    .line 697
    move-result-object v2

    .line 698
    invoke-static {v15, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 699
    .line 700
    .line 701
    move-result-object v4

    .line 702
    iget-wide v5, v9, Lz0/q;->T:J

    .line 703
    .line 704
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 705
    .line 706
    .line 707
    move-result v5

    .line 708
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 709
    .line 710
    .line 711
    move-result-object v6

    .line 712
    invoke-static {v2, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 713
    .line 714
    .line 715
    move-result-object v2

    .line 716
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 717
    .line 718
    .line 719
    iget-boolean v7, v9, Lz0/q;->S:Z

    .line 720
    .line 721
    if-eqz v7, :cond_17

    .line 722
    .line 723
    move-object/from16 v7, v32

    .line 724
    .line 725
    invoke-virtual {v9, v7}, Lz0/q;->H(Loi/a;)V

    .line 726
    .line 727
    .line 728
    :goto_11
    move-object/from16 v7, v33

    .line 729
    .line 730
    goto :goto_12

    .line 731
    :cond_17
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 732
    .line 733
    .line 734
    goto :goto_11

    .line 735
    :goto_12
    invoke-static {v4, v7, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 736
    .line 737
    .line 738
    move-object/from16 v4, v34

    .line 739
    .line 740
    invoke-static {v6, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 741
    .line 742
    .line 743
    move-object/from16 v4, v35

    .line 744
    .line 745
    invoke-static {v5, v9, v12, v9, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 746
    .line 747
    .line 748
    move-object/from16 v4, v36

    .line 749
    .line 750
    invoke-static {v2, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 751
    .line 752
    .line 753
    sget v2, LVb/G0;->a:F

    .line 754
    .line 755
    move-object/from16 v4, p7

    .line 756
    .line 757
    invoke-static {v4, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 758
    .line 759
    .line 760
    move-result-object v2

    .line 761
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 762
    .line 763
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v4

    .line 767
    check-cast v4, Lbc/g;

    .line 768
    .line 769
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 770
    .line 771
    invoke-virtual {v4, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 772
    .line 773
    .line 774
    move-result-object v22

    .line 775
    sget-wide v4, LV0/y;->e:J

    .line 776
    .line 777
    move v6, v14

    .line 778
    new-instance v14, LK1/h;

    .line 779
    .line 780
    const/4 v7, 0x3

    .line 781
    invoke-direct {v14, v7}, LK1/h;-><init>(I)V

    .line 782
    .line 783
    .line 784
    shr-int/lit8 v7, v29, 0x3

    .line 785
    .line 786
    and-int/2addr v3, v7

    .line 787
    or-int/lit16 v3, v3, 0x1b0

    .line 788
    .line 789
    const/16 v20, 0x0

    .line 790
    .line 791
    const/16 v21, 0x0

    .line 792
    .line 793
    move v8, v6

    .line 794
    const-wide/16 v6, 0x0

    .line 795
    .line 796
    move v10, v8

    .line 797
    const/4 v8, 0x0

    .line 798
    move-object/from16 v23, v9

    .line 799
    .line 800
    const/4 v9, 0x0

    .line 801
    move v11, v10

    .line 802
    const/4 v10, 0x0

    .line 803
    move v13, v11

    .line 804
    const-wide/16 v11, 0x0

    .line 805
    .line 806
    move v15, v13

    .line 807
    const/4 v13, 0x0

    .line 808
    move/from16 v17, v15

    .line 809
    .line 810
    const-wide/16 v15, 0x0

    .line 811
    .line 812
    move/from16 v18, v17

    .line 813
    .line 814
    const/16 v17, 0x2

    .line 815
    .line 816
    move/from16 v19, v18

    .line 817
    .line 818
    const/16 v18, 0x0

    .line 819
    .line 820
    move/from16 v24, v19

    .line 821
    .line 822
    const/16 v19, 0x3

    .line 823
    .line 824
    const/16 v25, 0x6180

    .line 825
    .line 826
    const v26, 0x1abf8

    .line 827
    .line 828
    .line 829
    move/from16 v24, v3

    .line 830
    .line 831
    const/4 v0, 0x1

    .line 832
    move-object v3, v2

    .line 833
    move-object/from16 v2, p1

    .line 834
    .line 835
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 836
    .line 837
    .line 838
    move-object/from16 v9, v23

    .line 839
    .line 840
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 841
    .line 842
    .line 843
    const/4 v8, 0x0

    .line 844
    goto :goto_13

    .line 845
    :cond_18
    const/4 v0, 0x1

    .line 846
    move v8, v14

    .line 847
    :goto_13
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 848
    .line 849
    .line 850
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 851
    .line 852
    .line 853
    move-object/from16 v6, v30

    .line 854
    .line 855
    :goto_14
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 856
    .line 857
    .line 858
    move-result-object v9

    .line 859
    if-eqz v9, :cond_19

    .line 860
    .line 861
    new-instance v0, LVb/E0;

    .line 862
    .line 863
    move-object/from16 v2, p1

    .line 864
    .line 865
    move-object/from16 v3, p2

    .line 866
    .line 867
    move-object/from16 v4, p3

    .line 868
    .line 869
    move-object/from16 v5, p4

    .line 870
    .line 871
    move-object/from16 v7, p6

    .line 872
    .line 873
    move/from16 v8, p8

    .line 874
    .line 875
    invoke-direct/range {v0 .. v8}, LVb/E0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lj7/a;Loi/l;I)V

    .line 876
    .line 877
    .line 878
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 879
    .line 880
    :cond_19
    return-void
.end method
