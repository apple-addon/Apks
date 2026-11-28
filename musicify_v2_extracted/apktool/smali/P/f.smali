.class public final LP/f;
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
        "LP/a<",
        "Ljava/lang/Float;",
        "LI/o;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1"
    f = "SnapFlingBehavior.kt"
    l = {
        0x86,
        0x96
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/C;

.field public b:I

.field public final synthetic c:LP/i;

.field public final synthetic d:F

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LO/i1$a;


# direct methods
.method public constructor <init>(LP/i;FLoi/l;LO/i1$a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP/f;->c:LP/i;

    .line 2
    .line 3
    iput p2, p0, LP/f;->d:F

    .line 4
    .line 5
    iput-object p3, p0, LP/f;->e:Loi/l;

    .line 6
    .line 7
    iput-object p4, p0, LP/f;->f:LO/i1$a;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LP/f;

    .line 2
    .line 3
    iget-object v1, p0, LP/f;->c:LP/i;

    .line 4
    .line 5
    iget v2, p0, LP/f;->d:F

    .line 6
    .line 7
    iget-object v3, p0, LP/f;->e:Loi/l;

    .line 8
    .line 9
    iget-object v4, p0, LP/f;->f:LO/i1$a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LP/f;-><init>(LP/i;FLoi/l;LO/i1$a;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LP/f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LP/f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LP/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v5, LP/f;->b:I

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v9, 0x2

    .line 11
    iget-object v10, v5, LP/f;->e:Loi/l;

    .line 12
    .line 13
    iget-object v11, v5, LP/f;->c:LP/i;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    if-ne v0, v9, :cond_0

    .line 20
    .line 21
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    iget-object v0, v5, LP/f;->a:Lkotlin/jvm/internal/C;

    .line 34
    .line 35
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move/from16 v16, v8

    .line 39
    .line 40
    move-object v8, v0

    .line 41
    move-object/from16 v0, p1

    .line 42
    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, v11, LP/i;->b:LI/y;

    .line 49
    .line 50
    iget v2, v5, LP/f;->d:F

    .line 51
    .line 52
    invoke-static {v0, v8, v2}, LR6/b;->e(LI/y;FF)F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iget-object v3, v11, LP/i;->a:LP/c;

    .line 57
    .line 58
    iget-object v4, v3, LP/c;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v4, LX/d;

    .line 61
    .line 62
    invoke-virtual {v4}, LX/U;->p()I

    .line 63
    .line 64
    .line 65
    move-result v12

    .line 66
    iget-object v13, v4, LX/U;->p:Lz0/C0;

    .line 67
    .line 68
    invoke-virtual {v13}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v13

    .line 72
    check-cast v13, LX/J;

    .line 73
    .line 74
    iget v13, v13, LX/J;->c:I

    .line 75
    .line 76
    add-int/2addr v13, v12

    .line 77
    if-nez v13, :cond_3

    .line 78
    .line 79
    move/from16 v19, v2

    .line 80
    .line 81
    move v0, v8

    .line 82
    move/from16 v16, v0

    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_3
    cmpg-float v12, v2, v8

    .line 87
    .line 88
    if-gez v12, :cond_4

    .line 89
    .line 90
    iget v12, v4, LX/U;->e:I

    .line 91
    .line 92
    add-int/2addr v12, v1

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    iget v12, v4, LX/U;->e:I

    .line 95
    .line 96
    :goto_0
    int-to-float v14, v13

    .line 97
    div-float/2addr v0, v14

    .line 98
    float-to-int v0, v0

    .line 99
    add-int/2addr v0, v12

    .line 100
    invoke-virtual {v4}, LX/d;->o()I

    .line 101
    .line 102
    .line 103
    move-result v14

    .line 104
    invoke-static {v0, v6, v14}, Lui/j;->h(III)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    invoke-virtual {v4}, LX/U;->p()I

    .line 109
    .line 110
    .line 111
    iget-object v14, v4, LX/U;->p:Lz0/C0;

    .line 112
    .line 113
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v14

    .line 117
    check-cast v14, LX/J;

    .line 118
    .line 119
    iget v14, v14, LX/J;->c:I

    .line 120
    .line 121
    iget-object v3, v3, LP/c;->c:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v3, LX/O;

    .line 124
    .line 125
    int-to-long v14, v12

    .line 126
    iget v3, v3, LX/O;->a:I

    .line 127
    .line 128
    move/from16 v16, v8

    .line 129
    .line 130
    int-to-long v8, v3

    .line 131
    sub-long v17, v14, v8

    .line 132
    .line 133
    const-wide/16 v19, 0x0

    .line 134
    .line 135
    cmp-long v3, v17, v19

    .line 136
    .line 137
    if-gez v3, :cond_5

    .line 138
    .line 139
    move-wide/from16 v21, v19

    .line 140
    .line 141
    move/from16 v19, v2

    .line 142
    .line 143
    move-wide/from16 v1, v21

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_5
    move/from16 v19, v2

    .line 147
    .line 148
    move-wide/from16 v1, v17

    .line 149
    .line 150
    :goto_1
    long-to-int v1, v1

    .line 151
    add-long/2addr v14, v8

    .line 152
    const-wide/32 v8, 0x7fffffff

    .line 153
    .line 154
    .line 155
    cmp-long v2, v14, v8

    .line 156
    .line 157
    if-lez v2, :cond_6

    .line 158
    .line 159
    move-wide v14, v8

    .line 160
    :cond_6
    long-to-int v2, v14

    .line 161
    invoke-static {v0, v1, v2}, Lui/j;->h(III)I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    invoke-virtual {v4}, LX/d;->o()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-static {v0, v6, v1}, Lui/j;->h(III)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    sub-int/2addr v0, v12

    .line 174
    mul-int/2addr v0, v13

    .line 175
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    sub-int/2addr v0, v13

    .line 180
    if-gez v0, :cond_7

    .line 181
    .line 182
    move v0, v6

    .line 183
    :cond_7
    if-nez v0, :cond_8

    .line 184
    .line 185
    int-to-float v0, v0

    .line 186
    goto :goto_2

    .line 187
    :cond_8
    int-to-float v0, v0

    .line 188
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->signum(F)F

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    mul-float/2addr v0, v1

    .line 193
    :goto_2
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_9

    .line 198
    .line 199
    const-string v1, "calculateApproachOffset returned NaN. Please use a valid value."

    .line 200
    .line 201
    invoke-static {v1}, LR/d;->c(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :cond_9
    new-instance v8, Lkotlin/jvm/internal/C;

    .line 205
    .line 206
    invoke-direct {v8}, Lkotlin/jvm/internal/C;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->signum(F)F

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    mul-float/2addr v1, v0

    .line 218
    iput v1, v8, Lkotlin/jvm/internal/C;->a:F

    .line 219
    .line 220
    new-instance v0, Ljava/lang/Float;

    .line 221
    .line 222
    invoke-direct {v0, v1}, Ljava/lang/Float;-><init>(F)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v10, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    iget v2, v8, Lkotlin/jvm/internal/C;->a:F

    .line 229
    .line 230
    new-instance v4, LK/a;

    .line 231
    .line 232
    const/4 v0, 0x1

    .line 233
    invoke-direct {v4, v8, v0, v10}, LK/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    iput-object v8, v5, LP/f;->a:Lkotlin/jvm/internal/C;

    .line 237
    .line 238
    const/4 v3, 0x1

    .line 239
    iput v3, v5, LP/f;->b:I

    .line 240
    .line 241
    iget-object v1, v5, LP/f;->f:LO/i1$a;

    .line 242
    .line 243
    iget v3, v5, LP/f;->d:F

    .line 244
    .line 245
    iget-object v0, v5, LP/f;->c:LP/i;

    .line 246
    .line 247
    invoke-static/range {v0 .. v5}, LP/i;->c(LP/i;LO/i1$a;FFLK/a;Lgi/c;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    if-ne v0, v7, :cond_a

    .line 252
    .line 253
    goto/16 :goto_8

    .line 254
    .line 255
    :cond_a
    :goto_3
    check-cast v0, LI/n;

    .line 256
    .line 257
    iget-object v1, v11, LP/i;->a:LP/c;

    .line 258
    .line 259
    invoke-virtual {v0}, LI/n;->d()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    check-cast v2, Ljava/lang/Number;

    .line 264
    .line 265
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    iget-object v3, v1, LP/c;->a:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v3, LX/d;

    .line 272
    .line 273
    invoke-virtual {v3}, LX/U;->n()LX/B;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    invoke-interface {v4}, LX/B;->l()LP/o;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v3}, LX/U;->n()LX/B;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    invoke-interface {v9}, LX/B;->i()Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object v9

    .line 289
    move-object v12, v9

    .line 290
    check-cast v12, Ljava/util/Collection;

    .line 291
    .line 292
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 293
    .line 294
    .line 295
    move-result v12

    .line 296
    move v15, v6

    .line 297
    const/high16 v17, -0x800000    # Float.NEGATIVE_INFINITY

    .line 298
    .line 299
    const/high16 v18, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 300
    .line 301
    :goto_4
    if-ge v15, v12, :cond_d

    .line 302
    .line 303
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v19

    .line 307
    check-cast v19, LX/m;

    .line 308
    .line 309
    invoke-virtual {v3}, LX/U;->n()LX/B;

    .line 310
    .line 311
    .line 312
    move-result-object v20

    .line 313
    invoke-static/range {v20 .. v20}, Lcom/apple/android/music/library3/N0;->g(LX/B;)I

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3}, LX/U;->n()LX/B;

    .line 317
    .line 318
    .line 319
    move-result-object v20

    .line 320
    invoke-interface/range {v20 .. v20}, LX/B;->d()I

    .line 321
    .line 322
    .line 323
    invoke-virtual {v3}, LX/U;->n()LX/B;

    .line 324
    .line 325
    .line 326
    move-result-object v20

    .line 327
    invoke-interface/range {v20 .. v20}, LX/B;->f()I

    .line 328
    .line 329
    .line 330
    invoke-virtual {v3}, LX/U;->n()LX/B;

    .line 331
    .line 332
    .line 333
    move-result-object v20

    .line 334
    invoke-interface/range {v20 .. v20}, LX/B;->h()I

    .line 335
    .line 336
    .line 337
    const/high16 p1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 338
    .line 339
    invoke-interface/range {v19 .. v19}, LX/m;->a()I

    .line 340
    .line 341
    .line 342
    move-result v13

    .line 343
    invoke-virtual {v3}, LX/d;->o()I

    .line 344
    .line 345
    .line 346
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    const/high16 v19, -0x800000    # Float.NEGATIVE_INFINITY

    .line 350
    .line 351
    int-to-float v14, v6

    .line 352
    int-to-float v13, v13

    .line 353
    sub-float/2addr v13, v14

    .line 354
    cmpg-float v14, v13, v16

    .line 355
    .line 356
    if-gtz v14, :cond_b

    .line 357
    .line 358
    cmpl-float v14, v13, v17

    .line 359
    .line 360
    if-lez v14, :cond_b

    .line 361
    .line 362
    move/from16 v17, v13

    .line 363
    .line 364
    :cond_b
    cmpl-float v14, v13, v16

    .line 365
    .line 366
    if-ltz v14, :cond_c

    .line 367
    .line 368
    cmpg-float v14, v13, v18

    .line 369
    .line 370
    if-gez v14, :cond_c

    .line 371
    .line 372
    move/from16 v18, v13

    .line 373
    .line 374
    :cond_c
    add-int/lit8 v15, v15, 0x1

    .line 375
    .line 376
    goto :goto_4

    .line 377
    :cond_d
    const/high16 p1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 378
    .line 379
    const/high16 v19, -0x800000    # Float.NEGATIVE_INFINITY

    .line 380
    .line 381
    cmpg-float v4, v17, v19

    .line 382
    .line 383
    if-nez v4, :cond_e

    .line 384
    .line 385
    move/from16 v17, v18

    .line 386
    .line 387
    :cond_e
    cmpg-float v4, v18, p1

    .line 388
    .line 389
    if-nez v4, :cond_f

    .line 390
    .line 391
    move/from16 v18, v17

    .line 392
    .line 393
    :cond_f
    invoke-virtual {v3}, LX/U;->d()Z

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    if-nez v4, :cond_11

    .line 398
    .line 399
    invoke-static {v3, v2}, LGj/f;->l(LX/d;F)Z

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    if-eqz v4, :cond_10

    .line 404
    .line 405
    move/from16 v17, v16

    .line 406
    .line 407
    move/from16 v18, v17

    .line 408
    .line 409
    goto :goto_5

    .line 410
    :cond_10
    move/from16 v18, v16

    .line 411
    .line 412
    :cond_11
    :goto_5
    invoke-virtual {v3}, LX/U;->c()Z

    .line 413
    .line 414
    .line 415
    move-result v4

    .line 416
    if-nez v4, :cond_12

    .line 417
    .line 418
    invoke-static {v3, v2}, LGj/f;->l(LX/d;F)Z

    .line 419
    .line 420
    .line 421
    move-result v3

    .line 422
    move/from16 v17, v16

    .line 423
    .line 424
    if-nez v3, :cond_12

    .line 425
    .line 426
    move/from16 v18, v17

    .line 427
    .line 428
    :cond_12
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    new-instance v6, Lkotlin/Pair;

    .line 437
    .line 438
    invoke-direct {v6, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v6}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    check-cast v3, Ljava/lang/Number;

    .line 446
    .line 447
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 448
    .line 449
    .line 450
    move-result v3

    .line 451
    invoke-virtual {v6}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v4

    .line 455
    check-cast v4, Ljava/lang/Number;

    .line 456
    .line 457
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 458
    .line 459
    .line 460
    move-result v4

    .line 461
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 466
    .line 467
    .line 468
    move-result-object v6

    .line 469
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 470
    .line 471
    .line 472
    move-result-object v9

    .line 473
    iget-object v1, v1, LP/c;->b:Ljava/lang/Object;

    .line 474
    .line 475
    check-cast v1, LX/r;

    .line 476
    .line 477
    invoke-virtual {v1, v2, v6, v9}, LX/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    check-cast v1, Ljava/lang/Number;

    .line 482
    .line 483
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 484
    .line 485
    .line 486
    move-result v1

    .line 487
    cmpg-float v2, v1, v3

    .line 488
    .line 489
    if-nez v2, :cond_13

    .line 490
    .line 491
    goto :goto_6

    .line 492
    :cond_13
    cmpg-float v2, v1, v4

    .line 493
    .line 494
    if-nez v2, :cond_14

    .line 495
    .line 496
    goto :goto_6

    .line 497
    :cond_14
    cmpg-float v2, v1, v16

    .line 498
    .line 499
    if-nez v2, :cond_15

    .line 500
    .line 501
    goto :goto_6

    .line 502
    :cond_15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 503
    .line 504
    const-string v6, "Final Snapping Offset Should Be one of "

    .line 505
    .line 506
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    const-string v3, ", "

    .line 513
    .line 514
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    const-string v3, " or 0.0"

    .line 521
    .line 522
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    invoke-static {v2}, LR/d;->c(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    :goto_6
    cmpg-float v2, v1, p1

    .line 533
    .line 534
    if-nez v2, :cond_16

    .line 535
    .line 536
    goto :goto_7

    .line 537
    :cond_16
    cmpg-float v2, v1, v19

    .line 538
    .line 539
    if-nez v2, :cond_17

    .line 540
    .line 541
    :goto_7
    move/from16 v1, v16

    .line 542
    .line 543
    :cond_17
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 544
    .line 545
    .line 546
    move-result v2

    .line 547
    if-eqz v2, :cond_18

    .line 548
    .line 549
    const-string v2, "calculateSnapOffset returned NaN. Please use a valid value."

    .line 550
    .line 551
    invoke-static {v2}, LR/d;->c(Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    :cond_18
    iput v1, v8, Lkotlin/jvm/internal/C;->a:F

    .line 555
    .line 556
    const/16 v2, 0x1e

    .line 557
    .line 558
    move/from16 v3, v16

    .line 559
    .line 560
    invoke-static {v0, v3, v3, v2}, LGj/p;->e(LI/n;FFI)LI/n;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    iget-object v4, v11, LP/i;->c:LI/l0;

    .line 565
    .line 566
    new-instance v0, LP/e;

    .line 567
    .line 568
    const/4 v2, 0x0

    .line 569
    invoke-direct {v0, v8, v2, v10}, LP/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 570
    .line 571
    .line 572
    const/4 v2, 0x0

    .line 573
    iput-object v2, v5, LP/f;->a:Lkotlin/jvm/internal/C;

    .line 574
    .line 575
    const/4 v2, 0x2

    .line 576
    iput v2, v5, LP/f;->b:I

    .line 577
    .line 578
    move-object v2, v0

    .line 579
    iget-object v0, v5, LP/f;->f:LO/i1$a;

    .line 580
    .line 581
    move-object v5, v2

    .line 582
    move v2, v1

    .line 583
    move-object/from16 v6, p0

    .line 584
    .line 585
    invoke-static/range {v0 .. v6}, LP/n;->b(LO/i1$a;FFLI/n;LI/l0;Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    if-ne v0, v7, :cond_19

    .line 590
    .line 591
    :goto_8
    return-object v7

    .line 592
    :cond_19
    return-object v0
.end method
