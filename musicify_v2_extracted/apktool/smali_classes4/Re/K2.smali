.class public final LRe/K2;
.super LRe/j0;
.source "MusicApp"


# instance fields
.field public final c:LRe/n3;

.field public d:LRe/U;

.field public volatile e:Ljava/lang/Boolean;

.field public final f:LRe/Q2;

.field public final g:LRe/L3;

.field public final h:Ljava/util/ArrayList;

.field public final j:LRe/c3;


# direct methods
.method public constructor <init>(LRe/R0;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LRe/j0;-><init>(LRe/R0;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LRe/K2;->h:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, LRe/L3;

    .line 12
    .line 13
    iget-object v1, p1, LRe/R0;->H:Lse/a;

    .line 14
    .line 15
    invoke-direct {v0, v1}, LRe/L3;-><init>(Lse/a;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LRe/K2;->g:LRe/L3;

    .line 19
    .line 20
    new-instance v0, LRe/n3;

    .line 21
    .line 22
    invoke-direct {v0, p0}, LRe/n3;-><init>(LRe/K2;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LRe/K2;->c:LRe/n3;

    .line 26
    .line 27
    new-instance v0, LRe/Q2;

    .line 28
    .line 29
    invoke-direct {v0, p0, p1}, LRe/Q2;-><init>(LRe/K2;LRe/R0;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LRe/K2;->f:LRe/Q2;

    .line 33
    .line 34
    new-instance v0, LRe/c3;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, LRe/c3;-><init>(LRe/K2;LRe/R0;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LRe/K2;->j:LRe/c3;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/K2;->g:LRe/L3;

    .line 5
    .line 6
    iget-object v1, v0, LRe/L3;->a:Lse/a;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    iput-wide v1, v0, LRe/L3;->b:J

    .line 16
    .line 17
    sget-object v0, LRe/I;->X:LRe/S;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Long;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iget-object p0, p0, LRe/K2;->f:LRe/Q2;

    .line 31
    .line 32
    invoke-virtual {p0, v0, v1}, LRe/v;->b(J)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final B(Z)LRe/k4;
    .locals 48

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/R0;->o()LRe/b0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz p1, :cond_8

    .line 11
    .line 12
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v3, v3, LRe/x0;->f:LRe/B0;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v0, v0, LRe/x0;->f:LRe/B0;

    .line 32
    .line 33
    iget-object v3, v0, LRe/B0;->e:LRe/x0;

    .line 34
    .line 35
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 39
    .line 40
    .line 41
    iget-object v5, v0, LRe/B0;->e:LRe/x0;

    .line 42
    .line 43
    invoke-virtual {v5}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    iget-object v6, v0, LRe/B0;->a:Ljava/lang/String;

    .line 48
    .line 49
    const-wide/16 v7, 0x0

    .line 50
    .line 51
    invoke-interface {v5, v6, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v5

    .line 55
    cmp-long v9, v5, v7

    .line 56
    .line 57
    if-nez v9, :cond_1

    .line 58
    .line 59
    invoke-virtual {v0}, LRe/B0;->a()V

    .line 60
    .line 61
    .line 62
    move-wide v5, v7

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v9, v3, LRe/u1;->a:LRe/R0;

    .line 65
    .line 66
    iget-object v9, v9, LRe/R0;->H:Lse/a;

    .line 67
    .line 68
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 72
    .line 73
    .line 74
    move-result-wide v9

    .line 75
    sub-long/2addr v5, v9

    .line 76
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    .line 77
    .line 78
    .line 79
    move-result-wide v5

    .line 80
    :goto_0
    iget-wide v9, v0, LRe/B0;->d:J

    .line 81
    .line 82
    cmp-long v11, v5, v9

    .line 83
    .line 84
    if-gez v11, :cond_2

    .line 85
    .line 86
    :goto_1
    move-object v0, v4

    .line 87
    goto :goto_3

    .line 88
    :cond_2
    const/4 v11, 0x1

    .line 89
    shl-long/2addr v9, v11

    .line 90
    cmp-long v5, v5, v9

    .line 91
    .line 92
    if-lez v5, :cond_3

    .line 93
    .line 94
    invoke-virtual {v0}, LRe/B0;->a()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    invoke-virtual {v3}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    iget-object v6, v0, LRe/B0;->c:Ljava/lang/String;

    .line 103
    .line 104
    invoke-interface {v5, v6, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {v3}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    iget-object v6, v0, LRe/B0;->b:Ljava/lang/String;

    .line 113
    .line 114
    invoke-interface {v3, v6, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 115
    .line 116
    .line 117
    move-result-wide v9

    .line 118
    invoke-virtual {v0}, LRe/B0;->a()V

    .line 119
    .line 120
    .line 121
    if-eqz v5, :cond_5

    .line 122
    .line 123
    cmp-long v0, v9, v7

    .line 124
    .line 125
    if-gtz v0, :cond_4

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_4
    new-instance v0, Landroid/util/Pair;

    .line 129
    .line 130
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-direct {v0, v5, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_5
    :goto_2
    sget-object v0, LRe/x0;->c0:Landroid/util/Pair;

    .line 139
    .line 140
    :goto_3
    if-eqz v0, :cond_7

    .line 141
    .line 142
    sget-object v3, LRe/x0;->c0:Landroid/util/Pair;

    .line 143
    .line 144
    if-ne v0, v3, :cond_6

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_6
    iget-object v3, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 148
    .line 149
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Ljava/lang/String;

    .line 156
    .line 157
    const-string v4, ":"

    .line 158
    .line 159
    invoke-static {v3, v4, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    :cond_7
    :goto_4
    move-object/from16 v16, v4

    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_8
    move-object/from16 v16, v2

    .line 167
    .line 168
    :goto_5
    invoke-virtual {v1}, LRe/O;->g()V

    .line 169
    .line 170
    .line 171
    new-instance v5, LRe/k4;

    .line 172
    .line 173
    invoke-virtual {v1}, LRe/b0;->p()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    invoke-virtual {v1}, LRe/b0;->q()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 182
    .line 183
    .line 184
    iget-object v8, v1, LRe/b0;->d:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 187
    .line 188
    .line 189
    iget v0, v1, LRe/b0;->e:I

    .line 190
    .line 191
    int-to-long v9, v0

    .line 192
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 193
    .line 194
    .line 195
    iget-object v0, v1, LRe/b0;->f:Ljava/lang/String;

    .line 196
    .line 197
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    iget-object v11, v1, LRe/b0;->f:Ljava/lang/String;

    .line 201
    .line 202
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, LRe/O;->g()V

    .line 206
    .line 207
    .line 208
    iget-wide v3, v1, LRe/b0;->h:J

    .line 209
    .line 210
    const-wide/16 v12, 0x0

    .line 211
    .line 212
    cmp-long v0, v3, v12

    .line 213
    .line 214
    const/4 v3, 0x0

    .line 215
    iget-object v4, v1, LRe/u1;->a:LRe/R0;

    .line 216
    .line 217
    if-nez v0, :cond_c

    .line 218
    .line 219
    iget-object v14, v4, LRe/R0;->x:LRe/o4;

    .line 220
    .line 221
    invoke-static {v14}, LRe/R0;->g(LRe/u1;)V

    .line 222
    .line 223
    .line 224
    iget-object v0, v4, LRe/R0;->a:Landroid/content/Context;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    invoke-virtual {v14}, LRe/u1;->g()V

    .line 231
    .line 232
    .line 233
    invoke-static {v15}, Lne/m;->e(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 237
    .line 238
    .line 239
    move-result-object v17

    .line 240
    move-wide/from16 p0, v12

    .line 241
    .line 242
    invoke-static {}, LRe/o4;->u0()Ljava/security/MessageDigest;

    .line 243
    .line 244
    .line 245
    move-result-object v12

    .line 246
    const-wide/16 v18, -0x1

    .line 247
    .line 248
    if-nez v12, :cond_9

    .line 249
    .line 250
    invoke-virtual {v14}, LRe/u1;->j()LRe/m0;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    const-string v12, "Could not get MD5 instance"

    .line 255
    .line 256
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 257
    .line 258
    invoke-virtual {v0, v12}, LRe/o0;->b(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    :goto_6
    move-wide/from16 v12, v18

    .line 262
    .line 263
    goto :goto_8

    .line 264
    :cond_9
    if-eqz v17, :cond_b

    .line 265
    .line 266
    :try_start_0
    invoke-virtual {v14, v0, v15}, LRe/o4;->h0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 267
    .line 268
    .line 269
    move-result v13

    .line 270
    if-nez v13, :cond_b

    .line 271
    .line 272
    invoke-static {v0}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    iget-object v13, v14, LRe/u1;->a:LRe/R0;

    .line 277
    .line 278
    iget-object v13, v13, LRe/R0;->a:Landroid/content/Context;

    .line 279
    .line 280
    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v13

    .line 284
    const/16 v15, 0x40

    .line 285
    .line 286
    invoke-virtual {v0, v15, v13}, Lue/b;->b(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 291
    .line 292
    if-eqz v0, :cond_a

    .line 293
    .line 294
    array-length v13, v0

    .line 295
    if-lez v13, :cond_a

    .line 296
    .line 297
    aget-object v0, v0, v3

    .line 298
    .line 299
    invoke-virtual {v0}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v12, v0}, Ljava/security/MessageDigest;->digest([B)[B

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    invoke-static {v0}, LRe/o4;->q([B)J

    .line 308
    .line 309
    .line 310
    move-result-wide v18

    .line 311
    goto :goto_6

    .line 312
    :catch_0
    move-exception v0

    .line 313
    goto :goto_7

    .line 314
    :cond_a
    invoke-virtual {v14}, LRe/u1;->j()LRe/m0;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 319
    .line 320
    const-string v12, "Could not get signatures"

    .line 321
    .line 322
    invoke-virtual {v0, v12}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 323
    .line 324
    .line 325
    goto :goto_6

    .line 326
    :goto_7
    invoke-virtual {v14}, LRe/u1;->j()LRe/m0;

    .line 327
    .line 328
    .line 329
    move-result-object v12

    .line 330
    const-string v13, "Package name not found"

    .line 331
    .line 332
    iget-object v12, v12, LRe/m0;->f:LRe/o0;

    .line 333
    .line 334
    invoke-virtual {v12, v0, v13}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    :cond_b
    move-wide/from16 v12, p0

    .line 338
    .line 339
    :goto_8
    iput-wide v12, v1, LRe/b0;->h:J

    .line 340
    .line 341
    goto :goto_9

    .line 342
    :cond_c
    move-wide/from16 p0, v12

    .line 343
    .line 344
    :goto_9
    iget-wide v14, v1, LRe/b0;->h:J

    .line 345
    .line 346
    invoke-virtual {v4}, LRe/R0;->i()Z

    .line 347
    .line 348
    .line 349
    move-result v17

    .line 350
    iget-object v0, v4, LRe/R0;->a:Landroid/content/Context;

    .line 351
    .line 352
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 353
    .line 354
    .line 355
    move-result-object v12

    .line 356
    iget-boolean v12, v12, LRe/x0;->U:Z

    .line 357
    .line 358
    const/4 v13, 0x1

    .line 359
    xor-int/lit8 v18, v12, 0x1

    .line 360
    .line 361
    invoke-virtual {v1}, LRe/O;->g()V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v4}, LRe/R0;->i()Z

    .line 365
    .line 366
    .line 367
    move-result v12

    .line 368
    iget-object v13, v4, LRe/R0;->g:LRe/j;

    .line 369
    .line 370
    if-nez v12, :cond_d

    .line 371
    .line 372
    :goto_a
    move-object/from16 v21, v5

    .line 373
    .line 374
    :goto_b
    move-object v12, v2

    .line 375
    goto/16 :goto_d

    .line 376
    .line 377
    :cond_d
    sget-object v12, Lcom/google/android/gms/internal/measurement/S5;->b:Lcom/google/android/gms/internal/measurement/S5;

    .line 378
    .line 379
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/S5;->get()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    sget-object v12, LRe/I;->F0:LRe/S;

    .line 383
    .line 384
    invoke-virtual {v13, v2, v12}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 385
    .line 386
    .line 387
    move-result v12

    .line 388
    if-eqz v12, :cond_e

    .line 389
    .line 390
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    const-string v12, "Disabled IID for tests."

    .line 395
    .line 396
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 397
    .line 398
    invoke-virtual {v0, v12}, LRe/o0;->b(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    goto :goto_a

    .line 402
    :cond_e
    :try_start_1
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 403
    .line 404
    .line 405
    move-result-object v12

    .line 406
    const-string v3, "com.google.firebase.analytics.FirebaseAnalytics"

    .line 407
    .line 408
    invoke-virtual {v12, v3}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 412
    if-nez v3, :cond_f

    .line 413
    .line 414
    goto :goto_a

    .line 415
    :cond_f
    :try_start_2
    const-string v12, "getInstance"

    .line 416
    .line 417
    const-class v21, Landroid/content/Context;

    .line 418
    .line 419
    filled-new-array/range {v21 .. v21}, [Ljava/lang/Class;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    invoke-virtual {v3, v12, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    const/4 v12, 0x0

    .line 432
    invoke-virtual {v2, v12, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 436
    if-nez v0, :cond_10

    .line 437
    .line 438
    :catch_1
    move-object/from16 v21, v5

    .line 439
    .line 440
    :goto_c
    const/4 v2, 0x0

    .line 441
    goto :goto_b

    .line 442
    :cond_10
    :try_start_3
    const-string v2, "getFirebaseInstanceId"
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 443
    .line 444
    move-object/from16 v21, v5

    .line 445
    .line 446
    const/4 v12, 0x0

    .line 447
    :try_start_4
    new-array v5, v12, [Ljava/lang/Class;

    .line 448
    .line 449
    invoke-virtual {v3, v2, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    new-array v3, v12, [Ljava/lang/Object;

    .line 454
    .line 455
    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    check-cast v0, Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    .line 460
    .line 461
    move-object v2, v0

    .line 462
    goto :goto_b

    .line 463
    :catch_2
    move-object/from16 v21, v5

    .line 464
    .line 465
    :catch_3
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    const-string v2, "Failed to retrieve Firebase Instance Id"

    .line 470
    .line 471
    iget-object v0, v0, LRe/m0;->l:LRe/o0;

    .line 472
    .line 473
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    goto :goto_c

    .line 477
    :catch_4
    move-object/from16 v21, v5

    .line 478
    .line 479
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    const-string v2, "Failed to obtain Firebase Analytics instance"

    .line 484
    .line 485
    iget-object v0, v0, LRe/m0;->k:LRe/o0;

    .line 486
    .line 487
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    goto :goto_c

    .line 491
    :goto_d
    iget-object v0, v4, LRe/R0;->h:LRe/x0;

    .line 492
    .line 493
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 494
    .line 495
    .line 496
    iget-object v0, v0, LRe/x0;->g:LRe/y0;

    .line 497
    .line 498
    invoke-virtual {v0}, LRe/y0;->a()J

    .line 499
    .line 500
    .line 501
    move-result-wide v2

    .line 502
    cmp-long v0, v2, p0

    .line 503
    .line 504
    move-object/from16 v23, v6

    .line 505
    .line 506
    iget-wide v5, v4, LRe/R0;->i0:J

    .line 507
    .line 508
    if-nez v0, :cond_11

    .line 509
    .line 510
    goto :goto_e

    .line 511
    :cond_11
    invoke-static {v5, v6, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 512
    .line 513
    .line 514
    move-result-wide v5

    .line 515
    :goto_e
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 516
    .line 517
    .line 518
    iget v0, v1, LRe/b0;->x:I

    .line 519
    .line 520
    const-string v2, "google_analytics_adid_collection_enabled"

    .line 521
    .line 522
    invoke-virtual {v13, v2}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    if-eqz v2, :cond_13

    .line 527
    .line 528
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 529
    .line 530
    .line 531
    move-result v2

    .line 532
    if-eqz v2, :cond_12

    .line 533
    .line 534
    goto :goto_f

    .line 535
    :cond_12
    move-wide v2, v5

    .line 536
    move-object/from16 v6, v23

    .line 537
    .line 538
    const/16 v23, 0x0

    .line 539
    .line 540
    goto :goto_10

    .line 541
    :cond_13
    :goto_f
    move-wide v2, v5

    .line 542
    move-object/from16 v6, v23

    .line 543
    .line 544
    const/16 v23, 0x1

    .line 545
    .line 546
    :goto_10
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 547
    .line 548
    .line 549
    move-result-object v5

    .line 550
    invoke-virtual {v5}, LRe/u1;->g()V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v5}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 554
    .line 555
    .line 556
    move-result-object v5

    .line 557
    move/from16 v24, v0

    .line 558
    .line 559
    const-string v0, "deferred_analytics_collection"

    .line 560
    .line 561
    move-wide/from16 v25, v2

    .line 562
    .line 563
    const/4 v2, 0x0

    .line 564
    invoke-interface {v5, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 569
    .line 570
    .line 571
    iget-object v2, v1, LRe/b0;->H:Ljava/lang/String;

    .line 572
    .line 573
    const-string v3, "google_analytics_default_allow_ad_personalization_signals"

    .line 574
    .line 575
    move/from16 v27, v0

    .line 576
    .line 577
    const/4 v5, 0x1

    .line 578
    invoke-virtual {v13, v3, v5}, LRe/j;->o(Ljava/lang/String;Z)LRe/A1;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    sget-object v5, LRe/A1;->zzd:LRe/A1;

    .line 583
    .line 584
    if-eq v0, v5, :cond_14

    .line 585
    .line 586
    const/4 v0, 0x1

    .line 587
    goto :goto_11

    .line 588
    :cond_14
    const/4 v0, 0x0

    .line 589
    :goto_11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    iget-object v5, v1, LRe/b0;->k:Ljava/util/List;

    .line 594
    .line 595
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 596
    .line 597
    .line 598
    move-result-object v28

    .line 599
    invoke-virtual/range {v28 .. v28}, LRe/x0;->s()LRe/y1;

    .line 600
    .line 601
    .line 602
    move-result-object v28

    .line 603
    invoke-virtual/range {v28 .. v28}, LRe/y1;->l()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v30

    .line 607
    move-object/from16 v28, v0

    .line 608
    .line 609
    iget-object v0, v1, LRe/b0;->l:Ljava/lang/String;

    .line 610
    .line 611
    if-nez v0, :cond_15

    .line 612
    .line 613
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    invoke-virtual {v0}, LRe/o4;->t0()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    iput-object v0, v1, LRe/b0;->l:Ljava/lang/String;

    .line 622
    .line 623
    :cond_15
    iget-object v0, v1, LRe/b0;->l:Ljava/lang/String;

    .line 624
    .line 625
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 626
    .line 627
    .line 628
    move-result-object v29

    .line 629
    move-object/from16 v31, v0

    .line 630
    .line 631
    invoke-virtual/range {v29 .. v29}, LRe/x0;->s()LRe/y1;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    move-object/from16 v29, v2

    .line 636
    .line 637
    sget-object v2, LRe/y1$a;->zzb:LRe/y1$a;

    .line 638
    .line 639
    invoke-virtual {v0, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    if-nez v0, :cond_16

    .line 644
    .line 645
    move-object/from16 v32, v5

    .line 646
    .line 647
    move-object v2, v6

    .line 648
    const/4 v0, 0x0

    .line 649
    goto :goto_13

    .line 650
    :cond_16
    invoke-virtual {v1}, LRe/O;->g()V

    .line 651
    .line 652
    .line 653
    move-object v0, v5

    .line 654
    move-object v2, v6

    .line 655
    iget-wide v5, v1, LRe/b0;->M:J

    .line 656
    .line 657
    cmp-long v5, v5, p0

    .line 658
    .line 659
    if-eqz v5, :cond_17

    .line 660
    .line 661
    iget-object v5, v4, LRe/R0;->H:Lse/a;

    .line 662
    .line 663
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 664
    .line 665
    .line 666
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 667
    .line 668
    .line 669
    move-result-wide v5

    .line 670
    move-wide/from16 v32, v5

    .line 671
    .line 672
    iget-wide v5, v1, LRe/b0;->M:J

    .line 673
    .line 674
    sub-long v5, v32, v5

    .line 675
    .line 676
    move-object/from16 v32, v0

    .line 677
    .line 678
    iget-object v0, v1, LRe/b0;->L:Ljava/lang/String;

    .line 679
    .line 680
    if-eqz v0, :cond_18

    .line 681
    .line 682
    const-wide/32 v33, 0x5265c00

    .line 683
    .line 684
    .line 685
    cmp-long v0, v5, v33

    .line 686
    .line 687
    if-lez v0, :cond_18

    .line 688
    .line 689
    iget-object v0, v1, LRe/b0;->Q:Ljava/lang/String;

    .line 690
    .line 691
    if-nez v0, :cond_18

    .line 692
    .line 693
    invoke-virtual {v1}, LRe/b0;->r()V

    .line 694
    .line 695
    .line 696
    goto :goto_12

    .line 697
    :cond_17
    move-object/from16 v32, v0

    .line 698
    .line 699
    :cond_18
    :goto_12
    iget-object v0, v1, LRe/b0;->L:Ljava/lang/String;

    .line 700
    .line 701
    if-nez v0, :cond_19

    .line 702
    .line 703
    invoke-virtual {v1}, LRe/b0;->r()V

    .line 704
    .line 705
    .line 706
    :cond_19
    iget-object v0, v1, LRe/b0;->L:Ljava/lang/String;

    .line 707
    .line 708
    :goto_13
    const-string v5, "google_analytics_sgtm_upload_enabled"

    .line 709
    .line 710
    invoke-virtual {v13, v5}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 711
    .line 712
    .line 713
    move-result-object v5

    .line 714
    if-nez v5, :cond_1a

    .line 715
    .line 716
    const/16 v33, 0x0

    .line 717
    .line 718
    goto :goto_14

    .line 719
    :cond_1a
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 720
    .line 721
    .line 722
    move-result v5

    .line 723
    move/from16 v33, v5

    .line 724
    .line 725
    :goto_14
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 726
    .line 727
    .line 728
    move-result-object v5

    .line 729
    invoke-virtual {v1}, LRe/b0;->p()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v6

    .line 733
    move-object/from16 v34, v0

    .line 734
    .line 735
    iget-object v0, v5, LRe/u1;->a:LRe/R0;

    .line 736
    .line 737
    move-object/from16 v35, v2

    .line 738
    .line 739
    iget-object v2, v0, LRe/R0;->a:Landroid/content/Context;

    .line 740
    .line 741
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 742
    .line 743
    .line 744
    move-result-object v2

    .line 745
    if-nez v2, :cond_1b

    .line 746
    .line 747
    move-wide/from16 v5, p0

    .line 748
    .line 749
    const/4 v2, 0x0

    .line 750
    goto :goto_16

    .line 751
    :cond_1b
    :try_start_5
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 752
    .line 753
    invoke-static {v0}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 754
    .line 755
    .line 756
    move-result-object v0
    :try_end_5
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_5 .. :try_end_5} :catch_5

    .line 757
    const/4 v2, 0x0

    .line 758
    :try_start_6
    invoke-virtual {v0, v2, v6}, Lue/b;->a(ILjava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    if-eqz v0, :cond_1c

    .line 763
    .line 764
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I
    :try_end_6
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_6 .. :try_end_6} :catch_6

    .line 765
    .line 766
    goto :goto_15

    .line 767
    :catch_5
    const/4 v2, 0x0

    .line 768
    :catch_6
    invoke-virtual {v5}, LRe/u1;->j()LRe/m0;

    .line 769
    .line 770
    .line 771
    move-result-object v0

    .line 772
    const-string v5, "PackageManager failed to find running app: app_id"

    .line 773
    .line 774
    iget-object v0, v0, LRe/m0;->x:LRe/o0;

    .line 775
    .line 776
    invoke-virtual {v0, v6, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    :cond_1c
    move v0, v2

    .line 780
    :goto_15
    int-to-long v5, v0

    .line 781
    :goto_16
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    invoke-virtual {v0}, LRe/x0;->s()LRe/y1;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 790
    .line 791
    .line 792
    move-result-object v20

    .line 793
    invoke-virtual/range {v20 .. v20}, LRe/u1;->g()V

    .line 794
    .line 795
    .line 796
    invoke-virtual/range {v20 .. v20}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 797
    .line 798
    .line 799
    move-result-object v2

    .line 800
    move-wide/from16 v37, v5

    .line 801
    .line 802
    const-string v5, "dma_consent_settings"

    .line 803
    .line 804
    const/4 v6, 0x0

    .line 805
    invoke-interface {v2, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v2

    .line 809
    invoke-static {v2}, LRe/y;->b(Ljava/lang/String;)LRe/y;

    .line 810
    .line 811
    .line 812
    move-result-object v2

    .line 813
    iget-object v2, v2, LRe/y;->b:Ljava/lang/String;

    .line 814
    .line 815
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 816
    .line 817
    .line 818
    sget-object v5, LRe/I;->V0:LRe/S;

    .line 819
    .line 820
    invoke-virtual {v13, v6, v5}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 821
    .line 822
    .line 823
    move-result v20

    .line 824
    if-eqz v20, :cond_1e

    .line 825
    .line 826
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 827
    .line 828
    .line 829
    const/16 v6, 0x1e

    .line 830
    .line 831
    invoke-static {v6}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 832
    .line 833
    .line 834
    move-result v6

    .line 835
    move-object/from16 v20, v2

    .line 836
    .line 837
    const/4 v2, 0x3

    .line 838
    if-le v6, v2, :cond_1d

    .line 839
    .line 840
    const v2, 0xf4240

    .line 841
    .line 842
    .line 843
    invoke-static {v2}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 844
    .line 845
    .line 846
    move-result v2

    .line 847
    goto :goto_17

    .line 848
    :cond_1d
    const/4 v2, 0x0

    .line 849
    :goto_17
    move-wide/from16 v46, v37

    .line 850
    .line 851
    move/from16 v38, v2

    .line 852
    .line 853
    move-object/from16 v37, v20

    .line 854
    .line 855
    :goto_18
    move-object/from16 v6, v35

    .line 856
    .line 857
    move-object/from16 v2, v21

    .line 858
    .line 859
    move-wide/from16 v20, v25

    .line 860
    .line 861
    move-object/from16 v25, v29

    .line 862
    .line 863
    move-object/from16 v29, v32

    .line 864
    .line 865
    move-object/from16 v32, v34

    .line 866
    .line 867
    move-wide/from16 v34, v46

    .line 868
    .line 869
    goto :goto_19

    .line 870
    :cond_1e
    move-wide/from16 v46, v37

    .line 871
    .line 872
    move-object/from16 v37, v2

    .line 873
    .line 874
    const/16 v38, 0x0

    .line 875
    .line 876
    goto :goto_18

    .line 877
    :goto_19
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 878
    .line 879
    .line 880
    move-object/from16 v26, v2

    .line 881
    .line 882
    const/4 v2, 0x0

    .line 883
    invoke-virtual {v13, v2, v5}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 884
    .line 885
    .line 886
    move-result v5

    .line 887
    if-eqz v5, :cond_1f

    .line 888
    .line 889
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 890
    .line 891
    .line 892
    move-result-object v2

    .line 893
    invoke-virtual {v2}, LRe/o4;->q0()J

    .line 894
    .line 895
    .line 896
    move-result-wide v39

    .line 897
    goto :goto_1a

    .line 898
    :cond_1f
    move-wide/from16 v39, p0

    .line 899
    .line 900
    :goto_1a
    iget-object v2, v13, LRe/j;->c:Ljava/lang/String;

    .line 901
    .line 902
    const/4 v5, 0x1

    .line 903
    invoke-virtual {v13, v3, v5}, LRe/j;->o(Ljava/lang/String;Z)LRe/A1;

    .line 904
    .line 905
    .line 906
    move-result-object v3

    .line 907
    invoke-static {v3}, LRe/y1;->a(LRe/A1;)C

    .line 908
    .line 909
    .line 910
    move-result v3

    .line 911
    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 912
    .line 913
    .line 914
    move-result-object v42

    .line 915
    sget-object v3, LRe/I;->Q0:LRe/S;

    .line 916
    .line 917
    const/4 v5, 0x0

    .line 918
    invoke-virtual {v13, v5, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 919
    .line 920
    .line 921
    move-result v3

    .line 922
    if-eqz v3, :cond_20

    .line 923
    .line 924
    invoke-virtual {v4}, LRe/R0;->r()LRe/z2;

    .line 925
    .line 926
    .line 927
    move-result-object v3

    .line 928
    invoke-virtual {v3}, LRe/z2;->q()Lcom/google/android/gms/internal/measurement/S1$b;

    .line 929
    .line 930
    .line 931
    move-result-object v3

    .line 932
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/S1$b;->a()I

    .line 933
    .line 934
    .line 935
    move-result v3

    .line 936
    move/from16 v45, v3

    .line 937
    .line 938
    :goto_1b
    move-object/from16 v41, v2

    .line 939
    .line 940
    goto :goto_1c

    .line 941
    :cond_20
    const/16 v45, 0x0

    .line 942
    .line 943
    goto :goto_1b

    .line 944
    :goto_1c
    iget-wide v1, v1, LRe/b0;->j:J

    .line 945
    .line 946
    iget-wide v3, v4, LRe/R0;->i0:J

    .line 947
    .line 948
    move-object/from16 v19, v12

    .line 949
    .line 950
    const-wide/32 v12, 0x1ccf3

    .line 951
    .line 952
    .line 953
    iget v0, v0, LRe/y1;->b:I

    .line 954
    .line 955
    move/from16 v36, v0

    .line 956
    .line 957
    move-wide/from16 v43, v3

    .line 958
    .line 959
    move/from16 v22, v24

    .line 960
    .line 961
    move-object/from16 v5, v26

    .line 962
    .line 963
    move/from16 v24, v27

    .line 964
    .line 965
    move-object/from16 v26, v28

    .line 966
    .line 967
    move-wide/from16 v27, v1

    .line 968
    .line 969
    invoke-direct/range {v5 .. v45}, LRe/k4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJLjava/lang/String;ZZLjava/lang/String;JIZZLjava/lang/String;Ljava/lang/Boolean;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;IJLjava/lang/String;Ljava/lang/String;JI)V

    .line 970
    .line 971
    .line 972
    move-object v2, v5

    .line 973
    return-object v2
.end method

.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(LRe/i;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    invoke-virtual {v0}, LRe/R0;->p()LRe/e0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, LRe/o4;->Y(Landroid/os/Parcelable;)[B

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    array-length v2, v1

    .line 21
    const/high16 v3, 0x20000

    .line 22
    .line 23
    if-le v2, v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "Conditional user property too long for local database. Sending directly to service"

    .line 30
    .line 31
    iget-object v0, v0, LRe/m0;->g:LRe/o0;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    :goto_0
    move v4, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 v2, 0x2

    .line 40
    invoke-virtual {v0, v2, v1}, LRe/e0;->q(I[B)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    new-instance v5, LRe/i;

    .line 46
    .line 47
    invoke-direct {v5, p1}, LRe/i;-><init>(LRe/i;)V

    .line 48
    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    invoke-virtual {p0, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    new-instance v1, LRe/j3;

    .line 56
    .line 57
    move-object v2, p0

    .line 58
    move-object v6, p1

    .line 59
    invoke-direct/range {v1 .. v6}, LRe/j3;-><init>(LRe/K2;LRe/k4;ZLRe/i;LRe/i;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final q(LRe/U;Loe/a;LRe/k4;)V
    .locals 30

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, LRe/O;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p0 .. p0}, LRe/j0;->n()V

    .line 11
    .line 12
    .line 13
    const/16 v4, 0x64

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    move v0, v4

    .line 17
    move v6, v5

    .line 18
    :goto_0
    const/16 v7, 0x3e9

    .line 19
    .line 20
    if-ge v6, v7, :cond_1f

    .line 21
    .line 22
    if-ne v0, v4, :cond_1f

    .line 23
    .line 24
    new-instance v7, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    move-object/from16 v8, p0

    .line 30
    .line 31
    iget-object v9, v8, LRe/u1;->a:LRe/R0;

    .line 32
    .line 33
    invoke-virtual {v9}, LRe/R0;->p()LRe/e0;

    .line 34
    .line 35
    .line 36
    move-result-object v10

    .line 37
    const-string v11, "Error reading entries from local database"

    .line 38
    .line 39
    invoke-virtual {v10}, LRe/O;->g()V

    .line 40
    .line 41
    .line 42
    iget-boolean v0, v10, LRe/e0;->d:Z

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :cond_0
    :goto_1
    move/from16 v27, v4

    .line 47
    .line 48
    move/from16 v17, v6

    .line 49
    .line 50
    :goto_2
    const/4 v13, 0x0

    .line 51
    goto/16 :goto_1d

    .line 52
    .line 53
    :cond_1
    new-instance v13, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object v0, v10, LRe/u1;->a:LRe/R0;

    .line 59
    .line 60
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 61
    .line 62
    const-string v14, "google_app_measurement_local.db"

    .line 63
    .line 64
    invoke-virtual {v0, v14}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_2

    .line 73
    .line 74
    move/from16 v27, v4

    .line 75
    .line 76
    move/from16 v17, v6

    .line 77
    .line 78
    goto/16 :goto_1d

    .line 79
    .line 80
    :cond_2
    const/4 v14, 0x5

    .line 81
    move v15, v5

    .line 82
    move v12, v14

    .line 83
    :goto_3
    if-ge v15, v14, :cond_15

    .line 84
    .line 85
    const/4 v14, 0x1

    .line 86
    :try_start_0
    invoke-virtual {v10}, LRe/e0;->t()Landroid/database/sqlite/SQLiteDatabase;

    .line 87
    .line 88
    .line 89
    move-result-object v16
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_0 .. :try_end_0} :catch_1e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_0 .. :try_end_0} :catch_1c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1b
    .catchall {:try_start_0 .. :try_end_0} :catchall_9

    .line 90
    if-nez v16, :cond_3

    .line 91
    .line 92
    :try_start_1
    iput-boolean v14, v10, LRe/e0;->d:Z
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    .line 94
    if-eqz v16, :cond_0

    .line 95
    .line 96
    invoke-virtual/range {v16 .. v16}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object/from16 v14, v16

    .line 102
    .line 103
    const/4 v12, 0x0

    .line 104
    goto/16 :goto_1c

    .line 105
    .line 106
    :catch_0
    move-exception v0

    .line 107
    move/from16 v27, v4

    .line 108
    .line 109
    :goto_4
    move/from16 v17, v6

    .line 110
    .line 111
    move-object/from16 v14, v16

    .line 112
    .line 113
    :goto_5
    const/16 v18, 0x0

    .line 114
    .line 115
    goto/16 :goto_18

    .line 116
    .line 117
    :catch_1
    move/from16 v27, v4

    .line 118
    .line 119
    :catch_2
    move/from16 v17, v6

    .line 120
    .line 121
    move-object/from16 v14, v16

    .line 122
    .line 123
    goto/16 :goto_17

    .line 124
    .line 125
    :catch_3
    move-exception v0

    .line 126
    move/from16 v27, v4

    .line 127
    .line 128
    :goto_6
    move/from16 v17, v6

    .line 129
    .line 130
    move-object/from16 v14, v16

    .line 131
    .line 132
    :goto_7
    const/16 v18, 0x0

    .line 133
    .line 134
    goto/16 :goto_1a

    .line 135
    .line 136
    :cond_3
    :try_start_2
    invoke-virtual/range {v16 .. v16}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 137
    .line 138
    .line 139
    invoke-static/range {v16 .. v16}, LRe/e0;->p(Landroid/database/sqlite/SQLiteDatabase;)J

    .line 140
    .line 141
    .line 142
    move-result-wide v17

    .line 143
    const-wide/16 v25, -0x1

    .line 144
    .line 145
    cmp-long v0, v17, v25

    .line 146
    .line 147
    if-eqz v0, :cond_4

    .line 148
    .line 149
    const-string v0, "rowid<?"
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 150
    .line 151
    move/from16 v27, v4

    .line 152
    .line 153
    :try_start_3
    new-array v4, v14, [Ljava/lang/String;

    .line 154
    .line 155
    invoke-static/range {v17 .. v18}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v17

    .line 159
    aput-object v17, v4, v5

    .line 160
    .line 161
    move-object/from16 v19, v0

    .line 162
    .line 163
    move-object/from16 v20, v4

    .line 164
    .line 165
    goto :goto_8

    .line 166
    :catch_4
    move-exception v0

    .line 167
    goto :goto_4

    .line 168
    :catch_5
    move-exception v0

    .line 169
    goto :goto_6

    .line 170
    :cond_4
    move/from16 v27, v4

    .line 171
    .line 172
    const/16 v19, 0x0

    .line 173
    .line 174
    const/16 v20, 0x0

    .line 175
    .line 176
    :goto_8
    const-string v17, "messages"

    .line 177
    .line 178
    const-string v0, "rowid"

    .line 179
    .line 180
    const-string v4, "type"

    .line 181
    .line 182
    const-string v14, "entry"

    .line 183
    .line 184
    filled-new-array {v0, v4, v14}, [Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v18

    .line 188
    const-string v23, "rowid asc"

    .line 189
    .line 190
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v24

    .line 194
    const/16 v21, 0x0

    .line 195
    .line 196
    const/16 v22, 0x0

    .line 197
    .line 198
    invoke-virtual/range {v16 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 199
    .line 200
    .line 201
    move-result-object v4
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 202
    move-object/from16 v14, v16

    .line 203
    .line 204
    :goto_9
    :try_start_4
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_c

    .line 209
    .line 210
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 211
    .line 212
    .line 213
    move-result-wide v25
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_4 .. :try_end_4} :catch_1a
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_4 .. :try_end_4} :catch_19
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_18
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 214
    const/4 v5, 0x1

    .line 215
    :try_start_5
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 216
    .line 217
    .line 218
    move-result v0
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_5 .. :try_end_5} :catch_17
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_5 .. :try_end_5} :catch_16
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_15
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 219
    const/4 v5, 0x2

    .line 220
    move/from16 v17, v6

    .line 221
    .line 222
    :try_start_6
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getBlob(I)[B

    .line 223
    .line 224
    .line 225
    move-result-object v6
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_6 .. :try_end_6} :catch_14
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_6 .. :try_end_6} :catch_c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_b
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 226
    if-nez v0, :cond_6

    .line 227
    .line 228
    :try_start_7
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 229
    .line 230
    .line 231
    move-result-object v5
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_7 .. :try_end_7} :catch_d
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_7 .. :try_end_7} :catch_c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_b
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 232
    :try_start_8
    array-length v0, v6
    :try_end_8
    .catch Loe/b$a; {:try_start_8 .. :try_end_8} :catch_9
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 233
    move-object/from16 v18, v4

    .line 234
    .line 235
    const/4 v4, 0x0

    .line 236
    :try_start_9
    invoke-virtual {v5, v6, v4, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v5, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 240
    .line 241
    .line 242
    sget-object v0, LRe/G;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 243
    .line 244
    invoke-interface {v0, v5}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    check-cast v0, LRe/G;
    :try_end_9
    .catch Loe/b$a; {:try_start_9 .. :try_end_9} :catch_a
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 249
    .line 250
    :try_start_a
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    .line 251
    .line 252
    .line 253
    if-eqz v0, :cond_5

    .line 254
    .line 255
    new-instance v4, LRe/g0;

    .line 256
    .line 257
    invoke-direct {v4, v0}, LRe/g0;-><init>(Loe/a;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_a
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_a .. :try_end_a} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_a .. :try_end_a} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 261
    .line 262
    .line 263
    goto :goto_d

    .line 264
    :catchall_1
    move-exception v0

    .line 265
    :goto_a
    move-object/from16 v12, v18

    .line 266
    .line 267
    goto/16 :goto_1c

    .line 268
    .line 269
    :catch_6
    move-exception v0

    .line 270
    :goto_b
    const/4 v5, 0x0

    .line 271
    goto/16 :goto_18

    .line 272
    .line 273
    :catch_7
    :goto_c
    const/4 v5, 0x0

    .line 274
    goto/16 :goto_19

    .line 275
    .line 276
    :catch_8
    move-exception v0

    .line 277
    goto/16 :goto_1a

    .line 278
    .line 279
    :cond_5
    :goto_d
    const/4 v5, 0x0

    .line 280
    goto/16 :goto_16

    .line 281
    .line 282
    :catchall_2
    move-exception v0

    .line 283
    goto :goto_e

    .line 284
    :catchall_3
    move-exception v0

    .line 285
    move-object/from16 v18, v4

    .line 286
    .line 287
    goto :goto_e

    .line 288
    :catch_9
    move-object/from16 v18, v4

    .line 289
    .line 290
    :catch_a
    :try_start_b
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 295
    .line 296
    const-string v4, "Failed to load event from local database"

    .line 297
    .line 298
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 299
    .line 300
    .line 301
    :try_start_c
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    .line 302
    .line 303
    .line 304
    goto :goto_d

    .line 305
    :goto_e
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    .line 306
    .line 307
    .line 308
    throw v0

    .line 309
    :catchall_4
    move-exception v0

    .line 310
    move-object/from16 v18, v4

    .line 311
    .line 312
    goto :goto_a

    .line 313
    :catch_b
    move-exception v0

    .line 314
    move-object/from16 v18, v4

    .line 315
    .line 316
    goto :goto_b

    .line 317
    :catch_c
    move-object/from16 v18, v4

    .line 318
    .line 319
    goto :goto_c

    .line 320
    :catch_d
    move-exception v0

    .line 321
    move-object/from16 v18, v4

    .line 322
    .line 323
    goto/16 :goto_1a

    .line 324
    .line 325
    :cond_6
    move-object/from16 v18, v4

    .line 326
    .line 327
    const/4 v4, 0x1

    .line 328
    if-ne v0, v4, :cond_7

    .line 329
    .line 330
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 331
    .line 332
    .line 333
    move-result-object v4
    :try_end_c
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_c .. :try_end_c} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_c .. :try_end_c} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_c .. :try_end_c} :catch_6
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 334
    :try_start_d
    array-length v0, v6

    .line 335
    const/4 v5, 0x0

    .line 336
    invoke-virtual {v4, v6, v5, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v4, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 340
    .line 341
    .line 342
    sget-object v0, LRe/i4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 343
    .line 344
    invoke-interface {v0, v4}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, LRe/i4;
    :try_end_d
    .catch Loe/b$a; {:try_start_d .. :try_end_d} :catch_e
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 349
    .line 350
    :try_start_e
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V
    :try_end_e
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_e .. :try_end_e} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_e .. :try_end_e} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_e .. :try_end_e} :catch_6
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 351
    .line 352
    .line 353
    goto :goto_f

    .line 354
    :catchall_5
    move-exception v0

    .line 355
    goto :goto_10

    .line 356
    :catch_e
    :try_start_f
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 361
    .line 362
    const-string v5, "Failed to load user property from local database"

    .line 363
    .line 364
    invoke-virtual {v0, v5}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 365
    .line 366
    .line 367
    :try_start_10
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 368
    .line 369
    .line 370
    const/4 v0, 0x0

    .line 371
    :goto_f
    if-eqz v0, :cond_5

    .line 372
    .line 373
    new-instance v4, LRe/g0;

    .line 374
    .line 375
    invoke-direct {v4, v0}, LRe/g0;-><init>(Loe/a;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    goto :goto_d

    .line 382
    :goto_10
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 383
    .line 384
    .line 385
    throw v0

    .line 386
    :cond_7
    if-ne v0, v5, :cond_8

    .line 387
    .line 388
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 389
    .line 390
    .line 391
    move-result-object v4
    :try_end_10
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_10 .. :try_end_10} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_10 .. :try_end_10} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_10 .. :try_end_10} :catch_6
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 392
    :try_start_11
    array-length v0, v6

    .line 393
    const/4 v5, 0x0

    .line 394
    invoke-virtual {v4, v6, v5, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v4, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 398
    .line 399
    .line 400
    sget-object v0, LRe/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 401
    .line 402
    invoke-interface {v0, v4}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    check-cast v0, LRe/i;
    :try_end_11
    .catch Loe/b$a; {:try_start_11 .. :try_end_11} :catch_f
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 407
    .line 408
    :try_start_12
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V
    :try_end_12
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_12 .. :try_end_12} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_12 .. :try_end_12} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_12 .. :try_end_12} :catch_6
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 409
    .line 410
    .line 411
    goto :goto_11

    .line 412
    :catchall_6
    move-exception v0

    .line 413
    goto :goto_12

    .line 414
    :catch_f
    :try_start_13
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 419
    .line 420
    const-string v5, "Failed to load conditional user property from local database"

    .line 421
    .line 422
    invoke-virtual {v0, v5}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    .line 423
    .line 424
    .line 425
    :try_start_14
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 426
    .line 427
    .line 428
    const/4 v0, 0x0

    .line 429
    :goto_11
    if-eqz v0, :cond_5

    .line 430
    .line 431
    new-instance v4, LRe/g0;

    .line 432
    .line 433
    invoke-direct {v4, v0}, LRe/g0;-><init>(Loe/a;)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    goto/16 :goto_d

    .line 440
    .line 441
    :goto_12
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 442
    .line 443
    .line 444
    throw v0
    :try_end_14
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_14 .. :try_end_14} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_14 .. :try_end_14} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_14 .. :try_end_14} :catch_6
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    .line 445
    :cond_8
    const/4 v4, 0x4

    .line 446
    if-ne v0, v4, :cond_9

    .line 447
    .line 448
    :try_start_15
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 449
    .line 450
    .line 451
    move-result-object v4
    :try_end_15
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_15 .. :try_end_15} :catch_13
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_15 .. :try_end_15} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_15 .. :try_end_15} :catch_6
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    .line 452
    :try_start_16
    array-length v0, v6
    :try_end_16
    .catch Loe/b$a; {:try_start_16 .. :try_end_16} :catch_11
    .catchall {:try_start_16 .. :try_end_16} :catchall_8

    .line 453
    const/4 v5, 0x0

    .line 454
    :try_start_17
    invoke-virtual {v4, v6, v5, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v4, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 458
    .line 459
    .line 460
    sget-object v0, LRe/F;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 461
    .line 462
    invoke-interface {v0, v4}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    check-cast v0, LRe/F;
    :try_end_17
    .catch Loe/b$a; {:try_start_17 .. :try_end_17} :catch_12
    .catchall {:try_start_17 .. :try_end_17} :catchall_7

    .line 467
    .line 468
    :try_start_18
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V
    :try_end_18
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_18 .. :try_end_18} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_18 .. :try_end_18} :catch_1d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_18 .. :try_end_18} :catch_10
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    .line 469
    .line 470
    .line 471
    goto :goto_13

    .line 472
    :catch_10
    move-exception v0

    .line 473
    goto/16 :goto_18

    .line 474
    .line 475
    :catchall_7
    move-exception v0

    .line 476
    goto :goto_14

    .line 477
    :catchall_8
    move-exception v0

    .line 478
    const/4 v5, 0x0

    .line 479
    goto :goto_14

    .line 480
    :catch_11
    const/4 v5, 0x0

    .line 481
    :catch_12
    :try_start_19
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 486
    .line 487
    const-string v6, "Failed to load default event parameters from local database"

    .line 488
    .line 489
    invoke-virtual {v0, v6}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_7

    .line 490
    .line 491
    .line 492
    :try_start_1a
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 493
    .line 494
    .line 495
    const/4 v0, 0x0

    .line 496
    :goto_13
    if-eqz v0, :cond_b

    .line 497
    .line 498
    new-instance v4, LRe/g0;

    .line 499
    .line 500
    invoke-direct {v4, v0}, LRe/g0;-><init>(Loe/a;)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    goto :goto_16

    .line 507
    :goto_14
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 508
    .line 509
    .line 510
    throw v0

    .line 511
    :catch_13
    move-exception v0

    .line 512
    :goto_15
    const/4 v5, 0x0

    .line 513
    goto/16 :goto_1a

    .line 514
    .line 515
    :cond_9
    const/4 v5, 0x0

    .line 516
    const/4 v4, 0x3

    .line 517
    if-ne v0, v4, :cond_a

    .line 518
    .line 519
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 524
    .line 525
    const-string v4, "Skipping app launch break"

    .line 526
    .line 527
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    goto :goto_16

    .line 531
    :cond_a
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 536
    .line 537
    const-string v4, "Unknown record type in local database"

    .line 538
    .line 539
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    :cond_b
    :goto_16
    move/from16 v6, v17

    .line 543
    .line 544
    move-object/from16 v4, v18

    .line 545
    .line 546
    goto/16 :goto_9

    .line 547
    .line 548
    :catch_14
    move-exception v0

    .line 549
    move-object/from16 v18, v4

    .line 550
    .line 551
    goto :goto_15

    .line 552
    :catch_15
    move-exception v0

    .line 553
    move-object/from16 v18, v4

    .line 554
    .line 555
    move/from16 v17, v6

    .line 556
    .line 557
    goto/16 :goto_b

    .line 558
    .line 559
    :catch_16
    move-object/from16 v18, v4

    .line 560
    .line 561
    move/from16 v17, v6

    .line 562
    .line 563
    goto/16 :goto_c

    .line 564
    .line 565
    :catch_17
    move-exception v0

    .line 566
    move-object/from16 v18, v4

    .line 567
    .line 568
    move/from16 v17, v6

    .line 569
    .line 570
    goto :goto_15

    .line 571
    :catch_18
    move-exception v0

    .line 572
    move-object/from16 v18, v4

    .line 573
    .line 574
    move/from16 v17, v6

    .line 575
    .line 576
    goto :goto_18

    .line 577
    :catch_19
    move-object/from16 v18, v4

    .line 578
    .line 579
    move/from16 v17, v6

    .line 580
    .line 581
    goto/16 :goto_19

    .line 582
    .line 583
    :catch_1a
    move-exception v0

    .line 584
    move-object/from16 v18, v4

    .line 585
    .line 586
    move/from16 v17, v6

    .line 587
    .line 588
    goto/16 :goto_1a

    .line 589
    .line 590
    :cond_c
    move-object/from16 v18, v4

    .line 591
    .line 592
    move/from16 v17, v6

    .line 593
    .line 594
    const-string v0, "messages"

    .line 595
    .line 596
    const-string v4, "rowid <= ?"

    .line 597
    .line 598
    invoke-static/range {v25 .. v26}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v6

    .line 602
    filled-new-array {v6}, [Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v6

    .line 606
    invoke-virtual {v14, v0, v4, v6}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 607
    .line 608
    .line 609
    move-result v0

    .line 610
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 611
    .line 612
    .line 613
    move-result v4

    .line 614
    if-ge v0, v4, :cond_d

    .line 615
    .line 616
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 621
    .line 622
    const-string v4, "Fewer entries removed from local database than expected"

    .line 623
    .line 624
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    :cond_d
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_1a
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1a .. :try_end_1a} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1a .. :try_end_1a} :catch_1d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1a .. :try_end_1a} :catch_10
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1

    .line 631
    .line 632
    .line 633
    invoke-interface/range {v18 .. v18}, Landroid/database/Cursor;->close()V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 637
    .line 638
    .line 639
    goto/16 :goto_1d

    .line 640
    .line 641
    :goto_17
    const/16 v18, 0x0

    .line 642
    .line 643
    goto :goto_19

    .line 644
    :catchall_9
    move-exception v0

    .line 645
    const/4 v12, 0x0

    .line 646
    const/4 v14, 0x0

    .line 647
    goto/16 :goto_1c

    .line 648
    .line 649
    :catch_1b
    move-exception v0

    .line 650
    move/from16 v27, v4

    .line 651
    .line 652
    move/from16 v17, v6

    .line 653
    .line 654
    const/4 v14, 0x0

    .line 655
    goto/16 :goto_5

    .line 656
    .line 657
    :goto_18
    if-eqz v14, :cond_e

    .line 658
    .line 659
    :try_start_1b
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 660
    .line 661
    .line 662
    move-result v4

    .line 663
    if-eqz v4, :cond_e

    .line 664
    .line 665
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 666
    .line 667
    .line 668
    :cond_e
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 673
    .line 674
    invoke-virtual {v4, v0, v11}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    const/4 v4, 0x1

    .line 678
    iput-boolean v4, v10, LRe/e0;->d:Z
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    .line 679
    .line 680
    if-eqz v18, :cond_f

    .line 681
    .line 682
    invoke-interface/range {v18 .. v18}, Landroid/database/Cursor;->close()V

    .line 683
    .line 684
    .line 685
    :cond_f
    if-eqz v14, :cond_12

    .line 686
    .line 687
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 688
    .line 689
    .line 690
    goto :goto_1b

    .line 691
    :catch_1c
    move/from16 v27, v4

    .line 692
    .line 693
    move/from16 v17, v6

    .line 694
    .line 695
    const/4 v14, 0x0

    .line 696
    goto :goto_17

    .line 697
    :catch_1d
    :goto_19
    int-to-long v5, v12

    .line 698
    :try_start_1c
    invoke-static {v5, v6}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_1

    .line 699
    .line 700
    .line 701
    add-int/lit8 v12, v12, 0x14

    .line 702
    .line 703
    if-eqz v18, :cond_10

    .line 704
    .line 705
    invoke-interface/range {v18 .. v18}, Landroid/database/Cursor;->close()V

    .line 706
    .line 707
    .line 708
    :cond_10
    if-eqz v14, :cond_12

    .line 709
    .line 710
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 711
    .line 712
    .line 713
    goto :goto_1b

    .line 714
    :catch_1e
    move-exception v0

    .line 715
    move/from16 v27, v4

    .line 716
    .line 717
    move/from16 v17, v6

    .line 718
    .line 719
    const/4 v14, 0x0

    .line 720
    goto/16 :goto_7

    .line 721
    .line 722
    :goto_1a
    :try_start_1d
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 723
    .line 724
    .line 725
    move-result-object v4

    .line 726
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 727
    .line 728
    invoke-virtual {v4, v0, v11}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    const/4 v4, 0x1

    .line 732
    iput-boolean v4, v10, LRe/e0;->d:Z
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    .line 733
    .line 734
    if-eqz v18, :cond_11

    .line 735
    .line 736
    invoke-interface/range {v18 .. v18}, Landroid/database/Cursor;->close()V

    .line 737
    .line 738
    .line 739
    :cond_11
    if-eqz v14, :cond_12

    .line 740
    .line 741
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 742
    .line 743
    .line 744
    :cond_12
    :goto_1b
    add-int/lit8 v15, v15, 0x1

    .line 745
    .line 746
    move/from16 v6, v17

    .line 747
    .line 748
    move/from16 v4, v27

    .line 749
    .line 750
    const/4 v5, 0x0

    .line 751
    const/4 v14, 0x5

    .line 752
    goto/16 :goto_3

    .line 753
    .line 754
    :goto_1c
    if-eqz v12, :cond_13

    .line 755
    .line 756
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 757
    .line 758
    .line 759
    :cond_13
    if-eqz v14, :cond_14

    .line 760
    .line 761
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 762
    .line 763
    .line 764
    :cond_14
    throw v0

    .line 765
    :cond_15
    move/from16 v27, v4

    .line 766
    .line 767
    move/from16 v17, v6

    .line 768
    .line 769
    invoke-virtual {v10}, LRe/u1;->j()LRe/m0;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    const-string v4, "Failed to read events from database in reasonable time"

    .line 774
    .line 775
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 776
    .line 777
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 778
    .line 779
    .line 780
    goto/16 :goto_2

    .line 781
    .line 782
    :goto_1d
    if-eqz v13, :cond_16

    .line 783
    .line 784
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 785
    .line 786
    .line 787
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 788
    .line 789
    .line 790
    move-result v0

    .line 791
    move v4, v0

    .line 792
    goto :goto_1e

    .line 793
    :cond_16
    const/4 v4, 0x0

    .line 794
    :goto_1e
    move/from16 v5, v27

    .line 795
    .line 796
    if-eqz v2, :cond_17

    .line 797
    .line 798
    if-ge v4, v5, :cond_17

    .line 799
    .line 800
    new-instance v0, LRe/g0;

    .line 801
    .line 802
    invoke-direct {v0, v2}, LRe/g0;-><init>(Loe/a;)V

    .line 803
    .line 804
    .line 805
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 806
    .line 807
    .line 808
    :cond_17
    sget-object v0, LRe/I;->T0:LRe/S;

    .line 809
    .line 810
    iget-object v6, v9, LRe/R0;->g:LRe/j;

    .line 811
    .line 812
    const/4 v10, 0x0

    .line 813
    invoke-virtual {v6, v10, v0}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 814
    .line 815
    .line 816
    move-result v11

    .line 817
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 818
    .line 819
    .line 820
    move-result v10

    .line 821
    const/4 v0, 0x0

    .line 822
    :goto_1f
    if-ge v0, v10, :cond_1e

    .line 823
    .line 824
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v12

    .line 828
    add-int/lit8 v13, v0, 0x1

    .line 829
    .line 830
    check-cast v12, LRe/g0;

    .line 831
    .line 832
    iget-object v0, v12, LRe/g0;->a:Loe/a;

    .line 833
    .line 834
    instance-of v12, v0, LRe/G;

    .line 835
    .line 836
    if-eqz v12, :cond_1a

    .line 837
    .line 838
    iget-object v12, v9, LRe/R0;->H:Lse/a;

    .line 839
    .line 840
    if-eqz v11, :cond_18

    .line 841
    .line 842
    :try_start_1e
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 843
    .line 844
    .line 845
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 846
    .line 847
    .line 848
    move-result-wide v18
    :try_end_1e
    .catch Landroid/os/RemoteException; {:try_start_1e .. :try_end_1e} :catch_20

    .line 849
    :try_start_1f
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 850
    .line 851
    .line 852
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 853
    .line 854
    .line 855
    move-result-wide v20
    :try_end_1f
    .catch Landroid/os/RemoteException; {:try_start_1f .. :try_end_1f} :catch_1f

    .line 856
    move-wide/from16 v25, v20

    .line 857
    .line 858
    move-wide/from16 v19, v18

    .line 859
    .line 860
    goto :goto_22

    .line 861
    :catch_1f
    move-exception v0

    .line 862
    move-wide/from16 v19, v18

    .line 863
    .line 864
    :goto_20
    const-wide/16 v25, 0x0

    .line 865
    .line 866
    :goto_21
    const-wide/16 v28, 0x0

    .line 867
    .line 868
    goto :goto_24

    .line 869
    :catch_20
    move-exception v0

    .line 870
    const-wide/16 v19, 0x0

    .line 871
    .line 872
    goto :goto_20

    .line 873
    :cond_18
    const-wide/16 v19, 0x0

    .line 874
    .line 875
    const-wide/16 v25, 0x0

    .line 876
    .line 877
    :goto_22
    :try_start_20
    check-cast v0, LRe/G;

    .line 878
    .line 879
    invoke-interface {v1, v0, v3}, LRe/U;->C2(LRe/G;LRe/k4;)V

    .line 880
    .line 881
    .line 882
    if-eqz v11, :cond_19

    .line 883
    .line 884
    invoke-virtual {v8}, LRe/u1;->j()LRe/m0;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 889
    .line 890
    const-string v5, "Logging telemetry for logEvent from database"

    .line 891
    .line 892
    invoke-virtual {v0, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 893
    .line 894
    .line 895
    invoke-static {v9}, LRe/k0;->a(LRe/R0;)LRe/k0;

    .line 896
    .line 897
    .line 898
    move-result-object v18

    .line 899
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 900
    .line 901
    .line 902
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 903
    .line 904
    .line 905
    move-result-wide v23

    .line 906
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 907
    .line 908
    .line 909
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 910
    .line 911
    .line 912
    move-result-wide v21
    :try_end_20
    .catch Landroid/os/RemoteException; {:try_start_20 .. :try_end_20} :catch_22

    .line 913
    const-wide/16 v28, 0x0

    .line 914
    .line 915
    sub-long v14, v21, v25

    .line 916
    .line 917
    long-to-int v0, v14

    .line 918
    const/16 v21, 0x0

    .line 919
    .line 920
    move/from16 v22, v0

    .line 921
    .line 922
    :try_start_21
    invoke-virtual/range {v18 .. v24}, LRe/k0;->b(JIIJ)V
    :try_end_21
    .catch Landroid/os/RemoteException; {:try_start_21 .. :try_end_21} :catch_21

    .line 923
    .line 924
    .line 925
    goto :goto_23

    .line 926
    :catch_21
    move-exception v0

    .line 927
    goto :goto_24

    .line 928
    :catch_22
    move-exception v0

    .line 929
    goto :goto_21

    .line 930
    :cond_19
    :goto_23
    const/4 v12, 0x0

    .line 931
    goto/16 :goto_25

    .line 932
    .line 933
    :goto_24
    invoke-virtual {v8}, LRe/u1;->j()LRe/m0;

    .line 934
    .line 935
    .line 936
    move-result-object v5

    .line 937
    const-string v14, "Failed to send event to the service"

    .line 938
    .line 939
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 940
    .line 941
    invoke-virtual {v5, v0, v14}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 942
    .line 943
    .line 944
    if-eqz v11, :cond_19

    .line 945
    .line 946
    cmp-long v0, v19, v28

    .line 947
    .line 948
    if-eqz v0, :cond_19

    .line 949
    .line 950
    invoke-static {v9}, LRe/k0;->a(LRe/R0;)LRe/k0;

    .line 951
    .line 952
    .line 953
    move-result-object v18

    .line 954
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 955
    .line 956
    .line 957
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 958
    .line 959
    .line 960
    move-result-wide v23

    .line 961
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 962
    .line 963
    .line 964
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 965
    .line 966
    .line 967
    move-result-wide v14

    .line 968
    sub-long v14, v14, v25

    .line 969
    .line 970
    long-to-int v0, v14

    .line 971
    const/16 v21, 0xd

    .line 972
    .line 973
    move/from16 v22, v0

    .line 974
    .line 975
    invoke-virtual/range {v18 .. v24}, LRe/k0;->b(JIIJ)V

    .line 976
    .line 977
    .line 978
    goto :goto_23

    .line 979
    :cond_1a
    instance-of v5, v0, LRe/i4;

    .line 980
    .line 981
    if-eqz v5, :cond_1b

    .line 982
    .line 983
    :try_start_22
    check-cast v0, LRe/i4;

    .line 984
    .line 985
    invoke-interface {v1, v0, v3}, LRe/U;->M0(LRe/i4;LRe/k4;)V
    :try_end_22
    .catch Landroid/os/RemoteException; {:try_start_22 .. :try_end_22} :catch_23

    .line 986
    .line 987
    .line 988
    goto :goto_23

    .line 989
    :catch_23
    move-exception v0

    .line 990
    invoke-virtual {v8}, LRe/u1;->j()LRe/m0;

    .line 991
    .line 992
    .line 993
    move-result-object v5

    .line 994
    const-string v12, "Failed to send user property to the service"

    .line 995
    .line 996
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 997
    .line 998
    invoke-virtual {v5, v0, v12}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 999
    .line 1000
    .line 1001
    goto :goto_23

    .line 1002
    :cond_1b
    instance-of v5, v0, LRe/i;

    .line 1003
    .line 1004
    if-eqz v5, :cond_1c

    .line 1005
    .line 1006
    :try_start_23
    check-cast v0, LRe/i;

    .line 1007
    .line 1008
    invoke-interface {v1, v0, v3}, LRe/U;->o2(LRe/i;LRe/k4;)V
    :try_end_23
    .catch Landroid/os/RemoteException; {:try_start_23 .. :try_end_23} :catch_24

    .line 1009
    .line 1010
    .line 1011
    goto :goto_23

    .line 1012
    :catch_24
    move-exception v0

    .line 1013
    invoke-virtual {v8}, LRe/u1;->j()LRe/m0;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v5

    .line 1017
    const-string v12, "Failed to send conditional user property to the service"

    .line 1018
    .line 1019
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 1020
    .line 1021
    invoke-virtual {v5, v0, v12}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1022
    .line 1023
    .line 1024
    goto :goto_23

    .line 1025
    :cond_1c
    sget-object v5, LRe/I;->m1:LRe/S;

    .line 1026
    .line 1027
    const/4 v12, 0x0

    .line 1028
    invoke-virtual {v6, v12, v5}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v5

    .line 1032
    if-eqz v5, :cond_1d

    .line 1033
    .line 1034
    instance-of v5, v0, LRe/F;

    .line 1035
    .line 1036
    if-eqz v5, :cond_1d

    .line 1037
    .line 1038
    :try_start_24
    check-cast v0, LRe/F;

    .line 1039
    .line 1040
    invoke-virtual {v0}, LRe/F;->b0()Landroid/os/Bundle;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v0

    .line 1044
    invoke-interface {v1, v3, v0}, LRe/U;->C(LRe/k4;Landroid/os/Bundle;)V
    :try_end_24
    .catch Landroid/os/RemoteException; {:try_start_24 .. :try_end_24} :catch_25

    .line 1045
    .line 1046
    .line 1047
    goto :goto_25

    .line 1048
    :catch_25
    move-exception v0

    .line 1049
    invoke-virtual {v8}, LRe/u1;->j()LRe/m0;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v5

    .line 1053
    const-string v14, "Failed to send default event parameters to the service"

    .line 1054
    .line 1055
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 1056
    .line 1057
    invoke-virtual {v5, v0, v14}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1058
    .line 1059
    .line 1060
    goto :goto_25

    .line 1061
    :cond_1d
    invoke-virtual {v8}, LRe/u1;->j()LRe/m0;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v0

    .line 1065
    const-string v5, "Discarding data. Unrecognized parcel type."

    .line 1066
    .line 1067
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 1068
    .line 1069
    invoke-virtual {v0, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1070
    .line 1071
    .line 1072
    :goto_25
    move v0, v13

    .line 1073
    const/16 v5, 0x64

    .line 1074
    .line 1075
    goto/16 :goto_1f

    .line 1076
    .line 1077
    :cond_1e
    add-int/lit8 v6, v17, 0x1

    .line 1078
    .line 1079
    move v0, v4

    .line 1080
    const/16 v4, 0x64

    .line 1081
    .line 1082
    const/4 v5, 0x0

    .line 1083
    goto/16 :goto_0

    .line 1084
    .line 1085
    :cond_1f
    return-void
.end method

.method public final r(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    new-instance v4, LRe/F;

    .line 8
    .line 9
    invoke-direct {v4, p1}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 13
    .line 14
    iget-object v1, v0, LRe/R0;->g:LRe/j;

    .line 15
    .line 16
    sget-object v2, LRe/I;->m1:LRe/S;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v1, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, LRe/R0;->p()LRe/e0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 31
    .line 32
    .line 33
    invoke-static {v4}, LRe/o4;->Y(Landroid/os/Parcelable;)[B

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "Null default event parameters; not writing to database"

    .line 44
    .line 45
    iget-object v0, v0, LRe/m0;->g:LRe/o0;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    move v0, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    array-length v3, v1

    .line 53
    const/high16 v5, 0x20000

    .line 54
    .line 55
    if-le v3, v5, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "Default event parameters too long for local database. Sending directly to service"

    .line 62
    .line 63
    iget-object v0, v0, LRe/m0;->g:LRe/o0;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    const/4 v3, 0x4

    .line 70
    invoke-virtual {v0, v3, v1}, LRe/e0;->q(I[B)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    :goto_1
    if-eqz v0, :cond_2

    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    move v3, v0

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    move v3, v2

    .line 80
    :goto_2
    invoke-virtual {p0, v2}, LRe/K2;->B(Z)LRe/k4;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    new-instance v0, LRe/d3;

    .line 85
    .line 86
    move-object v1, p0

    .line 87
    move-object v5, p1

    .line 88
    invoke-direct/range {v0 .. v5}, LRe/d3;-><init>(LRe/K2;LRe/k4;ZLRe/F;Landroid/os/Bundle;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v0}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final s(Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LRe/Y2;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1, v0}, LRe/Y2;-><init>(LRe/K2;Ljava/util/concurrent/atomic/AtomicReference;LRe/k4;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final t(Ljava/lang/Runnable;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/K2;->w()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LRe/K2;->h:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-long v1, v1

    .line 21
    const-wide/16 v3, 0x3e8

    .line 22
    .line 23
    cmp-long v1, v1, v3

    .line 24
    .line 25
    if-ltz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p1, "Discarding data. Max runnable queue size reached"

    .line 32
    .line 33
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LRe/K2;->j:LRe/c3;

    .line 43
    .line 44
    const-wide/32 v0, 0xea60

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0, v1}, LRe/v;->b(J)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LRe/K2;->u()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final u()V
    .locals 11

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/K2;->w()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, LRe/K2;->y()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    iget-object v8, p0, LRe/K2;->c:LRe/n3;

    .line 23
    .line 24
    iget-object p0, v8, LRe/n3;->c:LRe/K2;

    .line 25
    .line 26
    invoke-virtual {p0}, LRe/O;->g()V

    .line 27
    .line 28
    .line 29
    iget-object p0, v8, LRe/n3;->c:LRe/K2;

    .line 30
    .line 31
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 32
    .line 33
    iget-object v3, p0, LRe/R0;->a:Landroid/content/Context;

    .line 34
    .line 35
    monitor-enter v8

    .line 36
    :try_start_0
    iget-boolean p0, v8, LRe/n3;->a:Z

    .line 37
    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    iget-object p0, v8, LRe/n3;->c:LRe/K2;

    .line 41
    .line 42
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 47
    .line 48
    const-string v0, "Connection attempt already in progress"

    .line 49
    .line 50
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    monitor-exit v8

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object p0, v0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p0, v8, LRe/n3;->b:LRe/h0;

    .line 59
    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    iget-object p0, v8, LRe/n3;->b:LRe/h0;

    .line 63
    .line 64
    invoke-virtual {p0}, Lne/b;->b()Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_2

    .line 69
    .line 70
    iget-object p0, v8, LRe/n3;->b:LRe/h0;

    .line 71
    .line 72
    invoke-virtual {p0}, Lne/b;->k()Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    :cond_2
    iget-object p0, v8, LRe/n3;->c:LRe/K2;

    .line 79
    .line 80
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 85
    .line 86
    const-string v0, "Already awaiting connection attempt"

    .line 87
    .line 88
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    monitor-exit v8

    .line 92
    return-void

    .line 93
    :cond_3
    new-instance v2, LRe/h0;

    .line 94
    .line 95
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v3}, Lne/h;->a(Landroid/content/Context;)Lne/f0;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    sget-object v6, Lje/f;->b:Lje/f;

    .line 104
    .line 105
    const/16 v7, 0x5d

    .line 106
    .line 107
    const/4 v10, 0x0

    .line 108
    move-object v9, v8

    .line 109
    invoke-direct/range {v2 .. v10}, Lne/b;-><init>(Landroid/content/Context;Landroid/os/Looper;Lne/f0;Lje/f;ILne/b$a;Lne/b$b;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iput-object v2, v8, LRe/n3;->b:LRe/h0;

    .line 113
    .line 114
    iget-object p0, v8, LRe/n3;->c:LRe/K2;

    .line 115
    .line 116
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 121
    .line 122
    const-string v0, "Connecting to remote service"

    .line 123
    .line 124
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iput-boolean v1, v8, LRe/n3;->a:Z

    .line 128
    .line 129
    iget-object p0, v8, LRe/n3;->b:LRe/h0;

    .line 130
    .line 131
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iget-object p0, v8, LRe/n3;->b:LRe/h0;

    .line 135
    .line 136
    invoke-virtual {p0}, Lne/b;->q()V

    .line 137
    .line 138
    .line 139
    monitor-exit v8

    .line 140
    return-void

    .line 141
    :goto_0
    monitor-exit v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    throw p0

    .line 143
    :cond_4
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 144
    .line 145
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 146
    .line 147
    invoke-virtual {v0}, LRe/j;->u()Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_7

    .line 152
    .line 153
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 154
    .line 155
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v2, Landroid/content/Intent;

    .line 162
    .line 163
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 164
    .line 165
    .line 166
    iget-object v3, p0, LRe/u1;->a:LRe/R0;

    .line 167
    .line 168
    iget-object v3, v3, LRe/R0;->a:Landroid/content/Context;

    .line 169
    .line 170
    const-string v4, "com.google.android.gms.measurement.AppMeasurementService"

    .line 171
    .line 172
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    const/high16 v3, 0x10000

    .line 177
    .line 178
    invoke-virtual {v0, v2, v3}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    if-eqz v0, :cond_6

    .line 183
    .line 184
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-nez v0, :cond_6

    .line 189
    .line 190
    new-instance v0, Landroid/content/Intent;

    .line 191
    .line 192
    const-string v2, "com.google.android.gms.measurement.START"

    .line 193
    .line 194
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    new-instance v2, Landroid/content/ComponentName;

    .line 198
    .line 199
    iget-object v3, p0, LRe/u1;->a:LRe/R0;

    .line 200
    .line 201
    iget-object v3, v3, LRe/R0;->a:Landroid/content/Context;

    .line 202
    .line 203
    const-string v4, "com.google.android.gms.measurement.AppMeasurementService"

    .line 204
    .line 205
    invoke-direct {v2, v3, v4}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 209
    .line 210
    .line 211
    iget-object v2, p0, LRe/K2;->c:LRe/n3;

    .line 212
    .line 213
    iget-object p0, v2, LRe/n3;->c:LRe/K2;

    .line 214
    .line 215
    invoke-virtual {p0}, LRe/O;->g()V

    .line 216
    .line 217
    .line 218
    iget-object p0, v2, LRe/n3;->c:LRe/K2;

    .line 219
    .line 220
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 221
    .line 222
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 223
    .line 224
    invoke-static {}, Lre/a;->b()Lre/a;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    monitor-enter v2

    .line 229
    :try_start_1
    iget-boolean v4, v2, LRe/n3;->a:Z

    .line 230
    .line 231
    if-eqz v4, :cond_5

    .line 232
    .line 233
    iget-object p0, v2, LRe/n3;->c:LRe/K2;

    .line 234
    .line 235
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 240
    .line 241
    const-string v0, "Connection attempt already in progress"

    .line 242
    .line 243
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    monitor-exit v2

    .line 247
    return-void

    .line 248
    :catchall_1
    move-exception v0

    .line 249
    move-object p0, v0

    .line 250
    goto :goto_1

    .line 251
    :cond_5
    iget-object v4, v2, LRe/n3;->c:LRe/K2;

    .line 252
    .line 253
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 258
    .line 259
    const-string v5, "Using local app measurement service"

    .line 260
    .line 261
    invoke-virtual {v4, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iput-boolean v1, v2, LRe/n3;->a:Z

    .line 265
    .line 266
    iget-object v1, v2, LRe/n3;->c:LRe/K2;

    .line 267
    .line 268
    iget-object v1, v1, LRe/K2;->c:LRe/n3;

    .line 269
    .line 270
    const/16 v4, 0x81

    .line 271
    .line 272
    invoke-virtual {v3, p0, v0, v1, v4}, Lre/a;->a(Landroid/content/Context;Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 273
    .line 274
    .line 275
    monitor-exit v2

    .line 276
    return-void

    .line 277
    :goto_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 278
    throw p0

    .line 279
    :cond_6
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 284
    .line 285
    const-string v0, "Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest"

    .line 286
    .line 287
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    :cond_7
    :goto_2
    return-void
.end method

.method public final v()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/K2;->c:LRe/n3;

    .line 8
    .line 9
    iget-object v1, v0, LRe/n3;->b:LRe/h0;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, v0, LRe/n3;->b:LRe/h0;

    .line 14
    .line 15
    invoke-virtual {v1}, Lne/b;->k()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget-object v1, v0, LRe/n3;->b:LRe/h0;

    .line 22
    .line 23
    invoke-virtual {v1}, Lne/b;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    :cond_0
    iget-object v1, v0, LRe/n3;->b:LRe/h0;

    .line 30
    .line 31
    invoke-virtual {v1}, Lne/b;->j()V

    .line 32
    .line 33
    .line 34
    :cond_1
    const/4 v1, 0x0

    .line 35
    iput-object v1, v0, LRe/n3;->b:LRe/h0;

    .line 36
    .line 37
    :try_start_0
    invoke-static {}, Lre/a;->b()Lre/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v2, p0, LRe/u1;->a:LRe/R0;

    .line 42
    .line 43
    iget-object v2, v2, LRe/R0;->a:Landroid/content/Context;

    .line 44
    .line 45
    iget-object v3, p0, LRe/K2;->c:LRe/n3;

    .line 46
    .line 47
    invoke-virtual {v0, v2, v3}, Lre/a;->c(Landroid/content/Context;Landroid/content/ServiceConnection;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    :catch_0
    iput-object v1, p0, LRe/K2;->d:LRe/U;

    .line 51
    .line 52
    return-void
.end method

.method public final w()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LRe/K2;->d:LRe/U;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final x()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/K2;->y()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, LRe/o4;->n0()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    sget-object v0, LRe/I;->H0:LRe/S;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v0, v2}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-lt p0, v0, :cond_1

    .line 37
    .line 38
    return v1

    .line 39
    :cond_1
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final y()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/K2;->e:Ljava/lang/Boolean;

    .line 8
    .line 9
    if-nez v0, :cond_d

    .line 10
    .line 11
    invoke-virtual {p0}, LRe/O;->g()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "use_service"

    .line 29
    .line 30
    invoke-interface {v1, v2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v3, 0x0

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_0
    const/4 v1, 0x1

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_1

    .line 59
    .line 60
    goto/16 :goto_7

    .line 61
    .line 62
    :cond_1
    iget-object v4, p0, LRe/u1;->a:LRe/R0;

    .line 63
    .line 64
    invoke-virtual {v4}, LRe/R0;->o()LRe/b0;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v4}, LRe/j0;->n()V

    .line 69
    .line 70
    .line 71
    iget v4, v4, LRe/b0;->x:I

    .line 72
    .line 73
    if-ne v4, v1, :cond_2

    .line 74
    .line 75
    :goto_1
    move v0, v1

    .line 76
    goto/16 :goto_5

    .line 77
    .line 78
    :cond_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 83
    .line 84
    const-string v5, "Checking service availability"

    .line 85
    .line 86
    invoke-virtual {v4, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    sget-object v5, Lje/f;->b:Lje/f;

    .line 94
    .line 95
    iget-object v4, v4, LRe/u1;->a:LRe/R0;

    .line 96
    .line 97
    iget-object v4, v4, LRe/R0;->a:Landroid/content/Context;

    .line 98
    .line 99
    const v6, 0xbdfcb8

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v4, v6}, Lje/f;->b(Landroid/content/Context;I)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_a

    .line 107
    .line 108
    if-eq v4, v1, :cond_9

    .line 109
    .line 110
    const/4 v5, 0x2

    .line 111
    if-eq v4, v5, :cond_6

    .line 112
    .line 113
    const/4 v0, 0x3

    .line 114
    if-eq v4, v0, :cond_5

    .line 115
    .line 116
    const/16 v0, 0x9

    .line 117
    .line 118
    if-eq v4, v0, :cond_4

    .line 119
    .line 120
    const/16 v0, 0x12

    .line 121
    .line 122
    if-eq v4, v0, :cond_3

    .line 123
    .line 124
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 129
    .line 130
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    const-string v4, "Unexpected service status"

    .line 135
    .line 136
    invoke-virtual {v0, v1, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :goto_2
    move v0, v3

    .line 140
    move v1, v0

    .line 141
    goto :goto_5

    .line 142
    :cond_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 147
    .line 148
    const-string v4, "Service updating"

    .line 149
    .line 150
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 159
    .line 160
    const-string v1, "Service invalid"

    .line 161
    .line 162
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_5
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 171
    .line 172
    const-string v1, "Service disabled"

    .line 173
    .line 174
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    iget-object v4, v4, LRe/m0;->y:LRe/o0;

    .line 183
    .line 184
    const-string v5, "Service container out of date"

    .line 185
    .line 186
    invoke-virtual {v4, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-virtual {v4}, LRe/o4;->n0()I

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    const/16 v5, 0x4423

    .line 198
    .line 199
    if-ge v4, v5, :cond_7

    .line 200
    .line 201
    :goto_3
    move v0, v1

    .line 202
    move v1, v3

    .line 203
    goto :goto_5

    .line 204
    :cond_7
    if-nez v0, :cond_8

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_8
    move v1, v3

    .line 208
    :goto_4
    move v0, v3

    .line 209
    goto :goto_5

    .line 210
    :cond_9
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 215
    .line 216
    const-string v4, "Service missing"

    .line 217
    .line 218
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_a
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 227
    .line 228
    const-string v4, "Service available"

    .line 229
    .line 230
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :goto_5
    if-nez v1, :cond_b

    .line 236
    .line 237
    iget-object v4, p0, LRe/u1;->a:LRe/R0;

    .line 238
    .line 239
    iget-object v4, v4, LRe/R0;->g:LRe/j;

    .line 240
    .line 241
    invoke-virtual {v4}, LRe/j;->u()Z

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    if-eqz v4, :cond_b

    .line 246
    .line 247
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 252
    .line 253
    const-string v4, "No way to upload. Consider using the full version of Analytics"

    .line 254
    .line 255
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    goto :goto_6

    .line 259
    :cond_b
    move v3, v0

    .line 260
    :goto_6
    if-eqz v3, :cond_c

    .line 261
    .line 262
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 278
    .line 279
    .line 280
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 281
    .line 282
    .line 283
    :cond_c
    :goto_7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iput-object v0, p0, LRe/K2;->e:Ljava/lang/Boolean;

    .line 288
    .line 289
    :cond_d
    iget-object p0, p0, LRe/K2;->e:Ljava/lang/Boolean;

    .line 290
    .line 291
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 292
    .line 293
    .line 294
    move-result p0

    .line 295
    return p0
.end method

.method public final z()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, LRe/K2;->h:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 19
    .line 20
    const-string v3, "Processing queued up service tasks"

    .line 21
    .line 22
    invoke-virtual {v0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/Runnable;

    .line 40
    .line 41
    :try_start_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception v2

    .line 46
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-string v4, "Task exception while flushing queue"

    .line 51
    .line 52
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 53
    .line 54
    invoke-virtual {v3, v2, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, LRe/K2;->j:LRe/c3;

    .line 62
    .line 63
    invoke-virtual {p0}, LRe/v;->a()V

    .line 64
    .line 65
    .line 66
    return-void
.end method
