.class public final Lyi/b0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lyi/a0$a;Z)Lzi/h;
    .locals 6

    .line 1
    sget-object v0, Lyi/E;->a:LGj/n;

    .line 2
    .line 3
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, Lyi/a0;->j:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LGj/n;->e(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lzi/k;->a:Lzi/k;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object v0, Lyi/n0;->a:Ldj/b;

    .line 19
    .line 20
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lyi/n0;->b(LEi/U;)Lyi/l;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    instance-of v1, v0, Lyi/l$c;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    if-eqz v1, :cond_e

    .line 36
    .line 37
    check-cast v0, Lyi/l$c;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    iget-object v3, v0, Lyi/l$c;->c:Lbj/a$c;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    iget v4, v3, Lbj/a$c;->b:I

    .line 45
    .line 46
    const/4 v5, 0x4

    .line 47
    and-int/2addr v4, v5

    .line 48
    if-ne v4, v5, :cond_1

    .line 49
    .line 50
    iget-object v3, v3, Lbj/a$c;->e:Lbj/a$b;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v3, v1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget v4, v3, Lbj/a$c;->b:I

    .line 56
    .line 57
    const/16 v5, 0x8

    .line 58
    .line 59
    and-int/2addr v4, v5

    .line 60
    if-ne v4, v5, :cond_1

    .line 61
    .line 62
    iget-object v3, v3, Lbj/a$c;->f:Lbj/a$b;

    .line 63
    .line 64
    :goto_0
    if-eqz v3, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object v1, v1, Lyi/a0;->g:Lyi/E;

    .line 71
    .line 72
    iget v4, v3, Lbj/a$b;->c:I

    .line 73
    .line 74
    iget-object v0, v0, Lyi/l$c;->d:Laj/c;

    .line 75
    .line 76
    invoke-interface {v0, v4}, Laj/c;->c(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iget v3, v3, Lbj/a$b;->d:I

    .line 81
    .line 82
    invoke-interface {v0, v3}, Laj/c;->c(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v1, v4, v0}, Lyi/E;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    :cond_3
    if-nez v1, :cond_8

    .line 91
    .line 92
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v0}, Lgj/j;->e(LEi/o0;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-interface {v0}, LEi/A;->getVisibility()LEi/r;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sget-object v1, LEi/q;->d:LEi/q$g;

    .line 119
    .line 120
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_6

    .line 125
    .line 126
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Lyi/a0;->x()LEi/U;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {p1}, LFd/d;->p(LEi/k;)Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_5

    .line 143
    .line 144
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-static {p1, v0}, LFd/d;->h(Ljava/lang/Class;LEi/b;)Ljava/lang/reflect/Method;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_4

    .line 161
    .line 162
    new-instance v0, Lzi/j$a;

    .line 163
    .line 164
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-direct {v0, p1, v1}, Lzi/j$a;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_3

    .line 172
    .line 173
    :cond_4
    new-instance v0, Lzi/j$b;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-direct {v0, p1, v1}, Lzi/j;-><init>(Ljava/lang/reflect/Method;Ljava/util/List;)V

    .line 184
    .line 185
    .line 186
    goto/16 :goto_3

    .line 187
    .line 188
    :cond_5
    new-instance p1, Lyi/h0;

    .line 189
    .line 190
    new-instance v0, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    const-string v1, "Underlying property of inline class "

    .line 193
    .line 194
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string p0, " should have a field"

    .line 205
    .line 206
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-direct {p1, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p1

    .line 217
    :cond_6
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    iget-object v0, v0, Lyi/a0;->l:Ljava/lang/Object;

    .line 222
    .line 223
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Ljava/lang/reflect/Field;

    .line 228
    .line 229
    if-eqz v0, :cond_7

    .line 230
    .line 231
    invoke-static {p0, p1, v0}, Lyi/b0;->b(Lyi/a0$a;ZLjava/lang/reflect/Field;)Lzi/i;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    goto/16 :goto_3

    .line 236
    .line 237
    :cond_7
    new-instance p1, Lyi/h0;

    .line 238
    .line 239
    new-instance v0, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    const-string v1, "No accessors or field is found for property "

    .line 242
    .line 243
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-direct {p1, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw p1

    .line 261
    :cond_8
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    invoke-static {p1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-nez p1, :cond_a

    .line 270
    .line 271
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    if-eqz p1, :cond_9

    .line 276
    .line 277
    new-instance p1, Lzi/i$g$a;

    .line 278
    .line 279
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-direct {p1, v1, v0}, Lzi/i$g$a;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :goto_1
    move-object v0, p1

    .line 287
    goto/16 :goto_3

    .line 288
    .line 289
    :cond_9
    new-instance p1, Lzi/i$g$e;

    .line 290
    .line 291
    invoke-direct {p1, v1}, Lzi/i$g$e;-><init>(Ljava/lang/reflect/Method;)V

    .line 292
    .line 293
    .line 294
    goto :goto_1

    .line 295
    :cond_a
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-virtual {p1}, Lyi/a0;->x()LEi/U;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-interface {p1}, LFi/a;->getAnnotations()LFi/g;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    sget-object v0, Lyi/p0;->a:Ldj/c;

    .line 308
    .line 309
    invoke-interface {p1, v0}, LFi/g;->c0(Ldj/c;)Z

    .line 310
    .line 311
    .line 312
    move-result p1

    .line 313
    if-eqz p1, :cond_c

    .line 314
    .line 315
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 316
    .line 317
    .line 318
    move-result p1

    .line 319
    if-eqz p1, :cond_b

    .line 320
    .line 321
    new-instance p1, Lzi/i$g$b;

    .line 322
    .line 323
    invoke-direct {p1, v1}, Lzi/i$g$b;-><init>(Ljava/lang/reflect/Method;)V

    .line 324
    .line 325
    .line 326
    goto :goto_1

    .line 327
    :cond_b
    new-instance p1, Lzi/i$g$f;

    .line 328
    .line 329
    invoke-direct {p1, v1}, Lzi/i$g$f;-><init>(Ljava/lang/reflect/Method;)V

    .line 330
    .line 331
    .line 332
    goto :goto_1

    .line 333
    :cond_c
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    if-eqz p1, :cond_d

    .line 338
    .line 339
    new-instance p1, Lzi/i$g$c;

    .line 340
    .line 341
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-direct {p1, v1, v2, v0}, Lzi/i$g$c;-><init>(Ljava/lang/reflect/Method;ZLjava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    goto :goto_1

    .line 349
    :cond_d
    new-instance p1, Lzi/i$g$g;

    .line 350
    .line 351
    invoke-direct {p1, v1}, Lzi/i$g$g;-><init>(Ljava/lang/reflect/Method;)V

    .line 352
    .line 353
    .line 354
    goto :goto_1

    .line 355
    :cond_e
    instance-of v1, v0, Lyi/l$a;

    .line 356
    .line 357
    if-eqz v1, :cond_f

    .line 358
    .line 359
    check-cast v0, Lyi/l$a;

    .line 360
    .line 361
    iget-object v0, v0, Lyi/l$a;->a:Ljava/lang/reflect/Field;

    .line 362
    .line 363
    invoke-static {p0, p1, v0}, Lyi/b0;->b(Lyi/a0$a;ZLjava/lang/reflect/Field;)Lzi/i;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    goto :goto_3

    .line 368
    :cond_f
    instance-of v1, v0, Lyi/l$b;

    .line 369
    .line 370
    if-eqz v1, :cond_13

    .line 371
    .line 372
    if-eqz p1, :cond_10

    .line 373
    .line 374
    check-cast v0, Lyi/l$b;

    .line 375
    .line 376
    iget-object p1, v0, Lyi/l$b;->a:Ljava/lang/reflect/Method;

    .line 377
    .line 378
    goto :goto_2

    .line 379
    :cond_10
    check-cast v0, Lyi/l$b;

    .line 380
    .line 381
    iget-object p1, v0, Lyi/l$b;->b:Ljava/lang/reflect/Method;

    .line 382
    .line 383
    if-eqz p1, :cond_12

    .line 384
    .line 385
    :goto_2
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-eqz v0, :cond_11

    .line 390
    .line 391
    new-instance v0, Lzi/i$g$a;

    .line 392
    .line 393
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    invoke-direct {v0, p1, v1}, Lzi/i$g$a;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    goto :goto_3

    .line 401
    :cond_11
    new-instance v0, Lzi/i$g$e;

    .line 402
    .line 403
    invoke-direct {v0, p1}, Lzi/i$g$e;-><init>(Ljava/lang/reflect/Method;)V

    .line 404
    .line 405
    .line 406
    :goto_3
    invoke-virtual {p0}, Lyi/a0$a;->v()LEi/T;

    .line 407
    .line 408
    .line 409
    move-result-object p0

    .line 410
    invoke-static {p0, v0, v2}, LFd/d;->d(LEi/v;Lzi/h;Z)Lzi/h;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    return-object p0

    .line 415
    :cond_12
    new-instance p0, Lyi/h0;

    .line 416
    .line 417
    new-instance p1, Ljava/lang/StringBuilder;

    .line 418
    .line 419
    const-string v1, "No source found for setter of Java method property: "

    .line 420
    .line 421
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    iget-object v0, v0, Lyi/l$b;->a:Ljava/lang/reflect/Method;

    .line 425
    .line 426
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    invoke-direct {p0, p1}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    throw p0

    .line 437
    :cond_13
    instance-of v1, v0, Lyi/l$d;

    .line 438
    .line 439
    if-eqz v1, :cond_18

    .line 440
    .line 441
    if-eqz p1, :cond_14

    .line 442
    .line 443
    check-cast v0, Lyi/l$d;

    .line 444
    .line 445
    iget-object p1, v0, Lyi/l$d;->a:Lyi/j$e;

    .line 446
    .line 447
    goto :goto_4

    .line 448
    :cond_14
    check-cast v0, Lyi/l$d;

    .line 449
    .line 450
    iget-object p1, v0, Lyi/l$d;->b:Lyi/j$e;

    .line 451
    .line 452
    if-eqz p1, :cond_17

    .line 453
    .line 454
    :goto_4
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    iget-object v0, v0, Lyi/a0;->g:Lyi/E;

    .line 459
    .line 460
    iget-object p1, p1, Lyi/j$e;->a:Lcj/d$b;

    .line 461
    .line 462
    iget-object v1, p1, Lcj/d$b;->a:Ljava/lang/String;

    .line 463
    .line 464
    iget-object p1, p1, Lcj/d$b;->b:Ljava/lang/String;

    .line 465
    .line 466
    invoke-virtual {v0, v1, p1}, Lyi/E;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 467
    .line 468
    .line 469
    move-result-object p1

    .line 470
    if-eqz p1, :cond_16

    .line 471
    .line 472
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 477
    .line 478
    .line 479
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    if-eqz v0, :cond_15

    .line 484
    .line 485
    new-instance v0, Lzi/i$g$a;

    .line 486
    .line 487
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object p0

    .line 491
    invoke-direct {v0, p1, p0}, Lzi/i$g$a;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    return-object v0

    .line 495
    :cond_15
    new-instance p0, Lzi/i$g$e;

    .line 496
    .line 497
    invoke-direct {p0, p1}, Lzi/i$g$e;-><init>(Ljava/lang/reflect/Method;)V

    .line 498
    .line 499
    .line 500
    return-object p0

    .line 501
    :cond_16
    new-instance p1, Lyi/h0;

    .line 502
    .line 503
    new-instance v0, Ljava/lang/StringBuilder;

    .line 504
    .line 505
    const-string v1, "No accessor found for property "

    .line 506
    .line 507
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 511
    .line 512
    .line 513
    move-result-object p0

    .line 514
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object p0

    .line 521
    invoke-direct {p1, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    throw p1

    .line 525
    :cond_17
    new-instance p1, Lyi/h0;

    .line 526
    .line 527
    new-instance v0, Ljava/lang/StringBuilder;

    .line 528
    .line 529
    const-string v1, "No setter found for property "

    .line 530
    .line 531
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 535
    .line 536
    .line 537
    move-result-object p0

    .line 538
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object p0

    .line 545
    invoke-direct {p1, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    throw p1

    .line 549
    :cond_18
    new-instance p0, Lai/n;

    .line 550
    .line 551
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 552
    .line 553
    .line 554
    throw p0
.end method

.method public static final b(Lyi/a0$a;ZLjava/lang/reflect/Field;)Lzi/i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyi/a0$a<",
            "**>;Z",
            "Ljava/lang/reflect/Field;",
            ")",
            "Lzi/i<",
            "Ljava/lang/reflect/Field;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LEi/k;->d()LEi/k;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "getContainingDeclaration(...)"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Lgj/h;->l(LEi/k;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x1

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {v1}, LEi/k;->d()LEi/k;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, LEi/f;->INTERFACE:LEi/f;

    .line 31
    .line 32
    invoke-static {v1, v2}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    sget-object v2, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 39
    .line 40
    invoke-static {v1, v2}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    :cond_1
    instance-of v1, v0, Lsj/u;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    check-cast v0, Lsj/u;

    .line 51
    .line 52
    iget-object v0, v0, Lsj/u;->c0:LYi/m;

    .line 53
    .line 54
    invoke-static {v0}, Lcj/h;->d(LYi/m;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    :goto_0
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_7

    .line 70
    .line 71
    :cond_3
    :goto_1
    const-string v0, "field"

    .line 72
    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    new-instance p1, Lzi/i$e$a;

    .line 82
    .line 83
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {p1, p2, p0}, Lzi/i$e$a;-><init>(Ljava/lang/reflect/Field;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-object p1

    .line 91
    :cond_4
    new-instance p0, Lzi/i$e$c;

    .line 92
    .line 93
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-direct {p0, p2, v3}, Lzi/i$e;-><init>(Ljava/lang/reflect/Field;Z)V

    .line 97
    .line 98
    .line 99
    return-object p0

    .line 100
    :cond_5
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    new-instance p1, Lzi/i$f$a;

    .line 107
    .line 108
    invoke-static {p0}, Lyi/b0;->c(Lyi/a0$a;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-static {p0}, Lyi/b0;->d(Lyi/a0$a;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-direct {p1, p2, v0, p0}, Lzi/i$f$a;-><init>(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :cond_6
    new-instance p1, Lzi/i$f$c;

    .line 121
    .line 122
    invoke-static {p0}, Lyi/b0;->c(Lyi/a0$a;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-direct {p1, p2, p0, v3}, Lzi/i$f;-><init>(Ljava/lang/reflect/Field;ZZ)V

    .line 130
    .line 131
    .line 132
    return-object p1

    .line 133
    :cond_7
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-interface {v0}, LFi/a;->getAnnotations()LFi/g;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sget-object v1, Lyi/p0;->a:Ldj/c;

    .line 146
    .line 147
    invoke-interface {v0, v1}, LFi/g;->c0(Ldj/c;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    const/4 v1, 0x0

    .line 152
    if-eqz v0, :cond_b

    .line 153
    .line 154
    if-eqz p1, :cond_9

    .line 155
    .line 156
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-eqz p0, :cond_8

    .line 161
    .line 162
    new-instance p0, Lzi/i$e$b;

    .line 163
    .line 164
    invoke-direct {p0, p2, v1}, Lzi/i$e;-><init>(Ljava/lang/reflect/Field;Z)V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    :cond_8
    new-instance p0, Lzi/i$e$d;

    .line 169
    .line 170
    invoke-direct {p0, p2, v3}, Lzi/i$e;-><init>(Ljava/lang/reflect/Field;Z)V

    .line 171
    .line 172
    .line 173
    return-object p0

    .line 174
    :cond_9
    invoke-virtual {p0}, Lyi/a0$a;->u()Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-eqz p1, :cond_a

    .line 179
    .line 180
    new-instance p1, Lzi/i$f$b;

    .line 181
    .line 182
    invoke-static {p0}, Lyi/b0;->c(Lyi/a0$a;)Z

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    invoke-direct {p1, p2, p0, v1}, Lzi/i$f;-><init>(Ljava/lang/reflect/Field;ZZ)V

    .line 187
    .line 188
    .line 189
    return-object p1

    .line 190
    :cond_a
    new-instance p1, Lzi/i$f$d;

    .line 191
    .line 192
    invoke-static {p0}, Lyi/b0;->c(Lyi/a0$a;)Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    invoke-direct {p1, p2, p0, v3}, Lzi/i$f;-><init>(Ljava/lang/reflect/Field;ZZ)V

    .line 197
    .line 198
    .line 199
    return-object p1

    .line 200
    :cond_b
    if-eqz p1, :cond_c

    .line 201
    .line 202
    new-instance p0, Lzi/i$e$e;

    .line 203
    .line 204
    invoke-direct {p0, p2, v1}, Lzi/i$e;-><init>(Ljava/lang/reflect/Field;Z)V

    .line 205
    .line 206
    .line 207
    return-object p0

    .line 208
    :cond_c
    new-instance p1, Lzi/i$f$e;

    .line 209
    .line 210
    invoke-static {p0}, Lyi/b0;->c(Lyi/a0$a;)Z

    .line 211
    .line 212
    .line 213
    move-result p0

    .line 214
    invoke-direct {p1, p2, p0, v1}, Lzi/i$f;-><init>(Ljava/lang/reflect/Field;ZZ)V

    .line 215
    .line 216
    .line 217
    return-object p1
.end method

.method public static final c(Lyi/a0$a;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyi/a0$a<",
            "**>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Luj/m0;->e(Luj/z;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    xor-int/lit8 p0, p0, 0x1

    .line 18
    .line 19
    return p0
.end method

.method public static final d(Lyi/a0$a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyi/a0$a<",
            "**>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lyi/a0;->k:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {p0, v0}, LFd/d;->c(Ljava/lang/Object;LEi/b;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
