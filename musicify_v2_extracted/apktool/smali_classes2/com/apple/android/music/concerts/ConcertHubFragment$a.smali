.class public final Lcom/apple/android/music/concerts/ConcertHubFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/concerts/ConcertHubFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->a:Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->g:Lz0/t0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    and-int/lit8 v3, v3, 0x3

    .line 17
    .line 18
    if-ne v3, v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget v3, Lcom/apple/android/music/concerts/ConcertHubFragment;->d:I

    .line 33
    .line 34
    iget-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->b:Lz0/t0;

    .line 35
    .line 36
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/apple/android/music/concerts/y;

    .line 41
    .line 42
    const v4, 0x5be40f9

    .line 43
    .line 44
    .line 45
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    iget-object v7, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->a:Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 49
    .line 50
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 59
    .line 60
    if-nez v4, :cond_2

    .line 61
    .line 62
    if-ne v5, v12, :cond_3

    .line 63
    .line 64
    :cond_2
    new-instance v5, Lcom/apple/android/music/concerts/m;

    .line 65
    .line 66
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 67
    .line 68
    const-string v9, "onDatesUpdated"

    .line 69
    .line 70
    const/4 v6, 0x1

    .line 71
    const-string v10, "onDatesUpdated(Lcom/apple/android/music/concerts/DateOption;)V"

    .line 72
    .line 73
    const/4 v11, 0x0

    .line 74
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_3
    check-cast v5, Lvi/g;

    .line 81
    .line 82
    invoke-interface {v2}, Lz0/n;->J()V

    .line 83
    .line 84
    .line 85
    move-object v4, v5

    .line 86
    check-cast v4, Loi/l;

    .line 87
    .line 88
    const v5, 0x5be4a5a

    .line 89
    .line 90
    .line 91
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-nez v5, :cond_4

    .line 103
    .line 104
    if-ne v6, v12, :cond_5

    .line 105
    .line 106
    :cond_4
    new-instance v5, Lcom/apple/android/music/concerts/p;

    .line 107
    .line 108
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 109
    .line 110
    const-string v9, "onGenresUpdated"

    .line 111
    .line 112
    const/4 v6, 0x1

    .line 113
    const-string v10, "onGenresUpdated(Ljava/util/Set;)V"

    .line 114
    .line 115
    const/4 v11, 0x0

    .line 116
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    move-object v6, v5

    .line 123
    :cond_5
    check-cast v6, Lvi/g;

    .line 124
    .line 125
    invoke-interface {v2}, Lz0/n;->J()V

    .line 126
    .line 127
    .line 128
    move-object v13, v6

    .line 129
    check-cast v13, Loi/l;

    .line 130
    .line 131
    iget-object v5, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->c:Lz0/t0;

    .line 132
    .line 133
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    move-object v14, v5

    .line 138
    check-cast v14, Lj8/C;

    .line 139
    .line 140
    iget-object v5, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->d:Lz0/t0;

    .line 141
    .line 142
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    move-object v15, v5

    .line 147
    check-cast v15, Lj8/x;

    .line 148
    .line 149
    iget-object v5, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->e:Lz0/t0;

    .line 150
    .line 151
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    move-object/from16 v16, v5

    .line 156
    .line 157
    check-cast v16, Ljava/util/Set;

    .line 158
    .line 159
    const v5, 0x5be683a

    .line 160
    .line 161
    .line 162
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    if-nez v5, :cond_6

    .line 174
    .line 175
    if-ne v6, v12, :cond_7

    .line 176
    .line 177
    :cond_6
    new-instance v5, Lcom/apple/android/music/concerts/q;

    .line 178
    .line 179
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 180
    .line 181
    const-string v9, "onHeaderClicked"

    .line 182
    .line 183
    const/4 v6, 0x2

    .line 184
    const-string v10, "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V"

    .line 185
    .line 186
    const/4 v11, 0x0

    .line 187
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    move-object v6, v5

    .line 194
    :cond_7
    check-cast v6, Lvi/g;

    .line 195
    .line 196
    invoke-interface {v2}, Lz0/n;->J()V

    .line 197
    .line 198
    .line 199
    move-object/from16 v17, v6

    .line 200
    .line 201
    check-cast v17, Loi/p;

    .line 202
    .line 203
    const v5, 0x5be71ba

    .line 204
    .line 205
    .line 206
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    if-nez v5, :cond_8

    .line 218
    .line 219
    if-ne v6, v12, :cond_9

    .line 220
    .line 221
    :cond_8
    new-instance v5, Lcom/apple/android/music/concerts/r;

    .line 222
    .line 223
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 224
    .line 225
    const-string v9, "onLockupClicked"

    .line 226
    .line 227
    const/4 v6, 0x3

    .line 228
    const-string v10, "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 229
    .line 230
    const/4 v11, 0x0

    .line 231
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 232
    .line 233
    .line 234
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    move-object v6, v5

    .line 238
    :cond_9
    check-cast v6, Lvi/g;

    .line 239
    .line 240
    invoke-interface {v2}, Lz0/n;->J()V

    .line 241
    .line 242
    .line 243
    move-object/from16 v18, v6

    .line 244
    .line 245
    check-cast v18, Loi/q;

    .line 246
    .line 247
    const v5, 0x5be7bbe

    .line 248
    .line 249
    .line 250
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    if-nez v5, :cond_a

    .line 262
    .line 263
    if-ne v6, v12, :cond_b

    .line 264
    .line 265
    :cond_a
    new-instance v5, Lcom/apple/android/music/concerts/s;

    .line 266
    .line 267
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 268
    .line 269
    const-string v9, "onLockupLongClicked"

    .line 270
    .line 271
    const/4 v6, 0x3

    .line 272
    const-string v10, "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 273
    .line 274
    const/4 v11, 0x0

    .line 275
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 276
    .line 277
    .line 278
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    move-object v6, v5

    .line 282
    :cond_b
    check-cast v6, Lvi/g;

    .line 283
    .line 284
    invoke-interface {v2}, Lz0/n;->J()V

    .line 285
    .line 286
    .line 287
    move-object/from16 v19, v6

    .line 288
    .line 289
    check-cast v19, Loi/q;

    .line 290
    .line 291
    iget-object v5, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->f:Lz0/t0;

    .line 292
    .line 293
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    move-object/from16 v20, v5

    .line 298
    .line 299
    check-cast v20, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 300
    .line 301
    invoke-virtual {v7}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    invoke-virtual {v5}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShowDateBottomSheetState()Lz0/t0;

    .line 306
    .line 307
    .line 308
    move-result-object v21

    .line 309
    invoke-virtual {v7}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    const v6, 0x5be9532

    .line 314
    .line 315
    .line 316
    invoke-interface {v2, v6}, Lz0/n;->P(I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v2, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v8

    .line 327
    if-nez v6, :cond_c

    .line 328
    .line 329
    if-ne v8, v12, :cond_d

    .line 330
    .line 331
    :cond_c
    new-instance v22, Lcom/apple/android/music/concerts/t;

    .line 332
    .line 333
    const-string v27, "showGenresBottomSheet()V"

    .line 334
    .line 335
    const/16 v28, 0x0

    .line 336
    .line 337
    const/16 v23, 0x0

    .line 338
    .line 339
    const-class v25, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 340
    .line 341
    const-string v26, "showGenresBottomSheet"

    .line 342
    .line 343
    move-object/from16 v24, v5

    .line 344
    .line 345
    invoke-direct/range {v22 .. v28}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 346
    .line 347
    .line 348
    move-object/from16 v8, v22

    .line 349
    .line 350
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    :cond_d
    check-cast v8, Lvi/g;

    .line 354
    .line 355
    invoke-interface {v2}, Lz0/n;->J()V

    .line 356
    .line 357
    .line 358
    move-object/from16 v22, v8

    .line 359
    .line 360
    check-cast v22, Loi/a;

    .line 361
    .line 362
    invoke-virtual {v7}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    const v6, 0x5be9ed5

    .line 367
    .line 368
    .line 369
    invoke-interface {v2, v6}, Lz0/n;->P(I)V

    .line 370
    .line 371
    .line 372
    invoke-interface {v2, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v6

    .line 376
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v8

    .line 380
    if-nez v6, :cond_e

    .line 381
    .line 382
    if-ne v8, v12, :cond_f

    .line 383
    .line 384
    :cond_e
    new-instance v23, Lcom/apple/android/music/concerts/u;

    .line 385
    .line 386
    const-string v28, "dismissGenresBottomSheet()V"

    .line 387
    .line 388
    const/16 v29, 0x0

    .line 389
    .line 390
    const/16 v24, 0x0

    .line 391
    .line 392
    const-class v26, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 393
    .line 394
    const-string v27, "dismissGenresBottomSheet"

    .line 395
    .line 396
    move-object/from16 v25, v5

    .line 397
    .line 398
    invoke-direct/range {v23 .. v29}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 399
    .line 400
    .line 401
    move-object/from16 v8, v23

    .line 402
    .line 403
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    :cond_f
    check-cast v8, Lvi/g;

    .line 407
    .line 408
    invoke-interface {v2}, Lz0/n;->J()V

    .line 409
    .line 410
    .line 411
    move-object/from16 v23, v8

    .line 412
    .line 413
    check-cast v23, Loi/a;

    .line 414
    .line 415
    const v5, 0x5bea85d

    .line 416
    .line 417
    .line 418
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 419
    .line 420
    .line 421
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v6

    .line 429
    if-nez v5, :cond_10

    .line 430
    .line 431
    if-ne v6, v12, :cond_11

    .line 432
    .line 433
    :cond_10
    new-instance v5, Lcom/apple/android/music/concerts/v;

    .line 434
    .line 435
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 436
    .line 437
    const-string v9, "showLocationPicker"

    .line 438
    .line 439
    const/4 v6, 0x0

    .line 440
    const-string v10, "showLocationPicker()V"

    .line 441
    .line 442
    const/4 v11, 0x0

    .line 443
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 444
    .line 445
    .line 446
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    move-object v6, v5

    .line 450
    :cond_11
    check-cast v6, Lvi/g;

    .line 451
    .line 452
    invoke-interface {v2}, Lz0/n;->J()V

    .line 453
    .line 454
    .line 455
    move-object/from16 v24, v6

    .line 456
    .line 457
    check-cast v24, Loi/a;

    .line 458
    .line 459
    const v5, 0x5beb321

    .line 460
    .line 461
    .line 462
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 463
    .line 464
    .line 465
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v5

    .line 469
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v6

    .line 473
    if-nez v5, :cond_12

    .line 474
    .line 475
    if-ne v6, v12, :cond_13

    .line 476
    .line 477
    :cond_12
    new-instance v5, Lcom/apple/android/music/concerts/w;

    .line 478
    .line 479
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 480
    .line 481
    const-string v9, "onRemoveFiltersClicked"

    .line 482
    .line 483
    const/4 v6, 0x0

    .line 484
    const-string v10, "onRemoveFiltersClicked()V"

    .line 485
    .line 486
    const/4 v11, 0x0

    .line 487
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 488
    .line 489
    .line 490
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    move-object v6, v5

    .line 494
    :cond_13
    check-cast v6, Lvi/g;

    .line 495
    .line 496
    invoke-interface {v2}, Lz0/n;->J()V

    .line 497
    .line 498
    .line 499
    move-object/from16 v25, v6

    .line 500
    .line 501
    check-cast v25, Loi/a;

    .line 502
    .line 503
    const v5, 0x5bebdc4

    .line 504
    .line 505
    .line 506
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 507
    .line 508
    .line 509
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    move-result v5

    .line 513
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v6

    .line 517
    if-nez v5, :cond_14

    .line 518
    .line 519
    if-ne v6, v12, :cond_15

    .line 520
    .line 521
    :cond_14
    new-instance v5, Lcom/apple/android/music/concerts/n;

    .line 522
    .line 523
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 524
    .line 525
    const-string v9, "onSelectedLocationUpdated"

    .line 526
    .line 527
    const/4 v6, 0x1

    .line 528
    const-string v10, "onSelectedLocationUpdated(Lcom/apple/android/music/concerts/LocationOption;)V"

    .line 529
    .line 530
    const/4 v11, 0x0

    .line 531
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 532
    .line 533
    .line 534
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    move-object v6, v5

    .line 538
    :cond_15
    check-cast v6, Lvi/g;

    .line 539
    .line 540
    invoke-interface {v2}, Lz0/n;->J()V

    .line 541
    .line 542
    .line 543
    move-object/from16 v26, v6

    .line 544
    .line 545
    check-cast v26, Loi/l;

    .line 546
    .line 547
    iget-object v0, v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;->g:Lz0/t0;

    .line 548
    .line 549
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    check-cast v0, Lj8/C;

    .line 554
    .line 555
    const v5, 0x5becec1

    .line 556
    .line 557
    .line 558
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 559
    .line 560
    .line 561
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v5

    .line 565
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v6

    .line 569
    if-nez v5, :cond_16

    .line 570
    .line 571
    if-ne v6, v12, :cond_17

    .line 572
    .line 573
    :cond_16
    new-instance v5, Lcom/apple/android/music/concerts/o;

    .line 574
    .line 575
    const-class v8, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 576
    .line 577
    const-string v9, "dismissLocationTooltip"

    .line 578
    .line 579
    const/4 v6, 0x1

    .line 580
    const-string v10, "dismissLocationTooltip(Lcom/apple/android/music/concerts/LocationOption;)V"

    .line 581
    .line 582
    const/4 v11, 0x0

    .line 583
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 584
    .line 585
    .line 586
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 587
    .line 588
    .line 589
    move-object v6, v5

    .line 590
    :cond_17
    check-cast v6, Lvi/g;

    .line 591
    .line 592
    invoke-interface {v2}, Lz0/n;->J()V

    .line 593
    .line 594
    .line 595
    check-cast v6, Loi/l;

    .line 596
    .line 597
    const v5, 0x7b60c9a5

    .line 598
    .line 599
    .line 600
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 601
    .line 602
    .line 603
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 604
    .line 605
    invoke-interface {v2, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v5

    .line 609
    check-cast v5, Landroid/content/res/Resources;

    .line 610
    .line 611
    iget-object v8, v7, Lcom/apple/android/music/concerts/ConcertHubFragment;->c:Ljava/lang/String;

    .line 612
    .line 613
    const v9, -0x23b924f4

    .line 614
    .line 615
    .line 616
    invoke-interface {v2, v9}, Lz0/n;->P(I)V

    .line 617
    .line 618
    .line 619
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    move-result v8

    .line 623
    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 624
    .line 625
    .line 626
    move-result v9

    .line 627
    or-int/2addr v8, v9

    .line 628
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v9

    .line 632
    if-nez v8, :cond_18

    .line 633
    .line 634
    if-ne v9, v12, :cond_1b

    .line 635
    .line 636
    :cond_18
    new-instance v8, Lb9/o;

    .line 637
    .line 638
    invoke-direct {v8, v1}, Lb9/o;-><init>(I)V

    .line 639
    .line 640
    .line 641
    invoke-static {v8}, Lai/l;->b(Loi/a;)Lai/t;

    .line 642
    .line 643
    .line 644
    move-result-object v1

    .line 645
    iget-object v8, v7, Lcom/apple/android/music/concerts/ConcertHubFragment;->c:Ljava/lang/String;

    .line 646
    .line 647
    if-eqz v8, :cond_19

    .line 648
    .line 649
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v8

    .line 653
    check-cast v8, Ljava/util/List;

    .line 654
    .line 655
    new-instance v27, LBa/C$d;

    .line 656
    .line 657
    const v9, 0x7f1409a4

    .line 658
    .line 659
    .line 660
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v5

    .line 664
    const-string v9, "getString(...)"

    .line 665
    .line 666
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 667
    .line 668
    .line 669
    new-instance v9, LO4/A;

    .line 670
    .line 671
    const/4 v10, 0x6

    .line 672
    invoke-direct {v9, v7, v10}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 673
    .line 674
    .line 675
    const v29, 0x7f0804d5

    .line 676
    .line 677
    .line 678
    const/16 v33, 0xc

    .line 679
    .line 680
    const/16 v30, 0x0

    .line 681
    .line 682
    const/16 v31, 0x0

    .line 683
    .line 684
    move-object/from16 v28, v5

    .line 685
    .line 686
    move-object/from16 v32, v9

    .line 687
    .line 688
    invoke-direct/range {v27 .. v33}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 689
    .line 690
    .line 691
    move-object/from16 v5, v27

    .line 692
    .line 693
    invoke-interface {v8, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 694
    .line 695
    .line 696
    :cond_19
    invoke-virtual {v1}, Lai/t;->isInitialized()Z

    .line 697
    .line 698
    .line 699
    move-result v5

    .line 700
    if-eqz v5, :cond_1a

    .line 701
    .line 702
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v1

    .line 706
    check-cast v1, Ljava/util/List;

    .line 707
    .line 708
    :goto_1
    move-object v9, v1

    .line 709
    goto :goto_2

    .line 710
    :cond_1a
    const/4 v1, 0x0

    .line 711
    goto :goto_1

    .line 712
    :goto_2
    invoke-interface {v2, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    :cond_1b
    check-cast v9, Ljava/util/List;

    .line 716
    .line 717
    invoke-interface {v2}, Lz0/n;->J()V

    .line 718
    .line 719
    .line 720
    invoke-interface {v2}, Lz0/n;->J()V

    .line 721
    .line 722
    .line 723
    move-object/from16 v8, v22

    .line 724
    .line 725
    const/16 v22, 0x0

    .line 726
    .line 727
    move-object v5, v14

    .line 728
    move-object/from16 v7, v16

    .line 729
    .line 730
    move-object/from16 v10, v19

    .line 731
    .line 732
    move-object/from16 v11, v20

    .line 733
    .line 734
    move-object/from16 v12, v21

    .line 735
    .line 736
    move-object/from16 v14, v23

    .line 737
    .line 738
    move-object/from16 v16, v25

    .line 739
    .line 740
    move-object/from16 v21, v2

    .line 741
    .line 742
    move-object v2, v3

    .line 743
    move-object v3, v4

    .line 744
    move-object/from16 v19, v6

    .line 745
    .line 746
    move-object/from16 v20, v9

    .line 747
    .line 748
    move-object v4, v13

    .line 749
    move-object v6, v15

    .line 750
    move-object/from16 v9, v18

    .line 751
    .line 752
    move-object/from16 v15, v24

    .line 753
    .line 754
    move-object/from16 v18, v0

    .line 755
    .line 756
    move-object v13, v8

    .line 757
    move-object/from16 v8, v17

    .line 758
    .line 759
    move-object/from16 v17, v26

    .line 760
    .line 761
    invoke-static/range {v2 .. v22}, Lk8/S1;->a(Lcom/apple/android/music/concerts/y;Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;Loi/p;Loi/q;Loi/q;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Lj8/C;Loi/l;Ljava/util/List;Lz0/n;I)V

    .line 762
    .line 763
    .line 764
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 765
    .line 766
    return-object v0
.end method
