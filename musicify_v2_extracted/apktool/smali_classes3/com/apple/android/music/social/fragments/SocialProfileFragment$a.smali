.class public final Lcom/apple/android/music/social/fragments/SocialProfileFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/fragments/SocialProfileFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialProfileFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment$a;->a:Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/2addr v2, v1

    .line 16
    const/4 v3, 0x2

    .line 17
    if-ne v2, v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v13}, Lz0/n;->j()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {v13}, Lz0/n;->I()V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :cond_1
    :goto_0
    sget v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment$a;->a:Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getSectionsState()Landroidx/lifecycle/H;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    sget-object v3, Lab/g$b;->a:Lab/g$b;

    .line 44
    .line 45
    const/16 v4, 0x30

    .line 46
    .line 47
    invoke-static {v2, v3, v13, v4}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    sget-object v3, LRb/n;->i:Lz0/E1;

    .line 52
    .line 53
    invoke-interface {v13, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, LN8/q;

    .line 58
    .line 59
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Lab/g;

    .line 64
    .line 65
    const v5, -0x7949d1fc

    .line 66
    .line 67
    .line 68
    invoke-interface {v13, v5}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v13, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    or-int/2addr v5, v6

    .line 80
    invoke-interface {v13, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    or-int/2addr v5, v6

    .line 85
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 90
    .line 91
    if-nez v5, :cond_2

    .line 92
    .line 93
    if-ne v6, v7, :cond_3

    .line 94
    .line 95
    :cond_2
    new-instance v6, Lcom/apple/android/music/social/fragments/q;

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    invoke-direct {v6, p0, v3, v2, v5}, Lcom/apple/android/music/social/fragments/q;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;LN8/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v13, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    check-cast v6, Loi/p;

    .line 105
    .line 106
    invoke-interface {v13}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    invoke-static {v4, v6, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    check-cast v2, Lab/g;

    .line 117
    .line 118
    const v3, -0x7949b218

    .line 119
    .line 120
    .line 121
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-nez v3, :cond_4

    .line 133
    .line 134
    if-ne v4, v7, :cond_5

    .line 135
    .line 136
    :cond_4
    new-instance v4, LF7/l;

    .line 137
    .line 138
    const/16 v3, 0xa

    .line 139
    .line 140
    invoke-direct {v4, p0, v3}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v13, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_5
    move-object v3, v4

    .line 147
    check-cast v3, Loi/a;

    .line 148
    .line 149
    invoke-interface {v13}, Lz0/n;->J()V

    .line 150
    .line 151
    .line 152
    const v4, -0x7949a9a1

    .line 153
    .line 154
    .line 155
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    if-nez v4, :cond_6

    .line 167
    .line 168
    if-ne v5, v7, :cond_7

    .line 169
    .line 170
    :cond_6
    new-instance v5, LF7/m;

    .line 171
    .line 172
    const/16 v4, 0x9

    .line 173
    .line 174
    invoke-direct {v5, p0, v4}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v13, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    :cond_7
    move-object v4, v5

    .line 181
    check-cast v4, Loi/a;

    .line 182
    .line 183
    invoke-interface {v13}, Lz0/n;->J()V

    .line 184
    .line 185
    .line 186
    const v5, -0x7949a205

    .line 187
    .line 188
    .line 189
    invoke-interface {v13, v5}, Lz0/n;->P(I)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    if-nez v5, :cond_8

    .line 201
    .line 202
    if-ne v6, v7, :cond_9

    .line 203
    .line 204
    :cond_8
    new-instance v6, LF7/n;

    .line 205
    .line 206
    const/4 v5, 0x6

    .line 207
    invoke-direct {v6, p0, v5}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 208
    .line 209
    .line 210
    invoke-interface {v13, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_9
    move-object v5, v6

    .line 214
    check-cast v5, Loi/a;

    .line 215
    .line 216
    invoke-interface {v13}, Lz0/n;->J()V

    .line 217
    .line 218
    .line 219
    const v6, -0x794999de

    .line 220
    .line 221
    .line 222
    invoke-interface {v13, v6}, Lz0/n;->P(I)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    if-nez v6, :cond_a

    .line 234
    .line 235
    if-ne v8, v7, :cond_b

    .line 236
    .line 237
    :cond_a
    new-instance v8, LF7/o;

    .line 238
    .line 239
    invoke-direct {v8, p0, v1}, LF7/o;-><init>(Ljava/lang/Object;I)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v13, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_b
    move-object v6, v8

    .line 246
    check-cast v6, Loi/a;

    .line 247
    .line 248
    invoke-interface {v13}, Lz0/n;->J()V

    .line 249
    .line 250
    .line 251
    const v1, -0x794991cd

    .line 252
    .line 253
    .line 254
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    if-nez v1, :cond_c

    .line 266
    .line 267
    if-ne v8, v7, :cond_d

    .line 268
    .line 269
    :cond_c
    new-instance v8, LSa/J;

    .line 270
    .line 271
    invoke-direct {v8, p0, v0}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v13, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    :cond_d
    check-cast v8, Loi/l;

    .line 278
    .line 279
    invoke-interface {v13}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    const v1, -0x7949870a

    .line 283
    .line 284
    .line 285
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 286
    .line 287
    .line 288
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v9

    .line 296
    if-nez v1, :cond_e

    .line 297
    .line 298
    if-ne v9, v7, :cond_f

    .line 299
    .line 300
    :cond_e
    new-instance v9, Lcom/apple/android/music/social/fragments/p;

    .line 301
    .line 302
    const/4 v1, 0x0

    .line 303
    invoke-direct {v9, p0, v1}, Lcom/apple/android/music/social/fragments/p;-><init>(Ljava/lang/Object;I)V

    .line 304
    .line 305
    .line 306
    invoke-interface {v13, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    :cond_f
    check-cast v9, Loi/q;

    .line 310
    .line 311
    invoke-interface {v13}, Lz0/n;->J()V

    .line 312
    .line 313
    .line 314
    const v1, -0x794960f7

    .line 315
    .line 316
    .line 317
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 318
    .line 319
    .line 320
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v10

    .line 328
    if-nez v1, :cond_10

    .line 329
    .line 330
    if-ne v10, v7, :cond_11

    .line 331
    .line 332
    :cond_10
    new-instance v10, LF7/s;

    .line 333
    .line 334
    const/4 v1, 0x1

    .line 335
    invoke-direct {v10, p0, v1}, LF7/s;-><init>(Ljava/lang/Object;I)V

    .line 336
    .line 337
    .line 338
    invoke-interface {v13, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    :cond_11
    check-cast v10, Loi/p;

    .line 342
    .line 343
    invoke-interface {v13}, Lz0/n;->J()V

    .line 344
    .line 345
    .line 346
    const v1, -0x7949505d

    .line 347
    .line 348
    .line 349
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v11

    .line 360
    if-nez v1, :cond_12

    .line 361
    .line 362
    if-ne v11, v7, :cond_13

    .line 363
    .line 364
    :cond_12
    new-instance v11, LSa/L;

    .line 365
    .line 366
    const/4 v1, 0x7

    .line 367
    invoke-direct {v11, p0, v1}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 368
    .line 369
    .line 370
    invoke-interface {v13, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    :cond_13
    check-cast v11, Loi/l;

    .line 374
    .line 375
    invoke-interface {v13}, Lz0/n;->J()V

    .line 376
    .line 377
    .line 378
    const v1, -0x7949471d

    .line 379
    .line 380
    .line 381
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 382
    .line 383
    .line 384
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v12

    .line 392
    if-nez v1, :cond_14

    .line 393
    .line 394
    if-ne v12, v7, :cond_15

    .line 395
    .line 396
    :cond_14
    new-instance v12, LO4/C;

    .line 397
    .line 398
    invoke-direct {v12, p0, v0}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 399
    .line 400
    .line 401
    invoke-interface {v13, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    :cond_15
    check-cast v12, Loi/a;

    .line 405
    .line 406
    invoke-interface {v13}, Lz0/n;->J()V

    .line 407
    .line 408
    .line 409
    const v0, -0x79493f3b

    .line 410
    .line 411
    .line 412
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 413
    .line 414
    .line 415
    invoke-interface {v13, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v0

    .line 419
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    if-nez v0, :cond_16

    .line 424
    .line 425
    if-ne v1, v7, :cond_17

    .line 426
    .line 427
    :cond_16
    new-instance v1, LS/M0;

    .line 428
    .line 429
    const/16 v0, 0xe

    .line 430
    .line 431
    invoke-direct {v1, p0, v0}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 432
    .line 433
    .line 434
    invoke-interface {v13, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    :cond_17
    check-cast v1, Loi/l;

    .line 438
    .line 439
    invoke-interface {v13}, Lz0/n;->J()V

    .line 440
    .line 441
    .line 442
    const/4 v14, 0x0

    .line 443
    move-object v7, v8

    .line 444
    move-object v8, v9

    .line 445
    move-object v9, v10

    .line 446
    move-object v10, v11

    .line 447
    move-object v11, v12

    .line 448
    move-object v12, v1

    .line 449
    invoke-static/range {v2 .. v14}, Lcb/L0;->e(Lab/g;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/p;Loi/l;Loi/a;Loi/l;Lz0/n;I)V

    .line 450
    .line 451
    .line 452
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 453
    .line 454
    return-object p0
.end method
