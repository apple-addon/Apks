.class public final Luj/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luj/c0$a;
    }
.end annotation


# instance fields
.field public final a:LSi/f;

.field public final b:Lai/t;

.field public final c:Ltj/c$k;


# direct methods
.method public constructor <init>(LSi/f;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luj/c0;->a:LSi/f;

    .line 5
    .line 6
    new-instance p1, Ltj/c;

    .line 7
    .line 8
    const-string v0, "Type parameter upper bound erasure results"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ltj/c;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Luj/b0;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, v1}, Luj/b0;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Luj/c0;->b:Lai/t;

    .line 24
    .line 25
    new-instance v0, LVi/U;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v0, p0, v1}, LVi/U;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Luj/c0;->c:Ltj/c$k;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a(LSi/a;)Luj/o0;
    .locals 0

    .line 1
    iget-object p1, p1, LSi/a;->g:Luj/H;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-static {p1}, LD1/c;->v(Luj/z;)Luj/o0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p1

    .line 13
    :cond_1
    :goto_0
    iget-object p0, p0, Luj/c0;->b:Lai/t;

    .line 14
    .line 15
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lwj/i;

    .line 20
    .line 21
    return-object p0
.end method

.method public final b(LEi/g0;LSi/a;)Luj/z;
    .locals 1

    .line 1
    const-string v0, "typeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeAttr"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Luj/c0$a;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, Luj/c0$a;-><init>(LEi/g0;LSi/a;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Luj/c0;->c:Ltj/c$k;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Luj/z;

    .line 23
    .line 24
    return-object p0
.end method

.method public final c(Luj/k0;Ljava/util/List;LSi/a;)Lci/i;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    new-instance v3, Lci/i;

    .line 8
    .line 9
    invoke-direct {v3}, Lci/i;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_16

    .line 21
    .line 22
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Luj/z;

    .line 27
    .line 28
    invoke-virtual {v4}, Luj/z;->n0()Luj/Y;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-interface {v5}, Luj/Y;->d()LEi/h;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    instance-of v6, v5, LEi/e;

    .line 37
    .line 38
    if-eqz v6, :cond_14

    .line 39
    .line 40
    invoke-virtual {v2}, LSi/a;->b()Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v4}, Luj/z;->K0()Luj/o0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    instance-of v5, v2, Luj/t;

    .line 49
    .line 50
    const-string v8, "getType(...)"

    .line 51
    .line 52
    const/16 v10, 0xa

    .line 53
    .line 54
    const-string v11, "getParameters(...)"

    .line 55
    .line 56
    const/4 v12, 0x0

    .line 57
    if-eqz v5, :cond_c

    .line 58
    .line 59
    move-object v5, v2

    .line 60
    check-cast v5, Luj/t;

    .line 61
    .line 62
    iget-object v13, v5, Luj/t;->b:Luj/H;

    .line 63
    .line 64
    invoke-virtual {v13}, Luj/z;->n0()Luj/Y;

    .line 65
    .line 66
    .line 67
    move-result-object v14

    .line 68
    invoke-interface {v14}, Luj/Y;->getParameters()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v14

    .line 72
    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v14

    .line 76
    if-nez v14, :cond_5

    .line 77
    .line 78
    invoke-virtual {v13}, Luj/z;->n0()Luj/Y;

    .line 79
    .line 80
    .line 81
    move-result-object v14

    .line 82
    invoke-interface {v14}, Luj/Y;->d()LEi/h;

    .line 83
    .line 84
    .line 85
    move-result-object v14

    .line 86
    if-nez v14, :cond_0

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_0
    invoke-virtual {v13}, Luj/z;->n0()Luj/Y;

    .line 90
    .line 91
    .line 92
    move-result-object v14

    .line 93
    invoke-interface {v14}, Luj/Y;->getParameters()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    invoke-static {v14, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    check-cast v14, Ljava/lang/Iterable;

    .line 101
    .line 102
    new-instance v15, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-static {v14, v10}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    invoke-direct {v15, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v14

    .line 119
    if-eqz v14, :cond_4

    .line 120
    .line 121
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    check-cast v14, LEi/g0;

    .line 126
    .line 127
    invoke-virtual {v4}, Luj/z;->y()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-interface {v14}, LEi/g0;->getIndex()I

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    invoke-static {v10, v7}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    check-cast v7, Luj/d0;

    .line 140
    .line 141
    if-eqz v0, :cond_1

    .line 142
    .line 143
    invoke-interface {v0, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    if-eqz v10, :cond_1

    .line 148
    .line 149
    const/4 v10, 0x1

    .line 150
    goto :goto_1

    .line 151
    :cond_1
    const/4 v10, 0x0

    .line 152
    :goto_1
    if-eqz v7, :cond_2

    .line 153
    .line 154
    if-nez v10, :cond_2

    .line 155
    .line 156
    invoke-virtual {v1}, Luj/k0;->g()Luj/g0;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-interface {v7}, Luj/d0;->getType()Luj/z;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v10, v6}, Luj/g0;->d(Luj/z;)Luj/d0;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    if-nez v6, :cond_3

    .line 172
    .line 173
    :cond_2
    new-instance v7, Luj/O;

    .line 174
    .line 175
    invoke-direct {v7, v14}, Luj/O;-><init>(LEi/g0;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    const/16 v10, 0xa

    .line 182
    .line 183
    goto :goto_0

    .line 184
    :cond_4
    const/4 v6, 0x2

    .line 185
    invoke-static {v13, v15, v12, v6}, Luj/i0;->d(Luj/H;Ljava/util/List;Luj/W;I)Luj/H;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    :cond_5
    :goto_2
    iget-object v5, v5, Luj/t;->c:Luj/H;

    .line 190
    .line 191
    invoke-virtual {v5}, Luj/z;->n0()Luj/Y;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    invoke-interface {v6}, Luj/Y;->getParameters()Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 200
    .line 201
    .line 202
    move-result v6

    .line 203
    if-nez v6, :cond_b

    .line 204
    .line 205
    invoke-virtual {v5}, Luj/z;->n0()Luj/Y;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-interface {v6}, Luj/Y;->d()LEi/h;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    if-nez v6, :cond_6

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_6
    invoke-virtual {v5}, Luj/z;->n0()Luj/Y;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-interface {v6}, Luj/Y;->getParameters()Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    check-cast v6, Ljava/lang/Iterable;

    .line 228
    .line 229
    new-instance v7, Ljava/util/ArrayList;

    .line 230
    .line 231
    const/16 v9, 0xa

    .line 232
    .line 233
    invoke-static {v6, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 238
    .line 239
    .line 240
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v9

    .line 248
    if-eqz v9, :cond_a

    .line 249
    .line 250
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    check-cast v9, LEi/g0;

    .line 255
    .line 256
    invoke-virtual {v4}, Luj/z;->y()Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v10

    .line 260
    invoke-interface {v9}, LEi/g0;->getIndex()I

    .line 261
    .line 262
    .line 263
    move-result v11

    .line 264
    invoke-static {v11, v10}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    check-cast v10, Luj/d0;

    .line 269
    .line 270
    if-eqz v0, :cond_7

    .line 271
    .line 272
    invoke-interface {v0, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    if-eqz v11, :cond_7

    .line 277
    .line 278
    const/4 v11, 0x1

    .line 279
    goto :goto_4

    .line 280
    :cond_7
    const/4 v11, 0x0

    .line 281
    :goto_4
    if-eqz v10, :cond_8

    .line 282
    .line 283
    if-nez v11, :cond_8

    .line 284
    .line 285
    invoke-virtual {v1}, Luj/k0;->g()Luj/g0;

    .line 286
    .line 287
    .line 288
    move-result-object v11

    .line 289
    invoke-interface {v10}, Luj/d0;->getType()Luj/z;

    .line 290
    .line 291
    .line 292
    move-result-object v14

    .line 293
    invoke-static {v14, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v11, v14}, Luj/g0;->d(Luj/z;)Luj/d0;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    if-nez v11, :cond_9

    .line 301
    .line 302
    :cond_8
    new-instance v10, Luj/O;

    .line 303
    .line 304
    invoke-direct {v10, v9}, Luj/O;-><init>(LEi/g0;)V

    .line 305
    .line 306
    .line 307
    :cond_9
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_a
    const/4 v9, 0x2

    .line 312
    invoke-static {v5, v7, v12, v9}, Luj/i0;->d(Luj/H;Ljava/util/List;Luj/W;I)Luj/H;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    :cond_b
    :goto_5
    invoke-static {v13, v5}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    goto/16 :goto_9

    .line 321
    .line 322
    :cond_c
    instance-of v5, v2, Luj/H;

    .line 323
    .line 324
    if-eqz v5, :cond_13

    .line 325
    .line 326
    move-object v5, v2

    .line 327
    check-cast v5, Luj/H;

    .line 328
    .line 329
    invoke-virtual {v5}, Luj/z;->n0()Luj/Y;

    .line 330
    .line 331
    .line 332
    move-result-object v6

    .line 333
    invoke-interface {v6}, Luj/Y;->getParameters()Ljava/util/List;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 338
    .line 339
    .line 340
    move-result v6

    .line 341
    if-nez v6, :cond_12

    .line 342
    .line 343
    invoke-virtual {v5}, Luj/z;->n0()Luj/Y;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    invoke-interface {v6}, Luj/Y;->d()LEi/h;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    if-nez v6, :cond_d

    .line 352
    .line 353
    goto :goto_8

    .line 354
    :cond_d
    invoke-virtual {v5}, Luj/z;->n0()Luj/Y;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    invoke-interface {v6}, Luj/Y;->getParameters()Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    check-cast v6, Ljava/lang/Iterable;

    .line 366
    .line 367
    new-instance v7, Ljava/util/ArrayList;

    .line 368
    .line 369
    const/16 v9, 0xa

    .line 370
    .line 371
    invoke-static {v6, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 372
    .line 373
    .line 374
    move-result v9

    .line 375
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 376
    .line 377
    .line 378
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    :goto_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    if-eqz v9, :cond_11

    .line 387
    .line 388
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v9

    .line 392
    check-cast v9, LEi/g0;

    .line 393
    .line 394
    invoke-virtual {v4}, Luj/z;->y()Ljava/util/List;

    .line 395
    .line 396
    .line 397
    move-result-object v10

    .line 398
    invoke-interface {v9}, LEi/g0;->getIndex()I

    .line 399
    .line 400
    .line 401
    move-result v11

    .line 402
    invoke-static {v11, v10}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v10

    .line 406
    check-cast v10, Luj/d0;

    .line 407
    .line 408
    if-eqz v0, :cond_e

    .line 409
    .line 410
    invoke-interface {v0, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v11

    .line 414
    if-eqz v11, :cond_e

    .line 415
    .line 416
    const/4 v11, 0x1

    .line 417
    goto :goto_7

    .line 418
    :cond_e
    const/4 v11, 0x0

    .line 419
    :goto_7
    if-eqz v10, :cond_f

    .line 420
    .line 421
    if-nez v11, :cond_f

    .line 422
    .line 423
    invoke-virtual {v1}, Luj/k0;->g()Luj/g0;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    invoke-interface {v10}, Luj/d0;->getType()Luj/z;

    .line 428
    .line 429
    .line 430
    move-result-object v13

    .line 431
    invoke-static {v13, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v11, v13}, Luj/g0;->d(Luj/z;)Luj/d0;

    .line 435
    .line 436
    .line 437
    move-result-object v11

    .line 438
    if-nez v11, :cond_10

    .line 439
    .line 440
    :cond_f
    new-instance v10, Luj/O;

    .line 441
    .line 442
    invoke-direct {v10, v9}, Luj/O;-><init>(LEi/g0;)V

    .line 443
    .line 444
    .line 445
    :cond_10
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    goto :goto_6

    .line 449
    :cond_11
    const/4 v9, 0x2

    .line 450
    invoke-static {v5, v7, v12, v9}, Luj/i0;->d(Luj/H;Ljava/util/List;Luj/W;I)Luj/H;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    goto :goto_9

    .line 455
    :cond_12
    :goto_8
    move-object v0, v5

    .line 456
    :goto_9
    invoke-static {v0, v2}, LP0/o;->m(Luj/o0;Luj/z;)Luj/o0;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    sget-object v2, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 461
    .line 462
    invoke-virtual {v1, v0, v2}, Luj/k0;->h(Luj/z;Luj/p0;)Luj/z;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    invoke-virtual {v3, v0}, Lci/i;->add(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    goto :goto_a

    .line 470
    :cond_13
    new-instance v0, Lai/n;

    .line 471
    .line 472
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 473
    .line 474
    .line 475
    throw v0

    .line 476
    :cond_14
    instance-of v4, v5, LEi/g0;

    .line 477
    .line 478
    if-eqz v4, :cond_16

    .line 479
    .line 480
    invoke-virtual {v2}, LSi/a;->b()Ljava/util/Set;

    .line 481
    .line 482
    .line 483
    move-result-object v4

    .line 484
    if-eqz v4, :cond_15

    .line 485
    .line 486
    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v4

    .line 490
    const/4 v6, 0x1

    .line 491
    if-ne v4, v6, :cond_15

    .line 492
    .line 493
    invoke-virtual {v0, v2}, Luj/c0;->a(LSi/a;)Luj/o0;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    invoke-virtual {v3, v0}, Lci/i;->add(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    goto :goto_a

    .line 501
    :cond_15
    check-cast v5, LEi/g0;

    .line 502
    .line 503
    invoke-interface {v5}, LEi/g0;->getUpperBounds()Ljava/util/List;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    const-string v5, "getUpperBounds(...)"

    .line 508
    .line 509
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v0, v1, v4, v2}, Luj/c0;->c(Luj/k0;Ljava/util/List;LSi/a;)Lci/i;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    invoke-virtual {v3, v0}, Lci/i;->addAll(Ljava/util/Collection;)Z

    .line 517
    .line 518
    .line 519
    :cond_16
    :goto_a
    invoke-static {v3}, LG/b;->e(Lci/i;)Lci/i;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    return-object v0
.end method
