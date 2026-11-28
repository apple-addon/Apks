.class public final synthetic LRe/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public synthetic b:Ljava/lang/String;

.field public synthetic c:Ljava/lang/Object;

.field public synthetic d:Landroid/os/Parcelable;

.field public synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LRe/Y0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LK2/K;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/Y0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/Y0;->b:Ljava/lang/String;

    iput-object p3, p0, LRe/Y0;->c:Ljava/lang/Object;

    iput-object p4, p0, LRe/Y0;->d:Landroid/os/Parcelable;

    iput-object p1, p0, LRe/Y0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LRe/Y0;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LRe/Y0;->e:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, LK2/K;

    .line 11
    .line 12
    iget-object v2, v1, LK2/K;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, LRe/c4;

    .line 15
    .line 16
    invoke-virtual {v2}, LRe/c4;->h0()LRe/o4;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v1, v1, LK2/K;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, LRe/c4;

    .line 23
    .line 24
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v7

    .line 35
    iget-object v2, v0, LRe/Y0;->c:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v4, v2

    .line 38
    check-cast v4, Ljava/lang/String;

    .line 39
    .line 40
    iget-object v2, v0, LRe/Y0;->d:Landroid/os/Parcelable;

    .line 41
    .line 42
    move-object v5, v2

    .line 43
    check-cast v5, Landroid/os/Bundle;

    .line 44
    .line 45
    const-string v6, "auto"

    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    invoke-virtual/range {v3 .. v9}, LRe/o4;->r(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)LRe/G;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, v0, LRe/Y0;->b:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v2, v0}, LRe/c4;->r(LRe/G;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_0
    iget-object v1, v0, LRe/Y0;->e:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v1, LRe/a0;

    .line 64
    .line 65
    iget-object v2, v0, LRe/Y0;->c:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, LRe/V0;

    .line 68
    .line 69
    iget-object v3, v2, LRe/V0;->f:LRe/c4;

    .line 70
    .line 71
    invoke-virtual {v3}, LRe/c4;->i0()V

    .line 72
    .line 73
    .line 74
    iget-object v2, v2, LRe/V0;->f:LRe/c4;

    .line 75
    .line 76
    invoke-virtual {v2}, LRe/c4;->Y()LRe/j;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    sget-object v4, LRe/I;->O0:LRe/S;

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    invoke-virtual {v3, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    iget-object v4, v0, LRe/Y0;->b:Ljava/lang/String;

    .line 88
    .line 89
    if-nez v3, :cond_0

    .line 90
    .line 91
    new-instance v0, LRe/W3;

    .line 92
    .line 93
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 94
    .line 95
    invoke-direct {v0, v3}, LRe/W3;-><init>(Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :cond_0
    invoke-static {v2}, LF9/k;->f(LRe/c4;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, v2, LRe/c4;->c:LRe/o;

    .line 104
    .line 105
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 106
    .line 107
    .line 108
    sget-object v6, LRe/I;->B:LRe/S;

    .line 109
    .line 110
    invoke-virtual {v6, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    check-cast v6, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    iget-object v0, v0, LRe/Y0;->d:Landroid/os/Parcelable;

    .line 121
    .line 122
    check-cast v0, LRe/U3;

    .line 123
    .line 124
    invoke-virtual {v3, v4, v0, v6}, LRe/o;->A(Ljava/lang/String;LRe/U3;I)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    new-instance v3, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_7

    .line 142
    .line 143
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, LRe/h4;

    .line 148
    .line 149
    iget-object v7, v6, LRe/h4;->c:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v2, v4, v7}, LRe/c4;->S(Ljava/lang/String;Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    iget-wide v8, v6, LRe/h4;->a:J

    .line 156
    .line 157
    if-nez v7, :cond_1

    .line 158
    .line 159
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    iget-object v6, v6, LRe/h4;->c:Ljava/lang/String;

    .line 168
    .line 169
    iget-object v7, v7, LRe/m0;->H:LRe/o0;

    .line 170
    .line 171
    const-string v9, "[sgtm] batch skipped due to destination in backoff. appId, rowId, url"

    .line 172
    .line 173
    invoke-virtual {v7, v9, v4, v8, v6}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_1
    iget v7, v6, LRe/h4;->h:I

    .line 178
    .line 179
    if-gtz v7, :cond_2

    .line 180
    .line 181
    move-object/from16 p0, v6

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_2
    sget-object v10, LRe/I;->z:LRe/S;

    .line 185
    .line 186
    invoke-virtual {v10, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    check-cast v10, Ljava/lang/Integer;

    .line 191
    .line 192
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    iget-wide v11, v6, LRe/h4;->g:J

    .line 197
    .line 198
    if-gt v7, v10, :cond_6

    .line 199
    .line 200
    sget-object v10, LRe/I;->x:LRe/S;

    .line 201
    .line 202
    invoke-virtual {v10, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    check-cast v10, Ljava/lang/Long;

    .line 207
    .line 208
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 209
    .line 210
    .line 211
    move-result-wide v13

    .line 212
    add-int/lit8 v7, v7, -0x1

    .line 213
    .line 214
    const-wide/16 v15, 0x1

    .line 215
    .line 216
    shl-long/2addr v15, v7

    .line 217
    mul-long/2addr v13, v15

    .line 218
    sget-object v7, LRe/I;->y:LRe/S;

    .line 219
    .line 220
    invoke-virtual {v7, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    check-cast v7, Ljava/lang/Long;

    .line 225
    .line 226
    move-object/from16 p0, v6

    .line 227
    .line 228
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 229
    .line 230
    .line 231
    move-result-wide v5

    .line 232
    invoke-static {v13, v14, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 233
    .line 234
    .line 235
    move-result-wide v5

    .line 236
    invoke-virtual {v2}, LRe/c4;->b()Lse/a;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    .line 243
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 244
    .line 245
    .line 246
    move-result-wide v13

    .line 247
    add-long/2addr v5, v11

    .line 248
    cmp-long v5, v13, v5

    .line 249
    .line 250
    if-ltz v5, :cond_6

    .line 251
    .line 252
    :goto_1
    new-instance v5, Landroid/os/Bundle;

    .line 253
    .line 254
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 255
    .line 256
    .line 257
    move-object/from16 v6, p0

    .line 258
    .line 259
    iget-object v7, v6, LRe/h4;->d:Ljava/util/HashMap;

    .line 260
    .line 261
    invoke-virtual {v7}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 262
    .line 263
    .line 264
    move-result-object v7

    .line 265
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 270
    .line 271
    .line 272
    move-result v8

    .line 273
    if-eqz v8, :cond_3

    .line 274
    .line 275
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    check-cast v8, Ljava/util/Map$Entry;

    .line 280
    .line 281
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    check-cast v9, Ljava/lang/String;

    .line 286
    .line 287
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    check-cast v8, Ljava/lang/String;

    .line 292
    .line 293
    invoke-virtual {v5, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_3
    new-instance v13, LRe/R3;

    .line 298
    .line 299
    iget-object v7, v6, LRe/h4;->b:Lcom/google/android/gms/internal/measurement/N1;

    .line 300
    .line 301
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 302
    .line 303
    .line 304
    move-result-object v16

    .line 305
    iget-object v7, v6, LRe/h4;->e:LRe/B2;

    .line 306
    .line 307
    invoke-virtual {v7}, LRe/B2;->a()I

    .line 308
    .line 309
    .line 310
    move-result v19

    .line 311
    iget-object v7, v6, LRe/h4;->c:Ljava/lang/String;

    .line 312
    .line 313
    iget-wide v8, v6, LRe/h4;->f:J

    .line 314
    .line 315
    iget-wide v14, v6, LRe/h4;->a:J

    .line 316
    .line 317
    const-string v22, ""

    .line 318
    .line 319
    move-object/from16 v18, v5

    .line 320
    .line 321
    move-object/from16 v17, v7

    .line 322
    .line 323
    move-wide/from16 v20, v8

    .line 324
    .line 325
    invoke-direct/range {v13 .. v22}, LRe/R3;-><init>(J[BLjava/lang/String;Landroid/os/Bundle;IJLjava/lang/String;)V

    .line 326
    .line 327
    .line 328
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/measurement/N1;->C()Lcom/google/android/gms/internal/measurement/N1$a;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    iget-object v6, v13, LRe/R3;->b:[B

    .line 333
    .line 334
    invoke-static {v5, v6}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    check-cast v5, Lcom/google/android/gms/internal/measurement/N1$a;

    .line 339
    .line 340
    const/4 v6, 0x0

    .line 341
    :goto_3
    iget-object v7, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 342
    .line 343
    check-cast v7, Lcom/google/android/gms/internal/measurement/N1;

    .line 344
    .line 345
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/N1;->t()I

    .line 346
    .line 347
    .line 348
    move-result v7

    .line 349
    if-ge v6, v7, :cond_4

    .line 350
    .line 351
    iget-object v7, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 352
    .line 353
    check-cast v7, Lcom/google/android/gms/internal/measurement/N1;

    .line 354
    .line 355
    invoke-virtual {v7, v6}, Lcom/google/android/gms/internal/measurement/N1;->v(I)Lcom/google/android/gms/internal/measurement/O1;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 364
    .line 365
    invoke-virtual {v2}, LRe/c4;->b()Lse/a;

    .line 366
    .line 367
    .line 368
    move-result-object v8

    .line 369
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 373
    .line 374
    .line 375
    move-result-wide v8

    .line 376
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 377
    .line 378
    .line 379
    iget-object v11, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 380
    .line 381
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 382
    .line 383
    invoke-static {v11, v8, v9}, Lcom/google/android/gms/internal/measurement/O1;->R1(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 387
    .line 388
    .line 389
    iget-object v8, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 390
    .line 391
    check-cast v8, Lcom/google/android/gms/internal/measurement/N1;

    .line 392
    .line 393
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 394
    .line 395
    .line 396
    move-result-object v7

    .line 397
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 398
    .line 399
    invoke-static {v8, v6, v7}, Lcom/google/android/gms/internal/measurement/N1;->w(Lcom/google/android/gms/internal/measurement/N1;ILcom/google/android/gms/internal/measurement/O1;)V

    .line 400
    .line 401
    .line 402
    add-int/lit8 v6, v6, 0x1

    .line 403
    .line 404
    goto :goto_3

    .line 405
    :cond_4
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    check-cast v6, Lcom/google/android/gms/internal/measurement/N1;

    .line 410
    .line 411
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    iput-object v6, v13, LRe/R3;->b:[B

    .line 416
    .line 417
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    const/4 v7, 0x2

    .line 422
    invoke-virtual {v6, v7}, LRe/m0;->q(I)Z

    .line 423
    .line 424
    .line 425
    move-result v6

    .line 426
    if-eqz v6, :cond_5

    .line 427
    .line 428
    iget-object v6, v2, LRe/c4;->g:LRe/j4;

    .line 429
    .line 430
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    check-cast v5, Lcom/google/android/gms/internal/measurement/N1;

    .line 438
    .line 439
    invoke-virtual {v6, v5}, LRe/j4;->z(Lcom/google/android/gms/internal/measurement/N1;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    iput-object v5, v13, LRe/R3;->g:Ljava/lang/String;
    :try_end_0
    .catch Lcom/google/android/gms/internal/measurement/B3; {:try_start_0 .. :try_end_0} :catch_0

    .line 444
    .line 445
    :cond_5
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    :goto_4
    const/4 v5, 0x0

    .line 449
    goto/16 :goto_0

    .line 450
    .line 451
    :catch_0
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    const-string v6, "Failed to parse queued batch. appId"

    .line 456
    .line 457
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    .line 458
    .line 459
    invoke-virtual {v5, v4, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    goto :goto_4

    .line 463
    :cond_6
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 464
    .line 465
    .line 466
    move-result-object v5

    .line 467
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 472
    .line 473
    .line 474
    move-result-object v7

    .line 475
    iget-object v5, v5, LRe/m0;->H:LRe/o0;

    .line 476
    .line 477
    const-string v8, "[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis"

    .line 478
    .line 479
    invoke-virtual {v5, v8, v4, v6, v7}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    goto :goto_4

    .line 483
    :cond_7
    new-instance v0, LRe/W3;

    .line 484
    .line 485
    invoke-direct {v0, v3}, LRe/W3;-><init>(Ljava/util/List;)V

    .line 486
    .line 487
    .line 488
    :goto_5
    :try_start_1
    invoke-interface {v1, v0}, LRe/a0;->r1(LRe/W3;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 496
    .line 497
    const-string v3, "[sgtm] Sending queued upload batches to client. appId, count"

    .line 498
    .line 499
    iget-object v0, v0, LRe/W3;->a:Ljava/util/List;

    .line 500
    .line 501
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 502
    .line 503
    .line 504
    move-result v0

    .line 505
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-virtual {v1, v3, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 510
    .line 511
    .line 512
    goto :goto_6

    .line 513
    :catch_1
    move-exception v0

    .line 514
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    const-string v2, "[sgtm] Failed to return upload batches for app"

    .line 519
    .line 520
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 521
    .line 522
    invoke-virtual {v1, v2, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    :goto_6
    return-void

    .line 526
    nop

    .line 527
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
