.class public final Lyi/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lyi/i0;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(Ljava/lang/Class;)LJi/j;
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LJi/j;"
        }
    .end annotation

    .line 1
    const/4 v1, 0x2

    .line 2
    const/4 v2, 0x0

    .line 3
    const-string v3, "<this>"

    .line 4
    .line 5
    move-object/from16 v4, p0

    .line 6
    .line 7
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v4}, LKi/f;->d(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    new-instance v4, Lyi/q0;

    .line 15
    .line 16
    invoke-direct {v4, v3}, Lyi/q0;-><init>(Ljava/lang/ClassLoader;)V

    .line 17
    .line 18
    .line 19
    sget-object v5, Lyi/i0;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    invoke-virtual {v5, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    check-cast v6, Ljava/lang/ref/WeakReference;

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    check-cast v7, LJi/j;

    .line 34
    .line 35
    if-eqz v7, :cond_0

    .line 36
    .line 37
    return-object v7

    .line 38
    :cond_0
    invoke-virtual {v5, v4, v6}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    new-instance v11, LJi/g;

    .line 42
    .line 43
    invoke-direct {v11, v3}, LJi/g;-><init>(Ljava/lang/ClassLoader;)V

    .line 44
    .line 45
    .line 46
    new-instance v6, LJi/g;

    .line 47
    .line 48
    const-class v7, Lkotlin/Unit;

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    const-string v8, "getClassLoader(...)"

    .line 55
    .line 56
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {v6, v7}, LJi/g;-><init>(Ljava/lang/ClassLoader;)V

    .line 60
    .line 61
    .line 62
    new-instance v10, LJi/d;

    .line 63
    .line 64
    invoke-direct {v10, v3}, LJi/d;-><init>(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance v7, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v8, "runtime module for "

    .line 70
    .line 71
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    sget-object v18, LJi/i;->b:LJi/i;

    .line 82
    .line 83
    sget-object v17, LJi/k;->a:LJi/k;

    .line 84
    .line 85
    const-string v7, "moduleName"

    .line 86
    .line 87
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance v9, Ltj/c;

    .line 91
    .line 92
    const-string v7, "DeserializationComponentsForJava.ModuleData"

    .line 93
    .line 94
    invoke-direct {v9, v7}, Ltj/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v7, LDi/k;

    .line 98
    .line 99
    sget-object v8, LDi/k$a;->FROM_DEPENDENCIES:LDi/k$a;

    .line 100
    .line 101
    invoke-direct {v7, v9, v8}, LDi/k;-><init>(Ltj/c;LDi/k$a;)V

    .line 102
    .line 103
    .line 104
    new-instance v14, LHi/N;

    .line 105
    .line 106
    new-instance v8, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    const-string v12, "<"

    .line 109
    .line 110
    invoke-direct {v8, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const/16 v3, 0x3e

    .line 117
    .line 118
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-static {v3}, Ldj/f;->q(Ljava/lang/String;)Ldj/f;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    const/16 v8, 0x38

    .line 130
    .line 131
    invoke-direct {v14, v3, v9, v7, v8}, LHi/N;-><init>(Ldj/f;Ltj/c;LBi/m;I)V

    .line 132
    .line 133
    .line 134
    iget-object v3, v9, Ltj/c;->a:Ltj/k;

    .line 135
    .line 136
    invoke-interface {v3}, Ltj/k;->lock()V

    .line 137
    .line 138
    .line 139
    :try_start_0
    iget-object v8, v7, LBi/m;->a:LHi/N;

    .line 140
    .line 141
    if-nez v8, :cond_7

    .line 142
    .line 143
    iput-object v14, v7, LBi/m;->a:LHi/N;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    .line 145
    invoke-interface {v3}, Ltj/k;->unlock()V

    .line 146
    .line 147
    .line 148
    new-instance v3, LDi/i;

    .line 149
    .line 150
    invoke-direct {v3, v14, v2}, LDi/i;-><init>(Ljava/lang/Object;I)V

    .line 151
    .line 152
    .line 153
    iput-object v3, v7, LDi/k;->f:LDi/i;

    .line 154
    .line 155
    new-instance v12, LWi/m;

    .line 156
    .line 157
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 158
    .line 159
    .line 160
    new-instance v3, Lsa/d;

    .line 161
    .line 162
    invoke-direct {v3, v1}, Lsa/d;-><init>(I)V

    .line 163
    .line 164
    .line 165
    new-instance v8, LEi/H;

    .line 166
    .line 167
    invoke-direct {v8, v9, v14}, LEi/H;-><init>(Ltj/c;LEi/D;)V

    .line 168
    .line 169
    .line 170
    sget-object v19, LWi/z$a;->a:LWi/z$a;

    .line 171
    .line 172
    new-instance v13, LQi/c;

    .line 173
    .line 174
    move-object v15, v13

    .line 175
    sget-object v13, LOi/n;->a:LOi/n$a;

    .line 176
    .line 177
    move-object/from16 v16, v15

    .line 178
    .line 179
    sget-object v15, LOi/i;->a:LOi/i;

    .line 180
    .line 181
    const/16 v33, 0x1

    .line 182
    .line 183
    new-instance v0, LW/K;

    .line 184
    .line 185
    sget-object v31, Lbi/x;->a:Lbi/x;

    .line 186
    .line 187
    invoke-direct {v0, v9}, LW/K;-><init>(Ltj/c;)V

    .line 188
    .line 189
    .line 190
    sget-object v20, LEi/e0$a;->a:LEi/e0$a;

    .line 191
    .line 192
    sget-object v21, LMi/b;->a:LMi/b;

    .line 193
    .line 194
    move/from16 v34, v2

    .line 195
    .line 196
    new-instance v2, LBi/r;

    .line 197
    .line 198
    invoke-direct {v2, v14, v8}, LBi/r;-><init>(LHi/N;LEi/H;)V

    .line 199
    .line 200
    .line 201
    new-instance v1, LNi/c;

    .line 202
    .line 203
    move-object/from16 p0, v0

    .line 204
    .line 205
    sget-object v0, LNi/w;->d:LNi/w;

    .line 206
    .line 207
    move-object/from16 v23, v2

    .line 208
    .line 209
    const-string v2, "javaTypeEnhancementState"

    .line 210
    .line 211
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-direct {v1, v0}, LNi/a;-><init>(LNi/w;)V

    .line 215
    .line 216
    .line 217
    new-instance v25, LVi/Y;

    .line 218
    .line 219
    sget-object v27, LQi/d;->a:LQi/d;

    .line 220
    .line 221
    invoke-direct/range {v25 .. v25}, Ljava/lang/Object;-><init>()V

    .line 222
    .line 223
    .line 224
    sget-object v26, LNi/p;->a:LNi/p;

    .line 225
    .line 226
    sget-object v2, Lvj/n;->b:Lvj/n$a;

    .line 227
    .line 228
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    sget-object v28, Lvj/n$a;->b:Lvj/o;

    .line 232
    .line 233
    new-instance v2, LRe/M;

    .line 234
    .line 235
    move-object/from16 v29, v0

    .line 236
    .line 237
    const/4 v0, 0x3

    .line 238
    invoke-direct {v2, v0}, LRe/M;-><init>(I)V

    .line 239
    .line 240
    .line 241
    move-object/from16 v24, v1

    .line 242
    .line 243
    move-object/from16 v30, v2

    .line 244
    .line 245
    move-object v0, v8

    .line 246
    move-object/from16 v22, v14

    .line 247
    .line 248
    move-object/from16 v8, v16

    .line 249
    .line 250
    move-object/from16 v14, v18

    .line 251
    .line 252
    move-object/from16 v16, p0

    .line 253
    .line 254
    move-object/from16 v18, v3

    .line 255
    .line 256
    invoke-direct/range {v8 .. v30}, LQi/c;-><init>(Ltj/c;LJi/d;LJi/g;LWi/m;LOi/n$a;LJi/i;LOi/i;LW/K;LJi/k;Lsa/d;LWi/z;LEi/e0$a;LMi/b;LHi/N;LBi/r;LNi/c;LVi/Y;LNi/p;LQi/d;Lvj/o;LNi/w;LRe/M;)V

    .line 257
    .line 258
    .line 259
    move-object v15, v8

    .line 260
    move-object v1, v12

    .line 261
    move-object/from16 v2, v18

    .line 262
    .line 263
    move-object/from16 v25, v28

    .line 264
    .line 265
    move-object/from16 v18, v14

    .line 266
    .line 267
    move-object/from16 v14, v22

    .line 268
    .line 269
    new-instance v3, LQi/h;

    .line 270
    .line 271
    invoke-direct {v3, v15}, LQi/h;-><init>(LQi/c;)V

    .line 272
    .line 273
    .line 274
    sget-object v8, Lcj/e;->g:Lcj/e;

    .line 275
    .line 276
    const-string v10, "jvmMetadataVersion"

    .line 277
    .line 278
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    new-instance v15, LWi/n;

    .line 282
    .line 283
    invoke-direct {v15, v11, v1}, LWi/n;-><init>(LJi/g;LWi/m;)V

    .line 284
    .line 285
    .line 286
    new-instance v10, LWi/j;

    .line 287
    .line 288
    invoke-direct {v10, v14, v0, v9, v11}, LWi/j;-><init>(LHi/N;LEi/H;Ltj/c;LJi/g;)V

    .line 289
    .line 290
    .line 291
    iput-object v8, v10, LWi/j;->f:Lcj/e;

    .line 292
    .line 293
    sget-object v8, Luj/m;->a:Luj/m;

    .line 294
    .line 295
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v27

    .line 299
    iget-object v8, v14, LHi/N;->d:LBi/m;

    .line 300
    .line 301
    instance-of v12, v8, LDi/k;

    .line 302
    .line 303
    if-eqz v12, :cond_2

    .line 304
    .line 305
    check-cast v8, LDi/k;

    .line 306
    .line 307
    goto :goto_0

    .line 308
    :cond_2
    const/4 v8, 0x0

    .line 309
    :goto_0
    new-instance v12, Lqj/l;

    .line 310
    .line 311
    sget-object v19, LWi/o;->a:LWi/o;

    .line 312
    .line 313
    if-eqz v8, :cond_3

    .line 314
    .line 315
    invoke-virtual {v8}, LDi/k;->L()LDi/t;

    .line 316
    .line 317
    .line 318
    move-result-object v13

    .line 319
    if-eqz v13, :cond_3

    .line 320
    .line 321
    :goto_1
    move-object/from16 v22, v13

    .line 322
    .line 323
    goto :goto_2

    .line 324
    :cond_3
    sget-object v13, LGi/a$a;->a:LGi/a$a;

    .line 325
    .line 326
    goto :goto_1

    .line 327
    :goto_2
    if-eqz v8, :cond_4

    .line 328
    .line 329
    invoke-virtual {v8}, LDi/k;->L()LDi/t;

    .line 330
    .line 331
    .line 332
    move-result-object v8

    .line 333
    if-eqz v8, :cond_4

    .line 334
    .line 335
    :goto_3
    move-object/from16 v23, v8

    .line 336
    .line 337
    goto :goto_4

    .line 338
    :cond_4
    sget-object v8, LGi/c$b;->a:LGi/c$b;

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :goto_4
    sget-object v24, Lcj/h;->a:Lej/f;

    .line 342
    .line 343
    new-instance v8, LW/K;

    .line 344
    .line 345
    invoke-direct {v8, v9}, LW/K;-><init>(Ltj/c;)V

    .line 346
    .line 347
    .line 348
    sget-object v28, Lqj/u;->a:Lqj/u;

    .line 349
    .line 350
    move-object/from16 v21, v0

    .line 351
    .line 352
    move-object/from16 v17, v3

    .line 353
    .line 354
    move-object/from16 v26, v8

    .line 355
    .line 356
    move-object v13, v9

    .line 357
    move-object/from16 v16, v10

    .line 358
    .line 359
    move-object/from16 v20, v31

    .line 360
    .line 361
    invoke-direct/range {v12 .. v28}, Lqj/l;-><init>(Ltj/c;LEi/D;Lqj/i;Lqj/d;LEi/O;Lqj/r;Lqj/s;Ljava/lang/Iterable;LEi/H;LGi/a;LGi/c;Lej/f;Lvj/n;LW/K;Ljava/util/List;Lqj/q;)V

    .line 362
    .line 363
    .line 364
    iput-object v12, v1, LWi/m;->a:Lqj/l;

    .line 365
    .line 366
    new-instance v8, LL3/p;

    .line 367
    .line 368
    invoke-direct {v8, v3}, LL3/p;-><init>(Ljava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    iput-object v8, v2, Lsa/d;->b:Ljava/lang/Object;

    .line 372
    .line 373
    new-instance v2, LDi/x;

    .line 374
    .line 375
    invoke-virtual {v7}, LDi/k;->L()LDi/t;

    .line 376
    .line 377
    .line 378
    move-result-object v8

    .line 379
    invoke-virtual {v7}, LDi/k;->L()LDi/t;

    .line 380
    .line 381
    .line 382
    move-result-object v7

    .line 383
    new-instance v10, LW/K;

    .line 384
    .line 385
    invoke-direct {v10, v9}, LW/K;-><init>(Ltj/c;)V

    .line 386
    .line 387
    .line 388
    const-string v13, "additionalClassPartsProvider"

    .line 389
    .line 390
    invoke-static {v8, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const-string v13, "platformDependentDeclarationFilter"

    .line 394
    .line 395
    invoke-static {v7, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-direct {v2, v9, v6, v14}, Lqj/b;-><init>(Ltj/c;LJi/g;LHi/N;)V

    .line 399
    .line 400
    .line 401
    new-instance v19, Lqj/l;

    .line 402
    .line 403
    new-instance v6, Lcom/google/android/gms/internal/cast/B0;

    .line 404
    .line 405
    invoke-direct {v6, v2}, Lcom/google/android/gms/internal/cast/B0;-><init>(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    new-instance v13, Lqj/e;

    .line 409
    .line 410
    sget-object v15, Lrj/a;->m:Lrj/a;

    .line 411
    .line 412
    invoke-direct {v13, v14, v0, v15}, Lqj/e;-><init>(LEi/D;LEi/H;Lrj/a;)V

    .line 413
    .line 414
    .line 415
    move-object/from16 v21, v0

    .line 416
    .line 417
    new-instance v0, LCi/a;

    .line 418
    .line 419
    invoke-direct {v0, v9, v14}, LCi/a;-><init>(Ltj/c;LHi/N;)V

    .line 420
    .line 421
    .line 422
    move-object/from16 p0, v0

    .line 423
    .line 424
    new-instance v0, LDi/g;

    .line 425
    .line 426
    invoke-direct {v0, v9, v14}, LDi/g;-><init>(Ltj/c;LHi/N;)V

    .line 427
    .line 428
    .line 429
    move-object/from16 v16, v0

    .line 430
    .line 431
    move-object/from16 v24, v2

    .line 432
    .line 433
    const/4 v0, 0x2

    .line 434
    new-array v2, v0, [LGi/b;

    .line 435
    .line 436
    aput-object p0, v2, v34

    .line 437
    .line 438
    aput-object v16, v2, v33

    .line 439
    .line 440
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    check-cast v0, Ljava/lang/Iterable;

    .line 445
    .line 446
    iget-object v2, v15, Lpj/a;->a:Lej/f;

    .line 447
    .line 448
    const/high16 v32, 0x40000

    .line 449
    .line 450
    move-object/from16 v29, v2

    .line 451
    .line 452
    move-object/from16 v22, v6

    .line 453
    .line 454
    move-object/from16 v28, v7

    .line 455
    .line 456
    move-object/from16 v27, v8

    .line 457
    .line 458
    move-object/from16 v20, v9

    .line 459
    .line 460
    move-object/from16 v31, v10

    .line 461
    .line 462
    move-object/from16 v23, v13

    .line 463
    .line 464
    move-object/from16 v26, v21

    .line 465
    .line 466
    move-object/from16 v30, v25

    .line 467
    .line 468
    move-object/from16 v25, v0

    .line 469
    .line 470
    move-object/from16 v21, v14

    .line 471
    .line 472
    invoke-direct/range {v19 .. v32}, Lqj/l;-><init>(Ltj/c;LEi/D;Lcom/google/android/gms/internal/cast/B0;Lqj/e;LEi/O;Ljava/lang/Iterable;LEi/H;LGi/a;LGi/c;Lej/f;Lvj/o;LW/K;I)V

    .line 473
    .line 474
    .line 475
    move-object/from16 v2, v19

    .line 476
    .line 477
    move-object/from16 v0, v24

    .line 478
    .line 479
    iput-object v2, v0, Lqj/b;->d:Lqj/l;

    .line 480
    .line 481
    filled-new-array {v14}, [LHi/N;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-static {v2}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    new-instance v6, LHi/K;

    .line 490
    .line 491
    move/from16 v7, v34

    .line 492
    .line 493
    invoke-direct {v6, v2, v7}, LHi/K;-><init>(Ljava/lang/Object;I)V

    .line 494
    .line 495
    .line 496
    iput-object v6, v14, LHi/N;->g:LHi/K;

    .line 497
    .line 498
    new-instance v2, LHi/r;

    .line 499
    .line 500
    const/4 v6, 0x2

    .line 501
    new-array v6, v6, [LEi/O;

    .line 502
    .line 503
    aput-object v3, v6, v7

    .line 504
    .line 505
    aput-object v0, v6, v33

    .line 506
    .line 507
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    new-instance v3, Ljava/lang/StringBuilder;

    .line 512
    .line 513
    const-string v6, "CompositeProvider@RuntimeModuleData for "

    .line 514
    .line 515
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    invoke-direct {v2, v0, v3}, LHi/r;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    iput-object v2, v14, LHi/N;->h:LEi/J;

    .line 529
    .line 530
    new-instance v0, LJi/j;

    .line 531
    .line 532
    new-instance v2, LJi/a;

    .line 533
    .line 534
    invoke-direct {v2, v11, v1}, LJi/a;-><init>(LJi/g;LWi/m;)V

    .line 535
    .line 536
    .line 537
    invoke-direct {v0, v12, v2}, LJi/j;-><init>(Lqj/l;LJi/a;)V

    .line 538
    .line 539
    .line 540
    :goto_5
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 541
    .line 542
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v5, v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v1

    .line 549
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 550
    .line 551
    if-nez v1, :cond_5

    .line 552
    .line 553
    return-object v0

    .line 554
    :cond_5
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v2

    .line 558
    check-cast v2, LJi/j;

    .line 559
    .line 560
    if-eqz v2, :cond_6

    .line 561
    .line 562
    return-object v2

    .line 563
    :cond_6
    invoke-virtual {v5, v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    goto :goto_5

    .line 567
    :cond_7
    :try_start_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 568
    .line 569
    new-instance v1, Ljava/lang/StringBuilder;

    .line 570
    .line 571
    const-string v2, "Built-ins module is already set: "

    .line 572
    .line 573
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    iget-object v2, v7, LBi/m;->a:LHi/N;

    .line 577
    .line 578
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 579
    .line 580
    .line 581
    const-string v2, " (attempting to reset to "

    .line 582
    .line 583
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 587
    .line 588
    .line 589
    const-string v2, ")"

    .line 590
    .line 591
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 599
    .line 600
    .line 601
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 602
    :catchall_0
    move-exception v0

    .line 603
    :try_start_2
    iget-object v1, v9, Ltj/c;->b:Ltj/c$d$a;

    .line 604
    .line 605
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 606
    .line 607
    .line 608
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 609
    :catchall_1
    move-exception v0

    .line 610
    invoke-interface {v3}, Ltj/k;->unlock()V

    .line 611
    .line 612
    .line 613
    throw v0
.end method
