.class public final LSi/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LQi/i;

.field public final b:LQi/k;

.field public final c:LSi/f;

.field public final d:Luj/c0;


# direct methods
.method public constructor <init>(LQi/i;LQi/k;)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LSi/d;->a:LQi/i;

    .line 15
    .line 16
    iput-object p2, p0, LSi/d;->b:LQi/k;

    .line 17
    .line 18
    new-instance p1, LSi/f;

    .line 19
    .line 20
    invoke-direct {p1}, LRe/e;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LSi/d;->c:LSi/f;

    .line 24
    .line 25
    new-instance p2, Luj/c0;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Luj/c0;-><init>(LSi/f;)V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, LSi/d;->d:Luj/c0;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(LUi/j;LSi/a;Luj/H;)Luj/H;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v6, v1, LSi/d;->a:LQi/i;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v2}, Luj/z;->U()Luj/W;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    move-object/from16 v7, p1

    .line 21
    .line 22
    :goto_0
    move-object v8, v5

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    :goto_1
    new-instance v5, LQi/f;

    .line 25
    .line 26
    move-object/from16 v7, p1

    .line 27
    .line 28
    invoke-direct {v5, v6, v7, v4}, LQi/f;-><init>(LQi/i;LUi/d;Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {v5}, LGj/p;->i(LFi/g;)Luj/W;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    goto :goto_0

    .line 36
    :goto_2
    invoke-interface {v7}, LUi/j;->a()LUi/i;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-eqz v5, :cond_28

    .line 41
    .line 42
    instance-of v10, v5, LUi/g;

    .line 43
    .line 44
    iget-object v11, v0, LSi/a;->b:Luj/l0;

    .line 45
    .line 46
    iget-object v12, v0, LSi/a;->c:LSi/b;

    .line 47
    .line 48
    iget-boolean v13, v0, LSi/a;->e:Z

    .line 49
    .line 50
    const-string v14, "getParameters(...)"

    .line 51
    .line 52
    if-eqz v10, :cond_d

    .line 53
    .line 54
    move-object v10, v5

    .line 55
    check-cast v10, LUi/g;

    .line 56
    .line 57
    invoke-interface {v10}, LUi/g;->c()Ldj/c;

    .line 58
    .line 59
    .line 60
    move-result-object v15

    .line 61
    if-eqz v15, :cond_c

    .line 62
    .line 63
    if-eqz v13, :cond_4

    .line 64
    .line 65
    sget-object v5, LSi/e;->a:Ldj/c;

    .line 66
    .line 67
    invoke-virtual {v15, v5}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_4

    .line 72
    .line 73
    iget-object v5, v6, LQi/i;->a:LQi/c;

    .line 74
    .line 75
    iget-object v5, v5, LQi/c;->p:LBi/r;

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    sget-object v15, LBi/r;->e:[Lvi/l;

    .line 81
    .line 82
    aget-object v15, v15, v4

    .line 83
    .line 84
    iget-object v4, v5, LBi/r;->c:LBi/r$a;

    .line 85
    .line 86
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    const-string v4, "property"

    .line 90
    .line 91
    invoke-static {v15, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v15}, Lvi/c;->getName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {v4}, LBj/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-static {v4}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    iget-object v15, v5, LBi/r;->b:Ljava/lang/Object;

    .line 107
    .line 108
    invoke-interface {v15}, Lai/k;->getValue()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v15

    .line 112
    check-cast v15, Lnj/l;

    .line 113
    .line 114
    const/16 v16, 0x0

    .line 115
    .line 116
    sget-object v9, LMi/c;->FROM_REFLECTION:LMi/c;

    .line 117
    .line 118
    invoke-interface {v15, v4, v9}, Lnj/o;->g(Ldj/f;LMi/a;)LEi/h;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    instance-of v15, v9, LEi/e;

    .line 123
    .line 124
    if-eqz v15, :cond_2

    .line 125
    .line 126
    check-cast v9, LEi/e;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_2
    move-object/from16 v9, v16

    .line 130
    .line 131
    :goto_3
    if-nez v9, :cond_3

    .line 132
    .line 133
    new-instance v9, Ldj/b;

    .line 134
    .line 135
    sget-object v15, LBi/s;->i:Ldj/c;

    .line 136
    .line 137
    invoke-direct {v9, v15, v4}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    iget-object v5, v5, LBi/r;->a:LEi/H;

    .line 149
    .line 150
    invoke-virtual {v5, v9, v4}, LEi/H;->a(Ldj/b;Ljava/util/List;)LEi/e;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    goto/16 :goto_6

    .line 155
    .line 156
    :cond_3
    move-object v4, v9

    .line 157
    goto/16 :goto_6

    .line 158
    .line 159
    :cond_4
    const/16 v16, 0x0

    .line 160
    .line 161
    iget-object v4, v6, LQi/i;->a:LQi/c;

    .line 162
    .line 163
    iget-object v4, v4, LQi/c;->o:LHi/N;

    .line 164
    .line 165
    iget-object v4, v4, LHi/N;->d:LBi/m;

    .line 166
    .line 167
    invoke-static {v15, v4}, LDi/d;->b(Ldj/c;LBi/m;)LEi/e;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    if-nez v4, :cond_5

    .line 172
    .line 173
    move-object/from16 v4, v16

    .line 174
    .line 175
    goto/16 :goto_6

    .line 176
    .line 177
    :cond_5
    sget-object v5, LDi/c;->a:Ljava/lang/String;

    .line 178
    .line 179
    invoke-static {v4}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    sget-object v9, LDi/c;->k:Ljava/util/HashMap;

    .line 184
    .line 185
    invoke-virtual {v9, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-eqz v5, :cond_9

    .line 190
    .line 191
    sget-object v5, LSi/b;->FLEXIBLE_LOWER_BOUND:LSi/b;

    .line 192
    .line 193
    if-eq v12, v5, :cond_8

    .line 194
    .line 195
    sget-object v5, Luj/l0;->SUPERTYPE:Luj/l0;

    .line 196
    .line 197
    if-eq v11, v5, :cond_8

    .line 198
    .line 199
    invoke-interface {v7}, LUi/j;->s()Ljava/util/ArrayList;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-static {v5}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    check-cast v5, LUi/w;

    .line 208
    .line 209
    instance-of v15, v5, LUi/A;

    .line 210
    .line 211
    if-eqz v15, :cond_6

    .line 212
    .line 213
    check-cast v5, LUi/A;

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_6
    move-object/from16 v5, v16

    .line 217
    .line 218
    :goto_4
    if-eqz v5, :cond_9

    .line 219
    .line 220
    invoke-interface {v5}, LUi/A;->m()LKi/G;

    .line 221
    .line 222
    .line 223
    move-result-object v15

    .line 224
    if-eqz v15, :cond_9

    .line 225
    .line 226
    invoke-interface {v5}, LUi/A;->E()Z

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-nez v5, :cond_9

    .line 231
    .line 232
    invoke-static {v4}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    sget-object v15, LDi/c;->a:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v9, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    check-cast v5, Ldj/c;

    .line 243
    .line 244
    if-eqz v5, :cond_7

    .line 245
    .line 246
    invoke-static {v4}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    invoke-virtual {v9, v5}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-interface {v5}, LEi/h;->i()Luj/Y;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-interface {v5}, Luj/Y;->getParameters()Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-static {v5, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v5}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    check-cast v5, LEi/g0;

    .line 270
    .line 271
    if-eqz v5, :cond_9

    .line 272
    .line 273
    invoke-interface {v5}, LEi/g0;->B()Luj/p0;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    if-eqz v5, :cond_9

    .line 278
    .line 279
    sget-object v9, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 280
    .line 281
    if-eq v5, v9, :cond_9

    .line 282
    .line 283
    goto :goto_5

    .line 284
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 285
    .line 286
    new-instance v1, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    const-string v2, "Given class "

    .line 289
    .line 290
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v2, " is not a read-only collection"

    .line 297
    .line 298
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    throw v0

    .line 309
    :cond_8
    :goto_5
    invoke-static {v4}, LDi/d;->a(LEi/e;)LEi/e;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    :cond_9
    :goto_6
    if-nez v4, :cond_a

    .line 314
    .line 315
    iget-object v4, v6, LQi/i;->a:LQi/c;

    .line 316
    .line 317
    iget-object v4, v4, LQi/c;->k:Lsa/d;

    .line 318
    .line 319
    invoke-virtual {v4, v10}, Lsa/d;->d(LUi/g;)LEi/e;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    :cond_a
    if-eqz v4, :cond_b

    .line 324
    .line 325
    invoke-interface {v4}, LEi/h;->i()Luj/Y;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    if-eqz v4, :cond_b

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_b
    invoke-virtual/range {p0 .. p1}, LSi/d;->b(LUi/j;)Luj/Y;

    .line 333
    .line 334
    .line 335
    throw v16

    .line 336
    :cond_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 337
    .line 338
    const-string v1, "Class type should have a FQ name: "

    .line 339
    .line 340
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    new-instance v1, Ljava/lang/AssertionError;

    .line 351
    .line 352
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    throw v1

    .line 356
    :cond_d
    const/16 v16, 0x0

    .line 357
    .line 358
    instance-of v4, v5, LUi/x;

    .line 359
    .line 360
    if-eqz v4, :cond_27

    .line 361
    .line 362
    iget-object v4, v1, LSi/d;->b:LQi/k;

    .line 363
    .line 364
    check-cast v5, LUi/x;

    .line 365
    .line 366
    invoke-interface {v4, v5}, LQi/k;->a(LUi/x;)LEi/g0;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    if-eqz v4, :cond_e

    .line 371
    .line 372
    invoke-interface {v4}, LEi/g0;->i()Luj/Y;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    goto :goto_7

    .line 377
    :cond_e
    move-object/from16 v4, v16

    .line 378
    .line 379
    :goto_7
    if-nez v4, :cond_f

    .line 380
    .line 381
    return-object v16

    .line 382
    :cond_f
    sget-object v5, LSi/b;->FLEXIBLE_LOWER_BOUND:LSi/b;

    .line 383
    .line 384
    if-ne v12, v5, :cond_11

    .line 385
    .line 386
    :cond_10
    const/4 v9, 0x0

    .line 387
    goto :goto_8

    .line 388
    :cond_11
    if-nez v13, :cond_10

    .line 389
    .line 390
    sget-object v5, Luj/l0;->SUPERTYPE:Luj/l0;

    .line 391
    .line 392
    if-eq v11, v5, :cond_10

    .line 393
    .line 394
    move v9, v3

    .line 395
    :goto_8
    if-eqz v2, :cond_12

    .line 396
    .line 397
    invoke-virtual {v2}, Luj/z;->n0()Luj/Y;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    goto :goto_9

    .line 402
    :cond_12
    move-object/from16 v5, v16

    .line 403
    .line 404
    :goto_9
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    if-eqz v5, :cond_13

    .line 409
    .line 410
    invoke-interface {v7}, LUi/j;->n()Z

    .line 411
    .line 412
    .line 413
    move-result v5

    .line 414
    if-nez v5, :cond_13

    .line 415
    .line 416
    if-eqz v9, :cond_13

    .line 417
    .line 418
    invoke-virtual {v2, v3}, Luj/H;->O0(Z)Luj/H;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    return-object v0

    .line 423
    :cond_13
    invoke-interface {v7}, LUi/j;->n()Z

    .line 424
    .line 425
    .line 426
    move-result v2

    .line 427
    if-nez v2, :cond_15

    .line 428
    .line 429
    invoke-interface {v7}, LUi/j;->s()Ljava/util/ArrayList;

    .line 430
    .line 431
    .line 432
    move-result-object v2

    .line 433
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    if-eqz v2, :cond_14

    .line 438
    .line 439
    invoke-interface {v4}, Luj/Y;->getParameters()Ljava/util/List;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    invoke-static {v2, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    check-cast v2, Ljava/util/Collection;

    .line 447
    .line 448
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    if-nez v2, :cond_14

    .line 453
    .line 454
    goto :goto_a

    .line 455
    :cond_14
    const/4 v2, 0x0

    .line 456
    goto :goto_b

    .line 457
    :cond_15
    :goto_a
    move v2, v3

    .line 458
    :goto_b
    invoke-interface {v4}, Luj/Y;->getParameters()Ljava/util/List;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    invoke-static {v5, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    const/16 v10, 0xa

    .line 466
    .line 467
    if-eqz v2, :cond_18

    .line 468
    .line 469
    check-cast v5, Ljava/lang/Iterable;

    .line 470
    .line 471
    new-instance v11, Ljava/util/ArrayList;

    .line 472
    .line 473
    invoke-static {v5, v10}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    invoke-direct {v11, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 478
    .line 479
    .line 480
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 481
    .line 482
    .line 483
    move-result-object v10

    .line 484
    :goto_c
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    if-eqz v2, :cond_17

    .line 489
    .line 490
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    check-cast v2, LEi/g0;

    .line 495
    .line 496
    iget-object v3, v0, LSi/a;->f:Ljava/util/Set;

    .line 497
    .line 498
    move-object/from16 v5, v16

    .line 499
    .line 500
    invoke-static {v2, v5, v3}, LD1/c;->p(LEi/g0;Luj/Y;Ljava/util/Set;)Z

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    if-eqz v3, :cond_16

    .line 505
    .line 506
    invoke-static {v2, v0}, Luj/m0;->k(LEi/g0;LSi/a;)Luj/e0;

    .line 507
    .line 508
    .line 509
    move-result-object v2

    .line 510
    move-object v7, v1

    .line 511
    move-object v14, v4

    .line 512
    goto :goto_d

    .line 513
    :cond_16
    new-instance v12, Luj/E;

    .line 514
    .line 515
    iget-object v3, v6, LQi/i;->a:LQi/c;

    .line 516
    .line 517
    iget-object v13, v3, LQi/c;->a:Ltj/c;

    .line 518
    .line 519
    new-instance v0, LSi/c;

    .line 520
    .line 521
    move-object/from16 v3, p2

    .line 522
    .line 523
    move-object v5, v7

    .line 524
    invoke-direct/range {v0 .. v5}, LSi/c;-><init>(LSi/d;LEi/g0;LSi/a;Luj/Y;LUi/j;)V

    .line 525
    .line 526
    .line 527
    move-object v7, v1

    .line 528
    move-object v15, v2

    .line 529
    move-object v14, v4

    .line 530
    invoke-direct {v12, v13, v0}, Luj/E;-><init>(Ltj/c;Loi/a;)V

    .line 531
    .line 532
    .line 533
    invoke-interface/range {p1 .. p1}, LUi/j;->n()Z

    .line 534
    .line 535
    .line 536
    move-result v2

    .line 537
    const/4 v1, 0x0

    .line 538
    const/16 v5, 0x3b

    .line 539
    .line 540
    const/4 v3, 0x0

    .line 541
    const/4 v4, 0x0

    .line 542
    move-object/from16 v0, p2

    .line 543
    .line 544
    invoke-static/range {v0 .. v5}, LSi/a;->a(LSi/a;LSi/b;ZLjava/util/Set;Luj/H;I)LSi/a;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    iget-object v0, v7, LSi/d;->d:Luj/c0;

    .line 549
    .line 550
    iget-object v2, v7, LSi/d;->c:LSi/f;

    .line 551
    .line 552
    invoke-virtual {v2, v15, v1, v0, v12}, LSi/f;->d(LEi/g0;LSi/a;Luj/c0;Luj/z;)Luj/d0;

    .line 553
    .line 554
    .line 555
    move-result-object v2

    .line 556
    :goto_d
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    move-object/from16 v0, p2

    .line 560
    .line 561
    move-object v1, v7

    .line 562
    move-object v4, v14

    .line 563
    const/16 v16, 0x0

    .line 564
    .line 565
    move-object/from16 v7, p1

    .line 566
    .line 567
    goto :goto_c

    .line 568
    :cond_17
    move-object v14, v4

    .line 569
    :goto_e
    const/4 v13, 0x0

    .line 570
    goto/16 :goto_1a

    .line 571
    .line 572
    :cond_18
    move-object v7, v1

    .line 573
    move-object v14, v4

    .line 574
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 575
    .line 576
    .line 577
    move-result v0

    .line 578
    invoke-interface/range {p1 .. p1}, LUi/j;->s()Ljava/util/ArrayList;

    .line 579
    .line 580
    .line 581
    move-result-object v1

    .line 582
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 583
    .line 584
    .line 585
    move-result v1

    .line 586
    if-eq v0, v1, :cond_1a

    .line 587
    .line 588
    check-cast v5, Ljava/lang/Iterable;

    .line 589
    .line 590
    new-instance v0, Ljava/util/ArrayList;

    .line 591
    .line 592
    invoke-static {v5, v10}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 593
    .line 594
    .line 595
    move-result v1

    .line 596
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 597
    .line 598
    .line 599
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 604
    .line 605
    .line 606
    move-result v2

    .line 607
    if-eqz v2, :cond_19

    .line 608
    .line 609
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v2

    .line 613
    check-cast v2, LEi/g0;

    .line 614
    .line 615
    new-instance v3, Luj/f0;

    .line 616
    .line 617
    sget-object v4, Lwj/k;->MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER:Lwj/k;

    .line 618
    .line 619
    invoke-interface {v2}, LEi/k;->getName()Ldj/f;

    .line 620
    .line 621
    .line 622
    move-result-object v2

    .line 623
    invoke-virtual {v2}, Ldj/f;->e()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    filled-new-array {v2}, [Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v2

    .line 631
    invoke-static {v4, v2}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    invoke-direct {v3, v2}, Luj/f0;-><init>(Luj/z;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 639
    .line 640
    .line 641
    goto :goto_f

    .line 642
    :cond_19
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 643
    .line 644
    .line 645
    move-result-object v11

    .line 646
    goto :goto_e

    .line 647
    :cond_1a
    invoke-interface/range {p1 .. p1}, LUi/j;->s()Ljava/util/ArrayList;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    invoke-static {v0}, Lbi/v;->T0(Ljava/lang/Iterable;)Lbi/B;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    new-instance v1, Ljava/util/ArrayList;

    .line 656
    .line 657
    invoke-static {v0, v10}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 658
    .line 659
    .line 660
    move-result v2

    .line 661
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v0}, Lbi/B;->iterator()Ljava/util/Iterator;

    .line 665
    .line 666
    .line 667
    move-result-object v0

    .line 668
    :goto_10
    move-object v2, v0

    .line 669
    check-cast v2, Lbi/C;

    .line 670
    .line 671
    iget-object v4, v2, Lbi/C;->a:Ljava/util/Iterator;

    .line 672
    .line 673
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 674
    .line 675
    .line 676
    move-result v4

    .line 677
    if-eqz v4, :cond_26

    .line 678
    .line 679
    invoke-virtual {v2}, Lbi/C;->next()Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    check-cast v2, Lbi/A;

    .line 684
    .line 685
    iget-object v4, v2, Lbi/A;->b:Ljava/lang/Object;

    .line 686
    .line 687
    check-cast v4, LUi/w;

    .line 688
    .line 689
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 690
    .line 691
    .line 692
    iget v2, v2, Lbi/A;->a:I

    .line 693
    .line 694
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v2

    .line 698
    check-cast v2, LEi/g0;

    .line 699
    .line 700
    sget-object v10, Luj/l0;->COMMON:Luj/l0;

    .line 701
    .line 702
    const/4 v11, 0x7

    .line 703
    const/4 v12, 0x0

    .line 704
    const/4 v13, 0x0

    .line 705
    invoke-static {v10, v12, v13, v11}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 706
    .line 707
    .line 708
    move-result-object v10

    .line 709
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 710
    .line 711
    .line 712
    instance-of v12, v4, LUi/A;

    .line 713
    .line 714
    if-eqz v12, :cond_25

    .line 715
    .line 716
    check-cast v4, LUi/A;

    .line 717
    .line 718
    invoke-interface {v4}, LUi/A;->m()LKi/G;

    .line 719
    .line 720
    .line 721
    move-result-object v12

    .line 722
    invoke-interface {v4}, LUi/A;->E()Z

    .line 723
    .line 724
    .line 725
    move-result v13

    .line 726
    if-eqz v13, :cond_1b

    .line 727
    .line 728
    sget-object v13, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 729
    .line 730
    goto :goto_11

    .line 731
    :cond_1b
    sget-object v13, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 732
    .line 733
    :goto_11
    if-eqz v12, :cond_24

    .line 734
    .line 735
    invoke-interface {v2}, LEi/g0;->B()Luj/p0;

    .line 736
    .line 737
    .line 738
    move-result-object v15

    .line 739
    move/from16 v17, v3

    .line 740
    .line 741
    sget-object v3, Luj/p0;->INVARIANT:Luj/p0;

    .line 742
    .line 743
    if-ne v15, v3, :cond_1c

    .line 744
    .line 745
    goto :goto_13

    .line 746
    :cond_1c
    invoke-interface {v2}, LEi/g0;->B()Luj/p0;

    .line 747
    .line 748
    .line 749
    move-result-object v3

    .line 750
    if-eq v13, v3, :cond_1d

    .line 751
    .line 752
    :goto_12
    move-object/from16 p2, v0

    .line 753
    .line 754
    const/4 v3, 0x0

    .line 755
    goto/16 :goto_18

    .line 756
    .line 757
    :cond_1d
    :goto_13
    const-string v3, "c"

    .line 758
    .line 759
    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    invoke-interface {v4}, LUi/A;->m()LKi/G;

    .line 763
    .line 764
    .line 765
    move-result-object v3

    .line 766
    if-eqz v3, :cond_23

    .line 767
    .line 768
    new-instance v3, LQi/f;

    .line 769
    .line 770
    const/4 v10, 0x0

    .line 771
    invoke-direct {v3, v6, v4, v10}, LQi/f;-><init>(LQi/i;LUi/d;Z)V

    .line 772
    .line 773
    .line 774
    invoke-virtual {v3}, LQi/f;->iterator()Ljava/util/Iterator;

    .line 775
    .line 776
    .line 777
    move-result-object v3

    .line 778
    :goto_14
    move-object v4, v3

    .line 779
    check-cast v4, LFj/e$a;

    .line 780
    .line 781
    invoke-virtual {v4}, LFj/e$a;->hasNext()Z

    .line 782
    .line 783
    .line 784
    move-result v10

    .line 785
    if-eqz v10, :cond_20

    .line 786
    .line 787
    invoke-virtual {v4}, LFj/e$a;->next()Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v4

    .line 791
    move-object v10, v4

    .line 792
    check-cast v10, LFi/b;

    .line 793
    .line 794
    sget-object v15, LNi/u;->b:[Ldj/c;

    .line 795
    .line 796
    array-length v11, v15

    .line 797
    move-object/from16 p2, v0

    .line 798
    .line 799
    const/4 v0, 0x0

    .line 800
    :goto_15
    if-ge v0, v11, :cond_1f

    .line 801
    .line 802
    move/from16 p3, v0

    .line 803
    .line 804
    aget-object v0, v15, p3

    .line 805
    .line 806
    move-object/from16 v18, v3

    .line 807
    .line 808
    invoke-interface {v10}, LFi/b;->c()Ldj/c;

    .line 809
    .line 810
    .line 811
    move-result-object v3

    .line 812
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-result v0

    .line 816
    if-eqz v0, :cond_1e

    .line 817
    .line 818
    goto :goto_16

    .line 819
    :cond_1e
    add-int/lit8 v0, p3, 0x1

    .line 820
    .line 821
    move-object/from16 v3, v18

    .line 822
    .line 823
    goto :goto_15

    .line 824
    :cond_1f
    move-object/from16 v0, p2

    .line 825
    .line 826
    const/4 v11, 0x7

    .line 827
    goto :goto_14

    .line 828
    :cond_20
    move-object/from16 p2, v0

    .line 829
    .line 830
    const/4 v4, 0x0

    .line 831
    :goto_16
    check-cast v4, LFi/b;

    .line 832
    .line 833
    sget-object v0, Luj/l0;->COMMON:Luj/l0;

    .line 834
    .line 835
    const/4 v3, 0x0

    .line 836
    const/4 v10, 0x0

    .line 837
    const/4 v11, 0x7

    .line 838
    invoke-static {v0, v3, v10, v11}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    invoke-virtual {v7, v12, v0}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    if-eqz v4, :cond_22

    .line 847
    .line 848
    invoke-virtual {v0}, Luj/z;->getAnnotations()LFi/g;

    .line 849
    .line 850
    .line 851
    move-result-object v10

    .line 852
    invoke-static {v10, v4}, Lbi/v;->t0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 853
    .line 854
    .line 855
    move-result-object v4

    .line 856
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 857
    .line 858
    .line 859
    move-result v10

    .line 860
    if-eqz v10, :cond_21

    .line 861
    .line 862
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 863
    .line 864
    goto :goto_17

    .line 865
    :cond_21
    new-instance v10, LFi/h;

    .line 866
    .line 867
    invoke-direct {v10, v4}, LFi/h;-><init>(Ljava/util/List;)V

    .line 868
    .line 869
    .line 870
    move-object v4, v10

    .line 871
    :goto_17
    invoke-static {v0, v4}, LD1/c;->u(Luj/z;LFi/g;)Luj/z;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    :cond_22
    invoke-static {v0, v13, v2}, LD1/c;->h(Luj/z;Luj/p0;LEi/g0;)Luj/f0;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    goto :goto_19

    .line 880
    :cond_23
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 881
    .line 882
    const-string v1, "Nullability annotations on unbounded wildcards aren\'t supported"

    .line 883
    .line 884
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 885
    .line 886
    .line 887
    throw v0

    .line 888
    :cond_24
    move/from16 v17, v3

    .line 889
    .line 890
    goto/16 :goto_12

    .line 891
    .line 892
    :goto_18
    invoke-static {v2, v10}, Luj/m0;->k(LEi/g0;LSi/a;)Luj/e0;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    goto :goto_19

    .line 897
    :cond_25
    move-object/from16 p2, v0

    .line 898
    .line 899
    move/from16 v17, v3

    .line 900
    .line 901
    const/4 v3, 0x0

    .line 902
    new-instance v0, Luj/f0;

    .line 903
    .line 904
    sget-object v2, Luj/p0;->INVARIANT:Luj/p0;

    .line 905
    .line 906
    invoke-virtual {v7, v4, v10}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 907
    .line 908
    .line 909
    move-result-object v4

    .line 910
    invoke-direct {v0, v4, v2}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 911
    .line 912
    .line 913
    :goto_19
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 914
    .line 915
    .line 916
    move-object/from16 v0, p2

    .line 917
    .line 918
    move/from16 v3, v17

    .line 919
    .line 920
    goto/16 :goto_10

    .line 921
    .line 922
    :cond_26
    invoke-static {v1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 923
    .line 924
    .line 925
    move-result-object v11

    .line 926
    goto/16 :goto_e

    .line 927
    .line 928
    :goto_1a
    invoke-static {v8, v14, v11, v9, v13}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 929
    .line 930
    .line 931
    move-result-object v0

    .line 932
    return-object v0

    .line 933
    :cond_27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 934
    .line 935
    new-instance v1, Ljava/lang/StringBuilder;

    .line 936
    .line 937
    const-string v2, "Unknown classifier kind: "

    .line 938
    .line 939
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 943
    .line 944
    .line 945
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 946
    .line 947
    .line 948
    move-result-object v1

    .line 949
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 950
    .line 951
    .line 952
    throw v0

    .line 953
    :cond_28
    move-object v7, v1

    .line 954
    const/4 v13, 0x0

    .line 955
    invoke-virtual/range {p0 .. p1}, LSi/d;->b(LUi/j;)Luj/Y;

    .line 956
    .line 957
    .line 958
    throw v13
.end method

.method public final b(LUi/j;)Luj/Y;
    .locals 0

    .line 1
    new-instance p0, Ldj/c;

    .line 2
    .line 3
    invoke-interface {p1}, LUi/j;->A()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    throw p0
.end method

.method public final c(LUi/f;LSi/a;Z)Luj/o0;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "arrayType"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, LUi/f;->u()LKi/G;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    instance-of v2, v1, LUi/u;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    move-object v2, v1

    .line 17
    check-cast v2, LUi/u;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v2, v3

    .line 21
    :goto_0
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v2}, LUi/u;->getType()LBi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object v2, v3

    .line 29
    :goto_1
    new-instance v4, LQi/f;

    .line 30
    .line 31
    iget-object v5, p0, LSi/d;->a:LQi/i;

    .line 32
    .line 33
    invoke-direct {v4, v5, p1, v0}, LQi/f;-><init>(LQi/i;LUi/d;Z)V

    .line 34
    .line 35
    .line 36
    iget-object p1, v5, LQi/i;->a:LQi/c;

    .line 37
    .line 38
    iget-boolean p2, p2, LSi/a;->e:Z

    .line 39
    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    iget-object p0, p1, LQi/c;->o:LHi/N;

    .line 43
    .line 44
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 45
    .line 46
    invoke-virtual {p0, v2}, LBi/m;->r(LBi/p;)Luj/H;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance p1, LFi/n;

    .line 51
    .line 52
    invoke-virtual {p0}, Luj/z;->getAnnotations()LFi/g;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    const/4 v1, 0x2

    .line 57
    new-array v1, v1, [LFi/g;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    aput-object p3, v1, v2

    .line 61
    .line 62
    aput-object v4, v1, v0

    .line 63
    .line 64
    invoke-direct {p1, v1}, LFi/n;-><init>([LFi/g;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p0, p1}, LD1/c;->u(Luj/z;LFi/g;)Luj/z;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 72
    .line 73
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast p0, Luj/H;

    .line 77
    .line 78
    if-eqz p2, :cond_2

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_2
    invoke-virtual {p0, v0}, Luj/H;->O0(Z)Luj/H;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {p0, p1}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :cond_3
    sget-object v2, Luj/l0;->COMMON:Luj/l0;

    .line 91
    .line 92
    const/4 v5, 0x6

    .line 93
    invoke-static {v2, p2, v3, v5}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {p0, v1, v2}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-eqz p2, :cond_5

    .line 102
    .line 103
    if-eqz p3, :cond_4

    .line 104
    .line 105
    sget-object p2, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    sget-object p2, Luj/p0;->INVARIANT:Luj/p0;

    .line 109
    .line 110
    :goto_2
    iget-object p1, p1, LQi/c;->o:LHi/N;

    .line 111
    .line 112
    iget-object p1, p1, LHi/N;->d:LBi/m;

    .line 113
    .line 114
    invoke-virtual {p1, p2, p0, v4}, LBi/m;->h(Luj/p0;Luj/z;LFi/g;)Luj/H;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :cond_5
    iget-object p2, p1, LQi/c;->o:LHi/N;

    .line 120
    .line 121
    iget-object p2, p2, LHi/N;->d:LBi/m;

    .line 122
    .line 123
    sget-object p3, Luj/p0;->INVARIANT:Luj/p0;

    .line 124
    .line 125
    invoke-virtual {p2, p3, p0, v4}, LBi/m;->h(Luj/p0;Luj/z;LFi/g;)Luj/H;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    iget-object p1, p1, LQi/c;->o:LHi/N;

    .line 130
    .line 131
    iget-object p1, p1, LHi/N;->d:LBi/m;

    .line 132
    .line 133
    sget-object p3, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 134
    .line 135
    invoke-virtual {p1, p3, p0, v4}, LBi/m;->h(Luj/p0;Luj/z;LFi/g;)Luj/H;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0, v0}, Luj/H;->O0(Z)Luj/H;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-static {p2, p0}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    return-object p0
.end method

.method public final d(LUi/w;LSi/a;)Luj/z;
    .locals 3

    .line 1
    instance-of v0, p1, LUi/u;

    .line 2
    .line 3
    iget-object v1, p0, LSi/d;->a:LQi/i;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    check-cast p1, LUi/u;

    .line 8
    .line 9
    invoke-interface {p1}, LUi/u;->getType()LBi/p;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p1, v1, LQi/i;->a:LQi/c;

    .line 16
    .line 17
    iget-object p1, p1, LQi/c;->o:LHi/N;

    .line 18
    .line 19
    iget-object p1, p1, LHi/N;->d:LBi/m;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, LBi/m;->t(LBi/p;)Luj/H;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    iget-object p0, v1, LQi/i;->a:LQi/c;

    .line 27
    .line 28
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 29
    .line 30
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 31
    .line 32
    invoke-virtual {p0}, LBi/m;->x()Luj/H;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_1
    instance-of v0, p1, LUi/j;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    if-eqz v0, :cond_8

    .line 41
    .line 42
    check-cast p1, LUi/j;

    .line 43
    .line 44
    iget-boolean v0, p2, LSi/a;->e:Z

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    sget-object v0, Luj/l0;->SUPERTYPE:Luj/l0;

    .line 49
    .line 50
    iget-object v1, p2, LSi/a;->b:Luj/l0;

    .line 51
    .line 52
    if-eq v1, v0, :cond_2

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    :cond_2
    invoke-interface {p1}, LUi/j;->n()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v1, 0x0

    .line 60
    if-nez v0, :cond_4

    .line 61
    .line 62
    if-nez v2, :cond_4

    .line 63
    .line 64
    invoke-virtual {p0, p1, p2, v1}, LSi/d;->a(LUi/j;LSi/a;Luj/H;)Luj/H;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_3
    sget-object p0, Lwj/k;->UNRESOLVED_JAVA_CLASS:Lwj/k;

    .line 72
    .line 73
    invoke-interface {p1}, LUi/j;->z()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    filled-new-array {p1}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p0, p1}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_4
    sget-object v2, LSi/b;->FLEXIBLE_LOWER_BOUND:LSi/b;

    .line 87
    .line 88
    invoke-virtual {p2, v2}, LSi/a;->c(LSi/b;)LSi/a;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {p0, p1, v2, v1}, LSi/d;->a(LUi/j;LSi/a;Luj/H;)Luj/H;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-nez v1, :cond_5

    .line 97
    .line 98
    sget-object p0, Lwj/k;->UNRESOLVED_JAVA_CLASS:Lwj/k;

    .line 99
    .line 100
    invoke-interface {p1}, LUi/j;->z()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    filled-new-array {p1}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p0, p1}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :cond_5
    sget-object v2, LSi/b;->FLEXIBLE_UPPER_BOUND:LSi/b;

    .line 114
    .line 115
    invoke-virtual {p2, v2}, LSi/a;->c(LSi/b;)LSi/a;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    invoke-virtual {p0, p1, p2, v1}, LSi/d;->a(LUi/j;LSi/a;Luj/H;)Luj/H;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-nez p0, :cond_6

    .line 124
    .line 125
    sget-object p0, Lwj/k;->UNRESOLVED_JAVA_CLASS:Lwj/k;

    .line 126
    .line 127
    invoke-interface {p1}, LUi/j;->z()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    filled-new-array {p1}, [Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-static {p0, p1}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_6
    if-eqz v0, :cond_7

    .line 141
    .line 142
    new-instance p1, LSi/i;

    .line 143
    .line 144
    invoke-direct {p1, v1, p0}, LSi/i;-><init>(Luj/H;Luj/H;)V

    .line 145
    .line 146
    .line 147
    return-object p1

    .line 148
    :cond_7
    invoke-static {v1, p0}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    return-object p0

    .line 153
    :cond_8
    instance-of v0, p1, LUi/f;

    .line 154
    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    check-cast p1, LUi/f;

    .line 158
    .line 159
    invoke-virtual {p0, p1, p2, v2}, LSi/d;->c(LUi/f;LSi/a;Z)Luj/o0;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    :cond_9
    instance-of v0, p1, LUi/A;

    .line 165
    .line 166
    if-eqz v0, :cond_b

    .line 167
    .line 168
    check-cast p1, LUi/A;

    .line 169
    .line 170
    invoke-interface {p1}, LUi/A;->m()LKi/G;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    if-eqz p1, :cond_a

    .line 175
    .line 176
    invoke-virtual {p0, p1, p2}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    return-object p0

    .line 181
    :cond_a
    iget-object p0, v1, LQi/i;->a:LQi/c;

    .line 182
    .line 183
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 184
    .line 185
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 186
    .line 187
    invoke-virtual {p0}, LBi/m;->n()Luj/H;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    return-object p0

    .line 192
    :cond_b
    if-nez p1, :cond_c

    .line 193
    .line 194
    iget-object p0, v1, LQi/i;->a:LQi/c;

    .line 195
    .line 196
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 197
    .line 198
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 199
    .line 200
    invoke-virtual {p0}, LBi/m;->n()Luj/H;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    return-object p0

    .line 205
    :cond_c
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 206
    .line 207
    new-instance p2, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    const-string v0, "Unsupported type: "

    .line 210
    .line 211
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw p0
.end method
