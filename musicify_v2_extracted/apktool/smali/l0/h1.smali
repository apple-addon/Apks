.class public abstract Ll0/h1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll0/h1$a;
    }
.end annotation


# instance fields
.field public final a:Lm0/j;

.field public final b:Lb0/D0;

.field public final c:Lb0/P0$a;

.field public d:LF/F;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lm0/j;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 10
    .line 11
    iput v1, v0, Lm0/j;->a:F

    .line 12
    .line 13
    iput-object v0, p0, Ll0/h1;->a:Lm0/j;

    .line 14
    .line 15
    new-instance v0, Lb0/D0;

    .line 16
    .line 17
    invoke-direct {v0}, Lb0/D0;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Ll0/h1;->b:Lb0/D0;

    .line 21
    .line 22
    sget-object v0, Lb0/P0;->a:Lb0/P0$a;

    .line 23
    .line 24
    iput-object v0, p0, Ll0/h1;->c:Lb0/P0$a;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public a(Landroid/view/KeyEvent;Ll0/m1;Ll0/l1;Lm0/q;LK/b0;Lp1/a1;ZZLI/s0;)Z
    .locals 20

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
    const/4 v8, 0x1

    .line 8
    invoke-static {v1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v9

    .line 12
    invoke-static {v1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v11, 0x0

    .line 17
    if-ne v2, v8, :cond_1

    .line 18
    .line 19
    iget-object v1, v0, Ll0/h1;->d:LF/F;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1, v9, v10}, LF/s;->a(J)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, v8, :cond_2

    .line 28
    .line 29
    iget-object v0, v0, Ll0/h1;->d:LF/F;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, v9, v10}, LF/F;->e(J)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return v8

    .line 37
    :cond_1
    invoke-static {v1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    invoke-static {v1}, LW/K;->f(Landroid/view/KeyEvent;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    :cond_2
    return v11

    .line 50
    :cond_3
    invoke-static {v1}, LW/K;->f(Landroid/view/KeyEvent;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    iget-object v7, v0, Ll0/h1;->a:Lm0/j;

    .line 55
    .line 56
    const/4 v12, 0x4

    .line 57
    const/4 v13, 0x0

    .line 58
    const/high16 v14, 0x7fc00000    # Float.NaN

    .line 59
    .line 60
    if-eqz v2, :cond_5

    .line 61
    .line 62
    iget-object v2, v0, Ll0/h1;->b:Lb0/D0;

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Lb0/D0;->a(Landroid/view/KeyEvent;)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-eqz v2, :cond_5

    .line 69
    .line 70
    new-instance v4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const/4 v5, 0x2

    .line 73
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-eqz p7, :cond_4

    .line 89
    .line 90
    invoke-static {v1}, LBj/a;->i(Landroid/view/KeyEvent;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    xor-int/2addr v1, v8

    .line 95
    invoke-static {v3, v2, v13, v1, v12}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 96
    .line 97
    .line 98
    iput v14, v7, Lm0/j;->a:F

    .line 99
    .line 100
    goto/16 :goto_14

    .line 101
    .line 102
    :cond_4
    move v8, v11

    .line 103
    goto/16 :goto_14

    .line 104
    .line 105
    :cond_5
    iget-object v2, v0, Ll0/h1;->c:Lb0/P0$a;

    .line 106
    .line 107
    invoke-virtual {v2, v1}, Lb0/P0$a;->a(Landroid/view/KeyEvent;)Lb0/N0;

    .line 108
    .line 109
    .line 110
    move-result-object v15

    .line 111
    if-eqz v15, :cond_6

    .line 112
    .line 113
    invoke-virtual {v15}, Lb0/N0;->a()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eqz v2, :cond_7

    .line 118
    .line 119
    if-nez p7, :cond_7

    .line 120
    .line 121
    :cond_6
    move v6, v11

    .line 122
    goto/16 :goto_13

    .line 123
    .line 124
    :cond_7
    invoke-virtual/range {p3 .. p3}, Ll0/l1;->c()Lz1/Q;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual/range {p3 .. p3}, Ll0/l1;->e()Lm1/A;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const-wide v16, 0xffffffffL

    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    if-eqz v2, :cond_b

    .line 138
    .line 139
    invoke-interface {v2}, Lm1/A;->b()Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-eqz v5, :cond_8

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_8
    move-object v2, v13

    .line 147
    :goto_0
    if-eqz v2, :cond_b

    .line 148
    .line 149
    invoke-virtual/range {p3 .. p3}, Ll0/l1;->b()Lm1/A;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    if-eqz v5, :cond_a

    .line 154
    .line 155
    invoke-interface {v5}, Lm1/A;->b()Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-eqz v6, :cond_9

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_9
    move-object v5, v13

    .line 163
    :goto_1
    if-eqz v5, :cond_a

    .line 164
    .line 165
    invoke-interface {v5, v2, v8}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    goto :goto_2

    .line 170
    :cond_a
    move-object v2, v13

    .line 171
    :goto_2
    if-eqz v2, :cond_b

    .line 172
    .line 173
    invoke-virtual {v2}, LU0/d;->e()J

    .line 174
    .line 175
    .line 176
    move-result-wide v5

    .line 177
    and-long v5, v5, v16

    .line 178
    .line 179
    long-to-int v2, v5

    .line 180
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    move v6, v2

    .line 185
    goto :goto_3

    .line 186
    :cond_b
    move v6, v14

    .line 187
    :goto_3
    new-instance v2, Lm0/d;

    .line 188
    .line 189
    invoke-static {v1}, LBj/a;->i(Landroid/view/KeyEvent;)Z

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    invoke-direct/range {v2 .. v7}, Lm0/d;-><init>(Ll0/m1;Lz1/Q;ZFLm0/j;)V

    .line 194
    .line 195
    .line 196
    sget-object v4, Ll0/h1$a;->a:[I

    .line 197
    .line 198
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    aget v4, v4, v5

    .line 203
    .line 204
    const-wide/16 v11, 0x0

    .line 205
    .line 206
    const/16 v18, 0x20

    .line 207
    .line 208
    iget-object v6, v2, Lm0/d;->j:Ljava/lang/String;

    .line 209
    .line 210
    iget-object v14, v3, Ll0/m1;->a:Lk0/e;

    .line 211
    .line 212
    packed-switch v4, :pswitch_data_0

    .line 213
    .line 214
    .line 215
    new-instance v0, Lai/n;

    .line 216
    .line 217
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 218
    .line 219
    .line 220
    throw v0

    .line 221
    :pswitch_0
    invoke-interface/range {p6 .. p6}, Lp1/a1;->a()V

    .line 222
    .line 223
    .line 224
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    move v6, v8

    .line 227
    goto/16 :goto_10

    .line 228
    .line 229
    :pswitch_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    goto/16 :goto_f

    .line 232
    .line 233
    :pswitch_2
    iget-object v1, v14, Lk0/e;->e:LPe/d;

    .line 234
    .line 235
    iget-object v1, v1, LPe/d;->a:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v1, Lk0/e;

    .line 238
    .line 239
    iget-object v4, v1, Lk0/e;->a:Lk0/h;

    .line 240
    .line 241
    iget-object v6, v4, Lk0/h;->a:Ln0/e;

    .line 242
    .line 243
    iget-object v7, v6, Ln0/e;->c:LM0/q;

    .line 244
    .line 245
    invoke-virtual {v7}, LM0/q;->isEmpty()Z

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    if-nez v7, :cond_d

    .line 250
    .line 251
    iget-object v4, v4, Lk0/h;->b:Lz0/C0;

    .line 252
    .line 253
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    check-cast v4, Ln0/d;

    .line 258
    .line 259
    if-nez v4, :cond_d

    .line 260
    .line 261
    iget-object v4, v6, Ln0/e;->c:LM0/q;

    .line 262
    .line 263
    invoke-virtual {v4}, LM0/q;->isEmpty()Z

    .line 264
    .line 265
    .line 266
    move-result v4

    .line 267
    if-eqz v4, :cond_c

    .line 268
    .line 269
    const-string v4, "It\'s an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function."

    .line 270
    .line 271
    invoke-static {v4}, LR/d;->c(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    :cond_c
    iget-object v4, v6, Ln0/e;->c:LM0/q;

    .line 275
    .line 276
    invoke-static {v4}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    iget-object v6, v6, Ln0/e;->b:LM0/q;

    .line 281
    .line 282
    invoke-virtual {v6, v4}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    check-cast v4, Ln0/d;

    .line 286
    .line 287
    iget-object v6, v1, Lk0/e;->b:Lk0/a;

    .line 288
    .line 289
    invoke-virtual {v6}, Lk0/a;->a()Ll0/n;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    invoke-virtual {v6}, Ll0/n;->b()V

    .line 294
    .line 295
    .line 296
    iget-object v6, v1, Lk0/e;->b:Lk0/a;

    .line 297
    .line 298
    iget v7, v4, Ln0/d;->a:I

    .line 299
    .line 300
    iget-object v8, v4, Ln0/d;->b:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 303
    .line 304
    .line 305
    move-result v8

    .line 306
    add-int/2addr v8, v7

    .line 307
    iget-object v5, v4, Ln0/d;->c:Ljava/lang/String;

    .line 308
    .line 309
    invoke-virtual {v6, v7, v8, v5}, Lk0/a;->c(IILjava/lang/CharSequence;)V

    .line 310
    .line 311
    .line 312
    iget-wide v4, v4, Ln0/d;->e:J

    .line 313
    .line 314
    shr-long v7, v4, v18

    .line 315
    .line 316
    long-to-int v7, v7

    .line 317
    and-long v4, v4, v16

    .line 318
    .line 319
    long-to-int v4, v4

    .line 320
    invoke-static {v6, v7, v4}, LRe/M;->g(Lk0/a;II)V

    .line 321
    .line 322
    .line 323
    iget-object v4, v1, Lk0/e;->b:Lk0/a;

    .line 324
    .line 325
    const/16 v5, 0xf

    .line 326
    .line 327
    invoke-static {v4, v11, v12, v13, v5}, Lk0/a;->g(Lk0/a;JLz1/W;I)Lk0/b;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    invoke-virtual {v1}, Lk0/e;->b()Lk0/b;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    const/4 v6, 0x1

    .line 336
    invoke-virtual {v1, v5, v4, v6}, Lk0/e;->d(Lk0/b;Lk0/b;Z)V

    .line 337
    .line 338
    .line 339
    :cond_d
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 340
    .line 341
    goto/16 :goto_f

    .line 342
    .line 343
    :pswitch_3
    iget-object v1, v14, Lk0/e;->e:LPe/d;

    .line 344
    .line 345
    iget-object v1, v1, LPe/d;->a:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v1, Lk0/e;

    .line 348
    .line 349
    iget-object v4, v1, Lk0/e;->a:Lk0/h;

    .line 350
    .line 351
    iget-object v5, v4, Lk0/h;->a:Ln0/e;

    .line 352
    .line 353
    iget-object v6, v5, Ln0/e;->b:LM0/q;

    .line 354
    .line 355
    invoke-virtual {v6}, LM0/q;->isEmpty()Z

    .line 356
    .line 357
    .line 358
    move-result v6

    .line 359
    if-eqz v6, :cond_e

    .line 360
    .line 361
    iget-object v6, v4, Lk0/h;->b:Lz0/C0;

    .line 362
    .line 363
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v6

    .line 367
    check-cast v6, Ln0/d;

    .line 368
    .line 369
    if-eqz v6, :cond_10

    .line 370
    .line 371
    :cond_e
    invoke-virtual {v4}, Lk0/h;->a()V

    .line 372
    .line 373
    .line 374
    iget-object v4, v5, Ln0/e;->b:LM0/q;

    .line 375
    .line 376
    invoke-virtual {v4}, LM0/q;->isEmpty()Z

    .line 377
    .line 378
    .line 379
    move-result v4

    .line 380
    if-eqz v4, :cond_f

    .line 381
    .line 382
    const-string v4, "It\'s an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function."

    .line 383
    .line 384
    invoke-static {v4}, LR/d;->c(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    :cond_f
    iget-object v4, v5, Ln0/e;->b:LM0/q;

    .line 388
    .line 389
    invoke-static {v4}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    iget-object v5, v5, Ln0/e;->c:LM0/q;

    .line 394
    .line 395
    invoke-virtual {v5, v4}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    check-cast v4, Ln0/d;

    .line 399
    .line 400
    iget-object v5, v1, Lk0/e;->b:Lk0/a;

    .line 401
    .line 402
    invoke-virtual {v5}, Lk0/a;->a()Ll0/n;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    invoke-virtual {v5}, Ll0/n;->b()V

    .line 407
    .line 408
    .line 409
    iget-object v5, v1, Lk0/e;->b:Lk0/a;

    .line 410
    .line 411
    iget v6, v4, Ln0/d;->a:I

    .line 412
    .line 413
    iget-object v7, v4, Ln0/d;->c:Ljava/lang/String;

    .line 414
    .line 415
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 416
    .line 417
    .line 418
    move-result v7

    .line 419
    add-int/2addr v7, v6

    .line 420
    iget-object v8, v4, Ln0/d;->b:Ljava/lang/String;

    .line 421
    .line 422
    invoke-virtual {v5, v6, v7, v8}, Lk0/a;->c(IILjava/lang/CharSequence;)V

    .line 423
    .line 424
    .line 425
    iget-wide v6, v4, Ln0/d;->d:J

    .line 426
    .line 427
    shr-long v11, v6, v18

    .line 428
    .line 429
    long-to-int v4, v11

    .line 430
    and-long v6, v6, v16

    .line 431
    .line 432
    long-to-int v6, v6

    .line 433
    invoke-static {v5, v4, v6}, LRe/M;->g(Lk0/a;II)V

    .line 434
    .line 435
    .line 436
    iget-object v4, v1, Lk0/e;->b:Lk0/a;

    .line 437
    .line 438
    const/16 v5, 0xf

    .line 439
    .line 440
    const-wide/16 v6, 0x0

    .line 441
    .line 442
    invoke-static {v4, v6, v7, v13, v5}, Lk0/a;->g(Lk0/a;JLz1/W;I)Lk0/b;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    invoke-virtual {v1}, Lk0/e;->b()Lk0/b;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    const/4 v6, 0x1

    .line 451
    invoke-virtual {v1, v5, v4, v6}, Lk0/e;->d(Lk0/b;Lk0/b;Z)V

    .line 452
    .line 453
    .line 454
    :cond_10
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 455
    .line 456
    goto/16 :goto_f

    .line 457
    .line 458
    :pswitch_4
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 459
    .line 460
    iput v1, v7, Lm0/j;->a:F

    .line 461
    .line 462
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    if-lez v1, :cond_2b

    .line 467
    .line 468
    iget-wide v4, v2, Lm0/d;->h:J

    .line 469
    .line 470
    sget v1, Lz1/W;->c:I

    .line 471
    .line 472
    and-long v4, v4, v16

    .line 473
    .line 474
    long-to-int v1, v4

    .line 475
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 476
    .line 477
    .line 478
    move-result-wide v4

    .line 479
    iput-wide v4, v2, Lm0/d;->h:J

    .line 480
    .line 481
    goto/16 :goto_f

    .line 482
    .line 483
    :pswitch_5
    invoke-virtual {v2}, Lm0/d;->m()V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 487
    .line 488
    .line 489
    goto/16 :goto_f

    .line 490
    .line 491
    :pswitch_6
    invoke-virtual {v2}, Lm0/d;->n()V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 495
    .line 496
    .line 497
    goto/16 :goto_f

    .line 498
    .line 499
    :pswitch_7
    invoke-virtual {v2}, Lm0/d;->f()V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 503
    .line 504
    .line 505
    goto/16 :goto_f

    .line 506
    .line 507
    :pswitch_8
    invoke-virtual {v2}, Lm0/d;->r()V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 511
    .line 512
    .line 513
    goto/16 :goto_f

    .line 514
    .line 515
    :pswitch_9
    invoke-virtual {v2}, Lm0/d;->e()V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 519
    .line 520
    .line 521
    goto/16 :goto_f

    .line 522
    .line 523
    :pswitch_a
    invoke-virtual {v2}, Lm0/d;->q()V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 527
    .line 528
    .line 529
    goto/16 :goto_f

    .line 530
    .line 531
    :pswitch_b
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 532
    .line 533
    .line 534
    move-result v1

    .line 535
    if-eqz v1, :cond_11

    .line 536
    .line 537
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 538
    .line 539
    .line 540
    goto :goto_4

    .line 541
    :cond_11
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 542
    .line 543
    .line 544
    :goto_4
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 545
    .line 546
    .line 547
    goto/16 :goto_f

    .line 548
    .line 549
    :pswitch_c
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 550
    .line 551
    .line 552
    move-result v1

    .line 553
    if-eqz v1, :cond_12

    .line 554
    .line 555
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 556
    .line 557
    .line 558
    goto :goto_5

    .line 559
    :cond_12
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 560
    .line 561
    .line 562
    :goto_5
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 563
    .line 564
    .line 565
    goto/16 :goto_f

    .line 566
    .line 567
    :pswitch_d
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 568
    .line 569
    .line 570
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 571
    .line 572
    .line 573
    goto/16 :goto_f

    .line 574
    .line 575
    :pswitch_e
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 579
    .line 580
    .line 581
    goto/16 :goto_f

    .line 582
    .line 583
    :pswitch_f
    invoke-virtual {v2}, Lm0/d;->h()V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 587
    .line 588
    .line 589
    goto/16 :goto_f

    .line 590
    .line 591
    :pswitch_10
    invoke-virtual {v2}, Lm0/d;->k()V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 595
    .line 596
    .line 597
    goto/16 :goto_f

    .line 598
    .line 599
    :pswitch_11
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    if-eqz v1, :cond_13

    .line 604
    .line 605
    invoke-virtual {v2}, Lm0/d;->i()V

    .line 606
    .line 607
    .line 608
    goto :goto_6

    .line 609
    :cond_13
    invoke-virtual {v2}, Lm0/d;->l()V

    .line 610
    .line 611
    .line 612
    :goto_6
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 613
    .line 614
    .line 615
    goto/16 :goto_f

    .line 616
    .line 617
    :pswitch_12
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 618
    .line 619
    .line 620
    move-result v1

    .line 621
    if-eqz v1, :cond_14

    .line 622
    .line 623
    invoke-virtual {v2}, Lm0/d;->l()V

    .line 624
    .line 625
    .line 626
    goto :goto_7

    .line 627
    :cond_14
    invoke-virtual {v2}, Lm0/d;->i()V

    .line 628
    .line 629
    .line 630
    :goto_7
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 631
    .line 632
    .line 633
    goto/16 :goto_f

    .line 634
    .line 635
    :pswitch_13
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 636
    .line 637
    .line 638
    move-result v1

    .line 639
    if-eqz v1, :cond_15

    .line 640
    .line 641
    invoke-virtual {v2}, Lm0/d;->g()V

    .line 642
    .line 643
    .line 644
    goto :goto_8

    .line 645
    :cond_15
    invoke-virtual {v2}, Lm0/d;->j()V

    .line 646
    .line 647
    .line 648
    :goto_8
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 649
    .line 650
    .line 651
    goto/16 :goto_f

    .line 652
    .line 653
    :pswitch_14
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 654
    .line 655
    .line 656
    move-result v1

    .line 657
    if-eqz v1, :cond_16

    .line 658
    .line 659
    invoke-virtual {v2}, Lm0/d;->j()V

    .line 660
    .line 661
    .line 662
    goto :goto_9

    .line 663
    :cond_16
    invoke-virtual {v2}, Lm0/d;->g()V

    .line 664
    .line 665
    .line 666
    :goto_9
    invoke-virtual {v2}, Lm0/d;->s()V

    .line 667
    .line 668
    .line 669
    goto/16 :goto_f

    .line 670
    .line 671
    :pswitch_15
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 672
    .line 673
    iput v1, v7, Lm0/j;->a:F

    .line 674
    .line 675
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    if-lez v1, :cond_2b

    .line 680
    .line 681
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 682
    .line 683
    .line 684
    move-result v1

    .line 685
    const/4 v6, 0x0

    .line 686
    invoke-static {v6, v1}, LNj/u0;->d(II)J

    .line 687
    .line 688
    .line 689
    move-result-wide v4

    .line 690
    iput-wide v4, v2, Lm0/d;->h:J

    .line 691
    .line 692
    goto/16 :goto_f

    .line 693
    .line 694
    :pswitch_16
    const/4 v6, 0x0

    .line 695
    if-nez p8, :cond_17

    .line 696
    .line 697
    invoke-static {v1}, LBj/a;->i(Landroid/view/KeyEvent;)Z

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    const/16 v19, 0x1

    .line 702
    .line 703
    xor-int/lit8 v1, v1, 0x1

    .line 704
    .line 705
    const-string v4, "\t"

    .line 706
    .line 707
    const/4 v5, 0x4

    .line 708
    invoke-static {v3, v4, v13, v1, v5}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 709
    .line 710
    .line 711
    move/from16 v11, v19

    .line 712
    .line 713
    goto :goto_a

    .line 714
    :cond_17
    const/16 v19, 0x1

    .line 715
    .line 716
    move v11, v6

    .line 717
    :goto_a
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 718
    .line 719
    move v6, v11

    .line 720
    goto/16 :goto_10

    .line 721
    .line 722
    :pswitch_17
    move/from16 v19, v8

    .line 723
    .line 724
    const/4 v5, 0x4

    .line 725
    if-nez p8, :cond_18

    .line 726
    .line 727
    invoke-static {v1}, LBj/a;->i(Landroid/view/KeyEvent;)Z

    .line 728
    .line 729
    .line 730
    move-result v1

    .line 731
    xor-int/lit8 v1, v1, 0x1

    .line 732
    .line 733
    const-string v4, "\n"

    .line 734
    .line 735
    invoke-static {v3, v4, v13, v1, v5}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 736
    .line 737
    .line 738
    const/4 v1, 0x1

    .line 739
    goto :goto_b

    .line 740
    :cond_18
    invoke-virtual/range {p9 .. p9}, LI/s0;->invoke()Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    check-cast v1, Ljava/lang/Boolean;

    .line 745
    .line 746
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 747
    .line 748
    .line 749
    move-result v1

    .line 750
    :goto_b
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 751
    .line 752
    move v6, v1

    .line 753
    goto/16 :goto_10

    .line 754
    .line 755
    :pswitch_18
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v2}, Lm0/d;->a()V

    .line 759
    .line 760
    .line 761
    goto/16 :goto_f

    .line 762
    .line 763
    :pswitch_19
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v2}, Lm0/d;->a()V

    .line 767
    .line 768
    .line 769
    goto/16 :goto_f

    .line 770
    .line 771
    :pswitch_1a
    invoke-virtual {v2}, Lm0/d;->i()V

    .line 772
    .line 773
    .line 774
    invoke-virtual {v2}, Lm0/d;->a()V

    .line 775
    .line 776
    .line 777
    goto/16 :goto_f

    .line 778
    .line 779
    :pswitch_1b
    invoke-virtual {v2}, Lm0/d;->l()V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v2}, Lm0/d;->a()V

    .line 783
    .line 784
    .line 785
    goto/16 :goto_f

    .line 786
    .line 787
    :pswitch_1c
    invoke-virtual {v2}, Lm0/d;->g()V

    .line 788
    .line 789
    .line 790
    invoke-virtual {v2}, Lm0/d;->a()V

    .line 791
    .line 792
    .line 793
    goto/16 :goto_f

    .line 794
    .line 795
    :pswitch_1d
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 796
    .line 797
    iput v1, v7, Lm0/j;->a:F

    .line 798
    .line 799
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 800
    .line 801
    .line 802
    move-result v1

    .line 803
    if-lez v1, :cond_20

    .line 804
    .line 805
    iget-wide v4, v2, Lm0/d;->h:J

    .line 806
    .line 807
    sget v1, Lz1/W;->c:I

    .line 808
    .line 809
    and-long v4, v4, v16

    .line 810
    .line 811
    long-to-int v1, v4

    .line 812
    const/4 v4, -0x1

    .line 813
    if-gtz v1, :cond_19

    .line 814
    .line 815
    goto :goto_c

    .line 816
    :cond_19
    invoke-static {}, LFi/i;->i()Landroidx/emoji2/text/c;

    .line 817
    .line 818
    .line 819
    move-result-object v5

    .line 820
    if-nez v5, :cond_1b

    .line 821
    .line 822
    if-gtz v1, :cond_1a

    .line 823
    .line 824
    goto :goto_c

    .line 825
    :cond_1a
    invoke-static {v6, v1, v4}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    .line 826
    .line 827
    .line 828
    move-result v4

    .line 829
    goto :goto_c

    .line 830
    :cond_1b
    const/16 v19, 0x1

    .line 831
    .line 832
    add-int/lit8 v7, v1, -0x1

    .line 833
    .line 834
    invoke-virtual {v5, v7, v6}, Landroidx/emoji2/text/c;->b(ILjava/lang/CharSequence;)I

    .line 835
    .line 836
    .line 837
    move-result v5

    .line 838
    if-gez v5, :cond_1d

    .line 839
    .line 840
    if-gtz v1, :cond_1c

    .line 841
    .line 842
    goto :goto_c

    .line 843
    :cond_1c
    invoke-static {v6, v1, v4}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    .line 844
    .line 845
    .line 846
    move-result v4

    .line 847
    goto :goto_c

    .line 848
    :cond_1d
    move v4, v5

    .line 849
    :goto_c
    invoke-static {v4, v1, v3}, Lm0/K;->a(IILl0/m1;)J

    .line 850
    .line 851
    .line 852
    move-result-wide v4

    .line 853
    shr-long v6, v4, v18

    .line 854
    .line 855
    long-to-int v6, v6

    .line 856
    invoke-static {v4, v5}, Lm0/b;->a(J)Ll0/p1;

    .line 857
    .line 858
    .line 859
    move-result-object v4

    .line 860
    if-ne v6, v1, :cond_1e

    .line 861
    .line 862
    iget-wide v7, v2, Lm0/d;->h:J

    .line 863
    .line 864
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 865
    .line 866
    .line 867
    move-result v1

    .line 868
    if-nez v1, :cond_1f

    .line 869
    .line 870
    :cond_1e
    invoke-static {v6, v6}, LNj/u0;->d(II)J

    .line 871
    .line 872
    .line 873
    move-result-wide v5

    .line 874
    iput-wide v5, v2, Lm0/d;->h:J

    .line 875
    .line 876
    :cond_1f
    if-eqz v4, :cond_20

    .line 877
    .line 878
    iput-object v4, v2, Lm0/d;->i:Ll0/p1;

    .line 879
    .line 880
    :cond_20
    invoke-virtual {v2}, Lm0/d;->a()V

    .line 881
    .line 882
    .line 883
    goto/16 :goto_f

    .line 884
    .line 885
    :pswitch_1e
    invoke-virtual {v2}, Lm0/d;->m()V

    .line 886
    .line 887
    .line 888
    goto/16 :goto_f

    .line 889
    .line 890
    :pswitch_1f
    invoke-virtual {v2}, Lm0/d;->n()V

    .line 891
    .line 892
    .line 893
    goto/16 :goto_f

    .line 894
    .line 895
    :pswitch_20
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 896
    .line 897
    .line 898
    move-result v1

    .line 899
    if-eqz v1, :cond_21

    .line 900
    .line 901
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 902
    .line 903
    .line 904
    goto/16 :goto_f

    .line 905
    .line 906
    :cond_21
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 907
    .line 908
    .line 909
    goto/16 :goto_f

    .line 910
    .line 911
    :pswitch_21
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 912
    .line 913
    .line 914
    move-result v1

    .line 915
    if-eqz v1, :cond_22

    .line 916
    .line 917
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 918
    .line 919
    .line 920
    goto/16 :goto_f

    .line 921
    .line 922
    :cond_22
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 923
    .line 924
    .line 925
    goto/16 :goto_f

    .line 926
    .line 927
    :pswitch_22
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 928
    .line 929
    .line 930
    goto/16 :goto_f

    .line 931
    .line 932
    :pswitch_23
    invoke-virtual {v2}, Lm0/d;->p()V

    .line 933
    .line 934
    .line 935
    goto/16 :goto_f

    .line 936
    .line 937
    :pswitch_24
    invoke-virtual {v2}, Lm0/d;->f()V

    .line 938
    .line 939
    .line 940
    goto/16 :goto_f

    .line 941
    .line 942
    :pswitch_25
    invoke-virtual {v2}, Lm0/d;->r()V

    .line 943
    .line 944
    .line 945
    goto/16 :goto_f

    .line 946
    .line 947
    :pswitch_26
    invoke-virtual {v2}, Lm0/d;->e()V

    .line 948
    .line 949
    .line 950
    goto/16 :goto_f

    .line 951
    .line 952
    :pswitch_27
    invoke-virtual {v2}, Lm0/d;->q()V

    .line 953
    .line 954
    .line 955
    goto/16 :goto_f

    .line 956
    .line 957
    :pswitch_28
    invoke-virtual {v2}, Lm0/d;->h()V

    .line 958
    .line 959
    .line 960
    goto/16 :goto_f

    .line 961
    .line 962
    :pswitch_29
    invoke-virtual {v2}, Lm0/d;->k()V

    .line 963
    .line 964
    .line 965
    goto/16 :goto_f

    .line 966
    .line 967
    :pswitch_2a
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 968
    .line 969
    .line 970
    move-result v1

    .line 971
    if-eqz v1, :cond_23

    .line 972
    .line 973
    invoke-virtual {v2}, Lm0/d;->i()V

    .line 974
    .line 975
    .line 976
    goto/16 :goto_f

    .line 977
    .line 978
    :cond_23
    invoke-virtual {v2}, Lm0/d;->l()V

    .line 979
    .line 980
    .line 981
    goto/16 :goto_f

    .line 982
    .line 983
    :pswitch_2b
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 984
    .line 985
    .line 986
    move-result v1

    .line 987
    if-eqz v1, :cond_24

    .line 988
    .line 989
    invoke-virtual {v2}, Lm0/d;->l()V

    .line 990
    .line 991
    .line 992
    goto/16 :goto_f

    .line 993
    .line 994
    :cond_24
    invoke-virtual {v2}, Lm0/d;->i()V

    .line 995
    .line 996
    .line 997
    goto/16 :goto_f

    .line 998
    .line 999
    :pswitch_2c
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 1000
    .line 1001
    iput v1, v7, Lm0/j;->a:F

    .line 1002
    .line 1003
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1004
    .line 1005
    .line 1006
    move-result v1

    .line 1007
    if-lez v1, :cond_2b

    .line 1008
    .line 1009
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1010
    .line 1011
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v1

    .line 1015
    if-eqz v1, :cond_26

    .line 1016
    .line 1017
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 1018
    .line 1019
    .line 1020
    move-result v1

    .line 1021
    if-eqz v1, :cond_25

    .line 1022
    .line 1023
    invoke-virtual {v2}, Lm0/d;->g()V

    .line 1024
    .line 1025
    .line 1026
    goto :goto_d

    .line 1027
    :cond_25
    invoke-virtual {v2}, Lm0/d;->j()V

    .line 1028
    .line 1029
    .line 1030
    :goto_d
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1031
    .line 1032
    goto :goto_f

    .line 1033
    :cond_26
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 1034
    .line 1035
    .line 1036
    move-result v1

    .line 1037
    if-eqz v1, :cond_27

    .line 1038
    .line 1039
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1040
    .line 1041
    invoke-static {v4, v5}, Lz1/W;->f(J)I

    .line 1042
    .line 1043
    .line 1044
    move-result v1

    .line 1045
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 1046
    .line 1047
    .line 1048
    move-result-wide v4

    .line 1049
    iput-wide v4, v2, Lm0/d;->h:J

    .line 1050
    .line 1051
    goto :goto_f

    .line 1052
    :cond_27
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1053
    .line 1054
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 1055
    .line 1056
    .line 1057
    move-result v1

    .line 1058
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 1059
    .line 1060
    .line 1061
    move-result-wide v4

    .line 1062
    iput-wide v4, v2, Lm0/d;->h:J

    .line 1063
    .line 1064
    goto :goto_f

    .line 1065
    :pswitch_2d
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 1066
    .line 1067
    iput v1, v7, Lm0/j;->a:F

    .line 1068
    .line 1069
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1070
    .line 1071
    .line 1072
    move-result v1

    .line 1073
    if-lez v1, :cond_2b

    .line 1074
    .line 1075
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1076
    .line 1077
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v1

    .line 1081
    if-eqz v1, :cond_29

    .line 1082
    .line 1083
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 1084
    .line 1085
    .line 1086
    move-result v1

    .line 1087
    if-eqz v1, :cond_28

    .line 1088
    .line 1089
    invoke-virtual {v2}, Lm0/d;->j()V

    .line 1090
    .line 1091
    .line 1092
    goto :goto_e

    .line 1093
    :cond_28
    invoke-virtual {v2}, Lm0/d;->g()V

    .line 1094
    .line 1095
    .line 1096
    :goto_e
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1097
    .line 1098
    goto :goto_f

    .line 1099
    :cond_29
    invoke-virtual {v2}, Lm0/d;->b()Z

    .line 1100
    .line 1101
    .line 1102
    move-result v1

    .line 1103
    if-eqz v1, :cond_2a

    .line 1104
    .line 1105
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1106
    .line 1107
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 1108
    .line 1109
    .line 1110
    move-result v1

    .line 1111
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 1112
    .line 1113
    .line 1114
    move-result-wide v4

    .line 1115
    iput-wide v4, v2, Lm0/d;->h:J

    .line 1116
    .line 1117
    goto :goto_f

    .line 1118
    :cond_2a
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1119
    .line 1120
    invoke-static {v4, v5}, Lz1/W;->f(J)I

    .line 1121
    .line 1122
    .line 1123
    move-result v1

    .line 1124
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 1125
    .line 1126
    .line 1127
    move-result-wide v4

    .line 1128
    iput-wide v4, v2, Lm0/d;->h:J

    .line 1129
    .line 1130
    goto :goto_f

    .line 1131
    :pswitch_2e
    move-object/from16 v1, p5

    .line 1132
    .line 1133
    invoke-virtual {v1, v15}, LK/b0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1137
    .line 1138
    :cond_2b
    :goto_f
    const/4 v6, 0x1

    .line 1139
    :goto_10
    sget-object v1, Lb0/N0;->UP:Lb0/N0;

    .line 1140
    .line 1141
    iget-object v4, v2, Lm0/d;->f:Lk0/b;

    .line 1142
    .line 1143
    if-eq v15, v1, :cond_2d

    .line 1144
    .line 1145
    sget-object v1, Lb0/N0;->DOWN:Lb0/N0;

    .line 1146
    .line 1147
    if-eq v15, v1, :cond_2d

    .line 1148
    .line 1149
    sget-object v1, Lb0/N0;->LEFT_CHAR:Lb0/N0;

    .line 1150
    .line 1151
    if-eq v15, v1, :cond_2d

    .line 1152
    .line 1153
    sget-object v1, Lb0/N0;->RIGHT_CHAR:Lb0/N0;

    .line 1154
    .line 1155
    if-ne v15, v1, :cond_2c

    .line 1156
    .line 1157
    goto :goto_11

    .line 1158
    :cond_2c
    move v8, v6

    .line 1159
    goto :goto_12

    .line 1160
    :cond_2d
    :goto_11
    iget-wide v5, v4, Lk0/b;->d:J

    .line 1161
    .line 1162
    iget-wide v7, v2, Lm0/d;->h:J

    .line 1163
    .line 1164
    invoke-static {v5, v6, v7, v8}, Lz1/W;->c(JJ)Z

    .line 1165
    .line 1166
    .line 1167
    move-result v1

    .line 1168
    const/16 v19, 0x1

    .line 1169
    .line 1170
    xor-int/lit8 v1, v1, 0x1

    .line 1171
    .line 1172
    move v8, v1

    .line 1173
    :goto_12
    iget-wide v5, v2, Lm0/d;->h:J

    .line 1174
    .line 1175
    iget-wide v11, v4, Lk0/b;->d:J

    .line 1176
    .line 1177
    invoke-static {v5, v6, v11, v12}, Lz1/W;->c(JJ)Z

    .line 1178
    .line 1179
    .line 1180
    move-result v1

    .line 1181
    if-nez v1, :cond_2e

    .line 1182
    .line 1183
    iget-wide v4, v2, Lm0/d;->h:J

    .line 1184
    .line 1185
    invoke-virtual {v3, v4, v5}, Ll0/m1;->j(J)V

    .line 1186
    .line 1187
    .line 1188
    :cond_2e
    iget-object v1, v2, Lm0/d;->i:Ll0/p1;

    .line 1189
    .line 1190
    if-eqz v1, :cond_30

    .line 1191
    .line 1192
    invoke-virtual {v14}, Lk0/e;->b()Lk0/b;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v4

    .line 1196
    iget-wide v4, v4, Lk0/b;->d:J

    .line 1197
    .line 1198
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 1199
    .line 1200
    .line 1201
    move-result v4

    .line 1202
    iget-object v3, v3, Ll0/m1;->e:Lz0/C0;

    .line 1203
    .line 1204
    if-eqz v4, :cond_2f

    .line 1205
    .line 1206
    new-instance v2, Ll0/G0;

    .line 1207
    .line 1208
    invoke-direct {v2, v1, v1}, Ll0/G0;-><init>(Ll0/p1;Ll0/p1;)V

    .line 1209
    .line 1210
    .line 1211
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 1212
    .line 1213
    .line 1214
    goto :goto_14

    .line 1215
    :cond_2f
    iget-object v2, v2, Lm0/d;->g:Ll0/G0;

    .line 1216
    .line 1217
    iget-object v2, v2, Ll0/G0;->a:Ll0/p1;

    .line 1218
    .line 1219
    new-instance v4, Ll0/G0;

    .line 1220
    .line 1221
    invoke-direct {v4, v2, v1}, Ll0/G0;-><init>(Ll0/p1;Ll0/p1;)V

    .line 1222
    .line 1223
    .line 1224
    invoke-virtual {v3, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 1225
    .line 1226
    .line 1227
    goto :goto_14

    .line 1228
    :goto_13
    move v8, v6

    .line 1229
    :cond_30
    :goto_14
    if-eqz v8, :cond_32

    .line 1230
    .line 1231
    iget-object v1, v0, Ll0/h1;->d:LF/F;

    .line 1232
    .line 1233
    if-nez v1, :cond_31

    .line 1234
    .line 1235
    new-instance v1, LF/F;

    .line 1236
    .line 1237
    const/4 v2, 0x3

    .line 1238
    invoke-direct {v1, v2}, LF/F;-><init>(I)V

    .line 1239
    .line 1240
    .line 1241
    iput-object v1, v0, Ll0/h1;->d:LF/F;

    .line 1242
    .line 1243
    :cond_31
    invoke-virtual {v1, v9, v10}, LF/F;->d(J)V

    .line 1244
    .line 1245
    .line 1246
    :cond_32
    return v8

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2e
        :pswitch_2e
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
