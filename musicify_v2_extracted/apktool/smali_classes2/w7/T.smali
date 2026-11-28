.class public final Lw7/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:LT0/A;

.field public final synthetic b:LQ/k;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lq7/k;

.field public final synthetic e:I

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Z

.field public final synthetic j:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic l:Lq7/j;

.field public final synthetic x:LH0/h;

.field public final synthetic y:Lz0/r0;


# direct methods
.method public constructor <init>(LT0/A;LQ/k;Ljava/lang/String;Lq7/k;ILandroid/content/Context;Loi/l;ZLz0/D1;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;LH0/h;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/T;->a:LT0/A;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/T;->b:LQ/k;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/T;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lw7/T;->d:Lq7/k;

    .line 11
    .line 12
    iput p5, p0, Lw7/T;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lw7/T;->f:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p7, p0, Lw7/T;->g:Loi/l;

    .line 17
    .line 18
    iput-boolean p8, p0, Lw7/T;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lw7/T;->j:Lz0/D1;

    .line 21
    .line 22
    iput-object p10, p0, Lw7/T;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    iput-object p11, p0, Lw7/T;->l:Lq7/j;

    .line 25
    .line 26
    iput-object p12, p0, Lw7/T;->x:LH0/h;

    .line 27
    .line 28
    iput-object p13, p0, Lw7/T;->y:Lz0/r0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x1

    .line 5
    move-object/from16 v8, p1

    .line 6
    .line 7
    check-cast v8, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v3, p2

    .line 10
    .line 11
    check-cast v3, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    and-int/lit8 v3, v3, 0x3

    .line 18
    .line 19
    const/4 v10, 0x2

    .line 20
    if-ne v3, v10, :cond_1

    .line 21
    .line 22
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_12

    .line 33
    .line 34
    :cond_1
    :goto_0
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget v3, Lw7/e;->a:F

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-static {v11, v3, v4, v10}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    iget-object v6, v0, Lw7/T;->a:LT0/A;

    .line 44
    .line 45
    invoke-static {v5, v6}, LT0/D;->a(LO0/i;LT0/A;)LO0/i;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    iget-object v6, v0, Lw7/T;->b:LQ/k;

    .line 50
    .line 51
    invoke-static {v5, v6, v2}, LK/i0;->b(LO0/i;LQ/k;I)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    const v6, -0x11ec5d5e

    .line 56
    .line 57
    .line 58
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    iget-object v6, v0, Lw7/T;->c:Ljava/lang/String;

    .line 62
    .line 63
    invoke-interface {v8, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    iget-object v9, v0, Lw7/T;->d:Lq7/k;

    .line 68
    .line 69
    invoke-interface {v8, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v12

    .line 73
    or-int/2addr v7, v12

    .line 74
    iget v12, v0, Lw7/T;->e:I

    .line 75
    .line 76
    invoke-interface {v8, v12}, Lz0/n;->e(I)Z

    .line 77
    .line 78
    .line 79
    move-result v13

    .line 80
    or-int/2addr v7, v13

    .line 81
    iget-object v13, v0, Lw7/T;->f:Landroid/content/Context;

    .line 82
    .line 83
    invoke-interface {v8, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v14

    .line 87
    or-int/2addr v7, v14

    .line 88
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v14

    .line 92
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 93
    .line 94
    if-nez v7, :cond_2

    .line 95
    .line 96
    if-ne v14, v15, :cond_3

    .line 97
    .line 98
    :cond_2
    new-instance v14, Lcom/apple/android/music/common/m0;

    .line 99
    .line 100
    invoke-direct {v14, v6, v9, v12, v13}, Lcom/apple/android/music/common/m0;-><init>(Ljava/lang/String;Lq7/k;ILandroid/content/Context;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v8, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_3
    check-cast v14, Loi/l;

    .line 107
    .line 108
    invoke-interface {v8}, Lz0/n;->J()V

    .line 109
    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    invoke-static {v5, v6, v14}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    const/high16 v7, 0x3f800000    # 1.0f

    .line 117
    .line 118
    invoke-static {v5, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    const v13, -0x11ebfbae

    .line 123
    .line 124
    .line 125
    invoke-interface {v8, v13}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    iget-object v13, v0, Lw7/T;->g:Loi/l;

    .line 129
    .line 130
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v14

    .line 134
    invoke-interface {v8, v12}, Lz0/n;->e(I)Z

    .line 135
    .line 136
    .line 137
    move-result v16

    .line 138
    or-int v14, v14, v16

    .line 139
    .line 140
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    if-nez v14, :cond_4

    .line 145
    .line 146
    if-ne v2, v15, :cond_5

    .line 147
    .line 148
    :cond_4
    new-instance v2, Lw7/P;

    .line 149
    .line 150
    invoke-direct {v2, v13, v12}, Lw7/P;-><init>(Loi/l;I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_5
    check-cast v2, Loi/a;

    .line 157
    .line 158
    const v13, -0x11ec0142

    .line 159
    .line 160
    .line 161
    invoke-static {v8, v13}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    if-ne v13, v15, :cond_6

    .line 166
    .line 167
    new-instance v13, LSa/j;

    .line 168
    .line 169
    invoke-direct {v13, v1}, LSa/j;-><init>(I)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v8, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    check-cast v13, Loi/a;

    .line 176
    .line 177
    invoke-interface {v8}, Lz0/n;->J()V

    .line 178
    .line 179
    .line 180
    invoke-static {v5, v2, v13}, LK/U;->e(LO0/i;Loi/a;Loi/a;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    const v5, -0x11ebe922

    .line 185
    .line 186
    .line 187
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 188
    .line 189
    .line 190
    iget-boolean v5, v0, Lw7/T;->h:Z

    .line 191
    .line 192
    invoke-interface {v8, v5}, Lz0/n;->c(Z)Z

    .line 193
    .line 194
    .line 195
    move-result v13

    .line 196
    iget-object v14, v0, Lw7/T;->j:Lz0/D1;

    .line 197
    .line 198
    invoke-interface {v8, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v16

    .line 202
    or-int v13, v13, v16

    .line 203
    .line 204
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    if-nez v13, :cond_7

    .line 209
    .line 210
    if-ne v1, v15, :cond_8

    .line 211
    .line 212
    :cond_7
    new-instance v1, Lw7/Q;

    .line 213
    .line 214
    invoke-direct {v1, v5, v14}, Lw7/Q;-><init>(ZLz0/D1;)V

    .line 215
    .line 216
    .line 217
    invoke-interface {v8, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    :cond_8
    check-cast v1, Loi/l;

    .line 221
    .line 222
    invoke-interface {v8}, Lz0/n;->J()V

    .line 223
    .line 224
    .line 225
    invoke-static {v2, v1}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 230
    .line 231
    invoke-static {v2, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 232
    .line 233
    .line 234
    move-result-object v13

    .line 235
    invoke-interface {v8}, Lz0/n;->m()J

    .line 236
    .line 237
    .line 238
    move-result-wide v19

    .line 239
    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->hashCode(J)I

    .line 240
    .line 241
    .line 242
    move-result v14

    .line 243
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 252
    .line 253
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    move/from16 p2, v14

    .line 257
    .line 258
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 259
    .line 260
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 261
    .line 262
    .line 263
    move-result-object v16

    .line 264
    const/16 v19, 0x0

    .line 265
    .line 266
    if-eqz v16, :cond_22

    .line 267
    .line 268
    invoke-interface {v8}, Lz0/n;->G()V

    .line 269
    .line 270
    .line 271
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 272
    .line 273
    .line 274
    move-result v16

    .line 275
    if-eqz v16, :cond_9

    .line 276
    .line 277
    invoke-interface {v8, v14}, Lz0/n;->H(Loi/a;)V

    .line 278
    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_9
    invoke-interface {v8}, Lz0/n;->r()V

    .line 282
    .line 283
    .line 284
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 285
    .line 286
    invoke-static {v13, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 287
    .line 288
    .line 289
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 290
    .line 291
    invoke-static {v6, v13, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 292
    .line 293
    .line 294
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 299
    .line 300
    invoke-static {v8, v6, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 301
    .line 302
    .line 303
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 304
    .line 305
    invoke-static {v8, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 306
    .line 307
    .line 308
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 309
    .line 310
    invoke-static {v1, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 311
    .line 312
    .line 313
    const v1, -0x590e23a

    .line 314
    .line 315
    .line 316
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    if-ne v1, v15, :cond_a

    .line 324
    .line 325
    new-instance v1, LI/f1;

    .line 326
    .line 327
    move/from16 v21, v5

    .line 328
    .line 329
    const/4 v5, 0x5

    .line 330
    invoke-direct {v1, v5}, LI/f1;-><init>(I)V

    .line 331
    .line 332
    .line 333
    invoke-interface {v8, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    goto :goto_2

    .line 337
    :cond_a
    move/from16 v21, v5

    .line 338
    .line 339
    :goto_2
    check-cast v1, Loi/l;

    .line 340
    .line 341
    invoke-interface {v8}, Lz0/n;->J()V

    .line 342
    .line 343
    .line 344
    invoke-static {v11, v1}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    const/high16 v5, 0x3f800000    # 1.0f

    .line 349
    .line 350
    invoke-static {v1, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    move-object/from16 v16, v11

    .line 355
    .line 356
    const/4 v5, 0x2

    .line 357
    const/4 v11, 0x0

    .line 358
    invoke-static {v1, v3, v11, v5}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    const/4 v3, 0x0

    .line 363
    invoke-static {v2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-interface {v8}, Lz0/n;->m()J

    .line 368
    .line 369
    .line 370
    move-result-wide v22

    .line 371
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->hashCode(J)I

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 376
    .line 377
    .line 378
    move-result-object v5

    .line 379
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 384
    .line 385
    .line 386
    move-result-object v11

    .line 387
    if-eqz v11, :cond_21

    .line 388
    .line 389
    invoke-interface {v8}, Lz0/n;->G()V

    .line 390
    .line 391
    .line 392
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 393
    .line 394
    .line 395
    move-result v11

    .line 396
    if-eqz v11, :cond_b

    .line 397
    .line 398
    invoke-interface {v8, v14}, Lz0/n;->H(Loi/a;)V

    .line 399
    .line 400
    .line 401
    goto :goto_3

    .line 402
    :cond_b
    invoke-interface {v8}, Lz0/n;->r()V

    .line 403
    .line 404
    .line 405
    :goto_3
    invoke-static {v2, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 406
    .line 407
    .line 408
    invoke-static {v5, v13, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 409
    .line 410
    .line 411
    invoke-static {v3, v8, v10, v8, v6}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 412
    .line 413
    .line 414
    invoke-static {v1, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 415
    .line 416
    .line 417
    sget-object v1, LS/q;->a:LS/q;

    .line 418
    .line 419
    move v2, v12

    .line 420
    sget v12, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 421
    .line 422
    const/4 v3, 0x4

    .line 423
    int-to-float v3, v3

    .line 424
    move-object v5, v15

    .line 425
    const/4 v15, 0x0

    .line 426
    move-object/from16 v11, v16

    .line 427
    .line 428
    const/16 v16, 0xc

    .line 429
    .line 430
    move-object/from16 v22, v14

    .line 431
    .line 432
    const/4 v14, 0x0

    .line 433
    move-object/from16 v27, v22

    .line 434
    .line 435
    move-object/from16 v22, v1

    .line 436
    .line 437
    move-object v1, v13

    .line 438
    move v13, v3

    .line 439
    move-object v3, v5

    .line 440
    move-object/from16 v5, v27

    .line 441
    .line 442
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v12

    .line 446
    invoke-static {v12}, Lcom/apple/android/music/utils/ExtensionsKt;->u(LO0/i;)LO0/i;

    .line 447
    .line 448
    .line 449
    move-result-object v12

    .line 450
    sget-object v14, LS/e;->a:LS/e$k;

    .line 451
    .line 452
    sget-object v15, LO0/c$a;->j:LO0/e$b;

    .line 453
    .line 454
    move/from16 v16, v13

    .line 455
    .line 456
    const/4 v13, 0x0

    .line 457
    invoke-static {v14, v15, v8, v13}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 458
    .line 459
    .line 460
    move-result-object v14

    .line 461
    invoke-interface {v8}, Lz0/n;->m()J

    .line 462
    .line 463
    .line 464
    move-result-wide v23

    .line 465
    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->hashCode(J)I

    .line 466
    .line 467
    .line 468
    move-result v15

    .line 469
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 470
    .line 471
    .line 472
    move-result-object v13

    .line 473
    invoke-static {v12, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v12

    .line 477
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 478
    .line 479
    .line 480
    move-result-object v23

    .line 481
    if-eqz v23, :cond_20

    .line 482
    .line 483
    invoke-interface {v8}, Lz0/n;->G()V

    .line 484
    .line 485
    .line 486
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 487
    .line 488
    .line 489
    move-result v23

    .line 490
    if-eqz v23, :cond_c

    .line 491
    .line 492
    invoke-interface {v8, v5}, Lz0/n;->H(Loi/a;)V

    .line 493
    .line 494
    .line 495
    goto :goto_4

    .line 496
    :cond_c
    invoke-interface {v8}, Lz0/n;->r()V

    .line 497
    .line 498
    .line 499
    :goto_4
    invoke-static {v14, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 500
    .line 501
    .line 502
    invoke-static {v13, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 503
    .line 504
    .line 505
    invoke-static {v15, v8, v10, v8, v6}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 506
    .line 507
    .line 508
    invoke-static {v12, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 509
    .line 510
    .line 511
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 512
    .line 513
    .line 514
    move-result-object v12

    .line 515
    iget-object v13, v9, Lq7/k;->e:Loi/l;

    .line 516
    .line 517
    invoke-interface {v13, v12}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v12

    .line 521
    invoke-static {v12}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 522
    .line 523
    .line 524
    move-result-object v12

    .line 525
    const v13, 0x49e5e559

    .line 526
    .line 527
    .line 528
    invoke-interface {v8, v13}, Lz0/n;->P(I)V

    .line 529
    .line 530
    .line 531
    iget-boolean v13, v9, Lq7/k;->a:Z

    .line 532
    .line 533
    if-eqz v13, :cond_f

    .line 534
    .line 535
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v13

    .line 539
    check-cast v13, Ljava/lang/Boolean;

    .line 540
    .line 541
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 542
    .line 543
    .line 544
    move-result v13

    .line 545
    const v14, 0x49e5fdd4    # 1884090.5f

    .line 546
    .line 547
    .line 548
    invoke-interface {v8, v14}, Lz0/n;->P(I)V

    .line 549
    .line 550
    .line 551
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v14

    .line 555
    invoke-interface {v8, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v15

    .line 559
    or-int/2addr v14, v15

    .line 560
    invoke-interface {v8, v2}, Lz0/n;->e(I)Z

    .line 561
    .line 562
    .line 563
    move-result v15

    .line 564
    or-int/2addr v14, v15

    .line 565
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v15

    .line 569
    if-nez v14, :cond_d

    .line 570
    .line 571
    if-ne v15, v3, :cond_e

    .line 572
    .line 573
    :cond_d
    new-instance v15, LZ2/q0;

    .line 574
    .line 575
    const/4 v14, 0x1

    .line 576
    invoke-direct {v15, v9, v2, v12, v14}, LZ2/q0;-><init>(Ljava/lang/Object;ILandroid/os/Parcelable;I)V

    .line 577
    .line 578
    .line 579
    invoke-interface {v8, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 580
    .line 581
    .line 582
    :cond_e
    check-cast v15, Loi/l;

    .line 583
    .line 584
    invoke-interface {v8}, Lz0/n;->J()V

    .line 585
    .line 586
    .line 587
    const/4 v2, 0x6

    .line 588
    invoke-static {v13, v15, v8, v2}, Lw7/W;->a(ZLoi/l;Lz0/n;I)V

    .line 589
    .line 590
    .line 591
    :cond_f
    invoke-interface {v8}, Lz0/n;->J()V

    .line 592
    .line 593
    .line 594
    const v2, 0x49e634ed

    .line 595
    .line 596
    .line 597
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 598
    .line 599
    .line 600
    move-object v2, v4

    .line 601
    iget-object v4, v0, Lw7/T;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 602
    .line 603
    invoke-interface {v8, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 604
    .line 605
    .line 606
    move-result v9

    .line 607
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v12

    .line 611
    if-nez v9, :cond_10

    .line 612
    .line 613
    if-ne v12, v3, :cond_12

    .line 614
    .line 615
    :cond_10
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 616
    .line 617
    .line 618
    move-result-object v9

    .line 619
    if-eqz v9, :cond_11

    .line 620
    .line 621
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 622
    .line 623
    .line 624
    move-result-object v9

    .line 625
    if-eqz v9, :cond_11

    .line 626
    .line 627
    const-string v12, "collaborators"

    .line 628
    .line 629
    invoke-interface {v9, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 630
    .line 631
    .line 632
    move-result-object v9

    .line 633
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 634
    .line 635
    if-eqz v9, :cond_11

    .line 636
    .line 637
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 638
    .line 639
    .line 640
    move-result-object v9

    .line 641
    if-eqz v9, :cond_11

    .line 642
    .line 643
    invoke-static {v9}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v9

    .line 647
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 648
    .line 649
    move-object v12, v9

    .line 650
    goto :goto_5

    .line 651
    :cond_11
    move-object/from16 v12, v19

    .line 652
    .line 653
    :goto_5
    invoke-interface {v8, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 654
    .line 655
    .line 656
    :cond_12
    check-cast v12, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 657
    .line 658
    invoke-interface {v8}, Lz0/n;->J()V

    .line 659
    .line 660
    .line 661
    move-object v9, v3

    .line 662
    new-instance v3, LS/r1;

    .line 663
    .line 664
    invoke-direct {v3}, LS/r1;-><init>()V

    .line 665
    .line 666
    .line 667
    if-eqz v12, :cond_13

    .line 668
    .line 669
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v13

    .line 673
    goto :goto_6

    .line 674
    :cond_13
    move-object/from16 v13, v19

    .line 675
    .line 676
    :goto_6
    if-eqz v12, :cond_14

    .line 677
    .line 678
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v12

    .line 682
    :goto_7
    move-object v14, v5

    .line 683
    goto :goto_8

    .line 684
    :cond_14
    move-object/from16 v12, v19

    .line 685
    .line 686
    goto :goto_7

    .line 687
    :goto_8
    iget-object v5, v0, Lw7/T;->l:Lq7/j;

    .line 688
    .line 689
    move-object v15, v9

    .line 690
    const/4 v9, 0x0

    .line 691
    move-object/from16 v25, v6

    .line 692
    .line 693
    move-object/from16 v26, v7

    .line 694
    .line 695
    move-object v7, v12

    .line 696
    move-object v6, v13

    .line 697
    const/4 v13, 0x0

    .line 698
    move-object v12, v2

    .line 699
    const/high16 v2, 0x3f800000    # 1.0f

    .line 700
    .line 701
    invoke-static/range {v3 .. v9}, Ly7/O;->a(LO0/i;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 702
    .line 703
    .line 704
    const/16 v3, 0xc

    .line 705
    .line 706
    int-to-float v3, v3

    .line 707
    invoke-static {v11, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 708
    .line 709
    .line 710
    move-result-object v3

    .line 711
    invoke-static {v3, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 712
    .line 713
    .line 714
    move-object v5, v14

    .line 715
    const/4 v3, 0x6

    .line 716
    int-to-float v14, v3

    .line 717
    move v3, v13

    .line 718
    const/4 v13, 0x0

    .line 719
    move-object v9, v15

    .line 720
    move/from16 v15, v16

    .line 721
    .line 722
    const/16 v16, 0x3

    .line 723
    .line 724
    move-object v6, v12

    .line 725
    const/4 v12, 0x0

    .line 726
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 727
    .line 728
    .line 729
    move-result-object v7

    .line 730
    invoke-static {v7, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 731
    .line 732
    .line 733
    move-result-object v7

    .line 734
    new-instance v12, LS/r1;

    .line 735
    .line 736
    invoke-direct {v12}, LS/r1;-><init>()V

    .line 737
    .line 738
    .line 739
    invoke-interface {v7, v12}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 740
    .line 741
    .line 742
    move-result-object v7

    .line 743
    float-to-double v12, v2

    .line 744
    const-wide/16 v14, 0x0

    .line 745
    .line 746
    cmpl-double v12, v12, v14

    .line 747
    .line 748
    if-lez v12, :cond_15

    .line 749
    .line 750
    goto :goto_9

    .line 751
    :cond_15
    const-string v12, "invalid weight; must be greater than zero"

    .line 752
    .line 753
    invoke-static {v12}, LT/a;->a(Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    :goto_9
    new-instance v12, LS/x0;

    .line 757
    .line 758
    const v13, 0x7f7fffff    # Float.MAX_VALUE

    .line 759
    .line 760
    .line 761
    cmpl-float v14, v2, v13

    .line 762
    .line 763
    if-lez v14, :cond_16

    .line 764
    .line 765
    :goto_a
    const/4 v14, 0x1

    .line 766
    goto :goto_b

    .line 767
    :cond_16
    move v13, v2

    .line 768
    goto :goto_a

    .line 769
    :goto_b
    invoke-direct {v12, v13, v14}, LS/x0;-><init>(FZ)V

    .line 770
    .line 771
    .line 772
    invoke-interface {v7, v12}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 773
    .line 774
    .line 775
    move-result-object v7

    .line 776
    const v12, 0x49e6d148    # 1890857.0f

    .line 777
    .line 778
    .line 779
    invoke-interface {v8, v12}, Lz0/n;->P(I)V

    .line 780
    .line 781
    .line 782
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object v12

    .line 786
    iget-object v13, v0, Lw7/T;->y:Lz0/r0;

    .line 787
    .line 788
    if-ne v12, v9, :cond_17

    .line 789
    .line 790
    new-instance v12, LAc/a;

    .line 791
    .line 792
    const/16 v9, 0x9

    .line 793
    .line 794
    invoke-direct {v12, v13, v9}, LAc/a;-><init>(Ljava/lang/Object;I)V

    .line 795
    .line 796
    .line 797
    invoke-interface {v8, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 798
    .line 799
    .line 800
    :cond_17
    check-cast v12, Loi/l;

    .line 801
    .line 802
    invoke-interface {v8}, Lz0/n;->J()V

    .line 803
    .line 804
    .line 805
    invoke-static {v7, v12}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 806
    .line 807
    .line 808
    move-result-object v7

    .line 809
    sget-object v9, LS/e;->c:LS/e$l;

    .line 810
    .line 811
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 812
    .line 813
    invoke-static {v9, v12, v8, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 814
    .line 815
    .line 816
    move-result-object v9

    .line 817
    invoke-interface {v8}, Lz0/n;->m()J

    .line 818
    .line 819
    .line 820
    move-result-wide v14

    .line 821
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 822
    .line 823
    .line 824
    move-result v12

    .line 825
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 826
    .line 827
    .line 828
    move-result-object v14

    .line 829
    invoke-static {v7, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 830
    .line 831
    .line 832
    move-result-object v7

    .line 833
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 834
    .line 835
    .line 836
    move-result-object v15

    .line 837
    if-eqz v15, :cond_1f

    .line 838
    .line 839
    invoke-interface {v8}, Lz0/n;->G()V

    .line 840
    .line 841
    .line 842
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 843
    .line 844
    .line 845
    move-result v15

    .line 846
    if-eqz v15, :cond_18

    .line 847
    .line 848
    invoke-interface {v8, v5}, Lz0/n;->H(Loi/a;)V

    .line 849
    .line 850
    .line 851
    goto :goto_c

    .line 852
    :cond_18
    invoke-interface {v8}, Lz0/n;->r()V

    .line 853
    .line 854
    .line 855
    :goto_c
    invoke-static {v9, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 856
    .line 857
    .line 858
    invoke-static {v14, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 859
    .line 860
    .line 861
    move-object/from16 v1, v25

    .line 862
    .line 863
    invoke-static {v12, v8, v10, v8, v1}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 864
    .line 865
    .line 866
    move-object/from16 v1, v26

    .line 867
    .line 868
    invoke-static {v7, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 869
    .line 870
    .line 871
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v1

    .line 875
    const v5, 0x380df34c

    .line 876
    .line 877
    .line 878
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 879
    .line 880
    .line 881
    const/16 v5, 0x30

    .line 882
    .line 883
    if-nez v1, :cond_19

    .line 884
    .line 885
    goto :goto_d

    .line 886
    :cond_19
    new-instance v6, Lw7/S;

    .line 887
    .line 888
    invoke-direct {v6, v4}, Lw7/S;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 889
    .line 890
    .line 891
    const v7, -0x674f3705

    .line 892
    .line 893
    .line 894
    const/4 v14, 0x1

    .line 895
    invoke-static {v7, v14, v6, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 896
    .line 897
    .line 898
    move-result-object v6

    .line 899
    invoke-static {v1, v6, v8, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->q(Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 900
    .line 901
    .line 902
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 903
    .line 904
    :goto_d
    invoke-interface {v8}, Lz0/n;->J()V

    .line 905
    .line 906
    .line 907
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v1

    .line 911
    const v6, 0x380e4f5a

    .line 912
    .line 913
    .line 914
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 915
    .line 916
    .line 917
    if-nez v1, :cond_1a

    .line 918
    .line 919
    goto :goto_e

    .line 920
    :cond_1a
    sget-object v6, Lw7/c;->c:LH0/h;

    .line 921
    .line 922
    invoke-static {v1, v6, v8, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->q(Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 923
    .line 924
    .line 925
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 926
    .line 927
    :goto_e
    invoke-interface {v8}, Lz0/n;->J()V

    .line 928
    .line 929
    .line 930
    invoke-interface {v8}, Lz0/n;->u()V

    .line 931
    .line 932
    .line 933
    const v1, 0x49e79392    # 1897074.2f

    .line 934
    .line 935
    .line 936
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 937
    .line 938
    .line 939
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 940
    .line 941
    .line 942
    move-result-object v1

    .line 943
    if-eqz v1, :cond_1c

    .line 944
    .line 945
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasSparkle()Z

    .line 946
    .line 947
    .line 948
    move-result v1

    .line 949
    const/4 v14, 0x1

    .line 950
    if-ne v1, v14, :cond_1b

    .line 951
    .line 952
    new-instance v1, LS/r1;

    .line 953
    .line 954
    invoke-direct {v1}, LS/r1;-><init>()V

    .line 955
    .line 956
    .line 957
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 958
    .line 959
    const/4 v5, 0x2

    .line 960
    invoke-static {v1, v4, v5}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 961
    .line 962
    .line 963
    move-result-object v5

    .line 964
    const v1, 0x7f08079f

    .line 965
    .line 966
    .line 967
    const/4 v4, 0x6

    .line 968
    invoke-static {v1, v8, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 969
    .line 970
    .line 971
    move-result-object v1

    .line 972
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 973
    .line 974
    invoke-interface {v8, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v4

    .line 978
    check-cast v4, Lbc/a;

    .line 979
    .line 980
    iget-wide v6, v4, Lbc/a;->F:J

    .line 981
    .line 982
    const/4 v4, 0x0

    .line 983
    const/16 v9, 0x38

    .line 984
    .line 985
    const/4 v10, 0x0

    .line 986
    move/from16 v27, v3

    .line 987
    .line 988
    move-object v3, v1

    .line 989
    move/from16 v1, v27

    .line 990
    .line 991
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 992
    .line 993
    .line 994
    goto :goto_10

    .line 995
    :cond_1b
    :goto_f
    move v1, v3

    .line 996
    goto :goto_10

    .line 997
    :cond_1c
    const/4 v14, 0x1

    .line 998
    goto :goto_f

    .line 999
    :goto_10
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1000
    .line 1001
    .line 1002
    new-instance v3, LS/r1;

    .line 1003
    .line 1004
    invoke-direct {v3}, LS/r1;-><init>()V

    .line 1005
    .line 1006
    .line 1007
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v4

    .line 1011
    iget-object v0, v0, Lw7/T;->x:LH0/h;

    .line 1012
    .line 1013
    invoke-virtual {v0, v3, v8, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1014
    .line 1015
    .line 1016
    invoke-interface {v8}, Lz0/n;->u()V

    .line 1017
    .line 1018
    .line 1019
    const v0, -0x113a9cb3

    .line 1020
    .line 1021
    .line 1022
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 1023
    .line 1024
    .line 1025
    const v0, -0x113a9e2c

    .line 1026
    .line 1027
    .line 1028
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 1029
    .line 1030
    .line 1031
    if-nez v21, :cond_1d

    .line 1032
    .line 1033
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 1034
    .line 1035
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v0

    .line 1039
    check-cast v0, Lbc/l;

    .line 1040
    .line 1041
    iget-boolean v0, v0, Lbc/l;->x:Z

    .line 1042
    .line 1043
    if-eqz v0, :cond_1d

    .line 1044
    .line 1045
    goto :goto_11

    .line 1046
    :cond_1d
    move v14, v1

    .line 1047
    :goto_11
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1048
    .line 1049
    .line 1050
    if-eqz v14, :cond_1e

    .line 1051
    .line 1052
    invoke-static {v11, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v0

    .line 1056
    sget-object v1, LO0/c$a;->g:LO0/e;

    .line 1057
    .line 1058
    move-object/from16 v2, v22

    .line 1059
    .line 1060
    invoke-virtual {v2, v0, v1}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v14

    .line 1064
    invoke-interface {v13}, Lz0/r0;->p()I

    .line 1065
    .line 1066
    .line 1067
    move-result v0

    .line 1068
    invoke-static {v8, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 1069
    .line 1070
    .line 1071
    move-result v15

    .line 1072
    const/16 v16, 0x0

    .line 1073
    .line 1074
    const/16 v19, 0xe

    .line 1075
    .line 1076
    const/16 v17, 0x0

    .line 1077
    .line 1078
    const/16 v18, 0x0

    .line 1079
    .line 1080
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v3

    .line 1084
    const v0, 0x7f0701f0

    .line 1085
    .line 1086
    .line 1087
    invoke-static {v8, v0}, LE1/M;->f(Lz0/n;I)F

    .line 1088
    .line 1089
    .line 1090
    move-result v4

    .line 1091
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 1092
    .line 1093
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v0

    .line 1097
    check-cast v0, Lbc/a;

    .line 1098
    .line 1099
    iget-wide v5, v0, Lbc/a;->F:J

    .line 1100
    .line 1101
    move-object v7, v8

    .line 1102
    const/4 v8, 0x0

    .line 1103
    const/4 v9, 0x0

    .line 1104
    invoke-static/range {v3 .. v9}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 1105
    .line 1106
    .line 1107
    move-object v8, v7

    .line 1108
    :cond_1e
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1109
    .line 1110
    .line 1111
    invoke-interface {v8}, Lz0/n;->u()V

    .line 1112
    .line 1113
    .line 1114
    invoke-interface {v8}, Lz0/n;->u()V

    .line 1115
    .line 1116
    .line 1117
    :goto_12
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1118
    .line 1119
    return-object v0

    .line 1120
    :cond_1f
    invoke-static {}, LNj/K;->g()V

    .line 1121
    .line 1122
    .line 1123
    throw v19

    .line 1124
    :cond_20
    invoke-static {}, LNj/K;->g()V

    .line 1125
    .line 1126
    .line 1127
    throw v19

    .line 1128
    :cond_21
    invoke-static {}, LNj/K;->g()V

    .line 1129
    .line 1130
    .line 1131
    throw v19

    .line 1132
    :cond_22
    invoke-static {}, LNj/K;->g()V

    .line 1133
    .line 1134
    .line 1135
    throw v19
.end method
