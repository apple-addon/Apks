.class public final LVa/u$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LVa/u;->d(Lkotlin/Pair;LTa/r;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1"
    f = "MetalShaderInputBubble.kt"
    l = {
        0x91,
        0x94
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:J

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Z

.field public final synthetic e:LTa/r;

.field public final synthetic f:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "LVa/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lz0/t0;


# direct methods
.method public constructor <init>(ZLTa/r;LM0/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LVa/u$a;->d:Z

    .line 2
    .line 3
    iput-object p2, p0, LVa/u$a;->e:LTa/r;

    .line 4
    .line 5
    iput-object p3, p0, LVa/u$a;->f:LM0/q;

    .line 6
    .line 7
    iput-object p4, p0, LVa/u$a;->g:Lz0/t0;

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
    new-instance v0, LVa/u$a;

    .line 2
    .line 3
    iget-boolean v1, p0, LVa/u$a;->d:Z

    .line 4
    .line 5
    iget-object v2, p0, LVa/u$a;->e:LTa/r;

    .line 6
    .line 7
    iget-object v3, p0, LVa/u$a;->f:LM0/q;

    .line 8
    .line 9
    iget-object v4, p0, LVa/u$a;->g:Lz0/t0;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LVa/u$a;-><init>(ZLTa/r;LM0/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LVa/u$a;->c:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LVa/u$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LVa/u$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LVa/u$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 49

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LVa/u$a;->b:I

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    iget-object v5, v0, LVa/u$a;->f:LM0/q;

    .line 10
    .line 11
    const-wide/16 v6, 0x0

    .line 12
    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    if-eq v2, v4, :cond_1

    .line 16
    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    iget-object v2, v0, LVa/u$a;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, LNj/G;

    .line 22
    .line 23
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    move-object v6, v1

    .line 27
    move-object v1, v0

    .line 28
    move-object v0, v5

    .line 29
    move-object v5, v6

    .line 30
    move v6, v3

    .line 31
    move v14, v4

    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    iget-wide v8, v0, LVa/u$a;->a:J

    .line 43
    .line 44
    iget-object v2, v0, LVa/u$a;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, LNj/G;

    .line 47
    .line 48
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v14, v1

    .line 52
    move-object v1, v0

    .line 53
    move-object v0, v5

    .line 54
    move-object v5, v14

    .line 55
    move v14, v4

    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object v2, v0, LVa/u$a;->c:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, LNj/G;

    .line 64
    .line 65
    iget-boolean v8, v0, LVa/u$a;->d:Z

    .line 66
    .line 67
    if-eqz v8, :cond_9

    .line 68
    .line 69
    move-wide v8, v6

    .line 70
    :goto_0
    iget-object v10, v0, LVa/u$a;->g:Lz0/t0;

    .line 71
    .line 72
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v11

    .line 76
    check-cast v11, Ljava/lang/Number;

    .line 77
    .line 78
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    if-lez v11, :cond_7

    .line 83
    .line 84
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 85
    .line 86
    .line 87
    move-result-wide v14

    .line 88
    sub-long v16, v14, v8

    .line 89
    .line 90
    cmp-long v11, v8, v6

    .line 91
    .line 92
    const/16 v6, 0xbea

    .line 93
    .line 94
    if-nez v11, :cond_3

    .line 95
    .line 96
    const-wide/16 v12, 0x0

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    check-cast v7, Ljava/lang/Number;

    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    div-int v7, v6, v7

    .line 110
    .line 111
    int-to-long v12, v7

    .line 112
    :goto_1
    cmp-long v7, v16, v12

    .line 113
    .line 114
    if-ltz v7, :cond_5

    .line 115
    .line 116
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    check-cast v7, Ljava/lang/Number;

    .line 121
    .line 122
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 123
    .line 124
    .line 125
    iget-object v7, v0, LVa/u$a;->e:LTa/r;

    .line 126
    .line 127
    iget v8, v7, LTa/r;->e:F

    .line 128
    .line 129
    const/4 v9, 0x0

    .line 130
    invoke-static {v9}, LI/e;->a(F)LI/c;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    const/high16 v12, 0x3f800000    # 1.0f

    .line 139
    .line 140
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    move/from16 p1, v9

    .line 145
    .line 146
    new-instance v9, LI/Z;

    .line 147
    .line 148
    new-instance v3, LI/Z$a;

    .line 149
    .line 150
    invoke-direct {v3}, LI/Z$a;-><init>()V

    .line 151
    .line 152
    .line 153
    iput v6, v3, LI/Y;->a:I

    .line 154
    .line 155
    const/4 v6, 0x0

    .line 156
    invoke-virtual {v3, v6, v11}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 157
    .line 158
    .line 159
    const/16 v11, 0xb86

    .line 160
    .line 161
    invoke-virtual {v3, v11, v13}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 162
    .line 163
    .line 164
    iget v6, v3, LI/Y;->a:I

    .line 165
    .line 166
    invoke-virtual {v3, v6, v13}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 167
    .line 168
    .line 169
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    invoke-direct {v9, v3}, LI/Z;-><init>(LI/Z$a;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    const/high16 v6, 0x40000000    # 2.0f

    .line 179
    .line 180
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    const/high16 v13, 0x40300000    # 2.75f

    .line 185
    .line 186
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    filled-new-array {v3, v6, v13}, [Ljava/lang/Float;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    new-instance v6, Lkotlin/Pair;

    .line 199
    .line 200
    const-string v13, "scale"

    .line 201
    .line 202
    invoke-direct {v6, v13, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    const v18, 0x3fc66666    # 1.55f

    .line 210
    .line 211
    .line 212
    div-float v18, v8, v18

    .line 213
    .line 214
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    move/from16 v26, v12

    .line 219
    .line 220
    const/high16 v12, 0x3fa00000    # 1.25f

    .line 221
    .line 222
    div-float v18, v8, v12

    .line 223
    .line 224
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 225
    .line 226
    .line 227
    move-result-object v12

    .line 228
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    filled-new-array {v3, v11, v12, v8}, [Ljava/lang/Float;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    new-instance v8, Lkotlin/Pair;

    .line 241
    .line 242
    const-string v11, "translationY"

    .line 243
    .line 244
    invoke-direct {v8, v11, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    iget v3, v7, LTa/r;->f:F

    .line 248
    .line 249
    mul-float v3, v3, v26

    .line 250
    .line 251
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 252
    .line 253
    .line 254
    move-result-object v12

    .line 255
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    move-object/from16 v24, v9

    .line 264
    .line 265
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    filled-new-array {v12, v3, v4, v9}, [Ljava/lang/Float;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    new-instance v4, Lkotlin/Pair;

    .line 278
    .line 279
    const-string v9, "opacity"

    .line 280
    .line 281
    invoke-direct {v4, v9, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    filled-new-array {v6, v8, v4}, [Lkotlin/Pair;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    invoke-static {v3}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    new-instance v28, LTa/f;

    .line 293
    .line 294
    invoke-static {v13, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    check-cast v4, Ljava/util/List;

    .line 299
    .line 300
    invoke-static {v4}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    check-cast v4, Ljava/lang/Number;

    .line 305
    .line 306
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    invoke-static {v4}, LI/e;->a(F)LI/c;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    invoke-static {v13, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    check-cast v6, Ljava/util/List;

    .line 319
    .line 320
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    check-cast v6, Ljava/lang/Number;

    .line 325
    .line 326
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 327
    .line 328
    .line 329
    move-result v6

    .line 330
    invoke-static {v13, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    check-cast v8, Ljava/util/List;

    .line 335
    .line 336
    invoke-static {v8}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v33

    .line 340
    invoke-static {v13, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    check-cast v8, Ljava/util/List;

    .line 345
    .line 346
    const/4 v12, 0x1

    .line 347
    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v34

    .line 351
    invoke-static {v13, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v8

    .line 355
    check-cast v8, Ljava/util/List;

    .line 356
    .line 357
    invoke-static {v8}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v35

    .line 361
    invoke-static {v13, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    check-cast v8, Ljava/util/List;

    .line 366
    .line 367
    invoke-static {v8}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v36

    .line 371
    const/16 v31, 0x8fc

    .line 372
    .line 373
    const/16 v32, 0xbea

    .line 374
    .line 375
    const/16 v29, 0x0

    .line 376
    .line 377
    const/16 v30, 0x226

    .line 378
    .line 379
    invoke-static/range {v29 .. v36}, LTa/G;->a(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)LI/Z;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    new-instance v12, LTa/b$d;

    .line 384
    .line 385
    move-wide/from16 v36, v14

    .line 386
    .line 387
    move/from16 v14, v26

    .line 388
    .line 389
    invoke-direct {v12, v14, v4, v6, v8}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 390
    .line 391
    .line 392
    invoke-static {v11, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    check-cast v4, Ljava/util/List;

    .line 397
    .line 398
    invoke-static {v4}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    check-cast v4, Ljava/lang/Number;

    .line 403
    .line 404
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    invoke-static {v4}, LI/e;->a(F)LI/c;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    invoke-static {v11, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v6

    .line 416
    check-cast v6, Ljava/util/List;

    .line 417
    .line 418
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v6

    .line 422
    check-cast v6, Ljava/lang/Number;

    .line 423
    .line 424
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 425
    .line 426
    .line 427
    move-result v6

    .line 428
    invoke-static {v11, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v8

    .line 432
    check-cast v8, Ljava/util/List;

    .line 433
    .line 434
    invoke-static {v8}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v8

    .line 438
    invoke-static {v11, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v14

    .line 442
    check-cast v14, Ljava/util/List;

    .line 443
    .line 444
    invoke-static {v14}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v14

    .line 448
    new-instance v15, LI/Z;

    .line 449
    .line 450
    move/from16 v18, v6

    .line 451
    .line 452
    new-instance v6, LI/Z$a;

    .line 453
    .line 454
    invoke-direct {v6}, LI/Z$a;-><init>()V

    .line 455
    .line 456
    .line 457
    move-object/from16 v30, v12

    .line 458
    .line 459
    const/16 v12, 0xbea

    .line 460
    .line 461
    iput v12, v6, LI/Y;->a:I

    .line 462
    .line 463
    const/16 v12, 0x226

    .line 464
    .line 465
    invoke-virtual {v6, v12, v8}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 466
    .line 467
    .line 468
    move-result-object v8

    .line 469
    new-instance v12, LI/w;

    .line 470
    .line 471
    move-object/from16 v38, v1

    .line 472
    .line 473
    const v1, 0x3df5c28f    # 0.12f

    .line 474
    .line 475
    .line 476
    const v0, 0x3e0f5c29    # 0.14f

    .line 477
    .line 478
    .line 479
    move-object/from16 v39, v2

    .line 480
    .line 481
    const v2, 0x3e8a3d71    # 0.27f

    .line 482
    .line 483
    .line 484
    move-object/from16 v40, v5

    .line 485
    .line 486
    const/high16 v5, 0x3fa00000    # 1.25f

    .line 487
    .line 488
    invoke-direct {v12, v1, v5, v0, v2}, LI/w;-><init>(FFFF)V

    .line 489
    .line 490
    .line 491
    iput-object v12, v8, LAj/C;->b:Ljava/lang/Object;

    .line 492
    .line 493
    const/16 v5, 0x8fc

    .line 494
    .line 495
    invoke-virtual {v6, v5, v14}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 496
    .line 497
    .line 498
    iget v5, v6, LI/Y;->a:I

    .line 499
    .line 500
    invoke-virtual {v6, v5, v14}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 501
    .line 502
    .line 503
    invoke-direct {v15, v6}, LI/Z;-><init>(LI/Z$a;)V

    .line 504
    .line 505
    .line 506
    new-instance v5, LTa/b$c;

    .line 507
    .line 508
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 509
    .line 510
    .line 511
    move-result-object v6

    .line 512
    const/16 v8, 0x2a

    .line 513
    .line 514
    invoke-direct {v5, v4, v6, v15, v8}, LTa/b$c;-><init>(LI/c;Ljava/lang/Float;LI/Z;I)V

    .line 515
    .line 516
    .line 517
    invoke-static {v9, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    check-cast v4, Ljava/util/List;

    .line 522
    .line 523
    invoke-static {v4}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v4

    .line 527
    check-cast v4, Ljava/lang/Number;

    .line 528
    .line 529
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 530
    .line 531
    .line 532
    move-result v4

    .line 533
    invoke-static {v4}, LI/e;->a(F)LI/c;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    invoke-static {v9, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object v6

    .line 541
    check-cast v6, Ljava/util/List;

    .line 542
    .line 543
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    check-cast v6, Ljava/lang/Number;

    .line 548
    .line 549
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 550
    .line 551
    .line 552
    move-result v6

    .line 553
    invoke-static {v9, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v12

    .line 557
    check-cast v12, Ljava/util/List;

    .line 558
    .line 559
    invoke-static {v12}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v45

    .line 563
    invoke-static {v9, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v12

    .line 567
    check-cast v12, Ljava/util/List;

    .line 568
    .line 569
    const/4 v14, 0x1

    .line 570
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v46

    .line 574
    invoke-static {v9, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v12

    .line 578
    check-cast v12, Ljava/util/List;

    .line 579
    .line 580
    const/4 v14, 0x2

    .line 581
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v47

    .line 585
    invoke-static {v9, v3}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    check-cast v3, Ljava/util/List;

    .line 590
    .line 591
    invoke-static {v3}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v48

    .line 595
    const/16 v43, 0x8fc

    .line 596
    .line 597
    const/16 v44, 0xbea

    .line 598
    .line 599
    const/16 v41, 0x708

    .line 600
    .line 601
    const/16 v42, 0x226

    .line 602
    .line 603
    invoke-static/range {v41 .. v48}, LTa/G;->a(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)LI/Z;

    .line 604
    .line 605
    .line 606
    move-result-object v3

    .line 607
    new-instance v12, LTa/b$d;

    .line 608
    .line 609
    move/from16 v14, p1

    .line 610
    .line 611
    invoke-direct {v12, v14, v4, v6, v3}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 612
    .line 613
    .line 614
    const-string v29, "main"

    .line 615
    .line 616
    const/16 v35, 0x30

    .line 617
    .line 618
    const/16 v33, 0x0

    .line 619
    .line 620
    const/16 v34, 0x0

    .line 621
    .line 622
    move-object/from16 v31, v5

    .line 623
    .line 624
    move-object/from16 v32, v12

    .line 625
    .line 626
    invoke-direct/range {v28 .. v35}, LTa/f;-><init>(Ljava/lang/String;LTa/b;LTa/b;LTa/b$d;LI/c;LI/Z;I)V

    .line 627
    .line 628
    .line 629
    move-object/from16 v3, v28

    .line 630
    .line 631
    const/high16 v26, 0x3f800000    # 1.0f

    .line 632
    .line 633
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 634
    .line 635
    .line 636
    move-result-object v4

    .line 637
    const v5, 0x40333333    # 2.8f

    .line 638
    .line 639
    .line 640
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    filled-new-array {v4, v5}, [Ljava/lang/Float;

    .line 645
    .line 646
    .line 647
    move-result-object v4

    .line 648
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 649
    .line 650
    .line 651
    move-result-object v4

    .line 652
    new-instance v5, Lkotlin/Pair;

    .line 653
    .line 654
    invoke-direct {v5, v13, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 655
    .line 656
    .line 657
    const/4 v14, 0x0

    .line 658
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 659
    .line 660
    .line 661
    move-result-object v4

    .line 662
    const v6, 0x3e4ccccd    # 0.2f

    .line 663
    .line 664
    .line 665
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 666
    .line 667
    .line 668
    move-result-object v6

    .line 669
    const/high16 v12, 0x3f000000    # 0.5f

    .line 670
    .line 671
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 672
    .line 673
    .line 674
    move-result-object v14

    .line 675
    filled-new-array {v4, v6, v14}, [Ljava/lang/Float;

    .line 676
    .line 677
    .line 678
    move-result-object v4

    .line 679
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 680
    .line 681
    .line 682
    move-result-object v4

    .line 683
    new-instance v6, Lkotlin/Pair;

    .line 684
    .line 685
    invoke-direct {v6, v11, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 686
    .line 687
    .line 688
    filled-new-array {v5, v6}, [Lkotlin/Pair;

    .line 689
    .line 690
    .line 691
    move-result-object v4

    .line 692
    invoke-static {v4}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 693
    .line 694
    .line 695
    move-result-object v4

    .line 696
    new-instance v28, LTa/f;

    .line 697
    .line 698
    new-instance v5, LTa/b$a;

    .line 699
    .line 700
    invoke-static {v13, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v6

    .line 704
    check-cast v6, Ljava/util/List;

    .line 705
    .line 706
    invoke-static {v13, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v14

    .line 710
    check-cast v14, Ljava/util/List;

    .line 711
    .line 712
    const/high16 v15, 0x3f800000    # 1.0f

    .line 713
    .line 714
    invoke-direct {v5, v15, v10, v6, v14}, LTa/b$a;-><init>(FLI/c;Ljava/util/List;Ljava/util/List;)V

    .line 715
    .line 716
    .line 717
    invoke-static {v11, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v6

    .line 721
    check-cast v6, Ljava/util/List;

    .line 722
    .line 723
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v6

    .line 727
    check-cast v6, Ljava/lang/Number;

    .line 728
    .line 729
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 730
    .line 731
    .line 732
    move-result v6

    .line 733
    invoke-static {v6}, LI/e;->a(F)LI/c;

    .line 734
    .line 735
    .line 736
    move-result-object v6

    .line 737
    invoke-static {v11, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v14

    .line 741
    check-cast v14, Ljava/util/List;

    .line 742
    .line 743
    invoke-static {v14}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 744
    .line 745
    .line 746
    move-result-object v14

    .line 747
    check-cast v14, Ljava/lang/Number;

    .line 748
    .line 749
    invoke-virtual {v14}, Ljava/lang/Number;->floatValue()F

    .line 750
    .line 751
    .line 752
    move-result v14

    .line 753
    invoke-static {v11, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v15

    .line 757
    check-cast v15, Ljava/util/List;

    .line 758
    .line 759
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v15

    .line 763
    invoke-static {v11, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v18

    .line 767
    move/from16 v41, v12

    .line 768
    .line 769
    move-object/from16 v12, v18

    .line 770
    .line 771
    check-cast v12, Ljava/util/List;

    .line 772
    .line 773
    const/4 v0, 0x1

    .line 774
    invoke-interface {v12, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v12

    .line 778
    invoke-static {v11, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    check-cast v0, Ljava/util/List;

    .line 783
    .line 784
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    new-instance v4, LI/Z;

    .line 789
    .line 790
    new-instance v1, LI/Z$a;

    .line 791
    .line 792
    invoke-direct {v1}, LI/Z$a;-><init>()V

    .line 793
    .line 794
    .line 795
    const/16 v2, 0xbea

    .line 796
    .line 797
    iput v2, v1, LI/Y;->a:I

    .line 798
    .line 799
    const/16 v2, 0x514

    .line 800
    .line 801
    invoke-virtual {v1, v2, v15}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 802
    .line 803
    .line 804
    move-result-object v15

    .line 805
    sget-object v2, LI/D;->d:LI/C;

    .line 806
    .line 807
    iput-object v2, v15, LAj/C;->b:Ljava/lang/Object;

    .line 808
    .line 809
    const/16 v15, 0x708

    .line 810
    .line 811
    invoke-virtual {v1, v15, v12}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 812
    .line 813
    .line 814
    move-result-object v12

    .line 815
    iput-object v2, v12, LAj/C;->b:Ljava/lang/Object;

    .line 816
    .line 817
    const/16 v12, 0xb86

    .line 818
    .line 819
    invoke-virtual {v1, v12, v0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 820
    .line 821
    .line 822
    move-result-object v15

    .line 823
    sget-object v12, LI/D;->a:LI/w;

    .line 824
    .line 825
    iput-object v12, v15, LAj/C;->b:Ljava/lang/Object;

    .line 826
    .line 827
    iget v15, v1, LI/Y;->a:I

    .line 828
    .line 829
    invoke-virtual {v1, v15, v0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 830
    .line 831
    .line 832
    invoke-direct {v4, v1}, LI/Z;-><init>(LI/Z$a;)V

    .line 833
    .line 834
    .line 835
    new-instance v0, LTa/b$c;

    .line 836
    .line 837
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    invoke-direct {v0, v6, v1, v4, v8}, LTa/b$c;-><init>(LI/c;Ljava/lang/Float;LI/Z;I)V

    .line 842
    .line 843
    .line 844
    const/16 v32, 0x0

    .line 845
    .line 846
    const/16 v35, 0x38

    .line 847
    .line 848
    const-string v29, "red"

    .line 849
    .line 850
    const/16 v33, 0x0

    .line 851
    .line 852
    const/16 v34, 0x0

    .line 853
    .line 854
    move-object/from16 v31, v0

    .line 855
    .line 856
    move-object/from16 v30, v5

    .line 857
    .line 858
    invoke-direct/range {v28 .. v35}, LTa/f;-><init>(Ljava/lang/String;LTa/b;LTa/b;LTa/b$d;LI/c;LI/Z;I)V

    .line 859
    .line 860
    .line 861
    move-object/from16 v0, v28

    .line 862
    .line 863
    const/high16 v26, 0x3f800000    # 1.0f

    .line 864
    .line 865
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 866
    .line 867
    .line 868
    move-result-object v1

    .line 869
    const/high16 v4, 0x40e00000    # 7.0f

    .line 870
    .line 871
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 872
    .line 873
    .line 874
    move-result-object v4

    .line 875
    filled-new-array {v1, v4}, [Ljava/lang/Float;

    .line 876
    .line 877
    .line 878
    move-result-object v1

    .line 879
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 880
    .line 881
    .line 882
    move-result-object v1

    .line 883
    new-instance v4, Lkotlin/Pair;

    .line 884
    .line 885
    const-string v5, "scaleX"

    .line 886
    .line 887
    invoke-direct {v4, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 888
    .line 889
    .line 890
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 891
    .line 892
    .line 893
    move-result-object v1

    .line 894
    const/high16 v6, 0x40200000    # 2.5f

    .line 895
    .line 896
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 897
    .line 898
    .line 899
    move-result-object v14

    .line 900
    filled-new-array {v1, v14}, [Ljava/lang/Float;

    .line 901
    .line 902
    .line 903
    move-result-object v1

    .line 904
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 905
    .line 906
    .line 907
    move-result-object v1

    .line 908
    new-instance v14, Lkotlin/Pair;

    .line 909
    .line 910
    const-string v15, "scaleY"

    .line 911
    .line 912
    invoke-direct {v14, v15, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 913
    .line 914
    .line 915
    const/16 p1, 0x0

    .line 916
    .line 917
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 918
    .line 919
    .line 920
    move-result-object v1

    .line 921
    move/from16 v28, v6

    .line 922
    .line 923
    const/high16 v27, 0x3fa00000    # 1.25f

    .line 924
    .line 925
    invoke-static/range {v27 .. v27}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 926
    .line 927
    .line 928
    move-result-object v6

    .line 929
    filled-new-array {v1, v6}, [Ljava/lang/Float;

    .line 930
    .line 931
    .line 932
    move-result-object v1

    .line 933
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 934
    .line 935
    .line 936
    move-result-object v1

    .line 937
    new-instance v6, Lkotlin/Pair;

    .line 938
    .line 939
    invoke-direct {v6, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 940
    .line 941
    .line 942
    filled-new-array {v4, v14, v6}, [Lkotlin/Pair;

    .line 943
    .line 944
    .line 945
    move-result-object v1

    .line 946
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    new-instance v18, LTa/f;

    .line 951
    .line 952
    invoke-static {v5, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 953
    .line 954
    .line 955
    move-result-object v4

    .line 956
    check-cast v4, Ljava/util/List;

    .line 957
    .line 958
    invoke-static {v15, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 959
    .line 960
    .line 961
    move-result-object v5

    .line 962
    check-cast v5, Ljava/util/List;

    .line 963
    .line 964
    new-instance v6, LTa/b$a;

    .line 965
    .line 966
    const/high16 v14, 0x3f800000    # 1.0f

    .line 967
    .line 968
    invoke-direct {v6, v14, v10, v4, v5}, LTa/b$a;-><init>(FLI/c;Ljava/util/List;Ljava/util/List;)V

    .line 969
    .line 970
    .line 971
    invoke-static {v11, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 972
    .line 973
    .line 974
    move-result-object v1

    .line 975
    check-cast v1, Ljava/util/List;

    .line 976
    .line 977
    new-instance v4, LTa/b$a;

    .line 978
    .line 979
    const/4 v5, 0x4

    .line 980
    invoke-direct {v4, v10, v1, v5}, LTa/b$a;-><init>(LI/c;Ljava/util/List;I)V

    .line 981
    .line 982
    .line 983
    const/16 v22, 0x0

    .line 984
    .line 985
    const/16 v25, 0x8

    .line 986
    .line 987
    const-string v19, "blue"

    .line 988
    .line 989
    move-object/from16 v21, v4

    .line 990
    .line 991
    move-object/from16 v20, v6

    .line 992
    .line 993
    move-object/from16 v23, v10

    .line 994
    .line 995
    invoke-direct/range {v18 .. v25}, LTa/f;-><init>(Ljava/lang/String;LTa/b;LTa/b;LTa/b$d;LI/c;LI/Z;I)V

    .line 996
    .line 997
    .line 998
    move-object/from16 v4, v18

    .line 999
    .line 1000
    move-object/from16 v1, v23

    .line 1001
    .line 1002
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v6

    .line 1006
    invoke-static/range {v28 .. v28}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v10

    .line 1010
    filled-new-array {v6, v10}, [Ljava/lang/Float;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v6

    .line 1014
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v6

    .line 1018
    new-instance v10, Lkotlin/Pair;

    .line 1019
    .line 1020
    invoke-direct {v10, v13, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1021
    .line 1022
    .line 1023
    const/4 v14, 0x0

    .line 1024
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v6

    .line 1028
    const v14, 0x3f0ccccd    # 0.55f

    .line 1029
    .line 1030
    .line 1031
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v15

    .line 1035
    filled-new-array {v6, v15}, [Ljava/lang/Float;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v6

    .line 1039
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v6

    .line 1043
    new-instance v15, Lkotlin/Pair;

    .line 1044
    .line 1045
    invoke-direct {v15, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1046
    .line 1047
    .line 1048
    const/high16 v25, 0x3e800000    # 0.25f

    .line 1049
    .line 1050
    invoke-static/range {v25 .. v25}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v6

    .line 1054
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v14

    .line 1058
    filled-new-array {v6, v14}, [Ljava/lang/Float;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v6

    .line 1062
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v6

    .line 1066
    new-instance v14, Lkotlin/Pair;

    .line 1067
    .line 1068
    invoke-direct {v14, v9, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1069
    .line 1070
    .line 1071
    filled-new-array {v10, v15, v14}, [Lkotlin/Pair;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v6

    .line 1075
    invoke-static {v6}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v6

    .line 1079
    new-instance v18, LTa/f;

    .line 1080
    .line 1081
    invoke-static {v13, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v10

    .line 1085
    check-cast v10, Ljava/util/List;

    .line 1086
    .line 1087
    invoke-static {v10}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v10

    .line 1091
    check-cast v10, Ljava/lang/Number;

    .line 1092
    .line 1093
    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    .line 1094
    .line 1095
    .line 1096
    move-result v10

    .line 1097
    invoke-static {v10}, LI/e;->a(F)LI/c;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v10

    .line 1101
    invoke-static {v13, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v14

    .line 1105
    check-cast v14, Ljava/util/List;

    .line 1106
    .line 1107
    invoke-static {v14}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v14

    .line 1111
    check-cast v14, Ljava/lang/Number;

    .line 1112
    .line 1113
    invoke-virtual {v14}, Ljava/lang/Number;->floatValue()F

    .line 1114
    .line 1115
    .line 1116
    move-result v14

    .line 1117
    invoke-static {v13, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v15

    .line 1121
    check-cast v15, Ljava/util/List;

    .line 1122
    .line 1123
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v15

    .line 1127
    invoke-static {v13, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v13

    .line 1131
    check-cast v13, Ljava/util/List;

    .line 1132
    .line 1133
    invoke-static {v13}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v13

    .line 1137
    new-instance v8, LI/Z;

    .line 1138
    .line 1139
    new-instance v5, LI/Z$a;

    .line 1140
    .line 1141
    invoke-direct {v5}, LI/Z$a;-><init>()V

    .line 1142
    .line 1143
    .line 1144
    move-object/from16 v30, v7

    .line 1145
    .line 1146
    const/16 v7, 0xbea

    .line 1147
    .line 1148
    iput v7, v5, LI/Y;->a:I

    .line 1149
    .line 1150
    const/4 v7, 0x0

    .line 1151
    invoke-virtual {v5, v7, v15}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v15

    .line 1155
    new-instance v7, LI/w;

    .line 1156
    .line 1157
    move-object/from16 v31, v0

    .line 1158
    .line 1159
    move-object/from16 v27, v3

    .line 1160
    .line 1161
    move-object/from16 v32, v4

    .line 1162
    .line 1163
    move-object/from16 v33, v12

    .line 1164
    .line 1165
    const/high16 v0, 0x3fa00000    # 1.25f

    .line 1166
    .line 1167
    const v3, 0x3df5c28f    # 0.12f

    .line 1168
    .line 1169
    .line 1170
    const v4, 0x3e0f5c29    # 0.14f

    .line 1171
    .line 1172
    .line 1173
    const v12, 0x3e8a3d71    # 0.27f

    .line 1174
    .line 1175
    .line 1176
    invoke-direct {v7, v3, v0, v4, v12}, LI/w;-><init>(FFFF)V

    .line 1177
    .line 1178
    .line 1179
    iput-object v7, v15, LAj/C;->b:Ljava/lang/Object;

    .line 1180
    .line 1181
    const/16 v12, 0xb86

    .line 1182
    .line 1183
    invoke-virtual {v5, v12, v13}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1184
    .line 1185
    .line 1186
    iget v0, v5, LI/Y;->a:I

    .line 1187
    .line 1188
    invoke-virtual {v5, v0, v13}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1189
    .line 1190
    .line 1191
    invoke-direct {v8, v5}, LI/Z;-><init>(LI/Z$a;)V

    .line 1192
    .line 1193
    .line 1194
    new-instance v0, LTa/b$d;

    .line 1195
    .line 1196
    const/high16 v15, 0x3f800000    # 1.0f

    .line 1197
    .line 1198
    invoke-direct {v0, v15, v10, v14, v8}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-static {v11, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v3

    .line 1205
    check-cast v3, Ljava/util/List;

    .line 1206
    .line 1207
    new-instance v4, LTa/b$a;

    .line 1208
    .line 1209
    const/4 v5, 0x4

    .line 1210
    invoke-direct {v4, v1, v3, v5}, LTa/b$a;-><init>(LI/c;Ljava/util/List;I)V

    .line 1211
    .line 1212
    .line 1213
    invoke-static {v9, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v3

    .line 1217
    check-cast v3, Ljava/util/List;

    .line 1218
    .line 1219
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v3

    .line 1223
    check-cast v3, Ljava/lang/Number;

    .line 1224
    .line 1225
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 1226
    .line 1227
    .line 1228
    move-result v3

    .line 1229
    invoke-static {v3}, LI/e;->a(F)LI/c;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v3

    .line 1233
    invoke-static {v9, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v5

    .line 1237
    check-cast v5, Ljava/util/List;

    .line 1238
    .line 1239
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v5

    .line 1243
    check-cast v5, Ljava/lang/Number;

    .line 1244
    .line 1245
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 1246
    .line 1247
    .line 1248
    move-result v5

    .line 1249
    invoke-static {v9, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v7

    .line 1253
    check-cast v7, Ljava/util/List;

    .line 1254
    .line 1255
    invoke-static {v7}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v7

    .line 1259
    invoke-static {v9, v6}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v6

    .line 1263
    check-cast v6, Ljava/util/List;

    .line 1264
    .line 1265
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v6

    .line 1269
    new-instance v8, LI/Z;

    .line 1270
    .line 1271
    new-instance v10, LI/Z$a;

    .line 1272
    .line 1273
    invoke-direct {v10}, LI/Z$a;-><init>()V

    .line 1274
    .line 1275
    .line 1276
    const/16 v12, 0xbea

    .line 1277
    .line 1278
    iput v12, v10, LI/Y;->a:I

    .line 1279
    .line 1280
    const/4 v12, 0x0

    .line 1281
    invoke-virtual {v10, v12, v7}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1282
    .line 1283
    .line 1284
    const/16 v7, 0x708

    .line 1285
    .line 1286
    invoke-virtual {v10, v7, v6}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1287
    .line 1288
    .line 1289
    iget v7, v10, LI/Y;->a:I

    .line 1290
    .line 1291
    invoke-virtual {v10, v7, v6}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1292
    .line 1293
    .line 1294
    invoke-direct {v8, v10}, LI/Z;-><init>(LI/Z$a;)V

    .line 1295
    .line 1296
    .line 1297
    new-instance v6, LTa/b$d;

    .line 1298
    .line 1299
    const/4 v14, 0x0

    .line 1300
    invoke-direct {v6, v14, v3, v5, v8}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 1301
    .line 1302
    .line 1303
    const-string v19, "white"

    .line 1304
    .line 1305
    move-object/from16 v20, v0

    .line 1306
    .line 1307
    move-object/from16 v23, v1

    .line 1308
    .line 1309
    move-object/from16 v21, v4

    .line 1310
    .line 1311
    move-object/from16 v22, v6

    .line 1312
    .line 1313
    invoke-direct/range {v18 .. v24}, LTa/f;-><init>(Ljava/lang/String;LTa/b;LTa/b;LTa/b;LI/c;LI/l;)V

    .line 1314
    .line 1315
    .line 1316
    move-object/from16 v0, v18

    .line 1317
    .line 1318
    invoke-static/range {v25 .. v25}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v1

    .line 1322
    const/high16 v26, 0x3f800000    # 1.0f

    .line 1323
    .line 1324
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1325
    .line 1326
    .line 1327
    move-result-object v3

    .line 1328
    filled-new-array {v1, v3}, [Ljava/lang/Float;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v1

    .line 1332
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v1

    .line 1336
    new-instance v3, Lkotlin/Pair;

    .line 1337
    .line 1338
    invoke-direct {v3, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1339
    .line 1340
    .line 1341
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v1

    .line 1345
    invoke-static/range {v41 .. v41}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v4

    .line 1349
    invoke-static/range {v41 .. v41}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v5

    .line 1353
    filled-new-array {v1, v4, v5}, [Ljava/lang/Float;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v1

    .line 1357
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v1

    .line 1361
    new-instance v4, Lkotlin/Pair;

    .line 1362
    .line 1363
    invoke-direct {v4, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1364
    .line 1365
    .line 1366
    filled-new-array {v3, v4}, [Lkotlin/Pair;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v1

    .line 1370
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v1

    .line 1374
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v3

    .line 1378
    check-cast v3, Ljava/util/List;

    .line 1379
    .line 1380
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v3

    .line 1384
    check-cast v3, Ljava/lang/Number;

    .line 1385
    .line 1386
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 1387
    .line 1388
    .line 1389
    move-result v3

    .line 1390
    invoke-static {v3}, LI/e;->a(F)LI/c;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v3

    .line 1394
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v4

    .line 1398
    check-cast v4, Ljava/util/List;

    .line 1399
    .line 1400
    invoke-static {v4}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v4

    .line 1404
    check-cast v4, Ljava/lang/Number;

    .line 1405
    .line 1406
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 1407
    .line 1408
    .line 1409
    move-result v4

    .line 1410
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v5

    .line 1414
    check-cast v5, Ljava/util/List;

    .line 1415
    .line 1416
    invoke-static {v5}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v5

    .line 1420
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v6

    .line 1424
    check-cast v6, Ljava/util/List;

    .line 1425
    .line 1426
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v6

    .line 1430
    new-instance v7, LI/Z;

    .line 1431
    .line 1432
    new-instance v8, LI/Z$a;

    .line 1433
    .line 1434
    invoke-direct {v8}, LI/Z$a;-><init>()V

    .line 1435
    .line 1436
    .line 1437
    const/16 v12, 0xbea

    .line 1438
    .line 1439
    iput v12, v8, LI/Y;->a:I

    .line 1440
    .line 1441
    const/16 v10, 0x320

    .line 1442
    .line 1443
    invoke-virtual {v8, v10, v5}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1444
    .line 1445
    .line 1446
    const/16 v5, 0x708

    .line 1447
    .line 1448
    invoke-virtual {v8, v5, v6}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1449
    .line 1450
    .line 1451
    iget v5, v8, LI/Y;->a:I

    .line 1452
    .line 1453
    invoke-virtual {v8, v5, v6}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1454
    .line 1455
    .line 1456
    invoke-direct {v7, v8}, LI/Z;-><init>(LI/Z$a;)V

    .line 1457
    .line 1458
    .line 1459
    new-instance v5, LTa/b$d;

    .line 1460
    .line 1461
    const/4 v14, 0x0

    .line 1462
    invoke-direct {v5, v14, v3, v4, v7}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 1463
    .line 1464
    .line 1465
    invoke-static {v11, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v3

    .line 1469
    check-cast v3, Ljava/util/List;

    .line 1470
    .line 1471
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1472
    .line 1473
    .line 1474
    move-result-object v3

    .line 1475
    check-cast v3, Ljava/lang/Number;

    .line 1476
    .line 1477
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 1478
    .line 1479
    .line 1480
    move-result v3

    .line 1481
    invoke-static {v3}, LI/e;->a(F)LI/c;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v3

    .line 1485
    invoke-static {v11, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1486
    .line 1487
    .line 1488
    move-result-object v4

    .line 1489
    check-cast v4, Ljava/util/List;

    .line 1490
    .line 1491
    invoke-static {v4}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v4

    .line 1495
    check-cast v4, Ljava/lang/Number;

    .line 1496
    .line 1497
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 1498
    .line 1499
    .line 1500
    move-result v4

    .line 1501
    invoke-static {v11, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v6

    .line 1505
    check-cast v6, Ljava/util/List;

    .line 1506
    .line 1507
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v6

    .line 1511
    invoke-static {v11, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v7

    .line 1515
    check-cast v7, Ljava/util/List;

    .line 1516
    .line 1517
    const/4 v14, 0x1

    .line 1518
    invoke-interface {v7, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v7

    .line 1522
    invoke-static {v11, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v1

    .line 1526
    check-cast v1, Ljava/util/List;

    .line 1527
    .line 1528
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v1

    .line 1532
    new-instance v8, LI/Z;

    .line 1533
    .line 1534
    new-instance v10, LI/Z$a;

    .line 1535
    .line 1536
    invoke-direct {v10}, LI/Z$a;-><init>()V

    .line 1537
    .line 1538
    .line 1539
    const/16 v12, 0xbea

    .line 1540
    .line 1541
    iput v12, v10, LI/Y;->a:I

    .line 1542
    .line 1543
    const/16 v11, 0x514

    .line 1544
    .line 1545
    invoke-virtual {v10, v11, v6}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v6

    .line 1549
    iput-object v2, v6, LAj/C;->b:Ljava/lang/Object;

    .line 1550
    .line 1551
    const/16 v6, 0x708

    .line 1552
    .line 1553
    invoke-virtual {v10, v6, v7}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v6

    .line 1557
    iput-object v2, v6, LAj/C;->b:Ljava/lang/Object;

    .line 1558
    .line 1559
    const/16 v12, 0xb86

    .line 1560
    .line 1561
    invoke-virtual {v10, v12, v1}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1562
    .line 1563
    .line 1564
    move-result-object v2

    .line 1565
    move-object/from16 v6, v33

    .line 1566
    .line 1567
    iput-object v6, v2, LAj/C;->b:Ljava/lang/Object;

    .line 1568
    .line 1569
    iget v2, v10, LI/Y;->a:I

    .line 1570
    .line 1571
    invoke-virtual {v10, v2, v1}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 1572
    .line 1573
    .line 1574
    invoke-direct {v8, v10}, LI/Z;-><init>(LI/Z$a;)V

    .line 1575
    .line 1576
    .line 1577
    new-instance v1, LTa/b$c;

    .line 1578
    .line 1579
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1580
    .line 1581
    .line 1582
    move-result-object v2

    .line 1583
    const/16 v4, 0x2a

    .line 1584
    .line 1585
    invoke-direct {v1, v3, v2, v8, v4}, LTa/b$c;-><init>(LI/c;Ljava/lang/Float;LI/Z;I)V

    .line 1586
    .line 1587
    .line 1588
    new-instance v18, LTa/f;

    .line 1589
    .line 1590
    const/16 v20, 0x0

    .line 1591
    .line 1592
    const/16 v25, 0x32

    .line 1593
    .line 1594
    const-string v19, "orange"

    .line 1595
    .line 1596
    const/16 v23, 0x0

    .line 1597
    .line 1598
    const/16 v24, 0x0

    .line 1599
    .line 1600
    move-object/from16 v21, v1

    .line 1601
    .line 1602
    move-object/from16 v22, v5

    .line 1603
    .line 1604
    invoke-direct/range {v18 .. v25}, LTa/f;-><init>(Ljava/lang/String;LTa/b;LTa/b;LTa/b$d;LI/c;LI/Z;I)V

    .line 1605
    .line 1606
    .line 1607
    move-object/from16 v2, v18

    .line 1608
    .line 1609
    move-object/from16 v3, v27

    .line 1610
    .line 1611
    move-object/from16 v1, v31

    .line 1612
    .line 1613
    move-object/from16 v4, v32

    .line 1614
    .line 1615
    filled-new-array {v3, v1, v4, v0, v2}, [LTa/f;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v0

    .line 1619
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v0

    .line 1623
    const/4 v14, 0x0

    .line 1624
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1625
    .line 1626
    .line 1627
    move-result-object v1

    .line 1628
    move-object/from16 v2, v30

    .line 1629
    .line 1630
    iget v2, v2, LTa/r;->g:F

    .line 1631
    .line 1632
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v2

    .line 1636
    filled-new-array {v1, v2, v1}, [Ljava/lang/Float;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v1

    .line 1640
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v1

    .line 1644
    new-instance v2, Lkotlin/Pair;

    .line 1645
    .line 1646
    invoke-direct {v2, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1647
    .line 1648
    .line 1649
    const v1, 0x3d4ccccd    # 0.05f

    .line 1650
    .line 1651
    .line 1652
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1653
    .line 1654
    .line 1655
    move-result-object v1

    .line 1656
    const v3, 0x3e19999a    # 0.15f

    .line 1657
    .line 1658
    .line 1659
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v3

    .line 1663
    const v4, 0x3eb33333    # 0.35f

    .line 1664
    .line 1665
    .line 1666
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1667
    .line 1668
    .line 1669
    move-result-object v4

    .line 1670
    invoke-static/range {v41 .. v41}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1671
    .line 1672
    .line 1673
    move-result-object v5

    .line 1674
    filled-new-array {v1, v3, v4, v5}, [Ljava/lang/Float;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v1

    .line 1678
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v1

    .line 1682
    new-instance v3, Lkotlin/Pair;

    .line 1683
    .line 1684
    const-string v4, "widthCounter"

    .line 1685
    .line 1686
    invoke-direct {v3, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1687
    .line 1688
    .line 1689
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    .line 1690
    .line 1691
    .line 1692
    move-result-object v1

    .line 1693
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 1694
    .line 1695
    .line 1696
    move-result-object v1

    .line 1697
    new-instance v2, LTa/o;

    .line 1698
    .line 1699
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v3

    .line 1703
    check-cast v3, Ljava/util/List;

    .line 1704
    .line 1705
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v3

    .line 1709
    check-cast v3, Ljava/lang/Number;

    .line 1710
    .line 1711
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 1712
    .line 1713
    .line 1714
    move-result v3

    .line 1715
    invoke-static {v3}, LI/e;->a(F)LI/c;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v3

    .line 1719
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v5

    .line 1723
    check-cast v5, Ljava/util/List;

    .line 1724
    .line 1725
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1726
    .line 1727
    .line 1728
    move-result-object v5

    .line 1729
    check-cast v5, Ljava/lang/Number;

    .line 1730
    .line 1731
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 1732
    .line 1733
    .line 1734
    move-result v5

    .line 1735
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v6

    .line 1739
    check-cast v6, Ljava/util/List;

    .line 1740
    .line 1741
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1742
    .line 1743
    .line 1744
    move-result-object v19

    .line 1745
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v6

    .line 1749
    check-cast v6, Ljava/util/List;

    .line 1750
    .line 1751
    const/4 v14, 0x1

    .line 1752
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v20

    .line 1756
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1757
    .line 1758
    .line 1759
    move-result-object v6

    .line 1760
    check-cast v6, Ljava/util/List;

    .line 1761
    .line 1762
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1763
    .line 1764
    .line 1765
    move-result-object v23

    .line 1766
    new-instance v18, LTa/E;

    .line 1767
    .line 1768
    const/16 v21, 0x708

    .line 1769
    .line 1770
    const/16 v22, 0x8fc

    .line 1771
    .line 1772
    const/16 v24, 0xb86

    .line 1773
    .line 1774
    invoke-direct/range {v18 .. v24}, LTa/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;I)V

    .line 1775
    .line 1776
    .line 1777
    invoke-static/range {v18 .. v18}, LI/m;->c(Loi/l;)LI/Z;

    .line 1778
    .line 1779
    .line 1780
    move-result-object v6

    .line 1781
    new-instance v7, LTa/b$d;

    .line 1782
    .line 1783
    const/4 v14, 0x0

    .line 1784
    invoke-direct {v7, v14, v3, v5, v6}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 1785
    .line 1786
    .line 1787
    invoke-static {v4, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v3

    .line 1791
    check-cast v3, Ljava/util/List;

    .line 1792
    .line 1793
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v3

    .line 1797
    check-cast v3, Ljava/lang/Number;

    .line 1798
    .line 1799
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 1800
    .line 1801
    .line 1802
    move-result v3

    .line 1803
    invoke-static {v3}, LI/e;->a(F)LI/c;

    .line 1804
    .line 1805
    .line 1806
    move-result-object v3

    .line 1807
    invoke-static {v4, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v5

    .line 1811
    check-cast v5, Ljava/util/List;

    .line 1812
    .line 1813
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v5

    .line 1817
    check-cast v5, Ljava/lang/Number;

    .line 1818
    .line 1819
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 1820
    .line 1821
    .line 1822
    move-result v5

    .line 1823
    invoke-static {v4, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1824
    .line 1825
    .line 1826
    move-result-object v6

    .line 1827
    check-cast v6, Ljava/util/List;

    .line 1828
    .line 1829
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1830
    .line 1831
    .line 1832
    move-result-object v22

    .line 1833
    invoke-static {v4, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1834
    .line 1835
    .line 1836
    move-result-object v6

    .line 1837
    check-cast v6, Ljava/util/List;

    .line 1838
    .line 1839
    const/4 v14, 0x1

    .line 1840
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1841
    .line 1842
    .line 1843
    move-result-object v23

    .line 1844
    invoke-static {v4, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v6

    .line 1848
    check-cast v6, Ljava/util/List;

    .line 1849
    .line 1850
    const/4 v14, 0x2

    .line 1851
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1852
    .line 1853
    .line 1854
    move-result-object v24

    .line 1855
    invoke-static {v4, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1856
    .line 1857
    .line 1858
    move-result-object v1

    .line 1859
    check-cast v1, Ljava/util/List;

    .line 1860
    .line 1861
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1862
    .line 1863
    .line 1864
    move-result-object v25

    .line 1865
    const/16 v20, 0xaf0

    .line 1866
    .line 1867
    const/16 v21, 0xbea

    .line 1868
    .line 1869
    const/16 v18, 0x41a

    .line 1870
    .line 1871
    const/16 v19, 0x708

    .line 1872
    .line 1873
    invoke-static/range {v18 .. v25}, LTa/G;->a(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)LI/Z;

    .line 1874
    .line 1875
    .line 1876
    move-result-object v1

    .line 1877
    new-instance v4, LTa/b$d;

    .line 1878
    .line 1879
    const/4 v14, 0x0

    .line 1880
    invoke-direct {v4, v14, v3, v5, v1}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 1881
    .line 1882
    .line 1883
    invoke-direct {v2, v7, v4}, LTa/o;-><init>(LTa/b$d;LTa/b$d;)V

    .line 1884
    .line 1885
    .line 1886
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1887
    .line 1888
    .line 1889
    move-result-object v1

    .line 1890
    const/high16 v26, 0x3f800000    # 1.0f

    .line 1891
    .line 1892
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1893
    .line 1894
    .line 1895
    move-result-object v3

    .line 1896
    filled-new-array {v1, v3, v1}, [Ljava/lang/Float;

    .line 1897
    .line 1898
    .line 1899
    move-result-object v1

    .line 1900
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1901
    .line 1902
    .line 1903
    move-result-object v1

    .line 1904
    new-instance v3, Lkotlin/Pair;

    .line 1905
    .line 1906
    invoke-direct {v3, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1907
    .line 1908
    .line 1909
    invoke-static {v3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 1910
    .line 1911
    .line 1912
    move-result-object v1

    .line 1913
    new-instance v3, LTa/k0;

    .line 1914
    .line 1915
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1916
    .line 1917
    .line 1918
    move-result-object v4

    .line 1919
    check-cast v4, Ljava/util/List;

    .line 1920
    .line 1921
    invoke-static {v4}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1922
    .line 1923
    .line 1924
    move-result-object v4

    .line 1925
    check-cast v4, Ljava/lang/Number;

    .line 1926
    .line 1927
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 1928
    .line 1929
    .line 1930
    move-result v4

    .line 1931
    invoke-static {v4}, LI/e;->a(F)LI/c;

    .line 1932
    .line 1933
    .line 1934
    move-result-object v4

    .line 1935
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1936
    .line 1937
    .line 1938
    move-result-object v5

    .line 1939
    check-cast v5, Ljava/util/List;

    .line 1940
    .line 1941
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1942
    .line 1943
    .line 1944
    move-result-object v5

    .line 1945
    check-cast v5, Ljava/lang/Number;

    .line 1946
    .line 1947
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 1948
    .line 1949
    .line 1950
    move-result v5

    .line 1951
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1952
    .line 1953
    .line 1954
    move-result-object v6

    .line 1955
    check-cast v6, Ljava/util/List;

    .line 1956
    .line 1957
    invoke-static {v6}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1958
    .line 1959
    .line 1960
    move-result-object v19

    .line 1961
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1962
    .line 1963
    .line 1964
    move-result-object v6

    .line 1965
    check-cast v6, Ljava/util/List;

    .line 1966
    .line 1967
    const/4 v14, 0x1

    .line 1968
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v20

    .line 1972
    invoke-static {v9, v1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 1973
    .line 1974
    .line 1975
    move-result-object v1

    .line 1976
    check-cast v1, Ljava/util/List;

    .line 1977
    .line 1978
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1979
    .line 1980
    .line 1981
    move-result-object v23

    .line 1982
    new-instance v18, LTa/E;

    .line 1983
    .line 1984
    const/16 v21, 0x5f5

    .line 1985
    .line 1986
    const/16 v22, 0xbea

    .line 1987
    .line 1988
    const/16 v24, 0xbea

    .line 1989
    .line 1990
    invoke-direct/range {v18 .. v24}, LTa/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;I)V

    .line 1991
    .line 1992
    .line 1993
    invoke-static/range {v18 .. v18}, LI/m;->c(Loi/l;)LI/Z;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v1

    .line 1997
    new-instance v6, LTa/b$d;

    .line 1998
    .line 1999
    const/4 v14, 0x0

    .line 2000
    invoke-direct {v6, v14, v4, v5, v1}, LTa/b$d;-><init>(FLI/c;FLI/A;)V

    .line 2001
    .line 2002
    .line 2003
    invoke-direct {v3, v6}, LTa/k0;-><init>(LTa/b$d;)V

    .line 2004
    .line 2005
    .line 2006
    new-instance v1, LVa/a;

    .line 2007
    .line 2008
    invoke-direct {v1, v2, v3, v0}, LVa/a;-><init>(LTa/o;LTa/k0;Ljava/util/List;)V

    .line 2009
    .line 2010
    .line 2011
    move-object/from16 v0, v40

    .line 2012
    .line 2013
    invoke-virtual {v0, v1}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 2014
    .line 2015
    .line 2016
    invoke-virtual {v0}, LM0/q;->size()I

    .line 2017
    .line 2018
    .line 2019
    move-result v2

    .line 2020
    const/4 v5, 0x4

    .line 2021
    if-le v2, v5, :cond_4

    .line 2022
    .line 2023
    const/4 v7, 0x0

    .line 2024
    invoke-virtual {v0, v7}, LM0/q;->remove(I)Ljava/lang/Object;

    .line 2025
    .line 2026
    .line 2027
    :cond_4
    new-instance v2, LVa/u$a$a;

    .line 2028
    .line 2029
    const/4 v3, 0x0

    .line 2030
    invoke-direct {v2, v1, v3}, LVa/u$a$a;-><init>(LVa/a;Lkotlin/coroutines/Continuation;)V

    .line 2031
    .line 2032
    .line 2033
    const/4 v1, 0x3

    .line 2034
    move-object/from16 v4, v39

    .line 2035
    .line 2036
    invoke-static {v4, v3, v3, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 2037
    .line 2038
    .line 2039
    move-object v5, v0

    .line 2040
    move-object v2, v4

    .line 2041
    move-wide/from16 v8, v36

    .line 2042
    .line 2043
    move-object/from16 v1, v38

    .line 2044
    .line 2045
    const/4 v3, 0x2

    .line 2046
    const/4 v4, 0x1

    .line 2047
    const-wide/16 v6, 0x0

    .line 2048
    .line 2049
    move-object/from16 v0, p0

    .line 2050
    .line 2051
    goto/16 :goto_0

    .line 2052
    .line 2053
    :cond_5
    move-object/from16 v38, v1

    .line 2054
    .line 2055
    move-object v4, v2

    .line 2056
    move-object v1, v0

    .line 2057
    move-object v0, v5

    .line 2058
    iput-object v4, v1, LVa/u$a;->c:Ljava/lang/Object;

    .line 2059
    .line 2060
    iput-wide v8, v1, LVa/u$a;->a:J

    .line 2061
    .line 2062
    const/4 v14, 0x1

    .line 2063
    iput v14, v1, LVa/u$a;->b:I

    .line 2064
    .line 2065
    const-wide/16 v2, 0x64

    .line 2066
    .line 2067
    invoke-static {v2, v3, v1}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v2

    .line 2071
    move-object/from16 v5, v38

    .line 2072
    .line 2073
    if-ne v2, v5, :cond_6

    .line 2074
    .line 2075
    goto :goto_3

    .line 2076
    :cond_6
    move-object v2, v4

    .line 2077
    :goto_2
    move-object v3, v5

    .line 2078
    move-object v5, v0

    .line 2079
    move-object v0, v1

    .line 2080
    move-object v1, v3

    .line 2081
    move v4, v14

    .line 2082
    const/4 v3, 0x2

    .line 2083
    const-wide/16 v6, 0x0

    .line 2084
    .line 2085
    goto/16 :goto_0

    .line 2086
    .line 2087
    :cond_7
    move-object v3, v1

    .line 2088
    move-object v1, v0

    .line 2089
    move-object v0, v5

    .line 2090
    move-object v5, v3

    .line 2091
    move v14, v4

    .line 2092
    move-object v4, v2

    .line 2093
    const-wide/16 v2, 0x64

    .line 2094
    .line 2095
    iput-object v4, v1, LVa/u$a;->c:Ljava/lang/Object;

    .line 2096
    .line 2097
    const/4 v6, 0x2

    .line 2098
    iput v6, v1, LVa/u$a;->b:I

    .line 2099
    .line 2100
    invoke-static {v2, v3, v1}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2101
    .line 2102
    .line 2103
    move-result-object v2

    .line 2104
    if-ne v2, v5, :cond_8

    .line 2105
    .line 2106
    :goto_3
    return-object v5

    .line 2107
    :cond_8
    move-object v2, v4

    .line 2108
    :goto_4
    move-object v3, v5

    .line 2109
    move-object v5, v0

    .line 2110
    move-object v0, v1

    .line 2111
    move-object v1, v3

    .line 2112
    move v3, v6

    .line 2113
    move v4, v14

    .line 2114
    const-wide/16 v6, 0x0

    .line 2115
    .line 2116
    const-wide/16 v8, 0x0

    .line 2117
    .line 2118
    goto/16 :goto_0

    .line 2119
    .line 2120
    :cond_9
    move-object v0, v5

    .line 2121
    invoke-virtual {v0}, LM0/q;->clear()V

    .line 2122
    .line 2123
    .line 2124
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2125
    .line 2126
    return-object v0
.end method
