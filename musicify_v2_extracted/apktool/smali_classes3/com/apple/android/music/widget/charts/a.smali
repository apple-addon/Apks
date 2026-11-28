.class public final Lcom/apple/android/music/widget/charts/a;
.super Lmc/v;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/widget/charts/a$g;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/widget/charts/a;",
        "Lmc/v;",
        "<init>",
        "()V",
        "g",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lmc/v;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/widget/charts/a$h;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/widget/charts/a$h;-><init>(Lcom/apple/android/music/widget/charts/a;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/widget/charts/a$i;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/apple/android/music/widget/charts/a$i;-><init>(Lcom/apple/android/music/widget/charts/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/widget/charts/a$j;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lcom/apple/android/music/widget/charts/a$j;-><init>(Lcom/apple/android/music/widget/charts/a;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/widget/charts/a;->a:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    const v1, -0x35081c90    # -8122808.0f

    .line 6
    .line 7
    .line 8
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    const/4 v7, 0x0

    .line 13
    invoke-static {v7, v4, v1}, LU/O;->a(ILz0/n;I)LU/L;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 18
    .line 19
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lbc/l;

    .line 24
    .line 25
    iget v10, v1, Lbc/l;->b:F

    .line 26
    .line 27
    sget-object v1, LSb/v;->a:LSb/v;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    const/16 v2, 0x186

    .line 34
    .line 35
    const/4 v15, 0x2

    .line 36
    invoke-static {v7, v1, v4, v2, v15}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Lp1/o0;->i:Lz0/E1;

    .line 41
    .line 42
    invoke-interface {v4, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, LT0/o;

    .line 47
    .line 48
    sget-object v3, Lp1/o0;->p:Lz0/E1;

    .line 49
    .line 50
    invoke-interface {v4, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lp1/a1;

    .line 55
    .line 56
    iget-object v5, v8, LU/L;->i:LO/D;

    .line 57
    .line 58
    invoke-virtual {v5}, LO/D;->b()Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const v6, -0x2600311a    # -9.000451E15f

    .line 67
    .line 68
    .line 69
    invoke-interface {v4, v6}, Lz0/n;->P(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v4, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    invoke-interface {v4, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    or-int/2addr v6, v9

    .line 81
    invoke-interface {v4, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    or-int/2addr v6, v9

    .line 86
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    const/4 v12, 0x0

    .line 93
    if-nez v6, :cond_0

    .line 94
    .line 95
    if-ne v9, v11, :cond_1

    .line 96
    .line 97
    :cond_0
    new-instance v9, Lcom/apple/android/music/widget/charts/a$a;

    .line 98
    .line 99
    invoke-direct {v9, v8, v2, v3, v12}, Lcom/apple/android/music/widget/charts/a$a;-><init>(LU/L;LT0/o;Lp1/a1;Lkotlin/coroutines/Continuation;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v4, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    check-cast v9, Loi/p;

    .line 106
    .line 107
    invoke-interface {v4}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    invoke-static {v5, v9, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 114
    .line 115
    const/high16 v2, 0x3f800000    # 1.0f

    .line 116
    .line 117
    invoke-static {v9, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    sget-object v5, LS/e;->c:LS/e$l;

    .line 122
    .line 123
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 124
    .line 125
    invoke-static {v5, v6, v4, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    invoke-interface {v4}, Lz0/n;->m()J

    .line 130
    .line 131
    .line 132
    move-result-wide v16

    .line 133
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->hashCode(J)I

    .line 134
    .line 135
    .line 136
    move-result v14

    .line 137
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-static {v3, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 146
    .line 147
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 151
    .line 152
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 153
    .line 154
    .line 155
    move-result-object v17

    .line 156
    if-eqz v17, :cond_a

    .line 157
    .line 158
    invoke-interface {v4}, Lz0/n;->G()V

    .line 159
    .line 160
    .line 161
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 162
    .line 163
    .line 164
    move-result v17

    .line 165
    if-eqz v17, :cond_2

    .line 166
    .line 167
    invoke-interface {v4, v15}, Lz0/n;->H(Loi/a;)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 172
    .line 173
    .line 174
    :goto_0
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 175
    .line 176
    invoke-static {v13, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 180
    .line 181
    invoke-static {v2, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 182
    .line 183
    .line 184
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    sget-object v14, Lo1/g$a;->g:Lo1/g$a$b;

    .line 189
    .line 190
    invoke-static {v4, v2, v14}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 191
    .line 192
    .line 193
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 194
    .line 195
    invoke-static {v4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 196
    .line 197
    .line 198
    move-object/from16 v18, v13

    .line 199
    .line 200
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 201
    .line 202
    invoke-static {v3, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    iget v1, v1, LS/T0;->c:F

    .line 206
    .line 207
    move-object v3, v13

    .line 208
    const/4 v13, 0x0

    .line 209
    move-object/from16 v19, v14

    .line 210
    .line 211
    const/16 v14, 0x8

    .line 212
    .line 213
    move-object/from16 v20, v12

    .line 214
    .line 215
    move v12, v10

    .line 216
    move-object/from16 v21, v11

    .line 217
    .line 218
    move v11, v1

    .line 219
    move-object/from16 v1, v19

    .line 220
    .line 221
    move-object/from16 v19, v8

    .line 222
    .line 223
    move-object v8, v3

    .line 224
    move-object/from16 v3, v18

    .line 225
    .line 226
    move-object/from16 v18, v21

    .line 227
    .line 228
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v9

    .line 232
    move v11, v10

    .line 233
    const/4 v10, 0x0

    .line 234
    invoke-static {v5, v6, v4, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-interface {v4}, Lz0/n;->m()J

    .line 239
    .line 240
    .line 241
    move-result-wide v12

    .line 242
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    invoke-static {v9, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 255
    .line 256
    .line 257
    move-result-object v12

    .line 258
    if-eqz v12, :cond_9

    .line 259
    .line 260
    invoke-interface {v4}, Lz0/n;->G()V

    .line 261
    .line 262
    .line 263
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 264
    .line 265
    .line 266
    move-result v12

    .line 267
    if-eqz v12, :cond_3

    .line 268
    .line 269
    invoke-interface {v4, v15}, Lz0/n;->H(Loi/a;)V

    .line 270
    .line 271
    .line 272
    goto :goto_1

    .line 273
    :cond_3
    invoke-interface {v4}, Lz0/n;->r()V

    .line 274
    .line 275
    .line 276
    :goto_1
    invoke-static {v5, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 277
    .line 278
    .line 279
    invoke-static {v10, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    invoke-static {v6, v4, v1, v4, v2}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 283
    .line 284
    .line 285
    invoke-static {v9, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 286
    .line 287
    .line 288
    sget-object v1, LBa/C;->a:LBa/C;

    .line 289
    .line 290
    const v2, 0x7f1401e7

    .line 291
    .line 292
    .line 293
    invoke-static {v4, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    const/4 v6, 0x2

    .line 298
    const/4 v3, 0x0

    .line 299
    const/16 v5, 0x180

    .line 300
    .line 301
    move-object/from16 v7, v18

    .line 302
    .line 303
    const/high16 v8, 0x3f800000    # 1.0f

    .line 304
    .line 305
    invoke-virtual/range {v1 .. v6}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0}, Lcom/apple/android/music/widget/charts/a;->g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-virtual {v1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getSearchQuery()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    const v2, 0x130b6ec5

    .line 317
    .line 318
    .line 319
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 320
    .line 321
    .line 322
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    if-nez v2, :cond_4

    .line 331
    .line 332
    if-ne v3, v7, :cond_5

    .line 333
    .line 334
    :cond_4
    new-instance v3, LR4/i;

    .line 335
    .line 336
    const/16 v2, 0xd

    .line 337
    .line 338
    invoke-direct {v3, v0, v2}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 339
    .line 340
    .line 341
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    :cond_5
    check-cast v3, Loi/l;

    .line 345
    .line 346
    invoke-interface {v4}, Lz0/n;->J()V

    .line 347
    .line 348
    .line 349
    const/4 v10, 0x0

    .line 350
    invoke-virtual {v0, v1, v3, v4, v10}, Lcom/apple/android/music/widget/charts/a;->e1(Ljava/lang/String;Loi/l;Lz0/n;I)V

    .line 351
    .line 352
    .line 353
    invoke-interface {v4}, Lz0/n;->u()V

    .line 354
    .line 355
    .line 356
    float-to-double v1, v8

    .line 357
    const-wide/16 v5, 0x0

    .line 358
    .line 359
    cmpl-double v1, v1, v5

    .line 360
    .line 361
    if-lez v1, :cond_6

    .line 362
    .line 363
    goto :goto_2

    .line 364
    :cond_6
    const-string v1, "invalid weight; must be greater than zero"

    .line 365
    .line 366
    invoke-static {v1}, LT/a;->a(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    :goto_2
    new-instance v1, LS/x0;

    .line 370
    .line 371
    const/4 v2, 0x1

    .line 372
    invoke-direct {v1, v8, v2}, LS/x0;-><init>(FZ)V

    .line 373
    .line 374
    .line 375
    invoke-static {v1}, LBh/b;->g(LO0/i;)LO0/i;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    const v2, 0x7f0700e6

    .line 380
    .line 381
    .line 382
    invoke-static {v4, v2}, LE1/M;->f(Lz0/n;I)F

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    const/16 v3, 0x30

    .line 387
    .line 388
    const/4 v10, 0x0

    .line 389
    invoke-static {v2, v4, v3, v10}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    const/4 v3, 0x2

    .line 394
    invoke-static {v11, v3}, LS/O0;->a(FI)LS/T0;

    .line 395
    .line 396
    .line 397
    move-result-object v3

    .line 398
    invoke-static {v2, v3, v4}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    const v3, 0x3931696

    .line 403
    .line 404
    .line 405
    invoke-interface {v4, v3}, Lz0/n;->P(I)V

    .line 406
    .line 407
    .line 408
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    if-nez v3, :cond_7

    .line 417
    .line 418
    if-ne v5, v7, :cond_8

    .line 419
    .line 420
    :cond_7
    new-instance v5, LL0/g;

    .line 421
    .line 422
    const/16 v3, 0x9

    .line 423
    .line 424
    invoke-direct {v5, v0, v3}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 425
    .line 426
    .line 427
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    :cond_8
    move-object v8, v5

    .line 431
    check-cast v8, Loi/l;

    .line 432
    .line 433
    invoke-interface {v4}, Lz0/n;->J()V

    .line 434
    .line 435
    .line 436
    const/4 v6, 0x0

    .line 437
    const/4 v7, 0x0

    .line 438
    const/4 v3, 0x0

    .line 439
    const/4 v4, 0x0

    .line 440
    const/4 v5, 0x0

    .line 441
    const/4 v10, 0x0

    .line 442
    const/16 v11, 0x1f8

    .line 443
    .line 444
    move-object/from16 v9, p1

    .line 445
    .line 446
    move-object v0, v1

    .line 447
    move-object/from16 v1, v19

    .line 448
    .line 449
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 450
    .line 451
    .line 452
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    .line 453
    .line 454
    .line 455
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 456
    .line 457
    .line 458
    return-void

    .line 459
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 460
    .line 461
    .line 462
    throw v20

    .line 463
    :cond_a
    move-object/from16 v20, v12

    .line 464
    .line 465
    invoke-static {}, LNj/K;->g()V

    .line 466
    .line 467
    .line 468
    throw v20
.end method

.method public final e1(Ljava/lang/String;Loi/l;Lz0/n;I)V
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x11b9f67a

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p3

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v15

    .line 14
    const/4 v2, 0x6

    .line 15
    and-int/lit8 v3, p4, 0x6

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int v3, p4, v3

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move/from16 v3, p4

    .line 32
    .line 33
    :goto_1
    and-int/lit8 v4, p4, 0x30

    .line 34
    .line 35
    if-nez v4, :cond_3

    .line 36
    .line 37
    invoke-virtual {v15, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const/16 v4, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v4, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v3, v4

    .line 49
    :cond_3
    move/from16 v28, v3

    .line 50
    .line 51
    and-int/lit8 v3, v28, 0x13

    .line 52
    .line 53
    const/16 v4, 0x12

    .line 54
    .line 55
    if-ne v3, v4, :cond_5

    .line 56
    .line 57
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    move-object v8, v15

    .line 68
    goto/16 :goto_a

    .line 69
    .line 70
    :cond_5
    :goto_3
    sget-object v3, Lp1/o0;->p:Lz0/E1;

    .line 71
    .line 72
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    move-object v11, v3

    .line 77
    check-cast v11, Lp1/a1;

    .line 78
    .line 79
    const v3, 0x7f1408ce

    .line 80
    .line 81
    .line 82
    invoke-static {v15, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v12

    .line 86
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 87
    .line 88
    const/high16 v14, 0x3f800000    # 1.0f

    .line 89
    .line 90
    invoke-static {v13, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const v4, 0x7f07050d

    .line 95
    .line 96
    .line 97
    invoke-static {v15, v4}, LE1/M;->f(Lz0/n;I)F

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    const/4 v5, 0x0

    .line 102
    const/4 v6, 0x1

    .line 103
    invoke-static {v3, v5, v4, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    const v4, 0x7f0700d8

    .line 108
    .line 109
    .line 110
    invoke-static {v15, v4}, LE1/M;->f(Lz0/n;I)F

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    invoke-static {v4}, La0/h;->a(F)La0/g;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {v3, v4}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 123
    .line 124
    invoke-virtual {v15, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Lbc/a;

    .line 129
    .line 130
    iget-wide v7, v5, Lbc/a;->q:J

    .line 131
    .line 132
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 133
    .line 134
    invoke-static {v3, v7, v8, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    const v5, 0x7f070585

    .line 139
    .line 140
    .line 141
    invoke-static {v15, v5}, LE1/M;->f(Lz0/n;I)F

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    sget v7, Lcom/apple/android/music/widget/charts/a$g;->a:F

    .line 146
    .line 147
    invoke-static {v3, v5, v7}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 152
    .line 153
    const/4 v7, 0x0

    .line 154
    invoke-static {v5, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    iget-wide v9, v15, Lz0/q;->T:J

    .line 159
    .line 160
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    invoke-static {v3, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 173
    .line 174
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 178
    .line 179
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 180
    .line 181
    .line 182
    iget-boolean v6, v15, Lz0/q;->S:Z

    .line 183
    .line 184
    if-eqz v6, :cond_6

    .line 185
    .line 186
    invoke-virtual {v15, v14}, Lz0/q;->H(Loi/a;)V

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_6
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 191
    .line 192
    .line 193
    :goto_4
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 194
    .line 195
    invoke-static {v8, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 196
    .line 197
    .line 198
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 199
    .line 200
    invoke-static {v10, v8, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 201
    .line 202
    .line 203
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 208
    .line 209
    invoke-static {v15, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 210
    .line 211
    .line 212
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 213
    .line 214
    invoke-static {v15, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 215
    .line 216
    .line 217
    move-object/from16 v17, v5

    .line 218
    .line 219
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 220
    .line 221
    invoke-static {v3, v5, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 225
    .line 226
    sget-object v18, LS/e;->a:LS/e$k;

    .line 227
    .line 228
    sget v18, Lcom/apple/android/music/widget/charts/a$g;->b:F

    .line 229
    .line 230
    invoke-static/range {v18 .. v18}, LS/e;->g(F)LS/e$j;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    const/16 v2, 0x36

    .line 235
    .line 236
    invoke-static {v7, v3, v15, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    iget-wide v0, v15, Lz0/q;->T:J

    .line 241
    .line 242
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-static {v13, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 255
    .line 256
    .line 257
    iget-boolean v7, v15, Lz0/q;->S:Z

    .line 258
    .line 259
    if-eqz v7, :cond_7

    .line 260
    .line 261
    invoke-virtual {v15, v14}, Lz0/q;->H(Loi/a;)V

    .line 262
    .line 263
    .line 264
    goto :goto_5

    .line 265
    :cond_7
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 266
    .line 267
    .line 268
    :goto_5
    invoke-static {v2, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 269
    .line 270
    .line 271
    invoke-static {v1, v8, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 272
    .line 273
    .line 274
    invoke-static {v0, v15, v10, v15, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v3, v5, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 278
    .line 279
    .line 280
    const v0, 0x7f080636

    .line 281
    .line 282
    .line 283
    const/4 v1, 0x6

    .line 284
    invoke-static {v0, v15, v1}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    invoke-virtual {v15, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    check-cast v0, Lbc/a;

    .line 293
    .line 294
    iget-wide v0, v0, Lbc/a;->A:J

    .line 295
    .line 296
    move-object v2, v4

    .line 297
    const/4 v4, 0x0

    .line 298
    move-object v7, v5

    .line 299
    const/4 v5, 0x0

    .line 300
    move-object/from16 v18, v9

    .line 301
    .line 302
    const/16 v9, 0x38

    .line 303
    .line 304
    move-object/from16 v20, v10

    .line 305
    .line 306
    const/4 v10, 0x4

    .line 307
    move-object/from16 v29, v6

    .line 308
    .line 309
    move-object/from16 v33, v7

    .line 310
    .line 311
    move-object/from16 v30, v8

    .line 312
    .line 313
    move-object v8, v15

    .line 314
    move-object/from16 v32, v18

    .line 315
    .line 316
    move-object/from16 v31, v20

    .line 317
    .line 318
    const/4 v15, 0x0

    .line 319
    move-wide v6, v0

    .line 320
    move-object/from16 v1, v17

    .line 321
    .line 322
    const/4 v0, 0x1

    .line 323
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 324
    .line 325
    .line 326
    const/high16 v3, 0x3f800000    # 1.0f

    .line 327
    .line 328
    float-to-double v4, v3

    .line 329
    const-wide/16 v6, 0x0

    .line 330
    .line 331
    cmpl-double v4, v4, v6

    .line 332
    .line 333
    if-lez v4, :cond_8

    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_8
    const-string v4, "invalid weight; must be greater than zero"

    .line 337
    .line 338
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    :goto_6
    new-instance v4, LS/x0;

    .line 342
    .line 343
    invoke-direct {v4, v3, v0}, LS/x0;-><init>(FZ)V

    .line 344
    .line 345
    .line 346
    invoke-static {v1, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    iget-wide v5, v8, Lz0/q;->T:J

    .line 351
    .line 352
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 353
    .line 354
    .line 355
    move-result v5

    .line 356
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 357
    .line 358
    .line 359
    move-result-object v6

    .line 360
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 365
    .line 366
    .line 367
    iget-boolean v7, v8, Lz0/q;->S:Z

    .line 368
    .line 369
    if-eqz v7, :cond_9

    .line 370
    .line 371
    invoke-virtual {v8, v14}, Lz0/q;->H(Loi/a;)V

    .line 372
    .line 373
    .line 374
    :goto_7
    move-object/from16 v7, v29

    .line 375
    .line 376
    goto :goto_8

    .line 377
    :cond_9
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 378
    .line 379
    .line 380
    goto :goto_7

    .line 381
    :goto_8
    invoke-static {v1, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 382
    .line 383
    .line 384
    move-object/from16 v1, v30

    .line 385
    .line 386
    invoke-static {v6, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 387
    .line 388
    .line 389
    move-object/from16 v1, v31

    .line 390
    .line 391
    move-object/from16 v6, v32

    .line 392
    .line 393
    invoke-static {v5, v8, v1, v8, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 394
    .line 395
    .line 396
    move-object/from16 v7, v33

    .line 397
    .line 398
    invoke-static {v4, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 399
    .line 400
    .line 401
    const v1, -0x433cf89d

    .line 402
    .line 403
    .line 404
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 405
    .line 406
    .line 407
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    if-nez v1, :cond_a

    .line 412
    .line 413
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 414
    .line 415
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    check-cast v1, Lbc/g;

    .line 420
    .line 421
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 422
    .line 423
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 424
    .line 425
    .line 426
    move-result-object v23

    .line 427
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    check-cast v1, Lbc/a;

    .line 432
    .line 433
    iget-wide v5, v1, Lbc/a;->A:J

    .line 434
    .line 435
    const/16 v22, 0x0

    .line 436
    .line 437
    const/16 v25, 0x0

    .line 438
    .line 439
    const/4 v4, 0x0

    .line 440
    move-object/from16 v24, v8

    .line 441
    .line 442
    const-wide/16 v7, 0x0

    .line 443
    .line 444
    const/4 v9, 0x0

    .line 445
    const/4 v10, 0x0

    .line 446
    move-object v1, v11

    .line 447
    const/4 v11, 0x0

    .line 448
    move/from16 v16, v3

    .line 449
    .line 450
    move-object v3, v12

    .line 451
    move-object v14, v13

    .line 452
    const-wide/16 v12, 0x0

    .line 453
    .line 454
    move-object/from16 v17, v14

    .line 455
    .line 456
    const/4 v14, 0x0

    .line 457
    move/from16 v19, v15

    .line 458
    .line 459
    const/4 v15, 0x0

    .line 460
    move/from16 v20, v16

    .line 461
    .line 462
    move-object/from16 v18, v17

    .line 463
    .line 464
    const-wide/16 v16, 0x0

    .line 465
    .line 466
    move-object/from16 v21, v18

    .line 467
    .line 468
    const/16 v18, 0x0

    .line 469
    .line 470
    move/from16 v26, v19

    .line 471
    .line 472
    const/16 v19, 0x0

    .line 473
    .line 474
    move/from16 v27, v20

    .line 475
    .line 476
    const/16 v20, 0x0

    .line 477
    .line 478
    move-object/from16 v29, v21

    .line 479
    .line 480
    const/16 v21, 0x0

    .line 481
    .line 482
    move/from16 v30, v26

    .line 483
    .line 484
    const/16 v26, 0x0

    .line 485
    .line 486
    move/from16 v31, v27

    .line 487
    .line 488
    const v27, 0x1fffa

    .line 489
    .line 490
    .line 491
    move/from16 v0, v30

    .line 492
    .line 493
    move-object/from16 v30, v1

    .line 494
    .line 495
    move v1, v0

    .line 496
    move-object/from16 v0, v29

    .line 497
    .line 498
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 499
    .line 500
    .line 501
    move-object/from16 v8, v24

    .line 502
    .line 503
    goto :goto_9

    .line 504
    :cond_a
    move-object/from16 v30, v11

    .line 505
    .line 506
    move-object v0, v13

    .line 507
    move v1, v15

    .line 508
    :goto_9
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 509
    .line 510
    .line 511
    const/high16 v3, 0x3f800000    # 1.0f

    .line 512
    .line 513
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 518
    .line 519
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    check-cast v3, Lbc/g;

    .line 524
    .line 525
    iget-object v3, v3, Lbc/g;->l:Lg8/a;

    .line 526
    .line 527
    invoke-virtual {v3, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 528
    .line 529
    .line 530
    move-result-object v9

    .line 531
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    check-cast v3, Lbc/a;

    .line 536
    .line 537
    iget-wide v10, v3, Lbc/a;->z:J

    .line 538
    .line 539
    const/16 v23, 0x0

    .line 540
    .line 541
    const/16 v24, 0x0

    .line 542
    .line 543
    const-wide/16 v12, 0x0

    .line 544
    .line 545
    const/4 v14, 0x0

    .line 546
    const/4 v15, 0x0

    .line 547
    const-wide/16 v16, 0x0

    .line 548
    .line 549
    const/16 v18, 0x0

    .line 550
    .line 551
    const/16 v19, 0x0

    .line 552
    .line 553
    const-wide/16 v20, 0x0

    .line 554
    .line 555
    const/16 v22, 0x0

    .line 556
    .line 557
    const v25, 0xfffffe

    .line 558
    .line 559
    .line 560
    invoke-static/range {v9 .. v25}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    new-instance v13, LV0/i0;

    .line 565
    .line 566
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    check-cast v2, Lbc/a;

    .line 571
    .line 572
    iget-wide v2, v2, Lbc/a;->J:J

    .line 573
    .line 574
    invoke-direct {v13, v2, v3}, LV0/i0;-><init>(J)V

    .line 575
    .line 576
    .line 577
    new-instance v5, Lb0/T0;

    .line 578
    .line 579
    const/16 v2, 0x77

    .line 580
    .line 581
    const/4 v3, 0x3

    .line 582
    invoke-direct {v5, v1, v1, v3, v2}, Lb0/T0;-><init>(IIII)V

    .line 583
    .line 584
    .line 585
    const v2, -0x433c817b

    .line 586
    .line 587
    .line 588
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    .line 589
    .line 590
    .line 591
    move-object/from16 v3, v30

    .line 592
    .line 593
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v2

    .line 597
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v6

    .line 601
    if-nez v2, :cond_b

    .line 602
    .line 603
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 604
    .line 605
    if-ne v6, v2, :cond_c

    .line 606
    .line 607
    :cond_b
    new-instance v6, LR4/j;

    .line 608
    .line 609
    const/16 v2, 0x9

    .line 610
    .line 611
    invoke-direct {v6, v3, v2}, LR4/j;-><init>(Ljava/lang/Object;I)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 615
    .line 616
    .line 617
    :cond_c
    move-object/from16 v18, v6

    .line 618
    .line 619
    check-cast v18, Loi/l;

    .line 620
    .line 621
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 622
    .line 623
    .line 624
    new-instance v14, Lb0/S0;

    .line 625
    .line 626
    const/16 v19, 0x0

    .line 627
    .line 628
    const/16 v20, 0x2f

    .line 629
    .line 630
    const/4 v15, 0x0

    .line 631
    const/16 v16, 0x0

    .line 632
    .line 633
    const/16 v17, 0x0

    .line 634
    .line 635
    invoke-direct/range {v14 .. v20}, Lb0/S0;-><init>(Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;I)V

    .line 636
    .line 637
    .line 638
    and-int/lit8 v1, v28, 0xe

    .line 639
    .line 640
    const v2, 0x6180180

    .line 641
    .line 642
    .line 643
    or-int/2addr v1, v2

    .line 644
    and-int/lit8 v2, v28, 0x70

    .line 645
    .line 646
    or-int v16, v1, v2

    .line 647
    .line 648
    const/4 v12, 0x0

    .line 649
    move-object v6, v14

    .line 650
    const/4 v14, 0x0

    .line 651
    const/4 v3, 0x0

    .line 652
    const/4 v7, 0x1

    .line 653
    move-object/from16 v24, v8

    .line 654
    .line 655
    const/4 v8, 0x0

    .line 656
    const/4 v9, 0x0

    .line 657
    const/4 v10, 0x0

    .line 658
    const/4 v11, 0x0

    .line 659
    const/16 v17, 0x0

    .line 660
    .line 661
    const v18, 0xbe18

    .line 662
    .line 663
    .line 664
    move-object/from16 v1, p2

    .line 665
    .line 666
    move-object v2, v0

    .line 667
    move-object/from16 v15, v24

    .line 668
    .line 669
    move-object/from16 v0, p1

    .line 670
    .line 671
    invoke-static/range {v0 .. v18}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 672
    .line 673
    .line 674
    move-object v8, v15

    .line 675
    const/4 v2, 0x1

    .line 676
    invoke-static {v8, v2, v2, v2}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 677
    .line 678
    .line 679
    :goto_a
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    if-eqz v2, :cond_d

    .line 684
    .line 685
    new-instance v3, Lnc/f;

    .line 686
    .line 687
    move-object/from16 v4, p0

    .line 688
    .line 689
    move/from16 v5, p4

    .line 690
    .line 691
    invoke-direct {v3, v4, v0, v1, v5}, Lnc/f;-><init>(Lcom/apple/android/music/widget/charts/a;Ljava/lang/String;Loi/l;I)V

    .line 692
    .line 693
    .line 694
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 695
    .line 696
    :cond_d
    return-void
.end method

.method public final f1(Ljava/lang/String;Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const v2, 0x343eba07

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v4

    .line 24
    :goto_0
    or-int/2addr v3, v1

    .line 25
    and-int/lit8 v3, v3, 0x3

    .line 26
    .line 27
    if-ne v3, v4, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    move-object/from16 v24, v2

    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_2
    :goto_1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    const/high16 v4, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 52
    .line 53
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    check-cast v5, Lbc/a;

    .line 58
    .line 59
    iget-wide v5, v5, Lbc/a;->p:J

    .line 60
    .line 61
    sget-object v7, LV0/a0;->a:LV0/a0$a;

    .line 62
    .line 63
    invoke-static {v3, v5, v6, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const v5, 0x7f0700e6

    .line 68
    .line 69
    .line 70
    invoke-static {v2, v5}, LE1/M;->f(Lz0/n;I)F

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    const v6, 0x7f07050d

    .line 75
    .line 76
    .line 77
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    invoke-static {v3, v5, v6}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    const-string v6, "getDefault(...)"

    .line 90
    .line 91
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    const-string v6, "toUpperCase(...)"

    .line 99
    .line 100
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 104
    .line 105
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    check-cast v6, Lbc/g;

    .line 110
    .line 111
    iget-object v6, v6, Lbc/g;->t:Lg8/a;

    .line 112
    .line 113
    invoke-virtual {v6, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 114
    .line 115
    .line 116
    move-result-object v23

    .line 117
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    check-cast v4, Lbc/a;

    .line 122
    .line 123
    iget-wide v6, v4, Lbc/a;->A:J

    .line 124
    .line 125
    const/16 v22, 0x0

    .line 126
    .line 127
    const/16 v25, 0x0

    .line 128
    .line 129
    move-object v4, v3

    .line 130
    move-object v3, v5

    .line 131
    move-wide v5, v6

    .line 132
    const-wide/16 v7, 0x0

    .line 133
    .line 134
    const/4 v9, 0x0

    .line 135
    const/4 v10, 0x0

    .line 136
    const/4 v11, 0x0

    .line 137
    const-wide/16 v12, 0x0

    .line 138
    .line 139
    const/4 v14, 0x0

    .line 140
    const/4 v15, 0x0

    .line 141
    const-wide/16 v16, 0x0

    .line 142
    .line 143
    const/16 v18, 0x0

    .line 144
    .line 145
    const/16 v19, 0x0

    .line 146
    .line 147
    const/16 v20, 0x0

    .line 148
    .line 149
    const/16 v21, 0x0

    .line 150
    .line 151
    const/16 v26, 0x0

    .line 152
    .line 153
    const v27, 0x1fff8

    .line 154
    .line 155
    .line 156
    move-object/from16 v24, v2

    .line 157
    .line 158
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 159
    .line 160
    .line 161
    :goto_2
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    if-eqz v2, :cond_3

    .line 166
    .line 167
    new-instance v3, LTa/b0;

    .line 168
    .line 169
    const/4 v4, 0x3

    .line 170
    move-object/from16 v5, p0

    .line 171
    .line 172
    invoke-direct {v3, v1, v4, v5, v0}, LTa/b0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 176
    .line 177
    :cond_3
    return-void
.end method

.method public final g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/a;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/a;->g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->loadChartSections()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/a;->g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->resetSearch()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
