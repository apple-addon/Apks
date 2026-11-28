.class public final Luj/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Luj/b0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Luj/b0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Luj/b0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Luj/b0;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object p0, Lyi/n0;->a:Ldj/b;

    .line 9
    .line 10
    check-cast v0, Lyi/H;

    .line 11
    .line 12
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Lyi/n0;->c(LEi/v;)Lyi/j;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    instance-of v1, p0, Lyi/j$e;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x1

    .line 24
    iget-object v4, v0, Lyi/H;->g:Lyi/E;

    .line 25
    .line 26
    if-eqz v1, :cond_b

    .line 27
    .line 28
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1}, LEi/k;->d()LEi/k;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string v6, "getContainingDeclaration(...)"

    .line 37
    .line 38
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v5}, Lgj/j;->d(LEi/k;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_1

    .line 46
    .line 47
    instance-of v5, v1, LEi/j;

    .line 48
    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    check-cast v1, LEi/j;

    .line 52
    .line 53
    invoke-interface {v1}, LEi/j;->a0()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    new-instance p0, Lyi/h0;

    .line 61
    .line 62
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, LEi/k;->d()LEi/k;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v0, " cannot have default arguments"

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-direct {p0, v0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v1}, LEi/a;->g()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    const-string v7, "getValueParameters(...)"

    .line 100
    .line 101
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast v5, Ljava/lang/Iterable;

    .line 105
    .line 106
    instance-of v8, v5, Ljava/util/Collection;

    .line 107
    .line 108
    if-eqz v8, :cond_2

    .line 109
    .line 110
    move-object v8, v5

    .line 111
    check-cast v8, Ljava/util/Collection;

    .line 112
    .line 113
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_2

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_2
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_4

    .line 129
    .line 130
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    check-cast v8, LEi/n0;

    .line 135
    .line 136
    invoke-interface {v8}, LEi/n0;->z0()Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-eqz v8, :cond_3

    .line 141
    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :cond_4
    :goto_1
    invoke-interface {v1}, LEi/k;->d()LEi/k;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v5}, Lgj/j;->f(LEi/k;)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_9

    .line 156
    .line 157
    invoke-virtual {v0}, Lyi/H;->n()Lzi/h;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    invoke-interface {v5}, Lzi/h;->a()Ljava/lang/reflect/Member;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v5}, Ljava/lang/reflect/Member;->getModifiers()I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    if-eqz v5, :cond_9

    .line 177
    .line 178
    invoke-static {v1}, Lkj/d;->l(LEi/b;)LFj/f;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    new-instance v5, LFj/f$a;

    .line 183
    .line 184
    invoke-direct {v5, v1}, LFj/f$a;-><init>(LFj/f;)V

    .line 185
    .line 186
    .line 187
    :cond_5
    :goto_2
    invoke-virtual {v5}, LFj/f$a;->hasNext()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_8

    .line 192
    .line 193
    invoke-virtual {v5}, LFj/f$a;->next()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    move-object v6, v1

    .line 198
    check-cast v6, LEi/b;

    .line 199
    .line 200
    invoke-interface {v6}, LEi/a;->g()Ljava/util/List;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    check-cast v6, Ljava/lang/Iterable;

    .line 208
    .line 209
    instance-of v8, v6, Ljava/util/Collection;

    .line 210
    .line 211
    if-eqz v8, :cond_6

    .line 212
    .line 213
    move-object v8, v6

    .line 214
    check-cast v8, Ljava/util/Collection;

    .line 215
    .line 216
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    if-eqz v8, :cond_6

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_6
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    :cond_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-eqz v8, :cond_5

    .line 232
    .line 233
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v8

    .line 237
    check-cast v8, LEi/n0;

    .line 238
    .line 239
    invoke-interface {v8}, LEi/n0;->z0()Z

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    if-eqz v8, :cond_7

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_8
    move-object v1, v2

    .line 247
    :goto_3
    instance-of v5, v1, LEi/v;

    .line 248
    .line 249
    if-eqz v5, :cond_9

    .line 250
    .line 251
    check-cast v1, LEi/v;

    .line 252
    .line 253
    goto :goto_5

    .line 254
    :cond_9
    :goto_4
    move-object v1, v2

    .line 255
    :goto_5
    if-eqz v1, :cond_a

    .line 256
    .line 257
    invoke-static {v1}, Lyi/n0;->c(LEi/v;)Lyi/j;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    check-cast p0, Lyi/j$e;

    .line 262
    .line 263
    iget-object p0, p0, Lyi/j$e;->a:Lcj/d$b;

    .line 264
    .line 265
    iget-object v1, p0, Lcj/d$b;->a:Ljava/lang/String;

    .line 266
    .line 267
    iget-object p0, p0, Lcj/d$b;->b:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v4, v1, p0, v3}, Lyi/E;->k(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    goto/16 :goto_8

    .line 274
    .line 275
    :cond_a
    check-cast p0, Lyi/j$e;

    .line 276
    .line 277
    iget-object p0, p0, Lyi/j$e;->a:Lcj/d$b;

    .line 278
    .line 279
    iget-object v1, p0, Lcj/d$b;->a:Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {v0}, Lyi/H;->n()Lzi/h;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-interface {v5}, Lzi/h;->a()Ljava/lang/reflect/Member;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    invoke-interface {v5}, Ljava/lang/reflect/Member;->getModifiers()I

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 297
    .line 298
    .line 299
    move-result v5

    .line 300
    xor-int/2addr v5, v3

    .line 301
    iget-object p0, p0, Lcj/d$b;->b:Ljava/lang/String;

    .line 302
    .line 303
    invoke-virtual {v4, v1, p0, v5}, Lyi/E;->k(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    goto/16 :goto_8

    .line 308
    .line 309
    :cond_b
    instance-of v1, p0, Lyi/j$d;

    .line 310
    .line 311
    const/16 v5, 0xa

    .line 312
    .line 313
    if-eqz v1, :cond_e

    .line 314
    .line 315
    invoke-virtual {v0}, Lyi/p;->t()Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_d

    .line 320
    .line 321
    invoke-interface {v4}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    invoke-virtual {v0}, Lyi/p;->getParameters()Ljava/util/List;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    check-cast v0, Ljava/lang/Iterable;

    .line 330
    .line 331
    new-instance v1, Ljava/util/ArrayList;

    .line 332
    .line 333
    invoke-static {v0, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 338
    .line 339
    .line 340
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    if-eqz v2, :cond_c

    .line 349
    .line 350
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    check-cast v2, Lvi/k;

    .line 355
    .line 356
    invoke-interface {v2}, Lvi/k;->getName()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    goto :goto_6

    .line 367
    :cond_c
    sget-object v0, Lzi/a$a;->CALL_BY_NAME:Lzi/a$a;

    .line 368
    .line 369
    sget-object v2, Lzi/a$b;->KOTLIN:Lzi/a$b;

    .line 370
    .line 371
    new-instance v3, Lzi/a;

    .line 372
    .line 373
    invoke-direct {v3, p0, v1, v0, v2}, Lzi/a;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;Lzi/a$a;Lzi/a$b;)V

    .line 374
    .line 375
    .line 376
    move-object v2, v3

    .line 377
    goto/16 :goto_b

    .line 378
    .line 379
    :cond_d
    check-cast p0, Lyi/j$d;

    .line 380
    .line 381
    iget-object p0, p0, Lyi/j$d;->a:Lcj/d$b;

    .line 382
    .line 383
    iget-object p0, p0, Lcj/d$b;->b:Ljava/lang/String;

    .line 384
    .line 385
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    const-string v1, "desc"

    .line 389
    .line 390
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    invoke-interface {v4}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    new-instance v5, Ljava/util/ArrayList;

    .line 398
    .line 399
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 400
    .line 401
    .line 402
    const/4 v6, 0x0

    .line 403
    invoke-virtual {v4, p0, v6}, Lyi/E;->v(Ljava/lang/String;Z)Lyi/E$b;

    .line 404
    .line 405
    .line 406
    move-result-object p0

    .line 407
    iget-object p0, p0, Lyi/E$b;->a:Ljava/util/ArrayList;

    .line 408
    .line 409
    invoke-static {v5, p0, v3}, Lyi/E;->j(Ljava/util/ArrayList;Ljava/util/ArrayList;Z)V

    .line 410
    .line 411
    .line 412
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 413
    .line 414
    invoke-static {v1, v5}, Lyi/E;->x(Ljava/lang/Class;Ljava/util/ArrayList;)Ljava/lang/reflect/Constructor;

    .line 415
    .line 416
    .line 417
    move-result-object p0

    .line 418
    goto :goto_8

    .line 419
    :cond_e
    instance-of v1, p0, Lyi/j$a;

    .line 420
    .line 421
    if-eqz v1, :cond_10

    .line 422
    .line 423
    check-cast p0, Lyi/j$a;

    .line 424
    .line 425
    invoke-interface {v4}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    move-result-object v7

    .line 429
    iget-object v11, p0, Lyi/j$a;->a:Ljava/util/List;

    .line 430
    .line 431
    move-object p0, v11

    .line 432
    check-cast p0, Ljava/lang/Iterable;

    .line 433
    .line 434
    new-instance v8, Ljava/util/ArrayList;

    .line 435
    .line 436
    invoke-static {p0, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 441
    .line 442
    .line 443
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 444
    .line 445
    .line 446
    move-result-object p0

    .line 447
    :goto_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 448
    .line 449
    .line 450
    move-result v0

    .line 451
    if-eqz v0, :cond_f

    .line 452
    .line 453
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    check-cast v0, Ljava/lang/reflect/Method;

    .line 458
    .line 459
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    goto :goto_7

    .line 467
    :cond_f
    sget-object v9, Lzi/a$a;->CALL_BY_NAME:Lzi/a$a;

    .line 468
    .line 469
    sget-object v10, Lzi/a$b;->JAVA:Lzi/a$b;

    .line 470
    .line 471
    new-instance v6, Lzi/a;

    .line 472
    .line 473
    invoke-direct/range {v6 .. v11}, Lzi/a;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;Lzi/a$a;Lzi/a$b;Ljava/util/List;)V

    .line 474
    .line 475
    .line 476
    move-object v2, v6

    .line 477
    goto :goto_b

    .line 478
    :cond_10
    move-object p0, v2

    .line 479
    :goto_8
    instance-of v1, p0, Ljava/lang/reflect/Constructor;

    .line 480
    .line 481
    if-eqz v1, :cond_11

    .line 482
    .line 483
    check-cast p0, Ljava/lang/reflect/Constructor;

    .line 484
    .line 485
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    invoke-virtual {v0, p0, v1, v3}, Lyi/H;->v(Ljava/lang/reflect/Constructor;LEi/v;Z)Lzi/i;

    .line 490
    .line 491
    .line 492
    move-result-object p0

    .line 493
    goto :goto_a

    .line 494
    :cond_11
    instance-of v1, p0, Ljava/lang/reflect/Method;

    .line 495
    .line 496
    if-eqz v1, :cond_14

    .line 497
    .line 498
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 499
    .line 500
    .line 501
    move-result-object v1

    .line 502
    invoke-interface {v1}, LFi/a;->getAnnotations()LFi/g;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    sget-object v4, Lyi/p0;->a:Ldj/c;

    .line 507
    .line 508
    invoke-interface {v1, v4}, LFi/g;->x(Ldj/c;)LFi/b;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    if-eqz v1, :cond_13

    .line 513
    .line 514
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    invoke-interface {v1}, LEi/k;->d()LEi/k;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    const-string v4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 523
    .line 524
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 525
    .line 526
    .line 527
    check-cast v1, LEi/e;

    .line 528
    .line 529
    invoke-interface {v1}, LEi/e;->Z()Z

    .line 530
    .line 531
    .line 532
    move-result v1

    .line 533
    if-nez v1, :cond_13

    .line 534
    .line 535
    check-cast p0, Ljava/lang/reflect/Method;

    .line 536
    .line 537
    invoke-virtual {v0}, Lyi/H;->u()Z

    .line 538
    .line 539
    .line 540
    move-result v1

    .line 541
    if-eqz v1, :cond_12

    .line 542
    .line 543
    new-instance v1, Lzi/i$g$b;

    .line 544
    .line 545
    invoke-direct {v1, p0}, Lzi/i$g$b;-><init>(Ljava/lang/reflect/Method;)V

    .line 546
    .line 547
    .line 548
    :goto_9
    move-object p0, v1

    .line 549
    goto :goto_a

    .line 550
    :cond_12
    new-instance v1, Lzi/i$g$f;

    .line 551
    .line 552
    invoke-direct {v1, p0}, Lzi/i$g$f;-><init>(Ljava/lang/reflect/Method;)V

    .line 553
    .line 554
    .line 555
    goto :goto_9

    .line 556
    :cond_13
    check-cast p0, Ljava/lang/reflect/Method;

    .line 557
    .line 558
    invoke-virtual {v0}, Lyi/H;->n()Lzi/h;

    .line 559
    .line 560
    .line 561
    move-result-object v1

    .line 562
    invoke-interface {v1}, Lzi/h;->c()Z

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    invoke-virtual {v0, p0, v1}, Lyi/H;->w(Ljava/lang/reflect/Method;Z)Lzi/i$g;

    .line 567
    .line 568
    .line 569
    move-result-object p0

    .line 570
    goto :goto_a

    .line 571
    :cond_14
    move-object p0, v2

    .line 572
    :goto_a
    if-eqz p0, :cond_15

    .line 573
    .line 574
    invoke-virtual {v0}, Lyi/H;->x()LEi/v;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    invoke-static {v0, p0, v3}, LFd/d;->d(LEi/v;Lzi/h;Z)Lzi/h;

    .line 579
    .line 580
    .line 581
    move-result-object v2

    .line 582
    :cond_15
    :goto_b
    return-object v2

    .line 583
    :pswitch_0
    sget-object p0, Lwj/k;->CANNOT_COMPUTE_ERASED_BOUND:Lwj/k;

    .line 584
    .line 585
    check-cast v0, Luj/c0;

    .line 586
    .line 587
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    filled-new-array {v0}, [Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    invoke-static {p0, v0}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 596
    .line 597
    .line 598
    move-result-object p0

    .line 599
    return-object p0

    .line 600
    nop

    .line 601
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
