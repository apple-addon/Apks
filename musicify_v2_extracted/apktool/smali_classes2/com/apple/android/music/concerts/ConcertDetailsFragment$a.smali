.class public final Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertDetailsFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/concerts/ConcertDetailsFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertDetailsFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;->a:Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    check-cast v12, Lz0/n;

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
    invoke-interface {v12}, Lz0/n;->j()Z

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
    invoke-interface {v12}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->g:I

    .line 33
    .line 34
    iget-object v1, v0, Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;->b:Lz0/t0;

    .line 35
    .line 36
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/apple/android/music/concerts/l;

    .line 41
    .line 42
    iget-object v4, v0, Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;->a:Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->getShowTicketSheetState()Lz0/t0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v2, 0x3e278892

    .line 53
    .line 54
    .line 55
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 67
    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    if-ne v3, v9, :cond_3

    .line 71
    .line 72
    :cond_2
    new-instance v2, Lcom/apple/android/music/concerts/d;

    .line 73
    .line 74
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 75
    .line 76
    const-string v6, "onLinkClicked"

    .line 77
    .line 78
    const/4 v3, 0x1

    .line 79
    const-string v7, "onLinkClicked(Ljava/lang/String;)V"

    .line 80
    .line 81
    const/4 v8, 0x0

    .line 82
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v3, v2

    .line 89
    :cond_3
    check-cast v3, Lvi/g;

    .line 90
    .line 91
    invoke-interface {v12}, Lz0/n;->J()V

    .line 92
    .line 93
    .line 94
    move-object v10, v3

    .line 95
    check-cast v10, Loi/l;

    .line 96
    .line 97
    const v2, 0x3e27905b

    .line 98
    .line 99
    .line 100
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-nez v2, :cond_4

    .line 112
    .line 113
    if-ne v3, v9, :cond_5

    .line 114
    .line 115
    :cond_4
    new-instance v2, Lcom/apple/android/music/concerts/e;

    .line 116
    .line 117
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 118
    .line 119
    const-string v6, "onAddToCalendarClicked"

    .line 120
    .line 121
    const/4 v3, 0x5

    .line 122
    const-string v7, "onAddToCalendarClicked(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Ljava/lang/String;)V"

    .line 123
    .line 124
    const/4 v8, 0x0

    .line 125
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    move-object v3, v2

    .line 132
    :cond_5
    check-cast v3, Lvi/g;

    .line 133
    .line 134
    invoke-interface {v12}, Lz0/n;->J()V

    .line 135
    .line 136
    .line 137
    move-object v11, v3

    .line 138
    check-cast v11, Loi/s;

    .line 139
    .line 140
    const v2, 0x3e27993b

    .line 141
    .line 142
    .line 143
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    if-nez v2, :cond_6

    .line 155
    .line 156
    if-ne v3, v9, :cond_7

    .line 157
    .line 158
    :cond_6
    new-instance v2, Lcom/apple/android/music/concerts/f;

    .line 159
    .line 160
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 161
    .line 162
    const-string v6, "onVenueLocationClicked"

    .line 163
    .line 164
    const/4 v3, 0x1

    .line 165
    const-string v7, "onVenueLocationClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V"

    .line 166
    .line 167
    const/4 v8, 0x0

    .line 168
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    move-object v3, v2

    .line 175
    :cond_7
    check-cast v3, Lvi/g;

    .line 176
    .line 177
    invoke-interface {v12}, Lz0/n;->J()V

    .line 178
    .line 179
    .line 180
    move-object v13, v3

    .line 181
    check-cast v13, Loi/l;

    .line 182
    .line 183
    const v2, 0x3e27a1d9

    .line 184
    .line 185
    .line 186
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    if-nez v2, :cond_8

    .line 198
    .line 199
    if-ne v3, v9, :cond_9

    .line 200
    .line 201
    :cond_8
    new-instance v2, Lcom/apple/android/music/concerts/g;

    .line 202
    .line 203
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 204
    .line 205
    const-string v6, "onSetListCardClicked"

    .line 206
    .line 207
    const/4 v3, 0x1

    .line 208
    const-string v7, "onSetListCardClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V"

    .line 209
    .line 210
    const/4 v8, 0x0

    .line 211
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    move-object v3, v2

    .line 218
    :cond_9
    check-cast v3, Lvi/g;

    .line 219
    .line 220
    invoke-interface {v12}, Lz0/n;->J()V

    .line 221
    .line 222
    .line 223
    move-object v14, v3

    .line 224
    check-cast v14, Loi/l;

    .line 225
    .line 226
    const v2, 0x3e27aa9c

    .line 227
    .line 228
    .line 229
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    if-nez v2, :cond_a

    .line 241
    .line 242
    if-ne v3, v9, :cond_b

    .line 243
    .line 244
    :cond_a
    new-instance v2, Lcom/apple/android/music/concerts/h;

    .line 245
    .line 246
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 247
    .line 248
    const-string v6, "onPlayableContentPlayed"

    .line 249
    .line 250
    const/4 v3, 0x1

    .line 251
    const-string v7, "onPlayableContentPlayed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V"

    .line 252
    .line 253
    const/4 v8, 0x0

    .line 254
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    move-object v3, v2

    .line 261
    :cond_b
    check-cast v3, Lvi/g;

    .line 262
    .line 263
    invoke-interface {v12}, Lz0/n;->J()V

    .line 264
    .line 265
    .line 266
    move-object v15, v3

    .line 267
    check-cast v15, Loi/l;

    .line 268
    .line 269
    const v2, 0x3e27b2b4

    .line 270
    .line 271
    .line 272
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    if-nez v2, :cond_c

    .line 284
    .line 285
    if-ne v3, v9, :cond_d

    .line 286
    .line 287
    :cond_c
    new-instance v2, Lcom/apple/android/music/concerts/i;

    .line 288
    .line 289
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 290
    .line 291
    const-string v6, "onHeaderClicked"

    .line 292
    .line 293
    const/4 v3, 0x2

    .line 294
    const-string v7, "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V"

    .line 295
    .line 296
    const/4 v8, 0x0

    .line 297
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 298
    .line 299
    .line 300
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    move-object v3, v2

    .line 304
    :cond_d
    check-cast v3, Lvi/g;

    .line 305
    .line 306
    invoke-interface {v12}, Lz0/n;->J()V

    .line 307
    .line 308
    .line 309
    move-object/from16 v16, v3

    .line 310
    .line 311
    check-cast v16, Loi/p;

    .line 312
    .line 313
    const v2, 0x3e27b9d4

    .line 314
    .line 315
    .line 316
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    if-nez v2, :cond_e

    .line 328
    .line 329
    if-ne v3, v9, :cond_f

    .line 330
    .line 331
    :cond_e
    new-instance v2, Lcom/apple/android/music/concerts/j;

    .line 332
    .line 333
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 334
    .line 335
    const-string v6, "onLockupClicked"

    .line 336
    .line 337
    const/4 v3, 0x3

    .line 338
    const-string v7, "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 339
    .line 340
    const/4 v8, 0x0

    .line 341
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 342
    .line 343
    .line 344
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    move-object v3, v2

    .line 348
    :cond_f
    check-cast v3, Lvi/g;

    .line 349
    .line 350
    invoke-interface {v12}, Lz0/n;->J()V

    .line 351
    .line 352
    .line 353
    move-object/from16 v17, v3

    .line 354
    .line 355
    check-cast v17, Loi/q;

    .line 356
    .line 357
    const v2, 0x3e27c178

    .line 358
    .line 359
    .line 360
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 361
    .line 362
    .line 363
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    if-nez v2, :cond_10

    .line 372
    .line 373
    if-ne v3, v9, :cond_11

    .line 374
    .line 375
    :cond_10
    new-instance v2, Lcom/apple/android/music/concerts/k;

    .line 376
    .line 377
    const-class v5, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 378
    .line 379
    const-string v6, "onLockupLongClicked"

    .line 380
    .line 381
    const/4 v3, 0x3

    .line 382
    const-string v7, "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 383
    .line 384
    const/4 v8, 0x0

    .line 385
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 386
    .line 387
    .line 388
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    move-object v3, v2

    .line 392
    :cond_11
    check-cast v3, Lvi/g;

    .line 393
    .line 394
    invoke-interface {v12}, Lz0/n;->J()V

    .line 395
    .line 396
    .line 397
    check-cast v3, Loi/q;

    .line 398
    .line 399
    const v2, 0x78523a85

    .line 400
    .line 401
    .line 402
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 403
    .line 404
    .line 405
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 406
    .line 407
    invoke-interface {v12, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    check-cast v2, Landroid/content/res/Resources;

    .line 412
    .line 413
    const v5, 0x2a053a9d

    .line 414
    .line 415
    .line 416
    invoke-interface {v12, v5}, Lz0/n;->P(I)V

    .line 417
    .line 418
    .line 419
    invoke-interface {v12, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    if-nez v5, :cond_12

    .line 428
    .line 429
    if-ne v6, v9, :cond_13

    .line 430
    .line 431
    :cond_12
    new-instance v18, LBa/C$d;

    .line 432
    .line 433
    const v5, 0x7f1409a4

    .line 434
    .line 435
    .line 436
    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    const-string v5, "getString(...)"

    .line 441
    .line 442
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    new-instance v5, LF7/m;

    .line 446
    .line 447
    const/16 v6, 0xb

    .line 448
    .line 449
    invoke-direct {v5, v4, v6}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 450
    .line 451
    .line 452
    const v20, 0x7f0804d5

    .line 453
    .line 454
    .line 455
    const/16 v24, 0xc

    .line 456
    .line 457
    const/16 v21, 0x0

    .line 458
    .line 459
    const/16 v22, 0x0

    .line 460
    .line 461
    move-object/from16 v19, v2

    .line 462
    .line 463
    move-object/from16 v23, v5

    .line 464
    .line 465
    invoke-direct/range {v18 .. v24}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 466
    .line 467
    .line 468
    invoke-static/range {v18 .. v18}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 469
    .line 470
    .line 471
    move-result-object v6

    .line 472
    invoke-interface {v12, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    :cond_13
    check-cast v6, Ljava/util/List;

    .line 476
    .line 477
    invoke-interface {v12}, Lz0/n;->J()V

    .line 478
    .line 479
    .line 480
    invoke-interface {v12}, Lz0/n;->J()V

    .line 481
    .line 482
    .line 483
    const v2, 0x3e27d1a0

    .line 484
    .line 485
    .line 486
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 487
    .line 488
    .line 489
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v2

    .line 493
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v5

    .line 497
    if-nez v2, :cond_14

    .line 498
    .line 499
    if-ne v5, v9, :cond_15

    .line 500
    .line 501
    :cond_14
    new-instance v5, LF7/n;

    .line 502
    .line 503
    const/4 v2, 0x7

    .line 504
    invoke-direct {v5, v4, v2}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 505
    .line 506
    .line 507
    invoke-interface {v12, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    :cond_15
    check-cast v5, Loi/a;

    .line 511
    .line 512
    invoke-interface {v12}, Lz0/n;->J()V

    .line 513
    .line 514
    .line 515
    move-object v4, v13

    .line 516
    const/4 v13, 0x0

    .line 517
    move-object v2, v1

    .line 518
    move-object v1, v0

    .line 519
    move-object v0, v2

    .line 520
    move-object v9, v3

    .line 521
    move-object v2, v10

    .line 522
    move-object v3, v11

    .line 523
    move-object/from16 v7, v16

    .line 524
    .line 525
    move-object/from16 v8, v17

    .line 526
    .line 527
    move-object v11, v5

    .line 528
    move-object v10, v6

    .line 529
    move-object v5, v14

    .line 530
    move-object v6, v15

    .line 531
    invoke-static/range {v0 .. v13}, Lk8/X;->a(Lcom/apple/android/music/concerts/l;Lz0/t0;Loi/l;Loi/s;Loi/l;Loi/l;Loi/l;Loi/p;Loi/q;Loi/q;Ljava/util/List;Loi/a;Lz0/n;I)V

    .line 532
    .line 533
    .line 534
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 535
    .line 536
    return-object v0
.end method
