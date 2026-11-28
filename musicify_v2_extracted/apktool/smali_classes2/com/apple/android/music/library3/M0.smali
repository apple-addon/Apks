.class public final Lcom/apple/android/music/library3/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Z

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/library3/M0;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/library3/M0;->b:Z

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/library3/M0;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LS/A;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v4, p3

    .line 13
    .line 14
    check-cast v4, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const-string v5, "$this$Card"

    .line 21
    .line 22
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    and-int/lit8 v2, v4, 0x11

    .line 26
    .line 27
    const/16 v4, 0x10

    .line 28
    .line 29
    if-ne v2, v4, :cond_1

    .line 30
    .line 31
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_5

    .line 42
    .line 43
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    const/high16 v4, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-static {v2, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    invoke-static {v5, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-interface {v3}, Lz0/n;->m()J

    .line 59
    .line 60
    .line 61
    move-result-wide v7

    .line 62
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-interface {v3}, Lz0/n;->q()Lz0/J0;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-static {v4, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 75
    .line 76
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 80
    .line 81
    invoke-interface {v3}, Lz0/n;->k()Lz0/c;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    if-eqz v10, :cond_a

    .line 86
    .line 87
    invoke-interface {v3}, Lz0/n;->G()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v3}, Lz0/n;->g()Z

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-eqz v10, :cond_2

    .line 95
    .line 96
    invoke-interface {v3, v9}, Lz0/n;->H(Loi/a;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-interface {v3}, Lz0/n;->r()V

    .line 101
    .line 102
    .line 103
    :goto_1
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 104
    .line 105
    invoke-static {v5, v9, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 109
    .line 110
    invoke-static {v8, v5, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 118
    .line 119
    invoke-static {v3, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 120
    .line 121
    .line 122
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 123
    .line 124
    invoke-static {v3, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 125
    .line 126
    .line 127
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 128
    .line 129
    invoke-static {v4, v5, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    iget-object v4, v0, Lcom/apple/android/music/library3/M0;->c:Lz0/t0;

    .line 133
    .line 134
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    check-cast v5, Ljava/lang/String;

    .line 139
    .line 140
    iget-object v5, v0, Lcom/apple/android/music/library3/M0;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 141
    .line 142
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 143
    .line 144
    .line 145
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 146
    .line 147
    .line 148
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    const v8, -0x9631266

    .line 153
    .line 154
    .line 155
    invoke-interface {v3, v8}, Lz0/n;->P(I)V

    .line 156
    .line 157
    .line 158
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 159
    .line 160
    invoke-interface {v3, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    check-cast v8, Landroid/content/res/Configuration;

    .line 165
    .line 166
    iget v8, v8, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 167
    .line 168
    int-to-float v8, v8

    .line 169
    invoke-static {v8, v3}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    const v9, -0x5b2a1cd4

    .line 174
    .line 175
    .line 176
    invoke-interface {v3, v9}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 180
    .line 181
    invoke-interface {v3, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    check-cast v9, Lbc/l;

    .line 186
    .line 187
    iget-object v9, v9, Lbc/l;->a:Loi/q;

    .line 188
    .line 189
    sget-object v10, LW8/c;->b:LW8/c;

    .line 190
    .line 191
    const/4 v11, 0x6

    .line 192
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    invoke-interface {v9, v10, v3, v12}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    check-cast v9, LW8/b;

    .line 201
    .line 202
    iget v9, v9, LW8/b;->c:F

    .line 203
    .line 204
    float-to-int v9, v9

    .line 205
    invoke-interface {v3}, Lz0/n;->J()V

    .line 206
    .line 207
    .line 208
    int-to-float v9, v9

    .line 209
    div-float/2addr v8, v9

    .line 210
    const/16 v9, 0x1e

    .line 211
    .line 212
    if-ne v7, v9, :cond_3

    .line 213
    .line 214
    int-to-float v7, v1

    .line 215
    div-float/2addr v8, v7

    .line 216
    :cond_3
    float-to-int v7, v8

    .line 217
    sget-object v8, Li7/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 218
    .line 219
    rem-int/lit8 v8, v7, 0x32

    .line 220
    .line 221
    if-eqz v8, :cond_4

    .line 222
    .line 223
    rsub-int/lit8 v8, v8, 0x32

    .line 224
    .line 225
    add-int/2addr v7, v8

    .line 226
    :cond_4
    int-to-float v7, v7

    .line 227
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    int-to-long v12, v8

    .line 232
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    int-to-long v7, v7

    .line 237
    const/16 v10, 0x20

    .line 238
    .line 239
    shl-long/2addr v12, v10

    .line 240
    const-wide v14, 0xffffffffL

    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    and-long/2addr v7, v14

    .line 246
    or-long/2addr v7, v12

    .line 247
    invoke-interface {v3}, Lz0/n;->J()V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 251
    .line 252
    .line 253
    move-result v10

    .line 254
    invoke-static {v2, v10, v6}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    const v10, -0x67e8faa2

    .line 259
    .line 260
    .line 261
    invoke-interface {v3, v10}, Lz0/n;->P(I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 265
    .line 266
    .line 267
    move-result v10

    .line 268
    if-ne v10, v11, :cond_5

    .line 269
    .line 270
    sget-object v10, La0/h;->a:La0/g;

    .line 271
    .line 272
    goto :goto_2

    .line 273
    :cond_5
    sget-object v10, LRb/n;->f:Lz0/E1;

    .line 274
    .line 275
    invoke-interface {v3, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v10

    .line 279
    check-cast v10, Lbc/f;

    .line 280
    .line 281
    iget-object v10, v10, Lbc/f;->g:La0/g;

    .line 282
    .line 283
    :goto_2
    invoke-interface {v3}, Lz0/n;->J()V

    .line 284
    .line 285
    .line 286
    invoke-static {v2, v10}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    check-cast v10, Ljava/lang/String;

    .line 295
    .line 296
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 297
    .line 298
    .line 299
    move-result v11

    .line 300
    if-ne v11, v9, :cond_6

    .line 301
    .line 302
    sget-object v9, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 303
    .line 304
    invoke-virtual {v9}, Lj7/a;->a()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v9

    .line 308
    goto :goto_3

    .line 309
    :cond_6
    sget-object v9, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 310
    .line 311
    invoke-virtual {v9}, Lj7/a;->a()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    :goto_3
    iget-boolean v0, v0, Lcom/apple/android/music/library3/M0;->b:Z

    .line 316
    .line 317
    if-eqz v0, :cond_7

    .line 318
    .line 319
    sget-object v0, Lm1/k$a;->d:Lm1/k$a$d;

    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_7
    sget-object v0, Lm1/k$a;->b:Lm1/k$a$e;

    .line 323
    .line 324
    :goto_4
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 325
    .line 326
    .line 327
    move-result v11

    .line 328
    invoke-static {v11, v3, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 329
    .line 330
    .line 331
    move-result-object v13

    .line 332
    new-instance v14, LU0/f;

    .line 333
    .line 334
    invoke-direct {v14, v7, v8}, LU0/f;-><init>(J)V

    .line 335
    .line 336
    .line 337
    const v6, -0x3c8042d6

    .line 338
    .line 339
    .line 340
    invoke-interface {v3, v6}, Lz0/n;->P(I)V

    .line 341
    .line 342
    .line 343
    invoke-interface {v3, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    invoke-interface {v3, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    or-int/2addr v6, v7

    .line 352
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    if-nez v6, :cond_8

    .line 357
    .line 358
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 359
    .line 360
    if-ne v7, v6, :cond_9

    .line 361
    .line 362
    :cond_8
    new-instance v7, LU5/J;

    .line 363
    .line 364
    invoke-direct {v7, v5, v1, v4}, LU5/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    invoke-interface {v3, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    :cond_9
    move-object v15, v7

    .line 371
    check-cast v15, Loi/l;

    .line 372
    .line 373
    invoke-interface {v3}, Lz0/n;->J()V

    .line 374
    .line 375
    .line 376
    const/16 v18, 0x8

    .line 377
    .line 378
    const/16 v19, 0x2d2

    .line 379
    .line 380
    const/4 v4, 0x0

    .line 381
    const/4 v7, 0x0

    .line 382
    move-object v6, v9

    .line 383
    const/4 v9, 0x0

    .line 384
    move-object v5, v10

    .line 385
    const/4 v10, 0x0

    .line 386
    const/4 v11, 0x3

    .line 387
    const/4 v12, 0x0

    .line 388
    const/16 v17, 0x0

    .line 389
    .line 390
    move-object v8, v0

    .line 391
    move-object/from16 v16, v3

    .line 392
    .line 393
    move-object v3, v2

    .line 394
    invoke-static/range {v3 .. v19}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 395
    .line 396
    .line 397
    invoke-interface/range {v16 .. v16}, Lz0/n;->u()V

    .line 398
    .line 399
    .line 400
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 401
    .line 402
    return-object v0

    .line 403
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 404
    .line 405
    .line 406
    const/4 v0, 0x0

    .line 407
    throw v0
.end method
