.class public final synthetic LT4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/paging/a;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/paging/T;

.field public final synthetic d:Landroidx/paging/T;

.field public final synthetic e:LT4/f0;

.field public final synthetic f:Landroidx/paging/h0;

.field public final synthetic g:Landroidx/paging/T;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/a;ILandroidx/paging/T;Landroidx/paging/T;LT4/f0;Landroidx/paging/h0;Landroidx/paging/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/b;->a:Landroidx/paging/a;

    .line 5
    .line 6
    iput p2, p0, LT4/b;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LT4/b;->c:Landroidx/paging/T;

    .line 9
    .line 10
    iput-object p4, p0, LT4/b;->d:Landroidx/paging/T;

    .line 11
    .line 12
    iput-object p5, p0, LT4/b;->e:LT4/f0;

    .line 13
    .line 14
    iput-object p6, p0, LT4/b;->f:Landroidx/paging/h0;

    .line 15
    .line 16
    iput-object p7, p0, LT4/b;->g:Landroidx/paging/T;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LT4/b;->a:Landroidx/paging/a;

    .line 4
    .line 5
    const-string v2, "this$0"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, LT4/b;->d:Landroidx/paging/T;

    .line 11
    .line 12
    iget-object v3, v0, LT4/b;->e:LT4/f0;

    .line 13
    .line 14
    iget-object v4, v0, LT4/b;->f:Landroidx/paging/h0;

    .line 15
    .line 16
    iget v5, v1, Landroidx/paging/a;->f:I

    .line 17
    .line 18
    iget v6, v0, LT4/b;->b:I

    .line 19
    .line 20
    if-ne v5, v6, :cond_20

    .line 21
    .line 22
    iget-object v5, v0, LT4/b;->g:Landroidx/paging/T;

    .line 23
    .line 24
    iget-object v5, v5, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 25
    .line 26
    iget v6, v5, Landroidx/paging/V;->b:I

    .line 27
    .line 28
    iget v5, v5, Landroidx/paging/V;->g:I

    .line 29
    .line 30
    add-int/2addr v6, v5

    .line 31
    iget-object v0, v0, LT4/b;->c:Landroidx/paging/T;

    .line 32
    .line 33
    const-string v5, "newList"

    .line 34
    .line 35
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v7, v1, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 39
    .line 40
    if-eqz v7, :cond_1f

    .line 41
    .line 42
    iget-object v8, v1, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 43
    .line 44
    if-nez v8, :cond_1f

    .line 45
    .line 46
    iput-object v0, v1, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 47
    .line 48
    const-string v8, "listener"

    .line 49
    .line 50
    iget-object v9, v1, Landroidx/paging/a;->h:Landroidx/paging/b;

    .line 51
    .line 52
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v8, v0, Landroidx/paging/T;->j:Ljava/util/ArrayList;

    .line 56
    .line 57
    sget-object v10, LT4/V;->a:LT4/V;

    .line 58
    .line 59
    invoke-static {v8, v10}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 60
    .line 61
    .line 62
    new-instance v10, Ljava/lang/ref/WeakReference;

    .line 63
    .line 64
    invoke-direct {v10, v9}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v9}, Landroidx/paging/T;->e(Landroidx/paging/b;)V

    .line 71
    .line 72
    .line 73
    const/4 v8, 0x0

    .line 74
    iput-object v8, v1, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 75
    .line 76
    invoke-virtual {v1}, Landroidx/paging/a;->b()Ld5/b;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    iget-object v9, v7, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 81
    .line 82
    const-string v10, "<this>"

    .line 83
    .line 84
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, v2, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 88
    .line 89
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v5, v3, LT4/f0;->a:Landroidx/recyclerview/widget/m$d;

    .line 93
    .line 94
    const/4 v11, 0x0

    .line 95
    iget-boolean v3, v3, LT4/f0;->b:Z

    .line 96
    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    new-instance v12, LT4/H;

    .line 100
    .line 101
    invoke-direct {v12, v9, v2, v8}, LT4/H;-><init>(LT4/g0;LT4/g0;Ld5/b;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v5, v12}, Landroidx/recyclerview/widget/m$d;->b(Ld5/b;)V

    .line 105
    .line 106
    .line 107
    iget v13, v9, Landroidx/paging/V;->b:I

    .line 108
    .line 109
    iget v14, v12, LT4/H;->c:I

    .line 110
    .line 111
    invoke-static {v13, v14}, Ljava/lang/Math;->min(II)I

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    iget v14, v2, Landroidx/paging/V;->b:I

    .line 116
    .line 117
    iget v15, v12, LT4/H;->c:I

    .line 118
    .line 119
    sub-int/2addr v14, v15

    .line 120
    if-lez v14, :cond_1

    .line 121
    .line 122
    if-lez v13, :cond_0

    .line 123
    .line 124
    sget-object v15, LT4/r;->PLACEHOLDER_POSITION_CHANGE:LT4/r;

    .line 125
    .line 126
    invoke-interface {v8, v11, v13, v15}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_0
    invoke-interface {v8, v11, v14}, Ld5/b;->a(II)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_1
    if-gez v14, :cond_2

    .line 134
    .line 135
    neg-int v15, v14

    .line 136
    invoke-interface {v8, v11, v15}, Ld5/b;->b(II)V

    .line 137
    .line 138
    .line 139
    add-int/2addr v13, v14

    .line 140
    if-lez v13, :cond_2

    .line 141
    .line 142
    sget-object v14, LT4/r;->PLACEHOLDER_POSITION_CHANGE:LT4/r;

    .line 143
    .line 144
    invoke-interface {v8, v11, v13, v14}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_2
    :goto_0
    iget v13, v2, Landroidx/paging/V;->b:I

    .line 148
    .line 149
    iput v13, v12, LT4/H;->c:I

    .line 150
    .line 151
    iget v13, v9, Landroidx/paging/V;->c:I

    .line 152
    .line 153
    iget v14, v12, LT4/H;->d:I

    .line 154
    .line 155
    invoke-static {v13, v14}, Ljava/lang/Math;->min(II)I

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    iget v14, v2, Landroidx/paging/V;->c:I

    .line 160
    .line 161
    iget v15, v12, LT4/H;->d:I

    .line 162
    .line 163
    sub-int/2addr v14, v15

    .line 164
    iget v10, v12, LT4/H;->c:I

    .line 165
    .line 166
    iget v11, v12, LT4/H;->e:I

    .line 167
    .line 168
    add-int/2addr v10, v11

    .line 169
    add-int/2addr v10, v15

    .line 170
    sub-int v11, v10, v13

    .line 171
    .line 172
    invoke-virtual {v9}, Landroidx/paging/V;->getSize()I

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    sub-int/2addr v15, v13

    .line 177
    if-eq v11, v15, :cond_3

    .line 178
    .line 179
    const/4 v15, 0x1

    .line 180
    goto :goto_1

    .line 181
    :cond_3
    const/4 v15, 0x0

    .line 182
    :goto_1
    if-lez v14, :cond_5

    .line 183
    .line 184
    invoke-interface {v8, v10, v14}, Ld5/b;->a(II)V

    .line 185
    .line 186
    .line 187
    :cond_4
    move/from16 v16, v3

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_5
    if-gez v14, :cond_4

    .line 191
    .line 192
    add-int/2addr v10, v14

    .line 193
    move/from16 v16, v3

    .line 194
    .line 195
    neg-int v3, v14

    .line 196
    invoke-interface {v8, v10, v3}, Ld5/b;->b(II)V

    .line 197
    .line 198
    .line 199
    add-int/2addr v13, v14

    .line 200
    :goto_2
    if-lez v13, :cond_6

    .line 201
    .line 202
    if-eqz v15, :cond_6

    .line 203
    .line 204
    sget-object v3, LT4/r;->PLACEHOLDER_POSITION_CHANGE:LT4/r;

    .line 205
    .line 206
    invoke-interface {v8, v11, v13, v3}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_6
    iget v3, v2, Landroidx/paging/V;->c:I

    .line 210
    .line 211
    iput v3, v12, LT4/H;->d:I

    .line 212
    .line 213
    goto/16 :goto_3

    .line 214
    .line 215
    :cond_7
    move/from16 v16, v3

    .line 216
    .line 217
    iget v3, v9, Landroidx/paging/V;->b:I

    .line 218
    .line 219
    iget v10, v2, Landroidx/paging/V;->b:I

    .line 220
    .line 221
    invoke-static {v3, v10}, Ljava/lang/Math;->max(II)I

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    iget v10, v9, Landroidx/paging/V;->b:I

    .line 226
    .line 227
    iget v11, v9, Landroidx/paging/V;->f:I

    .line 228
    .line 229
    add-int/2addr v11, v10

    .line 230
    iget v10, v2, Landroidx/paging/V;->b:I

    .line 231
    .line 232
    iget v12, v2, Landroidx/paging/V;->f:I

    .line 233
    .line 234
    add-int/2addr v12, v10

    .line 235
    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    .line 236
    .line 237
    .line 238
    move-result v10

    .line 239
    sub-int v11, v10, v3

    .line 240
    .line 241
    if-lez v11, :cond_8

    .line 242
    .line 243
    invoke-interface {v8, v3, v11}, Ld5/b;->b(II)V

    .line 244
    .line 245
    .line 246
    invoke-interface {v8, v3, v11}, Ld5/b;->a(II)V

    .line 247
    .line 248
    .line 249
    :cond_8
    invoke-static {v3, v10}, Ljava/lang/Math;->min(II)I

    .line 250
    .line 251
    .line 252
    move-result v11

    .line 253
    invoke-static {v3, v10}, Ljava/lang/Math;->max(II)I

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    iget v10, v9, Landroidx/paging/V;->b:I

    .line 258
    .line 259
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 260
    .line 261
    .line 262
    move-result v12

    .line 263
    if-le v10, v12, :cond_9

    .line 264
    .line 265
    move v10, v12

    .line 266
    :cond_9
    iget v12, v9, Landroidx/paging/V;->b:I

    .line 267
    .line 268
    iget v13, v9, Landroidx/paging/V;->f:I

    .line 269
    .line 270
    add-int/2addr v13, v12

    .line 271
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 272
    .line 273
    .line 274
    move-result v12

    .line 275
    if-le v13, v12, :cond_a

    .line 276
    .line 277
    move v13, v12

    .line 278
    :cond_a
    sget-object v12, LT4/r;->ITEM_TO_PLACEHOLDER:LT4/r;

    .line 279
    .line 280
    sub-int v14, v11, v10

    .line 281
    .line 282
    if-lez v14, :cond_b

    .line 283
    .line 284
    invoke-interface {v8, v10, v14, v12}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_b
    sub-int/2addr v13, v3

    .line 288
    if-lez v13, :cond_c

    .line 289
    .line 290
    invoke-interface {v8, v3, v13, v12}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    :cond_c
    iget v10, v2, Landroidx/paging/V;->b:I

    .line 294
    .line 295
    invoke-virtual {v9}, Landroidx/paging/V;->getSize()I

    .line 296
    .line 297
    .line 298
    move-result v12

    .line 299
    if-le v10, v12, :cond_d

    .line 300
    .line 301
    move v10, v12

    .line 302
    :cond_d
    iget v12, v2, Landroidx/paging/V;->b:I

    .line 303
    .line 304
    iget v13, v2, Landroidx/paging/V;->f:I

    .line 305
    .line 306
    add-int/2addr v13, v12

    .line 307
    invoke-virtual {v9}, Landroidx/paging/V;->getSize()I

    .line 308
    .line 309
    .line 310
    move-result v12

    .line 311
    if-le v13, v12, :cond_e

    .line 312
    .line 313
    move v13, v12

    .line 314
    :cond_e
    sget-object v12, LT4/r;->PLACEHOLDER_TO_ITEM:LT4/r;

    .line 315
    .line 316
    sub-int/2addr v11, v10

    .line 317
    if-lez v11, :cond_f

    .line 318
    .line 319
    invoke-interface {v8, v10, v11, v12}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    :cond_f
    sub-int/2addr v13, v3

    .line 323
    if-lez v13, :cond_10

    .line 324
    .line 325
    invoke-interface {v8, v3, v13, v12}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    :cond_10
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    invoke-virtual {v9}, Landroidx/paging/V;->getSize()I

    .line 333
    .line 334
    .line 335
    move-result v10

    .line 336
    sub-int/2addr v3, v10

    .line 337
    if-lez v3, :cond_11

    .line 338
    .line 339
    invoke-virtual {v9}, Landroidx/paging/V;->getSize()I

    .line 340
    .line 341
    .line 342
    move-result v10

    .line 343
    invoke-interface {v8, v10, v3}, Ld5/b;->a(II)V

    .line 344
    .line 345
    .line 346
    goto :goto_3

    .line 347
    :cond_11
    if-gez v3, :cond_12

    .line 348
    .line 349
    invoke-virtual {v9}, Landroidx/paging/V;->getSize()I

    .line 350
    .line 351
    .line 352
    move-result v10

    .line 353
    add-int/2addr v10, v3

    .line 354
    neg-int v3, v3

    .line 355
    invoke-interface {v8, v10, v3}, Ld5/b;->b(II)V

    .line 356
    .line 357
    .line 358
    :cond_12
    :goto_3
    const-string v3, "other"

    .line 359
    .line 360
    iget-object v8, v1, Landroidx/paging/a;->j:Landroidx/paging/d;

    .line 361
    .line 362
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    iget-object v3, v4, Landroidx/paging/h0;->a:Ljava/util/ArrayList;

    .line 366
    .line 367
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 368
    .line 369
    .line 370
    move-result v4

    .line 371
    const/4 v10, 0x0

    .line 372
    invoke-static {v10, v4}, Lui/j;->n(II)Lui/f;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    const/4 v10, 0x3

    .line 377
    invoke-static {v10, v4}, Lui/j;->m(ILui/f;)Lui/d;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    iget v10, v4, Lui/d;->a:I

    .line 382
    .line 383
    iget v11, v4, Lui/d;->b:I

    .line 384
    .line 385
    iget v4, v4, Lui/d;->c:I

    .line 386
    .line 387
    if-lez v4, :cond_13

    .line 388
    .line 389
    if-le v10, v11, :cond_14

    .line 390
    .line 391
    :cond_13
    if-gez v4, :cond_18

    .line 392
    .line 393
    if-gt v11, v10, :cond_18

    .line 394
    .line 395
    :cond_14
    :goto_4
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v12

    .line 399
    check-cast v12, Ljava/lang/Number;

    .line 400
    .line 401
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 402
    .line 403
    .line 404
    move-result v12

    .line 405
    if-eqz v12, :cond_17

    .line 406
    .line 407
    const/4 v13, 0x1

    .line 408
    if-eq v12, v13, :cond_16

    .line 409
    .line 410
    const/4 v13, 0x2

    .line 411
    if-ne v12, v13, :cond_15

    .line 412
    .line 413
    add-int/lit8 v12, v10, 0x1

    .line 414
    .line 415
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v12

    .line 419
    check-cast v12, Ljava/lang/Number;

    .line 420
    .line 421
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 422
    .line 423
    .line 424
    move-result v12

    .line 425
    add-int/lit8 v13, v10, 0x2

    .line 426
    .line 427
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v13

    .line 431
    check-cast v13, Ljava/lang/Number;

    .line 432
    .line 433
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 434
    .line 435
    .line 436
    move-result v13

    .line 437
    invoke-virtual {v8, v12, v13}, Landroidx/paging/d;->c(II)V

    .line 438
    .line 439
    .line 440
    goto :goto_5

    .line 441
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 442
    .line 443
    const-string v1, "Unexpected recording value"

    .line 444
    .line 445
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    throw v0

    .line 449
    :cond_16
    add-int/lit8 v12, v10, 0x1

    .line 450
    .line 451
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v12

    .line 455
    check-cast v12, Ljava/lang/Number;

    .line 456
    .line 457
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 458
    .line 459
    .line 460
    move-result v12

    .line 461
    add-int/lit8 v13, v10, 0x2

    .line 462
    .line 463
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v13

    .line 467
    check-cast v13, Ljava/lang/Number;

    .line 468
    .line 469
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 470
    .line 471
    .line 472
    move-result v13

    .line 473
    invoke-virtual {v8, v12, v13}, Landroidx/paging/d;->b(II)V

    .line 474
    .line 475
    .line 476
    goto :goto_5

    .line 477
    :cond_17
    add-int/lit8 v12, v10, 0x1

    .line 478
    .line 479
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v12

    .line 483
    check-cast v12, Ljava/lang/Number;

    .line 484
    .line 485
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 486
    .line 487
    .line 488
    move-result v12

    .line 489
    add-int/lit8 v13, v10, 0x2

    .line 490
    .line 491
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v13

    .line 495
    check-cast v13, Ljava/lang/Number;

    .line 496
    .line 497
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 498
    .line 499
    .line 500
    move-result v13

    .line 501
    invoke-virtual {v8, v12, v13}, Landroidx/paging/d;->a(II)V

    .line 502
    .line 503
    .line 504
    :goto_5
    if-eq v10, v11, :cond_18

    .line 505
    .line 506
    add-int/2addr v10, v4

    .line 507
    goto :goto_4

    .line 508
    :cond_18
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v0, v8}, Landroidx/paging/T;->d(Landroidx/paging/T$b;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    if-nez v3, :cond_1e

    .line 519
    .line 520
    if-nez v16, :cond_19

    .line 521
    .line 522
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    const/4 v10, 0x0

    .line 527
    invoke-static {v10, v2}, Lui/j;->n(II)Lui/f;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    invoke-static {v6, v2}, Lui/j;->i(ILui/f;)I

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    :goto_6
    const/4 v10, 0x0

    .line 536
    goto :goto_a

    .line 537
    :cond_19
    iget v3, v9, Landroidx/paging/V;->b:I

    .line 538
    .line 539
    sub-int v3, v6, v3

    .line 540
    .line 541
    iget v4, v9, Landroidx/paging/V;->f:I

    .line 542
    .line 543
    if-ltz v3, :cond_1d

    .line 544
    .line 545
    if-ge v3, v4, :cond_1d

    .line 546
    .line 547
    const/4 v10, 0x0

    .line 548
    :goto_7
    const/16 v4, 0x1e

    .line 549
    .line 550
    if-ge v10, v4, :cond_1d

    .line 551
    .line 552
    div-int/lit8 v4, v10, 0x2

    .line 553
    .line 554
    rem-int/lit8 v8, v10, 0x2

    .line 555
    .line 556
    const/4 v13, -0x1

    .line 557
    const/4 v11, 0x1

    .line 558
    if-ne v8, v11, :cond_1a

    .line 559
    .line 560
    move v8, v13

    .line 561
    goto :goto_8

    .line 562
    :cond_1a
    const/4 v8, 0x1

    .line 563
    :goto_8
    mul-int/2addr v4, v8

    .line 564
    add-int/2addr v4, v3

    .line 565
    if-ltz v4, :cond_1c

    .line 566
    .line 567
    iget v8, v9, Landroidx/paging/V;->f:I

    .line 568
    .line 569
    if-lt v4, v8, :cond_1b

    .line 570
    .line 571
    goto :goto_9

    .line 572
    :cond_1b
    invoke-virtual {v5, v4}, Landroidx/recyclerview/widget/m$d;->a(I)I

    .line 573
    .line 574
    .line 575
    move-result v4

    .line 576
    if-eq v4, v13, :cond_1c

    .line 577
    .line 578
    iget v2, v2, Landroidx/paging/V;->b:I

    .line 579
    .line 580
    add-int/2addr v2, v4

    .line 581
    goto :goto_6

    .line 582
    :cond_1c
    :goto_9
    add-int/lit8 v10, v10, 0x1

    .line 583
    .line 584
    goto :goto_7

    .line 585
    :cond_1d
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 586
    .line 587
    .line 588
    move-result v2

    .line 589
    const/4 v10, 0x0

    .line 590
    invoke-static {v10, v2}, Lui/j;->n(II)Lui/f;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-static {v6, v2}, Lui/j;->i(ILui/f;)I

    .line 595
    .line 596
    .line 597
    move-result v2

    .line 598
    :goto_a
    iget-object v3, v0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 599
    .line 600
    invoke-virtual {v3}, Landroidx/paging/V;->getSize()I

    .line 601
    .line 602
    .line 603
    move-result v3

    .line 604
    const/4 v11, 0x1

    .line 605
    sub-int/2addr v3, v11

    .line 606
    invoke-static {v2, v10, v3}, Lui/j;->h(III)I

    .line 607
    .line 608
    .line 609
    move-result v2

    .line 610
    invoke-virtual {v0, v2}, Landroidx/paging/T;->s(I)V

    .line 611
    .line 612
    .line 613
    :cond_1e
    iget-object v0, v1, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 614
    .line 615
    invoke-virtual {v1, v7, v0}, Landroidx/paging/a;->c(Landroidx/paging/T;Landroidx/paging/T;)V

    .line 616
    .line 617
    .line 618
    return-void

    .line 619
    :cond_1f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 620
    .line 621
    const-string v1, "must be in snapshot state to apply diff"

    .line 622
    .line 623
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    throw v0

    .line 627
    :cond_20
    return-void
.end method
