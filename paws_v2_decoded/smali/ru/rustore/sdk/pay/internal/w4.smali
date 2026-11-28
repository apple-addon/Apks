.class public final Lru/rustore/sdk/pay/internal/w4;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/z4;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/z4;)V
    .locals 1

    .line 1
    const-string v0, "couponUiMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;
    .locals 7

    .line 1
    const-string v0, "currentState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    sget-object p1, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-interface {p2}, Lru/rustore/sdk/pay/internal/v4;->a()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/q5;->a:Lru/rustore/sdk/pay/internal/e5;

    .line 16
    .line 17
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/e5$c;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    check-cast p1, Lru/rustore/sdk/pay/internal/e5$c;

    .line 23
    .line 24
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/e5$c;->a:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    sget-object p1, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_1
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/e5$c;->a:Ljava/util/List;

    .line 36
    .line 37
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 38
    .line 39
    new-instance v2, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lru/rustore/sdk/pay/internal/n4;

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Lru/rustore/sdk/pay/internal/z4;->a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    new-instance p1, Lru/rustore/sdk/pay/internal/v4$b;

    .line 73
    .line 74
    invoke-direct {p1, v2, p2, v1}, Lru/rustore/sdk/pay/internal/v4$b;-><init>(Ljava/util/List;ZZ)V

    .line 75
    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_3
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/e5$a;

    .line 79
    .line 80
    const-string v2, "Collection contains no element matching the predicate."

    .line 81
    .line 82
    if-eqz v0, :cond_8

    .line 83
    .line 84
    check-cast p1, Lru/rustore/sdk/pay/internal/e5$a;

    .line 85
    .line 86
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/e5$a;->a:Ljava/util/List;

    .line 87
    .line 88
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 89
    .line 90
    new-instance v4, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_4

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    check-cast v5, Lru/rustore/sdk/pay/internal/n4;

    .line 114
    .line 115
    invoke-virtual {v3, v5}, Lru/rustore/sdk/pay/internal/z4;->a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    :try_start_0
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/e5$a;->b:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->K(Ljava/util/List;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Lru/rustore/sdk/pay/internal/ap;

    .line 130
    .line 131
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/e5$a;->a:Ljava/util/List;

    .line 132
    .line 133
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_6

    .line 142
    .line 143
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    move-object v5, v3

    .line 148
    check-cast v5, Lru/rustore/sdk/pay/internal/n4;

    .line 149
    .line 150
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ap;->a:Ljava/lang/String;

    .line 153
    .line 154
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-eqz v5, :cond_5

    .line 159
    .line 160
    check-cast v3, Lru/rustore/sdk/pay/internal/n4;

    .line 161
    .line 162
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 163
    .line 164
    invoke-virtual {p1, v3}, Lru/rustore/sdk/pay/internal/z4;->a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    new-instance v0, Lru/rustore/sdk/pay/internal/v4$d;

    .line 169
    .line 170
    invoke-direct {v0, p2, v1, p1, v4}, Lru/rustore/sdk/pay/internal/v4$d;-><init>(ZZLru/rustore/sdk/pay/internal/a5;Ljava/util/List;)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :catchall_0
    move-exception p1

    .line 175
    goto :goto_2

    .line 176
    :cond_6
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 177
    .line 178
    invoke-direct {p1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 182
    :goto_2
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    :goto_3
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    if-nez p1, :cond_7

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_7
    new-instance v0, Lru/rustore/sdk/pay/internal/v4$b;

    .line 194
    .line 195
    invoke-direct {v0, v4, p2, v1}, Lru/rustore/sdk/pay/internal/v4$b;-><init>(Ljava/util/List;ZZ)V

    .line 196
    .line 197
    .line 198
    :goto_4
    check-cast v0, Lru/rustore/sdk/pay/internal/v4;

    .line 199
    .line 200
    goto/16 :goto_a

    .line 201
    .line 202
    :cond_8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/e5$d;

    .line 203
    .line 204
    const/4 v1, 0x1

    .line 205
    if-eqz v0, :cond_b

    .line 206
    .line 207
    check-cast p1, Lru/rustore/sdk/pay/internal/e5$d;

    .line 208
    .line 209
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/e5$d;->a:Ljava/util/List;

    .line 210
    .line 211
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_9

    .line 216
    .line 217
    sget-object p1, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    .line 218
    .line 219
    return-object p1

    .line 220
    :cond_9
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/e5$d;->a:Ljava/util/List;

    .line 221
    .line 222
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 223
    .line 224
    new-instance v2, Ljava/util/ArrayList;

    .line 225
    .line 226
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 231
    .line 232
    .line 233
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    if-eqz v3, :cond_a

    .line 242
    .line 243
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    check-cast v3, Lru/rustore/sdk/pay/internal/n4;

    .line 248
    .line 249
    invoke-virtual {v0, v3}, Lru/rustore/sdk/pay/internal/z4;->a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_a
    new-instance p1, Lru/rustore/sdk/pay/internal/v4$b;

    .line 258
    .line 259
    invoke-direct {p1, v2, p2, v1}, Lru/rustore/sdk/pay/internal/v4$b;-><init>(Ljava/util/List;ZZ)V

    .line 260
    .line 261
    .line 262
    return-object p1

    .line 263
    :cond_b
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/e5$b;

    .line 264
    .line 265
    if-eqz v0, :cond_10

    .line 266
    .line 267
    check-cast p1, Lru/rustore/sdk/pay/internal/e5$b;

    .line 268
    .line 269
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/e5$b;->a:Ljava/util/List;

    .line 270
    .line 271
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 272
    .line 273
    new-instance v4, Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-eqz v5, :cond_c

    .line 291
    .line 292
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    check-cast v5, Lru/rustore/sdk/pay/internal/n4;

    .line 297
    .line 298
    invoke-virtual {v3, v5}, Lru/rustore/sdk/pay/internal/z4;->a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_c
    :try_start_1
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/e5$b;->b:Ljava/util/ArrayList;

    .line 307
    .line 308
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->K(Ljava/util/List;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    check-cast v0, Lru/rustore/sdk/pay/internal/ap;

    .line 313
    .line 314
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/e5$b;->a:Ljava/util/List;

    .line 315
    .line 316
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    :cond_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_e

    .line 325
    .line 326
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    move-object v5, v3

    .line 331
    check-cast v5, Lru/rustore/sdk/pay/internal/n4;

    .line 332
    .line 333
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 334
    .line 335
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ap;->a:Ljava/lang/String;

    .line 336
    .line 337
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_d

    .line 342
    .line 343
    check-cast v3, Lru/rustore/sdk/pay/internal/n4;

    .line 344
    .line 345
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/w4;->a:Lru/rustore/sdk/pay/internal/z4;

    .line 346
    .line 347
    invoke-virtual {p1, v3}, Lru/rustore/sdk/pay/internal/z4;->a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    new-instance v0, Lru/rustore/sdk/pay/internal/v4$d;

    .line 352
    .line 353
    invoke-direct {v0, p2, v1, p1, v4}, Lru/rustore/sdk/pay/internal/v4$d;-><init>(ZZLru/rustore/sdk/pay/internal/a5;Ljava/util/List;)V

    .line 354
    .line 355
    .line 356
    goto :goto_8

    .line 357
    :catchall_1
    move-exception p1

    .line 358
    goto :goto_7

    .line 359
    :cond_e
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 360
    .line 361
    invoke-direct {p1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 365
    :goto_7
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    :goto_8
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    if-nez p1, :cond_f

    .line 374
    .line 375
    goto :goto_9

    .line 376
    :cond_f
    new-instance v0, Lru/rustore/sdk/pay/internal/v4$b;

    .line 377
    .line 378
    invoke-direct {v0, v4, p2, v1}, Lru/rustore/sdk/pay/internal/v4$b;-><init>(Ljava/util/List;ZZ)V

    .line 379
    .line 380
    .line 381
    :goto_9
    check-cast v0, Lru/rustore/sdk/pay/internal/v4;

    .line 382
    .line 383
    :goto_a
    return-object v0

    .line 384
    :cond_10
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/e5$e;

    .line 385
    .line 386
    if-eqz p1, :cond_11

    .line 387
    .line 388
    sget-object p1, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    .line 389
    .line 390
    return-object p1

    .line 391
    :cond_11
    new-instance p1, Lׅ/zm;

    .line 392
    .line 393
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 394
    .line 395
    .line 396
    throw p1
.end method
