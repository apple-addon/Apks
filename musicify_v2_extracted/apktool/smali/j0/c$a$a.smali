.class public final Lj0/c$a$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj0/c$a;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1"
    f = "StylusHandwriting.kt"
    l = {
        0x74,
        0x90,
        0xb6
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Li1/x;

.field public b:Li1/p;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lj0/c;


# direct methods
.method public constructor <init>(Lj0/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj0/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lj0/c$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj0/c$a$a;->e:Lj0/c;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lj0/c$a$a;

    .line 2
    .line 3
    iget-object p0, p0, Lj0/c$a$a;->e:Lj0/c;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lj0/c$a$a;-><init>(Lj0/c;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lj0/c$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj0/c$a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj0/c$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lj0/c$a$a;->c:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, v0, Lj0/c$a$a;->e:Lj0/c;

    .line 9
    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v2, :cond_3

    .line 14
    .line 15
    if-eq v2, v3, :cond_2

    .line 16
    .line 17
    if-eq v2, v6, :cond_1

    .line 18
    .line 19
    if-ne v2, v5, :cond_0

    .line 20
    .line 21
    iget-object v2, v0, Lj0/c$a$a;->a:Li1/x;

    .line 22
    .line 23
    iget-object v3, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v3, Li1/c;

    .line 26
    .line 27
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object/from16 v4, p1

    .line 31
    .line 32
    const/4 v14, 0x0

    .line 33
    goto/16 :goto_16

    .line 34
    .line 35
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_1
    iget-object v2, v0, Lj0/c$a$a;->b:Li1/p;

    .line 44
    .line 45
    iget-object v9, v0, Lj0/c$a$a;->a:Li1/x;

    .line 46
    .line 47
    iget-object v10, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v10, Li1/c;

    .line 50
    .line 51
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object/from16 v8, p1

    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_2
    iget-object v2, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, Li1/c;

    .line 61
    .line 62
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object/from16 v9, p1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Li1/c;

    .line 74
    .line 75
    sget-object v9, Li1/p;->Initial:Li1/p;

    .line 76
    .line 77
    iput-object v2, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 78
    .line 79
    iput v3, v0, Lj0/c$a$a;->c:I

    .line 80
    .line 81
    invoke-static {v2, v3, v9, v0}, LO/n1;->b(Li1/c;ZLi1/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    if-ne v9, v1, :cond_4

    .line 86
    .line 87
    goto/16 :goto_15

    .line 88
    .line 89
    :cond_4
    :goto_0
    check-cast v9, Li1/x;

    .line 90
    .line 91
    iget v10, v9, Li1/x;->i:I

    .line 92
    .line 93
    if-ne v10, v5, :cond_5

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    const/4 v11, 0x4

    .line 97
    if-ne v10, v11, :cond_2d

    .line 98
    .line 99
    :goto_1
    iget-wide v10, v9, Li1/x;->c:J

    .line 100
    .line 101
    const/16 v12, 0x20

    .line 102
    .line 103
    shr-long v13, v10, v12

    .line 104
    .line 105
    long-to-int v13, v13

    .line 106
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    .line 108
    .line 109
    move-result v14

    .line 110
    const/4 v15, 0x0

    .line 111
    cmpl-float v14, v14, v15

    .line 112
    .line 113
    if-ltz v14, :cond_6

    .line 114
    .line 115
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 116
    .line 117
    .line 118
    move-result v13

    .line 119
    invoke-interface {v2}, Li1/c;->a()J

    .line 120
    .line 121
    .line 122
    move-result-wide v16

    .line 123
    move-object/from16 p1, v9

    .line 124
    .line 125
    shr-long v8, v16, v12

    .line 126
    .line 127
    long-to-int v8, v8

    .line 128
    int-to-float v8, v8

    .line 129
    cmpg-float v8, v13, v8

    .line 130
    .line 131
    if-gez v8, :cond_7

    .line 132
    .line 133
    const-wide v8, 0xffffffffL

    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    and-long/2addr v10, v8

    .line 139
    long-to-int v10, v10

    .line 140
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    cmpl-float v11, v11, v15

    .line 145
    .line 146
    if-ltz v11, :cond_7

    .line 147
    .line 148
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 149
    .line 150
    .line 151
    move-result v10

    .line 152
    invoke-interface {v2}, Li1/c;->a()J

    .line 153
    .line 154
    .line 155
    move-result-wide v11

    .line 156
    and-long/2addr v8, v11

    .line 157
    long-to-int v8, v8

    .line 158
    int-to-float v8, v8

    .line 159
    cmpg-float v8, v10, v8

    .line 160
    .line 161
    if-gez v8, :cond_7

    .line 162
    .line 163
    move v8, v3

    .line 164
    goto :goto_2

    .line 165
    :cond_6
    move-object/from16 p1, v9

    .line 166
    .line 167
    :cond_7
    move v8, v7

    .line 168
    :goto_2
    iget-boolean v9, v4, Lj0/c;->T:Z

    .line 169
    .line 170
    if-nez v9, :cond_9

    .line 171
    .line 172
    if-eqz v8, :cond_8

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_8
    sget-object v8, Li1/p;->Main:Li1/p;

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_9
    :goto_3
    sget-object v8, Li1/p;->Initial:Li1/p;

    .line 179
    .line 180
    :goto_4
    move-object/from16 v9, p1

    .line 181
    .line 182
    move-object v10, v2

    .line 183
    move-object v2, v8

    .line 184
    :goto_5
    iput-object v10, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 185
    .line 186
    iput-object v9, v0, Lj0/c$a$a;->a:Li1/x;

    .line 187
    .line 188
    iput-object v2, v0, Lj0/c$a$a;->b:Li1/p;

    .line 189
    .line 190
    iput v6, v0, Lj0/c$a$a;->c:I

    .line 191
    .line 192
    invoke-interface {v10, v2, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    if-ne v8, v1, :cond_a

    .line 197
    .line 198
    goto/16 :goto_15

    .line 199
    .line 200
    :cond_a
    :goto_6
    check-cast v8, Li1/o;

    .line 201
    .line 202
    iget-object v11, v8, Li1/o;->a:Ljava/lang/Object;

    .line 203
    .line 204
    move-object v12, v11

    .line 205
    check-cast v12, Ljava/util/Collection;

    .line 206
    .line 207
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    move v13, v7

    .line 212
    :goto_7
    if-ge v13, v12, :cond_c

    .line 213
    .line 214
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v15

    .line 218
    move-object v14, v15

    .line 219
    check-cast v14, Li1/x;

    .line 220
    .line 221
    invoke-virtual {v14}, Li1/x;->b()Z

    .line 222
    .line 223
    .line 224
    move-result v16

    .line 225
    move-object/from16 v17, v4

    .line 226
    .line 227
    if-nez v16, :cond_b

    .line 228
    .line 229
    iget-wide v3, v9, Li1/x;->a:J

    .line 230
    .line 231
    iget-wide v5, v14, Li1/x;->a:J

    .line 232
    .line 233
    invoke-static {v5, v6, v3, v4}, Li1/w;->a(JJ)Z

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    if-eqz v3, :cond_b

    .line 238
    .line 239
    iget-boolean v3, v14, Li1/x;->d:Z

    .line 240
    .line 241
    if-eqz v3, :cond_b

    .line 242
    .line 243
    goto :goto_8

    .line 244
    :cond_b
    add-int/lit8 v13, v13, 0x1

    .line 245
    .line 246
    move-object/from16 v4, v17

    .line 247
    .line 248
    const/4 v3, 0x1

    .line 249
    const/4 v5, 0x3

    .line 250
    const/4 v6, 0x2

    .line 251
    goto :goto_7

    .line 252
    :cond_c
    move-object/from16 v17, v4

    .line 253
    .line 254
    const/4 v15, 0x0

    .line 255
    :goto_8
    check-cast v15, Li1/x;

    .line 256
    .line 257
    if-nez v15, :cond_d

    .line 258
    .line 259
    goto :goto_9

    .line 260
    :cond_d
    iget-wide v3, v9, Li1/x;->b:J

    .line 261
    .line 262
    iget-wide v5, v15, Li1/x;->b:J

    .line 263
    .line 264
    sub-long/2addr v5, v3

    .line 265
    invoke-interface {v10}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-interface {v3}, Lp1/p1;->b()J

    .line 270
    .line 271
    .line 272
    move-result-wide v3

    .line 273
    cmp-long v3, v5, v3

    .line 274
    .line 275
    if-ltz v3, :cond_e

    .line 276
    .line 277
    goto :goto_9

    .line 278
    :cond_e
    iget v3, v8, Li1/o;->c:I

    .line 279
    .line 280
    const/4 v4, 0x2

    .line 281
    if-ne v3, v4, :cond_f

    .line 282
    .line 283
    :goto_9
    const/4 v15, 0x0

    .line 284
    goto :goto_a

    .line 285
    :cond_f
    iget-wide v5, v15, Li1/x;->c:J

    .line 286
    .line 287
    iget-wide v11, v9, Li1/x;->c:J

    .line 288
    .line 289
    invoke-static {v5, v6, v11, v12}, LU0/c;->e(JJ)J

    .line 290
    .line 291
    .line 292
    move-result-wide v5

    .line 293
    invoke-static {v5, v6}, LU0/c;->c(J)F

    .line 294
    .line 295
    .line 296
    move-result v3

    .line 297
    invoke-interface {v10}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    invoke-interface {v5}, Lp1/p1;->d()F

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    cmpl-float v3, v3, v5

    .line 306
    .line 307
    if-lez v3, :cond_2c

    .line 308
    .line 309
    :goto_a
    if-nez v15, :cond_10

    .line 310
    .line 311
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 312
    .line 313
    return-object v0

    .line 314
    :cond_10
    move-object/from16 v3, v17

    .line 315
    .line 316
    iget-boolean v2, v3, Lj0/c;->T:Z

    .line 317
    .line 318
    if-nez v2, :cond_26

    .line 319
    .line 320
    iget-object v2, v3, LO0/i$c;->a:LO0/i$c;

    .line 321
    .line 322
    const/4 v4, 0x0

    .line 323
    :goto_b
    const/4 v5, 0x7

    .line 324
    const/16 v6, 0x10

    .line 325
    .line 326
    if-eqz v2, :cond_18

    .line 327
    .line 328
    instance-of v8, v2, LT0/J;

    .line 329
    .line 330
    if-eqz v8, :cond_11

    .line 331
    .line 332
    check-cast v2, LT0/J;

    .line 333
    .line 334
    invoke-virtual {v2, v5}, LT0/J;->v(I)Z

    .line 335
    .line 336
    .line 337
    goto/16 :goto_13

    .line 338
    .line 339
    :cond_11
    iget v5, v2, LO0/i$c;->c:I

    .line 340
    .line 341
    and-int/lit16 v5, v5, 0x400

    .line 342
    .line 343
    if-eqz v5, :cond_17

    .line 344
    .line 345
    instance-of v5, v2, Lo1/m;

    .line 346
    .line 347
    if-eqz v5, :cond_17

    .line 348
    .line 349
    move-object v5, v2

    .line 350
    check-cast v5, Lo1/m;

    .line 351
    .line 352
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 353
    .line 354
    move v8, v7

    .line 355
    :goto_c
    if-eqz v5, :cond_16

    .line 356
    .line 357
    iget v11, v5, LO0/i$c;->c:I

    .line 358
    .line 359
    and-int/lit16 v11, v11, 0x400

    .line 360
    .line 361
    if-eqz v11, :cond_15

    .line 362
    .line 363
    add-int/lit8 v8, v8, 0x1

    .line 364
    .line 365
    const/4 v11, 0x1

    .line 366
    if-ne v8, v11, :cond_12

    .line 367
    .line 368
    move-object v2, v5

    .line 369
    goto :goto_d

    .line 370
    :cond_12
    if-nez v4, :cond_13

    .line 371
    .line 372
    new-instance v4, LB0/c;

    .line 373
    .line 374
    new-array v11, v6, [LO0/i$c;

    .line 375
    .line 376
    invoke-direct {v4, v7, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    :cond_13
    if-eqz v2, :cond_14

    .line 380
    .line 381
    invoke-virtual {v4, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    const/4 v2, 0x0

    .line 385
    :cond_14
    invoke-virtual {v4, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    :cond_15
    :goto_d
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 389
    .line 390
    goto :goto_c

    .line 391
    :cond_16
    const/4 v11, 0x1

    .line 392
    if-ne v8, v11, :cond_17

    .line 393
    .line 394
    goto :goto_b

    .line 395
    :cond_17
    invoke-static {v4}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    goto :goto_b

    .line 400
    :cond_18
    iget-object v2, v3, LO0/i$c;->a:LO0/i$c;

    .line 401
    .line 402
    iget-boolean v2, v2, LO0/i$c;->H:Z

    .line 403
    .line 404
    if-nez v2, :cond_19

    .line 405
    .line 406
    const-string v2, "visitChildren called on an unattached node"

    .line 407
    .line 408
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    :cond_19
    new-instance v2, LB0/c;

    .line 412
    .line 413
    new-array v4, v6, [LO0/i$c;

    .line 414
    .line 415
    invoke-direct {v2, v7, v4}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 416
    .line 417
    .line 418
    iget-object v4, v3, LO0/i$c;->a:LO0/i$c;

    .line 419
    .line 420
    iget-object v8, v4, LO0/i$c;->f:LO0/i$c;

    .line 421
    .line 422
    if-nez v8, :cond_1a

    .line 423
    .line 424
    invoke-static {v2, v4}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 425
    .line 426
    .line 427
    goto :goto_e

    .line 428
    :cond_1a
    invoke-virtual {v2, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :cond_1b
    :goto_e
    iget v4, v2, LB0/c;->c:I

    .line 432
    .line 433
    if-eqz v4, :cond_26

    .line 434
    .line 435
    add-int/lit8 v4, v4, -0x1

    .line 436
    .line 437
    invoke-virtual {v2, v4}, LB0/c;->t(I)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    check-cast v4, LO0/i$c;

    .line 442
    .line 443
    iget v8, v4, LO0/i$c;->d:I

    .line 444
    .line 445
    and-int/lit16 v8, v8, 0x400

    .line 446
    .line 447
    if-nez v8, :cond_1c

    .line 448
    .line 449
    invoke-static {v2, v4}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 450
    .line 451
    .line 452
    goto :goto_e

    .line 453
    :cond_1c
    :goto_f
    if-eqz v4, :cond_1b

    .line 454
    .line 455
    iget v8, v4, LO0/i$c;->c:I

    .line 456
    .line 457
    and-int/lit16 v8, v8, 0x400

    .line 458
    .line 459
    if-eqz v8, :cond_25

    .line 460
    .line 461
    const/4 v8, 0x0

    .line 462
    :goto_10
    if-eqz v4, :cond_1b

    .line 463
    .line 464
    instance-of v11, v4, LT0/J;

    .line 465
    .line 466
    if-eqz v11, :cond_1d

    .line 467
    .line 468
    check-cast v4, LT0/J;

    .line 469
    .line 470
    invoke-virtual {v4, v5}, LT0/J;->v(I)Z

    .line 471
    .line 472
    .line 473
    goto :goto_13

    .line 474
    :cond_1d
    iget v11, v4, LO0/i$c;->c:I

    .line 475
    .line 476
    and-int/lit16 v11, v11, 0x400

    .line 477
    .line 478
    if-eqz v11, :cond_23

    .line 479
    .line 480
    instance-of v11, v4, Lo1/m;

    .line 481
    .line 482
    if-eqz v11, :cond_23

    .line 483
    .line 484
    move-object v11, v4

    .line 485
    check-cast v11, Lo1/m;

    .line 486
    .line 487
    iget-object v11, v11, Lo1/m;->M:LO0/i$c;

    .line 488
    .line 489
    move v12, v7

    .line 490
    :goto_11
    if-eqz v11, :cond_22

    .line 491
    .line 492
    iget v13, v11, LO0/i$c;->c:I

    .line 493
    .line 494
    and-int/lit16 v13, v13, 0x400

    .line 495
    .line 496
    if-eqz v13, :cond_21

    .line 497
    .line 498
    add-int/lit8 v12, v12, 0x1

    .line 499
    .line 500
    const/4 v13, 0x1

    .line 501
    if-ne v12, v13, :cond_1e

    .line 502
    .line 503
    move-object v4, v11

    .line 504
    goto :goto_12

    .line 505
    :cond_1e
    if-nez v8, :cond_1f

    .line 506
    .line 507
    new-instance v8, LB0/c;

    .line 508
    .line 509
    new-array v13, v6, [LO0/i$c;

    .line 510
    .line 511
    invoke-direct {v8, v7, v13}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    :cond_1f
    if-eqz v4, :cond_20

    .line 515
    .line 516
    invoke-virtual {v8, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 517
    .line 518
    .line 519
    const/4 v4, 0x0

    .line 520
    :cond_20
    invoke-virtual {v8, v11}, LB0/c;->e(Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    :cond_21
    :goto_12
    iget-object v11, v11, LO0/i$c;->f:LO0/i$c;

    .line 524
    .line 525
    goto :goto_11

    .line 526
    :cond_22
    const/4 v11, 0x1

    .line 527
    if-ne v12, v11, :cond_24

    .line 528
    .line 529
    goto :goto_10

    .line 530
    :cond_23
    const/4 v11, 0x1

    .line 531
    :cond_24
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 532
    .line 533
    .line 534
    move-result-object v4

    .line 535
    goto :goto_10

    .line 536
    :cond_25
    const/4 v11, 0x1

    .line 537
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 538
    .line 539
    goto :goto_f

    .line 540
    :cond_26
    :goto_13
    iget-object v2, v3, Lj0/c;->Q:Loi/a;

    .line 541
    .line 542
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    invoke-virtual {v15}, Li1/x;->a()V

    .line 546
    .line 547
    .line 548
    move-object v2, v9

    .line 549
    move-object v3, v10

    .line 550
    :goto_14
    sget-object v4, Li1/p;->Initial:Li1/p;

    .line 551
    .line 552
    iput-object v3, v0, Lj0/c$a$a;->d:Ljava/lang/Object;

    .line 553
    .line 554
    iput-object v2, v0, Lj0/c$a$a;->a:Li1/x;

    .line 555
    .line 556
    const/4 v14, 0x0

    .line 557
    iput-object v14, v0, Lj0/c$a$a;->b:Li1/p;

    .line 558
    .line 559
    const/4 v5, 0x3

    .line 560
    iput v5, v0, Lj0/c$a$a;->c:I

    .line 561
    .line 562
    invoke-interface {v3, v4, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    if-ne v4, v1, :cond_27

    .line 567
    .line 568
    :goto_15
    return-object v1

    .line 569
    :cond_27
    :goto_16
    check-cast v4, Li1/o;

    .line 570
    .line 571
    iget-object v4, v4, Li1/o;->a:Ljava/lang/Object;

    .line 572
    .line 573
    move-object v6, v4

    .line 574
    check-cast v6, Ljava/util/Collection;

    .line 575
    .line 576
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 577
    .line 578
    .line 579
    move-result v6

    .line 580
    move v8, v7

    .line 581
    :goto_17
    if-ge v8, v6, :cond_2a

    .line 582
    .line 583
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v9

    .line 587
    move-object v10, v9

    .line 588
    check-cast v10, Li1/x;

    .line 589
    .line 590
    invoke-virtual {v10}, Li1/x;->b()Z

    .line 591
    .line 592
    .line 593
    move-result v11

    .line 594
    if-nez v11, :cond_28

    .line 595
    .line 596
    iget-wide v11, v2, Li1/x;->a:J

    .line 597
    .line 598
    move/from16 p1, v6

    .line 599
    .line 600
    iget-wide v5, v10, Li1/x;->a:J

    .line 601
    .line 602
    invoke-static {v5, v6, v11, v12}, Li1/w;->a(JJ)Z

    .line 603
    .line 604
    .line 605
    move-result v5

    .line 606
    if-eqz v5, :cond_29

    .line 607
    .line 608
    iget-boolean v5, v10, Li1/x;->d:Z

    .line 609
    .line 610
    if-eqz v5, :cond_29

    .line 611
    .line 612
    goto :goto_18

    .line 613
    :cond_28
    move/from16 p1, v6

    .line 614
    .line 615
    :cond_29
    add-int/lit8 v8, v8, 0x1

    .line 616
    .line 617
    move/from16 v6, p1

    .line 618
    .line 619
    const/4 v5, 0x3

    .line 620
    goto :goto_17

    .line 621
    :cond_2a
    move-object v9, v14

    .line 622
    :goto_18
    check-cast v9, Li1/x;

    .line 623
    .line 624
    if-nez v9, :cond_2b

    .line 625
    .line 626
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 627
    .line 628
    return-object v0

    .line 629
    :cond_2b
    invoke-virtual {v9}, Li1/x;->a()V

    .line 630
    .line 631
    .line 632
    goto :goto_14

    .line 633
    :cond_2c
    move v6, v4

    .line 634
    move-object/from16 v4, v17

    .line 635
    .line 636
    const/4 v3, 0x1

    .line 637
    const/4 v5, 0x3

    .line 638
    goto/16 :goto_5

    .line 639
    .line 640
    :cond_2d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 641
    .line 642
    return-object v0
.end method
