.class public final Lqc/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqc/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lmc/O$c;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Z


# direct methods
.method public constructor <init>(Lmc/O$c;ZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqc/q;->a:Lmc/O$c;

    .line 5
    .line 6
    iput-boolean p2, p0, Lqc/q;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lqc/q;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lqc/q;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lqc/q;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/z;

    .line 6
    .line 7
    move-object/from16 v5, p2

    .line 8
    .line 9
    check-cast v5, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v2, LX2/j;->b:Lz0/E1;

    .line 24
    .line 25
    invoke-interface {v5, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    move-object v8, v2

    .line 30
    check-cast v8, Landroid/content/Context;

    .line 31
    .line 32
    sget v9, Lqc/s;->i:F

    .line 33
    .line 34
    sget-object v2, LX2/j;->e:Lz0/E1;

    .line 35
    .line 36
    invoke-interface {v5, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lf3/a;

    .line 41
    .line 42
    iget-object v2, v2, Lf3/a;->e:Lm3/a;

    .line 43
    .line 44
    new-instance v10, LX2/f;

    .line 45
    .line 46
    new-instance v3, LX2/F;

    .line 47
    .line 48
    invoke-direct {v3, v2}, LX2/F;-><init>(Lm3/a;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v10, v3}, LX2/f;-><init>(LX2/F;)V

    .line 52
    .line 53
    .line 54
    sget-object v11, LX2/s$a;->a:LX2/s$a;

    .line 55
    .line 56
    invoke-interface {v1, v11}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const/4 v12, 0x0

    .line 61
    invoke-static {v2, v5, v12}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 62
    .line 63
    .line 64
    sget-object v13, Lqc/q$a;->a:[I

    .line 65
    .line 66
    iget-object v14, v0, Lqc/q;->a:Lmc/O$c;

    .line 67
    .line 68
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    aget v2, v13, v2

    .line 73
    .line 74
    iget-boolean v3, v0, Lqc/q;->b:Z

    .line 75
    .line 76
    const/4 v15, 0x3

    .line 77
    const/4 v4, 0x2

    .line 78
    const/4 v6, 0x1

    .line 79
    if-eq v2, v6, :cond_1

    .line 80
    .line 81
    const v7, 0x7f080610

    .line 82
    .line 83
    .line 84
    if-eq v2, v4, :cond_2

    .line 85
    .line 86
    if-ne v2, v15, :cond_0

    .line 87
    .line 88
    if-eqz v3, :cond_2

    .line 89
    .line 90
    const v7, 0x7f080611

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    new-instance v0, Lai/n;

    .line 95
    .line 96
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 97
    .line 98
    .line 99
    throw v0

    .line 100
    :cond_1
    const v7, 0x7f08060e

    .line 101
    .line 102
    .line 103
    :cond_2
    :goto_0
    iget-boolean v2, v0, Lqc/q;->c:Z

    .line 104
    .line 105
    if-eqz v2, :cond_4

    .line 106
    .line 107
    sget-object v15, Lmc/O$c;->SEEKABLE:Lmc/O$c;

    .line 108
    .line 109
    if-eq v14, v15, :cond_3

    .line 110
    .line 111
    sget-object v15, Lmc/O$c;->DEFAULT:Lmc/O$c;

    .line 112
    .line 113
    if-ne v14, v15, :cond_4

    .line 114
    .line 115
    if-eqz v3, :cond_4

    .line 116
    .line 117
    :cond_3
    move v3, v6

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    move v3, v12

    .line 120
    :goto_1
    invoke-static {v11, v9}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 121
    .line 122
    .line 123
    move-result-object v15

    .line 124
    int-to-float v12, v4

    .line 125
    div-float v12, v9, v12

    .line 126
    .line 127
    invoke-static {v15, v12}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 128
    .line 129
    .line 130
    move-result-object v15

    .line 131
    const v4, 0x56d466d2

    .line 132
    .line 133
    .line 134
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 135
    .line 136
    .line 137
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 138
    .line 139
    const-class v6, Lcom/apple/android/music/player/MediaPlaybackService;

    .line 140
    .line 141
    move-object/from16 v17, v13

    .line 142
    .line 143
    const-string v13, "setData(...)"

    .line 144
    .line 145
    move/from16 v18, v12

    .line 146
    .line 147
    const-string v12, "context"

    .line 148
    .line 149
    if-nez v3, :cond_5

    .line 150
    .line 151
    move/from16 v19, v2

    .line 152
    .line 153
    const/4 v2, 0x0

    .line 154
    goto :goto_3

    .line 155
    :cond_5
    sget-object v3, Lmc/O$c;->SEEKABLE:Lmc/O$c;

    .line 156
    .line 157
    if-ne v14, v3, :cond_7

    .line 158
    .line 159
    const v3, 0x56d47215

    .line 160
    .line 161
    .line 162
    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    if-ne v3, v4, :cond_6

    .line 170
    .line 171
    new-instance v3, LV/b0;

    .line 172
    .line 173
    move/from16 v19, v2

    .line 174
    .line 175
    const/4 v2, 0x5

    .line 176
    invoke-direct {v3, v2}, LV/b0;-><init>(I)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v5, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    move/from16 v19, v2

    .line 184
    .line 185
    :goto_2
    check-cast v3, Loi/a;

    .line 186
    .line 187
    invoke-interface {v5}, Lz0/n;->J()V

    .line 188
    .line 189
    .line 190
    invoke-static {v3, v5}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    goto :goto_3

    .line 195
    :cond_7
    move/from16 v19, v2

    .line 196
    .line 197
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    const/4 v2, 0x7

    .line 206
    invoke-static {v2}, LJ4/l4;->c(I)I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    const/4 v3, 0x0

    .line 211
    invoke-static {v8, v2, v3, v3, v6}, LJ4/l4;->a(Landroid/content/Context;ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/content/Intent;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    const-string v3, "widget://playback/skip-previous"

    .line 216
    .line 217
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-static {v2, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    new-instance v3, La3/r;

    .line 229
    .line 230
    invoke-direct {v3, v2}, La3/r;-><init>(Landroid/content/Intent;)V

    .line 231
    .line 232
    .line 233
    move-object v2, v3

    .line 234
    :goto_3
    invoke-interface {v5}, Lz0/n;->J()V

    .line 235
    .line 236
    .line 237
    if-eqz v2, :cond_8

    .line 238
    .line 239
    invoke-static {v15, v2}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 240
    .line 241
    .line 242
    move-result-object v15

    .line 243
    :cond_8
    move-object v2, v15

    .line 244
    sget-object v3, Lg3/a;->f:Lg3/a;

    .line 245
    .line 246
    new-instance v15, Lqc/n;

    .line 247
    .line 248
    invoke-direct {v15, v7, v8, v10}, Lqc/n;-><init>(ILandroid/content/Context;LX2/f;)V

    .line 249
    .line 250
    .line 251
    const v7, -0x27d290e

    .line 252
    .line 253
    .line 254
    move-object/from16 v20, v2

    .line 255
    .line 256
    const/4 v2, 0x1

    .line 257
    invoke-static {v7, v2, v15, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    move-object v15, v4

    .line 262
    move-object v4, v7

    .line 263
    const/4 v7, 0x0

    .line 264
    move-object/from16 v16, v6

    .line 265
    .line 266
    const/16 v6, 0x180

    .line 267
    .line 268
    move-object/from16 v21, v15

    .line 269
    .line 270
    move-object/from16 v15, v16

    .line 271
    .line 272
    move/from16 v16, v2

    .line 273
    .line 274
    move-object/from16 v2, v20

    .line 275
    .line 276
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 277
    .line 278
    .line 279
    invoke-interface {v1, v11}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    const/4 v4, 0x0

    .line 284
    invoke-static {v2, v5, v4}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 285
    .line 286
    .line 287
    invoke-interface {v1, v11}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-static {v2, v5, v4}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 292
    .line 293
    .line 294
    sget-object v2, Lmc/O$c;->LIVE:Lmc/O$c;

    .line 295
    .line 296
    iget-boolean v4, v0, Lqc/q;->d:Z

    .line 297
    .line 298
    if-ne v14, v2, :cond_9

    .line 299
    .line 300
    if-eqz v4, :cond_9

    .line 301
    .line 302
    const v2, 0x7f080613

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_9
    if-eqz v4, :cond_a

    .line 307
    .line 308
    const v2, 0x7f080609

    .line 309
    .line 310
    .line 311
    goto :goto_4

    .line 312
    :cond_a
    const v2, 0x7f08060b

    .line 313
    .line 314
    .line 315
    :goto_4
    invoke-static {v11, v9}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    move/from16 v6, v18

    .line 320
    .line 321
    invoke-static {v7, v6}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    if-eqz v19, :cond_b

    .line 326
    .line 327
    sget-object v18, Lmc/O;->a:Lmc/O;

    .line 328
    .line 329
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    move-object/from16 v18, v3

    .line 336
    .line 337
    invoke-static/range {v16 .. v16}, LJ4/l4;->c(I)I

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    move/from16 v20, v6

    .line 342
    .line 343
    const/4 v6, 0x0

    .line 344
    invoke-static {v8, v3, v6, v6, v15}, LJ4/l4;->a(Landroid/content/Context;ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/content/Intent;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    const-string v6, "widget://playback/play-pause"

    .line 349
    .line 350
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 351
    .line 352
    .line 353
    move-result-object v6

    .line 354
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-static {v3, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    new-instance v6, La3/r;

    .line 362
    .line 363
    invoke-direct {v6, v3}, La3/r;-><init>(Landroid/content/Intent;)V

    .line 364
    .line 365
    .line 366
    invoke-static {v7, v6}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 367
    .line 368
    .line 369
    move-result-object v7

    .line 370
    goto :goto_5

    .line 371
    :cond_b
    move-object/from16 v18, v3

    .line 372
    .line 373
    move/from16 v20, v6

    .line 374
    .line 375
    :goto_5
    new-instance v3, Lqc/o;

    .line 376
    .line 377
    invoke-direct {v3, v2, v8, v4, v10}, Lqc/o;-><init>(ILandroid/content/Context;ZLX2/f;)V

    .line 378
    .line 379
    .line 380
    const v2, 0x70f304db

    .line 381
    .line 382
    .line 383
    move/from16 v4, v16

    .line 384
    .line 385
    invoke-static {v2, v4, v3, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    move-object v4, v2

    .line 390
    move-object v2, v7

    .line 391
    const/4 v7, 0x0

    .line 392
    move-object/from16 v22, v10

    .line 393
    .line 394
    move/from16 v10, v16

    .line 395
    .line 396
    move-object/from16 v3, v18

    .line 397
    .line 398
    move/from16 v23, v20

    .line 399
    .line 400
    const/16 v6, 0x180

    .line 401
    .line 402
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 403
    .line 404
    .line 405
    invoke-interface {v1, v11}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    const/4 v4, 0x0

    .line 410
    invoke-static {v2, v5, v4}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 411
    .line 412
    .line 413
    invoke-interface {v1, v11}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    invoke-static {v2, v5, v4}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    aget v2, v17, v2

    .line 425
    .line 426
    iget-boolean v0, v0, Lqc/q;->e:Z

    .line 427
    .line 428
    if-eq v2, v10, :cond_d

    .line 429
    .line 430
    const v4, 0x7f080606

    .line 431
    .line 432
    .line 433
    const/4 v7, 0x2

    .line 434
    if-eq v2, v7, :cond_e

    .line 435
    .line 436
    const/4 v7, 0x3

    .line 437
    if-ne v2, v7, :cond_c

    .line 438
    .line 439
    if-eqz v0, :cond_e

    .line 440
    .line 441
    const v4, 0x7f080607

    .line 442
    .line 443
    .line 444
    goto :goto_6

    .line 445
    :cond_c
    new-instance v0, Lai/n;

    .line 446
    .line 447
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 448
    .line 449
    .line 450
    throw v0

    .line 451
    :cond_d
    const v4, 0x7f080604

    .line 452
    .line 453
    .line 454
    :cond_e
    :goto_6
    if-eqz v19, :cond_10

    .line 455
    .line 456
    sget-object v2, Lmc/O$c;->SEEKABLE:Lmc/O$c;

    .line 457
    .line 458
    if-eq v14, v2, :cond_f

    .line 459
    .line 460
    sget-object v2, Lmc/O$c;->DEFAULT:Lmc/O$c;

    .line 461
    .line 462
    if-ne v14, v2, :cond_10

    .line 463
    .line 464
    if-eqz v0, :cond_10

    .line 465
    .line 466
    :cond_f
    const/4 v0, 0x1

    .line 467
    goto :goto_7

    .line 468
    :cond_10
    const/4 v0, 0x0

    .line 469
    :goto_7
    invoke-static {v11, v9}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    move/from16 v9, v23

    .line 474
    .line 475
    invoke-static {v2, v9}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    const v7, 0x56d5ca0a

    .line 480
    .line 481
    .line 482
    invoke-interface {v5, v7}, Lz0/n;->P(I)V

    .line 483
    .line 484
    .line 485
    if-nez v0, :cond_11

    .line 486
    .line 487
    const/4 v13, 0x0

    .line 488
    goto :goto_8

    .line 489
    :cond_11
    sget-object v0, Lmc/O$c;->SEEKABLE:Lmc/O$c;

    .line 490
    .line 491
    if-ne v14, v0, :cond_13

    .line 492
    .line 493
    const v0, 0x56d5d551

    .line 494
    .line 495
    .line 496
    invoke-interface {v5, v0}, Lz0/n;->P(I)V

    .line 497
    .line 498
    .line 499
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    move-object/from16 v15, v21

    .line 504
    .line 505
    if-ne v0, v15, :cond_12

    .line 506
    .line 507
    new-instance v0, LXa/t;

    .line 508
    .line 509
    const/4 v7, 0x1

    .line 510
    invoke-direct {v0, v7}, LXa/t;-><init>(I)V

    .line 511
    .line 512
    .line 513
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    :cond_12
    check-cast v0, Loi/a;

    .line 517
    .line 518
    invoke-interface {v5}, Lz0/n;->J()V

    .line 519
    .line 520
    .line 521
    invoke-static {v0, v5}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 522
    .line 523
    .line 524
    move-result-object v13

    .line 525
    goto :goto_8

    .line 526
    :cond_13
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 527
    .line 528
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    const/16 v0, 0x9

    .line 535
    .line 536
    invoke-static {v0}, LJ4/l4;->c(I)I

    .line 537
    .line 538
    .line 539
    move-result v0

    .line 540
    const/4 v7, 0x0

    .line 541
    invoke-static {v8, v0, v7, v7, v15}, LJ4/l4;->a(Landroid/content/Context;ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/content/Intent;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    const-string v7, "widget://playback/skip-next"

    .line 546
    .line 547
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 548
    .line 549
    .line 550
    move-result-object v7

    .line 551
    invoke-virtual {v0, v7}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-static {v0, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    new-instance v13, La3/r;

    .line 559
    .line 560
    invoke-direct {v13, v0}, La3/r;-><init>(Landroid/content/Intent;)V

    .line 561
    .line 562
    .line 563
    :goto_8
    invoke-interface {v5}, Lz0/n;->J()V

    .line 564
    .line 565
    .line 566
    if-eqz v13, :cond_14

    .line 567
    .line 568
    invoke-static {v2, v13}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    :cond_14
    new-instance v0, Lqc/p;

    .line 573
    .line 574
    move-object/from16 v7, v22

    .line 575
    .line 576
    invoke-direct {v0, v4, v8, v7}, Lqc/p;-><init>(ILandroid/content/Context;LX2/f;)V

    .line 577
    .line 578
    .line 579
    const v4, -0x290cf206

    .line 580
    .line 581
    .line 582
    const/4 v10, 0x1

    .line 583
    invoke-static {v4, v10, v0, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    const/4 v7, 0x0

    .line 588
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 589
    .line 590
    .line 591
    invoke-interface {v1, v11}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    const/4 v4, 0x0

    .line 596
    invoke-static {v0, v5, v4}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 597
    .line 598
    .line 599
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 600
    .line 601
    return-object v0
.end method
