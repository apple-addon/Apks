.class public final Lw0/m1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lx0/M;

.field public final synthetic b:Lx0/P;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Ljava/lang/Long;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lx0/L;

.field public final synthetic g:Lw0/H0;

.field public final synthetic h:Lw0/Z3;

.field public final synthetic j:Lw0/F0;

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lw1/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lx0/M;Lx0/P;Ljava/lang/Long;Ljava/lang/Long;Loi/l;Lx0/L;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/M;",
            "Lx0/P;",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Lx0/L;",
            "Lw0/H0;",
            "Lw0/Z3;",
            "Lw0/F0;",
            "Ljava/util/List<",
            "Lw1/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/m1;->a:Lx0/M;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/m1;->b:Lx0/P;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/m1;->c:Ljava/lang/Long;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/m1;->d:Ljava/lang/Long;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/m1;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/m1;->f:Lx0/L;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/m1;->g:Lw0/H0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/m1;->h:Lw0/Z3;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/m1;->j:Lw0/F0;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/m1;->k:Ljava/util/List;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    move-object/from16 v14, p3

    .line 16
    .line 17
    check-cast v14, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    and-int/lit8 v4, v3, 0x6

    .line 28
    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    invoke-interface {v14, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v4, 0x2

    .line 40
    :goto_0
    or-int/2addr v4, v3

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v4, v3

    .line 43
    :goto_1
    const/16 v5, 0x30

    .line 44
    .line 45
    and-int/2addr v3, v5

    .line 46
    if-nez v3, :cond_3

    .line 47
    .line 48
    invoke-interface {v14, v2}, Lz0/n;->e(I)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    const/16 v3, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v3, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v4, v3

    .line 60
    :cond_3
    and-int/lit16 v3, v4, 0x93

    .line 61
    .line 62
    const/16 v7, 0x92

    .line 63
    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x1

    .line 66
    if-eq v3, v7, :cond_4

    .line 67
    .line 68
    move v3, v9

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move v3, v8

    .line 71
    :goto_3
    and-int/2addr v4, v9

    .line 72
    invoke-interface {v14, v4, v3}, Lz0/n;->s(IZ)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_12

    .line 77
    .line 78
    iget-object v3, v0, Lw0/m1;->a:Lx0/M;

    .line 79
    .line 80
    iget-object v4, v0, Lw0/m1;->b:Lx0/P;

    .line 81
    .line 82
    invoke-virtual {v3, v4, v2}, Lx0/M;->j(Lx0/P;I)Lx0/P;

    .line 83
    .line 84
    .line 85
    move-result-object v17

    .line 86
    invoke-interface {v1}, LU/d;->d()LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    sget-object v2, LS/e;->c:LS/e$l;

    .line 91
    .line 92
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 93
    .line 94
    invoke-static {v2, v3, v14, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v14}, Lz0/n;->K()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    invoke-interface {v14}, Lz0/n;->q()Lz0/J0;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-static {v1, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 111
    .line 112
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 116
    .line 117
    invoke-interface {v14}, Lz0/n;->k()Lz0/c;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    if-eqz v10, :cond_11

    .line 122
    .line 123
    invoke-interface {v14}, Lz0/n;->G()V

    .line 124
    .line 125
    .line 126
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_5

    .line 131
    .line 132
    invoke-interface {v14, v7}, Lz0/n;->H(Loi/a;)V

    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_5
    invoke-interface {v14}, Lz0/n;->r()V

    .line 137
    .line 138
    .line 139
    :goto_4
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 140
    .line 141
    invoke-static {v2, v7, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 145
    .line 146
    invoke-static {v4, v2, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 147
    .line 148
    .line 149
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 150
    .line 151
    invoke-interface {v14}, Lz0/n;->g()Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-nez v4, :cond_6

    .line 156
    .line 157
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-nez v4, :cond_7

    .line 170
    .line 171
    :cond_6
    invoke-static {v3, v14, v3, v2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 175
    .line 176
    invoke-static {v1, v2, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    sget-object v1, Ly0/n;->v:Ly0/V;

    .line 180
    .line 181
    invoke-static {v1, v14}, Lw0/o6;->a(Ly0/V;Lz0/n;)Lz1/X;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    new-instance v15, Lw0/l1;

    .line 186
    .line 187
    iget-object v2, v0, Lw0/m1;->k:Ljava/util/List;

    .line 188
    .line 189
    iget-object v12, v0, Lw0/m1;->j:Lw0/F0;

    .line 190
    .line 191
    iget-object v10, v0, Lw0/m1;->g:Lw0/H0;

    .line 192
    .line 193
    iget-object v3, v0, Lw0/m1;->a:Lx0/M;

    .line 194
    .line 195
    move-object/from16 v19, v2

    .line 196
    .line 197
    move-object/from16 v18, v3

    .line 198
    .line 199
    move-object/from16 v16, v10

    .line 200
    .line 201
    move-object/from16 v20, v12

    .line 202
    .line 203
    invoke-direct/range {v15 .. v20}, Lw0/l1;-><init>(Lw0/H0;Lx0/P;Lx0/M;Ljava/util/List;Lw0/F0;)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v3, v17

    .line 207
    .line 208
    move-object/from16 v2, v18

    .line 209
    .line 210
    const v4, -0x2264cd2d

    .line 211
    .line 212
    .line 213
    invoke-static {v4, v9, v15, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-static {v1, v4, v14, v5}, Lw0/S5;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 218
    .line 219
    .line 220
    iget-object v7, v0, Lw0/m1;->c:Ljava/lang/Long;

    .line 221
    .line 222
    move v1, v8

    .line 223
    iget-object v8, v0, Lw0/m1;->d:Ljava/lang/Long;

    .line 224
    .line 225
    if-eqz v7, :cond_10

    .line 226
    .line 227
    if-eqz v8, :cond_10

    .line 228
    .line 229
    const v4, 0xb15795d

    .line 230
    .line 231
    .line 232
    invoke-interface {v14, v4}, Lz0/n;->P(I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v14, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    invoke-interface {v14, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    or-int/2addr v4, v5

    .line 244
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    if-nez v4, :cond_9

    .line 249
    .line 250
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 251
    .line 252
    if-ne v5, v4, :cond_8

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_8
    move-object/from16 v18, v2

    .line 256
    .line 257
    move-object v11, v5

    .line 258
    move-object v5, v7

    .line 259
    move-object/from16 v20, v12

    .line 260
    .line 261
    goto/16 :goto_d

    .line 262
    .line 263
    :cond_9
    :goto_5
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 264
    .line 265
    .line 266
    move-result-wide v4

    .line 267
    invoke-virtual {v2, v4, v5}, Lx0/M;->b(J)Lx0/L;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    move-object v5, v7

    .line 272
    const/16 p1, 0x20

    .line 273
    .line 274
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 275
    .line 276
    .line 277
    move-result-wide v6

    .line 278
    invoke-virtual {v2, v6, v7}, Lx0/M;->b(J)Lx0/L;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    move/from16 p2, v9

    .line 283
    .line 284
    iget-wide v9, v3, Lx0/P;->f:J

    .line 285
    .line 286
    move-object/from16 v20, v12

    .line 287
    .line 288
    const/16 p3, 0x0

    .line 289
    .line 290
    iget-wide v11, v4, Lx0/L;->d:J

    .line 291
    .line 292
    cmp-long v7, v11, v9

    .line 293
    .line 294
    move-object/from16 v18, v2

    .line 295
    .line 296
    if-gtz v7, :cond_f

    .line 297
    .line 298
    iget-wide v1, v6, Lx0/L;->d:J

    .line 299
    .line 300
    move-wide/from16 v21, v1

    .line 301
    .line 302
    iget-wide v1, v3, Lx0/P;->e:J

    .line 303
    .line 304
    cmp-long v7, v21, v1

    .line 305
    .line 306
    if-gez v7, :cond_a

    .line 307
    .line 308
    goto :goto_b

    .line 309
    :cond_a
    cmp-long v1, v11, v1

    .line 310
    .line 311
    if-ltz v1, :cond_b

    .line 312
    .line 313
    move/from16 v28, p2

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_b
    const/16 v28, 0x0

    .line 317
    .line 318
    :goto_6
    cmp-long v1, v21, v9

    .line 319
    .line 320
    if-gtz v1, :cond_c

    .line 321
    .line 322
    move/from16 v29, p2

    .line 323
    .line 324
    goto :goto_7

    .line 325
    :cond_c
    const/16 v29, 0x0

    .line 326
    .line 327
    :goto_7
    iget v1, v3, Lx0/P;->d:I

    .line 328
    .line 329
    if-eqz v28, :cond_d

    .line 330
    .line 331
    iget v2, v4, Lx0/L;->c:I

    .line 332
    .line 333
    add-int/2addr v2, v1

    .line 334
    add-int/lit8 v2, v2, -0x1

    .line 335
    .line 336
    goto :goto_8

    .line 337
    :cond_d
    move v2, v1

    .line 338
    :goto_8
    if-eqz v29, :cond_e

    .line 339
    .line 340
    iget v4, v6, Lx0/L;->c:I

    .line 341
    .line 342
    :goto_9
    add-int/2addr v1, v4

    .line 343
    add-int/lit8 v1, v1, -0x1

    .line 344
    .line 345
    goto :goto_a

    .line 346
    :cond_e
    iget v4, v3, Lx0/P;->c:I

    .line 347
    .line 348
    goto :goto_9

    .line 349
    :goto_a
    rem-int/lit8 v4, v2, 0x7

    .line 350
    .line 351
    div-int/lit8 v2, v2, 0x7

    .line 352
    .line 353
    int-to-long v6, v4

    .line 354
    shl-long v6, v6, p1

    .line 355
    .line 356
    int-to-long v9, v2

    .line 357
    const-wide v11, 0xffffffffL

    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    and-long/2addr v9, v11

    .line 363
    or-long v24, v6, v9

    .line 364
    .line 365
    rem-int/lit8 v2, v1, 0x7

    .line 366
    .line 367
    div-int/lit8 v1, v1, 0x7

    .line 368
    .line 369
    int-to-long v6, v2

    .line 370
    shl-long v6, v6, p1

    .line 371
    .line 372
    int-to-long v1, v1

    .line 373
    and-long/2addr v1, v11

    .line 374
    or-long v26, v6, v1

    .line 375
    .line 376
    new-instance v23, Lw0/a4;

    .line 377
    .line 378
    invoke-direct/range {v23 .. v29}, Lw0/a4;-><init>(JJZZ)V

    .line 379
    .line 380
    .line 381
    move-object/from16 v11, v23

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :cond_f
    :goto_b
    move-object/from16 v11, p3

    .line 385
    .line 386
    :goto_c
    invoke-interface {v14, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    :goto_d
    check-cast v11, Lw0/a4;

    .line 390
    .line 391
    invoke-interface {v14}, Lz0/n;->J()V

    .line 392
    .line 393
    .line 394
    move-object v9, v11

    .line 395
    goto :goto_e

    .line 396
    :cond_10
    move-object/from16 v18, v2

    .line 397
    .line 398
    move-object v5, v7

    .line 399
    move-object/from16 v20, v12

    .line 400
    .line 401
    const/16 p3, 0x0

    .line 402
    .line 403
    const v1, 0xb1d95c2

    .line 404
    .line 405
    .line 406
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 407
    .line 408
    .line 409
    invoke-interface {v14}, Lz0/n;->J()V

    .line 410
    .line 411
    .line 412
    move-object/from16 v9, p3

    .line 413
    .line 414
    :goto_e
    iget-object v1, v0, Lw0/m1;->f:Lx0/L;

    .line 415
    .line 416
    iget-wide v1, v1, Lx0/L;->d:J

    .line 417
    .line 418
    move-object/from16 v4, v18

    .line 419
    .line 420
    iget-object v13, v4, Lx0/M;->a:Ljava/util/Locale;

    .line 421
    .line 422
    iget-object v11, v0, Lw0/m1;->h:Lw0/Z3;

    .line 423
    .line 424
    const/4 v15, 0x0

    .line 425
    iget-object v4, v0, Lw0/m1;->e:Loi/l;

    .line 426
    .line 427
    move-object v7, v5

    .line 428
    move-object/from16 v10, v16

    .line 429
    .line 430
    move-object/from16 v12, v20

    .line 431
    .line 432
    move-wide v5, v1

    .line 433
    invoke-static/range {v3 .. v15}, Lw0/U0;->f(Lx0/P;Loi/l;JLjava/lang/Long;Ljava/lang/Long;Lw0/a4;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/Locale;Lz0/n;I)V

    .line 434
    .line 435
    .line 436
    invoke-interface {v14}, Lz0/n;->u()V

    .line 437
    .line 438
    .line 439
    goto :goto_f

    .line 440
    :cond_11
    const/16 p3, 0x0

    .line 441
    .line 442
    invoke-static {}, LNj/K;->g()V

    .line 443
    .line 444
    .line 445
    throw p3

    .line 446
    :cond_12
    invoke-interface {v14}, Lz0/n;->I()V

    .line 447
    .line 448
    .line 449
    :goto_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 450
    .line 451
    return-object v0
.end method
