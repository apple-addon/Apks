.class public final Llk/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llk/a$a;
    }
.end annotation


# instance fields
.field public final a:Ljk/c;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljk/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Llk/a;->a:Ljk/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 31
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v1, Lok/f;->a:Lnk/e;

    .line 6
    .line 7
    iget-object v4, v0, Llk/a;->a:Ljk/c;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v4, :cond_4

    .line 12
    .line 13
    iget-object v7, v1, Lok/f;->e:Ljk/A;

    .line 14
    .line 15
    const-string v8, "request"

    .line 16
    .line 17
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v8, v7, Ljk/A;->a:Ljk/u;

    .line 21
    .line 22
    invoke-static {v8}, Ljk/c$b;->a(Ljk/u;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    :try_start_0
    iget-object v4, v4, Ljk/c;->a:Llk/d;

    .line 27
    .line 28
    invoke-virtual {v4, v9}, Llk/d;->h(Ljava/lang/String;)Llk/d$c;

    .line 29
    .line 30
    .line 31
    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 32
    if-nez v4, :cond_0

    .line 33
    .line 34
    move-object v2, v5

    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :cond_0
    :try_start_1
    new-instance v9, Ljk/c$c;

    .line 38
    .line 39
    iget-object v10, v4, Llk/d$c;->c:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    check-cast v10, Lwk/I;

    .line 46
    .line 47
    invoke-direct {v9, v10}, Ljk/c$c;-><init>(Lwk/I;)V

    .line 48
    .line 49
    .line 50
    iget-object v10, v9, Ljk/c$c;->b:Ljk/t;

    .line 51
    .line 52
    iget-object v11, v9, Ljk/c$c;->c:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v12, v9, Ljk/c$c;->a:Ljk/u;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 55
    .line 56
    iget-object v13, v9, Ljk/c$c;->g:Ljk/t;

    .line 57
    .line 58
    const-string v14, "Content-Type"

    .line 59
    .line 60
    invoke-virtual {v13, v14}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v14

    .line 64
    const-string v15, "Content-Length"

    .line 65
    .line 66
    invoke-virtual {v13, v15}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v15

    .line 70
    new-instance v6, Ljk/A$a;

    .line 71
    .line 72
    invoke-direct {v6}, Ljk/A$a;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v2, "url"

    .line 76
    .line 77
    invoke-static {v12, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iput-object v12, v6, Ljk/A$a;->a:Ljk/u;

    .line 81
    .line 82
    invoke-virtual {v6, v11, v5}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6, v10}, Ljk/A$a;->e(Ljk/t;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6}, Ljk/A$a;->b()Ljk/A;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    new-instance v6, Ljk/D$a;

    .line 93
    .line 94
    invoke-direct {v6}, Ljk/D$a;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object v2, v6, Ljk/D$a;->a:Ljk/A;

    .line 98
    .line 99
    iget-object v2, v9, Ljk/c$c;->d:Ljk/z;

    .line 100
    .line 101
    const-string v5, "protocol"

    .line 102
    .line 103
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iput-object v2, v6, Ljk/D$a;->b:Ljk/z;

    .line 107
    .line 108
    iget v2, v9, Ljk/c$c;->e:I

    .line 109
    .line 110
    iput v2, v6, Ljk/D$a;->c:I

    .line 111
    .line 112
    iget-object v2, v9, Ljk/c$c;->f:Ljava/lang/String;

    .line 113
    .line 114
    const-string v5, "message"

    .line 115
    .line 116
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iput-object v2, v6, Ljk/D$a;->d:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v6, v13}, Ljk/D$a;->c(Ljk/t;)V

    .line 122
    .line 123
    .line 124
    new-instance v2, Ljk/c$a;

    .line 125
    .line 126
    invoke-direct {v2, v4, v14, v15}, Ljk/c$a;-><init>(Llk/d$c;Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iput-object v2, v6, Ljk/D$a;->g:Ljk/F;

    .line 130
    .line 131
    iget-object v2, v9, Ljk/c$c;->h:Ljk/s;

    .line 132
    .line 133
    iput-object v2, v6, Ljk/D$a;->e:Ljk/s;

    .line 134
    .line 135
    iget-wide v4, v9, Ljk/c$c;->i:J

    .line 136
    .line 137
    iput-wide v4, v6, Ljk/D$a;->k:J

    .line 138
    .line 139
    iget-wide v4, v9, Ljk/c$c;->j:J

    .line 140
    .line 141
    iput-wide v4, v6, Ljk/D$a;->l:J

    .line 142
    .line 143
    invoke-virtual {v6}, Ljk/D$a;->a()Ljk/D;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v12, v8}, Ljk/u;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-eqz v4, :cond_3

    .line 152
    .line 153
    iget-object v4, v7, Ljk/A;->b:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-eqz v4, :cond_3

    .line 160
    .line 161
    iget-object v4, v2, Ljk/D;->f:Ljk/t;

    .line 162
    .line 163
    invoke-static {v4}, Ljk/c$b;->c(Ljk/t;)Ljava/util/Set;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    check-cast v4, Ljava/lang/Iterable;

    .line 168
    .line 169
    instance-of v5, v4, Ljava/util/Collection;

    .line 170
    .line 171
    if-eqz v5, :cond_1

    .line 172
    .line 173
    move-object v5, v4

    .line 174
    check-cast v5, Ljava/util/Collection;

    .line 175
    .line 176
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-eqz v5, :cond_1

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_1
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    if-eqz v5, :cond_5

    .line 192
    .line 193
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    check-cast v5, Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v10, v5}, Ljk/t;->s(Ljava/lang/String;)Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    iget-object v8, v7, Ljk/A;->c:Ljk/t;

    .line 204
    .line 205
    invoke-virtual {v8, v5}, Ljk/t;->s(Ljava/lang/String;)Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-nez v5, :cond_2

    .line 214
    .line 215
    :cond_3
    iget-object v2, v2, Ljk/D;->g:Ljk/F;

    .line 216
    .line 217
    if-eqz v2, :cond_4

    .line 218
    .line 219
    invoke-static {v2}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 220
    .line 221
    .line 222
    goto :goto_0

    .line 223
    :catch_0
    invoke-static {v4}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 224
    .line 225
    .line 226
    :catch_1
    :cond_4
    :goto_0
    const/4 v2, 0x0

    .line 227
    :cond_5
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 228
    .line 229
    .line 230
    move-result-wide v4

    .line 231
    iget-object v6, v1, Lok/f;->e:Ljk/A;

    .line 232
    .line 233
    const-string v7, "request"

    .line 234
    .line 235
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    if-eqz v2, :cond_c

    .line 239
    .line 240
    iget-wide v10, v2, Ljk/D;->l:J

    .line 241
    .line 242
    iget-wide v12, v2, Ljk/D;->x:J

    .line 243
    .line 244
    iget-object v14, v2, Ljk/D;->f:Ljk/t;

    .line 245
    .line 246
    invoke-virtual {v14}, Ljk/t;->size()I

    .line 247
    .line 248
    .line 249
    move-result v15

    .line 250
    const/4 v8, 0x0

    .line 251
    const/4 v9, -0x1

    .line 252
    const/16 v17, 0x0

    .line 253
    .line 254
    const/16 v18, 0x0

    .line 255
    .line 256
    const/16 v19, 0x0

    .line 257
    .line 258
    const/16 v20, 0x0

    .line 259
    .line 260
    const/16 v21, 0x0

    .line 261
    .line 262
    const/16 v22, 0x0

    .line 263
    .line 264
    :goto_2
    if-ge v8, v15, :cond_b

    .line 265
    .line 266
    invoke-virtual {v14, v8}, Ljk/t;->e(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    move-wide/from16 v25, v4

    .line 271
    .line 272
    invoke-virtual {v14, v8}, Ljk/t;->q(I)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    const-string v5, "Date"

    .line 277
    .line 278
    move/from16 v27, v8

    .line 279
    .line 280
    const/4 v8, 0x1

    .line 281
    invoke-static {v7, v5, v8}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    if-eqz v5, :cond_6

    .line 286
    .line 287
    invoke-static {v4}, Lok/c;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    move-object/from16 v22, v4

    .line 292
    .line 293
    move-object/from16 v17, v5

    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_6
    const-string v5, "Expires"

    .line 297
    .line 298
    invoke-static {v7, v5, v8}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-eqz v5, :cond_7

    .line 303
    .line 304
    invoke-static {v4}, Lok/c;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    move-object/from16 v19, v4

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_7
    const-string v5, "Last-Modified"

    .line 312
    .line 313
    invoke-static {v7, v5, v8}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 314
    .line 315
    .line 316
    move-result v5

    .line 317
    if-eqz v5, :cond_8

    .line 318
    .line 319
    invoke-static {v4}, Lok/c;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    move-object/from16 v21, v4

    .line 324
    .line 325
    move-object/from16 v18, v5

    .line 326
    .line 327
    goto :goto_3

    .line 328
    :cond_8
    const-string v5, "ETag"

    .line 329
    .line 330
    invoke-static {v7, v5, v8}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 331
    .line 332
    .line 333
    move-result v5

    .line 334
    if-eqz v5, :cond_9

    .line 335
    .line 336
    move-object/from16 v20, v4

    .line 337
    .line 338
    goto :goto_3

    .line 339
    :cond_9
    const-string v5, "Age"

    .line 340
    .line 341
    invoke-static {v7, v5, v8}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-eqz v5, :cond_a

    .line 346
    .line 347
    const/4 v5, -0x1

    .line 348
    invoke-static {v5, v4}, Lkk/b;->y(ILjava/lang/String;)I

    .line 349
    .line 350
    .line 351
    move-result v9

    .line 352
    :cond_a
    :goto_3
    add-int/lit8 v4, v27, 0x1

    .line 353
    .line 354
    move v8, v4

    .line 355
    move-wide/from16 v4, v25

    .line 356
    .line 357
    goto :goto_2

    .line 358
    :cond_b
    :goto_4
    move-wide/from16 v25, v4

    .line 359
    .line 360
    goto :goto_5

    .line 361
    :cond_c
    const/4 v9, -0x1

    .line 362
    const-wide/16 v10, 0x0

    .line 363
    .line 364
    const-wide/16 v12, 0x0

    .line 365
    .line 366
    const/16 v17, 0x0

    .line 367
    .line 368
    const/16 v18, 0x0

    .line 369
    .line 370
    const/16 v19, 0x0

    .line 371
    .line 372
    const/16 v20, 0x0

    .line 373
    .line 374
    const/16 v21, 0x0

    .line 375
    .line 376
    const/16 v22, 0x0

    .line 377
    .line 378
    goto :goto_4

    .line 379
    :goto_5
    if-nez v2, :cond_d

    .line 380
    .line 381
    new-instance v4, Llk/c;

    .line 382
    .line 383
    const/4 v5, 0x0

    .line 384
    invoke-direct {v4, v6, v5}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 385
    .line 386
    .line 387
    goto/16 :goto_14

    .line 388
    .line 389
    :cond_d
    const/4 v5, 0x0

    .line 390
    iget-object v4, v6, Ljk/A;->a:Ljk/u;

    .line 391
    .line 392
    iget-boolean v4, v4, Ljk/u;->j:Z

    .line 393
    .line 394
    if-eqz v4, :cond_e

    .line 395
    .line 396
    iget-object v4, v2, Ljk/D;->e:Ljk/s;

    .line 397
    .line 398
    if-nez v4, :cond_e

    .line 399
    .line 400
    new-instance v4, Llk/c;

    .line 401
    .line 402
    invoke-direct {v4, v6, v5}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 403
    .line 404
    .line 405
    goto/16 :goto_14

    .line 406
    .line 407
    :cond_e
    invoke-static {v6, v2}, Llk/c$a;->a(Ljk/A;Ljk/D;)Z

    .line 408
    .line 409
    .line 410
    move-result v4

    .line 411
    if-nez v4, :cond_f

    .line 412
    .line 413
    new-instance v4, Llk/c;

    .line 414
    .line 415
    invoke-direct {v4, v6, v5}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 416
    .line 417
    .line 418
    goto/16 :goto_14

    .line 419
    .line 420
    :cond_f
    invoke-virtual {v6}, Ljk/A;->a()Ljk/d;

    .line 421
    .line 422
    .line 423
    move-result-object v4

    .line 424
    iget-boolean v5, v4, Ljk/d;->a:Z

    .line 425
    .line 426
    if-nez v5, :cond_24

    .line 427
    .line 428
    const-string v5, "If-Modified-Since"

    .line 429
    .line 430
    iget-object v7, v6, Ljk/A;->c:Ljk/t;

    .line 431
    .line 432
    invoke-virtual {v7, v5}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    if-nez v7, :cond_24

    .line 437
    .line 438
    const-string v7, "If-None-Match"

    .line 439
    .line 440
    iget-object v8, v6, Ljk/A;->c:Ljk/t;

    .line 441
    .line 442
    invoke-virtual {v8, v7}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v8

    .line 446
    if-eqz v8, :cond_10

    .line 447
    .line 448
    goto/16 :goto_13

    .line 449
    .line 450
    :cond_10
    invoke-virtual {v2}, Ljk/D;->a()Ljk/d;

    .line 451
    .line 452
    .line 453
    move-result-object v8

    .line 454
    if-eqz v17, :cond_11

    .line 455
    .line 456
    invoke-virtual/range {v17 .. v17}, Ljava/util/Date;->getTime()J

    .line 457
    .line 458
    .line 459
    move-result-wide v14

    .line 460
    sub-long v14, v12, v14

    .line 461
    .line 462
    move-wide/from16 v27, v10

    .line 463
    .line 464
    const-wide/16 v10, 0x0

    .line 465
    .line 466
    invoke-static {v10, v11, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 467
    .line 468
    .line 469
    move-result-wide v14

    .line 470
    :goto_6
    const/4 v10, -0x1

    .line 471
    goto :goto_7

    .line 472
    :cond_11
    move-wide/from16 v27, v10

    .line 473
    .line 474
    const-wide/16 v14, 0x0

    .line 475
    .line 476
    goto :goto_6

    .line 477
    :goto_7
    if-eq v9, v10, :cond_12

    .line 478
    .line 479
    sget-object v10, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 480
    .line 481
    move-wide/from16 v29, v12

    .line 482
    .line 483
    int-to-long v11, v9

    .line 484
    invoke-virtual {v10, v11, v12}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 485
    .line 486
    .line 487
    move-result-wide v9

    .line 488
    invoke-static {v14, v15, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 489
    .line 490
    .line 491
    move-result-wide v14

    .line 492
    goto :goto_8

    .line 493
    :cond_12
    move-wide/from16 v29, v12

    .line 494
    .line 495
    :goto_8
    sub-long v12, v29, v27

    .line 496
    .line 497
    sub-long v9, v25, v29

    .line 498
    .line 499
    add-long/2addr v14, v12

    .line 500
    add-long/2addr v14, v9

    .line 501
    invoke-virtual {v2}, Ljk/D;->a()Ljk/d;

    .line 502
    .line 503
    .line 504
    move-result-object v9

    .line 505
    iget v9, v9, Ljk/d;->c:I

    .line 506
    .line 507
    const/4 v10, -0x1

    .line 508
    if-eq v9, v10, :cond_13

    .line 509
    .line 510
    sget-object v10, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 511
    .line 512
    int-to-long v11, v9

    .line 513
    invoke-virtual {v10, v11, v12}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 514
    .line 515
    .line 516
    move-result-wide v9

    .line 517
    move-wide v10, v9

    .line 518
    :goto_9
    const-wide/16 v23, 0x0

    .line 519
    .line 520
    goto :goto_e

    .line 521
    :cond_13
    if-eqz v19, :cond_16

    .line 522
    .line 523
    if-eqz v17, :cond_14

    .line 524
    .line 525
    invoke-virtual/range {v17 .. v17}, Ljava/util/Date;->getTime()J

    .line 526
    .line 527
    .line 528
    move-result-wide v12

    .line 529
    goto :goto_a

    .line 530
    :cond_14
    move-wide/from16 v12, v29

    .line 531
    .line 532
    :goto_a
    invoke-virtual/range {v19 .. v19}, Ljava/util/Date;->getTime()J

    .line 533
    .line 534
    .line 535
    move-result-wide v9

    .line 536
    sub-long v10, v9, v12

    .line 537
    .line 538
    const-wide/16 v23, 0x0

    .line 539
    .line 540
    cmp-long v9, v10, v23

    .line 541
    .line 542
    if-lez v9, :cond_15

    .line 543
    .line 544
    goto :goto_9

    .line 545
    :cond_15
    const-wide/16 v10, 0x0

    .line 546
    .line 547
    goto :goto_9

    .line 548
    :cond_16
    if-eqz v18, :cond_1a

    .line 549
    .line 550
    iget-object v9, v2, Ljk/D;->a:Ljk/A;

    .line 551
    .line 552
    iget-object v9, v9, Ljk/A;->a:Ljk/u;

    .line 553
    .line 554
    iget-object v9, v9, Ljk/u;->g:Ljava/util/ArrayList;

    .line 555
    .line 556
    if-nez v9, :cond_17

    .line 557
    .line 558
    const/4 v9, 0x0

    .line 559
    goto :goto_b

    .line 560
    :cond_17
    new-instance v10, Ljava/lang/StringBuilder;

    .line 561
    .line 562
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 563
    .line 564
    .line 565
    invoke-static {v9, v10}, Ljk/u$b;->e(Ljava/util/ArrayList;Ljava/lang/StringBuilder;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v9

    .line 572
    :goto_b
    if-nez v9, :cond_1a

    .line 573
    .line 574
    if-eqz v17, :cond_18

    .line 575
    .line 576
    invoke-virtual/range {v17 .. v17}, Ljava/util/Date;->getTime()J

    .line 577
    .line 578
    .line 579
    move-result-wide v10

    .line 580
    goto :goto_c

    .line 581
    :cond_18
    move-wide/from16 v10, v27

    .line 582
    .line 583
    :goto_c
    invoke-virtual/range {v18 .. v18}, Ljava/util/Date;->getTime()J

    .line 584
    .line 585
    .line 586
    move-result-wide v12

    .line 587
    sub-long/2addr v10, v12

    .line 588
    const-wide/16 v23, 0x0

    .line 589
    .line 590
    cmp-long v9, v10, v23

    .line 591
    .line 592
    if-lez v9, :cond_19

    .line 593
    .line 594
    const/16 v9, 0xa

    .line 595
    .line 596
    int-to-long v12, v9

    .line 597
    div-long/2addr v10, v12

    .line 598
    goto :goto_e

    .line 599
    :cond_19
    :goto_d
    move-wide/from16 v10, v23

    .line 600
    .line 601
    goto :goto_e

    .line 602
    :cond_1a
    const-wide/16 v23, 0x0

    .line 603
    .line 604
    goto :goto_d

    .line 605
    :goto_e
    iget v9, v4, Ljk/d;->c:I

    .line 606
    .line 607
    const/4 v12, -0x1

    .line 608
    if-eq v9, v12, :cond_1b

    .line 609
    .line 610
    sget-object v13, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 611
    .line 612
    move-wide/from16 v25, v14

    .line 613
    .line 614
    int-to-long v14, v9

    .line 615
    invoke-virtual {v13, v14, v15}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 616
    .line 617
    .line 618
    move-result-wide v13

    .line 619
    invoke-static {v10, v11, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 620
    .line 621
    .line 622
    move-result-wide v10

    .line 623
    goto :goto_f

    .line 624
    :cond_1b
    move-wide/from16 v25, v14

    .line 625
    .line 626
    :goto_f
    iget v9, v4, Ljk/d;->i:I

    .line 627
    .line 628
    if-eq v9, v12, :cond_1c

    .line 629
    .line 630
    sget-object v13, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 631
    .line 632
    int-to-long v14, v9

    .line 633
    invoke-virtual {v13, v14, v15}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 634
    .line 635
    .line 636
    move-result-wide v13

    .line 637
    goto :goto_10

    .line 638
    :cond_1c
    move-wide/from16 v13, v23

    .line 639
    .line 640
    :goto_10
    iget-boolean v9, v8, Ljk/d;->g:Z

    .line 641
    .line 642
    if-nez v9, :cond_1d

    .line 643
    .line 644
    iget v4, v4, Ljk/d;->h:I

    .line 645
    .line 646
    if-eq v4, v12, :cond_1d

    .line 647
    .line 648
    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 649
    .line 650
    move-object v12, v5

    .line 651
    int-to-long v4, v4

    .line 652
    invoke-virtual {v9, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 653
    .line 654
    .line 655
    move-result-wide v4

    .line 656
    goto :goto_11

    .line 657
    :cond_1d
    move-object v12, v5

    .line 658
    move-wide/from16 v4, v23

    .line 659
    .line 660
    :goto_11
    iget-boolean v8, v8, Ljk/d;->a:Z

    .line 661
    .line 662
    if-nez v8, :cond_20

    .line 663
    .line 664
    add-long v14, v25, v13

    .line 665
    .line 666
    add-long/2addr v4, v10

    .line 667
    cmp-long v4, v14, v4

    .line 668
    .line 669
    if-gez v4, :cond_20

    .line 670
    .line 671
    invoke-virtual {v2}, Ljk/D;->h()Ljk/D$a;

    .line 672
    .line 673
    .line 674
    move-result-object v4

    .line 675
    cmp-long v5, v14, v10

    .line 676
    .line 677
    if-ltz v5, :cond_1e

    .line 678
    .line 679
    const-string v5, "110 HttpURLConnection \"Response is stale\""

    .line 680
    .line 681
    const-string v7, "Warning"

    .line 682
    .line 683
    iget-object v8, v4, Ljk/D$a;->f:Ljk/t$a;

    .line 684
    .line 685
    invoke-virtual {v8, v7, v5}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    :cond_1e
    const-wide/32 v7, 0x5265c00

    .line 689
    .line 690
    .line 691
    cmp-long v5, v25, v7

    .line 692
    .line 693
    if-lez v5, :cond_1f

    .line 694
    .line 695
    invoke-virtual {v2}, Ljk/D;->a()Ljk/d;

    .line 696
    .line 697
    .line 698
    move-result-object v5

    .line 699
    iget v5, v5, Ljk/d;->c:I

    .line 700
    .line 701
    const/4 v10, -0x1

    .line 702
    if-ne v5, v10, :cond_1f

    .line 703
    .line 704
    if-nez v19, :cond_1f

    .line 705
    .line 706
    const-string v5, "113 HttpURLConnection \"Heuristic expiration\""

    .line 707
    .line 708
    const-string v7, "Warning"

    .line 709
    .line 710
    iget-object v8, v4, Ljk/D$a;->f:Ljk/t$a;

    .line 711
    .line 712
    invoke-virtual {v8, v7, v5}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 713
    .line 714
    .line 715
    :cond_1f
    new-instance v5, Llk/c;

    .line 716
    .line 717
    invoke-virtual {v4}, Ljk/D$a;->a()Ljk/D;

    .line 718
    .line 719
    .line 720
    move-result-object v4

    .line 721
    const/4 v7, 0x0

    .line 722
    invoke-direct {v5, v7, v4}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 723
    .line 724
    .line 725
    move-object v4, v5

    .line 726
    move-object v5, v7

    .line 727
    goto :goto_14

    .line 728
    :cond_20
    if-eqz v20, :cond_21

    .line 729
    .line 730
    move-object v5, v7

    .line 731
    move-object/from16 v4, v20

    .line 732
    .line 733
    goto :goto_12

    .line 734
    :cond_21
    if-eqz v18, :cond_22

    .line 735
    .line 736
    move-object v5, v12

    .line 737
    move-object/from16 v4, v21

    .line 738
    .line 739
    goto :goto_12

    .line 740
    :cond_22
    if-eqz v17, :cond_23

    .line 741
    .line 742
    move-object v5, v12

    .line 743
    move-object/from16 v4, v22

    .line 744
    .line 745
    :goto_12
    iget-object v7, v6, Ljk/A;->c:Ljk/t;

    .line 746
    .line 747
    invoke-virtual {v7}, Ljk/t;->f()Ljk/t$a;

    .line 748
    .line 749
    .line 750
    move-result-object v7

    .line 751
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 752
    .line 753
    .line 754
    invoke-virtual {v7, v5, v4}, Ljk/t$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    invoke-virtual {v6}, Ljk/A;->b()Ljk/A$a;

    .line 758
    .line 759
    .line 760
    move-result-object v4

    .line 761
    invoke-virtual {v7}, Ljk/t$a;->e()Ljk/t;

    .line 762
    .line 763
    .line 764
    move-result-object v5

    .line 765
    invoke-virtual {v4, v5}, Ljk/A$a;->e(Ljk/t;)V

    .line 766
    .line 767
    .line 768
    invoke-virtual {v4}, Ljk/A$a;->b()Ljk/A;

    .line 769
    .line 770
    .line 771
    move-result-object v4

    .line 772
    new-instance v5, Llk/c;

    .line 773
    .line 774
    invoke-direct {v5, v4, v2}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 775
    .line 776
    .line 777
    move-object v4, v5

    .line 778
    const/4 v5, 0x0

    .line 779
    goto :goto_14

    .line 780
    :cond_23
    new-instance v4, Llk/c;

    .line 781
    .line 782
    const/4 v5, 0x0

    .line 783
    invoke-direct {v4, v6, v5}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 784
    .line 785
    .line 786
    goto :goto_14

    .line 787
    :cond_24
    :goto_13
    const/4 v5, 0x0

    .line 788
    new-instance v4, Llk/c;

    .line 789
    .line 790
    invoke-direct {v4, v6, v5}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 791
    .line 792
    .line 793
    :goto_14
    iget-object v7, v4, Llk/c;->a:Ljk/A;

    .line 794
    .line 795
    if-eqz v7, :cond_25

    .line 796
    .line 797
    invoke-virtual {v6}, Ljk/A;->a()Ljk/d;

    .line 798
    .line 799
    .line 800
    move-result-object v6

    .line 801
    iget-boolean v6, v6, Ljk/d;->j:Z

    .line 802
    .line 803
    if-eqz v6, :cond_25

    .line 804
    .line 805
    new-instance v4, Llk/c;

    .line 806
    .line 807
    invoke-direct {v4, v5, v5}, Llk/c;-><init>(Ljk/A;Ljk/D;)V

    .line 808
    .line 809
    .line 810
    :cond_25
    iget-object v6, v4, Llk/c;->a:Ljk/A;

    .line 811
    .line 812
    iget-object v4, v4, Llk/c;->b:Ljk/D;

    .line 813
    .line 814
    iget-object v7, v0, Llk/a;->a:Ljk/c;

    .line 815
    .line 816
    if-eqz v7, :cond_26

    .line 817
    .line 818
    monitor-enter v7

    .line 819
    monitor-exit v7

    .line 820
    :cond_26
    if-eqz v3, :cond_27

    .line 821
    .line 822
    move-object v7, v3

    .line 823
    goto :goto_15

    .line 824
    :cond_27
    move-object v7, v5

    .line 825
    :goto_15
    if-eqz v7, :cond_28

    .line 826
    .line 827
    iget-object v7, v7, Lnk/e;->d:Ljk/p;

    .line 828
    .line 829
    if-nez v7, :cond_29

    .line 830
    .line 831
    :cond_28
    sget-object v7, Ljk/p;->NONE:Ljk/p;

    .line 832
    .line 833
    :cond_29
    if-eqz v2, :cond_2a

    .line 834
    .line 835
    if-nez v4, :cond_2a

    .line 836
    .line 837
    iget-object v8, v2, Ljk/D;->g:Ljk/F;

    .line 838
    .line 839
    if-eqz v8, :cond_2a

    .line 840
    .line 841
    invoke-static {v8}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 842
    .line 843
    .line 844
    :cond_2a
    const-wide/16 v8, -0x1

    .line 845
    .line 846
    if-nez v6, :cond_2b

    .line 847
    .line 848
    if-nez v4, :cond_2b

    .line 849
    .line 850
    new-instance v0, Ljk/D$a;

    .line 851
    .line 852
    invoke-direct {v0}, Ljk/D$a;-><init>()V

    .line 853
    .line 854
    .line 855
    iget-object v1, v1, Lok/f;->e:Ljk/A;

    .line 856
    .line 857
    const-string v2, "request"

    .line 858
    .line 859
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 860
    .line 861
    .line 862
    iput-object v1, v0, Ljk/D$a;->a:Ljk/A;

    .line 863
    .line 864
    sget-object v1, Ljk/z;->HTTP_1_1:Ljk/z;

    .line 865
    .line 866
    const-string v2, "protocol"

    .line 867
    .line 868
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 869
    .line 870
    .line 871
    iput-object v1, v0, Ljk/D$a;->b:Ljk/z;

    .line 872
    .line 873
    const/16 v1, 0x1f8

    .line 874
    .line 875
    iput v1, v0, Ljk/D$a;->c:I

    .line 876
    .line 877
    const-string v1, "Unsatisfiable Request (only-if-cached)"

    .line 878
    .line 879
    iput-object v1, v0, Ljk/D$a;->d:Ljava/lang/String;

    .line 880
    .line 881
    sget-object v1, Lkk/b;->c:Ljk/E;

    .line 882
    .line 883
    iput-object v1, v0, Ljk/D$a;->g:Ljk/F;

    .line 884
    .line 885
    iput-wide v8, v0, Ljk/D$a;->k:J

    .line 886
    .line 887
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 888
    .line 889
    .line 890
    move-result-wide v1

    .line 891
    iput-wide v1, v0, Ljk/D$a;->l:J

    .line 892
    .line 893
    invoke-virtual {v0}, Ljk/D$a;->a()Ljk/D;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    invoke-virtual {v7, v3, v0}, Ljk/p;->satisfactionFailure(Ljk/e;Ljk/D;)V

    .line 898
    .line 899
    .line 900
    return-object v0

    .line 901
    :cond_2b
    if-nez v6, :cond_2c

    .line 902
    .line 903
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    invoke-virtual {v4}, Ljk/D;->h()Ljk/D$a;

    .line 907
    .line 908
    .line 909
    move-result-object v0

    .line 910
    invoke-static {v4}, Llk/a$a;->a(Ljk/D;)Ljk/D;

    .line 911
    .line 912
    .line 913
    move-result-object v1

    .line 914
    const-string v2, "cacheResponse"

    .line 915
    .line 916
    invoke-static {v2, v1}, Ljk/D$a;->b(Ljava/lang/String;Ljk/D;)V

    .line 917
    .line 918
    .line 919
    iput-object v1, v0, Ljk/D$a;->i:Ljk/D;

    .line 920
    .line 921
    invoke-virtual {v0}, Ljk/D$a;->a()Ljk/D;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    invoke-virtual {v7, v3, v0}, Ljk/p;->cacheHit(Ljk/e;Ljk/D;)V

    .line 926
    .line 927
    .line 928
    return-object v0

    .line 929
    :cond_2c
    if-eqz v4, :cond_2d

    .line 930
    .line 931
    invoke-virtual {v7, v3, v4}, Ljk/p;->cacheConditionalHit(Ljk/e;Ljk/D;)V

    .line 932
    .line 933
    .line 934
    goto :goto_16

    .line 935
    :cond_2d
    iget-object v10, v0, Llk/a;->a:Ljk/c;

    .line 936
    .line 937
    if-eqz v10, :cond_2e

    .line 938
    .line 939
    invoke-virtual {v7, v3}, Ljk/p;->cacheMiss(Ljk/e;)V

    .line 940
    .line 941
    .line 942
    :cond_2e
    :goto_16
    :try_start_2
    invoke-virtual {v1, v6}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 943
    .line 944
    .line 945
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 946
    if-eqz v4, :cond_3b

    .line 947
    .line 948
    iget v2, v1, Ljk/D;->d:I

    .line 949
    .line 950
    const/16 v10, 0x130

    .line 951
    .line 952
    if-ne v2, v10, :cond_3a

    .line 953
    .line 954
    invoke-virtual {v4}, Ljk/D;->h()Ljk/D$a;

    .line 955
    .line 956
    .line 957
    move-result-object v2

    .line 958
    iget-object v6, v4, Ljk/D;->f:Ljk/t;

    .line 959
    .line 960
    iget-object v8, v1, Ljk/D;->f:Ljk/t;

    .line 961
    .line 962
    new-instance v9, Ljk/t$a;

    .line 963
    .line 964
    invoke-direct {v9}, Ljk/t$a;-><init>()V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v6}, Ljk/t;->size()I

    .line 968
    .line 969
    .line 970
    move-result v10

    .line 971
    const/4 v11, 0x0

    .line 972
    :goto_17
    if-ge v11, v10, :cond_34

    .line 973
    .line 974
    invoke-virtual {v6, v11}, Ljk/t;->e(I)Ljava/lang/String;

    .line 975
    .line 976
    .line 977
    move-result-object v12

    .line 978
    invoke-virtual {v6, v11}, Ljk/t;->q(I)Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object v13

    .line 982
    const-string v14, "Warning"

    .line 983
    .line 984
    invoke-virtual {v14, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 985
    .line 986
    .line 987
    move-result v14

    .line 988
    if-eqz v14, :cond_30

    .line 989
    .line 990
    const-string v14, "1"

    .line 991
    .line 992
    const/4 v15, 0x0

    .line 993
    invoke-static {v13, v14, v15}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 994
    .line 995
    .line 996
    move-result v14

    .line 997
    if-eqz v14, :cond_31

    .line 998
    .line 999
    :cond_2f
    :goto_18
    const/16 v16, 0x1

    .line 1000
    .line 1001
    goto :goto_1a

    .line 1002
    :cond_30
    const/4 v15, 0x0

    .line 1003
    :cond_31
    const-string v14, "Content-Length"

    .line 1004
    .line 1005
    invoke-virtual {v14, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v14

    .line 1009
    if-nez v14, :cond_33

    .line 1010
    .line 1011
    const-string v14, "Content-Encoding"

    .line 1012
    .line 1013
    invoke-virtual {v14, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1014
    .line 1015
    .line 1016
    move-result v14

    .line 1017
    if-nez v14, :cond_33

    .line 1018
    .line 1019
    const-string v14, "Content-Type"

    .line 1020
    .line 1021
    invoke-virtual {v14, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v14

    .line 1025
    if-eqz v14, :cond_32

    .line 1026
    .line 1027
    goto :goto_19

    .line 1028
    :cond_32
    invoke-static {v12}, Llk/a$a;->b(Ljava/lang/String;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v14

    .line 1032
    if-eqz v14, :cond_33

    .line 1033
    .line 1034
    invoke-virtual {v8, v12}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v14

    .line 1038
    if-nez v14, :cond_2f

    .line 1039
    .line 1040
    :cond_33
    :goto_19
    invoke-virtual {v9, v12, v13}, Ljk/t$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1041
    .line 1042
    .line 1043
    goto :goto_18

    .line 1044
    :goto_1a
    add-int/lit8 v11, v11, 0x1

    .line 1045
    .line 1046
    goto :goto_17

    .line 1047
    :cond_34
    const/4 v15, 0x0

    .line 1048
    invoke-virtual {v8}, Ljk/t;->size()I

    .line 1049
    .line 1050
    .line 1051
    move-result v6

    .line 1052
    :goto_1b
    if-ge v15, v6, :cond_37

    .line 1053
    .line 1054
    invoke-virtual {v8, v15}, Ljk/t;->e(I)Ljava/lang/String;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v10

    .line 1058
    const-string v11, "Content-Length"

    .line 1059
    .line 1060
    invoke-virtual {v11, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1061
    .line 1062
    .line 1063
    move-result v11

    .line 1064
    if-nez v11, :cond_36

    .line 1065
    .line 1066
    const-string v11, "Content-Encoding"

    .line 1067
    .line 1068
    invoke-virtual {v11, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1069
    .line 1070
    .line 1071
    move-result v11

    .line 1072
    if-nez v11, :cond_36

    .line 1073
    .line 1074
    const-string v11, "Content-Type"

    .line 1075
    .line 1076
    invoke-virtual {v11, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1077
    .line 1078
    .line 1079
    move-result v11

    .line 1080
    if-eqz v11, :cond_35

    .line 1081
    .line 1082
    goto :goto_1c

    .line 1083
    :cond_35
    invoke-static {v10}, Llk/a$a;->b(Ljava/lang/String;)Z

    .line 1084
    .line 1085
    .line 1086
    move-result v11

    .line 1087
    if-eqz v11, :cond_36

    .line 1088
    .line 1089
    invoke-virtual {v8, v15}, Ljk/t;->q(I)Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v11

    .line 1093
    invoke-virtual {v9, v10, v11}, Ljk/t$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1094
    .line 1095
    .line 1096
    :cond_36
    :goto_1c
    const/16 v16, 0x1

    .line 1097
    .line 1098
    add-int/lit8 v15, v15, 0x1

    .line 1099
    .line 1100
    goto :goto_1b

    .line 1101
    :cond_37
    invoke-virtual {v9}, Ljk/t$a;->e()Ljk/t;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v6

    .line 1105
    invoke-virtual {v2, v6}, Ljk/D$a;->c(Ljk/t;)V

    .line 1106
    .line 1107
    .line 1108
    iget-wide v8, v1, Ljk/D;->l:J

    .line 1109
    .line 1110
    iput-wide v8, v2, Ljk/D$a;->k:J

    .line 1111
    .line 1112
    iget-wide v8, v1, Ljk/D;->x:J

    .line 1113
    .line 1114
    iput-wide v8, v2, Ljk/D$a;->l:J

    .line 1115
    .line 1116
    invoke-static {v4}, Llk/a$a;->a(Ljk/D;)Ljk/D;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v6

    .line 1120
    const-string v8, "cacheResponse"

    .line 1121
    .line 1122
    invoke-static {v8, v6}, Ljk/D$a;->b(Ljava/lang/String;Ljk/D;)V

    .line 1123
    .line 1124
    .line 1125
    iput-object v6, v2, Ljk/D$a;->i:Ljk/D;

    .line 1126
    .line 1127
    invoke-static {v1}, Llk/a$a;->a(Ljk/D;)Ljk/D;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v6

    .line 1131
    const-string v8, "networkResponse"

    .line 1132
    .line 1133
    invoke-static {v8, v6}, Ljk/D$a;->b(Ljava/lang/String;Ljk/D;)V

    .line 1134
    .line 1135
    .line 1136
    iput-object v6, v2, Ljk/D$a;->h:Ljk/D;

    .line 1137
    .line 1138
    invoke-virtual {v2}, Ljk/D$a;->a()Ljk/D;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v2

    .line 1142
    iget-object v1, v1, Ljk/D;->g:Ljk/F;

    .line 1143
    .line 1144
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1145
    .line 1146
    .line 1147
    invoke-virtual {v1}, Ljk/F;->close()V

    .line 1148
    .line 1149
    .line 1150
    iget-object v1, v0, Llk/a;->a:Ljk/c;

    .line 1151
    .line 1152
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1153
    .line 1154
    .line 1155
    monitor-enter v1

    .line 1156
    monitor-exit v1

    .line 1157
    iget-object v0, v0, Llk/a;->a:Ljk/c;

    .line 1158
    .line 1159
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1160
    .line 1161
    .line 1162
    new-instance v0, Ljk/c$c;

    .line 1163
    .line 1164
    invoke-direct {v0, v2}, Ljk/c$c;-><init>(Ljk/D;)V

    .line 1165
    .line 1166
    .line 1167
    const-string v1, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody"

    .line 1168
    .line 1169
    iget-object v4, v4, Ljk/D;->g:Ljk/F;

    .line 1170
    .line 1171
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1172
    .line 1173
    .line 1174
    check-cast v4, Ljk/c$a;

    .line 1175
    .line 1176
    iget-object v1, v4, Ljk/c$a;->a:Llk/d$c;

    .line 1177
    .line 1178
    :try_start_3
    iget-object v4, v1, Llk/d$c;->a:Ljava/lang/String;

    .line 1179
    .line 1180
    iget-wide v8, v1, Llk/d$c;->b:J

    .line 1181
    .line 1182
    iget-object v1, v1, Llk/d$c;->d:Llk/d;

    .line 1183
    .line 1184
    invoke-virtual {v1, v8, v9, v4}, Llk/d;->c(JLjava/lang/String;)Llk/d$a;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v5

    .line 1188
    if-nez v5, :cond_38

    .line 1189
    .line 1190
    goto :goto_1d

    .line 1191
    :cond_38
    invoke-virtual {v0, v5}, Ljk/c$c;->c(Llk/d$a;)V

    .line 1192
    .line 1193
    .line 1194
    invoke-virtual {v5}, Llk/d$a;->b()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 1195
    .line 1196
    .line 1197
    goto :goto_1d

    .line 1198
    :catch_2
    if-eqz v5, :cond_39

    .line 1199
    .line 1200
    :try_start_4
    invoke-virtual {v5}, Llk/d$a;->a()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 1201
    .line 1202
    .line 1203
    :catch_3
    :cond_39
    :goto_1d
    invoke-virtual {v7, v3, v2}, Ljk/p;->cacheHit(Ljk/e;Ljk/D;)V

    .line 1204
    .line 1205
    .line 1206
    return-object v2

    .line 1207
    :cond_3a
    iget-object v2, v4, Ljk/D;->g:Ljk/F;

    .line 1208
    .line 1209
    if-eqz v2, :cond_3b

    .line 1210
    .line 1211
    invoke-static {v2}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 1212
    .line 1213
    .line 1214
    :cond_3b
    invoke-virtual {v1}, Ljk/D;->h()Ljk/D$a;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v2

    .line 1218
    invoke-static {v4}, Llk/a$a;->a(Ljk/D;)Ljk/D;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v10

    .line 1222
    const-string v11, "cacheResponse"

    .line 1223
    .line 1224
    invoke-static {v11, v10}, Ljk/D$a;->b(Ljava/lang/String;Ljk/D;)V

    .line 1225
    .line 1226
    .line 1227
    iput-object v10, v2, Ljk/D$a;->i:Ljk/D;

    .line 1228
    .line 1229
    invoke-static {v1}, Llk/a$a;->a(Ljk/D;)Ljk/D;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v1

    .line 1233
    const-string v10, "networkResponse"

    .line 1234
    .line 1235
    invoke-static {v10, v1}, Ljk/D$a;->b(Ljava/lang/String;Ljk/D;)V

    .line 1236
    .line 1237
    .line 1238
    iput-object v1, v2, Ljk/D$a;->h:Ljk/D;

    .line 1239
    .line 1240
    invoke-virtual {v2}, Ljk/D$a;->a()Ljk/D;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v1

    .line 1244
    iget-object v2, v0, Llk/a;->a:Ljk/c;

    .line 1245
    .line 1246
    if-eqz v2, :cond_46

    .line 1247
    .line 1248
    invoke-static {v1}, Lok/e;->a(Ljk/D;)Z

    .line 1249
    .line 1250
    .line 1251
    move-result v2

    .line 1252
    if-eqz v2, :cond_44

    .line 1253
    .line 1254
    invoke-static {v6, v1}, Llk/c$a;->a(Ljk/A;Ljk/D;)Z

    .line 1255
    .line 1256
    .line 1257
    move-result v2

    .line 1258
    if-eqz v2, :cond_44

    .line 1259
    .line 1260
    iget-object v0, v0, Llk/a;->a:Ljk/c;

    .line 1261
    .line 1262
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1263
    .line 1264
    .line 1265
    iget-object v2, v1, Ljk/D;->a:Ljk/A;

    .line 1266
    .line 1267
    iget-object v6, v2, Ljk/A;->b:Ljava/lang/String;

    .line 1268
    .line 1269
    const-string v10, "method"

    .line 1270
    .line 1271
    invoke-static {v6, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1272
    .line 1273
    .line 1274
    const-string v10, "POST"

    .line 1275
    .line 1276
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1277
    .line 1278
    .line 1279
    move-result v10

    .line 1280
    if-nez v10, :cond_40

    .line 1281
    .line 1282
    const-string v10, "PATCH"

    .line 1283
    .line 1284
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1285
    .line 1286
    .line 1287
    move-result v10

    .line 1288
    if-nez v10, :cond_40

    .line 1289
    .line 1290
    const-string v10, "PUT"

    .line 1291
    .line 1292
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v10

    .line 1296
    if-nez v10, :cond_40

    .line 1297
    .line 1298
    const-string v10, "DELETE"

    .line 1299
    .line 1300
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1301
    .line 1302
    .line 1303
    move-result v10

    .line 1304
    if-nez v10, :cond_40

    .line 1305
    .line 1306
    const-string v10, "MOVE"

    .line 1307
    .line 1308
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1309
    .line 1310
    .line 1311
    move-result v10

    .line 1312
    if-eqz v10, :cond_3c

    .line 1313
    .line 1314
    goto :goto_1e

    .line 1315
    :cond_3c
    const-string v10, "GET"

    .line 1316
    .line 1317
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1318
    .line 1319
    .line 1320
    move-result v6

    .line 1321
    if-nez v6, :cond_3d

    .line 1322
    .line 1323
    goto :goto_1f

    .line 1324
    :cond_3d
    iget-object v6, v1, Ljk/D;->f:Ljk/t;

    .line 1325
    .line 1326
    invoke-static {v6}, Ljk/c$b;->c(Ljk/t;)Ljava/util/Set;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v6

    .line 1330
    const-string v10, "*"

    .line 1331
    .line 1332
    invoke-interface {v6, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1333
    .line 1334
    .line 1335
    move-result v6

    .line 1336
    if-eqz v6, :cond_3e

    .line 1337
    .line 1338
    goto :goto_1f

    .line 1339
    :cond_3e
    new-instance v6, Ljk/c$c;

    .line 1340
    .line 1341
    invoke-direct {v6, v1}, Ljk/c$c;-><init>(Ljk/D;)V

    .line 1342
    .line 1343
    .line 1344
    :try_start_5
    iget-object v10, v0, Ljk/c;->a:Llk/d;

    .line 1345
    .line 1346
    iget-object v2, v2, Ljk/A;->a:Ljk/u;

    .line 1347
    .line 1348
    invoke-static {v2}, Ljk/c$b;->a(Ljk/u;)Ljava/lang/String;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v2

    .line 1352
    sget-object v11, Llk/d;->U:LGj/n;

    .line 1353
    .line 1354
    invoke-virtual {v10, v8, v9, v2}, Llk/d;->c(JLjava/lang/String;)Llk/d$a;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v2
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 1358
    if-nez v2, :cond_3f

    .line 1359
    .line 1360
    goto :goto_1f

    .line 1361
    :cond_3f
    :try_start_6
    invoke-virtual {v6, v2}, Ljk/c$c;->c(Llk/d$a;)V

    .line 1362
    .line 1363
    .line 1364
    new-instance v6, Ljk/c$d;

    .line 1365
    .line 1366
    invoke-direct {v6, v0, v2}, Ljk/c$d;-><init>(Ljk/c;Llk/d$a;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    .line 1367
    .line 1368
    .line 1369
    move-object v5, v6

    .line 1370
    goto :goto_1f

    .line 1371
    :catch_4
    move-object v2, v5

    .line 1372
    :catch_5
    if-eqz v2, :cond_41

    .line 1373
    .line 1374
    :try_start_7
    invoke-virtual {v2}, Llk/d$a;->a()V

    .line 1375
    .line 1376
    .line 1377
    goto :goto_1f

    .line 1378
    :cond_40
    :goto_1e
    invoke-virtual {v0, v2}, Ljk/c;->a(Ljk/A;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_6

    .line 1379
    .line 1380
    .line 1381
    :catch_6
    :cond_41
    :goto_1f
    if-nez v5, :cond_42

    .line 1382
    .line 1383
    goto :goto_20

    .line 1384
    :cond_42
    iget-object v0, v5, Ljk/c$d;->c:Ljk/c$d$a;

    .line 1385
    .line 1386
    iget-object v2, v1, Ljk/D;->g:Ljk/F;

    .line 1387
    .line 1388
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1389
    .line 1390
    .line 1391
    invoke-virtual {v2}, Ljk/F;->h()Lwk/h;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v2

    .line 1395
    invoke-static {v0}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v0

    .line 1399
    new-instance v6, Llk/b;

    .line 1400
    .line 1401
    invoke-direct {v6, v2, v5, v0}, Llk/b;-><init>(Lwk/h;Ljk/c$d;Lwk/B;)V

    .line 1402
    .line 1403
    .line 1404
    const-string v0, "Content-Type"

    .line 1405
    .line 1406
    invoke-static {v0, v1}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 1407
    .line 1408
    .line 1409
    move-result-object v0

    .line 1410
    iget-object v2, v1, Ljk/D;->g:Ljk/F;

    .line 1411
    .line 1412
    invoke-virtual {v2}, Ljk/F;->b()J

    .line 1413
    .line 1414
    .line 1415
    move-result-wide v8

    .line 1416
    invoke-virtual {v1}, Ljk/D;->h()Ljk/D$a;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v1

    .line 1420
    new-instance v2, Lok/g;

    .line 1421
    .line 1422
    invoke-static {v6}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 1423
    .line 1424
    .line 1425
    move-result-object v5

    .line 1426
    invoke-direct {v2, v0, v8, v9, v5}, Lok/g;-><init>(Ljava/lang/String;JLwk/C;)V

    .line 1427
    .line 1428
    .line 1429
    iput-object v2, v1, Ljk/D$a;->g:Ljk/F;

    .line 1430
    .line 1431
    invoke-virtual {v1}, Ljk/D$a;->a()Ljk/D;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v1

    .line 1435
    :goto_20
    if-eqz v4, :cond_43

    .line 1436
    .line 1437
    invoke-virtual {v7, v3}, Ljk/p;->cacheMiss(Ljk/e;)V

    .line 1438
    .line 1439
    .line 1440
    :cond_43
    return-object v1

    .line 1441
    :cond_44
    iget-object v2, v6, Ljk/A;->b:Ljava/lang/String;

    .line 1442
    .line 1443
    const-string v3, "method"

    .line 1444
    .line 1445
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1446
    .line 1447
    .line 1448
    const-string v3, "POST"

    .line 1449
    .line 1450
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1451
    .line 1452
    .line 1453
    move-result v3

    .line 1454
    if-nez v3, :cond_45

    .line 1455
    .line 1456
    const-string v3, "PATCH"

    .line 1457
    .line 1458
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1459
    .line 1460
    .line 1461
    move-result v3

    .line 1462
    if-nez v3, :cond_45

    .line 1463
    .line 1464
    const-string v3, "PUT"

    .line 1465
    .line 1466
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1467
    .line 1468
    .line 1469
    move-result v3

    .line 1470
    if-nez v3, :cond_45

    .line 1471
    .line 1472
    const-string v3, "DELETE"

    .line 1473
    .line 1474
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1475
    .line 1476
    .line 1477
    move-result v3

    .line 1478
    if-nez v3, :cond_45

    .line 1479
    .line 1480
    const-string v3, "MOVE"

    .line 1481
    .line 1482
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1483
    .line 1484
    .line 1485
    move-result v2

    .line 1486
    if-eqz v2, :cond_46

    .line 1487
    .line 1488
    :cond_45
    :try_start_8
    iget-object v0, v0, Llk/a;->a:Ljk/c;

    .line 1489
    .line 1490
    invoke-virtual {v0, v6}, Ljk/c;->a(Ljk/A;)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_7

    .line 1491
    .line 1492
    .line 1493
    :catch_7
    :cond_46
    return-object v1

    .line 1494
    :catchall_0
    move-exception v0

    .line 1495
    if-eqz v2, :cond_47

    .line 1496
    .line 1497
    iget-object v1, v2, Ljk/D;->g:Ljk/F;

    .line 1498
    .line 1499
    if-eqz v1, :cond_47

    .line 1500
    .line 1501
    invoke-static {v1}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 1502
    .line 1503
    .line 1504
    :cond_47
    throw v0
.end method
