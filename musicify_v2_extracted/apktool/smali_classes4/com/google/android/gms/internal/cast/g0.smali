.class public final synthetic Lcom/google/android/gms/internal/cast/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;
.implements Lle/n;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/g0;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lye/a;Lze/j;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/cast/g0;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    instance-of v4, v3, Lx9/u1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lx9/u1;

    .line 15
    .line 16
    iget v5, v4, Lx9/u1;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lx9/u1;->f:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lx9/u1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lx9/u1;-><init>(Lcom/google/android/gms/internal/cast/g0;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lx9/u1;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lx9/u1;->f:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    if-eq v5, v7, :cond_4

    .line 51
    .line 52
    if-eq v5, v6, :cond_3

    .line 53
    .line 54
    if-eq v5, v15, :cond_2

    .line 55
    .line 56
    if-eq v5, v14, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :cond_2
    iget-object v0, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_3
    iget-object v0, v12, Lx9/u1;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljk/D;

    .line 86
    .line 87
    iget-object v2, v12, Lx9/u1;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Lx9/d1;

    .line 93
    .line 94
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v7, v2

    .line 98
    move-object v2, v8

    .line 99
    goto/16 :goto_8

    .line 100
    .line 101
    :catchall_0
    move-exception v0

    .line 102
    move-object v7, v2

    .line 103
    move-object v2, v8

    .line 104
    goto/16 :goto_b

    .line 105
    .line 106
    :catch_0
    move-exception v0

    .line 107
    move-object v7, v2

    .line 108
    move-object v2, v8

    .line 109
    goto/16 :goto_a

    .line 110
    .line 111
    :cond_4
    iget-object v0, v12, Lx9/u1;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v1, v12, Lx9/u1;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v2, Lx9/d1;

    .line 120
    .line 121
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object v7, v1

    .line 125
    move-object v5, v2

    .line 126
    move-object v2, v8

    .line 127
    move-object v1, v0

    .line 128
    move v0, v6

    .line 129
    goto/16 :goto_4

    .line 130
    .line 131
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 135
    .line 136
    const-string v5, "/v1/recommendations/"

    .line 137
    .line 138
    move-object/from16 v9, p4

    .line 139
    .line 140
    invoke-static {v5, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    const-string v9, "GET "

    .line 145
    .line 146
    invoke-static {v9, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 151
    .line 152
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 153
    .line 154
    .line 155
    if-eqz p1, :cond_6

    .line 156
    .line 157
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->longValue()J

    .line 158
    .line 159
    .line 160
    move-result-wide v16

    .line 161
    const-wide/16 v18, 0x0

    .line 162
    .line 163
    cmp-long v11, v16, v18

    .line 164
    .line 165
    if-lez v11, :cond_6

    .line 166
    .line 167
    const-string v11, "X-Dsid"

    .line 168
    .line 169
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-interface {v10, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    :cond_6
    if-eqz v1, :cond_8

    .line 177
    .line 178
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    if-eqz v6, :cond_7

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_7
    const-string v6, "User-Agent"

    .line 186
    .line 187
    invoke-interface {v10, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 191
    .line 192
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_9

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_9
    const-string v1, "Authorization"

    .line 200
    .line 201
    invoke-interface {v10, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    :cond_a
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    iput-object v3, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const-string v1, "GET"

    .line 210
    .line 211
    iput-object v1, v12, Lx9/u1;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput-object v9, v12, Lx9/u1;->c:Ljava/lang/Object;

    .line 214
    .line 215
    iput v7, v12, Lx9/u1;->f:I

    .line 216
    .line 217
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/g0;->a:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v0, Ly9/k;

    .line 220
    .line 221
    move-object v2, v8

    .line 222
    const/4 v8, 0x0

    .line 223
    const/4 v11, 0x0

    .line 224
    move-object v7, v1

    .line 225
    move-object v6, v5

    .line 226
    move-object v1, v9

    .line 227
    move-object v9, v10

    .line 228
    move-object/from16 v10, p5

    .line 229
    .line 230
    move-object v5, v0

    .line 231
    const/4 v0, 0x2

    .line 232
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    if-ne v5, v4, :cond_b

    .line 237
    .line 238
    goto/16 :goto_c

    .line 239
    .line 240
    :cond_b
    move-object/from16 v20, v5

    .line 241
    .line 242
    move-object v5, v3

    .line 243
    move-object/from16 v3, v20

    .line 244
    .line 245
    :goto_4
    check-cast v3, Ljk/D;

    .line 246
    .line 247
    if-eqz v3, :cond_c

    .line 248
    .line 249
    :try_start_1
    iget v6, v3, Ljk/D;->d:I

    .line 250
    .line 251
    new-instance v8, Ljava/lang/Integer;

    .line 252
    .line 253
    invoke-direct {v8, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 254
    .line 255
    .line 256
    goto :goto_7

    .line 257
    :goto_5
    move-object v1, v3

    .line 258
    goto/16 :goto_b

    .line 259
    .line 260
    :goto_6
    move-object v1, v3

    .line 261
    goto :goto_a

    .line 262
    :cond_c
    move-object v8, v2

    .line 263
    :goto_7
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 264
    .line 265
    sget-object v6, LXj/b;->b:LXj/b;

    .line 266
    .line 267
    new-instance v9, Lx9/t1;

    .line 268
    .line 269
    invoke-direct {v9, v3, v1, v8, v2}, Lx9/t1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 270
    .line 271
    .line 272
    iput-object v5, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 273
    .line 274
    iput-object v7, v12, Lx9/u1;->b:Ljava/lang/String;

    .line 275
    .line 276
    iput-object v3, v12, Lx9/u1;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v0, v12, Lx9/u1;->f:I

    .line 279
    .line 280
    invoke-static {v6, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 284
    if-ne v0, v4, :cond_d

    .line 285
    .line 286
    goto/16 :goto_c

    .line 287
    .line 288
    :cond_d
    move-object v1, v3

    .line 289
    move-object v3, v0

    .line 290
    :goto_8
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-eqz v0, :cond_f

    .line 295
    .line 296
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    if-ne v0, v6, :cond_f

    .line 305
    .line 306
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 310
    .line 311
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 312
    .line 313
    sget-object v0, LXj/b;->b:LXj/b;

    .line 314
    .line 315
    new-instance v5, Lx9/e1;

    .line 316
    .line 317
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 318
    .line 319
    .line 320
    iput-object v3, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v2, v12, Lx9/u1;->b:Ljava/lang/String;

    .line 323
    .line 324
    iput-object v2, v12, Lx9/u1;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v15, v12, Lx9/u1;->f:I

    .line 327
    .line 328
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-ne v0, v4, :cond_e

    .line 333
    .line 334
    goto :goto_c

    .line 335
    :cond_e
    move-object/from16 v20, v3

    .line 336
    .line 337
    move-object v3, v0

    .line 338
    move-object/from16 v0, v20

    .line 339
    .line 340
    :goto_9
    check-cast v3, Lkotlin/Unit;

    .line 341
    .line 342
    return-object v0

    .line 343
    :cond_f
    if-eqz v1, :cond_10

    .line 344
    .line 345
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 346
    .line 347
    .line 348
    :cond_10
    return-object v3

    .line 349
    :catchall_1
    move-exception v0

    .line 350
    goto :goto_5

    .line 351
    :catch_1
    move-exception v0

    .line 352
    goto :goto_6

    .line 353
    :goto_a
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 354
    .line 355
    .line 356
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 357
    .line 358
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 362
    :catchall_2
    move-exception v0

    .line 363
    :goto_b
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    if-eqz v3, :cond_12

    .line 368
    .line 369
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    if-ne v3, v6, :cond_12

    .line 378
    .line 379
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 383
    .line 384
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 385
    .line 386
    sget-object v3, LXj/b;->b:LXj/b;

    .line 387
    .line 388
    new-instance v5, Lx9/e1;

    .line 389
    .line 390
    invoke-direct {v5, v1, v2}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 391
    .line 392
    .line 393
    iput-object v0, v12, Lx9/u1;->a:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v2, v12, Lx9/u1;->b:Ljava/lang/String;

    .line 396
    .line 397
    iput-object v2, v12, Lx9/u1;->c:Ljava/lang/Object;

    .line 398
    .line 399
    iput v14, v12, Lx9/u1;->f:I

    .line 400
    .line 401
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v3

    .line 405
    if-ne v3, v4, :cond_11

    .line 406
    .line 407
    :goto_c
    return-object v4

    .line 408
    :cond_11
    :goto_d
    check-cast v3, Lkotlin/Unit;

    .line 409
    .line 410
    goto :goto_e

    .line 411
    :cond_12
    if-eqz v1, :cond_13

    .line 412
    .line 413
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 414
    .line 415
    .line 416
    :cond_13
    :goto_e
    throw v0
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LJe/V;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    new-instance v0, Lye/b;

    .line 6
    .line 7
    invoke-direct {v0, p2}, Lye/b;-><init>(LVe/l;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LJe/X;

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object v1, p1, LJe/a;->g:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p2, v1}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget v1, LJe/p;->a:I

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/g0;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lze/j;

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {p0, p2, v1}, Lze/j;->writeToParcel(Landroid/os/Parcel;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :try_start_0
    iget-object p1, p1, LJe/a;->f:Landroid/os/IBinder;

    .line 47
    .line 48
    invoke-interface {p1, v0, p2, p0, v1}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/os/Parcel;->readException()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/os/Parcel;->recycle()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/os/Parcel;->recycle()V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p1, Lce/e;->n:Lge/b;

    .line 4
    .line 5
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p1, v1, v0, v0, v0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/g0;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/google/android/gms/internal/cast/e0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
