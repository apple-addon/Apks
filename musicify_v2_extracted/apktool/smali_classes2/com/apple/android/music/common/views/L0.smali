.class public final Lcom/apple/android/music/common/views/L0;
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
    c = "com.apple.android.music.common.views.VocalAttenuationControl$expandToDraggingState$1"
    f = "VocalAttenuationControl.kt"
    l = {
        0x45d,
        0x46e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/L0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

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
    new-instance p1, Lcom/apple/android/music/common/views/L0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/L0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/views/L0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/L0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/L0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/L0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/common/views/L0;->a:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/common/views/L0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    const-string v10, "vocalOn"

    .line 11
    .line 12
    const/4 v11, 0x2

    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    if-eq v2, v9, :cond_1

    .line 16
    .line 17
    if-ne v2, v11, :cond_0

    .line 18
    .line 19
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v2, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 40
    .line 41
    iget-object v6, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 42
    .line 43
    invoke-static {v6, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const/high16 v4, 0x3f800000    # 1.0f

    .line 47
    .line 48
    const v5, 0x3f733333    # 0.95f

    .line 49
    .line 50
    .line 51
    const/high16 v7, 0x3f800000    # 1.0f

    .line 52
    .line 53
    const/high16 v8, 0x3f800000    # 1.0f

    .line 54
    .line 55
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    new-instance v4, Landroid/animation/AnimatorSet;

    .line 60
    .line 61
    invoke-direct {v4}, Landroid/animation/AnimatorSet;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v2}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Landroid/animation/AnimatorSet;->start()V

    .line 68
    .line 69
    .line 70
    iput v9, v0, Lcom/apple/android/music/common/views/L0;->a:I

    .line 71
    .line 72
    invoke-static {v4, v9, v0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-ne v2, v1, :cond_3

    .line 77
    .line 78
    goto/16 :goto_2

    .line 79
    .line 80
    :cond_3
    :goto_0
    iget-object v2, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 81
    .line 82
    iget-object v6, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 83
    .line 84
    invoke-static {v6, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const v4, 0x3f733333    # 0.95f

    .line 88
    .line 89
    .line 90
    const/high16 v5, 0x3f800000    # 1.0f

    .line 91
    .line 92
    const/high16 v7, 0x3f800000    # 1.0f

    .line 93
    .line 94
    const/high16 v8, 0x3f800000    # 1.0f

    .line 95
    .line 96
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    new-instance v4, LQ2/c;

    .line 101
    .line 102
    iget-object v5, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 103
    .line 104
    iget-object v6, v5, Lq8/eg;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 105
    .line 106
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    int-to-float v6, v6

    .line 111
    invoke-direct {v4, v6}, LQ2/c;-><init>(F)V

    .line 112
    .line 113
    .line 114
    new-instance v6, LQ2/e;

    .line 115
    .line 116
    sget v7, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 117
    .line 118
    invoke-direct {v6, v7}, LQ2/e;-><init>(F)V

    .line 119
    .line 120
    .line 121
    const v7, 0x3f47ae14    # 0.78f

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6, v7}, LQ2/e;->a(F)V

    .line 125
    .line 126
    .line 127
    const v8, 0x443b8000    # 750.0f

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6, v8}, LQ2/e;->b(F)V

    .line 131
    .line 132
    .line 133
    new-instance v10, LN7/b;

    .line 134
    .line 135
    new-instance v12, LQ2/d;

    .line 136
    .line 137
    invoke-direct {v12, v4}, LQ2/d;-><init>(LQ2/c;)V

    .line 138
    .line 139
    .line 140
    const/4 v4, 0x0

    .line 141
    iput v4, v12, LQ2/b;->a:F

    .line 142
    .line 143
    iput v4, v12, LQ2/b;->h:F

    .line 144
    .line 145
    iput-object v6, v12, LQ2/d;->s:LQ2/e;

    .line 146
    .line 147
    new-instance v6, Lcom/apple/android/music/common/views/F0;

    .line 148
    .line 149
    invoke-direct {v6, v3}, Lcom/apple/android/music/common/views/F0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v12, v6}, LQ2/b;->b(LQ2/b$j;)V

    .line 153
    .line 154
    .line 155
    const/4 v6, 0x0

    .line 156
    invoke-direct {v10, v12, v6}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    new-instance v12, LQ2/c;

    .line 160
    .line 161
    iget-object v13, v5, Lq8/eg;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 162
    .line 163
    invoke-virtual {v13}, Landroid/view/View;->getWidth()I

    .line 164
    .line 165
    .line 166
    move-result v13

    .line 167
    int-to-float v13, v13

    .line 168
    invoke-direct {v12, v13}, LQ2/c;-><init>(F)V

    .line 169
    .line 170
    .line 171
    new-instance v13, LQ2/e;

    .line 172
    .line 173
    sget v14, Lcom/apple/android/music/common/views/VocalAttenuationControl;->g0:F

    .line 174
    .line 175
    invoke-direct {v13, v14}, LQ2/e;-><init>(F)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v13, v7}, LQ2/e;->a(F)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v13, v8}, LQ2/e;->b(F)V

    .line 182
    .line 183
    .line 184
    new-instance v14, LN7/b;

    .line 185
    .line 186
    new-instance v15, LQ2/d;

    .line 187
    .line 188
    invoke-direct {v15, v12}, LQ2/d;-><init>(LQ2/c;)V

    .line 189
    .line 190
    .line 191
    iput v4, v15, LQ2/b;->a:F

    .line 192
    .line 193
    iput v4, v15, LQ2/b;->h:F

    .line 194
    .line 195
    iput-object v13, v15, LQ2/d;->s:LQ2/e;

    .line 196
    .line 197
    new-instance v12, Lcom/apple/android/music/common/views/G0;

    .line 198
    .line 199
    invoke-direct {v12, v3}, Lcom/apple/android/music/common/views/G0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v15, v12}, LQ2/b;->b(LQ2/b$j;)V

    .line 203
    .line 204
    .line 205
    invoke-direct {v14, v15, v6}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    new-instance v12, LQ2/c;

    .line 209
    .line 210
    iget-object v13, v5, Lq8/eg;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 211
    .line 212
    invoke-virtual {v13}, Lcom/google/android/material/card/MaterialCardView;->getRadius()F

    .line 213
    .line 214
    .line 215
    move-result v13

    .line 216
    invoke-direct {v12, v13}, LQ2/c;-><init>(F)V

    .line 217
    .line 218
    .line 219
    new-instance v13, LQ2/e;

    .line 220
    .line 221
    sget v15, Lcom/apple/android/music/common/views/VocalAttenuationControl;->c0:F

    .line 222
    .line 223
    invoke-direct {v13, v15}, LQ2/e;-><init>(F)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v13, v7}, LQ2/e;->a(F)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v13, v8}, LQ2/e;->b(F)V

    .line 230
    .line 231
    .line 232
    new-instance v15, LN7/b;

    .line 233
    .line 234
    new-instance v9, LQ2/d;

    .line 235
    .line 236
    invoke-direct {v9, v12}, LQ2/d;-><init>(LQ2/c;)V

    .line 237
    .line 238
    .line 239
    iput v4, v9, LQ2/b;->a:F

    .line 240
    .line 241
    iput v4, v9, LQ2/b;->h:F

    .line 242
    .line 243
    iput-object v13, v9, LQ2/d;->s:LQ2/e;

    .line 244
    .line 245
    new-instance v12, Lcom/apple/android/music/common/views/u0;

    .line 246
    .line 247
    invoke-direct {v12, v3}, Lcom/apple/android/music/common/views/u0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v9, v12}, LQ2/b;->b(LQ2/b$j;)V

    .line 251
    .line 252
    .line 253
    invoke-direct {v15, v9, v6}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    new-instance v9, LQ2/c;

    .line 257
    .line 258
    iget-object v5, v5, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 259
    .line 260
    invoke-virtual {v5}, Lcom/apple/android/music/common/views/MaskingView;->getDrawableMask()Landroid/graphics/drawable/Drawable;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    if-eqz v5, :cond_4

    .line 265
    .line 266
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    int-to-float v5, v5

    .line 271
    goto :goto_1

    .line 272
    :cond_4
    move v5, v4

    .line 273
    :goto_1
    invoke-direct {v9, v5}, LQ2/c;-><init>(F)V

    .line 274
    .line 275
    .line 276
    new-instance v5, LQ2/e;

    .line 277
    .line 278
    sget v12, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e0:F

    .line 279
    .line 280
    invoke-direct {v5, v12}, LQ2/e;-><init>(F)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v5, v7}, LQ2/e;->a(F)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v5, v8}, LQ2/e;->b(F)V

    .line 287
    .line 288
    .line 289
    new-instance v7, LN7/b;

    .line 290
    .line 291
    new-instance v12, LQ2/d;

    .line 292
    .line 293
    invoke-direct {v12, v9}, LQ2/d;-><init>(LQ2/c;)V

    .line 294
    .line 295
    .line 296
    iput v4, v12, LQ2/b;->a:F

    .line 297
    .line 298
    iput v4, v12, LQ2/b;->h:F

    .line 299
    .line 300
    iput-object v5, v12, LQ2/d;->s:LQ2/e;

    .line 301
    .line 302
    new-instance v5, Lcom/apple/android/music/common/views/v0;

    .line 303
    .line 304
    invoke-direct {v5, v3}, Lcom/apple/android/music/common/views/v0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v12, v5}, LQ2/b;->b(LQ2/b$j;)V

    .line 308
    .line 309
    .line 310
    invoke-direct {v7, v12, v6}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    new-instance v5, LQ2/c;

    .line 314
    .line 315
    invoke-direct {v5, v4}, LQ2/c;-><init>(F)V

    .line 316
    .line 317
    .line 318
    new-instance v9, LQ2/e;

    .line 319
    .line 320
    const/high16 v12, 0x3f800000    # 1.0f

    .line 321
    .line 322
    invoke-direct {v9, v12}, LQ2/e;-><init>(F)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v9, v12}, LQ2/e;->a(F)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v9, v8}, LQ2/e;->b(F)V

    .line 329
    .line 330
    .line 331
    new-instance v8, LN7/b;

    .line 332
    .line 333
    new-instance v13, LQ2/d;

    .line 334
    .line 335
    invoke-direct {v13, v5}, LQ2/d;-><init>(LQ2/c;)V

    .line 336
    .line 337
    .line 338
    const/high16 v5, 0x3b800000    # 0.00390625f

    .line 339
    .line 340
    iput v5, v13, LQ2/b;->j:F

    .line 341
    .line 342
    iput v4, v13, LQ2/b;->a:F

    .line 343
    .line 344
    iput v4, v13, LQ2/b;->h:F

    .line 345
    .line 346
    iput v12, v13, LQ2/b;->g:F

    .line 347
    .line 348
    iput-object v9, v13, LQ2/d;->s:LQ2/e;

    .line 349
    .line 350
    new-instance v4, Lcom/apple/android/music/common/views/K0;

    .line 351
    .line 352
    invoke-direct {v4, v3}, Lcom/apple/android/music/common/views/K0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v13, v4}, LQ2/b;->b(LQ2/b$j;)V

    .line 356
    .line 357
    .line 358
    invoke-direct {v8, v13, v6}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    filled-new-array {v14, v10, v15, v7, v8}, [LN7/b;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    check-cast v3, Ljava/util/Collection;

    .line 370
    .line 371
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 372
    .line 373
    .line 374
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 375
    .line 376
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v3, v2}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v3}, Landroid/animation/AnimatorSet;->start()V

    .line 383
    .line 384
    .line 385
    iput v11, v0, Lcom/apple/android/music/common/views/L0;->a:I

    .line 386
    .line 387
    const/4 v2, 0x1

    .line 388
    invoke-static {v3, v2, v0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    if-ne v0, v1, :cond_5

    .line 393
    .line 394
    :goto_2
    return-object v1

    .line 395
    :cond_5
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 396
    .line 397
    return-object v0
.end method
