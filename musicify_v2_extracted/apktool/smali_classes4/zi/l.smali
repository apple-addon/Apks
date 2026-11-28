.class public final Lzi/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzi/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lzi/l$a;,
        Lzi/l$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M::",
        "Ljava/lang/reflect/Member;",
        ">",
        "Ljava/lang/Object;",
        "Lzi/h<",
        "TM;>;"
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Lzi/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzi/h<",
            "TM;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/reflect/Member;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TM;"
        }
    .end annotation
.end field

.field public final d:Lzi/l$a;

.field public final e:[Lui/f;

.field public final f:Z


# direct methods
.method public constructor <init>(LEi/v;Lzi/h;Z)V
    .locals 10

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-boolean p3, p0, Lzi/l;->a:Z

    .line 10
    .line 11
    instance-of v0, p2, Lzi/i$g$c;

    .line 12
    .line 13
    const-string v1, "getValueParameters(...)"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    invoke-interface {p1}, LEi/a;->O()LEi/X;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-interface {p1}, LEi/a;->L()LEi/X;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_0
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, LEi/m0;->getType()Luj/z;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object v0, v2

    .line 37
    :goto_0
    if-eqz v0, :cond_6

    .line 38
    .line 39
    invoke-static {v0}, Lgj/j;->h(Luj/z;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_6

    .line 44
    .line 45
    if-eqz p3, :cond_4

    .line 46
    .line 47
    invoke-interface {p1}, LEi/a;->g()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p3, Ljava/lang/Iterable;

    .line 55
    .line 56
    instance-of v4, p3, Ljava/util/Collection;

    .line 57
    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    move-object v4, p3

    .line 61
    check-cast v4, Ljava/util/Collection;

    .line 62
    .line 63
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_2

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    :cond_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_6

    .line 79
    .line 80
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, LEi/n0;

    .line 85
    .line 86
    invoke-interface {v4}, LEi/n0;->z0()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_3

    .line 91
    .line 92
    :cond_4
    invoke-static {v0}, Luj/i0;->a(Luj/z;)Luj/H;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    invoke-static {p3}, LFd/d;->i(Luj/H;)Ljava/util/ArrayList;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, Ljava/util/ArrayList;

    .line 104
    .line 105
    const/16 v4, 0xa

    .line 106
    .line 107
    invoke-static {p3, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_5

    .line 123
    .line 124
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    check-cast v4, Ljava/lang/reflect/Method;

    .line 129
    .line 130
    move-object v5, p2

    .line 131
    check-cast v5, Lzi/i$g$c;

    .line 132
    .line 133
    new-array v6, v3, [Ljava/lang/Object;

    .line 134
    .line 135
    iget-object v5, v5, Lzi/i$g$c;->g:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_5
    new-array p3, v3, [Ljava/lang/Object;

    .line 146
    .line 147
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p3

    .line 151
    new-instance v0, Lzi/i$g$d;

    .line 152
    .line 153
    check-cast p2, Lzi/i$g;

    .line 154
    .line 155
    iget-object p2, p2, Lzi/i;->a:Ljava/lang/reflect/Member;

    .line 156
    .line 157
    check-cast p2, Ljava/lang/reflect/Method;

    .line 158
    .line 159
    invoke-direct {v0, p2, p3}, Lzi/i$g$d;-><init>(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    move-object p2, v0

    .line 163
    :cond_6
    :goto_2
    iput-object p2, p0, Lzi/l;->b:Lzi/h;

    .line 164
    .line 165
    invoke-interface {p2}, Lzi/h;->a()Ljava/lang/reflect/Member;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    iput-object p3, p0, Lzi/l;->c:Ljava/lang/reflect/Member;

    .line 170
    .line 171
    invoke-interface {p1}, LEi/a;->getReturnType()Luj/z;

    .line 172
    .line 173
    .line 174
    move-result-object p3

    .line 175
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-interface {p1}, LEi/v;->isSuspend()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    const/4 v4, 0x1

    .line 183
    if-eqz v0, :cond_9

    .line 184
    .line 185
    invoke-static {p3}, Lgj/j;->i(Luj/z;)Luj/H;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    if-eqz v0, :cond_7

    .line 190
    .line 191
    invoke-static {p3}, Luj/k0;->d(Luj/z;)Luj/k0;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    sget-object v6, Luj/p0;->INVARIANT:Luj/p0;

    .line 196
    .line 197
    invoke-virtual {v5, v0, v6}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    goto :goto_3

    .line 202
    :cond_7
    move-object v0, v2

    .line 203
    :goto_3
    if-eqz v0, :cond_9

    .line 204
    .line 205
    invoke-static {v0}, LBi/m;->H(Luj/z;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-ne v0, v4, :cond_9

    .line 210
    .line 211
    :cond_8
    move-object v0, v2

    .line 212
    goto :goto_4

    .line 213
    :cond_9
    invoke-static {p3}, LFd/d;->q(Luj/z;)Ljava/lang/Class;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    if-eqz p3, :cond_8

    .line 218
    .line 219
    :try_start_0
    const-string v0, "box-impl"

    .line 220
    .line 221
    invoke-static {p3, p1}, LFd/d;->h(Ljava/lang/Class;LEi/b;)Ljava/lang/reflect/Method;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    invoke-virtual {p3, v0, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 238
    .line 239
    .line 240
    goto :goto_4

    .line 241
    :catch_0
    new-instance p0, Lyi/h0;

    .line 242
    .line 243
    new-instance p2, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    const-string v0, "No box method found in inline class: "

    .line 246
    .line 247
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    const-string p3, " (calling "

    .line 254
    .line 255
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    const/16 p1, 0x29

    .line 262
    .line 263
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-direct {p0, p1}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw p0

    .line 274
    :goto_4
    invoke-static {p1}, Lgj/j;->a(LEi/b;)Z

    .line 275
    .line 276
    .line 277
    move-result p3

    .line 278
    if-eqz p3, :cond_a

    .line 279
    .line 280
    new-instance p1, Lzi/l$a;

    .line 281
    .line 282
    sget-object p2, Lui/f;->d:Lui/f;

    .line 283
    .line 284
    new-array p3, v3, [Ljava/util/List;

    .line 285
    .line 286
    invoke-direct {p1, p2, p3, v0}, Lzi/l$a;-><init>(Lui/f;[Ljava/util/List;Ljava/lang/reflect/Method;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_13

    .line 290
    .line 291
    :cond_a
    instance-of p3, p2, Lzi/i$g$c;

    .line 292
    .line 293
    const-string v5, "getContainingDeclaration(...)"

    .line 294
    .line 295
    const/4 v6, -0x1

    .line 296
    if-eqz p3, :cond_b

    .line 297
    .line 298
    move-object p3, p2

    .line 299
    check-cast p3, Lzi/i$g$c;

    .line 300
    .line 301
    iget-boolean p3, p3, Lzi/i$g$c;->f:Z

    .line 302
    .line 303
    if-nez p3, :cond_b

    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_b
    instance-of p3, p2, Lzi/i$g$d;

    .line 307
    .line 308
    if-eqz p3, :cond_c

    .line 309
    .line 310
    goto :goto_6

    .line 311
    :cond_c
    instance-of p3, p1, LEi/j;

    .line 312
    .line 313
    if-eqz p3, :cond_e

    .line 314
    .line 315
    instance-of p3, p2, Lzi/g;

    .line 316
    .line 317
    if-eqz p3, :cond_d

    .line 318
    .line 319
    goto :goto_6

    .line 320
    :cond_d
    :goto_5
    move v6, v3

    .line 321
    goto :goto_6

    .line 322
    :cond_e
    invoke-interface {p1}, LEi/a;->L()LEi/X;

    .line 323
    .line 324
    .line 325
    move-result-object p3

    .line 326
    if-eqz p3, :cond_d

    .line 327
    .line 328
    instance-of p3, p2, Lzi/g;

    .line 329
    .line 330
    if-nez p3, :cond_d

    .line 331
    .line 332
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 333
    .line 334
    .line 335
    move-result-object p3

    .line 336
    invoke-static {p3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-static {p3}, Lgj/j;->f(LEi/k;)Z

    .line 340
    .line 341
    .line 342
    move-result p3

    .line 343
    if-eqz p3, :cond_f

    .line 344
    .line 345
    goto :goto_5

    .line 346
    :cond_f
    move v6, v4

    .line 347
    :goto_6
    instance-of p3, p2, Lzi/i$g$d;

    .line 348
    .line 349
    if-eqz p3, :cond_10

    .line 350
    .line 351
    move-object p3, p2

    .line 352
    check-cast p3, Lzi/i$g$d;

    .line 353
    .line 354
    iget-object p3, p3, Lzi/i$g$d;->f:[Ljava/lang/Object;

    .line 355
    .line 356
    array-length p3, p3

    .line 357
    neg-int p3, p3

    .line 358
    goto :goto_7

    .line 359
    :cond_10
    move p3, v6

    .line 360
    :goto_7
    invoke-interface {p2}, Lzi/h;->a()Ljava/lang/reflect/Member;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    new-instance v7, Ljava/util/ArrayList;

    .line 365
    .line 366
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 367
    .line 368
    .line 369
    invoke-interface {p1}, LEi/a;->O()LEi/X;

    .line 370
    .line 371
    .line 372
    move-result-object v8

    .line 373
    if-eqz v8, :cond_11

    .line 374
    .line 375
    invoke-interface {v8}, LEi/m0;->getType()Luj/z;

    .line 376
    .line 377
    .line 378
    move-result-object v8

    .line 379
    goto :goto_8

    .line 380
    :cond_11
    move-object v8, v2

    .line 381
    :goto_8
    if-eqz v8, :cond_12

    .line 382
    .line 383
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    goto/16 :goto_b

    .line 387
    .line 388
    :cond_12
    instance-of v8, p1, LEi/j;

    .line 389
    .line 390
    if-eqz v8, :cond_13

    .line 391
    .line 392
    move-object p2, p1

    .line 393
    check-cast p2, LEi/j;

    .line 394
    .line 395
    invoke-interface {p2}, LEi/j;->b0()LEi/e;

    .line 396
    .line 397
    .line 398
    move-result-object p2

    .line 399
    const-string v5, "getConstructedClass(...)"

    .line 400
    .line 401
    invoke-static {p2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-interface {p2}, LEi/i;->A()Z

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    if-eqz v5, :cond_17

    .line 409
    .line 410
    invoke-interface {p2}, LEi/k;->d()LEi/k;

    .line 411
    .line 412
    .line 413
    move-result-object p2

    .line 414
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 415
    .line 416
    invoke-static {p2, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    check-cast p2, LEi/e;

    .line 420
    .line 421
    invoke-interface {p2}, LEi/e;->m()Luj/H;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    invoke-virtual {v7, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    goto :goto_b

    .line 429
    :cond_13
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    instance-of v5, v8, LEi/e;

    .line 437
    .line 438
    if-eqz v5, :cond_17

    .line 439
    .line 440
    check-cast v8, LEi/e;

    .line 441
    .line 442
    invoke-static {v8}, Lgj/j;->f(LEi/k;)Z

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    if-eqz v5, :cond_17

    .line 447
    .line 448
    if-eqz p2, :cond_15

    .line 449
    .line 450
    invoke-interface {p2}, Ljava/lang/reflect/Member;->getDeclaringClass()Ljava/lang/Class;

    .line 451
    .line 452
    .line 453
    move-result-object p2

    .line 454
    if-nez p2, :cond_14

    .line 455
    .line 456
    move p2, v3

    .line 457
    goto :goto_9

    .line 458
    :cond_14
    invoke-static {p2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 459
    .line 460
    .line 461
    move-result-object p2

    .line 462
    invoke-interface {p2}, Lvi/d;->q()Z

    .line 463
    .line 464
    .line 465
    move-result p2

    .line 466
    xor-int/2addr p2, v4

    .line 467
    :goto_9
    if-ne p2, v4, :cond_15

    .line 468
    .line 469
    move p2, v4

    .line 470
    goto :goto_a

    .line 471
    :cond_15
    move p2, v3

    .line 472
    :goto_a
    if-eqz p2, :cond_16

    .line 473
    .line 474
    invoke-interface {v8}, LEi/e;->m()Luj/H;

    .line 475
    .line 476
    .line 477
    move-result-object p2

    .line 478
    const-string v5, "getDefaultType(...)"

    .line 479
    .line 480
    invoke-static {p2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    invoke-static {p2}, LD1/c;->t(Luj/z;)Luj/o0;

    .line 484
    .line 485
    .line 486
    move-result-object p2

    .line 487
    invoke-virtual {v7, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    goto :goto_b

    .line 491
    :cond_16
    invoke-interface {v8}, LEi/e;->m()Luj/H;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    invoke-virtual {v7, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    :cond_17
    :goto_b
    invoke-interface {p1}, LEi/a;->g()Ljava/util/List;

    .line 499
    .line 500
    .line 501
    move-result-object p2

    .line 502
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    check-cast p2, Ljava/lang/Iterable;

    .line 506
    .line 507
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 508
    .line 509
    .line 510
    move-result-object p2

    .line 511
    :goto_c
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 512
    .line 513
    .line 514
    move-result v1

    .line 515
    if-eqz v1, :cond_18

    .line 516
    .line 517
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    check-cast v1, LEi/n0;

    .line 522
    .line 523
    invoke-interface {v1}, LEi/m0;->getType()Luj/z;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    goto :goto_c

    .line 531
    :cond_18
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 532
    .line 533
    .line 534
    move-result-object p2

    .line 535
    move v1, v3

    .line 536
    :goto_d
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    if-eqz v5, :cond_1a

    .line 541
    .line 542
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v5

    .line 546
    check-cast v5, Luj/z;

    .line 547
    .line 548
    invoke-static {v5}, Luj/i0;->a(Luj/z;)Luj/H;

    .line 549
    .line 550
    .line 551
    move-result-object v5

    .line 552
    invoke-static {v5}, LFd/d;->i(Luj/H;)Ljava/util/ArrayList;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    if-eqz v5, :cond_19

    .line 557
    .line 558
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    goto :goto_e

    .line 563
    :cond_19
    move v5, v4

    .line 564
    :goto_e
    add-int/2addr v1, v5

    .line 565
    goto :goto_d

    .line 566
    :cond_1a
    iget-boolean p2, p0, Lzi/l;->a:Z

    .line 567
    .line 568
    if-eqz p2, :cond_1b

    .line 569
    .line 570
    add-int/lit8 p2, v1, 0x1f

    .line 571
    .line 572
    div-int/lit8 p2, p2, 0x20

    .line 573
    .line 574
    add-int/2addr p2, v4

    .line 575
    goto :goto_f

    .line 576
    :cond_1b
    move p2, v3

    .line 577
    :goto_f
    invoke-interface {p1}, LEi/v;->isSuspend()Z

    .line 578
    .line 579
    .line 580
    move-result v5

    .line 581
    add-int/2addr v5, p2

    .line 582
    add-int/2addr v1, p3

    .line 583
    add-int/2addr v1, v5

    .line 584
    iget-boolean p2, p0, Lzi/l;->a:Z

    .line 585
    .line 586
    invoke-static {p0}, LGj/r;->f(Lzi/h;)I

    .line 587
    .line 588
    .line 589
    move-result p3

    .line 590
    if-ne p3, v1, :cond_2a

    .line 591
    .line 592
    invoke-static {v6, v3}, Ljava/lang/Math;->max(II)I

    .line 593
    .line 594
    .line 595
    move-result p2

    .line 596
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 597
    .line 598
    .line 599
    move-result p3

    .line 600
    add-int/2addr p3, v6

    .line 601
    invoke-static {p2, p3}, Lui/j;->n(II)Lui/f;

    .line 602
    .line 603
    .line 604
    move-result-object p2

    .line 605
    new-array p3, v1, [Ljava/util/List;

    .line 606
    .line 607
    move v5, v3

    .line 608
    :goto_10
    if-ge v5, v1, :cond_1f

    .line 609
    .line 610
    iget v8, p2, Lui/d;->a:I

    .line 611
    .line 612
    iget v9, p2, Lui/d;->b:I

    .line 613
    .line 614
    if-gt v5, v9, :cond_1c

    .line 615
    .line 616
    if-gt v8, v5, :cond_1c

    .line 617
    .line 618
    move v8, v4

    .line 619
    goto :goto_11

    .line 620
    :cond_1c
    move v8, v3

    .line 621
    :goto_11
    if-eqz v8, :cond_1d

    .line 622
    .line 623
    sub-int v8, v5, v6

    .line 624
    .line 625
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v8

    .line 629
    check-cast v8, Luj/z;

    .line 630
    .line 631
    invoke-static {v8}, Luj/i0;->a(Luj/z;)Luj/H;

    .line 632
    .line 633
    .line 634
    move-result-object v8

    .line 635
    invoke-static {v8}, LFd/d;->i(Luj/H;)Ljava/util/ArrayList;

    .line 636
    .line 637
    .line 638
    move-result-object v9

    .line 639
    if-nez v9, :cond_1e

    .line 640
    .line 641
    invoke-static {v8}, LFd/d;->q(Luj/z;)Ljava/lang/Class;

    .line 642
    .line 643
    .line 644
    move-result-object v8

    .line 645
    if-eqz v8, :cond_1d

    .line 646
    .line 647
    invoke-static {v8, p1}, LFd/d;->h(Ljava/lang/Class;LEi/b;)Ljava/lang/reflect/Method;

    .line 648
    .line 649
    .line 650
    move-result-object v8

    .line 651
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 652
    .line 653
    .line 654
    move-result-object v9

    .line 655
    goto :goto_12

    .line 656
    :cond_1d
    move-object v9, v2

    .line 657
    :cond_1e
    :goto_12
    aput-object v9, p3, v5

    .line 658
    .line 659
    add-int/lit8 v5, v5, 0x1

    .line 660
    .line 661
    goto :goto_10

    .line 662
    :cond_1f
    new-instance p1, Lzi/l$a;

    .line 663
    .line 664
    invoke-direct {p1, p2, p3, v0}, Lzi/l$a;-><init>(Lui/f;[Ljava/util/List;Ljava/lang/reflect/Method;)V

    .line 665
    .line 666
    .line 667
    :goto_13
    iput-object p1, p0, Lzi/l;->d:Lzi/l$a;

    .line 668
    .line 669
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 670
    .line 671
    .line 672
    move-result-object p2

    .line 673
    iget-object p3, p0, Lzi/l;->b:Lzi/h;

    .line 674
    .line 675
    instance-of v0, p3, Lzi/i$g$d;

    .line 676
    .line 677
    if-eqz v0, :cond_20

    .line 678
    .line 679
    check-cast p3, Lzi/i$g$d;

    .line 680
    .line 681
    iget-object p3, p3, Lzi/i$g$d;->f:[Ljava/lang/Object;

    .line 682
    .line 683
    array-length p3, p3

    .line 684
    goto :goto_14

    .line 685
    :cond_20
    instance-of p3, p3, Lzi/i$g$c;

    .line 686
    .line 687
    if-eqz p3, :cond_21

    .line 688
    .line 689
    move p3, v4

    .line 690
    goto :goto_14

    .line 691
    :cond_21
    move p3, v3

    .line 692
    :goto_14
    if-lez p3, :cond_22

    .line 693
    .line 694
    invoke-static {v3, p3}, Lui/j;->n(II)Lui/f;

    .line 695
    .line 696
    .line 697
    move-result-object v0

    .line 698
    invoke-virtual {p2, v0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 699
    .line 700
    .line 701
    :cond_22
    iget-object p1, p1, Lzi/l$a;->b:[Ljava/util/List;

    .line 702
    .line 703
    array-length v0, p1

    .line 704
    move v1, v3

    .line 705
    :goto_15
    if-ge v1, v0, :cond_24

    .line 706
    .line 707
    aget-object v2, p1, v1

    .line 708
    .line 709
    if-eqz v2, :cond_23

    .line 710
    .line 711
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 712
    .line 713
    .line 714
    move-result v2

    .line 715
    goto :goto_16

    .line 716
    :cond_23
    move v2, v4

    .line 717
    :goto_16
    add-int/2addr v2, p3

    .line 718
    invoke-static {p3, v2}, Lui/j;->n(II)Lui/f;

    .line 719
    .line 720
    .line 721
    move-result-object p3

    .line 722
    invoke-virtual {p2, p3}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 723
    .line 724
    .line 725
    add-int/lit8 v1, v1, 0x1

    .line 726
    .line 727
    move p3, v2

    .line 728
    goto :goto_15

    .line 729
    :cond_24
    invoke-static {p2}, LBd/c;->d(Lci/b;)Lci/b;

    .line 730
    .line 731
    .line 732
    move-result-object p1

    .line 733
    new-array p2, v3, [Lui/f;

    .line 734
    .line 735
    invoke-virtual {p1, p2}, Lci/b;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    move-result-object p1

    .line 739
    check-cast p1, [Lui/f;

    .line 740
    .line 741
    iput-object p1, p0, Lzi/l;->e:[Lui/f;

    .line 742
    .line 743
    iget-object p1, p0, Lzi/l;->d:Lzi/l$a;

    .line 744
    .line 745
    iget-object p1, p1, Lzi/l$a;->a:Lui/f;

    .line 746
    .line 747
    instance-of p2, p1, Ljava/util/Collection;

    .line 748
    .line 749
    if-eqz p2, :cond_25

    .line 750
    .line 751
    move-object p2, p1

    .line 752
    check-cast p2, Ljava/util/Collection;

    .line 753
    .line 754
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 755
    .line 756
    .line 757
    move-result p2

    .line 758
    if-eqz p2, :cond_25

    .line 759
    .line 760
    goto :goto_18

    .line 761
    :cond_25
    invoke-virtual {p1}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 762
    .line 763
    .line 764
    move-result-object p1

    .line 765
    :cond_26
    move-object p2, p1

    .line 766
    check-cast p2, Lui/e;

    .line 767
    .line 768
    iget-boolean p2, p2, Lui/e;->c:Z

    .line 769
    .line 770
    if-eqz p2, :cond_29

    .line 771
    .line 772
    move-object p2, p1

    .line 773
    check-cast p2, Lbi/D;

    .line 774
    .line 775
    invoke-virtual {p2}, Lbi/D;->a()I

    .line 776
    .line 777
    .line 778
    move-result p2

    .line 779
    iget-object p3, p0, Lzi/l;->d:Lzi/l$a;

    .line 780
    .line 781
    iget-object p3, p3, Lzi/l$a;->b:[Ljava/util/List;

    .line 782
    .line 783
    aget-object p2, p3, p2

    .line 784
    .line 785
    if-nez p2, :cond_28

    .line 786
    .line 787
    :cond_27
    move p2, v3

    .line 788
    goto :goto_17

    .line 789
    :cond_28
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 790
    .line 791
    .line 792
    move-result p2

    .line 793
    if-le p2, v4, :cond_27

    .line 794
    .line 795
    move p2, v4

    .line 796
    :goto_17
    if-eqz p2, :cond_26

    .line 797
    .line 798
    move v3, v4

    .line 799
    :cond_29
    :goto_18
    iput-boolean v3, p0, Lzi/l;->f:Z

    .line 800
    .line 801
    return-void

    .line 802
    :cond_2a
    new-instance p3, Lyi/h0;

    .line 803
    .line 804
    new-instance v0, Ljava/lang/StringBuilder;

    .line 805
    .line 806
    const-string v2, "Inconsistent number of parameters in the descriptor and Java reflection object: "

    .line 807
    .line 808
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 809
    .line 810
    .line 811
    invoke-static {p0}, LGj/r;->f(Lzi/h;)I

    .line 812
    .line 813
    .line 814
    move-result v2

    .line 815
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 816
    .line 817
    .line 818
    const-string v2, " != "

    .line 819
    .line 820
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 821
    .line 822
    .line 823
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 824
    .line 825
    .line 826
    const-string v1, "\nCalling: "

    .line 827
    .line 828
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 829
    .line 830
    .line 831
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 832
    .line 833
    .line 834
    const-string p1, "\nParameter types: "

    .line 835
    .line 836
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 837
    .line 838
    .line 839
    iget-object p0, p0, Lzi/l;->b:Lzi/h;

    .line 840
    .line 841
    invoke-interface {p0}, Lzi/h;->b()Ljava/util/List;

    .line 842
    .line 843
    .line 844
    move-result-object p0

    .line 845
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 846
    .line 847
    .line 848
    const-string p0, ")\nDefault: "

    .line 849
    .line 850
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 851
    .line 852
    .line 853
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object p0

    .line 860
    invoke-direct {p3, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    throw p3
.end method


# virtual methods
.method public final a()Ljava/lang/reflect/Member;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TM;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lzi/l;->c:Ljava/lang/reflect/Member;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/reflect/Type;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lzi/l;->b:Lzi/h;

    .line 2
    .line 3
    invoke-interface {p0}, Lzi/h;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lzi/l;->b:Lzi/h;

    .line 2
    .line 3
    instance-of p0, p0, Lzi/i$g$a;

    .line 4
    .line 5
    return p0
.end method

.method public final call([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const-string v0, "args"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lzi/l;->d:Lzi/l$a;

    .line 7
    .line 8
    iget-object v1, v0, Lzi/l$a;->a:Lui/f;

    .line 9
    .line 10
    iget-object v2, v0, Lzi/l$a;->b:[Ljava/util/List;

    .line 11
    .line 12
    invoke-virtual {v1}, Lui/f;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_8

    .line 20
    .line 21
    :cond_0
    iget-boolean v3, p0, Lzi/l;->f:Z

    .line 22
    .line 23
    const-string v5, "getReturnType(...)"

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    iget v7, v1, Lui/d;->b:I

    .line 27
    .line 28
    iget v1, v1, Lui/d;->a:I

    .line 29
    .line 30
    if-eqz v3, :cond_7

    .line 31
    .line 32
    array-length v3, p1

    .line 33
    new-instance v8, Lci/b;

    .line 34
    .line 35
    invoke-direct {v8, v3}, Lci/b;-><init>(I)V

    .line 36
    .line 37
    .line 38
    move v3, v6

    .line 39
    :goto_0
    if-ge v3, v1, :cond_1

    .line 40
    .line 41
    aget-object v9, p1, v3

    .line 42
    .line 43
    invoke-virtual {v8, v9}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    if-gt v1, v7, :cond_5

    .line 50
    .line 51
    :goto_1
    aget-object v3, v2, v1

    .line 52
    .line 53
    aget-object v9, p1, v1

    .line 54
    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    check-cast v3, Ljava/lang/Iterable;

    .line 58
    .line 59
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    if-eqz v10, :cond_4

    .line 68
    .line 69
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    check-cast v10, Ljava/lang/reflect/Method;

    .line 74
    .line 75
    if-eqz v9, :cond_2

    .line 76
    .line 77
    new-array v11, v6, [Ljava/lang/Object;

    .line 78
    .line 79
    invoke-virtual {v10, v9, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    goto :goto_3

    .line 84
    :cond_2
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    invoke-static {v10, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v10}, Lyi/p0;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    :goto_3
    invoke-virtual {v8, v10}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    invoke-virtual {v8, v9}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_4
    if-eq v1, v7, :cond_5

    .line 103
    .line 104
    add-int/lit8 v1, v1, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 108
    .line 109
    array-length v1, p1

    .line 110
    add-int/lit8 v1, v1, -0x1

    .line 111
    .line 112
    if-gt v7, v1, :cond_6

    .line 113
    .line 114
    :goto_4
    aget-object v2, p1, v7

    .line 115
    .line 116
    invoke-virtual {v8, v2}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    if-eq v7, v1, :cond_6

    .line 120
    .line 121
    add-int/lit8 v7, v7, 0x1

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_6
    invoke-static {v8}, LBd/c;->d(Lci/b;)Lci/b;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-array v1, v6, [Ljava/lang/Object;

    .line 129
    .line 130
    invoke-virtual {p1, v1}, Lci/b;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    goto :goto_8

    .line 135
    :cond_7
    array-length v3, p1

    .line 136
    new-array v8, v3, [Ljava/lang/Object;

    .line 137
    .line 138
    move v9, v6

    .line 139
    :goto_5
    if-ge v9, v3, :cond_c

    .line 140
    .line 141
    if-gt v9, v7, :cond_b

    .line 142
    .line 143
    if-gt v1, v9, :cond_b

    .line 144
    .line 145
    aget-object v10, v2, v9

    .line 146
    .line 147
    if-eqz v10, :cond_8

    .line 148
    .line 149
    invoke-static {v10}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    check-cast v10, Ljava/lang/reflect/Method;

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_8
    move-object v10, v4

    .line 157
    :goto_6
    aget-object v11, p1, v9

    .line 158
    .line 159
    if-nez v10, :cond_9

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_9
    if-eqz v11, :cond_a

    .line 163
    .line 164
    new-array v12, v6, [Ljava/lang/Object;

    .line 165
    .line 166
    invoke-virtual {v10, v11, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    goto :goto_7

    .line 171
    :cond_a
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    invoke-static {v10, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v10}, Lyi/p0;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    goto :goto_7

    .line 183
    :cond_b
    aget-object v11, p1, v9

    .line 184
    .line 185
    :goto_7
    aput-object v11, v8, v9

    .line 186
    .line 187
    add-int/lit8 v9, v9, 0x1

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_c
    move-object p1, v8

    .line 191
    :goto_8
    iget-object p0, p0, Lzi/l;->b:Lzi/h;

    .line 192
    .line 193
    invoke-interface {p0, p1}, Lzi/h;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 198
    .line 199
    if-ne p0, p1, :cond_d

    .line 200
    .line 201
    goto :goto_9

    .line 202
    :cond_d
    iget-object p1, v0, Lzi/l$a;->c:Ljava/lang/reflect/Method;

    .line 203
    .line 204
    if-eqz p1, :cond_f

    .line 205
    .line 206
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p1, v4, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    if-nez p1, :cond_e

    .line 215
    .line 216
    goto :goto_9

    .line 217
    :cond_e
    return-object p1

    .line 218
    :cond_f
    :goto_9
    return-object p0
.end method

.method public final d(I)Lui/f;
    .locals 2

    .line 1
    iget-object p0, p0, Lzi/l;->e:[Lui/f;

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    array-length v0, p0

    .line 6
    if-ge p1, v0, :cond_0

    .line 7
    .line 8
    aget-object p0, p0, p1

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    array-length v0, p0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    new-instance p0, Lui/f;

    .line 16
    .line 17
    invoke-direct {p0, p1, p1, v1}, Lui/d;-><init>(III)V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    array-length v0, p0

    .line 22
    sub-int/2addr p1, v0

    .line 23
    invoke-static {p0}, Lbi/n;->c0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lui/f;

    .line 28
    .line 29
    iget p0, p0, Lui/d;->b:I

    .line 30
    .line 31
    add-int/2addr p0, v1

    .line 32
    add-int/2addr p0, p1

    .line 33
    new-instance p1, Lui/f;

    .line 34
    .line 35
    invoke-direct {p1, p0, p0, v1}, Lui/d;-><init>(III)V

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public final getReturnType()Ljava/lang/reflect/Type;
    .locals 0

    .line 1
    iget-object p0, p0, Lzi/l;->b:Lzi/h;

    .line 2
    .line 3
    invoke-interface {p0}, Lzi/h;->getReturnType()Ljava/lang/reflect/Type;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
