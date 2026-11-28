.class public final Lsj/e;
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
    iput p2, p0, Lsj/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lsj/e;->b:Ljava/lang/Object;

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
    .locals 14

    .line 1
    iget v0, p0, Lsj/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lsj/e;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/a0$c;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, LEi/U;->e()LEi/W;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object v0, LFi/g$a;->a:LFi/g$a$a;

    .line 33
    .line 34
    invoke-static {p0, v0}, Lgj/g;->d(LEi/U;LFi/g;)LHi/V;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_0
    return-object v0

    .line 39
    :pswitch_0
    iget-object p0, p0, Lsj/e;->b:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v2, p0

    .line 42
    check-cast v2, Lsj/j;

    .line 43
    .line 44
    invoke-virtual {v2}, Lsj/j;->isInline()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    const/4 v7, 0x0

    .line 49
    if-nez p0, :cond_1

    .line 50
    .line 51
    invoke-virtual {v2}, Lsj/j;->q()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_1

    .line 56
    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_1
    iget-object p0, v2, Lsj/j;->x:Lqj/n;

    .line 60
    .line 61
    iget-object v8, p0, Lqj/n;->b:Laj/c;

    .line 62
    .line 63
    const/4 v9, 0x1

    .line 64
    new-instance v0, Lsj/m;

    .line 65
    .line 66
    const-string v5, "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 67
    .line 68
    const/4 v6, 0x0

    .line 69
    const/4 v1, 0x1

    .line 70
    const-class v3, Lsj/j;

    .line 71
    .line 72
    const-string v4, "getValueClassPropertyType"

    .line 73
    .line 74
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    const-string v1, "<this>"

    .line 78
    .line 79
    iget-object v3, v2, Lsj/j;->e:LYi/b;

    .line 80
    .line 81
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v1, "nameResolver"

    .line 85
    .line 86
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lqj/n;->d:Laj/g;

    .line 90
    .line 91
    iget-object v4, v3, LYi/b;->b0:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    const-string v5, "p0"

    .line 98
    .line 99
    iget-object p0, p0, Lqj/n;->h:Lqj/N;

    .line 100
    .line 101
    if-lez v4, :cond_7

    .line 102
    .line 103
    iget-object v0, v3, LYi/b;->b0:Ljava/util/List;

    .line 104
    .line 105
    const-string v4, "getMultiFieldValueClassUnderlyingNameList(...)"

    .line 106
    .line 107
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    check-cast v0, Ljava/lang/Iterable;

    .line 111
    .line 112
    new-instance v4, Ljava/util/ArrayList;

    .line 113
    .line 114
    const/16 v6, 0xa

    .line 115
    .line 116
    invoke-static {v0, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    invoke-direct {v4, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    if-eqz v10, :cond_2

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    check-cast v10, Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    invoke-static {v8, v10}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_2
    iget-object v0, v3, LYi/b;->e0:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    iget-object v10, v3, LYi/b;->d0:Ljava/util/List;

    .line 161
    .line 162
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    new-instance v11, Lkotlin/Pair;

    .line 175
    .line 176
    invoke-direct {v11, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    const/4 v10, 0x0

    .line 188
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v12

    .line 192
    new-instance v13, Lkotlin/Pair;

    .line 193
    .line 194
    invoke-direct {v13, v0, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v11, v13}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_3

    .line 202
    .line 203
    iget-object v0, v3, LYi/b;->e0:Ljava/util/List;

    .line 204
    .line 205
    const-string v3, "getMultiFieldValueClassUnderlyingTypeIdList(...)"

    .line 206
    .line 207
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    check-cast v0, Ljava/lang/Iterable;

    .line 211
    .line 212
    new-instance v3, Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-static {v0, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    invoke-direct {v3, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 219
    .line 220
    .line 221
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 226
    .line 227
    .line 228
    move-result v8

    .line 229
    if-eqz v8, :cond_4

    .line 230
    .line 231
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    check-cast v8, Ljava/lang/Integer;

    .line 236
    .line 237
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 241
    .line 242
    .line 243
    move-result v8

    .line 244
    invoke-virtual {v1, v8}, Laj/g;->a(I)LYi/p;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    goto :goto_1

    .line 252
    :cond_3
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    new-instance v10, Lkotlin/Pair;

    .line 265
    .line 266
    invoke-direct {v10, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v11, v10}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-eqz v0, :cond_6

    .line 274
    .line 275
    iget-object v3, v3, LYi/b;->d0:Ljava/util/List;

    .line 276
    .line 277
    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    check-cast v3, Ljava/lang/Iterable;

    .line 281
    .line 282
    new-instance v0, Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-static {v3, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    if-eqz v3, :cond_5

    .line 300
    .line 301
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    check-cast v3, LYi/p;

    .line 306
    .line 307
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, v3, v9}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    goto :goto_2

    .line 318
    :cond_5
    new-instance p0, LEi/E;

    .line 319
    .line 320
    invoke-static {v4, v0}, Lbi/v;->U0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-direct {p0, v0}, LEi/E;-><init>(Ljava/util/ArrayList;)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_4

    .line 328
    .line 329
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 330
    .line 331
    new-instance v0, Ljava/lang/StringBuilder;

    .line 332
    .line 333
    const-string v1, "class "

    .line 334
    .line 335
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    iget v1, v3, LYi/b;->e:I

    .line 339
    .line 340
    invoke-static {v8, v1}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    const-string v1, " has illegal multi-field value class representation"

    .line 348
    .line 349
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw p0

    .line 364
    :cond_7
    iget v4, v3, LYi/b;->c:I

    .line 365
    .line 366
    const/16 v5, 0x8

    .line 367
    .line 368
    and-int/2addr v4, v5

    .line 369
    if-ne v4, v5, :cond_d

    .line 370
    .line 371
    iget v4, v3, LYi/b;->Y:I

    .line 372
    .line 373
    invoke-static {v8, v4}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    iget v5, v3, LYi/b;->c:I

    .line 378
    .line 379
    and-int/lit8 v6, v5, 0x10

    .line 380
    .line 381
    const/16 v10, 0x10

    .line 382
    .line 383
    if-ne v6, v10, :cond_8

    .line 384
    .line 385
    iget-object v1, v3, LYi/b;->Z:LYi/p;

    .line 386
    .line 387
    goto :goto_3

    .line 388
    :cond_8
    const/16 v6, 0x20

    .line 389
    .line 390
    and-int/2addr v5, v6

    .line 391
    if-ne v5, v6, :cond_9

    .line 392
    .line 393
    iget v5, v3, LYi/b;->a0:I

    .line 394
    .line 395
    invoke-virtual {v1, v5}, Laj/g;->a(I)LYi/p;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    goto :goto_3

    .line 400
    :cond_9
    move-object v1, v7

    .line 401
    :goto_3
    if-eqz v1, :cond_a

    .line 402
    .line 403
    invoke-virtual {p0, v1, v9}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 404
    .line 405
    .line 406
    move-result-object p0

    .line 407
    if-nez p0, :cond_b

    .line 408
    .line 409
    :cond_a
    invoke-virtual {v0, v4}, Lsj/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object p0

    .line 413
    check-cast p0, Lxj/g;

    .line 414
    .line 415
    if-eqz p0, :cond_c

    .line 416
    .line 417
    :cond_b
    new-instance v0, LEi/w;

    .line 418
    .line 419
    invoke-direct {v0, v4, p0}, LEi/w;-><init>(Ldj/f;Lxj/g;)V

    .line 420
    .line 421
    .line 422
    move-object p0, v0

    .line 423
    goto :goto_4

    .line 424
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 425
    .line 426
    new-instance v0, Ljava/lang/StringBuilder;

    .line 427
    .line 428
    const-string v1, "cannot determine underlying type for value class "

    .line 429
    .line 430
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    iget v1, v3, LYi/b;->e:I

    .line 434
    .line 435
    invoke-static {v8, v1}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    const-string v1, " with property "

    .line 443
    .line 444
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    throw p0

    .line 462
    :cond_d
    move-object p0, v7

    .line 463
    :goto_4
    if-eqz p0, :cond_e

    .line 464
    .line 465
    move-object v7, p0

    .line 466
    goto :goto_5

    .line 467
    :cond_e
    iget-object p0, v2, Lsj/j;->f:Laj/a;

    .line 468
    .line 469
    const/4 v0, 0x5

    .line 470
    invoke-virtual {p0, v9, v0, v9}, Laj/a;->a(III)Z

    .line 471
    .line 472
    .line 473
    move-result p0

    .line 474
    if-nez p0, :cond_11

    .line 475
    .line 476
    invoke-virtual {v2}, Lsj/j;->F()LEi/d;

    .line 477
    .line 478
    .line 479
    move-result-object p0

    .line 480
    if-eqz p0, :cond_10

    .line 481
    .line 482
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 483
    .line 484
    .line 485
    move-result-object p0

    .line 486
    const-string v0, "getValueParameters(...)"

    .line 487
    .line 488
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object p0

    .line 495
    check-cast p0, LEi/n0;

    .line 496
    .line 497
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 498
    .line 499
    .line 500
    move-result-object p0

    .line 501
    const-string v0, "getName(...)"

    .line 502
    .line 503
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    invoke-virtual {v2, p0}, Lsj/j;->n0(Ldj/f;)Luj/H;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    if-eqz v0, :cond_f

    .line 511
    .line 512
    new-instance v7, LEi/w;

    .line 513
    .line 514
    invoke-direct {v7, p0, v0}, LEi/w;-><init>(Ldj/f;Lxj/g;)V

    .line 515
    .line 516
    .line 517
    goto :goto_5

    .line 518
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 519
    .line 520
    new-instance v0, Ljava/lang/StringBuilder;

    .line 521
    .line 522
    const-string v1, "Value class has no underlying property: "

    .line 523
    .line 524
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 528
    .line 529
    .line 530
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    throw p0

    .line 542
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 543
    .line 544
    new-instance v0, Ljava/lang/StringBuilder;

    .line 545
    .line 546
    const-string v1, "Inline class has no primary constructor: "

    .line 547
    .line 548
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    throw p0

    .line 566
    :cond_11
    :goto_5
    return-object v7

    .line 567
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
