.class public final Lzj/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lzj/c$a;
    }
.end annotation


# direct methods
.method public static final a(Luj/z;)Lzj/a;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Luj/z;",
            ")",
            "Lzj/a<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LL0/a;->n(Luj/z;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, LL0/a;->r(Luj/z;)Luj/H;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lzj/c;->a(Luj/z;)Lzj/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p0}, LL0/a;->x(Luj/z;)Luj/H;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lzj/c;->a(Luj/z;)Lzj/a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lzj/a;

    .line 29
    .line 30
    iget-object v3, v0, Lzj/a;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v3, Luj/z;

    .line 33
    .line 34
    invoke-static {v3}, LL0/a;->r(Luj/z;)Luj/H;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v4, v1, Lzj/a;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v4, Luj/z;

    .line 41
    .line 42
    invoke-static {v4}, LL0/a;->x(Luj/z;)Luj/H;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {v3, v4}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v3, p0}, LP0/o;->m(Luj/o0;Luj/z;)Luj/o0;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v0, v0, Lzj/a;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Luj/z;

    .line 57
    .line 58
    invoke-static {v0}, LL0/a;->r(Luj/z;)Luj/H;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v1, v1, Lzj/a;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, Luj/z;

    .line 65
    .line 66
    invoke-static {v1}, LL0/a;->x(Luj/z;)Luj/H;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v0, v1}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0, p0}, LP0/o;->m(Luj/o0;Luj/z;)Luj/o0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-direct {v2, v3, p0}, Lzj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-object v2

    .line 82
    :cond_0
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    instance-of v1, v1, Lhj/b;

    .line 91
    .line 92
    const/4 v2, 0x3

    .line 93
    const/4 v3, 0x2

    .line 94
    const-string v4, "getType(...)"

    .line 95
    .line 96
    if-eqz v1, :cond_3

    .line 97
    .line 98
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor"

    .line 99
    .line 100
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    check-cast v0, Lhj/b;

    .line 104
    .line 105
    invoke-interface {v0}, Lhj/b;->c()Luj/d0;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v0}, Luj/d0;->getType()Luj/z;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    invoke-static {v1, v4}, Luj/m0;->h(Luj/z;Z)Luj/z;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    const-string v4, "makeNullableIfNeeded(...)"

    .line 125
    .line 126
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v0}, Luj/d0;->c()Luj/p0;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    sget-object v6, Lzj/c$a;->a:[I

    .line 134
    .line 135
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    aget v5, v6, v5

    .line 140
    .line 141
    if-eq v5, v3, :cond_2

    .line 142
    .line 143
    if-ne v5, v2, :cond_1

    .line 144
    .line 145
    new-instance v0, Lzj/a;

    .line 146
    .line 147
    invoke-static {p0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v2}, LBi/m;->o()Luj/H;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    invoke-static {v2, p0}, Luj/m0;->h(Luj/z;Z)Luj/z;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-direct {v0, p0, v1}, Lzj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    return-object v0

    .line 170
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 171
    .line 172
    new-instance v1, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    const-string v2, "Only nontrivial projections should have been captured, not: "

    .line 175
    .line 176
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    throw p0

    .line 190
    :cond_2
    new-instance v0, Lzj/a;

    .line 191
    .line 192
    invoke-static {p0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p0}, LBi/m;->p()Luj/H;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-direct {v0, v1, p0}, Lzj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    return-object v0

    .line 204
    :cond_3
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_12

    .line 213
    .line 214
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-interface {v0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-eq v1, v5, :cond_4

    .line 231
    .line 232
    goto/16 :goto_5

    .line 233
    .line 234
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    .line 235
    .line 236
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 237
    .line 238
    .line 239
    new-instance v5, Ljava/util/ArrayList;

    .line 240
    .line 241
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    check-cast v6, Ljava/lang/Iterable;

    .line 249
    .line 250
    invoke-interface {v0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    const-string v7, "getParameters(...)"

    .line 255
    .line 256
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    check-cast v0, Ljava/lang/Iterable;

    .line 260
    .line 261
    invoke-static {v6, v0}, Lbi/v;->U0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 270
    .line 271
    .line 272
    move-result v6

    .line 273
    const/4 v7, 0x1

    .line 274
    if-eqz v6, :cond_d

    .line 275
    .line 276
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    check-cast v6, Lkotlin/Pair;

    .line 281
    .line 282
    invoke-virtual {v6}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v8

    .line 286
    check-cast v8, Luj/d0;

    .line 287
    .line 288
    invoke-virtual {v6}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    check-cast v6, LEi/g0;

    .line 293
    .line 294
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v6}, LEi/g0;->B()Luj/p0;

    .line 298
    .line 299
    .line 300
    move-result-object v9

    .line 301
    const/4 v10, 0x0

    .line 302
    if-eqz v9, :cond_c

    .line 303
    .line 304
    if-eqz v8, :cond_b

    .line 305
    .line 306
    sget-object v11, Luj/k0;->b:Luj/k0;

    .line 307
    .line 308
    invoke-interface {v8}, Luj/d0;->b()Z

    .line 309
    .line 310
    .line 311
    move-result v11

    .line 312
    if-eqz v11, :cond_6

    .line 313
    .line 314
    sget-object v9, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 315
    .line 316
    if-eqz v9, :cond_5

    .line 317
    .line 318
    goto :goto_1

    .line 319
    :cond_5
    const/16 p0, 0x25

    .line 320
    .line 321
    invoke-static {p0}, Luj/k0;->a(I)V

    .line 322
    .line 323
    .line 324
    throw v10

    .line 325
    :cond_6
    invoke-interface {v8}, Luj/d0;->c()Luj/p0;

    .line 326
    .line 327
    .line 328
    move-result-object v10

    .line 329
    invoke-static {v9, v10}, Luj/k0;->b(Luj/p0;Luj/p0;)Luj/p0;

    .line 330
    .line 331
    .line 332
    move-result-object v9

    .line 333
    :goto_1
    sget-object v10, Lzj/c$a;->a:[I

    .line 334
    .line 335
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    aget v9, v10, v9

    .line 340
    .line 341
    if-eq v9, v7, :cond_9

    .line 342
    .line 343
    if-eq v9, v3, :cond_8

    .line 344
    .line 345
    if-ne v9, v2, :cond_7

    .line 346
    .line 347
    new-instance v7, Lzj/e;

    .line 348
    .line 349
    invoke-static {v6}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    invoke-virtual {v9}, LBi/m;->o()Luj/H;

    .line 354
    .line 355
    .line 356
    move-result-object v9

    .line 357
    invoke-interface {v8}, Luj/d0;->getType()Luj/z;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-direct {v7, v6, v9, v10}, Lzj/e;-><init>(LEi/g0;Luj/z;Luj/z;)V

    .line 365
    .line 366
    .line 367
    goto :goto_2

    .line 368
    :cond_7
    new-instance p0, Lai/n;

    .line 369
    .line 370
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 371
    .line 372
    .line 373
    throw p0

    .line 374
    :cond_8
    new-instance v7, Lzj/e;

    .line 375
    .line 376
    invoke-interface {v8}, Luj/d0;->getType()Luj/z;

    .line 377
    .line 378
    .line 379
    move-result-object v9

    .line 380
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    invoke-static {v6}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 384
    .line 385
    .line 386
    move-result-object v10

    .line 387
    invoke-virtual {v10}, LBi/m;->p()Luj/H;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    const-string v11, "getNullableAnyType(...)"

    .line 392
    .line 393
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    invoke-direct {v7, v6, v9, v10}, Lzj/e;-><init>(LEi/g0;Luj/z;Luj/z;)V

    .line 397
    .line 398
    .line 399
    goto :goto_2

    .line 400
    :cond_9
    new-instance v7, Lzj/e;

    .line 401
    .line 402
    invoke-interface {v8}, Luj/d0;->getType()Luj/z;

    .line 403
    .line 404
    .line 405
    move-result-object v9

    .line 406
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    invoke-interface {v8}, Luj/d0;->getType()Luj/z;

    .line 410
    .line 411
    .line 412
    move-result-object v10

    .line 413
    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    invoke-direct {v7, v6, v9, v10}, Lzj/e;-><init>(LEi/g0;Luj/z;Luj/z;)V

    .line 417
    .line 418
    .line 419
    :goto_2
    invoke-interface {v8}, Luj/d0;->b()Z

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    if-eqz v6, :cond_a

    .line 424
    .line 425
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    goto/16 :goto_0

    .line 432
    .line 433
    :cond_a
    iget-object v6, v7, Lzj/e;->b:Luj/z;

    .line 434
    .line 435
    invoke-static {v6}, Lzj/c;->a(Luj/z;)Lzj/a;

    .line 436
    .line 437
    .line 438
    move-result-object v6

    .line 439
    iget-object v8, v6, Lzj/a;->a:Ljava/lang/Object;

    .line 440
    .line 441
    check-cast v8, Luj/z;

    .line 442
    .line 443
    iget-object v6, v6, Lzj/a;->b:Ljava/lang/Object;

    .line 444
    .line 445
    check-cast v6, Luj/z;

    .line 446
    .line 447
    iget-object v9, v7, Lzj/e;->c:Luj/z;

    .line 448
    .line 449
    invoke-static {v9}, Lzj/c;->a(Luj/z;)Lzj/a;

    .line 450
    .line 451
    .line 452
    move-result-object v9

    .line 453
    iget-object v10, v9, Lzj/a;->a:Ljava/lang/Object;

    .line 454
    .line 455
    check-cast v10, Luj/z;

    .line 456
    .line 457
    iget-object v9, v9, Lzj/a;->b:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v9, Luj/z;

    .line 460
    .line 461
    new-instance v11, Lzj/e;

    .line 462
    .line 463
    iget-object v7, v7, Lzj/e;->a:LEi/g0;

    .line 464
    .line 465
    invoke-direct {v11, v7, v6, v10}, Lzj/e;-><init>(LEi/g0;Luj/z;Luj/z;)V

    .line 466
    .line 467
    .line 468
    new-instance v6, Lzj/e;

    .line 469
    .line 470
    invoke-direct {v6, v7, v8, v9}, Lzj/e;-><init>(LEi/g0;Luj/z;Luj/z;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    goto/16 :goto_0

    .line 480
    .line 481
    :cond_b
    const/16 p0, 0x24

    .line 482
    .line 483
    invoke-static {p0}, Luj/k0;->a(I)V

    .line 484
    .line 485
    .line 486
    throw v10

    .line 487
    :cond_c
    const/16 p0, 0x23

    .line 488
    .line 489
    invoke-static {p0}, Luj/k0;->a(I)V

    .line 490
    .line 491
    .line 492
    throw v10

    .line 493
    :cond_d
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    const/4 v2, 0x0

    .line 498
    if-eqz v0, :cond_f

    .line 499
    .line 500
    :cond_e
    move v7, v2

    .line 501
    goto :goto_3

    .line 502
    :cond_f
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    :cond_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 507
    .line 508
    .line 509
    move-result v3

    .line 510
    if-eqz v3, :cond_e

    .line 511
    .line 512
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    check-cast v3, Lzj/e;

    .line 517
    .line 518
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 519
    .line 520
    .line 521
    sget-object v4, Lvj/d;->a:Lvj/o;

    .line 522
    .line 523
    iget-object v6, v3, Lzj/e;->c:Luj/z;

    .line 524
    .line 525
    iget-object v3, v3, Lzj/e;->b:Luj/z;

    .line 526
    .line 527
    invoke-virtual {v4, v3, v6}, Lvj/o;->d(Luj/z;Luj/z;)Z

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-nez v3, :cond_10

    .line 532
    .line 533
    :goto_3
    new-instance v0, Lzj/a;

    .line 534
    .line 535
    if-eqz v7, :cond_11

    .line 536
    .line 537
    invoke-static {p0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    invoke-virtual {v1}, LBi/m;->o()Luj/H;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    goto :goto_4

    .line 546
    :cond_11
    invoke-static {p0, v1}, Lzj/c;->b(Luj/z;Ljava/util/ArrayList;)Luj/z;

    .line 547
    .line 548
    .line 549
    move-result-object v1

    .line 550
    :goto_4
    invoke-static {p0, v5}, Lzj/c;->b(Luj/z;Ljava/util/ArrayList;)Luj/z;

    .line 551
    .line 552
    .line 553
    move-result-object p0

    .line 554
    invoke-direct {v0, v1, p0}, Lzj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    return-object v0

    .line 558
    :cond_12
    :goto_5
    new-instance v0, Lzj/a;

    .line 559
    .line 560
    invoke-direct {v0, p0, p0}, Lzj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 561
    .line 562
    .line 563
    return-object v0
.end method

.method public static final b(Luj/z;Ljava/util/ArrayList;)Luj/z;
    .locals 7

    .line 1
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/16 v1, 0xa

    .line 14
    .line 15
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz v1, :cond_8

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lzj/e;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    sget-object v3, Lvj/d;->a:Lvj/o;

    .line 43
    .line 44
    iget-object v4, v1, Lzj/e;->b:Luj/z;

    .line 45
    .line 46
    iget-object v5, v1, Lzj/e;->c:Luj/z;

    .line 47
    .line 48
    invoke-virtual {v3, v4, v5}, Lvj/o;->d(Luj/z;Luj/z;)Z

    .line 49
    .line 50
    .line 51
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_7

    .line 56
    .line 57
    iget-object v1, v1, Lzj/e;->a:LEi/g0;

    .line 58
    .line 59
    invoke-interface {v1}, LEi/g0;->B()Luj/p0;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    sget-object v6, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 64
    .line 65
    if-ne v3, v6, :cond_0

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    invoke-static {v4}, LBi/m;->F(Luj/z;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_2

    .line 73
    .line 74
    invoke-interface {v1}, LEi/g0;->B()Luj/p0;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    if-eq v3, v6, :cond_2

    .line 79
    .line 80
    new-instance v2, Luj/f0;

    .line 81
    .line 82
    sget-object v3, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 83
    .line 84
    invoke-interface {v1}, LEi/g0;->B()Luj/p0;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-ne v3, v1, :cond_1

    .line 89
    .line 90
    sget-object v3, Luj/p0;->INVARIANT:Luj/p0;

    .line 91
    .line 92
    :cond_1
    invoke-direct {v2, v5, v3}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_2
    if-eqz v5, :cond_6

    .line 97
    .line 98
    invoke-static {v5}, LBi/m;->y(Luj/z;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_4

    .line 103
    .line 104
    invoke-virtual {v5}, Luj/z;->I0()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    new-instance v2, Luj/f0;

    .line 111
    .line 112
    invoke-interface {v1}, LEi/g0;->B()Luj/p0;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-ne v6, v1, :cond_3

    .line 117
    .line 118
    sget-object v6, Luj/p0;->INVARIANT:Luj/p0;

    .line 119
    .line 120
    :cond_3
    invoke-direct {v2, v4, v6}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    new-instance v2, Luj/f0;

    .line 125
    .line 126
    sget-object v3, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 127
    .line 128
    invoke-interface {v1}, LEi/g0;->B()Luj/p0;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-ne v3, v1, :cond_5

    .line 133
    .line 134
    sget-object v3, Luj/p0;->INVARIANT:Luj/p0;

    .line 135
    .line 136
    :cond_5
    invoke-direct {v2, v5, v3}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_6
    const/16 p0, 0x8c

    .line 141
    .line 142
    invoke-static {p0}, LBi/m;->a(I)V

    .line 143
    .line 144
    .line 145
    throw v2

    .line 146
    :cond_7
    :goto_1
    new-instance v2, Luj/f0;

    .line 147
    .line 148
    invoke-direct {v2, v4}, Luj/f0;-><init>(Luj/z;)V

    .line 149
    .line 150
    .line 151
    :goto_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :cond_8
    const/4 p1, 0x6

    .line 157
    invoke-static {p0, v0, v2, p1}, Luj/i0;->c(Luj/z;Ljava/util/List;LFi/g;I)Luj/z;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    return-object p0
.end method
