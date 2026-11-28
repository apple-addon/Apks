.class public final synthetic LI/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LI/J0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    move-object/from16 v3, p0

    .line 6
    .line 7
    iget v3, v3, LI/J0;->a:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const-string v3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 13
    .line 14
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Ljava/util/List;

    .line 18
    .line 19
    new-instance v3, Lz1/L;

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget v4, LV0/y;->j:I

    .line 26
    .line 27
    sget-object v4, Lz1/H;->a:LL0/u;

    .line 28
    .line 29
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_0

    .line 44
    .line 45
    sget-wide v6, LV0/y;->i:J

    .line 46
    .line 47
    new-instance v1, LV0/y;

    .line 48
    .line 49
    invoke-direct {v1, v6, v7}, LV0/y;-><init>(J)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    check-cast v1, Ljava/lang/Integer;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v1}, LF3/m;->c(I)J

    .line 60
    .line 61
    .line 62
    move-result-wide v6

    .line 63
    new-instance v1, LV0/y;

    .line 64
    .line 65
    invoke-direct {v1, v6, v7}, LV0/y;-><init>(J)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    move-object v1, v5

    .line 70
    :goto_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    sget-object v6, LO1/p;->b:[LO1/r;

    .line 78
    .line 79
    sget-object v6, Lz1/H;->x:Lz1/I;

    .line 80
    .line 81
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    iget-object v6, v6, Lz1/I;->b:Loi/l;

    .line 85
    .line 86
    if-eqz v2, :cond_2

    .line 87
    .line 88
    invoke-interface {v6, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, LO1/p;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    move-object v2, v5

    .line 96
    :goto_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    const/4 v7, 0x2

    .line 100
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    sget-object v8, LD1/p;->b:LD1/p;

    .line 105
    .line 106
    sget-object v8, Lz1/H;->n:LL0/u;

    .line 107
    .line 108
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-eqz v9, :cond_4

    .line 113
    .line 114
    :cond_3
    move-object v8, v5

    .line 115
    goto :goto_2

    .line 116
    :cond_4
    if-eqz v7, :cond_3

    .line 117
    .line 118
    iget-object v8, v8, LL0/u;->b:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v8, Loi/l;

    .line 121
    .line 122
    invoke-interface {v8, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    check-cast v7, LD1/p;

    .line 127
    .line 128
    move-object v8, v7

    .line 129
    :goto_2
    const/4 v7, 0x3

    .line 130
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    sget-object v9, Lz1/H;->v:LL0/u;

    .line 135
    .line 136
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v10

    .line 140
    if-eqz v10, :cond_6

    .line 141
    .line 142
    :cond_5
    move-object v9, v5

    .line 143
    goto :goto_3

    .line 144
    :cond_6
    if-eqz v7, :cond_5

    .line 145
    .line 146
    iget-object v9, v9, LL0/u;->b:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v9, Loi/l;

    .line 149
    .line 150
    invoke-interface {v9, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    check-cast v7, LD1/n;

    .line 155
    .line 156
    move-object v9, v7

    .line 157
    :goto_3
    const/4 v7, 0x4

    .line 158
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    sget-object v10, Lz1/H;->w:LL0/u;

    .line 163
    .line 164
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-eqz v11, :cond_8

    .line 169
    .line 170
    :cond_7
    move-object v10, v5

    .line 171
    goto :goto_4

    .line 172
    :cond_8
    if-eqz v7, :cond_7

    .line 173
    .line 174
    iget-object v10, v10, LL0/u;->b:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v10, Loi/l;

    .line 177
    .line 178
    invoke-interface {v10, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    check-cast v7, LD1/o;

    .line 183
    .line 184
    move-object v10, v7

    .line 185
    :goto_4
    const/4 v7, 0x6

    .line 186
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    if-eqz v7, :cond_9

    .line 191
    .line 192
    check-cast v7, Ljava/lang/String;

    .line 193
    .line 194
    move-object v12, v7

    .line 195
    goto :goto_5

    .line 196
    :cond_9
    move-object v12, v5

    .line 197
    :goto_5
    const/4 v7, 0x7

    .line 198
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    if-eqz v7, :cond_a

    .line 206
    .line 207
    invoke-interface {v6, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    check-cast v6, LO1/p;

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_a
    move-object v6, v5

    .line 215
    :goto_6
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    const/16 v7, 0x8

    .line 219
    .line 220
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    sget-object v11, Lz1/H;->o:LL0/u;

    .line 225
    .line 226
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v13

    .line 230
    if-eqz v13, :cond_c

    .line 231
    .line 232
    :cond_b
    move-object v15, v5

    .line 233
    goto :goto_7

    .line 234
    :cond_c
    if-eqz v7, :cond_b

    .line 235
    .line 236
    iget-object v11, v11, LL0/u;->b:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v11, Loi/l;

    .line 239
    .line 240
    invoke-interface {v11, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    check-cast v7, LK1/a;

    .line 245
    .line 246
    move-object v15, v7

    .line 247
    :goto_7
    const/16 v7, 0x9

    .line 248
    .line 249
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    sget-object v11, Lz1/H;->l:LL0/u;

    .line 254
    .line 255
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v13

    .line 259
    if-eqz v13, :cond_e

    .line 260
    .line 261
    :cond_d
    move-object/from16 v16, v5

    .line 262
    .line 263
    goto :goto_8

    .line 264
    :cond_e
    if-eqz v7, :cond_d

    .line 265
    .line 266
    iget-object v11, v11, LL0/u;->b:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast v11, Loi/l;

    .line 269
    .line 270
    invoke-interface {v11, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v7

    .line 274
    check-cast v7, LK1/l;

    .line 275
    .line 276
    move-object/from16 v16, v7

    .line 277
    .line 278
    :goto_8
    const/16 v7, 0xa

    .line 279
    .line 280
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    sget-object v11, LG1/c;->c:LG1/c;

    .line 285
    .line 286
    sget-object v11, Lz1/H;->A:LL0/u;

    .line 287
    .line 288
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v13

    .line 292
    if-eqz v13, :cond_10

    .line 293
    .line 294
    :cond_f
    move-object/from16 v17, v5

    .line 295
    .line 296
    goto :goto_9

    .line 297
    :cond_10
    if-eqz v7, :cond_f

    .line 298
    .line 299
    iget-object v11, v11, LL0/u;->b:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v11, Loi/l;

    .line 302
    .line 303
    invoke-interface {v11, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    check-cast v7, LG1/c;

    .line 308
    .line 309
    move-object/from16 v17, v7

    .line 310
    .line 311
    :goto_9
    const/16 v7, 0xb

    .line 312
    .line 313
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    if-eqz v7, :cond_12

    .line 321
    .line 322
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 323
    .line 324
    invoke-static {v7, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v11

    .line 328
    if-eqz v11, :cond_11

    .line 329
    .line 330
    sget-wide v13, LV0/y;->i:J

    .line 331
    .line 332
    new-instance v7, LV0/y;

    .line 333
    .line 334
    invoke-direct {v7, v13, v14}, LV0/y;-><init>(J)V

    .line 335
    .line 336
    .line 337
    goto :goto_a

    .line 338
    :cond_11
    check-cast v7, Ljava/lang/Integer;

    .line 339
    .line 340
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    invoke-static {v7}, LF3/m;->c(I)J

    .line 345
    .line 346
    .line 347
    move-result-wide v13

    .line 348
    new-instance v7, LV0/y;

    .line 349
    .line 350
    invoke-direct {v7, v13, v14}, LV0/y;-><init>(J)V

    .line 351
    .line 352
    .line 353
    goto :goto_a

    .line 354
    :cond_12
    move-object v7, v5

    .line 355
    :goto_a
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    const/16 v11, 0xc

    .line 359
    .line 360
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v11

    .line 364
    sget-object v13, Lz1/H;->k:LL0/u;

    .line 365
    .line 366
    invoke-static {v11, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v14

    .line 370
    if-eqz v14, :cond_14

    .line 371
    .line 372
    :cond_13
    move-object/from16 v20, v5

    .line 373
    .line 374
    goto :goto_b

    .line 375
    :cond_14
    if-eqz v11, :cond_13

    .line 376
    .line 377
    iget-object v13, v13, LL0/u;->b:Ljava/lang/Object;

    .line 378
    .line 379
    check-cast v13, Loi/l;

    .line 380
    .line 381
    invoke-interface {v13, v11}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v11

    .line 385
    check-cast v11, LK1/i;

    .line 386
    .line 387
    move-object/from16 v20, v11

    .line 388
    .line 389
    :goto_b
    const/16 v11, 0xd

    .line 390
    .line 391
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    sget-object v11, LV0/e0;->d:LV0/e0;

    .line 396
    .line 397
    sget-object v11, Lz1/H;->q:LL0/u;

    .line 398
    .line 399
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    if-eqz v4, :cond_16

    .line 404
    .line 405
    :cond_15
    :goto_c
    move-object/from16 v21, v5

    .line 406
    .line 407
    goto :goto_d

    .line 408
    :cond_16
    if-eqz v0, :cond_15

    .line 409
    .line 410
    iget-object v4, v11, LL0/u;->b:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v4, Loi/l;

    .line 413
    .line 414
    invoke-interface {v4, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    move-object v5, v0

    .line 419
    check-cast v5, LV0/e0;

    .line 420
    .line 421
    goto :goto_c

    .line 422
    :goto_d
    iget-wide v13, v6, LO1/p;->a:J

    .line 423
    .line 424
    iget-wide v4, v7, LV0/y;->a:J

    .line 425
    .line 426
    iget-wide v0, v1, LV0/y;->a:J

    .line 427
    .line 428
    iget-wide v6, v2, LO1/p;->a:J

    .line 429
    .line 430
    const/4 v11, 0x0

    .line 431
    const v22, 0xc020

    .line 432
    .line 433
    .line 434
    move-wide/from16 v18, v4

    .line 435
    .line 436
    move-wide v4, v0

    .line 437
    invoke-direct/range {v3 .. v22}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 438
    .line 439
    .line 440
    return-object v3

    .line 441
    :pswitch_0
    check-cast v0, Lz1/c$a;

    .line 442
    .line 443
    instance-of v0, v0, Lz1/y;

    .line 444
    .line 445
    xor-int/2addr v0, v2

    .line 446
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    return-object v0

    .line 451
    :pswitch_1
    check-cast v0, Lw1/L;

    .line 452
    .line 453
    invoke-static {v0}, Lw1/H;->r(Lw1/L;)V

    .line 454
    .line 455
    .line 456
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 457
    .line 458
    return-object v0

    .line 459
    :pswitch_2
    check-cast v0, Lo5/a;

    .line 460
    .line 461
    const-string v1, "_connection"

    .line 462
    .line 463
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    const-string v1, "DELETE FROM cached_entity"

    .line 467
    .line 468
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    :try_start_0
    invoke-interface {v1}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 473
    .line 474
    .line 475
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 476
    .line 477
    .line 478
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 479
    .line 480
    return-object v0

    .line 481
    :catchall_0
    move-exception v0

    .line 482
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 483
    .line 484
    .line 485
    throw v0

    .line 486
    :pswitch_3
    check-cast v0, Lgk/z;

    .line 487
    .line 488
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->b(Lgk/z;)Lkotlin/Unit;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    return-object v0

    .line 493
    :pswitch_4
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 494
    .line 495
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    return-object v0

    .line 500
    :pswitch_5
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 501
    .line 502
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->a(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)[B

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    return-object v0

    .line 507
    :pswitch_6
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 508
    .line 509
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask;->a(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    return-object v0

    .line 514
    :pswitch_7
    check-cast v0, Ljava/lang/Float;

    .line 515
    .line 516
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 517
    .line 518
    .line 519
    move-result v0

    .line 520
    const v1, 0x3d25aee6    # 0.04045f

    .line 521
    .line 522
    .line 523
    cmpl-float v1, v0, v1

    .line 524
    .line 525
    if-lez v1, :cond_17

    .line 526
    .line 527
    const v1, 0x3d6147ae    # 0.055f

    .line 528
    .line 529
    .line 530
    add-float/2addr v0, v1

    .line 531
    float-to-double v0, v0

    .line 532
    const v2, 0x4019999a    # 2.4f

    .line 533
    .line 534
    .line 535
    float-to-double v2, v2

    .line 536
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 537
    .line 538
    .line 539
    move-result-wide v0

    .line 540
    double-to-float v0, v0

    .line 541
    const v1, 0x3f870a3d    # 1.055f

    .line 542
    .line 543
    .line 544
    float-to-double v4, v1

    .line 545
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 546
    .line 547
    .line 548
    move-result-wide v1

    .line 549
    double-to-float v1, v1

    .line 550
    :goto_e
    div-float/2addr v0, v1

    .line 551
    goto :goto_f

    .line 552
    :cond_17
    const v1, 0x414eb852    # 12.92f

    .line 553
    .line 554
    .line 555
    goto :goto_e

    .line 556
    :goto_f
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    return-object v0

    .line 561
    :pswitch_8
    check-cast v0, Landroid/content/Context;

    .line 562
    .line 563
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 564
    .line 565
    .line 566
    move-result-object v3

    .line 567
    new-instance v4, Landroid/content/Intent;

    .line 568
    .line 569
    invoke-direct {v4}, Landroid/content/Intent;-><init>()V

    .line 570
    .line 571
    .line 572
    const-string v5, "android.intent.action.PROCESS_TEXT"

    .line 573
    .line 574
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 575
    .line 576
    .line 577
    move-result-object v4

    .line 578
    const-string v5, "text/plain"

    .line 579
    .line 580
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 581
    .line 582
    .line 583
    move-result-object v4

    .line 584
    invoke-virtual {v3, v4, v1}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 585
    .line 586
    .line 587
    move-result-object v3

    .line 588
    new-instance v4, Ljava/util/ArrayList;

    .line 589
    .line 590
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 591
    .line 592
    .line 593
    move-result v5

    .line 594
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 595
    .line 596
    .line 597
    move-object v5, v3

    .line 598
    check-cast v5, Ljava/util/Collection;

    .line 599
    .line 600
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 601
    .line 602
    .line 603
    move-result v5

    .line 604
    :goto_10
    if-ge v1, v5, :cond_1a

    .line 605
    .line 606
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v6

    .line 610
    move-object v7, v6

    .line 611
    check-cast v7, Landroid/content/pm/ResolveInfo;

    .line 612
    .line 613
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v8

    .line 617
    iget-object v9, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 618
    .line 619
    iget-object v9, v9, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 620
    .line 621
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    move-result v8

    .line 625
    if-nez v8, :cond_18

    .line 626
    .line 627
    iget-object v7, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 628
    .line 629
    iget-boolean v8, v7, Landroid/content/pm/ActivityInfo;->exported:Z

    .line 630
    .line 631
    if-eqz v8, :cond_19

    .line 632
    .line 633
    iget-object v7, v7, Landroid/content/pm/ActivityInfo;->permission:Ljava/lang/String;

    .line 634
    .line 635
    if-eqz v7, :cond_18

    .line 636
    .line 637
    invoke-virtual {v0, v7}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 638
    .line 639
    .line 640
    move-result v7

    .line 641
    if-nez v7, :cond_19

    .line 642
    .line 643
    :cond_18
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 644
    .line 645
    .line 646
    :cond_19
    add-int/2addr v1, v2

    .line 647
    goto :goto_10

    .line 648
    :cond_1a
    return-object v4

    .line 649
    :pswitch_9
    check-cast v0, Lkotlin/Pair;

    .line 650
    .line 651
    invoke-static {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->d(Lkotlin/Pair;)Ljava/lang/Comparable;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    return-object v0

    .line 656
    :pswitch_a
    check-cast v0, Ljava/lang/Boolean;

    .line 657
    .line 658
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 659
    .line 660
    .line 661
    move-result v0

    .line 662
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->z(Z)Lkotlin/Unit;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    return-object v0

    .line 667
    :pswitch_b
    check-cast v0, Loi/a;

    .line 668
    .line 669
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 673
    .line 674
    return-object v0

    .line 675
    :pswitch_data_0
    .packed-switch 0x0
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
