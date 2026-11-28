.class public final LU9/d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU9/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final a:LU9/a;

.field public final synthetic b:LU9/d;


# direct methods
.method public constructor <init>(LU9/d;LU9/a;LU9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU9/d$b;->b:LU9/d;

    .line 5
    .line 6
    iput-object p2, p0, LU9/d$b;->a:LU9/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, v0, LU9/d$b;->a:LU9/a;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v4, v2, LU9/a;->b:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-virtual {v3, v4, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {v3}, LU9/a;->a(Landroid/database/Cursor;)LF/a;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-object v6, v0, LU9/d$b;->b:LU9/d;

    .line 33
    .line 34
    iget-object v0, v6, LU9/d;->c:LU9/a;

    .line 35
    .line 36
    invoke-virtual {v0}, LU9/a;->b()J

    .line 37
    .line 38
    .line 39
    move-result-wide v7

    .line 40
    invoke-virtual {v3}, LF/a;->values()Ljava/util/Collection;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, LF/a$e;

    .line 45
    .line 46
    new-instance v9, Ljava/util/ArrayList;

    .line 47
    .line 48
    iget-object v10, v0, LF/a$e;->a:LF/a;

    .line 49
    .line 50
    iget v10, v10, LF/b0;->c:I

    .line 51
    .line 52
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, LF/a$e;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    const-string v12, "value"

    .line 64
    .line 65
    const-string v13, "key"

    .line 66
    .line 67
    const-string v14, "tstm"

    .line 68
    .line 69
    const-string v15, "plct"

    .line 70
    .line 71
    const-string v5, "hbpl"

    .line 72
    .line 73
    const-string v11, "bktm"

    .line 74
    .line 75
    move-object/from16 v16, v0

    .line 76
    .line 77
    const-string v0, "ordinal"

    .line 78
    .line 79
    move-object/from16 v17, v3

    .line 80
    .line 81
    if-eqz v10, :cond_1

    .line 82
    .line 83
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    check-cast v10, LU9/b;

    .line 88
    .line 89
    iget-object v3, v10, LU9/b;->a:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v18

    .line 95
    if-eqz v18, :cond_0

    .line 96
    .line 97
    new-instance v0, Ljava/lang/String;

    .line 98
    .line 99
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 100
    .line 101
    invoke-virtual {v1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    const/4 v10, 0x0

    .line 106
    invoke-static {v5, v10}, Landroid/util/Base64;->encode([BI)[B

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-direct {v0, v5, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 111
    .line 112
    .line 113
    const-string v3, "BookKeeper reporting found a payload with adamId null or empty the guid is "

    .line 114
    .line 115
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v0}, Ldc/c;->b(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    move-object/from16 v0, v16

    .line 123
    .line 124
    move-object/from16 v3, v17

    .line 125
    .line 126
    :goto_1
    const/4 v5, 0x0

    .line 127
    goto :goto_0

    .line 128
    :cond_0
    move-wide/from16 v18, v7

    .line 129
    .line 130
    iget-wide v7, v10, LU9/b;->e:J

    .line 131
    .line 132
    move-object/from16 v20, v1

    .line 133
    .line 134
    new-instance v1, Ljava/util/HashMap;

    .line 135
    .line 136
    move-wide/from16 v21, v7

    .line 137
    .line 138
    const/4 v7, 0x4

    .line 139
    invoke-direct {v1, v7}, Ljava/util/HashMap;-><init>(I)V

    .line 140
    .line 141
    .line 142
    iget-wide v7, v10, LU9/b;->b:J

    .line 143
    .line 144
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    invoke-virtual {v1, v11, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    iget-boolean v7, v10, LU9/b;->c:Z

    .line 152
    .line 153
    invoke-static {v7}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    invoke-virtual {v1, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    iget-wide v7, v10, LU9/b;->d:J

    .line 161
    .line 162
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v1, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    invoke-static/range {v21 .. v22}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    invoke-virtual {v1, v14, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 177
    .line 178
    const/4 v7, 0x4

    .line 179
    invoke-direct {v5, v7}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 180
    .line 181
    .line 182
    invoke-interface {v5, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    const-string v3, "op"

    .line 186
    .line 187
    const-string v7, "put"

    .line 188
    .line 189
    invoke-interface {v5, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    invoke-static/range {v21 .. v22}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-interface {v5, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/c;->a:Ljava/util/logging/Logger;

    .line 200
    .line 201
    new-instance v0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 202
    .line 203
    const/4 v10, 0x0

    .line 204
    invoke-direct {v0, v10}, Lcom/apple/android/music/storeapi/bplist/a;-><init>(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/c;->h(Lcom/apple/android/music/storeapi/bplist/a;)[B

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-interface {v5, v12, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-object/from16 v0, v16

    .line 221
    .line 222
    move-object/from16 v3, v17

    .line 223
    .line 224
    move-wide/from16 v7, v18

    .line 225
    .line 226
    move-object/from16 v1, v20

    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_1
    move-wide/from16 v18, v7

    .line 230
    .line 231
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 232
    .line 233
    const/4 v7, 0x4

    .line 234
    invoke-direct {v1, v7}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    if-nez v3, :cond_2

    .line 242
    .line 243
    const-string v3, "ops"

    .line 244
    .line 245
    invoke-interface {v1, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    :cond_2
    invoke-static/range {v18 .. v19}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    const-string v7, "version"

    .line 253
    .line 254
    invoke-interface {v1, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    const-string v3, "domain"

    .line 258
    .line 259
    const-string v8, "com.apple.upp"

    .line 260
    .line 261
    invoke-interface {v1, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    const-string v3, "conflict-detection"

    .line 265
    .line 266
    invoke-interface {v1, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 270
    .line 271
    .line 272
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/c;->a:Ljava/util/logging/Logger;

    .line 273
    .line 274
    new-instance v0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 275
    .line 276
    const/4 v10, 0x0

    .line 277
    invoke-direct {v0, v10}, Lcom/apple/android/music/storeapi/bplist/a;-><init>(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/c;->h(Lcom/apple/android/music/storeapi/bplist/a;)[B

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    new-instance v1, Ltb/c$a;

    .line 288
    .line 289
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 290
    .line 291
    .line 292
    sget-object v3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 293
    .line 294
    invoke-virtual {v1, v3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 295
    .line 296
    .line 297
    const-string v3, "kvs-sync.com.apple.upp"

    .line 298
    .line 299
    iput-object v3, v1, Ltb/c$a;->a:Ljava/lang/String;

    .line 300
    .line 301
    const-string v3, "Content-Type"

    .line 302
    .line 303
    const-string v8, "application/x-plist"

    .line 304
    .line 305
    invoke-virtual {v1, v3, v8}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    invoke-virtual {v3}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-virtual {v3}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    const-string v8, "guid"

    .line 321
    .line 322
    invoke-virtual {v1, v8, v3}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v1, v0}, Ltb/c$a;->b([B)V

    .line 329
    .line 330
    .line 331
    iget-object v0, v1, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 332
    .line 333
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v1}, Ltb/c$a;->a()Ltb/b;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    sget-object v1, LNj/Y;->b:LNj/T0;

    .line 341
    .line 342
    invoke-virtual {v0, v1}, Ltb/c;->b(LNj/T0;)Ltb/f;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-static {v0}, LH1/n;->i(Ltb/f;)V

    .line 347
    .line 348
    .line 349
    iget-object v0, v0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 350
    .line 351
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsInputStream()Ljava/io/InputStream;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-static {v0}, LPb/e;->c(Ljava/io/InputStream;)Ljava/util/Map;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-interface {v0, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    const-wide/16 v8, -0x1

    .line 364
    .line 365
    if-eqz v1, :cond_3

    .line 366
    .line 367
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    instance-of v3, v1, Ljava/lang/Long;

    .line 372
    .line 373
    if-eqz v3, :cond_3

    .line 374
    .line 375
    check-cast v1, Ljava/lang/Long;

    .line 376
    .line 377
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 378
    .line 379
    .line 380
    move-result-wide v8

    .line 381
    :cond_3
    const-string v1, "status"

    .line 382
    .line 383
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v3

    .line 387
    if-eqz v3, :cond_4

    .line 388
    .line 389
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    instance-of v3, v1, Ljava/lang/Long;

    .line 394
    .line 395
    if-eqz v3, :cond_4

    .line 396
    .line 397
    check-cast v1, Ljava/lang/Long;

    .line 398
    .line 399
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    :cond_4
    const-string v1, "peer-ops"

    .line 403
    .line 404
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    check-cast v0, Ljava/util/Map;

    .line 409
    .line 410
    move-wide/from16 v20, v8

    .line 411
    .line 412
    const-wide/16 v8, 0x0

    .line 413
    .line 414
    if-eqz v0, :cond_d

    .line 415
    .line 416
    const-string v1, "puts"

    .line 417
    .line 418
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v3

    .line 422
    if-eqz v3, :cond_d

    .line 423
    .line 424
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    check-cast v0, Ljava/util/List;

    .line 429
    .line 430
    if-eqz v0, :cond_d

    .line 431
    .line 432
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    if-eqz v0, :cond_d

    .line 441
    .line 442
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    check-cast v0, Ljava/util/Map;

    .line 447
    .line 448
    if-eqz v0, :cond_a

    .line 449
    .line 450
    :try_start_0
    invoke-interface {v0, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v3

    .line 454
    if-eqz v3, :cond_a

    .line 455
    .line 456
    invoke-interface {v0, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    if-eqz v3, :cond_a

    .line 461
    .line 462
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    check-cast v3, Ljava/lang/String;

    .line 467
    .line 468
    new-instance v10, LU9/b;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5

    .line 469
    .line 470
    :try_start_1
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 471
    .line 472
    .line 473
    iput-object v3, v10, LU9/b;->a:Ljava/lang/String;

    .line 474
    .line 475
    iput-wide v8, v10, LU9/b;->b:J
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4

    .line 476
    .line 477
    const/4 v3, 0x0

    .line 478
    :try_start_2
    iput-boolean v3, v10, LU9/b;->c:Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 479
    .line 480
    :try_start_3
    iput-wide v8, v10, LU9/b;->d:J
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_4

    .line 481
    .line 482
    move-wide/from16 v22, v8

    .line 483
    .line 484
    :try_start_4
    invoke-virtual {v10}, LU9/b;->a()J

    .line 485
    .line 486
    .line 487
    move-result-wide v8

    .line 488
    iput-wide v8, v10, LU9/b;->e:J
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 489
    .line 490
    :try_start_5
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    check-cast v0, [B

    .line 495
    .line 496
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/b;->b([B)Lcom/apple/android/music/storeapi/bplist/a;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    iget-object v0, v0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 501
    .line 502
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 503
    .line 504
    .line 505
    move-result v3
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 506
    if-lez v3, :cond_5

    .line 507
    .line 508
    const/4 v3, 0x0

    .line 509
    :try_start_6
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v8

    .line 513
    instance-of v8, v8, Ljava/util/Map;

    .line 514
    .line 515
    if-eqz v8, :cond_6

    .line 516
    .line 517
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    check-cast v0, Ljava/util/Map;

    .line 522
    .line 523
    goto :goto_3

    .line 524
    :cond_5
    const/4 v3, 0x0

    .line 525
    :cond_6
    const/4 v0, 0x0

    .line 526
    :goto_3
    invoke-interface {v0, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v8

    .line 530
    if-eqz v8, :cond_7

    .line 531
    .line 532
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v8

    .line 536
    check-cast v8, Ljava/lang/Double;

    .line 537
    .line 538
    invoke-virtual {v8}, Ljava/lang/Double;->longValue()J

    .line 539
    .line 540
    .line 541
    move-result-wide v8

    .line 542
    iput-wide v8, v10, LU9/b;->b:J

    .line 543
    .line 544
    goto :goto_4

    .line 545
    :catch_0
    move-exception v0

    .line 546
    goto :goto_7

    .line 547
    :cond_7
    :goto_4
    invoke-interface {v0, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v8

    .line 551
    if-eqz v8, :cond_8

    .line 552
    .line 553
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v8

    .line 557
    check-cast v8, Ljava/lang/Boolean;

    .line 558
    .line 559
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 560
    .line 561
    .line 562
    move-result v8

    .line 563
    iput-boolean v8, v10, LU9/b;->c:Z

    .line 564
    .line 565
    :cond_8
    invoke-interface {v0, v15}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    move-result v8

    .line 569
    if-eqz v8, :cond_9

    .line 570
    .line 571
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v8

    .line 575
    check-cast v8, Ljava/lang/Long;

    .line 576
    .line 577
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 578
    .line 579
    .line 580
    move-result-wide v8

    .line 581
    iput-wide v8, v10, LU9/b;->d:J

    .line 582
    .line 583
    :cond_9
    invoke-interface {v0, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v8

    .line 587
    if-eqz v8, :cond_b

    .line 588
    .line 589
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    check-cast v0, Ljava/lang/Double;

    .line 594
    .line 595
    invoke-virtual {v0}, Ljava/lang/Double;->longValue()J

    .line 596
    .line 597
    .line 598
    move-result-wide v8

    .line 599
    iput-wide v8, v10, LU9/b;->e:J
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    .line 600
    .line 601
    goto :goto_9

    .line 602
    :catch_1
    move-exception v0

    .line 603
    const/4 v3, 0x0

    .line 604
    goto :goto_7

    .line 605
    :catch_2
    move-exception v0

    .line 606
    goto :goto_6

    .line 607
    :catch_3
    move-exception v0

    .line 608
    move-wide/from16 v22, v8

    .line 609
    .line 610
    goto :goto_5

    .line 611
    :catch_4
    move-exception v0

    .line 612
    move-wide/from16 v22, v8

    .line 613
    .line 614
    goto :goto_6

    .line 615
    :goto_5
    const/4 v10, 0x0

    .line 616
    goto :goto_7

    .line 617
    :catch_5
    move-exception v0

    .line 618
    move-wide/from16 v22, v8

    .line 619
    .line 620
    :goto_6
    const/4 v3, 0x0

    .line 621
    goto :goto_5

    .line 622
    :cond_a
    move-wide/from16 v22, v8

    .line 623
    .line 624
    const/4 v3, 0x0

    .line 625
    goto :goto_8

    .line 626
    :goto_7
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 627
    .line 628
    .line 629
    goto :goto_9

    .line 630
    :goto_8
    const/4 v10, 0x0

    .line 631
    :cond_b
    :goto_9
    if-eqz v10, :cond_c

    .line 632
    .line 633
    iget-object v0, v6, LU9/d;->c:LU9/a;

    .line 634
    .line 635
    invoke-virtual {v0, v10}, LU9/a;->c(LU9/b;)V

    .line 636
    .line 637
    .line 638
    :cond_c
    move-wide/from16 v8, v22

    .line 639
    .line 640
    goto/16 :goto_2

    .line 641
    .line 642
    :cond_d
    move-wide/from16 v22, v8

    .line 643
    .line 644
    iget-object v0, v6, LU9/d;->c:LU9/a;

    .line 645
    .line 646
    cmp-long v1, v20, v22

    .line 647
    .line 648
    if-lez v1, :cond_e

    .line 649
    .line 650
    invoke-virtual {v0}, LU9/a;->b()J

    .line 651
    .line 652
    .line 653
    move-result-wide v5

    .line 654
    cmp-long v1, v20, v5

    .line 655
    .line 656
    if-lez v1, :cond_f

    .line 657
    .line 658
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v1

    .line 662
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 667
    .line 668
    .line 669
    :try_start_7
    new-instance v0, Landroid/content/ContentValues;

    .line 670
    .line 671
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v0, v13, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    invoke-virtual {v0, v12, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 678
    .line 679
    .line 680
    const-string v1, "bookkeeperskeyvalue"

    .line 681
    .line 682
    const/4 v5, 0x0

    .line 683
    invoke-virtual {v3, v1, v5, v0}, Landroid/database/sqlite/SQLiteDatabase;->replace(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 684
    .line 685
    .line 686
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 687
    .line 688
    .line 689
    :catch_6
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 690
    .line 691
    .line 692
    goto :goto_a

    .line 693
    :catchall_0
    move-exception v0

    .line 694
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 695
    .line 696
    .line 697
    throw v0

    .line 698
    :cond_e
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    .line 700
    .line 701
    :cond_f
    :goto_a
    invoke-virtual/range {v17 .. v17}, LF/b0;->isEmpty()Z

    .line 702
    .line 703
    .line 704
    move-result v0

    .line 705
    if-nez v0, :cond_10

    .line 706
    .line 707
    cmp-long v0, v20, v18

    .line 708
    .line 709
    if-lez v0, :cond_12

    .line 710
    .line 711
    :cond_10
    invoke-virtual/range {v17 .. v17}, LF/a;->entrySet()Ljava/util/Set;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    check-cast v0, LF/a$a;

    .line 716
    .line 717
    invoke-virtual {v0}, LF/a$a;->iterator()Ljava/util/Iterator;

    .line 718
    .line 719
    .line 720
    move-result-object v0

    .line 721
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    if-eqz v1, :cond_12

    .line 726
    .line 727
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v1

    .line 731
    check-cast v1, Ljava/util/Map$Entry;

    .line 732
    .line 733
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    const/4 v5, 0x0

    .line 738
    invoke-virtual {v3, v4, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    invoke-static {v3}, LU9/a;->a(Landroid/database/Cursor;)LF/a;

    .line 743
    .line 744
    .line 745
    move-result-object v3

    .line 746
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v6

    .line 750
    invoke-virtual {v3, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    move-result-object v3

    .line 754
    if-eqz v3, :cond_11

    .line 755
    .line 756
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v3

    .line 760
    check-cast v3, Ljava/lang/String;

    .line 761
    .line 762
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v1

    .line 766
    check-cast v1, LU9/b;

    .line 767
    .line 768
    invoke-virtual {v2, v1}, LU9/a;->c(LU9/b;)V

    .line 769
    .line 770
    .line 771
    goto :goto_b

    .line 772
    :cond_11
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v1

    .line 776
    check-cast v1, Ljava/lang/String;

    .line 777
    .line 778
    goto :goto_b

    .line 779
    :cond_12
    return-void
.end method
