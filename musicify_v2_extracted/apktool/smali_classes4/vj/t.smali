.class public final Lvj/t;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvj/t$a;
    }
.end annotation


# static fields
.field public static final a:Lvj/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lvj/t;

    .line 2
    .line 3
    invoke-direct {v0}, Lvj/t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvj/t;->a:Lvj/t;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/util/AbstractCollection;Loi/p;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v1, "iterator(...)"

    .line 11
    .line 12
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Luj/H;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Luj/H;

    .line 49
    .line 50
    if-eq v3, v1, :cond_2

    .line 51
    .line 52
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v3, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_2

    .line 69
    .line 70
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    return-object v0
.end method


# virtual methods
.method public final b(Ljava/util/ArrayList;)Luj/H;
    .locals 17

    .line 1
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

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
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    const/16 v4, 0xa

    .line 19
    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Luj/H;

    .line 27
    .line 28
    invoke-virtual {v2}, Luj/z;->n0()Luj/Y;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    instance-of v5, v5, Luj/y;

    .line 33
    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Luj/z;->n0()Luj/Y;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-interface {v5}, Luj/Y;->b()Ljava/util/Collection;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    const-string v6, "getSupertypes(...)"

    .line 45
    .line 46
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v5, Ljava/lang/Iterable;

    .line 50
    .line 51
    new-instance v6, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-static {v5, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_1

    .line 69
    .line 70
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Luj/z;

    .line 75
    .line 76
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v5}, LL0/a;->x(Luj/z;)Luj/H;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v2}, Luj/z;->I0()Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_0

    .line 88
    .line 89
    invoke-virtual {v5, v3}, Luj/H;->O0(Z)Luj/H;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    :cond_0
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_1
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    sget-object v1, Lvj/t$a;->START:Lvj/t$a;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_4

    .line 116
    .line 117
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Luj/o0;

    .line 122
    .line 123
    invoke-virtual {v1, v5}, Lvj/t$a;->a(Luj/o0;)Lvj/t$a;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 129
    .line 130
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    const/4 v6, 0x0

    .line 142
    if-eqz v5, :cond_9

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Luj/H;

    .line 149
    .line 150
    sget-object v7, Lvj/t$a;->NOT_NULL:Lvj/t$a;

    .line 151
    .line 152
    if-ne v1, v7, :cond_8

    .line 153
    .line 154
    instance-of v7, v5, Lvj/i;

    .line 155
    .line 156
    const-string v8, "<this>"

    .line 157
    .line 158
    if-eqz v7, :cond_5

    .line 159
    .line 160
    check-cast v5, Lvj/i;

    .line 161
    .line 162
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    new-instance v9, Lvj/i;

    .line 166
    .line 167
    iget-object v12, v5, Lvj/i;->d:Luj/o0;

    .line 168
    .line 169
    const/4 v15, 0x1

    .line 170
    iget-object v10, v5, Lvj/i;->b:Lxj/b;

    .line 171
    .line 172
    iget-object v11, v5, Lvj/i;->c:Lvj/m;

    .line 173
    .line 174
    iget-object v13, v5, Lvj/i;->e:Luj/W;

    .line 175
    .line 176
    iget-boolean v14, v5, Lvj/i;->f:Z

    .line 177
    .line 178
    invoke-direct/range {v9 .. v15}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZZ)V

    .line 179
    .line 180
    .line 181
    move-object v5, v9

    .line 182
    :cond_5
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v5, v6}, Luj/n$a;->a(Luj/o0;Z)Luj/n;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    if-eqz v7, :cond_7

    .line 190
    .line 191
    :cond_6
    move-object v5, v7

    .line 192
    goto :goto_4

    .line 193
    :cond_7
    invoke-static {v5}, Luj/L;->b(Luj/o0;)Luj/H;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    if-nez v7, :cond_6

    .line 198
    .line 199
    invoke-virtual {v5, v6}, Luj/H;->O0(Z)Luj/H;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    :cond_8
    :goto_4
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_9
    new-instance v0, Ljava/util/ArrayList;

    .line 208
    .line 209
    move-object/from16 v1, p1

    .line 210
    .line 211
    invoke-static {v1, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_a

    .line 227
    .line 228
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    check-cast v4, Luj/H;

    .line 233
    .line 234
    invoke-virtual {v4}, Luj/z;->U()Luj/W;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    const-string v4, "Empty collection can\'t be reduced."

    .line 251
    .line 252
    if-eqz v1, :cond_1d

    .line 253
    .line 254
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    const/4 v7, 0x0

    .line 263
    if-eqz v5, :cond_f

    .line 264
    .line 265
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    check-cast v5, Luj/W;

    .line 270
    .line 271
    check-cast v1, Luj/W;

    .line 272
    .line 273
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    const-string v8, "other"

    .line 277
    .line 278
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v1}, LAj/a;->isEmpty()Z

    .line 282
    .line 283
    .line 284
    move-result v8

    .line 285
    if-eqz v8, :cond_b

    .line 286
    .line 287
    invoke-virtual {v5}, LAj/a;->isEmpty()Z

    .line 288
    .line 289
    .line 290
    move-result v8

    .line 291
    if-eqz v8, :cond_b

    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_b
    new-instance v8, Ljava/util/ArrayList;

    .line 295
    .line 296
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 297
    .line 298
    .line 299
    sget-object v9, Luj/W;->b:Luj/W$a;

    .line 300
    .line 301
    iget-object v9, v9, LAj/C;->a:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v9, Ljava/util/concurrent/ConcurrentHashMap;

    .line 304
    .line 305
    invoke-virtual {v9}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 306
    .line 307
    .line 308
    move-result-object v9

    .line 309
    const-string v10, "<get-values>(...)"

    .line 310
    .line 311
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    :goto_7
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 319
    .line 320
    .line 321
    move-result v10

    .line 322
    if-eqz v10, :cond_e

    .line 323
    .line 324
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v10

    .line 328
    check-cast v10, Ljava/lang/Number;

    .line 329
    .line 330
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 331
    .line 332
    .line 333
    move-result v10

    .line 334
    iget-object v11, v1, LAj/e;->a:LAj/c;

    .line 335
    .line 336
    invoke-virtual {v11, v10}, LAj/c;->get(I)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v11

    .line 340
    check-cast v11, Luj/U;

    .line 341
    .line 342
    iget-object v12, v5, LAj/e;->a:LAj/c;

    .line 343
    .line 344
    invoke-virtual {v12, v10}, LAj/c;->get(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v10

    .line 348
    check-cast v10, Luj/U;

    .line 349
    .line 350
    if-nez v11, :cond_d

    .line 351
    .line 352
    if-eqz v10, :cond_c

    .line 353
    .line 354
    invoke-virtual {v10, v11}, Luj/U;->c(Luj/U;)Luj/h;

    .line 355
    .line 356
    .line 357
    move-result-object v10

    .line 358
    goto :goto_8

    .line 359
    :cond_c
    move-object v10, v7

    .line 360
    goto :goto_8

    .line 361
    :cond_d
    invoke-virtual {v11, v10}, Luj/U;->c(Luj/U;)Luj/h;

    .line 362
    .line 363
    .line 364
    move-result-object v10

    .line 365
    :goto_8
    invoke-static {v8, v10}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    goto :goto_7

    .line 369
    :cond_e
    invoke-static {v8}, Luj/W$a;->j(Ljava/util/List;)Luj/W;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    goto :goto_6

    .line 374
    :cond_f
    check-cast v1, Luj/W;

    .line 375
    .line 376
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 377
    .line 378
    .line 379
    move-result v0

    .line 380
    if-ne v0, v3, :cond_10

    .line 381
    .line 382
    invoke-static {v2}, Lbi/v;->y0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    check-cast v0, Luj/H;

    .line 387
    .line 388
    goto/16 :goto_e

    .line 389
    .line 390
    :cond_10
    new-instance v8, Lvj/u;

    .line 391
    .line 392
    const-string v13, "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z"

    .line 393
    .line 394
    const/4 v14, 0x0

    .line 395
    const/4 v9, 0x2

    .line 396
    const-class v11, Lvj/t;

    .line 397
    .line 398
    const-string v12, "isStrictSupertype"

    .line 399
    .line 400
    move-object/from16 v10, p0

    .line 401
    .line 402
    invoke-direct/range {v8 .. v14}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 403
    .line 404
    .line 405
    invoke-static {v2, v8}, Lvj/t;->a(Ljava/util/AbstractCollection;Loi/p;)Ljava/util/ArrayList;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 410
    .line 411
    .line 412
    sget-object v5, Lij/o;->INTERSECTION_TYPE:Lij/o;

    .line 413
    .line 414
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 415
    .line 416
    .line 417
    move-result v8

    .line 418
    const/4 v9, 0x2

    .line 419
    if-eqz v8, :cond_11

    .line 420
    .line 421
    goto/16 :goto_d

    .line 422
    .line 423
    :cond_11
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 424
    .line 425
    .line 426
    move-result-object v8

    .line 427
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 428
    .line 429
    .line 430
    move-result v10

    .line 431
    if-eqz v10, :cond_1c

    .line 432
    .line 433
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    :goto_9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 438
    .line 439
    .line 440
    move-result v10

    .line 441
    if-eqz v10, :cond_19

    .line 442
    .line 443
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v10

    .line 447
    check-cast v10, Luj/H;

    .line 448
    .line 449
    check-cast v4, Luj/H;

    .line 450
    .line 451
    if-eqz v4, :cond_18

    .line 452
    .line 453
    if-nez v10, :cond_12

    .line 454
    .line 455
    goto/16 :goto_c

    .line 456
    .line 457
    :cond_12
    invoke-virtual {v4}, Luj/z;->n0()Luj/Y;

    .line 458
    .line 459
    .line 460
    move-result-object v11

    .line 461
    invoke-virtual {v10}, Luj/z;->n0()Luj/Y;

    .line 462
    .line 463
    .line 464
    move-result-object v12

    .line 465
    instance-of v13, v11, Lij/q;

    .line 466
    .line 467
    if-eqz v13, :cond_15

    .line 468
    .line 469
    instance-of v14, v12, Lij/q;

    .line 470
    .line 471
    if-eqz v14, :cond_15

    .line 472
    .line 473
    check-cast v11, Lij/q;

    .line 474
    .line 475
    check-cast v12, Lij/q;

    .line 476
    .line 477
    sget-object v4, Lij/p;->a:[I

    .line 478
    .line 479
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 480
    .line 481
    .line 482
    move-result v10

    .line 483
    aget v4, v4, v10

    .line 484
    .line 485
    if-eq v4, v3, :cond_14

    .line 486
    .line 487
    if-ne v4, v9, :cond_13

    .line 488
    .line 489
    iget-object v4, v11, Lij/q;->a:Ljava/util/Set;

    .line 490
    .line 491
    check-cast v4, Ljava/lang/Iterable;

    .line 492
    .line 493
    iget-object v10, v12, Lij/q;->a:Ljava/util/Set;

    .line 494
    .line 495
    check-cast v10, Ljava/lang/Iterable;

    .line 496
    .line 497
    check-cast v4, Ljava/util/Set;

    .line 498
    .line 499
    check-cast v10, Ljava/util/Set;

    .line 500
    .line 501
    invoke-static {v4, v10}, Lbi/v;->S0(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    goto :goto_a

    .line 506
    :cond_13
    new-instance v0, Lai/n;

    .line 507
    .line 508
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 509
    .line 510
    .line 511
    throw v0

    .line 512
    :cond_14
    iget-object v4, v11, Lij/q;->a:Ljava/util/Set;

    .line 513
    .line 514
    check-cast v4, Ljava/lang/Iterable;

    .line 515
    .line 516
    iget-object v10, v12, Lij/q;->a:Ljava/util/Set;

    .line 517
    .line 518
    check-cast v10, Ljava/lang/Iterable;

    .line 519
    .line 520
    invoke-static {v4, v10}, Lbi/v;->f0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    :goto_a
    new-instance v10, Lij/q;

    .line 525
    .line 526
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 527
    .line 528
    .line 529
    invoke-direct {v10, v4}, Lij/q;-><init>(Ljava/util/Set;)V

    .line 530
    .line 531
    .line 532
    sget-object v4, Luj/W;->b:Luj/W$a;

    .line 533
    .line 534
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 535
    .line 536
    .line 537
    sget-object v4, Luj/W;->c:Luj/W;

    .line 538
    .line 539
    const-string v11, "attributes"

    .line 540
    .line 541
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    sget-object v11, Lbi/x;->a:Lbi/x;

    .line 545
    .line 546
    sget-object v12, Lwj/h;->INTEGER_LITERAL_TYPE_SCOPE:Lwj/h;

    .line 547
    .line 548
    const-string v13, "unknown integer literal type"

    .line 549
    .line 550
    filled-new-array {v13}, [Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v13

    .line 554
    invoke-static {v12, v3, v13}, Lwj/l;->a(Lwj/h;Z[Ljava/lang/String;)Lwj/g;

    .line 555
    .line 556
    .line 557
    move-result-object v12

    .line 558
    invoke-static {v11, v12, v4, v10, v6}, Luj/C;->d(Ljava/util/List;Lnj/l;Luj/W;Luj/Y;Z)Luj/H;

    .line 559
    .line 560
    .line 561
    move-result-object v4

    .line 562
    goto :goto_9

    .line 563
    :cond_15
    if-eqz v13, :cond_17

    .line 564
    .line 565
    check-cast v11, Lij/q;

    .line 566
    .line 567
    iget-object v4, v11, Lij/q;->a:Ljava/util/Set;

    .line 568
    .line 569
    invoke-interface {v4, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    move-result v4

    .line 573
    if-eqz v4, :cond_16

    .line 574
    .line 575
    goto :goto_b

    .line 576
    :cond_16
    move-object v10, v7

    .line 577
    :goto_b
    move-object v4, v10

    .line 578
    goto/16 :goto_9

    .line 579
    .line 580
    :cond_17
    instance-of v10, v12, Lij/q;

    .line 581
    .line 582
    if-eqz v10, :cond_18

    .line 583
    .line 584
    check-cast v12, Lij/q;

    .line 585
    .line 586
    iget-object v10, v12, Lij/q;->a:Ljava/util/Set;

    .line 587
    .line 588
    invoke-interface {v10, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v10

    .line 592
    if-eqz v10, :cond_18

    .line 593
    .line 594
    goto/16 :goto_9

    .line 595
    .line 596
    :cond_18
    :goto_c
    move-object v4, v7

    .line 597
    goto/16 :goto_9

    .line 598
    .line 599
    :cond_19
    move-object v7, v4

    .line 600
    check-cast v7, Luj/H;

    .line 601
    .line 602
    :goto_d
    if-eqz v7, :cond_1a

    .line 603
    .line 604
    move-object v0, v7

    .line 605
    goto :goto_e

    .line 606
    :cond_1a
    new-instance v10, Lvj/v;

    .line 607
    .line 608
    sget-object v3, Lvj/n;->b:Lvj/n$a;

    .line 609
    .line 610
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 611
    .line 612
    .line 613
    sget-object v12, Lvj/n$a;->b:Lvj/o;

    .line 614
    .line 615
    const-string v15, "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z"

    .line 616
    .line 617
    const/16 v16, 0x0

    .line 618
    .line 619
    const/4 v11, 0x2

    .line 620
    const-class v13, Lvj/o;

    .line 621
    .line 622
    const-string v14, "equalTypes"

    .line 623
    .line 624
    invoke-direct/range {v10 .. v16}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 625
    .line 626
    .line 627
    invoke-static {v0, v10}, Lvj/t;->a(Ljava/util/AbstractCollection;Loi/p;)Ljava/util/ArrayList;

    .line 628
    .line 629
    .line 630
    move-result-object v0

    .line 631
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 632
    .line 633
    .line 634
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 635
    .line 636
    .line 637
    move-result v3

    .line 638
    if-ge v3, v9, :cond_1b

    .line 639
    .line 640
    invoke-static {v0}, Lbi/v;->y0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v0

    .line 644
    check-cast v0, Luj/H;

    .line 645
    .line 646
    goto :goto_e

    .line 647
    :cond_1b
    new-instance v0, Luj/y;

    .line 648
    .line 649
    invoke-direct {v0, v2}, Luj/y;-><init>(Ljava/util/AbstractCollection;)V

    .line 650
    .line 651
    .line 652
    invoke-virtual {v0}, Luj/y;->f()Luj/H;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    :goto_e
    invoke-virtual {v0, v1}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 657
    .line 658
    .line 659
    move-result-object v0

    .line 660
    return-object v0

    .line 661
    :cond_1c
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 662
    .line 663
    invoke-direct {v0, v4}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    throw v0

    .line 667
    :cond_1d
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 668
    .line 669
    invoke-direct {v0, v4}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    throw v0
.end method
