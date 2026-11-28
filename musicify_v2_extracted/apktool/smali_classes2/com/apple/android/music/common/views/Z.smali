.class public final Lcom/apple/android/music/common/views/Z;
.super Lp1/a;
.source "MusicApp"


# instance fields
.field public final k:Lcom/apple/android/music/common/EmojiModel;

.field public final l:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/EmojiModel;Loi/l;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1}, Lp1/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/views/Z;->l:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lz0/n;I)V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    const v1, -0x54da93b

    .line 6
    .line 7
    .line 8
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lp1/i1$c;->a:Lp1/i1$c;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 14
    .line 15
    .line 16
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 17
    .line 18
    const/high16 v8, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {v7, v8}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    invoke-static {v2, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v4}, Lz0/n;->m()J

    .line 32
    .line 33
    .line 34
    move-result-wide v5

    .line 35
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 48
    .line 49
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 53
    .line 54
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    const/4 v11, 0x0

    .line 59
    if-eqz v10, :cond_e

    .line 60
    .line 61
    invoke-interface {v4}, Lz0/n;->G()V

    .line 62
    .line 63
    .line 64
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_0

    .line 69
    .line 70
    invoke-interface {v4, v6}, Lz0/n;->H(Loi/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-interface {v4}, Lz0/n;->r()V

    .line 75
    .line 76
    .line 77
    :goto_0
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 78
    .line 79
    invoke-static {v2, v6, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 80
    .line 81
    .line 82
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 83
    .line 84
    invoke-static {v5, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 92
    .line 93
    invoke-static {v4, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 94
    .line 95
    .line 96
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 97
    .line 98
    invoke-static {v4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 99
    .line 100
    .line 101
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 102
    .line 103
    invoke-static {v1, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    const v1, -0x5bb58d6c

    .line 107
    .line 108
    .line 109
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 110
    .line 111
    .line 112
    iget-object v10, v0, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 113
    .line 114
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getNumberOfEmojis()I

    .line 115
    .line 116
    .line 117
    move-result v12

    .line 118
    move v13, v9

    .line 119
    :goto_1
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 120
    .line 121
    if-ge v13, v12, :cond_b

    .line 122
    .line 123
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getEmojiMap()Ljava/util/Map;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-nez v1, :cond_1

    .line 136
    .line 137
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getEmojiList()Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    check-cast v1, Ljava/util/Collection;

    .line 142
    .line 143
    sget-object v2, Lsi/c;->a:Lsi/c$a;

    .line 144
    .line 145
    invoke-static {v1, v2}, Lbi/v;->w0(Ljava/util/Collection;Lsi/c$a;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    check-cast v1, Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getEmojiMap()Ljava/util/Map;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-interface {v3, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    :goto_2
    move-object v15, v1

    .line 163
    goto :goto_3

    .line 164
    :cond_1
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getEmojiMap()Ljava/util/Map;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, Ljava/lang/String;

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :goto_3
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMRandomXList()Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Lui/f;

    .line 188
    .line 189
    sget-object v2, Lsi/c;->a:Lsi/c$a;

    .line 190
    .line 191
    const-string v3, "<this>"

    .line 192
    .line 193
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    const-string v3, "random"

    .line 197
    .line 198
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :try_start_0
    invoke-static {v2, v1}, Lcom/apple/android/music/library3/librarypin/o;->l(Lsi/c$a;Lui/f;)I

    .line 202
    .line 203
    .line 204
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 205
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMBoxSize()I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    int-to-float v2, v2

    .line 210
    invoke-static {v7, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMBoxSize()I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    int-to-float v3, v3

    .line 219
    invoke-static {v2, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getAction()Lz0/t0;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    check-cast v3, Ljava/lang/Boolean;

    .line 232
    .line 233
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    int-to-float v1, v1

    .line 238
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMDurationMillis()I

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMDelayMillis()Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    check-cast v5, Ljava/lang/Number;

    .line 251
    .line 252
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    const/4 v6, 0x4

    .line 257
    invoke-static {v3, v5, v11, v6}, LI/m;->f(IILI/B;I)LI/R0;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    const/16 v6, 0xc

    .line 262
    .line 263
    move-object v5, v2

    .line 264
    move-object v2, v3

    .line 265
    const/4 v3, 0x0

    .line 266
    move-object/from16 v16, v5

    .line 267
    .line 268
    const/4 v5, 0x0

    .line 269
    move-object/from16 v8, v16

    .line 270
    .line 271
    invoke-static/range {v1 .. v6}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    check-cast v1, LO1/f;

    .line 280
    .line 281
    iget v1, v1, LO1/f;->a:F

    .line 282
    .line 283
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getAction()Lz0/t0;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    check-cast v2, Ljava/lang/Boolean;

    .line 292
    .line 293
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 294
    .line 295
    .line 296
    move-result v2

    .line 297
    if-eqz v2, :cond_2

    .line 298
    .line 299
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getPosYDp()I

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getAnimationVerticalDistance()I

    .line 304
    .line 305
    .line 306
    move-result v3

    .line 307
    sub-int/2addr v2, v3

    .line 308
    :goto_4
    int-to-float v2, v2

    .line 309
    goto :goto_5

    .line 310
    :cond_2
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getPosYDp()I

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    goto :goto_4

    .line 315
    :goto_5
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMDurationMillis()I

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMDelayMillis()Ljava/util/List;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    check-cast v4, Ljava/lang/Number;

    .line 328
    .line 329
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    sget-object v5, LI/D;->c:LI/w;

    .line 334
    .line 335
    move v6, v1

    .line 336
    move v1, v2

    .line 337
    new-instance v2, LI/R0;

    .line 338
    .line 339
    invoke-direct {v2, v3, v4, v5}, LI/R0;-><init>(IILI/B;)V

    .line 340
    .line 341
    .line 342
    move v3, v6

    .line 343
    const/16 v6, 0xc

    .line 344
    .line 345
    move v4, v3

    .line 346
    const/4 v3, 0x0

    .line 347
    const/4 v5, 0x0

    .line 348
    move v11, v4

    .line 349
    move-object/from16 v4, p1

    .line 350
    .line 351
    invoke-static/range {v1 .. v6}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    check-cast v1, LO1/f;

    .line 360
    .line 361
    iget v1, v1, LO1/f;->a:F

    .line 362
    .line 363
    invoke-static {v8, v11, v1}, LS/D0;->b(LO0/i;FF)LO0/i;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    sget-object v2, LO0/c$a;->h:LO0/e;

    .line 368
    .line 369
    invoke-static {v2, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    invoke-interface {v4}, Lz0/n;->m()J

    .line 374
    .line 375
    .line 376
    move-result-wide v5

    .line 377
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 382
    .line 383
    .line 384
    move-result-object v5

    .line 385
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 390
    .line 391
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 395
    .line 396
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 397
    .line 398
    .line 399
    move-result-object v8

    .line 400
    if-eqz v8, :cond_a

    .line 401
    .line 402
    invoke-interface {v4}, Lz0/n;->G()V

    .line 403
    .line 404
    .line 405
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 406
    .line 407
    .line 408
    move-result v8

    .line 409
    if-eqz v8, :cond_3

    .line 410
    .line 411
    invoke-interface {v4, v6}, Lz0/n;->H(Loi/a;)V

    .line 412
    .line 413
    .line 414
    goto :goto_6

    .line 415
    :cond_3
    invoke-interface {v4}, Lz0/n;->r()V

    .line 416
    .line 417
    .line 418
    :goto_6
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 419
    .line 420
    invoke-static {v2, v6, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 421
    .line 422
    .line 423
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 424
    .line 425
    invoke-static {v5, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 426
    .line 427
    .line 428
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 433
    .line 434
    invoke-static {v4, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 435
    .line 436
    .line 437
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 438
    .line 439
    invoke-static {v4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 440
    .line 441
    .line 442
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 443
    .line 444
    invoke-static {v1, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMSize()I

    .line 448
    .line 449
    .line 450
    move-result v1

    .line 451
    int-to-float v1, v1

    .line 452
    invoke-static {v7, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getMTextHeight()I

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    int-to-float v2, v2

    .line 461
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 462
    .line 463
    .line 464
    move-result-object v8

    .line 465
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getAction()Lz0/t0;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    check-cast v1, Ljava/lang/Boolean;

    .line 474
    .line 475
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 476
    .line 477
    .line 478
    move-result v1

    .line 479
    const/4 v11, 0x0

    .line 480
    if-eqz v1, :cond_4

    .line 481
    .line 482
    move v1, v11

    .line 483
    goto :goto_7

    .line 484
    :cond_4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 485
    .line 486
    :goto_7
    const v2, -0x949175

    .line 487
    .line 488
    .line 489
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 490
    .line 491
    .line 492
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    invoke-interface {v4, v13}, Lz0/n;->e(I)Z

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    or-int/2addr v2, v3

    .line 501
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    if-nez v2, :cond_5

    .line 506
    .line 507
    if-ne v3, v14, :cond_6

    .line 508
    .line 509
    :cond_5
    new-instance v3, LTa/W;

    .line 510
    .line 511
    const/4 v2, 0x1

    .line 512
    invoke-direct {v3, v13, v2, v0}, LTa/W;-><init>(IILjava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 516
    .line 517
    .line 518
    :cond_6
    check-cast v3, Loi/l;

    .line 519
    .line 520
    invoke-interface {v4}, Lz0/n;->J()V

    .line 521
    .line 522
    .line 523
    invoke-static {v3}, LI/m;->b(Loi/l;)LI/X;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    const/16 v6, 0x1c

    .line 528
    .line 529
    const/4 v3, 0x0

    .line 530
    const/4 v5, 0x0

    .line 531
    invoke-static/range {v1 .. v6}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 532
    .line 533
    .line 534
    move-result-object v1

    .line 535
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    check-cast v1, Ljava/lang/Number;

    .line 540
    .line 541
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    invoke-static {v8, v1}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getAction()Lz0/t0;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v1

    .line 557
    check-cast v1, Ljava/lang/Boolean;

    .line 558
    .line 559
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 560
    .line 561
    .line 562
    move-result v1

    .line 563
    if-eqz v1, :cond_7

    .line 564
    .line 565
    const/high16 v1, 0x3f800000    # 1.0f

    .line 566
    .line 567
    goto :goto_8

    .line 568
    :cond_7
    move v1, v11

    .line 569
    :goto_8
    const v2, -0x943519

    .line 570
    .line 571
    .line 572
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 573
    .line 574
    .line 575
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v2

    .line 579
    invoke-interface {v4, v13}, Lz0/n;->e(I)Z

    .line 580
    .line 581
    .line 582
    move-result v3

    .line 583
    or-int/2addr v2, v3

    .line 584
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v3

    .line 588
    if-nez v2, :cond_8

    .line 589
    .line 590
    if-ne v3, v14, :cond_9

    .line 591
    .line 592
    :cond_8
    new-instance v3, LU5/P;

    .line 593
    .line 594
    const/4 v2, 0x2

    .line 595
    invoke-direct {v3, v13, v2, v0}, LU5/P;-><init>(IILjava/lang/Object;)V

    .line 596
    .line 597
    .line 598
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 599
    .line 600
    .line 601
    :cond_9
    check-cast v3, Loi/l;

    .line 602
    .line 603
    invoke-interface {v4}, Lz0/n;->J()V

    .line 604
    .line 605
    .line 606
    invoke-static {v3}, LI/m;->b(Loi/l;)LI/X;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    const/16 v6, 0x1c

    .line 611
    .line 612
    const/4 v3, 0x0

    .line 613
    const/4 v5, 0x0

    .line 614
    invoke-static/range {v1 .. v6}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v1

    .line 622
    check-cast v1, Ljava/lang/Number;

    .line 623
    .line 624
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 625
    .line 626
    .line 627
    move-result v1

    .line 628
    invoke-static {v8, v1, v1}, LF3/m;->I(LO0/i;FF)LO0/i;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    invoke-static {v15}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 633
    .line 634
    .line 635
    const-string v1, "\n"

    .line 636
    .line 637
    invoke-virtual {v1, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    invoke-virtual {v10}, Lcom/apple/android/music/common/EmojiModel;->getTextSize()I

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    invoke-static {v3}, LO1/q;->k(I)J

    .line 646
    .line 647
    .line 648
    move-result-wide v5

    .line 649
    move v3, v13

    .line 650
    new-instance v13, LK1/h;

    .line 651
    .line 652
    const/4 v4, 0x3

    .line 653
    invoke-direct {v13, v4}, LK1/h;-><init>(I)V

    .line 654
    .line 655
    .line 656
    const/16 v21, 0x0

    .line 657
    .line 658
    const/16 v23, 0x0

    .line 659
    .line 660
    move v8, v3

    .line 661
    const-wide/16 v3, 0x0

    .line 662
    .line 663
    move-object v11, v7

    .line 664
    const/4 v7, 0x0

    .line 665
    move v14, v8

    .line 666
    const/4 v8, 0x0

    .line 667
    move v15, v9

    .line 668
    const/4 v9, 0x0

    .line 669
    move-object/from16 v18, v10

    .line 670
    .line 671
    move-object/from16 v17, v11

    .line 672
    .line 673
    const-wide/16 v10, 0x0

    .line 674
    .line 675
    move/from16 v19, v12

    .line 676
    .line 677
    const/4 v12, 0x0

    .line 678
    move/from16 v22, v14

    .line 679
    .line 680
    move/from16 v20, v15

    .line 681
    .line 682
    const-wide/16 v14, 0x0

    .line 683
    .line 684
    const/16 v24, 0x0

    .line 685
    .line 686
    const/16 v16, 0x0

    .line 687
    .line 688
    move-object/from16 v25, v17

    .line 689
    .line 690
    const/16 v17, 0x0

    .line 691
    .line 692
    move-object/from16 v26, v18

    .line 693
    .line 694
    const/16 v18, 0x0

    .line 695
    .line 696
    move/from16 v27, v19

    .line 697
    .line 698
    const/16 v19, 0x0

    .line 699
    .line 700
    move/from16 v28, v20

    .line 701
    .line 702
    const/16 v20, 0x0

    .line 703
    .line 704
    move-object/from16 v29, v24

    .line 705
    .line 706
    const/16 v24, 0x0

    .line 707
    .line 708
    move-object/from16 v30, v25

    .line 709
    .line 710
    const v25, 0x3fbec

    .line 711
    .line 712
    .line 713
    move/from16 v31, v22

    .line 714
    .line 715
    move-object/from16 v0, v29

    .line 716
    .line 717
    move-object/from16 v22, p1

    .line 718
    .line 719
    move/from16 v29, v27

    .line 720
    .line 721
    move-object/from16 v27, v26

    .line 722
    .line 723
    const/high16 v26, 0x3f800000    # 1.0f

    .line 724
    .line 725
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 726
    .line 727
    .line 728
    move-object/from16 v4, v22

    .line 729
    .line 730
    invoke-interface {v4}, Lz0/n;->u()V

    .line 731
    .line 732
    .line 733
    add-int/lit8 v13, v31, 0x1

    .line 734
    .line 735
    move-object v11, v0

    .line 736
    move/from16 v8, v26

    .line 737
    .line 738
    move-object/from16 v10, v27

    .line 739
    .line 740
    move/from16 v9, v28

    .line 741
    .line 742
    move/from16 v12, v29

    .line 743
    .line 744
    move-object/from16 v7, v30

    .line 745
    .line 746
    move-object/from16 v0, p0

    .line 747
    .line 748
    goto/16 :goto_1

    .line 749
    .line 750
    :cond_a
    const/4 v0, 0x0

    .line 751
    invoke-static {}, LNj/K;->g()V

    .line 752
    .line 753
    .line 754
    throw v0

    .line 755
    :catch_0
    move-exception v0

    .line 756
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 757
    .line 758
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-direct {v1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    throw v1

    .line 766
    :cond_b
    move-object v0, v11

    .line 767
    invoke-interface {v4}, Lz0/n;->J()V

    .line 768
    .line 769
    .line 770
    invoke-interface {v4}, Lz0/n;->u()V

    .line 771
    .line 772
    .line 773
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 774
    .line 775
    const v2, 0x62c244d9

    .line 776
    .line 777
    .line 778
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 779
    .line 780
    .line 781
    move-object/from16 v2, p0

    .line 782
    .line 783
    invoke-interface {v4, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 784
    .line 785
    .line 786
    move-result v3

    .line 787
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v5

    .line 791
    if-nez v3, :cond_c

    .line 792
    .line 793
    if-ne v5, v14, :cond_d

    .line 794
    .line 795
    :cond_c
    new-instance v5, Lcom/apple/android/music/common/views/Z$a;

    .line 796
    .line 797
    invoke-direct {v5, v2, v0}, Lcom/apple/android/music/common/views/Z$a;-><init>(Lcom/apple/android/music/common/views/Z;Lkotlin/coroutines/Continuation;)V

    .line 798
    .line 799
    .line 800
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 801
    .line 802
    .line 803
    :cond_d
    check-cast v5, Loi/p;

    .line 804
    .line 805
    invoke-interface {v4}, Lz0/n;->J()V

    .line 806
    .line 807
    .line 808
    invoke-static {v1, v5, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 809
    .line 810
    .line 811
    invoke-interface {v4}, Lz0/n;->J()V

    .line 812
    .line 813
    .line 814
    return-void

    .line 815
    :cond_e
    move-object v0, v11

    .line 816
    invoke-static {}, LNj/K;->g()V

    .line 817
    .line 818
    .line 819
    throw v0
.end method

.method public final getOnAnimationFinished()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Z;->l:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViewModel()Lcom/apple/android/music/common/EmojiModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 2
    .line 3
    return-object p0
.end method
