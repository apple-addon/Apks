.class public final Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->s1(Ll8/b;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;",
            "Lcom/apple/android/music/connect/fragments/ReportConcernFragment;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;->b:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 31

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
    move-object/from16 v7, p3

    .line 16
    .line 17
    check-cast v7, Lz0/n;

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
    invoke-interface {v7, v2}, Lz0/n;->e(I)Z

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
    move v1, v3

    .line 49
    and-int/lit16 v3, v1, 0x91

    .line 50
    .line 51
    const/16 v4, 0x90

    .line 52
    .line 53
    if-ne v3, v4, :cond_3

    .line 54
    .line 55
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-interface {v7}, Lz0/n;->I()V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_a

    .line 66
    .line 67
    :cond_3
    :goto_1
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    const v3, 0x7f060095

    .line 70
    .line 71
    .line 72
    invoke-static {v7, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v3

    .line 76
    iget-object v12, v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;->a:Ljava/util/List;

    .line 77
    .line 78
    if-nez v2, :cond_4

    .line 79
    .line 80
    const v5, -0x677b116f

    .line 81
    .line 82
    .line 83
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 87
    .line 88
    invoke-interface {v7, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    check-cast v6, Lbc/f;

    .line 93
    .line 94
    iget-object v6, v6, Lbc/f;->j:La0/g;

    .line 95
    .line 96
    invoke-interface {v7, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Lbc/f;

    .line 101
    .line 102
    iget-object v5, v5, Lbc/f;->j:La0/g;

    .line 103
    .line 104
    new-instance v8, La0/f;

    .line 105
    .line 106
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 107
    .line 108
    .line 109
    new-instance v9, La0/f;

    .line 110
    .line 111
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v13, La0/g;

    .line 115
    .line 116
    iget-object v6, v6, La0/a;->a:La0/b;

    .line 117
    .line 118
    iget-object v5, v5, La0/a;->b:La0/b;

    .line 119
    .line 120
    invoke-direct {v13, v6, v5, v9, v8}, La0/a;-><init>(La0/b;La0/b;La0/b;La0/b;)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v7}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_4
    invoke-static {v12}, Lbi/o;->s(Ljava/util/List;)I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-ne v2, v5, :cond_5

    .line 132
    .line 133
    const v5, -0x6771f7d5

    .line 134
    .line 135
    .line 136
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 137
    .line 138
    .line 139
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 140
    .line 141
    invoke-interface {v7, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    check-cast v6, Lbc/f;

    .line 146
    .line 147
    iget-object v6, v6, Lbc/f;->j:La0/g;

    .line 148
    .line 149
    invoke-interface {v7, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    check-cast v5, Lbc/f;

    .line 154
    .line 155
    iget-object v5, v5, Lbc/f;->j:La0/g;

    .line 156
    .line 157
    new-instance v8, La0/f;

    .line 158
    .line 159
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 160
    .line 161
    .line 162
    new-instance v9, La0/f;

    .line 163
    .line 164
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 165
    .line 166
    .line 167
    new-instance v13, La0/g;

    .line 168
    .line 169
    iget-object v5, v5, La0/a;->c:La0/b;

    .line 170
    .line 171
    iget-object v6, v6, La0/a;->d:La0/b;

    .line 172
    .line 173
    invoke-direct {v13, v8, v9, v5, v6}, La0/a;-><init>(La0/b;La0/b;La0/b;La0/b;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v7}, Lz0/n;->J()V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    const v5, -0x67692f9b

    .line 181
    .line 182
    .line 183
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v7}, Lz0/n;->J()V

    .line 187
    .line 188
    .line 189
    sget-object v13, LV0/a0;->a:LV0/a0$a;

    .line 190
    .line 191
    :goto_2
    invoke-static {v11, v3, v4, v13}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    sget-object v13, LRb/n;->c:Lz0/E1;

    .line 196
    .line 197
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    check-cast v4, Lbc/l;

    .line 202
    .line 203
    iget v4, v4, Lbc/l;->g:F

    .line 204
    .line 205
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    check-cast v5, Lbc/l;

    .line 210
    .line 211
    iget v5, v5, Lbc/l;->g:F

    .line 212
    .line 213
    const v6, 0x4ec4d1f

    .line 214
    .line 215
    .line 216
    invoke-interface {v7, v6}, Lz0/n;->P(I)V

    .line 217
    .line 218
    .line 219
    const v6, 0x7f0701f0

    .line 220
    .line 221
    .line 222
    const/4 v14, 0x0

    .line 223
    if-nez v2, :cond_6

    .line 224
    .line 225
    invoke-static {v7, v6}, LE1/M;->f(Lz0/n;I)F

    .line 226
    .line 227
    .line 228
    move-result v8

    .line 229
    goto :goto_3

    .line 230
    :cond_6
    int-to-float v8, v14

    .line 231
    :goto_3
    invoke-interface {v7}, Lz0/n;->J()V

    .line 232
    .line 233
    .line 234
    const v9, 0x4ec700f

    .line 235
    .line 236
    .line 237
    invoke-interface {v7, v9}, Lz0/n;->P(I)V

    .line 238
    .line 239
    .line 240
    invoke-static {v12}, Lbi/o;->s(Ljava/util/List;)I

    .line 241
    .line 242
    .line 243
    move-result v9

    .line 244
    if-ne v2, v9, :cond_7

    .line 245
    .line 246
    invoke-static {v7, v6}, LE1/M;->f(Lz0/n;I)F

    .line 247
    .line 248
    .line 249
    move-result v9

    .line 250
    goto :goto_4

    .line 251
    :cond_7
    int-to-float v9, v14

    .line 252
    :goto_4
    invoke-interface {v7}, Lz0/n;->J()V

    .line 253
    .line 254
    .line 255
    invoke-static {v3, v4, v8, v5, v9}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    sget-object v4, LS/e;->c:LS/e$l;

    .line 260
    .line 261
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 262
    .line 263
    invoke-static {v4, v5, v7, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    invoke-interface {v7}, Lz0/n;->m()J

    .line 268
    .line 269
    .line 270
    move-result-wide v8

    .line 271
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 272
    .line 273
    .line 274
    move-result v5

    .line 275
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 284
    .line 285
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 289
    .line 290
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    const/16 v16, 0x0

    .line 295
    .line 296
    if-eqz v9, :cond_10

    .line 297
    .line 298
    invoke-interface {v7}, Lz0/n;->G()V

    .line 299
    .line 300
    .line 301
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 302
    .line 303
    .line 304
    move-result v9

    .line 305
    if-eqz v9, :cond_8

    .line 306
    .line 307
    invoke-interface {v7, v15}, Lz0/n;->H(Loi/a;)V

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_8
    invoke-interface {v7}, Lz0/n;->r()V

    .line 312
    .line 313
    .line 314
    :goto_5
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 315
    .line 316
    invoke-static {v4, v9, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 320
    .line 321
    invoke-static {v8, v4, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 325
    .line 326
    .line 327
    move-result-object v5

    .line 328
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 329
    .line 330
    invoke-static {v7, v5, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 331
    .line 332
    .line 333
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 334
    .line 335
    invoke-static {v7, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 336
    .line 337
    .line 338
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 339
    .line 340
    invoke-static {v3, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 341
    .line 342
    .line 343
    const v3, -0x53e70db7

    .line 344
    .line 345
    .line 346
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 347
    .line 348
    .line 349
    const/high16 v3, 0x3f800000    # 1.0f

    .line 350
    .line 351
    if-lez v2, :cond_9

    .line 352
    .line 353
    move v10, v3

    .line 354
    invoke-static {v11, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-static {v7, v6}, LE1/M;->f(Lz0/n;I)F

    .line 359
    .line 360
    .line 361
    move-result v6

    .line 362
    move-object/from16 v18, v4

    .line 363
    .line 364
    move-object/from16 v17, v5

    .line 365
    .line 366
    move v4, v6

    .line 367
    const-wide/16 v5, 0x0

    .line 368
    .line 369
    move-object/from16 v19, v8

    .line 370
    .line 371
    const/4 v8, 0x6

    .line 372
    move-object/from16 v20, v9

    .line 373
    .line 374
    const/4 v9, 0x4

    .line 375
    move-object/from16 p3, v13

    .line 376
    .line 377
    move-object/from16 p4, v14

    .line 378
    .line 379
    move-object/from16 v14, v17

    .line 380
    .line 381
    move-object/from16 v13, v19

    .line 382
    .line 383
    move-object/from16 v10, v20

    .line 384
    .line 385
    move/from16 v17, v1

    .line 386
    .line 387
    move-object/from16 v1, v18

    .line 388
    .line 389
    invoke-static/range {v3 .. v9}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 390
    .line 391
    .line 392
    goto :goto_6

    .line 393
    :cond_9
    move/from16 v17, v1

    .line 394
    .line 395
    move-object v1, v4

    .line 396
    move-object v10, v9

    .line 397
    move-object/from16 p3, v13

    .line 398
    .line 399
    move-object/from16 p4, v14

    .line 400
    .line 401
    move-object v14, v5

    .line 402
    move-object v13, v8

    .line 403
    :goto_6
    invoke-interface {v7}, Lz0/n;->J()V

    .line 404
    .line 405
    .line 406
    const v3, 0x7f070571

    .line 407
    .line 408
    .line 409
    invoke-static {v7, v3}, LE1/M;->f(Lz0/n;I)F

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    const/4 v4, 0x2

    .line 414
    const/4 v5, 0x0

    .line 415
    invoke-static {v11, v3, v5, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 416
    .line 417
    .line 418
    move-result-object v18

    .line 419
    const v3, -0x53e6ba74

    .line 420
    .line 421
    .line 422
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 423
    .line 424
    .line 425
    iget-object v0, v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;->b:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 426
    .line 427
    invoke-interface {v7, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v3

    .line 431
    invoke-interface {v7, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v4

    .line 435
    or-int/2addr v3, v4

    .line 436
    and-int/lit8 v4, v17, 0x70

    .line 437
    .line 438
    const/4 v5, 0x1

    .line 439
    const/16 v6, 0x20

    .line 440
    .line 441
    if-ne v4, v6, :cond_a

    .line 442
    .line 443
    move v4, v5

    .line 444
    goto :goto_7

    .line 445
    :cond_a
    const/4 v4, 0x0

    .line 446
    :goto_7
    or-int/2addr v3, v4

    .line 447
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v4

    .line 451
    if-nez v3, :cond_b

    .line 452
    .line 453
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 454
    .line 455
    if-ne v4, v3, :cond_c

    .line 456
    .line 457
    :cond_b
    new-instance v4, LZb/d;

    .line 458
    .line 459
    invoke-direct {v4, v0, v12, v2}, LZb/d;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Ljava/util/List;I)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v7, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :cond_c
    move-object/from16 v22, v4

    .line 466
    .line 467
    check-cast v22, Loi/a;

    .line 468
    .line 469
    invoke-interface {v7}, Lz0/n;->J()V

    .line 470
    .line 471
    .line 472
    const/16 v20, 0x0

    .line 473
    .line 474
    const/16 v23, 0xf

    .line 475
    .line 476
    const/16 v19, 0x0

    .line 477
    .line 478
    const/16 v21, 0x0

    .line 479
    .line 480
    invoke-static/range {v18 .. v23}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 485
    .line 486
    sget-object v6, LS/e;->a:LS/e$k;

    .line 487
    .line 488
    const/16 v8, 0x30

    .line 489
    .line 490
    invoke-static {v6, v4, v7, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 491
    .line 492
    .line 493
    move-result-object v4

    .line 494
    invoke-interface {v7}, Lz0/n;->m()J

    .line 495
    .line 496
    .line 497
    move-result-wide v8

    .line 498
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 499
    .line 500
    .line 501
    move-result v6

    .line 502
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 503
    .line 504
    .line 505
    move-result-object v8

    .line 506
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 507
    .line 508
    .line 509
    move-result-object v3

    .line 510
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 511
    .line 512
    .line 513
    move-result-object v9

    .line 514
    if-eqz v9, :cond_f

    .line 515
    .line 516
    invoke-interface {v7}, Lz0/n;->G()V

    .line 517
    .line 518
    .line 519
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 520
    .line 521
    .line 522
    move-result v9

    .line 523
    if-eqz v9, :cond_d

    .line 524
    .line 525
    invoke-interface {v7, v15}, Lz0/n;->H(Loi/a;)V

    .line 526
    .line 527
    .line 528
    goto :goto_8

    .line 529
    :cond_d
    invoke-interface {v7}, Lz0/n;->r()V

    .line 530
    .line 531
    .line 532
    :goto_8
    invoke-static {v4, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v8, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 536
    .line 537
    .line 538
    invoke-static {v6, v7, v13, v7, v14}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 539
    .line 540
    .line 541
    move-object/from16 v1, p4

    .line 542
    .line 543
    invoke-static {v3, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 544
    .line 545
    .line 546
    move-object/from16 v1, p3

    .line 547
    .line 548
    invoke-interface {v7, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v1

    .line 552
    check-cast v1, Lbc/l;

    .line 553
    .line 554
    iget v14, v1, Lbc/l;->g:F

    .line 555
    .line 556
    move-object v1, v12

    .line 557
    const/4 v12, 0x0

    .line 558
    const/16 v16, 0xb

    .line 559
    .line 560
    const/4 v13, 0x0

    .line 561
    const/4 v15, 0x0

    .line 562
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    const/high16 v10, 0x3f800000    # 1.0f

    .line 567
    .line 568
    float-to-double v8, v10

    .line 569
    const-wide/16 v11, 0x0

    .line 570
    .line 571
    cmpl-double v4, v8, v11

    .line 572
    .line 573
    if-lez v4, :cond_e

    .line 574
    .line 575
    goto :goto_9

    .line 576
    :cond_e
    const-string v4, "invalid weight; must be greater than zero"

    .line 577
    .line 578
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 579
    .line 580
    .line 581
    :goto_9
    new-instance v4, LS/x0;

    .line 582
    .line 583
    invoke-direct {v4, v10, v5}, LS/x0;-><init>(FZ)V

    .line 584
    .line 585
    .line 586
    invoke-interface {v3, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 587
    .line 588
    .line 589
    move-result-object v4

    .line 590
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    check-cast v3, Ljava/util/Map$Entry;

    .line 595
    .line 596
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    check-cast v3, Ljava/lang/String;

    .line 601
    .line 602
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 603
    .line 604
    invoke-interface {v7, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v6

    .line 608
    check-cast v6, Lbc/g;

    .line 609
    .line 610
    iget-object v6, v6, Lbc/g;->t:Lg8/a;

    .line 611
    .line 612
    invoke-virtual {v6, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 613
    .line 614
    .line 615
    move-result-object v23

    .line 616
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 617
    .line 618
    invoke-interface {v7, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v6

    .line 622
    check-cast v6, Lbc/a;

    .line 623
    .line 624
    iget-wide v8, v6, Lbc/a;->z:J

    .line 625
    .line 626
    new-instance v15, LK1/h;

    .line 627
    .line 628
    const/4 v6, 0x5

    .line 629
    invoke-direct {v15, v6}, LK1/h;-><init>(I)V

    .line 630
    .line 631
    .line 632
    const/16 v26, 0x0

    .line 633
    .line 634
    const v27, 0x1fbf8

    .line 635
    .line 636
    .line 637
    move-wide/from16 v29, v8

    .line 638
    .line 639
    move v9, v5

    .line 640
    move-wide/from16 v5, v29

    .line 641
    .line 642
    move-object/from16 v24, v7

    .line 643
    .line 644
    const-wide/16 v7, 0x0

    .line 645
    .line 646
    move v10, v9

    .line 647
    const/4 v9, 0x0

    .line 648
    move v11, v10

    .line 649
    const/4 v10, 0x0

    .line 650
    move v12, v11

    .line 651
    const/4 v11, 0x0

    .line 652
    move v14, v12

    .line 653
    const-wide/16 v12, 0x0

    .line 654
    .line 655
    move/from16 v16, v14

    .line 656
    .line 657
    const/4 v14, 0x0

    .line 658
    move/from16 v18, v16

    .line 659
    .line 660
    const-wide/16 v16, 0x0

    .line 661
    .line 662
    move/from16 v19, v18

    .line 663
    .line 664
    const/16 v18, 0x0

    .line 665
    .line 666
    move/from16 v20, v19

    .line 667
    .line 668
    const/16 v19, 0x0

    .line 669
    .line 670
    move/from16 v21, v20

    .line 671
    .line 672
    const/16 v20, 0x0

    .line 673
    .line 674
    move/from16 v22, v21

    .line 675
    .line 676
    const/16 v21, 0x0

    .line 677
    .line 678
    move/from16 v25, v22

    .line 679
    .line 680
    const/16 v22, 0x0

    .line 681
    .line 682
    move/from16 v28, v25

    .line 683
    .line 684
    const/16 v25, 0x0

    .line 685
    .line 686
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 687
    .line 688
    .line 689
    move-object/from16 v7, v24

    .line 690
    .line 691
    sget-object v3, Lw0/W1;->c:Lz0/E1;

    .line 692
    .line 693
    new-instance v4, LO1/f;

    .line 694
    .line 695
    const/high16 v5, 0x7fc00000    # Float.NaN

    .line 696
    .line 697
    invoke-direct {v4, v5}, LO1/f;-><init>(F)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v3, v4}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 701
    .line 702
    .line 703
    move-result-object v3

    .line 704
    new-instance v4, Lcom/apple/android/music/connect/fragments/c;

    .line 705
    .line 706
    invoke-direct {v4, v0, v1, v2}, Lcom/apple/android/music/connect/fragments/c;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Ljava/util/List;I)V

    .line 707
    .line 708
    .line 709
    const v0, 0x3b9ab9af

    .line 710
    .line 711
    .line 712
    const/4 v9, 0x1

    .line 713
    invoke-static {v0, v9, v4, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    const/16 v1, 0x38

    .line 718
    .line 719
    invoke-static {v3, v0, v7, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 720
    .line 721
    .line 722
    invoke-interface {v7}, Lz0/n;->u()V

    .line 723
    .line 724
    .line 725
    invoke-interface {v7}, Lz0/n;->u()V

    .line 726
    .line 727
    .line 728
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 729
    .line 730
    return-object v0

    .line 731
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 732
    .line 733
    .line 734
    throw v16

    .line 735
    :cond_10
    invoke-static {}, LNj/K;->g()V

    .line 736
    .line 737
    .line 738
    throw v16
.end method
