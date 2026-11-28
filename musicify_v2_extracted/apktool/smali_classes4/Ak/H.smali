.class public abstract LAk/H;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(LAk/G;Ljava/lang/reflect/Method;)LAk/o;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    new-instance v5, LAk/D$a;

    .line 9
    .line 10
    invoke-direct {v5, v0, v1}, LAk/D$a;-><init>(LAk/G;Ljava/lang/reflect/Method;)V

    .line 11
    .line 12
    .line 13
    iget-object v6, v5, LAk/D$a;->c:[Ljava/lang/annotation/Annotation;

    .line 14
    .line 15
    array-length v7, v6

    .line 16
    move v8, v3

    .line 17
    :goto_0
    iget-object v9, v5, LAk/D$a;->b:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    const-string v10, "HEAD"

    .line 20
    .line 21
    if-ge v8, v7, :cond_12

    .line 22
    .line 23
    aget-object v12, v6, v8

    .line 24
    .line 25
    instance-of v13, v12, LBk/b;

    .line 26
    .line 27
    if-eqz v13, :cond_0

    .line 28
    .line 29
    check-cast v12, LBk/b;

    .line 30
    .line 31
    invoke-interface {v12}, LBk/b;->value()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    const-string v10, "DELETE"

    .line 36
    .line 37
    invoke-virtual {v5, v10, v9, v3}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    :goto_1
    move/from16 v18, v2

    .line 41
    .line 42
    move v2, v4

    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_0
    instance-of v13, v12, LBk/f;

    .line 46
    .line 47
    if-eqz v13, :cond_1

    .line 48
    .line 49
    check-cast v12, LBk/f;

    .line 50
    .line 51
    invoke-interface {v12}, LBk/f;->value()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    const-string v10, "GET"

    .line 56
    .line 57
    invoke-virtual {v5, v10, v9, v3}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    instance-of v13, v12, LBk/g;

    .line 62
    .line 63
    if-eqz v13, :cond_2

    .line 64
    .line 65
    check-cast v12, LBk/g;

    .line 66
    .line 67
    invoke-interface {v12}, LBk/g;->value()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    invoke-virtual {v5, v10, v9, v3}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    instance-of v10, v12, LBk/n;

    .line 76
    .line 77
    if-eqz v10, :cond_3

    .line 78
    .line 79
    check-cast v12, LBk/n;

    .line 80
    .line 81
    invoke-interface {v12}, LBk/n;->value()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    const-string v10, "PATCH"

    .line 86
    .line 87
    invoke-virtual {v5, v10, v9, v4}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    instance-of v10, v12, LBk/o;

    .line 92
    .line 93
    if-eqz v10, :cond_4

    .line 94
    .line 95
    check-cast v12, LBk/o;

    .line 96
    .line 97
    invoke-interface {v12}, LBk/o;->value()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    const-string v10, "POST"

    .line 102
    .line 103
    invoke-virtual {v5, v10, v9, v4}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    instance-of v10, v12, LBk/p;

    .line 108
    .line 109
    if-eqz v10, :cond_5

    .line 110
    .line 111
    check-cast v12, LBk/p;

    .line 112
    .line 113
    invoke-interface {v12}, LBk/p;->value()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    const-string v10, "PUT"

    .line 118
    .line 119
    invoke-virtual {v5, v10, v9, v4}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    instance-of v10, v12, LBk/m;

    .line 124
    .line 125
    if-eqz v10, :cond_6

    .line 126
    .line 127
    check-cast v12, LBk/m;

    .line 128
    .line 129
    invoke-interface {v12}, LBk/m;->value()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    const-string v10, "OPTIONS"

    .line 134
    .line 135
    invoke-virtual {v5, v10, v9, v3}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_6
    instance-of v10, v12, LBk/h;

    .line 140
    .line 141
    if-eqz v10, :cond_7

    .line 142
    .line 143
    check-cast v12, LBk/h;

    .line 144
    .line 145
    invoke-interface {v12}, LBk/h;->method()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    invoke-interface {v12}, LBk/h;->path()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    invoke-interface {v12}, LBk/h;->hasBody()Z

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    invoke-virtual {v5, v9, v10, v11}, LAk/D$a;->b(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_7
    instance-of v10, v12, LBk/k;

    .line 162
    .line 163
    if-eqz v10, :cond_d

    .line 164
    .line 165
    check-cast v12, LBk/k;

    .line 166
    .line 167
    invoke-interface {v12}, LBk/k;->value()[Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    array-length v13, v10

    .line 172
    if-eqz v13, :cond_c

    .line 173
    .line 174
    invoke-interface {v12}, LBk/k;->allowUnsafeNonAsciiValues()Z

    .line 175
    .line 176
    .line 177
    move-result v12

    .line 178
    new-instance v13, Ljk/t$a;

    .line 179
    .line 180
    invoke-direct {v13}, Ljk/t$a;-><init>()V

    .line 181
    .line 182
    .line 183
    array-length v14, v10

    .line 184
    move v15, v3

    .line 185
    :goto_2
    if-ge v15, v14, :cond_b

    .line 186
    .line 187
    move/from16 v16, v4

    .line 188
    .line 189
    aget-object v4, v10, v15

    .line 190
    .line 191
    const/16 v11, 0x3a

    .line 192
    .line 193
    invoke-virtual {v4, v11}, Ljava/lang/String;->indexOf(I)I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    if-eq v11, v2, :cond_a

    .line 198
    .line 199
    if-eqz v11, :cond_a

    .line 200
    .line 201
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 202
    .line 203
    .line 204
    move-result v17

    .line 205
    move/from16 v18, v2

    .line 206
    .line 207
    add-int/lit8 v2, v17, -0x1

    .line 208
    .line 209
    if-eq v11, v2, :cond_a

    .line 210
    .line 211
    invoke-virtual {v4, v3, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    add-int/lit8 v11, v11, 0x1

    .line 216
    .line 217
    invoke-virtual {v4, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    const-string v11, "Content-Type"

    .line 226
    .line 227
    invoke-virtual {v11, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v11

    .line 231
    if-eqz v11, :cond_8

    .line 232
    .line 233
    :try_start_0
    sget-object v2, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 234
    .line 235
    invoke-static {v4}, Ljk/w$a;->a(Ljava/lang/String;)Ljk/w;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    iput-object v2, v5, LAk/D$a;->t:Ljk/w;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 240
    .line 241
    goto :goto_3

    .line 242
    :catch_0
    move-exception v0

    .line 243
    const-string v1, "Malformed content type: %s"

    .line 244
    .line 245
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v9, v0, v1, v2}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    throw v0

    .line 254
    :cond_8
    if-eqz v12, :cond_9

    .line 255
    .line 256
    invoke-virtual {v13, v2, v4}, Ljk/t$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    goto :goto_3

    .line 260
    :cond_9
    invoke-virtual {v13, v2, v4}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    :goto_3
    add-int/lit8 v15, v15, 0x1

    .line 264
    .line 265
    move/from16 v4, v16

    .line 266
    .line 267
    move/from16 v2, v18

    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_a
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    const-string v1, "@Headers value must be in the form \"Name: Value\". Found: \"%s\""

    .line 275
    .line 276
    const/4 v2, 0x0

    .line 277
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    throw v0

    .line 282
    :cond_b
    move/from16 v18, v2

    .line 283
    .line 284
    move/from16 v16, v4

    .line 285
    .line 286
    invoke-virtual {v13}, Ljk/t$a;->e()Ljk/t;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    iput-object v2, v5, LAk/D$a;->s:Ljk/t;

    .line 291
    .line 292
    move/from16 v2, v16

    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_c
    const/4 v2, 0x0

    .line 296
    new-array v0, v3, [Ljava/lang/Object;

    .line 297
    .line 298
    const-string v1, "@Headers annotation is empty."

    .line 299
    .line 300
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    throw v0

    .line 305
    :cond_d
    move/from16 v18, v2

    .line 306
    .line 307
    move/from16 v16, v4

    .line 308
    .line 309
    instance-of v2, v12, LBk/l;

    .line 310
    .line 311
    const-string v4, "Only one encoding annotation is allowed."

    .line 312
    .line 313
    if-eqz v2, :cond_f

    .line 314
    .line 315
    iget-boolean v2, v5, LAk/D$a;->p:Z

    .line 316
    .line 317
    if-nez v2, :cond_e

    .line 318
    .line 319
    move/from16 v2, v16

    .line 320
    .line 321
    iput-boolean v2, v5, LAk/D$a;->q:Z

    .line 322
    .line 323
    goto :goto_4

    .line 324
    :cond_e
    new-array v0, v3, [Ljava/lang/Object;

    .line 325
    .line 326
    const/4 v10, 0x0

    .line 327
    invoke-static {v9, v10, v4, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    throw v0

    .line 332
    :cond_f
    move/from16 v2, v16

    .line 333
    .line 334
    const/4 v10, 0x0

    .line 335
    instance-of v11, v12, LBk/e;

    .line 336
    .line 337
    if-eqz v11, :cond_11

    .line 338
    .line 339
    iget-boolean v11, v5, LAk/D$a;->q:Z

    .line 340
    .line 341
    if-nez v11, :cond_10

    .line 342
    .line 343
    iput-boolean v2, v5, LAk/D$a;->p:Z

    .line 344
    .line 345
    goto :goto_4

    .line 346
    :cond_10
    new-array v0, v3, [Ljava/lang/Object;

    .line 347
    .line 348
    invoke-static {v9, v10, v4, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    throw v0

    .line 353
    :cond_11
    :goto_4
    add-int/2addr v8, v2

    .line 354
    move v4, v2

    .line 355
    move/from16 v2, v18

    .line 356
    .line 357
    goto/16 :goto_0

    .line 358
    .line 359
    :cond_12
    move/from16 v18, v2

    .line 360
    .line 361
    iget-object v2, v5, LAk/D$a;->n:Ljava/lang/String;

    .line 362
    .line 363
    if-eqz v2, :cond_7f

    .line 364
    .line 365
    iget-boolean v2, v5, LAk/D$a;->o:Z

    .line 366
    .line 367
    if-nez v2, :cond_15

    .line 368
    .line 369
    iget-boolean v2, v5, LAk/D$a;->q:Z

    .line 370
    .line 371
    if-nez v2, :cond_14

    .line 372
    .line 373
    iget-boolean v2, v5, LAk/D$a;->p:Z

    .line 374
    .line 375
    if-nez v2, :cond_13

    .line 376
    .line 377
    goto :goto_5

    .line 378
    :cond_13
    new-array v0, v3, [Ljava/lang/Object;

    .line 379
    .line 380
    const-string v1, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST)."

    .line 381
    .line 382
    const/4 v2, 0x0

    .line 383
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    throw v0

    .line 388
    :cond_14
    const/4 v2, 0x0

    .line 389
    new-array v0, v3, [Ljava/lang/Object;

    .line 390
    .line 391
    const-string v1, "Multipart can only be specified on HTTP methods with request body (e.g., @POST)."

    .line 392
    .line 393
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    throw v0

    .line 398
    :cond_15
    :goto_5
    iget-object v2, v5, LAk/D$a;->d:[[Ljava/lang/annotation/Annotation;

    .line 399
    .line 400
    array-length v4, v2

    .line 401
    new-array v7, v4, [LAk/z;

    .line 402
    .line 403
    iput-object v7, v5, LAk/D$a;->v:[LAk/z;

    .line 404
    .line 405
    const/16 v16, 0x1

    .line 406
    .line 407
    add-int/lit8 v7, v4, -0x1

    .line 408
    .line 409
    move v8, v3

    .line 410
    :goto_6
    if-ge v8, v4, :cond_69

    .line 411
    .line 412
    iget-object v11, v5, LAk/D$a;->v:[LAk/z;

    .line 413
    .line 414
    iget-object v12, v5, LAk/D$a;->e:[Ljava/lang/reflect/Type;

    .line 415
    .line 416
    aget-object v12, v12, v8

    .line 417
    .line 418
    aget-object v13, v2, v8

    .line 419
    .line 420
    if-ne v8, v7, :cond_16

    .line 421
    .line 422
    const/4 v14, 0x1

    .line 423
    goto :goto_7

    .line 424
    :cond_16
    move v14, v3

    .line 425
    :goto_7
    if-eqz v13, :cond_66

    .line 426
    .line 427
    array-length v15, v13

    .line 428
    const/16 v17, 0x0

    .line 429
    .line 430
    :goto_8
    move-object/from16 v20, v2

    .line 431
    .line 432
    if-ge v3, v15, :cond_65

    .line 433
    .line 434
    aget-object v2, v13, v3

    .line 435
    .line 436
    move/from16 v21, v3

    .line 437
    .line 438
    instance-of v3, v2, LBk/y;

    .line 439
    .line 440
    move/from16 v22, v3

    .line 441
    .line 442
    const-string v3, "@Path parameters may not be used with @Url."

    .line 443
    .line 444
    move/from16 v23, v4

    .line 445
    .line 446
    const-class v4, Ljava/lang/String;

    .line 447
    .line 448
    if-eqz v22, :cond_1f

    .line 449
    .line 450
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 451
    .line 452
    .line 453
    iget-boolean v2, v5, LAk/D$a;->m:Z

    .line 454
    .line 455
    if-nez v2, :cond_1e

    .line 456
    .line 457
    iget-boolean v2, v5, LAk/D$a;->i:Z

    .line 458
    .line 459
    if-nez v2, :cond_1d

    .line 460
    .line 461
    iget-boolean v2, v5, LAk/D$a;->j:Z

    .line 462
    .line 463
    if-nez v2, :cond_1c

    .line 464
    .line 465
    iget-boolean v2, v5, LAk/D$a;->k:Z

    .line 466
    .line 467
    if-nez v2, :cond_1b

    .line 468
    .line 469
    iget-boolean v2, v5, LAk/D$a;->l:Z

    .line 470
    .line 471
    if-nez v2, :cond_1a

    .line 472
    .line 473
    iget-object v2, v5, LAk/D$a;->r:Ljava/lang/String;

    .line 474
    .line 475
    if-nez v2, :cond_19

    .line 476
    .line 477
    const/4 v2, 0x1

    .line 478
    iput-boolean v2, v5, LAk/D$a;->m:Z

    .line 479
    .line 480
    const-class v2, Ljk/u;

    .line 481
    .line 482
    if-eq v12, v2, :cond_18

    .line 483
    .line 484
    if-eq v12, v4, :cond_18

    .line 485
    .line 486
    const-class v2, Ljava/net/URI;

    .line 487
    .line 488
    if-eq v12, v2, :cond_18

    .line 489
    .line 490
    instance-of v2, v12, Ljava/lang/Class;

    .line 491
    .line 492
    if-eqz v2, :cond_17

    .line 493
    .line 494
    move-object v2, v12

    .line 495
    check-cast v2, Ljava/lang/Class;

    .line 496
    .line 497
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    const-string v3, "android.net.Uri"

    .line 502
    .line 503
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    if-eqz v2, :cond_17

    .line 508
    .line 509
    goto :goto_9

    .line 510
    :cond_17
    const-string v0, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type."

    .line 511
    .line 512
    const/4 v1, 0x0

    .line 513
    new-array v1, v1, [Ljava/lang/Object;

    .line 514
    .line 515
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    throw v0

    .line 520
    :cond_18
    :goto_9
    new-instance v2, LAk/z$n;

    .line 521
    .line 522
    invoke-direct {v2, v9, v8}, LAk/z$n;-><init>(Ljava/lang/reflect/Method;I)V

    .line 523
    .line 524
    .line 525
    move-object v0, v2

    .line 526
    move/from16 v22, v7

    .line 527
    .line 528
    :goto_a
    move-object/from16 v27, v10

    .line 529
    .line 530
    move-object/from16 v25, v11

    .line 531
    .line 532
    move/from16 v26, v14

    .line 533
    .line 534
    move/from16 v24, v15

    .line 535
    .line 536
    goto/16 :goto_10

    .line 537
    .line 538
    :cond_19
    iget-object v0, v5, LAk/D$a;->n:Ljava/lang/String;

    .line 539
    .line 540
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    const-string v1, "@Url cannot be used with @%s URL"

    .line 545
    .line 546
    invoke-static {v9, v8, v1, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    throw v0

    .line 551
    :cond_1a
    const-string v0, "A @Url parameter must not come after a @QueryMap."

    .line 552
    .line 553
    const/4 v1, 0x0

    .line 554
    new-array v1, v1, [Ljava/lang/Object;

    .line 555
    .line 556
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    throw v0

    .line 561
    :cond_1b
    const/4 v1, 0x0

    .line 562
    const-string v0, "A @Url parameter must not come after a @QueryName."

    .line 563
    .line 564
    new-array v1, v1, [Ljava/lang/Object;

    .line 565
    .line 566
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    throw v0

    .line 571
    :cond_1c
    const/4 v1, 0x0

    .line 572
    const-string v0, "A @Url parameter must not come after a @Query."

    .line 573
    .line 574
    new-array v1, v1, [Ljava/lang/Object;

    .line 575
    .line 576
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    throw v0

    .line 581
    :cond_1d
    const/4 v1, 0x0

    .line 582
    new-array v0, v1, [Ljava/lang/Object;

    .line 583
    .line 584
    invoke-static {v9, v8, v3, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    throw v0

    .line 589
    :cond_1e
    const/4 v1, 0x0

    .line 590
    const-string v0, "Multiple @Url method annotations found."

    .line 591
    .line 592
    new-array v1, v1, [Ljava/lang/Object;

    .line 593
    .line 594
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    throw v0

    .line 599
    :cond_1f
    move/from16 v22, v7

    .line 600
    .line 601
    instance-of v7, v2, LBk/s;

    .line 602
    .line 603
    move/from16 v24, v7

    .line 604
    .line 605
    iget-object v7, v5, LAk/D$a;->a:LAk/G;

    .line 606
    .line 607
    if-eqz v24, :cond_27

    .line 608
    .line 609
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 610
    .line 611
    .line 612
    iget-boolean v4, v5, LAk/D$a;->j:Z

    .line 613
    .line 614
    if-nez v4, :cond_26

    .line 615
    .line 616
    iget-boolean v4, v5, LAk/D$a;->k:Z

    .line 617
    .line 618
    if-nez v4, :cond_25

    .line 619
    .line 620
    iget-boolean v4, v5, LAk/D$a;->l:Z

    .line 621
    .line 622
    if-nez v4, :cond_24

    .line 623
    .line 624
    iget-boolean v4, v5, LAk/D$a;->m:Z

    .line 625
    .line 626
    if-nez v4, :cond_23

    .line 627
    .line 628
    iget-object v3, v5, LAk/D$a;->r:Ljava/lang/String;

    .line 629
    .line 630
    if-eqz v3, :cond_22

    .line 631
    .line 632
    const/4 v3, 0x1

    .line 633
    iput-boolean v3, v5, LAk/D$a;->i:Z

    .line 634
    .line 635
    check-cast v2, LBk/s;

    .line 636
    .line 637
    invoke-interface {v2}, LBk/s;->value()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v3

    .line 641
    sget-object v4, LAk/D$a;->y:Ljava/util/regex/Pattern;

    .line 642
    .line 643
    invoke-virtual {v4, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 648
    .line 649
    .line 650
    move-result v4

    .line 651
    if-eqz v4, :cond_21

    .line 652
    .line 653
    iget-object v4, v5, LAk/D$a;->u:Ljava/util/LinkedHashSet;

    .line 654
    .line 655
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    move-result v4

    .line 659
    if-eqz v4, :cond_20

    .line 660
    .line 661
    invoke-virtual {v7, v12, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 662
    .line 663
    .line 664
    new-instance v4, LAk/z$i;

    .line 665
    .line 666
    invoke-interface {v2}, LBk/s;->encoded()Z

    .line 667
    .line 668
    .line 669
    move-result v2

    .line 670
    invoke-direct {v4, v9, v8, v3, v2}, LAk/z$i;-><init>(Ljava/lang/reflect/Method;ILjava/lang/String;Z)V

    .line 671
    .line 672
    .line 673
    move-object v0, v4

    .line 674
    goto/16 :goto_a

    .line 675
    .line 676
    :cond_20
    iget-object v0, v5, LAk/D$a;->r:Ljava/lang/String;

    .line 677
    .line 678
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    const-string v1, "URL \"%s\" does not contain \"{%s}\"."

    .line 683
    .line 684
    invoke-static {v9, v8, v1, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    throw v0

    .line 689
    :cond_21
    sget-object v0, LAk/D$a;->x:Ljava/util/regex/Pattern;

    .line 690
    .line 691
    invoke-virtual {v0}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    const-string v1, "@Path parameter name must match %s. Found: %s"

    .line 700
    .line 701
    invoke-static {v9, v8, v1, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    throw v0

    .line 706
    :cond_22
    iget-object v0, v5, LAk/D$a;->n:Ljava/lang/String;

    .line 707
    .line 708
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    const-string v1, "@Path can only be used with relative url on @%s"

    .line 713
    .line 714
    invoke-static {v9, v8, v1, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 715
    .line 716
    .line 717
    move-result-object v0

    .line 718
    throw v0

    .line 719
    :cond_23
    const/4 v1, 0x0

    .line 720
    new-array v0, v1, [Ljava/lang/Object;

    .line 721
    .line 722
    invoke-static {v9, v8, v3, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 723
    .line 724
    .line 725
    move-result-object v0

    .line 726
    throw v0

    .line 727
    :cond_24
    const/4 v1, 0x0

    .line 728
    const-string v0, "A @Path parameter must not come after a @QueryMap."

    .line 729
    .line 730
    new-array v1, v1, [Ljava/lang/Object;

    .line 731
    .line 732
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 733
    .line 734
    .line 735
    move-result-object v0

    .line 736
    throw v0

    .line 737
    :cond_25
    const/4 v1, 0x0

    .line 738
    const-string v0, "A @Path parameter must not come after a @QueryName."

    .line 739
    .line 740
    new-array v1, v1, [Ljava/lang/Object;

    .line 741
    .line 742
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    throw v0

    .line 747
    :cond_26
    const/4 v1, 0x0

    .line 748
    const-string v0, "A @Path parameter must not come after a @Query."

    .line 749
    .line 750
    new-array v1, v1, [Ljava/lang/Object;

    .line 751
    .line 752
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    throw v0

    .line 757
    :cond_27
    instance-of v3, v2, LBk/t;

    .line 758
    .line 759
    move/from16 v24, v3

    .line 760
    .line 761
    const-string v3, "<String>)"

    .line 762
    .line 763
    move-object/from16 v25, v11

    .line 764
    .line 765
    const-string v11, " must include generic type (e.g., "

    .line 766
    .line 767
    move/from16 v26, v14

    .line 768
    .line 769
    const-class v14, Ljava/lang/Iterable;

    .line 770
    .line 771
    if-eqz v24, :cond_2b

    .line 772
    .line 773
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 774
    .line 775
    .line 776
    check-cast v2, LBk/t;

    .line 777
    .line 778
    invoke-interface {v2}, LBk/t;->value()Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v4

    .line 782
    invoke-interface {v2}, LBk/t;->encoded()Z

    .line 783
    .line 784
    .line 785
    move-result v2

    .line 786
    move/from16 v24, v15

    .line 787
    .line 788
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 789
    .line 790
    .line 791
    move-result-object v15

    .line 792
    move-object/from16 v27, v10

    .line 793
    .line 794
    const/4 v10, 0x1

    .line 795
    iput-boolean v10, v5, LAk/D$a;->j:Z

    .line 796
    .line 797
    invoke-virtual {v14, v15}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 798
    .line 799
    .line 800
    move-result v10

    .line 801
    if-eqz v10, :cond_29

    .line 802
    .line 803
    instance-of v10, v12, Ljava/lang/reflect/ParameterizedType;

    .line 804
    .line 805
    if-eqz v10, :cond_28

    .line 806
    .line 807
    move-object v3, v12

    .line 808
    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    .line 809
    .line 810
    const/4 v10, 0x0

    .line 811
    invoke-static {v10, v3}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 812
    .line 813
    .line 814
    move-result-object v3

    .line 815
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 816
    .line 817
    .line 818
    new-instance v3, LAk/z$j;

    .line 819
    .line 820
    invoke-direct {v3, v4, v2}, LAk/z$j;-><init>(Ljava/lang/String;Z)V

    .line 821
    .line 822
    .line 823
    new-instance v2, LAk/x;

    .line 824
    .line 825
    invoke-direct {v2, v3}, LAk/x;-><init>(LAk/z;)V

    .line 826
    .line 827
    .line 828
    :goto_b
    move-object v0, v2

    .line 829
    goto/16 :goto_10

    .line 830
    .line 831
    :cond_28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 832
    .line 833
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 834
    .line 835
    .line 836
    invoke-virtual {v15}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object v1

    .line 840
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 841
    .line 842
    .line 843
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 844
    .line 845
    .line 846
    invoke-virtual {v15}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 851
    .line 852
    .line 853
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    const/4 v1, 0x0

    .line 861
    new-array v1, v1, [Ljava/lang/Object;

    .line 862
    .line 863
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    throw v0

    .line 868
    :cond_29
    invoke-virtual {v15}, Ljava/lang/Class;->isArray()Z

    .line 869
    .line 870
    .line 871
    move-result v3

    .line 872
    if-eqz v3, :cond_2a

    .line 873
    .line 874
    invoke-virtual {v15}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 875
    .line 876
    .line 877
    move-result-object v3

    .line 878
    invoke-static {v3}, LAk/D$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 879
    .line 880
    .line 881
    move-result-object v3

    .line 882
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 883
    .line 884
    .line 885
    new-instance v3, LAk/z$j;

    .line 886
    .line 887
    invoke-direct {v3, v4, v2}, LAk/z$j;-><init>(Ljava/lang/String;Z)V

    .line 888
    .line 889
    .line 890
    new-instance v2, LAk/y;

    .line 891
    .line 892
    invoke-direct {v2, v3}, LAk/y;-><init>(LAk/z;)V

    .line 893
    .line 894
    .line 895
    goto :goto_b

    .line 896
    :cond_2a
    invoke-virtual {v7, v12, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 897
    .line 898
    .line 899
    new-instance v3, LAk/z$j;

    .line 900
    .line 901
    invoke-direct {v3, v4, v2}, LAk/z$j;-><init>(Ljava/lang/String;Z)V

    .line 902
    .line 903
    .line 904
    :goto_c
    move-object v0, v3

    .line 905
    goto/16 :goto_10

    .line 906
    .line 907
    :cond_2b
    move-object/from16 v27, v10

    .line 908
    .line 909
    move/from16 v24, v15

    .line 910
    .line 911
    instance-of v10, v2, LBk/v;

    .line 912
    .line 913
    if-eqz v10, :cond_2f

    .line 914
    .line 915
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 916
    .line 917
    .line 918
    check-cast v2, LBk/v;

    .line 919
    .line 920
    invoke-interface {v2}, LBk/v;->encoded()Z

    .line 921
    .line 922
    .line 923
    move-result v2

    .line 924
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 925
    .line 926
    .line 927
    move-result-object v4

    .line 928
    const/4 v10, 0x1

    .line 929
    iput-boolean v10, v5, LAk/D$a;->k:Z

    .line 930
    .line 931
    invoke-virtual {v14, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 932
    .line 933
    .line 934
    move-result v10

    .line 935
    if-eqz v10, :cond_2d

    .line 936
    .line 937
    instance-of v10, v12, Ljava/lang/reflect/ParameterizedType;

    .line 938
    .line 939
    if-eqz v10, :cond_2c

    .line 940
    .line 941
    move-object v3, v12

    .line 942
    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    .line 943
    .line 944
    const/4 v10, 0x0

    .line 945
    invoke-static {v10, v3}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 946
    .line 947
    .line 948
    move-result-object v3

    .line 949
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 950
    .line 951
    .line 952
    new-instance v3, LAk/z$l;

    .line 953
    .line 954
    invoke-direct {v3, v2}, LAk/z$l;-><init>(Z)V

    .line 955
    .line 956
    .line 957
    new-instance v2, LAk/x;

    .line 958
    .line 959
    invoke-direct {v2, v3}, LAk/x;-><init>(LAk/z;)V

    .line 960
    .line 961
    .line 962
    goto/16 :goto_b

    .line 963
    .line 964
    :cond_2c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 965
    .line 966
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 970
    .line 971
    .line 972
    move-result-object v1

    .line 973
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 974
    .line 975
    .line 976
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 977
    .line 978
    .line 979
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 980
    .line 981
    .line 982
    move-result-object v1

    .line 983
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 984
    .line 985
    .line 986
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 987
    .line 988
    .line 989
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 990
    .line 991
    .line 992
    move-result-object v0

    .line 993
    const/4 v1, 0x0

    .line 994
    new-array v1, v1, [Ljava/lang/Object;

    .line 995
    .line 996
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 997
    .line 998
    .line 999
    move-result-object v0

    .line 1000
    throw v0

    .line 1001
    :cond_2d
    invoke-virtual {v4}, Ljava/lang/Class;->isArray()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v3

    .line 1005
    if-eqz v3, :cond_2e

    .line 1006
    .line 1007
    invoke-virtual {v4}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v3

    .line 1011
    invoke-static {v3}, LAk/D$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v3

    .line 1015
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1016
    .line 1017
    .line 1018
    new-instance v3, LAk/z$l;

    .line 1019
    .line 1020
    invoke-direct {v3, v2}, LAk/z$l;-><init>(Z)V

    .line 1021
    .line 1022
    .line 1023
    new-instance v2, LAk/y;

    .line 1024
    .line 1025
    invoke-direct {v2, v3}, LAk/y;-><init>(LAk/z;)V

    .line 1026
    .line 1027
    .line 1028
    goto/16 :goto_b

    .line 1029
    .line 1030
    :cond_2e
    invoke-virtual {v7, v12, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1031
    .line 1032
    .line 1033
    new-instance v3, LAk/z$l;

    .line 1034
    .line 1035
    invoke-direct {v3, v2}, LAk/z$l;-><init>(Z)V

    .line 1036
    .line 1037
    .line 1038
    goto/16 :goto_c

    .line 1039
    .line 1040
    :cond_2f
    instance-of v10, v2, LBk/u;

    .line 1041
    .line 1042
    const-string v15, "Map must include generic types (e.g., Map<String, String>)"

    .line 1043
    .line 1044
    move/from16 v28, v10

    .line 1045
    .line 1046
    const-class v10, Ljava/util/Map;

    .line 1047
    .line 1048
    if-eqz v28, :cond_33

    .line 1049
    .line 1050
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 1051
    .line 1052
    .line 1053
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v3

    .line 1057
    const/4 v11, 0x1

    .line 1058
    iput-boolean v11, v5, LAk/D$a;->l:Z

    .line 1059
    .line 1060
    invoke-virtual {v10, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1061
    .line 1062
    .line 1063
    move-result v10

    .line 1064
    if-eqz v10, :cond_32

    .line 1065
    .line 1066
    invoke-static {v12, v3}, LAk/K;->f(Ljava/lang/reflect/Type;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v3

    .line 1070
    instance-of v10, v3, Ljava/lang/reflect/ParameterizedType;

    .line 1071
    .line 1072
    if-eqz v10, :cond_31

    .line 1073
    .line 1074
    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    .line 1075
    .line 1076
    const/4 v10, 0x0

    .line 1077
    invoke-static {v10, v3}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v14

    .line 1081
    if-ne v4, v14, :cond_30

    .line 1082
    .line 1083
    invoke-static {v11, v3}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v3

    .line 1087
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1088
    .line 1089
    .line 1090
    new-instance v3, LAk/z$k;

    .line 1091
    .line 1092
    check-cast v2, LBk/u;

    .line 1093
    .line 1094
    invoke-interface {v2}, LBk/u;->encoded()Z

    .line 1095
    .line 1096
    .line 1097
    move-result v2

    .line 1098
    invoke-direct {v3, v8, v9, v2}, LAk/z$k;-><init>(ILjava/lang/reflect/Method;Z)V

    .line 1099
    .line 1100
    .line 1101
    goto/16 :goto_c

    .line 1102
    .line 1103
    :cond_30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1104
    .line 1105
    const-string v1, "@QueryMap keys must be of type String: "

    .line 1106
    .line 1107
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1108
    .line 1109
    .line 1110
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1111
    .line 1112
    .line 1113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v0

    .line 1117
    const/4 v1, 0x0

    .line 1118
    new-array v1, v1, [Ljava/lang/Object;

    .line 1119
    .line 1120
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v0

    .line 1124
    throw v0

    .line 1125
    :cond_31
    const/4 v1, 0x0

    .line 1126
    new-array v0, v1, [Ljava/lang/Object;

    .line 1127
    .line 1128
    invoke-static {v9, v8, v15, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v0

    .line 1132
    throw v0

    .line 1133
    :cond_32
    const/4 v1, 0x0

    .line 1134
    const-string v0, "@QueryMap parameter type must be Map."

    .line 1135
    .line 1136
    new-array v1, v1, [Ljava/lang/Object;

    .line 1137
    .line 1138
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v0

    .line 1142
    throw v0

    .line 1143
    :cond_33
    instance-of v0, v2, LBk/i;

    .line 1144
    .line 1145
    if-eqz v0, :cond_37

    .line 1146
    .line 1147
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 1148
    .line 1149
    .line 1150
    check-cast v2, LBk/i;

    .line 1151
    .line 1152
    invoke-interface {v2}, LBk/i;->value()Ljava/lang/String;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v0

    .line 1156
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v4

    .line 1160
    invoke-virtual {v14, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1161
    .line 1162
    .line 1163
    move-result v10

    .line 1164
    if-eqz v10, :cond_35

    .line 1165
    .line 1166
    instance-of v10, v12, Ljava/lang/reflect/ParameterizedType;

    .line 1167
    .line 1168
    if-eqz v10, :cond_34

    .line 1169
    .line 1170
    move-object v3, v12

    .line 1171
    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    .line 1172
    .line 1173
    const/4 v10, 0x0

    .line 1174
    invoke-static {v10, v3}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v3

    .line 1178
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1179
    .line 1180
    .line 1181
    new-instance v3, LAk/z$d;

    .line 1182
    .line 1183
    invoke-interface {v2}, LBk/i;->allowUnsafeNonAsciiValues()Z

    .line 1184
    .line 1185
    .line 1186
    move-result v2

    .line 1187
    invoke-direct {v3, v0, v2}, LAk/z$d;-><init>(Ljava/lang/String;Z)V

    .line 1188
    .line 1189
    .line 1190
    new-instance v0, LAk/x;

    .line 1191
    .line 1192
    invoke-direct {v0, v3}, LAk/x;-><init>(LAk/z;)V

    .line 1193
    .line 1194
    .line 1195
    goto/16 :goto_10

    .line 1196
    .line 1197
    :cond_34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1198
    .line 1199
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1200
    .line 1201
    .line 1202
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v1

    .line 1206
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1207
    .line 1208
    .line 1209
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1210
    .line 1211
    .line 1212
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v1

    .line 1216
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1217
    .line 1218
    .line 1219
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v0

    .line 1226
    const/4 v1, 0x0

    .line 1227
    new-array v1, v1, [Ljava/lang/Object;

    .line 1228
    .line 1229
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v0

    .line 1233
    throw v0

    .line 1234
    :cond_35
    invoke-virtual {v4}, Ljava/lang/Class;->isArray()Z

    .line 1235
    .line 1236
    .line 1237
    move-result v3

    .line 1238
    if-eqz v3, :cond_36

    .line 1239
    .line 1240
    invoke-virtual {v4}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v3

    .line 1244
    invoke-static {v3}, LAk/D$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v3

    .line 1248
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1249
    .line 1250
    .line 1251
    new-instance v3, LAk/z$d;

    .line 1252
    .line 1253
    invoke-interface {v2}, LBk/i;->allowUnsafeNonAsciiValues()Z

    .line 1254
    .line 1255
    .line 1256
    move-result v2

    .line 1257
    invoke-direct {v3, v0, v2}, LAk/z$d;-><init>(Ljava/lang/String;Z)V

    .line 1258
    .line 1259
    .line 1260
    new-instance v0, LAk/y;

    .line 1261
    .line 1262
    invoke-direct {v0, v3}, LAk/y;-><init>(LAk/z;)V

    .line 1263
    .line 1264
    .line 1265
    goto/16 :goto_10

    .line 1266
    .line 1267
    :cond_36
    invoke-virtual {v7, v12, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1268
    .line 1269
    .line 1270
    new-instance v3, LAk/z$d;

    .line 1271
    .line 1272
    invoke-interface {v2}, LBk/i;->allowUnsafeNonAsciiValues()Z

    .line 1273
    .line 1274
    .line 1275
    move-result v2

    .line 1276
    invoke-direct {v3, v0, v2}, LAk/z$d;-><init>(Ljava/lang/String;Z)V

    .line 1277
    .line 1278
    .line 1279
    goto/16 :goto_c

    .line 1280
    .line 1281
    :cond_37
    instance-of v0, v2, LBk/j;

    .line 1282
    .line 1283
    if-eqz v0, :cond_3c

    .line 1284
    .line 1285
    const-class v0, Ljk/t;

    .line 1286
    .line 1287
    if-ne v12, v0, :cond_38

    .line 1288
    .line 1289
    new-instance v0, LAk/z$f;

    .line 1290
    .line 1291
    invoke-direct {v0, v9, v8}, LAk/z$f;-><init>(Ljava/lang/reflect/Method;I)V

    .line 1292
    .line 1293
    .line 1294
    goto/16 :goto_10

    .line 1295
    .line 1296
    :cond_38
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 1297
    .line 1298
    .line 1299
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v0

    .line 1303
    invoke-virtual {v10, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1304
    .line 1305
    .line 1306
    move-result v3

    .line 1307
    if-eqz v3, :cond_3b

    .line 1308
    .line 1309
    invoke-static {v12, v0}, LAk/K;->f(Ljava/lang/reflect/Type;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v0

    .line 1313
    instance-of v3, v0, Ljava/lang/reflect/ParameterizedType;

    .line 1314
    .line 1315
    if-eqz v3, :cond_3a

    .line 1316
    .line 1317
    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    .line 1318
    .line 1319
    const/4 v10, 0x0

    .line 1320
    invoke-static {v10, v0}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v3

    .line 1324
    if-ne v4, v3, :cond_39

    .line 1325
    .line 1326
    const/4 v10, 0x1

    .line 1327
    invoke-static {v10, v0}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v0

    .line 1331
    invoke-virtual {v7, v0, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1332
    .line 1333
    .line 1334
    new-instance v0, LAk/z$e;

    .line 1335
    .line 1336
    check-cast v2, LBk/j;

    .line 1337
    .line 1338
    invoke-interface {v2}, LBk/j;->allowUnsafeNonAsciiValues()Z

    .line 1339
    .line 1340
    .line 1341
    move-result v2

    .line 1342
    invoke-direct {v0, v8, v9, v2}, LAk/z$e;-><init>(ILjava/lang/reflect/Method;Z)V

    .line 1343
    .line 1344
    .line 1345
    goto/16 :goto_10

    .line 1346
    .line 1347
    :cond_39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1348
    .line 1349
    const-string v1, "@HeaderMap keys must be of type String: "

    .line 1350
    .line 1351
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1352
    .line 1353
    .line 1354
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1355
    .line 1356
    .line 1357
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v0

    .line 1361
    const/4 v1, 0x0

    .line 1362
    new-array v1, v1, [Ljava/lang/Object;

    .line 1363
    .line 1364
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v0

    .line 1368
    throw v0

    .line 1369
    :cond_3a
    const/4 v1, 0x0

    .line 1370
    new-array v0, v1, [Ljava/lang/Object;

    .line 1371
    .line 1372
    invoke-static {v9, v8, v15, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v0

    .line 1376
    throw v0

    .line 1377
    :cond_3b
    const/4 v1, 0x0

    .line 1378
    const-string v0, "@HeaderMap parameter type must be Map or Headers."

    .line 1379
    .line 1380
    new-array v1, v1, [Ljava/lang/Object;

    .line 1381
    .line 1382
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v0

    .line 1386
    throw v0

    .line 1387
    :cond_3c
    instance-of v0, v2, LBk/c;

    .line 1388
    .line 1389
    if-eqz v0, :cond_41

    .line 1390
    .line 1391
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 1392
    .line 1393
    .line 1394
    iget-boolean v0, v5, LAk/D$a;->p:Z

    .line 1395
    .line 1396
    if-eqz v0, :cond_40

    .line 1397
    .line 1398
    check-cast v2, LBk/c;

    .line 1399
    .line 1400
    invoke-interface {v2}, LBk/c;->value()Ljava/lang/String;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v0

    .line 1404
    invoke-interface {v2}, LBk/c;->encoded()Z

    .line 1405
    .line 1406
    .line 1407
    move-result v2

    .line 1408
    const/4 v10, 0x1

    .line 1409
    iput-boolean v10, v5, LAk/D$a;->f:Z

    .line 1410
    .line 1411
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v4

    .line 1415
    invoke-virtual {v14, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1416
    .line 1417
    .line 1418
    move-result v10

    .line 1419
    if-eqz v10, :cond_3e

    .line 1420
    .line 1421
    instance-of v10, v12, Ljava/lang/reflect/ParameterizedType;

    .line 1422
    .line 1423
    if-eqz v10, :cond_3d

    .line 1424
    .line 1425
    move-object v3, v12

    .line 1426
    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    .line 1427
    .line 1428
    const/4 v10, 0x0

    .line 1429
    invoke-static {v10, v3}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v3

    .line 1433
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1434
    .line 1435
    .line 1436
    new-instance v3, LAk/z$b;

    .line 1437
    .line 1438
    invoke-direct {v3, v0, v2}, LAk/z$b;-><init>(Ljava/lang/String;Z)V

    .line 1439
    .line 1440
    .line 1441
    new-instance v0, LAk/x;

    .line 1442
    .line 1443
    invoke-direct {v0, v3}, LAk/x;-><init>(LAk/z;)V

    .line 1444
    .line 1445
    .line 1446
    goto/16 :goto_10

    .line 1447
    .line 1448
    :cond_3d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1449
    .line 1450
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1451
    .line 1452
    .line 1453
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v1

    .line 1457
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1458
    .line 1459
    .line 1460
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1461
    .line 1462
    .line 1463
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v1

    .line 1467
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1468
    .line 1469
    .line 1470
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1471
    .line 1472
    .line 1473
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v0

    .line 1477
    const/4 v1, 0x0

    .line 1478
    new-array v1, v1, [Ljava/lang/Object;

    .line 1479
    .line 1480
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v0

    .line 1484
    throw v0

    .line 1485
    :cond_3e
    invoke-virtual {v4}, Ljava/lang/Class;->isArray()Z

    .line 1486
    .line 1487
    .line 1488
    move-result v3

    .line 1489
    if-eqz v3, :cond_3f

    .line 1490
    .line 1491
    invoke-virtual {v4}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v3

    .line 1495
    invoke-static {v3}, LAk/D$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v3

    .line 1499
    invoke-virtual {v7, v3, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1500
    .line 1501
    .line 1502
    new-instance v3, LAk/z$b;

    .line 1503
    .line 1504
    invoke-direct {v3, v0, v2}, LAk/z$b;-><init>(Ljava/lang/String;Z)V

    .line 1505
    .line 1506
    .line 1507
    new-instance v0, LAk/y;

    .line 1508
    .line 1509
    invoke-direct {v0, v3}, LAk/y;-><init>(LAk/z;)V

    .line 1510
    .line 1511
    .line 1512
    goto/16 :goto_10

    .line 1513
    .line 1514
    :cond_3f
    invoke-virtual {v7, v12, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1515
    .line 1516
    .line 1517
    new-instance v3, LAk/z$b;

    .line 1518
    .line 1519
    invoke-direct {v3, v0, v2}, LAk/z$b;-><init>(Ljava/lang/String;Z)V

    .line 1520
    .line 1521
    .line 1522
    goto/16 :goto_c

    .line 1523
    .line 1524
    :cond_40
    const-string v0, "@Field parameters can only be used with form encoding."

    .line 1525
    .line 1526
    const/4 v1, 0x0

    .line 1527
    new-array v1, v1, [Ljava/lang/Object;

    .line 1528
    .line 1529
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v0

    .line 1533
    throw v0

    .line 1534
    :cond_41
    instance-of v0, v2, LBk/d;

    .line 1535
    .line 1536
    if-eqz v0, :cond_46

    .line 1537
    .line 1538
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 1539
    .line 1540
    .line 1541
    iget-boolean v0, v5, LAk/D$a;->p:Z

    .line 1542
    .line 1543
    if-eqz v0, :cond_45

    .line 1544
    .line 1545
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v0

    .line 1549
    invoke-virtual {v10, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1550
    .line 1551
    .line 1552
    move-result v3

    .line 1553
    if-eqz v3, :cond_44

    .line 1554
    .line 1555
    invoke-static {v12, v0}, LAk/K;->f(Ljava/lang/reflect/Type;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v0

    .line 1559
    instance-of v3, v0, Ljava/lang/reflect/ParameterizedType;

    .line 1560
    .line 1561
    if-eqz v3, :cond_43

    .line 1562
    .line 1563
    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    .line 1564
    .line 1565
    const/4 v10, 0x0

    .line 1566
    invoke-static {v10, v0}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v3

    .line 1570
    if-ne v4, v3, :cond_42

    .line 1571
    .line 1572
    const/4 v10, 0x1

    .line 1573
    invoke-static {v10, v0}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1574
    .line 1575
    .line 1576
    move-result-object v0

    .line 1577
    invoke-virtual {v7, v0, v13}, LAk/G;->d(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)V

    .line 1578
    .line 1579
    .line 1580
    iput-boolean v10, v5, LAk/D$a;->f:Z

    .line 1581
    .line 1582
    new-instance v0, LAk/z$c;

    .line 1583
    .line 1584
    check-cast v2, LBk/d;

    .line 1585
    .line 1586
    invoke-interface {v2}, LBk/d;->encoded()Z

    .line 1587
    .line 1588
    .line 1589
    move-result v2

    .line 1590
    invoke-direct {v0, v8, v9, v2}, LAk/z$c;-><init>(ILjava/lang/reflect/Method;Z)V

    .line 1591
    .line 1592
    .line 1593
    goto/16 :goto_10

    .line 1594
    .line 1595
    :cond_42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1596
    .line 1597
    const-string v1, "@FieldMap keys must be of type String: "

    .line 1598
    .line 1599
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1600
    .line 1601
    .line 1602
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1603
    .line 1604
    .line 1605
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v0

    .line 1609
    const/4 v1, 0x0

    .line 1610
    new-array v1, v1, [Ljava/lang/Object;

    .line 1611
    .line 1612
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v0

    .line 1616
    throw v0

    .line 1617
    :cond_43
    const/4 v1, 0x0

    .line 1618
    new-array v0, v1, [Ljava/lang/Object;

    .line 1619
    .line 1620
    invoke-static {v9, v8, v15, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1621
    .line 1622
    .line 1623
    move-result-object v0

    .line 1624
    throw v0

    .line 1625
    :cond_44
    const/4 v1, 0x0

    .line 1626
    const-string v0, "@FieldMap parameter type must be Map."

    .line 1627
    .line 1628
    new-array v1, v1, [Ljava/lang/Object;

    .line 1629
    .line 1630
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v0

    .line 1634
    throw v0

    .line 1635
    :cond_45
    const/4 v1, 0x0

    .line 1636
    const-string v0, "@FieldMap parameters can only be used with form encoding."

    .line 1637
    .line 1638
    new-array v1, v1, [Ljava/lang/Object;

    .line 1639
    .line 1640
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v0

    .line 1644
    throw v0

    .line 1645
    :cond_46
    instance-of v0, v2, LBk/q;

    .line 1646
    .line 1647
    move/from16 v28, v0

    .line 1648
    .line 1649
    const-class v0, Ljk/x$b;

    .line 1650
    .line 1651
    if-eqz v28, :cond_55

    .line 1652
    .line 1653
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 1654
    .line 1655
    .line 1656
    iget-boolean v4, v5, LAk/D$a;->q:Z

    .line 1657
    .line 1658
    if-eqz v4, :cond_54

    .line 1659
    .line 1660
    check-cast v2, LBk/q;

    .line 1661
    .line 1662
    const/4 v10, 0x1

    .line 1663
    iput-boolean v10, v5, LAk/D$a;->g:Z

    .line 1664
    .line 1665
    invoke-interface {v2}, LBk/q;->value()Ljava/lang/String;

    .line 1666
    .line 1667
    .line 1668
    move-result-object v4

    .line 1669
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1670
    .line 1671
    .line 1672
    move-result-object v10

    .line 1673
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 1674
    .line 1675
    .line 1676
    move-result v15

    .line 1677
    if-eqz v15, :cond_4d

    .line 1678
    .line 1679
    invoke-virtual {v14, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1680
    .line 1681
    .line 1682
    move-result v2

    .line 1683
    sget-object v4, LAk/z$m;->a:LAk/z$m;

    .line 1684
    .line 1685
    const-string v7, "@Part annotation must supply a name or use MultipartBody.Part parameter type."

    .line 1686
    .line 1687
    if-eqz v2, :cond_49

    .line 1688
    .line 1689
    instance-of v2, v12, Ljava/lang/reflect/ParameterizedType;

    .line 1690
    .line 1691
    if-eqz v2, :cond_48

    .line 1692
    .line 1693
    move-object v2, v12

    .line 1694
    check-cast v2, Ljava/lang/reflect/ParameterizedType;

    .line 1695
    .line 1696
    const/4 v10, 0x0

    .line 1697
    invoke-static {v10, v2}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1698
    .line 1699
    .line 1700
    move-result-object v2

    .line 1701
    invoke-static {v2}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v2

    .line 1705
    invoke-virtual {v0, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1706
    .line 1707
    .line 1708
    move-result v0

    .line 1709
    if-eqz v0, :cond_47

    .line 1710
    .line 1711
    new-instance v0, LAk/x;

    .line 1712
    .line 1713
    invoke-direct {v0, v4}, LAk/x;-><init>(LAk/z;)V

    .line 1714
    .line 1715
    .line 1716
    goto/16 :goto_10

    .line 1717
    .line 1718
    :cond_47
    new-array v0, v10, [Ljava/lang/Object;

    .line 1719
    .line 1720
    invoke-static {v9, v8, v7, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1721
    .line 1722
    .line 1723
    move-result-object v0

    .line 1724
    throw v0

    .line 1725
    :cond_48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1726
    .line 1727
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1728
    .line 1729
    .line 1730
    invoke-virtual {v10}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v1

    .line 1734
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1735
    .line 1736
    .line 1737
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1738
    .line 1739
    .line 1740
    invoke-virtual {v10}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1741
    .line 1742
    .line 1743
    move-result-object v1

    .line 1744
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1745
    .line 1746
    .line 1747
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1748
    .line 1749
    .line 1750
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v0

    .line 1754
    const/4 v2, 0x0

    .line 1755
    new-array v1, v2, [Ljava/lang/Object;

    .line 1756
    .line 1757
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1758
    .line 1759
    .line 1760
    move-result-object v0

    .line 1761
    throw v0

    .line 1762
    :cond_49
    const/4 v2, 0x0

    .line 1763
    invoke-virtual {v10}, Ljava/lang/Class;->isArray()Z

    .line 1764
    .line 1765
    .line 1766
    move-result v3

    .line 1767
    if-eqz v3, :cond_4b

    .line 1768
    .line 1769
    invoke-virtual {v10}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v3

    .line 1773
    invoke-virtual {v0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1774
    .line 1775
    .line 1776
    move-result v0

    .line 1777
    if-eqz v0, :cond_4a

    .line 1778
    .line 1779
    new-instance v0, LAk/y;

    .line 1780
    .line 1781
    invoke-direct {v0, v4}, LAk/y;-><init>(LAk/z;)V

    .line 1782
    .line 1783
    .line 1784
    goto/16 :goto_10

    .line 1785
    .line 1786
    :cond_4a
    new-array v0, v2, [Ljava/lang/Object;

    .line 1787
    .line 1788
    invoke-static {v9, v8, v7, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1789
    .line 1790
    .line 1791
    move-result-object v0

    .line 1792
    throw v0

    .line 1793
    :cond_4b
    invoke-virtual {v0, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1794
    .line 1795
    .line 1796
    move-result v0

    .line 1797
    if-eqz v0, :cond_4c

    .line 1798
    .line 1799
    move-object v0, v4

    .line 1800
    goto/16 :goto_10

    .line 1801
    .line 1802
    :cond_4c
    new-array v0, v2, [Ljava/lang/Object;

    .line 1803
    .line 1804
    invoke-static {v9, v8, v7, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1805
    .line 1806
    .line 1807
    move-result-object v0

    .line 1808
    throw v0

    .line 1809
    :cond_4d
    const-string v15, "form-data; name=\""

    .line 1810
    .line 1811
    move-object/from16 v28, v2

    .line 1812
    .line 1813
    const-string v2, "\""

    .line 1814
    .line 1815
    invoke-static {v15, v4, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1816
    .line 1817
    .line 1818
    move-result-object v2

    .line 1819
    invoke-interface/range {v28 .. v28}, LBk/q;->encoding()Ljava/lang/String;

    .line 1820
    .line 1821
    .line 1822
    move-result-object v4

    .line 1823
    const-string v15, "Content-Disposition"

    .line 1824
    .line 1825
    const-string v1, "Content-Transfer-Encoding"

    .line 1826
    .line 1827
    filled-new-array {v15, v2, v1, v4}, [Ljava/lang/String;

    .line 1828
    .line 1829
    .line 1830
    move-result-object v1

    .line 1831
    invoke-static {v1}, Ljk/t$b;->c([Ljava/lang/String;)Ljk/t;

    .line 1832
    .line 1833
    .line 1834
    move-result-object v1

    .line 1835
    invoke-virtual {v14, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1836
    .line 1837
    .line 1838
    move-result v2

    .line 1839
    const-string v4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation."

    .line 1840
    .line 1841
    if-eqz v2, :cond_50

    .line 1842
    .line 1843
    instance-of v2, v12, Ljava/lang/reflect/ParameterizedType;

    .line 1844
    .line 1845
    if-eqz v2, :cond_4f

    .line 1846
    .line 1847
    move-object v2, v12

    .line 1848
    check-cast v2, Ljava/lang/reflect/ParameterizedType;

    .line 1849
    .line 1850
    const/4 v10, 0x0

    .line 1851
    invoke-static {v10, v2}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 1852
    .line 1853
    .line 1854
    move-result-object v2

    .line 1855
    invoke-static {v2}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 1856
    .line 1857
    .line 1858
    move-result-object v3

    .line 1859
    invoke-virtual {v0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1860
    .line 1861
    .line 1862
    move-result v0

    .line 1863
    if-nez v0, :cond_4e

    .line 1864
    .line 1865
    invoke-virtual {v7, v2, v13, v6}, LAk/G;->b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v0

    .line 1869
    new-instance v2, LAk/z$g;

    .line 1870
    .line 1871
    invoke-direct {v2, v9, v8, v1, v0}, LAk/z$g;-><init>(Ljava/lang/reflect/Method;ILjk/t;LAk/h;)V

    .line 1872
    .line 1873
    .line 1874
    new-instance v0, LAk/x;

    .line 1875
    .line 1876
    invoke-direct {v0, v2}, LAk/x;-><init>(LAk/z;)V

    .line 1877
    .line 1878
    .line 1879
    goto/16 :goto_10

    .line 1880
    .line 1881
    :cond_4e
    new-array v0, v10, [Ljava/lang/Object;

    .line 1882
    .line 1883
    invoke-static {v9, v8, v4, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1884
    .line 1885
    .line 1886
    move-result-object v0

    .line 1887
    throw v0

    .line 1888
    :cond_4f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1889
    .line 1890
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1891
    .line 1892
    .line 1893
    invoke-virtual {v10}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1894
    .line 1895
    .line 1896
    move-result-object v1

    .line 1897
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1898
    .line 1899
    .line 1900
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1901
    .line 1902
    .line 1903
    invoke-virtual {v10}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1904
    .line 1905
    .line 1906
    move-result-object v1

    .line 1907
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1908
    .line 1909
    .line 1910
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1911
    .line 1912
    .line 1913
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1914
    .line 1915
    .line 1916
    move-result-object v0

    .line 1917
    const/4 v1, 0x0

    .line 1918
    new-array v1, v1, [Ljava/lang/Object;

    .line 1919
    .line 1920
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1921
    .line 1922
    .line 1923
    move-result-object v0

    .line 1924
    throw v0

    .line 1925
    :cond_50
    invoke-virtual {v10}, Ljava/lang/Class;->isArray()Z

    .line 1926
    .line 1927
    .line 1928
    move-result v2

    .line 1929
    if-eqz v2, :cond_52

    .line 1930
    .line 1931
    invoke-virtual {v10}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 1932
    .line 1933
    .line 1934
    move-result-object v2

    .line 1935
    invoke-static {v2}, LAk/D$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 1936
    .line 1937
    .line 1938
    move-result-object v2

    .line 1939
    invoke-virtual {v0, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1940
    .line 1941
    .line 1942
    move-result v0

    .line 1943
    if-nez v0, :cond_51

    .line 1944
    .line 1945
    invoke-virtual {v7, v2, v13, v6}, LAk/G;->b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 1946
    .line 1947
    .line 1948
    move-result-object v0

    .line 1949
    new-instance v2, LAk/z$g;

    .line 1950
    .line 1951
    invoke-direct {v2, v9, v8, v1, v0}, LAk/z$g;-><init>(Ljava/lang/reflect/Method;ILjk/t;LAk/h;)V

    .line 1952
    .line 1953
    .line 1954
    new-instance v0, LAk/y;

    .line 1955
    .line 1956
    invoke-direct {v0, v2}, LAk/y;-><init>(LAk/z;)V

    .line 1957
    .line 1958
    .line 1959
    goto/16 :goto_10

    .line 1960
    .line 1961
    :cond_51
    const/4 v2, 0x0

    .line 1962
    new-array v0, v2, [Ljava/lang/Object;

    .line 1963
    .line 1964
    invoke-static {v9, v8, v4, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1965
    .line 1966
    .line 1967
    move-result-object v0

    .line 1968
    throw v0

    .line 1969
    :cond_52
    const/4 v2, 0x0

    .line 1970
    invoke-virtual {v0, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1971
    .line 1972
    .line 1973
    move-result v0

    .line 1974
    if-nez v0, :cond_53

    .line 1975
    .line 1976
    invoke-virtual {v7, v12, v13, v6}, LAk/G;->b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 1977
    .line 1978
    .line 1979
    move-result-object v0

    .line 1980
    new-instance v3, LAk/z$g;

    .line 1981
    .line 1982
    invoke-direct {v3, v9, v8, v1, v0}, LAk/z$g;-><init>(Ljava/lang/reflect/Method;ILjk/t;LAk/h;)V

    .line 1983
    .line 1984
    .line 1985
    goto/16 :goto_c

    .line 1986
    .line 1987
    :cond_53
    new-array v0, v2, [Ljava/lang/Object;

    .line 1988
    .line 1989
    invoke-static {v9, v8, v4, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 1990
    .line 1991
    .line 1992
    move-result-object v0

    .line 1993
    throw v0

    .line 1994
    :cond_54
    const/4 v2, 0x0

    .line 1995
    const-string v0, "@Part parameters can only be used with multipart encoding."

    .line 1996
    .line 1997
    new-array v1, v2, [Ljava/lang/Object;

    .line 1998
    .line 1999
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2000
    .line 2001
    .line 2002
    move-result-object v0

    .line 2003
    throw v0

    .line 2004
    :cond_55
    instance-of v1, v2, LBk/r;

    .line 2005
    .line 2006
    if-eqz v1, :cond_5b

    .line 2007
    .line 2008
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 2009
    .line 2010
    .line 2011
    iget-boolean v1, v5, LAk/D$a;->q:Z

    .line 2012
    .line 2013
    if-eqz v1, :cond_5a

    .line 2014
    .line 2015
    const/4 v3, 0x1

    .line 2016
    iput-boolean v3, v5, LAk/D$a;->g:Z

    .line 2017
    .line 2018
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2019
    .line 2020
    .line 2021
    move-result-object v1

    .line 2022
    invoke-virtual {v10, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 2023
    .line 2024
    .line 2025
    move-result v10

    .line 2026
    if-eqz v10, :cond_59

    .line 2027
    .line 2028
    invoke-static {v12, v1}, LAk/K;->f(Ljava/lang/reflect/Type;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 2029
    .line 2030
    .line 2031
    move-result-object v1

    .line 2032
    instance-of v10, v1, Ljava/lang/reflect/ParameterizedType;

    .line 2033
    .line 2034
    if-eqz v10, :cond_58

    .line 2035
    .line 2036
    check-cast v1, Ljava/lang/reflect/ParameterizedType;

    .line 2037
    .line 2038
    const/4 v10, 0x0

    .line 2039
    invoke-static {v10, v1}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 2040
    .line 2041
    .line 2042
    move-result-object v11

    .line 2043
    if-ne v4, v11, :cond_57

    .line 2044
    .line 2045
    invoke-static {v3, v1}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 2046
    .line 2047
    .line 2048
    move-result-object v1

    .line 2049
    invoke-static {v1}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2050
    .line 2051
    .line 2052
    move-result-object v3

    .line 2053
    invoke-virtual {v0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 2054
    .line 2055
    .line 2056
    move-result v0

    .line 2057
    if-nez v0, :cond_56

    .line 2058
    .line 2059
    invoke-virtual {v7, v1, v13, v6}, LAk/G;->b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 2060
    .line 2061
    .line 2062
    move-result-object v0

    .line 2063
    check-cast v2, LBk/r;

    .line 2064
    .line 2065
    new-instance v1, LAk/z$h;

    .line 2066
    .line 2067
    invoke-interface {v2}, LBk/r;->encoding()Ljava/lang/String;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v2

    .line 2071
    invoke-direct {v1, v9, v8, v0, v2}, LAk/z$h;-><init>(Ljava/lang/reflect/Method;ILAk/h;Ljava/lang/String;)V

    .line 2072
    .line 2073
    .line 2074
    :goto_d
    move-object v0, v1

    .line 2075
    goto/16 :goto_10

    .line 2076
    .line 2077
    :cond_56
    const-string v0, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead."

    .line 2078
    .line 2079
    const/4 v1, 0x0

    .line 2080
    new-array v1, v1, [Ljava/lang/Object;

    .line 2081
    .line 2082
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2083
    .line 2084
    .line 2085
    move-result-object v0

    .line 2086
    throw v0

    .line 2087
    :cond_57
    const/4 v1, 0x0

    .line 2088
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2089
    .line 2090
    const-string v2, "@PartMap keys must be of type String: "

    .line 2091
    .line 2092
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2093
    .line 2094
    .line 2095
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2096
    .line 2097
    .line 2098
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2099
    .line 2100
    .line 2101
    move-result-object v0

    .line 2102
    new-array v1, v1, [Ljava/lang/Object;

    .line 2103
    .line 2104
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2105
    .line 2106
    .line 2107
    move-result-object v0

    .line 2108
    throw v0

    .line 2109
    :cond_58
    const/4 v1, 0x0

    .line 2110
    new-array v0, v1, [Ljava/lang/Object;

    .line 2111
    .line 2112
    invoke-static {v9, v8, v15, v0}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2113
    .line 2114
    .line 2115
    move-result-object v0

    .line 2116
    throw v0

    .line 2117
    :cond_59
    const/4 v1, 0x0

    .line 2118
    const-string v0, "@PartMap parameter type must be Map."

    .line 2119
    .line 2120
    new-array v1, v1, [Ljava/lang/Object;

    .line 2121
    .line 2122
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2123
    .line 2124
    .line 2125
    move-result-object v0

    .line 2126
    throw v0

    .line 2127
    :cond_5a
    const/4 v1, 0x0

    .line 2128
    const-string v0, "@PartMap parameters can only be used with multipart encoding."

    .line 2129
    .line 2130
    new-array v1, v1, [Ljava/lang/Object;

    .line 2131
    .line 2132
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2133
    .line 2134
    .line 2135
    move-result-object v0

    .line 2136
    throw v0

    .line 2137
    :cond_5b
    instance-of v0, v2, LBk/a;

    .line 2138
    .line 2139
    if-eqz v0, :cond_5e

    .line 2140
    .line 2141
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 2142
    .line 2143
    .line 2144
    iget-boolean v0, v5, LAk/D$a;->p:Z

    .line 2145
    .line 2146
    if-nez v0, :cond_5d

    .line 2147
    .line 2148
    iget-boolean v0, v5, LAk/D$a;->q:Z

    .line 2149
    .line 2150
    if-nez v0, :cond_5d

    .line 2151
    .line 2152
    iget-boolean v0, v5, LAk/D$a;->h:Z

    .line 2153
    .line 2154
    if-nez v0, :cond_5c

    .line 2155
    .line 2156
    :try_start_1
    invoke-virtual {v7, v12, v13, v6}, LAk/G;->b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 2157
    .line 2158
    .line 2159
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 2160
    const/4 v10, 0x1

    .line 2161
    iput-boolean v10, v5, LAk/D$a;->h:Z

    .line 2162
    .line 2163
    new-instance v1, LAk/z$a;

    .line 2164
    .line 2165
    invoke-direct {v1, v9, v8, v0}, LAk/z$a;-><init>(Ljava/lang/reflect/Method;ILAk/h;)V

    .line 2166
    .line 2167
    .line 2168
    goto :goto_d

    .line 2169
    :catch_1
    move-exception v0

    .line 2170
    const-string v1, "Unable to create @Body converter for %s"

    .line 2171
    .line 2172
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v2

    .line 2176
    invoke-static {v9, v0, v8, v1, v2}, LAk/K;->l(Ljava/lang/reflect/Method;Ljava/lang/Exception;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2177
    .line 2178
    .line 2179
    move-result-object v0

    .line 2180
    throw v0

    .line 2181
    :cond_5c
    const-string v0, "Multiple @Body method annotations found."

    .line 2182
    .line 2183
    const/4 v1, 0x0

    .line 2184
    new-array v1, v1, [Ljava/lang/Object;

    .line 2185
    .line 2186
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2187
    .line 2188
    .line 2189
    move-result-object v0

    .line 2190
    throw v0

    .line 2191
    :cond_5d
    const/4 v1, 0x0

    .line 2192
    const-string v0, "@Body parameters cannot be used with form or multi-part encoding."

    .line 2193
    .line 2194
    new-array v1, v1, [Ljava/lang/Object;

    .line 2195
    .line 2196
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2197
    .line 2198
    .line 2199
    move-result-object v0

    .line 2200
    throw v0

    .line 2201
    :cond_5e
    instance-of v0, v2, LBk/x;

    .line 2202
    .line 2203
    if-eqz v0, :cond_62

    .line 2204
    .line 2205
    invoke-virtual {v5, v8, v12}, LAk/D$a;->c(ILjava/lang/reflect/Type;)V

    .line 2206
    .line 2207
    .line 2208
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2209
    .line 2210
    .line 2211
    move-result-object v0

    .line 2212
    const/16 v16, 0x1

    .line 2213
    .line 2214
    add-int/lit8 v1, v8, -0x1

    .line 2215
    .line 2216
    :goto_e
    if-ltz v1, :cond_61

    .line 2217
    .line 2218
    iget-object v2, v5, LAk/D$a;->v:[LAk/z;

    .line 2219
    .line 2220
    aget-object v2, v2, v1

    .line 2221
    .line 2222
    instance-of v3, v2, LAk/z$o;

    .line 2223
    .line 2224
    if-eqz v3, :cond_60

    .line 2225
    .line 2226
    check-cast v2, LAk/z$o;

    .line 2227
    .line 2228
    iget-object v2, v2, LAk/z$o;->a:Ljava/lang/Class;

    .line 2229
    .line 2230
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2231
    .line 2232
    .line 2233
    move-result v2

    .line 2234
    if-nez v2, :cond_5f

    .line 2235
    .line 2236
    goto :goto_f

    .line 2237
    :cond_5f
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2238
    .line 2239
    const-string v3, "@Tag type "

    .line 2240
    .line 2241
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2242
    .line 2243
    .line 2244
    const-string v3, " is duplicate of "

    .line 2245
    .line 2246
    invoke-static {v0, v2, v3}, LJ3/I;->b(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 2247
    .line 2248
    .line 2249
    sget-object v0, LAk/A;->a:LAk/B;

    .line 2250
    .line 2251
    invoke-virtual {v0, v9, v1}, LAk/B;->a(Ljava/lang/reflect/Method;I)Ljava/lang/String;

    .line 2252
    .line 2253
    .line 2254
    move-result-object v0

    .line 2255
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2256
    .line 2257
    .line 2258
    const-string v0, " and would always overwrite its value."

    .line 2259
    .line 2260
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2261
    .line 2262
    .line 2263
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2264
    .line 2265
    .line 2266
    move-result-object v0

    .line 2267
    const/4 v1, 0x0

    .line 2268
    new-array v1, v1, [Ljava/lang/Object;

    .line 2269
    .line 2270
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2271
    .line 2272
    .line 2273
    move-result-object v0

    .line 2274
    throw v0

    .line 2275
    :cond_60
    :goto_f
    add-int/lit8 v1, v1, -0x1

    .line 2276
    .line 2277
    goto :goto_e

    .line 2278
    :cond_61
    new-instance v1, LAk/z$o;

    .line 2279
    .line 2280
    invoke-direct {v1, v0}, LAk/z$o;-><init>(Ljava/lang/Class;)V

    .line 2281
    .line 2282
    .line 2283
    goto/16 :goto_d

    .line 2284
    .line 2285
    :cond_62
    const/4 v0, 0x0

    .line 2286
    :goto_10
    if-nez v0, :cond_63

    .line 2287
    .line 2288
    :goto_11
    const/16 v16, 0x1

    .line 2289
    .line 2290
    goto :goto_12

    .line 2291
    :cond_63
    if-nez v17, :cond_64

    .line 2292
    .line 2293
    move-object/from16 v17, v0

    .line 2294
    .line 2295
    goto :goto_11

    .line 2296
    :goto_12
    add-int/lit8 v3, v21, 0x1

    .line 2297
    .line 2298
    move-object/from16 v0, p0

    .line 2299
    .line 2300
    move-object/from16 v1, p1

    .line 2301
    .line 2302
    move-object/from16 v2, v20

    .line 2303
    .line 2304
    move/from16 v7, v22

    .line 2305
    .line 2306
    move/from16 v4, v23

    .line 2307
    .line 2308
    move/from16 v15, v24

    .line 2309
    .line 2310
    move-object/from16 v11, v25

    .line 2311
    .line 2312
    move/from16 v14, v26

    .line 2313
    .line 2314
    move-object/from16 v10, v27

    .line 2315
    .line 2316
    goto/16 :goto_8

    .line 2317
    .line 2318
    :cond_64
    const-string v0, "Multiple Retrofit annotations found, only one allowed."

    .line 2319
    .line 2320
    const/4 v1, 0x0

    .line 2321
    new-array v1, v1, [Ljava/lang/Object;

    .line 2322
    .line 2323
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2324
    .line 2325
    .line 2326
    move-result-object v0

    .line 2327
    throw v0

    .line 2328
    :cond_65
    :goto_13
    move/from16 v23, v4

    .line 2329
    .line 2330
    move/from16 v22, v7

    .line 2331
    .line 2332
    move-object/from16 v27, v10

    .line 2333
    .line 2334
    move-object/from16 v25, v11

    .line 2335
    .line 2336
    move/from16 v26, v14

    .line 2337
    .line 2338
    goto :goto_14

    .line 2339
    :cond_66
    const/16 v17, 0x0

    .line 2340
    .line 2341
    move-object/from16 v20, v2

    .line 2342
    .line 2343
    goto :goto_13

    .line 2344
    :goto_14
    if-nez v17, :cond_68

    .line 2345
    .line 2346
    if-eqz v26, :cond_67

    .line 2347
    .line 2348
    :try_start_2
    invoke-static {v12}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2349
    .line 2350
    .line 2351
    move-result-object v0

    .line 2352
    const-class v1, Lkotlin/coroutines/Continuation;

    .line 2353
    .line 2354
    if-ne v0, v1, :cond_67

    .line 2355
    .line 2356
    const/4 v10, 0x1

    .line 2357
    iput-boolean v10, v5, LAk/D$a;->w:Z
    :try_end_2
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_2 .. :try_end_2} :catch_2

    .line 2358
    .line 2359
    const/16 v17, 0x0

    .line 2360
    .line 2361
    goto :goto_15

    .line 2362
    :catch_2
    :cond_67
    const-string v0, "No Retrofit annotation found."

    .line 2363
    .line 2364
    const/4 v1, 0x0

    .line 2365
    new-array v1, v1, [Ljava/lang/Object;

    .line 2366
    .line 2367
    invoke-static {v9, v8, v0, v1}, LAk/K;->k(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2368
    .line 2369
    .line 2370
    move-result-object v0

    .line 2371
    throw v0

    .line 2372
    :cond_68
    :goto_15
    aput-object v17, v25, v8

    .line 2373
    .line 2374
    const/16 v16, 0x1

    .line 2375
    .line 2376
    add-int/lit8 v8, v8, 0x1

    .line 2377
    .line 2378
    move-object/from16 v0, p0

    .line 2379
    .line 2380
    move-object/from16 v1, p1

    .line 2381
    .line 2382
    move-object/from16 v2, v20

    .line 2383
    .line 2384
    move/from16 v7, v22

    .line 2385
    .line 2386
    move/from16 v4, v23

    .line 2387
    .line 2388
    move-object/from16 v10, v27

    .line 2389
    .line 2390
    const/4 v3, 0x0

    .line 2391
    goto/16 :goto_6

    .line 2392
    .line 2393
    :cond_69
    move-object/from16 v27, v10

    .line 2394
    .line 2395
    iget-object v0, v5, LAk/D$a;->r:Ljava/lang/String;

    .line 2396
    .line 2397
    if-nez v0, :cond_6b

    .line 2398
    .line 2399
    iget-boolean v0, v5, LAk/D$a;->m:Z

    .line 2400
    .line 2401
    if-eqz v0, :cond_6a

    .line 2402
    .line 2403
    goto :goto_16

    .line 2404
    :cond_6a
    iget-object v0, v5, LAk/D$a;->n:Ljava/lang/String;

    .line 2405
    .line 2406
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 2407
    .line 2408
    .line 2409
    move-result-object v0

    .line 2410
    const-string v1, "Missing either @%s URL or @Url parameter."

    .line 2411
    .line 2412
    const/4 v2, 0x0

    .line 2413
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2414
    .line 2415
    .line 2416
    move-result-object v0

    .line 2417
    throw v0

    .line 2418
    :cond_6b
    :goto_16
    iget-boolean v0, v5, LAk/D$a;->p:Z

    .line 2419
    .line 2420
    if-nez v0, :cond_6d

    .line 2421
    .line 2422
    iget-boolean v1, v5, LAk/D$a;->q:Z

    .line 2423
    .line 2424
    if-nez v1, :cond_6d

    .line 2425
    .line 2426
    iget-boolean v1, v5, LAk/D$a;->o:Z

    .line 2427
    .line 2428
    if-nez v1, :cond_6d

    .line 2429
    .line 2430
    iget-boolean v1, v5, LAk/D$a;->h:Z

    .line 2431
    .line 2432
    if-nez v1, :cond_6c

    .line 2433
    .line 2434
    goto :goto_17

    .line 2435
    :cond_6c
    const/4 v1, 0x0

    .line 2436
    new-array v0, v1, [Ljava/lang/Object;

    .line 2437
    .line 2438
    const-string v1, "Non-body HTTP method cannot contain @Body."

    .line 2439
    .line 2440
    const/4 v2, 0x0

    .line 2441
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2442
    .line 2443
    .line 2444
    move-result-object v0

    .line 2445
    throw v0

    .line 2446
    :cond_6d
    :goto_17
    if-eqz v0, :cond_6f

    .line 2447
    .line 2448
    iget-boolean v0, v5, LAk/D$a;->f:Z

    .line 2449
    .line 2450
    if-eqz v0, :cond_6e

    .line 2451
    .line 2452
    goto :goto_18

    .line 2453
    :cond_6e
    const/4 v1, 0x0

    .line 2454
    new-array v0, v1, [Ljava/lang/Object;

    .line 2455
    .line 2456
    const-string v1, "Form-encoded method must contain at least one @Field."

    .line 2457
    .line 2458
    const/4 v2, 0x0

    .line 2459
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2460
    .line 2461
    .line 2462
    move-result-object v0

    .line 2463
    throw v0

    .line 2464
    :cond_6f
    :goto_18
    iget-boolean v0, v5, LAk/D$a;->q:Z

    .line 2465
    .line 2466
    if-eqz v0, :cond_71

    .line 2467
    .line 2468
    iget-boolean v0, v5, LAk/D$a;->g:Z

    .line 2469
    .line 2470
    if-eqz v0, :cond_70

    .line 2471
    .line 2472
    goto :goto_19

    .line 2473
    :cond_70
    const/4 v1, 0x0

    .line 2474
    new-array v0, v1, [Ljava/lang/Object;

    .line 2475
    .line 2476
    const-string v1, "Multipart method must contain at least one @Part."

    .line 2477
    .line 2478
    const/4 v2, 0x0

    .line 2479
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2480
    .line 2481
    .line 2482
    move-result-object v0

    .line 2483
    throw v0

    .line 2484
    :cond_71
    :goto_19
    new-instance v2, LAk/D;

    .line 2485
    .line 2486
    invoke-direct {v2, v5}, LAk/D;-><init>(LAk/D$a;)V

    .line 2487
    .line 2488
    .line 2489
    invoke-virtual/range {p1 .. p1}, Ljava/lang/reflect/Method;->getGenericReturnType()Ljava/lang/reflect/Type;

    .line 2490
    .line 2491
    .line 2492
    move-result-object v0

    .line 2493
    invoke-static {v0}, LAk/K;->g(Ljava/lang/reflect/Type;)Z

    .line 2494
    .line 2495
    .line 2496
    move-result v1

    .line 2497
    if-nez v1, :cond_7e

    .line 2498
    .line 2499
    sget-object v1, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 2500
    .line 2501
    if-eq v0, v1, :cond_7d

    .line 2502
    .line 2503
    invoke-virtual/range {p1 .. p1}, Ljava/lang/reflect/AccessibleObject;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 2504
    .line 2505
    .line 2506
    move-result-object v0

    .line 2507
    iget-boolean v1, v2, LAk/D;->k:Z

    .line 2508
    .line 2509
    const-class v3, LAk/E;

    .line 2510
    .line 2511
    if-eqz v1, :cond_76

    .line 2512
    .line 2513
    invoke-virtual/range {p1 .. p1}, Ljava/lang/reflect/Method;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    .line 2514
    .line 2515
    .line 2516
    move-result-object v4

    .line 2517
    array-length v5, v4

    .line 2518
    const/16 v16, 0x1

    .line 2519
    .line 2520
    add-int/lit8 v5, v5, -0x1

    .line 2521
    .line 2522
    aget-object v4, v4, v5

    .line 2523
    .line 2524
    check-cast v4, Ljava/lang/reflect/ParameterizedType;

    .line 2525
    .line 2526
    invoke-interface {v4}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 2527
    .line 2528
    .line 2529
    move-result-object v4

    .line 2530
    const/4 v10, 0x0

    .line 2531
    aget-object v4, v4, v10

    .line 2532
    .line 2533
    instance-of v5, v4, Ljava/lang/reflect/WildcardType;

    .line 2534
    .line 2535
    if-eqz v5, :cond_72

    .line 2536
    .line 2537
    check-cast v4, Ljava/lang/reflect/WildcardType;

    .line 2538
    .line 2539
    invoke-interface {v4}, Ljava/lang/reflect/WildcardType;->getLowerBounds()[Ljava/lang/reflect/Type;

    .line 2540
    .line 2541
    .line 2542
    move-result-object v4

    .line 2543
    aget-object v4, v4, v10

    .line 2544
    .line 2545
    :cond_72
    invoke-static {v4}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2546
    .line 2547
    .line 2548
    move-result-object v5

    .line 2549
    const-class v6, LAk/d;

    .line 2550
    .line 2551
    if-ne v5, v3, :cond_73

    .line 2552
    .line 2553
    instance-of v5, v4, Ljava/lang/reflect/ParameterizedType;

    .line 2554
    .line 2555
    if-eqz v5, :cond_73

    .line 2556
    .line 2557
    check-cast v4, Ljava/lang/reflect/ParameterizedType;

    .line 2558
    .line 2559
    invoke-static {v10, v4}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 2560
    .line 2561
    .line 2562
    move-result-object v4

    .line 2563
    move-object v5, v4

    .line 2564
    move/from16 v19, v10

    .line 2565
    .line 2566
    const/4 v4, 0x1

    .line 2567
    goto :goto_1a

    .line 2568
    :cond_73
    invoke-static {v4}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2569
    .line 2570
    .line 2571
    move-result-object v5

    .line 2572
    if-eq v5, v6, :cond_75

    .line 2573
    .line 2574
    invoke-static {v4}, LAk/K;->i(Ljava/lang/reflect/Type;)Z

    .line 2575
    .line 2576
    .line 2577
    move-result v19

    .line 2578
    move-object v5, v4

    .line 2579
    move v4, v10

    .line 2580
    :goto_1a
    new-instance v7, LAk/K$b;

    .line 2581
    .line 2582
    const/4 v11, 0x1

    .line 2583
    new-array v8, v11, [Ljava/lang/reflect/Type;

    .line 2584
    .line 2585
    aput-object v5, v8, v10

    .line 2586
    .line 2587
    const/4 v5, 0x0

    .line 2588
    invoke-direct {v7, v5, v6, v8}, LAk/K$b;-><init>(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)V

    .line 2589
    .line 2590
    .line 2591
    const-class v5, LAk/I;

    .line 2592
    .line 2593
    invoke-static {v5, v0}, LAk/K;->h(Ljava/lang/Class;[Ljava/lang/annotation/Annotation;)Z

    .line 2594
    .line 2595
    .line 2596
    move-result v5

    .line 2597
    if-eqz v5, :cond_74

    .line 2598
    .line 2599
    goto :goto_1b

    .line 2600
    :cond_74
    array-length v5, v0

    .line 2601
    add-int/2addr v5, v11

    .line 2602
    new-array v5, v5, [Ljava/lang/annotation/Annotation;

    .line 2603
    .line 2604
    sget-object v6, LAk/J;->a:LAk/J;

    .line 2605
    .line 2606
    aput-object v6, v5, v10

    .line 2607
    .line 2608
    array-length v6, v0

    .line 2609
    invoke-static {v0, v10, v5, v11, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2610
    .line 2611
    .line 2612
    move-object v0, v5

    .line 2613
    :goto_1b
    move v5, v4

    .line 2614
    move/from16 v6, v19

    .line 2615
    .line 2616
    move-object/from16 v4, p1

    .line 2617
    .line 2618
    :goto_1c
    move-object/from16 v8, p0

    .line 2619
    .line 2620
    goto :goto_1d

    .line 2621
    :cond_75
    check-cast v4, Ljava/lang/reflect/ParameterizedType;

    .line 2622
    .line 2623
    invoke-static {v10, v4}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 2624
    .line 2625
    .line 2626
    move-result-object v0

    .line 2627
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 2628
    .line 2629
    .line 2630
    move-result-object v0

    .line 2631
    const-string v1, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s"

    .line 2632
    .line 2633
    move-object/from16 v4, p1

    .line 2634
    .line 2635
    const/4 v2, 0x0

    .line 2636
    invoke-static {v4, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2637
    .line 2638
    .line 2639
    move-result-object v0

    .line 2640
    throw v0

    .line 2641
    :cond_76
    move-object/from16 v4, p1

    .line 2642
    .line 2643
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getGenericReturnType()Ljava/lang/reflect/Type;

    .line 2644
    .line 2645
    .line 2646
    move-result-object v7

    .line 2647
    const/4 v5, 0x0

    .line 2648
    const/4 v6, 0x0

    .line 2649
    goto :goto_1c

    .line 2650
    :goto_1d
    :try_start_3
    invoke-virtual {v8, v7, v0}, LAk/G;->a(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)LAk/e;

    .line 2651
    .line 2652
    .line 2653
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_4

    .line 2654
    invoke-interface {v0}, LAk/e;->a()Ljava/lang/reflect/Type;

    .line 2655
    .line 2656
    .line 2657
    move-result-object v7

    .line 2658
    const-class v9, Ljk/D;

    .line 2659
    .line 2660
    if-eq v7, v9, :cond_7c

    .line 2661
    .line 2662
    if-eq v7, v3, :cond_7b

    .line 2663
    .line 2664
    iget-object v3, v2, LAk/D;->c:Ljava/lang/String;

    .line 2665
    .line 2666
    move-object/from16 v9, v27

    .line 2667
    .line 2668
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2669
    .line 2670
    .line 2671
    move-result v3

    .line 2672
    if-eqz v3, :cond_78

    .line 2673
    .line 2674
    const-class v3, Ljava/lang/Void;

    .line 2675
    .line 2676
    invoke-virtual {v3, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2677
    .line 2678
    .line 2679
    move-result v3

    .line 2680
    if-nez v3, :cond_78

    .line 2681
    .line 2682
    invoke-static {v7}, LAk/K;->i(Ljava/lang/reflect/Type;)Z

    .line 2683
    .line 2684
    .line 2685
    move-result v3

    .line 2686
    if-eqz v3, :cond_77

    .line 2687
    .line 2688
    goto :goto_1e

    .line 2689
    :cond_77
    const/4 v10, 0x0

    .line 2690
    new-array v0, v10, [Ljava/lang/Object;

    .line 2691
    .line 2692
    const-string v1, "HEAD method must use Void or Unit as response type."

    .line 2693
    .line 2694
    const/4 v2, 0x0

    .line 2695
    invoke-static {v4, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2696
    .line 2697
    .line 2698
    move-result-object v0

    .line 2699
    throw v0

    .line 2700
    :cond_78
    :goto_1e
    invoke-virtual {v4}, Ljava/lang/reflect/AccessibleObject;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 2701
    .line 2702
    .line 2703
    move-result-object v3

    .line 2704
    :try_start_4
    invoke-virtual {v8, v7, v3}, LAk/G;->c(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 2705
    .line 2706
    .line 2707
    move-result-object v4
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_3

    .line 2708
    iget-object v3, v8, LAk/G;->b:Ljk/e$a;

    .line 2709
    .line 2710
    if-nez v1, :cond_79

    .line 2711
    .line 2712
    new-instance v1, LAk/o$a;

    .line 2713
    .line 2714
    invoke-direct {v1, v2, v3, v4, v0}, LAk/o$a;-><init>(LAk/D;Ljk/e$a;LAk/h;LAk/e;)V

    .line 2715
    .line 2716
    .line 2717
    return-object v1

    .line 2718
    :cond_79
    if-eqz v5, :cond_7a

    .line 2719
    .line 2720
    new-instance v1, LAk/o$c;

    .line 2721
    .line 2722
    invoke-direct {v1, v2, v3, v4, v0}, LAk/o$c;-><init>(LAk/D;Ljk/e$a;LAk/h;LAk/e;)V

    .line 2723
    .line 2724
    .line 2725
    return-object v1

    .line 2726
    :cond_7a
    new-instance v1, LAk/o$b;

    .line 2727
    .line 2728
    move-object v5, v0

    .line 2729
    invoke-direct/range {v1 .. v6}, LAk/o$b;-><init>(LAk/D;Ljk/e$a;LAk/h;LAk/e;Z)V

    .line 2730
    .line 2731
    .line 2732
    return-object v1

    .line 2733
    :catch_3
    move-exception v0

    .line 2734
    const-string v1, "Unable to create converter for %s"

    .line 2735
    .line 2736
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 2737
    .line 2738
    .line 2739
    move-result-object v2

    .line 2740
    invoke-static {v4, v0, v1, v2}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2741
    .line 2742
    .line 2743
    move-result-object v0

    .line 2744
    throw v0

    .line 2745
    :cond_7b
    const/4 v1, 0x0

    .line 2746
    new-array v0, v1, [Ljava/lang/Object;

    .line 2747
    .line 2748
    const-string v1, "Response must include generic type (e.g., Response<String>)"

    .line 2749
    .line 2750
    const/4 v2, 0x0

    .line 2751
    invoke-static {v4, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2752
    .line 2753
    .line 2754
    move-result-object v0

    .line 2755
    throw v0

    .line 2756
    :cond_7c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2757
    .line 2758
    const-string v1, "\'"

    .line 2759
    .line 2760
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2761
    .line 2762
    .line 2763
    invoke-static {v7}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2764
    .line 2765
    .line 2766
    move-result-object v1

    .line 2767
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 2768
    .line 2769
    .line 2770
    move-result-object v1

    .line 2771
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2772
    .line 2773
    .line 2774
    const-string v1, "\' is not a valid response body type. Did you mean ResponseBody?"

    .line 2775
    .line 2776
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2777
    .line 2778
    .line 2779
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2780
    .line 2781
    .line 2782
    move-result-object v0

    .line 2783
    const/4 v1, 0x0

    .line 2784
    new-array v1, v1, [Ljava/lang/Object;

    .line 2785
    .line 2786
    const/4 v2, 0x0

    .line 2787
    invoke-static {v4, v2, v0, v1}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2788
    .line 2789
    .line 2790
    move-result-object v0

    .line 2791
    throw v0

    .line 2792
    :catch_4
    move-exception v0

    .line 2793
    const-string v1, "Unable to create call adapter for %s"

    .line 2794
    .line 2795
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 2796
    .line 2797
    .line 2798
    move-result-object v2

    .line 2799
    invoke-static {v4, v0, v1, v2}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2800
    .line 2801
    .line 2802
    move-result-object v0

    .line 2803
    throw v0

    .line 2804
    :cond_7d
    move-object/from16 v4, p1

    .line 2805
    .line 2806
    const/4 v1, 0x0

    .line 2807
    new-array v0, v1, [Ljava/lang/Object;

    .line 2808
    .line 2809
    const-string v1, "Service methods cannot return void."

    .line 2810
    .line 2811
    const/4 v2, 0x0

    .line 2812
    invoke-static {v4, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2813
    .line 2814
    .line 2815
    move-result-object v0

    .line 2816
    throw v0

    .line 2817
    :cond_7e
    move-object/from16 v4, p1

    .line 2818
    .line 2819
    const/4 v2, 0x0

    .line 2820
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 2821
    .line 2822
    .line 2823
    move-result-object v0

    .line 2824
    const-string v1, "Method return type must not include a type variable or wildcard: %s"

    .line 2825
    .line 2826
    invoke-static {v4, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2827
    .line 2828
    .line 2829
    move-result-object v0

    .line 2830
    throw v0

    .line 2831
    :cond_7f
    move v1, v3

    .line 2832
    const/4 v2, 0x0

    .line 2833
    new-array v0, v1, [Ljava/lang/Object;

    .line 2834
    .line 2835
    const-string v1, "HTTP method annotation is required (e.g., @GET, @POST, etc.)."

    .line 2836
    .line 2837
    invoke-static {v9, v2, v1, v0}, LAk/K;->j(Ljava/lang/reflect/Method;Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;

    .line 2838
    .line 2839
    .line 2840
    move-result-object v0

    .line 2841
    throw v0
.end method


# virtual methods
.method public abstract a([Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
.end method
