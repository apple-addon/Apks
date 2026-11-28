.class public final LRe/g2;
.super LRe/v;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;LRe/w1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/g2;->e:LRe/I1;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LRe/v;-><init>(LRe/w1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 15

    .line 1
    iget-object p0, p0, LRe/g2;->e:LRe/I1;

    .line 2
    .line 3
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    const-string v2, "v118003."

    .line 6
    .line 7
    iget-object v0, v1, LRe/R0;->k:LRe/O0;

    .line 8
    .line 9
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 13
    .line 14
    .line 15
    iget-object v4, v1, LRe/R0;->T:LRe/w2;

    .line 16
    .line 17
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, LRe/R0;->o()LRe/b0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LRe/b0;->p()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const-string v0, "google_analytics_adid_collection_enabled"

    .line 32
    .line 33
    iget-object v3, v1, LRe/R0;->g:LRe/j;

    .line 34
    .line 35
    invoke-virtual {v3, v0}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v3, 0x1

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move v0, v10

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    :goto_0
    move v0, v3

    .line 53
    :goto_1
    iget-object v6, v1, LRe/R0;->j:LRe/m0;

    .line 54
    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 58
    .line 59
    .line 60
    const-string v0, "ADID collection is disabled from Manifest. Skipping"

    .line 61
    .line 62
    iget-object v1, v6, LRe/m0;->H:LRe/o0;

    .line 63
    .line 64
    invoke-virtual {v1, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_11

    .line 68
    .line 69
    :cond_2
    iget-object v7, v1, LRe/R0;->h:LRe/x0;

    .line 70
    .line 71
    invoke-static {v7}, LRe/R0;->g(LRe/u1;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7}, LRe/u1;->g()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7}, LRe/x0;->s()LRe/y1;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v8, LRe/y1$a;->zza:LRe/y1$a;

    .line 82
    .line 83
    invoke-virtual {v0, v8}, LRe/y1;->i(LRe/y1$a;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    const-string v8, ""

    .line 88
    .line 89
    if-nez v0, :cond_3

    .line 90
    .line 91
    new-instance v0, Landroid/util/Pair;

    .line 92
    .line 93
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-direct {v0, v8, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :goto_2
    move-object v8, v0

    .line 99
    goto :goto_6

    .line 100
    :cond_3
    iget-object v0, v7, LRe/u1;->a:LRe/R0;

    .line 101
    .line 102
    iget-object v9, v0, LRe/R0;->H:Lse/a;

    .line 103
    .line 104
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 108
    .line 109
    .line 110
    move-result-wide v11

    .line 111
    iget-object v9, v7, LRe/x0;->j:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v9, :cond_4

    .line 114
    .line 115
    iget-wide v13, v7, LRe/x0;->l:J

    .line 116
    .line 117
    cmp-long v9, v11, v13

    .line 118
    .line 119
    if-gez v9, :cond_4

    .line 120
    .line 121
    new-instance v0, Landroid/util/Pair;

    .line 122
    .line 123
    iget-object v8, v7, LRe/x0;->j:Ljava/lang/String;

    .line 124
    .line 125
    iget-boolean v9, v7, LRe/x0;->k:Z

    .line 126
    .line 127
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    invoke-direct {v0, v8, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    iget-object v9, v0, LRe/R0;->g:LRe/j;

    .line 136
    .line 137
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    sget-object v13, LRe/I;->b:LRe/S;

    .line 141
    .line 142
    invoke-virtual {v9, v5, v13}, LRe/j;->n(Ljava/lang/String;LRe/S;)J

    .line 143
    .line 144
    .line 145
    move-result-wide v13

    .line 146
    add-long/2addr v13, v11

    .line 147
    iput-wide v13, v7, LRe/x0;->l:J

    .line 148
    .line 149
    :try_start_0
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 150
    .line 151
    invoke-static {v0}, LVd/a;->a(Landroid/content/Context;)LVd/a$a;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iput-object v8, v7, LRe/x0;->j:Ljava/lang/String;

    .line 156
    .line 157
    iget-object v9, v0, LVd/a$a;->a:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v9, :cond_5

    .line 160
    .line 161
    iput-object v9, v7, LRe/x0;->j:Ljava/lang/String;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :catch_0
    move-exception v0

    .line 165
    goto :goto_4

    .line 166
    :cond_5
    :goto_3
    iget-boolean v0, v0, LVd/a$a;->b:Z

    .line 167
    .line 168
    iput-boolean v0, v7, LRe/x0;->k:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :goto_4
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    const-string v11, "Unable to get advertising id"

    .line 176
    .line 177
    iget-object v9, v9, LRe/m0;->y:LRe/o0;

    .line 178
    .line 179
    invoke-virtual {v9, v0, v11}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    iput-object v8, v7, LRe/x0;->j:Ljava/lang/String;

    .line 183
    .line 184
    :goto_5
    new-instance v0, Landroid/util/Pair;

    .line 185
    .line 186
    iget-object v8, v7, LRe/x0;->j:Ljava/lang/String;

    .line 187
    .line 188
    iget-boolean v9, v7, LRe/x0;->k:Z

    .line 189
    .line 190
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    invoke-direct {v0, v8, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :goto_6
    iget-object v0, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v0, Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-nez v0, :cond_14

    .line 207
    .line 208
    iget-object v0, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v0, Ljava/lang/CharSequence;

    .line 211
    .line 212
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_6

    .line 217
    .line 218
    goto/16 :goto_10

    .line 219
    .line 220
    :cond_6
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4}, LRe/x1;->h()V

    .line 224
    .line 225
    .line 226
    iget-object v0, v4, LRe/u1;->a:LRe/R0;

    .line 227
    .line 228
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 229
    .line 230
    const-string v9, "connectivity"

    .line 231
    .line 232
    invoke-virtual {v0, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 237
    .line 238
    const/4 v9, 0x0

    .line 239
    if-eqz v0, :cond_7

    .line 240
    .line 241
    :try_start_1
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 242
    .line 243
    .line 244
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 245
    goto :goto_7

    .line 246
    :catch_1
    :cond_7
    move-object v0, v9

    .line 247
    :goto_7
    if-eqz v0, :cond_13

    .line 248
    .line 249
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_13

    .line 254
    .line 255
    new-instance v11, Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-static {v1}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {v0}, LRe/K2;->y()Z

    .line 265
    .line 266
    .line 267
    move-result v12

    .line 268
    if-nez v12, :cond_8

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_8
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {v0}, LRe/o4;->n0()I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    const v12, 0x392d8

    .line 280
    .line 281
    .line 282
    if-lt v0, v12, :cond_f

    .line 283
    .line 284
    :goto_8
    iget-object v0, v1, LRe/R0;->M:LRe/I1;

    .line 285
    .line 286
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0}, LRe/O;->g()V

    .line 290
    .line 291
    .line 292
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 293
    .line 294
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 295
    .line 296
    .line 297
    move-result-object v12

    .line 298
    iget-object v0, v12, LRe/K2;->d:LRe/U;

    .line 299
    .line 300
    if-nez v0, :cond_9

    .line 301
    .line 302
    invoke-virtual {v12}, LRe/K2;->u()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    const-string v12, "Failed to get consents; not connected to service yet."

    .line 310
    .line 311
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 312
    .line 313
    invoke-virtual {v0, v12}, LRe/o0;->b(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :goto_9
    move-object v0, v9

    .line 317
    goto :goto_a

    .line 318
    :cond_9
    invoke-virtual {v12, v10}, LRe/K2;->B(Z)LRe/k4;

    .line 319
    .line 320
    .line 321
    move-result-object v13

    .line 322
    :try_start_2
    invoke-interface {v0, v13}, LRe/U;->L0(LRe/k4;)LRe/m;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-virtual {v12}, LRe/K2;->A()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 327
    .line 328
    .line 329
    goto :goto_a

    .line 330
    :catch_2
    move-exception v0

    .line 331
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 332
    .line 333
    .line 334
    move-result-object v12

    .line 335
    const-string v13, "Failed to get consents; remote exception"

    .line 336
    .line 337
    iget-object v12, v12, LRe/m0;->f:LRe/o0;

    .line 338
    .line 339
    invoke-virtual {v12, v0, v13}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    goto :goto_9

    .line 343
    :goto_a
    if-eqz v0, :cond_a

    .line 344
    .line 345
    iget-object v0, v0, LRe/m;->a:Landroid/os/Bundle;

    .line 346
    .line 347
    goto :goto_b

    .line 348
    :cond_a
    move-object v0, v9

    .line 349
    :goto_b
    if-nez v0, :cond_d

    .line 350
    .line 351
    iget v0, v1, LRe/R0;->g0:I

    .line 352
    .line 353
    add-int/lit8 v2, v0, 0x1

    .line 354
    .line 355
    iput v2, v1, LRe/R0;->g0:I

    .line 356
    .line 357
    const/16 v2, 0xa

    .line 358
    .line 359
    if-ge v0, v2, :cond_b

    .line 360
    .line 361
    move v10, v3

    .line 362
    :cond_b
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 363
    .line 364
    .line 365
    if-eqz v10, :cond_c

    .line 366
    .line 367
    const-string v0, "Retrying."

    .line 368
    .line 369
    goto :goto_c

    .line 370
    :cond_c
    const-string v0, "Skipping."

    .line 371
    .line 372
    :goto_c
    const-string v2, "Failed to retrieve DMA consent from the service, "

    .line 373
    .line 374
    const-string v3, " retryCount"

    .line 375
    .line 376
    invoke-static {v2, v0, v3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    iget v1, v1, LRe/R0;->g0:I

    .line 381
    .line 382
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    iget-object v2, v6, LRe/m0;->y:LRe/o0;

    .line 387
    .line 388
    invoke-virtual {v2, v1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    goto/16 :goto_11

    .line 392
    .line 393
    :cond_d
    const/16 v12, 0x64

    .line 394
    .line 395
    invoke-static {v12, v0}, LRe/y1;->b(ILandroid/os/Bundle;)LRe/y1;

    .line 396
    .line 397
    .line 398
    move-result-object v13

    .line 399
    const-string v14, "&gcs="

    .line 400
    .line 401
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v13}, LRe/y1;->k()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v13

    .line 408
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-static {v12, v0}, LRe/y;->a(ILandroid/os/Bundle;)LRe/y;

    .line 412
    .line 413
    .line 414
    move-result-object v12

    .line 415
    const-string v13, "&dma="

    .line 416
    .line 417
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 421
    .line 422
    iget-object v14, v12, LRe/y;->c:Ljava/lang/Boolean;

    .line 423
    .line 424
    invoke-static {v14, v13}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v13

    .line 428
    xor-int/2addr v13, v3

    .line 429
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    iget-object v12, v12, LRe/y;->d:Ljava/lang/String;

    .line 433
    .line 434
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 435
    .line 436
    .line 437
    move-result v13

    .line 438
    if-nez v13, :cond_e

    .line 439
    .line 440
    const-string v13, "&dma_cps="

    .line 441
    .line 442
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    :cond_e
    invoke-static {v0}, LRe/y;->c(Landroid/os/Bundle;)Ljava/lang/Boolean;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 453
    .line 454
    invoke-static {v0, v12}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    xor-int/2addr v0, v3

    .line 459
    const-string v3, "&npa="

    .line 460
    .line 461
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 468
    .line 469
    .line 470
    const-string v0, "Consent query parameters to Bow"

    .line 471
    .line 472
    iget-object v3, v6, LRe/m0;->H:LRe/o0;

    .line 473
    .line 474
    invoke-virtual {v3, v11, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    :cond_f
    iget-object v3, v1, LRe/R0;->x:LRe/o4;

    .line 478
    .line 479
    invoke-static {v3}, LRe/R0;->g(LRe/u1;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1}, LRe/R0;->o()LRe/b0;

    .line 483
    .line 484
    .line 485
    iget-object v0, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 486
    .line 487
    check-cast v0, Ljava/lang/String;

    .line 488
    .line 489
    iget-object v6, v7, LRe/x0;->X:LRe/y0;

    .line 490
    .line 491
    invoke-virtual {v6}, LRe/y0;->a()J

    .line 492
    .line 493
    .line 494
    move-result-wide v6

    .line 495
    const-wide/16 v12, 0x1

    .line 496
    .line 497
    sub-long/2addr v6, v12

    .line 498
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v8

    .line 502
    const-string v11, "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version="

    .line 503
    .line 504
    :try_start_3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    invoke-static {v5}, Lne/m;->e(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v3}, LRe/o4;->n0()I

    .line 511
    .line 512
    .line 513
    move-result v12

    .line 514
    new-instance v13, Ljava/lang/StringBuilder;

    .line 515
    .line 516
    invoke-direct {v13, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    new-instance v12, Ljava/lang/StringBuilder;

    .line 527
    .line 528
    invoke-direct {v12, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    const-string v2, "&rdid="

    .line 535
    .line 536
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    const-string v0, "&bundleid="

    .line 543
    .line 544
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    const-string v0, "&retry="

    .line 551
    .line 552
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v12, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    iget-object v2, v3, LRe/u1;->a:LRe/R0;

    .line 563
    .line 564
    iget-object v2, v2, LRe/R0;->g:LRe/j;

    .line 565
    .line 566
    const-string v6, "debug.deferred.deeplink"

    .line 567
    .line 568
    invoke-virtual {v2, v6}, LRe/j;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    move-result v2

    .line 576
    if-eqz v2, :cond_10

    .line 577
    .line 578
    const-string v2, "&ddl_test=1"

    .line 579
    .line 580
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    goto :goto_d

    .line 585
    :catch_3
    move-exception v0

    .line 586
    goto :goto_e

    .line 587
    :cond_10
    :goto_d
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 588
    .line 589
    .line 590
    move-result v2

    .line 591
    if-nez v2, :cond_12

    .line 592
    .line 593
    invoke-virtual {v8, v10}, Ljava/lang/String;->charAt(I)C

    .line 594
    .line 595
    .line 596
    move-result v2

    .line 597
    const/16 v6, 0x26

    .line 598
    .line 599
    if-eq v2, v6, :cond_11

    .line 600
    .line 601
    const-string v2, "&"

    .line 602
    .line 603
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    :cond_11
    invoke-virtual {v0, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    :cond_12
    new-instance v2, Ljava/net/URL;

    .line 612
    .line 613
    invoke-direct {v2, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_3

    .line 614
    .line 615
    .line 616
    move-object v6, v2

    .line 617
    goto :goto_f

    .line 618
    :goto_e
    invoke-virtual {v3}, LRe/u1;->j()LRe/m0;

    .line 619
    .line 620
    .line 621
    move-result-object v2

    .line 622
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 627
    .line 628
    const-string v3, "Failed to create BOW URL for Deferred Deep Link. exception"

    .line 629
    .line 630
    invoke-virtual {v2, v0, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    move-object v6, v9

    .line 634
    :goto_f
    if-eqz v6, :cond_15

    .line 635
    .line 636
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 637
    .line 638
    .line 639
    new-instance v9, LG5/m;

    .line 640
    .line 641
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 642
    .line 643
    .line 644
    iput-object v1, v9, LG5/m;->a:Ljava/lang/Object;

    .line 645
    .line 646
    invoke-virtual {v4}, LRe/x1;->h()V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    new-instance v3, LRe/y2;

    .line 654
    .line 655
    const/4 v7, 0x0

    .line 656
    const/4 v8, 0x0

    .line 657
    invoke-direct/range {v3 .. v9}, LRe/y2;-><init>(LRe/w2;Ljava/lang/String;Ljava/net/URL;[BLjava/util/HashMap;LRe/u2;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {v0, v3}, LRe/O0;->p(Ljava/lang/Runnable;)V

    .line 661
    .line 662
    .line 663
    goto :goto_11

    .line 664
    :cond_13
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 665
    .line 666
    .line 667
    const-string v0, "Network is not available for Deferred Deep Link request. Skipping"

    .line 668
    .line 669
    iget-object v1, v6, LRe/m0;->j:LRe/o0;

    .line 670
    .line 671
    invoke-virtual {v1, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    goto :goto_11

    .line 675
    :cond_14
    :goto_10
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 676
    .line 677
    .line 678
    const-string v0, "ADID unavailable to retrieve Deferred Deep Link. Skipping"

    .line 679
    .line 680
    iget-object v1, v6, LRe/m0;->H:LRe/o0;

    .line 681
    .line 682
    invoke-virtual {v1, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 683
    .line 684
    .line 685
    :cond_15
    :goto_11
    if-eqz v10, :cond_16

    .line 686
    .line 687
    iget-object p0, p0, LRe/I1;->V:LRe/g2;

    .line 688
    .line 689
    const-wide/16 v0, 0x7d0

    .line 690
    .line 691
    invoke-virtual {p0, v0, v1}, LRe/v;->b(J)V

    .line 692
    .line 693
    .line 694
    :cond_16
    return-void
.end method
