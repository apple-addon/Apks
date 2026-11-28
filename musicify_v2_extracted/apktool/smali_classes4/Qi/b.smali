.class public final LQi/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:LQi/i;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQi/i;LFi/g;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LQi/b;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQi/b;->b:LQi/i;

    iput-object p2, p0, LQi/b;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LQi/i;LRi/v;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LQi/b;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LQi/b;->c:Ljava/lang/Object;

    iput-object p1, p0, LQi/b;->b:LQi/i;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LQi/b;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LQi/b;->c:Ljava/lang/Object;

    .line 9
    .line 10
    move-object v2, v1

    .line 11
    check-cast v2, LRi/v;

    .line 12
    .line 13
    iget-object v1, v2, LRi/v;->o:LUi/g;

    .line 14
    .line 15
    invoke-interface {v1}, LUi/g;->f()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v3, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const/4 v9, 0x0

    .line 37
    iget-object v10, v2, LRi/L;->b:LQi/i;

    .line 38
    .line 39
    iget-object v11, v2, LRi/v;->n:LEi/e;

    .line 40
    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, LUi/k;

    .line 48
    .line 49
    invoke-static {v10, v4}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    iget-object v6, v10, LQi/i;->a:LQi/c;

    .line 54
    .line 55
    iget-object v7, v6, LQi/c;->j:LJi/k;

    .line 56
    .line 57
    invoke-virtual {v7, v4}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-static {v11, v5, v9, v7}, LPi/b;->a1(LEi/e;LFi/g;ZLTi/a;)LPi/b;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-interface {v11}, LEi/e;->n()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    iget-object v8, v10, LQi/i;->c:Ljava/lang/Object;

    .line 74
    .line 75
    new-instance v12, LQi/j;

    .line 76
    .line 77
    invoke-direct {v12, v10, v5, v4, v7}, LQi/j;-><init>(LQi/i;LEi/l;LUi/y;I)V

    .line 78
    .line 79
    .line 80
    new-instance v7, LQi/i;

    .line 81
    .line 82
    invoke-direct {v7, v6, v12, v8}, LQi/i;-><init>(LQi/c;LQi/k;Lai/k;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v4}, LUi/k;->g()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-static {v7, v5, v6}, LRi/L;->u(LQi/i;LHi/D;Ljava/util/List;)LRi/L$b;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-interface {v11}, LEi/e;->n()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    const-string v10, "getDeclaredTypeParameters(...)"

    .line 98
    .line 99
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast v8, Ljava/util/Collection;

    .line 103
    .line 104
    invoke-interface {v4}, LUi/y;->getTypeParameters()Ljava/util/ArrayList;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    new-instance v12, Ljava/util/ArrayList;

    .line 109
    .line 110
    const/16 v13, 0xa

    .line 111
    .line 112
    invoke-static {v10, v13}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 113
    .line 114
    .line 115
    move-result v13

    .line 116
    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v13

    .line 127
    if-eqz v13, :cond_0

    .line 128
    .line 129
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    check-cast v13, LUi/x;

    .line 134
    .line 135
    iget-object v14, v7, LQi/i;->b:LQi/k;

    .line 136
    .line 137
    invoke-interface {v14, v13}, LQi/k;->a(LUi/x;)LEi/g0;

    .line 138
    .line 139
    .line 140
    move-result-object v13

    .line 141
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_0
    invoke-static {v12, v8}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    invoke-interface {v4}, LUi/r;->getVisibility()LEi/q0;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v4}, LNi/L;->a(LEi/q0;)LEi/r;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    iget-object v10, v6, LRi/L$b;->a:Ljava/util/List;

    .line 161
    .line 162
    invoke-virtual {v5, v10, v4, v8}, LHi/o;->Z0(Ljava/util/List;LEi/r;Ljava/util/List;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5, v9}, LPi/b;->T0(Z)V

    .line 166
    .line 167
    .line 168
    iget-boolean v4, v6, LRi/L$b;->b:Z

    .line 169
    .line 170
    invoke-virtual {v5, v4}, LPi/b;->U0(Z)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v11}, LEi/e;->m()Luj/H;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-virtual {v5, v4}, LHi/D;->V0(Luj/H;)V

    .line 178
    .line 179
    .line 180
    iget-object v4, v7, LQi/i;->a:LQi/c;

    .line 181
    .line 182
    iget-object v4, v4, LQi/c;->g:LOi/j$a;

    .line 183
    .line 184
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :cond_1
    iget-object v1, v2, LRi/v;->o:LUi/g;

    .line 193
    .line 194
    invoke-interface {v1}, LUi/g;->l()Z

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    sget-object v5, LFi/g$a;->a:LFi/g$a$a;

    .line 199
    .line 200
    const-string v6, "PROTECTED_AND_PACKAGE"

    .line 201
    .line 202
    const-string v7, "getVisibility(...)"

    .line 203
    .line 204
    const/4 v8, 0x0

    .line 205
    const/4 v12, 0x6

    .line 206
    const/4 v13, 0x1

    .line 207
    iget-object v0, v0, LQi/b;->b:LQi/i;

    .line 208
    .line 209
    const/16 v22, 0x0

    .line 210
    .line 211
    if-eqz v4, :cond_7

    .line 212
    .line 213
    iget-object v4, v10, LQi/i;->a:LQi/c;

    .line 214
    .line 215
    iget-object v4, v4, LQi/c;->j:LJi/k;

    .line 216
    .line 217
    invoke-virtual {v4, v1}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-static {v11, v5, v13, v4}, LPi/b;->a1(LEi/e;LFi/g;ZLTi/a;)LPi/b;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    invoke-interface {v1}, LUi/g;->h()Ljava/util/ArrayList;

    .line 226
    .line 227
    .line 228
    move-result-object v14

    .line 229
    new-instance v15, Ljava/util/ArrayList;

    .line 230
    .line 231
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 232
    .line 233
    .line 234
    move-result v13

    .line 235
    invoke-direct {v15, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 236
    .line 237
    .line 238
    sget-object v13, Luj/l0;->COMMON:Luj/l0;

    .line 239
    .line 240
    invoke-static {v13, v9, v8, v12}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 245
    .line 246
    .line 247
    move-result-object v24

    .line 248
    move-object v14, v15

    .line 249
    move v15, v9

    .line 250
    :goto_2
    invoke-interface/range {v24 .. v24}, Ljava/util/Iterator;->hasNext()Z

    .line 251
    .line 252
    .line 253
    move-result v17

    .line 254
    if-eqz v17, :cond_2

    .line 255
    .line 256
    add-int/lit8 v25, v15, 0x1

    .line 257
    .line 258
    invoke-interface/range {v24 .. v24}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v17

    .line 262
    move-object/from16 v12, v17

    .line 263
    .line 264
    check-cast v12, LUi/v;

    .line 265
    .line 266
    invoke-interface {v12}, LUi/v;->getType()LUi/w;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    iget-object v9, v10, LQi/i;->d:LSi/d;

    .line 271
    .line 272
    invoke-virtual {v9, v8, v13}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 273
    .line 274
    .line 275
    move-result-object v8

    .line 276
    iget-object v9, v10, LQi/i;->a:LQi/c;

    .line 277
    .line 278
    new-instance v17, LHi/e0;

    .line 279
    .line 280
    move-object/from16 v19, v17

    .line 281
    .line 282
    invoke-interface {v12}, LUi/s;->getName()Ldj/f;

    .line 283
    .line 284
    .line 285
    move-result-object v17

    .line 286
    iget-object v9, v9, LQi/c;->j:LJi/k;

    .line 287
    .line 288
    invoke-virtual {v9, v12}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 289
    .line 290
    .line 291
    move-result-object v23

    .line 292
    const/16 v20, 0x0

    .line 293
    .line 294
    const/16 v21, 0x0

    .line 295
    .line 296
    move-object v9, v14

    .line 297
    const/4 v14, 0x0

    .line 298
    move-object/from16 v12, v19

    .line 299
    .line 300
    const/16 v19, 0x0

    .line 301
    .line 302
    move-object/from16 v16, v5

    .line 303
    .line 304
    move-object/from16 v18, v8

    .line 305
    .line 306
    move-object v5, v9

    .line 307
    move-object v8, v13

    .line 308
    const/4 v9, 0x1

    .line 309
    move-object v13, v4

    .line 310
    const/4 v4, 0x6

    .line 311
    invoke-direct/range {v12 .. v23}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 312
    .line 313
    .line 314
    move-object v15, v12

    .line 315
    move-object v14, v13

    .line 316
    move-object/from16 v13, v16

    .line 317
    .line 318
    move-object/from16 v12, v22

    .line 319
    .line 320
    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move/from16 v15, v25

    .line 324
    .line 325
    const/4 v9, 0x0

    .line 326
    move v12, v4

    .line 327
    move-object v4, v14

    .line 328
    move-object v14, v5

    .line 329
    move-object v5, v13

    .line 330
    move-object v13, v8

    .line 331
    const/4 v8, 0x0

    .line 332
    goto :goto_2

    .line 333
    :cond_2
    move-object v13, v5

    .line 334
    move v15, v9

    .line 335
    move-object v5, v14

    .line 336
    const/4 v9, 0x1

    .line 337
    move-object v14, v4

    .line 338
    move v4, v12

    .line 339
    move-object/from16 v12, v22

    .line 340
    .line 341
    invoke-virtual {v14, v15}, LPi/b;->U0(Z)V

    .line 342
    .line 343
    .line 344
    invoke-interface {v11}, LEi/e;->getVisibility()LEi/r;

    .line 345
    .line 346
    .line 347
    move-result-object v8

    .line 348
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    sget-object v15, LNi/s;->b:LNi/s$b;

    .line 352
    .line 353
    invoke-virtual {v8, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v15

    .line 357
    if-eqz v15, :cond_3

    .line 358
    .line 359
    sget-object v8, LNi/s;->c:LNi/s$c;

    .line 360
    .line 361
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    :cond_3
    invoke-virtual {v14, v5, v8}, LHi/o;->Y0(Ljava/util/List;LEi/r;)V

    .line 365
    .line 366
    .line 367
    const/4 v15, 0x0

    .line 368
    invoke-virtual {v14, v15}, LPi/b;->T0(Z)V

    .line 369
    .line 370
    .line 371
    invoke-interface {v11}, LEi/e;->m()Luj/H;

    .line 372
    .line 373
    .line 374
    move-result-object v5

    .line 375
    invoke-virtual {v14, v5}, LHi/D;->V0(Luj/H;)V

    .line 376
    .line 377
    .line 378
    const/4 v5, 0x2

    .line 379
    invoke-static {v14, v5}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 384
    .line 385
    .line 386
    move-result v15

    .line 387
    if-eqz v15, :cond_4

    .line 388
    .line 389
    goto :goto_4

    .line 390
    :cond_4
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 391
    .line 392
    .line 393
    move-result-object v15

    .line 394
    :goto_3
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 395
    .line 396
    .line 397
    move-result v16

    .line 398
    if-eqz v16, :cond_6

    .line 399
    .line 400
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v16

    .line 404
    move-object/from16 v12, v16

    .line 405
    .line 406
    check-cast v12, LEi/d;

    .line 407
    .line 408
    invoke-static {v12, v5}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v12

    .line 412
    invoke-static {v12, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v12

    .line 416
    if-eqz v12, :cond_5

    .line 417
    .line 418
    goto :goto_5

    .line 419
    :cond_5
    const/4 v12, 0x0

    .line 420
    goto :goto_3

    .line 421
    :cond_6
    :goto_4
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    iget-object v5, v0, LQi/i;->a:LQi/c;

    .line 425
    .line 426
    iget-object v5, v5, LQi/c;->g:LOi/j$a;

    .line 427
    .line 428
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 429
    .line 430
    .line 431
    goto :goto_5

    .line 432
    :cond_7
    move v4, v12

    .line 433
    move v9, v13

    .line 434
    move-object v13, v5

    .line 435
    :goto_5
    iget-object v5, v0, LQi/i;->a:LQi/c;

    .line 436
    .line 437
    iget-object v5, v5, LQi/c;->x:Llj/d;

    .line 438
    .line 439
    invoke-interface {v5, v11, v3, v0}, Llj/d;->g(LEi/e;Ljava/util/ArrayList;LQi/i;)V

    .line 440
    .line 441
    .line 442
    iget-object v12, v0, LQi/i;->a:LQi/c;

    .line 443
    .line 444
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 445
    .line 446
    .line 447
    move-result v5

    .line 448
    if-eqz v5, :cond_11

    .line 449
    .line 450
    invoke-interface {v1}, LUi/g;->j()Z

    .line 451
    .line 452
    .line 453
    move-result v3

    .line 454
    invoke-interface {v1}, LUi/g;->D()Z

    .line 455
    .line 456
    .line 457
    if-nez v3, :cond_8

    .line 458
    .line 459
    const/16 v22, 0x0

    .line 460
    .line 461
    goto/16 :goto_e

    .line 462
    .line 463
    :cond_8
    iget-object v5, v10, LQi/i;->a:LQi/c;

    .line 464
    .line 465
    iget-object v5, v5, LQi/c;->j:LJi/k;

    .line 466
    .line 467
    invoke-virtual {v5, v1}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    invoke-static {v11, v13, v9, v5}, LPi/b;->a1(LEi/e;LFi/g;ZLTi/a;)LPi/b;

    .line 472
    .line 473
    .line 474
    move-result-object v5

    .line 475
    if-eqz v3, :cond_f

    .line 476
    .line 477
    invoke-interface {v1}, LUi/g;->v()Ljava/util/Collection;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    new-instance v3, Ljava/util/ArrayList;

    .line 482
    .line 483
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 484
    .line 485
    .line 486
    move-result v8

    .line 487
    invoke-direct {v3, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 488
    .line 489
    .line 490
    sget-object v8, Luj/l0;->COMMON:Luj/l0;

    .line 491
    .line 492
    const/4 v13, 0x0

    .line 493
    invoke-static {v8, v9, v13, v4}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 494
    .line 495
    .line 496
    move-result-object v13

    .line 497
    check-cast v1, Ljava/lang/Iterable;

    .line 498
    .line 499
    new-instance v4, Ljava/util/ArrayList;

    .line 500
    .line 501
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 502
    .line 503
    .line 504
    new-instance v8, Ljava/util/ArrayList;

    .line 505
    .line 506
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 507
    .line 508
    .line 509
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 514
    .line 515
    .line 516
    move-result v14

    .line 517
    if-eqz v14, :cond_a

    .line 518
    .line 519
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v14

    .line 523
    move-object v15, v14

    .line 524
    check-cast v15, LUi/q;

    .line 525
    .line 526
    invoke-interface {v15}, LUi/s;->getName()Ldj/f;

    .line 527
    .line 528
    .line 529
    move-result-object v15

    .line 530
    sget-object v9, LNi/B;->b:Ldj/f;

    .line 531
    .line 532
    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 533
    .line 534
    .line 535
    move-result v9

    .line 536
    if-eqz v9, :cond_9

    .line 537
    .line 538
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    goto :goto_7

    .line 542
    :cond_9
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    :goto_7
    const/4 v9, 0x1

    .line 546
    goto :goto_6

    .line 547
    :cond_a
    new-instance v1, Lkotlin/Pair;

    .line 548
    .line 549
    invoke-direct {v1, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v4

    .line 556
    check-cast v4, Ljava/util/List;

    .line 557
    .line 558
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v1

    .line 562
    check-cast v1, Ljava/util/List;

    .line 563
    .line 564
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 565
    .line 566
    .line 567
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v4

    .line 571
    check-cast v4, LUi/q;

    .line 572
    .line 573
    iget-object v9, v10, LQi/i;->d:LSi/d;

    .line 574
    .line 575
    if-eqz v4, :cond_c

    .line 576
    .line 577
    invoke-interface {v4}, LUi/q;->y()LKi/G;

    .line 578
    .line 579
    .line 580
    move-result-object v8

    .line 581
    instance-of v14, v8, LUi/f;

    .line 582
    .line 583
    if-eqz v14, :cond_b

    .line 584
    .line 585
    new-instance v14, Lkotlin/Pair;

    .line 586
    .line 587
    check-cast v8, LUi/f;

    .line 588
    .line 589
    move-object/from16 p0, v1

    .line 590
    .line 591
    const/4 v15, 0x1

    .line 592
    invoke-virtual {v9, v8, v13, v15}, LSi/d;->c(LUi/f;LSi/a;Z)Luj/o0;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    invoke-interface {v8}, LUi/f;->u()LKi/G;

    .line 597
    .line 598
    .line 599
    move-result-object v8

    .line 600
    invoke-virtual {v9, v8, v13}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 601
    .line 602
    .line 603
    move-result-object v8

    .line 604
    invoke-direct {v14, v1, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 605
    .line 606
    .line 607
    goto :goto_8

    .line 608
    :cond_b
    move-object/from16 p0, v1

    .line 609
    .line 610
    new-instance v14, Lkotlin/Pair;

    .line 611
    .line 612
    invoke-virtual {v9, v8, v13}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    const/4 v8, 0x0

    .line 617
    invoke-direct {v14, v1, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    :goto_8
    invoke-virtual {v14}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v1

    .line 624
    check-cast v1, Luj/z;

    .line 625
    .line 626
    invoke-virtual {v14}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    check-cast v8, Luj/z;

    .line 631
    .line 632
    move-object v14, v6

    .line 633
    move-object v6, v4

    .line 634
    move-object v4, v5

    .line 635
    const/4 v5, 0x0

    .line 636
    move-object/from16 v26, v7

    .line 637
    .line 638
    move-object v7, v1

    .line 639
    move-object/from16 v1, v26

    .line 640
    .line 641
    invoke-virtual/range {v2 .. v8}, LRi/v;->v(Ljava/util/ArrayList;LPi/b;ILUi/q;Luj/z;Luj/z;)V

    .line 642
    .line 643
    .line 644
    goto :goto_9

    .line 645
    :cond_c
    move-object/from16 p0, v1

    .line 646
    .line 647
    move-object v14, v6

    .line 648
    move-object v1, v7

    .line 649
    move-object v6, v4

    .line 650
    move-object v4, v5

    .line 651
    :goto_9
    if-eqz v6, :cond_d

    .line 652
    .line 653
    const/4 v15, 0x1

    .line 654
    goto :goto_a

    .line 655
    :cond_d
    const/4 v15, 0x0

    .line 656
    :goto_a
    move-object/from16 v5, p0

    .line 657
    .line 658
    check-cast v5, Ljava/lang/Iterable;

    .line 659
    .line 660
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 661
    .line 662
    .line 663
    move-result-object v17

    .line 664
    const/4 v5, 0x0

    .line 665
    :goto_b
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 666
    .line 667
    .line 668
    move-result v6

    .line 669
    if-eqz v6, :cond_e

    .line 670
    .line 671
    add-int/lit8 v18, v5, 0x1

    .line 672
    .line 673
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v6

    .line 677
    check-cast v6, LUi/q;

    .line 678
    .line 679
    invoke-interface {v6}, LUi/q;->y()LKi/G;

    .line 680
    .line 681
    .line 682
    move-result-object v7

    .line 683
    invoke-virtual {v9, v7, v13}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 684
    .line 685
    .line 686
    move-result-object v7

    .line 687
    add-int/2addr v5, v15

    .line 688
    const/4 v8, 0x0

    .line 689
    invoke-virtual/range {v2 .. v8}, LRi/v;->v(Ljava/util/ArrayList;LPi/b;ILUi/q;Luj/z;Luj/z;)V

    .line 690
    .line 691
    .line 692
    move/from16 v5, v18

    .line 693
    .line 694
    goto :goto_b

    .line 695
    :cond_e
    :goto_c
    const/4 v15, 0x0

    .line 696
    goto :goto_d

    .line 697
    :cond_f
    move-object v4, v5

    .line 698
    move-object v14, v6

    .line 699
    move-object v1, v7

    .line 700
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 701
    .line 702
    goto :goto_c

    .line 703
    :goto_d
    invoke-virtual {v4, v15}, LPi/b;->U0(Z)V

    .line 704
    .line 705
    .line 706
    invoke-interface {v11}, LEi/e;->getVisibility()LEi/r;

    .line 707
    .line 708
    .line 709
    move-result-object v2

    .line 710
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    sget-object v1, LNi/s;->b:LNi/s$b;

    .line 714
    .line 715
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    move-result v1

    .line 719
    if-eqz v1, :cond_10

    .line 720
    .line 721
    sget-object v2, LNi/s;->c:LNi/s$c;

    .line 722
    .line 723
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    :cond_10
    invoke-virtual {v4, v3, v2}, LHi/o;->Y0(Ljava/util/List;LEi/r;)V

    .line 727
    .line 728
    .line 729
    const/4 v15, 0x1

    .line 730
    invoke-virtual {v4, v15}, LPi/b;->T0(Z)V

    .line 731
    .line 732
    .line 733
    invoke-interface {v11}, LEi/e;->m()Luj/H;

    .line 734
    .line 735
    .line 736
    move-result-object v1

    .line 737
    invoke-virtual {v4, v1}, LHi/D;->V0(Luj/H;)V

    .line 738
    .line 739
    .line 740
    iget-object v1, v10, LQi/i;->a:LQi/c;

    .line 741
    .line 742
    iget-object v1, v1, LQi/c;->g:LOi/j$a;

    .line 743
    .line 744
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 745
    .line 746
    .line 747
    move-object/from16 v22, v4

    .line 748
    .line 749
    :goto_e
    invoke-static/range {v22 .. v22}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 750
    .line 751
    .line 752
    move-result-object v1

    .line 753
    move-object v3, v1

    .line 754
    check-cast v3, Ljava/util/Collection;

    .line 755
    .line 756
    :cond_11
    iget-object v1, v12, LQi/c;->r:LVi/Y;

    .line 757
    .line 758
    invoke-virtual {v1, v0, v3}, LVi/Y;->c(LQi/i;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    return-object v0

    .line 767
    :pswitch_0
    const-string v1, "<this>"

    .line 768
    .line 769
    iget-object v2, v0, LQi/b;->b:LQi/i;

    .line 770
    .line 771
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 772
    .line 773
    .line 774
    const-string v1, "additionalAnnotations"

    .line 775
    .line 776
    iget-object v0, v0, LQi/b;->c:Ljava/lang/Object;

    .line 777
    .line 778
    check-cast v0, LFi/g;

    .line 779
    .line 780
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    iget-object v1, v2, LQi/i;->a:LQi/c;

    .line 784
    .line 785
    iget-object v2, v2, LQi/i;->c:Ljava/lang/Object;

    .line 786
    .line 787
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v2

    .line 791
    check-cast v2, LNi/x;

    .line 792
    .line 793
    iget-object v1, v1, LQi/c;->q:LNi/c;

    .line 794
    .line 795
    invoke-virtual {v1, v2, v0}, LNi/a;->b(LNi/x;LFi/g;)LNi/x;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    return-object v0

    .line 800
    nop

    .line 801
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
