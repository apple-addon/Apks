.class public final Lcom/apple/android/music/room2/PathRoomFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room2/PathRoomFragment;->RoomContent(Lcom/apple/android/music/room2/b;ZLZb/g;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LW8/c;

.field public final synthetic b:Lmh/w;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Lcom/apple/android/music/room2/b$c;

.field public final synthetic f:Lcom/apple/android/music/room2/PathRoomFragment;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LW8/c;Lmh/w;ZZLcom/apple/android/music/room2/b$c;Lcom/apple/android/music/room2/PathRoomFragment;Ljava/lang/String;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->a:LW8/c;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->b:Lmh/w;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->e:Lcom/apple/android/music/room2/b$c;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->f:Lcom/apple/android/music/room2/PathRoomFragment;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-boolean p8, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lcom/apple/android/music/room2/PathRoomFragment$c;->j:Z

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    check-cast v5, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_a

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LW8/c;->edgeToEdge:LW8/c;

    .line 33
    .line 34
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 35
    .line 36
    iget-object v4, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->a:LW8/c;

    .line 37
    .line 38
    iget-object v13, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->f:Lcom/apple/android/music/room2/PathRoomFragment;

    .line 39
    .line 40
    const/16 v6, 0x180

    .line 41
    .line 42
    const/4 v7, 0x6

    .line 43
    iget-object v8, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->b:Lmh/w;

    .line 44
    .line 45
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 46
    .line 47
    const/4 v10, 0x0

    .line 48
    const/4 v12, 0x1

    .line 49
    iget-boolean v14, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->d:Z

    .line 50
    .line 51
    iget-boolean v15, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->c:Z

    .line 52
    .line 53
    iget-object v11, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->e:Lcom/apple/android/music/room2/b$c;

    .line 54
    .line 55
    if-ne v4, v1, :cond_11

    .line 56
    .line 57
    const v1, -0x667ef095

    .line 58
    .line 59
    .line 60
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 61
    .line 62
    .line 63
    invoke-static {v9, v8, v10, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    sget-object v4, LSb/v;->a:LSb/v;

    .line 68
    .line 69
    const v7, -0x5e250b6a

    .line 70
    .line 71
    .line 72
    invoke-interface {v5, v7}, Lz0/n;->P(I)V

    .line 73
    .line 74
    .line 75
    if-nez v15, :cond_3

    .line 76
    .line 77
    if-eqz v14, :cond_3

    .line 78
    .line 79
    invoke-static {v5}, LRb/I;->a(Lz0/n;)Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_2

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const/4 v7, 0x0

    .line 87
    goto :goto_2

    .line 88
    :cond_3
    :goto_1
    move v7, v12

    .line 89
    :goto_2
    invoke-interface {v5}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    invoke-static {v7, v10, v5, v6, v2}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    move-object v2, v1

    .line 100
    iget-object v1, v11, Lcom/apple/android/music/room2/b$c;->d:Ljava/util/List;

    .line 101
    .line 102
    iget-object v4, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->g:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {v13, v4}, Lcom/apple/android/music/room2/PathRoomFragment;->access$ignoreStartPaddingOnStackedList(Lcom/apple/android/music/room2/PathRoomFragment;Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_4

    .line 109
    .line 110
    iget-boolean v6, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->h:Z

    .line 111
    .line 112
    if-nez v6, :cond_4

    .line 113
    .line 114
    move v6, v12

    .line 115
    goto :goto_3

    .line 116
    :cond_4
    const/4 v6, 0x0

    .line 117
    :goto_3
    invoke-static {v13, v4}, Lcom/apple/android/music/room2/PathRoomFragment;->access$ignoreEndPaddingOnStackedList(Lcom/apple/android/music/room2/PathRoomFragment;Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v15, :cond_7

    .line 122
    .line 123
    const v8, -0x6675b4f4

    .line 124
    .line 125
    .line 126
    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 127
    .line 128
    .line 129
    const v8, -0x5e24cfd2

    .line 130
    .line 131
    .line 132
    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    invoke-interface {v5, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    or-int/2addr v8, v10

    .line 144
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    if-nez v8, :cond_5

    .line 149
    .line 150
    if-ne v10, v3, :cond_6

    .line 151
    .line 152
    :cond_5
    new-instance v10, LAa/h;

    .line 153
    .line 154
    const/4 v8, 0x0

    .line 155
    invoke-direct {v10, v13, v8, v11}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v5, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_6
    move-object v11, v10

    .line 162
    check-cast v11, Loi/l;

    .line 163
    .line 164
    invoke-interface {v5}, Lz0/n;->J()V

    .line 165
    .line 166
    .line 167
    invoke-interface {v5}, Lz0/n;->J()V

    .line 168
    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_7
    if-eqz v14, :cond_a

    .line 172
    .line 173
    const v8, -0x666eac0c

    .line 174
    .line 175
    .line 176
    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    const v8, -0x5e2495ba

    .line 180
    .line 181
    .line 182
    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    invoke-interface {v5, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    or-int/2addr v8, v10

    .line 194
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    if-nez v8, :cond_8

    .line 199
    .line 200
    if-ne v10, v3, :cond_9

    .line 201
    .line 202
    :cond_8
    new-instance v10, LAa/i;

    .line 203
    .line 204
    const/4 v8, 0x0

    .line 205
    invoke-direct {v10, v13, v8, v11}, LAa/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v5, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :cond_9
    move-object v11, v10

    .line 212
    check-cast v11, Loi/l;

    .line 213
    .line 214
    invoke-interface {v5}, Lz0/n;->J()V

    .line 215
    .line 216
    .line 217
    invoke-interface {v5}, Lz0/n;->J()V

    .line 218
    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_a
    const v8, -0x6669a209

    .line 222
    .line 223
    .line 224
    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v5}, Lz0/n;->J()V

    .line 228
    .line 229
    .line 230
    const/4 v11, 0x0

    .line 231
    :goto_4
    iget-boolean v0, v0, Lcom/apple/android/music/room2/PathRoomFragment$c;->j:Z

    .line 232
    .line 233
    if-nez v0, :cond_c

    .line 234
    .line 235
    invoke-static {v13, v4}, Lcom/apple/android/music/room2/PathRoomFragment;->access$getExpandedDisplayStyleFromType(Lcom/apple/android/music/room2/PathRoomFragment;Ljava/lang/String;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_b

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_b
    const/4 v8, 0x0

    .line 243
    goto :goto_6

    .line 244
    :cond_c
    :goto_5
    move v8, v12

    .line 245
    :goto_6
    const v0, -0x5e24600f

    .line 246
    .line 247
    .line 248
    invoke-interface {v5, v0}, Lz0/n;->P(I)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    if-nez v0, :cond_d

    .line 260
    .line 261
    if-ne v4, v3, :cond_e

    .line 262
    .line 263
    :cond_d
    new-instance v4, LAa/j;

    .line 264
    .line 265
    const/4 v0, 0x0

    .line 266
    invoke-direct {v4, v13, v0}, LAa/j;-><init>(Ljava/lang/Object;I)V

    .line 267
    .line 268
    .line 269
    invoke-interface {v5, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    :cond_e
    check-cast v4, Loi/q;

    .line 273
    .line 274
    invoke-interface {v5}, Lz0/n;->J()V

    .line 275
    .line 276
    .line 277
    const v0, -0x5e243016

    .line 278
    .line 279
    .line 280
    invoke-interface {v5, v0}, Lz0/n;->P(I)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    if-nez v0, :cond_f

    .line 292
    .line 293
    if-ne v10, v3, :cond_10

    .line 294
    .line 295
    :cond_f
    new-instance v10, LAa/k;

    .line 296
    .line 297
    const/4 v0, 0x0

    .line 298
    invoke-direct {v10, v13, v0}, LAa/k;-><init>(Ljava/lang/Object;I)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v5, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    :cond_10
    check-cast v10, Loi/p;

    .line 305
    .line 306
    invoke-interface {v5}, Lz0/n;->J()V

    .line 307
    .line 308
    .line 309
    const/4 v3, 0x0

    .line 310
    move-object v0, v2

    .line 311
    move-object v2, v11

    .line 312
    const/4 v11, 0x0

    .line 313
    const/16 v12, 0x8

    .line 314
    .line 315
    move v14, v6

    .line 316
    move-object v6, v4

    .line 317
    move v4, v14

    .line 318
    move-object v14, v10

    .line 319
    move-object v10, v5

    .line 320
    move v5, v7

    .line 321
    move-object v7, v14

    .line 322
    const/4 v14, 0x0

    .line 323
    invoke-static/range {v0 .. v12}, LSb/K3;->a(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;Lz0/n;II)V

    .line 324
    .line 325
    .line 326
    move-object v5, v10

    .line 327
    invoke-interface {v5}, Lz0/n;->J()V

    .line 328
    .line 329
    .line 330
    goto/16 :goto_9

    .line 331
    .line 332
    :cond_11
    const/4 v0, 0x0

    .line 333
    const v1, -0x665c40c7

    .line 334
    .line 335
    .line 336
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 337
    .line 338
    .line 339
    invoke-static {v9, v8, v10, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    sget-object v7, LSb/v;->a:LSb/v;

    .line 344
    .line 345
    const v8, -0x5e23ebaa

    .line 346
    .line 347
    .line 348
    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 349
    .line 350
    .line 351
    if-nez v15, :cond_13

    .line 352
    .line 353
    if-eqz v14, :cond_13

    .line 354
    .line 355
    invoke-static {v5}, LRb/I;->a(Lz0/n;)Z

    .line 356
    .line 357
    .line 358
    move-result v8

    .line 359
    if-eqz v8, :cond_12

    .line 360
    .line 361
    goto :goto_7

    .line 362
    :cond_12
    move v12, v0

    .line 363
    :cond_13
    :goto_7
    invoke-interface {v5}, Lz0/n;->J()V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    invoke-static {v12, v10, v5, v6, v2}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    iget-object v2, v11, Lcom/apple/android/music/room2/b$c;->d:Ljava/util/List;

    .line 374
    .line 375
    if-eqz v15, :cond_16

    .line 376
    .line 377
    const v6, -0x66550487

    .line 378
    .line 379
    .line 380
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 381
    .line 382
    .line 383
    const v6, -0x5e23c1df

    .line 384
    .line 385
    .line 386
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 387
    .line 388
    .line 389
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v6

    .line 393
    invoke-interface {v5, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v8

    .line 397
    or-int/2addr v6, v8

    .line 398
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v8

    .line 402
    if-nez v6, :cond_14

    .line 403
    .line 404
    if-ne v8, v3, :cond_15

    .line 405
    .line 406
    :cond_14
    new-instance v8, LAa/l;

    .line 407
    .line 408
    const/4 v6, 0x0

    .line 409
    invoke-direct {v8, v13, v6, v11}, LAa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    invoke-interface {v5, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    :cond_15
    move-object v11, v8

    .line 416
    check-cast v11, Loi/l;

    .line 417
    .line 418
    invoke-interface {v5}, Lz0/n;->J()V

    .line 419
    .line 420
    .line 421
    invoke-interface {v5}, Lz0/n;->J()V

    .line 422
    .line 423
    .line 424
    goto :goto_8

    .line 425
    :cond_16
    if-eqz v14, :cond_19

    .line 426
    .line 427
    const v6, -0x664f1cac

    .line 428
    .line 429
    .line 430
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 431
    .line 432
    .line 433
    const v6, -0x5e23911a

    .line 434
    .line 435
    .line 436
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 437
    .line 438
    .line 439
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v6

    .line 443
    invoke-interface {v5, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v8

    .line 447
    or-int/2addr v6, v8

    .line 448
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v8

    .line 452
    if-nez v6, :cond_17

    .line 453
    .line 454
    if-ne v8, v3, :cond_18

    .line 455
    .line 456
    :cond_17
    new-instance v8, LAa/m;

    .line 457
    .line 458
    const/4 v6, 0x0

    .line 459
    invoke-direct {v8, v13, v6, v11}, LAa/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v5, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :cond_18
    move-object v11, v8

    .line 466
    check-cast v11, Loi/l;

    .line 467
    .line 468
    invoke-interface {v5}, Lz0/n;->J()V

    .line 469
    .line 470
    .line 471
    invoke-interface {v5}, Lz0/n;->J()V

    .line 472
    .line 473
    .line 474
    goto :goto_8

    .line 475
    :cond_19
    const v6, -0x664a12a9

    .line 476
    .line 477
    .line 478
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 479
    .line 480
    .line 481
    invoke-interface {v5}, Lz0/n;->J()V

    .line 482
    .line 483
    .line 484
    const/4 v11, 0x0

    .line 485
    :goto_8
    const v6, -0x5e235b6f

    .line 486
    .line 487
    .line 488
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 489
    .line 490
    .line 491
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v6

    .line 495
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v8

    .line 499
    if-nez v6, :cond_1a

    .line 500
    .line 501
    if-ne v8, v3, :cond_1b

    .line 502
    .line 503
    :cond_1a
    new-instance v8, LAa/n;

    .line 504
    .line 505
    const/4 v6, 0x0

    .line 506
    invoke-direct {v8, v13, v6}, LAa/n;-><init>(Ljava/lang/Object;I)V

    .line 507
    .line 508
    .line 509
    invoke-interface {v5, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    :cond_1b
    check-cast v8, Loi/q;

    .line 513
    .line 514
    invoke-interface {v5}, Lz0/n;->J()V

    .line 515
    .line 516
    .line 517
    const v6, -0x5e232b76

    .line 518
    .line 519
    .line 520
    invoke-interface {v5, v6}, Lz0/n;->P(I)V

    .line 521
    .line 522
    .line 523
    invoke-interface {v5, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v6

    .line 527
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v9

    .line 531
    if-nez v6, :cond_1c

    .line 532
    .line 533
    if-ne v9, v3, :cond_1d

    .line 534
    .line 535
    :cond_1c
    new-instance v9, LAa/o;

    .line 536
    .line 537
    const/4 v3, 0x0

    .line 538
    invoke-direct {v9, v13, v3}, LAa/o;-><init>(Ljava/lang/Object;I)V

    .line 539
    .line 540
    .line 541
    invoke-interface {v5, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 542
    .line 543
    .line 544
    :cond_1d
    move-object v6, v9

    .line 545
    check-cast v6, Loi/p;

    .line 546
    .line 547
    invoke-interface {v5}, Lz0/n;->J()V

    .line 548
    .line 549
    .line 550
    const/4 v9, 0x0

    .line 551
    const/16 v10, 0x8

    .line 552
    .line 553
    const/4 v3, 0x0

    .line 554
    move-object v14, v8

    .line 555
    move-object v8, v5

    .line 556
    move-object v5, v14

    .line 557
    move v14, v0

    .line 558
    move-object v0, v1

    .line 559
    move-object v1, v4

    .line 560
    move-object v4, v11

    .line 561
    invoke-static/range {v0 .. v10}, LSb/E3;->a(LO0/i;LW8/c;Ljava/util/List;Ljava/lang/String;Loi/l;Loi/q;Loi/p;LS/T0;Lz0/n;II)V

    .line 562
    .line 563
    .line 564
    move-object v5, v8

    .line 565
    invoke-interface {v5}, Lz0/n;->J()V

    .line 566
    .line 567
    .line 568
    :goto_9
    sget-object v0, LBa/C;->a:LBa/C;

    .line 569
    .line 570
    invoke-virtual {v13, v5, v14}, Lcom/apple/android/music/room2/PathRoomFragment;->rememberActionItems(Lz0/n;I)Ljava/util/List;

    .line 571
    .line 572
    .line 573
    move-result-object v1

    .line 574
    const/16 v6, 0x6000

    .line 575
    .line 576
    const/16 v7, 0xe

    .line 577
    .line 578
    const/4 v2, 0x0

    .line 579
    const/4 v3, 0x0

    .line 580
    const/4 v4, 0x0

    .line 581
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 582
    .line 583
    .line 584
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 585
    .line 586
    return-object v0
.end method
