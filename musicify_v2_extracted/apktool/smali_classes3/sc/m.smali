.class public final Lsc/m;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lsc/q;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lsc/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Lsc/q;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Lsc/q;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsc/m;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lsc/m;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lsc/m;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lsc/m;->d:Lsc/q;

    .line 11
    .line 12
    iput-object p5, p0, Lsc/m;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lsc/m;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lsc/m;->g:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 58

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    check-cast v4, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_d

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v1, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v5, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    sget v6, Loc/b;->j:F

    .line 41
    .line 42
    invoke-static {v3, v6}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget-object v7, LO0/c$a;->l:LO0/e$b;

    .line 47
    .line 48
    sget-object v11, LS/e;->a:LS/e$k;

    .line 49
    .line 50
    const/16 v12, 0x30

    .line 51
    .line 52
    invoke-static {v11, v7, v4, v12}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-interface {v4}, Lz0/n;->m()J

    .line 57
    .line 58
    .line 59
    move-result-wide v8

    .line 60
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    invoke-static {v3, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 73
    .line 74
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 78
    .line 79
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    const/16 v26, 0x0

    .line 84
    .line 85
    if-eqz v10, :cond_12

    .line 86
    .line 87
    invoke-interface {v4}, Lz0/n;->G()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-eqz v10, :cond_2

    .line 95
    .line 96
    invoke-interface {v4, v13}, Lz0/n;->H(Loi/a;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 101
    .line 102
    .line 103
    :goto_1
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 104
    .line 105
    invoke-static {v7, v14, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    sget-object v15, Lo1/g$a;->e:Lo1/g$a$e;

    .line 109
    .line 110
    invoke-static {v9, v15, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 118
    .line 119
    invoke-static {v4, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 120
    .line 121
    .line 122
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 123
    .line 124
    invoke-static {v4, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 125
    .line 126
    .line 127
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 128
    .line 129
    invoke-static {v3, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget v3, Loc/b;->S:F

    .line 133
    .line 134
    invoke-static {v3}, Loc/b;->a(F)F

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    sget v16, Loc/b;->B:F

    .line 139
    .line 140
    add-float v10, v10, v16

    .line 141
    .line 142
    invoke-static {v10}, La0/h;->a(F)La0/g;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    invoke-static {v3, v10, v4}, Lsc/y;->i(FLa0/g;Lz0/n;)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    iget-object v10, v0, Lsc/m;->a:Ljava/lang/String;

    .line 151
    .line 152
    iget v2, v0, Lsc/m;->b:I

    .line 153
    .line 154
    move-object/from16 p2, v11

    .line 155
    .line 156
    const/4 v11, 0x0

    .line 157
    invoke-static {v10, v3, v2, v4, v11}, Lsc/y;->a(Ljava/lang/String;LO0/i;ILz0/n;I)V

    .line 158
    .line 159
    .line 160
    move-object v2, v7

    .line 161
    const/4 v7, 0x0

    .line 162
    const/16 v10, 0xe

    .line 163
    .line 164
    move-object v3, v8

    .line 165
    const/4 v8, 0x0

    .line 166
    move-object/from16 v16, v9

    .line 167
    .line 168
    const/4 v9, 0x0

    .line 169
    move-object v11, v3

    .line 170
    move-object v3, v2

    .line 171
    move-object v2, v11

    .line 172
    move-object/from16 v11, v16

    .line 173
    .line 174
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    float-to-double v8, v1

    .line 179
    const-wide/16 v17, 0x0

    .line 180
    .line 181
    cmpl-double v8, v8, v17

    .line 182
    .line 183
    if-lez v8, :cond_3

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_3
    const-string v8, "invalid weight; must be greater than zero"

    .line 187
    .line 188
    invoke-static {v8}, LT/a;->a(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :goto_2
    new-instance v8, LS/x0;

    .line 192
    .line 193
    const/4 v9, 0x1

    .line 194
    invoke-direct {v8, v1, v9}, LS/x0;-><init>(FZ)V

    .line 195
    .line 196
    .line 197
    invoke-interface {v7, v8}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    sget-object v8, LS/e;->d:LS/e$b;

    .line 202
    .line 203
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 204
    .line 205
    const/4 v9, 0x6

    .line 206
    invoke-static {v8, v10, v4, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    invoke-interface {v4}, Lz0/n;->m()J

    .line 211
    .line 212
    .line 213
    move-result-wide v18

    .line 214
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->hashCode(J)I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 219
    .line 220
    .line 221
    move-result-object v9

    .line 222
    invoke-static {v7, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 227
    .line 228
    .line 229
    move-result-object v19

    .line 230
    if-eqz v19, :cond_11

    .line 231
    .line 232
    invoke-interface {v4}, Lz0/n;->G()V

    .line 233
    .line 234
    .line 235
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 236
    .line 237
    .line 238
    move-result v19

    .line 239
    if-eqz v19, :cond_4

    .line 240
    .line 241
    invoke-interface {v4, v13}, Lz0/n;->H(Loi/a;)V

    .line 242
    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_4
    invoke-interface {v4}, Lz0/n;->r()V

    .line 246
    .line 247
    .line 248
    :goto_3
    invoke-static {v8, v14, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    invoke-static {v9, v15, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v1, v4, v2, v4, v3}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v7, v11, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 258
    .line 259
    .line 260
    iget-object v1, v0, Lsc/m;->c:Ljava/lang/String;

    .line 261
    .line 262
    if-nez v1, :cond_5

    .line 263
    .line 264
    const-string v1, ""

    .line 265
    .line 266
    :cond_5
    iget-object v7, v0, Lsc/m;->d:Lsc/q;

    .line 267
    .line 268
    move-object v8, v3

    .line 269
    move-object/from16 v22, v4

    .line 270
    .line 271
    iget-wide v3, v7, Lsc/q;->a:J

    .line 272
    .line 273
    const/16 v27, 0x11

    .line 274
    .line 275
    move-object v9, v5

    .line 276
    move/from16 v19, v6

    .line 277
    .line 278
    invoke-static/range {v27 .. v27}, LO1/q;->k(I)J

    .line 279
    .line 280
    .line 281
    move-result-wide v5

    .line 282
    move-object/from16 v21, v8

    .line 283
    .line 284
    sget-object v8, LD1/p;->e:LD1/p;

    .line 285
    .line 286
    move-object/from16 v23, v2

    .line 287
    .line 288
    iget-object v2, v0, Lsc/m;->e:Ljava/lang/String;

    .line 289
    .line 290
    if-eqz v2, :cond_7

    .line 291
    .line 292
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 293
    .line 294
    .line 295
    move-result v24

    .line 296
    if-eqz v24, :cond_6

    .line 297
    .line 298
    goto :goto_4

    .line 299
    :cond_6
    const/16 v17, 0x1

    .line 300
    .line 301
    goto :goto_5

    .line 302
    :cond_7
    :goto_4
    const/16 v17, 0x2

    .line 303
    .line 304
    :goto_5
    const/16 v24, 0x180

    .line 305
    .line 306
    const v25, 0x3afaa

    .line 307
    .line 308
    .line 309
    move-object/from16 v28, v2

    .line 310
    .line 311
    const/4 v2, 0x0

    .line 312
    move-object/from16 v29, v7

    .line 313
    .line 314
    const/4 v7, 0x0

    .line 315
    move-object/from16 v30, v9

    .line 316
    .line 317
    const/4 v9, 0x0

    .line 318
    move-object/from16 v32, v10

    .line 319
    .line 320
    move-object/from16 v31, v11

    .line 321
    .line 322
    const-wide/16 v10, 0x0

    .line 323
    .line 324
    move/from16 v33, v12

    .line 325
    .line 326
    const/4 v12, 0x0

    .line 327
    move-object/from16 v34, v13

    .line 328
    .line 329
    const/4 v13, 0x0

    .line 330
    move-object/from16 v35, v14

    .line 331
    .line 332
    move-object/from16 v36, v15

    .line 333
    .line 334
    const-wide/16 v14, 0x0

    .line 335
    .line 336
    const/16 v37, 0x0

    .line 337
    .line 338
    const/16 v16, 0x2

    .line 339
    .line 340
    move/from16 v18, v17

    .line 341
    .line 342
    const/16 v38, 0x6

    .line 343
    .line 344
    const/16 v17, 0x0

    .line 345
    .line 346
    move/from16 v39, v19

    .line 347
    .line 348
    const/16 v19, 0x0

    .line 349
    .line 350
    const/high16 v40, 0x3f800000    # 1.0f

    .line 351
    .line 352
    const/16 v20, 0x0

    .line 353
    .line 354
    move-object/from16 v41, v21

    .line 355
    .line 356
    const/16 v21, 0x0

    .line 357
    .line 358
    move-object/from16 v42, v23

    .line 359
    .line 360
    const v23, 0x186000

    .line 361
    .line 362
    .line 363
    move-object/from16 v44, p2

    .line 364
    .line 365
    move-object/from16 v0, v29

    .line 366
    .line 367
    move-object/from16 v50, v31

    .line 368
    .line 369
    move-object/from16 v51, v32

    .line 370
    .line 371
    move-object/from16 v45, v34

    .line 372
    .line 373
    move-object/from16 v46, v35

    .line 374
    .line 375
    move-object/from16 v47, v36

    .line 376
    .line 377
    move/from16 v43, v39

    .line 378
    .line 379
    move-object/from16 v49, v41

    .line 380
    .line 381
    move-object/from16 v48, v42

    .line 382
    .line 383
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 384
    .line 385
    .line 386
    move-object/from16 v29, v8

    .line 387
    .line 388
    move-object/from16 v4, v22

    .line 389
    .line 390
    const v1, 0x313a40ad

    .line 391
    .line 392
    .line 393
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 394
    .line 395
    .line 396
    if-eqz v28, :cond_9

    .line 397
    .line 398
    invoke-static/range {v28 .. v28}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    if-eqz v1, :cond_8

    .line 403
    .line 404
    goto :goto_6

    .line 405
    :cond_8
    invoke-static/range {v27 .. v27}, LO1/q;->k(I)J

    .line 406
    .line 407
    .line 408
    move-result-wide v5

    .line 409
    sget-object v8, LD1/p;->d:LD1/p;

    .line 410
    .line 411
    const/16 v24, 0x6180

    .line 412
    .line 413
    const v25, 0x3afaa

    .line 414
    .line 415
    .line 416
    const/4 v2, 0x0

    .line 417
    move-object/from16 v22, v4

    .line 418
    .line 419
    iget-wide v3, v0, Lsc/q;->b:J

    .line 420
    .line 421
    const/4 v7, 0x0

    .line 422
    const/4 v9, 0x0

    .line 423
    const-wide/16 v10, 0x0

    .line 424
    .line 425
    const/4 v12, 0x0

    .line 426
    const/4 v13, 0x0

    .line 427
    const-wide/16 v14, 0x0

    .line 428
    .line 429
    const/16 v16, 0x2

    .line 430
    .line 431
    const/16 v17, 0x0

    .line 432
    .line 433
    const/16 v18, 0x1

    .line 434
    .line 435
    const/16 v19, 0x0

    .line 436
    .line 437
    const/16 v20, 0x0

    .line 438
    .line 439
    const/16 v21, 0x0

    .line 440
    .line 441
    const v23, 0x186000

    .line 442
    .line 443
    .line 444
    move-object/from16 v1, v28

    .line 445
    .line 446
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 447
    .line 448
    .line 449
    move-object/from16 v4, v22

    .line 450
    .line 451
    :cond_9
    :goto_6
    invoke-interface {v4}, Lz0/n;->J()V

    .line 452
    .line 453
    .line 454
    const/16 v1, 0x8

    .line 455
    .line 456
    int-to-float v1, v1

    .line 457
    move-object/from16 v7, v30

    .line 458
    .line 459
    invoke-static {v7, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-static {v1, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 464
    .line 465
    .line 466
    sget v1, Loc/b;->Q:F

    .line 467
    .line 468
    invoke-static {v1}, La0/h;->a(F)La0/g;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    invoke-static {v7, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    iget-wide v2, v0, Lsc/q;->b:J

    .line 477
    .line 478
    const v5, 0x3e4ccccd    # 0.2f

    .line 479
    .line 480
    .line 481
    invoke-static {v2, v3, v5}, LV0/y;->b(JF)J

    .line 482
    .line 483
    .line 484
    move-result-wide v2

    .line 485
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 486
    .line 487
    invoke-static {v1, v2, v3, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 488
    .line 489
    .line 490
    move-result-object v8

    .line 491
    sget v9, Loc/b;->O:F

    .line 492
    .line 493
    sget v11, Loc/b;->P:F

    .line 494
    .line 495
    const/4 v12, 0x0

    .line 496
    const/16 v13, 0xa

    .line 497
    .line 498
    const/4 v10, 0x0

    .line 499
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    sget-object v2, LO0/c$a;->k:LO0/e$b;

    .line 504
    .line 505
    move-object/from16 v3, v44

    .line 506
    .line 507
    const/16 v5, 0x30

    .line 508
    .line 509
    invoke-static {v3, v2, v4, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    invoke-interface {v4}, Lz0/n;->m()J

    .line 514
    .line 515
    .line 516
    move-result-wide v5

    .line 517
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 518
    .line 519
    .line 520
    move-result v3

    .line 521
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 522
    .line 523
    .line 524
    move-result-object v5

    .line 525
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 530
    .line 531
    .line 532
    move-result-object v6

    .line 533
    if-eqz v6, :cond_10

    .line 534
    .line 535
    invoke-interface {v4}, Lz0/n;->G()V

    .line 536
    .line 537
    .line 538
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 539
    .line 540
    .line 541
    move-result v6

    .line 542
    if-eqz v6, :cond_a

    .line 543
    .line 544
    move-object/from16 v8, v45

    .line 545
    .line 546
    invoke-interface {v4, v8}, Lz0/n;->H(Loi/a;)V

    .line 547
    .line 548
    .line 549
    :goto_7
    move-object/from16 v9, v46

    .line 550
    .line 551
    goto :goto_8

    .line 552
    :cond_a
    move-object/from16 v8, v45

    .line 553
    .line 554
    invoke-interface {v4}, Lz0/n;->r()V

    .line 555
    .line 556
    .line 557
    goto :goto_7

    .line 558
    :goto_8
    invoke-static {v2, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 559
    .line 560
    .line 561
    move-object/from16 v10, v47

    .line 562
    .line 563
    invoke-static {v5, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 564
    .line 565
    .line 566
    move-object/from16 v11, v48

    .line 567
    .line 568
    move-object/from16 v12, v49

    .line 569
    .line 570
    invoke-static {v3, v4, v11, v4, v12}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 571
    .line 572
    .line 573
    move-object/from16 v13, v50

    .line 574
    .line 575
    invoke-static {v1, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 576
    .line 577
    .line 578
    sget v1, Loc/b;->M:F

    .line 579
    .line 580
    invoke-static {v7, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 581
    .line 582
    .line 583
    move-result-object v5

    .line 584
    move-object/from16 v22, v4

    .line 585
    .line 586
    iget-wide v3, v0, Lsc/q;->b:J

    .line 587
    .line 588
    const/16 v2, 0x186

    .line 589
    .line 590
    const v1, 0x7f08035e

    .line 591
    .line 592
    .line 593
    move-object/from16 v6, v22

    .line 594
    .line 595
    invoke-static/range {v1 .. v6}, Lsc/y;->f(IIJLO0/i;Lz0/n;)V

    .line 596
    .line 597
    .line 598
    const/16 v1, 0xd

    .line 599
    .line 600
    invoke-static {v1}, LO1/q;->k(I)J

    .line 601
    .line 602
    .line 603
    move-result-wide v5

    .line 604
    const/16 v24, 0x0

    .line 605
    .line 606
    const v25, 0x3ffaa

    .line 607
    .line 608
    .line 609
    const-string v1, "Play"

    .line 610
    .line 611
    const/4 v2, 0x0

    .line 612
    iget-wide v3, v0, Lsc/q;->b:J

    .line 613
    .line 614
    move-object/from16 v30, v7

    .line 615
    .line 616
    const/4 v7, 0x0

    .line 617
    move-object/from16 v46, v9

    .line 618
    .line 619
    const/4 v9, 0x0

    .line 620
    move-object/from16 v47, v10

    .line 621
    .line 622
    move-object/from16 v48, v11

    .line 623
    .line 624
    const-wide/16 v10, 0x0

    .line 625
    .line 626
    move-object/from16 v49, v12

    .line 627
    .line 628
    const/4 v12, 0x0

    .line 629
    move-object/from16 v31, v13

    .line 630
    .line 631
    const/4 v13, 0x0

    .line 632
    const-wide/16 v14, 0x0

    .line 633
    .line 634
    const/16 v16, 0x0

    .line 635
    .line 636
    const/16 v17, 0x0

    .line 637
    .line 638
    const/16 v18, 0x0

    .line 639
    .line 640
    const/16 v19, 0x0

    .line 641
    .line 642
    const/16 v20, 0x0

    .line 643
    .line 644
    const/16 v21, 0x0

    .line 645
    .line 646
    const v23, 0x186006

    .line 647
    .line 648
    .line 649
    move-object/from16 v27, v0

    .line 650
    .line 651
    move-object/from16 v52, v8

    .line 652
    .line 653
    move-object/from16 v8, v29

    .line 654
    .line 655
    move-object/from16 v0, v30

    .line 656
    .line 657
    move-object/from16 v57, v31

    .line 658
    .line 659
    move-object/from16 v53, v46

    .line 660
    .line 661
    move-object/from16 v54, v47

    .line 662
    .line 663
    move-object/from16 v55, v48

    .line 664
    .line 665
    move-object/from16 v56, v49

    .line 666
    .line 667
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 668
    .line 669
    .line 670
    move-object/from16 v4, v22

    .line 671
    .line 672
    invoke-interface {v4}, Lz0/n;->u()V

    .line 673
    .line 674
    .line 675
    invoke-interface {v4}, Lz0/n;->u()V

    .line 676
    .line 677
    .line 678
    invoke-interface {v4}, Lz0/n;->u()V

    .line 679
    .line 680
    .line 681
    const/high16 v1, 0x3f800000    # 1.0f

    .line 682
    .line 683
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 688
    .line 689
    const/4 v5, 0x0

    .line 690
    invoke-static {v3, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 691
    .line 692
    .line 693
    move-result-object v3

    .line 694
    invoke-interface {v4}, Lz0/n;->m()J

    .line 695
    .line 696
    .line 697
    move-result-wide v6

    .line 698
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 699
    .line 700
    .line 701
    move-result v6

    .line 702
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 703
    .line 704
    .line 705
    move-result-object v7

    .line 706
    invoke-static {v2, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 707
    .line 708
    .line 709
    move-result-object v2

    .line 710
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 711
    .line 712
    .line 713
    move-result-object v9

    .line 714
    if-eqz v9, :cond_f

    .line 715
    .line 716
    invoke-interface {v4}, Lz0/n;->G()V

    .line 717
    .line 718
    .line 719
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 720
    .line 721
    .line 722
    move-result v9

    .line 723
    if-eqz v9, :cond_b

    .line 724
    .line 725
    move-object/from16 v9, v52

    .line 726
    .line 727
    invoke-interface {v4, v9}, Lz0/n;->H(Loi/a;)V

    .line 728
    .line 729
    .line 730
    :goto_9
    move-object/from16 v10, v53

    .line 731
    .line 732
    goto :goto_a

    .line 733
    :cond_b
    move-object/from16 v9, v52

    .line 734
    .line 735
    invoke-interface {v4}, Lz0/n;->r()V

    .line 736
    .line 737
    .line 738
    goto :goto_9

    .line 739
    :goto_a
    invoke-static {v3, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 740
    .line 741
    .line 742
    move-object/from16 v3, v54

    .line 743
    .line 744
    invoke-static {v7, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 745
    .line 746
    .line 747
    move-object/from16 v11, v55

    .line 748
    .line 749
    move-object/from16 v12, v56

    .line 750
    .line 751
    invoke-static {v6, v4, v11, v4, v12}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 752
    .line 753
    .line 754
    move-object/from16 v13, v57

    .line 755
    .line 756
    invoke-static {v2, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 757
    .line 758
    .line 759
    sget-object v2, LS/q;->a:LS/q;

    .line 760
    .line 761
    invoke-virtual {v2}, LS/q;->b()LO0/i;

    .line 762
    .line 763
    .line 764
    move-result-object v2

    .line 765
    const v6, 0x7f080366

    .line 766
    .line 767
    .line 768
    move-object/from16 v7, v27

    .line 769
    .line 770
    iget-object v14, v7, Lsc/q;->e:LV0/y;

    .line 771
    .line 772
    const/4 v15, 0x6

    .line 773
    invoke-static {v6, v14, v2, v4, v15}, Lsc/y;->e(ILV0/y;LO0/i;Lz0/n;I)V

    .line 774
    .line 775
    .line 776
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 777
    .line 778
    .line 779
    move-result-object v16

    .line 780
    sget v1, Loc/b;->m:F

    .line 781
    .line 782
    move/from16 v6, v43

    .line 783
    .line 784
    sub-float v20, v6, v1

    .line 785
    .line 786
    const/16 v17, 0x0

    .line 787
    .line 788
    const/16 v21, 0x7

    .line 789
    .line 790
    const/16 v18, 0x0

    .line 791
    .line 792
    const/16 v19, 0x0

    .line 793
    .line 794
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 795
    .line 796
    .line 797
    move-result-object v1

    .line 798
    sget-object v2, LS/e;->c:LS/e$l;

    .line 799
    .line 800
    move-object/from16 v14, v51

    .line 801
    .line 802
    invoke-static {v2, v14, v4, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 803
    .line 804
    .line 805
    move-result-object v2

    .line 806
    invoke-interface {v4}, Lz0/n;->m()J

    .line 807
    .line 808
    .line 809
    move-result-wide v14

    .line 810
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 811
    .line 812
    .line 813
    move-result v5

    .line 814
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 815
    .line 816
    .line 817
    move-result-object v14

    .line 818
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 819
    .line 820
    .line 821
    move-result-object v1

    .line 822
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 823
    .line 824
    .line 825
    move-result-object v15

    .line 826
    if-eqz v15, :cond_e

    .line 827
    .line 828
    invoke-interface {v4}, Lz0/n;->G()V

    .line 829
    .line 830
    .line 831
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 832
    .line 833
    .line 834
    move-result v15

    .line 835
    if-eqz v15, :cond_c

    .line 836
    .line 837
    invoke-interface {v4, v9}, Lz0/n;->H(Loi/a;)V

    .line 838
    .line 839
    .line 840
    goto :goto_b

    .line 841
    :cond_c
    invoke-interface {v4}, Lz0/n;->r()V

    .line 842
    .line 843
    .line 844
    :goto_b
    invoke-static {v2, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 845
    .line 846
    .line 847
    invoke-static {v14, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 848
    .line 849
    .line 850
    invoke-static {v5, v4, v11, v4, v12}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 851
    .line 852
    .line 853
    invoke-static {v1, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 854
    .line 855
    .line 856
    const/16 v1, 0xb

    .line 857
    .line 858
    invoke-static {v1}, LO1/q;->k(I)J

    .line 859
    .line 860
    .line 861
    move-result-wide v1

    .line 862
    sget v3, Loc/b;->Y:F

    .line 863
    .line 864
    sget v5, Loc/b;->Z:F

    .line 865
    .line 866
    invoke-static {v0, v6, v3, v6, v5}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 867
    .line 868
    .line 869
    move-result-object v0

    .line 870
    const/16 v24, 0x0

    .line 871
    .line 872
    const v25, 0x3ffa8

    .line 873
    .line 874
    .line 875
    move-object/from16 v3, p0

    .line 876
    .line 877
    move-wide v5, v1

    .line 878
    iget-object v1, v3, Lsc/m;->f:Ljava/lang/String;

    .line 879
    .line 880
    iget-wide v9, v7, Lsc/q;->b:J

    .line 881
    .line 882
    const/4 v7, 0x0

    .line 883
    move-object/from16 v22, v4

    .line 884
    .line 885
    move-wide v3, v9

    .line 886
    const/4 v9, 0x0

    .line 887
    const-wide/16 v10, 0x0

    .line 888
    .line 889
    const/4 v12, 0x0

    .line 890
    const/4 v13, 0x0

    .line 891
    const-wide/16 v14, 0x0

    .line 892
    .line 893
    const/16 v16, 0x0

    .line 894
    .line 895
    const/16 v17, 0x0

    .line 896
    .line 897
    const/16 v18, 0x0

    .line 898
    .line 899
    const/16 v19, 0x0

    .line 900
    .line 901
    const/16 v20, 0x0

    .line 902
    .line 903
    const/16 v21, 0x0

    .line 904
    .line 905
    const v23, 0x186000

    .line 906
    .line 907
    .line 908
    move-object v2, v0

    .line 909
    move-object/from16 v0, p0

    .line 910
    .line 911
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 912
    .line 913
    .line 914
    move-object/from16 v4, v22

    .line 915
    .line 916
    const v1, 0x313bb073

    .line 917
    .line 918
    .line 919
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 920
    .line 921
    .line 922
    iget-object v0, v0, Lsc/m;->g:Ljava/util/List;

    .line 923
    .line 924
    check-cast v0, Ljava/lang/Iterable;

    .line 925
    .line 926
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 927
    .line 928
    .line 929
    move-result-object v7

    .line 930
    :goto_c
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 931
    .line 932
    .line 933
    move-result v0

    .line 934
    if-eqz v0, :cond_d

    .line 935
    .line 936
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v0

    .line 940
    check-cast v0, Lsc/k;

    .line 941
    .line 942
    const/4 v5, 0x0

    .line 943
    const/16 v6, 0xe

    .line 944
    .line 945
    const/4 v1, 0x0

    .line 946
    const/4 v2, 0x0

    .line 947
    const/4 v3, 0x0

    .line 948
    invoke-static/range {v0 .. v6}, Lsc/y;->d(Lsc/k;FZZLz0/n;II)V

    .line 949
    .line 950
    .line 951
    goto :goto_c

    .line 952
    :cond_d
    move-object/from16 v22, v4

    .line 953
    .line 954
    invoke-interface/range {v22 .. v22}, Lz0/n;->J()V

    .line 955
    .line 956
    .line 957
    invoke-interface/range {v22 .. v22}, Lz0/n;->u()V

    .line 958
    .line 959
    .line 960
    invoke-interface/range {v22 .. v22}, Lz0/n;->u()V

    .line 961
    .line 962
    .line 963
    :goto_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 964
    .line 965
    return-object v0

    .line 966
    :cond_e
    invoke-static {}, LNj/K;->g()V

    .line 967
    .line 968
    .line 969
    throw v26

    .line 970
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 971
    .line 972
    .line 973
    throw v26

    .line 974
    :cond_10
    invoke-static {}, LNj/K;->g()V

    .line 975
    .line 976
    .line 977
    throw v26

    .line 978
    :cond_11
    invoke-static {}, LNj/K;->g()V

    .line 979
    .line 980
    .line 981
    throw v26

    .line 982
    :cond_12
    invoke-static {}, LNj/K;->g()V

    .line 983
    .line 984
    .line 985
    throw v26
.end method
