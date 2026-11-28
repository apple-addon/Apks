.class public final Lcom/apple/android/music/player2/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lcom/apple/android/music/player2/m;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/player2/m;


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/p;Lcom/apple/android/music/player2/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/player2/m;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/android/music/player2/m;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/y;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/y;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/y;->c:Lcom/apple/android/music/player2/m;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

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
    move-object/from16 v9, p3

    .line 16
    .line 17
    check-cast v9, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v1, v3, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v9, v2}, Lz0/n;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_0
    or-int/2addr v3, v1

    .line 48
    :cond_1
    and-int/lit16 v1, v3, 0x91

    .line 49
    .line 50
    const/16 v3, 0x90

    .line 51
    .line 52
    if-ne v1, v3, :cond_3

    .line 53
    .line 54
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v9}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_c

    .line 65
    .line 66
    :cond_3
    :goto_1
    invoke-static {v9}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eqz v1, :cond_11

    .line 71
    .line 72
    instance-of v3, v1, Landroidx/lifecycle/q;

    .line 73
    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    move-object v3, v1

    .line 77
    check-cast v3, Landroidx/lifecycle/q;

    .line 78
    .line 79
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    sget-object v3, Ls3/a$a;->b:Ls3/a$a;

    .line 85
    .line 86
    :goto_2
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 87
    .line 88
    const-class v5, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 89
    .line 90
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-static {v4, v1, v3, v9}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 99
    .line 100
    iget-object v3, v0, Lcom/apple/android/music/player2/y;->a:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 107
    .line 108
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 109
    .line 110
    const/high16 v11, 0x3f800000    # 1.0f

    .line 111
    .line 112
    invoke-static {v3, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    sget v5, Lcom/apple/android/music/ui/modal/H;->b:F

    .line 117
    .line 118
    invoke-static {v4, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    const v4, 0x5f3b2222

    .line 123
    .line 124
    .line 125
    invoke-interface {v9, v4}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    iget-object v4, v0, Lcom/apple/android/music/player2/y;->b:Loi/p;

    .line 129
    .line 130
    invoke-interface {v9, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    iget-object v0, v0, Lcom/apple/android/music/player2/y;->c:Lcom/apple/android/music/player2/m;

    .line 135
    .line 136
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    or-int/2addr v5, v6

    .line 141
    invoke-interface {v9, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    or-int/2addr v5, v6

    .line 146
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    if-nez v5, :cond_5

    .line 151
    .line 152
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 153
    .line 154
    if-ne v6, v5, :cond_6

    .line 155
    .line 156
    :cond_5
    new-instance v6, Lcom/apple/android/music/player2/x;

    .line 157
    .line 158
    const/4 v5, 0x0

    .line 159
    invoke-direct {v6, v4, v0, v2, v5}, Lcom/apple/android/music/player2/x;-><init>(Lai/f;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v9, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_6
    move-object/from16 v16, v6

    .line 166
    .line 167
    check-cast v16, Loi/a;

    .line 168
    .line 169
    invoke-interface {v9}, Lz0/n;->J()V

    .line 170
    .line 171
    .line 172
    const/4 v14, 0x0

    .line 173
    const/16 v17, 0xf

    .line 174
    .line 175
    const/4 v13, 0x0

    .line 176
    const/4 v15, 0x0

    .line 177
    invoke-static/range {v12 .. v17}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    sget-object v4, LS/e;->a:LS/e$k;

    .line 182
    .line 183
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 184
    .line 185
    const/16 v6, 0x36

    .line 186
    .line 187
    invoke-static {v4, v5, v9, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-interface {v9}, Lz0/n;->m()J

    .line 192
    .line 193
    .line 194
    move-result-wide v7

    .line 195
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 208
    .line 209
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 213
    .line 214
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    if-eqz v10, :cond_10

    .line 219
    .line 220
    invoke-interface {v9}, Lz0/n;->G()V

    .line 221
    .line 222
    .line 223
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    if-eqz v10, :cond_7

    .line 228
    .line 229
    invoke-interface {v9, v8}, Lz0/n;->H(Loi/a;)V

    .line 230
    .line 231
    .line 232
    goto :goto_3

    .line 233
    :cond_7
    invoke-interface {v9}, Lz0/n;->r()V

    .line 234
    .line 235
    .line 236
    :goto_3
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 237
    .line 238
    invoke-static {v4, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 239
    .line 240
    .line 241
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 242
    .line 243
    invoke-static {v7, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 251
    .line 252
    invoke-static {v9, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 253
    .line 254
    .line 255
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 256
    .line 257
    invoke-static {v9, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 258
    .line 259
    .line 260
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 261
    .line 262
    invoke-static {v0, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 263
    .line 264
    .line 265
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 266
    .line 267
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    check-cast v0, LO1/c;

    .line 272
    .line 273
    invoke-interface {v0}, LO1/c;->y1()F

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getDisplayName()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    const v5, 0x2b664146    # 8.1803E-13f

    .line 282
    .line 283
    .line 284
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 285
    .line 286
    .line 287
    if-nez v4, :cond_8

    .line 288
    .line 289
    const v4, 0x7f140bdb

    .line 290
    .line 291
    .line 292
    invoke-static {v9, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    :cond_8
    invoke-interface {v9}, Lz0/n;->J()V

    .line 297
    .line 298
    .line 299
    sget v5, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 300
    .line 301
    mul-float/2addr v5, v0

    .line 302
    invoke-static {v3, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 307
    .line 308
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    check-cast v0, Lbc/l;

    .line 313
    .line 314
    iget v15, v0, Lbc/l;->g:F

    .line 315
    .line 316
    const/4 v13, 0x0

    .line 317
    const/16 v17, 0xb

    .line 318
    .line 319
    const/4 v14, 0x0

    .line 320
    const/16 v16, 0x0

    .line 321
    .line 322
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    const v0, 0x7f0804c9

    .line 327
    .line 328
    .line 329
    invoke-static {v0, v9, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    const v0, 0x2b667b2f

    .line 334
    .line 335
    .line 336
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-virtual {v2, v0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-eqz v0, :cond_9

    .line 348
    .line 349
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 350
    .line 351
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    check-cast v0, Lbc/a;

    .line 356
    .line 357
    iget-wide v0, v0, Lbc/a;->z:J

    .line 358
    .line 359
    :goto_4
    move-wide v6, v0

    .line 360
    goto :goto_5

    .line 361
    :cond_9
    sget-wide v0, LV0/y;->h:J

    .line 362
    .line 363
    goto :goto_4

    .line 364
    :goto_5
    invoke-interface {v9}, Lz0/n;->J()V

    .line 365
    .line 366
    .line 367
    move-object v8, v9

    .line 368
    const/4 v9, 0x0

    .line 369
    const/4 v10, 0x0

    .line 370
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 371
    .line 372
    .line 373
    move-object v3, v4

    .line 374
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    const/4 v1, 0x3

    .line 379
    const/4 v4, 0x0

    .line 380
    if-ne v0, v1, :cond_a

    .line 381
    .line 382
    const/4 v0, 0x1

    .line 383
    goto :goto_6

    .line 384
    :cond_a
    move v0, v4

    .line 385
    :goto_6
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->r(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    float-to-double v5, v11

    .line 390
    const-wide/16 v9, 0x0

    .line 391
    .line 392
    cmpl-double v2, v5, v9

    .line 393
    .line 394
    if-lez v2, :cond_b

    .line 395
    .line 396
    goto :goto_7

    .line 397
    :cond_b
    const-string v2, "invalid weight; must be greater than zero"

    .line 398
    .line 399
    invoke-static {v2}, LT/a;->a(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    :goto_7
    new-instance v12, LS/x0;

    .line 403
    .line 404
    invoke-direct {v12, v11, v4}, LS/x0;-><init>(FZ)V

    .line 405
    .line 406
    .line 407
    if-nez v0, :cond_d

    .line 408
    .line 409
    if-eqz v1, :cond_c

    .line 410
    .line 411
    goto :goto_9

    .line 412
    :cond_c
    int-to-float v2, v4

    .line 413
    :goto_8
    move v15, v2

    .line 414
    goto :goto_a

    .line 415
    :cond_d
    :goto_9
    sget v2, Lcom/apple/android/music/player2/s;->a:F

    .line 416
    .line 417
    goto :goto_8

    .line 418
    :goto_a
    const/4 v13, 0x0

    .line 419
    const/16 v17, 0xb

    .line 420
    .line 421
    const/4 v14, 0x0

    .line 422
    const/16 v16, 0x0

    .line 423
    .line 424
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 425
    .line 426
    .line 427
    move-result-object v4

    .line 428
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 429
    .line 430
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    check-cast v2, Lbc/g;

    .line 435
    .line 436
    iget-object v2, v2, Lbc/g;->l:Lg8/a;

    .line 437
    .line 438
    invoke-virtual {v2, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 439
    .line 440
    .line 441
    move-result-object v23

    .line 442
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 443
    .line 444
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    check-cast v2, Lbc/a;

    .line 449
    .line 450
    iget-wide v5, v2, Lbc/a;->z:J

    .line 451
    .line 452
    const/16 v26, 0x0

    .line 453
    .line 454
    const v27, 0x1fff8

    .line 455
    .line 456
    .line 457
    move-object v9, v8

    .line 458
    const-wide/16 v7, 0x0

    .line 459
    .line 460
    move-object/from16 v24, v9

    .line 461
    .line 462
    const/4 v9, 0x0

    .line 463
    const/4 v10, 0x0

    .line 464
    const/4 v11, 0x0

    .line 465
    const-wide/16 v12, 0x0

    .line 466
    .line 467
    const/4 v14, 0x0

    .line 468
    const/4 v15, 0x0

    .line 469
    const-wide/16 v16, 0x0

    .line 470
    .line 471
    const/16 v18, 0x0

    .line 472
    .line 473
    const/16 v19, 0x0

    .line 474
    .line 475
    const/16 v20, 0x0

    .line 476
    .line 477
    const/16 v21, 0x0

    .line 478
    .line 479
    const/16 v22, 0x0

    .line 480
    .line 481
    const/16 v25, 0x0

    .line 482
    .line 483
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 484
    .line 485
    .line 486
    move-object/from16 v8, v24

    .line 487
    .line 488
    if-eqz v0, :cond_e

    .line 489
    .line 490
    const v0, 0x41798593

    .line 491
    .line 492
    .line 493
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 494
    .line 495
    .line 496
    const/4 v6, 0x0

    .line 497
    const/4 v10, 0x0

    .line 498
    const/4 v3, 0x0

    .line 499
    const-wide/16 v4, 0x0

    .line 500
    .line 501
    const/4 v7, 0x0

    .line 502
    move-object v9, v8

    .line 503
    const/4 v8, 0x0

    .line 504
    invoke-static/range {v3 .. v10}, LSb/l4;->a(Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V

    .line 505
    .line 506
    .line 507
    move-object v8, v9

    .line 508
    invoke-interface {v8}, Lz0/n;->J()V

    .line 509
    .line 510
    .line 511
    goto :goto_b

    .line 512
    :cond_e
    if-eqz v1, :cond_f

    .line 513
    .line 514
    const v0, 0x417a9a27

    .line 515
    .line 516
    .line 517
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 518
    .line 519
    .line 520
    const/4 v6, 0x0

    .line 521
    const/4 v10, 0x0

    .line 522
    const/4 v3, 0x0

    .line 523
    const-wide/16 v4, 0x0

    .line 524
    .line 525
    const/4 v7, 0x0

    .line 526
    move-object v9, v8

    .line 527
    const/4 v8, 0x0

    .line 528
    invoke-static/range {v3 .. v10}, LSb/l4;->c(Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V

    .line 529
    .line 530
    .line 531
    move-object v8, v9

    .line 532
    invoke-interface {v8}, Lz0/n;->J()V

    .line 533
    .line 534
    .line 535
    goto :goto_b

    .line 536
    :cond_f
    const v0, 0x417b91e9

    .line 537
    .line 538
    .line 539
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 540
    .line 541
    .line 542
    invoke-interface {v8}, Lz0/n;->J()V

    .line 543
    .line 544
    .line 545
    :goto_b
    invoke-interface {v8}, Lz0/n;->u()V

    .line 546
    .line 547
    .line 548
    :goto_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 549
    .line 550
    return-object v0

    .line 551
    :cond_10
    invoke-static {}, LNj/K;->g()V

    .line 552
    .line 553
    .line 554
    const/4 v0, 0x0

    .line 555
    throw v0

    .line 556
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 557
    .line 558
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 559
    .line 560
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    throw v0
.end method
