.class public final Lru/rustore/sdk/pay/internal/jc;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;

.field public final b:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final d:Lru/rustore/sdk/reactive/subject/Subject;

.field public final e:Lru/rustore/sdk/pay/internal/yb;

.field public final f:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 14

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_2e

    .line 6
    .line 7
    const-string v3, "purchaseId"

    .line 8
    .line 9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 16
    .line 17
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 18
    .line 19
    new-instance p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 20
    .line 21
    sget-object v4, Lru/rustore/sdk/pay/internal/gc$b;->a:Lru/rustore/sdk/pay/internal/gc$b;

    .line 22
    .line 23
    invoke-direct {p1, v4}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 27
    .line 28
    invoke-static {p1}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iput-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->d:Lru/rustore/sdk/reactive/subject/Subject;

    .line 33
    .line 34
    new-instance v4, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->f:Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 42
    .line 43
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lru/rustore/sdk/pay/internal/t8;

    .line 48
    .line 49
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 50
    .line 51
    if-nez v4, :cond_0

    .line 52
    .line 53
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/hp;->r2:Lkotlin/Lazy;

    .line 54
    .line 55
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Lru/rustore/sdk/pay/internal/ec;

    .line 60
    .line 61
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/ec;->a:Ljava/util/List;

    .line 62
    .line 63
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->K(Ljava/util/List;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Lru/rustore/sdk/pay/internal/qb;

    .line 68
    .line 69
    :cond_0
    move-object v7, v4

    .line 70
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 71
    .line 72
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Lru/rustore/sdk/pay/internal/mf;

    .line 77
    .line 78
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 79
    .line 80
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 81
    .line 82
    iget-boolean v11, v4, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 83
    .line 84
    new-instance v5, Lru/rustore/sdk/pay/internal/gc$a;

    .line 85
    .line 86
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->r2:Lkotlin/Lazy;

    .line 87
    .line 88
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lru/rustore/sdk/pay/internal/ec;

    .line 93
    .line 94
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ec;->a:Ljava/util/List;

    .line 95
    .line 96
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    :cond_1
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    const/4 v9, 0x0

    .line 109
    if-eqz v8, :cond_3

    .line 110
    .line 111
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    check-cast v8, Lru/rustore/sdk/pay/internal/qb;

    .line 116
    .line 117
    instance-of v10, v8, Lru/rustore/sdk/pay/internal/qb$e;

    .line 118
    .line 119
    if-eqz v10, :cond_2

    .line 120
    .line 121
    invoke-virtual {v8, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    if-eqz v12, :cond_2

    .line 126
    .line 127
    new-instance v10, Lru/rustore/sdk/pay/internal/zs$a;

    .line 128
    .line 129
    const/4 v12, 0x1

    .line 130
    invoke-direct {v10, v8, v12, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v9, v10}, Lkotlin/collections/builders/ListBuilder;->add(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_2
    if-eqz v10, :cond_1

    .line 138
    .line 139
    new-instance v10, Lru/rustore/sdk/pay/internal/zs$a;

    .line 140
    .line 141
    invoke-direct {v10, v8, v9, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, v10}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_3
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$c;->a:Lru/rustore/sdk/pay/internal/qb$c;

    .line 149
    .line 150
    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    if-eqz v6, :cond_4

    .line 155
    .line 156
    sget-object v6, Lru/rustore/sdk/pay/internal/zs$b;->a:Lru/rustore/sdk/pay/internal/zs$b;

    .line 157
    .line 158
    invoke-virtual {v4, v6}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    :cond_4
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 162
    .line 163
    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-eqz v8, :cond_5

    .line 168
    .line 169
    new-instance v8, Lru/rustore/sdk/pay/internal/zs$a;

    .line 170
    .line 171
    instance-of v10, v7, Lru/rustore/sdk/pay/internal/qb$a;

    .line 172
    .line 173
    invoke-direct {v8, v6, v10, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    :cond_5
    new-instance v6, Ljava/util/ArrayList;

    .line 180
    .line 181
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    :cond_6
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v10

    .line 192
    if-eqz v10, :cond_7

    .line 193
    .line 194
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    instance-of v12, v10, Lru/rustore/sdk/pay/internal/qb$h;

    .line 199
    .line 200
    if-eqz v12, :cond_6

    .line 201
    .line 202
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_7
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    :goto_2
    if-ge v9, v8, :cond_8

    .line 211
    .line 212
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    add-int/lit8 v9, v9, 0x1

    .line 217
    .line 218
    check-cast v10, Lru/rustore/sdk/pay/internal/qb$h;

    .line 219
    .line 220
    new-instance v12, Lru/rustore/sdk/pay/internal/zs$a;

    .line 221
    .line 222
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    invoke-direct {v12, v10, v13, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v12}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    goto :goto_2

    .line 233
    :cond_8
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$g;->a:Lru/rustore/sdk/pay/internal/qb$g;

    .line 234
    .line 235
    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    if-eqz v8, :cond_9

    .line 240
    .line 241
    new-instance v8, Lru/rustore/sdk/pay/internal/zs$a;

    .line 242
    .line 243
    instance-of v9, v7, Lru/rustore/sdk/pay/internal/qb$g;

    .line 244
    .line 245
    invoke-direct {v8, v6, v9, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v4, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :cond_9
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$f;->a:Lru/rustore/sdk/pay/internal/qb$f;

    .line 252
    .line 253
    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v8

    .line 257
    if-eqz v8, :cond_a

    .line 258
    .line 259
    new-instance v8, Lru/rustore/sdk/pay/internal/zs$a;

    .line 260
    .line 261
    instance-of v9, v7, Lru/rustore/sdk/pay/internal/qb$f;

    .line 262
    .line 263
    invoke-direct {v8, v6, v9, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v4, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    :cond_a
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$b;->a:Lru/rustore/sdk/pay/internal/qb$b;

    .line 270
    .line 271
    invoke-interface {v0, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_b

    .line 276
    .line 277
    new-instance v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 278
    .line 279
    instance-of v8, v7, Lru/rustore/sdk/pay/internal/qb$b;

    .line 280
    .line 281
    invoke-direct {v0, v6, v8, v11}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v4, v0}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    :cond_b
    invoke-virtual {v4}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 288
    .line 289
    .line 290
    move-result-object v6

    .line 291
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 292
    .line 293
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 294
    .line 295
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 300
    .line 301
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 302
    .line 303
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 304
    .line 305
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 306
    .line 307
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 308
    .line 309
    const-string v12, "No active purchase found on payment methods screen"

    .line 310
    .line 311
    const-string v8, ""

    .line 312
    .line 313
    if-eqz v4, :cond_e

    .line 314
    .line 315
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 316
    .line 317
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 318
    .line 319
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 324
    .line 325
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 326
    .line 327
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 328
    .line 329
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 330
    .line 331
    if-eqz v0, :cond_c

    .line 332
    .line 333
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 334
    .line 335
    if-eqz v0, :cond_c

    .line 336
    .line 337
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u0;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 338
    .line 339
    goto :goto_3

    .line 340
    :cond_c
    move-object v0, v2

    .line 341
    :goto_3
    if-nez v0, :cond_d

    .line 342
    .line 343
    new-instance v0, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 344
    .line 345
    invoke-direct {v0, v8}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    :cond_d
    :goto_4
    move-object v8, v0

    .line 349
    goto/16 :goto_9

    .line 350
    .line 351
    :cond_e
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 352
    .line 353
    if-eqz v4, :cond_11

    .line 354
    .line 355
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 356
    .line 357
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 358
    .line 359
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    check-cast v4, Lru/rustore/sdk/pay/internal/n7;

    .line 364
    .line 365
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 366
    .line 367
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 368
    .line 369
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 370
    .line 371
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 372
    .line 373
    if-eqz v0, :cond_f

    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_f
    if-eqz v4, :cond_10

    .line 377
    .line 378
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 379
    .line 380
    if-eqz v0, :cond_10

    .line 381
    .line 382
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    goto :goto_6

    .line 387
    :cond_10
    :goto_5
    move-object v0, v2

    .line 388
    :goto_6
    if-nez v0, :cond_d

    .line 389
    .line 390
    new-instance v0, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 391
    .line 392
    invoke-direct {v0, v8}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    goto :goto_4

    .line 396
    :cond_11
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 397
    .line 398
    if-eqz v4, :cond_15

    .line 399
    .line 400
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 401
    .line 402
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 403
    .line 404
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    check-cast v4, Lru/rustore/sdk/pay/internal/n7;

    .line 409
    .line 410
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 411
    .line 412
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 413
    .line 414
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 415
    .line 416
    instance-of v9, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 417
    .line 418
    if-eqz v9, :cond_12

    .line 419
    .line 420
    goto :goto_7

    .line 421
    :cond_12
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 422
    .line 423
    if-eqz v0, :cond_13

    .line 424
    .line 425
    if-eqz v4, :cond_14

    .line 426
    .line 427
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 428
    .line 429
    if-eqz v0, :cond_14

    .line 430
    .line 431
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    goto :goto_8

    .line 436
    :cond_13
    if-eqz v4, :cond_14

    .line 437
    .line 438
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 439
    .line 440
    if-eqz v0, :cond_14

    .line 441
    .line 442
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    goto :goto_8

    .line 447
    :cond_14
    :goto_7
    move-object v0, v2

    .line 448
    :goto_8
    if-nez v0, :cond_d

    .line 449
    .line 450
    new-instance v0, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 451
    .line 452
    invoke-direct {v0, v8}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    goto :goto_4

    .line 456
    :cond_15
    if-nez v0, :cond_2d

    .line 457
    .line 458
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 459
    .line 460
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 461
    .line 462
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    check-cast v0, Lru/rustore/sdk/pay/internal/r9;

    .line 467
    .line 468
    invoke-static {v12, v2, v1, v2, v0}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 473
    .line 474
    invoke-static {v0, v4}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 475
    .line 476
    .line 477
    new-instance v0, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 478
    .line 479
    invoke-direct {v0, v8}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    goto/16 :goto_4

    .line 483
    .line 484
    :goto_9
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 485
    .line 486
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 487
    .line 488
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 493
    .line 494
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 495
    .line 496
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 497
    .line 498
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 499
    .line 500
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 501
    .line 502
    if-eqz v4, :cond_17

    .line 503
    .line 504
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 505
    .line 506
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 507
    .line 508
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 513
    .line 514
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 515
    .line 516
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 517
    .line 518
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 519
    .line 520
    :cond_16
    :goto_a
    move-object v9, v2

    .line 521
    goto/16 :goto_13

    .line 522
    .line 523
    :cond_17
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 524
    .line 525
    if-eqz v4, :cond_1b

    .line 526
    .line 527
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 528
    .line 529
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 530
    .line 531
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v4

    .line 535
    check-cast v4, Lru/rustore/sdk/pay/internal/n7;

    .line 536
    .line 537
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 538
    .line 539
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 540
    .line 541
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 542
    .line 543
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 544
    .line 545
    if-eqz v0, :cond_18

    .line 546
    .line 547
    goto :goto_a

    .line 548
    :cond_18
    if-eqz v4, :cond_19

    .line 549
    .line 550
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 551
    .line 552
    goto :goto_b

    .line 553
    :cond_19
    move-object v0, v2

    .line 554
    :goto_b
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 555
    .line 556
    if-eqz v4, :cond_1a

    .line 557
    .line 558
    check-cast v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 559
    .line 560
    goto :goto_c

    .line 561
    :cond_1a
    move-object v0, v2

    .line 562
    :goto_c
    if-eqz v0, :cond_16

    .line 563
    .line 564
    goto :goto_f

    .line 565
    :cond_1b
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 566
    .line 567
    if-eqz v4, :cond_22

    .line 568
    .line 569
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 570
    .line 571
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 572
    .line 573
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v4

    .line 577
    check-cast v4, Lru/rustore/sdk/pay/internal/n7;

    .line 578
    .line 579
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 580
    .line 581
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 582
    .line 583
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 584
    .line 585
    instance-of v9, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 586
    .line 587
    if-eqz v9, :cond_1c

    .line 588
    .line 589
    goto :goto_a

    .line 590
    :cond_1c
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 591
    .line 592
    if-eqz v0, :cond_1f

    .line 593
    .line 594
    if-eqz v4, :cond_1d

    .line 595
    .line 596
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 597
    .line 598
    goto :goto_d

    .line 599
    :cond_1d
    move-object v0, v2

    .line 600
    :goto_d
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 601
    .line 602
    if-eqz v4, :cond_1e

    .line 603
    .line 604
    check-cast v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 605
    .line 606
    goto :goto_e

    .line 607
    :cond_1e
    move-object v0, v2

    .line 608
    :goto_e
    if-eqz v0, :cond_16

    .line 609
    .line 610
    :goto_f
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 611
    .line 612
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->M1:Lkotlin/Lazy;

    .line 613
    .line 614
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v4

    .line 618
    check-cast v4, Lru/rustore/sdk/pay/internal/cr;

    .line 619
    .line 620
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 621
    .line 622
    invoke-virtual {v4, v0}, Lru/rustore/sdk/pay/internal/cr;->a(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->K(Ljava/util/List;)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    check-cast v0, Lru/rustore/sdk/pay/internal/br;

    .line 631
    .line 632
    :goto_10
    move-object v9, v0

    .line 633
    goto :goto_13

    .line 634
    :cond_1f
    if-eqz v4, :cond_20

    .line 635
    .line 636
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 637
    .line 638
    goto :goto_11

    .line 639
    :cond_20
    move-object v0, v2

    .line 640
    :goto_11
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 641
    .line 642
    if-eqz v4, :cond_21

    .line 643
    .line 644
    check-cast v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 645
    .line 646
    goto :goto_12

    .line 647
    :cond_21
    move-object v0, v2

    .line 648
    :goto_12
    if-eqz v0, :cond_16

    .line 649
    .line 650
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 651
    .line 652
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->M1:Lkotlin/Lazy;

    .line 653
    .line 654
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    check-cast v4, Lru/rustore/sdk/pay/internal/cr;

    .line 659
    .line 660
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 661
    .line 662
    invoke-virtual {v4, v0}, Lru/rustore/sdk/pay/internal/cr;->a(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->K(Ljava/util/List;)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    check-cast v0, Lru/rustore/sdk/pay/internal/br;

    .line 671
    .line 672
    goto :goto_10

    .line 673
    :cond_22
    if-nez v0, :cond_2c

    .line 674
    .line 675
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 676
    .line 677
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 678
    .line 679
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    check-cast v0, Lru/rustore/sdk/pay/internal/r9;

    .line 684
    .line 685
    invoke-static {v12, v2, v1, v2, v0}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 686
    .line 687
    .line 688
    move-result-object v4

    .line 689
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 690
    .line 691
    invoke-static {v0, v4}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 692
    .line 693
    .line 694
    goto/16 :goto_a

    .line 695
    .line 696
    :goto_13
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 697
    .line 698
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 699
    .line 700
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v0

    .line 704
    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 705
    .line 706
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 707
    .line 708
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 709
    .line 710
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 711
    .line 712
    instance-of v10, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 713
    .line 714
    invoke-direct/range {v5 .. v11}, Lru/rustore/sdk/pay/internal/gc$a;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/internal/br;ZZ)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {p1, v5}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 718
    .line 719
    .line 720
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 721
    .line 722
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 723
    .line 724
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object p1

    .line 728
    check-cast p1, Lru/rustore/sdk/pay/internal/h7;

    .line 729
    .line 730
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 731
    .line 732
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 733
    .line 734
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 735
    .line 736
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/j$a;

    .line 737
    .line 738
    if-eqz v0, :cond_23

    .line 739
    .line 740
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 741
    .line 742
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 743
    .line 744
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object p1

    .line 748
    check-cast p1, Lru/rustore/sdk/pay/internal/u7;

    .line 749
    .line 750
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 751
    .line 752
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 753
    .line 754
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 755
    .line 756
    if-eqz p1, :cond_29

    .line 757
    .line 758
    new-instance v2, Lru/rustore/sdk/pay/internal/yb;

    .line 759
    .line 760
    sget-object v0, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 761
    .line 762
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 763
    .line 764
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 765
    .line 766
    invoke-direct {v2, v0, p1, v1}, Lru/rustore/sdk/pay/internal/yb;-><init>(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 767
    .line 768
    .line 769
    goto/16 :goto_14

    .line 770
    .line 771
    :cond_23
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/j$b;

    .line 772
    .line 773
    if-eqz v0, :cond_25

    .line 774
    .line 775
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 776
    .line 777
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 778
    .line 779
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 784
    .line 785
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 786
    .line 787
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 788
    .line 789
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 790
    .line 791
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/j$a;

    .line 792
    .line 793
    if-eqz p1, :cond_24

    .line 794
    .line 795
    goto :goto_14

    .line 796
    :cond_24
    if-eqz v0, :cond_29

    .line 797
    .line 798
    new-instance v2, Lru/rustore/sdk/pay/internal/yb;

    .line 799
    .line 800
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 801
    .line 802
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 803
    .line 804
    .line 805
    move-result-object p1

    .line 806
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 807
    .line 808
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 809
    .line 810
    invoke-direct {v2, p1, v0, v1}, Lru/rustore/sdk/pay/internal/yb;-><init>(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 811
    .line 812
    .line 813
    goto :goto_14

    .line 814
    :cond_25
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/j$c;

    .line 815
    .line 816
    if-eqz v0, :cond_28

    .line 817
    .line 818
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 819
    .line 820
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 821
    .line 822
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 827
    .line 828
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 829
    .line 830
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 831
    .line 832
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 833
    .line 834
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/j$a;

    .line 835
    .line 836
    if-eqz v1, :cond_26

    .line 837
    .line 838
    goto :goto_14

    .line 839
    :cond_26
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/j$b;

    .line 840
    .line 841
    if-eqz p1, :cond_27

    .line 842
    .line 843
    if-eqz v0, :cond_29

    .line 844
    .line 845
    new-instance v2, Lru/rustore/sdk/pay/internal/yb;

    .line 846
    .line 847
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 848
    .line 849
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 850
    .line 851
    .line 852
    move-result-object p1

    .line 853
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 854
    .line 855
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 856
    .line 857
    invoke-direct {v2, p1, v0, v1}, Lru/rustore/sdk/pay/internal/yb;-><init>(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 858
    .line 859
    .line 860
    goto :goto_14

    .line 861
    :cond_27
    if-eqz v0, :cond_29

    .line 862
    .line 863
    new-instance v2, Lru/rustore/sdk/pay/internal/yb;

    .line 864
    .line 865
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 866
    .line 867
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 868
    .line 869
    .line 870
    move-result-object p1

    .line 871
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 872
    .line 873
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 874
    .line 875
    invoke-direct {v2, p1, v0, v1}, Lru/rustore/sdk/pay/internal/yb;-><init>(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 876
    .line 877
    .line 878
    goto :goto_14

    .line 879
    :cond_28
    if-nez p1, :cond_2b

    .line 880
    .line 881
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 882
    .line 883
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 884
    .line 885
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object p1

    .line 889
    check-cast p1, Lru/rustore/sdk/pay/internal/r9;

    .line 890
    .line 891
    invoke-static {v12, v2, v1, v2, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 892
    .line 893
    .line 894
    move-result-object v0

    .line 895
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 896
    .line 897
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 898
    .line 899
    .line 900
    :cond_29
    :goto_14
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/jc;->e:Lru/rustore/sdk/pay/internal/yb;

    .line 901
    .line 902
    if-eqz v2, :cond_2a

    .line 903
    .line 904
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 905
    .line 906
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->V2:Lkotlin/Lazy;

    .line 907
    .line 908
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    move-result-object p1

    .line 912
    check-cast p1, Lru/rustore/sdk/pay/internal/xb;

    .line 913
    .line 914
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 915
    .line 916
    .line 917
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 918
    .line 919
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 920
    .line 921
    .line 922
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/xb;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 923
    .line 924
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 925
    .line 926
    .line 927
    move-result-object v1

    .line 928
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 929
    .line 930
    .line 931
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/yb;->a:Lru/rustore/sdk/pay/internal/t;

    .line 932
    .line 933
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 934
    .line 935
    const-string v4, "rustore_payment"

    .line 936
    .line 937
    invoke-virtual {v0, v4, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 938
    .line 939
    .line 940
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/yb;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 941
    .line 942
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 943
    .line 944
    .line 945
    move-result-object v1

    .line 946
    const-string v4, "invoiceId"

    .line 947
    .line 948
    invoke-virtual {v0, v4, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 949
    .line 950
    .line 951
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/yb;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 952
    .line 953
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object v1

    .line 957
    invoke-virtual {v0, v3, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 958
    .line 959
    .line 960
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 961
    .line 962
    .line 963
    move-result-object v0

    .line 964
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/xb;->b:Lru/rustore/sdk/pay/internal/v;

    .line 965
    .line 966
    const-string v1, "PaySheetPaymentMethodShowFull"

    .line 967
    .line 968
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 969
    .line 970
    .line 971
    :cond_2a
    return-void

    .line 972
    :cond_2b
    new-instance p1, Lׅ/zm;

    .line 973
    .line 974
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 975
    .line 976
    .line 977
    throw p1

    .line 978
    :cond_2c
    new-instance p1, Lׅ/zm;

    .line 979
    .line 980
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 981
    .line 982
    .line 983
    throw p1

    .line 984
    :cond_2d
    new-instance p1, Lׅ/zm;

    .line 985
    .line 986
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 987
    .line 988
    .line 989
    throw p1

    .line 990
    :cond_2e
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 991
    .line 992
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 993
    .line 994
    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 995
    .line 996
    .line 997
    throw p1
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/jc;Ljava/lang/Throwable;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/r9;

    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "throwable"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 8
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 12
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    .line 13
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 14
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 15
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 17
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 18
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    if-eqz v0, :cond_0

    .line 19
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v0, :cond_1

    .line 20
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_1

    :cond_1
    move-object v4, v3

    :goto_1
    if-eqz v0, :cond_2

    .line 21
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 22
    :cond_2
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {v0, v1, v4, v3, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 23
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 24
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 25
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/fc;

    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    .line 28
    invoke-virtual {p0, v0, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 29
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_d

    .line 30
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 31
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 32
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 33
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 34
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 35
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 36
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v0, :cond_4

    new-instance v0, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {v0, v3, v3, v3, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    goto/16 :goto_9

    :cond_4
    if-eqz v1, :cond_5

    .line 37
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    move-object v6, v0

    goto :goto_2

    :cond_5
    move-object v6, v3

    :goto_2
    if-eqz v1, :cond_6

    .line 38
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v8, v0

    goto :goto_3

    :cond_6
    move-object v8, v3

    :goto_3
    if-eqz v1, :cond_7

    .line 39
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    move-object v5, v0

    goto :goto_4

    :cond_7
    move-object v5, v3

    :goto_4
    if-eqz v1, :cond_8

    .line 40
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v0, :cond_8

    .line 41
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v0

    move-object v9, v0

    goto :goto_5

    :cond_8
    move-object v9, v3

    :goto_5
    if-eqz v1, :cond_9

    .line 42
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    move-object v7, v0

    goto :goto_6

    :cond_9
    move-object v7, v3

    :goto_6
    if-eqz v1, :cond_a

    .line 43
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    move-object v10, v0

    goto :goto_7

    :cond_a
    move-object v10, v3

    :goto_7
    if-eqz v1, :cond_b

    .line 44
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    move-object v12, v0

    goto :goto_8

    :cond_b
    move-object v12, v3

    :goto_8
    if-eqz v1, :cond_c

    .line 45
    iget-boolean v0, v1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 46
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    :cond_c
    move-object v11, v3

    .line 47
    new-instance v4, Lru/rustore/sdk/pay/internal/ej$b$b;

    move-object v13, p1

    invoke-direct/range {v4 .. v13}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    move-object v0, v4

    .line 48
    :goto_9
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 49
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 50
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/fc;

    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    .line 53
    invoke-virtual {p0, v0, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    :cond_d
    move-object v12, p1

    .line 54
    instance-of p1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz p1, :cond_17

    .line 55
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 56
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 57
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/n7;

    .line 58
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 59
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 60
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 61
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v0, :cond_e

    new-instance p1, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {p1, v3, v3, v3, v12}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    goto/16 :goto_11

    :cond_e
    if-eqz p1, :cond_f

    .line 62
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    move-object v5, v0

    goto :goto_a

    :cond_f
    move-object v5, v3

    :goto_a
    if-eqz p1, :cond_10

    .line 63
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v7, v0

    goto :goto_b

    :cond_10
    move-object v7, v3

    :goto_b
    if-eqz p1, :cond_11

    .line 64
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    move-object v4, v0

    goto :goto_c

    :cond_11
    move-object v4, v3

    :goto_c
    if-eqz p1, :cond_12

    .line 65
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v0, :cond_12

    .line 66
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v0

    move-object v8, v0

    goto :goto_d

    :cond_12
    move-object v8, v3

    :goto_d
    if-eqz p1, :cond_13

    .line 67
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    move-object v6, v0

    goto :goto_e

    :cond_13
    move-object v6, v3

    :goto_e
    if-eqz p1, :cond_14

    .line 68
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    move-object v9, v0

    goto :goto_f

    :cond_14
    move-object v9, v3

    :goto_f
    if-eqz p1, :cond_15

    .line 69
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    move-object v11, v0

    goto :goto_10

    :cond_15
    move-object v11, v3

    :goto_10
    if-eqz p1, :cond_16

    .line 70
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 71
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    :cond_16
    move-object v10, v3

    .line 72
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$b;

    invoke-direct/range {v3 .. v12}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    move-object p1, v3

    .line 73
    :goto_11
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 74
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 75
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/fc;

    .line 76
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    .line 78
    invoke-virtual {p0, p1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    :cond_17
    if-nez v0, :cond_18

    .line 79
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 80
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 81
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/r9;

    .line 82
    const-string v0, "No active purchase found on payment methods screen"

    const/4 v1, 0x2

    invoke-static {v0, v3, v1, v3, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    move-result-object v0

    .line 83
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 84
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$b;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v3 .. v12}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 85
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 86
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 87
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/fc;

    .line 88
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    .line 90
    invoke-virtual {p0, v3, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 91
    :cond_18
    new-instance p0, Lׅ/zm;

    .line 92
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 93
    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 94
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 95
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 96
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/gc$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lru/rustore/sdk/pay/internal/gc$a;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto/16 :goto_2

    .line 97
    :cond_1
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gc$a;->b:Lru/rustore/sdk/pay/internal/qb;

    .line 98
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->e:Lru/rustore/sdk/pay/internal/yb;

    const-string v3, "purchaseId"

    if-eqz v1, :cond_3

    .line 99
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 100
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->V2:Lkotlin/Lazy;

    .line 101
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lru/rustore/sdk/pay/internal/xb;

    .line 102
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    const-string v5, "paymentMethod"

    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 105
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/xb;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v6

    .line 106
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 107
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/xb;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 108
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/xb;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->b()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 109
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/yb;->a:Lru/rustore/sdk/pay/internal/t;

    .line 110
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 111
    const-string v7, "rustore_payment"

    invoke-virtual {v5, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/yb;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 113
    invoke-virtual {v6}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    move-result-object v6

    const-string v7, "invoiceId"

    invoke-virtual {v5, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/yb;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 115
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v3, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/qb;)Ljava/lang/String;

    move-result-object v1

    const-string v6, "method_type"

    invoke-virtual {v5, v6, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz v1, :cond_2

    .line 118
    move-object v1, v0

    check-cast v1, Lru/rustore/sdk/pay/internal/qb$h;

    .line 119
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 120
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 121
    const-string v6, "selectedBankName"

    invoke-virtual {v5, v6, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    :cond_2
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v1

    .line 123
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/xb;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v5, "PaySheetPaymentProceed"

    invoke-virtual {v4, v5, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 124
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$c;

    if-eqz v1, :cond_4

    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/jc;->b()V

    return-void

    .line 125
    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$g;

    if-eqz v1, :cond_5

    .line 126
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 127
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 128
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/fc;

    .line 129
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 132
    :cond_5
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$h;

    const-string v4, "bindingId"

    if-eqz v1, :cond_6

    .line 133
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 134
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 135
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/fc;

    .line 136
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$h;

    .line 137
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/qb$h;->a:Ljava/lang/String;

    .line 138
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v1, v0, v2}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 141
    :cond_6
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$e;

    if-eqz v1, :cond_7

    .line 142
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 143
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 144
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/fc;

    .line 145
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$e;

    .line 146
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/qb$e;->a:Ljava/lang/String;

    .line 147
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v1, v0}, Lru/rustore/sdk/pay/internal/an;->b(Ljava/lang/String;)V

    return-void

    .line 150
    :cond_7
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$f;

    if-eqz v1, :cond_8

    .line 151
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 152
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 153
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/fc;

    .line 154
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->d(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 157
    :cond_8
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$b;

    if-eqz v1, :cond_e

    .line 158
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 159
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 160
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 161
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 162
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 163
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    if-nez v0, :cond_9

    goto/16 :goto_2

    .line 164
    :cond_9
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    sget-object v3, Lru/rustore/sdk/pay/internal/gc$c;->a:Lru/rustore/sdk/pay/internal/gc$c;

    .line 165
    invoke-virtual {v1, v3}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 166
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v1, :cond_a

    .line 167
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 168
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 169
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/u7;

    .line 170
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 171
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 172
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    if-eqz v1, :cond_c

    .line 173
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_1

    .line 174
    :cond_a
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_b

    .line 175
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 176
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 177
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 178
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 179
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 180
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz v1, :cond_c

    .line 181
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_1

    .line 182
    :cond_b
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_d

    .line 183
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 184
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 185
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 186
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 187
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 188
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz v1, :cond_c

    .line 189
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 190
    :cond_c
    :goto_1
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 191
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->g4:Lkotlin/Lazy;

    .line 192
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/hk;

    .line 193
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-virtual {v1, v3, v2}, Lru/rustore/sdk/pay/internal/hk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v1

    .line 194
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v2

    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v1

    .line 195
    new-instance v2, Lru/rustore/sdk/pay/internal/hc;

    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/hc;-><init>(Lru/rustore/sdk/pay/internal/jc;)V

    new-instance v3, Lru/rustore/sdk/pay/internal/ic;

    invoke-direct {v3, v0, p0}, Lru/rustore/sdk/pay/internal/ic;-><init>(Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/jc;)V

    invoke-static {v1, v2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object v0

    .line 196
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->f:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    .line 197
    :cond_d
    new-instance v0, Lׅ/zm;

    .line 198
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 199
    throw v0

    .line 200
    :cond_e
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/qb$a;

    if-eqz v0, :cond_f

    .line 201
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 202
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 203
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/fc;

    .line 204
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/PurchaseId;)V

    :cond_f
    :goto_2
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 12
    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 14
    .line 15
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 21
    .line 22
    sget-object v2, Lru/rustore/sdk/pay/internal/gc$c;->a:Lru/rustore/sdk/pay/internal/gc$c;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 32
    .line 33
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lru/rustore/sdk/pay/internal/u7;

    .line 40
    .line 41
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 42
    .line 43
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 44
    .line 45
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 53
    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 57
    .line 58
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 59
    .line 60
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 65
    .line 66
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 67
    .line 68
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 69
    .line 70
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 78
    .line 79
    if-eqz v1, :cond_4

    .line 80
    .line 81
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 82
    .line 83
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 84
    .line 85
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 90
    .line 91
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 92
    .line 93
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 94
    .line 95
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 96
    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    const/4 v1, 0x0

    .line 103
    :goto_0
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 104
    .line 105
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->J2:Lkotlin/Lazy;

    .line 106
    .line 107
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Lru/rustore/sdk/pay/internal/ok;

    .line 112
    .line 113
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/jc;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 114
    .line 115
    invoke-virtual {v2, v3, v1}, Lru/rustore/sdk/pay/internal/ok;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 120
    .line 121
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    new-instance v2, Lru/rustore/sdk/pay/internal/jc$a;

    .line 130
    .line 131
    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/jc$a;-><init>(Lru/rustore/sdk/pay/internal/jc;)V

    .line 132
    .line 133
    .line 134
    new-instance v3, Lru/rustore/sdk/pay/internal/jc$b;

    .line 135
    .line 136
    invoke-direct {v3, v0, p0}, Lru/rustore/sdk/pay/internal/jc$b;-><init>(Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/jc;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jc;->f:Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_4
    new-instance v0, Lׅ/zm;

    .line 150
    .line 151
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 152
    .line 153
    .line 154
    throw v0
.end method

.method public final onCleared()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 17
    .line 18
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method
