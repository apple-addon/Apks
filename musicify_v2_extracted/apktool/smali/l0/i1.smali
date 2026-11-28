.class public final Ll0/i1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/D1;
.implements LM0/w;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll0/i1$a;,
        Ll0/i1$b;,
        Ll0/i1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lz0/D1<",
        "Lz1/Q;",
        ">;",
        "LM0/w;"
    }
.end annotation


# instance fields
.field public final a:Lz0/C0;

.field public final b:Lz0/C0;

.field public c:Lz1/T;

.field public d:Ll0/i1$a;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ll0/i1$c;->f:Ll0/i1$c$a;

    .line 5
    .line 6
    new-instance v1, Lz0/C0;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Ll0/i1;->a:Lz0/C0;

    .line 13
    .line 14
    sget-object v0, Ll0/i1$b;->g:Ll0/i1$b$a;

    .line 15
    .line 16
    new-instance v1, Lz0/C0;

    .line 17
    .line 18
    invoke-direct {v1, v2, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Ll0/i1;->b:Lz0/C0;

    .line 22
    .line 23
    new-instance v0, Ll0/i1$a;

    .line 24
    .line 25
    invoke-direct {v0}, Ll0/i1$a;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Ll0/i1;->d:Ll0/i1$a;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final L()LM0/y;
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/i1;->d:Ll0/i1$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(LM0/y;)V
    .locals 0

    .line 1
    check-cast p1, Ll0/i1$a;

    .line 2
    .line 3
    iput-object p1, p0, Ll0/i1;->d:Ll0/i1$a;

    .line 4
    .line 5
    return-void
.end method

.method public final e(Ll0/i1$c;Ll0/i1$b;)Lz1/Q;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v1, Ll0/i1$c;->a:Ll0/m1;

    .line 8
    .line 9
    invoke-virtual {v3}, Ll0/m1;->d()Lk0/b;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, v3, Lk0/b;->a:Ljava/util/List;

    .line 14
    .line 15
    iget-object v5, v3, Lk0/b;->b:Ljava/util/List;

    .line 16
    .line 17
    move-object v6, v4

    .line 18
    check-cast v6, Ljava/util/Collection;

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    if-eqz v7, :cond_1

    .line 27
    .line 28
    :cond_0
    move-object v7, v5

    .line 29
    check-cast v7, Ljava/util/Collection;

    .line 30
    .line 31
    if-eqz v7, :cond_5

    .line 32
    .line 33
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-eqz v6, :cond_4

    .line 41
    .line 42
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    check-cast v5, Ljava/util/Collection;

    .line 50
    .line 51
    if-eqz v5, :cond_6

    .line 52
    .line 53
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_3

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v4, v6}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, v5}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 68
    .line 69
    .line 70
    invoke-static {v4}, LBd/c;->d(Lci/b;)Lci/b;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    :goto_0
    move-object v4, v5

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    :goto_1
    const/4 v4, 0x0

    .line 78
    :cond_6
    :goto_2
    iget-object v5, v0, Ll0/i1;->d:Ll0/i1$a;

    .line 79
    .line 80
    invoke-static {v5}, LM0/n;->h(LM0/y;)LM0/y;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Ll0/i1$a;

    .line 85
    .line 86
    iget-object v6, v5, Ll0/i1$a;->n:Lz1/Q;

    .line 87
    .line 88
    const/4 v7, 0x1

    .line 89
    const/4 v8, 0x0

    .line 90
    if-eqz v6, :cond_b

    .line 91
    .line 92
    iget-object v9, v5, Ll0/i1$a;->c:Lk0/b;

    .line 93
    .line 94
    if-eqz v9, :cond_b

    .line 95
    .line 96
    invoke-static {v9, v3}, LGj/w;->v(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    if-ne v9, v7, :cond_b

    .line 101
    .line 102
    iget-object v9, v5, Ll0/i1$a;->d:Ljava/util/List;

    .line 103
    .line 104
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    if-eqz v9, :cond_b

    .line 109
    .line 110
    iget-object v9, v5, Ll0/i1$a;->e:Lz1/W;

    .line 111
    .line 112
    iget-object v10, v3, Lk0/b;->e:Lz1/W;

    .line 113
    .line 114
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_b

    .line 119
    .line 120
    iget-boolean v9, v5, Ll0/i1$a;->g:Z

    .line 121
    .line 122
    iget-boolean v10, v1, Ll0/i1$c;->c:Z

    .line 123
    .line 124
    if-ne v9, v10, :cond_b

    .line 125
    .line 126
    iget-boolean v9, v5, Ll0/i1$a;->h:Z

    .line 127
    .line 128
    iget-boolean v10, v1, Ll0/i1$c;->d:Z

    .line 129
    .line 130
    if-ne v9, v10, :cond_b

    .line 131
    .line 132
    iget-object v9, v5, Ll0/i1$a;->k:LO1/n;

    .line 133
    .line 134
    iget-object v10, v2, Ll0/i1$b;->b:LO1/n;

    .line 135
    .line 136
    if-ne v9, v10, :cond_b

    .line 137
    .line 138
    iget v9, v5, Ll0/i1$a;->i:F

    .line 139
    .line 140
    iget-object v10, v2, Ll0/i1$b;->a:Lm1/d0;

    .line 141
    .line 142
    invoke-interface {v10}, LO1/c;->getDensity()F

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    cmpg-float v9, v9, v10

    .line 147
    .line 148
    if-nez v9, :cond_b

    .line 149
    .line 150
    iget v9, v5, Ll0/i1$a;->j:F

    .line 151
    .line 152
    iget-object v10, v2, Ll0/i1$b;->a:Lm1/d0;

    .line 153
    .line 154
    invoke-interface {v10}, LO1/c;->y1()F

    .line 155
    .line 156
    .line 157
    move-result v10

    .line 158
    cmpg-float v9, v9, v10

    .line 159
    .line 160
    if-nez v9, :cond_b

    .line 161
    .line 162
    iget-wide v9, v5, Ll0/i1$a;->m:J

    .line 163
    .line 164
    iget-wide v11, v2, Ll0/i1$b;->d:J

    .line 165
    .line 166
    invoke-static {v9, v10, v11, v12}, LO1/a;->b(JJ)Z

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    if-eqz v9, :cond_b

    .line 171
    .line 172
    iget-object v9, v5, Ll0/i1$a;->l:LD1/f$a;

    .line 173
    .line 174
    iget-object v10, v2, Ll0/i1$b;->c:LD1/f$a;

    .line 175
    .line 176
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    if-eqz v9, :cond_b

    .line 181
    .line 182
    iget-object v9, v6, Lz1/Q;->b:Lz1/s;

    .line 183
    .line 184
    iget-object v9, v9, Lz1/s;->a:Lz1/t;

    .line 185
    .line 186
    invoke-virtual {v9}, Lz1/t;->a()Z

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    if-nez v9, :cond_b

    .line 191
    .line 192
    iget-object v9, v5, Ll0/i1$a;->f:Lz1/X;

    .line 193
    .line 194
    if-eqz v9, :cond_7

    .line 195
    .line 196
    iget-object v10, v1, Ll0/i1$c;->b:Lz1/X;

    .line 197
    .line 198
    invoke-virtual {v9, v10}, Lz1/X;->c(Lz1/X;)Z

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    goto :goto_3

    .line 203
    :cond_7
    move v9, v8

    .line 204
    :goto_3
    iget-object v5, v5, Ll0/i1$a;->f:Lz1/X;

    .line 205
    .line 206
    if-eqz v5, :cond_9

    .line 207
    .line 208
    iget-object v10, v1, Ll0/i1$c;->b:Lz1/X;

    .line 209
    .line 210
    if-eq v5, v10, :cond_8

    .line 211
    .line 212
    iget-object v5, v5, Lz1/X;->a:Lz1/L;

    .line 213
    .line 214
    iget-object v10, v10, Lz1/X;->a:Lz1/L;

    .line 215
    .line 216
    invoke-virtual {v5, v10}, Lz1/L;->b(Lz1/L;)Z

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    if-eqz v5, :cond_9

    .line 221
    .line 222
    :cond_8
    move v5, v7

    .line 223
    goto :goto_4

    .line 224
    :cond_9
    move v5, v8

    .line 225
    :goto_4
    if-eqz v9, :cond_a

    .line 226
    .line 227
    if-eqz v5, :cond_a

    .line 228
    .line 229
    return-object v6

    .line 230
    :cond_a
    if-eqz v9, :cond_b

    .line 231
    .line 232
    new-instance v10, Lz1/P;

    .line 233
    .line 234
    iget-object v0, v6, Lz1/Q;->a:Lz1/P;

    .line 235
    .line 236
    iget-object v11, v0, Lz1/P;->a:Lz1/c;

    .line 237
    .line 238
    iget-object v12, v1, Ll0/i1$c;->b:Lz1/X;

    .line 239
    .line 240
    iget-object v13, v0, Lz1/P;->c:Ljava/util/List;

    .line 241
    .line 242
    iget v14, v0, Lz1/P;->d:I

    .line 243
    .line 244
    iget-boolean v15, v0, Lz1/P;->e:Z

    .line 245
    .line 246
    iget v1, v0, Lz1/P;->f:I

    .line 247
    .line 248
    iget-object v2, v0, Lz1/P;->g:LO1/c;

    .line 249
    .line 250
    iget-object v3, v0, Lz1/P;->h:LO1/n;

    .line 251
    .line 252
    iget-object v4, v0, Lz1/P;->i:LD1/f$a;

    .line 253
    .line 254
    iget-wide v7, v0, Lz1/P;->j:J

    .line 255
    .line 256
    move/from16 v16, v1

    .line 257
    .line 258
    move-object/from16 v17, v2

    .line 259
    .line 260
    move-object/from16 v18, v3

    .line 261
    .line 262
    move-object/from16 v19, v4

    .line 263
    .line 264
    move-wide/from16 v20, v7

    .line 265
    .line 266
    invoke-direct/range {v10 .. v21}, Lz1/P;-><init>(Lz1/c;Lz1/X;Ljava/util/List;IZILO1/c;LO1/n;LD1/f$a;J)V

    .line 267
    .line 268
    .line 269
    iget-wide v0, v6, Lz1/Q;->c:J

    .line 270
    .line 271
    new-instance v2, Lz1/Q;

    .line 272
    .line 273
    iget-object v3, v6, Lz1/Q;->b:Lz1/s;

    .line 274
    .line 275
    invoke-direct {v2, v10, v3, v0, v1}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 276
    .line 277
    .line 278
    return-object v2

    .line 279
    :cond_b
    iget-object v5, v0, Ll0/i1;->c:Lz1/T;

    .line 280
    .line 281
    if-nez v5, :cond_c

    .line 282
    .line 283
    new-instance v5, Lz1/T;

    .line 284
    .line 285
    iget-object v9, v2, Ll0/i1$b;->c:LD1/f$a;

    .line 286
    .line 287
    iget-object v10, v2, Ll0/i1$b;->a:Lm1/d0;

    .line 288
    .line 289
    iget-object v11, v2, Ll0/i1$b;->b:LO1/n;

    .line 290
    .line 291
    invoke-direct {v5, v9, v10, v11, v7}, Lz1/T;-><init>(LD1/f$a;LO1/c;LO1/n;I)V

    .line 292
    .line 293
    .line 294
    iput-object v5, v0, Ll0/i1;->c:Lz1/T;

    .line 295
    .line 296
    :cond_c
    move-object v12, v5

    .line 297
    iget-boolean v5, v1, Ll0/i1$c;->e:Z

    .line 298
    .line 299
    iget-object v9, v1, Ll0/i1$c;->b:Lz1/X;

    .line 300
    .line 301
    if-eqz v5, :cond_11

    .line 302
    .line 303
    iget-object v5, v9, Lz1/X;->a:Lz1/L;

    .line 304
    .line 305
    iget-object v5, v5, Lz1/L;->k:LG1/c;

    .line 306
    .line 307
    if-eqz v5, :cond_d

    .line 308
    .line 309
    iget-object v5, v5, LG1/c;->a:Ljava/util/List;

    .line 310
    .line 311
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    check-cast v5, LG1/b;

    .line 316
    .line 317
    if-nez v5, :cond_e

    .line 318
    .line 319
    :cond_d
    sget-object v5, LG1/d;->a:LG1/a;

    .line 320
    .line 321
    invoke-virtual {v5}, LG1/a;->a()LG1/c;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    iget-object v5, v5, LG1/c;->a:Ljava/util/List;

    .line 326
    .line 327
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    check-cast v5, LG1/b;

    .line 332
    .line 333
    :cond_e
    iget-object v5, v5, LG1/b;->a:Ljava/util/Locale;

    .line 334
    .line 335
    invoke-static {v5}, Landroid/icu/text/DecimalFormatSymbols;->getInstance(Ljava/util/Locale;)Landroid/icu/text/DecimalFormatSymbols;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    invoke-virtual {v5}, Landroid/icu/text/DecimalFormatSymbols;->getDigitStrings()[Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    aget-object v5, v5, v8

    .line 344
    .line 345
    invoke-static {v5, v8}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 346
    .line 347
    .line 348
    move-result v5

    .line 349
    invoke-static {v5}, Ljava/lang/Character;->getDirectionality(I)B

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    const/4 v8, 0x2

    .line 354
    if-eq v5, v7, :cond_10

    .line 355
    .line 356
    if-ne v5, v8, :cond_f

    .line 357
    .line 358
    goto :goto_5

    .line 359
    :cond_f
    move/from16 v25, v7

    .line 360
    .line 361
    goto :goto_6

    .line 362
    :cond_10
    :goto_5
    move/from16 v25, v8

    .line 363
    .line 364
    :goto_6
    new-instance v13, Lz1/X;

    .line 365
    .line 366
    const-wide/16 v26, 0x0

    .line 367
    .line 368
    const v28, 0xfeffff

    .line 369
    .line 370
    .line 371
    const-wide/16 v14, 0x0

    .line 372
    .line 373
    const-wide/16 v16, 0x0

    .line 374
    .line 375
    const/16 v18, 0x0

    .line 376
    .line 377
    const/16 v19, 0x0

    .line 378
    .line 379
    const/16 v20, 0x0

    .line 380
    .line 381
    const/16 v21, 0x0

    .line 382
    .line 383
    const-wide/16 v22, 0x0

    .line 384
    .line 385
    const/16 v24, 0x0

    .line 386
    .line 387
    invoke-direct/range {v13 .. v28}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v9, v13}, Lz1/X;->d(Lz1/X;)Lz1/X;

    .line 391
    .line 392
    .line 393
    move-result-object v9

    .line 394
    :cond_11
    move-object v14, v9

    .line 395
    new-instance v13, Lz1/c;

    .line 396
    .line 397
    iget-object v5, v3, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 398
    .line 399
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    if-nez v4, :cond_12

    .line 404
    .line 405
    sget-object v8, Lbi/x;->a:Lbi/x;

    .line 406
    .line 407
    goto :goto_7

    .line 408
    :cond_12
    move-object v8, v4

    .line 409
    :goto_7
    invoke-direct {v13, v5, v8}, Lz1/c;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 410
    .line 411
    .line 412
    iget-boolean v5, v1, Ll0/i1$c;->c:Z

    .line 413
    .line 414
    if-eqz v5, :cond_13

    .line 415
    .line 416
    :goto_8
    move/from16 v17, v7

    .line 417
    .line 418
    goto :goto_9

    .line 419
    :cond_13
    const v7, 0x7fffffff

    .line 420
    .line 421
    .line 422
    goto :goto_8

    .line 423
    :goto_9
    iget-wide v7, v2, Ll0/i1$b;->d:J

    .line 424
    .line 425
    iget-boolean v5, v1, Ll0/i1$c;->d:Z

    .line 426
    .line 427
    iget-object v9, v2, Ll0/i1$b;->b:LO1/n;

    .line 428
    .line 429
    iget-object v10, v2, Ll0/i1$b;->a:Lm1/d0;

    .line 430
    .line 431
    iget-object v11, v2, Ll0/i1$b;->c:LD1/f$a;

    .line 432
    .line 433
    const/4 v15, 0x0

    .line 434
    const/16 v23, 0x424

    .line 435
    .line 436
    move/from16 v16, v5

    .line 437
    .line 438
    move-wide/from16 v18, v7

    .line 439
    .line 440
    move-object/from16 v20, v9

    .line 441
    .line 442
    move-object/from16 v21, v10

    .line 443
    .line 444
    move-object/from16 v22, v11

    .line 445
    .line 446
    invoke-static/range {v12 .. v23}, Lz1/T;->b(Lz1/T;Lz1/c;Lz1/X;IZIJLO1/n;LO1/c;LD1/f$a;I)Lz1/Q;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    invoke-virtual {v5, v6}, Lz1/Q;->equals(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    if-nez v6, :cond_14

    .line 455
    .line 456
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 457
    .line 458
    .line 459
    move-result-object v6

    .line 460
    invoke-virtual {v6}, LM0/g;->f()Z

    .line 461
    .line 462
    .line 463
    move-result v7

    .line 464
    if-nez v7, :cond_14

    .line 465
    .line 466
    iget-object v7, v0, Ll0/i1;->d:Ll0/i1$a;

    .line 467
    .line 468
    sget-object v8, LM0/n;->c:Ljava/lang/Object;

    .line 469
    .line 470
    monitor-enter v8

    .line 471
    :try_start_0
    invoke-static {v7, v0, v6}, LM0/n;->w(LM0/y;LM0/w;LM0/g;)LM0/y;

    .line 472
    .line 473
    .line 474
    move-result-object v7

    .line 475
    check-cast v7, Ll0/i1$a;

    .line 476
    .line 477
    iput-object v3, v7, Ll0/i1$a;->c:Lk0/b;

    .line 478
    .line 479
    iput-object v4, v7, Ll0/i1$a;->d:Ljava/util/List;

    .line 480
    .line 481
    iget-object v3, v3, Lk0/b;->e:Lz1/W;

    .line 482
    .line 483
    iput-object v3, v7, Ll0/i1$a;->e:Lz1/W;

    .line 484
    .line 485
    iget-boolean v3, v1, Ll0/i1$c;->c:Z

    .line 486
    .line 487
    iput-boolean v3, v7, Ll0/i1$a;->g:Z

    .line 488
    .line 489
    iget-boolean v3, v1, Ll0/i1$c;->d:Z

    .line 490
    .line 491
    iput-boolean v3, v7, Ll0/i1$a;->h:Z

    .line 492
    .line 493
    iget-object v1, v1, Ll0/i1$c;->b:Lz1/X;

    .line 494
    .line 495
    iput-object v1, v7, Ll0/i1$a;->f:Lz1/X;

    .line 496
    .line 497
    iget-object v1, v2, Ll0/i1$b;->b:LO1/n;

    .line 498
    .line 499
    iput-object v1, v7, Ll0/i1$a;->k:LO1/n;

    .line 500
    .line 501
    iget v1, v2, Ll0/i1$b;->e:F

    .line 502
    .line 503
    iput v1, v7, Ll0/i1$a;->i:F

    .line 504
    .line 505
    iget v1, v2, Ll0/i1$b;->f:F

    .line 506
    .line 507
    iput v1, v7, Ll0/i1$a;->j:F

    .line 508
    .line 509
    iget-wide v3, v2, Ll0/i1$b;->d:J

    .line 510
    .line 511
    iput-wide v3, v7, Ll0/i1$a;->m:J

    .line 512
    .line 513
    iget-object v1, v2, Ll0/i1$b;->c:LD1/f$a;

    .line 514
    .line 515
    iput-object v1, v7, Ll0/i1$a;->l:LD1/f$a;

    .line 516
    .line 517
    iput-object v5, v7, Ll0/i1$a;->n:Lz1/Q;

    .line 518
    .line 519
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 520
    .line 521
    monitor-exit v8

    .line 522
    invoke-static {v6, v0}, LM0/n;->n(LM0/g;LM0/w;)V

    .line 523
    .line 524
    .line 525
    return-object v5

    .line 526
    :catchall_0
    move-exception v0

    .line 527
    monitor-exit v8

    .line 528
    throw v0

    .line 529
    :cond_14
    return-object v5
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ll0/i1;->a:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ll0/i1$c;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Ll0/i1;->b:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ll0/i1$b;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    :goto_0
    const/4 p0, 0x0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-virtual {p0, v0, v1}, Ll0/i1;->e(Ll0/i1$c;Ll0/i1$b;)Lz1/Q;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final u(LM0/y;LM0/y;LM0/y;)LM0/y;
    .locals 0

    .line 1
    return-object p3
.end method
