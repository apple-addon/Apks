.class public final LO9/o;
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
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LZb/g;

.field public final synthetic d:LZb/g;

.field public final synthetic e:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/p;LZb/g;LZb/g;Loi/q;Loi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "LZb/g;",
            "LZb/g;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO9/o;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LO9/o;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, LO9/o;->c:LZb/g;

    .line 9
    .line 10
    iput-object p4, p0, LO9/o;->d:LZb/g;

    .line 11
    .line 12
    iput-object p5, p0, LO9/o;->e:Loi/q;

    .line 13
    .line 14
    iput-object p6, p0, LO9/o;->f:Loi/q;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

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
    move-result v7

    .line 15
    move-object/from16 v12, p3

    .line 16
    .line 17
    check-cast v12, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v2, p4

    .line 20
    .line 21
    check-cast v2, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const-string v3, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v1, v2, 0x30

    .line 33
    .line 34
    const/16 v3, 0x20

    .line 35
    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    invoke-interface {v12, v7}, Lz0/n;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    move v1, v3

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/16 v1, 0x10

    .line 47
    .line 48
    :goto_0
    or-int/2addr v2, v1

    .line 49
    :cond_1
    and-int/lit16 v1, v2, 0x91

    .line 50
    .line 51
    const/16 v4, 0x90

    .line 52
    .line 53
    if-ne v1, v4, :cond_3

    .line 54
    .line 55
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-interface {v12}, Lz0/n;->I()V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_20

    .line 66
    .line 67
    :cond_3
    :goto_1
    iget-object v1, v0, LO9/o;->a:Ljava/util/List;

    .line 68
    .line 69
    check-cast v1, Ljava/lang/Iterable;

    .line 70
    .line 71
    new-instance v4, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_5

    .line 85
    .line 86
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 91
    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    move-object v4, v1

    .line 103
    check-cast v4, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 104
    .line 105
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-eqz v1, :cond_6

    .line 110
    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    goto :goto_3

    .line 120
    :cond_6
    const/4 v1, 0x0

    .line 121
    :goto_3
    sget-object v6, LRb/n;->i:Lz0/E1;

    .line 122
    .line 123
    invoke-interface {v12, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    check-cast v6, LN8/q;

    .line 128
    .line 129
    invoke-interface {v6}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 130
    .line 131
    .line 132
    move-result-object v16

    .line 133
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v17

    .line 137
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 138
    .line 139
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 140
    .line 141
    .line 142
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 143
    .line 144
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 145
    .line 146
    const/4 v10, 0x1

    .line 147
    const/4 v11, 0x0

    .line 148
    if-nez v1, :cond_8

    .line 149
    .line 150
    :cond_7
    move-object v3, v8

    .line 151
    move-object v14, v9

    .line 152
    move v5, v11

    .line 153
    move-object v13, v12

    .line 154
    const/16 p1, 0x0

    .line 155
    .line 156
    goto/16 :goto_c

    .line 157
    .line 158
    :cond_8
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    const/16 v14, 0x187

    .line 163
    .line 164
    if-ne v13, v14, :cond_7

    .line 165
    .line 166
    const v1, 0x1f26b717

    .line 167
    .line 168
    .line 169
    invoke-interface {v12, v1}, Lz0/n;->P(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getLinks()[Lcom/apple/android/music/mediaapi/models/Link;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    if-eqz v1, :cond_9

    .line 177
    .line 178
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    goto :goto_4

    .line 183
    :cond_9
    const/4 v1, 0x0

    .line 184
    :goto_4
    move-object v13, v1

    .line 185
    check-cast v13, Ljava/util/Collection;

    .line 186
    .line 187
    if-eqz v13, :cond_a

    .line 188
    .line 189
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v13

    .line 193
    if-eqz v13, :cond_b

    .line 194
    .line 195
    :cond_a
    move-object v14, v9

    .line 196
    move-object v13, v12

    .line 197
    goto/16 :goto_b

    .line 198
    .line 199
    :cond_b
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    const v14, 0x2a4ba551

    .line 204
    .line 205
    .line 206
    invoke-interface {v12, v14}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    if-eqz v13, :cond_c

    .line 210
    .line 211
    sget-object v14, LRb/n;->c:Lz0/E1;

    .line 212
    .line 213
    invoke-interface {v12, v14}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v14

    .line 217
    check-cast v14, Lbc/l;

    .line 218
    .line 219
    iget v14, v14, Lbc/l;->b:F

    .line 220
    .line 221
    const/4 v15, 0x0

    .line 222
    const/16 p1, 0x0

    .line 223
    .line 224
    const/4 v5, 0x2

    .line 225
    invoke-static {v9, v14, v15, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    const/16 v14, 0x6000

    .line 230
    .line 231
    const/16 v15, 0x2c

    .line 232
    .line 233
    move/from16 v18, v10

    .line 234
    .line 235
    const/4 v10, 0x0

    .line 236
    move/from16 v19, v11

    .line 237
    .line 238
    const/4 v11, 0x0

    .line 239
    move-object/from16 v20, v9

    .line 240
    .line 241
    move-object v9, v13

    .line 242
    move-object v13, v12

    .line 243
    const/4 v12, 0x0

    .line 244
    move-object/from16 v24, v8

    .line 245
    .line 246
    move-object/from16 v18, v20

    .line 247
    .line 248
    move-object v8, v5

    .line 249
    move/from16 v5, v19

    .line 250
    .line 251
    invoke-static/range {v8 .. v15}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 252
    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_c
    move-object/from16 v24, v8

    .line 256
    .line 257
    move-object/from16 v18, v9

    .line 258
    .line 259
    move v5, v11

    .line 260
    move-object v13, v12

    .line 261
    const/16 p1, 0x0

    .line 262
    .line 263
    :goto_5
    invoke-interface {v13}, Lz0/n;->J()V

    .line 264
    .line 265
    .line 266
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 267
    .line 268
    invoke-interface {v13, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    check-cast v8, Lbc/l;

    .line 273
    .line 274
    iget v8, v8, Lbc/l;->b:F

    .line 275
    .line 276
    const/16 v20, 0x0

    .line 277
    .line 278
    const/16 v23, 0xe

    .line 279
    .line 280
    const/16 v21, 0x0

    .line 281
    .line 282
    const/16 v22, 0x0

    .line 283
    .line 284
    move/from16 v19, v8

    .line 285
    .line 286
    invoke-static/range {v18 .. v23}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v8

    .line 290
    move-object/from16 v14, v18

    .line 291
    .line 292
    sget-object v9, LS/e;->c:LS/e$l;

    .line 293
    .line 294
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 295
    .line 296
    invoke-static {v9, v10, v13, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 297
    .line 298
    .line 299
    move-result-object v9

    .line 300
    invoke-interface {v13}, Lz0/n;->m()J

    .line 301
    .line 302
    .line 303
    move-result-wide v10

    .line 304
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 305
    .line 306
    .line 307
    move-result v10

    .line 308
    invoke-interface {v13}, Lz0/n;->q()Lz0/J0;

    .line 309
    .line 310
    .line 311
    move-result-object v11

    .line 312
    invoke-static {v8, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 317
    .line 318
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 322
    .line 323
    invoke-interface {v13}, Lz0/n;->k()Lz0/c;

    .line 324
    .line 325
    .line 326
    move-result-object v15

    .line 327
    if-eqz v15, :cond_14

    .line 328
    .line 329
    invoke-interface {v13}, Lz0/n;->G()V

    .line 330
    .line 331
    .line 332
    invoke-interface {v13}, Lz0/n;->g()Z

    .line 333
    .line 334
    .line 335
    move-result v15

    .line 336
    if-eqz v15, :cond_d

    .line 337
    .line 338
    invoke-interface {v13, v12}, Lz0/n;->H(Loi/a;)V

    .line 339
    .line 340
    .line 341
    goto :goto_6

    .line 342
    :cond_d
    invoke-interface {v13}, Lz0/n;->r()V

    .line 343
    .line 344
    .line 345
    :goto_6
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 346
    .line 347
    invoke-static {v9, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 348
    .line 349
    .line 350
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 351
    .line 352
    invoke-static {v11, v9, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 353
    .line 354
    .line 355
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v9

    .line 359
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 360
    .line 361
    invoke-static {v13, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 362
    .line 363
    .line 364
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 365
    .line 366
    invoke-static {v13, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 367
    .line 368
    .line 369
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 370
    .line 371
    invoke-static {v8, v9, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 372
    .line 373
    .line 374
    const v8, -0x286b37b7

    .line 375
    .line 376
    .line 377
    invoke-interface {v13, v8}, Lz0/n;->P(I)V

    .line 378
    .line 379
    .line 380
    move-object v8, v1

    .line 381
    check-cast v8, Ljava/lang/Iterable;

    .line 382
    .line 383
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 384
    .line 385
    .line 386
    move-result-object v15

    .line 387
    move v11, v5

    .line 388
    :goto_7
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 389
    .line 390
    .line 391
    move-result v8

    .line 392
    if-eqz v8, :cond_13

    .line 393
    .line 394
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    add-int/lit8 v18, v11, 0x1

    .line 399
    .line 400
    if-ltz v11, :cond_12

    .line 401
    .line 402
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Link;

    .line 403
    .line 404
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v8

    .line 408
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v9

    .line 412
    if-lez v11, :cond_e

    .line 413
    .line 414
    const/4 v10, 0x1

    .line 415
    goto :goto_8

    .line 416
    :cond_e
    move v10, v5

    .line 417
    :goto_8
    const v8, 0x365374cd

    .line 418
    .line 419
    .line 420
    invoke-interface {v13, v8}, Lz0/n;->P(I)V

    .line 421
    .line 422
    .line 423
    and-int/lit8 v8, v2, 0x70

    .line 424
    .line 425
    if-ne v8, v3, :cond_f

    .line 426
    .line 427
    const/4 v8, 0x1

    .line 428
    goto :goto_9

    .line 429
    :cond_f
    move v8, v5

    .line 430
    :goto_9
    iget-object v12, v0, LO9/o;->e:Loi/q;

    .line 431
    .line 432
    invoke-interface {v13, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    move-result v19

    .line 436
    or-int v8, v8, v19

    .line 437
    .line 438
    invoke-interface {v13, v11}, Lz0/n;->e(I)Z

    .line 439
    .line 440
    .line 441
    move-result v19

    .line 442
    or-int v8, v8, v19

    .line 443
    .line 444
    invoke-interface {v13, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result v19

    .line 448
    or-int v8, v8, v19

    .line 449
    .line 450
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    if-nez v8, :cond_10

    .line 455
    .line 456
    move-object/from16 v8, v24

    .line 457
    .line 458
    if-ne v3, v8, :cond_11

    .line 459
    .line 460
    goto :goto_a

    .line 461
    :cond_10
    move-object/from16 v8, v24

    .line 462
    .line 463
    :goto_a
    new-instance v3, LO9/i;

    .line 464
    .line 465
    invoke-direct {v3, v12, v11, v1, v7}, LO9/i;-><init>(Loi/q;ILjava/util/List;I)V

    .line 466
    .line 467
    .line 468
    invoke-interface {v13, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    :cond_11
    move-object v11, v3

    .line 472
    check-cast v11, Loi/a;

    .line 473
    .line 474
    invoke-interface {v13}, Lz0/n;->J()V

    .line 475
    .line 476
    .line 477
    move-object/from16 v24, v8

    .line 478
    .line 479
    const/4 v8, 0x0

    .line 480
    move-object v12, v13

    .line 481
    const/4 v13, 0x0

    .line 482
    move-object/from16 v3, v24

    .line 483
    .line 484
    invoke-static/range {v8 .. v13}, LVb/G;->a(LO0/i$a;Ljava/lang/String;ZLoi/a;Lz0/n;I)V

    .line 485
    .line 486
    .line 487
    move-object v13, v12

    .line 488
    move/from16 v11, v18

    .line 489
    .line 490
    const/16 v3, 0x20

    .line 491
    .line 492
    goto :goto_7

    .line 493
    :cond_12
    invoke-static {}, Lbi/o;->z()V

    .line 494
    .line 495
    .line 496
    throw p1

    .line 497
    :cond_13
    invoke-interface {v13}, Lz0/n;->J()V

    .line 498
    .line 499
    .line 500
    invoke-interface {v13}, Lz0/n;->u()V

    .line 501
    .line 502
    .line 503
    goto :goto_b

    .line 504
    :cond_14
    invoke-static {}, LNj/K;->g()V

    .line 505
    .line 506
    .line 507
    throw p1

    .line 508
    :goto_b
    invoke-interface {v13}, Lz0/n;->J()V

    .line 509
    .line 510
    .line 511
    move-object v5, v6

    .line 512
    goto/16 :goto_1f

    .line 513
    .line 514
    :goto_c
    const v2, 0x1f406ab8

    .line 515
    .line 516
    .line 517
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 518
    .line 519
    .line 520
    const-string v2, "contents"

    .line 521
    .line 522
    if-nez v1, :cond_15

    .line 523
    .line 524
    goto :goto_d

    .line 525
    :cond_15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 526
    .line 527
    .line 528
    move-result v8

    .line 529
    const/16 v9, 0x181

    .line 530
    .line 531
    if-eq v8, v9, :cond_19

    .line 532
    .line 533
    :goto_d
    if-nez v1, :cond_16

    .line 534
    .line 535
    goto :goto_e

    .line 536
    :cond_16
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 537
    .line 538
    .line 539
    move-result v1

    .line 540
    const/16 v8, 0x13c

    .line 541
    .line 542
    if-ne v1, v8, :cond_17

    .line 543
    .line 544
    goto :goto_f

    .line 545
    :cond_17
    :goto_e
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 546
    .line 547
    .line 548
    move-result-object v1

    .line 549
    if-eqz v1, :cond_18

    .line 550
    .line 551
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 556
    .line 557
    goto :goto_10

    .line 558
    :cond_18
    move-object/from16 v1, p1

    .line 559
    .line 560
    goto :goto_10

    .line 561
    :cond_19
    :goto_f
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    if-eqz v1, :cond_18

    .line 566
    .line 567
    const-string v8, "children"

    .line 568
    .line 569
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 574
    .line 575
    :goto_10
    if-eqz v1, :cond_1a

    .line 576
    .line 577
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 578
    .line 579
    .line 580
    move-result-object v8

    .line 581
    goto :goto_11

    .line 582
    :cond_1a
    move-object/from16 v8, p1

    .line 583
    .line 584
    :goto_11
    if-eqz v8, :cond_22

    .line 585
    .line 586
    array-length v9, v8

    .line 587
    if-nez v9, :cond_1b

    .line 588
    .line 589
    goto :goto_15

    .line 590
    :cond_1b
    invoke-static {v8}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v9

    .line 594
    instance-of v9, v9, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 595
    .line 596
    if-nez v9, :cond_1c

    .line 597
    .line 598
    invoke-static {v8}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    goto :goto_16

    .line 603
    :cond_1c
    new-instance v9, Ljava/util/ArrayList;

    .line 604
    .line 605
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 606
    .line 607
    .line 608
    array-length v10, v8

    .line 609
    move v11, v5

    .line 610
    :goto_12
    if-ge v11, v10, :cond_21

    .line 611
    .line 612
    aget-object v12, v8, v11

    .line 613
    .line 614
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 615
    .line 616
    .line 617
    move-result-object v15

    .line 618
    if-eqz v15, :cond_1d

    .line 619
    .line 620
    invoke-interface {v15, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v15

    .line 624
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 625
    .line 626
    if-eqz v15, :cond_1d

    .line 627
    .line 628
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 629
    .line 630
    .line 631
    move-result-object v15

    .line 632
    if-eqz v15, :cond_1d

    .line 633
    .line 634
    invoke-static {v15}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v15

    .line 638
    check-cast v15, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 639
    .line 640
    goto :goto_13

    .line 641
    :cond_1d
    move-object/from16 v15, p1

    .line 642
    .line 643
    :goto_13
    if-nez v15, :cond_1f

    .line 644
    .line 645
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 646
    .line 647
    .line 648
    move-result-object v15

    .line 649
    if-eqz v15, :cond_20

    .line 650
    .line 651
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 652
    .line 653
    .line 654
    move-result-object v15

    .line 655
    if-eqz v15, :cond_1e

    .line 656
    .line 657
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLink()Lcom/apple/android/music/mediaapi/models/Link;

    .line 658
    .line 659
    .line 660
    move-result-object v15

    .line 661
    goto :goto_14

    .line 662
    :cond_1e
    move-object/from16 v15, p1

    .line 663
    .line 664
    :goto_14
    if-eqz v15, :cond_20

    .line 665
    .line 666
    :cond_1f
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    :cond_20
    add-int/lit8 v11, v11, 0x1

    .line 670
    .line 671
    goto :goto_12

    .line 672
    :cond_21
    move-object v2, v9

    .line 673
    goto :goto_16

    .line 674
    :cond_22
    :goto_15
    move-object/from16 v2, p1

    .line 675
    .line 676
    :goto_16
    if-eqz v1, :cond_23

    .line 677
    .line 678
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 679
    .line 680
    .line 681
    move-result-object v1

    .line 682
    if-eqz v1, :cond_23

    .line 683
    .line 684
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 685
    .line 686
    .line 687
    move-result-object v1

    .line 688
    if-eqz v1, :cond_23

    .line 689
    .line 690
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    goto :goto_17

    .line 695
    :cond_23
    move-object/from16 v1, p1

    .line 696
    .line 697
    :goto_17
    iput-object v1, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 698
    .line 699
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v1

    .line 703
    const-string v8, "expanded"

    .line 704
    .line 705
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 710
    .line 711
    .line 712
    move-result-object v8

    .line 713
    if-eqz v8, :cond_24

    .line 714
    .line 715
    const-string v9, "room"

    .line 716
    .line 717
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v8

    .line 721
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 722
    .line 723
    if-eqz v8, :cond_24

    .line 724
    .line 725
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 726
    .line 727
    .line 728
    move-result-object v8

    .line 729
    if-eqz v8, :cond_24

    .line 730
    .line 731
    invoke-static {v8}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v8

    .line 735
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 736
    .line 737
    goto :goto_18

    .line 738
    :cond_24
    move-object/from16 v8, p1

    .line 739
    .line 740
    :goto_18
    const v9, 0x2a4cc252

    .line 741
    .line 742
    .line 743
    invoke-interface {v13, v9}, Lz0/n;->P(I)V

    .line 744
    .line 745
    .line 746
    if-eqz v8, :cond_27

    .line 747
    .line 748
    const v9, 0x2a4cc73a

    .line 749
    .line 750
    .line 751
    invoke-interface {v13, v9}, Lz0/n;->P(I)V

    .line 752
    .line 753
    .line 754
    iget-object v9, v0, LO9/o;->b:Loi/p;

    .line 755
    .line 756
    invoke-interface {v13, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 757
    .line 758
    .line 759
    move-result v10

    .line 760
    invoke-interface {v13, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 761
    .line 762
    .line 763
    move-result v11

    .line 764
    or-int/2addr v10, v11

    .line 765
    invoke-interface {v13, v1}, Lz0/n;->c(Z)Z

    .line 766
    .line 767
    .line 768
    move-result v11

    .line 769
    or-int/2addr v10, v11

    .line 770
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v11

    .line 774
    if-nez v10, :cond_25

    .line 775
    .line 776
    if-ne v11, v3, :cond_26

    .line 777
    .line 778
    :cond_25
    new-instance v11, LO9/j;

    .line 779
    .line 780
    invoke-direct {v11, v9, v8, v1}, LO9/j;-><init>(Loi/p;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 781
    .line 782
    .line 783
    invoke-interface {v13, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 784
    .line 785
    .line 786
    :cond_26
    move-object v3, v11

    .line 787
    check-cast v3, Loi/a;

    .line 788
    .line 789
    invoke-interface {v13}, Lz0/n;->J()V

    .line 790
    .line 791
    .line 792
    move-object v8, v3

    .line 793
    goto :goto_19

    .line 794
    :cond_27
    move-object/from16 v8, p1

    .line 795
    .line 796
    :goto_19
    invoke-interface {v13}, Lz0/n;->J()V

    .line 797
    .line 798
    .line 799
    move-object v3, v2

    .line 800
    check-cast v3, Ljava/util/Collection;

    .line 801
    .line 802
    if-eqz v3, :cond_28

    .line 803
    .line 804
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 805
    .line 806
    .line 807
    move-result v3

    .line 808
    if-eqz v3, :cond_29

    .line 809
    .line 810
    :cond_28
    move-object v5, v6

    .line 811
    goto :goto_1e

    .line 812
    :cond_29
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 813
    .line 814
    .line 815
    move-result-object v3

    .line 816
    if-eqz v3, :cond_2a

    .line 817
    .line 818
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getResourceTypes()[Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v3

    .line 822
    if-eqz v3, :cond_2a

    .line 823
    .line 824
    array-length v11, v3

    .line 825
    :goto_1a
    const/4 v3, 0x1

    .line 826
    goto :goto_1b

    .line 827
    :cond_2a
    move v11, v5

    .line 828
    goto :goto_1a

    .line 829
    :goto_1b
    if-le v11, v3, :cond_2b

    .line 830
    .line 831
    move v10, v3

    .line 832
    goto :goto_1c

    .line 833
    :cond_2b
    move v10, v5

    .line 834
    :goto_1c
    if-eqz v10, :cond_2c

    .line 835
    .line 836
    iget-object v5, v0, LO9/o;->c:LZb/g;

    .line 837
    .line 838
    goto :goto_1d

    .line 839
    :cond_2c
    iget-object v5, v0, LO9/o;->d:LZb/g;

    .line 840
    .line 841
    :goto_1d
    sget-object v9, LRb/n;->h:Lz0/E1;

    .line 842
    .line 843
    invoke-virtual {v9, v5}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 844
    .line 845
    .line 846
    move-result-object v12

    .line 847
    move/from16 v18, v3

    .line 848
    .line 849
    new-instance v3, LO9/m;

    .line 850
    .line 851
    iget-object v9, v0, LO9/o;->e:Loi/q;

    .line 852
    .line 853
    iget-object v11, v0, LO9/o;->f:Loi/q;

    .line 854
    .line 855
    move-object v5, v2

    .line 856
    move v10, v7

    .line 857
    move/from16 v0, v18

    .line 858
    .line 859
    move-object v7, v6

    .line 860
    move-object v6, v4

    .line 861
    move v4, v1

    .line 862
    invoke-direct/range {v3 .. v11}, LO9/m;-><init>(ZLjava/util/List;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lkotlin/jvm/internal/F;Loi/a;Loi/q;ILoi/q;)V

    .line 863
    .line 864
    .line 865
    move-object v4, v6

    .line 866
    move-object v5, v7

    .line 867
    move v7, v10

    .line 868
    const v1, -0x57090fab

    .line 869
    .line 870
    .line 871
    invoke-static {v1, v0, v3, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    const/16 v1, 0x38

    .line 876
    .line 877
    invoke-static {v12, v0, v13, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 878
    .line 879
    .line 880
    :goto_1e
    invoke-interface {v13}, Lz0/n;->J()V

    .line 881
    .line 882
    .line 883
    :goto_1f
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 884
    .line 885
    invoke-interface {v13, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    check-cast v0, Lbc/l;

    .line 890
    .line 891
    iget v0, v0, Lbc/l;->h:F

    .line 892
    .line 893
    invoke-static {v14, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    invoke-static {v0, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 898
    .line 899
    .line 900
    if-eqz v16, :cond_2d

    .line 901
    .line 902
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    iget-object v1, v5, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 907
    .line 908
    new-instance v3, LO9/n;

    .line 909
    .line 910
    const/4 v9, 0x0

    .line 911
    move-object/from16 v8, v16

    .line 912
    .line 913
    move-object/from16 v6, v17

    .line 914
    .line 915
    invoke-direct/range {v3 .. v9}, LO9/n;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lkotlin/jvm/internal/F;Ljava/lang/String;ILN8/d;Lkotlin/coroutines/Continuation;)V

    .line 916
    .line 917
    .line 918
    invoke-static {v6, v0, v1, v3, v13}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 919
    .line 920
    .line 921
    :cond_2d
    :goto_20
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 922
    .line 923
    return-object v0
.end method
