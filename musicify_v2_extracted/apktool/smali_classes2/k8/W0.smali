.class public final Lk8/W0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lj8/c;ZFLoi/a;Lz0/n;I)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/c;",
            "ZF",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move/from16 v5, p5

    .line 10
    .line 11
    const-string v6, "locationPickerState"

    .line 12
    .line 13
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v6, "onDismiss"

    .line 17
    .line 18
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v6, 0x50b062ff

    .line 22
    .line 23
    .line 24
    move-object/from16 v7, p4

    .line 25
    .line 26
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const/4 v6, 0x6

    .line 31
    and-int/lit8 v7, v5, 0x6

    .line 32
    .line 33
    if-nez v7, :cond_1

    .line 34
    .line 35
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    if-eqz v7, :cond_0

    .line 40
    .line 41
    const/4 v7, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v7, 0x2

    .line 44
    :goto_0
    or-int/2addr v7, v5

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v7, v5

    .line 47
    :goto_1
    and-int/lit8 v9, v5, 0x30

    .line 48
    .line 49
    if-nez v9, :cond_3

    .line 50
    .line 51
    invoke-virtual {v10, v2}, Lz0/q;->c(Z)Z

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    if-eqz v9, :cond_2

    .line 56
    .line 57
    const/16 v9, 0x20

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v9, 0x10

    .line 61
    .line 62
    :goto_2
    or-int/2addr v7, v9

    .line 63
    :cond_3
    and-int/lit16 v9, v5, 0x180

    .line 64
    .line 65
    if-nez v9, :cond_5

    .line 66
    .line 67
    invoke-virtual {v10, v3}, Lz0/q;->d(F)Z

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    if-eqz v9, :cond_4

    .line 72
    .line 73
    const/16 v9, 0x100

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    const/16 v9, 0x80

    .line 77
    .line 78
    :goto_3
    or-int/2addr v7, v9

    .line 79
    :cond_5
    and-int/lit16 v9, v5, 0xc00

    .line 80
    .line 81
    if-nez v9, :cond_7

    .line 82
    .line 83
    invoke-virtual {v10, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_6

    .line 88
    .line 89
    const/16 v9, 0x800

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_6
    const/16 v9, 0x400

    .line 93
    .line 94
    :goto_4
    or-int/2addr v7, v9

    .line 95
    :cond_7
    and-int/lit16 v9, v7, 0x493

    .line 96
    .line 97
    const/16 v13, 0x492

    .line 98
    .line 99
    if-ne v9, v13, :cond_9

    .line 100
    .line 101
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-nez v9, :cond_8

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_8
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 109
    .line 110
    .line 111
    goto/16 :goto_14

    .line 112
    .line 113
    :cond_9
    :goto_5
    sget-object v9, LRb/n;->i:Lz0/E1;

    .line 114
    .line 115
    invoke-virtual {v10, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    check-cast v9, LN8/q;

    .line 120
    .line 121
    sget-object v13, Lp1/o0;->i:Lz0/E1;

    .line 122
    .line 123
    invoke-virtual {v10, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v14

    .line 127
    check-cast v14, LT0/o;

    .line 128
    .line 129
    const/4 v15, 0x3

    .line 130
    const/4 v6, 0x0

    .line 131
    invoke-static {v6, v10, v15}, LU/O;->a(ILz0/n;I)LU/L;

    .line 132
    .line 133
    .line 134
    move-result-object v15

    .line 135
    sget-object v16, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 136
    .line 137
    invoke-static {v10}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    iget-object v11, v11, LS/w1;->c:LS/b;

    .line 142
    .line 143
    iget-object v11, v11, LS/b;->d:Lz0/C0;

    .line 144
    .line 145
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v11

    .line 149
    check-cast v11, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    const v0, 0x7ee678e

    .line 156
    .line 157
    .line 158
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v10, v8}, Lz0/q;->c(Z)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v17

    .line 169
    or-int v0, v0, v17

    .line 170
    .line 171
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 176
    .line 177
    move/from16 v18, v0

    .line 178
    .line 179
    const/4 v0, 0x0

    .line 180
    if-nez v18, :cond_a

    .line 181
    .line 182
    if-ne v12, v6, :cond_b

    .line 183
    .line 184
    :cond_a
    new-instance v12, Lk8/W0$a;

    .line 185
    .line 186
    invoke-direct {v12, v8, v14, v0}, Lk8/W0$a;-><init>(ZLT0/o;Lkotlin/coroutines/Continuation;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_b
    check-cast v12, Loi/p;

    .line 193
    .line 194
    const/4 v0, 0x0

    .line 195
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    invoke-static {v11, v12, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 199
    .line 200
    .line 201
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    const v12, 0x7ee766c

    .line 204
    .line 205
    .line 206
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v10, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v12

    .line 213
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v18

    .line 217
    or-int v12, v12, v18

    .line 218
    .line 219
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    if-nez v12, :cond_c

    .line 224
    .line 225
    if-ne v2, v6, :cond_d

    .line 226
    .line 227
    :cond_c
    new-instance v2, Lk8/W0$b;

    .line 228
    .line 229
    const/4 v12, 0x0

    .line 230
    invoke-direct {v2, v15, v14, v12}, Lk8/W0$b;-><init>(LU/L;LT0/o;Lkotlin/coroutines/Continuation;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v10, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    :cond_d
    check-cast v2, Loi/p;

    .line 237
    .line 238
    const/4 v12, 0x0

    .line 239
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 240
    .line 241
    .line 242
    invoke-static {v0, v2, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 243
    .line 244
    .line 245
    const v2, 0x7ee92ce

    .line 246
    .line 247
    .line 248
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v10, v8}, Lz0/q;->c(Z)Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    invoke-virtual {v10, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v12

    .line 259
    or-int/2addr v2, v12

    .line 260
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v12

    .line 264
    if-nez v2, :cond_e

    .line 265
    .line 266
    if-ne v12, v6, :cond_f

    .line 267
    .line 268
    :cond_e
    new-instance v12, Lk8/W0$c;

    .line 269
    .line 270
    const/4 v2, 0x0

    .line 271
    invoke-direct {v12, v8, v9, v2}, Lk8/W0$c;-><init>(ZLN8/q;Lkotlin/coroutines/Continuation;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    :cond_f
    check-cast v12, Loi/p;

    .line 278
    .line 279
    const/4 v2, 0x0

    .line 280
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 281
    .line 282
    .line 283
    invoke-static {v11, v12, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 284
    .line 285
    .line 286
    const v2, 0x7eec024

    .line 287
    .line 288
    .line 289
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 290
    .line 291
    .line 292
    iget-object v2, v1, Lj8/c;->g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 293
    .line 294
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v11

    .line 298
    and-int/lit16 v7, v7, 0x1c00

    .line 299
    .line 300
    const/16 v12, 0x800

    .line 301
    .line 302
    if-ne v7, v12, :cond_10

    .line 303
    .line 304
    const/4 v7, 0x1

    .line 305
    goto :goto_6

    .line 306
    :cond_10
    const/4 v7, 0x0

    .line 307
    :goto_6
    or-int/2addr v7, v11

    .line 308
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v11

    .line 312
    if-nez v7, :cond_11

    .line 313
    .line 314
    if-ne v11, v6, :cond_12

    .line 315
    .line 316
    :cond_11
    new-instance v11, LV/F;

    .line 317
    .line 318
    const/4 v7, 0x4

    .line 319
    invoke-direct {v11, v2, v7, v4}, LV/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :cond_12
    move-object/from16 v20, v11

    .line 326
    .line 327
    check-cast v20, Loi/l;

    .line 328
    .line 329
    const/4 v12, 0x0

    .line 330
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 331
    .line 332
    .line 333
    new-instance v2, Lk8/W0$h;

    .line 334
    .line 335
    iget-object v7, v1, Lj8/c;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 336
    .line 337
    move-object v11, v15

    .line 338
    iget-object v15, v1, Lj8/c;->d:Ljava/lang/String;

    .line 339
    .line 340
    invoke-direct {v2, v15, v7, v9, v14}, Lk8/W0$h;-><init>(Ljava/lang/String;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;LN8/q;LT0/o;)V

    .line 341
    .line 342
    .line 343
    const v7, 0x7f602145

    .line 344
    .line 345
    .line 346
    const/4 v12, 0x1

    .line 347
    invoke-static {v7, v12, v2, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    move-object v7, v13

    .line 352
    new-instance v13, Lk8/W0$g;

    .line 353
    .line 354
    iget-object v14, v1, Lj8/c;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 355
    .line 356
    iget-object v12, v1, Lj8/c;->i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 357
    .line 358
    iget-object v4, v1, Lj8/c;->e:Lcom/apple/android/music/concerts/z;

    .line 359
    .line 360
    move-object/from16 v16, v4

    .line 361
    .line 362
    iget-object v4, v1, Lj8/c;->b:Lj8/C;

    .line 363
    .line 364
    move-object/from16 v17, v4

    .line 365
    .line 366
    iget-object v4, v1, Lj8/c;->c:LSb/B3;

    .line 367
    .line 368
    move-object/from16 v18, v4

    .line 369
    .line 370
    iget-object v4, v1, Lj8/c;->a:Lj8/C;

    .line 371
    .line 372
    move-object/from16 v19, v4

    .line 373
    .line 374
    move-object/from16 v23, v9

    .line 375
    .line 376
    move-object/from16 v22, v12

    .line 377
    .line 378
    move-object/from16 v21, v14

    .line 379
    .line 380
    move-object v14, v11

    .line 381
    invoke-direct/range {v13 .. v23}, Lk8/W0$g;-><init>(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;LN8/q;)V

    .line 382
    .line 383
    .line 384
    const v4, 0x58528077

    .line 385
    .line 386
    .line 387
    const/4 v12, 0x1

    .line 388
    invoke-static {v4, v12, v13, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 393
    .line 394
    const-string v12, "concert_hub_location_screen"

    .line 395
    .line 396
    invoke-static {v9, v12, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 397
    .line 398
    .line 399
    move-result-object v12

    .line 400
    sget-object v13, LRb/n;->c:Lz0/E1;

    .line 401
    .line 402
    invoke-virtual {v10, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v13

    .line 406
    check-cast v13, Lbc/l;

    .line 407
    .line 408
    iget v13, v13, Lbc/l;->b:F

    .line 409
    .line 410
    const/4 v14, 0x0

    .line 411
    const/4 v1, 0x2

    .line 412
    invoke-static {v12, v13, v14, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    invoke-static {v1, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    const-string v12, "<this>"

    .line 421
    .line 422
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    const v12, 0x61be5de1

    .line 426
    .line 427
    .line 428
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v10, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v7

    .line 435
    check-cast v7, LT0/o;

    .line 436
    .line 437
    const v12, -0x5bad9ace

    .line 438
    .line 439
    .line 440
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v10, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v12

    .line 447
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v13

    .line 451
    if-nez v12, :cond_13

    .line 452
    .line 453
    if-ne v13, v6, :cond_14

    .line 454
    .line 455
    :cond_13
    new-instance v13, Lcom/apple/android/music/utils/f0;

    .line 456
    .line 457
    invoke-direct {v13, v7}, Lcom/apple/android/music/utils/f0;-><init>(LT0/o;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v10, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    :cond_14
    check-cast v13, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 464
    .line 465
    const/4 v12, 0x0

    .line 466
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 467
    .line 468
    .line 469
    invoke-static {v1, v7, v13}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 474
    .line 475
    .line 476
    sget-object v7, LS/e;->c:LS/e$l;

    .line 477
    .line 478
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 479
    .line 480
    invoke-static {v7, v13, v10, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 481
    .line 482
    .line 483
    move-result-object v7

    .line 484
    iget-wide v12, v10, Lz0/q;->T:J

    .line 485
    .line 486
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 487
    .line 488
    .line 489
    move-result v12

    .line 490
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 491
    .line 492
    .line 493
    move-result-object v13

    .line 494
    invoke-static {v1, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 499
    .line 500
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 501
    .line 502
    .line 503
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 504
    .line 505
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 506
    .line 507
    .line 508
    iget-boolean v3, v10, Lz0/q;->S:Z

    .line 509
    .line 510
    if-eqz v3, :cond_15

    .line 511
    .line 512
    invoke-virtual {v10, v14}, Lz0/q;->H(Loi/a;)V

    .line 513
    .line 514
    .line 515
    goto :goto_7

    .line 516
    :cond_15
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 517
    .line 518
    .line 519
    :goto_7
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 520
    .line 521
    invoke-static {v7, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 522
    .line 523
    .line 524
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 525
    .line 526
    invoke-static {v13, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 527
    .line 528
    .line 529
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 530
    .line 531
    .line 532
    move-result-object v12

    .line 533
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 534
    .line 535
    invoke-static {v10, v12, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 536
    .line 537
    .line 538
    sget-object v12, Lo1/g$a;->h:Lo1/g$a$a;

    .line 539
    .line 540
    invoke-static {v10, v12}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 541
    .line 542
    .line 543
    move-object/from16 v16, v14

    .line 544
    .line 545
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 546
    .line 547
    invoke-static {v1, v14, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 548
    .line 549
    .line 550
    sget v1, Lk8/X0;->d:F

    .line 551
    .line 552
    invoke-static {v9, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    invoke-static {v5, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 557
    .line 558
    .line 559
    const v5, -0x718cfe4a

    .line 560
    .line 561
    .line 562
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v5

    .line 569
    if-ne v5, v6, :cond_16

    .line 570
    .line 571
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 572
    .line 573
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 574
    .line 575
    .line 576
    move-result-object v5

    .line 577
    invoke-virtual {v10, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 578
    .line 579
    .line 580
    :cond_16
    check-cast v5, Lz0/t0;

    .line 581
    .line 582
    move/from16 v20, v1

    .line 583
    .line 584
    const/4 v1, 0x0

    .line 585
    invoke-virtual {v10, v1}, Lz0/q;->Y(Z)V

    .line 586
    .line 587
    .line 588
    const v1, -0x718cf538

    .line 589
    .line 590
    .line 591
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v10, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    move/from16 v17, v1

    .line 599
    .line 600
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v1

    .line 604
    if-nez v17, :cond_17

    .line 605
    .line 606
    if-ne v1, v6, :cond_18

    .line 607
    .line 608
    :cond_17
    new-instance v1, Lk8/W0$d;

    .line 609
    .line 610
    const/4 v6, 0x0

    .line 611
    invoke-direct {v1, v11, v5, v6}, Lk8/W0$d;-><init>(LU/L;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v10, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 615
    .line 616
    .line 617
    :cond_18
    check-cast v1, Loi/p;

    .line 618
    .line 619
    const/4 v6, 0x0

    .line 620
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 621
    .line 622
    .line 623
    invoke-static {v0, v1, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 624
    .line 625
    .line 626
    if-eqz v15, :cond_19

    .line 627
    .line 628
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 629
    .line 630
    .line 631
    move-result v0

    .line 632
    if-nez v0, :cond_1b

    .line 633
    .line 634
    :cond_19
    if-eqz v8, :cond_1a

    .line 635
    .line 636
    goto :goto_8

    .line 637
    :cond_1a
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    check-cast v0, Ljava/lang/Boolean;

    .line 642
    .line 643
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 644
    .line 645
    .line 646
    move-result v0

    .line 647
    if-eqz v0, :cond_1c

    .line 648
    .line 649
    :cond_1b
    :goto_8
    const/16 v24, 0x1

    .line 650
    .line 651
    :goto_9
    const/4 v0, 0x1

    .line 652
    goto :goto_a

    .line 653
    :cond_1c
    const/16 v24, 0x0

    .line 654
    .line 655
    goto :goto_9

    .line 656
    :goto_a
    xor-int/lit8 v1, v24, 0x1

    .line 657
    .line 658
    sget-object v5, LO0/c$a;->n:LO0/e$a;

    .line 659
    .line 660
    new-instance v8, LS/e0;

    .line 661
    .line 662
    invoke-direct {v8, v5}, LS/e0;-><init>(LO0/e$a;)V

    .line 663
    .line 664
    .line 665
    move-object v5, v9

    .line 666
    sget-object v9, LTa/k;->a:LH/N0;

    .line 667
    .line 668
    move-object v6, v13

    .line 669
    move-object v13, v10

    .line 670
    sget-object v10, LTa/k;->b:LH/P0;

    .line 671
    .line 672
    move-object v11, v12

    .line 673
    sget-object v12, Lk8/m;->a:LH0/h;

    .line 674
    .line 675
    const/16 v15, 0x10

    .line 676
    .line 677
    move-object/from16 v17, v11

    .line 678
    .line 679
    const/4 v11, 0x0

    .line 680
    move-object/from16 v18, v14

    .line 681
    .line 682
    const v14, 0x186c06

    .line 683
    .line 684
    .line 685
    move-object/from16 v0, v16

    .line 686
    .line 687
    move-object/from16 v16, v5

    .line 688
    .line 689
    move-object v5, v0

    .line 690
    move-object/from16 v22, v4

    .line 691
    .line 692
    move-object v0, v6

    .line 693
    move-object v6, v7

    .line 694
    move-object/from16 v4, v18

    .line 695
    .line 696
    move v7, v1

    .line 697
    move-object/from16 v1, v17

    .line 698
    .line 699
    invoke-static/range {v7 .. v15}, LH/S;->f(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 700
    .line 701
    .line 702
    move-object v10, v13

    .line 703
    sget-object v13, LO0/c$a;->a:LO0/e;

    .line 704
    .line 705
    const-string v8, "invalid weight; must be greater than zero"

    .line 706
    .line 707
    const/high16 v9, 0x3f800000    # 1.0f

    .line 708
    .line 709
    if-eqz p1, :cond_20

    .line 710
    .line 711
    const v14, 0x4000aaf7

    .line 712
    .line 713
    .line 714
    invoke-virtual {v10, v14}, Lz0/q;->P(I)V

    .line 715
    .line 716
    .line 717
    const/16 v18, 0x0

    .line 718
    .line 719
    const/16 v19, 0x0

    .line 720
    .line 721
    const/16 v17, 0x0

    .line 722
    .line 723
    const/16 v21, 0x7

    .line 724
    .line 725
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 726
    .line 727
    .line 728
    move-result-object v14

    .line 729
    const/4 v15, 0x0

    .line 730
    invoke-static {v13, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 731
    .line 732
    .line 733
    move-result-object v13

    .line 734
    move-object/from16 v16, v8

    .line 735
    .line 736
    const v15, 0x7f7fffff    # Float.MAX_VALUE

    .line 737
    .line 738
    .line 739
    iget-wide v7, v10, Lz0/q;->T:J

    .line 740
    .line 741
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 742
    .line 743
    .line 744
    move-result v7

    .line 745
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 746
    .line 747
    .line 748
    move-result-object v8

    .line 749
    invoke-static {v14, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 750
    .line 751
    .line 752
    move-result-object v14

    .line 753
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 754
    .line 755
    .line 756
    const-wide/16 v17, 0x0

    .line 757
    .line 758
    iget-boolean v11, v10, Lz0/q;->S:Z

    .line 759
    .line 760
    if-eqz v11, :cond_1d

    .line 761
    .line 762
    invoke-virtual {v10, v5}, Lz0/q;->H(Loi/a;)V

    .line 763
    .line 764
    .line 765
    goto :goto_b

    .line 766
    :cond_1d
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 767
    .line 768
    .line 769
    :goto_b
    invoke-static {v13, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 770
    .line 771
    .line 772
    invoke-static {v8, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 773
    .line 774
    .line 775
    invoke-static {v7, v10, v0, v10, v1}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 776
    .line 777
    .line 778
    invoke-static {v14, v4, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 779
    .line 780
    .line 781
    const/4 v0, 0x6

    .line 782
    const/4 v12, 0x1

    .line 783
    invoke-static {v0, v2, v10, v12}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 784
    .line 785
    .line 786
    float-to-double v0, v9

    .line 787
    cmpl-double v0, v0, v17

    .line 788
    .line 789
    if-lez v0, :cond_1e

    .line 790
    .line 791
    goto :goto_c

    .line 792
    :cond_1e
    invoke-static/range {v16 .. v16}, LT/a;->a(Ljava/lang/String;)V

    .line 793
    .line 794
    .line 795
    :goto_c
    new-instance v1, LS/x0;

    .line 796
    .line 797
    cmpl-float v0, v9, v15

    .line 798
    .line 799
    if-lez v0, :cond_1f

    .line 800
    .line 801
    move v7, v15

    .line 802
    :goto_d
    const/4 v12, 0x1

    .line 803
    goto :goto_e

    .line 804
    :cond_1f
    move v7, v9

    .line 805
    goto :goto_d

    .line 806
    :goto_e
    invoke-direct {v1, v7, v12}, LS/x0;-><init>(FZ)V

    .line 807
    .line 808
    .line 809
    sget v5, Lk8/X0;->c:F

    .line 810
    .line 811
    const/4 v3, 0x0

    .line 812
    const/4 v4, 0x0

    .line 813
    const/4 v2, 0x0

    .line 814
    const/4 v6, 0x7

    .line 815
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 816
    .line 817
    .line 818
    move-result-object v7

    .line 819
    new-instance v0, Lk8/W0$e;

    .line 820
    .line 821
    move-object/from16 v8, v22

    .line 822
    .line 823
    invoke-direct {v0, v8}, Lk8/W0$e;-><init>(LH0/h;)V

    .line 824
    .line 825
    .line 826
    const v1, 0x199f3278

    .line 827
    .line 828
    .line 829
    invoke-static {v1, v12, v0, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 830
    .line 831
    .line 832
    move-result-object v9

    .line 833
    const/4 v12, 0x6

    .line 834
    const/4 v8, 0x0

    .line 835
    const/16 v11, 0xc00

    .line 836
    .line 837
    invoke-static/range {v7 .. v12}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 838
    .line 839
    .line 840
    const/4 v12, 0x0

    .line 841
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 842
    .line 843
    .line 844
    const/4 v1, 0x1

    .line 845
    goto/16 :goto_13

    .line 846
    .line 847
    :cond_20
    move-object/from16 v14, v16

    .line 848
    .line 849
    const v15, 0x7f7fffff    # Float.MAX_VALUE

    .line 850
    .line 851
    .line 852
    const-wide/16 v17, 0x0

    .line 853
    .line 854
    move-object/from16 v16, v8

    .line 855
    .line 856
    move-object/from16 v8, v22

    .line 857
    .line 858
    const v7, 0x40076757

    .line 859
    .line 860
    .line 861
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 862
    .line 863
    .line 864
    float-to-double v11, v9

    .line 865
    cmpl-double v7, v11, v17

    .line 866
    .line 867
    if-lez v7, :cond_21

    .line 868
    .line 869
    goto :goto_f

    .line 870
    :cond_21
    invoke-static/range {v16 .. v16}, LT/a;->a(Ljava/lang/String;)V

    .line 871
    .line 872
    .line 873
    :goto_f
    new-instance v7, LS/x0;

    .line 874
    .line 875
    cmpl-float v11, v9, v15

    .line 876
    .line 877
    if-lez v11, :cond_22

    .line 878
    .line 879
    :goto_10
    const/4 v12, 0x1

    .line 880
    goto :goto_11

    .line 881
    :cond_22
    move v15, v9

    .line 882
    goto :goto_10

    .line 883
    :goto_11
    invoke-direct {v7, v15, v12}, LS/x0;-><init>(FZ)V

    .line 884
    .line 885
    .line 886
    new-instance v9, Lk8/W0$f;

    .line 887
    .line 888
    invoke-direct {v9, v8}, Lk8/W0$f;-><init>(LH0/h;)V

    .line 889
    .line 890
    .line 891
    const v8, -0x53a11771

    .line 892
    .line 893
    .line 894
    invoke-static {v8, v12, v9, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 895
    .line 896
    .line 897
    move-result-object v9

    .line 898
    const/4 v12, 0x6

    .line 899
    const/4 v8, 0x0

    .line 900
    const/16 v11, 0xc00

    .line 901
    .line 902
    invoke-static/range {v7 .. v12}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 903
    .line 904
    .line 905
    invoke-static {v10}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 906
    .line 907
    .line 908
    move-result-object v7

    .line 909
    invoke-static {v10}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 910
    .line 911
    .line 912
    move-result-object v8

    .line 913
    new-instance v9, LS/H;

    .line 914
    .line 915
    iget-object v7, v7, LS/w1;->c:LS/b;

    .line 916
    .line 917
    iget-object v8, v8, LS/w1;->e:LS/b;

    .line 918
    .line 919
    invoke-direct {v9, v7, v8}, LS/H;-><init>(LS/t1;LS/t1;)V

    .line 920
    .line 921
    .line 922
    new-instance v7, LS/z0;

    .line 923
    .line 924
    const/16 v8, 0x20

    .line 925
    .line 926
    invoke-direct {v7, v9, v8}, LS/z0;-><init>(LS/t1;I)V

    .line 927
    .line 928
    .line 929
    invoke-static {v14, v7}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 930
    .line 931
    .line 932
    move-result-object v7

    .line 933
    const/4 v12, 0x0

    .line 934
    invoke-static {v13, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 935
    .line 936
    .line 937
    move-result-object v8

    .line 938
    iget-wide v11, v10, Lz0/q;->T:J

    .line 939
    .line 940
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 941
    .line 942
    .line 943
    move-result v9

    .line 944
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 945
    .line 946
    .line 947
    move-result-object v11

    .line 948
    invoke-static {v7, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 949
    .line 950
    .line 951
    move-result-object v7

    .line 952
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 953
    .line 954
    .line 955
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 956
    .line 957
    if-eqz v12, :cond_23

    .line 958
    .line 959
    invoke-virtual {v10, v5}, Lz0/q;->H(Loi/a;)V

    .line 960
    .line 961
    .line 962
    goto :goto_12

    .line 963
    :cond_23
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 964
    .line 965
    .line 966
    :goto_12
    invoke-static {v8, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 967
    .line 968
    .line 969
    invoke-static {v11, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 970
    .line 971
    .line 972
    invoke-static {v9, v10, v0, v10, v1}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 973
    .line 974
    .line 975
    invoke-static {v7, v4, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 976
    .line 977
    .line 978
    const/4 v0, 0x6

    .line 979
    const/4 v1, 0x1

    .line 980
    const/4 v12, 0x0

    .line 981
    invoke-static {v0, v2, v10, v1, v12}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    .line 982
    .line 983
    .line 984
    :goto_13
    invoke-virtual {v10, v1}, Lz0/q;->Y(Z)V

    .line 985
    .line 986
    .line 987
    :goto_14
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 988
    .line 989
    .line 990
    move-result-object v6

    .line 991
    if-eqz v6, :cond_24

    .line 992
    .line 993
    new-instance v0, Lk8/V0;

    .line 994
    .line 995
    move-object/from16 v1, p0

    .line 996
    .line 997
    move/from16 v2, p1

    .line 998
    .line 999
    move/from16 v3, p2

    .line 1000
    .line 1001
    move-object/from16 v4, p3

    .line 1002
    .line 1003
    move/from16 v5, p5

    .line 1004
    .line 1005
    invoke-direct/range {v0 .. v5}, Lk8/V0;-><init>(Lj8/c;ZFLoi/a;I)V

    .line 1006
    .line 1007
    .line 1008
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 1009
    .line 1010
    :cond_24
    return-void
.end method

.method public static final b(Ljava/lang/String;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;Loi/l;Lz0/n;I)V
    .locals 41

    .line 1
    const v0, 0x21a38ce8

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p3

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v12

    .line 10
    move-object/from16 v0, p0

    .line 11
    .line 12
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int v1, p4, v1

    .line 22
    .line 23
    move-object/from16 v2, p1

    .line 24
    .line 25
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const/16 v3, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v3, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v1, v3

    .line 37
    move-object/from16 v3, p2

    .line 38
    .line 39
    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    const/16 v4, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v4, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v1, v4

    .line 51
    and-int/lit16 v4, v1, 0x93

    .line 52
    .line 53
    const/16 v5, 0x92

    .line 54
    .line 55
    if-ne v4, v5, :cond_4

    .line 56
    .line 57
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_4
    :goto_3
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 70
    .line 71
    const/high16 v5, 0x3f800000    # 1.0f

    .line 72
    .line 73
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    sget v5, Lk8/X0;->b:F

    .line 78
    .line 79
    const/4 v6, 0x0

    .line 80
    const/4 v7, 0x1

    .line 81
    invoke-static {v4, v6, v5, v7}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    int-to-float v5, v7

    .line 86
    sget v6, Lw0/z1;->a:F

    .line 87
    .line 88
    sget-object v6, Ly0/p;->a:Ly0/m;

    .line 89
    .line 90
    invoke-static {v6, v12}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 91
    .line 92
    .line 93
    move-result-wide v6

    .line 94
    sget-object v8, LRb/n;->f:Lz0/E1;

    .line 95
    .line 96
    invoke-virtual {v12, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    check-cast v8, Lbc/f;

    .line 101
    .line 102
    iget-object v8, v8, Lbc/f;->d:La0/g;

    .line 103
    .line 104
    invoke-static {v5, v6, v7, v4, v8}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 105
    .line 106
    .line 107
    move-result-object v38

    .line 108
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 109
    .line 110
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    check-cast v5, Lbc/a;

    .line 115
    .line 116
    iget-wide v5, v5, Lbc/a;->A:J

    .line 117
    .line 118
    const v7, -0x3701abca

    .line 119
    .line 120
    .line 121
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 122
    .line 123
    .line 124
    sget-object v7, Lw0/B5;->a:Lw0/B5;

    .line 125
    .line 126
    sget-wide v7, LV0/y;->e:J

    .line 127
    .line 128
    const v9, 0x3e4ccccd    # 0.2f

    .line 129
    .line 130
    .line 131
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 132
    .line 133
    .line 134
    move-result-wide v7

    .line 135
    sget-wide v9, LV0/y;->h:J

    .line 136
    .line 137
    const v11, 0x3ecccccd    # 0.4f

    .line 138
    .line 139
    .line 140
    invoke-static {v9, v10, v11}, LV0/y;->b(JF)J

    .line 141
    .line 142
    .line 143
    move-result-wide v13

    .line 144
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    check-cast v11, Lbc/a;

    .line 149
    .line 150
    move/from16 p3, v1

    .line 151
    .line 152
    iget-wide v0, v11, Lbc/a;->z:J

    .line 153
    .line 154
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    check-cast v11, Lbc/a;

    .line 159
    .line 160
    move-wide v15, v0

    .line 161
    iget-wide v0, v11, Lbc/a;->z:J

    .line 162
    .line 163
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    check-cast v4, Lbc/a;

    .line 168
    .line 169
    move-wide/from16 v17, v0

    .line 170
    .line 171
    iget-wide v0, v4, Lbc/a;->z:J

    .line 172
    .line 173
    const v36, 0x7fffc6cc

    .line 174
    .line 175
    .line 176
    const/16 v37, 0xfff

    .line 177
    .line 178
    move-wide/from16 v19, v5

    .line 179
    .line 180
    move-wide v5, v13

    .line 181
    move-wide v13, v0

    .line 182
    move-wide v1, v15

    .line 183
    move-wide v15, v9

    .line 184
    const-wide/16 v9, 0x0

    .line 185
    .line 186
    move-object/from16 v35, v12

    .line 187
    .line 188
    const-wide/16 v11, 0x0

    .line 189
    .line 190
    const-wide/16 v21, 0x0

    .line 191
    .line 192
    const-wide/16 v23, 0x0

    .line 193
    .line 194
    const-wide/16 v25, 0x0

    .line 195
    .line 196
    const-wide/16 v27, 0x0

    .line 197
    .line 198
    const-wide/16 v29, 0x0

    .line 199
    .line 200
    const-wide/16 v31, 0x0

    .line 201
    .line 202
    const-wide/16 v33, 0x0

    .line 203
    .line 204
    move-wide/from16 v3, v17

    .line 205
    .line 206
    move-wide/from16 v17, v15

    .line 207
    .line 208
    move-wide/from16 v39, v19

    .line 209
    .line 210
    move-wide/from16 v19, v15

    .line 211
    .line 212
    move/from16 v0, p3

    .line 213
    .line 214
    invoke-static/range {v1 .. v37}, Lw0/B5;->d(JJJJJJJJJJJJJJJJJLz0/n;II)Lw0/u5;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    move-object/from16 v12, v35

    .line 219
    .line 220
    const/4 v1, 0x0

    .line 221
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 222
    .line 223
    .line 224
    sget-object v5, Lk8/m;->b:LH0/h;

    .line 225
    .line 226
    shl-int/lit8 v1, v0, 0x3

    .line 227
    .line 228
    and-int/lit8 v2, v1, 0x70

    .line 229
    .line 230
    const v3, 0x36000

    .line 231
    .line 232
    .line 233
    or-int/2addr v2, v3

    .line 234
    and-int/lit16 v1, v1, 0x380

    .line 235
    .line 236
    or-int/2addr v1, v2

    .line 237
    shl-int/lit8 v0, v0, 0x15

    .line 238
    .line 239
    const/high16 v2, 0x70000000

    .line 240
    .line 241
    and-int/2addr v0, v2

    .line 242
    or-int v13, v1, v0

    .line 243
    .line 244
    const v6, 0x7f0807fc

    .line 245
    .line 246
    .line 247
    const/4 v10, 0x0

    .line 248
    const/4 v4, 0x0

    .line 249
    const/16 v14, 0x108

    .line 250
    .line 251
    move-object/from16 v2, p0

    .line 252
    .line 253
    move-object/from16 v3, p1

    .line 254
    .line 255
    move-object/from16 v11, p2

    .line 256
    .line 257
    move-object/from16 v1, v38

    .line 258
    .line 259
    move-wide/from16 v8, v39

    .line 260
    .line 261
    invoke-static/range {v1 .. v14}, Ls7/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;LH0/h;ILw0/u5;JILoi/l;Lz0/n;II)V

    .line 262
    .line 263
    .line 264
    :goto_4
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    if-eqz v6, :cond_5

    .line 269
    .line 270
    new-instance v0, Lcom/apple/android/music/collection2/fragment/e;

    .line 271
    .line 272
    const/4 v5, 0x1

    .line 273
    move-object/from16 v1, p0

    .line 274
    .line 275
    move-object/from16 v2, p1

    .line 276
    .line 277
    move-object/from16 v3, p2

    .line 278
    .line 279
    move/from16 v4, p4

    .line 280
    .line 281
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection2/fragment/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 282
    .line 283
    .line 284
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 285
    .line 286
    :cond_5
    return-void
.end method
