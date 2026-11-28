.class public final LRi/n$a;
.super Luj/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRi/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final c:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic d:LRi/n;


# direct methods
.method public constructor <init>(LRi/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LRi/n$a;->d:LRi/n;

    .line 2
    .line 3
    iget-object v0, p1, LRi/n;->k:LQi/i;

    .line 4
    .line 5
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 6
    .line 7
    iget-object v0, v0, LQi/c;->a:Ltj/c;

    .line 8
    .line 9
    invoke-direct {p0, v0}, Luj/b;-><init>(Ltj/c;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, LRi/n;->k:LQi/i;

    .line 13
    .line 14
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 15
    .line 16
    iget-object v0, v0, LQi/c;->a:Ltj/c;

    .line 17
    .line 18
    new-instance v1, LRi/m;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p1, v2}, LRi/m;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance p1, Ltj/c$h;

    .line 28
    .line 29
    invoke-direct {p1, v0, v1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LRi/n$a;->c:Ltj/i;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final d()LEi/h;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n$a;->d:LRi/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final g()Ljava/util/Collection;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    move-object/from16 v1, p0

    .line 3
    .line 4
    iget-object v1, v1, LRi/n$a;->d:LRi/n;

    .line 5
    .line 6
    iget-object v2, v1, LRi/n;->h:LUi/g;

    .line 7
    .line 8
    invoke-interface {v2}, LUi/g;->b()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    new-instance v3, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    sget-object v6, LNi/B;->n:Ldj/c;

    .line 28
    .line 29
    const-string v7, "PURELY_IMPLEMENTS_ANNOTATION"

    .line 30
    .line 31
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v7, v1, LRi/n;->W:LQi/f;

    .line 35
    .line 36
    invoke-virtual {v7, v6}, LQi/f;->x(Ldj/c;)LFi/b;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const/4 v7, 0x0

    .line 41
    if-nez v6, :cond_1

    .line 42
    .line 43
    :cond_0
    :goto_0
    move-object v8, v7

    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_1
    invoke-interface {v6}, LFi/b;->a()Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-interface {v6}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    check-cast v6, Ljava/lang/Iterable;

    .line 55
    .line 56
    invoke-static {v6}, Lbi/v;->A0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    instance-of v8, v6, Lij/x;

    .line 61
    .line 62
    if-eqz v8, :cond_2

    .line 63
    .line 64
    check-cast v6, Lij/x;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v6, v7

    .line 68
    :goto_1
    if-eqz v6, :cond_0

    .line 69
    .line 70
    iget-object v6, v6, Lij/g;->a:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v6, Ljava/lang/String;

    .line 73
    .line 74
    if-nez v6, :cond_3

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    sget-object v8, Ldj/k;->BEGINNING:Ldj/k;

    .line 78
    .line 79
    move v9, v5

    .line 80
    :goto_2
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    if-ge v9, v10, :cond_9

    .line 85
    .line 86
    invoke-virtual {v6, v9}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    sget-object v11, Ldj/e$a;->a:[I

    .line 91
    .line 92
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 93
    .line 94
    .line 95
    move-result v12

    .line 96
    aget v11, v11, v12

    .line 97
    .line 98
    if-eq v11, v0, :cond_6

    .line 99
    .line 100
    const/4 v12, 0x2

    .line 101
    if-eq v11, v12, :cond_6

    .line 102
    .line 103
    const/4 v12, 0x3

    .line 104
    if-ne v11, v12, :cond_5

    .line 105
    .line 106
    const/16 v11, 0x2e

    .line 107
    .line 108
    if-ne v10, v11, :cond_4

    .line 109
    .line 110
    sget-object v8, Ldj/k;->AFTER_DOT:Ldj/k;

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_4
    invoke-static {v10}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    if-nez v10, :cond_8

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_5
    new-instance v0, Lai/n;

    .line 121
    .line 122
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 123
    .line 124
    .line 125
    throw v0

    .line 126
    :cond_6
    invoke-static {v10}, Ljava/lang/Character;->isJavaIdentifierStart(C)Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-nez v8, :cond_7

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_7
    sget-object v8, Ldj/k;->MIDDLE:Ldj/k;

    .line 134
    .line 135
    :cond_8
    :goto_3
    add-int/2addr v9, v0

    .line 136
    goto :goto_2

    .line 137
    :cond_9
    sget-object v9, Ldj/k;->AFTER_DOT:Ldj/k;

    .line 138
    .line 139
    if-eq v8, v9, :cond_0

    .line 140
    .line 141
    new-instance v8, Ldj/c;

    .line 142
    .line 143
    invoke-direct {v8, v6}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :goto_4
    if-eqz v8, :cond_a

    .line 147
    .line 148
    iget-object v6, v8, Ldj/c;->a:Ldj/d;

    .line 149
    .line 150
    invoke-virtual {v6}, Ldj/d;->c()Z

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    if-nez v6, :cond_a

    .line 155
    .line 156
    sget-object v6, LBi/s;->k:Ldj/f;

    .line 157
    .line 158
    invoke-virtual {v8, v6}, Ldj/c;->c(Ldj/f;)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-eqz v6, :cond_a

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_a
    move-object v8, v7

    .line 166
    :goto_5
    iget-object v12, v1, LRi/n;->k:LQi/i;

    .line 167
    .line 168
    const/16 v6, 0xa

    .line 169
    .line 170
    if-nez v8, :cond_c

    .line 171
    .line 172
    sget-object v9, LNi/n;->a:Ljava/util/LinkedHashMap;

    .line 173
    .line 174
    invoke-static {v1}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    sget-object v10, LNi/n;->b:Ljava/util/Map;

    .line 179
    .line 180
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    check-cast v9, Ldj/c;

    .line 185
    .line 186
    if-nez v9, :cond_d

    .line 187
    .line 188
    :cond_b
    :goto_6
    move-object v0, v7

    .line 189
    goto/16 :goto_a

    .line 190
    .line 191
    :cond_c
    move-object v9, v8

    .line 192
    :cond_d
    iget-object v10, v12, LQi/i;->a:LQi/c;

    .line 193
    .line 194
    sget-object v11, LMi/c;->FROM_JAVA_LOADER:LMi/c;

    .line 195
    .line 196
    sget v13, Lkj/d;->a:I

    .line 197
    .line 198
    const-string v13, "<this>"

    .line 199
    .line 200
    iget-object v10, v10, LQi/c;->o:LHi/N;

    .line 201
    .line 202
    invoke-static {v10, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    const-string v13, "location"

    .line 206
    .line 207
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    iget-object v13, v9, Ldj/c;->a:Ldj/d;

    .line 211
    .line 212
    invoke-virtual {v13}, Ldj/d;->c()Z

    .line 213
    .line 214
    .line 215
    invoke-virtual {v9}, Ldj/c;->b()Ldj/c;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    invoke-virtual {v10, v9}, LHi/N;->o0(Ldj/c;)LEi/P;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    invoke-interface {v9}, LEi/P;->l()Lnj/l;

    .line 224
    .line 225
    .line 226
    move-result-object v9

    .line 227
    invoke-virtual {v13}, Ldj/d;->f()Ldj/f;

    .line 228
    .line 229
    .line 230
    move-result-object v10

    .line 231
    check-cast v9, Lnj/a;

    .line 232
    .line 233
    invoke-virtual {v9, v10, v11}, Lnj/a;->g(Ldj/f;LMi/a;)LEi/h;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    instance-of v10, v9, LEi/e;

    .line 238
    .line 239
    if-eqz v10, :cond_e

    .line 240
    .line 241
    check-cast v9, LEi/e;

    .line 242
    .line 243
    goto :goto_7

    .line 244
    :cond_e
    move-object v9, v7

    .line 245
    :goto_7
    if-nez v9, :cond_f

    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_f
    invoke-interface {v9}, LEi/h;->i()Luj/Y;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    invoke-interface {v10}, Luj/Y;->getParameters()Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 257
    .line 258
    .line 259
    move-result v10

    .line 260
    iget-object v11, v1, LRi/n;->M:LRi/n$a;

    .line 261
    .line 262
    invoke-virtual {v11}, LRi/n$a;->getParameters()Ljava/util/List;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    const-string v13, "getParameters(...)"

    .line 267
    .line 268
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 272
    .line 273
    .line 274
    move-result v13

    .line 275
    if-ne v13, v10, :cond_10

    .line 276
    .line 277
    check-cast v11, Ljava/lang/Iterable;

    .line 278
    .line 279
    new-instance v0, Ljava/util/ArrayList;

    .line 280
    .line 281
    invoke-static {v11, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 282
    .line 283
    .line 284
    move-result v8

    .line 285
    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 286
    .line 287
    .line 288
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    :goto_8
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 293
    .line 294
    .line 295
    move-result v10

    .line 296
    if-eqz v10, :cond_11

    .line 297
    .line 298
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v10

    .line 302
    check-cast v10, LEi/g0;

    .line 303
    .line 304
    new-instance v11, Luj/f0;

    .line 305
    .line 306
    sget-object v13, Luj/p0;->INVARIANT:Luj/p0;

    .line 307
    .line 308
    invoke-interface {v10}, LEi/h;->m()Luj/H;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-direct {v11, v10, v13}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    goto :goto_8

    .line 319
    :cond_10
    if-ne v13, v0, :cond_b

    .line 320
    .line 321
    if-le v10, v0, :cond_b

    .line 322
    .line 323
    if-nez v8, :cond_b

    .line 324
    .line 325
    new-instance v8, Luj/f0;

    .line 326
    .line 327
    sget-object v13, Luj/p0;->INVARIANT:Luj/p0;

    .line 328
    .line 329
    invoke-static {v11}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v11

    .line 333
    check-cast v11, LEi/g0;

    .line 334
    .line 335
    invoke-interface {v11}, LEi/h;->m()Luj/H;

    .line 336
    .line 337
    .line 338
    move-result-object v11

    .line 339
    invoke-direct {v8, v11, v13}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 340
    .line 341
    .line 342
    new-instance v11, Lui/f;

    .line 343
    .line 344
    invoke-direct {v11, v0, v10, v0}, Lui/d;-><init>(III)V

    .line 345
    .line 346
    .line 347
    new-instance v0, Ljava/util/ArrayList;

    .line 348
    .line 349
    invoke-static {v11, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 350
    .line 351
    .line 352
    move-result v10

    .line 353
    invoke-direct {v0, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v11}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 357
    .line 358
    .line 359
    move-result-object v10

    .line 360
    :goto_9
    move-object v11, v10

    .line 361
    check-cast v11, Lui/e;

    .line 362
    .line 363
    iget-boolean v11, v11, Lui/e;->c:Z

    .line 364
    .line 365
    if-eqz v11, :cond_11

    .line 366
    .line 367
    move-object v11, v10

    .line 368
    check-cast v11, Lbi/D;

    .line 369
    .line 370
    invoke-virtual {v11}, Lbi/D;->a()I

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    goto :goto_9

    .line 377
    :cond_11
    sget-object v8, Luj/W;->b:Luj/W$a;

    .line 378
    .line 379
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    sget-object v8, Luj/W;->c:Luj/W;

    .line 383
    .line 384
    invoke-static {v8, v9, v0}, Luj/C;->b(Luj/W;LEi/e;Ljava/util/List;)Luj/H;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    :goto_a
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    :cond_12
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 393
    .line 394
    .line 395
    move-result v8

    .line 396
    if-eqz v8, :cond_17

    .line 397
    .line 398
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v8

    .line 402
    check-cast v8, LUi/j;

    .line 403
    .line 404
    iget-object v9, v12, LQi/i;->d:LSi/d;

    .line 405
    .line 406
    sget-object v10, Luj/l0;->SUPERTYPE:Luj/l0;

    .line 407
    .line 408
    const/4 v11, 0x7

    .line 409
    invoke-static {v10, v5, v7, v11}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 410
    .line 411
    .line 412
    move-result-object v10

    .line 413
    invoke-virtual {v9, v8, v10}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 414
    .line 415
    .line 416
    move-result-object v15

    .line 417
    iget-object v9, v12, LQi/i;->a:LQi/c;

    .line 418
    .line 419
    iget-object v9, v9, LQi/c;->r:LVi/Y;

    .line 420
    .line 421
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 422
    .line 423
    .line 424
    new-instance v14, LVi/a0;

    .line 425
    .line 426
    sget-object v13, LNi/b;->TYPE_USE:LNi/b;

    .line 427
    .line 428
    const/4 v11, 0x0

    .line 429
    move-object v10, v9

    .line 430
    move-object v9, v14

    .line 431
    const/4 v14, 0x1

    .line 432
    move-object/from16 v16, v10

    .line 433
    .line 434
    const/4 v10, 0x0

    .line 435
    invoke-direct/range {v9 .. v14}, LVi/a0;-><init>(LEi/l;ZLQi/i;LNi/b;Z)V

    .line 436
    .line 437
    .line 438
    move-object/from16 v10, v16

    .line 439
    .line 440
    sget-object v16, Lbi/x;->a:Lbi/x;

    .line 441
    .line 442
    const/16 v18, 0x0

    .line 443
    .line 444
    const/16 v17, 0x0

    .line 445
    .line 446
    move-object v14, v9

    .line 447
    move-object v13, v10

    .line 448
    invoke-virtual/range {v13 .. v18}, LVi/Y;->b(LVi/a0;Luj/z;Ljava/util/List;LVi/c0;Z)Luj/z;

    .line 449
    .line 450
    .line 451
    move-result-object v9

    .line 452
    if-nez v9, :cond_13

    .line 453
    .line 454
    goto :goto_c

    .line 455
    :cond_13
    move-object v15, v9

    .line 456
    :goto_c
    invoke-virtual {v15}, Luj/z;->n0()Luj/Y;

    .line 457
    .line 458
    .line 459
    move-result-object v9

    .line 460
    invoke-interface {v9}, Luj/Y;->d()LEi/h;

    .line 461
    .line 462
    .line 463
    move-result-object v9

    .line 464
    instance-of v9, v9, LEi/H$b;

    .line 465
    .line 466
    if-eqz v9, :cond_14

    .line 467
    .line 468
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    :cond_14
    invoke-virtual {v15}, Luj/z;->n0()Luj/Y;

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    if-eqz v0, :cond_15

    .line 476
    .line 477
    invoke-virtual {v0}, Luj/z;->n0()Luj/Y;

    .line 478
    .line 479
    .line 480
    move-result-object v9

    .line 481
    goto :goto_d

    .line 482
    :cond_15
    move-object v9, v7

    .line 483
    :goto_d
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result v8

    .line 487
    if-eqz v8, :cond_16

    .line 488
    .line 489
    goto :goto_b

    .line 490
    :cond_16
    invoke-static {v15}, LBi/m;->y(Luj/z;)Z

    .line 491
    .line 492
    .line 493
    move-result v8

    .line 494
    if-nez v8, :cond_12

    .line 495
    .line 496
    invoke-virtual {v3, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    goto :goto_b

    .line 500
    :cond_17
    iget-object v2, v1, LRi/n;->j:LEi/e;

    .line 501
    .line 502
    if-eqz v2, :cond_18

    .line 503
    .line 504
    invoke-static {v2, v1}, LDi/z;->a(LEi/e;LEi/e;)Luj/Z;

    .line 505
    .line 506
    .line 507
    move-result-object v5

    .line 508
    invoke-static {v5}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 509
    .line 510
    .line 511
    move-result-object v5

    .line 512
    invoke-interface {v2}, LEi/e;->m()Luj/H;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    sget-object v8, Luj/p0;->INVARIANT:Luj/p0;

    .line 517
    .line 518
    invoke-virtual {v5, v2, v8}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    goto :goto_e

    .line 523
    :cond_18
    move-object v2, v7

    .line 524
    :goto_e
    invoke-static {v3, v2}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    invoke-static {v3, v0}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 531
    .line 532
    .line 533
    move-result v0

    .line 534
    if-nez v0, :cond_1a

    .line 535
    .line 536
    iget-object v0, v12, LQi/i;->a:LQi/c;

    .line 537
    .line 538
    new-instance v2, Ljava/util/ArrayList;

    .line 539
    .line 540
    invoke-static {v4, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 541
    .line 542
    .line 543
    move-result v3

    .line 544
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    :goto_f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 552
    .line 553
    .line 554
    move-result v4

    .line 555
    if-eqz v4, :cond_19

    .line 556
    .line 557
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v4

    .line 561
    check-cast v4, LUi/w;

    .line 562
    .line 563
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType"

    .line 564
    .line 565
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    check-cast v4, LUi/j;

    .line 569
    .line 570
    invoke-interface {v4}, LUi/j;->z()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v4

    .line 574
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    goto :goto_f

    .line 578
    :cond_19
    iget-object v0, v0, LQi/c;->f:LJi/i;

    .line 579
    .line 580
    invoke-virtual {v0, v1, v2}, LJi/i;->b(LEi/e;Ljava/util/ArrayList;)V

    .line 581
    .line 582
    .line 583
    throw v7

    .line 584
    :cond_1a
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 585
    .line 586
    .line 587
    move-result v0

    .line 588
    if-nez v0, :cond_1b

    .line 589
    .line 590
    invoke-static {v3}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    :goto_10
    check-cast v0, Ljava/util/Collection;

    .line 595
    .line 596
    return-object v0

    .line 597
    :cond_1b
    iget-object v0, v12, LQi/i;->a:LQi/c;

    .line 598
    .line 599
    iget-object v0, v0, LQi/c;->o:LHi/N;

    .line 600
    .line 601
    iget-object v0, v0, LHi/N;->d:LBi/m;

    .line 602
    .line 603
    invoke-virtual {v0}, LBi/m;->e()Luj/H;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    goto :goto_10
.end method

.method public final getParameters()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRi/n$a;->c:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final k()LEi/e0;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n$a;->d:LRi/n;

    .line 2
    .line 3
    iget-object p0, p0, LRi/n;->k:LQi/i;

    .line 4
    .line 5
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 6
    .line 7
    iget-object p0, p0, LQi/c;->m:LEi/e0$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public final p()LEi/e;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n$a;->d:LRi/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, LRi/n$a;->d:LRi/n;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/d;->getName()Ldj/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "asString(...)"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
