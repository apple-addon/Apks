.class public final Lp0/q0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1"
    f = "TextFieldSelectionManager.kt"
    l = {
        0x39b,
        0x39b
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lp0/p0;


# direct methods
.method public constructor <init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/p0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp0/q0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp0/q0;->b:Lp0/p0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lp0/q0;

    .line 2
    .line 3
    iget-object p0, p0, Lp0/q0;->b:Lp0/p0;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lp0/q0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp0/q0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/q0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/q0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 45

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    iget v4, v0, Lp0/q0;->a:I

    .line 8
    .line 9
    iget-object v5, v0, Lp0/q0;->b:Lp0/p0;

    .line 10
    .line 11
    if-eqz v4, :cond_2

    .line 12
    .line 13
    if-eq v4, v2, :cond_1

    .line 14
    .line 15
    if-ne v4, v1, :cond_0

    .line 16
    .line 17
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    move-object/from16 v0, p1

    .line 21
    .line 22
    move/from16 v18, v2

    .line 23
    .line 24
    goto/16 :goto_11

    .line 25
    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    move-object/from16 v4, p1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v4, v5, Lp0/p0;->h:Lp1/l0;

    .line 44
    .line 45
    if-eqz v4, :cond_2a

    .line 46
    .line 47
    iput v2, v0, Lp0/q0;->a:I

    .line 48
    .line 49
    invoke-interface {v4}, Lp1/l0;->b()Lp1/j0;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    if-ne v4, v3, :cond_3

    .line 54
    .line 55
    goto/16 :goto_10

    .line 56
    .line 57
    :cond_3
    :goto_0
    check-cast v4, Lp1/j0;

    .line 58
    .line 59
    if-eqz v4, :cond_2a

    .line 60
    .line 61
    iput v1, v0, Lp0/q0;->a:I

    .line 62
    .line 63
    iget-object v0, v4, Lp1/j0;->a:Landroid/content/ClipData;

    .line 64
    .line 65
    const/4 v4, 0x0

    .line 66
    invoke-virtual {v0, v4}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_25

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_25

    .line 77
    .line 78
    instance-of v7, v0, Landroid/text/Spanned;

    .line 79
    .line 80
    if-nez v7, :cond_4

    .line 81
    .line 82
    new-instance v1, Lz1/c;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {v1, v0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    move-object v0, v1

    .line 92
    move/from16 v18, v2

    .line 93
    .line 94
    goto/16 :goto_f

    .line 95
    .line 96
    :cond_4
    move-object v7, v0

    .line 97
    check-cast v7, Landroid/text/Spanned;

    .line 98
    .line 99
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    const-class v9, Landroid/text/Annotation;

    .line 104
    .line 105
    invoke-interface {v7, v4, v8, v9}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    check-cast v8, [Landroid/text/Annotation;

    .line 110
    .line 111
    new-instance v9, Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v10, "<this>"

    .line 117
    .line 118
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    array-length v10, v8

    .line 122
    sub-int/2addr v10, v2

    .line 123
    if-ltz v10, :cond_22

    .line 124
    .line 125
    move v11, v4

    .line 126
    :goto_1
    aget-object v12, v8, v11

    .line 127
    .line 128
    invoke-virtual {v12}, Landroid/text/Annotation;->getKey()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    const-string v14, "androidx.compose.text.SpanStyle"

    .line 133
    .line 134
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    if-nez v13, :cond_5

    .line 139
    .line 140
    move/from16 v17, v1

    .line 141
    .line 142
    move/from16 v18, v2

    .line 143
    .line 144
    move/from16 p0, v4

    .line 145
    .line 146
    move-object v4, v0

    .line 147
    goto/16 :goto_d

    .line 148
    .line 149
    :cond_5
    invoke-interface {v7, v12}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    invoke-interface {v7, v12}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    new-instance v15, LR/b;

    .line 158
    .line 159
    invoke-virtual {v12}, Landroid/text/Annotation;->getValue()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    invoke-direct {v15, v12}, LR/b;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    sget-wide v16, LV0/y;->i:J

    .line 167
    .line 168
    sget-wide v18, LO1/p;->c:J

    .line 169
    .line 170
    move-wide/from16 v21, v16

    .line 171
    .line 172
    move-wide/from16 v35, v21

    .line 173
    .line 174
    move-wide/from16 v23, v18

    .line 175
    .line 176
    move-wide/from16 v30, v23

    .line 177
    .line 178
    const/16 v25, 0x0

    .line 179
    .line 180
    const/16 v26, 0x0

    .line 181
    .line 182
    const/16 v27, 0x0

    .line 183
    .line 184
    const/16 v29, 0x0

    .line 185
    .line 186
    const/16 v32, 0x0

    .line 187
    .line 188
    const/16 v33, 0x0

    .line 189
    .line 190
    const/16 v37, 0x0

    .line 191
    .line 192
    const/16 v38, 0x0

    .line 193
    .line 194
    :goto_2
    iget-object v12, v15, LR/b;->a:Landroid/os/Parcel;

    .line 195
    .line 196
    move/from16 p0, v4

    .line 197
    .line 198
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    if-le v4, v2, :cond_6

    .line 203
    .line 204
    invoke-virtual {v12}, Landroid/os/Parcel;->readByte()B

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    const/16 v6, 0x8

    .line 209
    .line 210
    if-ne v4, v2, :cond_7

    .line 211
    .line 212
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    if-lt v4, v6, :cond_6

    .line 217
    .line 218
    invoke-virtual {v15}, LR/b;->a()J

    .line 219
    .line 220
    .line 221
    move-result-wide v21

    .line 222
    :goto_3
    move/from16 v4, p0

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_6
    move-object v4, v0

    .line 226
    move/from16 v17, v1

    .line 227
    .line 228
    move/from16 v18, v2

    .line 229
    .line 230
    goto/16 :goto_c

    .line 231
    .line 232
    :cond_7
    const/4 v6, 0x5

    .line 233
    if-ne v4, v1, :cond_8

    .line 234
    .line 235
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    if-lt v4, v6, :cond_6

    .line 240
    .line 241
    invoke-virtual {v15}, LR/b;->b()J

    .line 242
    .line 243
    .line 244
    move-result-wide v23

    .line 245
    goto :goto_3

    .line 246
    :cond_8
    const/4 v1, 0x3

    .line 247
    const/4 v6, 0x4

    .line 248
    if-ne v4, v1, :cond_a

    .line 249
    .line 250
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-lt v1, v6, :cond_9

    .line 255
    .line 256
    new-instance v1, LD1/p;

    .line 257
    .line 258
    invoke-virtual {v12}, Landroid/os/Parcel;->readInt()I

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    invoke-direct {v1, v4}, LD1/p;-><init>(I)V

    .line 263
    .line 264
    .line 265
    move/from16 v4, p0

    .line 266
    .line 267
    move-object/from16 v25, v1

    .line 268
    .line 269
    :goto_4
    const/4 v1, 0x2

    .line 270
    goto :goto_2

    .line 271
    :cond_9
    move-object v4, v0

    .line 272
    move/from16 v18, v2

    .line 273
    .line 274
    const/16 v17, 0x2

    .line 275
    .line 276
    goto/16 :goto_c

    .line 277
    .line 278
    :cond_a
    if-ne v4, v6, :cond_d

    .line 279
    .line 280
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-lt v1, v2, :cond_9

    .line 285
    .line 286
    invoke-virtual {v12}, Landroid/os/Parcel;->readByte()B

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-nez v1, :cond_c

    .line 291
    .line 292
    :cond_b
    move/from16 v1, p0

    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_c
    if-ne v1, v2, :cond_b

    .line 296
    .line 297
    move v1, v2

    .line 298
    :goto_5
    new-instance v4, LD1/n;

    .line 299
    .line 300
    invoke-direct {v4, v1}, LD1/n;-><init>(I)V

    .line 301
    .line 302
    .line 303
    const/4 v1, 0x2

    .line 304
    move-object/from16 v26, v4

    .line 305
    .line 306
    goto :goto_3

    .line 307
    :cond_d
    const/4 v6, 0x5

    .line 308
    if-ne v4, v6, :cond_12

    .line 309
    .line 310
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-lt v4, v2, :cond_9

    .line 315
    .line 316
    invoke-virtual {v12}, Landroid/os/Parcel;->readByte()B

    .line 317
    .line 318
    .line 319
    move-result v4

    .line 320
    if-nez v4, :cond_f

    .line 321
    .line 322
    :cond_e
    move/from16 v1, p0

    .line 323
    .line 324
    goto :goto_6

    .line 325
    :cond_f
    if-ne v4, v2, :cond_10

    .line 326
    .line 327
    const v1, 0xffff

    .line 328
    .line 329
    .line 330
    goto :goto_6

    .line 331
    :cond_10
    if-ne v4, v1, :cond_11

    .line 332
    .line 333
    const/4 v1, 0x2

    .line 334
    goto :goto_6

    .line 335
    :cond_11
    const/4 v1, 0x2

    .line 336
    if-ne v4, v1, :cond_e

    .line 337
    .line 338
    move v1, v2

    .line 339
    :goto_6
    new-instance v4, LD1/o;

    .line 340
    .line 341
    invoke-direct {v4, v1}, LD1/o;-><init>(I)V

    .line 342
    .line 343
    .line 344
    const/4 v1, 0x2

    .line 345
    move-object/from16 v27, v4

    .line 346
    .line 347
    goto :goto_3

    .line 348
    :cond_12
    const/4 v1, 0x6

    .line 349
    if-ne v4, v1, :cond_13

    .line 350
    .line 351
    invoke-virtual {v12}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v29

    .line 355
    :goto_7
    const/4 v1, 0x2

    .line 356
    goto/16 :goto_3

    .line 357
    .line 358
    :cond_13
    const/4 v1, 0x7

    .line 359
    if-ne v4, v1, :cond_14

    .line 360
    .line 361
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    const/4 v6, 0x5

    .line 366
    if-lt v1, v6, :cond_9

    .line 367
    .line 368
    invoke-virtual {v15}, LR/b;->b()J

    .line 369
    .line 370
    .line 371
    move-result-wide v30

    .line 372
    goto :goto_7

    .line 373
    :cond_14
    const/16 v1, 0x8

    .line 374
    .line 375
    if-ne v4, v1, :cond_15

    .line 376
    .line 377
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    const/4 v4, 0x4

    .line 382
    if-lt v1, v4, :cond_9

    .line 383
    .line 384
    invoke-virtual {v12}, Landroid/os/Parcel;->readFloat()F

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    new-instance v4, LK1/a;

    .line 389
    .line 390
    invoke-direct {v4, v1}, LK1/a;-><init>(F)V

    .line 391
    .line 392
    .line 393
    const/4 v1, 0x2

    .line 394
    move-object/from16 v32, v4

    .line 395
    .line 396
    goto/16 :goto_3

    .line 397
    .line 398
    :cond_15
    const/16 v1, 0x9

    .line 399
    .line 400
    if-ne v4, v1, :cond_16

    .line 401
    .line 402
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    const/16 v4, 0x8

    .line 407
    .line 408
    if-lt v1, v4, :cond_9

    .line 409
    .line 410
    new-instance v1, LK1/l;

    .line 411
    .line 412
    invoke-virtual {v12}, Landroid/os/Parcel;->readFloat()F

    .line 413
    .line 414
    .line 415
    move-result v4

    .line 416
    invoke-virtual {v12}, Landroid/os/Parcel;->readFloat()F

    .line 417
    .line 418
    .line 419
    move-result v6

    .line 420
    invoke-direct {v1, v4, v6}, LK1/l;-><init>(FF)V

    .line 421
    .line 422
    .line 423
    move/from16 v4, p0

    .line 424
    .line 425
    move-object/from16 v33, v1

    .line 426
    .line 427
    goto/16 :goto_4

    .line 428
    .line 429
    :cond_16
    const/16 v1, 0xa

    .line 430
    .line 431
    if-ne v4, v1, :cond_17

    .line 432
    .line 433
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    const/16 v4, 0x8

    .line 438
    .line 439
    if-lt v1, v4, :cond_9

    .line 440
    .line 441
    invoke-virtual {v15}, LR/b;->a()J

    .line 442
    .line 443
    .line 444
    move-result-wide v35

    .line 445
    goto :goto_7

    .line 446
    :cond_17
    const/16 v1, 0xb

    .line 447
    .line 448
    if-ne v4, v1, :cond_21

    .line 449
    .line 450
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    const/4 v4, 0x4

    .line 455
    if-lt v1, v4, :cond_1f

    .line 456
    .line 457
    invoke-virtual {v12}, Landroid/os/Parcel;->readInt()I

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    const/16 v17, 0x2

    .line 462
    .line 463
    and-int/lit8 v4, v1, 0x2

    .line 464
    .line 465
    if-eqz v4, :cond_18

    .line 466
    .line 467
    move v4, v2

    .line 468
    goto :goto_8

    .line 469
    :cond_18
    move/from16 v4, p0

    .line 470
    .line 471
    :goto_8
    and-int/2addr v1, v2

    .line 472
    if-eqz v1, :cond_19

    .line 473
    .line 474
    move v1, v2

    .line 475
    goto :goto_9

    .line 476
    :cond_19
    move/from16 v1, p0

    .line 477
    .line 478
    :goto_9
    sget-object v6, LK1/i;->d:LK1/i;

    .line 479
    .line 480
    sget-object v12, LK1/i;->c:LK1/i;

    .line 481
    .line 482
    if-eqz v4, :cond_1b

    .line 483
    .line 484
    if-eqz v1, :cond_1b

    .line 485
    .line 486
    filled-new-array {v6, v12}, [LK1/i;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    invoke-static/range {p0 .. p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    move-object v6, v1

    .line 499
    check-cast v6, Ljava/util/Collection;

    .line 500
    .line 501
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 502
    .line 503
    .line 504
    move-result v6

    .line 505
    move/from16 v12, p0

    .line 506
    .line 507
    :goto_a
    if-ge v12, v6, :cond_1a

    .line 508
    .line 509
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v16

    .line 513
    move/from16 v18, v2

    .line 514
    .line 515
    move-object/from16 v2, v16

    .line 516
    .line 517
    check-cast v2, LK1/i;

    .line 518
    .line 519
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    iget v2, v2, LK1/i;->a:I

    .line 524
    .line 525
    or-int/2addr v2, v4

    .line 526
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 527
    .line 528
    .line 529
    move-result-object v4

    .line 530
    add-int/lit8 v12, v12, 0x1

    .line 531
    .line 532
    move/from16 v2, v18

    .line 533
    .line 534
    goto :goto_a

    .line 535
    :cond_1a
    move/from16 v18, v2

    .line 536
    .line 537
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 538
    .line 539
    .line 540
    move-result v1

    .line 541
    new-instance v2, LK1/i;

    .line 542
    .line 543
    invoke-direct {v2, v1}, LK1/i;-><init>(I)V

    .line 544
    .line 545
    .line 546
    move-object/from16 v37, v2

    .line 547
    .line 548
    goto :goto_b

    .line 549
    :cond_1b
    move/from16 v18, v2

    .line 550
    .line 551
    if-eqz v4, :cond_1c

    .line 552
    .line 553
    move-object/from16 v37, v6

    .line 554
    .line 555
    goto :goto_b

    .line 556
    :cond_1c
    if-eqz v1, :cond_1d

    .line 557
    .line 558
    move-object/from16 v37, v12

    .line 559
    .line 560
    goto :goto_b

    .line 561
    :cond_1d
    sget-object v1, LK1/i;->b:LK1/i;

    .line 562
    .line 563
    move-object/from16 v37, v1

    .line 564
    .line 565
    :cond_1e
    :goto_b
    move/from16 v4, p0

    .line 566
    .line 567
    move/from16 v1, v17

    .line 568
    .line 569
    move/from16 v2, v18

    .line 570
    .line 571
    goto/16 :goto_2

    .line 572
    .line 573
    :cond_1f
    move/from16 v18, v2

    .line 574
    .line 575
    const/16 v17, 0x2

    .line 576
    .line 577
    :cond_20
    move-object v4, v0

    .line 578
    goto :goto_c

    .line 579
    :cond_21
    move/from16 v18, v2

    .line 580
    .line 581
    const/16 v17, 0x2

    .line 582
    .line 583
    const/16 v1, 0xc

    .line 584
    .line 585
    if-ne v4, v1, :cond_1e

    .line 586
    .line 587
    invoke-virtual {v12}, Landroid/os/Parcel;->dataAvail()I

    .line 588
    .line 589
    .line 590
    move-result v1

    .line 591
    const/16 v2, 0x14

    .line 592
    .line 593
    if-lt v1, v2, :cond_20

    .line 594
    .line 595
    new-instance v39, LV0/e0;

    .line 596
    .line 597
    invoke-virtual {v15}, LR/b;->a()J

    .line 598
    .line 599
    .line 600
    move-result-wide v40

    .line 601
    invoke-virtual {v12}, Landroid/os/Parcel;->readFloat()F

    .line 602
    .line 603
    .line 604
    move-result v1

    .line 605
    invoke-virtual {v12}, Landroid/os/Parcel;->readFloat()F

    .line 606
    .line 607
    .line 608
    move-result v2

    .line 609
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    move-object v4, v0

    .line 614
    int-to-long v0, v1

    .line 615
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 616
    .line 617
    .line 618
    move-result v2

    .line 619
    move-wide/from16 v19, v0

    .line 620
    .line 621
    int-to-long v0, v2

    .line 622
    const/16 v2, 0x20

    .line 623
    .line 624
    shl-long v19, v19, v2

    .line 625
    .line 626
    const-wide v42, 0xffffffffL

    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    and-long v0, v0, v42

    .line 632
    .line 633
    or-long v42, v19, v0

    .line 634
    .line 635
    invoke-virtual {v12}, Landroid/os/Parcel;->readFloat()F

    .line 636
    .line 637
    .line 638
    move-result v44

    .line 639
    invoke-direct/range {v39 .. v44}, LV0/e0;-><init>(JJF)V

    .line 640
    .line 641
    .line 642
    move-object v0, v4

    .line 643
    move/from16 v1, v17

    .line 644
    .line 645
    move/from16 v2, v18

    .line 646
    .line 647
    move-object/from16 v38, v39

    .line 648
    .line 649
    goto/16 :goto_3

    .line 650
    .line 651
    :goto_c
    new-instance v20, Lz1/L;

    .line 652
    .line 653
    const/16 v34, 0x0

    .line 654
    .line 655
    const v39, 0xc000

    .line 656
    .line 657
    .line 658
    const/16 v28, 0x0

    .line 659
    .line 660
    invoke-direct/range {v20 .. v39}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 661
    .line 662
    .line 663
    move-object/from16 v0, v20

    .line 664
    .line 665
    new-instance v1, Lz1/c$d;

    .line 666
    .line 667
    invoke-direct {v1, v13, v14, v0}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 671
    .line 672
    .line 673
    :goto_d
    if-eq v11, v10, :cond_23

    .line 674
    .line 675
    add-int/lit8 v11, v11, 0x1

    .line 676
    .line 677
    move-object v0, v4

    .line 678
    move/from16 v1, v17

    .line 679
    .line 680
    move/from16 v2, v18

    .line 681
    .line 682
    move/from16 v4, p0

    .line 683
    .line 684
    goto/16 :goto_1

    .line 685
    .line 686
    :cond_22
    move-object v4, v0

    .line 687
    move/from16 v18, v2

    .line 688
    .line 689
    :cond_23
    new-instance v0, Lz1/c;

    .line 690
    .line 691
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 692
    .line 693
    .line 694
    move-result-object v1

    .line 695
    sget-object v2, Lz1/e;->a:Lz1/c;

    .line 696
    .line 697
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    if-eqz v2, :cond_24

    .line 702
    .line 703
    const/4 v6, 0x0

    .line 704
    goto :goto_e

    .line 705
    :cond_24
    move-object v6, v9

    .line 706
    :goto_e
    invoke-direct {v0, v6, v1}, Lz1/c;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 707
    .line 708
    .line 709
    goto :goto_f

    .line 710
    :cond_25
    move/from16 v18, v2

    .line 711
    .line 712
    const/4 v0, 0x0

    .line 713
    :goto_f
    if-ne v0, v3, :cond_26

    .line 714
    .line 715
    :goto_10
    return-object v3

    .line 716
    :cond_26
    :goto_11
    check-cast v0, Lz1/c;

    .line 717
    .line 718
    if-nez v0, :cond_27

    .line 719
    .line 720
    goto :goto_13

    .line 721
    :cond_27
    invoke-virtual {v5}, Lp0/p0;->j()Z

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    if-nez v1, :cond_28

    .line 726
    .line 727
    goto :goto_12

    .line 728
    :cond_28
    invoke-virtual {v5}, Lp0/p0;->n()LE1/L;

    .line 729
    .line 730
    .line 731
    move-result-object v1

    .line 732
    invoke-virtual {v5}, Lp0/p0;->n()LE1/L;

    .line 733
    .line 734
    .line 735
    move-result-object v2

    .line 736
    iget-object v2, v2, LE1/L;->a:Lz1/c;

    .line 737
    .line 738
    iget-object v2, v2, Lz1/c;->b:Ljava/lang/String;

    .line 739
    .line 740
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 741
    .line 742
    .line 743
    move-result v2

    .line 744
    invoke-static {v1, v2}, LE1/M;->j(LE1/L;I)Lz1/c;

    .line 745
    .line 746
    .line 747
    move-result-object v1

    .line 748
    new-instance v2, Lz1/c$b;

    .line 749
    .line 750
    invoke-direct {v2, v1}, Lz1/c$b;-><init>(Lz1/c;)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v2, v0}, Lz1/c$b;->d(Lz1/c;)V

    .line 754
    .line 755
    .line 756
    invoke-virtual {v2}, Lz1/c$b;->i()Lz1/c;

    .line 757
    .line 758
    .line 759
    move-result-object v1

    .line 760
    invoke-virtual {v5}, Lp0/p0;->n()LE1/L;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    invoke-virtual {v5}, Lp0/p0;->n()LE1/L;

    .line 765
    .line 766
    .line 767
    move-result-object v3

    .line 768
    iget-object v3, v3, LE1/L;->a:Lz1/c;

    .line 769
    .line 770
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 771
    .line 772
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 773
    .line 774
    .line 775
    move-result v3

    .line 776
    invoke-static {v2, v3}, LE1/M;->i(LE1/L;I)Lz1/c;

    .line 777
    .line 778
    .line 779
    move-result-object v2

    .line 780
    new-instance v3, Lz1/c$b;

    .line 781
    .line 782
    invoke-direct {v3, v1}, Lz1/c$b;-><init>(Lz1/c;)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v3, v2}, Lz1/c$b;->d(Lz1/c;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v3}, Lz1/c$b;->i()Lz1/c;

    .line 789
    .line 790
    .line 791
    move-result-object v1

    .line 792
    invoke-virtual {v5}, Lp0/p0;->n()LE1/L;

    .line 793
    .line 794
    .line 795
    move-result-object v2

    .line 796
    iget-wide v2, v2, LE1/L;->b:J

    .line 797
    .line 798
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 799
    .line 800
    .line 801
    move-result v2

    .line 802
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 803
    .line 804
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 805
    .line 806
    .line 807
    move-result v0

    .line 808
    add-int/2addr v0, v2

    .line 809
    invoke-static {v0, v0}, LNj/u0;->d(II)J

    .line 810
    .line 811
    .line 812
    move-result-wide v2

    .line 813
    invoke-static {v1, v2, v3}, Lp0/p0;->e(Lz1/c;J)LE1/L;

    .line 814
    .line 815
    .line 816
    move-result-object v0

    .line 817
    iget-object v1, v5, Lp0/p0;->c:Loi/l;

    .line 818
    .line 819
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    sget-object v0, Lb0/G0;->None:Lb0/G0;

    .line 823
    .line 824
    invoke-virtual {v5, v0}, Lp0/p0;->q(Lb0/G0;)V

    .line 825
    .line 826
    .line 827
    iget-object v0, v5, Lp0/p0;->a:Lb0/Z1;

    .line 828
    .line 829
    if-eqz v0, :cond_29

    .line 830
    .line 831
    move/from16 v1, v18

    .line 832
    .line 833
    iput-boolean v1, v0, Lb0/Z1;->f:Z

    .line 834
    .line 835
    :cond_29
    :goto_12
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 836
    .line 837
    return-object v0

    .line 838
    :cond_2a
    :goto_13
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 839
    .line 840
    return-object v0
.end method
