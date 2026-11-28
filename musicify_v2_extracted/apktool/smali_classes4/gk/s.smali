.class public final Lgk/s;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Loi/l;)Lgk/r;
    .locals 15

    .line 1
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 2
    .line 3
    const-string v1, "from"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lgk/g;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Lgk/c;->a:Lgk/i;

    .line 14
    .line 15
    iget-boolean v3, v2, Lgk/i;->a:Z

    .line 16
    .line 17
    iput-boolean v3, v1, Lgk/g;->a:Z

    .line 18
    .line 19
    iget-boolean v3, v2, Lgk/i;->e:Z

    .line 20
    .line 21
    iput-boolean v3, v1, Lgk/g;->b:Z

    .line 22
    .line 23
    iget-boolean v3, v2, Lgk/i;->b:Z

    .line 24
    .line 25
    iput-boolean v3, v1, Lgk/g;->c:Z

    .line 26
    .line 27
    iget-boolean v3, v2, Lgk/i;->c:Z

    .line 28
    .line 29
    iput-boolean v3, v1, Lgk/g;->d:Z

    .line 30
    .line 31
    iget-boolean v3, v2, Lgk/i;->d:Z

    .line 32
    .line 33
    iput-boolean v3, v1, Lgk/g;->e:Z

    .line 34
    .line 35
    iget-object v3, v2, Lgk/i;->f:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v3, v1, Lgk/g;->f:Ljava/lang/String;

    .line 38
    .line 39
    iget-boolean v4, v2, Lgk/i;->g:Z

    .line 40
    .line 41
    iput-boolean v4, v1, Lgk/g;->g:Z

    .line 42
    .line 43
    iget-object v4, v2, Lgk/i;->h:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v4, v1, Lgk/g;->h:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v4, v2, Lgk/i;->j:Lgk/a;

    .line 48
    .line 49
    iput-object v4, v1, Lgk/g;->i:Lgk/a;

    .line 50
    .line 51
    iget-boolean v2, v2, Lgk/i;->i:Z

    .line 52
    .line 53
    iput-boolean v2, v1, Lgk/g;->j:Z

    .line 54
    .line 55
    iget-object v0, v0, Lgk/c;->b:Lik/c;

    .line 56
    .line 57
    iput-object v0, v1, Lgk/g;->k:Lik/c;

    .line 58
    .line 59
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    iget-boolean p0, v1, Lgk/g;->e:Z

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    const-string v2, "    "

    .line 66
    .line 67
    if-nez p0, :cond_1

    .line 68
    .line 69
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_0

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 77
    .line 78
    const-string v0, "Indent should not be specified when default printing mode is used"

    .line 79
    .line 80
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_1
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    if-nez p0, :cond_4

    .line 89
    .line 90
    move p0, v0

    .line 91
    :goto_0
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-ge p0, v2, :cond_4

    .line 96
    .line 97
    invoke-virtual {v3, p0}, Ljava/lang/String;->charAt(I)C

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    const/16 v4, 0x20

    .line 102
    .line 103
    if-eq v2, v4, :cond_3

    .line 104
    .line 105
    const/16 v4, 0x9

    .line 106
    .line 107
    if-eq v2, v4, :cond_3

    .line 108
    .line 109
    const/16 v4, 0xd

    .line 110
    .line 111
    if-eq v2, v4, :cond_3

    .line 112
    .line 113
    const/16 v4, 0xa

    .line 114
    .line 115
    if-ne v2, v4, :cond_2

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    const-string p0, "Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had "

    .line 119
    .line 120
    invoke-virtual {p0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v0

    .line 134
    :cond_3
    :goto_1
    add-int/lit8 p0, p0, 0x1

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    :goto_2
    new-instance v4, Lgk/i;

    .line 138
    .line 139
    iget-boolean v5, v1, Lgk/g;->a:Z

    .line 140
    .line 141
    iget-boolean v6, v1, Lgk/g;->c:Z

    .line 142
    .line 143
    iget-boolean v7, v1, Lgk/g;->d:Z

    .line 144
    .line 145
    iget-boolean v8, v1, Lgk/g;->e:Z

    .line 146
    .line 147
    iget-boolean v9, v1, Lgk/g;->b:Z

    .line 148
    .line 149
    iget-boolean v11, v1, Lgk/g;->g:Z

    .line 150
    .line 151
    iget-object v12, v1, Lgk/g;->h:Ljava/lang/String;

    .line 152
    .line 153
    iget-boolean v13, v1, Lgk/g;->j:Z

    .line 154
    .line 155
    iget-object v14, v1, Lgk/g;->i:Lgk/a;

    .line 156
    .line 157
    iget-object v10, v1, Lgk/g;->f:Ljava/lang/String;

    .line 158
    .line 159
    invoke-direct/range {v4 .. v14}, Lgk/i;-><init>(ZZZZZLjava/lang/String;ZLjava/lang/String;ZLgk/a;)V

    .line 160
    .line 161
    .line 162
    new-instance p0, Lgk/r;

    .line 163
    .line 164
    iget-object v1, v1, Lgk/g;->k:Lik/c;

    .line 165
    .line 166
    const-string v2, "module"

    .line 167
    .line 168
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-direct {p0, v4, v1}, Lgk/c;-><init>(Lgk/i;Lik/c;)V

    .line 172
    .line 173
    .line 174
    sget-object v2, Lik/f;->a:Lik/c;

    .line 175
    .line 176
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-eqz v2, :cond_5

    .line 181
    .line 182
    goto/16 :goto_9

    .line 183
    .line 184
    :cond_5
    sget-object v2, Lgk/a;->NONE:Lgk/a;

    .line 185
    .line 186
    iget-object v3, v4, Lgk/i;->j:Lgk/a;

    .line 187
    .line 188
    const/4 v5, 0x1

    .line 189
    if-eq v3, v2, :cond_6

    .line 190
    .line 191
    move v2, v5

    .line 192
    goto :goto_3

    .line 193
    :cond_6
    move v2, v0

    .line 194
    :goto_3
    iget-object v3, v1, Lik/c;->b:Ljava/lang/Object;

    .line 195
    .line 196
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    const-string v7, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>"

    .line 209
    .line 210
    if-eqz v6, :cond_9

    .line 211
    .line 212
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    check-cast v6, Ljava/util/Map$Entry;

    .line 217
    .line 218
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    check-cast v8, Lvi/d;

    .line 223
    .line 224
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    check-cast v6, Lik/a;

    .line 229
    .line 230
    instance-of v9, v6, Lik/a$a;

    .line 231
    .line 232
    if-eqz v9, :cond_7

    .line 233
    .line 234
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    check-cast v6, Lik/a$a;

    .line 238
    .line 239
    iget-object v6, v6, Lik/a$a;->a:Lbk/c;

    .line 240
    .line 241
    const-string v7, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>"

    .line 242
    .line 243
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_7
    instance-of v7, v6, Lik/a$b;

    .line 248
    .line 249
    if-eqz v7, :cond_8

    .line 250
    .line 251
    check-cast v6, Lik/a$b;

    .line 252
    .line 253
    iget-object v6, v6, Lik/a$b;->a:Loi/l;

    .line 254
    .line 255
    const-string v7, "kClass"

    .line 256
    .line 257
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    const-string v7, "provider"

    .line 261
    .line 262
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_8
    new-instance p0, Lai/n;

    .line 267
    .line 268
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 269
    .line 270
    .line 271
    throw p0

    .line 272
    :cond_9
    iget-object v3, v1, Lik/c;->c:Ljava/lang/Object;

    .line 273
    .line 274
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    :cond_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result v6

    .line 286
    if-eqz v6, :cond_10

    .line 287
    .line 288
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    check-cast v6, Ljava/util/Map$Entry;

    .line 293
    .line 294
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    check-cast v8, Lvi/d;

    .line 299
    .line 300
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    check-cast v6, Ljava/util/Map;

    .line 305
    .line 306
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 311
    .line 312
    .line 313
    move-result-object v6

    .line 314
    :cond_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    if-eqz v9, :cond_a

    .line 319
    .line 320
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    check-cast v9, Ljava/util/Map$Entry;

    .line 325
    .line 326
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    check-cast v10, Lvi/d;

    .line 331
    .line 332
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v9

    .line 336
    check-cast v9, Lbk/c;

    .line 337
    .line 338
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    invoke-static {v10, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    const-string v11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>"

    .line 345
    .line 346
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v9}, Lbk/j;->getDescriptor()Ldk/e;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    invoke-interface {v9}, Ldk/e;->getKind()Ldk/i;

    .line 354
    .line 355
    .line 356
    move-result-object v11

    .line 357
    instance-of v12, v11, Ldk/c;

    .line 358
    .line 359
    const-string v13, "Serializer for "

    .line 360
    .line 361
    if-nez v12, :cond_f

    .line 362
    .line 363
    sget-object v12, Ldk/i$a;->a:Ldk/i$a;

    .line 364
    .line 365
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v12

    .line 369
    if-nez v12, :cond_f

    .line 370
    .line 371
    if-nez v2, :cond_c

    .line 372
    .line 373
    goto :goto_5

    .line 374
    :cond_c
    sget-object v12, Ldk/j$b;->a:Ldk/j$b;

    .line 375
    .line 376
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v12

    .line 380
    if-nez v12, :cond_e

    .line 381
    .line 382
    sget-object v12, Ldk/j$c;->a:Ldk/j$c;

    .line 383
    .line 384
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v12

    .line 388
    if-nez v12, :cond_e

    .line 389
    .line 390
    instance-of v12, v11, Ldk/d;

    .line 391
    .line 392
    if-nez v12, :cond_e

    .line 393
    .line 394
    instance-of v12, v11, Ldk/i$b;

    .line 395
    .line 396
    if-nez v12, :cond_e

    .line 397
    .line 398
    :goto_5
    if-eqz v2, :cond_b

    .line 399
    .line 400
    invoke-interface {v9}, Ldk/e;->d()I

    .line 401
    .line 402
    .line 403
    move-result v11

    .line 404
    move v12, v0

    .line 405
    :goto_6
    if-ge v12, v11, :cond_b

    .line 406
    .line 407
    invoke-interface {v9, v12}, Ldk/e;->e(I)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v13

    .line 411
    iget-object v14, v4, Lgk/i;->h:Ljava/lang/String;

    .line 412
    .line 413
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v14

    .line 417
    if-nez v14, :cond_d

    .line 418
    .line 419
    add-int/lit8 v12, v12, 0x1

    .line 420
    .line 421
    goto :goto_6

    .line 422
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 423
    .line 424
    new-instance v0, Ljava/lang/StringBuilder;

    .line 425
    .line 426
    const-string v1, "Polymorphic serializer for "

    .line 427
    .line 428
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    const-string v1, " has property \'"

    .line 435
    .line 436
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    const-string v1, "\' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism"

    .line 443
    .line 444
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    throw p0

    .line 455
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 456
    .line 457
    new-instance v0, Ljava/lang/StringBuilder;

    .line 458
    .line 459
    invoke-direct {v0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v10}, Lvi/d;->i()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    const-string v1, " of kind "

    .line 470
    .line 471
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    const-string v1, " cannot be serialized polymorphically with class discriminator."

    .line 478
    .line 479
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    throw p0

    .line 490
    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 491
    .line 492
    new-instance v0, Ljava/lang/StringBuilder;

    .line 493
    .line 494
    invoke-direct {v0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    invoke-interface {v10}, Lvi/d;->i()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    const-string v1, " can\'t be registered as a subclass for polymorphic serialization because its kind "

    .line 505
    .line 506
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    const-string v1, " is not concrete. To work with multiple hierarchies, register it as a base class."

    .line 513
    .line 514
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    throw p0

    .line 525
    :cond_10
    iget-object v0, v1, Lik/c;->d:Ljava/lang/Object;

    .line 526
    .line 527
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 536
    .line 537
    .line 538
    move-result v2

    .line 539
    if-eqz v2, :cond_11

    .line 540
    .line 541
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    check-cast v2, Ljava/util/Map$Entry;

    .line 546
    .line 547
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    check-cast v3, Lvi/d;

    .line 552
    .line 553
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    check-cast v2, Loi/l;

    .line 558
    .line 559
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    const-string v3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>"

    .line 563
    .line 564
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    invoke-static {v5, v2}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 568
    .line 569
    .line 570
    goto :goto_7

    .line 571
    :cond_11
    iget-object v0, v1, Lik/c;->f:Ljava/lang/Object;

    .line 572
    .line 573
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 582
    .line 583
    .line 584
    move-result v1

    .line 585
    if-eqz v1, :cond_12

    .line 586
    .line 587
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    check-cast v1, Ljava/util/Map$Entry;

    .line 592
    .line 593
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    check-cast v2, Lvi/d;

    .line 598
    .line 599
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    check-cast v1, Loi/l;

    .line 604
    .line 605
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    const-string v2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>"

    .line 609
    .line 610
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    invoke-static {v5, v1}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 614
    .line 615
    .line 616
    goto :goto_8

    .line 617
    :cond_12
    :goto_9
    return-object p0
.end method
