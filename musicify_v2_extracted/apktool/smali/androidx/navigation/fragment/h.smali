.class public final synthetic Landroidx/navigation/fragment/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk5/c$b;


# instance fields
.field public final synthetic a:LO4/J;


# direct methods
.method public synthetic constructor <init>(LO4/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/h;->a:LO4/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 12

    .line 1
    iget-object p0, p0, Landroidx/navigation/fragment/h;->a:LO4/J;

    .line 2
    .line 3
    iget-object v0, p0, LO4/w;->b:LR4/m;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    new-array v3, v2, [Lkotlin/Pair;

    .line 15
    .line 16
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, [Lkotlin/Pair;

    .line 21
    .line 22
    invoke-static {v3}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget-object v4, v0, LR4/m;->s:LO4/T;

    .line 27
    .line 28
    iget-object v4, v4, LO4/T;->a:Ljava/util/LinkedHashMap;

    .line 29
    .line 30
    invoke-static {v4}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Ljava/util/Map$Entry;

    .line 53
    .line 54
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, LO4/S;

    .line 65
    .line 66
    invoke-virtual {v5}, LO4/S;->h()Landroid/os/Bundle;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    if-eqz v5, :cond_0

    .line 71
    .line 72
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    invoke-static {v3, v6, v5}, Lk5/f;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_2

    .line 84
    .line 85
    new-array v4, v2, [Lkotlin/Pair;

    .line 86
    .line 87
    invoke-static {v4, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, [Lkotlin/Pair;

    .line 92
    .line 93
    invoke-static {v4}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const-string v5, "android-support-nav:controller:navigatorState:names"

    .line 98
    .line 99
    invoke-static {v5, v1, v3}, Lk5/f;->c(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V

    .line 100
    .line 101
    .line 102
    const-string v1, "android-support-nav:controller:navigatorState"

    .line 103
    .line 104
    invoke-static {v4, v1, v3}, Lk5/f;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    const/4 v4, 0x0

    .line 109
    :goto_1
    iget-object v1, v0, LR4/m;->f:Lbi/l;

    .line 110
    .line 111
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-nez v3, :cond_6

    .line 116
    .line 117
    if-nez v4, :cond_3

    .line 118
    .line 119
    new-array v3, v2, [Lkotlin/Pair;

    .line 120
    .line 121
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    check-cast v3, [Lkotlin/Pair;

    .line 126
    .line 127
    invoke-static {v3}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    :cond_3
    new-instance v3, Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_5

    .line 145
    .line 146
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    check-cast v5, LO4/s;

    .line 151
    .line 152
    const-string v6, "entry"

    .line 153
    .line 154
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance v6, LR4/d;

    .line 158
    .line 159
    iget-object v7, v5, LO4/s;->b:LO4/G;

    .line 160
    .line 161
    iget-object v7, v7, LO4/G;->b:LR4/o;

    .line 162
    .line 163
    iget v7, v7, LR4/o;->e:I

    .line 164
    .line 165
    invoke-direct {v6, v5, v7}, LR4/d;-><init>(LO4/s;I)V

    .line 166
    .line 167
    .line 168
    new-array v5, v2, [Lkotlin/Pair;

    .line 169
    .line 170
    invoke-static {v5, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    check-cast v5, [Lkotlin/Pair;

    .line 175
    .line 176
    invoke-static {v5}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    iget-object v7, v6, LR4/d;->a:Ljava/lang/String;

    .line 181
    .line 182
    const-string v8, "value"

    .line 183
    .line 184
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    const-string v8, "nav-entry-state:id"

    .line 188
    .line 189
    invoke-virtual {v5, v8, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const-string v7, "nav-entry-state:destination-id"

    .line 193
    .line 194
    iget v8, v6, LR4/d;->b:I

    .line 195
    .line 196
    invoke-virtual {v5, v7, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 197
    .line 198
    .line 199
    iget-object v7, v6, LR4/d;->c:Landroid/os/Bundle;

    .line 200
    .line 201
    if-nez v7, :cond_4

    .line 202
    .line 203
    new-array v7, v2, [Lkotlin/Pair;

    .line 204
    .line 205
    invoke-static {v7, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    check-cast v7, [Lkotlin/Pair;

    .line 210
    .line 211
    invoke-static {v7}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    :cond_4
    const-string v8, "nav-entry-state:args"

    .line 216
    .line 217
    invoke-static {v5, v8, v7}, Lk5/f;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 218
    .line 219
    .line 220
    const-string v7, "nav-entry-state:saved-state"

    .line 221
    .line 222
    iget-object v6, v6, LR4/d;->d:Landroid/os/Bundle;

    .line 223
    .line 224
    invoke-static {v5, v7, v6}, Lk5/f;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_5
    const-string v1, "android-support-nav:controller:backStack"

    .line 232
    .line 233
    invoke-virtual {v4, v1, v3}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 234
    .line 235
    .line 236
    :cond_6
    iget-object v1, v0, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 237
    .line 238
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    if-nez v3, :cond_a

    .line 243
    .line 244
    if-nez v4, :cond_7

    .line 245
    .line 246
    new-array v3, v2, [Lkotlin/Pair;

    .line 247
    .line 248
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    check-cast v3, [Lkotlin/Pair;

    .line 253
    .line 254
    invoke-static {v3}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    :cond_7
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    new-array v3, v3, [I

    .line 263
    .line 264
    new-instance v5, Ljava/util/ArrayList;

    .line 265
    .line 266
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    move v6, v2

    .line 278
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    if-eqz v7, :cond_9

    .line 283
    .line 284
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v7

    .line 288
    check-cast v7, Ljava/util/Map$Entry;

    .line 289
    .line 290
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v8

    .line 294
    check-cast v8, Ljava/lang/Number;

    .line 295
    .line 296
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 297
    .line 298
    .line 299
    move-result v8

    .line 300
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    check-cast v7, Ljava/lang/String;

    .line 305
    .line 306
    add-int/lit8 v9, v6, 0x1

    .line 307
    .line 308
    aput v8, v3, v6

    .line 309
    .line 310
    if-nez v7, :cond_8

    .line 311
    .line 312
    const-string v7, ""

    .line 313
    .line 314
    :cond_8
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move v6, v9

    .line 318
    goto :goto_3

    .line 319
    :cond_9
    const-string v1, "android-support-nav:controller:backStackDestIds"

    .line 320
    .line 321
    invoke-virtual {v4, v1, v3}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 322
    .line 323
    .line 324
    const-string v1, "android-support-nav:controller:backStackIds"

    .line 325
    .line 326
    invoke-static {v1, v5, v4}, Lk5/f;->c(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V

    .line 327
    .line 328
    .line 329
    :cond_a
    iget-object v0, v0, LR4/m;->m:Ljava/util/LinkedHashMap;

    .line 330
    .line 331
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    if-nez v1, :cond_f

    .line 336
    .line 337
    if-nez v4, :cond_b

    .line 338
    .line 339
    new-array v1, v2, [Lkotlin/Pair;

    .line 340
    .line 341
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    check-cast v1, [Lkotlin/Pair;

    .line 346
    .line 347
    invoke-static {v1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    :cond_b
    new-instance v1, Ljava/util/ArrayList;

    .line 352
    .line 353
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    if-eqz v3, :cond_e

    .line 369
    .line 370
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    check-cast v3, Ljava/util/Map$Entry;

    .line 375
    .line 376
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    check-cast v5, Ljava/lang/String;

    .line 381
    .line 382
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    check-cast v3, Lbi/l;

    .line 387
    .line 388
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    new-instance v6, Ljava/util/ArrayList;

    .line 392
    .line 393
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v3}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 401
    .line 402
    .line 403
    move-result v7

    .line 404
    if-eqz v7, :cond_d

    .line 405
    .line 406
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v7

    .line 410
    check-cast v7, LO4/t;

    .line 411
    .line 412
    iget-object v7, v7, LO4/t;->a:LR4/d;

    .line 413
    .line 414
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 415
    .line 416
    .line 417
    const/4 v8, 0x0

    .line 418
    new-array v9, v8, [Lkotlin/Pair;

    .line 419
    .line 420
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v9

    .line 424
    check-cast v9, [Lkotlin/Pair;

    .line 425
    .line 426
    invoke-static {v9}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 427
    .line 428
    .line 429
    move-result-object v9

    .line 430
    const-string v10, "value"

    .line 431
    .line 432
    iget-object v11, v7, LR4/d;->a:Ljava/lang/String;

    .line 433
    .line 434
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    const-string v10, "nav-entry-state:id"

    .line 438
    .line 439
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    const-string v10, "nav-entry-state:destination-id"

    .line 443
    .line 444
    iget v11, v7, LR4/d;->b:I

    .line 445
    .line 446
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 447
    .line 448
    .line 449
    iget-object v10, v7, LR4/d;->c:Landroid/os/Bundle;

    .line 450
    .line 451
    if-nez v10, :cond_c

    .line 452
    .line 453
    new-array v10, v8, [Lkotlin/Pair;

    .line 454
    .line 455
    invoke-static {v10, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v8

    .line 459
    check-cast v8, [Lkotlin/Pair;

    .line 460
    .line 461
    invoke-static {v8}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 462
    .line 463
    .line 464
    move-result-object v10

    .line 465
    :cond_c
    const-string v8, "nav-entry-state:args"

    .line 466
    .line 467
    invoke-static {v9, v8, v10}, Lk5/f;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 468
    .line 469
    .line 470
    const-string v8, "nav-entry-state:saved-state"

    .line 471
    .line 472
    iget-object v7, v7, LR4/d;->d:Landroid/os/Bundle;

    .line 473
    .line 474
    invoke-static {v9, v8, v7}, Lk5/f;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    goto :goto_5

    .line 481
    :cond_d
    new-instance v3, Ljava/lang/StringBuilder;

    .line 482
    .line 483
    const-string v7, "android-support-nav:controller:backStackStates:"

    .line 484
    .line 485
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    const-string v5, "key"

    .line 496
    .line 497
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v4, v3, v6}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 501
    .line 502
    .line 503
    goto/16 :goto_4

    .line 504
    .line 505
    :cond_e
    const-string v0, "android-support-nav:controller:backStackStates"

    .line 506
    .line 507
    invoke-static {v0, v1, v4}, Lk5/f;->c(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V

    .line 508
    .line 509
    .line 510
    :cond_f
    iget-boolean v0, p0, LO4/w;->e:Z

    .line 511
    .line 512
    if-eqz v0, :cond_11

    .line 513
    .line 514
    if-nez v4, :cond_10

    .line 515
    .line 516
    new-array v0, v2, [Lkotlin/Pair;

    .line 517
    .line 518
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    check-cast v0, [Lkotlin/Pair;

    .line 523
    .line 524
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    :cond_10
    iget-boolean p0, p0, LO4/w;->e:Z

    .line 529
    .line 530
    const-string v0, "android-support-nav:controller:deepLinkHandled"

    .line 531
    .line 532
    invoke-virtual {v4, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 533
    .line 534
    .line 535
    :cond_11
    if-nez v4, :cond_12

    .line 536
    .line 537
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 538
    .line 539
    const-string v0, "EMPTY"

    .line 540
    .line 541
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    return-object p0

    .line 545
    :cond_12
    return-object v4
.end method
