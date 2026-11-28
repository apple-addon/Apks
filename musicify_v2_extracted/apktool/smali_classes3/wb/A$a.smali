.class public final Lwb/A$a;
.super Lxb/d$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwb/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ")",
            "Ljava/util/List<",
            "Lxb/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lxb/e;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    const-string v0, "dialog"

    .line 9
    .line 10
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, Ljava/util/Map;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    move-object v0, p1

    .line 19
    :cond_0
    check-cast v0, Ljava/util/Map;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v0, p1

    .line 23
    :goto_0
    const-string v1, "failureType"

    .line 24
    .line 25
    if-eqz p0, :cond_3

    .line 26
    .line 27
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    instance-of v3, v2, Ljava/lang/String;

    .line 32
    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    move-object v2, p1

    .line 36
    :cond_2
    check-cast v2, Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    invoke-static {v2}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-nez v2, :cond_6

    .line 45
    .line 46
    :cond_3
    if-eqz p0, :cond_5

    .line 47
    .line 48
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    instance-of v1, p0, Ljava/lang/Long;

    .line 53
    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    move-object p0, p1

    .line 57
    :cond_4
    move-object v2, p0

    .line 58
    check-cast v2, Ljava/lang/Long;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    move-object v2, p1

    .line 62
    :cond_6
    :goto_1
    const/4 p0, 0x0

    .line 63
    if-eqz v2, :cond_a

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 66
    .line 67
    .line 68
    move-result-wide v1

    .line 69
    sget-object v3, Lyb/c$a;->Companion:Lyb/c$a$a;

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lyb/c$a;->values()[Lyb/c$a;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    array-length v4, v3

    .line 79
    move v5, p0

    .line 80
    :goto_2
    if-ge v5, v4, :cond_8

    .line 81
    .line 82
    aget-object v6, v3, v5

    .line 83
    .line 84
    invoke-virtual {v6}, Lyb/c$a;->a()J

    .line 85
    .line 86
    .line 87
    move-result-wide v7

    .line 88
    cmp-long v7, v7, v1

    .line 89
    .line 90
    if-nez v7, :cond_7

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_8
    move-object v6, p1

    .line 97
    :goto_3
    if-nez v6, :cond_9

    .line 98
    .line 99
    sget-object v6, Lyb/c$a;->Unset:Lyb/c$a;

    .line 100
    .line 101
    :cond_9
    if-nez v6, :cond_b

    .line 102
    .line 103
    :cond_a
    sget-object v6, Lyb/c$a;->Unset:Lyb/c$a;

    .line 104
    .line 105
    :cond_b
    new-instance v1, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v2, "failure"

    .line 111
    .line 112
    const/4 v3, 0x1

    .line 113
    const-string v4, "kind"

    .line 114
    .line 115
    if-eqz v0, :cond_26

    .line 116
    .line 117
    new-instance v5, Lyb/c;

    .line 118
    .line 119
    invoke-direct {v5}, Lyb/c;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    instance-of v8, v7, Ljava/lang/String;

    .line 127
    .line 128
    if-nez v8, :cond_c

    .line 129
    .line 130
    move-object v7, p1

    .line 131
    :cond_c
    check-cast v7, Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v7, :cond_f

    .line 134
    .line 135
    sget-object v8, Lyb/c$b;->Companion:Lyb/c$b$a;

    .line 136
    .line 137
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    sget-object v8, Lyb/c$b;->Authentication:Lyb/c$b;

    .line 141
    .line 142
    new-instance v9, Lkotlin/Pair;

    .line 143
    .line 144
    const-string v10, "authorization"

    .line 145
    .line 146
    invoke-direct {v9, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v9}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    instance-of v8, v7, Lyb/c$b;

    .line 161
    .line 162
    if-nez v8, :cond_d

    .line 163
    .line 164
    move-object v7, p1

    .line 165
    :cond_d
    check-cast v7, Lyb/c$b;

    .line 166
    .line 167
    if-nez v7, :cond_e

    .line 168
    .line 169
    sget-object v7, Lyb/c$b;->Unknown:Lyb/c$b;

    .line 170
    .line 171
    :cond_e
    if-nez v7, :cond_10

    .line 172
    .line 173
    :cond_f
    sget-object v7, Lyb/c$b;->Unknown:Lyb/c$b;

    .line 174
    .line 175
    :cond_10
    iput-object v7, v5, Lyb/c;->a:Lyb/c$b;

    .line 176
    .line 177
    sget-object v8, Lyb/c$b;->Authentication:Lyb/c$b;

    .line 178
    .line 179
    if-ne v7, v8, :cond_13

    .line 180
    .line 181
    const-string v7, "m-allowed"

    .line 182
    .line 183
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    instance-of v9, v7, Ljava/lang/Boolean;

    .line 188
    .line 189
    if-nez v9, :cond_11

    .line 190
    .line 191
    move-object v7, p1

    .line 192
    :cond_11
    check-cast v7, Ljava/lang/Boolean;

    .line 193
    .line 194
    if-eqz v7, :cond_12

    .line 195
    .line 196
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    goto :goto_4

    .line 201
    :cond_12
    move v7, p0

    .line 202
    :goto_4
    if-eqz v7, :cond_13

    .line 203
    .line 204
    move v7, v3

    .line 205
    goto :goto_5

    .line 206
    :cond_13
    move v7, p0

    .line 207
    :goto_5
    iput-boolean v7, v5, Lyb/c;->d:Z

    .line 208
    .line 209
    iget-object v7, v5, Lyb/c;->a:Lyb/c$b;

    .line 210
    .line 211
    if-eq v7, v8, :cond_14

    .line 212
    .line 213
    sget-object v7, Lyb/c$b;->Default:Lyb/c$b;

    .line 214
    .line 215
    iput-object v7, v5, Lyb/c;->a:Lyb/c$b;

    .line 216
    .line 217
    :cond_14
    const-string v7, "explanation"

    .line 218
    .line 219
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    instance-of v9, v7, Ljava/lang/String;

    .line 224
    .line 225
    if-nez v9, :cond_15

    .line 226
    .line 227
    move-object v7, p1

    .line 228
    :cond_15
    check-cast v7, Ljava/lang/String;

    .line 229
    .line 230
    iput-object v7, v5, Lyb/c;->e:Ljava/lang/String;

    .line 231
    .line 232
    const-string v7, "message"

    .line 233
    .line 234
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    instance-of v9, v7, Ljava/lang/String;

    .line 239
    .line 240
    if-nez v9, :cond_16

    .line 241
    .line 242
    move-object v7, p1

    .line 243
    :cond_16
    check-cast v7, Ljava/lang/String;

    .line 244
    .line 245
    iput-object v7, v5, Lyb/c;->f:Ljava/lang/String;

    .line 246
    .line 247
    const-string v7, "cancelButtonString"

    .line 248
    .line 249
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    instance-of v9, v7, Ljava/lang/String;

    .line 254
    .line 255
    if-nez v9, :cond_17

    .line 256
    .line 257
    move-object v7, p1

    .line 258
    :cond_17
    check-cast v7, Ljava/lang/String;

    .line 259
    .line 260
    if-nez v7, :cond_19

    .line 261
    .line 262
    const-string v7, "cancelButton"

    .line 263
    .line 264
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    instance-of v9, v7, Ljava/lang/String;

    .line 269
    .line 270
    if-nez v9, :cond_18

    .line 271
    .line 272
    move-object v7, p1

    .line 273
    :cond_18
    check-cast v7, Ljava/lang/String;

    .line 274
    .line 275
    :cond_19
    const-string v9, "cancelButtonAction"

    .line 276
    .line 277
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    instance-of v10, v9, Ljava/util/Map;

    .line 282
    .line 283
    if-nez v10, :cond_1a

    .line 284
    .line 285
    move-object v9, p1

    .line 286
    :cond_1a
    check-cast v9, Ljava/util/Map;

    .line 287
    .line 288
    iget-object v10, v5, Lyb/c;->b:Ljava/util/ArrayList;

    .line 289
    .line 290
    if-eqz v7, :cond_1b

    .line 291
    .line 292
    invoke-static {v7, v9}, Lyb/b$a;->a(Ljava/lang/String;Ljava/util/Map;)Lyb/b;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    :cond_1b
    const-string v7, "otherButtonString"

    .line 300
    .line 301
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v7

    .line 305
    instance-of v9, v7, Ljava/lang/String;

    .line 306
    .line 307
    if-nez v9, :cond_1c

    .line 308
    .line 309
    move-object v7, p1

    .line 310
    :cond_1c
    check-cast v7, Ljava/lang/String;

    .line 311
    .line 312
    const-string v9, "otherButtonAction"

    .line 313
    .line 314
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    instance-of v11, v9, Ljava/util/Map;

    .line 319
    .line 320
    if-nez v11, :cond_1d

    .line 321
    .line 322
    move-object v9, p1

    .line 323
    :cond_1d
    check-cast v9, Ljava/util/Map;

    .line 324
    .line 325
    if-eqz v7, :cond_1e

    .line 326
    .line 327
    invoke-static {v7, v9}, Lyb/b$a;->a(Ljava/lang/String;Ljava/util/Map;)Lyb/b;

    .line 328
    .line 329
    .line 330
    move-result-object v7

    .line 331
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    :cond_1e
    const-string v7, "okButtonString"

    .line 335
    .line 336
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    instance-of v9, v7, Ljava/lang/String;

    .line 341
    .line 342
    if-nez v9, :cond_1f

    .line 343
    .line 344
    move-object v7, p1

    .line 345
    :cond_1f
    check-cast v7, Ljava/lang/String;

    .line 346
    .line 347
    if-nez v7, :cond_21

    .line 348
    .line 349
    const-string v7, "okButton"

    .line 350
    .line 351
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v7

    .line 355
    instance-of v9, v7, Ljava/lang/String;

    .line 356
    .line 357
    if-nez v9, :cond_20

    .line 358
    .line 359
    move-object v7, p1

    .line 360
    :cond_20
    check-cast v7, Ljava/lang/String;

    .line 361
    .line 362
    :cond_21
    const-string v9, "okButtonAction"

    .line 363
    .line 364
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    instance-of v9, v0, Ljava/util/Map;

    .line 369
    .line 370
    if-nez v9, :cond_22

    .line 371
    .line 372
    goto :goto_6

    .line 373
    :cond_22
    move-object p1, v0

    .line 374
    :goto_6
    check-cast p1, Ljava/util/Map;

    .line 375
    .line 376
    if-eqz v7, :cond_23

    .line 377
    .line 378
    invoke-static {v7, p1}, Lyb/b$a;->a(Ljava/lang/String;Ljava/util/Map;)Lyb/b;

    .line 379
    .line 380
    .line 381
    move-result-object p1

    .line 382
    invoke-virtual {v10, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    :cond_23
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    iput-object v6, v5, Lyb/c;->g:Lyb/c$a;

    .line 389
    .line 390
    iget-object p1, v5, Lyb/c;->a:Lyb/c$b;

    .line 391
    .line 392
    if-nez p1, :cond_24

    .line 393
    .line 394
    sget-object p1, Lyb/c$b;->Unknown:Lyb/c$b;

    .line 395
    .line 396
    :cond_24
    if-ne p1, v8, :cond_25

    .line 397
    .line 398
    new-instance p1, Lwb/h;

    .line 399
    .line 400
    invoke-direct {p1, v5}, Lwb/h;-><init>(Lyb/c;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    goto :goto_7

    .line 407
    :cond_25
    new-instance p0, Lwb/A;

    .line 408
    .line 409
    invoke-direct {p0, v5}, Lwb/A;-><init>(Lyb/c;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move p0, v3

    .line 416
    :goto_7
    move v3, p0

    .line 417
    :cond_26
    if-eqz v3, :cond_28

    .line 418
    .line 419
    new-instance p0, Lyb/c;

    .line 420
    .line 421
    invoke-direct {p0}, Lyb/c;-><init>()V

    .line 422
    .line 423
    .line 424
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    iput-object v6, p0, Lyb/c;->g:Lyb/c$a;

    .line 428
    .line 429
    sget-object p1, Lyb/c$a;->BagSyncDataMissing:Lyb/c$a;

    .line 430
    .line 431
    sget-object v0, Lyb/c$a;->UnknownErrorHasOccurred:Lyb/c$a;

    .line 432
    .line 433
    filled-new-array {p1, v0}, [Lyb/c$a;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 438
    .line 439
    .line 440
    move-result-object p1

    .line 441
    invoke-interface {p1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result p1

    .line 445
    if-eqz p1, :cond_27

    .line 446
    .line 447
    sget-object p1, Lyb/c$b;->Default:Lyb/c$b;

    .line 448
    .line 449
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    iput-object p1, p0, Lyb/c;->a:Lyb/c$b;

    .line 453
    .line 454
    new-instance p1, Lwb/A;

    .line 455
    .line 456
    invoke-direct {p1, p0}, Lwb/A;-><init>(Lyb/c;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    return-object v1

    .line 463
    :cond_27
    sget-object p1, Lyb/c$a;->AccountMissing:Lyb/c$a;

    .line 464
    .line 465
    sget-object v0, Lyb/c$a;->WeakTokenMissing:Lyb/c$a;

    .line 466
    .line 467
    sget-object v2, Lyb/c$a;->XTokenMissing:Lyb/c$a;

    .line 468
    .line 469
    sget-object v3, Lyb/c$a;->WeakTokenExpired:Lyb/c$a;

    .line 470
    .line 471
    filled-new-array {p1, v0, v2, v3}, [Lyb/c$a;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    invoke-interface {p1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result p1

    .line 483
    if-eqz p1, :cond_28

    .line 484
    .line 485
    sget-object p1, Lyb/c$b;->Authentication:Lyb/c$b;

    .line 486
    .line 487
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    iput-object p1, p0, Lyb/c;->a:Lyb/c$b;

    .line 491
    .line 492
    new-instance p1, Lwb/h;

    .line 493
    .line 494
    invoke-direct {p1, p0}, Lwb/h;-><init>(Lyb/c;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    :cond_28
    return-object v1
.end method
