.class public final Lxd/f;
.super Lxd/b;
.source "MusicApp"


# static fields
.field public static final c:Lxd/f;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lxd/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lxd/f;->c:Lxd/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(Lod/w;Lud/p;Lxd/j;ZLud/g;)Lxd/c;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v13, p3

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    invoke-virtual {v4}, Lde/f;->V0()Lod/g;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    new-instance v5, Lod/c$a;

    .line 16
    .line 17
    invoke-virtual {v3}, Lud/p;->w()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, Lud/p;->s()Lod/q;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    invoke-direct {v5, v6, v4, v7}, Lod/c$a;-><init>(Lod/g;Lud/g;Lod/q;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v1, v4}, Lxd/b;->g(Lod/w;Lde/f;)Lod/l;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    instance-of v8, v7, Lxd/l;

    .line 32
    .line 33
    if-eqz v8, :cond_0

    .line 34
    .line 35
    move-object v8, v7

    .line 36
    check-cast v8, Lxd/l;

    .line 37
    .line 38
    invoke-interface {v8, v1}, Lxd/l;->b(Lod/w;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {v1, v7, v5}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v6}, Lod/g;->x1()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    const/4 v8, 0x0

    .line 50
    iget-object v9, v1, Lod/w;->a:Lod/u;

    .line 51
    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    invoke-virtual {v6}, Lde/f;->Y0()Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    move-object v5, v8

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    invoke-virtual {v6}, Lod/g;->l1()Lod/g;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v9}, Lqd/f;->c()Lod/a;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {v10, v9, v4, v6}, Lod/a;->u(Lqd/f;Lud/g;Lod/g;)Lvd/c;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    if-nez v10, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0, v9, v5}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    goto :goto_1

    .line 82
    :cond_3
    iget-object v11, v9, Lqd/g;->e:Lwd/h;

    .line 83
    .line 84
    invoke-virtual {v11, v9, v4, v5}, Lwd/h;->e(Lqd/f;Lud/g;Lod/g;)Ljava/util/ArrayList;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    invoke-interface {v10, v9, v5, v11}, Lvd/c;->a(Lod/u;Lod/g;Ljava/util/ArrayList;)Lwd/l;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    :goto_1
    invoke-virtual {v9}, Lqd/f;->c()Lod/a;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    invoke-virtual {v10, v9, v4, v6}, Lod/a;->A(Lqd/f;Lud/g;Lod/g;)Lvd/c;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    if-nez v10, :cond_4

    .line 101
    .line 102
    invoke-virtual {v0, v9, v6}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    iget-object v0, v9, Lqd/g;->e:Lwd/h;

    .line 108
    .line 109
    invoke-virtual {v0, v9, v4, v6}, Lwd/h;->e(Lqd/f;Lud/g;Lod/g;)Ljava/util/ArrayList;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-interface {v10, v9, v6, v0}, Lvd/c;->a(Lod/u;Lod/g;Ljava/util/ArrayList;)Lwd/l;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :goto_2
    iget-object v10, v13, Lxd/j;->b:Lud/n;

    .line 118
    .line 119
    const/4 v11, 0x0

    .line 120
    move/from16 v12, p4

    .line 121
    .line 122
    :try_start_0
    invoke-virtual {v13, v4, v12, v6}, Lxd/j;->a(Lud/g;ZLod/g;)Lod/g;

    .line 123
    .line 124
    .line 125
    move-result-object v12
    :try_end_0
    .catch Lod/i; {:try_start_0 .. :try_end_0} :catch_2

    .line 126
    if-eqz v5, :cond_7

    .line 127
    .line 128
    if-nez v12, :cond_5

    .line 129
    .line 130
    move-object v12, v6

    .line 131
    :cond_5
    invoke-virtual {v12}, Lod/g;->l1()Lod/g;

    .line 132
    .line 133
    .line 134
    move-result-object v14

    .line 135
    if-eqz v14, :cond_6

    .line 136
    .line 137
    invoke-virtual {v12, v5}, Lod/g;->C1(Lvd/d;)Lod/g;

    .line 138
    .line 139
    .line 140
    move-result-object v12

    .line 141
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    const-string v2, "serialization type "

    .line 148
    .line 149
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v2, " has no content"

    .line 156
    .line 157
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    new-array v2, v11, [Ljava/lang/Object;

    .line 165
    .line 166
    invoke-virtual {v1, v10, v3, v0, v2}, Lod/w;->v(Lud/n;Lud/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    throw v8

    .line 170
    :cond_7
    :goto_3
    if-nez v12, :cond_8

    .line 171
    .line 172
    move-object v5, v6

    .line 173
    goto :goto_4

    .line 174
    :cond_8
    move-object v5, v12

    .line 175
    :goto_4
    invoke-virtual {v3}, Lud/p;->o()Lud/g;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    if-eqz v14, :cond_28

    .line 180
    .line 181
    invoke-virtual {v14}, Lde/f;->T0()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    iget-object v15, v5, Lod/g;->b:Ljava/lang/Class;

    .line 186
    .line 187
    iget-object v11, v13, Lxd/j;->a:Lod/u;

    .line 188
    .line 189
    invoke-virtual {v11, v15}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 190
    .line 191
    .line 192
    move-result-object v15

    .line 193
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v11, v14}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 197
    .line 198
    .line 199
    move-result-object v14

    .line 200
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    iget-object v14, v13, Lxd/j;->e:Lhd/p$b;

    .line 204
    .line 205
    filled-new-array {v14, v8, v8}, [Lhd/p$b;

    .line 206
    .line 207
    .line 208
    move-result-object v14

    .line 209
    sget-object v15, Lhd/p$b;->e:Lhd/p$b;

    .line 210
    .line 211
    move-object/from16 v16, v8

    .line 212
    .line 213
    const/4 v15, 0x0

    .line 214
    const/16 v17, 0x1

    .line 215
    .line 216
    :goto_5
    const/4 v2, 0x3

    .line 217
    if-ge v15, v2, :cond_b

    .line 218
    .line 219
    aget-object v2, v14, v15

    .line 220
    .line 221
    if-eqz v2, :cond_a

    .line 222
    .line 223
    if-nez v8, :cond_9

    .line 224
    .line 225
    :goto_6
    move-object v8, v2

    .line 226
    goto :goto_7

    .line 227
    :cond_9
    invoke-virtual {v8, v2}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    goto :goto_6

    .line 232
    :cond_a
    :goto_7
    add-int/lit8 v15, v15, 0x1

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_b
    invoke-virtual {v3}, Lud/p;->e()Lhd/p$b;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    invoke-virtual {v8, v14}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    sget-object v14, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 244
    .line 245
    iget-object v15, v8, Lhd/p$b;->a:Lhd/p$a;

    .line 246
    .line 247
    if-ne v15, v14, :cond_c

    .line 248
    .line 249
    sget-object v15, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 250
    .line 251
    :cond_c
    sget-object v14, Lxd/j$a;->a:[I

    .line 252
    .line 253
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 254
    .line 255
    .line 256
    move-result v15

    .line 257
    aget v14, v14, v15

    .line 258
    .line 259
    iget-object v15, v10, Lud/n;->c:Lqd/f;

    .line 260
    .line 261
    iget-object v2, v10, Lud/n;->e:Lud/a;

    .line 262
    .line 263
    move-object/from16 v18, v0

    .line 264
    .line 265
    move/from16 v0, v17

    .line 266
    .line 267
    if-eq v14, v0, :cond_14

    .line 268
    .line 269
    const/4 v0, 0x2

    .line 270
    if-eq v14, v0, :cond_12

    .line 271
    .line 272
    const/4 v0, 0x3

    .line 273
    if-eq v14, v0, :cond_11

    .line 274
    .line 275
    const/4 v0, 0x4

    .line 276
    if-eq v14, v0, :cond_f

    .line 277
    .line 278
    const/4 v0, 0x5

    .line 279
    if-eq v14, v0, :cond_d

    .line 280
    .line 281
    const/4 v0, 0x0

    .line 282
    goto :goto_8

    .line 283
    :cond_d
    const/4 v0, 0x1

    .line 284
    :goto_8
    invoke-virtual {v5}, Lod/g;->x1()Z

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    if-eqz v5, :cond_e

    .line 289
    .line 290
    sget-object v5, Lod/v;->WRITE_EMPTY_JSON_ARRAYS:Lod/v;

    .line 291
    .line 292
    invoke-virtual {v11, v5}, Lod/u;->j(Lod/v;)Z

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    if-nez v5, :cond_e

    .line 297
    .line 298
    sget-object v5, Lxd/c;->U:Lhd/p$a;

    .line 299
    .line 300
    :goto_9
    move-object v11, v5

    .line 301
    goto/16 :goto_13

    .line 302
    .line 303
    :cond_e
    move-object/from16 v11, v16

    .line 304
    .line 305
    goto/16 :goto_13

    .line 306
    .line 307
    :cond_f
    iget-object v0, v8, Lhd/p$b;->c:Ljava/lang/Class;

    .line 308
    .line 309
    invoke-virtual {v1, v0}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    if-nez v5, :cond_10

    .line 314
    .line 315
    :goto_a
    move-object v11, v5

    .line 316
    :goto_b
    const/4 v0, 0x1

    .line 317
    goto/16 :goto_13

    .line 318
    .line 319
    :cond_10
    invoke-virtual {v1, v5}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    goto :goto_9

    .line 324
    :cond_11
    sget-object v5, Lxd/c;->U:Lhd/p$a;

    .line 325
    .line 326
    goto :goto_a

    .line 327
    :cond_12
    invoke-virtual {v5}, Lde/f;->Y0()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_13

    .line 332
    .line 333
    sget-object v5, Lxd/c;->U:Lhd/p$a;

    .line 334
    .line 335
    goto :goto_a

    .line 336
    :cond_13
    move-object/from16 v11, v16

    .line 337
    .line 338
    goto :goto_b

    .line 339
    :cond_14
    iget-boolean v0, v13, Lxd/j;->f:Z

    .line 340
    .line 341
    if-eqz v0, :cond_1f

    .line 342
    .line 343
    iget-object v0, v13, Lxd/j;->d:Ljava/lang/Object;

    .line 344
    .line 345
    if-nez v0, :cond_1a

    .line 346
    .line 347
    sget-object v0, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 348
    .line 349
    invoke-virtual {v11, v0}, Lqd/f;->g(Lod/n;)Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    invoke-virtual {v2}, Lud/a;->h1()Lud/a$a;

    .line 354
    .line 355
    .line 356
    move-result-object v8

    .line 357
    iget-object v8, v8, Lud/a$a;->a:Lud/c;

    .line 358
    .line 359
    if-nez v8, :cond_15

    .line 360
    .line 361
    move-object/from16 v0, v16

    .line 362
    .line 363
    goto :goto_c

    .line 364
    :cond_15
    if-eqz v0, :cond_16

    .line 365
    .line 366
    sget-object v0, Lod/n;->OVERRIDE_PUBLIC_ACCESS_MODIFIERS:Lod/n;

    .line 367
    .line 368
    invoke-virtual {v15, v0}, Lqd/f;->g(Lod/n;)Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    invoke-virtual {v8}, Lud/c;->j1()Ljava/lang/reflect/Member;

    .line 373
    .line 374
    .line 375
    move-result-object v14

    .line 376
    if-eqz v14, :cond_16

    .line 377
    .line 378
    invoke-static {v14, v0}, LBd/g;->c(Ljava/lang/reflect/Member;Z)V

    .line 379
    .line 380
    .line 381
    :cond_16
    :try_start_1
    iget-object v0, v8, Lud/c;->e:Ljava/lang/reflect/Constructor;

    .line 382
    .line 383
    const/4 v8, 0x0

    .line 384
    new-array v14, v8, [Ljava/lang/Object;

    .line 385
    .line 386
    invoke-virtual {v0, v14}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 390
    :goto_c
    if-nez v0, :cond_17

    .line 391
    .line 392
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 393
    .line 394
    :cond_17
    iput-object v0, v13, Lxd/j;->d:Ljava/lang/Object;

    .line 395
    .line 396
    goto :goto_e

    .line 397
    :catch_0
    move-exception v0

    .line 398
    :goto_d
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    if-eqz v1, :cond_18

    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    goto :goto_d

    .line 409
    :cond_18
    sget-object v1, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 410
    .line 411
    instance-of v1, v0, Ljava/lang/Error;

    .line 412
    .line 413
    if-nez v1, :cond_19

    .line 414
    .line 415
    invoke-static {v0}, LBd/g;->q(Ljava/lang/Throwable;)V

    .line 416
    .line 417
    .line 418
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 419
    .line 420
    new-instance v3, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    const-string v4, "Failed to instantiate bean of type "

    .line 423
    .line 424
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    iget-object v2, v2, Lud/a;->c:Ljava/lang/Class;

    .line 428
    .line 429
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v2

    .line 433
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    const-string v2, ": ("

    .line 437
    .line 438
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    const-string v2, ") "

    .line 453
    .line 454
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-static {v0}, LBd/g;->f(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 469
    .line 470
    .line 471
    throw v1

    .line 472
    :cond_19
    check-cast v0, Ljava/lang/Error;

    .line 473
    .line 474
    throw v0

    .line 475
    :cond_1a
    :goto_e
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 476
    .line 477
    if-ne v0, v8, :cond_1b

    .line 478
    .line 479
    move-object/from16 v8, v16

    .line 480
    .line 481
    goto :goto_f

    .line 482
    :cond_1b
    iget-object v0, v13, Lxd/j;->d:Ljava/lang/Object;

    .line 483
    .line 484
    move-object v8, v0

    .line 485
    :goto_f
    if-eqz v8, :cond_1f

    .line 486
    .line 487
    sget-object v0, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 488
    .line 489
    invoke-virtual {v9, v0}, Lqd/f;->g(Lod/n;)Z

    .line 490
    .line 491
    .line 492
    move-result v0

    .line 493
    if-eqz v0, :cond_1c

    .line 494
    .line 495
    sget-object v0, Lod/n;->OVERRIDE_PUBLIC_ACCESS_MODIFIERS:Lod/n;

    .line 496
    .line 497
    invoke-virtual {v11, v0}, Lqd/f;->g(Lod/n;)Z

    .line 498
    .line 499
    .line 500
    move-result v0

    .line 501
    invoke-virtual {v4}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    if-eqz v5, :cond_1c

    .line 506
    .line 507
    invoke-static {v5, v0}, LBd/g;->c(Ljava/lang/reflect/Member;Z)V

    .line 508
    .line 509
    .line 510
    :cond_1c
    :try_start_2
    invoke-virtual {v4, v8}, Lud/g;->k1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 514
    const/4 v11, 0x0

    .line 515
    :goto_10
    move-object v5, v0

    .line 516
    goto :goto_12

    .line 517
    :catch_1
    move-exception v0

    .line 518
    invoke-virtual {v3}, Lud/p;->t()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    :goto_11
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    if-eqz v2, :cond_1d

    .line 527
    .line 528
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    goto :goto_11

    .line 533
    :cond_1d
    sget-object v2, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 534
    .line 535
    instance-of v2, v0, Ljava/lang/Error;

    .line 536
    .line 537
    if-nez v2, :cond_1e

    .line 538
    .line 539
    invoke-static {v0}, LBd/g;->q(Ljava/lang/Throwable;)V

    .line 540
    .line 541
    .line 542
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 543
    .line 544
    const-string v2, "Failed to get property \'"

    .line 545
    .line 546
    const-string v3, "\' of default "

    .line 547
    .line 548
    invoke-static {v2, v1, v3}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    move-result-object v1

    .line 552
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 553
    .line 554
    .line 555
    move-result-object v2

    .line 556
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    const-string v2, " instance"

    .line 564
    .line 565
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v1

    .line 572
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    throw v0

    .line 576
    :cond_1e
    check-cast v0, Ljava/lang/Error;

    .line 577
    .line 578
    throw v0

    .line 579
    :cond_1f
    invoke-static {v5}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    const/4 v11, 0x1

    .line 584
    goto :goto_10

    .line 585
    :goto_12
    if-nez v5, :cond_20

    .line 586
    .line 587
    goto/16 :goto_a

    .line 588
    .line 589
    :cond_20
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 594
    .line 595
    .line 596
    move-result v0

    .line 597
    if-eqz v0, :cond_21

    .line 598
    .line 599
    invoke-static {v5}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 600
    .line 601
    .line 602
    move-result-object v5

    .line 603
    :cond_21
    move v0, v11

    .line 604
    goto/16 :goto_9

    .line 605
    .line 606
    :goto_13
    invoke-virtual {v3}, Lud/p;->n()[Ljava/lang/Class;

    .line 607
    .line 608
    .line 609
    move-result-object v5

    .line 610
    if-nez v5, :cond_25

    .line 611
    .line 612
    iget-boolean v5, v10, Lud/n;->g:Z

    .line 613
    .line 614
    if-nez v5, :cond_24

    .line 615
    .line 616
    const/4 v5, 0x1

    .line 617
    iput-boolean v5, v10, Lud/n;->g:Z

    .line 618
    .line 619
    iget-object v5, v10, Lud/n;->d:Lod/a;

    .line 620
    .line 621
    if-nez v5, :cond_22

    .line 622
    .line 623
    move-object/from16 v8, v16

    .line 624
    .line 625
    goto :goto_14

    .line 626
    :cond_22
    invoke-virtual {v5, v2}, Lod/a;->O(Lde/f;)[Ljava/lang/Class;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    :goto_14
    if-nez v8, :cond_23

    .line 631
    .line 632
    sget-object v5, Lod/n;->DEFAULT_VIEW_INCLUSION:Lod/n;

    .line 633
    .line 634
    invoke-virtual {v15, v5}, Lqd/f;->g(Lod/n;)Z

    .line 635
    .line 636
    .line 637
    move-result v5

    .line 638
    if-nez v5, :cond_23

    .line 639
    .line 640
    sget-object v8, Lud/n;->j:[Ljava/lang/Class;

    .line 641
    .line 642
    :cond_23
    iput-object v8, v10, Lud/n;->f:[Ljava/lang/Class;

    .line 643
    .line 644
    :cond_24
    iget-object v5, v10, Lud/n;->f:[Ljava/lang/Class;

    .line 645
    .line 646
    :cond_25
    new-instance v8, Lxd/c;

    .line 647
    .line 648
    iget-object v2, v2, Lud/a;->k:LBd/a;

    .line 649
    .line 650
    move v10, v0

    .line 651
    move-object v9, v12

    .line 652
    move-object v12, v5

    .line 653
    move-object v5, v2

    .line 654
    move-object v2, v8

    .line 655
    move-object/from16 v8, v18

    .line 656
    .line 657
    invoke-direct/range {v2 .. v12}, Lxd/c;-><init>(Lud/p;Lud/g;LBd/a;Lod/g;Lod/l;Lvd/d;Lod/g;ZLjava/lang/Object;[Ljava/lang/Class;)V

    .line 658
    .line 659
    .line 660
    iget-object v0, v13, Lxd/j;->c:Lod/a;

    .line 661
    .line 662
    invoke-virtual {v0, v4}, Lod/a;->q(Lud/g;)Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    if-eqz v3, :cond_26

    .line 667
    .line 668
    invoke-virtual {v1, v4, v3}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 669
    .line 670
    .line 671
    move-result-object v1

    .line 672
    invoke-virtual {v2, v1}, Lxd/c;->f(Lod/l;)V

    .line 673
    .line 674
    .line 675
    :cond_26
    invoke-virtual {v0, v4}, Lod/a;->N(Lud/g;)LBd/n;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    if-eqz v0, :cond_27

    .line 680
    .line 681
    new-instance v1, Lyd/r;

    .line 682
    .line 683
    invoke-direct {v1, v2, v0}, Lyd/r;-><init>(Lxd/c;LBd/n;)V

    .line 684
    .line 685
    .line 686
    return-object v1

    .line 687
    :cond_27
    return-object v2

    .line 688
    :cond_28
    move-object/from16 v16, v8

    .line 689
    .line 690
    const-string v0, "could not determine property type"

    .line 691
    .line 692
    const/4 v8, 0x0

    .line 693
    new-array v2, v8, [Ljava/lang/Object;

    .line 694
    .line 695
    invoke-virtual {v1, v10, v3, v0, v2}, Lod/w;->v(Lud/n;Lud/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 696
    .line 697
    .line 698
    throw v16

    .line 699
    :catch_2
    move-exception v0

    .line 700
    move-object/from16 v16, v8

    .line 701
    .line 702
    move v8, v11

    .line 703
    invoke-static {v0}, LBd/g;->f(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v0

    .line 707
    new-array v2, v8, [Ljava/lang/Object;

    .line 708
    .line 709
    invoke-virtual {v1, v10, v3, v0, v2}, Lod/w;->v(Lud/n;Lud/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 710
    .line 711
    .line 712
    throw v16
.end method

.method public final j(Lod/w;Lod/g;Lud/n;Z)Lod/l;
    .locals 35
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    move-object/from16 v7, p3

    .line 8
    .line 9
    const-class v2, Ljava/util/TimeZone;

    .line 10
    .line 11
    const-class v3, Ljava/net/InetSocketAddress;

    .line 12
    .line 13
    const-class v4, Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    invoke-virtual {v6}, Lod/g;->x1()Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    iget-object v11, v1, Lod/w;->a:Lod/u;

    .line 20
    .line 21
    iget-object v12, v7, Lud/n;->e:Lud/a;

    .line 22
    .line 23
    const-class v13, Ljava/util/Map;

    .line 24
    .line 25
    if-eqz v5, :cond_37

    .line 26
    .line 27
    if-nez p4, :cond_0

    .line 28
    .line 29
    invoke-static {v11, v7}, Lxd/b;->h(Lod/u;Lud/n;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move/from16 v5, p4

    .line 35
    .line 36
    :goto_0
    if-nez v5, :cond_2

    .line 37
    .line 38
    iget-boolean v10, v6, Lod/g;->f:Z

    .line 39
    .line 40
    if-eqz v10, :cond_2

    .line 41
    .line 42
    invoke-virtual {v6}, Lod/g;->x1()Z

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    if-eqz v10, :cond_1

    .line 47
    .line 48
    invoke-virtual {v6}, Lod/g;->l1()Lod/g;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    invoke-virtual {v10}, Lod/g;->y1()Z

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    if-nez v10, :cond_2

    .line 57
    .line 58
    :cond_1
    const/4 v10, 0x1

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move v10, v5

    .line 61
    :goto_1
    invoke-virtual {v6}, Lod/g;->l1()Lod/g;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    invoke-virtual {v0, v11, v14}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 66
    .line 67
    .line 68
    move-result-object v22

    .line 69
    if-eqz v22, :cond_3

    .line 70
    .line 71
    const/16 v21, 0x0

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    move/from16 v21, v10

    .line 75
    .line 76
    :goto_2
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    invoke-virtual {v10, v12}, Lod/a;->c(Lde/f;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v10

    .line 84
    if-eqz v10, :cond_4

    .line 85
    .line 86
    invoke-virtual {v1, v12, v10}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    move-object/from16 v24, v10

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    const/16 v24, 0x0

    .line 94
    .line 95
    :goto_3
    invoke-virtual {v6}, Lod/g;->z1()Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-eqz v10, :cond_1e

    .line 100
    .line 101
    move-object v10, v6

    .line 102
    check-cast v10, LAd/f;

    .line 103
    .line 104
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 105
    .line 106
    .line 107
    move-result-object v14

    .line 108
    invoke-virtual {v14, v12}, Lod/a;->l(Lde/f;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v14

    .line 112
    if-eqz v14, :cond_5

    .line 113
    .line 114
    invoke-virtual {v1, v12, v14}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 115
    .line 116
    .line 117
    move-result-object v14

    .line 118
    move-object/from16 v23, v14

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_5
    const/16 v23, 0x0

    .line 122
    .line 123
    :goto_4
    iget-object v14, v10, Lod/g;->b:Ljava/lang/Class;

    .line 124
    .line 125
    invoke-virtual {v13, v14}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 126
    .line 127
    .line 128
    move-result v14

    .line 129
    if-eqz v14, :cond_1a

    .line 130
    .line 131
    check-cast v10, LAd/g;

    .line 132
    .line 133
    invoke-virtual {v7}, Lud/n;->b()Lhd/i$d;

    .line 134
    .line 135
    .line 136
    move-result-object v14

    .line 137
    if-eqz v14, :cond_7

    .line 138
    .line 139
    sget-object v15, Lhd/i$c;->OBJECT:Lhd/i$c;

    .line 140
    .line 141
    iget-object v14, v14, Lhd/i$d;->b:Lhd/i$c;

    .line 142
    .line 143
    if-ne v14, v15, :cond_7

    .line 144
    .line 145
    :goto_5
    move/from16 p4, v5

    .line 146
    .line 147
    :cond_6
    const/4 v14, 0x0

    .line 148
    goto/16 :goto_16

    .line 149
    .line 150
    :cond_7
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    const/4 v15, 0x0

    .line 155
    :cond_8
    invoke-virtual {v14}, LBd/d;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result v19

    .line 159
    if-eqz v19, :cond_9

    .line 160
    .line 161
    invoke-virtual {v14}, LBd/d;->next()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v15

    .line 165
    check-cast v15, Lxd/m;

    .line 166
    .line 167
    invoke-interface {v15}, Lxd/m;->e()Lod/l;

    .line 168
    .line 169
    .line 170
    move-result-object v15

    .line 171
    if-eqz v15, :cond_8

    .line 172
    .line 173
    :cond_9
    if-nez v15, :cond_18

    .line 174
    .line 175
    invoke-static {v1, v10, v7}, Lxd/b;->f(Lod/w;Lod/g;Lud/n;)Lzd/U;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    if-nez v14, :cond_19

    .line 180
    .line 181
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    invoke-virtual {v14, v12}, Lod/a;->g(Lde/f;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v25

    .line 189
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    invoke-virtual {v14, v12}, Lod/a;->x(Lde/f;)Lhd/n$a;

    .line 194
    .line 195
    .line 196
    move-result-object v14

    .line 197
    iget-object v15, v11, Lqd/g;->h:Lqd/d;

    .line 198
    .line 199
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    sget-object v15, Lhd/n$a;->f:Lhd/n$a;

    .line 203
    .line 204
    if-nez v14, :cond_a

    .line 205
    .line 206
    const/4 v14, 0x0

    .line 207
    :cond_a
    if-nez v14, :cond_b

    .line 208
    .line 209
    const/16 v19, 0x0

    .line 210
    .line 211
    :goto_6
    move-object/from16 v20, v10

    .line 212
    .line 213
    goto :goto_8

    .line 214
    :cond_b
    iget-boolean v15, v14, Lhd/n$a;->c:Z

    .line 215
    .line 216
    if-eqz v15, :cond_c

    .line 217
    .line 218
    sget-object v14, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_c
    iget-object v14, v14, Lhd/n$a;->a:Ljava/util/Set;

    .line 222
    .line 223
    :goto_7
    move-object/from16 v19, v14

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :goto_8
    invoke-static/range {v19 .. v25}, Lzd/t;->r(Ljava/util/Set;Lod/g;ZLvd/d;Lod/l;Lod/l;Ljava/lang/Object;)Lzd/t;

    .line 227
    .line 228
    .line 229
    move-result-object v10

    .line 230
    iget-object v14, v10, Lzd/t;->f:Lod/g;

    .line 231
    .line 232
    invoke-static {v1, v7, v14, v13}, Lxd/b;->d(Lod/w;Lud/n;Lod/g;Ljava/lang/Class;)Lhd/p$b;

    .line 233
    .line 234
    .line 235
    move-result-object v15

    .line 236
    if-nez v15, :cond_d

    .line 237
    .line 238
    sget-object v19, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 239
    .line 240
    move-object/from16 v9, v19

    .line 241
    .line 242
    goto :goto_9

    .line 243
    :cond_d
    iget-object v9, v15, Lhd/p$b;->b:Lhd/p$a;

    .line 244
    .line 245
    :goto_9
    sget-object v8, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 246
    .line 247
    if-eq v9, v8, :cond_16

    .line 248
    .line 249
    sget-object v8, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 250
    .line 251
    if-ne v9, v8, :cond_e

    .line 252
    .line 253
    goto :goto_c

    .line 254
    :cond_e
    sget-object v8, Lxd/b$a;->b:[I

    .line 255
    .line 256
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 257
    .line 258
    .line 259
    move-result v9

    .line 260
    aget v8, v8, v9

    .line 261
    .line 262
    const/4 v9, 0x1

    .line 263
    if-eq v8, v9, :cond_15

    .line 264
    .line 265
    const/4 v9, 0x2

    .line 266
    if-eq v8, v9, :cond_14

    .line 267
    .line 268
    const/4 v9, 0x3

    .line 269
    if-eq v8, v9, :cond_13

    .line 270
    .line 271
    const/4 v9, 0x4

    .line 272
    if-eq v8, v9, :cond_11

    .line 273
    .line 274
    :cond_f
    const/4 v8, 0x0

    .line 275
    :cond_10
    :goto_a
    const/4 v9, 0x1

    .line 276
    goto :goto_b

    .line 277
    :cond_11
    iget-object v8, v15, Lhd/p$b;->d:Ljava/lang/Class;

    .line 278
    .line 279
    invoke-virtual {v1, v8}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v8

    .line 283
    if-nez v8, :cond_12

    .line 284
    .line 285
    goto :goto_a

    .line 286
    :cond_12
    invoke-virtual {v1, v8}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v9

    .line 290
    goto :goto_b

    .line 291
    :cond_13
    sget-object v8, Lzd/t;->Q:Lhd/p$a;

    .line 292
    .line 293
    goto :goto_a

    .line 294
    :cond_14
    invoke-virtual {v14}, Lde/f;->Y0()Z

    .line 295
    .line 296
    .line 297
    move-result v8

    .line 298
    if-eqz v8, :cond_f

    .line 299
    .line 300
    sget-object v8, Lzd/t;->Q:Lhd/p$a;

    .line 301
    .line 302
    goto :goto_a

    .line 303
    :cond_15
    invoke-static {v14}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    if-eqz v8, :cond_10

    .line 308
    .line 309
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    invoke-virtual {v9}, Ljava/lang/Class;->isArray()Z

    .line 314
    .line 315
    .line 316
    move-result v9

    .line 317
    if-eqz v9, :cond_10

    .line 318
    .line 319
    invoke-static {v8}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    goto :goto_a

    .line 324
    :goto_b
    invoke-virtual {v10, v8, v9}, Lzd/t;->w(Ljava/lang/Object;Z)Lzd/t;

    .line 325
    .line 326
    .line 327
    move-result-object v10

    .line 328
    goto :goto_d

    .line 329
    :cond_16
    :goto_c
    sget-object v8, Lod/v;->WRITE_NULL_MAP_VALUES:Lod/v;

    .line 330
    .line 331
    invoke-virtual {v11, v8}, Lod/u;->j(Lod/v;)Z

    .line 332
    .line 333
    .line 334
    move-result v8

    .line 335
    if-nez v8, :cond_17

    .line 336
    .line 337
    const/4 v8, 0x0

    .line 338
    const/4 v9, 0x1

    .line 339
    invoke-virtual {v10, v8, v9}, Lzd/t;->w(Ljava/lang/Object;Z)Lzd/t;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    :cond_17
    :goto_d
    move-object v14, v10

    .line 344
    goto :goto_e

    .line 345
    :cond_18
    move-object v14, v15

    .line 346
    :cond_19
    :goto_e
    move/from16 p4, v5

    .line 347
    .line 348
    goto/16 :goto_16

    .line 349
    .line 350
    :cond_1a
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    const/4 v9, 0x0

    .line 355
    :cond_1b
    invoke-virtual {v8}, LBd/d;->hasNext()Z

    .line 356
    .line 357
    .line 358
    move-result v10

    .line 359
    if-eqz v10, :cond_1c

    .line 360
    .line 361
    invoke-virtual {v8}, LBd/d;->next()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v9

    .line 365
    check-cast v9, Lxd/m;

    .line 366
    .line 367
    invoke-interface {v9}, Lxd/m;->b()Lod/l;

    .line 368
    .line 369
    .line 370
    move-result-object v9

    .line 371
    if-eqz v9, :cond_1b

    .line 372
    .line 373
    :cond_1c
    if-nez v9, :cond_1d

    .line 374
    .line 375
    invoke-static/range {p1 .. p3}, Lxd/b;->f(Lod/w;Lod/g;Lud/n;)Lzd/U;

    .line 376
    .line 377
    .line 378
    move-result-object v8

    .line 379
    goto :goto_f

    .line 380
    :cond_1d
    move-object v8, v9

    .line 381
    :goto_f
    move/from16 p4, v5

    .line 382
    .line 383
    move-object v14, v8

    .line 384
    goto/16 :goto_16

    .line 385
    .line 386
    :cond_1e
    invoke-virtual {v6}, Lod/g;->w1()Z

    .line 387
    .line 388
    .line 389
    move-result v8

    .line 390
    if-eqz v8, :cond_2f

    .line 391
    .line 392
    move-object v8, v6

    .line 393
    check-cast v8, LAd/d;

    .line 394
    .line 395
    const-class v9, Ljava/util/Collection;

    .line 396
    .line 397
    iget-object v10, v8, Lod/g;->b:Ljava/lang/Class;

    .line 398
    .line 399
    invoke-virtual {v9, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 400
    .line 401
    .line 402
    move-result v9

    .line 403
    if-eqz v9, :cond_2b

    .line 404
    .line 405
    check-cast v8, LAd/e;

    .line 406
    .line 407
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 408
    .line 409
    .line 410
    move-result-object v9

    .line 411
    const/4 v10, 0x0

    .line 412
    :cond_1f
    invoke-virtual {v9}, LBd/d;->hasNext()Z

    .line 413
    .line 414
    .line 415
    move-result v14

    .line 416
    if-eqz v14, :cond_20

    .line 417
    .line 418
    invoke-virtual {v9}, LBd/d;->next()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v10

    .line 422
    check-cast v10, Lxd/m;

    .line 423
    .line 424
    invoke-interface {v10}, Lxd/m;->d()Lod/l;

    .line 425
    .line 426
    .line 427
    move-result-object v10

    .line 428
    if-eqz v10, :cond_1f

    .line 429
    .line 430
    :cond_20
    if-nez v10, :cond_29

    .line 431
    .line 432
    invoke-static {v1, v8, v7}, Lxd/b;->f(Lod/w;Lod/g;Lud/n;)Lzd/U;

    .line 433
    .line 434
    .line 435
    move-result-object v9

    .line 436
    if-nez v9, :cond_28

    .line 437
    .line 438
    invoke-virtual {v7}, Lud/n;->b()Lhd/i$d;

    .line 439
    .line 440
    .line 441
    move-result-object v10

    .line 442
    if-eqz v10, :cond_21

    .line 443
    .line 444
    sget-object v14, Lhd/i$c;->OBJECT:Lhd/i$c;

    .line 445
    .line 446
    iget-object v10, v10, Lhd/i$d;->b:Lhd/i$c;

    .line 447
    .line 448
    if-ne v10, v14, :cond_21

    .line 449
    .line 450
    goto/16 :goto_5

    .line 451
    .line 452
    :cond_21
    const-class v10, Ljava/util/EnumSet;

    .line 453
    .line 454
    iget-object v14, v8, Lod/g;->b:Ljava/lang/Class;

    .line 455
    .line 456
    invoke-virtual {v10, v14}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 457
    .line 458
    .line 459
    move-result v10

    .line 460
    iget-object v15, v8, LAd/d;->l:Lod/g;

    .line 461
    .line 462
    if-eqz v10, :cond_23

    .line 463
    .line 464
    iget-object v8, v15, Lod/g;->b:Ljava/lang/Class;

    .line 465
    .line 466
    invoke-virtual {v8}, Ljava/lang/Class;->isEnum()Z

    .line 467
    .line 468
    .line 469
    move-result v8

    .line 470
    if-nez v8, :cond_22

    .line 471
    .line 472
    const/16 v21, 0x0

    .line 473
    .line 474
    goto :goto_10

    .line 475
    :cond_22
    move-object/from16 v21, v15

    .line 476
    .line 477
    :goto_10
    new-instance v19, Lzd/n;

    .line 478
    .line 479
    const-class v20, Ljava/util/EnumSet;

    .line 480
    .line 481
    const/16 v22, 0x1

    .line 482
    .line 483
    const/16 v23, 0x0

    .line 484
    .line 485
    const/16 v24, 0x0

    .line 486
    .line 487
    invoke-direct/range {v19 .. v24}, Lzd/b;-><init>(Ljava/lang/Class;Lod/g;ZLvd/d;Lod/l;)V

    .line 488
    .line 489
    .line 490
    move/from16 p4, v5

    .line 491
    .line 492
    move-object/from16 v9, v19

    .line 493
    .line 494
    goto :goto_13

    .line 495
    :cond_23
    iget-object v10, v15, Lod/g;->b:Ljava/lang/Class;

    .line 496
    .line 497
    move/from16 p4, v5

    .line 498
    .line 499
    const-class v5, Ljava/util/RandomAccess;

    .line 500
    .line 501
    invoke-virtual {v5, v14}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    const-class v14, Ljava/lang/String;

    .line 506
    .line 507
    if-eqz v5, :cond_26

    .line 508
    .line 509
    if-ne v10, v14, :cond_25

    .line 510
    .line 511
    invoke-static/range {v24 .. v24}, LBd/g;->m(Lod/l;)Z

    .line 512
    .line 513
    .line 514
    move-result v5

    .line 515
    if-eqz v5, :cond_24

    .line 516
    .line 517
    sget-object v9, Lyd/g;->d:Lyd/g;

    .line 518
    .line 519
    :cond_24
    move/from16 v8, v21

    .line 520
    .line 521
    move-object/from16 v5, v22

    .line 522
    .line 523
    :goto_11
    move-object/from16 v20, v24

    .line 524
    .line 525
    goto :goto_12

    .line 526
    :cond_25
    new-instance v19, Lyd/f;

    .line 527
    .line 528
    const-class v20, Ljava/util/List;

    .line 529
    .line 530
    iget-object v5, v8, LAd/d;->l:Lod/g;

    .line 531
    .line 532
    move-object/from16 v23, v22

    .line 533
    .line 534
    move/from16 v22, v21

    .line 535
    .line 536
    move-object/from16 v21, v5

    .line 537
    .line 538
    invoke-direct/range {v19 .. v24}, Lzd/b;-><init>(Ljava/lang/Class;Lod/g;ZLvd/d;Lod/l;)V

    .line 539
    .line 540
    .line 541
    move/from16 v8, v22

    .line 542
    .line 543
    move-object/from16 v5, v23

    .line 544
    .line 545
    move-object/from16 v9, v19

    .line 546
    .line 547
    goto :goto_11

    .line 548
    :cond_26
    move/from16 v8, v21

    .line 549
    .line 550
    move-object/from16 v5, v22

    .line 551
    .line 552
    move-object/from16 v20, v24

    .line 553
    .line 554
    if-ne v10, v14, :cond_27

    .line 555
    .line 556
    invoke-static/range {v20 .. v20}, LBd/g;->m(Lod/l;)Z

    .line 557
    .line 558
    .line 559
    move-result v10

    .line 560
    if-eqz v10, :cond_27

    .line 561
    .line 562
    sget-object v9, Lyd/o;->d:Lyd/o;

    .line 563
    .line 564
    :cond_27
    :goto_12
    if-nez v9, :cond_2a

    .line 565
    .line 566
    new-instance v9, Lzd/j;

    .line 567
    .line 568
    move-object/from16 v10, v20

    .line 569
    .line 570
    invoke-direct {v9, v15, v8, v5, v10}, Lzd/j;-><init>(Lod/g;ZLvd/d;Lod/l;)V

    .line 571
    .line 572
    .line 573
    goto :goto_13

    .line 574
    :cond_28
    move/from16 p4, v5

    .line 575
    .line 576
    goto :goto_13

    .line 577
    :cond_29
    move/from16 p4, v5

    .line 578
    .line 579
    move-object v9, v10

    .line 580
    :cond_2a
    :goto_13
    move-object v14, v9

    .line 581
    goto/16 :goto_16

    .line 582
    .line 583
    :cond_2b
    move/from16 p4, v5

    .line 584
    .line 585
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 586
    .line 587
    .line 588
    move-result-object v5

    .line 589
    const/4 v8, 0x0

    .line 590
    :cond_2c
    invoke-virtual {v5}, LBd/d;->hasNext()Z

    .line 591
    .line 592
    .line 593
    move-result v9

    .line 594
    if-eqz v9, :cond_2d

    .line 595
    .line 596
    invoke-virtual {v5}, LBd/d;->next()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v8

    .line 600
    check-cast v8, Lxd/m;

    .line 601
    .line 602
    invoke-interface {v8}, Lxd/m;->g()Lod/l;

    .line 603
    .line 604
    .line 605
    move-result-object v8

    .line 606
    if-eqz v8, :cond_2c

    .line 607
    .line 608
    :cond_2d
    if-nez v8, :cond_2e

    .line 609
    .line 610
    invoke-static/range {p1 .. p3}, Lxd/b;->f(Lod/w;Lod/g;Lud/n;)Lzd/U;

    .line 611
    .line 612
    .line 613
    move-result-object v5

    .line 614
    goto :goto_14

    .line 615
    :cond_2e
    move-object v5, v8

    .line 616
    :goto_14
    move-object v14, v5

    .line 617
    goto :goto_16

    .line 618
    :cond_2f
    move/from16 p4, v5

    .line 619
    .line 620
    move/from16 v8, v21

    .line 621
    .line 622
    move-object/from16 v5, v22

    .line 623
    .line 624
    move-object/from16 v10, v24

    .line 625
    .line 626
    instance-of v9, v6, LAd/a;

    .line 627
    .line 628
    if-eqz v9, :cond_6

    .line 629
    .line 630
    move-object v9, v6

    .line 631
    check-cast v9, LAd/a;

    .line 632
    .line 633
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 634
    .line 635
    .line 636
    move-result-object v14

    .line 637
    const/4 v15, 0x0

    .line 638
    :cond_30
    invoke-virtual {v14}, LBd/d;->hasNext()Z

    .line 639
    .line 640
    .line 641
    move-result v19

    .line 642
    if-eqz v19, :cond_31

    .line 643
    .line 644
    invoke-virtual {v14}, LBd/d;->next()Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v15

    .line 648
    check-cast v15, Lxd/m;

    .line 649
    .line 650
    invoke-interface {v15}, Lxd/m;->c()Lod/l;

    .line 651
    .line 652
    .line 653
    move-result-object v15

    .line 654
    if-eqz v15, :cond_30

    .line 655
    .line 656
    :cond_31
    if-nez v15, :cond_35

    .line 657
    .line 658
    if-eqz v10, :cond_32

    .line 659
    .line 660
    invoke-static {v10}, LBd/g;->m(Lod/l;)Z

    .line 661
    .line 662
    .line 663
    move-result v14

    .line 664
    if-eqz v14, :cond_34

    .line 665
    .line 666
    :cond_32
    const-class v14, [Ljava/lang/String;

    .line 667
    .line 668
    iget-object v15, v9, Lod/g;->b:Ljava/lang/Class;

    .line 669
    .line 670
    if-ne v14, v15, :cond_33

    .line 671
    .line 672
    sget-object v15, Lyd/n;->f:Lyd/n;

    .line 673
    .line 674
    goto :goto_15

    .line 675
    :cond_33
    sget-object v14, Lzd/L;->a:Ljava/util/HashMap;

    .line 676
    .line 677
    invoke-virtual {v15}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v15

    .line 681
    invoke-virtual {v14, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v14

    .line 685
    move-object v15, v14

    .line 686
    check-cast v15, Lod/l;

    .line 687
    .line 688
    :cond_34
    :goto_15
    if-nez v15, :cond_35

    .line 689
    .line 690
    new-instance v14, Lzd/E;

    .line 691
    .line 692
    iget-object v9, v9, LAd/a;->l:Lod/g;

    .line 693
    .line 694
    invoke-direct {v14, v9, v8, v5, v10}, Lzd/E;-><init>(Lod/g;ZLvd/d;Lod/l;)V

    .line 695
    .line 696
    .line 697
    move-object v15, v14

    .line 698
    :cond_35
    move-object v14, v15

    .line 699
    :goto_16
    if-eqz v14, :cond_36

    .line 700
    .line 701
    return-object v14

    .line 702
    :cond_36
    :goto_17
    move/from16 v8, p4

    .line 703
    .line 704
    goto/16 :goto_21

    .line 705
    .line 706
    :cond_37
    invoke-virtual {v6}, Lde/f;->Y0()Z

    .line 707
    .line 708
    .line 709
    move-result v5

    .line 710
    if-eqz v5, :cond_47

    .line 711
    .line 712
    move-object v5, v6

    .line 713
    check-cast v5, LAd/i;

    .line 714
    .line 715
    iget-object v8, v5, LAd/i;->l:Lod/g;

    .line 716
    .line 717
    iget-object v9, v8, Lod/g;->e:Ljava/lang/Object;

    .line 718
    .line 719
    check-cast v9, Lvd/d;

    .line 720
    .line 721
    if-nez v9, :cond_38

    .line 722
    .line 723
    invoke-virtual {v0, v11, v8}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 724
    .line 725
    .line 726
    move-result-object v9

    .line 727
    :cond_38
    iget-object v10, v8, Lod/g;->d:Ljava/lang/Object;

    .line 728
    .line 729
    check-cast v10, Lod/l;

    .line 730
    .line 731
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 732
    .line 733
    .line 734
    move-result-object v14

    .line 735
    :cond_39
    invoke-virtual {v14}, LBd/d;->hasNext()Z

    .line 736
    .line 737
    .line 738
    move-result v15

    .line 739
    if-eqz v15, :cond_3a

    .line 740
    .line 741
    invoke-virtual {v14}, LBd/d;->next()Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v15

    .line 745
    check-cast v15, Lxd/m;

    .line 746
    .line 747
    invoke-interface {v15}, Lxd/m;->a()Lod/l;

    .line 748
    .line 749
    .line 750
    move-result-object v15

    .line 751
    if-eqz v15, :cond_39

    .line 752
    .line 753
    move-object/from16 v27, v15

    .line 754
    .line 755
    goto/16 :goto_1f

    .line 756
    .line 757
    :cond_3a
    const-class v14, Ljava/util/concurrent/atomic/AtomicReference;

    .line 758
    .line 759
    iget-object v15, v5, Lod/g;->b:Ljava/lang/Class;

    .line 760
    .line 761
    if-eq v15, v14, :cond_3c

    .line 762
    .line 763
    invoke-virtual {v14, v15}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 764
    .line 765
    .line 766
    move-result v15

    .line 767
    if-eqz v15, :cond_3b

    .line 768
    .line 769
    goto :goto_18

    .line 770
    :cond_3b
    const/16 v27, 0x0

    .line 771
    .line 772
    goto/16 :goto_1f

    .line 773
    .line 774
    :cond_3c
    :goto_18
    invoke-static {v1, v7, v8, v14}, Lxd/b;->d(Lod/w;Lud/n;Lod/g;Ljava/lang/Class;)Lhd/p$b;

    .line 775
    .line 776
    .line 777
    move-result-object v14

    .line 778
    if-nez v14, :cond_3d

    .line 779
    .line 780
    sget-object v15, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 781
    .line 782
    :goto_19
    move-object/from16 v19, v8

    .line 783
    .line 784
    goto :goto_1a

    .line 785
    :cond_3d
    iget-object v15, v14, Lhd/p$b;->b:Lhd/p$a;

    .line 786
    .line 787
    goto :goto_19

    .line 788
    :goto_1a
    sget-object v8, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 789
    .line 790
    if-eq v15, v8, :cond_46

    .line 791
    .line 792
    sget-object v8, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 793
    .line 794
    if-ne v15, v8, :cond_3e

    .line 795
    .line 796
    goto :goto_1d

    .line 797
    :cond_3e
    sget-object v8, Lxd/b$a;->b:[I

    .line 798
    .line 799
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 800
    .line 801
    .line 802
    move-result v15

    .line 803
    aget v8, v8, v15

    .line 804
    .line 805
    const/4 v15, 0x1

    .line 806
    if-eq v8, v15, :cond_45

    .line 807
    .line 808
    const/4 v15, 0x2

    .line 809
    if-eq v8, v15, :cond_43

    .line 810
    .line 811
    const/4 v15, 0x3

    .line 812
    if-eq v8, v15, :cond_42

    .line 813
    .line 814
    const/4 v15, 0x4

    .line 815
    if-eq v8, v15, :cond_3f

    .line 816
    .line 817
    const/16 v33, 0x0

    .line 818
    .line 819
    :goto_1b
    const/16 v34, 0x1

    .line 820
    .line 821
    goto :goto_1e

    .line 822
    :cond_3f
    iget-object v8, v14, Lhd/p$b;->d:Ljava/lang/Class;

    .line 823
    .line 824
    invoke-virtual {v1, v8}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v8

    .line 828
    if-nez v8, :cond_41

    .line 829
    .line 830
    :cond_40
    :goto_1c
    move-object/from16 v33, v8

    .line 831
    .line 832
    goto :goto_1b

    .line 833
    :cond_41
    invoke-virtual {v1, v8}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 834
    .line 835
    .line 836
    move-result v14

    .line 837
    move-object/from16 v33, v8

    .line 838
    .line 839
    move/from16 v34, v14

    .line 840
    .line 841
    goto :goto_1e

    .line 842
    :cond_42
    sget-object v8, Lzd/t;->Q:Lhd/p$a;

    .line 843
    .line 844
    goto :goto_1c

    .line 845
    :cond_43
    invoke-virtual/range {v19 .. v19}, Lde/f;->Y0()Z

    .line 846
    .line 847
    .line 848
    move-result v8

    .line 849
    if-eqz v8, :cond_44

    .line 850
    .line 851
    sget-object v8, Lzd/t;->Q:Lhd/p$a;

    .line 852
    .line 853
    goto :goto_1c

    .line 854
    :cond_44
    const/4 v8, 0x0

    .line 855
    goto :goto_1c

    .line 856
    :cond_45
    invoke-static/range {v19 .. v19}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v8

    .line 860
    if-eqz v8, :cond_40

    .line 861
    .line 862
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 863
    .line 864
    .line 865
    move-result-object v14

    .line 866
    invoke-virtual {v14}, Ljava/lang/Class;->isArray()Z

    .line 867
    .line 868
    .line 869
    move-result v14

    .line 870
    if-eqz v14, :cond_40

    .line 871
    .line 872
    invoke-static {v8}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 873
    .line 874
    .line 875
    move-result-object v8

    .line 876
    goto :goto_1c

    .line 877
    :cond_46
    :goto_1d
    const/16 v33, 0x0

    .line 878
    .line 879
    const/16 v34, 0x0

    .line 880
    .line 881
    :goto_1e
    new-instance v8, Lzd/c;

    .line 882
    .line 883
    invoke-direct {v8, v5, v9, v10}, Lzd/G;-><init>(LAd/i;Lvd/d;Lod/l;)V

    .line 884
    .line 885
    .line 886
    new-instance v27, Lzd/c;

    .line 887
    .line 888
    const/16 v29, 0x0

    .line 889
    .line 890
    iget-object v5, v8, Lzd/G;->e:Lvd/d;

    .line 891
    .line 892
    iget-object v9, v8, Lzd/G;->f:Lod/l;

    .line 893
    .line 894
    const/16 v32, 0x0

    .line 895
    .line 896
    move-object/from16 v30, v5

    .line 897
    .line 898
    move-object/from16 v28, v8

    .line 899
    .line 900
    move-object/from16 v31, v9

    .line 901
    .line 902
    invoke-direct/range {v27 .. v34}, Lzd/G;-><init>(Lzd/c;Lod/c;Lvd/d;Lod/l;LBd/n;Ljava/lang/Object;Z)V

    .line 903
    .line 904
    .line 905
    :goto_1f
    move-object/from16 v14, v27

    .line 906
    .line 907
    goto :goto_20

    .line 908
    :cond_47
    invoke-virtual {v0}, Lxd/f;->l()LBd/d;

    .line 909
    .line 910
    .line 911
    move-result-object v5

    .line 912
    const/4 v8, 0x0

    .line 913
    :cond_48
    invoke-virtual {v5}, LBd/d;->hasNext()Z

    .line 914
    .line 915
    .line 916
    move-result v9

    .line 917
    if-eqz v9, :cond_49

    .line 918
    .line 919
    invoke-virtual {v5}, LBd/d;->next()Ljava/lang/Object;

    .line 920
    .line 921
    .line 922
    move-result-object v8

    .line 923
    check-cast v8, Lxd/m;

    .line 924
    .line 925
    invoke-interface {v8}, Lxd/m;->f()Lod/l;

    .line 926
    .line 927
    .line 928
    move-result-object v8

    .line 929
    if-eqz v8, :cond_48

    .line 930
    .line 931
    :cond_49
    move-object v14, v8

    .line 932
    :goto_20
    if-nez v14, :cond_36

    .line 933
    .line 934
    invoke-static/range {p1 .. p3}, Lxd/b;->f(Lod/w;Lod/g;Lud/n;)Lzd/U;

    .line 935
    .line 936
    .line 937
    move-result-object v14

    .line 938
    goto/16 :goto_17

    .line 939
    .line 940
    :goto_21
    if-nez v14, :cond_b2

    .line 941
    .line 942
    iget-object v9, v6, Lod/g;->b:Ljava/lang/Class;

    .line 943
    .line 944
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v5

    .line 948
    sget-object v10, Lxd/b;->a:Ljava/util/HashMap;

    .line 949
    .line 950
    invoke-virtual {v10, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    move-result-object v10

    .line 954
    check-cast v10, Lod/l;

    .line 955
    .line 956
    if-nez v10, :cond_4a

    .line 957
    .line 958
    sget-object v14, Lxd/b;->b:Ljava/util/HashMap;

    .line 959
    .line 960
    invoke-virtual {v14, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 961
    .line 962
    .line 963
    move-result-object v5

    .line 964
    check-cast v5, Ljava/lang/Class;

    .line 965
    .line 966
    if-eqz v5, :cond_4a

    .line 967
    .line 968
    const/4 v14, 0x0

    .line 969
    invoke-static {v5, v14}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 970
    .line 971
    .line 972
    move-result-object v5

    .line 973
    check-cast v5, Lod/l;

    .line 974
    .line 975
    move-object v14, v5

    .line 976
    goto :goto_22

    .line 977
    :cond_4a
    move-object v14, v10

    .line 978
    :goto_22
    if-nez v14, :cond_b2

    .line 979
    .line 980
    sget-object v5, Ltd/d;->c:Ltd/d;

    .line 981
    .line 982
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 983
    .line 984
    .line 985
    sget-object v5, Ltd/d;->b:Ltd/a;

    .line 986
    .line 987
    const-class v10, Ljava/lang/Object;

    .line 988
    .line 989
    if-eqz v5, :cond_4b

    .line 990
    .line 991
    invoke-virtual {v5, v9}, Ltd/a;->c(Ljava/lang/Class;)Ltd/c;

    .line 992
    .line 993
    .line 994
    move-result-object v5

    .line 995
    if-eqz v5, :cond_4b

    .line 996
    .line 997
    goto :goto_28

    .line 998
    :cond_4b
    sget-object v5, Ltd/d;->a:Ljava/lang/Class;

    .line 999
    .line 1000
    if-eqz v5, :cond_4c

    .line 1001
    .line 1002
    invoke-virtual {v5, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v5

    .line 1006
    if-eqz v5, :cond_4c

    .line 1007
    .line 1008
    const-string v5, "com.fasterxml.jackson.databind.ext.DOMSerializer"

    .line 1009
    .line 1010
    :try_start_0
    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v5

    .line 1014
    const/4 v14, 0x0

    .line 1015
    invoke-static {v5, v14}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 1019
    goto :goto_23

    .line 1020
    :catch_0
    const/4 v5, 0x0

    .line 1021
    :goto_23
    check-cast v5, Lod/l;

    .line 1022
    .line 1023
    goto :goto_28

    .line 1024
    :cond_4c
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v5

    .line 1028
    const-string v14, "javax.xml."

    .line 1029
    .line 1030
    invoke-virtual {v5, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v5

    .line 1034
    if-nez v5, :cond_4f

    .line 1035
    .line 1036
    invoke-virtual {v9}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v5

    .line 1040
    :goto_24
    if-eqz v5, :cond_50

    .line 1041
    .line 1042
    if-ne v5, v10, :cond_4d

    .line 1043
    .line 1044
    goto :goto_27

    .line 1045
    :cond_4d
    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v15

    .line 1049
    invoke-virtual {v15, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1050
    .line 1051
    .line 1052
    move-result v15

    .line 1053
    if-eqz v15, :cond_4e

    .line 1054
    .line 1055
    goto :goto_25

    .line 1056
    :cond_4e
    invoke-virtual {v5}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v5

    .line 1060
    goto :goto_24

    .line 1061
    :cond_4f
    :goto_25
    const-string v5, "com.fasterxml.jackson.databind.ext.CoreXMLSerializers"

    .line 1062
    .line 1063
    :try_start_1
    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v5

    .line 1067
    const/4 v14, 0x0

    .line 1068
    invoke-static {v5, v14}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/LinkageError; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 1072
    goto :goto_26

    .line 1073
    :catch_1
    const/4 v5, 0x0

    .line 1074
    :goto_26
    if-nez v5, :cond_51

    .line 1075
    .line 1076
    :cond_50
    :goto_27
    const/4 v5, 0x0

    .line 1077
    goto :goto_28

    .line 1078
    :cond_51
    check-cast v5, Lxd/m;

    .line 1079
    .line 1080
    invoke-interface {v5}, Lxd/m;->f()Lod/l;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v5

    .line 1084
    :goto_28
    if-eqz v5, :cond_52

    .line 1085
    .line 1086
    move-object v2, v5

    .line 1087
    goto/16 :goto_32

    .line 1088
    .line 1089
    :cond_52
    const-class v5, Ljava/util/Calendar;

    .line 1090
    .line 1091
    invoke-virtual {v5, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1092
    .line 1093
    .line 1094
    move-result v5

    .line 1095
    if-eqz v5, :cond_53

    .line 1096
    .line 1097
    sget-object v2, Lzd/h;->f:Lzd/h;

    .line 1098
    .line 1099
    goto/16 :goto_32

    .line 1100
    .line 1101
    :cond_53
    const-class v5, Ljava/util/Date;

    .line 1102
    .line 1103
    invoke-virtual {v5, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1104
    .line 1105
    .line 1106
    move-result v5

    .line 1107
    if-eqz v5, :cond_54

    .line 1108
    .line 1109
    sget-object v2, Lzd/k;->f:Lzd/k;

    .line 1110
    .line 1111
    goto/16 :goto_32

    .line 1112
    .line 1113
    :cond_54
    const-class v5, Ljava/util/Map$Entry;

    .line 1114
    .line 1115
    invoke-virtual {v5, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1116
    .line 1117
    .line 1118
    move-result v14

    .line 1119
    if-eqz v14, :cond_65

    .line 1120
    .line 1121
    invoke-virtual {v6, v5}, Lod/g;->j1(Ljava/lang/Class;)Lod/g;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v2

    .line 1125
    const/4 v14, 0x0

    .line 1126
    invoke-virtual {v2, v14}, Lod/g;->h1(I)Lod/g;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v3

    .line 1130
    if-nez v3, :cond_55

    .line 1131
    .line 1132
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v3

    .line 1136
    :cond_55
    move-object/from16 v29, v3

    .line 1137
    .line 1138
    const/4 v15, 0x1

    .line 1139
    invoke-virtual {v2, v15}, Lod/g;->h1(I)Lod/g;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v2

    .line 1143
    if-nez v2, :cond_56

    .line 1144
    .line 1145
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v2

    .line 1149
    :cond_56
    invoke-virtual {v11, v5}, Lqd/g;->d(Ljava/lang/Class;)Lhd/i$d;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v3

    .line 1153
    invoke-virtual {v7}, Lud/n;->b()Lhd/i$d;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v4

    .line 1157
    if-nez v4, :cond_57

    .line 1158
    .line 1159
    goto :goto_29

    .line 1160
    :cond_57
    invoke-virtual {v4, v3}, Lhd/i$d;->d(Lhd/i$d;)Lhd/i$d;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v3

    .line 1164
    :goto_29
    iget-object v3, v3, Lhd/i$d;->b:Lhd/i$c;

    .line 1165
    .line 1166
    sget-object v4, Lhd/i$c;->OBJECT:Lhd/i$c;

    .line 1167
    .line 1168
    if-ne v3, v4, :cond_59

    .line 1169
    .line 1170
    :cond_58
    :goto_2a
    const/4 v2, 0x0

    .line 1171
    goto/16 :goto_32

    .line 1172
    .line 1173
    :cond_59
    new-instance v27, Lyd/i;

    .line 1174
    .line 1175
    invoke-virtual {v0, v11, v2}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v32

    .line 1179
    const/16 v33, 0x0

    .line 1180
    .line 1181
    move-object/from16 v30, v2

    .line 1182
    .line 1183
    move-object/from16 v28, v2

    .line 1184
    .line 1185
    move/from16 v31, v8

    .line 1186
    .line 1187
    invoke-direct/range {v27 .. v33}, Lyd/i;-><init>(Lod/g;Lod/g;Lod/g;ZLvd/d;Lod/c;)V

    .line 1188
    .line 1189
    .line 1190
    move-object/from16 v2, v27

    .line 1191
    .line 1192
    iget-object v3, v2, Lyd/i;->f:Lod/g;

    .line 1193
    .line 1194
    invoke-static {v1, v7, v3, v5}, Lxd/b;->d(Lod/w;Lud/n;Lod/g;Ljava/lang/Class;)Lhd/p$b;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v4

    .line 1198
    if-nez v4, :cond_5a

    .line 1199
    .line 1200
    sget-object v5, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 1201
    .line 1202
    goto :goto_2b

    .line 1203
    :cond_5a
    iget-object v5, v4, Lhd/p$b;->b:Lhd/p$a;

    .line 1204
    .line 1205
    :goto_2b
    sget-object v14, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 1206
    .line 1207
    if-eq v5, v14, :cond_5b

    .line 1208
    .line 1209
    sget-object v14, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 1210
    .line 1211
    if-ne v5, v14, :cond_5c

    .line 1212
    .line 1213
    :cond_5b
    :goto_2c
    move-object/from16 v27, v2

    .line 1214
    .line 1215
    goto/16 :goto_30

    .line 1216
    .line 1217
    :cond_5c
    sget-object v14, Lxd/b$a;->b:[I

    .line 1218
    .line 1219
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 1220
    .line 1221
    .line 1222
    move-result v5

    .line 1223
    aget v5, v14, v5

    .line 1224
    .line 1225
    const/4 v15, 0x1

    .line 1226
    if-eq v5, v15, :cond_63

    .line 1227
    .line 1228
    const/4 v15, 0x2

    .line 1229
    if-eq v5, v15, :cond_61

    .line 1230
    .line 1231
    const/4 v15, 0x3

    .line 1232
    if-eq v5, v15, :cond_60

    .line 1233
    .line 1234
    const/4 v15, 0x4

    .line 1235
    if-eq v5, v15, :cond_5d

    .line 1236
    .line 1237
    const/16 v23, 0x0

    .line 1238
    .line 1239
    :goto_2d
    const/16 v24, 0x1

    .line 1240
    .line 1241
    goto :goto_2f

    .line 1242
    :cond_5d
    iget-object v3, v4, Lhd/p$b;->d:Ljava/lang/Class;

    .line 1243
    .line 1244
    invoke-virtual {v1, v3}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v3

    .line 1248
    if-nez v3, :cond_5f

    .line 1249
    .line 1250
    :cond_5e
    :goto_2e
    move-object/from16 v23, v3

    .line 1251
    .line 1252
    goto :goto_2d

    .line 1253
    :cond_5f
    invoke-virtual {v1, v3}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v4

    .line 1257
    move-object/from16 v23, v3

    .line 1258
    .line 1259
    move/from16 v24, v4

    .line 1260
    .line 1261
    goto :goto_2f

    .line 1262
    :cond_60
    sget-object v3, Lzd/t;->Q:Lhd/p$a;

    .line 1263
    .line 1264
    goto :goto_2e

    .line 1265
    :cond_61
    invoke-virtual {v3}, Lde/f;->Y0()Z

    .line 1266
    .line 1267
    .line 1268
    move-result v3

    .line 1269
    if-eqz v3, :cond_62

    .line 1270
    .line 1271
    sget-object v3, Lzd/t;->Q:Lhd/p$a;

    .line 1272
    .line 1273
    goto :goto_2e

    .line 1274
    :cond_62
    const/4 v3, 0x0

    .line 1275
    goto :goto_2e

    .line 1276
    :cond_63
    invoke-static {v3}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v3

    .line 1280
    if-eqz v3, :cond_5e

    .line 1281
    .line 1282
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v4

    .line 1286
    invoke-virtual {v4}, Ljava/lang/Class;->isArray()Z

    .line 1287
    .line 1288
    .line 1289
    move-result v4

    .line 1290
    if-eqz v4, :cond_5e

    .line 1291
    .line 1292
    invoke-static {v3}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v3

    .line 1296
    goto :goto_2e

    .line 1297
    :goto_2f
    if-nez v23, :cond_64

    .line 1298
    .line 1299
    if-nez v24, :cond_64

    .line 1300
    .line 1301
    goto :goto_2c

    .line 1302
    :cond_64
    new-instance v19, Lyd/i;

    .line 1303
    .line 1304
    iget-object v3, v2, Lyd/i;->g:Lod/l;

    .line 1305
    .line 1306
    iget-object v4, v2, Lyd/i;->h:Lod/l;

    .line 1307
    .line 1308
    move-object/from16 v20, v2

    .line 1309
    .line 1310
    move-object/from16 v21, v3

    .line 1311
    .line 1312
    move-object/from16 v22, v4

    .line 1313
    .line 1314
    invoke-direct/range {v19 .. v24}, Lyd/i;-><init>(Lyd/i;Lod/l;Lod/l;Ljava/lang/Object;Z)V

    .line 1315
    .line 1316
    .line 1317
    move-object/from16 v2, v19

    .line 1318
    .line 1319
    goto/16 :goto_32

    .line 1320
    .line 1321
    :goto_30
    move-object/from16 v2, v27

    .line 1322
    .line 1323
    goto/16 :goto_32

    .line 1324
    .line 1325
    :cond_65
    invoke-virtual {v4, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1326
    .line 1327
    .line 1328
    move-result v5

    .line 1329
    if-eqz v5, :cond_66

    .line 1330
    .line 1331
    new-instance v2, Lzd/g;

    .line 1332
    .line 1333
    invoke-direct {v2, v4}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 1334
    .line 1335
    .line 1336
    goto/16 :goto_32

    .line 1337
    .line 1338
    :cond_66
    const-class v4, Ljava/net/InetAddress;

    .line 1339
    .line 1340
    invoke-virtual {v4, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1341
    .line 1342
    .line 1343
    move-result v4

    .line 1344
    if-eqz v4, :cond_67

    .line 1345
    .line 1346
    new-instance v2, Lzd/p;

    .line 1347
    .line 1348
    const/4 v14, 0x0

    .line 1349
    invoke-direct {v2, v14}, Lzd/p;-><init>(Z)V

    .line 1350
    .line 1351
    .line 1352
    goto/16 :goto_32

    .line 1353
    .line 1354
    :cond_67
    invoke-virtual {v3, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1355
    .line 1356
    .line 1357
    move-result v4

    .line 1358
    if-eqz v4, :cond_68

    .line 1359
    .line 1360
    new-instance v2, Lzd/q;

    .line 1361
    .line 1362
    invoke-direct {v2, v3}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 1363
    .line 1364
    .line 1365
    goto/16 :goto_32

    .line 1366
    .line 1367
    :cond_68
    invoke-virtual {v2, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1368
    .line 1369
    .line 1370
    move-result v3

    .line 1371
    if-eqz v3, :cond_69

    .line 1372
    .line 1373
    new-instance v3, Lzd/W;

    .line 1374
    .line 1375
    invoke-direct {v3, v2}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 1376
    .line 1377
    .line 1378
    move-object v2, v3

    .line 1379
    goto/16 :goto_32

    .line 1380
    .line 1381
    :cond_69
    const-class v2, Ljava/nio/charset/Charset;

    .line 1382
    .line 1383
    invoke-virtual {v2, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1384
    .line 1385
    .line 1386
    move-result v2

    .line 1387
    if-eqz v2, :cond_6a

    .line 1388
    .line 1389
    sget-object v2, Lzd/X;->c:Lzd/X;

    .line 1390
    .line 1391
    goto/16 :goto_32

    .line 1392
    .line 1393
    :cond_6a
    const-class v2, Ljava/lang/Number;

    .line 1394
    .line 1395
    invoke-virtual {v2, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1396
    .line 1397
    .line 1398
    move-result v2

    .line 1399
    if-eqz v2, :cond_6d

    .line 1400
    .line 1401
    invoke-virtual {v7}, Lud/n;->b()Lhd/i$d;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v2

    .line 1405
    if-eqz v2, :cond_6c

    .line 1406
    .line 1407
    sget-object v3, Lxd/b$a;->a:[I

    .line 1408
    .line 1409
    iget-object v2, v2, Lhd/i$d;->b:Lhd/i$c;

    .line 1410
    .line 1411
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 1412
    .line 1413
    .line 1414
    move-result v2

    .line 1415
    aget v2, v3, v2

    .line 1416
    .line 1417
    const/4 v15, 0x1

    .line 1418
    if-eq v2, v15, :cond_6b

    .line 1419
    .line 1420
    const/4 v15, 0x2

    .line 1421
    if-eq v2, v15, :cond_58

    .line 1422
    .line 1423
    const/4 v15, 0x3

    .line 1424
    if-eq v2, v15, :cond_58

    .line 1425
    .line 1426
    goto :goto_31

    .line 1427
    :cond_6b
    sget-object v2, Lzd/X;->c:Lzd/X;

    .line 1428
    .line 1429
    goto :goto_32

    .line 1430
    :cond_6c
    :goto_31
    sget-object v2, Lzd/v;->c:Lzd/v;

    .line 1431
    .line 1432
    goto :goto_32

    .line 1433
    :cond_6d
    const-class v2, Ljava/lang/Enum;

    .line 1434
    .line 1435
    invoke-virtual {v2, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1436
    .line 1437
    .line 1438
    move-result v2

    .line 1439
    if-eqz v2, :cond_58

    .line 1440
    .line 1441
    invoke-virtual {v7}, Lud/n;->b()Lhd/i$d;

    .line 1442
    .line 1443
    .line 1444
    move-result-object v2

    .line 1445
    if-eqz v2, :cond_6f

    .line 1446
    .line 1447
    sget-object v3, Lhd/i$c;->OBJECT:Lhd/i$c;

    .line 1448
    .line 1449
    iget-object v4, v2, Lhd/i$d;->b:Lhd/i$c;

    .line 1450
    .line 1451
    if-ne v4, v3, :cond_6f

    .line 1452
    .line 1453
    invoke-virtual {v7}, Lud/n;->a()Ljava/util/List;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v2

    .line 1457
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v2

    .line 1461
    :cond_6e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1462
    .line 1463
    .line 1464
    move-result v3

    .line 1465
    if-eqz v3, :cond_58

    .line 1466
    .line 1467
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v3

    .line 1471
    check-cast v3, Lud/p;

    .line 1472
    .line 1473
    invoke-virtual {v3}, Lud/p;->t()Ljava/lang/String;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v3

    .line 1477
    const-string v4, "declaringClass"

    .line 1478
    .line 1479
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1480
    .line 1481
    .line 1482
    move-result v3

    .line 1483
    if-eqz v3, :cond_6e

    .line 1484
    .line 1485
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    .line 1486
    .line 1487
    .line 1488
    goto/16 :goto_2a

    .line 1489
    .line 1490
    :cond_6f
    invoke-static {v11, v9}, LBd/i;->a(Lqd/f;Ljava/lang/Class;)LBd/i;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v3

    .line 1494
    const/4 v4, 0x0

    .line 1495
    const/4 v15, 0x1

    .line 1496
    invoke-static {v9, v2, v15, v4}, Lzd/m;->o(Ljava/lang/Class;Lhd/i$d;ZLjava/lang/Boolean;)Ljava/lang/Boolean;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v2

    .line 1500
    new-instance v4, Lzd/m;

    .line 1501
    .line 1502
    invoke-direct {v4, v3, v2}, Lzd/m;-><init>(LBd/i;Ljava/lang/Boolean;)V

    .line 1503
    .line 1504
    .line 1505
    move-object v2, v4

    .line 1506
    :goto_32
    if-nez v2, :cond_b1

    .line 1507
    .line 1508
    sget-object v2, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 1509
    .line 1510
    invoke-virtual {v9}, Ljava/lang/Class;->isAnnotation()Z

    .line 1511
    .line 1512
    .line 1513
    move-result v2

    .line 1514
    if-eqz v2, :cond_70

    .line 1515
    .line 1516
    const-string v2, "annotation"

    .line 1517
    .line 1518
    goto :goto_33

    .line 1519
    :cond_70
    invoke-virtual {v9}, Ljava/lang/Class;->isArray()Z

    .line 1520
    .line 1521
    .line 1522
    move-result v2

    .line 1523
    if-eqz v2, :cond_71

    .line 1524
    .line 1525
    const-string v2, "array"

    .line 1526
    .line 1527
    goto :goto_33

    .line 1528
    :cond_71
    invoke-virtual {v9}, Ljava/lang/Class;->isEnum()Z

    .line 1529
    .line 1530
    .line 1531
    move-result v2

    .line 1532
    if-eqz v2, :cond_72

    .line 1533
    .line 1534
    const-string v2, "enum"

    .line 1535
    .line 1536
    goto :goto_33

    .line 1537
    :cond_72
    invoke-virtual {v9}, Ljava/lang/Class;->isPrimitive()Z

    .line 1538
    .line 1539
    .line 1540
    move-result v2

    .line 1541
    if-eqz v2, :cond_73

    .line 1542
    .line 1543
    const-string v2, "primitive"

    .line 1544
    .line 1545
    goto :goto_33

    .line 1546
    :cond_73
    const/4 v2, 0x0

    .line 1547
    :goto_33
    iget-object v14, v7, Lod/b;->a:Lod/g;

    .line 1548
    .line 1549
    if-nez v2, :cond_74

    .line 1550
    .line 1551
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1552
    .line 1553
    .line 1554
    move-result-object v2

    .line 1555
    const-string v3, "net.sf.cglib.proxy."

    .line 1556
    .line 1557
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1558
    .line 1559
    .line 1560
    move-result v3

    .line 1561
    if-nez v3, :cond_74

    .line 1562
    .line 1563
    const-string v3, "org.hibernate.proxy."

    .line 1564
    .line 1565
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1566
    .line 1567
    .line 1568
    move-result v2

    .line 1569
    if-eqz v2, :cond_75

    .line 1570
    .line 1571
    :cond_74
    invoke-virtual {v9}, Ljava/lang/Class;->isEnum()Z

    .line 1572
    .line 1573
    .line 1574
    move-result v2

    .line 1575
    if-nez v2, :cond_75

    .line 1576
    .line 1577
    move/from16 v31, v8

    .line 1578
    .line 1579
    move-object/from16 v18, v14

    .line 1580
    .line 1581
    const/4 v8, 0x0

    .line 1582
    goto/16 :goto_4b

    .line 1583
    .line 1584
    :cond_75
    iget-object v2, v14, Lod/g;->b:Ljava/lang/Class;

    .line 1585
    .line 1586
    if-ne v2, v10, :cond_76

    .line 1587
    .line 1588
    invoke-virtual {v1, v10}, Lod/w;->p(Ljava/lang/Class;)Lod/l;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v2

    .line 1592
    move/from16 v31, v8

    .line 1593
    .line 1594
    move-object/from16 v18, v14

    .line 1595
    .line 1596
    move-object v8, v2

    .line 1597
    goto/16 :goto_4b

    .line 1598
    .line 1599
    :cond_76
    new-instance v10, Lxd/e;

    .line 1600
    .line 1601
    invoke-direct {v10, v7}, Lxd/e;-><init>(Lud/n;)V

    .line 1602
    .line 1603
    .line 1604
    iput-object v11, v10, Lxd/e;->b:Lod/u;

    .line 1605
    .line 1606
    invoke-virtual {v7}, Lud/n;->a()Ljava/util/List;

    .line 1607
    .line 1608
    .line 1609
    move-result-object v2

    .line 1610
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 1611
    .line 1612
    .line 1613
    move-result-object v3

    .line 1614
    new-instance v4, Ljava/util/HashMap;

    .line 1615
    .line 1616
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 1617
    .line 1618
    .line 1619
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v5

    .line 1623
    :goto_34
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1624
    .line 1625
    .line 1626
    move-result v15

    .line 1627
    if-eqz v15, :cond_7b

    .line 1628
    .line 1629
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1630
    .line 1631
    .line 1632
    move-result-object v15

    .line 1633
    check-cast v15, Lud/p;

    .line 1634
    .line 1635
    invoke-virtual {v15}, Lud/p;->o()Lud/g;

    .line 1636
    .line 1637
    .line 1638
    move-result-object v18

    .line 1639
    if-nez v18, :cond_77

    .line 1640
    .line 1641
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    .line 1642
    .line 1643
    .line 1644
    goto :goto_34

    .line 1645
    :cond_77
    invoke-virtual {v15}, Lud/p;->u()Ljava/lang/Class;

    .line 1646
    .line 1647
    .line 1648
    move-result-object v15

    .line 1649
    invoke-virtual {v4, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1650
    .line 1651
    .line 1652
    move-result-object v18

    .line 1653
    check-cast v18, Ljava/lang/Boolean;

    .line 1654
    .line 1655
    if-nez v18, :cond_79

    .line 1656
    .line 1657
    invoke-virtual {v11, v15}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v18

    .line 1661
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1662
    .line 1663
    .line 1664
    invoke-virtual {v11, v15}, Lqd/f;->b(Ljava/lang/Class;)Lod/g;

    .line 1665
    .line 1666
    .line 1667
    move-result-object v0

    .line 1668
    invoke-virtual {v11, v0}, Lqd/f;->f(Lod/g;)Lud/n;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v0

    .line 1672
    iget-object v0, v0, Lud/n;->e:Lud/a;

    .line 1673
    .line 1674
    invoke-virtual {v3, v0}, Lod/a;->Y(Lud/a;)Ljava/lang/Boolean;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v0

    .line 1678
    if-nez v0, :cond_78

    .line 1679
    .line 1680
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1681
    .line 1682
    :cond_78
    invoke-virtual {v4, v15, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1683
    .line 1684
    .line 1685
    move-object/from16 v18, v0

    .line 1686
    .line 1687
    :cond_79
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1688
    .line 1689
    .line 1690
    move-result v0

    .line 1691
    if-eqz v0, :cond_7a

    .line 1692
    .line 1693
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    .line 1694
    .line 1695
    .line 1696
    :cond_7a
    move-object/from16 v0, p0

    .line 1697
    .line 1698
    goto :goto_34

    .line 1699
    :cond_7b
    sget-object v0, Lod/n;->REQUIRE_SETTERS_FOR_GETTERS:Lod/n;

    .line 1700
    .line 1701
    invoke-virtual {v11, v0}, Lqd/f;->g(Lod/n;)Z

    .line 1702
    .line 1703
    .line 1704
    move-result v0

    .line 1705
    if-eqz v0, :cond_7d

    .line 1706
    .line 1707
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1708
    .line 1709
    .line 1710
    move-result-object v0

    .line 1711
    :cond_7c
    :goto_35
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1712
    .line 1713
    .line 1714
    move-result v3

    .line 1715
    if-eqz v3, :cond_7d

    .line 1716
    .line 1717
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1718
    .line 1719
    .line 1720
    move-result-object v3

    .line 1721
    check-cast v3, Lud/p;

    .line 1722
    .line 1723
    invoke-virtual {v3}, Lud/p;->a()Z

    .line 1724
    .line 1725
    .line 1726
    move-result v4

    .line 1727
    if-nez v4, :cond_7c

    .line 1728
    .line 1729
    invoke-virtual {v3}, Lud/p;->x()Z

    .line 1730
    .line 1731
    .line 1732
    move-result v3

    .line 1733
    if-nez v3, :cond_7c

    .line 1734
    .line 1735
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 1736
    .line 1737
    .line 1738
    goto :goto_35

    .line 1739
    :cond_7d
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 1740
    .line 1741
    .line 1742
    move-result v0

    .line 1743
    if-eqz v0, :cond_7f

    .line 1744
    .line 1745
    const/4 v15, 0x0

    .line 1746
    :cond_7e
    move-object/from16 v0, p0

    .line 1747
    .line 1748
    goto/16 :goto_37

    .line 1749
    .line 1750
    :cond_7f
    invoke-static {v11, v7}, Lxd/b;->h(Lod/u;Lud/n;)Z

    .line 1751
    .line 1752
    .line 1753
    move-result v4

    .line 1754
    new-instance v3, Lxd/j;

    .line 1755
    .line 1756
    invoke-direct {v3, v11, v7}, Lxd/j;-><init>(Lod/u;Lud/n;)V

    .line 1757
    .line 1758
    .line 1759
    new-instance v15, Ljava/util/ArrayList;

    .line 1760
    .line 1761
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1762
    .line 1763
    .line 1764
    move-result v0

    .line 1765
    invoke-direct {v15, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 1766
    .line 1767
    .line 1768
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v18

    .line 1772
    :cond_80
    :goto_36
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    .line 1773
    .line 1774
    .line 1775
    move-result v0

    .line 1776
    if-eqz v0, :cond_7e

    .line 1777
    .line 1778
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1779
    .line 1780
    .line 1781
    move-result-object v0

    .line 1782
    move-object v2, v0

    .line 1783
    check-cast v2, Lud/p;

    .line 1784
    .line 1785
    invoke-virtual {v2}, Lud/p;->o()Lud/g;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v0

    .line 1789
    invoke-virtual {v2}, Lud/p;->y()Z

    .line 1790
    .line 1791
    .line 1792
    move-result v5

    .line 1793
    if-eqz v5, :cond_82

    .line 1794
    .line 1795
    if-eqz v0, :cond_80

    .line 1796
    .line 1797
    iget-object v2, v10, Lxd/e;->g:Lud/g;

    .line 1798
    .line 1799
    if-nez v2, :cond_81

    .line 1800
    .line 1801
    iput-object v0, v10, Lxd/e;->g:Lud/g;

    .line 1802
    .line 1803
    goto :goto_36

    .line 1804
    :cond_81
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1805
    .line 1806
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1807
    .line 1808
    const-string v3, "Multiple type ids specified with "

    .line 1809
    .line 1810
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1811
    .line 1812
    .line 1813
    iget-object v3, v10, Lxd/e;->g:Lud/g;

    .line 1814
    .line 1815
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1816
    .line 1817
    .line 1818
    const-string v3, " and "

    .line 1819
    .line 1820
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1821
    .line 1822
    .line 1823
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1824
    .line 1825
    .line 1826
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1827
    .line 1828
    .line 1829
    move-result-object v0

    .line 1830
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1831
    .line 1832
    .line 1833
    throw v1

    .line 1834
    :cond_82
    invoke-virtual {v2}, Lud/p;->g()Lod/a$a;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v5

    .line 1838
    if-eqz v5, :cond_83

    .line 1839
    .line 1840
    iget-object v5, v5, Lod/a$a;->a:Lod/a$a$a;

    .line 1841
    .line 1842
    sget-object v1, Lod/a$a$a;->BACK_REFERENCE:Lod/a$a$a;

    .line 1843
    .line 1844
    if-ne v5, v1, :cond_83

    .line 1845
    .line 1846
    move-object/from16 v1, p1

    .line 1847
    .line 1848
    goto :goto_36

    .line 1849
    :cond_83
    instance-of v1, v0, Lud/h;

    .line 1850
    .line 1851
    if-eqz v1, :cond_84

    .line 1852
    .line 1853
    move-object v5, v0

    .line 1854
    check-cast v5, Lud/h;

    .line 1855
    .line 1856
    move-object/from16 v0, p0

    .line 1857
    .line 1858
    move-object/from16 v1, p1

    .line 1859
    .line 1860
    invoke-virtual/range {v0 .. v5}, Lxd/f;->i(Lod/w;Lud/p;Lxd/j;ZLud/g;)Lxd/c;

    .line 1861
    .line 1862
    .line 1863
    move-result-object v2

    .line 1864
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1865
    .line 1866
    .line 1867
    goto :goto_36

    .line 1868
    :cond_84
    move-object v5, v0

    .line 1869
    check-cast v5, Lud/e;

    .line 1870
    .line 1871
    move-object/from16 v0, p0

    .line 1872
    .line 1873
    move-object/from16 v1, p1

    .line 1874
    .line 1875
    invoke-virtual/range {v0 .. v5}, Lxd/f;->i(Lod/w;Lud/p;Lxd/j;ZLud/g;)Lxd/c;

    .line 1876
    .line 1877
    .line 1878
    move-result-object v2

    .line 1879
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1880
    .line 1881
    .line 1882
    goto :goto_36

    .line 1883
    :goto_37
    if-nez v15, :cond_85

    .line 1884
    .line 1885
    new-instance v15, Ljava/util/ArrayList;

    .line 1886
    .line 1887
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 1888
    .line 1889
    .line 1890
    goto/16 :goto_3e

    .line 1891
    .line 1892
    :cond_85
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1893
    .line 1894
    .line 1895
    move-result v2

    .line 1896
    const/4 v3, 0x0

    .line 1897
    :goto_38
    if-ge v3, v2, :cond_8d

    .line 1898
    .line 1899
    invoke-interface {v15, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1900
    .line 1901
    .line 1902
    move-result-object v4

    .line 1903
    check-cast v4, Lxd/c;

    .line 1904
    .line 1905
    iget-object v5, v4, Lxd/c;->y:Lvd/d;

    .line 1906
    .line 1907
    move/from16 p4, v2

    .line 1908
    .line 1909
    if-eqz v5, :cond_8c

    .line 1910
    .line 1911
    invoke-virtual {v5}, Lvd/d;->c()Lhd/A$a;

    .line 1912
    .line 1913
    .line 1914
    move-result-object v2

    .line 1915
    move/from16 v18, v3

    .line 1916
    .line 1917
    sget-object v3, Lhd/A$a;->EXTERNAL_PROPERTY:Lhd/A$a;

    .line 1918
    .line 1919
    if-eq v2, v3, :cond_87

    .line 1920
    .line 1921
    :cond_86
    :goto_39
    const/16 v26, 0x1

    .line 1922
    .line 1923
    goto :goto_3d

    .line 1924
    :cond_87
    invoke-virtual {v5}, Lvd/d;->b()Ljava/lang/String;

    .line 1925
    .line 1926
    .line 1927
    move-result-object v2

    .line 1928
    invoke-static {v2}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 1929
    .line 1930
    .line 1931
    move-result-object v2

    .line 1932
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1933
    .line 1934
    .line 1935
    move-result-object v3

    .line 1936
    :goto_3a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1937
    .line 1938
    .line 1939
    move-result v5

    .line 1940
    if-eqz v5, :cond_86

    .line 1941
    .line 1942
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v5

    .line 1946
    check-cast v5, Lxd/c;

    .line 1947
    .line 1948
    move-object/from16 v19, v3

    .line 1949
    .line 1950
    if-eq v5, v4, :cond_8b

    .line 1951
    .line 1952
    iget-object v3, v5, Lxd/c;->d:Lod/r;

    .line 1953
    .line 1954
    if-eqz v3, :cond_88

    .line 1955
    .line 1956
    invoke-virtual {v3, v2}, Lod/r;->equals(Ljava/lang/Object;)Z

    .line 1957
    .line 1958
    .line 1959
    move-result v3

    .line 1960
    goto :goto_3c

    .line 1961
    :cond_88
    iget-object v3, v5, Lxd/c;->c:Ljd/e;

    .line 1962
    .line 1963
    iget-object v3, v3, Ljd/e;->a:Ljava/lang/String;

    .line 1964
    .line 1965
    iget-object v5, v2, Lod/r;->a:Ljava/lang/String;

    .line 1966
    .line 1967
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1968
    .line 1969
    .line 1970
    move-result v3

    .line 1971
    if-eqz v3, :cond_8a

    .line 1972
    .line 1973
    iget-object v3, v2, Lod/r;->b:Ljava/lang/String;

    .line 1974
    .line 1975
    if-eqz v3, :cond_89

    .line 1976
    .line 1977
    goto :goto_3b

    .line 1978
    :cond_89
    const/4 v3, 0x1

    .line 1979
    goto :goto_3c

    .line 1980
    :cond_8a
    :goto_3b
    const/4 v3, 0x0

    .line 1981
    :goto_3c
    if-eqz v3, :cond_8b

    .line 1982
    .line 1983
    const/4 v3, 0x0

    .line 1984
    iput-object v3, v4, Lxd/c;->y:Lvd/d;

    .line 1985
    .line 1986
    goto :goto_39

    .line 1987
    :cond_8b
    move-object/from16 v3, v19

    .line 1988
    .line 1989
    goto :goto_3a

    .line 1990
    :cond_8c
    move/from16 v18, v3

    .line 1991
    .line 1992
    goto :goto_39

    .line 1993
    :goto_3d
    add-int/lit8 v3, v18, 0x1

    .line 1994
    .line 1995
    move/from16 v2, p4

    .line 1996
    .line 1997
    goto :goto_38

    .line 1998
    :cond_8d
    :goto_3e
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 1999
    .line 2000
    .line 2001
    move-result-object v2

    .line 2002
    invoke-virtual {v2, v11, v12, v15}, Lod/a;->a(Lqd/f;Lud/a;Ljava/util/ArrayList;)V

    .line 2003
    .line 2004
    .line 2005
    iget-object v2, v14, Lod/g;->b:Ljava/lang/Class;

    .line 2006
    .line 2007
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 2008
    .line 2009
    .line 2010
    move-result-object v2

    .line 2011
    invoke-virtual {v2, v12}, Lod/a;->x(Lde/f;)Lhd/n$a;

    .line 2012
    .line 2013
    .line 2014
    move-result-object v2

    .line 2015
    iget-object v3, v11, Lqd/g;->h:Lqd/d;

    .line 2016
    .line 2017
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2018
    .line 2019
    .line 2020
    sget-object v3, Lhd/n$a;->f:Lhd/n$a;

    .line 2021
    .line 2022
    if-nez v2, :cond_8e

    .line 2023
    .line 2024
    const/4 v2, 0x0

    .line 2025
    :cond_8e
    if-eqz v2, :cond_91

    .line 2026
    .line 2027
    iget-boolean v3, v2, Lhd/n$a;->c:Z

    .line 2028
    .line 2029
    if-eqz v3, :cond_8f

    .line 2030
    .line 2031
    sget-object v2, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 2032
    .line 2033
    goto :goto_3f

    .line 2034
    :cond_8f
    iget-object v2, v2, Lhd/n$a;->a:Ljava/util/Set;

    .line 2035
    .line 2036
    :goto_3f
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 2037
    .line 2038
    .line 2039
    move-result v3

    .line 2040
    if-nez v3, :cond_91

    .line 2041
    .line 2042
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2043
    .line 2044
    .line 2045
    move-result-object v3

    .line 2046
    :cond_90
    :goto_40
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 2047
    .line 2048
    .line 2049
    move-result v4

    .line 2050
    if-eqz v4, :cond_91

    .line 2051
    .line 2052
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2053
    .line 2054
    .line 2055
    move-result-object v4

    .line 2056
    check-cast v4, Lxd/c;

    .line 2057
    .line 2058
    iget-object v4, v4, Lxd/c;->c:Ljd/e;

    .line 2059
    .line 2060
    iget-object v4, v4, Ljd/e;->a:Ljava/lang/String;

    .line 2061
    .line 2062
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2063
    .line 2064
    .line 2065
    move-result v4

    .line 2066
    if-eqz v4, :cond_90

    .line 2067
    .line 2068
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 2069
    .line 2070
    .line 2071
    goto :goto_40

    .line 2072
    :cond_91
    iget-object v2, v7, Lud/n;->i:Lud/v;

    .line 2073
    .line 2074
    if-nez v2, :cond_92

    .line 2075
    .line 2076
    move/from16 v31, v8

    .line 2077
    .line 2078
    move-object/from16 v18, v14

    .line 2079
    .line 2080
    const/4 v2, 0x0

    .line 2081
    goto/16 :goto_43

    .line 2082
    .line 2083
    :cond_92
    iget-object v3, v2, Lud/v;->d:Ljava/lang/Class;

    .line 2084
    .line 2085
    iget-object v4, v2, Lud/v;->b:Ljava/lang/Class;

    .line 2086
    .line 2087
    const-class v5, Lhd/I;

    .line 2088
    .line 2089
    move/from16 v31, v8

    .line 2090
    .line 2091
    iget-boolean v8, v2, Lud/v;->e:Z

    .line 2092
    .line 2093
    iget-object v2, v2, Lud/v;->a:Lod/r;

    .line 2094
    .line 2095
    if-ne v4, v5, :cond_96

    .line 2096
    .line 2097
    iget-object v2, v2, Lod/r;->a:Ljava/lang/String;

    .line 2098
    .line 2099
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 2100
    .line 2101
    .line 2102
    move-result v4

    .line 2103
    const/4 v5, 0x0

    .line 2104
    :goto_41
    if-eq v5, v4, :cond_95

    .line 2105
    .line 2106
    invoke-interface {v15, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v18

    .line 2110
    move/from16 p4, v4

    .line 2111
    .line 2112
    move-object/from16 v4, v18

    .line 2113
    .line 2114
    check-cast v4, Lxd/c;

    .line 2115
    .line 2116
    iget-object v6, v4, Lxd/c;->c:Ljd/e;

    .line 2117
    .line 2118
    iget-object v6, v6, Ljd/e;->a:Ljava/lang/String;

    .line 2119
    .line 2120
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2121
    .line 2122
    .line 2123
    move-result v6

    .line 2124
    if-eqz v6, :cond_94

    .line 2125
    .line 2126
    if-lez v5, :cond_93

    .line 2127
    .line 2128
    invoke-interface {v15, v5}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 2129
    .line 2130
    .line 2131
    const/4 v2, 0x0

    .line 2132
    invoke-interface {v15, v2, v4}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 2133
    .line 2134
    .line 2135
    :cond_93
    new-instance v2, Lyd/k;

    .line 2136
    .line 2137
    invoke-direct {v2, v3, v4}, Lyd/k;-><init>(Ljava/lang/Class;Lxd/c;)V

    .line 2138
    .line 2139
    .line 2140
    iget-object v3, v4, Lxd/c;->e:Lod/g;

    .line 2141
    .line 2142
    const/4 v4, 0x0

    .line 2143
    invoke-static {v3, v4, v2, v8}, Lyd/j;->a(Lod/g;Lod/r;Lhd/G;Z)Lyd/j;

    .line 2144
    .line 2145
    .line 2146
    move-result-object v2

    .line 2147
    move-object/from16 v18, v14

    .line 2148
    .line 2149
    goto :goto_43

    .line 2150
    :cond_94
    const/16 v26, 0x1

    .line 2151
    .line 2152
    add-int/lit8 v5, v5, 0x1

    .line 2153
    .line 2154
    move-object/from16 v6, p2

    .line 2155
    .line 2156
    move/from16 v4, p4

    .line 2157
    .line 2158
    goto :goto_41

    .line 2159
    :cond_95
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2160
    .line 2161
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2162
    .line 2163
    const-string v3, "Invalid Object Id definition for "

    .line 2164
    .line 2165
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2166
    .line 2167
    .line 2168
    iget-object v3, v14, Lod/g;->b:Ljava/lang/Class;

    .line 2169
    .line 2170
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 2171
    .line 2172
    .line 2173
    move-result-object v3

    .line 2174
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2175
    .line 2176
    .line 2177
    const-string v3, ": cannot find property with name \'"

    .line 2178
    .line 2179
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2180
    .line 2181
    .line 2182
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2183
    .line 2184
    .line 2185
    const-string v2, "\'"

    .line 2186
    .line 2187
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2188
    .line 2189
    .line 2190
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2191
    .line 2192
    .line 2193
    move-result-object v1

    .line 2194
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2195
    .line 2196
    .line 2197
    throw v0

    .line 2198
    :cond_96
    if-nez v4, :cond_97

    .line 2199
    .line 2200
    move-object/from16 v18, v14

    .line 2201
    .line 2202
    const/4 v5, 0x0

    .line 2203
    goto :goto_42

    .line 2204
    :cond_97
    invoke-virtual {v1}, Lod/w;->o()LAd/n;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v5

    .line 2208
    sget-object v6, LAd/n;->d:LAd/m;

    .line 2209
    .line 2210
    move-object/from16 v18, v14

    .line 2211
    .line 2212
    const/4 v14, 0x0

    .line 2213
    invoke-virtual {v5, v14, v4, v6}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 2214
    .line 2215
    .line 2216
    move-result-object v5

    .line 2217
    :goto_42
    invoke-virtual {v1}, Lod/w;->o()LAd/n;

    .line 2218
    .line 2219
    .line 2220
    move-result-object v6

    .line 2221
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2222
    .line 2223
    .line 2224
    const-class v6, Lhd/G;

    .line 2225
    .line 2226
    invoke-static {v6, v5}, LAd/n;->h(Ljava/lang/Class;Lod/g;)[Lod/g;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v5

    .line 2230
    const/16 v16, 0x0

    .line 2231
    .line 2232
    aget-object v5, v5, v16

    .line 2233
    .line 2234
    invoke-virtual {v11}, Lqd/f;->e()V

    .line 2235
    .line 2236
    .line 2237
    sget-object v6, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 2238
    .line 2239
    invoke-virtual {v11, v6}, Lqd/f;->g(Lod/n;)Z

    .line 2240
    .line 2241
    .line 2242
    move-result v6

    .line 2243
    invoke-static {v4, v6}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 2244
    .line 2245
    .line 2246
    move-result-object v4

    .line 2247
    check-cast v4, Lhd/G;

    .line 2248
    .line 2249
    invoke-virtual {v4, v3}, Lhd/G;->b(Ljava/lang/Class;)Lyd/k;

    .line 2250
    .line 2251
    .line 2252
    move-result-object v3

    .line 2253
    invoke-static {v5, v2, v3, v8}, Lyd/j;->a(Lod/g;Lod/r;Lhd/G;Z)Lyd/j;

    .line 2254
    .line 2255
    .line 2256
    move-result-object v2

    .line 2257
    :goto_43
    iput-object v2, v10, Lxd/e;->h:Lyd/j;

    .line 2258
    .line 2259
    iput-object v15, v10, Lxd/e;->c:Ljava/util/List;

    .line 2260
    .line 2261
    invoke-virtual {v11}, Lqd/f;->c()Lod/a;

    .line 2262
    .line 2263
    .line 2264
    move-result-object v2

    .line 2265
    invoke-virtual {v2, v12}, Lod/a;->g(Lde/f;)Ljava/lang/Object;

    .line 2266
    .line 2267
    .line 2268
    move-result-object v2

    .line 2269
    iput-object v2, v10, Lxd/e;->f:Ljava/lang/Object;

    .line 2270
    .line 2271
    iget-object v2, v7, Lud/n;->b:Lud/w;

    .line 2272
    .line 2273
    if-nez v2, :cond_99

    .line 2274
    .line 2275
    :cond_98
    const/4 v2, 0x0

    .line 2276
    goto :goto_44

    .line 2277
    :cond_99
    iget-boolean v3, v2, Lud/w;->j:Z

    .line 2278
    .line 2279
    if-nez v3, :cond_9a

    .line 2280
    .line 2281
    invoke-virtual {v2}, Lud/w;->f()V

    .line 2282
    .line 2283
    .line 2284
    :cond_9a
    iget-object v3, v2, Lud/w;->m:Ljava/util/LinkedList;

    .line 2285
    .line 2286
    if-eqz v3, :cond_98

    .line 2287
    .line 2288
    invoke-virtual {v3}, Ljava/util/LinkedList;->size()I

    .line 2289
    .line 2290
    .line 2291
    move-result v3

    .line 2292
    const/4 v15, 0x1

    .line 2293
    if-gt v3, v15, :cond_9b

    .line 2294
    .line 2295
    iget-object v2, v2, Lud/w;->m:Ljava/util/LinkedList;

    .line 2296
    .line 2297
    invoke-virtual {v2}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    .line 2298
    .line 2299
    .line 2300
    move-result-object v2

    .line 2301
    check-cast v2, Lud/g;

    .line 2302
    .line 2303
    goto :goto_44

    .line 2304
    :cond_9b
    iget-object v0, v2, Lud/w;->m:Ljava/util/LinkedList;

    .line 2305
    .line 2306
    const/4 v14, 0x0

    .line 2307
    invoke-virtual {v0, v14}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 2308
    .line 2309
    .line 2310
    move-result-object v0

    .line 2311
    iget-object v1, v2, Lud/w;->m:Ljava/util/LinkedList;

    .line 2312
    .line 2313
    invoke-virtual {v1, v15}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 2314
    .line 2315
    .line 2316
    move-result-object v1

    .line 2317
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 2318
    .line 2319
    .line 2320
    move-result-object v0

    .line 2321
    const-string v1, "Multiple \'any-getters\' defined (%s vs %s)"

    .line 2322
    .line 2323
    invoke-virtual {v2, v1, v0}, Lud/w;->g(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2324
    .line 2325
    .line 2326
    const/16 v17, 0x0

    .line 2327
    .line 2328
    throw v17

    .line 2329
    :goto_44
    if-eqz v2, :cond_9d

    .line 2330
    .line 2331
    invoke-virtual {v2}, Lde/f;->T0()Ljava/lang/Class;

    .line 2332
    .line 2333
    .line 2334
    move-result-object v3

    .line 2335
    invoke-virtual {v13, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 2336
    .line 2337
    .line 2338
    move-result v3

    .line 2339
    if-eqz v3, :cond_9c

    .line 2340
    .line 2341
    goto :goto_45

    .line 2342
    :cond_9c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2343
    .line 2344
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2345
    .line 2346
    const-string v3, "Invalid \'any-getter\' annotation on method "

    .line 2347
    .line 2348
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2349
    .line 2350
    .line 2351
    invoke-virtual {v2}, Lde/f;->getName()Ljava/lang/String;

    .line 2352
    .line 2353
    .line 2354
    move-result-object v2

    .line 2355
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2356
    .line 2357
    .line 2358
    const-string v2, "(): return type is not instance of java.util.Map"

    .line 2359
    .line 2360
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2361
    .line 2362
    .line 2363
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2364
    .line 2365
    .line 2366
    move-result-object v1

    .line 2367
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2368
    .line 2369
    .line 2370
    throw v0

    .line 2371
    :cond_9d
    :goto_45
    if-eqz v2, :cond_9f

    .line 2372
    .line 2373
    invoke-virtual {v2}, Lde/f;->V0()Lod/g;

    .line 2374
    .line 2375
    .line 2376
    move-result-object v20

    .line 2377
    sget-object v3, Lod/n;->USE_STATIC_TYPING:Lod/n;

    .line 2378
    .line 2379
    invoke-virtual {v11, v3}, Lqd/f;->g(Lod/n;)Z

    .line 2380
    .line 2381
    .line 2382
    move-result v21

    .line 2383
    invoke-virtual/range {v20 .. v20}, Lod/g;->l1()Lod/g;

    .line 2384
    .line 2385
    .line 2386
    move-result-object v3

    .line 2387
    invoke-virtual {v0, v11, v3}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 2388
    .line 2389
    .line 2390
    move-result-object v22

    .line 2391
    invoke-static {v1, v2}, Lxd/b;->g(Lod/w;Lde/f;)Lod/l;

    .line 2392
    .line 2393
    .line 2394
    move-result-object v4

    .line 2395
    if-nez v4, :cond_9e

    .line 2396
    .line 2397
    const/16 v19, 0x0

    .line 2398
    .line 2399
    const/16 v23, 0x0

    .line 2400
    .line 2401
    const/16 v24, 0x0

    .line 2402
    .line 2403
    const/16 v25, 0x0

    .line 2404
    .line 2405
    invoke-static/range {v19 .. v25}, Lzd/t;->r(Ljava/util/Set;Lod/g;ZLvd/d;Lod/l;Lod/l;Ljava/lang/Object;)Lzd/t;

    .line 2406
    .line 2407
    .line 2408
    move-result-object v4

    .line 2409
    :cond_9e
    invoke-virtual {v2}, Lde/f;->getName()Ljava/lang/String;

    .line 2410
    .line 2411
    .line 2412
    move-result-object v5

    .line 2413
    invoke-static {v5}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 2414
    .line 2415
    .line 2416
    new-instance v5, Lod/c$a;

    .line 2417
    .line 2418
    sget-object v6, Lod/q;->j:Lod/q;

    .line 2419
    .line 2420
    invoke-direct {v5, v3, v2, v6}, Lod/c$a;-><init>(Lod/g;Lud/g;Lod/q;)V

    .line 2421
    .line 2422
    .line 2423
    new-instance v3, Lxd/a;

    .line 2424
    .line 2425
    invoke-direct {v3, v5, v2, v4}, Lxd/a;-><init>(Lod/c$a;Lud/g;Lod/l;)V

    .line 2426
    .line 2427
    .line 2428
    iput-object v3, v10, Lxd/e;->e:Lxd/a;

    .line 2429
    .line 2430
    :cond_9f
    iget-object v2, v10, Lxd/e;->c:Ljava/util/List;

    .line 2431
    .line 2432
    sget-object v3, Lod/n;->DEFAULT_VIEW_INCLUSION:Lod/n;

    .line 2433
    .line 2434
    invoke-virtual {v11, v3}, Lqd/f;->g(Lod/n;)Z

    .line 2435
    .line 2436
    .line 2437
    move-result v3

    .line 2438
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 2439
    .line 2440
    .line 2441
    move-result v4

    .line 2442
    new-array v5, v4, [Lxd/c;

    .line 2443
    .line 2444
    const/4 v6, 0x0

    .line 2445
    const/4 v8, 0x0

    .line 2446
    :goto_46
    if-ge v6, v4, :cond_a3

    .line 2447
    .line 2448
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2449
    .line 2450
    .line 2451
    move-result-object v13

    .line 2452
    check-cast v13, Lxd/c;

    .line 2453
    .line 2454
    iget-object v14, v13, Lxd/c;->Q:[Ljava/lang/Class;

    .line 2455
    .line 2456
    if-nez v14, :cond_a1

    .line 2457
    .line 2458
    if-eqz v3, :cond_a0

    .line 2459
    .line 2460
    aput-object v13, v5, v6

    .line 2461
    .line 2462
    :cond_a0
    move-object/from16 v19, v2

    .line 2463
    .line 2464
    const/4 v15, 0x1

    .line 2465
    goto :goto_48

    .line 2466
    :cond_a1
    const/4 v15, 0x1

    .line 2467
    add-int/2addr v8, v15

    .line 2468
    move-object/from16 v19, v2

    .line 2469
    .line 2470
    array-length v2, v14

    .line 2471
    if-ne v2, v15, :cond_a2

    .line 2472
    .line 2473
    new-instance v2, Lyd/e;

    .line 2474
    .line 2475
    const/16 v16, 0x0

    .line 2476
    .line 2477
    aget-object v14, v14, v16

    .line 2478
    .line 2479
    invoke-direct {v2, v14, v13}, Lyd/e;-><init>(Ljava/lang/Class;Lxd/c;)V

    .line 2480
    .line 2481
    .line 2482
    goto :goto_47

    .line 2483
    :cond_a2
    new-instance v2, Lyd/d;

    .line 2484
    .line 2485
    invoke-direct {v2, v13, v14}, Lyd/d;-><init>(Lxd/c;[Ljava/lang/Class;)V

    .line 2486
    .line 2487
    .line 2488
    :goto_47
    aput-object v2, v5, v6

    .line 2489
    .line 2490
    :goto_48
    add-int/2addr v6, v15

    .line 2491
    move-object/from16 v2, v19

    .line 2492
    .line 2493
    goto :goto_46

    .line 2494
    :cond_a3
    if-eqz v3, :cond_a4

    .line 2495
    .line 2496
    if-nez v8, :cond_a4

    .line 2497
    .line 2498
    goto :goto_49

    .line 2499
    :cond_a4
    iget-object v2, v10, Lxd/e;->c:Ljava/util/List;

    .line 2500
    .line 2501
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 2502
    .line 2503
    .line 2504
    move-result v2

    .line 2505
    if-ne v4, v2, :cond_b0

    .line 2506
    .line 2507
    iput-object v5, v10, Lxd/e;->d:[Lxd/c;

    .line 2508
    .line 2509
    :goto_49
    :try_start_2
    invoke-virtual {v10}, Lxd/e;->a()Lxd/d;

    .line 2510
    .line 2511
    .line 2512
    move-result-object v8
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 2513
    if-nez v8, :cond_a6

    .line 2514
    .line 2515
    iget-object v2, v12, Lud/a;->k:LBd/a;

    .line 2516
    .line 2517
    invoke-interface {v2}, LBd/a;->size()I

    .line 2518
    .line 2519
    .line 2520
    move-result v2

    .line 2521
    if-lez v2, :cond_a5

    .line 2522
    .line 2523
    const/4 v2, 0x1

    .line 2524
    goto :goto_4a

    .line 2525
    :cond_a5
    const/4 v2, 0x0

    .line 2526
    :goto_4a
    if-eqz v2, :cond_a6

    .line 2527
    .line 2528
    iget-object v2, v10, Lxd/e;->a:Lud/n;

    .line 2529
    .line 2530
    iget-object v2, v2, Lod/b;->a:Lod/g;

    .line 2531
    .line 2532
    new-instance v8, Lxd/d;

    .line 2533
    .line 2534
    sget-object v3, Lzd/d;->l:[Lxd/c;

    .line 2535
    .line 2536
    const/4 v4, 0x0

    .line 2537
    invoke-direct {v8, v2, v4, v3, v4}, Lzd/d;-><init>(Lod/g;Lxd/e;[Lxd/c;[Lxd/c;)V

    .line 2538
    .line 2539
    .line 2540
    :cond_a6
    :goto_4b
    if-nez v8, :cond_af

    .line 2541
    .line 2542
    const-class v2, Ljava/util/Iterator;

    .line 2543
    .line 2544
    invoke-virtual {v2, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 2545
    .line 2546
    .line 2547
    move-result v3

    .line 2548
    if-eqz v3, :cond_a9

    .line 2549
    .line 2550
    iget-object v3, v11, Lqd/f;->b:Lqd/a;

    .line 2551
    .line 2552
    iget-object v3, v3, Lqd/a;->c:LAd/n;

    .line 2553
    .line 2554
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2555
    .line 2556
    .line 2557
    move-object/from16 v6, p2

    .line 2558
    .line 2559
    invoke-static {v2, v6}, LAd/n;->h(Ljava/lang/Class;Lod/g;)[Lod/g;

    .line 2560
    .line 2561
    .line 2562
    move-result-object v2

    .line 2563
    if-eqz v2, :cond_a8

    .line 2564
    .line 2565
    array-length v3, v2

    .line 2566
    const/4 v15, 0x1

    .line 2567
    if-eq v3, v15, :cond_a7

    .line 2568
    .line 2569
    goto :goto_4d

    .line 2570
    :cond_a7
    const/16 v16, 0x0

    .line 2571
    .line 2572
    aget-object v2, v2, v16

    .line 2573
    .line 2574
    :goto_4c
    move-object v7, v2

    .line 2575
    goto :goto_4e

    .line 2576
    :cond_a8
    :goto_4d
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 2577
    .line 2578
    .line 2579
    move-result-object v2

    .line 2580
    goto :goto_4c

    .line 2581
    :goto_4e
    new-instance v5, Lyd/h;

    .line 2582
    .line 2583
    invoke-virtual {v0, v11, v7}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 2584
    .line 2585
    .line 2586
    move-result-object v9

    .line 2587
    const-class v6, Ljava/util/Iterator;

    .line 2588
    .line 2589
    const/4 v10, 0x0

    .line 2590
    move/from16 v8, v31

    .line 2591
    .line 2592
    invoke-direct/range {v5 .. v10}, Lzd/b;-><init>(Ljava/lang/Class;Lod/g;ZLvd/d;Lod/l;)V

    .line 2593
    .line 2594
    .line 2595
    :goto_4f
    move-object v10, v5

    .line 2596
    goto :goto_53

    .line 2597
    :cond_a9
    move-object/from16 v6, p2

    .line 2598
    .line 2599
    move/from16 v8, v31

    .line 2600
    .line 2601
    const-class v2, Ljava/lang/Iterable;

    .line 2602
    .line 2603
    invoke-virtual {v2, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 2604
    .line 2605
    .line 2606
    move-result v3

    .line 2607
    if-eqz v3, :cond_ac

    .line 2608
    .line 2609
    iget-object v3, v11, Lqd/f;->b:Lqd/a;

    .line 2610
    .line 2611
    iget-object v3, v3, Lqd/a;->c:LAd/n;

    .line 2612
    .line 2613
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2614
    .line 2615
    .line 2616
    invoke-static {v2, v6}, LAd/n;->h(Ljava/lang/Class;Lod/g;)[Lod/g;

    .line 2617
    .line 2618
    .line 2619
    move-result-object v2

    .line 2620
    if-eqz v2, :cond_ab

    .line 2621
    .line 2622
    array-length v3, v2

    .line 2623
    const/4 v15, 0x1

    .line 2624
    if-eq v3, v15, :cond_aa

    .line 2625
    .line 2626
    goto :goto_51

    .line 2627
    :cond_aa
    const/16 v16, 0x0

    .line 2628
    .line 2629
    aget-object v2, v2, v16

    .line 2630
    .line 2631
    :goto_50
    move-object v7, v2

    .line 2632
    goto :goto_52

    .line 2633
    :cond_ab
    :goto_51
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 2634
    .line 2635
    .line 2636
    move-result-object v2

    .line 2637
    goto :goto_50

    .line 2638
    :goto_52
    new-instance v5, Lzd/r;

    .line 2639
    .line 2640
    invoke-virtual {v0, v11, v7}, Lxd/b;->e(Lod/u;Lod/g;)Lvd/d;

    .line 2641
    .line 2642
    .line 2643
    move-result-object v9

    .line 2644
    const-class v6, Ljava/lang/Iterable;

    .line 2645
    .line 2646
    const/4 v10, 0x0

    .line 2647
    invoke-direct/range {v5 .. v10}, Lzd/b;-><init>(Ljava/lang/Class;Lod/g;ZLvd/d;Lod/l;)V

    .line 2648
    .line 2649
    .line 2650
    goto :goto_4f

    .line 2651
    :cond_ac
    const-class v0, Ljava/lang/CharSequence;

    .line 2652
    .line 2653
    invoke-virtual {v0, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 2654
    .line 2655
    .line 2656
    move-result v0

    .line 2657
    if-eqz v0, :cond_ad

    .line 2658
    .line 2659
    sget-object v10, Lzd/X;->c:Lzd/X;

    .line 2660
    .line 2661
    goto :goto_53

    .line 2662
    :cond_ad
    const/4 v10, 0x0

    .line 2663
    :goto_53
    if-nez v10, :cond_ae

    .line 2664
    .line 2665
    move-object/from16 v2, v18

    .line 2666
    .line 2667
    iget-object v0, v2, Lod/g;->b:Ljava/lang/Class;

    .line 2668
    .line 2669
    invoke-virtual {v1, v0}, Lod/w;->p(Ljava/lang/Class;)Lod/l;

    .line 2670
    .line 2671
    .line 2672
    move-result-object v14

    .line 2673
    goto :goto_54

    .line 2674
    :cond_ae
    move-object v14, v10

    .line 2675
    goto :goto_54

    .line 2676
    :cond_af
    move-object v14, v8

    .line 2677
    goto :goto_54

    .line 2678
    :catch_2
    move-exception v0

    .line 2679
    move-object/from16 v2, v18

    .line 2680
    .line 2681
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2682
    .line 2683
    .line 2684
    move-result-object v3

    .line 2685
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 2686
    .line 2687
    .line 2688
    move-result-object v3

    .line 2689
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2690
    .line 2691
    .line 2692
    move-result-object v0

    .line 2693
    filled-new-array {v2, v3, v0}, [Ljava/lang/Object;

    .line 2694
    .line 2695
    .line 2696
    move-result-object v0

    .line 2697
    const-string v2, "Failed to construct BeanSerializer for %s: (%s) %s"

    .line 2698
    .line 2699
    invoke-virtual {v1, v7, v2, v0}, Lod/w;->w(Lud/n;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2700
    .line 2701
    .line 2702
    const/16 v17, 0x0

    .line 2703
    .line 2704
    throw v17

    .line 2705
    :cond_b0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2706
    .line 2707
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2708
    .line 2709
    .line 2710
    move-result-object v1

    .line 2711
    iget-object v2, v10, Lxd/e;->c:Ljava/util/List;

    .line 2712
    .line 2713
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 2714
    .line 2715
    .line 2716
    move-result v2

    .line 2717
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2718
    .line 2719
    .line 2720
    move-result-object v2

    .line 2721
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 2722
    .line 2723
    .line 2724
    move-result-object v1

    .line 2725
    const-string v2, "Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)"

    .line 2726
    .line 2727
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2728
    .line 2729
    .line 2730
    move-result-object v1

    .line 2731
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2732
    .line 2733
    .line 2734
    throw v0

    .line 2735
    :cond_b1
    move-object v14, v2

    .line 2736
    :cond_b2
    :goto_54
    return-object v14
.end method

.method public final k(Lod/w;Lod/g;)Lod/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/g;",
            ")",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lod/w;->a:Lod/u;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lod/u;->i(Lod/g;)Lud/n;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v1, Lud/n;->e:Lud/a;

    .line 8
    .line 9
    invoke-static {p1, v2}, Lxd/b;->g(Lod/w;Lde/f;)Lod/l;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    invoke-virtual {v0}, Lqd/f;->c()Lod/a;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    :try_start_0
    invoke-virtual {v4, v0, v2, p2}, Lod/a;->a0(Lqd/f;Lde/f;Lod/g;)Lod/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2
    :try_end_0
    .catch Lod/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    const/4 v4, 0x1

    .line 27
    if-ne v2, p2, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p2, p2, Lod/g;->b:Ljava/lang/Class;

    .line 31
    .line 32
    invoke-virtual {v2, p2}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-nez p2, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Lod/u;->i(Lod/g;)Lud/n;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_2
    move v6, v4

    .line 43
    :goto_0
    iget-object p2, v1, Lud/n;->d:Lod/a;

    .line 44
    .line 45
    if-nez p2, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    iget-object v7, v1, Lud/n;->e:Lud/a;

    .line 49
    .line 50
    invoke-virtual {p2, v7}, Lod/a;->E(Lde/f;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    if-nez p2, :cond_4

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    instance-of v7, p2, LBd/h;

    .line 58
    .line 59
    if-eqz v7, :cond_5

    .line 60
    .line 61
    move-object v5, p2

    .line 62
    check-cast v5, LBd/h;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_5
    check-cast p2, Ljava/lang/Class;

    .line 66
    .line 67
    const-class v7, LBd/h$a;

    .line 68
    .line 69
    if-eq p2, v7, :cond_8

    .line 70
    .line 71
    invoke-static {p2}, LBd/g;->l(Ljava/lang/Class;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-eqz v7, :cond_6

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_6
    const-class v5, LBd/h;

    .line 79
    .line 80
    invoke-virtual {v5, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_7

    .line 85
    .line 86
    iget-object v5, v1, Lud/n;->c:Lqd/f;

    .line 87
    .line 88
    invoke-virtual {v5}, Lqd/f;->e()V

    .line 89
    .line 90
    .line 91
    sget-object v7, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 92
    .line 93
    invoke-virtual {v5, v7}, Lqd/f;->g(Lod/n;)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    invoke-static {p2, v5}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    move-object v5, p2

    .line 102
    check-cast v5, LBd/h;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    new-instance p1, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v0, "AnnotationIntrospector returned Class "

    .line 110
    .line 111
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string p2, "; expected Class<Converter>"

    .line 122
    .line 123
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0

    .line 134
    :cond_8
    :goto_1
    if-nez v5, :cond_9

    .line 135
    .line 136
    invoke-virtual {p0, p1, v2, v1, v6}, Lxd/f;->j(Lod/w;Lod/g;Lud/n;Z)Lod/l;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_9
    invoke-virtual {p1}, Lod/w;->o()LAd/n;

    .line 142
    .line 143
    .line 144
    invoke-interface {v5}, LBd/h;->a()Lod/g;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    iget-object v2, v2, Lod/g;->b:Ljava/lang/Class;

    .line 149
    .line 150
    invoke-virtual {p2, v2}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_a

    .line 155
    .line 156
    invoke-virtual {v0, p2}, Lod/u;->i(Lod/g;)Lud/n;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    iget-object v0, v1, Lud/n;->e:Lud/a;

    .line 161
    .line 162
    invoke-static {p1, v0}, Lxd/b;->g(Lod/w;Lde/f;)Lod/l;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    :cond_a
    if-nez v3, :cond_b

    .line 167
    .line 168
    invoke-virtual {p2}, Lod/g;->y1()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_b

    .line 173
    .line 174
    invoke-virtual {p0, p1, p2, v1, v4}, Lxd/f;->j(Lod/w;Lod/g;Lud/n;Z)Lod/l;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    :cond_b
    new-instance p0, Lzd/M;

    .line 179
    .line 180
    invoke-direct {p0, v5, p2, v3}, Lzd/M;-><init>(LBd/h;Lod/g;Lod/l;)V

    .line 181
    .line 182
    .line 183
    return-object p0

    .line 184
    :catch_0
    move-exception p0

    .line 185
    invoke-virtual {p0}, Lod/i;->c()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    new-array p2, v6, [Ljava/lang/Object;

    .line 190
    .line 191
    invoke-virtual {p1, v1, p0, p2}, Lod/w;->w(Lud/n;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    throw v5
.end method

.method public final l()LBd/d;
    .locals 1

    .line 1
    new-instance p0, LBd/d;

    .line 2
    .line 3
    sget-object v0, Lqd/h;->a:[Lxd/m;

    .line 4
    .line 5
    invoke-direct {p0, v0}, LBd/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
