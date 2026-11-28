.class public final LRe/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:LRe/w1;


# direct methods
.method public synthetic constructor <init>(LRe/w1;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, LRe/T0;->a:I

    .line 2
    .line 3
    iput-object p2, p0, LRe/T0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p1, p0, LRe/T0;->c:LRe/w1;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, LRe/T0;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, LRe/T0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    move-object v2, v0

    .line 11
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    monitor-enter v2

    .line 14
    :try_start_0
    iget-object v0, v1, LRe/T0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    iget-object v3, v1, LRe/T0;->c:LRe/w1;

    .line 19
    .line 20
    check-cast v3, LRe/I1;

    .line 21
    .line 22
    iget-object v3, v3, LRe/u1;->a:LRe/R0;

    .line 23
    .line 24
    iget-object v4, v3, LRe/R0;->g:LRe/j;

    .line 25
    .line 26
    invoke-virtual {v3}, LRe/R0;->o()LRe/b0;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, LRe/b0;->p()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    sget-object v5, LRe/I;->a0:LRe/S;

    .line 35
    .line 36
    invoke-virtual {v4, v3, v5}, LRe/j;->n(Ljava/lang/String;LRe/S;)J

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 45
    .line 46
    .line 47
    :try_start_1
    iget-object v0, v1, LRe/T0;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 52
    .line 53
    .line 54
    monitor-exit v2

    .line 55
    return-void

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto :goto_0

    .line 58
    :catchall_1
    move-exception v0

    .line 59
    iget-object v1, v1, LRe/T0;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :goto_0
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    throw v0

    .line 69
    :pswitch_0
    iget-object v0, v1, LRe/T0;->c:LRe/w1;

    .line 70
    .line 71
    move-object v2, v0

    .line 72
    check-cast v2, LRe/R0;

    .line 73
    .line 74
    iget-object v0, v2, LRe/R0;->k:LRe/O0;

    .line 75
    .line 76
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 80
    .line 81
    .line 82
    new-instance v0, LRe/A;

    .line 83
    .line 84
    invoke-direct {v0, v2}, LRe/x1;-><init>(LRe/R0;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, LRe/x1;->i()V

    .line 88
    .line 89
    .line 90
    iput-object v0, v2, LRe/R0;->X:LRe/A;

    .line 91
    .line 92
    new-instance v3, LRe/b0;

    .line 93
    .line 94
    iget-object v0, v1, LRe/T0;->b:Ljava/lang/Object;

    .line 95
    .line 96
    move-object v1, v0

    .line 97
    check-cast v1, LRe/G1;

    .line 98
    .line 99
    iget-wide v4, v1, LRe/G1;->f:J

    .line 100
    .line 101
    invoke-direct {v3, v2}, LRe/j0;-><init>(LRe/R0;)V

    .line 102
    .line 103
    .line 104
    const-wide/16 v6, 0x0

    .line 105
    .line 106
    iput-wide v6, v3, LRe/b0;->M:J

    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    iput-object v8, v3, LRe/b0;->Q:Ljava/lang/String;

    .line 110
    .line 111
    iput-wide v4, v3, LRe/b0;->j:J

    .line 112
    .line 113
    invoke-virtual {v3}, LRe/j0;->o()V

    .line 114
    .line 115
    .line 116
    iput-object v3, v2, LRe/R0;->Y:LRe/b0;

    .line 117
    .line 118
    new-instance v0, LRe/e0;

    .line 119
    .line 120
    invoke-direct {v0, v2}, LRe/e0;-><init>(LRe/R0;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, LRe/j0;->o()V

    .line 124
    .line 125
    .line 126
    iput-object v0, v2, LRe/R0;->V:LRe/e0;

    .line 127
    .line 128
    new-instance v0, LRe/K2;

    .line 129
    .line 130
    invoke-direct {v0, v2}, LRe/K2;-><init>(LRe/R0;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, LRe/j0;->o()V

    .line 134
    .line 135
    .line 136
    iput-object v0, v2, LRe/R0;->W:LRe/K2;

    .line 137
    .line 138
    iget-object v4, v2, LRe/R0;->x:LRe/o4;

    .line 139
    .line 140
    iget-boolean v0, v4, LRe/x1;->b:Z

    .line 141
    .line 142
    const-string v5, "Can\'t initialize twice"

    .line 143
    .line 144
    if-nez v0, :cond_57

    .line 145
    .line 146
    invoke-virtual {v4}, LRe/u1;->g()V

    .line 147
    .line 148
    .line 149
    new-instance v0, Ljava/security/SecureRandom;

    .line 150
    .line 151
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 155
    .line 156
    .line 157
    move-result-wide v9

    .line 158
    const-wide/16 v11, 0x0

    .line 159
    .line 160
    cmp-long v13, v9, v11

    .line 161
    .line 162
    if-nez v13, :cond_0

    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 165
    .line 166
    .line 167
    move-result-wide v9

    .line 168
    cmp-long v0, v9, v11

    .line 169
    .line 170
    if-nez v0, :cond_0

    .line 171
    .line 172
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    const-string v11, "Utils falling back to Random for random id"

    .line 177
    .line 178
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 179
    .line 180
    invoke-virtual {v0, v11}, LRe/o0;->b(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    :cond_0
    iget-object v0, v4, LRe/o4;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 184
    .line 185
    invoke-virtual {v0, v9, v10}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 186
    .line 187
    .line 188
    iget-object v0, v4, LRe/u1;->a:LRe/R0;

    .line 189
    .line 190
    iget-object v0, v0, LRe/R0;->h0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 191
    .line 192
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 193
    .line 194
    .line 195
    const/4 v9, 0x1

    .line 196
    iput-boolean v9, v4, LRe/x1;->b:Z

    .line 197
    .line 198
    iget-object v10, v2, LRe/R0;->h:LRe/x0;

    .line 199
    .line 200
    iget-boolean v0, v10, LRe/x1;->b:Z

    .line 201
    .line 202
    if-nez v0, :cond_56

    .line 203
    .line 204
    iget-object v0, v10, LRe/u1;->a:LRe/R0;

    .line 205
    .line 206
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 207
    .line 208
    const-string v11, "com.google.android.gms.measurement.prefs"

    .line 209
    .line 210
    const/4 v12, 0x0

    .line 211
    invoke-virtual {v0, v11, v12}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    iput-object v0, v10, LRe/x0;->c:Landroid/content/SharedPreferences;

    .line 216
    .line 217
    const-string v11, "has_been_opened"

    .line 218
    .line 219
    invoke-interface {v0, v11, v12}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    iput-boolean v0, v10, LRe/x0;->U:Z

    .line 224
    .line 225
    if-nez v0, :cond_1

    .line 226
    .line 227
    iget-object v0, v10, LRe/x0;->c:Landroid/content/SharedPreferences;

    .line 228
    .line 229
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    const/4 v12, 0x1

    .line 234
    invoke-interface {v0, v11, v12}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 235
    .line 236
    .line 237
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 238
    .line 239
    .line 240
    :cond_1
    new-instance v0, LRe/B0;

    .line 241
    .line 242
    sget-object v11, LRe/I;->d:LRe/S;

    .line 243
    .line 244
    const/4 v12, 0x0

    .line 245
    invoke-virtual {v11, v12}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v11

    .line 249
    check-cast v11, Ljava/lang/Long;

    .line 250
    .line 251
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 252
    .line 253
    .line 254
    move-result-wide v11

    .line 255
    const-wide/16 v13, 0x0

    .line 256
    .line 257
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 258
    .line 259
    .line 260
    move-result-wide v11

    .line 261
    invoke-direct {v0, v10, v11, v12}, LRe/B0;-><init>(LRe/x0;J)V

    .line 262
    .line 263
    .line 264
    iput-object v0, v10, LRe/x0;->f:LRe/B0;

    .line 265
    .line 266
    iget-object v0, v10, LRe/u1;->a:LRe/R0;

    .line 267
    .line 268
    iget-object v0, v0, LRe/R0;->h0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 269
    .line 270
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 271
    .line 272
    .line 273
    iput-boolean v9, v10, LRe/x1;->b:Z

    .line 274
    .line 275
    iget-object v11, v2, LRe/R0;->Y:LRe/b0;

    .line 276
    .line 277
    iget-boolean v0, v11, LRe/j0;->b:Z

    .line 278
    .line 279
    if-nez v0, :cond_55

    .line 280
    .line 281
    const-string v0, "string"

    .line 282
    .line 283
    iget-object v12, v11, LRe/u1;->a:LRe/R0;

    .line 284
    .line 285
    iget-object v13, v12, LRe/R0;->a:Landroid/content/Context;

    .line 286
    .line 287
    iget-object v14, v12, LRe/R0;->U:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v13

    .line 293
    iget-object v15, v12, LRe/R0;->a:Landroid/content/Context;

    .line 294
    .line 295
    move-wide/from16 v16, v6

    .line 296
    .line 297
    invoke-virtual {v15}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    const-string v8, ""

    .line 302
    .line 303
    const-string v18, "unknown"

    .line 304
    .line 305
    const-string v19, "Unknown"

    .line 306
    .line 307
    const/high16 v20, -0x80000000

    .line 308
    .line 309
    if-nez v6, :cond_2

    .line 310
    .line 311
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    invoke-static {v13}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    iget-object v9, v9, LRe/m0;->f:LRe/o0;

    .line 320
    .line 321
    move-object/from16 v22, v3

    .line 322
    .line 323
    const-string v3, "PackageManager is null, app identity information might be inaccurate. appId"

    .line 324
    .line 325
    invoke-virtual {v9, v7, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    move-object/from16 v23, v6

    .line 329
    .line 330
    move-object/from16 v3, v18

    .line 331
    .line 332
    move-object/from16 v6, v19

    .line 333
    .line 334
    move-object v7, v6

    .line 335
    :goto_1
    move/from16 v9, v20

    .line 336
    .line 337
    goto/16 :goto_9

    .line 338
    .line 339
    :cond_2
    move-object/from16 v22, v3

    .line 340
    .line 341
    :try_start_2
    invoke-virtual {v6, v13}, Landroid/content/pm/PackageManager;->getInstallerPackageName(Ljava/lang/String;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v18
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    .line 345
    :goto_2
    move-object/from16 v3, v18

    .line 346
    .line 347
    goto :goto_3

    .line 348
    :catch_0
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-static {v13}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 357
    .line 358
    const-string v9, "Error retrieving app installer package name. appId"

    .line 359
    .line 360
    invoke-virtual {v3, v7, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    goto :goto_2

    .line 364
    :goto_3
    if-nez v3, :cond_4

    .line 365
    .line 366
    const-string v3, "manual_install"

    .line 367
    .line 368
    :cond_3
    move-object/from16 v18, v3

    .line 369
    .line 370
    goto :goto_4

    .line 371
    :cond_4
    const-string v7, "com.android.vending"

    .line 372
    .line 373
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v7

    .line 377
    if-eqz v7, :cond_3

    .line 378
    .line 379
    move-object/from16 v18, v8

    .line 380
    .line 381
    :goto_4
    :try_start_3
    invoke-virtual {v15}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    const/4 v7, 0x0

    .line 386
    invoke-virtual {v6, v3, v7}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 387
    .line 388
    .line 389
    move-result-object v3

    .line 390
    if-eqz v3, :cond_6

    .line 391
    .line 392
    iget-object v7, v3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 393
    .line 394
    invoke-virtual {v6, v7}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 395
    .line 396
    .line 397
    move-result-object v7

    .line 398
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 399
    .line 400
    .line 401
    move-result v9

    .line 402
    if-nez v9, :cond_5

    .line 403
    .line 404
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v7
    :try_end_3
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_3 .. :try_end_3} :catch_2

    .line 408
    goto :goto_5

    .line 409
    :cond_5
    move-object/from16 v7, v19

    .line 410
    .line 411
    :goto_5
    :try_start_4
    iget-object v9, v3, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_4
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_4 .. :try_end_4} :catch_3

    .line 412
    .line 413
    :try_start_5
    iget v3, v3, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_5
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_5 .. :try_end_5} :catch_1

    .line 414
    .line 415
    move/from16 v20, v3

    .line 416
    .line 417
    move-object/from16 v19, v9

    .line 418
    .line 419
    goto :goto_6

    .line 420
    :catch_1
    move-object/from16 v19, v9

    .line 421
    .line 422
    goto :goto_8

    .line 423
    :cond_6
    move-object/from16 v7, v19

    .line 424
    .line 425
    :goto_6
    move-object/from16 v23, v6

    .line 426
    .line 427
    :goto_7
    move-object/from16 v3, v18

    .line 428
    .line 429
    move-object/from16 v6, v19

    .line 430
    .line 431
    goto :goto_1

    .line 432
    :catch_2
    move-object/from16 v7, v19

    .line 433
    .line 434
    :catch_3
    :goto_8
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    invoke-static {v13}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 439
    .line 440
    .line 441
    move-result-object v9

    .line 442
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 443
    .line 444
    move-object/from16 v23, v6

    .line 445
    .line 446
    const-string v6, "Error retrieving package info. appId, appName"

    .line 447
    .line 448
    invoke-virtual {v3, v6, v9, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    goto :goto_7

    .line 452
    :goto_9
    iput-object v13, v11, LRe/b0;->c:Ljava/lang/String;

    .line 453
    .line 454
    iput-object v3, v11, LRe/b0;->f:Ljava/lang/String;

    .line 455
    .line 456
    iput-object v6, v11, LRe/b0;->d:Ljava/lang/String;

    .line 457
    .line 458
    iput v9, v11, LRe/b0;->e:I

    .line 459
    .line 460
    iput-object v7, v11, LRe/b0;->g:Ljava/lang/String;

    .line 461
    .line 462
    const-wide/16 v6, 0x0

    .line 463
    .line 464
    iput-wide v6, v11, LRe/b0;->h:J

    .line 465
    .line 466
    iget-object v3, v12, LRe/R0;->b:Ljava/lang/String;

    .line 467
    .line 468
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 469
    .line 470
    .line 471
    move-result v6

    .line 472
    const/4 v7, 0x1

    .line 473
    if-nez v6, :cond_7

    .line 474
    .line 475
    const-string v6, "am"

    .line 476
    .line 477
    iget-object v9, v12, LRe/R0;->c:Ljava/lang/String;

    .line 478
    .line 479
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    if-eqz v6, :cond_7

    .line 484
    .line 485
    move v6, v7

    .line 486
    goto :goto_a

    .line 487
    :cond_7
    const/4 v6, 0x0

    .line 488
    :goto_a
    invoke-virtual {v12}, LRe/R0;->m()I

    .line 489
    .line 490
    .line 491
    move-result v9

    .line 492
    if-eqz v9, :cond_e

    .line 493
    .line 494
    if-eq v9, v7, :cond_d

    .line 495
    .line 496
    const/4 v7, 0x3

    .line 497
    if-eq v9, v7, :cond_c

    .line 498
    .line 499
    const/4 v7, 0x4

    .line 500
    if-eq v9, v7, :cond_b

    .line 501
    .line 502
    const/4 v7, 0x6

    .line 503
    if-eq v9, v7, :cond_a

    .line 504
    .line 505
    const/4 v7, 0x7

    .line 506
    if-eq v9, v7, :cond_9

    .line 507
    .line 508
    const/16 v7, 0x8

    .line 509
    .line 510
    if-eq v9, v7, :cond_8

    .line 511
    .line 512
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 513
    .line 514
    .line 515
    move-result-object v7

    .line 516
    move/from16 v19, v6

    .line 517
    .line 518
    const-string v6, "App measurement disabled"

    .line 519
    .line 520
    iget-object v7, v7, LRe/m0;->x:LRe/o0;

    .line 521
    .line 522
    invoke-virtual {v7, v6}, LRe/o0;->b(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 526
    .line 527
    .line 528
    move-result-object v6

    .line 529
    const-string v7, "Invalid scion state in identity"

    .line 530
    .line 531
    iget-object v6, v6, LRe/m0;->g:LRe/o0;

    .line 532
    .line 533
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    goto :goto_b

    .line 537
    :cond_8
    move/from16 v19, v6

    .line 538
    .line 539
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 540
    .line 541
    .line 542
    move-result-object v6

    .line 543
    const-string v7, "App measurement disabled due to denied storage consent"

    .line 544
    .line 545
    iget-object v6, v6, LRe/m0;->x:LRe/o0;

    .line 546
    .line 547
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    goto :goto_b

    .line 551
    :cond_9
    move/from16 v19, v6

    .line 552
    .line 553
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 554
    .line 555
    .line 556
    move-result-object v6

    .line 557
    const-string v7, "App measurement disabled via the global data collection setting"

    .line 558
    .line 559
    iget-object v6, v6, LRe/m0;->x:LRe/o0;

    .line 560
    .line 561
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    goto :goto_b

    .line 565
    :cond_a
    move/from16 v19, v6

    .line 566
    .line 567
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 568
    .line 569
    .line 570
    move-result-object v6

    .line 571
    const-string v7, "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics"

    .line 572
    .line 573
    iget-object v6, v6, LRe/m0;->l:LRe/o0;

    .line 574
    .line 575
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    goto :goto_b

    .line 579
    :cond_b
    move/from16 v19, v6

    .line 580
    .line 581
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    const-string v7, "App measurement disabled via the manifest"

    .line 586
    .line 587
    iget-object v6, v6, LRe/m0;->x:LRe/o0;

    .line 588
    .line 589
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    goto :goto_b

    .line 593
    :cond_c
    move/from16 v19, v6

    .line 594
    .line 595
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 596
    .line 597
    .line 598
    move-result-object v6

    .line 599
    const-string v7, "App measurement disabled by setAnalyticsCollectionEnabled(false)"

    .line 600
    .line 601
    iget-object v6, v6, LRe/m0;->x:LRe/o0;

    .line 602
    .line 603
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    goto :goto_b

    .line 607
    :cond_d
    move/from16 v19, v6

    .line 608
    .line 609
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 610
    .line 611
    .line 612
    move-result-object v6

    .line 613
    const-string v7, "App measurement deactivated via the manifest"

    .line 614
    .line 615
    iget-object v6, v6, LRe/m0;->x:LRe/o0;

    .line 616
    .line 617
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    goto :goto_b

    .line 621
    :cond_e
    move/from16 v19, v6

    .line 622
    .line 623
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 624
    .line 625
    .line 626
    move-result-object v6

    .line 627
    const-string v7, "App measurement collection enabled"

    .line 628
    .line 629
    iget-object v6, v6, LRe/m0;->H:LRe/o0;

    .line 630
    .line 631
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    :goto_b
    if-nez v9, :cond_f

    .line 635
    .line 636
    const/4 v7, 0x1

    .line 637
    goto :goto_c

    .line 638
    :cond_f
    const/4 v7, 0x0

    .line 639
    :goto_c
    iput-object v8, v11, LRe/b0;->y:Ljava/lang/String;

    .line 640
    .line 641
    iput-object v8, v11, LRe/b0;->H:Ljava/lang/String;

    .line 642
    .line 643
    if-eqz v19, :cond_10

    .line 644
    .line 645
    iput-object v3, v11, LRe/b0;->H:Ljava/lang/String;

    .line 646
    .line 647
    :cond_10
    :try_start_6
    const-string v6, "google_app_id"

    .line 648
    .line 649
    invoke-static {v15}, Lne/m;->h(Ljava/lang/Object;)V

    .line 650
    .line 651
    .line 652
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 653
    .line 654
    .line 655
    move-result-object v9

    .line 656
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 657
    .line 658
    .line 659
    move-result v18

    .line 660
    if-nez v18, :cond_11

    .line 661
    .line 662
    move-object v3, v14

    .line 663
    goto :goto_d

    .line 664
    :cond_11
    invoke-static {v15}, LRe/M0;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v18

    .line 668
    move-object/from16 v3, v18

    .line 669
    .line 670
    :goto_d
    invoke-virtual {v9, v6, v0, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 671
    .line 672
    .line 673
    move-result v3
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_6

    .line 674
    if-nez v3, :cond_12

    .line 675
    .line 676
    :catch_4
    const/4 v3, 0x0

    .line 677
    goto :goto_e

    .line 678
    :cond_12
    :try_start_7
    invoke-virtual {v9, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v3
    :try_end_7
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_6

    .line 682
    :goto_e
    :try_start_8
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 683
    .line 684
    .line 685
    move-result v6

    .line 686
    if-eqz v6, :cond_13

    .line 687
    .line 688
    goto :goto_f

    .line 689
    :cond_13
    move-object v8, v3

    .line 690
    :goto_f
    iput-object v8, v11, LRe/b0;->y:Ljava/lang/String;

    .line 691
    .line 692
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 693
    .line 694
    .line 695
    move-result v3

    .line 696
    if-nez v3, :cond_16

    .line 697
    .line 698
    invoke-static {v15}, Lne/m;->h(Ljava/lang/Object;)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 706
    .line 707
    .line 708
    move-result v6

    .line 709
    if-nez v6, :cond_14

    .line 710
    .line 711
    goto :goto_10

    .line 712
    :cond_14
    invoke-static {v15}, LRe/M0;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v14

    .line 716
    :goto_10
    const-string v6, "admob_app_id"

    .line 717
    .line 718
    invoke-virtual {v3, v6, v0, v14}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 719
    .line 720
    .line 721
    move-result v0
    :try_end_8
    .catch Ljava/lang/IllegalStateException; {:try_start_8 .. :try_end_8} :catch_6

    .line 722
    if-nez v0, :cond_15

    .line 723
    .line 724
    :catch_5
    const/4 v0, 0x0

    .line 725
    goto :goto_11

    .line 726
    :cond_15
    :try_start_9
    invoke-virtual {v3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v0
    :try_end_9
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_9 .. :try_end_9} :catch_5
    .catch Ljava/lang/IllegalStateException; {:try_start_9 .. :try_end_9} :catch_6

    .line 730
    :goto_11
    :try_start_a
    iput-object v0, v11, LRe/b0;->H:Ljava/lang/String;

    .line 731
    .line 732
    goto :goto_12

    .line 733
    :catch_6
    move-exception v0

    .line 734
    goto :goto_15

    .line 735
    :cond_16
    :goto_12
    if-eqz v7, :cond_18

    .line 736
    .line 737
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 742
    .line 743
    const-string v3, "App measurement enabled for app package, google app id"

    .line 744
    .line 745
    iget-object v6, v11, LRe/b0;->c:Ljava/lang/String;

    .line 746
    .line 747
    iget-object v7, v11, LRe/b0;->y:Ljava/lang/String;

    .line 748
    .line 749
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 750
    .line 751
    .line 752
    move-result v7

    .line 753
    if-eqz v7, :cond_17

    .line 754
    .line 755
    iget-object v7, v11, LRe/b0;->H:Ljava/lang/String;

    .line 756
    .line 757
    goto :goto_13

    .line 758
    :cond_17
    iget-object v7, v11, LRe/b0;->y:Ljava/lang/String;

    .line 759
    .line 760
    :goto_13
    invoke-virtual {v0, v3, v6, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_a
    .catch Ljava/lang/IllegalStateException; {:try_start_a .. :try_end_a} :catch_6

    .line 761
    .line 762
    .line 763
    :cond_18
    :goto_14
    const/4 v3, 0x0

    .line 764
    goto :goto_16

    .line 765
    :goto_15
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 766
    .line 767
    .line 768
    move-result-object v3

    .line 769
    invoke-static {v13}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 770
    .line 771
    .line 772
    move-result-object v6

    .line 773
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 774
    .line 775
    const-string v7, "Fetching Google App Id failed with exception. appId"

    .line 776
    .line 777
    invoke-virtual {v3, v7, v6, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 778
    .line 779
    .line 780
    goto :goto_14

    .line 781
    :goto_16
    iput-object v3, v11, LRe/b0;->k:Ljava/util/List;

    .line 782
    .line 783
    iget-object v6, v12, LRe/R0;->g:LRe/j;

    .line 784
    .line 785
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 786
    .line 787
    .line 788
    const-string v0, "analytics.safelisted_events"

    .line 789
    .line 790
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v6}, LRe/j;->l()Landroid/os/Bundle;

    .line 794
    .line 795
    .line 796
    move-result-object v7

    .line 797
    if-nez v7, :cond_19

    .line 798
    .line 799
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    const-string v7, "Failed to load metadata: Metadata bundle is null"

    .line 804
    .line 805
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 806
    .line 807
    invoke-virtual {v0, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 808
    .line 809
    .line 810
    :goto_17
    move-object v0, v3

    .line 811
    goto :goto_18

    .line 812
    :cond_19
    invoke-virtual {v7, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 813
    .line 814
    .line 815
    move-result v8

    .line 816
    if-nez v8, :cond_1a

    .line 817
    .line 818
    goto :goto_17

    .line 819
    :cond_1a
    invoke-virtual {v7, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 820
    .line 821
    .line 822
    move-result v0

    .line 823
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    :goto_18
    if-nez v0, :cond_1b

    .line 828
    .line 829
    goto :goto_19

    .line 830
    :cond_1b
    :try_start_b
    iget-object v7, v6, LRe/u1;->a:LRe/R0;

    .line 831
    .line 832
    iget-object v7, v7, LRe/R0;->a:Landroid/content/Context;

    .line 833
    .line 834
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 835
    .line 836
    .line 837
    move-result-object v7

    .line 838
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 839
    .line 840
    .line 841
    move-result v0

    .line 842
    invoke-virtual {v7, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    if-nez v0, :cond_1c

    .line 847
    .line 848
    goto :goto_19

    .line 849
    :cond_1c
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 850
    .line 851
    .line 852
    move-result-object v3
    :try_end_b
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_b .. :try_end_b} :catch_7

    .line 853
    goto :goto_19

    .line 854
    :catch_7
    move-exception v0

    .line 855
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 856
    .line 857
    .line 858
    move-result-object v6

    .line 859
    const-string v7, "Failed to load string array from metadata: resource not found"

    .line 860
    .line 861
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 862
    .line 863
    invoke-virtual {v6, v0, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    :goto_19
    if-eqz v3, :cond_1f

    .line 867
    .line 868
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 869
    .line 870
    .line 871
    move-result v0

    .line 872
    if-eqz v0, :cond_1d

    .line 873
    .line 874
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    const-string v3, "Safelisted event list is empty. Ignoring"

    .line 879
    .line 880
    iget-object v0, v0, LRe/m0;->l:LRe/o0;

    .line 881
    .line 882
    invoke-virtual {v0, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 883
    .line 884
    .line 885
    goto :goto_1a

    .line 886
    :cond_1d
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    :cond_1e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 891
    .line 892
    .line 893
    move-result v6

    .line 894
    if-eqz v6, :cond_1f

    .line 895
    .line 896
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 897
    .line 898
    .line 899
    move-result-object v6

    .line 900
    check-cast v6, Ljava/lang/String;

    .line 901
    .line 902
    invoke-virtual {v11}, LRe/u1;->e()LRe/o4;

    .line 903
    .line 904
    .line 905
    move-result-object v7

    .line 906
    const-string v8, "safelisted event"

    .line 907
    .line 908
    invoke-virtual {v7, v8, v6}, LRe/o4;->f0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 909
    .line 910
    .line 911
    move-result v6

    .line 912
    if-nez v6, :cond_1e

    .line 913
    .line 914
    goto :goto_1a

    .line 915
    :cond_1f
    iput-object v3, v11, LRe/b0;->k:Ljava/util/List;

    .line 916
    .line 917
    :goto_1a
    if-eqz v23, :cond_20

    .line 918
    .line 919
    invoke-static {v15}, Lue/a;->i(Landroid/content/Context;)Z

    .line 920
    .line 921
    .line 922
    move-result v0

    .line 923
    iput v0, v11, LRe/b0;->x:I

    .line 924
    .line 925
    goto :goto_1b

    .line 926
    :cond_20
    const/4 v7, 0x0

    .line 927
    iput v7, v11, LRe/b0;->x:I

    .line 928
    .line 929
    :goto_1b
    iget-object v0, v11, LRe/u1;->a:LRe/R0;

    .line 930
    .line 931
    iget-object v0, v0, LRe/R0;->h0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 932
    .line 933
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 934
    .line 935
    .line 936
    const/4 v3, 0x1

    .line 937
    iput-boolean v3, v11, LRe/j0;->b:Z

    .line 938
    .line 939
    new-instance v0, LRe/z2;

    .line 940
    .line 941
    invoke-direct {v0, v2}, LRe/j0;-><init>(LRe/R0;)V

    .line 942
    .line 943
    .line 944
    invoke-virtual {v0}, LRe/j0;->o()V

    .line 945
    .line 946
    .line 947
    iput-object v0, v2, LRe/R0;->Z:LRe/z2;

    .line 948
    .line 949
    iget-boolean v3, v0, LRe/j0;->b:Z

    .line 950
    .line 951
    if-nez v3, :cond_54

    .line 952
    .line 953
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 954
    .line 955
    iget-object v3, v3, LRe/R0;->a:Landroid/content/Context;

    .line 956
    .line 957
    const-string v5, "jobscheduler"

    .line 958
    .line 959
    invoke-virtual {v3, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    move-result-object v3

    .line 963
    check-cast v3, Landroid/app/job/JobScheduler;

    .line 964
    .line 965
    iput-object v3, v0, LRe/z2;->c:Landroid/app/job/JobScheduler;

    .line 966
    .line 967
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 968
    .line 969
    iget-object v3, v3, LRe/R0;->h0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 970
    .line 971
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 972
    .line 973
    .line 974
    const/4 v3, 0x1

    .line 975
    iput-boolean v3, v0, LRe/j0;->b:Z

    .line 976
    .line 977
    iget-object v0, v2, LRe/R0;->j:LRe/m0;

    .line 978
    .line 979
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 980
    .line 981
    .line 982
    const-wide/32 v5, 0x1ccf3

    .line 983
    .line 984
    .line 985
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 986
    .line 987
    .line 988
    move-result-object v3

    .line 989
    iget-object v5, v0, LRe/m0;->x:LRe/o0;

    .line 990
    .line 991
    const-string v6, "App measurement initialized, version"

    .line 992
    .line 993
    invoke-virtual {v5, v3, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 994
    .line 995
    .line 996
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 997
    .line 998
    .line 999
    const-string v3, "To enable debug logging run: adb shell setprop log.tag.FA VERBOSE"

    .line 1000
    .line 1001
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual/range {v22 .. v22}, LRe/b0;->p()Ljava/lang/String;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v3

    .line 1008
    iget-object v6, v2, LRe/R0;->b:Ljava/lang/String;

    .line 1009
    .line 1010
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1011
    .line 1012
    .line 1013
    move-result v6

    .line 1014
    iget-object v7, v2, LRe/R0;->g:LRe/j;

    .line 1015
    .line 1016
    if-eqz v6, :cond_22

    .line 1017
    .line 1018
    iget-object v6, v7, LRe/j;->c:Ljava/lang/String;

    .line 1019
    .line 1020
    invoke-virtual {v4, v3, v6}, LRe/o4;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1021
    .line 1022
    .line 1023
    move-result v6

    .line 1024
    if-eqz v6, :cond_21

    .line 1025
    .line 1026
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1027
    .line 1028
    .line 1029
    const-string v3, "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none."

    .line 1030
    .line 1031
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1032
    .line 1033
    .line 1034
    goto :goto_1c

    .line 1035
    :cond_21
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1036
    .line 1037
    .line 1038
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1039
    .line 1040
    const-string v8, "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "

    .line 1041
    .line 1042
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1046
    .line 1047
    .line 1048
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v3

    .line 1052
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1053
    .line 1054
    .line 1055
    :cond_22
    :goto_1c
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1056
    .line 1057
    .line 1058
    const-string v3, "Debug-level message logging enabled"

    .line 1059
    .line 1060
    iget-object v5, v0, LRe/m0;->y:LRe/o0;

    .line 1061
    .line 1062
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1063
    .line 1064
    .line 1065
    iget v3, v2, LRe/R0;->f0:I

    .line 1066
    .line 1067
    iget-object v5, v2, LRe/R0;->h0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1068
    .line 1069
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1070
    .line 1071
    .line 1072
    move-result v6

    .line 1073
    if-eq v3, v6, :cond_23

    .line 1074
    .line 1075
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1076
    .line 1077
    .line 1078
    iget v3, v2, LRe/R0;->f0:I

    .line 1079
    .line 1080
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v3

    .line 1084
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1085
    .line 1086
    .line 1087
    move-result v5

    .line 1088
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v5

    .line 1092
    iget-object v6, v0, LRe/m0;->f:LRe/o0;

    .line 1093
    .line 1094
    const-string v8, "Not all components initialized"

    .line 1095
    .line 1096
    invoke-virtual {v6, v8, v3, v5}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1097
    .line 1098
    .line 1099
    :cond_23
    const/4 v3, 0x1

    .line 1100
    iput-boolean v3, v2, LRe/R0;->a0:Z

    .line 1101
    .line 1102
    iget-object v1, v1, LRe/G1;->g:Lcom/google/android/gms/internal/measurement/x0;

    .line 1103
    .line 1104
    iget-object v3, v2, LRe/R0;->k:LRe/O0;

    .line 1105
    .line 1106
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 1107
    .line 1108
    .line 1109
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 1110
    .line 1111
    .line 1112
    sget-object v3, LRe/I;->Q0:LRe/S;

    .line 1113
    .line 1114
    const/4 v5, 0x0

    .line 1115
    invoke-virtual {v7, v5, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1116
    .line 1117
    .line 1118
    move-result v6

    .line 1119
    const/4 v5, 0x0

    .line 1120
    if-eqz v6, :cond_24

    .line 1121
    .line 1122
    invoke-virtual {v2}, LRe/R0;->r()LRe/z2;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v6

    .line 1126
    invoke-virtual {v6}, LRe/z2;->q()Lcom/google/android/gms/internal/measurement/S1$b;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v6

    .line 1130
    sget-object v8, Lcom/google/android/gms/internal/measurement/S1$b;->zzb:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 1131
    .line 1132
    if-ne v6, v8, :cond_24

    .line 1133
    .line 1134
    const/4 v6, 0x1

    .line 1135
    goto :goto_1d

    .line 1136
    :cond_24
    move v6, v5

    .line 1137
    :goto_1d
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 1138
    .line 1139
    .line 1140
    sget-object v8, LRe/I;->V0:LRe/S;

    .line 1141
    .line 1142
    const/4 v9, 0x0

    .line 1143
    invoke-virtual {v7, v9, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1144
    .line 1145
    .line 1146
    move-result v8

    .line 1147
    const-wide/16 v11, 0x1

    .line 1148
    .line 1149
    if-eqz v8, :cond_25

    .line 1150
    .line 1151
    invoke-static {v4}, LRe/R0;->g(LRe/u1;)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v4}, LRe/u1;->g()V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v4}, LRe/o4;->q0()J

    .line 1158
    .line 1159
    .line 1160
    move-result-wide v8

    .line 1161
    cmp-long v8, v8, v11

    .line 1162
    .line 1163
    if-nez v8, :cond_25

    .line 1164
    .line 1165
    goto :goto_1e

    .line 1166
    :cond_25
    if-eqz v6, :cond_27

    .line 1167
    .line 1168
    :goto_1e
    invoke-static {v4}, LRe/R0;->g(LRe/u1;)V

    .line 1169
    .line 1170
    .line 1171
    invoke-virtual {v4}, LRe/u1;->g()V

    .line 1172
    .line 1173
    .line 1174
    new-instance v8, Landroid/content/IntentFilter;

    .line 1175
    .line 1176
    invoke-direct {v8}, Landroid/content/IntentFilter;-><init>()V

    .line 1177
    .line 1178
    .line 1179
    const-string v9, "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"

    .line 1180
    .line 1181
    invoke-virtual {v8, v9}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 1182
    .line 1183
    .line 1184
    iget-object v9, v4, LRe/u1;->a:LRe/R0;

    .line 1185
    .line 1186
    iget-object v13, v9, LRe/R0;->g:LRe/j;

    .line 1187
    .line 1188
    const/4 v14, 0x0

    .line 1189
    invoke-virtual {v13, v14, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1190
    .line 1191
    .line 1192
    move-result v3

    .line 1193
    if-eqz v3, :cond_26

    .line 1194
    .line 1195
    const-string v3, "com.google.android.gms.measurement.BATCHES_AVAILABLE"

    .line 1196
    .line 1197
    invoke-virtual {v8, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 1198
    .line 1199
    .line 1200
    :cond_26
    new-instance v3, LRe/q4;

    .line 1201
    .line 1202
    invoke-direct {v3, v9}, LRe/q4;-><init>(LRe/R0;)V

    .line 1203
    .line 1204
    .line 1205
    iget-object v9, v9, LRe/R0;->a:Landroid/content/Context;

    .line 1206
    .line 1207
    const/4 v13, 0x2

    .line 1208
    const/4 v14, 0x0

    .line 1209
    invoke-static {v9, v3, v8, v14, v13}, Ll2/a;->c(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;I)Landroid/content/Intent;

    .line 1210
    .line 1211
    .line 1212
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v3

    .line 1216
    const-string v8, "Registered app receiver"

    .line 1217
    .line 1218
    iget-object v3, v3, LRe/m0;->y:LRe/o0;

    .line 1219
    .line 1220
    invoke-virtual {v3, v8}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1221
    .line 1222
    .line 1223
    :cond_27
    if-eqz v6, :cond_28

    .line 1224
    .line 1225
    invoke-virtual {v2}, LRe/R0;->r()LRe/z2;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v3

    .line 1229
    sget-object v6, LRe/I;->C:LRe/S;

    .line 1230
    .line 1231
    const/4 v14, 0x0

    .line 1232
    invoke-virtual {v6, v14}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v6

    .line 1236
    check-cast v6, Ljava/lang/Long;

    .line 1237
    .line 1238
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 1239
    .line 1240
    .line 1241
    move-result-wide v8

    .line 1242
    invoke-virtual {v3, v8, v9}, LRe/z2;->p(J)V

    .line 1243
    .line 1244
    .line 1245
    :cond_28
    invoke-static {v10}, LRe/R0;->g(LRe/u1;)V

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v10}, LRe/x0;->s()LRe/y1;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v3

    .line 1252
    const-string v6, "google_analytics_default_allow_ad_storage"

    .line 1253
    .line 1254
    invoke-virtual {v7, v6, v5}, LRe/j;->o(Ljava/lang/String;Z)LRe/A1;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v6

    .line 1258
    const-string v8, "google_analytics_default_allow_analytics_storage"

    .line 1259
    .line 1260
    invoke-virtual {v7, v8, v5}, LRe/j;->o(Ljava/lang/String;Z)LRe/A1;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v8

    .line 1264
    sget-object v9, LRe/A1;->zza:LRe/A1;

    .line 1265
    .line 1266
    const/16 v13, 0x64

    .line 1267
    .line 1268
    const-string v14, "consent_source"

    .line 1269
    .line 1270
    const-class v15, LRe/y1$a;

    .line 1271
    .line 1272
    move-wide/from16 v18, v11

    .line 1273
    .line 1274
    const/16 v11, -0xa

    .line 1275
    .line 1276
    iget-object v5, v2, LRe/R0;->M:LRe/I1;

    .line 1277
    .line 1278
    if-ne v6, v9, :cond_29

    .line 1279
    .line 1280
    if-eq v8, v9, :cond_2a

    .line 1281
    .line 1282
    :cond_29
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v12

    .line 1286
    invoke-interface {v12, v14, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1287
    .line 1288
    .line 1289
    move-result v12

    .line 1290
    invoke-static {v11, v12}, LRe/y1;->h(II)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v12

    .line 1294
    if-eqz v12, :cond_2a

    .line 1295
    .line 1296
    new-instance v12, Ljava/util/EnumMap;

    .line 1297
    .line 1298
    invoke-direct {v12, v15}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 1299
    .line 1300
    .line 1301
    sget-object v13, LRe/y1$a;->zza:LRe/y1$a;

    .line 1302
    .line 1303
    invoke-virtual {v12, v13, v6}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1304
    .line 1305
    .line 1306
    sget-object v6, LRe/y1$a;->zzb:LRe/y1$a;

    .line 1307
    .line 1308
    invoke-virtual {v12, v6, v8}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1309
    .line 1310
    .line 1311
    new-instance v6, LRe/y1;

    .line 1312
    .line 1313
    invoke-direct {v6, v12, v11}, LRe/y1;-><init>(Ljava/util/EnumMap;I)V

    .line 1314
    .line 1315
    .line 1316
    const/4 v8, 0x0

    .line 1317
    goto/16 :goto_22

    .line 1318
    .line 1319
    :cond_2a
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v6

    .line 1323
    invoke-virtual {v6}, LRe/b0;->q()Ljava/lang/String;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v6

    .line 1327
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1328
    .line 1329
    .line 1330
    move-result v6

    .line 1331
    if-nez v6, :cond_2b

    .line 1332
    .line 1333
    iget v6, v3, LRe/y1;->b:I

    .line 1334
    .line 1335
    if-eqz v6, :cond_2c

    .line 1336
    .line 1337
    const/16 v8, 0x1e

    .line 1338
    .line 1339
    if-eq v6, v8, :cond_2c

    .line 1340
    .line 1341
    const/16 v12, 0xa

    .line 1342
    .line 1343
    if-eq v6, v12, :cond_2c

    .line 1344
    .line 1345
    if-eq v6, v8, :cond_2c

    .line 1346
    .line 1347
    if-eq v6, v8, :cond_2c

    .line 1348
    .line 1349
    const/16 v8, 0x28

    .line 1350
    .line 1351
    if-ne v6, v8, :cond_2b

    .line 1352
    .line 1353
    goto :goto_1f

    .line 1354
    :cond_2b
    const/4 v8, 0x0

    .line 1355
    goto :goto_20

    .line 1356
    :cond_2c
    :goto_1f
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1357
    .line 1358
    .line 1359
    new-instance v6, LRe/y1;

    .line 1360
    .line 1361
    invoke-direct {v6, v11}, LRe/y1;-><init>(I)V

    .line 1362
    .line 1363
    .line 1364
    const/4 v8, 0x0

    .line 1365
    invoke-virtual {v5, v6, v8}, LRe/I1;->t(LRe/y1;Z)V

    .line 1366
    .line 1367
    .line 1368
    goto :goto_21

    .line 1369
    :goto_20
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v6

    .line 1373
    invoke-virtual {v6}, LRe/b0;->q()Ljava/lang/String;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v6

    .line 1377
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1378
    .line 1379
    .line 1380
    move-result v6

    .line 1381
    if-eqz v6, :cond_2e

    .line 1382
    .line 1383
    if-eqz v1, :cond_2e

    .line 1384
    .line 1385
    iget-object v6, v1, Lcom/google/android/gms/internal/measurement/x0;->g:Landroid/os/Bundle;

    .line 1386
    .line 1387
    if-eqz v6, :cond_2e

    .line 1388
    .line 1389
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v12

    .line 1393
    invoke-interface {v12, v14, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1394
    .line 1395
    .line 1396
    move-result v12

    .line 1397
    const/16 v13, 0x1e

    .line 1398
    .line 1399
    invoke-static {v13, v12}, LRe/y1;->h(II)Z

    .line 1400
    .line 1401
    .line 1402
    move-result v12

    .line 1403
    if-eqz v12, :cond_2e

    .line 1404
    .line 1405
    invoke-static {v13, v6}, LRe/y1;->b(ILandroid/os/Bundle;)LRe/y1;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v6

    .line 1409
    iget-object v12, v6, LRe/y1;->a:Ljava/util/EnumMap;

    .line 1410
    .line 1411
    invoke-virtual {v12}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v12

    .line 1415
    invoke-interface {v12}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v12

    .line 1419
    :cond_2d
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 1420
    .line 1421
    .line 1422
    move-result v13

    .line 1423
    if-eqz v13, :cond_2e

    .line 1424
    .line 1425
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v13

    .line 1429
    check-cast v13, LRe/A1;

    .line 1430
    .line 1431
    sget-object v14, LRe/A1;->zza:LRe/A1;

    .line 1432
    .line 1433
    if-eq v13, v14, :cond_2d

    .line 1434
    .line 1435
    goto :goto_22

    .line 1436
    :cond_2e
    :goto_21
    const/4 v6, 0x0

    .line 1437
    :goto_22
    if-eqz v6, :cond_2f

    .line 1438
    .line 1439
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1440
    .line 1441
    .line 1442
    const/4 v3, 0x1

    .line 1443
    invoke-virtual {v5, v6, v3}, LRe/I1;->t(LRe/y1;Z)V

    .line 1444
    .line 1445
    .line 1446
    move-object v3, v6

    .line 1447
    :cond_2f
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1448
    .line 1449
    .line 1450
    invoke-virtual {v5, v3}, LRe/I1;->s(LRe/y1;)V

    .line 1451
    .line 1452
    .line 1453
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v3

    .line 1460
    const-string v6, "dma_consent_settings"

    .line 1461
    .line 1462
    const/4 v14, 0x0

    .line 1463
    invoke-interface {v3, v6, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v3

    .line 1467
    invoke-static {v3}, LRe/y;->b(Ljava/lang/String;)LRe/y;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v3

    .line 1471
    iget v3, v3, LRe/y;->a:I

    .line 1472
    .line 1473
    const-string v6, "google_analytics_default_allow_ad_personalization_signals"

    .line 1474
    .line 1475
    const/4 v12, 0x1

    .line 1476
    invoke-virtual {v7, v6, v12}, LRe/j;->o(Ljava/lang/String;Z)LRe/A1;

    .line 1477
    .line 1478
    .line 1479
    move-result-object v6

    .line 1480
    if-eq v6, v9, :cond_30

    .line 1481
    .line 1482
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1483
    .line 1484
    .line 1485
    const-string v13, "Default ad personalization consent from Manifest"

    .line 1486
    .line 1487
    iget-object v14, v0, LRe/m0;->H:LRe/o0;

    .line 1488
    .line 1489
    invoke-virtual {v14, v6, v13}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1490
    .line 1491
    .line 1492
    :cond_30
    const-string v6, "google_analytics_default_allow_ad_user_data"

    .line 1493
    .line 1494
    invoke-virtual {v7, v6, v12}, LRe/j;->o(Ljava/lang/String;Z)LRe/A1;

    .line 1495
    .line 1496
    .line 1497
    move-result-object v6

    .line 1498
    iget-object v12, v5, LRe/u1;->a:LRe/R0;

    .line 1499
    .line 1500
    if-eq v6, v9, :cond_32

    .line 1501
    .line 1502
    invoke-static {v11, v3}, LRe/y1;->h(II)Z

    .line 1503
    .line 1504
    .line 1505
    move-result v9

    .line 1506
    if-eqz v9, :cond_32

    .line 1507
    .line 1508
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1509
    .line 1510
    .line 1511
    new-instance v1, Ljava/util/EnumMap;

    .line 1512
    .line 1513
    invoke-direct {v1, v15}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 1514
    .line 1515
    .line 1516
    sget-object v3, LRe/y1$a;->zzc:LRe/y1$a;

    .line 1517
    .line 1518
    invoke-virtual {v1, v3, v6}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1519
    .line 1520
    .line 1521
    new-instance v3, LRe/y;

    .line 1522
    .line 1523
    const/4 v14, 0x0

    .line 1524
    invoke-direct {v3, v1, v11, v14, v14}, LRe/y;-><init>(Ljava/util/EnumMap;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 1525
    .line 1526
    .line 1527
    const/4 v1, 0x1

    .line 1528
    invoke-virtual {v5, v3, v1}, LRe/I1;->r(LRe/y;Z)V

    .line 1529
    .line 1530
    .line 1531
    :cond_31
    :goto_23
    move-object v1, v5

    .line 1532
    move/from16 v25, v8

    .line 1533
    .line 1534
    goto/16 :goto_24

    .line 1535
    .line 1536
    :cond_32
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v6

    .line 1540
    invoke-virtual {v6}, LRe/b0;->q()Ljava/lang/String;

    .line 1541
    .line 1542
    .line 1543
    move-result-object v6

    .line 1544
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1545
    .line 1546
    .line 1547
    move-result v6

    .line 1548
    if-nez v6, :cond_34

    .line 1549
    .line 1550
    if-eqz v3, :cond_33

    .line 1551
    .line 1552
    const/16 v13, 0x1e

    .line 1553
    .line 1554
    if-ne v3, v13, :cond_34

    .line 1555
    .line 1556
    :cond_33
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1557
    .line 1558
    .line 1559
    new-instance v1, LRe/y;

    .line 1560
    .line 1561
    const/4 v14, 0x0

    .line 1562
    invoke-direct {v1, v14, v11, v14, v14}, LRe/y;-><init>(Ljava/lang/Boolean;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 1563
    .line 1564
    .line 1565
    const/4 v3, 0x1

    .line 1566
    invoke-virtual {v5, v1, v3}, LRe/I1;->r(LRe/y;Z)V

    .line 1567
    .line 1568
    .line 1569
    goto :goto_23

    .line 1570
    :cond_34
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v6

    .line 1574
    invoke-virtual {v6}, LRe/b0;->q()Ljava/lang/String;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v6

    .line 1578
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1579
    .line 1580
    .line 1581
    move-result v6

    .line 1582
    if-eqz v6, :cond_36

    .line 1583
    .line 1584
    if-eqz v1, :cond_36

    .line 1585
    .line 1586
    iget-object v6, v1, Lcom/google/android/gms/internal/measurement/x0;->g:Landroid/os/Bundle;

    .line 1587
    .line 1588
    if-eqz v6, :cond_36

    .line 1589
    .line 1590
    const/16 v13, 0x1e

    .line 1591
    .line 1592
    invoke-static {v13, v3}, LRe/y1;->h(II)Z

    .line 1593
    .line 1594
    .line 1595
    move-result v3

    .line 1596
    if-eqz v3, :cond_36

    .line 1597
    .line 1598
    invoke-static {v13, v6}, LRe/y;->a(ILandroid/os/Bundle;)LRe/y;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v3

    .line 1602
    iget-object v6, v3, LRe/y;->e:Ljava/util/EnumMap;

    .line 1603
    .line 1604
    invoke-virtual {v6}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v6

    .line 1608
    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v6

    .line 1612
    :cond_35
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1613
    .line 1614
    .line 1615
    move-result v9

    .line 1616
    if-eqz v9, :cond_36

    .line 1617
    .line 1618
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1619
    .line 1620
    .line 1621
    move-result-object v9

    .line 1622
    check-cast v9, LRe/A1;

    .line 1623
    .line 1624
    sget-object v11, LRe/A1;->zza:LRe/A1;

    .line 1625
    .line 1626
    if-eq v9, v11, :cond_35

    .line 1627
    .line 1628
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1629
    .line 1630
    .line 1631
    const/4 v6, 0x1

    .line 1632
    invoke-virtual {v5, v3, v6}, LRe/I1;->r(LRe/y;Z)V

    .line 1633
    .line 1634
    .line 1635
    :cond_36
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1636
    .line 1637
    .line 1638
    move-result-object v3

    .line 1639
    invoke-virtual {v3}, LRe/b0;->q()Ljava/lang/String;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v3

    .line 1643
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1644
    .line 1645
    .line 1646
    move-result v3

    .line 1647
    if-eqz v3, :cond_31

    .line 1648
    .line 1649
    if-eqz v1, :cond_31

    .line 1650
    .line 1651
    iget-object v3, v1, Lcom/google/android/gms/internal/measurement/x0;->g:Landroid/os/Bundle;

    .line 1652
    .line 1653
    if-eqz v3, :cond_31

    .line 1654
    .line 1655
    iget-object v6, v10, LRe/x0;->H:LRe/A0;

    .line 1656
    .line 1657
    invoke-virtual {v6}, LRe/A0;->a()Ljava/lang/String;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v6

    .line 1661
    if-nez v6, :cond_31

    .line 1662
    .line 1663
    invoke-static {v3}, LRe/y;->c(Landroid/os/Bundle;)Ljava/lang/Boolean;

    .line 1664
    .line 1665
    .line 1666
    move-result-object v3

    .line 1667
    if-eqz v3, :cond_31

    .line 1668
    .line 1669
    invoke-static {v5}, LRe/R0;->e(LRe/j0;)V

    .line 1670
    .line 1671
    .line 1672
    invoke-virtual {v3}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v24

    .line 1676
    iget-object v3, v12, LRe/R0;->H:Lse/a;

    .line 1677
    .line 1678
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1679
    .line 1680
    .line 1681
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1682
    .line 1683
    .line 1684
    move-result-wide v26

    .line 1685
    iget-object v1, v1, Lcom/google/android/gms/internal/measurement/x0;->e:Ljava/lang/String;

    .line 1686
    .line 1687
    const-string v23, "allow_personalized_ads"

    .line 1688
    .line 1689
    move-object/from16 v22, v1

    .line 1690
    .line 1691
    move-object/from16 v21, v5

    .line 1692
    .line 1693
    move/from16 v25, v8

    .line 1694
    .line 1695
    invoke-virtual/range {v21 .. v27}, LRe/I1;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 1696
    .line 1697
    .line 1698
    move-object/from16 v1, v21

    .line 1699
    .line 1700
    :goto_24
    const-string v3, "google_analytics_tcf_data_enabled"

    .line 1701
    .line 1702
    invoke-virtual {v7, v3}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v3

    .line 1706
    if-nez v3, :cond_37

    .line 1707
    .line 1708
    const/4 v3, 0x1

    .line 1709
    goto :goto_25

    .line 1710
    :cond_37
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1711
    .line 1712
    .line 1713
    move-result v3

    .line 1714
    :goto_25
    if-eqz v3, :cond_39

    .line 1715
    .line 1716
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1717
    .line 1718
    .line 1719
    const-string v3, "TCF client enabled."

    .line 1720
    .line 1721
    iget-object v5, v0, LRe/m0;->y:LRe/o0;

    .line 1722
    .line 1723
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1724
    .line 1725
    .line 1726
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 1727
    .line 1728
    .line 1729
    invoke-virtual {v1}, LRe/O;->g()V

    .line 1730
    .line 1731
    .line 1732
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 1733
    .line 1734
    .line 1735
    move-result-object v3

    .line 1736
    const-string v5, "Register tcfPrefChangeListener."

    .line 1737
    .line 1738
    iget-object v3, v3, LRe/m0;->y:LRe/o0;

    .line 1739
    .line 1740
    invoke-virtual {v3, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1741
    .line 1742
    .line 1743
    iget-object v3, v1, LRe/I1;->W:LRe/U1;

    .line 1744
    .line 1745
    if-nez v3, :cond_38

    .line 1746
    .line 1747
    new-instance v3, LRe/d2;

    .line 1748
    .line 1749
    invoke-direct {v3, v1, v12}, LRe/d2;-><init>(LRe/I1;LRe/w1;)V

    .line 1750
    .line 1751
    .line 1752
    iput-object v3, v1, LRe/I1;->X:LRe/d2;

    .line 1753
    .line 1754
    new-instance v3, LRe/U1;

    .line 1755
    .line 1756
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 1757
    .line 1758
    .line 1759
    iput-object v1, v3, LRe/U1;->a:LRe/I1;

    .line 1760
    .line 1761
    iput-object v3, v1, LRe/I1;->W:LRe/U1;

    .line 1762
    .line 1763
    :cond_38
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 1764
    .line 1765
    .line 1766
    move-result-object v3

    .line 1767
    invoke-virtual {v3}, LRe/x0;->p()Landroid/content/SharedPreferences;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v3

    .line 1771
    iget-object v5, v1, LRe/I1;->W:LRe/U1;

    .line 1772
    .line 1773
    invoke-interface {v3, v5}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 1774
    .line 1775
    .line 1776
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 1777
    .line 1778
    .line 1779
    invoke-virtual {v1}, LRe/I1;->G()V

    .line 1780
    .line 1781
    .line 1782
    :cond_39
    iget-object v3, v10, LRe/x0;->g:LRe/y0;

    .line 1783
    .line 1784
    invoke-virtual {v3}, LRe/y0;->a()J

    .line 1785
    .line 1786
    .line 1787
    move-result-wide v5

    .line 1788
    cmp-long v5, v5, v16

    .line 1789
    .line 1790
    iget-wide v8, v2, LRe/R0;->i0:J

    .line 1791
    .line 1792
    if-nez v5, :cond_3a

    .line 1793
    .line 1794
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1795
    .line 1796
    .line 1797
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1798
    .line 1799
    .line 1800
    move-result-object v5

    .line 1801
    iget-object v6, v0, LRe/m0;->H:LRe/o0;

    .line 1802
    .line 1803
    const-string v11, "Persisting first open"

    .line 1804
    .line 1805
    invoke-virtual {v6, v5, v11}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1806
    .line 1807
    .line 1808
    invoke-virtual {v3, v8, v9}, LRe/y0;->b(J)V

    .line 1809
    .line 1810
    .line 1811
    :cond_3a
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 1812
    .line 1813
    .line 1814
    iget-object v5, v1, LRe/I1;->T:LRe/t4;

    .line 1815
    .line 1816
    invoke-virtual {v5}, LRe/t4;->b()Z

    .line 1817
    .line 1818
    .line 1819
    move-result v6

    .line 1820
    if-eqz v6, :cond_3b

    .line 1821
    .line 1822
    invoke-virtual {v5}, LRe/t4;->c()Z

    .line 1823
    .line 1824
    .line 1825
    move-result v6

    .line 1826
    if-eqz v6, :cond_3b

    .line 1827
    .line 1828
    iget-object v5, v5, LRe/t4;->a:LRe/R0;

    .line 1829
    .line 1830
    iget-object v5, v5, LRe/R0;->h:LRe/x0;

    .line 1831
    .line 1832
    invoke-static {v5}, LRe/R0;->g(LRe/u1;)V

    .line 1833
    .line 1834
    .line 1835
    iget-object v5, v5, LRe/x0;->Z:LRe/A0;

    .line 1836
    .line 1837
    const/4 v14, 0x0

    .line 1838
    invoke-virtual {v5, v14}, LRe/A0;->b(Ljava/lang/String;)V

    .line 1839
    .line 1840
    .line 1841
    :cond_3b
    invoke-virtual {v2}, LRe/R0;->l()Z

    .line 1842
    .line 1843
    .line 1844
    move-result v5

    .line 1845
    if-nez v5, :cond_41

    .line 1846
    .line 1847
    invoke-virtual {v2}, LRe/R0;->i()Z

    .line 1848
    .line 1849
    .line 1850
    move-result v3

    .line 1851
    if-eqz v3, :cond_40

    .line 1852
    .line 1853
    invoke-static {v4}, LRe/R0;->g(LRe/u1;)V

    .line 1854
    .line 1855
    .line 1856
    const-string v3, "android.permission.INTERNET"

    .line 1857
    .line 1858
    invoke-virtual {v4, v3}, LRe/o4;->l0(Ljava/lang/String;)Z

    .line 1859
    .line 1860
    .line 1861
    move-result v3

    .line 1862
    if-nez v3, :cond_3c

    .line 1863
    .line 1864
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1865
    .line 1866
    .line 1867
    const-string v3, "App is missing INTERNET permission"

    .line 1868
    .line 1869
    iget-object v5, v0, LRe/m0;->f:LRe/o0;

    .line 1870
    .line 1871
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1872
    .line 1873
    .line 1874
    :cond_3c
    const-string v3, "android.permission.ACCESS_NETWORK_STATE"

    .line 1875
    .line 1876
    invoke-virtual {v4, v3}, LRe/o4;->l0(Ljava/lang/String;)Z

    .line 1877
    .line 1878
    .line 1879
    move-result v3

    .line 1880
    if-nez v3, :cond_3d

    .line 1881
    .line 1882
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1883
    .line 1884
    .line 1885
    const-string v3, "App is missing ACCESS_NETWORK_STATE permission"

    .line 1886
    .line 1887
    iget-object v5, v0, LRe/m0;->f:LRe/o0;

    .line 1888
    .line 1889
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1890
    .line 1891
    .line 1892
    :cond_3d
    iget-object v3, v2, LRe/R0;->a:Landroid/content/Context;

    .line 1893
    .line 1894
    invoke-static {v3}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v5

    .line 1898
    invoke-virtual {v5}, Lue/b;->c()Z

    .line 1899
    .line 1900
    .line 1901
    move-result v5

    .line 1902
    if-nez v5, :cond_3f

    .line 1903
    .line 1904
    invoke-virtual {v7}, LRe/j;->u()Z

    .line 1905
    .line 1906
    .line 1907
    move-result v5

    .line 1908
    if-nez v5, :cond_3f

    .line 1909
    .line 1910
    invoke-static {v3}, LRe/o4;->R(Landroid/content/Context;)Z

    .line 1911
    .line 1912
    .line 1913
    move-result v5

    .line 1914
    if-nez v5, :cond_3e

    .line 1915
    .line 1916
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1917
    .line 1918
    .line 1919
    const-string v5, "AppMeasurementReceiver not registered/enabled"

    .line 1920
    .line 1921
    iget-object v8, v0, LRe/m0;->f:LRe/o0;

    .line 1922
    .line 1923
    invoke-virtual {v8, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1924
    .line 1925
    .line 1926
    :cond_3e
    invoke-static {v3}, LRe/o4;->e0(Landroid/content/Context;)Z

    .line 1927
    .line 1928
    .line 1929
    move-result v3

    .line 1930
    if-nez v3, :cond_3f

    .line 1931
    .line 1932
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1933
    .line 1934
    .line 1935
    const-string v3, "AppMeasurementService not registered/enabled"

    .line 1936
    .line 1937
    iget-object v5, v0, LRe/m0;->f:LRe/o0;

    .line 1938
    .line 1939
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1940
    .line 1941
    .line 1942
    :cond_3f
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 1943
    .line 1944
    .line 1945
    const-string v3, "Uploading is not possible. App measurement disabled"

    .line 1946
    .line 1947
    iget-object v5, v0, LRe/m0;->f:LRe/o0;

    .line 1948
    .line 1949
    invoke-virtual {v5, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1950
    .line 1951
    .line 1952
    :cond_40
    move-object v6, v7

    .line 1953
    move-object/from16 v17, v12

    .line 1954
    .line 1955
    goto/16 :goto_2e

    .line 1956
    .line 1957
    :cond_41
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1958
    .line 1959
    .line 1960
    move-result-object v5

    .line 1961
    invoke-virtual {v5}, LRe/b0;->q()Ljava/lang/String;

    .line 1962
    .line 1963
    .line 1964
    move-result-object v5

    .line 1965
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1966
    .line 1967
    .line 1968
    move-result v5

    .line 1969
    iget-object v11, v10, LRe/x0;->h:LRe/A0;

    .line 1970
    .line 1971
    if-eqz v5, :cond_43

    .line 1972
    .line 1973
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1974
    .line 1975
    .line 1976
    move-result-object v5

    .line 1977
    invoke-virtual {v5}, LRe/j0;->n()V

    .line 1978
    .line 1979
    .line 1980
    iget-object v5, v5, LRe/b0;->H:Ljava/lang/String;

    .line 1981
    .line 1982
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1983
    .line 1984
    .line 1985
    move-result v5

    .line 1986
    if-nez v5, :cond_42

    .line 1987
    .line 1988
    goto :goto_26

    .line 1989
    :cond_42
    move-object/from16 v20, v7

    .line 1990
    .line 1991
    move-object/from16 v17, v12

    .line 1992
    .line 1993
    goto/16 :goto_28

    .line 1994
    .line 1995
    :cond_43
    :goto_26
    invoke-virtual {v2}, LRe/R0;->t()V

    .line 1996
    .line 1997
    .line 1998
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 1999
    .line 2000
    .line 2001
    move-result-object v5

    .line 2002
    invoke-virtual {v5}, LRe/b0;->q()Ljava/lang/String;

    .line 2003
    .line 2004
    .line 2005
    move-result-object v5

    .line 2006
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2007
    .line 2008
    .line 2009
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2010
    .line 2011
    .line 2012
    move-result-object v13

    .line 2013
    const-string v14, "gmp_app_id"

    .line 2014
    .line 2015
    const/4 v15, 0x0

    .line 2016
    invoke-interface {v13, v14, v15}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2017
    .line 2018
    .line 2019
    move-result-object v13

    .line 2020
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 2021
    .line 2022
    .line 2023
    move-result-object v6

    .line 2024
    invoke-virtual {v6}, LRe/j0;->n()V

    .line 2025
    .line 2026
    .line 2027
    iget-object v6, v6, LRe/b0;->H:Ljava/lang/String;

    .line 2028
    .line 2029
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2030
    .line 2031
    .line 2032
    move-object/from16 v17, v12

    .line 2033
    .line 2034
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v12

    .line 2038
    move-object/from16 v20, v7

    .line 2039
    .line 2040
    const-string v7, "admob_app_id"

    .line 2041
    .line 2042
    invoke-interface {v12, v7, v15}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2043
    .line 2044
    .line 2045
    move-result-object v12

    .line 2046
    invoke-static {v5, v13, v6, v12}, LRe/o4;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 2047
    .line 2048
    .line 2049
    move-result v5

    .line 2050
    if-eqz v5, :cond_46

    .line 2051
    .line 2052
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 2053
    .line 2054
    .line 2055
    const-string v5, "Rechecking which service to use due to a GMP App Id change"

    .line 2056
    .line 2057
    iget-object v6, v0, LRe/m0;->x:LRe/o0;

    .line 2058
    .line 2059
    invoke-virtual {v6, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 2060
    .line 2061
    .line 2062
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2063
    .line 2064
    .line 2065
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2066
    .line 2067
    .line 2068
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2069
    .line 2070
    .line 2071
    move-result-object v5

    .line 2072
    const-string v6, "measurement_enabled"

    .line 2073
    .line 2074
    invoke-interface {v5, v6}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 2075
    .line 2076
    .line 2077
    move-result v5

    .line 2078
    if-eqz v5, :cond_44

    .line 2079
    .line 2080
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2081
    .line 2082
    .line 2083
    move-result-object v5

    .line 2084
    const/4 v12, 0x1

    .line 2085
    invoke-interface {v5, v6, v12}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 2086
    .line 2087
    .line 2088
    move-result v5

    .line 2089
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2090
    .line 2091
    .line 2092
    move-result-object v5

    .line 2093
    goto :goto_27

    .line 2094
    :cond_44
    const/4 v5, 0x0

    .line 2095
    :goto_27
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v12

    .line 2099
    invoke-interface {v12}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2100
    .line 2101
    .line 2102
    move-result-object v12

    .line 2103
    invoke-interface {v12}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 2104
    .line 2105
    .line 2106
    invoke-interface {v12}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2107
    .line 2108
    .line 2109
    if-eqz v5, :cond_45

    .line 2110
    .line 2111
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2112
    .line 2113
    .line 2114
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2115
    .line 2116
    .line 2117
    move-result-object v12

    .line 2118
    invoke-interface {v12}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v12

    .line 2122
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2123
    .line 2124
    .line 2125
    move-result v5

    .line 2126
    invoke-interface {v12, v6, v5}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 2127
    .line 2128
    .line 2129
    invoke-interface {v12}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2130
    .line 2131
    .line 2132
    :cond_45
    invoke-virtual {v2}, LRe/R0;->p()LRe/e0;

    .line 2133
    .line 2134
    .line 2135
    move-result-object v5

    .line 2136
    invoke-virtual {v5}, LRe/e0;->r()V

    .line 2137
    .line 2138
    .line 2139
    iget-object v5, v2, LRe/R0;->W:LRe/K2;

    .line 2140
    .line 2141
    invoke-virtual {v5}, LRe/K2;->v()V

    .line 2142
    .line 2143
    .line 2144
    iget-object v5, v2, LRe/R0;->W:LRe/K2;

    .line 2145
    .line 2146
    invoke-virtual {v5}, LRe/K2;->u()V

    .line 2147
    .line 2148
    .line 2149
    invoke-virtual {v3, v8, v9}, LRe/y0;->b(J)V

    .line 2150
    .line 2151
    .line 2152
    const/4 v15, 0x0

    .line 2153
    invoke-virtual {v11, v15}, LRe/A0;->b(Ljava/lang/String;)V

    .line 2154
    .line 2155
    .line 2156
    :cond_46
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 2157
    .line 2158
    .line 2159
    move-result-object v3

    .line 2160
    invoke-virtual {v3}, LRe/b0;->q()Ljava/lang/String;

    .line 2161
    .line 2162
    .line 2163
    move-result-object v3

    .line 2164
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2165
    .line 2166
    .line 2167
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2168
    .line 2169
    .line 2170
    move-result-object v5

    .line 2171
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2172
    .line 2173
    .line 2174
    move-result-object v5

    .line 2175
    invoke-interface {v5, v14, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 2176
    .line 2177
    .line 2178
    invoke-interface {v5}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2179
    .line 2180
    .line 2181
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 2182
    .line 2183
    .line 2184
    move-result-object v3

    .line 2185
    invoke-virtual {v3}, LRe/j0;->n()V

    .line 2186
    .line 2187
    .line 2188
    iget-object v3, v3, LRe/b0;->H:Ljava/lang/String;

    .line 2189
    .line 2190
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 2191
    .line 2192
    .line 2193
    invoke-virtual {v10}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 2194
    .line 2195
    .line 2196
    move-result-object v5

    .line 2197
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2198
    .line 2199
    .line 2200
    move-result-object v5

    .line 2201
    invoke-interface {v5, v7, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 2202
    .line 2203
    .line 2204
    invoke-interface {v5}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2205
    .line 2206
    .line 2207
    :goto_28
    invoke-virtual {v10}, LRe/x0;->s()LRe/y1;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v3

    .line 2211
    sget-object v5, LRe/y1$a;->zzb:LRe/y1$a;

    .line 2212
    .line 2213
    invoke-virtual {v3, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 2214
    .line 2215
    .line 2216
    move-result v3

    .line 2217
    if-nez v3, :cond_47

    .line 2218
    .line 2219
    const/4 v14, 0x0

    .line 2220
    invoke-virtual {v11, v14}, LRe/A0;->b(Ljava/lang/String;)V

    .line 2221
    .line 2222
    .line 2223
    :cond_47
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 2224
    .line 2225
    .line 2226
    invoke-virtual {v11}, LRe/A0;->a()Ljava/lang/String;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v3

    .line 2230
    invoke-virtual {v1, v3}, LRe/I1;->J(Ljava/lang/String;)V

    .line 2231
    .line 2232
    .line 2233
    invoke-static {v4}, LRe/R0;->g(LRe/u1;)V

    .line 2234
    .line 2235
    .line 2236
    :try_start_c
    iget-object v3, v4, LRe/u1;->a:LRe/R0;

    .line 2237
    .line 2238
    iget-object v3, v3, LRe/R0;->a:Landroid/content/Context;

    .line 2239
    .line 2240
    invoke-virtual {v3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 2241
    .line 2242
    .line 2243
    move-result-object v3

    .line 2244
    const-string v5, "com.google.firebase.remoteconfig.FirebaseRemoteConfig"

    .line 2245
    .line 2246
    invoke-virtual {v3, v5}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_c
    .catch Ljava/lang/ClassNotFoundException; {:try_start_c .. :try_end_c} :catch_8

    .line 2247
    .line 2248
    .line 2249
    goto :goto_29

    .line 2250
    :catch_8
    iget-object v3, v10, LRe/x0;->Y:LRe/A0;

    .line 2251
    .line 2252
    invoke-virtual {v3}, LRe/A0;->a()Ljava/lang/String;

    .line 2253
    .line 2254
    .line 2255
    move-result-object v5

    .line 2256
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2257
    .line 2258
    .line 2259
    move-result v5

    .line 2260
    if-nez v5, :cond_48

    .line 2261
    .line 2262
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 2263
    .line 2264
    .line 2265
    const-string v5, "Remote config removed with active feature rollouts"

    .line 2266
    .line 2267
    iget-object v6, v0, LRe/m0;->j:LRe/o0;

    .line 2268
    .line 2269
    invoke-virtual {v6, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 2270
    .line 2271
    .line 2272
    const/4 v14, 0x0

    .line 2273
    invoke-virtual {v3, v14}, LRe/A0;->b(Ljava/lang/String;)V

    .line 2274
    .line 2275
    .line 2276
    :cond_48
    :goto_29
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 2277
    .line 2278
    .line 2279
    move-result-object v3

    .line 2280
    invoke-virtual {v3}, LRe/b0;->q()Ljava/lang/String;

    .line 2281
    .line 2282
    .line 2283
    move-result-object v3

    .line 2284
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2285
    .line 2286
    .line 2287
    move-result v3

    .line 2288
    if-eqz v3, :cond_4a

    .line 2289
    .line 2290
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 2291
    .line 2292
    .line 2293
    move-result-object v3

    .line 2294
    invoke-virtual {v3}, LRe/j0;->n()V

    .line 2295
    .line 2296
    .line 2297
    iget-object v3, v3, LRe/b0;->H:Ljava/lang/String;

    .line 2298
    .line 2299
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2300
    .line 2301
    .line 2302
    move-result v3

    .line 2303
    if-nez v3, :cond_49

    .line 2304
    .line 2305
    goto :goto_2a

    .line 2306
    :cond_49
    move-object/from16 v6, v20

    .line 2307
    .line 2308
    goto :goto_2e

    .line 2309
    :cond_4a
    :goto_2a
    invoke-virtual {v2}, LRe/R0;->i()Z

    .line 2310
    .line 2311
    .line 2312
    move-result v3

    .line 2313
    iget-object v5, v10, LRe/x0;->c:Landroid/content/SharedPreferences;

    .line 2314
    .line 2315
    if-nez v5, :cond_4b

    .line 2316
    .line 2317
    move/from16 v5, v25

    .line 2318
    .line 2319
    goto :goto_2b

    .line 2320
    :cond_4b
    const-string v6, "deferred_analytics_collection"

    .line 2321
    .line 2322
    invoke-interface {v5, v6}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 2323
    .line 2324
    .line 2325
    move-result v5

    .line 2326
    :goto_2b
    if-nez v5, :cond_4d

    .line 2327
    .line 2328
    const-string v5, "firebase_analytics_collection_deactivated"

    .line 2329
    .line 2330
    move-object/from16 v6, v20

    .line 2331
    .line 2332
    invoke-virtual {v6, v5}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 2333
    .line 2334
    .line 2335
    move-result-object v5

    .line 2336
    if-eqz v5, :cond_4c

    .line 2337
    .line 2338
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2339
    .line 2340
    .line 2341
    move-result v5

    .line 2342
    if-eqz v5, :cond_4c

    .line 2343
    .line 2344
    const/4 v5, 0x1

    .line 2345
    goto :goto_2c

    .line 2346
    :cond_4c
    const/4 v5, 0x0

    .line 2347
    :goto_2c
    if-nez v5, :cond_4e

    .line 2348
    .line 2349
    xor-int/lit8 v5, v3, 0x1

    .line 2350
    .line 2351
    invoke-virtual {v10, v5}, LRe/x0;->o(Z)V

    .line 2352
    .line 2353
    .line 2354
    goto :goto_2d

    .line 2355
    :cond_4d
    move-object/from16 v6, v20

    .line 2356
    .line 2357
    :cond_4e
    :goto_2d
    if-eqz v3, :cond_4f

    .line 2358
    .line 2359
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 2360
    .line 2361
    .line 2362
    invoke-virtual {v1}, LRe/I1;->D()V

    .line 2363
    .line 2364
    .line 2365
    :cond_4f
    iget-object v3, v2, LRe/R0;->l:LRe/B3;

    .line 2366
    .line 2367
    invoke-static {v3}, LRe/R0;->e(LRe/j0;)V

    .line 2368
    .line 2369
    .line 2370
    iget-object v3, v3, LRe/B3;->e:LRe/J3;

    .line 2371
    .line 2372
    invoke-virtual {v3}, LRe/J3;->a()V

    .line 2373
    .line 2374
    .line 2375
    invoke-virtual {v2}, LRe/R0;->s()LRe/K2;

    .line 2376
    .line 2377
    .line 2378
    move-result-object v3

    .line 2379
    new-instance v5, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2380
    .line 2381
    invoke-direct {v5}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2382
    .line 2383
    .line 2384
    invoke-virtual {v3, v5}, LRe/K2;->s(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 2385
    .line 2386
    .line 2387
    invoke-virtual {v2}, LRe/R0;->s()LRe/K2;

    .line 2388
    .line 2389
    .line 2390
    move-result-object v3

    .line 2391
    iget-object v5, v10, LRe/x0;->b0:LRe/z0;

    .line 2392
    .line 2393
    invoke-virtual {v5}, LRe/z0;->a()Landroid/os/Bundle;

    .line 2394
    .line 2395
    .line 2396
    move-result-object v5

    .line 2397
    invoke-virtual {v3, v5}, LRe/K2;->r(Landroid/os/Bundle;)V

    .line 2398
    .line 2399
    .line 2400
    :goto_2e
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 2401
    .line 2402
    .line 2403
    sget-object v3, LRe/I;->V0:LRe/S;

    .line 2404
    .line 2405
    const/4 v14, 0x0

    .line 2406
    invoke-virtual {v6, v14, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2407
    .line 2408
    .line 2409
    move-result v3

    .line 2410
    if-eqz v3, :cond_53

    .line 2411
    .line 2412
    invoke-static {v4}, LRe/R0;->g(LRe/u1;)V

    .line 2413
    .line 2414
    .line 2415
    invoke-virtual {v4}, LRe/u1;->g()V

    .line 2416
    .line 2417
    .line 2418
    invoke-virtual {v4}, LRe/o4;->q0()J

    .line 2419
    .line 2420
    .line 2421
    move-result-wide v3

    .line 2422
    cmp-long v3, v3, v18

    .line 2423
    .line 2424
    if-nez v3, :cond_50

    .line 2425
    .line 2426
    const/4 v3, 0x1

    .line 2427
    goto :goto_2f

    .line 2428
    :cond_50
    const/4 v3, 0x0

    .line 2429
    :goto_2f
    if-eqz v3, :cond_53

    .line 2430
    .line 2431
    sget-object v3, LRe/I;->v0:LRe/S;

    .line 2432
    .line 2433
    const/4 v14, 0x0

    .line 2434
    invoke-virtual {v3, v14}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2435
    .line 2436
    .line 2437
    move-result-object v3

    .line 2438
    check-cast v3, Ljava/lang/Integer;

    .line 2439
    .line 2440
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 2441
    .line 2442
    .line 2443
    move-result v3

    .line 2444
    int-to-long v3, v3

    .line 2445
    const-wide/16 v5, 0x3e8

    .line 2446
    .line 2447
    mul-long/2addr v3, v5

    .line 2448
    new-instance v5, Ljava/util/Random;

    .line 2449
    .line 2450
    invoke-direct {v5}, Ljava/util/Random;-><init>()V

    .line 2451
    .line 2452
    .line 2453
    const/16 v6, 0x1388

    .line 2454
    .line 2455
    invoke-virtual {v5, v6}, Ljava/util/Random;->nextInt(I)I

    .line 2456
    .line 2457
    .line 2458
    move-result v5

    .line 2459
    int-to-long v5, v5

    .line 2460
    add-long/2addr v3, v5

    .line 2461
    iget-object v2, v2, LRe/R0;->H:Lse/a;

    .line 2462
    .line 2463
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2464
    .line 2465
    .line 2466
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2467
    .line 2468
    .line 2469
    move-result-wide v5

    .line 2470
    sub-long/2addr v3, v5

    .line 2471
    const-wide/16 v5, 0x1f4

    .line 2472
    .line 2473
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 2474
    .line 2475
    .line 2476
    move-result-wide v2

    .line 2477
    cmp-long v4, v2, v5

    .line 2478
    .line 2479
    if-lez v4, :cond_51

    .line 2480
    .line 2481
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 2482
    .line 2483
    .line 2484
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2485
    .line 2486
    .line 2487
    move-result-object v4

    .line 2488
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 2489
    .line 2490
    const-string v5, "Waiting to fetch trigger URIs until some time after boot. Delay in millis"

    .line 2491
    .line 2492
    invoke-virtual {v0, v4, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2493
    .line 2494
    .line 2495
    :cond_51
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 2496
    .line 2497
    .line 2498
    invoke-virtual {v1}, LRe/O;->g()V

    .line 2499
    .line 2500
    .line 2501
    iget-object v0, v1, LRe/I1;->x:LRe/W1;

    .line 2502
    .line 2503
    if-nez v0, :cond_52

    .line 2504
    .line 2505
    new-instance v0, LRe/W1;

    .line 2506
    .line 2507
    move-object/from16 v4, v17

    .line 2508
    .line 2509
    invoke-direct {v0, v1, v4}, LRe/W1;-><init>(LRe/I1;LRe/w1;)V

    .line 2510
    .line 2511
    .line 2512
    iput-object v0, v1, LRe/I1;->x:LRe/W1;

    .line 2513
    .line 2514
    :cond_52
    iget-object v0, v1, LRe/I1;->x:LRe/W1;

    .line 2515
    .line 2516
    invoke-virtual {v0, v2, v3}, LRe/v;->b(J)V

    .line 2517
    .line 2518
    .line 2519
    :cond_53
    iget-object v0, v10, LRe/x0;->M:LRe/w0;

    .line 2520
    .line 2521
    const/4 v3, 0x1

    .line 2522
    invoke-virtual {v0, v3}, LRe/w0;->a(Z)V

    .line 2523
    .line 2524
    .line 2525
    return-void

    .line 2526
    :cond_54
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2527
    .line 2528
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2529
    .line 2530
    .line 2531
    throw v0

    .line 2532
    :cond_55
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2533
    .line 2534
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2535
    .line 2536
    .line 2537
    throw v0

    .line 2538
    :cond_56
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2539
    .line 2540
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2541
    .line 2542
    .line 2543
    throw v0

    .line 2544
    :cond_57
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2545
    .line 2546
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2547
    .line 2548
    .line 2549
    throw v0

    .line 2550
    nop

    .line 2551
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
