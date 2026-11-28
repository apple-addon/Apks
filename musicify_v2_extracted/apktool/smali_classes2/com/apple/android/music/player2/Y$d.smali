.class public final Lcom/apple/android/music/player2/Y$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/Y;->a(Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU1/x;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/s0;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:F

.field public final synthetic k:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LU1/x;Ljava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/s0;Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/D1;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/Y$d;->a:LU1/x;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/Y$d;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/Y$d;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player2/Y$d;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player2/Y$d;->e:Lz0/s0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player2/Y$d;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/player2/Y$d;->g:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/player2/Y$d;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/android/music/player2/Y$d;->j:F

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/player2/Y$d;->k:Lz0/D1;

    .line 23
    .line 24
    iput-object p11, p0, Lcom/apple/android/music/player2/Y$d;->l:Lz0/t0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LH/U;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v3, "$this$AnimatedVisibility"

    .line 19
    .line 20
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 24
    .line 25
    const/high16 v3, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-static {v1, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const/4 v3, 0x6

    .line 32
    int-to-float v6, v3

    .line 33
    const/4 v5, 0x0

    .line 34
    const/16 v9, 0xd

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const v4, -0x7721566b

    .line 43
    .line 44
    .line 45
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 53
    .line 54
    if-ne v4, v5, :cond_0

    .line 55
    .line 56
    new-instance v4, Lz0/B0;

    .line 57
    .line 58
    const-wide/16 v6, 0x0

    .line 59
    .line 60
    invoke-direct {v4, v6, v7}, Lz0/B0;-><init>(J)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    check-cast v4, Lz0/s0;

    .line 67
    .line 68
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-ne v4, v5, :cond_1

    .line 73
    .line 74
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    sget-object v6, Lz0/v0;->a:Lz0/v0;

    .line 77
    .line 78
    new-instance v7, Lz0/C0;

    .line 79
    .line 80
    invoke-direct {v7, v4, v6}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move-object v4, v7

    .line 87
    :cond_1
    move-object v7, v4

    .line 88
    check-cast v7, Lz0/t0;

    .line 89
    .line 90
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 91
    .line 92
    invoke-interface {v2, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, LO1/c;

    .line 97
    .line 98
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-ne v6, v5, :cond_2

    .line 103
    .line 104
    new-instance v6, LU1/F;

    .line 105
    .line 106
    invoke-direct {v6, v4}, LU1/F;-><init>(LO1/c;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    check-cast v6, LU1/F;

    .line 113
    .line 114
    invoke-interface {v2, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    iget-object v8, v0, Lcom/apple/android/music/player2/Y$d;->a:LU1/x;

    .line 119
    .line 120
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    or-int/2addr v4, v9

    .line 125
    const/16 v9, 0x101

    .line 126
    .line 127
    invoke-interface {v2, v9}, Lz0/n;->e(I)Z

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    or-int/2addr v4, v9

    .line 132
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    if-nez v4, :cond_3

    .line 137
    .line 138
    if-ne v9, v5, :cond_4

    .line 139
    .line 140
    :cond_3
    new-instance v9, Lcom/apple/android/music/player2/d0;

    .line 141
    .line 142
    invoke-direct {v9, v7, v6, v8}, Lcom/apple/android/music/player2/d0;-><init>(Lz0/t0;LU1/F;LU1/x;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v2, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_4
    move-object v4, v9

    .line 149
    check-cast v4, Lm1/a0;

    .line 150
    .line 151
    instance-of v9, v8, LU1/C;

    .line 152
    .line 153
    if-eqz v9, :cond_5

    .line 154
    .line 155
    check-cast v8, LU1/C;

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_5
    const/4 v8, 0x0

    .line 159
    :goto_0
    iput-object v8, v6, LU1/F;->a:LU1/C;

    .line 160
    .line 161
    if-eqz v8, :cond_6

    .line 162
    .line 163
    invoke-interface {v8}, LU1/C;->a()V

    .line 164
    .line 165
    .line 166
    :cond_6
    iget v8, v6, LU1/F;->i:F

    .line 167
    .line 168
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    iget-object v14, v0, Lcom/apple/android/music/player2/Y$d;->d:Lz0/t0;

    .line 173
    .line 174
    iget-object v13, v0, Lcom/apple/android/music/player2/Y$d;->g:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 175
    .line 176
    iget-object v9, v0, Lcom/apple/android/music/player2/Y$d;->k:Lz0/D1;

    .line 177
    .line 178
    iget-object v11, v0, Lcom/apple/android/music/player2/Y$d;->l:Lz0/t0;

    .line 179
    .line 180
    const/16 v12, 0x30

    .line 181
    .line 182
    const/4 v15, 0x1

    .line 183
    move/from16 v16, v12

    .line 184
    .line 185
    iget-object v12, v0, Lcom/apple/android/music/player2/Y$d;->b:Ljava/lang/String;

    .line 186
    .line 187
    move-object/from16 v17, v13

    .line 188
    .line 189
    iget-object v13, v0, Lcom/apple/android/music/player2/Y$d;->c:Ljava/lang/String;

    .line 190
    .line 191
    move/from16 v18, v15

    .line 192
    .line 193
    iget-object v15, v0, Lcom/apple/android/music/player2/Y$d;->e:Lz0/s0;

    .line 194
    .line 195
    const/16 p2, 0x0

    .line 196
    .line 197
    iget-object v10, v0, Lcom/apple/android/music/player2/Y$d;->f:Lz0/t0;

    .line 198
    .line 199
    move-object/from16 p3, v7

    .line 200
    .line 201
    iget-object v7, v0, Lcom/apple/android/music/player2/Y$d;->h:Ljava/lang/String;

    .line 202
    .line 203
    iget v0, v0, Lcom/apple/android/music/player2/Y$d;->j:F

    .line 204
    .line 205
    if-nez v8, :cond_d

    .line 206
    .line 207
    const v8, -0x770bb568

    .line 208
    .line 209
    .line 210
    invoke-interface {v2, v8}, Lz0/n;->P(I)V

    .line 211
    .line 212
    .line 213
    iget v8, v6, LU1/F;->i:F

    .line 214
    .line 215
    invoke-static {v3, v8, v8}, LF3/m;->I(LO0/i;FF)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 220
    .line 221
    move/from16 v19, v0

    .line 222
    .line 223
    const/4 v0, 0x0

    .line 224
    invoke-static {v8, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    invoke-interface {v2}, Lz0/n;->K()I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    move-object/from16 v20, v7

    .line 233
    .line 234
    invoke-interface {v2}, Lz0/n;->q()Lz0/J0;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-static {v1, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    sget-object v21, Lo1/g;->I:Lo1/g$a;

    .line 243
    .line 244
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    move-object/from16 v21, v9

    .line 248
    .line 249
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 250
    .line 251
    invoke-interface {v2}, Lz0/n;->k()Lz0/c;

    .line 252
    .line 253
    .line 254
    move-result-object v22

    .line 255
    if-eqz v22, :cond_c

    .line 256
    .line 257
    invoke-interface {v2}, Lz0/n;->G()V

    .line 258
    .line 259
    .line 260
    invoke-interface {v2}, Lz0/n;->g()Z

    .line 261
    .line 262
    .line 263
    move-result v22

    .line 264
    if-eqz v22, :cond_7

    .line 265
    .line 266
    invoke-interface {v2, v9}, Lz0/n;->H(Loi/a;)V

    .line 267
    .line 268
    .line 269
    goto :goto_1

    .line 270
    :cond_7
    invoke-interface {v2}, Lz0/n;->r()V

    .line 271
    .line 272
    .line 273
    :goto_1
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 274
    .line 275
    invoke-static {v8, v9, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 276
    .line 277
    .line 278
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 279
    .line 280
    invoke-static {v7, v8, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 281
    .line 282
    .line 283
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 284
    .line 285
    invoke-interface {v2}, Lz0/n;->g()Z

    .line 286
    .line 287
    .line 288
    move-result v8

    .line 289
    if-nez v8, :cond_8

    .line 290
    .line 291
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 296
    .line 297
    .line 298
    move-result-object v9

    .line 299
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v8

    .line 303
    if-nez v8, :cond_9

    .line 304
    .line 305
    :cond_8
    invoke-static {v0, v2, v0, v7}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 306
    .line 307
    .line 308
    :cond_9
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 309
    .line 310
    invoke-static {v1, v0, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v2, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    if-nez v0, :cond_a

    .line 322
    .line 323
    if-ne v1, v5, :cond_b

    .line 324
    .line 325
    :cond_a
    new-instance v1, Lcom/apple/android/music/player2/e0;

    .line 326
    .line 327
    invoke-direct {v1, v6}, Lcom/apple/android/music/player2/e0;-><init>(LU1/F;)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    :cond_b
    check-cast v1, Loi/l;

    .line 334
    .line 335
    const/4 v0, 0x0

    .line 336
    invoke-static {v3, v0, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    move/from16 v1, v18

    .line 341
    .line 342
    move-object/from16 v18, v20

    .line 343
    .line 344
    move-object/from16 v20, v21

    .line 345
    .line 346
    move-object/from16 v21, v11

    .line 347
    .line 348
    new-instance v11, Lcom/apple/android/music/player2/f0;

    .line 349
    .line 350
    move v7, v1

    .line 351
    move/from16 v1, v16

    .line 352
    .line 353
    move-object/from16 v16, v10

    .line 354
    .line 355
    invoke-direct/range {v11 .. v21}, Lcom/apple/android/music/player2/f0;-><init>(Ljava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/s0;Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/D1;Lz0/t0;)V

    .line 356
    .line 357
    .line 358
    const v3, 0x436e65b9

    .line 359
    .line 360
    .line 361
    invoke-static {v3, v7, v11, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-static {v0, v3, v4, v2, v1}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 366
    .line 367
    .line 368
    invoke-interface {v2}, Lz0/n;->u()V

    .line 369
    .line 370
    .line 371
    invoke-interface {v2}, Lz0/n;->J()V

    .line 372
    .line 373
    .line 374
    goto :goto_2

    .line 375
    :cond_c
    invoke-static {}, LNj/K;->g()V

    .line 376
    .line 377
    .line 378
    throw p2

    .line 379
    :cond_d
    move/from16 v1, v18

    .line 380
    .line 381
    move-object/from16 v18, v7

    .line 382
    .line 383
    move v7, v1

    .line 384
    move/from16 v19, v0

    .line 385
    .line 386
    move-object/from16 v20, v9

    .line 387
    .line 388
    move-object/from16 v21, v11

    .line 389
    .line 390
    move/from16 v1, v16

    .line 391
    .line 392
    move-object/from16 v16, v10

    .line 393
    .line 394
    const v0, -0x77052be4

    .line 395
    .line 396
    .line 397
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 398
    .line 399
    .line 400
    invoke-interface {v2, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v8

    .line 408
    if-nez v0, :cond_e

    .line 409
    .line 410
    if-ne v8, v5, :cond_f

    .line 411
    .line 412
    :cond_e
    new-instance v8, LV0/g0;

    .line 413
    .line 414
    const/4 v0, 0x1

    .line 415
    invoke-direct {v8, v6, v0}, LV0/g0;-><init>(Ljava/lang/Object;I)V

    .line 416
    .line 417
    .line 418
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    :cond_f
    check-cast v8, Loi/l;

    .line 422
    .line 423
    const/4 v0, 0x0

    .line 424
    invoke-static {v3, v0, v8}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    new-instance v6, Lcom/apple/android/music/player2/g0;

    .line 429
    .line 430
    move v3, v7

    .line 431
    move-object v8, v12

    .line 432
    move-object v9, v13

    .line 433
    move-object v10, v14

    .line 434
    move-object v11, v15

    .line 435
    move-object/from16 v12, v16

    .line 436
    .line 437
    move-object/from16 v13, v17

    .line 438
    .line 439
    move-object/from16 v14, v18

    .line 440
    .line 441
    move/from16 v15, v19

    .line 442
    .line 443
    move-object/from16 v16, v20

    .line 444
    .line 445
    move-object/from16 v17, v21

    .line 446
    .line 447
    move-object/from16 v7, p3

    .line 448
    .line 449
    invoke-direct/range {v6 .. v17}, Lcom/apple/android/music/player2/g0;-><init>(Lz0/t0;Ljava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/s0;Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/D1;Lz0/t0;)V

    .line 450
    .line 451
    .line 452
    const v5, -0xc5e6444

    .line 453
    .line 454
    .line 455
    invoke-static {v5, v3, v6, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    invoke-static {v0, v3, v4, v2, v1}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v2}, Lz0/n;->J()V

    .line 463
    .line 464
    .line 465
    :goto_2
    invoke-interface {v2}, Lz0/n;->J()V

    .line 466
    .line 467
    .line 468
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 469
    .line 470
    return-object v0
.end method
