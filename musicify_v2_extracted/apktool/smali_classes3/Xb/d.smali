.class public final LXb/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz1/X;

.field public final synthetic b:LO0/i;

.field public final synthetic c:J

.field public final synthetic d:LK1/h;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Z

.field public final synthetic j:J

.field public final synthetic k:Z

.field public final synthetic l:Lz0/t0;


# direct methods
.method public constructor <init>(Lz1/X;LO0/i;JLK1/h;IILjava/util/Map;ZJZLz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/d;->a:Lz1/X;

    .line 5
    .line 6
    iput-object p2, p0, LXb/d;->b:LO0/i;

    .line 7
    .line 8
    iput-wide p3, p0, LXb/d;->c:J

    .line 9
    .line 10
    iput-object p5, p0, LXb/d;->d:LK1/h;

    .line 11
    .line 12
    iput p6, p0, LXb/d;->e:I

    .line 13
    .line 14
    iput p7, p0, LXb/d;->f:I

    .line 15
    .line 16
    iput-object p8, p0, LXb/d;->g:Ljava/util/Map;

    .line 17
    .line 18
    iput-boolean p9, p0, LXb/d;->h:Z

    .line 19
    .line 20
    iput-wide p10, p0, LXb/d;->j:J

    .line 21
    .line 22
    iput-boolean p12, p0, LXb/d;->k:Z

    .line 23
    .line 24
    iput-object p13, p0, LXb/d;->l:Lz0/t0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 54

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Ljava/lang/String;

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
    move-result v3

    .line 19
    const-string v4, "displayText"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v4, v3, 0x6

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    if-nez v4, :cond_1

    .line 28
    .line 29
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v4, v5

    .line 38
    :goto_0
    or-int/2addr v3, v4

    .line 39
    :cond_1
    and-int/lit8 v3, v3, 0x13

    .line 40
    .line 41
    const/16 v4, 0x12

    .line 42
    .line 43
    if-ne v3, v4, :cond_3

    .line 44
    .line 45
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {v2}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_3
    :goto_1
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 58
    .line 59
    invoke-interface {v2, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Landroid/content/Context;

    .line 64
    .line 65
    const-string v4, "fonts/NotoSansSymbols.otf"

    .line 66
    .line 67
    invoke-static {v3, v4}, Lcom/apple/android/music/utils/b1;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iget-object v4, v0, LXb/d;->l:Lz0/t0;

    .line 72
    .line 73
    new-instance v6, Lz1/c$b;

    .line 74
    .line 75
    invoke-direct {v6}, Lz1/c$b;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, v1}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v7, v0, LXb/d;->a:Lz1/X;

    .line 82
    .line 83
    const-string v1, "\u00a0"

    .line 84
    .line 85
    iget-boolean v10, v0, LXb/d;->h:Z

    .line 86
    .line 87
    iget-boolean v11, v0, LXb/d;->k:Z

    .line 88
    .line 89
    if-eqz v10, :cond_4

    .line 90
    .line 91
    iget-object v12, v7, Lz1/X;->a:Lz1/L;

    .line 92
    .line 93
    iget-object v13, v12, Lz1/L;->d:LD1/n;

    .line 94
    .line 95
    iget-wide v14, v12, Lz1/L;->b:J

    .line 96
    .line 97
    invoke-static {v14, v15}, LO1/q;->g(J)V

    .line 98
    .line 99
    .line 100
    const-wide p1, 0xff00000000L

    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    and-long v8, v14, p1

    .line 106
    .line 107
    invoke-static {v14, v15}, LO1/p;->c(J)F

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    int-to-float v14, v5

    .line 112
    div-float/2addr v12, v14

    .line 113
    invoke-static {v8, v9, v12}, LO1/q;->p(JF)J

    .line 114
    .line 115
    .line 116
    move-result-wide v16

    .line 117
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v3}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 121
    .line 122
    .line 123
    move-result-object v21

    .line 124
    iget-object v8, v7, Lz1/X;->a:Lz1/L;

    .line 125
    .line 126
    move-object v9, v6

    .line 127
    iget-wide v5, v8, Lz1/L;->h:J

    .line 128
    .line 129
    move-object/from16 v19, v13

    .line 130
    .line 131
    new-instance v13, Lz1/L;

    .line 132
    .line 133
    const/16 v31, 0x0

    .line 134
    .line 135
    const v32, 0xff14

    .line 136
    .line 137
    .line 138
    move v12, v14

    .line 139
    iget-wide v14, v0, LXb/d;->j:J

    .line 140
    .line 141
    const/16 v18, 0x0

    .line 142
    .line 143
    const/16 v20, 0x0

    .line 144
    .line 145
    move-object/from16 v53, v3

    .line 146
    .line 147
    iget-object v3, v8, Lz1/L;->g:Ljava/lang/String;

    .line 148
    .line 149
    const/16 v25, 0x0

    .line 150
    .line 151
    const/16 v26, 0x0

    .line 152
    .line 153
    const/16 v27, 0x0

    .line 154
    .line 155
    const-wide/16 v28, 0x0

    .line 156
    .line 157
    const/16 v30, 0x0

    .line 158
    .line 159
    move-object/from16 v22, v3

    .line 160
    .line 161
    move-wide/from16 v23, v5

    .line 162
    .line 163
    invoke-direct/range {v13 .. v32}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 164
    .line 165
    .line 166
    move-wide/from16 v34, v14

    .line 167
    .line 168
    invoke-virtual {v9, v13}, Lz1/c$b;->h(Lz1/L;)I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    :try_start_0
    invoke-virtual {v9, v1}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 176
    .line 177
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 178
    .line 179
    .line 180
    invoke-static/range {v53 .. v53}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 181
    .line 182
    .line 183
    move-result-object v41

    .line 184
    new-instance v33, Lz1/L;

    .line 185
    .line 186
    const/16 v51, 0x0

    .line 187
    .line 188
    const v52, 0xff14

    .line 189
    .line 190
    .line 191
    iget-wide v5, v8, Lz1/L;->b:J

    .line 192
    .line 193
    const/16 v38, 0x0

    .line 194
    .line 195
    iget-object v3, v8, Lz1/L;->d:LD1/n;

    .line 196
    .line 197
    const/16 v40, 0x0

    .line 198
    .line 199
    iget-object v13, v8, Lz1/L;->g:Ljava/lang/String;

    .line 200
    .line 201
    iget-wide v14, v8, Lz1/L;->h:J

    .line 202
    .line 203
    const/16 v45, 0x0

    .line 204
    .line 205
    const/16 v46, 0x0

    .line 206
    .line 207
    const/16 v47, 0x0

    .line 208
    .line 209
    const-wide/16 v48, 0x0

    .line 210
    .line 211
    const/16 v50, 0x0

    .line 212
    .line 213
    move-object/from16 v39, v3

    .line 214
    .line 215
    move-wide/from16 v36, v5

    .line 216
    .line 217
    move-object/from16 v42, v13

    .line 218
    .line 219
    move-wide/from16 v43, v14

    .line 220
    .line 221
    invoke-direct/range {v33 .. v52}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 222
    .line 223
    .line 224
    move-object/from16 v3, v33

    .line 225
    .line 226
    invoke-virtual {v9, v3}, Lz1/c$b;->h(Lz1/L;)I

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    :try_start_1
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    check-cast v4, Ljava/lang/String;

    .line 235
    .line 236
    invoke-static {v4}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-virtual {v9, v4}, Lz1/c$b;->c(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 245
    .line 246
    .line 247
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 248
    .line 249
    .line 250
    if-eqz v11, :cond_5

    .line 251
    .line 252
    iget-wide v3, v8, Lz1/L;->b:J

    .line 253
    .line 254
    invoke-static {v3, v4}, LO1/q;->g(J)V

    .line 255
    .line 256
    .line 257
    and-long v5, v3, p1

    .line 258
    .line 259
    invoke-static {v3, v4}, LO1/p;->c(J)F

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    div-float/2addr v3, v12

    .line 264
    invoke-static {v5, v6, v3}, LO1/q;->p(JF)J

    .line 265
    .line 266
    .line 267
    move-result-wide v36

    .line 268
    invoke-static/range {v53 .. v53}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 269
    .line 270
    .line 271
    move-result-object v41

    .line 272
    new-instance v33, Lz1/L;

    .line 273
    .line 274
    const/16 v51, 0x0

    .line 275
    .line 276
    const v52, 0xff14

    .line 277
    .line 278
    .line 279
    const/16 v38, 0x0

    .line 280
    .line 281
    iget-object v3, v8, Lz1/L;->d:LD1/n;

    .line 282
    .line 283
    const/16 v40, 0x0

    .line 284
    .line 285
    iget-object v4, v8, Lz1/L;->g:Ljava/lang/String;

    .line 286
    .line 287
    iget-wide v5, v8, Lz1/L;->h:J

    .line 288
    .line 289
    const/16 v45, 0x0

    .line 290
    .line 291
    const/16 v46, 0x0

    .line 292
    .line 293
    const/16 v47, 0x0

    .line 294
    .line 295
    const-wide/16 v48, 0x0

    .line 296
    .line 297
    const/16 v50, 0x0

    .line 298
    .line 299
    move-object/from16 v39, v3

    .line 300
    .line 301
    move-object/from16 v42, v4

    .line 302
    .line 303
    move-wide/from16 v43, v5

    .line 304
    .line 305
    invoke-direct/range {v33 .. v52}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 306
    .line 307
    .line 308
    move-object/from16 v3, v33

    .line 309
    .line 310
    invoke-virtual {v9, v3}, Lz1/c$b;->h(Lz1/L;)I

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    :try_start_2
    invoke-virtual {v9, v1}, Lz1/c$b;->c(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 315
    .line 316
    .line 317
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 318
    .line 319
    .line 320
    goto :goto_2

    .line 321
    :catchall_0
    move-exception v0

    .line 322
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 323
    .line 324
    .line 325
    throw v0

    .line 326
    :catchall_1
    move-exception v0

    .line 327
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :catchall_2
    move-exception v0

    .line 332
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 333
    .line 334
    .line 335
    throw v0

    .line 336
    :cond_4
    move-object v9, v6

    .line 337
    const-wide p1, 0xff00000000L

    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    :cond_5
    :goto_2
    if-eqz v11, :cond_7

    .line 343
    .line 344
    if-nez v10, :cond_6

    .line 345
    .line 346
    new-instance v10, Lz1/L;

    .line 347
    .line 348
    iget-object v3, v7, Lz1/X;->a:Lz1/L;

    .line 349
    .line 350
    iget-wide v3, v3, Lz1/L;->b:J

    .line 351
    .line 352
    invoke-static {v3, v4}, LO1/q;->g(J)V

    .line 353
    .line 354
    .line 355
    and-long v5, v3, p1

    .line 356
    .line 357
    invoke-static {v3, v4}, LO1/p;->c(J)F

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    const/4 v4, 0x2

    .line 362
    int-to-float v4, v4

    .line 363
    div-float/2addr v3, v4

    .line 364
    invoke-static {v5, v6, v3}, LO1/q;->p(JF)J

    .line 365
    .line 366
    .line 367
    move-result-wide v13

    .line 368
    const/16 v28, 0x0

    .line 369
    .line 370
    const v29, 0xfffd

    .line 371
    .line 372
    .line 373
    const-wide/16 v11, 0x0

    .line 374
    .line 375
    const/4 v15, 0x0

    .line 376
    const/16 v16, 0x0

    .line 377
    .line 378
    const/16 v17, 0x0

    .line 379
    .line 380
    const/16 v18, 0x0

    .line 381
    .line 382
    const/16 v19, 0x0

    .line 383
    .line 384
    const-wide/16 v20, 0x0

    .line 385
    .line 386
    const/16 v22, 0x0

    .line 387
    .line 388
    const/16 v23, 0x0

    .line 389
    .line 390
    const/16 v24, 0x0

    .line 391
    .line 392
    const-wide/16 v25, 0x0

    .line 393
    .line 394
    const/16 v27, 0x0

    .line 395
    .line 396
    invoke-direct/range {v10 .. v29}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v9, v10}, Lz1/c$b;->h(Lz1/L;)I

    .line 400
    .line 401
    .line 402
    move-result v3

    .line 403
    :try_start_3
    invoke-virtual {v9, v1}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 407
    .line 408
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 409
    .line 410
    .line 411
    goto :goto_3

    .line 412
    :catchall_3
    move-exception v0

    .line 413
    invoke-virtual {v9, v3}, Lz1/c$b;->f(I)V

    .line 414
    .line 415
    .line 416
    throw v0

    .line 417
    :cond_6
    :goto_3
    const-string v1, "favorite_star_id"

    .line 418
    .line 419
    invoke-static {v9, v1}, Lb0/M0;->a(Lz1/c$b;Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    :cond_7
    invoke-virtual {v9}, Lz1/c$b;->i()Lz1/c;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    sget-object v3, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 427
    .line 428
    const-string v3, "<this>"

    .line 429
    .line 430
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    const v3, 0x7bee371b

    .line 434
    .line 435
    .line 436
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 437
    .line 438
    .line 439
    const/16 v21, 0x0

    .line 440
    .line 441
    const/16 v22, 0x0

    .line 442
    .line 443
    const-wide/16 v8, 0x0

    .line 444
    .line 445
    const-wide/16 v10, 0x0

    .line 446
    .line 447
    const/4 v12, 0x0

    .line 448
    const/4 v13, 0x0

    .line 449
    const-wide/16 v14, 0x0

    .line 450
    .line 451
    const/16 v16, 0x0

    .line 452
    .line 453
    const/16 v17, 0x0

    .line 454
    .line 455
    const-wide/16 v18, 0x0

    .line 456
    .line 457
    const/16 v20, 0x0

    .line 458
    .line 459
    const v23, 0xfeffff

    .line 460
    .line 461
    .line 462
    invoke-static/range {v7 .. v23}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 463
    .line 464
    .line 465
    move-result-object v19

    .line 466
    invoke-interface {v2}, Lz0/n;->J()V

    .line 467
    .line 468
    .line 469
    const/16 v22, 0x0

    .line 470
    .line 471
    const v23, 0x23bf8

    .line 472
    .line 473
    .line 474
    iget-object v3, v0, LXb/d;->b:LO0/i;

    .line 475
    .line 476
    iget-wide v4, v0, LXb/d;->c:J

    .line 477
    .line 478
    const-wide/16 v8, 0x0

    .line 479
    .line 480
    iget-object v10, v0, LXb/d;->d:LK1/h;

    .line 481
    .line 482
    const-wide/16 v11, 0x0

    .line 483
    .line 484
    const/4 v13, 0x0

    .line 485
    const/4 v14, 0x0

    .line 486
    iget v15, v0, LXb/d;->e:I

    .line 487
    .line 488
    iget v6, v0, LXb/d;->f:I

    .line 489
    .line 490
    iget-object v0, v0, LXb/d;->g:Ljava/util/Map;

    .line 491
    .line 492
    const/16 v18, 0x0

    .line 493
    .line 494
    const/16 v21, 0x0

    .line 495
    .line 496
    move-object/from16 v17, v0

    .line 497
    .line 498
    move-object/from16 v20, v2

    .line 499
    .line 500
    move/from16 v16, v6

    .line 501
    .line 502
    const-wide/16 v6, 0x0

    .line 503
    .line 504
    move-object v2, v1

    .line 505
    invoke-static/range {v2 .. v23}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 506
    .line 507
    .line 508
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 509
    .line 510
    return-object v0
.end method
