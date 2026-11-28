.class public final Lcom/apple/android/music/profiles/CuratorLabelFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/CuratorLabelFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/CuratorLabelFragment$a;->a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/CuratorLabelFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x6

    .line 5
    const/4 v3, 0x2

    .line 6
    move-object/from16 v9, p1

    .line 7
    .line 8
    check-cast v9, Lz0/n;

    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    check-cast v4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const/4 v5, 0x3

    .line 19
    and-int/2addr v4, v5

    .line 20
    if-ne v4, v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_1
    :goto_0
    const/4 v4, 0x0

    .line 35
    invoke-static {v4, v9, v5}, LU/O;->a(ILz0/n;I)LU/L;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    sget v4, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 40
    .line 41
    iget-object v11, v0, Lcom/apple/android/music/profiles/CuratorLabelFragment$a;->b:Lz0/t0;

    .line 42
    .line 43
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lcom/apple/android/music/profiles/W;

    .line 48
    .line 49
    instance-of v6, v4, Lcom/apple/android/music/profiles/W$d;

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    if-eqz v6, :cond_2

    .line 53
    .line 54
    check-cast v4, Lcom/apple/android/music/profiles/W$d;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move-object v4, v7

    .line 58
    :goto_1
    const v6, 0x25ac7695

    .line 59
    .line 60
    .line 61
    invoke-interface {v9, v6}, Lz0/n;->P(I)V

    .line 62
    .line 63
    .line 64
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    iget-object v0, v0, Lcom/apple/android/music/profiles/CuratorLabelFragment$a;->a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 67
    .line 68
    if-nez v4, :cond_3

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object v6, v4, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 72
    .line 73
    iget-boolean v8, v6, Lcom/apple/android/music/profiles/d0;->f:Z

    .line 74
    .line 75
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    const v10, 0x1a418a28

    .line 80
    .line 81
    .line 82
    invoke-interface {v9, v10}, Lz0/n;->P(I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    invoke-interface {v9, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v13

    .line 93
    or-int/2addr v10, v13

    .line 94
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v13

    .line 98
    if-nez v10, :cond_4

    .line 99
    .line 100
    if-ne v13, v12, :cond_5

    .line 101
    .line 102
    :cond_4
    new-instance v13, Lcom/apple/android/music/profiles/C;

    .line 103
    .line 104
    invoke-direct {v13, v0, v4, v7}, Lcom/apple/android/music/profiles/C;-><init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;Lcom/apple/android/music/profiles/W$d;Lkotlin/coroutines/Continuation;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v9, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    check-cast v13, Loi/p;

    .line 111
    .line 112
    invoke-interface {v9}, Lz0/n;->J()V

    .line 113
    .line 114
    .line 115
    invoke-static {v8, v13, v9}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    const v7, 0x25acc654

    .line 119
    .line 120
    .line 121
    invoke-interface {v9, v7}, Lz0/n;->P(I)V

    .line 122
    .line 123
    .line 124
    iget-boolean v6, v6, Lcom/apple/android/music/profiles/d0;->f:Z

    .line 125
    .line 126
    if-eqz v6, :cond_8

    .line 127
    .line 128
    sget-object v6, LBa/j0;->a:LBa/j0;

    .line 129
    .line 130
    const v7, 0x1a41f2b5

    .line 131
    .line 132
    .line 133
    invoke-interface {v9, v7}, Lz0/n;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    invoke-interface {v9, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    or-int/2addr v7, v8

    .line 145
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    if-nez v7, :cond_6

    .line 150
    .line 151
    if-ne v8, v12, :cond_7

    .line 152
    .line 153
    :cond_6
    new-instance v8, LI/T;

    .line 154
    .line 155
    invoke-direct {v8, v0, v3, v4}, LI/T;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v9, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_7
    check-cast v8, Loi/l;

    .line 162
    .line 163
    invoke-interface {v9}, Lz0/n;->J()V

    .line 164
    .line 165
    .line 166
    const/4 v7, 0x1

    .line 167
    const/16 v10, 0x61b0

    .line 168
    .line 169
    move-object v4, v6

    .line 170
    const/4 v6, 0x0

    .line 171
    invoke-virtual/range {v4 .. v10}, LBa/j0;->e(LU/L;IZLoi/l;Lz0/n;I)V

    .line 172
    .line 173
    .line 174
    :cond_8
    invoke-interface {v9}, Lz0/n;->J()V

    .line 175
    .line 176
    .line 177
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    :goto_2
    invoke-interface {v9}, Lz0/n;->J()V

    .line 180
    .line 181
    .line 182
    const v3, 0x25ad443e

    .line 183
    .line 184
    .line 185
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    if-nez v3, :cond_9

    .line 197
    .line 198
    if-ne v4, v12, :cond_a

    .line 199
    .line 200
    :cond_9
    new-instance v4, Lcom/apple/android/music/profiles/A;

    .line 201
    .line 202
    invoke-direct {v4, v0}, Lcom/apple/android/music/profiles/A;-><init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_a
    move-object v14, v4

    .line 209
    check-cast v14, Loi/p;

    .line 210
    .line 211
    invoke-interface {v9}, Lz0/n;->J()V

    .line 212
    .line 213
    .line 214
    const v3, 0x25ad54ba

    .line 215
    .line 216
    .line 217
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    if-nez v3, :cond_b

    .line 229
    .line 230
    if-ne v4, v12, :cond_c

    .line 231
    .line 232
    :cond_b
    new-instance v4, Lcom/apple/android/music/profiles/B;

    .line 233
    .line 234
    invoke-direct {v4, v0}, Lcom/apple/android/music/profiles/B;-><init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_c
    move-object v15, v4

    .line 241
    check-cast v15, Loi/q;

    .line 242
    .line 243
    invoke-interface {v9}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    const v3, 0x25ad7bd7

    .line 247
    .line 248
    .line 249
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    if-nez v3, :cond_d

    .line 261
    .line 262
    if-ne v4, v12, :cond_e

    .line 263
    .line 264
    :cond_d
    new-instance v4, La7/b;

    .line 265
    .line 266
    const/4 v3, 0x1

    .line 267
    invoke-direct {v4, v0, v3}, La7/b;-><init>(Ljava/lang/Object;I)V

    .line 268
    .line 269
    .line 270
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    :cond_e
    move-object/from16 v16, v4

    .line 274
    .line 275
    check-cast v16, Loi/p;

    .line 276
    .line 277
    invoke-interface {v9}, Lz0/n;->J()V

    .line 278
    .line 279
    .line 280
    const v3, 0x25ad8f7a

    .line 281
    .line 282
    .line 283
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 284
    .line 285
    .line 286
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    if-nez v3, :cond_f

    .line 295
    .line 296
    if-ne v4, v12, :cond_10

    .line 297
    .line 298
    :cond_f
    new-instance v4, LCk/l0;

    .line 299
    .line 300
    invoke-direct {v4, v0, v2}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 301
    .line 302
    .line 303
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    :cond_10
    move-object/from16 v17, v4

    .line 307
    .line 308
    check-cast v17, Loi/l;

    .line 309
    .line 310
    invoke-interface {v9}, Lz0/n;->J()V

    .line 311
    .line 312
    .line 313
    const v3, 0x25ada174

    .line 314
    .line 315
    .line 316
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v3

    .line 323
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    if-nez v3, :cond_11

    .line 328
    .line 329
    if-ne v4, v12, :cond_12

    .line 330
    .line 331
    :cond_11
    new-instance v4, LN5/Q;

    .line 332
    .line 333
    invoke-direct {v4, v0, v1}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 334
    .line 335
    .line 336
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    :cond_12
    move-object/from16 v18, v4

    .line 340
    .line 341
    check-cast v18, Loi/a;

    .line 342
    .line 343
    invoke-interface {v9}, Lz0/n;->J()V

    .line 344
    .line 345
    .line 346
    const v3, 0x25adad25

    .line 347
    .line 348
    .line 349
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    if-nez v3, :cond_13

    .line 361
    .line 362
    if-ne v4, v12, :cond_14

    .line 363
    .line 364
    :cond_13
    new-instance v4, LN5/S;

    .line 365
    .line 366
    invoke-direct {v4, v0, v1}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 367
    .line 368
    .line 369
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    :cond_14
    move-object/from16 v19, v4

    .line 373
    .line 374
    check-cast v19, Loi/a;

    .line 375
    .line 376
    invoke-interface {v9}, Lz0/n;->J()V

    .line 377
    .line 378
    .line 379
    new-instance v13, Lcom/apple/android/music/profiles/D;

    .line 380
    .line 381
    invoke-direct/range {v13 .. v19}, Lcom/apple/android/music/profiles/D;-><init>(Loi/p;Loi/q;Loi/p;Loi/l;Loi/a;Loi/a;)V

    .line 382
    .line 383
    .line 384
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    move-object v4, v1

    .line 389
    check-cast v4, Lcom/apple/android/music/profiles/W;

    .line 390
    .line 391
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/CuratorLabelFragment;->t1()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-virtual {v0}, LYb/i;->getMixedContentLockupFactory()LZb/g;

    .line 400
    .line 401
    .line 402
    move-result-object v7

    .line 403
    const v3, 0x25ade7fb

    .line 404
    .line 405
    .line 406
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 407
    .line 408
    .line 409
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v6

    .line 417
    if-nez v3, :cond_15

    .line 418
    .line 419
    if-ne v6, v12, :cond_16

    .line 420
    .line 421
    :cond_15
    new-instance v6, LN5/T;

    .line 422
    .line 423
    invoke-direct {v6, v0, v2}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 424
    .line 425
    .line 426
    invoke-interface {v9, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    :cond_16
    move-object v10, v6

    .line 430
    check-cast v10, Loi/a;

    .line 431
    .line 432
    invoke-interface {v9}, Lz0/n;->J()V

    .line 433
    .line 434
    .line 435
    move-object v11, v9

    .line 436
    const/4 v9, 0x0

    .line 437
    const/4 v12, 0x0

    .line 438
    move-object v8, v5

    .line 439
    move-object v6, v13

    .line 440
    move-object v5, v1

    .line 441
    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/profiles/S;->b(Lcom/apple/android/music/profiles/W;Ljava/lang/String;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Loi/l;Loi/a;Lz0/n;I)V

    .line 442
    .line 443
    .line 444
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 445
    .line 446
    return-object v0
.end method
